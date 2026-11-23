package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.util.thread.ThreadExecutor;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.chunk.WorldChunk;
import org.jetbrains.annotations.NotNull;

public class TunnelsModule extends Module {
   private MioType0042 m$$Lg1i0lePB2IyA9oQpmzyQZspEHyI0Oeac1db4b26o45w4Ulyx7VjH9bemwMMyArnBXo4q5lj4Uak9fyawtzZgRpqQ3FR8fq00;
   private MioType0042 m$$Pc0GiitoeCRO2HS1kGbO7Gu0I7Nx6OG2NDgfUrbtegeoh1CYoKaQGOWhTJOd6E2LgOguhbwDuZ7fy9jqM6qoJe1rCySsFNtxR;
   private MioType0042 m$$j1reG61MsmocWP0xJMXUjn3EN6X4mSXYxGyvLHCKpswbq4PcbwZq1tPiHUVYFeaXM1BwBDegrpFShpR5LYeyOQM1Op61z24u6;
   private MioType0042 m$$UcHAU63FgQicF39pAv5iWXe53YYv7YDVcyiynuMYMVJJuv0D4FqdNTjEQ0rPi93BtiAH0YY2TYY6KGvbCIeW8iBo9SrIpi4ol;
   private MioType0042 m$$yapReJh3FCMlrbjcQMG4Iv3tKHKhLgl74CsKcYrAXVMCedF8RLdBxHVOddCouX3l6CrEJ1oqL3cCs2ZhULw6o9bdwFswWeish;
   private MioType0042 m$$FwiB6cjdfIw62k1SIhVdSiHnQWqHAMleHKPeZHKIlbmqJhtrprNhODDIFv6OEb0LY9yWyn9Ho5JMcidlQ8slIM1WdwRU8gwt5;
   private static final Mutable m$$e2dmOF1lQ1WQvAJGM1ye9YK3uVGei79HEAwQO487Nr3o09TjLgCdU3DlZPs4b5kVbdG9hFreS7rDL55nR1fNbFXZYNKCZvWzu = new Mutable();
   private final MioType0557 m$$f3J6tKrAmtms0tM7ZyzJ7nywOSu3FLzm9AGcskeUizXd3QA6qOoIkKXnSGKNtNkBaKmPszwPz73StHB299aCytBGgu7U8MyUC;
   private final Queue m$$6iPMZpM5pbi1kWkxyl02mkjaaKyH3eZTrAzwwrh5yvUNGCw2cNOTnRZzKMGUKtYdgy6hL64ILi9mRoKpIvoqR4ARO9iYm0Nf5;
   private volatile List m$$5beb3vXANnzrSDCPLjwjPm0nZOCf78vqfuyrGAvoQyK10aL0yF88QnRPSMV1xOJdv0cfAnRAS8pVtMWZR8PQZ04N6XD7naPdt;
   private final AtomicBoolean m$$EKpdQFbczho2dOIUeGPNgPm5EHqzk5d9ss5aXxwj3eP72fDV7X5e8ZiiWj61xG3z2QqLobc1BhM7nrLDpxcweaAquFUfupCxd;
   private final MioType1367 m$$HeMccwJlOwLwDy4yi5BoutIWdKY15nH4Q27NT6k12SBndjPamassXufRlWCZjzZwqiUahWqbeU2PMCpmiWnEuK8GxOVuf5Mrq;
   private static int protectionSeed = -1311775084;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public TunnelsModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      TunnelsModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$f3J6tKrAmtms0tM7ZyzJ7nywOSu3FLzm9AGcskeUizXd3QA6qOoIkKXnSGKNtNkBaKmPszwPz73StHB299aCytBGgu7U8MyUC = new MioType0557();
      this.m$$6iPMZpM5pbi1kWkxyl02mkjaaKyH3eZTrAzwwrh5yvUNGCw2cNOTnRZzKMGUKtYdgy6hL64ILi9mRoKpIvoqR4ARO9iYm0Nf5 = new ConcurrentLinkedQueue();
      this.m$$5beb3vXANnzrSDCPLjwjPm0nZOCf78vqfuyrGAvoQyK10aL0yF88QnRPSMV1xOJdv0cfAnRAS8pVtMWZR8PQZ04N6XD7naPdt = Collections.emptyList();
      this.m$$EKpdQFbczho2dOIUeGPNgPm5EHqzk5d9ss5aXxwj3eP72fDV7X5e8ZiiWj61xG3z2QqLobc1BhM7nrLDpxcweaAquFUfupCxd = new AtomicBoolean(false);
      this.m$$HeMccwJlOwLwDy4yi5BoutIWdKY15nH4Q27NT6k12SBndjPamassXufRlWCZjzZwqiUahWqbeU2PMCpmiWnEuK8GxOVuf5Mrq = new MioType1367(
         1, this::m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT, ((java.util.function.BiConsumer<net.minecraft.util.math.ChunkPos, net.minecraft.world.chunk.WorldChunk>) ((var1x, var2) -> {
            MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Runnable var4 = () -> {
               List var10000x = this.m$$5beb3vXANnzrSDCPLjwjPm0nZOCf78vqfuyrGAvoQyK10aL0yF88QnRPSMV1xOJdv0cfAnRAS8pVtMWZR8PQZ04N6XD7naPdt;
               Predicate<TunnelsModule.MioType0518> lambdaLocal3 = var2xx -> {
                  ChunkPos var5 = var1x;
                  TunnelsModule.MioType0518 var4x = var2xx;
                  TunnelsModule var3x = this;
                  return var3x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4x, var5);
               };
               List var2x = var10000x;
               var2x.removeIf(lambdaLocal3);
            };
            MinecraftClient var3 = var10000;
            ((ThreadExecutor)var3).executeSync(var4);
         })), null
      );
   }

   @Override
   public void onEnable() {
      int var2 = -2092658030;
      MioType1367 var1 = this.m$$HeMccwJlOwLwDy4yi5BoutIWdKY15nH4Q27NT6k12SBndjPamassXufRlWCZjzZwqiUahWqbeU2PMCpmiWnEuK8GxOVuf5Mrq;
      var1.m$$RI9rRdTmwfyIOe6mkOQn1ytLCFutOioviFkA5OZYaeFoojcV1gI9rmmnOfIcHs5Y004w05HO8qYUiVDS03dHjuO1Qqb64pekd(var2);
      TunnelsModule var3 = this;
      if (!var3.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var5 = 519599149;
         MioType1367 var4 = this.m$$HeMccwJlOwLwDy4yi5BoutIWdKY15nH4Q27NT6k12SBndjPamassXufRlWCZjzZwqiUahWqbeU2PMCpmiWnEuK8GxOVuf5Mrq;
         var4.m$$vWY3oEoYcY1KlV69PwSF0X96o6ogB8in1rTwdjPDXN2pRdxcL98kHmuBRG3SZK6I3DXHapchLhY5GH2bJHjbj1BkwBIl0i1UD(var5);
      }
   }

   @Override
   public void onDisable() {
      List var1 = this.m$$5beb3vXANnzrSDCPLjwjPm0nZOCf78vqfuyrGAvoQyK10aL0yF88QnRPSMV1xOJdv0cfAnRAS8pVtMWZR8PQZ04N6XD7naPdt;
      var1.clear();
      int var3 = -739803764;
      MioType1367 var2 = this.m$$HeMccwJlOwLwDy4yi5BoutIWdKY15nH4Q27NT6k12SBndjPamassXufRlWCZjzZwqiUahWqbeU2PMCpmiWnEuK8GxOVuf5Mrq;
      var2.m$$VZ56YGhbA52iVfCVMhxho4zjAfvpjtCsIUks7rTRluJSUHjNYmB38gL32JaQqqkd8Rz4kQ5nzc8wONXI0PuTOWKMjxVqejhsS(var3);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      TunnelsModule var3 = this;
      if (!var3.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         AtomicBoolean var4 = this.m$$EKpdQFbczho2dOIUeGPNgPm5EHqzk5d9ss5aXxwj3eP72fDV7X5e8ZiiWj61xG3z2QqLobc1BhM7nrLDpxcweaAquFUfupCxd;
         if (!var4.get()) {
            int var8 = -1642444778;
            long var6 = 75L;
            MioType0557 var5 = this.m$$f3J6tKrAmtms0tM7ZyzJ7nywOSu3FLzm9AGcskeUizXd3QA6qOoIkKXnSGKNtNkBaKmPszwPz73StHB299aCytBGgu7U8MyUC;
            if (var5.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6, var8)) {
               int var10 = -1036018400;
               MioType0557 var9 = this.m$$f3J6tKrAmtms0tM7ZyzJ7nywOSu3FLzm9AGcskeUizXd3QA6qOoIkKXnSGKNtNkBaKmPszwPz73StHB299aCytBGgu7U8MyUC;
               var9.reset(var10);
               boolean var12 = true;
               AtomicBoolean var11 = this.m$$EKpdQFbczho2dOIUeGPNgPm5EHqzk5d9ss5aXxwj3eP72fDV7X5e8ZiiWj61xG3z2QqLobc1BhM7nrLDpxcweaAquFUfupCxd;
               var11.set(var12);
               ArrayList var2 = new ArrayList(this.m$$5beb3vXANnzrSDCPLjwjPm0nZOCf78vqfuyrGAvoQyK10aL0yF88QnRPSMV1xOJdv0cfAnRAS8pVtMWZR8PQZ04N6XD7naPdt);
               ExecutorService var10000 = m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB;
               Runnable var14 = () -> {
                  int var4x = 1405764267;
                  ArrayList var3x = var2;
                  TunnelsModule var2x = this;
                  var2x.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var3x, var4x);
               };
               ExecutorService var13 = var10000;
               var13.submit(var14);
            }
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      TunnelsModule var10 = this;
      if (!var10.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         List var2 = this.m$$5beb3vXANnzrSDCPLjwjPm0nZOCf78vqfuyrGAvoQyK10aL0yF88QnRPSMV1xOJdv0cfAnRAS8pVtMWZR8PQZ04N6XD7naPdt;
         List var11 = var2;
         Iterator var3 = var11.iterator();

         while (true) {
            Iterator var12 = var3;
            if (!var12.hasNext()) {
               return;
            }

            Iterator var13 = var3;
            TunnelsModule.MioType0518 var4 = (TunnelsModule.MioType0518)var13.next();
            TunnelsModule.MioType0518 var14 = var4;
            Box var5 = var14.m$$PCNPmoqMa8BcRkh1bg24pMgaUFIePQbHTEHfscwqkiJzUx1VB0dYlPIWI5Fbu0GcROBMoQ9AvOch08sSsmpvLJoN3Rs2d2lHB();
            Box var15 = var5;
            double var10000 = var15.getLengthX();
            Box var16 = var5;
            double var19 = var16.getLengthZ();
            double var17 = var10000;
            var10000 = Math.max(var17, var19);
            Box var21 = var5;
            double var24 = var21.getLengthY();
            double var22 = var10000;
            double var6 = Math.max(var22, var24);
            MioType0042 var26 = this.m$$UcHAU63FgQicF39pAv5iWXe53YYv7YDVcyiynuMYMVJJuv0D4FqdNTjEQ0rPi93BtiAH0YY2TYY6KGvbCIeW8iBo9SrIpi4ol;
            Integer var27 = (Integer)var26.getValue();
            if (!(var6 < var27.intValue())) {
               MioType0042 var28 = this.m$$j1reG61MsmocWP0xJMXUjn3EN6X4mSXYxGyvLHCKpswbq4PcbwZq1tPiHUVYFeaXM1BwBDegrpFShpR5LYeyOQM1Op61z24u6;
               Float var29 = (Float)var28.getValue();
               float var8 = var29;
               if (var4.m$$6da7zbzGAlPASpnpMVSDfx4z1gtQ6rqzIq4uK5Z009JSyaG6AqFeFDEiTmnXZYDaCtnMZfKb8mWC4najZZmIH2nSYEQaC5KMT) {
                  Box var30 = var5;
                  var8 = (float)var30.getLengthY();
               }

               double var32 = var5.minY + var8;
               Box var31 = var5;
               Box var9 = var31.withMaxY(var32);
               int var35 = -303994655;
               Box var34 = var9;
               if (MioType0626.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var34, var35)) {
                  MioType1208.MioType1212 var36 = var1;
                  MatrixStack var45 = var36.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                  MioType0042 var37 = this.m$$yapReJh3FCMlrbjcQMG4Iv3tKHKhLgl74CsKcYrAXVMCedF8RLdBxHVOddCouX3l6CrEJ1oqL3cCs2ZhULw6o9bdwFswWeish;
                  Color var38 = (Color)var37.getValue();
                  MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var45, var9, var38.hashCode(), true
                  );
                  MioType1208.MioType1212 var39 = var1;
                  MatrixStack var46 = var39.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
                  MioType0042 var40 = this.m$$FwiB6cjdfIw62k1SIhVdSiHnQWqHAMleHKPeZHKIlbmqJhtrprNhODDIFv6OEb0LY9yWyn9Ho5JMcidlQ8slIM1WdwRU8gwt5;
                  Color var41 = (Color)var40.getValue();
                  int var10002 = var41.hashCode();
                  MioType0042 var42 = this.m$$Pc0GiitoeCRO2HS1kGbO7Gu0I7Nx6OG2NDgfUrbtegeoh1CYoKaQGOWhTJOd6E2LgOguhbwDuZ7fy9jqM6qoJe1rCySsFNtxR;
                  Float var43 = (Float)var42.getValue();
                  MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var46, var9, var10002, var43, true
                  );
               }
            }
         }
      }
   }

   private void m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(List var1, int var2) {
      try {
         boolean var3 = false;

         while (true) {
            Queue var9 = this.m$$6iPMZpM5pbi1kWkxyl02mkjaaKyH3eZTrAzwwrh5yvUNGCw2cNOTnRZzKMGUKtYdgy6hL64ILi9mRoKpIvoqR4ARO9iYm0Nf5;
            TunnelsModule.MioType0518 var4;
            if ((var4 = (TunnelsModule.MioType0518)var9.poll()) == null) {
               if (var3) {
                  int var20 = ((1728010972 + var2 >>> 15 | 1728010972 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
                  List var19 = var1;
                  Set var36 = m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var19, var20);
                  Set var22 = var36;
                  List var21 = var1;
                  var21.removeAll(var22);
               }

               ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var37 = ((Entity)var23).getEyePos();
               Predicate<TunnelsModule.MioType0518> lambdaLocal25 = var1x -> {
                  Vec3d var3x = var37;
                  TunnelsModule.MioType0518 var2x = var1x;
                  double var10000 = var2x.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var3x);
                  long var4x = 4679240012837945344L;
                  return var10000 > 65536.0;
               };
               List var24 = var1;
               var24.removeIf(lambdaLocal25);
               this.m$$5beb3vXANnzrSDCPLjwjPm0nZOCf78vqfuyrGAvoQyK10aL0yF88QnRPSMV1xOJdv0cfAnRAS8pVtMWZR8PQZ04N6XD7naPdt = var1;
               break;
            }

            boolean var5 = false;
            List var10 = var1;
            Iterator var6 = var10.iterator();

            while (true) {
               Iterator var11 = var6;
               if (var11.hasNext()) {
                  Iterator var12 = var6;
                  TunnelsModule.MioType0518 var7 = (TunnelsModule.MioType0518)var12.next();
                  TunnelsModule.MioType0518 var14 = var4;
                  TunnelsModule.MioType0518 var13 = var7;
                  if (!var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14)) {
                     continue;
                  }

                  TunnelsModule.MioType0518 var16 = var4;
                  TunnelsModule.MioType0518 var15 = var7;
                  var15.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var16);
                  var5 = true;
                  var3 = true;
               }

               if (!var5) {
                  TunnelsModule.MioType0518 var18 = var4;
                  List var17 = var1;
                  var17.add(var18);
                  var3 = true;
               }
               break;
            }
         }
      } catch (Exception var34) {
      } finally {
         boolean var31 = false;
         AtomicBoolean var30 = this.m$$EKpdQFbczho2dOIUeGPNgPm5EHqzk5d9ss5aXxwj3eP72fDV7X5e8ZiiWj61xG3z2QqLobc1BhM7nrLDpxcweaAquFUfupCxd;
         var30.set(var31);
      }
   }

   @NotNull
   private static Set m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(List var0, int var1) {
      HashSet var2 = new HashSet();
      int var3 = 0;

      while (true) {
         List var7 = var0;
         if (var3 >= var7.size()) {
            return var2;
         }

         int var9 = var3;
         List var8 = var0;
         TunnelsModule.MioType0518 var4 = (TunnelsModule.MioType0518)var8.get(var9);
         TunnelsModule.MioType0518 var11 = var4;
         HashSet var10 = var2;
         if (!var10.contains(var11)) {
            int var5 = var3 + 1;

            while (true) {
               List var12 = var0;
               if (var5 >= var12.size()) {
                  break;
               }

               int var14 = var5;
               List var13 = var0;
               TunnelsModule.MioType0518 var6 = (TunnelsModule.MioType0518)var13.get(var14);
               TunnelsModule.MioType0518 var16 = var6;
               HashSet var15 = var2;
               if (!var15.contains(var16)) {
                  TunnelsModule.MioType0518 var18 = var6;
                  TunnelsModule.MioType0518 var17 = var4;
                  if (var17.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18)) {
                     TunnelsModule.MioType0518 var20 = var6;
                     TunnelsModule.MioType0518 var19 = var4;
                     var19.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var20);
                     TunnelsModule.MioType0518 var22 = var6;
                     HashSet var21 = var2;
                     var21.add(var22);
                  }
               }

               var5++;
            }
         }

         var3++;
      }
   }

   private void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(ChunkPos var1, WorldChunk var2) {
      short var10000 = 20558;
      ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      int var3 = ((WorldView)var11).getBottomY() + 1;
      int var12 = 242166037;
      int var4 = (int)MioType1312.m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO(var12) - 2;

      for (int var5 = 0; var5 < 16; var5++) {
         for (int var6 = 0; var6 < 16; var6++) {
            ChunkPos var13 = var1;
            int var7 = var13.getStartX() + var5;
            ChunkPos var14 = var1;
            int var8 = var14.getStartZ() + var6;

            for (int var9 = var3; var9 < var4; var9++) {
               int var18 = var8;
               int var17 = var9;
               int var16 = var7;
               Mutable var15 = m$$e2dmOF1lQ1WQvAJGM1ye9YK3uVGei79HEAwQO487Nr3o09TjLgCdU3DlZPs4b5kVbdG9hFreS7rDL55nR1fNbFXZYNKCZvWzu;
               var15.set(var16, var17, var18);
               int var21 = -1309760166;
               Mutable var20 = m$$e2dmOF1lQ1WQvAJGM1ye9YK3uVGei79HEAwQO487Nr3o09TjLgCdU3DlZPs4b5kVbdG9hFreS7rDL55nR1fNbFXZYNKCZvWzu;
               TunnelsModule var19 = this;
               if (var19.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG((BlockPos)var20, var21)) {
                  int var24 = -368192518;
                  Mutable var23 = m$$e2dmOF1lQ1WQvAJGM1ye9YK3uVGei79HEAwQO487Nr3o09TjLgCdU3DlZPs4b5kVbdG9hFreS7rDL55nR1fNbFXZYNKCZvWzu;
                  TunnelsModule var22 = this;
                  if (!var22.m$$eLdRobYVUfMv4Y93qgorZyyT10FhoBNAOsbeQXToFhShfqWqaXaffNCTX1h8UNzZIcrsFIJp4wOanqyBvT1F8amdhcH1y0M9w((BlockPos)var23, var24)) {
                     int var36 = 701785905;
                     Mutable var35 = m$$e2dmOF1lQ1WQvAJGM1ye9YK3uVGei79HEAwQO487Nr3o09TjLgCdU3DlZPs4b5kVbdG9hFreS7rDL55nR1fNbFXZYNKCZvWzu;
                     TunnelsModule var34 = this;
                     if (var34.m$$vbahMKxGXCMHhxqLybZSXH3j3lb9BQNvpbuS7GJiqO6iDSPBYucv8SeA1mMc5XUeAfCavlLyIgno5IXDswKEcPxhmsG0oJYOr((BlockPos)var35, var36)) {
                        Queue var40 = this.m$$6iPMZpM5pbi1kWkxyl02mkjaaKyH3eZTrAzwwrh5yvUNGCw2cNOTnRZzKMGUKtYdgy6hL64ILi9mRoKpIvoqR4ARO9iYm0Nf5;
                        TunnelsModule.MioType0518 var38 = new TunnelsModule.MioType0518(var7, var9, var8, var7 + 1, var9 + 1, var8 + 1, false);
                        Queue var37 = var40;
                        var37.add(var38);
                     }
                  } else {
                     int var10 = var9;

                     while (var9 < var4) {
                        int var10003 = var9 + 1;
                        int var28 = var8;
                        int var27 = var10003;
                        int var26 = var7;
                        Mutable var25 = m$$e2dmOF1lQ1WQvAJGM1ye9YK3uVGei79HEAwQO487Nr3o09TjLgCdU3DlZPs4b5kVbdG9hFreS7rDL55nR1fNbFXZYNKCZvWzu;
                        Mutable var10001 = var25.set(var26, var27, var28);
                        int var31 = -368192518;
                        Mutable var30 = var10001;
                        TunnelsModule var29 = this;
                        if (!var29.m$$eLdRobYVUfMv4Y93qgorZyyT10FhoBNAOsbeQXToFhShfqWqaXaffNCTX1h8UNzZIcrsFIJp4wOanqyBvT1F8amdhcH1y0M9w((BlockPos)var30, var31)
                           )
                         {
                           break;
                        }

                        var9++;
                     }

                     Queue var39 = this.m$$6iPMZpM5pbi1kWkxyl02mkjaaKyH3eZTrAzwwrh5yvUNGCw2cNOTnRZzKMGUKtYdgy6hL64ILi9mRoKpIvoqR4ARO9iYm0Nf5;
                     TunnelsModule.MioType0518 var33 = new TunnelsModule.MioType0518(var7, var10, var8, var7 + 1, var9 + 1, var8 + 1, true);
                     Queue var32 = var39;
                     var32.add(var33);
                  }
               }
            }
         }
      }
   }

   private boolean m$$vbahMKxGXCMHhxqLybZSXH3j3lb9BQNvpbuS7GJiqO6iDSPBYucv8SeA1mMc5XUeAfCavlLyIgno5IXDswKEcPxhmsG0oJYOr(BlockPos var1, int var2) {
      BlockPos var3 = var1;
      BlockPos var10001 = var3.up();
      int var6 = ((703931928 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var2) & 0xFF);
      BlockPos var5 = var10001;
      TunnelsModule var4 = this;
      if (var4.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var5, var6)) {
         BlockPos var7 = var1;
         var10001 = var7.down();
         int var10 = ((-1715009287 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-1715009287 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -1311775067;
         BlockPos var9 = var10001;
         TunnelsModule var8 = this;
         if (!var8.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var9, var10)) {
            BlockPos var11 = var1;
            BlockPos var12 = var11.up();
            var10001 = var12.up();
            int var15 = (((27957428 ^ var2 + 18) + 13 >>> 13 | (27957428 ^ var2 + 18) + 13 << 19) ^ protectionSeed) - 18;
            BlockPos var14 = var10001;
            TunnelsModule var13 = this;
            if (!var13.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var14, var15)) {
               BlockPos var16 = var1;
               var10001 = var16.north();
               int var17 = 858318008;
               int var10002 = (Integer.reverseBytes(var17) ^ var2 - 37) + 43 << 16;
               int var18 = 858318008;
               int var19 = (var10002 | (Integer.reverseBytes(var18) ^ var2 - 37) + 43 >>> 16) ^ -1311775043;
               int var22 = Integer.reverse(var19) - 37;
               BlockPos var21 = var10001;
               TunnelsModule var20 = this;
               if (var20.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var21, var22)) {
                  BlockPos var23 = var1;
                  var10001 = var23.south();
                  int var26 = ((-1165417665 + (protectionSeed ^ var2) ^ 31) >>> 10 | (-1165417665 + (protectionSeed ^ var2) ^ 31) << 22) - (var2 << 13) ^ 11379;
                  BlockPos var25 = var10001;
                  TunnelsModule var24 = this;
                  if (var24.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var25, var26)) {
                     BlockPos var27 = var1;
                     BlockPos var28 = var27.up();
                     var10001 = var28.north();
                     int var31 = 351868477 - (1311775083 | var2) ^ var2 >>> 1;
                     BlockPos var30 = var10001;
                     TunnelsModule var29 = this;
                     if (var29.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var30, var31)) {
                        BlockPos var32 = var1;
                        BlockPos var33 = var32.up();
                        var10001 = var33.south();
                        int var36 = ((-1165417665 + (protectionSeed ^ var2) ^ 31) >>> 10 | (-1165417665 + (protectionSeed ^ var2) ^ 31) << 22) - (var2 << 13)
                           ^ 11379;
                        BlockPos var35 = var10001;
                        TunnelsModule var34 = this;
                        if (var34.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var35, var36)) {
                           BlockPos var37 = var1;
                           var10001 = var37.east();
                           int var38 = 858318008;
                           var10002 = (Integer.reverseBytes(var38) ^ var2 - 37) + 43 << 16;
                           int var39 = 858318008;
                           int var40 = (var10002 | (Integer.reverseBytes(var39) ^ var2 - 37) + 43 >>> 16) ^ -1311775043;
                           int var43 = Integer.reverse(var40) - 37;
                           BlockPos var42 = var10001;
                           TunnelsModule var41 = this;
                           if (!var41.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var42, var43)) {
                              BlockPos var44 = var1;
                              var10001 = var44.west();
                              int var47 = ((-1124447904 + var2 >>> 15 | -1124447904 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
                              BlockPos var46 = var10001;
                              TunnelsModule var45 = this;
                              if (!var45.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var46, var47)) {
                                 BlockPos var48 = var1;
                                 BlockPos var49 = var48.up();
                                 var10001 = var49.east();
                                 int var52 = (-1784409048 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
                                 BlockPos var51 = var10001;
                                 TunnelsModule var50 = this;
                                 if (!var50.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var51, var52)) {
                                    BlockPos var53 = var1;
                                    BlockPos var54 = var53.up();
                                    var10001 = var54.west();
                                    int var57 = (-334941496 + (~var2 & protectionSeed) ^ var2 >>> 3) - -952133040;
                                    BlockPos var56 = var10001;
                                    TunnelsModule var55 = this;
                                    if (!var55.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(
                                       var56, var57
                                    )) {
                                       return true;
                                    }
                                 }
                              }
                           }

                           return false;
                        }
                     }
                  }
               }

               BlockPos var58 = var1;
               var10001 = var58.east();
               int var61 = ((703931928 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var2) & 0xFF);
               BlockPos var60 = var10001;
               TunnelsModule var59 = this;
               if (var59.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var60, var61)) {
                  BlockPos var62 = var1;
                  var10001 = var62.west();
                  int var65 = (
                        (((-1265046191 ^ protectionSeed + var2) >>> 7 | (-1265046191 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                           | (((-1265046191 ^ protectionSeed + var2) >>> 7 | (-1265046191 ^ protectionSeed + var2) << 25) ^ var2) << 29
                     )
                     ^ protectionSeed;
                  BlockPos var64 = var10001;
                  TunnelsModule var63 = this;
                  if (var63.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var64, var65)) {
                     BlockPos var66 = var1;
                     BlockPos var67 = var66.up();
                     var10001 = var67.east();
                     int var70 = ((703931928 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
                        - ((protectionSeed ^ var2) & 0xFF);
                     BlockPos var69 = var10001;
                     TunnelsModule var68 = this;
                     if (var68.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var69, var70)) {
                        BlockPos var71 = var1;
                        BlockPos var72 = var71.up();
                        var10001 = var72.west();
                        int var75 = (-2121751932 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
                        BlockPos var74 = var10001;
                        TunnelsModule var73 = this;
                        if (var73.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var74, var75)) {
                           BlockPos var76 = var1;
                           var10001 = var76.north();
                           int var79 = ((1226279419 + var2 >>> 5 | 1226279419 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
                           BlockPos var78 = var10001;
                           TunnelsModule var77 = this;
                           if (!var77.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var78, var79)) {
                              BlockPos var80 = var1;
                              var10001 = var80.south();
                              int var83 = (-898208123 ^ var2 >>> 4) - 952133036 ^ protectionSeed & var2;
                              BlockPos var82 = var10001;
                              TunnelsModule var81 = this;
                              if (!var81.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var82, var83)) {
                                 BlockPos var84 = var1;
                                 BlockPos var85 = var84.up();
                                 var10001 = var85.north();
                                 int var88 = (-334941496 + (~var2 & protectionSeed) ^ var2 >>> 3) - -952133040;
                                 BlockPos var87 = var10001;
                                 TunnelsModule var86 = this;
                                 if (!var86.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var87, var88)) {
                                    BlockPos var89 = var1;
                                    BlockPos var90 = var89.up();
                                    var10001 = var90.south();
                                    int var93 = ((-1165417665 + (protectionSeed ^ var2) ^ 31) >>> 10 | (-1165417665 + (protectionSeed ^ var2) ^ 31) << 22)
                                          - (var2 << 13)
                                       ^ 11379;
                                    BlockPos var92 = var10001;
                                    TunnelsModule var91 = this;
                                    if (!var91.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(
                                       var92, var93
                                    )) {
                                       return true;
                                    }
                                 }
                              }
                           }

                           return false;
                        }
                     }
                  }
               }

               return false;
            }
         }
      }

      return false;
   }

   private boolean m$$eLdRobYVUfMv4Y93qgorZyyT10FhoBNAOsbeQXToFhShfqWqaXaffNCTX1h8UNzZIcrsFIJp4wOanqyBvT1F8amdhcH1y0M9w(BlockPos var1, int var2) {
      MioType0042 var7 = this.m$$Lg1i0lePB2IyA9oQpmzyQZspEHyI0Oeac1db4b26o45w4Ulyx7VjH9bemwMMyArnBXo4q5lj4Uak9fyawtzZgRpqQ3FR8fq00;
      Boolean var8 = (Boolean)var7.getValue();
      if (!var8) {
         return false;
      }

      Type var9 = Type.HORIZONTAL;
      Iterator var3 = var9.iterator();

      BlockState var19;
      Block var20;
      do {
         Iterator var10 = var3;
         if (!var10.hasNext()) {
            Type var21 = Type.VERTICAL;
            var3 = var21.iterator();

            TunnelsModule var31;
            BlockPos var32;
            int var33;
            do {
               Iterator var22 = var3;
               if (!var22.hasNext()) {
                  return true;
               }

               Iterator var23 = var3;
               Direction var35 = (Direction)var23.next();
               Direction var25 = var35;
               BlockPos var24 = var1;
               BlockPos var36 = var24.offset(var25);
               int var28 = ((-366175878 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var2) & 0xFF);
               BlockPos var27 = var36;
               TunnelsModule var26 = this;
               if (!var26.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var27, var28)) {
                  break;
               }

               Direction var30 = var35;
               BlockPos var29 = var36;
               BlockPos var10001 = var29.offset(var30);
               var33 = ((1096475285 + var2 >>> 15 | 1096475285 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
               var32 = var10001;
               var31 = this;
            } while (var31.m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(var32, var33));

            return false;
         }

         Iterator var11 = var3;
         Direction var4 = (Direction)var11.next();
         Direction var13 = var4;
         BlockPos var12 = var1;
         BlockPos var5 = var12.offset(var13);
         BlockPos var15 = var5;
         ClientWorld var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var6 = ((World)var14).getBlockState(var15);
         BlockState var16 = var6;
         if (!((AbstractBlockState)var16).isSolid()) {
            break;
         }

         Block var18 = Blocks.BAMBOO_BLOCK;
         BlockState var17 = var6;
         if (((AbstractBlockState)var17).isOf(var18)) {
            break;
         }

         var20 = Blocks.BASALT;
         var19 = var6;
      } while (!((AbstractBlockState)var19).isOf(var20));

      return false;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      TunnelsModule.MioType0518 var1, ChunkPos var2
   ) {
      int var5 = 1056964608;
      int var8 = var1.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm;
      int var7 = var1.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT;
      float var6 = 0.5F;
      float var3 = MathHelper.lerp(var6, var7, var8);
      int var9 = 1056964608;
      int var12 = var1.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU;
      int var11 = var1.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH;
      float var10 = 0.5F;
      float var4 = MathHelper.lerp(var10, var11, var12);
      ChunkPos var13 = var2;
      if (var3 >= var13.getStartX()) {
         ChunkPos var14 = var2;
         if (var3 <= var14.getEndX()) {
            ChunkPos var15 = var2;
            if (var4 >= var15.getStartZ()) {
               ChunkPos var16 = var2;
               if (var4 <= var16.getEndZ()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private boolean m$$c6Hl5JG5AeSd4f8zdjRcTBK9KIhOaWM8hYPdKJzolEMJMzasc9DpRM7vDkA5IGWTGrBQQ4vh4M9iU8T0Ng2dmNgk4AzKWM8UG(BlockPos var1, int var2) {
      BlockPos var4 = var1;
      ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var5 = ((World)var3).getBlockState(var4);
      return !((AbstractBlockState)var5).isSolid();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void f() {
      m[0] = "4Q!0\r\u0017:Xf8\n\fwY+y-N\u0003\u0000A4\u000f\u0002\u001dpY.-Jh\u0004;\u0015\"/\u0003Z^$4,:\u007fKj\"\u0017\u001bU}\b\u0017L+P7\u0018\u0016\n3{U\u000e+6>gc\u0018\u0015@iEWh\u0011)5MC\b\u001d?0[^'*\u0013nW;\u0016\\\u0012hn>)\u0012\u001a\u0001Xf>0=#p|9T\\4\u0010+\t,!:n:30\u00160\\d<\f\u0011,rV\f\t<+`ii\u0001\rkpL\f\u0010<7Dn-\u00139\u001aSB,W\u0011-AUm\u0011I.WUd3\u0015\u0014wV\u0017T+-\u0003z43\u001a<{\\$5 \bfb\u0013\u0007\u0013\u0003GB25\f\nRy.SO\u0017vf\u0010";
      m[1] = "\u0019nN8Un\u0019nYdYa\u0003%YzYt\u0004T\b\"\u000b";
      m[2] = double.class;
      n[2] = "java/lang/Double";
      m[3] = "\u0006\t5)H+\r\u0006$f\"(\u0019\n/-";
      m[4] = long.class;
      n[4] = "java/lang/Long";
      m[5] = "RwnO\bb\\~)G\u000fy\u0011\u007fd\u0006\u000eI\t\\rT1dp \u0010E*XE\u007f#m\u0012[[p\u001a\u0012$5]T\u0015\u00110Y\u0007B\u0007C\n`E{\b{%Fqc\u000f\u0017%FqhwF\u0005:\u000e \u0002wYisV/C\u001bZy[,\u001b\u0011<Eg*F3Bsh\u0002t\u0015eruux%Y\u0006a\u0013W7";
      m[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      m[7] = "Z\u001a[\u001eN/T\u0013\u001c\u0016I4\u0019\u0012QWm\u0018z8'7s\rV6\u0011$\u00137A+\u0000)}3\u0003.\u0010$\u001f\u0011c\u0018?\u0004l5U\u000f\u0002B\u007f6T\f\u0002*\u0015\u0003_M35Q\u0001Q\u000722T&v\bCEe\u0002n6\u0001\u0001\u0014xC5,\u001aF\t|* 7e\u000fs&4\u001dr*}\u001b\u0002&\u0011\u0003sMG\u0003i";
      m[8] = int.class;
      n[8] = "java/lang/Integer";
      m[9] = void.class;
      n[9] = "java/lang/Void";
      m[10] = "65qsN\u0014(=k<\u0003\u000e27r`\u0012\u00042 )s\u0014\u000e1=d<!\u001539nq\"\u000e38bs\u000e";
      m[11] = "(P0l}c6X*#0y,R3\u007f!s,EhH+s!D2b!E'C0d0s";
      m[12] = "\u001d;&\u001coZ\u001647S\u0013C\u001941\u001f-S";
      m[13] = "\u001a;C\u0006\t\u0010\u00043YID\n\u001e9@\u0015U\u0000\u001e.\u001b!R\u0011\u0005(P";
      m[14] = "\u001dMRz \u0014\u001dME&,\u001b\u0007\u0006E8,\u000e\u0000w\u0014buM";
      m[15] = "\u001e:7_4z\u001e: \u00038u\u0004q \u001d8`\u0003\u0000uBa";
      m[16] = "\u00100\u00011&=\u00100\u0016m*2\n{\u0016s*'\r\nG,xl";
      m[17] = "pCP\f\u0001[{LACfYnGA\b]";
      m[18] = "\u0001.\tQ@2\u000f'NYG)B&\u0003\u0018`k6\u007fiUB'(\u000fqO`o]{\u0013to\n6%vEy\t\u000f\u0000c\u000bo2.*UiZi\u001e/\u001fy[/\u0006\u0004}of\u0013\u000b\u0018KyXe\\:\u007f\t\\\f\u00002kiP\u001a\u0005$vFg6[(\u0013w\u00117]\u0011\u0016H_?4'N_}\u0018\u0016\u000fTX\u0019";
      m[19] = "O&\t\u0007\\rQ.\u0013H>nV3";
      m[20] = "y&\u0000?u~g.\u001ap\u0012\u007fv5\u0017*4y";
      m[21] = "\u001b\n^\fIP\u0010\u0005OC(^\u001b\u000eK\u0019";
      m[22] = "b.\u007fn4\u0017i!n!\\\u0017g.}";
      m[23] = float.class;
      n[23] = "java/lang/Float";
      m[24] = "K\u000b\u00024r\u001cE\u0002E<u\u0007\b\u0003\b}s1\u007f[t\u0015}\u000b^\u000fz:S\u001d_\rFh]&O-K+p%u^yalE|\bv\u0012\u007fF\\\u0018I5r'B\u0000].y?R7O#xGh\u0006km-5a!\u0015\u0011j\ns\nb\u0012b\u001b\\\nk)w%\u00169\u00146\u007f\u0000w=e\fYBv+\u001a:r";
      m[25] = "\u0018Q\ni[&\u0018Q\u001d5W)\u0002\u001a\u001d+W<\u0005kJr\u000ex";
      m[26] = "\u0012\u00002\u0019DO\u000f\u0015j;\u0005B\u0017\u0013";
      m[27] = "\u001f5\nTN\u0012\u001f5\u001d\bB\u001d\u0005~\u001d\u0016B\b\u0002\u000fLI\u001b";
      m[28] = "B\u001f/ }9I\u0010>o\u001e4\\\u0016";
      m[29] = "d6P$\"\u0006j?\u0017,%\u001d'>Zm\u0006\\s\u00156\u001e{;^\u001c\t/\u000f%gfG \u0004.Fg<\u00103<Jd\u0010-\u0004Zqf\u000e./\u000e0>:\u0001\u0006-a0<8\u001b[A=\r81\u000fl\u0006J!|#K$)/#3:21{\u001f*<0\u001f\n\u000e\u0004D&:\n\u0005Pc=6%= X\u001b(\"\u000e";
      m[30] = "\u00115m\u000e9t\u001f<*\u0006>oR=gG`L2\n79cz9:z\u0014c\"Nb+\b\u001ca\u0016 \u0017-\u0006tO\u0015\u000b$\u0018k\u000e70-#r\u0005\u001d\u000f\u00009V& (\u0016\nuD8s\u0010ds8<q21N\b\u0004\u0005W\u0011p33'\u0013\u0016)&\u0003\u001b&\bK5\bz%\u0019P3hu\u0004!c\u0011?$*4";
      m[31] = "`\bC5\r'`\bTi\u0001(zCTw\u0001=}2\u0005(Sv*\u000e[z\u0013=Q_\u0004(Y";
      m[32] = "(\u007f8z.T(\u007f/&\"[24/8\"N5E}mq\u000e";
      m[33] = "F6H+:>X>RdE>I\"[";
      m[34] = "A5%A\n9O<bI\r\"\u0002=/\b\b=kc:Y)9\u001e?9_*:H\u0019e@\r0a?Fy+\u0002\u0014<@d[\u0010[1Zg\u000f\u0015\u0014 C\u001a(:V\u0019Ao!=a\u0016x\u00157'Y#EJ%?JfbF4\f\u001a&fZ\u00148T9JA\u00128v!ed0\u0018NdzU\u0010\u0001~8j\u007f$";
      m[35] = "<r\u0012QEq\"z\b\u001e\rq8p\u0010Y\u0004jxC\u0016U\u000fm5r\u0010U";
      m[36] = "J41i6.T<+&[4L9\"kl2O;";
      m[37] = "3\u0000\tLUg-\b\u0013\u0003(w-";
      m[38] = "H\u001f\u001cCi5H\u001f\u000b\u001fe:RT\u000b\u0001e/U%_Y2";
      m[39] = "\r1\tM\u0014w\r1\u001e\u0011\u0018x\u0017z\u001e\u000f\u0018m\u0010\u000bOQM&";
      m[40] = ")W\u001f\u0015\u001cF\"X\u000eZpE,Z\f\u0015\\";
      m[41] = ",\n\u000fA@},\n\u0018\u001dLr6A\u0018\u0003Lg10I\\\u0018$";
      m[42] = "G\u000e{CtBG\u000el\u001fxM]El\u0001xXZ4=^,\u001b\r\bc\fjXvY<X*";
      m[43] = "U5J\u0012f*U5]Nj%O~]Pj0H\u000f\r\t8q";
      m[44] = "3Z@\u00031|=S\u0007\u000b6gpRJJ\u001dP)z\u000b\u0002\u0013%\u0011R+]4T1[?\b\u0016+hx\n\u0005!B,\b\u0019\u001am}<L\u00068\u0011V\u0010Y\b)\u001a\\\u001c\b\u001b\u0004\u001a\\\u0006{\t\u00049@-^:)\u0019D\u001bH\u0007V\u0015Z\u000f]\u0005/\u0012$lX\u00068nJ*o$\u0002?ujjY#\u0014v\n\u0006+#\u0019";
      m[45] = "Od7\u0006H\u0012Od ZD\u001dU/ DD\bR^p\u0019\u0015";
      m[46] = "\u001eX`O\u0004\u0016\u0010Q'G\u0003\r]Pj\u0006\u0000*=w(K.0#\u0004?\u001a\\\u001d Y-c9<8Q\u0000\u0011$\u0001\u0018g\rT+M0E\u0018t\u000b7\u0002O4{'6\u0018\u007f\u000fC[J5y?E?;>u\u0001v\u000e>\u0018U(\u0011\u001f\u001c9G\u0019\u0017\u001eIKI\u0019n\u0005<6s=p;5\u0011N4O_+\u001ak~TZ";
      m[47] = "ExP8\u0019L[pJwtVCuC:CP@wU";
      m[48] = "3Js:8\u007f$\u00030xG#?F\u0017+#?4:wr-<i[s}:;Y";
      m[49] = "`\u0019\u00179\u0010\u0017wA\u0010yo\u001e`U\rB\u0002\u0000rW\u0003(P\n<Oq";
      m[50] = "\u0017\u001dh\u007fQ<\u0015\u001b~q?<\u0017\u0011\u0004|G*\t\u000fn.Md\u0011}8 A0FL=-Sh{";
      m[51] = "\u0001)\u000bkvo\u000f([a\td\t>-{u~3%)~nl\u0013BY*c{_#]%t|o,\u0015b4?R.\u0015\"x\u0005";
      m[52] = "jU<%h\u001c|Hn~S\u0015mP?)?'9\u0014gplpjU<%h\u001c|Hn~S";
      m[53] = "uI\u0001\u0005\u00111cTS^*8rL\u0002\tF\n&\bZ_\u0011]dM^VF3/W[\u0011*7fS\tUF!{\u0001Rn";
      m[54] = "\u001d<\\\u001c&p^{F\u0019G\u0019$8t7& \u000f#\u0018<zr\u001e\u0000z\"x\u00129'A\u001d\"s]\u0000B\u00146s9\u0000\u001f\u0006\u000e\u0010\u0011\u001eu[8\u0012)\rL\r:/\"~OZ\t&.'j\u001c\u000b19/x:\u001f0?\u0010\u0014,\u0003. \u007fG\u001c5%\\\u0003B;\u0017\r\u000eyt=\u0007 *\u0007U_\u0007;\u0000\fef|sP%U\u0006#,\u0001<%Xw!\u001epD\\x6\u0019@";
      m[55] = "FX\u000euF\u001fD^\u0018{(\u001dNU\u000ba(HD\u0004\u0018#W\u0018SI\b\u001b";
      m[56] = "AsaA]G\u0018\u007fzxG\u0007\nLE)Iy\u001bvY\u001eCKEye\u0019_ewI`4XwH,h\u0005\u0018gmIy4DSOhz1iDci>\u0019^Vt(xA]@t!Z\u001dg`wR=#^\u0014[qZ\u0012Ol}a\\({qCVn\u001bpPcw\\\u0004yEXk:GdaGU\u0005\u001fAO\u001foiFMT&,4\u0006G\u0016\u0017)9\u0014\u001f+";
      m[57] = "wD\u0017@\u0010*aYE\u001b+#pA\u0014LG\u0011$\u0005L\u0014\u0017FwD\u0017@\u0010*aYE\u001b+";
      m[58] = "~n\u0010Hs58/\u0017\u0017\u00164jjK\u0013z\u0006<-\u0016K/Q|uV\u0016-2juBt";
      m[59] = "]\u0012|h\u0016%\b\u0002i||/\u001a^nv\u001d.Z5v`>4s>Sp\u0018:Z8Sc%\rdB*]6\bO ]g\u0010\u0014N3p=B\u0016z9ps\u0007\nK,[C2{l\u0016IH0\u0011\f,\\S\u001e8n\u0011Ln1wN\u0012S1.-J0y40\u0011H6Y\\<\u0000p\u000fV]\u0016%T\u0018~\r\u0010*Z\u001cyd\u0012,L\u0012\u00173L HBv7C7Or)c@0\u000e\ryt\r 6";
      m[60] = "r\u0003zm-B\u007f\u0001qdBZ\"@~wB\u001e\u007fQm;#\u001apFj\u000b|NsA+t,Y>Q\u0013";
      m[61] = "@VyX~{AF2_\u0003(\u0012G\u0002\u000629\u001a\u00063\u0003?+B;";
      m[62] = "nCg_*$f@`^@=!\r\\D\u00181@oLu\u007f<cEVO\u00025aX=J\u0005\u001eK}|R\u00026HBou%ehbj\r\u007fgIg@\u000b\u001aiB\u0010Im\u001a\u001eP\u001c|Y\u0019aN|s[\fdW]Nk\f)myrty2W~5\u007f\u0003#FG2K)(mBgF'\u0011KCv4\"i\u007fSg\b-50H\f\np2s\u0011m\u000e\u007f%t!0\u0005>=0\u00105\b,e\r";
      m[63] = "*X\u001a.Drd\u000f[9 }9\u001a\n%LOh^Rz\u0018\u0018d\u001d\u0014{]!;\u0016[( &:Z\u0010z_v-\u0017\u0000B";
      m[64] = "rs\u0005dH\u0019pu\u0013j&\u0011b~\u0013cZ\u0017d\u0013\u00046@\u000ba|\u0013nGK\u001e";
      m[65] = "n\u0001G@\f\u0011a]\b[gHaLUU\u000bz5\u000f\u0004\u000e_-5AZC\u001bPrY\u000bJg";
      m[66] = "+FD\u001etplY\u001c_D)+L\\J8/-!K\u001f\"3(N\\G%sW";
      m[67] = "\u000e\u00021ZY,\u0003\u0000:S6+\u001f\u00161|Mung9r\u007f<xE%^\u0006\u000bRE\u0004lL\u0005Ld$XR)\u0002w\u001aeL\u000bT\u0004i\u0003w+n]:{\r\u0015kg%X\t\u001fWG8Ny6\u000e\n\u001c\u0006I\u0007OA\"|}\u0001\u000fa Cx6]P=^x\fwy\u0014`T\u0000\u0002F\u0000\fU<b`h<\rv\u0003_(\\R)RFX\u0002\u0006$M\n9\u0006\t3J:d\rH+\u000e\u000ba\u0000Zs3";
      m[68] = "\u0003jGjaXKmBt\\P\u0017}?u$F\tcU'.\b\u0011\u0011\u0003)\"\\F \u0006$0\u0004{";
      m[69] = "\u001e)\u0018z\\-\u001f`\u001aj5!U5\"(g \u001fDJ]ix3H+o~9!H9KX\u001f\u0001y\"!W.)x\u0000mQ+#r0\u007f\r'\u0007hDO|/\u001f 5._\n9W\u001f}p\u0002\bV\u0014`h/\u001bP\u0000Jw:+P\u0010p^\u001c\u001bC\u001bu\\5\u0019`:Ol\u001b\u000bg=k\u0004\u0005)B<\u0010\u000bt\u0013gKq\u000f{\u0004`{~G<D#F|G|\b\u0019";
      m[70] = "\u0010j04}\u001d\u0005gsd\u0000\u000f\u0019yQ1d\u001d\u0019\u0005b \u007f\u0012\u0006o0*1\nt";
      m[71] = "m3\u0011z*Qx1\u0018|\u0017\u0004|0\u001f {6-|@w.a\u007f>\u0007z-\\}>G6\u0017_!&\u0001wv[.1\u0006G)Q{2O&-^l5\u007fy'\u000bo|\u001e}(\u001chL";
      m[72] = "v\u0005\u000f\"Cb/\t\u0014\u001bY\"=> ]dkv\u001f.r\fDz<\b{\u0005d~\\Wcyax;%ZQVH\f+GqN\u007f\u001d\u0000dEmp$\u0019FL7O,SwmjI'4Z\u0001@{\u001bSTWTV,.|e?X\u0018,p\\6!\u001d0`Yvo\")|z5K\u001dQw\u0006jQ,ky\r|c\rWvQ3xf";
      m[73] = "\u0004!\u0014.W`\u0000&N<25\f<H&^\u0007Q{\u0012q2nQ*VqSj^=QA";
      m[74] = "YH\u0017E;\u0016KABHY\u0014]OF\u00135&\u000b\n\u0018Lfq\u000e\u0003L\ni\u0010\n\f[\rY";
      m[75] = "5zk_\t\ny(t\u00169^ =z\u0017}R>9\u0006\nY_++o\b_I%E";
      m[76] = "23=\\\u007fpg#(H\u0015zu\u007f)PDu\u001f\u0015)\\$%\u00021+^N$\u001e\u001f.\u007fTp4inrVf63(Ceo\u00165\tElQc*j|QMd<\u0006hlr\u001fb?E-B\u0012/<y/a$=/\bi\\9+)_N\"\u0019\u00021brbih*Vp&<)/\\hGd7\u00149y\u007f5=8P{y#3V\u0007%u'c7\u0003*b S.Bmmd2fEhsY";
      m[77] = "\u001d\u0012\u001b\u0019\b;\u0013\u0013K\u0013w?\u0017\u001e\u001e\u0014)8\u0017\u0004\u001ah\u0019#\u000bDMU\u001b#K\bw";
      m[78] = "\u007fM,$f\u001fkWj$\tJuAQ q\\k_;r{\u0012s-m|wF$\u001chqe\u001e\u0019";
      m[79] = "Vo\u001b\u007f\u000b&\u0003\u007f\u000eka,\u0011#,Z0\"o2\u0016F\u0007(]l\u0019z\u00004s^)\u007f-3aaLw\u001csqD)f-/Ef\be(\u0002RJ\t!\u00005@]HgX6V]AE\u0004\fv^2\":5\u0002r\u0011E\u000b$zT\u0001C1\u0010gj6q\u0002\u001bFJ\u0017C\u001d\u0012Sq\u000b%^\u000fwn5\u001a\u0006*Y6\u000fv_&B\u000f\u0015{]&X?\u0011|\u00074=3Ad\u0004t\f6Lv\\I";
      m[80] = "{sBK\u000bTl+E\u000bt[\u007f4b]\u0004G\u0016s\u0015N\u0011\u0006'v\u0018\\I;";
      m[81] = "Smt\u0016\u000e`Qkb\u0018`fRq\u0018FPcA=yB_tF\ru\u0000\u001f{Mg'\nQc?";
      m[82] = "CQp\u000bxN\u0000\u0016j\u000e\u0019\u0013EHT\fF3C\u0011Q;E,}Dn<w)oPg\bE9bqh-k,WjS)Z-\u0007bl@u\u0016sGp/{\u0015\u0001J20F*\u0006j6;D\u0016Z\u0015b7w%eA5)$\u000etSw\u0003 IpFM<}:DPV\u0003u\u001f\u007fvG<c\u000fEI{qt\rA_{\u001b&\u0007\u000fG\tOwID\u0015v\u001f`\u0004T-";
      m[83] = "M\u000bY\u0001Y\r\nYLG:Q\u0010\u0001N5[I\f;F3]H\u001d\u0003L\u007f\u0001\rG\u0002Q\u001f^R\u0016\u001b!FKZ\u0006\u001b\\\u0001S\u000b\u000fg";
      m[84] = "}\u0000yr\r{dZp|vpv\u0011\u001b:\u0007zn\u001df}\u001f+ga\"r\u0019dc\u001cejHm\u001fXjl\u0007ib\u001fr=\u000e\u0015";
      m[85] = "\u0012=I/ClZ:L1~f\r M4\u001fk\u0011F\\%\u0001\u007f\u0018,\u000e/Ogjz\u0000#\u001b0[\u007f\r1C\r";
      m[86] = "2~fDc+o8uI\u001dj\u007f+}Xa\u00112:f\u0000`(m1)S\u001d h! \\s{o3!9";
      m[87] = "\u001b:p\u000eJ2N*e\u001a 8\\vpU`9M\u0018TVi0+6'\u0005\u0010/\u001c8A\u0000|\u00173kX*@\u001a\u0019\u0005^[@\f(6X)R:\u0014\u0017^)e/\u0019!pZl%*\u001f$\u0015l>9gZ$\u007f\u0001? Q2ya\u000e:'.\u0011<-jGSf2J6~-O>L\u0013i(\u007f\u0018@\u0007TkJ$\u00131 \u0007\\9Aj\u001bU\u00107\u000ejzQ\u001f \tZ'Z^8Mk\"WL`p";
      m[88] = "6U\u001aG\u001a\u00142R@U\u007fA>HFO\u0013sc\u000f\u001c\u0016\u007f\u001ac^X\u0018\u001e\u001elI_(";
      m[89] = "\u0007fQR\ba^jJk\u0012!L5g-\bh\u0007U|PM}.9l31\u007f*@r\u000e,m\u001af\t)KK]GR\u0016<\\*OEW\u0005=$NK49Q;HU\u00018f\u0000<K Im0=JV;s]:w\u0010\rL\rTn\u0004.O\u001e5q\u0006-\\]a|V04\u0019GNT\u0012V\u0012k5\u0010\u0014p\u0002>V\u0006\u0014d`<D\u0004\u0006q\u001d{\\U\u000f\r";
      m[90] = "G\b1 re\u0017\u001c/?\u0011;C\u001f#=}\t\u0014\\sg+^T\u0001\"#| B\ny8\u0011b\u001f\u001d&g g\u0012\u000f~Z";
      m[91] = "R 9+b\u0002R)zl\u000b_[$\"pgm\u000f`{/0:\bh(i;[\fg?n\u000b\u0004\u00062<'j\u0000\t%;\u00175\n\\&rv1\u0005K!BssA\n1zsz\u0002MX";
      m[92] = "c\u0012X3d\\a\u0014N=\nOb\u0017S#gtarS9h\u000f?\u0000Pa:Z\u000fN\u0005#o\b>K\b175";
      m[93] = "\u0017qPy\u000ba\u0010|U`7>D7dM\ne9TZu~fRzdq|\u0005-{J\u007fPg\u001aysqI#\ngqdv\u0006\u000b`\u0005ek\u0001\ffxDj\u001b\n]kz}`Xt~$\r\u0019\u0001BCfT7XAH#T\u0002U}Ht\u0007$/]j^\u000f\u0003\u0015G}@t\u001e\nkdfZ9\b`a\u001f\tk\u0002e\n~\rd\u0015b:!Yg\u0012#EqN*\u0002\u001b";
      m[94] = "a_\u001c?\u001c\u0019fR\u0019& F2\u0019\b\u0006q\u0018yx\u0011\bKr'v\u0012\u0007\u001e\u0012FJ-\u0017\u0018s/\u000b\u0011gGLT\u0005\u0017?\u0019YBJ\u001a;xoNsL!zOn^2h\u0010@^P\u000b\u0013zl%n$\u001a\u001eb%y&\u0019I[uU29q\u001eQuL3bc|_\u0014`j@a\u007f7=\u0018B'h:Y\u001e\u0013tKF8\u001a\u001ccLvgN\u001fd\r\t7YRt5";
      m[95] = "h;Pv\u0012bj=Fx|pe)Q\u0018B;n%\fyF4y\"<";
      m[96] = "=}\u0012\u0016/\u0003?{\u0004\u0018A\u0010<x\u0019\u0006,#5y~\u0000.R+'\u0000B&\u0012i\u001dBI?\u000fl,GD-WQ";
      m[97] = "\u001eeWt|O\bx\u0005/GF\u0019`Tx+tM$\f.z#\u001eeWt|O\bx\u0005/G";
      m[98] = "u\u0005-XT9g\fxU6;q\u0002|\u000eZ\t,E&Q64e\u001dwRZ\"xO,i_5n\u0004\u007fR\u000f!p\u001b\u001c";
      m[99] = "@gC%L?\u0015wV1&5\u0007+E\u0004J\nLmy\u001e{>ny\u0014\u0011\u0017kRhO:t!Z[\u0011xh0LMn\ta+Ajq\u0010z7egs H)t~A\u0010O>EAc\u001cviK7u\u0006T\u0002jlR;h\u0011i\u007f\u0014?a9M~Y\nX\f\u0012I\u0018)C<KlhyWhn6W@L)Hl\u0013,Z4\u001a7(~\u0016:U7Iz\u0019-R\u0007\u0014qX5\u00166\u0011|Jm+";
      m[100] = "b*^\u0006m\b3{\u000b\u0014\f\u0011jnU#k\u001dn\u0015\u000bXf\u000f3t\u000fWq\b\u0003";
      m[101] = "Tj\u0003\\M<PmYN(i\\w_TD[\u00010\u0005\u0002(2\u0001aA\u0003I6\u000evF3";
      m[102] = "ha(bAr\u007f(k >5oo\u007f`E\"\u0002/\"p@\u007fc+-gGO<!xd\u000e.8.oc>";
      m[103] = "\u0011n\u001aJdo\u001e2UQ\u000f6\u001e#\b_c\u0004J`Y\u0003>SJ.\u0007Is.\r6V@\u000f";
      m[104] = "4b\u001cT!\u0014mn\u0007m;T\u007f{\t\n\"4\u000bD\n/\u0006\u0002\u000eG&Wc!\t~\u00113/!?~921\u0012?]:\u0013b\u0014\u0019`1'\u000e\u00033:)\u00155\u0017\u001dn\u001c\u0011 :3d\u0001P$>/<C\u0010d\u0004\u000b;'\u0015\u0013\u0000(;7)%\u0012/d\u0015\u0003\u0014<:\\B(\u000fEll\u0003\u00000\t\u001eSx\n=\u001cj~\u0014S1\u0007S?\u0016Q$@,o\u0001\u001c4x";
      m[105] = "%u\u001aK&A$eQL[\u0006wda\u0015j\u0003\u007f%P\u0010g\u0011'\u0018_Gg\u0007\"g\u000fP*\u0017\u001a";
      m[106] = ".\u0006kks\u007f!Z$p\u0018&!Ky~t\u0014w\n$&(CuFvhd>2^'a\u0018!}Ekr$.!\np\u0019";
      m[107] = "\u0006\u000b{(z_\u0011B8j\u0005\u0018\u0001\u0005,*~\u000f&\n==~bRK+.5\u0003VD<)\u0005\\\\\u0011?`dXS\u00068P";
      m[108] = "`\ni\u001blyt\u0010/\u001b\u0003=a\u000eprn=y\u0018f\u0018<77\u0000\u0014";
      m[109] = "u\u0012\u007f\u001f%!%\u0006a\u0000F\u007fq\u0005m\u0002*M!@6[y\u001a Hs\u0000{+%EaXF";
      m[110] = "Ov7a\u0005UYke:>\\Hs4mRn\u001c7l5\u000e9Ov7a\u0005UYke:>";
      m[111] = "O\u001d?,v)\u0005Xcw\u001d:R\u0007d't6k\td7pP\tQ~/ a\f\\lw\u001d";
      m[112] = "U\u0019\f\rJG\u0005\u0013V\f:\u0012\u0019\u0005Rj|5[H|pbFL\u0019\u000e]a\u001b^`k|y\u0013s\u0012vAY%~Wy\rq\u0007kwYwC\rGxuvY=|@\t\nt;LFm{\u007f7ru\\~Y\u0017[\u0012M\\x\u0005j\u0014L\t\n\u000bjmW|w1NsiuP\fGL\rk[)\rW\b1Z\u0017LWH\\[MIT7";
      m[113] = "\u000f\u0017)W|\u0004J\u0010uEEX\u0018DPt5Q\u000e&`PyMI\u0017Kl\u000fOO'LL\u001d~V-Kbul_P\"i+YrX\"I\u000eBw\u0012r{)es0Oc&y\u000f\f/T\u001f\u0002N!pn>{NQLm5TT-n\u0011uvs)W\u0011\flfU,y>~PU{B\u000fSkPV)y\fJ\r/\u0018|\u0001XU\u0012";
      m[114] = "9N\u001dWWs/SO\flz>K\u001e[\u0000Hj\u000fF\u0003V\u001f9N\u001dWWs/SO\fl";
      m[115] = "\u001b\u000e/h\u00153\r\u0013}3.:\u001c\u000b,dB\bHOt3\u0012_\u001b\u000e/h\u00153\r\u0013}3.";
      m[116] = "\u000e\u001a \u0004OP[\n5\u0010%ZIV5\u000bL_ 9;.ut :+\u0011\\{\u0014\u0010\u0019:u\u007f^\u0018p\u0005O\u000e/#\r\u001f]U\u0018!t.g^\u001c=u\u0000id=0\u001a\u001cNAU!&(\u001cZ \u0011v1xR,\u0014\u0000\b[[!\u000b\n\u000eCXX;\u001b-^@&7 9U_\u0000\u0001\u0004YB}4=1aOF\u0006\u0011p\rY[TJK_\u0015U\u001bJ*[\u001aB\u001czwP[ZXKr]I\u0002e";
      m[117] = "~4Z\u0010\u0001py9_\t=/-rj7\f0[2l\u0013B$p\u001fw\u001b\u0003/b\u0019i\u0010\u0004;}\u001a{8@6F?W\b\\\u0004b\u0017\r1o\u001bh3~\u0011Z(j\u0000\t\u0019|{{;U\u0010z$@5p\r\u0000\u001b9f\f\t\u0005wA\u0019\u0000\u000fl\u0017`\u0000|-\u0005qm\u001eR\u000bzsX'ZH\u00012l=\\v\u0003zk \u0000\u0017\u0007u|'0HSv{fO\u0018D;k^";
      m[118] = "{_W-aKt\u0003\u00186\n\u0012t\u0012E8f  Q\u0014c3w \u001fJ.v\ng\u0007\u001b'\n";
      m[119] = "Y\u0019ho\u0013m]\u001e2}v8Q\u00044g\u001a\n\fCn?vc\f\u0012*0\u0017g\u0003\u0005-\u0000";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Tunnels";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Highlights dug-out tunnels.";
   }

   static {
      String[] var25 = new String[]{
         "\u00e9\u00e8\u001b1\u0084*\u0016i=;}\u001e\u00feL)m\u00d8[\u00e0\u00e5M(\u001c\u00c3L\u00c2F", "0\u008d\u00b6\u0004\u0010O\u00b8"
      };
      e = var25;
      String[] var26 = new String[2];
      f = var26;
      long[] var27 = new long[]{
         7707488649244298970L,
         3275869786652370545L,
         -73594946198653525L,
         -7429137835877156536L,
         8108110604190043060L,
         -3005398279014513515L,
         3665278295250701083L,
         6192898134275793807L,
         3512745271257758322L,
         7744698411458426271L,
         -5349343048152393351L,
         -998284840414498685L,
         -8280298861136958330L,
         1169656031302414212L,
         -8958330655645044332L,
         -6605183975525789820L,
         3095541954270743474L,
         2967793160972307090L,
         5156698790705153725L,
         4240269295481395682L,
         6290919663770256799L,
         2870107928921615636L,
         -1196411707019437584L,
         -9003093466742790553L,
         7736334055652549477L,
         -7166871801581121060L,
         -4403059155678822877L,
         -3018265226935288552L,
         -3066859131410777880L,
         5464718972488135434L,
         -8824768562780181930L,
         -5214879881930871206L,
         1202206557563288675L,
         -7011735407177065446L,
         3674509419575896557L,
         -4077156107526813084L,
         3735433789761696833L,
         -1246601381127678647L,
         -3956212754236603525L,
         1655038791472079539L,
         -3069686488584448676L,
         7613799905754346467L,
         -2676014671006824179L,
         -4526694416782747191L,
         -2159090131224110272L,
         4819347721336396141L,
         -5456272194617851357L,
         -8290161405195034978L,
         -3885878493363912763L,
         -4503453305046523211L,
         298038077269167962L,
         -3908874283065787815L,
         2333894331885398327L,
         8870735826512742510L,
         -7201461385891354477L,
         557518783788158313L,
         -8369849684155703129L,
         5820963058568050672L,
         2275166447320778093L,
         -1623503654874618265L,
         2565860955267799191L,
         -7271057609183418582L,
         -3144481125571033524L,
         -2380911979620771468L,
         3042029165440164475L,
         -6355361057047755001L,
         -7355018200437133601L,
         7494175384964633928L,
         1959465899871494225L,
         -1448924162683869032L,
         6593804779441210922L,
         -1220446520800000154L,
         -1249990357873629076L,
         32297808224991940L,
         5910131869068272701L,
         372990339065078674L,
         8125441080499582291L,
         5923658446096774096L,
         -7087886314894841742L,
         -3695653696242139774L,
         -3940542662183852531L,
         103366149270924850L,
         291946220360599L,
         8487085801735251607L,
         -9025090560441515294L,
         -826383440665766859L,
         -4629529844551807619L,
         -7067666705134073609L,
         -8786179967149197585L,
         -6888193764919545090L,
         972590504136653977L,
         8832154233690440963L,
         -4535047204856521357L,
         -2375196549448132111L,
         6474737639439916116L,
         -70496106781777968L,
         -5503207343782899200L,
         7217499732573661533L,
         -9206268312326789588L,
         8528057700541143723L,
         4968545255499524956L,
         8191465979915399646L
      };
      g = var27;
      Integer[] var28 = new Integer[102];
      h = var28;
      long[] var29 = new long[]{2129075954819836056L, 9079949851141965584L, 281082373032819957L, 8310258774886094343L, 5080966242695340035L};
      i = var29;
      Long[] var30 = new Long[5];
      j = var30;
      Object[] var31 = new Object[]{
         "4Q!0\r\u0017:Xf8\n\fwY+y-N\u0003\u0000A4\u000f\u0002\u001dpY.-Jh\u0004;\u0015\"/\u0003Z^$4,:\u007fKj\"\u0017\u001bU}\b\u0017L+P7\u0018\u0016\n3{U\u000e+6>gc\u0018\u0015@iEWh\u0011)5MC\b\u001d?0[^'*\u0013nW;\u0016\\\u0012hn>)\u0012\u001a\u0001Xf>0=#p|9T\\4\u0010+\t,!:n:30\u00160\\d<\f\u0011,rV\f\t<+`ii\u0001\rkpL\f\u0010<7Dn-\u00139\u001aSB,W\u0011-AUm\u0011I.WUd3\u0015\u0014wV\u0017T+-\u0003z43\u001a<{\\$5 \bfb\u0013\u0007\u0013\u0003GB25\f\nRy.SO\u0017vf\u0010",
         "\u0019nN8Un\u0019nYdYa\u0003%YzYt\u0004T\b\"\u000b",
         double.class,
         "\u0006\t5)H+\r\u0006$f\"(\u0019\n/-",
         long.class,
         "RwnO\bb\\~)G\u000fy\u0011\u007fd\u0006\u000eI\t\\rT1dp \u0010E*XE\u007f#m\u0012[[p\u001a\u0012$5]T\u0015\u00110Y\u0007B\u0007C\n`E{\b{%Fqc\u000f\u0017%FqhwF\u0005:\u000e \u0002wYisV/C\u001bZy[,\u001b\u0011<Eg*F3Bsh\u0002t\u0015eruux%Y\u0006a\u0013W7",
         boolean.class,
         "Z\u001a[\u001eN/T\u0013\u001c\u0016I4\u0019\u0012QWm\u0018z8'7s\rV6\u0011$\u00137A+\u0000)}3\u0003.\u0010$\u001f\u0011c\u0018?\u0004l5U\u000f\u0002B\u007f6T\f\u0002*\u0015\u0003_M35Q\u0001Q\u000722T&v\bCEe\u0002n6\u0001\u0001\u0014xC5,\u001aF\t|* 7e\u000fs&4\u001dr*}\u001b\u0002&\u0011\u0003sMG\u0003i",
         int.class,
         void.class,
         "65qsN\u0014(=k<\u0003\u000e27r`\u0012\u00042 )s\u0014\u000e1=d<!\u001539nq\"\u000e38bs\u000e",
         "(P0l}c6X*#0y,R3\u007f!s,EhH+s!D2b!E'C0d0s",
         "\u001d;&\u001coZ\u001647S\u0013C\u001941\u001f-S",
         "\u001a;C\u0006\t\u0010\u00043YID\n\u001e9@\u0015U\u0000\u001e.\u001b!R\u0011\u0005(P",
         "\u001dMRz \u0014\u001dME&,\u001b\u0007\u0006E8,\u000e\u0000w\u0014buM",
         "\u001e:7_4z\u001e: \u00038u\u0004q \u001d8`\u0003\u0000uBa",
         "\u00100\u00011&=\u00100\u0016m*2\n{\u0016s*'\r\nG,xl",
         "pCP\f\u0001[{LACfYnGA\b]",
         "\u0001.\tQ@2\u000f'NYG)B&\u0003\u0018`k6\u007fiUB'(\u000fqO`o]{\u0013to\n6%vEy\t\u000f\u0000c\u000bo2.*UiZi\u001e/\u001fy[/\u0006\u0004}of\u0013\u000b\u0018KyXe\\:\u007f\t\\\f\u00002kiP\u001a\u0005$vFg6[(\u0013w\u00117]\u0011\u0016H_?4'N_}\u0018\u0016\u000fTX\u0019",
         "O&\t\u0007\\rQ.\u0013H>nV3",
         "y&\u0000?u~g.\u001ap\u0012\u007fv5\u0017*4y",
         "\u001b\n^\fIP\u0010\u0005OC(^\u001b\u000eK\u0019",
         "b.\u007fn4\u0017i!n!\\\u0017g.}",
         float.class,
         "K\u000b\u00024r\u001cE\u0002E<u\u0007\b\u0003\b}s1\u007f[t\u0015}\u000b^\u000fz:S\u001d_\rFh]&O-K+p%u^yalE|\bv\u0012\u007fF\\\u0018I5r'B\u0000].y?R7O#xGh\u0006km-5a!\u0015\u0011j\ns\nb\u0012b\u001b\\\nk)w%\u00169\u00146\u007f\u0000w=e\fYBv+\u001a:r",
         "\u0018Q\ni[&\u0018Q\u001d5W)\u0002\u001a\u001d+W<\u0005kJr\u000ex",
         "\u0012\u00002\u0019DO\u000f\u0015j;\u0005B\u0017\u0013",
         "\u001f5\nTN\u0012\u001f5\u001d\bB\u001d\u0005~\u001d\u0016B\b\u0002\u000fLI\u001b",
         "B\u001f/ }9I\u0010>o\u001e4\\\u0016",
         "d6P$\"\u0006j?\u0017,%\u001d'>Zm\u0006\\s\u00156\u001e{;^\u001c\t/\u000f%gfG \u0004.Fg<\u00103<Jd\u0010-\u0004Zqf\u000e./\u000e0>:\u0001\u0006-a0<8\u001b[A=\r81\u000fl\u0006J!|#K$)/#3:21{\u001f*<0\u001f\n\u000e\u0004D&:\n\u0005Pc=6%= X\u001b(\"\u000e",
         "\u00115m\u000e9t\u001f<*\u0006>oR=gG`L2\n79cz9:z\u0014c\"Nb+\b\u001ca\u0016 \u0017-\u0006tO\u0015\u000b$\u0018k\u000e70-#r\u0005\u001d\u000f\u00009V& (\u0016\nuD8s\u0010ds8<q21N\b\u0004\u0005W\u0011p33'\u0013\u0016)&\u0003\u001b&\bK5\bz%\u0019P3hu\u0004!c\u0011?$*4",
         "`\bC5\r'`\bTi\u0001(zCTw\u0001=}2\u0005(Sv*\u000e[z\u0013=Q_\u0004(Y",
         "(\u007f8z.T(\u007f/&\"[24/8\"N5E}mq\u000e",
         "F6H+:>X>RdE>I\"[",
         "A5%A\n9O<bI\r\"\u0002=/\b\b=kc:Y)9\u001e?9_*:H\u0019e@\r0a?Fy+\u0002\u0014<@d[\u0010[1Zg\u000f\u0015\u0014 C\u001a(:V\u0019Ao!=a\u0016x\u00157'Y#EJ%?JfbF4\f\u001a&fZ\u00148T9JA\u00128v!ed0\u0018NdzU\u0010\u0001~8j\u007f$",
         "<r\u0012QEq\"z\b\u001e\rq8p\u0010Y\u0004jxC\u0016U\u000fm5r\u0010U",
         "J41i6.T<+&[4L9\"kl2O;",
         "3\u0000\tLUg-\b\u0013\u0003(w-",
         "H\u001f\u001cCi5H\u001f\u000b\u001fe:RT\u000b\u0001e/U%_Y2",
         "\r1\tM\u0014w\r1\u001e\u0011\u0018x\u0017z\u001e\u000f\u0018m\u0010\u000bOQM&",
         ")W\u001f\u0015\u001cF\"X\u000eZpE,Z\f\u0015\\",
         ",\n\u000fA@},\n\u0018\u001dLr6A\u0018\u0003Lg10I\\\u0018$",
         "G\u000e{CtBG\u000el\u001fxM]El\u0001xXZ4=^,\u001b\r\bc\fjXvY<X*",
         "U5J\u0012f*U5]Nj%O~]Pj0H\u000f\r\t8q",
         "3Z@\u00031|=S\u0007\u000b6gpRJJ\u001dP)z\u000b\u0002\u0013%\u0011R+]4T1[?\b\u0016+hx\n\u0005!B,\b\u0019\u001am}<L\u00068\u0011V\u0010Y\b)\u001a\\\u001c\b\u001b\u0004\u001a\\\u0006{\t\u00049@-^:)\u0019D\u001bH\u0007V\u0015Z\u000f]\u0005/\u0012$lX\u00068nJ*o$\u0002?ujjY#\u0014v\n\u0006+#\u0019",
         "Od7\u0006H\u0012Od ZD\u001dU/ DD\bR^p\u0019\u0015",
         "\u001eX`O\u0004\u0016\u0010Q'G\u0003\r]Pj\u0006\u0000*=w(K.0#\u0004?\u001a\\\u001d Y-c9<8Q\u0000\u0011$\u0001\u0018g\rT+M0E\u0018t\u000b7\u0002O4{'6\u0018\u007f\u000fC[J5y?E?;>u\u0001v\u000e>\u0018U(\u0011\u001f\u001c9G\u0019\u0017\u001eIKI\u0019n\u0005<6s=p;5\u0011N4O_+\u001ak~TZ",
         "ExP8\u0019L[pJwtVCuC:CP@wU",
         "3Js:8\u007f$\u00030xG#?F\u0017+#?4:wr-<i[s}:;Y",
         "`\u0019\u00179\u0010\u0017wA\u0010yo\u001e`U\rB\u0002\u0000rW\u0003(P\n<Oq",
         "\u0017\u001dh\u007fQ<\u0015\u001b~q?<\u0017\u0011\u0004|G*\t\u000fn.Md\u0011}8 A0FL=-Sh{",
         "\u0001)\u000bkvo\u000f([a\td\t>-{u~3%)~nl\u0013BY*c{_#]%t|o,\u0015b4?R.\u0015\"x\u0005",
         "jU<%h\u001c|Hn~S\u0015mP?)?'9\u0014gplpjU<%h\u001c|Hn~S",
         "uI\u0001\u0005\u00111cTS^*8rL\u0002\tF\n&\bZ_\u0011]dM^VF3/W[\u0011*7fS\tUF!{\u0001Rn",
         "\u001d<\\\u001c&p^{F\u0019G\u0019$8t7& \u000f#\u0018<zr\u001e\u0000z\"x\u00129'A\u001d\"s]\u0000B\u00146s9\u0000\u001f\u0006\u000e\u0010\u0011\u001eu[8\u0012)\rL\r:/\"~OZ\t&.'j\u001c\u000b19/x:\u001f0?\u0010\u0014,\u0003. \u007fG\u001c5%\\\u0003B;\u0017\r\u000eyt=\u0007 *\u0007U_\u0007;\u0000\fef|sP%U\u0006#,\u0001<%Xw!\u001epD\\x6\u0019@",
         "FX\u000euF\u001fD^\u0018{(\u001dNU\u000ba(HD\u0004\u0018#W\u0018SI\b\u001b",
         "AsaA]G\u0018\u007fzxG\u0007\nLE)Iy\u001bvY\u001eCKEye\u0019_ewI`4XwH,h\u0005\u0018gmIy4DSOhz1iDci>\u0019^Vt(xA]@t!Z\u001dg`wR=#^\u0014[qZ\u0012Ol}a\\({qCVn\u001bpPcw\\\u0004yEXk:GdaGU\u0005\u001fAO\u001foiFMT&,4\u0006G\u0016\u0017)9\u0014\u001f+",
         "wD\u0017@\u0010*aYE\u001b+#pA\u0014LG\u0011$\u0005L\u0014\u0017FwD\u0017@\u0010*aYE\u001b+",
         "~n\u0010Hs58/\u0017\u0017\u00164jjK\u0013z\u0006<-\u0016K/Q|uV\u0016-2juBt",
         "]\u0012|h\u0016%\b\u0002i||/\u001a^nv\u001d.Z5v`>4s>Sp\u0018:Z8Sc%\rdB*]6\bO ]g\u0010\u0014N3p=B\u0016z9ps\u0007\nK,[C2{l\u0016IH0\u0011\f,\\S\u001e8n\u0011Ln1wN\u0012S1.-J0y40\u0011H6Y\\<\u0000p\u000fV]\u0016%T\u0018~\r\u0010*Z\u001cyd\u0012,L\u0012\u00173L HBv7C7Or)c@0\u000e\ryt\r 6",
         "r\u0003zm-B\u007f\u0001qdBZ\"@~wB\u001e\u007fQm;#\u001apFj\u000b|NsA+t,Y>Q\u0013",
         "@VyX~{AF2_\u0003(\u0012G\u0002\u000629\u001a\u00063\u0003?+B;",
         "nCg_*$f@`^@=!\r\\D\u00181@oLu\u007f<cEVO\u00025aX=J\u0005\u001eK}|R\u00026HBou%ehbj\r\u007fgIg@\u000b\u001aiB\u0010Im\u001a\u001eP\u001c|Y\u0019aN|s[\fdW]Nk\f)myrty2W~5\u007f\u0003#FG2K)(mBgF'\u0011KCv4\"i\u007fSg\b-50H\f\np2s\u0011m\u000e\u007f%t!0\u0005>=0\u00105\b,e\r",
         "*X\u001a.Drd\u000f[9 }9\u001a\n%LOh^Rz\u0018\u0018d\u001d\u0014{]!;\u0016[( &:Z\u0010z_v-\u0017\u0000B",
         "rs\u0005dH\u0019pu\u0013j&\u0011b~\u0013cZ\u0017d\u0013\u00046@\u000ba|\u0013nGK\u001e",
         "n\u0001G@\f\u0011a]\b[gHaLUU\u000bz5\u000f\u0004\u000e_-5AZC\u001bPrY\u000bJg",
         "+FD\u001etplY\u001c_D)+L\\J8/-!K\u001f\"3(N\\G%sW",
         "\u000e\u00021ZY,\u0003\u0000:S6+\u001f\u00161|Mung9r\u007f<xE%^\u0006\u000bRE\u0004lL\u0005Ld$XR)\u0002w\u001aeL\u000bT\u0004i\u0003w+n]:{\r\u0015kg%X\t\u001fWG8Ny6\u000e\n\u001c\u0006I\u0007OA\"|}\u0001\u000fa Cx6]P=^x\fwy\u0014`T\u0000\u0002F\u0000\fU<b`h<\rv\u0003_(\\R)RFX\u0002\u0006$M\n9\u0006\t3J:d\rH+\u000e\u000ba\u0000Zs3",
         "\u0003jGjaXKmBt\\P\u0017}?u$F\tcU'.\b\u0011\u0011\u0003)\"\\F \u0006$0\u0004{",
         "\u001e)\u0018z\\-\u001f`\u001aj5!U5\"(g \u001fDJ]ix3H+o~9!H9KX\u001f\u0001y\"!W.)x\u0000mQ+#r0\u007f\r'\u0007hDO|/\u001f 5._\n9W\u001f}p\u0002\bV\u0014`h/\u001bP\u0000Jw:+P\u0010p^\u001c\u001bC\u001bu\\5\u0019`:Ol\u001b\u000bg=k\u0004\u0005)B<\u0010\u000bt\u0013gKq\u000f{\u0004`{~G<D#F|G|\b\u0019",
         "\u0010j04}\u001d\u0005gsd\u0000\u000f\u0019yQ1d\u001d\u0019\u0005b \u007f\u0012\u0006o0*1\nt",
         "m3\u0011z*Qx1\u0018|\u0017\u0004|0\u001f {6-|@w.a\u007f>\u0007z-\\}>G6\u0017_!&\u0001wv[.1\u0006G)Q{2O&-^l5\u007fy'\u000bo|\u001e}(\u001chL",
         "v\u0005\u000f\"Cb/\t\u0014\u001bY\"=> ]dkv\u001f.r\fDz<\b{\u0005d~\\Wcyax;%ZQVH\f+GqN\u007f\u001d\u0000dEmp$\u0019FL7O,SwmjI'4Z\u0001@{\u001bSTWTV,.|e?X\u0018,p\\6!\u001d0`Yvo\")|z5K\u001dQw\u0006jQ,ky\r|c\rWvQ3xf",
         "\u0004!\u0014.W`\u0000&N<25\f<H&^\u0007Q{\u0012q2nQ*VqSj^=QA",
         "YH\u0017E;\u0016KABHY\u0014]OF\u00135&\u000b\n\u0018Lfq\u000e\u0003L\ni\u0010\n\f[\rY",
         "5zk_\t\ny(t\u00169^ =z\u0017}R>9\u0006\nY_++o\b_I%E",
         "23=\\\u007fpg#(H\u0015zu\u007f)PDu\u001f\u0015)\\$%\u00021+^N$\u001e\u001f.\u007fTp4inrVf63(Ceo\u00165\tElQc*j|QMd<\u0006hlr\u001fb?E-B\u0012/<y/a$=/\bi\\9+)_N\"\u0019\u00021brbih*Vp&<)/\\hGd7\u00149y\u007f5=8P{y#3V\u0007%u'c7\u0003*b S.Bmmd2fEhsY",
         "\u001d\u0012\u001b\u0019\b;\u0013\u0013K\u0013w?\u0017\u001e\u001e\u0014)8\u0017\u0004\u001ah\u0019#\u000bDMU\u001b#K\bw",
         "\u007fM,$f\u001fkWj$\tJuAQ q\\k_;r{\u0012s-m|wF$\u001chqe\u001e\u0019",
         "Vo\u001b\u007f\u000b&\u0003\u007f\u000eka,\u0011#,Z0\"o2\u0016F\u0007(]l\u0019z\u00004s^)\u007f-3aaLw\u001csqD)f-/Ef\be(\u0002RJ\t!\u00005@]HgX6V]AE\u0004\fv^2\":5\u0002r\u0011E\u000b$zT\u0001C1\u0010gj6q\u0002\u001bFJ\u0017C\u001d\u0012Sq\u000b%^\u000fwn5\u001a\u0006*Y6\u000fv_&B\u000f\u0015{]&X?\u0011|\u00074=3Ad\u0004t\f6Lv\\I",
         "{sBK\u000bTl+E\u000bt[\u007f4b]\u0004G\u0016s\u0015N\u0011\u0006'v\u0018\\I;",
         "Smt\u0016\u000e`Qkb\u0018`fRq\u0018FPcA=yB_tF\ru\u0000\u001f{Mg'\nQc?",
         "CQp\u000bxN\u0000\u0016j\u000e\u0019\u0013EHT\fF3C\u0011Q;E,}Dn<w)oPg\bE9bqh-k,WjS)Z-\u0007bl@u\u0016sGp/{\u0015\u0001J20F*\u0006j6;D\u0016Z\u0015b7w%eA5)$\u000etSw\u0003 IpFM<}:DPV\u0003u\u001f\u007fvG<c\u000fEI{qt\rA_{\u001b&\u0007\u000fG\tOwID\u0015v\u001f`\u0004T-",
         "M\u000bY\u0001Y\r\nYLG:Q\u0010\u0001N5[I\f;F3]H\u001d\u0003L\u007f\u0001\rG\u0002Q\u001f^R\u0016\u001b!FKZ\u0006\u001b\\\u0001S\u000b\u000fg",
         "}\u0000yr\r{dZp|vpv\u0011\u001b:\u0007zn\u001df}\u001f+ga\"r\u0019dc\u001cejHm\u001fXjl\u0007ib\u001fr=\u000e\u0015",
         "\u0012=I/ClZ:L1~f\r M4\u001fk\u0011F\\%\u0001\u007f\u0018,\u000e/Ogjz\u0000#\u001b0[\u007f\r1C\r",
         "2~fDc+o8uI\u001dj\u007f+}Xa\u00112:f\u0000`(m1)S\u001d h! \\s{o3!9",
         "\u001b:p\u000eJ2N*e\u001a 8\\vpU`9M\u0018TVi0+6'\u0005\u0010/\u001c8A\u0000|\u00173kX*@\u001a\u0019\u0005^[@\f(6X)R:\u0014\u0017^)e/\u0019!pZl%*\u001f$\u0015l>9gZ$\u007f\u0001? Q2ya\u000e:'.\u0011<-jGSf2J6~-O>L\u0013i(\u007f\u0018@\u0007TkJ$\u00131 \u0007\\9Aj\u001bU\u00107\u000ejzQ\u001f \tZ'Z^8Mk\"WL`p",
         "6U\u001aG\u001a\u00142R@U\u007fA>HFO\u0013sc\u000f\u001c\u0016\u007f\u001ac^X\u0018\u001e\u001elI_(",
         "\u0007fQR\ba^jJk\u0012!L5g-\bh\u0007U|PM}.9l31\u007f*@r\u000e,m\u001af\t)KK]GR\u0016<\\*OEW\u0005=$NK49Q;HU\u00018f\u0000<K Im0=JV;s]:w\u0010\rL\rTn\u0004.O\u001e5q\u0006-\\]a|V04\u0019GNT\u0012V\u0012k5\u0010\u0014p\u0002>V\u0006\u0014d`<D\u0004\u0006q\u001d{\\U\u000f\r",
         "G\b1 re\u0017\u001c/?\u0011;C\u001f#=}\t\u0014\\sg+^T\u0001\"#| B\ny8\u0011b\u001f\u001d&g g\u0012\u000f~Z",
         "R 9+b\u0002R)zl\u000b_[$\"pgm\u000f`{/0:\bh(i;[\fg?n\u000b\u0004\u00062<'j\u0000\t%;\u00175\n\\&rv1\u0005K!BssA\n1zsz\u0002MX",
         "c\u0012X3d\\a\u0014N=\nOb\u0017S#gtarS9h\u000f?\u0000Pa:Z\u000fN\u0005#o\b>K\b175",
         "\u0017qPy\u000ba\u0010|U`7>D7dM\ne9TZu~fRzdq|\u0005-{J\u007fPg\u001aysqI#\ngqdv\u0006\u000b`\u0005ek\u0001\ffxDj\u001b\n]kz}`Xt~$\r\u0019\u0001BCfT7XAH#T\u0002U}Ht\u0007$/]j^\u000f\u0003\u0015G}@t\u001e\nkdfZ9\b`a\u001f\tk\u0002e\n~\rd\u0015b:!Yg\u0012#EqN*\u0002\u001b",
         "a_\u001c?\u001c\u0019fR\u0019& F2\u0019\b\u0006q\u0018yx\u0011\bKr'v\u0012\u0007\u001e\u0012FJ-\u0017\u0018s/\u000b\u0011gGLT\u0005\u0017?\u0019YBJ\u001a;xoNsL!zOn^2h\u0010@^P\u000b\u0013zl%n$\u001a\u001eb%y&\u0019I[uU29q\u001eQuL3bc|_\u0014`j@a\u007f7=\u0018B'h:Y\u001e\u0013tKF8\u001a\u001ccLvgN\u001fd\r\t7YRt5",
         "h;Pv\u0012bj=Fx|pe)Q\u0018B;n%\fyF4y\"<",
         "=}\u0012\u0016/\u0003?{\u0004\u0018A\u0010<x\u0019\u0006,#5y~\u0000.R+'\u0000B&\u0012i\u001dBI?\u000fl,GD-WQ",
         "\u001eeWt|O\bx\u0005/GF\u0019`Tx+tM$\f.z#\u001eeWt|O\bx\u0005/G",
         "u\u0005-XT9g\fxU6;q\u0002|\u000eZ\t,E&Q64e\u001dwRZ\"xO,i_5n\u0004\u007fR\u000f!p\u001b\u001c",
         "@gC%L?\u0015wV1&5\u0007+E\u0004J\nLmy\u001e{>ny\u0014\u0011\u0017kRhO:t!Z[\u0011xh0LMn\ta+Ajq\u0010z7egs H)t~A\u0010O>EAc\u001cviK7u\u0006T\u0002jlR;h\u0011i\u007f\u0014?a9M~Y\nX\f\u0012I\u0018)C<KlhyWhn6W@L)Hl\u0013,Z4\u001a7(~\u0016:U7Iz\u0019-R\u0007\u0014qX5\u00166\u0011|Jm+",
         "b*^\u0006m\b3{\u000b\u0014\f\u0011jnU#k\u001dn\u0015\u000bXf\u000f3t\u000fWq\b\u0003",
         "Tj\u0003\\M<PmYN(i\\w_TD[\u00010\u0005\u0002(2\u0001aA\u0003I6\u000evF3",
         "ha(bAr\u007f(k >5oo\u007f`E\"\u0002/\"p@\u007fc+-gGO<!xd\u000e.8.oc>",
         "\u0011n\u001aJdo\u001e2UQ\u000f6\u001e#\b_c\u0004J`Y\u0003>SJ.\u0007Is.\r6V@\u000f",
         "4b\u001cT!\u0014mn\u0007m;T\u007f{\t\n\"4\u000bD\n/\u0006\u0002\u000eG&Wc!\t~\u00113/!?~921\u0012?]:\u0013b\u0014\u0019`1'\u000e\u00033:)\u00155\u0017\u001dn\u001c\u0011 :3d\u0001P$>/<C\u0010d\u0004\u000b;'\u0015\u0013\u0000(;7)%\u0012/d\u0015\u0003\u0014<:\\B(\u000fEll\u0003\u00000\t\u001eSx\n=\u001cj~\u0014S1\u0007S?\u0016Q$@,o\u0001\u001c4x",
         "%u\u001aK&A$eQL[\u0006wda\u0015j\u0003\u007f%P\u0010g\u0011'\u0018_Gg\u0007\"g\u000fP*\u0017\u001a",
         ".\u0006kks\u007f!Z$p\u0018&!Ky~t\u0014w\n$&(CuFvhd>2^'a\u0018!}Ekr$.!\np\u0019",
         "\u0006\u000b{(z_\u0011B8j\u0005\u0018\u0001\u0005,*~\u000f&\n==~bRK+.5\u0003VD<)\u0005\\\\\u0011?`dXS\u00068P",
         "`\ni\u001blyt\u0010/\u001b\u0003=a\u000eprn=y\u0018f\u0018<77\u0000\u0014",
         "u\u0012\u007f\u001f%!%\u0006a\u0000F\u007fq\u0005m\u0002*M!@6[y\u001a Hs\u0000{+%EaXF",
         "Ov7a\u0005UYke:>\\Hs4mRn\u001c7l5\u000e9Ov7a\u0005UYke:>",
         "O\u001d?,v)\u0005Xcw\u001d:R\u0007d't6k\td7pP\tQ~/ a\f\\lw\u001d",
         "U\u0019\f\rJG\u0005\u0013V\f:\u0012\u0019\u0005Rj|5[H|pbFL\u0019\u000e]a\u001b^`k|y\u0013s\u0012vAY%~Wy\rq\u0007kwYwC\rGxuvY=|@\t\nt;LFm{\u007f7ru\\~Y\u0017[\u0012M\\x\u0005j\u0014L\t\n\u000bjmW|w1NsiuP\fGL\rk[)\rW\b1Z\u0017LWH\\[MIT7",
         "\u000f\u0017)W|\u0004J\u0010uEEX\u0018DPt5Q\u000e&`PyMI\u0017Kl\u000fOO'LL\u001d~V-Kbul_P\"i+YrX\"I\u000eBw\u0012r{)es0Oc&y\u000f\f/T\u001f\u0002N!pn>{NQLm5TT-n\u0011uvs)W\u0011\flfU,y>~PU{B\u000fSkPV)y\fJ\r/\u0018|\u0001XU\u0012",
         "9N\u001dWWs/SO\flz>K\u001e[\u0000Hj\u000fF\u0003V\u001f9N\u001dWWs/SO\fl",
         "\u001b\u000e/h\u00153\r\u0013}3.:\u001c\u000b,dB\bHOt3\u0012_\u001b\u000e/h\u00153\r\u0013}3.",
         "\u000e\u001a \u0004OP[\n5\u0010%ZIV5\u000bL_ 9;.ut :+\u0011\\{\u0014\u0010\u0019:u\u007f^\u0018p\u0005O\u000e/#\r\u001f]U\u0018!t.g^\u001c=u\u0000id=0\u001a\u001cNAU!&(\u001cZ \u0011v1xR,\u0014\u0000\b[[!\u000b\n\u000eCXX;\u001b-^@&7 9U_\u0000\u0001\u0004YB}4=1aOF\u0006\u0011p\rY[TJK_\u0015U\u001bJ*[\u001aB\u001czwP[ZXKr]I\u0002e",
         "~4Z\u0010\u0001py9_\t=/-rj7\f0[2l\u0013B$p\u001fw\u001b\u0003/b\u0019i\u0010\u0004;}\u001a{8@6F?W\b\\\u0004b\u0017\r1o\u001bh3~\u0011Z(j\u0000\t\u0019|{{;U\u0010z$@5p\r\u0000\u001b9f\f\t\u0005wA\u0019\u0000\u000fl\u0017`\u0000|-\u0005qm\u001eR\u000bzsX'ZH\u00012l=\\v\u0003zk \u0000\u0017\u0007u|'0HSv{fO\u0018D;k^",
         "{_W-aKt\u0003\u00186\n\u0012t\u0012E8f  Q\u0014c3w \u001fJ.v\ng\u0007\u001b'\n",
         "Y\u0019ho\u0013m]\u001e2}v8Q\u00044g\u001a\n\fCn?vc\f\u0012*0\u0017g\u0003\u0005-\u0000"
      };
      m = var31;
      String[] var32 = new String[120];
      var32[2] = "java/lang/Double";
      var32[4] = "java/lang/Long";
      var32[6] = "java/lang/Boolean";
      var32[8] = "java/lang/Integer";
      var32[9] = "java/lang/Void";
      var32[23] = "java/lang/Float";
      n = var32;
   }

   private static class MioType0518 {
      public int m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT;
      public int m$$1Z24ISOR80V4IRW6XMJ3rFWwYO7BLsivP1gaWxRxaVLSY6gfLSrIvuYP1LyG1sndg3PnxN6iY3brZJDy2jjhqHP3A6gYkyiJ2;
      public int m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH;
      public int m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm;
      public int m$$YcyzwxdIBgHtvbI6T2KtwJpDcJHmBi3CeJdzHg013PDbauhs9ayQbouNRNnLQIAQ1kydK8Nr5gFCTdfBZATCKvTFexiE2qzyj;
      public int m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU;
      public final boolean m$$6da7zbzGAlPASpnpMVSDfx4z1gtQ6rqzIq4uK5Z009JSyaG6AqFeFDEiTmnXZYDaCtnMZfKb8mWC4najZZmIH2nSYEQaC5KMT;
      private Box m$$237j5CsFA0Wedt1flZ4sAwGW6yliUOc50Zsf3CVbpwjcwkmEsnUaGowe8URGLkMlUbznmTUjJuBQYoVYnoJ2lnlAUqpr6rIXV = null;

      public MioType0518(int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
         this.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT = var1;
         this.m$$1Z24ISOR80V4IRW6XMJ3rFWwYO7BLsivP1gaWxRxaVLSY6gfLSrIvuYP1LyG1sndg3PnxN6iY3brZJDy2jjhqHP3A6gYkyiJ2 = var2;
         this.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH = var3;
         this.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm = var4;
         this.m$$YcyzwxdIBgHtvbI6T2KtwJpDcJHmBi3CeJdzHg013PDbauhs9ayQbouNRNnLQIAQ1kydK8Nr5gFCTdfBZATCKvTFexiE2qzyj = var5;
         this.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU = var6;
         this.m$$6da7zbzGAlPASpnpMVSDfx4z1gtQ6rqzIq4uK5Z009JSyaG6AqFeFDEiTmnXZYDaCtnMZfKb8mWC4najZZmIH2nSYEQaC5KMT = var7;
      }

      public Box m$$PCNPmoqMa8BcRkh1bg24pMgaUFIePQbHTEHfscwqkiJzUx1VB0dYlPIWI5Fbu0GcROBMoQ9AvOch08sSsmpvLJoN3Rs2d2lHB() {
         if (this.m$$237j5CsFA0Wedt1flZ4sAwGW6yliUOc50Zsf3CVbpwjcwkmEsnUaGowe8URGLkMlUbznmTUjJuBQYoVYnoJ2lnlAUqpr6rIXV == null) {
            this.m$$237j5CsFA0Wedt1flZ4sAwGW6yliUOc50Zsf3CVbpwjcwkmEsnUaGowe8URGLkMlUbznmTUjJuBQYoVYnoJ2lnlAUqpr6rIXV = new Box(
               this.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT,
               this.m$$1Z24ISOR80V4IRW6XMJ3rFWwYO7BLsivP1gaWxRxaVLSY6gfLSrIvuYP1LyG1sndg3PnxN6iY3brZJDy2jjhqHP3A6gYkyiJ2,
               this.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH,
               this.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm,
               this.m$$YcyzwxdIBgHtvbI6T2KtwJpDcJHmBi3CeJdzHg013PDbauhs9ayQbouNRNnLQIAQ1kydK8Nr5gFCTdfBZATCKvTFexiE2qzyj,
               this.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU
            );
         }

         return this.m$$237j5CsFA0Wedt1flZ4sAwGW6yliUOc50Zsf3CVbpwjcwkmEsnUaGowe8URGLkMlUbznmTUjJuBQYoVYnoJ2lnlAUqpr6rIXV;
      }

      public double m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(Vec3d var1) {
         double var2 = this.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT
            + (
                  this.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm
                     - this.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT
               )
               * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
         double var4 = this.m$$1Z24ISOR80V4IRW6XMJ3rFWwYO7BLsivP1gaWxRxaVLSY6gfLSrIvuYP1LyG1sndg3PnxN6iY3brZJDy2jjhqHP3A6gYkyiJ2
            + (
                  this.m$$YcyzwxdIBgHtvbI6T2KtwJpDcJHmBi3CeJdzHg013PDbauhs9ayQbouNRNnLQIAQ1kydK8Nr5gFCTdfBZATCKvTFexiE2qzyj
                     - this.m$$1Z24ISOR80V4IRW6XMJ3rFWwYO7BLsivP1gaWxRxaVLSY6gfLSrIvuYP1LyG1sndg3PnxN6iY3brZJDy2jjhqHP3A6gYkyiJ2
               )
               * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
         double var6 = this.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH
            + (
                  this.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU
                     - this.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH
               )
               * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
         double var13 = var6;
         double var11 = var4;
         double var9 = var2;
         Vec3d var8 = var1;
         return var8.squaredDistanceTo(var9, var11, var13);
      }

      public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(TunnelsModule.MioType0518 var1) {
         if (this.m$$6da7zbzGAlPASpnpMVSDfx4z1gtQ6rqzIq4uK5Z009JSyaG6AqFeFDEiTmnXZYDaCtnMZfKb8mWC4najZZmIH2nSYEQaC5KMT
            != var1.m$$6da7zbzGAlPASpnpMVSDfx4z1gtQ6rqzIq4uK5Z009JSyaG6AqFeFDEiTmnXZYDaCtnMZfKb8mWC4najZZmIH2nSYEQaC5KMT) {
            return false;
         }

         if (this.m$$6da7zbzGAlPASpnpMVSDfx4z1gtQ6rqzIq4uK5Z009JSyaG6AqFeFDEiTmnXZYDaCtnMZfKb8mWC4najZZmIH2nSYEQaC5KMT) {
            if (this.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT
                  != var1.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT
               || this.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm
                  != var1.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm) {
               return false;
            } else {
               return this.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH
                        == var1.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH
                     && this.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU
                        == var1.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU
                  ? this.m$$1Z24ISOR80V4IRW6XMJ3rFWwYO7BLsivP1gaWxRxaVLSY6gfLSrIvuYP1LyG1sndg3PnxN6iY3brZJDy2jjhqHP3A6gYkyiJ2
                        == var1.m$$YcyzwxdIBgHtvbI6T2KtwJpDcJHmBi3CeJdzHg013PDbauhs9ayQbouNRNnLQIAQ1kydK8Nr5gFCTdfBZATCKvTFexiE2qzyj
                     || this.m$$YcyzwxdIBgHtvbI6T2KtwJpDcJHmBi3CeJdzHg013PDbauhs9ayQbouNRNnLQIAQ1kydK8Nr5gFCTdfBZATCKvTFexiE2qzyj
                        == var1.m$$1Z24ISOR80V4IRW6XMJ3rFWwYO7BLsivP1gaWxRxaVLSY6gfLSrIvuYP1LyG1sndg3PnxN6iY3brZJDy2jjhqHP3A6gYkyiJ2
                  : false;
            }
         } else if (this.m$$1Z24ISOR80V4IRW6XMJ3rFWwYO7BLsivP1gaWxRxaVLSY6gfLSrIvuYP1LyG1sndg3PnxN6iY3brZJDy2jjhqHP3A6gYkyiJ2
               == var1.m$$1Z24ISOR80V4IRW6XMJ3rFWwYO7BLsivP1gaWxRxaVLSY6gfLSrIvuYP1LyG1sndg3PnxN6iY3brZJDy2jjhqHP3A6gYkyiJ2
            && this.m$$YcyzwxdIBgHtvbI6T2KtwJpDcJHmBi3CeJdzHg013PDbauhs9ayQbouNRNnLQIAQ1kydK8Nr5gFCTdfBZATCKvTFexiE2qzyj
               == var1.m$$YcyzwxdIBgHtvbI6T2KtwJpDcJHmBi3CeJdzHg013PDbauhs9ayQbouNRNnLQIAQ1kydK8Nr5gFCTdfBZATCKvTFexiE2qzyj) {
            boolean var2 = (
                  this.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT
                        == var1.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm
                     || this.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm
                        == var1.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT
               )
               && this.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH
                  == var1.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH
               && this.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU
                  == var1.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU;
            return var2
               ? true
               : (
                     this.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH
                           == var1.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU
                        || this.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU
                           == var1.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH
                  )
                  && this.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT
                     == var1.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT
                  && this.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm
                     == var1.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm;
         } else {
            return false;
         }
      }

      public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(TunnelsModule.MioType0518 var1) {
         int var3 = var1.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT;
         int var2 = this.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT;
         this.m$$KddaMAU3lzaTcQdFxHHyeBloRYLBcq2FG6veOKQnMswP1M9j060dFKX5m38EYkUCe0lcjDul6lcLaBlUWHgGrFzUPHimrJibT = Math.min(var2, var3);
         int var5 = var1.m$$1Z24ISOR80V4IRW6XMJ3rFWwYO7BLsivP1gaWxRxaVLSY6gfLSrIvuYP1LyG1sndg3PnxN6iY3brZJDy2jjhqHP3A6gYkyiJ2;
         int var4 = this.m$$1Z24ISOR80V4IRW6XMJ3rFWwYO7BLsivP1gaWxRxaVLSY6gfLSrIvuYP1LyG1sndg3PnxN6iY3brZJDy2jjhqHP3A6gYkyiJ2;
         this.m$$1Z24ISOR80V4IRW6XMJ3rFWwYO7BLsivP1gaWxRxaVLSY6gfLSrIvuYP1LyG1sndg3PnxN6iY3brZJDy2jjhqHP3A6gYkyiJ2 = Math.min(var4, var5);
         int var7 = var1.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH;
         int var6 = this.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH;
         this.m$$SEsW8uPs1JI8VUYz2dh2uTch12THIayRNCGhKxaX06sBt4swdTiSbKXQhjv5BN6aTlrUuFrxzOAum6R93HDgclNfhOgBVFniH = Math.min(var6, var7);
         int var9 = var1.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm;
         int var8 = this.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm;
         this.m$$5a9VIMwpV5PCYWZvkG43YhRgMzC9vUZOjDUvBYlno4ywU4TKO0LN8PWziH37kgw1fGvZlCe4R39myvZiOqsxnFXSTKQapIUxm = Math.max(var8, var9);
         int var11 = var1.m$$YcyzwxdIBgHtvbI6T2KtwJpDcJHmBi3CeJdzHg013PDbauhs9ayQbouNRNnLQIAQ1kydK8Nr5gFCTdfBZATCKvTFexiE2qzyj;
         int var10 = this.m$$YcyzwxdIBgHtvbI6T2KtwJpDcJHmBi3CeJdzHg013PDbauhs9ayQbouNRNnLQIAQ1kydK8Nr5gFCTdfBZATCKvTFexiE2qzyj;
         this.m$$YcyzwxdIBgHtvbI6T2KtwJpDcJHmBi3CeJdzHg013PDbauhs9ayQbouNRNnLQIAQ1kydK8Nr5gFCTdfBZATCKvTFexiE2qzyj = Math.max(var10, var11);
         int var13 = var1.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU;
         int var12 = this.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU;
         this.m$$0Pjl2a46PwPTdavoMhaIlFusfpQlFF7G5vA76wZtWNSY0UcP8XSCJLnUI6CDPPZWBv7raPeAagh5PsW0jekzllxUJmjat7agU = Math.max(var12, var13);
         this.m$$237j5CsFA0Wedt1flZ4sAwGW6yliUOc50Zsf3CVbpwjcwkmEsnUaGowe8URGLkMlUbznmTUjJuBQYoVYnoJ2lnlAUqpr6rIXV = null;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
