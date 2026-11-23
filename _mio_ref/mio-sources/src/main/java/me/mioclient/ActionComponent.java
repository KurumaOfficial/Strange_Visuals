package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiPredicate;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1926;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.crash.CrashException;

public class ActionComponent extends MioType0758 {
   private final Map m$$d2tvzzxjpJfIee2pWrRg5QIMQojYANT2yVW4fulb8yoFkdE96VPLfwnt8RlnnPKtaNVK5xGSzqsng9XNMm05uTrLvMtGs4EJL = new HashMap();
   private boolean m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6;

   public ActionComponent() {
      super(recoveredText$0());
      ActionComponent var6 = this;
      MioType0280 var5 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var5.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var6);

      for (ActionComponent.MioEnum1722 var4 : ActionComponent.MioEnum1722.values()) {
         Map var10000 = this.m$$d2tvzzxjpJfIee2pWrRg5QIMQojYANT2yVW4fulb8yoFkdE96VPLfwnt8RlnnPKtaNVK5xGSzqsng9XNMm05uTrLvMtGs4EJL;
         ArrayList var9 = new ArrayList();
         ActionComponent.MioEnum1722 var8 = var4;
         Map var7 = var10000;
         var7.put(var8, var9);
      }
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$1();
      MioType1228 var3 = new MioType1228(ActionComponent.MioEnum1722.class);
      String var2 = var10001;
      RequiredArgumentBuilder var44 = MioType0758.argument(var2, var3);
      String var10002 = recoveredText$2();
      DefaultedRegistry var10003 = Registries.ITEM;
      BiPredicate<CommandContext, Item> var10004 = this::m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM;
      IntFunction<Item[]> var10005 = Item[]::new;
      int var7 = -1662648677;
      IntFunction<Item[]> lambdaLocal6 = var10005;
      BiPredicate<CommandContext, Item> lambdaLocal5 = var10004;
      DefaultedRegistry var4 = var10003;
      ArgumentType var9 = MioType1484.aliased((Registry)var4, lambdaLocal5, lambdaLocal6, var7);
      String var8 = var10002;
      RequiredArgumentBuilder var51 = MioType0758.argument(var8, var9);
      Command var11 = var1x -> {
         String var10001x = recoveredText$2();
         Class<Item[]> var8x = Item[].class;
         String var7x = var10001x;
         CommandContext<?> var6x = var1x;
         Item[] var2x = var6x.getArgument(var7x, var8x);
         var10001x = recoveredText$1();
         Class<ActionComponent.MioEnum1722> var11x = ActionComponent.MioEnum1722.class;
         String var10x = var10001x;
         CommandContext<?> var9x = var1x;
         ActionComponent.MioEnum1722 var3x = var9x.getArgument(var10x, var11x);
         ActionComponent.MioEnum1722 var12x = var3x;
         MioContract0709 var10000 = var12x.m$$2Cd3J7Hfr2cXyYNN56daBfNOZ5ulGih1QLTiV3duYcLdfPCtIVAUTqpeHgx9P9PlrfRNUnrNzniR96gjGbftkRLm9lMBOf3F0();
         Item[] var14x = var2x;
         MioContract0709 var13x = var10000;
         MioType1142 var4x = var13x.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var14x);
         int var16x = 1719981548;
         MioType1142 var15x = var4x;
         if (var15x.m$$goM53b4lwb4Ye8Kd0ejenOQ8idDvie6yGNwya7DOKBgCx99TLOpFO2r3Wds9uOH1dsBnkQV5VvouOF1ctPQc0LK8ZzPMoihaU(var16x)) {
            this.m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6 = true;
         }

