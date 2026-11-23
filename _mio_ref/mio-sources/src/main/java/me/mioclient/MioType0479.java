package me.mioclient;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.ICustomGoalProcess;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public class MioType0479 extends MioType0758 {
   public MioType0479() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$1();
      int var2 = -931208301;
      MioType0278 var4 = MioType0278.fancyString(var2);
      String var3 = var10001;
      RequiredArgumentBuilder var11 = MioType0758.argument(var3, var4);
      SuggestionProvider var6 = (var0, var1x) -> {
         int var2x = 61620698;
         String var5x = WaypointsComponent.m$$kPoQUKWGfQvvzrMZwtU633KvICEOJO0AqMxfXTVdIqgDSqIm7iNwBlT0GomGdcXzJR9KQipUNhrJrLWopypMoJMUlJJmlAzUu(var2x);
         SuggestionsBuilder var4x = var1x;
         CommandContext<?> var3x = var0;
         return WaypointsComponent.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x, var4x, var5x);
      };
      RequiredArgumentBuilder var5 = var11;
      RequiredArgumentBuilder var12 = var5.suggests(var6);
      Command var8 = var1x -> {
         int var6x = -899242730;
         CommandContext<?> var5x = var1x;
         Vec3d var2x = WaypointsComponent.m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06(var5x, var6x);
         if (var2x == null) {
            String var7x = recoveredText$2();
            MutableText var40 = Text.literal(var7x);
            String var46 = recoveredText$1();
            Class<String> var10x = String.class;
            String var9x = var46;
            CommandContext<?> var8x = var1x;
            String var44 = var8x.getArgument(var9x, var10x);
            int var13 = 748611929;
            String var12x = var44;
            MioType0479 var11x = this;
            MutableText var15 = var11x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var12x, var13);
            MutableText var14 = var40;
            var40 = var14.append((Text)var15);
            String var17 = recoveredText$3();
            MutableText var16 = var40;
            var40 = var16.append(var17);
            MioType0941.MioEnum0942 var20 = MioType0941.MioEnum0942.LOW;
            MessageSignatureData var19 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var18 = var40;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var18, var19, var20);
            return 0;
         } else {
            IBaritoneProvider var21 = BaritoneAPI.getProvider();
            IBaritone var3x = var21.getPrimaryBaritone();
            short var10000 = -23107;
            Vec3d var22 = var2x;
            int var10003 = (int)var22.getX();
            Vec3d var23 = var2x;
            GoalXZ var4x = new GoalXZ(var10003, (int)var23.getZ());
            short var10001x = -11229;
            IBaritone var24 = var3x;
            ICustomGoalProcess var10002 = var24.getCustomGoalProcess();
            GoalXZ var26 = var4x;
            ICustomGoalProcess var25 = var10002;
            var25.setGoalAndPath(var26);
            String var27 = recoveredText$4();
            MutableText var38 = Text.literal(var27);
            String var45 = recoveredText$1();
            Class<String> var30 = String.class;
            String var29 = var45;
            CommandContext<?> var28 = var1x;
            String var43 = var28.getArgument(var29, var30);
            int var33 = 748611929;
            String var32 = var43;
            MioType0479 var31 = this;
            MutableText var35 = var31.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var32, var33);
            MutableText var34 = var38;
            MutableText var39 = var34.append((Text)var35);
            MessageSignatureData var37 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var36 = var39;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var36, var37);
            return 1;
         }
      };
      RequiredArgumentBuilder var7 = var12;
      ArgumentBuilder var10 = var7.executes(var8);
      LiteralArgumentBuilder var9 = var1;
      var9.then(var10);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "walk";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Waypoint ";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return " not found";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Walking to waypoint ";
   }
}
