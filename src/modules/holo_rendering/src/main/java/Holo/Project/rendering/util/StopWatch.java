/**
 * StopWatch — простой таймер для измерения прошедшего времени.
 *
 * <p>1:1 порт оригинального {@code padej.holo.base.util.other.StopWatch}.
 * Используется HitBubbles для трекинга времени жизни каждого пузыря.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.rendering.util;

public final class StopWatch {

    private long startTime;

    public StopWatch() {
        reset();
    }

    /** Прошедшее время в миллисекундах. */
    public int elapsedTime() {
        return Math.toIntExact(System.currentTimeMillis() - startTime);
    }

    /** Истекло ли заданное количество миллисекунд. */
    public boolean finished(double delayMs) {
        return System.currentTimeMillis() - delayMs >= startTime;
    }

    /** Сбросить таймер. */
    public void reset() {
        startTime = System.currentTimeMillis();
    }

    /** Установить смещение (для пресета). */
    public StopWatch setMs(long ms) {
        startTime = System.currentTimeMillis() - ms;
        return this;
    }

    public long getStartTime() {
        return startTime;
    }
}
