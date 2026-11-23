package kotakbaz.rain.command.impl;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;

import kotakbaz.rain.command.ClientCommand;
import kotakbaz.rain.command.CommandManager;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.friend.FriendManager;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.network.ClientCommandSource;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public final class FriendCommand extends ClientCommand {
    @NotNull public static final FriendCommand INSTANCE;

    private FriendCommand() {
        super("friend");
    }

    private static final int execute$lambda$2(CommandContext var0) {
        CommandManager.INSTANCE.sendClientMessage(
                FriendManager.INSTANCE.clear()
                        ? "Friend list cleared."
                        : "Failed to save friend list.");
        return INSTANCE.getSingleSuccess();
    }

    private static final int execute$lambda$1(CommandContext var0) {
        List var1 = FriendManager.INSTANCE.getFriends();
        CommandManager.INSTANCE.sendClientMessage(
                var1.isEmpty()
                        ? "Список друзей пуст"
                        : KotlinDefaults.joinToString$default(
                                        (Iterable) var1,
                                        (CharSequence) ", ",
                                        null,
                                        null,
                                        0,
                                        null,
                                        null,
                                        62,
                                        null)
                                + "");
        return INSTANCE.getSingleSuccess();
    }

    public void execute(@NotNull LiteralArgumentBuilder<ClientCommandSource> var1) {
        var1.executes(FriendCommand::execute$lambda$0);
        var1.then(
                LiteralArgumentBuilder.<ClientCommandSource>literal("list")
                        .executes(FriendCommand::execute$lambda$1));
        var1.then(
                LiteralArgumentBuilder.<ClientCommandSource>literal("clear")
                        .executes(FriendCommand::execute$lambda$2));
        var1.then(
                LiteralArgumentBuilder.<ClientCommandSource>literal("add")
                        .then(
                                com.mojang.brigadier.builder.RequiredArgumentBuilder
                                        .<ClientCommandSource, String>argument(
                                                "name", StringArgumentType.word())
                                        .executes(FriendCommand::execute$lambda$3)));
        var1.then(
                LiteralArgumentBuilder.<ClientCommandSource>literal("remove")
                        .then(
                                com.mojang.brigadier.builder.RequiredArgumentBuilder
                                        .<ClientCommandSource, String>argument(
                                                "name", StringArgumentType.word())
                                        .suggests(FriendCommand::execute$lambda$4)
                                        .executes(FriendCommand::execute$lambda$5)));
    }

    private static final CompletableFuture execute$lambda$4(
            CommandContext var0, SuggestionsBuilder var1) {
        Iterable var2 = (Iterable) FriendManager.INSTANCE.getFriends();
        Intrinsics.checkNotNull(var1);
        SuggestionsBuilder var3 = var1;
        boolean var4 = false;

        for (Object var6 : var2) {
            String var7 = (String) var6;
            boolean var8 = false;
            var3.suggest(var7);
        }

        return var1.buildFuture();
    }

    private static final int execute$lambda$3(CommandContext var0) {
        String var1 = StringArgumentType.getString(var0, "name");
        FriendManager var10000 = FriendManager.INSTANCE;
        Intrinsics.checkNotNull(var1);
        switch (var10000.add(var1)) {
            case ADDED:
                CommandManager.INSTANCE.sendClientMessage(var1 + "");
                break;
            case ALREADY_ADDED:
                CommandManager.INSTANCE.sendClientMessage(var1 + "");
                break;
            case INVALID_NAME:
                CommandManager.INSTANCE.sendClientMessage("Invalid friend nickname");
                break;
            case SAVE_FAILED:
                CommandManager.INSTANCE.sendClientMessage("Failed to save friend list");
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }

        return INSTANCE.getSingleSuccess();
    }

    private static final int execute$lambda$5(CommandContext var0) {
        String var1 = StringArgumentType.getString(var0, "name");
        FriendManager var10000 = FriendManager.INSTANCE;
        Intrinsics.checkNotNull(var1);
        switch (var10000.remove(var1)) {
            case REMOVED:
                CommandManager.INSTANCE.sendClientMessage(var1 + "");
                break;
            case NOT_FOUND:
                CommandManager.INSTANCE.sendClientMessage(var1 + "");
                break;
            case INVALID_NAME:
                CommandManager.INSTANCE.sendClientMessage("Invalid friend name");
                break;
            case SAVE_FAILED:
                CommandManager.INSTANCE.sendClientMessage("Failed to save friend list");
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }

        return INSTANCE.getSingleSuccess();
    }

    private static final int execute$lambda$0(CommandContext var0) {
        CommandManager.INSTANCE.sendClientMessage(
                "Использование: .friend <add|remove|list|clear> [никнейм]");
        return INSTANCE.getSingleSuccess();
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ String lamda$execute$1_13e6b26c() {
        return "builder";
    }

    public static /* synthetic */ Command lamda$execute$2_33e7ece5() {
        return FriendCommand::execute$lambda$0;
    }

    public static /* synthetic */ String lamda$execute$3_69765d94() {
        return "list";
    }

    public static /* synthetic */ Command lamda$execute$4_62f25e32() {
        return FriendCommand::execute$lambda$1;
    }

    public static /* synthetic */ String lamda$execute$5_44a1e5d2() {
        return "clear";
    }

    public static /* synthetic */ Command lamda$execute$6_48adb967() {
        return FriendCommand::execute$lambda$2;
    }

    public static /* synthetic */ String lamda$execute$7_136cd71b() {
        return "add";
    }

    public static /* synthetic */ String lamda$execute$8_631f188a() {
        return "name";
    }

    public static /* synthetic */ String lamda$execute$9_285bee4e() {
        return "word(...)";
    }

    public static /* synthetic */ Command lamda$execute$10_d181ca3() {
        return FriendCommand::execute$lambda$3;
    }

    public static /* synthetic */ String lamda$execute$11_78b9d614() {
        return "remove";
    }

    public static /* synthetic */ String lamda$execute$12_63f95ac1() {
        return "name";
    }

    public static /* synthetic */ String lamda$execute$13_14a7e16e() {
        return "word(...)";
    }

    public static /* synthetic */ SuggestionProvider lamda$execute$14_59171a5d() {
        return FriendCommand::execute$lambda$4;
    }

    public static /* synthetic */ Command lamda$execute$15_6f286e1d() {
        return FriendCommand::execute$lambda$5;
    }

    static {
        INSTANCE = new FriendCommand();
    }
}
