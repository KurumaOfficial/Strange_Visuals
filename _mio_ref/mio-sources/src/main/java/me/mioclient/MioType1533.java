package me.mioclient;

import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.block.enums.BlockHalf;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.state.State;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public final class MioType1533 extends MioType1523 {
   private final MioType0557 m$$tNV8Uxb51nLrgSyLL48FbgZ5S1a5rLvVJTp2PQ1GbOxuKAo1mDTux8AbFR3JVj01AxKDSegsgi7CERiaAedcx1TmLDG3DAOZm = new MioType0557();
   private BlockPos m$$duqJZRmqWasriAVzxBsDlNIG9FiCuqoAYQlQlo1NB266PVwWv0akV0kvZBwsgH6aAxl7w8Ks6iZXxTEJh9jXg8SwgmIjFlMIG;
   private int m$$FeiizgOdz966E7efFvoxw9bGTRIY4RMIEYcyIKhd6Bg1uu3zO7hCbhrKAW0M8XGMFd1fQTuyGm04vbR6IwIWMrW3BvN5m6AJ2;
   private static int protectionSeed = -97144602;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public MioType1533(AutoMineModule var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0206 var1) {
      int var7 = -1550639199;
      MioType1533 var6 = this;
      BlockPos var2 = var6.m$$riHpJ6Z4YTI3gHgxOmHzi6XOpkohXegxRQLBIYVpPG80xUCPzmyT8gpfikhk8MrIGj0rXapZP9BoG3ChZCVn3VTFSbByD47Wc(var7);
      int var9 = -1536874292;
      MioType1784 var8 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$mTj1yXzDfempgMy0fQQsR7WgAJHuCqMgN91KAxBfalgXf9eFeeTR8UYVWyMwvmWaJgGfN8H8fWOrbz5OiWZ8VZQMihKUAPnOh;
      if (var8.m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr(var9) != null || var2 != null) {
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((LivingEntity)var10).isGliding()) {
            MioType0206 var12 = var1;
            MioType1533 var11 = this;
            var11.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var12);
            ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Box var3 = ((Entity)var13).getBoundingBox();
            MioType0042 var14 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$IBRZ69BPTXKg8AIWd4k6PBXnTrvDzP8X1fO1eQhi6zpJuiZEidlhukc5ZSLHWYB2c01CBpcZQBQjZSd1CdW4J5852L6CDDaGL;
            Boolean var15 = (Boolean)var14.getValue();
            if (var15) {
               int var16 = 1061365013;
               if (!MioType0342.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk(var16) && var2 == null) {
                  return;
               }
            }

            int var19 = -571354525;
            Box var18 = var3;
            MioType1533 var17 = this;
            BlockPos var4 = var17.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var18, var19);
            int var20 = 1061365013;
            int var5 = !MioType0342.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk(var20) && var2 == null
               ? 100
               : 1500;
            MioType0042 var21 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$JtQnXyD2qsmF0qcpNNGRoIKAeyclv3ANnUPHMk1o3EnjnD7lw61WKa0VxJuUlO2wfz5ekzyTYVXxXrlHUHovZsR0F4aBPppjh;
            Boolean var22 = (Boolean)var21.getValue();
            if (var22) {
               int var23 = 1061365013;
               if (!MioType0342.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk(var23) && var4 != null) {
                  BlockPos var24 = var4;
                  long var10000 = ((Vec3i)var24).getY();
                  ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var26 = ((Entity)var25).getY();
                  if (var10000 == Math.round(var26)) {
                     var5 = 1000;
                  }
               }
            }

            if (var4 == null) {
               return;
            }

            Consumer<MioType0206> lambdaLocal30 = var1x -> {
               int var4x = -1681455399;
               BlockPos var3x = var4;
               MioType0206 var2x = var1x;
               var2x.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var3x, var4x);
            };
            int var29 = var5;
            MioType0206 var28 = var1;
            var28.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29, lambdaLocal30);
            this.m$$duqJZRmqWasriAVzxBsDlNIG9FiCuqoAYQlQlo1NB266PVwWv0akV0kvZBwsgH6aAxl7w8Ks6iZXxTEJh9jXg8SwgmIjFlMIG = var4;
            this.m$$FeiizgOdz966E7efFvoxw9bGTRIY4RMIEYcyIKhd6Bg1uu3zO7hCbhrKAW0M8XGMFd1fQTuyGm04vbR6IwIWMrW3BvN5m6AJ2 = var5;
            int var32 = -1036018400;
            MioType0557 var31 = this.m$$tNV8Uxb51nLrgSyLL48FbgZ5S1a5rLvVJTp2PQ1GbOxuKAo1mDTux8AbFR3JVj01AxKDSegsgi7CERiaAedcx1TmLDG3DAOZm;
            var31.reset(var32);
            return;
         }
      }
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0206 var1) {
      MioType0042 var2 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$kVkDrNY1bZeNc7U7FV5Qk06BL7L5QUWNngm4Gek6g4vOfenpcghDJqogJLa6tHPx9ONDRP8w0ire8i3o7j7Gsk5y9TI5zeJOB;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         int var7 = -1642444778;
         long var5 = 150L;
         MioType0557 var4 = this.m$$tNV8Uxb51nLrgSyLL48FbgZ5S1a5rLvVJTp2PQ1GbOxuKAo1mDTux8AbFR3JVj01AxKDSegsgi7CERiaAedcx1TmLDG3DAOZm;
         if (!var4.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var7)
            && this.m$$duqJZRmqWasriAVzxBsDlNIG9FiCuqoAYQlQlo1NB266PVwWv0akV0kvZBwsgH6aAxl7w8Ks6iZXxTEJh9jXg8SwgmIjFlMIG != null) {
            int var10001 = this.m$$FeiizgOdz966E7efFvoxw9bGTRIY4RMIEYcyIKhd6Bg1uu3zO7hCbhrKAW0M8XGMFd1fQTuyGm04vbR6IwIWMrW3BvN5m6AJ2;
            Consumer<MioType0206> lambdaLocal10 = var1x -> {
               int var4x = -1681455399;
               BlockPos var3x = this.m$$duqJZRmqWasriAVzxBsDlNIG9FiCuqoAYQlQlo1NB266PVwWv0akV0kvZBwsgH6aAxl7w8Ks6iZXxTEJh9jXg8SwgmIjFlMIG;
               MioType0206 var2x = var1x;
               var2x.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var3x, var4x);
            };
            int var9 = var10001;
            MioType0206 var8 = var1;
            var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, lambdaLocal10);
            return;
         }
      }
   }

   private BlockPos m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(Box var1, int var2) {
      int var7 = (((-290412717 ^ var2 + 15) + 13 >>> 13 | (-290412717 ^ var2 + 15) + 13 << 19) ^ protectionSeed) - 15;
      BlockPos var3 = MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var7);
      BlockPos var8 = var3;
      BlockPos var4 = var8.down();
      int var11 = (-1374830286 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
      Box var10 = var1;
      MioType1533 var9 = this;
      BlockPos var5 = var9.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var10, var11);
      int var13 = (int)(-1555108237L ^ var2 >>> 8);
      MioType1533 var12 = this;
      BlockPos var6 = var12.m$$riHpJ6Z4YTI3gHgxOmHzi6XOpkohXegxRQLBIYVpPG80xUCPzmyT8gpfikhk8MrIGj0rXapZP9BoG3ChZCVn3VTFSbByD47Wc(var13);
      MioType0042 var14 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$JtQnXyD2qsmF0qcpNNGRoIKAeyclv3ANnUPHMk1o3EnjnD7lw61WKa0VxJuUlO2wfz5ekzyTYVXxXrlHUHovZsR0F4aBPppjh;
      Boolean var15 = (Boolean)var14.getValue();
      if (var15) {
         BlockPos var17 = var3;
         MioType1533 var16 = this;
         if (var16.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var17)) {
            int var18 = ((352425845 + (protectionSeed ^ var2) ^ 28) >>> 10 | (352425845 + (protectionSeed ^ var2) ^ 28) << 22) - (var2 << 13) ^ 128107;
            if (!MioType0342.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk(var18)) {
               int var21 = (977432489 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 0;
               BlockPos var20 = var3;
               MioType1533 var19 = this;
               if (var19.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(var20, var21)) {
                  return var3;
               }

               BlockPos var22 = var5;
               BlockPos var25 = var22.down();
               BlockPos var24 = var3;
               MioType1533 var23 = this;
               if (var23.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25)) {
                  return var3;
               }
            }
         }
      }

      BlockPos var27 = var4;
      MioType1533 var26 = this;
      label51:
      if (var26.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var27)) {
         int var30 = ((1088965233 + var2 >>> 15 | 1088965233 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
         BlockPos var29 = var4;
         MioType1533 var28 = this;
         if (!var28.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(var29, var30)) {
            int var31 = (-286391209 ^ var2 << 3) + 16397744 ^ var2;
            int var32 = Integer.reverse(var31) - protectionSeed;
            if (!MioType0342.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk(var32)) {
               break label51;
            }
         }

         int var34 = (
               (((1080730104 ^ protectionSeed + var2) >>> 7 | (1080730104 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                  | (((1080730104 ^ protectionSeed + var2) >>> 7 | (1080730104 ^ protectionSeed + var2) << 25) ^ var2) << 29
            )
            ^ protectionSeed;
         MioType1533 var33 = this;
         if (var33.m$$2sPgCsnTEtAjic5Bp0rIcAQ1mSDqe6bWPdDIv0M7J3HhVptQRhbUwKwP4XUTZLrr9ygVUMQyRv106IrWVk0qlgkKmH090rmxa(var34)) {
            return var4;
         }
      }

      BlockPos var35 = var5;
      BlockPos var10001 = var35.down();
      int var36 = 1125332459;
      int var10002 = (Integer.reverseBytes(var36) ^ var2 - 37) + 43 << 16;
      int var37 = 1125332459;
      int var38 = (var10002 | (Integer.reverseBytes(var37) ^ var2 - 37) + 43 >>> 16) ^ -97144561;
      int var41 = Integer.reverse(var38) - 37;
      BlockPos var40 = var10001;
      MioType1533 var39 = this;
      if (var39.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L(var40, var41)) {
         int var42 = (810199573 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
         if (MioType0342.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk(var42)) {
            BlockPos var43 = var5;
            var5 = var43.down();
         }
      }

      MioType0042 var44 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$JtQnXyD2qsmF0qcpNNGRoIKAeyclv3ANnUPHMk1o3EnjnD7lw61WKa0VxJuUlO2wfz5ekzyTYVXxXrlHUHovZsR0F4aBPppjh;
      Boolean var45 = (Boolean)var44.getValue();
      if (var45) {
         int var46 = (1467922799 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
         if (MioType0342.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk(var46)) {
            return null;
         }
      }

      if (var6 != null) {
         var5 = var6;
      }

      BlockPos var48 = var5;
      MioType1533 var47 = this;
      return var47.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var48) ? var5 : null;
   }

   private boolean m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L(BlockPos var1, int var2) {
      BlockPos var5 = var1;
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var3 = ((World)var4).getBlockState(var5);
      BlockState var6 = var3;
      if (!(((AbstractBlockState)var6).getBlock() instanceof TrapdoorBlock)) {
         return false;
      }

      BooleanProperty var8 = TrapdoorBlock.OPEN;
      BlockState var7 = var3;
      Boolean var9 = (Boolean)((State)var7).get((Property)var8);
      if (var9) {
         return false;
      }

      EnumProperty var11 = TrapdoorBlock.HALF;
      BlockState var10 = var3;
      return ((State)var10).get((Property)var11) != BlockHalf.BOTTOM;
   }

   private BlockPos m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(Box var1, int var2) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var3).getEntityPos();
      Box var4 = var1;
      double var10002 = var4.getLengthY() - MioType0725.m$$xKPTRfnvQ8e4cz8ltPsNjeMSRqX6qYDZAym2ckjvL1SuMNERu9ZP8Q9kJlUWkVk0WDxEd58tlgc3NilDUuOsy2cFNjylvGtAb;
      double var10 = 0.0;
      double var8 = var10002;
      double var6 = 0.0;
      Vec3d var5 = var10000;
      Vec3d var12 = var5.add(var6, var8, var10);
      BlockPos var13 = BlockPos.ofFloored((Position)var12);
      return var13.up();
   }

   private BlockPos m$$riHpJ6Z4YTI3gHgxOmHzi6XOpkohXegxRQLBIYVpPG80xUCPzmyT8gpfikhk8MrIGj0rXapZP9BoG3ChZCVn3VTFSbByD47Wc(int var1) {
      MioType0042 var5 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$AMbIN3AdGPAGyHz76wbfHspBueZHvCOLGQLa4MXl9w7fCi5EFiligQ3JAplmJsPiXrYa51ddD2JqrjjztpjWLa0gmKFlQKRMl;
      Boolean var6 = (Boolean)var5.getValue();
      if (!var6) {
         return null;
      }

      int var7 = ((1726319365 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      if (MioType0342.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk(var7)) {
         return null;
      }

      ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var9 = ((Entity)var8).getEyePos();
      BlockPos var2 = BlockPos.ofFloored((Position)var9);
      BlockPos var11 = var2;
      ClientWorld var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var3 = ((World)var10).getBlockState(var11);
      BlockState var12 = var3;
      if (!((AbstractBlockState)var12).isAir()) {
         BlockState var13 = var3;
         Block var14 = ((AbstractBlockState)var13).getBlock();
         float var10000 = var14.getBlastResistance();
         int var15 = (-528875482 + (~var1 & protectionSeed) ^ var1 >>> 3) - -388578408;
         if (!(var10000 < Float.intBitsToFloat(var15))) {
            BlockPos var17 = var2;
            MioType1533 var16 = this;
            if (var16.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var17)) {
               ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               BlockPos var4 = ((Entity)var18).getBlockPos();
               BlockPos var20 = var4;
               ClientWorld var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               BlockState var21 = ((World)var19).getBlockState(var20);
               if (!((AbstractBlockState)var21).isAir()) {
                  BlockPos var23 = var4;
                  MioType1533 var22 = this;
                  if (!var22.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var23)) {
                     return null;
                  }
               }

               return var2;
            }
         }
      }

      return null;
   }

   private boolean m$$2sPgCsnTEtAjic5Bp0rIcAQ1mSDqe6bWPdDIv0M7J3HhVptQRhbUwKwP4XUTZLrr9ygVUMQyRv106IrWVk0qlgkKmH090rmxa(int var1) {
      MioType0042 var5 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$tNDbOnUwqHhaNGv2oACi8OsN4pu1577dS9wL5LVuvrpyowGplBFi8OVj8z9nT6GYLVw2QvzP425pFx1lwEZLlOI4I2w64nwM3;
      Boolean var6 = (Boolean)var5.getValue();
      if (!var6) {
         return false;
      }

      MioType0042 var7 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$Ww2uYlTeGR68FiItvGtsYtyKnX0MuPp3NgvDmlNSdzk2fSf9WX1sZFqhboAjEMjNqNdDyipGqBCh4RVXkVx9A205OOIEV0oT8;
      Boolean var8 = (Boolean)var7.getValue();
      if (var8) {
         return true;
      }

      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      int var9 = (
            (((411523451 ^ protectionSeed + var1) >>> 7 | (411523451 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((411523451 ^ protectionSeed + var1) >>> 7 | (411523451 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      BlockPos var10001 = MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var9);
      int var11 = ((1971953277 + (protectionSeed ^ var1) ^ 15) >>> 10 | (1971953277 + (protectionSeed ^ var1) ^ 15) << 22) - (var1 << 14) ^ 2098911347;
      BlockPos var10 = var10001;
      BlockPos var13 = var10.down(var11);
      ClientWorld var12 = var10000;
      if (((WorldView)var12).isAir(var13)) {
         return false;
      }

      int var15 = (85869295 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Set var16 = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8((LivingEntity)var14, var15);
      Iterator var2 = var16.iterator();

      int var25;
      float var27;
do {
         Iterator var17 = var2;
         if (!var17.hasNext()) {
            return true;
         }

         Iterator var18 = var2;
         BlockPos var3 = (BlockPos)var18.next();
         var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockPos var19 = var3;
         BlockPos var21 = var19.down();
         ClientWorld var20 = var10000;
         BlockState var4 = ((World)var20).getBlockState(var21);
         BlockState var22 = var4;
         if (((AbstractBlockState)var22).isAir()) {
            break;
         }

         BlockState var23 = var4;
         Block var24 = ((AbstractBlockState)var23).getBlock();
         var27 = var24.getBlastResistance();
         var25 = (1463898272 + (~var1 & protectionSeed) ^ var1 >>> 3) - -388578408;
      } while (!(var27 < Float.intBitsToFloat(var25)));

      return false;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, BlockPos var2) {
      BlockPos var5 = var2;
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var3 = ((World)var4).getBlockState(var5);
      BlockState var6 = var3;
      Block var7 = ((AbstractBlockState)var6).getBlock();
      float var10000 = var7.getBlastResistance();
      int var8 = 1142292480;
      if (var10000 < 600.0F) {
         return false;
      }

      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      return ((Entity)var9).isOnGround();
   }

   @Override
   public boolean m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB() {
      MioType0042 var1 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$NtJvWYtiNkeADRtKW7psp4kXupzFCRsB15ErMfqJ4JKRKOTgodz2AL9y60Lpy92oc5M5JG6d9QK8qTAUdrywOnCM0OmdfW0Hx;
      Boolean var2 = (Boolean)var1.getValue();
      return var2;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         8770966329046075259L,
         -985835576940127377L,
         8970473264394924473L,
         -4489129901488970422L,
         416202713897729889L,
         -1536665049286194808L,
         2043418850339155783L,
         -2593296738036218253L,
         -2177280966162093071L,
         -7828813325737562741L,
         4020961813591662238L,
         -1218434622703000609L,
         -5674660286136854735L,
         1524694047039032875L,
         2452626278798617785L,
         -5328961208902222717L,
         -5643193867536293702L,
         -5687125864704698407L,
         -5611381118318794911L,
         3311218364433211150L,
         -4450341867433462650L,
         3764729363858499451L,
         2803365448166713295L,
         557777263878459362L,
         -1527960034086895042L,
         954202929206376892L,
         1775459325886264510L,
         8356395230329710569L,
         -2528781386800360050L,
         -8325616604095247189L,
         -2219954031382532565L,
         -928819669890294177L,
         2099620938232161592L,
         5383912358323368626L,
         6114729218365016522L,
         1624076117002388860L,
         6575131994907061251L,
         -1105665413675203142L,
         -816117726484753076L,
         -4895554765556206130L,
         -6364031720313626889L,
         5421884969126315399L,
         2858844520093307901L,
         940727306756428850L,
         -7429224739573210163L,
         4717901951838399424L,
         -4769990954289431846L,
         7981165442054005575L,
         4193687215755864693L,
         -6653844393601053129L,
         -8938284636353976057L,
         -8190505295760046673L,
         -4866031084821874309L,
         -7485333449822380337L,
         2635813679988612548L,
         -5896226187788071141L,
         -1457410367550971941L,
         -57153588173440122L,
         975609156341171552L,
         -5866463435507755711L,
         -4579970681515807231L,
         -7114143928739236782L,
         -8546183500066548112L,
         1387026925052843928L,
         8272947087122454667L,
         2273837589332372544L,
         7601954592822359796L,
         -8972832281607105538L,
         -1482614718730689346L,
         1772866510349087745L,
         2286807647804766838L,
         -3446586968699740364L,
         5698204817712388275L,
         5624110213487297447L,
         7912913186865738177L,
         -1056548678299303378L,
         -3096479077778772980L,
         -9047995442246221596L,
         -3366341191753813199L,
         -837043585989682638L,
         228859455758080282L,
         -4854111184043674884L,
         -2176546387790403690L,
         7960202996957349470L,
         -7199464893740716215L,
         6907438657364120739L,
         -3101155284518685878L,
         -1031565332089483688L,
         3903209148913914426L
      };
      e = var0;
      Integer[] var1 = new Integer[89];
      f = var1;
      long[] var2 = new long[]{
         3029730590320119642L,
         7899038550136575059L,
         8396914364310741358L,
         6904898353545816110L,
         -2056478655749453957L,
         1455180004614112004L,
         2822485250430447580L,
         1012481042313492740L,
         8229129488992977418L
      };
      i = var2;
      Long[] var3 = new Long[9];
      j = var3;
      Object[] var4 = new Object[]{
         ";H+Pw\r;H<\f{\u0002!\u0003<\u0012{\u0017&rmL.\\",
         float.class,
         "L\u0004fdUHL\u0004q8YGVOq&YRQ> |\u0000\u0011",
         boolean.class,
         "#\u001e+$o|(\u0011:k\u0003\u007f&\u00138$/",
         "{bq&+5uk6.,.8j{o\u0001\u0016BA.\u007fz\rtM7>q9^W\u001d\u001b\u001a\u001cgA&y0\f!w8\u0000\bkpR'\u001c\f6o62'\u0016\u000fGD\u0018\u0007.\u0003L\u007fk(1jp~&\u001d&\u0011@Q+8q\u001dor\u0019\u0001\u000b-`c4\u001b\u0015)XM;/1\u0013Zf+x\u001a6sR'{s",
         int.class,
         "3\u0015:\u000fMJ8\u001a+@%J6\u00158",
         "A\u001bRdGPO\u0012\u0015l@K\u0002\u0013X-]|u0\u0017Gh\\\u0015$3C|VY.\u0013EgeZ1\u000ep`\\\\6=<eYXM\u0011|\u007fsm\u000b\u0013jKr\u0015\u0013D[\u0016\bA*\u0010lBY_\u0014\fl\u0019Zy1\u0015D\u001c\rE9\u0011Zteg?2^fZ\u001f\n\u0010YG\fb\u000e.mEZ_3KYT",
         "M\u001dg:\u001dzM\u001dpf\u0011uWVpx\u0011`P'!'C+",
         "vC\u000f \u001a\u001evC\u0018|\u0016\u0011l\b\u0018b\u0016\u0004kyM=O",
         "7w\u0006\fsq7w\u0011P\u007f~-<\u0011N\u007fk*ME\u0016(",
         "\u0019n>\u000bR_\u0019n)W^P\u0003%)I^E\u0004Tx\u0011\f",
         "SGa\u0001\\3SGv]P<I\fvCP)N}'\u001c\u0006n",
         "&Vw.Dg(_0&C|e^}g\u001d_\u0005i-\u0019\u001ei\u000eY`4\u001e1y\u00011(ar!C\r\r{gxv\u0011\u0004ex9T*\r^a2~\u0015 DE\u0011C26wfs[i0\u0019`\u000f_k\u0012L]?g\u001fwlc\u0004P=3k:\u0011`\u0001\u0006uX\u0002k`\u0005dC\u0004\u000bo$\\p&\\>\nI",
         ",In\u000b|`'F\u007fD\u001dn,M{\u001e",
         double.class,
         "\\\u0002A3\u001fA\\\u0002Vo\u0013NFIVq\u0013[A8\u0007.J",
         ",\u0013\f.rS\"\u001aK&uHo\u001b\u0006g-Q\u000fB\u0016\"Rh$\u0001d)\"Qv\u0007r\u000bIh\nAI2\"D3/[wLI;:P\u0014uh7Nr%Vev7uvsx;\u0017X0wo1=c\u0006]WyCr+Q\f\f\u0013s\u001aQy\u0010\u001eQ;\"w/EI\u0019A\f\u0003\u0003z\u001aLk/\u0013o.P",
         "},|s\u0019!c$f<Q!y.~{X:9\u000ee|D!z(x",
         void.class,
         "nkgI\u00006`b A\u0007--cm\u0000#\u0001NI\u001b`=\u0014bG-s].uZ<~3*7_,sQ\bWi\u0003S\",a~>\u00151/`}>}[\u001ak<\u000fb\u001f\u0018ev\u000ee\u001a?By\u007f\u0012+\u001bZG=VZawD\u0010M\b\u0010H[\u001c`+\u0016GW\bJ<3Ij>q_\u001aG<{T'",
         long.class,
         "o\u001dW|@7o\u001d@ L8uV@>L-r'\u0011e\u001bg",
         "8\u001duh\u0000\u001c3\u0012d'm\u001f?\fb{O\u0012>\u0019",
         "b.O-w\u0016l'\b%p\r!&Ed[:x\u000e\u0004,UO@&$sr>`/0&PA9\f\u0005+g(}|\u00164+\u0017m8\t\u0016W<A-\u0007\u0007\\6M|\u0014*\\6W\u000f\u0006*\u007f*|*5\u0007_.J<\bxS0^)\n\u0001TN=,\t\u0016( {\u001b+,y\u001f;\u001eV\rR\u001c[r$\r_",
         "7\u007f!o\u001459vfg\u0013.tw+&\u000e\u000f#}iz(l2\u007fK2\u0015\r.N~{I\b9lNg\u001a(\u000bOD:\u0017(\tck[\r8b@Bz\u0015<\u0003CY63=cLGl.9l{xj\u001201\"aC\u0019c\u001e@\\7K\u0014\u0011.8r\u0018m(imW\u0012\t-{>@<+..Ge\u0011",
         "?P#\t\u0004\u007f4_2Fc}!T2\rX",
         "\u0005/E\u007fl1\u0005/R#`>\u001fdR=`+\u0018\u0015\u0000b1a",
         "\\%(h(aB-2'UqB",
         "eGc\u0003wx{OyL\u0010yjTt\u00166\u007f",
         "\u0002v,o{\u0001\ty= \u0018\f\u001c\u007f",
         "\fAvT\u0007\u001d\u0002H1\\\u0000\u0006OI|\u001d\u0014\u001e S4p\u0019\u00031fh@[\n\u0011T2n&>1mah\u001b+'t6N-\u0013\u0010\u001c;q\u0007\u0019;f-V\u001e\n#a\u001c\r\u0004\u0011\u0011\u001c\u0001K\u001c33\u001c\u0001x-\u0004Wv\u0001N,J\u0017q\u0010S\u0003\u001b*A(\u000e*\u001fXV\u000es\r\u00179H\u001d]^9\u0013p-P&",
         "mQ13MvmQ&oAyw\u001a&qAlpkt+\u0015(",
         "EnDMM#\u0003*^W0,\u0017-]K\\\u001e@k\u0006\u0010\u000fID-GR\\yC?PV0s\u00035SCN+\u0001(Q,",
         "294p\u0005zp{yynt`;&x\u0002F2|\u007f/_\u0011=6 d\u0010ch:* n",
         ":e\u000fQ2Z9lTTL\u00199}\u0003WL\te~\u001aC2\f'eX;\"\u0006n=\u0003Q7\u001c8ce",
         "\u0010\"([bq\u000b>h\r\u0004z]ijWDg3{B\nUC0~\u007fvko6 PDe!!\u0002hUc\u007f!(\u007fF^F5\u000fQgZg)\n \u000etB:\u001dbSuCA*hXe|\u0011& s~^>'(LTv\t\u0017H\u0007Nx>~[VVT/#+hXQ*/ZGH#N\u001a{68c\f<`Pk`A~\u0010\bxe\u000f) \u000fjr\u000bE",
         "/}Q\u0011\u001284a\u0011Gt3b6+!\u0004:tT\u001b\u0005H&3e09>$5U7\u0019,\u0015,_07D\u0007%\"Y<\u001a2\b*Y\u001c?)\r`\t.\u0018\u000e\tB46\u0017\u0012u~T\u0001.i4S\u000b;\u000f\u00104#78\u0004?._\u0015DD\u001d\t[,D=\u0007\u001c'W,\u000f\u0015*'\u0000\u0017>8\u0011\"-|J*4d\u0005LM8#`i@\b+7j\u000f\u0013\u000bfu\u001aS\u0005\u00108!d\u000b\u0007\r:N",
         "\u0006K\t(\u000bZ\u0004\u0011\u001a.fZ\u000fP\t\u0017\f\u0005\u000fONt\u0003\\^Yu",
         "3.B\u0002H\u001ffyY\u00106Eg?^\u001cZw0}\u0004B\u000b 0:Z\u0015Y^h8G\u00176",
         "\u0017]E!ov\u0013KW<RnP\u000ez\u001e\u0003`.\u001f@\u00024j\u001cAO>3v2s\u007f;\u001eq L\u001a3/10i\u007f\"\u001em\u0004K^!\u001b@\u0013g_e3w\u0001p\u001e#kt\u0017p\u0017\u00017N7sdf\twC_G\u00018f;yW\u0007\u0002R&G`51Y\u0007gA\u0007.P\u0012\\]amM6Cc^nw\u0001[V8=tL\u0019&2lw\u0003\u0013G07g\u001e\"K5?{\u0018BZ9bs|",
         "r@'A\u0012Ci\\g\u0017tH?\u000bCl%FA\u001ayp\u0012LsDvL\u0015P]vFI8WOI#A\t\u0017_lFP8KkNgS=f|bf\u0017\u0015Qnu'QMRxu.s\u0011hXv]\u0014/Q,Z~s\u001e@T|nu$tIBYG\u0017\u007fhbxu\bv}Yd\u0013KkYFZ,JQiYs\u001cMC~]\u001f\u0012\bWmK/\u0015\u001a@i'%U\u0010C|Y}W\rA\u0013",
         "mo.l\u0000^l.$ gQ}xs;\u0005m(\u001fn*\u001fko-E!?i`hb=[N\u001f\u0019S\u0015)u\b\u0004Qh\u0000Y`4C(\u001aW;\f|\u000f>v\u0003:_\r\u0004\u000e:\u0019.>\u0018\f\u001c+S\n*u=\ro\u0000 ~1nF\u000f\u000ey`&F`?\u0004\u0016\u000bA)\f\u00050\u0005B\u001c\u0002\t 4|Q[H,-o7\bKao\u001fk\u001eP?;a3\u001cM=T",
         "+wQMRR}/\tK<Bpiz\u0017@XJr~\u0012[Jj\u0015\f\nAZfs_\t\f\u0018\u0016,\t\u0011YIpsH\u0019^#",
         "\u0015H\u001d%\u007f8W\nP,\u00146GJ\u000f-x\u0004\u0017\u0006U{\u00148\u0010WP -bSDRJ",
         "gLE%V+!\b_?+$5\u000f\\#G\u0016hH\u0006|+\u007f$\tB(\u001bx6\u001eFD\u0012,$\nB{G{?\u0018<",
         "\bYS:AM]UY~?ZUTU&Sh\u0001\u0010\u000ex?U\u0003VJ9APAM\bAU\u0004FWM?PF]\u00155+\u0004AGPK.FZ\u0005(\u00050YDFZP<S\u00008",
         "\u0004\u001e\"\u0001L\"Z\u001b.\u0016p\u001a \bB5\u0011#\u000b\u0013.>Mq\u001a0L O\u0011=\u0017w\u001f\u0015pY0t\u0016\u0001p=0)\u00049\u0013\u0015.CY\u000f\u0011-=z\u000f\r,&NyX>%*\u0017\\\u001e<2=\u001fN8(3; \".4-$Oq\u001e\u0002&X3t9 \u000e\nIB?0#.7c]08\u0004<Sd\u001e-TMu\u000e\u000b7\u0002\u0013\u0013X\f5\u001d\u0000u\u000b\u000fx_p",
         "F?Mju#A-Zn\u0019v\u0015?WsuDA{\u000f+%\u0013F?Mju#A-Zn\u0019",
         "HH)Z\u001c-\n\ndSw#\u001aJ;R\u001b\u0011L\rf\nNFGG=N\t4\u0012K7\nw",
         "]7\u0003d82M4\u0016<\u00040Q8\t%\u007f'<z\u0018\"}:Z)\u001bo?J\u0000:\u0019&t,S9Td\u0004",
         "lp\u0005N~+m1\u000f\u0002\u0019$|g[+W=\bp\u000b\u0010t=\u0002\rX\u0017A>-\u0006\u007f0R'\u0014{\f\u0018[,\u001d\u0013i\u0003I(*(U\"(,j%H\u0017b{\r\u000bl.k\u0000o'p\u0013&\f\u0017{\u0005<|\u0010\u000f4H1Y\f/,\f\u000fH*n\bR(K\u000f9\u0006q\u0011I\u0007;\u0015\f\u0001C.j\u0011ss%=-2D\u0015v>`p4Me;.'\u0004Jw,*K",
         "r\u001e\u0016W3yr\u0011\u0013\u001dP=r\u0014\u001bZP{c\u0012\u000fV6(`_M&=,r\u001f\u0012F, /\u0017v",
         "\u001dk}P/z\u0006w=\u0006IqP +\u0000\tj\rPxB\u000bz\u001c54\\\u0015]\u0005e<{yi9@.E\u0010W2`\t\u0000\u0016*>q.@rX,3{DwO\u0007Q'{\u000fv O\u000f\\\bLGl ssU&W<\u0001q_DL\u001eR\u0016u0P!C\u0004*<f\u001aF+w\u0004r'\u007f\u0017\u007fMn$=\".\u001d3/\u0004xm\u000e1E\u00015i\u0005|#R6$G\f{A3j\u0010<|S$n|",
         "3\u0007^%km4\u0015I!\u00078`\u0007D<k\n4C\u001ee;]1\u0007Y\"w;b\u0004\u0014`\u0007",
         "\u0019\r]\u00114![O\u0010\u0018_/K\u000fO\u00193\u001d\u001cO\u0012GbJ\u0018\u000fU\u00003z\u001f\u001dB\u0004_",
         "\tw;\u001cr\u007fS4(\u001e\u0018#\u000f1:Dt\u0011[rk\u001f F\bv$\\`8\r4?\u001e\u0018",
         "c\u0005tY$Yx\u00194\u000fBR.N6E%KN:\tF\u0000ox?\njx\n[83]\u001cF[\u000e3u\u001dXh\u000e\u0010v<\u000bn(-}\bgy\u0002we:\\m,#P>I@\u0002)M\u007fMD\u001eq\u000f?\r~:vk:zz\u0019v{\u0006Lh\u001e)Y,}F\u000b\u0011\u000e\u0007f?]!O/Ys/\u001e4)Ha\u001dqI-^s\u0000LY)Zr\u0006,H%\u0007zb",
         "SUo\u001c \u0017SZjVCL\u0012\bf-8\u0012cyn#\n[u[r\u000fsl_[S=9bAzs\t'N\u000fiM49lY\u001a>R\u0002LcCm*xrfyr\t|xZYo\u001f\fQ\u0003\u0014KW<`B_u-\bf\u0002\u007fw\u0012\rQPNj\u000f\rkzgC1!g\u000fXW] [o~?m-L\u000e\u0019i\u00078VXG\u000fQ?TGTi\u0002<\u0019\u0005$5\u0014'GQZm\u0016:E>",
         "9E\u0010\u0017JK>W\u0007\u0013&\u001ejE\n\u000eJ,>\u0001RY\u0019{;E\u0017\u0010V\u001dhFZR&E{C\u0014\u0005\u0016BiT\u0010i",
         "\u001a!>\u0011\r^\u001f\" \u0018`J\u001ed\u0019I\u0004X\u001e\u0018-\u0019\rJH{\"@\\\\s",
         "q=\f@9ba>\u0019\u0018\u0005`}2\u0006\u0001~wZ=\u0017\u0016~\u001a,0\u0016\u0002u|\u007f3[@\u0005&l1\u0012\u000bcuo|P{",
         "S\u0002<qh\u0011H\u001e|'\u000e\u001a\u001eI>gV\u0010y\u001eb@C\u0003{\u0007ew35J]~]e6k\\aGB\u0006_[nCV\u0013~$z$K@p^D|P\u0007N<^|d\"M&{D2/o9VXt\u0005\u0003\u0014kBS:k\u0014^b7G\f$~CP\u001c\n\u001c`sm<W%<-6\u0005W\u0015m\u001c2\u0003O\u001ctza\u0000\u0002^\u0004&w\u001b\\\nz~u\u0006^e",
         "\u007fTFFVx~\u0015L\n1woC.\u001bzp\u00062=$QO 2\u001e\u0005JU}3G?Rw\"5\u0007\u0018v`z1.7\u0001\\\u0003\u0011*\u001fRx\u0002?,\u0019\u000e{\u000e+\u001b0~/\u000eUL\u0017W['\u001e\u0011\u0000T\\\f(OKZL'\b\u0006B\rB*\u00143C`S\u000f0%<nb\u001cR.?\u000bU\u001e\u000eG{Spz\bF\t\b(*\u0010wGMo:\u001f\u0011\u0014N\"xo\u0014\u0002Xj|\u001fM\u0006KyC",
         "y+2\u0018?\u007ftk%B\u0001jh~\u0010\u001e=M};\u0011\bzB(=\u000e*GUx,5\u001f?i;m\u0004\u0016Dd)\u001f-?E4y\u0018d)L3\u00020$4P>\u00031\u001a*=t\u001b\u00129\u0011G38\u000b\r?yD\u000fjk5j4\u007f-\u0004\u00140V\u0015\"\u000b9[^\u001c\u001dk\u001cN3'\t&7Q@x,&x?s>,8H8a)(TD}r=\"2\u0017~?\u007fRn\u0001ea+,6\u0003xcD",
         "\u0006#{Kx\u0013Pc\"%'\fJ>|I\u0015P\u000bd#%{XQ;qC$\u0019Y<\u001b",
         "q/5\u0000y.j3uV\u001f%<dF$E\"~0a2~,n\fw0Z\u000fw\rq\u0004q-.'GR.#|%\u007f2t9)83\u001du)ks`\u001d@\"S\u001a`3n\u0004+\u00137\u0015S\u0002~&uRO\u0002VpM&NyT\u000fb0^\u0007*\u0004t?c ).i\u000fB\u0007w#1+V,v+0mtzqwgT.9bu\rQc=i8k\u0002`p+H3\u0011e>|x4\u0003r:\u0010",
         "BS\u000f 0^\u001cD\u0004=JN\u001fI\u0001/#B&G\u0001?'$BW\u0001,%Z\u001aU\u001c.J",
         "d\u0004$q84=\u00007b\u0007%{\u00107`{#}})b{{j\u001b+8h}\u0007",
         "\u0019K`nrnL\u001c{|\f4MZ|p`\u0006\u0019\u001f\"*0QO\u001bb)f)A\u0017|(\f>P\u0017d{gi\u0011Xe\u0017",
         "\u0017O,-Ns\u001a\u000f;wpf\u0006\u001a;\u000e3~\u001bx\t4;nhT\u0003<\njeD#.>_pY\u0010)3Qf\u000f\u00177/8kO\u0006& 9UV\u0013\n2<gS 2\u0017b\u001bW\u00044\u001cZSy\u0010\u0006/j\u0016F#+,If\u007f\u0006\u0011<}Tm;\u0002)GnS%7\"Ma\\\u0013sK]\u0010i\u0018MN\u007fPH&}ImGLJw\tgDY4/\u000bzF6",
         "\u0001L,I@9T\u001b7[>cU]0WRQ\u0002\u001fj\b\u0002\u0006\b\\0^\u0004t^\u001ci0",
         "U15}BX\u0017sxt)V\u00073'uEdPt|+\u00193\u0000t9mQM\u00056\"/)",
         "vq^ ,0x.Z!\u001d/?3\u001b\nd)ZV)`d'RE2*_\fi&*%!/*U\"8F7CD\u0018\u0006Lv} \u001d5L2MZ\u000b)&\u000fZEX\u0015Y;Ix?ga\u0006*O'7[7VD\u0007\u001f#0Ht\u00046 %} \u0003\tW\u000eLe86^(rp\u0000 V%CA\u001a[!6nf\u0010=r5#$`>m }\u007f\u001d&}7-\u001f",
         "\u0017CL\u0016OD\u0015\u0019_\u0010\"B\u001aSvDR^s\u0012IMLM\rJKPN\"",
         "c\u000bsJ'\u000bd\u0019dNK^0\u000biS'ldO1\u0004w;c\u000bsJ'\u000bd\u0019dNK",
         "\u0014<\u001dq\n\\\u0013.\nuf\tG<\u0007h\n;\u0016qY4Vl\u001b{Zc\u0000R\u001b2\u0018wfRV:\u0019cVUD-\u001d\u000f",
         "jk&>\n7()k7a98i46\r\u000bk,naaf,q:>\u001f>.l8Q",
         "FD\f\u0007\u001a\u0015\u0004\u0006A\u000eq\u001b\u0014F\u001e\u000f\u001d)C\u0006NRA~CC\u001a\u0006\u001e\u0000\u001bA\u0007\u0004q",
         "'\u0002@W8x#\u0014RJ\u0005``QLpKy\u0014F\u001cKhy\u001e;OL]z10hkNc\bM\u001bCGh\u0001%~XUl6\u001eBy4hv\u0013_L~?\u0011={uwDs\u0011gH:H\u000bM\u0012g`T\u0013\u0002_jEH3\u001a\u001bTTnr>EsWK%0fJUC'#\u001bZ_jv'd(;y6\u0003O\u0018<k!\u0007#\u0014yx5\rEGz5w}NChu(\u001d_O5}L"
      };
      m = var4;
      String[] var5 = new String[81];
      var5[1] = "java/lang/Float";
      var5[3] = "java/lang/Boolean";
      var5[6] = "java/lang/Integer";
      var5[16] = "java/lang/Double";
      var5[20] = "java/lang/Void";
      var5[22] = "java/lang/Long";
      n = var5;
   }
}
