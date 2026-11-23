package me.mioclient;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BlocksAttacksComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.DamageUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageSources;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.explosion.Explosion;

public final class MioType1623 implements MioContract1416 {
   private static final AutoCrystalModule m$$ZKwtuJf4w0hXEcIqwbxi1dtXoRTeyr6NXkgFzO8Ey2KFPSm5vkbzKaTAVWyneuILGtqmnHC7qzOyLZ1G335F7SQKBEYssFmqy = (AutoCrystalModule)MioClient.m$$ErnL4quso3T2V1yLYRA2ozaSMV94fGTkn2XYJT0nwq9SwtPLC8VV17noJpc5w461FmxXV81OGaHnyZ1EIBhMtcJ53sGHs6aob
      .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(AutoCrystalModule.class);
   public static boolean m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g;
   private static int protectionSeed = -587498;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType1623() {
   }

   public static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3d var0, LivingEntity var1) {
      LivingEntity var2 = var1;
      Box var5 = ((Entity)var2).getBoundingBox();
      LivingEntity var4 = var1;
      Vec3d var3 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4, var5);
   }

   public static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Vec3d var0, LivingEntity var1, Box var2
   ) {
      long var3 = b(11143, 923513932409823944L);
      double var10003 = Double.longBitsToDouble(var3);
      List var10005 = Collections.emptyList();
      Object var12 = null;
      List var11 = var10005;
      boolean var10 = true;
      double var8 = var10003;
      Box var7 = var2;
      LivingEntity var6 = var1;
      Vec3d var5 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var5, var6, var7, var8, var10, var11, (BlockPos)var12
      );
   }

   public static float m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Vec3d var0, LivingEntity var1) {
      LivingEntity var2 = var1;
      Box var5 = ((Entity)var2).getBoundingBox();
      LivingEntity var4 = var1;
      Vec3d var3 = var0;
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var4, var5);
   }

   public static float m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      Vec3d var0, LivingEntity var1, Box var2
   ) {
      long var3 = b(10187, 8108926289578258061L);
      double var10003 = Double.longBitsToDouble(var3);
      List var10005 = Collections.emptyList();
      Object var12 = null;
      List var11 = var10005;
      boolean var10 = true;
      double var8 = var10003;
      Box var7 = var2;
      LivingEntity var6 = var1;
      Vec3d var5 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var5, var6, var7, var8, var10, var11, (BlockPos)var12
      );
   }

   public static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Vec3d var0, LivingEntity var1, Box var2, double var3, boolean var5, BlockPos var6, BlockPos var7
   ) {
      BlockPos var8 = var6;
      List var10005 = Collections.singletonList(var8);
      BlockPos var16 = var7;
      List var15 = var10005;
      boolean var14 = var5;
      double var12 = var3;
      Box var11 = var2;
      LivingEntity var10 = var1;
      Vec3d var9 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var9, var10, var11, var12, var14, var15, var16
      );
   }

   public static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Vec3d var0, LivingEntity var1, Box var2, double var3, boolean var5, Collection var6, BlockPos var7
   ) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player == var1) {
         ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((PlayerEntity)var17).isCreative()) {
            return 0.0F;
         }
      }

      double var22 = var2.maxX;
      double var20 = var2.minX;
      double var18 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      double var10002 = MathHelper.lerp(var18, var20, var22);
      double var28 = var2.maxZ;
      double var26 = var2.minZ;
      double var24 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      Vec3d var8 = new Vec3d(var10002, var2.minY, MathHelper.lerp(var24, var26, var28));
      long var30 = b(29010, 2963390787353851930L);
      double var9 = var3 * Double.longBitsToDouble(var30);
      Vec3d var33 = var0;
      Vec3d var32 = var8;
      double var11 = var32.distanceTo(var33) / var9;
      long var34 = b(19631, 5849685481232238062L);
      if (var11 > Double.longBitsToDouble(var34)) {
         return 0.0F;
      }

      boolean var41 = var5;
      BlockPos var40 = var7;
      Collection var39 = var6;
      Box var38 = var2;
      LivingEntity var37 = var1;
      Vec3d var36 = var0;
      float var13 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var36, (Entity)var37, var38, var39, var40, var41
      );
      long var42 = b(17426, 1057864399469120857L);
      double var14 = (Double.longBitsToDouble(var42) - var11) * var13;
      double var10000 = var14 * var14 + var14;
      long var44 = b(26088, 8739095791726734502L);
      var10000 /= Double.longBitsToDouble(var44);
      long var46 = b(5360, 9052056488421907893L);
      var10000 = var10000 * Double.longBitsToDouble(var46) * var9;
      long var48 = b(17426, 1057864399469120857L);
      float var16 = (float)(var10000 + Double.longBitsToDouble(var48));
      int var51 = ((-628478963 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-628478963 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
         ^ protectionSeed >>> 8;
      float var50 = var16;
      var16 = m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var50, var51);
      float var53 = var16;
      LivingEntity var52 = var1;
      var16 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var52, var53);
      float var56 = var16;
      Vec3d var55 = var0;
      LivingEntity var54 = var1;
      var16 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var54, var55, var56);
      float var58 = 0.0F;
      float var57 = var16;
      return Math.max(var57, var58);
   }

   public static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Vec3d var0, Entity var1, Collection var2, boolean var3
   ) {
      Entity var4 = var1;
      Box var10002 = var4.getBoundingBox();
      boolean var10 = var3;
      Object var9 = null;
      Collection var8 = var2;
      Box var7 = var10002;
      Entity var6 = var1;
      Vec3d var5 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6, var7, var8, (BlockPos)var9, var10);
   }

   public static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Vec3d var0, Entity var1, Box var2, Collection var3, BlockPos var4, boolean var5
   ) {
      Vec3d var6 = new Vec3d(0.0, 0.0, 0.0);
      long var32 = b(17426, 1057864399469120857L);
      double var10000 = Double.longBitsToDouble(var32);
      double var10001 = var2.maxX - var2.minX;
      long var34 = b(26088, 8739095791726734502L);
      var10001 *= Double.longBitsToDouble(var34);
      long var36 = b(17426, 1057864399469120857L);
      double var7 = var10000 / (var10001 + Double.longBitsToDouble(var36));
      long var38 = b(17426, 1057864399469120857L);
      var10000 = Double.longBitsToDouble(var38);
      var10001 = var2.maxY - var2.minY;
      long var40 = b(26088, 8739095791726734502L);
      var10001 *= Double.longBitsToDouble(var40);
      long var42 = b(17426, 1057864399469120857L);
      double var9 = var10000 / (var10001 + Double.longBitsToDouble(var42));
      long var44 = b(17426, 1057864399469120857L);
      var10000 = Double.longBitsToDouble(var44);
      var10001 = var2.maxZ - var2.minZ;
      long var46 = b(26088, 8739095791726734502L);
      var10001 *= Double.longBitsToDouble(var46);
      long var48 = b(17426, 1057864399469120857L);
      double var11 = var10000 / (var10001 + Double.longBitsToDouble(var48));
      long var50 = b(17426, 1057864399469120857L);
      var10000 = Double.longBitsToDouble(var50);
      long var52 = b(17426, 1057864399469120857L);
      double var54 = Double.longBitsToDouble(var52) / var7;
      var10000 -= Math.floor(var54) * var7;
      long var56 = b(26088, 8739095791726734502L);
      double var13 = var10000 / Double.longBitsToDouble(var56);
      long var58 = b(17426, 1057864399469120857L);
      var10000 = Double.longBitsToDouble(var58);
      long var60 = b(17426, 1057864399469120857L);
      double var62 = Double.longBitsToDouble(var60) / var11;
      var10000 -= Math.floor(var62) * var11;
      long var64 = b(26088, 8739095791726734502L);
      double var15 = var10000 / Double.longBitsToDouble(var64);
      if (!(var7 < 0.0) && !(var9 < 0.0) && !(var11 < 0.0)) {
         MioType0462.MioType0463 var112 = new MioType0462.MioType0463(var6, var0);
         Entity var67 = var1;
         MioType0462.MioType0463 var66 = var112;
         MioType0462.MioType0463 var113 = var66.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(var67);
         MioContract1705[] var119 = new MioContract1705[(1036189609 ^ protectionSeed) >>> (protectionSeed & 31)
            | (1036189609 ^ protectionSeed) << 32 - (protectionSeed & 31)];
         Collection var68 = var3;
         var119[0] = MioContract1705.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var68);
         BlockPos var69 = var4;
         var119[1] = MioContract1705.m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(var69);
         var119[(~((63913 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (15808 ^ protectionSeed >>> 16 & 65535) & 65535] = var5
            ? MioContract1705.m$$sUygfxU6heD0hWtTqy4RcvAegrQUK8jrSydYpb8ZMxhfYYV4Ng9VHnSc6awhojk8nAd9DZS56NK47pe7rsbUoSwa1BAqt4Hgl
            : MioContract1705.m$$z7phd4Gw0n99y51wn3uLvPPXZpuvYlDRbmXKRIMFWIboC4kGfiOrCt6VKWGH9ChvHluOO4XjXkb2BV7uFJ5SN1IlsxdijRBWQ;
         MioContract1705[] var71 = var119;
         MioType0462.MioType0463 var70 = var113;
         MioType0462.MioType0463 var72 = var70.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var71);
         MioType0462 var17 = var72.m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR();
         int var18 = 0;
         int var19 = 0;
         double var20 = 0.0;

         while (true) {
            long var73 = b(17426, 1057864399469120857L);
            if (!(var20 <= Double.longBitsToDouble(var73))) {
               return (float)var18 / var19;
            }

            double var22 = 0.0;

            while (true) {
               long var75 = b(17426, 1057864399469120857L);
               if (!(var22 <= Double.longBitsToDouble(var75))) {
                  var20 += var7;
                  break;
               }

               double var24 = 0.0;

               while (true) {
                  long var77 = b(17426, 1057864399469120857L);
                  if (!(var24 <= Double.longBitsToDouble(var77))) {
                     var22 += var9;
                     break;
                  }

                  double var83 = var2.maxX;
                  double var81 = var2.minX;
                  double var79 = var20;
                  double var26 = MathHelper.lerp(var79, var81, var83);
                  double var89 = var2.maxY;
                  double var87 = var2.minY;
                  double var85 = var22;
                  double var28 = MathHelper.lerp(var85, var87, var89);
                  double var95 = var2.maxZ;
                  double var93 = var2.minZ;
                  double var91 = var24;
                  double var30 = MathHelper.lerp(var91, var93, var95);
                  var10001 = var26 + var13;
                  double var102 = var30 + var15;
                  double var100 = var28;
                  double var98 = var10001;
                  Vec3d var97 = var6;
                  MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var97, var98, var100, var102);
                  MioType0462 var104 = var17;
                  BlockHitResult var105 = MioType0744.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var104
                  );
                  if (var105.getType() == Type.MISS || m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g) {
                     var18++;
                  }

                  var19++;
                  var24 += var11;
               }
            }
         }
      } else {
         return 0.0F;
      }
   }

   public static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(LivingEntity var0, float var1) {
      boolean var10000;
      label57: {
         AutoCrystalModule var10 = m$$ZKwtuJf4w0hXEcIqwbxi1dtXoRTeyr6NXkgFzO8Ey2KFPSm5vkbzKaTAVWyneuILGtqmnHC7qzOyLZ1G335F7SQKBEYssFmqy;
         if (var10.isToggled()) {
            MioType0042 var11 = m$$ZKwtuJf4w0hXEcIqwbxi1dtXoRTeyr6NXkgFzO8Ey2KFPSm5vkbzKaTAVWyneuILGtqmnHC7qzOyLZ1G335F7SQKBEYssFmqy.m$$G5w5LwtDbcDwJk6rNqz6dim5XSkjGKsWVB2vNjvKumI9R72PKoX3iIPoFQwe8RuHhzPreGLHio5vgGYr34M620h6QnuCTkUc9;
            Boolean var12 = (Boolean)var11.getValue();
            if (var12) {
               var10000 = true;
               break label57;
            }
         }

         var10000 = false;
      }

      boolean var2 = var10000;
      ClientWorld var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      DamageSources var61 = ((World)var13).getDamageSources();
      Object var15 = null;
      DamageSources var14 = var61;
      DamageSource var3 = var14.explosion((Explosion)var15);
      LivingEntity var16 = var0;
      float var10003 = var16.getArmor();
      RegistryEntry var18 = EntityAttributes.ARMOR_TOUGHNESS;
      LivingEntity var17 = var0;
      float var23 = (float)var17.getAttributeValue(var18);
      float var22 = var10003;
      DamageSource var21 = var3;
      float var20 = var1;
      LivingEntity var19 = var0;
      var1 = DamageUtil.getDamageLeft(var19, var20, var21, var22, var23);
      RegistryEntry var25 = StatusEffects.RESISTANCE;
      LivingEntity var24 = var0;
      if (var24.hasStatusEffect(var25) || var2) {
         RegistryEntry var27 = StatusEffects.RESISTANCE;
         LivingEntity var26 = var0;
         StatusEffectInstance var4 = var26.getStatusEffect(var27);
         int var28 = (~(-1065401878 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535);
         float var5 = Float.intBitsToFloat(var28);
         if (var4 != null) {
            StatusEffectInstance var29 = var4;
            var5 = var29.getAmplifier();
         }

         int var30 = ((int)(b(2247, 5901680849899110787L) - (protectionSeed & 65535)) & 65535) << 16
            | (int)((protectionSeed >>> 16 & 65535) - b(14747, 2354330156419150038L)) & 65535;
         float var10001 = Float.intBitsToFloat(var30);
         int var31 = (150 ^ protectionSeed & 0xFF) << 24
            | (121 ^ protectionSeed >>> 8 & 0xFF) << 16
            | (194 ^ protectionSeed >>> 16 & 0xFF) << 8
            | 61 ^ protectionSeed >>> 24 & 0xFF;
         float var10002 = var5 + Float.intBitsToFloat(var31);
         int var32 = ((int)(b(7789, 13900595060266798L) - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
            | (int)(b(8549, 3166054813494831148L) - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535;
         float var62 = var1 * (var10001 - var10002 * Float.intBitsToFloat(var32));
         int var33 = (31754 ^ protectionSeed >>> 16 & 65535) << 16 | 63913 - (protectionSeed & 65535) & 65535;
         var1 = var62 / Float.intBitsToFloat(var33);
      }

      int var59 = 0;
      if (var0 instanceof PlayerEntity var60) {
         int var6 = 1;
         PlayerEntity var34 = var60;
         List var35 = MioType1238.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var34);
         Iterator var7 = var35.iterator();

         while (true) {
            Iterator var36 = var7;
            if (!var36.hasNext()) {
               if (var2) {
                  float var63 = var6;
                  int var53 = 2101589392 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed;
                  float var64 = var63 / Float.intBitsToFloat(var53);
                  int var54 = (~(-1101053462 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535);
                  var59 = (int)(var64 * Float.intBitsToFloat(var54));
               }
               break;
            }

            Iterator var37 = var7;
            ItemStack var8 = (ItemStack)var37.next();
            ItemStack var38 = var8;
            if (!var38.isEmpty()) {
               TagKey var40 = ItemTags.HEAD_ARMOR;
               ItemStack var39 = var8;
               if (var39.isIn(var40)) {
                  var6--;
               }

               int var42 = (30908 ^ protectionSeed >>> 16 & 65535) << 16 | 50455 - (protectionSeed & 65535) & 65535;
               ItemStack var41 = var8;
               Map var9 = MioType1060.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var41, var42);
               RegistryKey var67 = Enchantments.BLAST_PROTECTION;
               byte var43 = 0;
               Integer var46 = Integer.valueOf(var43);
               RegistryKey var45 = var67;
               Map var44 = var9;
               Integer var47 = ((java.lang.Integer) (java.lang.Object) (var44.getOrDefault(var45, var46)));
               int var65 = var47 * ((50285 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535));
               RegistryKey var69 = Enchantments.PROTECTION;
               byte var48 = 0;
               Integer var51 = Integer.valueOf(var48);
               RegistryKey var50 = var69;
               Map var49 = var9;
               Integer var52 = ((java.lang.Integer) (java.lang.Object) (var49.getOrDefault(var50, var51)));
               var59 += var65 + var52;
               var6++;
            }
         }
      }

      if (var59 > ((15810 ^ protectionSeed >>> 16 & 65535) << 16 | 63933 - (protectionSeed & 65535) & 65535)) {
         var59 = ((int)(b(12362, 7842893992430860557L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
            | (int)(b(30480, 120530886923664986L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535;
      }

      int var55 = ((int)(b(27946, 3919544515721831526L) - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
         | (int)(b(19537, 2552998949454185747L) - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535;
      float var66 = Float.intBitsToFloat(var55);
      float var68 = var59;
      int var56 = ((1360732432 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (1360732432 ^ protectionSeed ^ protectionSeed << 1) << 29)
         ^ protectionSeed
         ^ protectionSeed >>> 1;
      var1 *= var66 - var68 / Float.intBitsToFloat(var56);
      return var1 < 0.0F ? 0.0F : var1;
   }

   private static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      LivingEntity var0, Vec3d var1, float var2
   ) {
      LivingEntity var9 = var0;
      if (!var9.isUsingItem()) {
         return var2;
      }

      LivingEntity var10 = var0;
      ItemStack var10000 = var10.getActiveItem();
      ComponentType var12 = DataComponentTypes.BLOCKS_ATTACKS;
      ItemStack var11 = var10000;
      BlocksAttacksComponent var3 = (BlocksAttacksComponent)((ComponentHolder)var11).get(var12);
      if (var3 == null) {
         return var2;
      }

      ClientWorld var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      DamageSources var34 = ((World)var13).getDamageSources();
      Object var15 = null;
      DamageSources var14 = var34;
      DamageSource var4 = var14.explosion((Explosion)var15);
      LivingEntity var16 = var0;
      float var19 = var16.getHeadYaw();
      float var18 = 0.0F;
      LivingEntity var17 = var0;
      Vec3d var5 = ((Entity)var17).getRotationVector(var18, var19);
      LivingEntity var20 = var0;
      Vec3d var22 = ((Entity)var20).getEntityPos();
      Vec3d var21 = var1;
      Vec3d var6 = var21.subtract(var22);
      Vec3d var23 = new Vec3d(var6.x, 0.0, var6.z);
      var6 = var23.normalize();
      Vec3d var25 = var5;
      Vec3d var24 = var6;
      double var26 = var24.dotProduct(var25);
      double var7 = Math.acos(var26);
      double var31 = var7;
      float var30 = var2;
      DamageSource var29 = var4;
      BlocksAttacksComponent var28 = var3;
      return var28.getDamageReductionAmount(var29, var30, var31);
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static float m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(float f, int n) {
        net.minecraft.client.world.ClientWorld clientWorld = MioType1623.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
        net.minecraft.world.Difficulty difficulty = ((net.minecraft.world.WorldAccess)clientWorld).getDifficulty();
        return switch (me.mioclient.MioTypeEnumSwitches15.m$$PXHNFU9m1zGkMHgkif7iIj4D0mbPL9nllmYs468HMoQWqyrfe3KJ4yxsQXKld3krZTHPdQwOHuJpl6fdnSZxTZKI3hhzAqG6e[((Enum)difficulty).ordinal()]) {
            case 1 -> 0.0f;
            case 2 -> {
                int var4_4 = 1862012101;
                int var5_5 = 1862012101;
                int var6_6 = ((Integer.reverseBytes(var4_4) ^ n - 37) + 43 << 16 | (Integer.reverseBytes(var5_5) ^ n - 37) + 43 >>> 16) ^ protectionSeed + 41;
                int var7_7 = Integer.reverse(var6_6) - 37;
                int var8_8 = (((0xCF806251 ^ n + 7) + 17 >>> 17 | (0xCF806251 ^ n + 7) + 17 << 15) ^ protectionSeed) - 7;
                float var10_9 = f;
                float var9_10 = f / Float.intBitsToFloat(var7_7) + Float.intBitsToFloat(var8_8);
                yield Math.min(var9_10, var10_9);
            }
            case 3 -> {
                int var11_11 = (0x86B9BF01 ^ n >>> 4) - (~protectionSeed << 2) ^ protectionSeed & n;
                int var12_12 = ((((0x1F4AF52E ^ protectionSeed + n) >>> 7 | (0x1F4AF52E ^ protectionSeed + n) << 25) ^ n) >>> 3 | (((0x1F4AF52E ^ protectionSeed + n) >>> 7 | (0x1F4AF52E ^ protectionSeed + n) << 25) ^ n) << 29) ^ protectionSeed;
                yield f * Float.intBitsToFloat(var11_11) / Float.intBitsToFloat(var12_12);
            }
            default -> f;
        };
    }

   public static int m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(ItemStack var0, int var1) {
      int var10000 = 15702;
      ItemStack var4 = var0;
      float var10001 = var4.getMaxDamage();
      ItemStack var5 = var0;
      var10001 -= var5.getDamage();
      ItemStack var6 = var0;
      float var2 = var10001 / var6.getMaxDamage();
      int var7 = (198898690 ^ var1 >>> 4) - (~protectionSeed << 2) ^ protectionSeed & var1;
      float var3 = Float.intBitsToFloat(var7) - var2;
      var10000 = (
            (((-1017089251 ^ protectionSeed + var1) >>> 7 | (-1017089251 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-1017089251 ^ protectionSeed + var1) >>> 7 | (-1017089251 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      int var8 = (((1136032916 ^ protectionSeed << 4) + var1 >>> 5 | (1136032916 ^ protectionSeed << 4) + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      double var9 = var3 * Float.intBitsToFloat(var8);
      var10000 -= (int)Math.ceil(var9);
      int var13 = (((-1151682632 ^ protectionSeed << 1) + var1 >>> 15 | (-1151682632 ^ protectionSeed << 1) + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      byte var12 = 1;
      int var11 = var10000;
      return MathHelper.clamp(var11, var12, var13);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 18757) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   private static void a() {
      g[0] = "s\"oHB]m*u\u0007/Gu/|J\u0018Av-j";
      g[1] = "P7j\n3\u000bN?pEQ\u0017I\"";
      g[2] = "H\u0012\\jF3F\u001b\u001bbA(\u000b\u001aV#Z;\u0013\u001f\u0005PL\u000f\u001d\u001c\u00175c\u0004c;(Cy3@\u000293H\u0010VF&cY\u0014p\u000e;VV\u0016q\u001a\u0004]X-I0\u001aH\\6K\u0012<iH6_\r6jA\u0014c;6]i(\u00141\u0004vG*}>\u0019jC\bL\u001c?By\u001eL/ 7DeoG5lf";
      g[3] = ">$Y\u001bzU>$NGvZ$oNYvO#\u001e\u001f\u0001$";
      g[4] = "~1DB@[~1S\u001eLTdzS\u0000LAc\u000b\u0001_\u001d\u000b";
      g[5] = "/2`r@\u0006/2w.L\t5yw0L\u001c2\b&o\u0015";
      g[6] = double.class;
      h[6] = "java/lang/Double";
      g[7] = boolean.class;
      h[7] = "java/lang/Boolean";
      g[8] = "h\u0016$p|Rv\u001e>?\u0011Hn\u001b7r&Nm\u0019";
      g[9] = "OYa\u0011O*OYvMC%U\u0012vSC0Rc'\f\u0011{";
      g[10] = float.class;
      h[10] = "java/lang/Float";
      g[11] = "ds)$\u0018$o|8kr'{p3 ";
      g[12] = long.class;
      h[12] = "java/lang/Long";
      g[13] = "6UE\u0001\u0010E6UR]\u001cJ,\u001eRC\u001c_+o\u0000\u001dD\u001b";
      g[14] = "\u000f\u0012f/3\u0000\u0004\u001dw`[\u0000\n\u0012d";
      g[15] = int.class;
      h[15] = "java/lang/Integer";
      g[16] = "Ycuo|DRld \u001fIGj";
      g[17] = "\u0017/iB$n\u0017/~\u001e(a\rd~\u0000(t\n\u0015,[p>";
      g[18] = "u\u001b\u0013\u0003|`u\u001b\u0004_pooP\u0004Apzh!T\u0018\";";
      g[19] = "H8|_$\u001cF1;W#\u0007\u000b0v\u0016\b0R\u00187^\u0006Ej0\u0017\u0001!4J9\u0003T\u0003K\u0013\u001a6Y4\"Wj%Fx\u001dG.:d\u00046k;4u\u000f<gj'X\u000f<}\u00195X, V<\u0006u\f$`*;\n\u0000:t?9s\u0007D\u0017::d{*Q\r\u0018^*\u0015\u0011\be\u007f\u0001\u0016qd\u0017\u007f\f";
      g[20] = "=@F9\u001e06OWvy2#DW=B";
      g[21] = "]+S\u0015zpC#IZ\u001dqR8D\u0000;w";
      g[22] = "LJ&,\u0007iGE7cfgLN39";
      g[23] = "\u001b1]\u0010@e\u001b1JLLj\u0001zJRL\u007f\u0006\u000b\u001f\u0006\u0015<";
      g[24] = "k\b\u0001BQ\u0012k\b\u0016\u001e]\u001dqC\u0016\u0000]\bv2D^\u0005H";
      g[25] = "x\u001dSD\fas\u0012B\u000b`b}\u0010@DL";
      g[26] = "XDV#n_XDA\u007fbPB\u000fAabEE~\u001a<3\u000f";
      g[27] = "s\u0006yK#\u0013s\u0006n\u0017/\u001ciMn\t/\tn<<\\|M";
      g[28] = ";-]\u001dP,;-JA\\#!fJ_\\6&\u0017\u0018\u0001\u0005w";
      g[29] = "*vY\u0001/0$\u007f\u001e\t(+i~SH\u0007\u000ft\"5*.=\u0015+9)v<)D\u000e\u0004(l2*\u0003 \u0011<\u000b\u007f\u0015>\"3r{<Z<\u0011)\u007f\u0013\u0014r\u000b\u0004|\u0015\u001esi\f|\u000f\b(4\u000f^9>(*\u007f&\u0006\u000b\fj$X@<so6@@&\u0005/\u007fR\u0018-\u0014,\u001fg\u001a/#kp\u007fO:\u001e";
      g[30] = "\u0014u\u0016,\u001fF\n}\fc|R\u000e";
      g[31] = "6\u0002x%\u0019/8\u000b?-\u001e4u\nrl\u0018:m\r,\rA&n\u0003\u0006\u0007!\u0012-\r\u00191(*i1f\u0003;\u000e\u001e(\u0011#710\u001d\u001b\u007fB-\u0011\u00028=@p\u0016!\u0015xE\u0013b=/{::bT!!)\u0014\f/\u0017y\u00024\u000b\u0004\u0013\u0018$\u0006\f%\u0003\nE\u0006-\u000be\u001d\u00045!5c\u00113p\u0013\u00175x\u0016";
      g[32] = "y_o,w$y_xp{+c\u0014xn{>de*4/z";
      g[33] = "\u0013L;;\t)\u0013L,g\u0005&\t\u0007,y\u00053\u000evy&\\";
      g[34] = "s;B\\lh}2\u0005Tks03H\u0015glD;?sWfG\u001b:UGeI\u000f:\u007fN^j*_\u0000l3.\u0006\nTh3L\u001d*\u0005_^O0\u001a\bluL<\u001eeQut\u00115srPJ)\u0019Er3uf&RA7Z\u001c*S1As\u0010YihQMm&RGW*\u0007\u0018iGW+\u0010\u0007~w";
      g[35] = "\u000fgdqZb\u000fgs-Vm\u0015,s3Vx\u0012]!m\u000f;";
      g[36] = "N\u0001\u0017m'`N\u0001\u00001+oTJ\u0000/+zS;U{|;";
      g[37] = "fn\u0014oHrhgSgOi%f\u001e&\u0011JEQNX\u0012|Na\u0003u\u0012$99Rimga{nLwr8NrEimylILRtrFvaHPQ{Qw{s3c\nq\u0015uOg\bS@H\u007f_|6`vDh^rg/QXbGyMBS\u0003DhVD3\fePefd]KE";
      g[38] = "\u000f\u000b}s\u0011>\u000f\u000bj/\u001d1\u0015@j1\u001d$\u001218oJ`";
      g[39] = "\u0002f<'\u0016\u0001\u0002f+{\u001a\u000e\u0018-+e\u001a\u001b\u001f\\q:HY";
      g[40] = "$Y\u0018u\u0015z$Y\u000f)\u0019u>\u0012\u000f7\u0019`9c]kO#}";
      g[41] = "e.,\u0019\u0012\u001bk'k\u0011\u0015\u0000&&&P<6}{v6\u001f%g\bC\u001c\u001d\u0019A\ft?\u0011\u0019P93\u0002\t\u0004=xz0\u000e??\rF\u0018),o<n#\u0003\u0015F1S=\f\u0019g8F\u0016\r\u001eM\nN\u0005!\u0019F\u001fs3\u000b\u001fzzu7\u000fA`:j2C\u0013@\rW2\u0019\u0019E\u000fD\r0\u0010g\u0007M'\u0014Peo& 3-k\u00117\u001a/\u001aa#i\u0015\u0013\u001d}\r[%\u00160z\u001fd@\u001e\u0001:\u000fA%\u000f0f;c\u0004\f5K,O\u0005H\u001d|>XD\u000eE\u007f(XM,\u0019E\b[>K'||w\u001d,\u0016m\u0004Q\r*,Y\u0019o:\u0018\u001fR8O\u001b*\u0000[-t\u0007LCF\tk9";
      g[42] = ":\u0015_\u0005\u001d*4\u001c\u0018\r\u001a1y\u001dUL3\u0007\"@\u0005*\u0010\u0014830\u0000\u0012(\u001e7\u0007#\u001e(\u000f\u0002@\u001e\u00065bC\t,\u0001\u000e`65\u0004&\u001d0\u0007\u001d?\f$\u0019\n !\u0003(8\u00035\n\u0002/\u00121=\u0019.(\u0019$\u0000/\u0004.%A\u0006+\u0000p?\u0001\u0019.L\"\u001f6$.\u0016(\u001a47\u0011?!8<>;\u001b";
      g[43] = "\u0019L\u001eB+\u001f\u0017EYJ,\u0004ZD\u0014\u000b\u0013@.E^z{5 \u001drv\u001a\u00077\\`v\b#\u0011z@G\u0013I\u001eKhF1\u0005\u0018NbL\u0001\u0017DBFVu'5J^\u001e\u0004F\u0016oxi.\u00159gIh%\b!JZn1\">_jn!\u0018\u0017yZ}*\u001d\u0015PX^\u000b'%~JY\f\u0003M`h|\r";
      g[44] = "YY)[/:YY>\u0007#5C\u0012>\u0019# DcnLtf";
      g[45] = ".fR!J,.fE}F#4-EcF63\\\u0014<\u001ea#oG|T\u001ar7\u0016";
      g[46] = "$_2\ni\u0006\u0016|<\u0003.\u000e\u0011gq\u0002cO\u0007Y\u0013$\u001d\u0002\u0006u.]\u000f\u0019H^g;\u001734y'(\";\u0011#\u0019\u0006>(>^\u001b\u001a\f\u001b\u0019X;\u001e\u001d_\fb\b'\n1\u000e\\+\r=\u0000)g(\u0019\u001f93#\u0011Z\u0003\u001d8z=--\n1i0\r\r#\u0006W*,3\u00028e\u0014&$>,p58>)\u000b(";
      g[47] = "}Dh)k-sM/!l6>Lb`z\b\\j\u001c-{$a\u0013\u000e65\u000f(u\u0016\u001cI(hf#\u0014lrVH?\u0007C\u000fTT\r4d\ttP\u001cpq3Gi\u000b\u001es\rdC</T6gW\u001e\u0016Nr^\u0014\u00022E+rc,%L8\u007fC\f\f{\u0006eb2-E4[h%\u0011Q!zv?\u0006v";
      g[48] = "12\nTr\u001a?;M\\u\u0001r:\u0000\u001dR,e\u001doKzC.\u0010\u0017MH\u0014\u000fnFav&?\u0015Bc| d\u0006rNW=\u001faPrI6+\u0000hI}D\r\u0006k\fU8\baksO\r9\u0007]\u0000];)euU- i\u0015\u0017sj4$$g\u007fq\u0013\n1Vpu\u0014\u0018\u001dIa.9\f\u0004Ptc";
      g[49] = void.class;
      h[49] = "java/lang/Void";
      g[50] = "WO*|}\u0005WO= q\nM\u0004=>q\u001fJuif&";
      g[51] = "jAzZrb}\u0007dR\u0010=a\u0000^Ut!j|iG\u007fb=\u001b~V|%\u0007";
      g[52] = "Q\u0016-4 +_Jf8\u001d)RVaJs,\u0002V'{y1BX\u001d";
      g[53] = "\f\u0011rC#\u0017\\Y+TM\u0003\u001a\u0005Ke\u001c\rd\u0014qy+\u0007VJ~E,\u001bxxN@\u0001\u001cjG+H0\\zbNY\u0001\u0000N@oZ\u0004-Yln\u001e,\u001aK{/Xt\u0019]{&z(#}xU\u001d\u0016\u001a\tTvz'\u000bqrf|\u001d?lLQN.4Mlp|1=XWl\u001ar |HR%w\u0018WFuX(\u0003D\u0019\u0017\u001a(\\QWj\u0014 \u001d\u000f)(@w\u0001HT&H6_6";
      g[54] = "\u0017g}`W\u0019G/$w9\r\u0001sDFh\u0003\u007fb~Z_\tM<qfX\u0015c\u000eAcu\u0012q1$kDRa\u0014Azu\u000eU6`yp#B\u001aa=X\u0014P\r {\u0000\u0017F\r)Y\\-f\u000eZ>b\u0014\u0012\"yYS\u0005j\u0004i_i1w:^mZ:V\u001a\u007f_E3C!c9\u0006.g>]\u0006\u0003\u0010Pgr`A\u0011\u0013<\u00187S\u0006H<|iV\u000bJ_#v\bVVgifYW-bi:@V\u001d0xvDh\u0013&ub\u0000\u000fI!a69ULndb^\u0001Td\u007f\u0006\u0006\r\u00178f{\b\u0005Vf\u0018";
      g[55] = "\u001f0\u0017\u000b^_\u001f#HZcCH1bP\u001fYr*fU\u0004KRMAJ\f\u001c\u0014*V[\u000f[.rM\u000b\u0004\\S|EJZ\"";
      g[56] = "?\u0001\u001b\u0001fj)\u0001L\u0007\u001chhI!%Mf\u0016X\u001b9zl$\u0006\u0014\u0005}p\n4$\u0000Pw\u0018\u000bA\ba7\b.$\u0019Pk<\f\u0005\u001aUF+ \u0004^}q97E\u0018%r/7L:yH\u000f4?]Gq{\u0018\u001c:v`\u0003>\f<LT\u001e\u0000;\u000e\u007f_? \u001a<`V*\u001b\u0006Z#K\u000e\u00048ec0\u007f\b\u0018\u0000dq:\u001f}\u001exk \u001f\u001a\bx<&e";
      g[57] = "SuKDSjOlVV\"U{k~gClPp\u0012l\u001f>ASpr\u001d^ftKMG?\u0002SHDS?fS\u0015Vk\\NM\u007f\u000b]^v^F]_c}-E\nljqt`Ln}f|rjz|`C\u001e|fb\u007f,MLPi\u0003PHkrAQ*~mbluT_\u000fbw__o6\u0012c]yQHR6Ct/_Yh\u0001)HHHkF\u0013";
      g[58] = "\u0000U\u001e\u001bO9_N\rD-!WW\u001f\u0013A\u0013\u0007\u001bEE-\u007fJ\u001aA\u000f\u00155ZK@t";
      g[59] = "\u001eqjx\u0015}\u0018g\u007fz%\"\u0018ga\u007fI\u0010H+?)\u0019G\u000f&l(\u001e>\u0018v9|%)\u0016&q\"\u0014#\u000bf\u007f\u0018";
      g[60] = "\bRF=\u0001oS]_=y1@\u0001x\u0017(?>\u0010B\u000b\u001f5\fNM7\u0018)\"|}25.0C\u0018:\u0004n f}+52\u0014D\\(0\u001f\u0003h]l\u0018(\u0011\u007f\u001c*@+\u0007\u007f\u0015\b\u001c\u0011'|fo\"(SPE\b\u00139+vU\u000e)\r6Hb<\u001a\u0006\u0017hC\u000e\u0005\u000f\u0002S_hF\u0012&LaW\u001c9\u001e\u0010^:\u0005iRP$nB,\\]\u001ei\u00069S-";
      g[61] = "\"uC_\u0010\\ hN\u000f/Fh X\"T\u0018\u0019QP,fQ\u000fsL\u0000\u001ff%sm2Uh;RM\u0006KDuAs;Uf#2\u0000]nF\u0019kS%\u0014x\u001cQL\u0006\u0010r qQ\u0010`[y<uXPj8wK\"dlxWI\u001da[*fT\u0000aa\u0000O}>MmupiRLQ\u0015V\u0001bDI/l\u0001XB_:n1\u000bTLz6V\u001cEO=\fR\u0013TQ-4R\fI^D";
      g[62] = "~D@R[=.\f\u0019E5)hPU\tl\fx8\u001eTS!5M\\Yl#\u0018\u0006Gkr=(>cwJ\u000f\u000f$guZ\u00115L}us\f\b\u0004G\rd\b|&\u001amD\u0016%\u0000hf\\v\u0015\u0005`o\u0004\u000e\u0018G\u0015P\r-!\u0000\u0019JO)~FiPr&\u0018\r\u0014R|\u0010\u0019EGOXp\b3^4\n)~\u001b[I\u0004!?E%]N#zFBJ_ =|\u001aQ\u000f+:\u0001\u0014YNuD";
      g[63] = "Y8`{\fSAi#p4\u0006^05\u0014\b\fN*0}WVJ#Q(U\u0010H08w\u000f\u0014AQ";
      g[64] = "4\u000e_%uv6\fW!\u001b\u007f?\u0019Z{wMbY\u0002#\u001bc/\u0014Y,'`*\n\u0004\u001c";
      g[65] = "E!6\u0013h~Be#\u001c\u0018%\u0000w4Jd#\u0006\u001a \u0013(:A~.Oc6|";
      g[66] = "\u00139z/OdL\"ip-|D;{'AN\u0017\u007f x-rC,{p\u0017tU9y@";
      g[67] = "\u0001Tq\"dx\u0016\u0017,s\u0003b\u0017\u0010q*oPDS+u9\u0007\u0018\u000f!s;f\u0006\u0001m*\u00038\u001fVv3~6\u0017\u0017(M?f\u0007\u0017p$`<\u0003\u001e\u0011rf=\u001d\u0012l|n|Cl";
      g[68] = "]9n\u001bnyF8g\u0010\u0016iH;[\u0003r{HGk\t+v\u001fva\u0014kx%";
      g[69] = "P!f\bA\u001c\u000f:uW#\u0004\u0007#g\u0000O6Tf>Z#\\\u000bn{\u0003D\b\u0013d`g";
      g[70] = "0\u0011CE\u000e&r\u0010\u0000\u001ed%g\u0015^\u001a\b\u00173Q\u0004Gdzr\u0014\u0006\u0017\u00028sW]}X!w\u0012_\u0014\u0007{s\u001b>";
      g[71] = "\u0014^R\u000bgV\u0015\u001eHbpC\u000e\u001eE&|]\nb\rYe\u0016\u0006X\n\u001dp\u0019v";
      g[72] = "/7\u0007)\u0017Q(i\u001e3n\t.p\u00032\u0002;z2_nPl\u007fm\u001e.\u000f\u0005 7\u001a'nP\"q\u00184\u0007\u000fxu\u0011UR\r>w\u0002<\rW:~ci\u000f\u00118m\n6U\u00151\f";
      g[73] = "r(\fX\u0012\u000bd([^h\t%`*N0,h0\u0016u\u0011\u000fF\f\u001b\\7\u000fi,\u000eXS\u00022\u0007 \u000024It&}R\bh-\n|'6@,[S\u000bU5)7P\b\u0014`\"Wa\u001a>0\u0002\u0012C\r#m\n$\u0004\u0018\nc\r(]\u0016*Lr\u0007D\u0007Sy\u0016\u0013f\u0012\rk|1~7!`=0<\u0014\u0006kt\f_T\u000fy-j";
      g[74] = "i.\u00108JU65\u0003g(M>,\u00110D\u007fmhLf(G14\u0015<TP<.IW\u0015Ib,\u00150AQh7q";
      g[75] = "kU\u0003\u0018h\u007f+\u000bX\u0012Qex\u0010[\u001e=W,S\u0004Ij\u0000k\u0003G\u0006>}.Q]\u0012Q";
      g[76] = "B\u001c/\u0014C\\MV?\u0007{\t\u0011K\u000e5*\u0007oZ4)\u001d\r]\u0004;\u0015\u001a\u0011s6\u000b\u00107\u0016a\tn\u0018\u0006Vq,\u000b\t7\nE\u000e*\n2'R\"+N\u001a\u0010@5j\bB\u0013V5c*\u001e)v6\u0010M \u0010\u0002\u001a3*\u0011\u0001z<#,+5g\u0002\u0014\u001e\u0018>F\"5,\u00077S\u0019)JD*w\u0006\u0017uF\u001d\u0001\u001elE\u0014\fM\u001aR\n\u0000\u0011\\_b\u0005J\u0001Og";
      g[77] = "\u0019\u007f\u000ft.~Fd\u001c+LfN}\u000e| T\u001e?U\"L<F;\te12NzW\u001bsf\u0019f\u0010f}nX8n!4~\u001bk\bc5=@\u0001";
      g[78] = "hr,ozAf.gcGEo9Z|7Y\u0006\u007f} ;Aa+e* %";
      g[79] = "xKuN[0{Nk\u0013kk{ZeK\u0002h\u0001_\u007fBU6fHnA\u0012\f";
      g[80] = "7\u0005\u0000\u007fZ\"!\u0005Wy  `MV@n5r\f:\u007f[\b1\u00024Gl>-\"\"@Q!\u00138\u0017KYu\u0002\u001bXpr\u0006\u0001$\u001c%@\u0001u^\u0014{\u0010.\t\u001f%!e'w:\ba\u0018.<Q\u0014pm$\u0000[\u0004A\u0010\t\u001eP\u0001e\u0010*6\u0010\u001frx&5>*+d=\u0013P/dE~\u001d]\u000b\u001b\u0011/\"\u0004\u0005\u007fO*/\u0006f`D#(\u001b\u0001vDt.a";
      g[81] = "\u0004\"X\u001e\u0016A\u0018d[L-\u0014\u001baTAA&H-\u0004\u0019\u001dqK|\u0005ZI\u0016\u001fd\u000fA-";
      g[82] = "\n],\b2MHG/\u000f_NRG)>>VN}!88W_E+toNWK8\n/\u001bIFFH>WN@/\u0017dSG!";
      g[83] = "W*2Z\u001dtQ<'X-+Q<9]A\u0019\u0007yd\u0005\u0016NDy&\u0007W0U*+T-s]q%^J'E{>:";
      g[84] = "*z)Hu\\ua:\u0017\u0017D}x(@{v-;y\u001e\u0017\u001eu>/Yj\u0010}\u007fq'";
      g[85] = "A{YLje\u0003z\u001a\u0017\u0000f\u0016\u007fD\u0013lTB;\u001eJ\u00009\u0003~\u001c\u001ef{\u0002=Gt<b\u0006xE\u001dc8\u0002q$";
      g[86] = "H6M\u0001Y8@wLT99\u0014c!/h7jr\u001b3_=X,\u0014\u000fX!v\u001e$\nu&d!A\u0002Dft\u0004$\u0013u:@&\u0005\u0010p\u0017W\n\u0004TX E\u001dE\u0012\u0000#S\u001dL0\\\u0019s\u001e?Wb \u00072\u001c0S1\u007f\u0014\f6i\u0005b*;\u0004Z\u000eC\n\u001a6E\u0007V1\u0006P\u0006\u001ar.8o\u0003$Ew\u0017\tA%\u0006,}SX!C.\u0014\f\u0002%JOA\u000eD'Y&\u001eT@.8s\u001c\u0012B=Q,F\u0016K\\Iv\u0003\u0004K8Zr\u0014\u00169";
      g[87] = "A(=\u001e'\bVn#\u0016EHEq:\u0015\u0002X,|<\u0017{\fKk-\u0014<6A(=\u001e'\bVn#\u0016E";
      g[88] = "R_K{\"g\rDX$@\u007f\u0005]Js,MW\u001a\u0013$q\u001aRYW,*|\u0010X\u0014w@";
      g[89] = "\t\u0007\u000f)n\u000bV\u001c\u001cv\f\u0013^\u0005\u000e!`!\r@W|\f\u0019Q\u001d\n-p\u000e\\\u0007VFc\u0004]HS|e\u001aX\u0017n";
      g[90] = "\u001c\u000b\u000evei\u001b\f\u000bs\fh\u0010N\u0001k`ZA\u0002Q43\r\u001cO\u0002at4\u001bK^}\fo\u001e\u0002_4mq\u0010N\u0006\f";
      g[91] = "\u0019\u0017\u00025\u000flJFC'fj\u0001+^:\to\u0017\u001b9h\u0007:\u0006\u0013^<\u001f0\u001dw";
      g[92] = "=f6%=\u007fm.o2Sk+r\u000f\u0003\u0002eUc5\u001f5og=:#2sI\u000f\n&\u001ft[0o..4K\u0015\n?\u001fh\u007f7+<\u001aEh\u001b*x2rz\fk>jql\fb\u001c6KL\u000f\u0011{\br8#2\u001c9c@\u0005\"\u001a\u0003W];\u0015(0\\|\u001b4\u001a/Ui (|lHM?\u0016Civzf9%+w9=Sy-oh<.&6|7^h3b0|f\"#31\u0007a6y4pzo>8j\u000e";
      g[93] = ")mH\u0015G\u0003+o@\u0011)\n\"zMKE8s6\u001c\u0012\u0012o.?BV@\u000b)8GS)";
      g[94] = "\u000b\"y\fW\u0018\u001cdg\u00045\\\u000ban\u0010NKfvx\u0005\u000b\u001c\u0001ai\u0006L&\u000fdlT\u000fA\u0018uo\u00135";
      g[95] = "\u000bmK6\u001d(\u0004'[%%}X:h\u000e\u001cCHXx\u0014zy;Jk\u0005\u001ct5OK\u001dZ@>dwfieKLm\u0018Ov\u0018OR=ZZ6xl=d~\u0011-m\u000ech\u0014)v\u000eEC\u0016uU\u0017^$\u001av\bh[t\u001aj_'CxMzp=iE5/s:\\#\u0004}\rlj^?'WW\u001ba\u0019r\u000f0Af\r&6(^e\u0015.\u0006'\u0014u\u0006\u0016";
      g[96] = "zE\u001b6u\u0006*\rB!\u001b\u0012lQ\"\u0010J\u001c\u0012@\u0018\f}\u0016 \u001e\u00170z\n\u000e,'5W\r\u001c\u0013B=fM\f6',W\u00118\u0014\u0006/R</8\u0007kz\u000b=/F-\"\b+/O\u000f~2\u000b,<h@\u000b\u007f\u0000\u001f\u000fq\u001a\u0007&\u000f\tK.\u001a\u00188;x%;8\u0019\tg,.\u0003\u0005o$1\n\u001c;P!\u000f=E\u00146c\u000e~\u001e~je\u0016/\u001f\u00035~\u0005p}E *I;E\u000f0{H@A\u001f-`\u0016)\u001eE)iw}\u001cO,\u007f\u0010)\u0004E7\u001bJ1A\u0007n+\u0018 \r\u0003P%\u000e-\u0019G7\u007f\t9M~o~M'\u0003\u0003av\fy}";
      g[97] = "b'\u001d'T\u0018d1\b%dGd1\u0016 \bu6|OvdKr\"H}\u0003\\c!\u000fG";
      g[98] = "\u00035h0\u0004\u000b\u0005#}24T\u0005#c7XfWn=h4\f\tn\u007f4SX\u0011ddP";
      g[99] = "V+\nK{]\u0006cS\\\u0015I@?\u0015\\rP K*_Wt\u0016N)s/\u00115I\u0010DK]5\u007f\u0010lJC\u0006\u007f3ok\u0010\u0000Y\u000ed_|\u0017sT|mG\u0003]\u0000IiR.s\nT(V*oR\u0016h\u0016\u0010KUrma\u0014hUbQW\u0006o\n@{f(z2\u0017P}Q,\u0002VxB\u001d^=-/T\u0011+\u0005KmURpo\u0017kM\u0003q\u0012Hp^\\\u0013T]$\u0012\u0017+\u001eMu\u0013l,\n\u0017rR\u0011\"\u0002V,,";
      g[100] = "x8#le\u0014\u007ff:v\u001cLy\u007f'wp~->|,$)}x(.&Nji+i\u001c@oly*{W~o>\u0010uR{=}wbCxzGygF*9 nvEm\u0003";
      g[101] = "kvdP!vj6~9 go%fT'ao\u000ecB'\u0006g)?Ia7m4\u007fG[?222Ia8v'=9";
      g[102] = "09\u0000\u001f!5r8CDK6g=\u001d@'\u00043yG\u0016Kir<EM-+s\u007f\u001e'";
      g[103] = "\u0014\u0004&\\hp\fUeWP \u001a\npIPr\u001f\u0010lR9-E\u0014e3l/\u0003\u0016vZ3u\u0007\u001f\u0017";
      g[104] = "H\u000f1r\u0017?\u0017\u0014\"-u'\u001f\r0z\u0019\u0015LIa#u+\t\u001en'\u0012<\u0018\u001d)\u001d";
      g[105] = "y;xw\u0006.n}f\u007fdjyxok\u001f}^w~|\u001f\u0010}}m/^wjlnhdyoi<+\u0003n~j{\u0011";
      g[106] = "MB\t:\u0018\u0010\u001d\nP-v\u0004[V0\u001c'\n%G\n\u0000\u0010\u0000\u0017\u0019\u0005<\u0017\u001c9+59:\u001b+\u0014P1\u000b[;15 :\u0007\u000f\u0013\u0014#?*\u0018?\u0015g\u0017\u001d\n(T!O\u001e\u001c(]\u0003\u0013$<+.d-\u001dH\u0007\r\u0003\u001c\f0!\u001d\u0005&8-\u001f*7\u00153\f?\u000b\u0005\n:\u0019\u0004\u0017cI'=\u001b)\\L\u001f\u0016\u0015\u000e!\u0013\u0004\u0005Jlf\u000e\u001cO\u0010\n$\u000f_\u0014zS9L\u0006\t\u0007]1\rXwE\tf\u0011\u001f\nK\u0001'Oa";
      g[107] = "\u000b8BV.rT#Q\tLj\\:C^ X\r{\u0018\u0003q\u000f^$G]'sI)]\u0001L3P;XX%l\n?Q9";
      g[108] = "^`\u0014LTmF1WGl6Uo%\u001c\tiSwX\u0012\u0001(\r\t\u001aFV4Jt\u0014N\u0017j46@\u0019\u000b-I8HXUS";
      g[109] = "sv\u001f7bMk'\\<Z\u0016po.g?I~aSi7\b \u001f\u0011=`\u0014gb\u001f5!J\u0019 Kb=\rd.C#cs";
      g[110] = "K\fqi`xS\u001e7i\u001eoL\b)nwcu\u0006)~s\u0005\u0016\u000e|\u007fzbB\u0016vd\u001e";
      g[111] = ":i\u007f*$(>jb0UvkyS\u001a\u0004x\u0015hi\u00063r'6f:4n\t\u0004V?\u0019i\u001b;37()\u000b\u001eV&\u0019u?<w%\u001cX(\u0010va4o:\u00077'll,\u0007>\u00050V\f\u0004Mb\u000eox(n\u0005?~\u0000\u000e~\u0003\u0005J\u001d0I16A<\u0010h\u0003)H)+tejU\r4JZ)y%mi9ip74\u000f$l+&lpd2p,U";
      g[112] = "Qw\u0015#\"\u001cQh\b,KK_z)+\u0007I\\o\u001357$\\eS!q\u0015Vx\u0013/KJQ;\u001ekz@L{\u0010Q%G\u000fvT`/ZOxn";
      g[113] = "Nb6\u0016\u0003zH|3I>%Ll8@R\u0017\u001c-g\u0017>)Z\u007ff\u001dY>K|!'";
      g[114] = "x\f7-}%.B;z\u0019!r\u000f7wu\u0013\"Of.\u0019~a\u00128rd!z\u0001g\u0010&!%\u0014)m()dJWrzt!K6lt8xshu##a\u000ef}b}\u001fL2*~:bB:k D \u0016mwg9.\u001e,)\u0019";
      g[115] = "\u001ep2W!z@u?UB{Bf<U.I\u0012*f\u0003B%_+bIzoOzc2";
      g[116] = "[s\n~~DC\"IuF\u0013Z}@\u0011z\u001bLaZx%AHh;-'\u0007J{Rr}\u0003C\u001a";
      g[117] = "\u0001!EA\u0019\u0004\u00077PC)[\u00077NFEiUz\u0015\u001f)W\u0011$\u0010\u001bN@\u0000'W!";
      g[118] = "\u00167%DHhT6f\u001f\"kA38\u001bNY\u0015wbD\"4T2`\u0016DvUq;|\u0018vQw2\u001aZw\u0012,X";
   }

   static {
      long[] var18 = new long[]{
         2052874664713375061L,
         8425661258142828595L,
         2019337058427132095L,
         5784115859098291078L,
         -1753223632990598085L,
         5576196320253362551L,
         -6996416983827383601L,
         3208260494339270485L,
         -379841590668863186L,
         -2778258538981259235L,
         8809002369883118010L,
         2502227386539437340L,
         1545984323497436577L,
         -6119270666908090040L,
         8614116970718706859L,
         108616808957668967L,
         8477534092303031721L,
         6428699535261167014L,
         -9048006532736587791L,
         4924876621481961300L,
         5470184613341021936L,
         3870153796672276207L,
         -5735913959568504188L,
         8730257037287121359L,
         -5562641932977800792L,
         3410872630868462136L,
         6202105944590052392L,
         -3872806499895209582L,
         -1612984763103276443L,
         -260751180536652040L,
         -7864012622296232435L,
         -8883304035209732849L,
         -7161538439755130338L,
         -2840322351755515516L,
         2690506289210314236L,
         -892031940588052052L,
         -477304282196733214L,
         646158768301178239L,
         6679457827043047024L,
         6329401634921317635L,
         -7018294934355715887L,
         6248231904211086167L,
         -8113959317599796869L,
         -9120168312343614967L,
         -4191311961847587997L,
         6356352810636791373L,
         8853323674011932276L,
         -8031032736166785333L,
         2781507339062242037L,
         4439488011957309414L,
         -2401375423426692093L,
         -4144025222262207109L,
         -5871536885207766966L,
         2463051394405937257L,
         -2396372932816171969L,
         1954438793444077972L,
         -3707258083688177993L,
         5086317640817203169L,
         4394561507172590936L,
         3167229629424972869L,
         -7512209384143109511L,
         -7957303083903726062L,
         -8751951744167307490L,
         4863373401543515364L,
         -498588986170839250L,
         1696121005977094398L,
         -7171967852591657508L,
         4862674625773625141L
      };
      c = var18;
      Integer[] var19 = new Integer[68];
      d = var19;
      long[] var20 = new long[]{
         4432489170646621621L,
         5901680849899191026L,
         7842893992430915174L,
         3502869770685083277L,
         7988895304233223662L,
         3371915780202759096L,
         13900595060191013L,
         -2552998949454167798L,
         2354330156419140884L,
         3919544515721908877L,
         5532948151023526600L,
         4127409773299346598L,
         -3166054813494858699L,
         7575076805781239834L,
         3557362192659746137L,
         120530886923716901L
      };
      e = var20;
      Long[] var21 = new Long[16];
      f = var21;
      Object[] var22 = new Object[]{
         "s\"oHB]m*u\u0007/Gu/|J\u0018Av-j",
         "P7j\n3\u000bN?pEQ\u0017I\"",
         "H\u0012\\jF3F\u001b\u001bbA(\u000b\u001aV#Z;\u0013\u001f\u0005PL\u000f\u001d\u001c\u00175c\u0004c;(Cy3@\u000293H\u0010VF&cY\u0014p\u000e;VV\u0016q\u001a\u0004]X-I0\u001aH\\6K\u0012<iH6_\r6jA\u0014c;6]i(\u00141\u0004vG*}>\u0019jC\bL\u001c?By\u001eL/ 7DeoG5lf",
         ">$Y\u001bzU>$NGvZ$oNYvO#\u001e\u001f\u0001$",
         "~1DB@[~1S\u001eLTdzS\u0000LAc\u000b\u0001_\u001d\u000b",
         "/2`r@\u0006/2w.L\t5yw0L\u001c2\b&o\u0015",
         double.class,
         boolean.class,
         "h\u0016$p|Rv\u001e>?\u0011Hn\u001b7r&Nm\u0019",
         "OYa\u0011O*OYvMC%U\u0012vSC0Rc'\f\u0011{",
         float.class,
         "ds)$\u0018$o|8kr'{p3 ",
         long.class,
         "6UE\u0001\u0010E6UR]\u001cJ,\u001eRC\u001c_+o\u0000\u001dD\u001b",
         "\u000f\u0012f/3\u0000\u0004\u001dw`[\u0000\n\u0012d",
         int.class,
         "Ycuo|DRld \u001fIGj",
         "\u0017/iB$n\u0017/~\u001e(a\rd~\u0000(t\n\u0015,[p>",
         "u\u001b\u0013\u0003|`u\u001b\u0004_pooP\u0004Apzh!T\u0018\";",
         "H8|_$\u001cF1;W#\u0007\u000b0v\u0016\b0R\u00187^\u0006Ej0\u0017\u0001!4J9\u0003T\u0003K\u0013\u001a6Y4\"Wj%Fx\u001dG.:d\u00046k;4u\u000f<gj'X\u000f<}\u00195X, V<\u0006u\f$`*;\n\u0000:t?9s\u0007D\u0017::d{*Q\r\u0018^*\u0015\u0011\be\u007f\u0001\u0016qd\u0017\u007f\f",
         "=@F9\u001e06OWvy2#DW=B",
         "]+S\u0015zpC#IZ\u001dqR8D\u0000;w",
         "LJ&,\u0007iGE7cfgLN39",
         "\u001b1]\u0010@e\u001b1JLLj\u0001zJRL\u007f\u0006\u000b\u001f\u0006\u0015<",
         "k\b\u0001BQ\u0012k\b\u0016\u001e]\u001dqC\u0016\u0000]\bv2D^\u0005H",
         "x\u001dSD\fas\u0012B\u000b`b}\u0010@DL",
         "XDV#n_XDA\u007fbPB\u000fAabEE~\u001a<3\u000f",
         "s\u0006yK#\u0013s\u0006n\u0017/\u001ciMn\t/\tn<<\\|M",
         ";-]\u001dP,;-JA\\#!fJ_\\6&\u0017\u0018\u0001\u0005w",
         "*vY\u0001/0$\u007f\u001e\t(+i~SH\u0007\u000ft\"5*.=\u0015+9)v<)D\u000e\u0004(l2*\u0003 \u0011<\u000b\u007f\u0015>\"3r{<Z<\u0011)\u007f\u0013\u0014r\u000b\u0004|\u0015\u001esi\f|\u000f\b(4\u000f^9>(*\u007f&\u0006\u000b\fj$X@<so6@@&\u0005/\u007fR\u0018-\u0014,\u001fg\u001a/#kp\u007fO:\u001e",
         "\u0014u\u0016,\u001fF\n}\fc|R\u000e",
         "6\u0002x%\u0019/8\u000b?-\u001e4u\nrl\u0018:m\r,\rA&n\u0003\u0006\u0007!\u0012-\r\u00191(*i1f\u0003;\u000e\u001e(\u0011#710\u001d\u001b\u007fB-\u0011\u00028=@p\u0016!\u0015xE\u0013b=/{::bT!!)\u0014\f/\u0017y\u00024\u000b\u0004\u0013\u0018$\u0006\f%\u0003\nE\u0006-\u000be\u001d\u00045!5c\u00113p\u0013\u00175x\u0016",
         "y_o,w$y_xp{+c\u0014xn{>de*4/z",
         "\u0013L;;\t)\u0013L,g\u0005&\t\u0007,y\u00053\u000evy&\\",
         "s;B\\lh}2\u0005Tks03H\u0015glD;?sWfG\u001b:UGeI\u000f:\u007fN^j*_\u0000l3.\u0006\nTh3L\u001d*\u0005_^O0\u001a\bluL<\u001eeQut\u00115srPJ)\u0019Er3uf&RA7Z\u001c*S1As\u0010YihQMm&RGW*\u0007\u0018iGW+\u0010\u0007~w",
         "\u000fgdqZb\u000fgs-Vm\u0015,s3Vx\u0012]!m\u000f;",
         "N\u0001\u0017m'`N\u0001\u00001+oTJ\u0000/+zS;U{|;",
         "fn\u0014oHrhgSgOi%f\u001e&\u0011JEQNX\u0012|Na\u0003u\u0012$99Rimga{nLwr8NrEimylILRtrFvaHPQ{Qw{s3c\nq\u0015uOg\bS@H\u007f_|6`vDh^rg/QXbGyMBS\u0003DhVD3\fePefd]KE",
         "\u000f\u000b}s\u0011>\u000f\u000bj/\u001d1\u0015@j1\u001d$\u001218oJ`",
         "\u0002f<'\u0016\u0001\u0002f+{\u001a\u000e\u0018-+e\u001a\u001b\u001f\\q:HY",
         "$Y\u0018u\u0015z$Y\u000f)\u0019u>\u0012\u000f7\u0019`9c]kO#}",
         "e.,\u0019\u0012\u001bk'k\u0011\u0015\u0000&&&P<6}{v6\u001f%g\bC\u001c\u001d\u0019A\ft?\u0011\u0019P93\u0002\t\u0004=xz0\u000e??\rF\u0018),o<n#\u0003\u0015F1S=\f\u0019g8F\u0016\r\u001eM\nN\u0005!\u0019F\u001fs3\u000b\u001fzzu7\u000fA`:j2C\u0013@\rW2\u0019\u0019E\u000fD\r0\u0010g\u0007M'\u0014Peo& 3-k\u00117\u001a/\u001aa#i\u0015\u0013\u001d}\r[%\u00160z\u001fd@\u001e\u0001:\u000fA%\u000f0f;c\u0004\f5K,O\u0005H\u001d|>XD\u000eE\u007f(XM,\u0019E\b[>K'||w\u001d,\u0016m\u0004Q\r*,Y\u0019o:\u0018\u001fR8O\u001b*\u0000[-t\u0007LCF\tk9",
         ":\u0015_\u0005\u001d*4\u001c\u0018\r\u001a1y\u001dUL3\u0007\"@\u0005*\u0010\u0014830\u0000\u0012(\u001e7\u0007#\u001e(\u000f\u0002@\u001e\u00065bC\t,\u0001\u000e`65\u0004&\u001d0\u0007\u001d?\f$\u0019\n !\u0003(8\u00035\n\u0002/\u00121=\u0019.(\u0019$\u0000/\u0004.%A\u0006+\u0000p?\u0001\u0019.L\"\u001f6$.\u0016(\u001a47\u0011?!8<>;\u001b",
         "\u0019L\u001eB+\u001f\u0017EYJ,\u0004ZD\u0014\u000b\u0013@.E^z{5 \u001drv\u001a\u00077\\`v\b#\u0011z@G\u0013I\u001eKhF1\u0005\u0018NbL\u0001\u0017DBFVu'5J^\u001e\u0004F\u0016oxi.\u00159gIh%\b!JZn1\">_jn!\u0018\u0017yZ}*\u001d\u0015PX^\u000b'%~JY\f\u0003M`h|\r",
         "YY)[/:YY>\u0007#5C\u0012>\u0019# DcnLtf",
         ".fR!J,.fE}F#4-EcF63\\\u0014<\u001ea#oG|T\u001ar7\u0016",
         "$_2\ni\u0006\u0016|<\u0003.\u000e\u0011gq\u0002cO\u0007Y\u0013$\u001d\u0002\u0006u.]\u000f\u0019H^g;\u001734y'(\";\u0011#\u0019\u0006>(>^\u001b\u001a\f\u001b\u0019X;\u001e\u001d_\fb\b'\n1\u000e\\+\r=\u0000)g(\u0019\u001f93#\u0011Z\u0003\u001d8z=--\n1i0\r\r#\u0006W*,3\u00028e\u0014&$>,p58>)\u000b(",
         "}Dh)k-sM/!l6>Lb`z\b\\j\u001c-{$a\u0013\u000e65\u000f(u\u0016\u001cI(hf#\u0014lrVH?\u0007C\u000fTT\r4d\ttP\u001cpq3Gi\u000b\u001es\rdC</T6gW\u001e\u0016Nr^\u0014\u00022E+rc,%L8\u007fC\f\f{\u0006eb2-E4[h%\u0011Q!zv?\u0006v",
         "12\nTr\u001a?;M\\u\u0001r:\u0000\u001dR,e\u001doKzC.\u0010\u0017MH\u0014\u000fnFav&?\u0015Bc| d\u0006rNW=\u001faPrI6+\u0000hI}D\r\u0006k\fU8\baksO\r9\u0007]\u0000];)euU- i\u0015\u0017sj4$$g\u007fq\u0013\n1Vpu\u0014\u0018\u001dIa.9\f\u0004Ptc",
         void.class,
         "WO*|}\u0005WO= q\nM\u0004=>q\u001fJuif&",
         "jAzZrb}\u0007dR\u0010=a\u0000^Ut!j|iG\u007fb=\u001b~V|%\u0007",
         "Q\u0016-4 +_Jf8\u001d)RVaJs,\u0002V'{y1BX\u001d",
         "\f\u0011rC#\u0017\\Y+TM\u0003\u001a\u0005Ke\u001c\rd\u0014qy+\u0007VJ~E,\u001bxxN@\u0001\u001cjG+H0\\zbNY\u0001\u0000N@oZ\u0004-Yln\u001e,\u001aK{/Xt\u0019]{&z(#}xU\u001d\u0016\u001a\tTvz'\u000bqrf|\u001d?lLQN.4Mlp|1=XWl\u001ar |HR%w\u0018WFuX(\u0003D\u0019\u0017\u001a(\\QWj\u0014 \u001d\u000f)(@w\u0001HT&H6_6",
         "\u0017g}`W\u0019G/$w9\r\u0001sDFh\u0003\u007fb~Z_\tM<qfX\u0015c\u000eAcu\u0012q1$kDRa\u0014Azu\u000eU6`yp#B\u001aa=X\u0014P\r {\u0000\u0017F\r)Y\\-f\u000eZ>b\u0014\u0012\"yYS\u0005j\u0004i_i1w:^mZ:V\u001a\u007f_E3C!c9\u0006.g>]\u0006\u0003\u0010Pgr`A\u0011\u0013<\u00187S\u0006H<|iV\u000bJ_#v\bVVgifYW-bi:@V\u001d0xvDh\u0013&ub\u0000\u000fI!a69ULndb^\u0001Td\u007f\u0006\u0006\r\u00178f{\b\u0005Vf\u0018",
         "\u001f0\u0017\u000b^_\u001f#HZcCH1bP\u001fYr*fU\u0004KRMAJ\f\u001c\u0014*V[\u000f[.rM\u000b\u0004\\S|EJZ\"",
         "?\u0001\u001b\u0001fj)\u0001L\u0007\u001chhI!%Mf\u0016X\u001b9zl$\u0006\u0014\u0005}p\n4$\u0000Pw\u0018\u000bA\ba7\b.$\u0019Pk<\f\u0005\u001aUF+ \u0004^}q97E\u0018%r/7L:yH\u000f4?]Gq{\u0018\u001c:v`\u0003>\f<LT\u001e\u0000;\u000e\u007f_? \u001a<`V*\u001b\u0006Z#K\u000e\u00048ec0\u007f\b\u0018\u0000dq:\u001f}\u001exk \u001f\u001a\bx<&e",
         "SuKDSjOlVV\"U{k~gClPp\u0012l\u001f>ASpr\u001d^ftKMG?\u0002SHDS?fS\u0015Vk\\NM\u007f\u000b]^v^F]_c}-E\nljqt`Ln}f|rjz|`C\u001e|fb\u007f,MLPi\u0003PHkrAQ*~mbluT_\u000fbw__o6\u0012c]yQHR6Ct/_Yh\u0001)HHHkF\u0013",
         "\u0000U\u001e\u001bO9_N\rD-!WW\u001f\u0013A\u0013\u0007\u001bEE-\u007fJ\u001aA\u000f\u00155ZK@t",
         "\u001eqjx\u0015}\u0018g\u007fz%\"\u0018ga\u007fI\u0010H+?)\u0019G\u000f&l(\u001e>\u0018v9|%)\u0016&q\"\u0014#\u000bf\u007f\u0018",
         "\bRF=\u0001oS]_=y1@\u0001x\u0017(?>\u0010B\u000b\u001f5\fNM7\u0018)\"|}25.0C\u0018:\u0004n f}+52\u0014D\\(0\u001f\u0003h]l\u0018(\u0011\u007f\u001c*@+\u0007\u007f\u0015\b\u001c\u0011'|fo\"(SPE\b\u00139+vU\u000e)\r6Hb<\u001a\u0006\u0017hC\u000e\u0005\u000f\u0002S_hF\u0012&LaW\u001c9\u001e\u0010^:\u0005iRP$nB,\\]\u001ei\u00069S-",
         "\"uC_\u0010\\ hN\u000f/Fh X\"T\u0018\u0019QP,fQ\u000fsL\u0000\u001ff%sm2Uh;RM\u0006KDuAs;Uf#2\u0000]nF\u0019kS%\u0014x\u001cQL\u0006\u0010r qQ\u0010`[y<uXPj8wK\"dlxWI\u001da[*fT\u0000aa\u0000O}>MmupiRLQ\u0015V\u0001bDI/l\u0001XB_:n1\u000bTLz6V\u001cEO=\fR\u0013TQ-4R\fI^D",
         "~D@R[=.\f\u0019E5)hPU\tl\fx8\u001eTS!5M\\Yl#\u0018\u0006Gkr=(>cwJ\u000f\u000f$guZ\u00115L}us\f\b\u0004G\rd\b|&\u001amD\u0016%\u0000hf\\v\u0015\u0005`o\u0004\u000e\u0018G\u0015P\r-!\u0000\u0019JO)~FiPr&\u0018\r\u0014R|\u0010\u0019EGOXp\b3^4\n)~\u001b[I\u0004!?E%]N#zFBJ_ =|\u001aQ\u000f+:\u0001\u0014YNuD",
         "Y8`{\fSAi#p4\u0006^05\u0014\b\fN*0}WVJ#Q(U\u0010H08w\u000f\u0014AQ",
         "4\u000e_%uv6\fW!\u001b\u007f?\u0019Z{wMbY\u0002#\u001bc/\u0014Y,'`*\n\u0004\u001c",
         "E!6\u0013h~Be#\u001c\u0018%\u0000w4Jd#\u0006\u001a \u0013(:A~.Oc6|",
         "\u00139z/OdL\"ip-|D;{'AN\u0017\u007f x-rC,{p\u0017tU9y@",
         "\u0001Tq\"dx\u0016\u0017,s\u0003b\u0017\u0010q*oPDS+u9\u0007\u0018\u000f!s;f\u0006\u0001m*\u00038\u001fVv3~6\u0017\u0017(M?f\u0007\u0017p$`<\u0003\u001e\u0011rf=\u001d\u0012l|n|Cl",
         "]9n\u001bnyF8g\u0010\u0016iH;[\u0003r{HGk\t+v\u001fva\u0014kx%",
         "P!f\bA\u001c\u000f:uW#\u0004\u0007#g\u0000O6Tf>Z#\\\u000bn{\u0003D\b\u0013d`g",
         "0\u0011CE\u000e&r\u0010\u0000\u001ed%g\u0015^\u001a\b\u00173Q\u0004Gdzr\u0014\u0006\u0017\u00028sW]}X!w\u0012_\u0014\u0007{s\u001b>",
         "\u0014^R\u000bgV\u0015\u001eHbpC\u000e\u001eE&|]\nb\rYe\u0016\u0006X\n\u001dp\u0019v",
         "/7\u0007)\u0017Q(i\u001e3n\t.p\u00032\u0002;z2_nPl\u007fm\u001e.\u000f\u0005 7\u001a'nP\"q\u00184\u0007\u000fxu\u0011UR\r>w\u0002<\rW:~ci\u000f\u00118m\n6U\u00151\f",
         "r(\fX\u0012\u000bd([^h\t%`*N0,h0\u0016u\u0011\u000fF\f\u001b\\7\u000fi,\u000eXS\u00022\u0007 \u000024It&}R\bh-\n|'6@,[S\u000bU5)7P\b\u0014`\"Wa\u001a>0\u0002\u0012C\r#m\n$\u0004\u0018\nc\r(]\u0016*Lr\u0007D\u0007Sy\u0016\u0013f\u0012\rk|1~7!`=0<\u0014\u0006kt\f_T\u000fy-j",
         "i.\u00108JU65\u0003g(M>,\u00110D\u007fmhLf(G14\u0015<TP<.IW\u0015Ib,\u00150AQh7q",
         "kU\u0003\u0018h\u007f+\u000bX\u0012Qex\u0010[\u001e=W,S\u0004Ij\u0000k\u0003G\u0006>}.Q]\u0012Q",
         "B\u001c/\u0014C\\MV?\u0007{\t\u0011K\u000e5*\u0007oZ4)\u001d\r]\u0004;\u0015\u001a\u0011s6\u000b\u00107\u0016a\tn\u0018\u0006Vq,\u000b\t7\nE\u000e*\n2'R\"+N\u001a\u0010@5j\bB\u0013V5c*\u001e)v6\u0010M \u0010\u0002\u001a3*\u0011\u0001z<#,+5g\u0002\u0014\u001e\u0018>F\"5,\u00077S\u0019)JD*w\u0006\u0017uF\u001d\u0001\u001elE\u0014\fM\u001aR\n\u0000\u0011\\_b\u0005J\u0001Og",
         "\u0019\u007f\u000ft.~Fd\u001c+LfN}\u000e| T\u001e?U\"L<F;\te12NzW\u001bsf\u0019f\u0010f}nX8n!4~\u001bk\bc5=@\u0001",
         "hr,ozAf.gcGEo9Z|7Y\u0006\u007f} ;Aa+e* %",
         "xKuN[0{Nk\u0013kk{ZeK\u0002h\u0001_\u007fBU6fHnA\u0012\f",
         "7\u0005\u0000\u007fZ\"!\u0005Wy  `MV@n5r\f:\u007f[\b1\u00024Gl>-\"\"@Q!\u00138\u0017KYu\u0002\u001bXpr\u0006\u0001$\u001c%@\u0001u^\u0014{\u0010.\t\u001f%!e'w:\ba\u0018.<Q\u0014pm$\u0000[\u0004A\u0010\t\u001eP\u0001e\u0010*6\u0010\u001frx&5>*+d=\u0013P/dE~\u001d]\u000b\u001b\u0011/\"\u0004\u0005\u007fO*/\u0006f`D#(\u001b\u0001vDt.a",
         "\u0004\"X\u001e\u0016A\u0018d[L-\u0014\u001baTAA&H-\u0004\u0019\u001dqK|\u0005ZI\u0016\u001fd\u000fA-",
         "\n],\b2MHG/\u000f_NRG)>>VN}!88W_E+toNWK8\n/\u001bIFFH>WN@/\u0017dSG!",
         "W*2Z\u001dtQ<'X-+Q<9]A\u0019\u0007yd\u0005\u0016NDy&\u0007W0U*+T-s]q%^J'E{>:",
         "*z)Hu\\ua:\u0017\u0017D}x(@{v-;y\u001e\u0017\u001eu>/Yj\u0010}\u007fq'",
         "A{YLje\u0003z\u001a\u0017\u0000f\u0016\u007fD\u0013lTB;\u001eJ\u00009\u0003~\u001c\u001ef{\u0002=Gt<b\u0006xE\u001dc8\u0002q$",
         "H6M\u0001Y8@wLT99\u0014c!/h7jr\u001b3_=X,\u0014\u000fX!v\u001e$\nu&d!A\u0002Dft\u0004$\u0013u:@&\u0005\u0010p\u0017W\n\u0004TX E\u001dE\u0012\u0000#S\u001dL0\\\u0019s\u001e?Wb \u00072\u001c0S1\u007f\u0014\f6i\u0005b*;\u0004Z\u000eC\n\u001a6E\u0007V1\u0006P\u0006\u001ar.8o\u0003$Ew\u0017\tA%\u0006,}SX!C.\u0014\f\u0002%JOA\u000eD'Y&\u001eT@.8s\u001c\u0012B=Q,F\u0016K\\Iv\u0003\u0004K8Zr\u0014\u00169",
         "A(=\u001e'\bVn#\u0016EHEq:\u0015\u0002X,|<\u0017{\fKk-\u0014<6A(=\u001e'\bVn#\u0016E",
         "R_K{\"g\rDX$@\u007f\u0005]Js,MW\u001a\u0013$q\u001aRYW,*|\u0010X\u0014w@",
         "\t\u0007\u000f)n\u000bV\u001c\u001cv\f\u0013^\u0005\u000e!`!\r@W|\f\u0019Q\u001d\n-p\u000e\\\u0007VFc\u0004]HS|e\u001aX\u0017n",
         "\u001c\u000b\u000evei\u001b\f\u000bs\fh\u0010N\u0001k`ZA\u0002Q43\r\u001cO\u0002at4\u001bK^}\fo\u001e\u0002_4mq\u0010N\u0006\f",
         "\u0019\u0017\u00025\u000flJFC'fj\u0001+^:\to\u0017\u001b9h\u0007:\u0006\u0013^<\u001f0\u001dw",
         "=f6%=\u007fm.o2Sk+r\u000f\u0003\u0002eUc5\u001f5og=:#2sI\u000f\n&\u001ft[0o..4K\u0015\n?\u001fh\u007f7+<\u001aEh\u001b*x2rz\fk>jql\fb\u001c6KL\u000f\u0011{\br8#2\u001c9c@\u0005\"\u001a\u0003W];\u0015(0\\|\u001b4\u001a/Ui (|lHM?\u0016Civzf9%+w9=Sy-oh<.&6|7^h3b0|f\"#31\u0007a6y4pzo>8j\u000e",
         ")mH\u0015G\u0003+o@\u0011)\n\"zMKE8s6\u001c\u0012\u0012o.?BV@\u000b)8GS)",
         "\u000b\"y\fW\u0018\u001cdg\u00045\\\u000ban\u0010NKfvx\u0005\u000b\u001c\u0001ai\u0006L&\u000fdlT\u000fA\u0018uo\u00135",
         "\u000bmK6\u001d(\u0004'[%%}X:h\u000e\u001cCHXx\u0014zy;Jk\u0005\u001ct5OK\u001dZ@>dwfieKLm\u0018Ov\u0018OR=ZZ6xl=d~\u0011-m\u000ech\u0014)v\u000eEC\u0016uU\u0017^$\u001av\bh[t\u001aj_'CxMzp=iE5/s:\\#\u0004}\rlj^?'WW\u001ba\u0019r\u000f0Af\r&6(^e\u0015.\u0006'\u0014u\u0006\u0016",
         "zE\u001b6u\u0006*\rB!\u001b\u0012lQ\"\u0010J\u001c\u0012@\u0018\f}\u0016 \u001e\u00170z\n\u000e,'5W\r\u001c\u0013B=fM\f6',W\u00118\u0014\u0006/R</8\u0007kz\u000b=/F-\"\b+/O\u000f~2\u000b,<h@\u000b\u007f\u0000\u001f\u000fq\u001a\u0007&\u000f\tK.\u001a\u00188;x%;8\u0019\tg,.\u0003\u0005o$1\n\u001c;P!\u000f=E\u00146c\u000e~\u001e~je\u0016/\u001f\u00035~\u0005p}E *I;E\u000f0{H@A\u001f-`\u0016)\u001eE)iw}\u001cO,\u007f\u0010)\u0004E7\u001bJ1A\u0007n+\u0018 \r\u0003P%\u000e-\u0019G7\u007f\t9M~o~M'\u0003\u0003av\fy}",
         "b'\u001d'T\u0018d1\b%dGd1\u0016 \bu6|OvdKr\"H}\u0003\\c!\u000fG",
         "\u00035h0\u0004\u000b\u0005#}24T\u0005#c7XfWn=h4\f\tn\u007f4SX\u0011ddP",
         "V+\nK{]\u0006cS\\\u0015I@?\u0015\\rP K*_Wt\u0016N)s/\u00115I\u0010DK]5\u007f\u0010lJC\u0006\u007f3ok\u0010\u0000Y\u000ed_|\u0017sT|mG\u0003]\u0000IiR.s\nT(V*oR\u0016h\u0016\u0010KUrma\u0014hUbQW\u0006o\n@{f(z2\u0017P}Q,\u0002VxB\u001d^=-/T\u0011+\u0005KmURpo\u0017kM\u0003q\u0012Hp^\\\u0013T]$\u0012\u0017+\u001eMu\u0013l,\n\u0017rR\u0011\"\u0002V,,",
         "x8#le\u0014\u007ff:v\u001cLy\u007f'wp~->|,$)}x(.&Nji+i\u001c@oly*{W~o>\u0010uR{=}wbCxzGygF*9 nvEm\u0003",
         "kvdP!vj6~9 go%fT'ao\u000ecB'\u0006g)?Ia7m4\u007fG[?222Ia8v'=9",
         "09\u0000\u001f!5r8CDK6g=\u001d@'\u00043yG\u0016Kir<EM-+s\u007f\u001e'",
         "\u0014\u0004&\\hp\fUeWP \u001a\npIPr\u001f\u0010lR9-E\u0014e3l/\u0003\u0016vZ3u\u0007\u001f\u0017",
         "H\u000f1r\u0017?\u0017\u0014\"-u'\u001f\r0z\u0019\u0015LIa#u+\t\u001en'\u0012<\u0018\u001d)\u001d",
         "y;xw\u0006.n}f\u007fdjyxok\u001f}^w~|\u001f\u0010}}m/^wjlnhdyoi<+\u0003n~j{\u0011",
         "MB\t:\u0018\u0010\u001d\nP-v\u0004[V0\u001c'\n%G\n\u0000\u0010\u0000\u0017\u0019\u0005<\u0017\u001c9+59:\u001b+\u0014P1\u000b[;15 :\u0007\u000f\u0013\u0014#?*\u0018?\u0015g\u0017\u001d\n(T!O\u001e\u001c(]\u0003\u0013$<+.d-\u001dH\u0007\r\u0003\u001c\f0!\u001d\u0005&8-\u001f*7\u00153\f?\u000b\u0005\n:\u0019\u0004\u0017cI'=\u001b)\\L\u001f\u0016\u0015\u000e!\u0013\u0004\u0005Jlf\u000e\u001cO\u0010\n$\u000f_\u0014zS9L\u0006\t\u0007]1\rXwE\tf\u0011\u001f\nK\u0001'Oa",
         "\u000b8BV.rT#Q\tLj\\:C^ X\r{\u0018\u0003q\u000f^$G]'sI)]\u0001L3P;XX%l\n?Q9",
         "^`\u0014LTmF1WGl6Uo%\u001c\tiSwX\u0012\u0001(\r\t\u001aFV4Jt\u0014N\u0017j46@\u0019\u000b-I8HXUS",
         "sv\u001f7bMk'\\<Z\u0016po.g?I~aSi7\b \u001f\u0011=`\u0014gb\u001f5!J\u0019 Kb=\rd.C#cs",
         "K\fqi`xS\u001e7i\u001eoL\b)nwcu\u0006)~s\u0005\u0016\u000e|\u007fzbB\u0016vd\u001e",
         ":i\u007f*$(>jb0UvkyS\u001a\u0004x\u0015hi\u00063r'6f:4n\t\u0004V?\u0019i\u001b;37()\u000b\u001eV&\u0019u?<w%\u001cX(\u0010va4o:\u00077'll,\u0007>\u00050V\f\u0004Mb\u000eox(n\u0005?~\u0000\u000e~\u0003\u0005J\u001d0I16A<\u0010h\u0003)H)+tejU\r4JZ)y%mi9ip74\u000f$l+&lpd2p,U",
         "Qw\u0015#\"\u001cQh\b,KK_z)+\u0007I\\o\u001357$\\eS!q\u0015Vx\u0013/KJQ;\u001ekz@L{\u0010Q%G\u000fvT`/ZOxn",
         "Nb6\u0016\u0003zH|3I>%Ll8@R\u0017\u001c-g\u0017>)Z\u007ff\u001dY>K|!'",
         "x\f7-}%.B;z\u0019!r\u000f7wu\u0013\"Of.\u0019~a\u00128rd!z\u0001g\u0010&!%\u0014)m()dJWrzt!K6lt8xshu##a\u000ef}b}\u001fL2*~:bB:k D \u0016mwg9.\u001e,)\u0019",
         "\u001ep2W!z@u?UB{Bf<U.I\u0012*f\u0003B%_+bIzoOzc2",
         "[s\n~~DC\"IuF\u0013Z}@\u0011z\u001bLaZx%AHh;-'\u0007J{Rr}\u0003C\u001a",
         "\u0001!EA\u0019\u0004\u00077PC)[\u00077NFEiUz\u0015\u001f)W\u0011$\u0010\u001bN@\u0000'W!",
         "\u00167%DHhT6f\u001f\"kA38\u001bNY\u0015wbD\"4T2`\u0016DvUq;|\u0018vQw2\u001aZw\u0012,X"
      };
      g = var22;
      String[] var23 = new String[119];
      var23[6] = "java/lang/Double";
      var23[7] = "java/lang/Boolean";
      var23[10] = "java/lang/Float";
      var23[12] = "java/lang/Long";
      var23[15] = "java/lang/Integer";
      var23[49] = "java/lang/Void";
      h = var23;
      long var16 = b(238, 5056930621792307630L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
