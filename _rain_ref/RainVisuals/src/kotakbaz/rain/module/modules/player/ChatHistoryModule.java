package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Locale;

public final class ChatHistoryModule extends ClientModule {
    @NotNull private static final BooleanSetting antiFlood;
    @NotNull private static final BooleanSetting keepHistory;
    @NotNull public static final ChatHistoryModule INSTANCE;
    @Nullable private static String lastMessageKey;
    private static int repeatCount;

    private static final Unit _init_$lambda$0(boolean var0) {
        if (!var0) {
            INSTANCE.resetAntiFlood();
        }

        return Unit.INSTANCE;
    }

    private ChatHistoryModule() {
        super(
                "ChatHelper",
                ModuleCategories.getPLAYER(),
                "Различные настройки чата",
                "ChatHelperModule");
    }

    public final void onChatCleared() {
        this.resetAntiFlood();
    }

    @Nullable
    public final Text processIncomingMessage(@NotNull Text var1) {
        Intrinsics.checkNotNullParameter(var1, "message");
        if (this.isEnabled() && (Boolean) antiFlood.getValue()) {
            String var10001 = var1.getString();
            Intrinsics.checkNotNullExpressionValue(var10001, "getString(...)");
            String var2 = this.normalize(var10001);
            if (((CharSequence) var2).length() == 0) {
                this.resetAntiFlood();
                return null;
            } else if (!Intrinsics.areEqual(var2, lastMessageKey)) {
                lastMessageKey = var2;
                repeatCount = 1;
                return null;
            } else {
                int var3 = repeatCount++;
                return (Text)
                        var1.copy()
                                .append(
                                        (Text)
                                                Text.literal(repeatCount + "")
                                                        .formatted(Formatting.GRAY));
            }
        } else {
            this.resetAntiFlood();
            return null;
        }
    }

    private final String normalize(String var1) {
        CharSequence var2 = (CharSequence) StringsKt.trim((CharSequence) var1).toString();
        Regex var3 = new Regex("\\s+");
        String var4 = " ";
        String var5 = var3.replace(var2, var4);
        Locale var10000 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        String var6 = var5.toLowerCase(var10000);
        Intrinsics.checkNotNullExpressionValue(var6, "toLowerCase(...)");
        return var6;
    }

    public final boolean shouldKeepHistory(boolean var1) {
        return this.isEnabled() && (Boolean) keepHistory.getValue() && var1;
    }

    public void onEnable() {
        this.resetAntiFlood();
    }

    private final void resetAntiFlood() {
        lastMessageKey = null;
        repeatCount = 0;
    }

    public void onDisable() {
        this.resetAntiFlood();
    }

    static {
        INSTANCE = new ChatHistoryModule();
        keepHistory =
                ChatHistoryModule.INSTANCE.booleanSetting("История чата", false, "keepHistory");
        antiFlood = ChatHistoryModule.INSTANCE.booleanSetting("Анти-флуд", true, "antiFlood");
        antiFlood.onChange(ChatHistoryModule::_init_$lambda$0);
    }
}
