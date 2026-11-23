package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public abstract class MioType0844 extends Module {
   public MioType0844(String var1, String var2, MioEnum1311 var3, String... var4) {
      super(var1, var2, var3, var4);
   }

   public MioType0844(String var1, MioEnum1311 var2, String... var3) {
      this(var1, "", var2, var3);
   }

   @Override
   public boolean isDrawn() {
      return false;
   }

   @Override
   public boolean isToggled() {
      return true;
   }

   @Override
   public void disable() {
   }

   @Override
   public Keybind getKeybind() {
      return Keybind.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt;
   }

   @Override
   public JsonElement toJson() {
      JsonElement var2 = super.toJson();
      JsonObject var1 = var2.getAsJsonObject();
      String var4 = recoveredText$0();
      JsonObject var3 = var1;
      var3.remove(var4);
      String var6 = recoveredText$1();
      JsonObject var5 = var1;
      var5.remove(var6);
      String var8 = recoveredText$2();
      JsonObject var7 = var1;
      var7.remove(var8);
      return var1;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "enabled";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "key";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "state";
   }
}
