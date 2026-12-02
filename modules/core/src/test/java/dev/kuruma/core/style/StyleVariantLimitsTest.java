package dev.kuruma.core.style;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonPrimitive;
import dev.kuruma.api.client.DesignPreset;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.StyleVariants;
import dev.kuruma.core.config.SettingCodec;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/** The designs a build offers are the styles it offers (ADR-0378). */
class StyleVariantLimitsTest {

    private enum Look { PLAIN, STYLE1, STYLE4 }

    private static final class Surfaces extends Feature {
        private final EnumSetting<DesignPreset> gui = settings().enumValue("guidesign", DesignPreset.class, DesignPreset.NATIVE)
            .styleVariants(StyleVariants.GUI, DesignPreset::styleId);
        private final EnumSetting<DesignPreset> hud = settings().enumValue("huddesign", DesignPreset.class, DesignPreset.NATIVE)
            .styleVariants(StyleVariants.HUD, DesignPreset::styleId);
        /** An effect variant: its constants say "as in style N" but are not an interface style. */
        private final EnumSetting<Look> effect = settings().enumValue("effect", Look.class, Look.PLAIN);

        private Surfaces() {
            super("surfaces", FeatureCategory.CLIENT);
        }
    }

    private static List<DesignPreset> all() {
        return List.of(DesignPreset.values());
    }

    @Test
    void anUnrestrictedBuildLeavesEveryDesignAlone() {
        Surfaces feature = new Surfaces();
        assertEquals(0, StyleVariantLimits.apply(List.of(feature), StylePolicy.unrestricted()));
        assertEquals(all(), feature.gui.options());
        assertEquals(all(), feature.hud.options());
        assertSame(feature.gui.options(), feature.gui.options(), "no copy on every read");
        feature.gui.set(DesignPreset.STYLE4);
        assertEquals(DesignPreset.STYLE4, feature.gui.value());
    }

    @Test
    void aRestrictedBuildOffersTheDesignsOfItsStylesOnEachSurface() {
        Surfaces feature = new Surfaces();
        assertEquals(2, StyleVariantLimits.apply(List.of(feature),
            StylePolicy.of(List.of("style3", "style6"), List.of("style6"), null)));

        assertEquals(List.of(DesignPreset.NATIVE, DesignPreset.STYLE6), feature.gui.options(), "style 3 has no design of its own");
        assertEquals(List.of(DesignPreset.NATIVE, DesignPreset.STYLE6), feature.hud.options());

        StylePolicy mixed = StylePolicy.of(List.of("style2_new", "style4"), List.of("style1", "style9"), null);
        Surfaces other = new Surfaces();
        StyleVariantLimits.apply(List.of(other), mixed);
        assertEquals(List.of(DesignPreset.NATIVE, DesignPreset.STYLE2, DesignPreset.STYLE4), other.gui.options(),
            "a layout of style 2 offers the palette of style 2");
        assertEquals(List.of(DesignPreset.NATIVE, DesignPreset.STYLE1, DesignPreset.STYLE9), other.hud.options());
    }

    @Test
    void aSurfaceWithoutARestrictionKeepsItsDesigns() {
        Surfaces feature = new Surfaces();
        StyleVariantLimits.apply(List.of(feature), StylePolicy.of(List.of("style6"), null, null));
        assertEquals(List.of(DesignPreset.NATIVE, DesignPreset.STYLE6), feature.gui.options());
        assertEquals(all(), feature.hud.options());
    }

    @Test
    void aDisallowedDesignCannotBeSet() {
        Surfaces feature = new Surfaces();
        StyleVariantLimits.apply(List.of(feature), StylePolicy.of(List.of("style6"), List.of("style6"), null));
        List<DesignPreset> heard = new ArrayList<>();
        feature.gui.addListener(heard::add);

        feature.gui.set(DesignPreset.STYLE4);
        assertEquals(DesignPreset.NATIVE, feature.gui.value());
        assertTrue(heard.isEmpty(), "a refused value is not announced");
        feature.gui.set(DesignPreset.STYLE6);
        assertEquals(DesignPreset.STYLE6, feature.gui.value());
        assertEquals(List.of(DesignPreset.STYLE6), heard);
        assertFalse(feature.gui.isAllowed(DesignPreset.STYLE9));
    }

