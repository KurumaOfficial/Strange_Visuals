package me.mioclient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.village.TradeOffer;

public final class MioType1067 {
   private final Map m$$rKA9dGBwFQWhPISMl70I28Ve2LYQyDdNT1fgVNlJFZ1q0eJpNMZnJqMB0Usm6KSl9aAkK8Pj18JR3eRSuw7J6kDw4oQc4lzoR = new HashMap();

   public List m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(int var1, int var2) {
      Map var10000 = this.m$$rKA9dGBwFQWhPISMl70I28Ve2LYQyDdNT1fgVNlJFZ1q0eJpNMZnJqMB0Usm6KSl9aAkK8Pj18JR3eRSuw7J6kDw4oQc4lzoR;
      int var4 = var1;
      Integer var6 = var4;
      Map var5 = var10000;
      MioType1067.MioType1068 var3 = (MioType1067.MioType1068)var5.get(var6);
      return var3 == null ? null : var3.m$$3ulhoOYzwnaucIOQvBsY4fjrqvcNQpY9qnVAVQWZzuiNZEWb3HYhND5ZBGZTYKHonHkpDwNiXPDDYGENdzXAbrdRczNlPlzeg;
   }

   public long m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(int var1, int var2) {
      Map var10000 = this.m$$rKA9dGBwFQWhPISMl70I28Ve2LYQyDdNT1fgVNlJFZ1q0eJpNMZnJqMB0Usm6KSl9aAkK8Pj18JR3eRSuw7J6kDw4oQc4lzoR;
      int var4 = var1;
      Integer var6 = var4;
      Map var5 = var10000;
      MioType1067.MioType1068 var3 = (MioType1067.MioType1068)var5.get(var6);
      return var3 == null ? 0L : var3.m$$vT9BQf47FFGArDxu1VsSKsIXu7b2pjzxnXkkdgwLAXSRCslMz4WHPDVfp2S76JlOcDNTZn8JpD5dkhQzN64yfZF0c5u2pDhWU;
   }

   public synchronized void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MerchantEntity var1, Iterable var2
   ) {
      if (var1 != null) {
         Map var10000 = this.m$$rKA9dGBwFQWhPISMl70I28Ve2LYQyDdNT1fgVNlJFZ1q0eJpNMZnJqMB0Usm6KSl9aAkK8Pj18JR3eRSuw7J6kDw4oQc4lzoR;
         MerchantEntity var7 = var1;
         int var8 = ((Entity)var7).getId();
         Integer var10001 = var8;
         Function<Integer, MioType1067.MioType1068> lambdaLocal11 = var0 -> new MioType1067.MioType1068();
         Integer var10 = var10001;
         Map var9 = var10000;
         MioType1067.MioType1068 var3 = ((me.mioclient.MioType1067.MioType1068) (java.lang.Object) (var9.computeIfAbsent(var10, lambdaLocal11)));
         var3.m$$vT9BQf47FFGArDxu1VsSKsIXu7b2pjzxnXkkdgwLAXSRCslMz4WHPDVfp2S76JlOcDNTZn8JpD5dkhQzN64yfZF0c5u2pDhWU = System.currentTimeMillis();
         List var12 = var3.m$$3ulhoOYzwnaucIOQvBsY4fjrqvcNQpY9qnVAVQWZzuiNZEWb3HYhND5ZBGZTYKHonHkpDwNiXPDDYGENdzXAbrdRczNlPlzeg;
         var12.clear();
         Iterable var13 = var2;
         Iterator var4 = var13.iterator();

         while (true) {
            Iterator var14 = var4;
            if (!var14.hasNext()) {
               return;
            }

            Iterator var15 = var4;
            TradeOffer var5 = (TradeOffer)var15.next();
            TradeOffer var16 = var5;
            if (var16.isDisabled()) {
               MioType0491 var18 = MioType0491.m$$MeOv1tRXLf1VSGmT1xmFuHY036BK7AajOg9ssv2RshNcXAeyWepH9s9aMfHA78TvEsx1GOKnPt6ylanMYyloZxv1lheS6w7T6;
               List var17 = var3.m$$3ulhoOYzwnaucIOQvBsY4fjrqvcNQpY9qnVAVQWZzuiNZEWb3HYhND5ZBGZTYKHonHkpDwNiXPDDYGENdzXAbrdRczNlPlzeg;
               var17.add(var18);
            } else {
               TradeOffer var19 = var5;
               MioType0491 var6 = MioType0491.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var19);
               MioType0491 var21 = var6;
               List var20 = var3.m$$3ulhoOYzwnaucIOQvBsY4fjrqvcNQpY9qnVAVQWZzuiNZEWb3HYhND5ZBGZTYKHonHkpDwNiXPDDYGENdzXAbrdRczNlPlzeg;
               var20.add(var21);
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static class MioType1068 {
      private final List m$$3ulhoOYzwnaucIOQvBsY4fjrqvcNQpY9qnVAVQWZzuiNZEWb3HYhND5ZBGZTYKHonHkpDwNiXPDDYGENdzXAbrdRczNlPlzeg = new ArrayList(10);
      private long m$$vT9BQf47FFGArDxu1VsSKsIXu7b2pjzxnXkkdgwLAXSRCslMz4WHPDVfp2S76JlOcDNTZn8JpD5dkhQzN64yfZF0c5u2pDhWU;
   }
}
