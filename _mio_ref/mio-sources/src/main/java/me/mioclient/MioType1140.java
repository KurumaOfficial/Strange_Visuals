package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.crash.CrashException;

public class MioType1140 implements MioContract1450 {
   private final MioType1310 m$$50294c9D4ZOSQ53tafH3cdxW90v20PNsVYp952nnl1d5BLMj2I8rcTMkN3R0ZrymQ93RglwsXuqzS4lbzG5pjJuP56AvJH3nY = new MioType1310(
      recoveredText$0(), Registries.ITEM
   );
   private final MioType1310 m$$DxqE9lT8xBw89Wn7Ohy4Gh7ZBRkt3hO1dzDEw2XSAH5i6MPB7I72QJg0WzPWHU7dbJmb6cx70snRTISFf26zC4vmkShvZ0u3N = new MioType1310(
      recoveredText$1(), Registries.ITEM
   );

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Item var1, MioType1140.MioEnum1141 var2) {
      MioType1140.MioEnum1141 var5 = var2;
      MioType1140 var4 = this;
      MioType1310 var6 = var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
      Set var10000 = (Set)var6.getValue();
      Item var8 = var1;
      Set var7 = var10000;
      boolean var3 = var7.contains(var8);
      MioType1310 var9 = this.m$$50294c9D4ZOSQ53tafH3cdxW90v20PNsVYp952nnl1d5BLMj2I8rcTMkN3R0ZrymQ93RglwsXuqzS4lbzG5pjJuP56AvJH3nY;
      var10000 = (Set)var9.getValue();
      Predicate<Item> lambdaLocal11 = var1x -> var1x.equals(var1);
      Set var10 = var10000;
      var10.removeIf(lambdaLocal11);
      MioType1310 var12 = this.m$$DxqE9lT8xBw89Wn7Ohy4Gh7ZBRkt3hO1dzDEw2XSAH5i6MPB7I72QJg0WzPWHU7dbJmb6cx70snRTISFf26zC4vmkShvZ0u3N;
      var10000 = (Set)var12.getValue();
      Predicate<Item> lambdaLocal14 = var1x -> var1x.equals(var1);
      Set var13 = var10000;
      var13.removeIf(lambdaLocal14);
      if (!var3) {
         MioType1140.MioEnum1141 var16 = var2;
         MioType1140 var15 = this;
         MioType1310 var17 = var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16);
         var10000 = (Set)var17.getValue();
         Item var19 = var1;
         Set var18 = var10000;
         var18.add(var19);
      }

      return !var3;
   }

   @Override
   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      String var10001 = recoveredText$2();
      MioType1310 var2 = this.m$$50294c9D4ZOSQ53tafH3cdxW90v20PNsVYp952nnl1d5BLMj2I8rcTMkN3R0ZrymQ93RglwsXuqzS4lbzG5pjJuP56AvJH3nY;
      JsonElement var5 = var2.toJson();
      String var4 = var10001;
      JsonObject var3 = var1;
      var3.add(var4, var5);
      var10001 = recoveredText$3();
      MioType1310 var6 = this.m$$DxqE9lT8xBw89Wn7Ohy4Gh7ZBRkt3hO1dzDEw2XSAH5i6MPB7I72QJg0WzPWHU7dbJmb6cx70snRTISFf26zC4vmkShvZ0u3N;
      JsonElement var9 = var6.toJson();
      String var8 = var10001;
      JsonObject var7 = var1;
      var7.add(var8, var9);
      return var1;
   }

   @Override
   public void fromJson(JsonElement var1) {
      if (var1 instanceof JsonObject var2) {
         String var4 = recoveredText$2();
         JsonObject var3 = var2;
         if (var3.has(var4)) {
            MioType1310 var10000 = this.m$$50294c9D4ZOSQ53tafH3cdxW90v20PNsVYp952nnl1d5BLMj2I8rcTMkN3R0ZrymQ93RglwsXuqzS4lbzG5pjJuP56AvJH3nY;
            String var6 = recoveredText$2();
            JsonObject var5 = var2;
            JsonElement var8 = var5.get(var6);
            MioType1310 var7 = var10000;
            var7.fromJson(var8);
         }

         String var10 = recoveredText$3();
         JsonObject var9 = var2;
         if (var9.has(var10)) {
            MioType1310 var15 = this.m$$DxqE9lT8xBw89Wn7Ohy4Gh7ZBRkt3hO1dzDEw2XSAH5i6MPB7I72QJg0WzPWHU7dbJmb6cx70snRTISFf26zC4vmkShvZ0u3N;
            String var12 = recoveredText$3();
            JsonObject var11 = var2;
            JsonElement var14 = var11.get(var12);
            MioType1310 var13 = var15;
            var13.fromJson(var14);
         }
      }
   }

   @Override
   public String getConfigName() {
      return recoveredText$4();
   }

   public MioType1310 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1140.MioEnum1141 var1) {
      return var1 == MioType1140.MioEnum1141.ALWAYS
         ? this.m$$DxqE9lT8xBw89Wn7Ohy4Gh7ZBRkt3hO1dzDEw2XSAH5i6MPB7I72QJg0WzPWHU7dbJmb6cx70snRTISFf26zC4vmkShvZ0u3N
         : this.m$$50294c9D4ZOSQ53tafH3cdxW90v20PNsVYp952nnl1d5BLMj2I8rcTMkN3R0ZrymQ93RglwsXuqzS4lbzG5pjJuP56AvJH3nY;
   }

   public static MioType1140.MioEnum1141 m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(
      Item var0, int var1
   ) {
      MioType1140 var2 = MioClient.m$$9F9WOjQoJ18cgOgbhGqOMsQn5XJ4umCz0rmHvjlML1lclP3BUzHUeHr26QTVYY8Yh2G92Kncmbr76TnK7WTiDwMjy7lxCVtqq;
      if (var2 == null) {
         return null;
      }

      MioType1310 var3 = var2.m$$50294c9D4ZOSQ53tafH3cdxW90v20PNsVYp952nnl1d5BLMj2I8rcTMkN3R0ZrymQ93RglwsXuqzS4lbzG5pjJuP56AvJH3nY;
      Set var10000 = (Set)var3.getValue();
      Item var5 = var0;
      Set var4 = var10000;
      if (var4.contains(var5)) {
         return MioType1140.MioEnum1141.NEVER;
      }

      MioType1310 var6 = var2.m$$DxqE9lT8xBw89Wn7Ohy4Gh7ZBRkt3hO1dzDEw2XSAH5i6MPB7I72QJg0WzPWHU7dbJmb6cx70snRTISFf26zC4vmkShvZ0u3N;
      var10000 = (Set)var6.getValue();
      Item var8 = var0;
      Set var7 = var10000;
      return var7.contains(var8) ? MioType1140.MioEnum1141.ALWAYS : null;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Never";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Always";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "never";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "always";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "glint.json";
   }

   public enum MioEnum1141 implements MioContract1193 {
      NEVER("never"),
      ALWAYS("always");

      private final String m$$2Ug9tib4TA27mP3ox9p75KKCscR65BaOoH8rhPseeDlNGxutUMUBRd9QP1BWPH8q6NdndEPBJL1IqRxveYhyputluHP5kxkS0;

      MioEnum1141(String var3) {
         this.m$$2Ug9tib4TA27mP3ox9p75KKCscR65BaOoH8rhPseeDlNGxutUMUBRd9QP1BWPH8q6NdndEPBJL1IqRxveYhyputluHP5kxkS0 = var3;
      }

      @Override
      public String getName() {
         return this.m$$2Ug9tib4TA27mP3ox9p75KKCscR65BaOoH8rhPseeDlNGxutUMUBRd9QP1BWPH8q6NdndEPBJL1IqRxveYhyputluHP5kxkS0;
      }

      // $VF: synthetic method
      private static MioType1140.MioEnum1141[] m$$TWnFo1GwXD7dpKBTx2bKCiW7Nxw9pWljVaaI34mAoTRKOWzrQ9g8LGNTlCDElcAiH23ptE47MZmfweWuPF4g6LpQfkorZ15v9() {
         return new MioType1140.MioEnum1141[]{NEVER, ALWAYS};
      }
   }
}
