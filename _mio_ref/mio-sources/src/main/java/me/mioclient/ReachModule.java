package me.mioclient;

import java.util.List;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.block.entity.BedBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.BoatItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

public class ReachModule extends Module {
   private static FastPlaceModule m$$v27MIjLIdjA1njEBFSd7PgxzNsMz3uq9j8twJzzYTWmLFPel60tXGoOYq1MBmUg4ESKGOtHjp2gy6xteMuIyNa6JWYEjBdgQN;
   private static NoInteractModule m$$X0OnsN9UMHM2Ip6eW1ULUWMXReCJ3gBBRQCO1ZCiJVtMORCEDr3oGTA9wd2tFeEmIZEinWrTk9Po4Bljg0IRaOsaZYTHNQUJe;
   private static FreeLookModule freelook;
   private static boolean m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh = false;
   public MioType0042 m$$9NSeTP4bPnYOONoyae8QEYzHgktON58Q0O1GrMEGZEGWluEiVUmNjEDNeGcLLAZfAAq8LFsi3PQuBvEfYs7akJu9qJQMigYpN;
   public MioType0042 m$$WRdXIe94TSz1Aa2AJwe5ZpXI3YQWho5pHw6VXP4Zi4AL0823lExa94f1Wv5Qtj55hrVicdmcetOzsFTZq0yRv4j5X4YrdR22D;
   private MioType0042 m$$QFFMo5G1Ni61KiZhj05QN8E7WC2gfENL4Qd5tWYkck2jgBxbdnClWoSIHpur5eu9kbGJNxXSaXutUtWU75DGFO9Qb11Hey1Cw;
   public MioType0042 m$$tnEMFazFcaXL54zH2OoXJ8Hyjhy4vTIFizcL9vu22gyc0xCBDpTfBT84eViD68vbvj9KypBkqOwD57IY3RfRcN4YtpoliTRFV;
   public MioType0042 m$$G9NvQwRJIADG4iCOpwTCremLunHusRwVP9g6bUMcunyKWGwhyKASrChqLMXZvJs6KdR3k7gVYRLEue0IlwfE5qaLB4lrXxppk;
   private MioType0042 m$$o0BJfpvsVRUz9P8o19HQ3Gbr0gpf7nDyqRTewXMm0qsAQpGifWPVlfWLZg1TDLYRZtW9AJAPoZgpnczwU0EfJh0UHnjXcutQP;
   private MioType0042 m$$0fPU8Yf6wKFnh8pzfJD5CYEDNnY6nQLMcCDGZPOg1braA21oa5WnxSSYcMy0mOYjvUdy04xx9Y4RatK0dD8lHM5N4DvD8sM7V;
   private MioType0042 m$$x55a0mnwaNi7XoQkBpHtKF6tpZO21ZKCFuYIY7Cs4hq979szYMpqKdGFVNUzty3AfzVESqtDH155rJ9Pi2DhtdAJQKCKbfkHm;
   private MioType0042 m$$OeBAIwury6VKHfkd19TgIcrRKuG9MOOZEVTV0pc9h3iEzM6TyyOY27EIeBoTiY6HCP1ab01txLdLkpRIvL3cs03BH0RNZf0Pf;
   private MioType0042 m$$pxB3ssscvkqdSjwzCMQQR18hgTwYiSPjFSrMu3uxUscJ8UmCa2kSi75SZ8zwUvHvrJ730h2xpKm0XkcPgebFCvrTmUSDCCZ4o;
   private MioType0042 m$$QI6nnhW1ccaUkgVWg7VuH4uZ7lwg6VIGfgx7dZlCP5OsilmzcLj3kdu0NZV9yCqK8LrsCZTzw9k7ct5915qezzA7HRRe1Pf2t;
   private MioType0042 m$$eNzcurCTqxPyDsQgDeMiIFwfXgHSaODZJgW52JmVG4AL3Z9SD3KXiUHHT3sHptVR5HIiWCAkr5YHcQQNJCPdq41hfT5iS5uJL;
   private BlockHitResult m$$Stn92AcCST2HWAw8SpG08yQsaGOVri4mRBIIybWiv4aQ3yIrALqk7hz0A5ltEDEAGmGUWq6ygV1Bla5G5tXmz0ryCDmdmffeB;
   private int m$$1t7UmRIqiwp2CoMzr0dRKG0050aKOPyjRxpIrlBerejpJdnpEO9cgF3IC6kZUNcidOIMKGKkeBUYajC8le3Kljy3rPkUCeNew;
   private static int protectionSeed = 1679035823;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ReachModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.EXPLOIT);
      ReachModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var4 = 11325847;
      boolean var3 = false;
      ReachModule var2 = this;
      var2.setDrawn(var3, var4);
   }

   public boolean m$$hchrUoASlI6CKPEAdZaH6NywyOSLfcZV77P4SwmNVhlOkIByScdrZAGkvsKo2qQ64qCIEET2eW0Tt9gKBn27rUAszHQIBQOol(int var1) {
      ReachModule var4 = this;
      if (var4.isToggled()) {
         MioType0042 var5 = this.m$$0fPU8Yf6wKFnh8pzfJD5CYEDNnY6nQLMcCDGZPOg1braA21oa5WnxSSYcMy0mOYjvUdy04xx9Y4RatK0dD8lHM5N4DvD8sM7V;
         Boolean var6 = (Boolean)var5.getValue();
         if (var6) {
            if (m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh) {
               return false;
            }

            MioType0042 var7 = this.m$$eNzcurCTqxPyDsQgDeMiIFwfXgHSaODZJgW52JmVG4AL3Z9SD3KXiUHHT3sHptVR5HIiWCAkr5YHcQQNJCPdq41hfT5iS5uJL;
            Boolean var8 = (Boolean)var7.getValue();
            if (var8) {
               return true;
            }

            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ItemStack var2 = ((LivingEntity)var9).getMainHandStack();
            ComponentType var11 = DataComponentTypes.FOOD;
            ItemStack var10 = var2;
            boolean var3 = ((ComponentHolder)var10).contains(var11);
            if (var3) {
               MioType0042 var12 = this.m$$OeBAIwury6VKHfkd19TgIcrRKuG9MOOZEVTV0pc9h3iEzM6TyyOY27EIeBoTiY6HCP1ab01txLdLkpRIvL3cs03BH0RNZf0Pf;
               Boolean var13 = (Boolean)var12.getValue();
               if (var13) {
                  return true;
               }
            }

            MioType0042 var14 = this.m$$pxB3ssscvkqdSjwzCMQQR18hgTwYiSPjFSrMu3uxUscJ8UmCa2kSi75SZ8zwUvHvrJ730h2xpKm0XkcPgebFCvrTmUSDCCZ4o;
            Boolean var15 = (Boolean)var14.getValue();
            if (var15) {
               Item var17 = Items.END_CRYSTAL;
               ItemStack var16 = var2;
               if (var16.isOf(var17)) {
                  return true;
               }
            }

            MioType0042 var18 = this.m$$QI6nnhW1ccaUkgVWg7VuH4uZ7lwg6VIGfgx7dZlCP5OsilmzcLj3kdu0NZV9yCqK8LrsCZTzw9k7ct5915qezzA7HRRe1Pf2t;
            Boolean var19 = (Boolean)var18.getValue();
            if (var19) {
               Item var21 = Items.TOTEM_OF_UNDYING;
               ItemStack var20 = var2;
               if (var20.isOf(var21)) {
                  return true;
               }
            }

            MioType0042 var22 = this.m$$x55a0mnwaNi7XoQkBpHtKF6tpZO21ZKCFuYIY7Cs4hq979szYMpqKdGFVNUzty3AfzVESqtDH155rJ9Pi2DhtdAJQKCKbfkHm;
            Boolean var23 = (Boolean)var22.getValue();
            if (var23) {
               int var25 = ((501318689 + var1 >>> 15 | 501318689 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
               ItemStack var24 = var2;
               if (MioType0373.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var24, var25)) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType0042 var4 = this.m$$QFFMo5G1Ni61KiZhj05QN8E7WC2gfENL4Qd5tWYkck2jgBxbdnClWoSIHpur5eu9kbGJNxXSaXutUtWU75DGFO9Qb11Hey1Cw;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         MioType1552.MioType1555 var6 = var1;
         if (var6.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInteractBlockC2SPacket var2
            )
          {
            ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInteractBlockC2SPacket var7 = var2;
            Hand var9 = var7.getHand();
            ClientPlayerEntity var8 = var10000;
            ItemStack var10 = ((LivingEntity)var8).getStackInHand(var9);
            if (var10.getItem() instanceof BoatItem) {
               MioType1552.MioType1555 var11 = var1;
               var11.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            }
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(@NotNull MioType0469 var1) {
      MioType0469 var5 = var1;
      BlockHitResult var6 = var5.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
      BlockPos var2 = var6.getBlockPos();
      MioType0042 var7 = this.m$$tnEMFazFcaXL54zH2OoXJ8Hyjhy4vTIFizcL9vu22gyc0xCBDpTfBT84eViD68vbvj9KypBkqOwD57IY3RfRcN4YtpoliTRFV;
      Boolean var8 = (Boolean)var7.getValue();
      if (var8) {
         BlockPos var10 = var2;
         ClientWorld var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var11 = ((World)var9).getBlockState(var10);
         if (((AbstractBlockState)var11).getBlock() instanceof FluidBlock) {
            int var14 = -2107426271;
            BlockPos var13 = var2;
            ReachModule var12 = this;
            Direction var3 = var12.m$$OAJeKimWntwdeHKCMkJRhNlDq3bhz0P8PPjtKdgUhZokmwQSp1xSM5Sq72dODEerIWrsSccbuhsOvao2ZUU0LGuz90pc9HAZm(var13, var14);
            if (var3 != null) {
               Direction var16 = var3;
               BlockPos var15 = var2;
               BlockPos var17 = var15.offset(var16);
               Vec3d var10002 = var17.toCenterPos();
               Direction var18 = var3;
               Direction var10003 = var18.getOpposite();
               long var19 = 4602678819172646912L;
               double var23 = 0.5;
               Direction var22 = var10003;
               Vec3d var21 = var10002;
               var10002 = var21.offset(var22, var23);
               Direction var25 = var3;
               var10003 = var25.getOpposite();
               Direction var27 = var3;
               BlockPos var26 = var2;
               BlockHitResult var73 = new BlockHitResult(var10002, var10003, var26.offset(var27), false);
               MioType0042 var28 = this.m$$o0BJfpvsVRUz9P8o19HQ3Gbr0gpf7nDyqRTewXMm0qsAQpGifWPVlfWLZg1TDLYRZtW9AJAPoZgpnczwU0EfJh0UHnjXcutQP;
               Boolean var29 = (Boolean)var28.getValue();
               if (var29) {
                  int var30 = 711019043;
                  MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var30);
                  MioType0469 var31 = var1;
                  Hand var78 = var31.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
                  int var33 = 235895651;
                  Hand var32 = var78;
                  var78 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var32, var33);
                  BlockHitResult var35 = var73;
                  Hand var34 = var78;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var34, var35);
                  int var36 = 711019043;
                  MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var36);
               } else {
                  MioType0469 var37 = var1;
                  Hand var80 = var37.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
                  BlockHitResult var39 = var73;
                  Hand var38 = var80;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var38, var39);
               }

               MioType0469 var40 = var1;
               var40.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
               return;
            }

            MioType0042 var41 = this.m$$o0BJfpvsVRUz9P8o19HQ3Gbr0gpf7nDyqRTewXMm0qsAQpGifWPVlfWLZg1TDLYRZtW9AJAPoZgpnczwU0EfJh0UHnjXcutQP;
            Boolean var42 = (Boolean)var41.getValue();
            if (var42) {
               int var43 = 711019043;
               MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var43);
               MioType0469 var44 = var1;
               Hand var10000 = var44.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
               int var46 = 235895651;
               Hand var45 = var10000;
               var10000 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var45, var46);
               MioType0469 var47 = var1;
               BlockHitResult var49 = var47.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
               Hand var48 = var10000;
               MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var48, var49);
               int var50 = 711019043;
               MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var50);
               MioType0469 var51 = var1;
               var51.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            }
         }
      }

      MioType0042 var52 = this.m$$WRdXIe94TSz1Aa2AJwe5ZpXI3YQWho5pHw6VXP4Zi4AL0823lExa94f1Wv5Qtj55hrVicdmcetOzsFTZq0yRv4j5X4YrdR22D;
      Boolean var53 = (Boolean)var52.getValue();
      if (var53) {
         BlockHitResult var54 = this.m$$Stn92AcCST2HWAw8SpG08yQsaGOVri4mRBIIybWiv4aQ3yIrALqk7hz0A5ltEDEAGmGUWq6ygV1Bla5G5tXmz0ryCDmdmffeB;
         if (var54.getType() != Type.MISS) {
            MioType0469 var55 = var1;
            var55.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            int var56 = -1144866197;
            Hand var72 = NoInteractModule.m$$Qm9Yz3cwAXR10Hd3qPifcSvmjr0SmfE7w96DWNHcMeQS69HZt1YhTDQLoewbIFLBKTA4sPyFzBXbjm6gw808kM6iOUyvepU34(var56);
            Hand var58 = var72;
            ClientPlayerEntity var57 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ItemStack var4 = ((LivingEntity)var57).getStackInHand(var58);
            NoInteractModule var75 = (NoInteractModule)NativeBridge.module(NoInteractModule.class);
            BlockHitResult var59 = this.m$$Stn92AcCST2HWAw8SpG08yQsaGOVri4mRBIIybWiv4aQ3yIrALqk7hz0A5ltEDEAGmGUWq6ygV1Bla5G5tXmz0ryCDmdmffeB;
            BlockPos var62 = var59.getBlockPos();
            ItemStack var61 = var4;
            NoInteractModule var60 = var75;
            if (var60.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var61, var62)) {
               Hand var65 = var72;
               ClientPlayerEntity var64 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ClientPlayerInteractionManager var63 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
               var63.interactItem((PlayerEntity)var64, var65);
            } else {
               MioType0469 var66 = var1;
               Hand var76 = var66.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
               BlockHitResult var68 = this.m$$Stn92AcCST2HWAw8SpG08yQsaGOVri4mRBIIybWiv4aQ3yIrALqk7hz0A5ltEDEAGmGUWq6ygV1Bla5G5tXmz0ryCDmdmffeB;
               Hand var67 = var76;
               MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var67, var68);
               ClientPlayerEntity var77 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               MioType0469 var69 = var1;
               Hand var71 = var69.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
               ClientPlayerEntity var70 = var77;
               var70.swingHand(var71);
            }

            return;
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1257 var1) {
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var2 = ((PlayerEntity)var9).getBlockInteractionRange();
      MioType0042 var10 = this.m$$WRdXIe94TSz1Aa2AJwe5ZpXI3YQWho5pHw6VXP4Zi4AL0823lExa94f1Wv5Qtj55hrVicdmcetOzsFTZq0yRv4j5X4YrdR22D;
      Boolean var11 = (Boolean)var10.getValue();
      if (var11) {
         GameRenderer var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var13 = var12.getCamera();
         Vec3d var4 = var13.getCameraPos();
         GameRenderer var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var15 = var14.getCamera();
         float var10000 = var15.getPitch();
         GameRenderer var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var17 = var16.getCamera();
         float var19 = var17.getYaw();
         float var18 = var10000;
         Vec3d var5 = Vec3d.fromPolar(var18, var19);
         double var21 = var2;
         Vec3d var20 = var5;
         Vec3d var24 = var20.multiply(var21);
         Vec3d var23 = var4;
         var5 = var23.add(var24);
         MioType0462.MioType0463 var75 = new MioType0462.MioType0463(var4, var5);
         MioContract1705 var26 = (var1x, var2x) -> {
            int var5x = 1138392963;
            BlockPos var4x = var1x;
            ReachModule var3 = this;
            return var3.m$$6nzajOCqGH5wOdNjVV06fhcELsJnULNjwu6IUzH9Q5qCLD0psJwPKSCF76Aww8NOSDFYq0bzgGE0iV3AVhiUQdLZTzMiG5Qad(var4x, var5x)
               ? MioEnum0359.IGNORE
               : MioEnum0359.SOLID;
         };
         MioType0462.MioType0463 var25 = var75;
         MioType0462.MioType0463 var27 = var25.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26);
         MioType0462 var6 = var27.m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR();
         MioType0462 var28 = var6;
         this.m$$Stn92AcCST2HWAw8SpG08yQsaGOVri4mRBIIybWiv4aQ3yIrALqk7hz0A5ltEDEAGmGUWq6ygV1Bla5G5tXmz0ryCDmdmffeB = MioType0744.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var28
         );
      }

      MioType0042 var29 = this.m$$G9NvQwRJIADG4iCOpwTCremLunHusRwVP9g6bUMcunyKWGwhyKASrChqLMXZvJs6KdR3k7gVYRLEue0IlwfE5qaLB4lrXxppk;
      Boolean var30 = (Boolean)var29.getValue();
      if (var30) {
         if (this.m$$1t7UmRIqiwp2CoMzr0dRKG0050aKOPyjRxpIrlBerejpJdnpEO9cgF3IC6kZUNcidOIMKGKkeBUYajC8le3Kljy3rPkUCeNew > 0) {
            this.m$$1t7UmRIqiwp2CoMzr0dRKG0050aKOPyjRxpIrlBerejpJdnpEO9cgF3IC6kZUNcidOIMKGKkeBUYajC8le3Kljy3rPkUCeNew--;
         }

         ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ItemStack var76 = ((LivingEntity)var31).getMainHandStack();
         ComponentType var33 = DataComponentTypes.FOOD;
         ItemStack var32 = var76;
         if (!((ComponentHolder)var32).contains(var33)) {
            ClientPlayerEntity var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!var34.isUsingItem()) {
               ReachModule var35 = this;
               if (!var35.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
                  KeyBinding var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.useKey;
                  if (var36.isPressed() && this.m$$1t7UmRIqiwp2CoMzr0dRKG0050aKOPyjRxpIrlBerejpJdnpEO9cgF3IC6kZUNcidOIMKGKkeBUYajC8le3Kljy3rPkUCeNew == 0) {
                     int var37 = -470244296;
                     if (m$$NLML0WTrKF4nOfdOHCHVW8aEY5OAJsb3q03Vg15BEAHhZ8RkmHzC1o24sw0o8CNwWngXJICzFXXgSH15bD5FUXxI7Hx72pK4g(var37) instanceof BlockHitResult var73
                        )
                      {
                        ClientWorld var77 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                        BlockHitResult var38 = var73;
                        BlockPos var40 = var38.getBlockPos();
                        ClientWorld var39 = var77;
                        BlockState var41 = ((World)var39).getBlockState(var40);
                        if (((AbstractBlockState)var41).isAir()) {
                           Hand var74 = null;
                           ClientPlayerEntity var42 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           ItemStack var43 = ((LivingEntity)var42).getMainHandStack();
                           if (var43.getItem() instanceof BlockItem) {
                              var74 = Hand.MAIN_HAND;
                           } else {
                              ClientPlayerEntity var44 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              ItemStack var45 = ((LivingEntity)var44).getOffHandStack();
                              if (var45.getItem() instanceof BlockItem) {
                                 var74 = Hand.OFF_HAND;
                              }
                           }

                           if (var74 == null) {
                              return;
                           }

                           MioType0042 var46 = this.m$$o0BJfpvsVRUz9P8o19HQ3Gbr0gpf7nDyqRTewXMm0qsAQpGifWPVlfWLZg1TDLYRZtW9AJAPoZgpnczwU0EfJh0UHnjXcutQP;
                           Boolean var47 = (Boolean)var46.getValue();
                           boolean var7;
                           if (!var47) {
                              BlockHitResult var48 = var73;
                              BlockPos var78 = var48.getBlockPos();
                              Hand var52 = var74;
                              boolean var51 = true;
                              Object var50 = null;
                              BlockPos var49 = var78;
                              var7 = MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 var49, (Direction)var50, var51, var52
                              );
                           } else {
                              int var53 = 711019043;
                              MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var53);
                              BlockHitResult var54 = var73;
                              BlockPos var79 = var54.getBlockPos();
                              int var56 = 235895651;
                              Hand var55 = var74;
                              Hand var60 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                                 var55, var56
                              );
                              boolean var59 = true;
                              Object var58 = null;
                              BlockPos var57 = var79;
                              var7 = MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                 var57, (Direction)var58, var59, var60
                              );
                              int var61 = 711019043;
                              MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var61);
                           }

                           if (var7) {
                              boolean var80;
label58: {
                                 label57: {
                                    FastPlaceModule var62 = (FastPlaceModule)NativeBridge.module(FastPlaceModule.class);
                                    if (var62.isToggled()) {
                                       MioType0042 var63 = ((FastPlaceModule)NativeBridge.module(FastPlaceModule.class)).m$$hnuosjL3dsY74VAfc17cuOVFFKRpmSe4A1x4iCxyT5hu4YRH1e8ZfTAHmeowSUY9i8C7MoU2ioRZze0t2xE91sehT4wF3tNDF;
                                       Boolean var64 = (Boolean)var63.getValue();
                                       if (var64) {
                                          break label57;
                                       }

                                       MioType0042 var65 = ((FastPlaceModule)NativeBridge.module(FastPlaceModule.class)).m$$5O3BWm30Jnj5h5OFOlOhvg3WUk9ZlvOc3WghZU3iGdd4rwtPSbtVUkkvYcGUtOgwJu7k3Ixnkdu6KwXxr6dMdRRy4Zk4dq4XM;
                                       Boolean var66 = (Boolean)var65.getValue();
                                       if (var66) {
                                          break label57;
                                       }
                                    }

                                    var80 = false;
                                    break label58;
                                 }

                                 var80 = true;
                              }

                              boolean var8 = var80;
                              int var10001;
                              if (var8) {
                                 MioType0042 var67 = ((FastPlaceModule)NativeBridge.module(FastPlaceModule.class)).m$$im4dC3pElLOgLFNu3kmRJy1lj05uoTcl2b28XjbHxf8IW1NCfFX2CCEnSDP5oI3MoxORb4Qfxw7PLVrrC4sUbFl1N4kYC0igb;
                                 Integer var68 = (Integer)var67.getValue();
                                 var10001 = var68;
                              } else {
                                 var10001 = 4;
                              }

                              this.m$$1t7UmRIqiwp2CoMzr0dRKG0050aKOPyjRxpIrlBerejpJdnpEO9cgF3IC6kZUNcidOIMKGKkeBUYajC8le3Kljy3rPkUCeNew = var10001;
                              Hand var70 = var74;
                              ClientPlayerEntity var69 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                              var69.swingHand(var70);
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

   public static HitResult m$$NLML0WTrKF4nOfdOHCHVW8aEY5OAJsb3q03Vg15BEAHhZ8RkmHzC1o24sw0o8CNwWngXJICzFXXgSH15bD5FUXxI7Hx72pK4g(int var0) {
      float var1;
      Vec3d var2;
      float var3;
      float var4;
      label12: {
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var1 = (float)((PlayerEntity)var6).getBlockInteractionRange();
         GameRenderer var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var8 = var7.getCamera();
         var2 = var8.getCameraPos();
         GameRenderer var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var10 = var9.getCamera();
         var3 = var10.getYaw();
         GameRenderer var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var12 = var11.getCamera();
         var4 = var12.getPitch();
         FreeLookModule var13 = (FreeLookModule)NativeBridge.module(FreeLookModule.class);
         if (!var13.isToggled()) {
            GameOptions var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
            Perspective var15 = var14.getPerspective();
            if (var15.isFirstPerson()) {
               break label12;
            }
         }

         float var5 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
         float var17 = var5;
         ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10000 = ((Entity)var16).getLerpedPos(var17);
         ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10002 = ((Entity)var18).getHeight();
         double var24 = 0.0;
         double var22 = var10002;
         double var20 = 0.0;
         Vec3d var19 = var10000;
         var2 = var19.add(var20, var22, var24);
         float var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastYaw;
         ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var29 = ((Entity)var26).getYaw();
         float var28 = var10001;
         float var27 = var5;
         var3 = MathHelper.lerp(var27, var28, var29);
         var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastPitch;
         ClientPlayerEntity var30 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var33 = ((Entity)var30).getPitch();
         float var32 = var10001;
         float var31 = var5;
         var4 = MathHelper.lerp(var31, var32, var33);
      }

      float var37 = var1;
      float var36 = var4;
      float var35 = var3;
      Vec3d var34 = var2;
      return MioType0744.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var34, var35, var36, var37);
   }

   private Direction m$$OAJeKimWntwdeHKCMkJRhNlDq3bhz0P8PPjtKdgUhZokmwQSp1xSM5Sq72dODEerIWrsSccbuhsOvao2ZUU0LGuz90pc9HAZm(BlockPos var1, int var2) {
      Direction var3 = null;
      int var4 = 0;

      for (Direction var8 : Direction.values()) {
         int var9 = 0;
         ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         Direction var11 = var8;
         BlockPos var10 = var1;
         BlockPos var13 = var10.offset(var11);
         ClientWorld var12 = var10000;
         BlockState var14 = ((World)var12).getBlockState(var13);
         if (!((AbstractBlockState)var14).isReplaceable()) {
            var9 += 2;
            Direction var16 = var8;
            BlockPos var15 = var1;
            BlockPos var17 = var15.offset(var16);
            List var21 = MioType1431.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var17);
            Direction var18 = var8;
            Direction var20 = var18.getOpposite();
            List var19 = var21;
            if (var19.contains(var20)) {
               var9++;
            }
         }

         if (var9 > var4) {
            var4 = var9;
            var3 = var8;
         }
      }

      return var3;
   }

   private boolean m$$6nzajOCqGH5wOdNjVV06fhcELsJnULNjwu6IUzH9Q5qCLD0psJwPKSCF76Aww8NOSDFYq0bzgGE0iV3AVhiUQdLZTzMiG5Qad(BlockPos var1, int var2) {
      BlockPos var5 = var1;
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockEntity var3 = ((World)var4).getBlockEntity(var5);
      return var3 == null ? true : var3 instanceof BedBlockEntity || var3 instanceof SignBlockEntity;
   }

   public BlockHitResult m$$lBvOnNy4PVEa7P6XaiO1uVvJH61QM8CTVHuNtzVachSmqP4zKV0tqcgiwnYmUaEuxVJXDtKGiMoMyIgqzmG4ooDayPLZOjpYE(int var1) {
      return this.m$$Stn92AcCST2HWAw8SpG08yQsaGOVri4mRBIIybWiv4aQ3yIrALqk7hz0A5ltEDEAGmGUWq6ygV1Bla5G5tXmz0ryCDmdmffeB;
   }

   public static void m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(boolean var0, int var1) {
      m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh = var0;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "a\u00be\u00ac<\u001b\u00aa\u00acb|(\u00c4&h?C\u00a65~\u0083\u00e0qQ\u00b5\u001a\u00ca\u00d7w<\u00c1/r\u00cc\u00cd\u0010\u00f1#\u00b0\u00f2\u00e7\u00e7\u0088\u00b49\u0012\u00a1\u00ea\u00d30\u00f2LnOEA\u00f7\u0011\u0098\u00b79\u0007\u00aa",
         "\u00f2\u0080'\u00ba\u00c1"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -4154558512491617023L,
         -2682543367336653657L,
         1126860978529465603L,
         5291173393197503625L,
         229819787425512366L,
         -3164284013378841793L,
         -5830600416548399885L,
         8815430106720638035L,
         -3276401856842293266L,
         -5053429245733412744L,
         8390851125546674143L,
         8179767270194498736L,
         -2742812167549016767L,
         -2915006361204941329L,
         7765696282651233552L,
         -8660356654636478540L,
         6523367271552361754L,
         3659080785302227157L,
         -3441346698371501471L,
         7309234874396256360L,
         -5085660843479094798L,
         -2603426600439293093L,
         2098102672143690159L,
         -7574395600887834218L,
         3911128674321893727L,
         -8690105173703723564L,
         -7894593860535052842L,
         1135937848851400935L,
         3427541112198637709L,
         -4696781016434060494L,
         -8642958211846163965L,
         1830514914591307577L,
         -67006006221654742L,
         -6944074118471657033L,
         9072081105028551154L,
         8465803393726051113L,
         5982019380442695401L,
         -2628999749469641597L,
         -2530002107083515726L,
         -2233380061016062342L,
         -6795035541625835073L,
         -2168546427887434649L,
         -5823722588898905339L,
         1106740009904722134L,
         7134133898638401201L,
         -9165621170173475509L,
         1771323675920418317L,
         8764322751220575307L,
         -3183766543628055017L,
         -3170932543834126018L
      };
      g = var2;
      Integer[] var3 = new Integer[50];
      h = var3;
      long[] var4 = new long[]{2759368119312568564L, 5071753015060644401L, -3578434452135037694L, 7630912612831467254L};
      i = var4;
      Long[] var5 = new Long[4];
      j = var5;
      Object[] var6 = new Object[]{
         "8mN]ll6d\tUkw{eD\u0014@@\"M\u0005\\N5\u001ae%\u0003iD:l1VK;cO\u0004[|R'?\u0017D0m7{\bfLF\u001bn\u0006wGL\u0017?\u0015ZGL\rL\u0007ZdP&i4wDT\u0010\u007f\t\bHJ\u0004j\u000bqO4go\bf3Z!X*\\bea]W}If\u00011%}D",
         long.class,
         int.class,
         "3>\u000e\u0002'181\u001fMK263\u001d\u0002g",
         boolean.class,
         "&U;\u0018_M(\\|\u0010XVe]1Q\u0007o\u001dB&\u0010|x,ha8`H*\bA7f\u0014(XW,DZ\b\u0007TLsX\u000eTC\u0006[N>e@0PDy\u0004PEXS'\u0001v\u0006Z\u0015:\u0004A9\u0003`9}\"\u001dDu\u0002\u0001q\fqV\u0007uE\u0007Oe\u001c|g'[F}Tx0YJ\u000f\bmB_",
         void.class,
         "[RyY!KU[>Q&P\u0018Zs\u0010;KaV Q+\u001c\u0007_!c\u001e\u0013Xg\u0003@=et\u00073M?h\u000eE$B$A_\u007ffD!\u0017zu\u0000V\u0001J\u0007\u000e1\u0007yn_D\u0007u\u001fHeN\rG8vXU\u001aS%Eo\u0006d\f\u0010\u0013\u0000y\u0011\u0005\u0010\u0015oF\u0002x2V^z\"@=p\u0002UeRp",
         "\u0014\u000e\\sME\u0014\u000eK/AJ\u000eEK1A_\t4\u001ah\u0019\u001a",
         "\u001e,\u000fM:'\u001e,\u0018\u00116(\u0004g\u0018\u000f6=\u0003\u0016I[o{",
         "\u00078\bmG/\u00078\u001f1K \u001ds\u001f/K5\u001a\u0002Mq\u001c~",
         "/p(IZ~/p?\u0015Vq5;?\u000bVd2JkS\u0001",
         "1dx\u0012\u007f\u00121doNs\u001d+/oPs\b,^=\u000b+B",
         "\"<\u0004l\u0001C,5Cd\u0006Xa4\u000e%X{\u0001\u0003^[[M\n3\u0013v[\u0015}kBj$V%)~O>C|\u001cbF \\=>YO\u001bE6\u0014fb\u0001a\u0015)At2Bw1\u001ar\\D\u000b5\u0018P\ty;\rl5)G\u0000:Nq.\u001e\u0015\nrD0|\u0006\u0001\u0013G!g\u0000a\u001cf\u0019T\"6MH\f",
         "\u0010\u0002k\u0016\u0005G\u001b\rzYdI\u0010\u0006~\u0003",
         "-\rM\u0011\t\u0013-\rZM\u0005\u001c7FZS\u0005\t07\b\b]H",
         "UmQp+1UmF,'>O&F2'+HW\u0017msh",
         "cRKT \u0004cR\\\b,\u000by\u0019\\\u0016,\u001e~h\rLu]",
         "\u001ac}f3\u0004\u0004kg)Q\u0018\u0003v",
         "/!+\u001c\u0014\u0007/!<@\u0018\b5j<^\u0018\u001d2\u001bm\u0001JV",
         "v\u0004\u0007W|;v\u0004\u0010\u000bp4lO\u0010\u0015p!k>EJ)",
         "ef!A\u0019:SC!A\u000ef_L;\n\u000ex_Y<{_'\u000b\u001at",
         "\u000552\u0006Z*\u000b<u\u000e]1F=8O\\2\u0010'$[\u0001\u001f\u0003\u0018o\u0005v5\u0010<j\u0013\u00077\u001ch\u007f(}\n\u0012\u0011Y\"G\u0000\u000b<z\u0012J'*2D\\Zt\u000b?s\u0001P+\u0019`q.qtZ=]\u0007w+Y;Z_x$8>i\u0018A2'\u0018^)X\u000f\t\u0005,\u001f\u0001\rYin\u000eI\u0012\u0010*w'@",
         "|=\u001a\u0019%\u0011r4]\u0011\"\n?5\u0010P\r.\"iv2$\u001cC`z1|\u001d\u007f\u000fM\u001c\"Mda@8\u001b\u001d]4V&(\u0012$0\u007fB60\u007f4P\fx*R7V\u0006yHZ7L\u0010\"\u0015Y\u0015z&\"\u000b)mE\u0013\u0006Kr\u0013\u0003$yN`\u000b\u0003>\u000f\u000e)\u0019[5\u001e\rI,Y7)J&4\f\"\u0014",
         "B^iP\u0011@B^~\f\u001dOX\u0015~\u0012\u001dZ_d/KD\u001f",
         "#|>Je0-uyBb+`t4\u0003H\r:^|on1!V\"aYj;_E\u0013\u007f\u001d\u001fz&`5m\u001aaS\u0014i8:(\u007fn4\r\u001cI]Ajj4t\\``j)wwDu+\u0000TVfU*\"RuCi(\bAZKa\u0005'ru`:\t$nfCd\u0017\u0018HY]^0|z#p:",
         "\u0014\u0018`D{\u0005\u0014\u0018w\u0018w\n\u000eSw\u0006w\u001f\t\"-Y%]",
         "\u0013/\u000fah`\u0013/\u0018=do\td\u0018#dz\u000e\u0015O~==",
         float.class,
         "Y0qd:KY0f86DC{f&6QD\n6{b",
         "\u001a&;\u0013D\u001b\u001a&,OH\u0014\u0000m,QH\u0001\u0007\u001cz\t\u0010J",
         "v~\u001f->\u001fv~\bq2\u0010l5\bo2\u0005kDX6`D",
         "8\u0010\u001eA\\46\u0019YI[/{\u0018\u0014\bdk\u000f\u0019^y\f\u001e\u0001Arum,\u0016\u0000`u\u007f\b0&@Ddb?\u0017hEF.9\u0012bOv<e\u001eFU\u0002\f\u0014\u0016^\u001dsm73xjY>\u0018;IkR#\u0000\u0016ZmF\t\u001f\u0003jmV36%Z~]64\fX]|\f\u0004\"JZ{(l<h\u007fz",
         "|Hnc\u0000r|Hy?\f}f\u0003y!\fhar(y^",
         "xy\u0016,STxy\u0001p_[b2\u0001n_NeCP1\u0007",
         double.class,
         "!<J\u0014$>!<]H(1;w]V($<\u0006\t\u000f~",
         "Zy\u0003\u0003JVTpD\u000bMM\u0019q\tJya\u007fOx\u001dQ\f{P_XyUfNCYv}m][]UQmel\u001d\u0013~}(i\u0017dZQkj\u0017GiBP\u00154rcmR\u0015(\u0010o\u000fU}]\u0010{Mj\u0014\u0005`apH|\r\u0011cERu\u0007@INFj\nGNzlL\u001fIIyZA\u0003z",
         "-aQGzf-aF\u001bvi7*F\u0005v|0[\u0016P!:",
         "s\u000ba\\9\u0004}\u0002&T>\u001f0\u0003k\u0015\u0017-W\"\bVi\u0002D\u0003\u0002d9#J\u001e\u001e\u0007a\u0005[Y\"\u0001%,q')i\u0004\u001ds\tz\u0001\b\u0011P\t>K`\u0006D\f Wb\u0013&\u001a.U9.y&(E\u0018\\wW.\u0002\u0013\u0007FW\u001cg\n\\+W$`;\fF\u000b\u001aD\u0018Zf\u0003\u007fF\u0015Xv>'h2",
         "/\u001bd\u0017\u007fa!\u0012#\u001fxzl\u0013n^^j(&\u0007ORz-;'>E@4\u001c\u0001\u000f@H6O\u0010-wA5=>\u0019l`\u001353\u0017PG#I2>X9\u000f1\u0019>dk\u0007\u0007|\u0019lY#H 9dC\u00145.\teb&;,7e<\u00188}=O6\n\b?MpT))\f\t}g+\u0015\u0001; ",
         "\u0007fk\n\u00171\u0007f|V\u001b>\u001d-|H\u001b+\u001a\\-\u0017C|\no~W\t\u0007[7/",
         "=uZZt\f3|\u001dRs\u0017~}P\u0013I2\u0003^DZT\f\u0006t$\u0007%7\u0002ABN\u007f[\u0016e@FP!hD\u0019c%P<V\u001acZ\u0010#V\u000eEOQ#V\u0000\u0002\u007f\u0016\u001fT\u0006^u-\u0003t,yv%\t`\u0015\u0000XP'A0\u0006X\u001a>E=Xu\r%G:XX\u0014)Y9aWR\u0019U\u0017t$",
         "R0%>EAR02bINH{2|I[O\ng#\u001e",
         "1C-s\\\"1C:/P-+\b:1P8,yhk\u0004|",
         "9Pk\u0017&\u001e9P|K*\u0011#\u001b|U*\u0004$j.\u000b}N",
         "B}&etGB}19xHX61'x]_G`y-\u0016",
         "y\tXK@\u000bw\u0000\u001fCG\u0010:\u0001R\u0002j(@*\u0007\u0012\u00113v&\u001eS\u001a\u0007\\<4vq\"e*\u000f\u0014[2#\u001c\u0011mcUr9\u000eqg\bm]\u001bJ}1E/1jE=N\u0014BEZTr\u0015\u000fpM/B:\u0002U\u001a#m\u00190l`\u0013b\b\u001dv~\u0017Z&\u0012BZ-X\r\u0002\u0015q\bq9\u000e\u0016\u0018",
         "l5<\u000bfDg:-D\fGs6&\u000f",
         "6\u0016\u00152Lw=\u0019\u0004}+u(\u0012\u00046\u0010",
         "\r\u0003xCY\u0014\u0003\n?K^\u000fN\u000br\nw9\u0015V\"lT*\u000f%\u0017FV\u0016)! eZ\u00168\u0014gXB\u000bUU.jE0W \u0012Bb#\u0007\u0011:yH\u001a.\u001c\u0007gG\u0016\u000f\u0015\u0012LF\u0011%'\u001a_j\u0016.2'i@\u0010\u0012W!mDN\b\u0017>h\b\u001c( \u0003hR\u0016-\"\u0010W{\u001f\u000f*\u0019}__\rBrzx\"\u0003<c@d\u0015\t\u000e=OX\u0012\u0015 \u000f\u007f]?\u001220\u001aU\u000eR\"\u0015\u007fD?\u000e\u00167^G:#\u0001\u001b_\u0003\u0012\u0014\u0013\f\u001eEJ\u0017\u0005\f\u0017g\u0016-%\u000fd\u0000(\u0014Q#Gg\u0019\u0005)\u0005Wa#14;`S\u0010:\u0015\u001bAa\u000f3\u0000 ]\u0007L.$?c",
         ")&&zkG'/arl\\j.,3zb\b\bR~{N5q@e5e|\u0017XOIB<\u0004mGl\u0018\u0002*qTCe\u00006Cgdc 2R#qY\u0013\u000bEMsg0!r|T\\35PEN\u0018\nvLaEA&\u0001bvLR+!B_{l1\u0000|~E^\u000f\nkBQK.\u0014qUv",
         " u\u001cg/_.|[o(Dc}\u0016.\u0001r8 FH\"a\"Ssb ]\u0004WDA,]\u0015b\u0003|4@x#JN3{zVvf\u0014h*g^]>Q\u0003jcC1]\"cvh0Z\bQ~{\u001c]\u0003DCM6[?!EI2\u0005%aZL~W\u0005VgL$]\u0000Tts\rT\"\\}Y)",
         "\namHXL\u0004h*@_WIig\u0001^gQJqSaJ(6\u0013Bzv\u001di jBu\u0003f\u0019\u0015t\u001b\u0005B\u0016\u0016`w_T\u0004DZN\u001dm\u000b|uh)u\f\u0010uh)~tAU\u0014V6\u0001p\tG+@,DKt!M/\u001cA\u0012\u001dq)Acl+~\u0001sEK*cv\u007fuw^w\u0010Pg",
         "\u000bu_8=\\\u000buHd1S\u0011>Hz1F\u0016O\u0018&d",
         "Z>\u0017c~G\u0016;\u0015|\u0017CM'6js_F[Q~qIF1\u0014d}E+",
         "\u0013=jIv2\u0013|,_\u001b(\u0015pw@w\u001aD1+\u0018'MCbi\u001cr HvxU\u001b",
         "`b\u0003&\u0011h#$\u0019} s6qJ\f\u007fzZ\u0018I7D/H\u0007\b?\u001cM~ \u0019sPv*!=tR__:\u0000w\u007fIWgIp\u0018_d;\r\f@'b6\u00165gr!\fJ\u0004\u001aYc1\u0012}{v+aH\u0007a&t\u0012M\u0007[(A'MvX_]\u0010L\u0004F)k\u0017M\t\u001d{\\%<MYjd0\t1Jfj#r",
         "37\u0019\u001f>zo3C^Lb:2AF Pnp\u001d\u001a}\u000751_B.9(~_PLe(0BCrxg0P!.x)-C\u001f37)?!C3y4,\u001f^|y&N",
         "E|\"\u0016<uVp'\u0013\u0000aDl#\u0012lS\u0010({D;\u0004C|s\u0019yzG{=L\u0000hEq Iq{It%u",
         "fcz\u001f)\u0012~5;!F&~\u0003Z@\u007f\reoQ\u001c-\u001cF\rO\u001eM;a6pD,_F5yP,;FhkhO\u0013X\u00026^M+K;`\\p 887oy,a\u001dqmn;i\u000fWyo=VcAeq\"90qSz^E5VqR\f?\u0003Pa\u007f(A\"2ad\u0002J\u0012\u000b\\x^x85A(\u0013\u0006kvG\u007f\u000fl.lKsb",
         "rn=)\nk\u007f: \"3~y\u007f<>_L-;g`3|m?93]fts%YTb(f67N{dz\\>J'qi2$Skm\u0003:4Rk-s7`O`\u0014",
         "h\u000e\u0012\"\u0005@+H\by4[>\u001d3uiF[[RtxChW2\u0004m]qZ%0FZj\u007f\u000f\tWGH}\u0003/MB\u007fw,yZ[mO\u0012(\u0004xhU\u0018\u0010d\u0005tVYr\u000fa{J\b8Zp.k\b\"O\u000fUM\u001bq\u000b[*\t;8ouT[-\u0017\u000eZpI\u000f\u0004vA#\b\u0000I\u000bTuH\b8PG-Sc",
         "Emn\u0019:S\u0000m+\\W\u000b\u0017j2\u0005;9A(n_kn\u0018i,\u00015P\u0005&,\u0013W",
         "&\u0007\u0014=\u0006\twX@`h\u00177\u0011c|6Ir]B9QOtZJf'3a^ot:\u0016G\u007fLH6\u0011CWLZY\niLOT2K#Cl{XHryDF1\u0019#\u0000\u0014k/6B~G@\u0014+rgdzY*P\u0005OC\u00125x^Rn\u000e?CWe>\u0010<iXt`\tKilb\u0004VM+\u0003\u0010>P\u0011#T.",
         "U\by#}BC]x2\u0003V\t\u001cv\u0018x\bxm~\u0016JAnOb:3vDOC\byxZnc<gT\u0014}]\u0001yvB\u000e.gBVxW}\u001f8h}mb<<bAM\u007f*LK\u0018\u0000[b|zYKe\u0018H|\u0019kg'MKKZz:MqasS\u0004a}\u0014LGh`Atj/X<YBIt)gJ\u001aR\u001fa~UN]u$dYB0 2dJNA{!<Q%",
         "0+j|+cu+/9F;b,6`*\t2ag7Fae7/l7:vo4\u0007v&f7l7}!`6V",
         "%\u0018\u0015\u000eE5f_\u0015\u0001!!y[,\u0004E3y'C\u0015N5v\u001fN\u0013\u001c>\u0014",
         ",&=uV\u0014*d8`:\u0003{3\u001dI\u007f\"o@\u0007wy(ky\u001ccV!\u0017T\u001bSeV>R\n0}/\u0015d16C^lA44\u0007,\u001aV\u001bmhV\r|>MH-nxa1A\u0019oxkF|\u0019\by4]x'\u001cm\u0015]j\t\f_b0P*jQ\u0006]J'h_+2\u0000\u001e\u0014#4\r\u0003\u001b1t6gF\u0001=x[j\u0002\\:g:mU\u00025\u001f",
         "v\u001c7m\u0003c/\u000f=f=;x\u00198kQ\t.\\`0\u0001^q\f(gSdn\u001fi6=",
         "o3\\\u000b\"[l:VRI^l=`M ZgA\u0017Y7\u001eh,\u001cM&W\u0001xQQ\"Hk=K].%=#VO/H`z\\\tI",
         "vz\u0016;,!x>T=F%+,- \u001e\u0000f|\u0011\u001b?#H@\u001c2\u0019#g`\t6}.<K'n\u001c\u0018G8!\u0013|$fa\r\u0012\t\u001aN`\\=%y;e0>&8nnP\u000f4\u0012>N\u0015-#\u000fcF#j6&mA/38\u0006B>\u0000*)\u007fwZ\u0014\b<!e06\u0010\u0019\rnq7R\u007fxj|\nj%;c{\u0006R",
         ">.\u001dy3Q:\"\u0017{K\t|2:]\u001a\u0007\u0002#\u0000A-\r0}\u000f}*\u0011\u001eO?x\u0007\u0016\fpZp6V\u001cU?a\u0007\n(w\u001eb\u0002'?[\u001f&*\u0010-L^`r\u0013;LWB.)\u001bO$%\u0010\u0010oc\u0007B!\u0001\u0017E\u0017D\u001b5\n{ v(>+[\u0001D77>`\u001d\"t*\u001a\u007f#\u001d'\u00001}Zl4\f4xfw'\\<g\u0018s \u0012i\u001e]s5W9sVg$\u001eP!\fz2\u0007!z\u001f\")lkp\u0018&\"\u0001`d\toK",
         "X\t;'Y\\O\u001fef6\\\u0011CXWgRoRbKPX]\fmwWDs>]rzCa\u00018zK\u0003q$]kz_E\u0006|h\u007frR*},WE@=<j\u000fFV=5HS|v>F/mE\u0002\u0012eH\\Tz4uNf`g\nB|UkF*cNJbS\u0011\u007f(\t\u007fw\u000eA\u0017PT\\\u001f=g]\u0000A\u0014\u0004uIG^\r:h\u0006GLofhHZ_Q{'HH=\r{iU[\u0003\u00104iG9ZW>zNX]\u0000`u6",
         "5o,Qd[&c\"B\u001fB!o2[spu,m\f$'7lkFzU5k \u0000\u001f",
         "rRj_\u0014\u001b7R/\u001ayC U6C\u0015qv\u0017j\u0019D&/V(G\u001b\u00182\u0019(Uy",
         "'Val\u000b64Zdi7\"&F`h[\u0010w\u0004=2\u0007G-Wa\u007f\u000e7 \u0003|t7",
         "D[&\u0012bFD\u001a`\u0004\u000f\\B\u0016;\u001bcn\u0015TaD39PR!\u0004w\u0000D\u00050\u0015\u000f",
         "gY*\u0011F`c^dD?`dQg\u0010D\u001e`MkLN&5Rq\u0001?",
         "\u001d\u007f,\f\u0015\u0003Q}`\u000ej\f\rnWVV\u0013\u007f>[5U;\u001a\tk\u0002\u0012\u000f{\u0019*45*\u007f\u000f(2-5l{H)\u000f\u0017L?^4\r#]\u0010]\u0005\u001a(qx/<Q/k)y\u0002\u00005\u001e\u001ep\"P3\u001f;T],'{?n203\\,^-\u0017SGrW\u001c\u000bT_3VP\u001a7s<UlV\u000b[:t\u0001\u000bRQ|\u0012",
         " g\u000f,\bu-3\u0012'1`+v\u000e;]R\u007f2Te1b?6\u000b6_x&z\u0017\\Wh'zW,Z<:qn",
         "\u0001\u0005\u001dZ\f}\u0019S\\dWv\u0004i\u0011;wp]l&8hN\bS!\nm\\\u001cZ\u00158}Q=U0\u0016hd&n4'i4.Q]\bR@\u000bM2\u0006Q2\u0006\u000f-;n5&\u000b&9RiY_*\naV\r\b4YJG\u001fJ\u001e]\rC\np!\u0000~w\u001ck\u001e\b[L:z!\u001eKv\u0005FlUIb\u001aVTXO0\u00114P\u0006Ku\u0007Y\r_A3a",
         "T\u0013x\u001a-H_\u0014~\u001b\u0017\u001d\t\u0017q\u001a{/YT!G)x\u0005\u0004/L(\u0012YQ)\u0018\u0017C\n\u0015*\u0014zH\u001e\u0004c}",
         "B\u0010<P^%]\b9\b#)\u0012D\u0004\f\u0012\u001dLS6\u0016j\u001cdQe)OwG0<\u0007H\u0017@\r?\u0013\u001b\u0017[\u0006\u0010V\\}\u0000$\u0002/c'{\u0005\u00042\u001d}~:!Pr,b$\u0004-D!A\u0002\u001c'g\u0006}4\u0014UX\u0014O&/#s&\\\rc\u0006\\|\u0006X>,\u001d-y5,\u0017N4cSai\u001a1X\u00030\u0003_+T\u000f]VI+G\u0003,\rZs\\h",
         "~\u0015\u001eNt8sA\u0003EM-u\u0004\u001fY!\u001f!@D\u0006M*g\u0006\u001c\\s7(\u0006\u000e>/7f\u001b\u001d\u00002xf\t\u007fX )hA\u000fUt4cx",
         "j3h1/u$y;8Qj95g-=Xms:vo\u000fk#`3:~008(Q",
         "\u0013\u0004pn\u000ejSLyllv\u0006H{t\u0000DR\u0005'*\\\u0013\nK+qRiW_ zl",
         ",.?{\u0013xi.z>~ ~)cg\u0012\u0012-l;<~zy2zk\u000f!jja\u0000B'i-em\u001f~ck\u0003",
         "[35R'\u001cUyw^]GL%f}<_P\u001fn{:^A'd7 O\u0017=c\t=\u001fZCnNaFA-tW-Z+",
         "z\u0012L\nK_nQ\u0013\u0006,F/\u0005\u0005ZArh\u0013\u0005!T{2{$\u0005PL:uF&\u0016f\u007fL\u0010;@mcB;:ENmH\u0005\u000e\u001dNGy-/byat\u001f+UQSe\u001c:C\u0013hGA\u001cE\u001d=\u0019\u0012%F[_nF\u0014Ixfy@7QdNr=8j_~l\u0007(j|Bb&e\u0015^eB\u0010\u000fPDiN}YNY{O\u0010\u0004\u0017S=)",
         "\u0003\u001en\u0016XLF\u001e+S5\u0014Q\u00192\nY&\u0002]m\\5AD\f5W\u0005JC\n4m",
         "U\u0016nS]MJ\u0005/\u00023\u0012\\\u0003~__ \nF&\u0003\u000fw\n\u0011`\u0003Z\u001a\u0001\u0005qJ3",
         "\u0015{ntY^\u001e|huc\u000bH\u007fgt\u000f9\u001a2?\"c\u0004\u001cn`r\u0019\u0000\u0018<x\u0013",
         "8kS,-s+g]?Vj,kM&:Xx(\u0012~i\u000f-{L\"j~>wI'V",
         "wj\u00007\u0007s*~\u000b<9l{iP2U^/$\u000bn\u0001\ttjN6[7i%N$9",
         "\u001b\u0007:h2<\u001bF|~_&\u001dJ'a3\u0014J\b}?bCKX9=6.@L(t_",
         "\u0006$\\W\u0012\u001c\u0012!UE\u007f\u0005\n:K^\u001e\b\u0016\\\u0006O\u0010\u0015\u000fd\u000bIB\u001emgYID\u0007\u0000lMX\rn",
         "h\u0005\u000eBx}w\u0007\u0018\u000fBwh\u0017\u0014Y.E5PN\u0006B~i\n\u0017\u00023me\u000f\u0012>)#x\u0005\u0019A)b>\u0013t",
         "mD@Th\u0013nMJ\r\u0003\fxjW\u0007l\tnZ0Sm\u00138_]Xy\u0002q6",
         "\u000e$Rz\u0019I\u001ds\u0004o{Q\u001e`\tt\u0017cI-P\"{I\u0002lTk\n]\rvU\u0013D^\u0014e\u0002b\u001fML~imJP\u000bq\fz\u0010\u0005\u000f\u001c",
         "[U8CfN]\u0017=V\nY\f@`]xUB+\u0015BE|\u001d\u0013\u0019WL^~2f\u0005d\\K!\u001a@HZ}(\u0018YuA\u001e-\u0003IJ\ryQ'pNp\u0018\u0014%yudc7\u0015u5\u0002i\u0013!\u000bL{{ \u0010js\u0004J\u001e1tG\u0004A2erT\\A1\u0007WNn|\u001e\u001bZE\u0001y\u00052;fPA\u000fbJu\\D\n^\u0002wZK\u00014GmVGleUt\u0007I\u0001nAeN ",
         "0\u00151'I6m\u0001:,w)<\u0016a\"\u001b\u001bh[:\u007fFL3\u0015\u007f&\u0015r.Z\u007f4w",
         "iR6Ry\u0005g\u0016tT\u0013\u00014\u0004\u0011{B\u000fJ\u0015+gu\u0005xK$[r\u0019Vy\u0014^_\u001eDFqVn^Tc\u0014G_\u0002`A5DZ/wm4\u0000r\u0018ezuF*\u001bsz|dv!Sy\u000f\u0003H\u0018'U,dy\t_s<bC=BM\u000bPp6cm*bo?vV6\u0004,\"RI\b;a\u0003|YuFo\u000ej\u0019MJi\u001fqB,D-]w(",
         "\u0018\fv::l\u001c\u000b8oCw\u001f\u001c&1/EKX\u007fkx\u0012\u0018\fv::l\u001c\u000b8oC",
         "\u0018\u00182Xt\b\u001b\u0019.\u001dJRTV\u001bn\u0010U\u0016\u0002<x+[\u0006>*z\u000fx\u001f?,N$ZF\u0015\u001a\u0018{T\u0014\u0017\"x!NA\nnW ^\u0003A=W\u0015U;(=y;sC!j_\u0006u\u0016\u0014(\u0018\u001au>B\u0010l\u001b\u000e<=?z\u000bpB6)u6WA\u001c4E\u0017p\u001f\u0011la\u0003[\u001e\u0019m'zO\u0011\u001dj\u0017qH\u0017\u001cP\u001e7Q\u0013\u0017:[-]\u001fzkI4\f\u0011\u0017`]%Ex",
         "A%Q,\u0016\t^'Ga,\u0003A7K7@1\u001cp\u0011i,\n@*Hl]\u0019L/MPC\u0018\u0010zT J]U0+",
         "C]\u0011C\t\tW\u001eNOn\u0010\u0016J|l?\u001eh[Fp\b\u0014Z\u0005IL\u000f\bt7yI\"\u000ff\b\u001cA\u0013Ov-yP\"\u0013B\u000fXS'>U#Y\u0017\u000f\tG4\u0018QW\nQ4\u0011s\u000b0q7b\u00145\t\u0005\u001bAs\u0004\u0018}=Qu>,`\u0003fG\r'A#Gu\u0012.T\u0018[\u0013Q3p\u0007e,Q\u001f]\u001fK]\n\f\u0005\u0004 U\u0012\u000bW\u001d\\F\u001e\u0005Df\u001cN\u0014\r\\\u000bA\u0017\u001eK:",
         "xc\u0006#Z7u7\u001b(c\"sr\u00074\u000f\u0010'6^bc!so\u0017j\u0013,'r\u001cS\u0005*\u007f~^#\b~bug",
         "cbZ3Da%}N2=6>jLfT:\u0007dLvP\\bcV0T1iwGy=",
         "u'vP\r-b1(\u0011b-<m\u0015 3#B|/<\u0004)p\" \u0000\u00035^\u0010\u0010\u0005.2L/u\r\u001fr\\\n\u0010\u001c..h(1\u001f+\u0003\u007f\u00040[\u00034m\u0013q\u001d[7{\u0013x?\u0007\r[\u0010\u000bX94/<(?\b%W\u001a892\u0011J$\u000f\u000b\u0001\u001ak\u0004.9\u001e\u0013~?2_]\u000eZ \f`[p}=.X\u00013t:\"`\u001b4n,2\u001c\b8`?I",
         "l\u001c<Xv )\u001cy\u001d\u001bx>\u001b`DwJm_<\u001c\u001b-+\u000eg\u0019+&,\bf#",
         "6\u0012IU\f}0PL@`ja\u0007hd\"b\u000eJJr\u0006s2GBm#D\bHmw\u0000I)gV\u0016\no?\u0013w\u001d8W/WlA\u000fR-yHN\u0005p\u0014pW\u0014\u0010T\b\u0016tT_5!lc`\ru\ftUV;d&ARM\u001bH3BH\u00172R\u0010\u0013kb\u001d}|\u0013WFQO\u0004yJ-\fc,H\u0013\\\u001fo)M/\u0014\u001di&FEQ\u0007e*+EAPc4UAF\u001e6M",
         "HD!2}Z\u0015P*9CEDGq7/w\u0016\u0002(m} OVp zPB\u0002m+C",
         "ZH\u0011g\u0004ZEP\u0014?yV\n\u001c,\u001e(Xt\r\u0016\u0002\u001fRFS\u0019>\u0018Nha);5Iz^L3\u0004\tj{)\"5U^Y\b!0xIu\te\u0018O[bH#@LMbA\u0001\u001cvma2f\"O\u0019M\u0011\u0001\u0013^ak\u0001\u0007)j|U65\u001aa]u\u0017\u0007\u0005hHN\u000baFulQ5^IKOWJnBLIVp2\u0015RE\f\u0001!\u0019W@0K0\u0007\bO]@$\u0016A&",
         "EG6uO\n\u0000Gs0\"R\u0017@jiN`G\u000153\u001e7\u001dE6kHY\u0007\\zw\"",
         "lq\u001eO<\u000e8:N\u00034d0d_qQ\u00149r=AuX%5\fjI.'3<mi<\u0016*6jGT\u0004#K\u0003L\n1\u000eC\u0003l/*\u000b\tS^\b\r\u000f+nF\u0007\u0011s\u0017\u000eq>j2:QK\u001f\u00132JmH\u0014<(6O4T\u001e\u000f2v4-\u0004\u001aN\r\\\u001f\u0016,NZg.;\u0017Kw\f_;6HZaT/'\u00013",
         "Pm(\"Ao\u0004?+sV\f\f9(\u007fX`>mh$\u0003\fR:*$VaY.;m?",
         "\u007f\r\u0002I\u001a\u001ct\n\u0004H I\"\t\u000bIL{tLV\u0011\u001c,%L\u0006IAV!HTQ \u0017!\u000bPGM\u001c5\u001a\u0019.",
         "y#\u0001@I\u0004<#D\u0005$\\+$]\\Hn\u007fg\u0003\u000b\u001e9$'CXF\u00079hCJ$",
         ",YG\n\u0018r(UM\b`*nER+,7|WX\u001e\u0011\u0016\u001e\u0005{0\u0006?\f9F\r\u0019\u000by\u0018l\f!\u0016\u001b\u0000\u007f\t\u0004p\u0007\np\u0007\\\u0002}5\u0001W\u000f\u0013\u001a4\u0006%<\u0006\u0004\fq\u0017\u0001r!5\u0007 +>|-s\u0003!\t \u0019\u0003V\u0002\u0002\u0007\u0012F\u0005>\u0013\u000b'\u0000W'=zQAQ)\t\u000e\u000e`n\f##\n\u0000\u001f\u001f/&\u000f<\u0005\u0018$\"\u0004N\u0011\u001d-0i",
         "\u001c\u0011$S\u0014b\u0011E9X-w\u0017\u0000%DAEFG\u007f\u001b\u0013\u0012\u0010\u0010uOTl\u0014\u0017;\u001a-u\u0003@ ICo\u001a\f<#K\u007f\u001b\f|SF+\u0006\u0007E",
         "8\tA\rm\u000f}\t\u0004H\u0000Wj\u000e\u001d\u0011le<JLK82e\r\u0003\u0015b\fxB\u0003\u0007\u0000Tj\u0013\rOpY>\u000e\u0006v",
         "o'Nw\u0005?*'\u000b2hg= \u0012k\u0004UneK1h9>\"Ie\u00052*3\u0000\f"
      };
      m = var6;
      String[] var7 = new String[123];
      var7[1] = "java/lang/Long";
      var7[2] = "java/lang/Integer";
      var7[4] = "java/lang/Boolean";
      var7[6] = "java/lang/Void";
      var7[28] = "java/lang/Float";
      var7[35] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Reach";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Modifies your reach distance and allows illegal interactions.";
   }

   public static class VisibilityRule01 implements Predicate {
      private ReachModule m$$Fr1LsDW5f6RJ2ESpiSSbkIO336NrRDnhro2dKMHUlR6UYpdkhg6HOYFzFhYLWuaaMXP6oAHyTSqmRtVC32EvcYAVYQvUigVNw;

      public VisibilityRule01(ReachModule var1) {
         this.m$$Fr1LsDW5f6RJ2ESpiSSbkIO336NrRDnhro2dKMHUlR6UYpdkhg6HOYFzFhYLWuaaMXP6oAHyTSqmRtVC32EvcYAVYQvUigVNw = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$Fr1LsDW5f6RJ2ESpiSSbkIO336NrRDnhro2dKMHUlR6UYpdkhg6HOYFzFhYLWuaaMXP6oAHyTSqmRtVC32EvcYAVYQvUigVNw.m$$G9NvQwRJIADG4iCOpwTCremLunHusRwVP9g6bUMcunyKWGwhyKASrChqLMXZvJs6KdR3k7gVYRLEue0IlwfE5qaLB4lrXxppk;
         Boolean var3 = (Boolean)var2.getValue();
         if (!var3) {
            MioType0042 var4 = this.m$$Fr1LsDW5f6RJ2ESpiSSbkIO336NrRDnhro2dKMHUlR6UYpdkhg6HOYFzFhYLWuaaMXP6oAHyTSqmRtVC32EvcYAVYQvUigVNw.m$$tnEMFazFcaXL54zH2OoXJ8Hyjhy4vTIFizcL9vu22gyc0xCBDpTfBT84eViD68vbvj9KypBkqOwD57IY3RfRcN4YtpoliTRFV;
            Boolean var5 = (Boolean)var4.getValue();
            if (!var5) {
               return false;
            }
         }

         return true;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
