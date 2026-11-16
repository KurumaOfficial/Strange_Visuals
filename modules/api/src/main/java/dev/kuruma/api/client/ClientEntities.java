package dev.kuruma.api.client;

import net.minecraft.world.entity.Entity;

/** Marks on entities the client makes itself. */
public final class ClientEntities {

    /** The tag the fake player carries (FakePlayer), so effects can tell it from real ones. */
    public static final String FAKE_PLAYER_TAG = "kuruma_fake_player";

    private ClientEntities() {
    }

    /** Whether {@code entity} is the client's fake player. */
    public static boolean fakePlayer(Entity entity) {
        return entity != null && entity.getTags().contains(FAKE_PLAYER_TAG);
    }
}
