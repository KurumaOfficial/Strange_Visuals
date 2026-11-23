package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.mixin.OptionInstanceAccessor;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class FullbrightModule extends ClientModule {
    @Nullable private static Double previousGamma;
    @NotNull private static final String MODE_NIGHT_VISION = "Night Vision";
    private static final double FULL_BRIGHT_GAMMA = 16.0;
    @NotNull private static final ModeSetting brightnessMode;
    @NotNull private static final String MODE_GAMMA = "Gamma";
    private static final int EFFECT_DURATION = 400;
    private static boolean effectApplied;
    @NotNull public static final FullbrightModule INSTANCE;

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent playerUpdateEvent) {
        Intrinsics.checkNotNullParameter(playerUpdateEvent, "event");
        if (Intrinsics.areEqual((String) brightnessMode.getValue(), MODE_NIGHT_VISION)) {
            this.restoreGammaIfNeeded();
            this.applyEffectMode();
        } else {
            this.clearEffectIfNeeded();
            this.applyGammaMode();
        }
    }

    private final void restoreGammaIfNeeded() {
        Double d = previousGamma;
        if (d == null) {
            return;
        }
        double d2 = d;
        MinecraftAccess.getMc().options.getGamma().setValue(d2);
        previousGamma = null;
    }

    public final boolean usesNightVisionEffect() {
        return this.isEnabled()
                && Intrinsics.areEqual(brightnessMode.getValue(), MODE_NIGHT_VISION);
    }

    static {
        INSTANCE = new FullbrightModule();
        String[] stringArray = new String[2];
        stringArray[0] = MODE_GAMMA;
        stringArray[1] = MODE_NIGHT_VISION;
        List<String> list = CollectionsKt.listOf(stringArray);
        stringArray = new String[2];
        stringArray[0] = "gamma";
        stringArray[1] = "nightVision";
        brightnessMode =
                ClientModule.mode$default(
                                INSTANCE,
                                "Режим",
                                list,
                                0,
                                "brightnessMode",
                                CollectionsKt.listOf(stringArray),
                                4,
                                null)
                        .withDisplayNameProvider(FullbrightModule::brightnessMode$lambda$0);
    }

    private FullbrightModule() {
        super("Fullbright", ModuleCategories.getRENDER(), "Убирает темноту", "FullbrightModule");
    }

    private final void clearEffectIfNeeded() {
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (!effectApplied || clientPlayerEntity == null) {
            effectApplied = false;
            return;
        }
        LivingEntity livingEntity = clientPlayerEntity;
        RegistryEntry<StatusEffect> registryEntry = StatusEffects.NIGHT_VISION;
        Intrinsics.checkNotNullExpressionValue(registryEntry, "NIGHT_VISION");
        RegistryEntry<StatusEffect> registryEntry2 = registryEntry;
        boolean bl = false;
        StatusEffectInstance statusEffectInstance = livingEntity.getStatusEffect(registryEntry2);
        if (statusEffectInstance != null
                && this.isInjectedNightVisionEffect(statusEffectInstance)) {
            livingEntity = clientPlayerEntity;
            RegistryEntry<StatusEffect> registryEntry3 = StatusEffects.NIGHT_VISION;
            Intrinsics.checkNotNullExpressionValue(registryEntry3, "NIGHT_VISION");
            registryEntry2 = registryEntry3;
            bl = false;
            livingEntity.removeStatusEffect(registryEntry2);
        }
        effectApplied = false;
    }

    private final void applyGammaMode() {
        SimpleOption<Double> simpleOption = MinecraftAccess.getMc().options.getGamma();
        Intrinsics.checkNotNullExpressionValue(simpleOption, "gamma(...)");
        SimpleOption<Double> simpleOption2 = simpleOption;
        if (previousGamma == null) {
            previousGamma = simpleOption2.getValue();
        }
        ((OptionInstanceAccessor) ((Object) simpleOption2)).rain$setValue(16.0);
    }

    @Override
    public void onDisable() {
        this.clearEffectIfNeeded();
        this.restoreGammaIfNeeded();
        super.onDisable();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean isInjectedNightVisionEffect(
            @NotNull StatusEffectInstance statusEffectInstance) {
        Intrinsics.checkNotNullParameter(statusEffectInstance, "effect");
        if (!Intrinsics.areEqual(
                EntityUtils.getEffectType(statusEffectInstance), StatusEffects.NIGHT_VISION))
            return false;
        if (statusEffectInstance.getAmplifier() != 0) return false;
        if (statusEffectInstance.getDuration() <= 0) return false;
        if (statusEffectInstance.getDuration() > 400) return false;
        if (statusEffectInstance.isAmbient()) return false;
        StatusEffectInstance statusEffectInstance2 = statusEffectInstance;
        boolean bl = false;
        if (statusEffectInstance2.shouldShowParticles()) return false;
        statusEffectInstance2 = statusEffectInstance;
        bl = false;
        if (statusEffectInstance2.shouldShowIcon()) return false;
        return true;
    }

    private static final String brightnessMode$lambda$0(String string) {
        Intrinsics.checkNotNullParameter(string, "it");
        String string2 = string;
        return Intrinsics.areEqual(string2, MODE_GAMMA)
                ? "Гамма"
                : (Intrinsics.areEqual(string2, MODE_NIGHT_VISION) ? "Ночное зрение" : string);
    }

    private final void applyEffectMode() {
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity == null) {
            return;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        clientPlayerEntity2.addStatusEffect(
                new StatusEffectInstance(StatusEffects.NIGHT_VISION, 400, 0, false, false, false));
        effectApplied = true;
    }
}
