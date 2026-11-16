package dev.kuruma.hud.strange.legacy;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.TargetHudView;
import dev.kuruma.render.Draw;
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
 * <p>The target HUD's own scale applies; its 3D mode places the card on the target.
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
    private final Kit.Clock clock = new Kit.Clock();
    private float alpha;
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
        float frames = clock.frames();
        preview = view.name().isEmpty() && box.editing();
        alpha = view.showing() ? Kit.lerp(alpha, 1, 0.18f, frames) : Kit.lerp(alpha, 0, 0.12f, frames);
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

    @Override
    public void draw(GuiGraphics graphics, TargetHudView view, HudBox box) {
        float opacity = box.opacity() * (preview ? 0.95f : alpha);
        if (opacity < 0.02f || !preview && view.name().isEmpty()) {
            return;
        }
        kit.update();
        boolean round = round(view);
        float width = round ? ROUND_WIDTH : LINE_WIDTH;
        graphics.pose().pushMatrix();
        graphics.pose().translate(box.x(), box.y());
        graphics.pose().scale(view.scale(), view.scale());
        kit.clientRect(graphics, 0, 0, width, HEIGHT, box.opacity());
        Kit.round(graphics, 0, 0, width, HEIGHT, 5, kit.background(150, opacity));
        float headX = 5;
        float headY = (HEIGHT - HEAD) / 2;
        if (preview) {
            graphics.blit(RenderPipelines.GUI_TEXTURED, SKELETON, (int) (headX + 1), (int) (headY + 1), 8, 8, 14, 14,
                8, 8, 64, 32, Kit.with(0xFFFFFF, 255, opacity));
        } else if (view.skin() != null) {
            Draw.face(graphics, view.skin(), (int) (headX + 1), (int) (headY + 1), 14, 0, Kit.with(0xFFFFFF, 255, opacity));
        }
        float health = preview ? 16 : health(view);
        float maxHealth = preview ? 20 : Math.max(1, view.maxHealth() + view.absorption());
        float progress = Math.max(0, Math.min(1, health / maxHealth));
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
        graphics.pose().popMatrix();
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
