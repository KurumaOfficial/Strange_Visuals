package dev.kuruma.features.hud.trinket;

import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.features.hud.HudPaint;
import dev.kuruma.render.KurumaRender;
import dev.kuruma.render.PaletteColor;
import dev.kuruma.render.Pipelines;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Screen-space Soup trinket physics, trail, icon and particle renderer.
 *
 * <p>Soup renders the trinket inside {@code InventoryScreen} and bounces it off the inventory,
 * recipe-book and status-effect panels. This renderer keeps the same screen-space physics but
 * receives the collision rectangles from the screen hook instead of querying the screen itself.</p>
 */
final class TrinketRenderer {
    private static final String PARTICLE_PATH = "textures/hud/targethud/particles/";
    private static final Identifier BLOOM_TEXTURE = Identifier.fromNamespaceAndPath(
        "kuruma_features_hud",
        PARTICLE_PATH + "bloom.png"
    );
    private static final Identifier TRAIL_TEXTURE = BLOOM_TEXTURE;
    private static final Identifier[] MODE_TEXTURES = buildModeTextures();
    private static final Identifier[] GLYPH_TEXTURES = buildTextures(
        "glyph",
        new String[]{
            "abs", "arrow", "arrow_line", "circle", "cross", "inf", "line", "quad", "star",
            "triangle", "zigzag"
        }
    );
    private static final Identifier[] GLYPH_ALT_TEXTURES = buildTextures(
        "glyph_alt",
        new String[]{
            "abs", "arrow", "arrow_line", "blink_outline", "circle", "cross", "flower", "inf",
            "line", "quad", "logo", "logo_2", "triangle", "zigzag"
        }
    );
    private static final int[][] CUBE_EDGES = {
        {0, 1}, {1, 2}, {2, 3}, {3, 0},
        {4, 5}, {5, 6}, {6, 7}, {7, 4},
        {0, 4}, {1, 5}, {2, 6}, {3, 7}
    };
    private static final int[][] PYRAMID_EDGES = {
        {0, 1}, {1, 2}, {2, 0}, {3, 0}, {3, 1}, {3, 2}
    };
    private static final float LINE_THICKNESS = 0.5f;
    private static final float TARGET_FRAME_MS = 16.67f;
    private static final long BOUNCE_SOUND_COOLDOWN_MS = 100L;
    private static final long TRAIL_SAVE_INTERVAL_MS = 16L;
    private static final float REST_THRESHOLD = 0.5f;
    private static final float MIN_BOUNCE_SPEED = 2.0f;
    private static final float MAX_THROW_SPEED = 25.0f;
    private static final int TRAIL_INTERPOLATION_STEPS = 4;

    private final TrinketSettings settings;
    private final ThemeService theme;
    private final Deque<PositionRecord> dragHistory = new ArrayDeque<>();
    private final Deque<TrailFrame> trailFrames = new ArrayDeque<>();
    private final List<TrinketParticle> particles = new ArrayList<>();
    private TrailFrame[] trailSnapshot = new TrailFrame[32];
    private int[] linkCounts = new int[32];
    private float posX;
    private float posY;
    private float velocityX;
    private float velocityY;
    private boolean initialized;
    private boolean dragging;
    private float dragOffsetX;
    private float dragOffsetY;
    private int screenWidth;
    private int screenHeight;
    private long lastUpdateTime;
    private long lastTrailSaveTime;
    private long lastBounceSoundTime;
    private float cachedSpeed;

    TrinketRenderer(TrinketSettings settings, ThemeService theme) {
        this.settings = Objects.requireNonNull(settings, "settings");
        this.theme = Objects.requireNonNull(theme, "theme");
        long now = System.currentTimeMillis();
        this.lastUpdateTime = now;
        this.lastTrailSaveTime = now;
    }

