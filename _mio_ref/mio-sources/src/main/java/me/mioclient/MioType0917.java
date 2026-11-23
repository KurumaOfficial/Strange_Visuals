package me.mioclient;

import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class MioType0917 {
   private static final List m$$3IxyLb1obRpqXwowlDWISFm4V6KDanG0mQo8WeKyZlOWUsre59USO8aooRxtYwEvuCzhWZb8RUqQQatokLa1pZILb5gxdOFcn = new ArrayList();
   private static final List m$$Ojd7DeX13lybfHf861ZgrUGCp091lyX4j6qdX5608XeV5RoClKSB3OqaF4TyWZV4QyKFbxJXdpJYXpLhj34mi2fqZCuMDqR1I = new ArrayList();
   private static final List m$$933x5wVNEIa2FfyS1esAtqOnGjHdUKgnEPugkN3fmpBWHPPqjEZbHZQL1odvCMsk6YYzTretP5wirbJjBsxoFGb4wrBzQdAso = new ArrayList();
   private static int protectionSeed = 522608084;

   public static void m$$hhoRlXKvoqNBioCVE2R7ZB7B16qm5hn6YcbLL51uqDTJpcslbkgF2COCA9LQwjHCrbdp1IHlbUfIjirniXgvb0szN3y1fQR9Y(int var0) {
      HashSet var1 = new HashSet();
      HashSet var2 = new HashSet();
      MioEnum0333.CHINESE
         .m$$qlGLVsIAvU85NMPhdX6bqNSgejVDCMaF3aVxbrRNwAJ1jxmGPVP7y7PH87GzCmEjRTjxL6897HocMghIlLBoDXgJ7iLTJK0Pw()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1::add);
      MioEnum0333.JAPANESE
         .m$$qlGLVsIAvU85NMPhdX6bqNSgejVDCMaF3aVxbrRNwAJ1jxmGPVP7y7PH87GzCmEjRTjxL6897HocMghIlLBoDXgJ7iLTJK0Pw()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2::add);
      MioContract1416.m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB.submit(() -> {
         HashSet var2x = new HashSet();

         for (Font var6 : GraphicsEnvironment.getLocalGraphicsEnvironment().getAllFonts()) {
            String var7 = var6.getFamily();
            if (!var2x.contains(var7)) {
               var2x.add(var7);
               boolean var8 = ((java.util.HashSet<Character>)var1).stream().allMatch(var6::canDisplay);
               boolean var9 = ((java.util.HashSet<Character>)var2).stream().allMatch(var6::canDisplay);
               if (var8) {
                  m$$3IxyLb1obRpqXwowlDWISFm4V6KDanG0mQo8WeKyZlOWUsre59USO8aooRxtYwEvuCzhWZb8RUqQQatokLa1pZILb5gxdOFcn.add(var7);
               }

               if (var9) {
                  m$$Ojd7DeX13lybfHf861ZgrUGCp091lyX4j6qdX5608XeV5RoClKSB3OqaF4TyWZV4QyKFbxJXdpJYXpLhj34mi2fqZCuMDqR1I.add(var7);
               }

               if (var8 && var9) {
                  m$$933x5wVNEIa2FfyS1esAtqOnGjHdUKgnEPugkN3fmpBWHPPqjEZbHZQL1odvCMsk6YYzTretP5wirbJjBsxoFGb4wrBzQdAso.add(var7);
               }
            }
         }
      });
   }

   public static boolean m$$kGdFiGiUcaCBRCu3sVXCiNcBSLNoCmLS5TIyDMz01pah5QKpnrKdxmFeh4jFBwiu2ngVCBDvyH33Uq8tb4HCdw1wVgr17j04D(String var0, int var1) {
      return m$$3IxyLb1obRpqXwowlDWISFm4V6KDanG0mQo8WeKyZlOWUsre59USO8aooRxtYwEvuCzhWZb8RUqQQatokLa1pZILb5gxdOFcn.stream().anyMatch(((java.util.function.Predicate<java.lang.String>) (var0::equalsIgnoreCase)));
   }

   public static boolean m$$Wa4RITJ5efRw1YRV29NOaY9YF3Yn8NnHwiX5lkmygWxm0ZX6IyElZSzCqu1FRfKP6JBDf0WPIF7R6M8yKEUfCPyrHqwbs9UqQ(String var0, int var1) {
      return m$$Ojd7DeX13lybfHf861ZgrUGCp091lyX4j6qdX5608XeV5RoClKSB3OqaF4TyWZV4QyKFbxJXdpJYXpLhj34mi2fqZCuMDqR1I.stream().anyMatch(((java.util.function.Predicate<java.lang.String>) (var0::equalsIgnoreCase)));
   }

   public static boolean m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(String var0, int var1) {
      return m$$933x5wVNEIa2FfyS1esAtqOnGjHdUKgnEPugkN3fmpBWHPPqjEZbHZQL1odvCMsk6YYzTretP5wirbJjBsxoFGb4wrBzQdAso.stream().anyMatch(((java.util.function.Predicate<java.lang.String>) (var0::equalsIgnoreCase)));
   }

   public static List m$$iEs4MXds3QJ3BQutW7PNpGHrUMrxsib3hwcaTb3BiM18sNoXpajwpTBPn80kd0Y5nZq6HbsHTksR6dbjO71C379FzhjT4KuTy(int var0) {
      return m$$3IxyLb1obRpqXwowlDWISFm4V6KDanG0mQo8WeKyZlOWUsre59USO8aooRxtYwEvuCzhWZb8RUqQQatokLa1pZILb5gxdOFcn;
   }

   public static List m$$E6MLV5QDAiQWX0czD5AHl1Z47XOz9GpPREqWX87390XShW7PnzrAoJiBMHpcJVpfhqJ8lsDx4yU6IIi5OTrJ5FYzBjlZfwLP2(int var0) {
      return m$$Ojd7DeX13lybfHf861ZgrUGCp091lyX4j6qdX5608XeV5RoClKSB3OqaF4TyWZV4QyKFbxJXdpJYXpLhj34mi2fqZCuMDqR1I;
   }

   public static List m$$CJZE92FgJKMrCGSQ2zHpbbpxN43tyvGjbQyS54P7cA2qjGupsM5aW0fIyqcAqKTLVlOpJcamXGG20cha76yhTUqkYW5hNt6ZA(int var0) {
      return m$$933x5wVNEIa2FfyS1esAtqOnGjHdUKgnEPugkN3fmpBWHPPqjEZbHZQL1odvCMsk6YYzTretP5wirbJjBsxoFGb4wrBzQdAso;
   }
}
