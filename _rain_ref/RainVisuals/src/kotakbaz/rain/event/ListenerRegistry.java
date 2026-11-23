package kotakbaz.rain.event;

import kotakbaz.rain.client.Initializable;
import kotakbaz.rain.input.KeybindDispatcher;
import kotakbaz.rain.render.ClientRenderDispatcher;
import kotakbaz.rain.ui.emote.EmoteWheel;

import kotlin.collections.CollectionsKt;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class ListenerRegistry implements Initializable {
    @NotNull public static final ListenerRegistry INSTANCE;
    @NotNull private static final List<ClientListener> listeners;

    private ListenerRegistry() {}

    public void load() {
        ClientListener[] var1 =
                new ClientListener[] {
                    ClientRenderDispatcher.INSTANCE,
                    KeybindDispatcher.INSTANCE,
                    ModuleUpdateListener.INSTANCE,
                    EmoteWheel.INSTANCE
                };
        this.add(var1);
        Iterable var7 = (Iterable) listeners;
        boolean var2 = false;

        for (Object var4 : var7) {
            ClientListener var5 = (ClientListener) var4;
            boolean var6 = false;
            var5.init();
        }
    }

    private final void add(ClientListener... var1) {
        CollectionsKt.addAll((Collection) listeners, var1);
    }

    @NotNull
    public final List<ClientListener> getListeners() {
        return listeners;
    }

    static {
        INSTANCE = new ListenerRegistry();
        listeners = (List<ClientListener>) (new ArrayList());
    }
}
