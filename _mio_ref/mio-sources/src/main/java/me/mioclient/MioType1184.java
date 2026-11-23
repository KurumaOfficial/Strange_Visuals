package me.mioclient;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.util.function.Consumer;
import me.mioclient.portable.NativeBridge;

public class MioType1184 extends MioType0105 {
   private static ESPModule m$$T0sSv4BVoG7lGHjUmHIqKjZUTfDaPgg7nrbVJxsKjfwQhJBC8bkYu96YhRv2wzoNAQNqDFiQrLnzeyPGXh4FpZgrfD42NlVt6;

   public MioType1184() {
      super(recoveredText$0(), recoveredText$1());
      int var2 = 1312547943;
      MioType1184 var1 = this;
      var1.m$$BiQbh1mDbauttvKjTYGaAd1vIs8WZMgC68i3wMDDHgM6Cluxph0nLrFm6GC84cexAtbdpOohPkjg4UQOESYH9Nypz0cClKIUG(var2);
   }

   @Override
   protected String[] m$$09uXVqicIXJSrVQ43iyKJWYJY7FmnzcEoo5ssftkagNYSiyVT2lgdRcWS5wd49QZyisQ2FXEjeF4LpqQEiQSr9bYoTXKYL2UD() {
      return new String[]{recoveredText$2()};
   }

   @Override
   public void m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw() {
      super.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw();
      MioType0476 var10000 = this.m$$I7M6u5339GmCqA8x3j93kNCJa8SJRqc7O3DCPreVbH99tWqegIu20BfZr3rUEJl6xb3sYmZrm3hZIQO57XaaRdH96NagakeV7;
      Consumer<Std140Builder> var10001 = var0 -> {
         byte var2x = 2;
         Std140Builder var1x = var0;
         Std140Builder var10000x = var1x.putInt(var2x);
         int var3x = 1065353216;
         float var5 = 1.0F;
         Std140Builder var4 = var10000x;
         var10000x = var4.putFloat(var5);
         MioType0042 var6 = ((ESPModule)NativeBridge.module(ESPModule.class)).m$$6bV1iKUdNnchY6f5HBy9OpliIp3YS9xOPJ1tiD6DQLLu55QDLyFqPbQ7v3HRVMBM2SSlU1l5FvZZHmx46TSmFiNS612yEhIjk;
         Float var7 = (Float)var6.getValue();
         float var9 = var7;
         Std140Builder var8 = var10000x;
         var8.putFloat(var9);
      };
      int var3 = 1193765516;
      Consumer<Std140Builder> lambdaLocal2 = var10001;
      MioType0476 var1 = var10000;
      var1.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(lambdaLocal2, var3);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "base.vert";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "outline.frag";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "u_Texture";
   }
}
