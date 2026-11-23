package me.mioclient;

import baritone.api.event.events.BlockChangeEvent;
import baritone.api.utils.BetterBlockPos;
import baritone.api.utils.Pair;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;

final class MioType1596 {
   static final int m$$hyDiMtzBwFzDvdvuXFuiGzEsbUTb81e3psqsFSgOaSY9lKQRMwrlRVqGnSbvk7nHGXaKko3KIddOqLh5CEjPMjlMNOIfTIqJj;
   private static final int m$$BUHuKfDhQtRKNhin6NOBMH32xSnfbEVfve5xveGjJNaccRNshi20s5ZUQ7cyN6OzdR7QMnwkmBsVWDVyfoqqBV64ECgnKlKLe;
   private static final double m$$UrBd8z9tPnVPIR0A85USPXWz1ptVhnQFrKZQU1Lp2MpDkWP1q3Qi6vrQeLkOmh3vUINZ7MSq6pQpqLM7NPkEbVGPoaQYdbL0z;
   private static final int m$$TR96hn58KlRvTiZToTo4a5Us671MS9qd7M7BdUcFL76rhbtGbl63I76WpxA4csNk8m9LHXudAKG5ks2e4ZCrCLDRaeR3KxidT;
   private static final int m$$DT43uEDZG5k7KO9zTn6L3nZFNFND8I9k6uUW0AiKxqvRvvRZN3zReFH8MNpuls1K9CrEqsrubonBUaF7wgEPCaroL6AGYxztw;
   private static final long m$$4aIuwqZyJbzln3gqj1jPeORZD4j3GOQcCZMkwEZfzzdO2XsNQfmhCHgRYarZUffy9CGojXn4CXphqAivYMpajPZf3HKh6LHTU;
   private static final int m$$uEw7EoAI4XEPu9Q9fezgHalSSfw1kLgFLMVYcA4CXyxZHKu52wjGX6CqHrJZL7ftWfb3cTN4haSor2u7BMJiuXMEgiHVBBAOo;
   private static final int m$$uJywr1ELaEXwvyzZKNXmByxHPtQUn1lJeYl5oURntImh0jFVSwdQNxazF8WyvApj0cuYbnAcHq2XQ654lBrCLx0Hqc2Vz4K7P;
   final ClientWorld m$$6iaaWhukcizbudMRs9Z8JaIDNlt6vSh6JgWJhge508MZihZaY6IqvZbA2V7FBTPdZKOjiom4VXUu15WH6cVBX4L5VWJFRPa8K;
   final int m$$3gEgG1h1R7jGQuuzTz7Ke1htleyMp7VWhWsEGaAkN9SJJCu3FARpZFMy7eGerRcZEwuOowQUBRto3I5JaNyAMovrihW8rlfkz;
   private final int m$$boBaCKHOffH17JofUPABuA6yTHl74SYMsz9fkWKaanL6BBmhLS1Temi93jKYYpEJhO6IC5mImtGMwa9HVCVSBXgoTdXyFMmAF;
   private final long m$$CRI7dkHwA0RHBUvSy3qQHoZSfqhHAe2SMJEdCc31FzDDJW08iDYrGMaLYSgwF4eUXUjgaOLvsPGv9CviYTbjY9DPgLL8HvF3U;
   private long m$$AzMUHSMhFpeLXZ3sygFE6Ovrf7wM744rvfUOyKQTAD7kw3jvILFYlzr0GE8cyRgB6SzNXAFGGC6tqACaIY3rCjP33DHkTxQDf = System.currentTimeMillis();
   private final ExecutorService m$$mMzTiiho1Pp5Q0rZiFXyo529VDNIRi5vgJ2JURCivkvanzOIhEqeUu31XgXb7kBLmxlqW40e0MD9YpFmkFdm0aEOtvaJKv0lx;
   private static int protectionSeed;
   private static final String a;
   private static final long[] b;
   private static final Integer[] c;
   private static final long[] d;
   private static final Long[] e;
   private static final Object[] f = new Object[103];
   private static final String[] g = new String[103];

