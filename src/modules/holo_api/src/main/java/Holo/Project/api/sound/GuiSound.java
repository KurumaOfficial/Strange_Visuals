/**
 * Перечень GUI-звуков (минимальный набор для GUI Theme 1).
 *
 * <p>Должен оставаться независимым от Minecraft API.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.sound;

/**
 * Идентификаторы GUI-звуков.
 */
public enum GuiSound {
    OPEN_GUI,
    CLOSE_GUI,
    CLICK,
    SLIDER_STEP,
    TURN_ON,
    TURN_OFF,
    CHANGE_CATEGORY,
    /** Воспроизводится при включении модуля/фичи. */
    MODULE_ENABLE,
    /** Воспроизводится при отключении модуля/фичи. */
    MODULE_DISABLE
}
