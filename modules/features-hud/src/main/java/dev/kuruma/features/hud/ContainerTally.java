package dev.kuruma.features.hud;

import dev.kuruma.api.client.MarkRange;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/**
 * How many chests (barrels count as chests) and shulker boxes the player can see around them (ADR-0394): the
 * containers the game has already loaded and drawn, not farther than {@link MarkRange#BLOCKS} blocks from the eyes and
 * with nothing solid between the eyes and the middle of the block, so the count never says what is behind a wall.
 *
 * <p>The count is taken every {@link #PERIOD} ticks, on the client tick, and read as plain numbers by the frame;
 * nothing is done while no count is wanted.
 */
final class ContainerTally {

    /** Ticks between two counts: twice a second. */
    static final int PERIOD = 10;

    private int chests;
    private int halves;
    private int shulkers;
    private int ticks = PERIOD;

    /** Counts anew when the period is up; {@code false} when nothing is wanted, which costs nothing. */
    void tick(Minecraft minecraft, boolean wanted) {
        if (!wanted) {
            ticks = PERIOD;
            return;
        }
        if (++ticks < PERIOD) {
            return;
        }
        ticks = 0;
        scan(minecraft);
    }

    void clear() {
        chests = 0;
        halves = 0;
        shulkers = 0;
        ticks = PERIOD;
    }

    /** Chests and barrels seen; a double chest as one when {@code merged}. */
    int chests(boolean merged) {
        return chestCount(chests, halves, merged);
    }

    int shulkers() {
        return shulkers;
    }

    /**
     * The chests of {@code containers} blocks of which {@code halves} are halves of a double chest: each pair is one
     * chest when {@code merged}, and a half whose other half is not in view counts as one.
     */
    static int chestCount(int containers, int halves, boolean merged) {
        return merged ? containers - halves + (halves + 1) / 2 : containers;
    }

    private void scan(Minecraft minecraft) {
        LocalPlayer player = minecraft.player;
        ClientLevel level = minecraft.level;
        if (player == null || level == null) {
            clear();
            return;
        }
        Vec3 eye = player.getEyePosition();
        int reach = MarkRange.BLOCKS;
        int fromX = SectionPos.blockToSectionCoord(Mth.floor(eye.x - reach));
        int toX = SectionPos.blockToSectionCoord(Mth.floor(eye.x + reach));
        int fromZ = SectionPos.blockToSectionCoord(Mth.floor(eye.z - reach));
        int toZ = SectionPos.blockToSectionCoord(Mth.floor(eye.z + reach));
        int foundChests = 0;
        int foundHalves = 0;
        int foundShulkers = 0;
        for (int cx = fromX; cx <= toX; cx++) {
            for (int cz = fromZ; cz <= toZ; cz++) {
                LevelChunk chunk = level.getChunkSource().getChunk(cx, cz, ChunkStatus.FULL, false);
                if (chunk == null) {
                    continue;
                }
                for (BlockEntity entity : chunk.getBlockEntities().values()) {
                    boolean chest = entity instanceof ChestBlockEntity || entity instanceof BarrelBlockEntity;
                    boolean shulker = entity instanceof ShulkerBoxBlockEntity;
                    if (!chest && !shulker) {
                        continue;
                    }
                    BlockPos pos = entity.getBlockPos();
                    double dx = pos.getX() + 0.5 - eye.x;
                    double dy = pos.getY() + 0.5 - eye.y;
                    double dz = pos.getZ() + 0.5 - eye.z;
                    if (!MarkRange.within(dx * dx + dy * dy + dz * dz) || !inSight(level, player, eye, pos)) {
                        continue;
                    }
                    if (shulker) {
                        foundShulkers++;
                    } else {
                        foundChests++;
                        if (entity instanceof ChestBlockEntity
                            && entity.getBlockState().hasProperty(ChestBlock.TYPE)
                            && entity.getBlockState().getValue(ChestBlock.TYPE) != ChestType.SINGLE) {
                            foundHalves++;
                        }
                    }
                }
            }
        }
        chests = foundChests;
        halves = foundHalves;
        shulkers = foundShulkers;
    }

    /**
     * Whether a straight line from the eyes reaches the middle of the block at {@code pos} without crossing another
     * block; the other half of a double chest is not in the way.
     */
    private static boolean inSight(ClientLevel level, LocalPlayer player, Vec3 eye, BlockPos pos) {
        Vec3 middle = Vec3.atCenterOf(pos);
        BlockHitResult hit = level.clip(new ClipContext(eye, middle, ClipContext.Block.VISUAL, ClipContext.Fluid.NONE,
            player));
        if (hit.getType() == HitResult.Type.MISS || hit.getBlockPos().equals(pos)) {
            return true;
        }
        BlockState state = level.getBlockState(pos);
        return state.hasProperty(ChestBlock.TYPE) && state.getValue(ChestBlock.TYPE) != ChestType.SINGLE
            && hit.getBlockPos().equals(ChestBlock.getConnectedBlockPos(pos, state));
    }
}
