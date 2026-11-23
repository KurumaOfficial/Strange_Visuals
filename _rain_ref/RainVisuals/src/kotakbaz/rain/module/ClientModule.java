package kotakbaz.rain.module;

import kotakbaz.rain.audio.ClientSounds;
import kotakbaz.rain.config.ConfigAutoSave;
import kotakbaz.rain.config.DraggableConfigStore;
import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.input.Bindable;
import kotakbaz.rain.module.modules.hud.InterfaceModule;
import kotakbaz.rain.module.modules.hud.NotifyModule;
import kotakbaz.rain.setting.ClientColorSetting;
import kotakbaz.rain.setting.ModSetting;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.Setting;
import kotakbaz.rain.setting.impl.BindSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.setting.impl.TextSetting;
import kotakbaz.rain.ui.hud.DraggableElement;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import net.minecraft.client.sound.PositionedSoundInstance;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;

public class ClientModule implements Bindable, Toggleable {
    @NotNull private Function0<Boolean> visibleInGui;
    private int key;
    private boolean preferredEnabled;
    @NotNull private final LinkedHashSet<String> legacyConfigKeys;
    private boolean enabled;
    @NotNull private final String name;
    @NotNull private final ModuleCategory category;
    @NotNull private final String desc;
    @NotNull private Function0<Boolean> available;
    @NotNull private final List<Setting<?>> settings;
    @NotNull private final String configKey;

    private static final boolean visibleInGui$lambda$0() {
        return true;
    }

    @NotNull
    protected final TextSetting text(
            @NotNull String string, @NotNull String string2, int n, @NotNull String string3) {
        Intrinsics.checkNotNullParameter(string, "name");
        Intrinsics.checkNotNullParameter(string2, "default");
        Intrinsics.checkNotNullParameter(string3, "configKey");
        TextSetting textSetting = new TextSetting(string, string2, n, string3);
        List<Setting<?>> list = this.settings;
        Setting settingValue2 = textSetting;
        boolean bl = false;
        list.add(settingValue2);
        return textSetting;
    }

    private final void playToggleSound(boolean bl) {
        if (MinecraftAccess.getMc().player == null) {
            return;
        }
        MinecraftAccess.getMc()
                .getSoundManager()
                .play(
                        PositionedSoundInstance.ui(
                                bl
                                        ? ClientSounds.INSTANCE.getMODULE_ENABLE()
                                        : ClientSounds.INSTANCE.getMODULE_DISABLE(),
                                1.0f,
                                1.0f));
    }

    public static /* synthetic */ ModeSetting mode$default(
            ClientModule clientModule,
            String string,
            List list,
            int n,
            String string2,
            List list2,
            int n2,
            Object object) {
        if (object != null) {
            throw new UnsupportedOperationException(
                    "Super calls with default arguments not supported in this target, function: mode");
        }
        if ((n2 & 4) != 0) {
            n = 0;
        }
        return clientModule.mode(string, list, n, string2, list2);
    }

    public static /* synthetic */ TextSetting text$default(
            ClientModule clientModule,
            String string,
            String string2,
            int n,
            String string3,
            int n2,
            Object object) {
        if (object != null) {
            throw new UnsupportedOperationException(
                    "Super calls with default arguments not supported in this target, function: text");
        }
        if ((n2 & 2) != 0) {
            string2 = "";
        }
        if ((n2 & 4) != 0) {
            n = 48;
        }
        return clientModule.text(string, string2, n, string3);
    }

    private static final boolean clientColor$lambda$0() {
        return InterfaceModule.INSTANCE.isEnabled();
    }

    @Override
    public void onKey() {
        if (!(this.canBind() && this.canToggle() && this.isAvailable())) {
            return;
        }
        this.toggle();
        NotifyModule.INSTANCE.showModuleState(this, this.isEnabled());
    }

    public boolean canBind() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    public final boolean isPreferredEnabled() {
        return this.preferredEnabled;
    }

    public static /* synthetic */ BooleanSetting booleanSettingDefault(
            ClientModule clientModule,
            String string,
            boolean bl,
            String string2,
            int n,
            Object object) {
        if (object != null) {
            throw new UnsupportedOperationException(
                    "Super calls with default arguments not supported in this target, function: boolean");
        }
        if ((n & 2) != 0) {
            bl = false;
        }
        return clientModule.booleanSetting(string, bl, string2);
    }

