package me.mioclient;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.EntityView;

public class AutoTrapModule extends MioType0259 {
   private static LogoutSpotsModule m$$6okBfAJqUYQb5awCLp7MsMv8vN5zmySP9IXHTvF3nFRziFrgGGT2WVbzWA0VoghsRS5NIUtyyF1FftgpJZCfIeR8Tk0yq40JV;
   protected MioType0042 m$$12orZkvR7flsxlGaRpbcmYPMhcMuQKD41ANU69yxDAjAtlMRRUPUc6ZjzhS95ATcwgjOEROvEQRuDnJkLVISx4h6XP7rQqSmz;
   private MioType0042 m$$W2kFjCdcD1gkgLWpusYa88Hn49NmzEK2oETjcMogphlIH0iIuNs99ag2qLH9QfOFWvWzclPIRCKPKrSbtKRd2xt2aQXQ7h5mL;
   protected MioType0042 m$$Yt9fLHeNAQOTXlG81sT2w8rnps3Ye1ulOCf5auH2EGoy0wxlla0O1GWa2Ha3Q3xOZH0r5tanMBKGboMAPEkvNqrVj1GmhqqT0;
   protected MioType0042 m$$dHANn6DnYekKNyDIwiMEGaNVFYuvalSdMcgg7izNdEYAqSMf7zXB8ZzEOlJ4GG61sUDWgL5PYabtALp1kFGpuUQ2Q7Vra6ejT;
   protected MioType0042 m$$FThO7JxofFo49MoQjXxkx6hv9p8HajKN04dcRdPtf31DF4pLg9vMSusYFQO7pcbFVS6z3tIJxDwQTMIxb1N70iauh0MNaLHIh;
   protected MioType0042 m$$0sEKUsPYEGTHMI3RRg7gDHx92C6Bts5zYaslDqdKCv4Bts12LBDCnGLZP2pB75JBxUFG75laVYm8ZDhEMRVRNEchHSwYGKB8V;
   protected MioType0042 m$$O2lZ1NM5YiI3axwW0kzyQ0m8IYiWvKgDcWbKesyDczkcQHkRWpfByAUrYKWEKJJWzGQhWVExGoY8iw00Z0z4ulqipG4uLFODk;
   protected MioType0042 m$$bCMp8D1av1KiUBEyWV3oJl4F1kYaJZBbZZaYVFCmYL7GVkX8GumKRoGW2P99ZzyKi1fyUxXQGz1zIqIEzZeb57V7YJA9hFWuT;
   protected MioType0042 m$$Xk9HW4bC74YcoXwg5tA7ZqV2Lz46jEg3R1LigFmRveWgpdyEz8G6kYkCsbf75nWHeFzpiGqoqFjrjv4NCvIEadCJZ2RxhoUOc;
   protected MioType0042 m$$FyzWg88cwPC9iAmArrOLIPhJl9Dq8hq6ggE3cDok6gT2pZP7Cxs7AC7Qy7KRm5Q0xMpwvNh0nmvnkO2XdnV99RTIZbk0VmCVb;
   protected MioType0042 m$$sZZB3YQsUre35VOoRrkLsodB5Fnmw2ZbT9ZKhp8hT17gcqfmfOAIKFePRjGC8N26HxJJCCzR8BZZCjpUhJvgXh2W71Anfw2hi;
   protected MioType0042 m$$RF6Ny3A5bs6bvE4m6wS1BbFT5vP1Xu5nYX8lCSFgWIdbhuPGmkQqkOlf0n25JLWwkjOeseRP9GclDP2VUs9n3Xagx4ZE2tDeG;
   private MioType0042 m$$NzoGU4W80T1OafGGIt74uuJf34xRXaUd1Z0X05EnzgbvD9KfJi74ddVFLYBzBYxypIROOoziRUsqATcl7IzQIB4BFdgGSgxrL;
   private Object m$$ZnrC2wBSDHPoWX48nR7hhpefYSchXghrvGBOLqJmSQflRjRETKYOcJjQXOZXOyPbMv87YGqcILiomkaO2Hs1gWOWLmGMOf7iY;
   private MioType0437 m$$YjTJasGsjwsiddb1ppnyrQY7a7H5numnVrwzAGzkrYRhiHceTzhvUDeJFXv7d6Rx6H6trlaQEzbzKn0CcPBBJp3stDPp9oRwP;
   private PlayerEntity m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
   private boolean m$$7BvAt6OZVvzR9sRHduzGT51QIEXeLRsYrvWbaDlSC7jjdTXl9FxndRiatSSkcybKNM8NMpceyZpVG4mz9Ieecf6jwp7JmhQgg;
   private boolean m$$xEMKGcxZ3YcdQuf7DsiqkLkT1J1NyHBFFb6mab3GfFys4cYzpdevyWMnRmdjrklBdKhiuijcLOJ7D8dYAVcjNQlZGIt3K6BVh;
   boolean m$$ov90zetDOjcTyQR1MQmu6mq6LfGHG4EndQVTFPYcetDajH8N9A9Er2oZ82S2aI3hR62y1IGrz0yLx5bsP0CyIYKUr2T06AG6D;
   private static int protectionSeed = 148724587;
   private static String[] g;
   private static String[] h;
   private static long[] o;
   private static Integer[] p;
   private static long[] w;
   private static Long[] x;
   private static Object[] M;
   private static String[] N;

