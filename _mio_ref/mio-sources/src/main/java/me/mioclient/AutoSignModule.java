package me.mioclient;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Queue;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.block.entity.SignText;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import net.minecraft.client.session.Session;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.UpdateSignC2SPacket;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;

public class AutoSignModule extends Module {
   private static AntiCheatModule m$$CAGdG5cpVuIv4klzga2ABbWpQKKAXwiPNPZZb1RXG0raVNr95bL834vlNPLYjzTnue3Va3IFWayOkRc1gPlpS0dFstezKRF9q;
   private static final DateFormat m$$UK2GxnV9yW6x3zJ3dXWZxRj7umJa2JOjm5vHSJ92GExyotSMEI3LRA0uFWAUvqAIVWyYjWeIX5Z3dqkiO2Jwdd9VMCGcVKOfx = m$$X6iwqWWXn3cL1ZQ2xkZ3YH2V4YW0DpHOl4jnwWGRvrfVlHuHVB9N4iVuBV0JO4lgqGo2Zs3fxO2s3uxgy4LqlHrOkWFh1nLdM(
      "dd/MM/yyyy", 693784394
   );
   private static final DateFormat m$$XvuGGQXvdeenGhr6T4ak0kSNTRUTS29uQzKqOW05TgKH9YtDzz4LsBLr8AViA0LEJtDpW1uzrOmn0T5YQbMnNCGFLFjLnH54n;
   private MioType0042 m$$TIlMF8tKn6yOjgduO3mQbK5hj5yVWu7beWufn4pQ67wXmGZtDLtnU8jIiWWCMXEtSppSmb0IcbjvtlDcu4YWu9x0Hue2QALqu;
   private MioType0042 m$$sxpj2lC1HqUOLIxWjda9liJPLYfn9cVB1X93N0NrktIcpywPMydGLCn1t5Uic6BkLwK0XzWa9SI3xX76qHjRvQj83WGd6AKaO;
   private MioType0042 m$$VU03lr908dxlsCPgkvkEysY582xmf2jYZjga0q8lP1q4IUpaI8fULsnj8Sase6dlTN1mg7vYya64DmRv8j4xY6l4K0v8bOZVw;
   private MioType0042 m$$pi3HPdFkFfEiR8hfjYvNDzbGDCFYOwJEgDmecYfSJJgF4S0KSR80CpgFL8jjABDjactbEVzc8onxi2OidC1iWpdswNPthh8Aw;
   private MioType0042 m$$9Pu3Vr49kRMjkHegLqq5zxE064KeJyW6IPD75VKfJgkMYZjR3sfIbEhKCnulG3TkgcchfZMBNfxZKnkkKB2zFKOcR38U6bOXs;
   private MioType0042 m$$PUMXgyHkq9ix1skZLra6omTYNthNa84DrP0qLGthWwNnTyLMOEBvEXyofXGET6UaIHxgrgYCzsA3YDt5RBaBkYOdXG2Abq7ib;
   private MioType0042 m$$a3j50XSDsl0dWn8qw0oLhdRV4eT0WURMszNuAbESe5TKoqbYqitOZy1SVP6uUlBBHtmkk1o2hTpMIjHEEQ8QNfmyuqksehYSC;
   private final Queue m$$HXM6cGv84s0KOeEiBUyT1snSNoH5zUPoIaEcRrudLg3WDq4uPWqbY8GCvrKIy2BUAy34tvxpctrEjYG6aWt7nspFH2xXs7T0B;
   private static int protectionSeed = -1961531395;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoSignModule() {
      super(recoveredText$0(), MioEnum1311.MISC);
      AutoSignModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$HXM6cGv84s0KOeEiBUyT1snSNoH5zUPoIaEcRrudLg3WDq4uPWqbY8GCvrKIy2BUAy34tvxpctrEjYG6aWt7nspFH2xXs7T0B = new ArrayDeque();
      String var10001 = recoveredText$1();
      Object[] var3 = new Object[]{Formatting.YELLOW};
      String var2 = var10001;
      var10001 = var2.formatted(var3);
      int var6 = -1417730453;
      String var5 = var10001;
      AutoSignModule var4 = this;
      var4.setDescription(var5, var6);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      synchronized (this.m$$HXM6cGv84s0KOeEiBUyT1snSNoH5zUPoIaEcRrudLg3WDq4uPWqbY8GCvrKIy2BUAy34tvxpctrEjYG6aWt7nspFH2xXs7T0B) {
         Queue var5 = this.m$$HXM6cGv84s0KOeEiBUyT1snSNoH5zUPoIaEcRrudLg3WDq4uPWqbY8GCvrKIy2BUAy34tvxpctrEjYG6aWt7nspFH2xXs7T0B;
         if (!var5.isEmpty()) {
            Queue var6 = this.m$$HXM6cGv84s0KOeEiBUyT1snSNoH5zUPoIaEcRrudLg3WDq4uPWqbY8GCvrKIy2BUAy34tvxpctrEjYG6aWt7nspFH2xXs7T0B;
            if (((AutoSignModule.MioType1395)var6.peek()).c <= System.currentTimeMillis()) {
               Queue var7 = this.m$$HXM6cGv84s0KOeEiBUyT1snSNoH5zUPoIaEcRrudLg3WDq4uPWqbY8GCvrKIy2BUAy34tvxpctrEjYG6aWt7nspFH2xXs7T0B;
               AutoSignModule.MioType1395 var3 = (AutoSignModule.MioType1395)var7.poll();
               if (var3 != null) {
                  AutoSignModule.MioType1395 var8 = var3;
                  BlockPos var10001 = var8.a();
                  AutoSignModule.MioType1395 var9 = var3;
                  boolean var12 = var9.b();
                  BlockPos var11 = var10001;
                  AutoSignModule var10 = this;
                  var10.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var11, var12);
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0547 var1) {
      int var5 = -1970948715;
      AutoSignModule var4 = this;
      if (!var4.m$$tVUwxInJsY5cJ8CaXmI7AbBHcB7KEhVwHrmqCFttRXs0tn8c9kMQWqYsKKZMANNM53lC4U1Ukf1wUgXmuPDlnEWsyJH3mVHGb(var5)) {
         MioType0042 var6 = this.m$$sxpj2lC1HqUOLIxWjda9liJPLYfn9cVB1X93N0NrktIcpywPMydGLCn1t5Uic6BkLwK0XzWa9SI3xX76qHjRvQj83WGd6AKaO;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7) {
            MioType0547 var8 = var1;
            SignBlockEntity var10001 = var8.m$$ujdltUiessdjMM7GjvnlJIpSkGnjSPXqPv8SUUmHFZV1opiiVN4k9Cg0rlLvJUiUYkrwx8y8CpuA1wn4eIUEEe27bJmBoYBcg();
            MioType0547 var9 = var1;
            boolean var12 = var9.m$$aN0YmIk82CmY54qAwUnp6T6B8vkUwxg3gy4tSe4TGBORnIKqa4i8V93j7iW9Sbkc0xXo1Joa4NNYvRv7lqy9KGG56uKZoBkoe();
            SignBlockEntity var11 = var10001;
            AutoSignModule var10 = this;
            if (!var10.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var12)) {
               return;
            }
         }

         int var14 = -1955929507;
         MioType0042 var13 = this.m$$VU03lr908dxlsCPgkvkEysY582xmf2jYZjga0q8lP1q4IUpaI8fULsnj8Sase6dlTN1mg7vYya64DmRv8j4xY6l4K0v8bOZVw;
         if (var13.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var14)) {
            MioType0547 var15 = var1;
            BlockPos var28 = var15.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
            MioType0547 var16 = var1;
            boolean var19 = var16.m$$aN0YmIk82CmY54qAwUnp6T6B8vkUwxg3gy4tSe4TGBORnIKqa4i8V93j7iW9Sbkc0xXo1Joa4NNYvRv7lqy9KGG56uKZoBkoe();
            BlockPos var18 = var28;
            AutoSignModule var17 = this;
            var17.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var18, var19);
         } else {
            synchronized (this.m$$HXM6cGv84s0KOeEiBUyT1snSNoH5zUPoIaEcRrudLg3WDq4uPWqbY8GCvrKIy2BUAy34tvxpctrEjYG6aWt7nspFH2xXs7T0B) {
               Queue var10000 = this.m$$HXM6cGv84s0KOeEiBUyT1snSNoH5zUPoIaEcRrudLg3WDq4uPWqbY8GCvrKIy2BUAy34tvxpctrEjYG6aWt7nspFH2xXs7T0B;
               MioType0547 var20 = var1;
               BlockPos var10003 = var20.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
               MioType0547 var21 = var1;
               boolean var10004 = var21.m$$aN0YmIk82CmY54qAwUnp6T6B8vkUwxg3gy4tSe4TGBORnIKqa4i8V93j7iW9Sbkc0xXo1Joa4NNYvRv7lqy9KGG56uKZoBkoe();
               long var10005 = System.currentTimeMillis();
               int var23 = -965093760;
               AutoSignModule var22 = this;
               AutoSignModule.MioType1395 var25 = new AutoSignModule.MioType1395(
                  var10003,
                  var10004,
                  var10005 + var22.m$$t7RzyM6W9q9UcL3UVXJPm7CPQk2yU58IvvJ61jjf54dTxugFWY4vUdyj42RseamFMrlHoTU5jUro5k1uI4eGNq7eWojBIBKvo(var23)
               );
               Queue var24 = var10000;
               var24.add(var25);
            }
         }

         MioType0547 var26 = var1;
         var26.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1544.MioType1545 var1) {
      MioType1544.MioType1545 var7 = var1;
      if (var7.m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX() instanceof SignEditScreen var2) {
         int var9 = -1970948715;
         AutoSignModule var8 = this;
         if (var8.m$$tVUwxInJsY5cJ8CaXmI7AbBHcB7KEhVwHrmqCFttRXs0tn8c9kMQWqYsKKZMANNM53lC4U1Ukf1wUgXmuPDlnEWsyJH3mVHGb(var9)) {
            MioType0042 var10 = this.m$$sxpj2lC1HqUOLIxWjda9liJPLYfn9cVB1X93N0NrktIcpywPMydGLCn1t5Uic6BkLwK0XzWa9SI3xX76qHjRvQj83WGd6AKaO;
            Boolean var11 = (Boolean)var10.getValue();
            if (var11) {
               for (String var6 : var2.messages) {
                  String var12 = var6;
                  if (!var12.isBlank()) {
                     return;
                  }
               }
            }

            MioType0042 var14 = this.m$$pi3HPdFkFfEiR8hfjYvNDzbGDCFYOwJEgDmecYfSJJgF4S0KSR80CpgFL8jjABDjactbEVzc8onxi2OidC1iWpdswNPthh8Aw;
            AutoSignModule var13 = this;
            var2.messages[0] = var13.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var14);
            MioType0042 var16 = this.m$$9Pu3Vr49kRMjkHegLqq5zxE064KeJyW6IPD75VKfJgkMYZjR3sfIbEhKCnulG3TkgcchfZMBNfxZKnkkKB2zFKOcR38U6bOXs;
            AutoSignModule var15 = this;
            var2.messages[1] = var15.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var16);
            MioType0042 var18 = this.m$$PUMXgyHkq9ix1skZLra6omTYNthNa84DrP0qLGthWwNnTyLMOEBvEXyofXGET6UaIHxgrgYCzsA3YDt5RBaBkYOdXG2Abq7ib;
            AutoSignModule var17 = this;
            var2.messages[2] = var17.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var18);
            MioType0042 var20 = this.m$$a3j50XSDsl0dWn8qw0oLhdRV4eT0WURMszNuAbESe5TKoqbYqitOZy1SVP6uUlBBHtmkk1o2hTpMIjHEEQ8QNfmyuqksehYSC;
            AutoSignModule var19 = this;
            var2.messages[3] = var19.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var20);
            boolean var27 = false;

            for (int var28 = 0; var28 < var2.messages.length; var28++) {
               String var10000 = var2.messages[var28];
               String var22 = recoveredText$2();
               String var21 = var10000;
               if (var21.contains(var22)) {
                  String[] var29 = var2.messages;
                  String var10002 = var2.messages[var28];
                  String var10003 = recoveredText$2();
                  String var25 = "";
                  String var24 = var10003;
                  String var23 = var10002;
                  var29[var28] = var23.replace(var24, var25);
                  if (!var27) {
                     var2.currentRow = var28;
                     var27 = true;
                  }
               }
            }
         }
      }
   }

   private String m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(MioType0042 var1) {
      MioType0042 var3 = var1;
      String var2 = (String)var3.getValue();
      String var10001 = recoveredText$3();
      int var5 = 838766157;
      AutoSignModule var4 = this;
      String var8 = var4.m$$rPWJe9W1n237CA8MpKITFpEM6pjkeGN8yN8QDU9BMSs3TDN6kd1Z2MCfgK7nk7KWGEsOWHkp01lAURHVGWjGHDdlcZMliIrLe(var5);
      String var7 = var10001;
      String var6 = var2;
      var2 = var6.replace(var7, var8);
      var10001 = recoveredText$4();
      MinecraftClient var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Session var10 = var9.getSession();
      String var13 = var10.getUsername();
      String var12 = var10001;
      String var11 = var2;
      var2 = var11.replace(var12, var13);
      String var14 = var2;
      int var16 = var14.length();
      byte var15 = 16;
      int var19 = Math.min(var15, var16);
      byte var18 = 0;
      String var17 = var2;
      return var17.substring(var18, var19);
   }

   private boolean m$$tVUwxInJsY5cJ8CaXmI7AbBHcB7KEhVwHrmqCFttRXs0tn8c9kMQWqYsKKZMANNM53lC4U1Ukf1wUgXmuPDlnEWsyJH3mVHGb(int var1) {
      MioType0042 var2 = this.m$$pi3HPdFkFfEiR8hfjYvNDzbGDCFYOwJEgDmecYfSJJgF4S0KSR80CpgFL8jjABDjactbEVzc8onxi2OidC1iWpdswNPthh8Aw;
      String var10000 = (String)var2.getValue();
      MioType0042 var3 = this.m$$9Pu3Vr49kRMjkHegLqq5zxE064KeJyW6IPD75VKfJgkMYZjR3sfIbEhKCnulG3TkgcchfZMBNfxZKnkkKB2zFKOcR38U6bOXs;
      String var10001 = (String)var3.getValue();
      MioType0042 var4 = this.m$$PUMXgyHkq9ix1skZLra6omTYNthNa84DrP0qLGthWwNnTyLMOEBvEXyofXGET6UaIHxgrgYCzsA3YDt5RBaBkYOdXG2Abq7ib;
      String var10002 = (String)var4.getValue();
      MioType0042 var5 = this.m$$a3j50XSDsl0dWn8qw0oLhdRV4eT0WURMszNuAbESe5TKoqbYqitOZy1SVP6uUlBBHtmkk1o2hTpMIjHEEQ8QNfmyuqksehYSC;
      var10000 = new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((String)var5.getValue())
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10002)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10001)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$5());
      String var7 = recoveredText$2();
      String var6 = var10000;
      return var6.contains(var7);
   }

   private long m$$t7RzyM6W9q9UcL3UVXJPm7CPQk2yU58IvvJ61jjf54dTxugFWY4vUdyj42RseamFMrlHoTU5jUro5k1uI4eGNq7eWojBIBKvo(int var1) {
      MioType0042 var4 = this.m$$VU03lr908dxlsCPgkvkEysY582xmf2jYZjga0q8lP1q4IUpaI8fULsnj8Sase6dlTN1mg7vYya64DmRv8j4xY6l4K0v8bOZVw;
      Float var5 = (Float)var4.getValue();
      float var10000 = var5;
      int var6 = ((2028257519 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (2028257519 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1961531378;
      long var2 = (long)(var10000 * Float.intBitsToFloat(var6));
      AntiCheatModule var16 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
      int var7 = -1698507760;
      int var10001 = (Integer.reverseBytes(var7) ^ var1 - 37) + 43 << 16;
      int var8 = -1698507760;
      int var9 = (var10001 | (Integer.reverseBytes(var8) ^ var1 - 37) + 43 >>> 16) ^ -1961531354;
      int var11 = Integer.reverse(var9) - 37;
      AntiCheatModule var10 = var16;
      if (var10.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var11)) {
         long var14 = var2;
         long var12 = 400L;
         return Math.max(var12, var14);
      } else {
         return var2;
      }
   }

   private void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(BlockPos var1, boolean var2) {
      MioType0042 var4 = this.m$$pi3HPdFkFfEiR8hfjYvNDzbGDCFYOwJEgDmecYfSJJgF4S0KSR80CpgFL8jjABDjactbEVzc8onxi2OidC1iWpdswNPthh8Aw;
      AutoSignModule var3 = this;
      String var10004 = var3.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var4);
      MioType0042 var6 = this.m$$9Pu3Vr49kRMjkHegLqq5zxE064KeJyW6IPD75VKfJgkMYZjR3sfIbEhKCnulG3TkgcchfZMBNfxZKnkkKB2zFKOcR38U6bOXs;
      AutoSignModule var5 = this;
      String var10005 = var5.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var6);
      MioType0042 var8 = this.m$$PUMXgyHkq9ix1skZLra6omTYNthNa84DrP0qLGthWwNnTyLMOEBvEXyofXGET6UaIHxgrgYCzsA3YDt5RBaBkYOdXG2Abq7ib;
      AutoSignModule var7 = this;
      String var10006 = var7.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var8);
      MioType0042 var10 = this.m$$a3j50XSDsl0dWn8qw0oLhdRV4eT0WURMszNuAbESe5TKoqbYqitOZy1SVP6uUlBBHtmkk1o2hTpMIjHEEQ8QNfmyuqksehYSC;
      AutoSignModule var9 = this;
      UpdateSignC2SPacket var11 = new UpdateSignC2SPacket(
         var1,
         var2,
         var10004,
         var10005,
         var10006,
         var9.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var10)
      );
      MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var11);
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(SignBlockEntity var1, boolean var2) {
      boolean var8 = var2;
      SignBlockEntity var7 = var1;
      SignText var10000 = var7.getText(var8);
      boolean var10 = false;
      SignText var9 = var10000;

      for (Text var6 : var9.getMessages(var10)) {
         Text var11 = var6;
         String var12 = var11.getString();
         if (!var12.isBlank()) {
            return false;
         }
      }

      return true;
   }

   private String m$$rPWJe9W1n237CA8MpKITFpEM6pjkeGN8yN8QDU9BMSs3TDN6kd1Z2MCfgK7nk7KWGEsOWHkp01lAURHVGWjGHDdlcZMliIrLe(int var1) {
      Calendar var2 = Calendar.getInstance();
      MioType0042 var5 = this.m$$TIlMF8tKn6yOjgduO3mQbK5hj5yVWu7beWufn4pQ67wXmGZtDLtnU8jIiWWCMXEtSppSmb0IcbjvtlDcu4YWu9x0Hue2QALqu;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6) {
         int var8 = (1494669712 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
         Calendar var7 = var2;
         int var3 = var7.get(var8);
         int var10 = ((1071158711 + (protectionSeed ^ var1) ^ 39) >>> 10 | (1071158711 + (protectionSeed ^ var1) ^ 39) << 22) - (var1 << 19) ^ 2225;
         int var9 = var3;
         String var4 = m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var9, var10);
         DateFormat var10001 = m$$XvuGGQXvdeenGhr6T4ak0kSNTRUTS29uQzKqOW05TgKH9YtDzz4LsBLr8AViA0LEJtDpW1uzrOmn0T5YQbMnNCGFLFjLnH54n;
         Calendar var11 = var2;
         Date var13 = var11.getTime();
         DateFormat var12 = var10001;
         return new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12.format(var13))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$6());
      } else {
         DateFormat var10000 = m$$UK2GxnV9yW6x3zJ3dXWZxRj7umJa2JOjm5vHSJ92GExyotSMEI3LRA0uFWAUvqAIVWyYjWeIX5Z3dqkiO2Jwdd9VMCGcVKOfx;
         Calendar var14 = var2;
         Date var16 = var14.getTime();
         DateFormat var15 = var10000;
         return var15.format(var16);
      }
   }

   private static String m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(int var0, int var1) {
      if (var0 >= (-1511128455 + (~var1 & protectionSeed) ^ var1 >>> 3) - 743809012
         && var0 <= (((1945103642 + (protectionSeed ^ var1) ^ 22) >>> 10 | (1945103642 + (protectionSeed ^ var1) ^ 22) << 22) - (var1 << 19) ^ 291679487)) {
         return new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$7());
      }

      int var2 = (1400975720 ^ var1 << 3) + 9114983 ^ var1;

      return switch (var0 % (Integer.reverse(var2) - protectionSeed)) {
         case 1 -> new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$8());
         case 2 -> new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$9());
         case 3 -> new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$10());
         default -> new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var0)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$7());
      };
   }

   private static DateFormat m$$X6iwqWWXn3cL1ZQ2xkZ3YH2V4YW0DpHOl4jnwWGRvrfVlHuHVB9N4iVuBV0JO4lgqGo2Zs3fxO2s3uxgy4LqlHrOkWFh1nLdM(String var0, int var1) {
      return new SimpleDateFormat(var0, Locale.ENGLISH);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void f() {
      m[0] = "=]d\u0006\"c=]sZ.l'\u0016sD.y g#\u0019\u007f";
      m[1] = "\u0000\u0016|Bt\\\u0000\u0016k\u001exS\u001a]k\u0000xF\u001d,;^)";
      m[2] = "]kViv\u0014VdG&\u000b\fEcNo";
      m[3] = "opFsI2d\u007fW<$6dccw\u0016+`\u007fSw";
      m[4] = int.class;
      n[4] = "java/lang/Integer";
      m[5] = "\u0014d\u0002T\u0019\u0001\u001amE\\\u001e\u001aWl\b\u001d@97[XcC\u000f<k\u0015NCWK3DR<\u0014\u0013qxw&\u0001JDd~8\u001e\u000bf_w\u0003\u0007\u0000L`Z\u0019##qGL*\u0000Ai\u001cJD\u0006=m\u001eh\u0011;\rUj\r1\u00056bHI6\\#Rt|(>0Y\u0015\u007f9%69\u001a^\u0001\u0016\u0014nKp\u0014";
      m[6] = "\u0019|>\u000f\b\u0018\u0012s/@i\u0016\u0019x+\u001a";
      m[7] = "=sw\u0007\u0000C3z0\u000f\u0007X~{}N\u0007a:[\t93z\u0005[0_\rXiZ\u0017;\u001de;n\f\u00021i!t?\b\rj&w\u0000)\u0000h\u001et/\u001e={\u0000$.\u000b\"k\bx=\u0003*A!t+/PD\u0005shYXU&d>YY^\n\"\n!\u0019U(W8\",\u001a\u0014[\u0013\u0007\u0003CeQi\u000f9";
      m[8] = "Oi(\t^_Df9F=RQ`";
      m[9] = boolean.class;
      n[9] = "java/lang/Boolean";
      m[10] = "nW\u0010'\u0000UeX\u0001hhUkW\u0012";
      m[11] = float.class;
      n[11] = "java/lang/Float";
      m[12] = "\u001d^\nrZG\u0013WMz]\\^V\u0000;g\u0010\u0004|uP_FAr\u0016|iZ'zSyIO\u0002P\u001cv|cFl\u001dk{|)Jmj`g\u0007|jLiz\u001bz\u001dUkD7AhK`JILK-WQ\biGf\u0000^#zLlv\u0010\u001e]\\YvY\u0012Pr}_\u0018#w\u0017ycF!JOFg";
      m[13] = long.class;
      n[13] = "java/lang/Long";
      m[14] = "\u0013go{\t|\u0018h~4n~\rc~\u007fU";
      m[15] = ";\u000fzSG'5\u0006=[@<x\u0007p\u001aV}\u0007\"`r\u001d 8\u000f-\u0007_-\u0007\r\u0000LD\u001f\u0019\u00130t`\u0003!!\u0017nd\u00011?-\u0006~\u0001\u0018\"\u0010NDy\u000f&dl\u0019\u0019/8=Jk\u00127X\rOc\u001bo \u0000\r\u0016$f\u00039J\u001a>$\u0007f\fj$\u0019\b\u0000G\u0017&\u0017>\u0001\u000fD;3^\u0010y]";
      m[16] = void.class;
      n[16] = "java/lang/Void";
      m[17] = "37%1_,=>b9X7p?/xs\u0000)\u0017n0}u\u0011?NoZ\u000416Z:x{h\u0015o7O\u0012,e|(\u0003-<!c\n\u007f\u0006\u00104m\u001bt\f\u001ce~6t\f\u0006\u0016l6W\u0010-3_\u001bw\u0014\u001b%bd{\n\u000f0`\u001d|tl5c\n\u0000\u001a*\u0002A0Q%j\u0007<\u0011z&\nkN\u0011w";
      m[18] = "([\u001eeHm]{\u0015jY\"<u\u001ea]xH";
      m[19] = "~S\u007f-P`u\\nb<c{^l-\u0010";
      m[20] = "9\u001bDm%s'\u0013^\"Hg?\u001f\\hjt";
      m[21] = "93WD^=6*U\u000b4('7gJ\u0002$2&";
      m[22] = "^t\u001a-s|@|\u0000b\u0019h@p";
      m[23] = ")\u000f2g&\f'\u0006uo!\u0017j\u00078.\u0015;\f9Iy=V\b&n<\u0015\u000f\u00158r=\u001a'\u001e+j99\u000b\u001e\u0013]y\u007f$\u000e^Xs\b\u0000\"\u001d[s+31&$P\u001e9\u001e$$L|5|#L9|!>\u001c%a\f;\u0003>Mi}96$Dc,\u0013=0[n+\u0014\t\u001a}{%\u0013\n,pg\u0016";
      m[24] = "?\u0018cGhj?\u0018t\u001bde%St\u0005dp\"\"%\\<5";
      m[25] = "w.^6L\u0005y'\u0019>K\u001e4&T\u007fo#s\t\u0006+\u001c\u0013Mx\n8l\u001dw8\u001e\u001cH\u0013v\u001d\u001d=w\u0006t%*>I&L{\u0016jC\u0003Vy\u0004jr\u001fB%\u0015!}/|,\u0011\u000esRk\"\u001a1jR^\u0000?\u0002a\u000ej\u0002AlS0w\u0005\u001doJ\u0002\"\u0002\n\u0014_.-\bF\u001dO=t? 8f";
      m[26] = "kOY\u0013i\u0010`@H\\\u0014\u0005rZJ\u001f";
      m[27] = "Q!&6HzQ!1jDuKj1tD`L\u001b`+\u0016+";
      m[28] = "^%\u001dDh#^%\n\u0018d,Dn\n\u0006d9C\u001f[\\7\u007f";
      m[29] = "8\u0003{u#L&\u000ba:\\L7\u0017h";
      m[30] = "0x\bfTt>qOnSosp\u0002/\fV\u000bo\u0015nwA:ERFkq<%rIm->udROc\u001e*g2xa\u0018ypxPw(HsN[}o)c;Sj1,ExQ,,)rG\bY/P\u0011cOL\u0014,Brzo\u0011XvyD\\\nQTYP\u007fkyKNRs\u0019%^<T";
      m[31] = "!\f#mhx!\f41dw;G4/db<6oq1#";
      m[32] = "\u000f\u0018Xt\u000b<\u000f\u0018O(\u00073\u0015SO6\u0007&\u0012\"\u001eoPd";
      m[33] = "\u0002D\u0003R\u000e\u001a4a\u0003R\u0019F8n\u0019\u0019\u0019X8{\u001ehH\u0001o9V";
      m[34] = "0CK\u0000&s>J\f\b!hsKAI!Q7k5>\u0015J\bk\fX+hdj+<;U6^0\u0005\u0017Y,D\u0003\u000f+Z+G<.&X\u0013D\u0013\u0019\u001bK\r\u0014\u0012\f\u0004[\u0005H\u0001\u0004\fq,D\u0017(vt\bCT^~e+T\u0002^\u007fn\u0007\u00126&?e%g\u0004%\n*\u0019k/\u0000%shaU\b\u001f80\u0002A9\u0007E>|P\u0003\u001br4N\u000e\f'u(`<<\"X/r\u0003Y*iob&<;X3V\u0004\u001d8]\u001eA(\u001c|u)S?]:-*E?T\u0018q\u0010e<'\u007fO)\u0011\u0010\u0004\u0018~8i6\u0014\u001eD\ft\b#,w\u0007U(\u0002\u001eh\u000e@\u0013\u001ex+\u0013d\f ";
      m[35] = ">\u001cL\u0011c\u001e0\u0015\u000b\u0019d\u0005}\u0014FXy($IQ*c\u0007\u001b2\f?A\u0007\u0004(6\u00058=822\u001a? \u0001I(+r\u000bc=.\u000fo\u0000\u0004L7IY&b-\u000e3D\u0016\u0000;\u00035~9\u001f ;\nG%=A\u00117LH;\f88k\"e?-\u0011[\u001f8\u00151(BHc!\u0003\u0005k\b <5-\\";
      m[36] = "\u0018uZmZM\u0018uM1VB\u0002>M/VW\u0005O\u001ap\u0000";
      m[37] = "U\u001c+}kiV\\p:\u0011e\u001fIE:~k_UG\u0003RXN\u0019$+VK\n!*\u0016)n\t]`\u0019}QY;#&w0R8FxJ\u007f\\\u0002x\u001cVkz\u001ba#^ZW\\U!kD\f'{%p1\u000f.\"?\u007f?M\u0006bwUNJ4%\u001aC?\u000f,^\u0017rl~5!+V9o!]Fpp\f\u0003#%hlM\u0017\u001a";
      m[38] = "[GFHCY\\\u000b\u001a\u0019=L\u0017\u001aB4\u0005x^wHB\u0007b^g\u0016ND`DkM\n\u0003u\u0005|\u001b\f^tDFDIRX\u0007Jp\u001f\u0001ut|l([hxOBN\\\u0019e\u0007\u0010\u0010\u0002Hd\u0007p\u0018^B\u0003F{\u0015\u0004k\\_\u00174{xElUMYPJ\u0007h=r\u0014\u0005Kh ZcXQFr\u0003SQ\b\u0017\u001b\rG[\u0006+";
      m[39] = "jG:>jX2Z9xPVvQ-h6AWJ2h\u0015\\oO6~P\fb\u0013&;?XuL=\u0005";
      m[40] = "C\u007f\u0019-^hP\"\u000b&.#Gd.*U3Py\u001a;O?L\u0018[*Q`TsXxD>*\"\u0010.T<\u0014b\r~SX@#\u001b\u007f_8Re\u0018}.";
      m[41] = "{\u0006I3K~=\nEz0e\"\u0015r#L\u007f\u0018\u000ev&Wm8i\u00020Y~ WB-\tyDY\u0007 Q:|\u0018\u0003x\u0000\u0004";
      m[42] = "c\u0010b\u0017=sd\\>FCf/Mua\u0018AI\u0018Rp|9e[WO\u001fyQ\u001f>q9y2#`` `c\u0003ll\t=e'7\u00172Ej0Vk\u001aMN%UL<{z\u0003`]&jR=M\u0014\u0003ax-rn\u001aZz\u000eB\u001d\u000f;m\u001a5m\u0004RH+TS\"Rs0md\u0004xe\u0011V-\"s<\u00076N:o}\u0013\u000f";
      m[43] = "O&P<!\u000fAh\u0002gAma n\u0007 TJ;\u0002\f|\u0006[\u0018`\u0012~f|?[-$\u0007\u0018\u0018X$0\u0007|\u0018\u00056\bdT\u0006ok>fl\u0015V=<[gfUj\u000fRk?p,\rE|7b\n\u0019Dz\b\u000e\u001c\u0005Zeg],3Q\u0019\u001bX\u000b\u0011yKan\r\u0001To\u001fOo\u0001OE\u0014\u007fVpV\u001d)\u00019$AB2?l3V_<\u0001,.\u0006XX";
      m[44] = "ul{\u007f%\u0007v|z\"N\u001a!`\u001e.'G9.qz0\u0018\"\u0010/vv\u000ev\u007f{a)\u0015H!w'?A'u`x$\u007f";
      m[45] = "\u0006HS?*,\u0017H\u001e;S}\fPD5/\u0013\u0005\u001bXa#(\u0005LEdS*\u0006U\u0019\"8)T@G\\";
      m[46] = "Z\u0001U\u000e\u000b#]M\t_u6\u0016\\EV\u00197F-YY\u000e(V\u0012}qJ\u001cX\u000e^P7\u0012B+[{\u00131a(hM--\n+ei\u0010\u0013t\"f\r\u0012+[\u0011frI0\u000b;W\f\u000f7~\u000ezi\u0014\u000ek\u0013BK\u0005cK@sL\b\u001a\u0003\u000f^\b\u0018\u0012g=uYOlP2]~\u0012\u0002p\u001bW4\u0017!VMUW\f#\u0007\u001c8";
      m[47] = "z\u0006\u001b\u000bW%$\u0005@[hp,\u0006z\b\fb,z\u0018\u001dUt:F[\u001f\u0017gA";
      m[48] = "\u0000\u0010hc\bkT\u0011,{md\u0000VM~\bfmD fP{VDw{U\u000b";
      m[49] = "RN_\u0010\u0018\u0010\nJRK(\u000eCYS?d\u0013QKY\nY23\u0019z$N\u001b!%G\u0019Q/T\u0004m\u0018i26\u001c~\u001dLT*\u0016q\u0013\u0014&P)\u0000CG77(\u00071t\")\u0010p\u0003IV\f)\u00064c\u001aQ1r\u0017i-\r\u0005\u0002BJ&*\u000eG\u0011v7&;\u0001Co\u0019WM@Ea-#\u0012az\u0013\u0017P\u001f\u0002@M\u0014\u000bO=CE\u0014W\u000bV@\u0017\u0001\tu";
      m[50] = "\u0004 56\u0011\"\u0007r ho3P5.g\u0004$=w!a\u00126Q\"$6WI\u0007&%s\u0010%R#r6opP2rp\u0004s\u0002',\u000e";
      m[51] = "e6\u0005]\u0007,~4T\fj*j8\t\u0007\u0006\u0018;uY\\QO9>\u0003^V&7*\tPj*=#\u0013\u001cZ/e8\u0015`";
      m[52] = "v-Ha\u0003J.)E:3Tg:vKbZ\u0019+LWUP+uCkRL\u0005Gsn\u007fK\u0017x\u0016fN\u000b\u0007]sw\u007fW3\u007fRtzz$SS0RM6D\u0012v\nN D\u001bTVt\u0000Gh3hMtkKTY\\\fM[Rch\u0011sl`Pc0SMROj%hQ4\fw\u0001wo\u000bQC'+GhJAvz*5I[u*C;]Q{\u0016\u0014qY\u000fw\u007f\u001aeS\u0001K";
      m[53] = "6\u001d'\u0012U?p\u0011+[.+m\u0015?\u001fp,m\u000f;c\u001ezk\u0013h[_~3BV";
      m[54] = "S4X?I\u0007_h\u0002av\u001d\u0010\"\u0012u\u0011\u0004pV-v4 FS.ZLEeT\u0017m(\teb\u0017E)\u0017Vb4F\bDPD\tM<(GnSU\u000e\u0013S@\u0007`\n\u0006~n\r}K\u0002zrU?\u000bB@VR[\u000e5DuRK2\u0003Vr\ri\u00182xg5>3)\u00011\u0005\u007f\u001b\u0016MC:\u0004\u0019\u001eEu\u0001vL\u001d\u0005>hnM\u0001\u0004\u007f\b|\u000b\u0002\u0006\u000e";
      m[55] = "\fxca[s_~g{9s\u0003/\u0002,E'\u00048>oGe\u0017C<jS$S*2~Y*o";
      m[56] = "i\fh\u001f\u00168g\u0015h\"\u00196k\b~N+b)W'\"E6hPgIFd}\u000e\u0019";
      m[57] = "\"!r>4r'!pkSej`\u000f;oz\u00180\u0003XlR}\u00073o+f\u001c\u0017rY\fC\u0018\u0001p_\u0014\\\u000bu\u0010D6~+1\u0006Y4J:\u001e\u0005h#A\u0016vwQhF\f'!o9\\y\u0010(OiZx5\f0\u0015N\u001c16_\tZ;\"\u0006@.: |\u000fq2=8=\u000e=#^\u00142\r\u00019;?t;a+}<vJ";
      m[58] = "?-^c\u0019\u00181c\f8yN.6lt&n(oiC%q\u0016:VD\u0017t\u0004._p%d\t\u000fPU\u000bq<\u0014kQ:pl\u001cT8\u0015K\u00189HW\u001bHj4\nH&wm\u0014\u000eC$K1kZO\u0017x\u000e?\rQDS\u001f-O{@\u0014\u001b8uD\u001dg/.n{\u0015B\u0014\b\u007fD\u0003R.7C\tETh8J5\u0006V*+1cBQm\"Qq\u0004RoS";
      m[59] = "v\u0001>=cnuS+c\u001dk(\u0016$lay\"\u0000An{g,\u001e15&ztlxhb=1\u0007{:wcO";
      m[60] = "\u0007vd7$8_ril\u0014&\u0016aC\u0016t\u0001U/L2.#k}_gw\u0011^\nd&(%\u0000qm\u001aX\u0004`\u0012J\u0000h\u000f\n\u0000:awz\n*I\u001ds\u0000Fu[6k,Eu\\9S9~\u0006;'^\"\u0004(jaj\u0007b3`?n\u0018vpk\u0004x\u0006\u000b)T\u0004T\u001f`\u0016B\u0006S\u0007|&B]u3\u0005+?>m/D?\u0006cn)\u0004qomz#\nMlfm{K-~ ny:";
      m[61] = "%{#\u001fWe}\u007f.Dg{4l;-8\\uq\u001eL\u0001$#\u007f\n<W[`\u0003\u0000))fU\u0005\u007f\r\u0005}u\u000f\u0007E\u0016X(\u0019\r(VT]\u001b:N;R^~\"\u0019^L\"\u0005\n\u001b\b]'&\"J$AW\r:28^{8yL\u0003WE\u001a\u0001+(Az\u000f\u00019\u000bzs\u0012\u0004\u0011\u0006_b\u0004,u]lq:%K\u001dq!=AL\na >*OXt~@";
      m[62] = "y\u0006_w\u007fG!\u0002R,OYh\u0011m#.C=bbM)\u0007/y\u0004O\u0016\u00064^o&\u001e|~c\u0001L\u0010\u0004\bE}Z+\u0000&[BB\u0000f:GSC+|9}cW~zx\\c`\u0005b|\u007fz!+S=rZ'\u001dG\u007fSMZuG\u007f@Mr>\u0000\u0000DY]5{'bs}vZ\u0000Qx\u001dvQ;\u0005Cvu\u0003.[='=U>Y\u0003g \u00059=P\u007f=_=\u0002A\u007fp[D";
      m[63] = "\u0010]7c\u001b\u0010\u0013\u000f\"=e\u0000TZ3'\u001f\u001aO_Ha\u0017\u0012STv!\nBT0r)\f\u0001M\u000e24\\\u0006)\t%$]\u0005B\nw1\u0003{";
      m[64] = "I]Nj\u001d}\u001d\\\nrxrI\u001b7,\nt^\u0003\tl\u0017$Yg\rd\u0011g@YMyA`$";
      m[65] = "\u0019LN>\u001foAHCe/q\b[V.sL]NA\u001bJyN-^e\u001f~V2g\fRO}\u0017A;oI\u001a8h\u001emu}2v\u000boH\u0019\u0006f\rCEI\u0005O)nz^<k;_ty)V\u001dbUE&m0iPV0h\u0005rRB\u0018v\u0019\u0013EN\u001aC1Kpk\ba\u001bHztKnT\u0015fM\rHjU{\u001d\n,n]}^\u0013\u0012.@-Yw\u00159P,Z\u001c\u0016kEr$";
      m[66] = "a\u001f\u0012p\u0018- N\brv!}](q\f\"3-.c0\u000b`MZ,; =-)s(};\u001b\u0007U6\u000f;A\u0019uM/+H))\u0006:\u001f\u0011?q\u0017+\u0012M\u0002^/!\u00112SM\u0018{<(9C:%?+\u0019S\n\u0002\u001c\u0000\u0012NM&a-8V\u0017%,1\u0002A*=n6,\\.\"=//\u0011L68\u000b\u0007/\f+h\fc/\f.oM\n!\u0018$aq";
      m[67] = "U \u0014kj\u0013\u000bgPa\u0016\u0010\t \u0004 m\u0007dd\u001b3l\u000eZ$\u0006ckj^,\u0000 rT\u001e1P'\u0016";
      m[68] = "-\u0018\u0006\n]\u000f*\u0015ZR>QfS\u0014YDm::\u0004jc\u0005&&=p}{w']hdQ\u0006\u0006\u0016Z\u0002m!/&~~\fz:\"BD\t5'Vo{\u0005\u0016\u0006+Vxv\u000f\u0001%mAT\u00010\"wqn\u0016\u0013\u001aQ~\ts\u0000\rhpS80]Q_\u000b*O\u0000znR\u0000\u0005\u0016qa\u007f'\u000463F\u000b*D[XGF.\u001af";
      m[69] = "*_|\u007f,:~^8gI5*\u0019De2&.\u0003nnI7}\u001cyf)c|Xa\u0003";
      m[70] = "@r3!73E*('KfH44<'T\u0019yddt\u0003\u001b2>ewj\u0015&4kKeG3h<%|A+%[";
      m[71] = "M;?:iaN+>g\u0002|\u0011!Z`pp\n#d m \rG`(kc\u0014y 5;dp}(3x}N=5c\u007f\u0019";
      m[72] = " \u001d\u001d-!}~ZY']~|\u001d\rf&i[\u0012\u001cq&\u0004+\u0011\tf9:k\fYa]>c\n\u001axc~~Z\u001d\u001c";
      m[73] = "\u001d\u001c\rc\u0016\u000eN\u001a\tyt\u001f\u0019C\b\u0012H\u001bCL\u0017.\u000b\u0019\u0001_l";
      m[74] = "I\u001e&\u001c+oE\u0019$xp9[\u001b>\u0014Bm\u001aGixk0VF3\u001be)V{";
      m[75] = "of&~}$1e}.B{x6RN'd8+hJ\bu\u0005qH[=q\u0010Xge p?Ksj+lozZX\u0005T\u001ek|S=W:qh~$b&|!u\tp\nz#[)p\fKsKs'\u0011e%.0}\u001fY(z\u0004$\u001es}e9@6kHH\u000ee\u000bX],\u0005fiAZ\u0014xl=`}*8qmg\u0019*8tj&p$,~d\u001a";
      m[76] = "G\u001c.k\u0002\u0016DN;5|\u0016\u0019\u0017-:\u001d\u001b\u0005qk8\u0013\u0000\u0001\u001d>=DE~O+9BA\u0017A?3L}";
      m[77] = "\"c7<\u001c\u0016-);?x\u001e)5-<\u0011\u0012\u0010;-,\u0015tp(#oD\u001d~<)ax";
      m[78] = "\r\u000eLpL\rR\u0002\u0010/+\u000b\u0005\u0014q0Q\u0005\u000e\u0007*uF\u001bP\u0016Av\u0014\u000e\u000eh";
      m[79] = "]Iys#(^\u001bl-]'\tBi7=C^Vo19}\u001eK?6]";
      m[80] = "\u0019\u0000On\u001ak\u001aRZ0da['T?\u0002c SJ<Z<I]^6T\u0000";
      m[81] = "H\b\u001b\"FO\u001b\u000e\u001f8$GP~\u001f+XW+\r\u00009\u001a\u001aB\u0003\u00143\u0014&";
      m[82] = "rKVPV\u0013!MRJ4\u0002|\u001dT!\b\u0006,\u001bL\u001dK\u0004n\b7";
      m[83] = "X*3Qe^\u0000.>\nU@I=-\u0004\u000fW\u0014Todd\\TL:\u007fnx;A\u0013c0\u001a.I\bXoT8,az+['/hY7KX-=g%X\n_\u000eji[8} Yi\u001f?j<R0k k5{2y8,3f/BXrhF\u0014\u0019\b^\u0017BjH:v3q\u0014o&o6;oW\fk5\u0005/J\\lQ\n<\u001d\u0014/>^+B\u000f\u0011";
      m[84] = "m\u0013Kr{\u001dnS\u00105\u0001\u0011'F7\nsLI\b\u001a\r}\u0015R\u000f\u00141n\u0012w\n\u0018*f\u001fA3 \u0005o2Q\u0017\n5nH4P\"#`KHP06cEy-(un\u0005[(\u0004p[\u0016:(C\u0017@\u0018f;+sM\u0013G8C\bNHa\u00123\u001ba7J(\u001f$H%D: &]93\u000f\u0000I?\u000eaTF 1\u001akZz";
      m[85] = "t\u0011\u001b;\u0003z,\u0015\u0016`3de\u0006\u0005\u000fn~9k\u001f\u0013HPtA;axh\u0019O8nzk\u0003j\u0012\u001b\fB\u0004J'.s{,S2\u001fO}\u0013z\u0002iOgyAH2vX\u0016S(*pB\u001bo0\u0017uDt\u0011\u001d\u001a\u000f\\pw\u001a?\n~\u0014E)4NY\u0005N\u001f\u001clz8h9jV_\te\u0013Q\ts P\u001doInpWyoIkw\u0016\u0010a]ay*";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoSign";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Puts stuff on your signs automatically\n%sMacros: <date> <name> <input>\n";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "<input>";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "<date>";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "<name>";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "\u0001\u0001\u0001\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "\u0001 \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "\u0001th";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "\u0001st";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "\u0001nd";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "\u0001rd";
   }

   static {
      String[] var29 = new String[]{
         "M\u0083|DY\u0082\u00ce",
         "\u0015\u008a\u00eb",
         "f9\u0016\u00bb\u00ea\u00b3",
         "\u00bd\u00b1p\u0093\u0089\u00b9\u00ac\u0084\u00ba\u00bf",
         "=\b\u00ee",
         "*Z\u009f\u0085\u00dbN",
         "x\u00da/",
         "\u0093G\u00db,\u00e6\u00d8\u00f34",
         "\u00c2\u000e\u001d",
         "\u008e\u00b0\u0004\"VN/",
         "\u00e1\u00d4i",
         "%\u00b9\u0084\u0017",
         "\u0002\u00d1n\u0092\u0017<\u00b2\u00ef\u00ca@\u00d3\u00cd0\u001b\u00dc(\u00b8\u00f5\u00ec\u00f1\u00d0D0p\u0085r\u00e1w\u0088y\u00f2\u009bz\u00eaj>l_f\u0098\u00f4\u00df\u00e2|c\u00ef#EY\u00e9k\u00e7\u00f1\u00d4\u00fas\u009a$\u0089J\u0019\u00b7\u00ca3\u0014\u00b3\u00b6\u00a0\u00dc\u00f1k",
         "\u0016\u00a9\u00df\u0081R\u00db\u0014Q",
         "\u0092L\u0017"
      };
      e = var29;
      String[] var30 = new String[15];
      f = var30;
      long[] var31 = new long[]{
         3613614669071334574L,
         -320605327648569364L,
         2665193087368839173L,
         -1725979478425260236L,
         -4678876589852828877L,
         1639496733212774962L,
         4033063017715743643L,
         3325433735023703769L,
         -1966200008386891254L,
         4206985513317580668L,
         1980275493388971076L,
         9052329737281883995L,
         913543991531428270L,
         2716482846940930191L,
         1735947222904197214L,
         369225308009895584L,
         -1153532165440986174L,
         6512682392368228091L,
         5614583036096462007L,
         -8350977297136836407L,
         669508648785938471L,
         -1288897268179916185L,
         2114652456060729763L,
         -4588331597710512999L,
         2078363305774368460L,
         -7039098767002851616L,
         -1103785685392667596L,
         7642066517751915324L,
         6850620082845789239L,
         -7391103388207029535L,
         -6996307872321257218L,
         9216238395567633812L,
         371888879094721151L,
         -8140276659773977300L,
         -6548023155293217314L,
         6972943317355468696L,
         -8889062067623078250L,
         6792689510306644225L,
         9045290065451124140L,
         -1976603644062351856L,
         6517538215836223723L,
         261962000312064616L,
         -2342516745575023114L,
         -6151149581960671715L,
         -296115257902589894L,
         -8067609205995211663L,
         -8651667245515664952L,
         4338798568886857991L,
         -9043407315660512458L,
         -1037998903078554242L,
         -1154191850776109875L,
         8241770313344922139L,
         6237635454961409505L,
         8665449922095149127L,
         -4951204986903168455L,
         882464007216941814L,
         6718964944989913730L,
         -1142466415635600377L,
         2626277601827319271L,
         5598923332302121258L,
         -2894864813454877088L,
         -852577583414117437L,
         943602476507519767L,
         9033030353426407390L,
         1839228193020029193L,
         2269130969841900476L,
         -683523221681042940L,
         -8785390829829086786L
      };
      g = var31;
      Integer[] var32 = new Integer[68];
      h = var32;
      long[] var33 = new long[]{
         2364114697354910393L,
         5761514132363351604L,
         2960079442214853653L,
         3338992430607902168L,
         3307097627060014809L,
         5256134667170032465L,
         7649655075636482538L,
         3791693932869268594L
      };
      i = var33;
      Long[] var34 = new Long[8];
      j = var34;
      Object[] var35 = new Object[]{
         "=]d\u0006\"c=]sZ.l'\u0016sD.y g#\u0019\u007f",
         "\u0000\u0016|Bt\\\u0000\u0016k\u001exS\u001a]k\u0000xF\u001d,;^)",
         "]kViv\u0014VdG&\u000b\fEcNo",
         "opFsI2d\u007fW<$6dccw\u0016+`\u007fSw",
         int.class,
         "\u0014d\u0002T\u0019\u0001\u001amE\\\u001e\u001aWl\b\u001d@97[XcC\u000f<k\u0015NCWK3DR<\u0014\u0013qxw&\u0001JDd~8\u001e\u000bf_w\u0003\u0007\u0000L`Z\u0019##qGL*\u0000Ai\u001cJD\u0006=m\u001eh\u0011;\rUj\r1\u00056bHI6\\#Rt|(>0Y\u0015\u007f9%69\u001a^\u0001\u0016\u0014nKp\u0014",
         "\u0019|>\u000f\b\u0018\u0012s/@i\u0016\u0019x+\u001a",
         "=sw\u0007\u0000C3z0\u000f\u0007X~{}N\u0007a:[\t93z\u0005[0_\rXiZ\u0017;\u001de;n\f\u00021i!t?\b\rj&w\u0000)\u0000h\u001et/\u001e={\u0000$.\u000b\"k\bx=\u0003*A!t+/PD\u0005shYXU&d>YY^\n\"\n!\u0019U(W8\",\u001a\u0014[\u0013\u0007\u0003CeQi\u000f9",
         "Oi(\t^_Df9F=RQ`",
         boolean.class,
         "nW\u0010'\u0000UeX\u0001hhUkW\u0012",
         float.class,
         "\u001d^\nrZG\u0013WMz]\\^V\u0000;g\u0010\u0004|uP_FAr\u0016|iZ'zSyIO\u0002P\u001cv|cFl\u001dk{|)Jmj`g\u0007|jLiz\u001bz\u001dUkD7AhK`JILK-WQ\biGf\u0000^#zLlv\u0010\u001e]\\YvY\u0012Pr}_\u0018#w\u0017ycF!JOFg",
         long.class,
         "\u0013go{\t|\u0018h~4n~\rc~\u007fU",
         ";\u000fzSG'5\u0006=[@<x\u0007p\u001aV}\u0007\"`r\u001d 8\u000f-\u0007_-\u0007\r\u0000LD\u001f\u0019\u00130t`\u0003!!\u0017nd\u00011?-\u0006~\u0001\u0018\"\u0010NDy\u000f&dl\u0019\u0019/8=Jk\u00127X\rOc\u001bo \u0000\r\u0016$f\u00039J\u001a>$\u0007f\fj$\u0019\b\u0000G\u0017&\u0017>\u0001\u000fD;3^\u0010y]",
         void.class,
         "37%1_,=>b9X7p?/xs\u0000)\u0017n0}u\u0011?NoZ\u000416Z:x{h\u0015o7O\u0012,e|(\u0003-<!c\n\u007f\u0006\u00104m\u001bt\f\u001ce~6t\f\u0006\u0016l6W\u0010-3_\u001bw\u0014\u001b%bd{\n\u000f0`\u001d|tl5c\n\u0000\u001a*\u0002A0Q%j\u0007<\u0011z&\nkN\u0011w",
         "([\u001eeHm]{\u0015jY\"<u\u001ea]xH",
         "~S\u007f-P`u\\nb<c{^l-\u0010",
         "9\u001bDm%s'\u0013^\"Hg?\u001f\\hjt",
         "93WD^=6*U\u000b4('7gJ\u0002$2&",
         "^t\u001a-s|@|\u0000b\u0019h@p",
         ")\u000f2g&\f'\u0006uo!\u0017j\u00078.\u0015;\f9Iy=V\b&n<\u0015\u000f\u00158r=\u001a'\u001e+j99\u000b\u001e\u0013]y\u007f$\u000e^Xs\b\u0000\"\u001d[s+31&$P\u001e9\u001e$$L|5|#L9|!>\u001c%a\f;\u0003>Mi}96$Dc,\u0013=0[n+\u0014\t\u001a}{%\u0013\n,pg\u0016",
         "?\u0018cGhj?\u0018t\u001bde%St\u0005dp\"\"%\\<5",
         "w.^6L\u0005y'\u0019>K\u001e4&T\u007fo#s\t\u0006+\u001c\u0013Mx\n8l\u001dw8\u001e\u001cH\u0013v\u001d\u001d=w\u0006t%*>I&L{\u0016jC\u0003Vy\u0004jr\u001fB%\u0015!}/|,\u0011\u000esRk\"\u001a1jR^\u0000?\u0002a\u000ej\u0002AlS0w\u0005\u001doJ\u0002\"\u0002\n\u0014_.-\bF\u001dO=t? 8f",
         "kOY\u0013i\u0010`@H\\\u0014\u0005rZJ\u001f",
         "Q!&6HzQ!1jDuKj1tD`L\u001b`+\u0016+",
         "^%\u001dDh#^%\n\u0018d,Dn\n\u0006d9C\u001f[\\7\u007f",
         "8\u0003{u#L&\u000ba:\\L7\u0017h",
         "0x\bfTt>qOnSosp\u0002/\fV\u000bo\u0015nwA:ERFkq<%rIm->udROc\u001e*g2xa\u0018ypxPw(HsN[}o)c;Sj1,ExQ,,)rG\bY/P\u0011cOL\u0014,Brzo\u0011XvyD\\\nQTYP\u007fkyKNRs\u0019%^<T",
         "!\f#mhx!\f41dw;G4/db<6oq1#",
         "\u000f\u0018Xt\u000b<\u000f\u0018O(\u00073\u0015SO6\u0007&\u0012\"\u001eoPd",
         "\u0002D\u0003R\u000e\u001a4a\u0003R\u0019F8n\u0019\u0019\u0019X8{\u001ehH\u0001o9V",
         "0CK\u0000&s>J\f\b!hsKAI!Q7k5>\u0015J\bk\fX+hdj+<;U6^0\u0005\u0017Y,D\u0003\u000f+Z+G<.&X\u0013D\u0013\u0019\u001bK\r\u0014\u0012\f\u0004[\u0005H\u0001\u0004\fq,D\u0017(vt\bCT^~e+T\u0002^\u007fn\u0007\u00126&?e%g\u0004%\n*\u0019k/\u0000%shaU\b\u001f80\u0002A9\u0007E>|P\u0003\u001br4N\u000e\f'u(`<<\"X/r\u0003Y*iob&<;X3V\u0004\u001d8]\u001eA(\u001c|u)S?]:-*E?T\u0018q\u0010e<'\u007fO)\u0011\u0010\u0004\u0018~8i6\u0014\u001eD\ft\b#,w\u0007U(\u0002\u001eh\u000e@\u0013\u001ex+\u0013d\f ",
         ">\u001cL\u0011c\u001e0\u0015\u000b\u0019d\u0005}\u0014FXy($IQ*c\u0007\u001b2\f?A\u0007\u0004(6\u00058=822\u001a? \u0001I(+r\u000bc=.\u000fo\u0000\u0004L7IY&b-\u000e3D\u0016\u0000;\u00035~9\u001f ;\nG%=A\u00117LH;\f88k\"e?-\u0011[\u001f8\u00151(BHc!\u0003\u0005k\b <5-\\",
         "\u0018uZmZM\u0018uM1VB\u0002>M/VW\u0005O\u001ap\u0000",
         "U\u001c+}kiV\\p:\u0011e\u001fIE:~k_UG\u0003RXN\u0019$+VK\n!*\u0016)n\t]`\u0019}QY;#&w0R8FxJ\u007f\\\u0002x\u001cVkz\u001ba#^ZW\\U!kD\f'{%p1\u000f.\"?\u007f?M\u0006bwUNJ4%\u001aC?\u000f,^\u0017rl~5!+V9o!]Fpp\f\u0003#%hlM\u0017\u001a",
         "[GFHCY\\\u000b\u001a\u0019=L\u0017\u001aB4\u0005x^wHB\u0007b^g\u0016ND`DkM\n\u0003u\u0005|\u001b\f^tDFDIRX\u0007Jp\u001f\u0001ut|l([hxOBN\\\u0019e\u0007\u0010\u0010\u0002Hd\u0007p\u0018^B\u0003F{\u0015\u0004k\\_\u00174{xElUMYPJ\u0007h=r\u0014\u0005Kh ZcXQFr\u0003SQ\b\u0017\u001b\rG[\u0006+",
         "jG:>jX2Z9xPVvQ-h6AWJ2h\u0015\\oO6~P\fb\u0013&;?XuL=\u0005",
         "C\u007f\u0019-^hP\"\u000b&.#Gd.*U3Py\u001a;O?L\u0018[*Q`TsXxD>*\"\u0010.T<\u0014b\r~SX@#\u001b\u007f_8Re\u0018}.",
         "{\u0006I3K~=\nEz0e\"\u0015r#L\u007f\u0018\u000ev&Wm8i\u00020Y~ WB-\tyDY\u0007 Q:|\u0018\u0003x\u0000\u0004",
         "c\u0010b\u0017=sd\\>FCf/Mua\u0018AI\u0018Rp|9e[WO\u001fyQ\u001f>q9y2#`` `c\u0003ll\t=e'7\u00172Ej0Vk\u001aMN%UL<{z\u0003`]&jR=M\u0014\u0003ax-rn\u001aZz\u000eB\u001d\u000f;m\u001a5m\u0004RH+TS\"Rs0md\u0004xe\u0011V-\"s<\u00076N:o}\u0013\u000f",
         "O&P<!\u000fAh\u0002gAma n\u0007 TJ;\u0002\f|\u0006[\u0018`\u0012~f|?[-$\u0007\u0018\u0018X$0\u0007|\u0018\u00056\bdT\u0006ok>fl\u0015V=<[gfUj\u000fRk?p,\rE|7b\n\u0019Dz\b\u000e\u001c\u0005Zeg],3Q\u0019\u001bX\u000b\u0011yKan\r\u0001To\u001fOo\u0001OE\u0014\u007fVpV\u001d)\u00019$AB2?l3V_<\u0001,.\u0006XX",
         "ul{\u007f%\u0007v|z\"N\u001a!`\u001e.'G9.qz0\u0018\"\u0010/vv\u000ev\u007f{a)\u0015H!w'?A'u`x$\u007f",
         "\u0006HS?*,\u0017H\u001e;S}\fPD5/\u0013\u0005\u001bXa#(\u0005LEdS*\u0006U\u0019\"8)T@G\\",
         "Z\u0001U\u000e\u000b#]M\t_u6\u0016\\EV\u00197F-YY\u000e(V\u0012}qJ\u001cX\u000e^P7\u0012B+[{\u00131a(hM--\n+ei\u0010\u0013t\"f\r\u0012+[\u0011frI0\u000b;W\f\u000f7~\u000ezi\u0014\u000ek\u0013BK\u0005cK@sL\b\u001a\u0003\u000f^\b\u0018\u0012g=uYOlP2]~\u0012\u0002p\u001bW4\u0017!VMUW\f#\u0007\u001c8",
         "z\u0006\u001b\u000bW%$\u0005@[hp,\u0006z\b\fb,z\u0018\u001dUt:F[\u001f\u0017gA",
         "\u0000\u0010hc\bkT\u0011,{md\u0000VM~\bfmD fP{VDw{U\u000b",
         "RN_\u0010\u0018\u0010\nJRK(\u000eCYS?d\u0013QKY\nY23\u0019z$N\u001b!%G\u0019Q/T\u0004m\u0018i26\u001c~\u001dLT*\u0016q\u0013\u0014&P)\u0000CG77(\u00071t\")\u0010p\u0003IV\f)\u00064c\u001aQ1r\u0017i-\r\u0005\u0002BJ&*\u000eG\u0011v7&;\u0001Co\u0019WM@Ea-#\u0012az\u0013\u0017P\u001f\u0002@M\u0014\u000bO=CE\u0014W\u000bV@\u0017\u0001\tu",
         "\u0004 56\u0011\"\u0007r ho3P5.g\u0004$=w!a\u00126Q\"$6WI\u0007&%s\u0010%R#r6opP2rp\u0004s\u0002',\u000e",
         "e6\u0005]\u0007,~4T\fj*j8\t\u0007\u0006\u0018;uY\\QO9>\u0003^V&7*\tPj*=#\u0013\u001cZ/e8\u0015`",
         "v-Ha\u0003J.)E:3Tg:vKbZ\u0019+LWUP+uCkRL\u0005Gsn\u007fK\u0017x\u0016fN\u000b\u0007]sw\u007fW3\u007fRtzz$SS0RM6D\u0012v\nN D\u001bTVt\u0000Gh3hMtkKTY\\\fM[Rch\u0011sl`Pc0SMROj%hQ4\fw\u0001wo\u000bQC'+GhJAvz*5I[u*C;]Q{\u0016\u0014qY\u000fw\u007f\u001aeS\u0001K",
         "6\u001d'\u0012U?p\u0011+[.+m\u0015?\u001fp,m\u000f;c\u001ezk\u0013h[_~3BV",
         "S4X?I\u0007_h\u0002av\u001d\u0010\"\u0012u\u0011\u0004pV-v4 FS.ZLEeT\u0017m(\teb\u0017E)\u0017Vb4F\bDPD\tM<(GnSU\u000e\u0013S@\u0007`\n\u0006~n\r}K\u0002zrU?\u000bB@VR[\u000e5DuRK2\u0003Vr\ri\u00182xg5>3)\u00011\u0005\u007f\u001b\u0016MC:\u0004\u0019\u001eEu\u0001vL\u001d\u0005>hnM\u0001\u0004\u007f\b|\u000b\u0002\u0006\u000e",
         "\fxca[s_~g{9s\u0003/\u0002,E'\u00048>oGe\u0017C<jS$S*2~Y*o",
         "i\fh\u001f\u00168g\u0015h\"\u00196k\b~N+b)W'\"E6hPgIFd}\u000e\u0019",
         "\"!r>4r'!pkSej`\u000f;oz\u00180\u0003XlR}\u00073o+f\u001c\u0017rY\fC\u0018\u0001p_\u0014\\\u000bu\u0010D6~+1\u0006Y4J:\u001e\u0005h#A\u0016vwQhF\f'!o9\\y\u0010(OiZx5\f0\u0015N\u001c16_\tZ;\"\u0006@.: |\u000fq2=8=\u000e=#^\u00142\r\u00019;?t;a+}<vJ",
         "?-^c\u0019\u00181c\f8yN.6lt&n(oiC%q\u0016:VD\u0017t\u0004._p%d\t\u000fPU\u000bq<\u0014kQ:pl\u001cT8\u0015K\u00189HW\u001bHj4\nH&wm\u0014\u000eC$K1kZO\u0017x\u000e?\rQDS\u001f-O{@\u0014\u001b8uD\u001dg/.n{\u0015B\u0014\b\u007fD\u0003R.7C\tETh8J5\u0006V*+1cBQm\"Qq\u0004RoS",
         "v\u0001>=cnuS+c\u001dk(\u0016$lay\"\u0000An{g,\u001e15&ztlxhb=1\u0007{:wcO",
         "\u0007vd7$8_ril\u0014&\u0016aC\u0016t\u0001U/L2.#k}_gw\u0011^\nd&(%\u0000qm\u001aX\u0004`\u0012J\u0000h\u000f\n\u0000:awz\n*I\u001ds\u0000Fu[6k,Eu\\9S9~\u0006;'^\"\u0004(jaj\u0007b3`?n\u0018vpk\u0004x\u0006\u000b)T\u0004T\u001f`\u0016B\u0006S\u0007|&B]u3\u0005+?>m/D?\u0006cn)\u0004qomz#\nMlfm{K-~ ny:",
         "%{#\u001fWe}\u007f.Dg{4l;-8\\uq\u001eL\u0001$#\u007f\n<W[`\u0003\u0000))fU\u0005\u007f\r\u0005}u\u000f\u0007E\u0016X(\u0019\r(VT]\u001b:N;R^~\"\u0019^L\"\u0005\n\u001b\b]'&\"J$AW\r:28^{8yL\u0003WE\u001a\u0001+(Az\u000f\u00019\u000bzs\u0012\u0004\u0011\u0006_b\u0004,u]lq:%K\u001dq!=AL\na >*OXt~@",
         "y\u0006_w\u007fG!\u0002R,OYh\u0011m#.C=bbM)\u0007/y\u0004O\u0016\u00064^o&\u001e|~c\u0001L\u0010\u0004\bE}Z+\u0000&[BB\u0000f:GSC+|9}cW~zx\\c`\u0005b|\u007fz!+S=rZ'\u001dG\u007fSMZuG\u007f@Mr>\u0000\u0000DY]5{'bs}vZ\u0000Qx\u001dvQ;\u0005Cvu\u0003.[='=U>Y\u0003g \u00059=P\u007f=_=\u0002A\u007fp[D",
         "\u0010]7c\u001b\u0010\u0013\u000f\"=e\u0000TZ3'\u001f\u001aO_Ha\u0017\u0012STv!\nBT0r)\f\u0001M\u000e24\\\u0006)\t%$]\u0005B\nw1\u0003{",
         "I]Nj\u001d}\u001d\\\nrxrI\u001b7,\nt^\u0003\tl\u0017$Yg\rd\u0011g@YMyA`$",
         "\u0019LN>\u001foAHCe/q\b[V.sL]NA\u001bJyN-^e\u001f~V2g\fRO}\u0017A;oI\u001a8h\u001emu}2v\u000boH\u0019\u0006f\rCEI\u0005O)nz^<k;_ty)V\u001dbUE&m0iPV0h\u0005rRB\u0018v\u0019\u0013EN\u001aC1Kpk\ba\u001bHztKnT\u0015fM\rHjU{\u001d\n,n]}^\u0013\u0012.@-Yw\u00159P,Z\u001c\u0016kEr$",
         "a\u001f\u0012p\u0018- N\brv!}](q\f\"3-.c0\u000b`MZ,; =-)s(};\u001b\u0007U6\u000f;A\u0019uM/+H))\u0006:\u001f\u0011?q\u0017+\u0012M\u0002^/!\u00112SM\u0018{<(9C:%?+\u0019S\n\u0002\u001c\u0000\u0012NM&a-8V\u0017%,1\u0002A*=n6,\\.\"=//\u0011L68\u000b\u0007/\f+h\fc/\f.oM\n!\u0018$aq",
         "U \u0014kj\u0013\u000bgPa\u0016\u0010\t \u0004 m\u0007dd\u001b3l\u000eZ$\u0006ckj^,\u0000 rT\u001e1P'\u0016",
         "-\u0018\u0006\n]\u000f*\u0015ZR>QfS\u0014YDm::\u0004jc\u0005&&=p}{w']hdQ\u0006\u0006\u0016Z\u0002m!/&~~\fz:\"BD\t5'Vo{\u0005\u0016\u0006+Vxv\u000f\u0001%mAT\u00010\"wqn\u0016\u0013\u001aQ~\ts\u0000\rhpS80]Q_\u000b*O\u0000znR\u0000\u0005\u0016qa\u007f'\u000463F\u000b*D[XGF.\u001af",
         "*_|\u007f,:~^8gI5*\u0019De2&.\u0003nnI7}\u001cyf)c|Xa\u0003",
         "@r3!73E*('KfH44<'T\u0019yddt\u0003\u001b2>ewj\u0015&4kKeG3h<%|A+%[",
         "M;?:iaN+>g\u0002|\u0011!Z`pp\n#d m \rG`(kc\u0014y 5;dp}(3x}N=5c\u007f\u0019",
         " \u001d\u001d-!}~ZY']~|\u001d\rf&i[\u0012\u001cq&\u0004+\u0011\tf9:k\fYa]>c\n\u001axc~~Z\u001d\u001c",
         "\u001d\u001c\rc\u0016\u000eN\u001a\tyt\u001f\u0019C\b\u0012H\u001bCL\u0017.\u000b\u0019\u0001_l",
         "I\u001e&\u001c+oE\u0019$xp9[\u001b>\u0014Bm\u001aGixk0VF3\u001be)V{",
         "of&~}$1e}.B{x6RN'd8+hJ\bu\u0005qH[=q\u0010Xge p?Ksj+lozZX\u0005T\u001ek|S=W:qh~$b&|!u\tp\nz#[)p\fKsKs'\u0011e%.0}\u001fY(z\u0004$\u001es}e9@6kHH\u000ee\u000bX],\u0005fiAZ\u0014xl=`}*8qmg\u0019*8tj&p$,~d\u001a",
         "G\u001c.k\u0002\u0016DN;5|\u0016\u0019\u0017-:\u001d\u001b\u0005qk8\u0013\u0000\u0001\u001d>=DE~O+9BA\u0017A?3L}",
         "\"c7<\u001c\u0016-);?x\u001e)5-<\u0011\u0012\u0010;-,\u0015tp(#oD\u001d~<)ax",
         "\r\u000eLpL\rR\u0002\u0010/+\u000b\u0005\u0014q0Q\u0005\u000e\u0007*uF\u001bP\u0016Av\u0014\u000e\u000eh",
         "]Iys#(^\u001bl-]'\tBi7=C^Vo19}\u001eK?6]",
         "\u0019\u0000On\u001ak\u001aRZ0da['T?\u0002c SJ<Z<I]^6T\u0000",
         "H\b\u001b\"FO\u001b\u000e\u001f8$GP~\u001f+XW+\r\u00009\u001a\u001aB\u0003\u00143\u0014&",
         "rKVPV\u0013!MRJ4\u0002|\u001dT!\b\u0006,\u001bL\u001dK\u0004n\b7",
         "X*3Qe^\u0000.>\nU@I=-\u0004\u000fW\u0014Todd\\TL:\u007fnx;A\u0013c0\u001a.I\bXoT8,az+['/hY7KX-=g%X\n_\u000eji[8} Yi\u001f?j<R0k k5{2y8,3f/BXrhF\u0014\u0019\b^\u0017BjH:v3q\u0014o&o6;oW\fk5\u0005/J\\lQ\n<\u001d\u0014/>^+B\u000f\u0011",
         "m\u0013Kr{\u001dnS\u00105\u0001\u0011'F7\nsLI\b\u001a\r}\u0015R\u000f\u00141n\u0012w\n\u0018*f\u001fA3 \u0005o2Q\u0017\n5nH4P\"#`KHP06cEy-(un\u0005[(\u0004p[\u0016:(C\u0017@\u0018f;+sM\u0013G8C\bNHa\u00123\u001ba7J(\u001f$H%D: &]93\u000f\u0000I?\u000eaTF 1\u001akZz",
         "t\u0011\u001b;\u0003z,\u0015\u0016`3de\u0006\u0005\u000fn~9k\u001f\u0013HPtA;axh\u0019O8nzk\u0003j\u0012\u001b\fB\u0004J'.s{,S2\u001fO}\u0013z\u0002iOgyAH2vX\u0016S(*pB\u001bo0\u0017uDt\u0011\u001d\u001a\u000f\\pw\u001a?\n~\u0014E)4NY\u0005N\u001f\u001clz8h9jV_\te\u0013Q\ts P\u001doInpWyoIkw\u0016\u0010a]ay*"
      };
      m = var35;
      String[] var36 = new String[86];
      var36[4] = "java/lang/Integer";
      var36[9] = "java/lang/Boolean";
      var36[11] = "java/lang/Float";
      var36[13] = "java/lang/Long";
      var36[16] = "java/lang/Void";
      n = var36;
      int var28 = 693784394;
      String var27 = "MMM yyyy";
      m$$XvuGGQXvdeenGhr6T4ak0kSNTRUTS29uQzKqOW05TgKH9YtDzz4LsBLr8AViA0LEJtDpW1uzrOmn0T5YQbMnNCGFLFjLnH54n = m$$X6iwqWWXn3cL1ZQ2xkZ3YH2V4YW0DpHOl4jnwWGRvrfVlHuHVB9N4iVuBV0JO4lgqGo2Zs3fxO2s3uxgy4LqlHrOkWFh1nLdM(
         var27, var28
      );
   }

   record MioType1395(BlockPos a, boolean b, long c) {
   }
}
