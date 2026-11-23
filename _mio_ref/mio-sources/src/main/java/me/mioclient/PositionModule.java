package me.mioclient;

import java.util.concurrent.TimeUnit;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPosition;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;

public class PositionModule extends MioType1768 {
   private static final int m$$ve8w3zLVG1mf2G7Oi3Q5AuYD42PpfrJgxJczhcledVCxgBxTGLGGj5O0jtPWAMC0WUzQbZLCp71RgtsZ0vE1I3nRCxjBRgJJj = 10000;
   private static FreecamModule freecam;
   private final MioType0042 m$$ru5diGa13fCvjZAvhqgxcW5b2feaqTwbEwPxgnx3omrHIvneKtJiGNMYiCljQhtKeW53tDtwuLYFW90VThiQf6QZ64mIqXs5e;
   private final MioType0042 m$$2JdKWlfTH1pwb2CgFN73eWz9pMW6D0RXybLjL3D2lAxS0XVFNvh2j6Y35KuopKvlRJDY6FbEm5LaIU8WaE1tup0wfn95Nb808;
   private final MioType0042 m$$RT6MCnsS01r7pcrKqxdwcowN66qULRK5BhwKlFBZmsaHVWHOLLETWAsaJxbZkUSfLplSAWoY8A808gvFahrOdjkB3HnFhGfoV;
   private final MioType0042 m$$CbTTF0ogGjgyRPkSv0sBeP1cmKkP2ZdV29sbOfDVa6qGcAmyC7A97yjR9sUYiULoySvu2lUOVSidp60aumyMJ4qwGr8ylNtXN;
   private final MioType0557 m$$5o3M8jIdoOccqrkGwC0DhITsC00s3WKSAhhDG5y8uhHrYP5CkTbdPo6l7P1xkkEyexZAePRXIaCxRaHAmMUz2O5dBe6c1zWr3;
   private MioType1516 m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs;
   private static int protectionSeed = 1080776137;
   private static final String[] g;
   private static final String[] h;
   private static final long[] m;
   private static final Integer[] n;
   private static final long[] q;
   private static final Long[] r;
   private static final Object[] w;
   private static final String[] x;

