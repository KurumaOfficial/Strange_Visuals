package me.mioclient;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.AssetInfo.TextureAsset;
import net.minecraft.util.AssetInfo.TextureAssetInfo;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.explosion.Explosion;

public final class FakeplayerComponent extends MioType0758 {
   private static final Identifier m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh = Identifier.of(
      "mio", "textures/skin_protect.png"
   );
   private static FreecamModule freecam;
   private static SpeedMineModule speedmine;
   private static LogoutSpotsModule m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD;
   private static KillEffectsModule m$$MmsdzkeANpTLf3d4MAJeGbKs1wUp1oulizaBBbFT7OXpvyKrEW3Nebjw8OYqaGuJd37pv5MdqMBlbca6HIRsgELsnpAze3yUq;
   private final List m$$uL736Zkzd2aSRD2ZnH5JLKl5q91RfBe1U4PpbU0PtJcSmLMxnfZw97pYuyuROrnteZJIBhC74DposLILo9mXMCdY2qx2tJen0 = new ArrayList();
   private final MioType0557 m$$GrhmN6dA0bkEAzAGwAczhsy4429bx53bOYoehCTtX67ZgaR9MhdidcYslwCYj2tyUdin44tLNpzK7DMzHVEcm1FdImbF1Am9E = new MioType0557();
   private FakeplayerComponent.MioType0483 m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
   private boolean m$$q5FtIDBXRNNJhvDvAt1RCAjP1CAVJdJiHPkm1PB1wwi2uWbPK94HYqFiJTUt0wDOUc6kRSTVioTYsbbPYthAFSz4i9gy3k86V;
   private boolean m$$7724qVy7Qyq9DtIhQPlqOUBzzzB6gFqBlVg78R4Ch2WL3p6GLC7Xb5BhAHFfS403cwSYzB1XuVwO5XJUQ72lIqVo3V80ALqGa;
   private String name = recoveredText$1();
   private int m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe;
   private boolean m$$6nIFUOMNvTv2KspA8zph81NFg7GAxWnVMxk1K45rsgaIr4FWc0JkHol8zS5qrJl5Jgv5s9BGZb7RNnFZkW09OyVOOv6bDklJj;
   private static int protectionSeed = 1986505073;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] k;
   private static final String[] l;

   public FakeplayerComponent() {
      super(recoveredText$0());
      String[] var2 = new String[]{recoveredText$2()};
      FakeplayerComponent var1 = this;
      var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
      FakeplayerComponent var4 = this;
      MioType0280 var3 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var3.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var4);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$3();
      int var2 = -931208301;
      MioType0278 var4 = MioType0278.fancyString(var2);
      String var3 = var10001;
      RequiredArgumentBuilder var35 = MioType0758.argument(var3, var4);
      Command var6 = var1x -> {
         String var10002 = recoveredText$3();
         Class<String> var4x = String.class;
         String var3x = var10002;
         CommandContext<?> var2x = var1x;
         String var6x = var2x.getArgument(var3x, var4x);
         FakeplayerComponent var5x = this;
         var5x.m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI(var6x);
         return 1;
      };
      RequiredArgumentBuilder var5 = var35;
      ArgumentBuilder var8 = var5.executes(var6);
      LiteralArgumentBuilder var7 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var7.then(var8);
      String var9 = recoveredText$4();
      LiteralArgumentBuilder var36 = MioType0758.literal(var9);
      Command var11 = var1x -> {
         this.m$$7724qVy7Qyq9DtIhQPlqOUBzzzB6gFqBlVg78R4Ch2WL3p6GLC7Xb5BhAHFfS403cwSYzB1XuVwO5XJUQ72lIqVo3V80ALqGa = false;
         this.m$$q5FtIDBXRNNJhvDvAt1RCAjP1CAVJdJiHPkm1PB1wwi2uWbPK94HYqFiJTUt0wDOUc6kRSTVioTYsbbPYthAFSz4i9gy3k86V = !this.m$$q5FtIDBXRNNJhvDvAt1RCAjP1CAVJdJiHPkm1PB1wwi2uWbPK94HYqFiJTUt0wDOUc6kRSTVioTYsbbPYthAFSz4i9gy3k86V;
         if (this.m$$q5FtIDBXRNNJhvDvAt1RCAjP1CAVJdJiHPkm1PB1wwi2uWbPK94HYqFiJTUt0wDOUc6kRSTVioTYsbbPYthAFSz4i9gy3k86V) {
            List var2x = this.m$$uL736Zkzd2aSRD2ZnH5JLKl5q91RfBe1U4PpbU0PtJcSmLMxnfZw97pYuyuROrnteZJIBhC74DposLILo9mXMCdY2qx2tJen0;
            var2x.clear();
            String var3x = recoveredText$12();
            MutableText var10000x = Text.literal(var3x);
            MessageSignatureData var5x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var4x = var10000x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var4x, var5x);
         } else {
            String var6x = recoveredText$13();
            MutableText var9x = Text.literal(var6x);
            MessageSignatureData var8x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var7x = var9x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var7x, var8x);
         }

         return 1;
      };
      LiteralArgumentBuilder var10 = var36;
      ArgumentBuilder var13 = var10.executes(var11);
      LiteralArgumentBuilder var12 = var10000;
      var10000 = (LiteralArgumentBuilder)var12.then(var13);
      String var14 = recoveredText$5();
      LiteralArgumentBuilder var37 = MioType0758.literal(var14);
      Command var16 = var1x -> {
         this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe = 0;
         this.m$$7724qVy7Qyq9DtIhQPlqOUBzzzB6gFqBlVg78R4Ch2WL3p6GLC7Xb5BhAHFfS403cwSYzB1XuVwO5XJUQ72lIqVo3V80ALqGa = !this.m$$7724qVy7Qyq9DtIhQPlqOUBzzzB6gFqBlVg78R4Ch2WL3p6GLC7Xb5BhAHFfS403cwSYzB1XuVwO5XJUQ72lIqVo3V80ALqGa;
         this.m$$q5FtIDBXRNNJhvDvAt1RCAjP1CAVJdJiHPkm1PB1wwi2uWbPK94HYqFiJTUt0wDOUc6kRSTVioTYsbbPYthAFSz4i9gy3k86V = false;
         return 1;
      };
      LiteralArgumentBuilder var15 = var37;
      ArgumentBuilder var18 = var15.executes(var16);
      LiteralArgumentBuilder var17 = var10000;
      var10000 = (LiteralArgumentBuilder)var17.then(var18);
      String var19 = recoveredText$6();
      LiteralArgumentBuilder var38 = MioType0758.literal(var19);
      Command var21 = var1x -> {
         int var3x = 1370966564;
         FakeplayerComponent var2x = this;
         var2x.m$$d5KZhdDRT2fWTESTZIaWjiUPiJ8RkB3Q8eeNN6bEJzF513RWBiDUwsUIvzIZdsx8t2vzeNxe9BgbKIjXMw5MwEvqKLlFBrpsu(var3x);
         return 1;
      };
      LiteralArgumentBuilder var20 = var38;
      ArgumentBuilder var23 = var20.executes(var21);
      LiteralArgumentBuilder var22 = var10000;
      var10000 = (LiteralArgumentBuilder)var22.then(var23);
      String var24 = recoveredText$7();
      LiteralArgumentBuilder var39 = MioType0758.literal(var24);
      Command var26 = var1x -> {
         int var3x = 1044767268;
         FakeplayerComponent var2x = this;
         var2x.m$$wc8W9nfkr5vuxq8P9lshwVBzbml5jA5UtI9auGUBdgu6Xw2SZLbmwvFZjjRrVUkmUkY2LNePa4RMdSOfsWspxkPvosbQBRLhg(var3x);
         return 1;
      };
      LiteralArgumentBuilder var25 = var39;
      ArgumentBuilder var28 = var25.executes(var26);
      LiteralArgumentBuilder var27 = var10000;
      var10000 = (LiteralArgumentBuilder)var27.then(var28);
      Command var30 = var1x -> {
         String var3x = recoveredText$1();
         FakeplayerComponent var2x = this;
         var2x.m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI(var3x);
         return 1;
      };
      LiteralArgumentBuilder var29 = var10000;
      var29.executes(var30);
   }

   private void m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI(String var1) {
      List var3 = this.m$$uL736Zkzd2aSRD2ZnH5JLKl5q91RfBe1U4PpbU0PtJcSmLMxnfZw97pYuyuROrnteZJIBhC74DposLILo9mXMCdY2qx2tJen0;
      var3.clear();
      this.m$$q5FtIDBXRNNJhvDvAt1RCAjP1CAVJdJiHPkm1PB1wwi2uWbPK94HYqFiJTUt0wDOUc6kRSTVioTYsbbPYthAFSz4i9gy3k86V = false;
      this.m$$7724qVy7Qyq9DtIhQPlqOUBzzzB6gFqBlVg78R4Ch2WL3p6GLC7Xb5BhAHFfS403cwSYzB1XuVwO5XJUQ72lIqVo3V80ALqGa = false;
      if (this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP == null) {
         if (this.m$$6nIFUOMNvTv2KspA8zph81NFg7GAxWnVMxk1K45rsgaIr4FWc0JkHol8zS5qrJl5Jgv5s9BGZb7RNnFZkW09OyVOOv6bDklJj) {
            int var5 = 1370966564;
            FakeplayerComponent var4 = this;
            var4.m$$d5KZhdDRT2fWTESTZIaWjiUPiJ8RkB3Q8eeNN6bEJzF513RWBiDUwsUIvzIZdsx8t2vzeNxe9BgbKIjXMw5MwEvqKLlFBrpsu(var5);
         }

         this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP = new FakeplayerComponent.MioType0483(
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player,
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world,
            new GameProfile(UUID.randomUUID(), var1)
         );
         FreecamModule var6 = (FreecamModule)NativeBridge.module(FreecamModule.class);
         if (var6.isToggled()) {
            FakeplayerComponent.MioType0483 var10000 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
            double var10001 = ((FreecamModule)NativeBridge.module(FreecamModule.class))
               .m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw
               .x;
            double var10002 = ((FreecamModule)NativeBridge.module(FreecamModule.class))
               .m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw
               .y;
            double var10003 = ((FreecamModule)NativeBridge.module(FreecamModule.class))
               .m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw
               .z;
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var10004 = ((Entity)var7).getYaw();
            ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var17 = ((Entity)var8).getPitch();
            float var16 = var10004;
            double var14 = var10003;
            double var12 = var10002;
            double var10 = var10001;
            FakeplayerComponent.MioType0483 var9 = var10000;
            ((Entity)var9).refreshPositionAndAngles(var10, var12, var14, var16, var17);
         }

         short var19 = -9344;
         FakeplayerComponent.MioType0483 var18 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
         ((Entity)var18).setId(var19);
         FakeplayerComponent.MioType0483 var21 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
         ClientWorld var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         var20.addEntity((Entity)var21);
         FakeplayerComponent.MioType0483 var34 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
         ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         boolean var24 = ((Entity)var22).isOnGround();
         FakeplayerComponent.MioType0483 var23 = var34;
         ((Entity)var23).setOnGround(var24);
         this.name = var1;
         String var25 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$8());
         MutableText var35 = Text.literal(var25);
         MessageSignatureData var27 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var26 = var35;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var26, var27);
      } else {
         RemovalReason var30 = RemovalReason.DISCARDED;
         short var29 = -9344;
         ClientWorld var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         var28.removeEntity(var29, var30);
         this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP = null;
         String var2 = this.name == null ? var1 : this.name;
         String var31 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$9());
         MutableText var36 = Text.literal(var31);
         MessageSignatureData var33 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var32 = var36;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var32, var33);
      }
   }

   private void m$$d5KZhdDRT2fWTESTZIaWjiUPiJ8RkB3Q8eeNN6bEJzF513RWBiDUwsUIvzIZdsx8t2vzeNxe9BgbKIjXMw5MwEvqKLlFBrpsu(int var1) {
      if (this.m$$6nIFUOMNvTv2KspA8zph81NFg7GAxWnVMxk1K45rsgaIr4FWc0JkHol8zS5qrJl5Jgv5s9BGZb7RNnFZkW09OyVOOv6bDklJj) {
         this.m$$6nIFUOMNvTv2KspA8zph81NFg7GAxWnVMxk1K45rsgaIr4FWc0JkHol8zS5qrJl5Jgv5s9BGZb7RNnFZkW09OyVOOv6bDklJj = false;
         LogoutSpotsModule var10000 = (LogoutSpotsModule)NativeBridge.module(LogoutSpotsModule.class);
         String var10001 = recoveredText$1();
         int var4 = -590672791;
         int var10002 = (Integer.reverseBytes(var4) ^ var1 - 37) + 43 << 16;
         int var5 = -590672791;
         int var6 = (var10002 | (Integer.reverseBytes(var5) ^ var1 - 37) + 43 >>> 16) ^ 1986505114;
         int var9 = Integer.reverse(var6) - 37;
         String var8 = var10001;
         LogoutSpotsModule var7 = var10000;
         var7.m$$5JtxpqSmGVeRLjtXAbMMLWBr0493VIFnbMnXD4Hklu5gaj9n4iCFUb6IvaqADYNbXwyyCNM8erpnLR1Ag6Xb06Fy5sHgnn55l(var8, var9);
         String var10 = recoveredText$10();
         MutableText var27 = Text.literal(var10);
         byte var12 = -1;
         MutableText var11 = var27;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var11, var12);
      } else {
         FakeplayerComponent.MioType0483 var2 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP
               == null
            ? new FakeplayerComponent.MioType0483(
               m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player,
               m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world,
               new GameProfile(UUID.randomUUID(), this.name)
            )
            : this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
         int var13 = ((-1112943862 + var1 >>> 5 | -1112943862 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
         String var3 = MioType0522.m$$YAFqEmkdGEnFKXUjm8VQOMWS7WXRsO5EjtknJDdEbqA6L8054AtJq3J0bPwQccTozhTfn6mrCV6zn3BJoKCsXcJNGeXJoEylk(var13);
         this.m$$6nIFUOMNvTv2KspA8zph81NFg7GAxWnVMxk1K45rsgaIr4FWc0JkHol8zS5qrJl5Jgv5s9BGZb7RNnFZkW09OyVOOv6bDklJj = true;
         LogoutSpotsModule var28 = (LogoutSpotsModule)NativeBridge.module(LogoutSpotsModule.class);
         String var31 = recoveredText$1();
         String var15 = var3;
         FakeplayerComponent.MioType0483 var14 = var2;
         LogoutSpotsModule.MioType1467 var18 = LogoutSpotsModule.MioType1467.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            (PlayerEntity)var14, var15
         );
         String var17 = var31;
         LogoutSpotsModule var16 = var28;
         var16.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17, var18);
         short var29 = 7551;
         int var20 = (-1916907126 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         MioType0557 var19 = this.m$$GrhmN6dA0bkEAzAGwAczhsy4429bx53bOYoehCTtX67ZgaR9MhdidcYslwCYj2tyUdin44tLNpzK7DMzHVEcm1FdImbF1Am9E;
         var19.reset(var20);
         String var21 = recoveredText$11();
         MutableText var30 = Text.literal(var21);
         byte var23 = -1;
         MutableText var22 = var30;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var22, var23);
      }

      this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP = null;
      int var32 = (-752789126 ^ var1 >>> 4) - 643914296 ^ protectionSeed & var1;
      RemovalReason var26 = RemovalReason.DISCARDED;
      int var25 = var32;
      ClientWorld var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      var24.removeEntity(var25, var26);
   }

   private void m$$wc8W9nfkr5vuxq8P9lshwVBzbml5jA5UtI9auGUBdgu6Xw2SZLbmwvFZjjRrVUkmUkY2LNePa4RMdSOfsWspxkPvosbQBRLhg(int var1) {
      if (this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP != null) {
         KillEffectsModule var10000 = (KillEffectsModule)NativeBridge.module(KillEffectsModule.class);
         FakeplayerComponent.MioType0483 var10001 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
         int var2 = (547741038 ^ var1 << 3) + 7759785 ^ var1;
         int var5 = Integer.reverse(var2) - protectionSeed;
         FakeplayerComponent.MioType0483 var4 = var10001;
         KillEffectsModule var3 = var10000;
         var3.m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG((PlayerEntity)var4, var5);
         this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP.m$$mgrR40i9zcyDIJynKOamjUgYZs86gMYsjx1CvPKdlM9qYXTSSwkEaJlXloa5c4GHLhNRHSaRafLpD4WsCtX7lKiszIIYkpiKz = true;
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0515 var1) {
      if (this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP != null
         && this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP.deathTime > 6) {
         this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP = null;
      }

      if (this.m$$6nIFUOMNvTv2KspA8zph81NFg7GAxWnVMxk1K45rsgaIr4FWc0JkHol8zS5qrJl5Jgv5s9BGZb7RNnFZkW09OyVOOv6bDklJj) {
         TimeUnit var6 = TimeUnit.MINUTES;
         long var4 = 5L;
         MioType0557 var3 = this.m$$GrhmN6dA0bkEAzAGwAczhsy4429bx53bOYoehCTtX67ZgaR9MhdidcYslwCYj2tyUdin44tLNpzK7DMzHVEcm1FdImbF1Am9E;
         if (var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var6)) {
            int var8 = 1370966564;
            FakeplayerComponent var7 = this;
            var7.m$$d5KZhdDRT2fWTESTZIaWjiUPiJ8RkB3Q8eeNN6bEJzF513RWBiDUwsUIvzIZdsx8t2vzeNxe9BgbKIjXMw5MwEvqKLlFBrpsu(var8);
         }
      }

      MioType0515 var9 = var1;
      if (var9.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Post
         && this.m$$q5FtIDBXRNNJhvDvAt1RCAjP1CAVJdJiHPkm1PB1wwi2uWbPK94HYqFiJTUt0wDOUc6kRSTVioTYsbbPYthAFSz4i9gy3k86V) {
         List var10000 = this.m$$uL736Zkzd2aSRD2ZnH5JLKl5q91RfBe1U4PpbU0PtJcSmLMxnfZw97pYuyuROrnteZJIBhC74DposLILo9mXMCdY2qx2tJen0;
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10003 = ((Entity)var10).getEntityPos();
         ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var10004 = ((Entity)var11).getYaw();
         ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var10005 = ((Entity)var12).getPitch();
         ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var10006 = ((LivingEntity)var13).getHeadYaw();
         ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10007 = ((Entity)var14).getVelocity();
         ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         boolean var10008 = var15.isSneaking();
         ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         FakeplayerComponent.MioType0484 var18 = new FakeplayerComponent.MioType0484(
            var10003, var10004, var10005, var10006, var10007, var10008, ((Entity)var16).isOnGround()
         );
         List var17 = var10000;
         var17.add(var18);
      } else {
         MioType0515 var19 = var1;
         if (var19.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre
            && this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP != null
            && this.m$$7724qVy7Qyq9DtIhQPlqOUBzzzB6gFqBlVg78R4Ch2WL3p6GLC7Xb5BhAHFfS403cwSYzB1XuVwO5XJUQ72lIqVo3V80ALqGa) {
            List var20 = this.m$$uL736Zkzd2aSRD2ZnH5JLKl5q91RfBe1U4PpbU0PtJcSmLMxnfZw97pYuyuROrnteZJIBhC74DposLILo9mXMCdY2qx2tJen0;
            if (!var20.isEmpty()) {
               int var10001 = this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe + 1;
               List var21 = this.m$$uL736Zkzd2aSRD2ZnH5JLKl5q91RfBe1U4PpbU0PtJcSmLMxnfZw97pYuyuROrnteZJIBhC74DposLILo9mXMCdY2qx2tJen0;
               this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe = var10001 % var21.size();
               int var23 = this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe;
               List var22 = this.m$$uL736Zkzd2aSRD2ZnH5JLKl5q91RfBe1U4PpbU0PtJcSmLMxnfZw97pYuyuROrnteZJIBhC74DposLILo9mXMCdY2qx2tJen0;
               FakeplayerComponent.MioType0484 var2 = (FakeplayerComponent.MioType0484)var22.get(var23);
               float var27 = var2.c;
               float var26 = var2.b;
               Vec3d var25 = var2.a;
               FakeplayerComponent.MioType0483 var24 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
               ((Entity)var24).updateTrackedPositionAndAngles(var25, var26, var27);
               Vec3d var29 = var2.e;
               FakeplayerComponent.MioType0483 var28 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
               ((Entity)var28).setVelocity(var29);
               float var31 = var2.b;
               FakeplayerComponent.MioType0483 var30 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
               ((Entity)var30).setYaw(var31);
               float var33 = var2.c;
               FakeplayerComponent.MioType0483 var32 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
               ((Entity)var32).setPitch(var33);
               float var35 = var2.d;
               FakeplayerComponent.MioType0483 var34 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
               ((LivingEntity)var34).setHeadYaw(var35);
               boolean var37 = var2.f;
               FakeplayerComponent.MioType0483 var36 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
               ((Entity)var36).setSneaking(var37);
               boolean var39 = var2.g;
               FakeplayerComponent.MioType0483 var38 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
               ((Entity)var38).setOnGround(var39);
               FakeplayerComponent.MioType0483 var40 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
               if (((Entity)var40).isSneaking()) {
                  EntityPose var42 = EntityPose.CROUCHING;
                  FakeplayerComponent.MioType0483 var41 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
                  ((Entity)var41).setPose(var42);
               } else {
                  EntityPose var44 = EntityPose.STANDING;
                  FakeplayerComponent.MioType0483 var43 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
                  ((Entity)var43).setPose(var44);
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1042 var1) {
      this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP = null;
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      if (this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP != null) {
         label24: {
            MioType1552.MioType1555 var4 = var1;
            if (!(var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof DisconnectS2CPacket)) {
               MioType1552.MioType1555 var5 = var1;
               if (!(
                  var5.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof DeathMessageS2CPacket
               )) {
                  break label24;
               }
            }

            this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP = null;
         }

         MioType1552.MioType1555 var6 = var1;
         if (var6.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInteractEntityC2SPacket var2
            )
          {
            PlayerInteractEntityC2SPacket var7 = var2;
            if (MioType0927.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7)
               == MioType0927.MioEnum0928.ATTACK) {
               PlayerInteractEntityC2SPacket var8 = var2;
               Entity var9 = MioType0927.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8);
               int var10000 = var9.getId();
               FakeplayerComponent.MioType0483 var10 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
               if (var10000 == ((Entity)var10).getId()) {
                  int var11 = 1075838976;
                  float var13 = 2.5F;
                  FakeplayerComponent.MioType0483 var12 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
                  var12.m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(var13);
                  MioType1552.MioType1555 var14 = var1;
                  var14.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var12 = var1;
      if (var12.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof GameJoinS2CPacket) {
         this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP = null;
      }

      if (this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP != null) {
         MioType1552.MioType1554 var13 = var1;
         if (var13.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ExplosionS2CPacket var2) {
            ExplosionS2CPacket var14 = var2;
            Vec3d var15 = var14.center();
            double var43 = var15.getX();
            ExplosionS2CPacket var16 = var2;
            Vec3d var17 = var16.center();
            double var5 = var17.getY();
            ExplosionS2CPacket var18 = var2;
            Vec3d var19 = var18.center();
            double var7 = var19.getZ();
            FakeplayerComponent.MioType0483 var20 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
            Vec3d var10000 = ((Entity)var20).getEntityPos();
            Vec3d var22 = new Vec3d(var43, var5, var7);
            Vec3d var21 = var10000;
            double var44 = var21.distanceTo(var22);
            long var23 = 4622945017495814144L;
            double var9 = var44 / 12.0;
            long var25 = 4607182418800017408L;
            if (var9 > 1.0) {
               return;
            }

            ExplosionS2CPacket var27 = var2;
            var10000 = var27.center();
            FakeplayerComponent.MioType0483 var28;
            FakeplayerComponent.MioType0483 var10001 = var28 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
            Box var10002 = ((Entity)var28).getBoundingBox();
            long var29 = 4618441417868443648L;
            int var32 = -1032758882;
            FakeplayerComponent var31 = this;
            BlockPos var10005 = var31.m$$0Ln8k3tPmFQRARwUgj7uImKfDW8CViAhfNcxM40zXM2iuXRJlISMlHQ4looc1e2IniGWJxt23u6PMOmxs6bTXH0NrIQzZ1fXR(var32);
            Object var40 = null;
            BlockPos var39 = var10005;
            boolean var38 = true;
            double var36 = 6.0;
            Box var35 = var10002;
            FakeplayerComponent.MioType0483 var34 = var10001;
            Vec3d var33 = var10000;
            float var11 = MioType1623.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var33, (LivingEntity)var34, var35, var36, var38, var39, (BlockPos)var40
            );
            float var42 = var11;
            FakeplayerComponent.MioType0483 var41 = this.m$$kOU5Rl85dGi9Nax8zmbfNw0Z1fPcWnhQN2Jg7Kz1EgIaV6hjwSI524jb7DDOupvcQEVA1KfjbMW5R1jnsc1F6l7nvZ90qhJwP;
            var41.m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(var42);
         }
      }
   }

   private BlockPos m$$0Ln8k3tPmFQRARwUgj7uImKfDW8CViAhfNcxM40zXM2iuXRJlISMlHQ4looc1e2IniGWJxt23u6PMOmxs6bTXH0NrIQzZ1fXR(int var1) {
      SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      int var4 = ((-1169736724 + var1 >>> 5 | -1169736724 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      SpeedMineModule var3 = var10000;
      float var11 = var3.m$$VYaI0CQbtllTBalatniyf17kYALDbb7G681DSsxj0F85P6TvdZvIJFEhNemLZYW5hqO7XMxQeQxsk6fhds1CDbrhQmle0p2qN(var4);
      MioType0042 var5 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$YJcUwwZy2Q7zrjW7kQ8j3G8F2FMLXwFF7lSUTOdh1Dthi04MbqSU5gQzwCDHpPKouR5jwgv7MQNmhhy05hs6SoV7jP05qXaDq;
      Float var6 = (Float)var5.getValue();
      float var2 = var11 / var6;
      SpeedMineModule var7 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      if (var7.isToggled()) {
         int var8 = (-260681774 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
         if (!(var2 < Float.intBitsToFloat(var8))) {
            var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            int var10 = (1557690026 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
            SpeedMineModule var9 = var10000;
            return var9.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var10);
         }
      }

      return null;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void e() {
      k[0] = ".qfQ5E x!Y2^myl\u0018ez\u000e~\u000b\n\n_.}xv.L\f}yM?@0Q\u001b\u000fhE\u0014W\u001e\u007f0r*x;_\u0018P\u0005{\u0004I\n]\fs\u0019qeE\u0016s\ty,ItwzY\u0015s\u000eU\u0005\u000e$\u001f\b];],A&l\u0002[\u0017l\fw+\u000f1C7_\u0010t.dq\"=d\u001a";
      k[1] = "!(lE\u0016>!({\u0019\u001a1;c{\u0007\u001a$<\u0012)]N`";
      k[2] = int.class;
      l[2] = "java/lang/Integer";
      k[3] = void.class;
      l[3] = "java/lang/Void";
      k[4] = "[,n\u000fT/P#\u007f@3-E(\u007f\u000b\b";
      k[5] = "cXifbocX~:n`y\u0013~$nu~b/|<";
      k[6] = double.class;
      l[6] = "java/lang/Double";
      k[7] = "b\u0015#[`Pl\u001cdSgK!\u001d)\u0012NjF&nX{Yj@dGy[x\u0002NLnZc(NeoR6!jajz`2K|9nU5N\u00079O[B}Uf\fn\u0004zUCX>\u0018^GhHgFAz{t?\u0006h\u007f~pF\u0016kpdZN\u001ez]glM\u001cWC0mV\u001cz\u0000]\u001bbT)bAfl*8X]Qf\u0018fWaVz6Tgd{}$k\u0002lJ=4Ng}{a\u0000lF~~L\u0017@G:V{\u0005W\u0006|\u000ex\u0013W\u000f^RB3T|9l{Gx_^]j?^OXg^\"`xjTU\u0003@YXK\\\u0016{E>\bA2d{";
      k[8] = "\u0010EEE\u001c}\u001eL\u0002M\u001bfSMO\f2G4v\bF\u0007t\u0018\u0010\u0002Y\u0005v\nR(R\u0012w\u0011x({\u0013\u007fDq\f\u007f\u0016W\u0012b-bEC'e(\u0019Eb)\u0012\u001bK\u001a!\u001cT\u001cK?uLH8Y\u0014e\u0015\u0016'd\u0007YMV\u000ea\u0002]4F\rn\u0018w<N\u001cC\u001bA?L1]L@$L\u001c\u001e!";
      k[9] = "FSZ<\u001bWFSM`\u0017X\\\u0018M~\u0017M[i\u001c!E\u0006";
      k[10] = float.class;
      l[10] = "java/lang/Float";
      k[11] = "/'\u0015G\b\t!.RO\u000f\u0012l/\u001f\u000e\u0014\u0001t*L}\u00025z)^\u0018->\u0004\u000ean7\t'7p\u001e\u0006*1soN\u0017.\u0017;r{\u0018,\u0016/Mp\u0016\u0017.\u0005Se\u0012\f,'uD\u0006\f88\u007fG\u000f.\u0004\u000e\u007fp'\u0012s\u0004M[\t\u0010\u001a\u000bPG\r2+)vo7$+\u001ai\u001a\n_\br|A(";
      k[12] = "Go*\u001dZsGo=AV|]$=_ViZUo\u0000\u0007#";
      k[13] = "rD\n=L`rD\u001da@oh\u000f\u001d\u007f@zo~L \u0019";
      k[14] = boolean.class;
      l[14] = "java/lang/Boolean";
      k[15] = ",Bl#GT\"K++@OoJfj]T\u0016F5+M\u0003pO4\u0019x\f/w\u0016:[z\u0003\u0017&7YwyU18B^(os>G\b\re\u0015,gUp\u001e$}\u001fq(T\u0012\u000fyW\u0012^\u0018=^i/E\u000f)CZ\u0018\u0016qvv\fwi\u0004\u007fv\n\u0018V\u0017\u0002TI)j7:[ouEp(\u0016";
      k[16] = "\b/e9\u001f[\b/re\u0013T\u0012dr{\u0013A\u0015\u0015#\"K\u0004";
      k[17] = ">AG\u0019\u0014f>APE\u0018i$\nP[\u0018|#{\u0001\u0001O;";
      k[18] = "2l\b\u0012IL9c\u0019]#O-o\u0012\u0016";
      k[19] = long.class;
      l[19] = "java/lang/Long";
      k[20] = "\\:E\u0011C\u000fW5T^+\u000fY:G";
      k[21] = "3\u0019)_\u0017\u001a3\u0019>\u0003\u001b\u0015)R>\u001d\u001b\u0000.#lCCD";
      k[22] = "\u001fu\u0006D\u0004T\u0011|AL\u0003O\\}\f\r:ZFBa}'\u000e\u0017vz^\\b F\u001a\u0010#t\u0013I\u0011p+\b+~\u0010g\u0003s\u0005yp\u001c\u0001P\u001fiO~\u0015VBJp\u001f$B7|rz\u0017x\u0003e\u0019o?]9@\u001ec/\u007f\u0014 \u007fy$}EB\u001edUB9U}O.k\u000bb`X\u001aY\u0001)}X<";
      k[23] = "!Ol8{7!O{dw8;\u0004{zw-<u*.$j";
      k[24] = "R\u001fG2E\u0006\\\u0016\u0000:B\u001d\u0011\u0017M{{\b\u000b( \u000bf\\Z\u001c;(\u001d0m,[fb&^#P\u0006jZf\u0014Q\u0011B!H\u00131j@\u0002R\u0003\u000e\bT\u0004\u000f 1ie\u0010z\u00163\fV*N\u000fX\u0019~\u000ft*_\u0015n-YJ>\u000fe/\b(_\u0012\u0014\u0010t?<9o9F\b!.[\u000bLC<.}MR^M\u000bd0\\ \\1x\u0007V\u0012\u0002>D\u0000J<0\u000eA-M.\u000fkI\u001c\r>*\u000eX-Q\n\b/[(|\u001d$.\u001f\u0000K\u000f3oYXH\u00193f{\u0004r90\u0015\u001c:KM\u001c6{\u000bZ5:&}1n(\u0004\u0011O\u0002e\t$0}\u001dl\u001c\u001f,\u001b^q8\u0000\u0012";
      k[25] = "b\"W\nN+l+\u0010\u0002I0!*]C\u0016\tY5J\u0002m\u001eh\u001f\r*q.n\u007f-%wrl/;>U<Lp8^b>J#/\u0014J(z\u0012,\"A\"=s<WI5cv\u001a\u0014Ks~s-+\u0012\u0006}\nN\u000fU\u0013Fv\u001d\u001e`0C\u0002)\u0015^\u0003X\u000b\u000b5J 9#\u0014\"H,K\u007f\u0001PN";
      k[26] = "B_e,\u0018_IPtceGZW}*";
      k[27] = "q&\u0018|ET\u007f/_tBO2.\u00125\u0015SM:\u007f|Bl*rEvjMp\u0005\u0005DCuXwZi]\u0002x,a#@u{5\u0007tzPe%bhXQF%}^\u001biY(_c{Q(1WXN_xubk\u001dau7@^_\\I\u0015@sB\f[\u0013\u000et|nn\u001aa{xKO*p)G";
      k[28] = "W\r\u0019O+I^\u0003\u001a\u0006hDF\u000b\u0013\u0000\"OQ\u0010Z\u00033OX\u0006\u0011\u0013htQ\u0013\u0001\b4CP#\u0006\u00063KQ\f\u0000#3OX\u0006\u0011\u0013";
      k[29] = "\"FXw\n\u001e+H[>I\u00133@R8\u0003\u0018$[\u001b\u001a\b\u001c,H[=";
      k[30] = "#\u007f\u0019\u0013\u007f;*q\u001aZ<62y\u0013\\v=%bZ_g=,t\u0011O<\u00152w\u0001Pw:4R\u0001T~0%b";
      k[31] = "}UaoP7s\\&gW,>]k&h0SZ\u0002W{\u000fxe$WX.c\u007fyV\u0001\u0014{]&PA3_J~Th\u001c(v\u0007tl4{R\u0006Zj2'Q\nN]\u001bW\u0005\n0\n<~q#{W+}v\bM\t`sf#m@i$h.quhIy\u000bUc\u0017GH\u00187h\u0014\"\u007f\u001ak\u0001";
      k[32] = "Qy\u0001?WiXw\u0002v\u0014d@\u007f\u000bp^oWdBsOo^r\tc\u0014J[b\tc[jsd\u000bdWc\\b.dSjVs\u001e";
      k[33] = "Vm1}6\u001d_c24u\u0010Gk;2?\u001bPpr2)\u0015@o9=/\u0001\u001bC.4.\u001fPl(\u0007\"\u0002P";
      k[34] = "\u0005n|r\f/\u000bg;z\u000b4Ffv;0t]D$M$\u0012.}\u0016}\u001fv\nQ\u001bX\u0012\u0019\u001cO\u0002~\u000e\u0004[j?e7._cf^\u0004u\u000by6]\u000f\u0014?[dt\u0015&\u0005=>|\u0007,\\9*.=\u0019$:&V!-ZL\u0019JR\u0018:Mc{\u001d(\u0011A\u0015RP4\u0007j\u0016.*\u0019\u001dG<X5";
      k[35] = "\u000e\u0010b\u0017=a\u0000\u0019%\u001f:zM\u0018h^\u0015^PD\u000e<<l1M\u0002?dm\r\"5\u0012:=\u0016L86\u0003m/\u0019.(0bV\u001d\u0007L.@\r\u0019(\u0002`Z \u001a.\ba8(\u001a4\u001e:e+8\u0002(:{[@=\u001d\u001e;\u0000>{*a>\u0012&{0\u0017~[4#;\u0006};\u0001!91:T\u0019t,\f";
      k[36] = " z3Xn*.stPi1cr9\u00117\u0012\u0003Eio4$\bu$B4|\u007f-u^K?'oI{Q*~ZUrO5?xn{t,4RQVn\b\u0017ov@]+uw-F3-\ts/df\u00109K[\u0001F.\u0002|yEAw\u0017LEp_\u0015\u0004G$sN\u000e\u0002'+Rv= pz|c";
      k[37] = "L\u0002(\u0002\u000b!G\r9Mj/L\u0006=\u0017";
      k[38] = "\u001a[XVZ\u0001\u001a[O\nV\u000e\u0000\u0010O\u0014V\u001b\u0007a\u001eM\u0001Y";
      k[39] = "k.RIn'k.E\u0015b(qeE\u000bb=v\u0014\u0013U6~";
      k[40] = "l[^-J|rSDb(`uN";
      k[41] = "\fyU5L#\u0002p\u0012=K8Oq_|}z\bk\n\u000fr\u0014\u000f/\u0018\u0014\u0014\u00160.\u00033\u007f\u007f8TI\u000e\u0011\u00156,?(m\u0003\r(\u00116R\u001b&N\r*C\u001a\rT\u000e\u0010s\u000eXRO1s9#JK\u0012jx\r{\n\u001fJ~;oH>]\u0003SoH-]+\u0018(7)I\u0004\u0013S\u0010\u000fc$Pr7<h";
      k[42] = "@\tC\u0003K)@\tT_G&ZBTAG3]3\u0000\u0019\u0010y";
      k[43] = "\u0000\u0006\u0019AKg\u0000\u0006\u000e\u001dGh\u001aM\u000e\u0003G}\u001d<Z[\u0010";
      k[44] = "k\u000e2\u001bk\be\u0007u\u0013l\u0013(\u00068RH?K,N2V*g\"x!6\u0010p?i,X\u00142:y!:6R\fV\u0001I\u0012d\u001bkGZ\u0011e\u0018k/0$nYZ0t&`\u0013[7q\u0001G\u001c*@@%_\"h\u00041_r!E\u001fc.M>I2@(B2]\u0018W\rL\u000fk#4$BY.\u0006L";
      k[45] = "{4+\u0000M\u001ee<1O\u0000\u0004\u007f6(\u0013\u0011\u000e\u007f!s5\n\u0006t\u00003\b\u0017";
      k[46] = "\u0018P\u0012AI3\u0016YUIN([X\u0018\bh&%}UXT\u001d\u0004^{dY4\"^TDL0FS\u000fobh'et\u001cd\u0015GYUEH\u00142g}D\u0019;\u001e\u0004\bAu8\u001dE]J\u0015\t\u000fo\rjP+\u0018rPbfl\r[^ej5\u0003{q\u001aE,\u0012\u0002D~Q\u000e\u0007\\V\u0014s\u0016\"p]Ur";
      k[47] = "k(\u0000j4?e!Gb3$( \n#\b7o\u007f~Q:\u0006Q(c0\u0014hCxVv\f92zFr($~yaQ\u0017\u0012q5\u001dt\u001f\u001b`#g@\u000e\u0002o=m5\u0018\u0015o\u0019vi\r\u0011|\u001eXo\u0004#7\u0015Vq,:5:vE(*C\u001b\u001df>a|\u0006Xq\u0014)p9\u0019Nn3O\u001c{lh";
      k[48] = "rV6,}\rrV!pq\u0002h\u001d!nq\u0017olv2%T";
      k[49] = "n\u001b)\u001fj;`\u0012n\u0017m -\u0013#V:.MK1\"K%H\fv\u0019Kga.6?[!B\u001fI76\u001fu\u0004O\u0006B31.P\n5l6\u0004E\u0001A#G\u001d]\bL\u001am\t]'W?q5fE`\u0004v\n`=L'b6MKf\u000016M\u0017R\u000ePLu\u00074bJ:3+@\rP)^\u0003D";
      k[50] = "F\u001cXh7#3<Sg&lN$@`/%&";
      k[51] = "iE0Q\u0016#iE'\r\u001a,s\u000e'\u0013\u001a9t\u007frLC";
      k[52] = "\u0018\nGi/&\u0018\nP5#)\u0002AP+#<\u00050\u0002u{xR\f_&1<)Z\u0006u{";
      k[53] = "YZ(\u001ea&GR2Q\u001a\u0006z\u007f";
      k[54] = "\b\u0019c*\n\u0004\u0006\u0010$\"\r\u001fK\u0011ic\u0012X),~2\u0014'U/\u000e\u0016\u0006X5?\u0005\u0000\"\f!;y~U($$x\"$\u0000\fK=\u001d6;\b\t}uQ\b\f>\"\u000f/\u0007\u001c4\f\u001e;\u0019\u0014O\u001ct\u001a:1\u0013\u0000+Z\u0013\n\u0006\u0018\u0003Z;R\u001a(,\"S\u001c\n(&0\u001e\u0001\u0014~&\n\tQ?\u0005>\t";
      k[55] = "N@\u000bw#]@IL\u007f$F\rH\u0001>;\u0001ou\u0016o=~\u0013vfK/\u0001sfm]\u000bUgb\u0011#|qb}\u0010\u007f\rYJ\u0012U@\u001fbNP\u0015(xQJgJR\u0006^ZmdC\u0012@R\u0016t)3cwJhvsJL_p^sb\u0014C@q\u000b\nZS@{\u0019GGM\u0016{#P\u0017fmc \u0016N\u0001\u0001{\u0002A\u0010pps\fsYfRo \nnLRN\u0012@`Rsn&^L\u001c`P\u001b@nJ\u0013#}{NpJp\u0005\u0001pupo&\u0005zIPr0uS\u0010\u001dVxEbQVh\u0002qd\u0011vj=tSCGw tiin^\u001eXe\u001cQJrYY|w\"";
      k[56] = ":,T#-N4%\u0013+*Uy$^j\rf\u0019&2\u001a\u001ch:\b9)\u0010Sg|\t<\"u\r(M4}s\u001a\b\u000f\u0003\u0012h\u000fp0|\n\u0016/{.y\"@\u0004 <#\u0017K'#,6\u0002F!\"3\u001c\u000fv#\n\ry\u0010\u0012\u0010\u0019;w\u0001`e\u000f1}*O'\u007f\"\r3f0\u001d\u001e\u0001\u0013D\u0011\u001bJ!\u001c";
      k[57] = "?j\u001c|VL6d\u001f5\u0015A.l\u00163_J9w_1TM(`\t&\u0015`3h\u001c3UG\u001fj\u001f&^[(";
      k[58] = "<D&4\u001ai7K7{wi7V#";
      k[59] = "R\u001f\u0019\u0010R]R\u001f\u000eL^RHT\u000eR^GO%_\u0007\t\u0004";
      k[60] = "&`9*<\\(i~\";Geh3c\u0010p<@r+\u001e\u0005\u0004hRt9t$aF!\u001b\u000b}Bs,,b92`3`])v\u007f\u0011\u001cv\u0005cq\u0000\u0017|\t2b-\u0017|\u0013Ap-4`8dC\u0000\u0014d\u000er~\u007f\u0018z\u001ag|\u0006\u001f\u0004yb\u007f\u0011cj?U]+2U\u007fP \n\u0019V\u001f<R\n\u0014";
      k[61] = "\u0001WTh\u0013~ATXn\u007f\u007fPTSs\u0013M\u0004\u0018\f%N\u001a\u0006M\u000bt\u0010xMU\fz\u007f QKAk\u000ejB\u0012X\u0014";
      k[62] = "v2>%\u0001g612#mf'19>\u0001Tw}bim:;&!\"\u001fbv})YWo)?&(\u001d|p&Y";
      k[63] = "\u0014pK\u0014\u0015\u000f\tw\u0017_p\u0015\u00046\u0013H\u001c'VqJ\u001fApR/KO\u001f\u0012\u00197LAp";
      k[64] = "n\u0012N\"CY.\u0011B$/X?\u0011I9Cjo]\u0015a/\u00026\fM7O\u00053\u001dH^\u0015Q1\u001fV/_Bh\u0006)";
      k[65] = " \u0001C@\u000bHk\u0019DNdOv\u0018\u001bG\b}\"\\A\u0019Z*'\r\u0006N\nZg\b\u001eBd";
      k[66] = "\u0007IeLD_GJiJ(^VJbWDl\u0004\r;\u0000\u0019;\u0000S:PGYKK=^(";
      k[67] = "%\tF>]De\nJ81E5Z\u007f\u001b\b{%8o\u0001nAV*|\u0010\bLX/\\\bNxS\u0004`s}]&,z\r[Nu/E(Nb[\u0018{(pF|Mz\u001bwPyIa\u001bQ{{\u0015B\u0002J\u001cw\u0016\u001f}OLw\nH2W@ \u001ag(}}XOd/H\u001bi\u001d\u001ay~fRG@B\u000eDx\u0012H\"\tAi\u0017!x]Ck\tP2N\u001arv";
      k[68] = "S\u007fr~aa\u001c;ok\u0005g\u0001hQYTi\u007fykEccM'dyd\u007fc\u0015T|Ixq*1tx8a\u000fTeIdU-ufLIB\u0001t\"d~P\u00165d<}F\u0016<F`Gf\u0015O!^~\u00129lFooj\u001f|@U[w!KrfPV\u0001j@yYC:v&:Dg%H\u0019im\u0010{n(j~L|\rgjiJx=(br]Ddp4}G$6wk8-";
      k[69] = ":\u0013s\u0019\b\t.Rt\u0000a\u0001-E\u0017\u0019\u0010\t(Yl]\u0003\u0006 )~\bP\u0017+I,\u000f\u000fRA";
      k[70] = "\u0006\u001eRX\u0014\u0018\u0016\u001c_I\u007f\b\f\u0010(G\u0003\u00126\u000b,B\u0018\u0000\u0016l[W\u0014\u0011\u0011\u001e\u0003\u001aO\u0019jS\u0006G\u001b\u0000\nT\u0003V\u001ei";
      k[71] = "E\u001ak\u0002NO\u0018\u0017i\u0019rHE\u0014l\u001a\u001ez\u0015V6Mr\u0014Y\u0003t\u0006\u0000L\u0014X|}";
      k[72] = "Q\u000b>\u0001PRRTt\u0005-MN\u0010.\u0007A\u007f\u0019]r]-\u0011R\u00076\u001b_I\u001f\\>`\u0014\u0010\u001a\u0002'_A\u0019O\u0000/`\u0017D@\u001e1\u0011]W\u0019\u0007N";
      k[73] = "a+=0eOuj:)\fE~|02\f\u0014vr+7}^e+2H";
      k[74] = "gNs\nWKn\u000fcW\u001d4\f7r77U5\u001ci[<\tg\rJ9\"\u000b\u0007*m\u0002\u001dQfNJ\u0001\u0014Ef*J\\\u0006}\u0005\u0002T6[K\u0007:G\u000f\rI:14\fZz3=m)\u001cx$*e;:l%,ZW,p;35\u0004\u001cF0OI\u0001;d\u0018\u001d37=t59M\u0016_t.\u0013F&fX1N5\u0005W[\"\u00122f_E5\u000bq\u0014\u0007\bn\u0003\n";
      k[75] = "#9;C\u001de>>g\bx\u007f3\u007fc\u001f\u0014Me=?ED\u001aagb\u001c\u0011zfbs\u0019x";
      k[76] = "b\u001f\r!s\u0016 \u001d\u0019-LC5J#\u001d\u001dMK[\u0019\u0001*Gy\u0005\u0016=-[W7&8\u0000\\E\bC01\u001cU-&!\u0000@a\u000f\u0007\"\u0005mv#\u0006f-Zd4G uYr4N\u0002)cR7=e\u0017Z&\u001b\u001e\u0002&K^=\u000e\u0004\u001c\u007fC\u000396/tb#\u0018\u00040}w\u0018\u0004bs`S\u0007:]5[gV\u001f%>E\"\u0019\u007f!&\u001az\f\u0001!'B$fE1/Tf\u0017\u000f\"vM\u0019";
      k[77] = "8|\u001035\u0003kd\u001b#\u000e\u001e},<1P@8`\u001dt7F>g\u0015+A:+c09\\\u001f\rB\u0013\u0005P\u0018\tj\u0013\u0017?\u0003#q\u0010\u0019TBi~36>A8D\u001b\u000bW\u0010i=K&I?\bC\u0018\rr\"8Z;7?#\u001a8\u0010\u000et<2c\r#h6\tj:sv5#e+-oB#Q=Id\u001a-;O%|K0lq";
      k[78] = "a\u0015n\u0001'+#@/\u0015\u0018>s\u0005>N[\t?E\u001e)Da1v\u000e>C\u0007\rh;,z:\u0002q31(\u0001<ci*(62o\u0014Mr\u0016\u001d[\u001cN!`\u0005v\u0018\u0012T\u0006 R\u000f2f)\u001e{>\bhk#\u0013,\u0001u\u001d/Dc9w1\u001ch0#]$bl->f\"\u001cm6=R!'R/s!*4Q)\u0001ygoYRIt8-V#\u0003ga4)";
      k[79] = "^\u001fG>AZ\nM\u0017t?V[\u001b@O[DY\u0007\u0018\u007f]\u0017_J&+QHJH\u0016-\u0002N\u0007v";
      k[80] = "\rn\u0000\r\u000e(B*\u001d\u0018j1\u001e.\u0012\u0016jr\u0002>\u0007\u0011\u0018*Oe\u000fjP'\u0010'\u0000\u001b\u001a4I>\u007f";
      k[81] = "$V0\u001f\u0011l,\u0014%\u0011,y1\u0012\u001c\u0007Hk1n:\u001fM\u007f,\u0015~\fBw\\";
      k[82] = "\"=s=~Ji%t3\u0011Mt$+:}\u007f `qd-(%163\u007fXe4.?\u0011";
      k[83] = "\t\u0002I\u0007O<\u001e\u0003Q\u0014)+B\u0016f,@\u000fVqa\u0017U*\nfr\u0014M'\u0012\\Y\fGwQYi4m\u0002\u0004P\u00072\u0017~Wvc\u0006Y,Vt\b@qp2DT/W\u000f,tu\u001do#\u000b~j,vs\u000eC\u007fBy\u000b\u001ecU$Y5\r\u0004V\u001dE5Wqt\u0017S.7_\\\u0010\u00116TC~}\u0010?\u0005BC\u000fHr^J8BM/\nSXEH>\u000f:";
      k[84] = "1KLle\u0002,L\u0010'\u0000\u0018!\r\u00140l*uAKf0}w\u0014L7o\u001f<\fK9\u0000";
      k[85] = "\f9\u001f/0c\nk\u0012%7[P,O\u001d\u0012\n^R^'\u000e=T`\u0000(2:HN2\u00187\u0017O\\\r}?&\u000fL(\u0018.\u0017Sx\n9-\u0012~o&8i:I}1y/bJk1p\r>pK2\u0003j\u0000I?\u001e \r1XG80\u000b\u000blZ\u0006\u000798g{&&\u000b'nn\u001d:mdsJ\u0002\u0004R:\b\u007f\r9 &\u000ej\\AkaYq\u0018zl!Y}ZAh7Vr\u001c0\"$\u000fkc";
      k[86] = "o\u000f'4rb$\u0017 :\u001de9\u0016\u007f3qWmR%n\u001d;1R\u007f;\u007fp)UqT!i)\u0004q$al1\b\u001f";
      k[87] = "zd:p}Z81{dBOht>F$\u001a'czZ'd\u001d\u0002OX=w+:9\u007f\u0003O\u00076J]ra\u001a9Ob,l/(C>zX\u0014\u001d<c?z\u001e\u001abC\u0019o \u0018_>&M#3?oxk\"9I]\u0000Z8b=\u007f|r\u0001\u001fcr9\u0014.\u0004VBzl>\u0019_p\u0010\u0013*\b\\\u0002{[/ }p#\u0016t(\u0006<s\u001a=\"\u007f=;\u0011{X";
      k[88] = "l$\u0013\u0007`~q#OL\u0005d|bK[iV,!\u0012\u0001\u0005hx/TVe:\u007fp\u0011<";
      k[89] = "63%R\u007f\t&1(C\u0014\u0016>&|PJ\u0011><x,+\u001c;%|L,\u0019* \u0015";
      k[90] = "\u0017*b\rrU\n->F\u0017O\u0007l:Q{}Q.f\u000b**Ut;R~JRq*W\u0017";
      k[91] = "\u0010\\}z\u0017=P_q|{<A_za\u0017\u000e\u0016\u001f*=CYEJ+y\u00119\u0017Mt<{c@@hy\n)S\u0019q\u0006";
      k[92] = "\u0001km\u000e\u0012\u001e\u0002bs\\,\u0010M5J\u000b\u0010\u000f?eFh\u0013'ZRv_T\u0013;B7is6?T5ok), UtI\u000b\fdCiK?\u001dK@X\\41#2a\u00173+rd_F)^Em\u007f\u0016/_`I\u0000j;;dsov/\u001cwCpQO\u0007)JAMH\u001fhK\r\\+3gH1\u0016\u0019\u0002kp@\\\n[r\u000f";
      k[93] = "!5b!465te8]87s\u0006`,<\"tt8ag*\u000f~(<>*t:;36Z";
      k[94] = "CB\u0018Z3\u0016\u0013DXZ(n\u001fTK1\u0018 \u00035\u0002\u0003=!7\u001e)#\u00013\u0018\u001dW>\b)?'<_\u000e> \u0003 ]\u001c\f\u0006\u001b\u0001\"\u001d\u00027\u0012\u001e)o*J@Z\\\u0018\u00128\u0001\\\"i\u0004\"\u0007>\u000b:2\u001d\n\u0007<?\bD\u001d\u001d+\u000fP\b\u001e\\*\u0013\t93\u001c0:,<7\n0\u0013\t7\t\u0003\u0003QW\u000b\u0013\u001f\u001b#\u000fFH\u0017`0S\u0005\u0016\u001f\u0012,U\u0010Gg";
      k[95] = "\u007fc4Y1|?`8_]}.`3B1O~\"i\u0015]!2w+^/y\u007f,#%";
      k[96] = "bI|sM`\"Jpu!a3J{hMSc\t\"2!m7\u0007deA?0X!\u000f";
      k[97] = "K\rN\u000f\u0013,\\\fV\u001cu;\u0000\u0019\u0006/D\u0001AWZ\u00143\u001ecv\u000751\"B\r\u0005.\u0011\u001e\u0010qxH?`S\\F\u0004D\u0010oi\u0004%-`@GfK/\u0010\u0016Lm63\u001fbDu\u0014>nR{C3\u0015\u0012kDE\u0015/3\\m\u0005,\u0014aHop4\u001a ^iO\u00100aUPu\n,\u0004Bu}uL/GMD\u0007\u0014b\u001cE?KDnUOFJ\fe\u00135";
      k[98] = "|xPBwVfp\u0005I\u000b\u000fpoSej\u0017lU[cl\u0016}mQ/g\u0004*6_\u001ed\u0017v1<\u0013b\u0016ygLSg\u000eu\t";
      k[99] = "(G=\u0012zn\u007f\u0019=F?\u0001k\u0017k\u0015edL#L5\u00028(Nf\u0001movN2D\u0002";
      k[100] = "\b/\tbMkJ-\u001dnr>_z'^#0!k\u001dB\u0014:\u00135\u0012~\u0013&=\u0007\"{>!/8Gs\u000fa?\u001d\"b>=\u000b?\u0003a;\u0010\u001c\u0013\u0002%\u0013'\u000e\u0004CcK$\u0018\u0004JA\u0017\u001e8\u00079&)'L+\u001aA\u001864\r\nG\"\u0002)3=u\u0011\t\b\u0013\u001cG\u000e\u0000\u001d(\u0000!M\u001d97>\u001e\u000b&\rf\u001bf\u00008H){'\u00030\u000b-\t\u007fNk\u0003VAr\u0011)\f'\u000baH0s";
      k[101] = ")*\u001d\u0012~lu=GIDo7\"Z\u0017)`1MFO;h5?ZI.9M+K\u00125y&,\u001e\u0016?\u0006/7Z\u001988?}G\bD";
      k[102] = "#^\u0003^9l7\u001f\u0004GPv9\u0016\n&i|3\u001c\u001cT11h\u0014g";
      k[103] = "C&C9\u0011RH8\u0006vqOW']n\u001d}\u0006`\u00016I*[fBg\tXG`W6qPT5Cb\u0014H\u00077X\t";
      k[104] = "\t}7.|\u0004K>4zD\u0000\u001a/\u000eV\u0015\u000ed>4J\"\u0004V`;v%\u0018xR\u000bs\b\u001fjmn{9_zH\u000bj\b\u0003Nj*i\r.YF+-%\u0019KQjk}\u001a]QcI! }R\u0010.\u001f\u0019\t~3I.\bqX#O\u0014<lf\u0014}'7MF5O8>X})){#|b\u0017\u0016\u007f\u0000\u000ec=t4\u0018\tmR&6\u0014\u000e},.z^_\u0003cy;\u001bWa0q$\u001b6?;k*\u000bF\u007f>s&e_jci.\u0005\rm<,D[\u00073+l=ZO8m\u0016zT\u0006z(o{\u001c\r<R) \u0004Rj2.%\u0015W\u0003";
      k[105] = "m\u001c\fP\u0018xpQ\u000eH} q=\u000f_\u0012%g\rhY\u0014pu\u000b\b\u000b\u0013/0a";
      k[106] = "G\u0012pV-Q\u0007\u0011|PAP\u0016\u0011wM-bES-\u0016\u007f5@\b/J.W\u000b\u0010(DA\n\u001f\fsC!\r\u001a\u001dv*~Q\u001a\t~JyT\u000b\f\u0017\u0010-V\t\u0012fZ>\u000f\u0010m";
      k[107] = "[3\u001a\u001fZ`\u0007$@D`n^(M\u0005\tn?5\u001d\u0000\u000erM)\u001b\u0015_\nZ=A\u000e\u001ez\u000eo\u0011D`";
      k[108] = "\rwj1\u007fg\u00126he\u000ff_*AdWf\u000bZ5KN>4CGa7Q.JB\\kL\u0015J@\u007fPe\u0016FWAkS\u0017zf_AJH@ek@R<@rQqO*_GP~q1BPg_OJ9;8]X\u0015OrP>]\u001e{j^M`\u001f6mdW>\u0015kFabM\u0013iI\u0001p}\u001e;p|qh\u000e}\u000b";
      k[109] = "-.F\u001d\u001d(m-J\u001bq)|-A\u0006\u001d\u001b,a\u001bPq}~._\u0000\u0013.v1_a";
      k[110] = "\u001fp\u001f\"\u0002X\u0013sE|iPBb\u001aw\u0016P\u001f\u001ceA\u0006M,?{%5n)-\u0010*(\nT\u0000oJ\u0005oW\u0000GE+Z<7k%\u001bj(3od$i\u0016\u0002L{${\r,\u0010`PJ\u0012$\u001ec\u0017j\u0013\u0001\u0019u5w*?q^\u0016x\u001ft^G\u0013E\b\u001cKzQe?.~j(\b#\u0001\u001c\u001b\u0011D\u000f'Q`UW\u0000/!!\u0005V\u001c1Pk\u0016\u000f\u0005N";
      k[111] = "(C\u00177\u0010t\u007fUAL\fem]@\u001d\u000bt\u000fto\"4\u0017\u000fp~<\u0006\u0019\u001cTN\u001eP\u0017\u0019W\u0010'\u0012\b9@b/46\u0019WR\"\u000b\u0013\u0006wi(4/{Zd\u001cP\u0002pu|\u0010V*!\u0005M\u0002\u0003\u0010\n]T\u0003#50`s\u00115\f\u0018ZC\u0002\b\u001b%rq<//\u0010OB!)&\u001fq.3\u0011xz[P)W\"A\u0007_'\u001123_\u0012|\u0019I{RM>\u001681A\u0014'i";
      k[112] = "S\bb/\u001e1\u000f\u001f8t$>\u001bC\">C'{7\u001d=f\u0003M2\u001e\u0011\u001efn5'&z*n\u0003'\u000e{4]\u0003\u0004\rZg[%9\u0006n\u000bL\u000fc\u001e\\0X!7+X%u\u000f=6\u0019!q\u0013etYaK7b\u0010\\\u0016O\u0014b\u0000` ]\u0013=\"J\u0011s\u0006\u0005ua\n\nP54I5F\"\nOVeP\u001f3 OgO\u001eXuH8E\u0010)?[a\\o";
      k[113] = "6y\t!\u0006&l*]c}9`k\\b\u0006.\r,@s\u00058\u007ft\r(\rC4dZ`\u00061l)\u0001h}";
      k[114] = "R{\u0002&Y.U;\u0002*\u001b\u0015\u000emB-Sr\u0017\r6\u0012PW3;3\u0011|/V\u00184(KK\u001a\u0018\u0002(cJ\u0004+\u0002\u000b`kW-$6k_;:\u000elsm\u0000. 8Fi\u0015\u0003\u000e2[(\u0011\u0007\u0012j\u0019hQ=6m}m&9\u0015mmQ\u0010+\u00122O{!\u0005\u0007\n\u0018P:|Q:Yx\u00050#\u0005\"j\u0013pU2\\pU*n6\u001fj\u00059\u001c*\u0019\u007fTAWmNd\u0010zP-NhRA";
      k[115] = "\u0017975s\u0015\u001ehh\"\u001e\f\u001bbt\u0019$WL<\fu{_\u001chn>cX\u0012\u0007";
      k[116] = ">\u0013(vE\u0001u\u000b/x*\u0006h\npqF4<N*/\u0017c9\u001fmxD\u0013y\u001aut*";
      k[117] = "dLV\u00021Mm\fB\u0000WZ&Pp=\u0006TXAJ!1^j\u001fE\u001d6BD-u\u0018\u001bEV\u0012\u0010\u0010*\u0005F7u\u0001\u001bYr\u0015T\u0002\u001ete9UF6Cw.\u0014\u0000n@a.\u001d\"2zA-nE\fC5\u0001M\"=RM']$\u0007fP\u0019j\u00164mq9K$+dd\u0002WBhy@\u001di}8Sf\u001e\u0015\rf\u000f7\f,\u0010%Xu@NM(Zn|";
      k[118] = ">\u0019Hj\u001c\u001a8KE`\u001b\"b\f\u00189<^wXM_\u001bmYMn@\u001c^Wi^A;fXjN<B\u0013<~uJ\u0018HBFdHBbdDI9\u0011Ke\u0011R8\u001fiI}^:?\\nY}H/dmpKu\u000fiAe\u0004i\u0004Zadn=7M9p^<@lv\u001dOD\u0011Da\u001d\t`~C:_Z|\f_<J\u000b\u0004GSlXOv\u001f\u001e7P4>\u0012Au_Et\u0001\u0018l ";
      k[119] = "\u0013N;E]~I\u001do\u0007&aE\\n\u0006]vbS\u007f\u0011]\u001b\u0011Sh\u0004]iI\u001e3\f&\"YI{\u0007Tz\u0014\u0012s|";
      k[120] = "O\u0011}M\t7\rD<Y6\"]\u0001\bSJ5Hox\u0005\u000b\u001f=a%A\u007f\u00195m!rq'\u0013\u001d~e[\f\u0015j(Esy\u000f\u0016xsg\t\u000bT{tv+0f\rdf>\u0017\u0015\u0010Xf\u00193|\b|D\n\u000fV|vx\u0007AW\u0002XH\u001a2i\u0007ST\u000b\ni\u0013n\\~\nP\b`x>A@\u0000?Wz\u000eC9MK|\u001b\u0012A\u0005Z$\u0003R0OI}\u001a-";
      k[121] = "\u0001okd\u0006KAlgbjJPll\u007f\u0006x\u0000.2 jFT!sr\n\u0014S~6\u0018PC^bsi\u001aP\u0007{\f";
      k[122] = "\u000b \u000f\u0019!3K#\u0003\u001fM2Z#\b\u0002!\u0000\faTXsW\b;\t\u0001$7\u000f>\u0018\u0004Mm[<\u001a\u001a<'He\u0003e";
      k[123] = "*2GCw5,'L]\u0005j\"+BM^x1,OS\u0005=:&QGwew}Y<d{%2[\rbn.,)";
      k[124] = "x\u001dqTJbx\u001dt\u0017D\\$M3\rM0\u0016\u001ewS\u0017aAAr\u0012D$3]t\u0007\u0015\\ \u001d0\u0003R.<\u001b%R*e|\u001ev\r\u0014e|\u001b5\u0003*";
      k[125] = "\u0017Xzq\u0003A\u0007\u0012g`\u007f\u0012\u0005Olg\u0003\u0012\u000e\"d~\u0001\u001f\u0018\u001b|\u007f\u0019DuFix\u000eAE@:~C\u007f";
      k[126] = "{WT~cY2SI}te-\u0001VEb\n?\tGjde#QUb`\u0017?W@3\u0018\\~\u000b\u0011cs\u00048\u0007\u0013w\u0018\u001d3\rC|cY \u0002K\f";
      k[127] = "h]:\fq\u0013a\u001d.\u000e\u0017\u0004*A:\u0002p\u001dJ5\u0005\u0001U9|0\u0006--\\_7?\u001aI\u0010_\u0001?2H\u000el\u0001\u001c1i]j'!:]1}\r{\"o\ni#/\u0017k\u001fD\r%\n*\u001b@\u0011}Hj[z5z,o,~\u0016z<S\u001al\u0011%\u001ey+B\u0004\u001dIR0;R-\bz\u000fw \u0012sx\rj\u000fy\u0003&Q;\u001d@\u001clP>\u0011>\u0016)\f{m";
      k[128] = "(u\u00143X\u001a<4\u0013*1\u001a(\u0002\u00153M\nS&\u0019zN\u00113t\u001e%\u000b{";
      k[129] = "+_Fk\u001cIi\n\u0007\u007f#\\9O\u0005r\u0013f$\u0005\u0014zY\u0004k\u001e\n`\u0013a$\u0007\u0001y\\g_\u0011\u0010|G\u0004w*GD_x$\n\u0007V~sy\f\u0007'sF/8(]I\\j\u001d4KA[O\u0019$D@\\H\u0000+#g\u007fx;\u0013%y|y8=wXfn\u001b\nz{Gr\u0018\u0010@icQ\u0003\u0015\u0019\u001aH~\u001b\u0001kB\u0005%\u0013z#OZg\u001c\u000bi\\\u0003~c";
      k[130] = "7&\u001b,\u0019Aw%\u0017*u@f%\u001c7\u0019r6iD`u\u0019b$\u0012>\u0005Yg<\u001ePILv7\u0012 \tIn;|l\u001cXe7\f,\u0019@iYC4\u0014Ab9D1\u0005D\u000bf\u00181\u0011Lka\u001d \u0014%15\u001f\"\nT{&F;u";
      k[131] = "Uk[u4cV4\u0011qI|JpKs%N\u001a7\u001b+t\u0019J~Lku{\u0017sNpI#KoYk8iX6@\u0014";
      k[132] = "324#Aos18%-nb138A\\6}ho\u0015\u000b\u007f3\"0Iddw0$-1c.! \\{pw8_";
      k[133] = "B&\u0000\u0016\u000e.\u0002%\f\u0010b/\u0013%\u0007\r\u000e\u001dEg[W]JA=\u0006\u000e\u000b*F8\u0017\u000bbp\u0012:\u0015\u0015\u0013:\u0001c\fj";
      k[134] = "M&g\u0013th\u0019t7Y\nuX\"m\u001fvuSOe\u0006txEv}\u0007l#(+h\u0000{&\u0018-;\u00066\u0018";
      k[135] = "4\u007fnK\bI)x2\u0000mS$96\u0017\u0001atzgIm\t-$2\u0019\r\u000e(57p";
      k[136] = "8\u001d\u001e2\u0017C%\u001aByrY([Fn\u001ek\u007f\u001b\u00163B<,N\u0017v\u0018\\~IH3r";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "fakeplayer";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Herobrine";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "dummy";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "record";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "play";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "logout";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "kill";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "\u0001 has been spawned.";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "\u0001 has been removed.";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "Herobrine logout spot has been removed.";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "Herobrine logout spot has been added. It will automatically disappear in 5 minutes.";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "Started recording.";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "Stopped recording.";
   }

   static {
      String[] var27 = new String[]{
         "\u00dc\u00a9\u00cd\u00bfK\u00ecst\u00f4\u00cf\u00c1_E\r\u00fd'\u009ci",
         "oM\u0087\u0081",
         "\u0094\u0092\u00db\u0017m\u008f\u00d2\u00b0\u0011\u00b1\u00cb\u00e6-\u00a0\u00ac7i!\u00ca",
         "\u00d6\u00a9\u00e9\u0093c\u0082+\u0002D",
         "\u008e\bS\u00bch\u001f\u00b3\u00ac\u0090\u00fb\u00b3\u000b\u001ez\u0010\u0089\u0013y\u0085\u00b6\r\u00f7+{|",
         "[\u00d93\u00b3_/u\f4\u00c0\u00d9\u00beF1\u009d\u00a0\u0090\u0099",
         "\u0001u\u00e1\u0086JuV6\u00e2\u00e2",
         "\u0088\u0084\u0094&+",
         "\u00d54\u00a5\u001e",
         "\u00b6\u00d6P7\u00f4\u0010",
         ",\u0015*",
         "\u00f8\u0005,\u0006\u00db0<T\u00a6\tqj\u00a8\u00a0\u00eb\u00e2\u0086\u00d5\u0084\u00c8\u009a\u00bb\u00c12.+\u00ba$\u001c#j\u00b5\f\u00e7'J\u0003\u0095\u0087",
         "\u00e1\u0082\u000f\u00f6\u00bf.\u00b0\u00977",
         "Vx\u0083Jf$\u00b3\u00c5=\u001fN2\u0088\u0017\u00b7T\u0011V\u00c5",
         "\u009c\u008a\u00cc\u00f7\u00e4\u0018",
         "\u00c4\u0003VH",
         "\u00d4\u00bbT_",
         "\u008d\u0014\u0082$\u000et\u0086\u00dc\u00f1\u0018\u009bH\u00f5\u00e4@j\u00f3\u00c4*\u00eaO\u00ff{\u00bay:P\u0006Ag\u00c1.x\u00ec\u0082\u0011\u00b7\u00eaT\r\u00ca,\u0014p\u00aa\u00cf\u00d5\u00a8\u0083\u00a1\u00e7\u00d7H\u00de\u0090\u00feq\u00fe\u00b6\u001e\u00e4\u008e\u0007\u00f4\u008d\u00a3\u00aak\u00ee\u0000\u0088Ju\u00df\u00aa\u0005\u0018\u000e2\u0016\u00f8K\u00f8"
      };
      c = var27;
      String[] var28 = new String[18];
      d = var28;
      long[] var29 = new long[]{
         -6212162964183934057L,
         -8198216177487336268L,
         -8780436607860989904L,
         -4012123160399483169L,
         -5410150953212592267L,
         -1213208626846630046L,
         -6494925948315826417L,
         -4916796518611657002L,
         -2372073374495022248L,
         3326053892387492360L,
         3738827188580524248L,
         744673651374603450L,
         1345754731870635348L,
         -5535727221401300698L,
         9105386793185214152L,
         3185148060442904472L,
         -4190688270136384140L,
         674386325194025907L,
         1940223297848027598L,
         1049146557573102448L,
         6341359366351014563L,
         2883891190186310086L,
         1153240875892169734L,
         -5370812092444586961L,
         4088296572780963412L,
         8704783046430159071L,
         1815051288089976868L,
         3921716250885168343L,
         -7103874815414801720L,
         -6381277419657958491L,
         -5914680545608702242L,
         -5296768055158705514L,
         -3167690021316833317L,
         -3943682446825933467L,
         -7162445005821550461L,
         7115872647468555446L,
         8560567890846245501L,
         -4332102217304422762L,
         7008852796479095006L,
         1418497646075088786L,
         -3232699507531211567L,
         2176397947559127970L,
         8440338880412726187L,
         -2252083835052103521L,
         2320354035669147669L,
         5594333849509770319L,
         -3390167122854068705L,
         8679131112366095606L,
         -1219724591811443668L,
         -107196481531101933L,
         -4846427533752262291L,
         3124689539533083824L,
         -909699803115417626L
      };
      e = var29;
      Integer[] var30 = new Integer[53];
      f = var30;
      long[] var31 = new long[]{
         8185733093246827501L,
         7209703525363633761L,
         7344051880664596171L,
         1440498703687680482L,
         641775827377458624L,
         3551719792230439382L,
         1457045616213934514L,
         -143337420359998968L,
         3683517881374635569L,
         7809646445873696250L,
         2272872032973336324L
      };
      i = var31;
      Long[] var32 = new Long[11];
      j = var32;
      Object[] var33 = new Object[]{
         ".qfQ5E x!Y2^myl\u0018ez\u000e~\u000b\n\n_.}xv.L\f}yM?@0Q\u001b\u000fhE\u0014W\u001e\u007f0r*x;_\u0018P\u0005{\u0004I\n]\fs\u0019qeE\u0016s\ty,ItwzY\u0015s\u000eU\u0005\u000e$\u001f\b];],A&l\u0002[\u0017l\fw+\u000f1C7_\u0010t.dq\"=d\u001a",
         "!(lE\u0016>!({\u0019\u001a1;c{\u0007\u001a$<\u0012)]N`",
         int.class,
         void.class,
         "[,n\u000fT/P#\u007f@3-E(\u007f\u000b\b",
         "cXifbocX~:n`y\u0013~$nu~b/|<",
         double.class,
         "b\u0015#[`Pl\u001cdSgK!\u001d)\u0012NjF&nX{Yj@dGy[x\u0002NLnZc(NeoR6!jajz`2K|9nU5N\u00079O[B}Uf\fn\u0004zUCX>\u0018^GhHgFAz{t?\u0006h\u007f~pF\u0016kpdZN\u001ez]glM\u001cWC0mV\u001cz\u0000]\u001bbT)bAfl*8X]Qf\u0018fWaVz6Tgd{}$k\u0002lJ=4Ng}{a\u0000lF~~L\u0017@G:V{\u0005W\u0006|\u000ex\u0013W\u000f^RB3T|9l{Gx_^]j?^OXg^\"`xjTU\u0003@YXK\\\u0016{E>\bA2d{",
         "\u0010EEE\u001c}\u001eL\u0002M\u001bfSMO\f2G4v\bF\u0007t\u0018\u0010\u0002Y\u0005v\nR(R\u0012w\u0011x({\u0013\u007fDq\f\u007f\u0016W\u0012b-bEC'e(\u0019Eb)\u0012\u001bK\u001a!\u001cT\u001cK?uLH8Y\u0014e\u0015\u0016'd\u0007YMV\u000ea\u0002]4F\rn\u0018w<N\u001cC\u001bA?L1]L@$L\u001c\u001e!",
         "FSZ<\u001bWFSM`\u0017X\\\u0018M~\u0017M[i\u001c!E\u0006",
         float.class,
         "/'\u0015G\b\t!.RO\u000f\u0012l/\u001f\u000e\u0014\u0001t*L}\u00025z)^\u0018->\u0004\u000ean7\t'7p\u001e\u0006*1soN\u0017.\u0017;r{\u0018,\u0016/Mp\u0016\u0017.\u0005Se\u0012\f,'uD\u0006\f88\u007fG\u000f.\u0004\u000e\u007fp'\u0012s\u0004M[\t\u0010\u001a\u000bPG\r2+)vo7$+\u001ai\u001a\n_\br|A(",
         "Go*\u001dZsGo=AV|]$=_ViZUo\u0000\u0007#",
         "rD\n=L`rD\u001da@oh\u000f\u001d\u007f@zo~L \u0019",
         boolean.class,
         ",Bl#GT\"K++@OoJfj]T\u0016F5+M\u0003pO4\u0019x\f/w\u0016:[z\u0003\u0017&7YwyU18B^(os>G\b\re\u0015,gUp\u001e$}\u001fq(T\u0012\u000fyW\u0012^\u0018=^i/E\u000f)CZ\u0018\u0016qvv\fwi\u0004\u007fv\n\u0018V\u0017\u0002TI)j7:[ouEp(\u0016",
         "\b/e9\u001f[\b/re\u0013T\u0012dr{\u0013A\u0015\u0015#\"K\u0004",
         ">AG\u0019\u0014f>APE\u0018i$\nP[\u0018|#{\u0001\u0001O;",
         "2l\b\u0012IL9c\u0019]#O-o\u0012\u0016",
         long.class,
         "\\:E\u0011C\u000fW5T^+\u000fY:G",
         "3\u0019)_\u0017\u001a3\u0019>\u0003\u001b\u0015)R>\u001d\u001b\u0000.#lCCD",
         "\u001fu\u0006D\u0004T\u0011|AL\u0003O\\}\f\r:ZFBa}'\u000e\u0017vz^\\b F\u001a\u0010#t\u0013I\u0011p+\b+~\u0010g\u0003s\u0005yp\u001c\u0001P\u001fiO~\u0015VBJp\u001f$B7|rz\u0017x\u0003e\u0019o?]9@\u001ec/\u007f\u0014 \u007fy$}EB\u001edUB9U}O.k\u000bb`X\u001aY\u0001)}X<",
         "!Ol8{7!O{dw8;\u0004{zw-<u*.$j",
         "R\u001fG2E\u0006\\\u0016\u0000:B\u001d\u0011\u0017M{{\b\u000b( \u000bf\\Z\u001c;(\u001d0m,[fb&^#P\u0006jZf\u0014Q\u0011B!H\u00131j@\u0002R\u0003\u000e\bT\u0004\u000f 1ie\u0010z\u00163\fV*N\u000fX\u0019~\u000ft*_\u0015n-YJ>\u000fe/\b(_\u0012\u0014\u0010t?<9o9F\b!.[\u000bLC<.}MR^M\u000bd0\\ \\1x\u0007V\u0012\u0002>D\u0000J<0\u000eA-M.\u000fkI\u001c\r>*\u000eX-Q\n\b/[(|\u001d$.\u001f\u0000K\u000f3oYXH\u00193f{\u0004r90\u0015\u001c:KM\u001c6{\u000bZ5:&}1n(\u0004\u0011O\u0002e\t$0}\u001dl\u001c\u001f,\u001b^q8\u0000\u0012",
         "b\"W\nN+l+\u0010\u0002I0!*]C\u0016\tY5J\u0002m\u001eh\u001f\r*q.n\u007f-%wrl/;>U<Lp8^b>J#/\u0014J(z\u0012,\"A\"=s<WI5cv\u001a\u0014Ks~s-+\u0012\u0006}\nN\u000fU\u0013Fv\u001d\u001e`0C\u0002)\u0015^\u0003X\u000b\u000b5J 9#\u0014\"H,K\u007f\u0001PN",
         "B_e,\u0018_IPtceGZW}*",
         "q&\u0018|ET\u007f/_tBO2.\u00125\u0015SM:\u007f|Bl*rEvjMp\u0005\u0005DCuXwZi]\u0002x,a#@u{5\u0007tzPe%bhXQF%}^\u001biY(_c{Q(1WXN_xubk\u001dau7@^_\\I\u0015@sB\f[\u0013\u000et|nn\u001aa{xKO*p)G",
         "W\r\u0019O+I^\u0003\u001a\u0006hDF\u000b\u0013\u0000\"OQ\u0010Z\u00033OX\u0006\u0011\u0013htQ\u0013\u0001\b4CP#\u0006\u00063KQ\f\u0000#3OX\u0006\u0011\u0013",
         "\"FXw\n\u001e+H[>I\u00133@R8\u0003\u0018$[\u001b\u001a\b\u001c,H[=",
         "#\u007f\u0019\u0013\u007f;*q\u001aZ<62y\u0013\\v=%bZ_g=,t\u0011O<\u00152w\u0001Pw:4R\u0001T~0%b",
         "}UaoP7s\\&gW,>]k&h0SZ\u0002W{\u000fxe$WX.c\u007fyV\u0001\u0014{]&PA3_J~Th\u001c(v\u0007tl4{R\u0006Zj2'Q\nN]\u001bW\u0005\n0\n<~q#{W+}v\bM\t`sf#m@i$h.quhIy\u000bUc\u0017GH\u00187h\u0014\"\u007f\u001ak\u0001",
         "Qy\u0001?WiXw\u0002v\u0014d@\u007f\u000bp^oWdBsOo^r\tc\u0014J[b\tc[jsd\u000bdWc\\b.dSjVs\u001e",
         "Vm1}6\u001d_c24u\u0010Gk;2?\u001bPpr2)\u0015@o9=/\u0001\u001bC.4.\u001fPl(\u0007\"\u0002P",
         "\u0005n|r\f/\u000bg;z\u000b4Ffv;0t]D$M$\u0012.}\u0016}\u001fv\nQ\u001bX\u0012\u0019\u001cO\u0002~\u000e\u0004[j?e7._cf^\u0004u\u000by6]\u000f\u0014?[dt\u0015&\u0005=>|\u0007,\\9*.=\u0019$:&V!-ZL\u0019JR\u0018:Mc{\u001d(\u0011A\u0015RP4\u0007j\u0016.*\u0019\u001dG<X5",
         "\u000e\u0010b\u0017=a\u0000\u0019%\u001f:zM\u0018h^\u0015^PD\u000e<<l1M\u0002?dm\r\"5\u0012:=\u0016L86\u0003m/\u0019.(0bV\u001d\u0007L.@\r\u0019(\u0002`Z \u001a.\ba8(\u001a4\u001e:e+8\u0002(:{[@=\u001d\u001e;\u0000>{*a>\u0012&{0\u0017~[4#;\u0006};\u0001!91:T\u0019t,\f",
         " z3Xn*.stPi1cr9\u00117\u0012\u0003Eio4$\bu$B4|\u007f-u^K?'oI{Q*~ZUrO5?xn{t,4RQVn\b\u0017ov@]+uw-F3-\ts/df\u00109K[\u0001F.\u0002|yEAw\u0017LEp_\u0015\u0004G$sN\u000e\u0002'+Rv= pz|c",
         "L\u0002(\u0002\u000b!G\r9Mj/L\u0006=\u0017",
         "\u001a[XVZ\u0001\u001a[O\nV\u000e\u0000\u0010O\u0014V\u001b\u0007a\u001eM\u0001Y",
         "k.RIn'k.E\u0015b(qeE\u000bb=v\u0014\u0013U6~",
         "l[^-J|rSDb(`uN",
         "\fyU5L#\u0002p\u0012=K8Oq_|}z\bk\n\u000fr\u0014\u000f/\u0018\u0014\u0014\u00160.\u00033\u007f\u007f8TI\u000e\u0011\u00156,?(m\u0003\r(\u00116R\u001b&N\r*C\u001a\rT\u000e\u0010s\u000eXRO1s9#JK\u0012jx\r{\n\u001fJ~;oH>]\u0003SoH-]+\u0018(7)I\u0004\u0013S\u0010\u000fc$Pr7<h",
         "@\tC\u0003K)@\tT_G&ZBTAG3]3\u0000\u0019\u0010y",
         "\u0000\u0006\u0019AKg\u0000\u0006\u000e\u001dGh\u001aM\u000e\u0003G}\u001d<Z[\u0010",
         "k\u000e2\u001bk\be\u0007u\u0013l\u0013(\u00068RH?K,N2V*g\"x!6\u0010p?i,X\u00142:y!:6R\fV\u0001I\u0012d\u001bkGZ\u0011e\u0018k/0$nYZ0t&`\u0013[7q\u0001G\u001c*@@%_\"h\u00041_r!E\u001fc.M>I2@(B2]\u0018W\rL\u000fk#4$BY.\u0006L",
         "{4+\u0000M\u001ee<1O\u0000\u0004\u007f6(\u0013\u0011\u000e\u007f!s5\n\u0006t\u00003\b\u0017",
         "\u0018P\u0012AI3\u0016YUIN([X\u0018\bh&%}UXT\u001d\u0004^{dY4\"^TDL0FS\u000fobh'et\u001cd\u0015GYUEH\u00142g}D\u0019;\u001e\u0004\bAu8\u001dE]J\u0015\t\u000fo\rjP+\u0018rPbfl\r[^ej5\u0003{q\u001aE,\u0012\u0002D~Q\u000e\u0007\\V\u0014s\u0016\"p]Ur",
         "k(\u0000j4?e!Gb3$( \n#\b7o\u007f~Q:\u0006Q(c0\u0014hCxVv\f92zFr($~yaQ\u0017\u0012q5\u001dt\u001f\u001b`#g@\u000e\u0002o=m5\u0018\u0015o\u0019vi\r\u0011|\u001eXo\u0004#7\u0015Vq,:5:vE(*C\u001b\u001df>a|\u0006Xq\u0014)p9\u0019Nn3O\u001c{lh",
         "rV6,}\rrV!pq\u0002h\u001d!nq\u0017olv2%T",
         "n\u001b)\u001fj;`\u0012n\u0017m -\u0013#V:.MK1\"K%H\fv\u0019Kga.6?[!B\u001fI76\u001fu\u0004O\u0006B31.P\n5l6\u0004E\u0001A#G\u001d]\bL\u001am\t]'W?q5fE`\u0004v\n`=L'b6MKf\u000016M\u0017R\u000ePLu\u00074bJ:3+@\rP)^\u0003D",
         "F\u001cXh7#3<Sg&lN$@`/%&",
         "iE0Q\u0016#iE'\r\u001a,s\u000e'\u0013\u001a9t\u007frLC",
         "\u0018\nGi/&\u0018\nP5#)\u0002AP+#<\u00050\u0002u{xR\f_&1<)Z\u0006u{",
         "YZ(\u001ea&GR2Q\u001a\u0006z\u007f",
         "\b\u0019c*\n\u0004\u0006\u0010$\"\r\u001fK\u0011ic\u0012X),~2\u0014'U/\u000e\u0016\u0006X5?\u0005\u0000\"\f!;y~U($$x\"$\u0000\fK=\u001d6;\b\t}uQ\b\f>\"\u000f/\u0007\u001c4\f\u001e;\u0019\u0014O\u001ct\u001a:1\u0013\u0000+Z\u0013\n\u0006\u0018\u0003Z;R\u001a(,\"S\u001c\n(&0\u001e\u0001\u0014~&\n\tQ?\u0005>\t",
         "N@\u000bw#]@IL\u007f$F\rH\u0001>;\u0001ou\u0016o=~\u0013vfK/\u0001sfm]\u000bUgb\u0011#|qb}\u0010\u007f\rYJ\u0012U@\u001fbNP\u0015(xQJgJR\u0006^ZmdC\u0012@R\u0016t)3cwJhvsJL_p^sb\u0014C@q\u000b\nZS@{\u0019GGM\u0016{#P\u0017fmc \u0016N\u0001\u0001{\u0002A\u0010pps\fsYfRo \nnLRN\u0012@`Rsn&^L\u001c`P\u001b@nJ\u0013#}{NpJp\u0005\u0001pupo&\u0005zIPr0uS\u0010\u001dVxEbQVh\u0002qd\u0011vj=tSCGw tiin^\u001eXe\u001cQJrYY|w\"",
         ":,T#-N4%\u0013+*Uy$^j\rf\u0019&2\u001a\u001ch:\b9)\u0010Sg|\t<\"u\r(M4}s\u001a\b\u000f\u0003\u0012h\u000fp0|\n\u0016/{.y\"@\u0004 <#\u0017K'#,6\u0002F!\"3\u001c\u000fv#\n\ry\u0010\u0012\u0010\u0019;w\u0001`e\u000f1}*O'\u007f\"\r3f0\u001d\u001e\u0001\u0013D\u0011\u001bJ!\u001c",
         "?j\u001c|VL6d\u001f5\u0015A.l\u00163_J9w_1TM(`\t&\u0015`3h\u001c3UG\u001fj\u001f&^[(",
         "<D&4\u001ai7K7{wi7V#",
         "R\u001f\u0019\u0010R]R\u001f\u000eL^RHT\u000eR^GO%_\u0007\t\u0004",
         "&`9*<\\(i~\";Geh3c\u0010p<@r+\u001e\u0005\u0004hRt9t$aF!\u001b\u000b}Bs,,b92`3`])v\u007f\u0011\u001cv\u0005cq\u0000\u0017|\t2b-\u0017|\u0013Ap-4`8dC\u0000\u0014d\u000er~\u007f\u0018z\u001ag|\u0006\u001f\u0004yb\u007f\u0011cj?U]+2U\u007fP \n\u0019V\u001f<R\n\u0014",
         "\u0001WTh\u0013~ATXn\u007f\u007fPTSs\u0013M\u0004\u0018\f%N\u001a\u0006M\u000bt\u0010xMU\fz\u007f QKAk\u000ejB\u0012X\u0014",
         "v2>%\u0001g612#mf'19>\u0001Tw}bim:;&!\"\u001fbv})YWo)?&(\u001d|p&Y",
         "\u0014pK\u0014\u0015\u000f\tw\u0017_p\u0015\u00046\u0013H\u001c'VqJ\u001fApR/KO\u001f\u0012\u00197LAp",
         "n\u0012N\"CY.\u0011B$/X?\u0011I9Cjo]\u0015a/\u00026\fM7O\u00053\u001dH^\u0015Q1\u001fV/_Bh\u0006)",
         " \u0001C@\u000bHk\u0019DNdOv\u0018\u001bG\b}\"\\A\u0019Z*'\r\u0006N\nZg\b\u001eBd",
         "\u0007IeLD_GJiJ(^VJbWDl\u0004\r;\u0000\u0019;\u0000S:PGYKK=^(",
         "%\tF>]De\nJ81E5Z\u007f\u001b\b{%8o\u0001nAV*|\u0010\bLX/\\\bNxS\u0004`s}]&,z\r[Nu/E(Nb[\u0018{(pF|Mz\u001bwPyIa\u001bQ{{\u0015B\u0002J\u001cw\u0016\u001f}OLw\nH2W@ \u001ag(}}XOd/H\u001bi\u001d\u001ay~fRG@B\u000eDx\u0012H\"\tAi\u0017!x]Ck\tP2N\u001arv",
         "S\u007fr~aa\u001c;ok\u0005g\u0001hQYTi\u007fykEccM'dyd\u007fc\u0015T|Ixq*1tx8a\u000fTeIdU-ufLIB\u0001t\"d~P\u00165d<}F\u0016<F`Gf\u0015O!^~\u00129lFooj\u001f|@U[w!KrfPV\u0001j@yYC:v&:Dg%H\u0019im\u0010{n(j~L|\rgjiJx=(br]Ddp4}G$6wk8-",
         ":\u0013s\u0019\b\t.Rt\u0000a\u0001-E\u0017\u0019\u0010\t(Yl]\u0003\u0006 )~\bP\u0017+I,\u000f\u000fRA",
         "\u0006\u001eRX\u0014\u0018\u0016\u001c_I\u007f\b\f\u0010(G\u0003\u00126\u000b,B\u0018\u0000\u0016l[W\u0014\u0011\u0011\u001e\u0003\u001aO\u0019jS\u0006G\u001b\u0000\nT\u0003V\u001ei",
         "E\u001ak\u0002NO\u0018\u0017i\u0019rHE\u0014l\u001a\u001ez\u0015V6Mr\u0014Y\u0003t\u0006\u0000L\u0014X|}",
         "Q\u000b>\u0001PRRTt\u0005-MN\u0010.\u0007A\u007f\u0019]r]-\u0011R\u00076\u001b_I\u001f\\>`\u0014\u0010\u001a\u0002'_A\u0019O\u0000/`\u0017D@\u001e1\u0011]W\u0019\u0007N",
         "a+=0eOuj:)\fE~|02\f\u0014vr+7}^e+2H",
         "gNs\nWKn\u000fcW\u001d4\f7r77U5\u001ci[<\tg\rJ9\"\u000b\u0007*m\u0002\u001dQfNJ\u0001\u0014Ef*J\\\u0006}\u0005\u0002T6[K\u0007:G\u000f\rI:14\fZz3=m)\u001cx$*e;:l%,ZW,p;35\u0004\u001cF0OI\u0001;d\u0018\u001d37=t59M\u0016_t.\u0013F&fX1N5\u0005W[\"\u00122f_E5\u000bq\u0014\u0007\bn\u0003\n",
         "#9;C\u001de>>g\bx\u007f3\u007fc\u001f\u0014Me=?ED\u001aagb\u001c\u0011zfbs\u0019x",
         "b\u001f\r!s\u0016 \u001d\u0019-LC5J#\u001d\u001dMK[\u0019\u0001*Gy\u0005\u0016=-[W7&8\u0000\\E\bC01\u001cU-&!\u0000@a\u000f\u0007\"\u0005mv#\u0006f-Zd4G uYr4N\u0002)cR7=e\u0017Z&\u001b\u001e\u0002&K^=\u000e\u0004\u001c\u007fC\u000396/tb#\u0018\u00040}w\u0018\u0004bs`S\u0007:]5[gV\u001f%>E\"\u0019\u007f!&\u001az\f\u0001!'B$fE1/Tf\u0017\u000f\"vM\u0019",
         "8|\u001035\u0003kd\u001b#\u000e\u001e},<1P@8`\u001dt7F>g\u0015+A:+c09\\\u001f\rB\u0013\u0005P\u0018\tj\u0013\u0017?\u0003#q\u0010\u0019TBi~36>A8D\u001b\u000bW\u0010i=K&I?\bC\u0018\rr\"8Z;7?#\u001a8\u0010\u000et<2c\r#h6\tj:sv5#e+-oB#Q=Id\u001a-;O%|K0lq",
         "a\u0015n\u0001'+#@/\u0015\u0018>s\u0005>N[\t?E\u001e)Da1v\u000e>C\u0007\rh;,z:\u0002q31(\u0001<ci*(62o\u0014Mr\u0016\u001d[\u001cN!`\u0005v\u0018\u0012T\u0006 R\u000f2f)\u001e{>\bhk#\u0013,\u0001u\u001d/Dc9w1\u001ch0#]$bl->f\"\u001cm6=R!'R/s!*4Q)\u0001ygoYRIt8-V#\u0003ga4)",
         "^\u001fG>AZ\nM\u0017t?V[\u001b@O[DY\u0007\u0018\u007f]\u0017_J&+QHJH\u0016-\u0002N\u0007v",
         "\rn\u0000\r\u000e(B*\u001d\u0018j1\u001e.\u0012\u0016jr\u0002>\u0007\u0011\u0018*Oe\u000fjP'\u0010'\u0000\u001b\u001a4I>\u007f",
         "$V0\u001f\u0011l,\u0014%\u0011,y1\u0012\u001c\u0007Hk1n:\u001fM\u007f,\u0015~\fBw\\",
         "\"=s=~Ji%t3\u0011Mt$+:}\u007f `qd-(%163\u007fXe4.?\u0011",
         "\t\u0002I\u0007O<\u001e\u0003Q\u0014)+B\u0016f,@\u000fVqa\u0017U*\nfr\u0014M'\u0012\\Y\fGwQYi4m\u0002\u0004P\u00072\u0017~Wvc\u0006Y,Vt\b@qp2DT/W\u000f,tu\u001do#\u000b~j,vs\u000eC\u007fBy\u000b\u001ecU$Y5\r\u0004V\u001dE5Wqt\u0017S.7_\\\u0010\u00116TC~}\u0010?\u0005BC\u000fHr^J8BM/\nSXEH>\u000f:",
         "1KLle\u0002,L\u0010'\u0000\u0018!\r\u00140l*uAKf0}w\u0014L7o\u001f<\fK9\u0000",
         "\f9\u001f/0c\nk\u0012%7[P,O\u001d\u0012\n^R^'\u000e=T`\u0000(2:HN2\u00187\u0017O\\\r}?&\u000fL(\u0018.\u0017Sx\n9-\u0012~o&8i:I}1y/bJk1p\r>pK2\u0003j\u0000I?\u001e \r1XG80\u000b\u000blZ\u0006\u000798g{&&\u000b'nn\u001d:mdsJ\u0002\u0004R:\b\u007f\r9 &\u000ej\\AkaYq\u0018zl!Y}ZAh7Vr\u001c0\"$\u000fkc",
         "o\u000f'4rb$\u0017 :\u001de9\u0016\u007f3qWmR%n\u001d;1R\u007f;\u007fp)UqT!i)\u0004q$al1\b\u001f",
         "zd:p}Z81{dBOht>F$\u001a'czZ'd\u001d\u0002OX=w+:9\u007f\u0003O\u00076J]ra\u001a9Ob,l/(C>zX\u0014\u001d<c?z\u001e\u001abC\u0019o \u0018_>&M#3?oxk\"9I]\u0000Z8b=\u007f|r\u0001\u001fcr9\u0014.\u0004VBzl>\u0019_p\u0010\u0013*\b\\\u0002{[/ }p#\u0016t(\u0006<s\u001a=\"\u007f=;\u0011{X",
         "l$\u0013\u0007`~q#OL\u0005d|bK[iV,!\u0012\u0001\u0005hx/TVe:\u007fp\u0011<",
         "63%R\u007f\t&1(C\u0014\u0016>&|PJ\u0011><x,+\u001c;%|L,\u0019* \u0015",
         "\u0017*b\rrU\n->F\u0017O\u0007l:Q{}Q.f\u000b**Ut;R~JRq*W\u0017",
         "\u0010\\}z\u0017=P_q|{<A_za\u0017\u000e\u0016\u001f*=CYEJ+y\u00119\u0017Mt<{c@@hy\n)S\u0019q\u0006",
         "\u0001km\u000e\u0012\u001e\u0002bs\\,\u0010M5J\u000b\u0010\u000f?eFh\u0013'ZRv_T\u0013;B7is6?T5ok), UtI\u000b\fdCiK?\u001dK@X\\41#2a\u00173+rd_F)^Em\u007f\u0016/_`I\u0000j;;dsov/\u001cwCpQO\u0007)JAMH\u001fhK\r\\+3gH1\u0016\u0019\u0002kp@\\\n[r\u000f",
         "!5b!465te8]87s\u0006`,<\"tt8ag*\u000f~(<>*t:;36Z",
         "CB\u0018Z3\u0016\u0013DXZ(n\u001fTK1\u0018 \u00035\u0002\u0003=!7\u001e)#\u00013\u0018\u001dW>\b)?'<_\u000e> \u0003 ]\u001c\f\u0006\u001b\u0001\"\u001d\u00027\u0012\u001e)o*J@Z\\\u0018\u00128\u0001\\\"i\u0004\"\u0007>\u000b:2\u001d\n\u0007<?\bD\u001d\u001d+\u000fP\b\u001e\\*\u0013\t93\u001c0:,<7\n0\u0013\t7\t\u0003\u0003QW\u000b\u0013\u001f\u001b#\u000fFH\u0017`0S\u0005\u0016\u001f\u0012,U\u0010Gg",
         "\u007fc4Y1|?`8_]}.`3B1O~\"i\u0015]!2w+^/y\u007f,#%",
         "bI|sM`\"Jpu!a3J{hMSc\t\"2!m7\u0007deA?0X!\u000f",
         "K\rN\u000f\u0013,\\\fV\u001cu;\u0000\u0019\u0006/D\u0001AWZ\u00143\u001ecv\u000751\"B\r\u0005.\u0011\u001e\u0010qxH?`S\\F\u0004D\u0010oi\u0004%-`@GfK/\u0010\u0016Lm63\u001fbDu\u0014>nR{C3\u0015\u0012kDE\u0015/3\\m\u0005,\u0014aHop4\u001a ^iO\u00100aUPu\n,\u0004Bu}uL/GMD\u0007\u0014b\u001cE?KDnUOFJ\fe\u00135",
         "|xPBwVfp\u0005I\u000b\u000fpoSej\u0017lU[cl\u0016}mQ/g\u0004*6_\u001ed\u0017v1<\u0013b\u0016ygLSg\u000eu\t",
         "(G=\u0012zn\u007f\u0019=F?\u0001k\u0017k\u0015edL#L5\u00028(Nf\u0001movN2D\u0002",
         "\b/\tbMkJ-\u001dnr>_z'^#0!k\u001dB\u0014:\u00135\u0012~\u0013&=\u0007\"{>!/8Gs\u000fa?\u001d\"b>=\u000b?\u0003a;\u0010\u001c\u0013\u0002%\u0013'\u000e\u0004CcK$\u0018\u0004JA\u0017\u001e8\u00079&)'L+\u001aA\u001864\r\nG\"\u0002)3=u\u0011\t\b\u0013\u001cG\u000e\u0000\u001d(\u0000!M\u001d97>\u001e\u000b&\rf\u001bf\u00008H){'\u00030\u000b-\t\u007fNk\u0003VAr\u0011)\f'\u000baH0s",
         ")*\u001d\u0012~lu=GIDo7\"Z\u0017)`1MFO;h5?ZI.9M+K\u00125y&,\u001e\u0016?\u0006/7Z\u001988?}G\bD",
         "#^\u0003^9l7\u001f\u0004GPv9\u0016\n&i|3\u001c\u001cT11h\u0014g",
         "C&C9\u0011RH8\u0006vqOW']n\u001d}\u0006`\u00016I*[fBg\tXG`W6qPT5Cb\u0014H\u00077X\t",
         "\t}7.|\u0004K>4zD\u0000\u001a/\u000eV\u0015\u000ed>4J\"\u0004V`;v%\u0018xR\u000bs\b\u001fjmn{9_zH\u000bj\b\u0003Nj*i\r.YF+-%\u0019KQjk}\u001a]QcI! }R\u0010.\u001f\u0019\t~3I.\bqX#O\u0014<lf\u0014}'7MF5O8>X})){#|b\u0017\u0016\u007f\u0000\u000ec=t4\u0018\tmR&6\u0014\u000e},.z^_\u0003cy;\u001bWa0q$\u001b6?;k*\u000bF\u007f>s&e_jci.\u0005\rm<,D[\u00073+l=ZO8m\u0016zT\u0006z(o{\u001c\r<R) \u0004Rj2.%\u0015W\u0003",
         "m\u001c\fP\u0018xpQ\u000eH} q=\u000f_\u0012%g\rhY\u0014pu\u000b\b\u000b\u0013/0a",
         "G\u0012pV-Q\u0007\u0011|PAP\u0016\u0011wM-bES-\u0016\u007f5@\b/J.W\u000b\u0010(DA\n\u001f\fsC!\r\u001a\u001dv*~Q\u001a\t~JyT\u000b\f\u0017\u0010-V\t\u0012fZ>\u000f\u0010m",
         "[3\u001a\u001fZ`\u0007$@D`n^(M\u0005\tn?5\u001d\u0000\u000erM)\u001b\u0015_\nZ=A\u000e\u001ez\u000eo\u0011D`",
         "\rwj1\u007fg\u00126he\u000ff_*AdWf\u000bZ5KN>4CGa7Q.JB\\kL\u0015J@\u007fPe\u0016FWAkS\u0017zf_AJH@ek@R<@rQqO*_GP~q1BPg_OJ9;8]X\u0015OrP>]\u001e{j^M`\u001f6mdW>\u0015kFabM\u0013iI\u0001p}\u001e;p|qh\u000e}\u000b",
         "-.F\u001d\u001d(m-J\u001bq)|-A\u0006\u001d\u001b,a\u001bPq}~._\u0000\u0013.v1_a",
         "\u001fp\u001f\"\u0002X\u0013sE|iPBb\u001aw\u0016P\u001f\u001ceA\u0006M,?{%5n)-\u0010*(\nT\u0000oJ\u0005oW\u0000GE+Z<7k%\u001bj(3od$i\u0016\u0002L{${\r,\u0010`PJ\u0012$\u001ec\u0017j\u0013\u0001\u0019u5w*?q^\u0016x\u001ft^G\u0013E\b\u001cKzQe?.~j(\b#\u0001\u001c\u001b\u0011D\u000f'Q`UW\u0000/!!\u0005V\u001c1Pk\u0016\u000f\u0005N",
         "(C\u00177\u0010t\u007fUAL\fem]@\u001d\u000bt\u000fto\"4\u0017\u000fp~<\u0006\u0019\u001cTN\u001eP\u0017\u0019W\u0010'\u0012\b9@b/46\u0019WR\"\u000b\u0013\u0006wi(4/{Zd\u001cP\u0002pu|\u0010V*!\u0005M\u0002\u0003\u0010\n]T\u0003#50`s\u00115\f\u0018ZC\u0002\b\u001b%rq<//\u0010OB!)&\u001fq.3\u0011xz[P)W\"A\u0007_'\u001123_\u0012|\u0019I{RM>\u001681A\u0014'i",
         "S\bb/\u001e1\u000f\u001f8t$>\u001bC\">C'{7\u001d=f\u0003M2\u001e\u0011\u001efn5'&z*n\u0003'\u000e{4]\u0003\u0004\rZg[%9\u0006n\u000bL\u000fc\u001e\\0X!7+X%u\u000f=6\u0019!q\u0013etYaK7b\u0010\\\u0016O\u0014b\u0000` ]\u0013=\"J\u0011s\u0006\u0005ua\n\nP54I5F\"\nOVeP\u001f3 OgO\u001eXuH8E\u0010)?[a\\o",
         "6y\t!\u0006&l*]c}9`k\\b\u0006.\r,@s\u00058\u007ft\r(\rC4dZ`\u00061l)\u0001h}",
         "R{\u0002&Y.U;\u0002*\u001b\u0015\u000emB-Sr\u0017\r6\u0012PW3;3\u0011|/V\u00184(KK\u001a\u0018\u0002(cJ\u0004+\u0002\u000b`kW-$6k_;:\u000elsm\u0000. 8Fi\u0015\u0003\u000e2[(\u0011\u0007\u0012j\u0019hQ=6m}m&9\u0015mmQ\u0010+\u00122O{!\u0005\u0007\n\u0018P:|Q:Yx\u00050#\u0005\"j\u0013pU2\\pU*n6\u001fj\u00059\u001c*\u0019\u007fTAWmNd\u0010zP-NhRA",
         "\u0017975s\u0015\u001ehh\"\u001e\f\u001bbt\u0019$WL<\fu{_\u001chn>cX\u0012\u0007",
         ">\u0013(vE\u0001u\u000b/x*\u0006h\npqF4<N*/\u0017c9\u001fmxD\u0013y\u001aut*",
         "dLV\u00021Mm\fB\u0000WZ&Pp=\u0006TXAJ!1^j\u001fE\u001d6BD-u\u0018\u001bEV\u0012\u0010\u0010*\u0005F7u\u0001\u001bYr\u0015T\u0002\u001ete9UF6Cw.\u0014\u0000n@a.\u001d\"2zA-nE\fC5\u0001M\"=RM']$\u0007fP\u0019j\u00164mq9K$+dd\u0002WBhy@\u001di}8Sf\u001e\u0015\rf\u000f7\f,\u0010%Xu@NM(Zn|",
         ">\u0019Hj\u001c\u001a8KE`\u001b\"b\f\u00189<^wXM_\u001bmYMn@\u001c^Wi^A;fXjN<B\u0013<~uJ\u0018HBFdHBbdDI9\u0011Ke\u0011R8\u001fiI}^:?\\nY}H/dmpKu\u000fiAe\u0004i\u0004Zadn=7M9p^<@lv\u001dOD\u0011Da\u001d\t`~C:_Z|\f_<J\u000b\u0004GSlXOv\u001f\u001e7P4>\u0012Au_Et\u0001\u0018l ",
         "\u0013N;E]~I\u001do\u0007&aE\\n\u0006]vbS\u007f\u0011]\u001b\u0011Sh\u0004]iI\u001e3\f&\"YI{\u0007Tz\u0014\u0012s|",
         "O\u0011}M\t7\rD<Y6\"]\u0001\bSJ5Hox\u0005\u000b\u001f=a%A\u007f\u00195m!rq'\u0013\u001d~e[\f\u0015j(Esy\u000f\u0016xsg\t\u000bT{tv+0f\rdf>\u0017\u0015\u0010Xf\u00193|\b|D\n\u000fV|vx\u0007AW\u0002XH\u001a2i\u0007ST\u000b\ni\u0013n\\~\nP\b`x>A@\u0000?Wz\u000eC9MK|\u001b\u0012A\u0005Z$\u0003R0OI}\u001a-",
         "\u0001okd\u0006KAlgbjJPll\u007f\u0006x\u0000.2 jFT!sr\n\u0014S~6\u0018PC^bsi\u001aP\u0007{\f",
         "\u000b \u000f\u0019!3K#\u0003\u001fM2Z#\b\u0002!\u0000\faTXsW\b;\t\u0001$7\u000f>\u0018\u0004Mm[<\u001a\u001a<'He\u0003e",
         "*2GCw5,'L]\u0005j\"+BM^x1,OS\u0005=:&QGwew}Y<d{%2[\rbn.,)",
         "x\u001dqTJbx\u001dt\u0017D\\$M3\rM0\u0016\u001ewS\u0017aAAr\u0012D$3]t\u0007\u0015\\ \u001d0\u0003R.<\u001b%R*e|\u001ev\r\u0014e|\u001b5\u0003*",
         "\u0017Xzq\u0003A\u0007\u0012g`\u007f\u0012\u0005Olg\u0003\u0012\u000e\"d~\u0001\u001f\u0018\u001b|\u007f\u0019DuFix\u000eAE@:~C\u007f",
         "{WT~cY2SI}te-\u0001VEb\n?\tGjde#QUb`\u0017?W@3\u0018\\~\u000b\u0011cs\u00048\u0007\u0013w\u0018\u001d3\rC|cY \u0002K\f",
         "h]:\fq\u0013a\u001d.\u000e\u0017\u0004*A:\u0002p\u001dJ5\u0005\u0001U9|0\u0006--\\_7?\u001aI\u0010_\u0001?2H\u000el\u0001\u001c1i]j'!:]1}\r{\"o\ni#/\u0017k\u001fD\r%\n*\u001b@\u0011}Hj[z5z,o,~\u0016z<S\u001al\u0011%\u001ey+B\u0004\u001dIR0;R-\bz\u000fw \u0012sx\rj\u000fy\u0003&Q;\u001d@\u001clP>\u0011>\u0016)\f{m",
         "(u\u00143X\u001a<4\u0013*1\u001a(\u0002\u00153M\nS&\u0019zN\u00113t\u001e%\u000b{",
         "+_Fk\u001cIi\n\u0007\u007f#\\9O\u0005r\u0013f$\u0005\u0014zY\u0004k\u001e\n`\u0013a$\u0007\u0001y\\g_\u0011\u0010|G\u0004w*GD_x$\n\u0007V~sy\f\u0007'sF/8(]I\\j\u001d4KA[O\u0019$D@\\H\u0000+#g\u007fx;\u0013%y|y8=wXfn\u001b\nz{Gr\u0018\u0010@icQ\u0003\u0015\u0019\u001aH~\u001b\u0001kB\u0005%\u0013z#OZg\u001c\u000bi\\\u0003~c",
         "7&\u001b,\u0019Aw%\u0017*u@f%\u001c7\u0019r6iD`u\u0019b$\u0012>\u0005Yg<\u001ePILv7\u0012 \tIn;|l\u001cXe7\f,\u0019@iYC4\u0014Ab9D1\u0005D\u000bf\u00181\u0011Lka\u001d \u0014%15\u001f\"\nT{&F;u",
         "Uk[u4cV4\u0011qI|JpKs%N\u001a7\u001b+t\u0019J~Lku{\u0017sNpI#KoYk8iX6@\u0014",
         "324#Aos18%-nb138A\\6}ho\u0015\u000b\u007f3\"0Iddw0$-1c.! \\{pw8_",
         "B&\u0000\u0016\u000e.\u0002%\f\u0010b/\u0013%\u0007\r\u000e\u001dEg[W]JA=\u0006\u000e\u000b*F8\u0017\u000bbp\u0012:\u0015\u0015\u0013:\u0001c\fj",
         "M&g\u0013th\u0019t7Y\nuX\"m\u001fvuSOe\u0006txEv}\u0007l#(+h\u0000{&\u0018-;\u00066\u0018",
         "4\u007fnK\bI)x2\u0000mS$96\u0017\u0001atzgIm\t-$2\u0019\r\u000e(57p",
         "8\u001d\u001e2\u0017C%\u001aByrY([Fn\u001ek\u007f\u001b\u00163B<,N\u0017v\u0018\\~IH3r"
      };
      k = var33;
      String[] var34 = new String[137];
      var34[2] = "java/lang/Integer";
      var34[3] = "java/lang/Void";
      var34[6] = "java/lang/Double";
      var34[10] = "java/lang/Float";
      var34[14] = "java/lang/Boolean";
      var34[19] = "java/lang/Long";
      l = var34;
   }

   public static class MioType0483 extends OtherClientPlayerEntity {
      private float m$$SsqYeEIjomK0ZTSMl8155M2t9Zcx4yQSrGc2f0dEWGSZcqaJriOmy6LsZ3FJmrpeZ48vld1xYw9X8v5EOeW64E7TVyM0I05HX;
      private boolean m$$6RTDLQZAQRH6L7TXZImuLFTUgPC4HYMx4Zy9KStKunruKuOiGi9g5UmjocXeeBJ1KBqzQRsmCvy6nbNyJtyIUGYDtDwC9l1Px;
      private boolean m$$mgrR40i9zcyDIJynKOamjUgYZs86gMYsjx1CvPKdlM9qYXTSSwkEaJlXloa5c4GHLhNRHSaRafLpD4WsCtX7lKiszIIYkpiKz;
      private static int protectionSeed;
      private static final String a;
      private static final long[] b;
      private static final Integer[] c;
      private static final long[] d;
      private static final Long[] e;
      private static final Object[] f = new Object[71];
      private static final String[] g = new String[71];

      public MioType0483(PlayerEntity var1, ClientWorld var2, GameProfile var3) {
         super(var2, var3);
         GameProfile var4 = var3;
         this.m$$6RTDLQZAQRH6L7TXZImuLFTUgPC4HYMx4Zy9KStKunruKuOiGi9g5UmjocXeeBJ1KBqzQRsmCvy6nbNyJtyIUGYDtDwC9l1Px = var4.name().equals(a);
         PlayerEntity var6 = var1;
         FakeplayerComponent.MioType0483 var5 = this;
         ((Entity)var5).copyPositionAndRotation((Entity)var6);
         FakeplayerComponent.MioType0483 var7 = this;
         this.lastYaw = ((Entity)var7).getYaw();
         FakeplayerComponent.MioType0483 var8 = this;
         this.lastPitch = ((Entity)var8).getPitch();
         this.headYaw = var1.headYaw;
         this.lastHeadYaw = this.headYaw;
         this.bodyYaw = var1.bodyYaw;
         this.lastBodyYaw = this.bodyYaw;
         PlayerEntity var9 = var1;
         EntityPose var11 = ((Entity)var9).getPose();
         FakeplayerComponent.MioType0483 var10 = this;
         ((Entity)var10).setPose(var11);
         int var12 = (
               (
                           (a(21139, 1444744737471340735L) >>> 5 | a(11765, 2373499846733225929L) << a(4820, 2951668572694536441L))
                              ^ protectionSeed << a(9560, 4395458106476943177L)
                        )
                        - (protectionSeed & a(14243, 7272779886695564697L))
                     >>> a(8185, 6838136603313499603L)
                  | (
                           (a(11765, 2373499846733225929L) >>> 5 | a(11765, 2373499846733225929L) << a(25262, 8251033136119156894L))
                              ^ protectionSeed << a(18819, 855601025195588513L)
                        )
                        - (protectionSeed & a(14243, 7272779886695564697L))
                     << a(30159, 4318174992395307004L)
            )
            ^ protectionSeed >>> a(2143, 5637129610444438139L);
         float var14 = Float.intBitsToFloat(var12);
         FakeplayerComponent.MioType0483 var13 = this;
         var13.setHealth(var14);
         FakeplayerComponent.MioType0483 var15 = this;
         PlayerInventory var10000 = ((PlayerEntity)var15).getInventory();
         PlayerEntity var16 = var1;
         PlayerInventory var18 = var16.getInventory();
         PlayerInventory var17 = var10000;
         var17.clone(var18);
         boolean var20 = false;
         FakeplayerComponent.MioType0483 var19 = this;
         ((Entity)var19).setInvulnerable(var20);
         PlayerEntity var21 = var1;
         if (((LivingEntity)var21).isGliding()) {
            FakeplayerComponent.MioType0483 var22 = this;
            ((PlayerEntity)var22).startGliding();
         }
      }

      public void setHealth(float var1) {
         super.setHealth(var1);
         FakeplayerComponent.MioType0483 var2 = this;
         if (((LivingEntity)var2).getHealth() <= 0.0F
            && !this.m$$mgrR40i9zcyDIJynKOamjUgYZs86gMYsjx1CvPKdlM9qYXTSSwkEaJlXloa5c4GHLhNRHSaRafLpD4WsCtX7lKiszIIYkpiKz) {
            int var3 = (a(3836, 8041341515836456165L) ^ protectionSeed) >>> (protectionSeed & a(12755, 2905220832576488421L))
               | (a(2349, 149163457774025475L) ^ protectionSeed) << a(8065, 2510799302463647142L) - (protectionSeed & a(4093, 2328346404440997318L));
            super.setHealth(Float.intBitsToFloat(var3));
            FakeplayerComponent.MioType0483 var4 = this;
            ((LivingEntity)var4).clearStatusEffects();
            StatusEffectInstance var6 = new StatusEffectInstance(
               StatusEffects.REGENERATION,
               a(28388, 4220970557284195580L)
                     - (protectionSeed & a(10765, 3169567303174084661L))
                     + (protectionSeed >>> a(11787, 8530978328595651629L) & a(14243, 7272779886695564697L))
                  ^ protectionSeed,
               1
            );
            FakeplayerComponent.MioType0483 var5 = this;
            ((LivingEntity)var5).addStatusEffect(var6);
            StatusEffectInstance var8 = new StatusEffectInstance(
               StatusEffects.RESISTANCE,
               (
                        a(32644, 6435292168088718781L) >>> a(2143, 5637129610444438139L) & a(14243, 7272779886695564697L)
                           ^ protectionSeed >>> a(2143, 5637129610444438139L) & a(14243, 7272779886695564697L)
                     )
                     << a(2143, 5637129610444438139L)
                  | (a(4365, 1302386213466661670L) & a(14243, 7272779886695564697L)) - (protectionSeed & a(14243, 7272779886695564697L))
                     & a(14243, 7272779886695564697L),
               1
            );
            FakeplayerComponent.MioType0483 var7 = this;
            ((LivingEntity)var7).addStatusEffect(var8);
            ParticleManager var10000 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.particleManager;
            SimpleParticleType var10002 = ParticleTypes.TOTEM_OF_UNDYING;
            int var12 = a(15775, 9129957504231264160L) ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1;
            SimpleParticleType var11 = var10002;
            FakeplayerComponent.MioType0483 var10 = this;
            ParticleManager var9 = var10000;
            var9.addEmitter((Entity)var10, (ParticleEffect)var11, var12);
            ClientWorld var25 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            ClientPlayerEntity var10001 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            FakeplayerComponent.MioType0483 var13 = this;
            BlockPos var27 = ((Entity)var13).getBlockPos();
            SoundEvent var10003 = SoundEvents.ITEM_TOTEM_USE;
            SoundCategory var10004 = SoundCategory.PLAYERS;
            int var14 = a(9604, 2360601210224367515L) ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1;
            float var10005 = Float.intBitsToFloat(var14);
            int var15 = (
                     a(8278, 6365087053985108547L) >>> a(24004, 5157382534405140469L) & a(6693, 3901071270404778046L)
                        ^ protectionSeed & a(26714, 9013344479684532810L)
                  )
                  << a(25971, 9099725907955980097L)
               | (
                     a(30027, 2075875968865175396L) >>> a(2143, 5637129610444438139L) & a(26714, 9013344479684532810L)
                        ^ protectionSeed >>> a(10297, 4237825332078598691L) & a(26714, 9013344479684532810L)
                  )
                  << a(2143, 5637129610444438139L)
               | (
                     a(30027, 2075875968865175396L) >>> a(24990, 9208307894713226122L) & a(26714, 9013344479684532810L)
                        ^ protectionSeed >>> a(2143, 5637129610444438139L) & a(26714, 9013344479684532810L)
                  )
                  << a(24990, 9208307894713226122L)
               | a(30027, 2075875968865175396L) & a(26714, 9013344479684532810L)
                  ^ protectionSeed >>> a(25971, 9099725907955980097L) & a(26714, 9013344479684532810L);
            float var22 = Float.intBitsToFloat(var15);
            float var21 = var10005;
            SoundCategory var20 = var10004;
            SoundEvent var19 = var10003;
            BlockPos var18 = var27;
            ClientPlayerEntity var17 = var10001;
            ClientWorld var16 = var25;
            ((World)var16).playSound((Entity)var17, var18, var19, var20, var21, var22);
            MioType0280 var26 = MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
            MioType1552.MioType1554 var24 = new MioType1552.MioType1554(
               new EntityStatusS2CPacket(
                  this,
                  (byte)((
                        (a(2628, 2528861236412971116L) ^ protectionSeed ^ protectionSeed << 1) >>> 3
                           | (a(15994, 6574792573300034638L) ^ protectionSeed ^ protectionSeed << 1) << a(7676, 1179711535215701999L)
                     )
                     ^ protectionSeed
                     ^ protectionSeed >>> 1)
               )
            );
            MioType0280 var23 = var26;
            var23.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var24);
         }
      }

      public void tick() {
         if (this.m$$mgrR40i9zcyDIJynKOamjUgYZs86gMYsjx1CvPKdlM9qYXTSSwkEaJlXloa5c4GHLhNRHSaRafLpD4WsCtX7lKiszIIYkpiKz) {
            if (this.deathTime++
               > (
                  a(23649, 4601906377223188033L)
                        - (protectionSeed & a(14243, 7272779886695564697L))
                        + (protectionSeed >>> a(2143, 5637129610444438139L) & a(14243, 7272779886695564697L))
                     ^ protectionSeed
               )) {
               RemovalReason var2 = RemovalReason.KILLED;
               FakeplayerComponent.MioType0483 var1 = this;
               ((PlayerEntity)var1).remove(var2);
            }

            float var4 = 0.0F;
            FakeplayerComponent.MioType0483 var3 = this;
            ((LivingEntity)var3).setAbsorptionAmount(var4);
            float var6 = 0.0F;
            FakeplayerComponent.MioType0483 var5 = this;
            var5.setHealth(var6);
         } else {
            RegistryEntry var8 = EntityAttributes.MAX_ABSORPTION;
            FakeplayerComponent.MioType0483 var7 = this;
            EntityAttributeInstance var10000 = ((LivingEntity)var7).getAttributeInstance(var8);
            long var9 = b(18858, 4003589032478756479L);
            double var12 = Double.longBitsToDouble(var9);
            EntityAttributeInstance var11 = var10000;
            var11.setBaseValue(var12);
            this.age++;
            if (this.age
                  % (
                     (a(20734, 874256060490392296L) ^ protectionSeed) >>> (protectionSeed & a(4093, 2328346404440997318L))
                        | (a(12835, 2515010891302617088L) ^ protectionSeed)
                           << a(27744, 4922782487601126981L) - (protectionSeed & a(4093, 2328346404440997318L))
                  )
               == 0) {
               StatusEffectInstance var15 = new StatusEffectInstance(
                  StatusEffects.RESISTANCE,
                  (
                           a(14423, 6786769416808843882L) >>> a(25971, 9099725907955980097L) & a(26714, 9013344479684532810L)
                              ^ protectionSeed & a(26714, 9013344479684532810L)
                        )
                        << a(25971, 9099725907955980097L)
                     | (
                           a(31020, 4409480813210471195L) >>> a(2143, 5637129610444438139L) & a(26714, 9013344479684532810L)
                              ^ protectionSeed >>> a(24990, 9208307894713226122L) & a(26714, 9013344479684532810L)
                        )
                        << a(2143, 5637129610444438139L)
                     | (
                           a(31020, 4409480813210471195L) >>> a(24990, 9208307894713226122L) & a(26714, 9013344479684532810L)
                              ^ protectionSeed >>> a(2143, 5637129610444438139L) & a(26714, 9013344479684532810L)
                        )
                        << a(24990, 9208307894713226122L)
                     | a(31020, 4409480813210471195L) & a(26714, 9013344479684532810L)
                        ^ protectionSeed >>> a(25971, 9099725907955980097L) & a(26714, 9013344479684532810L),
                  1
               );
               FakeplayerComponent.MioType0483 var14 = this;
               ((LivingEntity)var14).addStatusEffect(var15);
               int var16 = (
                     ~(
                           (
                                 (a(4787, 1828391323856789658L) & a(14243, 7272779886695564697L)) << a(2143, 5637129610444438139L)
                                    | a(26642, 8224727654111844915L) >>> a(2143, 5637129610444438139L) & a(14243, 7272779886695564697L)
                              )
                              - (~protectionSeed & a(14243, 7272779886695564697L))
                        )
                        ^ protectionSeed >>> a(2143, 5637129610444438139L) & a(14243, 7272779886695564697L)
                  )
                  - (protectionSeed & a(14243, 7272779886695564697L));
               float var18 = Float.intBitsToFloat(var16);
               FakeplayerComponent.MioType0483 var17 = this;
               var17.setHealth(var18);
               int var19 = (
                     (a(12275, 9059496408020377030L) ^ protectionSeed ^ protectionSeed << 1) >>> 3
                        | (a(23771, 7539135689143922377L) ^ protectionSeed ^ protectionSeed << 1) << a(26241, 5447107702815364287L)
                  )
                  ^ protectionSeed
                  ^ protectionSeed >>> 1;
               float var21 = Float.intBitsToFloat(var19);
               FakeplayerComponent.MioType0483 var20 = this;
               ((LivingEntity)var20).setAbsorptionAmount(var21);
            }

            FakeplayerComponent.MioType0483 var22 = this;
            ItemStack var29 = ((LivingEntity)var22).getOffHandStack();
            Item var24 = Items.TOTEM_OF_UNDYING;
            ItemStack var23 = var29;
            if (!var23.isOf(var24)) {
               FakeplayerComponent.MioType0483 var25 = this;
               PlayerInventory var30 = ((PlayerEntity)var25).getInventory();
               int var10001 = ((int)(b(3590, 2825674218059041233L) - (protectionSeed & a(14243, 7272779886695564697L))) & a(14243, 7272779886695564697L))
                     << a(2143, 5637129610444438139L)
                  | (int)((protectionSeed >>> a(2143, 5637129610444438139L) & a(14243, 7272779886695564697L)) - b(11996, 9156978683390667023L))
                     & a(14243, 7272779886695564697L);
               ItemStack var28 = new ItemStack(Items.TOTEM_OF_UNDYING, 1);
               int var27 = var10001;
               PlayerInventory var26 = var30;
               var26.setStack(var27, var28);
            }

            super.tick();
         }
      }

      public boolean isImmuneToExplosion(Explosion var1) {
         return false;
      }

      public boolean isAttackable() {
         return true;
      }

      public boolean isFireImmune() {
         return true;
      }

      public boolean isPushable() {
         return false;
      }

      public boolean isAlive() {
         return !this.m$$mgrR40i9zcyDIJynKOamjUgYZs86gMYsjx1CvPKdlM9qYXTSSwkEaJlXloa5c4GHLhNRHSaRafLpD4WsCtX7lKiszIIYkpiKz;
      }

      protected void updatePostDeath() {
         this.deathTime = 0;
      }

      protected void pushAway(Entity var1) {
      }

      public SkinTextures getSkin() {
         if (this.m$$6RTDLQZAQRH6L7TXZImuLFTUgPC4HYMx4Zy9KStKunruKuOiGi9g5UmjocXeeBJ1KBqzQRsmCvy6nbNyJtyIUGYDtDwC9l1Px) {
            SkinTextures var1 = super.getSkin();
            TextureAssetInfo var2 = new TextureAssetInfo(
               FakeplayerComponent.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh,
               FakeplayerComponent.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh
            );
            SkinTextures var3 = var1;
            TextureAsset var10003 = var3.cape();
            SkinTextures var4 = var1;
            TextureAsset var10004 = var4.elytra();
            SkinTextures var5 = var1;
            return new SkinTextures(var2, var10003, var10004, PlayerSkinType.WIDE, var5.secure());
         } else {
            return super.getSkin();
         }
      }

      public void m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(float var1) {
         boolean var2 = this.hurtTime == 0;
         if (!var2) {
            double var10000 = var1 - this.m$$SsqYeEIjomK0ZTSMl8155M2t9Zcx4yQSrGc2f0dEWGSZcqaJriOmy6LsZ3FJmrpeZ48vld1xYw9X8v5EOeW64E7TVyM0I05HX;
            long var5 = b(17058, 6914488917790606710L);
            if (!(var10000 > Double.longBitsToDouble(var5))) {
               return;
            }
         }

         FakeplayerComponent.MioType0483 var7 = this;
         float var29 = MioType0869.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var7) - var1;
         float var9 = 0.0F;
         float var8 = var29;
         float var3 = Math.max(var8, var9);
         FakeplayerComponent.MioType0483 var10 = this;
         float var4 = ((LivingEntity)var10).getMaxHealth();
         RegistryEntry var12 = EntityAttributes.MAX_ABSORPTION;
         FakeplayerComponent.MioType0483 var11 = this;
         EntityAttributeInstance var30 = ((LivingEntity)var11).getAttributeInstance(var12);
         long var13 = b(11878, 7975891704061733300L);
         double var16 = Double.longBitsToDouble(var13);
         EntityAttributeInstance var15 = var30;
         var15.setBaseValue(var16);
         if (var3 > var4) {
            float var19 = var4;
            FakeplayerComponent.MioType0483 var18 = this;
            var18.setHealth(var19);
            float var21 = var3 - var4;
            FakeplayerComponent.MioType0483 var20 = this;
            ((LivingEntity)var20).setAbsorptionAmount(var21);
         } else {
            float var23 = var3;
            FakeplayerComponent.MioType0483 var22 = this;
            var22.setHealth(var23);
            float var25 = 0.0F;
            FakeplayerComponent.MioType0483 var24 = this;
            ((LivingEntity)var24).setAbsorptionAmount(var25);
         }

         this.m$$SsqYeEIjomK0ZTSMl8155M2t9Zcx4yQSrGc2f0dEWGSZcqaJriOmy6LsZ3FJmrpeZ48vld1xYw9X8v5EOeW64E7TVyM0I05HX = var1;
         if (var2) {
            FakeplayerComponent.MioType0483 var26 = this;
            float var28 = ((Entity)var26).getYaw();
            FakeplayerComponent.MioType0483 var27 = this;
            ((PlayerEntity)var27).animateDamage(var28);
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static {
recoveredInitializationExit: {

         a();
         char[] var10003 = "\u001dibP\u000e\u0005];i".toCharArray();
         int var10004 = var10003.length;
         int var16 = 0;
         byte var36 = 105;
         char[] var10002 = var10003;
         int var22 = var10004;
         if (var10004 <= 1) {
            var10003[var16] = (char)(var10003[var16] ^ 105 ^ switch (var16 % 7) {
               case 0 -> 60;
               case 1 -> 101;
               case 2 -> 121;
               case 3 -> 86;
               case 4 -> 5;
               case 5 -> 30;
               default -> 93;
            });
            var16++;
            byte var43 = 105;
         }

         while (var22 > var16) {
            var10002[var16] = (char)(var10002[var16] ^ var36 ^ switch (var16 % 7) {
               case 0 -> 60;
               case 1 -> 101;
               case 2 -> 121;
               case 3 -> 86;
               case 4 -> 5;
               case 5 -> 30;
               default -> 93;
            });
            var16++;
         }

         String var38 = new String(var10002).intern();
         int var24 = -1;
         a = var38;
         long var8 = 2190907723908331802L;
         long[] var14 = new long[45];
         int var11 = 0;
         String var12 = "\u00dcg\u00a6\u0093h\u0085\u00be\u00f3\u00bbI\u0086Q\u00b2\u0015\u00aeCUy\u00e5\u0010\u00852\u0096\u00f7\u00bf\u00ac\u0097\u00c7ok)\u009f^H}\u00c8\u0014\u00c4\u0094\u0001\u00a3\u0088\u00e5\u009c\u00ec\u00fez\u00e0\u0005\u0089F/\u00e1\u0019\u00b24\u00a5\u00cf\u00c1\u0080\u008d\u008e\"\u00a6\u00f6\u0081\u00a9\u00bau\u00f4D\u00c31\u00c2\u00a2\u00f6\u00a7/\u0083|7\u00f9\u0082:\u0097\u00da\u008b_\u00d0j\u000b\u00c3\u00c6U\u009e\u00d03\u00e1\u00e7\u001f\u00ef\u00e5\u00a1\u00a6E\u0087B\u00b1\u00f4\u00ad\u00ad\u00b8\u0094\u00f5\u00e5\u00f5Z\u00ebUp\t:\u00c9kR6\u00f6\u00f1\u00fa\u0018\u00d3\u008a\u0094FEn\u00f2\u00abV\u00ca\u00e3\t\u0002\u00bc\u00d8Hr|\u0015\u00a5\u009dI\u00ff\u00d4\u00d2\u00e1\u00d8\u00ec\u00e3\u009a\u0010X\u00e4Q&\u0093\u00d4\u009c\u0014\u001cD\u0081\u00b5H\u00e5'\u0002Q\u00fe\u00de\u00ac\u00cd\u00a7\u007f\u00e1 \u00f6\u001b\u0004WCq\u00f4\u0015NkQ\u0019e\u00c4\u0094-0\u00ae5/\u00d4\u00c2\\\u00b4o\u00a7H\u00edg\u00e02\u00fb\u00e0%TD\u0096\u0084K\u009d\u00de\u00e09\u00f1\u009b\u00fa-\u001d\u00b5\n\u00ed\u0000om\n\u0007\u00be\u009f)\u0013Y\u00f8\u00ac\u00f1M\u001ep\u00d4\u0089\u0087D\u00b6\u000e\u00e8\u009a\u00c1V\u00e8\u00b96J\u0006\"\u0006A;\u0092\u00ca\u00e7X\u009e\u009cnT&E\u00c9\u00a7&\u00e4#\u00afbuaE\u00ef\u0083\u0094.\u0085\u00a8ehBQ\u00a7\u0086\u009e\u0082\u00e6\u0095q3N\u00dd\u00dcE\u00da\u00d5\u009d\u00f9\u00aa\u0098H\u00a2\u00ef\u00c4X\u00c2Q\u00db\u00e2{!7I\u0085c1))\u009f\u008b\u00f6\u001e\u00e8\u008b";
         int var13 = "\u00dcg\u00a6\u0093h\u0085\u00be\u00f3\u00bbI\u0086Q\u00b2\u0015\u00aeCUy\u00e5\u0010\u00852\u0096\u00f7\u00bf\u00ac\u0097\u00c7ok)\u009f^H}\u00c8\u0014\u00c4\u0094\u0001\u00a3\u0088\u00e5\u009c\u00ec\u00fez\u00e0\u0005\u0089F/\u00e1\u0019\u00b24\u00a5\u00cf\u00c1\u0080\u008d\u008e\"\u00a6\u00f6\u0081\u00a9\u00bau\u00f4D\u00c31\u00c2\u00a2\u00f6\u00a7/\u0083|7\u00f9\u0082:\u0097\u00da\u008b_\u00d0j\u000b\u00c3\u00c6U\u009e\u00d03\u00e1\u00e7\u001f\u00ef\u00e5\u00a1\u00a6E\u0087B\u00b1\u00f4\u00ad\u00ad\u00b8\u0094\u00f5\u00e5\u00f5Z\u00ebUp\t:\u00c9kR6\u00f6\u00f1\u00fa\u0018\u00d3\u008a\u0094FEn\u00f2\u00abV\u00ca\u00e3\t\u0002\u00bc\u00d8Hr|\u0015\u00a5\u009dI\u00ff\u00d4\u00d2\u00e1\u00d8\u00ec\u00e3\u009a\u0010X\u00e4Q&\u0093\u00d4\u009c\u0014\u001cD\u0081\u00b5H\u00e5'\u0002Q\u00fe\u00de\u00ac\u00cd\u00a7\u007f\u00e1 \u00f6\u001b\u0004WCq\u00f4\u0015NkQ\u0019e\u00c4\u0094-0\u00ae5/\u00d4\u00c2\\\u00b4o\u00a7H\u00edg\u00e02\u00fb\u00e0%TD\u0096\u0084K\u009d\u00de\u00e09\u00f1\u009b\u00fa-\u001d\u00b5\n\u00ed\u0000om\n\u0007\u00be\u009f)\u0013Y\u00f8\u00ac\u00f1M\u001ep\u00d4\u0089\u0087D\u00b6\u000e\u00e8\u009a\u00c1V\u00e8\u00b96J\u0006\"\u0006A;\u0092\u00ca\u00e7X\u009e\u009cnT&E\u00c9\u00a7&\u00e4#\u00afbuaE\u00ef\u0083\u0094.\u0085\u00a8ehBQ\u00a7\u0086\u009e\u0082\u00e6\u0095q3N\u00dd\u00dcE\u00da\u00d5\u009d\u00f9\u00aa\u0098H\u00a2\u00ef\u00c4X\u00c2Q\u00db\u00e2{!7I\u0085c1))\u009f\u008b\u00f6\u001e\u00e8\u008b"
            .length();
         byte var10 = 0;

         label54:
         while (true) {
            var24 = var10;
            var10 += 8;
            byte[] var15 = var12.substring(var24, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            long[] var10000 = var14;
            var24 = var11++;
            long var32 = (var15[0] & 255L) << 56
               | (var15[1] & 255L) << 48
               | (var15[2] & 255L) << 40
               | (var15[3] & 255L) << 32
               | (var15[4] & 255L) << 24
               | (var15[5] & 255L) << 16
               | (var15[6] & 255L) << 8
               | var15[7] & 255L;
            byte var39 = -1;

            while (true) {
               long var47 = var32 ^ var8;
               switch (var39) {
                  case 0:
                     var10000[var24] = var47;
                     if (var10 >= var13) {
                        b = var14;
                        c = new Integer[45];
                        protectionSeed = a(2858, 3622450985705797949L);
                        long var0 = 1337909494116714437L;
                        long[] var6 = new long[6];
                        int var3 = 0;
                        String var4 = "5\u00a7\u00fa\"X\u00102`AE\u00df\\\u001e\u00b3\u00eb\u00a6e.\u00ae\u009b\u00f1\u00f8\u00c9\u00bar\u00dd\u009f\bw\u00a2[)";
                        int var5 = "5\u00a7\u00fa\"X\u00102`AE\u00df\\\u001e\u00b3\u00eb\u00a6e.\u00ae\u009b\u00f1\u00f8\u00c9\u00bar\u00dd\u009f\bw\u00a2[)"
                           .length();
                        byte var2 = 0;

                        label44:
                        while (true) {
                           int var28 = var2;
                           var2 += 8;
                           byte[] var7 = var4.substring(var28, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                           var10000 = var6;
                           var28 = var3++;
                           long var34 = (var7[0] & 255L) << 56
                              | (var7[1] & 255L) << 48
                              | (var7[2] & 255L) << 40
                              | (var7[3] & 255L) << 32
                              | (var7[4] & 255L) << 24
                              | (var7[5] & 255L) << 16
                              | (var7[6] & 255L) << 8
                              | var7[7] & 255L;
                           byte var41 = -1;

                           while (true) {
                              long var49 = var34 ^ var0;
                              switch (var41) {
                                 case 0:
                                    var10000[var28] = var49;
                                    if (var2 >= var5) {
                                       d = var6;
                                       e = new Long[6];
                                       long var17 = b(27125, 8650177251413945891L);
                                       protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(
                                          var17
                                       );
                                       break recoveredInitializationExit;
                                    }
                                    break;
                                 default:
                                    var10000[var28] = var49;
                                    if (var2 < var5) {
                                       continue label44;
                                    }

                                    var4 = "m\u0085*\u0000m \u00ad7<\u0011:\u00a7\u0081\u00e6\u00aeq";
                                    var5 = "m\u0085*\u0000m \u00ad7<\u0011:\u00a7\u0081\u00e6\u00aeq".length();
                                    var2 = 0;
                              }

                              byte var30 = var2;
                              var2 += 8;
                              var7 = var4.substring(var30, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                              var10000 = var6;
                              var28 = var3++;
                              var34 = (var7[0] & 255L) << 56
                                 | (var7[1] & 255L) << 48
                                 | (var7[2] & 255L) << 40
                                 | (var7[3] & 255L) << 32
                                 | (var7[4] & 255L) << 24
                                 | (var7[5] & 255L) << 16
                                 | (var7[6] & 255L) << 8
                                 | var7[7] & 255L;
                              var41 = 0;
                           }
                        }
                     }
                     break;
                  default:
                     var10000[var24] = var47;
                     if (var10 < var13) {
                        continue label54;
                     }

                     var12 = "\u00bb\u00f7\u00b9g\u00bd\\]\u00d9yu\u00b9\u00af\u00c1\u00bf\u00b9\u0083";
                     var13 = "\u00bb\u00f7\u00b9g\u00bd\\]\u00d9yu\u00b9\u00af\u00c1\u00bf\u00b9\u0083".length();
                     var10 = 0;
               }

               byte var27 = var10;
               var10 += 8;
               var15 = var12.substring(var27, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               var10000 = var14;
               var24 = var11++;
               var32 = (var15[0] & 255L) << 56
                  | (var15[1] & 255L) << 48
                  | (var15[2] & 255L) << 40
                  | (var15[3] & 255L) << 32
                  | (var15[4] & 255L) << 24
                  | (var15[5] & 255L) << 16
                  | (var15[6] & 255L) << 8
                  | var15[7] & 255L;
               var39 = 0;
            }
         }
      
}
}

      private static CrashException a(CrashException var0) {
         return var0;
      }

      private static int a(int var0, long var1) {
         int var3 = var0 ^ (int)(var1 & 32767L) ^ 29235;
         if (c[var3] == null) {
            c[var3] = (int)(b[var3] ^ var1);
         }

         return c[var3];
      }

      private static long b(int var0, long var1) {
         int var3 = (var0 ^ (int)var1 ^ 2007) & 32767;
         if (e[var3] == null) {
            e[var3] = d[var3] ^ var1;
         }

         return e[var3];
      }

      private static void a() {
         f[0] = ">\u0011`LcS5\u001eq\u0003\u0000^ \u0018";
         f[1] = float.class;
         g[1] = "java/lang/Float";
         f[2] = "7)sR\u000e\u00199 4Z\t\u0002t!y\u001b2/j-8i\u000f\u001a\u001f\u0014\u0017O,\u00114 \u0019w(\u0014\u0017\u0000\u0019q7\u0013\u0003~\u0014J&<\u001e\u001d\u001b|\u0016\u0014 \"kG#\u0014cy\u0007\u0007\u000e\u0003\t!+\u0006\u0015\u00113$\u0018\b1<\u000bx\u0016\rT8?\"+{1.\u001c;-}\fCc\u0006'z_58%kZW\u00150\u0003oS-";
         f[3] = ";i#}Sp;i4!_\u007f!\"4?_j&Sfa\u0007.";
         f[4] = "(Z\u007f\u0005ul&S8\rrwkRuL[V\fi2\u0006ne \u000f8\u0019lg2M\u0012\u0012{f)g\u0012;zn|n6?\u007fF*}\u0017\",R\u001fz\u0012Y,s\u0011\r!\u000bs0$K&\u000bVdtW\u0002\u0019}t-\t\u001d$nHuI4!kL\fY7.qf\u0004Q&\u0003rP\u0007S\u000b\u001d%Q\u001cS&^H'(\u001bu<TZ&ed\u0006Hm,W:\ttj0y\b9qG7k7\\yvw{\u00129hG+O0\u0018kB\u0006X\u001c\u0019/j1J\u000bXi22\\\u000bQKn\b|\b\",P1\b$\u0001Ka p\u0002\u0011M[\u0014m<&\u007fh\u001fL\u001c\u0007Mw\u0016Y'\u001b+4\u000b}8%";
         f[5] = void.class;
         g[5] = "java/lang/Void";
         f[6] = "\u0004\u0019p8d?\u0004\u0019gdh0\u001eRgzh%\u0019#2.1f";
         f[7] = "#/HL\u0002n#/_\u0010\u000ea9d_\u000e\u000et>\u0015\rQ]3";
         f[8] = double.class;
         g[8] = "java/lang/Double";
         f[9] = "\"`)VX\u0011)o8\u00192\u0012=c3R";
         f[10] = long.class;
         g[10] = "java/lang/Long";
         f[11] = "\u001f\u0003rR\u0002\u0003\u001f\u0003e\u000e\u000e\f\u0005He\u0010\u000e\u0019\u00029>JW_";
         f[12] = "cx\u000bY\u0004$cx\u001c\u0005\b+y3\u001c\u001b\b>~BNEYz49\u001c\u001b\b>~BNEYu<";
         f[13] = boolean.class;
         g[13] = "java/lang/Boolean";
         f[14] = "!hgCsa!hp\u001f\u007fn;#p\u0001\u007f{<R\"[+?";
         f[15] = "]8\u001aBB|]8\r\u001eNsGs\r\u0000Nf@\u0002Z\\\u001a%";
         f[16] = "WE}Q\u001b:WEj\r\u00175M\u000ej\u0013\u0017 J\u007f8I@b";
         f[17] = "!\u0013q\u0000\u0004s*\u001c`Ols$\u0013s";
         f[18] = int.class;
         g[18] = "java/lang/Integer";
         f[19] = "Z\u001cAg\nDS\u0012B.IJL\u0007D%\u000eI\u00174M$\u0002{K\u001cJ \u000bN";
         f[20] = "'\u000b_Nlc,\u0004N\u0001\u0011{?\u0003GH";
         f[21] = "\t)*q\u0015d\t)=-\u0019k\u0013b=3\u0019~\u0014\u0013omA>";
         f[22] = "<}KW\u000bD<}\\\u000b\u0007K&6\\\u0015\u0007^!G\u000eN_\u0014";
         f[23] = "N\u0018\u000e\u0006r N\u0018\u0019Z~/TS\u0019D~:S\"K\u001f&{";
         f[24] = "~:\u0012\n{M~:\u0005VwBdq\u0005HwWc\u0000W\u0016/\u00134<\nEeWOjS\u0016/";
         f[25] = ".\u0019'q}& \u0010`yz=m\u0011-8-3\rI?L\\8\b\u000exw\\z!,8QL<\u0002\u001dGY!\u00025\u0006AhU.q,^d\"qv\u0006KoV>\u0007\u001fSf[\u0007-\u000bSI@\"17h+w\u00196\bnS[:\"4C%q\u001dq4CyE\u0013\u0010N{i#\u007f\n8=EW\u0010\u0010+PmS";
         f[26] = "\u000b8c[\\6\u00007r\u0014=8\u000b<vN";
         f[27] = "V\u0011.^x1V\u00119\u0002t>LZ9\u001ct+K+lC-";
         f[28] = "SV=6@\u0019SV*jL\u0016I\u001d*tL\u0003Nl{+\u001eH";
         f[29] = "(-FXX*(-Q\u0004T%2fQ\u001aT05\u0017\u0001B\u0004w";
         f[30] = "5%\u001d'!a5%\n{-n/n\ne-{(\u001fZ=}1";
         f[31] = "\u0004\u0004CGVS\u0004\u0004T\u001bZ\\\u001eOT\u0005ZI\u0019>\u0000Y\t";
         f[32] = "v1~gQ\u0006v1i;]\tlzi%]\u001ck\u000b8z\u0005[";
         f[33] = "F\u0006I\u001eIzH\u000f\u000e\u0016Na\u0005\u000eCWeV\\&\u0002\u001fk#d\u000e\"@LRD\u00076\u0015n-\u001d$\u0003\u0018YDYT\u0010\u0007\u0015{I\u0010\u000f%iPe\u0005\u00014bZiT\u0012\u0019bZs'\u0000\u0019AFX\u000234aBn\u0014\u000eKm\\z\u0001\f2j\"\u0019\u0004\u000f%\u0016L_3-\u001fGs\u001f6P>lp\u007fZ\">a";
         f[34] = "G\u001f1>vo\u001d\u001f$<Of\u001b\u00115>#TMThe\u007f\u0003\u001c\u000f.&plK\\-)O";
         f[35] = "H \fMe\u0013@p\b\u0013\u0017\u0019]b\u0011@N<M\nZ\u001dq\u0011\u0000\u007f\u0018\u0010N\u0013-4\u0003\"P\r\u001d\f'>h?:\u0016#<x!\u0000~9<Q<=6\u0003DF8I\u0014^$f&\u00102,/~F 7$&&>-uQ\u0019/\u001d\u00142]\u0003m\u0019Kt-\u0019P\u0016-?P\u001b^ ,w\u0003\u0006z@=\u0001\u001a}-\u001e\n2\u0011Ah\rN6a\u0004f\u0005\u001a\"\u001b\u0004e\rq";
         f[36] = "Z*\u000b.\u00120V _q-=W=pvQ'm&tsJ5MAQs\u0012-\\&[nB018KnF0K8Hf-";
         f[37] = "STII\u00121TSM\fb(\u0005\u0011\u0013R\u000e\u001aVUH\u000eb4\u0019\u0014\u0018Y\u00184\u001a\u001cs\u000e\u00076\u0003\b\u001f\u0005\r\"\u0014m";
         f[38] = "0z\u0013ER#7}\u0017\u0000\":f?I^N\b0}\u0015\u0004\u001e_r2PRN%r1X9";
         f[39] = "5D\u007f\\t%2C{\u0019\u0004<c\u0001%Gh\u000e3Mz\u0011\u0004 \u007f\u0004.L~ |\fE\u001ba\"e\u0018)\u0010k6r}";
         f[40] = "2s$yYf4h3:\"i>p9\"N[c7h{\"61w%5\u001es\"3!E@m<~6!\u001f|6jY&Fskl)/P~3\f=tHm!ngt\u001e5Su(<I`)u+4\"u\"u2)Xu!}Y~Gw8i5uMc/\f";
         f[41] = "a$\f\u0000<%f#\bEL<7aV\u001b \u000ed%\u0007FL7e\u007f\f\u00061%eeZ|}8(e\rB+;4a6";
         f[42] = "E.?hCnOp)4-_g4\t\\LfL/eW\u00104]\f\u0007I\u0012Tz+<vH5\u001e\f?\u007f\\5z\fbmdVR\u0012\b0RTj\u00011fPiar21c`m+\u0017wawz#\u0005Quv|\u001ciGihcs:w_c\u001f\u000f?P}KMu\tVmfi\u000b(4m}C\u0000\u0018\r\u00124Bv*7I4\\wXfI2R!?lTbOL";
         f[43] = "\u0015v)iq`\u001dq%i\u001buB)m[\" \u001f|\u0015<xnLsye tBL";
         f[44] = " \u0004KHq\u0004s\t\u0005@\n\u001fp\u001a\u0014Cf-#_E\u001e\nG~\fN[hD-\u001eL$1\u001ff\r\u0011H:\u0015r\u001at";
         f[45] = "X>hSQ:P9dS;/\u000fa,a\u0002zS<T\u0007Z6\u0010?jQY*\u0014\u0004";
         f[46] = "6;\u0013Nkp1<\u0017\u000b\u001bi`~IUw[79\u0017\f*\f6gRY~`=mFN\u001b";
         f[47] = "d\u0019g\u0017Awc\u001ecR1n2\\=\f]\\d\u0019`W\u0001\u000b5B&\u0014\u000edb\u0011%\u001b1";
         f[48] = "'6e\tYA 1aL)Xqs?\u0012Ej&3bL\u0014=~n0\u0007FY!\u007f:\u0013)";
         f[49] = "E\u0007Jw&EM\u0000FwLP\u0012X\u000eEu\u0005O\u0002v\"/K\u001c\u0002\u001a{wQ\u0012=";
         f[50] = "*vgs\u0005Mpvrq<DvxcsPv\"48+\u0002!reb)VB{;gf<";
         f[51] = "uB\nWKq&^V,\u0014`:2O]\bb&HO^\u0000\t3COG\u001ds3@G,\bx3YZV\b{;2";
         f[52] = "@pZt\u0018z\u001apOv!s\u001c~^tMAO;\u0004#!'\u0010pF(\u001fq\u0013lB\u0013";
         f[53] = "YS;/Re^T?j\"|\u000f\u0016a4NN_U8b\"#\u0000\u0011}#\u001ef\u0013UyS\u0019|\u0019\u0001d?\u0012v\r\u0016\u0001";
         f[54] = "UY A#P\n_(H\\X\u0019\u0012g\u0018\rWsxg\u0014m\u0007n\\e\u0016\u0007\u0006rr`7\u001dRX\u0004 :\u001fDZ^f\u000b,MzXG\r%s\u000fG$4\u0018o\bQH %Ps\u000fq\rd`~Br1fCHPa@ ~UFg\u0017\u0007\u0000uo\u007f*;@\u0005\u0005d\u001e9\u0004PDa\u0014!e\bZZq=WNQt\b!S\u0005\u0003\u0018\u00106FZRa\f2\r\b>";
         f[55] = "\u0001@\u0018?J\u0007\u0006G\u001cz:\u001eW\u0005B$V,\u0001G\u001e~\u0007{C\b[(V\u0001C\u000bSC";
         f[56] = "\u0015lgAA\u0019\u0012kc\u00041\u0000C)=Z]2\u0010mc\u00061\u001c_,6QK\u001c\\$]";
         f[57] = "j^\u0019i\u0011\r~^\u0003:!\u0015iR\u00184M'?\u0017El\u001dpk\u0010F0F\u0012=A\u00127!Ae\\\u0000h\u001f\u0017f@\u0004S";
         f[58] = "x;BUF]\u007f<F\u00106D.~\u0018NZv~3I\u00176\u001d!l\u0000N\u0007C<f\t)\u000bC|n\u0003WXN2fx";
         f[59] = "^noL\u0004=M)&Ax?[v3=\u00153N\u007feT@iK\"^";
         f[60] = "+w\u00147.j|$\u00178\u0011`,i\u000f/}R~.Pw\u0011o#n\u0010w~8pm\u001fH*`:~\n$!j.io";
         f[61] = "xj\u0010\\7\b\u007fm\u0014\u0019G\u0011./JG+#}k\u0013\u001aGE\"!R\u001by\u0013!=V ";
         f[62] = "\"HW\u0000AE%OSE1\\t\r\r\u001b]n'IRG1@h\b\u0006\u0010K@k\u0000mGTBr\u0014\u0001L^Veq";
         f[63] = "Wtxi4\u0003\u0002=~\"\u0005\f^qf5i>\b5;k\u0005SQvz\"9\u0016B2~R`\u0011Ja8<5YRo\u00069aVB`a3|\u0006_\r=7~\u0002Va6=j\u00153";
         f[64] = "\u007fH\f\u001dq\n;Y[\u0010\u0000\u0016&^\u000eka\u000e:d\u0006mg\u000f+\\\f!?K \u0002\u0013\u001bdK>\u0003a\u001cc\u0018{G\u0003\u001f0\ny8";
         f[65] = "`I\u007fE \u001agN{\u0000P\u00036\f%^<1eH~\u0003P\u001f*\t.U*\u001f)\u0001E";
         f[66] = ",IN9\u000b\u000e+NJ|{\u0017z\f\u0014\"\u0017%.@OuCr~\u0011\u0015x\u0011\u0011wO\u00107{Ir\u000b\u001f \u0017Bx\u001f\bE";
         f[67] = "G,\u0001TKL@+\u0005\u0011;U\u0011i[OWgA+\u000b\u0014;\u0001\u001dgC\u0013\u0005W\u001e{G(\u0000U\u0007~^D\u000b_\u0013i;";
         f[68] = "Pgk^5oW`o\u001bEv\u0006\"1E)DV`l\u001aEs[%*M%rQ!<\"~v\u001054Nu|\u0004\"Q";
         f[69] = "}\u001f=\u007f\n~*L>p5tz\u0001&gYF*Az?5zsB7mRpn\u0012*\u0000[avGv}Oal\u0014F;Pj|\u0018*0Z~k}";
         f[70] = "W)hB:cP.l\u0007Jz\u0001l2Y&HR(m\u000fJq\u001cqh\u000e7e\u001ck;>";
      }
   }

   private record MioType0484(Vec3d a, float b, float c, float d, Vec3d e, boolean f, boolean g) {
   }
}
