package dev.kuruma.hud.style2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.hud.ArmorView;
import dev.kuruma.api.hud.HudBox;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/** The settings of the pool that these layouts first left out and now read (ADR-0333, ADR-0334, ADR-0335). */
final class ParityDebtTest {

    @BeforeAll
    static void boot() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    private record Armor(boolean rightHanded) implements ArmorView {
        @Override public ItemStack stack(int index) { return ItemStack.EMPTY; }
        @Override public boolean styledHotbar() { return true; }
    }

    @Test
    void theArmourStartsOnTheSideOfTheMainHandAndTheOtherHandMirrorsIt() {
        var renderer = new ArmorRenderer(null);
        var right = new HudBox();
        right.size(80, 22);
        renderer.start(new Armor(true), right, 480, 270);
        var left = new HudBox();
        left.size(80, 22);
        renderer.start(new Armor(false), left, 480, 270);

        assertTrue(right.startsAt());
        assertTrue(right.startLeft() > 240, "right of the hotbar's middle");
        assertTrue(left.startLeft() + 80 < 240, "left of it");
        assertEquals(480, right.startLeft() + 80 + left.startLeft());
        assertEquals(248, right.startTop(), "standing on the bottom of the screen like the hotbar");
        assertEquals(right.startTop(), left.startTop());
    }

    @Test
    void anEndingEffectsTimeBlinksAndOthersKeepTheirBrightness() {
        for (long now = 0; now < 2000; now += 37) {
            assertEquals(1, PotionsRenderer.blink(false, now));
        }
        float low = 1;
        float high = 0;
        for (long now = 0; now < 2000; now += 10) {
            float kept = PotionsRenderer.blink(true, now);
            low = Math.min(low, kept);
            high = Math.max(high, kept);
        }
        assertEquals(0.4f, low, 0.01f);
        assertEquals(1f, high, 0.01f);
        assertEquals(1f, PotionsRenderer.blink(true, 0), 1e-6f, "starts at full brightness");
        assertEquals(PotionsRenderer.blink(true, 0), PotionsRenderer.blink(true, 500), 1e-4f, "two waves a second");
    }

    @Test
    void aCooldownCardWritesTheNameOnlyWhenTheSettingGivesOneAndThereIsRoom() {
        java.util.function.ToDoubleFunction<String> width = text -> text.length() * 2.0;
        assertEquals("", CooldownsRenderer.shownName("", 40, width), "setting off: nothing is written");
        assertEquals("", CooldownsRenderer.shownName(null, 40, width));
        assertEquals("Ender Pearl", CooldownsRenderer.shownName("Ender Pearl", 40, width));
        assertEquals("", CooldownsRenderer.shownName("Ender Pearl", 8, width), "no room, no name");
    }

    @Test
    void aLongCooldownNameIsCutWithDotsToTheRoom() {
        java.util.function.ToDoubleFunction<String> width = text -> text.length() * 2.0;
        String cut = CooldownsRenderer.shownName("Enchanted Golden Apple", 30, width);
        assertTrue(cut.endsWith("..."));
        assertTrue(width.applyAsDouble(cut) <= 30);
        assertFalse(cut.equals("Enchanted Golden Apple"));
    }
}
