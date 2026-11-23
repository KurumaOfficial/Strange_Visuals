package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class MioType0192 implements MioContract1416 {
   private static final Matrix4f m$$pbGWU2JWLSa6g0TFr2F9meUrPWl2RGyTHUiC70eRdrur9Ti3iwdmXIaM57AifVpRLADoaqSvNBFwMnOoRpYLGn4aJQbXVVivb = new Matrix4f();
   private static final Matrix4f m$$d5KZhdDRT2fWTESTZIaWjiUPiJ8RkB3Q8eeNN6bEJzF513RWBiDUwsUIvzIZdsx8t2vzeNxe9BgbKIjXMw5MwEvqKLlFBrpsu = new Matrix4f();
   private static final Vector3f m$$wc8W9nfkr5vuxq8P9lshwVBzbml5jA5UtI9auGUBdgu6Xw2SZLbmwvFZjjRrVUkmUkY2LNePa4RMdSOfsWspxkPvosbQBRLhg = new Vector3f();
   private static final Vector2f m$$0Ln8k3tPmFQRARwUgj7uImKfDW8CViAhfNcxM40zXM2iuXRJlISMlHQ4looc1e2IniGWJxt23u6PMOmxs6bTXH0NrIQzZ1fXR = new Vector2f();
   private static final Vector2f m$$C0Fm8kDE2uMehUdnMLgKtZumZF0yj4O9s2g3wG8IW7PSq1jyn4GoW1cXdDhe9F2hMiGInxyc58vO3DIHKwlTvELQil4VSKSBn = new Vector2f();
   private static final Vector4f m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY = new Vector4f();
   private static final Vector3f m$$6gfGYsLuJFscVxZJBNclVJASMy6JoLT3AGWKqDD3FXEw0uuv52imrWCjSordquOqyhqebS6UwlkGXshJr5MPHZTVT4MDAt3id = new Vector3f();
   private static int m$$ee4H6V3FCDtUV728wKOHG4xI30hHDxA8TRvtK57uh3ywskxGkY7BYRUU72ts2C6mqskIXQfDXV2sPyWLE3gQhiJmZ0haUPVCK;
   private static boolean m$$DH2n1Z2t4SQWHTSgkIpS3fkCxv1RLVJaSYebuHn2OkozxqQcywyuCE502qy4XUWN5PRX98nGBCn61qrQZdtpMFMN3nnQnBWr9;
   static final MioType0138 m$$yDd8nff7X65WnHDKMFnIxvT05U8Vc1ilUA0bFcpaJDdyALIACt4Jugrbb5sLAZ2zahOhTvGRQxahRh6hjc9BV5bLSKpna8VnD = MioType0138.m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn();
   static MatrixStack m$$XCmOKYPEkDtR0Kw46EpqiyM0P6nRgHMD4um98zoBXugABxI12mYVRhQu5fhJCAaJm6O1wNc1pDLSn744283Ga8PV4GxUBFkIN;
   static float m$$Hmng5ODVHBgs1fu396fNeUDN0vzqldGY9h2JTm6Q4OM0vEPvNYWsMAVVW56rzmck5nsbjgEDOAs52H6GdhKKE6HByoamqJ6z2;
   private static int protectionSeed;

   public static void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MatrixStack var0) {
      m$$pbGWU2JWLSa6g0TFr2F9meUrPWl2RGyTHUiC70eRdrur9Ti3iwdmXIaM57AifVpRLADoaqSvNBFwMnOoRpYLGn4aJQbXVVivb.set(
            MioType0910.m$$qoaEszaCJYHblnU6GS9D3BJ8E4A8Vvo1vDwnh6pd2Ns2NNOc0WpEVhQKZgNyTs4PawIB9Koxqg4APao45C5FBkHKHqMGf3T1O
         )
         .mul(var0.peek().getPositionMatrix());
      m$$d5KZhdDRT2fWTESTZIaWjiUPiJ8RkB3Q8eeNN6bEJzF513RWBiDUwsUIvzIZdsx8t2vzeNxe9BgbKIjXMw5MwEvqKLlFBrpsu.set(
            m$$pbGWU2JWLSa6g0TFr2F9meUrPWl2RGyTHUiC70eRdrur9Ti3iwdmXIaM57AifVpRLADoaqSvNBFwMnOoRpYLGn4aJQbXVVivb
         )
         .invert();
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1208 var0, float var1) {
      m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var0.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7(), var1
      );
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MatrixStack var0, float var1) {
      m$$yDd8nff7X65WnHDKMFnIxvT05U8Vc1ilUA0bFcpaJDdyALIACt4Jugrbb5sLAZ2zahOhTvGRQxahRh6hjc9BV5bLSKpna8VnD.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         DrawMode.LINES, VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH
      );
      m$$XCmOKYPEkDtR0Kw46EpqiyM0P6nRgHMD4um98zoBXugABxI12mYVRhQu5fhJCAaJm6O1wNc1pDLSn744283Ga8PV4GxUBFkIN = var0;
      m$$DH2n1Z2t4SQWHTSgkIpS3fkCxv1RLVJaSYebuHn2OkozxqQcywyuCE502qy4XUWN5PRX98nGBCn61qrQZdtpMFMN3nnQnBWr9 = false;
      m$$Hmng5ODVHBgs1fu396fNeUDN0vzqldGY9h2JTm6Q4OM0vEPvNYWsMAVVW56rzmck5nsbjgEDOAs52H6GdhKKE6HByoamqJ6z2 = var1;
      m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var0);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var0, double var2, double var4, Color var6
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var2, var4, var6.hashCode());
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var0, double var2, double var4, int var6
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var2, var4, var6, false, false);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var0, double var2, double var4, int var6, boolean var7, boolean var8
   ) {
      if (var7) {
         var0 = (float)(
            var0
               - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getEntityRenderDispatcher()
                  .camera
                  .getCameraPos()
                  .getX()
         );
         var2 = (float)(
            var2
               - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getEntityRenderDispatcher()
                  .camera
                  .getCameraPos()
                  .getY()
         );
         var4 = (float)(
            var4
               - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getEntityRenderDispatcher()
                  .camera
                  .getCameraPos()
                  .getZ()
         );
      }

      if (var8) {
         Vector3f var9 = m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            (float)var0, (float)var2, (float)var4
         );
         var0 = var9.x;
         var2 = var9.y;
         var4 = var9.z;
      }

      if (m$$DH2n1Z2t4SQWHTSgkIpS3fkCxv1RLVJaSYebuHn2OkozxqQcywyuCE502qy4XUWN5PRX98nGBCn61qrQZdtpMFMN3nnQnBWr9) {
         MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$yDd8nff7X65WnHDKMFnIxvT05U8Vc1ilUA0bFcpaJDdyALIACt4Jugrbb5sLAZ2zahOhTvGRQxahRh6hjc9BV5bLSKpna8VnD,
            m$$XCmOKYPEkDtR0Kw46EpqiyM0P6nRgHMD4um98zoBXugABxI12mYVRhQu5fhJCAaJm6O1wNc1pDLSn744283Ga8PV4GxUBFkIN.peek(),
            m$$6gfGYsLuJFscVxZJBNclVJASMy6JoLT3AGWKqDD3FXEw0uuv52imrWCjSordquOqyhqebS6UwlkGXshJr5MPHZTVT4MDAt3id.x(),
            m$$6gfGYsLuJFscVxZJBNclVJASMy6JoLT3AGWKqDD3FXEw0uuv52imrWCjSordquOqyhqebS6UwlkGXshJr5MPHZTVT4MDAt3id.y(),
            m$$6gfGYsLuJFscVxZJBNclVJASMy6JoLT3AGWKqDD3FXEw0uuv52imrWCjSordquOqyhqebS6UwlkGXshJr5MPHZTVT4MDAt3id.z(),
            (float)var0,
            (float)var2,
            (float)var4,
            m$$Hmng5ODVHBgs1fu396fNeUDN0vzqldGY9h2JTm6Q4OM0vEPvNYWsMAVVW56rzmck5nsbjgEDOAs52H6GdhKKE6HByoamqJ6z2,
            m$$ee4H6V3FCDtUV728wKOHG4xI30hHDxA8TRvtK57uh3ywskxGkY7BYRUU72ts2C6mqskIXQfDXV2sPyWLE3gQhiJmZ0haUPVCK,
            var6
         );
      } else {
         m$$6gfGYsLuJFscVxZJBNclVJASMy6JoLT3AGWKqDD3FXEw0uuv52imrWCjSordquOqyhqebS6UwlkGXshJr5MPHZTVT4MDAt3id.set(var0, var2, var4);
         m$$ee4H6V3FCDtUV728wKOHG4xI30hHDxA8TRvtK57uh3ywskxGkY7BYRUU72ts2C6mqskIXQfDXV2sPyWLE3gQhiJmZ0haUPVCK = var6;
      }

      m$$DH2n1Z2t4SQWHTSgkIpS3fkCxv1RLVJaSYebuHn2OkozxqQcywyuCE502qy4XUWN5PRX98nGBCn61qrQZdtpMFMN3nnQnBWr9 = !m$$DH2n1Z2t4SQWHTSgkIpS3fkCxv1RLVJaSYebuHn2OkozxqQcywyuCE502qy4XUWN5PRX98nGBCn61qrQZdtpMFMN3nnQnBWr9;
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3d var0, Color var1) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var1.hashCode());
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3d var0, int var1) {
      Vector2f var2 = m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var0);
      if (var2 != null) {
         Vector3f var3 = m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(0.0F, 0.0F);
         Vector3f var4 = m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var2.x, var2.y);
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3.x, var3.y, var3.z, var1, false, false);
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4.x, var4.y, var4.z, var1, false, false);
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3d var0, Vec3d var1, Color var2) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var1, var2.hashCode());
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3d var0, Vec3d var1, int var2) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0.x, var0.y, var0.z, var2, true, false);
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1.x, var1.y, var1.z, var2, true, true);
   }

   public static void m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN() {
      m$$yDd8nff7X65WnHDKMFnIxvT05U8Vc1ilUA0bFcpaJDdyALIACt4Jugrbb5sLAZ2zahOhTvGRQxahRh6hjc9BV5bLSKpna8VnD.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0368.m$$9Fbby8BNsLN7MALv0hdaV06CoNcJQGhuZg3UulIXM4lxioNeSxfWimStyvVwZRtePJqC8tWODkBzrlKsAF7pefZ1z6clW84zE()
      );
   }

   private static Vector3f m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      float var0, float var1, float var2
   ) {
      m$$wc8W9nfkr5vuxq8P9lshwVBzbml5jA5UtI9auGUBdgu6Xw2SZLbmwvFZjjRrVUkmUkY2LNePa4RMdSOfsWspxkPvosbQBRLhg.set(var0, var1, var2);
      m$$pbGWU2JWLSa6g0TFr2F9meUrPWl2RGyTHUiC70eRdrur9Ti3iwdmXIaM57AifVpRLADoaqSvNBFwMnOoRpYLGn4aJQbXVVivb.transform(
         m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.set(
            m$$wc8W9nfkr5vuxq8P9lshwVBzbml5jA5UtI9auGUBdgu6Xw2SZLbmwvFZjjRrVUkmUkY2LNePa4RMdSOfsWspxkPvosbQBRLhg, 1.0F
         )
      );
      float var3 = 1.0F / m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.w;
      float var4 = m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.x * var3;
      float var5 = m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.y * var3;
      boolean var6 = m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.w <= 0.0F
         || var4 < -1.0F
         || var4 > 1.0F
         || var5 < -1.0F
         || var5 > 1.0F;
      if (!var6) {
         return m$$wc8W9nfkr5vuxq8P9lshwVBzbml5jA5UtI9auGUBdgu6Xw2SZLbmwvFZjjRrVUkmUkY2LNePa4RMdSOfsWspxkPvosbQBRLhg;
      }

      m$$0Ln8k3tPmFQRARwUgj7uImKfDW8CViAhfNcxM40zXM2iuXRJlISMlHQ4looc1e2IniGWJxt23u6PMOmxs6bTXH0NrIQzZ1fXR.set(var4, var5);
      float var7 = Math.min(
         1.0F / Math.abs(m$$0Ln8k3tPmFQRARwUgj7uImKfDW8CViAhfNcxM40zXM2iuXRJlISMlHQ4looc1e2IniGWJxt23u6PMOmxs6bTXH0NrIQzZ1fXR.x),
         1.0F / Math.abs(m$$0Ln8k3tPmFQRARwUgj7uImKfDW8CViAhfNcxM40zXM2iuXRJlISMlHQ4looc1e2IniGWJxt23u6PMOmxs6bTXH0NrIQzZ1fXR.y)
      );
      m$$0Ln8k3tPmFQRARwUgj7uImKfDW8CViAhfNcxM40zXM2iuXRJlISMlHQ4looc1e2IniGWJxt23u6PMOmxs6bTXH0NrIQzZ1fXR.mul(var7);
      m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.set(
         m$$0Ln8k3tPmFQRARwUgj7uImKfDW8CViAhfNcxM40zXM2iuXRJlISMlHQ4looc1e2IniGWJxt23u6PMOmxs6bTXH0NrIQzZ1fXR.x,
         m$$0Ln8k3tPmFQRARwUgj7uImKfDW8CViAhfNcxM40zXM2iuXRJlISMlHQ4looc1e2IniGWJxt23u6PMOmxs6bTXH0NrIQzZ1fXR.y,
         m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.z * var3,
         1.0F
      );
      m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.mul(
         m$$d5KZhdDRT2fWTESTZIaWjiUPiJ8RkB3Q8eeNN6bEJzF513RWBiDUwsUIvzIZdsx8t2vzeNxe9BgbKIjXMw5MwEvqKLlFBrpsu
      );
      return m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.w == 0.0F
         ? m$$wc8W9nfkr5vuxq8P9lshwVBzbml5jA5UtI9auGUBdgu6Xw2SZLbmwvFZjjRrVUkmUkY2LNePa4RMdSOfsWspxkPvosbQBRLhg
         : new Vector3f(
               m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.x,
               m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.y,
               m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.z
            )
            .div(m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.w);
   }

   private static Vector3f m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(float var0, float var1) {
      m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.set(var0, var1, 0.0F, 1.0F);
      m$$d5KZhdDRT2fWTESTZIaWjiUPiJ8RkB3Q8eeNN6bEJzF513RWBiDUwsUIvzIZdsx8t2vzeNxe9BgbKIjXMw5MwEvqKLlFBrpsu.transform(
         m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY
      );
      return new Vector3f(
            m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.x,
            m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.y,
            m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.z
         )
         .div(m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.w);
   }

   private static Vector2f m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Vec3d var0) {
      Vec3d var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getEntityRenderDispatcher()
         .camera
         .getCameraPos();
      m$$pbGWU2JWLSa6g0TFr2F9meUrPWl2RGyTHUiC70eRdrur9Ti3iwdmXIaM57AifVpRLADoaqSvNBFwMnOoRpYLGn4aJQbXVVivb.transform(
         m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.set(
            (float)(var0.x - var1.x), (float)(var0.y - var1.y), (float)(var0.z - var1.z), 1.0F
         )
      );
      float var2 = m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.w;
      boolean var3 = var2 <= 1.0E-4F;
      float var4 = var3
         ? m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.x
         : m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.x / var2;
      float var5 = var3
         ? m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.y
         : m$$2jOGD1uWO0QEfGCIkNuAY5bGGfRpA09P1gxpjVgp1Gj637asPh5lP6dEtW5nnOjtMVlnvaSTDgtjCxuKjNbftwmCygjshJjEY.y / var2;
      float var6 = Math.max(Math.abs(var4), Math.abs(var5));
      if (var3 && var6 < 1.0E-6F) {
         var4 = 0.0F;
         var5 = -1.0F;
         var6 = 1.0F;
      }

      if (!var3 && !(var6 > 1.0F)) {
         if (var6 < 1.0E-5F) {
            return null;
         }
      } else {
         var4 /= var6;
         var5 /= var6;
      }

      return m$$C0Fm8kDE2uMehUdnMLgKtZumZF0yj4O9s2g3wG8IW7PSq1jyn4GoW1cXdDhe9F2hMiGInxyc58vO3DIHKwlTvELQil4VSKSBn.set(var4, var5);
   }
}