         ActionComponent.MioEnum1722 var17x = var3x;
         ActionComponent.MioType1721 var5x = new ActionComponent.MioType1721(
            var17x.m$$2Cd3J7Hfr2cXyYNN56daBfNOZ5ulGih1QLTiV3duYcLdfPCtIVAUTqpeHgx9P9PlrfRNUnrNzniR96gjGbftkRLm9lMBOf3F0(), var4x
         );
         ActionComponent.MioEnum1722 var19x = var3x;
         Map var18x = this.m$$d2tvzzxjpJfIee2pWrRg5QIMQojYANT2yVW4fulb8yoFkdE96VPLfwnt8RlnnPKtaNVK5xGSzqsng9XNMm05uTrLvMtGs4EJL;
         List var27x = (List)var18x.get(var19x);
         ActionComponent.MioType1721 var21x = var5x;
         List var20x = var27x;
         var20x.add(var21x);
         int var23x = 1719981548;
         MioType1142 var22x = var4x;
         if (!var22x.m$$goM53b4lwb4Ye8Kd0ejenOQ8idDvie6yGNwya7DOKBgCx99TLOpFO2r3Wds9uOH1dsBnkQV5VvouOF1ctPQc0LK8ZzPMoihaU(var23x)) {
            ActionComponent.MioEnum1722 var24x = var3x;
            var10000 = var24x.m$$2Cd3J7Hfr2cXyYNN56daBfNOZ5ulGih1QLTiV3duYcLdfPCtIVAUTqpeHgx9P9PlrfRNUnrNzniR96gjGbftkRLm9lMBOf3F0();
            MioType1142 var26x = var4x;
            MioContract0709 var25x = var10000;
            var25x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26x);
         }

         return 1;
      };
      RequiredArgumentBuilder var10 = var51;
      ArgumentBuilder var13 = var10.executes(var11);
      RequiredArgumentBuilder var12 = var44;
      RequiredArgumentBuilder var45 = (RequiredArgumentBuilder)var12.then(var13);
      String var14 = recoveredText$3();
      LiteralArgumentBuilder var52 = MioType0758.literal(var14);
      Command var16 = var1x -> {
         String var10001x = recoveredText$1();
         Class<ActionComponent.MioEnum1722> var7x = ActionComponent.MioEnum1722.class;
         String var6x = var10001x;
         CommandContext<?> var5x = var1x;
         ActionComponent.MioEnum1722 var2x = var5x.getArgument(var6x, var7x);
         ActionComponent.MioEnum1722 var9x = var2x;
         Map var8x = this.m$$d2tvzzxjpJfIee2pWrRg5QIMQojYANT2yVW4fulb8yoFkdE96VPLfwnt8RlnnPKtaNVK5xGSzqsng9XNMm05uTrLvMtGs4EJL;
         List var3x = (List)var8x.get(var9x);
         List var10x = var3x;
         if (var10x.isEmpty()) {
            return 1;
         }

         List var11x = var3x;
         ActionComponent.MioType1721 var4x = (ActionComponent.MioType1721)var11x.removeLast();
         ActionComponent.MioType1721 var12x = var4x;
         MioType1142 var10000 = var12x.b();
         int var14x = 1719981548;
         MioType1142 var13x = var10000;
         if (var13x.m$$goM53b4lwb4Ye8Kd0ejenOQ8idDvie6yGNwya7DOKBgCx99TLOpFO2r3Wds9uOH1dsBnkQV5VvouOF1ctPQc0LK8ZzPMoihaU(var14x)) {
            return 1;
         }

         ActionComponent.MioType1721 var15x = var4x;
         MioContract0709 var18x = var15x.a();
         MioType1142 var17x = var4x.b;
         MioContract0709 var16x = var18x;
         var16x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var17x);
         return 1;
      };
      LiteralArgumentBuilder var15 = var52;
      ArgumentBuilder var18 = var15.executes(var16);
      RequiredArgumentBuilder var17 = var45;
      ArgumentBuilder var20 = var17.then(var18);
      LiteralArgumentBuilder var19 = var1;
      var19.then(var20);
      String var21 = recoveredText$4();
      LiteralArgumentBuilder var46 = MioType0758.literal(var21);
      Command var23 = var1x -> {
         if (this.m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6) {
            return 1;
         }

         Runnable var2x = () -> ((MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh)
            .attack();
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof ChatScreen) {
            Runnable var4x = var2x;
            ActionComponent var3x = this;
            var3x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4x);
         } else {
            Runnable var5x = var2x;
            var5x.run();
         }

         return 1;
      };
      LiteralArgumentBuilder var22 = var46;
      ArgumentBuilder var25 = var22.executes(var23);
      LiteralArgumentBuilder var24 = var1;
      var24.then(var25);
      String var26 = recoveredText$5();
      LiteralArgumentBuilder var47 = MioType0758.literal(var26);
      Command var28 = var1x -> {
         if (this.m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6) {
            return 1;
         }

         Runnable var2x = () -> ((MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh)
            .interact();
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof ChatScreen) {
            Runnable var4x = var2x;
            ActionComponent var3x = this;
            var3x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4x);
         } else {
            Runnable var5x = var2x;
            var5x.run();
         }

         return 1;
      };
      LiteralArgumentBuilder var27 = var47;
      ArgumentBuilder var30 = var27.executes(var28);
      LiteralArgumentBuilder var29 = var1;
      var29.then(var30);
      String var31 = recoveredText$6();
      LiteralArgumentBuilder var48 = MioType0758.literal(var31);
      Command var33 = var0 -> {
         int var3x = -2001240675;
         boolean var2x = true;
         MioType1739 var1x = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
         var1x.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var2x, var3x);
         return 1;
      };
      LiteralArgumentBuilder var32 = var48;
      ArgumentBuilder var35 = var32.executes(var33);
      LiteralArgumentBuilder var34 = var1;
      var34.then(var35);
      String var36 = recoveredText$7();
      LiteralArgumentBuilder var49 = MioType0758.literal(var36);
      Command var38 = var1x -> {
         if (!this.m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6) {
            int var2x = 2103672663;
            if (MioType0342.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var2x)) {
               ClientPlayerEntity var3x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((Entity)var3x).isOnGround()) {
                  int var4x = -1512842375;
                  MioType1000.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var4x);
                  ClientPlayerEntity var5x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ((PlayerEntity)var5x).startGliding();
               }
            }
         }

         return 1;
      };
      LiteralArgumentBuilder var37 = var49;
      ArgumentBuilder var40 = var37.executes(var38);
      LiteralArgumentBuilder var39 = var1;
      var39.then(var40);
      MioType0156 var50 = new MioType0156();
      LiteralArgumentBuilder var43 = var1;
      MioType0156 var42 = var50;
      ActionComponent var41 = this;
      var41.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var42, var43);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      this.m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6 = false;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(CommandContext var1, Item var2) {
      String var10001 = recoveredText$1();
      Class<ActionComponent.MioEnum1722> var6 = ActionComponent.MioEnum1722.class;
      String var5 = var10001;
      CommandContext<?> var4 = var1;
      ActionComponent.MioEnum1722 var3 = var4.getArgument(var5, var6);
      Item var8 = var2;
      ActionComponent.MioEnum1722 var7 = var3;
      return var7.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var8);
   }

   public static boolean m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(Item var0) {
      Item var2 = var0;
      ItemStack var10000 = var2.getDefaultStack();
      ComponentType var4 = DataComponentTypes.EQUIPPABLE;
      ItemStack var3 = var10000;
      EquippableComponent var1 = (EquippableComponent)((ComponentHolder)var3).get(var4);
      if (var1 != null) {
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         EntityType var7 = ((Entity)var5).getType();
         EquippableComponent var6 = var1;
         if (var6.allows(var7)) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "action";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "swap";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "item";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "back";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "attack";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "interact";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "jump";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "takeoff";
   }

   private enum MioEnum1722 implements MioContract1193 {
      SWAP("swap", var0 -> true, new MioType0881()),
      ALTERNATIVE("alternative", var0 -> true, new MioType1379()),
      ARMOR("armor", ActionComponent::m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji, new MioType0440()),
      OFFHAND("offhand", var0 -> true, new MioType0895());

      private final String m$$ARlPJSV27AKRtrHUi19W3mMVJ6MTqkUWFyNPsFszEsPd1W7v5enhes1ha0UlVEinhL0Fr1r6LId0kk7PhArhcqRYaeJjnB5nQ;
      private final MioContract0709 m$$GKjDjtZkpGZ1bfskOQEQKGbk2B0oiJPDoVu5I9vD3UvSkvf7L0mJvSNwrbk6og4UkIJlwXXukgTGJnzh42CC70JS5YEtWwDcY;
      private final Predicate<Item> m$$UcYP9rn8WCLENVAGJQFAQVfPi21itdbJ3Z68wzMbZsc41vm4EYiDYbq9t1KJm4M6LskzcP6FF9G05PGazZ6aCPb1D7U7ltrl4;

      MioEnum1722(String var3, Predicate<Item> var4, MioContract0709 var5) {
         this.m$$ARlPJSV27AKRtrHUi19W3mMVJ6MTqkUWFyNPsFszEsPd1W7v5enhes1ha0UlVEinhL0Fr1r6LId0kk7PhArhcqRYaeJjnB5nQ = var3;
         this.m$$UcYP9rn8WCLENVAGJQFAQVfPi21itdbJ3Z68wzMbZsc41vm4EYiDYbq9t1KJm4M6LskzcP6FF9G05PGazZ6aCPb1D7U7ltrl4 = var4;
         this.m$$GKjDjtZkpGZ1bfskOQEQKGbk2B0oiJPDoVu5I9vD3UvSkvf7L0mJvSNwrbk6og4UkIJlwXXukgTGJnzh42CC70JS5YEtWwDcY = var5;
      }

      public boolean m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(Item var1) {
         Item var3 = var1;
         Predicate var2 = this.m$$UcYP9rn8WCLENVAGJQFAQVfPi21itdbJ3Z68wzMbZsc41vm4EYiDYbq9t1KJm4M6LskzcP6FF9G05PGazZ6aCPb1D7U7ltrl4;
         return var2.test(var3);
      }

      public MioContract0709 m$$2Cd3J7Hfr2cXyYNN56daBfNOZ5ulGih1QLTiV3duYcLdfPCtIVAUTqpeHgx9P9PlrfRNUnrNzniR96gjGbftkRLm9lMBOf3F0() {
         return this.m$$GKjDjtZkpGZ1bfskOQEQKGbk2B0oiJPDoVu5I9vD3UvSkvf7L0mJvSNwrbk6og4UkIJlwXXukgTGJnzh42CC70JS5YEtWwDcY;
      }

      @Override
      public String getName() {
         return this.m$$ARlPJSV27AKRtrHUi19W3mMVJ6MTqkUWFyNPsFszEsPd1W7v5enhes1ha0UlVEinhL0Fr1r6LId0kk7PhArhcqRYaeJjnB5nQ;
      }

      // $VF: synthetic method
      private static ActionComponent.MioEnum1722[] m$$KssRAQhJyMLIhudQZqJADOhkzv4PRBJbbdAd3kXZ3eLTsZK75mLyZi05DySgyxRXqIoSefT7acsyV5Rg9R8kkKF0NdjSrmUSZ() {
         return new ActionComponent.MioEnum1722[]{SWAP, ALTERNATIVE, ARMOR, OFFHAND};
      }
   }

   private record MioType1721(MioContract0709 a, MioType1142 b) {
   }
}
