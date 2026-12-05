package dev.kuruma.features.hud;

import dev.kuruma.api.anim.Tween;
import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.client.MediaPlayback;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.MusicView;
import dev.kuruma.api.hud.Style6BlurSetting;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import java.util.function.IntPredicate;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.lwjgl.glfw.GLFW;

/**
 * The music card (ADR-0461): what the computer plays - title, artist, the time and the cover art - from the computer's
 * media controls. Layouts whose reference has its own player draw it from {@link MusicView} (ADR-0466); the rest keep
 * their info card.
 *
 * <p>Keys toggle playback and skip tracks. The service reads the media controls only while this feature is on; the frame
 * reads one volatile record and rebuilds its two strings only when the track or the shown second changes.
 */
public final class MusicFeature extends Feature implements MusicView {

    static final int TITLE_LIMIT = 32;
    static final int ARTIST_LIMIT = 24;
    static final int PLAYER_TITLE_LIMIT = 48;

    private final Style6BlurSetting style6Blur = new Style6BlurSetting(settings());
    private final BooleanSetting whilePaused = settings().bool("whilepaused", true);
    private final BooleanSetting showCover = settings().bool("cover", true);
    private final BooleanSetting showTime = settings().bool("time", true);
    private final BooleanSetting expanded = settings().bool("expanded", true);
    private final BooleanSetting notePrefix = settings().bool("noteprefix", false);
    private final FloatSetting cardScale = settings().steppedFloat("cardscale", 1.0f, 0.8f, 2.0f, 0.1f);
    private final KeyBindSetting toggleKey = settings().keyBind("togglekey", KeyBindSetting.UNBOUND);
    private final KeyBindSetting nextKey = settings().keyBind("nextkey", KeyBindSetting.UNBOUND);
    private final KeyBindSetting previousKey = settings().keyBind("previouskey", KeyBindSetting.UNBOUND);
    private final IntPredicate keyListener = this::keyPressed;
    private final Tween shown = new Tween(0);
    private MediaPlayback media;
    private KeyPresses keys;
    private String nothing = "";
    private String unsupported = "";
    private MediaPlayback.Track builtFor;
    private long builtSecond = -1;
    private boolean builtTime;
    private String value = "";
    private String detail = "";
    private String title = "";
    private String artist = "";
    private String line = "";
    private String elapsed = "0:00";
    private String length = "";
    private String remaining = "";
    private float progress;
    private boolean playing;
    private float appear;
    /** Made on first draw, not when the class loads, so tests need no game bootstrap. */
    private ItemStack disc;

    public MusicFeature() {
        super("music", FeatureCategory.HUD);
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        style6Blur.install(services);
    }

    @Override
    public boolean style6Blur() {
        return style6Blur.get();
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        media = services.get(MediaPlayback.class).orElse(null);
        services.get(LocalizationService.class).ifPresent(lang -> {
            nothing = lang.get("feature.music.nothing");
            unsupported = lang.get("feature.music.unsupported");
        });
        if (media != null) {
            media.acquire();
        }
        keys = services.get(KeyPresses.class).orElse(null);
        if (keys != null) {
            keys.addListener(keyListener);
        }
        builtFor = null;
        appear = 0;
        shown.set(0);
        services.get(Hud.class).ifPresent(hud -> hud.show(HudElements.MUSIC, this));
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.get(Hud.class).ifPresent(hud -> hud.hide(HudElements.MUSIC));
        if (keys != null) {
            keys.removeListener(keyListener);
        }
        keys = null;
        if (media != null) {
            media.release();
        }
        media = null;
    }

    private boolean keyPressed(int code) {
        if (media == null || code == GLFW.GLFW_KEY_UNKNOWN) {
            return false;
        }
        MediaPlayback.Command command = code == toggleKey.get() ? MediaPlayback.Command.TOGGLE
            : code == nextKey.get() ? MediaPlayback.Command.NEXT
            : code == previousKey.get() ? MediaPlayback.Command.PREVIOUS : null;
        if (command == null) {
            return false;
        }
        media.command(command);
        return true;
    }

    private MediaPlayback.Track track() {
        return media == null ? MediaPlayback.Track.NONE : media.track();
    }

    private boolean live(MediaPlayback.Track track) {
        return track.present() && (track.playing() || whilePaused.get());
    }

