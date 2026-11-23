package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.WorldChunk;

public final class MioType0982 extends MioType1662 {
   private final Set m$$4mf3FYAiu4bylqfX7S3qg1fXl0oD40vOwievTfs40MpF5gNnpmf8J7TJD4IywtSCT5mdHvVzIWAowkqNDMM5L5dix289O9WHO = new HashSet(500);
   private final Set m$$9aLSAxN9kfPckRu1vnzotVSPRHremmfhJ6ICZ5pB8rM3LLpjR0fRQL5IDn1zi2ROZtnROShfoHLRCaBdKdLJdxrbu4FsJG7ke;
   private static int protectionSeed = -1809672004;
   private static final long[] f;
   private static final Integer[] g;
   private static final long[] h;
   private static final Long[] i;
   private static final Object[] p;
   private static final String[] q;

   public MioType0982(NewChunksModule var1) {
      super(var1);
      HashSet var2 = new HashSet();
      this.m$$9aLSAxN9kfPckRu1vnzotVSPRHremmfhJ6ICZ5pB8rM3LLpjR0fRQL5IDn1zi2ROZtnROShfoHLRCaBdKdLJdxrbu4FsJG7ke = Collections.synchronizedSet(var2);
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(WorldChunk var1, ChunkPos var2) {
      int var7 = 749854947;
      ChunkPos var6 = var2;
      MioType0982 var5 = this;
      var5.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var6, var7);
      int var10 = -1586731880;
      ChunkPos var9 = var2;
      MioType0982 var8 = this;
      if (var8.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var9, var10)) {
         ChunkPos var12 = var2;
         Set var11 = this.m$$9aLSAxN9kfPckRu1vnzotVSPRHremmfhJ6ICZ5pB8rM3LLpjR0fRQL5IDn1zi2ROZtnROShfoHLRCaBdKdLJdxrbu4FsJG7ke;
         var11.add(var12);
      } else {
         int var15 = 752230937;
         WorldChunk var14 = var1;
         MioType0982 var13 = this;
         var13.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var14, var15);
         synchronized (this.m$$4mf3FYAiu4bylqfX7S3qg1fXl0oD40vOwievTfs40MpF5gNnpmf8J7TJD4IywtSCT5mdHvVzIWAowkqNDMM5L5dix289O9WHO) {
            Set var10000 = this.m$$4mf3FYAiu4bylqfX7S3qg1fXl0oD40vOwievTfs40MpF5gNnpmf8J7TJD4IywtSCT5mdHvVzIWAowkqNDMM5L5dix289O9WHO;
            Predicate<BlockPos> lambdaLocal17 = this::m$$5JtxpqSmGVeRLjtXAbMMLWBr0493VIFnbMnXD4Hklu5gaj9n4iCFUb6IvaqADYNbXwyyCNM8erpnLR1Ag6Xb06Fy5sHgnn55l;
            Set var16 = var10000;
            var16.removeIf(lambdaLocal17);
         }
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208 var1) {
      MioType0042 var7 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$AQZTmB7PYUeHEW5z8wQCwi4OGHX7ztKOAuAtIaJDQ2A9cwH8PZ2DzGhlIzBi5FnFdBoJcHFPFcWGLgMgcIVmEu60p6RYOE8mE;
      Color var2 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Color)var7.getValue(), 100);
      synchronized (this.m$$4mf3FYAiu4bylqfX7S3qg1fXl0oD40vOwievTfs40MpF5gNnpmf8J7TJD4IywtSCT5mdHvVzIWAowkqNDMM5L5dix289O9WHO) {
         Set var8 = this.m$$4mf3FYAiu4bylqfX7S3qg1fXl0oD40vOwievTfs40MpF5gNnpmf8J7TJD4IywtSCT5mdHvVzIWAowkqNDMM5L5dix289O9WHO;
         Iterator var4 = var8.iterator();

         while (true) {
            Iterator var9 = var4;
            if (!var9.hasNext()) {
               return;
            }

            Iterator var10 = var4;
            BlockPos var5 = (BlockPos)var10.next();
            Box var10000 = new Box(var5);
            int var12 = -303994655;
            Box var11 = var10000;
            if (MioType0626.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var11, var12)) {
               ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var21 = ((Entity)var13).getEyePos();
               BlockPos var14 = var5;
               Vec3d var10001 = var14.toCenterPos();
               int var17 = -701744804;
               Vec3d var16 = var10001;
               Vec3d var15 = var21;
               float var22 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                  var15, var16, var17
               );
               int var18 = 1132462080;
               if (!(var22 > 256.0F)) {
                  MioType1208 var19 = var1;
                  MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var19.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7(), var5, var2
                  );
               }
            }
         }
      }
   }

   @Override
   public void m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI() {
      super.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
      synchronized (this.m$$4mf3FYAiu4bylqfX7S3qg1fXl0oD40vOwievTfs40MpF5gNnpmf8J7TJD4IywtSCT5mdHvVzIWAowkqNDMM5L5dix289O9WHO) {
         Set var3 = this.m$$4mf3FYAiu4bylqfX7S3qg1fXl0oD40vOwievTfs40MpF5gNnpmf8J7TJD4IywtSCT5mdHvVzIWAowkqNDMM5L5dix289O9WHO;
         var3.clear();
      }

      Set var4 = this.m$$9aLSAxN9kfPckRu1vnzotVSPRHremmfhJ6ICZ5pB8rM3LLpjR0fRQL5IDn1zi2ROZtnROShfoHLRCaBdKdLJdxrbu4FsJG7ke;
      var4.clear();
   }

   @Override
   public boolean m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB() {
      MioType0042 var1 = this.m$$SoXTGR12nqSYCMI6tdU6Wfed0ukFg859btyo3X9ow3HhkJx2g5hrCZTKeTIKhTLqBoRUlSxZKoTCJjM1BYLGwIjvhomHLU8cu.m$$F2juiQoCHTfpK7Scmk3ALjDfHTzrzyF2OevSmmQHRIAoEf43fBLVMPwJ3JYMsVTtihW0t3Kms0OGzBOr8Wxk6naCZwYYfJ6vD;
      Boolean var2 = (Boolean)var1.getValue();
      return var2;
   }

   private boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(ChunkPos var1, int var2) {
      Type var7 = Type.HORIZONTAL;
      Iterator var3 = var7.iterator();

      WorldChunk var15;
      do {
         Iterator var8 = var3;
         if (!var8.hasNext()) {
            return false;
         }

         Iterator var9 = var3;
         Direction var4 = (Direction)var9.next();
         Direction var10 = var4;
         int var10002 = var1.x + var10.getOffsetX();
         Direction var11 = var4;
         ChunkPos var5 = new ChunkPos(var10002, var1.z + var11.getOffsetZ());
         int var14 = var5.z;
         int var13 = var5.x;
         ClientWorld var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         WorldChunk var6 = ((World)var12).getChunk(var13, var14);
         if (var6 == null) {
            break;
         }

         var15 = var6;
      } while (!var15.isEmpty());

      return true;
   }

   private void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(ChunkPos var1, int var2) {
      Type var7 = Type.HORIZONTAL;
      Iterator var3 = var7.iterator();

      while (true) {
         Iterator var8 = var3;
         if (!var8.hasNext()) {
            return;
         }

         Iterator var9 = var3;
         Direction var4 = (Direction)var9.next();
         Direction var10 = var4;
         int var10002 = var1.x + var10.getOffsetX();
         Direction var11 = var4;
         ChunkPos var5 = new ChunkPos(var10002, var1.z + var11.getOffsetZ());
         ChunkPos var13 = var5;
         Set var12 = this.m$$9aLSAxN9kfPckRu1vnzotVSPRHremmfhJ6ICZ5pB8rM3LLpjR0fRQL5IDn1zi2ROZtnROShfoHLRCaBdKdLJdxrbu4FsJG7ke;
         if (var12.remove(var13)) {
            int var16 = (int)(-1589586568L ^ var2 >>> 8);
            ChunkPos var15 = var5;
            MioType0982 var14 = this;
            if (var14.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var15, var16)) {
               ChunkPos var18 = var5;
               Set var17 = this.m$$9aLSAxN9kfPckRu1vnzotVSPRHremmfhJ6ICZ5pB8rM3LLpjR0fRQL5IDn1zi2ROZtnROShfoHLRCaBdKdLJdxrbu4FsJG7ke;
               var17.add(var18);
            } else {
               int var21 = var5.z;
               int var20 = var5.x;
               ClientWorld var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               WorldChunk var6 = ((World)var19).getChunk(var20, var21);
               if (var6 != null) {
                  int var24 = ((1954475643 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (1954475643 - (protectionSeed ^ var2) ^ var2 + 31) << 19)
                     ^ -1809671987;
                  WorldChunk var23 = var6;
                  MioType0982 var22 = this;
                  var22.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var23, var24);
               }
            }
         }
      }
   }

   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(WorldChunk var1, int var2) {
      int var8 = ((2014287102 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var2) & 0xFF);
      WorldChunk var7 = var1;
      MioType0982 var6 = this;
      List var3 = var6.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var7, var8);
      List var9 = var3;
      if (!var9.isEmpty()) {
         synchronized (this.m$$4mf3FYAiu4bylqfX7S3qg1fXl0oD40vOwievTfs40MpF5gNnpmf8J7TJD4IywtSCT5mdHvVzIWAowkqNDMM5L5dix289O9WHO) {
            List var11 = var3;
            Set var10 = this.m$$4mf3FYAiu4bylqfX7S3qg1fXl0oD40vOwievTfs40MpF5gNnpmf8J7TJD4IywtSCT5mdHvVzIWAowkqNDMM5L5dix289O9WHO;
            var10.addAll(var11);
         }
      }
   }

   public List m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(WorldChunk var1, int var2) {
      ArrayList var3 = new ArrayList();
      ClientWorld var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      int var4 = ((WorldView)var18).getBottomY();
      int var20 = (1050774819 ^ var2 >>> 4) - -1351246580 ^ protectionSeed & var2;
      MioType0406 var19 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      MioEnum1200 var21 = var19.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var20);
      int var5 = var21.m$$GPnbVS9PPHQGV8R5X62isqWrN5VOVMOOngn6pqF39jTYcyioFP5ErPFCulirjnluWDGRA0NZvlxdQhJAVN2GxdCo1Sg175RkA()
         ? ((-735079130 + var2 >>> 15 | -735079130 + var2 << 17) ^ var2 >>> 4) - protectionSeed
         : (65716 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 0;
      WorldChunk var22 = var1;
      ChunkPos var23 = ((Chunk)var22).getPos();
      int var6 = var23.getStartX();
      WorldChunk var24 = var1;
      ChunkPos var25 = ((Chunk)var24).getPos();
      int var7 = var25.getStartZ();
      Mutable var8 = new Mutable();
      Mutable var9 = new Mutable();
      Mutable var10 = new Mutable();

      for (int var11 = 0; var11 < ((-615430046 + var2 >>> 5 | -615430046 + var2 << 27) ^ var2 >>> 8) - protectionSeed; var11++) {
         int var12 = 0;

         while (true) {
            int var26 = 1006706264;
            int var10001 = (Integer.reverseBytes(var26) ^ var2 - 37) + 43 << 16;
            int var27 = 1006706264;
            int var28 = (var10001 | (Integer.reverseBytes(var27) ^ var2 - 37) + 43 >>> 16) ^ -1809671963;
            if (var12 >= Integer.reverse(var28) - 37) {
               break;
            }

            for (int var13 = var4; var13 <= var5; var13++) {
               var10001 = var6 + var11;
               int var32 = var7 + var12;
               int var31 = var13;
               int var30 = var10001;
               Mutable var29 = var8;
               var29.set(var30, var31, var32);
               Mutable var34 = var8;
               WorldChunk var33 = var1;
               BlockState var35 = var33.getBlockState((BlockPos)var34);
               if (((AbstractBlockState)var35).getBlock() == Blocks.CAVE_AIR) {
                  for (Direction var17 : Direction.values()) {
                     Mutable var36 = var8;
                     var10001 = ((Vec3i)var36).getX();
                     Direction var37 = var17;
                     var10001 += var37.getOffsetX();
                     Mutable var38 = var8;
                     int var10002 = ((Vec3i)var38).getY();
                     Direction var39 = var17;
                     var10002 += var39.getOffsetY();
                     Mutable var40 = var8;
                     int var10003 = ((Vec3i)var40).getZ();
                     Direction var41 = var17;
                     int var45 = var10003 + var41.getOffsetZ();
                     int var44 = var10002;
                     int var43 = var10001;
                     Mutable var42 = var9;
                     var42.set(var43, var44, var45);
                     Mutable var49 = var10;
                     Direction var48 = var17;
                     Mutable var47 = var9;
                     MioType0982 var46 = this;
                     if (var46.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var47, var48, var49)) {
                        Mutable var50 = var9;
                        BlockPos var52 = var50.toImmutable();
                        ArrayList var51 = var3;
                        var51.add(var52);
                     }
                  }
               }
            }

            var12++;
         }
      }

      return var3;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Mutable var1, Direction var2, Mutable var3
   ) {
      Mutable var10 = var1;
      ClientWorld var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var11 = ((World)var9).getBlockState((BlockPos)var10);
      if (((AbstractBlockState)var11).getBlock() != Blocks.AIR) {
         return false;
      }

      Direction var14 = var2;
      Mutable var13 = var1;
      Mutable var12 = var3;
      var12.set((Vec3i)var13, var14);
      Mutable var16 = var3;
      ClientWorld var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var17 = ((World)var15).getBlockState((BlockPos)var16);
      if (((AbstractBlockState)var17).getBlock() == Blocks.AIR) {
         return false;
      }

      for (Direction var7 : Direction.values()) {
         if (var7 != var2) {
            Direction var18 = var2;
            if (var7 != var18.getOpposite()) {
               Direction var21 = var7;
               Mutable var20 = var1;
               Mutable var19 = var3;
               var19.set((Vec3i)var20, var21);
               Mutable var23 = var3;
               ClientWorld var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               BlockState var24 = ((World)var22).getBlockState((BlockPos)var23);
               Block var8 = ((AbstractBlockState)var24).getBlock();
               if (var8 == Blocks.AIR || var8 == Blocks.NETHER_WART_BLOCK) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private boolean m$$5JtxpqSmGVeRLjtXAbMMLWBr0493VIFnbMnXD4Hklu5gaj9n4iCFUb6IvaqADYNbXwyyCNM8erpnLR1Ag6Xb06Fy5sHgnn55l(BlockPos var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var3).getEyePos();
      BlockPos var4 = var1;
      Vec3d var10001 = var4.toCenterPos();
      int var7 = -701744804;
      Vec3d var6 = var10001;
      Vec3d var5 = var10000;
      float var2 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var6, var7);
      int var8 = 1132462080;
      return var2 > 256.0F;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         7352000511389434729L,
         -2553403924123412682L,
         5554160577513097670L,
         2706600866258816702L,
         -1898644667793421149L,
         2469030801125612387L,
         -596630602652452808L,
         -5178404743537981035L,
         -1318959061986193992L,
         2887541158548909864L,
         -4640557827998527444L,
         -7849428836686699559L,
         -3648638846590628417L,
         6340862559912874214L,
         4672877066951011330L,
         6891030766218770883L,
         8785632183523972071L,
         -5046945912920960797L,
         5297943147384147439L,
         -8043290007994194365L,
         1040041873138524290L,
         -646573427201750604L,
         2228602607170045909L,
         9083411564297159670L,
         2942083780989015628L,
         -4175919039565622175L,
         6675642016564077351L,
         2230255719377826451L,
         2510476298351262330L,
         -5921681302538749233L,
         -3879522120022789772L,
         -8770303061066551787L,
         -2687677238746597356L,
         -6745045430643625077L,
         -8889342204589451523L,
         -6250648446367586902L,
         -8872792508385955765L,
         6143379484929004120L,
         -8816741745873312636L,
         -7063463065427470549L,
         -7870498546461761401L,
         4193093476739998414L,
         5265669325750906631L,
         4391799366153139659L,
         2919094816783022118L,
         -8053198513240870757L,
         8431274346052705884L,
         255305014835562649L,
         -1274363338915861844L,
         -3975199537548556764L,
         2335210640994780061L,
         -885754676386651808L,
         -4876840301057608108L,
         -8782387187096734910L,
         -4629635022333839666L,
         -6471732519754183752L,
         -5346709249657653855L,
         -1095490039660936915L,
         -4378388603529998262L,
         -6715090640575446154L,
         1534173083582519474L,
         -1499708277931798956L,
         7065351604084663767L,
         -8886611707279335578L
      };
      f = var0;
      Integer[] var1 = new Integer[64];
      g = var1;
      long[] var2 = new long[]{
         6039579011873226009L,
         8090088751706169420L,
         -2345462069278391901L,
         1389364657458271549L,
         5363455073574857578L,
         985111270359878189L,
         6425382105677861683L,
         1947762642876008097L
      };
      h = var2;
      Long[] var3 = new Long[8];
      i = var3;
      Object[] var4 = new Object[]{
         "^h}ppX@`g?\rH@",
         void.class,
         "(Z\u0012\nW;(Z\u0005V[42\u0011\u0005H[!5`T\u0017\u000fb",
         ";\r~{Ak;\ri'Md!Fi9Mq&7<f\u0014",
         "\f\u001bVu\u001e1\f\u001bA)\u0012>\u0016PA7\u0012+\u0011!\u0010h@`",
         "H=ZZ\u00152H=M\u0006\u0019=RvM\u0018\u0019(U\u0007\u001cB@k",
         "\u001fX\u0006=X8\u001fX\u0011aT7\u0005\u0013\u0011\u007fT\"\u0002b@!\u0001i",
         "8p\u0015E*F\u000eU\u0015E=\u001a\u0002Z\u000f\u000e=\u0004\u0002O\b\u007fl[V\f@",
         "\u000b.=P\u0005I\u000b.*\f\tF\u0011e*\u0012\tS\u0016\u0014{M[\u0018A(%\u001f\u001bS:yzMQ",
         "\trPH\u0007;\trG\u0014\u000b4\u00139G\n\u000b!\u0014H\u0016UR`",
         int.class,
         "\u0003h\rpg,\raJx`7@`\u00079W%'lwQapYe`{m \u001a_\u0010sk(+F{qe.\u0014LdeAv<ishL\u0005\u0019fDe7$'K\u0010ZI\n\u0002?RsW\u0010\u0005KBqz$\tXVG8\u0000\u0018;yOJ{\u0018?I\\_*\u001a@OmK\u0012\u0006]\u001bv\\\u0011#xAsj",
         boolean.class,
         "\u001c>\b*\u0014}\u001c>\u001fv\u0018r\u0006u\u001fh\u0018g\u0001\u0004M=K'",
         "/O\u0007Fz\u00011G\u001d\t\u0018\u001d6Z",
         "qz\u000edEvzu\u001f+$xq~\u001bq",
         "9\u00179}D\u00167\u001e~uC\rz\u001f34h\r\u0019=qTn.\u0017\"Ece:7&M$c\t\u0003\u0017.[n;0Ashy\u0016\u0002\u0001}Yk\f\u0011*feW\u0014\u0006\u001feFd(2A}f\u001dA\u0015#F^a:\u0010 @WTO\u0002C\u007fI`-:\u0001$w^\u0012\u0019\u0004G'G@\u0018A.{O(\u0010\u001evvY",
         "B\\|I[#LU;A\\8\u0001Tv\u0000U=I[\u0019\u0012D{Xp\u001dEA;{Cb@p/i~cMU jZ:|t8\u001c\r\u001fgJ%eI\"aD\u001d\u0018|;J]\u0014@v6@u?I\b\u001cnV\u0006\u001b\\6vD\u0001ak`ap\tzW\u0016V^\u000fIc\u001a\u001ch-Z@fIYxGh\u0000\u0014U",
         "S\u001aZ[YhS\u001aM\u0007UgIQM\u0019UrN \u001cM\u00059",
         "h}\"[s\u001ecr3\u0014\u0014\u001cvy3_/",
         "89\u0002KC\n60ECD\u0011{1\b\u0002o&\"\u0019IJaS\u001a1i\u0015F\":8}@d]c\u001bHMS4'k[R\u001f\u000b7/Dpc \u001b:Jah*\u0017kYLh*\r\u0018KLK6&=xak2\u0010+E\u001eg,\u0004>Gg`Rg;Dp\u001c<!\ffJM\u0003a\t\u001bkf\u0000\u0001eikk",
         long.class,
         "%\u000f3PBF;\u0007)\u001f%G*\u001c$E\u0003A",
         "H-++/\u001aH-<w#\u0015Rf<i#\u0000U\u0017m6wC\u0002+3d1\u0000yzl0q",
         "Q\\R<i}OTHs\u0004gWQA>3aTS",
         "PB=t\u0000N[M,;hNUB?",
         float.class,
         "Gp\r\u000fa:IyJ\u0007f!\u0004x\u0007FA\f\u0013_h\u0010icXR\u0010\u0016[4y,A:e\u0006IWE8o\u0000\u0012Du\u0015D\u001di#W)Z\u0016]Bo\u0012nd{DlWF\u0018~#l(\\-OEZ[N\u001b_'r\u000e>\u0000\u001fW\u0010(y\u0014Rf`$b3|sQ+f4n_N:=\u0019zFW/p",
         "i7vU>yi7a\t2vs|a\u00172ct\r0O`",
         "1\u0000!0\rZ1\u00006l\u0001U+K6r\u0001@,:b*V",
         "T\u0005#yG0J\r96\u000f0P\u0007!q\u0006+\u00104'}\r,]\u0005!}",
         "5u-m(7+}7\"E-3x>or+0z(",
         "K8%9-\r@74vA\u000eN569m",
         "A\u0010A\u0007%GO\u0019\u0006\u000f\"\\\u0002\u0018KN|\u007fb/\u001b0\u007fIi\u001fV\u001d\u007f\u0011\u001eG\u0007\u0001\u0000RF\u0005;$\u001aG\u001f0'-\u0004X^\u0012\u001c$?AU8#\t%ev\u0005\u0004\u001f\u0016F\u0014\u001d_\u0019x@h\u0019];-}X!)^\rCc\u0016\u000b\u001a\n\u001av&7/\u0014xe-V,\u0005ccMY\r=PA\u001a\b#(",
         "%`w\u0003h\u000b+i0\u000bo\u0010fh}Ji&\u00110\u0001\"g\u001c0d\u000f\rI\n1f3_G1!F>\u001cj2\u001b5\fVvR\u0012c\u0003%eQ2s<\u0002h0,k(\u0019c(<\\:\u0014bP\u0006m\u001eZ7\"\u000fJ`&p\u001d\u001da\u0017%x\f2a\u001e\u001em2xRa\u0001e\u0017\u0019V\u0010;CU\u0018@o\rh",
         "G|4?25G|#c>:]7#}>/ZFt$gk",
         "Oq\t\\eOAxNTbT\fy\u0003\u0015A\u0015XRof<ru[PWHlL!\u001eXCgm ehtua#IUC\u0013Z!WVhG\u001bycyAdJwe@\\\u0012jzT@vFGA\u0013Y;j`cpWdz\u0011uh\u0003Xc\u0017wFrIMoacrB\u0019Hzo]zis\\qZI",
         "\u0007\u0004l\u001cGO\u0007\u0004{@K@\u001dO{^KU\u001a>*\u0001\u0012",
         "\u001aEG\u0004Mk\u001dDC\u00031nMUJ[]\\\u0010\u0015\u001b\u000314@\u0018GV_oM\u0017X<\u000ek\u0011D@RUf\u001e[*WV`]ROZSw\\)",
         "^]m)36UGz6\u00025]GmHk#MJ-,e/T\\\u0011",
         "^(s90\\\b\u007f/>\u000bG[xH3{SJ(,=wJ\\\u0014x:rRYq+6kP7",
         "E>}1+q\u001fc+<\u0010oC/\nlluy4\u000eiwgYS\u007fm!cO=$`.|%2/ovq\u0018<}5r\u000e",
         "^\u0016`bm9HD.?]\u000fw\u0000\u000e\u0002<6\\\u001bb\t`dM8\u0000\u0017b\u0004j\u001f;(8e\u000e88!,ej8e3\u0014\u0006B&\u000fn\"\u0004z568 9qF5o\u00130}\u001f\u0010)\u0011'j\u0017\u0002\u000f\u0005&l(n\u0019\u00198sG=)/3\u000f;8\u000e\r\u001b]A\u000e\b\u001d6y?/j\u001d-S4\u001fS0#LD#cm0\\\u0004_l=l^\u0012170cAx",
         "XV3\u0012~\u000f]R|rd\u0017W\\xrr\tCO=\u001b6\u000f\u00065",
         "]\u001cFCT\u000fA\u0010\u001aCn\tSQ\u0019F\u0002;\u0005\u0016D\u001eWl\\P\u001fG\n\\\u0007SFAn",
         "C0[my3^8Z(\u0002&\u0017qi$Z*v\u0013y\u0015='U9c/@.W$\b*G\u0005}\u0001I2@-~>Z\u0015g~^\u001e_m=|\u007f\u001bukXrtl|\rX\u0005f`I9[zx\u0000F;N\u007fa!{\u000bN2[\u0005G\u0014;)a\u0002\u0000\u001fA8p;\u0007+k3[>R&e\n}?CTz$[2](b,E-9kbrV7W0o}I]\t4{?U8Z8b=;",
         "q({/2q&1%3B/b&=*>)dK))>//.\"3)0\u001e",
         "\u0015Vnj{\n\u0010R!\nc\u001a\u001b56zw\u000bKQ8vn\u001dw\u0005?sv\u0018\u0012V3jtv",
         "}l/Va5'2#I\u0004;v-\u0010G`)vQ'^y)'5)R`?\u001b",
         "(\u007fX2;_i(\u001b?KVtl\t>'d)+SiK\fy!\u00043%Wt.\u001bY",
         "H&\u000eE\u0016|O'\nBjy\u001f6\u0003\u001a\u0006KIs]EU\u001cM*R\u0010\u0000r\u0016']\u000fj",
         "\f*&{l\u007f\u0003+wz\u0001bAzpKz<0\u000bxEHu&)di1B\f)E[{L\u0012\beoe`\\\u001b[R{B\nh(4@b01{L:\\5\u000bdo>V\t+yyN\u007fPf]1~N\u0011-cKJHQ\ratO\u007f\u0003<|iOE)\u0015UWcI\\*A;bu<\f)\u000bcz\u000b0};8yR6\u0019i|a\u000b2)2\u007f8\rV&k0j\u00078}f?um7vigxP9$3c\u0007",
         "\u0003vxoK\u0011\u000eson0\u0011\u0005msu\\#X*)*0N\u001apol]\u0014\u0001)r\u0012\u000b\u0010\u0016/hs\tKTk\u0013",
         "\u000ff\u007f\u001b,\u000fU}&\u0006R\u0007Xh~\u0000>5\t*#ZbbWix\u00016R\fj!\u0007R",
         "L)\u0010C'*NrR\u0007\\.\u001a1\u000e\u001a0\u001cMsTE`KK7\u0015\u0013dq\u00137U\u0006\\",
         "R\fM\u0005S\u0000V\u000e\nZ)\u001f\u0002\u000f\u000eXRaW\u0014M\u0005\u0015^\u0011\u0005\u001f\f)",
         "?kC\u0012?74qT\r\u000e28zy\u001e~.Q1_\nr<4bS\u0013pR",
         "2\u0006S@\u0019~7\u0002\u001c \u0001n<,\u0006Dhbi\u0003\u0018Z\fgk\u001b\u0002 Xb)\u0019\fE\u000bn0\u001bb",
         "\nS610'K\u0004u<@.V@g=,\u001c\u000b\u0007=d@t[\rj0./V\u0002uZ",
         "K'y ,\u000bO%>\u007fV\u000f\u001f<'w:=Kx~.kjM v}<\u0004\u0016-ybV",
         "wL?INr6L?I>($\u000feBR\u001apK<\u001d\u0005Mv\u00134HT#-\u001e;W>r)BhOP)$Mw%\u0001-x\u001eoKZ w\u0001\u0005\u001b\u0001w%\u0003:Z\u0001w%s",
         "e]*{P\u000e`Ye\u001b[\u001fbYev`\u001c\u0007Zuw\u001f\u001dkYd|Jr7^bgO\u0017dR{e!",
         "qeFX\\cvdB_ f&uK\u0007LT{2\u0011X 99hW\u001eMc\"1J`\u001bg57P\u0001\u0019<ws+",
         "\u0016\u001b\u0015`\u0019O\u0012\u0001A!#\u0017PQS^Y\u000e\u0010&\u001chO#\u0006\u0018wBBH<9H{\u0018\u0002 EtE\u0018\u001e\u0012%uZ`0\u0018\u0003mji .\u0003Ix\u007f07\u0001EziL<\u0006\u0015]n\u001fF$Vg^\u0018\f&\u0016x|\u000f=\u0014\u0015Ze\u0011\u0017\u0011eu\u0019B\u001a\fs\"a+.6@Pn6'/m\u001a\u001c\u0012M\u0010FtG\u001fB\u000f,q\u001aK\u0013\u0018C}EI\u000e}",
         "\u001d(\u0016@KfU+\u0002\u0001 9\u0001?\u0000}[gpN\bsi.fl\u0014_\u0010\u0019Ll5mZ\u0017RM\u0015YD;\u001c^+dZ\u0019J-X\u0002a9pt\u000bz\u001b\u0007uN\u0014Y\u001f\rIn\tOo$\u0010#-\u0007_\u0015Qh\u0013}k\u0013\u0011H\u0011Bn$Cy\f_n\u001eiP%aB\u0012\u001co1\rC.|IY=K;Fn\u0012XF>Qoi\u0002@m@y\u0007YMb_\u0013\u0014GY&\u0012zPA\u001c\\",
         "\u0001\u0002)\n{M\r]+\u0017\u001eGF\u0017_=xH4`!=Fb3tNUD\u001f:\u0005*\u0004e[5AVX@e4~W\"xM\f\u0005h\u001cP\u0019[YL4uS\u000b\\^=#o\u0010c^.cF\u000bAr\u0003z_5w_?W\u001a,in\u0001nN3[R,@dPt`\tUES`\u007f\\!\u001f0XYe.B\u0013G~\u0000}N\nE\u0010",
         "%aC\u000f'qdaC\u000fW+v\"\u0019\u0004;\u0019\"fA]mN!,\u0018\u001f)#{7A\u0002W",
         "\u0016@\u0018|$w\u0013DW\u001c/f\u0011DWqUb\u0004^T 1l\bGB\u001cek\r_Gy6g\u0014])",
         "\u000bBM$R#\u0003\u0016\t,;=\n\r\u001e8@*gL\u0013sV-\t\u0017\u001e|IGX\u0013B/Q)\u0003\u001eM0;",
         "w\u0005s\b\u001b\u00116\u0005s\bkK$F)\u0003\u0007yp\u0002sZP.vZx\t\u0001@-Ww\u0016k",
         "s ZjRyw\"\u001d5(}';\u0004=DOs\u007f]f\u0018\u0018u'U7Bv.*Z((",
         "6]2?(o>\tv7Aq7\u0012a#:f\u0010\u001dp4:\u000be\f=4+e>\u00012+A4:]a3/o7R~Y",
         "E\r~xO\u001eA\u000f9'5\u001a\u0011\u0016 /Y(ERyu\u000e\u007fE\r~xO\u001eA\u000f9'5",
         "^VvC\u001aR\u0016Ub\u0002q\rBA`~\nS30hp8\u001a%\u0012t\\A-\u000f\u0012Un\u000b#\u00113uZ\u0015\u000f_ Kg\u000b-\tS8\u00010\r3\nkyJ360tZN9\n\u0010iL>\u0010S]M\u0004\u000e!\u0012\u0016s~:'R6qA?\u0010\u0000\u0007l\\?**.Eb\u0013&_\u0011Q\u000e\u0012\u001a?79>@\u0007_\u0006yR\u0001P\u001c\u000b\t\u0001\u0011Y\u0003\u0007gZ\u001cV\u001cm9^\b\u0014\u0000\bjR\u0011\u0016n",
         "\u0013}\u0007hJ\u0017[~\u0013)!H\u000fj!ujOf\u001b2JAp@\u001b\u0011kZj\u001d\u001aHQBHB\u001c\bvf_\u001a\u0018!Y\u0011cc8%qBGb\u0016#w\u001eDn\u0002\u0014^n\u0010n|CyGdG7\u001enDcl\u0001@%JsG!\t,\u001d}J=<-plo\u0019*R~]|{!Q\u001bj~'H\u0015\u0010B\u0012-\byQ\u0015Q x*A\u001cN,\u0016qL\u0013QF\u0005oXW\u001c/Ai\u001d-",
         "B\u007f\u0005t\u001d@A4\u0005.tZWiS(\u000eF@nJ%\u0018zKs8*\u0017\u0010F~D/\u0013_&m[y\u0014PZh_6t",
         "X4z7)c\u00107nvB<D#Y\n\u00132:2c\u0016$8\bll*#$&^\\/\u000e#4a9'?c$D\\6\u000e?\u0010f}5\u000b\u0012\u0007J|q#%\u0015]=7{&\u0003]4\u0015'\u001c#^Gr\u0019%Wrd\u0015(4/Tt\u0013\u0012\u00002jC!!\u000b\u0013Jb\u0013>\u0002\u0006q~u}\u001f\"n@J|fRcuu=fRc\u0005s%gXudw' \u0007\u000f;ux5\u00180zux5h?e3>7\rli*<Y",
         "\u0011\u0013'DiK\u000bQ8FUY\u0013\u000f&O<U*\u0001&_83D\b;^;V\u0017\u0004\"\\U",
         "\u001cxC+^l\u0019|\fKNl\u0013a\u001b7Hj~u\u00187N!\u001b~\u0002 Q\u0010",
         ",#D^,cz4FQU>frMw\u0013\u0019$?cm\rj3n\u0011@\u000e7!\u0017ta\u0016?\fei\\6\t\u0001 f\u0010\u001e+\u0014\u0000Fj,!8\u000fjk6\u0011\u00037\u0016\u0017\u001b\u001731rf\u0010\u001b\r\u0002Cc6;$eRA\u0017)\u0015cS\u0014e'\u0015\u001aHa\u0018\u001d1\u0004vh? 8;\u0012v4\u0005r \u0017,24z5\u0010A0!%?(",
         "F\u0003T\u0000hzK\u0006C\u0001\u0013z@\u0018_\u001a\u007fH\u0014^\u0005G(\u001f\u001d\u0004F\u0001}zN\b_\u0003\u0013",
         "0z-?,\t=\u007f:>W\t6a&%;;b'~zkljrw)'\u0000+%4$W",
         "M.:<:dI,}c@`\u00195dk,RMq=2|\u0005K)5a*k\u0010$:~@",
         "qK\u0004R6\u00190K\u0004RFC\"\b^Y*qvL\u0004\u0000~&p\u0014\u000fS,H+\u0019\u0000LF",
         "QTg]wm\u0007\u0003;ZL~C%9F0n8X<G0q]\u000b0^2\u001f",
         "LLA,.\t\rLA,^S\u001f\u000f\u001b'2aHNFxc6L\u000b\t~!\b\u001fB\u0000~^\u000f\u0015MK:?\u000b\u0017\n\u0014@`\tH\u001f\u000b\u007f!\tH\u001f{",
         "\u001aB^w0\u0016RAJ6[I\u0006Uxj\u0010No$kU;qI$Ht k\u0014%\u0011N8IK#Qi\u001c^\u0013'xFkbj\u0007|n8Fk)zhdEg=MA\u0014\u0011gC\u001af=eN\bGq>be>\u0019:0rN\u001eP3g|C\u0002e2\nmf&sM\u0004\\uDxNakw\u0018\u0011\n0KA\u0004Zo=NV\u0005!5;\u001dG\u0013On6\u0012XyH6`O\u0011\u000b\u001ea<H*",
         "\u0004sYE\t,EsYEyvW0\u0003N\u0015D\u0003tY\u0017E\u0013\u0005,RD\u0013}^!][y"
      };
      p = var4;
      String[] var5 = new String[88];
      var5[1] = "java/lang/Void";
      var5[10] = "java/lang/Integer";
      var5[12] = "java/lang/Boolean";
      var5[21] = "java/lang/Long";
      var5[26] = "java/lang/Float";
      q = var5;
   }
}
