package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import net.minecraft.client.GuiMessage;
import net.minecraft.util.FormattedCharSequence;
import org.joml.Matrix3x2f;
import org.joml.Vector2f;
import org.junit.jupiter.api.Test;

/** The sixth style's player list and chat timings and curves (ADR-0166). */
final class Style6InterfaceMotionTest {

    private static final long MS = 1_000_000L;

    @Test
    void easesOutQuadratically() {
        assertEquals(0.0, Style6InterfaceMotion.easeOutQuad(0));
        assertEquals(0.75, Style6InterfaceMotion.easeOutQuad(0.5));
        assertEquals(0.4375, Style6InterfaceMotion.easeOutQuad(0.25));
        assertEquals(1.0, Style6InterfaceMotion.easeOutQuad(1));
    }

    @Test
    void growsAndShrinksTheListFromWhereItIsOverTheDuration() {
        Style6InterfaceMotion motion = new Style6InterfaceMotion();
        assertEquals(0f, motion.tab(false, 200, 0));
        assertEquals(0f, motion.tab(true, 200, 1_000 * MS));
        assertEquals(0.75f, motion.tab(true, 200, 1_100 * MS));
        assertEquals((float) (1 - Math.pow(1 - 150 / 200.0, 2)), motion.tab(true, 200, 1_150 * MS));
        assertEquals(1f, motion.tab(true, 200, 1_200 * MS));
        assertEquals(1f, motion.tab(true, 200, 5_000 * MS));
        // Let go: from 1 to 0 over the same time.
        assertEquals(1f, motion.tab(false, 200, 6_000 * MS));
        assertEquals(0.25f, motion.tab(false, 200, 6_100 * MS));
        // Pressed again half way: the list grows from where it is.
        assertEquals(0.25f, motion.tab(true, 200, 6_100 * MS));
        assertEquals((float) (0.25 + 0.75 * 0.75), motion.tab(true, 200, 6_200 * MS));
        assertEquals(1f, motion.tab(true, 200, 6_300 * MS));
    }

    @Test
    void scalesTheListAboutTheTopOfTheCentreLine() {
        Matrix3x2f pose = new Matrix3x2f();
        SmoothInterfaceFeature.transformStyle6Tab(pose, 400, 0.5f);
        Vector2f centreTop = pose.transformPosition(new Vector2f(200, 0));
        assertEquals(200f, centreTop.x);
        assertEquals(0f, centreTop.y);
        Vector2f corner = pose.transformPosition(new Vector2f(0, 40));
        assertEquals(100f, corner.x);
        assertEquals(20f, corner.y);
        Matrix3x2f open = new Matrix3x2f();
        SmoothInterfaceFeature.transformStyle6Tab(open, 400, 1f);
        assertTrue(open.equals(new Matrix3x2f()));
    }

    @Test
    void backsTheCameraOffFromOneToFourBlocksOverOneAndAHalfDurations() {
        Style6InterfaceMotion motion = new Style6InterfaceMotion();
        assertEquals(1f, motion.camera(false, 300, 0));
        assertEquals(1f, motion.camera(true, 300, 1_000 * MS));
        // 450 ms; half way 1 + 3 * (1 - 2^-5).
        assertEquals((float) (1 + 3 * (1 - Math.pow(2, -5))), motion.camera(true, 300, 1_225 * MS));
        assertEquals(4f, motion.camera(true, 300, 1_450 * MS));
        assertEquals(4f, motion.camera(false, 300, 2_000 * MS));
        // Entering again always starts from one block.
        assertEquals(1f, motion.camera(true, 300, 2_010 * MS));
        motion.resetCamera();
        assertEquals(4f, motion.camera(true, 300, 3_000 * MS));
    }

