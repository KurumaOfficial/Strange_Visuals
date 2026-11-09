package dev.kuruma.features.client.fakeplayer;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;

/**
 * Client-side training dummy player.
 *
 * <p>It renders through the vanilla player renderer, cannot push or be pushed, and ignores
 * projectiles. Damage is applied by the owning feature from the attack callback.</p>
 */
final class FakePlayerEntity extends RemotePlayer {
    FakePlayerEntity(ClientLevel level, GameProfile profile) {
        super(level, profile);
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public void push(double x, double y, double z) {
    }

    @Override
    public boolean canBeHitByProjectile() {
        return false;
    }
}
