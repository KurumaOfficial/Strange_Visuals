/**
 * Реализация сервиса GUI-звуков.
 *
 * <p>Регистрирует SoundEvent и проигрывает их в мире клиента.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.sound;

import Holo.Project.api.sound.GuiSound;
import Holo.Project.api.sound.GuiSoundService;
import Holo.Project.api.util.HoloLogger;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.NotNull;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public final class GuiSoundServiceImpl implements GuiSoundService {

    private static final String NAMESPACE = "holo_core";

    private final Map<GuiSound, SoundEvent> events = new EnumMap<>(GuiSound.class);
    private final Set<GuiSound> missingLogged = EnumSet.noneOf(GuiSound.class);

    public GuiSoundServiceImpl() {
        registerAll();
    }

    @Override
    public void play(@NotNull GuiSound sound, float volume, float pitch) {
        SoundEvent event = events.get(sound);
        if (event == null) {
            logMissing(sound);
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) {
            return;
        }

        client.world.playSound(
            client.player,
            client.player.getBlockPos(),
            event,
            SoundCategory.MASTER,
            volume,
            pitch
        );
    }

    private void registerAll() {
        register(GuiSound.OPEN_GUI, "gui_open");
        register(GuiSound.CLOSE_GUI, "gui_close");
        register(GuiSound.CLICK, "click");
        register(GuiSound.SLIDER_STEP, "slider_step");
        register(GuiSound.TURN_ON, "turn_on_click");
        register(GuiSound.TURN_OFF, "turn_off_click");
        register(GuiSound.CHANGE_CATEGORY, "change_category");
        register(GuiSound.MODULE_ENABLE, "module_enable");
        register(GuiSound.MODULE_DISABLE, "module_disable");
    }

    private void register(@NotNull GuiSound sound, @NotNull String path) {
        Identifier id = Identifier.of(NAMESPACE, path);
        SoundEvent event = SoundEvent.of(id);

        if (!Registries.SOUND_EVENT.containsId(id)) {
            Registry.register(Registries.SOUND_EVENT, id, event);
        }

        events.put(sound, event);
    }

    private void logMissing(@NotNull GuiSound sound) {
        if (missingLogged.add(sound)) {
            HoloLogger.warn("GuiSound missing or not registered: {}", sound.name());
        }
    }
}
