package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.social.translation.ChatTranslationService;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

public final class ChatTranslationModule extends ClientModule {
    @NotNull public static final ChatTranslationModule INSTANCE;
    @NotNull private static final BooleanSetting outgoingTranslation;
    @NotNull private static final BooleanSetting incomingTranslation;

    private final boolean containsNonCyrillicLetters(String string) {
        boolean bl;
        block1:
        {
            CharSequence charSequence = string;
            boolean bl2 = false;
            for (int i = 0; i < charSequence.length(); ++i) {
                char c;
                char c2 = c = charSequence.charAt(i);
                boolean bl3 = false;
                if (!(Character.isLetter(c2)
                        && Character.UnicodeScript.of(c2) != Character.UnicodeScript.CYRILLIC))
                    continue;
                bl = true;
                break block1;
            }
            bl = false;
        }
        return bl;
    }

    private ChatTranslationModule() {
        super(
                "ChatTranslator",
                ModuleCategories.getPLAYER(),
                "Переводчик отправленных и входящих сообщений",
                "ChatTranslatorModule");
    }

    private static final void interceptOutgoingMessage$lambda$0(Consumer consumer, String string) {
        MinecraftAccess.getMc()
                .execute(
                        () ->
                                ChatTranslationModule.interceptOutgoingMessage$lambda$0$0(
                                        consumer, string));
    }

    @Nullable
    public final String getHoveredTranslation(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "message");
        if (!(this.isEnabled()
                && ((Boolean) incomingTranslation.getValue()).booleanValue()
                && this.containsNonCyrillicLetters(string))) {
            return "";
        }
        return ChatTranslationService.getCachedOrRequest(string, "auto", "ru");
    }

    public final boolean interceptOutgoingMessage(
            @NotNull String string, @NotNull Consumer<String> consumer) {
        Intrinsics.checkNotNullParameter(string, "message");
        Intrinsics.checkNotNullParameter(consumer, "callback");
        if (!this.isEnabled()
                || !((Boolean) outgoingTranslation.getValue()).booleanValue()
                || KotlinDefaults.startsWith$default(string, "/", false, 2, null)
                || !this.containsCyrillicLetters(string)) {
            return false;
        }
        ChatTranslationService.translateAsync(
                string,
                "ru",
                "en",
                arg_0 -> ChatTranslationModule.interceptOutgoingMessage$lambda$0(consumer, arg_0));
        return true;
    }

    private static final void interceptOutgoingMessage$lambda$0$0(
            Consumer consumer, String string) {
        consumer.accept(string);
    }

    private final boolean containsCyrillicLetters(String string) {
        boolean bl;
        block1:
        {
            CharSequence charSequence = string;
            boolean bl2 = false;
            for (int i = 0; i < charSequence.length(); ++i) {
                char c;
                char c2 = c = charSequence.charAt(i);
                boolean bl3 = false;
                if (!(Character.isLetter(c2)
                        && Character.UnicodeScript.of(c2) == Character.UnicodeScript.CYRILLIC))
                    continue;
                bl = true;
                break block1;
            }
            bl = false;
        }
        return bl;
    }

    static {
        INSTANCE = new ChatTranslationModule();
        incomingTranslation =
                INSTANCE.booleanSetting("Перевод входящих", true, "incomingTranslation");
        outgoingTranslation =
                INSTANCE.booleanSetting("Перевод отправки", true, "outgoingTranslation");
    }
}