   MioType1596(ClientWorld var1, int var2) {
      ThreadFactory var5 = var0 -> new Thread(var0, a);
      this.m$$mMzTiiho1Pp5Q0rZiFXyo529VDNIRi5vgJ2JURCivkvanzOIhEqeUu31XgXb7kBLmxlqW40e0MD9YpFmkFdm0aEOtvaJKv0lx = Executors.newSingleThreadExecutor(var5);
      this.m$$6iaaWhukcizbudMRs9Z8JaIDNlt6vSh6JgWJhge508MZihZaY6IqvZbA2V7FBTPdZKOjiom4VXUu15WH6cVBX4L5VWJFRPa8K = var1;
      this.m$$3gEgG1h1R7jGQuuzTz7Ke1htleyMp7VWhWsEGaAkN9SJJCu3FARpZFMy7eGerRcZEwuOowQUBRto3I5JaNyAMovrihW8rlfkz = var2;
      ClientWorld var6 = var1;
      this.m$$boBaCKHOffH17JofUPABuA6yTHl74SYMsz9fkWKaanL6BBmhLS1Temi93jKYYpEJhO6IC5mImtGMwa9HVCVSBXgoTdXyFMmAF = ((WorldView)var6).getBottomY();
      ClientWorld var7 = var1;
      RegistryKey var3 = ((World)var7).getRegistryKey();
      int var4 = var3 == World.NETHER
         ? MioType0685.m$$JqcGVsuQ3LGHaCuJWjTE63mRHk4JmbyJBaN8wn8Gs0992nzcbCiK0Z0wPCPpr9d0OyM6dfweDBjRLJp24x3gjtldxjEZmdyZw
         : (
            var3 == World.END
               ? MioType0685.m$$1p4bhEOBGh7v1X5FaI016NK7cIkEZmnUyjfUmM7gmYYWkriQvbQPGtxBocrKHt3sZ6NSvONh32dxlwXhsjjKw0gSem0CKABPj
               : MioType0685.m$$3FJR6tUSTW84Z2prtYpjt9pEsFAqGUANOfWpcKfy8K0KsqdUWHSbl6sygr0dvfme0yo7nybpitct8xByTDuiiiKr6QqCGPWej
         );
      this.m$$CRI7dkHwA0RHBUvSy3qQHoZSfqhHAe2SMJEdCc31FzDDJW08iDYrGMaLYSgwF4eUXUjgaOLvsPGv9CviYTbjY9DPgLL8HvF3U = MioType0685.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
         var4, var2
      );
   }

   boolean m$$KfjXeJ0oTj3y0Q3gprhODpRar747o2M9LxtWCzx2PjiG9gecx2wS26AJDktPGMHZgIv84UZZcQsQg5KNMy0ye0oEYvv1xoTDo(int var1) {
      return this.m$$CRI7dkHwA0RHBUvSy3qQHoZSfqhHAe2SMJEdCc31FzDDJW08iDYrGMaLYSgwF4eUXUjgaOLvsPGv9CviYTbjY9DPgLL8HvF3U != 0L;
   }

   void m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(ChunkPos var1, int var2) {
      for (int var3 = var1.x - ((a(5409, 2675090233914839167L) + (~var2 & protectionSeed) ^ var2 >>> 3) - (protectionSeed << 2));
         var3 <= var1.x + ((a(12695, 4605515443872199915L) ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2));
         var3++
      ) {
         for (int var4 = var1.z - ((a(27155, 3606519462548647779L) + (~var2 & protectionSeed) ^ var2 >>> 3) - (protectionSeed << 2));
            var4
               <= var1.z
                  + (
                     (
                           (
                                    (
                                          (a(12651, 3070332669542134827L) ^ protectionSeed + var2) >>> a(2271, 6673179097015930279L)
                                             | (a(13237, 7394708828381476542L) ^ protectionSeed + var2) << a(31901, 1681983024634018264L)
                                       )
                                       ^ var2
                                 )
                                 >>> 3
                              | (
                                    (
                                          (a(13237, 7394708828381476542L) ^ protectionSeed + var2) >>> a(18533, 3443549091897445644L)
                                             | (a(13237, 7394708828381476542L) ^ protectionSeed + var2) << a(19839, 2217071992858970168L)
                                       )
                                       ^ var2
                                 )
                                 << a(16669, 6344686807905141777L)
                        )
                        ^ protectionSeed
                  );
            var4++
         ) {
            int var8 = (
                  (
                        (a(23523, 8491083394664767155L) ^ protectionSeed << 4) + var2 >>> 5
                           | (a(4044, 654739096627202762L) ^ protectionSeed << 4) + var2 << a(28170, 8943865560192822104L)
                     )
                     ^ var2 >>> a(26880, 8796887775615659086L)
               )
               - protectionSeed;
            int var7 = var4;
            int var6 = var3;
            MioType1596 var5 = this;
            var5.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var6, var7, var8);
         }
      }
   }

   void m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(int var1, int var2, int var3) {
      ClientWorld var6 = this.m$$6iaaWhukcizbudMRs9Z8JaIDNlt6vSh6JgWJhge508MZihZaY6IqvZbA2V7FBTPdZKOjiom4VXUu15WH6cVBX4L5VWJFRPa8K;
      ClientChunkManager var10000 = var6.getChunkManager();
      boolean var11 = false;
      ChunkStatus var10 = ChunkStatus.FULL;
      int var9 = var2;
      int var8 = var1;
      ClientChunkManager var7 = var10000;
      WorldChunk var4 = var7.getChunk(var8, var9, var10, var11);
      if (var4 != null) {
         SoftReference var5 = new SoftReference<>(var4);
         ExecutorService var14 = this.m$$mMzTiiho1Pp5Q0rZiFXyo529VDNIRi5vgJ2JURCivkvanzOIhEqeUu31XgXb7kBLmxlqW40e0MD9YpFmkFdm0aEOtvaJKv0lx;
         Runnable var13 = () -> {
            SoftReference var3x = var5;
            WorldChunk var2x = (WorldChunk)var3x.get();
            if (var2x != null) {
               WorldChunk var5x = var2x;
               MioType1596 var4x = this;
               var4x.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var5x);
            }
         };
         ExecutorService var12 = var14;
         var12.execute(var13);
      }
   }

   void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockChangeEvent var1) {
      BlockChangeEvent var3 = var1;
      List var2 = var3.getBlocks();
      ExecutorService var10000 = this.m$$mMzTiiho1Pp5Q0rZiFXyo529VDNIRi5vgJ2JURCivkvanzOIhEqeUu31XgXb7kBLmxlqW40e0MD9YpFmkFdm0aEOtvaJKv0lx;
      Runnable var5 = () -> {
         List var5x = var2;
         Iterator var2x = var5x.iterator();

         while (true) {
            Iterator var6 = var2x;
            if (!var6.hasNext()) {
               return;
            }

            Iterator var7 = var2x;
            Pair var3x = (Pair)var7.next();
            Pair var8 = var3x;
            BlockPos var10001 = (BlockPos)var8.first();
            Pair var9 = var3x;
            BlockState var10 = (BlockState)var9.second();
            boolean var10002 = !((AbstractBlockState)var10).isAir();
            int var14 = (
                  a(8009, 3479406503072225883L) >>> (a(31040, 7042940963231906907L) & a(18533, 3443549091897445644L))
                     | a(15060, 2722315166269964169L) << a(12219, 1720273972042656423L) - (a(31040, 7042940963231906907L) & a(18533, 3443549091897445644L))
               )
               ^ protectionSeed;
            boolean var13 = var10002;
            BlockPos var12 = var10001;
            MioType1596 var11 = this;
            var11.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var12, var13, var14);
            Pair var15 = var3x;
            BlockState var16 = (BlockState)var15.second();
            if (m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var16)) {
               for (int var4x = 1;
                  var4x
                     <= (
                        (
                              (
                                          (a(23924, 5608452421530392621L) >>> 5 | a(21702, 9153107164380172706L) << a(3483, 8491069402567723156L))
                                             ^ protectionSeed << a(18533, 3443549091897445644L)
                                       )
                                       - (protectionSeed & a(3192, 6525137882078529852L))
                                    >>> a(22307, 6159979867699090014L)
                                 | (
                                          (a(21702, 9153107164380172706L) >>> 5 | a(21702, 9153107164380172706L) << a(3483, 8491069402567723156L))
                                             ^ protectionSeed << a(18533, 3443549091897445644L)
                                       )
                                       - (protectionSeed & a(3192, 6525137882078529852L))
                                    << a(23979, 6195231718758193315L)
                           )
                           ^ protectionSeed >>> a(30078, 4148323453236916253L)
                     );
                  var4x++
               ) {
                  Pair var17 = var3x;
                  var10001 = (BlockPos)var17.first();
                  int var19 = var4x;
                  BlockPos var18 = var10001;
                  var10001 = var18.up(var19);
                  int var23 = (a(7027, 2788483146530250280L) ^ protectionSeed & a(3192, 6525137882078529852L))
                     - (protectionSeed >> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L));
                  boolean var22 = true;
                  BlockPos var21 = var10001;
                  MioType1596 var20 = this;
                  var20.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var21, var22, var23);
               }
            }
         }
      };
      ExecutorService var4 = var10000;
      var4.execute(var5);
   }

   void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(BlockPos var1, int var2, int var3) {
      ExecutorService var10000 = this.m$$mMzTiiho1Pp5Q0rZiFXyo529VDNIRi5vgJ2JURCivkvanzOIhEqeUu31XgXb7kBLmxlqW40e0MD9YpFmkFdm0aEOtvaJKv0lx;
      Runnable var5 = () -> {
         int var8;
         int var7 = var8 = -var2;
         int var6 = -var2;
         BlockPos var5x = var1;
         BlockPos var10000x = var5x.add(var6, var7, var8);
         int var12 = var2;
         int var11 = var2;
         int var10 = var2;
         BlockPos var9 = var1;
         BlockPos var14 = var9.add(var10, var11, var12);
         BlockPos var13 = var10000x;
         Iterable var15 = BlockPos.iterate(var13, var14);
         Iterator var3x = var15.iterator();

         while (true) {
            Iterator var16 = var3x;
            if (!var16.hasNext()) {
               return;
            }

            Iterator var17 = var3x;
            BlockPos var4x = (BlockPos)var17.next();
            int var21 = (
                  (
                              (
                                    a(13522, 7690549644855800219L) >>> a(18533, 3443549091897445644L)
                                       | a(387, 3634986300175172738L) << a(19839, 2217071992858970168L)
                                 )
                                 ^ protectionSeed << 3
                           )
                           - (protectionSeed & a(3192, 6525137882078529852L))
                        >>> a(179, 3530550748593636853L)
                     | (
                              (a(387, 3634986300175172738L) >>> a(18533, 3443549091897445644L) | a(387, 3634986300175172738L) << a(19839, 2217071992858970168L))
                                 ^ protectionSeed << 3
                           )
                           - (protectionSeed & a(3192, 6525137882078529852L))
                        << a(22190, 2904353843667932108L)
               )
               ^ protectionSeed >>> a(31040, 7042940963231906907L);
            boolean var20 = true;
            BlockPos var19 = var4x;
            MioType1596 var18 = this;
            var18.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var19, var20, var21);
         }
      };
      ExecutorService var4 = var10000;
      var4.execute(var5);
   }

   void m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(ChunkPos var1, int var2) {
      if (System.currentTimeMillis() - this.m$$AzMUHSMhFpeLXZ3sygFE6Ovrf7wM744rvfUOyKQTAD7kw3jvILFYlzr0GE8cyRgB6SzNXAFGGC6tqACaIY3rCjP33DHkTxQDf
         >= b(30450, 365436536246308136L)) {
         this.m$$AzMUHSMhFpeLXZ3sygFE6Ovrf7wM744rvfUOyKQTAD7kw3jvILFYlzr0GE8cyRgB6SzNXAFGGC6tqACaIY3rCjP33DHkTxQDf = System.currentTimeMillis();
         ExecutorService var10000 = this.m$$mMzTiiho1Pp5Q0rZiFXyo529VDNIRi5vgJ2JURCivkvanzOIhEqeUu31XgXb7kBLmxlqW40e0MD9YpFmkFdm0aEOtvaJKv0lx;
         Runnable var4 = () -> MioType0685.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.m$$CRI7dkHwA0RHBUvSy3qQHoZSfqhHAe2SMJEdCc31FzDDJW08iDYrGMaLYSgwF4eUXUjgaOLvsPGv9CviYTbjY9DPgLL8HvF3U,
            var1.x,
            var1.z,
            (
                  (
                              (a(19964, 8476695892676577422L) >>> 5 | a(10062, 3885297380771390039L) << a(3483, 8491069402567723156L))
                                 ^ protectionSeed << a(18533, 3443549091897445644L)
                           )
                           - (protectionSeed & a(3192, 6525137882078529852L))
                        >>> a(29840, 4881350742427808238L)
                     | (
                              (a(10062, 3885297380771390039L) >>> 5 | a(10062, 3885297380771390039L) << a(3483, 8491069402567723156L))
                                 ^ protectionSeed << a(18533, 3443549091897445644L)
                           )
                           - (protectionSeed & a(3192, 6525137882078529852L))
                        << a(30412, 2051600064961819603L)
               )
               ^ protectionSeed >>> a(30078, 4148323453236916253L)
         );
         ExecutorService var3 = var10000;
         var3.execute(var4);
      }
   }

   CompletableFuture m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BlockPos var1, BlockPos var2) {
      BlockPos var5 = var1;
      int var10001 = ((Vec3i)var5).getY();
      int var8 = (
            ~(
                  (
                        (a(27894, 2165380430443129336L) & a(23953, 1160434846641330427L)) << a(5395, 6798306271862935616L)
                           | a(28936, 5379332796978869348L) >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L)
                     )
                     - (~protectionSeed & a(3192, 6525137882078529852L))
               )
               ^ protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L)
         )
         - (protectionSeed & a(3192, 6525137882078529852L));
      int var7 = var10001;
      MioType1596 var6 = this;
      int var3 = var6.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var7, var8);
      BlockPos var9 = var2;
      var10001 = ((Vec3i)var9).getY();
      int var12 = (
            ~(
                  (
                        (a(28936, 5379332796978869348L) & a(3192, 6525137882078529852L)) << a(30078, 4148323453236916253L)
                           | a(28936, 5379332796978869348L) >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L)
                     )
                     - (~protectionSeed & a(3192, 6525137882078529852L))
               )
               ^ protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L)
         )
         - (protectionSeed & a(3192, 6525137882078529852L));
      int var11 = var10001;
      MioType1596 var10 = this;
      int var4 = var10.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var11, var12);
      Supplier<MioType1596.MioType1598> var10000 = () -> {
         long var10000x = this.m$$CRI7dkHwA0RHBUvSy3qQHoZSfqhHAe2SMJEdCc31FzDDJW08iDYrGMaLYSgwF4eUXUjgaOLvsPGv9CviYTbjY9DPgLL8HvF3U;
         BlockPos var17x = var1;
         int var10001x = ((Vec3i)var17x).getX();
         BlockPos var18x = var1;
         int var10003 = ((Vec3i)var18x).getZ();
         BlockPos var19 = var2;
         int var10004 = ((Vec3i)var19).getX();
         BlockPos var20 = var2;
         int var10006 = ((Vec3i)var20).getZ();
         int var10009 = (
               (a(19700, 6425020277245249937L) ^ protectionSeed ^ protectionSeed << 1) >>> 3
                  | (a(25955, 7320576884046012456L) ^ protectionSeed ^ protectionSeed << 1) << a(27292, 8624643413614538699L)
            )
            ^ protectionSeed
            ^ protectionSeed >>> 1;
         long var21 = b(22868, 4163632545918657162L);
         MioType0685.MioType0686 var5x = MioType0685.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var10000x, var10001x, var3, var10003, var10004, var4, var10006, true, false, var10009, true, Double.longBitsToDouble(var21)
         );
         if (var5x == null) {
            return null;
         }

         ArrayList var6x = new ArrayList(var5x.b().length);
         HashMap var7x = new HashMap();

         for (long var11x : var5x.b()) {
            long var23 = var11x;
            BetterBlockPos var13x = BetterBlockPos.deserializeFromLong(var23);
            int var52 = (
                     ~(
                              (a(25606, 762748677411479876L) >>> a(30078, 4148323453236916253L) ^ protectionSeed & a(3192, 6525137882078529852L))
                                 & a(3192, 6525137882078529852L)
                           )
                           + 1
                        & a(3192, 6525137882078529852L)
                  )
                  << a(30078, 4148323453236916253L)
               | (
                     a(17093, 1966886746692552667L) & a(3192, 6525137882078529852L)
                        ^ protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L)
                  )
                  & a(3192, 6525137882078529852L);
            BetterBlockPos var25 = var13x;
            var10001x = ((Vec3i)var25).getX();
            BetterBlockPos var26 = var13x;
            var10001x |= ((Vec3i)var26).getY();
            BetterBlockPos var27 = var13x;
            int var28 = var10001x | ((Vec3i)var27).getZ();
            int var53 = var52 * Integer.lowestOneBit(var28);
            var10001x = (
                  (
                              (
                                    a(17103, 6611371880606566364L) >>> a(18533, 3443549091897445644L)
                                       | a(816, 1109632292722099754L) << a(19839, 2217071992858970168L)
                                 )
                                 ^ protectionSeed << 3
                           )
                           - (protectionSeed & a(3192, 6525137882078529852L))
                        >>> a(179, 3530550748593636853L)
                     | (
                              (a(816, 1109632292722099754L) >>> a(18533, 3443549091897445644L) | a(816, 1109632292722099754L) << a(19839, 2217071992858970168L))
                                 ^ protectionSeed << 3
                           )
                           - (protectionSeed & a(3192, 6525137882078529852L))
                        << a(22190, 2904353843667932108L)
               )
               ^ protectionSeed >>> a(31040, 7042940963231906907L);
            int var31 = (
                     (int)(b(9125, 6074211398271522941L) - (protectionSeed & a(3192, 6525137882078529852L)))
                        ^ protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L) & a(3192, 6525137882078529852L)
                  )
                  << a(30078, 4148323453236916253L)
               | (int)(b(6131, 2405769414597110821L) - (protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L)))
                  ^ protectionSeed & a(3192, 6525137882078529852L) & a(3192, 6525137882078529852L);
            int var30 = var10001x;
            int var29 = var53;
            int var14x = MathHelper.clamp(var29, var30, var31);
            BetterBlockPos var32 = var13x;
            var10004 = ((Vec3i)var32).getX();
            BetterBlockPos var33 = var13x;
            int var10005 = ((Vec3i)var33).getY() + this.m$$boBaCKHOffH17JofUPABuA6yTHl74SYMsz9fkWKaanL6BBmhLS1Temi93jKYYpEJhO6IC5mImtGMwa9HVCVSBXgoTdXyFMmAF;
            BetterBlockPos var34 = var13x;
            MioType1596.MioType1597 var15x = new MioType1596.MioType1597(new BlockPos(var10004, var10005, ((Vec3i)var34).getZ()), var14x);
            MioType1596.MioType1597 var35 = var15x;
            BlockPos var37 = var35.a();
            HashMap var36 = var7x;
            Integer var16x = (Integer)var36.get(var37);
            if (var16x != null) {
               while (true) {
                  ArrayList var38 = var6x;
                  int var54 = var38.size();
                  Integer var39 = var16x;
                  if (var54 <= var39 + 1) {
                     break;
                  }

                  ArrayList var40 = var6x;
                  MioType1596.MioType1597 var41 = (MioType1596.MioType1597)var40.removeLast();
                  BlockPos var43 = var41.a();
                  HashMap var42 = var7x;
                  var42.remove(var43);
               }
            } else {
               MioType1596.MioType1597 var44 = var15x;
               BlockPos var58 = var44.a();
               ArrayList var45 = var6x;
               int var46 = var45.size();
               Integer var49 = var46;
               BlockPos var48 = var58;
               HashMap var47 = var7x;
               var47.put(var48, var49);
               MioType1596.MioType1597 var51 = var15x;
               ArrayList var50 = var6x;
               var50.add(var51);
            }
         }

         return new MioType1596.MioType1598(var6x, var5x.a());
      };
      ExecutorService var14 = this.m$$mMzTiiho1Pp5Q0rZiFXyo529VDNIRi5vgJ2JURCivkvanzOIhEqeUu31XgXb7kBLmxlqW40e0MD9YpFmkFdm0aEOtvaJKv0lx;
      Supplier<MioType1596.MioType1598> lambdaLocal13 = var10000;
      CompletableFuture var17 = CompletableFuture.supplyAsync(lambdaLocal13, var14);
      Function<Throwable, MioType1596.MioType1598> lambdaLocal16 = var0 -> null;
      CompletableFuture var15 = var17;
      return var15.exceptionally(lambdaLocal16);
   }

   void m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO(int var1) {
      int var2 = (
            (
                  a(3377, 7348592588457134150L) + (protectionSeed - var1) >>> a(9913, 8534282082177737686L)
                     | a(3755, 6461801225481800622L) + (protectionSeed - var1) << a(2298, 5633714743214460334L)
               )
               ^ protectionSeed + var1
         )
         - var1;
      int var4 = Integer.reverseBytes(var2) ^ protectionSeed;
      MioType1596 var3 = this;
      if (var3.m$$KfjXeJ0oTj3y0Q3gprhODpRar747o2M9LxtWCzx2PjiG9gecx2wS26AJDktPGMHZgIv84UZZcQsQg5KNMy0ye0oEYvv1xoTDo(var4)) {
         MioType0685.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            this.m$$CRI7dkHwA0RHBUvSy3qQHoZSfqhHAe2SMJEdCc31FzDDJW08iDYrGMaLYSgwF4eUXUjgaOLvsPGv9CviYTbjY9DPgLL8HvF3U
         );
      }
   }

   void m$$dnLveawcKhaEI95znJwr1kJzpRzHbvNTLAydhyqtol4bh29L4AAcUMHuULlT3x7k06fRdXBT6AWeSHXvGZewEzeCgdOiqq21J(int var1) {
      int var2 = (a(28260, 5305414345270045490L) ^ var1 << 3) + (protectionSeed >>> a(31040, 7042940963231906907L)) ^ var1;
      int var4 = Integer.reverse(var2) - protectionSeed;
      MioType1596 var3 = this;
      var3.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO(var4);
      ExecutorService var10000 = this.m$$mMzTiiho1Pp5Q0rZiFXyo529VDNIRi5vgJ2JURCivkvanzOIhEqeUu31XgXb7kBLmxlqW40e0MD9YpFmkFdm0aEOtvaJKv0lx;
      Runnable var6 = () -> {
         int var2x = (
               (
                           (a(19753, 993849753388943428L) >>> a(18533, 3443549091897445644L) | a(24296, 96797670395812755L) << a(19839, 2217071992858970168L))
                              ^ protectionSeed << 3
                        )
                        - (protectionSeed & a(3192, 6525137882078529852L))
                     >>> a(179, 3530550748593636853L)
                  | (
                           (a(24296, 96797670395812755L) >>> a(18533, 3443549091897445644L) | a(24296, 96797670395812755L) << a(19839, 2217071992858970168L))
                              ^ protectionSeed << 3
                        )
                        - (protectionSeed & a(3192, 6525137882078529852L))
                     << a(22190, 2904353843667932108L)
            )
            ^ protectionSeed >>> a(31040, 7042940963231906907L);
         MioType1596 var1x = this;
         if (var1x.m$$KfjXeJ0oTj3y0Q3gprhODpRar747o2M9LxtWCzx2PjiG9gecx2wS26AJDktPGMHZgIv84UZZcQsQg5KNMy0ye0oEYvv1xoTDo(var2x)) {
            MioType0685.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               this.m$$CRI7dkHwA0RHBUvSy3qQHoZSfqhHAe2SMJEdCc31FzDDJW08iDYrGMaLYSgwF4eUXUjgaOLvsPGv9CviYTbjY9DPgLL8HvF3U
            );
         }
      };
      ExecutorService var5 = var10000;
      var5.execute(var6);
      ExecutorService var7 = this.m$$mMzTiiho1Pp5Q0rZiFXyo529VDNIRi5vgJ2JURCivkvanzOIhEqeUu31XgXb7kBLmxlqW40e0MD9YpFmkFdm0aEOtvaJKv0lx;
      var7.shutdown();
   }

   private int m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(int var1, int var2) {
      int var10000 = var1 - this.m$$boBaCKHOffH17JofUPABuA6yTHl74SYMsz9fkWKaanL6BBmhLS1Temi93jKYYpEJhO6IC5mImtGMwa9HVCVSBXgoTdXyFMmAF;
      int var5 = this.m$$3gEgG1h1R7jGQuuzTz7Ke1htleyMp7VWhWsEGaAkN9SJJCu3FARpZFMy7eGerRcZEwuOowQUBRto3I5JaNyAMovrihW8rlfkz - 1;
      byte var4 = 0;
      int var3 = var10000;
      return MathHelper.clamp(var3, var4, var5);
   }

   private void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(BlockPos var1, boolean var2, int var3) {
      long var10000 = this.m$$CRI7dkHwA0RHBUvSy3qQHoZSfqhHAe2SMJEdCc31FzDDJW08iDYrGMaLYSgwF4eUXUjgaOLvsPGv9CviYTbjY9DPgLL8HvF3U;
      BlockPos var7 = var1;
      int var10001 = ((Vec3i)var7).getX()
         >> (
            (
                  ((a(18521, 1332964785446325524L) ^ a(17463, 5224088538330988889L)) - (protectionSeed ^ var3) ^ var3 + a(6676, 2497473726011367292L))
                        >>> a(179, 3530550748593636853L)
                     | ((a(21144, 9012983331187267465L) ^ a(8456, 8240546608958465048L)) - (protectionSeed ^ var3) ^ var3 + a(6676, 2497473726011367292L))
                        << a(22190, 2904353843667932108L)
               )
               ^ protectionSeed + a(19475, 6294095704142874955L)
         );
      BlockPos var8 = var1;
      long var4 = MioType0685.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var10000,
         var10001,
         ((Vec3i)var8).getZ()
            >> (
                  (
                        (a(23248, 6238613368556265393L) ^ protectionSeed << 1) + var3 >>> a(32689, 1858221428691024576L)
                           | (a(14898, 8522659492252221299L) ^ protectionSeed << 1) + var3 << a(19475, 6294095704142874955L)
                     )
                     ^ var3 >>> 4
               )
               - protectionSeed
      );
      BlockPos var9 = var1;
      int var6 = ((Vec3i)var9).getY() - this.m$$boBaCKHOffH17JofUPABuA6yTHl74SYMsz9fkWKaanL6BBmhLS1Temi93jKYYpEJhO6IC5mImtGMwa9HVCVSBXgoTdXyFMmAF;
      if (var4 != 0L && var6 >= 0 && var6 < MioType0685.m$$6a4b3lnLWY0u40cHZFHl5NELVM1EWHSOUnhhpbzOExpkTrcO5fI5bplnrz8t0hJm9KxiWdBjM9g9HkB3U3B88hLbkJDGk4jEy) {
         BlockPos var10 = var1;
         var10001 = ((Vec3i)var10).getX()
            & (
               (
                     ((a(12641, 4474309289601791006L) ^ a(8456, 8240546608958465048L)) - (protectionSeed ^ var3) ^ var3 + a(6676, 2497473726011367292L))
                           >>> a(179, 3530550748593636853L)
                        | ((a(3556, 6331522359724591291L) ^ a(8456, 8240546608958465048L)) - (protectionSeed ^ var3) ^ var3 + a(6676, 2497473726011367292L))
                           << a(22190, 2904353843667932108L)
                  )
                  ^ protectionSeed + a(19475, 6294095704142874955L)
            );
         BlockPos var11 = var1;
         MioType0685.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var4,
            var10001,
            var6,
            ((Vec3i)var11).getZ()
               & (
                     (
                           (a(15524, 3361815173405768172L) ^ protectionSeed << 4) + var3 >>> 5
                              | (a(29932, 7347445326242230667L) ^ protectionSeed << 4) + var3 << a(3483, 8491069402567723156L)
                        )
                        ^ var3 >>> a(31040, 7042940963231906907L)
                  )
                  - protectionSeed,
            var2
         );
      }
   }

   private void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(WorldChunk var1) {
      WorldChunk var14 = var1;
      WorldChunk var15 = var1;
      long var2 = MioType0685.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         this.m$$CRI7dkHwA0RHBUvSy3qQHoZSfqhHAe2SMJEdCc31FzDDJW08iDYrGMaLYSgwF4eUXUjgaOLvsPGv9CviYTbjY9DPgLL8HvF3U,
         ((Chunk)var14).getPos().x,
         ((Chunk)var15).getPos().z
      );
      if (var2 != 0L) {
         WorldChunk var16 = var1;
         ChunkSection[] var4 = ((Chunk)var16).getSectionArray();
         int var10000 = var4.length;
         int var18 = MioType0685.m$$6a4b3lnLWY0u40cHZFHl5NELVM1EWHSOUnhhpbzOExpkTrcO5fI5bplnrz8t0hJm9KxiWdBjM9g9HkB3U3B88hLbkJDGk4jEy
            >> (
               (
                        (int)(b(17729, 7034735204609408664L) - (protectionSeed & a(3192, 6525137882078529852L)))
                           ^ protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L) & a(3192, 6525137882078529852L)
                     )
                     << a(30078, 4148323453236916253L)
                  | (int)(b(2450, 7377196422294991425L) - (protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L)))
                     ^ protectionSeed & a(3192, 6525137882078529852L) & a(3192, 6525137882078529852L)
            );
         int var17 = var10000;
         int var5 = Math.min(var17, var18);

         for (int var6 = 0; var6 < var5; var6++) {
            ChunkSection var7 = var4[var6];
            if (var7 != null) {
               ChunkSection var19 = var7;
               if (!var19.isEmpty()) {
                  int var8 = var6
                     << (
                        (
                                 a(27153, 3453816324711329637L) >>> a(3635, 3838148835603729254L) & a(8168, 3756861123764050574L)
                                    ^ protectionSeed & a(3430, 3985599953135093779L)
                              )
                              << a(18541, 883959355697892663L)
                           | (
                                 a(356, 1832100591163655267L) >>> a(30078, 4148323453236916253L) & a(3430, 3985599953135093779L)
                                    ^ protectionSeed >>> a(31040, 7042940963231906907L) & a(3430, 3985599953135093779L)
                              )
                              << a(30078, 4148323453236916253L)
                           | (
                                 a(356, 1832100591163655267L) >>> a(31040, 7042940963231906907L) & a(3430, 3985599953135093779L)
                                    ^ protectionSeed >>> a(30078, 4148323453236916253L) & a(3430, 3985599953135093779L)
                              )
                              << a(31040, 7042940963231906907L)
                           | a(356, 1832100591163655267L) & a(3430, 3985599953135093779L)
                              ^ protectionSeed >>> a(18541, 883959355697892663L) & a(3430, 3985599953135093779L)
                     );

                  for (int var9 = 0;
                     var9
                        < (
                           (
                                    ~(
                                             (
                                                   a(16033, 5456821710106262434L) >>> a(30078, 4148323453236916253L)
                                                      ^ protectionSeed & a(3192, 6525137882078529852L)
                                                )
                                                & a(3192, 6525137882078529852L)
                                          )
                                          + 1
                                       & a(3192, 6525137882078529852L)
                                 )
                                 << a(30078, 4148323453236916253L)
                              | (
                                    a(26106, 8616997357559029986L) & a(3192, 6525137882078529852L)
                                       ^ protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L)
                                 )
                                 & a(3192, 6525137882078529852L)
                        );
                     var9++
                  ) {
                     for (int var10 = 0;
                        var10
                           < (
                              (
                                    (
                                                (
                                                      a(1709, 8328741786302104561L) >>> a(18533, 3443549091897445644L)
                                                         | a(24654, 5618587155119580494L) << a(19839, 2217071992858970168L)
                                                   )
                                                   ^ protectionSeed << 3
                                             )
                                             - (protectionSeed & a(3192, 6525137882078529852L))
                                          >>> a(3754, 6771728761436097510L)
                                       | (
                                                (
                                                      a(24654, 5618587155119580494L) >>> a(18533, 3443549091897445644L)
                                                         | a(24654, 5618587155119580494L) << a(19839, 2217071992858970168L)
                                                   )
                                                   ^ protectionSeed << 3
                                             )
                                             - (protectionSeed & a(3192, 6525137882078529852L))
                                          << a(11147, 7789334711855705835L)
                                 )
                                 ^ protectionSeed >>> a(31040, 7042940963231906907L)
                           );
                        var10++
                     ) {
                        for (int var11 = 0;
                           var11
                              < (
                                 (a(25539, 7158676058471048910L) ^ protectionSeed) >>> (protectionSeed & a(22981, 3102476583472405638L))
                                    | (a(18982, 4881201689308499817L) ^ protectionSeed)
                                       << a(25670, 6711358432140927300L) - (protectionSeed & a(6676, 2497473726011367292L))
                              );
                           var11++
                        ) {
                           int var23 = var10;
                           int var22 = var9;
                           int var21 = var11;
                           ChunkSection var20 = var7;
                           BlockState var12 = var20.getBlockState(var21, var22, var23);
                           BlockState var24 = var12;
                           if (!((AbstractBlockState)var24).isAir()) {
                              MioType0685.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 var2, var11, var8 + var9, var10, true
                              );
                              BlockState var25 = var12;
                              if (m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var25)) {
                                 for (int var13 = 1;
                                    var13
                                          <= (
                                             (
                                                      (int)(b(28354, 464985320573343007L) - (protectionSeed & a(3192, 6525137882078529852L)))
                                                         & a(3192, 6525137882078529852L)
                                                   )
                                                   << a(30078, 4148323453236916253L)
                                                | (int)(
                                                      (protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L))
                                                         - b(7659, 6015545623198459455L)
                                                   )
                                                   & a(3192, 6525137882078529852L)
                                          )
                                       && var8 + var9 + var13
                                          < MioType0685.m$$6a4b3lnLWY0u40cHZFHl5NELVM1EWHSOUnhhpbzOExpkTrcO5fI5bplnrz8t0hJm9KxiWdBjM9g9HkB3U3B88hLbkJDGk4jEy;
                                    var13++
                                 ) {
                                    MioType0685.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                       var2, var11, var8 + var9 + var13, var10, true
                                    );
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   static boolean m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(BlockState var0) {
      BlockState var1 = var0;
      FluidState var2 = ((AbstractBlockState)var1).getFluidState();
      if (var2.isEmpty()) {
         TagKey var4 = BlockTags.FIRE;
         BlockState var3 = var0;
         if (!((AbstractBlockState)var3).isIn(var4)) {
            TagKey var6 = BlockTags.CAMPFIRES;
            BlockState var5 = var0;
            if (!((AbstractBlockState)var5).isIn(var6)) {
               Block var8 = Blocks.MAGMA_BLOCK;
               BlockState var7 = var0;
               if (!((AbstractBlockState)var7).isOf(var8)) {
                  Block var10 = Blocks.COBWEB;
                  BlockState var9 = var0;
                  if (!((AbstractBlockState)var9).isOf(var10)) {
                     Block var12 = Blocks.POWDER_SNOW;
                     BlockState var11 = var0;
                     if (!((AbstractBlockState)var11).isOf(var12)) {
                        Block var14 = Blocks.SWEET_BERRY_BUSH;
                        BlockState var13 = var0;
                        if (!((AbstractBlockState)var13).isOf(var14)) {
                           return false;
                        }
                     }
                  }
               }
            }
         }
      }

      return true;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
recoveredInitializationExit: {

      a();
      char[] var10003 = "JE'Q5\u000bR`E'J.\u001e1_J'P'\u001b\u007fkN!".toCharArray();
      int var10004 = var10003.length;
      int var16 = 0;
      byte var38 = 79;
      char[] var10002 = var10003;
      int var24 = var10004;
      if (var10004 <= 1) {
         var10003[var16] = (char)(var10003[var16] ^ 79 ^ switch (var16 % 7) {
            case 0 -> 64;
            case 1 -> 100;
            case 2 -> 28;
            case 3 -> 119;
            case 4 -> 14;
            case 5 -> 61;
            default -> 94;
         });
         var16++;
         byte var45 = 79;
      }

      while (var24 > var16) {
         var10002[var16] = (char)(var10002[var16] ^ var38 ^ switch (var16 % 7) {
            case 0 -> 64;
            case 1 -> 100;
            case 2 -> 28;
            case 3 -> 119;
            case 4 -> 14;
            case 5 -> 61;
            default -> 94;
         });
         var16++;
      }

      String var40 = new String(var10002).intern();
      int var26 = -1;
      a = var40;
      long var8 = 3254028357544527710L;
      long[] var14 = new long[92];
      int var11 = 0;
      String var12 = "\u00b7\u00c7\u00b1\u0015\u00d7\u0019\u00c2\u00da\u0084r.O\u00e5E\u00ea\u00e8r\u00a5\u00db6~F\u00c1*\u0001\u009c&\u0099\u00d6\u0004\u0091\u00cd\u0092\u0087\u00ca\u0097+\\\u00e0\u00cf\u00d2I\u0010\u00c2\u0006\u00f1k\u0018\u00bcR\u0091X\u0080u\u009e\u008d\u00e5\u00dd\u00fe\u00a3\u00d8\u00cc\u008c\u00b5\u0091\u0000y\u00b7-\u00aa[\u00c7f\r\u0082\u00a5\u00de\u0087\t|\u0007\u00ef\u0004yw\u001eBgd\u00d4\u00d5\n\u009ap\u0005\u00da\u001b\u0082\n\u00cf\u00eb\u00ae\u00cf\u007f\u00bf\u00b5\u00a0r\u00cb\u0014\u0082\u00a6\u00fcb\u00e8\u0007\u00c9\u00f1~\u009f}\u00abv\u00f4\u00f7\u00c1\u00f1\u009d\u00a3o\u00a1\u00b5F7\u0089\u00ecj\u00a8[\u00c44<\u00caq`F?\u00a6ev@ea\u000e\u008c\u0000\u00f7\u00c2\u00ce\u0004$\u00d5\u000b\u00f3$\u0007\u00fb\"\u00a1\u0090\u008b /OU\u001c\u00cd\u0010d\u00fc\u001efX\u00d1\u00cf>d\u00e9\u00c3wndI\u00a8\u007fj\u00fc\u00ce\u0017\u000e\u00b4\u00b2\u00c9\u00d9\u00d6Y\u00ec\u001d_\u00b9\u00d8\u00a5\u00b2\u0083>\\s\u00e3h\u0016h\u00b5\u00ee\u00e9]4(\u00cf\u00b2\u0095h\u0088\u00bbl\u0015\u009f\u00ea\u00ea\u0010w'&V\u0014!@\f \u00b6\u00cc\u009d\u009c'P\u008a\u00eaas<\u0087\u00bb\u00c1 \u000b\u00b6\u00a5\u0019\f\u00b7w ZDSJ\u00a2qW\u00caU\u00e2\u00fb\u00e3\u00b5\u00d6\u00ba\u0018=\u008e\u00a4\u009b\u0016\u00a5R$\u008e\n\u0093]k\u0016\u0015\u00c67\u00e3\u000b\u00be\u00ba\b\u00ef\u00dbP\u00fe\u00aee\u0005\u0086s\u00d2\u00b6\u00c0\u00f6\u0017\u00b9G\u00e6\u00f7S\u0093bd\u008c%\u00a3T\u0081\u0004\u00a9v\u0098U\u009f\"\u00a5\u00a7M\u0019\u00aal\u00ba)\u00a6)\u00f9\u00b0\u0006\u00f8\u001fY\u00aa\u00e1\u0017s\u00bdd\u0013\u001d/\u00c8\u00b1\u00ca\u0080\u00a0\u0084\u00ebc){\u00ae\u0000\u00d2\u007fI\u00ea\u000f-\u008a\u00d6)3H\u0087\u00e1bn\u0014\u00bf\u008cu\u00fe\t\u0018MjCA]\u00cc\u00e1L\u0013\u0006\u0094O\n\u00feks\u00c30\u00bb%\u00c7\u0087\u00e1^\u00817\u00b6\u0002\u00f6\u00bb\u00a7;\u00f5o\u0089\u00beU\u000b\u0003g\u00b7\u0093\u00cd!\u00d2=|#y\u0007\u00e5\u00e6\u0087i\u009eXf\u0091\u0083\u00f3\u00d0\u00c6\u0085r\u000b\u009c\u00bfX\u00fd\u009126G\\\u0001m\u00aa\u0000w\u00d9\u008d4\u00de$1]\u0094\r\u00f9J\u00d9\u008b\u00e1\u00c0\u00d9M5\u00bd\u009b\u0013\u000f\u00b2(Ac\u00b3\u00fd\b\f\u00d0\u00d4\u00da\u00f7\u00cc\u0011:\u0087O\u00efm`#s\u0014Zr\u0006\u001f\u0006\u00cdu\u00d0\u00e6\u00a5\u009a?J\u0004]\u00ad\u00df\u00e8'k#\u00c3\u00bbA\u008f\u00d1\u00c1@\u0083\u00c9j\u00deO*\u00f4\u008e\u00de\u001fl[IhW$\u00f2\u001e\u00b06CR\f\u00b4\tPM\u0000S\u0088\u00b0\u00e7\u00d9\u00e0xhf:\u000fc\u0018\u00bcR>t3\u00d4`c\u0093\u00eds\u0088\u00db\u0019\u00ddy\u0093\u00ed\u00c2\u00e7\u00d6\u00d8x\u00a9\u000b:\u0085\u00ba\u0090\u0005@\u00e5\u00dd\u00f2,\u00b2\u00b5s\u0084\u00a3\u001d\u0089\u0088*r\u00ee\u0019>\u00e3[\u0001{\rz\u00d6\u00ce&\u00c3*\u00eb\u00bf\u00d7\u00ca\u0089\u00c0\u00b0Q\u00ba\u001f<\u00a2\u0001\u00bfCL\u0088\u00c8\u00cc\u00c8\u00aekQJ\u00f4\u0098\u0081mE\"f\u008d/\u00e3A1\u009d\u009d/\u0094\u00beN\u001b\u00a5\u0007h\u00df\u008e\u00ad\u00d9\u00ee\u00fc\u0093\u009fI\u00a5\u00aaI\u0087;%\u00cc\u00de\u0086}\u0003";
      int var13 = "\u00b7\u00c7\u00b1\u0015\u00d7\u0019\u00c2\u00da\u0084r.O\u00e5E\u00ea\u00e8r\u00a5\u00db6~F\u00c1*\u0001\u009c&\u0099\u00d6\u0004\u0091\u00cd\u0092\u0087\u00ca\u0097+\\\u00e0\u00cf\u00d2I\u0010\u00c2\u0006\u00f1k\u0018\u00bcR\u0091X\u0080u\u009e\u008d\u00e5\u00dd\u00fe\u00a3\u00d8\u00cc\u008c\u00b5\u0091\u0000y\u00b7-\u00aa[\u00c7f\r\u0082\u00a5\u00de\u0087\t|\u0007\u00ef\u0004yw\u001eBgd\u00d4\u00d5\n\u009ap\u0005\u00da\u001b\u0082\n\u00cf\u00eb\u00ae\u00cf\u007f\u00bf\u00b5\u00a0r\u00cb\u0014\u0082\u00a6\u00fcb\u00e8\u0007\u00c9\u00f1~\u009f}\u00abv\u00f4\u00f7\u00c1\u00f1\u009d\u00a3o\u00a1\u00b5F7\u0089\u00ecj\u00a8[\u00c44<\u00caq`F?\u00a6ev@ea\u000e\u008c\u0000\u00f7\u00c2\u00ce\u0004$\u00d5\u000b\u00f3$\u0007\u00fb\"\u00a1\u0090\u008b /OU\u001c\u00cd\u0010d\u00fc\u001efX\u00d1\u00cf>d\u00e9\u00c3wndI\u00a8\u007fj\u00fc\u00ce\u0017\u000e\u00b4\u00b2\u00c9\u00d9\u00d6Y\u00ec\u001d_\u00b9\u00d8\u00a5\u00b2\u0083>\\s\u00e3h\u0016h\u00b5\u00ee\u00e9]4(\u00cf\u00b2\u0095h\u0088\u00bbl\u0015\u009f\u00ea\u00ea\u0010w'&V\u0014!@\f \u00b6\u00cc\u009d\u009c'P\u008a\u00eaas<\u0087\u00bb\u00c1 \u000b\u00b6\u00a5\u0019\f\u00b7w ZDSJ\u00a2qW\u00caU\u00e2\u00fb\u00e3\u00b5\u00d6\u00ba\u0018=\u008e\u00a4\u009b\u0016\u00a5R$\u008e\n\u0093]k\u0016\u0015\u00c67\u00e3\u000b\u00be\u00ba\b\u00ef\u00dbP\u00fe\u00aee\u0005\u0086s\u00d2\u00b6\u00c0\u00f6\u0017\u00b9G\u00e6\u00f7S\u0093bd\u008c%\u00a3T\u0081\u0004\u00a9v\u0098U\u009f\"\u00a5\u00a7M\u0019\u00aal\u00ba)\u00a6)\u00f9\u00b0\u0006\u00f8\u001fY\u00aa\u00e1\u0017s\u00bdd\u0013\u001d/\u00c8\u00b1\u00ca\u0080\u00a0\u0084\u00ebc){\u00ae\u0000\u00d2\u007fI\u00ea\u000f-\u008a\u00d6)3H\u0087\u00e1bn\u0014\u00bf\u008cu\u00fe\t\u0018MjCA]\u00cc\u00e1L\u0013\u0006\u0094O\n\u00feks\u00c30\u00bb%\u00c7\u0087\u00e1^\u00817\u00b6\u0002\u00f6\u00bb\u00a7;\u00f5o\u0089\u00beU\u000b\u0003g\u00b7\u0093\u00cd!\u00d2=|#y\u0007\u00e5\u00e6\u0087i\u009eXf\u0091\u0083\u00f3\u00d0\u00c6\u0085r\u000b\u009c\u00bfX\u00fd\u009126G\\\u0001m\u00aa\u0000w\u00d9\u008d4\u00de$1]\u0094\r\u00f9J\u00d9\u008b\u00e1\u00c0\u00d9M5\u00bd\u009b\u0013\u000f\u00b2(Ac\u00b3\u00fd\b\f\u00d0\u00d4\u00da\u00f7\u00cc\u0011:\u0087O\u00efm`#s\u0014Zr\u0006\u001f\u0006\u00cdu\u00d0\u00e6\u00a5\u009a?J\u0004]\u00ad\u00df\u00e8'k#\u00c3\u00bbA\u008f\u00d1\u00c1@\u0083\u00c9j\u00deO*\u00f4\u008e\u00de\u001fl[IhW$\u00f2\u001e\u00b06CR\f\u00b4\tPM\u0000S\u0088\u00b0\u00e7\u00d9\u00e0xhf:\u000fc\u0018\u00bcR>t3\u00d4`c\u0093\u00eds\u0088\u00db\u0019\u00ddy\u0093\u00ed\u00c2\u00e7\u00d6\u00d8x\u00a9\u000b:\u0085\u00ba\u0090\u0005@\u00e5\u00dd\u00f2,\u00b2\u00b5s\u0084\u00a3\u001d\u0089\u0088*r\u00ee\u0019>\u00e3[\u0001{\rz\u00d6\u00ce&\u00c3*\u00eb\u00bf\u00d7\u00ca\u0089\u00c0\u00b0Q\u00ba\u001f<\u00a2\u0001\u00bfCL\u0088\u00c8\u00cc\u00c8\u00aekQJ\u00f4\u0098\u0081mE\"f\u008d/\u00e3A1\u009d\u009d/\u0094\u00beN\u001b\u00a5\u0007h\u00df\u008e\u00ad\u00d9\u00ee\u00fc\u0093\u009fI\u00a5\u00aaI\u0087;%\u00cc\u00de\u0086}\u0003"
         .length();
      int var10 = 0;

      label54:
      while (true) {
         var26 = var10;
         var10 += 8;
         byte[] var15 = var12.substring(var26, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var14;
         var26 = var11++;
         long var34 = (var15[0] & 255L) << 56
            | (var15[1] & 255L) << 48
            | (var15[2] & 255L) << 40
            | (var15[3] & 255L) << 32
            | (var15[4] & 255L) << 24
            | (var15[5] & 255L) << 16
            | (var15[6] & 255L) << 8
            | var15[7] & 255L;
         byte var41 = -1;

         while (true) {
            long var49 = var34 ^ var8;
            switch (var41) {
               case 0:
                  var10000[var26] = var49;
                  if (var10 >= var13) {
                     b = var14;
                     c = new Integer[92];
                     protectionSeed = a(32148, 1184497972244363501L);
                     long var0 = 881656139056118518L;
                     long[] var6 = new long[14];
                     int var3 = 0;
                     String var4 = "u\u00d4t+\u00cc\u00c7\u00d8|<\u00e3W\u00d6\u00f0\u00d8A&H\u0002\t\u008291L7\nO\u00b09,\u00f0G\u0011\t.\u000f\u0001\u00a4\u0090\u00c8\u00fefCm\u0082pOcVXw\u00aa\u0083\u00da\u00e0\u00ba\u00d7m\u009c#\u00f3\u00c9\u00d7\\2-_G\u001f\u001e\u00f5\u008e\u009f'\u0097m\u00876\u00eb\u00dd\u0082_G\u00c7I6\u009d\u00f3\u00ab[\"o\u00dc\u00f3$8\u00fd";
                     int var5 = "u\u00d4t+\u00cc\u00c7\u00d8|<\u00e3W\u00d6\u00f0\u00d8A&H\u0002\t\u008291L7\nO\u00b09,\u00f0G\u0011\t.\u000f\u0001\u00a4\u0090\u00c8\u00fefCm\u0082pOcVXw\u00aa\u0083\u00da\u00e0\u00ba\u00d7m\u009c#\u00f3\u00c9\u00d7\\2-_G\u001f\u001e\u00f5\u008e\u009f'\u0097m\u00876\u00eb\u00dd\u0082_G\u00c7I6\u009d\u00f3\u00ab[\"o\u00dc\u00f3$8\u00fd"
                        .length();
                     int var2 = 0;

                     label44:
                     while (true) {
                        int var30 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                        var10000 = var6;
                        var30 = var3++;
                        long var36 = (var7[0] & 255L) << 56
                           | (var7[1] & 255L) << 48
                           | (var7[2] & 255L) << 40
                           | (var7[3] & 255L) << 32
                           | (var7[4] & 255L) << 24
                           | (var7[5] & 255L) << 16
                           | (var7[6] & 255L) << 8
                           | var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var51 = var36 ^ var0;
                           switch (var43) {
                              case 0:
                                 var10000[var30] = var51;
                                 if (var2 >= var5) {
                                    d = var6;
                                    e = new Long[14];
                                    long var17 = b(16798, 2205885330431949388L);
                                    protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(
                                       var17
                                    );
                                    m$$uJywr1ELaEXwvyzZKNXmByxHPtQUn1lJeYl5oURntImh0jFVSwdQNxazF8WyvApj0cuYbnAcHq2XQ654lBrCLx0Hqc2Vz4K7P = (
                                             (int)(b(19075, 7673896357068058968L) - (protectionSeed & a(3192, 6525137882078529852L)))
                                                & a(3192, 6525137882078529852L)
                                          )
                                          << a(30078, 4148323453236916253L)
                                       | (int)(
                                             (protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L))
                                                - b(22154, 6277501430691507551L)
                                          )
                                          & a(3192, 6525137882078529852L);
                                    m$$uEw7EoAI4XEPu9Q9fezgHalSSfw1kLgFLMVYcA4CXyxZHKu52wjGX6CqHrJZL7ftWfb3cTN4haSor2u7BMJiuXMEgiHVBBAOo = (
                                          (
                                                      (
                                                            a(27401, 245203247262838360L) >>> a(8751, 591771049331025732L)
                                                               | a(3964, 3239166221002263158L) << a(25853, 6211736165006811636L)
                                                         )
                                                         ^ protectionSeed
                                                   )
                                                   - (protectionSeed & a(3192, 6525137882078529852L))
                                                << a(18533, 3443549091897445644L)
                                             | (
                                                      (
                                                            a(3964, 3239166221002263158L) >>> a(19475, 6294095704142874955L)
                                                               | a(3964, 3239166221002263158L) << a(32689, 1858221428691024576L)
                                                         )
                                                         ^ protectionSeed
                                                   )
                                                   - (protectionSeed & a(3192, 6525137882078529852L))
                                                >>> a(19839, 2217071992858970168L)
                                       )
                                       ^ protectionSeed << a(31040, 7042940963231906907L);
                                    m$$4aIuwqZyJbzln3gqj1jPeORZD4j3GOQcCZMkwEZfzzdO2XsNQfmhCHgRYarZUffy9CGojXn4CXphqAivYMpajPZf3HKh6LHTU = b(
                                       25475, 3146652819748165716L
                                    );
                                    m$$DT43uEDZG5k7KO9zTn6L3nZFNFND8I9k6uUW0AiKxqvRvvRZN3zReFH8MNpuls1K9CrEqsrubonBUaF7wgEPCaroL6AGYxztw = (
                                             a(5288, 4527141105788113324L) >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L)
                                                ^ protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L)
                                          )
                                          << a(30078, 4148323453236916253L)
                                       | (a(24424, 7271773891915291166L) & a(3192, 6525137882078529852L)) - (protectionSeed & a(3192, 6525137882078529852L))
                                          & a(3192, 6525137882078529852L);
                                    m$$TR96hn58KlRvTiZToTo4a5Us671MS9qd7M7BdUcFL76rhbtGbl63I76WpxA4csNk8m9LHXudAKG5ks2e4ZCrCLDRaeR3KxidT = (
                                          ~(
                                                (
                                                      (a(1348, 4715465167194406967L) & a(3192, 6525137882078529852L)) << a(30078, 4148323453236916253L)
                                                         | a(30682, 6151171735303697056L) >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L)
                                                   )
                                                   - (~protectionSeed & a(3192, 6525137882078529852L))
                                             )
                                             ^ protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L)
                                       )
                                       - (protectionSeed & a(3192, 6525137882078529852L));
                                    long var19 = b(16399, 8142246720192068560L);
                                    m$$UrBd8z9tPnVPIR0A85USPXWz1ptVhnQFrKZQU1Lp2MpDkWP1q3Qi6vrQeLkOmh3vUINZ7MSq6pQpqLM7NPkEbVGPoaQYdbL0z = Double.longBitsToDouble(
                                       var19
                                    );
                                    m$$BUHuKfDhQtRKNhin6NOBMH32xSnfbEVfve5xveGjJNaccRNshi20s5ZUQ7cyN6OzdR7QMnwkmBsVWDVyfoqqBV64ECgnKlKLe = (
                                             (int)(b(9125, 6074211398271522941L) - (protectionSeed & a(3192, 6525137882078529852L)))
                                                ^ protectionSeed >>> a(30078, 4148323453236916253L)
                                                   & a(3192, 6525137882078529852L)
                                                   & a(3192, 6525137882078529852L)
                                          )
                                          << a(30078, 4148323453236916253L)
                                       | (int)(
                                             b(12881, 4917451493785422221L)
                                                - (protectionSeed >>> a(30078, 4148323453236916253L) & a(3192, 6525137882078529852L))
                                          )
                                          ^ protectionSeed & a(3192, 6525137882078529852L) & a(3192, 6525137882078529852L);
                                    m$$hyDiMtzBwFzDvdvuXFuiGzEsbUTb81e3psqsFSgOaSY9lKQRMwrlRVqGnSbvk7nHGXaKko3KIddOqLh5CEjPMjlMNOIfTIqJj = (
                                             a(5365, 465912121835475432L) ^ protectionSeed
                                          )
                                          >>> (protectionSeed & a(6676, 2497473726011367292L))
                                       | (a(16388, 5765011606381266254L) ^ protectionSeed)
                                          << a(12219, 1720273972042656423L) - (protectionSeed & a(6676, 2497473726011367292L));
                                    break recoveredInitializationExit;
                                 }
                                 break;
                              default:
                                 var10000[var30] = var51;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "\u0014+\u00b6!\u0091t\u00dc\u00dej]T\u0099\u000bV\u0010\u00d7";
                                 var5 = "\u0014+\u00b6!\u0091t\u00dc\u00dej]T\u0099\u000bV\u0010\u00d7".length();
                                 var2 = 0;
                           }

                           int var32 = var2;
                           var2 += 8;
                           var7 = var4.substring(var32, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var10000 = var6;
                           var30 = var3++;
                           var36 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }
                  break;
               default:
                  var10000[var26] = var49;
                  if (var10 < var13) {
                     continue label54;
                  }

                  var12 = "\u00a5\u00ff\u00c4{K8\u0084\u0010\u00c4\u00e5\u00f9\u0088\u00f2y\u00a3v";
                  var13 = "\u00a5\u00ff\u00c4{K8\u0084\u0010\u00c4\u00e5\u00f9\u0088\u00f2y\u00a3v".length();
                  var10 = 0;
            }

            int var29 = var10;
            var10 += 8;
            var15 = var12.substring(var29, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var14;
            var26 = var11++;
            var34 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            var41 = 0;
         }
      }
   
}
}

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17739;
      if (c[var3] == null) {
         c[var3] = (int)(b[var3] ^ var1);
      }

      return c[var3];
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 31710) & 32767;
      if (e[var3] == null) {
         e[var3] = d[var3] ^ var1;
      }

      return e[var3];
   }

   private static void a() {
      f[0] = "JUGUbNT]]\u001a/TNWDF>^N@\u001fq4^CAE[>H";
      f[1] = "<\"V=gU\"*Lr*O8 U.;E87\u000e\b!R3\"D\u001a(C\",R%";
      f[2] = "\n\"{\u0004\u000f>\u0014*aKB$\u000e x\u0017S.\u000e7# Y.\u00036y\nS\u0018\u00051{\fB.";
      f[3] = "g\b(wB)l\u000798?<~\u001d;{";
      f[4] = long.class;
      g[4] = "java/lang/Long";
      f[5] = "D;,kFRD;;7J]^p;)JHY\u0001nv\u0013";
      f[6] = "\fWI1T\u0004\fW^mX\u000b\u0016\u001c^sX\u001e\u0011m\b,\u000b\\";
      f[7] = int.class;
      g[7] = "java/lang/Integer";
      f[8] = "=\t\u001f>\u001e~=\t\bb\u0012q'B\b|\u0012d 3Y#@/";
      f[9] = "{\u0002~H\b\u0019u\u000b9@\u000f\u00028\nt\u0001\u00142N\u0013'j1Bf/\u0005\u0015\u0000<U4*G17\\>f\u0011\tO%!?P\u00197d1\u0007G%E'\u0013%\u0015-5&Q\u0001t'Af\b&L Oz\u001e\u001f\u0013\u0010!q_\tU;%_\u0006g_\b\u0015&>\u0007APGN3:W,Ay&%\u0017\b3'\u0011\u0000GX";
      f[10] = boolean.class;
      g[10] = "java/lang/Boolean";
      f[11] = "\u00122C]\u0006;\f:Y\u0012K!\u00160@NZ+\u0016'\u001b\u007fG#\b?PHI,\u00146sI\\;\n6";
      f[12] = "IB\u0011#!nWJ\u000blinM@\u0013+`u\re\u0012,loJL\t";
      f[13] = "K&u\u00198iU.oVpiO$w\u0011yr\u000f\u0014v\bfpH\"q";
      f[14] = "h\u0019A@#\u0012v\u0011[\u000fn\bl\u001bBS\u007f\u0002l\f\u0019du\u0002a\rCN\u007f";
      f[15] = "\u0011Y\u0012\u0005\r\u000f\u001fPU\r\n\u0014RQ\u0018L!#\u000byY\u0004/V3Qy[\b'\u0013Xm\u000e*XJ{X\u0003\u001d1\u000e\u000bK\u001cQ\u000e\u001eOT>-%2ZZ/&/>\u000bI\u0002&/$x[\u0002\u00053\u000f]h/%79KUP))-^W).WN[T>R9\blv\u0004\u0003\u0006Hi\u000b%(\u0005(\u0005y%%";
      f[16] = "$V\u000fCk\u0013/Y\u001e\f\u0001\u0010;U\u0015G";
      f[17] = double.class;
      g[17] = "java/lang/Double";
      f[18] = void.class;
      g[18] = "java/lang/Void";
      f[19] = "W~\\|Kr\\qM3,pIzMx\u0017";
      f[20] = "e\u0006xA_qn\ti\u000e#ha\toB\u001dx";
      f[21] = "\u0003G\u001a5mS\u000fCF=iUOC\u001e9wHOC\u001e9wH\u0012\b*0v_\ne\u0000=w[\u0004c\u001e9wH";
      f[22] = "r=r/69l5h`T%k(";
      f[23] = "\f@$P\u0005e\u0000DxX\u0001c@T\"P\u001dy@c3M\u0005o\u001cc:V\u0012a>N%";
      f[24] = "\t>w@({\u00176m\u000fKo\u0013";
      f[25] = "3\tZ\u0001\u001cx8\u0006KN}v3\rO\u0014";
      f[26] = "buDkKal|\u0003cLz!}N\"WJWd\u001dIr:\u007fX?6CDLC\u0010drOEI\\2J7<V\u0005sZO}F=df=>d\u001f6nM?&;Wd9\u007f\u007f\u001coc7ci%0SYh(3vx]Fq]|Km?I=b\u0013?WD\u0000to9`Q\u001f4KK>f:d\u001b*b4NRjWlJ_hv`fx\u0001gJgzV3WOJ}D\f2G{=T)WVJa`\u000bvUOLw'w\u0011g{e06W?xs0?ucBS3L\u0012]{'\u001foulj_9\u007fsV^B\u0007HAeUc'isz\\v\u001cu\u00159AR\u0003K";
      f[27] = "x\fa\u001fvax\fvCznbGv]z{e6&\u0004(:";
      f[28] = "JD/n7\u0006JD82;\tP\u000f8,;\u001cW~hvk_";
      f[29] = "\\0-\u001f^>\\0:CR1F{:]R$A\nk\u0007\u000bg";
      f[30] = "#vz yg#vm|uh9=mbu}>L<< 6";
      f[31] = "T\u0016whM\u0016T\u0016`4A\u0019N]`*A\fI,5~\u0016M";
      f[32] = "9],7nL2R=x\tT6N;4,E";
      f[33] = "v;\u0011y3Kh3\u000b6TJy(\u0006lrL";
      f[34] = "Q\u0006\u0012\u007fA\u001aZ\t\u00030\u001d\u0013]I7q\t\u0002i\u0002\u0002{\u001d\u0013U\u0004\u0001";
      f[35] = "#6cN\bh#6t\u0012\u0004g9}t\f\u0004r>\f%XT9";
      f[36] = "l+VM_D`/\nE[B ?PMGX \u001aEMY";
      f[37] = "@3A\u0003C\b@3V_O\u0007ZxVAO\u0012]\t\u0007\u0015\u001cW";
      f[38] = "\u001f[z4M+\u001f[mhA$\u0005\u0010mvA1\u0002a?#\u0012q";
      f[39] = "\u0001_MN0N7zMN'\u0012;uW\u0005'\f;`PtvXh%\u0018";
      f[40] = "55]=%\u0005>:LrF\b+<";
      f[41] = "6WK#.\u00136W\\\u007f\"\u001c,\u001c\\a\"\t+m\t>r";
      f[42] = "d\u000ec6\u0003Yd\u000etj\u000fV~Ett\u000fCy4% ^\u0006";
      f[43] = "9T1\f#+}X=\u000e\u001bviZl\twD=\u001e6P#\u00139D1\bjzu\\e_\u001b";
      f[44] = "I#\r\u00195WJ,\u001b\u0012LIC\">\u0001(UH^]\nqNT7\u0011\u0012%\u0019%";
      f[45] = "\u00166E\u0013H\"R:I\u0011p\u007fF8\u0018\u0016\u001cM\u0012|@AN\u001a\u0016&E\u0017\u0001sZ>\u0011@p'Yy\u001aIHcUu\u0018q";
      f[46] = "Ygvx1?\u0011c=(N/\u001et~*(8?oa*\u000b%\u0007je<N\u007f_7n8r|\u0007\u007f;G";
      f[47] = "\bR\u0003\f)!\bF\u0013\u001fV-^U\u0019\t:\u001f\t\u0016H^mH\u000fM\u0015\u0004i*S@\u0005\u0011V";
      f[48] = "A\u001dQ7QpI\rHe.$C\u000bA`B\u0016\u0017O\u001b9\u0016A\u0013\u0015\u001ca_(_\rH6.";
      f[49] = "]v\u0005\u0016-ZJ\u007f\u0016IBUUw\u0003(\"]I8\u0014J~AT|\u007f";
      f[50] = "95%J\b\bzq8\u0010jC,`$H\u00068!e2\u0011\u0001Z}y/Uj";
      f[51] = "W\u0006\u0000\u0016\u0015K[\u0016\u0012\u0013{\u001cU\u0013iI\u0015\u0004\u0006\u0014\u000b\u0015\t\u0019B\u007fWX\u0017\u000bZ\u0001\u0014[\u0004L9";
      f[52] = "\u0013yC\u0005u!JxA\u0000\u0007}S,V\u0006{qD!R\u001aca#wDOd-R(\u0007\u0019i\u0010\u0013yC\u0005u!JxA\u0000\u0007";
      f[53] = "+)qb\"X?=~+@m\u0006*BK!T-1.@}\u0006<\u0012L^\u007ff\u001b5wa%\u0007\u007f\u0012th1\u0007\u001b\u0012)z\td3\fC'?f\u000b\u001fzq=[\u0000ly&\u000eR\f5\\`\fE\u001b=NF\u0018D\u001d\u0002\"P\u0004Z\u0002mq`2Q~\u0011tG\u0010y,kBA\u0000T\b\u0015c#\u0000O\"\u001eS\u001a{\u0003{8l&x[3m\u0013'\"\u0002$#zk:VsR";
      f[54] = "Azu\u001dv\u001eChv\u0018\u0011\u0019S/FhK\u0004\u0013A*@V\u0016\"ETuM\u001e3~qU]\u0019A\u007fnXM9\u0000FozA@/D)E-\u00120z/BS,NcRdX'8^(wiE\u0013rLyq3#~n\u001fK'/B\\`o\r'I&I!5@Ep~\u007f2&OuKN%\"E\\',\u001eBegN`\u0006\u00162\u0016\u001asA\u0019r\u007fVk\u0015N\u0003+E,\u001a\u000ejg]xM\u007f";
      f[55] = "k\u0006h\u001avXc\u0016qH\t\fi\u0010xMe>=T\"\u00145i9\u000e%Lx\u0000u\u0016q\u001b\t";
      f[56] = "}\u0019\u0019y\u00170cN\u001ab~ld\u001f\tq\u0002jbr\u0016i\u00043w\u001b\u0001`\u0017l\u0018";
      f[57] = "\u000e[{\u000f\u0000j\u0006O+\u0010l2\u0004N!\u000b\u0000\u0000P\byTRW\u0013]#Q\u000b4PJ*\fl";
      f[58] = "\u001dw<1F\u001bY{03~FMya4\u0012t\u0019=9mO#\u001dg<5\u000fJQ\u007fhb~\u001eB8g\"\u0017RZl0SCA\u001dcp:\u000fYI4\u0001n\f\u001eB=9*\u0000\u0012@\u0005";
      f[59] = "*A*O^inM&Mf4zOwJ\n\u0006.\u000b-\u0013ZQ*Q*K\u00178fI~\u001cf";
      f[60] = "M\u0013\u001fy\u0002LA\u0003\r|l\u0013_\u0007\f/\u0010\u0015Yj\u00137\u0016LL\u0003\u0004>\u0005\u0013#";
      f[61] = "\f{h\u0017q\u0013Hwd\u0015IN\\u5\u0012%|\b1mDv+\f{h\u0017q\u0013Hwd\u0015I\u0016C47MqRO85u,@[h<H2\u0017XsU";
      f[62] = "\u0007\u001eO:)\u0004\u000f\u000eVhVY\u0005\u000fRp7\\\f\u0015Mg\u0018O\u000f\u0011{m0ZhO\u00033<JTL[{i5\u0007\u001eO:)\u0004\u000f\u000eVhV";
      f[63] = "\u0017\u0013Szs:\u0006\u0018Rx\rm\u0015\u0016hucsG\u0001\n)\u007fn\u0003j\b{|=\u0013\bTgayx";
      f[64] = "v\u0003FF`zv\u0017VU\u001fv \u0004\\CsDvA\u0002\u001c \u0013p\u001a\u0001Bnz<\u0002U\u0015\u001f";
      f[65] = "\\H\u007f\u0003-\u0006KAl\\B\u000fPBCP2\u00139\u0007tQ<\fGDwB{o";
      f[66] = "L\u007f\u0013\"B4Do\np=`Ni\u0003uQR\u001a-Y,\u0006\u0005\u001ew^tLlRo\n#=";
      f[67] = "J\u0000\u0007}F$F\u0010\u0015x(`I\u001c\t<E^M\u0002\u0012BHtUF\u0005 \u0014hH\u0002n";
      f[68] = "jz\u001ew%ihh\u001drBnx/8\u0006\"I;a7\"xk\u00053$w!Y0D\u001f6~mn?\u0016\n\u000eL\u000e\\1\u0010>GdNAq!2dd2\r%H(; &=d+;')\u0005q\u0010H@7\bjjf\u0011q<O\f}\u001b/8P\u0018>\u0010\u0014.Neg/\u0014\u0002W\u000eX9\u0016\u0005O\u0012h9M%bn`\u0011p-v>\u007f}&>{5e\u000f?+04\u0003";
      f[69] = "q!ab\\25-m`do!/<g\b]ukf>_\nq1af\u0015c=)51d";
      f[70] = "\u001fP#>T*\u0007\u000bd{kr\tNze\u0007@^\u0002'=k*\u0006\u000f|s\u0002f\u001e[+\u0002VuYTkk\u001am\r\u0003\u001a~\u000bi\u001d\\g;\u000f._2$s\u0007i\u0007Lgp\u0014.dUs8\b{Y]gh\u0017\u0017";
      f[71] = "\t(\u001c.\u0000\u0006\u001csF5l\u000e\u0004\u007fN\u001e\r\u0016\u0018EF\u0018\u000b\u0017\t}LTWVZs^hT\u000e\u0012&!?WU\u001fr\u0011o\nQ\u000f\u0019";
      f[72] = "?\u000e\u001f<zq=\u001c\u001c9\u001dv-[MfDb@\u0012\u001aY#*z\u00182xy]:*\u001b@Q/e\u0007\u00057qt^M\u0018@rm8\u001a\"el}]\u0006\u0000dO}B0C\\Pp`\r#d!ih6\u0016jq-]\u0005ET|o\u007f0\u0007i@M\u007f\u001d\u001a9RK1\u001a$[gB^\u0015 ~FrOG\u001f\u0006~u9\fLxb+:I|8l\u007f\u007f\u0014\u0002{ol8w";
      f[73] = "\u000f`7]\u0001\u0017\u0013>4\u00181\f\u0001zoA]>V86\u0018\ri\b`7DC\f\u0006:p[1W\u001djqEO\u0014\u001ey6&";
      f[74] = "Cs)\u0010 SAa*\u0015GTQ&\u000f\u0010{K#v\u0003sxcFA3D?W'Qrr\u0018r#Gpt\u0000m03\u0010o\"O\u0010w\u0006r {\u0001X\u0005C7p-0wz|w7a!D-mBV(d}kCs\f\u001b\u0001\u007f'w6t\u001dk\u0000d\u0006k:\u000b\u001b:\u000fZ&\f\u0003{\u000e\u00167o/t\r*zS@l;C6K\u0014;JA;A\u001cl8X.\n\u001d\n";
      f[75] = "v9\u000b\u001f$sjg\bZ\u0014hx#S\u0003xZ/a\t^+\rw?\b^v3o8I\u001c\u0014";
      f[76] = "9)\u0006\u007fhG:&\u0010t\u0011F<0\u0016cVVUi\t3wI<%\u0011g 89)\u0006\u007fhG:&\u0010t\u0011";
      f[77] = "fw`a\t1z)c$9*hm8}U\u0018?.h'\u0003Oa+$%Yp|~$p9qt}&yG2wna\u001a";
      f[78] = "AHs\u001aso\\Ph@\u001fyJN\u0019Bqg\u0018Y{\u001emz\\2";
      f[79] = "\u001c\\3*P&\u0010L!/>c\u0013W7\u0015\u0003zOC+|Ob\u001b\u0014Z";
      f[80] = "= \u0004\u0007;>!~\u0007B\u000b%3:\\\u001bg\u0017dx\u0006E6@`7P\u0002h>#4CE\u000b";
      f[81] = "DxeM\u001b/UsdOeoV}^B\u000bf\u0014j<\u001e\u0017{P\u0001>L\u0014(@cbP\tl+a0SZ|I=,N\u001e\u0017";
      f[82] = "r\nM\tpAq\u0005[\u0002\tDs\tM\u0002rS\u001eJBEoOw\u0006Z\u00118>#\u0015\u001d\u001exWo\rII\t";
      f[83] = "S\bM\u0011\u0000\u0000P\u0007[\u001ay\u001bX\nM\u001b\u00058Y\u0018j\u0001\u0005\u007f\u0002\u0017\u001d\u0006\b\u0016N\u000fIQyB]HF\u0011\u0010\u000eE\u001c\u0011`";
      f[84] = "NV\u007f\u0015-{LD|\u0010J|\\\u0003r\u0012\ng\u0001s!P\bw\u0010\u0016mN\u0016P\tFeizd5cwW\u0013Z>CP\u0012\u0015'2RwRqU \u0010\"VtB\u000br~i\f{,lVN\u000bAKOyapX*te\u0013rRHoG@\u0015x<sxQ\u0007'0ECT(z\bQ~m\u0014rAM}/w{MImF;c\u0019\u001e\u001c\u0012($\u0016^u^0pA/!Mw\u007f\u0001FmU#(pD`_+\u007f\u0002]u\u0014*\u0019";
      f[85] = "b\"\u0006*s+sn\b,B$/>3{#~sB2$\b\u001aB{?=\u0019&^V\r)?+J)K\u0004\r\u0006:W:\u001c\u000f=2k)\u001ar\u001aZw\u0012\u0005(/y,82\u0006>S\"H\u0012?\nc`\u0016~0}R\u007f9|2\u0006H[\t\u0005=:y\\=,2\u0001IJ:\t,8NM\u0014\u0013\u0007\u0019[V\u0012C\u007f3>pL{;?2rt";
      f[86] = "}b'&y\u0017\u007fp$#\u001e\u0010o7\u0007r|%.Y|{B\u0017xj|E%\u001a;a$[R\r\u0019r>#\"J$!\u0001-Z\u0005?D\u000fnnO\u001by%S/\u001a.p4&a.y%\r^R\u0016?C\u000bY^',Z:,\"(\u0011I/Ee,,&\u0007Z[\u0004{j)$y8\u0012e:%n\u0012\u001fW#\u001c#\u0017~}5uo\u000f**D\"o\u0019=x:al\nz\u001b";
      f[87] = "!'g(N1\"wd618.b<=]\nz#gf\t]~|a<@42d5k1`!#:+X,9wmZ\f?~x-3@'*/\\gS`%o5+K4r\u001e";
      f[88] = "8z3\u000fjx<l}\rRp-am\f>B{-7Zh\u0015~la\u00151k=orRR";
      f[89] = "3d&hbTje$m\u0010\u001e~\"&wa,x+8x\u0010Tl!=sl\u0005`c,\u0013!\u0014x\"d\"i\u001fe1^#.\u001dx(oz/\u001f}Z";
      f[90] = "[^(vCVRQ40<]ARP7^\u0005FE9{FQ\u00114mh\u0001^Q]!pU\t \t27ZIIE*c\r8";
      f[91] = "MN\"E\u001e[NA4Ng^LM\"N\u001cIkB3Y\u001c$\u001cQrR\u0016MPI&\u0005g\u0019C\u000e)E\u000eU[Z~4";
      f[92] = "Qj[\by_Im\u001aJ\u001b\u0004^v\u0000Uw6\n7_\f*a\r{\fLx\u001fNx\u001f\u000b\u001b";
      f[93] = "\u0004s4Nd!\u0003t]Gdg\".;Nmu%/'L`t4?0Jtd\u001e5]]8w\u0018qfF2 yv$M8}\u000b0,Js\u0018";
      f[94] = "F\u0019plD\rD\u000bsi#\nTLq+\u001b*2)w\u000eZ?5$L9dP<\u001al(\u001b0\"\u001f\"9@WA.Hom\u0015\u0011\u0012Nix\u001f3>X\u001c}3C\u0019|?\u001a53?a+C\u000e\u0007?+\u000fLV&$u9eQ\u0011\u001fo;\u00120!\u001cb4D>\u0016\u001bm\u001fsS(\u001b}\u001aDQ$\u0019uV\u001e\u001dE\u0002+nZ\u0011I\u0000\u0013hR\u0003\u0006\u0003m+Q\u0010A`.4\u001e\t\t\tb,J^x\u000bo&B\t\n\u0012zmCo";
      f[95] = "fB^%LSbT\u0010't[sY\u0000&\u0018i'\u001fZ|H>#G]'\u0005Wo_\tpt\u0003|\u0018\u00060\u001dOdLQAI\\#C\u0011(\u0005Dw\u0014`\"\u0012\u0006e\u0015\u001e>L\u0005 %";
      f[96] = "W4\u001d\u001b\u0004E_ M\u0004h\u001d]!G\u001f\u0004/\tg\u001f@TxI:E\u001e\u0011\u0017N\"X\th";
      f[97] = "\u0019rc=~j_zdv\u001bc@vs`|gF\u000bdpkyFy}e x ";
      f[98] = ")8\u0018[QG4\"\b\n*C)9 UMG'>j_SE{+TSCW~E";
      f[99] = "tJYA|\u001e7\u000eD\u001b\u001e@m\u000eDY\u001eNb\u0005\u0000N|\u0012~\u0018D%";
      f[100] = "s\u001eg\u0001b\u001fs\nw\u0012\u001d\u0013%\u0019}\u0004q!rT&^\u001d\r*\\!\\ \u0015q\u001bdc";
      f[101] = "/\u0015\u001c<sW>\u001e\u001d>\r\u0015-\t@-`o \u0002Vlf\r|\u001eK(\r\u000f.\u001d\u00188oS2\u0000\\S";
      f[102] = "+)T$\u0005*m!So`5b=Sh\u001c5\u0012=Vv\u001b5ihItQXy,Ht\u0006*`9\u0003u`";
   }

   record MioType1597(BlockPos a, int b) {
      Box m$$PCNPmoqMa8BcRkh1bg24pMgaUFIePQbHTEHfscwqkiJzUx1VB0dYlPIWI5Fbu0GcROBMoQ9AvOch08sSsmpvLJoN3Rs2d2lHB() {
         BlockPos var1 = this.a;
         Vec3d var10000 = Vec3d.of((Vec3i)var1);
         double var7;
         double var5 = var7 = this.b;
         double var3 = this.b;
         Vec3d var2 = var10000;
         return Box.of(var2, var3, var5, var7);
      }
   }

   record MioType1598(List a, boolean b) {
   }
}
