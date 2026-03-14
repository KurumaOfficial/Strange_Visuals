package Holo.Project.api.animation;
/**
 * Направление воспроизведения анимации.
 *
 * <p>Используется для переключения между прямым и обратным воспроизведением
 * без необходимости сбрасывать таймер.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public enum Direction {
    /**
     * Прямое воспроизведение: от 0 к value.
     */
    FORWARDS,

    /**
     * Обратное воспроизведение: от value к 0.
     */
    BACKWARDS;

    /**
     * Возвращает противоположное направление.
     *
     * @return BACKWARDS если сейчас FORWARDS, и наоборот
     */
    public Direction opposite() {
        return this == FORWARDS ? BACKWARDS : FORWARDS;
    }
}
