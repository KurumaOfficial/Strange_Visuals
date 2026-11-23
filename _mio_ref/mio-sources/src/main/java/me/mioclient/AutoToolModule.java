package me.mioclient;

import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class AutoToolModule extends Module {
   private static AntiCheatModule m$$eXdB2sFMKroOpSOP3nsoN6eyFRUmi1ufYpm4RgzOcH7lum6OocRcMv1ebLxDAxLsMylD6X2iMm81y9w94kdOvSNOY96WDrmf2;
   private static NukerModule m$$kg5XWy0GETjE5NhRiaSvu1FnlGwgbYKhGI2LtPTXDQDp4RuobA3on8lK00mZYcm3cE4eLHeHgIu15k8bv2FY2elxVGM9NxXnZ;
   public MioType0042 m$$0fGeaYXNdAt60My0yaZImjtkebo1h6xWo22PqB3CsiBebFxXkTMUUOW9FBa8ZS0eyMorf8mMQCG54XJdcypU9reEikPYUwar8;
   private MioType0042 m$$gm8JfqZwN46RpkHtpJHCp8s3b1ak8L4PB9LdgCG6jrIWdP39Dv3JCheltvZk28z6FOc1fitdWkf0NrXzi3OE1TieD26i40svR;
   private MioType0042 m$$DVdi8nM929Z9T4xKzAkf6GQt3KlwsSnP48zdSiV1qMzlXMkHTxDgpDenKIVT933Jmtet56pmSXKKiJKgFm0aKGoqMuhQqOeAX;
   public MioType0042 m$$OB4loHr1sr57ZbX6BbF4qBUuKrUPPAnnBdGdSkhLJzYpD36JMFoRCfQmf8lEBBm4gdO14C1e2mq1GhEFFxV0kqUq72sOhZuDY;
   private int m$$imGLlHXOhef6Ex2WEahsHK6btleLVEaOE2Y9X7XE74nWTkZBforH9iZT5obadqsoiSaPS37QlSizKqIaXxzb9spezD9Cqcvdd;
   private boolean m$$skPSMUEWco7ypswtawE1Y0LNAGTr9iVfGhiA2mFTrZ7VwQxtH0v1OoSqesyvhAhjhh4wHyow6fu5u2xMpLJS2Na1m9OwpXv6H;
   private boolean m$$6J1yO4GAdaZar2Hnkg2fVKwEcTzKULq5SBT7nTCvo5NtMy9IetPsOEFBA74joCjZzjUIdksb2yFlKopKOcScWnmpOnDGspGEq;
   private static int protectionSeed = 1559722740;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoToolModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      AutoToolModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var10000 = this.m$$0fGeaYXNdAt60My0yaZImjtkebo1h6xWo22PqB3CsiBebFxXkTMUUOW9FBa8ZS0eyMorf8mMQCG54XJdcypU9reEikPYUwar8;
      String var10001 = recoveredText$2();
      MioEnum0731 var4 = MioEnum0731.MAX;
      String var3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0396 var1) {
      NukerModule var8 = (NukerModule)NativeBridge.module(NukerModule.class);
      if (var8.isToggled()) {
         NukerModule var10000 = (NukerModule)NativeBridge.module(NukerModule.class);
         MioType0396 var9 = var1;
         BlockPos var10001 = var9.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
         int var12 = -1741003667;
         BlockPos var11 = var10001;
         NukerModule var10 = var10000;
         if (var10.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var11, var12)) {
            return;
         }
      }

      int var14 = 497555323;
      AutoToolModule var13 = this;
      if (var13.m$$9DnZY6vBlq4l4xbA61gw5JY2vDYfUcRJna0zKE6iOVfo3Khb17QTi9vfseuH2S1cMAmKEkqIsawLgvAMXwgsW23AUAX18CVWA(var14)) {
         Object var16 = null;
         AutoToolModule var15 = this;
         var15.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((MioType1257)var16);
         MioType0396 var17 = var1;
         BlockPos var2 = var17.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
         MioType0396 var18 = var1;
         Direction var3 = var18.m$$EtMOfDCWCPRsHCcTZ4NpWe9KCBd3dxToVsjIFuEXquzmRmrVIQf3jv08AQQNLCDRWGy6V1hYMTns3gskMvP7j9L39kbQDlaft();
         BlockPos var20 = var2;
         ClientWorld var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var4 = ((World)var19).getBlockState(var20);
         ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ItemStack var5 = ((LivingEntity)var21).getMainHandStack();
         ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         boolean var25 = ((Entity)var22).isOnGround();
         BlockState var24 = var4;
         ItemStack var23 = var5;
         double var6 = MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23, var24, var25);
         MioType0042 var26 = this.m$$0fGeaYXNdAt60My0yaZImjtkebo1h6xWo22PqB3CsiBebFxXkTMUUOW9FBa8ZS0eyMorf8mMQCG54XJdcypU9reEikPYUwar8;
         Float var27 = (Float)var26.getValue();
         if (!(var6 < var27.floatValue())) {
            MioType0396 var28 = var1;
            if (!var28.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
               BlockPos var29 = var2;
               if (MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var29)) {
                  Direction var32 = var3;
                  BlockPos var31 = var2;
                  Action var30 = Action.START_DESTROY_BLOCK;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var30, var31, var32);
                  Direction var35 = var3;
                  BlockPos var34 = var2;
                  Action var33 = Action.STOP_DESTROY_BLOCK;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33, var34, var35);
                  AntiCheatModule var45 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
                  int var37 = -780296236;
                  AntiCheatModule var36 = var45;
                  if (var36.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var37)) {
                     Direction var40 = var3;
                     BlockPos var39 = var2;
                     Action var38 = Action.ABORT_DESTROY_BLOCK;
                     MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var38, var39, var40);
                  }

                  int var43 = 823500108;
                  BlockPos var42 = var2;
                  MioType0406 var41 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
                  var41.m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06(var42, var43);
                  MioType0396 var44 = var1;
                  var44.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
                  return;
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1257 var1) {
      MioContract0289 var5 = (MioContract0289)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      BlockPos var2 = var5.getCurrentBreakingBlock();
      if (var1 == null
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget instanceof BlockHitResult var3
         )
       {
         BlockHitResult var6 = var3;
         var2 = var6.getBlockPos();
      }

      if (var2 != null) {
         KeyBinding var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.attackKey;
         if (var7.isPressed()) {
            this.m$$skPSMUEWco7ypswtawE1Y0LNAGTr9iVfGhiA2mFTrZ7VwQxtH0v1OoSqesyvhAhjhh4wHyow6fu5u2xMpLJS2Na1m9OwpXv6H = true;
            MioType0042 var8 = this.m$$gm8JfqZwN46RpkHtpJHCp8s3b1ak8L4PB9LdgCG6jrIWdP39Dv3JCheltvZk28z6FOc1fitdWkf0NrXzi3OE1TieD26i40svR;
            Boolean var9 = (Boolean)var8.getValue();
            boolean var10001 = !var9;
            int var12 = 622902825;
            boolean var11 = var10001;
            BlockPos var10 = var2;
            int var28 = MioType1253.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var10, var11, var12);
            MioType0042 var13 = this.m$$gm8JfqZwN46RpkHtpJHCp8s3b1ak8L4PB9LdgCG6jrIWdP39Dv3JCheltvZk28z6FOc1fitdWkf0NrXzi3OE1TieD26i40svR;
            Boolean var14 = (Boolean)var13.getValue();
            if (var14 && var28 > 9 && !this.m$$6J1yO4GAdaZar2Hnkg2fVKwEcTzKULq5SBT7nTCvo5NtMy9IetPsOEFBA74joCjZzjUIdksb2yFlKopKOcScWnmpOnDGspGEq) {
               this.m$$imGLlHXOhef6Ex2WEahsHK6btleLVEaOE2Y9X7XE74nWTkZBforH9iZT5obadqsoiSaPS37QlSizKqIaXxzb9spezD9Cqcvdd = var28;
               int var16 = -213459677;
               int var15 = var28;
               MioType1253.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var15, var16);
               this.m$$6J1yO4GAdaZar2Hnkg2fVKwEcTzKULq5SBT7nTCvo5NtMy9IetPsOEFBA74joCjZzjUIdksb2yFlKopKOcScWnmpOnDGspGEq = true;
            } else if (!this.m$$6J1yO4GAdaZar2Hnkg2fVKwEcTzKULq5SBT7nTCvo5NtMy9IetPsOEFBA74joCjZzjUIdksb2yFlKopKOcScWnmpOnDGspGEq) {
               int var18 = -1456070922;
               int var17 = var28;
               MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var17, var18);
               return;
            }

            return;
         }
      }

      MioType0042 var19 = this.m$$DVdi8nM929Z9T4xKzAkf6GQt3KlwsSnP48zdSiV1qMzlXMkHTxDgpDenKIVT933Jmtet56pmSXKKiJKgFm0aKGoqMuhQqOeAX;
      Boolean var20 = (Boolean)var19.getValue();
      if (var20) {
         if (this.m$$skPSMUEWco7ypswtawE1Y0LNAGTr9iVfGhiA2mFTrZ7VwQxtH0v1OoSqesyvhAhjhh4wHyow6fu5u2xMpLJS2Na1m9OwpXv6H) {
            this.m$$skPSMUEWco7ypswtawE1Y0LNAGTr9iVfGhiA2mFTrZ7VwQxtH0v1OoSqesyvhAhjhh4wHyow6fu5u2xMpLJS2Na1m9OwpXv6H = false;
            if (this.m$$6J1yO4GAdaZar2Hnkg2fVKwEcTzKULq5SBT7nTCvo5NtMy9IetPsOEFBA74joCjZzjUIdksb2yFlKopKOcScWnmpOnDGspGEq) {
               int var22 = -213459677;
               int var21 = this.m$$imGLlHXOhef6Ex2WEahsHK6btleLVEaOE2Y9X7XE74nWTkZBforH9iZT5obadqsoiSaPS37QlSizKqIaXxzb9spezD9Cqcvdd;
               MioType1253.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var21, var22);
               this.m$$6J1yO4GAdaZar2Hnkg2fVKwEcTzKULq5SBT7nTCvo5NtMy9IetPsOEFBA74joCjZzjUIdksb2yFlKopKOcScWnmpOnDGspGEq = false;
               return;
            }

            ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var10000 = ((PlayerEntity)var23).getInventory();
            int var25 = this.m$$imGLlHXOhef6Ex2WEahsHK6btleLVEaOE2Y9X7XE74nWTkZBforH9iZT5obadqsoiSaPS37QlSizKqIaXxzb9spezD9Cqcvdd;
            PlayerInventory var24 = var10000;
            var24.setSelectedSlot(var25);
         } else if (!this.m$$6J1yO4GAdaZar2Hnkg2fVKwEcTzKULq5SBT7nTCvo5NtMy9IetPsOEFBA74joCjZzjUIdksb2yFlKopKOcScWnmpOnDGspGEq) {
            ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var27 = ((PlayerEntity)var26).getInventory();
            this.m$$imGLlHXOhef6Ex2WEahsHK6btleLVEaOE2Y9X7XE74nWTkZBforH9iZT5obadqsoiSaPS37QlSizKqIaXxzb9spezD9Cqcvdd = var27.getSelectedSlot();
         }
      }
   }

   public boolean m$$9DnZY6vBlq4l4xbA61gw5JY2vDYfUcRJna0zKE6iOVfo3Khb17QTi9vfseuH2S1cMAmKEkqIsawLgvAMXwgsW23AUAX18CVWA(int var1) {
      AutoToolModule var2 = this;
      if (var2.isToggled()) {
         int var4 = (-279761783 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
         MioType0042 var3 = this.m$$0fGeaYXNdAt60My0yaZImjtkebo1h6xWo22PqB3CsiBebFxXkTMUUOW9FBa8ZS0eyMorf8mMQCG54XJdcypU9reEikPYUwar8;
         if (!var3.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var4)) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00cc\u000f\u0084U>Gv\u0006",
         "\u00c2P\u00c0<\u00b3\u00b0(\u007fIpl\u00a5\u00cc\u00e9$\u0000\nK\u00d4\u00878eLv~\u0099q\u000e\u0088\u008b\u00b3\u00b3rY\u0006jB\u00a4g\u00f4\u00a7FV\u008d\u0081\u0092\u009c",
         "\u00cb\u00cc\u008b\u00bd\u00be\u009fW"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         -1724308637120982873L,
         4783682284559692541L,
         -5051640364730447752L,
         2237153560797959942L,
         5216654018306889555L,
         7877430428433194428L,
         -601850209820542255L,
         -5373759600833485172L,
         -7552733424935410755L,
         -7254474506966994074L,
         5216371861087772776L,
         1723773297843440202L,
         -4363814561357562802L,
         6019680704396785855L,
         8028856403562468900L,
         -1691265663993193403L,
         8450662465005642198L,
         -7539054194390505694L,
         5217250415519096763L,
         3016475658719300023L,
         4082462234785051143L,
         -3734366554975038013L,
         -4229480156324729397L,
         7918614413779774222L,
         -460650751359559212L,
         -3989422933931602072L,
         2681513611262416134L,
         1359623774281115196L,
         1769274692982867849L,
         4221356129150557032L
      };
      g = var2;
      Integer[] var3 = new Integer[30];
      h = var3;
      long[] var4 = new long[]{730242713537728675L, -6125702093607418783L, 8875672457845329227L, 2639589693706068576L, 2637297140318094561L};
      i = var4;
      Long[] var5 = new Long[5];
      j = var5;
      Object[] var6 = new Object[]{
         ">\u0001!CL*0\bfKK1}\t+\nd\u0015`UMhM'\u0001\\Ak\u0015&=3vFKv&]{br&\u001f\bm|A)f\fD\u0018_\u000b=\bkV\u0011\u0011\u0010\u000bm\\\u0010s\u0018\u000bwJK.\u001b)A|K0kQ~Iop0/8~\u0010u\"78df5k%`ow6\u000b\u0010bm@qd\b7x}",
         boolean.class,
         "k\u000e#\u001d\u001fSe\u0007d\u0015\u0018H(\u0006)TFkH1y*E]C\u00014\u0007E\u00054Ye\u001b:Fl\u001bY> S5.E7>Lt\f~>\u0005U\u007f&A\u0013\u001fq\\\u001bf\u0005,R>\u0003=\u0003BTB\u0007?!\u0017ir?KD7WI\bi\u00000\u000e\\8U5.lO346?wIS;\u0017\u0007Dk\u0004j9\u0012",
         int.class,
         "\u0007l>$g=\fc/k\u001a%\u001fd&\"",
         "\u00017\u0017lSN\u000f>PdTUB?\u001d%ju&cWb\r[&=Kc\bl\u0019(JxKP\u000e>\u000b7\u0003l+\u0007}Hop>\u0015}Hrc^`\bKcp_1\u00019lB\u00183`lLe\u0005\u0007\u000eE\u000b\u0012)4O5s\u0015U<[8L\u0018/g|q~{Xf|Xot\u0015\u0018j3suZ\u0004Avh",
         "l\u000e>\n1\u0016b\u0007y\u00026\r/\u00064C\u001d:v.u\u000b\u0013ON\u0006UT4>n\u000fA\u0001\u0016A7,t\f!(s\\g\u0013m\u0017c\u0018x1\u0011<O\rv \u001a6C\\e\r\u001a6Y/w\r9*r\nD \u0019.D\u001cy_\u00150P\t{&\u0012N3\fx1n u;Z\u000b?\u001f5>'*\u0014\u001cURU*\u0019",
         "-eGE\u0017\u0004&jV\nv\n-aRP",
         void.class,
         "Ut\u001fS\u0019\u001e[}X[\u001e\u0005\u0016|\u0015\u001a1<v&\u0000l\u0006\u0000}VRi\u0016+]B\u0002T\u0005\u001eQF\u0004D6Fk{BY6\u0003@'HF=IUfhH\u0004\u0007`C[S2\u001a\u0000)r\f6\u0005[Gim\u0012\u0012L[Dk\u0000\u001cL`gK*\u0005jbWG%\u0014\u000eXY\u00079G_p|[\u0011\u0010zT|FA",
         "3l[\rJh3lLQFg)'LOFr.V\u001d\u0010\u00149",
         ",\u0015[\u001cg\u0011'\u001aJS\u000b\u0012)\u0018H\u001c'",
         "\f\u00162cx.\f\u0016%?t!\u0016]%!t4\u0011,w{#v",
         "O`<aMDO`+=AKU++#A^RZ{\u007f\u0014",
         "DV$ds#J_clt8\u0007^.-s\u0006\u001aXo@P\u001co~Y~K\u0015\u001a]Bg~)|]lbh\u000e\u0019_sG+4BbIs\\~\u001aPNfh{~eksx)MK_mJ~O\u0003@JT\nS\u0005H`o\u001aLaLC`~l~[\\+|dVYz)\rxExaN{A\u0003x|B",
         "?37$u\t?3 xy\u0006%x fy\u0013\"\tt>.",
         "\fu\u0006X\"0\fu\u0011\u0004.?\u0016>\u0011\u001a.*\u0011OAOyl",
         "Q4bk\u001c _=%c\u001b;\u0012<h\";z\u000b\u0018%u&\u001e]\u0019\u001a04|y8\u001bc'\u000eU#\u0019b6\u001di\u0010\u001e7\u0004\u001c{6tp0\u001bv\u001f\t_\")X\u00006^\u001c\fS\u00019c3\u0006F zd\u0001:p\u0019-U&<~fuC\u0007wv\u0018\"C7\tQ( _#,l;&_\u0016\u001bT0:A\u0000",
         "UjW\u001d\u001dT[c\u0010\u0015\u001aO\u0016b]T\u001diZV#3.X\n9\u0001(\u000eIrI/\u0007&l\rl\u000e3@O\tF\r8\u001bv\nh3\u001e\u0017hw@!\u0016:j^~\u0018\n%Xaz\u001a\u001e@\u0003]_\b\u001b\u000erp<+71sVy.E\u0000\u000f\u000e`\u0011\u0015$p\u000bN?\u001f>\u000e\u007fn5'\u0013Z\u000fB\u0010*3",
         "\u0019\"s\u0010]Y\u0017+4\u0018ZBZ*yYq\\E\u0006\u001c\rC~E\u0003\u001c\u001fP~\u001f%6\u000b[|\"\u000b;N\u0001\u0003\u0007\u0016\u001c;et\u00003d\u0014^a6\u0002,\u0013pQ-\u001e<\u0017\u0000o'-%\u0012`U\u001e 3LeX?>j+YG<t+NMa,.\u0007\u001eSX;\u0005\n\u0018\rX:\u0003.8m{,\u0005>\u000fb",
         "c*\"l$Em#ed#^ \"(%\b^C\u0000jE\u000e}M\u001f^r\u0005im\u001bV5\u0003ZY*5J\u000ehj|hy\u0019EX<fH\u000b_K\u0017}t7G\\\"~W\u0004{h|fw}\u0012O\u001e]O\u0001iJ\u001d[F4\u001cX~dX\u0000~`<?f>AC9\\6'\u0013B|5j/{J#mg9",
         "\u001b\u0016<!3N\u0015\u001f{)4UX\u001e6h1J1@#9\u0010ND\u001c ?\u0013M\u0012:| 4G;\u001c_\u0019\u0012uN\u001fY\u0004bg\u0001\u0012C\u00076bN\u0003Zz\u0011M\f:X\u000f\u0018J;5au\u000eP\u0003\u0000\\*\u001cH\u0010E{&\r{@\u0005\u007f:-O\u000e\u001aS!+O,\u0002|\u0004\to\u0014Gc5)v$\u001bs\u001f\u001d",
         "&A_4zB&AHhvM<\nHvvX;{\u001a-.\u0012",
         "l<iA\u0019 g3x\u000eq i<k",
         float.class,
         "J7Q<.ZJ7F`\"UP|F~\"@W\r\u0017!v\u0003",
         "?\u007f1</\u00101vv4(\u000b|w;uw2\u0004h,4\f%5Bk\u001c\u0010\u00153\"K\u0013\u0016I1r]\b4\u0007\u0011-^h\u0003\u0005\u0017~I\"+\u0013'OJ\u0014 \u0019`.Za(\u000e>+|\"*H#.K\u001ds= W(94(\u001b+{(\u0001\u000b\u001e_O#?8\u0005Vm\u0003+\u001bd~r\u0014)\u0017\u0016\"gf/",
         "{\u0005yyK\u007f{\u0005n%GpaNn;Gef?;d\u001e",
         "%I\u001a;3y%I\rg?v?\u0002\ry?c8s\\#f ",
         "vbT8*Wxk\u00130-L5j^q\u0017\u0000o@+\u001a/V*NH6\u0019JLF\r39_ilB<\fs-PC!\u000blBv3 \u0010wl@4\u0006\u0019jpFC\u001f\u001bT\\}6\u0001\u0010Z\"p\u0015g'AcU\u0019,pNHF\u0012&\u0006\u0000ua\u0002\u0013\u0006Iyl,7/\bHKI3\u0013VJv\u0011\f\u0017",
         double.class,
         "\u000f{r}\u0002\u0005\u0001r5u\u0005\u001eLsx412*M\tc\u0019_.R.&1\u00063L2'>.8_*#\u001d\u00028g\u001dc[-(*\u0018i,\t\u0004i\u001bi\u000f:\u0017RdJ:08PdVX<ZW\f#X(\u0018he{(2%J\rsY0\u0010P\u0004y\b\u001a\u001bD\u001bt\u000f\u001d/n=a\u0001\u001a,X0}2",
         "9S>qQT9S)-][#\u0018)3]N$ixg\b\u000bsU&>ON\b\u0004rk\u000b",
         "-D\f\u0003!I#MK\u000b&RnL\u0006J\u001ej\u0015\u0018a_\u0007V\u0005Vc\u0016\u0005A\u000feO\u0005/C\u0012j['*e1`K\u0007x\u0012\ri\u0017%&`-lh8!`\u001a\u0018f\\\tJ\"t\u001b\u0000=Jtpe\u001c*u/\u0012kXyA:kfVyQ\u0004W\u0014,\u001dmpii\u0016\nm\u0007h\u0011\u0002\f\u007f\u0015\u0018z#|",
         long.class,
         "$Uu`\u00195q\u0017ay'ac@fj@x\u00034Yie\\51ZE\u001d9\u00166cryu\u0016\u0000cZxk%\u0000@YY8#&}RmT4\f'J_o \"s\u007f[z\r\fyb\u001a~\t\u0010! Z>34&D_I7\u0017&Tc\u007f%\u0010yvIN\u000b\u0005A!bUrSq`Jj>!N\u001bK?4\u0001brC>,\u001e\u001c&Cx\"\u0016bv\u001ecpl",
         "'\u0005n\u0018\u001bh4\n6\u0016$`gJ(0\u007fG\u0001\u001f\u000f!\u001b?-\\\n\u001ex\u007f\u0019\u0018c ^\u007fz$=1Gf+\u00041=n;- jFUC\"7\u000b:}K\u0006\"\b\u001d[}2\u0004=\fAl\u001a:\u0010Edg0*/?}\\2\t\u001fLh=%\u001dh<cT\u0000,\t\u0002ET;705c~-\u0016\u000b|\u001bo(\u0007b\u001e\u001a4.ZR",
         "7\u000e\u000fPL\u001c#\u0010^XuAvL\r_/m\u0014Q)LMo\u0013\u000e<M\u0012Bg\"1T1c+\u0000,\\6y\u0019]/}7\u001e?\u001e?kI\u007f\u0018\u001b\u0004RDN`_1@+b\u0006!?P%yb<_r2Ue]\nCEg3.VZ/]\u0004\u001d\u0010\n'd+\t\u0011p0\u001f7]\u0001\u000bEm\u0002XP1JN9\u0001^SK\u0015?\\n\u000b\u0015\u001ac\f\u0011R\u001e\u0014k`SU\tI \u001e\u0003\b\u0012\u001bZ",
         "O|\u0000\u001a\u001c\u000bP<Y\u000ez\u000b\u000e.W-42NnqL\u00151kbqFJ,g[e+8'EgX\u000f\u001e\u001fMK\b>\u00056\u001arf(\u001d-EX\u0004\u0006C\u0014X<r\u001d \u0011aiC\n\u001cTF]F\tC\fpS\u0000\u0016C\u001fhzs<8UByw\f:%\u007fzu+%-\u00129`L\u0011\u0013\u0018OqwE\u0004Ac\b\u0015D_G>8N\u0011\u0005K3\bF\u001a\u001fM\u0002",
         "$@\u000e}\u00126!\u0019\u0002\u0014\u00192\u0012\u001e\n{\u001c$\"y\\\u007f\u0013 \u007fITt\t&N",
         "h\u0016*L]zy\u00188\u000f?s%X\n\"OFP6q\tpTc\bz\tg{j5\u001d4esb\ny3zO`(!\u0010xl49|7xRG)&\b|xiJ|/nSc\u0017~\u0003\u0007tj=-\u0014\u0002RC\r\u00077E}y.)4_dJN\u007f\u0015O{e\u0019 ;[-yI#\u001dT}`E9r\u0006}b\u001dqB\u000evx\u001b@",
         "\"\u000bM<\u001cj$\u0003Cwcd-\u001bF)\u000fVp\\\u001cvc>*\u0004G~\u0001?q\u0002\u001aN\u0001f;\u0017Y/\u001b8z^&",
         "u4$\u0002j\ry $@\u0000\u0012:|^\u001fz\u0011t\fX\rF8'l,BM\u0013z\f_\u001d^N|:q;@<|`o\u001b;\u001cli_Gp\tX0I\u001fa\u0018Ult0Y\u0012V\u0013%#nH{\tO-L\u0016x\no=|1[!d ;\u0015&\fN8a\u0016k\u0010t/\\\u000e)\u0017Z2X\u0011z\u000eY\u007f:\u0017(iy\u0000c\u001c&a\u0015Fk\u001c\u007fa%N`\u0006yP",
         "Ok\fc^2P+Uw82\u000e9hNi<p(RR^6Bv]nY*lDmkt-~{\bcEmn^mrt1Z|Lqq\u001cMPM5Y+_G\fs\u0001(IG\u0005Q]\u0012iDv6c+\u001dhUQR:eNEWh\u000expre[\u0005YPSWD\fLkO1\u0007\u0011htq\u000eVfEyLnVj\u001dd4l_,RjUv\u0001m\u001b\u0015\reS>\u0013%\u0005nI8\"vI>G1\u001b+VoUW",
         "f(!qa\u001474xz\n\"\u001e<\u0017Zk\u001b5'{Q7I$\u0004\u0019O5)\u0003#\"poHg\u0004!y{H\u0003\u0004|kC++\u001a\u00166u)\u0013\t/`w\u0014\u0018z,7D\u001d\u0014#\tqF\n\u0003+\u001bWR\u000b\u0005\u0014wAN\u0015\u001a{$qx\u001ef\u0007!VZ64}\u0017PJ\u001b\u0010\u000362J\u0000:\b\u0006\u000bl\u0016;:60v\r$|F1jNc(9ha@kD",
         "\n{\f~j`T F{\n>B0*T[0<!\u0010Hl:\u000e\u007f\u001ftk& M/qF!2rJywa\"W/hF=\u0016u\u000ekC\u0010\u0001Y\u000f/k'\u0013NNi3$\u0005NGKo\u001e%M4,Q'Qa\u0017K`6)G\u0007MZ\u00024y0\u007fi\t\u0015Y\u0011Mv\u0000\u0000b\r+5\u001d$}3\u0014o>\u001c%\u0004{e)\u0003bv+`8\u000f,\u0014*;>R\u001c\u0016v2 \ry\u0015uibn!\u0012hg!\u0010qOs5[",
         "c\u0013r\u0006y\u0016x\n~YG\u0017g\u0013r\u0003+%1V/Xwr:\u0011}\\*Mj\u000fmUG",
         "jKu,\\1#Kacmlw\u001c;s4x\u001aUlLS0 _Dm\tG`mmU!5?@s\"\u0001n\u0004\nnU\u0002wb]Tp\u001cg\u0007Avq?g\u0018w5I j:JUqQs2q`\u007f\u00017\u0007B3A\fu%wq|0W%Zl,\"Qk]RN\u0017X\u0004RVk6h\u0015\u0000i\u0013Wie\tfl\u000ebk\u0001\n)\r7b\\up\u00069j07w\u0011d!Ng*\n6[",
         "0\u0012w.kc2\u0002{p\u000e5d\u001e@&j'db#tq8e\u000ftt2!\t",
         "/_[j$\u0015c\u0007D`G\u0007|\u0012i'=\u0012|\b^\u0010=\u0005x\rC<(\"u\tI9GW{\rCj%V \u000b\u001eZ",
         ";\u000b\u000e:K?k\u0016\u0017(,%c\u0014\u00034E)Z\u001a\u0003$AO=\u0018\f0\u001d\u007f5\u0013\u00166,",
         ".5\u0017*\u0002X~+\u0007#o\u0002s7\u0018u\u00030 rD#Qg$+F+\u0003\u0018} H#oZz7\u0015h\u0011\n',G\u0012",
         "HQM=UtSHAbkuLQM8\u0007G\u001f\u0015\u0011`k~\u0010JA'\u000b~\u001c\u0012\\_",
         "\u00057l\u0015\n0\u0018fv\u0006qb\u000e<|\u0013/e\u000e&xo\u0011fUg)\f\u000bkU6\u0015",
         "1\n`I=*\"\u00058G\u0002\"qE\u0011QG\u00003%\u0017rI\u001f\u0007\u0012\u001cfi\u001b\u000fU\u001aU]*l*\u0017gn|1\u0019\u0000J\\<?(\u0012PO\u0017$\u0014.HX\"'7\u001dtl|?\u0017d\u001dK\u001e\u0004/\u0018fN\u001d\u0002&-\u0013\\~=8\u0019qd<f\u0006'NG9\u0005V>\u001cF|l\n6tN#4\u0007 -b%e\u0012?Ha&>P\\",
         "3|r;&n1l~eC2& G\u001a\u0012<X1}\u0006%6jor:\"*D]B?\u000f-Vb'7>mFGB&\u000f1rec%\n\u001ceIba\"+w^#'z(a^*\u0005&\u0012A]Yb\u0018+5qz\u0005):MWj\u0003\u0013\u000ePi]1 \u0005qI|\u0003?\fdr`e|\u0011@m^Zx<31\u007f48-ov\u001ba2m4qq4$(6\f\"**6o5 :&h\n",
         "yV3-\u000eI:V32q\u0012%\u0013l8\u001d qS7cqN#\u0004enAF(\u001ec_",
         "h\r8WA\u0005=O,N\u007fQ/\u0018``\u0019fR\n/f\u001bM?Pm\\\u0015}=\r>SBvR\u000e/`.Z^_\u000bn\u0019];F\u0012aAUDj?KDwc^h\u0013&hb\u0005/B\u0004Y~tkwF_F}4o2Wzu*E\u0000plJ\u0018i/KlO\u000e\u0016D}^}\u0001\u0015O\u007f]k\u0018,ET=\r=S\u001c_3\u0005Q\u0015\u0014_j\u0005a\u001d\u001fEl4",
         "|c\u0019\u0012FC~s\u0015L#\u001fi?K(\u007f&(I\u00120g\u001b|H\u0012+\u001b\n\u001diH\u000fr>\nR2Ke\b4/+\u0012\u001f#\u0017R2\u000bAA\u001aW\u0016)\u0018A\u0014#\u0015\rd+!t\u001c\bS3 v;3\u0019\u0004\u0017V\u000fNc<(v\f,\u007f 4jM(j+*p\u0002Ij3\u0005k\rNR\u0011 p\bs\u0019\u001a{*\u001c\f@\u0011u\"pJH\u0011,\"@BC\u000b*\u0013",
         "E\t_{DOT\u0007M8&F\bGp\u007f\u001aYz\u0017|\u001c\u0019q\u001f L+^E~0\r\u001dy`z&\u000f\u001ba\u007fiRo\u0000C]I\u0016y\u001dAiX9z,VbtQ\b\u0015\u001den\u0000^+L\u007f\u001b7W\u000b\u001cy\u001a\u0012st`m~\u0016I\u001b|yY\u0005y\u0004[\u0019B[p5G\u001eZ\u001aqyV}v\u0015rE\u001bGX\u0006O;K\u001aCT5",
         "&_'?KowC~4 maV\u001d8\u007fMg\u000f\u0018\u000f|RYZ'\bNWKN.<|GFo!\u0019RRst\u001a\u001dcS#|%tLhWY9\u001bBk%T{\u0004\u007fT\"t\u007f\u000f}h~\u000b+\u0003N[A_|\u001d\u001dpPM>7\u00197TX\u0004\bDD`N\u001f7La[h\u000e\bZqaW2E\u001d0eQ,(J0&H@xDwwI>(\u0019l%3",
         "_&\u001aq0i\u0016&\u000e>\u00014Bq<.J3+\u0000/\u0011a\f\r\u0000\f0z\u0016P\u0001U\nb4\u000f\u0007\u0015-F#W\u0003<\u00021\u001f.#8*b;/\r>,>8#\u0019\t\u0005Nl#g^\"g\u0018\n,\u00035d\u001f!\u001a]~j\u000f\n:\u0014w=\u0001\u0007&!vP\u0010\"\u00027\t^!1`<\n;\u00163<UN>;\r<U,?`\u000baewj:\u0007lU\u007fa \u0001]_.?h\u0002\"\u0006%1`ng\u0005p8=\u0011>\u000e~0Q",
         "FD\u000ecz*\u0016Z\u001ej\u0017p\u001bF\u0001<{BH\u0005\\`-\u0015LZ_b{j\u0015QQj\u0017",
         "s4a\u001bb w*b\n\\\"9x[\u0005>\u0006w2X\u0016c\u0004do&4c'P\u001d$\u0011\u0018\u0015\\em\u00118\u0003p;f\"#(H4q\u00026){/L\u001c7\nM\u0004~\u001c'\u001dk\u0006|*!;O2_\u0001\u00045n\u0015b>\u0002?g\u001d$$`\u000eD\nW\u0004`;gk$*7\u0017T\u001bC\u001a`\u0002\\?D{c-v5,\u0019bvph\u001cA<y,8c\u00187w$T%\u00107.$d-\u001b-(\u0015",
         "\fh\u007f|\u0001w\u0017qs#?v\bh\u007fySD_(/$\u000f\u0013\\\u007ftw\u000e#Ttnq?",
         "gSMN\u001a\u001cbQ\u0002By\u0005`\u0013RO\u001574P\r\u0017F`2\u0005QII\u00023^W\u0014y",
         "U;B\u001c#\t\u001c;VS\u0012THlS\u001eRO\u0015\u001c\u0000\\P_\u0004yLBNx\u001d)De\"L!\fV[Kr*,q\u001eM\u000f&=V^)}4\u007f\u0003Z,j\u001f\u001d_eTS8\u0003wBSi_ Xm(p>\u001bD\u001f*z\\\u0000fLMP(\u001cY]_\u000f$*bXpR\u001c>_aLZU\"\\#(QZyQ\\qZTq=\u0019r\u000f],B@y\u0001U@\u0000Gn\\\u001e>P\u001au\u000ed"
      };
      m = var6;
      String[] var7 = new String[67];
      var7[1] = "java/lang/Boolean";
      var7[3] = "java/lang/Integer";
      var7[8] = "java/lang/Void";
      var7[24] = "java/lang/Float";
      var7[30] = "java/lang/Double";
      var7[34] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoTool";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Equips the best tool to use on a block for you.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Vanilla";
   }
}
