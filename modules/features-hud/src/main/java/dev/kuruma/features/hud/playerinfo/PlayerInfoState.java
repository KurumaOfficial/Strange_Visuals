package dev.kuruma.features.hud.playerinfo;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

import java.util.List;
import java.util.Locale;

/**
 * Mutable PlayerInfo state, refreshed once per client tick.
 *
 * <p>BPS uses the player's per-tick position delta times 20, TPS eases towards the shared server
 * estimate, and XYZ keeps the last block position. Text values are cached so the render loop never
 * formats strings.</p>
 */
final class PlayerInfoState {
    private static final String TEXTURE_ROOT = "textures/hud/playerinfo/";
    private static final float MAX_TPS = 20.0f;

    private final PlayerInfoValue bps = new PlayerInfoValue(
        PlayerInfoComponent.BPS,
        Identifier.fromNamespaceAndPath("kuruma_features_hud", TEXTURE_ROOT + "bps.png")
    );
    private final PlayerInfoValue tps = new PlayerInfoValue(
        PlayerInfoComponent.TPS,
        Identifier.fromNamespaceAndPath("kuruma_features_hud", TEXTURE_ROOT + "tps.png")
    );
    private final PlayerInfoValue xyz = new PlayerInfoValue(
        PlayerInfoComponent.XYZ,
        Identifier.fromNamespaceAndPath("kuruma_features_hud", TEXTURE_ROOT + "xyz.png")
    );
    private final List<PlayerInfoValue> values = List.of(bps, tps, xyz);

    private float smoothedTps = MAX_TPS;
    private BlockPos lastPosition = BlockPos.ZERO;

    List<PlayerInfoValue> values() {
        return values;
    }

    void tick(Player player, float serverTps, boolean showIcons) {
        if (player == null) {
            bps.text(format(0.0) + " BPS", showIcons);
        } else {
            double dx = player.getX() - player.xOld;
            double dy = player.getY() - player.yOld;
            double dz = player.getZ() - player.zOld;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            bps.text(format(distance * 20.0) + " BPS", showIcons);
            lastPosition = player.blockPosition();
            xyz.text(
                lastPosition.getX() + ", " + lastPosition.getY() + ", " + lastPosition.getZ(),
                showIcons
            );
        }
        smoothedTps += (Math.max(0.0f, Math.min(MAX_TPS, serverTps)) - smoothedTps) * 0.5f;
        tps.text(format(smoothedTps) + " TPS", showIcons);
    }

    void reset() {
        bps.reset();
        tps.reset();
        xyz.reset();
        smoothedTps = MAX_TPS;
        lastPosition = BlockPos.ZERO;
    }

    private static String format(double value) {
        return String.format(Locale.ROOT, "%.1f", value);
    }
}
