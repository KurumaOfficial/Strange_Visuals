/**
 * Сервис воспроизведения GUI-звуков.
 *
 * <p>Регистрируется в {@link Holo.Project.api.service.ServiceRegistry}.
 * Реализация находится в holo_core.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.sound;

import org.jetbrains.annotations.NotNull;

public interface GuiSoundService {

    /**
     * Проигрывает звук с дефолтными параметрами.
     *
     * @param sound тип звука
     */
    default void play(@NotNull GuiSound sound) {
        play(sound, 1.0f, 1.0f);
    }

    /**
     * Проигрывает звук с заданными параметрами.
     *
     * @param sound тип звука
     * @param volume громкость
     * @param pitch высота тона
     */
    void play(@NotNull GuiSound sound, float volume, float pitch);
}
