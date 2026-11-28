package dev.kuruma.hud.style1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.client.Notifications.Kind;
import dev.kuruma.api.client.Notifications.Notice;
import dev.kuruma.api.client.Notifications.Presentation;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.NotificationsView;
import java.util.List;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.Test;

final class Style6NotificationsRendererTest {

    @Test
    void newestToggleReplacesAnOlderToggleDespiteAnEarlierExpiry() {
        var feed = new Feed(List.of(
            notice(Kind.ENABLED, "module.test", 100, 600),
            notice(Kind.WARNING, "armor.helmet", 180, 560),
            notice(Kind.DISABLED, "module.test", 200, 450)));
        assertEquals(List.of(1, 2), Style6NotificationsRenderer.visibleRows(feed, 210));
    }

    @Test
    void previousNoticeStaysUntilTheReplacementBeginsToAppear() {
        var feed = new Feed(List.of(
            notice(Kind.DISABLED, "module.test", 300, 600),
            notice(Kind.ENABLED, "module.test", 100, 550),
            new Notice(Component.literal("Plain message"), 150, 530)));
        assertEquals(List.of(1, 2), Style6NotificationsRenderer.visibleRows(feed, 300));
        assertEquals(List.of(0, 2), Style6NotificationsRenderer.visibleRows(feed, 301));
    }

    private static Notice notice(Kind kind, String key, long posted, long expires) {
        Component text = Component.literal(key);
        return new Notice(text, posted, expires, new Presentation(kind, key, text, Component.empty()));
    }

    private record Feed(List<Notice> notices) implements NotificationsView {
        @Override public HudIconStyle icons() { throw new UnsupportedOperationException(); }
        @Override public void refresh(long now) { }
        @Override public int size() { return notices.size(); }
        @Override public Component text(int index) { return notice(index).text(); }
        @Override public Notice notice(int index) { return notices.get(index); }
        @Override public float appear(int index, long now) { return now > notice(index).postedAt() ? 1 : 0; }
        @Override public Component example() { return Component.empty(); }
        @Override public Look look() { return Look.STACK; }
        @Override public CharSequence playerName() { return ""; }
        @Override public CharSequence clock() { return ""; }
        @Override public boolean connected() { return true; }
        @Override public boolean inPvp() { return false; }
        @Override public CharSequence pvpTimer() { return ""; }
        @Override public CharSequence pvpText() { return ""; }
    }
}
