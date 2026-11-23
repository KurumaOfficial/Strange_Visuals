package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.HandSwingEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class SwingAnimationModule extends ClientModule {
    @NotNull public static final SwingAnimationModule INSTANCE;
    @NotNull private static final ModeSetting modeSetting;
    private static final int MODE_4 = 3;
    @NotNull private static final SliderSetting strength;
    private static final int MODE_3 = 2;
    private static final int MODE_5 = 4;
    private static final int MODE_1 = 0;
    private static final int MODE_2 = 1;

    private SwingAnimationModule() {
        super(
                "SwingAnimation",
                ModuleCategories.getRENDER(),
                "Изменение анимации удара",
                "SwingAnimationModule");
    }

    private final void applyEquipOffset(MatrixStack matrixStack, Arm arm) {
        double d = arm == Arm.RIGHT ? 1.0 : -1.0;
        matrixStack.translate(d * 0.56, -0.52, -0.72);
    }

    private static final boolean strength$lambda$0() {
        return modeSetting.getSelectedIndex() != 0 && modeSetting.getSelectedIndex() != 4;
    }

    @Subscribe
    public final void onHandSwing(@NotNull HandSwingEvent handSwingEvent) {
        Intrinsics.checkNotNullParameter(handSwingEvent, "event");
        Object object = MinecraftAccess.getMc().player;
        if (object == null || (object = ((PlayerLikeEntity) object).getMainArm()) == null) {
            return;
        }
        Object object2 = object;
        if (handSwingEvent.getArm() != object2) {
            return;
        }
        MatrixStack matrixStack = handSwingEvent.getMatrices();
        float f = handSwingEvent.getSwingProgress();
        float f2 = (float) Math.sin((double) MathHelper.sqrt(f) * Math.PI);
        float f3 = (float) Math.sin((double) f * 1.5707963267948966 * 2.0);
        float f4 = object2 == Arm.LEFT ? -1.0f : 1.0f;
        this.applyEquipOffset(matrixStack, (Arm) object2);
        switch (modeSetting.getSelectedIndex()) {
            case 0:
                {
                    matrixStack.multiply(
                            RotationAxis.POSITIVE_Y.rotationDegrees(f4 * (45.0f + f3 * -20.0f)));
                    matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(f4 * f2 * -20.0f));
                    matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(f2 * -80.0f));
                    matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(f4 * -45.0f));
                    break;
                }
            case 1:
                {
                    matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(50.0f));
                    matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(f4 * -60.0f));
                    matrixStack.multiply(
                            RotationAxis.POSITIVE_Z.rotationDegrees(
                                    f4
                                            * (110.0f
                                                    + ((Number) strength.getValue()).floatValue()
                                                            * f2)));
                    break;
                }
            case 2:
                {
                    matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(50.0f));
                    matrixStack.multiply(
                            RotationAxis.POSITIVE_Y.rotationDegrees(
                                    f4
                                            * (-30.0f * (1.0f - f2)
                                                    - 30.0f
                                                    + (((Number) strength.getValue()).floatValue()
                                                                    - 20.0f)
                                                            * f2)));
                    matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(f4 * 110.0f));
                    break;
                }
            case 3:
                {
                    matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(f4 * 90.0f));
                    matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(f4 * -30.0f));
                    matrixStack.multiply(
                            RotationAxis.POSITIVE_X.rotationDegrees(
                                    -90.0f
                                            - ((Number) strength.getValue()).floatValue() * f3
                                            + 10.0f));
                    break;
                }
            case 4:
                {
                    float f5 = f * -360.0f;
                    matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(f5));
                }
        }
        handSwingEvent.setCancel(true);
    }

    static {
        String[] stringArray = new String[5];
        stringArray[0] = "1";
        stringArray[1] = "2";
        stringArray[2] = "3";
        stringArray[3] = "4";
        stringArray[4] = "5";
        List<String> list = CollectionsKt.listOf(stringArray);
        stringArray = new String[5];
        stringArray[0] = "animation1";
        stringArray[1] = "animation2";
        stringArray[2] = "animation3";
        stringArray[3] = "animation4";
        stringArray[4] = "animation5";
        INSTANCE = new SwingAnimationModule();
        modeSetting =
                ClientModule.mode$default(
                        INSTANCE,
                        "Анимация",
                        list,
                        0,
                        "modeSetting",
                        CollectionsKt.listOf(stringArray),
                        4,
                        null);
        strength =
                INSTANCE.slider("Сила", 20.0f, 20.0f, 75.0f, 0.1f, "strength")
                        .setVisible(SwingAnimationModule::strength$lambda$0);
    }
}
