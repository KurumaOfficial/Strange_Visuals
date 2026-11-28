package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.HudIconStyle;
import dev.kuruma.api.hud.TimeBarMode;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** The 2.0 card flags (ADR-0250): read by the feature's view, and left as the layouts drew before by default. */
final class CardFlagsTest {

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }


    private static HudIconStyle icons() {
        return null;
    }

    @Test
    void potionsKeepTheirNamesAndTheLayoutsOwnBarsByDefault() {
        PotionsFeature potions = new PotionsFeature(icons());
        assertTrue(potions.showNames());
        assertEquals(TimeBarMode.STYLE, potions.timeBar());
        ((BooleanSetting) potions.setting("effectnames").orElseThrow()).set(false);
        assertFalse(potions.showNames());
        @SuppressWarnings("unchecked")
        var bar = (EnumSetting<TimeBarMode>) potions.setting("timebar").orElseThrow();
        bar.set(TimeBarMode.SHOWN);
        assertEquals(TimeBarMode.SHOWN, potions.timeBar());
    }

    @Test
    void cooldownsKeepTheirNamesAndTheLayoutsOwnBarsByDefault() {
        CooldownsFeature cooldowns = new CooldownsFeature(icons());
        assertTrue(cooldowns.showNames());
        assertEquals(TimeBarMode.STYLE, cooldowns.timeBar());
        ((BooleanSetting) cooldowns.setting("itemnames").orElseThrow()).set(false);
        assertFalse(cooldowns.showNames());
        @SuppressWarnings("unchecked")
        var bar = (EnumSetting<TimeBarMode>) cooldowns.setting("timebar").orElseThrow();
        bar.set(TimeBarMode.HIDDEN);
        assertEquals(TimeBarMode.HIDDEN, cooldowns.timeBar());
    }

    @Test
    void armorStandsInARowOnItsPlateByDefault() {
        ArmorFeature armor = new ArmorFeature(null);
        assertFalse(armor.vertical());
        assertTrue(armor.background());
        ((BooleanSetting) armor.setting("vertical").orElseThrow()).set(true);
        ((BooleanSetting) armor.setting("background").orElseThrow()).set(false);
        assertTrue(armor.vertical());
        assertFalse(armor.background());
    }

    @Test
    void targetHudShowsItsEquipmentAndUseCircleByDefault() {
        TargetHudFeature target = new TargetHudFeature();
        assertTrue(target.showEquipment());
        assertTrue(target.showUseProgress());
        ((BooleanSetting) target.setting("showequipment").orElseThrow()).set(false);
        ((BooleanSetting) target.setting("showuseprogress").orElseThrow()).set(false);
        assertFalse(target.showEquipment());
        assertFalse(target.showUseProgress());
    }

    @Test
    void aTimeBarIsDrawnWhenShownOrWhenTheLayoutHasOneAndNotWhenHidden() {
        assertTrue(TimeBarMode.STYLE.on(true));
        assertFalse(TimeBarMode.STYLE.on(false));
        assertTrue(TimeBarMode.SHOWN.on(false));
        assertFalse(TimeBarMode.HIDDEN.on(true));
    }
}
