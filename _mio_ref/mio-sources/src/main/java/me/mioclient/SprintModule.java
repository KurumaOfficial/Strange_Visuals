package me.mioclient;

import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.mixin.MioContract1816;
import me.mioclient.mixin.MioContract1823;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public class SprintModule extends Module {
   public static boolean m$$5FsZEruW3hfQA2QdHjL49qPOS2ggtJGsdZxo6nZ4UIopvBGfCVRItQIOAo2qzFADHcOILPzETDWN0gGYEfBWVHsmqF2AnsPeF;
   private static ElytraFlyModule efly;
   private static LongJumpModule m$$yZhoOiwq2srHXXjCOL0uFSYTbPFO1IL2d8ItnxS8D0awgENrhKsad6bbhLUFvl2MXHPvoi8f8Mz8coBQfStAKszU5qGo8Jmyd;
   private static FastFallModule m$$biE4kqPY4IAUl7wfFRhN3sXNAYmxAC4xsQzfpY1J7J1Q8UqQiPp3dD3eYACQcgFOGXx4yx9mv26A04uzo3Z2hIVph85o5b8nG;
   private static SpeedModule m$$VMxkva3eVUzz0PgY40z5gw87UE6yJMc3SrXBHOF6SrmNCByHvAl34Un1lEBDIGVmA2ICsZcwiNOqrsOv4Sde0b6LBsTE0Wfcl;
   private static FastWebModule m$$FN0jKeSQI9uEkp3OFAIyKJ0SFumk7b43A6c4EJ0RCgGteTnkO1LCENfXOj33Sjq0fGJPkdWipPLCm2SMHKVwguGqOSnaFZJmX;
   private static AntiCheatModule m$$gu8hm93ZeI7nrKNRI59d5pyr6mKy5BaQjxHDpZIam03pixpC9i7POxk7l5mbzqmUTLqNSoZcjB6dC2vdBD1gbDRwzbNFMq6Xc;
   private static NoSlowModule m$$XiHf11ugyQ0GfrfMI3MAwlztqJhM7r3D8lCEbhwPujBTLpWW8eQcmpGYONY7lfZQEzGVpsMh6tGBKAojk42Gj5kaYGlmT6E0M;
   private static FlightModule m$$L3ZgJGOWJsAYl2IHCBfezyGM4DbdkUOAZoFnZOP6GH6cRMHXxmC2IiKDCxSS0BMni7zTQz8swSr0EdmFJEhEp81AN4dstUiuf;
   private MioType0042 m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
   private MioType0042 m$$KiCWEItnBru6CsNioIjBRweJ7IO9J5y5bFKnkWB81xgWILQ3LqxttT5JpqH4bfLMJf2MOSMXQcPsWIrRim4gyYPFkQmdB132v;
   private MioType0042 m$$Q1glCeCSZJlBz2qjMVLi8OnBBClGSyL3EHSXklRdVf6oRh1yt6ASmHFK1fMBOeAagzL3MN8GxeT0a2w3HAs1M6eZido61oYm7;
   public MioType0042 m$$AH9LljVrn05QYVVzQCjJRM0jQTDchzC6frpDQQV7qvign8Ukvl4OMOcfAYMIfI9o1ErrCOorqYEqJH06SpSmGbMSBc0wgtpZM;
   public MioType0042 m$$t7yYdWPUX4eVAEypuudJhPuCRGGE2TO3I3ww5QyMYf2NxXt4qUVeqba1bM9PkhHLZCIJKCXYUlzLTPQmfpYq18ZNEpNZ7vIEQ;
   private MioType0042 m$$Tl8RvB59pV0jxQVjaH5lg7mTbF4SmoHF5EDPt4KXdEZdc4UTyaojZ8JwcWu9yYj7ZQeob7hZDVkzwZkPJLwBWaUbgdcGs4i6U;
   private MioType0042 m$$k8yDC9EMBh6emZGum5wusbPrd8I5qxVRqXQQTmelfMtZH3Y2G66L2uxz1mOw8pk3at6Vs6itagIueMGKZ03jC0GhkK4kdprAQ;
   private MioType0042 m$$zHrJ14ha83JhdClr29tlfmKkUkM61UxseABk8WPWs0rHGo2QygYzbPhlZr7NdRj0YRnEBbvIw0WvXKeJfmGr6DBx26jji8gT4;
   private MioType0042 m$$ccnAAVVeupVJVbQ7Xqq3NVJOrfWwnzYx0pxmTbTwJdlON0tWKEOQqBzTCY3ecxXh5DQZGqgpo6EQxN5biGai4y1RefeYu142R;
   private MioType0042 m$$NYKK2J2YtxtZRufBD6nNeLgkJOooNbEhHtEW1rTOWPpraMallUN45kScb92JacAvIpE5qonvVOnrBu6r3Ga9JVEQMdH8WlGbV;
   private final MioType0557 m$$4xrDYqXafanuLOIGtnEZlee6AbLj7yKtdVcL0RjSpgAdtvHSwUlTzTr4VQvx0BeAmJmE74dg3HxinI6ZFO8XbIAJZQjVRuzdH;
   private Vec2f m$$49UIx6HbHRatZsktRfGnom8KxE8qjAZOP5JKOIlBGhwVJcOC3VWHC3YXtJO61rbo5qRwKS0d251mJZ4Lk5n92JYYW1xkWrW55;
   private float m$$5g5FXxEBtoLdqHs4ksh193hUkOxtEriBDytZABvNHZ1zBsuqM3Du1vpDpVqSDq0NJ9KvjzBcgxSgkCWJDNNiSr3RKAxSSqKc3;
   private boolean m$$YH0CDumecyNlECd7KO9lJq5IIZFI98o8jccaj5R1FXtWWjFOBX3FV0UMKLH4FYOEJhLlZGgoazu6s4hq9S8LAuHCgBZFJvwdz;
   private boolean m$$uG9xlWb1kOffwXbMaSkBhyIIAUYgUZnK9O0Wz4CPJ1Y6TSs3M4Cl12OBt21Dao4ip0S9jMBB60Ad1GaSymg0gKe5CzDep69yu;
   private static int protectionSeed = 40310371;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public SprintModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      SprintModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$4xrDYqXafanuLOIGtnEZlee6AbLj7yKtdVcL0RjSpgAdtvHSwUlTzTr4VQvx0BeAmJmE74dg3HxinI6ZFO8XbIAJZQjVRuzdH = new MioType0557();
      this.m$$49UIx6HbHRatZsktRfGnom8KxE8qjAZOP5JKOIlBGhwVJcOC3VWHC3YXtJO61rbo5qRwKS0d251mJZ4Lk5n92JYYW1xkWrW55 = null;
      this.m$$5g5FXxEBtoLdqHs4ksh193hUkOxtEriBDytZABvNHZ1zBsuqM3Du1vpDpVqSDq0NJ9KvjzBcgxSgkCWJDNNiSr3RKAxSSqKc3 = 0.0F;
      MioType0042 var10000 = this.m$$KiCWEItnBru6CsNioIjBRweJ7IO9J5y5bFKnkWB81xgWILQ3LqxttT5JpqH4bfLMJf2MOSMXQcPsWIrRim4gyYPFkQmdB132v;
      java.util.function.Predicate<java.lang.Boolean> var10001 = var1x -> {
         MioType0042 var2x = this.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
         return var2x.getValue() != SprintModule.MioEnum0218.LEGIT;
      };
      int var4 = 462569197;
      Predicate<Boolean> lambdaLocal3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal3, var4);
      var10000 = this.m$$AH9LljVrn05QYVVzQCjJRM0jQTDchzC6frpDQQV7qvign8Ukvl4OMOcfAYMIfI9o1ErrCOorqYEqJH06SpSmGbMSBc0wgtpZM;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
         return var2x.getValue() != SprintModule.MioEnum0218.LEGIT;
      };
      int var7 = 462569197;
      Predicate<Boolean> lambdaLocal6 = var10001;
      MioType0042 var5 = var10000;
      var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal6, var7);
      int var9 = -1541090080;
      MioType0042 var8 = this.m$$k8yDC9EMBh6emZGum5wusbPrd8I5qxVRqXQQTmelfMtZH3Y2G66L2uxz1mOw8pk3at6Vs6itagIueMGKZ03jC0GhkK4kdprAQ;
      var8.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(var9);
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
      return MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var1.getValue());
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket) {
         this.m$$5g5FXxEBtoLdqHs4ksh193hUkOxtEriBDytZABvNHZ1zBsuqM3Du1vpDpVqSDq0NJ9KvjzBcgxSgkCWJDNNiSr3RKAxSSqKc3 = 0.0F;
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0469 var1) {
      MioContract0829 var8 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (!var8.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
         MioType0042 var9 = ((AntiCheatModule)NativeBridge.module(AntiCheatModule.class)).m$$I7PDZHF6N3rQPhprVguMHeBcAHBq5pclAtz5l1vF7tR6SKlDwDCd16Z1o5FHX3lb2ZGyVJcjQ802TB2qkh7iuUBL5tBhZpmCs;
         Boolean var10 = (Boolean)var9.getValue();
         if (var10) {
            MioType0042 var11 = ((AntiCheatModule)NativeBridge.module(AntiCheatModule.class)).m$$J45aiz3r6mnO6q2WLzGCm7Mm7X3YZSmUWJa4eN3igPnEiJd8xm9Xz8IS0qbzL75rLEdid1lboJPyvXV7tzfj7WiSGUB8BIx10;
            if (var11.getValue() == MioEnum1289.SILENT) {
               boolean var58;
               label64: {
                  int var13 = -550805741;
                  SprintModule var12 = this;
                  float var10000 = var12.m$$pDz70aA0kFNc6cNrDqT5geelEL0deluKycerPdQjryoOQPNFxW6MHeHclhqNxWGtF0nVO9ycxiKfpJMZyPaHOLYLt0Bfhx87O(var13);
                  int var14 = 1084227584;
                  if (var10000 >= 5.0F) {
                     MioType0042 var15 = this.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
                     if (var15.getValue() != SprintModule.MioEnum0218.LEGIT) {
                        var58 = true;
                        break label64;
                     }
                  }

                  var58 = false;
               }

               boolean var2 = var58;
               int var17 = -1747033096;
               SprintModule var16 = this;
               if (var16.m$$r8g8Mxvk5lQzsT9rM6zql8kk5gyDbeENxLVHik6SVz6dymSDOxOIdLCNUebYLqJdnG1P1eXZ90oOHn6qyXtwZ3ct2trnGrGkP(var17) && !var2) {
                  return;
               }

               boolean var4;
               label53: {
                  int var19 = -1508255561;
                  MioType0626 var18 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                  MioType0086 var3 = var18.m$$XK9f9BdtH4CmzWSxTSkhOIbDJ88vvKlHLCKcXuINVUUe9lREvqAx4GYzxAhjuGOtBKkhsCIWqIaigXvs81MeZsYRSvRoG2a0i(var19);
                  Input var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
                  var4 = var20.hasForwardMovement() || var2;
                  if (var3 != null) {
                     int var22 = 1184887998;
                     MioType0086 var21 = var3;
                     if (var21.m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs(var22) > 0) {
                        var58 = true;
                        break label53;
                     }
                  }

                  var58 = false;
               }

               boolean var5 = var58;
               MioType0042 var23 = this.m$$AH9LljVrn05QYVVzQCjJRM0jQTDchzC6frpDQQV7qvign8Ukvl4OMOcfAYMIfI9o1ErrCOorqYEqJH06SpSmGbMSBc0wgtpZM;
               Boolean var24 = (Boolean)var23.getValue();
               if (var24 && !var5 && var4) {
                  ClientWorld var60 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  MioType0469 var25 = var1;
                  BlockHitResult var26 = var25.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
                  BlockPos var28 = var26.getBlockPos();
                  ClientWorld var27 = var60;
                  BlockEntity var6 = ((World)var27).getBlockEntity(var28);
                  if (var6 == null) {
                     MioType0469 var29 = var1;
                     Hand var10001 = var29.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
                     int var32 = 1851146188;
                     Hand var31 = var10001;
                     SprintModule var30 = this;
                     if (var30.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var31, var32)) {
                        ClientPlayerInteractionManager var62 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
                        ClientPlayerEntity var65 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        MioType0469 var33 = var1;
                        Hand var36 = var33.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
                        ClientPlayerEntity var35 = var65;
                        ClientPlayerInteractionManager var34 = var62;
                        var34.interactItem((PlayerEntity)var35, var36);
                        MioType0469 var37 = var1;
                        var37.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
                        return;
                     }
                  }

                  MioContract1155 var7 = (MioContract1155)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ClientPlayerEntity var38 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var61 = ((Entity)var38).getX();
                  ClientPlayerEntity var39 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var63 = ((Entity)var39).getY();
                  ClientPlayerEntity var40 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var10002 = ((Entity)var40).getZ();
                  ClientPlayerEntity var41 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  float var10003 = ((Entity)var41).getYaw();
                  ClientPlayerEntity var42 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  float var10004 = ((Entity)var42).getPitch();
                  ClientPlayerEntity var43 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  boolean var52 = ((Entity)var43).isOnGround();
                  float var51 = var10004;
                  float var50 = var10003;
                  double var48 = var10002;
                  double var46 = var63;
                  double var44 = var61;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var44, var46, var48, var50, var51, var52
                  );
                  ClientPlayerEntity var53 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  float var64 = ((Entity)var53).getYaw();
                  ClientPlayerEntity var54 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  float var57 = ((Entity)var54).getPitch();
                  float var56 = var64;
                  MioContract1155 var55 = var7;
                  var55.mio$updateServer(var56, var57);
               }

               return;
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1363 var1) {
      MioContract0829 var3 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (!var3.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
         MioType1363 var4 = var1;
         double var10002 = var4.m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms();
         MioType1363 var5 = var1;
         double var10003 = var5.m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb();
         MioType1363 var6 = var1;
         Vec3d var2 = new Vec3d(var10002, var10003, var6.m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj());
         int var7 = -1661869041;
         if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var7)) {
            int var9 = -1272949615;
            MioType0431 var8 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
            MioType0557 var10000 = var8.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(var9);
            int var13 = -1642444778;
            long var11 = 750L;
            MioType0557 var10 = var10000;
            if (var10.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var11, var13)) {
               MioType0042 var14 = this.m$$ccnAAVVeupVJVbQ7Xqq3NVJOrfWwnzYx0pxmTbTwJdlON0tWKEOQqBzTCY3ecxXh5DQZGqgpo6EQxN5biGai4y1RefeYu142R;
               Boolean var15 = (Boolean)var14.getValue();
               if (var15) {
                  Vec3d var17 = var2;
                  ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var18 = ((Entity)var16).squaredDistanceTo(var17);
                  double var32 = Math.sqrt(var18);
                  long var20 = 4618441417868443648L;
                  if (!(var32 > 6.0)) {
                     int var23 = -1036018400;
                     MioType0557 var22 = this.m$$4xrDYqXafanuLOIGtnEZlee6AbLj7yKtdVcL0RjSpgAdtvHSwUlTzTr4VQvx0BeAmJmE74dg3HxinI6ZFO8XbIAJZQjVRuzdH;
                     var22.reset(var23);
                     MioType1363 var24 = var1;
                     double var10001 = var24.m$$pGZzznvH1gjv1fWYjqO83OlFPBbenMPyGGZz83CvmdMG86tXQgJ2A5xcR1sT8sBaVSxt8rtIEdcUerIUV4aNBeAnuZKV2IzT8();
                     MioType1363 var25 = var1;
                     double var28 = var25.m$$Y6Y9CG66bT1B63fmJemmHSplJJKaoh9Xlga4JM0qJOblprkVRKmZptoQITtHbavJQRzcqwESiPcTHRV0j4CU53uC3zxB54EzA();
                     double var26 = var10001;
                     float var33 = (float)Math.hypot(var26, var28);
                     MioType0042 var30 = this.m$$NYKK2J2YtxtZRufBD6nNeLgkJOooNbEhHtEW1rTOWPpraMallUN45kScb92JacAvIpE5qonvVOnrBu6r3Ga9JVEQMdH8WlGbV;
                     Float var31 = (Float)var30.getValue();
                     this.m$$5g5FXxEBtoLdqHs4ksh193hUkOxtEriBDytZABvNHZ1zBsuqM3Du1vpDpVqSDq0NJ9KvjzBcgxSgkCWJDNNiSr3RKAxSSqKc3 = var33 * var31;
                     return;
                  }
               }
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      MioType0042 var2 = this.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
      if (var2.getValue() != SprintModule.MioEnum0218.INSTANT) {
         MioType0516 var4 = var1;
         SprintModule var3 = this;
         var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0515 var1) {
      MioType0042 var2 = this.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
      if (var2.getValue() == SprintModule.MioEnum0218.INSTANT) {
         MioType0515 var4 = var1;
         SprintModule var3 = this;
         var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0065 var1) {
      MioType0042 var3 = this.m$$AH9LljVrn05QYVVzQCjJRM0jQTDchzC6frpDQQV7qvign8Ukvl4OMOcfAYMIfI9o1ErrCOorqYEqJH06SpSmGbMSBc0wgtpZM;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4) {
         MioContract0829 var5 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
         if (!var5.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
            SprintModule var6 = this;
            if (!var6.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
               int var8 = -570132579;
               SprintModule var7 = this;
               if (!var7.m$$M0QZSBwqn8hNs7xcYaH7u5Nk1VJFPbg7wYwVkAJkYZKeU4iSX47KzBu9WVOD9SNZ2QC2SWVougB0uwyI9wDOjdLEYNIeAIkrp(var8)) {
                  int var10 = -1747033096;
                  SprintModule var9 = this;
                  if (!var9.m$$r8g8Mxvk5lQzsT9rM6zql8kk5gyDbeENxLVHik6SVz6dymSDOxOIdLCNUebYLqJdnG1P1eXZ90oOHn6qyXtwZ3ct2trnGrGkP(var10)) {
                     int var11 = -1661869041;
                     if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var11)) {
                        int var12 = -2002170807;
                        if (!MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var12)) {
                           Input var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
                           if (var13.hasForwardMovement()) {
                              return;
                           }

                           FlightModule var14 = (FlightModule)NativeBridge.module(FlightModule.class);
                           if (var14.isToggled()) {
                              return;
                           }

                           if (var1 instanceof MioType0515 var2) {
                              int var15 = 267477204;
                              float var17 = MioType0993.m$$GkrXQAJUNOh4WbrpColdAXYN22EqU4vSNzmVUeLXYYfg0KL7BejLlxWTN3bfOKlokpHk3EzQJKySC1CijaKh1oTL8LvA80WLF(
                                 var15
                              );
                              MioType0515 var16 = var2;
                              var16.setYaw(var17);
                           } else {
                              MioType0626 var10000 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                              float[] var10001 = new float[2];
                              int var18 = 267477204;
                              var10001[0] = MioType0993.m$$GkrXQAJUNOh4WbrpColdAXYN22EqU4vSNzmVUeLXYYfg0KL7BejLlxWTN3bfOKlokpHk3EzQJKySC1CijaKh1oTL8LvA80WLF(
                                 var18
                              );
                              ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              var10001[1] = ((Entity)var19).getPitch();
                              boolean var23 = true;
                              byte var22 = 0;
                              float[] var21 = var10001;
                              MioType0626 var20 = var10000;
                              var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21, var22, var23);
                              int var26 = 409899289;
                              byte var25 = 0;
                              MioType0626 var24 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                              var24.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var25, var26);
                           }

                           return;
                        }
                     }

                     return;
                  }
               }
            }

            return;
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0855 var1) {
      MioContract0829 var2 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (!var2.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
         SprintModule var3 = this;
         if (!var3.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            int var5 = -570132579;
            SprintModule var4 = this;
            if (!var4.m$$M0QZSBwqn8hNs7xcYaH7u5Nk1VJFPbg7wYwVkAJkYZKeU4iSX47KzBu9WVOD9SNZ2QC2SWVougB0uwyI9wDOjdLEYNIeAIkrp(var5)) {
               int var7 = -1747033096;
               SprintModule var6 = this;
               if (!var6.m$$r8g8Mxvk5lQzsT9rM6zql8kk5gyDbeENxLVHik6SVz6dymSDOxOIdLCNUebYLqJdnG1P1eXZ90oOHn6qyXtwZ3ct2trnGrGkP(var7)) {
                  int var8 = -1555323580;
                  if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var8)) {
                     MioType0042 var9 = this.m$$AH9LljVrn05QYVVzQCjJRM0jQTDchzC6frpDQQV7qvign8Ukvl4OMOcfAYMIfI9o1ErrCOorqYEqJH06SpSmGbMSBc0wgtpZM;
                     Boolean var10 = (Boolean)var9.getValue();
                     if (var10) {
                        int var12 = -1422068736;
                        SprintModule var11 = this;
                        if (var11.m$$J1ElKL7anv9gQwmiytGvwuJxfVkedVEXkRNX1dYjdjY6mY71UmJypfeamGJ721Z25sWrc7Nr8PlKf4X37eyNs6ZReJEVwBUfR(var12)
                           || m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.forwardSpeed <= 0.0F) {
                           int var15 = 1889549790;
                           boolean var14 = false;
                           SprintModule var13 = this;
                           var13.m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(var14, var15);
                           return;
                        }
                     }
                  }

                  int var17 = 1907715880;
                  SprintModule var16 = this;
                  boolean var10001 = var16.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var17);
                  int var20 = 1889549790;
                  boolean var19 = var10001;
                  SprintModule var18 = this;
                  var18.m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(var19, var20);
                  return;
               }
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 1000)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var1) {
      int var5 = -2002170807;
      if (MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var5)) {
         this.m$$uG9xlWb1kOffwXbMaSkBhyIIAUYgUZnK9O0Wz4CPJ1Y6TSs3M4Cl12OBt21Dao4ip0S9jMBB60Ad1GaSymg0gKe5CzDep69yu = true;
      } else {
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var6).isOnGround()) {
            this.m$$uG9xlWb1kOffwXbMaSkBhyIIAUYgUZnK9O0Wz4CPJ1Y6TSs3M4Cl12OBt21Dao4ip0S9jMBB60Ad1GaSymg0gKe5CzDep69yu = false;
         }
      }

      MioContract0829 var7 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (!var7.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
         SprintModule var8 = this;
         if (!var8.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            int var10 = -570132579;
            SprintModule var9 = this;
            if (!var9.m$$M0QZSBwqn8hNs7xcYaH7u5Nk1VJFPbg7wYwVkAJkYZKeU4iSX47KzBu9WVOD9SNZ2QC2SWVougB0uwyI9wDOjdLEYNIeAIkrp(var10)) {
               MioType0042 var11 = this.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
               if (var11.getValue() == SprintModule.MioEnum0218.INSTANT) {
                  int var12 = 1262329694;
                  if (!MioType0342.m$$EFqldQg2shL2M4Rne8cO9bL7gmrkQjRt3U6Fey3i9uI7UyEiE1ljnKCSifJAgmtPWm6kWuno7zpM4CcvYzwKoMQ4GbchQohNH(var12)) {
                     int var13 = -2002170807;
                     if (!MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var13)) {
                        ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        if (!((PlayerEntity)var14).getAbilities().flying) {
                           ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           if (!((Entity)var15).isTouchingWater()) {
                              ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              if (!((Entity)var16).isInLava()) {
                                 ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                                 if (!var17.isSneaking()) {
                                    ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                                    if (!((LivingEntity)var18).isInSwimmingPose()
                                       && !((FastFallModule)NativeBridge.module(FastFallModule.class)).m$$6hmCbQQ11R2x0j4NayjmIuSLb6vPWmol8zEP4UyCTwg5slqOp6MCnc4VLjesDXcyf063cUFZH86URykFNAaG5zvaZ2wKs4XWT
                                       )
                                     {
                                       LongJumpModule var19 = (LongJumpModule)NativeBridge.module(LongJumpModule.class);
                                       if (!var19.isToggled()) {
                                          SpeedModule var20 = (SpeedModule)NativeBridge.module(SpeedModule.class);
                                          if (var20.isToggled()) {
                                             return;
                                          }

                                          ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                                          if (!((Entity)var21).isOnGround()
                                             && this.m$$uG9xlWb1kOffwXbMaSkBhyIIAUYgUZnK9O0Wz4CPJ1Y6TSs3M4Cl12OBt21Dao4ip0S9jMBB60Ad1GaSymg0gKe5CzDep69yu) {
                                             return;
                                          }

                                          MioType0042 var22 = this.m$$Tl8RvB59pV0jxQVjaH5lg7mTbF4SmoHF5EDPt4KXdEZdc4UTyaojZ8JwcWu9yYj7ZQeob7hZDVkzwZkPJLwBWaUbgdcGs4i6U;
                                          Boolean var23 = (Boolean)var22.getValue();
                                          boolean var10000 = var23;
                                          int var25 = -389614214;
                                          boolean var24 = var10000;
                                          double var2 = MioType0993.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                                             var24, var25
                                          );
                                          MioType0042 var26 = this.m$$k8yDC9EMBh6emZGum5wusbPrd8I5qxVRqXQQTmelfMtZH3Y2G66L2uxz1mOw8pk3at6Vs6itagIueMGKZ03jC0GhkK4kdprAQ;
                                          Boolean var27 = (Boolean)var26.getValue();
                                          if (var27) {
                                             MioType0042 var28 = this.m$$zHrJ14ha83JhdClr29tlfmKkUkM61UxseABk8WPWs0rHGo2QygYzbPhlZr7NdRj0YRnEBbvIw0WvXKeJfmGr6DBx26jji8gT4;
                                             Float var29 = (Float)var28.getValue();
                                             var2 *= var29.floatValue();
                                          }

                                          int var31 = -1272949615;
                                          MioType0431 var30 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
                                          MioType0557 var65 = var30.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(
                                             var31
                                          );
                                          int var35 = -1642444778;
                                          long var33 = 500L;
                                          MioType0557 var32 = var65;
                                          if (var32.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                                             var33, var35
                                          )) {
                                             MioType1362 var36 = var1;
                                             double var10001 = var36.m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms();
                                             MioType1362 var37 = var1;
                                             double var40 = var37.m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj();
                                             double var38 = var10001;
                                             double var44 = Math.hypot(var38, var40);
                                             double var42 = var2;
                                             var2 = Math.max(var42, var44);
                                          }

                                          MioType0042 var46 = this.m$$Tl8RvB59pV0jxQVjaH5lg7mTbF4SmoHF5EDPt4KXdEZdc4UTyaojZ8JwcWu9yYj7ZQeob7hZDVkzwZkPJLwBWaUbgdcGs4i6U;
                                          Boolean var47 = (Boolean)var46.getValue();
                                          if (var47) {
                                             ClientWorld var66 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                                             BlockPos var49 = ((MioContract1823)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player)
                                                .mio$getVelocityAffectingPos();
                                             ClientWorld var48 = var66;
                                             BlockState var50 = ((World)var48).getBlockState(var49);
                                             Block var4 = ((AbstractBlockState)var50).getBlock();
                                             if (var4 == Blocks.SLIME_BLOCK) {
                                                NoSlowModule var67 = (NoSlowModule)NativeBridge.module(NoSlowModule.class);
                                                int var52 = 368641403;
                                                NoSlowModule var51 = var67;
                                                if (!var51.m$$REOaCJaISl2LYHuPC39dn8nV0oBdVXDEVpQDbrmksqH4NtPxtYdscZunSSFlqew5bDX5tYCvT9vwXd3MjBPkN4kzHXQBWn6l1(
                                                   var52
                                                )) {
                                                   long var53 = 4604480259023595110L;
                                                   var2 *= 0.7;
                                                }
                                             }

                                             Block var55 = var4;
                                             var2 *= var55.getVelocityMultiplier();
                                          }

                                          MioType0042 var56 = this.m$$ccnAAVVeupVJVbQ7Xqq3NVJOrfWwnzYx0pxmTbTwJdlON0tWKEOQqBzTCY3ecxXh5DQZGqgpo6EQxN5biGai4y1RefeYu142R;
                                          Boolean var57 = (Boolean)var56.getValue();
                                          if (var57) {
                                             int var61 = -1642444778;
                                             long var59 = 500L;
                                             MioType0557 var58 = this.m$$4xrDYqXafanuLOIGtnEZlee6AbLj7yKtdVcL0RjSpgAdtvHSwUlTzTr4VQvx0BeAmJmE74dg3HxinI6ZFO8XbIAJZQjVRuzdH;
                                             if (!var58.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                                                var59, var61
                                             )) {
                                                var2 += this.m$$5g5FXxEBtoLdqHs4ksh193hUkOxtEriBDytZABvNHZ1zBsuqM3Du1vpDpVqSDq0NJ9KvjzBcgxSgkCWJDNNiSr3RKAxSSqKc3;
                                             }
                                          }

                                          double var63 = var2;
                                          MioType1362 var62 = var1;
                                          MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                             var62, var63
                                          );
                                          return;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }

                  return;
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0638 var1) {
      MioContract0829 var2 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (!var2.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
         MioType0042 var3 = this.m$$t7yYdWPUX4eVAEypuudJhPuCRGGE2TO3I3ww5QyMYf2NxXt4qUVeqba1bM9PkhHLZCIJKCXYUlzLTPQmfpYq18ZNEpNZ7vIEQ;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            MioType0638 var5 = var1;
            if (var5.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
               ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               this.m$$YH0CDumecyNlECd7KO9lJq5IIZFI98o8jccaj5R1FXtWWjFOBX3FV0UMKLH4FYOEJhLlZGgoazu6s4hq9S8LAuHCgBZFJvwdz = ((Entity)var6).isSprinting();
               if (this.m$$YH0CDumecyNlECd7KO9lJq5IIZFI98o8jccaj5R1FXtWWjFOBX3FV0UMKLH4FYOEJhLlZGgoazu6s4hq9S8LAuHCgBZFJvwdz) {
                  byte var9 = 0;
                  Mode var8 = Mode.STOP_SPRINTING;
                  ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Entity)var7, var8, var9);
               }
            } else if (this.m$$YH0CDumecyNlECd7KO9lJq5IIZFI98o8jccaj5R1FXtWWjFOBX3FV0UMKLH4FYOEJhLlZGgoazu6s4hq9S8LAuHCgBZFJvwdz) {
               boolean var11 = true;
               ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ((LivingEntity)var10).setSprinting(var11);
               byte var14 = 0;
               Mode var13 = Mode.START_SPRINTING;
               ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Entity)var12, var13, var14);
            }
         }
      }
   }

   public boolean m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(int var1) {
      int var3 = (int)(-562707726L ^ var1 >>> 8);
      SprintModule var2 = this;
      if (var2.m$$M0QZSBwqn8hNs7xcYaH7u5Nk1VJFPbg7wYwVkAJkYZKeU4iSX47KzBu9WVOD9SNZ2QC2SWVougB0uwyI9wDOjdLEYNIeAIkrp(var3)) {
         return false;
      }

      MioType0042 var4 = this.m$$AH9LljVrn05QYVVzQCjJRM0jQTDchzC6frpDQQV7qvign8Ukvl4OMOcfAYMIfI9o1ErrCOorqYEqJH06SpSmGbMSBc0wgtpZM;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         int var6 = (-1708066835 + (~var1 & protectionSeed) ^ var1 >>> 3) - 161241484;
         if (MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var6)) {
            return false;
         }
      }

      int var7 = (1487750348 + (~var1 & protectionSeed) ^ var1 >>> 3) - 161241484;
      if (!MioType0342.m$$EFqldQg2shL2M4Rne8cO9bL7gmrkQjRt3U6Fey3i9uI7UyEiE1ljnKCSifJAgmtPWm6kWuno7zpM4CcvYzwKoMQ4GbchQohNH(var7)) {
         int var9 = (-282787880 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         SprintModule var8 = this;
         if (!var8.m$$83WsRr080HXW02u93gAl6JHV1QLveBMkAgfuqTwjBUWPl0barZdAYof3qdcFz08jGtXlN1gmQKE52TK0X17wIOynunNf69Eyo(var9)) {
            int var11 = (-1746968072 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
            SprintModule var10 = this;
            if (!var10.m$$r8g8Mxvk5lQzsT9rM6zql8kk5gyDbeENxLVHik6SVz6dymSDOxOIdLCNUebYLqJdnG1P1eXZ90oOHn6qyXtwZ3ct2trnGrGkP(var11)) {
               if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.horizontalCollision
                  && !m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.collidedSoftly) {
                  return false;
               }

               int var13 = ((636442104 + (protectionSeed ^ var1) ^ 33) >>> 10 | (636442104 + (protectionSeed ^ var1) ^ 33) << 22) - (var1 << 18) ^ 1230;
               SprintModule var12 = this;
               if (var12.m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw(var13)) {
                  return true;
               }

               FastWebModule var10000 = (FastWebModule)NativeBridge.module(FastWebModule.class);
               int var15 = (
                     (((1286752186 ^ protectionSeed + var1) >>> 7 | (1286752186 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                        | (((1286752186 ^ protectionSeed + var1) >>> 7 | (1286752186 ^ protectionSeed + var1) << 25) ^ var1) << 29
                  )
                  ^ protectionSeed;
               FastWebModule var14 = var10000;
               if (var14.m$$S8enavFDIWJzBTKD5eU9wQjr5COD968C9kq3WTh6wiis4MKjYqHPrmHMjh9ilNgdH6IdYGqT6hDmmucjOzCwVuNs6tiwdMnPk(var15)) {
                  int var17 = ((1902179466 + (protectionSeed ^ var1) ^ 37) >>> 10 | (1902179466 + (protectionSeed ^ var1) ^ 37) << 22) - (var1 << 18) ^ 76;
                  ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                     (PlayerEntity)var16, var17
                  )) {
                     int var19 = ((1719497027 + var1 >>> 15 | 1719497027 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
                     MioType1463 var18 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
                     if (var18.m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO(var19)
                        < ((-786501096 + var1 >>> 5 | -786501096 + var1 << 27) ^ var1 >>> 8) - protectionSeed) {
                        return false;
                     }

                     PlayerInput var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
                     if (var20.jump()) {
                        return false;
                     }
                  }
               }

               Input var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
               Vec2f var22 = var21.getMovementInput();
               return var22.lengthSquared() > 0.0F;
            }
         }
      }

      return false;
   }

   private boolean m$$M0QZSBwqn8hNs7xcYaH7u5Nk1VJFPbg7wYwVkAJkYZKeU4iSX47KzBu9WVOD9SNZ2QC2SWVougB0uwyI9wDOjdLEYNIeAIkrp(int var1) {
      MioType1739 var10000 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
      int var2 = ((-1819924083 + (protectionSeed - var1) >>> 6 | -1819924083 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var4 = Integer.reverseBytes(var2) ^ protectionSeed;
      MioType1739 var3 = var10000;
      if (var3.m$$76t3hTU6pBcpmvxOTDKoYuEioZtINmXqOdNh0rJU6tcr71qqiWTpOKJuhh8tN35CvNbYVkTV1t4pavthVslRjwHvWH2LTp2jm(var4)) {
         return true;
      }

      NoSlowModule var18 = (NoSlowModule)NativeBridge.module(NoSlowModule.class);
      int var6 = (((447134553 ^ var1 + 18) + 19 >>> 19 | (447134553 ^ var1 + 18) + 19 << 13) ^ protectionSeed) - 18;
      NoSlowModule var5 = var18;
      if (var5.m$$XZRqzRCqlOPUwtF5Zb9grSGikLVMyr8TYJf0CTQznU8WgAQeP5AYafUTE5duv8Mwdd3OLbTvST91EtoS6MkfFXrSkCQYi8SgT(var6)) {
         return true;
      }

      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (var7.isSneaking()) {
         return true;
      }

      MioContract0829 var8 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
      if (var8.m$$AfYItpiBfiprGUmAttdm5qIAHyaMTzpkeXtqqheCkkz8dQOoOCJnlbufG80RzaIU5WaCUyiP6T6xU5T2GC1TVGUqmVeGgISap()) {
         MioContract0829 var9 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
         if (var9.m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA()) {
            return true;
         }
      }

      ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((PlayerEntity)var10)) {
         MioType0042 var11 = this.m$$KiCWEItnBru6CsNioIjBRweJ7IO9J5y5bFKnkWB81xgWILQ3LqxttT5JpqH4bfLMJf2MOSMXQcPsWIrRim4gyYPFkQmdB132v;
         Boolean var12 = (Boolean)var11.getValue();
         if (var12) {
            return true;
         }
      }

      ElytraFlyModule var13 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
      if (var13.isToggled()) {
         MioType0042 var14 = ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
         if (var14.getValue() == ElytraFlyModule.MioEnum0824.BOUNCE) {
            ElytraFlyModule var19 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
            int var15 = ((-73593814 + (protectionSeed - var1) >>> 6 | -73593814 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
            int var17 = Integer.reverseBytes(var15) ^ protectionSeed;
            ElytraFlyModule var16 = var19;
            if (var16.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var17)) {
               return true;
            }
         }
      }

      return false;
   }

   public void m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(boolean var1, int var2) {
      try {
         boolean var5 = var1;
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((LivingEntity)var4).setSprinting(var5);
      } catch (Exception var6) {
      }
   }

   private boolean m$$83WsRr080HXW02u93gAl6JHV1QLveBMkAgfuqTwjBUWPl0barZdAYof3qdcFz08jGtXlN1gmQKE52TK0X17wIOynunNf69Eyo(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((Entity)var2).isOnGround()) {
         return false;
      }

      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var4 = ((Entity)var3).getEyePos();
      BlockPos var6 = BlockPos.ofFloored((Position)var4);
      ClientWorld var5 = var10000;
      if (((WorldView)var5).isWater(var6)) {
         return false;
      }

      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var20 = ((Entity)var7).getBoundingBox();
      long var8 = -4631501856787818086L;
      double var15 = 0.0;
      double var13 = -0.1;
      double var11 = 0.0;
      Box var10 = var20;
      Box var17 = var10.stretch(var11, var13, var15);
      Stream var21 = BlockPos.stream(var17);
      Predicate<BlockPos> lambdaLocal19 = var0 -> {
         BlockPos var2x = var0;
         ClientWorld var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         return ((WorldView)var1x).isWater(var2x);
      };
      Stream var18 = var21;
      return var18.anyMatch(lambdaLocal19);
   }

   private float m$$pDz70aA0kFNc6cNrDqT5geelEL0deluKycerPdQjryoOQPNFxW6MHeHclhqNxWGtF0nVO9ycxiKfpJMZyPaHOLYLt0Bfhx87O(int var1) {
      int var4 = (1377508919 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      MioType1463 var3 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
      float[] var2 = var3.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q(var4);
      float var10000 = var2[0];
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var7 = ((Entity)var5).getYaw();
      float var6 = var10000;
      var10000 = MathHelper.angleBetween(var6, var7);
      float var10001 = var2[1];
      ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var9 = var10001 - ((Entity)var8).getPitch();
      return var10000 + Math.abs(var9);
   }

   private boolean m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(Hand var1, int var2) {
      Hand var4 = var1;
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var10000 = ((LivingEntity)var3).getStackInHand(var4);
      ComponentType var6 = DataComponentTypes.FOOD;
      ItemStack var5 = var10000;
      return ((ComponentHolder)var5).contains(var6);
   }

   public boolean m$$r8g8Mxvk5lQzsT9rM6zql8kk5gyDbeENxLVHik6SVz6dymSDOxOIdLCNUebYLqJdnG1P1eXZ90oOHn6qyXtwZ3ct2trnGrGkP(int var1) {
      int var4 = ((-1646040391 + var1 >>> 5 | -1646040391 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      MioType1739 var3 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
      if (var3.m$$76t3hTU6pBcpmvxOTDKoYuEioZtINmXqOdNh0rJU6tcr71qqiWTpOKJuhh8tN35CvNbYVkTV1t4pavthVslRjwHvWH2LTp2jm(var4)) {
         return false;
      }

      AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
      int var5 = ((-570920502 + (protectionSeed - var1) >>> 6 | -570920502 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var7 = Integer.reverseBytes(var5) ^ protectionSeed;
      AntiCheatModule var6 = var10000;
      if (var6.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var7)
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler
            != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler) {
         return true;
      }

      int var8 = 170776724;
      int var10001 = (Integer.reverseBytes(var8) ^ var1 - 37) + 43 << 16;
      int var9 = 170776724;
      int var10 = (var10001 | (Integer.reverseBytes(var9) ^ var1 - 37) + 43 >>> 16) ^ 40310412;
      int var12 = Integer.reverse(var10) - 37;
      SprintModule var11 = this;
      if (var11.m$$lnM86yjOF8NwJdRW08txHwVCpPGWoMglQpCAqccpYAooKxZrQiMiYPyndOQ5N7nFIDb6fBLq5SZ5A1hlyR04j9eOhgJPpUDpq(var12)) {
         int var13 = (1641964826 ^ var1 >>> 4) - -161241488 ^ protectionSeed & var1;
         if (MioType0340.m$$aBCyK51FEvgY0kQkc1QfhIf8lO3kStEx0yxyt1GQYvEUhCi9532JEzoKjmKdEtH8PBJhz6ziDXQERoTbUHuNGGtxoXny3BxAi(var13)) {
            return true;
         }
      }

      if (this.m$$uG9xlWb1kOffwXbMaSkBhyIIAUYgUZnK9O0Wz4CPJ1Y6TSs3M4Cl12OBt21Dao4ip0S9jMBB60Ad1GaSymg0gKe5CzDep69yu) {
         return true;
      }

      boolean var22;
label47: {
         int var15 = (-974772601 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         MioType0626 var14 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
         if (var14.m$$XK9f9BdtH4CmzWSxTSkhOIbDJ88vvKlHLCKcXuINVUUe9lREvqAx4GYzxAhjuGOtBKkhsCIWqIaigXvs81MeZsYRSvRoG2a0i(var15) != null) {
            int var17 = ((315315590 + var1 >>> 15 | 315315590 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            MioType0626 var16 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            if (!var16.m$$jFYVDukYnIfljWaxB9WISzrT3K8NEggkpSAw4sOUUeBL2DGHHW91ltdDFGQfLsZ5bjRXMLdAmpWs9BaWVdcpHwbM3hj93AcMF(var17)) {
               var22 = true;
               break label47;
            }
         }

         var22 = false;
      }

      boolean var2 = var22;
      MioType0042 var18 = this.m$$AH9LljVrn05QYVVzQCjJRM0jQTDchzC6frpDQQV7qvign8Ukvl4OMOcfAYMIfI9o1ErrCOorqYEqJH06SpSmGbMSBc0wgtpZM;
      Boolean var19 = (Boolean)var18.getValue();
      if (var19) {
         MioType0042 var20 = this.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
         if (var20.getValue() == SprintModule.MioEnum0218.RAGE && var2) {
            return true;
         }
      }

      MioType0042 var21 = this.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
      return var21.getValue() == SprintModule.MioEnum0218.LEGIT;
   }

   public boolean m$$lnM86yjOF8NwJdRW08txHwVCpPGWoMglQpCAqccpYAooKxZrQiMiYPyndOQ5N7nFIDb6fBLq5SZ5A1hlyR04j9eOhgJPpUDpq(int var1) {
      int var3 = (-173195838 + (~var1 & protectionSeed) ^ var1 >>> 3) - 161241484;
      MioType0042 var2 = this.m$$Q1glCeCSZJlBz2qjMVLi8OnBBClGSyL3EHSXklRdVf6oRh1yt6ASmHFK1fMBOeAagzL3MN8GxeT0a2w3HAs1M6eZido61oYm7;
      if (var2.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var3)) {
         MioType0042 var4 = this.m$$Q1glCeCSZJlBz2qjMVLi8OnBBClGSyL3EHSXklRdVf6oRh1yt6ASmHFK1fMBOeAagzL3MN8GxeT0a2w3HAs1M6eZido61oYm7;
         Boolean var5 = (Boolean)var4.getValue();
         if (!var5) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$BoQfvwMIlL37h60wewGjBICwx2gOPqUHoJt8erlPcmb3KaNLEDx8AEVtcxIppge9YGykXDD6m6ywTWjLTZ8Q22mzbzwMMEUcw(int var1) {
      Vec2f var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.movementVector;
      Vec2f var3 = ((MioContract1816)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player)
         .mio$applyMovementSpeedFactors(var2);
      Vec2f var4 = var2;
      float var10000 = var4.length();
      Vec2f var5 = var3;
      float var6 = var10000 - var5.lengthSquared();
      double var9 = Math.abs(var6);
      long var7 = 4587366580439587226L;
      return var9 > 0.05;
   }

   private boolean m$$J1ElKL7anv9gQwmiytGvwuJxfVkedVEXkRNX1dYjdjY6mY71UmJypfeamGJ721Z25sWrc7Nr8PlKf4X37eyNs6ZReJEVwBUfR(int var1) {
      Vec2f var2;
      boolean var10000;
      label13: {
         var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.movementVector;
         if (this.m$$49UIx6HbHRatZsktRfGnom8KxE8qjAZOP5JKOIlBGhwVJcOC3VWHC3YXtJO61rbo5qRwKS0d251mJZ4Lk5n92JYYW1xkWrW55 != null) {
            Vec2f var5 = this.m$$49UIx6HbHRatZsktRfGnom8KxE8qjAZOP5JKOIlBGhwVJcOC3VWHC3YXtJO61rbo5qRwKS0d251mJZ4Lk5n92JYYW1xkWrW55;
            Vec2f var4 = var2;
            if (var4.equals(var5)) {
               var10000 = false;
               break label13;
            }
         }

         var10000 = true;
      }

      boolean var3 = var10000;
      this.m$$49UIx6HbHRatZsktRfGnom8KxE8qjAZOP5JKOIlBGhwVJcOC3VWHC3YXtJO61rbo5qRwKS0d251mJZ4Lk5n92JYYW1xkWrW55 = var2;
      return var3;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{"k*&R\u0096z", "a\u00a1g#\u00beT\u0007P\u009c[\u00aa\u00df\u00c2\u0018\u00ec'\u0004\u00c1\u00e3\u0019\u00e4\u00ec"};
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -5644697367021775061L,
         6702942911956867764L,
         2340290514176876628L,
         8652225128889504733L,
         -2528189359716766030L,
         669050921981201299L,
         742967816883177500L,
         498117403977904074L,
         -3912752238016873908L,
         5155159949983688696L,
         -584307764468434474L,
         6687887641855826197L,
         -4665826051450607261L,
         -1385565314922405148L,
         7710240500069224160L,
         -444488775020035969L,
         6507202796883107817L,
         -1253806580293990926L,
         -4698335885277277232L,
         -3079209512997419857L,
         7263341049034673417L,
         -4317190067135377053L,
         6907866293328441351L,
         3236256263697955383L,
         -5418654854481268231L,
         2045270809982524225L,
         7322998221334905331L,
         -8072116272034333738L,
         -415349546927665342L,
         -3891839957817351950L,
         8210364160649041970L,
         -637078495203253065L,
         -5790299201609065579L,
         -2239931353330662960L,
         -4046540500867148876L,
         -7367831470660705149L,
         6000073364728641227L,
         1084019820100230707L,
         -1235168599445695978L,
         -4380339870009978885L,
         -7550622011747360456L,
         -7370253509172301113L,
         362785680663086011L,
         -3769588924416370605L,
         8778194524146469097L,
         -6916103472595808393L,
         422050169308402139L,
         -491561066941543284L,
         1552093829348173729L,
         -9161877667428144509L,
         -6968717097265871246L,
         8310427605236880864L,
         2058665321018320493L,
         245807296146184152L,
         382178073178821882L,
         -4320776198025130550L,
         -4359154250205082243L,
         -6237816333661635016L,
         3870658573599552460L,
         274851880594305509L,
         2621992299305533907L,
         -1750475459929112588L,
         -2435863916170835475L,
         -2239731312975800541L,
         35058977320843836L,
         -7144997147965761872L,
         -6005136281470288372L,
         -7938640126766706584L,
         5995242945421757548L,
         -1642342512783749504L,
         5116884475499982846L,
         8575230345857977969L,
         -3390611667052206127L,
         3798802583212234122L,
         -4937436367981303532L,
         6638476661836463794L,
         990216611654375105L,
         -3655685520187723118L,
         -6201852833327278708L,
         7215359240086910406L,
         1926208529877428679L,
         -7943804560249651494L,
         -5169801920042505109L,
         -4674516737675073305L,
         -6579680581443901067L,
         8588542268459969538L,
         -6276405901954918870L,
         -3099038699222769401L,
         8456184173461840543L,
         -5334799431798113167L,
         18070274313689796L,
         2133581907967488956L,
         4898024238227547135L,
         7163380069059726282L,
         -4331528790431186721L,
         -8104309623384522982L,
         -4621505407907080885L,
         -6365001219852270398L,
         -3787685534135703499L,
         568039382924748462L,
         6828811190767492305L,
         931665405184160132L,
         3914221204440941724L,
         -3989104489648546048L,
         1939073529304063331L,
         -697921714429533893L,
         -5757745466080763854L,
         -3289095493784680214L,
         -6636200378030577443L,
         -7906898714000183236L,
         -5496280992980348920L,
         -7519972700696941405L,
         -5047617417671031519L,
         6106472939004667954L,
         -181257542519652053L,
         -1275668006647613866L,
         4315102540095706601L,
         -3066977096440165884L,
         6962573059064186962L,
         -6291275106552320023L,
         6156483114927115122L,
         -1405532975294444677L,
         -8711328861344687545L,
         -4737731737932760010L,
         5661473489580570011L,
         8636988901234858050L,
         -8780890945922780257L,
         -5009733046679384114L,
         -3509253500531033902L,
         3473984849901702176L,
         -5681647332602617059L,
         -2527526243376045697L
      };
      g = var2;
      Integer[] var3 = new Integer[132];
      h = var3;
      long[] var4 = new long[]{
         8652219353621040887L,
         8478149906035410098L,
         1114808821691764546L,
         6756358479414585383L,
         831272190733480826L,
         9163127570630624630L,
         2048003701500771437L,
         8190204925097155311L,
         3603574118795768919L,
         7963722629789757200L,
         7821183418377999219L,
         7368966796242533118L,
         -2017689321130282917L,
         5672878045479800157L,
         8372582521409397029L,
         7431242701262150649L,
         5408844023010545260L,
         -8229216462364752001L,
         252591544260268682L,
         2367688794338258096L,
         3545015621765271204L,
         3152289774525273068L,
         3977176276661819454L,
         -5468668696848457392L,
         4870378780854516963L
      };
      i = var4;
      Long[] var5 = new Long[25];
      j = var5;
      Object[] var6 = new Object[]{
         "0\u001bf\"\b$0\u001bq~\u0004+*Pq`\u0004>-!%8S",
         boolean.class,
         "F\u0002q\\9BM\r`\u0013UAC\u000fb\\y",
         "\u0007uT\u0014qe\t|\u0013\u001cv~D}^][F>V\u000bM ]\bZ\u0012\f+i\"@8)@L\u001bV\u0003Kj\\]`\u001d2R;\fE\u0002.Vf\u0013!\u0017\u0015L_;S=5tS0hN\u001ak:\fi\u0003/|A<F\u000e\n+M\u0013e<3Q}\u001ct\u0011)Oy$Z\u001e\u001dkC&q\u000eJ@f\u000fE\u0002I)",
         "22ow\u0001:22x+\r5(yx5\r /\b*oYd",
         "\u0004Pz5&A\nY==!ZGXp|6j\r\r:>)\u00191\u0003a\u000f!f-~\u0019\u001e!g\u0011C\u0000hz{Qc7i&B<td:\tM\u0019T\u001e\u001c+W(y\u001d\u0019\fZ]\u007f!?=L\u000b\u0000'\u0014\u000et[O50\u0000F=C\u0013\n\u001eV\b]\u00060yF\u0003Vm\u001a\u0019\u001b\u000by\u0007\u0013?@\b\r\u00026\u000b",
         int.class,
         "A\u000f3\u0011\u00013O\u0006t\u0019\u0006(\u0002\u00079X;/]3x9!6C\u0007VL2\b\u007f'qDYi\u0019'/\bQ\u0006O\u0012)\u00059\u000f^-~N\u000elH/J;;\u0006O\u001b|6\u001a5c\u0007dJ$/vY[6\u0005.\\\u000fGHP*@\u000e,\u00041+\u00152%\n]\u0019c\u000fJJ\\\u0019\u001b>K\u0005%leZ(40",
         "\u00012\u00039e;\u000f;D1b B:\tpu\u0004\u001f\u000eL=8\u0004\"\u001ek.X\u0013 gYfm`\u00008L9o\u0006 \u0006o#m7<\u001dwa@\u0001Y\u0015u=\\\u001e)\u0003\u001alz\u0003/gd!v\u0015 \u0001X\u0004u'[\u0016k\u001cg\u00194\u0016O#x\u0001\b-]\u001bt\u0001\t6A\u00135\u001a;nF,]\u000e\u0018/u\u001fO",
         "\u001a\u0017k(R\u0001\u0014\u001e, U\u001aY\u001faaz>DC\u0007\u0003S\f%J\u000b\u0000\u000b\r\u0019%<-U]\u0002K1\tl\r;\u001e'\u0017_\u0002B\u001a\u000esA \u0019\u001e!=\u000f:4\u001d'7\u000eX<\u001d=!U\u0005??\u000b\u0017U\u001bOG4\"q[\u00149r\u0015\u000e^\u0006!r\u000fx\u001eO3*\u0004i\u001d/\u0006(\u0006^Z@\u001e}\u0013c",
         "]@v\u001f-_SI1\u0017*D\u001eH|V\u0010\u0004ckh\u0014|Ftt?\u000b\u0007\b\u0003\u00101B*\u007fYN>\u0002*ih]\u0001#\u0014R\u0004U\u0014D\u0013ZXI\f\u0016\u0015iVd\u001f\u0018\u0005H\bC\u0019\u0013.\u0003yr(<\tYcRoE|\u0007{A\t\u001d#]Bh2\u0011*gfW\r\u001c-weu\u0013\u0016}@u\u0010( -",
         "VI_G\u0007\u001eX@\u0018O\u0000\u0005\u0015AU\u000e^&uv\u0005p]\u0010~FH]]H\t\u001e\u0019A\"\u000bQ\\%d8\u001e\bi9m&\u0001IK\u0002d\u001d\u0018Ba=I\u0007<a\\\u001a_4\u001f\u0003DAYZ\u0019\u007f@C{\u000f$Ox7\u001e/\u001atO\u0015Z(Ca\u007f)o6!rtHl':t\u0014GM\u001f\tVC\u0016c\n",
         "7\u0014\u001cK_c<\u001b\r\u0004>m7\u0010\t^",
         "3\u0006'r\u0007Y8\t6=`[-\u00026v[",
         "|p)tV\u0017ryn|Q\f?x#=NHdRJ@W\b]L]}\n-@YW]}\tVY~k|5SEi-R\bAoiWi\u001e zO^Y* #bze\u000bB-h.\f-X]dwk:WWw+]\u0013c'u}e\u0010%M\u007fCw\u0013'ReNL\u0013Hmw+W\u001d&`sQn",
         "\u0015X",
         "\u0011%kP\u00176\u001a*z\u001ft;\u000f,",
         float.class,
         "7K5\u00121\b7K\"N=\u0007-\u0000\"P=\u0012*qr\toS",
         "\u0002\u00129\u0005d\b\f\u001b~\rc\u0013A\u001a3L:P]Cf>tP>\u000efQI\u0013&\u001fF8a\u0016 \"U\u0012w\u001d-Ap.|%\u0003!p_55[4\u007fZZ+\\\u0007!/A$X/u]O\u000f.?Q\u000e^S_Dt\u001f^>\u00155&0x1\u00188\"0G2>@%\u0004D\u00169\u0018$>5W.;f/l",
         "\u0002k$\f\u0007]\fbc\u0004\u0000FAc.E_\u007f9|9\u0004$h\bV~,8X\u000e6^#>\u0004\ffH8\u001cJ,9KX+H*j\\\u0012\u0003^\u001a[_$\bT]:OQ\u0000C\u0003?i\u0012\u0002\u0005\u001e:^-[p\u001dC=\t\u001ce&?n\u0018)F#KZ\u0013\u0017u8Bx3\u0003VYjg$\u0001Z+6rV\u0007",
         void.class,
         "y\u0016\u0003\u000e7jw\u001fD\u00060q:\u001e\tG-jC\u0012Z\u0006==%\u001b[4\b2z#y\u0017+DVCI\u001a)I,\u0001^\u00152`};\u001c\u001376X1z\u0001\u0017k%JKPoO}\u0000}\"\tiG\nw\u0010.Wz\u0011`\u00043dMB\u001e[\u00062\"=kR\u00064M\u0002x/$w|>X\u0017+Q \u0011\u001f\u0005f",
         "\u001dE\u0001@\u0007\u0006\u001dE\u0016\u001c\u000b\t\u0007\u000e\u0016\u0002\u000b\u001c\u0000\u007fG[SY",
         "f8a.(\u0011h1&&/\n%0kg\f(r\u0015\"\u001b54S.:\t7\u001ag5\u0000\u000b\u00169_\u0015'\u0000s\u001del\u001b\u000b#=H\u00169\u0011\u00046so\u001539\u0006\u007f8\u0019\"\t\u0013b\u001f'09\u001c;\u0011\u0015t\u0002NDiz\f*=A\r\r\u0000\u000fNC/&4\r\nY<\u0007;/\u0013e\b\u0017\u00040'q\u0011\u001a\u00139",
         "7&7Kl{9/pCk`t.=\u0002Ps3qIpbB\r&T\u0011L,\u001fvaWT}ntqSp`\"wVpOV-;*UG_<-PaVF33Z\u0014@Q3\u0017AHUU \u0010oN\\gk\u001baPt~i4Adpn\u001f\u0015*Gf% \boPLm,7.o6w\u0013\u0012LM0",
         "\u0011!\nE\u0016x\u001f(MM\u0011cR)\u0000\f%O4\u0017q[\r\"0\bV\u001e%{-\u0016J\u001f*S&\u0005R\u001b\t\u007f&=e[OP6p`Q8t\u001a3cQ\u001bG\t\b\u001cr.M&\n\u001cnLAD\rt\u001bLU\u00062\u001dC<O;\u0010uKMM\u000e\n|A\u001cg\u0005\u001ecL\u001b`14EY\u0015g2\u0002HE&",
         "\u0010\"\u0019r\u0006*\u0010\"\u000e.\n%\ni\u000e0\n0\r\u0018\\nRt",
         "+GvAJY+Ga\u001dFV1\fa\u0003FC6}0W\u0013\baAn\u000eTC\u001a\u0010:[\u001e",
         "+-dD\u0000=+-s\u0018\f21fs\u0006\f'6\u0017&YU",
         "aBA,P\u0007aBVp\\\b{\tVn\\\u001d|x\u00071\u000eV",
         "Y\u001a~3\u0010AG\u0012d|M@A\u001ei?\u0010gG\tm3S",
         "edmCX#{lw\f\u0010#afoK\u00198!UiG\u0012?ldoG",
         "#?#SQT#?4\u000f][9t4\u0011]N>\u0005eN\u0004",
         double.class,
         "6\u001d;&h&6\u001d,zd),V,dd<+'}<6",
         "X]CHeCX]T\u0014iLB\u0016T\niYEg\u0005U?\u001e",
         "M$fYI3F+w\u0016#0R'|]",
         long.class,
         ",] \u001bs'\"Tg\u0013t<oU*Ru\fwv<\u0000J!\u000e\n^\u0011Q\u001d;Um9i\u001e%ZTF_p#~[EK\u001cyhI\u0017q%;QF/^\u0003\u000fIAC^\u0003\u000fB9\u0012~\u007fp\nL#\",\r|a\u0017`\u001f\u0007qbOjy;Md\u0012H\u0007\rBL n \f_;,^\u001cxK]\u0003L",
         ":8MJ~Z41\nByAy0G\u0003Z\u0000-\u001b+p'g\u0000\u0012\u0014ASy9hZNXr\u0018i!~o`\u0014j\rCX\u0006/h\u0013@sRn0'oZq?>!VG\u0007\u001f3\u0010VmS2\bWO \u007f\u0015*4A\u007fod<,\u0015Cvb>\u0002dRX\u001a('dY\f=3+Ka|\u0006\u00155LR",
         "YA\u0004\u0018u\u0001WHC\u0010r\u001a\u001aI\u000eQq'MVS\u0001{\u001cepL%*\bqweC~]|QZ$s\u0017Eul3m\u0003xB]\u0004M\n\u0002\u0010F=l\u0018dNS\u0012U]ZBF\u0004$(SJY\"{\u001f{\u0017}\u001dZ+eELGi'dQPF,,{cF\"%(VToC^,SOPEJ",
         ")M\u0017I\u000eQ\"B\u0006\u0006fQ,M\u0015",
         "{\\\rfR\\uUJnUG8T\u0007/qk[~qOo~wpG\\\u000fD`mVQa@\"hF\\\u0003bB^i|pFtIT:cEuJTR\tp~\u000beMMrpAdJHUWN\u0015=yqOpWy\b\u000bbszbZz]lvOy|R`benY\\]T^\rpR\u000b\u0011{u",
         "s|QTz3}u\u0016\\}(0t[\u001dI\u0014,)\u0018ny8fl\u001dz\\**PN\rB\u0017G+,Lt\u0019r-\u001dT#onUGiq1tW)SR$px.rW&(~\u0014XB\u0017L_*\u0001x(PS>\n_.p]\u0010^Y\u001bF_\u0006r{\u0018ms1Hk\u001ekV\u0010R[\u001fzPF\f@",
         "#\rvb$Y-\u00041j#B`\u0005|+\u000b^\u000b\u001f\u0014i\u0004{#\u000b== \u0003&^\n\u007f\u001by8PiF,z&#:e\ty/\u0011j?tt+_\tM\u001au!Z,7\u001bB ;;Y\u0000];;\u0012B>n >3{=x\u001f\u0006\u0000B5N~-\n~~tv\u00123I\u0018\u0007\u000b?lw\u0007\u0006}\u0011/x:",
         "\nKYt+c\nKN('l\u0010\u0000N6'y\u0017q\u001fnw",
         "G\u0007v\u0017_\u0018I\u000e1\u001fX\u0003\u0004\u000f|^\u0004>\u001c%7Ou3s6.\"X\u0004K2n<G8S\u00167?LEEPi\u0012\u0007'dR\f\u001f~\u0013p*0C\u0000\u001c\u001a\u000b\u0014=\u000f&y\u0012i\u000e\u0005\u0001l3\n/D\u0011\u001e64\u001dF=H\u00055CT\u0018\u0018R\u0010\n{C\u001aR*\u0002n6x\t;\u0016c\u001eFV!NQ",
         "z\u0006\r\"\u0002Sz\u0006\u001a~\u000e\\`M\u001a`\u000eIg<K9W\f",
         "/$\u0005KN|!-BCIgl,\u000f\u0002`U\u000b\rlA\u001ez\u0018,fsN[\u00161z\u0010\u0016}\u0007vF\u0016RT-\bM~se/&\u001e\u0016\u007fi\f&Z\\\u0017~\u0018#D@\u0015kz5JBNV%\tLRo$+xJ\u0015d\u007f\u001axxp}$wx@wLt\u001a$~So\":,\u001bQb *\u0011C\u007fE",
         "^K|/;^^Kks7QD\u0000km7DCq;8`\u0002",
         "H\b6,b6H\b!pn9RC!nn,U2s09g",
         "\u001eY/t\u000eV\u001eY8(\u0002Y\u0004\u001286\u0002L\u0003cmiU",
         "H3m\u0016YXH3zJUWRxzTUBU\t(\n\u0002\b",
         "9*v\u0003Xg9*a_Th#aaAT}$\u00105\u0019\u0001",
         "8;H>#f62\u000f6$}{3Bw,M\u001f3\"&\u0006Q?\u000e\u0011 \u0010N71S:$:e\u0016.\u0005-[1\u00144:\u001dC\u001c5\u0016\u0016=Nen31sf\u0003\r\u0017680\u0005\u000e\u0001\u0005rZ0iWd\u0005L\u0013\u0019\u000e\u0016(Gfm.%\r0\u0004\u0014\n\u001e\u000eke\n4\u001e|s&l\u0012#\u001e=,\t\f\u0002x",
         "Q9]\u001dY7Q9JAU8KrJ_U-L\u0003\u0018\u0004\rg",
         "pURy\u0002GpUE%\u000eHj\u001eE;\u000e]mo\u001fd\\\u001f",
         "Hz^;&hFs\u00193!s\u000brTr\u0017L\u001cyI\u0014+sm+3;5Pvg$\u0005$ojV\u0012\u0012\u0005?\u001di\u0006\u001d#Oi\\;5\u0017rlQ&\u0003\u001ab\u001cs\"\u00139vdgD\u0011\u0016}]^\u0018<:@jk2\u001d$oV\\9\u0001>NDv\u0017\u000e9t\u001d.=3\u0015t|M# \u001dhb-\u0011f&",
         "P\u001b\t\u0014\u0007EP\u001b\u001eH\u000bJJP\u001eV\u000b_M!L\n[\u0014\u000b",
         "X\u0001ZK*RV\b\u001dC-I\u001b\tP\u0002\u000bGe,\u001dR7|D\u000f3n:Ub\u000f\u001cN/Q\u0006\u0002Ge\u0001\tg4<\u0016\u0007t\u0007\b\u001dO+ur65NzZ^U@K\u0016Y]\u0014\u0015@vhO>E`3JX#\u0018h\u0005\rM\n\u0016o\tTC*9\u0010&MRS\ft2oG\r\u001e\u001e\u0010wb!\u0015_\u0011",
         "\u001e\u0018",
         "Da\u007faDMJh8iCV\u0007iu(y\u001a]C\u0000CAL\u0018McowP~E&jWE[oiebi\u001fShxevpu\u0018y~m^C\u001f_wpBEhFuNn~\u001dX~@\u0010s>>I[QV2u\u001eTzE9\u007fh\u001aGb)JhSKo\u0007nA\u0012zHbj}Lxu:Uy",
         " !71pL.(p9wWc)=xZf')hkS`\b/}\nvV\t!J/+q\u001bs\u007fk{a\t\u0000w\u001b^@(>Ai@Z9p\u007f\u001da[.2o\u001e@U\u0005\u0011T\u0006~I:7\\\u0011~ru\u000b+\u0019k\u0016>&@\u001dRy*&t&@D=wTdNt8qv\u000fPq;,a8o",
         "\u000bk+:P\u0006\u0005bl2W\u001dHc!sT.(Kg\u0001c-TKlb\u007f(\u0002F]`{\u001d*oR\u0011\u000f\u001a.tP'X[Wv3\u0015L]*wo\u0014\u0001%!D0\u0004sQ$mI5\u007f\u0011\u0007>2gX8\u0015HH:_&\u001e;41V]\"<v!R\r\u000b?@-\u007f\u0019V?v\u0011w\u001e\tINc~",
         "]t",
         "exNh nexY4,a\u007f3Y*,txB\bpu7",
         "f^T:iNf^CfeA|\u0015CxeT{d\u0011\"1\u0011",
         "f$7?L\u0005f$ c@\n|o }@\u001f{\u001eq#\u0015T",
         "]\u0015n_&#S\u001c)W!8\u001e\u001dd\u0016\n\u000fG5%^\u0004z\u007f\u001d\u0005\u0001#\u000b_\u0014\u0011T\u0001t\u00067$Y6\u001dBG7Fz\"R\u0003(d\u0006\t~\u0016&u\r\u0003rG5X\r\u0003h4'X.\u001fC\u0011\u0014u\u000e\u001bu\u0007)\n\u0002\u0005a\u0012+s\u0005{\u0002\u0017(dy\u0015D \n^(*\u0004%w\u007f\u0003)dI\u0005\u007f\u000e",
         "s\u0018$3Z!j\u000e&dduq\u0010\n6\u0018wwa*o\u0000#t\u0006p4\u0016b\u0017\u00184o^fh\u0018\u007fnd",
         ".a4X54 &f\u0015T*srb%\u000b#\u001f\u001ba\u001e0v\r\u0004 \u0016h\u0014;#1Z$/o\"\u0015]&\u0006\u001a9(^\u000b\u0010\u0012daYl\u0006!8%%4~'5>\u001c\u0013+d\u000fb-n\u0000&2:T\u000f/nb`.\u0015\u007f1\u0011e./q\u0004$e_,\u0006\u0018\u0013d-2p.\u0014e i\"\u0019&\u0014d&~'!k\r=6g.Z",
         "c_\u000f5T@mU\u0007+mEy@ .\u0011_C[$+\nMc<V+\u0016I#E[pR[\u001fW\u0004&V\u0014a^\u001b7\u000b$",
         "RJbWB~\u000fG8\b<}C\u0014\r9fa\u001db\u0016\u0012X_7e\"\u0017r%=Rl\u0004FC Y>/b]\u001eBm7mZ\u0001\u0000\u00167ej\tem4SQ6U\u0005VuI\u0006V\u00007q%\u0003E#[yg\u0003Tf,xr3F\u00067\r!\"D:0\u0002]\fV\u0013;FC\fs\u0004:](4W\u0001k\u0000|\u0014Ua\u0012\r'PG]\u0012G(UB\"\u0012\f)o",
         "#y-6<X:s14PDt48\u0002\u0014L\u0007h\u0004<\u001dx\u0004 d\u000fnx\u0007V,\u001b\u0010scc\u001f>\u0001s\u0003hbt5\u0010\bZ\u001e\u0005kS\u0012b\u001e::A\u0011E\f\u001f\u0015D\u001dU1=\u0010M\u0004\\e)6H\u0006b;<7\u0010\u0006{$\t+p\u0012]\u0011\u00190{=wa<0\u0018\u0000w\u0006$\u001dx\u0018}'D6_#( x/X!y\\",
         "T{^E\u007fwHmS\u0017\u001dv\u0014.\nNX#\u0006s\foS#~},DGL\u00002\u0012X]lfI\u0016pRL_G\u0001LDksK\u0017CvkiK\tO^cjx7IXriZ\u001fNqTa?(\u0017{]yN\u0004\u0016sY|{SsO.q;\u000eLlI\u0000>\f\u0019pTXm,peNtz\u0017(!wCoRQ,,\u0007}nQf#\u0002x\u0011Q-\"8",
         "^G^Zgs\u0000\rKcfwE\\B\u000fT!\u0007\u0000\u0018_\u0003qWU\u001eS}xHDCc",
         "\u0007\u00122\u000e^TYX'7_P\u001c\t.[m\u0006YTu\u0006:\u0004\t\u0019v\tKE[T*\r:",
         "\u001a)Q@QLDcDyPH\u00012M\u0015b\u001eFo\u0015@5B\u001f\"\u0010\u0001^\u0014\u0016lVy",
         "F}>vc\u0003_w\"t\u000f\u001f\u001107K]\bOz1D6\u0015_bvjP+_e\b44=YR\u0017Ne\u0017[Y\u0017u@5on\u007f?D\u0004Xp\nK?DAL\u0016kM@t!?oUCF@\u007f\u007fE\u0013cG?x?\u0000A]\u0002hd'Pf\u000eYQFTZ\u0005iF\u001c@N\fZ5;O@\u007f\u0004d\u0014T'\u007fzm\u000bEzO",
         "\n&|\u0007\u000f\n\u000e\"uQ_wVroVX\u001bd%+\b\u0005M3fh\u0006\u0005\rLf#\u0007?",
         "I;QE\u0014$\u0004>S\u0016+:Y,P\u0000+|P,P@Rq\u000bhB|F;L2X\u0001O;Ri=",
         "\u0018\u0014ug\u001ay\b\u0017gz'zNEKC\u0016qS#w|g#)\fi_|o>2x``^\b%Y0\u0017a\u001c*\u007f@cT!\u0002K}fY<4Fm\u0016{8$eyno^&JrWV\u0002\u000bfO`c(*x`\\T#6bAN~\r9e{\u0017&'\u0004I{vE9\u0017Agh%\u000bQz\u0000\u001b{\u0019\u0004'y\u0016 ]\u0016\u001b\u007fC#\u0005R%;\\{\u0005i",
         "{NA\u0013<VoC\u0013]M^*\u0010b@7k_uo~\u000b|f\u0000rI7CM[IO\u0004kWz\u0017\u0019\u0000B[\u0000Sx\u000bIcbpN\tkWmCLuxB\u0003gN/\u007fbLr\u007f\u000b\u0000lRj`)\\eDm@vvteo`<`M\u0005fB/RE\\\u0014D\u0011\u007f6xSj}\u0003Yxc#q_}Q\u0011Z|\u00049C-H#R=\fSA<C`<",
         "6+K<vgha^\u0005wc-0WiE3`a\u0000\u0005`l2lQ5|1/>0<)7 ,Pe`p/h0",
         "V7=N*9\n6aFJ;\u00046Y_.)\u0004J7Svj\u000567\b3+i",
         "\u0001|\f\u0002\u001fP\u000fuM\u0010pU\u0012pP\u000e\u001cgD1\rYO0\u0014bYR@N\u001d}H\u000fp",
         "P SP\u0002\u007fK(\u0000\u0017hz[2\f\t\u0004H\u000fvUThyH5\\\u0012T`O7\rn\u000eaM~\u0010R\u0017fO/l\b\u0016d\u00062P\u0011\u0011fWN\n\u0000W!\\.\u0011\b\u0004f6",
         "/^8#y\u001bq\u0014-\u001ax\u001f4E$vJOw\u001d|\u001az\u00108\u001f;q,\u0019vYC|c\txY\u007fed\u000b)%",
         "\u0017wnLIiI={uHm\flr\u0019z=O5(uT{@6o\nT0A\f",
         "Nf\t\u0011d]Rp\u0004C\u0006\\\u000e3CMH^Zep ZUl\u007f^\u001d?xHaB\u001aC`zPR\u0012w}oTK6HUI v\u0012XcO{\u0002\u0005jYrqG\u0006Yb~}^\u001d`Ei|d\u0016{eYcH>YzB_ZGJSzsEC@H_uw\u000eh\u0004\\~\u00039bd\u001agE|\u007fB\u0012%C\u0003\u007f\t\u0013\u001f\u0005\u0018}T\u001ef\bC9F\"rB\u0004c\\_{B\u001a89",
         "M\u0013!=D!Q\u0005,o& \rFM\u0010w.sWw\f@$A\tx0G8o;H5j?}\u0004-=[\u007fm!H,j#Y\u0003i/o\u000eN/hkG9\\8)-\u001f:J8 \u000fC\u0000j;Sh}9\u001e\u0017p\u000fL(f1`\tv\u001c{\u000fW;E\u0017Z/v\tZ\u001eO\u0014jo\u0019\u0003k\u000bTPJ:_\t*5Y|BU\u0011=]=D\u000fl4]#\u001fj",
         "\u0001E!K{&\u0018O=I\u0017:V\b\u001b^S\u001e>n\fh&/GN\u001a\u0007F\u0014 Y\baK0\u0010y\r]~!#\u001d3p]:#N9|e\u0013+u9cn0\u0007y>\u0004F1\u001cg\u001eI^\u0018>K\u0017d/c4m/W(=Ft3A.;\u000bx+\b*.5a*\u0001t\u0004F|)dn\"\u0016K29q!\u0001\u0014,\u0005h&\u0003EP",
         "$'`u\u001e\fzmuL\u001f\b?<| -X|c\"L\u0003\u001esfa3\u0003Ur\\",
         ":[T\u0015)$?\bJ\u0018s@eJA#d\u001fEL\u0018&S\u001cZrM\u0019T._`Y\u0010`\u001cOmx\u001fE2ZXc$A\u0003[\bk\u001b(,`|N\u0007G\"c\u000eCEX\u001f\\\tcAS\u001d`U\u001c\u0015_.SjHBA}x{Z\u0000ky?\u007fO:T$LKY!k,ip\u007f0T:yJ@\f\u0019pf\r\u001a\u0012ep=H[~t;{TA\u0003};e\u000f$",
         "\u0016@hC&\u0019O\t/LbyJ\u0016-R=\u0015xFn\u0002`G/BjV!\u0006Q\u0017!\u000be\u0015/\u0002*\u0002`\u0003P\u0002a\u0003Z",
         "}\bD6'xvX\u00147AccPJ\u0016 {\u007fjB\u0010&znRH\\8ibVGc9;b]%:?|4J\u0019#8~e6",
         "\\0xw=!Y+;z\fz_$\u0005urd\u0006(9lufWTcmw/Jhzju~62{h<c\n+|jm\u001f",
         "6$3C\u001e2b){D.;?1k[B\th|4\u0005\u0013^4#4\u0002D>/+gE.:+&g\u0002\u0013#=$0<",
         "\f%M\u0005\u001b\u0010RoX<\u001a\u0014\u0017>QP(D[d\u0007<\u0019\u0017T`\\\\\u0002\u001f\u0007'6",
         "\u000b\n2:7c\u001f\u0007`tFkZT\u0002J\u0017e$E8V o\u0016\u001b7j's8)\u0007o\nt*\u0016bg;4:3\u0007v\nh\u000e\u0011&u\u000fE\u0019='1'r\u000b*fw\u007fq\u001d*oU#K=)\u001c2\u001drI\u0005?U,c1#/S\u0016W,\u001d\u0018a%\\\r=9S:U\u0018\u0006%5yH<\u0019\u001b\n\u007f>\u0017\nc;/tH\u0018$\n p\rH\"69w\u000f\u0019^3wg\r\u001aah&2\u0018B^",
         ">l^-Hr8o\u000b;E\u000bb\u007fB\tWqa12\u000fEMHbR{\nFc?2\bUU>9\u0004&sKL9^8S0l)W\b\u000f{y\u001d\u000e\u001eWjh\u0010R#xRb\u0013-rke8>7\u0018eGf=48uwA\u001e\u001f3h0ec2\u0019pjf..#gW~l)\rzSa?0\u000e77c(\u0003~N:8l\u0011BNp7i\u0014=N;6S",
         "\u0002ik5_t_d1j!w\u00137\u000eDf{tY=Hzv\u0005_\u0005I\\Jt eeG\"YElnk~aK\u0018D\u007fjfW>sDqDb\u00145gngk(XMiTI)ozIq\u007f-d^/UW\u00044]Cte\b8_mowoLCXgx\u00125B`\u007fK\rC~t\u0001\u007fm\t\u001dvDvhp\u0010-\u0000dTpZ\"\u0005a+p\u0011#?",
         "U\u0018}\u000eSQ\u0000\u0000?Q9\u0005\u0010]\u000f\u0010sZl:\u001cV\u0006\u001du\u001c\u0015\u0013E2R46\u000f\b+X,\u001e.G]n\u001a\u0014\tg\u001af<\u00192e\u0006~#\u0016Te+s\u000b%\f\\<F\u0015\b\u001eG+^\u001c\b\u0006W\u0019s;\u0016Q\u0004\u001f\r \u001e6K\u001d\u0007\u0016)\u0011C\u001b@\u001b5\u0011A/\f=4\u0012p#n\t\u0003l\u0005\u0004G\u001cx\u0015\b_\u0003\u000eDP]\u001bQM=]\u0006_Cq",
         "I\u0011b\u0014cx\u0017[w-b|R\n~AP,\u0010P%-~j\u001ePcR~!\u001fj",
         "uk g:Veh2z\u0007U#:qiFK@R :}\u0000hH\f]|BCs\bF\\\\vYpP~_p-\u0004{?}mM<rL]Kz\u0001qe\foV\"xi]1Xsr`hIN!^hVTz\b|ZMN{vmHVBXp\\`Qmy\rAY~wI\u001e@diBj\u000f\u0000;Tt{ry6\u000f0iN<cKb*718\u000fp\u0016#{\u007fUjk*{a\u000e\u000f",
         "e]6mg>qPd#\u001664\u0003!\u0016gjJT\u0003g'c}\u007f\u0019$r\u0001CSa7(1WOk6J7uIc J)Vj>0&\u001cFt0&o\u0019C~+\u0019d\u0012ia?mF\"JW4\u001et\bxD1>q\u0013FW?'W\u001d]V82xk q*'L\nhMjf\u007f\u0002UK\u001c]*7cBf$'l'PZ$mc\"U%$&b\u0018",
         "\n/\u000f;\u000b_V8\\\"{\u0001Gml\u0018*\u000f9|V\u0004\u001d\u0005\u000b\"Y8\u001a\u0019%\u0010i=7\u001e7/\f5\u0006^'\ni$7\u0002\u0013(H'2/\u0004\u0004Ic\u001a\u0018\u0016\u0013\b%B\u001b\u0000\u0013\u0001\u0007\u001e! \u0010r` \u0018T<Q\u0007\u0011\t,\u001aA\u0001+=1$v3\u00186\u0010\u0004W\u0001\u0007?\u0005?KgD\"! uX\u0019YT\"\u00006\u0002\u0000P\"0;A\u0014W%\u000b>D\u001b\u000eA\f<\u0000\tW8\u0001gD\u001bk,K \u001e\u0001\u0016%K>Ed",
         "\u0002\nbu_y\u0012\tphbzT[PR3t*JjN\u0004~\u0018\u0014er\u0003b6&Uw.e$\u00190\u007f\u001f%4<Un.y\u0000\u001etm+T\u00172u)\u0003c\u0005%4o[`\u0013%=M\u0007Z3&N*9cG\nmM\br?,}K2F\"\u0012Jy\u0001M\u00032kK\u001eD\u0016\tw-]Y2\u0016I\u0012[!\u001b\u00166-\u001csF\u0010f\u0012^{\u0003\u001a0kS G\b\fk\u0019/B\rskR.x\u001awj\u0007z\u0005\u0013wt\\\u001f",
         "W^\u0013\u0016\u00199\u001eP\u000eKp\u007f\u000bO\u000f\u000b\u000bh,@\u001e\u001c\u000b\u0005ZU\u0019\u001cL|W\u000e]\u000ep9\u0002J\u000fM\t4Y\u000e\u001dq",
         "}\u0018=#o\u000b9\u0007e#TP.P@|4ML\u0019f(l\b>\u000eG\n\u0012oD\u001fe\u001a5ndM9\u0002lT9:B\u001c\u0013SP60\u000b\u0015N_Bz\b\u000fWi\u0006|\u0001\u000epy\u0003a\nolA-e$7K=,O+\n_N\u0005{\b\r~s$z\u0006\u0019XeDl\t2\f_;;=&pe,zDhQy\u0011==e\n=\u0003\u0001x0No@xuk\n}|",
         "uH\b!|q PJ~\u0016%0\r]\u000e+\n\\_uyT\u0018Xq[?,\u007fWM}\u0012mz_aj-Y~f~\\\u0007_\u001fpzI{\u007f\u0019YoX\u001dN;n\u0019\u000f*+\u001c%LmxO<wo[}]'EHX'_.lJhxg\u001a%YV\u0004s1fY\b\u0003u\u0003^JZ{|.'\u001aHC*$gL\r:'\u007f#^1z(#}\u001b\u000e=z~{K1",
         "1_9@>,o\u0015,y?(*D%\u0015\r\u007fn\u001eyCZ<-\u0014x\u0003%<f\u0015B",
         "\u0007~*P5'\u0002ei]\u0004b\u0014`+4bg\u0016*+\b{`\u0014{WRzb]fkK}`\f\u001a",
         "\u0006|3]\u0015YX6&d\u0014]\u001dg/\b&\nZ<qTqV\u001f|x\u0018MO\u0018~)d",
         "ZkqoBh^ox9\u0012\u0015\u0006?b>\u0015y4i'dB\u0015\u001d\"\"5\u001du\u0013+c'r",
         "3(}iH-mbhPI)(3a<{~hc<`,=/c<*S=db\u0006",
         "1CbQud-Uo\u0003\u0017eq\u0016\u0010\u0005Zd\u001e~mUq~lU\u000bCra,F\u001dBh}\u001fJ<btm1d\u001fltZ\u001bjkPFb1X\u0003\u0002rQb\u0003\u000fYUq%T?UrO\u001f\u0005h\u0005E:`A\rF|?\u001b@bdsC3\u0006\u0002\u0007(m,|)\u0002EZ0x\u001fbhJ\u0000T\b<+d&WnE&?bEREl0g@-E'1]",
         "F0TaemZ&Y3\u0007l\u0006e\u001e<h9o9\u001ao:ms;\u001fP6sow\u0016uc9I*YcvE@$)JwMt\t\u0005o9Rt;Z`vlq\u0005#|@HF\r/JZd@\u0018 uEeL\u0006]T>dz\u001bU4`Nj/ZuvYV667lu\u00105\u001ejHse*<\f;mQ$Xu66\u00156du|9\u00103\u001bu78*",
         "s\u0015F\u001d\u0014s}\u001c\u0007\u000f{v`\u0019\u001a\u0011\u0017D6XGFG\u0013f\u000b\u0013MKmo\u0014\u0002\u0010{",
         ":Mv*[;&[{x9:z\u0018=\fHf\u0004O\u001f}\bo3d\u0005>]\r\rH}-\u0007=\u0019Tw,e;;R\u007f:e%\u0018q\"*\t\u0010\bo,<@\u0015\re7\u0003K\u001e'z#wi.\u0004L(\u0004[\u00046_-$^\u001f\bL#=x\u0011\u0013M$(Wgnj6=c\u0006&Vv|P\u000e\u001bP\u0000G\u0005;-Yz>\b`iKF>BolN9>\tnV",
         "E|\u00061\u0001p@/\u0018<[\u0014.R\u000e\u000b`u\u0017y\u0015gk)Eh6\u0005u+%O\u0011>JqD+6=CeDO6`Q]'g(\n\fk%_;3Zi\u0018TH0\rZ\u0011X\u0011\u0015KX\u0006O\u0019\u0007mL\u0007I&k{P\u0019VI8Kf\u0012*5=lD:xO\u000bjT\u0017\\1*\bT\fv:\u001a1m\u0012p\u00168\u000el@p\u001dZ\rp\u0007{J#\u0000+Civ",
         "\u007f\u001e\u0014c{\u0003qYF.\u001a\u001d\"\r*cG\u0000GKKbV\u0005tG+\u0012C\u001bmJ<&h\u001cvo\u0016\u001fy\u0001Tm\u001a9c\u0004cg5ot\u001dq_\u000b>*>tE\u0001\u0006JChF@d!'gZ\u0011.t62{\u00114aII]\u0002g%\u001d6\u0019\".A3HK4\u0001 \u001clY\u0016\u0012X\u0007?\u0018\u0019_h\u001am\u001d\u001botGpOz",
         "\u0004*a\u0018*b\u0014)s\u0005\u0017aR{U9*V.3\u007f$+Z\u0018\u0007l-'~O2_\u0015+Y\u0017\u0005b\u0019[^$'b\u0005[b<\rJ\u0000y\u007fA:b9nj\u001a\u00060\u0007q_@\u0007n!M~\u0011kP\u0000EJ\u00107CBO9\u0012iD\u001d*Z.\u001dw\u0010wO8:w0m@%0M1~4\u0014\u0007o\u007f+`\u0005:3\u0006&;A(\u000f\u0006l4D-p\u0006'5~",
         "?Xz0\u0001\u0016=[l{jN}\u0010H:4\u00108\\i\u007fS\u0016>[a %j+_D28O\r~g\u000e4H\tVg\u001c[S#Md\u00120\u0012iBG=Z\u00118xo\u00003@i\u0001?--o\b\u007fl\u0006\u0016r8fO<[s\u001a\u0004d\u0005\u0010l2_y(\ff\tVNx\u0012e#Y_&\u000b\u0012#mIB\u0005\u0011+Nz-ZV:W\u0005",
         "Y<[.D^\u00149Y}{_\b|^W\u0000\u0001y\rVY2Ho/JuK\u007fE/kG\u0001q[\u000eKs\u001f]\u0015\u001duN\u0001\u007fCn\u0006(:_y7UP@a|\rJsDk@-We4B\u0019`s-\u0004sX+MW0u\u0018\u000bOh5BJ:Ru5x`\u0013{K\u0019t\u0015,o'\u0018Hu\n\u0007\u0017\u0002TB0U(\u0003\u0006B;7+\u001fAIlN&D\u0005[PNlK\u0000^/N'J:",
         "\u0011@\u000bVYkA\nTD\u001eZM\\F@\"\u001eE/\u001a|\u001c\u0017q,R\u001c/dq/$T;\u001azK\u0011g\u001e\u000bz+\u001a\u001aT?\u0019 (f%aZ:\u0010f\u001a0H97t?\u001fM5'I\u001d\u001aD,.\u001d\t<A.\u0010C\u001c=\u0019.\t\\)!y:/i9:r\u0015\u0005\u0019\u001c:\u0011(\u0005~\u0004\u0017q0\u000f_d<V\u000bZXX%Q\t\u000b$",
         "i\u000eL\u0016&cy\r^\u000b\u001b`?_@?J[_\u000eA }D}\u0017@.ruYB}0@wi/\u00192+C^\u001cM\u0012c^Z\f\u001e\n\\XN\u001eh5!I\\3b.*<w\u000fN=UJJ\u001df\nI8y\u0011x!^A\u007f:G\tD~\"9K.Eix\u000bb\u000eq@(\u0013@@ Lx6lq'ah\u001e\u001e\b*:,\f\"\b`5)\t]\b+4\u0013",
         "(!`7WW&+h)n]0%l10Z0?hM\u0005]=y53\fB,$\u0005",
         "\u007fnxrVe!$mKWadud'e7&)>v2gv|8{LnimeK",
         "fJ\"\u0001w\u0003nOe\u0014p::Yr\u0013Xq.6cC\\w!\u001a\u000fBqc<\u001eg#|Z\u001e\u001bn\u001eU\u0001<.\"7b\u0002.\u0005/\u0006+u\u0006$ 7OZ\u0014\u0014oG)\u0000\u001d8,\u001dQX:627nzo-\u00148rHa\u0007?6Bc\u0012/9&xg\u001f\b\u00185]F/\u0012\u000e\u001cc\u0001\u0015\u0005\u0017\u001b\u0012\u0006;\u000e3Fk\u000b`J!zkAoO$\u0005k\nnu",
         ">#\u0014]T\u0010')\b_8\fin\tm|9\u0014<\u001a\u007f_'>rTE{\u0018\u0018='nC)\u0002(\u001f\u0013W-\n\u0005\u001f\u0014q #\u0001\u0006DJ8y~,Da05$\u001fMZ,=\u000b\u0007_u\u0018,\t\u001aSyW}\u001dYR\u0000'x\u0000\\\u0015A\"+\u0019\u000fFr\f>?>WC\u0015t\u001cXTz& -\u000f/^\u0017>r\u0019\u0013G\u0010<#e",
         "l\u0002\u001f<A\u0007dTAm@g0\u0006X6Y\u000b\u0002Q\u001al\u0006[URN7^^%VO$\\\u001aU",
         "O\u0014;s9l\u0011^.J8hT\u000f'&\n8\u0017UpJ$~\u0018U:5$5\u0019o-1%`M\u0012$1;;(",
         "J$\u0012'0|Yb\u000f{\u000b|\nw)~7cx'%\u001d4K\u001d\u0010\u0015*s\u007f|\u0000T\u001cTZx\u0016V\u001aLEkb6\u0001ngK& \u001clSZ\t#-{XvaQ\u00140_l0\u0007*aE\u0019\u0007\u000e\n1C\u0018\"*uMW|&\u0010\u001aQC[5 \u0005v#@k)4j$X*(x{Gt%+Dfb^>\t9ob@el",
         ")rk^nV<.f\b\u0014]/ilTxo{(7\u000e*8){e\b$F dtU\u0014S,|7\u0003jZ3mj3\u007fV+.<MvI:s\f",
         "y}&.'Gb5f!\u0016Kf0>6zy2san).o%f.&B;(.)\u0016",
         "E\u001eblbg\u001bTwUcc^\u0005~9Q4\u0019^#l\u0006h\\\u001e)):q[\u001cxU",
         "\u001dUcw\u0016Z[\u000f2n\u0000&A\u000em0\u0005^H\u0006vq#K^\u0011gfxMJ\u00061,\u0006DU\u0017l\u001c\u0013HMT:b\u001aW\\\t\nq\u0003^A\nwx\u0003@\u001ao",
         "#)Y3L\u0001\u007f(\u0005;,\t0x\u00191p4em\u000e\u0004I\u0001v\u000e\u0011z\u001c\u0006n\u0011(\u0013Q7E4\u000e$l1\"\u001b'\u0001n\rE\u00119\u0014l0!%)\u0012@=q&\u00006m\u0002f\u001f$$\\\fA\n\u0019\u0002a-}\u0005\"/j(n\u0013'\u001aq*z;9\u0006\u0010=v9\f.H\bS+.\u0004K\u0002Lh!K\u0010\bg9_2\u001dS#+c2W\\&.\u001c2\u001c]\u001c",
         "b\u0005-`]\u00144\u0019:$0\u001ftGkb@0c\t5by'g/.r\\;a\u0005&aI0%V\u0004dW\u0017c&=xr\u001b9\u00027\u007fV\u00109\b\u0016#v \u0015\u000b\u001a)J9d\u0002,w~08\u0011\u0013]n\u001c\t+4bKK*\u0000\u0010\u007fL@\u00029=@k\u0018',9Dy\"\t\u0013\u001f\\[F9\r\u0015\u0018\f\u001e#\u0006ja\u0001Eg\u0014VaKJb\u0011)a\u0000KX",
         "Cj\bUk\u000b_|\u0005\u0007\t\n\u0003?\b\u0003V\u0014ui\u0000\b1/\u007fL\u0000\u0002t^\u0014|q\\7-oM\u0001aM\u0011BY}[@\u0000AnAdv\reNg`mWEzBje&~tV\u0003p\u0003D]J\u00009\r`oh\\OV@va{DR\u0015O{\u0000YV\u0010ly\u007fx\tRu~V7^bb_85\u000bT~\u0004A8P\u0010l8Ar_\u0015iGA9^/",
         "D9\u0018\u0004~\t\u0012%\u000f@\u0013\u0002R{&7s%\u00115)\u0013)\u0007/g:Fp5\u001a\u0010\u0001\u0007/\u0001Dk\b;_ $\b/!o+N\u001a_@p^N0,<t$\u0002o>\u0017l\b\u0001o9\u0018T\u001d:\u001c^\u0006Y\u0006@2\u000f@m#&)\u0005\u001ei<2j\u000e%\u007f\"O31%S;$\f''T#8<'|(\b\u001dl\nE)Z\u001f7c\u0005hWD-\u001c\u0005#V~",
         "J\u00101B\tY\bFfHyZZ\u0001`\u001b\u0005\u0004\u0016q\u0002\u001b\u0001u\u001dU:[\tx*a\u001cB(B;L8w\u0005~0H\u000f\\>S0Mg_;bHQ4_F\u0006\u000fT>z%G1n\u001dX\u0019_FQ\u0019\u001eDt\bk5t'\\*sfYEG\u001fS#E'D\u0012w=Z9A)mea%GLO:%E[\r@c\\H\u0000IR_\\\u0002\u000fLW \\I\u000ev",
         "d>M\td4+$\u0014\u0012\u0019<ur.\u000f\"7\u001f\u001fJ0'8\u0000g4+Ue$\u00184'{ah<IV\u007fd\u000b2L\u0005K<\u0000\u0000\u0002\u0003@$cb>\u0002~\u001e5e\n\fw\u0016\u001f\u0014\u000f\u0004p\u001d4.*>\\\u0003\u0001bK\u001cd=0\u0019\u00140\u007f(;.\t1}&5\u0019>6y\u0006&\u0007>_s\u0017b.Kn%=\"3O\u0017(ff!s\u0017bic$\f\u0017)hY",
         "&\fi*\t1 \u000bnr90c37&V5u\u0003P0Ba\"\u0015/0\t`\u0018",
         "pG\u000f)]\u0011j\u0018\u0002?f\u0004~T\u0013?\n6#\u0013I`f\u0005z\u0010\fh\nQwX\u000bX_\b(B\f8W^v\u0013\rX",
         ")&O\u000fM;yl\u0010\u001d\n\nu:\u00026\u0017NQRd!!;`+D7N[[LS%(V\u007f|s \u0014cnO\u0017\u001e9@uOD\u00145x\\G\u007f\u0014*s\u007fks\u0013M[~pm3\u0000CWRA:-2,Xg\u0002\u001e5r*~\u001e\b3tgr\u0006A7aYk\u0007HiK*v\u0004-smzA\u001fplnm\u001e\u0001LuioO}",
         "\fSxfJ XQz,\u0001\u001aP\u0006?=\u001dvbQrdK\u001a\u000e\u0004 f\u0013#\u000fV\"=zhW\b\u007f<Jt\n\u0015-]C#\u0004\u000f#l\u0017j\u000fP}]",
         "e~:\u0006Ex?){X\u0015\u00189n)3Lu:+{&0Y\u0003\u0000w\" [\u0010\u007fh5Mg\u0005 \u007fU7_\u0010s;X7)?;>7 xb=d\t\u0007$\u0019\u0001g9\u0005X\u00048`(9z<sd\f:w0\u0002;)\u0010I\u0013;YV\u001cT9'x\u0003\u001e_.\tz6\u0001^'|y\t\u0003t\u0019$]\u000b|$89hT\u0005)c}zh\u0005clx\u007f\u0017\u0005(mB",
         "Kwt\tH8\u0014s3\u0013!=\b%\u0002\u001dy=\\Uv2`ecL\u0004\u0018\u0019\nyE\u0001%E\u0017BE\u0003\u0006~>AI\u00148E\b@u%&o\u0011\u001fO&\u0012n\tkO1(_\u0014}P\u0004)P*fM\u0013\u001eq\u0014\u001d6xAs\u0003B@1)\u0010\u0006It)'c;H9.\u001dyeBd\u0005\u0018L\u0016Df\nxA)En5\tX;\u0019vH",
         "\u0004G_w5|Z\rJN4x\u001f\\C\"\u0006(\\\r\u0015N(nS\u0006^1(%R<",
         "{7\u0001ZIf29\u001c\u0007  '&\u001dG[7Jd\u0014FMf3iO\u0002_Zv<\u000bP\u001c#{gOB ",
         "o(%xYq<).nYJ-x>U\f5V~,m^z(w3|\u0003J;n:a\u000072n$:e",
         "\u007f\u0005V\u000e\u0004a}@\u0011Qevl\u00113)+)\u0006P*/\t_\t~2\u0011\n|0{U\u0007)W8r/0\u0014(~W+\u0010\u0006C\u0006B3\u0000_N*[*V,/=\u0006>$\u0018a-\f=\u000e]N\u001cz+\n8V\u0012lP\u0011\u0019y;`!\u0011&H$T\"TZV\u0003\u0004=(%hx\r\u0016.\\i>L%i\u001chp\u0007\u0016\u0016\u001c#q=",
         "LX@\u001c\u000b N\u001d\u0007Cj7_L3\u0015;\u0013\u000f\u0018\u001b1\u00043\u000b\u001a5&\u000f\u001b\u000f\u001c\u0016\u001eW+2):\n\u0003\u0017/\u0012\u0002\u0018\u0007\u0002\u000f\u0019\u0003\u001b\u0007\u0019\u0010\u0003\bK\u0006\u000b4\u0007=0(4\u0017\n\u0007\u0015%bK:\b\u0012+\u000fN?\u001307#\u00128D'T\".]&A%\u0019J<$47+\u0016>\u00174\u0005\u0013(\t\u0002{\u0013)CZ\u0000\u0004\u0013bB`",
         " dk|\u0019-vx|8t&6&]J\r'vS\u007f>\u000f#^0U8.%w:{CE)^5\u007fa\u000e ChJxO\u001e$D}uO\"+wQ;)2Wk]=\u0010!|I[_\u0015-XC\u007fa\b\u001bEo.g+>|m/v\f\u0006&A{z%1eIwA-\u007fU`{d-$zLP\u0004H'ag,}E|%u\u0010}\u000fs po}Dr\u001a",
         "GB\n2?\u0017CC\u00190{g\u001bE\u00172a\u000b)\u0012Pi:V~C\u0005;=W\u0000J\u001a*`g",
         "\u0019{\u0013\u007f\u000eVOg\u0004;c]\u000f9\u0001G\u0018\u0003~H\tI*Jhj\u0015eS}Bj4W\u0019s\\K\u0014c\u0007_\u0012X*^\u0019}D+Y8\"]~r\n@Xc{H\u0015c\\iGh\bu,@\u001e%,=\u001cq_n\u0012G(w\u001fN\u0010x-@M\u007f\re-zgV$[\u0001v\u0012i07\u0000JrOX\u0007XW@.\u0001>Y\u0005Buh;\u0007CN)\u00116\\\u0007\\\u0015\u0011|S\u0002Yj\u00117R8",
         "\u001b\u0000\u0013o`>G\u0001Og\u00006\bQD^B\u000eu@kPx7m\u0013xE<2D\u001fV/D\u001dCF\u0019U=\u001ev\f\u0017}^\bu?OgYbN\u0000V/C\u0010IF\u0016v:)\u001a1u{}\u001av&V,^:}\u001cit=\u000bY\u0018dU_\u0002@\u0002{y\u007f)\u0019\u0006e&^k{'[Kf\u000bn/\u0019\u0017<7_\u0010\u0015n1l\u001b\u0002)z{+A\u0018Ts{5\u001a}",
         "YAdetf\\Z'hE8B]~}E>M^)}y'J\\x\u0001#&H\u0015e=:!JD\u0019g;#\u0003Y%~<!R%",
         "=eyL\f'rhm\u0002m\u007fo&n\u0002]G/rXu\"F\u0006GFs?Y\u007fA@sUC\u001cZEn\u0010@\u001cQA~\nV\u000eGoB\u001dx1ZIt4!*uN\u000e<@rHbc\u0010_!3pT\u0014J\rNYQ]\\ l:R)x\u000eP=u2$\u0011u2\n\u0017K'MA\u000b\u0003b\u0002c[2Q~8g>K\\%|u\u0002O\u0001vz5f\u0002\u0004t)\n",
         "g\u0012ls\u0007wi\u001b-ahrt\u001e0\u007f\u0004@ Zi&hii^;w\bg`\u001f)\u0018\u0011l)X*g\u0011'(b",
         "Dl}$\u001cJ^3p2'_J\u007fa2Km\u001d9:h\u001e:Cj9*\u0017V\u0017gq-'C\\3;/XC\u00172\u0001",
         "4R\u00059iN.\r\b/R[:A\u0019/>ig\u0006CqRZ>\u0005\u0006x>\u000e3M\u0001H\"RmO\u001c%0Ol]y",
         "E5\u0002OM\u0014\f:\u0002\u0000-\u001f\u001b7\u0001PD\u0013\"9\u0001@@u\u0005+U\u0007W\n\u0005`T=",
         "Egh!b}\u0019f4)\u0002uV6\"d[PF^i9d}\u000b++4[\u007f&`0\u0006Ea\u0016X\u0014\u001a}S1B\u0010\u0018mM\u000b*\n\u0018DP6b0`STB@m\u0000sJ\u001bf\u001f\u000bk*+c\u0017\u00023R&!b=:q\u001ffn'xu@ \u001e=Ez&kc?KL'#0\"o,6U)Yg \u001e%1>={\bdRefk\u0017&+h=/\u0005\u001a?\"zu\u001fg6\"d.z",
         "\u000e\u0015q%\u0017kR\u0002\"<g5CW\u0012\u00066;=F(\u001a\u00011\u000f\u0018'&\u0006-!*\u0017#+*3\u0015r+\u001aj#0\u0017:+6\u0017\u001269.\u001b\u0000>7}\u0006,\u0012)v;^/\u0004)\u007f\u0019\u0002\u0015$*\f~<,P\u0006/\u0019\r=( ?\u001f7\t5\u001e\b-\u0004\u0002\u0014>)\u001f\u001b\u000b\u0001\u00055yX\u0016%\u001a\u000bF\u0001.\u0014K2z\u0018)\u0016\u001aN \u0019+_\u0007r9\u001e)\u000e{(8\u001c`\u0013G1?\u001e1o\u0010 /\\`\u0011\u0019?>\u0001P\u0004\u0015'}W.\r\n6 g)\u0014Kt<\u0018)_JN+\u001c(\n\u001e3\"\u001c6Q{",
         "Bo^ Q!^ySr3 \u0002:$*j+Pi+\fW\u0001\u0015)\u000es\u000b:Ci!/y\u0004ei\u001ew\\\u0002vo3\rT\u0007R&\u00037W\u001dEs\u0004vp,hR#\u0001Cug[01X5on\u0016\"^t\u007fY\u001f.c\tb(\u000bsB:rI\f\to\u0017\u001eOTwV7Dd\u0011\bv\bs}\u0011M\u000f!U{R4\u0002z\u0011in4Hu\u0014l\u00114\u0003t.",
         "5#\tq%\u001d08J|\u0014J5<t~zJdw\nwe[9G\u001f{}\u0018o9\u0016dlE_",
         "/PsXxQ3F~\n\u001aPo\u0005\b|@W-Q/j{Y=m9h_z$l?\\tX}F\t\n+V/D1jqLzY}Ep\\8\u0012.EEW\u0000{.kkqxryMVw-G;\nJw\u0005\u0011\u0003~K\f\u0007n,h[rye:gfUzO'WGr$B\u007fsSY%J~5hW \u0015\"\u0005t\n=GC\t~N.\u0015:\u0004%\n<):N*\u000f9V:\u0005+5",
         "\u000e\u001cm},!\u0014\t!h^!X]SP.(N?ctb4\t\u000eHH\u00146\u000f>Oh\u0006\u0007\u00164HFn\u0015\u001fI!M0 2A!m\u0015;7\u000bq_2\u001c3)LG=\u0000O\u0015,p\u0004{\u000e8sJ%\u0002\u000eHOI.-\u00144m5n\u000f30T5\u0017\u0015&L/]%\u0007\u0010Lxf\u0014*+IU\r'?DKkr'tEq",
         "\u0015&!\u007fB\r\u0001+s13\u0005Dx\u001d?k\t%\u001a\r\u000e\f\u0004\u00060\u00174q\r\u0004-|1v&.\b=)q\u000e-7.\u000eV]\r\u0017+v\f_,\u0012\u0001piQ'e\b\u0016i&5i=\"jY+\t2 \u007f\\2(\u000f\u0010\u007f\u0011\b\f3\u000f\n\n2\u000bt\u0004p\u001b#2s0Z\u0010\b7&=T).67OJ\u001bXn70JPYTq+H\rT-|p\f\u001fh234\u0003\u001cT+46R`",
         "\b/M4\u0003T\u0011%Q6oH_bmx>\u001c8\u0001\u0002x\u0005qJ\u0004\u0002}\u0001H1#Y#/v\u000b*~\u0004,D\u0014.\r\u0016\u000bB\u001ar~\u0003WT1\tV\"\u0017W\u0010\u0010f\u0005\n\u007f\u000b2[\u001f.q\u000f\u000eV/\u0011o*\u0014N-\u0016R>\u0015]\u001e\u0004q3\u0014b~\r\u00118\u0013\u0001}\u0012fH<L\fR\u0011><uF\u0004C\u001au\f8\r\\\u000b(<",
         "MwC*j \u001a,\u0010t|J\u001f-\u00190PqMtGH~1Dp\u00067~zEJ",
         "$\u0010\"!\u0019zp\u001dj&)s-\u0005z9EA|H$e\u0019\u00168Ag2C(~\u001fy )r)AenE&$\tb^",
         ":\u001dg\nq`dWr3pd!\u0006{_B3f]%\f\u0015o#\u001d,O)v$\u001f}3",
         "n[*mZUrM'?8T.\u000ebLJ\u000e:KS8[\u007fDI$k~KN[F=W\\oFWD\u0000]oFgCIZoXBlaSxS}GaiDlj_\u0006tBOZk\\Q{dj_wML\u001a|^\u007f\u0000sIja{_z`_RIikb]Diu~\u001aPnXA2\u001d]\u0000\u0004UyO&y\t\u000e=]\u001akVX9\u0012dbIId\"",
         "\u0003\fU\rP?\u001f\u001aX_2>CY Xk\t4?\u001a\u0019Tk\u000f3\u001e_B0>\u001c%_Of)\u0016\\>p\u00157\u001f\n_M\n\u0010+\u0006)p8>'&\rog\u000e.5\\\r\u0018\u001d?\u0018Qm\u0005(9T;t\tU,.Zi\u00041\u0012\u0018\u000fxc\u0012\n\u0014!\u0003$#2\u0007\fv\u0016>3$\r{\u001a\f\u000f\u001d`\u000e?\u0014\u0018Y\u0019\u0003dP\ne\u0019IkU\u000f\u001a\u0019\u0002jo"
      };
      m = var6;
      String[] var7 = new String[179];
      var7[1] = "java/lang/Boolean";
      var7[6] = "java/lang/Integer";
      var7[17] = "java/lang/Float";
      var7[21] = "java/lang/Void";
      var7[34] = "java/lang/Double";
      var7[38] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Sprint";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Sprints automatically.";
   }

   public enum MioEnum0218 implements MioContract1193 {
      LEGIT("Vanilla"),
      RAGE("Rage"),
      INSTANT("Instant");

      private final String m$$tW5cucES1uyUuqQiwjQnavt35SKTchN5oeMdM6dzoxV8OsmLJOaGrcixVBpTG9Uxv9C6kinjjfV2cUYqbC8JeI7aucttTzmkh;

      MioEnum0218(String var3) {
         this.m$$tW5cucES1uyUuqQiwjQnavt35SKTchN5oeMdM6dzoxV8OsmLJOaGrcixVBpTG9Uxv9C6kinjjfV2cUYqbC8JeI7aucttTzmkh = var3;
      }

      @Override
      public String getName() {
         return this.m$$tW5cucES1uyUuqQiwjQnavt35SKTchN5oeMdM6dzoxV8OsmLJOaGrcixVBpTG9Uxv9C6kinjjfV2cUYqbC8JeI7aucttTzmkh;
      }

      // $VF: synthetic method
      private static SprintModule.MioEnum0218[] m$$hh1nyBL1OGWgcTKMJ5mFhkxFeM5uj7h2smMK4JrsSpsJXgZ6UyNrPUpLmR5DOupyW8tZXxq4OSIIGgpgzCkTijxYet7L0M5mO() {
         return new SprintModule.MioEnum0218[]{LEGIT, RAGE, INSTANT};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private SprintModule m$$lNGtSGwIqnszG5FezhslFuMfkt9bI09zo9fpj6cKFD2Tpvrh9tI61ltWnJXHKCPIBNMpiNWA50NhpNLapm6cFG9rvdWbK6XzZ;

      public VisibilityRule01(SprintModule var1) {
         this.m$$lNGtSGwIqnszG5FezhslFuMfkt9bI09zo9fpj6cKFD2Tpvrh9tI61ltWnJXHKCPIBNMpiNWA50NhpNLapm6cFG9rvdWbK6XzZ = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$lNGtSGwIqnszG5FezhslFuMfkt9bI09zo9fpj6cKFD2Tpvrh9tI61ltWnJXHKCPIBNMpiNWA50NhpNLapm6cFG9rvdWbK6XzZ.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
         return var2.getValue() == SprintModule.MioEnum0218.RAGE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private SprintModule m$$H9QFQYJuvV0iNIgjDTnvWk0lzFCLHqBYWzq4cG4lhqqfslgbC8iiie2JjPsagxBscy4kTLQPnsVAvPxPKd0S6A9elWRijAH0u;

      public VisibilityRule02(SprintModule var1) {
         this.m$$H9QFQYJuvV0iNIgjDTnvWk0lzFCLHqBYWzq4cG4lhqqfslgbC8iiie2JjPsagxBscy4kTLQPnsVAvPxPKd0S6A9elWRijAH0u = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$H9QFQYJuvV0iNIgjDTnvWk0lzFCLHqBYWzq4cG4lhqqfslgbC8iiie2JjPsagxBscy4kTLQPnsVAvPxPKd0S6A9elWRijAH0u.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
         return var2.getValue() != SprintModule.MioEnum0218.INSTANT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private SprintModule m$$nPVJjx1sR4cB2lnaqrIUF53cj9QYP3lFZakSUYrtW07MizPtLdyKZthPHFXkWoLr3vwsDpbSBNTd7W4WT2a8tn4eBfqvnndpH;

      public VisibilityRule03(SprintModule var1) {
         this.m$$nPVJjx1sR4cB2lnaqrIUF53cj9QYP3lFZakSUYrtW07MizPtLdyKZthPHFXkWoLr3vwsDpbSBNTd7W4WT2a8tn4eBfqvnndpH = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$nPVJjx1sR4cB2lnaqrIUF53cj9QYP3lFZakSUYrtW07MizPtLdyKZthPHFXkWoLr3vwsDpbSBNTd7W4WT2a8tn4eBfqvnndpH.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
         return var2.getValue() == SprintModule.MioEnum0218.INSTANT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private SprintModule m$$MZpCnAzFpOK1NNndWOEWOIpHUlL7810HxX019KKBr8qkIBm0aTfn3I4hSJPzGHjwM9DMy0NOoDqJovuCqOQNqwScUJcIZz0wD;

      public VisibilityRule04(SprintModule var1) {
         this.m$$MZpCnAzFpOK1NNndWOEWOIpHUlL7810HxX019KKBr8qkIBm0aTfn3I4hSJPzGHjwM9DMy0NOoDqJovuCqOQNqwScUJcIZz0wD = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$MZpCnAzFpOK1NNndWOEWOIpHUlL7810HxX019KKBr8qkIBm0aTfn3I4hSJPzGHjwM9DMy0NOoDqJovuCqOQNqwScUJcIZz0wD.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
         return var2.getValue() == SprintModule.MioEnum0218.INSTANT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private SprintModule m$$7bCXMs1P0HI6KclOkPv5luSkmNWdrEGv5hXK2XDz2C2zRwao4Fbjiwm0yS2i50q9dPqyJRbQrTN5BiA08FQDDr8FNiBk8Tn9h;

      public VisibilityRule05(SprintModule var1) {
         this.m$$7bCXMs1P0HI6KclOkPv5luSkmNWdrEGv5hXK2XDz2C2zRwao4Fbjiwm0yS2i50q9dPqyJRbQrTN5BiA08FQDDr8FNiBk8Tn9h = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$7bCXMs1P0HI6KclOkPv5luSkmNWdrEGv5hXK2XDz2C2zRwao4Fbjiwm0yS2i50q9dPqyJRbQrTN5BiA08FQDDr8FNiBk8Tn9h.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
         return var2.getValue() == SprintModule.MioEnum0218.INSTANT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private SprintModule m$$GnP22oYgxlLUxmzIgXOYUL33r1XjoW11Gswr3KNqTXYlMnp6Gq5TmcjSGCvhcJEv8qLIz5siwpQY7LU8AywPQ5Xj7R4UBvLcf;

      public VisibilityRule06(SprintModule var1) {
         this.m$$GnP22oYgxlLUxmzIgXOYUL33r1XjoW11Gswr3KNqTXYlMnp6Gq5TmcjSGCvhcJEv8qLIz5siwpQY7LU8AywPQ5Xj7R4UBvLcf = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$GnP22oYgxlLUxmzIgXOYUL33r1XjoW11Gswr3KNqTXYlMnp6Gq5TmcjSGCvhcJEv8qLIz5siwpQY7LU8AywPQ5Xj7R4UBvLcf.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
         return var2.getValue() == SprintModule.MioEnum0218.INSTANT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private SprintModule m$$8UMCTQPfd0N5QSg1BPlMyEd8AHl69gRJY1hXK9Q5gxR3lTmq0zsIWEWLuYLooekEmoUBt6WzbC4tjPOuwnATGHe14v6RnYkbC;

      public VisibilityRule07(SprintModule var1) {
         this.m$$8UMCTQPfd0N5QSg1BPlMyEd8AHl69gRJY1hXK9Q5gxR3lTmq0zsIWEWLuYLooekEmoUBt6WzbC4tjPOuwnATGHe14v6RnYkbC = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$8UMCTQPfd0N5QSg1BPlMyEd8AHl69gRJY1hXK9Q5gxR3lTmq0zsIWEWLuYLooekEmoUBt6WzbC4tjPOuwnATGHe14v6RnYkbC.m$$5d3lPLL74oSeQRor7raZpkbJfEr5ZWEWgMVtc5ajVPNzBuEdHQPb59BSbF3rm9qmMCWjRf9uH6UdgxOKt6k4UgUqRGwt2XaY1;
         if (var2.getValue() == SprintModule.MioEnum0218.INSTANT) {
            int var4 = 298435390;
            MioType0042 var3 = this.m$$8UMCTQPfd0N5QSg1BPlMyEd8AHl69gRJY1hXK9Q5gxR3lTmq0zsIWEWLuYLooekEmoUBt6WzbC4tjPOuwnATGHe14v6RnYkbC.m$$ccnAAVVeupVJVbQ7Xqq3NVJOrfWwnzYx0pxmTbTwJdlON0tWKEOQqBzTCY3ecxXh5DQZGqgpo6EQxN5biGai4y1RefeYu142R;
            if (var3.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var4)) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
