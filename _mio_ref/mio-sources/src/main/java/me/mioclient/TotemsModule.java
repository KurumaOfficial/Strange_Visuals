package me.mioclient;

import java.awt.Color;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.crash.CrashException;

public class TotemsModule extends MioType1768 {
   private ItemStack m$$oYftsNlqxcgsaBp4yPGWpWT3T8EmTeHtnNHDcClv3pN9IsgigcE2PtI0ROn1RIxVV4UqimfJodniPfuR7Y3qMdqt2Yr95kz35;
   private final MioType0042 m$$qqmQveVuDAXeRbksb9UJI7ZhJXUuCJeOd6zWw9dncuOJBzLqIU3oYr6fJ45WaKGZY12TnE8XRCGMay61p8jjBNNHYvOOniQyY;

   public TotemsModule() {
      super(recoveredText$0());
      String var10004 = recoveredText$1();
      boolean var1 = false;
      MioType1316 var3 = new MioType1316(var10004, var1);
      TotemsModule var2 = this;
      this.m$$qqmQveVuDAXeRbksb9UJI7ZhJXUuCJeOd6zWw9dncuOJBzLqIU3oYr6fJ45WaKGZY12TnE8XRCGMay61p8jjBNNHYvOOniQyY = var2.add(var3);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(new MioType1372(this));
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((PlayerEntity)var2).isSpectator()) {
         Item var10003 = Items.TOTEM_OF_UNDYING;
         Predicate<ItemStack> var10004 = var0 -> {
            Item var2x = Items.TOTEM_OF_UNDYING;
            ItemStack var1x = var0;
            return var1x.isOf(var2x);
         };
         int var4 = -1219961081;
         Predicate<ItemStack> lambdaLocal3 = var10004;
         this.m$$oYftsNlqxcgsaBp4yPGWpWT3T8EmTeHtnNHDcClv3pN9IsgigcE2PtI0ROn1RIxVV4UqimfJodniPfuR7Y3qMdqt2Yr95kz35 = new ItemStack(
            var10003, MioType1253.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(lambdaLocal3, var4)
         );
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1) {
      if (this.m$$oYftsNlqxcgsaBp4yPGWpWT3T8EmTeHtnNHDcClv3pN9IsgigcE2PtI0ROn1RIxVV4UqimfJodniPfuR7Y3qMdqt2Yr95kz35 != null) {
         ItemStack var3 = this.m$$oYftsNlqxcgsaBp4yPGWpWT3T8EmTeHtnNHDcClv3pN9IsgigcE2PtI0ROn1RIxVV4UqimfJodniPfuR7Y3qMdqt2Yr95kz35;
         if (var3.getCount() != 0) {
            int var4 = -1021968384;
            MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1, this.m$$oYftsNlqxcgsaBp4yPGWpWT3T8EmTeHtnNHDcClv3pN9IsgigcE2PtI0ROn1RIxVV4UqimfJodniPfuR7Y3qMdqt2Yr95kz35, 0.0F, 0.0F, -150.0F, true
            );
            ItemStack var5 = this.m$$oYftsNlqxcgsaBp4yPGWpWT3T8EmTeHtnNHDcClv3pN9IsgigcE2PtI0ROn1RIxVV4UqimfJodniPfuR7Y3qMdqt2Yr95kz35;
            if (var5.getCount() > 1) {
               ItemStack var6 = this.m$$oYftsNlqxcgsaBp4yPGWpWT3T8EmTeHtnNHDcClv3pN9IsgigcE2PtI0ROn1RIxVV4UqimfJodniPfuR7Y3qMdqt2Yr95kz35;
               int var7 = var6.getCount();
               String var2 = String.valueOf(var7);
               MatrixStack var8 = var1;
               var8.push();
               long var9 = 4591870180066957722L;
               double var16 = 0.1;
               double var14 = 0.0;
               double var12 = 0.0;
               MatrixStack var11 = var1;
               var11.translate(var12, var14, var16);
               MioType0674 var10000 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td;
               int var18 = 1099431936;
               float var10003 = 17.0F
                  - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var2);
               int var19 = 1091567616;
               MioType0042 var20 = this.m$$qqmQveVuDAXeRbksb9UJI7ZhJXUuCJeOd6zWw9dncuOJBzLqIU3oYr6fJ45WaKGZY12TnE8XRCGMay61p8jjBNNHYvOOniQyY;
               Boolean var21 = (Boolean)var20.getValue();
               Color var10005;
               if (var21) {
                  var10005 = Color.white;
               } else {
                  int var22 = 1091567616;
                  var10005 = this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(9.0F);
               }

               var10000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var1, var2, var10003, 9.0F, var10005
               );
               MatrixStack var23 = var1;
               var23.pop();
            }

            return;
         }
      }
   }

   @Override
   public float[] m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW() {
      float[] var10000 = new float[2];
      int var1 = 1098907648;
      var10000[0] = 16.0F;
      int var2 = 1098907648;
      var10000[1] = 16.0F;
      return var10000;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Totems";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "White";
   }
}