    @Test
    void aDisallowedDesignFromAConfigFallsBackToTheSurfacesOwnDesignAndNeedsRewriting() {
        Surfaces feature = new Surfaces();
        StyleVariantLimits.apply(List.of(feature), StylePolicy.of(List.of("style6"), List.of("style6"), null));

        assertEquals(SettingCodec.Result.REPAIRED, SettingCodec.decode(feature.gui, new JsonPrimitive("STYLE4")));
        assertEquals(DesignPreset.NATIVE, feature.gui.value());
        assertEquals(SettingCodec.Result.APPLIED, SettingCodec.decode(feature.gui, new JsonPrimitive("STYLE6")));
        assertEquals(DesignPreset.STYLE6, feature.gui.value());
        assertEquals(SettingCodec.Result.REPAIRED, SettingCodec.decode(feature.gui, new JsonPrimitive("STYLE9")));
        assertEquals(DesignPreset.NATIVE, feature.gui.value(), "the fallback replaces what was held");
        assertEquals(SettingCodec.Result.REJECTED, SettingCodec.decode(feature.gui, new JsonPrimitive("NOT_A_DESIGN")));
        assertEquals(DesignPreset.NATIVE, feature.gui.value());
    }

    @Test
    void aValueHeldWhenTheLimitIsInstalledIsReplaced() {
        Surfaces feature = new Surfaces();
        feature.gui.set(DesignPreset.STYLE4);
        List<DesignPreset> heard = new ArrayList<>();
        feature.gui.addListener(heard::add);

        feature.gui.limitStyles(style -> style.equals("style6"));
        assertEquals(DesignPreset.NATIVE, feature.gui.value());
        assertEquals(List.of(DesignPreset.NATIVE), heard);
    }

    @Test
    void anEffectVariantNamedAfterAStyleIsNotLimited() {
        Surfaces feature = new Surfaces();
        StyleVariantLimits.apply(List.of(feature), StylePolicy.of(List.of("style6"), List.of("style6"), List.of("style6")));
        assertEquals(List.of(Look.values()), feature.effect.options());
        assertTrue(feature.effect.isAllowed(Look.STYLE4));
        assertEquals(null, feature.effect.styleSurface());
        feature.effect.set(Look.STYLE4);
        assertEquals(Look.STYLE4, feature.effect.value());
        assertThrows(IllegalStateException.class, () -> feature.effect.limitStyles(style -> true));
    }

    private enum Pick { ONE, TWO }

    private static final class Picky extends Feature {
        private final EnumSetting<Pick> pick = settings().enumValue("pick", Pick.class, Pick.ONE)
            .styleVariants(StyleVariants.START, constant -> constant == Pick.ONE ? "style1" : "style2");

        private Picky() {
            super("picky", FeatureCategory.CLIENT);
        }
    }

    @Test
    void whenTheDefaultIsNotAllowedTheFirstAllowedOptionIsTheFallbackAndTheValue() {
        Picky feature = new Picky();
        StyleVariantLimits.apply(List.of(feature), StylePolicy.of(null, null, List.of("style2")));
        assertEquals(List.of(Pick.TWO), feature.pick.options());
        assertEquals(Pick.TWO, feature.pick.fallback());
        assertEquals(Pick.TWO, feature.pick.value(), "the default of an unoffered style is not kept");
        assertEquals(SettingCodec.Result.REPAIRED, SettingCodec.decode(feature.pick, new JsonPrimitive("ONE")));
        assertEquals(Pick.TWO, feature.pick.value());
    }

    @Test
    void theDesignsNameTheirStyles() {
        assertEquals(null, DesignPreset.NATIVE.styleId());
        assertEquals("style1", DesignPreset.STYLE1.styleId());
        assertEquals("style9", DesignPreset.STYLE9.styleId());
    }
}
