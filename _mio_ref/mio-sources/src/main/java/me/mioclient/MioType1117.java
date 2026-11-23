package me.mioclient;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;

public class MioType1117 implements ArgumentType {
   public static MioType1117 relativeFloatArg(int var0) {
      return new MioType1117();
   }

   public MioType1117.MioType1118 parse(StringReader var1, int var2) {
      try {

      boolean var3 = false;
      StringReader var5 = var1;
      if (var5.peek() == ((66172 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0)) {
         var3 = true;
         StringReader var6 = var1;
         var6.skip();
      }

      StringReader var7 = var1;
      float var4 = var7.readFloat();
      return new MioType1117.MioType1118(var4, var3);
   
      } catch (Throwable $sourceException38) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException38);
      }
}

   public record MioType1118(float a, boolean b) {
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.Object parse(com.mojang.brigadier.StringReader arg0) {
      return this.parse(arg0, 1934454682);
   }
}
