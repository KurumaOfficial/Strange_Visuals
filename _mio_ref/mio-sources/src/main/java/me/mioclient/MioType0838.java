package me.mioclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector4f;

public final class MioType0838 implements MioContract1416 {
   private static final Vector3d m$$bDPBfByBpZiLLfXSLPiiOiG2vWMNvASwEzcW2d2ikmhriMsKdq1hVNsbWNHkb26e0VEOSE9PIpJgFRS2JNPTJTij9Sd1NaM4B = new Vector3d();
   private static final Matrix4f m$$X0KG4R11uJapxOtT6ypLxdgeFOKuNLX2f9CLY87rahPbGNTCyhIaf5e8xxg9YN00O6lv4WTPdbT1TTUJFVpP0ZyGXwEDy8cnp = new Matrix4f();
   private static final Matrix4f m$$EivBOlG2liXITCnPDttcWoTd7z4MNLDoD7hJYmrQYtdL1plm3QD9fCifa2NFS9x0RS7Kgt6pCSGjVWkbE4KFdXpq1TnBNerZf = new Matrix4f();
   private static final Matrix4f m$$GrnuwPlzTcnbK3yGoEobOXxZxq6MYAR8TqOqtrPeUZDkUXJuuG4jYJGONZmlvRyUiCedZ2Xzr2cHEmKebmqBe9IGzno03Jj7e = new Matrix4f();
   private static final Vector4f m$$9M8hXDUbNC7eyEOGPgvXd6waIMuvooOsK1qsa4jFQ0qkOFHciTvERZB9A1sFa29WgBRUJtrAOjM8NIqZ1YkBHaZt0IdfBy7Cw = new Vector4f();
   private static final Vector3d m$$1qg4rQqgtC6yemOQ5QX8KV7j2HglEDlR7ekIbhBOkGWYwTNOzbBnV72r9nl8EcTQdev39wNOtAyiCiCIyvUQA5QxdN6Cm2dkS = new Vector3d();
   private static final Vector3d m$$ZsiGymtsd8lIp9gsLWg12bEJWRdo7SnKoWtJwqD3llTTInh3IceK08J7jTKl6oxNDWCSqCJscXryTy5OaZIkYyYuw7nMRZ4ug = new Vector3d();
   private static final Vector3d m$$IAnYy1Pdt097cTQBD5PIgoRwPDyjWlgVL4lvSWIzFeoAjjoTj69OF5PUh2YTBOGvGPSGq6CVODjRr8AD9kmebV8XhrTGbKsmq = new Vector3d();
   private static final Vector3d m$$PrqUWs17ZNnSiTIDKKlHVcnzXuZogM87HJtv3OFjLekMXdZqhlAvwJS7Z5SU5xxE5S7WZ3fGNIbwVE1IgB3Dq0fhFdvQL0Q8t = new Vector3d();
   private static final Vector3d m$$SMfypE8IEsWpWNI6oINAY3z2nqJDJ5jh6BKA5Y76mBZ3AI7Sq5g150v4NHkceORnCn8E68VxyQAtspncYV4762MTDGYIyIo14 = new Vector3d();
   private static final Vector3d m$$z1EUWAV4ixml7F6zgGhKUfbBZRlv8hiXRyyhFOTnXwXBtdQk3yvOh2wkTZcyGYVVMmPbhsNjv7Zk9eAbyfX7M0TlNvXLmCgSS = new Vector3d();
   private static final double[][] m$$ACLFCk5k8Ri1rRdsSVH2rfi9v5Ps9CABKi7eHqXdf37xot2MgTrAoLDcPgnu2rAK66PacWovMAR2NVzXes3ELOpAwtB2u7ymy = new double[4][2];
   private static final Vector3d[] m$$9BnnIaHqDcEVyl7VQ6MbB4idpfuXVE2OfhsA8VrqRWdJBv6gIju7dYiQgcmfBy1JR7daGB5yMA0MQfpdWF3kAv5UAuogyIN7y = new Vector3d[m$$ACLFCk5k8Ri1rRdsSVH2rfi9v5Ps9CABKi7eHqXdf37xot2MgTrAoLDcPgnu2rAK66PacWovMAR2NVzXes3ELOpAwtB2u7ymy.length
      * 2];
   private static int protectionSeed = 1927658461;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public void m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(MatrixStack var1, int var2) {
      short var10000 = 7558;
      GameRenderer var5 = MinecraftClient.getInstance().gameRenderer;
      Camera var6 = var5.getCamera();
      Vec3d var3 = var6.getCameraPos();
      long var10001 = 2562790768508481982L;
      Matrix4f var10002 = m$$X0KG4R11uJapxOtT6ypLxdgeFOKuNLX2f9CLY87rahPbGNTCyhIaf5e8xxg9YN00O6lv4WTPdbT1TTUJFVpP0ZyGXwEDy8cnp;
      MatrixStack var7 = var1;
      Entry var8 = var7.peek();
      Matrix4f var10 = var8.getPositionMatrix();
      Matrix4f var9 = var10002;
      MioType0910.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9.set(var10));
      Matrix4f var12 = MioType0910.m$$qoaEszaCJYHblnU6GS9D3BJ8E4A8Vvo1vDwnh6pd2Ns2NNOc0WpEVhQKZgNyTs4PawIB9Koxqg4APao45C5FBkHKHqMGf3T1O;
      Matrix4f var11 = m$$EivBOlG2liXITCnPDttcWoTd7z4MNLDoD7hJYmrQYtdL1plm3QD9fCifa2NFS9x0RS7Kgt6pCSGjVWkbE4KFdXpq1TnBNerZf;
      var11.set(var12);
      Matrix4f var15 = m$$GrnuwPlzTcnbK3yGoEobOXxZxq6MYAR8TqOqtrPeUZDkUXJuuG4jYJGONZmlvRyUiCedZ2Xzr2cHEmKebmqBe9IGzno03Jj7e;
      Matrix4f var14 = m$$X0KG4R11uJapxOtT6ypLxdgeFOKuNLX2f9CLY87rahPbGNTCyhIaf5e8xxg9YN00O6lv4WTPdbT1TTUJFVpP0ZyGXwEDy8cnp;
      Matrix4f var13 = m$$EivBOlG2liXITCnPDttcWoTd7z4MNLDoD7hJYmrQYtdL1plm3QD9fCifa2NFS9x0RS7Kgt6pCSGjVWkbE4KFdXpq1TnBNerZf;
      var13.mul(var14, var15);
      double var21 = var3.z;
      double var19 = var3.y;
      double var17 = var3.x;
      Vector3d var16 = m$$bDPBfByBpZiLLfXSLPiiOiG2vWMNvASwEzcW2d2ikmhriMsKdq1hVNsbWNHkb26e0VEOSE9PIpJgFRS2JNPTJTij9Sd1NaM4B;
      var16.set(var17, var19, var21);
      int var23 = (1065353725 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0;
      float var31 = Float.intBitsToFloat(var23);
      MinecraftClient var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var25 = var24.getWindow();
      float var4 = var31 / var25.getScaleFactor();
      MatrixStack var26 = var1;
      var26.push();
      float var30 = var4;
      float var29 = var4;
      float var28 = var4;
      MatrixStack var27 = var1;
      var27.scale(var28, var29, var30);
   }

