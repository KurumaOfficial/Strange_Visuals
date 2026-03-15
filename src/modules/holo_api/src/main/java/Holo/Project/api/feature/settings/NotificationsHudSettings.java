/**
 * S015 — Notification System API.
 *
 * <p>Service contract registered by {@link Holo.Project.features.part2.NotificationsFeature}.
 * Any module/feature can post in-game popup notifications by obtaining this service:
 * <pre>{@code
 * ctx.services().get(NotificationsHudSettings.class)
 *    .ifPresent(s -> s.addNotification("Equipped Sword", 3000L));
 * }</pre>
 * </p>
 *
 * <h2>1:1 маппинг оригинала:</h2>
 * <pre>
 * Notifications.addList(String, long)         →  addNotification(String, long)
 * Notifications.addList(Text, long)           →  addNotification(Text, long)
 * Notifications.addList(Text, long, Sound)    →  addNotification(Text, long, SoundEvent)
 * Notifications.list (List<Notification>)     →  notifications()
 * </pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public interface NotificationsHudSettings {

    // ═══════════════════════════════════════════════════════════════════════
    // Notification dispatch (S015 public API)
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Posts a plain-text notification.
     *
     * <p>1:1 with original {@code addList(String text, long removeTime)}.</p>
     *
     * @param text        notification message
     * @param removeTimeMs duration in milliseconds before the notification fades out;
     *                     use {@link Long#MAX_VALUE} for a persistent notification
     */
    void addNotification(@NotNull String text, long removeTimeMs);

    /**
     * Posts a rich-text notification.
     *
     * <p>1:1 with original {@code addList(Text text, long removeTime)}.</p>
     *
     * @param text        notification rich text
     * @param removeTimeMs duration in milliseconds before the notification fades out
     */
    void addNotification(@NotNull Text text, long removeTimeMs);

    /**
     * Posts a rich-text notification with an optional sound effect.
     *
     * <p>1:1 with original {@code addList(Text text, long removeTime, SoundEvent sound)}.</p>
     *
     * @param text        notification rich text
     * @param removeTimeMs duration in milliseconds before the notification fades out
     * @param sound       optional sound to play when the notification appears
     *                    (pass {@code null} for no sound)
     */
    void addNotification(@NotNull Text text, long removeTimeMs, @Nullable SoundEvent sound);

    // ═══════════════════════════════════════════════════════════════════════
    // Renderer data
    // ═══════════════════════════════════════════════════════════════════════

    /**
     * Returns a thread-safe snapshot of the current notification list for rendering.
     *
     * <p>1:1 with original {@code Notifications.list} field accessed in {@code drawDraggable()}.</p>
     *
     * @return immutable snapshot of active notifications (may be empty)
     */
    @NotNull
    List<NotificationEntry> notifications();
}
