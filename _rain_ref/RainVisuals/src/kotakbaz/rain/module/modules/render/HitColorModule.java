package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.hud.InterfaceModule;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;

public final class HitColorModule extends ClientModule {
    @NotNull private static final BooleanSetting useClientColor;
    @NotNull private static final SliderSetting alpha;
    @NotNull private static final ColorSetting hitColor;
    @Nullable private static ClientWorld trackedWorld;
    @NotNull private static final BooleanSetting armor;
    private static final float DAMAGE_FADE_IN_SPEED = 15.0f;
    @NotNull public static final HitColorModule INSTANCE;
    private static final float DAMAGE_FADE_OUT_SPEED = 8.0f;
    @NotNull private static final HashMap<Integer, HitColorModuleDamageAnimation> damageAnimations;
    @NotNull private static final BooleanSetting smooth;

    @NotNull
    public final Color getColor() {
        Color color =
                (Boolean) useClientColor.getValue() != false && InterfaceModule.INSTANCE.isEnabled()
                        ? InterfaceModule.INSTANCE.getClientColor()
                        : (Color) hitColor.getValue();
        return new Color(
                color.getRed(),
                color.getGreen(),
                color.getBlue(),
                (int) ((Number) alpha.getValue()).floatValue());
    }

    private static final boolean hitColor$lambda$0() {
        return (Boolean) useClientColor.getValue() == false
                || !InterfaceModule.INSTANCE.isEnabled();
    }

    @Override
    public void onDisable() {
        this.clearState(null);
    }

    public final boolean isSmoothEnabled() {
        return (Boolean) smooth.getValue();
    }

    private final float damageProgress(int n) {
        ClientWorld clientWorld = MinecraftAccess.getMc().world;
        if (clientWorld == null) {
            HitColorModule hitColorModule = this;
            boolean bl = false;
            hitColorModule.clearState(null);
            return 0.0f;
        }
        ClientWorld clientWorld2 = clientWorld;
        if (trackedWorld != clientWorld2) {
            this.clearState(clientWorld2);
        }
        Object object = clientWorld2;
        int n2 = n;
        boolean bl = false;
        Entity entity = ((ClientWorld) object).getEntityById(n2);
        LivingEntity livingEntity = entity instanceof LivingEntity ? (LivingEntity) entity : null;
        if (livingEntity == null) {
            object = this;
            n2 = 0;
            damageAnimations.remove(n);
            return 0.0f;
        }
        LivingEntity livingEntity2 = livingEntity;
        return this.updateDamageAnimation(livingEntity2);
    }

    private final void clearState(ClientWorld clientWorld) {
        damageAnimations.clear();
        trackedWorld = clientWorld;
    }

    private HitColorModule() {
        super(
                "HitColor",
                ModuleCategories.getRENDER(),
                "Изменение цвета эффекта урона",
                "HitColorModule");
    }

    public final boolean shouldColorArmor() {
        return (Boolean) armor.getValue();
    }

    @Override
    public void onEnable() {
        HitColorModule.clearState$default(this, null, 1, null);
    }

    static {
        INSTANCE = new HitColorModule();
        armor = INSTANCE.booleanSetting("Наложить на броню", true, "armor");
        useClientColor =
                INSTANCE.booleanSetting("Цвет клиента", false, "useClientColor")
                        .setVisible(HitColorModule::useClientColor$lambda$0);
        Color color = Color.RED;
        Intrinsics.checkNotNullExpressionValue(color, "RED");
        hitColor =
                INSTANCE.color("Цвет", color, "hitColor")
                        .setVisible(HitColorModule::hitColor$lambda$0);
        alpha = INSTANCE.slider("Прозрачность", 255.0f, 0.0f, 255.0f, 1.0f, "alpha");
        smooth = INSTANCE.booleanSetting("Плавность", false, "smooth");
        damageAnimations = new HashMap();
    }

    public static /* synthetic */ void clearState$default(
            HitColorModule hitColorModule, ClientWorld clientWorld, int n, Object object) {
        if ((n & 1) != 0) {
            clientWorld = MinecraftAccess.getMc().world;
        }
        hitColorModule.clearState(clientWorld);
    }

    private final float updateDamageAnimation(LivingEntity livingEntity) {
        Object object;
        long l = System.currentTimeMillis();
        Map map = damageAnimations;
        Integer n = livingEntity.getId();
        boolean bl = false;
        Object v = map.get(n);
        if (v == null) {
            boolean bl2 = false;
            HitColorModuleDamageAnimation hitColorModuleDamageAnimation =
                    new HitColorModuleDamageAnimation(0.0f, l, 1, null);
            map.put(n, hitColorModuleDamageAnimation);
            object = hitColorModuleDamageAnimation;
        } else {
            object = v;
        }
        HitColorModuleDamageAnimation hitColorModuleDamageAnimation =
                (HitColorModuleDamageAnimation) object;
        float f =
                (float)
                                RangesKt.coerceAtLeast(
                                        l - hitColorModuleDamageAnimation.getLastUpdateAt(), 0L)
                        / 1000.0f;
        hitColorModuleDamageAnimation.setLastUpdateAt(l);
        float f2 = livingEntity.hurtTime > 0 || livingEntity.deathTime > 0 ? 1.0f : 0.0f;
        float f3 = f2 > hitColorModuleDamageAnimation.getProgress() ? 15.0f : 8.0f;
        float f4 = RangesKt.coerceIn(f * f3, 0.0f, 1.0f);
        hitColorModuleDamageAnimation.setProgress(
                hitColorModuleDamageAnimation.getProgress()
                        + (f2 - hitColorModuleDamageAnimation.getProgress()) * f4);
        float f5 = RangesKt.coerceIn(hitColorModuleDamageAnimation.getProgress(), 0.0f, 1.0f);
        if (f5 <= 0.001f && f2 <= 0.0f) {
            damageAnimations.remove(livingEntity.getId());
            return 0.0f;
        }
        return f5;
    }

    public final int resolveOverlay(int n, int n2) {
        if (!this.isEnabled() || !((Boolean) smooth.getValue()).booleanValue()) {
            return n2;
        }
        float f = this.damageProgress(n);
        return f <= 0.001f ? OverlayTexture.DEFAULT_UV : OverlayTexture.getUv(f, true);
    }

    private static final boolean useClientColor$lambda$0() {
        return InterfaceModule.INSTANCE.isEnabled();
    }
}
