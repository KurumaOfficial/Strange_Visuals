package me.mioclient;

import java.security.CodeSource;
import java.security.ProtectionDomain;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1978;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.AbstractPiglinEntity;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.mob.PiglinActivity;
import net.minecraft.entity.mob.PiglinBruteEntity;
import net.minecraft.entity.passive.DolphinEntity;
import net.minecraft.entity.passive.FishEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.PolarBearEntity;
import net.minecraft.entity.passive.SnowGolemEntity;
import net.minecraft.entity.passive.SquidEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.entity.passive.WolfVariant;
import net.minecraft.entity.passive.WolfVariant.WolfAssetInfo;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;
import net.minecraft.util.AssetInfo.TextureAssetInfo;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.CollisionView;
import net.minecraft.world.World;

public final class MioType0869 implements MioContract1416 {
   private static int protectionSeed = 175310331;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType0869() {
   }

   public static float m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(int var0) {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      return m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var1);
   }

   public static float m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Entity var0) {
      if (var0 instanceof LivingEntity var1) {
         LivingEntity var2 = var1;
         float var10000 = var2.getHealth();
         LivingEntity var3 = var1;
         return var10000 + var3.getAbsorptionAmount();
      } else {
         int var4 = 1073741824;
         return 2.0F;
      }
   }

   public static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(LivingEntity var0) {
      LivingEntity var1 = var0;
      float var10000 = m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var1);
      LivingEntity var2 = var0;
      var10000 /= var2.getMaxHealth();
      int var3 = 1065353216;
      float var6 = 1.0F;
      float var5 = 0.0F;
      float var4 = var10000;
      return MathHelper.clamp(var4, var5, var6);
   }

   public static boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Entity var0, int var1) {
      if (var0 instanceof EndermanEntity var17) {
         EndermanEntity var4 = var17;
         return var4.isAngry();
      } else if (var0 instanceof MioContract0677 var16) {
         MioContract0677 var5 = var16;
         return var5.mio$isAttacking();
      } else if (var0 instanceof WolfEntity var15) {
         WolfEntity var6 = var15;
         Identifier var10000 = var6.getTextureId();
         RegistryEntry var7 = var15.getVariant();
         WolfVariant var8 = (WolfVariant)var7.value();
         WolfAssetInfo var9 = var8.assetInfo();
         TextureAssetInfo var10 = var9.angry();
         return var10000 == var10.texturePath();
      } else if (var0 instanceof Angerable var14) {
         Angerable var11 = var14;
         return var11.hasAngerTime();
      } else if (!(var0 instanceof AbstractPiglinEntity var2)) {
         return var0 instanceof PolarBearEntity ? true : var0 instanceof Monster;
      } else {
         if (var0 instanceof PiglinBruteEntity) {
            return true;
         }

         AbstractPiglinEntity var12 = var2;
         if (((LivingEntity)var12).isBaby()) {
            return false;
         }

         AbstractPiglinEntity var13 = var2;
         PiglinActivity var3 = var13.getActivity();
         return var3 == PiglinActivity.CROSSBOW_CHARGE || var3 == PiglinActivity.CROSSBOW_HOLD || var3 == PiglinActivity.ATTACKING_WITH_MELEE_WEAPON;
      }
   }

   public static boolean m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Entity var0, int var1) {
      return var0 instanceof Angerable || var0 instanceof AbstractPiglinEntity && !(var0 instanceof PiglinBruteEntity);
   }

   public static boolean m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Entity var0) {
      if (var0 instanceof LivingEntity var1) {
         LivingEntity var8 = var1;
         Vec3d var2 = ((Entity)var8).getEyePos();
         LivingEntity var9 = var1;
         float var10001 = ((Entity)var9).getPitch();
         LivingEntity var10 = var1;
         float var13 = var10.getHeadYaw();
         float var12 = var10001;
         LivingEntity var11 = var1;
         Vec3d var3 = ((Entity)var11).getRotationVector(var12, var13);
         ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var15 = var3;
         Vec3d var14 = var2;
         double var4 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15, (Entity)var16);
         ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         LivingEntity var17 = var1;
         Box var10002 = ((Entity)var17).getBoundingBox();
         long var18 = 4625196817309499392L;
         double var21 = 16.0;
         Box var20 = var10002;
         var10002 = var20.expand(var21);
         java.util.function.Predicate<net.minecraft.entity.Entity> lambdaLocal26 = var0x -> {
            if (var0x instanceof LivingEntity
               && var0x != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
               Entity var1x = var0x;
               if (var1x.isAlive()) {
                  return true;
               }
            }

            return false;
         };
         Box var25 = var10002;
         LivingEntity var24 = var1;
         ClientWorld var23 = var10000;
         List var27 = ((World)var23).getOtherEntities((Entity)var24, var25, lambdaLocal26);
         Iterator var6 = var27.iterator();

         Vec3d var30;
         Vec3d var31;
         Entity var32;
         do {
            Iterator var28 = var6;
            if (!var28.hasNext()) {
               return var4 > MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
            }

            Iterator var29 = var6;
            Entity var7 = (Entity)var29.next();
            var32 = var7;
            var31 = var3;
            var30 = var2;
         } while (!(m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var30, var31, var32) > var4));

         return false;
      } else {
         return false;
      }
   }

   private static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Vec3d var0, Vec3d var1, Entity var2
   ) {
      Entity var4 = var2;
      double var10002 = var4.getX();
      Entity var5 = var2;
      double var10003 = var5.getEyeY();
      Entity var6 = var2;
      Vec3d var10000 = new Vec3d(var10002, var10003, var6.getZ());
      Vec3d var8 = var0;
      Vec3d var7 = var10000;
      Vec3d var3 = var7.subtract(var8);
      Vec3d var9 = var3;
      double var17 = var9.lengthSquared();
      long var10 = 4547007122018943789L;
      if (var17 < 1.0E-4) {
         long var12 = 4607182418800017408L;
         return 1.0;
      } else {
         Vec3d var14 = var3;
         Vec3d var16 = var14.normalize();
         Vec3d var15 = var1;
         return var15.dotProduct(var16);
      }
   }

   public static boolean m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Entity var0, int var1) {
      return var0 instanceof FishEntity
         || var0 instanceof PassiveEntity
         || var0 instanceof SquidEntity
         || var0 instanceof DolphinEntity
         || var0 instanceof SnowGolemEntity
         || var0 instanceof VillagerEntity;
   }

   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(LivingEntity var0) {
      boolean var1 = var0.age % 2 == 0;

      try {
         Class<MioType0342> var3 = MioType0342.class;
         ProtectionDomain var4 = var3.getProtectionDomain();
         CodeSource var5 = var4.getCodeSource();
         var5.getLocation();
         int var6 = 2085460243;
         MioType1296.m$$zAbsKoQyM7kyIOaU74wPVd9ReFRT5h6puBGIWI4VxSHpGdkUR6xUu5hZkbCtWb6KH1M8NIfWOfJReJjryJHbT9FXrDIUNDYly(var6);
      } catch (Throwable var20) {
         ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         LivingEntity var7 = var0;
         Box var10002 = ((Entity)var7).getBoundingBox();
         long var8 = -4631501856787818086L;
         double var15 = 0.0;
         double var13 = -0.1;
         double var11 = 0.0;
         Box var10 = var10002;
         Box var19 = var10.stretch(var11, var13, var15);
         LivingEntity var18 = var0;
         ClientWorld var17 = var10000;
         var1 = !((CollisionView)var17).isBlockSpaceEmpty((Entity)var18, var19);
      }

      return var1;
   }

   public static boolean m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Entity var0) {
      GameOptions var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      if (var1.getPerspective() != Perspective.FIRST_PERSON) {
         return false;
      }

      if (var0 == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
         return false;
      }

      MinecraftClient var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      return var2.getCameraEntity() == var0;
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(LivingEntity var0, float var1) {
      RegistryEntry var3 = EntityAttributes.STEP_HEIGHT;
      LivingEntity var2 = var0;
      EntityAttributeInstance var10000 = var2.getAttributeInstance(var3);
      double var5 = var1;
      EntityAttributeInstance var4 = var10000;
      var4.setBaseValue(var5);
   }

   public static float m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(LivingEntity var0, int var1) {
      RegistryEntry var3 = EntityAttributes.STEP_HEIGHT;
      LivingEntity var2 = var0;
      EntityAttributeInstance var4 = var2.getAttributeInstance(var3);
      return (float)var4.getValue();
   }

   public static Entity m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(Entity var0, int var1) {
      ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var6 = var5.getEntities();
      Iterator var2 = var6.iterator();

      Entity var3;
      do {
         Iterator var7 = var2;
         if (!var7.hasNext()) {
            return null;
         }

         Iterator var8 = var2;
         var3 = (Entity)var8.next();
      } while (!(var3 instanceof MioContract1978 var4 && var4.mio$getShooter() == var0));

      return var3;
   }

   public static boolean m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(Entity var0, int var1) {
      int var2 = (1316426505 ^ var1 << 3) + 684805 ^ var1;
      int var4 = Integer.reverse(var2) - protectionSeed;
      Entity var3 = var0;
      return m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var3, var4) != null;
   }

   public static Set m$$bkZeSBRaYEVdBbWQVNKYtt31i40Xfem4RCF4ZYQnv9irRbrTTrjOYBwWTwutw4k8JcD0DBFb4FmN5XmVS3JcBP4YtXBP5NkOr(int var0) {
      HashSet var1 = new HashSet();
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var5 = var4.getEntities();
      Iterator var2 = var5.iterator();

      while (true) {
         Iterator var6 = var2;
         if (!var6.hasNext()) {
            return var1;
         }

         Iterator var7 = var2;
         Entity var3 = (Entity)var7.next();
         if (var3 instanceof FireworkRocketEntity) {
            Entity var8 = var3;
            BlockPos var10 = var8.getBlockPos();
            HashSet var9 = var1;
            var9.add(var10);
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         3150797152410038021L,
         -8903734976714628398L,
         -4059176859689088006L,
         -8444469447933245183L,
         5273352995369567560L,
         -7366654950790881760L,
         -4115260769303976562L,
         -5167770476604142489L,
         -4474307954340193145L,
         3178534667407484775L,
         -7052182722515198503L,
         8030311875394729294L,
         3320248991569984551L,
         -1543159471733242842L,
         -3057662589264905336L,
         7246892016929628664L,
         -612492668141604456L,
         -7498884028880082680L
      };
      c = var0;
      Integer[] var1 = new Integer[18];
      d = var1;
      long[] var2 = new long[]{
         7518160551232454728L,
         583574726718939168L,
         1638138161547103213L,
         -9027356186562179275L,
         462535669240468234L,
         2168757996336195617L,
         1569991378409209563L,
         8463437404053782093L,
         1943044110051131300L
      };
      e = var2;
      Long[] var3 = new Long[9];
      f = var3;
      Object[] var4 = new Object[]{
         "#6\u00037\u0004I#6\u0014k\bF9}\u0014u\bS>\fB*\\\u0014",
         boolean.class,
         "vF^I'3vFI\u0015+<l\rI\u000b+)k|\u001bUzm!\u0007I\u000b+)k|\u001bW}h.",
         "\u0012P4\t3@\u0012P#U?O\b\u001b#K?Z\u000fjr\u001eh\u0019",
         "`4+\\u0`4<\u0000y?z\u007f<\u001ey*}\u000ejF)a",
         "i\nH\f'\u001di\n_P+\u0012sA_N+\u0007t0\b\u001ayC",
         " b\u0000h%\u0014 b\u00174)\u001b:)\u0017*)\u000e=XErqN",
         "\bP@Z ;\bPW\u0006,4\u0012\u001bW\u0018,!\u0015j\rGydBVX\u0015>!9\u0004\u0004Buj",
         "z0\nu+Bz0\u001d)'M`{\u001d7'Xg\nHc~\u001b",
         "I\fk.xPB\u0003za\u0019^I\b~;",
         "41zVeK41m\niD.zm\u0014iQ)\u000b?M>\u0012",
         "C\"g,\u001b@C\"pp\u0017OYipn\u0017Z^\u0018*1B\u001f",
         "42\rH\u001e\u0014:;J@\u0019\u000fw:\u0007\u00019\u0019\u0014ows\u00019\r'RdN\u0014\u000f\u0006Gt>\u0016\u001b=V\u0010<< \r@k\u001d\u0017\u0010\u0010BL==l\u0018\u0016r=\f\u0000\u000fJ`:/\u0001!HT\u0013:\u0010!Dr3\bl#{a\u0014+\u001d iR\u0007\u0001>#\u0017o$-\u001b\u0011Ao!3\u0000\u001d\u0015k\u0015\u0017\u001e-q@\u0010",
         "(j\u001dZ[V6b\u0007\u0015<W'y\nO\u001aQ",
         "-\nJp>5-\n],2:7A]22/00\bmk",
         ">(\u0007O\u001155'\u0016\u0000v-1;\u0010LS<",
         "`\u0004\u0007\u0012}Fn\r@\u001az]#\f\r[Qjz$L\u0013_\u001fB\flLxnb\u0005x\u0019Z\u0011;&M\u0014mx\u007fV^\u000b!Go\u0012A)]lC\u0007O8VfOV\\\u0015VfU%N\u0015uz~\u0000}8U~H\u0016@GY`\\\u0003B>^\u001e?\u0006A)\"py1c\u0013sO94\u001e2XLYXl2U",
         long.class,
         int.class,
         "\u0006>\u000bi\u0017\u0003\u0006>\u001c5\u001b\f\u001cu\u001c+\u001b\u0019\u001b\u0004NuC]",
         "~$\u0013\u0010\u0000\n~$\u0004L\f\u0005do\u0004R\f\u0010c\u001eV\r]Z",
         float.class,
         "\b!YL*%\b!N\u0010&*\u0012jN\u000e&?\u0015\u001b\u001fQ\u007f",
         ". DxO\u0011. S$C\u001e4kS:C\u000b3\u001a\u0002b\u0011",
         "\u0016\u0000SY9@\b\bI\u0016q@\u0012\u0002QQx[R1W]s\\\u001f\u0000Q]",
         "K|\u0010I\u001cOUt\n\u0006~SRi",
         double.class,
         "\u000f\twW\u0015\"\u0001\u00000_\u00129L\u0001}\u001e)\u0014R\r<l\u0014!'4\u0013J7*\f\u0000\u001dr3// \u001dt,(;^\u0010O=\u0007&=\u001fy\r/\u0018\u0002oB8/[Y\u0003\u0002\u001581\u0001/\u0003\u000e*\u000b\u0004\u001c\r*\u00073X\u0012\bO\u0003\u0007\u0002/~*\u0015$\u001b)x\u0017x[&#\u007fD\u000e\u0000\u0005o_L.\b#kV6",
         "\u0018\u000eO,s,\u0013\u0001^c\u0019/\u0007\rU(",
         "qJH\u000f\t\u007fqJ_S\u0005pk\u0001_M\u0005elp\u000f\u0010Q",
         "Q<T\u0006\u001f,Q<CZ\u0013#KwCD\u00136L\u0006\u0015\u001cK}",
         "2\bXQT\u00172\bO\rX\u0018(CO\u0013X\r/2\u001fN\t",
         "\u0006GyGw\u000f\rHh\b\u0010\r\u0018ChC+",
         "Cm<h;\u0015Lo?{|\u0012P\"\u001a{z\u0012Lo>`z\bmc'h|\b",
         "b\u0015f?\u0018\fm\u0017e,_\u000bqZS1R\u001a[\u001be,U\u001a",
         "5-\rNq2;$JFv)v%\u0007\u0007r% \taiN\u0017\u0019y\u0017Gm)l\u000fgFRi\u0001\tEmm$5=FpS\u001en1EBz+\u00191dpo9\b#K\u0017,\u000f`\u000bd\u0012S\u0005?\u000f\u0012Av)/\u0006`yl.\u0013\u000eSFzl5&N\u0012Y2\b~d\u0011@o;.ekP-a}GBI",
         void.class,
         "\u0001i*XQ=\nf;\u0017<=\n{/",
         "\u0006;Zo\u000fZ\t.\u0002[sx",
         "%\u001f0\u000eV\u0012%\u001f'RZ\u001d?T'LZ\b8%u\u0013\tO",
         "8//c$D3 >,LD=/-",
         "&'Q'\r\u0006&'F{\u0001\t<lFe\u0001\u001c;\u001d\u0016<S]",
         "AR+\u0003[eAR<_Wj[\u0019<AW\u007f\\hm\u001e\u00054",
         "q\u007f<\\\u0005\u0010ow&\u0013x\u0000o",
         "PRTvJ9\r\u0014Lv0dQWRj\\V\u0006\u0010\t7\t\u0001]\u0012W6V=_TRk0",
         "\\6W\u0016Df\u0001pO\u0016>;]3Q\nR\t\r\u007f\tP>g\u000ewL\u0010\u000e/Yw\tm",
         "8Ip\u0005Z9fJfQ&$dUq;\u0018&n@4\u0005Y!1F\r",
         "H\tt\u007f8SB\ti?QOA\u0014oe=}\u0015U1:QFU\u000etxi\u001b\u0013\u0016t\u0002",
         "Ou%5,t_\",r^/Rc\u0002/\"5hx\u0006*9'H\u001f#3.w\ru)<0!4qsq&%\ba-3!N",
         "X\u0015\u0019'U=R\u0004\u0001<d\u0011v\u00002\u0010\u0005(]\u001b^\u001bYzL8<\u0005[\u001ak\u001f\u0007:\u0001{\u000f8\u00043\u0015{k8Y!-\u0018C&3|\u001b\u001a{5\n*\u0019'pF\t}*.|\u001f,;(9k\u0017>\u001d<8m(R\u000b &rG\u0001;\u0016-\u000e;\u0004\u001c4\u0005\\A2\u001a$(x?\u0013x$3R4#A\u000e8U\u0013Rq\\<\n\u0016c*\u00193\u000bA\t \u0016-]x",
         "!c/<Gc.1&${j!'~?\u0017Xqk$i{a-0r=\u0006`75eX",
         "Z*T\b{lL%GK\u0018{^iJWtI\u0003.\u0011\u000b\u0018rJsQJ /\fkQ0v\u007fXyOMwe]n*Pqu\blV\f(xW\u0015JPqgA/QY~~3",
         "F\tZ*\u0001fVI\u0001{zvP\\\u001d-\u0006pV1V(\u0007)PJ\b+\u0011},",
         ".XH>\u000e}sPJ'lw`\u001er\u0015=y\u001e\u000fH\t\ns,QG5\ro\u0002cw0 h\u0010\\\u00128\u0011(\u0000yw) t4[V*%Y#wWn\rn1`\u0016(Um'`\u001f\n\tW\u0007clm7nsOO\n\u0006\u007f\u000bi_\f<K\u0016Wh>\u000f@7wI\f\u0010I\"LUjST\u0006SkU\u0003.<\r\u00167\b*.I.:Pbs\nL1Tp72B,\ni6\n\u001fj\u0012iLS\u00170WtpQQ5\n\u0012",
         "|\u0001G\u0000Iw`VPK//kAW]C\u001d8\u0004\u0006\u0000/+?X\f\\\u0013)y]Q:W%kFN@_#;\r7",
         "K[kBD!PRd[6zWVxRJ|Q;3WK%W@mT]q+",
         "\u0017\u0001H\u0004\u0002\u0019\u0004\u0004\u0018\u000biO\u0006\u0004t\u000b\rA\u000fQJJ\n\u001e\thM\u000bQ[\u0017X\u0005\\Q\u001ej",
         "i|OTh `;S\t\tt8b\u0018\rrX%y]\u0007jp?j4U7)$x\u0004\u001d`)a\u0005",
         "\u0019\u0003!\u0000\u001e^\u0018\u0019$\u0017{F\u001a\u001e*\u000b\u0017tNZsV{BN\u0007q\nG@\b\u0002,l\u001a\u001a\u0012Y,P\u0018\\\u0017\u0004J\rBFL\u0004v\u000f\u0004C\u0011b$\r\u0010O\u0012\u001f%\u0017\u0015Xw",
         "\u0018{+u\u0019M[tb\u0016\u001cPUt5z.\u0007\u0018)k/y\u0004\u0017,/kIL@,j\u0016",
         "*\u0017\u00039\u0005Jx\u000e_`hS$\nX?\u0004arO\u0000dT6-K[a\u000b\bxFX(h",
         "{b.>gN%&&g\u0019\u001b%\u007fg\f\"Nx%\u001fax\u0014y&r6|\u0013+\u001a",
         "K|+/\u0014h\u000by=sm=\u0011$?FVkHqG(\u0015g\u0013?yvQoJA",
         "@]<Z\n,\u0016['\\k#\u001a\\ fPtL9fU\f-D\u0007'RS+}",
         "\bN\u0017\u001a{\u0000\u0007\u001c\u001e\u0002G\t\b\nF\u0019+;XH\u001dGG\u0002^I^\u0015{\u0012\u0000\u000bY~)WZ\u000eMB9\t\u0018\t&\u0011{\u001cZND\u001a\u007f\u000e\u001ev",
         ",\u0019\u001b\u001a=A*\u001cK\u001d\\K=^\u0010@0yi\u001fK\u0019g.>\u0019O_7\u0012.G\rX\\@k\u001d\bL`P5_\u000f'2\u0015oZ\u001b\u001b\"K-]pIg\u0011(ILY9S/\"",
         "|L\fvw+\"O\u001a\"\u000b0$[7%{,M\u0019Opv-}Q\u0018p3P",
         "1UEw:\u0018:QW3\u0002\u001f3\u0015U/n-gQ\u000fw\u0002\u001bg\f\u000e.>\u0019!\tSH",
         "-}6j_V5ow#0\n(j&YQ\u00124P._W\u0013%h$\u0013Z\u0015(gx#\b\u0011wbIr\t\u000btjupO\u000e)\f",
         "Z.ka=vU|by\u0001\u007fZj:bmM\n)k<\u0001t\f)\"n=dRk%\u0005",
         "^\u0005\u0004*4eJ\r\u001f2\u000f3U\u001a>*d5D\u0007\u001d+\u000f%Y\rDtnlE\u0014\u0015M",
         "^S\"~y5UW0:A2\\\u00132&-\u0000\bWh\u007fA8\r\u001fmy#3\t\r)A nTT4}\"(Q\tR",
         "\u000e7Ai\u001fpSqYie-\u000f2Gu\t\u001fXu\u001c(]H\u0003wB)\u0003t\u00011Gte",
         "q|\u0006_o\u000f|,N\u001c\u000b\u001ezn=Jg\u001cLu\u000bW`\u001c\u0017t\u0015SlJ.`\u001dHtq",
         ">9>w\u001dyc1<n\u007fsp\u007f\bl'\u007f\u0011\u001d\u0018]@r27\u0002g={0*ib:P\u001a\u000f(z=x\u00190;]\u001a+9\u0010>%@)\u0018\u0015\u0014#%'\u0013b\u001dE%P\u0001n(q&/\u001f\u000e's3*\u0006/\u001aC3g<\u000b&\\F|\u0006\faW<m\u00175fc\u0016f<03n\u0018_\u001a1\"\u001c\u0013o:(\"$N)\"(Xw\u0002fej2}\rx3S4e\u0019m&ki#\u0001m\\",
         "m\u0012\u0011\u0000\u0014\u007f4\u001a\t\n*j&W\u0001 @tI\u001c*\u0018o0i\n2.CR5G\f1tc;!\u001e'pS7\u001bM\u0011WEE:,(\u0016Qz 3\u0011eci&)WZRwF\u0013;IeA\u0007,\u0003\u0014LJB6YlNd$4\u0007hUg9\u0011\u0013[MJ\u0011/Xd_p724lC[\u001f\u0002iArzBJ\u0003K}d\u0014s\u0011Ebq\u0002\t\u0019C2:{",
         "<nxrenafzk\u0007dr(n$^Ab@%yal/5gt^n\u0002~|F@p2FXZxB\u0015\\\\Xh\\/4FXAA\u0012|| VEf^!@v[?xSKn;\u000f}[B6C\u0002?.}?`;x\"g}dd>R}@k\u0002u/\u007fN]\u0003=|bj=\u0012Ke\u0019kx8\u007fd!6> \u007f\u001ew<>&o\"gb|!\u0004",
         " O\u001c({J<\u0018\u000bc\u001d\u00127\u000f\fuq dJ].\u001d\u0016c\u0016Wt!\u0014%\u0013\n\u0012",
         "\u0004\u007f\u000b\u0012T+Y9\u0013\u0012.v\u0005z\r\u000eBDR=VP\u0011\u0013\t?\bRH/\u000by\r\u000f.",
         "A8U#ub\u0000g\u0001\"\u0016>\u0017\u007fZ(z\f@?\u0005w+[A|K1\u007f>AsK%\u0016",
         "FE(L\u0013\u0002G_-[v\u001aEX#G\u001a(\u0011\u001cz\u001cv\u001e\u0011AxFJ\u001cWD% \u0018\u001eCH&]\u0019\u0004F_C",
         "q:\u0005U?Jzo\u001eOF_yz\fR=H\u0014o\u001cX\u007f\u001c~e\u0013F)%\u007fy\u0011\u0011\u007fOuv\u000fGF",
         "Dw_\u00163AK%V\u000e\u000fHD3\u000e\u0015cz\u0012tSM6-Fs\u001eM7OMw\f\t\u000f",
         "\",\u0002s\u0019L4#\u00110z[&o\u001c,\u0016iv)AuK>'j\u001a0\u0000\u0006z,\u00020zP*x\u0010.\u0007Q0}\u0007KC\u0000sn\u0001{\u000bWs+|",
         "\u0001\nc\u0010VxAPo\u0002(~\u0015LG\u0013Om\u0015[c\bOw4Wz\u0000IwxVq\u0019Zu\u0006[!Q\u0019\u0011",
         "\u0012,0$,LEr05H]Ex'\u0010s\u000b\u001c!_zuZ\u001cda:pL@\u001d",
         "=\u001c-oX\u0003|Cyn;_k[\"dWm8\u001ez2;\u00038\u001f?~\u000bKo\u001fz\u0003",
         "\r&m:''\u0006\"\u007f~\u001f \u000ff}bs\u0012[\"'4\u001f*^j\"=}!Zxf\u0005",
         "\u0016?>N\u0018KKy&Nb\u0016\u0017:8R\u000e$@ze\f_s\u0006/(L\u001e\t\u001c8 \rb",
         "\u001cVY\u0011\u001e(\nYJR}?\u0018\u0015GN\u0011\rLY\u001e\u0010GZ\u001fQ\u001aG\u0006+\u000f\u0011A\u0016}",
         "6.\u0005^s\u000b9|\fFO\u00026jT]#0`(\b\u0007rg5-\u000bB$[%sIEO",
         "\b\u00008\u001f\n5S\\:B77YA\"D[\u0005\t\rz\u001d\u000eR\u000e\\&\u0018\u000b?YX!J7",
         ";VyU\u0018\u00154\u0004pM$\u001c;\u0012(VH.hVv\n$\u0017mQ0Z\u0018\u00073\u001371",
         "3\nM0l\u001e<XD(P\u00173N\u001c3<%c\u0003MjPO:V\u001754\u0019<M\u0011T*N.\b\u001ai6\u00199C|",
         "K\u0011\u001e{\n7\u001e\u0017\t{z0\u0019V\u0015,\u0016\u0002K\u0012O{zlJ\u0012\b6J$\u001d\u0012MK",
         "?t\u0018\u0004R\u00040&\u0011\u001cn\r?0I\u0007\u0002?lt\u0012Zn\u0006isQ\u000bR\u001671V`",
         "2(llL\u00169,~(t\u00110h|4\u0018#d,&kt\u001bad#k\u0016\u0010evgS\u001bH-+$1\u0010L?o\u001c",
         "UGW'5BZ\u0015^?\tKU\u0003\u0006$ey\u0006GX|\t@\u0003@\u001e(5P]\u0002\u0019C"
      };
      g = var4;
      String[] var5 = new String[98];
      var5[1] = "java/lang/Boolean";
      var5[17] = "java/lang/Long";
      var5[18] = "java/lang/Integer";
      var5[21] = "java/lang/Float";
      var5[26] = "java/lang/Double";
      var5[36] = "java/lang/Void";
      h = var5;
   }
}
