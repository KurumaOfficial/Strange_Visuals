package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.audio.ClientSounds;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;

public final class PingInChatModule extends ClientModule {
    private static final int SOUND_BOW = 1;
    private static final int SOUND_EXP = 0;
    private static final int SOUND_VILLAGER = 3;
    @NotNull private static final SliderSetting volume;
    @NotNull private static final ModeSetting soundMode;
    @NotNull public static final PingInChatModule INSTANCE;
    private static final int SOUND_VK = 4;
    private static final int SOUND_CAT = 2;
    @NotNull private static final Map<String, String> soundLabels;

    public final void checkForMention(@NotNull Text text) {
        block10:
        {
            SoundEvent soundEvent;
            Intrinsics.checkNotNullParameter(text, "message");
            if (!this.isEnabled()) {
                return;
            }
            ClientPlayerEntity player = MinecraftAccess.getMc().player;
            Text playerName;
            String playerNameText;
            if (player == null
                    || (playerName = ((PlayerEntity) player).getName()) == null
                    || (playerNameText = playerName.getString()) == null) {
                return;
            }
            Object object2 = playerNameText;
            String string = text.getString();
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = string;
            Regex regex =
                    new Regex(
                            "\\b" + Regex.Companion.escape((String) object2) + "\\b",
                            RegexOption.IGNORE_CASE);
            if (!regex.containsMatchIn(string2)) {
                return;
            }
            switch (soundMode.getSelectedIndex()) {
                case 1:
                    {
                        SoundEvent soundEvent2 = SoundEvents.ENTITY_ARROW_SHOOT;
                        soundEvent = soundEvent2;
                        Intrinsics.checkNotNullExpressionValue(soundEvent2, "ARROW_SHOOT");
                        break;
                    }
                case 2:
                    {
                        SoundEvent soundEvent3 = SoundEvents.ENTITY_CAT_AMBIENT;
                        soundEvent = soundEvent3;
                        Intrinsics.checkNotNullExpressionValue(soundEvent3, "CAT_AMBIENT");
                        break;
                    }
                case 3:
                    {
                        SoundEvent soundEvent4 = SoundEvents.ENTITY_VILLAGER_AMBIENT;
                        soundEvent = soundEvent4;
                        Intrinsics.checkNotNullExpressionValue(soundEvent4, "VILLAGER_AMBIENT");
                        break;
                    }
                case 4:
                    {
                        soundEvent = ClientSounds.INSTANCE.getVK();
                        break;
                    }
                case 0:
                    {
                        SoundEvent soundEvent5 = SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP;
                        soundEvent = soundEvent5;
                        Intrinsics.checkNotNullExpressionValue(
                                soundEvent5, "EXPERIENCE_ORB_PICKUP");
                        break;
                    }
                default:
                    {
                        SoundEvent soundEvent6 = SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP;
                        soundEvent = soundEvent6;
                        Intrinsics.checkNotNullExpressionValue(
                                soundEvent6, "EXPERIENCE_ORB_PICKUP");
                    }
            }
            SoundEvent soundEvent7 = soundEvent;
            ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
            if (clientPlayerEntity == null) break block10;
            clientPlayerEntity.playSound(
                    soundEvent7, ((Number) volume.getValue()).floatValue(), 1.0f);
        }
    }

    private PingInChatModule() {
        super(
                "PingInChat",
                ModuleCategories.getPLAYER(),
                "Звук при пинге ника в чате",
                "PingInChatModule");
    }

    private final String displayNameForSound(String string) {
        String string2 = soundLabels.get(string);
        if (string2 == null) {
            string2 = string;
        }
        return string2;
    }

    static {
        INSTANCE = new PingInChatModule();
        Pair[] labelPairs = new Pair[5];
        labelPairs[0] = TuplesKt.to("Exp", "Experience");
        labelPairs[1] = TuplesKt.to("Bow", "Bow");
        labelPairs[2] = TuplesKt.to("Cat", "Cat");
        labelPairs[3] = TuplesKt.to("Villager", "Villager");
        labelPairs[4] = TuplesKt.to("Vk", "VK");
        soundLabels = MapsKt.mapOf(labelPairs);
        String[] objectArray = new String[5];
        objectArray[0] = "Опыт";
        objectArray[1] = "Лук";
        objectArray[2] = "Кошка";
        objectArray[3] = "Житель";
        objectArray[4] = "Вк";
        List<String> list = CollectionsKt.listOf(objectArray);
        objectArray = new String[5];
        objectArray[0] = "experience";
        objectArray[1] = "bow";
        objectArray[2] = "cat";
        objectArray[3] = "villager";
        objectArray[4] = "vk";
        soundMode =
                ClientModule.mode$default(
                        INSTANCE,
                        "Звук",
                        list,
                        0,
                        "soundMode",
                        CollectionsKt.listOf(objectArray),
                        4,
                        null);
        volume = INSTANCE.slider("Громкость", 1.0f, 0.1f, 1.0f, 0.1f, "volume");
        soundMode.withDisplayNameProvider(new PingInChatModuleDisplayNameForSoundAdapter(INSTANCE));
    }

    public static final /* synthetic */ String access$displayNameForSound(
            PingInChatModule pingInChatModule, String string) {
        return pingInChatModule.displayNameForSound(string);
    }
}
