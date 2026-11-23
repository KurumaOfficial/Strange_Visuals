package kotakbaz.rain.ui.menu;

import kotlin.jvm.internal.PropertyReference1Impl;

public final class ClickGuiScreenKeyAdapter extends PropertyReference1Impl {
    public static final ClickGuiScreenKeyAdapter INSTANCE;

    public Object get(Object var1) {
        return ((ClickGuiScreenGeneratedConfigKey) var1).getKey();
    }

    public ClickGuiScreenKeyAdapter() {
        super(ClickGuiScreenGeneratedConfigKey.class, "key", "getKey()Ljava/lang/String;", 0);
    }

    static {
        INSTANCE = new ClickGuiScreenKeyAdapter();
    }
}
