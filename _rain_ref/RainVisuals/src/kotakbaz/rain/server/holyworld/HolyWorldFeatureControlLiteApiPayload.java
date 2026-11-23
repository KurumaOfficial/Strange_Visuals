package kotakbaz.rain.server.holyworld;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public final class HolyWorldFeatureControlLiteApiPayload implements CustomPayload {
    @NotNull private final String json;

    @NotNull
    private static final PacketCodec<RegistryByteBuf, HolyWorldFeatureControlLiteApiPayload> CODEC;

    @NotNull public static final HolyWorldFeatureControlLiteApiPayloadCompanion Companion;
    @NotNull private static final CustomPayload.Id<HolyWorldFeatureControlLiteApiPayload> ID;

    private static final void CODEC$lambda$0(
            HolyWorldFeatureControlLiteApiPayload holyWorldFeatureControlLiteApiPayload,
            RegistryByteBuf registryByteBuf) {
        Intrinsics.checkNotNullParameter(holyWorldFeatureControlLiteApiPayload, "payload");
        Intrinsics.checkNotNullParameter(registryByteBuf, "buffer");
        String string = holyWorldFeatureControlLiteApiPayload.json;
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        byte[] byArray = string.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(byArray, "getBytes(...)");
        registryByteBuf.writeBytes(byArray);
    }

    private static final HolyWorldFeatureControlLiteApiPayload CODEC$lambda$1(
            RegistryByteBuf registryByteBuf) {
        Intrinsics.checkNotNullParameter(registryByteBuf, "buffer");
        int n = registryByteBuf.readableBytes();
        byte[] byArray = new byte[RangesKt.coerceAtMost(n, Short.MAX_VALUE)];
        registryByteBuf.readBytes(byArray);
        if (n > Short.MAX_VALUE) {
            registryByteBuf.skipBytes(n - Short.MAX_VALUE);
        }
        Charset charset = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(charset, "UTF_8");
        Charset charset2 = charset;
        return new HolyWorldFeatureControlLiteApiPayload(new String(byArray, charset2));
    }

    public HolyWorldFeatureControlLiteApiPayload(@NotNull String string) {
        this(prepareConstructor1(string), string);
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof HolyWorldFeatureControlLiteApiPayload)) {
            return false;
        }
        HolyWorldFeatureControlLiteApiPayload holyWorldFeatureControlLiteApiPayload =
                (HolyWorldFeatureControlLiteApiPayload) object;
        return Intrinsics.areEqual(this.json, holyWorldFeatureControlLiteApiPayload.json);
    }

    static {
        Companion = new HolyWorldFeatureControlLiteApiPayloadCompanion(null);
        ID = new CustomPayload.Id(HolyWorldFeatureControl.access$getChannel$p());
        PacketCodec<RegistryByteBuf, HolyWorldFeatureControlLiteApiPayload> packetCodec =
                CustomPayload.codecOf(
                        HolyWorldFeatureControlLiteApiPayload::CODEC$lambda$0,
                        HolyWorldFeatureControlLiteApiPayload::CODEC$lambda$1);
        Intrinsics.checkNotNullExpressionValue(packetCodec, "codec(...)");
        CODEC = packetCodec;
    }

    public static final /* synthetic */ PacketCodec access$getCODEC$cp() {
        return CODEC;
    }

    @NotNull
    public String toString() {
        return "LiteApiPayload(json=" + this.json + ")";
    }

    public static /* synthetic */ HolyWorldFeatureControlLiteApiPayload copy$default(
            HolyWorldFeatureControlLiteApiPayload holyWorldFeatureControlLiteApiPayload,
            String string,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = holyWorldFeatureControlLiteApiPayload.json;
        }
        return holyWorldFeatureControlLiteApiPayload.copy(string);
    }

    @Override
    @NotNull
    public CustomPayload.Id<? extends CustomPayload> getId() {
        return ID;
    }

    @NotNull
    public final HolyWorldFeatureControlLiteApiPayload copy(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "json");
        return new HolyWorldFeatureControlLiteApiPayload(string);
    }

    @NotNull
    public final String getJson() {
        return this.json;
    }

    public int hashCode() {
        return this.json.hashCode();
    }

    @NotNull
    public final String component1() {
        return this.json;
    }

    public static final /* synthetic */ CustomPayload.Id access$getID$cp() {
        return ID;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(@NotNull String string) {

        Intrinsics.checkNotNullParameter(string, "json");

        return null;
    }

    private HolyWorldFeatureControlLiteApiPayload(
            ConstructorPrelude1 constructorPrelude, @NotNull String string) {
        super();
        this.json = string;
    }
}
