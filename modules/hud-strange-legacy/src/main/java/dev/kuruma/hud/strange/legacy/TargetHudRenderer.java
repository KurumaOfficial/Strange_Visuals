package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.TargetHudView;
import dev.kuruma.render.Draw;
import dev.kuruma.render.TargetHudParticles;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * The reference's target card: the head, the name, the four armour pieces small under it, and the
 * health - one decimal at the right with a bar along the bottom, or, in the round style, a ring of
 * dots with the health inside. Health counts absorption and eases towards a change; the card fades
 * in and out with the target. While the layout is edited without a target, a skeleton stands in.
 *
 * <p>Every setting of the target HUD works here too, drawn in this style's way (ADR-0026): the scale,
 * the 3D mode placing the card on the target, how it comes and goes (scale, fade or both, with the
 * chosen curve and length), the background's opacity, the burst of particles from the head or the
 * health on a hit, the head reddening and shrinking when the target flinches, the held items in a
 * small card above, and a ring of dots beside the card filling while the target uses an item.
 */
final class TargetHudRenderer implements HudRenderer<TargetHudView> {

    private static final float LINE_WIDTH = 98;
    private static final float ROUND_WIDTH = 96;
    private static final float HEIGHT = 32;
    private static final float HEAD = 16;
    private static final float BAR = 3.5f;
    private static final float ARMOR_SCALE = 0.65f;
    private static final float ARMOR_STEP = 11.5f;
    private static final float CIRCLE = 22;
    private static final int SIZE = 5;
    private static final Identifier SKELETON = Identifier.withDefaultNamespace("textures/entity/skeleton/skeleton.png");
    private static final ItemStack[] PREVIEW_ARMOR = {
        new ItemStack(Items.NETHERITE_HELMET), new ItemStack(Items.NETHERITE_CHESTPLATE),
        new ItemStack(Items.NETHERITE_LEGGINGS), new ItemStack(Items.NETHERITE_BOOTS)};

    private final Kit kit;
    private final TargetHudParticles particles = new TargetHudParticles();
    private float shown;
    private float useShown;
    private long lastFrame;
    private int hits = -1;
    private float shownHealth = Float.NaN;
    private String healthOf = "";
    private long lastHealthUpdate;
    private boolean preview;

    TargetHudRenderer(Kit kit) {
        this.kit = kit;
    }

    private static boolean round(TargetHudView view) {
        return view.style() == TargetHudView.Style.ROUND;
    }

    @Override
    public void measure(TargetHudView view, HudBox box) {
        preview = view.name().isEmpty() && box.editing();
        float width = (round(view) ? ROUND_WIDTH : LINE_WIDTH) * view.scale();
        float height = HEIGHT * view.scale();
        box.size(width, height);
        if (view.worldAnchored()) {
            float x = view.worldCenterX();
            float y = view.worldCenterY(height);
            if (!Float.isNaN(x) && !Float.isNaN(y)) {
                box.pin(x - width / 2, y - height / 2);
            }
        }
    }

    private static float ease(TargetHudView.Easing easing, float t) {
        return switch (easing) {
            case LINEAR -> t;
            case EASE_IN_OUT -> t < 0.5f ? 2 * t * t : 1 - (-2 * t + 2) * (-2 * t + 2) / 2;
            case DECELERATE -> 1 - (1 - t) * (1 - t);
        };
    }

