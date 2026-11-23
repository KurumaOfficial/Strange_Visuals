package kotakbaz.rain.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;

import kotakbaz.rain.client.Initializable;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.network.ClientCommandSource;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public final class CommandManager implements Initializable {
    @NotNull private static final List<Pair<Character, Integer>> prefixSegments;
    @NotNull private static final List<ClientCommand> commandList;
    @NotNull private static final CommandDispatcher<ClientCommandSource> dispatcher;
    @NotNull public static final CommandManager INSTANCE;

    @NotNull
    public final String getPrefix() {
        return ".";
    }

    private final MutableText buildPrefix() {
        MutableText mutableText = Text.empty();
        Intrinsics.checkNotNullExpressionValue(mutableText, "empty(...)");
        MutableText mutableText2 = mutableText;
        Iterable iterable = prefixSegments;
        boolean bl = false;
        for (Object t : iterable) {
            Pair pair = (Pair) t;
            boolean bl2 = false;
            char c = ((Character) pair.component1()).charValue();
            int n = ((Number) pair.component2()).intValue();
            mutableText2.append(
                    Text.literal(String.valueOf(c))
                            .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(n)).withBold(true)));
        }
        return mutableText2;
    }

    @Nullable
    public final ClientCommandSource source() {
        ClientPlayNetworkHandler clientPlayNetworkHandler =
                MinecraftAccess.getMc().getNetworkHandler();
        return clientPlayNetworkHandler != null
                ? clientPlayNetworkHandler.getCommandSource()
                : null;
    }

    public final void sendClientMessage(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "message");
        MutableText mutableText = Text.literal(string);
        Intrinsics.checkNotNullExpressionValue(mutableText, "literal(...)");
        this.sendClientMessage(mutableText);
    }

    public final void registerCommands(ClientCommand... clientCommandArray) {
        Intrinsics.checkNotNullParameter(clientCommandArray, "commands");
        ClientCommand[] clientCommandArray2 = clientCommandArray;
        boolean bl = false;
        int n = clientCommandArray2.length;
        for (int i = 0; i < n; ++i) {
            ClientCommand clientCommand;
            ClientCommand clientCommand2 = clientCommand = clientCommandArray2[i];
            boolean bl2 = false;
            clientCommand2.register(dispatcher);
            commandList.add(clientCommand2);
        }
    }

    @NotNull
    public final List<ClientCommand> getCommands() {
        return CollectionsKt.toList((Iterable) commandList);
    }

    @Nullable
    public final ParseResults<ClientCommandSource> parse(@NotNull StringReader stringReader) {
        Intrinsics.checkNotNullParameter(stringReader, "reader");
        ClientCommandSource clientCommandSource = this.source();
        if (clientCommandSource == null) {
            return null;
        }
        ClientCommandSource clientCommandSource2 = clientCommandSource;
        return dispatcher.parse(stringReader, clientCommandSource2);
    }

    public final void sendClientMessage(@NotNull Text text) {
        Intrinsics.checkNotNullParameter(text, "message");
        InGameHud inGameHud = MinecraftAccess.getMc().inGameHud;
        if (inGameHud == null) {
            return;
        }
        InGameHud inGameHud2 = inGameHud;
        inGameHud2
                .getChatHud()
                .addMessage(this.buildPrefix().append(Text.literal(" ")).append(text));
    }

    @Override
    public void load() {}

    private CommandManager() {
        super();
    }

    @NotNull
    public final CommandDispatcher<ClientCommandSource> getDispatcher() {
        return dispatcher;
    }

    static {
        INSTANCE = new CommandManager();
        Pair[] pairArray = new Pair[7];
        pairArray[0] = TuplesKt.to(Character.valueOf('['), 0x737373);
        pairArray[1] = TuplesKt.to(Character.valueOf('R'), 0x737373);
        pairArray[2] = TuplesKt.to(Character.valueOf('a'), 0x737373);
        pairArray[3] = TuplesKt.to(Character.valueOf('i'), 0x929292);
        pairArray[4] = TuplesKt.to(Character.valueOf('n'), 0xB1B1B1);
        pairArray[5] = TuplesKt.to(Character.valueOf(']'), 0xD0D0D0);
        pairArray[6] = TuplesKt.to(Character.valueOf(':'), 0xEFEFEF);
        prefixSegments = CollectionsKt.listOf(pairArray);
        dispatcher = new CommandDispatcher();
        commandList = new ArrayList();
    }

    public final void createCommands(@NotNull String string, @NotNull CallbackInfo callbackInfo) {
        boolean bl;
        String string2;
        block9:
        {
            int n;
            int n2;
            int n3;
            CharSequence charSequence;
            block8:
            {
                Intrinsics.checkNotNullParameter(string, "message");
                Intrinsics.checkNotNullParameter(callbackInfo, "ci");
                if (!KotlinDefaults.startsWith$default(string, this.getPrefix(), false, 2, null)) {
                    return;
                }
                String string3 = string.substring(this.getPrefix().length());
                Intrinsics.checkNotNullExpressionValue(string3, "substring(...)");
                string2 = string3;
                charSequence = string2;
                n3 = 0;
                int n4 = charSequence.length();
                for (n2 = 0; n2 < n4; ++n2) {
                    char c = charSequence.charAt(n2);
                    boolean bl2 = false;
                    if (!CharsKt.isWhitespace(c)) continue;
                    n = n2;
                    break block8;
                }
                n = -1;
            }
            n3 = n;
            n2 = 0;
            int n5 = n3 == -1 ? string2.length() : n3;
            String string4 = string2.substring(0, n5);
            Intrinsics.checkNotNullExpressionValue(string4, "substring(...)");
            charSequence = string4;
            Iterable iterable = commandList;
            n2 = 0;
            if (iterable instanceof Collection && ((Collection) iterable).isEmpty()) {
                bl = true;
            } else {
                for (Object t : iterable) {
                    ClientCommand clientCommand = (ClientCommand) t;
                    boolean bl3 = false;
                    if (!StringsKt.equals(clientCommand.getName(), (String) charSequence, true))
                        continue;
                    bl = false;
                    break block9;
                }
                bl = true;
            }
        }
        if (bl) {
            return;
        }
        try {
            dispatcher.execute(string2, this.source());
        } catch (CommandSyntaxException commandSyntaxException) {
            // empty catch block
        }
        callbackInfo.cancel();
    }

    public final CompletableFuture<Suggestions> suggest(
            @NotNull ParseResults<?> parseResults, int n) {
        Intrinsics.checkNotNullParameter(parseResults, "parseResults");
        return dispatcher.getCompletionSuggestions((ParseResults) parseResults, n);
    }
}
