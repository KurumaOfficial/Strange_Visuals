package dev.kuruma.features.hud;

import dev.kuruma.api.client.Notifications;
import dev.kuruma.api.client.Notifications.Notice;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.NameProtectValue;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.NotificationsView;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import java.time.LocalTime;
import java.util.List;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;

/**
 * The reference's Notifications: the client's messages, such as features switching on and off.
 *
 * <p>Shown as the layout's stack, or as style 5's dynamic island (ADR-0186). For the island the
 * feature samples on the tick what the reference reads every frame: the player's shown name, the
 * clock, whether the latency is under 150 ms, and the PvP boss bar with its digits.
 */
public final class NotificationsFeature extends Feature implements NotificationsView {

    private static final float FADE = Notifications.FADE_MILLIS;
    /** The reference's threshold for its connection icon. */
    static final int GOOD_LATENCY = 150;
    /**
     * The reference's combat words, whole words in any case: "pvp", "пвп", "боя", "бой". Only what
     * the server shows the player in a boss bar is read.
     */
    private static final Pattern PVP = Pattern.compile("(?iu)(?<![\\p{L}\\p{N}_])(pvp|пвп|боя|бой)(?![\\p{L}\\p{N}_])");

    private final EnumSetting<Look> look = settings().enumValue("look", Look.class, Look.STACK);
    private final HudIconStyle icons;
    private final StringBuilder playerName = new StringBuilder(16);
    private final StringBuilder clock = new StringBuilder(5);
    private final StringBuilder pvpTimer = new StringBuilder(8);
    private Notifications source;
    private LocalizationService lang;
    private Overrides overrides;
    private List<Notice> notices = List.of();
    private boolean connected;
    private boolean inPvp;

    public NotificationsFeature(HudIconStyle icons) {
        super("notifications", FeatureCategory.HUD);
        this.icons = icons;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        source = services.require(Notifications.class);
        lang = services.require(LocalizationService.class);
        overrides = services.get(Overrides.class).orElse(null);
        sample();
        services.require(Hud.class).show(HudElements.NOTIFICATIONS, this);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        if (look.value() == Look.ISLAND) {
            sample();
        }
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.NOTIFICATIONS);
        notices = List.of();
    }

    @Override
    public HudIconStyle icons() {
        return icons;
    }

    @Override
    public Look look() {
        return look.value();
    }

    @Override
    public CharSequence playerName() {
        return playerName;
    }

    @Override
    public CharSequence clock() {
        return clock;
    }

    @Override
    public boolean connected() {
        return connected;
    }

    @Override
    public boolean inPvp() {
        return inPvp;
    }

    @Override
    public CharSequence pvpTimer() {
        return pvpTimer;
    }

    @Override
    public CharSequence pvpText() {
        return lang == null ? "" : lang.get("hud.notifications.island.pvp");
    }

    /** Reads what the island shows; client thread. */
    private void sample() {
        Minecraft minecraft = Minecraft.getInstance();
        String name = minecraft.player != null ? minecraft.player.getGameProfile().name() : minecraft.getUser().getName();
        NameProtectValue protect = overrides == null ? null : overrides.get(OverrideSlots.NAME_PROTECT);
        replace(playerName, shownName(name, protect));
        clock(LocalTime.now(), clock);
        int latency = 0;
        if (minecraft.player != null && minecraft.getConnection() != null) {
            PlayerInfo info = minecraft.getConnection().getPlayerInfo(minecraft.player.getUUID());
            if (info != null) {
                latency = info.getLatency();
            }
        }
        connected = latency < GOOD_LATENCY;
        String bar = "";
        if (minecraft.level != null) {
            for (LerpingBossEvent event : minecraft.gui.getBossOverlay().events.values()) {
                String text = event.getName().getString();
                if (isPvp(text)) {
                    bar = text;
                    break;
                }
            }
        }
        inPvp = !bar.isEmpty();
        digits(bar, pvpTimer);
    }

    /** The name the island shows: the alias when name protection hides the player's own name. */
    static String shownName(String name, NameProtectValue protect) {
        if (protect == null || protect.ownName().isEmpty() || !protect.ownName().equals(name)) {
            return name;
        }
        return protect.replacement();
    }

    /** {@code time} as the reference's {@code HH:mm}. */
    static void clock(LocalTime time, StringBuilder out) {
        out.setLength(0);
        out.append(time.getHour() / 10).append(time.getHour() % 10).append(':')
            .append(time.getMinute() / 10).append(time.getMinute() % 10);
    }

    /** Whether a boss bar's text names combat, as the reference reads it. */
    static boolean isPvp(String text) {
        return !text.isBlank() && PVP.matcher(text).find();
    }

    /** The digits of {@code text} in order, as the reference's timer. */
    static void digits(String text, StringBuilder out) {
        out.setLength(0);
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= '0' && c <= '9') {
                out.append(c);
            }
        }
    }

    private static void replace(StringBuilder target, String value) {
        if (!value.contentEquals(target)) {
            target.setLength(0);
            target.append(value);
        }
    }

    @Override
    public void refresh(long nowMillis) {
        notices = source == null ? List.of() : source.visible(nowMillis);
    }

    @Override
    public int size() {
        return notices.size();
    }

    @Override
    public Component text(int index) {
        return notices.get(index).text();
    }

    @Override
    public Notice notice(int index) {
        return notices.get(index);
    }

    @Override
    public float appear(int index, long nowMillis) {
        Notice notice = notices.get(index);
        if (nowMillis <= notice.expiresAt()) {
            float t = Math.min(1, (nowMillis - notice.postedAt()) / FADE);
            return 1 - (t - 1) * (t - 1);
        }
        float t = Math.min(1, (nowMillis - notice.expiresAt()) / FADE);
        return 1 - (1 - (t - 1) * (t - 1));
    }

    @Override
    public Component example() {
        return Component.literal(lang == null ? "" : lang.get("hud.notifications.example"));
    }

    @Override
    public boolean hasContent() {
        if (source == null) {
            return false;
        }
        return look.value() == Look.ISLAND || !source.visible(System.currentTimeMillis()).isEmpty();
    }
}
