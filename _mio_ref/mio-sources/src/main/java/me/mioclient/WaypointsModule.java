package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.WorldView;

public class WaypointsModule extends Module {
   private MioType0042 m$$OJp3mcPQWM0l7tSAOYvGgZFk2h476DieNND88pyzt5117Joj4x83uZQ3hhGXQy6vJwzCyhrSGtsLQOelEligEqtJCGINMVzEx;
   private MioType0042 m$$tZLRfIpnSuIalAMNsKekP7CWQ2sewk3beDqKIwuZsGzVO9GNPSq8VTvCDhxYsVX5zvIChrXnsOJ4S6FSEzzP3WxEdcl6EHKwr;
   private MioType0042 m$$nW6tkNG1QQM2JJYV49yQgwGtUByVQnpKk6qtsIRqwH2KGiI5x45U27nl3pVLUnThE5roNTbCRuOTMUUM50oXTm3DcJSF7vZuv;
   private MioType0042 m$$SpAtJUjbLSTxylBxyIlbIpfhDroRjvbYVqpCE4TlqlFk4XwxMGUeri56sAjU5a7M6ItKhBJAhbUj7teyP88RNjXGoUevPmWlS;
   private MioType0042 m$$f50YlpnckwH3jrz9TxSMcEyy7Atb1qJPonDbgYCF0frSRhfwmUppwab8rBKKOGIo02UUuPS22MEni0ikRMBrdjkkYVHbS4tHz;
   private MioType0042 m$$EXv9vG6RCX9OyPx2LpddRTjy6ilG6CyvucU1CwEhNa9MWPteGtRP09ehphfy4MTw9lcGedDhEmooyCBOjkm8lG8cwYcXncNBn;
   private MioType0042 m$$Cp4IgVQjnf2dztrilHUpTX53OyQpL7Z37EJmtiCjOy1tjcemgMUV4kODSfFJ3ijDZDm0i1XjMlFuJtUFQxcSBdYHq8ptgWuuE;
   private MioType0042 m$$6RNBLOsdRE0jKx7tGNSwD1kF3bR8Nmz9i0f72PpyHUOACGKJQVeaiCcEYlpRhXqxInnMwrCqaxKf1m4rDQGcEbk8hxUou5FRt;
   private MioType0042 m$$TzWpOEpxOXgUVRNvQaKHHyG2EL6iV6W2tHXFbg8xP0HKGoLX9rfGJ3qiYrqTLM52MugfRS6dJs5NDqUN0tWGx9bSgqSzhHVbn;
   private MioType0042 m$$dWPs2CCoO6kJc4LJQjMJkBkK8G5eTFD9R3fbJlxK6quppLPcssVkbilvpTj2ZGnTzp96Gsq8TzO3Db2hRkcYNeqvIczIxoPvD;
   private MioType0042 m$$IjRKWdE67XK4R1AmykKuU38YEazJTdvPRbIQnWOy7rPr4WUdp2TqlPaPyRH1GOSnxRdd4sREpdVO99mTTlJGSvGOVdKTuWBG3;
   private MioType0042 m$$O9JsR3gcvCEYBuPs7yBOFI7zkiU2oAwaDRkOJKLzhIbKjlIZEMo3fTdVad8AUfuBGvKmopzs90sxYEbM8VSilAArG0xWL5HcB;
   private MioType0042 m$$QB5Lq5AWzHycjj4u6ZgU2Cz2QIa9popxYf6I1b5Pvs49xFFmBDiaLYVbpM53hUOSuRLCE1jfFm9H9YQNfC3T92RAMTGKAa2IY;
   private final CopyOnWriteArrayList m$$BwnoIP9xfi67SGrC4kYQ9c2v04Y6Zq6IkQGoLVZKNUsDCiGMfPWkEVniZCmaYKIbvXcAkahZ17NPqtKUSXLnkbEpvg4bvvepF;
   private static int protectionSeed = 410912424;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public WaypointsModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      WaypointsModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$BwnoIP9xfi67SGrC4kYQ9c2v04Y6Zq6IkQGoLVZKNUsDCiGMfPWkEVniZCmaYKIbvXcAkahZ17NPqtKUSXLnkbEpvg4bvvepF = new CopyOnWriteArrayList();
      MioType0042 var10000 = this.m$$OJp3mcPQWM0l7tSAOYvGgZFk2h476DieNND88pyzt5117Joj4x83uZQ3hhGXQy6vJwzCyhrSGtsLQOelEligEqtJCGINMVzEx;
      String var10001 = recoveredText$2();
      MioEnum0731 var4 = MioEnum0731.MAX;
      String var3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
      int var7 = 11325847;
      boolean var6 = false;
      WaypointsModule var5 = this;
      var5.setDrawn(var6, var7);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age % 2 != 0) {
         ArrayList var2 = new ArrayList();
         MioType0640 var5 = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
         List var6 = (List)var5.getRegistry();
         Iterator var3 = var6.iterator();

         while (true) {
            Iterator var7 = var3;
            if (!var7.hasNext()) {
               ArrayList var16 = var2;
               var3 = var16.iterator();

               while (true) {
                  Iterator var17 = var3;
                  if (!var17.hasNext()) {
                     CopyOnWriteArrayList var22 = this.m$$BwnoIP9xfi67SGrC4kYQ9c2v04Y6Zq6IkQGoLVZKNUsDCiGMfPWkEVniZCmaYKIbvXcAkahZ17NPqtKUSXLnkbEpvg4bvvepF;
                     var22.clear();
                     MioType0640 var23 = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
                     List var24 = (List)var23.getRegistry();
                     var3 = var24.iterator();

                     while (true) {
                        Iterator var25 = var3;
                        if (!var25.hasNext()) {
                           CopyOnWriteArrayList var54 = this.m$$BwnoIP9xfi67SGrC4kYQ9c2v04Y6Zq6IkQGoLVZKNUsDCiGMfPWkEVniZCmaYKIbvXcAkahZ17NPqtKUSXLnkbEpvg4bvvepF;
                           Function<MioType0167, Double> lambdaLocal46 = var0 -> {
                              ClientPlayerEntity var10000x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              int var2x = 1303915574;
                              MioType0167 var1x = var0;
                              Vec3d var4x = var1x.m$$S8MCFSIQGLTp1nYaq2I82VPgZufw1eedmj6wNOs17Oxa1Nbj1UhtaaTmi8BkesSkk0i843KA2QQSpN6dYpHlwxHt1BYBSEyYG(var2x);
                              ClientPlayerEntity var3x = var10000x;
                              double var5x = ((Entity)var3x).squaredDistanceTo(var4x);
                              return var5x;
                           };
                           Comparator var48 = Comparator.comparing(lambdaLocal46);
                           CopyOnWriteArrayList var47 = var54;
                           var47.sort(var48);
                           return;
                        }

                        Iterator var26 = var3;
                        MioType0167 var52 = (MioType0167)var26.next();
                        if (var52 != null) {
                           int var28 = -149699316;
                           MioType0167 var27 = var52;
                           if (var27.m$$q0yakKmBIB3CddBhGX50aGZ9rbdqeffRzRxkBqGIm7QWjZFpsqiXDZglccVqhrTVKzgWJYqnYNBeOV3AB4bmyJjppRd6WGx9y(var28) != null) {
                              MioType0167 var29 = var52;
                              if (var29.getName() != null) {
                                 int var31 = 919828054;
                                 MioType0167 var30 = var52;
                                 if (var30.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var31) != null) {
                                    MioType0167 var32 = var52;
                                    if (var32.isToggled()) {
                                       label77: {
                                          MinecraftClient var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                                          if (var33.getCurrentServerEntry() == null) {
                                             int var35 = 919828054;
                                             MioType0167 var34 = var52;
                                             String var10000 = var34.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(
                                                var35
                                             );
                                             String var37 = recoveredText$3();
                                             String var36 = var10000;
                                             if (var36.equalsIgnoreCase(var37)) {
                                                break label77;
                                             }
                                          }

                                          MinecraftClient var38 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                                          if (var38.getCurrentServerEntry() == null) {
                                             continue;
                                          }

                                          int var40 = 919828054;
                                          MioType0167 var39 = var52;
                                          String var53 = var39.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(
                                             var40
                                          );
                                          MinecraftClient var41 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                                          String var43 = var41.getCurrentServerEntry().address;
                                          String var42 = var53;
                                          if (!var42.equalsIgnoreCase(var43)) {
                                             continue;
                                          }
                                       }

                                       MioType0167 var45 = var52;
                                       CopyOnWriteArrayList var44 = this.m$$BwnoIP9xfi67SGrC4kYQ9c2v04Y6Zq6IkQGoLVZKNUsDCiGMfPWkEVniZCmaYKIbvXcAkahZ17NPqtKUSXLnkbEpvg4bvvepF;
                                       var44.add(var45);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  Iterator var18 = var3;
                  MioType0167 var51 = (MioType0167)var18.next();
                  int var21 = 1394075470;
                  MioType0167 var20 = var51;
                  MioType0640 var19 = MioClient.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga;
                  var19.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var20, var21);
               }
            }

            Iterator var8 = var3;
            MioType0167 var4 = (MioType0167)var8.next();
            if (var4 != null) {
               int var10 = 919828054;
               MioType0167 var9 = var4;
               if (var9.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var10) != null) {
                  int var12 = -149699316;
                  MioType0167 var11 = var4;
                  if (var11.m$$q0yakKmBIB3CddBhGX50aGZ9rbdqeffRzRxkBqGIm7QWjZFpsqiXDZglccVqhrTVKzgWJYqnYNBeOV3AB4bmyJjppRd6WGx9y(var12) != null) {
                     MioType0167 var13 = var4;
                     if (var13.getName() != null) {
                        continue;
                     }
                  }
               }

               MioType0167 var15 = var4;
               ArrayList var14 = var2;
               var14.add(var15);
            }
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      if (!m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.hudHidden) {
         MioType1208.MioType1212 var17 = var1;
         MatrixStack var2 = var17.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
         GameRenderer var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var19 = var18.getCamera();
         Vec3d var3 = var19.getCameraPos();
         MioType0042 var20 = this.m$$tZLRfIpnSuIalAMNsKekP7CWQ2sewk3beDqKIwuZsGzVO9GNPSq8VTvCDhxYsVX5zvIChrXnsOJ4S6FSEzzP3WxEdcl6EHKwr;
         Float var21 = (Float)var20.getValue();
         MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var21);
         CopyOnWriteArrayList var22 = this.m$$BwnoIP9xfi67SGrC4kYQ9c2v04Y6Zq6IkQGoLVZKNUsDCiGMfPWkEVniZCmaYKIbvXcAkahZ17NPqtKUSXLnkbEpvg4bvvepF;
         Iterator var4 = var22.iterator();

         while (true) {
            Iterator var23 = var4;
            if (!var23.hasNext()) {
               MioType0192.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
               return;
            }

            Iterator var24 = var4;
            MioType0167 var5 = (MioType0167)var24.next();
            if (var5 != null) {
               int var26 = -149699316;
               MioType0167 var25 = var5;
               if (var25.m$$q0yakKmBIB3CddBhGX50aGZ9rbdqeffRzRxkBqGIm7QWjZFpsqiXDZglccVqhrTVKzgWJYqnYNBeOV3AB4bmyJjppRd6WGx9y(var26) != null) {
                  MioType0167 var27 = var5;
                  if (var27.getName() != null) {
                     int var29 = 919828054;
                     MioType0167 var28 = var5;
                     if (var28.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var29) != null) {
                        int var31 = -1773882195;
                        MioType0167 var30 = var5;
                        Vec3d var6 = m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var30, var31);
                        if (var6 != null) {
                           Vec3d var33 = var3;
                           Vec3d var32 = var6;
                           double var10000 = var32.distanceTo(var33);
                           MioType0042 var34 = this.m$$OJp3mcPQWM0l7tSAOYvGgZFk2h476DieNND88pyzt5117Joj4x83uZQ3hhGXQy6vJwzCyhrSGtsLQOelEligEqtJCGINMVzEx;
                           Float var35 = (Float)var34.getValue();
                           float var10001 = var35;
                           int var36 = 1148846080;
                           if (var10000 > var10001 * 1000.0F) {
                              int var38 = 806099473;
                              MioType0042 var37 = this.m$$OJp3mcPQWM0l7tSAOYvGgZFk2h476DieNND88pyzt5117Joj4x83uZQ3hhGXQy6vJwzCyhrSGtsLQOelEligEqtJCGINMVzEx;
                              if (!var37.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var38)) {
                                 continue;
                              }
                           }

                           int var41 = -701744804;
                           Vec3d var40 = var6;
                           Vec3d var39 = var3;
                           float var7 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                              var39, var40, var41
                           );
                           Vec3d var8 = var6;
                           int var42 = 1123024896;
                           if (var7 >= 120.0F) {
                              Vec3d var44 = var6;
                              Vec3d var43 = var3;
                              float[] var9 = MioType0626.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
                                 var43, var44
                              );
                              int var45 = 1120403456;
                              float var10 = 100.0F / var7;
                              Vec3d var46 = var3;
                              var10000 = var46.getX();
                              int var47 = 1120403456;
                              double var48 = var9[0]
                                 + MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
                              double var50 = Math.toRadians(var48);
                              double var11 = var10000 + 100.0F * (float)Math.cos(var50);
                              Vec3d var52 = var3;
                              var10000 = var52.getZ();
                              int var53 = 1120403456;
                              double var54 = var9[0]
                                 + MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
                              double var56 = Math.toRadians(var54);
                              double var13 = var10000 + 100.0F * (float)Math.sin(var56);
                              var10000 = var10;
                              double var62 = var6.y;
                              double var60 = var3.y;
                              double var58 = var10000;
                              double var15 = MathHelper.lerp(var58, var60, var62);
                              var8 = new Vec3d(var11, var15, var13);
                           }

                           MioType0042 var64 = this.m$$SpAtJUjbLSTxylBxyIlbIpfhDroRjvbYVqpCE4TlqlFk4XwxMGUeri56sAjU5a7M6ItKhBJAhbUj7teyP88RNjXGoUevPmWlS;
                           Boolean var65 = (Boolean)var64.getValue();
                           if (var65) {
                              double var71;
                              double var69 = var71 = -MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
                              double var67 = -MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
                              Vec3d var66 = var8;
                              Vec3d var10002 = var66.add(var67, var69, var71);
                              double var78 = MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
                              double var76 = MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
                              double var74 = MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
                              Vec3d var73 = var8;
                              Box var145 = new Box(var10002, var73.add(var74, var76, var78));
                              int var80 = 242166037;
                              double var82 = MioType1312.m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO(
                                 var80
                              );
                              Box var81 = var145;
                              Box var146 = var81.withMaxY(var82);
                              ClientWorld var84 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                              double var86 = ((WorldView)var84).getBottomY();
                              Box var85 = var146;
                              Box var138 = var85.withMinY(var86);
                              MioType0042 var88 = this.m$$IjRKWdE67XK4R1AmykKuU38YEazJTdvPRbIQnWOy7rPr4WUdp2TqlPaPyRH1GOSnxRdd4sREpdVO99mTTlJGSvGOVdKTuWBG3;
                              Color var153 = (Color)var88.getValue();
                              MioType0042 var89 = this.m$$QB5Lq5AWzHycjj4u6ZgU2Cz2QIa9popxYf6I1b5Pvs49xFFmBDiaLYVbpM53hUOSuRLCE1jfFm9H9YQNfC3T92RAMTGKAa2IY;
                              Integer var90 = (Integer)var89.getValue();
                              MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 var2,
                                 var138,
                                 MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var153, var90)
                              );
                           }

                           MioType0042 var91 = this.m$$nW6tkNG1QQM2JJYV49yQgwGtUByVQnpKk6qtsIRqwH2KGiI5x45U27nl3pVLUnThE5roNTbCRuOTMUUM50oXTm3DcJSF7vZuv;
                           Boolean var92 = (Boolean)var91.getValue();
                           if (var92) {
                              double var98;
                              double var96 = var98 = -MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
                              double var94 = -MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
                              Vec3d var93 = var6;
                              Vec3d var10003 = var93.add(var94, var96, var98);
                              double var105 = MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
                              double var103 = MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
                              double var101 = MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
                              Vec3d var100 = var6;
                              Box var151 = new Box(var10003, var100.add(var101, var103, var105));
                              MioType0042 var107 = this.m$$IjRKWdE67XK4R1AmykKuU38YEazJTdvPRbIQnWOy7rPr4WUdp2TqlPaPyRH1GOSnxRdd4sREpdVO99mTTlJGSvGOVdKTuWBG3;
                              Color var154 = (Color)var107.getValue();
                              MioType0042 var108 = this.m$$tZLRfIpnSuIalAMNsKekP7CWQ2sewk3beDqKIwuZsGzVO9GNPSq8VTvCDhxYsVX5zvIChrXnsOJ4S6FSEzzP3WxEdcl6EHKwr;
                              Float var109 = (Float)var108.getValue();
                              MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 var2, var151, var154, var109
                              );
                           }

                           MioType0042 var110 = this.m$$f50YlpnckwH3jrz9TxSMcEyy7Atb1qJPonDbgYCF0frSRhfwmUppwab8rBKKOGIo02UUuPS22MEni0ikRMBrdjkkYVHbS4tHz;
                           Boolean var111 = (Boolean)var110.getValue();
                           if (var111) {
                              MioType0042 var112 = this.m$$IjRKWdE67XK4R1AmykKuU38YEazJTdvPRbIQnWOy7rPr4WUdp2TqlPaPyRH1GOSnxRdd4sREpdVO99mTTlJGSvGOVdKTuWBG3;
                              MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 var8, (Color)var112.getValue()
                              );
                           }

                           MioType0042 var113 = this.m$$EXv9vG6RCX9OyPx2LpddRTjy6ilG6CyvucU1CwEhNa9MWPteGtRP09ehphfy4MTw9lcGedDhEmooyCBOjkm8lG8cwYcXncNBn;
                           Boolean var114 = (Boolean)var113.getValue();
                           if (var114) {
                              MioType0042 var115 = this.m$$dWPs2CCoO6kJc4LJQjMJkBkK8G5eTFD9R3fbJlxK6quppLPcssVkbilvpTj2ZGnTzp96Gsq8TzO3Db2hRkcYNeqvIczIxoPvD;
                              Boolean var116 = (Boolean)var115.getValue();
                              if (var116) {
                                 double var119 = var3.y;
                                 Axis var118 = Axis.Y;
                                 Vec3d var117 = var8;
                                 var8 = var117.withAxis(var118, var119);
                              }

                              MioType0167 var121 = var5;
                              String var147 = var121.getName();
                              MioType0042 var122 = this.m$$Cp4IgVQjnf2dztrilHUpTX53OyQpL7Z37EJmtiCjOy1tjcemgMUV4kODSfFJ3ijDZDm0i1XjMlFuJtUFQxcSBdYHq8ptgWuuE;
                              WaypointsModule.MioEnum1453 var152 = (WaypointsModule.MioEnum1453)var122.getValue();
                              Vec3d var124 = var6;
                              WaypointsModule.MioEnum1453 var123 = var152;
                              String var139 = new MioType1511()
                                 .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                    var123.m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var124)
                                 )
                                 .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var147)
                                 .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$4());
                              short var148 = 16884;
                              MioType0042 var125 = this.m$$6RNBLOsdRE0jKx7tGNSwD1kF3bR8Nmz9i0f72PpyHUOACGKJQVeaiCcEYlpRhXqxInnMwrCqaxKf1m4rDQGcEbk8hxUou5FRt;
                              Float var126 = (Float)var125.getValue();
                              double var129 = var126.floatValue();
                              Vec3d var128 = var8;
                              Vec3d var127 = var3;
                              double var140 = MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 var127, var128, var129
                              );
                              int var131 = 1047233823;
                              float var12 = 0.23F;
                              MioType0042 var132 = this.m$$TzWpOEpxOXgUVRNvQaKHHyG2EL6iV6W2tHXFbg8xP0HKGoLX9rfGJ3qiYrqTLM52MugfRS6dJs5NDqUN0tWGx9bSgqSzhHVbn;
                              Boolean var133 = (Boolean)var132.getValue();
                              if (var133) {
                                 float var149 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                                    .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
                                 int var134 = 1065353216;
                                 float var141 = var149 + 1.0F;
                                 int var135 = -1124744561;
                                 MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
                                    .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                       var2,
                                       var8,
                                       -0.03F,
                                       (float)MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar,
                                       -MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                                          .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var139),
                                       var141,
                                       var140,
                                       new Color(0, 0, 0, 100)
                                    );
                              }

                              MioType0910 var150 = MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg;
                              float var10006 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                                 .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var139);
                              int var136 = 1073741824;
                              var10006 = -(var10006 / 2.0F);
                              MioType0042 var137 = this.m$$O9JsR3gcvCEYBuPs7yBOFI7zkiU2oAwaDRkOJKLzhIbKjlIZEMo3fTdVad8AUfuBGvKmopzs90sxYEbM8VSilAArG0xWL5HcB;
                              var150.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 var2, var139, var8, 0.0F, var12, var10006, 0.0F, var140, (Color)var137.getValue(), true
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

   public static Vec3d m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(MioType0167 var0, int var1) {
      int var5 = -27233185 - (-410912425 | var1) ^ var1 >>> 1;
      MioType0167 var4 = var0;
      Vec3d var2 = var4.m$$S8MCFSIQGLTp1nYaq2I82VPgZufw1eedmj6wNOs17Oxa1Nbj1UhtaaTmi8BkesSkk0i843KA2QQSpN6dYpHlwxHt1BYBSEyYG(var5);
      int var6 = ((304672074 + var1 >>> 15 | 304672074 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      MioEnum1200 var7 = MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var6);
      String var8 = var7.m$$cB1Gyh11cJi9CXBUjwJpJ7yS73YjsNt9xjC5w5N2et17yAM3H00RqFVmrU4a9zdx37l0sIiMGzk4MLs9kqWCcEEJjjZnKemLj();
      String var3 = var8.toLowerCase();
      int var10 = ((1849366153 + (protectionSeed ^ var1) ^ 30) >>> 10 | (1849366153 + (protectionSeed ^ var1) ^ 30) << 22) - (var1 << 14) ^ 6270;
      MioType0167 var9 = var0;
      if (var9.m$$q0yakKmBIB3CddBhGX50aGZ9rbdqeffRzRxkBqGIm7QWjZFpsqiXDZglccVqhrTVKzgWJYqnYNBeOV3AB4bmyJjppRd6WGx9y(var10).equals(recoveredText$5())
         && var3.equals(recoveredText$6())) {
         long var11 = 4593671619917905920L;
         long var13 = 4607182418800017408L;
         long var15 = 4593671619917905920L;
         double var22 = 0.125;
         double var20 = 1.0;
         double var18 = 0.125;
         Vec3d var17 = var2;
         return var17.multiply(var18, var20, var22);
      } else {
         int var25 = (1999013094 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
         MioType0167 var24 = var0;
         if (var24.m$$q0yakKmBIB3CddBhGX50aGZ9rbdqeffRzRxkBqGIm7QWjZFpsqiXDZglccVqhrTVKzgWJYqnYNBeOV3AB4bmyJjppRd6WGx9y(var25).equals(recoveredText$6())
            && var3.equals(recoveredText$5())) {
            long var26 = 4620693217682128896L;
            long var28 = 4607182418800017408L;
            long var30 = 4620693217682128896L;
            double var37 = 8.0;
            double var35 = 1.0;
            double var33 = 8.0;
            Vec3d var32 = var2;
            return var32.multiply(var33, var35, var37);
         } else {
            int var39 = ((-261283734 + (protectionSeed - var1) >>> 6 | -261283734 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
            int var41 = Integer.reverseBytes(var39) ^ protectionSeed;
            MioType0167 var40 = var0;
            return !var40.m$$q0yakKmBIB3CddBhGX50aGZ9rbdqeffRzRxkBqGIm7QWjZFpsqiXDZglccVqhrTVKzgWJYqnYNBeOV3AB4bmyJjppRd6WGx9y(var41).equals(var3)
               ? null
               : var2;
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "S\u00f4\u0019\u00bd\u00ecY\f\u008e\u009eI\u00fb\r",
         "\u00ac\u00c5\u0006rLc=M9",
         "\u008c(v\u00cfp\u00aa\u00e5\u00bb\u00e4",
         "\u00b1\u00f0\u00f2#gs\u0000^\u00d0",
         "rD\u00a9B\u008b\u001b\u009a\u008d\u000b",
         "\u001an5``\u0096\u00b6\u00ce\u00a8\u0098h\u00aePF)\u00ac\u00f6\u00dd\u00c19\u0010[\u00eb\u000f6\u00c2d\u00ee\u00c9o\u001f\u00f1\u0090i\u00a0^7HVZ\u00f7\u00ab\u00c3Loe\u00dd|o",
         "\r<v&Q\u00d3",
         "l\u008b\u00ad",
         "*h\u0092\u00ac\u00cd\u0082"
      };
      e = var0;
      String[] var1 = new String[9];
      f = var1;
      long[] var2 = new long[]{
         -7889867737917087444L,
         -8090946118257033885L,
         -405413046398454798L,
         491923897612924197L,
         3322012941311574639L,
         -8718756519859700970L,
         -2195307536245531374L,
         5503704028076147844L,
         7050679015398206272L,
         -5558044504677905919L,
         -2185314993246120705L,
         337325047342698341L,
         2469340018124284816L,
         -7412240070020279791L,
         -4645477029677684355L,
         -863872220218105530L,
         -1262383112440395029L,
         2123966360872940993L,
         2276701942248802671L,
         -8566535837549435953L,
         833940278036333445L,
         -53328657721623545L,
         -6110738289648825777L,
         2115720976783338493L,
         -1641569106362398092L,
         -6693308554050868639L,
         2134641799509514832L,
         -7320328217126837205L,
         5669406354541639402L,
         925272248873929332L,
         -6601222941181500709L,
         3283482398309249845L,
         2865113629482560151L,
         -5802729953850509453L,
         370484744481300120L,
         -3404528693327030727L,
         2298154025027212224L,
         4472057421121018225L,
         -2931891364835121957L,
         1881319622585708115L,
         703079383742685151L,
         4071523526882351301L,
         -2876964068795134036L,
         7229440690786081504L,
         4245545432779379057L,
         7164536846157035223L,
         1932569686380258021L,
         5219361875755111993L,
         -7132818706305668031L,
         -379343236839756970L,
         -3311635229075236918L,
         -7439980755578491714L,
         -6152568920441107067L,
         9075906307208556358L,
         -7550888874257448015L,
         -2389471674053724702L,
         6894859465687024615L,
         -2705356798877066421L,
         8656328931282173379L,
         479356510346476772L,
         -5163165650778992713L,
         -8075823443140371273L,
         3294366026348764527L,
         786342628038273550L,
         -1644649323021746773L,
         -8935661868572381621L,
         8496158710052188037L
      };
      g = var2;
      Integer[] var3 = new Integer[67];
      h = var3;
      long[] var4 = new long[]{
         8927347014199168389L,
         6217075017700150123L,
         1926277321669453574L,
         8166333594880699711L,
         1261407521181766523L,
         7735738007371550533L,
         923775783167014907L,
         7595055202767198095L,
         2476683014649746684L,
         5590021912864444018L,
         8944656480313066018L,
         7926053190245371246L,
         6543854519371230585L,
         7465952322041124989L,
         7784149655760900883L,
         3759173755299064888L,
         1697830749436042128L,
         806714419439721187L,
         2542436045601359780L,
         922413736520907166L,
         2558551164820281737L,
         1403960179041295926L,
         3217870212773222935L,
         5711653583068918942L,
         3383016299667614174L,
         2897954870459890753L,
         4687189443069778530L
      };
      i = var4;
      Long[] var5 = new Long[27];
      j = var5;
      Object[] var6 = new Object[]{
         "F0\tg\u001f'X8\u0013(R=B2\ntC7B%QE^\"U\u001e\u0011QC;X4>tC3U\u001d\u0016uE",
         "|\u0012S<icw\u001dBs\bm|\u0016F)",
         boolean.class,
         "`_!&z5nVf.}.#W+o&i}WX\u000fVmw\tl)[2<k8\u0012x\u001fGIj%Q;<{{#'lx\u000fC\u007fp0k\tm\rf3nTz\u0004\\9N|H&~\u0012yBv\u0006&*hBb*K\u001cW~F|T+uyK?e(D|E\u007fD\u000b;^:\u000f'bNY\\?&",
         "l'\u0014p2Ng(\u0005?OVt/\fv",
         "}7\u000e<\u001exc?\u0014syyr$\u0019)_\u007f",
         "]ohT(7Cgr\u001bE-Z~\u007fGg6X|",
         void.class,
         "\" \u001712w<(\r~Pk;5",
         "RznJ=T\\s)B:O\u0011rd\u0003.zIK*\u0016dBxl\u0002_`]TL\u0013s\u0007MSl0t\u001c]Jt:a'wtwqR'HZ*6E5}HQ+`?wV&\u0012d\u0003oPK\u000fT\u0013SJ]xP\u0004LxVqF\u0002\\\rj\u0014k\fMQn$Ulq\u000f}\u0019^`\u0003\u0007X\u0002V\u000e",
         "A\u000bl? U_\u0003vpMOG\u0006\u007f=zID\u0004",
         "\u001a9\u0006?I&\u00041\u001cp\u0001&\u001e;\u00047\b=^\u001e\u00050\u0004'\u00197\u001e",
         "\u001c\nZ\u001a2\u0000\u0012\u0003\u001d\u00125\u001b_\u0002PS\u0016\r(*-G\"\u000b\u0012ZL\u0011i\n\u0001\u0017\u0019@m]\u001f['N>\u0018\u0017\u000395k9)\u0000\u0002<\u0019Z\u0016ZF\u0005<*\u001e\u0016&\u000ei\t\u001e5\u0017$8\u001eG+\u0005\u001a\u0011\u0017\u0005 '\u0014\u0010;\u0014\u001fD#8X\u001aZ\u000e25+B[\u001c'\u0013\u00068\u001d!\u0010\u0014\u00032\u0004?\u001a\u0015",
         int.class,
         "FW}nD\u007fFWj2Hp\\\u001cj,He[m:q\u0019",
         "\u0013+\u0013\"\u001dl\u0013+\u0004~\u0011c\t`\u0004`\u0011v\u000e\u0011Q8B",
         "\u001bP-A#E\u0015YjI$^XX'\b\u000fi\u0001pf@\u0001\u001c9XF\u001f&m\u0019QRJ\u0004\u0012@rgG3{\u0004\u0002tX\u007fD\u0014Fkz\u0003o8Sek\be4\u0002vF\be.qdF+y\u0005TWk\u000b}3Bj\u0014\u0007c'Whm\u0000\u001dDRkz|s\u0002eI@-LB`4a\u0006O\"\fFa\u000b",
         long.class,
         "Q\u000bLM@\u0007Q\u000b[\u0011L\bK@[\u000fL\u001dL1\nW\u001e",
         "u\u0012\u00045MMu\u0012\u0013iABoY\u0013wAWh(G/\u0016",
         double.class,
         "]:&\u0004fxV57K\f{B9<\u0000",
         "O;\f\u0010\u001bDD4\u001d_|FQ?\u001d\u0014G",
         "+{{z\u0004Y%r<r\u0003Bhsq3\u001a\u0007\u000e[;x;Q G\u0001U\\_>w\u000ft&f(IlP\u0005\u0004\u0001w\u001c_UW\u0016V\u001e/\u0001`\u0001}\u001c`\u0001Z<s\u0003^\"[4&$%\u000e\u000f\u0014f9M\u000be>\u007f6Y^^q'\u0004u=^\u0001O4A\u0017@\u000fF-^\u000ff\rT9m.t0Vgo\n",
         "3\u0018\u000fXri8\u0017\u001e\u0017\u001ai6\u0018\r",
         float.class,
         "QL\u001b\u000eJ\fQL\fRF\u0003K\u0007\fLF\u0016Lv]\u0013\u001f",
         "\"\u0001p=;\u000f,\b75<\u0014a\tzt9\u000b\bWo%\u0018\u000f}\u000bl#\u001b\f+-0<<\u0006\u0002\u000b\u0013\u0005\u001a4w\b\u0015\u0018j&8\u0005\u000f\u001b>#w\u0014\u0016f\u0019\f5-\u0014\u0013\u0010\u000b\u0002\"-i\u0006\u0011:\u0017\u00106\u0014\t)R7:\u0005:y\u00123&%\u000e7\r\u001f=#\u000e\u0015\u00150\u0018\u0001.-P/)!7\u001d\f?\u0003\u0015",
         "\u0006=5\u000eS\u0019\b4r\u0006T\u0002E5?G\n!%\u0002o9\t\u0017.2\"\u0014\tOYjs\bv\f\u0001(O-l\u0019X\u001dS$r\u0006\u0019?h-I\u001f\u0012\u0015W\u0000S;1(p\u0016`\u0018S0+\u0010\u000e\u001e/4)2[#\u001f\f]W{\u001d$;\u007f\u0013|D1\u000bC&b&\"\u0000\"%s=$`-\u0004K\u000e\u00067|*^",
         "\u0019O7>$>\u0017Fp6#%ZG=w\u0000d\u000elQ\u0004}\u0003#en5\t\u001d\u001a\u001f :\u0002\u0016;\u001e[\n5\u00047\u001dw7\u0002b\f\u001fi4)6MG]\u001b\u0000\u0015\u001cI[\"\u001dc<Dj\"77\u0011\u007f-;z\u001b6]N5%\u000bGKVa\u0019\u0012AIx\u0010\b<9_]\u0010\u0003h\u001eDQ?;\u0018%bO8\b",
         "h;",
         "7+_x(d9\"\u0018p/\u007ft#U11n59EAwm\u00189ATp3\u001c:#Z\u0010{\u0015\u001aIVsb6\u001d%@$N\u001f\u000b+x7\\>*\u0007o\u000bB\r;CR)=#\b\te.\u007f\u0013/Cq5s\u0019;9GyQ\n~\u001d[;Oh#=b$388E]*m\u0015<Fr\u0015g\u000b<+Sx/7jUA\tR9\u0014D{\u0015e3&\u001at)b/\b(D,O(\u001a\u0017!$~h\n2D5O4>\u0010e6J\u0019)<drb.;+%4:--+,\u0016f\u0017\r(_qX.y\u0004|\u0016i?\u0001\"l\u0010S\u000b\u001c\u001c[\"`\u0000=<z\u0010\u007f\t(\u0007fv<\u0014\f\u0018X",
         "*i\"o%l*i53)c0\"5-)v7S`rp",
         "0`]#6\u001c;oLlZ\u001f5mN#v",
         "r?\u0017+\u0018:r?\u0000w\u00145ht\u0000i\u0014 o\u0005P0Fa",
         "PINGMp[F_\b.}N@",
         "`\u0019oNu\u0004n\u0010(Fr\u001f#\u0011e\u0007U246\nQ}]\u007f;rWO\n^E#{q8n>'y{>5-\u0017TP#NJ5hN(z+\rSzZ\\-\u000e\u0016R&YJ\u000eiH\u0013h,8\u001aZ%xN\u0010O*>8>rim*u\u000f\u0002ev\r[\u001a3jr\nI6,{)']/5nd",
         "\n\u001b!H@_\u0004\u0012f@GDI\u0013+\u0001Ar>KWiOH\u001f\u001fYFa^\u001e\u001de\u0014oe\u000e=hWBf4NZ\u001d^\u0006=\u0018UnM\u0005\u001d\bjI@d\u0003\u0010~RK|\u0013'l_J\u0004)\u0016H\u0011\u001fv 16mXI2\u001aAnPX\u001d\u001aHUEfW)7JMC6-Fpk\u00017;9F@",
         "h\u001dHejth\u001d_9f{rV_'fnu'\b~?*",
         "=\u0016c[\u0014$=\u0016t\u0007\u0018+']t\u0019\u0018> ,#DAy",
         "M_\u0002{b.CVEse5\u000eW\b2{$OM\u0018B='bM\u001cW:yfN~YZ1on\u0014U9(LixCn\u0004e\u007fv{}\u0016D^ZlA\bwO\u001eQcwY|Tfd5i[\u001er\u007f9cOdD3\u001bp\n@Xq\u0005\u0012W`anyBL\u0018^`'oH\u001bq_-qHvP2",
         "j03LJwj0$\u0010Fxp{$\u000eFmw\npW\u0010",
         "\u000b\u0012iN$\t\u000b\u0012~\u0012(\u0006\u0011Y~\f(\u0013\u0016(/S|PA\u0014q\u0001:\u0013:E.Ux",
         "i.\n\n\u000e:g'M\u0002\t!*&\u0000C&\u00057zf!\u000f7Vsj\"W6j\u001c]\u000f\tfqrP+06H'F5\u000391#oQ\u001d\u001bj'@\u001fS\u0001G$F\u0015RcO$\\\u0003\t>L\u0006j5\t <~U\u0000-`g\u0000\u00137Reu\u0018\u0013-$%<\nK&5&\\?I$\u0002a3'\u001c1?",
         " D\u0010z\u0013-.MWr\u00146cL\u001a3*\u0016\u0007\u0010PtM8\u0007NLuH\u000f8[Mn\u000b3/M\f!C\u000f\ntz^/\u0013\u001ffz^2\u0000\u007f\u0013\u000f]#\u0013~B\u0006/,!9@gz\f\u0006$t\tSKq\bGH#3vtO\\.\f{\u000e\u0014{g>\u0018y\u0015{N/\u00174km%3\u0016{wF`(",
         "O\u00193f\bWA\u0010tn\u000fL\f\u00119/\u0006ID\u001eV=\u0017\u000fU5Rj\u0012Ov\u0006-o#[d;,b\u0006Tg\u001fuS'L\u0011HPH\u0019Qh\fmN\u0017i\u00159te\u000e`M3yo&KDMSA\u0005r\u0016\u0019yY\u0017ul./N#}w\u0012Yy\r{D&U3;YW\u0005)f\n\fJ-O;\u0006",
         "n&pK@\u0019htr3PDn\u00180_\u0006Ig&i\f\u0006L\u0002!d^]J8t8_D(",
         "L\\,wed\u0018Zwa\n<DCBwn O?-rk;N\\rp1%\"",
         "Q\u0004dtsdW\n:u\u001enW\be|r\\\u0003L?\" \u000bWKy{z;GJlu\u001e",
         "{\u0001>Y6\u000f?^9\u0017\u000f\u0016-\u0011|'6\u001c\u007f\u0000e\u0019oO\u007f\u0005\u0000",
         "\u001bZcK\u001f\u0002\u001d\ba3\u001dT\r\u0018\u001a\u000f\u0004\u0002\r\u0002|]_\u000fGd'Z\u001cC\t\r{H\u0006^w",
         "/ <{`\u001el=f|\u000eN~4]#b\u0018s=cz1\u0018vXdwcCpb1+bZ\u0012",
         "K,`gim\u0011wl%\u00164M`A~j.w{E{q<W\u001c:sw3G\u007feq--+|e!q>OylsoU",
         "M\u0004L7h\\\u001e\u000f\u001fv\rvc\u0019s\u001clOH\u0002\u001f\u00170\u001dY!}\t2}~\u0006F6h\u001c\u001a!E?|\u001c~!\u0018-D\u007fV?rpr}n,K&p@e_HqCIi\u0006m7A^~\u000e\u007f\u0011U_x1\u0013\u0007IAg^@7\u007fJ\u001b\"E\u0010]bIXs\u0016MOm&RtMTG-bMgXY\u0006\u0013(hB\u0017\u000e\"|aEA\rA#c\u001f_a",
         "\u001a[~\u0011+I\u001cU \u0010FC\u001cW\u007f\u0019*qH\u0013$GFKNW\u007f\u001av[OBq~+\u0019\rK{N;\u0018\u0018E\u001f\u0013yZ\u0011O/\u0003xO\u001f+t\u000e'I\u001cDr\u0000yHq",
         "\u0005CrZ\u0013*\u001fH#\u0002xvW\t'(A\\\nEu[\u0013Q\u001a\u0014\u000722N\u0019Z\u000e\u001a:,\n~sY)q\u0000c0S\bq0\u00183_>)\u0016Yu]\tZ>\u001e\fZ@I\u0002k\u0012\u0007\u0002NGL}\u0010\u0014c@\u001a(Z\u0003R\u001a`\u0003\u0010\u001b/>a7S\u001bj$n'/5Q\u0019G\u001e\u0004;~\u001ea.bBl\u000b]\"\r\u0018*\u001cGL",
         "g\\\tcM3$ASd#k&I\u0012k_m $Sb\u001dtc[\u0017=\u001a:Z",
         "F0\n\u000e@FK9\u001cQ\"\u0019\u000bg:Vp\u0018A\u0016R#~@m\u001a3\u0011i\u0001\u007f\u001a!5O'_+:_@\u0016w*\u0018\u0013F\u0013} (\u0001\u001a\u001fY:\\1k\u0017Ar-PH2g\u0005\u0007\u0003g:V\u0004\f\u001e\u007f\u0017E\u0002\u00184`\u0002u\u0002\b\u000eI$E\u0011\u0003\u000bK\rG2\"1{#U5%\u0015\u0013=w\u0010$n\u0013\u0010F-\u000f\rL\u0012\u001c3c\u000eLB@ \u0007\u000bE\u0010^K",
         "w^p/m/qL. \u0003$x@\u001fvg6x<xs<*p\u0002! </\u0015",
         "K)G\u0014\u001f\u0006GjXG!R\u00048agAuGvnC\u001bWy$}\u0016BeLSFW\u001dQ\u0012(OkmprKhq]{\u0018Y\u0018\u0010B\u000e\u0018sklFtT,yG^XW,~HfMl_\u0019VkV\u0016qH\u0010_spjBN[ld)IuMr\u0019pvuakrO`wfsn\u007f`,JGI{ICLI\u0017z$GQVGyKA_\bF\u0014@\u0015\u0010\fIq@\u001dN\\(",
         "'j\u001b-xo{o\f8\u0005;nz\u001928e\u0007\b\u0001nA\u0005|\u001f(69\f2\u000b\t/:8\u000b&!9Ne\u0002=\u00175}g\u001b\u0007^\u0017Z9\u0012;'\u000e5\u001c{\u0006 \u0017E\u0015'\u0010\u000598\"\"8X?d\f:\u0010[nU\u001a\f\u00159eu\u000e;\u000b)\u0011a\"<\u0017\u0001*f\u0007\f\u0018\"$E\u000f\u0005\u0017\u001cTn.#9\b;h }8enz.:8\n4<9 V",
         "\n|:rcE\u0004'?t\u0006\u0010\u000bf5yj\"[%m!\u0006\u001e\u0016{:si\u0018\u0018%;\u001ekJ\u001az1.{K\u000ftU",
         "E-lFq\u0000C#2G\u001c\nC!mNp8\u0017e7\u0013\u001c\u0004^<bDs\u0002Pbc)qPR=i\u0019aQG3\r",
         "\u0014iM\u0007\u0007`\u0012g\u0013\u0006jj\u0012eL\u000f\u0006XF)\u001cPW\u000f\u0012&P\b\u000e?\u0002'E\u0006jb@eL\fZrApBh\u00070\u0003yHX\u00171\u0016w,\u0003\u001an\u0010tC\u0005\u00140\u0011\u0019",
         "\u0017\u0014\u0005J${I\u001bS]Tw\u001fWUC8EI\u0012\u000b\u001ck\u0012CGTB8q\u001cE\u000e\\T",
         "(+\u0015\u0006#C4-\u0003\nL\u001e#4\u001a\u0001 ,wvF]r{#w\u0006\u0006(K3v\u0013\bL\u0016q4\u001a\u0002|\u0006p!\u0014f!D2(\u001eV1E'&z\u000bs\u0007.,J\u001br\u0012 H",
         "^s\u0019m\u007f9\u0013v\u000b3\u0000yOq$-i}D\rQ:mf@7\u0004fl\u007f\"<\u00046fnAc\u0006lx\u0002\u001fd\u0012'~kCv\b:\u0000",
         "\f\u0016\t-^8P\u0003Bv`&\n\u00178+_!\u000b\u0015\b;^4\u0005qUy\u001c=\u000fAEx\t3k",
         "j~>\fP\u001b0%2N/Mn)<\bqJn38tOM4)>\u0010JDf7U",
         "UA;.RbU]``\"{\u0001\u0000h^Y%pq`PklfS||\u0012[LS]NXURr}zFy\u001caCGX[J\u00120!c{pKcY\u0019Euq|z\u001dOIQalmf\u0010\u001cE$]WQW{^iQ\u0011wyalfCFd|l\\ioMB@P\u001cPY.Al|v1\u001eInLClqO`\u0012B\u0001uR\u007fBAns\\!C,0rCxAOop\u0019f-Lo EuIIfr[\u001e",
         ";2P1`&g'\u001bj^?;\u000f\b6?*:.a7a?<1Q'`*2U\fe\"#8e\u001cd7-\\",
         "h0\u0011>z64%ZeD8h, 8{/o3\u0010(z:aWMj83kg]k-=\u000f",
         "\u0005\u0003\u0004M\u001a\u0018\u0003\u0011ZBt\u0019KMi=%\u00175\\S!\u0012\u001d\u0007\u0002\\\u001d\u0015\u0001)0l\u00188\u0006;\u000f\t\u0010\tF+*l\u00018\u001a\u001f\bM\u0002=7\b$LF\u0015\u0000\u001a3\r\u0000M\u0003\f3\u0004\"\u00119,0wE/\u0000X\u001cT\"\u001e\u0011 :D$$%=\u0004s\u0016\u0017.\u001c$R$\b'\t\u001fNBK:-\u0000p}N\u0003\u0017\u0019[\u0012\u0014E\u0000\u00035\u0003OG_\u0002ZCK\u001f\u0019aW\u001fEL\t\u0005Q\r\u001bCg",
         "u\u0015,\u0018H\u0015\"\t.\u0019!\biI5\u0015x-y!~HG\u00004T<Ex\u0002\u0019\u001f'wf\u001c)'\u0003k^.\u000e=\u0007iN04U\u001dig-\t\u001d'\u0011p)}?zqP7$\u0019\bzHW\u0014\u001c\u0000s\u0010/\u0019^uL\u0019\f \u0019yV[\b\u007f_\tLf\u0007\u0019\u0014tNh1\u0018\\'SLQ\t*>(\u001bS/Y#\u0017H\u0016$\u0014E\u0019M\f#\t&FOV=e|EL\t'_)\u0019M\u0010E",
         "UxJC\u001a7C{Q\u0013s-QyKE4=8p\tT\u00137\b`\bA\u001dSUxJC\u001a7C{Q\u0013s",
         "[<nD\fP\u001fci\n5O\t'\u0016WES`e=WQMZ0aVH/",
         "\u0019\b-d41J\u0003~%Q/\b\b\u001ec\u000e\u000f\u000eQ\u001bT\r\u00100\u0004$S?\u0015\"\u0010-g\r\u0005/1\"B#\u0010\u001a*\u0019F\u0012\u0011J\"&/=*>\u0007:@3)L\nx_\u000e\u0016K*|T\f*\u0017U(X?\u0019(\u0001\u007fFl29\u0013=lhu=\u0006\u0007S5\u0006\t\u0010\u001cl=#26\rS+3\b\t1\u001eh%L\f& 1vL\tC#83\u0003\u0013*\u007f*)\u001em",
         "\u0016|\u0014K\nW\u000f`\u001e\\7S\u0000a\u001fG[aT,C\u0019\u00076\u0017}\u0003@\u000e\u000b\u000br\u0003Z7",
         "\\ajy\t-Jbq)`-VbyX\u00015JXq^\u00074[`{\u0012\n5Oc'w\u0005/\u0001k\u0016\u007f_5Q`&o^ _\u0004",
         "&o\u0000o\u001b\n|)\u0017uu\u0019{T\u0017h\u0018\u001fWy\u000bzu_c`\by\u001a\u0005%w\u0012\u0017",
         "\u0001\f\t\u001e\u0010ARI\u0002Sv\u001b\u0017\u001e8\u001235ui\"{9:gJZD'\u0017B\b\"\u0012L c]1_\u0018\u0001\u0002_\u000eN\u0013\u001c\u0005M%e\rG\u0004u\u0013KO8QPZ\u007f\u0016\u0002R[?G\u0017NqQ\u000eY-\u001dX\n\u0002\u0012JEx{Y{/%Ct]N'\u0006{V\u001cR6\u0002\u0002x2h-3Jc,\"G\u0012ZT\u000fA\u0018\u0010\u0000JcI\u0006\u001fT_\fO\bAU2",
         "3O\u0015\u0004\tg,\u000b\n\u00163\u007fpZ7+bq\u000eK\r7U{<\u0015\u0002\u000bRg\u0012'2\u000e\u007f`\u0000\u0018W\u0006N \u0010=2\u0017\u007f|$\u001f\u0013\u0014zQ33\u0012PRf!$S\u0016\ne7$Z4V_\u0017')Shfc\u000b\n4Yw\u001b-\u001a2cC\u0006\u0013-\u0000PH'3\f2OA2\b\u0010T\f\\\u0016\u0017.kXj=\u0019\u0006\u0004^dc\u0018k\u0000C{3\u001b\u0004\u0006M%2v\u0006TOz8F\u0016UZt\\\u001bT\u0017S~l\u000bU\u0002]\u001a",
         ";osJ\u000bsa)dPeqxmjV\u001e]nvdH\bWhkn2_cqhm]\u0005%fr\u0003\u000b\bqer9^Tp|\u0010",
         "~k\u0006\u0002l'{1\u001f\u0014\n.z}\u0005\u001ef\u001c.<XI\n\"om\u000fDcu,b\u001ay",
         "\u0005}1L}j\u0003soM\u0010`\u0003q0D|RW5j\u001a-\u0005\u00032,Ct5\u001339M\u0010",
         "?s/=q ;5|z\u001et34!%rFeu|}.\u00113w=\"z!#v(,\u001epe&>-/t#uyB",
         "E\u000fJU\u0002+C]H-\u0010~DXI-FsSAMD\u001aaI\\3",
         "r{6\u001dA&&}m\u000b.eqfk\u000eUrViz\u0019U\u001f-tg\u0012B|rv=\f..py`\u0018Mqr#~t",
         "Fw\u0007i\u0002\u001e\u00152\f$dN\u00115+<\u0001L|s\u0012%\u001cO\u0013)T2\u0006!",
         "!P.d{6%\u0016}#\u0014b-\u0017 |xP{V}$)\u0007-T<{p7=U)u\u0014f{\u0005?t%b=Vx\u001b",
         "7 r\b],o!.I-'6|+\u001cD+\u000fr+\f@Mhv\"\u0015Ow=*#\f-",
         "|cBUus/&I\u0018\u0013-=\u0001O\u0006|(+1(P~!\"?\u0012\u0005\" ;]",
         "e\u0002{Gb\u000ek\u0010sR\u001c\u00056\u000e\u0010Gs\u000b \u000e0[\u001cU7\n5He[%\u00122*",
         "y5^saHc9J7\u001fP-i_WYwo$qMG\u0004xu\u0003`DYj\ffA\\QG~{||gJ;t0TE_\u001bTJfOs\u0014xK|\u007fH,\u00047Qyx*`FZuF\u0019QC|Uo~@a]G^xA4/I^\u0001ZARsz\u001fdHuNs \u0000V~k9;\u0005\ffK?+\u000bvpYs):",
         "wRVyUqk]Vcl)`NJ~\u0000\u001b2\u000b\u0013$RLfBKv\u0001#`L\u0015wl",
         "Dd&8\u0007Q\u0016?+ra\\\u001fco+\u001bV\u001ei\u0017}\u0019V\u00119+!\u0000N\u0002\u0006+ PM\u001e`y{]\u0007x",
         "\u0007:P9{j\u00169\u0019i\u001bbQg90Pe8\u0016*\u000f{Z\u001e\u0016\t.`@C\u0017P\u0014xb\u001c\u0011\u00103\\uD\u00159\u001c+I=5=4xm<\u001b;2$n0\u000f\f\u001bT:0q[<}N\u0019:\u0006+~I2\fX`pY\u0019,\u0011i'W\u00140$hJF1\u00142\u0017Dw\"v9\u0014!@ *PP!9\u0017w\u0006or|\u001c:`awf\u001b'\u0003>u<\u0005K\u000b zh\u0010$\r.$i}",
         ">n\t#*\u00058|W,D\u0004p \u0003H\u0018=1VZP\u0000\u0000eWZK|\u0011\u0004v\u0000o\u0015%\u0013Mz+\u0002\u0013-0crx8\u000eMzk&Z\u0003H^I\u007fZ\r<]m\u000308kTh4(9isS~\u001f\u000eIG.\u0004'1iDL\u0018;-u\u0005H\r03oJ)\r(\u001ctE.5\n9o@\u0013u\r=jTp*\u000fgt8*)\f8n\u0002\u007fu\r!\f",
         "\u001cv\u0019zl\rO3\u00127\nW\nd\n~{[E\u000b\u0016\fKx\u001d\u0003\u001f*@Ri\u0018N~c}ty\t,fKK&\u001d\u001cxhV+9?EsCw*\u0019h`h0\b?kbj\u001a\u001c\"aYx1\u0013<Vle:\u001c\u0019Hc_.\"\u0000@_a\u0016H\u000f@\u000eL-\u0002\u0004hJ^\u0012\u001fxU}Vy\u0002F;^G.\u001f%d\\\u001d0s|uB^&\u001c&3UDH",
         "M\u001ax'\u001fjKHz_\u0007'L^h#\u0001!!\u001faa\u0018b^[>fV[",
         "PI@IpyVG\u001eH\u001dsVEAAqA\u0000\t\u001d\u0017,\u0016G\u0007Q\u0017li[FP\u001f\u001d{\u0004EAB-k\u0005PO&vfZVLIph\u0004W!",
         "\u001fQ7^\\}L\u0014<\u0013:'\tC\u0000\r[x}12<e/`P\u001cRw\u007fU\u0016\u0004\u0003\u0006}E\u0012 \u001eJ~b1\u001f(E2\u001e\u0014\u0017!T$d \u00068[:nU\u0010/[\u001eu\t\u0005+H\u0019[\u000f\f\u0019\u0003\u0012U\u0011$\u0000\u0001=u% \u0010w\u001c\u001e\u00066[H\u0001[\u0011\u001c\u0013D>\u001a.f\t{\u001bx\f`b\u000b.D\t1\u0001T,\u001e\u0017]XE2]\u00012\u0002\u0003%Go",
         "W\u001aq\u00117nZ\u0013gNU1\u001aMg5/(Z:(\u00039\u0005L\u0004C)4nv%|\u0010n$jY@.n8X9A1\u0016\u0016R\u001fY\u0001\u001f\u0006d\u001f}\u0013\t\u0016}\u001dq\u0011\u001fjv\u001a!6\u00189\f8b\f(>F:\"\u0013\n)w\b!1\u00137]\rQ\u001eodP\u0010GI\u0017\rd*t;\u0018\u0010m3Yqd8W\u0007t\u0012;:\r\u0019\u0018\u000f3j\u000e\n!\u00158;Va"
      };
      m = var6;
      String[] var7 = new String[103];
      var7[2] = "java/lang/Boolean";
      var7[7] = "java/lang/Void";
      var7[13] = "java/lang/Integer";
      var7[17] = "java/lang/Long";
      var7[20] = "java/lang/Double";
      var7[25] = "java/lang/Float";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Waypoints";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Renders certain places you mark using ;waypoints.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Unlimited";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "singleplayer";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "\u0001 \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "overworld";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "nether";
   }

   private enum MioEnum1453 implements MioContract1193 {
      NONE("None"),
      COORDS("Coords") {
         private static final String a = "X: %.1f, Y: %.1f, Z: %.1f";

         @Override
         public String m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(Vec3d var1) {
            Locale var10000 = Locale.US;
            String var10001 = a;
            Object[] var10002 = new Object[3];
            Vec3d var2 = var1;
            double var3 = var2.getX();
            var10002[0] = var3;
            Vec3d var5 = var1;
            double var6 = var5.getY();
            var10002[1] = var6;
            Vec3d var8 = var1;
            double var9 = var8.getZ();
            var10002[2] = var9;
            Object[] var13 = var10002;
            String var12 = var10001;
            Locale var11 = var10000;
            return String.format(var11, var12, var13);
         }
      },
      DISTANCE("Distance") {
         private static final String a = "%.1fm";

         @Override
         public String m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(Vec3d var1) {
            String var10000 = a;
            Object[] var10001 = new Object[1];
            ClientPlayerEntity var2 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var4 = ((Entity)var2).getEntityPos();
            Vec3d var3 = var1;
            double var5 = var3.distanceTo(var4);
            var10001[0] = var5;
            Object[] var8 = var10001;
            String var7 = var10000;
            return String.format(var7, var8);
         }
      };

      private final String m$$lzAINH3ZSm1olQcFQCB7EATQlD8ORylhNIEYxUntA4nmiyRUUWSvqHekmY0ZHsfDqEQK3O6nKYW8ShVJjqLb2t4yqhkvjMMs3;

      MioEnum1453(String var3) {
         this.m$$lzAINH3ZSm1olQcFQCB7EATQlD8ORylhNIEYxUntA4nmiyRUUWSvqHekmY0ZHsfDqEQK3O6nKYW8ShVJjqLb2t4yqhkvjMMs3 = var3;
      }

      @Override
      public String getName() {
         return this.m$$lzAINH3ZSm1olQcFQCB7EATQlD8ORylhNIEYxUntA4nmiyRUUWSvqHekmY0ZHsfDqEQK3O6nKYW8ShVJjqLb2t4yqhkvjMMs3;
      }

      public String m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(Vec3d var1) {
         return "";
      }

      // $VF: synthetic method
      private static WaypointsModule.MioEnum1453[] m$$GBG5mtP6Q3PQu5c53v96C7EbpV6qfLdbmnN9gwAiys819rZ4lWhFXRdfKYH5XJ8hivv0mjOP7EnjmDkjV7WllG6gisVxHbNhq() {
         return new WaypointsModule.MioEnum1453[]{NONE, COORDS, DISTANCE};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private WaypointsModule m$$bklXgithb9lkQH1Nxslz4IZydHg5pkoa2zSKZ4JcX8v9Ev6CEx6lboOWiPWgqZziMfLIEvGsttxResFScZlhMnjpvKMugjw9f;

      public VisibilityRule01(WaypointsModule var1) {
         this.m$$bklXgithb9lkQH1Nxslz4IZydHg5pkoa2zSKZ4JcX8v9Ev6CEx6lboOWiPWgqZziMfLIEvGsttxResFScZlhMnjpvKMugjw9f = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$bklXgithb9lkQH1Nxslz4IZydHg5pkoa2zSKZ4JcX8v9Ev6CEx6lboOWiPWgqZziMfLIEvGsttxResFScZlhMnjpvKMugjw9f.m$$EXv9vG6RCX9OyPx2LpddRTjy6ilG6CyvucU1CwEhNa9MWPteGtRP09ehphfy4MTw9lcGedDhEmooyCBOjkm8lG8cwYcXncNBn;
         Boolean var3 = (Boolean)var2.getValue();
         return var3;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private WaypointsModule m$$nP2oEnyiJhQnHU3Z0Fnxk71hjYVxKiWFbc5MK5u8BNJHUivnkdJz9Oc4mWzsu1dI5o39VLmFc2gHYYKuWKE7kfTly2dR8gG6s;

      public VisibilityRule02(WaypointsModule var1) {
         this.m$$nP2oEnyiJhQnHU3Z0Fnxk71hjYVxKiWFbc5MK5u8BNJHUivnkdJz9Oc4mWzsu1dI5o39VLmFc2gHYYKuWKE7kfTly2dR8gG6s = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$nP2oEnyiJhQnHU3Z0Fnxk71hjYVxKiWFbc5MK5u8BNJHUivnkdJz9Oc4mWzsu1dI5o39VLmFc2gHYYKuWKE7kfTly2dR8gG6s.m$$EXv9vG6RCX9OyPx2LpddRTjy6ilG6CyvucU1CwEhNa9MWPteGtRP09ehphfy4MTw9lcGedDhEmooyCBOjkm8lG8cwYcXncNBn;
         Boolean var3 = (Boolean)var2.getValue();
         return var3;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private WaypointsModule m$$XzhjRTJNFTd7Be2A2o48efEiUucKsHQiiD4HEpkSZuP69Tzx5CDJCtZ3tzFIZpfCIS01FsWnlkvhA4z9xWrL74MD6ICyGk7h6;

      public VisibilityRule03(WaypointsModule var1) {
         this.m$$XzhjRTJNFTd7Be2A2o48efEiUucKsHQiiD4HEpkSZuP69Tzx5CDJCtZ3tzFIZpfCIS01FsWnlkvhA4z9xWrL74MD6ICyGk7h6 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$XzhjRTJNFTd7Be2A2o48efEiUucKsHQiiD4HEpkSZuP69Tzx5CDJCtZ3tzFIZpfCIS01FsWnlkvhA4z9xWrL74MD6ICyGk7h6.m$$EXv9vG6RCX9OyPx2LpddRTjy6ilG6CyvucU1CwEhNa9MWPteGtRP09ehphfy4MTw9lcGedDhEmooyCBOjkm8lG8cwYcXncNBn;
         Boolean var3 = (Boolean)var2.getValue();
         return var3;
      }
   }
}
