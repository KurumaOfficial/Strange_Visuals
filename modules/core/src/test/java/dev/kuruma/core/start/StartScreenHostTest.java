package dev.kuruma.core.start;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.api.start.StartScreenStyle;
import dev.kuruma.api.setting.SelectOption;
import dev.kuruma.api.start.StartScreens;
import dev.kuruma.api.start.StartStatus;
import dev.kuruma.core.client.OverrideRegistry;
import dev.kuruma.core.service.DefaultServiceRegistry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** The start screen choice: vanilla by default, saved and read back, the switch back, and the leave guard. */
class StartScreenHostTest {

    private final List<String> calls = new ArrayList<>();
    private final Overrides overrides = new OverrideRegistry();
    private StartScreenHost host;
    private int saves;

    @BeforeEach
    void setUp() {
        DefaultServiceRegistry services = new DefaultServiceRegistry();
        services.register(Overrides.class, overrides);
        host = new StartScreenHost(services, new StartScreenHost.ScreenSurface() {
            @Override
            public void show(Screen screen) {
                calls.add("show");
            }

            @Override
            public void showTitle() {
                calls.add("title");
            }

            @Override
            public void leave(Screen from) {
                calls.add("leave");
            }

            @Override
            public void confirmLeave(Screen from, Runnable leave) {
                calls.add("vanilla question");
            }
        });
        host.listen(() -> saves++);
        host.register(new Style("style6"));
        host.register(new Style("style7"));
    }

    @Test
    void vanillaIsTheDefaultAndListedFirst() {
        assertEquals(StartScreens.VANILLA, host.selectedId());
        assertEquals(List.of("vanilla", "style6", "style7"), host.options().stream().map(option -> option.id()).toList());
        assertNull(host.titleScreen());
        assertNull(host.pauseScreen());
    }

    @Test
    void aHostOfABuildTakesOnlyTheStylesItOffersAndReadsNoOtherChoice() {
        StartScreenHost restricted = new StartScreenHost(new DefaultServiceRegistry(), new StartScreenHost.ScreenSurface() {
            @Override
            public void show(Screen screen) {
            }

            @Override
            public void showTitle() {
            }

            @Override
            public void leave(Screen from) {
            }

            @Override
            public void confirmLeave(Screen from, Runnable leave) {
            }
        }, dev.kuruma.core.style.StyleFilter.only(List.of("style7")));
        restricted.register(new Style("style6"));
        restricted.register(new Style("style7"));

        assertEquals(List.of("vanilla", "style7"), restricted.options().stream().map(option -> option.id()).toList());
        restricted.select("style6");
        assertEquals(StartScreens.VANILLA, restricted.selectedId());
        // an old config that chose a style the build does not offer
        restricted.read(JsonParser.parseString("{\"selected\":\"style6\",\"last\":\"style6\"}").getAsJsonObject());
        assertEquals(StartScreens.VANILLA, restricted.selectedId());
        assertEquals("style.start.style7.name", restricted.restorableNameKey(), "the way back leads to an offered style");
    }

    @Test
    void thePreferredStyleIsTheChoiceUntilThePlayerMakesOne() {
        host.preferDefault("style5");
        assertEquals(StartScreens.VANILLA, host.selectedId(), "a style that is not installed changes nothing");
        host.preferDefault("style6");
        assertEquals("style6", host.selectedId());
        host.read(JsonParser.parseString("{}").getAsJsonObject());
        assertEquals("style6", host.selectedId(), "no saved choice keeps the preferred one");
        host.read(JsonParser.parseString("{\"selected\":\"vanilla\"}").getAsJsonObject());
        assertEquals(StartScreens.VANILLA, host.selectedId(), "a saved choice wins");
        host.read(JsonParser.parseString("{\"selected\":\"style9\"}").getAsJsonObject());
        assertEquals("style6", host.selectedId(), "a saved style that is gone falls back to the preferred one");
    }

    @Test
    void anUnknownStyleIsRefused() {
        host.select("style9");
        assertEquals(StartScreens.VANILLA, host.selectedId());
        assertEquals(0, saves);
        assertThrows(IllegalArgumentException.class, () -> host.register(new Style("style6")));
        assertThrows(IllegalArgumentException.class, () -> host.register(new Style("vanilla")));
    }

    @Test
    void theChoiceAndBackgroundsAreSavedAndRead() {
        List<String> heard = new ArrayList<>();
        host.addListener(heard::add);
        host.select("style7");
        host.chooseBackground("style6", "fire");
        assertEquals(List.of("style7"), heard);
        assertEquals(2, saves);
        JsonObject block = new JsonObject();
        host.write(block);
        assertEquals(JsonParser.parseString("{\"selected\":\"style7\",\"last\":\"style7\",\"backgrounds\":{\"style6\":\"fire\"}}"), block);
        host.read(JsonParser.parseString("{\"selected\":\"style6\",\"backgrounds\":{\"style6\":\"calma\"}}").getAsJsonObject());
        assertEquals("style6", host.selectedId());
        assertEquals("calma", host.background("style6", "cherry"));
        assertEquals("cherry", host.background("style7", "cherry"));
        host.read(JsonParser.parseString("{\"selected\":\"style9\"}").getAsJsonObject());
        assertEquals(StartScreens.VANILLA, host.selectedId());
    }

