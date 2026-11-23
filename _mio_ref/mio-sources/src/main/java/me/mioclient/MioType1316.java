package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Predicate;
import net.minecraft.util.crash.CrashException;

public final class MioType1316 extends MioType0042 {
   public MioType1316(String var1, Boolean var2, Predicate var3) {
      super(var1, var2, var3);
   }

   public MioType1316(String var1, Boolean var2) {
      super(var1, var2);
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(String var1) {
      String var10000 = recoveredText$0();
      String var3 = var1;
      String var2 = var10000;
      if (var2.equalsIgnoreCase(var3)) {
         MioType1316 var4 = this;
         Boolean var5 = (Boolean)var4.getValue();
         boolean var6 = !var5;
         Boolean var8 = var6;
         MioType1316 var7 = this;
         var7.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var8);
      } else {
         if (!var1.equals("0")) {
            String var10 = recoveredText$1();
            String var9 = var1;
            if (!var9.equalsIgnoreCase(var10)) {
               if (!var1.equals("1")) {
                  String var15 = recoveredText$2();
                  String var14 = var1;
                  if (!var14.equalsIgnoreCase(var15)) {
                     return;
                  }
               }

               boolean var16 = true;
               Boolean var18 = var16;
               MioType1316 var17 = this;
               var17.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var18);
               return;
            }
         }

         boolean var11 = false;
         Boolean var13 = var11;
         MioType1316 var12 = this;
         var12.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var13);
      }
   }

   @Override
   public JsonElement toJson() {
      MioType1316 var1 = this;
      return new JsonPrimitive((Boolean)var1.getValue());
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var2 = var1;
      boolean var3 = var2.getAsBoolean();
      Boolean var5 = var3;
      MioType1316 var4 = this;
      var4.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "toggle";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "false";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "true";
   }
}
