package dev.kuruma.features.client.particles;

import dev.kuruma.features.client.perf.AllocationProbe;
import net.minecraft.resources.Identifier;
import org.junit.jupiter.api.Test;

class ParticleTexturesAllocationTest {
    private static volatile Identifier sink;

    @Test
    void cachedAtlasLookupDoesNotAllocate() {
        AllocationProbe.assertNoAllocation("ParticleTextures.texture", () -> {
            sink = ParticleTextures.texture(ParticleMode.GLYPH, "star.png");
        });
    }
}
