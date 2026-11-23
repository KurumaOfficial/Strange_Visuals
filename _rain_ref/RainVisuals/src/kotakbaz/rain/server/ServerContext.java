package kotakbaz.rain.server;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import net.minecraft.client.network.ServerInfo;

import org.jetbrains.annotations.NotNull;

import java.util.Locale;

public final class ServerContext {
    @NotNull public static final ServerContext INSTANCE;

    public final boolean isFunTimeContext() {
        return this.isSingleplayer() || this.isFunTime();
    }

    public final boolean isHolyWorldContext() {
        return this.isSingleplayer() || this.isHolyWorld();
    }

    public final boolean isHolyWorld() {
        return this.isCurrentServerMatching("holyworld");
    }

    public final boolean hasActiveWorld() {
        return MinecraftAccess.getMc().player != null && MinecraftAccess.getMc().world != null;
    }

    public final boolean isSingleplayer() {
        return this.hasActiveWorld() && MinecraftAccess.getMc().isInSingleplayer();
    }

    public final boolean isCurrentServerMatching(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "token");
        if (!this.hasActiveWorld() || MinecraftAccess.getMc().isInSingleplayer()) {
            return false;
        }

        if (((CharSequence) var1).length() == 0) {
            return true;
        }

        ServerInfo var3 = MinecraftAccess.getMc().getCurrentServerEntry();
        if (var3 != null) {
            String var4 = var3.address;
            if (var4 != null) {
                String var5 = StringsKt.trim((CharSequence) var4).toString();
                if (var5 != null) {
                    String var7 = var5;
                    String var8 = var7;
                    boolean var9 = false;
                    String var6 = ((CharSequence) var8).length() > 0 ? var7 : null;
                    if (var6 != null) {
                        var8 = var6;
                        Locale var10000 = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
                        String var13 = var8.toLowerCase(var10000);
                        Intrinsics.checkNotNullExpressionValue(var13, "toLowerCase(...)");
                        var7 = var13;
                        if (var7 != null) {
                            String var2 = var7;
                            CharSequence var14 = (CharSequence) var2;
                            String var10 = var1;
                            Locale var10001 = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
                            String var15 = var10.toLowerCase(var10001);
                            Intrinsics.checkNotNullExpressionValue(var15, "toLowerCase(...)");
                            return KotlinDefaults.contains$default(
                                    var14, (CharSequence) var15, false, 2, null);
                        }
                    }
                }
            }
        }

        return false;
    }

    private ServerContext() {}

    public final boolean isFunTime() {
        return this.isCurrentServerMatching("funtime");
    }

    static {
        INSTANCE = new ServerContext();
    }
}
