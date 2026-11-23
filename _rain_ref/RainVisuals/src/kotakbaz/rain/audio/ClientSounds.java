package kotakbaz.rain.audio;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;

public final class ClientSounds {
    @NotNull private static final SoundEvent MODULE_DISABLE;
    @NotNull private static final SoundEvent BELL;
    @NotNull private static final SoundEvent UWU;
    @NotNull private static final SoundEvent VK;
    @NotNull private static final SoundEvent BONK;
    @NotNull private static final SoundEvent CHANGE;
    @NotNull private static final SoundEvent SLIDER;
    @NotNull private static final SoundEvent MODULE_ENABLE;
    @NotNull public static final ClientSounds INSTANCE;
    @NotNull private static final SoundEvent MIC;
    @NotNull private static final SoundEvent BUBBLE;
    @NotNull private static final SoundEvent POP;

    @NotNull
    public final SoundEvent getPOP() {
        return POP;
    }

    @NotNull
    public final SoundEvent getBONK() {
        return BONK;
    }

    @NotNull
    public final SoundEvent getUWU() {
        return UWU;
    }

    static {
        INSTANCE = new ClientSounds();
        BELL = INSTANCE.register("bell");
        BONK = INSTANCE.register("bonk");
        BUBBLE = INSTANCE.register("bubble");
        CHANGE = INSTANCE.register("change");
        MIC = INSTANCE.register("mic");
        MODULE_DISABLE = INSTANCE.register("module_disable");
        MODULE_ENABLE = INSTANCE.register("module_enable");
        POP = INSTANCE.register("pop");
        SLIDER = INSTANCE.register("slider");
        UWU = INSTANCE.register("uwu");
        VK = INSTANCE.register("vk");
    }

    @NotNull
    public final SoundEvent getBUBBLE() {
        return BUBBLE;
    }

    @NotNull
    public final SoundEvent getMIC() {
        return MIC;
    }

    public final void register() {}

    @NotNull
    public final SoundEvent getBELL() {
        return BELL;
    }

    @NotNull
    public final SoundEvent getMODULE_ENABLE() {
        return MODULE_ENABLE;
    }

    @NotNull
    public final SoundEvent getSLIDER() {
        return SLIDER;
    }

    @NotNull
    public final SoundEvent getMODULE_DISABLE() {
        return MODULE_DISABLE;
    }

    @NotNull
    public final SoundEvent getVK() {
        return VK;
    }

    @NotNull
    public final SoundEvent getCHANGE() {
        return CHANGE;
    }

    private ClientSounds() {
        super();
    }

    private final SoundEvent register(String string) {
        Identifier identifier = Identifier.of("rain", string);
        Intrinsics.checkNotNullExpressionValue(identifier, "fromNamespaceAndPath(...)");
        Identifier identifier2 = identifier;
        SoundEvent soundEvent =
                Registry.register(Registries.SOUND_EVENT, identifier2, SoundEvent.of(identifier2));
        Intrinsics.checkNotNullExpressionValue(soundEvent, "register(...)");
        return soundEvent;
    }
}