    @NotNull
    public final ClientModule withConfigAliases(String... stringArray) {
        Intrinsics.checkNotNullParameter(stringArray, "aliases");
        String[] stringArray2 = stringArray;
        boolean bl = false;
        int n = stringArray2.length;
        for (int i = 0; i < n; ++i) {
            String string;
            String string2 = string = stringArray2[i];
            boolean bl2 = false;
            if (!(!StringsKt.isBlank(string2))) {
                boolean bl3 = false;
                String string3 = "config alias cannot be blank";
                throw new IllegalArgumentException(string3.toString());
            }
            ((Collection) this.legacyConfigKeys).add(string2);
        }
        return this;
    }

    @Override
    public int getKey() {
        return this.key;
    }

    @NotNull
    protected final BindSetting bind(@NotNull String string, int n, @NotNull String string2) {
        Intrinsics.checkNotNullParameter(string, "name");
        Intrinsics.checkNotNullParameter(string2, "configKey");
        BindSetting bindSetting = new BindSetting(string, n, string2);
        List<Setting<?>> list = this.settings;
        Setting settingValue2 = bindSetting;
        boolean bl = false;
        list.add(settingValue2);
        return bindSetting;
    }

    private final void superEnable() {
        EventBus.INSTANCE.register(this);
    }

    public final void syncEnabledState() {
        boolean bl;
        boolean bl2 = bl = this.preferredEnabled && this.isAvailable();
        if (bl == this.enabled) {
            return;
        }
        this.enabled = bl;
        if (bl) {
            this.superEnable();
            this.onEnable();
            this.playToggleSound(true);
        } else {
            this.superDisable();
            this.onDisable();
            this.playToggleSound(false);
        }
    }

    @NotNull
    protected final ColorSetting color(
            @NotNull String string, @NotNull Color color, @NotNull String string2) {
        Intrinsics.checkNotNullParameter(string, "name");
        Intrinsics.checkNotNullParameter(color, "default");
        Intrinsics.checkNotNullParameter(string2, "configKey");
        ColorSetting colorSetting = new ColorSetting(string, color, string2);
        List<Setting<?>> list = this.settings;
        Setting settingValue2 = colorSetting;
        boolean bl = false;
        list.add(settingValue2);
        return colorSetting;
    }

