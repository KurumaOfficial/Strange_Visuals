package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import dev.kuruma.features.visuals.ShoulderParrotFeature.Feathers;
import dev.kuruma.features.visuals.ShoulderParrotFeature.Shoulder;
import net.minecraft.SharedConstants;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.entity.animal.parrot.Parrot;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

final class ShoulderParrotFeatureTest {

    @BeforeAll
    static void loadItems() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void placesTheChosenBirdOnTheFreeShoulderAndPreservesExistingBirds() {
        var avatar = new AvatarRenderState();
        avatar.parrotOnRightShoulder = Parrot.Variant.GRAY;
        ShoulderParrotFeature.placeOnFreeShoulder(avatar, Shoulder.RIGHT, Feathers.YELLOW_BLUE);
        assertEquals(Parrot.Variant.GRAY, avatar.parrotOnRightShoulder);
        assertNull(avatar.parrotOnLeftShoulder);

        ShoulderParrotFeature.placeOnFreeShoulder(avatar, Shoulder.LEFT, Feathers.RED_BLUE);
        assertEquals(Parrot.Variant.RED_BLUE, avatar.parrotOnLeftShoulder);
        assertEquals(Parrot.Variant.GRAY, avatar.parrotOnRightShoulder);
    }
}
