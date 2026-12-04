package dev.kuruma.features.client;

import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.StringSetting;
import dev.kuruma.features.client.presence.IpcConnector;
import dev.kuruma.features.client.presence.IpcEndpoints;
import dev.kuruma.features.client.presence.PresenceApplication;
import dev.kuruma.features.client.presence.PresenceArt;
import dev.kuruma.features.client.presence.PresenceDriver;
import dev.kuruma.features.client.presence.PresenceState;
import dev.kuruma.features.client.presence.PresenceWorker;
import dev.kuruma.features.client.presence.ReconnectBackoff;
import dev.kuruma.features.client.presence.SeasonChoice;
import java.time.LocalDate;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Rich Presence of the chat application (ADR-0420..0422): "in the menu", "in singleplayer" or "on a
 * server", the time since the state began, and a picture and a line that change by frame through the
 * season. The connection and every wait are on a thread of their own ({@link PresenceWorker}); this class
 * only reads the state once per tick. Off, it does nothing at all; with no application id built in or
 * entered it is on in the menu but never connects.
 */
public final class DiscordPresenceFeature extends Feature implements PresenceDriver.Options {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/discordrpc");
    /** The application drops updates faster than about one in four seconds (five in twenty). */
    private static final long MIN_GAP_MILLIS = 4_000;

    private final EnumSetting<SeasonChoice> season = settings().enumValue("season", SeasonChoice.class, SeasonChoice.AUTO);
    private final BooleanSetting animation = settings().bool("animation", true);
    private final IntSetting interval = settings().integer("interval", 20,
        PresenceArt.MIN_INTERVAL_SECONDS, PresenceArt.MAX_INTERVAL_SECONDS);
    private final BooleanSetting hideAddress = settings().bool("hideaddress", true);
    private final BooleanSetting showTime = settings().bool("showtime", true);
    private final StringSetting applicationId = settings().string("appid", "", 24);

    private final Consumer<Object> changed = value -> {
        PresenceDriver current = this.driver;
        if (current != null) {
            current.markDirty();
        }
    };
    private final Consumer<String> idChanged = value -> {
        if (this.lang != null) {
            stopPresence();
            startPresence();
        }
    };
    private final Runnable languageChanged = () -> changed.accept(null);

    private final String builtInId;
    private final IpcConnector connector;
    private LocalizationService lang;
    private PresenceWorker worker;
    private PresenceDriver driver;

    public DiscordPresenceFeature() {
        this(PresenceApplication.BUILT_IN_ID, IpcEndpoints.forThisMachine());
    }

    /** For tests: an application id and a connector of their own. */
    DiscordPresenceFeature(String builtInId, IpcConnector connector) {
        super("discordrpc", FeatureCategory.CLIENT);
        this.builtInId = builtInId;
        this.connector = connector;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        lang = services.require(LocalizationService.class);
        season.addListener(changed);
        animation.addListener(changed);
        interval.addListener(changed);
        hideAddress.addListener(changed);
        showTime.addListener(changed);
        applicationId.addListener(idChanged);
        lang.addListener(languageChanged);
        startPresence();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        season.removeListener(changed);
        animation.removeListener(changed);
        interval.removeListener(changed);
        hideAddress.removeListener(changed);
        showTime.removeListener(changed);
        applicationId.removeListener(idChanged);
        if (lang != null) {
            lang.removeListener(languageChanged);
        }
        stopPresence();
        lang = null;
    }

    @Override
    public void onTick(ServiceRegistry services) {
        PresenceDriver current = driver;
        if (current == null) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            current.tick(PresenceState.MENU, null);
        } else if (minecraft.isLocalServer()) {
            current.tick(PresenceState.SINGLEPLAYER, null);
        } else {
            ServerData server = minecraft.getCurrentServer();
            current.tick(PresenceState.SERVER, server == null ? null : server.ip);
        }
    }

    private void startPresence() {
        String id = PresenceApplication.resolve(applicationId.value(), builtInId);
        if (id.isEmpty()) {
            LOGGER.info("no application id is set: the presence stays idle");
            return;
        }
        LocalizationService texts = lang;
        PresenceWorker started = new PresenceWorker(connector, id, ProcessHandle.current().pid(),
            ReconnectBackoff.STANDARD, MIN_GAP_MILLIS);
        driver = new PresenceDriver(this, texts::get, started::submit, System::currentTimeMillis, LocalDate::now);
        worker = started;
        started.start();
    }

    private void stopPresence() {
        PresenceWorker running = worker;
        driver = null;
        worker = null;
        if (running != null) {
            running.stop();
        }
    }

    @Override
    public SeasonChoice season() {
        return season.value();
    }

    @Override
    public boolean animated() {
        return animation.get();
    }

    @Override
    public int intervalSeconds() {
        return interval.get();
    }

    @Override
    public boolean showAddress() {
        return !hideAddress.get();
    }

    @Override
    public boolean showTime() {
        return showTime.get();
    }
}
