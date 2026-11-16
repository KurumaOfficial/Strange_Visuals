package dev.kuruma.features.hud;

import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.CrossHairView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import java.util.function.BooleanSupplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/** The reference's CrossHair: a cross, blob or ring in place of vanilla's crosshair. */
public final class CrossHairFeature extends Feature implements CrossHairView {

    private final GroupSetting appearance = settings().group("appearance");
    private final EnumSetting<Style> style = settings().in(appearance).enumValue("style", Style.class, Style.CROSS);
    private final BooleanSupplier cross = () -> style.value() == Style.CROSS;
    private final BooleanSupplier blob = () -> style.value() == Style.BLOB;
    private final BooleanSupplier ring = () -> style.value() == Style.RING;
    private final EnumSetting<Curve> curve = settings().in(appearance).when(blob).enumValue("animationtype", Curve.class, Curve.EASE_OUT);
    private final GroupSetting crossSize = settings().group("crosssize");
    private final FloatSetting width = settings().in(crossSize).when(cross).floating("width", 4, 2, 10);
    private final FloatSetting height = settings().in(crossSize).when(cross).floating("height", 1, 1, 4);
    private final GroupSetting blobSizes = settings().group("blobsizegroup");
    private final FloatSetting blobSize = settings().in(blobSizes).when(blob).floating("blobsize", 6, 4, 16);
    private final FloatSetting blobThickness = settings().in(blobSizes).when(blob).floating("blobthickness", 2, 1, 5);
    private final FloatSetting outline = settings().in(blobSizes).when(blob).floating("outlinethickness", 3.5f, 0, 10);
    private final GroupSetting ringSizes = settings().group("ringsizegroup");
    private final FloatSetting ringSize = settings().in(ringSizes).when(ring).floating("ringsize", 18, 15, 30);
    private final FloatSetting ringThickness = settings().in(ringSizes).when(ring).floating("ringthickness", 0.3f, 0.1f, 0.5f);
    private final FloatSetting ringRoundness = settings().in(ringSizes).when(ring).floating("ringroundness", 0.15f, 0, 0.3f);
    private final GroupSetting position = settings().group("position");
    private final IntSetting attackIndent = settings().in(position).integer("attackindent", 10, 0, 20);
    private final IntSetting indent = settings().in(position).integer("indent", 0, 0, 5);
    private final GroupSetting dynamicGroup = settings().group("dynamicgroup");
    private final BooleanSetting dynamic = settings().in(dynamicGroup).bool("dynamic", false);
    private final BooleanSetting dynamicInvert = settings().in(dynamicGroup).when(() -> dynamic.get()).bool("dynamicinvert", true);
    private final IntSetting dynamicRange = settings().in(dynamicGroup).when(() -> dynamic.get()).integer("dynamicrange", 15, 5, 30);
    private final FloatSetting dynamicSpeed = settings().in(dynamicGroup).when(() -> dynamic.get()).floating("dynamicspeed", 3, 1, 10);
    private final FloatSetting dynamicBack = settings().in(dynamicGroup).when(() -> dynamic.get()).floating("dynamicbackspeed", 5, 1, 10);
    private final GroupSetting basicColors = settings().group("basiccolors");
    private final BooleanSetting invert = settings().in(basicColors).when(cross).bool("invertcolor", false);
    private final BooleanSupplier colored = () -> !(invert.get() && cross.getAsBoolean());
    private final EnumSetting<ColorMode> colorMode = settings().in(basicColors).when(colored).enumValue("colormode", ColorMode.class, ColorMode.SYNC);
    private final ColorSetting targetColor = settings().in(basicColors).when(colored).color("targetcolor", 0xFFFF0000);
    private final GroupSetting customGroup = settings().group("customcolors");
    private final BooleanSupplier custom = () -> colored.getAsBoolean() && colorMode.value() == ColorMode.CUSTOM;
    private final EnumSetting<ColorCount> colorCount = settings().in(customGroup).when(custom).enumValue("colorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting colors = settings().in(customGroup).when(custom)
        .multiColor("gradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorFlow> flow = settings().in(customGroup).when(custom).enumValue("coloranimation", ColorFlow.class, ColorFlow.WAVE);
    private final GroupSetting multipliers = settings().group("blobmultipliers");
    private final FloatSetting attackSize = settings().in(multipliers).when(blob).floating("attacksizemultiplier", 0.9f, 0, 2);
    private final FloatSetting entityWidth = settings().in(multipliers).when(blob).floating("entitywidthmultiplier", 0.7f, 0, 2);
    private final FloatSetting entityHeight = settings().in(multipliers).when(blob).floating("entityheightmultiplier", 0.2f, 0, 1);
    private final FloatSetting hitStretch = settings().in(multipliers).when(blob).floating("hitstretchmultiplier", 3, 0, 5);
    private final GroupSetting speeds = settings().group("blobspeeds");
    private final FloatSetting colorSpeed = settings().in(speeds).when(blob).floating("coloranimationspeed", 2, 1, 10);
    private final FloatSetting hitSpeed = settings().in(speeds).when(blob).floating("hitanimationspeed", 5, 1, 10);
    private final GroupSetting fillGroup = settings().group("fill");
    private final BooleanSetting fill = settings().in(fillGroup).when(blob).bool("enablefill", true);
    private final FloatSetting fillAlpha = settings().in(fillGroup).when(() -> blob.getAsBoolean() && fill.get())
        .floating("fillmaxalpha", 0.5f, 0, 1);
    private VanillaHud vanilla;

    /** How many custom colours are used. */
    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public CrossHairFeature() {
        super("crosshair", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        vanilla = services.require(VanillaHud.class);
        vanilla.hide(VanillaHudElement.CROSSHAIR);
        services.require(Hud.class).show(HudElements.CROSSHAIR, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.CROSSHAIR);
        vanilla.show(VanillaHudElement.CROSSHAIR);
    }

    private static float partialTick() {
        return Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
    }

    @Override
    public boolean shown() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || !minecraft.options.getCameraType().isFirstPerson()
            || minecraft.debugEntries.isCurrentlyEnabled(DebugScreenEntries.THREE_DIMENSIONAL_CROSSHAIR)) {
            return false;
        }
        if (minecraft.gameMode != null && minecraft.gameMode.getPlayerMode() == GameType.SPECTATOR) {
            HitResult hit = minecraft.hitResult;
            return hit instanceof EntityHitResult;
        }
        return true;
    }

    @Override
    public boolean onEntity() {
        return Minecraft.getInstance().hitResult instanceof EntityHitResult;
    }

    @Override
    public float attackStrength() {
        var player = Minecraft.getInstance().player;
        return player == null ? 1 : player.getAttackStrengthScale(partialTick());
    }

    @Override
    public float yaw() {
        var player = Minecraft.getInstance().player;
        return player == null ? 0 : player.getViewYRot(partialTick());
    }

    @Override
    public float pitch() {
        var player = Minecraft.getInstance().player;
        return player == null ? 0 : player.getViewXRot(partialTick());
    }

    @Override
    public Style style() {
        return style.value();
    }

    @Override
    public Curve curve() {
        return curve.value();
    }

    @Override
    public float crossWidth() {
        return width.get();
    }

    @Override
    public float crossHeight() {
        return height.get();
    }

    @Override
    public float blobSize() {
        return blobSize.get();
    }

    @Override
    public float blobThickness() {
        return blobThickness.get();
    }

    @Override
    public float outlineThickness() {
        return outline.get();
    }

    @Override
    public float attackSizeMultiplier() {
        return attackSize.get();
    }

    @Override
    public float entityWidthMultiplier() {
        return entityWidth.get();
    }

    @Override
    public float entityHeightMultiplier() {
        return entityHeight.get();
    }

    @Override
    public float hitStretchMultiplier() {
        return hitStretch.get();
    }

    @Override
    public float colorSpeed() {
        return colorSpeed.get();
    }

    @Override
    public float hitSpeed() {
        return hitSpeed.get();
    }

    @Override
    public boolean fill() {
        return fill.get();
    }

    @Override
    public float fillMaxAlpha() {
        return fillAlpha.get();
    }

    @Override
    public float ringSize() {
        return ringSize.get();
    }

    @Override
    public float ringThickness() {
        return ringThickness.get();
    }

    @Override
    public float ringRoundness() {
        return ringRoundness.get();
    }

    @Override
    public int attackIndent() {
        return attackIndent.get();
    }

    @Override
    public int indent() {
        return indent.get();
    }

    @Override
    public boolean dynamic() {
        return dynamic.get();
    }

    @Override
    public boolean dynamicInvert() {
        return dynamicInvert.get();
    }

    @Override
    public int dynamicRange() {
        return dynamicRange.get();
    }

    @Override
    public float dynamicSpeed() {
        return dynamicSpeed.get();
    }

    @Override
    public float dynamicBackSpeed() {
        return dynamicBack.get();
    }

    @Override
    public boolean invertColor() {
        return invert.get();
    }

    @Override
    public ColorMode colorMode() {
        return colorMode.value();
    }

    @Override
    public int[] customColors() {
        if (colorMode.value() != ColorMode.CUSTOM) {
            return new int[0];
        }
        int used = colorCount.value().ordinal() + 1;
        int[] result = new int[used];
        for (int i = 0; i < used; i++) {
            result[i] = colors.value().get(i);
        }
        return result;
    }

    @Override
    public ColorFlow colorFlow() {
        return flow.value();
    }

    @Override
    public int targetColor() {
        return targetColor.value();
    }
}
