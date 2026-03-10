/**
 * Утилита для воспроизведения GUI-звуков в Theme 1.
 *
 * <p>Получает {@link Holo.Project.api.sound.GuiSoundService} через ServiceRegistry,
 * не создавая зависимость от holo_core.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.theme.gui.t1.util;

import Holo.Project.api.core.HoloCoreAccessor;
import Holo.Project.api.sound.GuiSound;
import Holo.Project.api.sound.GuiSoundService;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GuiSounds {

    @Nullable
    private static GuiSoundService service;

    /** Rate-limit flag: логируем fallback только один раз */
    private static boolean fallbackLogged = false;

    private GuiSounds() {
        throw new AssertionError("No instances");
    }

    public static void click() {
        play(GuiSound.CLICK, 1.0f, 1.0f);
    }

    public static void sliderStep() {
        play(GuiSound.SLIDER_STEP, 1.0f, 1.0f);
    }

    public static void turnOn() {
        play(GuiSound.TURN_ON, 1.0f, 1.0f);
    }

    public static void turnOff() {
        play(GuiSound.TURN_OFF, 1.0f, 1.0f);
    }

    /**
     * Проигрывает звук toggle (on/off) в зависимости от текущего состояния.
     * 1:1 с оригиналом SoundManager.playSound(state ? TURN_OFF : TURN_ON).
     *
     * @param currentState текущее состояние (true = было вкл → выключаем)
     */
    public static void playToggle(boolean currentState) {
        play(currentState ? GuiSound.TURN_OFF : GuiSound.TURN_ON, 1.0f, 1.0f);
    }

    /**
     * Проигрывает звук click с указанным pitch.
     * 1:1 с оригиналом SoundManager.playSound(CLICK, 1.0F, pitch).
     *
     * @param pitch высота звука
     */
    public static void click(float pitch) {
        play(GuiSound.CLICK, 1.0f, pitch);
    }

    public static void turnOn(float volume, float pitch) {
        play(GuiSound.TURN_ON, volume, pitch);
    }

    public static void turnOff(float volume, float pitch) {
        play(GuiSound.TURN_OFF, volume, pitch);
    }

    /**
     * Проигрывает звук смены категории.
     * 1:1 с оригиналом SoundManager.playSound(CHANGE_CATEGORY, 2.0F, 1.3F).
     */
    public static void changeCategory() {
        play(GuiSound.CHANGE_CATEGORY, 2.0f, 1.3f);
    }

    public static void openGui(float volume, float pitch) {
        play(GuiSound.OPEN_GUI, volume, pitch);
    }

    /**
     * Проигрывает звук открытия GUI с дефолтными параметрами.
     * 1:1 оригинал: SoundManager.playSound(OPEN_GUI, 1.0f, 1.0f) ✓ (Сессия 26)
     */
    public static void openGui() {
        play(GuiSound.OPEN_GUI, 1.0f, 1.0f);
    }

    public static void closeGui(float volume, float pitch) {
        play(GuiSound.CLOSE_GUI, volume, pitch);
    }

    /**
     * Проигрывает звук закрытия GUI с дефолтными параметрами.
     * 1:1 оригинал: SoundManager.playSound(CLOSE_GUI, 1.0f, 1.0f) ✓ (Сессия 26)
     */
    public static void closeGui() {
        play(GuiSound.CLOSE_GUI, 1.0f, 1.0f);
    }

    private static void play(@NotNull GuiSound sound, float volume, float pitch) {
        service().play(sound, volume, pitch);
    }

    @NotNull
    private static GuiSoundService service() {
        if (service == null) {
            HoloCoreAccessor core = HoloCoreAccessor.getInstance();
            if (core != null && core.isInitialized()) {
                service = core.services().get(GuiSoundService.class).orElse(null);
            }
        }

        if (service == null) {
            if (!fallbackLogged) {
                HoloLogger.warn("GuiSoundService not available in ServiceRegistry, sounds are disabled");
                fallbackLogged = true;
            }
            service = NoopGuiSoundService.INSTANCE;
        }

        return service;
    }

    private enum NoopGuiSoundService implements GuiSoundService {
        INSTANCE;

        @Override
        public void play(@NotNull GuiSound sound, float volume, float pitch) {
            // no-op
        }
    }
}