    @Test
    void vanillaAndBackSwitchTheChoiceAndShowTheTitle() {
        host.select("style7");
        host.useVanilla();
        assertEquals(StartScreens.VANILLA, host.selectedId());
        assertEquals("style.start.style7.name", host.restorableNameKey());
        host.restore();
        assertEquals("style7", host.selectedId());
        assertEquals(List.of("title", "title"), calls);
    }

    @Test
    void leavingAsksOnlyWhileTheGuardHolds() {
        host.leave(null);
        overrides.set(OverrideSlots.LEAVE_GUARD, () -> false);
        host.leave(null);
        overrides.set(OverrideSlots.LEAVE_GUARD, () -> true);
        host.leave(null);
        host.select("style6");
        host.leave(null);
        // These test styles have no question of their own (null), as style 7 has none: vanilla's is asked.
        assertEquals(List.of("leave", "leave", "vanilla question", "vanilla question"), calls);
    }

    @Test
    void aLostConnectionStaysVanillasUnlessTheStyleBuildsItsOwn() {
        assertNull(host.disconnectScreen(null, null, true, () -> { }, null), "vanilla's choice");
        host.select("style6");
        assertNull(host.disconnectScreen(null, null, true, () -> { }, null), "a style that gives none");
        host.register(new Broken());
        host.select("broken");
        assertNull(host.disconnectScreen(null, null, false, () -> { }, null), "a style that fails is logged, vanilla's is shown");
    }

    @Test
    void aStyleWithoutABackdropOrLoadingScreenLeavesBothToVanilla() {
        host.select("style6");
        assertFalse(host.paintsBackdrop(null));
        assertFalse(host.paintsLoading());
        host.renderPanorama(null, null, 1, 1, 0);
        host.renderLoading(null, 1, 1, 0, 0, 1, 1, false);
        host.select(StartScreens.VANILLA);
        assertFalse(host.paintsBackdrop(null));
        assertFalse(host.paintsLoading());
    }

    @Test
    void theChosenStylePaintsTheBackdropAndLoadingScreenAndOnlyWhileChosen() {
        List<String> drawn = new ArrayList<>();
        host.register(new Painter("style2", drawn, false));
        host.select("style2");
        assertTrue(host.paintsBackdrop(null));
        assertTrue(host.paintsLoading());
        host.renderPanorama(null, null, 10, 20, 0.5f);
        host.renderDarkening(null, null, 0, 0, 10, 20);
        host.renderLoading(null, 10, 20, 0.25f, 7, 0.5f, 0.75f, true);
        assertEquals(List.of("panorama 10x20", "darkening 10x20", "loading 0.25 0.5 0.75 true"), drawn);
        host.select("style6");
        assertFalse(host.paintsBackdrop(null));
        assertFalse(host.paintsLoading());
    }

    @Test
    void aStyleThatFailsWhileDrawingIsLeftToVanillaFromThenOn() {
        List<String> drawn = new ArrayList<>();
        host.register(new Painter("style2", drawn, true));
        host.select("style2");
        assertTrue(host.paintsBackdrop(null));
        host.renderPanorama(null, null, 10, 20, 0);
        assertFalse(host.paintsBackdrop(null));
        assertFalse(host.paintsLoading());
        host.renderLoading(null, 10, 20, 0, 0, 1, 1, false);
        assertEquals(List.of(), drawn);
        host.select(StartScreens.VANILLA);
        host.select("style2");
        assertTrue(host.paintsBackdrop(null), "chosen again, the style is given another try");
        assertTrue(host.paintsLoading());
    }

    @Test
    void aStyleThatOffersNoBackgroundsHasNoChoice() {
        assertEquals(List.of(), host.backgroundOptions());
        assertEquals("", host.backgroundId());
        host.select("style6");
        assertEquals(List.of(), host.backgroundOptions());
        assertEquals("", host.backgroundId());
        host.selectBackground("fire");
        assertEquals("", host.backgroundId(), "a style with no backgrounds refuses one");
    }

