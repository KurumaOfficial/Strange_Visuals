package kotakbaz.rain.event.impl;

import kotakbaz.rain.event.CancellableEvent;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

public final class ChatMessageEvent extends CancellableEvent {
    @NotNull private String text;
    private final boolean send;

    public final boolean getSend() {
        return this.send;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final void setText(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "<set-?>");
        this.text = var1;
    }

    public ChatMessageEvent(@NotNull String var1, boolean var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull String var1, boolean var2) {

        Intrinsics.checkNotNullParameter(var1, "text");

        return null;
    }

    private ChatMessageEvent(
            ConstructorPrelude1 constructorPrelude, @NotNull String var1, boolean var2) {
        super();
        this.text = var1;
        this.send = var2;
    }
}
