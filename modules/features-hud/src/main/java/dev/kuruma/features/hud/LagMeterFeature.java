package dev.kuruma.features.hud;

import dev.kuruma.api.anim.Tween;
import dev.kuruma.api.client.ServerTicks;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.BannerView;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.Locale;
import net.minecraft.client.Minecraft;

/**
 * A warning that the server has stopped answering (ADR-0230): once the server's time update, which it
 * sends every second, is later than the threshold, a notice with the seconds since it counts up and
 * reddens, and it fades out when the server answers again. It reads the same time updates the TPS
 * reading is measured from, and nothing about other players. On a single-player world it stays
 * silent unless asked, because the game's own server stops while the pause screen is open.
 */
public final class LagMeterFeature extends Feature implements BannerView {

    static final double SHOW = 0.2;
    static final double HIDE = 0.4;
    /** The silence at which the notice is fully red. */
    static final float FULL_DANGER_SECONDS = 10;

    private final FloatSetting threshold = settings().steppedFloat("threshold", 2.0f, 1.0f, 10.0f, 0.5f);
    private final BooleanSetting singleplayer = settings().bool("singleplayer", false);

    private final Tween shown = new Tween(0);
    private LocalizationService lang;
    private ServerTicks serverTicks;
    private boolean lagging;
    private String detail = "";
    private float danger;
    private float appear;

    public LagMeterFeature() {
        super("lagmeter", FeatureCategory.HUD);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        lang = services.require(LocalizationService.class);
        serverTicks = services.require(ServerTicks.class);
        lagging = false;
        shown.set(0);
        services.require(Hud.class).show(HudElements.LAG_METER, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.LAG_METER);
        lagging = false;
        appear = 0;
        shown.set(0);
    }

    /** Whether a silence of {@code silentMillis} is a lag worth a notice, with the threshold in seconds. */
    static boolean isLag(long silentMillis, float thresholdSeconds) {
        return silentMillis > thresholdSeconds * 1000f;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        long silent = serverTicks.millisSinceUpdate();
        boolean watch = minecraft.player != null && minecraft.getConnection() != null
            && (!minecraft.isLocalServer() || singleplayer.get());
        lagging = watch && isLag(silent, threshold.get());
        if (lagging) {
            detail = String.format(Locale.ROOT, "%.1f s", silent / 1000f);
            danger = Math.clamp(silent / 1000f / FULL_DANGER_SECONDS, 0f, 1f);
        }
    }

    @Override
    public void frame(long nowMillis) {
        double target = lagging ? 1 : 0;
        if (shown.target() != target) {
            shown.to(target, lagging ? SHOW : HIDE, Tween.OUT_QUART, nowMillis);
        }
        appear = shown.value(nowMillis);
    }

    /** Drawn while the notice is due and while it fades out; {@link #frame} keeps the fade, so it must be asked for first. */
    @Override
    public boolean hasContent() {
        return lagging || appear > 0;
    }

    @Override
    public float appear() {
        return appear;
    }

    @Override
    public String title() {
        return lang.get("feature.lagmeter.notice");
    }

    @Override
    public String detail() {
        return detail;
    }

    @Override
    public float danger() {
        return danger;
    }
}
