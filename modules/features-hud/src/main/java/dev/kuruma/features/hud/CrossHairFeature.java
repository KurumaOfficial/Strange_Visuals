package dev.kuruma.features.hud;

import dev.kuruma.api.client.Attacks;
import dev.kuruma.api.client.ClientTheme;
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
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * The reference's CrossHair: a cross, blob or ring in place of vanilla's crosshair; or one of
 * Style 2's custom crosshair shapes (lines, dot, circle, brackets) with their own settings; or
 * the sixth style's plain cross (ADR-0100).
 */
public final class CrossHairFeature extends Feature implements CrossHairView {

    private final GroupSetting appearance = settings().group("appearance");
    private final EnumSetting<Style> style = settings().in(appearance).enumValue("style", Style.class, Style.CROSS);
    private final BooleanSupplier cross = () -> style.value() == Style.CROSS;
    private final BooleanSupplier blob = () -> style.value() == Style.BLOB;
    private final BooleanSupplier ring = () -> style.value() == Style.RING;
    private final BooleanSupplier style1 = () -> !style.value().style2() && style.value() != Style.STYLE6;
    private final BooleanSupplier sixth = () -> style.value() == Style.STYLE6;
    private final BooleanSupplier lines = () -> style.value() == Style.LINES;
    private final BooleanSupplier dot = () -> style.value() == Style.DOT;
    private final BooleanSupplier circle = () -> style.value() == Style.CIRCLE;
    private final BooleanSupplier brackets = () -> style.value() == Style.BRACKETS;
    private final BooleanSupplier style2 = () -> style.value().style2();
    private final EnumSetting<Curve> curve = settings().in(appearance).when(blob).enumValue("animationtype", Curve.class, Curve.EASE_OUT);
    private final GroupSetting crossSize = settings().group("crosssize");
    private final FloatSetting width = settings().in(crossSize).when(cross).floating("width", 4, 2, 10);
    private final FloatSetting height = settings().in(crossSize).when(cross).floating("height", 1, 1, 4);
    private final GroupSetting blobSizes = settings().group("blobsizegroup");
    private final FloatSetting blobSize = settings().in(blobSizes).when(blob).floating("blobsize", 6, 4, 16);
    /** Style 1's own setting, which its reference never applies (the ring is the outline); kept so configs load. */
    private final FloatSetting blobThickness = settings().in(blobSizes).when(blob).floating("blobthickness", 2, 1, 5);
    private final FloatSetting outline = settings().in(blobSizes).when(blob).floating("outlinethickness", 3.5f, 0, 10);
    private final GroupSetting ringSizes = settings().group("ringsizegroup");
    private final FloatSetting ringSize = settings().in(ringSizes).when(ring).floating("ringsize", 18, 15, 30);
    private final FloatSetting ringThickness = settings().in(ringSizes).when(ring).floating("ringthickness", 0.3f, 0.1f, 0.5f);
    private final FloatSetting ringRoundness = settings().in(ringSizes).when(ring).floating("ringroundness", 0.15f, 0, 0.3f);
    private final GroupSetting position = settings().group("position");
    private final IntSetting attackIndent = settings().in(position).when(style1).integer("attackindent", 10, 0, 20);
    private final IntSetting indent = settings().in(position).when(style1).integer("indent", 0, 0, 5);
    private final GroupSetting dynamicGroup = settings().group("dynamicgroup");
    private final BooleanSetting dynamic = settings().in(dynamicGroup).when(style1).bool("dynamic", false);
    private final BooleanSetting dynamicInvert = settings().in(dynamicGroup).when(() -> style1.getAsBoolean() && dynamic.get()).bool("dynamicinvert", true);
    private final IntSetting dynamicRange = settings().in(dynamicGroup).when(() -> style1.getAsBoolean() && dynamic.get()).integer("dynamicrange", 15, 5, 30);
    private final FloatSetting dynamicSpeed = settings().in(dynamicGroup).when(() -> style1.getAsBoolean() && dynamic.get()).floating("dynamicspeed", 3, 1, 10);
    private final FloatSetting dynamicBack = settings().in(dynamicGroup).when(() -> style1.getAsBoolean() && dynamic.get()).floating("dynamicbackspeed", 5, 1, 10);
    private final GroupSetting basicColors = settings().group("basiccolors");
    private final BooleanSetting invert = settings().in(basicColors).when(cross).bool("invertcolor", false);
    private final BooleanSupplier colored = () -> style1.getAsBoolean() && !(invert.get() && cross.getAsBoolean());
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
    // Style 2's custom crosshair, with its defaults.
    private final GroupSetting style2Group = settings().group("style2shape");
    private final FloatSetting linesLength = settings().in(style2Group).when(lines).floating("lineslength", 6, 2, 16);
    private final FloatSetting linesThickness = settings().in(style2Group).when(lines).floating("linesthickness", 2, 1.5f, 5);
    private final FloatSetting linesGap = settings().in(style2Group).when(lines).floating("linesgap", 3, 0, 12);
    private final BooleanSetting linesDot = settings().in(style2Group).when(lines).bool("linesdot", false);
    private final BooleanSetting linesDynamic = settings().in(style2Group).when(lines).bool("linesdynamic", true);
    private final FloatSetting dotSize = settings().in(style2Group).when(dot).floating("dotsize", 4, 3, 12);
    private final FloatSetting circleRadius = settings().in(style2Group).when(circle).floating("circleradius", 8, 4, 20);
    private final FloatSetting circleThickness = settings().in(style2Group).when(circle).floating("circlethickness", 1.5f, 0.5f, 4);
    private final BooleanSetting circleDot = settings().in(style2Group).when(circle).bool("circledot", false);
    private final BooleanSetting circleDynamic = settings().in(style2Group).when(circle).bool("circledynamic", true);
    private final FloatSetting bracketLength = settings().in(style2Group).when(brackets).floating("bracketlength", 6, 3, 14);
    private final FloatSetting bracketThickness = settings().in(style2Group).when(brackets).floating("bracketthickness", 2, 1.5f, 5);
    private final FloatSetting bracketGap = settings().in(style2Group).when(brackets).floating("bracketgap", 4, 1, 14);
    private final BooleanSetting bracketDot = settings().in(style2Group).when(brackets).bool("bracketdot", false);
    private final BooleanSetting bracketDynamic = settings().in(style2Group).when(brackets).bool("bracketdynamic", true);
    private final IntSetting shapeOpacity = settings().in(style2Group).when(style2).integer("shapeopacity", 245, 60, 255);
    private final BooleanSetting shapeOutline = settings().in(style2Group).when(style2).bool("shapeoutline", true);
    private final BooleanSetting targetHighlight = settings().in(style2Group).when(style2).bool("targethighlight", true);
    private final BooleanSetting hitMarker = settings().in(style2Group).when(style2).bool("hitmarker", true);
    private final ColorSetting shapeColor = settings().in(style2Group).when(style2).color("shapecolor", 0xFFFFFFFF);
    private final ColorSetting shapeTargetColor = settings().in(style2Group)
        .when(() -> style2.getAsBoolean() && targetHighlight.get()).color("shapetargetcolor", 0xFF64DCFF);
    private final ColorSetting critColor = settings().in(style2Group)
        .when(() -> style2.getAsBoolean() && targetHighlight.get()).color("critcolor", 0xFFFFD25F);
    private final ColorSetting hitColor = settings().in(style2Group)
        .when(() -> style2.getAsBoolean() && hitMarker.get()).color("hitcolor", 0xFFFF4646);
    // The ninth style's hit marker: a group of its own, shown with every crosshair look.
    private final GroupSetting style9HitGroup = settings().group("style9hit");
    private final BooleanSetting style9HitOn = settings().in(style9HitGroup).bool("style9hiton", false);
    private final FloatSetting style9HitSize = settings().in(style9HitGroup).when(style9HitOn::get)
        .steppedFloat("style9hitsize", 6, 3, 14, 1);
    private final FloatSetting style9HitGap = settings().in(style9HitGroup).when(style9HitOn::get)
        .steppedFloat("style9hitgap", 3, 1, 12, 1);
    private final IntSetting style9HitThickness = settings().in(style9HitGroup).when(style9HitOn::get)
        .integer("style9hitthickness", 1, 1, 4);
    private final FloatSetting style9HitSeconds = settings().in(style9HitGroup).when(style9HitOn::get)
        .steppedFloat("style9hitseconds", 0.5f, 0.2f, 3.0f, 0.1f);
    private final ColorSetting style9HitColor = settings().in(style9HitGroup).when(style9HitOn::get)
        .color("style9hitcolor", 0xFFFF5050);
    // The sixth style's cross, with its defaults.
    private final GroupSetting style6Group = settings().when(sixth).group("style6");
    private final FloatSetting style6Length = settings().in(style6Group).steppedFloat("style6length", 3, 1, 15, 1);
    private final FloatSetting style6Thickness = settings().in(style6Group).steppedFloat("style6thickness", 1, 1, 10, 1);
    private final FloatSetting style6Gap = settings().in(style6Group).steppedFloat("style6gap", 0, 0, 10, 1);
    private final BooleanSetting style6Outline = settings().in(style6Group).bool("style6outline", true);
    private final BooleanSetting style6Dot = settings().in(style6Group).bool("style6dot", false);
    private final BooleanSetting style6TargetColor = settings().in(style6Group).bool("style6targetcolor", true);
    private final BooleanSetting style6Dynamic = settings().in(style6Group).bool("style6dynamic", false);
    private final BooleanSetting style6ClientColor = settings().in(style6Group).bool("style6clientcolor", false);
    private final ColorSetting style6Color = settings().in(style6Group).when(() -> !style6ClientColor.get())
        .color("style6color", 0xFFFFFFFF);
    private PlainCross plainCross;
    private ClientTheme theme;
    private VanillaHud vanilla;
    private Attacks attacks;

