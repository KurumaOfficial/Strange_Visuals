/**
 * A single notification entry with per-entry animated visibility.
 *
 * <p>1:1 with original {@code Notifications.Notification} record:
 * <pre>
 * record Notification(Text text, Animation anim, long removeTime) {}
 * </pre>
 * </p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import Holo.Project.api.animation.Animation;
import net.minecraft.text.Text;
import org.jetbrains.annotations.NotNull;

public final class NotificationEntry {

    private final Text     text;
    private final Animation anim;
    private final long     removeTime;

    /**
     * @param text       notification rich text
     * @param anim       per-entry decelerate(300) animation
     * @param removeTime absolute epoch ms when the notification should start fading;
     *                   {@link Long#MAX_VALUE} = never expires
     */
    public NotificationEntry(@NotNull Text text, @NotNull Animation anim, long removeTime) {
        this.text       = text;
        this.anim       = anim;
        this.removeTime = removeTime;
    }

    /** The notification text. */
    @NotNull
    public Text text() {
        return text;
    }

    /**
     * Per-notification decelerate(300) animation.
     * {@link Holo.Project.api.animation.Direction#FORWARDS} = appearing,
     * {@link Holo.Project.api.animation.Direction#BACKWARDS} = disappearing.
     */
    @NotNull
    public Animation anim() {
        return anim;
    }

    /**
     * Absolute epoch ms when this notification should start fading out.
     * {@link Long#MAX_VALUE} means the notification never expires on its own
     * (used for the chat-open example notification).
     */
    public long removeTime() {
        return removeTime;
    }
}
