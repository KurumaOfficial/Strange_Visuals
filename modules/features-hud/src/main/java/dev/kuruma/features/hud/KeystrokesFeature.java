package dev.kuruma.features.hud;

import dev.kuruma.api.anim.Tween;
import dev.kuruma.api.client.KeyPresses;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Style6BlurSetting;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.KeystrokesView;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.IntPredicate;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

/**
 * Keystrokes of style 6's 2.0 reference: W, A, S and D, the mouse buttons with their clicks per second
 * and the space bar, each lit while held. The keys are the player's bindings for moving, attacking,
 * using and jumping, named by the key bound. A click counts when the game receives it with no screen
 * open - clicks in menus, the inventory or chat do not - and stays in the count for a second. Mouse
 * buttons, clicks per second (only with the mouse buttons) and the space bar can each be hidden; the
 * scale is the reference's 0.8..2.0.
 */
public final class KeystrokesFeature extends Feature implements KeystrokesView {

    /** Seconds a key takes to light up and to go dark. */
    static final double PRESS = 0.06;
    static final double RELEASE = 0.18;

    private final BooleanSetting mouse = settings().bool("mousebuttons", true);
    private final Style6BlurSetting style6Blur = new Style6BlurSetting(settings());
    private final BooleanSetting cps = settings().when(mouse::get).bool("cps", true);
    private final BooleanSetting space = settings().bool("space", true);
    private final FloatSetting scale = settings().steppedFloat("scale", 1.0f, 0.8f, 2.0f, 0.1f);

    private final Map<Key, Tween> tweens = new EnumMap<>(Key.class);
    private final float[] pressedNow = new float[Key.values().length];
    private final ClickWindow attackClicks = new ClickWindow();
    private final ClickWindow useClicks = new ClickWindow();
    private final IntPredicate clicks = this::clicked;
    private final String[] labels = new String[Key.values().length];
    private final Object[] labelSources = new Object[Key.values().length];
    private LocalizationService lang;
    private KeyPresses presses;

    public KeystrokesFeature() {
        super("keystrokes", FeatureCategory.HUD);
        for (Key key : Key.values()) {
            tweens.put(key, new Tween(0));
        }
        Arrays.fill(labels, "");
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
        presses = services.require(KeyPresses.class);
        lang = services.require(LocalizationService.class);
        presses.addListener(clicks);
        services.require(Hud.class).show(HudElements.KEYSTROKES, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.KEYSTROKES);
        if (presses != null) {
            presses.removeListener(clicks);
        }
        presses = null;
        attackClicks.clear();
        useClicks.clear();
    }

    /**
     * Counts a press of the button bound to attacking or using; reaches here only with no screen
     * open. Never takes the press away from the game.
     */
    private boolean clicked(int code) {
        Options options = Minecraft.getInstance().options;
        long now = System.currentTimeMillis();
        if (bound(options.keyAttack, code)) {
            attackClicks.add(now);
        }
        if (bound(options.keyUse, code)) {
            useClicks.add(now);
        }
        return false;
    }

    /** Whether {@code code} - a mouse button up to {@link GLFW#GLFW_MOUSE_BUTTON_LAST}, else a key - is the binding's. */
    private static boolean bound(KeyMapping mapping, int code) {
        return code <= GLFW.GLFW_MOUSE_BUTTON_LAST
            ? mapping.matchesMouse(new MouseButtonEvent(0, 0, new MouseButtonInfo(code, 0)))
            : mapping.matches(new KeyEvent(code, 0, 0));
    }

    private static KeyMapping mapping(Options options, Key key) {
        return switch (key) {
            case FORWARD -> options.keyUp;
            case LEFT -> options.keyLeft;
            case BACK -> options.keyDown;
            case RIGHT -> options.keyRight;
            case ATTACK -> options.keyAttack;
            case USE -> options.keyUse;
            case JUMP -> options.keyJump;
        };
    }

    @Override
    public void frame(long nowMillis) {
        Minecraft minecraft = Minecraft.getInstance();
        for (Key key : Key.values()) {
            boolean down = minecraft.screen == null && mapping(minecraft.options, key).isDown();
            Tween tween = tweens.get(key);
            double target = down ? 1 : 0;
            if (tween.target() != target) {
                tween.to(target, down ? PRESS : RELEASE, Tween.OUT_QUAD, nowMillis);
            }
            pressedNow[key.ordinal()] = tween.value(nowMillis);
        }
        attackClicks.trim(nowMillis);
        useClicks.trim(nowMillis);
    }

    @Override
    public float pressed(Key key) {
        return pressedNow[key.ordinal()];
    }

    /**
     * Refreshes the names of the keys: a key's when the component of its binding changes (vanilla keeps
     * one per key), the mouse buttons' when the language does (Kuruma's own text, not the game's);
     * nothing is built while neither changes.
     */
    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        for (Key key : Key.values()) {
            int index = key.ordinal();
            if (key == Key.JUMP) {
                labels[index] = "";
            } else if (key.mouse()) {
                String code = lang.language();
                if (!code.equals(labelSources[index])) {
                    labelSources[index] = code;
                    labels[index] = lang.get(key == Key.ATTACK ? "feature.keystrokes.attack"
                        : "feature.keystrokes.use");
                }
            } else {
                Component name = mapping(minecraft.options, key).getTranslatedKeyMessage();
                if (labelSources[index] != name) {
                    labelSources[index] = name;
                    labels[index] = name.getString();
                }
            }
        }
    }

    @Override
    public String label(Key key) {
        return labels[key.ordinal()];
    }

    @Override
    public boolean mouseButtons() {
        return mouse.get();
    }

    @Override
    public boolean showCps() {
        return mouse.get() && cps.get();
    }

    @Override
    public boolean space() {
        return space.get();
    }

    @Override
    public int cps(Key key) {
        return switch (key) {
            case ATTACK -> attackClicks.count();
            case USE -> useClicks.count();
            default -> 0;
        };
    }

    @Override
    public float scale() {
        return scale.get();
    }

    /** Times of clicks within the last second, oldest first, in a ring that grows when it fills. */
    static final class ClickWindow {

        static final long SPAN = 1000;
        private long[] times = new long[32];
        private int start;
        private int size;

        void add(long now) {
            if (size == times.length) {
                long[] grown = new long[times.length * 2];
                for (int i = 0; i < size; i++) {
                    grown[i] = times[(start + i) % times.length];
                }
                times = grown;
                start = 0;
            }
            times[(start + size) % times.length] = now;
            size++;
        }

        /** Forgets the clicks a second or more before {@code now}. */
        void trim(long now) {
            while (size > 0 && now - times[start] >= SPAN) {
                start = (start + 1) % times.length;
                size--;
            }
        }

        int count() {
            return size;
        }

        void clear() {
            start = 0;
            size = 0;
        }
    }
}
