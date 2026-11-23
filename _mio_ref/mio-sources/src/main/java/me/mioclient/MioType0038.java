package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1875;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.thread.ThreadExecutor;

public final class MioType0038 implements MioContract1416 {
   private static AntiCheatModule m$$GWAxwEZ2QqqXoYYlOpMGuZjEutpuWbJ4LMZpYrI8jZjpqtLdXBKZFgZ2xlTsyTNcxrVDO2TatSQofPVkcXX0sOwS5Zbsu9gFk;
   private static SwingModule m$$ati8aOTwqE93yeSDdVqydRwGlyKA5ccQOSwSc7eiS762H1RlQWN4J30VqqPn1WRu9fazkAUqgo06vFGT2VKUAL71OYkU5tWE9;
   private final List m$$hmgewvyzQsdDsc1iEfuPSgNtwIlpNXIA4REzlp8eBNlR5oiK9WtZLu3hqrKM43YW86vDBL1ZmriipDAGLDiikEILbFdY1hOMi;
   private static int protectionSeed = 957266242;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0038() {
      ArrayList var1 = new ArrayList(10);
      this.m$$hmgewvyzQsdDsc1iEfuPSgNtwIlpNXIA4REzlp8eBNlR5oiK9WtZLu3hqrKM43YW86vDBL1ZmriipDAGLDiikEILbFdY1hOMi = Collections.synchronizedList(var1);
      MioType0038 var3 = this;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      List var10000 = this.m$$hmgewvyzQsdDsc1iEfuPSgNtwIlpNXIA4REzlp8eBNlR5oiK9WtZLu3hqrKM43YW86vDBL1ZmriipDAGLDiikEILbFdY1hOMi;
      Predicate<MioType0038.MioType0039> lambdaLocal3 = var0 -> {
         MioType0038.MioType0039 var1x = var0;
         return var1x.b() <= System.currentTimeMillis();
      };
      List var2 = var10000;
      var2.removeIf(lambdaLocal3);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof EntitySpawnS2CPacket var2) {
         EntitySpawnS2CPacket var5 = var2;
         if (var5.getEntityType() == EntityType.END_CRYSTAL) {
            EntitySpawnS2CPacket var6 = var2;
            EntityType var10000 = var6.getEntityType();
            EntitySpawnS2CPacket var7 = var2;
            double var10001 = var7.getX();
            EntitySpawnS2CPacket var8 = var2;
            double var10002 = var8.getY();
            EntitySpawnS2CPacket var9 = var2;
            double var15 = var9.getZ();
            double var13 = var10002;
            double var11 = var10001;
            EntityType var10 = var10000;
            Box var23 = var10.getSpawnBox(var11, var13, var15);
            double var18 = -MioType0725.m$$xKPTRfnvQ8e4cz8ltPsNjeMSRqX6qYDZAym2ckjvL1SuMNERu9ZP8Q9kJlUWkVk0WDxEd58tlgc3NilDUuOsy2cFNjylvGtAb;
            Box var17 = var23;
            Box var22 = var17.expand(var18);
            MinecraftClient var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Runnable var21 = () -> {
               List var10000x = this.m$$hmgewvyzQsdDsc1iEfuPSgNtwIlpNXIA4REzlp8eBNlR5oiK9WtZLu3hqrKM43YW86vDBL1ZmriipDAGLDiikEILbFdY1hOMi;
               Predicate<MioType0038.MioType0039> lambdaLocal3 = var1xx -> {
                  MioType0038.MioType0039 var2xx = var1xx;
                  Box var4x = new Box(var2xx.a());
                  Box var3x = var22;
                  return var3x.intersects(var4x);
               };
               List var2x = var10000x;
               var2x.removeIf(lambdaLocal3);
            };
            MinecraftClient var20 = var24;
            ((ThreadExecutor)var20).execute(var21);
         }
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Hand var1, MioEnum0366 var2) {
      boolean var6 = false;
      MioEnum0366 var5 = var2;
      Hand var4 = var1;
      MioType0038 var3 = this;
      var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5, var6);
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Hand var1, MioEnum0366 var2) {
      boolean var6 = true;
      MioEnum0366 var5 = var2;
      Hand var4 = var1;
      MioType0038 var3 = this;
      var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5, var6);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Hand var1, MioEnum0366 var2, boolean var3) {
      AntiCheatModule var5 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
      MioEnum0366 var4 = var2;
      if (!var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5)) {
         if (!var3) {
            int var8 = 1042002874;
            Hand var7 = var1;
            MioType0038 var6 = this;
            var6.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var7, var8);
         }
      } else {
         if (var3) {
            int var10 = 181270167;
            Hand var9 = var1;
            MioType1000.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9, var10);
         } else {
            Hand var12 = var1;
            ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var11.swingHand(var12);
         }
      }
   }

   public void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Hand var1) {
      int var4 = 1042002874;
      Hand var3 = var1;
      MioType0038 var2 = this;
      var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3, var4);
   }

   public boolean m$$n1K1lh4Xm332fcDHol835LP0dc7VV9Fi9sEi07Yjp77XknPB8SoD4Mo0wwgTklDdjSV737IoBCnkWfaR3s0e9yDo4l1b65G2e(int var1) {
      AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
      int var2 = ((-1289722405 + (protectionSeed - var1) >>> 6 | -1289722405 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var4 = Integer.reverseBytes(var2) ^ protectionSeed;
      AntiCheatModule var3 = var10000;
      if (!var3.m$$7sYgLZcQcnO9ic3IcZYOonk2RaMtM3K6RI0HHPFIGkZs1ETHShEYCcEVJ7qs9HixBpDmvnZLKyr9mNWFGdaCJ5VbH8YrnfV9J(var4)) {
         return false;
      }

      List var5 = this.m$$hmgewvyzQsdDsc1iEfuPSgNtwIlpNXIA4REzlp8eBNlR5oiK9WtZLu3hqrKM43YW86vDBL1ZmriipDAGLDiikEILbFdY1hOMi;
      int var7 = var5.size();
      int var6 = ((-331395021 + (protectionSeed - var1) >>> 6 | -331395021 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      return var7 >= (Integer.reverseBytes(var6) ^ protectionSeed);
   }

   public boolean m$$0WNZtZ3aEj9w3922hkLzjpTNVo3EHGHprgsNsiyMLciMZpkuZn8h0s4hDl2QaUtTF4AkOcdpF2ZSXEXPIX9FIKO86gqxmogId(BlockPos var1) {
      int var4 = -1623638057;
      MioType0038 var3 = this;
      boolean var2 = var3.m$$WfsSXOLVkWOpAHwqIlnnlMZ6YT7r5tuTlWM2SgSLjtSlkkSEmT4iJDupU30J4z1lnWwejvS5Z0Fl48kdwMV83VdCiws0zaaIn(var4);
      if (var2) {
         List var10000 = this.m$$hmgewvyzQsdDsc1iEfuPSgNtwIlpNXIA4REzlp8eBNlR5oiK9WtZLu3hqrKM43YW86vDBL1ZmriipDAGLDiikEILbFdY1hOMi;
         MioType0038.MioType0039 var6 = new MioType0038.MioType0039(var1, System.currentTimeMillis() + 300L);
         List var5 = var10000;
         var5.add(var6);
         MioType0280 var9 = MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
         MioType0577 var8 = new MioType0577(var1);
         MioType0280 var7 = var9;
         var7.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var8);
      }

      return var2;
   }

   private boolean m$$WfsSXOLVkWOpAHwqIlnnlMZ6YT7r5tuTlWM2SgSLjtSlkkSEmT4iJDupU30J4z1lnWwejvS5Z0Fl48kdwMV83VdCiws0zaaIn(int var1) {
      AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
      int var2 = ((-629846343 + (protectionSeed - var1) >>> 6 | -629846343 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var4 = Integer.reverseBytes(var2) ^ protectionSeed;
      AntiCheatModule var3 = var10000;
      if (!var3.m$$7sYgLZcQcnO9ic3IcZYOonk2RaMtM3K6RI0HHPFIGkZs1ETHShEYCcEVJ7qs9HixBpDmvnZLKyr9mNWFGdaCJ5VbH8YrnfV9J(var4)) {
         return true;
      }

      int var6 = ((-1731208344 + (protectionSeed ^ var1) ^ 35) >>> 10 | (-1731208344 + (protectionSeed ^ var1) ^ 35) << 22) - (var1 << 16) ^ 1825;
      MioType0038 var5 = this;
      return !var5.m$$n1K1lh4Xm332fcDHol835LP0dc7VV9Fi9sEi07Yjp77XknPB8SoD4Mo0wwgTklDdjSV737IoBCnkWfaR3s0e9yDo4l1b65G2e(var6);
   }

   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Hand var1, int var2) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.handSwinging) {
         int var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.handSwingTicks;
         int var10001 = ((MioContract1875)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player)
            .getSwingDuration();
         int var3 = 1987014791;
         int var10002 = (Integer.reverseBytes(var3) ^ var2 - 37) + 43 << 16;
         int var4 = 1987014791;
         int var5 = (var10002 | (Integer.reverseBytes(var4) ^ var2 - 37) + 43 >>> 16) ^ 957266283;
         if (var10000 < var10001 / (Integer.reverse(var5) - 37)
            && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.handSwingTicks >= 0) {
            return;
         }
      }

      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.handSwingTicks = -1;
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.handSwinging = true;
      SwingModule var6 = (SwingModule)NativeBridge.module(SwingModule.class);
      if (var6.isToggled()) {
         MioType0042 var7 = ((SwingModule)NativeBridge.module(SwingModule.class)).m$$AzULV9isOtuVJyZvJWI6a7WY4Ij3GYKjVO5jYH7yp9hmbLD5ibqlXqNq2TtW2kRWbWEe2qdoFz9QaneyKM74GDRVIeDPRJFhY;
         SwingModule.MioEnum1789 var8 = (SwingModule.MioEnum1789)var7.getValue();
         if (var8.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k() != null) {
            ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            MioType0042 var9 = ((SwingModule)NativeBridge.module(SwingModule.class)).m$$AzULV9isOtuVJyZvJWI6a7WY4Ij3GYKjVO5jYH7yp9hmbLD5ibqlXqNq2TtW2kRWbWEe2qdoFz9QaneyKM74GDRVIeDPRJFhY;
            SwingModule.MioEnum1789 var10 = (SwingModule.MioEnum1789)var9.getValue();
            var11.preferredHand = var10.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
            return;
         }
      }

      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.preferredHand = var1;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         7770394967994437289L,
         5037745026255206274L,
         3395856952215937639L,
         -268530897930756432L,
         -3199481576026095127L,
         -4720529523417885825L,
         -6310375368266259370L,
         6426631166018309111L,
         3181509482556315335L,
         630855407272015705L,
         -3555456545138985274L,
         -2857987948211979090L,
         2758902257322805162L,
         -5665836231729703014L,
         -752173327645316162L,
         7321123006585350075L,
         1141875045643199462L,
         7717348044468583070L,
         -1428268116240101943L,
         -275744896495897616L,
         106650701131075230L,
         1041578813176981084L,
         -4164336329262731630L,
         -2023550351856577417L,
         -373872804289365491L,
         -8043444973233960653L,
         -4552362960919951960L,
         9195486122815921949L,
         126264428383829030L,
         -869499995293151434L,
         156077247148010074L,
         2920140492458598544L,
         4030302754155558004L,
         -6730082523555628235L,
         -1846104837132202523L,
         1613155304265391247L,
         -2430321080271067643L
      };
      c = var0;
      Integer[] var1 = new Integer[37];
      d = var1;
      long[] var2 = new long[]{
         3758434368807477355L, 6307822975653037319L, 7200922559497488950L, 6972527245960149366L, 4165018899814084781L, 4703589008992851304L
      };
      e = var2;
      Long[] var3 = new Long[6];
      f = var3;
      Object[] var4 = new Object[]{
         ":\u000e\u0013\u001e\u0014\u007f4\u0007T\u0016\u0013dy\u0006\u0019W'H\u001f8h\u0000\u000f%\u001b'OE'|\u00069SD(T\r*K@\u000bx\r\u0012|\u0000MW\u001d_y\n:s1\u001cz\n\u0019@\"'\u0005),J\r%\u00055NFo\"m@NR-\u001d\u0004\u0018>H\u0010?l\u0010OJ%%e\u001a\u001e`.1z\u0017\u0019g\u001a\u001b\\\u0002\u0017`\u0019-Q\u001e$",
         ".R\u000f\u0015x3.R\u0018It<4\u0019\u0018Wt)3hJ\t#b",
         int.class,
         void.class,
         "L[>\u001a\u000e'BRy\u0012\t<\u000fS4SW\u0006fqw\u001f\u0017\u0018kqC\" \u0003oKG\u001e \u0018owiF+)nM`\u0000&\u001c`nw<!\u000eDTh\u0003\r;nRW2\u000b\u0010N\u000fj\u0019S2E\\G\u0010\u000b\nt\fG\u001c/\u001eCd[.\u001d;wZY>\u000b-oyI>\f\r\u0012y\"G,}\u0011\u007f{1U",
         "J3a7~5J3vkr:Pxvur/W\t\"-%",
         "!#2K){/*uC.`b+8\u0002\u0004'\u00011K\u0011-n\u0014,l\u001fvEuvNv)w\rsU\u0011\u0001c\"qp\u0010\u0014S5\bpo*c|/+v)z\u001f\u0017q\u0017v'y\t-\u0014uQ|?}g\fS\"\u0007y`\u000eF\u001c/+O\u0015X!5[g\u0014#{2MA\u000bM\u007f2Y`7z.>EIq",
         "8\u0012\u007fBa$6\u001b8Jf?{\u001au\u000b\\s!0\u0000`d%d>cLR9\u00026&Ir,'\u001ciFG\u0000c h[@\u001f\f\u0006\u0018Z[\u0004\"0\u001f|R\u0019>6heP'\u0012\r\u001d{[)l\u0000>\u001dl2-%2V;=\u000669\\Ms;\u0011)iM:7\u001c\u0007Md{\u0006;bIX%\u0004\u0006:v\\",
         boolean.class,
         "hN\\8\u0018\u0003fG\u001b0\u001f\u0018+FVq\u000b\u0018iF\u0011\f\u0007\\H\u007f*\u0007\u0000\u0018gY#g)\nkn=\u001b\u0015\u0002Wx4\u0002\u0014#qlK\"\u0019\u0014tL@!\u0006Y6\u0019\u0006=@Zc\u0019\u0000b\u0004\u000f=Z:=&\u001emz0'\u0004!wg\n\u0000'\u0002mL\u000b\u0018 T_q!\u0012\u001a\u0015CH\"\u0019C TI*'\tHh\u000fV\u000195fqG;%\u0002lC\u00194\u0019\u0005pm+\u0004\u001c(w\u007f\u0014a\u0014\u00197o1\u0004\u0005(k[\u0013%\u0006-FL?$B\u0005q^(e\u0004]rH(l&\u0001Hh+\u001fA?q\u001c\u0007<&\u000e`d!, 4Ty\u001f\u001b\u0012\u0007_X?: \u0018VM\u0004&F[Ki\u001b\u0018",
         "FUe\u0006YzH\\\"\u000e^a\u0005]oOqE\u0018\u0001\t-Xwy\b\u0005.\u0000vEg2\u0003^&^\t?'gvg\\)9Ty\u001eX\u0000]J[E\\/\u0013\u0004Ah_)\u0019\u0005#`_3\u000f^~c}\u00059^`\u0013\u0005:\fz H{|;\u0005%Zc|!se\u0013q$*bfsD&(U!\u001c\\s=h",
         "\u0016\u0012\u0017\u0013F~\u001d\u001d\u0006\\!|\b\u0016\u0006\u0017\u001a",
         ",j\u007fX\u0006j\"c8P\u0001qobu\u0011_R\u000fU%o\\d\u0004ehB\\<s=9^#\u007f+\u007f\u0005{9jrJ\u0019r'u3h\"{\u001cl8B\u001dV\u0006H\u001b\u007f:@5kygaF[m\u0005ccd\u000eP5[\u0017\u0001.n\u000el5E)7\u001b\\\tp7U\bWhs&N\u000e7gR\u001e},`6|\u000b",
         "a2qW\u0000xj=`\u0018ava6dB",
         "/Oj8\u0019M1Gpw{Q6Z",
         "(\u001c+\u0005\u001aq#\u0013:Jgd1\t8\t",
         long.class,
         "2,\u000bsNa<%L{Izq$\u0001:\u001et\u0011|\u0013No\u007f\u0014;Tuo==\u0019\u0014S\u007f{\u001e(k[\u0012E)3mjfim\u0019rf\u00116j3gmey\u001b*\u007fdh@1>\u007fKse-\u0002D)D^*=BQh}>\u0001o'BZm\u0001o{vT\f{Wk\u00108\u0016\r\u0011GdW\f\u001e|o`",
         "\u001fe}P\rQ\u0001mg\u001f`K\u0019hnRWM\u001ajx",
         "\u0015X\n<\u0013J\u000bP\u0010s[J\u0011Z\b4RQQi\u000e8YV\u001cX\b8",
         "`_\"^e\u007f`_5\u0002ipz\u00145\u001cie}edC0",
         "[i\u001576tU`R?1o\u0018a\u001f~oUqC\\2/K|Ch\u000f\u0018Pxyl3\u0018KxEBk\u0013zy\u007fK-\u001eOw\\\\\u0011\u0019]SfC.5hy`|\u001f3CY=A4kaRnl=3Yc>l1\u0017MTVp\u0003%h`hr\u00133~xKb\u00134^\u0005K\tj\u0014.\u0006MP\u001cm?[(\u001f\u000e\u0017BUV\u000e4\u000bu_dP;7rCJb\u000b2_DX]n:n\u0004Hx\u000b+_X|Z*(Zukv+lrByaj**Aoac\bv{Ob\u0010oHB;N3\bySCh#\u000eCg^V\u0014<pl\u007fv5\u000eoejM)h,xNR\u0017",
         "z e\u0004\u001d\u0000z rX\u0011\u000f`krF\u0011\u001ag\u001a#\u0019CQ",
         "\u001b\u0018?bLz\u0015\u0011xjKaX\u00105+`V\u00018tcn#9\u0010T<IR\u0019\u0019@ik-@:ud\\D\u0004Jf{\u0010{\u0014\u000eyYlP8\u001bwHgZ4JdegZ.9veDF\u0005\u001cEHdB3\nx7h\\'\u001fzNo\"D\u001ayY\u0013L\u0002-[cBsB(&Bip\"DTBd",
         "@J4\u007f}\u001b@J##q\u0014Z\u0001#=q\u0001]ps` ",
         "Q1tci\u001bZ>e,\u0015\u0002U>c`+\u0012",
         "\u001f@e3v\u0003\u001f@roz\f\u0005\u000brqz\u0019\u0002z /\"S",
         double.class,
         "\u0005tyJ'c\u0005tn\u0016+l\u001f?n\b+y\u0018N?Rz>",
         "E+IQ:JK\"\u000eY=Q\u0006#C\u0018 J\u007f/\u0010Y0\u001d\u0019&\u0011k\u0005\u0012F\u001e3H&dj~\u0003E$i\u0010<\u0014J?@A\u0006VL:\u0016d\f0^\u001aK\u0019w\u0001\u000fboA=7}\u0004I{7=O#wF,*[>Dq\u007fT\u0004\u000b\u0012\u001e\u0000!\r\u000b\u0014q?2p)W@\u0003\u0012H&q\u001c,UZk",
         "\fl\r{\u00050\fl\u001a'\t?\u0016'\u001a9\t*\u0011VK`Qo",
         "; \u0003&AF7jR4*\u0018*<\u0001&{\u0012BBU\u0004A\u001bA!_6\u0011<mBo\u001aM\u001be*d4o\u0001C+}cp<>P~\u0005d<Isl&\u00130ZPe=g,M{s\u0003hB\u007fk\u000f\u001dK\rLhr8T\u001bTT},PLcVa\u0013e\u0011o[|`t\u0017F o'L\u0013X!|]\u0013\u0000c{\u0001<J\u0002:`>`Q\u001b9|^,\u0012\u001d{\u0010",
         "(UA1\u0000\u0012<W\bt}\u0005<MK#\u001b\u0012\u001dVT#8\u000f%SP5}\u0004|KX<\u0007\b~ZJN",
         ")/8x I \"poG\u000b- g}*0.El\u007f-\u0001=)`x%\u0015@x{ex\u001d 48c:q",
         "%f)\u001ev](d'$,@`dp}\tP\b/-B$\u001d}m }&06v\u0012c8\u0000\u000eR\u000e[\n'\u0014V\fK\u0014\u001d|L\fb\t 4vtu\rT\u0016+\u0014U\u0013\r0Y\u001fMs=5Q\u0016\u0015\u000b0w$)\u001c(\t0(3^,VvX)c#0=%+m\u00151uv6Iu \u0003oM\u001d#\u000b (,\u001c7R7\u0014tY,\u0007su-[u\u001cL.5H.\u001d&iwD9l",
         "B\u000e\u0004\u0000\u0003\u0015K\u0003L\u0017dVJ\u0016Q{]PN\u000f\u0003\u001a\u0004R\u0017\u0014<",
         "hJR\u0013=OaG\u001a\u0004Z\u001emLjY?\u001c\u007fO\u000eUe\t` W\u0013<Hm@\u001bP:\n\u0001",
         "\u0013p9`\"%Nuow\u001d+\u00019\u000e5@6d\u007fo4Q3Ws\u000fDD-N~\u0018po*U[2I~7wY>od2@S\u00119s+Rk/h-\bWq%PMuKrd2&\u0011Dn5xs\u0000\u0011O5bf\u007fji&1\"+\u0015-\u0006xF\u0005k\u007f\u0010W'*Om2D_1\u001c,=\t$$Jybh%0\u0013n^",
         "\t\u0005'`p9INq*\u00142Mh{}{7[X\u001c/o5\tX|c,3K4",
         "\u0015\"e6z\u001f\u0003/un\u0018^\u000f8pmbB\u0018?i`ta\u001f%g\rqOF%|5xB\u000e2\u001bdr\u001d\u00059#m\u007fU\u0012^",
         "\u001c3\u0005\u00134CK(U\u0004S|7*?$2E\u001c1S/n\u0017\r\u001211lw*5\n\u000e6\u0016N\u0012\t\u0007\"\u0016*\u0012T\u0015\u001au\u0002\f>H,w:\u001f\u0007\u001e.J1l\u0004I\u001dC=5!\u000f\u001fT*=3)\u000bU,\u0002_?\u0017K3m\f\u000f!@O\u0011\t(\u0003h\u001dk?.\u0013E9\u0015\u001eL\u0013^\u0013\u001e.u9\u0013\u000f;\u001c\u000f5\u0011\u001e)nL.K\u0018m\u000f\u0015,\u0012\u0003R",
         "\u0002nq:G\u0003X2ekw\u0004\u000eu|<\u001b6^9\"aFa\u0001b-\"\u0014Z\u001cxukw\u0003\b8e8L\u001e\u0012`,[\u0015\nRp\u007f`\b\u0010\n9\u001c6\u0019\u0001\u0011m{bJY\u0007\t",
         ")?\u0010\u0017St-?\fM.kohF\u001cQk2\u00169*Av\u00015'NrU\u0004'LAo1y\n3!BTz\n\u001b.la\u0011=7N\\Q\u000593\u000fcR;\b\u0010\u0010c@ &L\u000b\u0017q?.B\bPQ>\u000bE\u001erL\u00075-5QC2~\u0002,T~%\u0016\u0017\u0011\u0016^\u0012$\"\u0001o3\u000e\u000b@p\u001fk(:\u0012\u0014\u00131=%}JVb$5\u0017\r\u0014n3D",
         "X\u0016U\u001cnE\nR\b\u0019\u0004OW\u0012\u000e\u0010h}\u0003WWI5*[\t\u0003\u00164H\u0001U\u0017G\u0004",
         "U\u007f\u0018\u0004P)\u000ba\u001f^ }\u001a=lG~#_qM\u0002\u0019%YvE]oYLr`Or|jSCs~{n{Ca\u0011`D`@oz!\u000eoc@\u0010\"_UK}ys\u000e,\u001bPg\\oRH{\\A_KkA\u0011@})@xZ_Ur]UFUn{j\u0005XVDt{[A!D@m?DsIjF\u0007^yOx!",
         "NUymR]\u001a\u0006!{6_NGyxZm\u001a\u0003 #6XH\n`|\rERR)\u001f[TCI}x\u000f\u0007\u001b_\u0019",
         "\u001e2/|\trLr<hntCw?v\u0015c.0/i\u00051Oi-0\u001e\u000e\u0017t7gQoNvn|n",
         "\u0017-;\u0006TR\u0012k7D,M\u0001}5Iuh\u0011\u0015~\u0014JE\\`<\u0019uGq+'+kYA\u0013\u00037Skf\t\u00075Cu\\a\u001d5jha)'M}l\u0015\u000bz-]rL-\b&E\u0012|(\u0000/\u001djqju\u0010\u0014IH-y\nVM\u0017k\t\u0010kBq t\u0012etph'\u000fA\u0014a\u001e>t\u0015BJ=y\u0015\u0014V\u0013*EMQMFn$\u0014S\u0014]Q\u007f\f@O\\;8NLX-",
         "\u001e \u001a\u000199\u001an\u0019\u0016W9\u000e=99\u00067p,\u0003%1=Br\f\u00196!l@<\u001c\u001b&~\u007fY\u0014*fnZ<\u0005\u001b:Zx\u001d\u0006\u001e\u0017MT\u001cB6 _C]\u0004n#ICT&2\u0019i@'A\f \u001dl\u0004&=1eJ\u0014 \u0007\u0005xt#\u00124\u000eYT\u0002 +\u0007Lo\u001eFh\u001ahp yjl\u001fj\u000eBf&NxeD,:\u001d}\u0005\bo<_\u0011",
         "\u0018)fn\u00035\u001doj,{*\u000eyGr\u0000\u0014r\u0012\\B\u0018\u0010e-Q\\\u00046c1~z\u001f\npkI@D5\u001f)e@\u001f\u0010goCs \u000b@)Cx\u0018,y\u0018}@G.`\u0019ed&t\u001a\u0017$nB+D\ngq\u00191yhJ$5+\u001ee{p\u0004\n|e#B\u0017\u0004C*c$\t&K\u0014~\u001cB2G>'}\u001b0\u001e%\u0018!\u0000)\u001d9xmC/_U",
         "\"XU`(F(F\u0001!\u0010[\u007fBottI\u007f>\u0000x{J}Z\f\"nU\u0012",
         "qx\u0004\u001c\u0006(#<Y\u0019l\"~|_\u0010\u0000\u0010*9\u0006HPGqk\u000e\u000e\u000f|lqVGl",
         " 5ft!\u0012ruu`F\u0014}pv~=\u0003Z\u007fgi=n)s~oy\u000fpq'tFWmkp;'\u000eo2k\u0004",
         " (\u0016tkc%n\u001a6\u0013|6x\u000e?P ~4TVv\"!n\u0006m_Y}0X=.]Bl\u0004m,GDe&g\"bW5P9B{bkWVp\u007fB\u001eX]tU&\u0011\u000f>lfu\b\u000bb_ux\u000f69(&[3\"MuzE:\u0001\\(b\"9Yw_~&0Ql-$Un\u0005\u0006*d\u007f?Wgsf&$h;h\u007f%8\bw+ygT",
         "T\u0014`A5dP\u0014|\u001bH{\u0012CrO\u0019tx)rCy$e\rpA\u0013%y#u`\tqSU5m\u000bgQ\u000fs\\8nq\tRZ1P\u0004\u00161c\fL\u0003\u0000]w1sx^dZpCu\u0013gfr`C\u0001t\u00174]^\u0017r@\u0013#~>j}/c\u000eTqI-'[\u0015tC5F\u0003\u000bO&y{U\u0011bBu!@\u000e\r\u0017-u@\u0000i\u001bw`_o",
         "\u0016E\u0002q\u0004-\u001cF\u0007`\u007f7TR\u001eO\u001d\u0017 %*T\"\u0017\u0019C\u0014vN\u0016>'\u0004K\u001c\"%\u001e(G\u00068\u0016\u0014\u0014D\u0001;)5\u0019F98\u0006\u0002$U'h\u0007\u0017;E/4\u0014\u001f3o\u00068\u00023Ij\"?AEA{\u0001(\u0017E@p-n#=\u0000{\u000f\u001b\u0011>543\u0017:\u001b\u001amB\u001d@\u0013 \n\u0015o\u0004\u0017\np\u0019m\u0015\u0005x",
         "tR2j\u0019\u0019q\u0014>(a\u0006b\u0002\u0010X0\b\u001c\u0013*D\u0007\u0002.M%x\u0000\u001e\u0000\u007f\u0015}-\u0019\u0012@pu\u001cY\u0002e\u0015d-\u00056G4g((!k5#\u0000\u001f3|teX\u001c%|}G\u0004&\u0005\u007f\u000e :\u001fqS-G\u000b\u000e\tu=A1:\u0014K\ns\u000215k+A\u001d8 P7'^%\u0004O\t\u0018X\t)BpyY\u001dpUL$P\u001c6@) \u001e\u001f!.qc\u0007\\\"N= \u0001\u001eN\u00144t\u0006\u0012$Svx\u0011c",
         "\u0007r-*\u001a\u0001\u0018~3a}\u0003\u0018y l\u0001\u0003ht5u\u001aU\u0001hu|\u0013nRl'v\f\u0004\u0015.+a}",
         "'gQQ,\u001bs4\tGH\u0019'uQD$+{8\r#%\u0012*{UDqArm1\u001e3\u001aueQRp\u001c7\t",
         "{>Y\u00160cq=\\\u0007Ky9)|\u0011$wy5~(\bDhy\u001d\u0000\fW,A\u0013=sr/=Y2'M\u007f[\u001a\r-,tX\u007fS\u0010czbA7\fw\\{X\b\u0004Fq<l\n1X*GB\u000e*-)N\u001b\u0014%#kf[\\\u000fRlT\u001c1\u0019#)Lg<(pXU\u0018\u0000\f%IAdm%~)?N\u0002ultk#",
         "\u0018Z#2\u0005\u0007J\u001e~7o\r\u0017^x>\u0003?C\u001b!fRh\u0018I) \fS\u0005Sqio",
         "m-7\u0016\u001f!95v\u001e&|;,n\u0000JNhi6[& <7b[G!(nug\u001ca:7\u007f\r[#6 \u000e",
         "S\u0003\\qTT\u0001G\u0001t>^\\\u0007\u0007}Rl\bB^%\u0000;S\u0010Vc]\u0000N\n\u000e*>"
      };
      g = var4;
      String[] var5 = new String[63];
      var5[2] = "java/lang/Integer";
      var5[3] = "java/lang/Void";
      var5[8] = "java/lang/Boolean";
      var5[16] = "java/lang/Long";
      var5[27] = "java/lang/Double";
      h = var5;
   }

   private record MioType0039(BlockPos a, long b) {
   }
}
