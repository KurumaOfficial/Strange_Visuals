package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.function.Predicate;
import net.minecraft.util.crash.CrashException;

public final class MioType1613 extends MioType0042 {
   public MioType1613(String var1, MioType0478 var2) {
      super(var1, var2);
   }

   public MioType1613(String var1, MioType0478 var2, Predicate var3) {
      super(var1, var2, var3);
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(String var1) {
      String var4 = ":";
      String var3 = var1;
      String[] var2 = var3.split(var4);
      if (var2.length == 1) {
         MioType0478 var6 = new MioType0478(var1);
         MioType1613 var5 = this;
         var5.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var6);
      } else if (var2.length == 2) {
         MioType0478 var8 = new MioType0478(var2[0], var2[1]);
         MioType1613 var7 = this;
         var7.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var8);
      }
   }

   @Override
   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      String var10001 = recoveredText$0();
      MioType1613 var2 = this;
      MioType0478 var10002 = (MioType0478)var2.getValue();
      int var4 = 301791371;
      MioType0478 var3 = var10002;
      String var7 = var3.getName(var4);
      String var6 = var10001;
      JsonObject var5 = var1;
      var5.addProperty(var6, var7);
      var10001 = recoveredText$1();
      MioType1613 var8 = this;
      MioType0478 var9 = (MioType0478)var8.getValue();
      String var12 = var9.m$$GG1jveGPKTO9fBR5cKTYlcP444LevIMLaz27VLWtpGglBsI6fayOnbHDSTNLaAgqHVshqA3JYmADcy1ogzxTuIuvat1h4EIxB();
      String var11 = var10001;
      JsonObject var10 = var1;
      var10.addProperty(var11, var12);
      return var1;
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var5 = var1;
      JsonObject var2 = var5.getAsJsonObject();
      String[] var7 = new String[]{recoveredText$0(), recoveredText$1()};
      JsonObject var6 = var2;
      if (MioType1380.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7)) {
         String var9 = recoveredText$0();
         JsonObject var8 = var2;
         JsonElement var10 = var8.get(var9);
         String var3 = var10.getAsString();
         String var12 = recoveredText$1();
         JsonObject var11 = var2;
         JsonElement var13 = var11.get(var12);
         String var4 = var13.getAsString();
         MioType0478 var15 = new MioType0478(var4, var3);
         MioType1613 var14 = this;
         var14.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var15);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "category";
   }
}
