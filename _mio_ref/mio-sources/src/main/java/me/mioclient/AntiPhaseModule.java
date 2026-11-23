package me.mioclient;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.AbstractBannerBlock;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BannerItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.CollisionView;

public class AntiPhaseModule extends Module {
   private static MultiTaskModule m$$Nm2lZYky6pL5XQqeMTxe2KVWZYZcH2jK0i0mBMMtWomOhpLvU2J5EBqSzXuENeAnbyGhhqAlvnBTrwrMrswaAxVO1C67EdYUO;
   private MioType0042 m$$Mb90N2DkTgC8zjBX94ST3tSsRYwr2po1f8lK8XHDVXuRyn8NZpPzSytmjPUuaIFpNM1dQJ8RH9wfDFygunHq2uktxIFzkfNC0;
   public MioType0042 m$$lnlF1kC9EffM6YxftQd99wYNSleZy99d3KaFAOXSnazpiusXQdwZBDfReghEFLgcDXkYgyIm5SvHyOgLzgDadouG8WADq84W5;
   private MioType0042 m$$3P0CSANfsedkO5jbfUEC1KlRj3jt0HmS14gwuVazmLji2eoaoaR2YhaJLdeZowJeCrwQsS6o4gFbSvOPGU1ci1OBU7AHa4UId;
   protected MioType0042 m$$97N1RH826Z2d5ElHFaZNFJJxN2qOoNEh4FSJr1w9xRUUfexqJkAf2zKtirPp9WAWw0cqTeCp2nJkRl2jWhAg10KHkzHEX2dw5;
   protected MioType0042 m$$n73s38vZ5Ef8at1xf0FsvGiQbeSwgXsTa0vcWh6oFA8tjVDnSkhpTNNrYoP6e2JUFnGCjfX4VMudpGNrKTtryn5PVR7KJtsyE;
   protected MioType0042 m$$bO806patpWZEFCSB2FpvYCWulpufsvFA1UoQv7l2985kioqELxd8eGsYHM71tr6xxpgWZFljwiWfALtpiUaSY166auWn8HuQm;
   protected MioType0042 m$$hdIVoVfSVRiKGoxdviRuxjzldgzjh34inY78Teaij8OLHZoCPaOpmuZH9e9K4OyWnJ1hP06xDFFPb1nImTPrEuhNZddSXqDcb;
   protected MioType0042 m$$EhAOTEEqidPjlQNkvxlL81cYPX7DFZRSHjbBSLxUyw097GztuxDukHHTbcEa8QApCj3FounBXYUZzB6a9zAHQChTlQUBIyZTS;
   protected MioType0042 m$$ovVd5HfcKQIRyKSKl6lJ74XnGq0N9wPN2BJgq4Mc9qKR5ib7oKA7njrcFVtVCmb1GVSVC6sFJIeQlbbwlOP2AfCB7rdXWE1Qz;
   protected MioType0042 m$$fUJoAoewc5ugHbtzbOekBBOttDWU0CrLLJZMGxuSj097fUawsOtTBEKPo25IROWKRWDCGeJdlnw3iER5d3cM8rO2iUAi2tKto;
   protected MioType0042 m$$RGkr8S0XKdv8zEBU1ovLflaE5mMgIMbBrhOEzz4mkKxSeozx9X4wxKlksPtgAFurKwjduhIziJj7LvnSlPLUYJ6uCXrlgIrgf;
   protected MioType0042 m$$iwgBUP0ZuJSao6QDUSWt0LBPuOB7fymTZgfZQf1kBx8fYJpxUlqegBDWhByjNzDGdkztuGuifscJ4RoBN8fT8kH90hVPjEHfP;
   protected MioType0042 m$$r37CcOGAKpY2anX8wVJ2TQUZwUv0BT2DpLAY9izHF79S2oUiGPvTBNYL8VCYc1yVfyrKwbeio7MdeMnzLFd1W64vkmqMyZYIE;
   protected MioType0042 m$$FtaWBgEd1gwHhqmxPFDHGYcysDQwwSlWbBEsc7xH7VmHfpQviKT7oJIbrp3RWFhd5DCvFdbovvwQXkdgvwEp2XFdnTBrkcTY4;
   private final MioType0557 m$$OV119h1ogF5ClrOcu5LpH3Q2w1j3QN3OL6PJglSz39zr99Kn2AEzQfKypfxYoOLxeWrSUcz3WcXFpRYY1VfirzyMvlgfypnDN;
   private AntiPhaseModule.MioType0564 m$$nnymmQO0K2HXmSOxLU06vpcSFoCIzwcAR2cQnBcLvH8jnEIK5w77zd9Uq85kqxXFG1TJgiKBgfeAbCaA9Iw7SiaAhOqopGrTH;
   private boolean m$$Y5BMUFXUSTKjDpCSa8Mdv9cRAWWNkUNqBF3ksnBCDjr2ggJscWdYxALMkK1Xal5WXVXPRd22MiatlOFn437C8bH4dyQx7t8hS;
   private static int protectionSeed = 1868789216;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AntiPhaseModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      AntiPhaseModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$OV119h1ogF5ClrOcu5LpH3Q2w1j3QN3OL6PJglSz39zr99Kn2AEzQfKypfxYoOLxeWrSUcz3WcXFpRYY1VfirzyMvlgfypnDN = new MioType0557();
      this.m$$nnymmQO0K2HXmSOxLU06vpcSFoCIzwcAR2cQnBcLvH8jnEIK5w77zd9Uq85kqxXFG1TJgiKBgfeAbCaA9Iw7SiaAhOqopGrTH = null;
      MioType0093 var10000 = MioClient.m$$tn3qOUlrze9I3dIhS9u0kEUKL4AARWSwIgvd7I5nJPj8mHtDkL95ygNaabAKESjADPYQELC3zzqiSAO2deulWxG2GQ63v3NsE;
      MioType0093.MioType0095 var3 = new MioType0093.MioType0095(
         this,
         this.m$$fUJoAoewc5ugHbtzbOekBBOttDWU0CrLLJZMGxuSj097fUawsOtTBEKPo25IROWKRWDCGeJdlnw3iER5d3cM8rO2iUAi2tKto,
         this.m$$RGkr8S0XKdv8zEBU1ovLflaE5mMgIMbBrhOEzz4mkKxSeozx9X4wxKlksPtgAFurKwjduhIziJj7LvnSlPLUYJ6uCXrlgIrgf,
         this.m$$iwgBUP0ZuJSao6QDUSWt0LBPuOB7fymTZgfZQf1kBx8fYJpxUlqegBDWhByjNzDGdkztuGuifscJ4RoBN8fT8kH90hVPjEHfP,
         this.m$$FtaWBgEd1gwHhqmxPFDHGYcysDQwwSlWbBEsc7xH7VmHfpQviKT7oJIbrp3RWFhd5DCvFdbovvwQXkdgvwEp2XFdnTBrkcTY4,
         () -> {
            boolean var0 = true;
            return var0;
         },
         this.m$$r37CcOGAKpY2anX8wVJ2TQUZwUv0BT2DpLAY9izHF79S2oUiGPvTBNYL8VCYc1yVfyrKwbeio7MdeMnzLFd1W64vkmqMyZYIE,
         450
      );
      MioType0093 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0516 var1) {
      MioType0557 var10000 = this.m$$OV119h1ogF5ClrOcu5LpH3Q2w1j3QN3OL6PJglSz39zr99Kn2AEzQfKypfxYoOLxeWrSUcz3WcXFpRYY1VfirzyMvlgfypnDN;
      MioType0042 var7 = this.m$$97N1RH826Z2d5ElHFaZNFJJxN2qOoNEh4FSJr1w9xRUUfexqJkAf2zKtirPp9WAWw0cqTeCp2nJkRl2jWhAg10KHkzHEX2dw5;
      Integer var8 = (Integer)var7.getValue();
      long var10001 = var8.intValue();
      int var12 = -368287667;
      long var10 = var10001;
      MioType0557 var9 = var10000;
      if (var9.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var10, var12)) {
         MultiTaskModule var54 = (MultiTaskModule)NativeBridge.module(MultiTaskModule.class);
         AntiPhaseModule var14 = this;
         MultiTaskModule var13 = var54;
         if (!var13.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var14)) {
            int var2 = 0;
            ClientWorld var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            List var16 = var15.getPlayers();
            Iterator var3 = var16.iterator();

            while (true) {
               Iterator var17 = var3;
               if (!var17.hasNext()) {
                  break;
               }

               Iterator var18 = var3;
               AbstractClientPlayerEntity var4 = (AbstractClientPlayerEntity)var18.next();
               int var21 = -1241930896;
               AbstractClientPlayerEntity var20 = var4;
               AntiPhaseModule var19 = this;
               this.m$$Y5BMUFXUSTKjDpCSa8Mdv9cRAWWNkUNqBF3ksnBCDjr2ggJscWdYxALMkK1Xal5WXVXPRd22MiatlOFn437C8bH4dyQx7t8hS = var19.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(
                  (PlayerEntity)var20, var21
               );
               int var24 = 61687858;
               AbstractClientPlayerEntity var23 = var4;
               AntiPhaseModule var22 = this;
               if (var22.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad((PlayerEntity)var23, var24)) {
                  int var26 = 1843063643;
                  AntiPhaseModule var25 = this;
                  MioContract1180 var55 = var25.m$$UjNDSk0YCa9ZQe13nsUywDkrJNMJgn5jTCuxHpgK246rltRQYGSHv4PnukaCZ10cBVC9nAoMKLd6frQaSsNKQSqSfaj9uP9MS(var26);
                  AbstractClientPlayerEntity var29 = var4;
                  AntiPhaseModule var28 = this;
                  MioContract1180 var27 = var55;
                  MioType0426 var5 = var27.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var28, (PlayerEntity)var29
                  );
                  if (var5 != null) {
                     MioType0426 var31 = var5;
                     AntiPhaseModule var30 = this;
                     if (var30.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31)) {
                        MioType0042 var32 = this.m$$bO806patpWZEFCSB2FpvYCWulpufsvFA1UoQv7l2985kioqELxd8eGsYHM71tr6xxpgWZFljwiWfALtpiUaSY166auWn8HuQm;
                        Boolean var33 = (Boolean)var32.getValue();
                        if (var33) {
                           int var35 = 1963189870;
                           MioType0426 var34 = var5;
                           Vec3d var56 = var34.m$$yUgc7GiJJggoQlsoU5pqhJ5QSa7Vdk6bMRzMZ3p2xEOEU2G87iXKm8QS3HgOBffPprJzucFhu4g5Za2hN4XooAtHNSvFzfmwm(var35);
                           int var37 = 628622988;
                           Vec3d var36 = var56;
                           float[] var6 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                              var36, var37
                           );
                           byte var40 = 25;
                           float[] var39 = var6;
                           MioType0626 var38 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                           var38.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var39, var40);
                        }

                        MioType0042 var41 = this.m$$ovVd5HfcKQIRyKSKl6lJ74XnGq0N9wPN2BJgq4Mc9qKR5ib7oKA7njrcFVtVCmb1GVSVC6sFJIeQlbbwlOP2AfCB7rdXWE1Qz;
                        Boolean var42 = (Boolean)var41.getValue();
                        if (var42) {
                           MioType0093 var57 = MioClient.m$$tn3qOUlrze9I3dIhS9u0kEUKL4AARWSwIgvd7I5nJPj8mHtDkL95ygNaabAKESjADPYQELC3zzqiSAO2deulWxG2GQ63v3NsE;
                           int var44 = -1625422214;
                           MioType0426 var43 = var5;
                           Box var47 = var43.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var44);
                           AntiPhaseModule var46 = this;
                           MioType0093 var45 = var57;
                           var45.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var46, var47);
                        }

                        var2++;
                     }

                     MioType0042 var48 = this.m$$n73s38vZ5Ef8at1xf0FsvGiQbeSwgXsTa0vcWh6oFA8tjVDnSkhpTNNrYoP6e2JUFnGCjfX4VMudpGNrKTtryn5PVR7KJtsyE;
                     Integer var49 = (Integer)var48.getValue();
                     if (var2 >= var49) {
                        break;
                     }
                  }
               }
            }

            if (this.m$$nnymmQO0K2HXmSOxLU06vpcSFoCIzwcAR2cQnBcLvH8jnEIK5w77zd9Uq85kqxXFG1TJgiKBgfeAbCaA9Iw7SiaAhOqopGrTH != null) {
               if (this.m$$nnymmQO0K2HXmSOxLU06vpcSFoCIzwcAR2cQnBcLvH8jnEIK5w77zd9Uq85kqxXFG1TJgiKBgfeAbCaA9Iw7SiaAhOqopGrTH.b) {
                  int var51 = -213459677;
                  int var50 = this.m$$nnymmQO0K2HXmSOxLU06vpcSFoCIzwcAR2cQnBcLvH8jnEIK5w77zd9Uq85kqxXFG1TJgiKBgfeAbCaA9Iw7SiaAhOqopGrTH.a;
                  MioType1253.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var50, var51);
               } else {
                  int var53 = -1456070922;
                  int var52 = this.m$$nnymmQO0K2HXmSOxLU06vpcSFoCIzwcAR2cQnBcLvH8jnEIK5w77zd9Uq85kqxXFG1TJgiKBgfeAbCaA9Iw7SiaAhOqopGrTH.a;
                  MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var52, var53);
               }

               this.m$$nnymmQO0K2HXmSOxLU06vpcSFoCIzwcAR2cQnBcLvH8jnEIK5w77zd9Uq85kqxXFG1TJgiKBgfeAbCaA9Iw7SiaAhOqopGrTH = null;
            }

            return;
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0426 var1) {
      MioType0042 var7 = this.m$$Mb90N2DkTgC8zjBX94ST3tSsRYwr2po1f8lK8XHDVXuRyn8NZpPzSytmjPUuaIFpNM1dQJ8RH9wfDFygunHq2uktxIFzkfNC0;
      MioEnum0319 var8 = (MioEnum0319)var7.getValue();
      Item var2 = var8.m$$RnC9ZVOaz4XbgjLgTbfd4orKswfxFX4mRkAzI6XyvOz01x9lZgdTp3TCEkZBCcHk7PIy1vxmqwDqN1vR4Q9NFCi44VUdqw3hP();
      int var10 = -1693824131;
      Item var9 = var2;
      int var3 = MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9, var10);
      Item var11 = var2;
      int var4 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var11);
      if (this.m$$Y5BMUFXUSTKjDpCSa8Mdv9cRAWWNkUNqBF3ksnBCDjr2ggJscWdYxALMkK1Xal5WXVXPRd22MiatlOFn437C8bH4dyQx7t8hS) {
         java.util.function.Predicate<net.minecraft.item.ItemStack> var10000 = var0 -> {
            ItemStack var1x = var0;
            return var1x.getItem() instanceof BannerItem;
         };
         int var13 = 140598435;
         Predicate<ItemStack> lambdaLocal12 = var10000;
         var3 = MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(lambdaLocal12, var13);
         var10000 = var0 -> {
            ItemStack var1x = var0;
            return var1x.getItem() instanceof BannerItem;
         };
         boolean var15 = true;
         Predicate<ItemStack> lambdaLocal14 = var10000;
         var4 = MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal14, var15);
      }

      ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var17 = ((PlayerEntity)var16).getInventory();
      int var5 = var17.getSelectedSlot();
      if (var3 == -1 && var4 == -1) {
         return false;
      }

      if (var3 != -1) {
         int var19 = 1002650110;
         int var18 = var3;
         MioType1253.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var18, var19);
         this.m$$nnymmQO0K2HXmSOxLU06vpcSFoCIzwcAR2cQnBcLvH8jnEIK5w77zd9Uq85kqxXFG1TJgiKBgfeAbCaA9Iw7SiaAhOqopGrTH = new AntiPhaseModule.MioType0564(
            var5, false
         );
      } else {
         int var21 = -213459677;
         int var20 = var4;
         MioType1253.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var20, var21);
         this.m$$nnymmQO0K2HXmSOxLU06vpcSFoCIzwcAR2cQnBcLvH8jnEIK5w77zd9Uq85kqxXFG1TJgiKBgfeAbCaA9Iw7SiaAhOqopGrTH = new AntiPhaseModule.MioType0564(var4, true);
      }

      int var23 = 1963189870;
      MioType0426 var22 = var1;
      Vec3d var10002 = var22.m$$yUgc7GiJJggoQlsoU5pqhJ5QSa7Vdk6bMRzMZ3p2xEOEU2G87iXKm8QS3HgOBffPprJzucFhu4g5Za2hN4XooAtHNSvFzfmwm(var23);
      int var25 = -1152747052;
      MioType0426 var24 = var1;
      Direction var10003 = var24.m$$3Qk2NqccWCwh5Uu92ID0bLSknybZ8JN9ubDh5dnLTqFLZgXN06Q7L2e4S3YocLjAXsZ2MNGKxtKdjkAlMcH0BsRsUm1FA7DaB(var25);
      int var27 = 127602734;
      MioType0426 var26 = var1;
      BlockHitResult var6 = new BlockHitResult(
         var10002, var10003, var26.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var27), false
      );
      MioType1463 var32 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
      Runnable var10001 = () -> {
         BlockHitResult var2x = var6;
         Hand var1x = Hand.MAIN_HAND;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1x, var2x);
         MioEnum0366 var5x = MioEnum0366.INTERACT;
         Hand var4x = Hand.MAIN_HAND;
         MioType0038 var3x = MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
         var3x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4x, var5x);
      };
      int var30 = 1283266303;
      Runnable var29 = var10001;
      MioType1463 var28 = var32;
      var28.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var29, var30);
      return true;
   }

   protected boolean m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(PlayerEntity var1, int var2) {
      PlayerEntity var4 = var1;
      if (((LivingEntity)var4).isAlive() && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != var1
         )
       {
         PlayerEntity var5 = var1;
         if (!var5.isSwimming()) {
            PlayerEntity var7 = var1;
            MioType0973 var6 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (var6.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var7)) {
               return false;
            }

            PlayerEntity var8 = var1;
            Set var9 = MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((LivingEntity)var8);
            if (var9.size() != 1) {
               return false;
            }

            int var11 = (1885623828 + (~var2 & protectionSeed) ^ var2 >>> 3) - -1114777728;
            PlayerEntity var10 = var1;
            BlockPos var10001 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
               (LivingEntity)var10, var11
            );
            int var14 = 932426766 - (-1868789217 | var2) ^ var2 >>> 1;
            BlockPos var13 = var10001;
            AntiPhaseModule var12 = this;
            if (var12.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var13, var14)) {
               return false;
            }

            int var15 = 1287195786;
            int var55 = (Integer.reverseBytes(var15) ^ var2 - 37) + 43 << 16;
            int var16 = 1287195786;
            int var17 = (var55 | (Integer.reverseBytes(var16) ^ var2 - 37) + 43 >>> 16) ^ 1868789257;
            int var19 = Integer.reverse(var17) - 37;
            PlayerEntity var18 = var1;
            if (!MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn((LivingEntity)var18, var19)) {
               return false;
            }

            MioType0042 var20 = this.m$$hdIVoVfSVRiKGoxdviRuxjzldgzjh34inY78Teaij8OLHZoCPaOpmuZH9e9K4OyWnJ1hP06xDFFPb1nImTPrEuhNZddSXqDcb;
            Boolean var21 = (Boolean)var20.getValue();
            if (var21) {
               PlayerEntity var22 = var1;
               Box var23 = ((Entity)var22).getBoundingBox();
               double var10000 = var23.getLengthY();
               long var24 = 4607182418800017408L;
               if (var10000 <= 1.0) {
                  return false;
               }
            }

            MioType0042 var26 = this.m$$EhAOTEEqidPjlQNkvxlL81cYPX7DFZRSHjbBSLxUyw097GztuxDukHHTbcEa8QApCj3FounBXYUZzB6a9zAHQChTlQUBIyZTS;
            Boolean var27 = (Boolean)var26.getValue();
            if (var27) {
               int var29 = (-540497212 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 16777216;
               PlayerEntity var28 = var1;
               double var52 = MioType0993.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(
                  (Entity)var28, var29
               );
               long var30 = 4625759767262920704L;
               if (var52 > 18.0) {
                  return false;
               }

               PlayerEntity var32 = var1;
               Box var53 = ((Entity)var32).getBoundingBox();
               long var33 = 4590429028186199163L;
               long var35 = 4590429028186199163L;
               double var42 = 0.08;
               double var40 = 0.0;
               double var38 = 0.08;
               Box var37 = var53;
               Box var3 = var37.expand(var38, var40, var42);
               Box var46 = var3;
               PlayerEntity var45 = var1;
               ClientWorld var44 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               if (((CollisionView)var44).isBlockSpaceEmpty((Entity)var45, var46)) {
                  return false;
               }

               PlayerEntity var47 = var1;
               if (!MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var47)) {
                  return false;
               }
            }

            ClientPlayerEntity var49 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerEntity var48 = var1;
            float var54 = ((Entity)var48).distanceTo((Entity)var49);
            MioType0042 var50 = this.m$$3P0CSANfsedkO5jbfUEC1KlRj3jt0HmS14gwuVazmLji2eoaoaR2YhaJLdeZowJeCrwQsS6o4gFbSvOPGU1ci1OBU7AHa4UId;
            Float var51 = (Float)var50.getValue();
            return var54 <= var51;
         }
      }

      return false;
   }

   protected boolean m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(BlockPos var1, int var2) {
      Box var10000 = new Box(var1);
      long var6 = 4591870180066957722L;
      double var13 = 0.0;
      double var11 = 0.1;
      double var9 = 0.0;
      Box var8 = var10000;
      Box var3 = var8.stretch(var9, var11, var13);
      ClientWorld var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var16 = var15.getEntities();
      Iterator var4 = var16.iterator();

      while (true) {
         Iterator var17 = var4;
         if (!var17.hasNext()) {
            return false;
         }

         Iterator var18 = var4;
         Entity var5 = (Entity)var18.next();
         if (var5 instanceof ItemFrameEntity) {
            Entity var19 = var5;
            var10000 = var19.getBoundingBox();
            Box var21 = var3;
            Box var20 = var10000;
            if (var20.intersects(var21)) {
               return true;
            }
         }
      }
   }

   // $VF: Could not properly define all variable types!
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected me.mioclient.MioContract1180 m$$UjNDSk0YCa9ZQe13nsUywDkrJNMJgn5jTCuxHpgK246rltRQYGSHv4PnukaCZ10cBVC9nAoMKLd6frQaSsNKQSqSfaj9uP9MS(int n) {
        me.mioclient.MioType0042 mioType0042 = this.m$$Mb90N2DkTgC8zjBX94ST3tSsRYwr2po1f8lK8XHDVXuRyn8NZpPzSytmjPUuaIFpNM1dQJ8RH9wfDFygunHq2uktxIFzkfNC0;
        me.mioclient.MioEnum0319 mioEnum0319 = (me.mioclient.MioEnum0319)mioType0042.getValue();
        return switch (me.mioclient.AntiPhaseModuleEnumSwitches.m$$nbob9nKUDjxnjDt0uL4V8d310mIAFR96DcFxNkNz6RcXpKjflyGAmCkKYcGTM0R0kJTv0PDLChokvtllle14R0Z4e6i0Xuldy[((Enum)mioEnum0319).ordinal()]) {
            default -> throw new MatchException(null, null);
            case 1 -> new me.mioclient.MioType0137();
            case 2 -> new me.mioclient.MioType0846();
            case 3 -> new me.mioclient.MioType1112();
            case 4 -> {
                int var5_4 = (-1168125586 + (n & 3) ^ 0) - (n & 0x10000) ^ 0x1000000;
                AntiPhaseModule var4_5 = this;
                yield var4_5.m$$maWc3GueMTeA74JiYjuMuyfZq5LughbkmHM85dCOroyl1URrfVEu7vpzYVN4bbzchq6Q9THMCiCwsSEHIb5uLS1JndsP7sy0B(var5_4);
            }
        };
    }

   protected MioContract1180 m$$maWc3GueMTeA74JiYjuMuyfZq5LughbkmHM85dCOroyl1URrfVEu7vpzYVN4bbzchq6Q9THMCiCwsSEHIb5uLS1JndsP7sy0B(int var1) {
      return this.m$$Y5BMUFXUSTKjDpCSa8Mdv9cRAWWNkUNqBF3ksnBCDjr2ggJscWdYxALMkK1Xal5WXVXPRd22MiatlOFn437C8bH4dyQx7t8hS ? new MioType0846() : new MioType0041();
   }

   protected boolean m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(PlayerEntity var1, int var2) {
      int var5 = (int)(535868145L ^ var2 >>> 8);
      PlayerEntity var4 = var1;
      BlockPos var3 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((LivingEntity)var4, var5);
      MioType0042 var6 = this.m$$lnlF1kC9EffM6YxftQd99wYNSleZy99d3KaFAOXSnazpiusXQdwZBDfReghEFLgcDXkYgyIm5SvHyOgLzgDadouG8WADq84W5;
      Boolean var7 = (Boolean)var6.getValue();
      if (var7) {
         int var8 = ((-1667224868 + (protectionSeed - var2) >>> 6 | -1667224868 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
         int var10 = Integer.reverseBytes(var8) ^ protectionSeed;
         BlockPos var9 = var3;
         if (!(
            MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var9, var10) instanceof AbstractBannerBlock
         )) {
            return true;
         }
      }

      return false;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "b1sl\u00c2[\u00e5\u00bbf\u0013\u0087A\u0000\u00d3Y0\u0087\u00c8P\u00bc=~\u00dc\u0099^bi\u00fcl\u008061\u00d7\u00b7\u001a\u00e9U\u0019\u00d9\u0000\u00b8\u00e2]lgW\f\u00a2\u00c0\u00d6\u00f1\u00a6\u0016",
         "D}\u0095e\u0018\u00808\u0006/"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         3709607064785420809L,
         6491180355321758861L,
         748914880278018568L,
         -3599212611745984123L,
         619617335131042887L,
         -4889995535774709208L,
         2292935295622375454L,
         -3875981019755939135L,
         9173481103302744918L,
         -4249947727635062782L,
         3640896505791073442L,
         -3196982264435295628L,
         6039317952382363260L,
         -8995278909278601154L,
         4017278668273714606L,
         -8279738874764384707L,
         -8645543516288975807L,
         -2576281165908593806L,
         8217208862750933905L,
         5317950271677425619L,
         2524990699220204083L,
         -7214668963584957396L,
         5089156218312441691L,
         -7193844171062641970L,
         -8194279514849619590L,
         4173679295490155021L,
         -8343809175441174722L,
         -6962909282901423587L,
         4627946098790332542L,
         1842545585608000428L,
         -1977071558537333577L,
         -518118456237037228L,
         -8515276337895062642L,
         -2556631185094791276L,
         -3209206805866184747L,
         -3189157858166790056L,
         4574838293544934547L,
         3032711361350776073L,
         1735053778270745141L,
         -8068620047154040589L,
         -219205848820006025L,
         -2966434392074717071L,
         -6004314578424311438L,
         -7237004098269501693L,
         -4539656284377286093L,
         -1138997074844824934L,
         7701874253780206494L,
         -1152491359576025170L,
         4961322978554755557L,
         7336264809663616629L,
         -2135980849801279404L,
         -7436631616624472210L,
         -8744837566353641839L,
         8931574397867111036L,
         1777475026735511011L,
         -3892013369168591362L,
         1390972375923350644L,
         -5073609130934239133L,
         2008410440611540037L,
         -6446413594088988549L,
         -252766077290275826L,
         6579134285994572157L,
         -5291978136569965794L,
         1824901559667346159L,
         2019056561219864324L,
         565702877137461333L,
         -1498321197481760360L,
         -5046854620962706188L,
         4038678487081312882L,
         4214427566411943852L,
         -3654943284949760471L,
         4990160996385575783L,
         -2687778878148305736L,
         -5373986160471290529L,
         -6956883090699854389L
      };
      g = var2;
      Integer[] var3 = new Integer[75];
      h = var3;
      long[] var4 = new long[]{
         5793265600086208099L,
         4888812389534786470L,
         1182737827677142317L,
         1245861957685732557L,
         4161634271834078068L,
         8244724620473066246L,
         322370154956063719L,
         2009939041250668615L,
         841693672837334139L,
         819497791446711881L,
         7546633566437328449L
      };
      i = var4;
      Long[] var5 = new Long[11];
      j = var5;
      Object[] var6 = new Object[]{
         "AM\u0006]\u000bbJB\u0017\u0012gaD@\u0015]K",
         boolean.class,
         "dBaer\u0010jK&mu\u000b'Jk,X3]a><#(km'}(\u001cAw\rXC9xa6:i)>W(CQNor7_U\u0013p\u0016\"dO*Xd\bDw&S_{khOo^6^\u007f4_q;{(8pR\tBR\b\u007fC$XL\fGm+lh6EF;;C\u0013lr78*",
         "}o_/8,}oHs4#g$Hm46`U\u001a2e|",
         int.class,
         "\u001a\u0006G\u0005IA\u001a\u0006PYEN\u0000MPGE[\u0007<\u0001\u0018\u0017\u0010",
         ":\u0010JP-m4\u0019\rX*vy\u0018@\u0019tU\u0019/\u0010gwc\u0012\u001f]Jw;eG\fV\bx=\u00050s\u0012md0,z\fr%\u0012\u0017s7k.8(^-O\r\u0005\u000fH\u001elo\u001dTNpj\u0013\u0019Vl%W#!\"\t\u0005i\u0018\u0016\u0000M\u00020\r&<x\u001cR\u001e-]{\rI\u0018MRZ5z:\u001a\u0003t ",
         "5L\u0018,q#>C\tc\u0010-5H\r9",
         "W\br>d_Y\u000156cD\u0014\u0000xwf[}^m&G_\b\u0002n D\\^$2?cVw\u0002\u0011\u0006Ed\u0002\u0001\u0017\u001b5vM\f\r\u0018as\u0002\u001d\u0014eF\\@$\u0016\u0010O[w+/jYAO\u001e\u00125KY\\[59Zj\f\u001b1%z^B\u0004\u001d>|^`\u001c2\u001b^~XY-*~gh\u0005=\u0000J",
         "iu/\u0019\u007f\u0010iu8Es\u001fs>8[s\ntOi\u0005&A",
         "\u0014>YD\u0000\"\u001f1H\u000bg \n:H@\\",
         "=\u001du\u0004[*3\u00142\f\\1~\u0015\u007fMh\rbH<>X!(\r9*}3d1j]c\u000e\tJ\b\u001cU\u0000<L9\u0004\u0002v 4c9P(:6\r\u0003s=>\u0019\n\"v?f\u001f0\bc\u000e\u0002>\u000eQY1\u001e2\u001aZ~7><4\u000ex\u0002\b>\"\"Z\u0001#\u0012\u0015\u0018J\u0007%74\u0002z\u000641b\\a",
         "u\u000e\"\f\b-u\u000e5P\u0004\"oE5N\u00047h4g\u0010\\s",
         double.class,
         "4RYWdn?]H\u0018\fn1R[",
         float.class,
         "\u007f[\u0011MGBqRVE@Y<S\u001b\u0004w\u001bK\u0007|g\u0018\u001bpj\u000eb\u0018\u001etSuEC@ZmOLdgY_PH\u0017u~Y^\u0014d`\"OuoLAbLTv|f\u007fdOTA|[jKhLLdtnrTNcIzsG}qjwrx\u001dx\n|u\u001b\u001eg}\fZVo'\nzZo",
         "\u0004@\u0002|$)\u0004@\u0015 (&\u001e\u000b\u0015>(3\u0019zGd|w",
         "t_KK0MzV\fC7V7WA\u0002\f{)[\u0000p1N\\b/V\u0012EwV!n\u0016@Tv!h\tG@\b,S\u0018h]k#e(@cTS^\u001d@ \u000f?\u001e0WJW\u0013\u001f+EpR \u0011\u000fhH\u000e.\u0014jl|T\u0013b\u000fz_M\u0015d2\u0017 p\u001fcaa{SSCiAsuWJ\u0013",
         "pqPN@bpqG\u0012Lmj:G\fLxmK\u0016S\u0015",
         ";7\u000bY`\u007f5>LQgdx?\u0001\u0010Cz\u000f\u001d\\\u0001XZ\u001e'imdDc\u0003BD\\b#bODO_\u001b\u0019pFmy\u0013gqE<y'&K\r8##3Na9A:\u0006_bx&`d\\Pls7\u001f\u0014n@J;9\u0011\u00008e&%RNccb\u0010PYkX&\u0004\u0016dk&\u001f\u001eC\u0006E",
         "AE 3&H_M:|[X_",
         "W[U\u001e,cW[BB lM\u0010B\\ yJa\u0017\u0003y",
         "\u0018\n\u0010\u0011u~\u0013\u0005\u0001^\u001f}\u0007\t\n\u0015",
         long.class,
         "\u0000v\u0011\u001bn1\u001e~\u000bT\t0\u000fe\u0006\u000e/6",
         "5!_\u0001Ds>.NN#k:2H\u0002\u0006z",
         "S\u0003S\u0015K\u007fS\u0003DIGpIHDWGeN9\u0016\f\u001f/",
         "\u0001gH#@\u001c\u0001g_\u007fL\u0013\u001b,_aL\u0006\u001c]\r:\u0014G",
         "#F\u0002I\rV-OEA\nM`N\b\u0000>a\u0006pyW\u0016\f\u0002o^\u0012>U\u001fqB\u00131}\u0014bZ\u0017\u0012Q\u0014ZmWT~\u0004\u0017h]#Z(Tk]\u0000i;o\u0014~5c\u0014m\u0014bWovj|\u0017W{4U\u0015O'a\tw}GVc<mtM\u0007I7yk@\u0000N\u0003SMU\u000eI\u0000e@I=",
         "0x$(\u001fA0x3t\u0013N*33j\u0013[-Ba4D\u0010",
         "ruL\u001e\u001a\u0001ru[B\u0016\u000eh>[\\\u0016\u001boO\u000b\tA]",
         void.class,
         "08qZ\u007fh>16Rxss0{\u0013&I\u001a\u00128_fW\u0017\u0012\fbQL\u0013(\b^QW\u0013\u0014&\u0006Zf\u0012./@WS\u001c\r8|PA87'C|t\u00121\u0018rz_2l%Y\"}9?\bPzE\bo\b\\^Q?\u0007\u0014nlt\u000b9\u0016~zb\u0013\u001a\u0006~}Bn\u001am\u0007]2m\u001c4q$",
         "/Q5\u0013KJ!Xr\u001bLQlY?Zf\u0016\u000fCLIO_\u001a^kG\u0014t{\u0004I.KF\u0003\u0001RIcR,\u0003wHvb;zw7HRr],.KK\u0011evO\u0014\u0016w{*L\u0017`rMz?nb,u~8lw\u0012],\u0017wi/G\\?v\u0012u@J\u0019i|q@^8UK LB\u0011\u0013",
         "L\u0007%K\u0007}B\u000ebC\u0000f\u000f\u000f/\u0002\u0007X\u0012\tno$Bg/XQ?K\u0012\fCH\nwt\fmM\u001cP\u0011\u000erh_jJ3H\\( \u0012\u0001OI\u001c%v4j\\\fwE\u001a^B> GRAe T[TIO\u001bDD0Ml\u0014 d/Zs_\"l\u0007XU]Sp\u0014yN:%IRyS6",
         ")$UT\bg'-\u0012\\\u000f|j,_\u001d\u001081\u00066`\tx\b\u0018!]T]\u0015\r+}#y\u0003\r\u0002K\"E\u0006\u0011\u0015\r\fx\u0014;\u0015w7nu.3~\u0007Zuw\u001eZ;{\u0017y\u0014\u000eR]\r\t\u0018W5J\u0002\u0003\u000b\u000b\u0003c6s\t];`p\u0019\u0003c)cr\u0006\u0019n\u0012c\u001d9\u000b\u000b\tms4\u000fq0",
         "\u0013O\u0016'k\u001e\u0018@\u0007h\u0017\u0007\u0017@\u0001$)\u0017",
         "=_K\u001e\u0003\n3V\f\u0016\u0004\u0011~WAW,*\u001b\b7\t=\t\u001fU\r\u001f\u0007 \u001bq\b\u0007\"#<\u000b\u0015\nZ'\u0015h\u001cB\u0005\u000b\u001bV-\u0015+(\u001fY\u00138\b\u0002fQ,;\u0018\u0000\u001cC,\u001a\u0001\u0011\u001d}\u00110 \u00072HT\u001e8\u0016;KUD=\u0004\u001fR-@)\u0004\u0017P.6\u0003\"\"j\u0003\"=<\u0018rR&[",
         "b.\u0006\u0019Uxb.\u0011EYwxe\u0011[Yb\u007f\u0014@\u0003\u000b",
         ":5:\u000eO_:5-RCP ~-LCE'\u000f\u007f\u0016\u0014\u0007",
         "_La\u0001?4QE&\t8/\u001cDkH\u0014\fAa*X!\u001d[D\n\u00008j^\u001d\b\t\u0000jBQ\u001c'14GP#\u0004\u0012\u0015Z@=]?\nZy>$d=|p\f\u001dc-yK\u0004:%0d\u001c>\u000fg\u0012y\u001f\u001c\u001b\u0007\u000f@d']\u001ec\u000b\u001f-!\u0014\u0019e\u001b|=&+a\\,\u0002\u0011b{F\u001cU\u001c",
         "\u0002x'_vw\u0002x0\u0003zx\u001830\u001dzm\u001fBdE-",
         "R_\u0015\u0015\"4LW\u000fZj4V]\u0017\u001dc/\u0016n\u0011\u0011h([_\u0017\u0011",
         "\u0018*K%o8\u0018*\\yc7\u0002a\\gc\"\u0005\u0010\r87a",
         "R{\u0014\u0017'\u0016\\rS\u001f \r\u0011s\u001e^\u000b:H[_\u0016\u0005Ops\u007fI\">Pzk\u001c\u0000A\tY^\u00117(M)M\u000e{\u0017]mR,\u0007<qx\\=\f6})O\u0010\f6gZ]\u0010/*L\u007fn=\u000f.ziSB\u00030n|Q;\u0004N\ryR,x KNp\u0016)\u001f\u000bK\r7\u0002\u001ck'\u007f7\u000f",
         "4n}\u001d7q:g:\u00150jwfwTlt\u0016L\u0017A+I\u0016;\u000258Y\u001aB8>+_\u0000>17\u0019x\u000b{\u0012@gNhl+\u00004H>{b74(j<2\u0003\u000evlg\u0003F:[-\\f\u001e0Q3\u007f\u001e&2p/j\u0000$\u001ay-a\u0010\b+U3E1\u0016*i4H*\u00174m1A95\u0007",
         "z$\u001fnB%t-XfE>9,\u0015'\u0019 X\u0006u2^\u001dXq`FM\rT\bZM^\u000bNtSDl,E1p3\u0012\u001a&&IsA\u001cp1\u0000DA|$vPp{\"\"-a5O\u000fc\u0016\u0004mE\u0005}5|UG$a bWo-c+r{^\u0001}\u000fSe_=z\u0002HdA9\u007f\u000b[Frnze\u0015qR%c\u0005aNQ\u0000G3dM}x\"\u0010ctJ\u001cn\u0010Utb\u001dp#UWa<#%sjj\bO2Y0r:t&wdG>a\u000bYnZ\u007fe\u000fE6\u0018?%5a1|:R1B1l\u0006d#EnN,U\rPV\u0019\u0007Nt\u0006fX/q8tY",
         "sSp<,p}Z74+k0[zu\"'{\u0001\u000b\",Es\u00078\u0012wmFU.2\u001ftD\u007f\u0011\u0007/xs\u000f(\u0004u~/u\u000f9\u0002g\\\\\n7(LT@$)\u000finf(74}P\u0004\u0011g!.'P+\t&iVQg\u001a},\\o=`\u0004Ltr7b}ePz9f\u0014S}[&$}",
         "KZ1jc'UR+%\u0001;RO",
         "\u0007{e{o(\tr\"sh3Dso2L\u001f'Y\u0019RR\n\u000bW/A20\u001cJ>L\\4^O.A>\u0016>y\u0001aM2\bn<'^1\tm<O4\u0004\u0002,\rPp\u0006\ff\fWu!+i} D\u00053W?d5\u007f\u001eT\u0012\u007fg\u000e!K\u001eRD\b.G\nxS- z<C0\u0004.,yfH",
         "-z\"=(|#se5/gnr(t9&\u0011W8\u001cr{.zui0v\u0011xX\"+D\u000ffh\u001a\u000fX7TO\u0000\u000bZ'Juh\u0011Z\u000eWH +\"\u0019S<\u0002vB9Me$\u0004I!-U!\f@yUXcy\u007fpva$ue2r>b\u0005\u007f\u000f}X)x}\u0001KYa+`%+H\u00172",
         "RL\u00182\u0015\u0000\\E_:\u0012\u001b\u0011D\u0012{1ZEo~\bL=hfA98#Q\u001c\u000f63(p\u001dt\u0006\u0004:|\u001eX;3\\G\u001cF8\u0018\b\u0006Dr\u00171+WJt.,]wGE.\u0006\tZ|\u00027K%}^a9\u00145\fHym(,\nJW\u001c9\u0002r\\r\u001c2VUG~3\n&na`49",
         "\u0002H",
         "\u0010\"\u0006\u0003H^\u001e+A\u000bOES*\fJqr\u000f1b:Dr5rK\u0000L\u00023\u0014C_`c*4k\u001dhP\b1n\u0004Wh6\u0017C'H^\u00074B\u0004he/\u0002F\u001eQB\u0015\u0017\u0018>Mb\u0007\u0017p'W{\u0019\u000fq7nE\u0004\u000f\u001f-f|\u000b+M-whNtA%nX:\u0011\u001fYqB*\tg\u0005\u0017",
         "d\u0003u\u0004:\u001ej\n2\f=\u0005'\u000b\u007fM\u0012!:W\u0019/;\u0013[^\u0015,c\u0012g1\"\u0001=B|_/%\u0004\u0012E\n9;7\u001d<\u000e\u0010_)?g\n?\u0011g%J\t9\u001bfGB\t#\r=\u001aA+\u0015;=\u00041S*\u000e\u0019Dj-l9fAx5l#\u0010\u00011'4(\u0001\u0002Q\u00126*6E>\nc?\u000b",
         "=,",
         "Cd_aN&\u001b|Y<6&\b.X-Q?hZg.t\u001b^_d\u0002\f~}X]5h2}n]\u001di,Nn~\u001eH\u007fHHC\u0015|\u0013_b\u0019\rN(KLM8J=fbG%\u000b9b~\u001fgKyXZ\u0018\u0003N\u000e\\y\u0018\u0013r8N~G1X\t`k\u007ffs\u0012\u0019=O'[-UOp\\U{\u0019:\u0018eR(I?\"g\u000b3DkM`\f<F\u0002",
         "\u001e\t8leXO]ny\u000e_GD\\wjCL89#~^HW>$q\\!",
         "atS6u3pa\u0018=\u001b:lh\u0014]'.;!\bfe';|h",
         "3bO\u001asC%/HF\u001dAg~AFZU->MrOgv\u000fsE&\u0019\tkPYx[r(\u0011RCk{7L| a5h\u007fx_n\u0019\u001eae%`\u001a\fj\u001es\u001e5k\u0011KDJ&m\u001aHOB\"jl\u0019Rc,*^n$v\u0012*|[vi\u0006ooOlF+6]S]_\u000e\u0015\u001f\"d\u001b61BFp\u001c;8!\u0019 T+;N\u001e'[)RDDdE'n\u001bNeYK",
         "Uq\u000e]p1Qt\u000b@\u000e\u0006om8~o?DvTu3mUU6k1\rrr\rTkl\u0016U\u000e]\u007flrUSOG\u000fZK9\u0012q\rbX\u0000Ds0i+\u0003\u0013@9er&UB.rz4sV/tEXeJ1k*\u000bU|:\u0017V\u000er^\u0012E,8tN?aR\u0019\u0016N$KY)/a+Si\u0010\u0011m5U(i\u00143$K|\u0006\u00134+I\u0015",
         "xU\\\u001euS/\u001c^\u0019\u001bK9Bc\u007fKNK\u0000\u0011OvcQ<~\u001fADQ\"jzi@g1cb^il fa#\u001ee3FzIV%7\u001c\u0018dTK(O{]_*2ukjpk'\u001ccxCZ\u0002a}`vu\u0015iYq~q%e\\XRjP\u0010cVd_#MAaCK\u001fO% Kd\u0017\u001dK\u007fUi\u0011,\u001e&^u\u0007C\u0019!QwnQD!^v\u0012P\u001f`.",
         "A\t;Q:ZP\b$K_\u000fG\u001e T3=\u0017]{\u0002_ZVXyM&SA\u0018+35SN\u001a*\f1\fD\u001c@",
         "\u00170:Lai\u0011r%IX5D\"\u0002r\t;:38n>1\bm7R9-&_\u0007W\u0014*4`b_%j$E\u0007N\u00146\u0010g&M\u0011\u001b\u0007K'\t9,\u0015\\fOa/\u0003\\om=\u0015#_\u001c\n\u0003,Ws?m2=/U/k\b\t2k\u0018Y;\u0002\u0013K9k$\u000b\u0006p%\rg\u0016\"o\u001b2* \u0010g>Y;3\u0013c^^;(\b?$Wih\u0011\u000e;T!1\u00042d^ -h",
         ",3\u0014\u0013?**l\u001c\u000eAu1aV\u0015=s7\fL\u0010z\u007f#c]\u00051tM",
         "[2\u0007'WPR`G>fOZ-\u001f \n}\u000enN{^*\u0006<F>\u001aZE`\u0015,f",
         "\u001b/5Kmm\u001dm*NT1H=\ru\u0005?6,7i25\u0004r8U5)*@\bP\u0018.8\u007fmX)n(Z\bI\u00182\u001cx)J\u001d\u001f\u000bT(\u000e5(\u0019CiHm+\u000fC`j1\u0011/@\u0013\r\u000f([l0j>9#J l\u0004\r>t\u0017^7\u0006\u001fT6l(\u000f\no*\nk\u0012.p\u00145+1\u001fi Uol\u0006\u007fQH5n\u0014r-In/d",
         "\u0011d3\"-A\u0007/01R\u0019\u001c06 .\u001f\u001a],%i\u0013\u000e2=0\"\u0018`",
         "\u007f\ba::>'\u0010ggB>4B-g\u001b*Y\u000bzX|bc\u0001Ry&\u0015#3{A\u000eg|\u001ee6.<GTxA-%!\u0003Bd35D\u001f`e\u00105[)#]\u000f8y\u0014Ce~!q/vk.eD\u001c%U#'f)gh\u001f\u0005f\u0004z8\r\u0003(\u0003DZ8\nG\f@\u007f\u0019:V^\u007f\u0007yfh\u000euh~ag\f\u001c<\u007f+x\u0007s;x$znya;:tR&k:&\u0018",
         "\u000fY\u00189\u0001E\u0014XBhd[\u000eU\u001aa\rXt\u0002Fw\u0004U\u001b\u0005Ax\u0006<",
         "aD8(+a8L8)U20]\f%1 0!n>od=\u001a,7o9]",
         "MP\u0002\u0006/\u0001CX\u001aSP\u001c\u0004\u000e\u001aG7\u0005dz%D\u0012!R\u007f&hjDqx\u001f_\u000e\bqN\u001fw\u000f\u0016BN<t.EDh\u0001\u007f\u001a)SB[g(\u0012Gl\u000fR,\u0007jB\u0005Om\u0003n^]\r-CTzZi(4PYZy\u0014\u0002B^\u0005[>3lK=\f\u0015(\u0015\u001d\rM=\u0017Yo264BKA\u001f\n,HBK`P7\u0017EM\u0004I<\u001eN\"\u0005P)\u0018D\u001eZZ(\u0004(",
         "4DER9sl\\C\u000fAs\u007f\u000ed/\u0010}\u0001\u001f^3'w3AQ\u000f k\u001dsa\n\rl\u000fL\u0004\u0002<,\u001fia\u0013\rp+K@\u0010\b]<gAT j.p\u0000\u0012xi8p\t0$S\u0018szW\u001ajl_Y0+{\u0014yI6\u0011O\tG~\u0004\"D(g_6=M=\\CP~P\u0019C}o<|mZ^\u0017qg<]8\u0012 ,#AD\u0013{mS\u0019\u0005\u001f!\u007f<\u001e\u0002\u0010#\u0016",
         "4BR5;~1\u0003Fvr\u0005hW\u0001`\u0019KQ\u0017AFxjR2MFr5O>tR\u001fGD\u001cHo;a|\u0014d?\nzUC]Q\u001cbN\u001cw32<w\u0001\u0013E)_r8Ft>c7\u001frq=<o)|7\"<|1UD\bG6\u001bV@8EF&UB\u001fZNK\u0016WxnpA`FC<7\u0015Oi:nn\u0019ApCxlA]l?y7\u0000-",
         "\u0017 \tO~4Mz\u0007\\8QK4EMe\u0016_~\u0005AQ\u0003m%4\u007ffj\u0013ZP\\z4Q!\u0013\u001dq\u000fa(\f@_lkfSs[\u0013dJ%mFijI7f=?\u0014fP\u001dh\b@uV\u0016k\u0003HqQ`:\u001ei\u007f\u0011RMh|A\u0011px:cUTcl Lx\rQp\u0011U].\u0013\u0001+\u0017w\b\u0010b)I|W-:l^x\u0000B=kQzi\u0014;#\u0016(W\u0011>hMti",
         "qh\tm#\u0013x:It\u0012\fpw\u0011j~>$3H7\u0012Xp2\bqb\u001b,a\u001a\r#\u0004$r\r}`Xw`q<\u007fPdw\u0001\u007f#\u0003v\u000b\u001dnj\t,q\u0014<*\u0010\u001d",
         "T\u0013\u001d^0\bFZOe<\u0019P\u001eO\",pI\u0002\u0018\u0015!\fHYYe\"\u0000\u000bXP\u001d0IYc",
         "\u0013-h(\u007fvP+5+D)F3f4\u001a.F)bH.~F,ew*!L*\u000f",
         "e\u0019\u001d\bA8lK]\u0011p'd\u0006\u0005\u000f\u001c\u00158KYh\u001c!q\u001aT\u0012\u0015s1\u0003e\u0015\u0011xy\u0019\u0019\u0014J9\t",
         "`<d\u0007*8mx{\tMlc>iQ!^7r5\u000bs\t\u007f{v]20i0uNM",
         "\u0004aC\u0012&c\u0015t\b\u0019Hl\rv>\u00148pdp\u0019C8o\u0018qB\u0002H",
         "/\rk\u000eS\u001a+\bn\u0013-\u0019*\fQ\u0001r9,UT6q&\u0012\u0000k1C#\u0000\u0014b\u0005q3\r5m _&8.V$n'h&iMA\u001c\u001c\u0003u\"O\u001fn\u000e7=r i.36p\u001c5Qg:C/\n\u00050$\u0010\u0004\u001b\u0017r\u000e\u0014C\u001f\u0002H1I0+\u0014S\u000eA\u0015\u00102B1W\u0005*\r~|\u0011\rkPlGS\u0004k\r\f\u0019K\u00060\u00050FA\u0007,i",
         "bC\f] \u001fs\bQI]FuD\u000bD1t&\u0007V\u0018g##\u0005\u001bC4L$\u0002\u0014A]",
         "ewB0\u000bE?-L#M 9c\u000e\u000e4q7\u001d\u001f4(F=/A;\u0014A!\u0001s\u000b\u0011l&\u0013Ln\u0019]f\u0003i\u000b\bl:7K*\u000bi\u0017 g+OA 2pj\t\u0019#$pc+E\u0019\u0004s\u0010L{ p_3+J1\by#-p\u0005\u0015G\u0014\u001fC\u000e4g5-\\\u0007!\\)K\u001f\u001a\u0005C\u0017t\u0019f=\u001abJ\u001ccvA>t\u001ba?B;\u001b\u001cf0@R\u0011F%.NnNL$2\"",
         "[G+6)z\u000b\u0001j)GfWM\u007fS| F_{<{'I]\u0012",
         "J\u0006C4ElA\u000eYv*qB\tU@Ki^3]FMhO\u000bW\nEj]\u0013C4It[R:;G,\\\u0013Jx\u001b\u007fNo",
         "VRAR\f\f\u001f\u001f\u0007Qo\u000b\u0003\u000fT\u0010_%CAyt\u0010^VB\u0002V\u000b\u001fEbZM\u0005\u000ewQ}\u0010S0fy\nS!\n\u007f@\u0002e\b5\u0017S\nKS\u0002vh\u0006\u0010(\u0010]SR\u00177>\u001feKC_SU@e\u0015S!Bi@a\u0000QP\u001cEE\f\"PDDV3\bWLji\u001e\u000ePcp,TS_CRCSTPA;@\f\u0016O\u0012AI^VV#",
         "Qo3KI\u0000@n,Q,UWx(N@g\u0007:x\u0010,M[>8JPL\u0000\u007fH",
         "h\u0019y*T_?P{-:G)\u000eUQkIW\u001foM\\CeA`q[_KsPtvXYL5|G\u0018IiPmvD}Kqnsijgp*[^xp1l\u0003]np8N_gNsK)a^:_hNPOByxHj{_GOzYp~gnHFyk\\r.\u0005dOCL\u0011CS\u007f\\js\n\u001e9_\tl[\u0018uAum\u0000Y\u0005",
         "E~cB<fKnmXAzI~b\\-H\u001b3:\nA|\u001c?:\u0001x{Oo?;",
         "\\\u0010)#._\u0004\b/~V_\u0017Z:#\u0016DJ*ia\u0014T[O%\u007f\nsB\u001f-XfG~:?f\u000fyu\u001a\u0018#\t\u0004y\u000b?cmvkIjgha@+6X\u0010Xg5\u001e\u007f\u0017b\u0000\u00161Pl{a--\"nq\u00036\u000fq\t[w*0`\u001b\u0004{\u001c\u000be4YC\b6\\\bQ\n\u00145\u001em\u0007K\u0016=qj\u0000D\u0014T%kJ[\u001f;\"lEYv1x/[WJnr.G;",
         "D$\u00010gX\u001d=@9\u001cSWn\u00015^L#z0\u0019Mi<$/-Ni\u001d\u0005\u0000\u001c-F),!8LLJ+=\u0011@ZA+.&&\u0006\u00168\tgW\u007f;/5\u001azT$+.,@V\u0004:\u0019\u001b!\f\u001b\u0013?\u0012Cw)\u000fN\u001bFN<z7,[DD\u001aL\u001bmjE,+.#\u000b\u0012=/\\,JA{\u000e%%]\u0001)pg!F\u001b+\u001f`&I\u0019BA1%O\u00072\u0002mv]{",
         "Gor(m\u0005\u0010&p/\u0003\u001d\u0006xgz\\\u0013\u0011\u001b\u007f~F$G\u001d=/A\u0019{6\u007fV~\tD\u0006{.G\u0005E4hpf8od?\u007fH?P3sw:%p.lMN\u0005\u0015*zaR&lhhyq\u0013J-<J2$j\u0011IrH\u0007Q\u000fOSB\u0012\u0017)FH::L8yK<\u0003[lH\u00138EZ4k|?BU6\u0002cs\u0016Z->n>\u0014PT",
         "\u00103vy\u0005M\u00132$(bIV/)N,p\u0016o\u000f/\rs3c\u000f%Rn?Z\u001bH e\u001df&l\u0006]\u0015Jv]\u001dtBs\u0018K\u0005o\u001dYze[V\u0000=\f~8S9h=i\u0004\u0016\u001e\\8j[N(R~u[]0{\r_ \u0017\u001ax\to\"g'{\u000bH=oJ8\u001e/\tQ@N\u000f\u0014\tG\u0001a#$\u0018F\u001e{Fi\u0003\u0016\n`:hXWz",
         "ubj?{\u001a&fj`J@24|v-YR@Cu\b}dE@Yp\u0018GByn\u0014TGtyF\u0015JttZE4\u0019rRgN\u0000uex=V2NqVic6[\\xc~w_Xd;<7\u001fb@<X2hfc<H\u000e^tdcj$oZq[=\u000ft#'k|'KoUT\u0007pNa`>h%Bw%\u0006z+\u001fn{z{p^\u001e",
         "a\u0005\u001d\nL39\u001d\u001bW43*O\u0010\nm\u0016:'[WR;wR\u0019Zm9Z\u0019\u0002hs'j!&tK\u0015M;\"v[\u000bwS8vr\u0016J\u001b\u0002\u000ee\u0012>9_nE\fg\u001f-e]lW\u001a%l\u0005\u0014ZXPS\f7c\u001f\\IN3<Y,Ss<Z\u0012QQ}\n[Z\u0002LYjJ,\u001b7Wn;[Z\u000eP=k^`\f\t&f\n\u000f\u000b\u000e)dc[\nD6o\f\\\rK4\u0006",
         "\u001d{tP`RL/\"E\u000bNO4#XpY\"qsRk]Mvt]i4\u0019w>Bb[\u001ep1@\u000b",
         "U)1EHFXd3O1\u001f\tu\u0003u`\u0011wd9iW\u001bE:6UP\u0007k\b\u0006P}\u0000y7cXL@i\u0012\u0006I}\u001c]0'Jx1J\u001c&\u000eP\u0006X\u000bgH\b\u0005N\u000bnjT?n\b\u001d\rj\u0006\u001a$>j[\u0017b\u0002.la#\u007f<\u0019^R(^\u001c8lM!K'$\n\u000e<o8\u001a5\\AUb1H\u000b\bWe_^Z\u0001G<oO[\u001e]Y&DK\u0004F;o\t\r\u0007%",
         "pjz*m\u0014}.e$\n@shw|fr#.*%;%.h-\"t\\'\u007fmp\nI}lw*p@/,n\u001bwD$dtgv\u001fe\u0014",
         "\u001e<\u0017Q\u001dn\u000f=\bKx;\u0018+\fT\u0014\tHgV\u0002x2\u0016/\f\u0002\u0002;Do\u00153",
         "\u0011x]\u001b\u001a^\u0010xG\t`X\u0000}C\f\fjV8\u001eWP=\u0017zD\u0015\u001d\u0001\u00061\u0019\u0001`",
         ",W\u0000&EG{\u001e\u0002!+_m@\u0015^r[9#.wmkp\bMXu[-%\u0014QzP\"\u0015\u001dO\u001aPy\u00167oa\u000b\u0018\f9}N{'%?YYG}Q\n-H~/+\u0012sIH#0\u001eaba\u0010\u0010>`\u001a\\/\r\u0012$\u0010y\u0005P>SqQ\u0018\u0013\u0011 k[\u001a]\bCGj W\u0001\u001d@Q:\u000e\u0015-QP%\u0014p&\u0016J!\u0005\u001f!\u0011E#l\r|\u0011J\"\u0010\f'P:",
         "bVk\t\f*:NmTt*)\u001c\u007ft\u000ftXmwz==NOkVD\ndOJd\u000e\u0004znjP\u0010(4}Tm\u000e\nb\u000e'\u000b5*XWtsO\u0014]mkPK\u001eaMvF;78\u0000R\u000e\u000b\u0006yKlt?\u00009knK:7kZsV:\rAsZh\u0016\u00014LN\u0004\u0017=Tj&4\t%;HpLD>jO\u0016\u000fI?eYy\bN0g0-\t\u0004/l_*\u000e\u000b-\u0005",
         "\u0000Vl!Yk\u0011Ws;<>\u0006Aw$P\fV\r/~<&\n\u0007g @'QF\u0017",
         "B\u0003&\u0005@\f\u0013Wp\u0010+\u0010\u0010Lq\rP\u00077C`\u001aPjF\u000fl\u0017B\u0005A\bc\u0015+Q@B|\u001eDVGM~w",
         "\\!}ZN\u0001\u0000/-[tYIj%JLy/\u000f#o\rl(\u0002\u0018X3\u0003!<8ILc?9vX\u0017\u0004\\\b\u001c\u000e:F\f4\u001a\b/L.\u0018\f}*`^?(^Mf.\u00195J\u0014]\u001a\u0019\u007fn\u001b\u0005;\u0002!X2\u0002\f9;ZEc<:6U\u0013m\u000b=9~$\u00005=){\u0013\u00029?!7NW\u001a>\u007fX\u001b[\f{G\fIL\u0005/(\u000bNC\u0007F:VNL\u0006:;\r\u000f<",
         "cP\u001dw9\u001a0UW#\t\u0003,\u001eyXX\rR\u000fCDo\u0007`QLxh\u001bNc|}E\u001c\\\\\u0019ut\\Ly|dE\u0000x[]g@-ow\\#h\u001a}`\u001de0\u0019k`\u0014Gl#Kcg R\u001a?ODGc\u000bGiTAY?ZWcsj4{wBAu=nL^'6 JS`\u0018m]cQZ$uWj[%|p\\kHH&`\u0014b2@~p\u0007l\u000e\u001ftq\u001b\u0000",
         "dJk\r:r-\u0007-\u000eYu1\u0017`.6{\"tp1\u001b\u007fr\\H\u0017\"w@\u0006i\n9R bJ\u001afNqX/\u0019\u001cJo~CH!*mvV>\u0004*R\u000b.\u0012\tSx\u000bH(bPr|[\u001d7HeAS\u0001${S[lO6-OR+\u0013\u001f,M\\v:%P[`o=+~xDtsb-m[x\u001ce*bY\u0011\t`\u007f|\u0006r\u000b>t#;",
         "@\u0007x\u0014\\WRN*/DHG\u0013*FHqI\u0013:B.RAM7LRS\u001a\fG",
         "L\u0004h\u001e#iA@w\u0010D=O\u0006eH(\u000f\u001bJ<\u0016~XCE=@:fE\u001a5]D",
         "%lo/\u001fwr%m(qod{Bv7F\u00134'E:cy\u0005FyH1.,Be\u000eF+-]R4H'1\"v-A5'_l\u001eIrk!n\u0015v\u0012\u000eN[*J6kGr\fi!\u001cM-Ia\u0002\tT%\u0017C/\u0012\\P\u001d4&-F}*q\u000e\u0014FO\bQ&>}%\fRy\u0012D\u0014J787v{M075\u001fd\u0001d8.#iLf2W",
         "US@\u0004\u0007s\\\u0001\u0000\u001d6lTLX\u0003Z^\u0000\b\u0000U68T\tA\u0018F{\bZSd\u0007d\u0000ID\u0014D8S[8U[0@LH\u0016\u0007cR0T\u0007Ni\bJ]U\u000ep9",
         "lBe\u0012r,%\u000f#\u0011\u0011+9\u001f@\u0010~%y\u0003B)R\u0016hO!\u0001V\u0005,w/<) /\u000be3}\u001f\u007fm&\fw~tnCRJ1zT}6V%\\Md\t^\u0014q\nP\u000bk\n*q~\u000fp\u007f)x'\u0015\u007fqkPg]U\u0000lb 0Cq)z[=r\"Xc$\u0001VwIwXl*seSv\u0003-tjQ\u001fWt?l\u0002q\bj2j3",
         "\u001e/\b\nsUQ{[L\u0012\r@;k\u0013Y\n)Jx,r5\u000fJ[\ri/RK\u00027q\r\rMB\u0010U\u001aUIk?\"&,io\u0017q\u0002-Gi\u0011-\u0001!S^8]U!-\t\u001ft!\bfT\bw&#P\nCy6\bpCJ.8\u0005lvKC) H`4M\u00183*k7(/1v\u0002s}\u0017\u0014kKMq\t\u0012*2H/\u0018\f~]O(\u0017\u000e\u0017O\u0012(\u0018\u000fkNIih",
         "$G6xqx-Pv*\u000fdyGl&cV)\u000b6p\u000fmwClpud%\u0003uA",
         "\u0001d](p\u0015]j\r)JM\u0014/\u000e\u00051\u0013e^\u0006\u000b\u0003Zs|\u001a'zmY|;\u00150cG]\u001b!.O\tN%\u001c0m_=Vz\u000bMed\u0005\u0002qs`^\u001a!uy\\~\u00077\u0005P\u00053#\u007f5aDx\u001d\u0005\u0001g\u0004X\u001f:\u0004PVi\u0002'\u0004j|@+\u0019(f\t\u007f?u)ZiYWEpCG{_*%OQ>g~wXXj\bypWZ\u0003\\ ;Q\tm\u0003>6W8",
         "\f[u\u0005i\u001d\u0017Z/T\f\u0001[\u0017L]GU%eQR~X'QyYH\u000b+QxW0\u0003\rxmDb\u00149k*^V\u0007>IW\u0005\\\u0015\t|d\u00035\u0014F_DT`8\u000f\u0000JpA\u0007%q]PL\u0007HcWJ5\u001a\u0007^oD@\u001d1\u0002ha0=F}XpmXKeKWu\u001bL[N;o\\J\u0003,\u0002h\u000f\u001a\u0006\u0016",
         "5%i\u001ef\u0018m=oC\u001e\u0018~o_jD\u001f<;x|\u007f\u0011,\u0007n~[25\u0006hJp\u0010l,^\u001c/\u001e>.f|u\u0004k3*St\u0014)xySA\u001f\u0011\u0011y}o9i\u0018.[R?<-l\u001cN?\u0014{ThOD\u0016\u0004{~_:h\u000fmqb\u001dk%pAC:5((eW\u00114 )#%@\"#}L\"G-!\u0014\u0018#\r2*{\u001f$\u00020CqEg\u001c>\u007f.Of\u0000R",
         "\u0005hm\u0017&\u007fL%+\u0014ExP5,0&':`|\u0002\u001aV\u0003y*48,FX[Q/Y'zq\u0018/OL[QX8w0y*\u0005#Y `Y-\u0017r,_/W\u001c\"8#zU\u001e&-~|-'T,bES\u0000[3Zg\u0015\u0006q\u001ez^\r\u0000v<!]\u0012\u001ff!|.'\f\"0p]i~ \fy~\u0006y'\u0003{\u0017\u0014#lAwx\u000ftb\u0005\u0019",
         "-\u0003\b\b\u0003\u001ezJ\n\u000fm\u0006l\u0014\u0001R3\u0019\u000f\u0001?\u007f4\np\t\t\u00023\u000e\u007fAHA\u0003<}q\nyQX,U\u0013x!R$g\u0019\f\"\u0001yb\"A\u0007%\u0000y\u0019L?3\u001cT\u001cS\u000e]y_GyW\n\u0011`9RR&#qGw!-\u001eiGl2\\~R1U\u001f\u0001=a\u001cI(1\u001dQ\u00143\u0006\b;Z\u001d\u0003\u0017\t$@x\bP\u0013 Q\u0017\u000fW\u001c\"8\u0005RW\u0013#D\u0004\t\u0016c",
         "A\u000f\u000fmc\u0014\u001d\u0001_lYLTDpK9k\u0017\n\u007focI)Xl::{\u001c/W{eOBT^G\u0015n\"7y]%eH%\t<:\u0010H\u000fz@>j\u0004Phk&F\u0007Pod\u001eS<#\bz\u0013HF\rY<'m \u0016Sb#r4UXY5lI\fgY\u0019u\"3q[\u001em>\u0003q\u0000cB\u0007\u0010\ro6N\u0011U5m!\u0010\u001d\u0006R=gQ\u0002h",
         "\rR{xX*YMl9<\u007f\u001c\u0002|$b`\u007f\u0017B\tes\u0000\u001fttbw\u000fW57RE\rgw\u000f\u0000!\\Cn\u000ep+Tqdzsx\tt_7V\\pod:nJlBa%_$\tI:\u000f\u0006savD$\u0003_Sg:\u0001pTn\u007f:\u001ac%\u000eDL#NxMwa?yHmGiE\u0007\u007fAW4+XaLQ\u0005~\u0001jPGjy\u0006eR.;:]~_\u0017c\u007fLk0"
      };
      m = var6;
      String[] var7 = new String[123];
      var7[1] = "java/lang/Boolean";
      var7[4] = "java/lang/Integer";
      var7[13] = "java/lang/Double";
      var7[15] = "java/lang/Float";
      var7[24] = "java/lang/Long";
      var7[32] = "java/lang/Void";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AntiPhase";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Prevents your enemies from pearl-phasing into blocks.";
   }

   record MioType0564(int a, boolean b) {
   }

   public static class VisibilityRule01 implements Predicate {
      private AntiPhaseModule m$$hLXfy54eeDN8WZpEX0yWaksaE7ZJY21DELdzb5ooaxmAVWfUnsUc6jUXOY2poVI6YSJgsREh60c3e9zAEtBdeQuYSRMheiaH6;

      public VisibilityRule01(AntiPhaseModule var1) {
         this.m$$hLXfy54eeDN8WZpEX0yWaksaE7ZJY21DELdzb5ooaxmAVWfUnsUc6jUXOY2poVI6YSJgsREh60c3e9zAEtBdeQuYSRMheiaH6 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$hLXfy54eeDN8WZpEX0yWaksaE7ZJY21DELdzb5ooaxmAVWfUnsUc6jUXOY2poVI6YSJgsREh60c3e9zAEtBdeQuYSRMheiaH6.m$$Mb90N2DkTgC8zjBX94ST3tSsRYwr2po1f8lK8XHDVXuRyn8NZpPzSytmjPUuaIFpNM1dQJ8RH9wfDFygunHq2uktxIFzkfNC0;
         return var2.getValue() == MioEnum0319.ITEMFRAME;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private AntiPhaseModule m$$RiWnMMd3KGLpW1as2mDjDUBsnGvqNyrC9okHM8CKgYxlwePheaOKBNUQxrMpQgwFcKOatx8gebAgB6OfwPv4eGW46QTHwyjII;

      public VisibilityRule02(AntiPhaseModule var1) {
         this.m$$RiWnMMd3KGLpW1as2mDjDUBsnGvqNyrC9okHM8CKgYxlwePheaOKBNUQxrMpQgwFcKOatx8gebAgB6OfwPv4eGW46QTHwyjII = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$RiWnMMd3KGLpW1as2mDjDUBsnGvqNyrC9okHM8CKgYxlwePheaOKBNUQxrMpQgwFcKOatx8gebAgB6OfwPv4eGW46QTHwyjII.m$$ovVd5HfcKQIRyKSKl6lJ74XnGq0N9wPN2BJgq4Mc9qKR5ib7oKA7njrcFVtVCmb1GVSVC6sFJIeQlbbwlOP2AfCB7rdXWE1Qz;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private AntiPhaseModule m$$qNAeBd1J6Vs0r68TzICy1GoXQKWi0NiW3GriWhV7sPZF44pLuOUTdV0tFpg6BJcos2iQV63AnilALjtarrHHeEmgA3zwpWXkT;

      public VisibilityRule03(AntiPhaseModule var1) {
         this.m$$qNAeBd1J6Vs0r68TzICy1GoXQKWi0NiW3GriWhV7sPZF44pLuOUTdV0tFpg6BJcos2iQV63AnilALjtarrHHeEmgA3zwpWXkT = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$qNAeBd1J6Vs0r68TzICy1GoXQKWi0NiW3GriWhV7sPZF44pLuOUTdV0tFpg6BJcos2iQV63AnilALjtarrHHeEmgA3zwpWXkT.m$$ovVd5HfcKQIRyKSKl6lJ74XnGq0N9wPN2BJgq4Mc9qKR5ib7oKA7njrcFVtVCmb1GVSVC6sFJIeQlbbwlOP2AfCB7rdXWE1Qz;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
