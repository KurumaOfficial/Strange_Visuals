package dev.kuruma.features.visuals.graffiti;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.junit.jupiter.api.Test;

final class GraffitiTest {

    @Test
    void shipsEveryGraffitiWithItsFramesAndDelays() {
        GraffitiLibrary library = GraffitiLibrary.load();
        assertEquals(21, library.entries().size());
        GraffitiLibrary.Entry w = library.entries().getFirst();
        assertEquals("w", w.key());
        assertEquals(126.0f / 90.0f, w.aspect(), 1.0e-6f);
        GraffitiLibrary.Entry still = library.entries().get(1);
        assertEquals(0, still.frame(123_456));
        for (GraffitiLibrary.Entry entry : library.entries()) {
            assertTrue(entry.aspect() > 0.3f && entry.aspect() < 3.0f, entry.key());
        }
    }

    @Test
    void framesFollowTheirDelaysAndRepeat() {
        var entry = new GraffitiLibrary.Entry("x", 3, new int[] {100, 50, 30}, 1.0f);
        assertEquals(0, entry.frame(99));
        assertEquals(1, entry.frame(100));
        assertEquals(2, entry.frame(179));
        assertEquals(0, entry.frame(180));
    }

    @Test
    void aFaceHoldsOneGraffitiAndTheOldestGiveWay() {
        var entry = new GraffitiLibrary.Entry("x", 1, new int[0], 1.0f);
        Decals decals = new Decals();
        BlockPos block = new BlockPos(1, 2, 3);
        decals.place(new Decals.Decal("a", block, Direction.UP, Direction.NORTH, entry, 0));
        decals.place(new Decals.Decal("a", block, Direction.UP, Direction.EAST, entry, 5));
        decals.place(new Decals.Decal("b", block, Direction.UP, Direction.EAST, entry, 6));
        assertEquals(2, decals.all().size());
        assertEquals(Direction.EAST, decals.all().getFirst().up());
        for (int i = 0; i < 20; i++) {
            decals.place(new Decals.Decal("a", new BlockPos(i, 0, 0), Direction.NORTH, null, entry, 10 + i));
        }
        assertEquals(Decals.MAX, decals.all().size());
        assertEquals(14, decals.all().getFirst().placedAt());
        decals.prune(10 + Decals.LIFETIME_MILLIS + 6, "a", pos -> pos.getX() == 19);
        assertEquals(Decals.MAX - 3, decals.all().size());
        assertEquals("Сова на Ска…", GraffitiBar.shorten("Сова на Скакалке"));
    }
}
