package dev.kuruma.features.world;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.FloatSetting;
import java.util.function.Consumer;

/**
 * Bright: raises the gamma of the light texture.
 *
 * <p>The reference's {@code Bright} module: setting 0-1 (default 1); the gamma becomes at least ten
 * times the setting, so the default is full bright and 0 leaves vanilla's gamma.
 *
 * <p>Strange Visuals' "Ночное зрение" mode instead gives the player night vision on this client
 * only - hidden, no particles, no icon - renewed before it runs out (when 220 ticks or fewer are
 * left, to 260), and takes away on turning off only what it gave: a night vision of the first
 * level with no more than 260 ticks left.
 */
public final class BrightFeature extends Feature {

    /** The reference multiplies the setting by this to get the gamma floor. */
    static final float GAMMA_PER_STEP = 10.0f;

    /** Raising the gamma, or Strange's client-side night vision. */
    public enum Mode { GAMMA, NIGHT_VISION }

    private static final int VISION_TICKS = 260;
    private static final int RENEW_AT = 220;

    private final dev.kuruma.api.setting.EnumSetting<Mode> mode = settings().enumValue("mode", Mode.class, Mode.GAMMA);
    private final FloatSetting bright = settings().when(() -> mode.value() == Mode.GAMMA).floating("bright", 1.0f, 0.0f, 1.0f);
    private final Consumer<Mode> modeListener = value -> apply();
    private boolean gaveVision;
    private final Consumer<Float> applyListener = value -> apply();
    private Overrides overrides;

    public BrightFeature() {
        super("bright", FeatureCategory.WORLD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        bright.addListener(applyListener);
        mode.addListener(modeListener);
        apply();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        bright.removeListener(applyListener);
        mode.removeListener(modeListener);
        takeVision();
        if (overrides != null) {
            overrides.clear(OverrideSlots.MIN_GAMMA);
        }
        overrides = null;
    }

    private void apply() {
        if (overrides == null) {
            return;
        }
        if (mode.value() == Mode.GAMMA) {
            overrides.set(OverrideSlots.MIN_GAMMA, bright.get() * GAMMA_PER_STEP);
            takeVision();
        } else {
            overrides.clear(OverrideSlots.MIN_GAMMA);
        }
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (mode.value() != Mode.NIGHT_VISION) {
            return;
        }
        net.minecraft.client.player.LocalPlayer player = net.minecraft.client.Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        net.minecraft.world.effect.MobEffectInstance current = player.getEffect(net.minecraft.world.effect.MobEffects.NIGHT_VISION);
        if (current == null || current.getDuration() <= RENEW_AT) {
            player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.NIGHT_VISION,
                VISION_TICKS, 0, false, false, false));
            gaveVision = true;
        }
    }

    /** Takes away the night vision this feature gave, leaving one from elsewhere. */
    private void takeVision() {
        if (!gaveVision) {
            return;
        }
        net.minecraft.client.player.LocalPlayer player = net.minecraft.client.Minecraft.getInstance().player;
        if (player != null) {
            net.minecraft.world.effect.MobEffectInstance current = player.getEffect(net.minecraft.world.effect.MobEffects.NIGHT_VISION);
            if (current != null && current.getDuration() <= VISION_TICKS && current.getAmplifier() == 0) {
                player.removeEffect(net.minecraft.world.effect.MobEffects.NIGHT_VISION);
            }
        }
        gaveVision = false;
    }
}
