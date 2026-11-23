package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.KeyEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BindSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.Entity;

import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

public final class PerspectiveModule extends ClientModule {
    @NotNull private static final BooleanSetting holdMode;
    private static float cameraYaw;
    private static boolean perspectiveActive;
    private static float cameraPitch;
    @NotNull private static final BindSetting perspectiveKey;
    private static final int INPUT_MOUSE_OFFSET = 400;
    @NotNull public static final PerspectiveModule INSTANCE;
    private static final float MAX_CAMERA_PITCH = 90.0F;
    private static boolean held;

    private final void resetState() {
        perspectiveActive = false;
        held = false;
        cameraPitch = 0.0F;
        cameraYaw = 0.0F;
    }

    private final boolean canHandlePerspectiveInput() {
        return MinecraftAccess.getMc().currentScreen == null
                && RainClient.INSTANCE.getCustomScreen() == null;
    }

    private final boolean isBindPressedNow() {
        int var1 = ((Number) perspectiveKey.getValue()).intValue();
        if (var1 <= 0) {
            return false;
        } else {
            long var2 = MinecraftAccess.getMc().getWindow().getHandle();
            if (var1 >= 400) {
                int var4 = var1 - 400;
                return var4 >= 0 && var4 <= 7 ? GLFW.glfwGetMouseButton(var2, var4) == 1 : false;
            } else {
                return GLFW.glfwGetKey(var2, var1) == 1;
            }
        }
    }

    public final float cameraYaw() {
        return cameraYaw;
    }

    public final void rotateCamera(double var1, double var3) {
        if (this.isPerspectiveActive()) {
            cameraYaw += (float) (var1 / 8.0);
            cameraPitch += (float) (var3 / 8.0);
            cameraPitch = RangesKt.coerceIn(cameraPitch, -90.0F, 90.0F);
        }
    }

    private final void captureCamera(float var1, float var2) {
        cameraPitch = var1;
        cameraYaw = var2;
    }

    public final float cameraPitch() {
        return cameraPitch;
    }

    public void onEnable() {
        super.onEnable();
        this.resetState();
    }

    private PerspectiveModule() {
        super(
                "Perspective",
                ModuleCategories.getRENDER(),
                "Улучшеный вид от третьего лица",
                "PerspectiveModule");
    }

    public final boolean isPerspectiveActive() {
        return this.isEnabled() && perspectiveActive && MinecraftAccess.getMc().player != null;
    }

    @Subscribe
    public final void onKey(@NotNull KeyEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 != null) {
            ClientPlayerEntity var2 = var10000;
            if (MinecraftAccess.getMc().world != null
                    && !(Boolean) holdMode.getValue()
                    && this.canHandlePerspectiveInput()) {
                Integer var7 = (Integer) var1.get(KeyEvent.Companion.getBUTTON());
                if (var7 != null) {
                    int var3 = var7;
                    boolean var4 =
                            Intrinsics.areEqual(var1.get(KeyEvent.Companion.getMOUSE()), true);
                    boolean var5 =
                            Intrinsics.areEqual(var1.get(KeyEvent.Companion.getRELEASE()), true);
                    if (!var5) {
                        int var6 = var4 ? var3 + 400 : var3;
                        if (var6 == ((Number) perspectiveKey.getValue()).intValue()) {
                            perspectiveActive = !perspectiveActive;
                            this.captureCamera(
                                    EntityUtils.getPitch((Entity) var2),
                                    EntityUtils.getYaw((Entity) var2));
                            GameOptions var8 = MinecraftAccess.getMc().options;
                            Intrinsics.checkNotNullExpressionValue(var8, "options");
                            EntityUtils.setPerspective(
                                    var8,
                                    perspectiveActive
                                            ? Perspective.THIRD_PERSON_BACK
                                            : Perspective.FIRST_PERSON);
                        }
                    }
                }
            }
        }
    }

    public void onDisable() {
        this.disablePerspective(true);
        this.resetState();
        super.onDisable();
    }

    private final void disablePerspective(boolean var1) {
        if (perspectiveActive || held) {
            perspectiveActive = false;
            held = false;
            if (var1) {
                GameOptions var10000 = MinecraftAccess.getMc().options;
                Intrinsics.checkNotNullExpressionValue(var10000, "options");
                EntityUtils.setPerspective(var10000, Perspective.FIRST_PERSON);
            }
        }
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 == null) {
            PerspectiveModule var3 = this;
            boolean var4 = false;
            var3.disablePerspective(true);
        } else {
            ClientPlayerEntity var2 = var10000;
            if ((Boolean) holdMode.getValue()) {
                if (!this.canHandlePerspectiveInput()) {
                    this.disablePerspective(true);
                    return;
                }

                perspectiveActive = this.isBindPressedNow();
                if (perspectiveActive && !held) {
                    held = true;
                    this.captureCamera(
                            EntityUtils.getPitch((Entity) var2), EntityUtils.getYaw((Entity) var2));
                    GameOptions var5 = MinecraftAccess.getMc().options;
                    Intrinsics.checkNotNullExpressionValue(var5, "options");
                    EntityUtils.setPerspective(var5, Perspective.THIRD_PERSON_BACK);
                }
            }

            if (!perspectiveActive && held) {
                held = false;
                GameOptions var6 = MinecraftAccess.getMc().options;
                Intrinsics.checkNotNullExpressionValue(var6, "options");
                EntityUtils.setPerspective(var6, Perspective.FIRST_PERSON);
            }

            if (perspectiveActive) {
                GameOptions var7 = MinecraftAccess.getMc().options;
                Intrinsics.checkNotNullExpressionValue(var7, "options");
                if (EntityUtils.getPerspective(var7) != Perspective.THIRD_PERSON_BACK) {
                    perspectiveActive = false;
                }
            }
        }
    }

    static {
        INSTANCE = new PerspectiveModule();
        perspectiveKey = PerspectiveModule.INSTANCE.bind("Кнопка", 293, "perspectiveKey");
        holdMode = PerspectiveModule.INSTANCE.booleanSetting("Режим удержания", false, "holdMode");
    }
}