   public PositionModule() {
      super(recoveredText$0(), recoveredText$1());
      String var10004 = recoveredText$2();
      float var2 = 0.0F;
      Float var10005 = var2;
      float var3 = 0.0F;
      Float var10006 = var3;
      int var4 = 1120403456;
      float var5 = 100.0F;
      MioType0535 var10002 = new MioType0535(var10004, var10005, var10006, var5);
      String var7 = "k";
      MioType0535 var6 = var10002;
      MioType0535 var9 = var6.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var7);
      PositionModule var8 = this;
      this.m$$ru5diGa13fCvjZAvhqgxcW5b2feaqTwbEwPxgnx3omrHIvneKtJiGNMYiCljQhtKeW53tDtwuLYFW90VThiQf6QZ64mIqXs5e = var8.add(var9);
      var10004 = recoveredText$3();
      boolean var10 = true;
      MioType1316 var12 = new MioType1316(var10004, var10);
      PositionModule var11 = this;
      this.m$$2JdKWlfTH1pwb2CgFN73eWz9pMW6D0RXybLjL3D2lAxS0XVFNvh2j6Y35KuopKvlRJDY6FbEm5LaIU8WaE1tup0wfn95Nb808 = var11.add(var12);
      var10004 = recoveredText$4();
      boolean var13 = true;
      MioType1316 var15 = new MioType1316(var10004, var13);
      PositionModule var14 = this;
      this.m$$RT6MCnsS01r7pcrKqxdwcowN66qULRK5BhwKlFBZmsaHVWHOLLETWAsaJxbZkUSfLplSAWoY8A808gvFahrOdjkB3HnFhGfoV = var14.add(var15);
      var10004 = recoveredText$5();
      boolean var16 = false;
      MioType1316 var18 = new MioType1316(var10004, var16);
      PositionModule var17 = this;
      this.m$$CbTTF0ogGjgyRPkSv0sBeP1cmKkP2ZdV29sbOfDVa6qGcAmyC7A97yjR9sUYiULoySvu2lUOVSidp60aumyMJ4qwGr8ylNtXN = var17.add(var18);
      this.m$$5o3M8jIdoOccqrkGwC0DhITsC00s3WKSAhhDG5y8uhHrYP5CkTbdPo6l7P1xkkEyexZAePRXIaCxRaHAmMUz2O5dBe6c1zWr3 = new MioType0557();
      MioType0042 var10000 = this.m$$ru5diGa13fCvjZAvhqgxcW5b2feaqTwbEwPxgnx3omrHIvneKtJiGNMYiCljQhtKeW53tDtwuLYFW90VThiQf6QZ64mIqXs5e;
      String var10001 = recoveredText$6();
      MioEnum0731 var21 = MioEnum0731.MIN;
      String var20 = var10001;
      MioType0042 var19 = var10000;
      var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21);
      var10000 = this.m$$CbTTF0ogGjgyRPkSv0sBeP1cmKkP2ZdV29sbOfDVa6qGcAmyC7A97yjR9sUYiULoySvu2lUOVSidp60aumyMJ4qwGr8ylNtXN;
      Runnable var23 = () -> {
         MioType0530 var10000x = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
         Runnable var10001x = () -> {
            int var6x = 1993675379;
            byte var5x = 50;
            boolean var1xx = MioType1663.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var5x, var6x);
            int var8x = 1993675379;
            byte var7x = 50;
            boolean var2xx = MioType1663.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var7x, var8x);
            ClientPlayerEntity var9x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var10000xx = -((Entity)var9x).getX();
            long var10x = 4611686018427387904L;
            var10000xx *= 2.0;
            double var10001xx = Math.random();
            ClientPlayerEntity var12x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var10001xx *= ((Entity)var12x).getX();
            long var13x = 4616189618054758400L;
            int var3xx = (int)(var10000xx + var10001xx * 4.0);
            ClientPlayerEntity var15x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var10000xx = -((Entity)var15x).getZ();
            long var16x = 4611686018427387904L;
            var10000xx *= 2.0;
            var10001xx = Math.random();
            ClientPlayerEntity var18x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var10001xx *= ((Entity)var18x).getZ();
            long var19x = 4616189618054758400L;
            int var4x = (int)(var10000xx + var10001xx * 4.0);
            var3xx += 13;
            var4x -= 37;
            if (var1xx) {
               var3xx = -var3xx;
            }

            if (var2xx) {
               var4x = -var4x;
            }

            this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs = new MioType1516(var3xx, var4x);
         };
         byte var3x = 0;
         Runnable var2x = var10001x;
         MioType0530 var1x = var10000x;
         var1x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2x, var3x);
      };
      MioType0042 var22 = var10000;
      var22.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var23);
      MioType1532 var1 = new MioType1532(
         () -> {
            PositionModule var8x = this;
            label49:
            if (!var8x.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
               MioType0042 var9x = this.m$$ru5diGa13fCvjZAvhqgxcW5b2feaqTwbEwPxgnx3omrHIvneKtJiGNMYiCljQhtKeW53tDtwuLYFW90VThiQf6QZ64mIqXs5e;
               Float var10x = (Float)var9x.getValue();
               if (var10x > 0.0F) {
                  ClientPlayerEntity var11x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Vec3d var10000x = ((Entity)var11x).getEntityPos();
                  Vec3d var10001x = Vec3d.ZERO;
                  MioType0042 var12x = this.m$$ru5diGa13fCvjZAvhqgxcW5b2feaqTwbEwPxgnx3omrHIvneKtJiGNMYiCljQhtKeW53tDtwuLYFW90VThiQf6QZ64mIqXs5e;
                  Float var13x = (Float)var12x.getValue();
                  float var10002x = var13x;
                  int var14x = 1148846080;
                  double var17x = var10002x * 1000.0F;
                  Vec3d var16x = var10001x;
                  Vec3d var15x = var10000x;
                  if (!var15x.isInRange((Position)var16x, var17x)) {
                     int var20x = 1894120469;
                     PositionModule var19x = this;
                     if (var19x.m$$3CxQki7mgslBCGGFkUlnV5hcTncIUMA1lhTXzKgNt5VmpjfmAdMAaQaoMHzF0NnFhinP4BRS7SnW6KBaG2tyPqALy1hZqMCII(var20x)) {
                        break label49;
                     }
                  }
               }

               ClientWorld var26x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               RegistryKey var27x = ((World)var26x).getRegistryKey();
               Identifier var28 = var27x.getValue();
               String var103 = var28.getPath();
               String var30 = recoveredText$9();
               String var29 = var103;
               boolean var1x = var29.contains(var30);
               ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var2x = ((Entity)var31).getEntityPos();
               FreecamModule var32 = (FreecamModule)NativeBridge.module(FreecamModule.class);
               if (var32.isToggled()) {
                  GameRenderer var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
                  Camera var34 = var33.getCamera();
                  Vec3d var104 = var34.getCameraPos();
                  ClientPlayerEntity var35 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var113 = ((Entity)var35).getHeight();
                  double var41 = 0.0;
                  double var39 = var113;
                  double var37 = 0.0;
                  Vec3d var36 = var104;
                  var2x = var36.subtract(var37, var39, var41);
               }

               MioType0042 var43 = this.m$$CbTTF0ogGjgyRPkSv0sBeP1cmKkP2ZdV29sbOfDVa6qGcAmyC7A97yjR9sUYiULoySvu2lUOVSidp60aumyMJ4qwGr8ylNtXN;
               Boolean var44 = (Boolean)var43.getValue();
               if (var44 && this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs != null) {
                  int var46 = -1498914870;
                  MioType1516 var45 = this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs;
                  if (var45.m$$toUJdJgnDW8v8sRPpCqM8GloTcCbqikr7fAT5gUCwr7l4o8PIc1bXtjwTgvvB2aLelHbs0t1TbFynzp7ftPWuQC8YiVuT1cDY(var46) == 0) {
                     int var48 = -437206623;
                     MioType1516 var47 = this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs;
                     if (var47.m$$uL4sbhUoP6v5C4eXE3NGHZN85Cm8jBMAp57TFOTB5vamNnqGGoBavSkPkuQgvo8XR7D5MKfGhJvurrxiZWhyJSrMtkc0Y1fiq(var48) == 0) {
                        int var50 = 199708397;
                        MioType0042 var49 = this.m$$CbTTF0ogGjgyRPkSv0sBeP1cmKkP2ZdV29sbOfDVa6qGcAmyC7A97yjR9sUYiULoySvu2lUOVSidp60aumyMJ4qwGr8ylNtXN;
                        var49.m$$6D2cpufuyZd8bq3MdYyEeEUPfz5UkdGF1EEKNltk96gQaoz9FoZ8oKHdn0HKp2dPssoEtxkhJf9qDbBfrB3TJpYw0aJaRlY3f(var50);
                     }
                  }

                  int var52 = -1498914870;
                  MioType1516 var51 = this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs;
                  double var110 = var51.m$$toUJdJgnDW8v8sRPpCqM8GloTcCbqikr7fAT5gUCwr7l4o8PIc1bXtjwTgvvB2aLelHbs0t1TbFynzp7ftPWuQC8YiVuT1cDY(var52);
                  int var54 = -437206623;
                  MioType1516 var53 = this.m$$ZVwCZADhdwEoLU7XCiyqxVM6FM9jEgxXG1OEjAUIt4PrzNp8LY0dQBajQmZkHeVCbNeNN9leq1AsFdwOOpStVFTsBmJx9maHs;
                  double var60 = var53.m$$uL4sbhUoP6v5C4eXE3NGHZN85Cm8jBMAp57TFOTB5vamNnqGGoBavSkPkuQgvo8XR7D5MKfGhJvurrxiZWhyJSrMtkc0Y1fiq(var54);
                  double var58 = 0.0;
                  double var56 = var110;
                  Vec3d var55 = var2x;
                  var2x = var55.add(var56, var58, var60);
               }

               Vec3d var62 = var2x;
               BlockPos var3x = BlockPos.ofFloored((Position)var62);
               BlockPos var105;
               if (var1x) {
                  long var63 = 4620693217682128896L;
                  long var65 = 4607182418800017408L;
                  long var67 = 4620693217682128896L;
                  double var74 = 8.0;
                  double var72 = 1.0;
                  double var70 = 8.0;
                  Vec3d var69 = var2x;
                  Vec3d var76 = var69.multiply(var70, var72, var74);
                  var105 = BlockPos.ofFloored((Position)var76);
               } else {
                  long var77 = 4593671619917905920L;
                  long var79 = 4607182418800017408L;
                  long var81 = 4593671619917905920L;
                  double var88 = 0.125;
                  double var86 = 1.0;
                  double var84 = 0.125;
                  Vec3d var83 = var2x;
                  Vec3d var90 = var83.multiply(var84, var86, var88);
                  var105 = BlockPos.ofFloored((Position)var90);
               }

               BlockPos var4x = var105;
               int var92 = -1319365028;
               PositionModule var91 = this;
               var103 = var91.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var92);
               Formatting var93 = Formatting.WHITE;
               String var5x = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var93))
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var103)
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$10());
               BlockPos var94 = var3x;
               int var107 = ((Vec3i)var94).getX();
               BlockPos var95 = var3x;
               int var111 = ((Vec3i)var95).getY();
               BlockPos var96 = var3x;
               String var6x = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(((Vec3i)var96).getZ())
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var111)
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var107)
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$11());
               BlockPos var97 = var4x;
               int var108 = ((Vec3i)var97).getX();
               BlockPos var98 = var4x;
               String var7x = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(((Vec3i)var98).getZ())
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var108)
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$12());
               MioType0042 var99 = this.m$$2JdKWlfTH1pwb2CgFN73eWz9pMW6D0RXybLjL3D2lAxS0XVFNvh2j6Y35KuopKvlRJDY6FbEm5LaIU8WaE1tup0wfn95Nb808;
               Boolean var100 = (Boolean)var99.getValue();
               if (var100) {
                  int var101 = 839718121;
                  if (MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var101)
                     != MioEnum1200.THE_END) {
                     var6x = new MioType1511()
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7x)
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6x)
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$10());
                  }
               }

               String var102 = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6x)
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5x)
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$10());
               return Text.literal(var102);
            }

            String var109 = recoveredText$8();
            Object[] var112 = new Object[2];
            int var22x = -1319365028;
            PositionModule var21x = this;
            var112[0] = var21x.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var22x);
            var112[1] = Formatting.WHITE;
            Object[] var24x = var112;
            String var23x = var109;
            String var25x = var23x.formatted(var24x);
            return Text.literal(var25x);
         },
         ((java.util.function.Supplier<java.lang.Boolean>) (() -> {
            boolean var0 = true;
            return var0;
         }))
      );
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(new MioType0983(this, var1));
      this.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(-485518890)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1753.BOTTOM_LEFT);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      PositionModule var5 = this;
      if (!var5.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioType1552.MioType1554 var6 = var1;
         if (var6.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket var2
            )
          {
            PlayerPositionLookS2CPacket var7 = var2;
            EntityPosition var8 = var7.change();
            Vec3d var10000 = var8.position();
            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var11 = ((Entity)var9).getEntityPos();
            Vec3d var10 = var10000;
            double var16 = var10.squaredDistanceTo(var11);
            long var12 = 4666723172467343360L;
            if (var16 >= 10000.0) {
               int var15 = -1036018400;
               MioType0557 var14 = this.m$$5o3M8jIdoOccqrkGwC0DhITsC00s3WKSAhhDG5y8uhHrYP5CkTbdPo6l7P1xkkEyexZAePRXIaCxRaHAmMUz2O5dBe6c1zWr3;
               var14.reset(var15);
            }
         }
      }
   }

   private boolean m$$3CxQki7mgslBCGGFkUlnV5hcTncIUMA1lhTXzKgNt5VmpjfmAdMAaQaoMHzF0NnFhinP4BRS7SnW6KBaG2tyPqALy1hZqMCII(int var1) {
      int var2 = ((185092412 + (protectionSeed - var1) >>> 6 | 185092412 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age
         >= (Integer.reverseBytes(var2) ^ protectionSeed)) {
         long var3 = 4617315517961601024L;
         TimeUnit var8 = TimeUnit.SECONDS;
         double var6 = 5.0;
         MioType0557 var5 = this.m$$5o3M8jIdoOccqrkGwC0DhITsC00s3WKSAhhDG5y8uhHrYP5CkTbdPo6l7P1xkkEyexZAePRXIaCxRaHAmMUz2O5dBe6c1zWr3;
         if (var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var8)) {
            return false;
         }
      }

      return true;
   }

   private String m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(int var1) {
      MioType0042 var2 = this.m$$RT6MCnsS01r7pcrKqxdwcowN66qULRK5BhwKlFBZmsaHVWHOLLETWAsaJxbZkUSfLplSAWoY8A808gvFahrOdjkB3HnFhGfoV;
      Boolean var3 = (Boolean)var2.getValue();
      return !var3 ? "" : recoveredText$7();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "4y\"A\u0097p\u00ae\u00a2Zi%\u00b7",
         "\u0089D0 \u000e\u0005i",
         "\u0095D\u009bc\u001aA\u00d6\u0002",
         "Mh",
         "\u001b6<\u00ee\u007fu\u0099\u0084\u00f5",
         "\u00d01?'\u00e6L\u00d1",
         "M\u00fd\u00a0\u00ed",
         "Dm_\ft\u0096",
         "\u00d51I\u0087\u00b6\u00e7",
         "=\u0096",
         "{\u00e9\u000f\u00cd\u0007\u00ecf\u00b8\u001b?\u00ea",
         "\u001e\u0011*\u00c5",
         "\u00e7\u0095\u00c3\u00e8\u00d8\u00cf",
         "\u007f\\\n\u00a3"
      };
      g = var0;
      String[] var1 = new String[14];
      h = var1;
      long[] var2 = new long[]{
         -6983021739434021495L,
         3721066262519832581L,
         5700088541266175052L,
         -6027197243339249535L,
         3379230214742892645L,
         85633222578195596L,
         323587962311944726L,
         -3659319046000282395L,
         -4122576005759361314L,
         -6448274225311892674L,
         -1970941010334226704L,
         193038124977762930L,
         2769044566275223214L,
         4928188930802009091L,
         1793604867358489254L,
         7514645456067629990L,
         -8471213417513449549L,
         -1262039291177738035L,
         6912480279787593817L,
         3933892634515920309L,
         -7152020665318255411L,
         2534346884260350087L,
         -8587910399890226849L,
         -7300621481180685768L,
         -14429329475660810L,
         -1758654659780562376L,
         7336079175114019294L,
         5996918554126942797L,
         -3242212659239150388L,
         -7606324914284184890L,
         5296504782133112347L,
         4554839965645454851L,
         5283355431529548673L,
         -6372586488907536757L,
         -1463972328290443007L,
         -6949666387136797180L,
         -3341922610476980397L,
         1558035786203138642L,
         -8569356166977194357L,
         5107427732552090074L,
         6252336378002996747L,
         -5603823561847623768L,
         3847097601698754328L,
         -3527224587247019616L,
         -4161295352354627587L,
         1973226110733695256L,
         1863578458862712454L,
         -3800549009714505248L,
         5141608862379202128L,
         3352611712025499601L,
         -3181797425279012215L,
         -8034980257222247213L,
         2925497060528884376L,
         -6773215988059866420L
      };
      m = var2;
      Integer[] var3 = new Integer[54];
      n = var3;
      long[] var4 = new long[]{
         7824561880795273766L,
         2648314971859988665L,
         523754474254411876L,
         1986480936587554489L,
         6705998557946251200L,
         7468474858056251050L,
         -3457759072901174179L,
         7672786455492236979L,
         7057977071584765089L,
         5119425103538801267L,
         7186910499945688897L,
         2631789468364638475L,
         1878564266806722631L,
         7382770900320742419L,
         1240161951784774919L,
         7090585287834982373L,
         5169229673366151657L,
         8695542501441311824L,
         4611559959909118727L,
         2557978111590637739L,
         6475680058339559974L,
         2089990384203307647L,
         5226361377751449023L
      };
      q = var4;
      Long[] var5 = new Long[23];
      r = var5;
      Object[] var6 = new Object[]{
         "}!\u0015eT\rs(RmS\u0016>)\u001f,JSX\u0001Ugk\u0005v\u001doJ\f\u000bh-akv2~\u0013\u0002OUPW-r@\u0005\u0003@\fp0Q4W'r\u007fQ\u000ej)mAr\u000fb|J:^[B<WR[1h%XF\u000e\n'}jjm\nW\u0015Z^G\u0014Y\u001cCA_2[\u000eWr~ f\f\tpZ",
         int.class,
         boolean.class,
         "^\u0007?\u0003\f\u001aU\b.Lo\u0017@\u000e",
         double.class,
         "&y\r|-%&y\u001a !*<2\u001a>!?;CNfv",
         "('Z\tvj#(KF\u001ci7$@\r",
         long.class,
         "==CH\u0004Q==T\u0014\b^'vT\n\bK \u0007\u0005RZ",
         " 0[\u001e\u001f| 0LB\u0013s:{L\\\u0013f=\n\u001e\u0000C-|",
         "1j 2]%1j7nQ*+!7pQ?,Pf+\u0000t",
         "SA+3%\"]Hl;\"9\u0010I!z#\t\bj7(\u001c$q\u0016U9\u0007\u0018DIf\u0011?\u001bZF_n\tu\\bPm\u001d\u0019\u0006tB?' DMM\u0007\b\u0006pUJk\b\u0006p^2:(z\u000f\u0016G\u000bt)r`j?6\u001axmig<|DQo:\u001e\u0002r^G\b8%sC0\u0004\b\u0019\u0007WV+\u001a",
         "p\u0013p{y:~\u001a7s~!3\u001bz2c:J\u0017)ssm,\u001e(AFbs&\nbe\u0014_F:og\u0019%\u0004-`|0t>ofyfQ4\ttY;,O8%!\u001ft\u0005\u000eWG9N\u000f\u0004e`\u0007s\u0014\u0013q}4DGm.Hb+8\u0018'HdD\u0007\u000bZj'u;+be\u0001)\u0014lp(",
         "/\u001bo*&\t/\u001bxv*\u00065Pxh*\u00132!)1rV",
         "(V\u001dX\u0010\u0000&_ZP\u0017\u001bk^\u0017\u001137\btaq-\"$zWbM\u00183gFo#\u001cqbVbA>\u0011TyB2\u001a'CD\u0004!\u0019&@DlK,-\u0001us\u000f.#Ktt\n\t\u0004D\u0005\u0003;-\u001czGGJW1yj\\\u0018&\u000effq; \u0001jr[,\u0005\u000fWD`O,\u0001\u0001\u0001E7",
         void.class,
         "toZ8\u0001\u0011\u007f`Kwm\u0012qbI8A",
         "FC\u0012o2\u0005HJUg5\u001e\u0005K\u0018&\u001e)\\cYn\u0010\\dKy17-DBmd\u0015R\u001daXi\";Y\u0011Kvn\u0004IUTT\u0012/e@ZE\u0019%i\u0011Ih\u0019%sb[h:9XGhE\u001a=nQU:\u0016#zDWC\u0011]\u0019ATTm3_vvn<\f\u001fs\u000bO\u0017\u000f\u007f\u001fyO\u001a",
         "8zP\u0018\u0016,6s\u0017\u0010\u00117{rZQ65\u0017xF?\u0007\u0004 S09H\u0013\u0019p*:\u0010\u00014m\u0015?\tt7WF40\u0006-V.\u0013(\u000emPH\u00138{\u0002n&?O3\u0013K+\u000f\u0016\u0019bt\u001c\u0000*q8]\n9*\f&/\u0015\u00018\u001a\u0018-\u0015>\u0018\"\fr\u0013!.\u0010:SG8\u001d7;)\u001cM2",
         "x1\u0016Vk#s>\u0007\u0019\u0017:|>\u0001U)*",
         "yP~=3\u0016gXdr~\f}R}.o\u0006}E&\bt\u000evdf5i",
         "Xrn|wdS}\u007f3\u0010fFv\u007fx+",
         "&Qw[I-&Q`\u0007E\"<\u001a`\u0019E7;k1F\u0017|",
         "\u0019LUO]\u0003\u0019LB\u0013Q\f\u0003\u0007B\rQ\u0019\u0004v\u0017R\b",
         "P#YaV\u001fP#N=Z\u0010JhN#Z\u0005M\u0019\u0018|\tG",
         "}\u007f)Fv\u001dvp8\t\u000b\u0005ew1@",
         "\u000f8\u0006v\nz\u00047\u00179kt\u000f<\u0013c",
         "\u0004+j\u0006he\u0004+}Zdj\u001e`}Dd\u007f\u0019\u0011,\u001d3=",
         "J\u0019H$RsJ\u0019_x^|PR_f^iW#\t8\n*",
         "'XN\u0007)\t,W_HA\t\"XL",
         float.class,
         "R\u0014q\u000f\u001d]\\\u001d6\u0007\u001aF\u0011\u001c{F5b\f@\u001d$\u001cPmI\u0011'DQQ&&\n\u001a\u0001JH+.#Qs\u001d=0\u0010^\n\u0019\u0014T\u000e|Q\u001d;\u001a@f|\u001e=\u0010A\u0004t\u001e'\u0006\u001aYw<\u00110\u001aG\u0007D.\u0005>\u0007\\:h2A\u0002N\"h(7B\u000700#&Ag\u00052!\u0011\u0006\b\u001dg4,",
         "v/n0\u00025x&)8\u0005.5'dy\u0018iY%-i\u00074_x\u0003?3\u0012z\r1>\u0011\u001ds-*h\u00070,\u001f\u00070\u001f\"\u007f%8\u0015$ir>r*95|-\u0019+2=x\u0002x\r\t\u0016}\u0003\u00168\u0005b\u007f?/\u0010\"\u000eOr\u000fe%\u001eS\u00052\u0010\f\u001e\"0\u001a>>2T&\u0016%SoO\u0012\f\t,",
         "uDU'Q\u0003uDB{]\fo\u000fBe]\u0019h~\u00130\nZ",
         "z\u000e@\u001d?Bt\u0007\u0007\u00158Y9\u0006JTfzY1\u001a*eLR\u0001W\u0007e\u0014%Y\u0006\u001b\u001aW}\u001b:>\u0000B$.&7\u001e]e\f\u001d>%Dn&\"\u0013?`M\u001b\u0005\u0005\fC/\u0003^\u0003bES\u0007\\!7xc?(D\u0017FX\b\n\u0000\u0010\u001fM865\u000e}^3W6\u001ffXSX\u0017'Uz\u0004\t92",
         "@lDM^8Ne\u0003EY#\u0003dN\u0004m2XF8dM/a=\u0013wa\u001dH?;ET\u0010Z_\u0013vr\u0001D1]\u0016[o`f!Q\u0001;ja\u0013cr\u0005T}\u0001iM?aD\u0002ku\u0012_K\u0000\u0015z>A]2PT\u0005w10DN\u0015\u001fp]O\u00039hP\u001cgT\u001fAZ S\u0004o`G\u0002v]",
         "5\u0012bS\u0015?>\u001ds\u001cx;>\u0001GWJ&:\u001dwW",
         "xYU\u0002OVxYB^CYb\u0012B@CLec\u0015\u001d\u001a\u000b",
         "J5]@\\vJ5J\u001cPyP~J\u0002PlW\u000f\u001b]\u0006+",
         "6#z\u0019\u0005\nC\u0003q\u0016\u0014E\"\rz\u001d\u0010\u001fV",
         "W>\u0013,\t\u0005W>\u0004p\u0005\nMu\u0004n\u0005\u001fJ\u0004P7S",
         "Tk!\u0016\t'Zbf\u001e\u000e<\u0017c+_\u000b#~=>\u000e*'\u000ba=\b)$]Ga\u0017\u000e.taB.(\u001c\u0001bD3X\u000eNo^0\f\u000b\u0001~GM+$CGE8\"#tH|B49L}A\u001d&!_8f\u00117\u0012\u000fxb\r\u0017&AgN\u0016\u0011&c\u007fa33\u0006[:~\u0002\u0013\u001fkfn('",
         "<q! H\u00152xf(O\u000e\u007fy+iF\u000b7vD{WM&]@,R\r\u0005n?)c\u0019\u0017S>$F\u0016\u0014wg\u0015g\u000eb B\u000eY\u0013\u001bd\u007f\bW+fQf#N\">[k)f\t7%A\u0007E0eqk\u001fW7\u001fF=\bc?\u0004zK?M97NGu{\u001b$m; JN9E]}F",
         "r\u0003A<#G|\n\u00064$\\1\u000bKu\u001a|UW\u00012}RU\t\u001d3xej\u001c\u001c(;Y}\n]gseX3+\u0018\u001fyM!+\u0018\u0002j-T^\u001b\u0013y,\u0005Wi\u001cKk\u00076<<lv3X\u0015{\u001bZ\u0000\u0019e\u0003\u001c&\b\rh<\u0011\\S*!\u000er+R*\b\u001f}f,<c\u0003|)0\u0017&\u0018",
         "\u001dt\u0017/0_\u0013}P'7D^|\u001df\u0010J\brH))s\u001cs\u0001\u00187\\\u0006%S\b\tC$Ir;i\u0004\u0006R\u007f%\u0014[\u0011S_/8\\\u001f^T*`\u0001\u0002@`+o\b*p_\u0017*]7g^43S\u0014xL!2\u0006EEl\u001b`}(p^37A\u001aYop\u0013v* i\u00064u\u0013BX\u001b>",
         "\r#ND|I]s\u000fLFF\\c\u0014\u0013*t\u000e$MDw#\fa\u0006LxR\u0000|\u0018\u0018F",
         "\u001clV\u0005\u001clOj]\u0012-6\u001fzV\u000fA\u0004K>\fV\u0015SK7\tQ\u0015.\u001f\u007fF\u0001-",
         "P\u0002Z[\u0013k\fY\u000bW|=YWk\u0001C.O\u000b\f\\\u001ckD;\fY\u0006.\u0005\\Q\u0006C%5",
         "R\"\t4z%\rr@1B.Pd\u0011/.\u001c\u0007'@xyKRf\u000e*}:S\u007f\u0003sB",
         "\u00027nF\u007f2\f,:H\u00057\u000b2w\u0015B'b71\b`u\u001a;p\u0015zI\u00027nF\u007f2\f,:H\u0005",
         "=\fJ4\r!=Q_6s&8\u0014d/\u000f<\u0002\u000f`*\u0014.\"h\u0017\u007fL~f\u0015C7\u0003.^\f\u0010$\b(&\u000b\u00117BG",
         "i3j\u0004:\u0005b$\u0001\u0011oX;4~\u00112&D\u0002n\f\u0001\u0005Zf]/\u0004\u00171i@Ky:N\tm.z:f\u0006C\u001b\u0011\rJfs+\u0005\tN'L(;8m8L: \u00161#8\u000b?\u001e? \u007f+>;86]6\u0007\u0005P\u001d~92N\u007f\u0004{\u0004%&j99$\u0012\u0014_)@I\u000e;=X8E|M8%l\r3\u001d\u0000a0KzL}5x\u0004*t9*`\u0019~\u001d0$1HC",
         "q?~^;=\u007foxLDV^xCa%ouc/jy=d@Mt{]CgvK!<'@uB5<C@(P\r_k^B\r;]SM{[9`X>x\f\niTg]J\b~CoOl\u001c\u007fEP#z\u0000aZ?pJ6j&Cum\u0014Bt9Ck\u0004oPGb\t\u0004tzLR0ymgjsZ:=h\u007f\u0012\tu;#8o]=ts\u0000",
         "d\u0017f*X<h\nx~f(4\u0015tu\n\u001a`Q/+fv3\u000b(m\u0006=6\nu\u0012]';Ukr\u0016\":\b\u0014)\f/e\u0016tb\t.8i)l\u0014ug\u0018%q\n!Y",
         "6BB\u001aL\u0013bCDG!\feDTEDv7HZ\u001e^\u0016|M[C!",
         "\u0001c?1}\u0017\u0016\"6%LBH2#=\u0011e\b\\0<\u0000xT`o!\u0016\u007f\u001cU&\u001f|h\u0000y\u00031\u0007M\u001d\u007f< sI-Bb5\u0011l\u001bd`>p@TF\u001e1uM4b=%\u0010H\u001a`\u0015`%c\tz\u001f07\u001f\u0018'\u00030\u0002V\u0002l'e\"[<A\"\u0003\u0007\u00175\u007f\u0001'\u0010\u001e\u000fR\u000eZu\u0016['g'!^\u0014w_c}\u0018]&\"75W\r\u001e",
         "l5~7J*m8;6u3psI1+m5?htLk38`+:\u0017&<E9'2\u0000\u001df\u0005+5\u00045f\u0017D...e\u0019/od!F6El5\u001bn\u000b,=db>&2\u0012\u0005\u001cm\r\t\u000f5\u0005N7D\u000e\u0017ge\u000e\u000f\u0011?<x#\u0013\u001b\u00045Os\r\u0018.:^-\u0014o.\u000eHIDk#84q\t5<6\u0004",
         "\u0011\u0011\u001c\tcm\u000fDHK\u0006a\u001a\u0002\u0011VjSNDA\n<\u0004\u0017\u001f\u0015\u000f|\u007f\u0019\u0004A\u0001\u0006",
         "ouY[9+j|\u0003ZU-ke\u000f\u0016Un7![R(:\u007fn\u000bj<)ko\u000fQ<6o%b",
         "F'C&on\u0015!H1^4E1C,2\u0006\u0011u\u0019ubQ\u0011|\u001crf,E4S\"^",
         "!.\u0017h\u000b'|qRc;/+m3{_=+\u0011\f)K%zi\u0000hV?F",
         "\u0012/\u0011/T\bC0\u0017.m\t\u0011-\u0013y*\u0019xp\u001cu\u0000J\u0011y\u0012$Qw\u0012/\u0011/T\bC0\u0017.m",
         "%`\u001c@k\f)}\u0002\u0014U\u0018ub\u000e\u001f9*!.^@h}#t\fD*\u001dhq\r\u0019UFr|R\u00075\rw}\u000fxn\u0017z\"\u0011\u0018%\u0012{\u007fnE+\u000f  \u001fI6\u0011t\u001e",
         "\u001b_`S!6\u001fLz\u0012MlP\u000eZ\u000f?D2hc'\u000ep oY\u0016.n\u0010[`7\u0012`0y`6&R\u0000Am\u0011uN%\u001cP\u0010\fh\u001b\u0018X.*y\f\u0013h\u0011\u000fF\u0019@k$(I:|y\f\u0007v\rE]/\u001fB\u0013Pc\u000e\tcA\u001as\u0007#F@YF\u0004\u0017w\u0003D2)t{?bpht8C\u001b:\u0015 p\fK\u0002\b,mBXy\u000679L\"",
         "ZKG\u0000[*Z\u0016R\u0002%\"]HJ\u0006{%]RNzArSTL\u0002Fs@\u001e#",
         "^5JP *\u0018 R\u0018Z|\u0007:[=a.\\o#W$eXaR[9{\f_",
         "^`^t+\r\u0003?\u001b\u007f\u001b\u000f\u0015sxNJ\u0001kbBR}\u000bY<Mnz\u0017w\u000e}kW\u0010e1\u0018cfPu\u0014}rW\fA6\\qR!V\u001a]5z\u0016D\r\u001cs\"\u0015R\r\u0015Q~/r\u000ef6@\u0016\u0006\"EQq\u0007~\u0004UWK3c:bex8B\u001aCWg1W!_1$,s>a\u000e{\u000b]a^uu\u0010\to$rjP[aAe`QF_C1a\u0010\t8\u001en$\u001b9",
         "\u007fQT\u0006\u0016\u001czX\u000e\u0007z\u0005:\u00163w+\u000bD\u0007\tk\u001c\u0001vY\u0006W\u001b\u001dXk6R6\u001aJTSZ\u0007ZZq6K6\u0006nS\u0017H3+y\u007f\u0016\f\u001b\u001ckhWJC\u001f}h^h\u001f%]k-\u000f!\u001c)G\u000eh\u0010\rQa\u001en*9L_)\\\u00192m\u007f\bn\u0006;xD\u0014\bE&\\[*7A\nt\u0006\u0010W\n\u000fu[oZKQ.\u0007\u0005\\\u0019\u001cq:VE\u001b\r+S_KJ\\\u0016",
         "2\n\u0010q\u001c\u001b<\u0011D\u007ff\u000e5\u0011\u0011&\u001a\u001c?\u0007t5[\u0007(Z\t$W_ik\u0014.\u0002^(\u0010\u001a5VPR",
         "\u001e\u0015\bt\u0001YM\u0013\u0003c0\u0003\u001d\u0003\b~\\1IGR'\u000bfINW \b\u001b\u001d\u0006\u0018p0",
         ",T\"\u001c={5[5G[s:C'K7An\u000e{\u0015k\u0016/D~Gbm-\u0001w@[",
         ";\\+@\u001fE`I2\u0002f\u001e`A%:\u0007\u0006|{-<\u0001\u0007mC'p[\u0013zM+\u001a\u0018CuXJK\f\u0018;X*\u0000\t\u0019f'",
         "c\u0005\u0003Nt\u001a3UBFN\u00152EY\u0019\"'e\u0002\u0002DwpdS[B1\u0010/VZ\u001fN",
         "\u0011\u0013j.e5LL/%U7Z\u0000j%2.:tU&\u0017\n\fqV\noo/vo=\u000b#/@o\u0015\n=\u001c@L\u0016+n\u001afq\u001d\u001f\u0002\rL+\u0005-9\u0019b\u007f0),4Lu-h(0P-o(h\nt*\u000b-\u001f\u000eW*\u001b\u0011)\u001cPu9;\u00182EMn\u0010\u0003K\u0013}/8<\u0007aBT9<\b\u0012.)4(\u0018S\u0010=+?\u0007A+=4;M,",
         "Gk\u000b{\t\u0014\u0015>\u0007a3\nH,[m_8\u0019k\u00075\u000boE1_4I\u0014K*\u000b:3\rC;Ah\n\u0005U7I\n",
         ")\u007f\nk\u0014'u$[g{y7\u001a\\9\u0014|!*;o\ty!{Rf\u0007(pF",
         "-36![!xi)\" #jx\u0014\u001fq-\u0014i.\u0003F'&7!?A;\b\u0005\u0011:l<\u001a:t2]|\n\u001f\u0011#l >=0 i\r)\u00111dA:;\u0006p\"\u00199-\u0006y\u0000E\u0003\r\u0005\ng{:y))\u0000J+\u0001\u000f9\u0006p\u001f\u001c1\u000e4C\u0014=\u0011/\u0006\\\u001d(*3`\u001f\u0000\f5\r_L(8jv\"A<(+Hf\u0011y\u007fl52Y6/T!!M7+o!>I}F",
         "<mHv\u0010@0pV\".TloZ)Bf8+\u0000u.\nkq\u00061NAnp[N\u0015[c/E.^^br:uDS=lZ>AR`\u0013\u00070\\\t?b\u000b-B]\u0001",
         "$J.R\bl$\u0017;Pvt.J7E1dGJtB\re?MuQG\n$J.R\bl$\u0017;Pv",
         "mU4R\u0004Z2\u00053XvRn\u0015&\u0012\rEI\u001a7\u0005\r(:ZtQNUn\u0012;\u0001v\u00112TrP\u000bEz\u001b\"h",
         "\u0010:.CYnMekHil[)juSb\u000fx:D\u0018[\u001b5>@RL\u001bT%t\u0004D*]:KTT\u0014i\u001bwPD:F\u0012]\u0015jF;;`\u0000n\u00054\u001a^;9\u0010F\u0014U\u000f17F,\u0003\u0005Q\f~3t\u0015y\u0014e\u0016WXp;o\u001eW\u0013CLY\u0016A8vOl\u0016P3m&>:9P8H<lD\u0004p\u0007lTP\u0017d\u0006hoP\b`L\u0005",
         "CL/!KbMW{/1rDK7vP\u007fX-3#\u000b&[_9&[r#\u00149~\\$J\u001d7/\r\u0019",
         "\u0018RR /\u001aIMT!\u0016\u000f\u0015SIv\u007f\u0003,]If{eKFLv+\fBH\u001d'\u0016",
         "!v8;j\u0018%e\"z\u0006Bj'aKv~%jeei\\\"A\u0011OIi%V>fX\u001a&`\u0006fmf\u001bN\u00139bG\u001a[(Cia:6\u0004e~E(n\u0013lCn/R3gCg4EbF`i&j<X:m\u001cPe[`xxH\u0010iI\u001d:z\u0002yOc72:R\u007fb\rJ\u001b\u0000?\u0016y2b}k^6bZ9tF+630z\u0017z\u000b",
         "Y\u0016>8M\u0013\u0002\u0011jo.B\u0001\u0010#\t\u0015\u0013\\E[`D@\\\u000ff&QX\u0014u",
         "F\u0011 #r\u0018G\b-zM\fD\u0013?&!>\u0013^f~riO\u00002y(\u0000QUf;M",
         "roEs5\u000fp*Lt\f\u0011gh\u001c\u007f`#5-E%2t7j\u000e 2\u0005;w\u0010t\f",
         "]}AT@\u0007\u0005}NBx\tN(if\b\u0000XJYBD\u001c\u001f{r~2\u001e\u0019Ku^ /\u0000ArpH=\t<\u001b{\u0016\b$4\u001b[3\u0013!~Ki\u00144%\\vq\u001b(Y`\u0016F\"S\u0018MI|\u0003*\u0018=u\u007f\b\u0005\u0002AW\u0003H'%En\u00031=09\u0015k\u0003/\u00069BP2\u0002=<o;A\u001e\u0003i\u0016RH\u0010R8+",
         ",7aM\u001cn|g E&a}w;\u001aJS)4eM\u001c\u0004t51\u0006I|s4\"L&",
         "Adn*UD\u0012be=d\u001eBrn \b,\u0013?0|T{Vk0v[\u0007]i5;d\u0015Encv[FCetG",
         "wn\u0016\u00063S'>W\u000e\t\\&.LQenqi\u0017\u000f69p8N\nvY;=OW\t",
         "z\u000e['B?z\u0012\r&2e+Y_@|\\k\u0019y!]_N\u0015y+\u0002BB,mFpI`\u0010PbVqh<\u0000SMX?\u0005nEUC`/\fk\u000bz}Kzph\u007fD\u001eKgT:c*Nd\u000bbU$\b{\u000bqM\r{Qp;g\u000e\u007farKZ\r}FmC7Nh!Y}=8y\u001aRacKJa\\z7E0gIk:\u0005\u000fgU=;u",
         "\u0016h\u000f\f4%\u001au\u0011X\n1Fj\u001dSf\u0003\u0012.G\t\niUdE\n{eHz\u001141>I*\u0002Tz;Hw}",
         "\u0007I1eL<\u0013\u0019cqs;P\u0004,O\t\"\u0010scy\u001f\u000f\u0006M\bS\u0012d<l7jH. \u0010\u000bTH2\u0012p\nK0\u001c\u0018V\u0012{9\f.V6i/\u001c7T:k9`<SjL>3Fq)v\u000e4\fsii,#=AjK5=\u0017D\u001adIn\u001aY\f31\u0007.c?A>\u001a'z\u0012\u000bJoC\u0011kv\u001e'\fASw\u0013&D\u001503\r#G(",
         "TNj\u0003bwXStW\\c\u0004Lx\\0QS\f(\u0003f\u0006\u0010U&\ncz\u001bW#G\\=\u0003R$D<v\u0006Sy;et\b]%RlzY\f\u0018",
         "YU\u00190]XN\u0014\u0010$l\r\u0010\u0004\u0004\u001fP\u0013VH$<4VB\u00152g\u00018q\u0013?\u0014,:z\u0018D\u0010\tX^b<\u0012\u0014U\u0003t7\u001c0\"\u0001V\u0010>*\u000eEg6<&\u0001Bs\u001a\u0003\u000f\u0015eG\u0007<\\8f\u00175f)+Rg\u0019\u0019\u0012\u0015FR\t:>7\\Y;\u0000\u0016-@K\u0012c=QRI\u0000[UY\u0003\u0011A&\u0001\u0011LAyb]W\u0005\u0010\u00046\u0015\u0018U("
      };
      w = var6;
      String[] var7 = new String[96];
      var7[1] = "java/lang/Integer";
      var7[2] = "java/lang/Boolean";
      var7[4] = "java/lang/Double";
      var7[7] = "java/lang/Long";
      var7[15] = "java/lang/Void";
      var7[30] = "java/lang/Float";
      x = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Position";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "coordinates";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "SafeRange";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Nether";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Prefix";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Fake";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "None";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "XYZ ";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "%s%sREDACTED";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "nether";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "\u0001\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "\u0001, \u0001, \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return " (\u0001, \u0001)";
   }
}
