package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.AttackEvent;
import kotakbaz.rain.event.impl.KeyEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.impl.BindSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.gui.Click;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.util.Arm;

import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public final class ChangeHandModule extends ClientModule {
    private static final int INPUT_MOUSE_OFFSET = 400;
    @NotNull public static final ChangeHandModule INSTANCE;
    private static boolean attackModePressed;
    @NotNull private static final String MODE_BY_KEY = "По кнопке";
    @NotNull private static final String MODE_ON_ATTACK = "При ударе";
    @NotNull private static final BindSetting changeHandKey;
    private static boolean keyModePressed;
    @NotNull private static final BooleanSetting onlyOnHit;
    @NotNull private static final ModeSetting changeMode;

    private final void changeMainArm() {
        SimpleOption<Arm> simpleOption = MinecraftAccess.getMc().options.getMainArm();
        Intrinsics.checkNotNullExpressionValue(simpleOption, "mainHand(...)");
        SimpleOption<Arm> simpleOption2 = simpleOption;
        Arm arm = simpleOption2.getValue() == Arm.RIGHT ? Arm.LEFT : Arm.RIGHT;
        simpleOption2.setValue(arm);
        MinecraftAccess.getMc().options.write();
    }

    private final void handleKeyMode(int n, boolean bl, boolean bl2) {
        int n2 = this.toIncomingCode(n, bl);
        if (((Number) changeHandKey.getValue()).intValue() == -1
                || n2 != ((Number) changeHandKey.getValue()).intValue()) {
            return;
        }
        if (bl2) {
            keyModePressed = false;
            return;
        }
        if (keyModePressed) {
            return;
        }
        keyModePressed = true;
        this.changeMainArm();
    }

    private final void resetInputState() {
        keyModePressed = false;
        attackModePressed = false;
    }

    @Subscribe
    public final void onAttack(@NotNull AttackEvent var1) {
        if (this.canProcessInput()
                && MODE_ON_ATTACK.equals(changeMode.getValue())
                && Boolean.TRUE.equals(onlyOnHit.getValue())) this.changeMainArm();
    }

    private static final boolean changeHandKey$lambda$0() {
        return Intrinsics.areEqual(changeMode.getValue(), MODE_BY_KEY);
    }

    private final boolean matchesAttackKey(int n, boolean bl) {
        KeyBinding keyBinding = MinecraftAccess.getMc().options.attackKey;
        Intrinsics.checkNotNullExpressionValue(keyBinding, "keyAttack");
        KeyBinding keyBinding2 = keyBinding;
        return bl
                ? keyBinding2.matchesMouse(new Click(0.0, 0.0, new MouseInput(n, 0)))
                : keyBinding2.matchesKey(new KeyInput(n, GLFW.glfwGetKeyScancode(n), 0));
    }

    private final void handleAttackMode(int n, boolean bl, boolean bl2) {
        if (!this.matchesAttackKey(n, bl)) {
            return;
        }
        if (bl2) {
            attackModePressed = false;
            return;
        }
        if (attackModePressed) {
            return;
        }
        attackModePressed = true;
        this.changeMainArm();
    }

    @Subscribe
    public final void onKey(@NotNull KeyEvent var1) {
        if (!this.canProcessInput()) return;
        Integer button = var1.get(KeyEvent.Companion.getBUTTON());
        if (button == null) return;
        boolean mouse = Boolean.TRUE.equals(var1.get(KeyEvent.Companion.getMOUSE()));
        boolean release = Boolean.TRUE.equals(var1.get(KeyEvent.Companion.getRELEASE()));
        if (MODE_BY_KEY.equals(changeMode.getValue())) this.handleKeyMode(button, mouse, release);
        else if (!Boolean.TRUE.equals(onlyOnHit.getValue()))
            this.handleAttackMode(button, mouse, release);
    }

    @Override
    public void onDisable() {
        this.resetInputState();
    }

    private static final boolean onlyOnHit$lambda$0() {
        return Intrinsics.areEqual(changeMode.getValue(), MODE_ON_ATTACK);
    }

    @Override
    public void onEnable() {
        this.resetInputState();
    }

    private final boolean canProcessInput() {
        return MinecraftAccess.getMc().player != null
                && MinecraftAccess.getMc().world != null
                && MinecraftAccess.getMc().currentScreen == null;
    }

    public final boolean shouldKeepLeftOffhandSlotInHud() {
        return this.isEnabled() && Intrinsics.areEqual(changeMode.getValue(), MODE_ON_ATTACK);
    }

    private ChangeHandModule() {
        super(
                "ChangeHand",
                ModuleCategories.getPLAYER(),
                "Изменение ведущей руки",
                "ChangeHandModule");
    }

    private final int toIncomingCode(int n, boolean bl) {
        return bl ? n + 400 : n;
    }

    public static /* synthetic */ String lamda$onAttack$1_7a11426a() {
        return "event";
    }

    public static /* synthetic */ String lamda$onAttack$2_69c70b62() {
        return MODE_ON_ATTACK;
    }

    public static /* synthetic */ String lamda$onKey$1_7f5179be() {
        return "event";
    }

    public static /* synthetic */ String lamda$onKey$2_4295b0b8() {
        return MODE_BY_KEY;
    }

    public static /* synthetic */ String lamda$onKey$3_ab8b1ef() {
        return MODE_ON_ATTACK;
    }

    static {
        String[] stringArray = new String[2];
        stringArray[0] = MODE_BY_KEY;
        stringArray[1] = MODE_ON_ATTACK;
        List<String> list = CollectionsKt.listOf(stringArray);
        stringArray = new String[2];
        stringArray[0] = "byKey";
        stringArray[1] = "onAttack";
        INSTANCE = new ChangeHandModule();
        changeMode =
                ClientModule.mode$default(
                        INSTANCE,
                        "Режим",
                        list,
                        0,
                        "changeMode",
                        CollectionsKt.listOf(stringArray),
                        4,
                        null);
        changeHandKey =
                INSTANCE.bind("Кнопка", 72, "changeHandKey")
                        .setVisible(ChangeHandModule::changeHandKey$lambda$0);
        onlyOnHit =
                INSTANCE.booleanSetting("При попадании", true, "onlyOnHit")
                        .setVisible(ChangeHandModule::onlyOnHit$lambda$0);
    }
}
