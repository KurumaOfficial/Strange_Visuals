package me.mioclient;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1926;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;

public class AutoClickerModule extends Module {
   private static MultiTaskModule m$$6ZKfz0R1vAFaoxDquPLfO17DIUsQXogSK0wALpZTuBbniWANECdWHO2omLbnjdQ0mBRT7RE4svv2kI9YUTOiYMhwnnWsO6UqG;
   private MioType0042 m$$gOLFcdPw5X3OgJqaKEXI9coM5ff2evpAby52jR4nI7kqNbunEh5iRB5DqJJPK5mEVMHXFsNufFD55spbRM1X4NPU7uwHLvr99;
   private MioType0042 m$$XQhJLQSaNFKfN4LFX1UDqclK7feN4pjTpFblS7uMGb2GGYzh6S79qMHWMT6lzWnj31R2DY7vme0XnOTNW2Zi7SOb5DI9fFYhw;
   private MioType0042 m$$MtgvfKjfYH2u82oBUd3C0A3l1DQMUbjPLhREOF1hE5rtzYCdcYHrcPFjGv7sNcIfLuOQOU9mSk26NE2c8DcOIq97orI1diFWs;
   private MioType0042 m$$ZiufGPQMHjxeoVGFbS9jSaeHVIM8O8D49OMfNXNE9mJStuxCYvFdo7pprVCYJnRF7RDJglokm4iT0f9FFRZKIkrXu3GvxJqPn;
   private final MioType0557 m$$OUiIQRrv0x37lfTosbNsq2LL3srHHkUGKTbDE1wHdz6NByzdvL7QlVmhBLoAPNOuNmCcIITopZBqtrM1IYJJkBJJ63fDHcuF1;
   private float m$$SBe5DcjLbf39rOJvldufQMZPpLGZQhLDBIKg0uvP0GPUiGqRRgV3KCovZralm1gCE9THkoO7CpRkjxMLwrYr5FPGRdXyFy05E;
   private final List m$$47gTF1qpYH2U0agpecFDPrGLL9qs1sa6vEtQHSpc5drVgobT9IwnkstFwHB5XA1mqKZFca6ZDKHunW1r2GGe2ycKf8gVEGFSF;

