/**
 * Событие рендеринга HUD.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.event.events;

import Holo.Project.api.event.Event;
import net.minecraft.client.gui.DrawContext;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

public record RenderHudEvent(
    @NotNull DrawContext drawContext,
    float tickDelta
) implements Event {

    public RenderHudEvent {
        Objects.requireNonNull(drawContext, "drawContext cannot be null");
    }
}
