package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import net.minecraft.block.BlockState;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.util.math.BlockPos;
import org.jspecify.annotations.NonNull;

public final class MioType1774 implements Iterable {
   private final Iterable m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA;
   private static final String a = "packet does not have any block update info";

   public MioType1774(Packet var1) {
      int var3 = 1900632054;
      Packet var2 = var1;
      this.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA = m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         var2, var3
      );
   }

   @Override
   public @NonNull Iterator iterator() {
      Iterable var1 = this.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA;
      return var1.iterator();
   }

   public static boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Packet var0, int var1) {
      return var0 instanceof ChunkDeltaUpdateS2CPacket || var0 instanceof BlockUpdateS2CPacket;
   }

   private static Iterable m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Packet var0, int var1) {
      if (var0 instanceof BlockUpdateS2CPacket var10) {
         BlockUpdateS2CPacket var4 = var10;
         BlockPos var5 = var4.getPos();
         BlockPos var10002 = var5.toImmutable();
         BlockUpdateS2CPacket var6 = var10;
         MioType1774.MioType1775 var7 = new MioType1774.MioType1775(var10002, var6.getState());
         return Collections.singleton(var7);
      } else if (var0 instanceof ChunkDeltaUpdateS2CPacket var2) {
         ArrayList var3 = new ArrayList();
         BiConsumer<BlockPos, BlockState> lambdaLocal9 = (var1x, var2x) -> {
            BlockPos var3x = var1x;
            MioType1774.MioType1775 var5x = new MioType1774.MioType1775(var3x.toImmutable(), var2x);
            List var4x = var3;
            var4x.add(var5x);
         };
         ChunkDeltaUpdateS2CPacket var8 = var2;
         var8.visitUpdates(lambdaLocal9);
         return var3;
      } else {
         throw new IllegalArgumentException(a);
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   public record MioType1775(BlockPos a, BlockState b) {
   }
}
