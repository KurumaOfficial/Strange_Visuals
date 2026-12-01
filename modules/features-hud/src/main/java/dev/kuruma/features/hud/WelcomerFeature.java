package dev.kuruma.features.hud;

import dev.kuruma.api.anim.Tween;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.NameProtectValue;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.BannerView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.time.LocalTime;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;

/**
 * A greeting when the player joins a world or a server (ADR-0230): the time of day's word and the
 * player's name (the alias while Name Protect is on), with the server's name under it. The notice
 * fades in, stays for a few seconds and fades out; it shows once for each connection.
 */
public final class WelcomerFeature extends Feature implements BannerView {

    static final double SHOW = 0.3;
    static final double HIDE = 0.6;

    private final FloatSetting seconds = settings().steppedFloat("seconds", 5.0f, 2.0f, 10.0f, 0.5f);
    private final BooleanSetting server = settings().bool("server", true);

    private final Tween shown = new Tween(0);
    private LocalizationService lang;
    private Overrides overrides;
    private ClientPacketListener lastConnection;
    private long visibleUntil;
    /** The time runs from the first frame that draws the greeting, so a slow first frame cannot use it up unseen. */
    private boolean startPending;
    private boolean visible;
    private boolean pending;
    private String title = "";
    private String detail = "";
    private float appear;

    public WelcomerFeature() {
        super("welcomer", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        lang = services.require(LocalizationService.class);
        overrides = services.get(Overrides.class).orElse(null);
        // A connection that is already up is not greeted: the greeting is for joining.
        lastConnection = Minecraft.getInstance().getConnection();
        visible = false;
        pending = false;
        shown.set(0);
        services.require(Hud.class).show(HudElements.WELCOMER, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.WELCOMER);
        visible = false;
        appear = 0;
        shown.set(0);
    }

    /** The language key of the greeting for {@code time}: morning from 5, day from 12, evening from 18, night from 23. */
    static String greetingKey(LocalTime time) {
        int hour = time.getHour();
        if (hour >= 5 && hour < 12) {
            return "feature.welcomer.morning";
        }
        if (hour >= 12 && hour < 18) {
            return "feature.welcomer.day";
        }
        if (hour >= 18 && hour < 23) {
            return "feature.welcomer.evening";
        }
        return "feature.welcomer.night";
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientPacketListener connection = minecraft.getConnection();
        if (connection != lastConnection) {
            lastConnection = connection;
            // The player object arrives a little after the connection: greet once it is there.
            pending = connection != null;
        }
        if (pending && minecraft.player != null) {
            pending = false;
            greet(minecraft);
        }
        if (visible && !startPending && System.currentTimeMillis() > visibleUntil) {
            visible = false;
        }
    }

    private void greet(Minecraft minecraft) {
        NameProtectValue protect = overrides == null ? null : overrides.get(OverrideSlots.NAME_PROTECT);
        String name = NotificationsFeature.shownName(minecraft.player.getGameProfile().name(), protect);
        title = lang.get(greetingKey(LocalTime.now())) + " " + name;
        var current = minecraft.getCurrentServer();
        detail = server.get() && current != null ? current.name : "";
        visible = true;
        startPending = true;
    }

    @Override
    public void frame(long nowMillis) {
        if (startPending && visible) {
            startPending = false;
            visibleUntil = nowMillis + (long) (seconds.get() * 1000);
        }
        double target = visible ? 1 : 0;
        if (shown.target() != target) {
            shown.to(target, visible ? SHOW : HIDE, Tween.OUT_QUART, nowMillis);
        }
        appear = shown.value(nowMillis);
    }

    /** Drawn while the notice is due and while it fades out; {@link #frame} keeps the fade, so it must be asked for first. */
    @Override
    public boolean hasContent() {
        return visible || appear > 0;
    }

    @Override
    public float appear() {
        return appear;
    }

    @Override
    public String title() {
        return title;
    }

    @Override
    public String detail() {
        return detail;
    }

    @Override
    public float danger() {
        return 0;
    }
}
