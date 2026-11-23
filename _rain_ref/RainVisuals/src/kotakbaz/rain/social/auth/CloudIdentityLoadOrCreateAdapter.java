package kotakbaz.rain.social.auth;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

import java.security.KeyPair;

public final class CloudIdentityLoadOrCreateAdapter extends FunctionReferenceImpl
        implements Function0 {
    public CloudIdentityLoadOrCreateAdapter(Object object) {
        super(
                0,
                object,
                CloudIdentity.class,
                "loadOrCreate",
                "loadOrCreate()Ljava/security/KeyPair;",
                0);
    }

    @Override
    public final KeyPair invoke() {
        return CloudIdentity.access$loadOrCreate((CloudIdentity) this.receiver);
    }
}
