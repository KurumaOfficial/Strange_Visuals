package me.mioclient;

import java.awt.Color;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

final class MioType0672 implements MioContract1416 {
   private static AutoMaceModule m$$fyzh13I58r4YeB1aIuE7Xx7wzapUESUFi9iGo2vT6ll8zdGUufyNlaUrS8QpfmeP50ONmovRXo3lDZPsWr08jdtQVKoRQyauw;
   private final AuraModule m$$PV5BSn1rmsbM1Ebn0Aoraaqnj1y7icUkw1nMHl4ybgRvev8bUDEbfqtwzVFKxNPMAsblhBIp2he486GcQGpMrnX0FwzrCXtmR;
   private final MioType1456 m$$3848aBpD4eqL1u1C9xV8XPyjvJef81GYP8otZXiXTFEK709xbrnRlNXswk6ZlQRoMWliFc8pFjcAqdi9fztsZ4OTQaReMkT0l = new MioType1456();
   private Box m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO;
   private static int protectionSeed = 1138418906;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   MioType0672(AuraModule var1) {
      this.m$$PV5BSn1rmsbM1Ebn0Aoraaqnj1y7icUkw1nMHl4ybgRvev8bUDEbfqtwzVFKxNPMAsblhBIp2he486GcQGpMrnX0FwzrCXtmR = var1;
   }

