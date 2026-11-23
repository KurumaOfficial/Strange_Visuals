package kotakbaz.rain.command;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.network.ClientCommandSource;

import org.jetbrains.annotations.NotNull;

public final class ClientCommandCompanion {
    @NotNull
    public final LiteralArgumentBuilder<ClientCommandSource> literal(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "name");
        LiteralArgumentBuilder var10000 = LiteralArgumentBuilder.literal(var1);
        Intrinsics.checkNotNullExpressionValue(var10000, "literal(...)");
        return var10000;
    }

    @NotNull
    public final <T> RequiredArgumentBuilder<ClientCommandSource, T> argument(
            @NotNull String var1, @NotNull ArgumentType<T> var2) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "type");
        RequiredArgumentBuilder var10000 = RequiredArgumentBuilder.argument(var1, var2);
        Intrinsics.checkNotNullExpressionValue(var10000, "argument(...)");
        return var10000;
    }

    private ClientCommandCompanion() {}

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ ClientCommandCompanion(
            DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
