package dev.kuruma.api.client;

import net.minecraft.core.BlockPos;

/**
 * The blocks that are being broken right now, with how far along each is: what vanilla draws as
 * cracks, and the server sends to everyone in range. The level renderer implements it (the hooks
 * module); a feature reads it as {@code minecraft.levelRenderer instanceof BlockCracks}.
 */
public interface BlockCracks {

    /** Receives one block that is being broken. */
    interface Visitor {

        /** @param breaker the id of the entity that breaks the block; @param stage 0 to 9 */
        void crack(int breaker, BlockPos pos, int stage);
    }

    /** Calls {@code visitor} for each block being broken, client thread only. */
    void forEachCrack(Visitor visitor);
}
