package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Predicate;

public final class MioType0231 extends MioType0042 {
   public MioType0231(String var1, String var2, Predicate<String> var3) {
      super(var1, var2, var3);
   }

   public MioType0231(String var1, String var2) {
      super(var1, var2);
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(String var1) {
      String var3 = var1;
      MioType0231 var2 = this;
      var2.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT((Object)var3);
   }

   @Override
   public JsonElement toJson() {
      MioType0231 var1 = this;
      return new JsonPrimitive((String)var1.getValue());
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var2 = var1;
      String var4 = var2.getAsString();
      MioType0231 var3 = this;
      var3.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT((Object)var4);
   }
}
