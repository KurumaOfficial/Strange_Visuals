package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import me.mioclient.portable.NativeBridge;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;

public final class AngleComponent extends MioType0758 {
   private static RotationLockModule m$$8dVx1n2T9L82CiaGahIq8ZRL51cI69QQ9oXilYMmSW1cP2EJebeuvs0AMFIK0GUxfdRzbQiaQcJQiiwTC1Oza9a0ZJxW5M9vT;

   public AngleComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$1();
      MioType1188 var3 = new MioType1188();
      String var2 = var10001;
      RequiredArgumentBuilder var13 = MioType0758.argument(var2, var3);
      String var4 = recoveredText$2();
      LiteralArgumentBuilder var10002 = MioType0758.literal(var4);
      Command var6 = var0 -> {
         String var10001x = recoveredText$1();
         Class<Vec3d> var4x = Vec3d.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         Vec3d var10000 = var2x.getArgument(var3x, var4x);
         int var6x = 628622988;
         Vec3d var5x = var10000;
         float[] var1x = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var5x, var6x);
         MioType0042 var10x = ((RotationLockModule)NativeBridge.module(RotationLockModule.class)).m$$YBy32G5opocnyRJjZPoTMHAu8P5OF2qLqPGg3ASoSRoPtPeYOQ1ZlMZ0RXS7drtTaf1S74FXPJatU9LckCfM4C4yzzpwD4l7x;
         float var7x = var1x[0];
         Float var9x = var7x;
         MioType0042 var8x = var10x;
         var8x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var9x);
         return 1;
      };
      LiteralArgumentBuilder var5 = var10002;
      ArgumentBuilder var8 = var5.executes(var6);
      RequiredArgumentBuilder var7 = var13;
      RequiredArgumentBuilder var14 = (RequiredArgumentBuilder)var7.then(var8);
      Command var10 = var0 -> {
         String var10001x = recoveredText$1();
         Class<Vec3d> var4x = Vec3d.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         Vec3d var10000 = var2x.getArgument(var3x, var4x);
         int var6x = 628622988;
         Vec3d var5x = var10000;
         float[] var1x = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var5x, var6x);
         String var14x = recoveredText$3();
         Object[] var16 = new Object[2];
         float var7x = var1x[0];
         var16[0] = var7x;
         float var8x = var1x[1];
         var16[1] = var8x;
         Object[] var10x = var16;
         String var9x = var14x;
         String var11x = var9x.formatted(var10x);
         MutableText var15 = Text.literal(var11x);
         byte var13x = -1;
         MutableText var12x = var15;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var12x, var13x);
         return 1;
      };
      RequiredArgumentBuilder var9 = var14;
      ArgumentBuilder var12 = var9.executes(var10);
      LiteralArgumentBuilder var11 = var1;
      var11.then(var12);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "angle";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "pos";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "yawlock";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Calculated angle. Yaw: %.1f, Pitch: %.1f.";
   }
}
