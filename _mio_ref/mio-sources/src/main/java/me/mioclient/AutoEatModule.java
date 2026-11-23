package me.mioclient;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.component.type.SuspiciousStewEffectsComponent;
import net.minecraft.component.type.SuspiciousStewEffectsComponent.StewEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.item.consume.ConsumeEffect;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;

public class AutoEatModule extends Module {
   private MioType0042 m$$UaVeadmKuJRiVa9YQklhnf0i6jUiVJKTzhjmGM1IPUgGeBAjhVQ2jxHOtTqwdCGAu19hjXgpj5Oh4EiqQBLLK2WJobnxLeDah;
   private MioType0042 m$$W53wOCJef5T988TEd2J7Ty6XySeStUQk8DJSCWNbKzpGfJhdx0ryQLjd9FyVjPbmJamo1LVB3EhH5dSd6CZcrZlNcoZicCVDs;
   private MioType0042 m$$o0xZk2CUSqalRwenovPuV0zA2jYLUu0qZnPka6tH3353qxVKBOmF4FKsUB1M4V4EHAW9pfZLI1bcKwfBdamZnCuQdXO5amzTR;
   private MioType0042 m$$U91T8ckg6g6IL0WW95TwGo03SkgVwVuIBT5701vCNEDG0wdX4bDgHDYzaUO7mR2n1Q0oNnSIWuMCqsK7WrnJcFQehbkMpczUl;
   private MioType0042 m$$q6TH73NqPValVE0Lo61C2G6ihZwt2jnfsDSIT30jILLE1ohfzMhNOg0o9HZxzjlDg2KUq0mki9kmmorGJCbOyuYGSu8q3vYXA;
   private MioType0042 m$$QtUBEyFlhr1Vv0xQuiaUIQsuxtZzbE29m8zuzSWnkWOAqT2Hg12SL1chOPe1IzMOttEdTLgxaThgMoN3AyQM1PdbNMXJiVHAp;
   private MioType0042 m$$J26as3ORaNNCHw4auWb6AJ1YAlEEBpl0CF2JaV47BKFGOm2Pr7ZJZl3rKRZFBmDMbxFPlQ2g4TrtZpMZGg0XNLiEhEDk1Argd;
   private MioType0042 m$$JavRJkcucEJ27M7MUa98YoOymYRDpRqtWsI0JTvEfWXw1G1nPN1bNREH0WTyANLkwKF31SxRqF8N4OXvE7xFOu6XzuXm18EHl;
   private MioType0042 m$$xTy4gYUCwqngcMEpArMaAwwIEqoWnNFSF6WEk2OcC2LuWHgOTcsqrNXfcypxz1gMfyiMo38g0bnv0vUAVtekutRS5UOb2wTgJ;
   private MioType0042 m$$rtxR7iPKasA7teW0HHaU12rJbTgx8fQ9D4f3Ww4iIgnySnN4zNzRFbArLbub32YsmJf48yjtH2U9cEqMcEUNcs1reN2oA234r;
   private MioType0042 m$$H8tVxhg9SKOqvmr88Akqv4WmdHS4Aqb2M76EcWcQn84RCDpIggbj0Pj5sLat9ZWUw7f5I3N1l53xD5sp7vccGARmrj2u7zQ6F;
   private int m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR;
   private boolean m$$GwrkPqTAP3sXmBLgNOyBlrWF8Bsbw8xCKNRMLs12KQ4KVExs5c7nlyWaFkSerfSoBNHPmB2fkhaJfx14V9m85rX0x9ExuD3bH;
   private boolean m$$pmqRjxqOKUvKndZuzqT7w6HVQDgzeOLF6qrXVZoqPTDWlO8qUq3MmNHPKpNRxX8sz40EapBh1Cqob4JExLQxiPf7znMwGL8HJ;
   private int m$$nZ5hUT5ARrGG9Xw4tXAXkFuONFDZpLpYZGAsLsG6ChCHngL8UnTvsgIeNopAFTAnyeffeV9h7npAnK01E6XVsWsus8tk8vpya;
   private static int protectionSeed = 1439678442;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoEatModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      AutoEatModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var10000 = this.m$$q6TH73NqPValVE0Lo61C2G6ihZwt2jnfsDSIT30jILLE1ohfzMhNOg0o9HZxzjlDg2KUq0mki9kmmorGJCbOyuYGSu8q3vYXA;
      Predicate<Boolean> var10001 = var1x -> {
         int var3x = -1955929507;
         MioType0042 var2x = this.m$$U91T8ckg6g6IL0WW95TwGo03SkgVwVuIBT5701vCNEDG0wdX4bDgHDYzaUO7mR2n1Q0oNnSIWuMCqsK7WrnJcFQehbkMpczUl;
         return !var2x.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var3x);
      };
      int var4 = 462569197;
      Predicate<Boolean> lambdaLocal3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal3, var4);
      int var6 = -196122579;
      MioType0042 var5 = this.m$$QtUBEyFlhr1Vv0xQuiaUIQsuxtZzbE29m8zuzSWnkWOAqT2Hg12SL1chOPe1IzMOttEdTLgxaThgMoN3AyQM1PdbNMXJiVHAp;
      var5.m$$tPGyk1Tzo5VjMf1BV6Fnsr7N05IVHPnSubjcYBOv3eXWukGSCWPQEKIVfEPgs5hjVLY0GC7JyeodLOQ6ZfWgsgPlsczHnneAW(var6);
   }

   @Override
   public void onToggle() {
      int var3 = -1232861109;
      boolean var2 = false;
      AutoEatModule var1 = this;
      var1.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(var2, var3);
      this.m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      this.m$$nZ5hUT5ARrGG9Xw4tXAXkFuONFDZpLpYZGAsLsG6ChCHngL8UnTvsgIeNopAFTAnyeffeV9h7npAnK01E6XVsWsus8tk8vpya = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
   }

   @Override
   public void onDisable() {
      boolean var2 = false;
      KeyBinding var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.useKey;
      var1.setPressed(var2);
      AutoEatModule var4 = this;
      MioContract0829 var3 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      var3.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0515 var1) {
      MioType0515 var5 = var1;
      if (var5.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
         if (this.m$$pmqRjxqOKUvKndZuzqT7w6HVQDgzeOLF6qrXVZoqPTDWlO8qUq3MmNHPKpNRxX8sz40EapBh1Cqob4JExLQxiPf7znMwGL8HJ) {
            ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            HungerManager var7 = ((PlayerEntity)var6).getHungerManager();
            if (!var7.isNotFull()) {
               this.m$$pmqRjxqOKUvKndZuzqT7w6HVQDgzeOLF6qrXVZoqPTDWlO8qUq3MmNHPKpNRxX8sz40EapBh1Cqob4JExLQxiPf7znMwGL8HJ = false;
            }
         }

         AutoEatModule var9 = this;
         MioContract0829 var8 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
         var8.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var9);
         MioType0042 var10 = this.m$$J26as3ORaNNCHw4auWb6AJ1YAlEEBpl0CF2JaV47BKFGOm2Pr7ZJZl3rKRZFBmDMbxFPlQ2g4TrtZpMZGg0XNLiEhEDk1Argd;
         Boolean var11 = (Boolean)var10.getValue();
         if (!var11 && this.m$$GwrkPqTAP3sXmBLgNOyBlrWF8Bsbw8xCKNRMLs12KQ4KVExs5c7nlyWaFkSerfSoBNHPmB2fkhaJfx14V9m85rX0x9ExuD3bH) {
            ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ItemStack var10001 = ((LivingEntity)var12).getMainHandStack();
            int var15 = -701843863;
            ItemStack var14 = var10001;
            AutoEatModule var13 = this;
            if (!var13.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var14, var15)) {
               ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ClientPlayerInteractionManager var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
               var16.stopUsingItem((PlayerEntity)var17);
               int var20 = -1232861109;
               boolean var19 = false;
               AutoEatModule var18 = this;
               var18.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(var19, var20);
               return;
            }
         }

         int var2;
         label117: {
            int var22 = -1654869646;
            AutoEatModule var21 = this;
            var2 = var21.m$$wrrOH6jF9eqajeMOVNLwucbvDf68kf3PtXwD2ILvKW96CFSRTbf40U162Oqy288nJmh7MlC5eLk8hqom2KWCO3J7B9wN6gKni(var22);
            if (var2 != -1) {
               ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               PlayerInventory var10000 = ((PlayerEntity)var23).getInventory();
               int var25 = var2;
               PlayerInventory var24 = var10000;
               ItemStack var84 = var24.getStack(var25);
               Item var27 = Items.CHORUS_FRUIT;
               ItemStack var26 = var84;
               if (var26.isOf(var27)) {
                  break label117;
               }
            }

            int var29 = 441612890;
            AutoEatModule var28 = this;
            if (var28.m$$VhlLyRijoXoCgS0y4EPG3En5p5OoY8S5HKHBjTn9K3qi1mqox8cOGe6loa00ztUwILIwYoNhP3oz8Bbz2sfOv610wK3QYlCz9(var29)) {
               Item var30 = Items.CHORUS_FRUIT;
               int var3 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var30);
               if (var3 != -1) {
                  var2 = -1;
                  this.m$$nZ5hUT5ARrGG9Xw4tXAXkFuONFDZpLpYZGAsLsG6ChCHngL8UnTvsgIeNopAFTAnyeffeV9h7npAnK01E6XVsWsus8tk8vpya = var3;
                  int var33 = -629781581;
                  int var32 = this.m$$nZ5hUT5ARrGG9Xw4tXAXkFuONFDZpLpYZGAsLsG6ChCHngL8UnTvsgIeNopAFTAnyeffeV9h7npAnK01E6XVsWsus8tk8vpya;
                  AutoEatModule var31 = this;
                  var31.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var32, var33);
               }
            }
         }

         int var35 = -1290039578;
         AutoEatModule var34 = this;
         if (var34.m$$g1VgXq1BCAbQSXy3fvFA2D5RuZMj2sGL0qkBWJaRWq1ObIBZJRY2kYgbO1N0Og0bLvQkRRaYwkhf6DZXjrfKKG8qf40wnaPOx(var35)) {
            int var37 = 441612890;
            AutoEatModule var36 = this;
            if (!var36.m$$VhlLyRijoXoCgS0y4EPG3En5p5OoY8S5HKHBjTn9K3qi1mqox8cOGe6loa00ztUwILIwYoNhP3oz8Bbz2sfOv610wK3QYlCz9(var37)) {
               ClientPlayerEntity var38 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               boolean var83 = ((LivingEntity)var38).getItemUseTime() >= 2;
               if (this.m$$GwrkPqTAP3sXmBLgNOyBlrWF8Bsbw8xCKNRMLs12KQ4KVExs5c7nlyWaFkSerfSoBNHPmB2fkhaJfx14V9m85rX0x9ExuD3bH && !var83) {
                  ClientPlayerEntity var40 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ClientPlayerInteractionManager var39 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
                  var39.stopUsingItem((PlayerEntity)var40);
                  int var43 = -1232861109;
                  boolean var42 = false;
                  AutoEatModule var41 = this;
                  var41.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(var42, var43);
                  MioType0042 var44 = this.m$$J26as3ORaNNCHw4auWb6AJ1YAlEEBpl0CF2JaV47BKFGOm2Pr7ZJZl3rKRZFBmDMbxFPlQ2g4TrtZpMZGg0XNLiEhEDk1Argd;
                  Boolean var45 = (Boolean)var44.getValue();
                  if (var45) {
                     MioType0042 var46 = this.m$$xTy4gYUCwqngcMEpArMaAwwIEqoWnNFSF6WEk2OcC2LuWHgOTcsqrNXfcypxz1gMfyiMo38g0bnv0vUAVtekutRS5UOb2wTgJ;
                     Boolean var47 = (Boolean)var46.getValue();
                     if (var47
                        && this.m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR
                           != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
                        int var49 = -1456070922;
                        int var48 = this.m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR;
                        MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var48, var49);
                        this.m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
                     }
                  }

                  if (this.m$$nZ5hUT5ARrGG9Xw4tXAXkFuONFDZpLpYZGAsLsG6ChCHngL8UnTvsgIeNopAFTAnyeffeV9h7npAnK01E6XVsWsus8tk8vpya
                     != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
                     int var52 = -629781581;
                     int var51 = this.m$$nZ5hUT5ARrGG9Xw4tXAXkFuONFDZpLpYZGAsLsG6ChCHngL8UnTvsgIeNopAFTAnyeffeV9h7npAnK01E6XVsWsus8tk8vpya;
                     AutoEatModule var50 = this;
                     var50.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var51, var52);
                     this.m$$nZ5hUT5ARrGG9Xw4tXAXkFuONFDZpLpYZGAsLsG6ChCHngL8UnTvsgIeNopAFTAnyeffeV9h7npAnK01E6XVsWsus8tk8vpya = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
                  }

                  MioType0042 var53 = this.m$$H8tVxhg9SKOqvmr88Akqv4WmdHS4Aqb2M76EcWcQn84RCDpIggbj0Pj5sLat9ZWUw7f5I3N1l53xD5sp7vccGARmrj2u7zQ6F;
                  Boolean var54 = (Boolean)var53.getValue();
                  if (var54) {
                     MioType0042 var55 = this.m$$rtxR7iPKasA7teW0HHaU12rJbTgx8fQ9D4f3Ww4iIgnySnN4zNzRFbArLbub32YsmJf48yjtH2U9cEqMcEUNcs1reN2oA234r;
                     Boolean var56 = (Boolean)var55.getValue();
                     if (var56) {
                        AutoEatModule var57 = this;
                        var57.disable();
                     }
                  }
               }

               return;
            }
         }

         boolean var82 = var2 == 40;
         MioType0042 var58 = this.m$$J26as3ORaNNCHw4auWb6AJ1YAlEEBpl0CF2JaV47BKFGOm2Pr7ZJZl3rKRZFBmDMbxFPlQ2g4TrtZpMZGg0XNLiEhEDk1Argd;
         Boolean var59 = (Boolean)var58.getValue();
         if (var59 && !var82 && var2 != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
            ClientPlayerEntity var60 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var61 = ((PlayerEntity)var60).getInventory();
            if (var61.getSelectedSlot() != var2) {
               ClientPlayerEntity var62 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               PlayerInventory var63 = ((PlayerEntity)var62).getInventory();
               this.m$$B6HAuUh1VADConMwrSeguXlpJNZXLov3csVFiirPf45xYbbqHvPT2MHtfnMdm0dDeD0hE7WFDWE51QSafjgqh8ohj9iELZnXR = var63.getSelectedSlot();
               int var65 = -1456070922;
               int var64 = var2;
               MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var64, var65);
            }
         }

         ClientPlayerEntity var66 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ItemStack var4 = ((LivingEntity)var66).getMainHandStack();
         ClientPlayerEntity var67 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         label109:
         if (!var67.isUsingItem()) {
            if (!var82) {
               int var70 = -701843863;
               ItemStack var69 = var4;
               AutoEatModule var68 = this;
               if (!var68.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var69, var70)) {
                  break label109;
               }
            }

            Hand var73 = var82 ? Hand.OFF_HAND : Hand.MAIN_HAND;
            ClientPlayerEntity var72 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ClientPlayerInteractionManager var71 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
            var71.interactItem((PlayerEntity)var72, var73);
            int var76 = -1232861109;
            boolean var75 = true;
            AutoEatModule var74 = this;
            var74.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(var75, var76);
         }

         MioType0042 var77 = this.m$$QtUBEyFlhr1Vv0xQuiaUIQsuxtZzbE29m8zuzSWnkWOAqT2Hg12SL1chOPe1IzMOttEdTLgxaThgMoN3AyQM1PdbNMXJiVHAp;
         Boolean var78 = (Boolean)var77.getValue();
         if (var78) {
            ClientPlayerEntity var79 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (var79.isUsingItem()) {
               AutoEatModule var81 = this;
               MioContract0829 var80 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
               var80.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var81);
            }
         }
      }
   }

   private int m$$wrrOH6jF9eqajeMOVNLwucbvDf68kf3PtXwD2ILvKW96CFSRTbf40U162Oqy288nJmh7MlC5eLk8hqom2KWCO3J7B9wN6gKni(int var1) {
      long var10 = -4616189618054758400L;
      double var2 = -1.0;
      int var4 = -1;

      for (int var5 = 0; var5 < (int)(10312891L ^ var1 >>> 8); var5++) {
         if (var5 == ((218085080 + var1 >>> 5 | 218085080 + var1 << 27) ^ var1 >>> 8) - protectionSeed) {
            var5 = ((-1070842871 + (protectionSeed ^ var1) ^ 15) >>> 10 | (-1070842871 + (protectionSeed ^ var1) ^ 15) << 22) - (var1 << 13) ^ 359919610;
         }

         ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var10000 = ((PlayerEntity)var12).getInventory();
         int var14 = var5;
         PlayerInventory var13 = var10000;
         ItemStack var6 = var13.getStack(var14);
         ComponentType var16 = DataComponentTypes.FOOD;
         ItemStack var15 = var6;
         FoodComponent var7 = (FoodComponent)((ComponentHolder)var15).get(var16);
         int var19 = (
               (((-917322211 ^ protectionSeed + var1) >>> 7 | (-917322211 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                  | (((-917322211 ^ protectionSeed + var1) >>> 7 | (-917322211 ^ protectionSeed + var1) << 25) ^ var1) << 29
            )
            ^ protectionSeed;
         ItemStack var18 = var6;
         AutoEatModule var17 = this;
         if (var17.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var18, var19)) {
            label34: {
               MioType0042 var20 = this.m$$JavRJkcucEJ27M7MUa98YoOymYRDpRqtWsI0JTvEfWXw1G1nPN1bNREH0WTyANLkwKF31SxRqF8N4OXvE7xFOu6XzuXm18EHl;
               AutoEatModule.MioEnum0873 var32 = (AutoEatModule.MioEnum0873)var20.getValue();
               FoodComponent var23 = var7;
               ItemStack var22 = var6;
               AutoEatModule.MioEnum0873 var21 = var32;
               double var8 = var21.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22, var23);
               if (!(var8 > var2)) {
                  if (var8 != var2) {
                     break label34;
                  }

                  ClientPlayerEntity var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  PlayerInventory var25 = ((PlayerEntity)var24).getInventory();
                  if (var5 != var25.getSelectedSlot()) {
                     break label34;
                  }
               }

               var2 = var8;
               var4 = var5;
            }

            ItemStack var26 = var6;
            if (var26.getItem() == Items.CHORUS_FRUIT) {
               int var27 = 723130135;
               int var10001 = (Integer.reverseBytes(var27) ^ var1 - 37) + 43 << 16;
               int var28 = 723130135;
               int var29 = (var10001 | (Integer.reverseBytes(var28) ^ var1 - 37) + 43 >>> 16) ^ 1439678483;
               int var31 = Integer.reverse(var29) - 37;
               AutoEatModule var30 = this;
               if (var30.m$$VhlLyRijoXoCgS0y4EPG3En5p5OoY8S5HKHBjTn9K3qi1mqox8cOGe6loa00ztUwILIwYoNhP3oz8Bbz2sfOv610wK3QYlCz9(var31)) {
                  var4 = var5;
                  break;
               }
            }
         }
      }

      return var4;
   }

   public boolean m$$3skd4VoACGBEGoKtMPl6RUEmyMVNU0H9QCGo5XJqNATADj30zLBL8cYi0eOdcVo41fAUzyXkVUo89LJMDiGT1DEUd56UBRL5I(int var1) {
      return this.m$$GwrkPqTAP3sXmBLgNOyBlrWF8Bsbw8xCKNRMLs12KQ4KVExs5c7nlyWaFkSerfSoBNHPmB2fkhaJfx14V9m85rX0x9ExuD3bH;
   }

   private boolean m$$VhlLyRijoXoCgS0y4EPG3En5p5OoY8S5HKHBjTn9K3qi1mqox8cOGe6loa00ztUwILIwYoNhP3oz8Bbz2sfOv610wK3QYlCz9(int var1) {
      MioType0042 var5 = this.m$$rtxR7iPKasA7teW0HHaU12rJbTgx8fQ9D4f3Ww4iIgnySnN4zNzRFbArLbub32YsmJf48yjtH2U9cEqMcEUNcs1reN2oA234r;
      Boolean var6 = (Boolean)var5.getValue();
      if (!var6) {
         return false;
      }

      PlayerEntity var2 = null;
      ClientWorld var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var8 = var7.getPlayers();
      Iterator var3 = var8.iterator();

      while (true) {
         Iterator var9 = var3;
         if (!var9.hasNext()) {
            break;
         }

         Iterator var10 = var3;
         PlayerEntity var4 = (PlayerEntity)var10.next();
         ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerEntity var11 = var4;
         float var10000 = ((Entity)var11).distanceTo((Entity)var12);
         int var13 = ((249413024 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var1) & 0xFF);
         if (var10000 <= Float.intBitsToFloat(var13)) {
            PlayerEntity var15 = var4;
            MioType0973 var14 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (!var14.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var15)
               && var4 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
               var2 = var4;
               break;
            }
         }
      }

      return var2 != null
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age
            <= ((-1197073047 ^ var1 >>> 4) - -1463746476 ^ protectionSeed & var1);
   }

   private boolean m$$g1VgXq1BCAbQSXy3fvFA2D5RuZMj2sGL0qkBWJaRWq1ObIBZJRY2kYgbO1N0Og0bLvQkRRaYwkhf6DZXjrfKKG8qf40wnaPOx(int var1) {
      if (this.m$$pmqRjxqOKUvKndZuzqT7w6HVQDgzeOLF6qrXVZoqPTDWlO8qUq3MmNHPKpNRxX8sz40EapBh1Cqob4JExLQxiPf7znMwGL8HJ) {
         int var3 = (-969723537 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         AutoEatModule var2 = this;
         if (var2.m$$FhKqh91A1feRI9OTWg3tzzIi0j5h7SpjharxvMkqbJW5356y1v9wwTCpDmAbtNdAg1pTYknXVDVCgKyq8t28OFNfphIk4IvdL(var3)) {
            return false;
         }
      }

      MioType0042 var4 = this.m$$U91T8ckg6g6IL0WW95TwGo03SkgVwVuIBT5701vCNEDG0wdX4bDgHDYzaUO7mR2n1Q0oNnSIWuMCqsK7WrnJcFQehbkMpczUl;
      Integer var5 = (Integer)var4.getValue();
      if (var5 != -1) {
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         HungerManager var7 = ((PlayerEntity)var6).getHungerManager();
         int var10000 = var7.getFoodLevel();
         MioType0042 var8 = this.m$$U91T8ckg6g6IL0WW95TwGo03SkgVwVuIBT5701vCNEDG0wdX4bDgHDYzaUO7mR2n1Q0oNnSIWuMCqsK7WrnJcFQehbkMpczUl;
         Integer var9 = (Integer)var8.getValue();
         if (var10000 <= var9) {
            return false;
         }
      }

      MioType0042 var10 = this.m$$o0xZk2CUSqalRwenovPuV0zA2jYLUu0qZnPka6tH3353qxVKBOmF4FKsUB1M4V4EHAW9pfZLI1bcKwfBdamZnCuQdXO5amzTR;
      Integer var11 = (Integer)var10.getValue();
      if (var11 == 0) {
         return true;
      }

      int var12 = ((-295230624 + (protectionSeed ^ var1) ^ 34) >>> 10 | (-295230624 + (protectionSeed ^ var1) ^ 34) << 22) - (var1 << 14) ^ 1372;
      float var15 = MioType0869.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var12);
      MioType0042 var13 = this.m$$o0xZk2CUSqalRwenovPuV0zA2jYLUu0qZnPka6tH3353qxVKBOmF4FKsUB1M4V4EHAW9pfZLI1bcKwfBdamZnCuQdXO5amzTR;
      Integer var14 = (Integer)var13.getValue();
      return var15 > var14.intValue();
   }

   private void m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(boolean var1, int var2) {
      if (this.m$$GwrkPqTAP3sXmBLgNOyBlrWF8Bsbw8xCKNRMLs12KQ4KVExs5c7nlyWaFkSerfSoBNHPmB2fkhaJfx14V9m85rX0x9ExuD3bH != var1) {
         if (var1) {
            int var4 = (
                  (((-1670514521 ^ protectionSeed + var2) >>> 7 | (-1670514521 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                     | (((-1670514521 ^ protectionSeed + var2) >>> 7 | (-1670514521 ^ protectionSeed + var2) << 25) ^ var2) << 29
               )
               ^ protectionSeed;
            AutoEatModule var3 = this;
            if (var3.m$$FhKqh91A1feRI9OTWg3tzzIi0j5h7SpjharxvMkqbJW5356y1v9wwTCpDmAbtNdAg1pTYknXVDVCgKyq8t28OFNfphIk4IvdL(var4)) {
               ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               HungerManager var6 = ((PlayerEntity)var5).getHungerManager();
               if (var6.isNotFull()) {
                  this.m$$pmqRjxqOKUvKndZuzqT7w6HVQDgzeOLF6qrXVZoqPTDWlO8qUq3MmNHPKpNRxX8sz40EapBh1Cqob4JExLQxiPf7znMwGL8HJ = true;
               }
            }
         }

         this.m$$GwrkPqTAP3sXmBLgNOyBlrWF8Bsbw8xCKNRMLs12KQ4KVExs5c7nlyWaFkSerfSoBNHPmB2fkhaJfx14V9m85rX0x9ExuD3bH = var1;
      }
   }

   private void m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(int var1, int var2) {
      ClientPlayerInteractionManager var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      int var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler.syncId;
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var4 = ((PlayerEntity)var3).getInventory();
      int var10003 = var4.getSelectedSlot();
      ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      SlotActionType var9 = SlotActionType.SWAP;
      int var8 = var10003;
      int var7 = var1;
      int var6 = var10001;
      ClientPlayerInteractionManager var5 = var10000;
      var5.clickSlot(var6, var7, var8, var9, (PlayerEntity)var10);
   }

   private boolean m$$FhKqh91A1feRI9OTWg3tzzIi0j5h7SpjharxvMkqbJW5356y1v9wwTCpDmAbtNdAg1pTYknXVDVCgKyq8t28OFNfphIk4IvdL(int var1) {
      MioType0042 var2 = this.m$$q6TH73NqPValVE0Lo61C2G6ihZwt2jnfsDSIT30jILLE1ohfzMhNOg0o9HZxzjlDg2KUq0mki9kmmorGJCbOyuYGSu8q3vYXA;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         int var5 = (((-685811219 ^ var1 + 18) + 14 >>> 14 | (-685811219 ^ var1 + 18) + 14 << 18) ^ protectionSeed) - 18;
         MioType0042 var4 = this.m$$q6TH73NqPValVE0Lo61C2G6ihZwt2jnfsDSIT30jILLE1ohfzMhNOg0o9HZxzjlDg2KUq0mki9kmmorGJCbOyuYGSu8q3vYXA;
         if (var4.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var5)) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(ItemStack var1, int var2) {
      ComponentType var8 = DataComponentTypes.FOOD;
      ItemStack var7 = var1;
      FoodComponent var3 = (FoodComponent)((ComponentHolder)var7).get(var8);
      if (var3 == null) {
         return false;
      }

      FoodComponent var9 = var3;
      if (!var9.canAlwaysEat()) {
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         HungerManager var11 = ((PlayerEntity)var10).getHungerManager();
         if (var11.getFoodLevel() >= ((16777747 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 16777216)) {
            return false;
         }
      }

      Item var13 = Items.CHORUS_FRUIT;
      ItemStack var12 = var1;
      if (var12.isOf(var13)) {
         int var15 = ((1213687781 + var2 >>> 5 | 1213687781 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
         AutoEatModule var14 = this;
         if (!var14.m$$VhlLyRijoXoCgS0y4EPG3En5p5OoY8S5HKHBjTn9K3qi1mqox8cOGe6loa00ztUwILIwYoNhP3oz8Bbz2sfOv610wK3QYlCz9(var15)) {
            return false;
         }
      }

      MioType0042 var16 = this.m$$W53wOCJef5T988TEd2J7Ty6XySeStUQk8DJSCWNbKzpGfJhdx0ryQLjd9FyVjPbmJamo1LVB3EhH5dSd6CZcrZlNcoZicCVDs;
      MioEnum1089 var10000 = (MioEnum1089)var16.getValue();
      ItemStack var17 = var1;
      Item var10001 = var17.getItem();
      MioType0042 var18 = this.m$$UaVeadmKuJRiVa9YQklhnf0i6jUiVJKTzhjmGM1IPUgGeBAjhVQ2jxHOtTqwdCGAu19hjXgpj5Oh4EiqQBLLK2WJobnxLeDah;
      Collection var21 = (Collection)var18.getValue();
      Item var20 = var10001;
      MioEnum1089 var19 = var10000;
      if (!var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21)) {
         return false;
      }

      ComponentType var23 = DataComponentTypes.SUSPICIOUS_STEW_EFFECTS;
      ItemStack var22 = var1;
      SuspiciousStewEffectsComponent var4 = (SuspiciousStewEffectsComponent)((ComponentHolder)var22).get(var23);
      if (var4 != null) {
         SuspiciousStewEffectsComponent var24 = var4;
         List var25 = var24.effects();
         Iterator var5 = var25.iterator();

         while (true) {
            Iterator var26 = var5;
            if (!var26.hasNext()) {
               break;
            }

            Iterator var27 = var5;
            StewEffect var6 = (StewEffect)var27.next();
            StewEffect var28 = var6;
            RegistryEntry var29 = var28.effect();
            StatusEffect var30 = (StatusEffect)var29.value();
            if (!var30.isBeneficial()) {
               return false;
            }
         }
      }

      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{"\u00b2\u0095K\u0006\u00d6#C", "(\u00d0\u009c$I\u00e0b?\u00bc\u001c\u00cd\u00c8|\u00ff-q\u00ee\u00f6\u007f\u009b\u00a4P8"};
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -2512924500740112832L,
         -4063420114002098622L,
         713422569014583032L,
         201995226451669597L,
         -3198391173290170869L,
         -6867099791259674340L,
         -4846777884984425515L,
         1882858923081770546L,
         -3598148800368242347L,
         -6665596903251929845L,
         5191303478633228670L,
         -3755728983989275538L,
         -2341597580882947224L,
         -2790120794512320368L,
         -6948940745152510892L,
         8512894514001293028L,
         5542725993268701306L,
         8935473363275949114L,
         -6068396281193293248L,
         -2073323966812458428L,
         -436143072950927583L,
         -752217105795796454L,
         -7492425810731097110L,
         -9074964098273976602L,
         -7486958242286398023L,
         -1810508824953275132L,
         -151909635905980141L,
         -3152170116130558744L,
         1412775370530208845L,
         383730317205103599L,
         4110277217957328929L,
         -7810116864224857292L,
         -4631607110821192714L,
         -6648772249038811383L,
         -6782970361827364105L,
         -6209532335621023221L,
         3369120242874512055L,
         1300794490119773410L,
         8100936224504706327L,
         2615199070210627121L,
         3420949261712178047L,
         -2422210919977905650L,
         -5051999821557594123L,
         -8044247601359839565L,
         305357734363981814L,
         -6177766208682075102L,
         8502278719568501703L,
         -6642485583797397235L,
         -2970369992202111891L,
         3587165267599423294L,
         -7480070890237911813L,
         7346892904643419672L,
         -8365680084813077837L,
         -1158803115769670442L,
         6457356856778353394L,
         -6633749034691095704L,
         8924648184678753465L,
         553431311564975394L,
         7762998566201498977L,
         1647690271356518733L,
         8906365637192930092L,
         7445991363424482293L,
         -3628842561461696557L,
         7604052676761998603L,
         2684382236173990765L,
         -1391409278802788477L,
         -3811768013649649390L,
         -6675815407349530819L,
         5550091025889763256L,
         -4787191199087868800L,
         5723056597435776660L,
         -6920750836472420846L,
         7596535101688651129L,
         3621566934041384012L,
         -8080036179753732414L,
         -3956202482513946313L,
         -8487550916744241704L,
         4639412684357814983L,
         -6795447827299956860L,
         4496326681926564779L,
         -983614139451164976L,
         -8328971170620034248L,
         -4269808741302633389L,
         1766853630915374825L,
         -1682365412465993819L,
         -4929951693596240921L,
         -8684860588782020688L,
         -4101973306308760344L,
         4983976084058016078L,
         -4327168653418098342L
      };
      g = var2;
      Integer[] var3 = new Integer[90];
      h = var3;
      long[] var4 = new long[]{
         8445343748972830886L,
         6673768335462255712L,
         -1220537753589338979L,
         -3096788792765298000L,
         8365682457240813980L,
         7585321292721180387L,
         -7492902484165650048L,
         1583949004667218564L,
         1014096813896623972L
      };
      i = var4;
      Long[] var5 = new Long[9];
      j = var5;
      Object[] var6 = new Object[]{
         "UHSs<&[A\u0014{;=\u0016@Y:e\u001evw\tDf(}GDifp\n\u001f\u0015u\u00193R])P\u0003&\u000bh5Y\u001d9JJ\u000eP& A`1}<\u0004b]\u0016k\u000f'\u0000EMma!|AOO4\u001cLy;*\u0014\"wN\u0019n\u0013{b~%[\r\u0019quDX\u001c\u0002w\u0015Ky$1UB\u001aW1",
         "Q\u001c~\u001cTOO\u0014dS\u001cOU\u001e|\u0014\u0015T\u0015-z\u0018\u001eSX\u001c|\u0018",
         int.class,
         void.class,
         "ra\u001f\u0010Fi|hX\u0018Ar1i\u0015YjEhAT\u0011d0PitNCAp``\u001ba>)CU\u0016VWm3F\t\u001ah}wY+fCQbW:mI]3D\u0017mIG@V\u0017NUlee:nQZsXEbONfZ<e1-cY+\u0019_kT{\u0011H`+Q\u00060ccK=t0n",
         "\u007fSW\u000e\u000e6t\\FAo8\u007fWB\u001b",
         long.class,
         "J5Vy]\\J5A%QSP~A;QFW\u000f\u0015c\u0006",
         "C+SD\u0001\u0016C+D\u0018\r\u0019Y`D\u0006\r\f^\u0011\u0016]\\M",
         "q/Bkue\u007f&\u0005cr~2'H\"IiE\u001aUtr2K\t CR\\]\r&WZKM\u001c\nVu8-#\u0018b~@/\u0010Z>kpQ(6u\u007f>-<\u00012YSu\u000e5dm3h{'Lq>Q| uwp\u007f\u001aZ@Z3[zYV[kf\u0010Zg_Z~{(1I=p>\u001ej(",
         boolean.class,
         "\u0001\u007f\u0018<3\u0004\u001fw\u0002sT\u0005\u000el\u000f)r\u0003",
         "\u001dcl\r\u001bs\u0016l}Bwp\u0018n\u007f\r[",
         "DV)e\fBOY8*dBAV+",
         float.class,
         "n\\\u007fC\u0000J`U8K\u0007Q-Tu\n0\u0013Z\u0000\u0012i_\u0013am`l_\u0016eT\u001bK\u0004HKj!B#oHX>FP}o^0\u001a#h3H\u001ba\u000bIsK:x;nnc!Z\u0006tJm%f\u000bDus\u0000|\u0013FrN\u0014}\u0000u`m\u0019|?\u0015i\r\u0012{\\\u0016vzbT\u0011g6\r\u0014T(",
         "8\u001b0\u0004N\t8\u001b'XB\u0006\"P'FB\u0013%!u\u001c\u0016W",
         "\u001b(\t\t+\u007f\u001b(\u001eU'p\u0001c\u001eK'e\u0006\u0012L\u0015\u007f!",
         "\u000fy\u0012}\u0006^\u000fy\u0005!\nQ\u00152\u0005?\nD\u0012CP`S",
         "Y1\u0004\u0000\b+G9\u001eOj7@$",
         "@`ia\b\\@`~=\u0004SZ+~#\u0004F]Z+|S",
         "t>~^8bt>i\u00024mnui\u001c4xi\u0004;Gd8",
         "\r*s\u0012T\t\r*dNX\u0006\u0017adPX\u0013\u0010\u00106\n\u000fQ",
         "\u0011\u0001O\u000b\u0015\u0017\u001a\u000e^Dr\u0015\u000f\u0005^\u000fI",
         "@\u0010\u0002rJbN\u0019EzMy\u0003\u0018\b;vT\u001d\u0014IIKah-fohjC\u0019hWlo`9hQshtGejbGi$j\\RoW\u001b\u001aggo\u0014@v'Jx~\u0018Z&QjD\u001di(uG|Ag-\u0010CH\u001bZ[uUk\u0002\\]H8\u0014?VZ\u001bNO\u001c\u001az\u0013nG:\u001esi",
         "6BSyO28K\u0014qH)uJY0O\u0017hL\u0018]l\r\u001dj.cw\u0004hI5zB8\u000eI\u001b\u007fT\u001fkK\u0004Z\u0017%0v>n`ohD9{Tj\fq\u001cnD8?_(pvo=\u00177Wh\u001b!\u0011?}S\u000b>u;^\\o\u001ej,A\u0017m\u0016B.g\u0015\u001c\nQ\u000f|rj3\u0017\u000fa~",
         "&\u0018o\u0000$g&\u0018x\\(h<SxB(};\"*\u0019p<",
         "g!j\u0001`\u000ei(-\tg\u0015$)`HA\u001bZ\f-\u0018} {/\u0003$p\t]/,\u0004e\r9\"w/KUX\u0014\f\\M(8(-\u0005a)M\u0016\u0005\u00040\u0006aup\u0001\\\u0005b4%\n<4p\u001eu*y\u0016g\u0003(\"OQr*&%C\b|\n\tZl\u0011ms<>x3x-.TZ+]\u0001%\u0015[",
         "#3\u001dr&2-:Zz!)`;\u0017;\u001a:'dcI(\u000b\u00193~(\u0006e\u000bcKn\u001e4za[j:)6b|I\u0005\u001f9.\u0000l\r\u0016(8zX\u001c\u000f'&p-\n\u0018'\u0002kq\u001f\u001c4\u0005Ew\u0016.\u007f\u000eKi>7}!k]:'\u000b\u0000\u0000~,l4\u001dEi\u0006$8\"\u0004V|>\u0007\u0007ftz",
         "Pn;pS4Pn,,_;J%,2_.MT~l\be",
         "+y\u0019dEd+y\u000e8Ik12\u000e&I~6C\\x\u001e4",
         ">+\tf\u0016@0\"Nn\u0011[}#\u0003/+\u001b\u0000\u0000\u0017mGY\u0017\u001f@r<\u0017`{N;\u0011`:%A{\u0011v\u000b6~Z/Mg>k=(E;\"so.v5\u000f`a>Wk(fj\u0015\u001c\u001a\u0019WE2F\u00009\u0010<G\u0018\u0018*vd\u0018B!\u0003Mh\u0011x\u0005<re\u0016h\u0006\u001eloF_\u0016{WY\u0016",
         "\u000e\n(n\u0018~\u0000\u0003of\u001feM\u0002\"'\t$2'2OBy\r\n\u007f:\u0000t2\bRq\u001bF,\u0016bI?Z\u0014$ES;X\u0004:\u007f;!X-'Bs\u001b :#6QF@\u001a=ow4K\u0002]_r<BZ%R0I}S\u0006kwEg\u0011\u0002415},\rRzH\u007f\";S2\u001bb\u0006[BD\u0002",
         "\u001dzvz1\u0011\u001dza&=\u001e\u00071a8=\u000b\u0000@3ceA",
         "lq!1\"*bxf9%1/y+x\n\u00152%M\u001a#'S,A\u0019{&oCv4%vt-{\u0010\u001c&Mxm\u000e/)4|Dj1\u000boxk$\u007f\u0011B{m.~sJ{w8%.IYA\u000e%09!~;\u0001pb_8\f~upG8\u0016\b59U`\u001d\u00196Y`b\u001f.q6x7\n\u0013",
         "eiuq\\\u0001k`2y[\u001a&a\u007f8`\rQ\\bn[V_O\u0017Y{8IK\u0011Ms/YZ=L\\\\9e/xW$;Vm$B\u0014En\u0001oVZ9z6(p7aH\u0002~DW|=\u0010VXZE:\u0017o^\u0014k\\mZsWO<nLr\u000frVm}v>j=\u001f+`Ydx)p\u0001Je(\u007fH}7kVnra\u0000ad0}]\u0007}J\u0002MX*zX=(P\u001b:H\u0018MA*f|:lB/Kk\u0016m\u0006\u0007|y\u0001,@_\u007fo\u0001%b\u0003EO\u0002V\u0005=|;.ub\fmC\bed6Y^6RV\u0005R\u007f\u0016sd\u001a[j-o\u0002YFN2Q",
         ".m\n\u001c\u0015j.m\u001d@\u0019e4&\u001d^\u0019p3WJ\u0003O7",
         double.class,
         ",3I{G\u0002,3^'K\r6x^9K\u00181\t\u0004f\u0019Z",
         ",\r\u00017<\u0004'\u0002\u0010xV\u00073\u000e\u001b3",
         "CP?)H CP(uD/Y\u001b(kD:^jz5\u001cx",
         ".s\"t?\u0018.s5(3\u001748563\u00023IohkI",
         ".J{*,i C<\"+rmBqc!7vM\u0007,rD:z20\u0014J(g1#2\\qi?&$I/[2\u001f1t\u0013W\u0003t7O1U\u0018?!w'\\f\n4V{bd\u0006'r\u0012y,+u0\u0010{`!\u0014j5G\u00013/quE$v\u001d2te \u0004\u0010^!V04\u0010J\u0005a\u0017/\u001d",
         "\u0007\u001cVB\u001b\f\u0019\u0014L\rv\u0016\u0001\u0011E@A\u0010\u0002\u0013",
         "\u001fl#,K\u0007\u001fl4pG\b\u0005'4nG\u001d\u0002Va:\u001e^",
         ":x*\u0012\u0012\\:x=N\u001eS 3=P\u001eF'Bg\u000eF\rp~2]\fF\u000b%i\tN",
         "\u0015t]U\u0016\u0018\u0015tJ\t\u001a\u0017\u000f?J\u0017\u001a\u0002\bN\u001aKO",
         "q\n\u001aW5g,\u0006T@\te!\u0004\nMeWsEZ\u0014\t9!\u001e\u0016Qna}\bP*",
         "2@f_6J-]cNUE;X[L1Y0$<H3X&Cd\u0014%\u001e]",
         "8\u0014b$4;>\u00040%]=tFz3:$\u00142E0\u001f\u0000\"7F\u001cge\u00010\u007f+\u0003)\u0001\u0006\u007f\u0003\u000272\u0006\\\u0000#d4 a\u000b\u0017\b#\n;\u0013%37$o&!&\u001a\ne;`\"\u001e\u0016=y b$2:\u001d%\u0015 \u0011:\r\u0019#2\u0016e/3\u0012\u001c\u0003]x\u0018\teUm906)'RB<f [y\u007f19&V\u0000{0>$\u0011g#l(bj",
         "(Ur\u000e\u00005y\u0000!\u0006e8u\u001a06^9hW.\r\u001d:%\u001bL",
         "<\bfE\u0010\u0017v[zIr\f*\u001fc\u001f\u001e>z^<CrV\"[;G\u0003\u0002$]=x",
         "#wM\u001eV>ozS\r)+sdS\u001aE\u0019  \u000fM)ws~O\u0006N//h\t}",
         "\u0011B\u001fN!\u001fNI\u0005TE\u0013F\\2E9\t|G6@\"\u001b\\ AI#\u000e[G\u0019\u00155H \u0011\b^<NLF\u0006J r",
         "H\u0003\u0002~\u001b:_\u001a\u0003l~=H\u001e\u001dk\u0012\u000f\u001fSE2~aH\u0004\u0001w\u00199\u0014\u0012G\fG5C\u001e\u0006k\u001fiUX}5\u0013>Y\u0019\u001amO(\u001fb\u0013<@$H\u0018FnD1%\b\u0016j\u001e7Y\bGn\u0013X\u001f]\u0001k\u001c:\u0014\bE=~",
         "\u000e'\u0016[3j\u000f|QV\u0003\u0003qa=vb:ZzQ}>hKY3c<\bl~\b\\fi\bY\u000bUrilYVGJ\nDG<\u001a|\b|T\u0005L~5w'\u0006\u001bM<{~#]O+lv1{[*jI]mG4u&\u000e]q?\tZ\u000bzS\u0017[ =|C:\u007f^\u001c\u001eC!UU,'?a\u0004y\u000eH`*\\al\u001en7Ib\u000bF2!\u000f\u0019",
         "d;Nx%p(6PkZe4(P|6Wfo\f'Z=+$M'=`'jZ\u001b",
         "\u0005\u0016\t\u000eC\\QC\u000eRyAL\u0003,((O2\u0012\u00164\u001fE\u0000L\u0019\b\u0018Y.~)\r5^<AL\u0005\u0004\u001e,d)\u00145B\u0018F\b\u00170o\u000fj\tS\u0018X\u001d}H\u0015@[\u000b}A7\u001ca+~2P\"X_R\u00117\u0013I't\u00011)}:J6\u0003\u001av\u001bj\u00171\u0005\u007f\u000eQ\u000bWFb*N5h\u001c\u0015\u0004^\nQ\u0012N\u0018NpRFX\u0007M\u0012Y\u0013\u001cQ/",
         "#~+|F\u0019#//q)\u0000$i-{E2t*v-)\u000f;h3\"\u0018\u000e-vw\u001c\u0018\u00153lqpO\u001b'pM",
         "J\\\u0006W)oQ\u0000F_[rA\u001e\\\t7@\u0011R\u0002_g\u0017U\u001aW\u000b=i\u0010RU\r[,K\u0012\u0001\f`oH_Mn",
         "y\u0010[ea&6\rGe\u001f-kSQ$c%&?~\u0016T\u0005\u0015Gk$Gsx\u0012`<F\"\u007f\u0003X\u001c/55CO\u0004R-v\u001bc\"N,\u0018$\u001ee`8$9LfM-z3r\u0001`\u0003\u007f>b\u0017\u007f5\u001a\u0013@e`4#/\u001c2[:6\u0012y5{\u0003-\u001b~\u0014B\n\u0005\u0005R\u0016e/5 N[ -\u007fG\u001f*t+yA br.;\u0004G:.8}\u007f\u001adc/%\u001d\u00111'yG",
         "\rjz_Lv\u0018n}T={\u001dddSA}\u001b\t.\u0005\u0003\"\u0004b\u007fPP*a",
         "Tcp8R\u001aRs\"9;\u001c\u00181#>b\buxt\u0001\u0005@Or\\ _7\u000f@u\u0018wEPmkoW\u001ek'v\u0018T\u0007\rpL=J\u0017hln<i\u0017wZ-\u0004v\u001aUgM<\u0007\u0003]\\x2WGho+\fZ\u0005JZi1f'Jwtat!\u0004pJ\u0003A(k\u007fN&`\u0018z-q^\u0002\u0014Rai9ZHD'\u0012gV\u001fHfu?\n\t\u000e\u001d(aG\u001eV\u007f#4\u0003H4",
         "S?@)\n\u0012Qm\u001fY\n\u0004IY\u0012=\u0018\u00045<\u001c)X\u000b\u000e\u007f\u001fd\u0014i",
         "!_]Kq=nBAK\u000f63\u001cm<U1qHJ*n?at\\(J\u001cxuZ\u001ca>!_lJ>0s]T*d*&@\u0018\u0005e:d\u000bK\u0005P1\\bK+~\u0017$k\u001c\rC\u0011q^^J_\u0011Y\bf>^j[wI(N\u0014%|_'s3&VB\u0017R\u0014x[\u001a3F?yS\u001bu6>yL]\u0012nbo\n&Lb5cKA\u0014>#%0\u001cJs4}R\u0017\u001f7b\u001f",
         "@\u0015]):\u0019BKEi_B_JD\u0006e\u0015\t\u0014<n:\u0011\u0000\u0010M:<\u0017\u0006/",
         "J6\u007f.Y/Bdp?+pI#q5GB\u0019c*b+,I9m)Lt\u0015/+RM+\u001efc*Vw^n\u0011",
         "T\u007f 7.&Wm6'N\"\u0018::$p'KI,\u0010~$Y,\u0003\u001b\u0000\u0003fZ\u0019,#:w*(\u000f5~hz9\u000b\u00136uO6\t\u0012\"JD82*\bTQ<)(*rp()<5xs!\u000b\u0000\u0003xD\t7w\tJo'5\u001e\u0006Ws#\u0017/$q[\u0019\u0001/\u0017n.$z\f\u007f{u\u0006Kw*Rj<,/vD,Gz>=M*+-0)Q\u0016",
         "f-\u0000\u0011)/%7\u0001\u0012\u0014+|0\u00128/|*UQ\bd}yn\u0012\u000b)1\u001b",
         ":BU:\u00034=\u000bOe}+<O_;\u0011\u0019h\u0003\u0003aCN=P[9\f\"(T\\2}",
         "\u0011~U\u0013<p@+\u0006\u001bY{H:-F)g!~\u000e\u0013a$P*\b\u0015g\u001b",
         ")\u0016vM\u00191(M1@)liMQLvLo\u0014T{uSQAk|GVCUbHuFNtmm[S{oVijR+gi\u0000Ei_BuoKj-O7pvU*o3{tiv\u0010gwGZID0i\u0014qXVrC\u00106\\CH|MEhUSCE`SsB|SpiL~1\u0012mb\u0015n\nQn/Y\f\u000b\u0016vuJn\u0000C2#(",
         "y\u000fR#jYq]]2\u0018\u0006z\u001a\\8t4)Y\u0001d\"c.\u000bZ#c\u0004vWLe\u0018",
         "|cq[tL?3v\u0003\u001eBa?rr\u007fZ}\u0005zty[l=p8\"\u001679\u007fW}]o!\u001dA$[k&-_\"]wY",
         "\u0005\u0014\u0010\u0016.!X\u0018^\u0001\u0012#U\u001a\u0000\f~\u0011\u0007[PT\u0012y]^XTc-[X^k",
         ".Gm1i;aZq1\u00170<\u0004Hos\u0011arwmp\u0005wcyT/$,eN@,\u0018v\u0015n2P2A\u0018M2W\u0016PbtSqdS\u0013on.0iOf?|\u0012_E(kp<(\u0010dsJ*QlWpF2VHN4p' b|}-.~oh1.mok-VF1[Z'\u000f.8vTmhvd`\u0012\u00160rm(\u0017gdtk.(",
         "\u0007o\u0016B|!\u0010v\u0017P\u0019&\u0007r\tWu\u0014P>X\u000f\u0019)\u0001h\t_e)Pl\u00040#|\u0016i\u000bR()R?i",
         "3\u0010\nV`^mQXI\u001dC4\u0015RZyBUT\u0004LzM7_Q\b,/",
         "=K\u0014So`&\u0017T[\u001d}6\tN\rqOdD\u0016[\u001dye\r\u001f\u0013 t:\u000b\u0012j",
         "^M\u0002vm_\\\u001f]\u0006g\b\u0014\u000fCZZ]\u0001\u0018vcoNb\u0007\b6hV}>a{Y}X\u0018VF_\u001aw1sDc}}/fF^\u0019I?`jSIJ\u0016DGl^s2Vvbyf\u000fpKCEi4]@FV\u007f1h[DBW/t:SNU\u001a\\bfkG8valt\u000479?oBD\u000e^g3T\u0002u\u0006c:\u001c\u0007\u0004Re<\u001a8",
         "]\u0013!\u000bF\u0006[\u0013$\u0019*\rA\u000735\u0010Z\u001f\\K\u000eI\u0002C\u0013'\u001bM\u0005Hb",
         "u3>z4O}k7`\u000eG0|1[@~p<\u0017:a}U0\u00170>`Y\t\u0003]Lk{5>yjSs\u0019nHqz$ \u0000^ia{\nbp7Xfn\u0014kT]_;%|h\u0018x\u000f \u007f7@N\u0001f`7SV(\u0015JL\u0019|+\u0011zNiA(\u0013]Qa,k\u0006:e_&\u001d\u0017\u0001dIz01}d\u0018~=^>k\u001a$o/jm\u001c\"P",
         "0\u0017}j3U2E\"\u001a9\u0002zS\u001eU-Mos4}ap4j(#\u0016pha a&\u0011\u0010\u0017{[\u0002n\u000eI\u001dg6L=~\f]\"\u0015;\u007f\u0019g?a\rd\u0019B\u0005c\u0015n\u0018t\u0011v9T{z>p\u0012~~U\u0017\u0011\u0014^+}0j\u0011vxH2q9T)B8U=]\u0006|:C\u001fpF#1H*T!{m^l/|% I4Mwpd\u001fV",
         "7Jj\u0013re-\u000bp\u0015\u001eoz\u001b\\\u0010Fo.k(?_7\u0011rZ\u0015&X\u000b{_(zE0{]\u000bAl3wJ5zZ2K{+PCmqx\u001fQ[\u0019qo%`F\u000fnZ$ox\u0014sM\u0013NFo\b&LLQ0~o$/T;Jw*\\i:\u0007p\u0010F70Z[\u0015sD6XTu|{2N-\bxx;H\u0016",
         "G\nC\u007fXsP\u0013Bm=tG\u0017\\jQF\u0010Z\u0005<={A\r\\bA{\u0010\tQ\r^t[\u0013NbV\u007fGS<i\rjJ\u0001DtVzZk",
         "a;h\u000e\u001dUf3\u007f\u001a#U*|N%r[Tmt9EQf3{\u0005BMH\u0001K\u0000oJZ>.\b^\nJ\u001bK\u0019oV~9j\u001aj{i\u0015k^BL{\u0002*\u0018\u001aOm\u0002#:FuM\u0001P]xL9-s:I]A\u000bc<si\\5T\u000e@b}\u0015u<_kh.iZ\u001cvL1WeE\u000e<i`\u001d^R|a\u0012\u001d\u0019Q~5\"\u001fGI>Pk_^]y`uYXA\u0006",
         "\fz\u000ec)\u0011Cg\u0012cW\u001a\u001e9\n'-8r+\u0017\u0013f\u0012K|\u00170\u00128lS1\"*\u0014Xk93iOQ{N\u0005+/MYO\u001c\u0013\u0001qJDc\u001c1iO)79C\nHLcm8KdOmg\u0019pp\u0015b\u0012\u001by(\u0018\u00194ORl\u00128m<m^2f\u0015@x$\n\u001bi\u0010qs\u0014]n\u0012Ti\u000e:6NB/ud:\u0019Nn\u0012<f\u000f\b\u0015",
         "Ek4V\t>\nv(Vw5W(\u001f\u0018/96J\u000f)H4\u0015`\u0015\u00135=\u0017}~\u00162\u0016=X?\u000e5>>g,)\u0012m\u001eG)QHo?B\u0003W-a45\n1-\u0016&9?\u0005.i8Y0\u0007;l!x\r7;!\u001b\\1(N:![v#4+0bq\u0017\u001e \u001bg$\u001a\u0010\u0019=f5h\u0011nA==\u0010\n2\u00015OQ\u001a6\u0007\u007f(\tF A\u0004p\rOhDu$\u000bIn{",
         "rc{Y[=m~~H8)pyuYC>\u001d>uED(zf)S\u0002S$j~_C4|6h\u00198",
         "c\t%\u001fHB,\u00149\u001f6IqJ\u0010AuU=Wgh\u000fB0<\u001f\u0010qp\u0002\te]D^\u001c\u0007fC\u000bLb=&CVE'\u0016 dUU7$\u0001\u001c\r\u0011c\u0017g_\u0007S\":\u0015YzI\u0014\f\"gZe2_&}gO;6\u0000mhg2%/X\u0006PgV\u0019opB%\u0006\u001fB\nm#\n\u001a!\u000fA;\u001a%FW\u001d-\\^\u001eS\u0014eY/JU\u0012cf",
         "=>E\u007fkJq3[l\u0014_m-[{xm;h\u0006 $:n8U`f\u0000fjZq\u0014",
         ",}\u001bj\f\u00073`\u001e{o\u0013.g\u0015j\u0014\u0004\th\u0004}\u0014izt\u001el\u0014\u000e\"(\b*oP.\u007f\u0004k\b\briB\u0010",
         ",~Ot\u001e\u0013.,\u0010\u0004\u0014Df\r.a\u000b\u0004{7*N\u001a9!\u0017;{\u001e,\b8\u0005f\u001f\u0003\u001b,\nm\u0003S*\u00058C;\";#3{8\u0006!7\u001eb\r\u001a,~\u0015O\u001f6*|;o\u001f0\u001b,+5H-5zNv\u0012#\tw\u001aBK\"#\"\u0005\u007f/\n;\u0017(H\n7\b\u0002LC\tU\u0011\u0005t=\u001c\u000e6=\u0013e@\u0018pFKaIPu7\u001fgOVJ",
         "f\u001aKj\u001dt.V\u0010$&o1\rM;Oc\b\u0003M+K\u0005i\u000f\u0011n\u0019t=\t\u0017h&",
         "b.\u0017OW'`|H?]p(f\u0011fx`@-LYU-5oAfW\u0000~tsxI0FPo@{\u0017\\TmPe-4Nmyx\u0010|t\u0015n|d^)uNb=x[~V\u0002\r}Sw\u000ez\u0000?&H\u0007Y9x*RE]f>ZHxR\u0000u'Jvd\u0001=tWR\u0004\u0010Km,\u0006\u0005#t|@T\u0000\"g\u0016\u0015R^ \u007fqM\u000eHf\u0004,\u0013C_>f'F\u0007\t\\",
         "i*3x\u001eS%'-kaF99-|\rtj}q$aEj\u007fti\u0019^6?|\u001b",
         "\u0017\t\u0000=r\u001fC\\\u0007aH\u0002^\u001c\u0003*/\u001b>h<)\n?\bm?\u0005rZ+j\u00062\u0016\u0016+\\\u0006\u001a\u0017\b\u0018\\%\u00196[\u001ez\u0018\u0012\u00027\tPB\n0\f\u001d~\u0016?4\u00190P\u001c\"u\u001d4LD`5]\u000ehC\u00040*\nKC\u0014\f\u001c\u0018L\u001c6&-6Y$a\r6O\u000f\u0014 %\t\u0003}+[-V\u0016A\u0003b#\r\nQyaw\u001b\u0015R\u001bj\"_C0",
         "\u007f,5!\u001e 01)!`+mo!&>!\u0011:wU+\u0007+\u001a\u0015O\u0011u/=\u0000VZ\u0002|\u00193M%,{8\u0001[X7\"\t\u0011]\t\u0014\u001e:wX\n\u000f\u000b\u0011\fE1t\"\u0012!u'w\u0007{\tpX$\u0005=\u0017|:\u0014(\u00121|\u0000 \u007f\u000f\u001cO\u00024/\u0000\rPP7/\u007fv`\u0006'\u0019\u0004>\u001fY#'?5x\u0001\u007f1yN \u0005vy|?t\u0003p\u007fC",
         "S\u000bHnY\u0012DL\\n'\u0007\u0003_z\u0015v\t}N@\tA\u0003O\u0010O5F\u001fa\"\u007f0k\u0018s\u001d\u001a8ZXc8\u007f)k\u0004W\u001a^*n)@6_nF\u001eR!\u001e(\u001e\u001dD!\u0017\nB'd\"dm|\u001e\u0010\u000eG\nM\u000fh(W\fw;u\u0016`>D0T6A\f[9A\r]j\u0018$e\u0012cU\u001c\u0005_NDn_\u0006\u0012\u0002&(\u001a[D\u0015O$\u0017YQs\u00190\u001fZ\u0010\u0002M6\u0019\\/",
         "\u0015\\\u0016WYqW\b\u0006\u00064w\u0007\u0011\u000f_XEPVS\b\r\u0012U\bW\u0000\u000bc\u0001\u000eQ\u00064(U\u0011\bZV#\u0000U^8",
         "7E,4$\u0002,\u0019l<V\u001f<\u0007vj:-jB+2jz0En</G=\u001ah1VE4C.2'\u00112E(\r",
         "dT]m\u0018GePC;xR}MW\\A\t!\u0018/v\u0000Sd\u0015@5\u001aRg(",
         "\u0012}`zX\u001b^p~i'\u000eBn~~K<\u0011+'$'TJ*&&V\u0000L, \u0019"
      };
      m = var6;
      String[] var7 = new String[103];
      var7[2] = "java/lang/Integer";
      var7[3] = "java/lang/Void";
      var7[6] = "java/lang/Long";
      var7[10] = "java/lang/Boolean";
      var7[14] = "java/lang/Float";
      var7[37] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoEat";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Eats your food for you.";
   }

   private enum MioEnum0873 implements MioContract1193 {
      HUNGER("Hunger") {
         @Override
         public double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var1, FoodComponent var2) {
            FoodComponent var3 = var2;
            return var3.nutrition();
         }
      },
      SATURATION("Saturation") {
         @Override
         public double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var1, FoodComponent var2) {
            FoodComponent var3 = var2;
            return var3.saturation();
         }
      },
      HEALTH("Health") {
         @Override
         public double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var1, FoodComponent var2) {
            ComponentType var9 = DataComponentTypes.CONSUMABLE;
            ItemStack var8 = var1;
            if (((ComponentHolder)var8).get(var9) instanceof ConsumableComponent var3) {
               ConsumableComponent var10 = var3;
               List var11 = var10.onConsumeEffects();
               Iterator var15 = var11.iterator();

               while (true) {
                  Iterator var12 = var15;
                  if (!var12.hasNext()) {
                     break;
                  }

                  Iterator var13 = var15;
                  ConsumeEffect var5 = (ConsumeEffect)var13.next();
                  if (var5 instanceof ApplyEffectsConsumeEffect var6) {
                     ApplyEffectsConsumeEffect var14 = var6;
                     int var7 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14);
                     if (var7 > 0) {
                        return var7;
                     }
                  }
               }
            }

            return 0.0;
         }

         static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ApplyEffectsConsumeEffect var0) {
            ApplyEffectsConsumeEffect var3 = var0;
            List var4 = var3.effects();
            Iterator var1 = var4.iterator();

            StatusEffectInstance var2;
            StatusEffectInstance var7;
            do {
               Iterator var5 = var1;
               if (!var5.hasNext()) {
                  return 0;
               }

               Iterator var6 = var1;
               var2 = (StatusEffectInstance)var6.next();
               var7 = var2;
            } while (var7.getEffectType() != StatusEffects.REGENERATION);

            StatusEffectInstance var8 = var2;
            return var8.getAmplifier();
         }

         private static CrashException a(CrashException var0) {
            return var0;
         }
      };

      private final String m$$UC5izqKscPbdAOiSdQol90K6NtS92xbR5KaIaMYYwWExggvQPqwUgHrNLdcvbnl2SqlA1hPmhCcXV49B05Qku5fuxKS4wq9TN;

      MioEnum0873(String var3) {
         this.m$$UC5izqKscPbdAOiSdQol90K6NtS92xbR5KaIaMYYwWExggvQPqwUgHrNLdcvbnl2SqlA1hPmhCcXV49B05Qku5fuxKS4wq9TN = var3;
      }

      @Override
      public String getName() {
         return this.m$$UC5izqKscPbdAOiSdQol90K6NtS92xbR5KaIaMYYwWExggvQPqwUgHrNLdcvbnl2SqlA1hPmhCcXV49B05Qku5fuxKS4wq9TN;
      }

      public abstract double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         ItemStack var1, FoodComponent var2
      );

      // $VF: synthetic method
      private static AutoEatModule.MioEnum0873[] m$$Jy9BYZQKTOqqR4Frs2qHhMd6b774E3Ly6BuliQiEiDfSNMcQ6FneWkfhviUYLO092ySEIr3JxwQhnGt2rcUcaZRaARl8cqT3V() {
         return new AutoEatModule.MioEnum0873[]{HUNGER, SATURATION, HEALTH};
      }
   }
}
