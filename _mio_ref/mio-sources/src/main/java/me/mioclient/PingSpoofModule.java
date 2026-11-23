package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.mixin.MioContract1927;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.s2c.common.ResourcePackSendS2CPacket;
import net.minecraft.util.crash.CrashException;

public class PingSpoofModule extends Module {
   private MioType0042 m$$E4rpjE05PmxQ7QY2jJ7EATtMj1RRgVuOWDBzyruyXH6UkmCn7maFhzqEOz7EyoxhRlBzGNaLdC2XrBA3xTyjqcNtx2T4zaZHA;
   private MioType0042 m$$qUEYvvSk1GYsV22b51ExbfA4Z3nVKwn1UoktPdcK3eZflRRl1xuqRo7Rau1kZRvQkyoQG4862QcnYcLrhOZkEyRHHtwm5gnbF;
   private MioType0042 m$$NHOVd9fUWZg5QPOR9zpaZG1T1Iugx6TtMDhwFH0YhNz6y3CtCiAbrgpzk3ayEpt9DjDO7fN5gD4w1IpCvQ8M3DRduOkcxXQmM;
   private final List m$$0N3dHfLx6VtsKstoGF1EzLCcWFNTNZ5DC3hSW5YHpaEIF43s1fsDNeKpmLdMH8T5yU6GNokcTXEmlqikQRHj15IbU3Amen7hC;
   private boolean m$$MP6bpqfKOrFMGfS5cDftjUqgrOtNTliZqo0djYHqUraQQGaolZNBHSUN0VwZi9sq8emkq3Lgb4LMATuYfcXyKy2RsEjPalGgd;
   private static int protectionSeed = 465650705;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final Object[] i;
   private static final String[] j;

