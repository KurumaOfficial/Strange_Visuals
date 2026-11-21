package dev.kuruma.hud.system;

import dev.kuruma.api.hud.HudBox;
import dev.kuruma.api.hud.HudRenderer;
import dev.kuruma.api.hud.TargetHudView;
import dev.kuruma.render.Draw;
import dev.kuruma.render.TargetHudParticles;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * The reference's target: a panel 60 tall and at least 199 wide (65, the name, 30), with a second
 * panel 60 by 60 over its left end holding the face (50, rounded 4, without the hat layer); the
 * name (13) at 65 across, 13 down; the health bar under it - a panel 10 tall, rounded 4, as long as
 * the health's share of the room left (the width less 120) - with the health (13) after it. The
 * armour stands in its own panel 34 tall centred under the card, 10 plus 23 per piece wide, the
 * helmet first, each piece 20 with a bar 20 by 2 under it.
 *
 * <p>The reference's motion, in the time of its 60 frames a second: the width follows the name a
 * tenth of the way a frame; the health eases at 0.15 a frame twice over, the number following the
 * first and the bar the second; a new target's name and face fade in at 0.1 a frame while the last
 * one's fade out; when the number of armour pieces changes they all fade out (0.05 a frame), the
 * panel takes its new width, and they fade back in.
 *
 * <p>Every setting works here (ADR-0026): the scale; the 3D mode standing the card on the target;
 * how it comes and goes - scale, fade or both, with the chosen curve and length (the reference
 * fades in a third of a second); the background's opacity, as the panels' (the default 0.5 is the
 * reference's full panels); the round style, the face round and the bar a pill; the face reddening
 * and shrinking as the target flinches; the burst of particles from the face or the bar's end; the
 * held items after the armour in its panel; while the target uses an item, a panel left of the card
 * with the item and how far the use has gone. While the layout is edited without a target, the
 * reference's sample stands in: "SystemPlayer" at full health in netherite.
 */
final class TargetHudRenderer implements HudRenderer<TargetHudView> {

    private static final float MIN_WIDTH = 199;
    private static final float HEIGHT = 60;
    private static final float FACE = 50;
    private static final float NAME_SIZE = 13;
    private static final float BAR_HEIGHT = 10;
    private static final float ARMOR_HEIGHT = 34;
    private static final float ARMOR_ITEM = 20;
    private static final float ARMOR_STEP = 23;
    private static final float USE = 34;
    private static final float FRAME = 1000f / 60;
    private static final Identifier SAMPLE_SKIN = Identifier.withDefaultNamespace("textures/entity/player/wide/steve.png");
    private static final ItemStack[] SAMPLE_ARMOR = {
        new ItemStack(Items.NETHERITE_HELMET), new ItemStack(Items.NETHERITE_CHESTPLATE),
        new ItemStack(Items.NETHERITE_LEGGINGS), new ItemStack(Items.NETHERITE_BOOTS)};

    private enum Phase { STEADY, HIDING, RESIZING, SHOWING }

    private final Look look;
    private final TargetHudParticles particles = new TargetHudParticles();
    private long last;
    private boolean preview;
    /** The card shown, 0..1, before the easing. */
    private float shown;
    private float width = MIN_WIDTH;
    private String name = "";
    private Identifier skin;
    private float nameShown = 1;
    private String oldName = "";
    private Identifier oldSkin;
    private float oldShown;
    private float health = Float.NaN;
    private float bar = Float.NaN;
    private float useShown;
    private int hits = -1;
    /** The pieces in the armour panel this moment, each faded 0..1. */
    private final List<ItemStack> pieces = new ArrayList<>(6);
    private final float[] pieceShown = new float[6];
    private int pieceCount;
    private int shownCount;
    private float armorWidth;
    private Phase phase = Phase.STEADY;

    TargetHudRenderer(Look look) {
        this.look = look;
    }

    private boolean round(TargetHudView view) {
        return view.style() == TargetHudView.Style.ROUND;
    }

    @Override
    public void measure(TargetHudView view, HudBox box) {
        preview = view.name().isEmpty() && box.editing();
        float scale = Look.scale() * view.scale();
        float drawnWidth = Math.max(width, MIN_WIDTH);
        float height = HEIGHT + (armorWidth >= 0.5f ? 5 + ARMOR_HEIGHT : 0);
        box.size(drawnWidth * scale, height * scale);
        if (view.worldAnchored()) {
            float x = view.worldCenterX();
            float y = view.worldCenterY(box.height());
            if (!Float.isNaN(x) && !Float.isNaN(y)) {
                box.pin(x - box.width() / 2, y - box.height() / 2);
            }
        }
    }

    private static float ease(TargetHudView.Easing easing, float t) {
        return switch (easing) {
            case LINEAR -> t;
            case EASE_IN_OUT -> Look.easeInOutCubic(t);
            case DECELERATE -> 1 - (1 - t) * (1 - t);
        };
    }

    /** A reference step of {@code perFrame} of the way, for {@code frames} of its 60 frames a second. */
    private static float toward(float value, float target, float perFrame, float frames) {
        return value + (target - value) * (1 - (float) Math.pow(1 - perFrame, frames));
    }

    @Override
    public void draw(GuiGraphics graphics, TargetHudView view, HudBox box) {
        long now = System.nanoTime();
        float millis = last == 0 ? 0 : Math.min(250, (now - last) / 1_000_000f);
        last = now;
        float frames = millis / FRAME;
        boolean showing = preview || view.showing() && !view.name().isEmpty();
        float step = millis / Math.max(1, view.animationMillis());
        shown = showing ? Math.min(1, shown + step) : Math.max(0, shown - step);
        update(view, frames, millis);

        float scale = Look.scale() * view.scale();
        float eased = preview ? 1 : ease(view.easing(), shown);
        boolean scales = view.motion() != TargetHudView.Motion.FADE;
        boolean fades = view.motion() != TargetHudView.Motion.SCALE;
        float alpha = fades ? eased : 1;
        float grow = scales ? eased : 1;
        float drawnWidth = Math.max(width, MIN_WIDTH);
        float max = preview ? 20 : Math.max(1, view.maxHealth() + view.absorption());
        float progress = Math.max(0, Math.min(1, bar / max));

        if (hits < 0) {
            hits = view.hits();
        } else if (hits != view.hits()) {
            hits = view.hits();
            if (view.particles()) {
                float x = view.spawnAt() == TargetHudView.SpawnAt.HP_BAR ? 65 + (drawnWidth - 120) * progress : 5 + FACE / 2;
                float y = view.spawnAt() == TargetHudView.SpawnAt.HP_BAR ? 34 + BAR_HEIGHT / 2 : 5 + FACE / 2;
                particles.burst(view, look.theme, x, y);
            }
        }

        look.begin(graphics, box);
        graphics.pose().scale(view.scale());
        if (eased > 0.001f && (preview || !name.isEmpty())) {
            graphics.pose().pushMatrix();
            graphics.pose().translate(drawnWidth / 2, HEIGHT / 2).scale(grow).translate(-drawnWidth / 2, -HEIGHT / 2);
            card(graphics, view, drawnWidth, progress, alpha);
            graphics.pose().popMatrix();
        }
        if (!particles.isEmpty()) {
            particles.draw(graphics, view, look.theme);
        }
        look.end();
        if (shown <= 0 && !preview) {
            name = "";
            skin = null;
            oldName = "";
            oldSkin = null;
            oldShown = 0;
            health = Float.NaN;
        }
    }

    private void update(TargetHudView view, float frames, float millis) {
        String target = preview ? "SystemPlayer" : view.name();
        Identifier targetSkin = preview ? SAMPLE_SKIN : view.skin();
        if (!target.isEmpty() && !target.equals(name)) {
            if (!name.isEmpty()) {
                oldName = name;
                oldSkin = skin;
                oldShown = nameShown;
                nameShown = 0;
            } else {
                nameShown = 1;
            }
            name = target;
            health = Float.NaN;
        }
        if (!target.isEmpty()) {
            skin = targetSkin;
        }
        nameShown = Math.min(1, nameShown + 0.1f * frames);
        oldShown = Math.max(0, oldShown - 0.1f * frames);
        if (oldShown <= 0) {
            oldName = "";
            oldSkin = null;
        }

        float goal = name.isEmpty() ? MIN_WIDTH : Math.max(MIN_WIDTH, 65 + Look.width(NAME_SIZE, name) + 30);
        width = Math.abs(goal - width) > 0.5f ? toward(width, goal, 0.1f, frames) : goal;

        // Health with absorption over the maximum with absorption, as the reference counts it.
        float real = preview ? 20 : view.baseHealth() + view.absorption();
        if (Float.isNaN(health)) {
            health = real;
            bar = real;
        } else {
            health = Math.abs(real - health) > 0.01f ? toward(health, real, 0.15f, frames) : real;
            bar = Math.abs(health - bar) > 0.01f ? toward(bar, health, 0.15f, frames) : health;
        }

        useShown = view.usingItem() && !preview ? Math.min(1, useShown + millis / 200) : Math.max(0, useShown - millis / 200);
        pieces(view, frames);
    }

    /** The armour panel's pieces and the reference's way of changing their number. */
    private void pieces(TargetHudView view, float frames) {
        pieces.clear();
        if (preview) {
            for (ItemStack stack : SAMPLE_ARMOR) {
                pieces.add(stack);
            }
        } else if (!name.isEmpty() && view.baseHealth() > 0) {
            for (int slot = 0; slot < 4; slot++) {
                ItemStack stack = view.armor(slot);
                if (!stack.isEmpty()) {
                    pieces.add(stack);
                }
            }
            for (ItemStack stack : view.equipment()) {
                if (pieces.size() < pieceShown.length && !stack.isEmpty() && !isArmor(view, stack)) {
                    pieces.add(stack);
                }
            }
        }
        float fade = 0.05f * frames;
        int count = pieces.size();
        if (count != pieceCount) {
            pieceCount = count;
            phase = count > 0 && shownCount == 0 ? Phase.RESIZING : Phase.HIDING;
            if (phase == Phase.RESIZING) {
                shownCount = count;
            }
        }
        switch (phase) {
            case STEADY -> {
                for (int i = 0; i < pieceShown.length; i++) {
                    pieceShown[i] = i < count ? Math.min(1, pieceShown[i] + fade) : Math.max(0, pieceShown[i] - fade);
                }
            }
            case HIDING -> {
                boolean gone = true;
                for (int i = 0; i < pieceShown.length; i++) {
                    pieceShown[i] = Math.max(0, pieceShown[i] - fade);
                    gone &= pieceShown[i] <= 0.001f;
                }
                if (gone) {
                    shownCount = pieceCount;
                    phase = pieceCount == 0 ? Phase.STEADY : Phase.RESIZING;
                }
            }
            case RESIZING -> {
                java.util.Arrays.fill(pieceShown, 0);
                if (Math.abs(goalArmorWidth() - armorWidth) < 0.5f) {
                    phase = Phase.SHOWING;
                }
            }
            case SHOWING -> {
                boolean full = true;
                for (int i = 0; i < count; i++) {
                    pieceShown[i] = Math.min(1, pieceShown[i] + fade);
                    full &= pieceShown[i] >= 1;
                }
                if (full) {
                    phase = Phase.STEADY;
                }
            }
        }
        float goal = goalArmorWidth();
        armorWidth = Math.abs(goal - armorWidth) > 0.5f ? toward(armorWidth, goal, 0.1f, frames) : goal;
    }

    private float goalArmorWidth() {
        return shownCount > 0 ? 10 + ARMOR_ITEM * shownCount + 3 * (shownCount - 1) : 0;
    }

    private static boolean isArmor(TargetHudView view, ItemStack stack) {
        for (int slot = 0; slot < 4; slot++) {
            if (view.armor(slot) == stack) {
                return true;
            }
        }
        return false;
    }

    private void card(GuiGraphics graphics, TargetHudView view, float drawnWidth, float progress, float alpha) {
        boolean round = round(view);
        // The background's opacity is the target HUD's; its default (0.5) is the reference's full panels.
        float back = Math.min(1, view.backAlpha() * 2) * alpha;
        usingItem(graphics, view, back, alpha);
        look.panel(0, 0, drawnWidth, HEIGHT, 8, back);
        look.panel(0, 0, 60, 60, 8, back);
        if (oldShown > 0.001f && oldSkin != null) {
            face(graphics, view, oldSkin, alpha * oldShown, round, false);
            look.text(NAME_SIZE, oldName, 65, 13, Look.WHITE, alpha * oldShown);
        }
        if (nameShown > 0.001f) {
            if (skin != null) {
                face(graphics, view, skin, alpha * nameShown, round, true);
            }
            look.text(NAME_SIZE, name, 65, 13, Look.WHITE, alpha * nameShown);
        }

        float room = drawnWidth - 120;
        float barY = 13 + 13 + 8;
        if (progress > 0.001f) {
            float radius = round ? BAR_HEIGHT / 2 : 4;
            float fill = Math.max(room * progress, round ? BAR_HEIGHT : 0);
            look.panel(65, barY, fill, BAR_HEIGHT, radius, alpha);
            look.outline(65, barY, fill, BAR_HEIGHT, radius, alpha);
        }
        boolean dead = !preview && view.baseHealth() <= 0;
        String hp = dead ? "0.0" : oneDecimal(health);
        look.text(NAME_SIZE, hp, 65 + room + 5, barY - 3.5f, Look.WHITE, alpha);

        armor(graphics, drawnWidth, alpha);
    }

    private void face(GuiGraphics graphics, TargetHudView view, Identifier texture, float alpha, boolean round,
                      boolean current) {
        int hurt = current && !preview ? view.hurtTime() : 0;
        float squeeze = hurt > 0 ? (float) (1 - 0.075 * Math.sin(hurt / 10.0 * Math.PI)) : 1;
        int gb = Math.min(255, Math.round(255 / (1 + hurt / 4f)));
        graphics.pose().pushMatrix();
        graphics.pose().translate(5 + FACE / 2, 5 + FACE / 2).scale(squeeze);
        Draw.face(graphics, texture, -FACE / 2, -FACE / 2, FACE, round ? FACE / 2 - 1 : 4,
            Look.fade(0xFFFF0000 | gb << 8 | gb, alpha * look.opacity), false);
        graphics.pose().popMatrix();
    }

    private void armor(GuiGraphics graphics, float drawnWidth, float alpha) {
        if (armorWidth < 0.5f) {
            return;
        }
        float x = (drawnWidth - armorWidth) / 2;
        float y = HEIGHT + 5;
        look.panel(x, y, armorWidth, ARMOR_HEIGHT, 8, alpha);
        float itemX = x + 5;
        for (int i = 0; i < pieces.size(); i++) {
            float part = pieceShown[i] * alpha;
            if (part <= 0.001f) {
                continue;
            }
            ItemStack stack = pieces.get(i);
            // The game's items cannot be faded, so a fading piece grows from its middle with its fade instead.
            graphics.pose().pushMatrix();
            graphics.pose().translate(itemX + ARMOR_ITEM / 2, y + 5 + ARMOR_ITEM / 2).scale(part)
                .translate(-(itemX + ARMOR_ITEM / 2), -(y + 5 + ARMOR_ITEM / 2));
            look.item(stack, itemX, y + 5, ARMOR_ITEM);
            graphics.pose().popMatrix();
            if (stack.isDamageableItem()) {
                look.durability(stack, itemX, y + 5 + ARMOR_ITEM + 2, ARMOR_ITEM, 2, part);
            }
            itemX += ARMOR_STEP;
        }
    }

    /** While the target uses an item: a panel left of the card with the item and a bar of how far the use has gone. */
    private void usingItem(GuiGraphics graphics, TargetHudView view, float back, float alpha) {
        ItemStack item = view.usedItem();
        if (useShown <= 0 || item.isEmpty()) {
            return;
        }
        float eased = 1 - (1 - useShown) * (1 - useShown);
        float x = -(USE + 5) * eased;
        float y = (HEIGHT - USE) / 2;
        look.panel(x, y, USE, USE, 8, back * eased);
        float itemX = x + (USE - ARMOR_ITEM) / 2;
        graphics.pose().pushMatrix();
        graphics.pose().translate(itemX + ARMOR_ITEM / 2, y + 5 + ARMOR_ITEM / 2).scale(eased)
            .translate(-(itemX + ARMOR_ITEM / 2), -(y + 5 + ARMOR_ITEM / 2));
        look.item(item, itemX, y + 4, ARMOR_ITEM);
        graphics.pose().popMatrix();
        float barWidth = USE - 10;
        look.fill(x + 5, y + USE - 6, barWidth, 2, 1, Look.fade(0xFF000000, alpha * eased));
        float use = Math.max(0, Math.min(1, view.useProgress()));
        if (use > 0.005f) {
            look.fill(x + 5, y + USE - 6, barWidth * use, 2, 1, Look.fade(Look.WHITE, alpha * eased));
        }
    }

    private static String oneDecimal(float value) {
        if (!Float.isFinite(value)) {
            return "0.0";
        }
        int rounded = Math.round(value * 10);
        return rounded / 10 + "." + Math.abs(rounded % 10);
    }
}
