package me.mioclient;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import me.mioclient.mixin.MioContract1978;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.particle.FireworksSparkParticle.Explosion;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.thread.ThreadExecutor;

public class RocketExtenderModule extends Module {
   private static FireworksModule m$$c284fpehOjbTRK1Z0ojAJfdSnn3HTiOF0816mor30PxHxgELGdfCEPbmHeXQ2XQK5jJrfH5zAM5JDYpPQlpuDywJyYMNX93Z0;
   private MioType0042 m$$YVqt0cFhDuCqbnezBnVnA8Eissem45NEPNJNGiwOKfdjuRozZzHXfV34fDlmV2HWACG8Nqgnl8ZEt7baPS9mnpIRkc0NaXheA;
   private MioType0042 m$$P2wRTa2xm43FuAJXm4qD3XQuswa8kOQgWd9CButnEFhOslTNEQOMSCuiQ6s2E4oOANf5TgN1WH7WIKaxu0KMxMnQQN0o6Biyg;
   private final Queue m$$tnd7yYbQaxj1EsJ8AH4b6oyDcP6IDFmaNw5gIlIvB3Mj2JgE58wN4cudE0UPw6rXAy3jkvoxk0xAKePoFv87ElXvHEV58u28G;
   private final MioType0557 m$$GEKsvbnjIXOYbVW6CrbspyYL7z5o1VMZbzwMT6kEa2VoUxhhzV0zwI7hQZfa9Pw7F4OO9xXEFD2y4ZhrB77CnLkQBKXqlM3SZ;
   private final MioType0557 m$$IGmUASmKdmkfwBFtvtm7u6VUPOOmEfaVQ8F6dKpyToeE87Vx5u1iAB6Et6az4VekwQNO7F6YKOrIyEtKfK5t7WDWYeSAtNA74;
   public int m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP;
   public BlockPos m$$S6dey8t5CnnTQXhyL8yhuTFYL7U8hfaxW4VWXk4GmQSsq2LzR7Dk8V5IVlSXqRIDYQ6eNvT1ePlQntvDjnVaF65Xq2z7S2br7;
   public Vec3d m$$qRFnVZMdcGCM3ltjqTZhFh2nJNXpPlGeCFbnc92zXRB3mVjlCtfdVBFgQKIqfKIAo7EbwItBMLbNq6gz8MsZ4aFmDBTxJPbm5;
   private boolean m$$M30Op70qQeeabo3J74rHObPOzK6WGiwdsMhYcfG00LsHvHAid8vPpg123ZOt5HthfPlFkCnfgl33NCM9st4oTasWaJWJezSqs;
   private boolean m$$0fn3mY7uY97s5kJ2VktbFIAyLHYMFmbBwCG1yWh5Z1L8s2I9o9RTRzJRrpG7CvVbcTERXYEWFtJGpqSHvfHMkViiE3w052gqF;
   private static int protectionSeed = -1301658596;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public RocketExtenderModule() {
      super(
         recoveredText$0(),
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.RED))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1()),
         MioEnum1311.EXPLOIT,
         recoveredText$2(),
         recoveredText$3(),
         recoveredText$4()
      );
      RocketExtenderModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$tnd7yYbQaxj1EsJ8AH4b6oyDcP6IDFmaNw5gIlIvB3Mj2JgE58wN4cudE0UPw6rXAy3jkvoxk0xAKePoFv87ElXvHEV58u28G = new ArrayDeque();
      this.m$$GEKsvbnjIXOYbVW6CrbspyYL7z5o1VMZbzwMT6kEa2VoUxhhzV0zwI7hQZfa9Pw7F4OO9xXEFD2y4ZhrB77CnLkQBKXqlM3SZ = new MioType0557();
      this.m$$IGmUASmKdmkfwBFtvtm7u6VUPOOmEfaVQ8F6dKpyToeE87Vx5u1iAB6Et6az4VekwQNO7F6YKOrIyEtKfK5t7WDWYeSAtNA74 = new MioType0557();
      this.m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP = -1;
   }

   @Override
   public String getInfo() {
      if (this.m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP != -1
         && this.m$$S6dey8t5CnnTQXhyL8yhuTFYL7U8hfaxW4VWXk4GmQSsq2LzR7Dk8V5IVlSXqRIDYQ6eNvT1ePlQntvDjnVaF65Xq2z7S2br7 != null) {
         String var10000 = recoveredText$5();
         Object[] var10001 = new Object[2];
         MioType0042 var1 = this.m$$YVqt0cFhDuCqbnezBnVnA8Eissem45NEPNJNGiwOKfdjuRozZzHXfV34fDlmV2HWACG8Nqgnl8ZEt7baPS9mnpIRkc0NaXheA;
         Float var2 = (Float)var1.getValue();
         float var10004 = var2;
         int var4 = 1536880192;
         MioType0557 var3 = this.m$$GEKsvbnjIXOYbVW6CrbspyYL7z5o1VMZbzwMT6kEa2VoUxhhzV0zwI7hQZfa9Pw7F4OO9xXEFD2y4ZhrB77CnLkQBKXqlM3SZ;
         float var10005 = (float)var3.m$$soWawec81hvWV7nPTtuAB0dywL8rsvleiH1pi3LBWbIn19f31JisPAWlSyZspRnbMgmaY138X76NF1X1YqULzrhMutuT4b2f8(var4);
         int var5 = 1148846080;
         var10004 -= var10005 / 1000.0F;
         float var7 = 0.0F;
         float var6 = var10004;
         float var8 = Math.max(var6, var7);
         var10001[0] = var8;
         int var10 = 651550708;
         RocketExtenderModule var9 = this;
         var10004 = var9.m$$BkbDvJDlE3OGU4EaSW4m29cc3Ro9p4lErCXuPZUjTHxY6d64JouqyV3EPSD6b1JpaV41iT01pB94uCLj8yfGvCRTVKInoxoRr(var10);
         ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var24 = ((Entity)var11).getEntityPos();
         BlockPos var12 = this.m$$S6dey8t5CnnTQXhyL8yhuTFYL7U8hfaxW4VWXk4GmQSsq2LzR7Dk8V5IVlSXqRIDYQ6eNvT1ePlQntvDjnVaF65Xq2z7S2br7;
         Vec3d var10006 = var12.toCenterPos();
         int var15 = -701744804;
         Vec3d var14 = var10006;
         Vec3d var13 = var24;
         var10004 -= MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var13, var14, var15);
         float var17 = 0.0F;
         float var16 = var10004;
         float var18 = Math.max(var16, var17);
         var10001[1] = var18;
         Object[] var20 = var10001;
         String var19 = var10000;
         return var19.formatted(var20);
      } else {
         return super.getInfo();
      }
   }

   @Override
   public void onDisable() {
      RocketExtenderModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         RocketExtenderModule var2 = this;
         var2.m$$RIoc91iBv7FOwWF8ZpYesx8mjPRAJXA1q3AtJBmyTzNMDSz6QzYKuMsROpxadPOVMOEPn0mEzhTYGqUuCRvHmQuLtxUkUsdzI();
         this.m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP = -1;
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      if (this.m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP != -1) {
         int var4 = this.m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP;
         ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         Entity var2 = var3.getEntityById(var4);
         if (var2 instanceof FireworkRocketEntity) {
            if (this.m$$M30Op70qQeeabo3J74rHObPOzK6WGiwdsMhYcfG00LsHvHAid8vPpg123ZOt5HthfPlFkCnfgl33NCM9st4oTasWaJWJezSqs) {
               this.m$$0fn3mY7uY97s5kJ2VktbFIAyLHYMFmbBwCG1yWh5Z1L8s2I9o9RTRzJRrpG7CvVbcTERXYEWFtJGpqSHvfHMkViiE3w052gqF = false;
               this.m$$M30Op70qQeeabo3J74rHObPOzK6WGiwdsMhYcfG00LsHvHAid8vPpg123ZOt5HthfPlFkCnfgl33NCM9st4oTasWaJWJezSqs = false;
               ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ChunkPos var10001 = ((Entity)var5).getChunkPos();
               byte var9 = 8;
               byte var8 = 0;
               byte var7 = 8;
               ChunkPos var6 = var10001;
               this.m$$S6dey8t5CnnTQXhyL8yhuTFYL7U8hfaxW4VWXk4GmQSsq2LzR7Dk8V5IVlSXqRIDYQ6eNvT1ePlQntvDjnVaF65Xq2z7S2br7 = var6.getBlockPos(var7, var8, var9);
            }

            ((MioContract1978)var2).setLife(0);
         }
      }

      if (!this.m$$0fn3mY7uY97s5kJ2VktbFIAyLHYMFmbBwCG1yWh5Z1L8s2I9o9RTRzJRrpG7CvVbcTERXYEWFtJGpqSHvfHMkViiE3w052gqF) {
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ChunkPos var40 = ((Entity)var10).getChunkPos();
         byte var14 = 8;
         byte var13 = 0;
         byte var12 = 8;
         ChunkPos var11 = var40;
         this.m$$S6dey8t5CnnTQXhyL8yhuTFYL7U8hfaxW4VWXk4GmQSsq2LzR7Dk8V5IVlSXqRIDYQ6eNvT1ePlQntvDjnVaF65Xq2z7S2br7 = var11.getBlockPos(var12, var13, var14);
      }

      if (this.m$$S6dey8t5CnnTQXhyL8yhuTFYL7U8hfaxW4VWXk4GmQSsq2LzR7Dk8V5IVlSXqRIDYQ6eNvT1ePlQntvDjnVaF65Xq2z7S2br7 != null) {
         BlockPos var10000 = this.m$$S6dey8t5CnnTQXhyL8yhuTFYL7U8hfaxW4VWXk4GmQSsq2LzR7Dk8V5IVlSXqRIDYQ6eNvT1ePlQntvDjnVaF65Xq2z7S2br7;
         ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         BlockPos var41 = ((Entity)var15).getBlockPos();
         byte var17 = 0;
         BlockPos var16 = var41;
         var41 = var16.withY(var17);
         int var19 = 651550708;
         RocketExtenderModule var18 = this;
         double var22 = var18.m$$BkbDvJDlE3OGU4EaSW4m29cc3Ro9p4lErCXuPZUjTHxY6d64JouqyV3EPSD6b1JpaV41iT01pB94uCLj8yfGvCRTVKInoxoRr(var19);
         BlockPos var21 = var41;
         BlockPos var20 = var10000;
         if (!((Vec3i)var20).isWithinDistance((Vec3i)var21, var22)) {
            RocketExtenderModule var24 = this;
            var24.m$$RIoc91iBv7FOwWF8ZpYesx8mjPRAJXA1q3AtJBmyTzNMDSz6QzYKuMsROpxadPOVMOEPn0mEzhTYGqUuCRvHmQuLtxUkUsdzI();
         }
      }

      MioType0557 var39 = this.m$$GEKsvbnjIXOYbVW6CrbspyYL7z5o1VMZbzwMT6kEa2VoUxhhzV0zwI7hQZfa9Pw7F4OO9xXEFD2y4ZhrB77CnLkQBKXqlM3SZ;
      MioType0042 var25 = this.m$$YVqt0cFhDuCqbnezBnVnA8Eissem45NEPNJNGiwOKfdjuRozZzHXfV34fDlmV2HWACG8Nqgnl8ZEt7baPS9mnpIRkc0NaXheA;
      Float var26 = (Float)var25.getValue();
      float var43 = var26;
      int var27 = 1114374144;
      float var29 = 59.0F;
      float var28 = var43;
      double var44 = Math.min(var28, var29);
      TimeUnit var33 = TimeUnit.SECONDS;
      double var31 = var44;
      MioType0557 var30 = var39;
      if (var30.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31, var33)) {
         RocketExtenderModule var34 = this;
         var34.m$$RIoc91iBv7FOwWF8ZpYesx8mjPRAJXA1q3AtJBmyTzNMDSz6QzYKuMsROpxadPOVMOEPn0mEzhTYGqUuCRvHmQuLtxUkUsdzI();
      }

      MioType0042 var35 = this.m$$P2wRTa2xm43FuAJXm4qD3XQuswa8kOQgWd9CButnEFhOslTNEQOMSCuiQ6s2E4oOANf5TgN1WH7WIKaxu0KMxMnQQN0o6Biyg;
      Boolean var36 = (Boolean)var35.getValue();
      if (!var36) {
         ClientPlayerEntity var37 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((LivingEntity)var37).isGliding()) {
            RocketExtenderModule var38 = this;
            var38.m$$RIoc91iBv7FOwWF8ZpYesx8mjPRAJXA1q3AtJBmyTzNMDSz6QzYKuMsROpxadPOVMOEPn0mEzhTYGqUuCRvHmQuLtxUkUsdzI();
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0469 var1) {
      MioType0469 var2 = var1;
      BlockHitResult var3 = var2.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
      BlockPos var10000 = var3.getBlockPos();
      int var5 = -1442189149;
      BlockPos var4 = var10000;
      if (MioType1431.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var4, var5)) {
         RocketExtenderModule var6 = this;
         var6.m$$RIoc91iBv7FOwWF8ZpYesx8mjPRAJXA1q3AtJBmyTzNMDSz6QzYKuMsROpxadPOVMOEPn0mEzhTYGqUuCRvHmQuLtxUkUsdzI();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1630 var1) {
      MioType1630 var3 = var1;
      Entity var2 = var3.m$$Z4zBeTtFFvIV9Rn0nFcWlyONqgmYiX2NTelEjlENQCL617BASzMzUQC5ClD9YToXaW38hMKpIiCRfozDvfOx3dAhuPFEni9tl();
      Entity var4 = var2;
      if (var4.getType() == EntityType.FIREWORK_ROCKET
         && this.m$$qRFnVZMdcGCM3ltjqTZhFh2nJNXpPlGeCFbnc92zXRB3mVjlCtfdVBFgQKIqfKIAo7EbwItBMLbNq6gz8MsZ4aFmDBTxJPbm5 != null) {
         Vec3d var10000 = this.m$$qRFnVZMdcGCM3ltjqTZhFh2nJNXpPlGeCFbnc92zXRB3mVjlCtfdVBFgQKIqfKIAo7EbwItBMLbNq6gz8MsZ4aFmDBTxJPbm5;
         Entity var5 = var2;
         Vec3d var7 = var5.getEntityPos();
         Vec3d var6 = var10000;
         double var14 = var6.squaredDistanceTo(var7);
         long var8 = 4630263366890291200L;
         if (var14 <= 36.0) {
            MioType1630 var10 = var1;
            if (!var10.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
               Entity var11 = var2;
               this.m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP = var11.getId();
               this.m$$M30Op70qQeeabo3J74rHObPOzK6WGiwdsMhYcfG00LsHvHAid8vPpg123ZOt5HthfPlFkCnfgl33NCM9st4oTasWaJWJezSqs = true;
               int var13 = -1036018400;
               MioType0557 var12 = this.m$$GEKsvbnjIXOYbVW6CrbspyYL7z5o1VMZbzwMT6kEa2VoUxhhzV0zwI7hQZfa9Pw7F4OO9xXEFD2y4ZhrB77CnLkQBKXqlM3SZ;
               var12.reset(var13);
            }
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1489 var1) {
      MioType1489 var2 = var1;
      if (var2.getId() == this.m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP) {
         this.m$$0fn3mY7uY97s5kJ2VktbFIAyLHYMFmbBwCG1yWh5Z1L8s2I9o9RTRzJRrpG7CvVbcTERXYEWFtJGpqSHvfHMkViiE3w052gqF = true;
         MioType1489 var3 = var1;
         var3.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1668 var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((LivingEntity)var2).isGliding()) {
         MioType1668 var3 = var1;
         if (var3.m$$MfOzLYz0JVua4xqyuh5eoWRhe2CkVOvk1fFNHZp45NfBT6oBp2GSenqhdfvbxenDvqeffRlSn7I8rPdqqifPig4WSJ8F4vmwX() instanceof Explosion
            && this.m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP != -1) {
            MioType1668 var4 = var1;
            var4.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CommonPingS2CPacket var2
         && this.m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP != -1
         && this.m$$0fn3mY7uY97s5kJ2VktbFIAyLHYMFmbBwCG1yWh5Z1L8s2I9o9RTRzJRrpG7CvVbcTERXYEWFtJGpqSHvfHMkViiE3w052gqF) {
         CommonPingS2CPacket var6 = var2;
         Queue var5 = this.m$$tnd7yYbQaxj1EsJ8AH4b6oyDcP6IDFmaNw5gIlIvB3Mj2JgE58wN4cudE0UPw6rXAy3jkvoxk0xAKePoFv87ElXvHEV58u28G;
         var5.add(var6);
         MioType1552.MioType1554 var7 = var1;
         var7.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }

      MioType1552.MioType1554 var8 = var1;
      if (var8.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket) {
         MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         Runnable var10 = this::m$$RIoc91iBv7FOwWF8ZpYesx8mjPRAJXA1q3AtJBmyTzNMDSz6QzYKuMsROpxadPOVMOEPn0mEzhTYGqUuCRvHmQuLtxUkUsdzI;
         MinecraftClient var9 = var10000;
         ((ThreadExecutor)var9).execute(var10);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInteractItemC2SPacket var2
         )
       {
         ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInteractItemC2SPacket var5 = var2;
         Hand var7 = var5.getHand();
         ClientPlayerEntity var6 = var10000;
         ItemStack var8 = ((LivingEntity)var6).getStackInHand(var7);
         if (var8.getItem() == Items.FIREWORK_ROCKET) {
            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            this.m$$qRFnVZMdcGCM3ltjqTZhFh2nJNXpPlGeCFbnc92zXRB3mVjlCtfdVBFgQKIqfKIAo7EbwItBMLbNq6gz8MsZ4aFmDBTxJPbm5 = ((Entity)var9).getEntityPos();
            this.m$$0fn3mY7uY97s5kJ2VktbFIAyLHYMFmbBwCG1yWh5Z1L8s2I9o9RTRzJRrpG7CvVbcTERXYEWFtJGpqSHvfHMkViiE3w052gqF = false;
         }
      }

      MioType1552.MioType1555 var10 = var1;
      if (var10.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInteractEntityC2SPacket
         && this.m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP != -1
         && this.m$$0fn3mY7uY97s5kJ2VktbFIAyLHYMFmbBwCG1yWh5Z1L8s2I9o9RTRzJRrpG7CvVbcTERXYEWFtJGpqSHvfHMkViiE3w052gqF) {
         MinecraftClient var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         Runnable var12 = this::m$$RIoc91iBv7FOwWF8ZpYesx8mjPRAJXA1q3AtJBmyTzNMDSz6QzYKuMsROpxadPOVMOEPn0mEzhTYGqUuCRvHmQuLtxUkUsdzI;
         MinecraftClient var11 = var13;
         ((ThreadExecutor)var11).execute(var12);
      }
   }

   private void m$$RIoc91iBv7FOwWF8ZpYesx8mjPRAJXA1q3AtJBmyTzNMDSz6QzYKuMsROpxadPOVMOEPn0mEzhTYGqUuCRvHmQuLtxUkUsdzI() {
      this.m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP = -1;
      ArrayList var1 = new ArrayList();
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var5 = var4.getEntities();
      Iterator var2 = var5.iterator();

      while (true) {
         Iterator var6 = var2;
         if (!var6.hasNext()) {
            ArrayList var12 = var1;
            var2 = var12.iterator();

            while (true) {
               Iterator var13 = var2;
               if (!var13.hasNext()) {
                  ArrayList var19 = var1;
                  var19.clear();
                  int var21 = -1855156497;
                  RocketExtenderModule var20 = this;
                  var20.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN(var21);
                  FireworksModule var22 = (FireworksModule)NativeBridge.module(FireworksModule.class);
                  if (var22.isToggled()) {
                     MioType0042 var23 = ((FireworksModule)NativeBridge.module(FireworksModule.class)).m$$cwch99rf0mEHocq0sWHPpLhcHbC2CavcSgFs1Uj8nE0MCyembJLq647wPLBQXFJdAB7hnZACBNZfJUL7DxItXO5sG5i91RPfY;
                     Boolean var24 = (Boolean)var23.getValue();
                     if (var24) {
                        int var28 = -1642444778;
                        long var26 = 1500L;
                        MioType0557 var25 = this.m$$IGmUASmKdmkfwBFtvtm7u6VUPOOmEfaVQ8F6dKpyToeE87Vx5u1iAB6Et6az4VekwQNO7F6YKOrIyEtKfK5t7WDWYeSAtNA74;
                        if (var25.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var26, var28)) {
                           FireworksModule var35 = (FireworksModule)NativeBridge.module(FireworksModule.class);
                           int var30 = 992497288;
                           FireworksModule var29 = var35;
                           var29.m$$4JfpDoZB1wKJo8zxzxd20FO7DJXURFrakdxBYeV9Fa1ZSOOcy5xMBtvbpEADNrdpgkimcmCFZefS4eqlBJywQpDAi49Iqdl9P(var30);
                           int var32 = -1036018400;
                           MioType0557 var31 = this.m$$IGmUASmKdmkfwBFtvtm7u6VUPOOmEfaVQ8F6dKpyToeE87Vx5u1iAB6Et6az4VekwQNO7F6YKOrIyEtKfK5t7WDWYeSAtNA74;
                           var31.reset(var32);
                        }
                     }
                  }

                  return;
               }

               Iterator var14 = var2;
               Integer var34 = (Integer)var14.next();
               ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               Integer var15 = var34;
               int var10001 = var15;
               RemovalReason var18 = RemovalReason.KILLED;
               int var17 = var10001;
               ClientWorld var16 = var10000;
               var16.removeEntity(var17, var18);
            }
         }

         Iterator var7 = var2;
         Entity var3 = (Entity)var7.next();
         if (var3 instanceof FireworkRocketEntity) {
            Entity var8 = var3;
            int var9 = var8.getId();
            Integer var11 = var9;
            ArrayList var10 = var1;
            var10.add(var11);
         }
      }
   }

   private int m$$BkbDvJDlE3OGU4EaSW4m29cc3Ro9p4lErCXuPZUjTHxY6d64JouqyV3EPSD6b1JpaV41iT01pB94uCLj8yfGvCRTVKInoxoRr(int var1) {
      int var3 = ((-1763432495 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      MioType0406 var2 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      return var2.m$$nKxL05zRaGhOGWKhqn8gqWeDqacvYSUM5ZY5tNGpVhfR5uEebfEetgrd1VKqN0rJrht1AwP3azmfCeRZHWoOloV6YPcu7FHeu(var3) * (int)(2545103L ^ var1 >>> 8);
   }

   private void m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN(int var1) {
      while (true) {
         Queue var3 = this.m$$tnd7yYbQaxj1EsJ8AH4b6oyDcP6IDFmaNw5gIlIvB3Mj2JgE58wN4cudE0UPw6rXAy3jkvoxk0xAKePoFv87ElXvHEV58u28G;
         if (var3.isEmpty()) {
            return;
         }

         Queue var4 = this.m$$tnd7yYbQaxj1EsJ8AH4b6oyDcP6IDFmaNw5gIlIvB3Mj2JgE58wN4cudE0UPw6rXAy3jkvoxk0xAKePoFv87ElXvHEV58u28G;
         CommonPingS2CPacket var2 = (CommonPingS2CPacket)var4.poll();
         if (var2 != null) {
            CommonPingS2CPacket var5 = var2;
            CommonPongC2SPacket var6 = new CommonPongC2SPacket(var5.getParameter());
            MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var6);
         }
      }
   }

   public float m$$9A9qZHwvra5sEDYxRI4s3Vm4Qd5FsUJMMcLWD6jo845TRcFlT54oZdmFsWmSgixOz6JU72yD8rkfMitrFVddF6aXltqMx0Vuj(int var1) {
      MioType0042 var2 = this.m$$YVqt0cFhDuCqbnezBnVnA8Eissem45NEPNJNGiwOKfdjuRozZzHXfV34fDlmV2HWACG8Nqgnl8ZEt7baPS9mnpIRkc0NaXheA;
      Float var3 = (Float)var2.getValue();
      return var3;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u0098\u0096\u00a3_\u0010m?!\u00ed\u00950\u00e9",
         "%\u00da\u00df\u00b2\u0091$\u00be\u0006N\u00d2]\u00f7md",
         "\u00ff\u0083\u00a0\u0099~A",
         "\u0006\u0092Oz\u009c\u00a6\u00e8\u0099\u00c5\u0012\u00f3\u00e4\u0095u\u00ae\u00da\u009e\u0004:\u00ea5\u00e7|\u008d\u00ca#`Y\u009a`\u00dc\u00e9]\u00c4L\u0084h\u00b5\t\u00fb\u00e3\u00be\u00d3\u0081\u00bca\u00f3\u009ah\u00cb\u00163,\u00bcJ",
         "\u00d6\u00988B1\u00e7y\u0015E\u00d0",
         "\u009f\u00a4N\u0086]}m#\u0016\u00e3\u009d\u0095\u00d9\u00c0"
      };
      e = var0;
      String[] var1 = new String[6];
      f = var1;
      long[] var2 = new long[]{
         3227779130678196723L,
         -7165370051792369186L,
         -4801277453616919318L,
         4480713631454584722L,
         4675433706293646114L,
         9118733140515162747L,
         8468864329415986591L,
         -608781155789416884L,
         5052619352828005544L,
         -4010126334534884518L,
         -3104010900230564323L,
         6319243477252593302L,
         -7707068463279816830L,
         -4949646703094932628L,
         -2718063922253299547L,
         5746258492427436869L,
         6064279528012131532L,
         5412797327990959281L,
         -191607586906798650L,
         -3618950952942293661L,
         -364590467961321219L,
         -400536584809693106L,
         5368603178908551026L,
         6802065321537837047L,
         5574229027409197250L,
         4427948078680422118L,
         4701319556898558920L,
         -8130756445195111316L,
         2619412983348934629L,
         3783138445752973590L,
         -4127409475059199405L,
         -8489332334968511897L,
         -4695349704903366349L,
         7489058307165228510L,
         3118064675663021113L,
         7011858196050273188L,
         4648277818392578730L,
         2056297264917410835L,
         -540178563740816132L,
         1963747740000570844L,
         9168608697330843341L,
         2837715217944423879L,
         18252709115589846L,
         -1296857439150945974L,
         -247824642584285471L,
         22774927099692150L,
         5956108591495712491L,
         -77204567631426763L,
         -1311210090638226964L,
         -1801907162610434361L,
         1400481922943989035L,
         7192054076272995456L,
         6150105631763832739L,
         5334548535885271112L,
         6707366392399987085L,
         -466619585377805744L,
         -3153585027107730803L,
         -5927487444204498943L,
         7868714362069212188L,
         5393933105756090353L
      };
      g = var2;
      Integer[] var3 = new Integer[60];
      h = var3;
      long[] var4 = new long[]{
         7597424407534762023L, 3987394230165592291L, 4546154971890740008L, 2275592706321242749L, 3750622461853441891L, 8653429991811116513L
      };
      i = var4;
      Long[] var5 = new Long[6];
      j = var5;
      Object[] var6 = new Object[]{
         "\u00042OF\u001a\u000b\u000f=^\t}\t\u001a6^BF",
         int.class,
         "pke-hsnc\u007fb\u000fr\u007fxr8)t",
         "\u00132\u0007\u001cf&\u0018=\u0016S\u0007(\u00136\u0012\t",
         ".\u001d0\u0012\u000b|%\u0012!]g\u007f+\u0010#\u0012K",
         boolean.class,
         "\u0015q?+#(\u000by%dA4\fd",
         " ]@\u001b!_ ]WG-P:\u0016WY-E=g\u0002\u0006t",
         "\tS''\u0019~\u0002\\6h~f\u0006@0$[w",
         "'\u000b9\u001c}\u0018)\u0002~\u0014z\u0003d\u00033UU'y_U7|\u0015\u0018VY4$\u0014$9n\u0019zD?Wc=C\u0014\u0006\u0002u#p\u001b\u007f\u0006\\Gn9$\u0002s\t #\t\u0001u\u0003!A\u0001\u0001o\u0015z\u001c\u0002#Y#z\u0002r[f\u0016^B)% !!G;= ;W\u0007r/x0F\u0004\u0012\u001az2qC}\u0002/'L",
         "KE\u0000g\u001cHKE\u0017;\u0010GQ\u000e\u0017%\u0010RV\u007fE{H\u0016\u0001C\u0018(\u0002Rz\u0015A{H",
         void.class,
         "\u0015qyu\u0014$\u0015qn)\u0018+\u000f:n7\u0018>\bK<i@z",
         "(\u0019i1%L&\u0010.9\"Wk\u0011cx\u0006{\b;\u0015\u0018\u0018n$5#\u000bxT3(2\u0006\u0016Pq-\"\u000btr\u0011\u001b\r+\u0007V'\f0m\u0014U&\u000f0\u0005~`-N\u0001\u001a:b#\u0004\u0000\u001d?E\u0004\u000bqj\u000ea\u001c53.\u007f\u001b16\u001e5-j\u000e)\u0012\u0018\u000el\u0001%\u00062\u0019I\u000f\u00180\tz`\u0001Nu,\u0002",
         "qxKy\u000bl\u007fq\fq\fw2pA0\u0004mey)m\u001avtlQR'[$e]m4FF%TF\u0013FnuWN\u0014j$|,@R:eG\u000f$2ILx\u0002$\u0004B{/*\"$GmiTQPkiX\t`\bb}S\n,\u0015n~t5DR[SSQGVQFl1!\u00031Nr/\\\u000b",
         ";\u000e31D\u001b5\u0007t9C\u0000x\u00069x\u001cE%-,\u000fE\r\"[/dL@79o:U$5\u001d^\u0011f\u0006=Zu\u000f@'8\u000eI0F\u0010\u00002O.B\u0004,\u0018i)g@\u0017\u0003%5N8, ,\u0005\u007f%.-p6~:\u0007]l\u0010N\u0011\u000e\b^m\u001d\u0019!\u0006Yk\u007fL\u0001>\\\u0019\u001c\fb'y:\u001e",
         long.class,
         "\\]1SE{RTv[B`\u001fU;\u001a\u001cC\u007fbkd\u001futR&I\u001f-\u0003\nwU`n[HKpz{\u0002}WyddC_lp_}HuS]EYkHtKvz\tP/M\u0018|uT-oMAElY\nm\u007f~[{Nj&kkG{tDx`&xe_~\u0000)Y]l\\WxwH",
         "}!F\u001duD}!QAyKgjQ_y^`\u001b\u0003\u0001!\u0014",
         "E\u001aNAgLK\u0013\tI`W\u0006\u0012D\b?n~\rSIDyO'\u0014aXIIG4n^\u0015K\u0017\"u|[kH!\u0015KYm\u001b6_cO]*5ihE\u001aK%\u001c`RDN\u0003_b\u0014YK4`;aZ2WD|taN\u0004UIWd:0^wd\u007f3\u0012~cG\u001e\u001b\riaKlG\u0018\u001bg",
         "i2\u001a&'<g;]. '*:\u0010o;!a&\u0006\u0007,\u0003t\u001b}\u001b/2~\u0014\f\u000f*+V$\u0006\u000f\r7gdl;\u001f\u001bo&\\\u0001\u0001\u0005=o\u0000?=7K.a\u0018%\u000709\u00032+e3-\u007f\b}\u0001I1x\u007f(bifu3\u001d+e8q-\u0005`n\u0010_\u007fvgr\u0001r\u0005\u0001$b\u0001N\u001f}",
         ";V\u0002RqX0Y\u0013\u001d\u001b[$U\u0018V",
         double.class,
         "\\\u001aT\u0011`\u0012\\\u001aCMl\u001dFQCSl\bA \u0012\u000b>",
         "\u000bwKYy'\u0000xZ\u0016\u0011'\u000ewI",
         float.class,
         "\u00113{\u0001*k\u001f:<\t-pR;qH,@J\u0018g\u001a\u0013m3d\u0005\u000b\bQ\u0006;6#0R\u00184\u000f\\\u0006<\u001e\u0010\u0000_\u0012PD\u0006\u0012\r(i\u0006?\u001d5\u0007O2'\u001aY\u0007O2,b\b'3Md\u00179{`0\u0012:\r9S:\u001f9U35\u0006#?\b\u0011K0,\u0017:7l11`6\u0007PE%\u0006\u0019\u0015",
         "w&O\u000f\u0005\u0013w&XS\t\u001cmmXM\t\tj\u001c\f\u0015^",
         "\u001dqJZ3\u0010\u001dq]\u0006?\u001f\u0007:]\u0018?\n\u0000K\u000fMlJ",
         "CZc\u0001@\u0006HUrN#\u000b]S",
         "Db@\f\u0012!DbWP\u001e.^)WN\u001e;YX\u0006\u0011Lp",
         "O\"\f\u0002S\u001fO\"\u001b^_\u0010Ui\u001b@_\u0005R\u0018J\u001f\u0006D",
         "l\\4f\u007flrT.)2vh^7u#|hIlS8tch,n%",
         "p=5\\ZI~4rT]R35?\u0015t`T\u0014\\V\nOG5VdZnI(J\u0007\u0002HXov\u0001Far\u0011}igPp?.\u0001k\\S?jK\u0003KG:tW\u0001^%,zUZcz\u0010|E{\u0011taz\u0002pJEaHgi\u0011(ap`XAE=ND{\u0017e5+Fv\u0015u\bshQ",
         "\u0006@/\u0005=\u0001\u0006@8Y1\u000e\u001c\u000b8G1\u001b\u001bzh\u0012f]",
         "/\u0017\u0011QjC!\u001eVYmXl\u001f\u001b\u0018l[:\u0005\u0007\f1v):LRF\\:\u001eID7^6J\\\u007fMc83zuwi!\u001eYEzN\u0000\u0010g\u000bj\u001d!\u001dPV`B3BRyA\u001dp\u001f~PGBs\u0019y\bHM\u0012\u001cJOq[\r:}~hf#'\u000fH1dsKMYy{:\bTpp",
         "l\u001ec\u0001m<b\u0017$\tj'/\u0016iHu<`>>\u0016e\u0010K\"\u0005\u000eh=TM\n?=\u001729\u0007TAg@C\u001b\u001akbw?:\u0002leq\u001f\u007f\"waO5\u0002\u000f4\u0004q>\u001b\u0004U\u0018[\u001c\u0003\u0015P 5+,\u001bM\u001180\"\u0014u45:\u001d\rkg48x*F8I0\u0005\u001dI\u0014gH\u0019]K",
         "Z\u0011 o\u0000CD\u0019: \u007fCU\u00053",
         "#n\u00102\u0003L#n\u0007n\u000fC9%\u0007p\u000fV>TW-^",
         "=Mw7A[6Bfx=B9B`4\u0003R",
         "QAOMAL_H\bEFW\u0012IE\u0004[LkE\u0016EK\u001b\rL\u0017w~\u0014Rt5T]b~\u0014\u0005Y_o\u0004V\u0012VDFUlPPA\u0010pf6BaM\r\u001d\u0007\u0013\u0019iUW1a\u007fOo];SXqRF,GEBe\u0015R\u0018p\u0014\nj'\u0011p\u0012eU4lRQTi\u0014T]w\bFSF\u0010",
         "au#\fPbau4P\\m{>4N\\x|Oe\u0017\u0004=",
         "\u00143y\u007fOy\u001a:>wHbW;s6QQN%&!B|:<\u001c'^t7\u0007\u0002BPF09.t\u007fQ<7\u001da\u0010/ '\u001c nXH\u00101B_rJ\u0010f@ut8\u001a\u0015fwB\u000e=\r*aE*\u0011\u0018[rN.\u0014c*~Y/dg$c]0\u0001b|`l\b\u001d;J`f\u0001\u000f/\u007f\u0011",
         "dw\u0000p4tdw\u0017,8{~<\u001728nyMCnj",
         "\u001e-P\rV5\u0010$\u0017\u0005Q.]%ZDe\u0002;\u001b+\u0013Mo?\u0004\fVe6\"\u001a\u0010Wj\u001e)\t\bSI2)1?\u0013\u000f\u001d9|:\u0019x9\u0015?9\u0019[\n\u0006\u0004F:n\u0000)\u0006F&\f\fK\u0001.S\f\u0018\t>G\u000b|\u00024\u001c/\u0003\r\u0000\u0001\u0006&\t\\*\n\u00129\u0004[->8\u001f\u0011U*=\u000e\u0012\rf",
         "*Yyg}j*Yn;qe0\u0012n%qp7c;z'0",
         "\u001ehr!y{\u0010a5)~`]`xhUW\u0004H9 [\"<`\u0019\u007f|S\u001ci\r*^,EJ8'iE\u0001:+8%z\u0011~4\u001aYQ=k:\u000bR[1:)&R[+I;&qG\u0000l\b\u000bQC6z5t]]\"o7\rZ#Aj4\u001a&M\u0007]\u0016 wrGXk\u0001\\q'4\u0019\u0001Q",
         "j..C9/j.9\u001f5 pe9\u000155w\u0014hUlp",
         "\u001c.\u0011\u0011k\u0019\u001c.\u0006Mg\u0016\u0006e\u0006Sg\u0003\u0001\u0014T\r0H",
         "I?3V \u0019I?$\n,\u0016St$\u0014,\u0003T\u0005vOtI",
         "p\fW?\u0011Zp\f@c\u001dUjG@}\u001d@m6\u0012&E\u0001",
         "|\u0014\u0019s'~r\u001d^{ e?\u001c\u0013:\u0007H(;|l/'c6\u0004j\u001dpBHUF#Br3QD)D) ai\u0002YRGCU\u001cRf&{n( @ x+\u0000\\EGxT\u001ait!N'\b_dCfrxD$3\u0004T?Pi\u0002tX$wG\u0017EW pU;ZF{]A\"CS6",
         "\tO,1iA\u0002@=~\u0014Y\u0011G47",
         "T.\u007f5CI!\u000et:R\u0006@\u0000\u007f1V\\4",
         "V3\u0003xGEX:Dp@^\u0015;\t1k^v\u0019KQm}x\u0006\u007fffiX\u0002w!`Zl3\u0014^mh_eImzEm%G\\h_~\u000e\\`TGi;_Cg{]eGc\u001e\u0012z\u0007|[bi\u007f\u0004zRW\u001cmgELc~U%\u001er]Av }\"D\u0013we\u0014~L{\u007f:LsZ",
         "0p3\u0002%sf{9>5%}\u001ejZ).\u0001<{\u000eo=g;i\u000eT",
         "\u0007W[\u0016\u00175\u001a\u001a\u001f\u0010v)\u000b[D\u0010\u001a\u001bY\u001c\u001dGGL\t\u0018[\u001b\u0004|^I\u001c\nv",
         "OA<#='\nLrvW \u001bP1Nm-\u001d\u0011\">*-\t\\M",
         "\u0019%\u0000h=}\u001ev\u001c)LwS8I\u0017\u0013~?QJ,(+-N\u000b$pI\u001bi\u001ah<rOh>o>[:s\u0003l\u0013M2.Jkt[\u0001r\u000e\u0017,#\u0007\u007f\u0015.\u000bvDEI\u001fv]\u0006x\u0011f\u0017rN(K\u001c\r\"\u0011[N\u001c7,$nNm4[8YO\u001f*-\u000e^N\u0012q\u007f9l?V*iEk\u0016*<pC{q",
         "k|w,jG3fo!\u0012^;i\u0014iy\\fjd.yH+\u0005/.}L*wt(#GW",
         "IKc\u001f6cWNjA_?@LLO#%zWHJ87Z0zVoeXV}Do^FI?H/f\u001dV6B_",
         "g\u0014RC\\m4E\u0013\u001a=9'Q&,M\fR?]\u0007r\u001ea\u0001V\u0007e1h<1:g9`\u0003U=x\u0005b!\r\u001ez&60P9z\u0018E \n\u0006~2kCP!l\u0019a\u001eR\r\u0005>h4\u0001\u001a\u0000\u0018A\u0004+9G7{'\u0005:].HGS\u001bM1g\u0010\f5Yg{@\u000f\u0013V7bL\u0015|\u0006!d\u0006\u0011\u000e]':\rl",
         "7XA\u0002D\u0005iME\u00078\u0001fTK\tT31\u0019\u0017S8\u0018s\u0018\u0010\u0010^\u001fa\u0018+Q\t^nJZ\u0002\u0004]i(\u0014\u001e[\u001azZO\u0007[\u0016\u000b",
         "7&;\u001bv\nbtc]\n\nj8`\u0003f8:z:T\n\u0013\u007ft;\u001al\u0014mt\u0000",
         "@\u000b\u000f\nm\u0004\u0018\u0011\u0017\u0007\u0015\u001f\u0018\u001f\u0005\u000f\u0015K\f\u0011\u0012\u0004g\u0010\u0015\u0011\u001eu",
         "I+s6X?\b\u007f\u007f2c\u000br8@\u0000\u00022Y#,\u000b^`H\u0000N\u0015\\\u0000o'u*\u0006a\u000b\u0000v#\u0012ao\u0000+1*\u0002G\u001eAl\u001c\u0000\u007f\rx:\u001e=t~{m-4x'^+/#o/L\r;\"i\u0010 \u001b'<v\u007fs+\u00117\n\u0003v\f3\u001fXy@\n#2|\u0007ah#)V\fQQ\t?U.k?\\i\u00068\u0011-\u001bi\r>w*\ti6",
         "m]\u001a\u0002\u0002\u001b+\u0007\u001f\u0019kG~\u001e\u0011\u0015\u0007u(\\@OS\"o\u001aAI\u0015Dh\bAr",
         "(X/g:ah[/x\u0005<iGnoy:o*-gt0\u007fKhj:e\u0015",
         "\u001fsBb\\\n_)F|2\u0017HnixlI\r\"H=\u000bO\u000b%@b}3\u001e!ep`\u00168\u0000FLl\u0011<(F^\u0003\n\u00163EPhK\\<f\u007f\u0002H\r\u0006NBk\u0019\\\u007f\u001eou6=\u0001MDN+\r\u0018n~\u0003*/zEGH5\u0007!XjT?<(o:J<\u0016'~dSK\u0016\u0013h\u0000NJ\u0018&\u0019k\f\t^.$",
         "r\f\u001d~ds{\u000eZ+\u0002j{\u001f\u0006|nX-X^*<\u000fj\u001bV |im\tV\u001bf`m\u0006\u0000gob*Sf",
         "10\u0017Jw+ml\u0016\u0002\u001e!m-@\u000e\u001e'xf\u0016\fx jf-Mn8~'_\u0016w8rV",
         "r\u0017\u0010%\u0001<1T@{l>oA3E)\u0014\u0019!-P\u0005\u001a/2Mj\u0012\u0007>?#nP\u0002.2AL04\u0001\u00122h\u0006#<T!k\u0007 <<K^\fa\r#\u000f\\\u0002+\f$\n{%$}S;_=\u001a?\u0017J%\u0010\u0019\u0012\f\u0018T/\u0006\u001e!;R \n\n\u000b,w.7<0O^ ay\u00157\u0015\u0010#sV\u000fs\u00171smNe\u000f%2\u001f\u0015|\u000f)C",
         "O.\u0007\u0001+s\u00174\u001f\fSb\u000f:\u001e\u0017/d\tW]\u001f\"n\u00196\u0018\u0012l;s",
         "/y\u0005\u0017%\u007fs%\u0004_Lj23Vo74CB^a\u0005}U`BM|J\u007f`c\u007f6DaACK(h/R}v6Jy!\u000e\u0010\rjCx]hwTFBBKs^zb_]\u0003w#/{\u00153FbdEo\u0007@\"DGP\u0002wpuZM\u0002MZ\\ss.A/cg\u001f/}OE\u000f/&i}qEAs?.g?S4?%aYT&?\u001e$B@7rl\u007fD\u001e<\u000f",
         "A\u0019z4QU\\T>20IM\u0015e2\\{\u001dX4e0\\EQl7_UR\u0013aUACD\u0004t3T^\u0010\u0012\u0005",
         "\u001cz\u001f\u0011H\u0018\r~IUu\u001b\u001a>'\u0002\u0011\t\u001aBC\u0000\u001eE\u00182\u0004\u0000\n\bw",
         "\u0002\u0016\u0003N%+AH\rPU}\u0017R}YUn\u0002\u001e\u0007K3i\u0010\u001e<",
         "q\u0011\u001a8vw$CB~\nw,\u000fA fE|C\u001f{\ny>\u0002B<4\u007f#\f\u0010G",
         "\u0011JPV\u0013k\f\u0007\u0014Prw\u001dFOP\u001eEK\u0003\u0013\bL\u0012\u0012\\PH\u0012~MGLGr",
         "\u0014\t5\\\u0016\u0019\n\f<\u0002\u007fJ\u001f\u00159\u0011!M\u001f\u000f=m\u001f]B\u0014 UDBK\u001eP",
         "$_Z`O\u0004g\u001f\u00191u\u000bvJ\\+\u0012\u0012\u0016>c(76 ;`\u0004OS\u0003<Y3+\u001f\u0003\nY\u001b*\u00010\nz\u0018\u000bR6,G\u0013?>!\u0006\u001d\u000b\r\u00055(I>\t\u0010\u0018\u0006C#H\u0014\u001c\u001a\u001ba\bT&>\u001c\u0005\r#\"\u001d\u001c\u00151\u00150\u001aC7\u001b$\u001e\u000f{`0?gYK!\u0018\u0000++tZ\tV&\u0002\u001b1K\u0015`\n&e\u0005\r$\u0017T>\u001c\r(f",
         "~\u0006\u0000z?\u0000p\u0007W<\u0001\u001a WUBzDQ&]LH\rG\u0004A`1:m\u0004`R{4s%@fe\u0018=6~[{:kE\r=@\u001aQ\u001c^E:$T&Af>.h\u0006\\pN\u00071Kx8~6p\u0000FBJ00 D}O\u0007b\u0011Y`O=H8p^c1=\u0007d2b\r]!\f\u0002n@s\u0017N29\u00114\u0006<m>\u0000`\t\f:oGq{@z1Dr\u001dGh1\u007fl\u0002\u0005dqG7\u001d\fn\u0001",
         "x\u007f\u001e4Xol{\u0010='tm*o7Lv0)\u001fpLb}FTpHf|4\u000fv\u0016m\u0001",
         "\u0007\u0010ZY'\u001f\u000e\u0012\u001d\fA\u0006\u000e\u0003A[-4_A\u001c\u0001qc\f@^P3S[\u0011\u0019AA",
         "Z\u0004W1JuZ\u000b\u0019bqq\u001bGz7\u0003^Z7TE?jv5\u0019Q\u0017,Q%CT\u0015ep-Qd\u0014EV;\u0012M-yS&Jo<Rn l5H+}\"sy4fj2c6:p{ZyW\u0016D^4\u0013;\u0011Qt\u0013ij:NY\fZG\u000fzp\u001b\u0013g8tJ3fF\u0017u\u0006\u0017L\u000bAv\f\u0014Tn\u0014$TR(",
         "V?t\u001f\u0001R\u0016/:\u0015{\u0004_.n\u0012\u0007\u0004/9n\u0014\u0014\u0017W\u007f\u007f\u0006\u0004i\u00103f\u0011\n\u001bK*f\u001d{",
         "Q'\u0015Vr?X6\u001c\\\u0012!\u001aq\u0010TU5P1\u001c`@\u0007\u000b\u0000\"W)ytd\u0001Kw;\u000f'@@L\u000b\u00068\u001dn/\u0001Hg.jP\u000ed\u00110w*\u0000g\u0003;\f|~Hd@YK*[bKZ@\"_e=\u000b]\u0003Q%\u000f|+\u0016o%-Iy\t{`>]c&V9\fAR?s\u001aN0v+M8\u0016L\u007f)\nmpLjt\r#\u0016Kxt6f\r_i9D=\u000b\u0001bD",
         "p,\u00021G=#}Ch&i0iy4\u001avB9uW\u0019^'\u000eE`^jF\u001e\u0004VyOB\b\u0006PaPQ|fKCrq8pVAF`\u0017sgVML\u007f\u0001^\u001dJV.W`LP#\u0019^@\u001cV\"<z?`BF8@P|Va+pO[6zuy~G1b4x2VRN;{\u000e\u0019|\u007f;M|Be\u007f7<",
         "\u0014\u0000'@qaQ\ri\u0015\u001b`D\u001a\u0010@k|-Z+B`}_\u0001-\u001ck\u0000",
         "\"\u0017j%4?~Kkm]*?]\f]\f$AL6A;.s\u00129}<2] \tx\u00115O\u001flp u_:\ta\u0011)k\u0018(b\u0014\u0004|4)&<3n#h`d0x#aB8\nX \u0012%\u00063,\f1B7\"T*!D\r\u0016I\u0014\u0016v>\u001dh47D!\u0014}\u000f+\"b\tY\u0010\u0015\u001d3#mJ.a>wu\u0012Px$7kAiwd>}qk`24n\u00030fl?\u0013",
         "\u0014\u0002\\61\u0012K\u0019@9Q\u001b\u001b\u0018C.=)MY\u0019rh~\n\u001c\u0013r/\u0018\r\u000e\u0013I-\u0006F_]/*\u0014Fd_1aE\b\u0002X#a~\u0012\u000bX,7\u0002\u001b\t\u001fyQ",
         ":wH|K\u007f{#Dxp\u007f>ywf/_8 rQ,@\u0006uMV\u001eE\u0014aDb,U\u0019@KG\u0002@,[pC3A|SO*\u001cz\bvSE\u0012yz{\u0011Z/F}[\u0015Q-z!$A]\u001eI\u001ep\u0016CMb\u000fbTiI%\u000bwnV\u0014V?aui\u001cs\u0004GdV\nc>xX\u001bJr.-Ek\rr:`*$\u0000z;mX\u007f\u0019z7\u001c",
         "\u0003R--i\f_\u000e,e\u0000\u0019\u001e\u0018lr_\u0015MY|%9\u001cLkI*f$nHj\\JD^EhQ0\u0006IJsxa<\u000bLv.D6m^Vs9M\\\u000f.Wa\u0007j}Hq[\r`OoOf\u0016w[r|QE\t\u0004G*>:|\rG,Q\u0005opeo`9OHjI<\u0016\bZ'\u0015|\u0004\u0002\u000fis{\u0016\u00024}sc\u0012HZ(%0\u00042",
         "Bup\u0007x5\u0015}y\u001eiT\u0015*`\u0012|(\u0007 vw,mG+ \u0016x8\u0012!\u007fw,l\u0011=w\u0016{d\u0018$fw",
         "\u0018]\u001b{=<\u0018\u0002QpE:\u0011\u000b\u000e\u0000$\"\r1\u0006\u0006\"#\u001c\t\fJ/8\u0015\u0003\u001b$znF\u0015a$) M\u0013\u001d)}8\u0015m",
         "Xov>kYE\"28\nETci8fw\u0007&3o\n\u001bDpr\"x@B.y_",
         "\rfd%IU\u000ft<\"'KH1d\\IV(z\nT\u001eQ'_?.U^\u0016m4$\u001f`#\"\u0014\\ws>S\"wDB\u0014W\tsy\u001f*taL|i#v)#Wk.a&t_c-Q\u001edKV\u000b~9{LK/S\nsIuXp!zml\u0015b\u0001fkg\u0005!i_^B\u0000,\u0000\u001e[VT&&x\\DT\u001dgnDP\u0015o<wD\\d",
         "Ib\u0007ElZ\u001c0_\u0003\u0010Z\u0014|\\]|hF;\u0005\n!?\u0016?CVb\u000fAn\u0004G\u0010",
         "\rq\u001f'\u0012\u001eN2Oy\u007f\u001c\u0010'4t\u00155BI2s2B{D#+2\u0010gTBrEHW`EM\u0018HD7\u001aZ\u00052lv&E\"\u001b`K\u000eFA\u0015\u00027<p\u0002\u0000MUEZ'\"p5\u0014.=\u0001UUB.\u001e%\u00042\u0006]NEA@:uO\bRD\u0000\\%%bH?q\u0018\t[Q\u0004\u0017\u0003\u0001\f0\u0000q\u0004\u0013\f\u000b\u0002oOBBm\u0005}Oy",
         "\u0010X\\GA2\u0006AZW&+\u001b_\u0006_J\u0019O\u001cY\u0007\u0019N\u0012L\u001d]@2\u001bNZ\b&",
         "3@@1Rj&]\u0014'#i/SD;O[}\u001e\u001cm#}%\u0014\u001e3\\|>IF\\",
         "ew\u0002f;!3|\bZ4x0:_\u001d$\u0011(?\u0002a4w/-\u0002Z{!d{Cj-*nG",
         "}0~qAj*`o3:e8]vdU`.m\u00110Gk8|ckA53\u0001",
         "q\"\b\u0005\u0019\u0005o'\u0001[pFw=\u0010Y7V\u001e9\u0014\r\u0016H&b\u000b\u0004\u001c8q\"\b\u0005\u0019\u0005o'\u0001[p",
         "\u001c\nKR\u0012\u0003\u0001G\u000fTs\u001f\u0010\u0006TT\u001f-GF\t\nNz\u0019\u0015OV\u0015\u0006\u0010\u0017\b\u0003s",
         "\u001d\u00017\u0012Zw\t\u00059\u001b%}\u0003\\\"+\u001fn\u000f\t)[Xn\u001bDF",
         "\u0006\r!w\r\u001eENq)`\u001c\u001b[\u001a\u0006\u0007\u0012\u0006N!\r\u001eFy0?\u0018.Ie\u000f\u0011*\u001b\t\u0007\u0012\"\u001f:0u'\t~\u0019B~\u000b\u0002\r\u0005\bk\u0005\u0006\u0002,\"EI\u001951:J2;\u001d'\u0001G\u001e,\u001f''r0\r\u001f\u0006AR:2'<(x\u000e\u001d:+#I7%\u001e\u001d=K\u0007\u001d$=\u0002[\u0005\u0001G_\tT\t15\u0004\u0010T\u0005@",
         "n_7\bC4|N,\u0016|)lUT\u0007\u0005ukCl\\\u001a|a34\u001eE*}\u000bo\u0001L \rS-^\u001a<5\b2W\u0010L",
         "n\u0019\u0012/uS|\b\t1JNd\u0005q 3\u0012k\u0005I{,\u001bau\u00119sM}MJ&zG\r\u0015\by,[5N\u0017p&+",
         "\u0004|qG-_\r~6\u0012KF\rojE'tY\"5\u001dr#\u0004c{\u0012*Z\u0002|jIKM\fm1\\7@Xui\"p^\u000fhwP+XQc\n",
         "p5q\u0011e?t5v\r\u0004k,8o\rmg\u00156o\u001di\u0001p\"d\u001bys+$:\u0010\u0004",
         "\u0015JX)k\fK_\\,\u0017\bDFR\"{:\u0010\n\u000b|-m\u0014H\t$(QTK\t;\u0017",
         "M\u0003_+0$NT\r6\u000eq\u001dCw;Ifu>@mLJL\u0006\u000e%weL\u000f\u000f8iKk\u000f_oEwo(L67z\u007f)r\u0007v(\f)\\\u001fR*V%JoAO\\\tK5bzO\u0005B8hXO\u0016_;`NU4TjO$K7^,wu_7S:2Kj-\u0002\u001b2jT\u0010bUs%\tU\f?ot\b\u001d2",
         ",\"?$\u0014\\/d>4S9p7h)hIQ#y=qPZ{\u0003\u0000tzub\"\u007fD@Jv\b6BRkJ\u001f\u0012n\u0004GJy3mvmE$!q\u0004hV)%Etxg+5G\u0000KX=\t\u0013CWa$3\u0012pjC\u007f&Y\\{P)\u0015yyJ|\u0003+Lg+J\u001c$V\u0006[[)2+Em+\u007f1MB\u007f+D3S\t.e\"4A\t\u0015",
         "O~\u0000\u0005b\u0001\u0016k\u000e_\u0007\u0001\u0002=r2w\b\u0014_B\u0016;\u0014Sni*M\u0016U^n\n_'LTi$75E)\u0000/i\u0000h!\u0000\u000fL\u001bmkP=k<iIm%d \u0015u\r\u0012][TXR(|\"T(n+w\rNTLW7/iPuWN5|,\u000e?|'J,Y\u0004M\nq)to<\u0019AjM\u001dg\u001f\u001fa0",
         "<M\"fvt(I,o\tg>96'uwEO.0r{7\u0014(ny\u0006",
         ",Wg`P_rBce,[}[mk@i \u001b3=,Bh\u00176rJEz\u0017\r<N\u0005o[hi\u001c])'",
         "Z\u001ft:t_\rN3+\u0006\nX\\k1j8\f\u00181k\u0006\u0000\n_g$6W[\u0018vVh\u0003K\u001bu*eWSC\u000b",
         "\u0018M\u000e\u001cu%\u001a[QLO/\nUR\u0012#\u001d^\u0013\u000fHvJ\u0017L\n\u001c-%\u001e[H\u0011O"
      };
      m = var6;
      String[] var7 = new String[119];
      var7[1] = "java/lang/Integer";
      var7[5] = "java/lang/Boolean";
      var7[11] = "java/lang/Void";
      var7[16] = "java/lang/Long";
      var7[22] = "java/lang/Double";
      var7[25] = "java/lang/Float";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "RocketExtender";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Makes firework rockets last longer. \n\u0001Old Grim v2 only.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "rocket";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "extendedrocket";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "grimrocket";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "%.1fs, %.0fm";
   }
}