   public PingSpoofModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.EXPLOIT);
      PingSpoofModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      ArrayList var2 = new ArrayList();
      this.m$$0N3dHfLx6VtsKstoGF1EzLCcWFNTNZ5DC3hSW5YHpaEIF43s1fsDNeKpmLdMH8T5yU6GNokcTXEmlqikQRHj15IbU3Amen7hC = Collections.synchronizedList(var2);
      this.m$$MP6bpqfKOrFMGfS5cDftjUqgrOtNTliZqo0djYHqUraQQGaolZNBHSUN0VwZi9sq8emkq3Lgb4LMATuYfcXyKy2RsEjPalGgd = true;
   }

   @Override
   public void onToggle() {
      int var3 = -337251432;
      boolean var2 = true;
      PingSpoofModule var1 = this;
      var1.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(var2, var3);
      List var4 = this.m$$0N3dHfLx6VtsKstoGF1EzLCcWFNTNZ5DC3hSW5YHpaEIF43s1fsDNeKpmLdMH8T5yU6GNokcTXEmlqikQRHj15IbU3Amen7hC;
      var4.clear();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0755 var1) {
      PingSpoofModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var5 = -337251432;
         boolean var4 = false;
         PingSpoofModule var3 = this;
         var3.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(var4, var5);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      int var6 = 1909050907;
      PingSpoofModule var5 = this;
      PingSpoofModule.MioEnum0400 var7 = var5.m$$LVOovQXOCHgSTdgAc9dS6XcVJ4NOI9HPRg9ONi5Map135AxWY7UPHlHLOByEArtM29VWlJvKu9eVdjElrlel6M39q1bgKUjCX(var6);
      if (!var7.m$$b4EgApKwtKDWGVRaNxOCRQgSORKiHUng67i8xxF30aMu5fhoImPcxBJjfeqzkcuhaQw2HU2aQNMZczJlJgomy4j9UUtmAHZCD()) {
         MioType1552.MioType1555 var8 = var1;
         if (var8.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CommonPongC2SPacket var2) {
            CommonPongC2SPacket var9 = var2;
            if (var9.getParameter() < 0) {
               int var10 = -1555323580;
               if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var10)) {
                  return;
               }
            }
         }

         int var12 = -1916554139;
         PingSpoofModule var11 = this;
         if (var11.m$$hchrUoASlI6CKPEAdZaH6NywyOSLfcZV77P4SwmNVhlOkIByScdrZAGkvsKo2qQ64qCIEET2eW0Tt9gKBn27rUAszHQIBQOol(var12)) {
            MioType1552.MioType1555 var13 = var1;
            Packet var10001 = var13.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD();
            int var16 = -722650858;
            Packet var15 = var10001;
            PingSpoofModule var14 = this;
            if (var14.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var15, var16)
               && this.m$$MP6bpqfKOrFMGfS5cDftjUqgrOtNTliZqo0djYHqUraQQGaolZNBHSUN0VwZi9sq8emkq3Lgb4LMATuYfcXyKy2RsEjPalGgd) {
               long var10000 = System.currentTimeMillis();
               int var18 = 1039320251;
               PingSpoofModule var17 = this;
               long var29 = var10000 + var17.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf(var18);
               List var30 = this.m$$0N3dHfLx6VtsKstoGF1EzLCcWFNTNZ5DC3hSW5YHpaEIF43s1fsDNeKpmLdMH8T5yU6GNokcTXEmlqikQRHj15IbU3Amen7hC;
               MioType1552.MioType1555 var19 = var1;
               PingSpoofModule.MioType0399 var21 = new PingSpoofModule.MioType0399(
                  var19.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD(), var29
               );
               List var20 = var30;
               var20.add(var21);
               MioType1552.MioType1555 var22 = var1;
               var22.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            } else {
               MioType1552.MioType1555 var23 = var1;
               if (var23.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof MioContract1927 var26
                  )
                {
                  long var28 = var26.mio$startTime();
                  int var25 = 1039320251;
                  PingSpoofModule var24 = this;
                  var26.mio$startTime(var28 - var24.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf(var25));
               }
            }
         }
      }
   }

   public PingSpoofModule.MioEnum0400 m$$LVOovQXOCHgSTdgAc9dS6XcVJ4NOI9HPRg9ONi5Map135AxWY7UPHlHLOByEArtM29VWlJvKu9eVdjElrlel6M39q1bgKUjCX(int var1) {
      MioType0042 var2 = this.m$$E4rpjE05PmxQ7QY2jJ7EATtMj1RRgVuOWDBzyruyXH6UkmCn7maFhzqEOz7EyoxhRlBzGNaLdC2XrBA3xTyjqcNtx2T4zaZHA;
      return (PingSpoofModule.MioEnum0400)var2.getValue();
   }

   private void m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(boolean var1, int var2) {
      int var4 = ((2112291757 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var2) & 0xFF);
      PingSpoofModule var3 = this;
      if (var3.m$$hchrUoASlI6CKPEAdZaH6NywyOSLfcZV77P4SwmNVhlOkIByScdrZAGkvsKo2qQ64qCIEET2eW0Tt9gKBn27rUAszHQIBQOol(var4)) {
         this.m$$MP6bpqfKOrFMGfS5cDftjUqgrOtNTliZqo0djYHqUraQQGaolZNBHSUN0VwZi9sq8emkq3Lgb4LMATuYfcXyKy2RsEjPalGgd = false;
         if (var1) {
            List var10000 = this.m$$0N3dHfLx6VtsKstoGF1EzLCcWFNTNZ5DC3hSW5YHpaEIF43s1fsDNeKpmLdMH8T5yU6GNokcTXEmlqikQRHj15IbU3Amen7hC;
            Consumer<PingSpoofModule.MioType0399> lambdaLocal6 = PingSpoofModule.MioType0399::m$$ESY36lbARqX60S7YJK3Ree3wOznEzoWPUaFygC4aFJlktsPxoJhOQXHyKxW0htuigjvv6COW48zPPPjEQLpJccqrTQTgFjkyR;
            List var5 = var10000;
            var5.forEach(lambdaLocal6);
         } else {
            List var7 = this.m$$0N3dHfLx6VtsKstoGF1EzLCcWFNTNZ5DC3hSW5YHpaEIF43s1fsDNeKpmLdMH8T5yU6GNokcTXEmlqikQRHj15IbU3Amen7hC;
            Stream var14 = var7.stream();
            Predicate<PingSpoofModule.MioType0399> lambdaLocal9 = var0 -> System.currentTimeMillis()
               >= var0.m$$4m9CO10BNFc1QoQ7yhhpu68XU6uk7AYY0e0kwjwJMTT0CHHliX5lCwgrlloqkF5aL4fkJ6cZSzjIX1mrpET1VIKfLs8lCGTS2;
            Stream var8 = var14;
            var14 = var8.filter(lambdaLocal9);
            Consumer<PingSpoofModule.MioType0399> lambdaLocal11 = PingSpoofModule.MioType0399::m$$ESY36lbARqX60S7YJK3Ree3wOznEzoWPUaFygC4aFJlktsPxoJhOQXHyKxW0htuigjvv6COW48zPPPjEQLpJccqrTQTgFjkyR;
            Stream var10 = var14;
            var10.forEach(lambdaLocal11);
         }

         List var16 = this.m$$0N3dHfLx6VtsKstoGF1EzLCcWFNTNZ5DC3hSW5YHpaEIF43s1fsDNeKpmLdMH8T5yU6GNokcTXEmlqikQRHj15IbU3Amen7hC;
         Predicate<PingSpoofModule.MioType0399> lambdaLocal13 = PingSpoofModule.MioType0399::m$$vVnxxByaL24lAGBljJWozgtLZFrR3evY2ZCWhBm2BPlvSeDnneze9x9SfrRK1P94U7vjc0LoXDKGKOWIyKLHbXIbirPHhDw2u;
         List var12 = var16;
         var12.removeIf(lambdaLocal13);
         this.m$$MP6bpqfKOrFMGfS5cDftjUqgrOtNTliZqo0djYHqUraQQGaolZNBHSUN0VwZi9sq8emkq3Lgb4LMATuYfcXyKy2RsEjPalGgd = true;
      }
   }

   int m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf(int var1) {
      MioType0042 var2 = this.m$$qUEYvvSk1GYsV22b51ExbfA4Z3nVKwn1UoktPdcK3eZflRRl1xuqRo7Rau1kZRvQkyoQG4862QcnYcLrhOZkEyRHHtwm5gnbF;
      Integer var3 = (Integer)var2.getValue();
      int var10000 = var3;
      MioType0042 var4 = this.m$$NHOVd9fUWZg5QPOR9zpaZG1T1Iugx6TtMDhwFH0YhNz6y3CtCiAbrgpzk3ayEpt9DjDO7fN5gD4w1IpCvQ8M3DRduOkcxXQmM;
      Integer var5 = (Integer)var4.getValue();
      int var10002 = var5;
      int var6 = ((-1098851012 + (protectionSeed - var1) >>> 6 | -1098851012 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var9 = Integer.reverseBytes(var6) ^ protectionSeed;
      int var8 = var10002;
      byte var7 = 0;
      return var10000 + MioType1663.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var7, var8, var9);
   }

   private boolean m$$hchrUoASlI6CKPEAdZaH6NywyOSLfcZV77P4SwmNVhlOkIByScdrZAGkvsKo2qQ64qCIEET2eW0Tt9gKBn27rUAszHQIBQOol(int var1) {
      PingSpoofModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var3).isAlive()) {
            MinecraftClient var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            if (!var4.isInSingleplayer()
               && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age
                  > ((1007149264 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1))) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(Packet var1, int var2) {
      return var1 instanceof KeepAliveC2SPacket || var1 instanceof CommonPongC2SPacket || var1 instanceof ResourcePackSendS2CPacket;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u009b\u00ab\u0096]\u00a7B\u0090\u00031\u0090\u00ddB\u00fe\u00dd\u00f7/T?\u00a5\u00c2\u00f57\u0001\u00bf\u00ea\u0013\u0012\u0083;Q\u00a1",
         "\u00fa\u00a1k\u0017\u009d\u0019\u00e52X"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         8772753497439290845L,
         116062681176626583L,
         -4586790647078527045L,
         -6698552821778546309L,
         1862454867247861558L,
         -308244914159589964L,
         4410119148261411159L,
         -2581878285510719187L,
         6948740351292051092L,
         -7266329886701392943L,
         4653848176375031245L,
         4896180195996391566L,
         -5204213501373716079L,
         -8510302339908721374L,
         -5339658194964151440L,
         3905800860945272324L,
         7231394805359676823L,
         1531324284213403767L,
         5649296340020796888L,
         5895238062273994268L,
         2921302697921764852L,
         -1879233286569339339L,
         -4981232996884156938L,
         -2540603266601530706L,
         -3886345605008087596L,
         392076600049173767L,
         -6756755549662021333L,
         5800236398885228371L,
         4992909557899387819L,
         4214087939171840439L,
         -905908024370841134L,
         2172508136065317407L,
         3552289022983273658L,
         -5009136040450284063L,
         9166649431048824362L,
         -4925732751299414538L,
         -351462847706003166L,
         2547258715993925769L,
         6915353397016221462L,
         5569892253588698813L,
         -7638451137353245044L,
         4675495134273058956L,
         1887892894244446133L,
         5057023984658499526L,
         -9090826649433691135L,
         2502355240407467062L,
         73429109688729943L
      };
      g = var2;
      Integer[] var3 = new Integer[47];
      h = var3;
      Object[] var4 = new Object[]{
         "m\u001cR\n4@m\u001cEV8OwWEH8Zp&\u0011\u0010o",
         boolean.class,
         "^\\K\u0015\rC^\\\\I\u0001LD\u0017\\W\u0001YCf\f\nP",
         "\u0010n\u0007a.\"\u001eg@i)9Sf\r((\tKE\u001bz\u0017$29yk\f\u0018\u0007fJC4\u001b\u0019is<\u0002u\u001fM|?\u0016\u0019E[nm, \u0007baU\u0003\u00063zf9\u0003\u00063q\u001eh#zL9kY\u007f)1OFm=\u001a;BE57|\u0007~Ch\u0015\u00021qkZ3%0l\u001cV\u0003\u0019Dxzy\u0011",
         "?\u000bp\u0002'-1\u00027\n 6|\u0003zK~\u0015\u001c4*5}#\u0017\u0004g\u0018}{`\\6\u0004\u000288\u001e\n!\u0018-a+\u0016(\u00062 \t-!=++#\u0012\f'\u000f\b\u001e5\u001a\u0014,j\u0006n\u001cz*\u0016\u0002l>/\u0017&:\u0018[\u000f)\u001d\r:\u001f\bp\b=\u0006*\u0016\u0012\u001b6g)\u0007\t\u001dVh\b?:?\u00019&*",
         "E\u0013\u00055)\u0012N\u001c\u0014zH\u001cE\u0017\u0010 ",
         "K:?6C5U2%y./M7,4\u0019)N5:",
         "(\\<xY\u00016T&7;\u001d1I",
         "O\"\u001a4\u007fOA+]<xT\f*\u0010}ScU\u0002Q5]\u0016m*qjzgM#e?X\u0018\u0014\u0000P2oqPpC-#N@4\\\u000f_el!R\u001eTo`pA3Toz\u0003S3wsQ&`\u001eWwg0]a[is%_\u0018\\\u0017\u0010 \\\u000f yV\u0017~5qF\u0016\u0012\u0003\u0014ZEv~q\u0014W",
         void.class,
         "e7b:e@n8su\u0018U|\"q6",
         long.class,
         "\tP=$+\u001c\u0017X'kc\u001c\rR?,j\u0007Ma9 a\u0000\u0000P? ",
         "Sy[3\\~MqA|\u0001\u007fK}L?\\XMjH3\u001f",
         "Lg\u0003z\u0006(Ro\u00195N(He\u0001rG3\bE\u001au[(Kc\u0007",
         "1yk}\u0016b?p,u\u0011yrqa4:`(e1g\u001c{\r%<\"\u000bL;+\t^/\\*Y\u0000&G\u007f\u0015q'&\u001b<\u0015m\u0003~Fg\u0019Z\u0011j+l+S\u0003~<Z=]-i8Y$L3`LC/_4@Hw\u0012N4)<H\u000bX6Q\n}jS\u0002J\u0019@\u0018f\u0017z%>;j\bs\u0018",
         int.class,
         "\u000e\u0013\u0004hOZ\u0005\u001c\u0015'(X\u0010\u0017\u0015l\u0013",
         "\u0011snRp%\u001fz)Zw>R{d\u001bn{4S.PO-\u001aO\u0014}(#\u0004\u007f\u001a\\R\u001a\u0012Ayxqx;\u007f\tw!+,^\u000b\u0007u\u001c;u\tHu&\u0006{\u0016vV'\u000e.1\rzs.n,e\u007f\u0019\u0004w#q*\"K/\u0011]I\";G!ic<5N8v{\u001a7\\,EZ\b\n^rG~",
         "{m+&5Rudl.2I8e!o\u0019Pbqq<?KG1|y(|q?I\u0005\fl`M@}dO_eg}8\f_yC%eWSNQ1\b\\aGC%\u001fjwIm2\u001binXs;oseKt\u001bkGXZtr\u001fxALv\n)M GB\u0011:pRrW!\u0006\u000eq~H(;\u0019{,!9%RbLU\u0006&wFzP\u0005\n\u000f#YW<=koYa<\u0015jqja\u001f\u0016K\"lG\"\u001d\u007fN{mx\u0005MuoC,0I`Bm&-\bdFq~oH$|Uy\u000bMSxvy\u001bqejq&9[TDd\u001enpO=2./Xpq@\u0011",
         "MnN!UTMnY}Y[W%YcYNPT\b:\u0001\u000b",
         "xK||2\tvB;t5\u0012;Cv5\u0016Soh\u001aFk4Ba%w\u001f*{\u001bkx\u0014!Z\u001a\u0010H#3V\u0019<u\u0014Um\u001b\"v?\u0001,C\u0016Y\u0016\"}M\u0010`\u000bT]@!`!\u0000p{fyl,WY\u0005w3<&O\u001d#\u000f% M3R\u001e\u000bX[\u0016R\u0015_\u007f@\u001a}-/Df\u0004z\u001e",
         "Y\u001d\rK\t\u0017W\u0014JC\u000e\f\u001a\u0015\u0007\u0002Q5b\n\u0010C*\"S Wk6\u0012U@wd0NW\u0010a\u007f\u0012\u0000wOb\u001f%\u0002q\u001cuU\r\u0014A-vc\u0006\u001e\u0006Lf\u0016\u000e\tXI@U\fOELwjU:F5\u0014N\u0012/}IG_'\fx=sT\u0019?c4Qt\r\u001c\u0002\u001cNc\u000f\u0010p@[\u0011\t",
         "wLv28\u001dyE1:?\u00064D|{\"\u001dMH/:2J+A.\b\u0007Ety\f+$3X\u0019<&&>\"[+)=\u0017sai/8AVk\u000f=\u0018\u001c+\u0010>l`8sZ\b\u001e\u0006\u001eIP\u0002,! tK\u00158<\u0013C\u0018kg\tE,g\u001en\tCCX\r\u0013+\u0000rd-+$&.Kj9i",
         "\u0007jw-R\u000b\u0007j`q^\u0004\u001d!`o^\u0011\u001aP50\bV",
         "9\nqw0Di\u001d4\u000f2\u0013{\u0014hc\u0000C7L2\u000f/@;Evf.\u0001yt",
         "\u0010a\u00171RzK;I4+x\u001d&x7Od\u0016ZL$A&J(X,O#{",
         "|g\u007f<\u0007t-rwx:/>t4+\\8\u001fo++\u007f%'j/=:{=17{\u0005&<opF",
         "\bhww\u0006@E4u6aFX5m8\f}[P:\"\u0013]\t*h)\u001d@5(4zPE\\)u8a",
         "B\"IyV5\u00129W(1>\u0002wXz|4g#q9M\u0018b\u0004}\u0018k2h+u\rk\u0002A\u0000u\u001cr:n\u0006T)\u000fdOkB6\u007f`\u00162w;\f5N<s#i0^\u0011p$_6W)Q-L;G\u0002M|q\u0006\u00142k\u0000t\tE)p\"s4I>CzSjs\u0006N#x\u001b|\u0010~FIe\u0012jK/H$P[",
         "XaU<\u007f>\u0015=W}\u0018+\t5(6z~\u001dh\u0015`y%\u0001YP3$s\u001c0QrfB",
         "gDE7yz*\u001dKeG;*FRj='=AKg+\u0004:[E\nzx&\u0011^v7$$P97\u007f=jGEz#?+ ",
         "W\u0007rh\u001bdY\u0010\u007f$p:\u0012RlZ\u000f\u000ft\u0012NqL0z8^P-5\u000fFT_,8C\u00052gO\u0018Z\u001duD\u000b4qCIQO4T\u0005CYM\u000e\u00065s\\;a\u0001\u000ewd2\u0004w\u001bPJM<a$6N\u0019%@\u0000tt)\u0012\u000e\u00013{\u000feEA6I*\u0004]No*6d\u0006\f`\u0015\u001a%TA?g\u000e-ZD\u000e\u007f\n5\u0001O|k\u0002;\u0004~",
         "/\be{gin\u001e2'_\u0001V\fZ\u0015>8}\u00176\u001ebjl4T\u0000`\nK\u0013o?:k/4l6.kK41$\u0016\bc*[y \n[9b/\"7PJax\u0011>\\\u0013D>\u0013)K\u001bV\u0018\u0007(M$:\u000e\u001b6RKi>-=.7l\u0019\u000f\u0015|MZ\u001f\u001f8X3{}\u001f#r8KD`--\r6{=,sJ\u000b.%9-Ey:-7(t",
         "7d>\u001bR7z8<Z5 n1*P5uq5.\u0017Y9wa/*",
         "p+X!u\u0004#!\u0002c\u0010\u001b1|>X-,M4\u0014E, {\u0000\u0007L \u0004,54t,#t\u0002\tx\\$G \td\\\u0018_\n!a~\u0005\"=\tXi\u0010y\u0001[fv%#\u0000\u0005@J\u0004rl;aB0s0(#HCqn/|- M\u001a\u001cqp5[=\u001cQj:F7&PyNw\u0000\u0004\u001ez\u0004woUln\fyjdf.B,)\rgo\u0000\u001d",
         "k=C$Equ9[5?r(s\u007f?a,m?^z\u0006*k8V%pV~<s7msX\u001dP\u000bat\\5P\u0019\u000eov.S\u0017e.<!p8\u000f-m\u001bX\u0005f|<b\b(xS]\u001c[\u0003CNm\u0005x9\u000eOOgS\u0000EPg<N-YZ\\5y}GYv:h#^.v\u000e~GRv~6C\u007fR|`12",
         ",WnD\u007fK\"@c\b\u0014\u0015i\u0002VgS\u0017;wB~_0*uNU{9.\u001f~b* .pP\u0005R7\u0004\u001fRaN\u001ftiTX)5,V+\u0002)95qC\u0006I(\u0005JR}S:4c[Ch5\u007f\u001fLfp2;mo\by.)L_]n\u0014(J,|/A<\u0017xVW-'eB9~\n/\u0011#Kj\u0002!\u0014\u0012Um\u000bzI|\u0005v\u0015+.",
         "6md^bT8zi\u0012\t\ns8ujK2\u000e)Zdq\u000b\u0016zIq5\u000e?vg\u001bM!8/(a4\"\re&IW4\u000eV~SP^5ig\u001bJ,2/'B3\u0015aXDOt&\rOg\u0018W\u0006\u0006uX@47\"qUaV>;kJMv\u0015boT\u0012WW\u0000Nj\u007fo7\u0015F(#qQc%aJp\u0010!\u0014rYcPnffQmU_*cJdR3fe\u001eeo",
         "\u0013F<Uq\r\u0015\u0001k\u0002O\bE\u0005\fR+\u001aEyiYs\u001f\u0019D?Z(\u0003(",
         ",QsGa\u0018w\u000b-B\u0018\u0001*\u0014/Rc\u0016\r\u001b>Ec{-\u0010(\u0017)\t9\u0018&\u0012\u0018\u0011=\u0000}\u0019j\u00055\u000ex(",
         "P\r7\u0003&_Y\u000b\"\u001d\u0018\u0003\u0004\u000f'\u0000t1PN{]\u0018\u001eWOv\u001eq\u001f\u0016\rG",
         "lZ\u0002;\u0012^3\u0003Zj)_:\u001c/iBQ]W\u0018}\u0010O#\u001a\u001f~H1c\u001d\u000bm\u0014]/\u001b_l)",
         "\t\u007fzHkn\u0007hw\u0004\u00000L*w\\B/8>FpQ\n'`YDR\n\u0006Avu1%2hWQP/QoKx\\9ZoXO:e\r|\u007f\u000eK\u001c kCsf7?oXE\\5\u001f~or=o\u0000WI{_\u00142K8rZ-'>AEG'_^:rq\t^h]G?h\tyY5m4\u001aow\rm>\u0004h\u0006_z?_7tKr1Z\u0006~\u000b<d\u0019o\u007fJ~U",
         "\u000f*Y\u00145\u0018\u0005:\u001eMDC\u0019jc)4J\u000f\bS\rxVH9x1\u000eTN\t\u007f\u0011\u001ceW\u0003x?tw^~\u00114*Bsv\u0011\u0014\u000fYv<A&(~r\u001e|>'b\u000e\"\u001c\t\u001e\u0019O\u000fC3?`O\u007f\u007f04OU\u0003]Ltmr\u0007dL\rwg{\u001f$?eQ{H\u001f\u000eHj~et<\u0018\twX\u001d=YKF",
         "GS\u0017v\u001dE\n\u000f\u00157zB\u0006\u0011\u0007.\u001f9KW\n|AV\u0014\u000eR-z",
         "I1W\u0000k^\u0004mUA\fL\u0013sgXgBt8PL5\\\nuWOm\"JrC\\1N\u0006t\u0017]\f",
         "#8 \fRV*s9\u001fmVa%\u001bJQI\u0013u\u0017)RavB'\u001e\u0015U\u0017Rf(2p\u0013Dd.*o\u00000\u00045\bM t\u0012(\ny1[\u0011\u0019\u001dr\u001d3c Vu\u0007b5\u001e\u0007orU<>Wisp\u0018A+}\u0017t\".7i0g\u00121\u0010\t+9\u001b\u0000\f\u000e3x\u001aL\u001dm\u001fw\u0019pSH$dc\u001c\u001fNpe^",
         "\u0004,\u0004\u001c2.E:S@\nrB57^URDl2iVMz9\rndHh-\u0004ZVXe\f\u000b\u007fxMP\u00170{IL\u0000\u001f\u000f\u0012fwt:\u0013}ht\u00067QbUK\u0001\u0017UiWw]h\u0001edDb<V{7os.\u0014Q3(w;.nn[C-5Qf~x\u000b$npnB4\u0018#1v\u0005([\u001egu^4j\u001dq}Tm\u0006Qw)UP",
         "\u0018\u0014n\"2n\u0016\u0003cnY0]Ar49/,\n[\u0004=\u0014O&Q\u0007\u0014\u001c\u001d?{\u001fg\u0013\u0000\u0012c\u0018\u0002\u0011\u001f\u0006@\u0001fj)QI <\u0013/\rv\u0018:\u0014;\u001cI45/#$]<'.2\n(&\u0000kM\u0014Y\u001e\u0014\u0018-W\u007f\u0000a\t\r\\}\u001c\u00133KRh\u0002\u0010.\u0003-K\u001e\u0013\f6\nv_3/\u001bR#-''\u0015W\u0012'gi@\u0014{&&+q",
         "/sf\nP\u001ep*>[k\u001f\u007f+z\\\u0011q.+tPW\u000b| zMk@\"/=\n\u0004\u001f{wl1",
         "p\u000e>j\t yL\u007fpv r\u000eap\u001a\u0012$L0)NEu\bk(G7a\u0000e-v",
         "eT\u001avd{`\b\fk\u000fw%D,wDpL5?HoOj5\u001citU74ESlwh2\u0005tH`06,[?\\I\u0016(slxH8.u0{D,\u0019\\@/DRN{i[m\u0019\u0013lj\\F/M'dLm\u000f\u0004.3B`\u00131/^SE7'PPbVU,S5UT\tE\u0017ehcWDeq`mRu}ux6Y\u0007i}v3h\u001fme-8\u001a\u000bek(\t\u0002\u000f}0#{\u0016\u0007s5\u0012"
      };
      i = var4;
      String[] var5 = new String[53];
      var5[1] = "java/lang/Boolean";
      var5[9] = "java/lang/Void";
      var5[11] = "java/lang/Long";
      var5[16] = "java/lang/Integer";
      j = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "PingSpoof";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Fakes your latency server-side.";
   }

   public enum MioEnum0400 implements MioContract1193 {
      LATENCY("Latency"),
      FULL("Full");

      private final String m$$6gHtaTnfGoY8mw7VZ7CHuo4h5vZg0DA5cbwVabte4bhxShKEpdSGwPV8jSugJCAUU8ZtzBEhyw3mNGPZi8NSvIAnwRUUnNoy3;

      MioEnum0400(String var3) {
         this.m$$6gHtaTnfGoY8mw7VZ7CHuo4h5vZg0DA5cbwVabte4bhxShKEpdSGwPV8jSugJCAUU8ZtzBEhyw3mNGPZi8NSvIAnwRUUnNoy3 = var3;
      }

      @Override
      public String getName() {
         return this.m$$6gHtaTnfGoY8mw7VZ7CHuo4h5vZg0DA5cbwVabte4bhxShKEpdSGwPV8jSugJCAUU8ZtzBEhyw3mNGPZi8NSvIAnwRUUnNoy3;
      }

      public boolean m$$zFlyARgPHeqzMlpbPVNud3Bh7vx98XGpysPP9LM7m8U9KeZulMfwExzaXv5Q8aGvv3KRrXF3Q3IAUj5vyzBL4YmRCZL7d5w6d() {
         return this == LATENCY;
      }

      public boolean m$$b4EgApKwtKDWGVRaNxOCRQgSORKiHUng67i8xxF30aMu5fhoImPcxBJjfeqzkcuhaQw2HU2aQNMZczJlJgomy4j9UUtmAHZCD() {
         return this == FULL;
      }

      // $VF: synthetic method
      private static PingSpoofModule.MioEnum0400[] m$$Gzkq9B8sUDGw5Fyh4yFmbP4rDn0D4iNXFyKUfHMBBTuxpRIhjVpWNcoLtkJSoNZyKCDiN2cw43gmYIuW5vY5M98O87kZvUN0J() {
         return new PingSpoofModule.MioEnum0400[]{LATENCY, FULL};
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   private static class MioType0399 {
      private final Packet m$$nXuqaB0LRdZPzy3RBjV6Ee4jHoK3JqiE9q92j1ceWDPOi0eA0nu3NdesynFKoiLEaoepVmDfKN8rpntEFKy2roEx0sQg2H7or;
      private final long m$$4m9CO10BNFc1QoQ7yhhpu68XU6uk7AYY0e0kwjwJMTT0CHHliX5lCwgrlloqkF5aL4fkJ6cZSzjIX1mrpET1VIKfLs8lCGTS2;
      private boolean m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx;

      private MioType0399(Packet var1, long var2) {
         this.m$$nXuqaB0LRdZPzy3RBjV6Ee4jHoK3JqiE9q92j1ceWDPOi0eA0nu3NdesynFKoiLEaoepVmDfKN8rpntEFKy2roEx0sQg2H7or = var1;
         this.m$$4m9CO10BNFc1QoQ7yhhpu68XU6uk7AYY0e0kwjwJMTT0CHHliX5lCwgrlloqkF5aL4fkJ6cZSzjIX1mrpET1VIKfLs8lCGTS2 = var2;
      }

      public void m$$ESY36lbARqX60S7YJK3Ree3wOznEzoWPUaFygC4aFJlktsPxoJhOQXHyKxW0htuigjvv6COW48zPPPjEQLpJccqrTQTgFjkyR() {
         Packet var1 = this.m$$nXuqaB0LRdZPzy3RBjV6Ee4jHoK3JqiE9q92j1ceWDPOi0eA0nu3NdesynFKoiLEaoepVmDfKN8rpntEFKy2roEx0sQg2H7or;
         MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1);
         this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx = true;
      }

      public boolean m$$vVnxxByaL24lAGBljJWozgtLZFrR3evY2ZCWhBm2BPlvSeDnneze9x9SfrRK1P94U7vjc0LoXDKGKOWIyKLHbXIbirPHhDw2u() {
         return this.m$$FnHG9p80pZTwwyCNdI153nVhLdQK25wAgTGrgbJkyQodVUkFRResIYSJMN9k8aP8IT9Pq24D5fV4nMYWzOgtqXw0RMg4iJoRx;
      }
   }
}
