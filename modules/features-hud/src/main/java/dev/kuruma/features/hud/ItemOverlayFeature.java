package dev.kuruma.features.hud;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.ItemOverlayView;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;

/** The reference's ItemOverlay: item size, durability bar, stack count and cooldown, everywhere. */
public final class ItemOverlayFeature extends Feature implements ItemOverlayView {

    /** How many custom bar colours are used. */
    public enum ColorCount { SOLO, DUO, TRIPLE, QUARTET }

    private final GroupSetting general = settings().group("general");
    private final BooleanSetting scaleItems = settings().in(general).bool("enableitemscale", false);
    private final FloatSetting scale = settings().in(general).when(() -> scaleItems.get()).floating("itemscale", 1, 0.5f, 2);
    private final GroupSetting durability = settings().group("durability");
    private final BooleanSetting customBar = settings().in(durability).bool("customdurabilitybar", true);
    private final BooleanSetting barShadow = settings().in(durability).when(() -> customBar.get()).bool("durabilitybarshadow", true);
    private final GroupSetting durabilityColor = settings().group("durabilitycolor");
    private final EnumSetting<ColorMode> barMode =
        settings().in(durabilityColor).when(() -> customBar.get()).enumValue("barcolormode", ColorMode.class, ColorMode.SYNC);
    private final EnumSetting<ColorCount> barCount = settings().in(durabilityColor).when(this::customBarColors)
        .enumValue("barcolorcount", ColorCount.class, ColorCount.SOLO);
    private final MultiColorSetting barColors = settings().in(durabilityColor).when(this::customBarColors)
        .multiColor("bargradientcolors", new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B));
    private final EnumSetting<ColorFlow> barFlow = settings().in(durabilityColor).when(this::customBarColors)
        .enumValue("barcoloranimation", ColorFlow.class, ColorFlow.WAVE);
    private final GroupSetting stackCount = settings().group("stackcount");
    private final BooleanSetting customCount = settings().in(stackCount).bool("customstackcount", true);
    private final BooleanSetting countFont = settings().in(stackCount).when(() -> customCount.get()).bool("usecustomfont", true);
    private final BooleanSetting prefix = settings().in(stackCount).when(() -> customCount.get()).bool("addprefix", true);
    private final BooleanSetting customCountColor =
        settings().in(stackCount).when(() -> customCount.get()).bool("enablecustomcolor", false);
    private final ColorSetting countColor = settings().in(stackCount)
        .when(() -> customCount.get() && customCountColor.get()).color("stackcountcolor", 0xFFFFFFFF);
    private final GroupSetting cooldown = settings().group("cooldown");
    private final BooleanSetting customCooldown = settings().in(cooldown).bool("customcooldown", true);
    private final EnumSetting<CooldownStyle> cooldownStyle = settings().in(cooldown).when(() -> customCooldown.get())
        .enumValue("cooldownstyle", CooldownStyle.class, CooldownStyle.BAR);
    private final BooleanSetting cooldownNumber =
        settings().in(cooldown).when(() -> customCooldown.get()).bool("showcooldownnumber", false);
    private final GroupSetting cooldownColorGroup = settings().group("cooldowncolorgroup");
    private final EnumSetting<ColorMode> cooldownMode = settings().in(cooldownColorGroup).when(() -> customCooldown.get())
        .enumValue("cooldowncolormode", ColorMode.class, ColorMode.SYNC);
    private final ColorSetting cooldownColor = settings().in(cooldownColorGroup)
        .when(() -> customCooldown.get() && cooldownMode.value() == ColorMode.CUSTOM).color("cooldowncolor", 0xFFFFFFFF);
    private final FloatSetting cooldownAlpha =
        settings().in(cooldownColorGroup).when(() -> customCooldown.get()).floating("cooldownalpha", 0.5f, 0, 1);
    private Hud hud;

    public ItemOverlayFeature() {
        super("itemoverlay", FeatureCategory.HUD);
    }

    private boolean customBarColors() {
        return customBar.get() && barMode.value() == ColorMode.CUSTOM;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        hud = services.require(Hud.class);
        hud.showItemOverlay(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (hud != null) {
            hud.hideItemOverlay();
        }
        hud = null;
    }

    @Override
    public float itemScale() {
        return scaleItems.get() ? scale.get() : 1;
    }

    @Override
    public boolean customBar() {
        return customBar.get();
    }

    @Override
    public boolean barShadow() {
        return barShadow.get();
    }

    @Override
    public ColorMode barColorMode() {
        return barMode.value();
    }

    @Override
    public int[] barColors() {
        if (barMode.value() != ColorMode.CUSTOM) {
            return new int[0];
        }
        int used = barCount.value().ordinal() + 1;
        int[] result = new int[used];
        for (int i = 0; i < used; i++) {
            result[i] = barColors.value().get(i);
        }
        return result;
    }

    @Override
    public ColorFlow barColorFlow() {
        return barFlow.value();
    }

    @Override
    public boolean customCount() {
        return customCount.get();
    }

    @Override
    public boolean countFont() {
        return countFont.get();
    }

    @Override
    public boolean countPrefix() {
        return prefix.get();
    }

    @Override
    public int countColor() {
        return customCountColor.get() ? countColor.get() : 0;
    }

    @Override
    public boolean customCooldown() {
        return customCooldown.get();
    }

    @Override
    public CooldownStyle cooldownStyle() {
        return cooldownStyle.value();
    }

    @Override
    public boolean cooldownNumber() {
        return cooldownNumber.get();
    }

    @Override
    public ColorMode cooldownColorMode() {
        return cooldownMode.value();
    }

    @Override
    public int cooldownColor() {
        return cooldownColor.get();
    }

    @Override
    public float cooldownAlpha() {
        return cooldownAlpha.get();
    }
}