    @Test
    void raisesTheChatFourteenUnitsAndStartsAgainOnEveryLayout() {
        Style6InterfaceMotion motion = new Style6InterfaceMotion();
        assertEquals(0f, motion.chat(0));
        motion.chatOpened(200, 1_000 * MS);
        assertEquals(14f, motion.chat(1_000 * MS));
        assertEquals(3.5f, motion.chat(1_100 * MS));
        assertEquals((float) (14 - 14 * (1 - Math.pow(1 - 0.9, 2))), motion.chat(1_180 * MS));
        assertEquals(0f, motion.chat(1_200 * MS));
        motion.chatOpened(50, 2_000 * MS);
        assertEquals(14f, motion.chat(2_000 * MS));
        assertEquals(0f, motion.chat(2_050 * MS));
        // A zero duration is held at one millisecond, as there.
        motion.chatOpened(0, 3_000 * MS);
        assertEquals(0f, motion.chat(3_001 * MS));
    }

    @Test
    void slidesOnlyTheRecordedLineInFromAWholeChatWidth() {
        Style6InterfaceMotion motion = new Style6InterfaceMotion();
        GuiMessage.Line newest = new GuiMessage.Line(0, FormattedCharSequence.EMPTY, null, true);
        GuiMessage.Line above = new GuiMessage.Line(0, FormattedCharSequence.EMPTY, null, false);
        motion.lineAdded(newest, 320, 200, 1_000 * MS);
        assertEquals(-320, motion.lineOffset(newest, 1_000 * MS));
        assertEquals(-80, motion.lineOffset(newest, 1_100 * MS));
        // -320 + 320 * (1 - 0.95^2) = -288.8, drawn at -288 (towards zero).
        assertEquals(-288, motion.lineOffset(newest, 1_010 * MS));
        assertEquals(0, motion.lineOffset(above, 1_010 * MS));
        assertEquals(0, motion.lineOffset(newest, 1_200 * MS));
        motion.prune(1_200 * MS);
        assertEquals(0, motion.slides());
    }

    @Test
    void keepsAtMostTheChatsLinesSliding() {
        Style6InterfaceMotion motion = new Style6InterfaceMotion();
        GuiMessage.Line first = new GuiMessage.Line(0, FormattedCharSequence.EMPTY, null, true);
        motion.lineAdded(first, 100, 500, 0);
        GuiMessage.Line last = first;
        for (int i = 1; i <= Style6InterfaceMotion.MAX_SLIDES; i++) {
            last = new GuiMessage.Line(i, FormattedCharSequence.EMPTY, null, true);
            motion.lineAdded(last, 100, 500, i * MS);
        }
        assertEquals(Style6InterfaceMotion.MAX_SLIDES, motion.slides());
        assertEquals(0, motion.lineOffset(first, 101 * MS));
        assertTrue(motion.lineOffset(last, 101 * MS) < 0);
    }

    @Test
    @SuppressWarnings("unchecked")
    void offersTheDurationsOnlyForTheSixthStyle() {
        SmoothInterfaceFeature feature = new SmoothInterfaceFeature();
        var variant = (EnumSetting<SmoothInterfaceFeature.Variant>) feature.setting("variant").orElseThrow();
        FloatSetting tab = (FloatSetting) feature.setting("style6tabduration").orElseThrow();
        FloatSetting chat = (FloatSetting) feature.setting("style6chatduration").orElseThrow();
        assertSame(SmoothInterfaceFeature.Variant.STYLE2, variant.value());
        assertEquals(200f, tab.get());
        assertEquals(50f, tab.min());
        assertEquals(500f, tab.max());
        assertEquals(200f, chat.get());
        assertEquals(50f, chat.min());
        assertEquals(500f, chat.max());
        assertTrue(!tab.isVisible() && !chat.isVisible());
        assertTrue(feature.setting("tabspeed").orElseThrow().isVisible());
        variant.set(SmoothInterfaceFeature.Variant.STYLE6);
        assertTrue(tab.isVisible() && chat.isVisible());
        assertTrue(!feature.setting("tabspeed").orElseThrow().isVisible());
        assertTrue(!feature.setting("chatspeed").orElseThrow().isVisible());
        tab.set(237);
        assertEquals(240f, tab.get());
    }
}