    @Override
    public void frame(long nowMillis) {
        MediaPlayback.Track track = track();
        double target = live(track) ? 1 : 0;
        if (shown.target() != target) {
            shown.to(target, target > 0 ? 0.2 : 0.35, Tween.OUT_QUART, nowMillis);
        }
        appear = shown.value(nowMillis);
        long now = System.nanoTime();
        rebuild(track, now);
        if (track.present()) {
            playing = track.playing();
            progress = track.duration() > 0 ? Math.min(1, track.positionAt(now) / (float) track.duration()) : 0;
        }
    }

    /** Rebuilds the two lines when the track, or the second shown, changed; otherwise keeps the old strings. */
    private void rebuild(MediaPlayback.Track track, long nowNanos) {
        boolean time = showTime.get();
        long second = track.present() ? track.positionAt(nowNanos) / 1000 : -1;
        if (track == builtFor && second == builtSecond && time == builtTime) {
            return;
        }
        boolean sameTrack = builtFor != null && track.present() && builtFor.present()
            && track.title().equals(builtFor.title()) && track.artist().equals(builtFor.artist());
        builtFor = track;
        builtSecond = second;
        builtTime = time;
        if (!track.present()) {
            // Keep the last lines while the card fades out; the editor shows a placeholder.
            if (value.isEmpty()) {
                value = media != null && !media.supported() ? unsupported : nothing;
                title = value;
                line = value;
            }
            return;
        }
        if (!sameTrack || value.isEmpty()) {
            value = clip(track.title().isEmpty() ? nothing : track.title(), TITLE_LIMIT);
            title = clip(track.title().isEmpty() ? nothing : track.title(), PLAYER_TITLE_LIMIT);
            artist = clip(track.artist(), PLAYER_TITLE_LIMIT);
            line = artist.isEmpty() ? title : artist + " - " + title;
        }
        length = track.duration() > 0 ? clock(track.duration()) : "";
        long millis = second * 1000;
        elapsed = clock(millis);
        remaining = track.duration() > 0 ? "-" + clock(track.duration() - millis) : "";
        String shortArtist = clip(track.artist(), ARTIST_LIMIT);
        detail = time ? join(shortArtist, elapsed + (track.duration() > 0 ? " / " + length : "")) : shortArtist;
    }

    private static String join(String artist, String time) {
        return artist.isEmpty() ? time : artist + " · " + time;
    }

    /** {@code m:ss}, or {@code h:mm:ss} from an hour. */
    static String clock(long millis) {
        long total = Math.max(0, millis) / 1000;
        long hours = total / 3600;
        long minutes = total / 60 % 60;
        long seconds = total % 60;
        String tail = (seconds < 10 ? ":0" : ":") + seconds;
        return hours > 0 ? hours + (minutes < 10 ? ":0" : ":") + minutes + tail : minutes + tail;
    }

    /** Cuts {@code text} to {@code limit} code points with an ellipsis. */
    static String clip(String text, int limit) {
        String stripped = text.strip();
        if (stripped.codePointCount(0, stripped.length()) <= limit) {
            return stripped;
        }
        return stripped.substring(0, stripped.offsetByCodePoints(0, limit - 1)).stripTrailing() + "…";
    }

    @Override
    public boolean hasContent() {
        return live(track()) || appear > 0;
    }

    @Override
    public float appear() {
        return appear;
    }

    @Override
    public ItemStack icon() {
        if (disc == null) {
            disc = new ItemStack(Items.MUSIC_DISC_CAT);
        }
        return disc;
    }

    @Override
    public Identifier picture() {
        return showCover.get() && media != null ? media.cover() : null;
    }

    @Override
    public String value() {
        return value;
    }

    @Override
    public String detail() {
        return detail;
    }

    @Override
    public float danger() {
        return 0;
    }

    @Override
    public String title() {
        return title;
    }

    @Override
    public String artist() {
        return artist;
    }

    @Override
    public String line() {
        return line;
    }

    @Override
    public String elapsed() {
        return elapsed;
    }

    @Override
    public String length() {
        return length;
    }

    @Override
    public String remaining() {
        return remaining;
    }

    @Override
    public float progress() {
        return progress;
    }

    @Override
    public boolean playing() {
        return playing;
    }

    @Override
    public boolean expanded() {
        return expanded.get();
    }

    @Override
    public boolean notePrefix() {
        return notePrefix.get();
    }

    @Override
    public float scale() {
        return cardScale.get();
    }
}