   public AutoTrapModule(String var1, String var2, MioEnum1311 var3) {
      super(var1, var2, var3);
      String var10004 = recoveredText$0();
      int var4 = 1084227584;
      float var5 = 5.0F;
      Float var10005 = var5;
      int var6 = 1065353216;
      float var7 = 1.0F;
      Float var10006 = var7;
      int var8 = 1087373312;
      float var9 = 6.5F;
      MioType0535 var10002 = new MioType0535(var10004, var10005, var10006, var9);
      String var11 = "m";
      MioType0535 var10 = var10002;
      MioType0535 var13 = var10.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var11);
      AutoTrapModule var12 = this;
      this.m$$12orZkvR7flsxlGaRpbcmYPMhcMuQKD41ANU69yxDAjAtlMRRUPUc6ZjzhS95ATcwgjOEROvEQRuDnJkLVISx4h6XP7rQqSmz = var12.add(var13);
      var10004 = recoveredText$1();
      boolean var14 = false;
      MioType1316 var16 = new MioType1316(var10004, var14);
      AutoTrapModule var15 = this;
      this.m$$W2kFjCdcD1gkgLWpusYa88Hn49NmzEK2oETjcMogphlIH0iIuNs99ag2qLH9QfOFWvWzclPIRCKPKrSbtKRd2xt2aQXQ7h5mL = var15.add(var16);
      var10004 = recoveredText$2();
      boolean var17 = true;
      MioType1316 var18 = new MioType1316(var10004, var17);
      MioType0042 var20 = var18.m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI();
      AutoTrapModule var19 = this;
      this.m$$Yt9fLHeNAQOTXlG81sT2w8rnps3Ye1ulOCf5auH2EGoy0wxlla0O1GWa2Ha3Q3xOZH0r5tanMBKGboMAPEkvNqrVj1GmhqqT0 = var19.add(var20);
      var10004 = recoveredText$3();
      boolean var21 = true;
      MioType1316 var62 = new MioType1316(var10004, var21);
      MioType0042[] var23 = new MioType0042[]{this.m$$Yt9fLHeNAQOTXlG81sT2w8rnps3Ye1ulOCf5auH2EGoy0wxlla0O1GWa2Ha3Q3xOZH0r5tanMBKGboMAPEkvNqrVj1GmhqqT0};
      MioType1316 var22 = var62;
      MioType0042 var25 = var22.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23);
      AutoTrapModule var24 = this;
      this.m$$dHANn6DnYekKNyDIwiMEGaNVFYuvalSdMcgg7izNdEYAqSMf7zXB8ZzEOlJ4GG61sUDWgL5PYabtALp1kFGpuUQ2Q7Vra6ejT = var24.add(var25);
      var10004 = recoveredText$4();
      boolean var26 = true;
      MioType1316 var63 = new MioType1316(var10004, var26);
      MioType0042[] var28 = new MioType0042[]{this.m$$Yt9fLHeNAQOTXlG81sT2w8rnps3Ye1ulOCf5auH2EGoy0wxlla0O1GWa2Ha3Q3xOZH0r5tanMBKGboMAPEkvNqrVj1GmhqqT0};
      MioType1316 var27 = var63;
      MioType0042 var30 = var27.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28);
      AutoTrapModule var29 = this;
      this.m$$FThO7JxofFo49MoQjXxkx6hv9p8HajKN04dcRdPtf31DF4pLg9vMSusYFQO7pcbFVS6z3tIJxDwQTMIxb1N70iauh0MNaLHIh = var29.add(var30);
      var10004 = recoveredText$5();
      boolean var31 = false;
      MioType1316 var64 = new MioType1316(var10004, var31);
      MioType0042[] var33 = new MioType0042[]{this.m$$Yt9fLHeNAQOTXlG81sT2w8rnps3Ye1ulOCf5auH2EGoy0wxlla0O1GWa2Ha3Q3xOZH0r5tanMBKGboMAPEkvNqrVj1GmhqqT0};
      MioType1316 var32 = var64;
      MioType0042 var35 = var32.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33);
      AutoTrapModule var34 = this;
      this.m$$0sEKUsPYEGTHMI3RRg7gDHx92C6Bts5zYaslDqdKCv4Bts12LBDCnGLZP2pB75JBxUFG75laVYm8ZDhEMRVRNEchHSwYGKB8V = var34.add(var35);
      var10004 = recoveredText$6();
      boolean var36 = false;
      MioType1316 var65 = new MioType1316(var10004, var36);
      MioType0042[] var38 = new MioType0042[]{this.m$$Yt9fLHeNAQOTXlG81sT2w8rnps3Ye1ulOCf5auH2EGoy0wxlla0O1GWa2Ha3Q3xOZH0r5tanMBKGboMAPEkvNqrVj1GmhqqT0};
      MioType1316 var37 = var65;
      MioType0042 var40 = var37.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var38);
      AutoTrapModule var39 = this;
      this.m$$O2lZ1NM5YiI3axwW0kzyQ0m8IYiWvKgDcWbKesyDczkcQHkRWpfByAUrYKWEKJJWzGQhWVExGoY8iw00Z0z4ulqipG4uLFODk = var39.add(var40);
      var10004 = recoveredText$7();
      boolean var41 = false;
      MioType1316 var43 = new MioType1316(var10004, var41);
      AutoTrapModule var42 = this;
      this.m$$bCMp8D1av1KiUBEyWV3oJl4F1kYaJZBbZZaYVFCmYL7GVkX8GumKRoGW2P99ZzyKi1fyUxXQGz1zIqIEzZeb57V7YJA9hFWuT = var42.add(var43);
      var10004 = recoveredText$8();
      boolean var44 = false;
      MioType1316 var46 = new MioType1316(var10004, var44);
      AutoTrapModule var45 = this;
      this.m$$Xk9HW4bC74YcoXwg5tA7ZqV2Lz46jEg3R1LigFmRveWgpdyEz8G6kYkCsbf75nWHeFzpiGqoqFjrjv4NCvIEadCJZ2RxhoUOc = var45.add(var46);
      var10004 = recoveredText$9();
      boolean var47 = false;
      MioType1316 var49 = new MioType1316(var10004, var47);
      AutoTrapModule var48 = this;
      this.m$$FyzWg88cwPC9iAmArrOLIPhJl9Dq8hq6ggE3cDok6gT2pZP7Cxs7AC7Qy7KRm5Q0xMpwvNh0nmvnkO2XdnV99RTIZbk0VmCVb = var48.add(var49);
      var10004 = recoveredText$10();
      boolean var50 = false;
      MioType1316 var52 = new MioType1316(var10004, var50);
      AutoTrapModule var51 = this;
      this.m$$sZZB3YQsUre35VOoRrkLsodB5Fnmw2ZbT9ZKhp8hT17gcqfmfOAIKFePRjGC8N26HxJJCCzR8BZZCjpUhJvgXh2W71Anfw2hi = var51.add(var52);
      var10004 = recoveredText$11();
      boolean var53 = false;
      MioType1316 var55 = new MioType1316(var10004, var53);
      AutoTrapModule var54 = this;
      this.m$$RF6Ny3A5bs6bvE4m6wS1BbFT5vP1Xu5nYX8lCSFgWIdbhuPGmkQqkOlf0n25JLWwkjOeseRP9GclDP2VUs9n3Xagx4ZE2tDeG = var54.add(var55);
      var10004 = recoveredText$12();
      boolean var56 = false;
      MioType1316 var66 = new MioType1316(var10004, var56);
      MioType0042 var59 = this.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq;
      MioType1316 var58 = var66;
      AutoTrapModule var57 = this;
      this.m$$NzoGU4W80T1OafGGIt74uuJf34xRXaUd1Z0X05EnzgbvD9KfJi74ddVFLYBzBYxypIROOoziRUsqATcl7IzQIB4BFdgGSgxrL = var57.add(var58, var59);
      int var61 = 602860405;
      AutoTrapModule var60 = this;
      this.m$$ZnrC2wBSDHPoWX48nR7hhpefYSchXghrvGBOLqJmSQflRjRETKYOcJjQXOZXOyPbMv87YGqcILiomkaO2Hs1gWOWLmGMOf7iY = var60.m$$lPodpRjVe5fGo7LJ8Z4sYcKvdzhSwupYoF9mx2TE7i0yuappGXoH52rmDwooTecxCw26fuVp46x6sfJIc243qsjztCPedynDV(
         var61
      );
      this.m$$YjTJasGsjwsiddb1ppnyrQY7a7H5numnVrwzAGzkrYRhiHceTzhvUDeJFXv7d6Rx6H6trlaQEzbzKn0CcPBBJp3stDPp9oRwP = new MioType0437(this);
      this.m$$ov90zetDOjcTyQR1MQmu6mq6LfGHG4EndQVTFPYcetDajH8N9A9Er2oZ82S2aI3hR62y1IGrz0yLx5bsP0CyIYKUr2T06AG6D = true;
      this.m$$ov90zetDOjcTyQR1MQmu6mq6LfGHG4EndQVTFPYcetDajH8N9A9Er2oZ82S2aI3hR62y1IGrz0yLx5bsP0CyIYKUr2T06AG6D = false;
   }

   public AutoTrapModule() {
      super(recoveredText$13(), recoveredText$14(), MioEnum1311.COMBAT);
      AutoTrapModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var3 = 602860405;
      AutoTrapModule var2 = this;
      this.m$$ZnrC2wBSDHPoWX48nR7hhpefYSchXghrvGBOLqJmSQflRjRETKYOcJjQXOZXOyPbMv87YGqcILiomkaO2Hs1gWOWLmGMOf7iY = var2.m$$lPodpRjVe5fGo7LJ8Z4sYcKvdzhSwupYoF9mx2TE7i0yuappGXoH52rmDwooTecxCw26fuVp46x6sfJIc243qsjztCPedynDV(
         var3
      );
      this.m$$YjTJasGsjwsiddb1ppnyrQY7a7H5numnVrwzAGzkrYRhiHceTzhvUDeJFXv7d6Rx6H6trlaQEzbzKn0CcPBBJp3stDPp9oRwP = new MioType0437(this);
      this.m$$ov90zetDOjcTyQR1MQmu6mq6LfGHG4EndQVTFPYcetDajH8N9A9Er2oZ82S2aI3hR62y1IGrz0yLx5bsP0CyIYKUr2T06AG6D = true;
      int var6 = 1555497271;
      boolean var5 = true;
      AutoTrapModule var4 = this;
      var4.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var6);
      MioType0042 var10000 = this.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI;
      boolean var7 = false;
      Boolean var10001 = var7;
      int var10 = 984079846;
      Boolean var9 = var10001;
      MioType0042 var8 = var10000;
      var8.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var9, var10);
   }

   @Override
   public String getInfo() {
      if (this.m$$xEMKGcxZ3YcdQuf7DsiqkLkT1J1NyHBFFb6mab3GfFys4cYzpdevyWMnRmdjrklBdKhiuijcLOJ7D8dYAVcjNQlZGIt3K6BVh) {
         return recoveredText$15();
      } else if (this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D != null) {
         int var3 = 1650259585;
         PlayerEntity var2 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
         MioType0667 var1 = MioClient.m$$1vXOB7U1XUJyItMYrFeUseQ2EuWtqWdySegbAkf3DYPVLNWyMsAOABMWQUZD98PcqzIzvAjmFGnTd8B0dAJ3zDTbKInaRMcSj;
         return var1.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var2, var3);
      } else {
         return null;
      }
   }

   @Override
   public List m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba() {
      if (this.m$$xEMKGcxZ3YcdQuf7DsiqkLkT1J1NyHBFFb6mab3GfFys4cYzpdevyWMnRmdjrklBdKhiuijcLOJ7D8dYAVcjNQlZGIt3K6BVh) {
         int var5 = 2069128834;
         MioType0437 var4 = this.m$$YjTJasGsjwsiddb1ppnyrQY7a7H5numnVrwzAGzkrYRhiHceTzhvUDeJFXv7d6Rx6H6trlaQEzbzKn0CcPBBJp3stDPp9oRwP;
         return var4.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var5);
      }

      AutoTrapModule var6 = this;
      this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D = var6.m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr();
      if (this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D == null) {
         return Collections.emptyList();
      }

      PlayerEntity var8 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
      AutoTrapModule var7 = this;
      Vec3d var1 = var7.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var8);

      List var2;
      try {
         ArrayList var10001 = new ArrayList();
         Vec3d var9 = var1;
         BlockPos var10002 = BlockPos.ofFloored((Position)var9);
         byte var13 = 0;
         BlockPos var12 = var10002;
         ArrayList var11 = var10001;
         AutoTrapModule var10 = this;
         var2 = var10.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var12, var13);
      } catch (Throwable var22) {
         return Collections.emptyList();
      }

      Predicate<BlockPos> lambdaLocal15 = this::m$$kAQQ2cdj1ufA4OuMQRnJ0PYHc6QGIV5fotvB7vQQclRf1sk9iDGt1ZMZY719GCVrNzaHwo9QumxMPDjJhHjnuSq2yauNHrArx;
      List var14 = var2;
      var14.removeIf(lambdaLocal15);
      List var16 = var2;
      Stream var10000 = var16.stream();
      Predicate<BlockPos> lambdaLocal18 = this::m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E;
      Stream var17 = var10000;
      Stream var19 = var17.filter(lambdaLocal18);
      Optional var23 = var19.findFirst();
      Consumer<BlockPos> lambdaLocal21 = var1x -> {
         BlockPos var3 = var1x;
         List var2x = var2;
         var2x.remove(var3);
         BlockPos var5x = var1x;
         List var4x = var2;
         var4x.addFirst(var5x);
      };
      Optional var20 = var23;
      var20.ifPresent(lambdaLocal21);
      return var2;
   }

   @Override
   protected void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(List var1) {
      int var5 = -1555323580;
      if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var5)
         && this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D != null) {
         PlayerEntity var6 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
         float var2 = ((Entity)var6).getYaw();
         PlayerEntity var7 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
         if (((LivingEntity)var7).isGliding()) {
            PlayerEntity var8 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
            double var10002 = ((Entity)var8).getX()
               - this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D.lastX;
            PlayerEntity var9 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
            double var10003 = ((Entity)var9).getY()
               - this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D.lastY;
            PlayerEntity var10 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
            Vec3d var11 = new Vec3d(
               var10002,
               var10003,
               ((Entity)var10).getZ() - this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D.lastZ
            );
            Vec3d var3 = var11.normalize();
            PlayerEntity var12 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
            Vec3d var10000 = ((Entity)var12).getEntityPos();
            long var13 = 4620693217682128896L;
            double var16 = 8.0;
            Vec3d var15 = var3;
            Vec3d var19 = var15.multiply(var16);
            Vec3d var18 = var10000;
            Vec3d var4 = var18.add(var19);
            ToDoubleFunction<BlockPos> lambdaLocal20 = var1x -> {
               Vec3d var3x = var4;
               BlockPos var2x = var1x;
               return ((Vec3i)var2x).getSquaredDistance((Position)var3x);
            };
            Comparator var22 = Comparator.comparingDouble(lambdaLocal20);
            List var21 = var1;
            var21.sort(var22);
         } else {
            ToDoubleFunction<BlockPos> lambdaLocal23 = var1x -> {
               BlockPos var2x = var1x;
               Vec3d var10001 = var2x.toCenterPos();
               int var4x = 628622988;
               Vec3d var3x = var10001;
               float var6x = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var3x, var4x)[0];
               float var5x = var2;
               return MathHelper.angleBetween(var5x, var6x);
            };
            Comparator var25 = Comparator.comparingDouble(lambdaLocal23);
            List var24 = var1;
            var24.sort(var25);
         }
      } else {
         ToIntFunction<BlockPos> lambdaLocal26 = var0 -> {
            BlockPos var1x = var0;
            return -((Vec3i)var1x).getY();
         };
         Comparator var28 = Comparator.comparingInt(lambdaLocal26);
         List var27 = var1;
         var27.sort(var28);
         MioType0042 var29 = this.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq;
         Boolean var30 = (Boolean)var29.getValue();
         if (var30) {
            ToDoubleFunction<BlockPos> lambdaLocal31 = var0 -> {
               ClientPlayerEntity var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var10000x = ((Entity)var1x).getEntityPos();
               BlockPos var2x = var0;
               Vec3d var4x = var2x.toCenterPos();
               Vec3d var3x = var10000x;
               return -var3x.distanceTo(var4x);
            };
            Comparator var33 = Comparator.comparingDouble(lambdaLocal31);
            List var32 = var1;
            var32.sort(var33);
         }
      }
   }

   @Override
   protected MioType1253.MioType1254 m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN() {
      MioType0042 var1 = this.m$$NzoGU4W80T1OafGGIt74uuJf34xRXaUd1Z0X05EnzgbvD9KfJi74ddVFLYBzBYxypIROOoziRUsqATcl7IzQIB4BFdgGSgxrL;
      Boolean var2 = (Boolean)var1.getValue();
      if (!var2 && !this.m$$xEMKGcxZ3YcdQuf7DsiqkLkT1J1NyHBFFb6mab3GfFys4cYzpdevyWMnRmdjrklBdKhiuijcLOJ7D8dYAVcjNQlZGIt3K6BVh) {
         return super.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN();
      }

      boolean var4 = false;
      Item var3 = Items.OBSIDIAN;
      return MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var4);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      int var3 = -1703016622;
      MioType0437 var2 = this.m$$YjTJasGsjwsiddb1ppnyrQY7a7H5numnVrwzAGzkrYRhiHceTzhvUDeJFXv7d6Rx6H6trlaQEzbzKn0CcPBBJp3stDPp9oRwP;
      this.m$$xEMKGcxZ3YcdQuf7DsiqkLkT1J1NyHBFFb6mab3GfFys4cYzpdevyWMnRmdjrklBdKhiuijcLOJ7D8dYAVcjNQlZGIt3K6BVh = var2.m$$3pxW0o0o7ShhwClxtIRqiDEWI8aGWbwswJBw2J21ItuvLiRN7bz25ue42TqpFZc0vDWypZDOz2EMgX5X7bqr301xnZh2DGpf2(
         var3
      );
      this.m$$7BvAt6OZVvzR9sRHduzGT51QIEXeLRsYrvWbaDlSC7jjdTXl9FxndRiatSSkcybKNM8NMpceyZpVG4mz9Ieecf6jwp7JmhQgg = false;
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1602 var1) {
      MioType0042 var2 = this.m$$W2kFjCdcD1gkgLWpusYa88Hn49NmzEK2oETjcMogphlIH0iIuNs99ag2qLH9QfOFWvWzclPIRCKPKrSbtKRd2xt2aQXQ7h5mL;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3 && !this.m$$7BvAt6OZVvzR9sRHduzGT51QIEXeLRsYrvWbaDlSC7jjdTXl9FxndRiatSSkcybKNM8NMpceyZpVG4mz9Ieecf6jwp7JmhQgg) {
         AutoTrapModule var4 = this;
         var4.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5();
         int var6 = 1528285394;
         AutoTrapModule var5 = this;
         this.m$$7BvAt6OZVvzR9sRHduzGT51QIEXeLRsYrvWbaDlSC7jjdTXl9FxndRiatSSkcybKNM8NMpceyZpVG4mz9Ieecf6jwp7JmhQgg = var5.m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(
            var6
         );
      }
   }

   @Override
   protected void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(List var1) {
      List var2 = var1;
      if (var2.isEmpty()) {
         int var4 = 1947471180;
         AutoTrapModule var3 = this;
         if (var3.m$$iWiLVfSMAQR8e1amHufgQlDjujUb5luDsluekc3a9wcBGYn5GVPCghYDP9fekiozyx0BqBiwvgtjKPuxPH66n97vqEBeF5Cnj(var4)) {
            AutoTrapModule var5 = this;
            var5.disable();
         }
      }

      super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1);
   }

   private List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(List var1, BlockPos var2, int var3) {
      ArrayList var4 = new ArrayList();
      BlockPos var11 = var2;
      int var12 = ((Vec3i)var11).hashCode();
      Integer var14 = var12;
      List var13 = var1;
      var13.add(var14);
      PlayerEntity var15 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
      float var19 = ((Entity)var15).getHeight();
      int var18 = var3;
      BlockPos var17 = var2;
      AutoTrapModule var16 = this;
      List var20 = var16.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17, var18, var19);
      Iterator var5 = var20.iterator();

      while (true) {
         Iterator var21 = var5;
         if (!var21.hasNext()) {
            AutoTrapModule var64 = this;
            if (!var64.m$$fPo6SKP3FkILJ0ZlBBmTEXAoPRrspcc8CE2GI8kFErPGV9VvyBbX3HAV6REcTBTLJdcnV1RbDJKpYejCtkhzY4BJMzdiEVmhU()) {
               MioType0042 var65 = this.m$$0sEKUsPYEGTHMI3RRg7gDHx92C6Bts5zYaslDqdKCv4Bts12LBDCnGLZP2pB75JBxUFG75laVYm8ZDhEMRVRNEchHSwYGKB8V;
               Boolean var66 = (Boolean)var65.getValue();
               if (!var66) {
                  PlayerEntity var67 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
                  float var75 = ((Entity)var67).getHeight();
                  int var68 = 1065353216;
                  if (var75 > 1.0F) {
                     Predicate<BlockPos> lambdaLocal70 = var1x -> {
                        BlockPos var2x = var1x;
                        double var10000x = ((Vec3i)var2x).getY();
                        PlayerEntity var3x = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
                        return var10000x == ((Entity)var3x).getY();
                     };
                     ArrayList var69 = var4;
                     var69.removeIf(lambdaLocal70);
                  }
               }
            }

            BlockPos var72 = var2;
            ArrayList var71 = var4;
            var71.remove(var72);
            return var4;
         }

         Iterator var22 = var5;
         Vec3d var6 = (Vec3d)var22.next();
         int var10001 = (int)var6.x;
         int var10002 = (int)var6.y;
         int var26 = (int)var6.z;
         int var25 = var10002;
         int var24 = var10001;
         BlockPos var23 = var2;
         BlockPos var7 = var23.add(var24, var25, var26);
         BlockPos var27 = var7;
         boolean var8 = MioType1312.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var27);
         if (var8) {
            PlayerEntity var28 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
            Box var10000 = ((Entity)var28).getBoundingBox();
            Box var30 = new Box(var7);
            Box var29 = var10000;
            boolean var9 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29, var30);
            if (!var9 || var6.y != 0.0) {
               continue;
            }
         }

         int var34 = 1973226436;
         Vec3d var33 = var6;
         BlockPos var32 = var7;
         AutoTrapModule var31 = this;
         if (!var31.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var32, var33, var34)) {
            ClientWorld var74 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            Box var76 = new Box(var7);
            Predicate<PlayerEntity> lambdaLocal38 = var0 -> true;
            Box var37 = var76;
            Class<PlayerEntity> var36 = PlayerEntity.class;
            ClientWorld var35 = var74;
            List var39 = ((EntityView)var35).getEntitiesByClass(var36, var37, lambdaLocal38);
            if (!var39.isEmpty()) {
               BlockPos var40 = var7;
               int var41 = ((Vec3i)var40).hashCode();
               Integer var43 = var41;
               List var42 = var1;
               if (!var42.contains(var43) && var6.y == 0.0) {
                  int var47 = var3;
                  BlockPos var46 = var7;
                  List var45 = var1;
                  AutoTrapModule var44 = this;
                  List var49 = var44.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45, var46, var47);
                  ArrayList var48 = var4;
                  var48.addAll(var49);
                  continue;
               }
            }

            int var50 = -561111701;
            boolean var77 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var50);
            ArrayList var54 = var4;
            boolean var53 = var77;
            BlockPos var52 = var7;
            AutoTrapModule var51 = this;
            Direction var73 = var51.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var52, var53, var54);
            if (var73 == null) {
               MioType0042 var55 = this.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf;
               Boolean var56 = (Boolean)var55.getValue();
               if (!var56) {
                  ArrayList var59 = var4;
                  BlockPos var58 = var7;
                  AutoTrapModule var57 = this;
                  BlockPos var10 = var57.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var58, var59);
                  if (var10 != null) {
                     BlockPos var61 = var10;
                     ArrayList var60 = var4;
                     var60.add(var61);
                  }
               }
            }

            BlockPos var63 = var7;
            ArrayList var62 = var4;
            var62.add(var63);
         }
      }
   }

   private BlockPos m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, List var2) {
      Direction[] var3 = Direction.values();
      Stream var10000 = Arrays.stream(var3);
      Function<Direction, BlockPos> lambdaLocal6 = var1::offset;
      Stream var5 = var10000;
      var10000 = var5.map(lambdaLocal6);
      Function<BlockPos, Double> lambdaLocal7 = this::m$$p9GWRGChVaVpm5P6yRGtdlNKDcGtrJpifQ555svBWmWdYTSq8Mp9BqWhGQCZpy0fCBIoXgWD5yPDm3kjJ500p5IZDkwbRrCV2;
      Comparator var9 = Comparator.comparing(lambdaLocal7);
      Stream var8 = var10000;
      var10000 = var8.sorted(var9);
      Predicate<BlockPos> lambdaLocal11 = var2x -> {
         int var3x = -561111701;
         boolean var10002 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var3x);
         List var7x = var2;
         boolean var6x = var10002;
         BlockPos var5x = var2x;
         AutoTrapModule var4 = this;
         if (var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5x, var6x, var7x) != null) {
            MioType0042 var8x = this.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz;
            Boolean var9x = (Boolean)var8x.getValue();
            var10002 = var9x;
            int var13x = -1867568495;
            boolean var12x = var10002;
            boolean var11x = true;
            BlockPos var10x = var2x;
            if (MioType1431.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var10x, var11x, var12x, var13x)
               )
             {
               return true;
            }
         }

         return false;
      };
      Stream var10 = var10000;
      Stream var12 = var10.filter(lambdaLocal11);
      Optional var17 = var12.findFirst();
      Object var14 = null;
      Optional var13 = var17;
      return (BlockPos)var13.orElse(var14);
   }

   private double m$$p9GWRGChVaVpm5P6yRGtdlNKDcGtrJpifQ555svBWmWdYTSq8Mp9BqWhGQCZpy0fCBIoXgWD5yPDm3kjJ500p5IZDkwbRrCV2(BlockPos var1) {
      MioType0042 var2 = this.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10000 = ((Entity)var4).getEntityPos();
         BlockPos var5 = var1;
         Vec3d var7 = var5.toCenterPos();
         Vec3d var6 = var10000;
         return -var6.squaredDistanceTo(var7);
      } else {
         BlockPos var8 = var1;
         return ((Vec3i)var8).getY();
      }
   }

   protected boolean m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(BlockPos var1, int var2) {
      ClientWorld var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var7 = var6.getEntities();
      Iterator var3 = var7.iterator();

      while (true) {
         Iterator var8 = var3;
         if (!var8.hasNext()) {
            return false;
         }

         Iterator var9 = var3;
         Entity var4 = (Entity)var9.next();
         if (var4 instanceof MioContract0756 var5) {
            MioContract0756 var10 = var5;
            if (!var10.isMioAttacked()) {
               Entity var11 = var4;
               BlockPos var10000 = var11.getBlockPos();
               BlockPos var12 = var1;
               if (var10000.equals(var12.up())) {
                  return true;
               }
            }
         }
      }
   }

   protected boolean m$$kAQQ2cdj1ufA4OuMQRnJ0PYHc6QGIV5fotvB7vQQclRf1sk9iDGt1ZMZY719GCVrNzaHwo9QumxMPDjJhHjnuSq2yauNHrArx(BlockPos var1) {
      if (this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D == null) {
         return true;
      }

      boolean var2 = this instanceof SelfTrapModule;
      if (!var2) {
         int var5 = 131821331;
         BlockPos var4 = var1;
         AutoTrapModule var3 = this;
         if (var3.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(var4, var5)) {
            return true;
         }
      }

      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var6).getEyePos();
      BlockPos var7 = var1;
      Vec3d var9 = var7.toCenterPos();
      Vec3d var8 = var10000;
      double var21 = var8.distanceTo(var9);
      MioType0042 var10 = this.m$$12orZkvR7flsxlGaRpbcmYPMhcMuQKD41ANU69yxDAjAtlMRRUPUc6ZjzhS95ATcwgjOEROvEQRuDnJkLVISx4h6XP7rQqSmz;
      Float var11 = (Float)var10.getValue();
      if (var21 > var11.floatValue()) {
         return true;
      }

      MioType0042 var12 = this.m$$0sEKUsPYEGTHMI3RRg7gDHx92C6Bts5zYaslDqdKCv4Bts12LBDCnGLZP2pB75JBxUFG75laVYm8ZDhEMRVRNEchHSwYGKB8V;
      Boolean var13 = (Boolean)var12.getValue();
      if (!var13) {
         PlayerEntity var14 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
         float var22 = ((Entity)var14).getHeight();
         int var15 = 1065353216;
         if (var22 > 1.0F) {
            BlockPos var16 = var1;
            int var23 = ((Vec3i)var16).getY();
            PlayerEntity var17 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
            BlockPos var18 = ((Entity)var17).getBlockPos();
            if (var23 == ((Vec3i)var18).getY()) {
               BlockPos var19 = var1;
               BlockPos var20 = var19.up();
               if (MioType1312.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var20)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private Direction m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var1, boolean var2, List var3
   ) {
      Direction[] var4 = Direction.values();
      int var5 = var4.length;
      int var6 = 0;

      Direction var7;
      while (true) {
         if (var6 >= var5) {
            return null;
         }

         label33: {
            var7 = var4[var6];
            Direction var10 = var7;
            BlockPos var9 = var1;
            BlockPos var8 = var9.offset(var10);
            BlockPos var11 = var8;
            if (!MioType1312.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var11)) {
               BlockPos var13 = var8;
               List var12 = var3;
               if (!var12.contains(var13)) {
                  break label33;
               }
            }

            if (!var2) {
               break;
            }

            BlockPos var14 = var8;
            List var10000 = MioType1431.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var14);
            Direction var15 = var7;
            Direction var17 = var15.getOpposite();
            List var16 = var10000;
            if (var16.contains(var17)) {
               break;
            }
         }

         var6++;
      }

      return var7;
   }

   protected List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, int var2, float var3) {
      ArrayList var4 = new ArrayList();
      BlockPos var8 = var1;
      Vec3d var10 = Vec3d.of((Vec3i)var8);
      ArrayList var9 = var4;
      var9.add(var10);
      AutoTrapModule var11 = this;
      if (var11.m$$fPo6SKP3FkILJ0ZlBBmTEXAoPRrspcc8CE2GI8kFErPGV9VvyBbX3HAV6REcTBTLJdcnV1RbDJKpYejCtkhzY4BJMzdiEVmhU()) {
         float var10004 = var2 + var3;
         int var12 = 1065353216;
         Vec3d var14 = new Vec3d(0.0, var10004 + 1.0F, 0.0);
         ArrayList var13 = var4;
         var13.add(var14);
         float var17 = var3;
         int var16 = var2;
         AutoTrapModule var15 = this;
         List var18 = var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17);
         Iterator var5 = var18.iterator();
         Iterator var19 = var5;
         if (var19.hasNext()) {
            Iterator var20 = var5;
            Vec3d var6 = (Vec3d)var20.next();
            MioType0042 var21 = this.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf;
            Boolean var22 = (Boolean)var21.getValue();
            if (!var22) {
               Vec3d var23 = var6;
               BlockPos var10000 = BlockPos.ofFloored((Position)var23);
               BlockPos var25 = var1;
               BlockPos var24 = var10000;
               BlockPos var7 = var24.add((Vec3i)var25);
               BlockPos var26 = var7;
               if (!MioType1312.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var26)) {
                  int var27 = -561111701;
                  boolean var10001 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var27);
                  MioType0042 var28 = this.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq;
                  Boolean var29 = (Boolean)var28.getValue();
                  boolean var32 = var29;
                  boolean var31 = var10001;
                  BlockPos var30 = var7;
                  if (MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var30, var31, var32)
                     == null) {
                     Vec3d var33 = var6;
                     if (var33.getY() > var2) {
                        long var34 = -4616189618054758400L;
                        Vec3d var37 = new Vec3d(-1.0, var2 + 1, 0.0);
                        ArrayList var36 = var4;
                        var36.add(var37);
                     } else {
                        long var38 = -4616189618054758400L;
                        Vec3d var41 = new Vec3d(-1.0, var2, 0.0);
                        ArrayList var40 = var4;
                        var40.add(var41);
                     }
                  }
               }
            }
         }
      } else {
         MioType0042 var42 = this.m$$dHANn6DnYekKNyDIwiMEGaNVFYuvalSdMcgg7izNdEYAqSMf7zXB8ZzEOlJ4GG61sUDWgL5PYabtALp1kFGpuUQ2Q7Vra6ejT;
         Boolean var43 = (Boolean)var42.getValue();
         if (var43) {
            float var71 = var2 + var3;
            int var44 = 1065353216;
            Vec3d var46 = new Vec3d(0.0, var71 + 1.0F, 0.0);
            ArrayList var45 = var4;
            var45.add(var46);
         }
      }

      float var49 = var3;
      int var48 = var2;
      AutoTrapModule var47 = this;
      List var50 = var47.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var48, var49);
      Iterator var69 = var50.iterator();

      while (true) {
         Iterator var51 = var69;
         if (!var51.hasNext()) {
            AutoTrapModule var61 = this;
            if (var61.m$$nHItgD2AHABbywbibGQEzx05mgwF3c0iYwNH8Fgt13Gko6rDjlFacUiAX5UF5dDukcOOVxW6ig9mcb6PunuBNetyAHtUwTmWO()) {
               Vec3d var63 = new Vec3d(0.0, var2 - 1, 0.0);
               ArrayList var62 = var4;
               var62.add(var63);
            }

            MioType0042 var64 = this.m$$bCMp8D1av1KiUBEyWV3oJl4F1kYaJZBbZZaYVFCmYL7GVkX8GumKRoGW2P99ZzyKi1fyUxXQGz1zIqIEzZeb57V7YJA9hFWuT;
            Boolean var65 = (Boolean)var64.getValue();
            if (var65) {
               float var72 = var2 + var3;
               int var66 = 1073741824;
               Vec3d var68 = new Vec3d(0.0, var72 + 2.0F, 0.0);
               ArrayList var67 = var4;
               var67.add(var68);
            }

            return var4;
         }

         Iterator var52 = var69;
         Vec3d var70 = (Vec3d)var52.next();
         Vec3d var53 = var70;
         if (!(var53.getY() > var3)) {
            MioType0042 var54 = this.m$$FThO7JxofFo49MoQjXxkx6hv9p8HajKN04dcRdPtf31DF4pLg9vMSusYFQO7pcbFVS6z3tIJxDwQTMIxb1N70iauh0MNaLHIh;
            Boolean var55 = (Boolean)var54.getValue();
            if (!var55) {
               Vec3d var56 = var70;
               if (var56.getY() > var2) {
                  continue;
               }
            }

            AutoTrapModule var57 = this;
            if (!var57.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq()) {
               Vec3d var58 = var70;
               if (var58.getY() == var2) {
                  continue;
               }
            }

            Vec3d var60 = var70;
            ArrayList var59 = var4;
            var59.add(var60);
         }
      }
   }

   protected List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(int var1, float var2) {
      Vec3d[] var10000 = new Vec3d[9];
      float var10006 = var1 + var2;
      int var3 = 1065353216;
      var10000[0] = new Vec3d(0.0, var10006 + 1.0F, 0.0);
      long var4 = 4607182418800017408L;
      var10000[1] = new Vec3d(1.0, var1, 0.0);
      double var21 = var1;
      long var6 = 4607182418800017408L;
      var10000[2] = new Vec3d(0.0, var21, 1.0);
      double var22 = var1;
      long var8 = -4616189618054758400L;
      var10000[3] = new Vec3d(0.0, var22, -1.0);
      long var10 = -4616189618054758400L;
      var10000[4] = new Vec3d(-1.0, var1, 0.0);
      long var12 = 4607182418800017408L;
      var10000[5] = new Vec3d(1.0, var1 + 1, 0.0);
      double var23 = var1 + 1;
      long var14 = 4607182418800017408L;
      var10000[6] = new Vec3d(0.0, var23, 1.0);
      double var24 = var1 + 1;
      long var16 = -4616189618054758400L;
      var10000[7] = new Vec3d(0.0, var24, -1.0);
      long var18 = -4616189618054758400L;
      var10000[8] = new Vec3d(-1.0, var1 + 1, 0.0);
      Vec3d[] var20 = var10000;
      return Arrays.asList(var20);
   }

   protected boolean m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq() {
      return true;
   }

   protected boolean m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(PlayerEntity var1) {
      PlayerEntity var3 = var1;
      if (!((LivingEntity)var3).isDead()) {
         PlayerEntity var4 = var1;
         if (((LivingEntity)var4).isAlive()
            && var1 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            PlayerEntity var6 = var1;
            MioType0973 var5 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (var5.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var6)) {
               return false;
            }

            MioType0042 var7 = this.m$$FyzWg88cwPC9iAmArrOLIPhJl9Dq8hq6ggE3cDok6gT2pZP7Cxs7AC7Qy7KRm5Q0xMpwvNh0nmvnkO2XdnV99RTIZbk0VmCVb;
            Boolean var8 = (Boolean)var7.getValue();
            if (var8) {
               int var10 = 369094740;
               PlayerEntity var9 = var1;
               if (!MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn((LivingEntity)var9, var10)
                  )
                {
                  return false;
               }
            }

            MioType0042 var11 = this.m$$Xk9HW4bC74YcoXwg5tA7ZqV2Lz46jEg3R1LigFmRveWgpdyEz8G6kYkCsbf75nWHeFzpiGqoqFjrjv4NCvIEadCJZ2RxhoUOc;
            Boolean var12 = (Boolean)var11.getValue();
            if (var12) {
               int var15 = 866646788;
               PlayerEntity var14 = var1;
               AutoTrapModule var13 = this;
               if (!var13.m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(var14, var15)) {
                  return false;
               }
            }

            MioType0042 var16 = this.m$$sZZB3YQsUre35VOoRrkLsodB5Fnmw2ZbT9ZKhp8hT17gcqfmfOAIKFePRjGC8N26HxJJCCzR8BZZCjpUhJvgXh2W71Anfw2hi;
            Boolean var17 = (Boolean)var16.getValue();
            if (var17) {
               PlayerEntity var18 = var1;
               if (MioType0342.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var18)) {
                  PlayerEntity var19 = var1;
                  if (!((LivingEntity)var19).isGliding()) {
                     return false;
                  }
               }
            }

            int var20 = -1555323580;
            if (!MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var20)
               && !(var1 instanceof MioType1699)) {
               int var22 = -557339962;
               PlayerEntity var21 = var1;
               double var10000 = MioType0993.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(
                  (Entity)var21, var22
               );
               long var23 = 4626322717216342016L;
               if (var10000 > 20.0) {
                  return false;
               }

               PlayerEntity var25 = var1;
               if (!MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var25)) {
                  return false;
               }

               PlayerEntity var26 = var1;
               double var27 = var1.lastY - ((Entity)var26).getY();
               var10000 = Math.abs(var27);
               long var29 = 4603579539098121011L;
               if (var10000 > 0.6) {
                  return false;
               }
            }

            MioType0042 var31 = this.m$$12orZkvR7flsxlGaRpbcmYPMhcMuQKD41ANU69yxDAjAtlMRRUPUc6ZjzhS95ATcwgjOEROvEQRuDnJkLVISx4h6XP7rQqSmz;
            Float var32 = (Float)var31.getValue();
            float var42 = var32;
            int var33 = 1073741824;
            float var2 = var42 + 2.0F;
            PlayerEntity var34 = var1;
            if (((LivingEntity)var34).isGliding()) {
               int var35 = 1096810496;
               var2 = 14.0F;
            }

            PlayerEntity var37 = var1;
            AutoTrapModule var36 = this;
            Vec3d var43 = var36.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var37);
            ClientPlayerEntity var38 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var40 = ((Entity)var38).getEyePos();
            Vec3d var39 = var43;
            return var39.distanceTo(var40) <= var2;
         }
      }

      return false;
   }

   private boolean m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(PlayerEntity var1, int var2) {
      PlayerEntity var3 = var1;
      if (((LivingEntity)var3).isGliding()) {
         return false;
      }

      PlayerEntity var4 = var1;
      double var10001 = ((Entity)var4).getY();
      long var5 = 4591870180066957722L;
      double var8 = var10001 + 0.1;
      PlayerEntity var7 = var1;
      return MioType0340.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7, var8);
   }

   protected Vec3d m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(PlayerEntity var1) {
      PlayerEntity var4 = var1;
      Vec3d var2 = ((Entity)var4).getEntityPos();
      if (!(var1 instanceof FakeplayerComponent.MioType0483)
         && !(var1 instanceof MioType1699)
         && var1 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
         int var5 = -1555323580;
         if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var5)) {
            int var7 = 1787629374;
            MioType0431 var6 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
            int var10000 = var6.m$$RjrHDl78FdajmkIWPXzrevkcJc586eyhPZv9CTXoia07i94hDMoOh6sMRgEbgulydBTEPGOS07ahuoKwVARkjKBVWOt9MqtOl(var7);
            byte var10 = 5;
            byte var9 = 0;
            int var8 = var10000;
            int var3 = MathHelper.clamp(var8, var9, var10);
            int var13 = var3;
            PlayerEntity var12 = var1;
            MioType0332 var11 = MioClient.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR;
            Box var14 = var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13);
            return MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14);
         } else {
            return var2;
         }
      } else {
         return var2;
      }
   }

   protected PlayerEntity m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr() {
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ObjectArrayList var1 = new ObjectArrayList(var2.getPlayers());
      LogoutSpotsModule var3 = (LogoutSpotsModule)NativeBridge.module(LogoutSpotsModule.class);
      if (var3.isToggled()) {
         MioType0042 var4 = this.m$$RF6Ny3A5bs6bvE4m6wS1BbFT5vP1Xu5nYX8lCSFgWIdbhuPGmkQqkOlf0n25JLWwkjOeseRP9GclDP2VUs9n3Xagx4ZE2tDeG;
         Boolean var5 = (Boolean)var4.getValue();
         if (var5) {
            LogoutSpotsModule var10001 = (LogoutSpotsModule)NativeBridge.module(LogoutSpotsModule.class);
            int var7 = 289203620;
            LogoutSpotsModule var6 = var10001;
            List var9 = var6.m$$qesKWJfY9XMMfIRlA5VVE3sUwOmmeX7SO5mas0gBNNwuvTSIPQdah1jLgQ4Ol3GbkwhcdpwxMzvzQ3kPTy6tGUT06LfzKPPo5(var7);
            ObjectArrayList var8 = var1;
            var8.addAll(var9);
         }
      }

      ObjectArrayList var10 = var1;
      Stream var10000 = var10.stream();
      Predicate<PlayerEntity> lambdaLocal12 = this::m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5;
      Stream var11 = var10000;
      var10000 = var11.filter(lambdaLocal12);
      Function<PlayerEntity, Float> lambdaLocal13 = var0 -> {
         ClientPlayerEntity var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var10000x = ((Entity)var1x).getYaw();
         int var3x = -1836670382;
         PlayerEntity var2x = var0;
         float var5x = MioType0626.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o((Entity)var2x, var3x)[0];
         float var4x = var10000x;
         float var6x = MathHelper.angleBetween(var4x, var5x);
         return var6x;
      };
      Comparator var15 = Comparator.comparing(lambdaLocal13);
      Stream var14 = var10000;
      Optional var19 = var14.min(var15);
      Object var17 = null;
      Optional var16 = var19;
      return (PlayerEntity)var16.orElse(var17);
   }

   protected boolean m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(BlockPos var1) {
      if (this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D == null) {
         return false;
      }

      int var4 = -922129813;
      PlayerEntity var3 = this.m$$7QV5tvFYHBsVsXh8218ZcToOuPWW94mYO0EEbuF3ghTEZZcwjIrzRvOfJDDyyposFvYo3YiQircnYcoVcDGQ1VsYi4hjOxd7D;
      AutoTrapModule var2 = this;
      Box var10000 = var2.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI((Entity)var3, var4);
      BlockPos var5 = var1;
      Vec3d var7 = var5.toCenterPos();
      Box var6 = var10000;
      return var6.contains(var7);
   }

   private Box m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(Entity var1, int var2) {
      Entity var5 = var1;
      double var10000 = var5.getY();
      Entity var6 = var1;
      double var7 = var10000 + var6.getHeight();
      var10000 = Math.ceil(var7);
      long var9 = 4607182418800017408L;
      double var3 = var10000 + 1.0;
      Entity var11 = var1;
      Box var21 = var11.getBoundingBox();
      double var13 = var3;
      Box var12 = var21;
      Box var22 = var12.withMinY(var13);
      long var15 = 4607182418800017408L;
      double var18 = var3 + 1.0;
      Box var17 = var22;
      return var17.withMaxY(var18);
   }

   protected boolean m$$nHItgD2AHABbywbibGQEzx05mgwF3c0iYwNH8Fgt13Gko6rDjlFacUiAX5UF5dDukcOOVxW6ig9mcb6PunuBNetyAHtUwTmWO() {
      MioType0042 var1 = this.m$$O2lZ1NM5YiI3axwW0kzyQ0m8IYiWvKgDcWbKesyDczkcQHkRWpfByAUrYKWEKJJWzGQhWVExGoY8iw00Z0z4ulqipG4uLFODk;
      Boolean var2 = (Boolean)var1.getValue();
      return var2;
   }

   protected boolean m$$fPo6SKP3FkILJ0ZlBBmTEXAoPRrspcc8CE2GI8kFErPGV9VvyBbX3HAV6REcTBTLJdcnV1RbDJKpYejCtkhzY4BJMzdiEVmhU() {
      MioType0042 var1 = this.m$$dHANn6DnYekKNyDIwiMEGaNVFYuvalSdMcgg7izNdEYAqSMf7zXB8ZzEOlJ4GG61sUDWgL5PYabtALp1kFGpuUQ2Q7Vra6ejT;
      Boolean var2 = (Boolean)var1.getValue();
      if (var2) {
         MioType0042 var3 = this.m$$FThO7JxofFo49MoQjXxkx6hv9p8HajKN04dcRdPtf31DF4pLg9vMSusYFQO7pcbFVS6z3tIJxDwQTMIxb1N70iauh0MNaLHIh;
         Boolean var4 = (Boolean)var3.getValue();
         if (!var4) {
            return true;
         }
      }

      return false;
   }

   protected boolean m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(BlockPos var1, Vec3d var2, int var3) {
      MioType0042 var4 = this.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         int var8 = (2058369690 - (protectionSeed & ~var3) ^ ~var3) - (protectionSeed & var3);
         BlockPos var7 = var1;
         MioType0406 var6 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
         if (var6.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var7, var8)) {
            Vec3d var9 = var2;
            if (var9.getY() > 0.0) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   protected int m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR() {
      return 150;
   }

   private Object m$$lPodpRjVe5fGo7LJ8Z4sYcKvdzhSwupYoF9mx2TE7i0yuappGXoH52rmDwooTecxCw26fuVp46x6sfJIc243qsjztCPedynDV(int var1) {
      String var10003 = recoveredText$16();
      boolean var2 = false;
      MioType1316 var10001 = new MioType1316(var10003, var2);
      MioType0042[] var4 = new MioType0042[]{this.m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg};
      MioType1316 var3 = var10001;
      MioType0042 recoveredSettingResult$0 = var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
      MioType0042 var7 = this.m$$yx5gbWwuo07MenGjvRbVFVeyyJWSFj2AfIJHZbr6MJMwECx5ptttnwDfzsiRb8rqlhBdVpri2PcHIIJQrbexxt7GCjOTmf8UP;
      MioType0042 var6 = recoveredSettingResult$0;
      AutoTrapModule var5 = this;
      return var5.add(var6, var7);
   }

   protected boolean m$$iWiLVfSMAQR8e1amHufgQlDjujUb5luDsluekc3a9wcBGYn5GVPCghYDP9fekiozyx0BqBiwvgtjKPuxPH66n97vqEBeF5Cnj(int var1) {
      MioType0042 var2 = (MioType0042)this.m$$ZnrC2wBSDHPoWX48nR7hhpefYSchXghrvGBOLqJmSQflRjRETKYOcJjQXOZXOyPbMv87YGqcILiomkaO2Hs1gWOWLmGMOf7iY;
      Boolean var3 = (Boolean)var2.getValue();
      return var3;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "R\u008a\u0002\u00edz\b\u00f2\u00cb\u00c5Q",
         "\u008e\rsL\u0090\u007f\u00ba",
         "y1\u0083\f)~\u009f",
         "\u00c5\u00fb\u001a\u00c5",
         "\u0013\u00aa\u0004\u00f3\u0016",
         "\u00d34gLE\u00b9\u00f4\u00bd",
         "5A\u00e0\u00da\u00b0@\u0083\u00a4",
         ":v\u0010\u00ed\u00cdS",
         "\u00f70\u00f0\u00e2\u00cf\u00bb\u0086\u00cc\u009a\u00d2r",
         "P\u00ed*\u0010",
         "^4\u00c5bi\u00ab_\u00dd\u0007\u0093\u0082\u00c8",
         "Z\u00b0\u0081\u00cc\u009e\u00ad\u0017\u00e2",
         "B\u00cd\u0082c\u00e1R\u0007\\\u00c8\u00f2",
         "\u00de\u009f6\u00db",
         "\u00e5i\u0003a^r\u00af\u0005\u00d6P!Sn\u00c6\u0003x\u00c58Qmg@\u00c0\u00d2\u0012\u001c\u00a2\u00d4T",
         "\u00bf\u00c2\u0081r\u00f6",
         "\u00c9K$\u00dd*K\u00fa%"
      };
      g = var0;
      String[] var1 = new String[17];
      h = var1;
      long[] var2 = new long[]{
         8220374152985122781L,
         -7103778480873938353L,
         -7838606537885411628L,
         1066059341975117265L,
         6897747558702144938L,
         1878516392953195752L,
         3641845093493201405L,
         -4920230357524592436L,
         2735352829821938995L,
         3074545196174281070L,
         4626575750274618264L,
         2406955217451202906L,
         -2829136708575448464L,
         1173751430492030213L,
         4926577574869562043L,
         -2041487610365224448L,
         -2922259081758123755L,
         4477238021703501535L,
         2102039767170544947L,
         1617042249236193089L,
         -2558459313530002014L,
         1534357760191950780L,
         1816210242485795402L,
         -674706888995481219L,
         -8505830490372891346L,
         9215285577736142701L,
         7175068359816259170L,
         4592440696251580109L,
         -3757428135288679627L,
         -5213225429849639650L,
         -6837553032040645719L,
         3881769226743418763L,
         -222960227671632091L,
         6301867465113436623L,
         7536091751017936183L,
         1269785447682138713L,
         6624534569056850799L,
         969611602976904094L,
         3496292277347430464L,
         -3027865972520001122L,
         -759486495464201418L,
         4548744093720482914L,
         7765559775354889737L,
         -154107834681572371L,
         5655124331126549669L,
         -1021701142310706906L,
         -4055151854280940997L,
         7403297897688050724L,
         -76522817939747347L,
         -7379491373363482849L,
         3558947242803990785L,
         -7036710648015979008L,
         -5431743287602825897L,
         -2761707142759818921L,
         8864701366643361407L,
         275429251893233105L,
         1286061830023129134L,
         8648313352548309565L,
         109905758047670863L,
         -6905820890120779221L,
         2217105980278755664L,
         8627753020165890625L,
         -9153209529018472920L,
         -5173905125745836782L,
         1110446116332529381L,
         1485974206504918680L,
         3906994939857266022L,
         2025573466973598131L,
         4395251022668930520L,
         -5489722618034475046L,
         -3165892019625619487L,
         -6617364339045532998L,
         -1574161705577475617L,
         -7283607243947993699L,
         -4671593494389714370L,
         2587915266016375599L,
         -5677596433604161256L,
         2414177276334334732L,
         -4972475936050805076L,
         7153225867877722621L,
         4883572222729379333L
      };
      o = var2;
      Integer[] var3 = new Integer[81];
      p = var3;
      long[] var4 = new long[]{
         -864374314192186672L,
         4774905186994494159L,
         682282352948914858L,
         276362744473263091L,
         7978830189990358791L,
         8066502287956778960L,
         7463390421284548389L,
         7350010573886796601L,
         1842468223043138792L,
         2284443391386258550L,
         2653709740043007845L,
         -5682611033079898473L,
         -2307990226104686401L,
         8645134443352971268L,
         2290118772119925723L,
         16992030007829689L,
         2253208021352787905L,
         4599319615093425189L,
         6709741555841755421L,
         725034353424920859L,
         4566479546225618018L,
         6080855432623480945L,
         5047610066730107829L,
         330575419649136234L,
         -4801634859119416146L,
         7521332265910611241L,
         1842959823816791780L,
         -117058885358108862L,
         2013781281699532138L,
         6820966162926685351L,
         8306186108617150382L
      };
      w = var4;
      Long[] var5 = new Long[31];
      x = var5;
      Object[] var6 = new Object[]{
         "\u001dh+vD.\u0013al~C5^`!?\u0015'6kO+x\u000e\u0014x7-A/\u0016ZgNw\u001b%EuJ~#Gnlh\u001aq>=uUH\u0003>T\u007f+ov5C6+\u001f2 IpB`vFKSHK\u000b\u00019kM\u001c0\u0018Wd#\u001cp\">]cUw!{Dxt\u0014ANkS[(CJS)F",
         int.class,
         "B.;\u0012B4I!*]#:B*.\u0007",
         "p4prVs{;a=:pu9cr\u0016",
         boolean.class,
         "v9LVEYx0\u000b^BB51F\u001f\u0014[H+'Xvri1Z\bHU},\u0015rgc\\\u001a\u0014X\u007faa\u000b0HIew$\u0007VX}#;\u0014vtPi;[LfYk&R\u000b\u0019d(e\u0007]fTj:\u0018q\u007fovm\fc{\\R;,ryXQ\r.ogFV/Rjhlh$'\n\u0018",
         void.class,
         "5YQF\u0004\u000f;P\u0016N\u0003\u0014vQ[\u000f]7\u0016f\u000bq^\u0001\u001dVF\\^Yj\u000e\u0017@!\u001a2L+e;\u000fky7l%\u0010*[\fe\u001e\t!q3H\u0004-\u0002L\u0014^7\u000e`TOXY\b\u001cPMz\f5,h9\u001f,\u000b\u0017_\u001b[+R\u0002o'n50\u0011dFm$+\u0017\u0004IL\u001c\u00185S\u0018b\t",
         "\u0014aql\u0006\u001e\u001ah6d\u0001\u0005Wi{%*2\u000eA:m$G6i\u001a2\u00036\u0016`\u000eg!IOC;j\u0016 \u000b3(uZ\u001f\u001bw7W&47b9F->;3*k->!@8k\u000e\"\ne\u000bF.&<s69\"8(f4@%FKc7WY(\rT\u0015m\b\u0017MQhL#\u0014-=\u001aL.",
         "!'}%#j?/gjAv82",
         "\u0017[]]63\u0019R\u001aU1(TSW\u0014\u001e\fI\u000f1v7>(\u0006=uo?\u0014i\nX1o\u000f\u0007\u0007|\b?6R\u0011b;0OV8\u0006%\u0012\u0014R\u0017Hk\b9Q\u0011Bjj1Q\u000bT172s=b1)B\u000b\u0002W\u0015i\u0019uD`jl\u000bmDz\u001c,B\u007f\u001cq\r/\"J\u001es:hMRKf\u0007",
         "y4;\u000es\u000bw=|\u0006t\u0010:<1Gs.':p*P4R\u001cF\u0014K='?]\r~\u0001A?s\bh&$=l-+\u001c\u007f\u0000V\u0019\\V'2Q\fhSC\u0007t\u0019x\u0001p)@\u0007JVra_ T\"ngW\no2q\u0003S)`VQ\u001cD6+TY4F\u0010)%E'g\u000bNS|ag\u0016B",
         "1=:DN\u00071=-\u0018B\b+v-\u0006B\u001d,\u0007\u007f]\u001a\\",
         "jLs\u007fGHdE4w@S)Dy6Gm4B8[dwAd\u000ee\u007f~4G\u0015|JBRG;y\\e7E$\\\u001f_lx\u001ehh\u00154J\u0019}\\\u0010P\u007f<hLBcQ\bv~\u0015a\u0019\u0017Q`a}\u001f\u001f{[qb{\u001bXT\u0015Bd\fG\u001f\u0017JL\u000ea\u001dfV_/zz\u0010o\u0019/gv\u0003j\ryFf~dsh|zInA6sFNro\u0004CCcu};&KR5m\u001eCZciY<bYfDN\u0010c\u001dNs\\\u0007\"[\u0016pJ\u0007+yJJj\u0004X\u001ets\u001e({yEbf\u000ek\u007f\u007fV{0\\ML]Z\u0010}\u007fSTO+a\u0019\u0010Ik4_",
         " \u0010\u0019\u0001\u0001L \u0010\u000e]\rC:[\u000eC\rV=*_\u001b_",
         double.class,
         "\u0001`gO\u001c\u001d\u0001`p\u0013\u0010\u0012\u001b+p\r\u0010\u0007\u001cZ!RBL",
         "@EeJZ=NL\"B]&\u0003Mo\u0003X9j\u0013zRy=\u001fOyTz>Ii%K]4`O\u0006r{\u0006\u0015L\u0000o\u000b\u0014ZA\u001al_\u0011\u0015P\u0003\u0011x>Wi\u0001dq9`f8\u001eg#XS\u0005Au;K\u0016\"Md\b\u001bV&QD<UI\nJB<wQ%o`\u001cO\u0014:^@\u0005\u007fH*tt",
         "1_a!I%1_v}E*+\u0014vcE?,e$9\u0011{",
         "R?I\u0007\u001d\tY0XHu\tW?K",
         float.class,
         "v`E!\u001euv`R}\u0012zl+Rc\u0012okZ\u0006;E",
         "z\u0000\u001d\u0007W[t\tZ\u000fP@9\b\u0017N}xC#B^\u0006cu/[\u001f\rW_5q:frf#JXLb \u0015T!t\u0005q0K=pXnT^\u0006jaF&t&RmM\u001d\u0007\tM\u0004q\u001cJ<Z\u007fA3G\u0019\rsn\u0010u wCa\u0001X:iGY/W\u000eM}[\u0004GYfXr0KZ\u000f",
         "a\u0015\u001evNJa\u0015\t*BE{^\t4BP|/[k\u0013\u001a",
         "0\f\u000fvz\u0013>\u0005H~}\bs\u0004\u0005?I4oYFLy\u0018%\u001cCX\\\ni \u0010/B7\u0004[rnt91]Cv#O-%\u0019Kq\u00117'wqR\u00043\bpPW\u0006k\u000eJzB7\u000f/t#x\b\u0013#`(_\u000e3-N|Y;\u0005/XP{8.\u0003ojk>(&Np[?9 \u0018.@",
         ":'\bT%h:'\u001f\b)g l\u001f\u0016)r'\u001dMHq6",
         "b~m\u0010\u0006`lw*\u0018\u0001{!vgY69V\"\u0000:Y9mOr?Y<iv\t\u0018\u0002bGH3\u0011%EDz,\u0015VWc|\"I%B?j\t2\rc\u007fi(+=DbA3\t\u0000^FO75\rnyQ\u0012/\u0015l~l\u0006.\u0006_lO\u000b/9?e/\u0000(Z<zXp\u0007\u0017M:/\u0006\u0007.",
         "\u0010\u001c..tM\u001b\u0013?a\u0017@\u000e\u0015",
         "\u001e6\b\u0006\u0001\u0007\u0010?O\u000e\u0006\u001c]>\u0002O=1C2C=\u0000\u00046\u000bl\u001b#\u000f\u001d?b#'\n>\u001fb%8\r*ao\u001e)\"7\u0002`(\u0019\n\t=\u0010\u0013,\nJf|S\u0001\u001d >PR\u001a\u000f\u001a;c\\>\"\"gmY[&\u0016=P/>05$V)\u0003]J\u0019\\.P+\u0011:\u0010\u000eX\u000b\u0019\u001c\u0014\u0007\"",
         "\u0003V-6DP\r_j>CK@^'\u007f`\n\u0014uK\f\u001dm9|t=is\u0000\u0006:2bx!\u0007A\u0002Uj-\u0004m?b\f\u0016\u0006s<IXW^G\u0013`{\u0006PA*}\r&]p*WY\u000bf73\u001au,DT=Ee]RLiy|[Pb\u0018hR#FG\u0018c\u0006\u0004]K7[v?{U0h",
         "'-\nlm\u001e,\"\u001b#\u0007\u001d8.\u0010h",
         long.class,
         "J\u0005\nUOtD\fM]Ho\t\r\u0000\u001cIl_\u0017\u001c\b\u0014AL(WVck_\fR@\u0012iSXG{hT]!aqR^D\fBA_ye\u0002|\u000fO*D\u000fKREuVPI}d*\u0015\reTbu\u0016\u000bb\fmzw\u000eQKTlh(fzMQF5\u0014L\u0014S\u0016YV]\\L_\u001aOtU",
         "Z\u0014|TE4Z\u0014k\bI;@_k\u0016I.G.:I\u001dm",
         "fp8lz\"xx\"#\u00178aa/\u007f5#cc",
         "\u0005%7V8i\u001b--\u0019pi\u0001'5^yrA\u0010.~xh)1/Tbu\u0000*",
         "rr}mA5lzg\"\t5vp\u007fe\u0000.6GdH\u00005z\u007fnJ\u001a.{gbc\u0001",
         ";\u0019;\to|5\u0010|\u0001hgx\u00111@@}o>B1UI36\\1Jg$IE\u001dJ\u007f\u0002:[\u00076*\u0015\tS\u0003~^c6{\"PP<)%R7J1\u0014b#vb$KEU\\B\u0003M@%S+n\u0006m\u00071}9\u0018v6_B7\tb\u0006?p\u001fHe\\4Z\u001e*m\u0017rpf\u001abR2",
         "X\u0019MGYwF\u0011W\b8rF\u0011TH\u0016n",
         "Yb$|)\u0013Gj>3a\u0013]`&th\b\u001dE'sd\u0012Zl<",
         "\u0005x0>YM\u001bp*q\u0004L\u001d|'2Yk\u001bk#>\u001a",
         "\tejZM\u0011?@jZZM3Op\u0011ZS3Zw`\u000b\fg\u0019?",
         "\u001e\u0011T+5#\u0000\u0019NdT4\u001e\u0015A>h",
         "x\u001c$qO\u001af\u0014>> \u001d`\u001c+c",
         "?gE\r5vJGN\u0002$9+IE\t c_",
         ">P\u0005\u0013yl X\u001f\\1l:R\u0007\u001b8wza\u0001\u00173p7P\u0007\u0017",
         "5Qz\u0016\u0017J;X=\u001e\u0010QvYp_=`2Y%L4f\u001d_0-\u0011P\u001cQ\u0007\bLw\u000e\u00032L\u001cg\u001cp:<9F=N\fN'\\,\u00002:\u0006];B\"9'S\u0010a\u0019!\u0019O/G\u00116\u0019t`{f>\f\u0010+V\r:5\u007f?V9\u0001'B(\u0007\u0019C)r-\u0001;(7w.\\,\u001f\b",
         ">\tt\u0005?A \u0001nJwA:\u000bv\r~Zz+m\nbA9\rp",
         "xeC950fmYvX*~hP;o,}jF",
         "3\u0014/_h\u00133\u00148\u0003d\u001c)_8\u001dd\t..iB2N",
         "\u0017-\u0013\u001f\u001e{\u0017-\u0004C\u0012t\rf\u0004]\u0012a\n\u0017T\u0004@ ",
         "r\u0004",
         "[+[\u001cfXU\"\u001c\u0014aC\u0018#QUJC{\u0001\u00135L`u\u001e'\u0002GtU\u001a/EAGa+L:LuR}\u0011\t[X`=\u001f8IBs\u0016\u0004\u0004uZd#\u0007'FfP}\u001f\u0007?\u000fw\u001f$?Ctr\u001c\"6v\u0001`\u007f\u001d(BcX=F\u0016|\\{8%Fe\u000ez}L\u001amfr\"\u0014\u0017{",
         "\t4t{\u001c?\u0017<n4{>\u0006'cn]8",
         ">n\u0004u6*>n\u0013):%$%\u00137:0#TFhc",
         "\u0006|QC|\u0011\rs@\f\u001b\t\toF@>\u0018",
         "I|tT&;Gu3\\! \nt~\u001d\u001e5^s\rR.6nO\r\t\u00165V.n\u0000(\u0001a.\u0010W-\rpv\u001f{\n>}z?x\u001el]liq\u001c;]Pll|?Ta>\u000e\u0003\u0013ko\u0002|\u0006\u001bAZ\t^\n\u0001Na\u0014Z\r%Ks>N?bCq\u0012~.1G)kJ\u001e\u0018\u0011Q\rl*",
         "OT\u000f\u0006\u001d1OT\u0018Z\u0011>U\u001f\u0018D\u0011+RnI\u001bH",
         "\u000b\u0005W\u001eec9&Y\u0017\"k>=\u0014\u0016o*`\u001et!?Tc(\u007f\u0011rycp\bI#e\u001c3P\u000b\u001f@\u0006&\t>\u0003I\u00189H\u001c8@# C6\u0007m9\u0004`\u000b {\n'\u0002\u0013{}d!~\u0017y_1\u001cN/\r:\u0011\"u\u0018/~\u0016{`(\u0013K\b\u0019s#rH\u0019\u0002uC}i!1W\u0014,G4r",
         "EKLyaVKB\u000bqfM\u0006CF0ACPM\u0013\u007fxzDLZNfU^\u001a\b^XJ|v)m8\r^m$sERIl\u0004yiUGa\u000f|1\bZ\u007f;}>\u0001rO\u0004A{ToX\u0005bbZLG\u0017wc\u000f\u001dz7M1tpO\u0005efHBf4&B\u007fr\u001f2Pe|K}\u0003Mo",
         "\u0011Bl\u0015''\u001aM}ZZ?\tJt\u0013",
         "i<V\rh\u001db3GB\u000f\u001fw8G\t4",
         "$\u0018]9\u000b!*\u0011\u001a1\f:g\u0010Wp2\n~?\"\u0002-<\u0006\u0015B9\u0017'\u000f\u0005\u0019e\u0004\u001f!0B \u00177!M\u0011\u001a16\u0018J\n'\u001a\u001a01 8.|\u0013\u0015@\u0005.==48\u001e\u000f7\u000f\u001c6\u001a:<9\u0004@\f\u0003\n\u000e\u001e#\u0012(\b1\u001fF\f\b\u0019\u0010L&5\t***!\u0007 \u0000:J\u0015\u0019\f",
         "=\u001a\u007fL\u0005]#\u0012e\u0003hG;\u0017lN_A8\u0015",
         "Z.~5\u0012vQ!oz\u007fvQ<{",
         "\u001f0h\r\u0013n\u00119/\u0005\u0014u\\8bD\u000b2>\u0005u\u0015\rMB\u0006\u00051\u001f2\"\u0016\u000e';f6\u0012rYLB3\rs\u0005=j\u001bb6:/Q\u001f vRHb\u001b\u0017)(6m\u000b\u001d\u00079\"s\u0003f\u0017S\u0003P&:\u000b\fCy\u001d/\u0013$CQE3#\u000b;9\u000b##\u0001)t\u0016=u\u0001\u0013cF\u0016\u000e\u0019\u0010",
         "UK\u001d\br[[BZ\u0000u@\u0016C\u0017AX\u0004~C\u000b\u000e_q\n[~\u0000sa\\@~)|\u007fLtF\bAr\bWYQT\rK\u001cTVls\u0000gdRKgI\u001fY\u001cu\u0000\u007fAdTxl\\j[\u0000\"r\nF~\f\\}VVJ\u0006.\fNa\u0000!R|sY_1mqt\u007fZ\t/bke`'u",
         "TmxJk{Zd?Bl`\u0017er\u0003D||\u007f\u001aAKYTk3\u0015o!Q>\u0004WT[O0gncXQC4MF[Xqd\u0017;V\\?\u0007eUWV:\"\u001fT`W[5qO\u007fL[\u001cjqLW^=SrZhf\u000ejzl\tM\u0004V1V\u0001r=aW%|_b_H$\nq!Pu",
         "Ew\u0013(]j0W\u0018'L%QY\u0013,H\u007f%",
         "Y\u001cnD>:W\u0015)L9!\u001a\u0014d\r\u0019\u0012u<\u0001s<\u0000l.4|\u0000bf2,jo>l\u000e2\u001e\u0010\u001bf\u001b\u0017\u001c/\fx3&{%gE\u001c\u0007c\r=Y\b\u0012c.\u001eq\u0016)D\r0`(6M``z\u0016vG\u001cf\\\u00153[\u0012\u0014\rI\u0007b&=n7!K\u000f\u001eN?q\u001f\u0010%U./m\u0004",
         "Gi",
         "uh[\u001b2\"uhLG>-o#LY>8hR\u001d\u0006gy",
         ";\b5\u0011;\u0007m\u0018`\u001a\u0007\u0019(V [`\u0000H\"\u001fXE$~'\u001ct=A] %CY\r]\u0016%kX\u0013n\u0016\u0006hy@h0;cM,\u007f\u001aa{\u007f\u0017k45N{\u0002F\u001a?S:\u0006B\u0006g\u0011zFx\"`u\u007f1|\u0001`eC\u0007n\u0006?Gi6@\u0013\u0007\u0010B-9E7Qj\u0012u7\b*7\u0002d\u001d+Dh\u00109@Z\u0011mEi\u001d6\u0013k\u001e~zkCk\u0002e\u000b=F8\u001d\u0004",
         "x\u0003}j\\\u0015$\ndt9\r+WcoTw\u007fH4\u007fC\u0014!L`s9L,\u000bivUN*P~\u0011",
         "\u001dmAN\u001dHAdXPxCO0vT\u0002Q_\\\u0001OHDY?_K\u001cH#`\b\u000e\u0011JF.WI\u0007*",
         "\u001e{{<\u001e\n\u001c.,?\u0003iA/f=sP]rx;\u0010\u000eY&tA",
         "+\u0019\u0017\u0007y`w\u0010\u000e\u0019\u001ckyDnEf2{R\r\u001bbfw(U\u0016%orDW\u0010~x\u0015",
         "\u001b6\u0018\nf\u0016J7\u000b\u0016]\u0017\u0011%<\u0005!\r+>8\u0000:\u001f\u000bY\u0007\u00192\u0007\u001e>\u001d\u001egv\u001b(G\u000bbOH`\u0012\u001b]",
         "\u00132J#xi\u0014v\u00044\t7@'\u0001(n. S>+K\n\u0016V=\u00073o5Q\u00040W#5g\u0004\u0018V=\u0006g'\u001bwn\u0000A\u001a\u0010C\u0002\u0017k@\bq9\u0003E\u0014=u,.k\u001e 4(*wFbth\u0010SA\u0006q\u001f\u0014pA\u0016M)\u0006w\u001e4g\u0018(b&cL\u0003Q4\u0016\"d<\u001dF)Yen\u00153\u00158f3\u000b:{0h6\\eJ+f0V\u000b@30?\u000bgB5k(l",
         "wN(v/\u000bz\u0012l7K\u0017pV7/'%$\u0012oypr{\u0017,5q\u001c&X'pK\u0018yUi,2\u0015%\u0011(H",
         "4Q1\u000b|z7Ro0p8r\u0003\tW+O\u001d5j~vU\u001a/ibq^\u0014\b\r}E]95\u000bJnl5\u0006a{X.\u0011,aS[Y$5\u001en$J \u001c\u001bZE/\u001e$\u000f\u000eOY51\u001blQV2\u00067n,N4!\u0013smE3\u000f\u001aLvt,<mzWQ,\u00010}Kq>0Q\u000b\u007f-3\n=\tyv$m",
         "\u001eg9\u0016J>\be2\u001701\u001e|\"\b\\\u0003H>~R\fT\u001fqs\u0000\u000fmL9&\u00100",
         "9\u0019v\u0010A-8D<\u001d;6pXu&~-a\u0011NB\u0004\u0011\u001c9`AQ\u00170%[At\b\u0006\u001d7\u0018\u0003.<>cD_\u0002\u001aNb\u001cB3\u0005\u0014N\u0017\u0000?\u001fLC8W>,>U0X\u0003\r\u0010<*v\",:`\u000b`\n\u0013=]>v2\u0000,<\u001b`5f\u0004n\u001cQ\u0017g\u001f\\\tJ\r\"4c{J.3\u0005n\u001cP)ft<\u0011\u0002>;\u0018>\u0017Y)\\",
         "mk_\t`\u001bs.ZW\u001f\u0003|/I\re\u0014W1R*b\u001duV\r\u0016/\u0017k5S\u0012{\u001b\u0011oN\\q\u0003r1J\b}y",
         "w\u0015i\u000e$;$FkQn[/S`\u001bw')U\rX'63BnZra0_\r",
         "\u000bi\u0019\"\"\u001eW`\u0000<G\u0015Y4)=#|\fg\u001c35DM)\u0007)(|\u000e2Y4 \u0010\f4\u0002#G",
         "9(9\t89/*2\bB693\"\u0017.\u0004ot\u007fO{S=s}\u001az101&IB",
         "^\r/sz<\u0001\\ \u007f\u0002.QVt\u0003k$X\u0007~2p*^\r\u0010jc!\fY!qm'\u00067",
         "c`/\u0004\u0017\u000e f!Xw\u001a738\u001d\u0016\u001bwX \u000b5\u0001^S\u0005\u001b\u0013\u000fwU\u0005\b.8I/|6==bM\u000b\f\u001b!c^&VI#WT&\u0018\f?fA\r(9NA{\u001f#;$!A\n8\u0015\rC|\u001a\u0005:Bc\u007f\u0005Z%\u0018g]/_;$e[\u000f775]b\u00006\u001d\u0010yu(f\u0006\u0002tn(\u0001\u001c\u0005!\u001f\u007fW\u000e\u0004~}#^\u0017\u001a\u001b",
         "\u0011\u000b9Ey6QWcL\u001ei\u000b]?o\u007f}\u0011GSXem\u0000\u0003+Hf?U;",
         "'Uu3$>#Ye{l\u0000{\u0013&#pGoYf/DR]\u0002W\u0011s;#}32oea\u0006psd^Q\u000fo.J=[A0\u001dNBTmF\u0003S8ZnT\b(n$A3s}YpR5x~RxV2\u000e/OYXr<X9Lfr\u001emkSr7\ryq|_n?e@ezM}\u0014l\"F2-uo\u007fX;Ce}qNc$\u007fz$?3~j~{Fp}z?&?",
         "\n7Fpw3\u0006?[~\u00145Z!~hp'Z]\u0019{$4M>G\u007fp87",
         "Y`LmH.Z=Rd&*X U2J\u0018\ng\fe\u0017O\\`\n?\u001e-Q\"Ql&",
         "Laui@[Ja(j!\u0001\u0003|xaf\u0015I<tUs'\u0012\rJb\u001aYmii~D\u001b\u0016*(u\u007f+\u001f5u[\u001c!QjF_c.}\u001cXB\u0019 ~\u000eS9O^Qi(lx\nBo#os\u0002FhU>n#H(gI\u00186v(E|J)bmVhP\u0006O4dta\u001fj\u0017&\u0005HX\u0010: gE\u001aKi\u0018t\\\u000b^9\u007fn[^/isyL\u001f_( gK\u0007/",
         ")nV'\u0001y$,\rt9~-.\t*ULyjSt\u0005\u001b)3\r}W*2=\u000bw9",
         "e7#[,\u001fhkg\u001aH\u0003b/<\u0002$16bcZpf~b7Y8\rm1,\u0002H\u000fn7l\u000by\u0014`1fe",
         "|\u00076KlZ\u007fZ(B\u0002^}G/\u0014nl*\u0000tI;;yZ+Cl\nbT-I\u0002",
         "GeRQ2\u0014M\u007fN\\M\u0004\u0014j]\u0000\n\u0014}5JT \u001d\u00117L\u000f7zGeRQ2\u0014M\u007fN\\M",
         "\u000f2ZX\u0010\u0004\foDQ~\u0000\u000erC\u0007\u00122]7\u0019P~^\t7N\u0007\u0012\\\u000flY`",
         "5v\u001fiw\u00184,Gf&wi![b(\u001b[u\u0017>rI\fr\u0016{4\u0012n.\u001fb*w",
         "\u001dew\"9z\u001d>hxT-[dQo\u000b\r]=TX\b\u0012chk_:\u0017q|bk\b\u0007|]mN&\u0012IFVJ\u0017\u0013\u0019Ni#8(mkuL6+\u001ff7S\u000b\u0014\u0018F3X\t(D9gT:\u001b{m0Ji0j\u007fr`mwnjH_0\u0004Z|S`8!aZB_.1[e~\u0012m1\u0010ovq35Dc\f.dpIai`;7_\u0001",
         "nJ0\u001f\u0010+6Jq\u0007tqjRc?\u0015ivhk9\u0013hgPau\u0010i5PhH\u0012p1^\f\u001c\u0015q=Z=\u0007\u001bw74",
         "\\VfQ4q\u001c\n<XS.F\u0002pX)@YYpP<{A\u00066NS;\u0017\fhRb{KVa5",
         "\u001bBbey\u0015GWbbA\u0012DH0s%\u0013%\u000fi\"(\u001e@A6e>~",
         "uI^L\u001dOt\u000b\u000eC\u000702\u001ePP\u000bw\"wEP\tA%\u0010_W\\0uI^L\u001dOt\u000b\u000eC\u00070",
         "y'9\u001dK\u0005zz'\u0014%\u0001xg BI3/'}\u001c\u0018d\u007f\u007f?\u001bA\u001dr#{Z%",
         "]R\u000e^\u0007t^QPe\u000b6\u001bQ\u0007$\u0015Us\u0000T\u001f^}i,3\u001e\u001cVR((>\u0002cxP>\u001c\u0001e\f$\u0015]#xl\u001c\u001c.\u0003^[!\u001f\u0007Rzw\u0002\u0016\u000b\u0003$yS\u001c\u00026\\o\u00010\n\bA[(\u00128\u0013[ZV\u0003*\bWyP2\u0002\u000fxX-/; bh>.\u00067WK/n\u0005\u0000a\\\u0000S\u0017\u0004{[n\u001f\u0018\u0001k^\t\u0005\u001fT\u001a\u000eU\u0013\u001b\u000es\u0007RQ\u001b\u0012\u001a",
         "\bt\u001a4\u001c(\t)P9f3A5\u001bb?\u0016Q]P?\u0000;\u001c(\u00122?91c\t\u0000!'\u0001[-\u001c\u0019\u0015&A)\u001e\t\u000b\u001c)3\u001e \u0016!a\tf7\u0012UCT\u0006\u0017\f\fe&\r\u000fl<`.\u0004W\u00141\"[;^7\beW!\u001c3W#';!<1hZ9/\n0 \t$\u000bj!V\u0010_\f2\u0012'\u000f&\u0001nVfkd\fo\u0000~\u0007f\n4\u0017\u0019P5_;\nuR3\u0004,mh\u00160\u0017?\nr\u0011efm\u0007 \u00068\no\u0001{\u0011_",
         ".\u001e\u0001\u0014\u0016\u0007>\u001dSA.\u0018-(\u000f\u0005C\u007fn\u001f[\u0010T\u001c0\u001b\u000f\u001c.F-U\u0005\u0004M\u0018)\u0001\t~",
         ",5,UPl04%U1wa ,a\u007fN!`\n\u0000^M\u0004l\n\n\u0001P\bU\u001egs[*i#CUc\"EsrNJu|\u001ddVQ*V\u007fJ\bh72\tQkm\u000eg8FW()S=E\bp\u001f]{Z\bc\u0007t\bps)-w\f@qY\u0010t\u000egnQ}7\u001b\u0000ZowA\n;].44-Z^s*=C\u0000[+ k/\u0002]p7\f",
         "6}Gr~\u0011i,H~\u0006\u0001><xkg\fd)Ipi\nnG\u0011cbX:v\nmdRT",
         "(),D\u0014vp/dSrxfh$X\u0015a\u0006\u001c\u001b[0E0\u0019\u0018wH \u0013\u001e!@,l\u0013(!h-r (\u0002k\f!&\u000e?`8M1$ex\nv%\n1M\u000ec\b$;POg\f8c\u0012\u000f'6\u001cdv\nP2?df6f 8;D\u001cW\u000e-\u0003\u00137Lw{3R\u001fs;\t\f)\u001dq4t`\u0012I%1&^\u0012\u0018$'#2\u0010\u001e\u007f0D",
         "Q\u0003\bu/X]\u000b\u0015{LT@E>t\u0014X!'.EsU\u0002\r4\u007f\u000e\\\u0000\u0010_z\tw*5\u001eb\u000e_)\n\rE)\f\t*\b=s\u000e(/\";\u0016\u0000#X+]\u0016w1T\u001ei\u0015\b/4\u0011k\u0000\r6\u0015,[\u0000@\f1\u0010Du[66WO\u000fJ'\u000fP{%A\f\n\u0005v+x*\u000b\u0014\u0004uK\\\u0007\u0014g+O\b\u000bnu1^\u001d\u0000\to6\u000blU^?%Q\t\u001b\u0001x31",
         "#b [\u0007m~-+\u001e=f(#;AQT|gb\u001b\u0006\u0003#b [\u0007m~-+\u001e=",
         "PX%\b\u0018iDF3Gbw\u0016\u0004wY\u001dwKz\bo\rjxY\u0016\u000b>I}K}\u0004#-\u0000f\u0002d\u000eH\u0003f*k }hQ\u0006\u000b\u0010M|U\u0002J/NBd!U/\\YJ}N[mFBsM\u001cMGgt[>P~Y\u001cp\u001d_K\u00123i\u0018b\\z&TZBkH\u0013D#/wgq5\bvE\u0016(L\u0005*\u0001WL\u000e\b+WO \f\u000ep@(",
         "\u007f[e\u007f:Tr\u0019>,\u0002S{\u001b:rna/_c$\u0002_*X0-`Rh\u0003c\u0015k\n)\rbwfHr^Z",
         "\u0018T\b}\u0004c\u0015\u0016S.<d\u001c\u0014WpPVKT\u0006*\u0000\u0001H\u0004I~R\u007fM\u0014LiA\u0001\u0018T\b}\u0004c\u0015\u0016S.<",
         "&a5\u0016;r4e/\u0011U*+s.\u001a9\u0018|3sDhO,k1C16!7u\u0002U",
         "\u0019G \nKy\u001a\u001a>\u0003%}\u0018\u00079UIOO@b\u000b\u001a\u0018\u001c\u001a=\u0002K)\u0007\u0014;\b%",
         "8 OHI\n9z\u0017G\u0018edw\u000bC\u0016\tV#G\u001aH_\u0001#MG\u001e_ap\u001eEA\u0015\u0001",
         "p'T\u0002n/u#\u0007O\u001e4gkQ2ej\u0016\u001aY<W#\u00008E\u0010.\u0014*8d\"d\u001a4\u0019D\u0016z6z\nz+d\u0014,y\tM_4\u0016 Z5%\n\u0013\u001aE\u0016!\u0000/:X\u0000Q)vw|Ha\u00187<B2U\u001ew\u001c@\rP)%-]\u0010P\u0013\u000f\u0004t.|\u001fz;`B}#\u001a\u001d\br%;r*_\u001e'=)=8\u0003c>:._\u0019dkK{\bIw1.5W\u000eaQ",
         "8t\rx\u001c\u007fd}\u0014fyfz?\u0019j\u001c\u001d}u\u001eg\u001e,=)Dny",
         "#b\f{3\u0007&f_6C\u001c4.\u001fp.FSB\u0011R-\u001aac\\s\u0001'~;,R\u0011\u001f|i_b8)xr\u001eI\u0003I[:/K?#VP\u000bt/\u001adl=B\b Ae\u001bV\tG(E+e\u0018!Xy\u0011F\u0005<be'k%3{o;b\f4W8:z\u00044ip\u0000b\r\u0019ql\n\u000b2\u0004ws\tl(\u0003\"\u0002[az\u0014\u007fnYg!\u0003\u0018",
         "mLA?M\u0019`\u0010\u0005~)\u0005jT^fE7>\u0010\u00061\u0015`mLA?M\u0019`\u0010\u0005~)",
         "\u0007;\n.C\u0006\u0006f@#9\u001dNz\u0015\u0000u\u0000\\h\u001f5H!>:<\u001b_\b,\u0006\u0001&@<Y'+'x!;?8\"]G'57,\u00055]\nF|V$:\u000bA\u000ee1$36<XE\u0001\n@\u000br\t\\\u00124(x>\u0000&D}[5'-\u0001.g$+\u0018G|~\nZn\u0006zp>.1'ES\u001c\u001dh\u001f<^@Y){{\b\u0001\u00193\u0019'\u0001\u0018\u0007V",
         "-X?h~\fsX#{\u001f\n,D8xe\u0000-N\fvb\u000b/L@iz^3^x,.\u000fq!&h`\u0018*Lxh|\u000bK",
         "\u001a\u000br]<iR\r6\u000f~\u0012F\u001abX\u001b\\\u007fZ\"~z}|\u007f.~p\"as\u0017j\u001dPjQ+W9vRY\u0007\u0007\bm{\u000e>i\u001eu`Q\u0014\u000b0+YLp}+H\\u%L<t\u0019R\u0011I?+Ad\u001f\u000f +R|6|\nP\u0018V5x:Rhk6z\u001dM`\u0006uozy^\f\u0003~A+\u001eH0R8h\u001dXq\u000fA+\u001e\n$J:c\u0018Nv\bA",
         "\u001c3\u0011/CV\u0011qJ|{Q\u0018sN\"\u0017cL7\u0014x{]I0D}\u0019P\u000bk\u0017E\u0012U\u0011?@t\t[\u00175.",
         "kmt\u0019\tMhn*\"\u0005\u000f-7Tc\u001cLMk]b)ik kH\u0001IN\bYP\u0010\u001b<4{].\u0018jius\u001feAaZM\u001c\u001a:\u001ewE^YM3pl\tH\\0]r]~Olxn\u001d@j\u0016S|\u0010|?0{\u0013\u0005HkoL_\u0006^K\u0017y^\u0011jA-I]<F^\u0016\u0014\u0019\n\u001al6x\u001b\fA{Q",
         "\u0019D\u001c\nF_\u001f\u0003\u0018\u0014@!EWR-`pK)C\u0017|GA\u001b\u001d\u0018@@]5/(EmZ'\u0010MM\\\u001a75(\\mF\u0003\u0017\t_hk\u0014;\b\u001b@\\\u0006,I]\u0018_\u0010,@\u007fDe0/3\u0018z\\D\u0003\u0010\u007fKM<%\u0000yqy!\u001b7KBr\u0000;\u0016y]{\u0015\u0000\n\u001f\u001ef1\u001f4 \u0018\u001b\u0006\u0000\u0011I\u0011\u001cD\u0000\r H\u001cD\u0014IBE^\u001fGq",
         "Fyz\b=<Vz(]\u0005%QZj\u000f~)Y~\u0010\u001da+@p,\u001el9M\u0002,R>-_gb\ry;?",
         "4H2\u001d\u001a)\"J9\u001c`&4S)\u0003\f\u0014f\u0014pTQC0\u0013v\u000eX!=Q-]`",
         "%Iq\\O\u001b&J/gCYc+|\u0000X\r\u0004\u0007!,X\fs?V't,%1L\u0016\\\u001e\u0011OC\bAI\u0013H*\u001a\u007f9(2^\u001ci\u0017v\u0007/5B\u000fw;^XJ8\u000b\u0010n\u0007O8u\u000bK.\u001eJ\fN~$k6\u0005\rz[\u001f\n \u000f*'J\u0016$JZ\u0001}Es,T$_E3O\u0011\rB\nq\u0011h\u0000\u001eN0u`\u001aI\u0004&\u0012z\u001d\u001cut\u001f(\nA\u0019v\u0019s\u001d&",
         "eSw\u001a9Kf\u000ei\u0013WOd\u0013nE;}3^3\u001ak*2\u00057O0F0\u0003lXW",
         "|\u0004#\u007f?\bx\t`~*u \u0019t_\u000e$.gee\u0012\u0013$U;j.\u00148{\tZ+9?i6?#\b\u007fy\u0013Z29#M1{1<\u000eZ\u001dzu\u00149H\n;3L:^\n2\u0011\u0010\u0000~\tAv.9\n%b\u0011\u001f(r\u0003r\u0017%\u001co=E%\u0016\u0017N\u001dd\u0017\t\u001e[&xqJ\u0003\u007f9FN\u0019yL`m/\u001a$Ri\u0003?\b*D1d%\u000f\u007f5a83\u000b%\\h?q\u000b95",
         "4B%B\u001a}4\u0019:\u0018w\u001eM^\u000f#\u0016'fEc(Juwf\u00016H\u0015PA:\t\u0012t4f9\u0000\u0006tPfd\u0012>\u0017xx\u000eO\b\u0015@k7\u0019\n(K\u00184N9!GA\u0011\b;6PI\u0003./7Vvo83)I\u0019<\b\u0005\"5e9/'\ng\u001f\u000f)7'Ca.K7<ij\u001er\u001301B:O\u0011)5L^\u0003\n#xO9\u0019\rv\t",
         "vB3o=?uAmT1}0\"\u0013\u0005?\u0003!\u0018\u000f251\u007f\u001735)\u001fM'6\u0018.\rrB>)n\u001dW'/\u00182)u\u0006,\u001d\u001f>Y\u0007h5(,NF.m+:NO\f1\u0011\u001aM<k\u000f(na\u001f\f>9\u0016G\u000f\n\u0004\r\u000by887\u0006*Y\u0019\n(\u000f?b\u0005lk\u0012\u001b};S>0.\"\u001a*3ljc~me-*y\u001c1l44\u001c\u00147+j5e\u0019ko+Q",
         "0n\u007f%Tc33a,:g1.fzVUgl: \u0006\u00020#7r\u0005;ckbb:",
         "\u0004M<en:\u0002Maf\u000f`KP\u000bO2W7\u0018!R3[\u0001,2[?\u007fV\u0019\u0001c3X\u000e.<oC_=\f<sCc%&\u0014va~X\u0011<Ovk\u0003-nqi^Y,0WU\u007f\b@\u000ev]K\t\u001c\u001d4W8\u000bB\u001ak2[76)foN!\u0011)FuA<\u001b\u0013Gf5\r,1\t~x\b\r8nd\u007f]|jc6h\u0000\u0010hem\u007fg",
         "\u000f\u007f8:Sh\u001da}1k>\tT#p\u0017WKz)w\ff\u0011q:j\u0011WL!;p\u000e5\u0010(\"nk",
         "!]>3[=,\u0001zr?!&E!jS\u0013r\u0001y3\u000eD:D.|V# C{\rN9$H(jT>q90pP5\"^*w\u0005D!]>3[=,\u0001zr?",
         "\nZ3i\u001c\b\u0007\u0006w(x\u0014\rB,0\u0014&Y\u0006viDq\u0011C#&\u0011\u0016\u000bDvW",
         "Y_\bn:\u0017\\[[#J\fN\u0013_r5\f\u0013m D%\u0011 N> \u00162%\\U/\u000bVXq*O&3[q\u0002@\b\u00060F. 86$B*a\u00075\u001as\t~\u0007'\u0001]Ues\u0016\u001eU[f46\u001fp\\p\u0016+&N4[5$\u0013\u0005\u001bB0\u0019\u0004m\u000e\u007fr93_;o\u000bT/pY\u001evYYV\u0004{8\u0006\u001e@d",
         "3gn\biHonw\u0016\fKq;m\u001apMwV.JaW`5,\u001f6T}V",
         "\u0019\u000bL4)cE\u0002U*Lz@@IO*xXCT\"txDP5s|:NZP=#}X:",
         "\u0001i*YW,F{.GZS],~zQ)xL6\u001f\u0003\u001dTi0EP\u0012gX\u0002RI>Fc9bXn\b>?QS\u000bj~cko\u0003_a;\u0018\f2\t<2lv4\u007f`l[v\tWM8ON7Il\u0018|~\u000bwG\t\u0018\f:X}5cL\rqZ1Bp\u0019f_\u0015\\\u0002\u0016A|\u0015D3\"Eo#IT8B:RQN<Ii5KIi8",
         "kd7,B/f8sm&3l|(uJ\u000188p\"\u001fV8l6{H(=|3l[Vkd7,B/f8sm&",
         "\u0004Ct1z_\t\u0001/bBX\u0000\u0003+<.jTGqaBTQ@!c Y\u0013\u001br[+\\\tO%j0R\u000fEK",
         "j,TcIsj$\u0010n1.\u007f1\u0015uu\"a5i:\u0000:a,\u000bf\t#\u007fI",
         "a{\u0016QC,`&\\\\97(:;zh9V+\u0001f_3du\u000eZX/JG>_u(Xx[WDhH]>Fu4|\u007f\u001fEp\u0019kS\u001e\u0001X.yD_G\u0000-oDVe\\\u0017OG%\u0002b.;k\u0006eS?CM\u0016ci\u000b^s!QZ\u0000\u007fS\u0000cE\tjh\u001c\u0005\u0006\u0014Nw\":S6{(\u0003C^j?ig\u0001Skiq\u000b\u0003U0~\u0016\\P\u0000?cz^V[(\u0004pZADhj-\u0015J\u0001R",
         "\u00116\u0019p/@@7\nl\u0014N\u0019>\u001ebJI\u0019$\u001a\u001exQL6H'+\u0019\u0019&w",
         "7\u00076[}\u0013k\u00126\\E\u0011e\u001a\r\u001a/\u001ex\u0015d\u0016'\u0003vv0M#\tj\u001f<E>\u0007\tKgA4\u001b`Go\\:x",
         "umz\\<<x1>\u001dX%vre)?)r\tt\u001f74vnn\u0018bE",
         "L\u0010\u0016\u0018^\u000bALRY:\u0017K\b\tAV%\u001aJT\u001b\nrOHVL\u0002\u0010B\n\r\u001f:",
         "v%\u0000DaQ+j\u000b\u0001[Ay|\u0006T ?kjE\tcNoc\u000b@[",
         "`\u0017oNUAc\u00141uY\u0003&wO$W}7MS\u0013]OiBo\u0014Aa[rj9Fsd\u0017b\b\u0006cArs9ZWcSp<w@OR4\u0014@RX\u0013rLCDX\u001aP\u0010yd[i7.@\u0010wJP\u001fQhQZV%euomd\u0016nTOLV\tgAtP0Jzekn\u000f\u0004A@{Bh\u001eF\u0015\nG~DS\u00103\u00146\u0011C/4\u001av\u000eYMh\u0013o\u0010<",
         "\u0010x#%\u0011p\u001d:xv)w\u00148|(EE@|&v){\u0018 ,!\u0018`\u0016&&O@.F.$-Ml\u001d}\u001c",
         "WJ4[-\u000eU\u001fcX0m\u000e\u001a\"`-\u001d\u0012sbLy\u0000\t\u001f`J\"\u0017n",
         "\t#5H\u007fM\n kss\u000fOC\u0015\"}q^y\t\u0015wC\u0000v5\u0012km2F0?l\u007f\r#8\u000e,o(F)?p[\ng*:]L&fn\u0012j^1'(JiH1.\n\u0016Sh2]m(j\u001c\u001e~\n\u0019{d8n\f#Oy\u0006Y>\u0010DX&x\f\u000fMM\u001ddjLPi\u0002ZU\u0019r\\]{,\u0014.\u0018\u001c\u001fn\u0019/N\u0004sl\u001ftYc!d\nmF\u0001}m\u0013s#\u0005\".\u000e,MXm%K\u0016",
         "ozgtB\u0011ey;v \u001asw;/L('6`u\u001e\u007frzj'\u001fF!2?7 \u0013o:4w\u0019@'o$HL\u000e/ddq\u001fFzt[",
         "['\u007f9\u001f\u0003^#,to\u0014\f+\u0013t\u0005\u001b\u0011$zx\r\u0006\u001fG.#\t\f\u0003.\"+\u0014\u0002`",
         "Lp01:\nHy3eH\u0017\u000e;!\u001d\u0004\n\u001c)+(9+~{\b\u0006.\u0002lG5;16\u0019f\u001f:\t+{~\f?,Mgt\u00031t?\u001dKra'.zJu\u0013\u0014;dr\u0002!)OAKt\u0016\u0003\u0003\u001cS\u00005\t4@gp`*?gl53\u0016.kYsa\u000f\u0000\u001a/2g\u00014np\u0013X$N[/!9'\u0013E&Oc\"KOp#a$\u0010X\u0017",
         "u.&\u0003Cv7m%SW\u001f-o\u001c\r\\V0h0\u0007Xr \u0014b\u0006\u0002r+x`\u0000YeL",
         "\u001ao\u0017\u0010\u0014mQ%H\tSPF{\u0007T0\f\u007f:q\r(\u0014Bnp\r3hS\u000fQW\u0017\u0001g\u0018j-S\u0016Q&\u00174\nlz\u0005j-\u00132\u0018\bo\t1k\u0018\u0006\u001b\n\u0015\u0017r3L\u0003\u0010 j2N$+j]\u0005n\u0010V\u0010e:N\u00134\fy&RR0\u0019r8H\u001dQ\u0019j\u0017S\u0012V!H2H\u0017k:G(\u0015\u000b\u00127\u001blTo\u001a-L&B\b\u0000*\u0019W\u0010\u0005R=D;\u0012\u0003\t*#",
         "\u001cQ_m}$\u001fR\u0001VqfZ\u0012ZlW6\u00145T\u0007$q)5b\u0019i\f+\n}\u0007M\r\u000e\u000bYl/\u0012\u0007-~\u001fO\u0018&\u0002Tkp;K\u0012p\u001aw+G+g1]\u0014\u0013=v,}{O5F8s\u000b\u000b\u000fn\b% /\u0017`\u001dR1\u0012-a\u0004Y,:\u0002G8p.=<\u000e2W&=\u0014?m~s\u001b\nSox(\fm",
         "y\tMu<`z\n\u0013N0\"?im\u001f>\\.Sq(4np\\M/(@BlH\u0002/R}\t@3oBXlQ\u00023vzMR\u0007\u001eaVL\u0016/)sA\rPw*eA\u0004r+\u0010EBw\u0015\u0015)1nTr$8IHDt\u001e\fTvsF-\u0007uVRt2\u000e`mN\u0012q\u0013Drp-pdwhPO,mnv5G**0wLJvnq\u0013DP!$gt^WtU0\"LV+7l+UHN",
         "\r\u001f\u001c\u0010\bA\u000e\u001cB+\u0004\u0003KG$L\rW=A\"F\\A(DCo#\u001f5\u001f\u0007z\nl\u0019O\u000eK:P\u001a[-L/\u001e\u0002SFw,\u0010\u0006\u001b\rV\bW\u001fl,L!\u0012]Y\u0019g\u001eH\u0000\u007f\u0011@\u0011d\u0018\u0019BE\u001cq\u001f\u001fB[_T\ta=@[\u0013\\Z\u0007I\u0013S,{\u0011G\u0010I+}|Z\u001c@\u0016J\u001b@\u001b\u0015g\u001a\u0006\u001b\u000fU\u0004D\u0002O\u0003/",
         "\u0006%\u0001I\u001b\u000e\u0017'KRrWEp\u0001_0H1d0s#m.:/G m\u000f\u001b\u0000vCB;2!R\"HX5={.^S5.LH\u0002\u0004&\t\r9{)15p\u0014P65.F.R\u0016$\u0019qO\b\t\r?x-s;\u0011Nq(J.d7F5@V\u0004Lq\u0003nW2+DM\u000f\u0000#/6\u0012\\\u00127\u001e\u000b\u0000X\b0pG\u000f]\u00185\u0017]\b\bi5\u0011RB\\X.\u001fTH2",
         "U_`|g8V\\>Gkz\u0013\u0018Q>m\u001fv*;>c\u0017e1q\u0005H,\u0006)~{kou!c\u001cs\u0006d\u001b]\u001628\u0000\u001en\u0016v\bz\br|K\u001fe[N\u0003\u007f\fX<<;Boo$l\u0001s\u0013d\u0004Dyt\rT\u0007mza8\u0000\u0000R\rJ\tE;m\u0004l7P\u0003{\fa\u0006a\u0019\u0000+2/\u0007\ra(o1\u000ec",
         " \u0004+(-\u0003|\r26H\u001bsP5-% p5,l4\u0004q\u000e43r\u001a\u001e\u000e8j%\u0006r\f>12a",
         "\f\u000f\u0007G1\\\u000f\fY|=\u001eJm>E\u0003\u000e(}$#9}:n5E4s?N-\u0003\u0000x\u0014rV0%\r<h(\u00166^?W\r\u0003\u001ap\bi\r=>W]h>:(RYs>\u001c\u0003P\u0005P'\u0007d\\\u0006\rX\u00024\\\u001aZ\u0017\u001a8\u000b\nu\r0\u0005s_v\n\u0005cB\r\b\\3\u001eyWRg\u0010dK^]\u0006\u00139UW3\u0016\u00017C\u000fT\f\u0006b2]Y^\u0011?^__\u0005\u0006X",
         "\u00173=a\u007f9K:$\u007f\u001a0Nd8s{=R\u0002}`*5Sa#d~9)9.#w<E;(x`[",
         "a\u001eQ~GJ?\u001eMm&L`\u0002Vn\\Fa\boaZ'`\u0018Uk\\B}\u0001Va&A~\u0018WfK\u001f~\u0004D\u0007",
         "\ru|A+4\u0001}aOH8\u001c3Fp\u00196b\"|l.<P|sP) ~NCU\u0004'lq&]5g|TCL\u0004;HvbO\u0001\u0016_Zc\u000b)!MM\"Mq\"[M+o-\u0018{NX\b\u0013!\u000fb{o\"0wDki\u0018\u0004jz\\[+\u000fKZ}i4\u0006^aa\u000fw\u001bz~_0qaM.dA\"/Yed0u7VnyYy?K`\u001a",
         "kL$\u0001%)m\u000b \u001f#W7_j&\u0003\u00069!{\u001c\u001f13\u0013%\u0013#6/=\u0017#&\u001b(/(F.*h?\r#?\u001b4\u000b/\u0002<\u001e\u0019\u001c\u0003\u0003x6.\u000e\u0014B>n-\u0018\u0014K\u001c2\u00178\u00178{\f.L;\u001b\u001c=?4\u001d\u000b\u001a\u0007\u000b)#<(4\u0000\b\u0003\u001d\u001a+\t\u001d8\u0001|h\u00149'?Cni\u000e8\u001a*gnL8\u0006Cni\u000e8\u001a*gnL8\u0006Cl8J+\u001d/n>\u0011<z",
         "\u0004&\u0012\u00149:X3\u0012\u0013\u00010A\u000bN\u0007n5W;)SkhW0EQm3@W",
         "\u00110\u0002nt=R6\f2\u0014)EcWtd\u0013Q(Tk+\u0017\t/\u0013Gp<\u0015\u000e6uu\u0000$\u0010-<}\u00036%\u0013wk\u000e#0VN.u(3\u0011rP-3\tSffvT2\u00010.\u0010\u00107\"^\u007ft\u0017\u00033}l\u001e%\b\u001e6Y\t\u0006\u001fQ\\+&\u00105W4-<\u000f\u001d\f6X\u0003\u0011!V\fe1\u0006>\u0005k\u007f6SOWf-!\u000e#U`v6i",
         "/\u0006EsR\u001c=\u0002_t<D\"\u0014^\u007fPvvW\u0000(\u0006!#\u0019\u000fw\u0003\u0018pQZg<",
         ",1y`\u0017\u0011>5cgyI!#bl\u0015{vd92I,%>f;\u0017\u001d>0`1y",
         "yUG\u0001<jzV\u0019:0(?0Gq7AN#xZ\bgN\u0000YA\u0012:OYcY0eI\u0019D}'=M0k\n\u001bDm4CY?EC2E\u0005<IW\u0005luhI)RK\\\u001c`b\u000f\\_\u001bKTQ\u0017Q\u000b`t\u0018\u001e\u0006\u0005mh-\u001fk\u0014HL;`e%[.0c\u0000\u0012YrY'P1{-\r^]m?liN\u0006jn+\u000bCD1=\u0013\u0018ZU$mt\u0002]\u0000U?yPJ]9=\u007f\u000b]:",
         ">P\u0011\u0014+[8PL\u0017J\u0001qM\u0010\u0005\u0005)\u0012>@\u0011\u0003\u0019\u0013Q1<4T\u0011Y,\u001b%^\u0017!\u000e@\b;d\u0007\u0000)q*m\u0010:\u00000!\u0000#\u000eIw#\f0#\u0002z\u001f\u0019(\u0003)*'!\\\u0017\u0016\u0011U!\b1\u0007\u0016\u000f\u001c#\u001e!\u0013;\u001a!6\u001a\u000e\n\u001b\"\u001e\u00006!4 9#,[lX\u001bx*\n&\n\u0012E8\u000e<\r|\t7\u000b,\b\u001b\u00130^]X\u0017\u0004'\u001f-\u0019D\u001a \u0007]",
         "\u00016\u0010\u00160!AjJ\u001fWu\u001b`z\u0014.o\u0003g\u0017J.s\u0010\u0006\u0003\t=zB~\u0013\no/z",
         "(\u0003$\u0016i\u0006+^:\u001f\u0007\u0002)C=Ik0y\u000fg\u001f\u0007^\u007fB#NnWx\u0000#R\u0007",
         "uDLkT'$E_wo9pO_h()\u0019GS4\u0000x \u0014\u001ba\u0010GuDLkT'$E_wo",
         ">:0\u0013Ub49l\u00117i\"7lH[[vv7\u0013\u000f\f>6c^^k$16/Fq :eH\\vuK}RX}&,gU\r\f>6c^^k$16/",
         "26}PcG?t&\u0003[@6v\"]7rb2x\u000b[Lg5(\u00029A%n{:",
         "([z\u0003-*!\\8\u00031Ct\r{\u001d*/F[:@rs\u0011\tf\u0019}- \u0012h\u001fwC([z\u0003-*!\\8\u00031C",
         "B\u0017cR(\u0015AJ}[F\u0011CWz\r*#\u0013\u001b\"WFOD\u0012w\r*MBI`j",
         "\u000fE&C>}\u0003M;M]q\u001e\u0003\t^!f\u000bmy\b`L~c$L\u0014Jvo \u007f\u001atP\u001f\u007fh0_Vh)H\u0018*L\u0014y~\fZHVzy\u001dxsd\fi\rmT\u0017\u0011U\rJp~\tq/YLT}{\u0013T\u0002U\u0003U#Iqk\u0006^?XIk\u0012c7-IR\tm\u0013m\u0002B\u00012`~T^#[lvIP@",
         "\u001f\u000bpmj`_W*d\r4\rC\u001ason\u0007^x5ji\u001d;a9g5\u0003\n!e=<d",
         "#\u0002]\u0001\u0018\u0007 \u0001\u0003:\u0014EeATk\u001b/\u000fAX\u000bK2+CZaJ.\u0005F{{\u001e\u0004s\u0006vy\b\u0006)@GJ\u0001&/aAC?S0\u0002x~#T&nlC\u001c/xWA\u0002,\"5T}\u0000\u000f\u0014'G\fF2\t1A[aL)\u0018Yf]\fYrBR_H\f3GXG)T-|=VM\u0010qP\\U\u0010\u000ex>T\u0006N\u0003q\\YD\u0015PI",
         "/R%EF(&UgEZAs\u0004$[A-AP`\u0003\u0018A\u007fUgQ\u001e#r\u0017<\u0002&z|P5\\Jxz\u000b\";",
         "\u001ce\b$Iq\u0018l\u000bp;l^.\u00150\u0003L8K\u0013\u0015BY?F(\"|66x\b3\u0003V(}F\"X1KL,tus\u001bp*r`y9\\<\u0007eUI{\u0018$\u0002S9]\u00050[h\r]O\u0014T0,F\u0011\"}7\u001b}\u000b \nV+~\u0006/\\X\u001cy\t\u0004k5\"y\u0019\u0001\\7.{\u0011MTe\f2Iv\u00001\t`w<Ff\u0003k\u0010&A3r9\u001dtVn\u001e;\u001b/A\t",
         "ztyzf\u0019ss;zzp&\"xda\u001c\u0014t999MC&e`6\u001er=kf<pztyzf\u0019ss;zzp",
         ">&osbK4<s~\u001dOc*y\"tCZ$y2p%?'$\"zI=!\u007f5\u001d",
         "_5b\u001fsr^o:\u0010\"\u001d\u0003b&\u0014,q1?aEs\u001d_?5I4m\u00007#\u0019t\u001d_4'\n+tV3e\n7\u001d\u00180&\u0011$&\u0000o`\u000fK#Wv!\u0011)\u007f^o?t",
         "b$dy\u0001Z<$xj`\\c8ci\u001aVb2\u001bz\u0002\bg8y<\u0007\u000f}]}y\u001fNe0#y\u0003]\u0004",
         "*\u0001\u0006\bTS)\u0002X3X\u0011l\\9Ryc.f#zdgpP_ZX}=S\tjYq\"@\u0004nW\u0000$@*HY@-^\r\bT\f?V,|l[}r8kvR l*k\fS-^\u0007TOL0\u0005,Jw\\?C\tO_~\u0018@\u0016k}\u0003~[W\fCD\rw\u000b}\u0000v&_fB@R1T\u0001XG\u0007@\u0006\f\nPZ,\u0004\nQG=",
         "\u000biA^=\u0011\b4_WS\u0015\n)X\u0001?'^j\u0006Vip\u000b$\t\tlIXl\\\u0019S",
         "h=<M}\u000f(afD\u001aEtw*Dv>ut)P{S+t5C\u001aE#g2N+\u0005\u007f=;)",
         "\"\u000e\u0006gW(~\u0007\u001fy2+gr\u001adN;\u001c\u0004\u0015%_-p\u0006\u0013~HJ",
         "#:)Q<L g7XRH\"z0\u000e>zu=kPb-&g4Y<\u001c=i2SR",
         "*d%\f#,)g{7/nl\u0004\u0005f!\u0010}>\u0019Q+\"#1%V7\f\u0011\u0001 {0\u001e.d(Jp\u000e\u000b\u00019{,:) :~\u0001-\u0005!~V6?\u0012`8\u000e5)\u0012i\u001aR\u000f\t\u0011\u001a}l6}=9\u001a]'\u0005\u001b)\u001cg\u0013\u0018%\u001e.T\u00189\u0005?\u001cK\u0011,>#z\b\f\b!\u001dE].=~<<Pry?X4J%3)?.MpB,)tXu{\u007fa!HJ|q!>R( x8 7",
         "..Q\r\u001b'#r\u0015L\u007f;)6NT\u0013\tx{\u0010\bO^5{E\u000f\u000f5&(^T\u007f4 5\u0010W\u00069|qQ3",
         "B_$\t\t\u001dP[>\u000egEOM?\u0005\u000bw\u001f\u0001eSg\u0019\u0019L!\u0002\u000e\u0010\u001e\u000e!\u001eg",
         "\u00011Qz\u000bG\u0013/\u0014q3\u0003\u0000$F\"VxE4@7TI\u001f?S*Ix\u0007nA/TIG2\u001b&3",
         "\ftg\u0011Q\u001eJ 4JXtPi \u000fG\u000fv\u001aN\u0018{Ee\u0000I\u0018k.Q\f1(t9\u000e>Q\tm\u0011P(\\Iq3\b e\r\u0012\u001b\u007f\u0003J\tW\ni\u001eM.s\u0018\\%5\u0014n\u001blyK\u0012\u0011;_&s\u0016A\u0018M:|3X\nG\u001c7\u0015r(D{p9w(\r{H\u0018X7m\u001dkK*\u0005H*}\u001fM\u001fO\u007f\fH\u001b\rN n\u0014\u0012\u0014PE"
      };
      M = var6;
      String[] var7 = new String[207];
      var7[1] = "java/lang/Integer";
      var7[4] = "java/lang/Boolean";
      var7[6] = "java/lang/Void";
      var7[15] = "java/lang/Double";
      var7[20] = "java/lang/Float";
      var7[31] = "java/lang/Long";
      N = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Range";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Sequential";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Targets";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Head";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Face";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Legs";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Below";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "AntiStep";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "OnlyPhased";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "IgnoreNakeds";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "IgnoreCrawl";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "Logouts";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "OnlyObby";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "AutoTrap";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "Traps your enemies with obby.";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "Single";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "Complete";
   }
}