    @NotNull
    public ClientModule addAvailabilityCondition(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "condition");
        Function0<Boolean> function02 = this.available;
        this.available =
                () -> ClientModule.addAvailabilityCondition$lambda$0(function02, function0);
        this.syncEnabledState();
        return this;
    }

    public static /* synthetic */ ClientColorSetting clientColor$default(
            ClientModule clientModule,
            String string,
            Color color,
            String string2,
            String string3,
            int n,
            Object object) {
        if (object != null) {
            throw new UnsupportedOperationException(
                    "Super calls with default arguments not supported in this target, function: clientColor");
        }
        if ((n & 1) != 0) {
            string = "Color";
        }
        if ((n & 2) != 0) {
            Color color2 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
            color = color2;
        }
        if ((n & 4) != 0) {
            string2 = "Client Color";
        }
        return clientModule.clientColor(string, color, string2, string3);
    }

    @Override
    public void setEnabled(boolean bl) {
        if (this.preferredEnabled == bl) {
            return;
        }
        this.preferredEnabled = bl;
        this.syncEnabledState();
        ConfigAutoSave.INSTANCE.requestSave();
    }

    public void onBindAttempt() {}

    @NotNull
    protected final ClientColorSetting clientColor(
            @NotNull String string,
            @NotNull Color color,
            @NotNull String string2,
            @NotNull String string3) {
        Intrinsics.checkNotNullParameter(string, "colorName");
        Intrinsics.checkNotNullParameter(color, "default");
        Intrinsics.checkNotNullParameter(string2, "clientColorName");
        Intrinsics.checkNotNullParameter(string3, "configKeyPrefix");
        Setting settingValue2 =
                ClientModule.booleanSettingDefault(
                                this, string2, false, string3 + ".clientColor", 2, null)
                        .setVisible(ClientModule::clientColor$lambda$0);
        Setting setting2 =
                this.color(string, color, string3 + ".color")
                        .setVisible(
                                () ->
                                        ClientModule.clientColor$lambda$1(
                                                (BooleanSetting) settingValue2));
        return new ClientColorSetting((BooleanSetting) settingValue2, (ColorSetting) setting2);
    }

    public final boolean isVisibleInGui() {
        return this.visibleInGui.invoke();
    }

    public void onEnable() {}

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    protected final BooleanSetting booleanSetting(
            @NotNull String string, boolean bl, @NotNull String string2) {
        Intrinsics.checkNotNullParameter(string, "name");
        Intrinsics.checkNotNullParameter(string2, "configKey");
        BooleanSetting booleanSettingValue2 = new BooleanSetting(string, bl, string2);
        List<Setting<?>> list = this.settings;
        Setting settingValue2 = booleanSettingValue2;
        boolean bl2 = false;
        list.add(settingValue2);
        return booleanSettingValue2;
    }

    private static final boolean available$lambda$0() {
        return true;
    }

    public ClientModule(
            @NotNull String string,
            @NotNull ModuleCategory moduleCategory,
            @NotNull String string2,
            @NotNull String string3) {
        this(
                prepareConstructor1(string, moduleCategory, string2, string3),
                string,
                moduleCategory,
                string2,
                string3);
    }

    public void onDisable() {}

    @NotNull
    public final List<Setting<?>> getSettings() {
        return this.settings;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    @NotNull
    public ClientModule addVisibleInGuiCondition(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "condition");
        Function0<Boolean> function02 = this.visibleInGui;
        this.visibleInGui =
                () -> ClientModule.addVisibleInGuiCondition$lambda$0(function02, function0);
        return this;
    }

    public static /* synthetic */ SliderSetting slider$default(
            ClientModule clientModule,
            String string,
            float f,
            float f2,
            float f3,
            float f4,
            String string2,
            int n,
            Object object) {
        if (object != null) {
            throw new UnsupportedOperationException(
                    "Super calls with default arguments not supported in this target, function: slider");
        }
        if ((n & 0x10) != 0) {
            f4 = 0.0f;
        }
        return clientModule.slider(string, f, f2, f3, f4, string2);
    }

    private final void superDisable() {
        EventBus.INSTANCE.unregister(this);
    }

    private static final boolean addAvailabilityCondition$lambda$0(
            Function0 function0, Function0 function02) {
        return (Boolean) function0.invoke() != false && (Boolean) function02.invoke() != false;
    }

    public static /* synthetic */ BindSetting bind$default(
            ClientModule clientModule,
            String string,
            int n,
            String string2,
            int n2,
            Object object) {
        if (object != null) {
            throw new UnsupportedOperationException(
                    "Super calls with default arguments not supported in this target, function: bind");
        }
        if ((n2 & 2) != 0) {
            n = -1;
        }
        return clientModule.bind(string, n, string2);
    }

    public static /* synthetic */ ModSetting mod$default(
            ClientModule clientModule,
            String string,
            List list,
            int n,
            String string2,
            List list2,
            int n2,
            Object object) {
        if (object != null) {
            throw new UnsupportedOperationException(
                    "Super calls with default arguments not supported in this target, function: mod");
        }
        if ((n2 & 4) != 0) {
            n = 0;
        }
        return clientModule.mod(string, list, n, string2, list2);
    }

    private static final boolean clientColor$lambda$1(BooleanSetting booleanSettingValue2) {
        return !InterfaceModule.INSTANCE.isEnabled()
                || (Boolean) booleanSettingValue2.getValue() == false;
    }

    private static final boolean addVisibleInGuiCondition$lambda$0(
            Function0 function0, Function0 function02) {
        return (Boolean) function0.invoke() != false && (Boolean) function02.invoke() != false;
    }

    @NotNull
    public final List<String> acceptedConfigKeys() {
        Object object;
        List<String> iterable = CollectionsKt.createListBuilder();
        List<String> list = iterable;
        boolean bl = false;
        list.add(this.configKey);
        list.addAll((Collection) this.legacyConfigKeys);
        String string = this.moduleClassConfigKey();
        if (string != null) {
            object = string;
            boolean bl2 = false;
            list.add((String) object);
        }
        iterable = CollectionsKt.build(iterable);
        boolean bl3 = false;
        HashSet<String> hashSet = new HashSet<String>();
        object = new ArrayList();
        for (Object e : iterable) {
            String string2 = (String) e;
            boolean bl4 = false;
            String string3 = string2.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
            string2 = string3;
            if (!hashSet.add(string2)) continue;
            ((ArrayList) object).add(e);
        }
        return (List) object;
    }

    @NotNull
    public final String getConfigKey() {
        return this.configKey;
    }

    private final String moduleClassConfigKey() {
        String string;
        String string2 = string = this.getClass().getSimpleName();
        boolean bl = false;
        return !StringsKt.isBlank(string2) ? string : null;
    }

    public static /* synthetic */ ColorSetting color$default(
            ClientModule clientModule,
            String string,
            Color color,
            String string2,
            int n,
            Object object) {
        if (object != null) {
            throw new UnsupportedOperationException(
                    "Super calls with default arguments not supported in this target, function: color");
        }
        if ((n & 2) != 0) {
            Color color2 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
            color = color2;
        }
        return clientModule.color(string, color, string2);
    }

    @Override
    public void toggle() {
        this.setEnabled(!this.preferredEnabled);
    }

    @NotNull
    protected final SliderSetting slider(
            @NotNull String string,
            float f,
            float f2,
            float f3,
            float f4,
            @NotNull String string2) {
        Intrinsics.checkNotNullParameter(string, "name");
        Intrinsics.checkNotNullParameter(string2, "configKey");
        SliderSetting sliderSetting = new SliderSetting(string, f, f2, f3, f4, string2);
        List<Setting<?>> list = this.settings;
        Setting settingValue2 = sliderSetting;
        boolean bl = false;
        list.add(settingValue2);
        return sliderSetting;
    }

    @NotNull
    public ClientModule setVisibleInGui(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "condition");
        this.visibleInGui = function0;
        return this;
    }

    @Override
    public void setKey(int n) {
        if (this.key == n) {
            return;
        }
        this.key = n;
        ConfigAutoSave.INSTANCE.requestSave();
    }

    @NotNull
    protected final ModeSetting mode(
            @NotNull String string,
            @NotNull List<String> list,
            int n,
            @NotNull String string2,
            @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(string, "name");
        Intrinsics.checkNotNullParameter(list, "modes");
        Intrinsics.checkNotNullParameter(string2, "configKey");
        Intrinsics.checkNotNullParameter(list2, "modeKeys");
        ModeSetting modeSetting = new ModeSetting(string, list, n, string2, list2);
        List<Setting<?>> list3 = this.settings;
        Setting settingValue2 = modeSetting;
        boolean bl = false;
        list3.add(settingValue2);
        return modeSetting;
    }

    public static /* synthetic */ DraggableElement draggable$default(
            ClientModule clientModule, String string, float f, float f2, int n, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException(
                    "Super calls with default arguments not supported in this target, function: draggable");
        }
        if ((n & 1) != 0) {
            string = clientModule.name;
        }
        if ((n & 2) != 0) {
            f = 20.0f;
        }
        if ((n & 4) != 0) {
            f2 = 20.0f;
        }
        return clientModule.draggable(string, f, f2);
    }

    @NotNull
    public final ModuleCategory getCategory() {
        return this.category;
    }

    public final boolean isAvailable() {
        return this.available.invoke();
    }

    @NotNull
    protected final DraggableElement draggable(@NotNull String string, float f, float f2) {
        Intrinsics.checkNotNullParameter(string, "name");
        return DraggableConfigStore.INSTANCE.create(this, string, f, f2);
    }

    public boolean canToggle() {
        return true;
    }

    @NotNull
    protected final ModSetting mod(
            @NotNull String string,
            @NotNull List<String> list,
            int n,
            @NotNull String string2,
            @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(string, "name");
        Intrinsics.checkNotNullParameter(list, "modes");
        Intrinsics.checkNotNullParameter(string2, "configKey");
        Intrinsics.checkNotNullParameter(list2, "modeKeys");
        ModSetting modSetting = new ModSetting(string, list, n, string2, list2);
        List<Setting<?>> list3 = this.settings;
        Setting settingValue2 = modSetting;
        boolean bl = false;
        list3.add(settingValue2);
        return modSetting;
    }

    @NotNull
    public ClientModule setAvailable(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "condition");
        this.available = function0;
        this.syncEnabledState();
        return this;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String string,
            @NotNull ModuleCategory moduleCategory,
            @NotNull String string2,
            @NotNull String string3) {

        Intrinsics.checkNotNullParameter(string, "name");
        Intrinsics.checkNotNullParameter(moduleCategory, "category");
        Intrinsics.checkNotNullParameter(string2, "desc");
        Intrinsics.checkNotNullParameter(string3, "configKey");

        return null;
    }

    private ClientModule(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String string,
            @NotNull ModuleCategory moduleCategory,
            @NotNull String string2,
            @NotNull String string3) {
        super();
        this.name = string;
        this.category = moduleCategory;
        this.desc = string2;
        this.configKey = string3;
        this.legacyConfigKeys = new LinkedHashSet();
        this.key = -1;
        this.visibleInGui = ClientModule::visibleInGui$lambda$0;
        this.available = ClientModule::available$lambda$0;
        this.settings = new ArrayList();
        if (!(!StringsKt.isBlank(this.configKey))) {
            boolean bl = false;
            String string4 = "configKey cannot be blank";
            throw new IllegalArgumentException(string4.toString());
        }
        ((Collection) this.legacyConfigKeys).add(this.name);
    }
}
