package me.mioclient;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.ICustomGoalProcess;
import baritone.api.process.IElytraProcess;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public class MioType1492 extends MioType0758 {
   public MioType1492() {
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
            MutableText var57 = Text.literal(var7x);
            String var62 = recoveredText$1();
            Class<String> var10x = String.class;
            String var9x = var62;
            CommandContext<?> var8x = var1x;
            String var61 = var8x.getArgument(var9x, var10x);
            int var13 = 748611929;
            String var12x = var61;
            MioType1492 var11x = this;
            MutableText var15 = var11x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var12x, var13);
            MutableText var14 = var57;
            var57 = var14.append((Text)var15);
            String var17 = recoveredText$3();
            MutableText var16 = var57;
            var57 = var16.append(var17);
            MioType0941.MioEnum0942 var20 = MioType0941.MioEnum0942.LOW;
            MessageSignatureData var19 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var18 = var57;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var18, var19, var20);
            return 0;
         }

         IBaritoneProvider var21 = BaritoneAPI.getProvider();
         IBaritone var3x = var21.getPrimaryBaritone();
         Vec3d var22 = var2x;
         int var10002 = (int)var22.getX();
         Vec3d var23 = var2x;
         GoalXZ var4x = new GoalXZ(var10002, (int)var23.getZ());
         IBaritone var24 = var3x;
         ICustomGoalProcess var10000 = var24.getCustomGoalProcess();
         GoalXZ var26 = var4x;
         ICustomGoalProcess var25 = var10000;
         var25.setGoal(var26);
         short var54 = 31969;
         IBaritone var27 = var3x;
         IElytraProcess var10001x = var27.getElytraProcess();
         GoalXZ var29 = var4x;
         IElytraProcess var28 = var10001x;
         var28.pathTo(var29);
         String var30 = recoveredText$4();
         MutableText var55 = Text.literal(var30);
         String var10003 = recoveredText$1();
         Class<String> var33 = String.class;
         String var32 = var10003;
         CommandContext<?> var31 = var1x;
         String var60 = var31.getArgument(var32, var33);
         int var36 = 748611929;
         String var35 = var60;
         MioType1492 var34 = this;
         MutableText var38 = var34.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var35, var36);
         MutableText var37 = var55;
         MutableText var56 = var37.append((Text)var38);
         MessageSignatureData var40 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var39 = var56;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var39, var40);
         ClientPlayerEntity var41 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var41).isGliding()) {
            return 1;
         }

         ClientPlayerEntity var42 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var42).isOnGround()) {
            long var43 = 4601237667291888353L;
            double var50 = 0.0;
            double var48 = 0.42;
            double var46 = 0.0;
            ClientPlayerEntity var45 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((Entity)var45).addVelocity(var46, var48, var50);
         }

         Runnable var53 = () -> {
            int var0 = -1512842375;
            MioType1000.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var0);
            ClientPlayerEntity var1xx = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((PlayerEntity)var1xx).startGliding();
         };
         MioType1492 var52 = this;
         var52.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var53);
         return 1;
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
      return "elytra";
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
      return "Flying to waypoint ";
   }
}
