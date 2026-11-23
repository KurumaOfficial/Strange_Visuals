package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.command.CommandManager;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.ChatMessageEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.server.AnarchyNavigator;
import kotakbaz.rain.server.ServerContext;

import kotlin.text.Regex;
import kotlin.text.RegexOption;

import org.jetbrains.annotations.NotNull;

public final class HwAnarchyHelperModule extends ClientModule {
    @NotNull private static final Regex commandPattern;
    @NotNull public static final HwAnarchyHelperModule INSTANCE;

    static {
        INSTANCE = new HwAnarchyHelperModule();
        commandPattern = new Regex("^/an(\\d{1,4})$", RegexOption.IGNORE_CASE);
        INSTANCE.addVisibleInGuiCondition(
                new HwAnarchyHelperModuleIsHolyWorldContextAdapter(ServerContext.INSTANCE));
        INSTANCE.addAvailabilityCondition(
                new HwAnarchyHelperModuleIsHolyWorldContextAdapter(ServerContext.INSTANCE));
    }

    @Override
    public void onDisable() {
        AnarchyNavigator.INSTANCE.cancel();
    }

    @Subscribe
    public final void onChatMessage(@NotNull ChatMessageEvent var1) {
        if (!var1.getSend()) return;
        var match = commandPattern.matchEntire(var1.getText().trim());
        if (match == null) return;
        try {
            int number = Integer.parseInt(match.getGroupValues().get(1));
            var1.setCancel(true);
            AnarchyNavigator.INSTANCE.request(number);
        } catch (NumberFormatException ignored) {
            CommandManager.INSTANCE.sendClientMessage("Некорректный номер анархии");
        }
    }

    private HwAnarchyHelperModule() {
        super(
                "HwAnarchyHelper",
                ModuleCategories.getPLAYER(),
                "Переходит на Лайт анархию HolyWorld командой /an<номер>",
                "HwAnarchyHelperModule");
    }

    public static /* synthetic */ String lamda$onChatMessage$1_34c9b1dd() {
        return "event";
    }
}
