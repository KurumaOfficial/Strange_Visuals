package dev.kuruma.features.visuals;

import dev.kuruma.api.anim.ParticleKind;
import dev.kuruma.api.client.ClientTheme;
import dev.kuruma.api.client.InventoryOverlays;
import dev.kuruma.api.client.Sounds;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.render.Draw;
import dev.kuruma.render.GuiParticles;
import dev.kuruma.render.GuiTexture;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The reference's Trinket: a toy in the survival inventory that falls, bounces off the screen's
 * edges and the inventory's panels, and can be grabbed and thrown. Fast enough, it leaves a
 * glowing trail; each hard bounce plays a sound and sets off a burst of flat particles. Physics
 * run in GUI units, scaled by the time since the last frame against a 60 fps frame, as the
 * reference; the trinket keeps its place between openings of the inventory.
 */
public final class TrinketFeature extends Feature implements InventoryOverlays.Overlay {

    public enum ColorMode { SYNC, CUSTOM }

    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public enum ColorAnimation { WAVE, VERTEX }

    /** The trinket's looks, in the reference's order. */
    public enum Icon { ATOM, BALL, BANANA, CAT, DONUT, FLAME, FLOWER, GEM, GHOST, MCTIERS }

    /** The bounce sounds, in the reference's order, with their names in the client's sounds. */
    public enum Sound {
        DEFAULT("trinket_hit"), EIGHT_BIT("8bit"), GLASS("glass"), DRUM_BASS("drum_bass"), AIMBOOSTER("aimbooster_hit"),
        PLASTIC("plastic_ball"), BLIP("blip"), POP("pop");

        final String sound;

        Sound(String sound) {
            this.sound = sound;
        }
    }

    private static final float FRAME_MILLIS = 16.67f;
    private static final long PARTICLE_STEP_NANOS = 1_000_000_000L / 60;
    private static final long TRAIL_INTERVAL_MILLIS = 16;
    private static final long SOUND_COOLDOWN_MILLIS = 100;
    private static final float REST_SPEED = 0.5f;
    private static final float LOUD_BOUNCE_SPEED = 2.0f;
    private static final float MAX_THROW_SPEED = 25f;
    private static final int TRAIL_STEPS = 4;
    private static final GuiTexture BLOOM = GuiTexture.classpath("/assets/kuruma/textures/particles/bloom.png");
    private static final Map<Icon, GuiTexture> ICONS = new EnumMap<>(Icon.class);

    static {
        for (Icon icon : Icon.values()) {
            ICONS.put(icon, GuiTexture.classpath("/assets/kuruma/textures/trinket/" + icon.name().toLowerCase(Locale.ROOT) + ".png"));
        }
    }

