package dev.kuruma.features.visuals.graffiti;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

/**
 * The graffiti one has put on blocks, kept by this client only. A face holds one graffiti, a new
 * one replaces it; at most {@link #MAX} are kept, the oldest giving way; each lasts
 * {@link #LIFETIME_MILLIS}.
 */
public final class Decals {

    public static final int MAX = 16;
    public static final long LIFETIME_MILLIS = 90_000;

    /**
     * One graffiti on a face. {@code up} is the image's top on a floor or ceiling, the way the
     * player faced; null on a wall, where the top is up.
     */
    public record Decal(String world, BlockPos block, Direction face, Direction up, GraffitiLibrary.Entry entry,
                        long placedAt) {
    }

    private final List<Decal> decals = new ArrayList<>();

    public List<Decal> all() {
        return decals;
    }

    public void place(Decal decal) {
        decals.removeIf(old -> old.world().equals(decal.world()) && old.block().equals(decal.block())
            && old.face() == decal.face());
        decals.add(decal);
        while (decals.size() > MAX) {
            decals.removeFirst();
        }
    }

    /** Drops the expired ones and those whose block in {@code world} is {@code gone}. */
    public void prune(long now, String world, java.util.function.Predicate<BlockPos> gone) {
        decals.removeIf(decal -> now - decal.placedAt() > LIFETIME_MILLIS
            || decal.world().equals(world) && gone.test(decal.block()));
    }

    public void clear() {
        decals.clear();
    }
}
