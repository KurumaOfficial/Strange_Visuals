package dev.kuruma.core.start;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.kuruma.api.client.ConfigSection;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.api.start.StartScreenStyle;
import dev.kuruma.api.start.StartScreens;
import dev.kuruma.api.start.StartStatus;
import dev.kuruma.core.style.StyleFilter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.CreditsAndAttributionScreen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.LanguageSelectScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The chosen start screens (ADR-0170): the installed styles, the player's choice among them and
 * vanilla's, the background chosen in each style and the leave guard. The choice and the
 * backgrounds are saved in the {@value #SECTION_KEY} block of the client config.
 *
 * <p>A style that fails to build a screen is logged with its stack trace and vanilla's screen is
 * shown in its place for that open; the next open tries the style again. A style that fails while drawing
 * a backdrop, the loading screen or a status screen is logged once and left to vanilla's for those, until
 * the player chooses it again.
 */
public final class StartScreenHost implements StartScreens, StartScreenContext, ConfigSection {

    static final String SECTION_KEY = "startScreens";
    static final String SELECTED_KEY = "selected";
    static final String LAST_KEY = "last";
    static final String BACKGROUNDS_KEY = "backgrounds";
    private static final Pattern ID = Pattern.compile("[a-z][a-z0-9_]*");
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/start");

    private final ServiceRegistry services;
    private final ScreenSurface surface;
    private final StyleFilter filter;
    private final Map<String, StartScreenStyle> styles = new LinkedHashMap<>();
    private final Map<String, String> backgrounds = new LinkedHashMap<>();
    private final Set<String> faulty = new HashSet<>();
    private final List<Consumer<String>> listeners = new CopyOnWriteArrayList<>();
    private final List<Runnable> backgroundListeners = new CopyOnWriteArrayList<>();
    private String selected = VANILLA;
    private String preferred = VANILLA;
    private String last = "";
    private Runnable changed = () -> { };

    public StartScreenHost(ServiceRegistry services, ScreenSurface surface) {
        this(services, surface, StyleFilter.all());
    }

    /** @param filter the start screen styles the build offers (ADR-0366); any other style is not registered */
    public StartScreenHost(ServiceRegistry services, ScreenSurface surface, StyleFilter filter) {
        this.services = Objects.requireNonNull(services, "services");
        this.surface = Objects.requireNonNull(surface, "surface");
        this.filter = Objects.requireNonNull(filter, "filter");
    }

    /**
     * Adds an installed style; a second style with the same id, or the reserved id, is refused. A style the build
     * does not offer is left out with a note in the log.
     */
    public void register(StartScreenStyle style) {
        String id = style.id();
        if (!VANILLA.equals(id) && !filter.allows(id)) {
            LOGGER.info("The start screen style '{}' is not part of this build and is not registered", id);
            return;
        }
        if (!ID.matcher(id).matches() || VANILLA.equals(id)) {
            throw new IllegalArgumentException("Start screen style id '" + id + "' is not allowed");
        }
        if (styles.putIfAbsent(id, style) != null) {
            throw new IllegalArgumentException("Start screen style '" + id + "' is registered twice");
        }
    }

    /**
     * Makes {@code id} the choice of a player who has made none (ADR-0485), when that style is installed; otherwise
     * vanilla's screens stay the default.
     */
    public void preferDefault(String id) {
        if (styles.containsKey(id)) {
            preferred = id;
            selected = id;
            last = id;
        }
    }

    /** Selects the style a player who has made no choice gets ({@link #preferDefault}). */
    public void selectPreferred() {
        select(preferred);
    }

    /** How many styles are installed. */
    public int size() {
        return styles.size();
    }

    // --- choice ----------------------------------------------------------------------------------

    @Override
    public List<SelectOption> options() {
        List<SelectOption> options = new ArrayList<>(styles.size() + 1);
        options.add(new SelectOption(VANILLA, "startscreen.vanilla"));
        for (StartScreenStyle style : styles.values()) {
            options.add(new SelectOption(style.id(), style.nameKey()));
        }
        return List.copyOf(options);
    }

    @Override
    public String selectedId() {
        return selected;
    }

    @Override
    public void select(String id) {
        if (!VANILLA.equals(id) && !styles.containsKey(id)) {
            LOGGER.warn("Start screen style '{}' is not installed; the choice stays '{}'", id, selected);
            return;
        }
        if (id.equals(selected)) {
            return;
        }
        selected = id;
        faulty.remove(id);
        if (!VANILLA.equals(id)) {
            last = id;
        }
        changed.run();
        for (Consumer<String> listener : listeners) {
            try {
                listener.accept(id);
            } catch (RuntimeException e) {
                LOGGER.error("Listener failed on start screen change to '{}'", id, e);
            }
        }
        notifyBackground();
    }

    private void notifyBackground() {
        for (Runnable listener : backgroundListeners) {
            try {
                listener.run();
            } catch (RuntimeException e) {
                LOGGER.error("Listener failed on start screen background change", e);
            }
        }
    }

    @Override
    public void addListener(Consumer<String> listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    private StartScreenStyle active() {
        return styles.get(selected);
    }

    // --- screens ---------------------------------------------------------------------------------

    @Override
    public Screen titleScreen() {
        StartScreenStyle style = active();
        if (style == null) {
            return null;
        }
        try {
            return style.titleScreen(this);
        } catch (RuntimeException e) {
            LOGGER.error("Start screen style '{}' failed to build its main menu; vanilla's is shown", style.id(), e);
            return null;
        }
    }

    @Override
    public Screen pauseScreen() {
        StartScreenStyle style = active();
        if (style == null) {
            return null;
        }
        try {
            return style.pauseScreen(this);
        } catch (RuntimeException e) {
            LOGGER.error("Start screen style '{}' failed to build its pause menu; vanilla's is shown", style.id(), e);
            return null;
        }
    }

    // --- backdrop and loading screen (ADR-0232) ---------------------------------------------------

    /**
     * The style whose backdrop, loading screen or status screen failed to draw: it is logged once and left to vanilla
     * after, until it is chosen again.
     */
    private void fault(StartScreenStyle style, RuntimeException e) {
        if (faulty.add(style.id())) {
            LOGGER.error("Start screen style '{}' failed to draw its backdrop, loading or status screen; vanilla's are used until it is chosen again",
                style.id(), e);
        }
    }

    private StartScreenStyle drawing() {
        StartScreenStyle style = active();
        return style == null || faulty.contains(style.id()) ? null : style;
    }

    @Override
    public boolean paintsBackdrop(Screen screen) {
        StartScreenStyle style = drawing();
        return style != null && style.paintsBackdrop(screen);
    }

    @Override
    public void renderPanorama(GuiGraphics graphics, Screen screen, int width, int height, float partialTick) {
        StartScreenStyle style = drawing();
        if (style != null) {
            try {
                style.renderPanorama(graphics, screen, width, height, partialTick);
            } catch (RuntimeException e) {
                fault(style, e);
            }
        }
    }

    @Override
    public void renderDarkening(GuiGraphics graphics, Screen screen, int x, int y, int width, int height) {
        StartScreenStyle style = drawing();
        if (style != null) {
            try {
                style.renderDarkening(graphics, screen, x, y, width, height);
            } catch (RuntimeException e) {
                fault(style, e);
            }
        }
    }

    @Override
    public boolean paintsLoading() {
        StartScreenStyle style = drawing();
        return style != null && style.paintsLoading();
    }

    @Override
    public void renderLoading(GuiGraphics graphics, int width, int height, float progress, long millis, float alpha,
                              float backgroundAlpha, boolean reloading) {
        StartScreenStyle style = drawing();
        if (style != null) {
            try {
                style.renderLoading(graphics, width, height, progress, millis, alpha, backgroundAlpha, reloading);
            } catch (RuntimeException e) {
                fault(style, e);
            }
        }
    }

    @Override
    public boolean blursBackdrop(Screen screen) {
        StartScreenStyle style = drawing();
        return style == null || style.blursBackdrop(screen);
    }

    @Override
    public boolean paintsStatus(Screen screen) {
        StartScreenStyle style = drawing();
        return style != null && style.paintsStatus(screen);
    }

    @Override
    public void renderStatus(GuiGraphics graphics, int width, int height, StartStatus status, float partialTick) {
        StartScreenStyle style = drawing();
        if (style != null) {
            try {
                style.renderStatus(graphics, width, height, status, partialTick);
            } catch (RuntimeException e) {
                fault(style, e);
            }
        }
    }

    @Override
    public List<SelectOption> backgroundOptions() {
        StartScreenStyle style = active();
        return style == null ? List.of() : style.backgroundOptions();
    }

    @Override
    public String backgroundId() {
        StartScreenStyle style = active();
        if (style == null || style.backgroundOptions().isEmpty()) {
            return "";
        }
        return background(style.id(), style.defaultBackground());
    }

    @Override
    public void selectBackground(String id) {
        StartScreenStyle style = active();
        if (style == null || style.backgroundOptions().stream().noneMatch(option -> option.id().equals(id))) {
            LOGGER.warn("Start screen background '{}' is not offered by the chosen style; the choice stays '{}'", id,
                backgroundId());
            return;
        }
        String before = backgroundId();
        chooseBackground(style.id(), id);
        if (!id.equals(before)) {
            notifyBackground();
        }
    }

    @Override
    public void addBackgroundListener(Runnable listener) {
        backgroundListeners.add(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public Screen disconnectScreen(Component title, Component reason, boolean toServerList, Runnable back, Runnable reconnect) {
        StartScreenStyle style = active();
        if (style == null) {
            return null;
        }
        try {
            return style.disconnectScreen(this, title, reason, toServerList, back, reconnect);
        } catch (RuntimeException e) {
            LOGGER.error("Start screen style '{}' failed to build its disconnect screen; vanilla's is shown", style.id(), e);
            return null;
        }
    }

    @Override
    public Screen replacement(Screen screen) {
        StartScreenStyle style = active();
        if (style == null || screen == null) {
            return null;
        }
        try {
            if (screen instanceof ConnectScreen) {
                return style.connectScreen(this, screen);
            }
            if (screen instanceof LevelLoadingScreen) {
                return style.loadingScreen(this, screen);
            }
            if (screen instanceof JoinMultiplayerScreen) {
                return style.serverListScreen(this, screen);
            }
            if (screen instanceof OptionsScreen) {
                return style.settingsScreen(this, screen);
            }
            if (screen instanceof PackSelectionScreen && isResourcePackTitle(screen)) {
                return style.packsScreen(this, screen);
            }
            if (screen instanceof KeyBindsScreen) {
                return style.keybindsScreen(this, screen);
            }
            if (screen instanceof LanguageSelectScreen) {
                return style.languageScreen(this, screen);
            }
            if (screen instanceof CreditsAndAttributionScreen) {
                return style.creditsScreen(this, screen);
            }
        } catch (RuntimeException e) {
            LOGGER.error("Start screen style '{}' failed to build its screen for {}; vanilla's is shown", style.id(),
                screen.getClass().getSimpleName(), e);
        }
        return null;
    }

    /** The resource pack list and the data pack list of world creation are one class; only the first has this title. */
    private static boolean isResourcePackTitle(Screen screen) {
        return screen.getTitle().getContents() instanceof TranslatableContents translatable
            && "resourcePack.title".equals(translatable.getKey());
    }

    @Override
    public String restorableNameKey() {
        StartScreenStyle style = restorable();
        return style == null ? null : style.nameKey();
    }

    private StartScreenStyle restorable() {
        StartScreenStyle style = styles.get(last);
        if (style == null && !styles.isEmpty()) {
            style = styles.values().iterator().next();
        }
        return style;
    }

    @Override
    public void restore() {
        StartScreenStyle style = restorable();
        if (style == null) {
            return;
        }
        select(style.id());
        surface.showTitle();
    }

    @Override
    public void useVanilla() {
        select(VANILLA);
        surface.showTitle();
    }

    // --- leaving ---------------------------------------------------------------------------------

    @Override
    public void leave(Screen from) {
        BooleanSupplier guard = services.require(Overrides.class).get(OverrideSlots.LEAVE_GUARD);
        if (guard == null || !guard.getAsBoolean()) {
            surface.leave(from);
            return;
        }
        Runnable leave = () -> surface.leave(from);
        StartScreenStyle style = active();
        if (style != null) {
            try {
                Screen question = style.leaveScreen(this, from, leave);
                if (question != null) {
                    surface.show(question);
                    return;
                }
            } catch (RuntimeException e) {
                LOGGER.error("Start screen style '{}' failed to build its leave screen; vanilla's question is shown",
                    style.id(), e);
            }
        }
        surface.confirmLeave(from, leave);
    }

    // --- context ---------------------------------------------------------------------------------

    @Override
    public ServiceRegistry services() {
        return services;
    }

    @Override
    public String background(String styleId, String fallback) {
        return backgrounds.getOrDefault(styleId, fallback);
    }

    @Override
    public void chooseBackground(String styleId, String backgroundId) {
        if (!ID.matcher(backgroundId).matches()) {
            throw new IllegalArgumentException("Background id '" + backgroundId + "' is not allowed");
        }
        if (!backgroundId.equals(backgrounds.put(styleId, backgroundId))) {
            changed.run();
        }
    }

    // --- config ----------------------------------------------------------------------------------

    @Override
    public String key() {
        return SECTION_KEY;
    }

    @Override
    public void read(JsonObject stored) {
        String id = string(stored, SELECTED_KEY);
        selected = id != null && (VANILLA.equals(id) || styles.containsKey(id)) ? id : preferred;
        if (id != null && !id.equals(selected)) {
            LOGGER.warn("Saved start screen style '{}' is not installed; '{}' is used", id, selected);
        }
        String previous = string(stored, LAST_KEY);
        last = previous == null ? "" : previous;
        backgrounds.clear();
        if (stored.get(BACKGROUNDS_KEY) instanceof JsonObject saved) {
            for (Map.Entry<String, JsonElement> entry : saved.entrySet()) {
                if (entry.getValue().isJsonPrimitive() && entry.getValue().getAsJsonPrimitive().isString()
                    && ID.matcher(entry.getValue().getAsString()).matches()) {
                    backgrounds.put(entry.getKey(), entry.getValue().getAsString());
                }
            }
        }
    }

    private static String string(JsonObject object, String key) {
        JsonElement value = object.get(key);
        return value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isString() ? value.getAsString() : null;
    }

    @Override
    public void write(JsonObject block) {
        block.addProperty(SELECTED_KEY, selected);
        block.addProperty(LAST_KEY, last);
        JsonObject saved = new JsonObject();
        backgrounds.forEach(saved::addProperty);
        block.add(BACKGROUNDS_KEY, saved);
    }

    @Override
    public void listen(Runnable changed) {
        this.changed = Objects.requireNonNull(changed, "changed");
    }

    /** What the host does to the game: shows screens and leaves the world. */
    public interface ScreenSurface {

        void show(Screen screen);

        /** Shows the title screen, through the start screen choice. */
        void showTitle();

        /** Leaves the world from {@code from} as vanilla's pause menu does. */
        void leave(Screen from);

        /** Asks with vanilla's question whether to leave; {@code leave} runs on yes, {@code from} returns on no. */
        void confirmLeave(Screen from, Runnable leave);
    }
}
