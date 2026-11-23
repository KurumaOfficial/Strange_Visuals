package kotakbaz.rain.server;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.client.option.ServerList;

import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class DefaultServerInstaller {
    @NotNull private static final String MARKER_FILE_NAME = ".default-servers-v2";
    private static final Logger logger;
    @NotNull private static final List<ServerBookmark> defaults;
    @NotNull public static final DefaultServerInstaller INSTANCE;

    private DefaultServerInstaller() {}

    public final void initialize() {
        Path var1 = MinecraftAccess.getMc().runDirectory.toPath().resolve("Rain");
        Path var2 = var1.resolve(".default-servers-v2");
        if (!Files.exists(var2, new LinkOption[0])) {
            DefaultServerInstaller var3 = this;

            Object var4;
            try {
                var4 = var3;
                boolean var5 = false;
                ServerList var6 = new ServerList(MinecraftAccess.getMc());
                var6.loadFile();
                boolean var7 = false;
                Iterable var8 = (Iterable) defaults;
                boolean var9 = false;

                for (Object var11 : var8) {
                    ServerBookmark var12 = (ServerBookmark) var11;
                    boolean var13 = false;
                    Iterable var14 = (Iterable) RangesKt.until(0, var6.size());
                    boolean var15 = false;
                    boolean var10000;
                    if (var14 instanceof Collection && ((Collection) var14).isEmpty()) {
                        var10000 = false;
                    } else {
                        Iterator var16 = var14.iterator();

                        while (true) {
                            if (!var16.hasNext()) {
                                var10000 = false;
                                break;
                            }

                            int var17 = ((IntIterator) var16).nextInt();
                            int var18 = var17;
                            boolean var19 = false;
                            if (StringsKt.equals(
                                    var6.get(var18).address, var12.getAddress(), true)) {
                                var10000 = true;
                                break;
                            }
                        }
                    }

                    boolean var20 = var10000;
                    if (!var20) {
                        ServerInfo var28 = var6.tryUnhide(var12.getAddress());
                        if (var28 != null) {
                            var28.name = var12.getName();
                        } else {
                            var6.add(
                                    new ServerInfo(
                                            var12.getName(), var12.getAddress(), ServerType.OTHER),
                                    false);
                        }

                        var7 = true;
                    }
                }

                if (var7) {
                    var6.saveFile();
                }

                Files.createDirectories(var1);
                CharSequence var10001 = (CharSequence) "1";
                OpenOption[] var27 =
                        new OpenOption[] {
                            StandardOpenOption.CREATE,
                            StandardOpenOption.TRUNCATE_EXISTING,
                            StandardOpenOption.WRITE
                        };
                Files.writeString(var2, var10001, var27);
                logger.info("Default multiplayer servers initialized");
                var4 = InlineResult.constructor_impl /* $VF was: constructor-impl */(Unit.INSTANCE);
            } catch (Throwable var21) {
                var4 =
                        InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                ResultKt.createFailure(var21));
            }

            Object var22 = var4;
            Throwable var29 =
                    InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var22);
            if (var29 != null) {
                var4 = var29;
                Throwable var25 = (Throwable) var4;
                boolean var26 = false;
                logger.warn("Failed to initialize default multiplayer servers", var25);
            }
        }
    }

    static {
        ServerBookmark[] var0 =
                new ServerBookmark[] {
                    new ServerBookmark("ФанТайм", "funtime.su"),
                    new ServerBookmark("ХолиВорлд", "hub.holyworld.me"),
                    new ServerBookmark("ВеллМайн", "rain.wellmine.fun")
                };
        INSTANCE = new DefaultServerInstaller();
        logger = LoggerFactory.getLogger("Rain Default Servers");
        defaults = CollectionsKt.listOf(var0);
    }
}