    @Override
    public void draw(GuiGraphics graphics, TargetHudView view, HudBox box) {
        long nanos = System.nanoTime();
        float frameMillis = lastFrame == 0 ? 0 : (nanos - lastFrame) / 1_000_000f;
        lastFrame = nanos;
        float step = frameMillis / Math.max(1, view.animationMillis());
        shown = view.showing() ? Math.min(1, shown + step) : Math.max(0, shown - step);
        useShown = view.usingItem() ? Math.min(1, useShown + frameMillis / 200) : Math.max(0, useShown - frameMillis / 200);
        kit.update();
        boolean round = round(view);
        float width = round ? ROUND_WIDTH : LINE_WIDTH;
        float health = preview ? 16 : health(view);
        float maxHealth = preview ? 20 : Math.max(1, view.maxHealth() + view.absorption());
        float progress = Math.max(0, Math.min(1, health / maxHealth));
        if (hits < 0) {
            hits = view.hits();
        } else if (hits != view.hits()) {
            hits = view.hits();
            if (view.particles()) {
                burst(view, round, width, progress);
            }
        }
        float centerX = box.x() + box.width() / 2;
        float centerY = box.y() + box.height() / 2;
        float eased = preview ? 1 : ease(view.easing(), shown);
        boolean scales = view.motion() != TargetHudView.Motion.FADE;
        boolean fades = view.motion() != TargetHudView.Motion.SCALE;
        float opacity = box.opacity() * (preview ? 0.95f : fades ? eased : 1);
        if (eased > 0.01f && opacity >= 0.02f && (preview || !view.name().isEmpty())) {
            float scale = view.scale() * (scales ? eased : 1);
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, centerY);
            graphics.pose().scale(scale, scale);
            graphics.pose().translate(-width / 2, -HEIGHT / 2);
            card(graphics, view, round, width, health, progress, opacity, box.opacity());
            graphics.pose().popMatrix();
        }
        if (!particles.isEmpty()) {
            graphics.pose().pushMatrix();
            graphics.pose().translate(centerX, centerY);
            graphics.pose().scale(view.scale(), view.scale());
            graphics.pose().translate(-width / 2, -HEIGHT / 2);
            particles.draw(graphics, view, kit.theme());
            graphics.pose().popMatrix();
        }
    }

    /** Particles from the head, or from the health: the bar's end, or the ring's arc end. */
    private void burst(TargetHudView view, boolean round, float width, float progress) {
        float x;
        float y;
        if (view.spawnAt() == TargetHudView.SpawnAt.HP_BAR) {
            if (round) {
                float circleX = width - 5 - CIRCLE - 1;
                double angle = -Math.PI / 2 + progress * Math.PI * 2;
                float middle = CIRCLE / 2 - 1.75f;
                x = circleX + CIRCLE / 2 + (float) Math.cos(angle) * middle;
                y = (HEIGHT - CIRCLE) / 2 + CIRCLE / 2 + (float) Math.sin(angle) * middle;
            } else {
                x = 5 + (width - 10) * progress;
                y = HEIGHT - 6 + BAR / 2;
            }
        } else {
            x = 5 + HEAD / 2;
            y = HEIGHT / 2;
        }
        particles.burst(view, kit.theme(), x, y);
    }

    private void card(GuiGraphics graphics, TargetHudView view, boolean round, float width, float health, float progress,
                      float opacity, float boxOpacity) {
        usingItem(graphics, view, opacity);
        held(graphics, view, width, opacity);
        kit.clientRect(graphics, 0, 0, width, HEIGHT, boxOpacity);
        // The background's opacity is the target HUD's; at its default (0.5) the reference's 150.
        Kit.round(graphics, 0, 0, width, HEIGHT, 5, kit.background(Math.min(255, Math.round(view.backAlpha() * 300)), opacity));
        float headX = 5;
        float headY = (HEIGHT - HEAD) / 2;
        if (preview) {
            graphics.blit(RenderPipelines.GUI_TEXTURED, SKELETON, (int) (headX + 1), (int) (headY + 1), 8, 8, 14, 14,
                8, 8, 64, 32, Kit.with(0xFFFFFF, 255, opacity));
        } else if (view.skin() != null) {
            int hurt = view.hurtTime();
            float squeeze = hurt > 0 ? (float) (1 - 0.075 * Math.sin(hurt / 10.0 * Math.PI)) : 1;
            int gb = Math.min(255, Math.round(255 / (1 + hurt / 4f)));
            graphics.pose().pushMatrix();
            graphics.pose().translate(headX + HEAD / 2, headY + HEAD / 2);
            graphics.pose().scale(squeeze, squeeze);
            Draw.face(graphics, view.skin(), -7, -7, 14, 0, Kit.with(0xFF0000 | gb << 8 | gb, 255, opacity));
            graphics.pose().popMatrix();
        }
        float textX = headX + HEAD + 5;
        float right = width - 5;
        float nameY = (HEIGHT - 17) / 2 + 7.5f;
        float armorY = (HEIGHT - HEAD) / 2 + (HEAD - 4) / 2;
        int text = kit.text(230, opacity);
        float maxName;
        if (round) {
            String hp = compact(health);
            float circleX = right - CIRCLE - 1;
            float circleY = (HEIGHT - CIRCLE) / 2;
            maxName = Math.max(18, circleX - textX - 3);
            ring(graphics, circleX, circleY, progress, opacity);
            float lineHeight = dev.kuruma.render.Fonts.lineHeight(dev.kuruma.render.FontFamily.RUBIK_MEDIUM, SIZE);
            float ascent = dev.kuruma.render.Fonts.ascent(dev.kuruma.render.FontFamily.RUBIK_MEDIUM, SIZE);
            float hpY = circleY + (CIRCLE - lineHeight) / 2 + ascent + 0.5f;
            Kit.text(graphics, SIZE, hp, circleX + CIRCLE / 2 - Kit.width(SIZE, hp) / 2, hpY, text);
        } else {
            String hp = oneDecimal(health);
            float hpX = right - Kit.width(SIZE, hp);
            maxName = Math.max(18, hpX - textX - 4);
            Kit.text(graphics, SIZE, hp, hpX, nameY - 0.2f, text);
        }
        String name = preview ? kit.tr("target_preview") : Kit.trim(view.name(), maxName, SIZE);
        Kit.text(graphics, SIZE, name, textX, nameY, text);
        for (int slot = 0; slot < 4; slot++) {
            Kit.item(graphics, preview ? PREVIEW_ARMOR[slot] : view.armor(slot), textX + slot * ARMOR_STEP, armorY,
                ARMOR_SCALE);
        }
        if (!round) {
            float barWidth = width - 10;
            Kit.round(graphics, 5, HEIGHT - 6, barWidth, BAR, 2, kit.text(55, opacity));
            float fill = barWidth * progress;
            if (fill > 0.01f) {
                Kit.round(graphics, 5, HEIGHT - 6, Math.min(Math.max(fill, BAR), barWidth), BAR, 2, kit.text(235, opacity));
            }
        }
    }

    /** The held items, main hand then off hand, small in a card centred above. */
    private void held(GuiGraphics graphics, TargetHudView view, float width, float opacity) {
        java.util.List<ItemStack> items = new java.util.ArrayList<>(2);
        for (ItemStack stack : view.equipment()) {
            if (items.size() < 2 && !stack.isEmpty() && !isArmor(view, stack)) {
                items.add(stack);
            }
        }
        if (items.isEmpty() || preview) {
            return;
        }
        float cardWidth = items.size() * ARMOR_STEP + 4;
        float x = width / 2 - cardWidth / 2;
        float y = -ARMOR_STEP - 3;
        Kit.round(graphics, x, y, cardWidth, ARMOR_STEP + 1, 3, kit.background(Math.min(255, Math.round(view.backAlpha() * 300)),
            opacity));
        for (int i = 0; i < items.size(); i++) {
            Kit.item(graphics, items.get(i), x + 2 + i * ARMOR_STEP, y + 1, ARMOR_SCALE);
        }
    }

    private static boolean isArmor(TargetHudView view, ItemStack stack) {
        for (int slot = 0; slot < 4; slot++) {
            if (view.armor(slot) == stack) {
                return true;
            }
        }
        return false;
    }

    /** While the target uses an item: a round card left of the card with a ring of dots filling, the item inside. */
    private void usingItem(GuiGraphics graphics, TargetHudView view, float opacity) {
        ItemStack item = view.usedItem();
        if (useShown <= 0 || item.isEmpty() || preview) {
            return;
        }
        float eased = ease(TargetHudView.Easing.DECELERATE, useShown);
        float x = -(CIRCLE + 4) * eased;
        float y = (HEIGHT - CIRCLE) / 2;
        float fade = opacity * eased;
        Kit.round(graphics, x, y, CIRCLE, CIRCLE, CIRCLE / 2, kit.background(Math.min(255, Math.round(view.backAlpha() * 300)),
            fade));
        float cx = x + CIRCLE / 2;
        float cy = y + CIRCLE / 2;
        arc(graphics, cx, cy, CIRCLE / 2, CIRCLE / 2 - 2.5f, 1, kit.text(38, fade));
        if (view.useProgress() > 0.005f) {
            arc(graphics, cx, cy, CIRCLE / 2, CIRCLE / 2 - 2.5f, Math.min(1, view.useProgress()), kit.text(235, fade));
        }
        Kit.item(graphics, item, cx - 6, cy - 6, 0.75f);
    }

    /** Health with absorption, easing towards a change at the reference's rate; a new target starts at its value. */
    private float health(TargetHudView view) {
        float real = view.baseHealth() + view.absorption();
        long now = System.currentTimeMillis();
        if (!view.name().equals(healthOf) || Float.isNaN(shownHealth)) {
            healthOf = view.name();
            shownHealth = real;
        } else {
            float seconds = Math.min((now - lastHealthUpdate) / 1000f, 0.1f);
            shownHealth += (real - shownHealth) * (1 - (float) Math.exp(-8.0 * seconds));
        }
        lastHealthUpdate = now;
        return shownHealth;
    }

    /** The reference's ring: a faint full circle of dots and a bright arc of them from the top, clockwise. */
    private void ring(GuiGraphics graphics, float x, float y, float progress, float opacity) {
        float cx = x + CIRCLE / 2;
        float cy = y + CIRCLE / 2;
        float outer = CIRCLE / 2;
        float inner = outer - 3.5f;
        Kit.round(graphics, x + 3, y + 3, CIRCLE - 6, CIRCLE - 6, (CIRCLE - 6) / 2, kit.background(110, opacity));
        arc(graphics, cx, cy, outer, inner, 1, kit.text(38, opacity));
        if (progress > 0.005f) {
            arc(graphics, cx, cy, outer, inner, progress, kit.text(235, opacity));
        }
    }

    private static void arc(GuiGraphics graphics, float cx, float cy, float outer, float inner, float end, int color) {
        int steps = Math.max(6, (int) (72 * end));
        float dot = (outer - inner) * 0.92f;
        float middle = (outer + inner) / 2;
        for (int i = 0; i <= steps; i++) {
            double angle = -Math.PI / 2 + end * (i / (float) steps) * Math.PI * 2;
            float dotX = cx + (float) Math.cos(angle) * middle - dot / 2;
            float dotY = cy + (float) Math.sin(angle) * middle - dot / 2;
            Kit.round(graphics, dotX, dotY, dot, dot, dot / 2, color);
        }
    }

    private static String compact(float value) {
        if (!Float.isFinite(value)) {
            return "0";
        }
        int rounded = Math.round(value);
        if (Math.abs(value - rounded) < 0.05f) {
            return Integer.toString(rounded);
        }
        String decimal = oneDecimal(value);
        return decimal.length() > 4 ? Integer.toString(rounded) : decimal;
    }

    private static String oneDecimal(float value) {
        if (!Float.isFinite(value)) {
            return "0.0";
        }
        int rounded = Math.round(value * 10);
        return rounded / 10 + "." + Math.abs(rounded % 10);
    }
}
