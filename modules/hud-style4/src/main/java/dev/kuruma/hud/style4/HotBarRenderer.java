package dev.kuruma.hud.style4;

import dev.kuruma.render.Argb;
import dev.kuruma.api.hud.HotBarView;
import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.render.Draw;
import java.util.Locale;
import net.minecraft.client.AttackIndicatorStatus;
import dev.kuruma.render.hud.HotbarSelection;
import dev.kuruma.render.hud.SlotHighlight;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

/**
 * The hotbar in style 4's way; the reference has none (ADR-0026). It stands where vanilla's does,
 * the items where vanilla puts them, so the hand finds them as ever: a panel round the nine slots,
 * the selected one a light control panel; the offhand in a panel of its own on the other side;
 * the attack indicator, when the game puts it by the hotbar, a panel filling upwards.
 *
 * <p>The element also takes over what vanilla draws round its hotbar, in style 4's text: the
 * experience level (13, green) over vanilla's experience bar or this style's own; the held item's
 * name and the action bar (13, in their own colours) fading as vanilla's. With binds each slot
 * shows its key small in its corner. In the "bars" mode health, absorption and armour stand on the
 * left and food and air on the right as the target HUD's bar - a faint panel, a fill in the bar's
 * colour with its white outline - each with its value when asked, glowing when asked; with the
 * experience bar on, this style draws it the same way.
 */
final class HotBarRenderer implements HudRenderer<HotBarView> {

    private static final int LEVEL = 0xFF80FF20;
    private static final int XP = 0xFF55FF55;

    private final Look look;
    private long last;
    private float health = Float.NaN;
    private float absorption;
    private float armor;
    private float food;
    private float air;

    HotBarRenderer(Look look) {
        this.look = look;
    }

    @Override
    public void measure(HotBarView view, HudBox box) {
        var window = Minecraft.getInstance().getWindow();
        box.size(182, 22);
        box.pin(window.getGuiScaledWidth() / 2 - 91, window.getGuiScaledHeight() - 22);
    }

    @Override
    public void draw(GuiGraphics graphics, HotBarView view, HudBox box) {
        Minecraft minecraft = Minecraft.getInstance();
        long nanos = System.nanoTime();
        float frames = last == 0 ? 1 : Math.min(60, (nanos - last) / (1e9f / 60));
        last = nanos;
        float opacity = box.opacity();
        int width = graphics.guiWidth();
        int height = graphics.guiHeight();
        int centerX = width / 2;
        float s = Look.scale();
        float u = 1 / s;

        if (view.showSlots()) {
            long millis = System.currentTimeMillis();
            look.beginAt(graphics, centerX - 91, height - 22, opacity);
            look.panel(0, 0, 182 * u, 22 * u, 8, 1);
            int slot = view.selectedSlot();
            look.control((1 + HotbarSelection.position(minecraft.player, slot, slot) * 20) * u, 1 * u, 20 * u, 20 * u, 6, 1);
            ItemStack offhand = view.offhand();
            float offhandX = view.rightHanded() ? -29 : 189;
            if (!offhand.isEmpty()) {
                look.panel(offhandX * u, 0, 22 * u, 22 * u, 8, 1);
            }
            float attack = attack(minecraft);
            float attackX = view.rightHanded() ? 188 : -24;
            if (attack < 1) {
                look.panel(attackX * u, 2 * u, 18 * u, 18 * u, 6, 1);
                float filled = 14 * attack;
                if (filled > 0.01f) {
                    look.fill((attackX + 4) * u, (18 - filled) * u, 10 * u, filled * u, 3, look.accent() | 0xFF000000);
                }
            }
            look.end();

            for (int i = 0; i < 9; i++) {
                int x = centerX - 90 + i * 20 + 2;
                int y = height - 19;
                ItemStack stack = view.slot(i);
                SlotHighlight.under(graphics, view, stack, x, y, opacity, millis);
                graphics.renderItem(stack, x, y);
                SlotHighlight.over(graphics, view, stack, x, y, millis);
                graphics.renderItemDecorations(minecraft.font, stack, x, y);
            }
            if (!offhand.isEmpty()) {
                int x = centerX - 91 + (int) offhandX + 3;
                SlotHighlight.under(graphics, view, offhand, x, height - 19, opacity, millis);
                graphics.renderItem(offhand, x, height - 19);
                SlotHighlight.over(graphics, view, offhand, x, height - 19, millis);
                graphics.renderItemDecorations(minecraft.font, offhand, x, height - 19);
            }
            if (view.showBinds()) {
                graphics.nextStratum();
                look.beginAt(graphics, centerX - 91, height - 22, opacity);
                for (int i = 0; i < 9; i++) {
                    String bind = view.bind(i);
                    if (!bind.isEmpty() && !bind.equalsIgnoreCase("NONE")) {
                        look.text(9, bind.toUpperCase(Locale.ROOT), (1 + i * 20 + 2) * u, 2 * u, Look.WHITE, 0.75f);
                    }
                }
                look.end();
            }
        }

        boolean bars = view.statusMode() == HotBarView.StatusMode.BARS && view.survival();
        boolean ownExperience = bars && view.experienceBar();
        look.beginAt(graphics, 0, 0, opacity);
        if (view.survival()) {
            if (ownExperience) {
                experience(view, centerX * u, (height - 29) * u, u);
            } else {
                vanillaExperience(graphics, view, width, height);
            }
            if (view.experienceLevel() > 0) {
                String level = Integer.toString(view.experienceLevel());
                look.text(13, level, centerX * u - look.width(13, level) / 2, Look.centered(13, (height - 31.5f) * u), LEVEL, 1);
            }
        }
        if (bars) {
            bars(view, centerX, height, u, frames);
        }
        Component held = view.heldName();
        if (held != null && view.heldNameAlpha() > 0.004f) {
            float y = Look.centered(13, (height - 55.5f + (view.survival() ? 0 : 14)) * u);
            look.text(13, held, centerX * u - look.width(13, held) / 2, y, Look.WHITE, view.heldNameAlpha());
        }
        Component message = view.actionBar();
        if (message != null && view.actionBarAlpha() > 0.03f) {
            float y = Look.centered(13, (height - 68.5f) * u);
            look.text(13, message, centerX * u - look.width(13, message) / 2, y, Look.WHITE, view.actionBarAlpha());
        }
        look.end();
    }

