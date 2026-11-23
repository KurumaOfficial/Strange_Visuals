package kotakbaz.rain.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.network.ClientCommandSource;

import org.jetbrains.annotations.NotNull;

public class ClientCommand {
    @NotNull private final String name;
    private final int singleSuccess;
    @NotNull public static final ClientCommandCompanion Companion;

    protected final int getSingleSuccess() {
        return this.singleSuccess;
    }

    public void execute(
            @NotNull LiteralArgumentBuilder<ClientCommandSource> literalArgumentBuilder) {
        Intrinsics.checkNotNullParameter(literalArgumentBuilder, "builder");
    }

    public final void register(@NotNull CommandDispatcher<ClientCommandSource> commandDispatcher) {
        Intrinsics.checkNotNullParameter(commandDispatcher, "dispatcher");
        LiteralArgumentBuilder<ClientCommandSource> literalArgumentBuilder =
                LiteralArgumentBuilder.literal(this.name);
        Intrinsics.checkNotNull(literalArgumentBuilder);
        this.execute(literalArgumentBuilder);
        commandDispatcher.register(literalArgumentBuilder);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public ClientCommand(@NotNull String string) {
        this(prepareConstructor1(string), string);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull String string) {

        Intrinsics.checkNotNullParameter(string, "name");

        return null;
    }

    private ClientCommand(ConstructorPrelude1 constructorPrelude, @NotNull String string) {
        super();
        this.name = string;
        this.singleSuccess = 1;
    }

    static {
        Companion = new ClientCommandCompanion(null);
    }
}
