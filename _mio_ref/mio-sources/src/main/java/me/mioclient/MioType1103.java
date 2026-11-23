package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class MioType1103 implements MioContract1416 {
   static final MioType0138 m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS = MioType0138.m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn();
   static final MioType0138 m$$OSczKtydVwq8HGMfUfivoN4ZzZoRe0K3rYo33s739EcJXqXVOFsSUQCyxpdXbdqikmeNHe5klDHvywaY6RLsBRk60F9CgJAWd = MioType0138.m$$nvMAzHrDijcjtOftd020NQs0DiYXIc4d2i2DKPvMULn28m9oQCNqKh8rk2agcfrTpdW8MLLZmsNcfXpSnPjswOUEyribPz6dn();
   private static int protectionSeed;

   private MioType1103() {
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -9999)
   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1208.MioType1212 var0) {
      m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
      MioType0235.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(true);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, BlockPos var1, Color var2
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, new Box(var1), var2);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, Box var1, Color var2
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var1, var2.hashCode());
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var0, Box var1, int var2) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var1, var2, false);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, Box var1, int var2, boolean var3
   ) {
      if (ColorHelper.getAlpha(var2) != 0) {
         Matrix4f var4 = var0.peek().getPositionMatrix();
         if (var3) {
            MioType1022.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS, var4, var1, var2
            );
         } else {
            MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS, var4, var1, var2
            );
         }
      }
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      MatrixStack var0, Box var1, Color var2
   ) {
      if (var2.getAlpha() != 0) {
         Vec3d var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getEntityRenderDispatcher()
            .camera
            .getCameraPos();
         float var4 = (float)(var1.minX - var3.getX());
         float var5 = (float)(var1.minY - var3.getY());
         float var6 = (float)(var1.minZ - var3.getZ());
         float var7 = (float)(var1.maxX - var3.getX());
         float var8 = (float)(var1.maxY - var3.getY());
         float var9 = (float)(var1.maxZ - var3.getZ());
         int var10 = var2.hashCode();
         int var11 = MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var2, 0);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var4, var5, var6
            )
            .color(var10);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var7, var5, var6
            )
            .color(var10);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var7, var5, var9
            )
            .color(var10);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var4, var5, var9
            )
            .color(var10);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var4, var5, var6
            )
            .color(var10);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var4, var8, var6
            )
            .color(var11);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var7, var8, var6
            )
            .color(var11);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var7, var5, var6
            )
            .color(var10);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var7, var5, var6
            )
            .color(var10);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var7, var8, var6
            )
            .color(var11);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var7, var8, var9
            )
            .color(var11);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var7, var5, var9
            )
            .color(var10);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var4, var5, var9
            )
            .color(var10);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var7, var5, var9
            )
            .color(var10);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var7, var8, var9
            )
            .color(var11);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var4, var8, var9
            )
            .color(var11);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var4, var5, var6
            )
            .color(var10);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var4, var5, var9
            )
            .color(var10);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var4, var8, var9
            )
            .color(var11);
         m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.vertex(
               var0.peek().getPositionMatrix(), var4, var8, var6
            )
            .color(var11);
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, BlockPos var1, Color var2, float var3
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, new Box(var1), var2, var3);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, Box var1, Color var2, float var3
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var1, var2.hashCode(), var3);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, Box var1, int var2, float var3
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var1, var2, var3, false);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var0, Box var1, int var2, float var3, boolean var4
   ) {
      if (!(var3 <= 0.0F) && ColorHelper.getAlpha(var2) > 0) {
         if (var4) {
            MioType1022.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               m$$OSczKtydVwq8HGMfUfivoN4ZzZoRe0K3rYo33s739EcJXqXVOFsSUQCyxpdXbdqikmeNHe5klDHvywaY6RLsBRk60F9CgJAWd, var0.peek(), var1, var3, var2
            );
         } else {
            MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               m$$OSczKtydVwq8HGMfUfivoN4ZzZoRe0K3rYo33s739EcJXqXVOFsSUQCyxpdXbdqikmeNHe5klDHvywaY6RLsBRk60F9CgJAWd, var0.peek(), var1, var3, var2
            );
         }
      }
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      MatrixStack var0, Box var1, int var2, float var3
   ) {
      if (!(var3 <= 0.0F) && ColorHelper.getAlpha(var2) > 0) {
         Vec3d var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getEntityRenderDispatcher()
            .camera
            .getCameraPos();
         float var5 = (float)(var1.minX - var4.getX());
         float var6 = (float)(var1.minY - var4.getY());
         float var7 = (float)(var1.minZ - var4.getZ());
         float var8 = (float)(var1.maxX - var4.getX());
         float var9 = (float)(var1.maxY - var4.getY());
         float var10 = (float)(var1.maxZ - var4.getZ());
         int var11 = ColorHelper.withAlpha(0, var2);
         MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$OSczKtydVwq8HGMfUfivoN4ZzZoRe0K3rYo33s739EcJXqXVOFsSUQCyxpdXbdqikmeNHe5klDHvywaY6RLsBRk60F9CgJAWd,
            var0.peek(),
            var5,
            var6,
            var7,
            var5,
            var9,
            var7,
            var3,
            var2,
            var11
         );
         MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$OSczKtydVwq8HGMfUfivoN4ZzZoRe0K3rYo33s739EcJXqXVOFsSUQCyxpdXbdqikmeNHe5klDHvywaY6RLsBRk60F9CgJAWd,
            var0.peek(),
            var8,
            var6,
            var7,
            var8,
            var9,
            var7,
            var3,
            var2,
            var11
         );
         MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$OSczKtydVwq8HGMfUfivoN4ZzZoRe0K3rYo33s739EcJXqXVOFsSUQCyxpdXbdqikmeNHe5klDHvywaY6RLsBRk60F9CgJAWd,
            var0.peek(),
            var5,
            var6,
            var10,
            var5,
            var9,
            var10,
            var3,
            var2,
            var11
         );
         MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$OSczKtydVwq8HGMfUfivoN4ZzZoRe0K3rYo33s739EcJXqXVOFsSUQCyxpdXbdqikmeNHe5klDHvywaY6RLsBRk60F9CgJAWd,
            var0.peek(),
            var8,
            var6,
            var10,
            var8,
            var9,
            var10,
            var3,
            var2,
            var11
         );
      }
   }

   public static int m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(int var0, int[] var1) {
      return MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0, var1);
   }

   public static void m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN() {
      m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0368.m$$NrqvBvHR8hx3LxHc0MmlGzoKtNXxGsIT1txIgGlibUDWI0h6BUBoqX8RmW9hYKGmCXRTeSIZjWiuYoIYmLJVcyDgV4vgboCPn()
      );
      m$$OSczKtydVwq8HGMfUfivoN4ZzZoRe0K3rYo33s739EcJXqXVOFsSUQCyxpdXbdqikmeNHe5klDHvywaY6RLsBRk60F9CgJAWd.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         MioType0368.m$$9Fbby8BNsLN7MALv0hdaV06CoNcJQGhuZg3UulIXM4lxioNeSxfWimStyvVwZRtePJqC8tWODkBzrlKsAF7pefZ1z6clW84zE()
      );
   }

   public static MioType0138 m$$OXdjRJUd4b5IvvWwb1G0kgpJHksddSQhwnMZmVEe2P71vE0jlmvPI6gsduD7xb7aHBtiGzMQuJpjo66nKpUEEynIeVkkT62PT() {
      return m$$OSczKtydVwq8HGMfUfivoN4ZzZoRe0K3rYo33s739EcJXqXVOFsSUQCyxpdXbdqikmeNHe5klDHvywaY6RLsBRk60F9CgJAWd;
   }

   public static MioType0138 m$$oYiqlIb8gn5r0oJ97rFxEVmnoRIKJrTt5wZB84nwCsLwYOzLvqOk3YsEmXhj7Yvp8cvywRaPgaZkyVkW27eo4Hmr5teY38mJS() {
      return m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS;
   }

   static {
      m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
         MioType1103.class
      );
      m$$NGAEAZkUXWtUW7RKlC8kXwr7GNRbW5xYLJfRr2qeGJZhmqRJyKEoimZeTQvd75No6nK3hlsrEA90GKqhZNabXKzF16GpaWoDS.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         DrawMode.QUADS, VertexFormats.POSITION_COLOR
      );
      m$$OSczKtydVwq8HGMfUfivoN4ZzZoRe0K3rYo33s739EcJXqXVOFsSUQCyxpdXbdqikmeNHe5klDHvywaY6RLsBRk60F9CgJAWd.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         DrawMode.LINES, VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH
      );
   }
}