    /** How many custom colours are used. */
    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    public CrossHairFeature() {
        super("crosshair", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        vanilla = services.require(VanillaHud.class);
        attacks = services.require(Attacks.class);
        theme = services.require(ClientTheme.class);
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
        // The reference's custom crosshair is not drawn under a screen other than the chat.
        if (style.value().style2() && minecraft.screen != null
            && !(minecraft.screen instanceof net.minecraft.client.gui.screens.ChatScreen)) {
            return false;
        }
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

    @Override
    public Shape shape() {
        return switch (style.value()) {
            case DOT -> shape(dotSize.get(), 2.0f, 0, false, false);
            case CIRCLE -> shape(circleRadius.get(), circleThickness.get(), 0, circleDot.get(), circleDynamic.get());
            case BRACKETS -> shape(bracketLength.get(), bracketThickness.get(), bracketGap.get(), bracketDot.get(),
                bracketDynamic.get());
            default -> shape(linesLength.get(), linesThickness.get(), linesGap.get(), linesDot.get(), linesDynamic.get());
        };
    }

    private Shape shape(float size, float thickness, float gap, boolean dot, boolean dynamic) {
        return new Shape(size, thickness, gap, dot, dynamic, shapeOpacity.get(), shapeOutline.get(), targetHighlight.get(),
            hitMarker.get(), shapeColor.get(), shapeTargetColor.get(), critColor.get(), hitColor.get());
    }

    @Override
    public PlainCross plainCross() {
        int color = style6ClientColor.get() && theme != null ? theme.accent() | 0xFF000000 : style6Color.get();
        PlainCross cached = plainCross;
        if (cached == null || cached.length() != style6Length.get() || cached.thickness() != style6Thickness.get()
            || cached.gap() != style6Gap.get() || cached.outline() != style6Outline.get() || cached.dot() != style6Dot.get()
            || cached.targetColor() != style6TargetColor.get() || cached.dynamic() != style6Dynamic.get()
            || cached.color() != color) {
            cached = new PlainCross(style6Length.get(), style6Thickness.get(), style6Gap.get(), style6Outline.get(),
                style6Dot.get(), style6TargetColor.get(), style6Dynamic.get(), color);
            plainCross = cached;
        }
        return cached;
    }

    @Override
    public boolean overLivingEntity() {
        return Minecraft.getInstance().hitResult instanceof EntityHitResult hit && hit.getEntity() instanceof LivingEntity;
    }

    @Override
    public boolean onLivingTarget() {
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft.hitResult instanceof EntityHitResult hit && hit.getEntity() instanceof LivingEntity living
            && living.isAlive() && living != minecraft.player;
    }

    @Override
    public boolean critReady() {
        Minecraft minecraft = Minecraft.getInstance();
        var player = minecraft.player;
        if (player == null || !(minecraft.hitResult instanceof EntityHitResult hit)
            || !(hit.getEntity() instanceof LivingEntity living) || !living.isAlive() || living.isRemoved()) {
            return false;
        }
        // The reference's conditions.
        return player.getAttackStrengthScale(0.5f) > 0.9f && player.fallDistance > 0 && !player.onGround()
            && !player.isSprinting() && !player.onClimbable() && !player.isInWater() && !player.isUnderWater()
            && !player.isPassenger() && !player.hasEffect(MobEffects.BLINDNESS);
    }

    @Override
    public float attackCharge() {
        var player = Minecraft.getInstance().player;
        return player == null ? 1 : player.getAttackStrengthScale(0.5f);
    }

    @Override
    public HitMarker hitMarker9() {
        return new HitMarker(style9HitOn.get(), style9HitSize.get(), style9HitGap.get(), style9HitThickness.get(),
            style9HitSeconds.get(), style9HitColor.get());
    }

    @Override
    public long lastHit() {
        return attacks == null ? 0 : attacks.lastLanded();
    }
}
