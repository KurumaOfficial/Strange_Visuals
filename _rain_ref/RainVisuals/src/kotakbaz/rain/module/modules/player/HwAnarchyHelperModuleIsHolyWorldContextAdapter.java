package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.server.ServerContext;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final class HwAnarchyHelperModuleIsHolyWorldContextAdapter extends FunctionReferenceImpl
        implements Function0 {
    public HwAnarchyHelperModuleIsHolyWorldContextAdapter(Object object) {
        super(0, object, ServerContext.class, "isHolyWorldContext", "isHolyWorldContext()Z", 0);
    }

    @Override
    public final Boolean invoke() {
        return ((ServerContext) this.receiver).isHolyWorldContext();
    }
}