    void render(
        GuiGraphics graphics,
        int width,
        int height,
        List<Rect> collisionRects,
        float partialTick
    ) {
        updateScreenSize(width, height);
        long now = System.currentTimeMillis();
        float deltaTime = (float) (now - lastUpdateTime);
        lastUpdateTime = now;
        float timeMultiplier = Math.max(0.0f, Math.min(deltaTime / TARGET_FRAME_MS, 3.0f));
        saveTrailFrame(now);
        updatePhysics(timeMultiplier, collisionRects);
        renderTrail(graphics);
        updateAndRenderParticles(graphics, partialTick);
        renderIcon(graphics);
    }

    private void updateScreenSize(int width, int height) {
        screenWidth = width;
        screenHeight = height;
        if (!initialized) {
            if (width <= 0 || height <= 0) {
                return;
            }
            posX = width / 2.0f - settings.iconSize() / 2.0f;
            posY = 10.0f;
            initialized = true;
            return;
        }
        clampPosition();
    }

    private void ensureScreenSize() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null && minecraft.getWindow() != null) {
            updateScreenSize(
                minecraft.getWindow().getGuiScaledWidth(),
                minecraft.getWindow().getGuiScaledHeight()
            );
        }
    }

    private void clampPosition() {
        if (screenWidth <= 0 || screenHeight <= 0) {
            return;
        }
        float iconSize = settings.iconSize();
        posX = Math.max(0.0f, Math.min(screenWidth - iconSize, posX));
        posY = Math.max(0.0f, Math.min(screenHeight - iconSize, posY));
    }

    private void renderIcon(GuiGraphics graphics) {
        int size = Math.round(settings.iconSize());
        int color = settings.iconColorMode() == TrinketColorMode.CUSTOM
            ? settings.iconColor()
            : theme.primaryClientColor();
        TrinketIconType icon = settings.iconType();
        int source = icon.sourceSize();
        graphics.blit(
            RenderPipelines.GUI_TEXTURED,
            icon.texture(),
            Math.round(posX),
            Math.round(posY),
            0.0f,
            0.0f,
            size,
            size,
            source,
            source,
            source,
            source,
            color
        );
    }

    private void saveTrailFrame(long now) {
        if (now - lastTrailSaveTime >= TRAIL_SAVE_INTERVAL_MS) {
            trailFrames.addFirst(new TrailFrame(posX, posY, now));
            lastTrailSaveTime = now;
        }
        long maxAge = settings.trailLength() * TRAIL_SAVE_INTERVAL_MS;
        while (!trailFrames.isEmpty() && now - trailFrames.getLast().timestamp > maxAge) {
            trailFrames.removeLast();
        }
    }

    private void renderTrail(GuiGraphics graphics) {
        if (!settings.trailEnabled()
            || trailFrames.isEmpty()
            || cachedSpeed < settings.minSpeed()) {
            return;
        }
        float speedFactor = Math.min(cachedSpeed / 10.0f, 1.0f);
        int color = settings.trailColorMode() == TrinketColorMode.CUSTOM
            ? settings.trailColor()
            : theme.primaryClientColor();
        float iconSize = settings.iconSize();
        float sizeModifier = settings.trailSizeModifier();
        int frameCount = trailFrames.size();
        if (trailSnapshot.length < frameCount) {
            trailSnapshot = new TrailFrame[frameCount];
        }
        TrailFrame[] frames = trailFrames.toArray(trailSnapshot);
        int totalPoints = frameCount * (TRAIL_INTERPOLATION_STEPS + 1)
            + TRAIL_INTERPOLATION_STEPS;
        int pointIndex = 0;
        drawTrailPoint(
            graphics,
            posX,
            posY,
            pointIndex++,
            totalPoints,
            speedFactor,
            iconSize,
            sizeModifier,
            color
        );
        if (frameCount > 0) {
            TrailFrame first = frames[0];
            for (int step = 1; step <= TRAIL_INTERPOLATION_STEPS; step++) {
                float t = (float) step / (TRAIL_INTERPOLATION_STEPS + 1);
                float interpolatedX = posX + (first.x - posX) * t;
                float interpolatedY = posY + (first.y - posY) * t;
                drawTrailPoint(
                    graphics,
                    interpolatedX,
                    interpolatedY,
                    pointIndex++,
                    totalPoints,
                    speedFactor,
                    iconSize,
                    sizeModifier,
                    color
                );
            }
        }
        for (int index = 0; index < frameCount; index++) {
            TrailFrame current = frames[index];
            drawTrailPoint(
                graphics,
                current.x,
                current.y,
                pointIndex++,
                totalPoints,
                speedFactor,
                iconSize,
                sizeModifier,
                color
            );
            if (index < frameCount - 1) {
                TrailFrame next = frames[index + 1];
                for (int step = 1; step <= TRAIL_INTERPOLATION_STEPS; step++) {
                    float t = (float) step / (TRAIL_INTERPOLATION_STEPS + 1);
                    float interpolatedX = current.x + (next.x - current.x) * t;
                    float interpolatedY = current.y + (next.y - current.y) * t;
                    drawTrailPoint(
                        graphics,
                        interpolatedX,
                        interpolatedY,
                        pointIndex++,
                        totalPoints,
                        speedFactor,
                        iconSize,
                        sizeModifier,
                        color
                    );
                }
            }
        }
    }

    private void drawTrailPoint(
        GuiGraphics graphics,
        float pointX,
        float pointY,
        int index,
        int totalPoints,
        float speedFactor,
        float iconSize,
        float sizeModifier,
        int color
    ) {
        float progress = (float) index / Math.max(1, totalPoints);
        float size = iconSize * (1.0f - progress * 0.66f)
            * speedFactor
            * sizeModifier
            + 10.0f;
        float opacity = (1.0f - progress) * speedFactor * 0.8f;
        if (size <= 1.0f || opacity <= 0.01f) {
            return;
        }
        float drawX = pointX + iconSize / 2.0f - size / 2.0f;
        float drawY = pointY + iconSize / 2.0f - size / 2.0f;
        int sizePixels = Math.max(1, Math.round(size));
        graphics.blit(
            Pipelines.GUI_TEXTURED_SCREEN,
            TRAIL_TEXTURE,
            Math.round(drawX),
            Math.round(drawY),
            0.0f,
            0.0f,
            sizePixels,
            sizePixels,
            256,
            256,
            256,
            256,
            PaletteColor.withAlpha(color, opacity)
        );
    }

    private void updatePhysics(float timeMultiplier, List<Rect> collisionRects) {
        if (dragging) {
            cachedSpeed = 0.0f;
            return;
        }
        float iconSize = settings.iconSize();
        float gravity = settings.gravity();
        float weight = settings.weight();
        float friction = settings.friction();
        float groundFriction = settings.groundFriction();
        boolean onGround = posY >= screenHeight - iconSize - 0.1f;
        if (onGround && Math.abs(velocityY) <= REST_THRESHOLD) {
            velocityY = 0.0f;
            posY = screenHeight - iconSize;
        } else {
            velocityY += gravity * weight * timeMultiplier;
        }
        posX += velocityX * timeMultiplier;
        posY += velocityY * timeMultiplier;
        float frictionFactor = (float) Math.pow(friction, timeMultiplier);
        velocityX *= frictionFactor;
        velocityY *= frictionFactor;
        checkBoundaryCollisions();
        for (int index = 0; index < collisionRects.size(); index++) {
            bounceFromRect(collisionRects.get(index));
        }
        if (onGround && Math.abs(velocityY) < REST_THRESHOLD) {
            velocityX *= (float) Math.pow(groundFriction, timeMultiplier);
        }
        cachedSpeed = (float) Math.sqrt(
            velocityX * velocityX + velocityY * velocityY
        );
    }

    private void bounceFromRect(Rect rect) {
        float iconSize = settings.iconSize();
        float bounce = settings.bounce();
        if (!(posX + iconSize > rect.minX
            && posX < rect.maxX
            && posY + iconSize > rect.minY
            && posY < rect.maxY)) {
            return;
        }
        float dxLeft = Math.abs(posX + iconSize - rect.minX);
        float dxRight = Math.abs(posX - rect.maxX);
        float dyTop = Math.abs(posY + iconSize - rect.minY);
        float dyBottom = Math.abs(posY - rect.maxY);
        float minDistance = Math.min(Math.min(dxLeft, dxRight), Math.min(dyTop, dyBottom));
        if (minDistance == dxLeft) {
            posX = rect.minX - iconSize;
            if (Math.abs(velocityX) > MIN_BOUNCE_SPEED) {
                playBounceSound();
                spawnBounceParticles(posX, posY);
            }
            velocityX *= -bounce;
        } else if (minDistance == dxRight) {
            posX = rect.maxX;
            if (Math.abs(velocityX) > MIN_BOUNCE_SPEED) {
                playBounceSound();
                spawnBounceParticles(posX, posY);
            }
            velocityX *= -bounce;
        } else if (minDistance == dyTop) {
            posY = rect.minY - iconSize;
            if (Math.abs(velocityY) > MIN_BOUNCE_SPEED) {
                playBounceSound();
                spawnBounceParticles(posX, posY);
            }
            velocityY *= -bounce;
        } else if (minDistance == dyBottom) {
            posY = rect.maxY;
            if (Math.abs(velocityY) > MIN_BOUNCE_SPEED) {
                playBounceSound();
                spawnBounceParticles(posX, posY);
            }
            velocityY *= -bounce;
        }
    }

    private void checkBoundaryCollisions() {
        float iconSize = settings.iconSize();
        float bounce = settings.bounce();
        if (posX <= 0.0f) {
            posX = 0.0f;
            bounceHorizontal(true, bounce);
        } else if (posX >= screenWidth - iconSize) {
            posX = screenWidth - iconSize;
            bounceHorizontal(false, bounce);
        }
        if (posY <= 0.0f) {
            posY = 0.0f;
            if (Math.abs(velocityY) > MIN_BOUNCE_SPEED) {
                playBounceSound();
                spawnBounceParticles(posX, posY);
            }
            velocityY = Math.abs(velocityY) * bounce;
        } else if (posY >= screenHeight - iconSize) {
            posY = screenHeight - iconSize;
            if (Math.abs(velocityY) < REST_THRESHOLD) {
                velocityY = 0.0f;
            } else {
                if (Math.abs(velocityY) > MIN_BOUNCE_SPEED) {
                    playBounceSound();
                    spawnBounceParticles(posX, posY);
                }
                velocityY = -Math.abs(velocityY) * bounce;
            }
        }
    }

    private void bounceHorizontal(boolean left, float bounce) {
        if (Math.abs(velocityX) > MIN_BOUNCE_SPEED) {
            playBounceSound();
            spawnBounceParticles(posX, posY);
        }
        velocityX = (left ? 1.0f : -1.0f) * Math.abs(velocityX) * bounce;
    }

    private void playBounceSound() {
        long now = System.currentTimeMillis();
        if (now - lastBounceSoundTime < BOUNCE_SOUND_COOLDOWN_MS) {
            return;
        }
        float volume = Math.min(cachedSpeed / 10.0f, 1.0f) * settings.soundVolume();
        if (volume <= 0.05f) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null) {
            return;
        }
        float pitch = 0.8f + (float) Math.random() * 0.4f;
        minecraft.level.playLocalSound(
            minecraft.player.getX(),
            minecraft.player.getY(),
            minecraft.player.getZ(),
            settings.soundType().soundEvent(),
            SoundSource.MASTER,
            volume,
            pitch,
            false
        );
        lastBounceSoundTime = now;
    }

    private void spawnBounceParticles(float bounceX, float bounceY) {
        if (!settings.particlesEnabled()) {
            return;
        }
        List<TrinketParticleMode> selected = settings.particleMode().selected();
        if (selected.isEmpty()) {
            return;
        }
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int count = settings.particleCount();
        float size = settings.particleSize();
        float lifetime = settings.particleLifetime() * 4.0f;
        float speedMultiplier = settings.particleSpeed();
        float maxRadius = settings.particleMaxRadius();
        float iconSize = settings.iconSize();
        for (int index = 0; index < count; index++) {
            TrinketParticleMode mode = selected.get(random.nextInt(selected.size()));
            Identifier texture = textureFor(mode, random);
            double angle = random.nextDouble() * Math.PI * 2.0;
            double speed = (random.nextDouble() * 2.0 + 1.0) * speedMultiplier;
            float motionX = (float) (Math.cos(angle) * speed);
            float motionY = (float) (Math.sin(angle) * speed);
            particles.add(new TrinketParticle(
                bounceX + iconSize / 2.0f,
                bounceY + iconSize / 2.0f,
                motionX,
                motionY,
                size,
                particleColor(index),
                mode,
                texture,
                lifetime,
                speedMultiplier,
                maxRadius
            ));
        }
    }

    private int particleColor(int index) {
        if (settings.particleColorMode() != TrinketColorMode.CUSTOM) {
            return theme.primaryClientColor();
        }
        int count = settings.particleColorCount().count();
        int bucket;
        if (settings.particleColorAnimation() == TrinketColorAnimation.VERTEX) {
            bucket = index % count;
        } else {
            float phase = (System.currentTimeMillis() / 1000.0f + index * 0.1f) % 1.0f;
            bucket = (int) (phase * count);
        }
        return switch (bucket) {
            case 0 -> settings.particleColors().color1();
            case 1 -> settings.particleColors().color2();
            case 2 -> settings.particleColors().color3();
            default -> settings.particleColors().color4();
        };
    }

    private static Identifier textureFor(
        TrinketParticleMode mode,
        ThreadLocalRandom random
    ) {
        if (mode == TrinketParticleMode.GLYPH) {
            return GLYPH_TEXTURES[random.nextInt(GLYPH_TEXTURES.length)];
        }
        if (mode == TrinketParticleMode.THINGS) {
            return GLYPH_ALT_TEXTURES[random.nextInt(GLYPH_ALT_TEXTURES.length)];
        }
        return mode.hasTexture() ? MODE_TEXTURES[mode.ordinal()] : null;
    }

    private void updateAndRenderParticles(GuiGraphics graphics, float partialTick) {
        particles.removeIf(TrinketParticle::update);
        for (int index = 0; index < particles.size(); index++) {
            TrinketParticle particle = particles.get(index);
            float alpha = particle.alpha();
            if (alpha <= 0.01f) {
                continue;
            }
            if (particle.texture() != null) {
                renderTexturedParticle(graphics, particle, alpha, partialTick);
            } else if (particle.type() == TrinketParticleMode.CUBE
                || particle.type() == TrinketParticleMode.PYRAMID) {
                renderGeometricBloom(graphics, particle, alpha, partialTick);
            }
        }
        // Soup queues Cube and Pyramid wireframes and paints them after every 2D particle.
        for (int index = 0; index < particles.size(); index++) {
            TrinketParticle particle = particles.get(index);
            if (particle.type() == TrinketParticleMode.CUBE && particle.alpha() > 0.01f) {
                renderCube(graphics, particle, particle.alpha(), partialTick);
            }
        }
        for (int index = 0; index < particles.size(); index++) {
            TrinketParticle particle = particles.get(index);
            if (particle.type() == TrinketParticleMode.PYRAMID && particle.alpha() > 0.01f) {
                renderPyramid(graphics, particle, particle.alpha(), partialTick);
            }
        }
        renderNetworkLinks(graphics);
    }

    private static void renderTexturedParticle(
        GuiGraphics graphics,
        TrinketParticle particle,
        float alpha,
        float partialTick
    ) {
        int size = Math.max(1, Math.round(particle.size()));
        int color = PaletteColor.withAlpha(particle.color(), alpha);
        float x = Mth.lerp(partialTick, particle.previousX(), particle.x());
        float y = Mth.lerp(partialTick, particle.previousY(), particle.y());
        float rotation = Mth.lerp(
            partialTick,
            particle.previousRotation(),
            particle.rotation()
        );
        graphics.pose().pushMatrix();
        graphics.pose().translate(x, y);
        graphics.pose().rotate((float) Math.toRadians(rotation));
        graphics.blit(
            Pipelines.GUI_TEXTURED_ADDITIVE,
            particle.texture(),
            -size / 2,
            -size / 2,
            0.0f,
            0.0f,
            size,
            size,
            256,
            256,
            256,
            256,
            color
        );
        graphics.pose().popMatrix();
    }

    private static void renderGeometricBloom(
        GuiGraphics graphics,
        TrinketParticle particle,
        float alpha,
        float partialTick
    ) {
        int size = HudPaint.geometricBloomSize(particle.size());
        int color = PaletteColor.withAlpha(particle.color(), alpha);
        float x = Mth.lerp(partialTick, particle.previousX(), particle.x());
        float y = Mth.lerp(partialTick, particle.previousY(), particle.y());
        graphics.blit(
            Pipelines.GUI_TEXTURED_ADDITIVE,
            BLOOM_TEXTURE,
            Math.round(x - size / 2.0f),
            Math.round(y - size / 2.0f),
            0.0f,
            0.0f,
            size,
            size,
            256,
            256,
            256,
            256,
            color
        );
    }

    private static void renderCube(
        GuiGraphics graphics,
        TrinketParticle particle,
        float alpha,
        float partialTick
    ) {
        float rotation = Mth.lerp(
            partialTick,
            particle.previousRotation(),
            particle.rotation()
        );
        float[] projected = projectCube(particle.size(), rotation);
        int color = PaletteColor.withAlpha(particle.color(), alpha);
        float x = Mth.lerp(partialTick, particle.previousX(), particle.x());
        float y = Mth.lerp(partialTick, particle.previousY(), particle.y());
        for (int index = 0; index < CUBE_EDGES.length; index++) {
            int a = CUBE_EDGES[index][0];
            int b = CUBE_EDGES[index][1];
            KurumaRender.line(
                graphics,
                x + projected[a * 2],
                y + projected[a * 2 + 1],
                x + projected[b * 2],
                y + projected[b * 2 + 1],
                LINE_THICKNESS,
                color
            );
        }
    }

    private static void renderPyramid(
        GuiGraphics graphics,
        TrinketParticle particle,
        float alpha,
        float partialTick
    ) {
        float rotation = Mth.lerp(
            partialTick,
            particle.previousRotation(),
            particle.rotation()
        );
        float[] projected = projectPyramid(particle.size(), rotation);
        int color = PaletteColor.withAlpha(particle.color(), alpha);
        float x = Mth.lerp(partialTick, particle.previousX(), particle.x());
        float y = Mth.lerp(partialTick, particle.previousY(), particle.y());
        for (int index = 0; index < PYRAMID_EDGES.length; index++) {
            int a = PYRAMID_EDGES[index][0];
            int b = PYRAMID_EDGES[index][1];
            KurumaRender.line(
                graphics,
                x + projected[a * 2],
                y + projected[a * 2 + 1],
                x + projected[b * 2],
                y + projected[b * 2 + 1],
                LINE_THICKNESS,
                color
            );
        }
    }

    private void renderNetworkLinks(GuiGraphics graphics) {
        if (!settings.particlesEnabled()
            || particles.size() < 2
            || !settings.particleMode().selected().contains(TrinketParticleMode.NETWORK_2D)) {
            return;
        }
        if (linkCounts.length < particles.size()) {
            linkCounts = new int[particles.size()];
        }
        for (int index = 0; index < particles.size(); index++) {
            linkCounts[index] = 0;
        }
        float maxDistance = settings.linkDistance();
        int maxLinks = settings.maxLinks();
        int color = theme.primaryClientColor();
        for (int first = 0; first < particles.size(); first++) {
            TrinketParticle a = particles.get(first);
            if (a.type() != TrinketParticleMode.NETWORK_2D) {
                continue;
            }
            for (int second = first + 1; second < particles.size(); second++) {
                if (linkCounts[first] >= maxLinks) {
                    break;
                }
                TrinketParticle b = particles.get(second);
                if (b.type() != TrinketParticleMode.NETWORK_2D
                    || linkCounts[second] >= maxLinks) {
                    continue;
                }
                float dx = b.x() - a.x();
                float dy = b.y() - a.y();
                float distance = (float) Math.sqrt(dx * dx + dy * dy);
                if (distance <= 0.01f || distance >= maxDistance) {
                    continue;
                }
                float alpha = Math.min(
                    1.0f - distance / maxDistance,
                    Math.min(a.alpha(), b.alpha())
                );
                if (alpha <= 0.01f) {
                    continue;
                }
                KurumaRender.line(
                    graphics,
                    a.x(),
                    a.y(),
                    b.x(),
                    b.y(),
                    LINE_THICKNESS,
                    PaletteColor.withAlpha(color, alpha)
                );
                linkCounts[first]++;
                linkCounts[second]++;
            }
        }
    }

    boolean mousePressed(double mouseX, double mouseY, int button) {
        ensureScreenSize();
        if (button != 0 || !isMouseOver(mouseX, mouseY)) {
            return false;
        }
        dragging = true;
        velocityX = 0.0f;
        velocityY = 0.0f;
        dragOffsetX = (float) mouseX - posX;
        dragOffsetY = (float) mouseY - posY;
        dragHistory.clear();
        return true;
    }

    void mouseDragged(double mouseX, double mouseY) {
        if (!dragging) {
            return;
        }
        ensureScreenSize();
        float iconSize = settings.iconSize();
        float newX = (float) mouseX - dragOffsetX;
        float newY = (float) mouseY - dragOffsetY;
        posX = Math.max(0.0f, Math.min(screenWidth - iconSize, newX));
        posY = Math.max(0.0f, Math.min(screenHeight - iconSize, newY));
        dragHistory.addLast(new PositionRecord(posX, posY, System.currentTimeMillis()));
        if (dragHistory.size() > 5) {
            dragHistory.removeFirst();
        }
    }

    void mouseReleased(double mouseX, double mouseY, int button) {
        if (button != 0 || !dragging) {
            return;
        }
        dragging = false;
        calculateThrowVelocity();
    }

    void cancelDrag() {
        dragging = false;
    }

    boolean isDragging() {
        return dragging;
    }

    boolean isMouseOver(double mouseX, double mouseY) {
        ensureScreenSize();
        float iconSize = settings.iconSize();
        return mouseX >= posX
            && mouseX <= posX + iconSize
            && mouseY >= posY
            && mouseY <= posY + iconSize;
    }

    private void calculateThrowVelocity() {
        if (dragHistory.size() < 2) {
            return;
        }
        PositionRecord recent = dragHistory.getLast();
        PositionRecord older = dragHistory.getFirst();
        float timeDiff = (float) (recent.time - older.time) / TARGET_FRAME_MS;
        if (timeDiff <= 0.0f) {
            return;
        }
        velocityX = (recent.x - older.x) / timeDiff * 1.2f;
        velocityY = (recent.y - older.y) / timeDiff * 1.2f;
        float speed = (float) Math.sqrt(velocityX * velocityX + velocityY * velocityY);
        if (speed > MAX_THROW_SPEED) {
            velocityX = velocityX / speed * MAX_THROW_SPEED;
            velocityY = velocityY / speed * MAX_THROW_SPEED;
        }
    }

    private static float[] projectCube(float size, float rotationDegrees) {
        float yaw = (float) Math.toRadians(rotationDegrees);
        float pitch = (float) Math.toRadians(rotationDegrees * 0.7f);
        float cosYaw = (float) Math.cos(yaw);
        float sinYaw = (float) Math.sin(yaw);
        float cosPitch = (float) Math.cos(pitch);
        float sinPitch = (float) Math.sin(pitch);
        float[] projected = new float[16];
        float[] corners = {
            -0.5f, -0.5f, -0.5f,
            0.5f, -0.5f, -0.5f,
            0.5f, 0.5f, -0.5f,
            -0.5f, 0.5f, -0.5f,
            -0.5f, -0.5f, 0.5f,
            0.5f, -0.5f, 0.5f,
            0.5f, 0.5f, 0.5f,
            -0.5f, 0.5f, 0.5f
        };
        for (int index = 0; index < 8; index++) {
            float x = corners[index * 3];
            float y = corners[index * 3 + 1];
            float z = corners[index * 3 + 2];
            float rotatedX = x * cosYaw + z * sinYaw;
            float rotatedZ = -x * sinYaw + z * cosYaw;
            float rotatedY = y * cosPitch - rotatedZ * sinPitch;
            projected[index * 2] = rotatedX * size;
            projected[index * 2 + 1] = rotatedY * size;
        }
        return projected;
    }

    private static float[] projectPyramid(float size, float rotationDegrees) {
        float yaw = (float) Math.toRadians(rotationDegrees);
        float pitch = (float) Math.toRadians(rotationDegrees * 0.7f);
        float cosYaw = (float) Math.cos(yaw);
        float sinYaw = (float) Math.sin(yaw);
        float cosPitch = (float) Math.cos(pitch);
        float sinPitch = (float) Math.sin(pitch);
        float sqrt3 = (float) Math.sqrt(3.0);
        float sqrt6 = (float) Math.sqrt(6.0);
        float[] base = {
            0.0f, 0.0f, sqrt6 / 4.0f,
            -0.5f, -sqrt3 / 6.0f, -sqrt6 / 12.0f,
            0.5f, -sqrt3 / 6.0f, -sqrt6 / 12.0f,
            0.0f, sqrt3 / 3.0f, -sqrt6 / 12.0f
        };
        float[] projected = new float[8];
        for (int index = 0; index < 4; index++) {
            float x = base[index * 3] * size;
            float y = base[index * 3 + 1] * size;
            float z = base[index * 3 + 2] * size;
            float rotatedX = x * cosYaw + z * sinYaw;
            float rotatedZ = -x * sinYaw + z * cosYaw;
            float rotatedY = y * cosPitch - rotatedZ * sinPitch;
            projected[index * 2] = rotatedX;
            projected[index * 2 + 1] = rotatedY;
        }
        return projected;
    }

    private static Identifier[] buildModeTextures() {
        TrinketParticleMode[] modes = TrinketParticleMode.values();
        Identifier[] textures = new Identifier[modes.length];
        for (int index = 0; index < modes.length; index++) {
            String path = modes[index].texturePath();
            textures[index] = path == null
                ? null
                : Identifier.fromNamespaceAndPath(
                    "kuruma_features_hud",
                    PARTICLE_PATH + path
                );
        }
        return textures;
    }

    private static Identifier[] buildTextures(String folder, String[] names) {
        Identifier[] textures = new Identifier[names.length];
        for (int index = 0; index < names.length; index++) {
            textures[index] = Identifier.fromNamespaceAndPath(
                "kuruma_features_hud",
                PARTICLE_PATH + folder + "/" + names[index] + ".png"
            );
        }
        return textures;
    }

    /**
     * One GUI-space collision rectangle.
     *
     * @param minX left edge
     * @param minY top edge
     * @param maxX right edge
     * @param maxY bottom edge
     */
    record Rect(float minX, float minY, float maxX, float maxY) {
    }

    private record TrailFrame(float x, float y, long timestamp) {
    }

    private record PositionRecord(float x, float y, long time) {
    }
}