    @Test
    void theBackgroundsAreTheChosenStylesAndTheChoiceIsKeptAndHeard() {
        List<String> drawn = new ArrayList<>();
        host.register(new Painter("style2", drawn, false));
        List<String> heard = new ArrayList<>();
        host.addBackgroundListener(() -> heard.add(host.backgroundId()));
        host.select("style2");
        assertEquals(List.of("one", "two"), host.backgroundOptions().stream().map(SelectOption::id).toList());
        assertEquals("one", host.backgroundId(), "the style's own default before any choice");
        host.selectBackground("two");
        assertEquals("two", host.backgroundId());
        assertEquals("two", host.background("style2", "one"));
        host.selectBackground("three");
        assertEquals("two", host.backgroundId(), "a background the style does not offer changes nothing");
        host.select("style6");
        host.select("style2");
        assertEquals("two", host.backgroundId(), "the choice is kept per style");
        assertEquals(List.of("one", "two", "", "two"), heard);
        assertTrue(saves > 0);
    }

    @Test
    void theStatusScreenAndTheBlurFollowTheChosenStyle() {
        List<String> drawn = new ArrayList<>();
        host.register(new Painter("style2", drawn, false));
        assertFalse(host.paintsStatus(null));
        assertTrue(host.blursBackdrop(null), "vanilla's blur stays unless a style turns it off");
        host.select("style2");
        assertTrue(host.paintsStatus(null));
        assertFalse(host.blursBackdrop(null));
        host.renderStatus(null, 10, 20, new StartStatus(null, null, -1.0F, 5L), 0.5f);
        assertEquals(List.of("status 10x20 -1.0 5"), drawn);
        host.select("style6");
        assertFalse(host.paintsStatus(null));
        assertTrue(host.blursBackdrop(null));
    }

    private record Painter(String id, List<String> drawn, boolean fails) implements StartScreenStyle {
        @Override
        public String nameKey() {
            return "style.start." + id + ".name";
        }

        @Override
        public Screen titleScreen(StartScreenContext context) {
            return null;
        }

        @Override
        public Screen pauseScreen(StartScreenContext context) {
            return null;
        }

        @Override
        public Screen leaveScreen(StartScreenContext context, Screen back, Runnable leave) {
            return null;
        }

        @Override
        public boolean paintsBackdrop(Screen screen) {
            return true;
        }

        @Override
        public void renderPanorama(net.minecraft.client.gui.GuiGraphics graphics, Screen screen, int width, int height,
                                   float partialTick) {
            if (fails) {
                throw new IllegalStateException("no panorama");
            }
            drawn.add("panorama " + width + "x" + height);
        }

        @Override
        public void renderDarkening(net.minecraft.client.gui.GuiGraphics graphics, Screen screen, int x, int y, int width,
                                    int height) {
            drawn.add("darkening " + width + "x" + height);
        }

        @Override
        public boolean blursBackdrop(Screen screen) {
            return false;
        }

        @Override
        public boolean paintsStatus(Screen screen) {
            return true;
        }

        @Override
        public void renderStatus(net.minecraft.client.gui.GuiGraphics graphics, int width, int height, StartStatus status,
                                 float partialTick) {
            drawn.add("status " + width + "x" + height + " " + status.progress() + " " + status.millis());
        }

        @Override
        public List<SelectOption> backgroundOptions() {
            return List.of(new SelectOption("one", "bg.one"), new SelectOption("two", "bg.two"));
        }

        @Override
        public String defaultBackground() {
            return "one";
        }

        @Override
        public boolean paintsLoading() {
            return true;
        }

        @Override
        public void renderLoading(net.minecraft.client.gui.GuiGraphics graphics, int width, int height, float progress,
                                  long millis, float alpha, float backgroundAlpha, boolean reloading) {
            drawn.add("loading " + progress + " " + alpha + " " + backgroundAlpha + " " + reloading);
        }
    }

    @Test
    void theOtherScreensStayVanillasWithoutAStyleOrAScreen() {
        assertNull(host.replacement(null), "no screen");
        host.select("style6");
        assertNull(host.replacement(null), "no screen, a style chosen");
    }

    private record Broken() implements StartScreenStyle {
        @Override
        public String id() {
            return "broken";
        }

        @Override
        public String nameKey() {
            return "style.start.broken.name";
        }

        @Override
        public Screen titleScreen(StartScreenContext context) {
            return null;
        }

        @Override
        public Screen pauseScreen(StartScreenContext context) {
            return null;
        }

        @Override
        public Screen leaveScreen(StartScreenContext context, Screen back, Runnable leave) {
            return null;
        }

        @Override
        public Screen disconnectScreen(StartScreenContext context, net.minecraft.network.chat.Component title,
                                       net.minecraft.network.chat.Component reason, boolean toServerList, Runnable back,
                                       Runnable reconnect) {
            throw new IllegalStateException("broken on purpose");
        }
    }

    private record Style(String id) implements StartScreenStyle {
        @Override
        public String nameKey() {
            return "style.start." + id + ".name";
        }

        @Override
        public Screen titleScreen(StartScreenContext context) {
            return null;
        }

        @Override
        public Screen pauseScreen(StartScreenContext context) {
            return null;
        }

        @Override
        public Screen leaveScreen(StartScreenContext context, Screen back, Runnable leave) {
            return null;
        }
    }
}
