package kotakbaz.rain.ui.menu.component;

import kotlin.jvm.internal.PropertyReference1Impl;

public final class ConfigCategoryComponentConfigNameAdapter extends PropertyReference1Impl {
    public static final ConfigCategoryComponentConfigNameAdapter INSTANCE;

    public ConfigCategoryComponentConfigNameAdapter() {
        super(ConfigEntryComponent.class, "configName", "getConfigName()Ljava/lang/String;", 0);
    }

    public Object get(Object var1) {
        return ((ConfigEntryComponent) var1).getConfigName();
    }

    static {
        INSTANCE = new ConfigCategoryComponentConfigNameAdapter();
    }
}
