package kotakbaz.rain.ui.menu.component;

import kotlin.jvm.internal.PropertyReference1Impl;

public final class AvatarCategoryComponentKeyAdapter extends PropertyReference1Impl {
    public static final AvatarCategoryComponentKeyAdapter INSTANCE;

    public Object get(Object var1) {
        return ((AvatarCategoryComponentModelCard) var1).getKey();
    }

    public AvatarCategoryComponentKeyAdapter() {
        super(AvatarCategoryComponentModelCard.class, "key", "getKey()Ljava/lang/String;", 0);
    }

    static {
        INSTANCE = new AvatarCategoryComponentKeyAdapter();
    }
}
