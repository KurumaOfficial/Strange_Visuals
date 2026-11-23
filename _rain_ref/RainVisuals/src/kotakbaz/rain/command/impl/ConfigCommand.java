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
import kotakbaz.rain.config.ConfigManager;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.network.ClientCommandSource;
import net.minecraft.util.Util;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public final class ConfigCommand extends ClientCommand {
    @NotNull public static final ConfigCommand INSTANCE;

    private static final CompletableFuture execute$lambda$5(
            CommandContext var0, SuggestionsBuilder var1) {
        Iterable var2 = (Iterable) ConfigManager.INSTANCE.getConfigNames();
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

    private ConfigCommand() {
        super("config");
    }

    private static final int execute$lambda$6(CommandContext var0) {
        String var1 = StringArgumentType.getString(var0, "name");
        ConfigManager var10000 = ConfigManager.INSTANCE;
        Intrinsics.checkNotNull(var1);
        if (!var10000.isValidName(var1)) {
            CommandManager.INSTANCE.sendClientMessage("Неверное название конфига");
        } else if (!ConfigManager.INSTANCE.remove(var1)) {
            CommandManager.INSTANCE.sendClientMessage(var1 + "");
        }

        return INSTANCE.getSingleSuccess();
    }

    private static final int execute$lambda$2(CommandContext var0) {
        String var1 = StringArgumentType.getString(var0, "name");
        ConfigManager var10000 = ConfigManager.INSTANCE;
        Intrinsics.checkNotNull(var1);
        if (!var10000.isValidName(var1)) {
            CommandManager.INSTANCE.sendClientMessage("Неверное название конфига");
        } else if (!ConfigManager.INSTANCE.save(var1)) {
            CommandManager.INSTANCE.sendClientMessage(var1 + "");
        }

        return INSTANCE.getSingleSuccess();
    }

    private static final int execute$lambda$7(CommandContext var0) {
        Util.getOperatingSystem().open(ConfigManager.INSTANCE.getConfigPath().toFile());
        return INSTANCE.getSingleSuccess();
    }

    private static final int execute$lambda$0(CommandContext var0) {
        CommandManager.INSTANCE.sendClientMessage(
                "Использование: .config <list|save|load|remove|folder> [название]");
        return INSTANCE.getSingleSuccess();
    }

    private static final int execute$lambda$1(CommandContext var0) {
        List var1 = ConfigManager.INSTANCE.getConfigNames();
        CommandManager.INSTANCE.sendClientMessage(
                var1.isEmpty()
                        ? "Список конфигов пустой"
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

    private static final int execute$lambda$4(CommandContext var0) {
        String var1 = StringArgumentType.getString(var0, "name");
        ConfigManager var10000 = ConfigManager.INSTANCE;
        Intrinsics.checkNotNull(var1);
        if (!var10000.isValidName(var1)) {
            CommandManager.INSTANCE.sendClientMessage("Неверное название конфига");
        } else if (!ConfigManager.INSTANCE.load(var1)) {
            CommandManager.INSTANCE.sendClientMessage(var1 + "");
        }

        return INSTANCE.getSingleSuccess();
    }

    private static final CompletableFuture execute$lambda$3(
            CommandContext var0, SuggestionsBuilder var1) {
        Iterable var2 = (Iterable) ConfigManager.INSTANCE.getConfigNames();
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

    public void execute(@NotNull LiteralArgumentBuilder<ClientCommandSource> var1) {
        var1.executes(ConfigCommand::execute$lambda$0);
        var1.then(
                LiteralArgumentBuilder.<ClientCommandSource>literal("list")
                        .executes(ConfigCommand::execute$lambda$1));
        var1.then(
                LiteralArgumentBuilder.<ClientCommandSource>literal("folder")
                        .executes(ConfigCommand::execute$lambda$7));
        var1.then(
                LiteralArgumentBuilder.<ClientCommandSource>literal("save")
                        .then(
                                com.mojang.brigadier.builder.RequiredArgumentBuilder
                                        .<ClientCommandSource, String>argument(
                                                "name", StringArgumentType.word())
                                        .suggests(ConfigCommand::execute$lambda$3)
                                        .executes(ConfigCommand::execute$lambda$2)));
        var1.then(
                LiteralArgumentBuilder.<ClientCommandSource>literal("load")
                        .then(
                                com.mojang.brigadier.builder.RequiredArgumentBuilder
                                        .<ClientCommandSource, String>argument(
                                                "name", StringArgumentType.word())
                                        .suggests(ConfigCommand::execute$lambda$5)
                                        .executes(ConfigCommand::execute$lambda$4)));
        var1.then(
                LiteralArgumentBuilder.<ClientCommandSource>literal("remove")
                        .then(
                                com.mojang.brigadier.builder.RequiredArgumentBuilder
                                        .<ClientCommandSource, String>argument(
                                                "name", StringArgumentType.word())
                                        .suggests(ConfigCommand::execute$lambda$5)
                                        .executes(ConfigCommand::execute$lambda$6)));
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ String lamda$execute$1_519d1224() {
        return "builder";
    }

    public static /* synthetic */ Command lamda$execute$2_5c5dd9ac() {
        return ConfigCommand::execute$lambda$0;
    }

    public static /* synthetic */ String lamda$execute$3_9091a0f() {
        return "list";
    }

    public static /* synthetic */ Command lamda$execute$4_1604ad0f() {
        return ConfigCommand::execute$lambda$1;
    }

    public static /* synthetic */ String lamda$execute$5_2f3181d9() {
        return "save";
    }

    public static /* synthetic */ String lamda$execute$6_1d93bd2a() {
        return "name";
    }

    public static /* synthetic */ String lamda$execute$7_5c8b15f5() {
        return "word(...)";
    }

    public static /* synthetic */ Command lamda$execute$8_6f54a7be() {
        return ConfigCommand::execute$lambda$2;
    }

    public static /* synthetic */ String lamda$execute$9_4c48ccc4() {
        return "load";
    }

    public static /* synthetic */ String lamda$execute$10_4c32428a() {
        return "name";
    }

    public static /* synthetic */ String lamda$execute$11_4812c244() {
        return "word(...)";
    }

    public static /* synthetic */ SuggestionProvider lamda$execute$12_231e5af() {
        return ConfigCommand::execute$lambda$3;
    }

    public static /* synthetic */ Command lamda$execute$13_89537c1() {
        return ConfigCommand::execute$lambda$4;
    }

    public static /* synthetic */ String lamda$execute$14_56ed024b() {
        return "remove";
    }

    public static /* synthetic */ String lamda$execute$15_8b3ea30() {
        return "name";
    }

    public static /* synthetic */ String lamda$execute$16_5a26a14() {
        return "word(...)";
    }

    public static /* synthetic */ SuggestionProvider lamda$execute$17_24287e5e() {
        return ConfigCommand::execute$lambda$5;
    }

    public static /* synthetic */ Command lamda$execute$18_1ae9cfca() {
        return ConfigCommand::execute$lambda$6;
    }

    public static /* synthetic */ String lamda$execute$19_d9c54cd() {
        return "folder";
    }

    public static /* synthetic */ Command lamda$execute$20_1b786da0() {
        return ConfigCommand::execute$lambda$7;
    }

    static {
        INSTANCE = new ConfigCommand();
    }
}