   public void m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(MatrixStack var1, int var2) {
      MatrixStack var3 = var1;
      var3.pop();
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Box var1, float var2, Vector4f var3) {
      MinecraftClient var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var18 = var17.getWindow();
      float var4 = var18.getHeight();
      MinecraftClient var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var20 = var19.getWindow();
      float var5 = var20.getWidth();
      double var26 = 0.0;
      double var24 = 0.0;
      double var22 = 0.0;
      Vector3d var21 = m$$IAnYy1Pdt097cTQBD5PIgoRwPDyjWlgVL4lvSWIzFeoAjjoTj69OF5PUh2YTBOGvGPSGq6CVODjRr8AD9kmebV8XhrTGbKsmq;
      var21.set(var22, var24, var26);
      double var10001 = var5;
      double var33 = 0.0;
      double var31 = 0.0;
      double var29 = var10001;
      Vector3d var28 = m$$PrqUWs17ZNnSiTIDKKlHVcnzXuZogM87HJtv3OFjLekMXdZqhlAvwJS7Z5SU5xxE5S7WZ3fGNIbwVE1IgB3Dq0fhFdvQL0Q8t;
      var28.set(var29, var31, var33);
      double var10002 = var4;
      double var40 = 0.0;
      double var38 = var10002;
      double var36 = 0.0;
      Vector3d var35 = m$$SMfypE8IEsWpWNI6oINAY3z2nqJDJ5jh6BKA5Y76mBZ3AI7Sq5g150v4NHkceORnCn8E68VxyQAtspncYV4762MTDGYIyIo14;
      var35.set(var36, var38, var40);
      var10001 = var5;
      var10002 = var4;
      double var47 = 0.0;
      double var45 = var10002;
      double var43 = var10001;
      Vector3d var42 = m$$z1EUWAV4ixml7F6zgGhKUfbBZRlv8hiXRyyhFOTnXwXBtdQk3yvOh2wkTZcyGYVVMmPbhsNjv7Zk9eAbyfX7M0TlNvXLmCgSS;
      var42.set(var43, var45, var47);
      m$$ACLFCk5k8Ri1rRdsSVH2rfi9v5Ps9CABKi7eHqXdf37xot2MgTrAoLDcPgnu2rAK66PacWovMAR2NVzXes3ELOpAwtB2u7ymy[0][0] = var1.minX;
      m$$ACLFCk5k8Ri1rRdsSVH2rfi9v5Ps9CABKi7eHqXdf37xot2MgTrAoLDcPgnu2rAK66PacWovMAR2NVzXes3ELOpAwtB2u7ymy[0][1] = var1.minZ;
      m$$ACLFCk5k8Ri1rRdsSVH2rfi9v5Ps9CABKi7eHqXdf37xot2MgTrAoLDcPgnu2rAK66PacWovMAR2NVzXes3ELOpAwtB2u7ymy[1][0] = var1.minX;
      m$$ACLFCk5k8Ri1rRdsSVH2rfi9v5Ps9CABKi7eHqXdf37xot2MgTrAoLDcPgnu2rAK66PacWovMAR2NVzXes3ELOpAwtB2u7ymy[1][1] = var1.maxZ;
      m$$ACLFCk5k8Ri1rRdsSVH2rfi9v5Ps9CABKi7eHqXdf37xot2MgTrAoLDcPgnu2rAK66PacWovMAR2NVzXes3ELOpAwtB2u7ymy[2][0] = var1.maxX;
      m$$ACLFCk5k8Ri1rRdsSVH2rfi9v5Ps9CABKi7eHqXdf37xot2MgTrAoLDcPgnu2rAK66PacWovMAR2NVzXes3ELOpAwtB2u7ymy[2][1] = var1.minZ;
      m$$ACLFCk5k8Ri1rRdsSVH2rfi9v5Ps9CABKi7eHqXdf37xot2MgTrAoLDcPgnu2rAK66PacWovMAR2NVzXes3ELOpAwtB2u7ymy[3][0] = var1.maxX;
      m$$ACLFCk5k8Ri1rRdsSVH2rfi9v5Ps9CABKi7eHqXdf37xot2MgTrAoLDcPgnu2rAK66PacWovMAR2NVzXes3ELOpAwtB2u7ymy[3][1] = var1.maxZ;
      int var6 = 0;

      for (double[] var10 : m$$ACLFCk5k8Ri1rRdsSVH2rfi9v5Ps9CABKi7eHqXdf37xot2MgTrAoLDcPgnu2rAK66PacWovMAR2NVzXes3ELOpAwtB2u7ymy) {
         var10001 = var10[0];
         double var54 = var10[1];
         double var52 = var1.minY;
         double var50 = var10001;
         Vector3d var49 = m$$ZsiGymtsd8lIp9gsLWg12bEJWRdo7SnKoWtJwqD3llTTInh3IceK08J7jTKl6oxNDWCSqCJscXryTy5OaZIkYyYuw7nMRZ4ug;
         var49.set(var50, var52, var54);
         var10001 = var10[0];
         double var61 = var10[1];
         double var59 = var1.maxY;
         double var57 = var10001;
         Vector3d var56 = m$$1qg4rQqgtC6yemOQ5QX8KV7j2HglEDlR7ekIbhBOkGWYwTNOzbBnV72r9nl8EcTQdev39wNOtAyiCiCIyvUQA5QxdN6Cm2dkS;
         var56.set(var57, var59, var61);
         Vector3d var64 = m$$ZsiGymtsd8lIp9gsLWg12bEJWRdo7SnKoWtJwqD3llTTInh3IceK08J7jTKl6oxNDWCSqCJscXryTy5OaZIkYyYuw7nMRZ4ug;
         Vector3d var63 = m$$ZsiGymtsd8lIp9gsLWg12bEJWRdo7SnKoWtJwqD3llTTInh3IceK08J7jTKl6oxNDWCSqCJscXryTy5OaZIkYyYuw7nMRZ4ug;
         if (m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var63, var64)) {
            Vector3d var66 = m$$1qg4rQqgtC6yemOQ5QX8KV7j2HglEDlR7ekIbhBOkGWYwTNOzbBnV72r9nl8EcTQdev39wNOtAyiCiCIyvUQA5QxdN6Cm2dkS;
            Vector3d var65 = m$$1qg4rQqgtC6yemOQ5QX8KV7j2HglEDlR7ekIbhBOkGWYwTNOzbBnV72r9nl8EcTQdev39wNOtAyiCiCIyvUQA5QxdN6Cm2dkS;
            if (m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var65, var66)) {
               Vector3d var10000 = m$$9BnnIaHqDcEVyl7VQ6MbB4idpfuXVE2OfhsA8VrqRWdJBv6gIju7dYiQgcmfBy1JR7daGB5yMA0MQfpdWF3kAv5UAuogyIN7y[var6++];
               Vector3d var68 = m$$1qg4rQqgtC6yemOQ5QX8KV7j2HglEDlR7ekIbhBOkGWYwTNOzbBnV72r9nl8EcTQdev39wNOtAyiCiCIyvUQA5QxdN6Cm2dkS;
               Vector3d var67 = var10000;
               var67.set(var68);
               var10000 = m$$9BnnIaHqDcEVyl7VQ6MbB4idpfuXVE2OfhsA8VrqRWdJBv6gIju7dYiQgcmfBy1JR7daGB5yMA0MQfpdWF3kAv5UAuogyIN7y[var6++];
               Vector3d var70 = m$$ZsiGymtsd8lIp9gsLWg12bEJWRdo7SnKoWtJwqD3llTTInh3IceK08J7jTKl6oxNDWCSqCJscXryTy5OaZIkYyYuw7nMRZ4ug;
               Vector3d var69 = var10000;
               var69.set(var70);
            }
         }
      }

      int var71 = 2139095039;
      float var126 = Float.MAX_VALUE;
      int var72 = -8388609;
      float var127 = -Float.MAX_VALUE;
      int var73 = 2139095039;
      float var128 = Float.MAX_VALUE;
      int var74 = -8388609;
      float var129 = -Float.MAX_VALUE;

      for (Vector3d var14 : m$$9BnnIaHqDcEVyl7VQ6MbB4idpfuXVE2OfhsA8VrqRWdJBv6gIju7dYiQgcmfBy1JR7daGB5yMA0MQfpdWF3kAv5UAuogyIN7y) {
         float var15 = (float)var14.x;
         float var16 = (float)var14.y;
         float var76 = var15;
         float var75 = var126;
         var126 = Math.min(var75, var76);
         float var78 = var15;
         float var77 = var127;
         var127 = Math.max(var77, var78);
         float var80 = var16;
         float var79 = var128;
         var128 = Math.min(var79, var80);
         float var82 = var16;
         float var81 = var129;
         var129 = Math.max(var81, var82);
      }

      GameRenderer var83 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var84 = var83.getCamera();
      Vec3d var130 = var84.getCameraPos();
      Box var86 = var1;
      Vec3d var85 = var130;
      Vec3d var131 = MioType0725.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var85, var86);
      Vec3d var88 = var130;
      Vec3d var87 = var131;
      double var132 = var87.distanceTo(var88);
      long var89 = 4598175219545276416L;
      if (var132 < 0.25) {
         int var91 = 1065353216;
         long var92 = 4598175219545276416L;
         float var133 = 1.0F - (float)(var132 / 0.25);
         float var96 = 0.0F;
         float var95 = var126;
         float var94 = var133;
         var126 = MathHelper.lerp(var94, var95, var96);
         float var99 = 0.0F;
         float var98 = var128;
         float var97 = var133;
         var128 = MathHelper.lerp(var97, var98, var99);
         float var102 = var5;
         float var101 = var127;
         float var100 = var133;
         var127 = MathHelper.lerp(var100, var101, var102);
         float var105 = var4;
         float var104 = var129;
         float var103 = var133;
         var129 = MathHelper.lerp(var103, var104, var105);
      }

      if (!(var127 < 0.0F) && !(var126 > var5) && !(var129 < 0.0F) && !(var128 > var4)) {
         int var106 = 1065353216;
         float var142 = var2 + 1.0F;
         float var109 = var5;
         float var108 = var142;
         float var107 = var126;
         float var140 = (int)Math.clamp(var107, var108, var109);
         float var112 = var4;
         float var111 = var2;
         float var110 = var128;
         float var143 = (int)Math.clamp(var110, var111, var112);
         int var113 = 1065353216;
         float var116 = var5 - var2;
         float var115 = 1.0F;
         float var114 = var127;
         float var10003 = (int)Math.clamp(var114, var115, var116);
         float var119 = var4;
         float var118 = var2;
         float var117 = var129;
         float var124 = (int)Math.clamp(var117, var118, var119);
         float var123 = var10003;
         float var122 = var143;
         float var121 = var140;
         Vector4f var120 = var3;
         var120.set(var121, var122, var123, var124);
         return true;
      } else {
         return false;
      }
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vector3d var0, Vector3d var1) {
      float var2 = (float)(var0.x - m$$bDPBfByBpZiLLfXSLPiiOiG2vWMNvASwEzcW2d2ikmhriMsKdq1hVNsbWNHkb26e0VEOSE9PIpJgFRS2JNPTJTij9Sd1NaM4B.x);
      float var3 = (float)(var0.y - m$$bDPBfByBpZiLLfXSLPiiOiG2vWMNvASwEzcW2d2ikmhriMsKdq1hVNsbWNHkb26e0VEOSE9PIpJgFRS2JNPTJTij9Sd1NaM4B.y);
      float var4 = (float)(var0.z - m$$bDPBfByBpZiLLfXSLPiiOiG2vWMNvASwEzcW2d2ikmhriMsKdq1hVNsbWNHkb26e0VEOSE9PIpJgFRS2JNPTJTij9Sd1NaM4B.z);
      int var38 = 1065353216;
      float var43 = 1.0F;
      float var42 = var4;
      float var41 = var3;
      float var40 = var2;
      Vector4f var39 = m$$9M8hXDUbNC7eyEOGPgvXd6waIMuvooOsK1qsa4jFQ0qkOFHciTvERZB9A1sFa29WgBRUJtrAOjM8NIqZ1YkBHaZt0IdfBy7Cw;
      var39.set(var40, var41, var42, var43);
      Vector4f var45 = m$$9M8hXDUbNC7eyEOGPgvXd6waIMuvooOsK1qsa4jFQ0qkOFHciTvERZB9A1sFa29WgBRUJtrAOjM8NIqZ1YkBHaZt0IdfBy7Cw;
      Matrix4f var44 = m$$GrnuwPlzTcnbK3yGoEobOXxZxq6MYAR8TqOqtrPeUZDkUXJuuG4jYJGONZmlvRyUiCedZ2Xzr2cHEmKebmqBe9IGzno03Jj7e;
      var44.transform(var45);
      boolean var5 = m$$9M8hXDUbNC7eyEOGPgvXd6waIMuvooOsK1qsa4jFQ0qkOFHciTvERZB9A1sFa29WgBRUJtrAOjM8NIqZ1YkBHaZt0IdfBy7Cw.w <= 0.0F;
      int var46 = 1065353216;
      float var6 = 1.0F / m$$9M8hXDUbNC7eyEOGPgvXd6waIMuvooOsK1qsa4jFQ0qkOFHciTvERZB9A1sFa29WgBRUJtrAOjM8NIqZ1YkBHaZt0IdfBy7Cw.w;
      float var7 = m$$9M8hXDUbNC7eyEOGPgvXd6waIMuvooOsK1qsa4jFQ0qkOFHciTvERZB9A1sFa29WgBRUJtrAOjM8NIqZ1YkBHaZt0IdfBy7Cw.x * var6;
      float var8 = m$$9M8hXDUbNC7eyEOGPgvXd6waIMuvooOsK1qsa4jFQ0qkOFHciTvERZB9A1sFa29WgBRUJtrAOjM8NIqZ1YkBHaZt0IdfBy7Cw.y * var6;
      if (var5) {
         var7 = -var7;
         var8 = -var8;
      }

      MinecraftClient var47 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var48 = var47.getWindow();
      int var9 = var48.getWidth();
      MinecraftClient var49 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var50 = var49.getWindow();
      int var10 = var50.getHeight();
      double var10000 = var7;
      long var51 = 4602678819172646912L;
      var10000 *= 0.5;
      long var53 = 4602678819172646912L;
      double var11 = (var10000 + 0.5) * var9;
      long var55 = 4607182418800017408L;
      double var10001 = var8;
      long var57 = 4602678819172646912L;
      var10001 *= 0.5;
      long var59 = 4602678819172646912L;
      double var13 = (1.0 - (var10001 + 0.5)) * var10;
      boolean var15 = var5 || var11 < 0.0 || var11 > var9 || var13 < 0.0 || var13 > var10;
      if (var15) {
         var10000 = var9;
         long var61 = 4611686018427387904L;
         double var16 = var10000 / 2.0;
         var10000 = var10;
         long var63 = 4611686018427387904L;
         double var18 = var10000 / 2.0;
         short var95 = 26820;
         double var20 = var11 - var16;
         long var99 = 6134300751616129723L;
         double var22 = var13 - var18;
         double var67 = var20;
         double var65 = var22;
         double var24 = Math.atan2(var65, var67);
         double var69 = var24;
         double var26 = Math.cos(var69);
         double var71 = var24;
         double var28 = Math.sin(var71);
         long var73 = -4595641944754880512L;
         double var30 = -25.0;
         double var32 = var16 - var30;
         double var34 = var18 - var30;
         double var75 = var26;
         var10000 = Math.abs(var75) * var34;
         double var77 = var28;
         if (var10000 > Math.abs(var77) * var32) {
            double var79 = var26;
            var10000 = var32 / Math.abs(var79);
         } else {
            double var81 = var28;
            var10000 = var34 / Math.abs(var81);
         }

         double var36 = var10000;
         var11 = var16 + var26 * var36;
         var13 = var18 + var28 * var36;
      }

      double var10003;
      if (var5) {
         long var83 = 4607182418800017408L;
         var10003 = 1.0;
      } else {
         var10003 = m$$9M8hXDUbNC7eyEOGPgvXd6waIMuvooOsK1qsa4jFQ0qkOFHciTvERZB9A1sFa29WgBRUJtrAOjM8NIqZ1YkBHaZt0IdfBy7Cw.z * var6;
      }

      double var90 = var10003;
      double var88 = var13;
      double var86 = var11;
      Vector3d var85 = var1;
      var85.set(var86, var88, var90);
      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "Bw\u0010P\ttL~WX\u000eo\u0001\u007f\u001a\u0019%XXW[Q+-`\u007f{\u000e\f\\@vo[.#\u0019UZV\u0019J]%IIUuMaVk)^atXz\"Tm%KW\"TwVYW\u0001H\\sjz!LjeW\u0005-R~pU|*,\u001duVkVB[BtQ\u0007}\u001bG\tp,~{+{p!";
      g[1] = long.class;
      h[1] = "java/lang/Long";
      g[2] = int.class;
      h[2] = "java/lang/Integer";
      g[3] = "\u001be{\u0014[^\u0019{2wPE\u0006~d\u000eW";
      g[4] = "K\">0i\u0003I<wSb\u0018V9!*e\u000f";
      g[5] = "\r)7\"hO\u0006&&m\u0000O\b)5";
      g[6] = float.class;
      h[6] = "java/lang/Float";
      g[7] = "F\u0005Q\u001a\bjF\u0005FF\u0004e\\NFX\u0004p[?\u0014\u0004Q2";
      g[8] = "4T\u001ejiJ4T\t6eE.\u001f\t(eP)nYu4";
      g[9] = ":nq\u001a.c:nfF\"l %fX\"y'T1\u0001{=phiU0y\u000b?3\u0002v";
      g[10] = "($\u000bOd~($\u001c\u0013hq2o\u001c\rhd5\u001eKP1#";
      g[11] = "\u0016*=\u0000y\u0005\u0016**\\u\n\fa*Bu\u001f\u000b\u0010{\u001a'";
      g[12] = "\u0000b%z&\u001b\u0000b2&*\u0014\u001a)28*\u0001\u001dXeasE";
      g[13] = void.class;
      h[13] = "java/lang/Void";
      g[14] = "\n0Wt6p\n0@(:\u007f\u0010{@6:j\u0017\n\u0014ol";
      g[15] = "Au.Y-ECkg!\"IZh;D#";
      g[16] = double.class;
      h[16] = "java/lang/Double";
      g[17] = "d\u001e\nN^1o\u0011\u001b\u0001=<z\u0017";
      g[18] = "r\u0010([.\u000bp\u000ea#!\u0007i\r=F \u0007";
      g[19] = "oc\u0016<u6oc\u0001`y9u(\u0001~y,rYQ'+m";
      g[20] = "O<K:>EA5\f29^\f4As\u0007n\u0015\u001b4\u0001\u0018Xm1T:\"Cd!\u000ff1{J\u0014T#\"SJi\u0007\u0019\u0004Rsn\u001c$/~[\u00156;\u001b\u0018x1V\u0006\u001bYV\u0010.\u001d:Sd8 \u0019\u000fXR V\u000f6ne:5\u0011\u001dlZ;P\u000f=}{h06<NA\u000e7\u0004\u0015dQn\u0003\u001a9";
      g[21] = "Q(97$0Q(.k(?Kc.u(*L\u0012\u007f*q";
      g[22] = "GY[.vsLVJa\u001cpXZA*";
      g[23] = "Qeo:vQS{&By]Jxz z";
      g[24] = "\u0015d_\n'N\u001bm\u0018\u0002 UVlUC\u001aq\u0014ME\u0000\u0000M\u001aw@!\u0016C\u0013R\u0004R\u0007\u0018Ms\t\u000e r07\u0007\u0011xrO0\u001aT~`OD92!{\u0013v+S\rX\u001ax\u0018#\u0000v\u0019D\u0015^\u0004F,95%\u0001h\u001bn7-}s>E0#\"s<2\u0017+}{\u0017sCS\u0005L\u0001R8\u000b\u0018";
      g[25] = boolean.class;
      h[25] = "java/lang/Boolean";
      g[26] = "/8\r\r\u000fs$7\u001cBn}/<\u0018\u0018";
      g[27] = "C\u001cP\u0011?\u0017\u0015\\XP\u0007\tG\u00105\u0007<\u0016CSO\by\u0013Dl\\\u001bb\b\u0012\t\n[jI*";
      g[28] = "\u0019\u000ea9\u0019S\u001e\u0016 6#\f\u0018\u000f9?O>LMec\u0012iI\u000b+3QVK\u00152!#U\r\u00012*\u001cW\u0013\u0018 X\u001f\u0011\u0007\u0018+g\u001d\u000f\u001e\nYd[\u001b\u001e\u0001ffE\u0002\fs";
      g[29] = "\u0005\u0019(sXDR\u000elr5\u0007R\u001d\u00162X\u0018\u0004\u0013/3D\u0011\u0007a,q\u000b\u0006RY{fO\u0007?";
      g[30] = "IGC}&|NA\u0019.\u0019!\u0014]1se;.F5v~)\u000e!B`'>\u001fS\u001dsd r\u001d\u0003`r2M\u001f\u001dy`@";
      g[31] = "3\u0004OVn,3\t\u0017[WrcE\u0010M;@2\u0005A\u0017W.|\u0007\u000eG%qoD\u0010*";
      g[32] = "h\u0012Z)`5,P\f2\\\"8\u0014\u000240\u0010lU_j\\z/P\u0018o.>m\u0006\u0003S";
      g[33] = "Rf\u001b\u0003%-Zv\u0019\u0004\u001d*Svx\u0012,-]6\u0007\u001ff8G\r\u0012Is'\u0002r\u001f\u0003f=9";
      g[34] = "RL\u00157\u0011_^[W\u0007\"kOm9f\u001b@T\u00012:IQwc,8)vPX\u0013bH\u0012w[\u001avHvw\u0006\bN+^ilUx)fzU\u0003z\u0014m\tVTI\u001daPs\u0012K\nvXa4_\u000bpg\r\"C\u0015o\b^\u0012u\u001e\u0013t[5W6A\u000em3G\u001bepLQG\u0000O{|h>OT\u000fV\u0015v\u0012\u001eS<QuNQZN\u000ef\rO7";
      g[35] = "IK^\u0013R)IF\u0006\u001ekw\u0019\n\u0001\b\u0007EHJQWk+\u0006H\u001f\u0002\u0019t\u0015\u000b\u0001o";
      g[36] = "\u0014e\u001b\u0005l5\u001cu\u0019\u0002T2\u0003g\u001eDT1N`\u001cE+<\u0004u\u0006~>j\u0011jC\u00013 \u0004px\u0014e5\u001b5\u0007\u0019/ \u0001\u000e";
      g[37] = "4\f4~\topNbe5xd\nlcYJ3L24\u000e\u001d4K3x\f&4Fku5";
      g[38] = "\u0007db\u007fOrQ$j>wl\u0003h\u0007oFy\n/xb\fl\u0010\u0014m4\u0019sUk`~\fin~6k\u0013,\u0011s|~\t\u0017\u0007db\u007fOrQ$j>w";
      g[39] = "J|M5Q|U{\u00151i9Hb$2\u00110Nl\u001b0\u000f)\\\u001e\u0018v\u001b)W!\u001ah\u0002;%\"\\|\u00020\u001a Be\u0010B\u0019fVe\u001b}\u001bxOwi-Gw\u001f6W2@/\u001b\u000e";
      g[40] = "N\u0014_Mn0P\u000e_NW0\rBfw\u0006>sS\\k14A\rSW6(o?cR\u001b/}\u0000\u0006Z*om%cK\u001b3Y\u0007BH\u001e\u001eN+C\f6)\\<\u0002Jn*J<\u000bh2\u0010j?x\u000f\f)\u001e\u0013[h=8f5Kn\u0007\f{\u000b|\\4\u0007Z+]n+\u000eO\u0010A\bh\u0013k\u000f\u007f7>%D\u0014\u0002RheLU:^'0[V_\bg8\u001anZF>?E\u0012DG4o!";
      g[41] = "+]uw\f\u0005xB/|s\fvC%j\u001f>!\u0005t5Ni'G7f\u0001V%Y.tsUcM.\u007fLW}T<\rO\u0011iT72M\u000fpFE<\u001c\u0012fE;rNYq?";
      g[42] = "s#=1\u001f\u0010{3?6'\u0015|!;2'B`:58\u0018@~#'J\u001b\u0006j#,u\u0019\u0018s1^v_\fs:atA\u0015aHb2U\u0015jw`,L\u0007\u0018";
      g[43] = "\u001bGOM^hHX\u0015F!aFY\u001fPMS\u0011\u001fN\u000f\u0010\u0004\u001aJ\u0004J[zT\u0018O]!";
      g[44] = "`[kr/gc\u00195wA~2[7q-Lf\u001fm,A$#\u001b3x='aE6\u0016+*1Cli&`$YW";
      g[45] = "s9#\u0005@{{)!\u0002xpq\"@B\u0000gs \u007f@\u001e~aR|\u0006\n~jm~\u0018\u0013l\u0018n8\f\u0013g'l&\u0015\u0001\u0015";
      g[46] = "(=I\u0012+h -K\u0015\u0013c\"0*Ukt($\u0015Wum:V\u0016\u0011am1i\u0014\u000fx\u007fCjR\u001bxt|hL\u0002j\u0006";
      g[47] = "dR^\u0012f\u00053E\u001a\u0013\u000bX#N`SfYeXYRzPf*Z\u00105G3\u0012\r\u0007qF^\u0010\u0018VqPfG\u000f\u0012p=";
      g[48] = "h;Xq\u000f6`+Zv7#b6;`\u00066gkDmL#}PQ;Y<8/\\qL&\u0003";
      g[49] = "\u0002~v\r}!\nnt\nE$\u000en\u0015\u001ct!\r.j\u0011>4\u0017\u0015\u007fG++Rjr\r>1i";
      g[50] = "TlZ\u000fA\u0001\u0013y\u0002\u0015&^\u0007o\u0003\u0019JlP(\\@\u001f;Pk]\u0004K\u0003\u0007|\u0019\u0005&";
      g[51] = "!vR\fIIofW\u001eqSr{M\u0002\u001da >\u0014XO6 {\u0011\u0001\u001fJ#9O\u0004q";
      g[52] = "_K\u0003\u0005HQ_F[\bq\u000f\u000f\n\\\u001e\u001d=^K\u0004FqS\u0010HB\u0014\u0003\f\u0003\u000b\\y";
      g[53] = "O&F\u001aj&Sw\u000eYV:\u000edE\u00151#n\u0010z\u0016\u0014\u0007X\u0015y:lb{\u0012@\r\b.{$@%\t0H$c&(cN\u0002^-\u001c\u000fY(\u00045.4M\u0006P\u0000*!`(Z\u001dk%d4\u0002_+e^\u0010\u0005;.\u0012Z3\u0005+\u0012$H4Z\t8\u0015f!b^\u0013\u000e\u001fwR\u001f;1S\u0005mdi#\u001e,Q\u0018ja@)?\t,aFuQ\u001eo>_H\u0000\u0018j;L4\u0003Z4>\"";
      g[54] = "q\u001dB\u0001O/&\n\u0006\u0000\"k1\f\u001a\u0000Lp1\u0000|\u0014@~p]B\u000bG&te\u0013\u0019K,s[\f\u001e\u0013(K";
      g[55] = "bC!N\n/1\\{Eu&?]qS\u0019\u0014h\u001b \fNCcNjI\u000f=-\u001c!^u";
      g[56] = "z~v(\b\u001fnw-(tE~h*4\u0018w*%vjD -e5:L_cu0(t";
      g[57] = "D\tDk-$\u0017\u0016\u001e`R-\u0019\u0017\u0014v>\u001fNPK/jHJ\u0014M`5r\r\u0001\u0015zR";
      g[58] = "z\\\"of4wC9r[-sD.E:5o~&C<4~F,\u000fbvo\u001a+r*+%FAej'p\u0019>h 2j\"";
   }

   static {
      long[] var19 = new long[]{
         7981992355597150314L,
         3607205127801933062L,
         -3331982937937934064L,
         -2045927319482647935L,
         2712836981066647955L,
         4100289788676313958L,
         8730764653520031253L,
         -3769424922377424627L,
         6732547127090842763L,
         7415165697658165148L,
         -1721679957409779322L,
         -154598047916847566L,
         7677971562407266135L,
         5277889287978772968L,
         -4248441463362164179L,
         2334367730571020036L,
         -2518153729043720527L,
         -5717625603166449425L,
         3829972351490555909L,
         -7479743948224164876L,
         -2500435067763464762L,
         3876972341406528566L,
         914804826001614077L,
         3830460007607003749L,
         -6995122770966713445L,
         -78088615107983478L,
         6574281648104542322L,
         -2222078048124141521L,
         8086372850552141269L,
         -2249337111370267333L,
         4011201556191553301L,
         6400773440591802232L,
         -845077025506763133L,
         -4232254502303110444L,
         1154545678988212659L,
         -1967269368982559500L,
         1873034959224788793L,
         -7543909426992615998L,
         7237793611672899526L,
         5874437932721380726L,
         -4012117627221794026L,
         8541782548138673942L,
         6695460335523983757L,
         -3494326347613827979L,
         -589819794506916602L,
         -8405496562331009409L,
         6191419099615123522L,
         -1863951623021001859L,
         47439787134344683L,
         -451393984950668210L,
         56926852825776477L,
         -2882890041427665786L,
         -4456332015022414567L
      };
      c = var19;
      Integer[] var20 = new Integer[53];
      d = var20;
      long[] var21 = new long[]{
         1475244727281803768L,
         2135577424487227696L,
         4445651392300467382L,
         2426833188614653592L,
         7467606946656540384L,
         -7703290578456429893L,
         4997418551768453453L,
         8310139683640087134L,
         4999879284570146677L,
         1099763579387831136L,
         258029994656875533L,
         8268508166083242022L
      };
      e = var21;
      Long[] var22 = new Long[12];
      f = var22;
      Object[] var23 = new Object[]{
         "Bw\u0010P\ttL~WX\u000eo\u0001\u007f\u001a\u0019%XXW[Q+-`\u007f{\u000e\f\\@vo[.#\u0019UZV\u0019J]%IIUuMaVk)^atXz\"Tm%KW\"TwVYW\u0001H\\sjz!LjeW\u0005-R~pU|*,\u001duVkVB[BtQ\u0007}\u001bG\tp,~{+{p!",
         long.class,
         int.class,
         "\u001be{\u0014[^\u0019{2wPE\u0006~d\u000eW",
         "K\">0i\u0003I<wSb\u0018V9!*e\u000f",
         "\r)7\"hO\u0006&&m\u0000O\b)5",
         float.class,
         "F\u0005Q\u001a\bjF\u0005FF\u0004e\\NFX\u0004p[?\u0014\u0004Q2",
         "4T\u001ejiJ4T\t6eE.\u001f\t(eP)nYu4",
         ":nq\u001a.c:nfF\"l %fX\"y'T1\u0001{=phiU0y\u000b?3\u0002v",
         "($\u000bOd~($\u001c\u0013hq2o\u001c\rhd5\u001eKP1#",
         "\u0016*=\u0000y\u0005\u0016**\\u\n\fa*Bu\u001f\u000b\u0010{\u001a'",
         "\u0000b%z&\u001b\u0000b2&*\u0014\u001a)28*\u0001\u001dXeasE",
         void.class,
         "\n0Wt6p\n0@(:\u007f\u0010{@6:j\u0017\n\u0014ol",
         "Au.Y-ECkg!\"IZh;D#",
         double.class,
         "d\u001e\nN^1o\u0011\u001b\u0001=<z\u0017",
         "r\u0010([.\u000bp\u000ea#!\u0007i\r=F \u0007",
         "oc\u0016<u6oc\u0001`y9u(\u0001~y,rYQ'+m",
         "O<K:>EA5\f29^\f4As\u0007n\u0015\u001b4\u0001\u0018Xm1T:\"Cd!\u000ff1{J\u0014T#\"SJi\u0007\u0019\u0004Rsn\u001c$/~[\u00156;\u001b\u0018x1V\u0006\u001bYV\u0010.\u001d:Sd8 \u0019\u000fXR V\u000f6ne:5\u0011\u001dlZ;P\u000f=}{h06<NA\u000e7\u0004\u0015dQn\u0003\u001a9",
         "Q(97$0Q(.k(?Kc.u(*L\u0012\u007f*q",
         "GY[.vsLVJa\u001cpXZA*",
         "Qeo:vQS{&By]Jxz z",
         "\u0015d_\n'N\u001bm\u0018\u0002 UVlUC\u001aq\u0014ME\u0000\u0000M\u001aw@!\u0016C\u0013R\u0004R\u0007\u0018Ms\t\u000e r07\u0007\u0011xrO0\u001aT~`OD92!{\u0013v+S\rX\u001ax\u0018#\u0000v\u0019D\u0015^\u0004F,95%\u0001h\u001bn7-}s>E0#\"s<2\u0017+}{\u0017sCS\u0005L\u0001R8\u000b\u0018",
         boolean.class,
         "/8\r\r\u000fs$7\u001cBn}/<\u0018\u0018",
         "C\u001cP\u0011?\u0017\u0015\\XP\u0007\tG\u00105\u0007<\u0016CSO\by\u0013Dl\\\u001bb\b\u0012\t\n[jI*",
         "\u0019\u000ea9\u0019S\u001e\u0016 6#\f\u0018\u000f9?O>LMec\u0012iI\u000b+3QVK\u00152!#U\r\u00012*\u001cW\u0013\u0018 X\u001f\u0011\u0007\u0018+g\u001d\u000f\u001e\nYd[\u001b\u001e\u0001ffE\u0002\fs",
         "\u0005\u0019(sXDR\u000elr5\u0007R\u001d\u00162X\u0018\u0004\u0013/3D\u0011\u0007a,q\u000b\u0006RY{fO\u0007?",
         "IGC}&|NA\u0019.\u0019!\u0014]1se;.F5v~)\u000e!B`'>\u001fS\u001dsd r\u001d\u0003`r2M\u001f\u001dy`@",
         "3\u0004OVn,3\t\u0017[WrcE\u0010M;@2\u0005A\u0017W.|\u0007\u000eG%qoD\u0010*",
         "h\u0012Z)`5,P\f2\\\"8\u0014\u000240\u0010lU_j\\z/P\u0018o.>m\u0006\u0003S",
         "Rf\u001b\u0003%-Zv\u0019\u0004\u001d*Svx\u0012,-]6\u0007\u001ff8G\r\u0012Is'\u0002r\u001f\u0003f=9",
         "RL\u00157\u0011_^[W\u0007\"kOm9f\u001b@T\u00012:IQwc,8)vPX\u0013bH\u0012w[\u001avHvw\u0006\bN+^ilUx)fzU\u0003z\u0014m\tVTI\u001daPs\u0012K\nvXa4_\u000bpg\r\"C\u0015o\b^\u0012u\u001e\u0013t[5W6A\u000em3G\u001bepLQG\u0000O{|h>OT\u000fV\u0015v\u0012\u001eS<QuNQZN\u000ef\rO7",
         "IK^\u0013R)IF\u0006\u001ekw\u0019\n\u0001\b\u0007EHJQWk+\u0006H\u001f\u0002\u0019t\u0015\u000b\u0001o",
         "\u0014e\u001b\u0005l5\u001cu\u0019\u0002T2\u0003g\u001eDT1N`\u001cE+<\u0004u\u0006~>j\u0011jC\u00013 \u0004px\u0014e5\u001b5\u0007\u0019/ \u0001\u000e",
         "4\f4~\topNbe5xd\nlcYJ3L24\u000e\u001d4K3x\f&4Fku5",
         "\u0007db\u007fOrQ$j>wl\u0003h\u0007oFy\n/xb\fl\u0010\u0014m4\u0019sUk`~\fin~6k\u0013,\u0011s|~\t\u0017\u0007db\u007fOrQ$j>w",
         "J|M5Q|U{\u00151i9Hb$2\u00110Nl\u001b0\u000f)\\\u001e\u0018v\u001b)W!\u001ah\u0002;%\"\\|\u00020\u001a Be\u0010B\u0019fVe\u001b}\u001bxOwi-Gw\u001f6W2@/\u001b\u000e",
         "N\u0014_Mn0P\u000e_NW0\rBfw\u0006>sS\\k14A\rSW6(o?cR\u001b/}\u0000\u0006Z*om%cK\u001b3Y\u0007BH\u001e\u001eN+C\f6)\\<\u0002Jn*J<\u000bh2\u0010j?x\u000f\f)\u001e\u0013[h=8f5Kn\u0007\f{\u000b|\\4\u0007Z+]n+\u000eO\u0010A\bh\u0013k\u000f\u007f7>%D\u0014\u0002RheLU:^'0[V_\bg8\u001anZF>?E\u0012DG4o!",
         "+]uw\f\u0005xB/|s\fvC%j\u001f>!\u0005t5Ni'G7f\u0001V%Y.tsUcM.\u007fLW}T<\rO\u0011iT72M\u000fpFE<\u001c\u0012fE;rNYq?",
         "s#=1\u001f\u0010{3?6'\u0015|!;2'B`:58\u0018@~#'J\u001b\u0006j#,u\u0019\u0018s1^v_\fs:atA\u0015aHb2U\u0015jw`,L\u0007\u0018",
         "\u001bGOM^hHX\u0015F!aFY\u001fPMS\u0011\u001fN\u000f\u0010\u0004\u001aJ\u0004J[zT\u0018O]!",
         "`[kr/gc\u00195wA~2[7q-Lf\u001fm,A$#\u001b3x='aE6\u0016+*1Cli&`$YW",
         "s9#\u0005@{{)!\u0002xpq\"@B\u0000gs \u007f@\u001e~aR|\u0006\n~jm~\u0018\u0013l\u0018n8\f\u0013g'l&\u0015\u0001\u0015",
         "(=I\u0012+h -K\u0015\u0013c\"0*Ukt($\u0015Wum:V\u0016\u0011am1i\u0014\u000fx\u007fCjR\u001bxt|hL\u0002j\u0006",
         "dR^\u0012f\u00053E\u001a\u0013\u000bX#N`SfYeXYRzPf*Z\u00105G3\u0012\r\u0007qF^\u0010\u0018VqPfG\u000f\u0012p=",
         "h;Xq\u000f6`+Zv7#b6;`\u00066gkDmL#}PQ;Y<8/\\qL&\u0003",
         "\u0002~v\r}!\nnt\nE$\u000en\u0015\u001ct!\r.j\u0011>4\u0017\u0015\u007fG++Rjr\r>1i",
         "TlZ\u000fA\u0001\u0013y\u0002\u0015&^\u0007o\u0003\u0019JlP(\\@\u001f;Pk]\u0004K\u0003\u0007|\u0019\u0005&",
         "!vR\fIIofW\u001eqSr{M\u0002\u001da >\u0014XO6 {\u0011\u0001\u001fJ#9O\u0004q",
         "_K\u0003\u0005HQ_F[\bq\u000f\u000f\n\\\u001e\u001d=^K\u0004FqS\u0010HB\u0014\u0003\f\u0003\u000b\\y",
         "O&F\u001aj&Sw\u000eYV:\u000edE\u00151#n\u0010z\u0016\u0014\u0007X\u0015y:lb{\u0012@\r\b.{$@%\t0H$c&(cN\u0002^-\u001c\u000fY(\u00045.4M\u0006P\u0000*!`(Z\u001dk%d4\u0002_+e^\u0010\u0005;.\u0012Z3\u0005+\u0012$H4Z\t8\u0015f!b^\u0013\u000e\u001fwR\u001f;1S\u0005mdi#\u001e,Q\u0018ja@)?\t,aFuQ\u001eo>_H\u0000\u0018j;L4\u0003Z4>\"",
         "q\u001dB\u0001O/&\n\u0006\u0000\"k1\f\u001a\u0000Lp1\u0000|\u0014@~p]B\u000bG&te\u0013\u0019K,s[\f\u001e\u0013(K",
         "bC!N\n/1\\{Eu&?]qS\u0019\u0014h\u001b \fNCcNjI\u000f=-\u001c!^u",
         "z~v(\b\u001fnw-(tE~h*4\u0018w*%vjD -e5:L_cu0(t",
         "D\tDk-$\u0017\u0016\u001e`R-\u0019\u0017\u0014v>\u001fNPK/jHJ\u0014M`5r\r\u0001\u0015zR",
         "z\\\"of4wC9r[-sD.E:5o~&C<4~F,\u000fbvo\u001a+r*+%FAej'p\u0019>h 2j\""
      };
      g = var23;
      String[] var24 = new String[59];
      var24[1] = "java/lang/Long";
      var24[2] = "java/lang/Integer";
      var24[6] = "java/lang/Float";
      var24[13] = "java/lang/Void";
      var24[16] = "java/lang/Double";
      var24[25] = "java/lang/Boolean";
      h = var24;
      short var10000 = 7172;
      long var10001 = 5874008564285911081L;

      for (int var16 = 0; var16 < m$$9BnnIaHqDcEVyl7VQ6MbB4idpfuXVE2OfhsA8VrqRWdJBv6gIju7dYiQgcmfBy1JR7daGB5yMA0MQfpdWF3kAv5UAuogyIN7y.length; var16++) {
         m$$9BnnIaHqDcEVyl7VQ6MbB4idpfuXVE2OfhsA8VrqRWdJBv6gIju7dYiQgcmfBy1JR7daGB5yMA0MQfpdWF3kAv5UAuogyIN7y[var16] = new Vector3d();
      }
   }
}
