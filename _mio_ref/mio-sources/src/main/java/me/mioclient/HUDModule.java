package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class HUDModule extends Module {
   private static NoRenderModule norender;
   private final Predicate<Boolean> m$$3Ce3DAlhF8HfHCyRf3OhAYKxAIQIZEdFrNpXme2EUAaM4jnThOvzrlGfYoLGtuk9kRg2canXDNqtOftvrhZ5v0ihxX7GegHXa = var0 -> m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof MioType0380 var1x
      ? var1x.m$$uQmbBEWZrx66yc3Kfk7HTnZTO6tFE4KV0WRKZ5aaK0XIESyH8B9WxJ7w9S30JkTg8rl0fuqEGrRGfYYLx6DkDGBEBRgoo8tFV(-2035956164) == null
      : true;
   private final MioType0042 m$$Y8RyrwCVKH94EN4Q6XiEqJElU83R0JBXcoZUjUo0yT4Rfpi4iUqgzviDlUEgbxrksF3jKIRElkorACyxEaldSnaIgO7H27HES;
   public final MioType0042 m$$UU4h9BF4aIseAQwmPF7BTd25tZ1WRoQ6mAjSGUwZtF5Q0JBgzdOaBbLrvzLRLMgUunrTiPjNbpCMswbYOm7yr7b125u0X9XtC;
   public final MioType0042 m$$DBjKTpDxKujtHr3WXzUhpUcreUpQSjuEh6aheQpjkmpsyT9IGDJKn7CBie5xBiPbiQf3mUlLUSSF1Hp3DSnzF7jPSXPh609iu;
   public final MioType0042 m$$WVn6oxaxfOvF4HOVKt4fVtRzcDnadXntYHp3hUpAydsuoQopj7JIOMCFJv7KYs6fKWakPsECXmFpYJLNDohLyVnuhlFFGLXcC;
   public final MioType0042 m$$qHRGXbFIpbLcKkG1rsLpMc0Ykgc8Jdvm0FGWDvJ7eKHuAbDve7umeMMdSI23iePHQS5Lj532XQFFAcLBb4oXHhMc25bgcIJDw;
   public final MioType0042 m$$GlddiBCu1lrKUgLrYvsJdiVqsNVfTgyvFC5SlQXESKJ7GWqUnYco0c7L7itaw91bRtTPeP4Oynxlxk8vS7qpGVWk1Ja9HjjqS;
   private final MioType0042 m$$9OFv2PoQk1WoGryWQRzJEPzFauZG2PtWpHTek3tyZcCk5ihJ6oO6sC6wKzuJKeW72UfTnb9yctIlrUrXUpmBU0XDlWzLOnGNE;
   private final MioType0042 m$$FreNJTFkXofbrmPxRnCGHNA5N5ROgNFJCyuXQdkB3SgArfKGw7t0U8FrGXsQz54USMol8P3xROTexhELVSOrbOfYXbT8zNxMb;
   private final MioType0042 m$$1o9NdsBsriCqwkhvW8zhKSLS8NKlU3pZC6xq9jh6iUlgHWBtEc4wRIqnH9kRfMLK2PnPbZ0J9AfsOxqwPenJGeFBiYuLrwH5V;
   private final MioType0042 m$$9AWok1m7FAJ1ySk5xawYcYlw4JeQpeyZRxOX8mfQgJlEHfdi7t8R3VA8AxYNdo3QW5kHYPqoFshNH2jEtGrOi2aQ6kG8owOhk;
   private final MioType0042 m$$1qqifWIhw8Dt8pPAuqFsB39qChgnmaDsAqhE9DxuDFABH2whPbt8hsJLZuqVXpZYjEqwZba4yMfW8ajsguBfn5t3b50JFv5Yz;
   private final MioType0042 m$$1Vgi6hoo8SnJsDHNaadfyUV9w0RI0GFFP4GivfbfqsZGnOYre2YI5re5roT29363SVz0L81hwRmA7QPLbm3DKh17pCXvqenpI;
   private final MioType0042 m$$aIyXiFSeRE35NsKQYw04z1cLiA5Nrfjb4ZsTPEmbyXh9iQOrpUzSR0r8uhhCkQZkDiWSSHfPJEm9v59igbCmvdWc07jhohcMV;
   public final MioType0042 m$$dUDrkU0zfwsqJWQMpGwj0AA5AEjeW00KDXzZm1nMqlPweQatCK5744zC23BhGvjkR8LwQHfDSu2WVRQIMoqhFXyZnpjrOaTCn;
   protected final MioType0042 m$$gUxNandMlKQ60vrD6AxKCtjpcpygTVzrihYJc5saMaRVbiXQgJKjUsm4BBMMRz6i82PuoYsWZGC3HTS7GiTwS4JiXHzxdYs78;
   protected final MioType0042 m$$quPo1Tr6I8B6zZAqx6kDQfdfqyIIETszpTLN88R7xTAky7yYkyfZb2mKZY0nKfwvhw4o4SVHKaH6ELk41FJ0M1RBTZoGTfHUe;
   protected final MioType0042 m$$gg5wJHczbg8dargScLX5qnMC9pRcElvrNRJVWcCMfu7VXMpB2zJZh41XDivtmOpSLkTIGaUamc6mWQg3wSeqAdcLSNqacBdBC;
   protected final MioType0042 m$$kq0A9WZPwoCvP63AvSL44rQzFEZjEzmJKjaFCvXKIbYR8a3lVL9CqzJUDyypBH3kz2mexWaku4sughgjUHpyMyTbpFFWX44kE;
   public final MioType0042 m$$7QiTFB9SrtjAfiupMx2iTNVbOhg2oKq8ZxxTwev6WhoRmyz6FRQBHD9pb8nOj7OKujateFFUUCYTcXJSmGzlT5wFz2bSBeZFM;
   public final MioType0042 m$$WGi0ld58JUZ1Ytl9dOasz3fSYZzRzWiXskP2rb6yzrEs6U3xnMlcrhwkENrH7hQU1QXDdjc2gmLTN9dVlweAIpraTJ7ePomre;
   protected final List m$$vzOx0clR4jObA5xhy0T0k4U5JUq8rtj6QeBLnZMfQkUJwOZOVp5EYH29tvfS3ObEYxS2euWG6uaTbuZ1kuuBryGtL4pynJ4Ib;
   private final MioType0150 m$$jnYUPmbSxWTaNP3XLHnsofrDvm5zmiwbyMkPVnvM9gY3dZq2Q5jrf3iEzvICFmATJU4Ssfvs0yFXF1l3WN3E7r1q8aaRxoafF;
   private final MioType0150 m$$7GInIL6UeVyV8GHjy7TIhhdW1K1ZOSMPEKhzDtMogx6IrKDUygiomBkwXb1mu9yPEmm5mJedKLZHzvyQk6VecOq7hZXHI6O3z;
   final MioType0150 m$$an5ov8cC2cIYyRq1ZbUmiUgB85f2TXfqpK1xRCQ7LZVjXio1fyLsIyDIVu5lhRhVCJPVbV9Exx0dFcxOkIk9RFBqGtYKGF1W3;
   final MioType0150 m$$ew3pK6FsDz0RGUZgDW5t6fLdNPKOVZDLcpwFOiqcAdGCMAUXYa7okHZZhLvzZb8ZsGkizfoCnqJfqjvqoz9gGbzcK9AV2cngQ;
   private final MioType1290 m$$6cqcbk8ETSPsmFGs9GmixuCOOulxWiTxiu7XFGlinJpWZsvtKJgOw2cp9Tm2QyDpjwJ6obEmQ1Y4sehpu2Xx7Cil8T8s93GXq;
   private static int protectionSeed = 637893548;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public HUDModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.CLIENT);
      String var10004 = recoveredText$2();
      boolean var4 = true;
      MioType1316 var6 = new MioType1316(
         var10004, var4, this.m$$3Ce3DAlhF8HfHCyRf3OhAYKxAIQIZEdFrNpXme2EUAaM4jnThOvzrlGfYoLGtuk9kRg2canXDNqtOftvrhZ5v0ihxX7GegHXa
      );
      HUDModule var5 = this;
      this.m$$Y8RyrwCVKH94EN4Q6XiEqJElU83R0JBXcoZUjUo0yT4Rfpi4iUqgzviDlUEgbxrksF3jKIRElkorACyxEaldSnaIgO7H27HES = var5.add(var6);
      MioType0394 var8 = new MioType0394(recoveredText$3(), HUDModule.MioEnum0412.MOVE);
      HUDModule var7 = this;
      this.m$$UU4h9BF4aIseAQwmPF7BTd25tZ1WRoQ6mAjSGUwZtF5Q0JBgzdOaBbLrvzLRLMgUunrTiPjNbpCMswbYOm7yr7b125u0X9XtC = var7.add(var8);
      var10004 = recoveredText$4();
      int var9 = 1065353216;
      float var10 = 1.0F;
      Float var10005 = var10;
      int var11 = 1056964608;
      float var12 = 0.5F;
      Float var10006 = var12;
      int var13 = 1073741824;
      float var14 = 2.0F;
      MioType0535 var16 = new MioType0535(var10004, var10005, var10006, var14);
      HUDModule var15 = this;
      this.m$$DBjKTpDxKujtHr3WXzUhpUcreUpQSjuEh6aheQpjkmpsyT9IGDJKn7CBie5xBiPbiQf3mUlLUSSF1Hp3DSnzF7jPSXPh609iu = var15.add(var16);
      var10004 = recoveredText$5();
      boolean var17 = false;
      MioType1316 var19 = new MioType1316(var10004, var17);
      HUDModule var18 = this;
      this.m$$WVn6oxaxfOvF4HOVKt4fVtRzcDnadXntYHp3hUpAydsuoQopj7JIOMCFJv7KYs6fKWakPsECXmFpYJLNDohLyVnuhlFFGLXcC = var18.add(var19);
      var10004 = recoveredText$6();
      boolean var20 = false;
      MioType1316 var22 = new MioType1316(var10004, var20);
      HUDModule var21 = this;
      this.m$$qHRGXbFIpbLcKkG1rsLpMc0Ykgc8Jdvm0FGWDvJ7eKHuAbDve7umeMMdSI23iePHQS5Lj532XQFFAcLBb4oXHhMc25bgcIJDw = var21.add(var22);
      var10004 = recoveredText$7();
      boolean var23 = false;
      MioType1316 var24 = new MioType1316(var10004, var23);
      MioType0042 var26 = var24.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt();
      HUDModule var25 = this;
      this.m$$GlddiBCu1lrKUgLrYvsJdiVqsNVfTgyvFC5SlQXESKJ7GWqUnYco0c7L7itaw91bRtTPeP4Oynxlxk8vS7qpGVWk1Ja9HjjqS = var25.add(var26);
      var10004 = recoveredText$8();
      boolean var27 = false;
      MioType1316 var10002 = new MioType1316(var10004, var27);
      MioType0042[] var29 = new MioType0042[]{this.m$$GlddiBCu1lrKUgLrYvsJdiVqsNVfTgyvFC5SlQXESKJ7GWqUnYco0c7L7itaw91bRtTPeP4Oynxlxk8vS7qpGVWk1Ja9HjjqS};
      MioType1316 var28 = var10002;
      MioType0042 var31 = var28.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29);
      HUDModule var30 = this;
      this.m$$9OFv2PoQk1WoGryWQRzJEPzFauZG2PtWpHTek3tyZcCk5ihJ6oO6sC6wKzuJKeW72UfTnb9yctIlrUrXUpmBU0XDlWzLOnGNE = var30.add(var31);
      var10004 = recoveredText$9();
      byte var32 = 6;
      Integer var156 = Integer.valueOf(var32);
      byte var33 = 2;
      Integer var163 = Integer.valueOf(var33);
      byte var34 = 8;
      MioType0535 var133 = new MioType0535(var10004, var156, var163, Integer.valueOf(var34));
      MioType0042[] var36 = new MioType0042[]{this.m$$GlddiBCu1lrKUgLrYvsJdiVqsNVfTgyvFC5SlQXESKJ7GWqUnYco0c7L7itaw91bRtTPeP4Oynxlxk8vS7qpGVWk1Ja9HjjqS};
      MioType0535 var35 = var133;
      MioType0042 var38 = var35.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var36);
      HUDModule var37 = this;
      this.m$$FreNJTFkXofbrmPxRnCGHNA5N5ROgNFJCyuXQdkB3SgArfKGw7t0U8FrGXsQz54USMol8P3xROTexhELVSOrbOfYXbT8zNxMb = var37.add(var38);
      var10004 = recoveredText$10();
      int var39 = 1065353216;
      float var40 = 1.0F;
      var10005 = var40;
      int var41 = 1056964608;
      float var42 = 0.5F;
      var10006 = var42;
      int var43 = 1069547520;
      float var44 = 1.5F;
      MioType0535 var134 = new MioType0535(var10004, var10005, var10006, var44);
      MioType0042[] var46 = new MioType0042[]{this.m$$GlddiBCu1lrKUgLrYvsJdiVqsNVfTgyvFC5SlQXESKJ7GWqUnYco0c7L7itaw91bRtTPeP4Oynxlxk8vS7qpGVWk1Ja9HjjqS};
      MioType0535 var45 = var134;
      MioType0042 var48 = var45.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var46);
      HUDModule var47 = this;
      this.m$$1o9NdsBsriCqwkhvW8zhKSLS8NKlU3pZC6xq9jh6iUlgHWBtEc4wRIqnH9kRfMLK2PnPbZ0J9AfsOxqwPenJGeFBiYuLrwH5V = var47.add(var48);
      var10004 = recoveredText$11();
      boolean var49 = false;
      MioType1316 var50 = new MioType1316(var10004, var49);
      MioType0042 var52 = var50.m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI();
      HUDModule var51 = this;
      this.m$$9AWok1m7FAJ1ySk5xawYcYlw4JeQpeyZRxOX8mfQgJlEHfdi7t8R3VA8AxYNdo3QW5kHYPqoFshNH2jEtGrOi2aQ6kG8owOhk = var51.add(var52);
      var10004 = recoveredText$12();
      byte var53 = 1;
      Integer var158 = Integer.valueOf(var53);
      byte var54 = 0;
      Integer var165 = Integer.valueOf(var54);
      byte var55 = 20;
      MioType0535 var135 = new MioType0535(var10004, var158, var165, Integer.valueOf(var55));
      MioType0042[] var57 = new MioType0042[]{this.m$$9AWok1m7FAJ1ySk5xawYcYlw4JeQpeyZRxOX8mfQgJlEHfdi7t8R3VA8AxYNdo3QW5kHYPqoFshNH2jEtGrOi2aQ6kG8owOhk};
      MioType0535 var56 = var135;
      MioType0042 var59 = var56.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var57);
      HUDModule var58 = this;
      this.m$$1qqifWIhw8Dt8pPAuqFsB39qChgnmaDsAqhE9DxuDFABH2whPbt8hsJLZuqVXpZYjEqwZba4yMfW8ajsguBfn5t3b50JFv5Yz = var58.add(var59);
      var10004 = recoveredText$13();
      byte var60 = 1;
      Integer var159 = Integer.valueOf(var60);
      byte var61 = 0;
      Integer var166 = Integer.valueOf(var61);
      byte var62 = 10;
      MioType0535 var136 = new MioType0535(var10004, var159, var166, Integer.valueOf(var62));
      MioType0042[] var64 = new MioType0042[]{this.m$$9AWok1m7FAJ1ySk5xawYcYlw4JeQpeyZRxOX8mfQgJlEHfdi7t8R3VA8AxYNdo3QW5kHYPqoFshNH2jEtGrOi2aQ6kG8owOhk};
      MioType0535 var63 = var136;
      MioType0042 var66 = var63.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var64);
      HUDModule var65 = this;
      this.m$$1Vgi6hoo8SnJsDHNaadfyUV9w0RI0GFFP4GivfbfqsZGnOYre2YI5re5roT29363SVz0L81hwRmA7QPLbm3DKh17pCXvqenpI = var65.add(var66);
      var10004 = recoveredText$14();
      boolean var67 = true;
      MioType1316 var68 = new MioType1316(var10004, var67);
      MioType0042 var70 = var68.m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI();
      HUDModule var69 = this;
      this.m$$aIyXiFSeRE35NsKQYw04z1cLiA5Nrfjb4ZsTPEmbyXh9iQOrpUzSR0r8uhhCkQZkDiWSSHfPJEm9v59igbCmvdWc07jhohcMV = var69.add(var70);
      MioType0394 var72 = new MioType0394(recoveredText$15(), MioEnum0858.NONE, var1x -> {
         int var3x = 298435390;
         MioType0042 var2x = this.m$$aIyXiFSeRE35NsKQYw04z1cLiA5Nrfjb4ZsTPEmbyXh9iQOrpUzSR0r8uhhCkQZkDiWSSHfPJEm9v59igbCmvdWc07jhohcMV;
         return var2x.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3x);
      });
      HUDModule var71 = this;
      this.m$$dUDrkU0zfwsqJWQMpGwj0AA5AEjeW00KDXzZm1nMqlPweQatCK5744zC23BhGvjkR8LwQHfDSu2WVRQIMoqhFXyZnpjrOaTCn = var71.add(var72);
      var10004 = recoveredText$16();
      byte var73 = 5;
      Integer var160 = Integer.valueOf(var73);
      byte var74 = 1;
      Integer var167 = Integer.valueOf(var74);
      byte var75 = 30;
      MioType0535 var137 = new MioType0535(var10004, var160, var167, Integer.valueOf(var75));
      MioType0042[] var77 = new MioType0042[]{this.m$$aIyXiFSeRE35NsKQYw04z1cLiA5Nrfjb4ZsTPEmbyXh9iQOrpUzSR0r8uhhCkQZkDiWSSHfPJEm9v59igbCmvdWc07jhohcMV};
      MioType0535 var76 = var137;
      MioType0042 var79 = var76.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var77);
      HUDModule var78 = this;
      this.m$$gUxNandMlKQ60vrD6AxKCtjpcpygTVzrihYJc5saMaRVbiXQgJKjUsm4BBMMRz6i82PuoYsWZGC3HTS7GiTwS4JiXHzxdYs78 = var78.add(var79);
      var10004 = recoveredText$17();
      byte var80 = 5;
      Integer var161 = Integer.valueOf(var80);
      byte var81 = 2;
      Integer var168 = Integer.valueOf(var81);
      byte var82 = 9;
      MioType0535 var84 = new MioType0535(var10004, var161, var168, Integer.valueOf(var82), ((java.util.function.Predicate<java.lang.Integer>) (var1x -> {
         MioType0042 var2x = this.m$$dUDrkU0zfwsqJWQMpGwj0AA5AEjeW00KDXzZm1nMqlPweQatCK5744zC23BhGvjkR8LwQHfDSu2WVRQIMoqhFXyZnpjrOaTCn;
         if (var2x.getValue() == MioEnum0858.RAW) {
            int var4x = 298435390;
            MioType0042 var3x = this.m$$aIyXiFSeRE35NsKQYw04z1cLiA5Nrfjb4ZsTPEmbyXh9iQOrpUzSR0r8uhhCkQZkDiWSSHfPJEm9v59igbCmvdWc07jhohcMV;
            if (var3x.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var4x)) {
               return true;
            }
         }

         return false;
      })));
      HUDModule var83 = this;
      this.m$$quPo1Tr6I8B6zZAqx6kDQfdfqyIIETszpTLN88R7xTAky7yYkyfZb2mKZY0nKfwvhw4o4SVHKaH6ELk41FJ0M1RBTZoGTfHUe = var83.add(var84);
      var10004 = recoveredText$18();
      byte var85 = 50;
      Integer var162 = Integer.valueOf(var85);
      byte var86 = 20;
      Integer var169 = Integer.valueOf(var86);
      byte var87 = 100;
      MioType0535 var89 = new MioType0535(var10004, var162, var169, Integer.valueOf(var87), ((java.util.function.Predicate<java.lang.Integer>) (var1x -> {
         MioType0042 var2x = this.m$$dUDrkU0zfwsqJWQMpGwj0AA5AEjeW00KDXzZm1nMqlPweQatCK5744zC23BhGvjkR8LwQHfDSu2WVRQIMoqhFXyZnpjrOaTCn;
         if (var2x.getValue() == MioEnum0858.RAW) {
            int var4x = 298435390;
            MioType0042 var3x = this.m$$aIyXiFSeRE35NsKQYw04z1cLiA5Nrfjb4ZsTPEmbyXh9iQOrpUzSR0r8uhhCkQZkDiWSSHfPJEm9v59igbCmvdWc07jhohcMV;
            if (var3x.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var4x)) {
               return true;
            }
         }

         return false;
      })));
      HUDModule var88 = this;
      this.m$$gg5wJHczbg8dargScLX5qnMC9pRcElvrNRJVWcCMfu7VXMpB2zJZh41XDivtmOpSLkTIGaUamc6mWQg3wSeqAdcLSNqacBdBC = var88.add(var89);
      var10004 = recoveredText$19();
      boolean var90 = true;
      MioType1316 var92 = new MioType1316(var10004, var90, var1x -> {
         MioType0042 var2x = this.m$$dUDrkU0zfwsqJWQMpGwj0AA5AEjeW00KDXzZm1nMqlPweQatCK5744zC23BhGvjkR8LwQHfDSu2WVRQIMoqhFXyZnpjrOaTCn;
         if (var2x.getValue() == MioEnum0858.RAW) {
            int var4x = 298435390;
            MioType0042 var3x = this.m$$aIyXiFSeRE35NsKQYw04z1cLiA5Nrfjb4ZsTPEmbyXh9iQOrpUzSR0r8uhhCkQZkDiWSSHfPJEm9v59igbCmvdWc07jhohcMV;
            if (var3x.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var4x)) {
               return true;
            }
         }

         return false;
      });
      HUDModule var91 = this;
      this.m$$kq0A9WZPwoCvP63AvSL44rQzFEZjEzmJKjaFCvXKIbYR8a3lVL9CqzJUDyypBH3kz2mexWaku4sughgjUHpyMyTbpFFWX44kE = var91.add(var92);
      MioType1595 var138 = new MioType1595(recoveredText$20(), new Color(189, 153, 255, 255), var1x -> {
         MioType0042 var2x = this.m$$dUDrkU0zfwsqJWQMpGwj0AA5AEjeW00KDXzZm1nMqlPweQatCK5744zC23BhGvjkR8LwQHfDSu2WVRQIMoqhFXyZnpjrOaTCn;
         return var2x.getValue() != MioEnum0858.RAW;
      });
      int var94 = 1543924813;
      MioType1595 var93 = var138;
      MioType0042 recoveredSettingResult$0 = var93.m$$cu58nUKM9VceGQB7nT6dSEOjV66ky9rBp3zsl8fIqose9C6Cjd9CGefjvyWLeZIjSWTGv91uX9C9kv51Q3C1tU1WAkPuDt8oB(var94);
      MioType0042[] var96 = new MioType0042[]{this.m$$aIyXiFSeRE35NsKQYw04z1cLiA5Nrfjb4ZsTPEmbyXh9iQOrpUzSR0r8uhhCkQZkDiWSSHfPJEm9v59igbCmvdWc07jhohcMV};
      MioType0042 var95 = recoveredSettingResult$0;
      MioType0042 var98 = var95.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var96);
      HUDModule var97 = this;
      this.m$$7QiTFB9SrtjAfiupMx2iTNVbOhg2oKq8ZxxTwev6WhoRmyz6FRQBHD9pb8nOj7OKujateFFUUCYTcXJSmGzlT5wFz2bSBeZFM = var97.add(var98);
      MioType1595 var140 = new MioType1595(recoveredText$21(), new Color(105, 86, 143, 255), var1x -> {
         MioType0042 var2x = this.m$$dUDrkU0zfwsqJWQMpGwj0AA5AEjeW00KDXzZm1nMqlPweQatCK5744zC23BhGvjkR8LwQHfDSu2WVRQIMoqhFXyZnpjrOaTCn;
         if (var2x.getValue() == MioEnum0858.PULSE) {
            int var4x = 298435390;
            MioType0042 var3x = this.m$$aIyXiFSeRE35NsKQYw04z1cLiA5Nrfjb4ZsTPEmbyXh9iQOrpUzSR0r8uhhCkQZkDiWSSHfPJEm9v59igbCmvdWc07jhohcMV;
            if (var3x.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var4x)) {
               return true;
            }
         }

         return false;
      });
      int var100 = 1543924813;
      MioType1595 var99 = var140;
      MioType0042 var102 = var99.m$$cu58nUKM9VceGQB7nT6dSEOjV66ky9rBp3zsl8fIqose9C6Cjd9CGefjvyWLeZIjSWTGv91uX9C9kv51Q3C1tU1WAkPuDt8oB(var100);
      HUDModule var101 = this;
      this.m$$WGi0ld58JUZ1Ytl9dOasz3fSYZzRzWiXskP2rb6yzrEs6U3xnMlcrhwkENrH7hQU1QXDdjc2gmLTN9dVlweAIpraTJ7ePomre = var101.add(var102);
      int var104 = -661211107;
      MioType0042 var103 = this.m$$quPo1Tr6I8B6zZAqx6kDQfdfqyIIETszpTLN88R7xTAky7yYkyfZb2mKZY0nKfwvhw4o4SVHKaH6ELk41FJ0M1RBTZoGTfHUe;
      Integer var105 = (Integer)var103.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var104);
      this.m$$vzOx0clR4jObA5xhy0T0k4U5JUq8rtj6QeBLnZMfQkUJwOZOVp5EYH29tvfS3ObEYxS2euWG6uaTbuZ1kuuBryGtL4pynJ4Ib = new ArrayList(var105);
      int var106 = 1073741824;
      this.m$$jnYUPmbSxWTaNP3XLHnsofrDvm5zmiwbyMkPVnvM9gY3dZq2Q5jrf3iEzvICFmATJU4Ssfvs0yFXF1l3WN3E7r1q8aaRxoafF = new MioType0150(2.0F);
      int var107 = 1073741824;
      this.m$$7GInIL6UeVyV8GHjy7TIhhdW1K1ZOSMPEKhzDtMogx6IrKDUygiomBkwXb1mu9yPEmm5mJedKLZHzvyQk6VecOq7hZXHI6O3z = new MioType0150(2.0F);
      int var108 = 1069547520;
      this.m$$an5ov8cC2cIYyRq1ZbUmiUgB85f2TXfqpK1xRCQ7LZVjXio1fyLsIyDIVu5lhRhVCJPVbV9Exx0dFcxOkIk9RFBqGtYKGF1W3 = new MioType0150(1.5F);
      int var109 = 1069547520;
      this.m$$ew3pK6FsDz0RGUZgDW5t6fLdNPKOVZDLcpwFOiqcAdGCMAUXYa7okHZZhLvzZb8ZsGkizfoCnqJfqjvqoz9gGbzcK9AV2cngQ = new MioType0150(1.5F);
      this.m$$6cqcbk8ETSPsmFGs9GmixuCOOulxWiTxiu7XFGlinJpWZsvtKJgOw2cp9Tm2QyDpjwJ6obEmQ1Y4sehpu2Xx7Cil8T8s93GXq = new MioType1290(this);
      MioType0042 var10000 = this.m$$gUxNandMlKQ60vrD6AxKCtjpcpygTVzrihYJc5saMaRVbiXQgJKjUsm4BBMMRz6i82PuoYsWZGC3HTS7GiTwS4JiXHzxdYs78;
      Predicate<Integer> var10001 = var1x -> {
         MioType0042 var2x = this.m$$dUDrkU0zfwsqJWQMpGwj0AA5AEjeW00KDXzZm1nMqlPweQatCK5744zC23BhGvjkR8LwQHfDSu2WVRQIMoqhFXyZnpjrOaTCn;
         if (var2x.getValue() == MioEnum0858.NONE) {
            MioType1595 var10000x = (MioType1595)this.m$$7QiTFB9SrtjAfiupMx2iTNVbOhg2oKq8ZxxTwev6WhoRmyz6FRQBHD9pb8nOj7OKujateFFUUCYTcXJSmGzlT5wFz2bSBeZFM;
            int var4x = -1526660875;
            MioType1595 var3x = var10000x;
            if (!var3x.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var4x)) {
               return false;
            }
         }

         return true;
      };
      int var112 = 462569197;
      Predicate<Integer> lambdaLocal111 = var10001;
      MioType0042 var110 = var10000;
      var110.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal111, var112);
      var10000 = this.m$$Y8RyrwCVKH94EN4Q6XiEqJElU83R0JBXcoZUjUo0yT4Rfpi4iUqgzviDlUEgbxrksF3jKIRElkorACyxEaldSnaIgO7H27HES;
      Runnable var114 = () -> {
         MioType0042 var1x = this.m$$Y8RyrwCVKH94EN4Q6XiEqJElU83R0JBXcoZUjUo0yT4Rfpi4iUqgzviDlUEgbxrksF3jKIRElkorACyxEaldSnaIgO7H27HES;
         Boolean var2x = (Boolean)var1x.getValue();
         if (!var2x) {
            MioType0042 var10000x = this.m$$Y8RyrwCVKH94EN4Q6XiEqJElU83R0JBXcoZUjUo0yT4Rfpi4iUqgzviDlUEgbxrksF3jKIRElkorACyxEaldSnaIgO7H27HES;
            boolean var3x = true;
            Boolean var5x = var3x;
            MioType0042 var4x = var10000x;
            var4x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5x);
            HUDModule var6x = this;
            if (!var6x.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
               MinecraftClient var10x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
               int var7x = 210489675;
               MioType1050 var9x = MioClient.m$$hBADbMy100FQjyFmYJJSq95jdeB84KKyukPU66dji0XzOaZMFzU6zBjqKRwp8p2Kx4Y6vJfrSp1qsszHJW2We8o8gECos9eLP(var7x);
               MinecraftClient var8x = var10x;
               var8x.setScreen(var9x);
            }
         }
      };
      MioType0042 var113 = var10000;
      var113.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var114);
      int var117 = 11325847;
      boolean var116 = false;
      HUDModule var115 = this;
      var115.setDrawn(var116, var117);
      boolean var119 = true;
      HUDModule var118 = this;
      var118.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var119);
      int var1 = 1;

      while (true) {
         int var121 = -661211107;
         MioType0042 var120 = this.m$$quPo1Tr6I8B6zZAqx6kDQfdfqyIIETszpTLN88R7xTAky7yYkyfZb2mKZY0nKfwvhw4o4SVHKaH6ELk41FJ0M1RBTZoGTfHUe;
         Integer var122 = (Integer)var120.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var121);
         if (var1 > var122) {
            MioType1290 var130 = this.m$$6cqcbk8ETSPsmFGs9GmixuCOOulxWiTxiu7XFGlinJpWZsvtKJgOw2cp9Tm2QyDpjwJ6obEmQ1Y4sehpu2Xx7Cil8T8s93GXq;
            MioType0280 var129 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
            var129.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var130);
            return;
         }

         int var2 = var1;
         MioType1595 var132 = new MioType1595(
            new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$22()),
            Color.white,
            var2x -> {
               MioType0042 var3x = this.m$$dUDrkU0zfwsqJWQMpGwj0AA5AEjeW00KDXzZm1nMqlPweQatCK5744zC23BhGvjkR8LwQHfDSu2WVRQIMoqhFXyZnpjrOaTCn;
               if (var3x.getValue() == MioEnum0858.RAW) {
                  int var5x = 298435390;
                  MioType0042 var4x = this.m$$aIyXiFSeRE35NsKQYw04z1cLiA5Nrfjb4ZsTPEmbyXh9iQOrpUzSR0r8uhhCkQZkDiWSSHfPJEm9v59igbCmvdWc07jhohcMV;
                  if (var4x.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var5x)) {
                     MioType0042 var6x = this.m$$quPo1Tr6I8B6zZAqx6kDQfdfqyIIETszpTLN88R7xTAky7yYkyfZb2mKZY0nKfwvhw4o4SVHKaH6ELk41FJ0M1RBTZoGTfHUe;
                     Integer var7x = (Integer)var6x.getValue();
                     if (var2 <= var7x) {
                        return true;
                     }
                  }
               }

               return false;
            }
         );
         int var124 = 1543924813;
         MioType1595 var123 = var132;
         MioType0042 var126 = var123.m$$cu58nUKM9VceGQB7nT6dSEOjV66ky9rBp3zsl8fIqose9C6Cjd9CGefjvyWLeZIjSWTGv91uX9C9kv51Q3C1tU1WAkPuDt8oB(var124);
         HUDModule var125 = this;
         MioType0042 var3 = var125.add(var126);
         MioType0042 var128 = var3;
         List var127 = this.m$$vzOx0clR4jObA5xhy0T0k4U5JUq8rtj6QeBLnZMfQkUJwOZOVp5EYH29tvfS3ObEYxS2euWG6uaTbuZ1kuuBryGtL4pynJ4Ib;
         var127.add(var128);
         var1++;
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1643 var1) {
      int var2 = 0;
      MioType0042 var7 = this.m$$UU4h9BF4aIseAQwmPF7BTd25tZ1WRoQ6mAjSGUwZtF5Q0JBgzdOaBbLrvzLRLMgUunrTiPjNbpCMswbYOm7yr7b125u0X9XtC;
      if (var7.getValue() == HUDModule.MioEnum0412.MOVE
         && !(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof InventoryScreen)) {
         ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Collection var9 = ((LivingEntity)var8).getStatusEffects();
         Iterator var3 = var9.iterator();

         while (true) {
            Iterator var10 = var3;
            if (!var10.hasNext()) {
               break;
            }

            Iterator var11 = var3;
            StatusEffectInstance var4 = (StatusEffectInstance)var11.next();
            StatusEffectInstance var12 = var4;
            RegistryEntry var5 = var12.getEffectType();
            NoRenderModule var13 = (NoRenderModule)NativeBridge.module(NoRenderModule.class);
            if (var13.isToggled()) {
               MioType0042 var14 = ((NoRenderModule)NativeBridge.module(NoRenderModule.class)).m$$Z21jwf4AYgjbJlh6I8Ulg0AwDYj3OQsQv3lDiXGJ2PM8tzr2AEwMN9a2MhQuCSPUFFVJUngqH78ZVy0ktt7Zk7r65KyrjqcVr;
               Boolean var15 = (Boolean)var14.getValue();
               if (var15 && var5 == StatusEffects.DARKNESS) {
                  continue;
               }
            }

            if (var2 == 0) {
               var2++;
            }

            StatusEffectInstance var16 = var4;
            RegistryEntry var17 = var16.getEffectType();
            StatusEffect var18 = (StatusEffect)var17.value();
            if (!var18.isBeneficial()) {
               var2 = 2;
            }
         }
      }

      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen != null) {
         Screen var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen;
         if (var19.showsStatusEffects()) {
            var2 = 0;
         }
      }

      boolean var37 = false;
      int var10000 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
      int var21 = -1740968102;
      HUDModule var20 = this;
      int var38 = var10000 - var20.m$$RWSmMUJWOiq9IzOqAfj51hRLl5Vgq6REYJFBUyeTPwmRckDjFTKKTHiskAaSDSkOCpSMZRpfbgfa4R2RU2bDuKfdRuXskE1mx(var21) + 2;
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof MioType1029 var39) {
         int var23 = -601738308;
         MioType0956 var22 = MioClient.m$$LbrtKKDYiKU81wyRniIHzTFiJ5FEJFwPQ7dAxkF5GbdL2DTDJ9EdO7D2G5CApJAOmfpOdRS4HrYzV1wIenEmZzPyCcbLk10wg;
         if (var22.m$$tvoZyXLqSszl5ZKFI4LaDbz5GR0JgZWF1J2lRlWWRuqI7hx7fyQdVaOFfu7rvhr05pYm4mKfa6TdQvXFC812R7gXNcU4DPIWH(var23) != 8) {
            TextFieldWidget var24 = var39.m$$AxNqxM9U7hOhAKkMwsL7tzGQSrxthPKCvJTacNuKHEMypYDVYdbuGBD9rPeUt5gbebyPdAyBj9raYdhiq7Hm2WO3xLORYUYBf(1501015374);
            var37 = !((ClickableWidget)var24).isFocused();
         }
      }

      float var26 = var37 ? var38 : 0.0F;
      MioType0150 var25 = this.m$$7GInIL6UeVyV8GHjy7TIhhdW1K1ZOSMPEKhzDtMogx6IrKDUygiomBkwXb1mu9yPEmm5mJedKLZHzvyQk6VecOq7hZXHI6O3z;
      var25.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var26);
      MioType0150 var27 = this.m$$7GInIL6UeVyV8GHjy7TIhhdW1K1ZOSMPEKhzDtMogx6IrKDUygiomBkwXb1mu9yPEmm5mJedKLZHzvyQk6VecOq7hZXHI6O3z;
      var27.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      float var29 = 25 * var2;
      MioType0150 var28 = this.m$$jnYUPmbSxWTaNP3XLHnsofrDvm5zmiwbyMkPVnvM9gY3dZq2Q5jrf3iEzvICFmATJU4Ssfvs0yFXF1l3WN3E7r1q8aaRxoafF;
      var28.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var29);
      MioType0150 var30 = this.m$$jnYUPmbSxWTaNP3XLHnsofrDvm5zmiwbyMkPVnvM9gY3dZq2Q5jrf3iEzvICFmATJU4Ssfvs0yFXF1l3WN3E7r1q8aaRxoafF;
      var30.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      MioType0883.m$$xCvP2THCoFbeah3KVE6C9wiT4qTNzTp7f8Uq27osY0OE4IXwBhtGRbkCkMNtjiZRCh3ds6Pudan79SQ7R1r0huko9bFosCfYA = true;
      if (!(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof MioType1050)) {
         int var31 = 210489675;
         MioType1050 var40 = MioClient.m$$hBADbMy100FQjyFmYJJSq95jdeB84KKyukPU66dji0XzOaZMFzU6zBjqKRwp8p2Kx4Y6vJfrSp1qsszHJW2We8o8gECos9eLP(var31);
         MioType1643 var32 = var1;
         MatrixStack var10001 = var32.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
         long var33 = -4571373524106608640L;
         long var35 = -4571373524106608640L;
         var40.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var10001, -999.0, -999.0, -759511264);
      }

      MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
      MioType0883.m$$xCvP2THCoFbeah3KVE6C9wiT4qTNzTp7f8Uq27osY0OE4IXwBhtGRbkCkMNtjiZRCh3ds6Pudan79SQ7R1r0huko9bFosCfYA = false;
   }

   public int m$$q3LP3uwL0SCQe3PCHGAgDG496CAX5eGki7pZUPmu022ciBoHLlyHAYXrq3Q3yQToMl9xozUD9P7fekA8yveaSudh3aib4CHyj(int var1) {
      MioType0042 var2 = this.m$$FreNJTFkXofbrmPxRnCGHNA5N5ROgNFJCyuXQdkB3SgArfKGw7t0U8FrGXsQz54USMol8P3xROTexhELVSOrbOfYXbT8zNxMb;
      Integer var3 = (Integer)var2.getValue();
      return var3;
   }

   public float m$$MwuSgcDc4OMXrP49zYWqSy7czN3JDORd7me6QkG5SgVrvIVYDdMArQLfrSnMG9tjeGhgQmGD8paZQCaTQUb6T2sJsPzG3aMwB(int var1) {
      MioType0042 var2 = this.m$$1o9NdsBsriCqwkhvW8zhKSLS8NKlU3pZC6xq9jh6iUlgHWBtEc4wRIqnH9kRfMLK2PnPbZ0J9AfsOxqwPenJGeFBiYuLrwH5V;
      Float var3 = (Float)var2.getValue();
      return var3;
   }

   public boolean m$$c7RugVqhpIje65xZvkOkWCi1YTlYJuqeBD3KavxlIu1PS31nHwKHmjLtzk3CejgtmXGqkRV9IlyUa5Eu39zGigRMP10Ilt8AC(int var1) {
      MioType0042 var2 = this.m$$GlddiBCu1lrKUgLrYvsJdiVqsNVfTgyvFC5SlQXESKJ7GWqUnYco0c7L7itaw91bRtTPeP4Oynxlxk8vS7qpGVWk1Ja9HjjqS;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         MioType0042 var4 = this.m$$9OFv2PoQk1WoGryWQRzJEPzFauZG2PtWpHTek3tyZcCk5ihJ6oO6sC6wKzuJKeW72UfTnb9yctIlrUrXUpmBU0XDlWzLOnGNE;
         Boolean var5 = (Boolean)var4.getValue();
         if (!var5) {
            return false;
         }
      }

      return true;
   }

   public Vec3d m$$nWEDpobu8qmJVuXIN1D83A6FRt0cbiW4OqNTRNkHge4v7vuo9y2nCCyGrm7gN77GVPBjjPlD8GckQ8kD49bHnVVDVfh9Ej3t5(int var1) {
      MioType0042 var5 = this.m$$qHRGXbFIpbLcKkG1rsLpMc0Ykgc8Jdvm0FGWDvJ7eKHuAbDve7umeMMdSI23iePHQS5Lj532XQFFAcLBb4oXHhMc25bgcIJDw;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((PlayerEntity)var7).isSpectator()) {
            MinecraftClient var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            RenderTickCounter var10000 = var8.getRenderTickCounter();
            boolean var10 = false;
            RenderTickCounter var9 = var10000;
            float var2 = var9.getTickProgress(var10);
            float var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.renderPitch;
            float var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastRenderPitch;
            float var11 = var2;
            float var3 = MathHelper.lerp(var11, var12, var13);
            float var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.renderYaw;
            float var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastRenderYaw;
            float var14 = var2;
            float var4 = MathHelper.lerp(var14, var15, var16);
            float var18 = var2;
            ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var10002 = var17.getYaw(var18) - var4;
            int var19 = (1110225453 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
            double var23 = -(var10002 * Float.intBitsToFloat(var19));
            float var21 = var2;
            ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var10003 = var20.getPitch(var21) - var3;
            int var22 = (-1389053706 ^ var1 >>> 4) - 1743393100 ^ protectionSeed & var1;
            return new Vec3d(var23, -(var10003 * Float.intBitsToFloat(var22)), 0.0);
         }
      }

      return Vec3d.ZERO;
   }

   public float m$$seykG4dGcf9PuyAn5WzBbBx8hPRuxQzYRomh5xCo8mO7z1eBAmYWSXjZ9FIy2D1cRj7Be7kn8gXrZWnepAh7ZxFfafDQXO6xq(int var1) {
      MioType0150 var2 = this.m$$an5ov8cC2cIYyRq1ZbUmiUgB85f2TXfqpK1xRCQ7LZVjXio1fyLsIyDIVu5lhRhVCJPVbV9Exx0dFcxOkIk9RFBqGtYKGF1W3;
      return var2.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD();
   }

   public float m$$yicrfIgJooQghZqnKslY47sjFmrCPo5N1WfwjQsWiYMc9ZBblNxdiJfvua8gFPfB6SNfCNbD81jS6Q2GYK3zerfN24YC85eWw(int var1) {
      int var3 = (1310612882 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      HUDModule var2 = this;
      float var10000 = var2.m$$seykG4dGcf9PuyAn5WzBbBx8hPRuxQzYRomh5xCo8mO7z1eBAmYWSXjZ9FIy2D1cRj7Be7kn8gXrZWnepAh7ZxFfafDQXO6xq(var3);
      float var5 = this.m$$7GInIL6UeVyV8GHjy7TIhhdW1K1ZOSMPEKhzDtMogx6IrKDUygiomBkwXb1mu9yPEmm5mJedKLZHzvyQk6VecOq7hZXHI6O3z.m$$4DvDwrCXRtTrKmlxn9C8r5Swdvwqi9nnHdOvUCA6peSw6i28JQFUzQQBtQGyFqAs1zfvp6xFbDtmLX3xPDDUWgurDhNZ2ewz9;
      float var4 = var10000;
      return Math.max(var4, var5);
   }

   public float m$$FwR7V0zuBCrkpKw8Fj0ic8fBomghmaKrUn8uUXWSAbJePv7NDmAglkFpikB1pTp9gJ67gFIdCKmKemuZiYifMaSoqFaLmBPcE(int var1) {
      return this.m$$jnYUPmbSxWTaNP3XLHnsofrDvm5zmiwbyMkPVnvM9gY3dZq2Q5jrf3iEzvICFmATJU4Ssfvs0yFXF1l3WN3E7r1q8aaRxoafF.m$$4DvDwrCXRtTrKmlxn9C8r5Swdvwqi9nnHdOvUCA6peSw6i28JQFUzQQBtQGyFqAs1zfvp6xFbDtmLX3xPDDUWgurDhNZ2ewz9;
   }

   public void m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(float var1, int var2) {
      float var10001;
      if (var1 > 0.0F) {
         int var3 = (-1514805398 ^ var2 >>> 4) - 1743393100 ^ protectionSeed & var2;
         var10001 = var1 + Float.intBitsToFloat(var3);
      } else {
         var10001 = 0.0F;
      }

      float var5 = var10001;
      MioType0150 var4 = this.m$$an5ov8cC2cIYyRq1ZbUmiUgB85f2TXfqpK1xRCQ7LZVjXio1fyLsIyDIVu5lhRhVCJPVbV9Exx0dFcxOkIk9RFBqGtYKGF1W3;
      var4.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var5);
      MioType0150 var6 = this.m$$an5ov8cC2cIYyRq1ZbUmiUgB85f2TXfqpK1xRCQ7LZVjXio1fyLsIyDIVu5lhRhVCJPVbV9Exx0dFcxOkIk9RFBqGtYKGF1W3;
      var6.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      float var8 = var1;
      MioType0150 var7 = this.m$$ew3pK6FsDz0RGUZgDW5t6fLdNPKOVZDLcpwFOiqcAdGCMAUXYa7okHZZhLvzZb8ZsGkizfoCnqJfqjvqoz9gGbzcK9AV2cngQ;
      var7.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var8);
      MioType0150 var9 = this.m$$ew3pK6FsDz0RGUZgDW5t6fLdNPKOVZDLcpwFOiqcAdGCMAUXYa7okHZZhLvzZb8ZsGkizfoCnqJfqjvqoz9gGbzcK9AV2cngQ;
      var9.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
   }

   public int m$$vpncm1fJaHXcphveMiWCteDLuBPveWoCMyAqGvWylZD7dPf168YCKeQTsAstFyjtusUzoGZtxFVVI0KMrtRREgiDBrG6Hv9Qy(int var1) {
      MioType0042 var2 = this.m$$1qqifWIhw8Dt8pPAuqFsB39qChgnmaDsAqhE9DxuDFABH2whPbt8hsJLZuqVXpZYjEqwZba4yMfW8ajsguBfn5t3b50JFv5Yz;
      Integer var3 = (Integer)var2.getValue();
      return var3;
   }

   public int m$$RWSmMUJWOiq9IzOqAfj51hRLl5Vgq6REYJFBUyeTPwmRckDjFTKKTHiskAaSDSkOCpSMZRpfbgfa4R2RU2bDuKfdRuXskE1mx(int var1) {
      MioType0042 var2 = this.m$$1Vgi6hoo8SnJsDHNaadfyUV9w0RI0GFFP4GivfbfqsZGnOYre2YI5re5roT29363SVz0L81hwRmA7QPLbm3DKh17pCXvqenpI;
      Integer var3 = (Integer)var2.getValue();
      return var3;
   }

   public void m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(int var1, int var2) {
      MioType0042 var10000 = this.m$$1qqifWIhw8Dt8pPAuqFsB39qChgnmaDsAqhE9DxuDFABH2whPbt8hsJLZuqVXpZYjEqwZba4yMfW8ajsguBfn5t3b50JFv5Yz;
      int var3 = var1;
      Integer var5 = var3;
      MioType0042 var4 = var10000;
      var4.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5);
   }

   public void m$$gWLRruIVNX5DdQpgJXT5vDSS1VmYwbmHPWpd5RIjpvBLCywqDnN4wmjglVEnyOvCUp0lUpzmJr2ePJSWuK9sxCt9oTB6utFYr(int var1, int var2) {
      MioType0042 var10000 = this.m$$1Vgi6hoo8SnJsDHNaadfyUV9w0RI0GFFP4GivfbfqsZGnOYre2YI5re5roT29363SVz0L81hwRmA7QPLbm3DKh17pCXvqenpI;
      int var3 = var1;
      Integer var5 = var3;
      MioType0042 var4 = var10000;
      var4.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5);
   }

   public float m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(int var1) {
      MioType0042 var2 = this.m$$DBjKTpDxKujtHr3WXzUhpUcreUpQSjuEh6aheQpjkmpsyT9IGDJKn7CBie5xBiPbiQf3mUlLUSSF1Hp3DSnzF7jPSXPh609iu;
      Float var3 = (Float)var2.getValue();
      return var3;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         ">\t\u009f \u00d1\u009b",
         "W+\u00a1\u00faf\u00f1\u001b\u00dd",
         "\u00ab\u00cc2t\u00d5M\u00eb\u00af\u00c8\u0019\u00b6",
         "^\f\u00ae\u000f:",
         "\u001c\u00f9\u00d9\u0099Z\u00d5\u00ab=2J\u00d5",
         "\u009b\u00f2[r;o\u00e7t",
         "\u00f9:`o\u00fe",
         "3\u00b8\u008c?6H\u0006\u00d0\u000fs",
         "`\u0089\t",
         "w7H[-\u00f2\u00fd=\u0097",
         "\u00cb\u00a4\u0005\u00b0=!",
         "DY\u00de\u0084-z\bC\u00d8X\u009b",
         "|s\u00aa\u00f0\u00d9\u009a\u00a7x|",
         "\u009df\u001e\u0087\u00fdI\u00d7~D\u00b44P}\u00a3\u00deq\u0004\u0087\u00c8\\\u0095'\u001cYS\u00f1\u0018t\u00a1T\u007f\u00a9\u001f\u00ce\u00ac\u009e\u00fa\u00b9\u0006\u0090'",
         "$\u00e1n\u0014",
         "_i\u00b4\u0005e",
         "\u0011Ne$?\u0007",
         "\u00f9Px\u00e7\u009c",
         "\u009e\u0005\u008c\u0088a\u00b7S\u0011\u00ba",
         "\u0085\u00b2Z~\u00f0vB\u00d5\u00e5",
         "\u00c2\u00d2\u00c4]\u0080\u00ec\u00fd\u000eN",
         "\u00de\u00d1\u00d4[k",
         "\u00f0\u0097Y\u001f\u00b8\u0012"
      };
      e = var0;
      String[] var1 = new String[23];
      f = var1;
      long[] var2 = new long[]{
         5048826994752353793L,
         47040472787038886L,
         -3263403868423471360L,
         -130676074364913466L,
         4639243648818173884L,
         2185921640916326784L,
         -2908604263499038622L,
         1800048846908805592L,
         5614234159430435624L,
         6504249921783896593L,
         7109653330395214230L,
         1786234812696625061L,
         6497849430827543308L,
         3843799764391423080L,
         -2208217178023811270L,
         -5485497979663270177L,
         1491786661037609581L,
         7972417873053948989L,
         -1724639910528783459L,
         -4854436043952512347L,
         -8295593991480864665L,
         767523660127554586L,
         6242101999433526845L,
         7819187645518960889L,
         2350767941640257413L,
         -771216948318323776L,
         4587383532580722698L,
         -3880075742111089065L,
         3796701333290692151L,
         -8541709208219580122L,
         -3567077416288762338L,
         4638160437424096536L,
         -2201562201562597525L,
         -6988675820907071968L,
         -6379837918912408702L,
         5919035777276026770L,
         -8658798576433661889L,
         -146035378063023480L,
         -7146069802198806373L,
         8834570482946942497L,
         -2185003822515104589L,
         -1244538646150848356L,
         -8737252837396865521L,
         110260539727263012L,
         -1105817151319299776L,
         2965652854353265012L,
         -6153471981994744709L,
         -5708575462043907178L,
         -519323343275935470L,
         2727182921190876208L,
         2304295026179464689L,
         -2773154645814500302L,
         4260180362541135104L,
         3893038512975140863L,
         4658277901636089314L,
         -3082758822246823530L,
         -7827061906658372123L,
         -5101798718952737366L,
         -6836930200624934137L,
         -7065124539009570936L,
         -7389049287872072085L,
         7498899706749857081L,
         -8528283181989920522L,
         -8822461597227442619L,
         5485316297626134335L,
         -5905724957397049490L,
         1702344882032273967L,
         87980926737138274L,
         5050088153495486717L,
         4282887977214374569L,
         -2987289351495135252L,
         7876302396433647348L,
         -2448274530435317384L,
         -3995281138841505952L,
         7921093957892729527L,
         8432337210915579021L,
         -3749051528553094574L,
         -1874603308542020607L,
         -1377975555014618342L,
         7127518985265815866L,
         -9069967016151003242L,
         6337742927026183314L,
         4458427200383081236L,
         -7642082987093302872L,
         6251282706960945483L,
         191641039611600721L,
         -4810198666271364753L,
         7111678017377198853L,
         -8173258726416791930L,
         -3601862419512473774L,
         -6789152296995816668L,
         7493574756886248048L,
         -2580905685590548559L,
         1280389423762443263L,
         6122425769594373274L,
         -7224743983809882438L,
         7329321376060594362L,
         -5916650459334084568L,
         3230008171664756315L,
         -598483572678203267L,
         3927486411371986082L,
         -3552096392539521065L,
         -9108089720804664366L,
         2295878546542607671L,
         195651104446043366L,
         -2946375155354298290L,
         -5413287886107209952L,
         -7625540225382045209L,
         -1284955950218559762L,
         1978500132346171377L,
         -6737935032742014790L,
         3663208684360043474L
      };
      g = var2;
      Integer[] var3 = new Integer[112];
      h = var3;
      long[] var4 = new long[]{
         2088845189873648846L,
         7361385880990806369L,
         6625920575245795638L,
         7876529310882195255L,
         -6670076357254767673L,
         762566302407369174L,
         -1794377055696749347L,
         2762205636228489748L,
         4996578286229608603L,
         3783000106104451123L,
         5278601812586366989L,
         6334529514447556216L,
         6606060172171861279L,
         9042504466190141120L,
         -1103889851886543158L,
         -5287245198545838421L,
         2861811774306862465L,
         3577760870051036518L,
         6242686667200090407L,
         7117906516020292278L,
         4724530385661906478L,
         6500156187801164443L,
         7014129641693660282L,
         5703133637424351763L,
         5109564891693085708L
      };
      i = var4;
      Long[] var5 = new Long[25];
      j = var5;
      Object[] var6 = new Object[]{
         "X0\u0014&kbS?\u0005i\f`F4\u0005\"7",
         int.class,
         "T\fgbfGZ\u0005 ja\\\u0017\u0004m+?\u007fw3=U<I|\u0003px<\u0011\u000b[!dCRS\u0019\u001dAYG\n,\u0001HGXK\u000e:A|A@$\u0005lfec\u0019\"zUF\u0001\u0001y|;@}\u0005{^n}M=\u000f;NCv\n-\u007fI\u001ac:\u0011JWxp1pIFcvQ\u007fh~PT\u0006.Fk",
         "/.%NJ\u000f$!4\u00016\u0016+!2M\b\u0006",
         void.class,
         "\u00196v;f'\u0017?13a<Z>|rN\u0018Gb\u001a\u0010g*&k\u0016\u0013?+\u001a\u0004!>a{\u0001j,\u001aX+8?:\u0004k$A;\u0013`u\u0006\u001a?<.;\u001c7<:$:~?< 2a#<\u001e\u0016\u0004a=Lf)1E}\u0017\u0018o\u0006:x\u0005\u0000o\u001cL8L\u00127\u0017];,'5\u0015j|C?`\u0000W",
         "\u0010\u000er\u0002gb\u001b\u0001cM\u0006l\u0010\ng\u0017",
         "4P<\u0002S\f?_-M?\u000f1]/\u0002\u0013",
         boolean.class,
         "\u0012Y\u000fI?m\fQ\u0015\u0006wm\u0016[\rA~vVh\u000bMuq\u001bY\rM",
         "GkB (5YcXoJ)^~",
         "H\u001dtL\u0007'C\u0012e\u0003o'M\u001dv",
         float.class,
         "\u007f*p\bq8M\t~\u000160J\u00123\u0000{q\u00141S7+\u000f\u0017\u0007X\u0007f\"\u0017_/_7>h\u001cw\u001d\u000b\u001br\t.(\u0017\u0012l\u0016o\n,\u001bW\u000fd \u00136M+G\u001d4 ~\b%\u0005o&\u0010\u000eY\u0001m\u0004E3i9\u0019ae\rR\u000e;%bTG>\u0007\u0010|6T5f\u0013m-RUi2U\u001ep\u00028\u001c@]",
         "n8*J*\u001e`1mB-\u0005-0 \u00031'y15_\u00174t:0Ip\u0013Mk4R\u001b(u,0H\u0002A0etm\u0004\u0000O+@\u0017t&t\u001cAK28A\u0017=U4\u0014j\u0005|I\b\u001bj,<v\u0017Bn.3B\t\u001dNicp(\u001ei\u000f`@5\u001526Ub\u0013#5o@\u0017\u001aHt\u0012mq7",
         "u=&\b6f{4a\u00001}65,AfsVm>5\u0017xS*y\u000e\u0017:z\b9(\u0007|Y9F jBn\"@\u0011\u001en*\b_\u001di1-\"J\u0016\u001d~\\;R\u001f\u0010Gv/R0\u000bbj\u0013iR<Ym,o*\u0010zy\u0010B\\:]*\u0010B\u0000\u000eSKjz\u0010h?Q\u001c<<\u001cPK\u000fQ\u0014\u0018",
         "Z\u0013w \r&T\u001a0(\n=\u0019\u001b}iP\u0011mD67=\u0001t\"\u0012\u00073\u0005T<<\f\u000f3S\u001a\u00187\u0007.t\u000145!0g=\u001f/\u0016\bQ5\b\u001cU&\u007f\u00045\u0005\u0010.aA\u0018\u0014\u0015\u001e\u000f\u00042\u001fP\u0007G\u000e1{V\u0003\u0006\u0011\t\u001b\u0017|ZF\u001a'Q?a\u000e>\u0002\u0013|\u0006F/\u000b] e\u0007\f|\u0012",
         "\u0016\\G0\b]\u0018U\u00008\u000fFUTMy$q\f|\f1*\u00044T,n\ru\u0014]8;/\nM~\r6\u0018c\t\u000e\u001e)T\\\u0019J\u0001\u000b(w5_\u000f\u001a#}9\u000e\u001c7#}#}\u000e7\u0000a\bX=\u001a e>N\u0000e,{*[\u0002\u001c+\u0005I^\u0001\u000bWk\u000fi#1\u0006TOl^\u0010-W/\u0000,\u0010 ",
         long.class,
         "U\u0018\u0004X|hU\u0018\u0013\u0004pgOS\u0013\u001aprH\"CG!",
         "\r\u0015\u001b{\u0017&\r\u0015\f'\u001b)\u0017^\f9\u001b<\u0010/VbMv",
         "5Nbb.^5Nu>\"Q/\u0005u \"D(t%yp\u0005",
         "\u0011z\u001a\u0016\u000b\u0003\u0011z\rJ\u0007\f\u000b1\rT\u0007\u0019\f@Y\fP",
         "\u00151\u001fn\t0\u001b8Xf\u000e+V9\u0015'\u000f\u001bN\u001a\u0003u067fad+\n\u00029RL\u0013\t\u001c6k3%g\u001a\u0012d01\u000b@\u0004vb\u000b2\u0002=yZ$\u00146%~6$\u00146.\u0006g\u0004hIfsVX;4\u0010^b\u001a\b>\u001d]:\u0010n\u0002![g2\u00104.sU\u0014753\u0004Y$\u000bA'bv6",
         "\u001d\u0006*4\u0010\u0015\u0013\u000fm<\u0017\u000e^\u000e }\u0010\u000bC\fP\u0011\u0010#=+Q\u000b:8I.B\u0003>,A\u0013A\u0000\u0013\u0016\u001f94\u001cNJI5N!\u000bI4\u00005\u000e\r\b\u00189s \u000e\u0015#'P\u0001\r\u00007T\\-\u001dI67f-<\rB\u0017G4\n,\u0013\u0015I\u00142\u00137[R\t\u0003\u001c'\u001a}\f 1:;b3\r",
         ";|Z\u001fN\u00055u\u001d\u0017I\u001extPVE<&+\u0006\u001bd\u0013;v=BL= [\u0000:a= N@\u0001C\\0i\u0018\u0001E<=tL*e\u0003\u001c_39h;5K6\u0001m?\"{#\u001bm;\u0013+?\u0010^'\"H\u0017\u0010l2;L6\u000b~\u0006\u0004I\u0013\u000bS89C>5W\u001f3\u007f6\u0000_ \u0006q\u0001\u0014d",
         "oZ-{,*oZ:' %u\u0011:9 0r`mfv",
         "Y\u000e2\r\u001aQR\u0001#By\\G\u0007",
         "\u001a\u00175\u0007[T\u0014\u001er\u000f\\OY\u001f?Nt\tO\u0004s\u0018q\u0002B(C$UQ@FV#WZ2\u0011u\u001fg]\u001d\u0010h\fXJ!Bt\u0013D\tB7N\u0000yj-EP>\u0005J\u0003>uR\u0001\n8\u0011k&~\n#\u001aU>bT\u0003\u0011\\\u0002]t.\u0013x\u0001eZ1\u0011A0^b\"%\\\u001d`\n=0H2a",
         "\rRM \u0012\u001b\u0003[\n(\u0015\u0000NZGi\r#9\u0004\f\b\u0014-\u0003nR\u0006\u0017\"V\u000e3:(2PoZ{\u0014B\u000fP!u\u0012\u001aQE7:\u001f\u001e0s;\u0003I\u00042S\u001b.7MX\\+ \u000e62pP\u001e!?V~P\t#<\u0001G\u0000%7\u001c9\u0002$\u0005I\u0016*\u007f\t/\u0011E\"\\\u0014\u000f2\u0018P^R\u0018?",
         "9=\u0005<7}9=\u0012`;r#v\u0012~;g$\u0007E'b#",
         "nq7b\u001e%py--y$ab w_\"",
         "z9\b\u00037\rz9\u001f_;\u0002`r\u001fA;\u0017g\u0003M\u001fcU",
         "ruk\u0006\u001e%ru|Z\u0012*h>|D\u0012?oO,\u001cA",
         "4w)z7j4w>&;e.<>8;p)Mlfc0",
         "h\u0016H|P}h\u0016_ \\rr]_>\\gu,\nj\u0005$",
         "dfH\u0004\u0018.znRKu4bk[\u0006B2ai",
         "^<(j'NP5ob U\u001d4\"#\u0016scok78Pf-HL;hF\u0016W0zGR<m}\u000f`Z 5r\fk\u0004\u001fOM\u0005@k>BAzl\u0001!n5!NG!?v>P\u007f+Ln\u0004Q^6EQ\f{\u0002hS5\fOq\u001ejW\u0001Ky\u001b~}?h\n!~a\"MXiuD\t",
         "&\u007f\u0007?\u0000.-p\u0016pj-9|\u001d;",
         double.class,
         "@k#B\u0012JNbdJ\u0015Q\u0003c)\u000b\u000eabTAx#R^I;\u0018INO9~z2N\u0019_e\u001d\n_eO\\\u0019\u0019MoezF\tpdok~,w~Y}\u001c4iFO\\C2\u001cgWHL4BfY]G<jav:G-FyOyK=\u001cu<W~\nSfMoL=\u001cX;Wv-",
         "\u000ee34*}\ff4U&`\u0011Jb1:km-5+{{\u0012dn7'\u0006",
         "r;iqI\u001b5:ia5\u0010gj=a\bE-\u001b\u0015Y\u0004+ +\u0019E\u007fJ-\u001ahpn8\f$\b\"\u000b\u0016:w,VMN9=2,[42!-q\u0004>u\r4p\u0004>\u0004+8~K\u0004\u0014\u0002;Nt\u0017\u0010\u0019\nSKDr;\u0006-~D(8k%lN\u0000\u007f*A\f*\u0002%\u000eay\t{!\u001c\u001c\fK5z+cE\u0010)&V%HJ&:8bIJ6F",
         "#\u0001\u0013V\u0002:&\u000e\u001aTh3\"\u0019\u001dM\u0004\u0001q\\L\u0014VV#\u0014CAW.q\u0018BTh",
         "\u000eN~bRLWNn6h\u001cY^\u0007>\u0015JXNiy\u0014JH2>zW\u0018I\\y{W\b5",
         "^5SB\u0001|Y!\bYowR'\bF\u0003E\u0001gU\u0019P\u0012\u0002)\u001a\u001e\u0012|])T\u001fo",
         "%:oN^\"p<cX/|,2#\"\u0013$p<#^Hj#+_",
         "#\"t\fNC 'f\\1W+?e\u0004]e{~:X1\u000f41:\u001e_P4\u007f;c",
         "\u0002S\u0018\u001aTJ\u0005D[\u0000-\u0010\u0002Q\n\u0019A\"V\u0013VE\u001cu_G\u0010\u0019\u001c\u0007VKQ\u0001-E\u0005W\rO_L\t\u0016\u0015~\u001d\u001f\u0015J[\f\u0014\u0013TRjNG\u000f\b\u001c\u0018GKN\u0010-",
         "p}5\u0018\u0003\u0011=,4\u00013\u0019#-MB\rA1=1\u0019C\u0012&Ap\fAO2//\f\u000fNO",
         "z\n\u0011`HPwZL-3U,Ig}OO\u0016RcxT]65\u0014\"M\b7J]yQTJ\u0005GfT\u00058\fK'L4",
         "!\"q~\u007f\u00160&$s\u0015\u0019\"9}$y+rz%~\u0015L%?zrgE)~bC%\u00165\",1,\u001at:\u001d",
         "Z#\u00146;LB*J)\u0004ot t\u0000eV_;\u0018\u000b9\u0004N\u0018z\u0015;di?A*a\u0005\r\u0018B#u\u0005i\u0018\u001f1MfA\u0006ul{dy\u0015L:yYrfOmJP~?j+HGi7x\r\\Fo\b\u0014\u001b@XpgG+vS\f\u001bB\fT{^at\nDVz\u001fUhDMP\u0014eQoAZiE)|OS&%h:C\f%Z!a_PX",
         "\"mbZA0d.|@z-t=yq\u001aw\n+rO@r\u0002PCi<1=]KL4%\u0006,m\rB\u0001(_c\u007f8s\u0005}jQE\u0010'j}}#9%zoA\u0000\b\u0001T\u007frG6\u001d{Hs+\u0011\u001cQ*\u000e\u0000\n\u001fM-k\"\u0011\u001e^w]E\u0019:X_R6t9tX_A\u0017\b~j0Cv&-nO\n-:q\u0013\r\b:gl}R\btf\u0011",
         "\r(6r\fC\bp<hj\u001fB=6|\u001b\u0019!-!^\u0001\u0014_I0`#\u001cSN?[\u00000\u001e!-I0\u0007\u001eH?@0\u001d\u000bqpa!\u001d^t\n.\u0018C\u0003[\u0004t;%5A/C[4/`w]S\u00114sr[\u0007E\rw}~:\u0000<N+|\u00123\u000e.\u001fa$\u0014\u0007\u007f\u0001H:=Pa4\u0011SD\u0010-0n\u001a\u001f\fqM!\u0000\u0000\t ?(\fA\u0011\u0011",
         "5nz{\u0016Bgb{n)_4c$wEmg'z+\u0016:dm6/TT;mx.)\n3e#![\u0003?$;\u0010",
         "P\u0010r,A\u0019\u0017\u0011r<=\u0012EA\u0006\u001aZ\u000b\u0019V?$t'\rPv#T\u0010S\u001d\u000f\rz\u001b5\u00173xYM-$2?q:P#\u0011{Z8\u0007\\\b\u0005}57\u0002 %^\t1'\u000fye\u0017\u0000\u0016rqq9V\\,\u0002a8\u0007-\t\fo&5\u0010\u0004\u0001m60\u0012\u0002\u001b\u0004\u00077.$yG84\u0002&A\u0004I\u0017Q0>M\u0012\u000b\rM|O\u0005V\u0010##OKWm",
         "\u0000\rn8:OG\fn(FNT\f\u000f<\"\\Tpmkw_E\f6%$H9",
         "eX~@;97E;\u0016Y\u007f0Lx\u0016\u001eoY\u0015w\tf|7JwGg\u0001eX~@;97E;\u0016Y",
         "sz\u0018O<)gq\tNS758\u000e^26uS\u0016H\u0011,\\X3X7\"u^3K\n\u0015K$Ju\u0019\u0010`F=O?\faU\u0010\u0015m\u000eU_\u0010[(\u0012dJ;k\u001dcCp)`\u001f\t#J<{1 Aw,F\u001eoat3\u0019\u00015eV\u0019\u001c\u001f\tgP9t\u0013\u0018_i6u9={~\u001e%c8csFWj4\"kw\u001eo(}m\u0005\u001c4*g\u0014",
         "\b9D\u00034R\u001c2U\u0002[LN{VU \u0016\u0002\u001dQ\u0016\u001di\u001anK7\u001an8\u0011{\u000f\u0006d<kAT\u0000Q;-L,\u0000I9\u001bo\u0013;O\u0012\u0007g\u0006\n\u0016\t\u0012t5cV\t\u0014\u00104\u001fq+0S/&V\u001e,H1\u0002d(\bs\u0002\u0017X[.m\u000b7H\u00134Z\r%[-\u001dO+jK0\r\u0011ikC\u00180\u001a\u001bbOY(+",
         "|b-Q]b%b=\u0005g *b\u0018N\u000e$!\u001eiF\u0015d:p6F[eG'jJ[&8n1V\u0007[|\".P\u001e)~y,Jg",
         "sQ_,'3~\u0001\u0002a\\9'\t\n,\u0002>'\u0013\u000ePl=9\tR\"e1x\u0011c",
         "2\u0006o\u0002S/%NmT#v9\u000b1_ODiJn\t#t2\bkELq:\u001288",
         "fj4g\bJe?:9eNbh07\u0019Hd\u0005.&UCo={ YU\u001e",
         "\u0016 \u000f#n:\u0013(\u0015p\u0013>\u0016#\bN(i@FL'\"+\r:\u0017iq<q",
         "ZdeE\b\u0013T;yDr\u001c\u0019/|s;5_Fm\u0000JA{Z~H<\u001cdA^b\u000bH\bapT8I\t@_H\u000f\u001am^\"\u0007\u001e\u001bT;LK5\u0010gFRK/GGI~@1#J{,AH:E?M\u0007\f;[yGAK\u0000Nxny0&\u000f\\q\t\u0015IZNW^\tHXGD9KGK?aF\u0002\u001cWc\u001cY\u0011\u001bS|wD\u0019\u0005K\u0003",
         "oq}+dz:wq=\u0015\"br\u000b*e>\u000b4?5*?ek?{+B",
         "o`:mm}}o#3\u0015#qd4Gt;m^<Ar:|f6\r~;|3;um5u|[w(yq;f1m(/\u0002",
         "\u0011=,!S\n\u00009y,9\u0005\u0012& {U7Bdq!9P\u0015 '-KY\u0019a?\u001c\t\n\u0005=qn\u0000\u0006D%@",
         "L\r\u0017}}qN\u000e\u0010\u001cncK\u0001B[~\n\u0016BQ mu_\u0019M|\u0010i^DNqkk]C/",
         "9!t\u0010)U~ t\u0000U^,p1\f2GL\u0004\u000e\u000f\u0017cz\u0001\r#o\u0006Y\u00064\u0014\u000bJY04<\nTj0\u0017?+\u0007l\u0016*4\u001fk{<p,-Po\u0012$\u0019)EB<.\u0004hAF vF(\u0001|\u0004q\"-vx'q2\u0011@j .\u0010;qD5\u0016G\u0010j=c&\u00068Uq\u0011\u0019}o\u0006e$ \u001c%\n|\"KFiAd%9D2C~\\",
         "h\u0006\u001ef+./\u0007\u001evW%}W\u001eb\u0016;\u001e?O1-p6%cV,2\u001d\u001egM\f,(4\u001f[./.@kpo\r3 Sy\u001c-\u0015\u0017nz5|1;Ms9-o5\u001cy0\u0018\u0017#NU8&\n\u0017gw\n=\u0010\u0016\u0019f\u0018&\u001c5\u001fW0!3\u0014bJ\t\u000e)$qK4\u0019\u001c\u0007`\u000bn~/G\\t'%3\u001b!7iq/\u0007]l'\"8{",
         "ME\b\u000f{\u000e\u0011F\u000eU\u0005ZF\u0001\u0014\fih\u0011@OT=?\u0016\u000f\u0006TxQI\u000fHU\u0005",
         "?\u000bh\u001fh4+\u0000y\u001e\u0007*yIZ?<2\u0012![>G\u0012%?^\u0005A\u0004?\u0000K,|\u007f\u0012\u0007^+_4e\u0017:D^\u0012\u0015\\Z\rw\u00035\u000fy\r^ n\bz\u0019h\u001f\u0017\u000b`'E\u0014\u0004:E\u001cc\u0004.\fm\u0018_\u0010+8a'A\u0011\u0016\u0001[\twq68k\fW1?Xh7x0:\u001dKu7%/\u00026\u0007>)n\u001a\u0007",
         "aW\u0001['Z&V\u0001K[Qt\u0006bv\n_\n\u0017Xj=U8IWV:I\u0016{gS\u0017N\u0004D\u0002[&\u000e\u0014agJ\u0017R CFI\u0012\u007f7oG\r:H%x\u0006KbK3x\u000fi>q\u0013{|\u000e\u0000HgW_i1Y\u001fqOo\u000bm\u0002Ox]8f#oYo'o6TE\tdr\u0012K{6j\f*Z\u0000\u000b)M`A>\u000f&\u000b5VPH'\u000b%*",
         "\u0000p\b_\u0011\u007fYp\u0018\u000b+'@P\u0016UD\"V`q\u0007Y4\u0004q\u001fXYz\u0005\f",
         "2:iZ?F5<h_\u0001Dws>H~D*\rA~nY\u0019._\u001a]z\u001c<4\u0015@\u001ea\u0011Kum{b\u0011czCN\t&O\u001as~\u001d\"K[L}#\u0013hDLo8=4_8^'5:\\\u007f~&\u0010=J]c\u001f.Ua~l*ezx{Q=\roE9q\n?ZU@\u001c\u0016\u00108$=\u001fj!yXfQ96\u0005\u001f=[?&w\u001dfY%_",
         "tib%=:y9?hF -2#4\u00010Df4#!o6o8b9^tib%=:y9?hF",
         "9M4?$l<\u0015>%B0vX\u0015\u0003\u00190\u001f)\r\u0003\u00054#E\u000e.\u0005,\u0013\u001a-a{5\u00000+a\u001c:#J\u0015\u0011\u0013\u0017\u0014>\u0012-/\t\u0002\u000b*\u0006)6\u0016\u0016\u0001\u0000\u0001\u0016\u00064.'!\u001c3/\u0003\u0007!\u0012\u0011\f\u0014\u0019\u0010\u000f\"\u001a%3,<f.u\u0006\u001fo082\u001f,9\u0000\t\u001f'!\u0018c\u0011?\\{k$H2#208\u0014Oe|+f\t0,'7:t",
         "\u0003ysP<&\u0012}&]V)\u0000b\u007f\n:\u001bS&%SV4\u0002`&\u000037Wnxm",
         "\u007f\b6+{58\t6;\u0007>jY@*{)\u007f70|:\u0003\n9m8N\u0005\u00025i\u000b@;$E6\u001cj\u0010\"2`<Be8N0\nV\u0015<\f3\rG7\u0007>E\u001dW\" MX!W\u0005\u0004$@\u0005u\u00168\u000e4\u000fI\u001bv\u000fJ!y\u0006\u00051O*e\u0017=1[\u0017mb=\b@\u0019I\"v\u0018HF>&y\u0018u(y'y\b\t",
         "ovv\u001eJp(wv\u000e6{z''6zfh5-\u0003GG\ng\u000e-Pn\u0018[3\u0010OZmz\u0019\u0011wG\u000fb\n\u0014R!\u0013h\u0005\u001a\nSiWtJYB\u000eVs8jW\u0010n\u0004\nW#5Wr=}ohO\u0006\u001ewX4{vKTS\u0013p3\u0018hB\u001fEuJqln34L\u007fX\u001al\u0015s\n gu5\u000fQn4bIH\nd2r;JQf(\u000b",
         "qo\u001c\n\u001c|6n\u001c\u001a`wd>Y9\u0012vqb\u007f*\u001f}tt\u0018\r&,pos6\u001ektuj_[\"0Pl\u001e$l\u0004*\u001c8\u001f[\u0005vZ&*Pyh\\\n\u0001B8t`\u0005\u0001kxK\u007f\\\u0005iw\u007fa\u0003%.'M@\u0000\u0002H$}]\u000bYq\u0011_{=^(\u0004*rV\u001fU)L_gYow\u007f_\t\u001enwo#",
         "@E\u001c1wJA@\u000e+\fU\u000fU\u0005\u000eJrM\u0018+\u0014T\u0001ZIY9W\\H0<\u0018OTeB!%obh\u0007.iG@}'\u000e\u0013uJQ(\"\u0012ozj\u0010^nB|Z\u0016:\u001fIpd%\u000b\u001aoPMB\u001a8NB|D\u001bm<L|=\u0000\u0018AvX#>\u0011fKQ\u001cZ\u000fmn\u001b\u0007_Uh\tF\u001b\u0002.`\\SD`",
         "D\n7WYL]Z \thRO\u0010E\b\u0002MAQ7\u0001\u000e\fY`uR\u0012P\u0017\u0012|^SH&P/B\u000f\u0006TY#\u0003\u00177",
         "\u0002hS\u0002\u001a5Pu\u0016TxgY\u007fLT\u0011k`qLD\u0015\r\u0003jZ\u0006\u0005c\\j\u0014\u0007x",
         "\u0018j:hz]_k:x\u0006V\r;u8_s\u001dS>e`^P&|h_\\}mgZABMUCFypjOGDinP']D@smog<Ww\u0019M:\\wi@kHWo\tpn@^7q},5a>RDk9{|V\u001b-IaAY}f4cOo|.g~k\u000fmX~\u00058QNs8t9\u0003_'\u0005<8M\u001djzucQA\u0017>9|WXe<b~M!",
         "Z(o@p\u0019Vrc_M\u0003\u001fog^*\u001a\u007f\u001bX]\u000f>I\u001e[qw[j\u0019bF\u0013\u0017j/bn\u0012\tY/Am3Z_\t|f\u00076H#&~5\r\\\rrK1\u0018q#xVp\u001cu? \u00140\\O\u001b'p5+K8'`\t\u001dY?xB#,w*@\u0015\b7\u000e|pT \bB\u000eO/p\u0014A|`A/\u0014\u000f}\u001d\u0014q\u001cW:o\u0016*\u001eMC",
         "\r)/\b\u0000n\\22\u0001jjNl\n?\u001acX\u000e:\u001bV\u007f\u001f?\u0011' }\u0019\u000f\u0016\u00072L\u0000\u0005\u0011)Z^\txx\"\u0004k$px\u0002!p!:(0\u0006W%\u0018\u0015(\tKY$u\u001f00\u0018\t*%\u0011I\u0018y\u0016&\u001af\u0002\u00054ZZD%\u0001\rZ#^0}v2\u0011L\u0006}!\t a=x\fbW}\u0010\u007f5\f\b}^~H",
         "!g\u001cV\u0003\\0cI[iS\"|\u0010\f\u0005ap;JVi\u000b=rO\u0016\u0007T=<Nk",
         "s>AT\u0017k5b\u0004Qxs&.BU\u001fD{RzR#mxf\u0003y;XK>zB4|x?qq@TePaeAT0fdO'IP\u007fGjGvz=PZ!zTkye\u0016k5x@K\u0002.7zoNDsIlW\u0015$zS|ne3&38d\u0014\u0017FLic\u00174NK]~+A(t>CT\bshb>\u0012Fh6\u007fA[\u001dtj\u0002",
         ";i&,Ni>f/.$`:q(7HRn0po$d96+>Jc-m0P\u001f9-i1\"\u001db/sH"
      };
      m = var6;
      String[] var7 = new String[93];
      var7[1] = "java/lang/Integer";
      var7[4] = "java/lang/Void";
      var7[8] = "java/lang/Boolean";
      var7[12] = "java/lang/Float";
      var7[18] = "java/lang/Long";
      var7[39] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "HUD";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Draws useful HUD elements on your screen.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "HudEditor";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Icons";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "TextScale";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "SmoothWidth";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Parallax";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "Bloom";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "Shadow";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "Radius";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "Strength";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "SafeZones";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "SafeX";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "SafeY";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "Colors";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "Fade";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "FadeOffset";
   }

   // $VF: synthetic method
   private static String recoveredText$17() {
      return "ColorAmount";
   }

   // $VF: synthetic method
   private static String recoveredText$18() {
      return "FadeSpeed";
   }

   // $VF: synthetic method
   private static String recoveredText$19() {
      return "MixColors";
   }

   // $VF: synthetic method
   private static String recoveredText$20() {
      return "Color";
   }

   // $VF: synthetic method
   private static String recoveredText$21() {
      return "SecondColor";
   }

   // $VF: synthetic method
   private static String recoveredText$22() {
      return "Color\u0001";
   }

   public enum MioEnum0412 implements MioContract1193 {
      KEEP("Keep"),
      MOVE("Move"),
      HIDE("Hide");

      private final String m$$snv8E9u5mb65aZkHWt7yA4vtUs3WqkFxEnsJuguBrT0OXmeHyuD09UvpSz6DMxHQRi2pzR4vPMQJPNouNUfpOiGLGyRuPh9Hh;

      MioEnum0412(String var3) {
         this.m$$snv8E9u5mb65aZkHWt7yA4vtUs3WqkFxEnsJuguBrT0OXmeHyuD09UvpSz6DMxHQRi2pzR4vPMQJPNouNUfpOiGLGyRuPh9Hh = var3;
      }

      @Override
      public String getName() {
         return this.m$$snv8E9u5mb65aZkHWt7yA4vtUs3WqkFxEnsJuguBrT0OXmeHyuD09UvpSz6DMxHQRi2pzR4vPMQJPNouNUfpOiGLGyRuPh9Hh;
      }

      // $VF: synthetic method
      private static HUDModule.MioEnum0412[] m$$JDON3zDUBOIDlcD3wv147TI9zdWF9NzU3RIVg1CLIjDlN3FMFo6Hr7qcbNXYohUSewHufbJ3kG3P0jRWBDrTcSF850wGH2LPr() {
         return new HUDModule.MioEnum0412[]{KEEP, MOVE, HIDE};
      }
   }

   public enum MioEnum0413 implements MioContract1193 {
      ALPHABET("Alphabet"),
      LENGTH("Length");

      private final String m$$T3dCWktosqJcIy5CJCP5v1zuTN8fEHcO7gcI2jr9dNzAPHU9HCl18z15efnQ47gthViYQkIGC6980yOEHMXrzWiMTTlvL93Q7;

      MioEnum0413(String var3) {
         this.m$$T3dCWktosqJcIy5CJCP5v1zuTN8fEHcO7gcI2jr9dNzAPHU9HCl18z15efnQ47gthViYQkIGC6980yOEHMXrzWiMTTlvL93Q7 = var3;
      }

      @Override
      public String getName() {
         return this.m$$T3dCWktosqJcIy5CJCP5v1zuTN8fEHcO7gcI2jr9dNzAPHU9HCl18z15efnQ47gthViYQkIGC6980yOEHMXrzWiMTTlvL93Q7;
      }

      // $VF: synthetic method
      private static HUDModule.MioEnum0413[] m$$I6Z4NikzDDVsI2104HFWZnQyPTcKD7FoBarUs4rd8ErrjOZSONgSlEq80qX5uQlyLUyGioQzNk7c4K8j1Z1tvbXlicTEzDsd0() {
         return new HUDModule.MioEnum0413[]{ALPHABET, LENGTH};
      }
   }
}