    private final GroupSetting physics = settings().group("physics");
    private final FloatSetting gravity = settings().in(physics).floating("gravity", 0.5f, 0.0f, 2.0f);
    private final FloatSetting weight = settings().in(physics).floating("weight", 1.0f, 0.0f, 1.5f);
    private final FloatSetting friction = settings().in(physics).floating("friction", 0.98f, 0.8f, 1.0f);
    private final FloatSetting bounce = settings().in(physics).floating("bounce", 0.7f, 0.0f, 1.0f);
    private final FloatSetting groundFriction = settings().in(physics).floating("groundfriction", 0.9f, 0.7f, 1.0f);
    private final GroupSetting trail = settings().group("trail");
    private final BooleanSetting trailOn = settings().in(trail).bool("enabletrail", true);
    private final EnumSetting<ColorMode> trailColorMode = settings().in(trail).when(() -> trailOn.get())
        .enumValue("trailcolormode", ColorMode.class, ColorMode.SYNC);
    private final ColorSetting trailColor = settings().in(trail)
        .when(() -> trailOn.get() && trailColorMode.value() == ColorMode.CUSTOM).color("trailcolor", 0xFFFFFFFF);
    private final FloatSetting minSpeed = settings().in(trail).when(() -> trailOn.get()).floating("minspeed", 0.5f, 0.1f, 5.0f);
    private final IntSetting trailLength = settings().in(trail).when(() -> trailOn.get()).integer("traillength", 15, 5, 30);
    private final FloatSetting trailSize = settings().in(trail).when(() -> trailOn.get())
        .floating("trailsizemodifier", 1.0f, 0.5f, 2.0f);
    private final GroupSetting appearance = settings().group("appearance");
    private final EnumSetting<Icon> icon = settings().in(appearance).enumValue("icontype", Icon.class, Icon.ATOM);
    private final EnumSetting<ColorMode> iconColorMode = settings().in(appearance)
        .enumValue("iconcolormode", ColorMode.class, ColorMode.SYNC);
    private final ColorSetting iconColor = settings().in(appearance)
        .when(() -> iconColorMode.value() == ColorMode.CUSTOM).color("iconcolor", 0xFFFFFFFF);
    private final IntSetting iconSize = settings().in(appearance).integer("iconsize", 16, 8, 32);
    private final GroupSetting soundGroup = settings().group("sound");
    private final EnumSetting<Sound> sound = settings().in(soundGroup).enumValue("soundtype", Sound.class, Sound.DEFAULT);
    private final FloatSetting volume = settings().in(soundGroup).floating("soundvolume", 1.0f, 0.0f, 2.0f);
    private final GroupSetting particleGroup = settings().group("particles");
    private final BooleanSetting particlesOn = settings().in(particleGroup).bool("enableparticles", true);
    private final MultiSelectSetting<ParticleKind> kinds = settings().in(particleGroup).when(() -> particlesOn.get())
        .multiSelect("particlemode", ParticleKind.class, List.of(ParticleKind.values()),
            List.of(ParticleKind.BLOOM, ParticleKind.STARS));
    private final IntSetting particleCount = settings().in(particleGroup).when(() -> particlesOn.get())
        .integer("particlecount", 7, 1, 20);
    private final IntSetting particleSize = settings().in(particleGroup).when(() -> particlesOn.get())
        .integer("particlesize", 6, 4, 10);
    private final FloatSetting particleSpeed = settings().in(particleGroup).when(() -> particlesOn.get())
        .floating("particlespeed", 3.0f, 1.0f, 10.0f);
    private final FloatSetting particleRadius = settings().in(particleGroup).when(() -> particlesOn.get())
        .floating("particlemaxradius", 50.0f, 20.0f, 100.0f);
    private final FloatSetting particleLifetime = settings().in(particleGroup).when(() -> particlesOn.get())
        .floating("particlelifetime", 2.0f, 0.5f, 5.0f);
    private final GroupSetting particleColor = settings().when(() -> particlesOn.get()).group("particlecolor");
    private final EnumSetting<ColorMode> particleColorMode = settings().in(particleColor)
        .enumValue("particlecolormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> particleColorCount = settings().in(particleColor)
        .when(() -> particleColorMode.value() == ColorMode.CUSTOM).enumValue("particlecolorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting particleColors = settings().in(particleColor)
        .when(() -> particleColorMode.value() == ColorMode.CUSTOM)
        .multiColor("particlecolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorAnimation> particleAnimation = settings().in(particleColor)
        .when(() -> particleColorMode.value() == ColorMode.CUSTOM)
        .enumValue("particlecoloranimation", ColorAnimation.class, ColorAnimation.WAVE);
    private final GroupSetting network = settings()
        .when(() -> particlesOn.get() && kinds.value().selected().contains(ParticleKind.NETWORK2D)).group("network");
    private final FloatSetting linkDistance = settings().in(network).floating("linkdistance", 50.0f, 10.0f, 150.0f);
    private final IntSetting maxLinks = settings().in(network).integer("maxlinks", 3, 1, 10);

    private final GuiParticles particles = new GuiParticles(PARTICLE_STEP_NANOS);
    private final Deque<Point> trailPoints = new ArrayDeque<>();
    private final Deque<Point> dragHistory = new ArrayDeque<>();
    private InventoryOverlays overlays;
    private ClientTheme theme;
    private Sounds sounds;
    private boolean placed;
    private float x;
    private float y;
    private float velocityX;
    private float velocityY;
    private float speed;
    private boolean dragging;
    private float grabX;
    private float grabY;
    private float screenWidth;
    private float screenHeight;
    private long lastFrame;
    private long lastTrailPoint;
    private long lastSound;

    public TrinketFeature() {
        super("trinket", FeatureCategory.OTHER);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        theme = services.require(ClientTheme.class);
        sounds = services.require(Sounds.class);
        overlays = services.require(InventoryOverlays.class);
        overlays.add(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overlays != null) {
            overlays.remove(this);
        }
        dragging = false;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, List<InventoryOverlays.Solid> solids) {
        var window = Minecraft.getInstance().getWindow();
        screenWidth = window.getGuiScaledWidth();
        screenHeight = window.getGuiScaledHeight();
        long now = System.currentTimeMillis();
        if (!placed) {
            placed = true;
            x = screenWidth / 2f - iconSize.get() / 2f;
            y = 10;
            lastFrame = now;
            lastTrailPoint = now;
        }
        float frames = (now - lastFrame) / FRAME_MILLIS;
        lastFrame = now;
        recordTrail(now);
        step(Math.min(frames, 3.0f), solids);
        drawTrail(graphics);
        particles.draw(graphics, linkDistance.get(), maxLinks.get(), accent());
        int tint = iconColorMode.value() == ColorMode.CUSTOM ? iconColor.get() : accent();
        Draw.sprite(graphics, ICONS.get(icon.value()), x, y, iconSize.get(), iconSize.get(), tint);
    }

    private int accent() {
        return theme.accent() | 0xFF000000;
    }

    // --- physics ---------------------------------------------------------------------------------

    private void step(float frames, List<InventoryOverlays.Solid> solids) {
        if (dragging) {
            speed = 0;
            return;
        }
        float size = iconSize.get();
        boolean onGround = y >= screenHeight - size - 0.1f;
        if (!onGround || Math.abs(velocityY) > REST_SPEED) {
            velocityY += gravity.get() * weight.get() * frames;
        } else {
            velocityY = 0;
            y = screenHeight - size;
        }
        x += velocityX * frames;
        y += velocityY * frames;
        float drag = (float) Math.pow(friction.get(), frames);
        velocityX *= drag;
        velocityY *= drag;
        bounceOffEdges(size);
        for (InventoryOverlays.Solid solid : solids) {
            bounceOff(solid, size);
        }
        if (onGround && Math.abs(velocityY) < REST_SPEED) {
            velocityX *= (float) Math.pow(groundFriction.get(), frames);
        }
        speed = (float) Math.sqrt(velocityX * velocityX + velocityY * velocityY);
    }

    private void bounceOffEdges(float size) {
        float rebound = bounce.get();
        if (x <= 0) {
            x = 0;
            hit(Math.abs(velocityX));
            velocityX = Math.abs(velocityX) * rebound;
        } else if (x >= screenWidth - size) {
            x = screenWidth - size;
            hit(Math.abs(velocityX));
            velocityX = -Math.abs(velocityX) * rebound;
        }
        if (y <= 0) {
            y = 0;
            hit(Math.abs(velocityY));
            velocityY = Math.abs(velocityY) * rebound;
        } else if (y >= screenHeight - size) {
            y = screenHeight - size;
            if (Math.abs(velocityY) < REST_SPEED) {
                velocityY = 0;
            } else {
                hit(Math.abs(velocityY));
                velocityY = -Math.abs(velocityY) * rebound;
            }
        }
    }

    /** Pushes the trinket out of {@code solid} through the nearest side and turns it back. */
    private void bounceOff(InventoryOverlays.Solid solid, float size) {
        if (x + size <= solid.left() || x >= solid.right() || y + size <= solid.top() || y >= solid.bottom()) {
            return;
        }
        float left = Math.abs(x + size - solid.left());
        float right = Math.abs(x - solid.right());
        float top = Math.abs(y + size - solid.top());
        float bottom = Math.abs(y - solid.bottom());
        float nearest = Math.min(Math.min(left, right), Math.min(top, bottom));
        float rebound = bounce.get();
        if (nearest == left) {
            x = solid.left() - size;
            hit(Math.abs(velocityX));
            velocityX *= -rebound;
        } else if (nearest == right) {
            x = solid.right();
            hit(Math.abs(velocityX));
            velocityX *= -rebound;
        } else if (nearest == top) {
            y = solid.top() - size;
            hit(Math.abs(velocityY));
            velocityY *= -rebound;
        } else {
            y = solid.bottom();
            hit(Math.abs(velocityY));
            velocityY *= -rebound;
        }
    }

    /** A bounce at {@code impact} speed along its axis: hard ones sound and burst. */
    private void hit(float impact) {
        if (impact <= LOUD_BOUNCE_SPEED) {
            return;
        }
        playBounce();
        burst();
    }

    private void playBounce() {
        long now = System.currentTimeMillis();
        if (now - lastSound < SOUND_COOLDOWN_MILLIS) {
            return;
        }
        // As the reference, loudness follows the speed after the last step, before this bounce.
        float loudness = Math.min(speed / 10f, 1.0f) * volume.get();
        if (loudness > 0.05f) {
            sounds.play(sound.value().sound, loudness, 0.8f + ThreadLocalRandom.current().nextFloat() * 0.4f);
            lastSound = now;
        }
    }

    private void burst() {
        List<ParticleKind> selected = kinds.value().selected();
        if (!particlesOn.get() || selected.isEmpty()) {
            return;
        }
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int[] custom = customColors();
        long now = System.currentTimeMillis();
        float half = iconSize.get() / 2f;
        for (int i = 0; i < particleCount.get(); i++) {
            ParticleKind kind = selected.get(random.nextInt(selected.size()));
            double angle = random.nextDouble() * Math.PI * 2;
            double launch = (random.nextDouble() * 2 + 1) * particleSpeed.get();
            int color;
            if (custom.length > 0) {
                if (particleAnimation.value() == ColorAnimation.VERTEX) {
                    color = custom[i % custom.length];
                } else {
                    float phase = (now / 1000f + i * 0.1f) % 1.0f;
                    color = custom[(int) (phase * custom.length)];
                }
            } else {
                color = accent();
            }
            // The reference steps these once a frame with four times the lifetime; here that is 60 steps a second.
            particles.spawn(kind, x + half, y + half, (float) (Math.cos(angle) * launch), (float) (Math.sin(angle) * launch),
                particleSize.get(), color, particleLifetime.get() * 4, particleSpeed.get(), particleRadius.get());
        }
    }

    private int[] customColors() {
        if (particleColorMode.value() != ColorMode.CUSTOM) {
            return new int[0];
        }
        MultiColor value = particleColors.value();
        int[] result = new int[particleColorCount.value().ordinal() + 1];
        for (int i = 0; i < result.length; i++) {
            result[i] = value.get(i);
        }
        return result;
    }

    // --- trail -----------------------------------------------------------------------------------

    private record Point(float x, float y, long time) {
    }

    private void recordTrail(long now) {
        if (now - lastTrailPoint >= TRAIL_INTERVAL_MILLIS) {
            trailPoints.addFirst(new Point(x, y, now));
            lastTrailPoint = now;
        }
        long maxAge = trailLength.get() * TRAIL_INTERVAL_MILLIS;
        while (!trailPoints.isEmpty() && now - trailPoints.getLast().time() > maxAge) {
            trailPoints.removeLast();
        }
    }

    /**
     * Glows along the recent positions, newest first, with four points between each pair; they
     * shrink and thin towards the tail and with less speed, and are screened onto the inventory.
     */
    private void drawTrail(GuiGraphics graphics) {
        if (!trailOn.get() || trailPoints.isEmpty() || speed < minSpeed.get()) {
            return;
        }
        float speedFactor = Math.min(speed / 10f, 1f);
        int color = trailColorMode.value() == ColorMode.CUSTOM ? trailColor.get() : accent();
        int total = trailPoints.size() * (TRAIL_STEPS + 1) + TRAIL_STEPS;
        int index = 0;
        float fromX = x;
        float fromY = y;
        trailPoint(graphics, fromX, fromY, index++, total, speedFactor, color);
        for (Iterator<Point> it = trailPoints.iterator(); it.hasNext(); ) {
            Point point = it.next();
            for (int j = 1; j <= TRAIL_STEPS; j++) {
                float t = (float) j / (TRAIL_STEPS + 1);
                trailPoint(graphics, fromX + (point.x() - fromX) * t, fromY + (point.y() - fromY) * t, index++, total,
                    speedFactor, color);
            }
            trailPoint(graphics, point.x(), point.y(), index++, total, speedFactor, color);
            fromX = point.x();
            fromY = point.y();
        }
    }

    private void trailPoint(GuiGraphics graphics, float px, float py, int index, int total, float speedFactor, int color) {
        float progress = (float) index / total;
        float size = iconSize.get() * (1 - progress * 0.66f) * speedFactor * trailSize.get() + 10;
        int alpha = (int) ((1.0f - progress) * speedFactor * 0.8f * 255);
        if (alpha <= 0) {
            return;
        }
        float half = iconSize.get() / 2f;
        Draw.screenSprite(graphics, BLOOM, px + half - size / 2, py + half - size / 2, size, size,
            (alpha << 24) | (color & 0xFFFFFF));
    }

    // --- mouse -----------------------------------------------------------------------------------

    private boolean over(double mouseX, double mouseY) {
        float size = iconSize.get();
        return mouseX >= x && mouseX <= x + size && mouseY >= y && mouseY <= y + size;
    }

    @Override
    public boolean press(double mouseX, double mouseY, int button) {
        if (button == 0 && over(mouseX, mouseY)) {
            dragging = true;
            velocityX = 0;
            velocityY = 0;
            grabX = (float) (mouseX - x);
            grabY = (float) (mouseY - y);
            dragHistory.clear();
        }
        return over(mouseX, mouseY);
    }

    @Override
    public void drag(double mouseX, double mouseY, int button) {
        if (!dragging) {
            return;
        }
        float size = iconSize.get();
        x = Math.max(0, Math.min(screenWidth - size, (float) mouseX - grabX));
        y = Math.max(0, Math.min(screenHeight - size, (float) mouseY - grabY));
        dragHistory.add(new Point(x, y, System.currentTimeMillis()));
        if (dragHistory.size() > 5) {
            dragHistory.removeFirst();
        }
    }

    @Override
    public void release(double mouseX, double mouseY, int button) {
        if (button != 0 || !dragging) {
            return;
        }
        dragging = false;
        if (dragHistory.size() < 2) {
            return;
        }
        // Thrown with the motion of the last few drag positions, a little stronger, up to a limit.
        Point recent = dragHistory.getLast();
        Point older = dragHistory.getFirst();
        float frames = (recent.time() - older.time()) / FRAME_MILLIS;
        if (frames > 0) {
            velocityX = (recent.x() - older.x()) / frames * 1.2f;
            velocityY = (recent.y() - older.y()) / frames * 1.2f;
            float thrown = (float) Math.sqrt(velocityX * velocityX + velocityY * velocityY);
            if (thrown > MAX_THROW_SPEED) {
                velocityX = velocityX / thrown * MAX_THROW_SPEED;
                velocityY = velocityY / thrown * MAX_THROW_SPEED;
            }
        }
    }
}