   @MioContract0703
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      MioType0042 var2 = this.m$$PV5BSn1rmsbM1Ebn0Aoraaqnj1y7icUkw1nMHl4ybgRvev8bUDEbfqtwzVFKxNPMAsblhBIp2he486GcQGpMrnX0FwzrCXtmR.m$$7gkKiO2E5ONjuTalW5RGFhl16bmmdmWRgakEorvMPQX9cTuzp4vXtUiUdEfpaLOozWQsFJUvOzjbEztDc0xiGv4GMOwMVnmTs;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         int var5 = 882307436;
         MioType0672 var4 = this;
         Entity var10001 = var4.m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY(var5);
         int var8 = 720194283;
         Entity var7 = var10001;
         MioType0672 var6 = this;
         var6.m$$On5texqjZTmJqDi3my5D0B5FX8ZnGVoxsSCP6VOg3iJqsAkkNcClfSzTw6sAmStNgW7bJ1V8BZmy6lGMGxqsUzg66ESbFg13N(var7, var8);
         MioType1208.MioType1212 var10 = var1;
         MioType0672 var9 = this;
         var9.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10);
      }
   }

   public void m$$On5texqjZTmJqDi3my5D0B5FX8ZnGVoxsSCP6VOg3iJqsAkkNcClfSzTw6sAmStNgW7bJ1V8BZmy6lGMGxqsUzg66ESbFg13N(Entity var1, int var2) {
      if (var1 == null) {
         long var6 = 250L;
         float var5 = 0.0F;
         MioType1456 var4 = this.m$$3848aBpD4eqL1u1C9xV8XPyjvJef81GYP8otZXiXTFEK709xbrnRlNXswk6ZlQRoMWliFc8pFjcAqdi9fztsZ4OTQaReMkT0l;
         var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6);
      } else {
         if (var1 instanceof LivingEntity var3 && var3.maxHurtTime == var3.hurtTime) {
            MioType1456 var19 = this.m$$3848aBpD4eqL1u1C9xV8XPyjvJef81GYP8otZXiXTFEK709xbrnRlNXswk6ZlQRoMWliFc8pFjcAqdi9fztsZ4OTQaReMkT0l;
            int var8 = (796031472 ^ var2 >>> 4) - -258708332 ^ protectionSeed & var2;
            float var20 = Float.intBitsToFloat(var8);
            int var11 = (int)(235432349L ^ var2 >>> 8);
            float var10 = var20;
            MioType1456 var9 = var19;
            var9.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var10, var11);
         } else {
            MioType1456 var10000 = this.m$$3848aBpD4eqL1u1C9xV8XPyjvJef81GYP8otZXiXTFEK709xbrnRlNXswk6ZlQRoMWliFc8pFjcAqdi9fztsZ4OTQaReMkT0l;
            int var12 = (754088432 ^ var2 >>> 4) - -258708332 ^ protectionSeed & var2;
            float var10001 = Float.intBitsToFloat(var12);
            long var15 = 250L;
            float var14 = var10001;
            MioType1456 var13 = var10000;
            var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15);
         }

         float var18 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
         Entity var17 = var1;
         this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var17, var18
         );
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1208 var1) {
      int var6 = -87863182;
      MioType1456 var5 = this.m$$3848aBpD4eqL1u1C9xV8XPyjvJef81GYP8otZXiXTFEK709xbrnRlNXswk6ZlQRoMWliFc8pFjcAqdi9fztsZ4OTQaReMkT0l;
      float var2 = var5.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var6);
      if (this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO != null && var2 != 0.0F) {
         MioType0042 var7 = this.m$$PV5BSn1rmsbM1Ebn0Aoraaqnj1y7icUkw1nMHl4ybgRvev8bUDEbfqtwzVFKxNPMAsblhBIp2he486GcQGpMrnX0FwzrCXtmR.m$$ArhCGTMcpi2ISRM6jToSFkKkCNTP6AbmYeVjTvyGQuZs92s0ClGainr4isqhaMSn3srFGa8y8gCqdKd8PMxnCqsO33kHWN8p2;
         Color var8 = (Color)var7.getValue();
         int var10000 = var8.hashCode();
         float var10 = var2;
         int var9 = var10000;
         int var3 = ColorHelper.scaleAlpha(var9, var10);
         MioType0042 var11 = this.m$$PV5BSn1rmsbM1Ebn0Aoraaqnj1y7icUkw1nMHl4ybgRvev8bUDEbfqtwzVFKxNPMAsblhBIp2he486GcQGpMrnX0FwzrCXtmR.m$$CBvJnYtIHVAOzznzQ78IOgRSNeP2jCuwWcRhgWYfAgtOvkjBGgNm2eqVwEEVrpdxX6OcO8UwhNBs0HEwehyNTtoV4hvBmRULn;
         Color var12 = (Color)var11.getValue();
         var10000 = var12.hashCode();
         float var14 = var2;
         int var13 = var10000;
         int var4 = ColorHelper.scaleAlpha(var13, var14);
         MioType0042 var15 = this.m$$PV5BSn1rmsbM1Ebn0Aoraaqnj1y7icUkw1nMHl4ybgRvev8bUDEbfqtwzVFKxNPMAsblhBIp2he486GcQGpMrnX0FwzrCXtmR.m$$W8FlZS5f19BZBRXw1jA5F19yZQwQbfwzUPcr7xIfUbuzi1fLd3zng8yS9AFeetUz6uJ70COMeBhx51IU3sNukt2JlzWdQ6yLS;
         if (var15.getValue() == MioEnum1105.BOX) {
            int var20 = var4;
            int var19 = var3;
            Box var18 = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO;
            MioType1208 var17 = var1;
            MioType0672 var16 = this;
            var16.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17, var18, var19, var20);
         } else {
            int var25 = var4;
            int var24 = var3;
            Box var23 = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO;
            MioType1208 var22 = var1;
            MioType0672 var21 = this;
            var21.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var22, var23, var24, var25);
         }
      }
   }

   private Entity m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY(int var1) {
      int var4 = (int)(567976450L ^ var1 >>> 8);
      AuraModule var3 = this.m$$PV5BSn1rmsbM1Ebn0Aoraaqnj1y7icUkw1nMHl4ybgRvev8bUDEbfqtwzVFKxNPMAsblhBIp2he486GcQGpMrnX0FwzrCXtmR;
      Entity var2 = var3.m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY(var4);
      if (var2 == null) {
         AutoMaceModule var5 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
         if (var5.isToggled()) {
            AutoMaceModule var10000 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
            int var7 = ((-1871938462 + var1 >>> 5 | -1871938462 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            AutoMaceModule var6 = var10000;
            return var6.m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY(var7);
         }
      }

      return var2;
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MioType1208 var1, Box var2, int var3, int var4
   ) {
      MioType1208 var5 = var1;
      MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var5.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7(), var2, var3
      );
      MioType1208 var6 = var1;
      MatrixStack var10000 = var6.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
      MioType0042 var7 = this.m$$PV5BSn1rmsbM1Ebn0Aoraaqnj1y7icUkw1nMHl4ybgRvev8bUDEbfqtwzVFKxNPMAsblhBIp2he486GcQGpMrnX0FwzrCXtmR.m$$RvNnu67JFgfYeDQ1caCNSS925TORIGKhTyBwSCWyh1HHqM3Vgzhp6t6G4WXlXHC4S9Wqxl69ql3WTXZqkj9ThLQy7H405JCyR;
      Float var8 = (Float)var7.getValue();
      MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000, var2, var4, var8);
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      MioType1208 var1, Box var2, int var3, int var4
   ) {
      MioType1208 var5 = var1;
      MatrixStack var10001 = var5.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
      int var10 = var4;
      byte var9 = 32;
      Box var8 = var2;
      MatrixStack var7 = var10001;
      MioType0672 var6 = this;
      var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8, var9, var10);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, Box var2, int var3, int var4
   ) {
      short var10000 = 24782;
      MatrixStack var15 = var1;
      Entry var16 = var15.peek();
      Matrix4f var5 = var16.getPositionMatrix();
      long var6 = 3000L;
      float var48 = (float)(System.currentTimeMillis() % var6);
      float var10001 = 3000.0F;
      int var17 = 1073741824;
      float var8 = var48 / 1500.0F;
      int var18 = 1065353216;
      boolean var9 = var8 < 1.0F;
      int var19 = 1065353216;
      float var49;
      if (var8 > 1.0F) {
         int var20 = 1073741824;
         var49 = 2.0F - var8;
      } else {
         var49 = var8;
      }

      float var10 = var49;
      double var21 = MioType0353.m$$g1oQ6qW4rOlsdwRBWQZv40tLElD3TLhwJArP9XtfzcwMgeQNEPLuBJwJR5RMURbqsAJ9EOm19L2Nz06hx710EXBoA3Jco4J1q * var10;
      double var50 = Math.cos(var21);
      long var23 = 4607182418800017408L;
      double var51 = -(var50 - 1.0);
      long var25 = 4611686018427387904L;
      float var11 = (float)(var51 / 2.0);
      Box var27 = var2;
      double var52 = var27.getLengthX();
      Box var28 = var2;
      double var53 = var52 + var28.getLengthZ();
      long var29 = 4611686018427387904L;
      float var54 = (float)(var53 / 2.0);
      int var31 = 1082130432;
      float var33 = 4.0F;
      float var32 = var54;
      float var12 = Math.min(var32, var33);
      MinecraftClient var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Camera var35 = var34.getEntityRenderDispatcher().camera;
      Vec3d var13 = var35.getCameraPos();
      Box var36 = var2;
      Vec3d var55 = var36.getHorizontalCenter();
      Vec3d var38 = var13;
      Vec3d var37 = var55;
      Vec3d var39 = var37.subtract(var38);
      Vector3f var56 = var39.toVector3f();
      double var10002 = var11;
      Box var40 = var2;
      double var10003 = var40.getLengthY();
      long var41 = 4591870180066957722L;
      float var57 = (float)(var10002 * (var10003 - 0.1));
      int var43 = 1045220557;
      float var58 = var57 + 0.2F;
      float var47 = 0.0F;
      float var46 = var58;
      float var45 = 0.0F;
      Vector3f var44 = var56;
      Vector3f var14 = var44.add(var45, var46, var47);
      MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var12,
         var3,
         (var6x, var7) -> {
            int var10x = 1073741824;
            float var10000x = var11 * 2.0F;
            int var11x = 1065353216;
            if (var10000x > 1.0F) {
               int var12x = 1073741824;
               int var13x = 1073741824;
               var10000x = 2.0F - var11 * 2.0F;
            } else {
               int var14x = 1073741824;
               var10000x = var11 * 2.0F;
            }

            float var8x = var10000x;
            var10000x = var9 ? -1 : 1;
            int var15x = 1050253722;
            float var9x = var10000x * (0.3F * var8x);
            MioType0138 var52x = MioType1103.m$$oYiqlIb8gn5r0oJ97rFxEVmnoRIKJrTt5wZB84nwCsLwYOzLvqOk3YsEmXhj7Yvp8cvywRaPgaZkyVkW27eo4Hmr5teY38mJS();
            float var10002x = var14.x + var6x.x;
            float var20x = var14.z + var6x.z;
            float var19x = var14.y;
            float var18x = var10002x;
            Matrix4fc var17x = var5;
            MioType0138 var16x = var52x;
            VertexConsumer var53x = var16x.vertex(var17x, var18x, var19x, var20x);
            int var22 = var4;
            VertexConsumer var21x = var53x;
            var21x.color(var22);
            MioType0138 var54x = MioType1103.m$$oYiqlIb8gn5r0oJ97rFxEVmnoRIKJrTt5wZB84nwCsLwYOzLvqOk3YsEmXhj7Yvp8cvywRaPgaZkyVkW27eo4Hmr5teY38mJS();
            var10002x = var14.x + var6x.x;
            float var10003x = var14.y + var9x;
            float var27x = var14.z + var6x.z;
            float var26 = var10003x;
            float var25x = var10002x;
            Matrix4fc var24 = var5;
            MioType0138 var23x = var54x;
            VertexConsumer var55x = var23x.vertex(var24, var25x, var26, var27x);
            int var29x = var4;
            byte var28x = 0;
            int var31x = ColorHelper.withAlpha(var28x, var29x);
            VertexConsumer var30 = var55x;
            var30.color(var31x);
            MioType0138 var56x = MioType1103.m$$oYiqlIb8gn5r0oJ97rFxEVmnoRIKJrTt5wZB84nwCsLwYOzLvqOk3YsEmXhj7Yvp8cvywRaPgaZkyVkW27eo4Hmr5teY38mJS();
            var10002x = var14.x + var7.x;
            var10003x = var14.y + var9x;
            float var36x = var14.z + var7.z;
            float var35x = var10003x;
            float var34x = var10002x;
            Matrix4fc var33x = var5;
            MioType0138 var32x = var56x;
            VertexConsumer var57x = var32x.vertex(var33x, var34x, var35x, var36x);
            int var38x = var4;
            byte var37x = 0;
            int var40x = ColorHelper.withAlpha(var37x, var38x);
            VertexConsumer var39x = var57x;
            var39x.color(var40x);
            MioType0138 var58x = MioType1103.m$$oYiqlIb8gn5r0oJ97rFxEVmnoRIKJrTt5wZB84nwCsLwYOzLvqOk3YsEmXhj7Yvp8cvywRaPgaZkyVkW27eo4Hmr5teY38mJS();
            var10002x = var14.x + var7.x;
            float var45x = var14.z + var7.z;
            float var44x = var14.y;
            float var43x = var10002x;
            Matrix4fc var42 = var5;
            MioType0138 var41x = var58x;
            VertexConsumer var59 = var41x.vertex(var42, var43x, var44x, var45x);
            int var47x = var4;
            VertexConsumer var46x = var59;
            var46x.color(var47x);
            MioType0138 var60 = MioType1103.m$$OXdjRJUd4b5IvvWwb1G0kgpJHksddSQhwnMZmVEe2P71vE0jlmvPI6gsduD7xb7aHBtiGzMQuJpjo66nKpUEEynIeVkkT62PT();
            MatrixStack var48x = var1;
            Entry var10001x = var48x.peek();
            var10002x = var14.x + var6x.x;
            float var10004 = var14.z + var6x.z;
            float var10005 = var14.x + var7.x;
            float var10007 = var14.z + var7.z;
            int var49x = 1065353216;
            MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var60, var10001x, var10002x, var14.y, var10004, var10005, var14.y, var10007, 1.0F, var4
            );
         }
      );
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         2594677792870641746L,
         7075205636994146095L,
         1131248027130758559L,
         7406697946952708201L,
         -3885200308437069017L,
         4346792706002317692L,
         8658131594630746441L,
         4665091442626007752L,
         3853931674427547811L,
         -5095250673936498386L,
         -5341314133753359045L,
         3230190211573819100L,
         1368561534248351708L,
         6255582235276508148L,
         6448941671409930856L,
         1627576959341303151L,
         5419605013696390913L,
         -8901433279373277866L,
         3006283035238207353L,
         6573360374897617839L,
         -7427038654083593651L,
         -7537983160777956138L,
         7461824698762790342L,
         5532393915605560697L,
         7811761083836845035L,
         3543805117030801558L,
         1756141069884112752L,
         -6016404683249040263L,
         -2125896110747448255L,
         -6583081865885489332L,
         -367419519506939395L,
         -961112132196352307L,
         -50144494038564387L,
         -3973829667820353849L,
         4347692465926443797L,
         -6154042429452948954L,
         3934665782481057359L,
         7567128039162176126L,
         4861473986199296082L,
         -8365693470256829875L,
         8375362888780185729L,
         1561775613391876302L,
         7611433551403335892L,
         -6963350576430639164L,
         6022181626582843950L,
         426116012719031422L,
         5595154878059061833L,
         124388862308502023L
      };
      c = var0;
      Integer[] var1 = new Integer[48];
      d = var1;
      long[] var2 = new long[]{
         7152839442926137766L,
         -2622010155941283739L,
         -6146136295993455663L,
         940532343593272588L,
         4263418631245632433L,
         3204108416565770038L,
         7093224566524763054L,
         -6609013639369003591L,
         4601853940202471030L,
         2864577139381406859L,
         221355622951543336L,
         4968430252684198169L,
         7843450759268430233L,
         2764502057853660069L,
         -1449439128097200717L,
         1933597446898885659L,
         3966175478897104007L,
         3600357327138728051L,
         8754228116515135188L,
         7767756814103021684L,
         -8117209402290912944L,
         1744873249801977003L
      };
      e = var2;
      Long[] var3 = new Long[22];
      f = var3;
      Object[] var4 = new Object[]{
         "\\A=\u001a'LRHz\u0012 W\u001fI7S>QaM!\u0003\u0006`\u0001aJ&\"Iwn\"A\u0000\u0016[\u0010V\u0001\u001anKh \u0019\nUfU*C)BKSw\u0002~EW`\\\u00079E\u0003fC\u0012+YV^k3?Ut\u0014x5\u0019\u001avp*Dz\u0011rv!\u0011 \u0010THP<\n\u0017Fr!1 UrB&=}",
         float.class,
         long.class,
         void.class,
         "\u000b\b3o8\u0007\u0005\u0001tg?\u001cH\u00009&\u0001,Q/LT\u001e\u001a)\u0005,o$\u0001 \u0015w379\u000e ,v$\u0011\u000e]\u007fL\u0002\u00107Zdq)<\u001f!Nn\u001dZ<\u0005.S\u001d\u001b\u0012$VH<\u0011 \fXL\t\u001a\u0016\u0014.Z0,!\u000eMD\u001b.\u001e\u000f(Z;??\\Hc:\f\u0005:OQ\u0013&\u0015Z{O?",
         "\u0010aKl=\u0019\u0010a\\01\u0016\n*\\.1\u0003\r[\u000epiG",
         "\u0012U\u0019c\rE\u0012U\u000e?\u0001J\b\u001e\u000e!\u0001_\u000fo_~X",
         "Vc.@\u001bp]l?\u000fspSc,",
         int.class,
         "Y}F}>\u0013Wt\u0001u9\b\u001auL4g\fP\\\f%\u0015+[v1Y\u0015Dx 8\\$3ar8vd.\u0003@\u0005W#O@H\u0002(\u0011\u0006~_\u0018I\u0018:[RQ{eJbP\t}<\u001f|t\u001fr0\u001f@+2T&)|m>ff\r}l2A%\tW[Q'f6qY)#\u0003\u0011y` `\u0019",
         "\u0005dMo7E\u000bm\ng0^FlG&\u001fz[0!D6H:9-GnI\u0006V\u001aj0\u0019\u001d8\u0017N\tI$m\u0001P:F]i(4$d\u0006m\u0007zj~+n\u0001pk\u001c#n\u001bf0A L-P0_P4\u0012e\u0014\u001f\u000bJTRk\u001a\u0019RTH\u001dZP@\fC\fY0u\u000eA;\u001e_m[T\u0006",
         boolean.class,
         "-\u000efXzc#\u0007!P}xn\u0006l\u0011\"?\u0004:\txdT2\u001b%Y\">!\u001d)qR8\u0018=\u0002e#_4.\u0011Qpo\u0017[\ngag\u0019\n|TY}\"(\u0010TjM2\b=[tG\u0003[\tbVc&\"\u001b[kY/,*||t\r==\rAD\u0006*\u0002[K5\u001a\"%\u007f`N\u0015\t|r~",
         "}.!$\u001b\u001fs'f,\u001c\u0004>&+m<=r'k<\u001f'\u007f\u001bz\u0004FA^sA9\u001d\u0015|=W0+\u0007^\u001aV\"\u001e$T;X\u0013DEr&]\n>\u0006d\u0001v|\u0010B[\u0003z\"\u0015\u0019v'`<\u0006\u0012B\u0012@\"\u001b\"G8=\u000f8\u0014u C*\n\u0004C\u0018b/\u0017AB Y \u00171}\u0019a\u007f\b",
         "9\\scz\u00042Sb,\u0016\u0007<Q`c:",
         "\u007fz\nN\u0019YqsMF\u001eB<r\u0000\u0007\u0018tK*|o\u0016Nj~r@8Xk|N\u00126c{\\CQ\u001b`A/q\u001b\u0007\u0000Hy~h\u0014\u0003hiAO\u0019bvqUT\u0012zfFGY\u0013\u0002\\wc\u0017FpUP\u001dk\u0001OG{jh\t^h{cS\u001c`\"H\u001cL\u0014ECLmv2\u0007BZ\u0012@\u0019",
         "\u0000\u001f\u0011{gz\u000e\u0016Vs`aC\u0017\u001b2>B# KL=t(\u0010\u0006a=,_HW}Bo\u0007\nkXXz^?wQFe\u001f\u001dLX}|\u00147sugX7\nTcT{U\u0012\u000fe:})\u0016\rGo@\u0019.y\"O~\"\u0019[fH'7)gSVE$\"\u0006PG^\"B\tq\u007fm\u0000\u0015X_j",
         ")\u0016[\u0018cg\"\u0019JW\u0002i)\u0012N\r",
         "9\u0017\\s\u0015\u001c7\u001e\u001b{\u0012\u0007z\u001fV:90#7\u0017r7E\u001b\u001f7-\u00104;\u0016#x2Kb5\u0016u\u0005\"&E\u0005jI\u001d6\u0001\u001aH56\u001a\u0014\u0014Y><\u0016E\u0007t><\f6\u0015t\u001d '\u0013&Y=$\u0011\u0005\u001b&1:\u0005\u0010\u0019_6Df\u0015\u001aHJ* \"8r\u001b\u0015`'ES0\u0016\u0000K7S=",
         "f+\u0007h9\u0012f+\u001045\u001d|`\u0010*5\b{\u0011GslL",
         "\u001b)[Sgo\u001b)L\u000fk`\u0001bL\u0011ku\u0006\u0013\u0016E>>",
         "O\u001et\u0003\u0002pR\u000b,!C}J\r",
         "z\u0002Ab>Aq\rP-CTc\u0017Rn",
         "\u00071\u0013Zd\u0012\f>\u0002\u0015\u0007\u001f\u00198",
         "[-*q}S[-=-q\\Af=3qIF\u0017mn ",
         "C15Y`cC1\"\u0005llYz\"\u001bly^\u000byN5",
         double.class,
         "\u0015\u001dlz\"6\u0015\u001d{&.9\u000fV{8.,\b',awh_\u001bt5<,$L.bz",
         "\u0012`55\u001ds\u0010~|V\u0016h\u000f{*/\u0011",
         "6!C;gS6!Tgk\\,jTykI+\u001b\u0003$2\u000e",
         "F@c!s\u0015F@t}\u007f\u001a\\\u000btc\u007f\u000f[z%;-",
         "1\u001fb9v\n3\u0001+Ay\u0006*\u0002w$z",
         "\u0017=>:++\u001c2/uA(\b>$>",
         "*2bR!B*2u\u000e-M0yu\u0010-X7\b\"It\u0013",
         "\u000f\rB\"Y3\u0001\u0004\u0005*^(L\u0005Hk\u0004\u001aP\n;v\t)7\\Y\u001fe\u0016R1: c\u0014W\u000e%{\u0004\u001a)XZ-J\u0013\n<Y+\u00078\u000e\r \u001e^\u000f\u0000'!9\u0002(0\u0010 \u0006B(\u0017\t\\\u001d\u0003h5Q=\u0003U\u0005\u0007,\u0003'g\f5%==\u0002\f\t\u000b\u0005\"S)#Y_\"X\u001e\u0014?\u001c\rE",
         "|.\u0013;p9~0ZX{\"a5\f!|5",
         ",~%BmX=k'3o\riK\u001dbasxq\u0001UkA&~=Rwo\u0014N8\u007fp}++0N0m\u000eN!\u007flY,o\"zAN\u0000nfRv\\\u0017/ \nuJ\u0017&\u0002VOj\u0014Uehv\u001e8v\u0002Ygf\u001ef\u0004cS{ Q6PXZ\u0000p\u0004OQO;lb\fLk$R]CqF,(a\\aEE-dUjS/} \u0002o!\u007f|mL4Q i7O\n",
         "6p\u0016%\u0005khp\u0018d<i%p\u0010rZ~\u0004k\u000fryc<n\u000bd<8al\nmVh%;\u000f\u001f",
         "/(b$\u001b\u001a8i?qt\u0019-*>*\u0018+yk`tt\u001c-92)\u000eD\u007f0%M",
         "\u001c\nXmV\u0010\u0012\u0014[b(\t\u0014\t\u0007hD;BD[6\u0015lD\fYqT\u0007G\u001a\u0007m(\t\u0006J\u0005qT\u0007\u0018I\n\u000f",
         "\b\b\u001a!E\u0016L_\u0014b/\u0011S\u001f!8S\u000bi\u0004%=H\u0019IcV \u0011\u000eI\bU6O\u00125\u0013\u0010>FO\t\f\u0000=/",
         "E\u0011\u0014)?\u000eG\u000f\u000ev[V\u0001-\u0011 4S\u0017\u001dv\u007ff\u000e\u001a\tI+8\f\u001fq",
         "8\u0016\t8\u0006ak\u0005\u0002<m}%X?\u001f<s[I\u0005\u0003\u000byi\u0017\n?\feG%::!bU\u001a_2\u0010\"E?:#!~q\u001d\u001b $Sf1\u001ad\fdt&[\"Tgb&R\u0000\b]B%!g6d6\t\u0002\u0000\u0007uN/\u0012\u0006=AS\u0011%4\u000eJr1\u0004\u0006\u0011Cg\n\u0018`R^C\u0015&_\u0001uhI\t5Vev\u0016cc\u0001xxI\r:\u0014`gt^&Sfu\u001f]0\rz\tI\u001aa\u0013dbJ\f?\u000f\u00183\u001fS Shl\n\t#m",
         "BmDX#\u007fSxF)!*\u0007y\u0000R{fa~Co\u0004~\u0012dbh\u0003\\mTZt\tX\u0017n\u0001r<_Qcyr$]g@FI\"v{HSx{mn[`\u0011;mh?am\u001cOL|zT;zPgdp\tLt\\We5?RB^E%wHuXW6Ia`~\u0018&Tq><\u0014=8UxW\u0017+fI\u0004LR#o\u00148SB \u0006",
         "\u000f\bNI\u001bH^\u001cU\u0000 \" \u000fujA\u001b\u000b\u0014\u0019a\u001dI\u001a7{\u007f\u001f)=\u0010@@EHY7CIQH=7\u001e[i+\u0015)t\u0006_)-:MP]\u0014&IN\u0007n\u001d*\u0010kAl\n=\u0018ygx\u000b;'\u0015qd\u0015$HFAR\u001eX4Cfp6\nNu``\u001b.0T\u0002`\u0000\u0004;d;\u001aI\u0002\u0017VQJ\rU\u0012$\u0006YN\u001a\u000bO\u0005O\u0010\u0006w",
         "wC\u0018h\u0015\u001ed\u0015Mq$\u0001s_D_C\rw$\u0019m\u001a\u001ffO\u001a{D\u0003\u001a",
         "]\u000e:\u001a\u0017R\u0003\np\u0013i\u0002U\u0018K\u001a\u0012\fPKw\u0005\u0002\u000f9\u00040\r\u0000T\u0005\u001b \u000ei\u001bB\u0013\"UU\u0004R\u0010K\u000e\u0013\u001aI\nrP\u0017P@t",
         ".&sUPH\"#fKo\u00142pn\u0016\r*y5SQ\u0004\u000ey66b\u0001#c`7QT?],M\u001f\u0006\u0012^\rWh\u00004@\u001cy\u0013R\u001fzdKc/\u0016PfFh\u0002<t&1l\u001d#w\u0004Ia\b\u0013X\u0018j}3\u0003{\u0001ns!,QglIT\u0016n:@EU(/\u001bpbV\u0000s\"Z/R\b \"wDQ\u001e~>\u000b\u0014\f\u0012!fm\u001e^\u001d/\\",
         "1-B=H&h8Z\"u-`=B+\u0019\u001f4~\u0013wDHl.\u001b5\u000f&7+B(u",
         "|cpv6d/p{r]xa-``:a\u0001Y_c\u001fE7\\\\Og \u0014[ex\u0003l\u0014meP\u0002r'mFS#!!K{X\u0017M6a!@%v\"Ouu!c\u000fa\u007fh`g\u000b}'* '1Y N%P5z ^\u0019f'}\u007f|3W\thG+\u0018Lp>wj0s<LH\u00114\u007f(0t+b~wz\u001a-1}<<tt$e#\u0001'hcc1j$~=\u007fM<c/#a&?uq?\u001dwj*ncm(\u007fpm]",
         "o$\u007fN,\u001361gQ\u0011\u0018>4\u007fX}*jw.\u0003)}2'&Fk\u0013i\"\u007f[\u0011",
         "V\u0000-TIt\u0005\u0013&P\"hKN\u001bssf5_!oDl\u0007\u0001.SCp)3\u001eVnw;\f{^_7+)\u001eOnk\u001f\u000b?LkF\b'>\bCq\u001a0\u007fN\u001br\f0vlGH,3\u0005\u000byqX\u001f&lH` 96jrT=\u0007\u0001XA_\u001c' j^V\t\u001c<\f\u001dK-\u0003\u00023Ko\u0002S)\t\u001dn]\u0019G\u000fNm\u0016_)V[u\tbzJ\u001cs\u001b\ty\\Bog_>\r\\q\f\\(S@\r]\twL\u001c}\u0002\u001c-O\"",
         "\u0011\u001d6FL'\u0014\u0003$Yr8\u0016\u0002\u0007@\u0016*\u0016~2@\u0013=\u0000Nc\u0016\u0014g{",
         "DcF]_c\u001dv^Bbh\u0015sFK\u000eZF3\u001e\u0017Y\r\u001c7AM_cIlKFb",
         "HXKm\f8\u001bK@ig$U\u0016D3\u0005\u001a\u001eSyt\f>\u001eP\u001cG\t\u0013\u0004\u0006\u001dt\\\u000f:Jg:\u000e\"9k}M\b\u0004'zS6Z/\u001d\u0002aF'&7\u0000lM\n\f\u0013@\u001bI\u0015\u0013\u0010bcD\u0000#?~@X;3\u001cgDV)\u001c6\u0001Fl\\&\t\\j`]\u0018H}ZG^0\u0014Dp\nZ8GD]aY.\u0019X!1\u0004\"F\u0000G;V-H:",
         "\u001el4%]\"\u0011+8wc&\u00107Ej\u0018$\u0018nyu\b'q!>}\n|M>.~c3\n6,%_,\u001a5E",
         "s\u00123R5M(ScUTC%\bm^=O\u001c\u0006mN9)rR0S,\u0016&\f2VT",
         "Dy\u007f!\u0016\u0012R=i=f\nD9q7\n8\u0017|*k^o\u0014</.\u001a\u0004\u0017*q2fRP{o,\rQF%sP[\u0016\u0017;m;X\u0000I'\u0011",
         "^\u001dQ,b\u001b\u000eY\\4\u0018\u001aHNm\bI\u00146_W\u0014~\u001e\u0004\u0001X(y\u0002*3h-T\u00058\f\r%eE()h4T\u0019\u001c\u000bI7Q4\u000b'Hsy\u0003\u00190\t5!\u0000\u000f0\u0000\u0017}:/3spC\u0003[\u001fP\u0017r\u0012#9@\u0011H&>\u0007w#{-\u001f'V\u0011d$\n\u001cJw'9.\u0003tH#\u001c\u0007]\u000b.)N\bS18c\u0018\r]\r's\u001bd^](iB\n\u0007H0v\u007f",
         ")4\u0006\u001cnvrn\u0019MUy;{\u0019\u00197Gp>$^>cp=Am;Njk@^nRT':\u0010<\u007fW\u0006 g:YI\u0017\u000e\u001chrso<l\u0015{Ym1g8Q}-Fc'N~\u000f>n2~Q\u0013\u001dr\tnr\n\u0019|\u001bAXl\u001bFn{g17JoE&\u0010\u0007mlmz)- he))\u0000Kksw5|\u001b6\u007f(m\u001a\u0011dp&W",
         "\u000eB.vVVXCq<8\tK\f.\u001c~.\tA\u0000\u0006`]\u001e\u0010r+c\u0000\fi\u0017\n{\b!\u001b\n7[>,^\u0005{s\u001c9~%\u0001A\u0016\u0015q\t\u0000[&.Iu|v \u001eO\u0011\r}, | \b[\f\t\u001b1*z\u001e8\u001d0\u007f\b\u00108d+\nu*\u001cz\u0015\u0003R\u0017\u0015Eq\u001dY2_^tGT\u0001\u0006\u001d!-\u0003\u0011\u0018BK",
         "\u0011J\u001f6!\u0014\u001e\r\u0013d\u001f\u001e\u0019\fnhpL\u0007\r\u00003u\u0015\u001aw\u000ff&\f\u0004\u0019Tc\u007f\u0011~",
         "Uhph:\u001b\u0011?~+P\u0013\fdhl\u000e\u0014\f~l\u0010 \u0006\u000fj>,?\u0016\f\u0003",
         "\u0006RosV\u000eW\u0013(''\u0010\n^p\u007fK\"]\u0019/&\u001eu\u0005\\b'\u0019\u0016\rC|s'",
         "&??pcH.0l \\\u0016(#c.0$zf:tbs!gd(a\u001dt<n#\\",
         "E]\u0007UX\u0006\u0010\u0006\r^e\rL\u0019\u0000S\t?\u001d[\\\fThE\u001f\u0011D\u001bQ\u001b\u001b[Me",
         "e\u001d\u0002R<az\u0013YP\u0000hn\u0006\u0004KlZ9@U\u00150\rdK\u0003Jcdg\u0018[G\u0000}x\u001d\r\u0013<bh\u001ed\\{jjEXCki\u0003\n\u001fKi2?\u0015\u000fH\u0000h|E\u0006R|fbF\t,",
         "\u0003\u0005m\u0016\u0004j\u0015A{\ntr\u0003Ec\u0000\u0018@Q\u0004=_M\u0017S@=\u0019\b|PVc\u0005tg\u0015^jXHx\u0005]\u0003Z\r)\u0010EhY\u001bw\f9",
         "{ZiU\u001fi(IbQtuf\u0014_r%{\u0018\u0005en\u0012q*[jR\u0015m\u0004iZW8j\u0016V?_\t*\u0006sZN8v2Q{M=[%}z\t\u0015l7j;OMo!j2m\u0011U\u0001iA\n/luEbm\u001e}\rcrk$I\u0010]EY\u0017B1}dk\bK$Fx\rKV\u0000YF2\u001dr/\tm\bKspC\u0003\b\u001f 5\u0006sW\nz68",
         "\u0001nD\u000b#\u007fV~ZTIp\u0000\u007fEQ%BW8\u001a\bq\u0015\fsZ]8n]2\u001d\tI",
         "Y\u0012VkGB[C\u001a\u007f~@[KKQ\u001fXGqCW\u0019YVII\u001bD\u001dZMVq\u0014Y\rH$z\u0011\u001dEWJ!\u0014DX-",
         "v)p%\u0012X/<h:/S'9p3Casz!h\u00166+*)-UXp/p0/",
         "f@\u001aqCM3\u001b\u0010z~Fo\u0004\u001dw\u0012t;@G(~G:\u001f\u001c-\u0010\u0012a\u0015\u0017\u0010\u001a\u001be\u0019@~O@o\u0012}",
         "[Y'\u001a\n\nJL%k\b_\u001eO6:\u00075tO:ZW(PM80V4~H\u0019*\u0002\u001e\b\b\u0014(\u0014\u001cRN%\u001b\u001d<To#\u0012#IK\f\u001a/?N]`\u000e\u0012\u00005\u0003Y#S08NZ\u001fQ\u0013\u000e\\In\u0017.\u0013JO90P3cW\u0004\f\u0010C\tL0\u000eT\u0016HI:\u00165NVr_\u001b\u0016\u0014[\u000fc\u0004\u0006\u00172\r&U\u0013\u000fY\u000e0\u000b\u000fs\b[o\u0014S\u0003WN5\u0017m",
         "y \n\u0019D'*3\u0001\u001d/;dn'\u0018\u0012\"%2\u0019\u001c}\u0002-\u0000\u00192Ne-3]2\u0017\u0014u\f0N}8\u0007\u001c\u0007\u000eT\u0005\u0003\u001a^ h1s#\"\u0007T\u0017+!&\u0015d:&\u0019\u0012\"P`3\u000b\u0005%S\u0018'\u001d_\u0014mg\u0016r*,J/v&/;`.19=\f@`v\u000f;\u0014a1qy&~\u0014=+}Z\u0018\u001eo$s`CV`6>\u000b@@>*BZ\u0015\u001f!v2\u0005\u0000E\"H"
      };
      g = var4;
      String[] var5 = new String[75];
      var5[1] = "java/lang/Float";
      var5[2] = "java/lang/Long";
      var5[3] = "java/lang/Void";
      var5[8] = "java/lang/Integer";
      var5[11] = "java/lang/Boolean";
      var5[26] = "java/lang/Double";
      h = var5;
   }
}
