package me.mioclient;

import com.mojang.authlib.GameProfile;
import java.io.DataInputStream;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import me.mioclient.mixin.MioContract1875;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.mob.ElytraFlightController;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.storage.NbtReadView;
import net.minecraft.storage.NbtWriteView;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class MioType1699 extends OtherClientPlayerEntity {
   public static final String m$$hhoRlXKvoqNBioCVE2R7ZB7B16qm5hn6YcbLL51uqDTJpcslbkgF2COCA9LQwjHCrbdp1IHlbUfIjirniXgvb0szN3y1fQR9Y;
   private final Set m$$811cbq2DSULo3HBpVFCpUjhH3GZPt4PpbTgxcq2elQzhLChUFSsSnngf8YvaCS4Df07chMfdcXj6J5ey5BOAFCfZJiZioE0FE = new HashSet();
   private SkinTextures m$$I9WBgUum5paU6cy5bqiLkZZ5VzV1kwHB5vYmqmvUX5g97KvgS9dcXyRtLLyFTgJT4ulrrn3YMy2PbpzK9KLZaw03BQvfA0HVq;
   private boolean m$$6BmKeUXPNlacg2RuZmVLOHIuAydhzukGk8c61bvS5H0fqhtawlXLwqOlmVNhiuKSkDmwUzAE5POkKnfLAGdSylFFPGQSoXkGf;
   private boolean m$$HdjXM5DtoEmDSNvbKuVFt1ZWaOwCtcznQKymFIa7xDN7MOSDreEy6czWa6jCrMVKdssldEfMs2ZF7GY8Hvu7fZkWFskiikKA6;
   private Vec3d m$$fnydLyxuhq4FEX8x8yVEZ81RqErh2Zvi8aIT09yZj0PJPeg0fAg2O6FDqt1E2huEltjaaNo8wmbiPP0XON4S4RZqT5a2RoJHi;
   private int m$$cMILtcsn6pgmVorvas9fFTFPG1Ar9aMbF2AxVZRWJKLjF8BKceofHGcj9vgGY2WR2TkphYLy4wZPVIPkdIa9b6iwPKBOBdWQi;
   private static int protectionSeed;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g = new Object[111];
   private static final String[] h = new String[111];

   public MioType1699(ClientWorld var1) {
      super(var1, new GameProfile(UUID.randomUUID(), ""));
   }

   public MioType1699(PlayerEntity var1) {
      super(MinecraftClient.getInstance().world, var1.getGameProfile());
      int var4 = 1968583562;
      PlayerEntity var3 = var1;
      MioType1699 var2 = this;
      var2.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var3, var4);
   }

   public void tickMovement() {
   }

   public void m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(PlayerEntity var1, int var2) {
      this.m$$cMILtcsn6pgmVorvas9fFTFPG1Ar9aMbF2AxVZRWJKLjF8BKceofHGcj9vgGY2WR2TkphYLy4wZPVIPkdIa9b6iwPKBOBdWQi = var1.age;
      PlayerEntity var8 = var1;
      double var10003 = ((Entity)var8).getX();
      PlayerEntity var9 = var1;
      double var10004 = ((Entity)var9).getY();
      PlayerEntity var10 = var1;
      this.m$$fnydLyxuhq4FEX8x8yVEZ81RqErh2Zvi8aIT09yZj0PJPeg0fAg2O6FDqt1E2huEltjaaNo8wmbiPP0XON4S4RZqT5a2RoJHi = new Vec3d(
         var10003, var10004, ((Entity)var10).getZ()
      );
      PlayerEntity var12 = var1;
      MioType1699 var11 = this;
      var11.copyFrom((Entity)var12);
      PlayerEntity var14 = var1;
      MioType1699 var13 = this;
      ((Entity)var13).copyPositionAndRotation((Entity)var14);
      PlayerEntity var15 = var1;
      this.lastYaw = ((Entity)var15).getYaw();
      PlayerEntity var16 = var1;
      float var18 = ((Entity)var16).getYaw();
      MioType1699 var17 = this;
      ((Entity)var17).setYaw(var18);
      PlayerEntity var19 = var1;
      this.lastPitch = ((Entity)var19).getPitch();
      PlayerEntity var20 = var1;
      float var22 = ((Entity)var20).getPitch();
      MioType1699 var21 = this;
      ((Entity)var21).setPitch(var22);
      this.bodyYaw = var1.bodyYaw;
      this.lastBodyYaw = var1.bodyYaw;
      this.headYaw = var1.headYaw;
      this.lastHeadYaw = var1.headYaw;
      this.limbAnimator.speed = var1.limbAnimator.speed;
      this.limbAnimator.lastSpeed = var1.limbAnimator.speed;
      this.limbAnimator.animationProgress = var1.limbAnimator.animationProgress;
      this.deathTime = 0;
      PlayerEntity var23 = var1;
      EntityPose var25 = ((Entity)var23).getPose();
      MioType1699 var24 = this;
      ((Entity)var24).setPose(var25);
      PlayerEntity var26 = var1;
      boolean var28 = ((Entity)var26).isSneaking();
      MioType1699 var27 = this;
      ((Entity)var27).setSneaking(var28);
      if (var1 instanceof AbstractClientPlayerEntity var3) {
         AbstractClientPlayerEntity var29 = var3;
         this.m$$I9WBgUum5paU6cy5bqiLkZZ5VzV1kwHB5vYmqmvUX5g97KvgS9dcXyRtLLyFTgJT4ulrrn3YMy2PbpzK9KLZaw03BQvfA0HVq = var29.getSkin();

         for (PlayerModelPart var7 : PlayerModelPart.values()) {
            if (var7 != PlayerModelPart.CAPE) {
               PlayerModelPart var31 = var7;
               AbstractClientPlayerEntity var30 = var3;
               if (((PlayerLikeEntity)var30).isModelPartVisible(var31)) {
                  PlayerModelPart var33 = var7;
                  Set var32 = this.m$$811cbq2DSULo3HBpVFCpUjhH3GZPt4PpbTgxcq2elQzhLChUFSsSnngf8YvaCS4Df07chMfdcXj6J5ey5BOAFCfZJiZioE0FE;
                  var32.add(var33);
               }
            }
         }
      }

      int var75 = 0;

      while (true) {
         MioType1699 var34 = this;
         PlayerInventory var35 = ((PlayerEntity)var34).getInventory();
         if (var75 >= var35.size()) {
            Hand var10001 = Hand.MAIN_HAND;
            PlayerEntity var44 = var1;
            ItemStack var45 = ((LivingEntity)var44).getMainHandStack();
            ItemStack var48 = var45.copy();
            Hand var47 = var10001;
            MioType1699 var46 = this;
            ((LivingEntity)var46).setStackInHand(var47, var48);
            var10001 = Hand.OFF_HAND;
            PlayerEntity var49 = var1;
            ItemStack var50 = ((LivingEntity)var49).getOffHandStack();
            ItemStack var53 = var50.copy();
            Hand var52 = var10001;
            MioType1699 var51 = this;
            ((LivingEntity)var51).setStackInHand(var52, var53);
            MioType1699 var54 = this;
            PlayerInventory var77 = ((PlayerEntity)var54).getInventory();
            PlayerEntity var55 = var1;
            PlayerInventory var56 = var55.getInventory();
            int var58 = var56.getSelectedSlot();
            PlayerInventory var57 = var77;
            var57.setSelectedSlot(var58);
            ((MioContract1875)this).mio$setLeaningPitch(((MioContract1875)var1).mio$getLeaningPitch());
            ((MioContract1875)this).mio$setLastLeaningPitch(((MioContract1875)var1).mio$getLastLeaningPitch());
            MioContract1875 var78 = (MioContract1875)this;
            PlayerEntity var59 = var1;
            var78.mio$setGlidingTicks(((LivingEntity)var59).getGlidingTicks());
            PlayerEntity var60 = var1;
            Vec3d var62 = ((Entity)var60).getVelocity();
            MioType1699 var61 = this;
            ((Entity)var61).setVelocity(var62);
            PlayerEntity var63 = var1;
            if (((LivingEntity)var63).isGliding()) {
               MioType1699 var64 = this;
               ((PlayerEntity)var64).startGliding();
            }

            var75 = 0;

            while (true) {
               int var66 = (-1842018842 ^ var2 >>> 4) - -2146679716 ^ protectionSeed & var2;
               int var65 = var1.age;
               if (var75 >= Math.min(var65, var66)) {
                  double var73 = 0.0;
                  double var71 = 0.0;
                  double var69 = 0.0;
                  MioType1699 var68 = this;
                  ((Entity)var68).setVelocity(var69, var71, var73);
                  return;
               }

               ElytraFlightController var67 = this.elytraFlightController;
               var67.update();
               var75++;
            }
         }

         MioType1699 var36 = this;
         PlayerInventory var10000 = ((PlayerEntity)var36).getInventory();
         PlayerEntity var37 = var1;
         PlayerInventory var10002 = var37.getInventory();
         int var39 = var75;
         PlayerInventory var38 = var10002;
         ItemStack var40 = var38.getStack(var39);
         ItemStack var43 = var40.copy();
         int var42 = var75;
         PlayerInventory var41 = var10000;
         var41.setStack(var42, var43);
         var75++;
      }
   }

   public void setPosition(double var1, double var3, double var5) {
      super.setPosition(var1, var3, var5);
      this.lastRenderX = var1;
      this.lastRenderY = var3;
      this.lastRenderZ = var5;
   }

   public void copyFrom(Entity var1) {
      ErrorReporter var4 = ErrorReporter.EMPTY;
      NbtWriteView var2 = NbtWriteView.create(var4);
      String var10001 = recoveredText$0();
      boolean var7 = true;
      String var6 = var10001;
      NbtWriteView var5 = var2;
      var5.putBoolean(var6, var7);
      NbtWriteView var9 = var2;
      Entity var8 = var1;
      var8.writeData((WriteView)var9);
      String var11 = recoveredText$1();
      NbtWriteView var10 = var2;
      var10.remove(var11);
      ErrorReporter var10000 = ErrorReporter.EMPTY;
      Entity var12 = var1;
      DynamicRegistryManager var19 = var12.getRegistryManager();
      NbtWriteView var13 = var2;
      NbtCompound var16 = var13.getNbt();
      DynamicRegistryManager var15 = var19;
      ErrorReporter var14 = var10000;
      ReadView var3 = NbtReadView.create(var14, (WrapperLookup)var15, var16);
      ReadView var18 = var3;
      MioType1699 var17 = this;
      ((Entity)var17).readData(var18);
      this.portalManager = var1.portalManager;
   }

   public Vec3d m$$3FJR6tUSTW84Z2prtYpjt9pEsFAqGUANOfWpcKfy8K0KsqdUWHSbl6sygr0dvfme0yo7nybpitct8xByTDuiiiKr6QqCGPWej(int var1) {
      return this.m$$fnydLyxuhq4FEX8x8yVEZ81RqErh2Zvi8aIT09yZj0PJPeg0fAg2O6FDqt1E2huEltjaaNo8wmbiPP0XON4S4RZqT5a2RoJHi;
   }

   public SkinTextures getSkin() {
      return this.m$$I9WBgUum5paU6cy5bqiLkZZ5VzV1kwHB5vYmqmvUX5g97KvgS9dcXyRtLLyFTgJT4ulrrn3YMy2PbpzK9KLZaw03BQvfA0HVq != null
         ? this.m$$I9WBgUum5paU6cy5bqiLkZZ5VzV1kwHB5vYmqmvUX5g97KvgS9dcXyRtLLyFTgJT4ulrrn3YMy2PbpzK9KLZaw03BQvfA0HVq
         : super.getSkin();
   }

   public boolean isModelPartVisible(PlayerModelPart var1) {
      PlayerModelPart var3 = var1;
      Set var2 = this.m$$811cbq2DSULo3HBpVFCpUjhH3GZPt4PpbTgxcq2elQzhLChUFSsSnngf8YvaCS4Df07chMfdcXj6J5ey5BOAFCfZJiZioE0FE;
      return var2.contains(var3);
   }

   public boolean m$$JqcGVsuQ3LGHaCuJWjTE63mRHk4JmbyJBaN8wn8Gs0992nzcbCiK0Z0wPCPpr9d0OyM6dfweDBjRLJp24x3gjtldxjEZmdyZw(int var1) {
      return this.m$$6BmKeUXPNlacg2RuZmVLOHIuAydhzukGk8c61bvS5H0fqhtawlXLwqOlmVNhiuKSkDmwUzAE5POkKnfLAGdSylFFPGQSoXkGf;
   }

   public void m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(boolean var1, int var2) {
      this.m$$6BmKeUXPNlacg2RuZmVLOHIuAydhzukGk8c61bvS5H0fqhtawlXLwqOlmVNhiuKSkDmwUzAE5POkKnfLAGdSylFFPGQSoXkGf = var1;
   }

   public int m$$1p4bhEOBGh7v1X5FaI016NK7cIkEZmnUyjfUmM7gmYYWkriQvbQPGtxBocrKHt3sZ6NSvONh32dxlwXhsjjKw0gSem0CKABPj(int var1) {
      return this.m$$cMILtcsn6pgmVorvas9fFTFPG1Ar9aMbF2AxVZRWJKLjF8BKceofHGcj9vgGY2WR2TkphYLy4wZPVIPkdIa9b6iwPKBOBdWQi;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(DataInputStream var1) {
      try {

      DataInputStream var28 = var1;
      int var2 = var28.readInt();
      if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null
         && MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null
         && var2 >= 0) {
         DataInputStream var29 = var1;
         double var3 = var29.readDouble();
         DataInputStream var30 = var1;
         double var5 = var30.readDouble();
         DataInputStream var31 = var1;
         double var7 = var31.readDouble();
         this.m$$fnydLyxuhq4FEX8x8yVEZ81RqErh2Zvi8aIT09yZj0PJPeg0fAg2O6FDqt1E2huEltjaaNo8wmbiPP0XON4S4RZqT5a2RoJHi = new Vec3d(var3, var5, var7);
         ClientPlayerEntity var32 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10000 = ((Entity)var32).getEyePos();
         Vec3d var34 = this.m$$fnydLyxuhq4FEX8x8yVEZ81RqErh2Zvi8aIT09yZj0PJPeg0fAg2O6FDqt1E2huEltjaaNo8wmbiPP0XON4S4RZqT5a2RoJHi;
         Vec3d var33 = var10000;
         double var169 = var33.distanceTo(var34);
         long var35 = 4666722622711529472L;
         if (var169 >= 9999.0) {
            throw new IllegalStateException();
         }

         DataInputStream var37 = var1;
         double var9 = var37.readDouble();
         DataInputStream var38 = var1;
         double var11 = var38.readDouble();
         DataInputStream var39 = var1;
         double var13 = var39.readDouble();
         ClientPlayerEntity var40 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var10000 = ((Entity)var40).getEyePos();
         Vec3d var42 = new Vec3d(var9, var11, var13);
         Vec3d var41 = var10000;
         double var171 = var41.distanceTo(var42);
         long var43 = 4666722622711529472L;
         if (var171 >= 9999.0) {
            throw new IllegalStateException();
         }

         DataInputStream var45 = var1;
         float var46 = var45.readFloat();
         float var15 = MathHelper.wrapDegrees(var46);
         DataInputStream var47 = var1;
         float var172 = var47.readFloat();
         int var48 = 1135869952;
         float var173 = var172 % 360.0F;
         int var49 = -1028390912;
         int var50 = 1119092736;
         float var53 = 90.0F;
         float var52 = -90.0F;
         float var51 = var173;
         float var16 = Math.clamp(var51, var52, var53);
         DataInputStream var54 = var1;
         float var55 = var54.readFloat();
         float var17 = MathHelper.wrapDegrees(var55);
         DataInputStream var56 = var1;
         float var174 = var56.readFloat();
         int var57 = 1135869952;
         float var175 = var174 % 360.0F;
         int var58 = -1028390912;
         int var59 = 1119092736;
         float var62 = 90.0F;
         float var61 = -90.0F;
         float var60 = var175;
         float var18 = Math.clamp(var60, var61, var62);
         float var71 = var18;
         float var70 = var17;
         double var68 = var13;
         double var66 = var11;
         double var64 = var9;
         MioType1699 var63 = this;
         ((Entity)var63).refreshPositionAndAngles(var64, var66, var68, var70, var71);
         this.lastYaw = var15;
         float var73 = var17;
         MioType1699 var72 = this;
         ((Entity)var72).setYaw(var73);
         this.lastPitch = var16;
         float var75 = var18;
         MioType1699 var74 = this;
         ((Entity)var74).setPitch(var75);
         DataInputStream var76 = var1;
         float var77 = var76.readFloat();
         this.bodyYaw = MathHelper.wrapDegrees(var77);
         DataInputStream var78 = var1;
         float var79 = var78.readFloat();
         this.lastBodyYaw = MathHelper.wrapDegrees(var79);
         DataInputStream var80 = var1;
         float var81 = var80.readFloat();
         this.headYaw = MathHelper.wrapDegrees(var81);
         DataInputStream var82 = var1;
         float var83 = var82.readFloat();
         this.lastHeadYaw = MathHelper.wrapDegrees(var83);
         DataInputStream var84 = var1;
         this.limbAnimator.speed = var84.readFloat();
         this.limbAnimator.lastSpeed = this.limbAnimator.speed;
         DataInputStream var85 = var1;
         this.limbAnimator.animationProgress = var85.readFloat();
         if (!(this.limbAnimator.speed < 0.0F) && !(this.limbAnimator.animationProgress < 0.0F)) {
            float var86 = this.limbAnimator.speed;
            if (Float.isFinite(var86)) {
               float var87 = this.limbAnimator.animationProgress;
               if (Float.isFinite(var87)) {
                  this.deathTime = 0;
                  Vec3d var89 = new Vec3d(0.0, 0.0, 0.0);
                  MioType1699 var88 = this;
                  ((Entity)var88).setVelocity(var89);
                  EntityPose var19 = null;
                  DataInputStream var90 = var1;
                  int var20 = var90.readInt();

                  for (EntityPose var24 : EntityPose.values()) {
                     EntityPose var91 = var24;
                     if (var91.getIndex() == var20) {
                        var19 = var24;
                        break;
                     }
                  }

                  if (var19 == null) {
                     throw new IllegalStateException();
                  }

                  EntityPose var93 = var19;
                  MioType1699 var92 = this;
                  ((Entity)var92).setPose(var93);
                  DataInputStream var94 = var1;
                  boolean var96 = var94.readBoolean();
                  MioType1699 var95 = this;
                  ((Entity)var95).setSneaking(var96);
                  DefaultedRegistry var176 = Registries.ITEM;
                  DataInputStream var97 = var1;
                  String var98 = var97.readUTF();
                  Identifier var100 = Identifier.of(var98);
                  DefaultedRegistry var99 = var176;
                  Item var163 = (Item)var99.get(var100);
                  DefaultedRegistry var177 = Registries.ITEM;
                  DataInputStream var101 = var1;
                  String var102 = var101.readUTF();
                  Identifier var104 = Identifier.of(var102);
                  DefaultedRegistry var103 = var177;
                  Item var164 = (Item)var103.get(var104);
                  Hand var10001 = Hand.MAIN_HAND;
                  Item var105 = var163;
                  ItemStack var108 = var105.getDefaultStack();
                  Hand var107 = var10001;
                  MioType1699 var106 = this;
                  ((LivingEntity)var106).setStackInHand(var107, var108);
                  var10001 = Hand.OFF_HAND;
                  Item var109 = var164;
                  ItemStack var112 = var109.getDefaultStack();
                  Hand var111 = var10001;
                  MioType1699 var110 = this;
                  ((LivingEntity)var110).setStackInHand(var111, var112);
                  DataInputStream var113 = var1;
                  int var165 = var113.readInt();
                  if (var165 >= 0 && var165 <= 4) {
                     for (int var166 = 0; var166 < var165; var166++) {
                        DefaultedRegistry var178 = Registries.ITEM;
                        DataInputStream var114 = var1;
                        String var115 = var114.readUTF();
                        Identifier var117 = Identifier.of(var115);
                        DefaultedRegistry var116 = var178;
                        Item var25 = (Item)var116.get(var117);
                        Item var118 = var25;
                        ItemStack var26 = var118.getDefaultStack();
                        int var27 = -1;
                        TagKey var120 = ItemTags.HEAD_ARMOR;
                        ItemStack var119 = var26;
                        if (var119.isIn(var120)) {
                           MioEnum0098 var121 = MioEnum0098.HELMET;
                           var27 = var121.m$$Byx5Q0Ct4YKZeMRSfCzKV8UnmKqhVGQ01fNR9bAUCvIyS3rCHIxBRZileyK356SsaKRdNpuKacKZ61Gg64wLpobx1pMDx6Tjb();
                        } else {
                           TagKey var123 = ItemTags.CHEST_ARMOR;
                           ItemStack var122 = var26;
                           if (!var122.isIn(var123) && var25 != Items.ELYTRA) {
                              TagKey var126 = ItemTags.LEG_ARMOR;
                              ItemStack var125 = var26;
                              if (var125.isIn(var126)) {
                                 MioEnum0098 var127 = MioEnum0098.LEGGINGS;
                                 var27 = var127.m$$Byx5Q0Ct4YKZeMRSfCzKV8UnmKqhVGQ01fNR9bAUCvIyS3rCHIxBRZileyK356SsaKRdNpuKacKZ61Gg64wLpobx1pMDx6Tjb();
                              } else {
                                 TagKey var129 = ItemTags.FOOT_ARMOR;
                                 ItemStack var128 = var26;
                                 if (var128.isIn(var129)) {
                                    MioEnum0098 var130 = MioEnum0098.BOOTS;
                                    var27 = var130.m$$Byx5Q0Ct4YKZeMRSfCzKV8UnmKqhVGQ01fNR9bAUCvIyS3rCHIxBRZileyK356SsaKRdNpuKacKZ61Gg64wLpobx1pMDx6Tjb();
                                 }
                              }
                           } else {
                              MioEnum0098 var124 = MioEnum0098.CHESTPLATE;
                              var27 = var124.m$$Byx5Q0Ct4YKZeMRSfCzKV8UnmKqhVGQ01fNR9bAUCvIyS3rCHIxBRZileyK356SsaKRdNpuKacKZ61Gg64wLpobx1pMDx6Tjb();
                           }
                        }

                        if (var27 != -1) {
                           MioType1699 var131 = this;
                           PlayerInventory var179 = ((PlayerEntity)var131).getInventory();
                           ItemStack var134 = var26;
                           int var133 = var27;
                           PlayerInventory var132 = var179;
                           var132.setStack(var133, var134);
                        }
                     }

                     MioContract1875 var180 = (MioContract1875)this;
                     DataInputStream var135 = var1;
                     float var184 = var135.readFloat();
                     int var136 = 1135869952;
                     float var185 = var184 % 360.0F;
                     int var137 = -1028390912;
                     int var138 = 1119092736;
                     float var141 = 90.0F;
                     float var140 = -90.0F;
                     float var139 = var185;
                     var180.mio$setLeaningPitch(Math.clamp(var139, var140, var141));
                     MioContract1875 var181 = (MioContract1875)this;
                     DataInputStream var142 = var1;
                     float var186 = var142.readFloat();
                     int var143 = 1135869952;
                     float var187 = var186 % 360.0F;
                     int var144 = -1028390912;
                     int var145 = 1119092736;
                     float var148 = 90.0F;
                     float var147 = -90.0F;
                     float var146 = var187;
                     var181.mio$setLastLeaningPitch(Math.clamp(var146, var147, var148));
                     DataInputStream var149 = var1;
                     boolean var167 = var149.readBoolean();
                     MioContract1875 var182 = (MioContract1875)this;
                     DataInputStream var150 = var1;
                     var182.mio$setGlidingTicks(var150.readInt());
                     MioType1699 var151 = this;
                     if (((LivingEntity)var151).getGlidingTicks() < 0) {
                        throw new IllegalStateException();
                     }

                     if (var167) {
                        MioType1699 var152 = this;
                        ((PlayerEntity)var152).startGliding();
                     }

                     int var168 = 0;

                     while (true) {
                        byte var154 = 10;
                        int var153 = var2;
                        if (var168 >= Math.min(var153, var154)) {
                           double var161 = 0.0;
                           double var159 = 0.0;
                           double var157 = 0.0;
                           MioType1699 var156 = this;
                           ((Entity)var156).setVelocity(var157, var159, var161);
                           return;
                        }

                        ElytraFlightController var155 = this.elytraFlightController;
                        var155.update();
                        var168++;
                     }
                  }

                  throw new IllegalStateException();
               }
            }
         }

         throw new IllegalStateException();
      } else {
         throw new IllegalStateException();
      }
   
      } catch (Throwable $sourceException0) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException0);
      }
}

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
recoveredInitializationExit: {

      a();
      String[] var21 = new String[3];
      int var19 = 0;
      String var18 = "\u001ba\\\u00d1_U\u0086BOa\u00d7\u0016\u00d0\u00fe\u00f7\u000f\u00fe\u0002\u00e0\u00bd\u00c8\u00d8t\u00f3\u0011W\u001c\u00d0\u00a9&\u00d8\t\u008e\u00c1\u00e0\u00ff\u0097\u00f7,E\u0087";
      int var20 = "\u001ba\\\u00d1_U\u0086BOa\u00d7\u0016\u00d0\u00fe\u00f7\u000f\u00fe\u0002\u00e0\u00bd\u00c8\u00d8t\u00f3\u0011W\u001c\u00d0\u00a9&\u00d8\t\u008e\u00c1\u00e0\u00ff\u0097\u00f7,E\u0087"
         .length();
      char var17 = 15;
      int var16 = -1;

      while (true) {
         char[] var10002;
         label59: {
            char[] var10003 = var18.substring(++var16, var16 + var17).toCharArray();
            int var10004 = var10003.length;
            int var22 = 0;
            byte var39 = 93;
            var10002 = var10003;
            int var27 = var10004;
            if (var10004 > 1) {
               var39 = 93;
               var27 = var10004;
               if (var10004 <= var22) {
                  break label59;
               }
            }

            do {
               var10002[var22] = (char)(var10002[var22] ^ var39 ^ switch (var22 % 7) {
                  case 0 -> 90;
                  case 1 -> 91;
                  case 2 -> 45;
                  case 3 -> 123;
                  case 4 -> 118;
                  case 5 -> 43;
                  default -> 44;
               });
            } while (var27 > ++var22);
         }

         String var41 = new String(var10002).intern();
         int var29 = -1;
         var21[var19++] = var41;
         if ((var16 += var17) >= var20) {
            a = var21;
            b = new String[3];
            long var8 = 4570260615617712146L;
            long[] var14 = new long[54];
            int var11 = 0;
            String var12 = "\u00d9\u00a8+ay\u00c4\u0019\u00e7\u00a4\u000b\u0018V\u00ceO\u00df\u00b3?S\u0093c8\u0007a\u00f8G\u0013\u00aa:\u008ek\u008b&\u009c\u009a\u00ac9\u0087R\u00f8\u000b\u00e2\u00e0t0\u00c3+[\f\u0098v\u00ebU&+U\u00c8A\u00c4\u00ad\u00a7\u00c9\u0018\u0015\u00f9\u00c9\u00b4uw,\u00c17=zE\u00f7\u00a4G\u00c6}\u0087o\u001c6 \u0000\u00b5\u008a\f\u00abh=B\u0010\u0005\u00ce\u00fd\u00fc\u00ce/E\u001e'\u0094K\u00f7\u00b3/\u0096a\u00bcb\u0090ju\u00eeGA\u00ad=Q4\u0088q\u00af\u0010\u00ee\u00f6E\u0001\\0\u008eet\u00a0B\u00fe\u0003\u00bf\u00cb\u00f7\u00a9)\u00fc\u0082)<`o\u00b7\u0007\u00fd\u00cdg%1\u0016\u00f9\u00a3\u00ad\u00f3\u00ffy\u00fbI\"E\u00de\u00b7\u00a6\u0087\u0007\u00e4}\bt\u001con`;%\t\u00b7a_\u0016C\u00cbmh\u0015\u0095Z\u00eb)^\u00bf\u009f\u00a6%$q\u00941\u00dd,<\u00abX\u00fb_6H\u00e2=]eZ\u00c4\u0004\u00e9\u00f3&c\u00a4\u00a7=\u00b1\u00e2D;%\u00c3\u00f4\u00e3M\u00e2j\u00d4\u001f\u00d6\u00db\u0098\u00d5\u009c\u00cepFc\u0083\u00c6\b\u00c5\u00c3\u00cdQ\u00ca\u0090}\u00dfV/\u00b2\u00fap:=\u00fe\u000e\u00ce\u008f\u00b7p8K<\u00da\u00b6\u00d4^i\u009a\u00ead\u00d7kfx\u00b2\u008f\u00ddd\u00d5\u0089>\u00e9\u008a\u00dd\u00f9N\u00e6\u0003[\u0094\u00aa\u00eaP\u00fa\u00db\u00d4o\u0016\u00ce\u00c3b\u00e5k\u00e1\u0089D\u00be\u00d7\u00c6\u00b9L\u00c9\u000fk\u0018u\u00bd\n\u0014\u00ba~\\a\u00a8\u00f9\u00c287\u00d4\u00c0\u008a\u00e3N\u00e08.C\u00b1,\u00eb\u009f!\u001a\u00a68\u0010V\u00f8q>\u0081\u00d4\u008a\u000bF9\u00e2\u00f9\u00f2\f]\u00ae{\u00a9\u00e0\u00c1!\u0019U\u00a1\u00e3|\\4\u00c4\u00ce\u00ec\u00b4\b\u0007A\u0018!\u0085\u00f2\u00d4\u00a6\u0010F\u0002\u0092u\u001akr\u00dcP\u0088\u008e\u00b7@";
            int var13 = "\u00d9\u00a8+ay\u00c4\u0019\u00e7\u00a4\u000b\u0018V\u00ceO\u00df\u00b3?S\u0093c8\u0007a\u00f8G\u0013\u00aa:\u008ek\u008b&\u009c\u009a\u00ac9\u0087R\u00f8\u000b\u00e2\u00e0t0\u00c3+[\f\u0098v\u00ebU&+U\u00c8A\u00c4\u00ad\u00a7\u00c9\u0018\u0015\u00f9\u00c9\u00b4uw,\u00c17=zE\u00f7\u00a4G\u00c6}\u0087o\u001c6 \u0000\u00b5\u008a\f\u00abh=B\u0010\u0005\u00ce\u00fd\u00fc\u00ce/E\u001e'\u0094K\u00f7\u00b3/\u0096a\u00bcb\u0090ju\u00eeGA\u00ad=Q4\u0088q\u00af\u0010\u00ee\u00f6E\u0001\\0\u008eet\u00a0B\u00fe\u0003\u00bf\u00cb\u00f7\u00a9)\u00fc\u0082)<`o\u00b7\u0007\u00fd\u00cdg%1\u0016\u00f9\u00a3\u00ad\u00f3\u00ffy\u00fbI\"E\u00de\u00b7\u00a6\u0087\u0007\u00e4}\bt\u001con`;%\t\u00b7a_\u0016C\u00cbmh\u0015\u0095Z\u00eb)^\u00bf\u009f\u00a6%$q\u00941\u00dd,<\u00abX\u00fb_6H\u00e2=]eZ\u00c4\u0004\u00e9\u00f3&c\u00a4\u00a7=\u00b1\u00e2D;%\u00c3\u00f4\u00e3M\u00e2j\u00d4\u001f\u00d6\u00db\u0098\u00d5\u009c\u00cepFc\u0083\u00c6\b\u00c5\u00c3\u00cdQ\u00ca\u0090}\u00dfV/\u00b2\u00fap:=\u00fe\u000e\u00ce\u008f\u00b7p8K<\u00da\u00b6\u00d4^i\u009a\u00ead\u00d7kfx\u00b2\u008f\u00ddd\u00d5\u0089>\u00e9\u008a\u00dd\u00f9N\u00e6\u0003[\u0094\u00aa\u00eaP\u00fa\u00db\u00d4o\u0016\u00ce\u00c3b\u00e5k\u00e1\u0089D\u00be\u00d7\u00c6\u00b9L\u00c9\u000fk\u0018u\u00bd\n\u0014\u00ba~\\a\u00a8\u00f9\u00c287\u00d4\u00c0\u008a\u00e3N\u00e08.C\u00b1,\u00eb\u009f!\u001a\u00a68\u0010V\u00f8q>\u0081\u00d4\u008a\u000bF9\u00e2\u00f9\u00f2\f]\u00ae{\u00a9\u00e0\u00c1!\u0019U\u00a1\u00e3|\\4\u00c4\u00ce\u00ec\u00b4\b\u0007A\u0018!\u0085\u00f2\u00d4\u00a6\u0010F\u0002\u0092u\u001akr\u00dcP\u0088\u008e\u00b7@"
               .length();
            int var10 = 0;

            label48:
            while (true) {
               var29 = var10;
               var10 += 8;
               byte[] var15 = var12.substring(var29, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
               long[] var10000 = var14;
               var29 = var11++;
               long var37 = (var15[0] & 255L) << 56
                  | (var15[1] & 255L) << 48
                  | (var15[2] & 255L) << 40
                  | (var15[3] & 255L) << 32
                  | (var15[4] & 255L) << 24
                  | (var15[5] & 255L) << 16
                  | (var15[6] & 255L) << 8
                  | var15[7] & 255L;
               byte var42 = -1;

               while (true) {
                  long var48 = var37 ^ var8;
                  switch (var42) {
                     case 0:
                        var10000[var29] = var48;
                        if (var10 >= var13) {
                           c = var14;
                           d = new Integer[54];
                           protectionSeed = 871259;
                           long var0 = 2305260675009438075L;
                           long[] var6 = new long[3];
                           int var3 = 0;
                           String var4 = "edz_\u00ebY\u0092\u00ae\u0019\u0019\u0099'i\u00b5\u008e\u00a4[\u00e3d\u00ec\u00ee\u008b\u00b5`";
                           int var5 = "edz_\u00ebY\u0092\u00ae\u0019\u0019\u0099'i\u00b5\u008e\u00a4[\u00e3d\u00ec\u00ee\u008b\u00b5`".length();
                           int var2 = 0;

                           do {
                              int var33 = var2;
                              var2 += 8;
                              byte[] var7 = var4.substring(var33, var2).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                              var33 = var3++;
                              var48 = (
                                    (var7[0] & 255L) << 56
                                       | (var7[1] & 255L) << 48
                                       | (var7[2] & 255L) << 40
                                       | (var7[3] & 255L) << 32
                                       | (var7[4] & 255L) << 24
                                       | (var7[5] & 255L) << 16
                                       | (var7[6] & 255L) << 8
                                       | var7[7] & 255L
                                 )
                                 ^ var0;
                              byte var44 = -1;
                              var6[var33] = var48;
                           } while (var2 < var5);

                           e = var6;
                           f = new Long[3];
                           long var23 = 8010218090263064290L;
                           protectionSeed = -1610813720;
                           m$$hhoRlXKvoqNBioCVE2R7ZB7B16qm5hn6YcbLL51uqDTJpcslbkgF2COCA9LQwjHCrbdp1IHlbUfIjirniXgvb0szN3y1fQR9Y = "mio_side_player";
                           break recoveredInitializationExit;
                        }
                        break;
                     default:
                        var10000[var29] = var48;
                        if (var10 < var13) {
                           continue label48;
                        }

                        var12 = "\u00d9/\u00f8L\u0014R\u00f9\u00ba(\u00df\n\u00e3\u0087A\u00c3`";
                        var13 = "\u00d9/\u00f8L\u0014R\u00f9\u00ba(\u00df\n\u00e3\u0087A\u00c3`".length();
                        var10 = 0;
                  }

                  int var32 = var10;
                  var10 += 8;
                  var15 = var12.substring(var32, var10).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
                  var10000 = var14;
                  var29 = var11++;
                  var37 = (var15[0] & 255L) << 56
                     | (var15[1] & 255L) << 48
                     | (var15[2] & 255L) << 40
                     | (var15[3] & 255L) << 32
                     | (var15[4] & 255L) << 24
                     | (var15[5] & 255L) << 16
                     | (var15[6] & 255L) << 8
                     | var15[7] & 255L;
                  var42 = 0;
               }
            }
         }

         var17 = var18.charAt(var16);
      }
   
}
}

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "TJZ\u001f9 JB@PD0J";
      g[1] = "/\u000f*z*I$\u0000;5KG/\u000b?o";
      g[2] = boolean.class;
      h[2] = "java/lang/Boolean";
      g[3] = "\\a\u0004\u0006\u0010cRhC\u000e\u0017x\u001fi\u000eO<OFAO\u00072:~ioX\u0015K^`{\r74\u0007CN\u0000\u0000]C3]\u001fLbSwB=0I\u007fbL,;Cs3_\u0001;Ci@M\u0001\u0018_Be~,8[tsCS4E`fA*3;\u0003cB=OUET`\u0007\u001ej\u0005Q\u001d&5ie=o&8";
      g[4] = long.class;
      h[4] = "java/lang/Long";
      g[5] = int.class;
      h[5] = "java/lang/Integer";
      g[6] = "8\u0001_\bCK8\u0001HTOD\"JHJOQ%;\u001a\u0010\u001b\u0015";
      g[7] = "BP#1ArBP4mM}X\u001b4sMh_jf)\u001a*";
      g[8] = "{\u001f>20\u0007{\u001f)n<\baT)p<\u001df%s$k]";
      g[9] = void.class;
      h[9] = "java/lang/Void";
      g[10] = "h0]4sJh0Jh\u007fEr{Jv\u007fPu\n\u0018,(\u0017";
      g[11] = "\bvK\u001e&j>SK\u001e162\\QU1(2IV$cre\u000e\u001e";
      g[12] = "Fz`\u001c!VHs'\u0014&M\u0005rjU0xbo\u0005\u0000zzlz~\u001d<QJp\u007f\u001d}hox\u0003(:Z^.>G'kdx\u000b=&sM,\u0001F\tvYo\f'\u0005k\u001f,x#!aAK\u001d\u0006\u0007\u000f\\t,ApchZ\u000b32~[L\fH\fL|k47{On&\u0019\u0016.QyQ7\u0003;";
      g[13] = float.class;
      h[13] = "java/lang/Float";
      g[14] = "1+dzi\u007f1+s&ep+`s8ee,\u0011'`6";
      g[15] = "\"bN-s$\"bYq\u007f+8)Yo\u007f>?X\b7-";
      g[16] = "Q\u0010>tD\u001cZ\u001f/;'\u0011O\u0019";
      g[17] = "\u001a\n\u001bo_|\u001a\n\f3Ss\u0000A\f-Sf\u00070[q\u0007%";
      g[18] = double.class;
      h[18] = "java/lang/Double";
      g[19] = "V\u0001wnD\bV\u0001`2H\u0007LJ`,H\u0012K;2w\u0010X";
      g[20] = "?\u000eZV\r\u0003?\u000eM\n\u0001\f%EM\u0014\u0001\u0019\"4\u001fJY]";
      g[21] = "vzBRJ\u0012vzU\u000eF\u001dl1U\u0010F\bk@\u0007N\u0011C";
      g[22] = "\u0015!\u000bkn^\u0015!\u001c7bQ\u000fj\u001c)bD\b\u001bGs;\u0002";
      g[23] = "\u0017\u0003*i}\u000e\u0017\u0003=5q\u0001\rH=+q\u0014\n9ov#QK";
      g[24] = "CfL\u007f=DCf[#1KY-[=1^^\\\u0000hd\u001f";
      g[25] = "\boFoVs\boQ3Z|\u0012$Q-Zi\u0015U\u0003p\b/T";
      g[26] = "\u001fAOy~B\u001fAX%rM\u0005\nX;rX\u0002{\fe!\u001eUGW6`X.\u0013\u0003`'";
      g[27] = "pZ$=B>pZ3aN1j\u00113\u007fN$m`b'\u0017`";
      g[28] = "~\u001d?\\81~\u001d(\u00004>dV(\u001e4+c'zCfn(";
      g[29] = "u2T\nzOu2CVv@oyCHvUh\b\u0015\u0010\"\u0013";
      g[30] = "\u001c*\u0002\u0007\b\u0000\u0017%\u0013Hu\u0018\u0004\"\u001a\u0001";
      g[31] = "q%\b=QBq%\u001fa]Mkn\u001f\u007f]Xl\u001fM\"\u000f\u001c-";
      g[32] = "1,\\n\u0001B1,K2\rM+gK,\rX,\u0016\u001bu_\u0019";
      g[33] = "#Zh\u000b_$&\u0015Z\u000b\u0005,\u0000Un\u001f\u0005\u001e=I{\u000b\u001c";
      g[34] = "|WTN,\fwXE\u0001D\fyWV";
      g[35] = "\u007ft-\fu\b\u007ft:Py\u0007e?:Ny\u0012bNh\u0015!S";
      g[36] = "\u0018\u0016lM\u001c<\u0018\u0016{\u0011\u00103\u0002]{\u000f\u0010&\u0005,/WG";
      g[37] = "mOS_B\u001amOD\u0003N\u0015w\u0004D\u001dN\u0000pu\u0010H\u001dA";
      g[38] = "qD\"\u0015L@qD5I@Ok\u000f5W@Zl~d\u0002\u0017\u0019";
      g[39] = "Y%oAm^o\u0000oAz\u0002c\u000fu\nz\u001cc\u001ar{-@7Y:";
      g[40] = ")\u001c\u001f%\u001d-'\u0015X-\u001a6j\u0014\u0015lF-\n\u0016i\"M%p<x17\u0005\u0011\u000e\\\r\u0002\u001b\b7z>\u0011\u001b( z+C\u0000\u0013N]\u00046\u00144,g\u0018-\u0018u\u001a\u007f)\u00038,-C%5'%\f\u0004\u0012M\u0006(7\u007f?\u00047\u0016,K0D\r*\u001dby6-\u00053u$\f3\u0006!Cq@\u0005\u0005O}\f.";
      g[41] = ",?\b1^}'0\u0019~4~3<\u00125";
      g[42] = "&\u0018(KH\u0007&\u0018?\u0017D\b<S?\tD\u001d;\"j]\u0013\\";
      g[43] = "\n#`^*_\n81\u0002U^\u0002>j\u00049lV\u007f1Rn;^\u007fe\u001f:\u0005\u0015>o\u0011U\nR-v\fkA\u0013'xc";
      g[44] = ":)X<\u0014;:,\u0003<u=j,\u0004`\u0019\u000f9iX?NX9:Xg\u001c;x+Y;u";
      g[45] = "\t\u0004E 4MR\b\u0000\"H^_P@r3 \tI\u0001a4CTJSoH";
      g[46] = "d@s\u0015\u001e]4\u0011eK%\u00069W~HI4o\u0012#\u0013\u0015ciF\u007fJ\u001d_mK!\u0012%";
      g[47] = "\u0011#\rP*\u001d\u0011a\u0012JG\u0011\u0011$:W;\u000b+?>R \u0019\u000bXKG~IJd\u000fZ?\u000fwiMY;\u001fI\"\fS5p";
      g[48] = "/h-JF;\u007f9;\u0014}`r\u007f \u0017\u0011R%8~NL\u0005!i|\u0010\u0014f`x}L}";
      g[49] = "<\t\u0019&A\u001b>\u001a\u0015}zrB\u000b%N\u001bKi\u0010IEG\u0019x3+[Ey_\u0014\u0010d\u001f\u0018;3\u0013m\u000b\u0018_3N\u007f3{w-$\"\u0005yO>\u001dt\u0007DDM\u001e#4MH\u0014;e6Z_\u001c)C\"[Y#EU>EFL\u0016e\bN:0\u0013B*fhJ%D:KL4\u0004&:Pf?4\u001f@[{\u0001\u000bn\u0005Zb\u001ct$\u000b\u0019?NH`\u0016Xys";
      g[50] = "q.\u0012pcxs'\u0016'\u001c|{4\t*pN)xTq\u001cun:Y=|`*2\u0003M";
      g[51] = "lO-\u0003<\fn^9\u0017M\u0017=H=\r!%k\naWqra\t2\u0016\"L*H8\u0018M";
      g[52] = "X3\u007fn\u0005\"\u0005<hou;R>sx\u0019\t\u0004y. L^V>v|\u0004;\u0005?~au";
      g[53] = "{\u001ac\u000fy\u000b-D$~k\u0015p%&G;\u0004p\u001bf\u0011dG\u001c\u001cz\u001b}Ax\u001bb\u0000}y";
      g[54] = "%\u0013Y\u0019'-g\u0004\nH^.0\u0014\t\u00132\u001ccSTOcK$\u0019\u0006\u001b.+!\u000bXI^rdQ\u0014\u0018`22\u000eWt";
      g[55] = "=7t@\u0012\u0015:-%HrD3:p\\r\u001ej<iKLU+6g$C\u00128/z\u001a\bS2!\u0015\u0015O@+<+^\u000eJ%S$\u0019\u001dS8moX\u0017]W";
      g[56] = "/\u0014k\u001553-\u0005\u007f\u0001D(~\u0013{\u001b(\u001a*_ CzMxPd\u00125&~\u001ez\u0012D";
      g[57] = "\u0017Gjl g\n\u001f70\u001cc\u0015X2;pQG\u001dna,\u0006\u0017B+<z=\u0003Fka\u001ci\u001b\u001cb`}tCA>\\";
      g[58] = "#`a{hm!quo\u0019vrgquuD% *( \u0013tk{v sfck~\u0019";
      g[59] = "!w6B%\\q& \u001c\u001e\u0007|`;\u001fr5,,cH\u001e\tav?A~\u001bif7xu\u0012{xb\u0018g\u001akp[\u0013n\bu%;\u0001f\u0018}\u001cjEq\u001e~\"!\u0004{\u0010\u0011-f\u0017b\r/f'\u001dlb/vg\u0018w\u0001ngfD\u001e";
      g[60] = "!bSl.\\rc[q_\\%bVh3nq&\f5_P4{U~:\u00035sH\u000f4I\"z\u000fo&A2r6";
      g[61] = "9r}\u0004]b;ci\u0010,yhum\n@K;12\\,p}{=\u001dLe9sgm";
      g[62] = "K?Q\u001bs\fI.E\u000f\u0002\u0017\u001a8A\u0015n%I}\u001bB\u0002K\u0012!^JfL\n:^r";
      g[63] = "\u001a)'I\rP\u001f;y\u001b}U\u000e$(A\u0011g]`v\u001bA0\u0007g:O\rZ[h3M}I\u00127'V\u001dL\u0000iu&";
      g[64] = "NA#$\u00037\u001e\u00105z8l\u0013V.yT^@\u0012v%82\u000f\u0013w#\u0004v\u0012R1\u001e";
      g[65] = "jz\u000fm\u0011\u000e:+\u00193*U7m\u00020Fga/^j\u00150k,\r+E\u000e m\u0007%*\u000e0-\u0002>IO!,^W";
      g[66] = "So^U>OQ~JAOT\u0002hN[#fR+\u0017\u0001O\b\nqQ\u0004+\u000f\u0012jQ<";
      g[67] = "y<\u0011#\fc)m\u0007}78$+\u001c~[\npgG)\u000f]\"h\u0003wF6$&\u001dw7c#k\u001cpT\"2j@\u0019";
      g[68] = "h}&\u0010\f\u001en38\u0010}\u000bj&$\u0013\u0006uysb\u001f\u0019\u001ee<>A}";
      g[69] = "l??\u0003d>h2a[\\g<.>\u00010UlneV\\9 kg[`}=*!f0z#b.\u0006%>+8^";
      g[70] = "9\u007f(+\u0011q,; qat8{:|\rFj6e!a}-ujk\u0001hi}0\u001b";
      g[71] = "'6\u0005\u001f].wg\u0013Afuz!\bB\nG*cV\u001df)r8\u0017\u001d\u0002.j#\u0017%Xz+=\u0001F\u0019k*ah";
      g[72] = "Fz1\u0019)\tDk%\rX\u0012\u0017}!\u00174 A?}MewK<.\f7I\u0000}$\u0002X";
      g[73] = "]x\u001e\u00131\u001e@ CO\r\u001a_gFDa(\r\"\u001a\u001c=\u007fV$TJ}\u0015\n+]H\rAX'FJn\u0000I&\u001a#";
      g[74] = "\u000f\u001cB~\u001e\u000e_MT %UR\u000bO#Ig\u0006G\u001f|\u001d0T\u0007E \u001cPF\u000fU(%[O\u001dK}EIG\rCDN@U\u0013\u0016$\\HE\u001b/zO\f_\u001eL;^\r\u0003w";
      g[75] = "{\nC^E^\u007f\u0007\u001d\u0006}\u0007+\u001bB\\\u00115xX\u001f\u0000Gb}\u0016\u001b\u0002@^9\u000bZD}";
      g[76] = "l\u0002pz'\u0001l@o`J\rq7lz+\u0010gy<!%\u0010eGw`/\u001e\n@hy5TnGpb5l";
      g[77] = "\"@OL<\u001d~\u0019]HU\u0007)\u0019R?1\u001a-\f>@h\u00128\u001f\u0000\u000b)\u00186p";
      g[78] = "JG^\u00114*L\u0013P\u001dY>\u001d[%\u001e)fhO$\u0013e\nr%\u0002*\u0003\u0000_<\u001d,\u0007kl\u0011\n, ;o86W`5w-^\u0005\u0010\u0006z\t.\u001e\u0002`K</.)\u0011k%\u000e\u000b4*rLRQ\u0002 X45\u0003\u001f#L4\u0006\u0004\u001a\t\u000fN \u0000ggN3\u0017\b3+\b\u000f*#)em\u0015\u0005ob*\bNRS&7I\bo";
      g[79] = "Dbp4B~\u00143fjy%\u0019u}i\u0015\u0017I7 7y\"\u0004vc1\u0006z\u000e8~\u000eG*Hitm\u0006;I5\u001d";
      g[80] = "$\u0001Zo#^tPL1\u0018\u0005y\u0016W2t7*S\ro\u0018\u000e*[P9d\u000b-R\tUt\u0018fZG5a\\n\u00007kr\\t\u0003T*c](j";
      g[81] = "95X\u0001|K>%QR\u0010M%#Z'qU9\u0019R!wT(!Xm*R?7J\u001coS&*5\u0006`C&|U\u0014hS.E";
      g[82] = ")\u001d-?`I\u007fCjNp\\(^8/}@N\u001bhwfWp[>(%;wG41#_p_/1\u001b";
      g[83] = ")\u001d\u0003\u000fY\u001c<Y\u000bU)\u0019(\u0019\u0011XE+~\\L\u0000\u0012|9\u000b\u0016OB\u0006\"_\u0011\u0007)E \u0000\u000e\u0007MB8\u001b\u000e?";
      g[84] = "%0^\\4~!=\u0000\u0004\f'u!_^`\u0015%a\u0003\u0006\fyid\u0006\u00040=t%@9`:jmOYu~b7?\u0007f~x4\\Fw\u007f$]";
      g[85] = "2F\u0002\u0015V\u00180W\u0016\u0001'\u0003cA\u0012\u001bK17\rMM\u0017fgA\u0017\u001fV\u00034@\u001f\u0002'";
      g[86] = "B1<\u001d_B\b3+\u0019-\u001f\u001e67EA-Npg\u001b\u0011z\u001d0-\u0013\u0011\u0006\u001avo@-";
      g[87] = "cs3n\u0013y3\"%0(\">d>3D\u0010h&bi\u0016Gb%1(Gy)d;&(y9$>=K8(%bT";
      g[88] = "2\u0016G6_a0\u0007S\".zc\u0011W8BH5T\nc\u001e\u001f3\u0000V:\u0016#7\r\bb.";
      g[89] = "\u0012YqK0\u0000N\u0000cOY\u001a\u0019\u0000l<>\u0007\u0010\u0004i\u0010YY\u0011\f\u007fN=^\t\u0017\u007fv";
      g[90] = "F&ue\b?\u001b(h4s5F6v9\u001f\u0007\u0016t(aHPH0{;\b:I*(9s";
      g[91] = "?\u000fvX\u0002ko^`\u000690#HP+c7a\u001cw=X9q a?|\u001ah!g\u000bW81\u000bQ]\b6c\ti=R,6\u0014%\u0012S<t_v\u0012f7L6v<H\u00114?!\u001au\u0017a\nc]i\u0017I\\[)hlK#t?x\u00125(b0E56\u0002\u007f\u0000d\u0012h\u000f'$p9i\u0007&b\u0005.\u007f\rj\u001c\u0007?k\u0019\u001bYHl6Y'\u001dU-pd%\b\u00055f\u0007d\u0019\u0004i\u000f";
      g[92] = "it\n\u001c*\u001a5-\u0018\u0018C\u0000b-\u0017m$\u0007e \u0016!(\ne BA:\u0002u({";
      g[93] = "oyvG/\"%{aC]\u007f3~}\u001f1Ma>%Id\u001aa2eG!w:> E]#;gb@9$#|bx";
      g[94] = "h\b\u007f\"\u0000,uP\"~<(j\u0017'uP\u001a8R{-\u0001MeZxbW|<T!b<";
      g[95] = "\u000fec>U\u0000_4u`n[Rrnc\u0002i\u0006>15_>Vrkg\u001f[\u0005sczn\u0000U2nm\rAD32\u0004";
      g[96] = "UYLT1\u0005RC\u001d\\QZ^[-\u000b \u0006\u0006\u0000\u0011O=G@=\u0016Ah\u0006\u0002\u0001R\\)@?\u0006\\\th\u0002\u0003BAH.?";
      g[97] = "y=\u0013`\u0016\u000b%d\u0001d\u007f\u0011rd\u000e\u0000#%\u001fi]/\u0016\u001bu5R&\u0014k";
      g[98] = "l\u0011~U.Ho\u0004zV\u0010Ja\u0006c\u000b|x3C?U//c\u001cz\fv\u0014w\u0018:Q\u0010NmF3\u0017)U0\u000bglr\u001e3\nh]+\u0010j\n\u0003\u000e`PrE|Vj\u001eoz";
      g[99] = "!~>VA\r%s`\u000eyTqo?T\u0015f\"*c\u0002G1'bf\nD\rc\u007f'Ly\u000fv/?Z\u001aNg.c3";
      g[100] = "G\u0000\u001e(=QE\u0011\n<LJ\u0016\u0007\u000e& xECVzL\u0014\nBW|pP\u0017\u0003\u0011A";
      g[101] = "S}\u0012\u001apiU3\f\u001a\u0001gU>\r\u0013mU\u0005|UD8\u0002\u00033TM<>G.\u0015\u000b\u0001";
      g[102] = "LA\u00051\u001a-NP\u0011%k6\u001dF\u0015?\u0007\u0004J\u0001NaTS\u001bJ\u001f<R3\tB\u000f4k";
      g[103] = "}D<Wou`\u001ca\u000bSq\u007f[d\u0000?C-\u001e8Xi\u0014v\u0018v\u000e#~*\u0017\u007f\fS-wB{_7*oY{gm~.Gm\u0004,o/\u001b\u0004";
      g[104] = ")Ed\u0016\u001dW-H:N%\u000eyTe\u0014I<)\u0014>B%Pe\u0011<N\u0019\u0014xPzs";
      g[105] = "o\u0006_O!\u0012m\u0017K[P\t>\u0001OA<;iF\u0014\u001f`l8\rEBi\f*\u0005UJP";
      g[106] = "\u0018\u001f/Y#'HN9\u0007\u0018|E\b\"\u0004tN\u0015K{R\u0018tD\u0017y\u0018w)J\n(c&s\u0014\u0014+\u0000gb\u0015HB";
      g[107] = "\u0001J-\"\u007f:Q\u001b;|Da\\] \u007f(S\f\u0011\u007f(Di]B{c+4S_*\u0018zn\rA){;\u007f\f\u001d@";
      g[108] = "\u0019Lk\u0004f6\u001b]\u007f\u0010\u0017-HK{\n{\u001f\u001b\u000f'R\u0017$]E+\u001dw1\u0019Mqm";
      g[109] = "CnUn\u0000\u000e\u001f7Gji\u0014H7H\u0012\u000f\u0012%eUjPS\u0019!H+\u0016n";
      g[110] = "m\u0014uVk00\u001ah\u0007\u0010:m\u0004v\n|\b=F*R\u0010;d\u0015*\u001c)eb\u001a-m.5<\u0018\u007f\u000eo$=D\u0016";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "mio_side_player";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Dimension";
   }
}