    private static float attack(Minecraft minecraft) {
        if (minecraft.player == null || minecraft.options.attackIndicator().get() != AttackIndicatorStatus.HOTBAR) {
            return 1;
        }
        return minecraft.player.getAttackStrengthScale(0);
    }

    /** Vanilla's experience bar, where this style does not draw its own. */
    private void vanillaExperience(GuiGraphics graphics, HotBarView view, int width, int height) {
        look.end();
        int left = (width - 182) / 2;
        int top = height - 29;
        graphics.blitSprite(net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED,
            net.minecraft.resources.Identifier.withDefaultNamespace("hud/experience_bar_background"), left, top, 182, 5);
        int filled = (int) (view.experienceProgress() * 183.0f);
        if (filled > 0) {
            graphics.blitSprite(net.minecraft.client.renderer.RenderPipelines.GUI_TEXTURED,
                net.minecraft.resources.Identifier.withDefaultNamespace("hud/experience_bar_progress"), 182, 5, 0, 0, left, top,
                filled, 5);
        }
        look.beginAt(graphics, 0, 0, look.opacity);
    }

    /** The experience bar as this style's bars, 182 by 5 where vanilla's stands. */
    private void experience(HotBarView view, float x, float y, float u) {
        float left = x - 91 * u;
        float width = 182 * u;
        float height = 5 * u;
        look.panel(left, y, width, height, height / 2, 0.3f);
        float fill = width * Math.max(0, Math.min(1, view.experienceProgress()));
        if (fill > 0.01f) {
            fill = Math.max(fill, height);
            glow(view, left, y, fill, height, XP);
            look.fill(left, y, fill, height, height / 2, XP);
            look.outline(left, y, fill, height, height / 2, 1);
        }
    }

    private void bars(HotBarView view, int centerX, int height, float u, float frames) {
        if (Float.isNaN(health)) {
            health = view.health();
            absorption = view.absorption();
            armor = view.armor();
            food = view.food();
            air = view.air();
        }
        health = ease(health, view.health(), frames);
        absorption = ease(absorption, view.absorption(), frames);
        armor = ease(armor, view.armor(), frames);
        food = ease(food, view.food(), frames);
        air = ease(air, view.air(), frames);
        float left = (centerX - 91) * u;
        float right = (centerX + 91 - 81) * u;
        float y = (height - 43) * u;
        float step = 15 * u;
        bar(view, left, y, health / Math.max(1, view.maxHealth()), false, 0xFFFF5555, u,
            oneDecimal(view.health() + view.absorption()));
        if (absorption > 0.01f) {
            float max = view.maxAbsorption() > 0 ? view.maxAbsorption() : 20;
            fill(view, left, y, absorption / max, false, 0xFFFFDD33, u);
        }
        if (view.armor() > 0) {
            bar(view, left, y - step, armor / 20, false, 0xFF66AAFF, u, Integer.toString(Math.round(view.armor())));
        }
        bar(view, right, y, (food + view.saturation()) / 40, true, 0xFFFFAA33, u,
            Integer.toString(Math.round(view.food() + view.saturation())));
        if (view.air() < view.maxAir()) {
            bar(view, right, y - step, air / Math.max(1, view.maxAir()), true, 0xFF33CCFF, u,
                Integer.toString(Math.round(view.air())));
        }
    }

    private static float ease(float value, float target, float frames) {
        return target + (value - target) * (float) Math.pow(0.8, frames);
    }

    private void bar(HotBarView view, float x, float y, float progress, boolean fromRight, int color, float u, String value) {
        look.panel(x, y, 81 * u, 9 * u, 4, 0.3f);
        fill(view, x, y, progress, fromRight, color, u);
        if (view.barsText()) {
            // On the bright fill the value is dark, on the bare track white, so it reads either way.
            boolean onFill = Math.max(0, Math.min(1, progress)) >= 0.5f;
            look.text(11, value, x + 81 * u / 2 - look.width(11, value) / 2, Look.centered(11, y + 4.5f * u),
                onFill ? 0xE6141414 : Look.WHITE, 1);
        }
    }

    private void fill(HotBarView view, float x, float y, float progress, boolean fromRight, int color, float u) {
        float width = 81 * u * Math.max(0, Math.min(1, progress));
        if (width < 0.01f) {
            return;
        }
        float height = 9 * u;
        width = Math.max(width, height);
        float fillX = fromRight ? x + 81 * u - width : x;
        glow(view, fillX, y, width, height, color);
        look.fill(fillX, y, width, height, 4, color);
        look.outline(fillX, y, width, height, 4, 1);
    }

    /** With glow, a soft halo of the bar's colour round its fill. */
    private void glow(HotBarView view, float x, float y, float width, float height, int color) {
        if (view.barsGlow()) {
            Draw.outerShadow(look.graphics, x, y, width, height, 4, 8, Argb.fade(0x40000000 | color & 0xFFFFFF, look.opacity));
        }
    }

    private static String oneDecimal(float value) {
        int tenths = Math.round(value * 10);
        return tenths / 10 + "." + Math.abs(tenths % 10);
    }
}
