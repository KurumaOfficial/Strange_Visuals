package kotakbaz.rain.social.cloud;

import kotlin.jvm.internal.PropertyReference1Impl;

public final class CloudConfigServiceOwnedAdapter extends PropertyReference1Impl {
    public static final CloudConfigServiceOwnedAdapter INSTANCE;

    @Override
    public Object get(Object object) {
        return ((CloudConfigLibrary) object).getOwned();
    }

    public CloudConfigServiceOwnedAdapter() {
        super(CloudConfigLibrary.class, "owned", "getOwned()Ljava/util/List;", 0);
    }

    static {
        INSTANCE = new CloudConfigServiceOwnedAdapter();
    }
}
