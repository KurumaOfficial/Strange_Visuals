package kotakbaz.rain.server.holyworld;

import kotlin.jvm.internal.DefaultConstructorMarker;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;

import org.jetbrains.annotations.NotNull;

public final class HolyWorldFeatureControlLiteApiPayloadCompanion {
    private HolyWorldFeatureControlLiteApiPayloadCompanion() {
        super();
    }

    public /* synthetic */ HolyWorldFeatureControlLiteApiPayloadCompanion(
            DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public final CustomPayload.Id<HolyWorldFeatureControlLiteApiPayload> getID() {
        return HolyWorldFeatureControlLiteApiPayload.access$getID$cp();
    }

    @NotNull
    public final PacketCodec<RegistryByteBuf, HolyWorldFeatureControlLiteApiPayload> getCODEC() {
        return HolyWorldFeatureControlLiteApiPayload.access$getCODEC$cp();
    }
}
