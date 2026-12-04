package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;

import dev.kuruma.api.client.HitColor;
import dev.kuruma.api.client.HurtOverlay;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.SharedConstants;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

final class HitColorArmorTest {

    private static final int ORIGINAL = 0xFFA67A56;
    private static final int TINTED = 0xFF80B672;

    @BeforeAll
    static void bootstrap() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void usesOnlyTheFlashOnTheSuppliedArmorSnapshot() {
        var target = new ArmorState();
        target.kuruma$hitColor(new ArmorFlash());
        var unrelated = new ArmorState();

        assertEquals(TINTED, HitColorRenderState.tintArmor(LayerType.HUMANOID, target, ORIGINAL));
        assertEquals(TINTED, HitColorRenderState.tintArmor(LayerType.HUMANOID_LEGGINGS, target, ORIGINAL));
        assertEquals(ORIGINAL, HitColorRenderState.tintArmor(LayerType.HUMANOID, unrelated, ORIGINAL));
        assertEquals(ORIGINAL, HitColorRenderState.tintArmor(LayerType.HUMANOID, new Object(), ORIGINAL));
        target.kuruma$hitColor(null);
        assertEquals(ORIGINAL, HitColorRenderState.tintArmor(LayerType.HUMANOID, target, ORIGINAL));
    }

    @Test
    void skipsOtherEquipmentAndInvisibleStates() {
        var state = new ArmorState();
        state.kuruma$hitColor(new ArmorFlash());

        assertEquals(ORIGINAL, HitColorRenderState.tintArmor(LayerType.WINGS, state, ORIGINAL));
        assertEquals(ORIGINAL, HitColorRenderState.tintArmor(LayerType.HORSE_BODY, state, ORIGINAL));
        state.isInvisible = true;
        assertEquals(ORIGINAL, HitColorRenderState.tintArmor(LayerType.HUMANOID, state, ORIGINAL));
        state.isInvisible = false;
        state.isInvisibleToPlayer = true;
        assertEquals(ORIGINAL, HitColorRenderState.tintArmor(LayerType.HUMANOID, state, ORIGINAL));
    }

    @Test
    void armorTintIsOptInForBodyFlashes() {
        var state = new ArmorState();
        state.kuruma$hitColor(argb -> TINTED);

        assertEquals(TINTED, state.kuruma$hitColor().tint(ORIGINAL));
        assertEquals(ORIGINAL, HitColorRenderState.tintArmor(LayerType.HUMANOID, state, ORIGINAL));
    }

    @Test
    void armorTakesTheBodysOverlayOnlyWhileAskedAndVisible() {
        var state = new ArmorState();
        HurtOverlay on = new Flash(true);
        HurtOverlay off = new Flash(false);

        assertEquals(OverlayTexture.NO_OVERLAY, HitColorRenderState.armorOverlay(null, state));
        assertEquals(OverlayTexture.NO_OVERLAY, HitColorRenderState.armorOverlay(off, state));
        assertEquals(OverlayTexture.NO_OVERLAY, HitColorRenderState.armorOverlay(on, new Object()));
        // Not hurt: vanilla's own "no flash" overlay, whatever it is, is what the body gets and the armor gets.
        assertEquals(net.minecraft.client.renderer.entity.LivingEntityRenderer.getOverlayCoords(state, 0.0f),
            HitColorRenderState.armorOverlay(on, state));
        state.hasRedOverlay = true;
        assertEquals(OverlayTexture.pack(OverlayTexture.u(0.0f), OverlayTexture.RED_OVERLAY_V),
            HitColorRenderState.armorOverlay(on, state));
        state.isInvisible = true;
        assertEquals(OverlayTexture.NO_OVERLAY, HitColorRenderState.armorOverlay(on, state));
    }

    private record Flash(boolean armor) implements HurtOverlay {
        @Override
        public int color() {
            return 0xFFFF0000;
        }

        @Override
        public boolean smooth() {
            return false;
        }

        @Override
        public float progress(LivingEntity entity) {
            return 0.0f;
        }
    }

    private static final class ArmorFlash implements HitColor.Flash {
        @Override
        public int tint(int argb) {
            return TINTED;
        }

        @Override
        public int tintArmor(int argb) {
            return tint(argb);
        }
    }

    private static final class ArmorState extends HumanoidRenderState implements HitColorRenderState {
        private HitColor.Flash flash;

        @Override
        public HitColor.Flash kuruma$hitColor() {
            return flash;
        }

        @Override
        public void kuruma$hitColor(HitColor.Flash flash) {
            this.flash = flash;
        }

        @Override
        public float kuruma$hurtProgress() {
            return -1.0f;
        }

        @Override
        public void kuruma$hurtProgress(float progress) {
        }
    }
}
