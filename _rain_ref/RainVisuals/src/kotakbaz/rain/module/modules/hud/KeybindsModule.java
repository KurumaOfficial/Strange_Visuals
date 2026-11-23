package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.OverlayRenderEvent;
import kotakbaz.rain.input.KeyNames;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.HudModule;
import kotakbaz.rain.module.ModuleManager;
import kotakbaz.rain.ui.hud.DataLeading;
import kotakbaz.rain.ui.hud.DataLeadingGlyph;
import kotakbaz.rain.ui.hud.HudEntryFirst;
import kotakbaz.rain.ui.hud.HudEntrySecond;
import kotakbaz.rain.ui.hud.HudStyle;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class KeybindsModule extends HudModule {
    @NotNull public static final KeybindsModule INSTANCE;
    @NotNull private static final LinkedHashMap<HudEntryFirst, HudEntrySecond> map;
    @NotNull private static ClientModule[] visibleModules;
    @NotNull private static int[] visibleKeys;
    private static int visibleCount;

    private KeybindsModule() {
        super("KeyBinds", "Отображает активные бинды", 200.0F, 200.0F, "r", "BindsModule");
    }

    private final void ensureSnapshotCapacity(int var1) {
        if (visibleModules.length < var1) {
            visibleModules = new ClientModule[var1];
            visibleKeys = new int[var1];
            visibleCount = 0;
        }
    }

    @Subscribe
    public final void onOverlayRender(@NotNull OverlayRenderEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        this.renderContainer(var1);
    }

    @NotNull
    protected Map<HudEntryFirst, HudEntrySecond> getCurrentData() {
        List var1 = ModuleManager.INSTANCE.getModules();
        this.ensureSnapshotCapacity(var1.size());
        int var2 = 0;
        boolean var3 = false;
        int var4 = 0;

        while (var4 < var1.size()) {
            ClientModule var5 = (ClientModule) var1.get(var4++);
            if (var5.isEnabled() && var5.canBind() && var5.canToggle() && var5.getKey() != -1) {
                int var6 = var5.getKey();
                if (visibleModules[var2] != var5 || visibleKeys[var2] != var6) {
                    var3 = true;
                }

                visibleModules[var2] = var5;
                visibleKeys[var2] = var6;
                var2++;
            }
        }

        if (var2 != visibleCount) {
            var3 = true;
        }

        visibleCount = var2;
        if (!var3) {
            return (Map<HudEntryFirst, HudEntrySecond>) map;
        }

        map.clear();
        int var9 = 0;

        for (int var10 = visibleCount; var9 < var10; var9++) {
            ClientModule var10000 = visibleModules[var9];
            if (visibleModules[var9] != null) {
                ClientModule var7 = var10000;
                String var8 = KeyNames.INSTANCE.getKey(visibleKeys[var9]);
                ((Map) map)
                        .put(
                                new HudEntryFirst(
                                        var7.getName(),
                                        (DataLeading)
                                                (new DataLeadingGlyph(
                                                        var7.getCategory().getIcon()))),
                                new HudEntrySecond(var8, HudStyle.INSTANCE.getVALUE_COLOR()));
            }
        }

        return (Map<HudEntryFirst, HudEntrySecond>) map;
    }

    static {
        INSTANCE = new KeybindsModule();
        map = new LinkedHashMap();
        visibleModules = new ClientModule[0];
        visibleKeys = new int[0];
    }
}
