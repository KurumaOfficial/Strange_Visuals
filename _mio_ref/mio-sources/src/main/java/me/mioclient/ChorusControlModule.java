package me.mioclient;

import java.awt.Color;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.EntityPosition;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.Formatting;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class ChorusControlModule extends Module {
   private static FeetPlaceModule m$$hJwIMDawNR1nkOqZwuhSomSLO1Pt0CojAqLZRWCUx0Bl9aEJy6r20VRT14KHWTSYHxFvvYCc5TDsWE4VpNmUTVbN48hRvvIyv;
   private static SelfFillModule m$$wB3vO1s0nsr9WlgZQnTI7cWPvLfmBRE14aKHO1MtsLcjkTgLzWidHgCiivqlHYosHX0aNJjvz17kKypuKaMRBzO8VXicznr2W;
   private MioType0042 m$$hU1Ci79Bdxnt4I4uyWlh2ZO4ULn8JwKJk1w2Ayeock7RdoHpzEhgDGdkqLAA7GkPTcDMY4jMIFctNzTAxCjt6aW7ge1sddztu;
   private MioType0042 m$$C8tQb6RIUCwRSSpY78cWpLOlJsVEojBnTsDDf8n95KqR8UXoSiM1joRpVYJNvYzz1UT1olinlC32F9762pLvPP6kOr8WdbW3G;
   private MioType0042 m$$QoNbYzfJVd95IJWX2Ed1tjngXPnqXx2mUhYzwmFlqj6xeNzbQZhlmDZeXCfaLJVUAyAJJzAUwPypFfoFMAeLD1QxZ6Xwya1GN;
   private MioType0042 m$$yfZGs8nNrenBX4mpYQAaGoiucyfd3D39q3zuyaohGmVfuCzJZeicXbul88zNBHutBhdh4J7aCZOHuVf8Z4r4NZWLSxLwDCW6J;
   private MioType0042 m$$iQqVCSef9z7ZFb73aW5k1wRpxoPDo43ZAxXyhEz8BPXzUhOx98L8gVAYx0JUf4LWIYEx5dNa9ZbwoEENfifiplEx5Tje8hhpC;
   private MioType0042 m$$9esm4YoRi7JgMa15QtNGfJnloW5gLzACEQNudTumQFVTx5CyR4PMBiy32Xpsi3ZNoIztduI3OhzhMSCuM6nxQSG3BvhTjQNXW;
   private MioType0042 m$$kvPfT0cbnBHqsYKWVXqu85jIS8iOHyibCiP2KiA9vqFCK075dPlmZTRuOuPtBGn6QWhkr55YoyPoX8nny5YKaNioEnEznjsKZ;
   private final Queue m$$Wc9b2iYMIOxLnCn4X1qLfdNKajgAt3rgzl6x8UucR4eTcUwEmXqD42LSoCEWdyJ1Fk77TMg87ZWDAy3qyZyUZEkRW29fb4guZ;
   private final MioType1226 m$$mKEQQeDw76C98IkiY7KqfQdUd4N7S40bZioJgfMivycel0BO0SSDBd43it7wGg0w9dlKBZZ3McUmNA13KDIN7agPlT10NRMyB;
   private PlayerPositionLookS2CPacket m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr;
   public boolean m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9;
   public boolean m$$3BZLQiFrTuIhK5jaR0XRht7ozkZRWK3e12EKAhHTUloHSQQ5GOrBqfMY1uUxHouuMCGhvL3ENLahMcqUqU8eqKpAvszQl2NKK;
   public Vec3d m$$OuBiF09QIBtFL33OOhrg1ufgVxy0od3CmIpPGPo5jJeAIiLDxRe4yOUPWnx665ZGbJ2uqKJYMNPHWLqs1QsCLzjGlCn9u8ogR;
   public Vec3d m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
   private static int protectionSeed = -1320009167;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ChorusControlModule() {
      super(
         recoveredText$0(),
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.YELLOW))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1()),
         MioEnum1311.EXPLOIT
      );
      ChorusControlModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$Wc9b2iYMIOxLnCn4X1qLfdNKajgAt3rgzl6x8UucR4eTcUwEmXqD42LSoCEWdyJ1Fk77TMg87ZWDAy3qyZyUZEkRW29fb4guZ = new LinkedList();
      this.m$$mKEQQeDw76C98IkiY7KqfQdUd4N7S40bZioJgfMivycel0BO0SSDBd43it7wGg0w9dlKBZZ3McUmNA13KDIN7agPlT10NRMyB = new MioType1226();
   }

   @Override
   public void onToggle() {
      this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw = null;
      this.m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9 = false;
      this.m$$3BZLQiFrTuIhK5jaR0XRht7ozkZRWK3e12EKAhHTUloHSQQ5GOrBqfMY1uUxHouuMCGhvL3ENLahMcqUqU8eqKpAvszQl2NKK = false;
      this.m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr = null;
   }

   @Override
   public void onDisable() {
      if (this.m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9) {
         int var2 = -441022585;
         ChorusControlModule var1 = this;
         var1.m$$a9ry39ut9zKT22RT2AfjdfNSHCwrLmL4EhqPZYPsy8dTHScUEvCmiLCggIby5tSjz926BWiCKgmhRfOuMlaUqOWhd2gjA9Ul8(var2);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      ChorusControlModule var5 = this;
      if (!var5.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         if (this.m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9) {
            int var6 = 1396976350;
            if (!MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var6)
                  .equals(this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw)
               && !this.m$$3BZLQiFrTuIhK5jaR0XRht7ozkZRWK3e12EKAhHTUloHSQQ5GOrBqfMY1uUxHouuMCGhvL3ENLahMcqUqU8eqKpAvszQl2NKK) {
               ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var10000 = ((Entity)var7).getEyePos();
               Vec3d var8 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
               double var10003 = var8.getX();
               Vec3d var9 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
               double var10004 = var9.getY();
               Vec3d var10 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
               Vec3d var12 = new Vec3d(var10003, var10004, var10.getZ());
               Vec3d var11 = var10000;
               double var87 = var11.distanceTo(var12);
               long var13 = 4607182418800017408L;
               if (var87 > 1.0) {
                  ClientPlayerEntity var88 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Vec3d var15 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
                  double var10001 = var15.getX();
                  Vec3d var16 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
                  double var10002 = var16.getY();
                  Vec3d var17 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
                  double var23 = var17.getZ();
                  double var21 = var10002;
                  double var19 = var10001;
                  ClientPlayerEntity var18 = var88;
                  ((Entity)var18).setPosition(var19, var21, var23);
                  this.m$$3BZLQiFrTuIhK5jaR0XRht7ozkZRWK3e12EKAhHTUloHSQQ5GOrBqfMY1uUxHouuMCGhvL3ENLahMcqUqU8eqKpAvszQl2NKK = true;
               }
            }
         }

         if (this.m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr != null
            && this.m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9) {
            EntityPose var26 = EntityPose.STANDING;
            ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Box var2 = ((LivingEntity)var25).getBoundingBox(var26);
            Box var27 = var2;
            double var94 = -var27.getLengthX();
            long var28 = 4611686018427387904L;
            var94 /= 2.0;
            Box var30 = var2;
            double var96 = -var30.getLengthZ();
            long var31 = 4611686018427387904L;
            var96 /= 2.0;
            Box var33 = var2;
            double var10005 = var33.getLengthX();
            long var34 = 4611686018427387904L;
            var10005 /= 2.0;
            Box var36 = var2;
            double var10006 = var36.getLengthY();
            Box var37 = var2;
            double var10007 = var37.getLengthZ();
            long var38 = 4611686018427387904L;
            Box var89 = new Box(var94, 0.0, var96, var10005, var10006, var10007 / 2.0);
            PlayerPositionLookS2CPacket var40 = this.m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr;
            EntityPosition var41 = var40.change();
            Vec3d var43 = var41.position();
            Box var42 = var89;
            Box var3 = var42.offset(var43);
            int var46 = -2037131335;
            Box var45 = var3;
            MioType1226 var44 = this.m$$mKEQQeDw76C98IkiY7KqfQdUd4N7S40bZioJgfMivycel0BO0SSDBd43it7wGg0w9dlKBZZ3McUmNA13KDIN7agPlT10NRMyB;
            var44.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var45, var46);
            int var48 = -1920268977;
            MioType1226 var47 = this.m$$mKEQQeDw76C98IkiY7KqfQdUd4N7S40bZioJgfMivycel0BO0SSDBd43it7wGg0w9dlKBZZ3McUmNA13KDIN7agPlT10NRMyB;
            var47.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW(var48);
         }

         if (this.m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9) {
            double var54 = 0.0;
            double var52 = 0.0;
            double var50 = 0.0;
            ClientPlayerEntity var49 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((Entity)var49).setVelocity(var50, var52, var54);
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.movementVector = Vec2f.ZERO;
            if (this.m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr != null) {
               MioType1443 var90 = new MioType1443();
               int var58 = 544784150;
               boolean var57 = true;
               MioType1443 var56 = var90;
               var90 = var56.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var57, var58);
               int var59 = 1098907648;
               int var62 = 438072730;
               float var61 = 16.0F;
               MioType1443 var60 = var90;
               MioType1443 var85 = var60.m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var61, var62);
               int var64 = 2071592803;
               MioType1443 var63 = var85;
               Entity var86 = var63.m$$ek4o8RnwSluoVK5UdOtKdnzwmuMQyoqp2LtaASzc1lMmJRHkH3O7I2Bs3PCLPr8ribc1K1Pznu2XCjcNgwrtSdqipU8feQjfd(var64);
               PlayerPositionLookS2CPacket var65 = this.m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr;
               EntityPosition var66 = var65.change();
               Vec3d var67 = var66.position();
               BlockPos var4 = BlockPos.ofFloored((Position)var67);
               MioType0042 var68 = this.m$$C8tQb6RIUCwRSSpY78cWpLOlJsVEojBnTsDDf8n95KqR8UXoSiM1joRpVYJNvYzz1UT1olinlC32F9762pLvPP6kOr8WdbW3G;
               Boolean var69 = (Boolean)var68.getValue();
               if (var69) {
                  if (var86 == null) {
                     int var71 = -441022585;
                     ChorusControlModule var70 = this;
                     var70.m$$a9ry39ut9zKT22RT2AfjdfNSHCwrLmL4EhqPZYPsy8dTHScUEvCmiLCggIby5tSjz926BWiCKgmhRfOuMlaUqOWhd2gjA9Ul8(var71);
                     return;
                  }

                  BlockPos var72 = var4;
                  Vec3d var92 = var72.toCenterPos();
                  Entity var73 = var86;
                  Box var74 = var73.getBoundingBox();
                  Vec3d var76 = var74.getCenter();
                  Vec3d var75 = var92;
                  double var93 = var75.distanceTo(var76);
                  MioType0042 var77 = this.m$$QoNbYzfJVd95IJWX2Ed1tjngXPnqXx2mUhYzwmFlqj6xeNzbQZhlmDZeXCfaLJVUAyAJJzAUwPypFfoFMAeLD1QxZ6Xwya1GN;
                  Float var78 = (Float)var77.getValue();
                  if (var93 >= var78.floatValue()) {
                     int var80 = -441022585;
                     ChorusControlModule var79 = this;
                     var79.m$$a9ry39ut9zKT22RT2AfjdfNSHCwrLmL4EhqPZYPsy8dTHScUEvCmiLCggIby5tSjz926BWiCKgmhRfOuMlaUqOWhd2gjA9Ul8(var80);
                     return;
                  }
               }

               ClientPlayerEntity var81 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!var81.isSneaking()) {
                  ClientPlayerEntity var82 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (((LivingEntity)var82).isAlive()) {
                     return;
                  }
               }

               int var84 = -441022585;
               ChorusControlModule var83 = this;
               var83.m$$a9ry39ut9zKT22RT2AfjdfNSHCwrLmL4EhqPZYPsy8dTHScUEvCmiLCggIby5tSjz926BWiCKgmhRfOuMlaUqOWhd2gjA9Ul8(var84);
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0454.MioType0455 var1) {
      MioType0454.MioType0455 var2 = var1;
      ItemStack var3 = var2.m$$VDpPUBamj5yrExfyD9VLXMZnrfdgjUjlU1HF3Tn1EOfiya5wRKNei8kGftITI56Ttas4oVr8ybKB5ef9uwFttm6DUfKKrZD3l();
      if (var3.getItem() == Items.CHORUS_FRUIT) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!var4.isSneaking()) {
            if (!this.m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9) {
               ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               this.m$$OuBiF09QIBtFL33OOhrg1ufgVxy0od3CmIpPGPo5jJeAIiLDxRe4yOUPWnx665ZGbJ2uqKJYMNPHWLqs1QsCLzjGlCn9u8ogR = ((Entity)var5).getEyePos();
            }

            ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw = ((Entity)var6).getEntityPos();
            this.m$$3BZLQiFrTuIhK5jaR0XRht7ozkZRWK3e12EKAhHTUloHSQQ5GOrBqfMY1uUxHouuMCGhvL3ENLahMcqUqU8eqKpAvszQl2NKK = false;
            this.m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9 = true;
            int var8 = -1860666407;
            MioType0431 var7 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
            MioType0557 var10000 = var7.m$$3JrNI5SZeKtLNrBtrdT3k80JV2lH2kawqevfDDytcvlx5WqAig1Au7CTVzFS1e0A6RoQt6txtW5iMgIBEqExe0yYE5hK2hxrW(var8);
            int var10 = -1036018400;
            MioType0557 var9 = var10000;
            var9.reset(var10);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var2 = var1;
      if (!(var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof TeleportConfirmC2SPacket)) {
         MioType1552.MioType1555 var3 = var1;
         if (!(var3.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket)) {
            return;
         }
      }

      if (this.m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!var4.isSneaking()) {
            Queue var10000 = this.m$$Wc9b2iYMIOxLnCn4X1qLfdNKajgAt3rgzl6x8UucR4eTcUwEmXqD42LSoCEWdyJ1Fk77TMg87ZWDAy3qyZyUZEkRW29fb4guZ;
            MioType1552.MioType1555 var5 = var1;
            Packet var7 = var5.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD();
            Queue var6 = var10000;
            var6.add(var7);
            MioType1552.MioType1555 var8 = var1;
            var8.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket var2
         )
       {
         this.m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr = var2;
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      MioType0042 var2 = this.m$$yfZGs8nNrenBX4mpYQAaGoiucyfd3D39q3zuyaohGmVfuCzJZeicXbul88zNBHutBhdh4J7aCZOHuVf8Z4r4NZWLSxLwDCW6J;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         MioType1226 var10000 = this.m$$mKEQQeDw76C98IkiY7KqfQdUd4N7S40bZioJgfMivycel0BO0SSDBd43it7wGg0w9dlKBZZ3McUmNA13KDIN7agPlT10NRMyB;
         MioType0042 var4 = this.m$$kvPfT0cbnBHqsYKWVXqu85jIS8iOHyibCiP2KiA9vqFCK075dPlmZTRuOuPtBGn6QWhkr55YoyPoX8nny5YKaNioEnEznjsKZ;
         Float var5 = (Float)var4.getValue();
         float var10001 = var5;
         int var8 = -894328868;
         float var7 = var10001;
         MioType1226 var6 = var10000;
         var6.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var7, var8);
         var10000 = this.m$$mKEQQeDw76C98IkiY7KqfQdUd4N7S40bZioJgfMivycel0BO0SSDBd43it7wGg0w9dlKBZZ3McUmNA13KDIN7agPlT10NRMyB;
         MioType1208.MioType1212 var9 = var1;
         MatrixStack var20 = var9.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
         MioType0042 var10 = this.m$$iQqVCSef9z7ZFb73aW5k1wRpxoPDo43ZAxXyhEz8BPXzUhOx98L8gVAYx0JUf4LWIYEx5dNa9ZbwoEENfifiplEx5Tje8hhpC;
         Color var10002 = (Color)var10.getValue();
         MioType0042 var11 = this.m$$9esm4YoRi7JgMa15QtNGfJnloW5gLzACEQNudTumQFVTx5CyR4PMBiy32Xpsi3ZNoIztduI3OhzhMSCuM6nxQSG3BvhTjQNXW;
         Color var10003 = (Color)var11.getValue();
         int var12 = 1134395392;
         boolean var18 = true;
         float var17 = 315.0F;
         Color var16 = var10003;
         Color var15 = var10002;
         MatrixStack var14 = var20;
         MioType1226 var13 = var10000;
         var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15, var16, var17, var18);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0776 var1) {
      if (this.m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9
         && this.m$$OuBiF09QIBtFL33OOhrg1ufgVxy0od3CmIpPGPo5jJeAIiLDxRe4yOUPWnx665ZGbJ2uqKJYMNPHWLqs1QsCLzjGlCn9u8ogR != null) {
         Vec3d var3 = this.m$$OuBiF09QIBtFL33OOhrg1ufgVxy0od3CmIpPGPo5jJeAIiLDxRe4yOUPWnx665ZGbJ2uqKJYMNPHWLqs1QsCLzjGlCn9u8ogR;
         MioType0776 var2 = var1;
         var2.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var3);
         MioType0776 var4 = var1;
         var4.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1042 var1) {
      this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw = null;
      this.m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9 = false;
      this.m$$3BZLQiFrTuIhK5jaR0XRht7ozkZRWK3e12EKAhHTUloHSQQ5GOrBqfMY1uUxHouuMCGhvL3ENLahMcqUqU8eqKpAvszQl2NKK = false;
      this.m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr = null;
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1470 var1) {
      int var4 = -338981109;
      MioType1739 var3 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
      PlayerInput var5 = var3.m$$wufYRJr6ONsEBXyIKezkVO5anDIbaN2aIpKsBohpX1KxERZaGb9gLfIgGbgDJl2hz8YIcKyrkGv0QVG0kzFQJg8rlcFvco8JO(var4);
      boolean var2 = var5.sneak();
      if (this.m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9) {
         int var7 = -1417901391;
         MioType1739 var6 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
         var6.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(var7);
         int var10 = 979265132;
         boolean var9 = var2;
         MioType1739 var8 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
         var8.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var9, var10);
      }
   }

   private void m$$a9ry39ut9zKT22RT2AfjdfNSHCwrLmL4EhqPZYPsy8dTHScUEvCmiLCggIby5tSjz926BWiCKgmhRfOuMlaUqOWhd2gjA9Ul8(int var1) {
      this.m$$Ef7zctskouYSf4rcb7a0vPfutCp8xuKfUaRbKejkBOhlX6eKjUJdEajm9B3eYuxnQukJrXzrAmXunl1uNbpLU75yvgnDGneI9 = false;
      if (this.m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr != null) {
         FeetPlaceModule var10000 = (FeetPlaceModule)NativeBridge.module(FeetPlaceModule.class);
         PlayerPositionLookS2CPacket var3 = this.m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr;
         EntityPosition var4 = var3.change();
         Vec3d var5 = var4.position();
         var10000.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n = var5.getY();
         SelfFillModule var32 = (SelfFillModule)NativeBridge.module(SelfFillModule.class);
         PlayerPositionLookS2CPacket var6 = this.m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr;
         EntityPosition var7 = var6.change();
         Vec3d var8 = var7.position();
         var32.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n = var8.getY();
      }

      PlayerPositionLookS2CPacket var9 = this.m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr;
      EntityPosition var10 = var9.change();
      Vec3d var2 = var10.position();
      this.m$$gnOFj1hJTAWhvsaA6OxOJUXUO2REtJyIlTSlixtOMv4oSXJz0YKxfEeIwaRHOVAVjoqc7qYcczftASfccuLnHG8xIBpzpk5jr = null;

      while (true) {
         Queue var11 = this.m$$Wc9b2iYMIOxLnCn4X1qLfdNKajgAt3rgzl6x8UucR4eTcUwEmXqD42LSoCEWdyJ1Fk77TMg87ZWDAy3qyZyUZEkRW29fb4guZ;
         if (var11.isEmpty()) {
            int var16 = (415334437 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
            MioType0431 var15 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
            MioType0557 var34 = var15.m$$3JrNI5SZeKtLNrBtrdT3k80JV2lH2kawqevfDDytcvlx5WqAig1Au7CTVzFS1e0A6RoQt6txtW5iMgIBEqExe0yYE5hK2hxrW(var16);
            int var18 = (-1963051804 + (~var1 & protectionSeed) ^ var1 >>> 3) - -985069372;
            MioType0557 var17 = var34;
            var17.reset(var18);
            int var20 = ((-1723748635 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var1) & 0xFF);
            ModuleManager var19 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
            List var21 = var19.m$$RxVjBeNqpSX1BziYLfdAofJSh1qtNw1TBQ1OVxc8GUEvr2xQ3Gdgjzu5AhO0BWaSxnvRKxlix2KLJcYjiqxpKdEtRWLhYHlGq(var20);
            Stream var35 = var21.stream();
            Predicate<MioType0259> lambdaLocal23 = var0 -> {
               MioType0042 var1x = var0.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi;
               Boolean var2x = (Boolean)var1x.getValue();
               return var2x;
            };
            Stream var22 = var35;
            Stream var36 = var22.filter(lambdaLocal23);
            Consumer<MioType0259> lambdaLocal25 = Module::disable;
            Stream var24 = var36;
            var24.forEach(lambdaLocal25);
            ClientPlayerEntity var37 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            MioType0042 var26 = this.m$$hU1Ci79Bdxnt4I4uyWlh2ZO4ULn8JwKJk1w2Ayeock7RdoHpzEhgDGdkqLAA7GkPTcDMY4jMIFctNzTAxCjt6aW7ge1sddztu;
            MioEnum1317 var10001 = (MioEnum1317)var26.getValue();
            Vec3d var29 = this.m$$OuBiF09QIBtFL33OOhrg1ufgVxy0od3CmIpPGPo5jJeAIiLDxRe4yOUPWnx665ZGbJ2uqKJYMNPHWLqs1QsCLzjGlCn9u8ogR;
            Vec3d var28 = var2;
            MioEnum1317 var27 = var10001;
            float var31 = var27.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var28, var29);
            ClientPlayerEntity var30 = var37;
            ((Entity)var30).setYaw(var31);
            return;
         }

         ClientPlayNetworkHandler var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
         Queue var12 = this.m$$Wc9b2iYMIOxLnCn4X1qLfdNKajgAt3rgzl6x8UucR4eTcUwEmXqD42LSoCEWdyJ1Fk77TMg87ZWDAy3qyZyUZEkRW29fb4guZ;
         Packet var14 = (Packet)var12.poll();
         ClientPlayNetworkHandler var13 = var33;
         ((ClientCommonNetworkHandler)var13).sendPacket(var14);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00f5r\u00faY\u00a8d\u008d\u00fe\u00f4)O\u00b0\u00b9",
         "\u00a5C\u00b1\u00e6\u00a0-\u00ad\u00c1\u00fe\u001b}\u00cc\u00e4Cn%\u00d0\u008b5\u0003\u00ea\u00ff\u0018FH\u00c5\u00e2\u00d1q\u00af\u0004WW\u00a10\u00c2G\u00ceDH.\u00053\u00b2\u00bc\u00b7\u00b2\u00ee\u0019\u0081\u00e1\u0092Q a\u00de\u00da\u009a\u00cd\u00ff(Y\t\u00dd3"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -7144307945613678878L,
         7192541920490869252L,
         -7880735458877655338L,
         2909032363649431430L,
         6433303188092807574L,
         6469595432684957294L,
         6375530138549787224L,
         5343530103308866967L,
         -1027890806979401276L,
         1525325617811778087L,
         -3609445522321747542L,
         5073811478782963249L,
         7760487935318767536L,
         -2817202936729429925L,
         728398443650546867L,
         6564384581815176121L,
         -4631770005828131074L,
         -1977843865691329853L,
         8608451433135768450L,
         -799454818505762387L,
         3248999336705587654L,
         3058884609241753750L,
         8543686276421576642L,
         -6297219463658287070L,
         -3876533169328251596L,
         -2982468749553626305L,
         3678733345818728072L,
         3573745411096284144L,
         2534833870489912559L,
         7946986417946191895L,
         4364953723165301084L,
         6166679161615392879L,
         -1048509534620855873L,
         -3412123766664001009L,
         6426636938684615114L,
         8112123808692969327L,
         2063938867153408481L,
         8792682650403600899L,
         -4090448754304831269L,
         620151658852426906L,
         -3506751092336576183L,
         5460715602848250858L,
         4049063206620710379L,
         24870751796787475L,
         4863117281952426664L,
         4766831927521430337L,
         -828076817103508009L,
         -1832541427361457524L,
         -5016718221372639335L,
         6339939441351811014L,
         -5207159726050100710L,
         -4722347848355996879L,
         -5797214133204488440L,
         7464172417619971312L
      };
      g = var2;
      Integer[] var3 = new Integer[54];
      h = var3;
      long[] var4 = new long[]{
         5433702629691207870L,
         23151667076153456L,
         3642035682541630505L,
         2070615444124198936L,
         1700220336508488898L,
         8163790369670078663L,
         1631989670288189454L,
         8601648047117141753L,
         5016745360484673727L,
         8352947080572381961L
      };
      i = var4;
      Long[] var5 = new Long[10];
      j = var5;
      Object[] var6 = new Object[]{
         "d_\u001a/hDjV]'o_'W\u0010f0f_H\u0007'Kqnb@\u000fWAh\u0002`\u0000Q\u001djRv\u001bsSJ\ru{DQL^b1lG|oa\u0007gM;\u000eqroZe\u000bW1m\u001cx\u000e`\u000e4i{w\u0003*s|@\u000bP;F_E\u007fd0xl^vF\u0010lO?^Y\u0007nCM\u0002Luh",
         void.class,
         "N\u000e\u0010\u000e\u0007\u0002@\u0007W\u0006\u0000\u0019\r\u0006\u001aG<$\u001a\u0019l\u0007:\u0000T\rG*!\b\u0015\u0006U,?\u0003\u0012\u0012J/-+V\u001fq\n\u0001\u001bJ-U\"[\"y2_\u0006(\u0002L\u0001]5_\njRL\u000e\u0003\u0003l\rw\u0000&\u001e\u00162\u000eSZ\u001a\u0013^v,V\u001cz>W5*>\u0013XZ+\u0004\u0018lZo\u0012\f[\u0017\u001b[\b\n",
         "[{h=Wc[{\u007fa[lA0\u007f\u007f[yFA.'\t",
         "6[B:~\u00158R\u00052y\u000euSHs\u007f\u0011mF\u001e!NO9O\t\u001f'#9N^n|,\u001fD\u001c\u0005_\u0017\u0014[52.1:_:\u0010a(\u001dq\u0007\u001bS/\u001eL\u0016=|<5\\<\u000f!3\u0012g\u001aasH\u001fG\u00046S\u00199O\u0018\u0002u\u001d\u0018H\u000f\u0000M\u000fnsX\u0010R\u001ciN\u000b>U7\u0015p;\u0002Y",
         "kKj1\u0005tkK}m\t{q\u0000}s\tnvq**P*",
         "1P\u0005+9 ,E]\tx-4C",
         float.class,
         boolean.class,
         "\u001e\r]\u000f)A\u0015\u0002L@EB\u001b\u0000N\u000fi",
         "@5KAN:K:Z\u000e&:E5I",
         int.class,
         "D8qNS`J16FT{\u00070{\u0007RMph\u0007o\\wQ<\t@raP>5\u0012|Z@\u001e8QQYzm\n\u001bM9s;\u0005h^:S+:OS[M3.TXC]\u0004<YY;g5\u0018\u0017\fIn\u0012fkKv|9\u0011hCgS9\u0018SVY\u0019\ngL^|x\u000e\u0016vx>y\u0018i@S",
         ")j(-c<'co%d'jb\"d:\u0004\nUr\u001a92\u0001e?79jv=n+F).\u007fR\u000e\\<wJN\u0007B#6hu\u000ey:=BJ#c\u001e\u001e\u007fm5P=|g63>;\u0000c4\u0011k\u00060[@tK8\u000blb0La\u001e\\^\u0005R\u0003\rW?\u0006C\u0018\u000b70'{+)`a\tn",
         "x2;\u0012g\u0017s=*]\u0006\u0019x6.\u0007",
         "\u0006MXqF}\bD\u001fyAfEER8\\}<I\u0001yL*Z@\u0000Ky%\u0005x\"hZS)\u0018\u0012eX^SZ\u0005jCw\u0002`GlF!'j!~f|Z\u0011\u0010/\u001eX\u0002[&]x~8Q,o_@\u0005J;{Bs2\u0019E$w%]f0-w#2Y#PU`\u0003e\u0003hZF_JDz\u0017",
         "\u00074<9.'\u00074+e\"(\u001d\u007f+{\"=\u001a\u000ez\"zx",
         "1Rx'T61Ro{X9+\u0019oeX,,h;=\u000f",
         double.class,
         "\u0010\fN\u0006\u0000\u001e\u0010\fYZ\f\u0011\nGYD\f\u0004\r6\b\u001bU",
         "\f\u00134WR\u0014\u0002\u001as_U\u000fO\u001b>\u001eK6\u0019\u001fyhZ\u000e\u000fG|VcCS>Q[k,.,wcq\n/5lh}\u0018\b&@cHM)\u001c/OS!\u0015\u0004TtW,$<tcv0\u0019'rU\u000e\u0015\u0013%q[p(\u001b\u000eWnAL59pnU4\tD_Qc\u001f\r>pXvI\u0016!hy\t",
         "SZj:44]S-23/\u0010R`s\u001e\u0017jy5ce\f\\u,\"n8vo\u0006\u0007\u0005\u001dOy=e/\r\tO#\u001c\u0017jXj<\u0000\u00137G\u000e);\t\u000eo|\u0003\u001b1\u0002dGp4.kXF=\u00019\u0010hi0$n\u001cGJ\u0002\u001d\u0014,H[/\u0007\n(pu 3.\u0012r^0d\u00057[j<gl",
         "Fr6H\u001d Fr!\u0014\u0011/\\9!\n\u0011:[HpUCq",
         "D9*k\u0010[J0mc\u0017@\u00071 \"2X`\u00044Q\u0018eb\u000fR_>F\u001a\u00061m\u0017WK$\\m2ffhfJ\u0011`^o}V6[x8fDJQ}d6OLvh5re6{X$lD=y^\bIJJ|\u0010\u0004H1\u001fEe&GM\f[|\u0010Pc.Nz5`j4f\u001f+~C\u001d",
         "7\u000e\u0007_(U7\u000e\u0010\u0003$Z-E\u0010\u001d$O*4BAt\u0004k",
         "6\neL\u0003p6\nr\u0010\u000f\u007f,Ar\u000e\u000fj+0#U^!",
         "\u000bN\n\u0006A\n\u0005GM\u000eF\u0011HF\u0000OG!Pe\u0016\u001dx\f)\u0019t\fc0\u001cFG$[3\u0002I~[m]\u0004mqXy1^{c\nC\b\u001cBl2l.(Zk^l.(Q\u0013\u000fLRW\u0019f>\u0010\u0001*oK\nR2 bHRXT\u001c^N\u000fz**Qf=\\\r+L\u00111l1_Xw\u001e~",
         ",W-GE\u000e,W:\u001bI\u00016\u001c:\u0005I\u00141mmY\u001dW",
         "Z\u0017r \u0000aZ\u0017e|\fn@\\eb\f{G-7<T?",
         "\u0010\ti\u0007pg\u0010\t~[|h\nB~E|}\r3/\u001a*:",
         "n'UFUJe(D\t?Iq$OB",
         long.class,
         "\u0010(_hD7\u000e E'\u00196\b,HdD\u0011\u000e;Lh\u0007",
         "x,e\u007f}Yf$\u007f05Y|.gw<B<\u000e|p Y\u007f(a",
         "\u0001ir@\u0007?\u000f`5H\u0000$Bax\t<e<H(~_\u0014\"t\u000fG\"h&4+\u001d]\u0018\u0016_oy\u0001\u0004*xo\u0019%\u001e\tn\u0013Y]$\u000f}\fJ\u001c*\u0019a\u001du&\u001a-_\u0013H\u000f=/Dm~W=\u0004j\u0004t#<\u0018Z;u\fg\u000ey1Z?!\b[\u001ea\u000b\u0003\r^3@-c\u0015_ld4",
         "ne$\u00049Vpm>K[Jwp",
         "!\u001b';O\u0018?\u0013=t0\u0018.\u000f4",
         "Iq\\5bWGx\u001b=eL\nyV|MPac>>BuIw\u0017jf\rL\" (]wR,C\u0011jtL_\u00102OwEm@h2zA##\u001a\\{K&\u0006`]LJG\u0011\u000eFSQG8\u0015x`JB\u0019,{vuz*\u0015s@\u0014Q )8z\u001cn\u0019\u001e^\taCF A\b\u0017m\u0005/|",
         "sTR\u0010\u0005\u001e}]\u0015\u0018\u0002\u00050\\XY&)Sv.98<\u007fx\u0018*X\u0006he\t'6\u0002*`\u0019*T JV6\n'\u0004|A\u000bL4\u0007}B\u000b$^2v\u0003:;\u001a0xI;<\u001f\u0017_FJK.3Gx\b\u000f_Ij{%\u0014\r8Ud)9.>Zh=\u00139\u001bTU\u000b(Z2Z\u0003N\r\"",
         "rRv\u000f\u0018PrRaS\u0014_h\u0019aM\u0014Joh4\u0012A",
         "#K}<\u0007>=CgsO>'I\u007f4F%gzy8M\"*K\u007f8",
         "1.\u00144\\.?'S<[5r&\u001e}Yx\u0005\u0018x1|\f6~[!\u0000\"\u001a~\u007fk|)%=n<`%\u0019\u007f~\u0016p*\u0019r^\bB3\u0010\u0002w\fts\u001b\u0003o/\u0001\u001b0\u001ds\u0013o \t\u0012c\nG\u000e5\u001b\u000e\u0012B\u0011d=vas\u00151<@oe\r=s\u007f4x)d!r,Tu\u0010\u001b~\u001bf",
         "\u0000L#\rN7\u0000L4QB8\u001a\u00074OB-\u001dvf\u0013\u0012f[",
         "8\u001c\u001e3\u0011g6\u0015Y;\u0016|{\u0014\u0014z\u0001L1A^8\u001e?\rO\u0005\t\u0016@\u00112}\u0018\u0016A-\u000fdnM]m/So\u0011d\u00008\u0000<>k%\u0018z\u001a\u001cq\u00145y\u001f;|a3E9\nj7LC\u00129Rg\u0003Q67`\u0001\u000fw\f)p4\u0011b6N`?\u001a\t\u001c.=75c\u0015\bf4Af0<",
         "|Zk\b\u001brrS,\u0000\u001ci?RaA5.A\u0006*)4XkN+\u0012\u001bUAy1\b7n(\\\u0003S\u0010r([**\u0002DvX45\u0015G I\"#\u001a^hH\b\\\u0019~S|wR8)Em\u0015W5G'x\u0016\u0002:yUw0\u000e\u0016v]iqQ4j@ZtQ\u001dk%X\u001c71*~G\u0002\u000b\u00029|\u001ba1:Drep\u000b&sxW.\u0004\u001atdy\u001c4\u001fYck#Q\u0017h#{\u00064\u0006Y\u007fO$\u0015\u0005\\RX\b\u0014AteJ\u001fU\u0007,f\\\u001f\\%p\\|\u001c/BNe\b0\f%\u007ftp\u0016\u001c#E@m(+\u0011vKL\b\n#iBY3\u0016E*_},(",
         "P\u0010\u0014\u007fB[P\u0010\u0003#NTJ[\u0003=NAM*Qf\u0016\u000b",
         ".\u0014\u007fu\f*.\u0014h)\u0000%4_h7\u000003.:lXq",
         "s\t|\u0014\u0004g}\u0000;\u001c\u0003|0\u0001v](Ki)7\u0015&>Q\u0001\u0017J\u0001Oq\b\u0003\u001f#0(+6\u0012\u0014Yl[%\rXf|\u001f:/$MP\n4>/G\\['\u0013/GF(5\u0013\f[m\r\u0006>,_[\u001b;A AO\u000e98'?,\u000b:/[Qj<\u0018\u0015\nn*9e4!mJU\u00174,",
         "g\u0015M\u001c]/vU\u0000\u001fe*`\u0015Q\u0014\t\u00182R\bCTO7\u0002O\u0019\u0004!u\r\u000eJe",
         "Gn/\u0004Q`\u0005anW0k\u0010y1\t\\YD=kW\u000e\u000e\u0016{,\u0013Hk\u0003u-\u00120",
         "U6\u00073\f+\u0015;\u00183~*\r8<,\u000207#8)\u0019\"\u0017DI?\u001e+[9\u0015-Npkx\u0007'N1P-L1GK",
         "t0$S\u0012e{7&Q.?%a\u0013&V\u0002T\u0007$\u000fLgx7\u0000\u001a@+E|\u0013.~\u001f[+7\u0004B5k\u0010/\u000escI\u0003v6HcD\n#\u000b_342\u0017)h7h}.%@&H\u0011\fW\u0010\u0006u$6VI\u0004s}<\u0000m\u00104 #[S%G11\u000f\u0010\u0016T#\u000e)T\bEv)jP'r',T\u0016dj-M",
         "e2ckWZj&8ylg^0\nD\r^u+fOQ\fd\b\u0004QSlC/?n\t\r'\b<g\u001d\rC\bau%nk\u0016\u000b(\u0013lS\u00052~\u0011QXv1)\"XT/\u0014o OC'\u0006I4NE\u0018j_(PZw9o\u001e[&\u000b<H<stq\nN,^P\u000f+,,Ez\u0004\u001b\u0015\bW{%4*\u0005O'5[*\u001eUzx&v\f\u0005!H",
         "3\u0000w\"\ru0\u001d5#po2\u0019-%\u001c]f]u\u007fp04\u001b'#\u001er;ZtB",
         "S\u000b''-'F\f+-\u0013!\u0006NlTi\u0002k_\fD~\u0007V&\u0011lY8P\u000e\u000b-pt\u0012 \t,w\u0004\u0010\u0001>ij)T\f\u001bZb8A\u001c3f.\u001bS+6y*\rW]\u001cJM6d9n{+\r\u001480OozV\u0012+I.%o\r\u0016\\^=g\u0012:.b\u0015g_7U)$Z\u0018\b\u0016,6J\u0002gkp$\u001aYWoi4T\u000b0(*zHb",
         "MW\u0011\u000b~.^C\u0012\u0003\u001b+\b\u0003g\u0002EuMOFG\"sKHN\u0018T\u000f^Lk\nI*xmH6E-|EH$*6V^K*Aw\u001cQh\u0005+tMk@8B%\u001c\u0012\u0010\u0015\\\n}lC>g\u0017Mu`\u0004*\u0016o\u0017K=a\tGLV\u0010}\u0003|Ea@c\u0000VJp\u001ezwV~fzq$\u001aH\u001b\u0006%\u007fV\u0017*",
         "\u00052dIAl\u0014r)Jyi\u00022xA\u0015[Tu%\u0019@\fU%fL\u0018b\u0017*'\u001fy",
         "RV[E\t\"C\u0000WB7-I\u000eMs\f\u007f\u0010W5\u0019S/H\u0012XFO&Kk",
         "\u000bi\n\b~3\u0018dS\b\u000e&J\"X,@?>5\b\u0017c?4H[\u0010V<\u001bC|7E%\">\u000f\u001fL.+Vj\u0004^*\u001cmV%?.\\`K\u0010uy;No)|\u0002Ybs\u00141\u000e!>\u0006;k\u00129qK6N\u000e\u0019i\u000f\b_(XMQ/\\\r\u000fCr\u0016^\u0005\rP\u000f\u0006T,\\Tpt11\u0006n\u0007\tm#V57\u001ac-\tp\u000f\u001fq8\\\u000e",
         "3E\u0010%ABt\u0006^9(_'D\r'(\u001a8_\u0000kUF*\u000f[[SN6\u000f\n;VB5?",
         "/S/k6\u0010,NmjK\n.Jul'8z\t$7so(Hhv3\n=FiwK",
         "V+\u0013Ev\u0003\u0015u\u0012H\fYA8\u000b\u001awW#M2FH@?+H[^w]s6o7STqBon\u0005\u0007-?RNr\u0007_\u001e|2P0ZAfl\u0007\\.\u0016oNP\u0016S\u0019\u00122}\u0006y?\u00126|]D\u0003sp`'T\u000bY|~'W7MF\u0002'e;\u0013CB+o\u001d\u001afG\u000fO&\"3N\rtI_o\\]/yYg@]~\u0019\\kCm",
         "{\u0016\u0014pQTw\r\fniA'\u00010c\rS'}_r\u0017\u001e/G\u0005q\u000f_J",
         "\u0007\u001e\u0010t4\u0000E\u0011Q'U\u000bP\t\u000ey99\u0004MT'inV\u000b\u0013c-\u000bC\u0005\u0012bU",
         "Jm]?\u0014b\bb\u001clui\u001dzC2\u0019[I>\u0019ou6\u001bxI4\u001bt\u00149\u001aU\u001er\r{[0\u000b|\fz#",
         "Qp5\"H\u000f@0x!p\nVp)*\u001c8\u00063pppR_e/4\u001d\rCl,M",
         "\u0017\u0017\u0001\u000fgTW\u001a\u001e\u000f\u0015ZM\u0002\u0019\rK]M\u0018\u001dq)ECU\nJ|\u000eU\\p",
         "\u0003Ev.%:SQdpA,\u000b]c\u001fz~P\b\u001br*9\u0006Yu0%xU8",
         "eo|Df`v3}X]bqgB\u000e%u-nxT&ml\u000b\u007f[4mdf G=n\u001d",
         "[\u000b\u0007d|\u007f^\u0019\u00121\u0002\"X\u001a\tln\u0010\tXT62G\u000f\r\u0017ac)M\u0002V2\u0002",
         "NxsPB@Trq,K\u0002\u0006\u0007)\u0010TpV\u000bJ\u0013|\u0015a;}THtqzKsmpgxMkrc\u0013\u0018VIPCW\u000eKKdRx\rz\\o~\u0010\u007fC\u0017hdA)}Fr\u0011v ]\u0016t\u0010S\u0004\"j`tW>MvtSD\u000eRQ\u0014H\u001a\u0007cM\u0013P[\u0006/\\p|T\u0005\u0013WER\u001a(sRIQ*",
         "g{!DAn7{6Szi&87]Fk:N<A!hws\u0004}GQfS&}\u0016jxk?C?U{s#F@Hv}\u0013e\bg3p\u001f[8VJw\u001a\u0005=3K.\u0010EATAP\u0002DJvk~1\u000795Rf<C@\\Av1x\u0015sph\u0001R\u0003mrIjP\u0017Uhz6>E~jtjC\u0019l:/Z\\\u001eua%*\u000f\u001b66\u0014",
         "4{=N}};of\\Ft0dXM\u0019T6=]z\u001aK\bhb}(N\u001a|kI\u001a^\u0017]dl4K\"F_h\u0005JrN`\u0001*q\u0006k|n$rtf>q\u0019MsF:z\u001bq/9nv(B\u0010m9h{i\u0001\u007f{B\u007f.\u0005jA}\"]1|ZB*x\nZK}<h0ew0wj51`\n-i-p\u0005K-n{keN!mK",
         ":^;.aky\u0000:#\u001b1-M\b)P6D<\u001b\u0016{\tb<87`\u0013?=a\rx1`;!*\\&8?\b\u0005+\u001aA\u001f\f-x>@1\n+$=L%=\u0002TiL[j%}\u001de\u001072~\u001aN&iyp\ne\u0006 p'\u0004h\u001a\u0015qJ\u0015M>\u0003\u000eD$^\\\b\r!\u0013\\\u0000aIw1;\u0001,6t,y\u0000Qvi4aQ,*{d:a*\"gdk\u0001/.dT",
         "\n:\\`[!V*\u0007vk{\u000e\"SV\nc\u0012\u0018[P\fb\u0003 Q\u001c\u000f}\b)S#\u0002eT9<w\u0015b\u0014<Yb\u001bc\u0015D",
         "BMM`$R_RWf\u001bRFOOua<\\\u0016\t\u007fxSZHC(\u001bYAUK'uD^OM\u0018",
         "7\u0010XZmw*@[ETcf\u0007\u0000_\u0013w,G\fk\u0006Ewv2\\o;\b\u0012\u0011@1ysQPK\nIzN\reiC4\u0011>a\u0016L\u0018g |lB\u001bu+\u0007:<4\u0012PR\rh'\u0014[Q\u0006`#\u0013-\u0000\u001bA-S\u001fwmT\u0013S=B?K\u0007\u0016.V%d*O\u001cJ\u0014}\u000fl^;ib#M\u0019V6~*N`\u0004&f*\u001b\u001dX46q+\u001bP(6 K\u001e\\+\u0006",
         "\u00074(\u0001 \u0006\u001ad+\u001e\u0019\u0012V#o\u001dw& Mj^^1\u0001BZ0h69bb\u0003G0Gfv,X\u001d\u0013I*\tX\u000f9tZ\u0007y\u000f*6S\u0010T-(f_\n(\u0018>aQ\u000fV\u001d\u0015CR\u0004#\u0017\b?A!r4\u000bus/gO#Q_Xz\u00054VR\u000f)\r\u001ed^\u001er\u0010JMW`&\u0005\u001ao \u001dz\u0017J4\u0010\u001c$\u0019\u001b1t\rr\u0015\u001c\u000f",
         "om]xaL).Er\u0000\u0017|lFul%.!\u001e#\u0000\r~jLu1K+kM\u0012",
         "\\\u0018G\r3LMX\n\u000e\u000bI[\u0018[\u0005g{\u000bT\u0003_\u000b\u0011R\r]\u001bfNN\u0004^b",
         "5=\u001euPx1}\u0012t=q\u007fh8|cv\u0019)$uEO\u0003}(~\\E\u0017*\u000eEZz\u0011\u001f\u00025Dh\u0015;[PwMj\u0003<|V$\u001c\u0019/rG.#\u001dYCQ{16\u001f1tt\u0014|(STO#\"\u001cV~d7%\u00126~P\u0011/3n\\m#<!`ph\t\u001b&llT7\u000b\u001b\f\u0002f3$Rq^tc\u007fbk^}l6\u0003kA*1D",
         "5hg1k\rehp&P\nt+m\u0010:\u0011\u0018cn\u001591\nU$;\u0015V\u0016\\`,!\r9AZ\u0006\n\u0003`|cwh\u0015%`\"\r\u0011Uc`N\r:R\u001bun\b*\r)\\[;kR2_u&\u00146'cd//-\u0005ym\n\u0013\u0011\u0013{D39R8mS\u0014\f\u001e\u001fKb\u0010jW\u0006{FKm\u000b1ae&2\u00178b\u001ct\"\u000f87a(0_c\u0007q$+\u0015ce!$<\u0002X",
         "mQ:bABl@$f{\u0017x\u00050$;\f%ucf9\u001c4\u0010/x';-@'_K\u000f\u0011e5a\"1\u001aE\u0012$$L\u0016T5d@>\u0004\u0016``E)/t<_=\u0010\bj\u0014x:*oI;WA3\u000er'%C9li\u0005v$\u0013\u0018u:g6L\u0014C\u0001b\u0019\u0011,W<[%\u0019eK?\u0019A\u0019*C?w\u0003\u0016k\u0010^b\u0010\u000edC>g\u001c\rT",
         "\u0011}(O&J\u0016x!N\\U\u0006`&J0gV&y\u001dc0\u0001vxJmLU-4\u0015\\K\u0000`vG<N\fcF",
         "YJ\u0001\u0019?PZWC\u0018BJXS[\u001e.x\f\u0010\nBs/^QF\u0004:JK_G\u0005B",
         "\u0017\u0012n0;Z\nBm/\u0002NF\u00050noi3[\n`^I\u000bWgnM\u001b*d/)={\u0001c\u0018>]@*m62\\q\u0001Qk\u001d|IPm\u00066d\u0011VB\u001a/_lSP\u000603Z\fG<?_{\u0000\u0013\f\u001cx\u00114f7j8\u00122I9a2p;Yg\u001fmn)\u0013/\u000b?g6E\u0017Q=Y\nIf,aKZ\u0012V*iWZC6/eTj",
         "\u00121VjxuP>\u00179\u0019~E&HguL\u0011b\u00129$\u001bC$U}a~V*T|\u0019",
         "\u0010)\u0003DAJ@)\u0014SzMQj4]\u001df\u001e\fFPG\u0016E>)]\u0000J\u000f;'wCR\u001b-\nq\u0014X\u0017{\u0004}=C\u0016\"Ac\u0007\u0011\u0000y\u0015D\u0011R\u001f\u0016\u0006^\u0014\u0018B-:LGr!\r&C\u001c\u0010$\u007fA^FhG6\u0006U\u0019Z4{%F\u0007R\u0002\u000fEW9hG\u0019G\u000f8KA\u00044>FY\u0017v\u0002\u0005\u0013\u0012\u0001\u007fx\u0001\bH\u001dv\u0005]\u001a\u0018FF\u0015Q\u0001RF$EQ\u0016E}",
         "2u59\u0014\u001a>y.$z\u001fq8.s\u0000\u000bf%:>K\b\u001eH}x &g]) \u0016\u0014\u001bO\u0007\t\u0005\u0000\u0019q\u0003~7\u001a$L\u0015\u0013\"\u0001,$+\u001e:!6I\n<1\u001f<P\f-\u0015;7ez>!\u0018/%}|0%<_\u0004-\u001f\u001a\u0007z\u0000??\u001e4I>\u0005%\u001a1.( 3K\u0000pwBE\b=tw?\u0019\u001am/G9\u0011\u0006m~'<\u001d\u0005]",
         "za<#U:odi$ne-\"0?VEKG6\u001a\u0017PLJ\r-)?Et-<V_[qc-\r88@\t{ zh|\u000f}5pJP\u0019\b0\\:w=+WZJQ ?\u000ea~Qj\u001b\u00019_J4-(>hq./__Xr# \tQou,\u000b><Qu<\u000e\t>]w4BTk\u007fd3,\u0016d>7Rx\u0005~ko<:\n?8\u000en3\u00040{5;x\u00129\u0001",
         "O'\nb@0\\{\u000b~{#P'P\u0019J#IsQ#\u0010 Q24",
         "1\u007fJ(\u0019\u000e ?\u0007+!\u000b6\u007fV M9b3\u0006\u007f\u0019n0}K:Y\u000b%sJ;!\u0005%~K?D\u0010+\u007fJGJ\u0010&~N\"_\u001e'\u007f6<J\u0012kiV9F\u0011[",
         "!O\u0016\u001c\u0001Yb\u0011\u0017\u0011{\u00036\\ ;*\rHM\u001a'\u001d\u0007z\u0013\u0015\u001b\u001a\u001bT!%\u001e7\u001cF\u001e@\u0016\u0006\\V;%\u00077\u0000b\u0019\u0004\u00042-u5\u0005@\u001a\u001ag\"D\u0006B\u0019q\"M$\u001e#Q!>C \u001a%\r\u001d$\u0011\u000b]+\r\"+?@\u0015:\u0010\u00184a5\u001b\"\u0007=t\u000e\u0007DD P\u00119{@\u0006uJ\u001c\u0011\u0004\u001b!O|G\u0018\u0017pK\u0006\u0001\u0017_bp@\u0018\n\f!\n\u0006\u0017B\u001e\u001aL\r\u0011K\u001c!\u0019F\u0007Bf'\u0014\u0015\u001d\u0002\u000bx\b\u001c\u001e{\u001dq\fL\u0011\u001b\u0018}\u000f|",
         "\u001fC{x0l]G&u[fFK %2j\u007fE 56\f\u001cH-.\"aCT$-[",
         "@H/G[n]W5AdnBT\u001cV\u000f`%H0O\u0003i^S>\u0002[\u0000^E-\u000f\u000e`[I.?",
         "M\u0004oC\u0010>F\u0015i\u0012t?QTiy2\u0018\u0013\u0019Gc,k\u0004H5N/6\u00161Po7>;CMR\u0017\b6\u0006B\u001e?*#&bd\r \u000f)Ne\u0017\u00104\u00112\u0019:\u0016\u0004\u0017Vh1\u001a:$gm\u0017:\u0013CvO6(\"Ew\u001aD&\"<lo9\u001c\u0006\"Rf\u001e!\u000f\u001d6x\u0015\u0004E\u00063\"O:\u0012BlH\u000b'FG\f",
         "\u001e{I%\u0015n\u001da\u001d?(8\u0019`T\u0011\u0013iD5,)U>\u0018aQyA,F\u0005",
         "uDT1M5d\u0004\u00192u0rDH9\u0019\u0002$\u0006\u0014cKU#IBn\u000fnv\u0002Tgu.tD\u00184\u0015+xG(",
         "\nmYPQ*\u000e0\u0017\u0011#tG}dvS}Q\u001fTR\u001fa\u0016.\u007fnic\u0010\u001exN{R\t\u0014\u007f`\u0013@\u0000i\u0016kMu-a\u0016Khn(+FyOI,\t{a@UP5\u001bVy.\u0011\u0018DlXW\u0011hxoSx\u000b\u0014Z\u0013\u0013Z,\u0010c\u0013j@9l\u0018{XR\u000flO@i\u007f4ib+\u001eu\u00027_FAi\u000b4&",
         "\u001d\u001e){tC\u000eB(gOI\u001e7rx3YeGsi)Q\b\u0018o`*(",
         "OJZ{X\"^\n\u0017x`'HJFs\f\u0015\u001f\n\u0016/[BDJ_uP}]\u0007\u001ae`.@\fFi\u001f-]NG\u0014",
         ">1mH)\u0002>.:\u0015[\u0018%(i\u001e>c<4z\u000fd\r!+`\t[",
         "\u0000^u41H\u0003C75LR\u0001G/3 `]\npTv\\\u0012Q.:4SS\u0002O8)\r\fF0;4O\r;",
         "9>\n\tGZz`\u000b\u0004=\u0000.-9\u0014c\u001aL`QQE\fNL,Tw5@z'\u0002~\u0014ra\u001bPG\u0015k{P.\u00015}c\u0012%R\u0019\\E\u0002\u0016q\u001d?\\:QV;s\u007f\u0004\u001ct\u00023L9#CYMz,<^\u001d~zQ\u0015]9^x\u001c\u000bG\u001bLb\u0005\u0014s5~fPQ@/dn&n\u0001\u0014h1\u001aUT_~8`QO\u0005b1\u001d\r]U9\u0001\u001b\u0005AUha\u001e\tBe",
         "!r+\u000f\u0018r$`>Zf/\"c%\u0007\n\u001ds.{[VJ,z,\u0011\u0014*s' \nf$\"q*\u001e^!0d\u007f`",
         ";2\u0019qo3*rTrW6<2\u0005y;\u0004l~\\\"W8/3\u0018f2-!2\u0019\u001e<-,3\u001d{)#-2eu).,6\u0000`'/-N\u001eu+c;.\u001by(S",
         "cq lJX0tc;{Mli9`\u0017\u007f<%c6{Dd/9z\u0004Gym8\u0007",
         "{DD\u0000OZxY\u0006\u00012@z]\u001e\u0007^r.\u001eO\\\u000b%|_\u0003\u001dJ@iQ\u0002\u001c2"
      };
      m = var6;
      String[] var7 = new String[108];
      var7[1] = "java/lang/Void";
      var7[7] = "java/lang/Float";
      var7[8] = "java/lang/Boolean";
      var7[11] = "java/lang/Integer";
      var7[18] = "java/lang/Double";
      var7[31] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "ChorusControl";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to pick the position to teleport. \n\u0001Sneak to teleport.";
   }
}