   public AutoClickerModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      AutoClickerModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$OUiIQRrv0x37lfTosbNsq2LL3srHHkUGKTbDE1wHdz6NByzdvL7QlVmhBLoAPNOuNmCcIITopZBqtrM1IYJJkBJJ63fDHcuF1 = new MioType0557();
      int var2 = 1065353216;
      this.m$$SBe5DcjLbf39rOJvldufQMZPpLGZQhLDBIKg0uvP0GPUiGqRRgV3KCovZralm1gCE9THkoO7CpRkjxMLwrYr5FPGRdXyFy05E = 1.0F;
      this.m$$47gTF1qpYH2U0agpecFDPrGLL9qs1sa6vEtQHSpc5drVgobT9IwnkstFwHB5XA1mqKZFca6ZDKHunW1r2GGe2ycKf8gVEGFSF = new ArrayList();
   }

   @Override
   public String getInfo() {
      List var1 = this.m$$47gTF1qpYH2U0agpecFDPrGLL9qs1sa6vEtQHSpc5drVgobT9IwnkstFwHB5XA1mqKZFca6ZDKHunW1r2GGe2ycKf8gVEGFSF;
      int var2 = var1.size();
      return String.valueOf(var2);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1208.MioType1210 var1) {
      short var10000 = 21522;
      List var10001 = this.m$$47gTF1qpYH2U0agpecFDPrGLL9qs1sa6vEtQHSpc5drVgobT9IwnkstFwHB5XA1mqKZFca6ZDKHunW1r2GGe2ycKf8gVEGFSF;
      Predicate<Long> lambdaLocal5 = var0 -> {
         long var10000x = System.currentTimeMillis();
         Long var1x = var0;
         return var10000x - var1x >= 1000L;
      };
      List var4 = var10001;
      var4.removeIf(lambdaLocal5);
      int var6 = 1148846080;
      MioType0042 var7 = this.m$$XQhJLQSaNFKfN4LFX1UDqclK7feN4pjTpFblS7uMGb2GGYzh6S79qMHWMT6lzWnj31R2DY7vme0XnOTNW2Zi7SOb5DI9fFYhw;
      Float var8 = (Float)var7.getValue();
      long var2 = (long)(1000.0F / var8);
      int var10 = -1955929507;
      MioType0042 var9 = this.m$$MtgvfKjfYH2u82oBUd3C0A3l1DQMUbjPLhREOF1hE5rtzYCdcYHrcPFjGv7sNcIfLuOQOU9mSk26NE2c8DcOIq97orI1diFWs;
      if (!var9.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var10)) {
         var2 *= (long)this.m$$SBe5DcjLbf39rOJvldufQMZPpLGZQhLDBIKg0uvP0GPUiGqRRgV3KCovZralm1gCE9THkoO7CpRkjxMLwrYr5FPGRdXyFy05E;
      }

      int var14 = -1642444778;
      long var12 = var2;
      MioType0557 var11 = this.m$$OUiIQRrv0x37lfTosbNsq2LL3srHHkUGKTbDE1wHdz6NByzdvL7QlVmhBLoAPNOuNmCcIITopZBqtrM1IYJJkBJJ63fDHcuF1;
      if (var11.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var12, var14)) {
         int var16 = 622122178;
         AutoClickerModule var15 = this;
         var15.m$$ekoFkoxrNbpTPfptwSYFSqrCIi7OGixyjCXEdw2ZXrtdU1FY3yt8ZQVISZrI0VJFwzTbwbuMgVOyMcSRGnyN1yxcRhB1RCrYW(var16);
         List var28 = this.m$$47gTF1qpYH2U0agpecFDPrGLL9qs1sa6vEtQHSpc5drVgobT9IwnkstFwHB5XA1mqKZFca6ZDKHunW1r2GGe2ycKf8gVEGFSF;
         long var17 = System.currentTimeMillis();
         Long var20 = var17;
         List var19 = var28;
         var19.add(var20);
         int var22 = -1036018400;
         MioType0557 var21 = this.m$$OUiIQRrv0x37lfTosbNsq2LL3srHHkUGKTbDE1wHdz6NByzdvL7QlVmhBLoAPNOuNmCcIITopZBqtrM1IYJJkBJJ63fDHcuF1;
         var21.reset(var22);
         int var23 = 1065353216;
         MioType0042 var24 = this.m$$MtgvfKjfYH2u82oBUd3C0A3l1DQMUbjPLhREOF1hE5rtzYCdcYHrcPFjGv7sNcIfLuOQOU9mSk26NE2c8DcOIq97orI1diFWs;
         Float var25 = (Float)var24.getValue();
         float var27 = var25;
         float var26 = 1.0F;
         this.m$$SBe5DcjLbf39rOJvldufQMZPpLGZQhLDBIKg0uvP0GPUiGqRRgV3KCovZralm1gCE9THkoO7CpRkjxMLwrYr5FPGRdXyFy05E = MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var26, var27
         );
      }
   }

   public boolean m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(Entity var1, int var2) {
      AutoClickerModule var4 = this;
      if (var4.isToggled()) {
         MioType0042 var5 = this.m$$ZiufGPQMHjxeoVGFbS9jSaeHVIM8O8D49OMfNXNE9mJStuxCYvFdo7pprVCYJnRF7RDJglokm4iT0f9FFRZKIkrXu3GvxJqPn;
         Boolean var6 = (Boolean)var5.getValue();
         if (var6 && var1 instanceof PlayerEntity var3) {
            PlayerEntity var8 = var3;
            MioType0973 var7 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (var7.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var8)) {
               return true;
            }
         }
      }

      return false;
   }

   private void m$$ekoFkoxrNbpTPfptwSYFSqrCIi7OGixyjCXEdw2ZXrtdU1FY3yt8ZQVISZrI0VJFwzTbwbuMgVOyMcSRGnyN1yxcRhB1RCrYW(int var1) {
      MultiTaskModule var2 = (MultiTaskModule)NativeBridge.module(MultiTaskModule.class);
      if (var2.isToggled()) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (var3.isUsingItem() || m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen != null) {
            MioType0042 var4 = this.m$$gOLFcdPw5X3OgJqaKEXI9coM5ff2evpAby52jR4nI7kqNbunEh5iRB5DqJJPK5mEVMHXFsNufFD55spbRM1X4NPU7uwHLvr99;
            AutoClickerModule.MioEnum0201 var5 = (AutoClickerModule.MioEnum0201)var4.getValue();
            var5.m$$nsR17iH5wJHLjSTYrGE0hcxBeL8FLk4Muy51DLlkFQTS3wyyIcVlRKLYV1FQikKMQe9tzN5qaDWcPXn0bwVUhvwCWagzVqAO5();
            return;
         }
      }

      MioType0042 var6 = this.m$$gOLFcdPw5X3OgJqaKEXI9coM5ff2evpAby52jR4nI7kqNbunEh5iRB5DqJJPK5mEVMHXFsNufFD55spbRM1X4NPU7uwHLvr99;
      AutoClickerModule.MioEnum0201 var7 = (AutoClickerModule.MioEnum0201)var6.getValue();
      Key var8 = var7.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz().boundKey;
      KeyBinding.onKeyPressed(var8);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoClicker";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Spam mouse buttons.";
   }

   public enum MioEnum0201 implements MioContract1193 {
      LEFT("Left"),
      RIGHT("Right");

      private final String m$$JwLUFDPOuDLoDEOVSuh0r0uOoLAHmHtr5pkA7WxiU9M3B4y4sMBRJyVSpgF4IlyILXsDlBmJaEv64S2mZUmr8yyddZHEZ1UbJ;

      MioEnum0201(String var3) {
         this.m$$JwLUFDPOuDLoDEOVSuh0r0uOoLAHmHtr5pkA7WxiU9M3B4y4sMBRJyVSpgF4IlyILXsDlBmJaEv64S2mZUmr8yyddZHEZ1UbJ = var3;
      }

      public void m$$nsR17iH5wJHLjSTYrGE0hcxBeL8FLk4Muy51DLlkFQTS3wyyIcVlRKLYV1FQikKMQe9tzN5qaDWcPXn0bwVUhvwCWagzVqAO5() {
         if (this == LEFT) {
            ((MioContract1926)MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh).attack();
         } else {
            ((MioContract1926)MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh).interact();
         }
      }

      public KeyBinding m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz() {
         return this == LEFT
            ? MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.attackKey
            : MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.useKey;
      }

      @Override
      public String getName() {
         return this.m$$JwLUFDPOuDLoDEOVSuh0r0uOoLAHmHtr5pkA7WxiU9M3B4y4sMBRJyVSpgF4IlyILXsDlBmJaEv64S2mZUmr8yyddZHEZ1UbJ;
      }

      // $VF: synthetic method
      private static AutoClickerModule.MioEnum0201[] m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX() {
         return new AutoClickerModule.MioEnum0201[]{LEFT, RIGHT};
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
