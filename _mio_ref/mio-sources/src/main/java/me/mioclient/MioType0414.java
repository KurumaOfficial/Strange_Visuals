package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class MioType0414 implements MioContract1416 {
   private static SpeedMineModule m$$yX03YPozJDQGxxfVfoxtDymHHqq7AXiCKAQ2MbAspk8gACNu7jz5Is3pCLRpChFQzUIi0moQy1lS1KKc5qEFVWOv1uvhnlCDn;
   private final List m$$jgy7vfjbvg2EXy7w2KU4OuKfbQp45BS8dwEy2dYxhwqCVlKC4A7JTLKhjdAD0URdMpylMoQCSVDqWJgmXfVubwnTVSRZQ1o4g = new ArrayList();
   private final NukerModule m$$bT0KyYl9ju8iCklVVh30YeM5u4Ig3uQuczvkuNDt7zjgSZEFxZL5wrvdqnOtYvxC2nJZWeDJ3F1D0sPvyywrMRxRkt3mw9dbU;

   public MioType0414(NukerModule var1) {
      this.m$$bT0KyYl9ju8iCklVVh30YeM5u4Ig3uQuczvkuNDt7zjgSZEFxZL5wrvdqnOtYvxC2nJZWeDJ3F1D0sPvyywrMRxRkt3mw9dbU = var1;
   }

   public void m$$g68LHQS9dXtCgNnldFAhgCOcDSHvFnr6KnvO64EbkxaxnLgFdnmjA6CgvOwiRECuiRSI1qsn1hcLZkpzMPCJ9QJdy1NXw8SgW(BlockPos var1) {
      BlockPos var3 = var1;
      List var2 = this.m$$jgy7vfjbvg2EXy7w2KU4OuKfbQp45BS8dwEy2dYxhwqCVlKC4A7JTLKhjdAD0URdMpylMoQCSVDqWJgmXfVubwnTVSRZQ1o4g;
      if (!var2.contains(var3)) {
         BlockPos var5 = var1;
         List var4 = this.m$$jgy7vfjbvg2EXy7w2KU4OuKfbQp45BS8dwEy2dYxhwqCVlKC4A7JTLKhjdAD0URdMpylMoQCSVDqWJgmXfVubwnTVSRZQ1o4g;
         var4.add(var5);
      }
   }

   public void m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(int var1) {
      List var10000 = this.m$$jgy7vfjbvg2EXy7w2KU4OuKfbQp45BS8dwEy2dYxhwqCVlKC4A7JTLKhjdAD0URdMpylMoQCSVDqWJgmXfVubwnTVSRZQ1o4g;
      Predicate<BlockPos> lambdaLocal3 = this::m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH;
      List var2 = var10000;
      var2.removeIf(lambdaLocal3);
   }

   public java.util.List m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(boolean bl, int n) {
        java.util.List<net.minecraft.util.math.BlockPos> list;
        java.util.List list2 = this.m$$jgy7vfjbvg2EXy7w2KU4OuKfbQp45BS8dwEy2dYxhwqCVlKC4A7JTLKhjdAD0URdMpylMoQCSVDqWJgmXfVubwnTVSRZQ1o4g;
        if (list2.isEmpty()) {
            return java.util.Collections.emptyList();
        }
        java.util.List list3 = this.m$$jgy7vfjbvg2EXy7w2KU4OuKfbQp45BS8dwEy2dYxhwqCVlKC4A7JTLKhjdAD0URdMpylMoQCSVDqWJgmXfVubwnTVSRZQ1o4g;
        if (list3.size() == 1) {
            java.util.List list4 = this.m$$jgy7vfjbvg2EXy7w2KU4OuKfbQp45BS8dwEy2dYxhwqCVlKC4A7JTLKhjdAD0URdMpylMoQCSVDqWJgmXfVubwnTVSRZQ1o4g;
            net.minecraft.util.math.BlockPos blockPos = (net.minecraft.util.math.BlockPos)list4.getFirst();
            return new java.util.ArrayList<net.minecraft.util.math.BlockPos>(java.util.List.of(blockPos));
        }
        if (bl) {
            java.util.List list5 = this.m$$jgy7vfjbvg2EXy7w2KU4OuKfbQp45BS8dwEy2dYxhwqCVlKC4A7JTLKhjdAD0URdMpylMoQCSVDqWJgmXfVubwnTVSRZQ1o4g;
            int n2 = 1;
            java.util.List list6 = this.m$$jgy7vfjbvg2EXy7w2KU4OuKfbQp45BS8dwEy2dYxhwqCVlKC4A7JTLKhjdAD0URdMpylMoQCSVDqWJgmXfVubwnTVSRZQ1o4g;
            net.minecraft.util.math.BlockPos blockPos = (net.minecraft.util.math.BlockPos)list6.get(n2);
            net.minecraft.util.math.BlockPos blockPos2 = (net.minecraft.util.math.BlockPos)list5.getFirst();
            list = java.util.List.of(blockPos2, blockPos);
        } else {
            java.util.List list7 = this.m$$jgy7vfjbvg2EXy7w2KU4OuKfbQp45BS8dwEy2dYxhwqCVlKC4A7JTLKhjdAD0URdMpylMoQCSVDqWJgmXfVubwnTVSRZQ1o4g;
            net.minecraft.util.math.BlockPos blockPos = (net.minecraft.util.math.BlockPos)list7.getFirst();
            list = java.util.Collections.singletonList(blockPos);
        }
        return new java.util.ArrayList<net.minecraft.util.math.BlockPos>(list);
    }

   public List m$$wLQuyscpfyc2Z2gN6627bM6TMSBcrjeUxBpWiy9AmfBWOKXG1p6hrIbnPP8iw5E5bvsE8Mw0DCwFZS5QV5mVlEnmpg7BgmuU3(int var1) {
      return this.m$$jgy7vfjbvg2EXy7w2KU4OuKfbQp45BS8dwEy2dYxhwqCVlKC4A7JTLKhjdAD0URdMpylMoQCSVDqWJgmXfVubwnTVSRZQ1o4g;
   }

   private boolean m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH(BlockPos var1) {
      SpeedMineModule var3 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      if (var3.isToggled()) {
         SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var5 = -9902772;
         SpeedMineModule var4 = var10000;
         MioType0238 var17 = var4.m$$wl7fv9MDfPu6Hklmk3dyPGnAgr7blkV0WIPFWeEmZTe5O8bPCA4NLSdoFMyuEIjYP5WoAgMUrYUGk32xDvl36QIbGWT62lgZ2(var5);
         int var8 = -214926754;
         BlockPos var7 = var1;
         MioType0238 var6 = var17;
         if (var6.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var7, var8)) {
            return true;
         }
      }

      BlockPos var9 = var1;
      if (!MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var9)) {
         return true;
      }

      ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var2 = ((Entity)var10).getEyePos();
      Box var12 = new Box(var1);
      Vec3d var11 = var2;
      Vec3d var14 = MioType0725.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var11, var12);
      Vec3d var13 = var2;
      double var18 = var13.distanceTo(var14);
      MioType0042 var15 = this.m$$bT0KyYl9ju8iCklVVh30YeM5u4Ig3uQuczvkuNDt7zjgSZEFxZL5wrvdqnOtYvxC2nJZWeDJ3F1D0sPvyywrMRxRkt3mw9dbU.m$$sJyc0HTNmWYHvmci4nBBGM3wv6QJO3hqsCQQ5uhLfgV1TDlMUiInjeQvnpuXqZgeisXr3IdwPRWiMj2sYh3mirCjd5sb8fy7N;
      Float var16 = (Float)var15.getValue();
      return var18 > var16.floatValue();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
