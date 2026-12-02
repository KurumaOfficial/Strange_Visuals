package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.BlockCracks;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.server.level.BlockDestructionProgress;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

/** Lets features read which blocks are being broken, as vanilla's crack overlay does (ADR-0312). */
@Mixin(LevelRenderer.class)
abstract class LevelRendererCracksMixin implements BlockCracks {

    @Shadow
    private Int2ObjectMap<BlockDestructionProgress> destroyingBlocks;

    @Override
    public void forEachCrack(BlockCracks.Visitor visitor) {
        for (BlockDestructionProgress progress : destroyingBlocks.values()) {
            visitor.crack(progress.getId(), progress.getPos(), progress.getProgress());
        }
    }
}
