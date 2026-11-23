package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.audio.ClientSounds;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.AttackEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public final class HitSoundsModule extends ClientModule {
    private static final int SOUND_BELL = 0;
    @NotNull private static final BooleanSetting onlyCrit;
    private static final int SOUND_BUBBLE = 2;
    @NotNull private static final ModeSetting sound;
    private static final int SOUND_UWU = 4;
    @NotNull private static final Map<String, String> soundLabels;
    private static final int SOUND_BONK = 1;
    @NotNull private static final SliderSetting volume;
    private static final int SOUND_POP = 3;
    @NotNull public static final HitSoundsModule INSTANCE;
    private static final int SOUND_VK = 5;

    public static final /* synthetic */ String access$displayNameForSound(
            HitSoundsModule hitSoundsModule, String string) {
        return hitSoundsModule.displayNameForSound(string);
    }

    static {
        INSTANCE = new HitSoundsModule();
        Pair[] soundLabelPairs = new Pair[6];
        soundLabelPairs[0] = TuplesKt.to("Bell", "Bell");
        soundLabelPairs[1] = TuplesKt.to("Bonk", "Bonk");
        soundLabelPairs[2] = TuplesKt.to("Bubble", "Bubble");
        soundLabelPairs[3] = TuplesKt.to("Pop", "Pop");
        soundLabelPairs[4] = TuplesKt.to("Uwu", "Uwu");
        soundLabelPairs[5] = TuplesKt.to("Vk", "VK");
        soundLabels = MapsKt.mapOf(soundLabelPairs);
        String[] objectArray = new String[6];
        objectArray[0] = "Колокол";
        objectArray[1] = "Бонк";
        objectArray[2] = "Пузырёк";
        objectArray[3] = "Поп";
        objectArray[4] = ">_<";
        objectArray[5] = "Вк";
        List<String> list = CollectionsKt.listOf(objectArray);
        objectArray = new String[6];
        objectArray[0] = "bell";
        objectArray[1] = "bonk";
        objectArray[2] = "bubble";
        objectArray[3] = "pop";
        objectArray[4] = "uwu";
        objectArray[5] = "vk";
        sound =
                ClientModule.mode$default(
                        INSTANCE,
                        "Звук",
                        list,
                        0,
                        "sound",
                        CollectionsKt.listOf(objectArray),
                        4,
                        null);
        onlyCrit = INSTANCE.booleanSetting("Только при крите", false, "onlyCrit");
        volume = INSTANCE.slider("Громкость", 1.0f, 0.1f, 2.0f, 0.1f, "volume");
        objectArray = new String[1];
        objectArray[0] = "Только при крике";
        onlyCrit.withConfigAliases((String[]) objectArray);
        sound.withDisplayNameProvider(new HitSoundsModuleDisplayNameForSoundAdapter(INSTANCE));
    }

    private final String displayNameForSound(String string) {
        String string2 = soundLabels.get(string);
        if (string2 == null) {
            string2 = string;
        }
        return string2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean isCriticalHit(ClientPlayerEntity clientPlayerEntity) {
        if (!(clientPlayerEntity.fallDistance > 0.0)) return false;
        if (clientPlayerEntity.isOnGround()) return false;
        if (EntityUtils.isClimbing(clientPlayerEntity)) return false;
        if (clientPlayerEntity.isTouchingWater()) return false;
        if (clientPlayerEntity.hasVehicle()) return false;
        if (clientPlayerEntity.isSprinting()) return false;
        LivingEntity livingEntity = clientPlayerEntity;
        RegistryEntry<StatusEffect> registryEntry = StatusEffects.BLINDNESS;
        Intrinsics.checkNotNullExpressionValue(registryEntry, "BLINDNESS");
        RegistryEntry<StatusEffect> registryEntry2 = registryEntry;
        boolean bl = false;
        if (livingEntity.hasStatusEffect(registryEntry2)) return false;
        if (!(clientPlayerEntity.getAttackCooldownProgress(0.5f) > 0.9f)) return false;
        return true;
    }

    private HitSoundsModule() {
        super(
                "HitSounds",
                ModuleCategories.getPLAYER(),
                "Возпроизведение звуков при ударе",
                "HitSoundsModule");
    }

    @Subscribe
    public final void onAttack(@NotNull AttackEvent attackEvent) {
        Intrinsics.checkNotNullParameter(attackEvent, "event");
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity == null) {
            return;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        if (!this.isEnabled()) {
            return;
        }
        if (!(attackEvent.getEntity() instanceof PlayerEntity)) {
            return;
        }
        if (FakePlayerModule.INSTANCE.isFakePlayer(attackEvent.getEntity())) {
            return;
        }
        if (((Boolean) onlyCrit.getValue()).booleanValue()
                && !this.isCriticalHit(clientPlayerEntity2)) {
            return;
        }
        MinecraftAccess.getMc()
                .getSoundManager()
                .play(
                        PositionedSoundInstance.ui(
                                this.selectedSound(),
                                1.0f,
                                ((Number) volume.getValue()).floatValue()));
    }

    private final SoundEvent selectedSound() {
        return switch (sound.getSelectedIndex()) {
            case 1 -> ClientSounds.INSTANCE.getBONK();
            case 2 -> ClientSounds.INSTANCE.getBUBBLE();
            case 3 -> ClientSounds.INSTANCE.getPOP();
            case 4 -> ClientSounds.INSTANCE.getUWU();
            case 5 -> ClientSounds.INSTANCE.getVK();
            case 0 -> ClientSounds.INSTANCE.getBELL();
            default -> ClientSounds.INSTANCE.getBELL();
        };
    }
}
