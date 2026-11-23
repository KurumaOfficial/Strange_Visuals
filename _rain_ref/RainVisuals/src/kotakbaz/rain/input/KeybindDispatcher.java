package kotakbaz.rain.input;

import kotakbaz.rain.client.ClickGuiSettings;
import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.config.DraggableConfigStore;
import kotakbaz.rain.event.ClientListener;
import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.KeyEvent;
import kotakbaz.rain.module.ModuleManager;
import kotakbaz.rain.module.modules.hud.MediaPlayerInfoModule;
import kotakbaz.rain.module.modules.hud.NotifyModule;
import kotakbaz.rain.ui.api.CustomScreen;
import kotakbaz.rain.ui.emote.EmoteWheel;
import kotakbaz.rain.ui.hud.DraggableElement;
import kotakbaz.rain.ui.menu.ClickGuiScreen;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.gui.screen.ChatScreen;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class KeybindDispatcher extends ClientListener {
    @NotNull private static final List<Bindable> binds;
    @NotNull public static final KeybindDispatcher INSTANCE;

    @Subscribe
    public final void onKey(@NotNull KeyEvent var1) {
        java.lang.Object var45;

        Intrinsics.checkNotNullParameter(var1, "event");
        Integer var10000 = (Integer) var1.get(KeyEvent.Companion.getBUTTON());
        if (var10000 != null) {
            int var2 = var10000;
            Boolean var3 = (Boolean) var1.get(KeyEvent.Companion.getRELEASE());
            Boolean var4 = (Boolean) var1.get(KeyEvent.Companion.getMOUSE());
            boolean var5 = Intrinsics.areEqual(var3, true);
            boolean var6 = Intrinsics.areEqual(var4, true);
            if (!EmoteWheel.INSTANCE.handleKeyPress(var2, var6, var5)) {
                int var7 = this.mouseX();
                int var8 = this.mouseY();
                boolean var9 =
                        RainClient.INSTANCE.getCustomScreen() == null
                                && MinecraftAccess.getMc().currentScreen instanceof ChatScreen;
                if (var6 && var9) {
                    if (!var5
                            && NotifyModule.INSTANCE.onRemoteNotificationClick(var7, var8, var2)) {
                        return;
                    }

                    if (!var5 && MediaPlayerInfoModule.INSTANCE.onChatClick(var7, var8, var2)) {
                        return;
                    }

                    int var10 = var5 ? 0 : 1;
                    Collection var44 = DraggableConfigStore.INSTANCE.getDraggables().values();
                    Intrinsics.checkNotNullExpressionValue(var44, "<get-values>(...)");
                    Iterable var12 = (Iterable) var44;
                    boolean var13 = false;
                    Iterable var14 = var12;
                    Collection var15 = (Collection) (new ArrayList());
                    boolean var16 = false;

                    for (Object var18 : var14) {
                        DraggableElement var19 = (DraggableElement) var18;
                        boolean var20 = false;
                        if (var19.getModule().isEnabled()) {
                            var15.add(var18);
                        }
                    }

                    List var11 = (List) var15;
                    if (!var5 && var2 == 0) {
                        Iterable var28 = (Iterable) CollectionsKt.asReversed(var11);
                        boolean var32 = false;
                        Iterator var35 = var28.iterator();

                        while (true) {
                            if (!var35.hasNext()) {
                                var45 = null;
                                break;
                            }

                            Object var38 = var35.next();
                            DraggableElement var41 = (DraggableElement) var38;
                            boolean var43 = false;
                            if (var41.isHovering()) {
                                var45 = var38;
                                break;
                            }
                        }

                        DraggableElement var24 = (DraggableElement) var45;
                        if (var24 != null) {
                            var24.onClick(var2, var10);
                        }
                    } else {
                        var12 = (Iterable) var11;
                        var13 = false;

                        for (Object var34 : var12) {
                            DraggableElement var37 = (DraggableElement) var34;
                            boolean var40 = false;
                            var37.onClick(var2, var10);
                        }
                    }
                }

                if (!var5) {
                    Iterable var21 = (Iterable) binds;
                    boolean var22 = false;

                    for (Object var29 : var21) {
                        Bindable var33 = (Bindable) var29;
                        boolean var36 = false;
                        boolean var39 =
                                RainClient.INSTANCE.getCustomScreen() == null
                                        && MinecraftAccess.getMc().currentScreen == null
                                        && MinecraftAccess.getMc().player != null
                                        && MinecraftAccess.getMc().world != null;
                        boolean var42 = var2 == var33.getKey() && var33.getKey() != -1;
                        if (var42 && var39) {
                            var33.onKey();
                        }
                    }
                }

                CustomScreen var46 = RainClient.INSTANCE.getCustomScreen();
                if (var46 != null) {
                    CustomScreen var26 = var46;
                    boolean var30 = false;
                    if (!var6 && !var5 && var2 == 256) {
                        var26.close();
                        return;
                    }

                    if (!var6 && !var5) {
                        var26.onKeyPress(var7, var8, var2);
                    }

                    if (var6) {
                        if (var5) {
                            var26.onMouseRelease(var7, var8, var2);
                        } else {
                            var26.onMouseClick(var7, var8, var2);
                        }
                    }
                }

                if (!var6
                        && !var5
                        && RainClient.INSTANCE.getCustomScreen() == null
                        && MinecraftAccess.getMc().currentScreen == null
                        && var2 == ClickGuiSettings.INSTANCE.getOpenKey()) {
                    RainClient.INSTANCE.setCustomScreen(ClickGuiScreen.INSTANCE);
                }
            }
        }
    }

    public final int mouseY() {
        return (int)
                (MinecraftAccess.getMc().mouse.getY()
                        / MinecraftAccess.getMc().getWindow().getScaleFactor());
    }

    private KeybindDispatcher() {}

    public final int mouseX() {
        return (int)
                (MinecraftAccess.getMc().mouse.getX()
                        / MinecraftAccess.getMc().getWindow().getScaleFactor());
    }

    public void init() {
        EventBus.INSTANCE.register(this);
        binds.clear();
        binds.addAll((Collection) ModuleManager.INSTANCE.getModules());
    }

    static {
        INSTANCE = new KeybindDispatcher();
        binds = (List<Bindable>) (new ArrayList());
    }
}
