package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType0156 extends MioType0758 {
   public MioType0156() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = recoveredText$1();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      Command var4 = this::m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ;
      LiteralArgumentBuilder var3 = var10001;
      ArgumentBuilder var6 = var3.executes(var4);
      LiteralArgumentBuilder var5 = var1;
      var5.then(var6);
      String var7 = recoveredText$2();
      var10001 = MioType0758.literal(var7);
      Command var9 = this::m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG;
      LiteralArgumentBuilder var8 = var10001;
      ArgumentBuilder var11 = var8.executes(var9);
      LiteralArgumentBuilder var10 = var1;
      var10.then(var11);
      String var12 = recoveredText$3();
      var10001 = MioType0758.literal(var12);
      String var10002 = recoveredText$4();
      IntegerArgumentType var14 = IntegerArgumentType.integer();
      String var13 = var10002;
      RequiredArgumentBuilder var32 = MioType0758.argument(var13, var14);
      String var10003 = recoveredText$5();
      byte var15 = 0;
      IntegerArgumentType var17 = IntegerArgumentType.integer(var15);
      String var16 = var10003;
      RequiredArgumentBuilder var33 = MioType0758.argument(var16, var17);
      String var10004 = recoveredText$6();
      MioType1228 var19 = new MioType1228(MioType0156.MioEnum0157.class);
      String var18 = var10004;
      RequiredArgumentBuilder var34 = MioType0758.argument(var18, var19);
      Command var21 = this::m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj;
      RequiredArgumentBuilder var20 = var34;
      ArgumentBuilder var23 = var20.executes(var21);
      RequiredArgumentBuilder var22 = var33;
      ArgumentBuilder var25 = var22.then(var23);
      RequiredArgumentBuilder var24 = var32;
      ArgumentBuilder var27 = var24.then(var25);
      LiteralArgumentBuilder var26 = var10001;
      ArgumentBuilder var29 = var26.then(var27);
      LiteralArgumentBuilder var28 = var1;
      var28.then(var29);
   }

   private int m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(CommandContext var1) {
      ClientPlayerInteractionManager var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      if (var2.hasRidingInventory()) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var3.openRidingInventory();
         return 1;
      } else {
         InventoryScreen var5 = new InventoryScreen(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player);
         MioType0156 var4 = this;
         var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Screen)var5);
         return 1;
      }
   }

   private int m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(CommandContext var1) {
      Object var3 = null;
      MinecraftClient var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      var2.setScreen((Screen)var3);
      return 1;
   }

   private int m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(CommandContext var1) {
      String var10001 = recoveredText$4();
      Class<Integer> var9 = Integer.class;
      String var8 = var10001;
      CommandContext<?> var7 = var1;
      Integer var10 = var7.getArgument(var8, var9);
      int var2 = var10;
      var10001 = recoveredText$5();
      Class<Integer> var13 = Integer.class;
      String var12 = var10001;
      CommandContext<?> var11 = var1;
      Integer var14 = var11.getArgument(var12, var13);
      int var3 = var14;
      var10001 = recoveredText$6();
      Class<MioType0156.MioEnum0157> var17 = MioType0156.MioEnum0157.class;
      String var16 = var10001;
      CommandContext<?> var15 = var1;
      MioType0156.MioEnum0157 var18 = var15.getArgument(var16, var17);
      SlotActionType var4 = var18.m$$j3i0SSQB7pEsvDGkCxVf9Fgj8yJG4wZxVBsvmyqC4JHtaHYebSPwfoHbiCJMZsyQw21HO16zCQAdwxk7FNvabdC43GbYtQcYz();

      try {
         SlotActionType var21 = var4;
         int var20 = var3;
         int var19 = var2;
         MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20, var21);
      } catch (Throwable var36) {
         StringBuilder var6 = new StringBuilder();
         String var23 = recoveredText$7();
         StringBuilder var22 = var6;
         var22.append(var23);
         if (var36 instanceof CrashException) {
            Throwable var25 = var36.getCause();
            String var27 = var25.getMessage();
            StringBuilder var26 = var6;
            var26.append(var27);
         } else {
            String var30 = var36.getMessage();
            StringBuilder var29 = var6;
            var29.append(var30);
         }

         StringBuilder var31 = var6;
         String var32 = var31.toString();
         Text var10000 = Text.of(var32);
         MioType0941.MioEnum0942 var35 = MioType0941.MioEnum0942.HIGH;
         MessageSignatureData var34 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         Text var33 = var10000;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33, var34, var35);
      }

      return 1;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "inventory";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "open";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "close";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "click";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "slot";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "button";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "type";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "Failed to click in inventory due to: ";
   }

   public enum MioEnum0157 implements MioContract1193 {
      PICKUP(SlotActionType.PICKUP, "pickup"),
      QUICK_MOVE(SlotActionType.QUICK_MOVE, "quick_move"),
      SWAP(SlotActionType.SWAP, "swap"),
      CLONE(SlotActionType.CLONE, "clone"),
      THROW(SlotActionType.THROW, "throw"),
      QUICK_CRAFT(SlotActionType.QUICK_CRAFT, "quick_craft"),
      PICKUP_ALL(SlotActionType.PICKUP_ALL, "pickup_all");

      private final SlotActionType m$$nL8Z7keSJgWtv6n2bs76TjSd3goorHdT6MTa6QVHPOt0u0VHXeLHmK85fk9qIgikJzjgR63OKKUWwtPVcfNVF6EFFmmGmagsa;
      private final String m$$GCSQhNEreXbfCCZX7myXfnV7lZX4kohlsJ5yD53kUaGgzJmXfb7fp9aJXOe7ijjVvdvKaAUW3t2w7mBeQUOUg0IyLaNHp7C1R;

      MioEnum0157(SlotActionType var3, String var4) {
         this.m$$nL8Z7keSJgWtv6n2bs76TjSd3goorHdT6MTa6QVHPOt0u0VHXeLHmK85fk9qIgikJzjgR63OKKUWwtPVcfNVF6EFFmmGmagsa = var3;
         this.m$$GCSQhNEreXbfCCZX7myXfnV7lZX4kohlsJ5yD53kUaGgzJmXfb7fp9aJXOe7ijjVvdvKaAUW3t2w7mBeQUOUg0IyLaNHp7C1R = var4;
      }

      public SlotActionType m$$j3i0SSQB7pEsvDGkCxVf9Fgj8yJG4wZxVBsvmyqC4JHtaHYebSPwfoHbiCJMZsyQw21HO16zCQAdwxk7FNvabdC43GbYtQcYz() {
         return this.m$$nL8Z7keSJgWtv6n2bs76TjSd3goorHdT6MTa6QVHPOt0u0VHXeLHmK85fk9qIgikJzjgR63OKKUWwtPVcfNVF6EFFmmGmagsa;
      }

      @Override
      public String getName() {
         return this.m$$GCSQhNEreXbfCCZX7myXfnV7lZX4kohlsJ5yD53kUaGgzJmXfb7fp9aJXOe7ijjVvdvKaAUW3t2w7mBeQUOUg0IyLaNHp7C1R;
      }

      // $VF: synthetic method
      private static MioType0156.MioEnum0157[] m$$wIqu47YZyIMN8JJDiHYVwPuA9lETUbt4579mw4pWlIG308cSnEc4op0kKj1Nu1BzYkBJLi23AWQJzWgS8GBYdFxosqz1Q5fGN() {
         return new MioType0156.MioEnum0157[]{PICKUP, QUICK_MOVE, SWAP, CLONE, THROW, QUICK_CRAFT, PICKUP_ALL};
      }
   }
}
