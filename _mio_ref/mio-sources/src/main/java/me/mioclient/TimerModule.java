package me.mioclient;

import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.util.crash.CrashException;

public class TimerModule extends Module {
   private static StepModule m$$hHX0Lbs5aeFf0jkp0HwOYp6510jBugTK7d0itqJmJGY4G51oyGLrsLTqcwHqfWdnldYrJNbi5WCo56znyOFTAstBrGup1YQkx;
   private static FastWebModule m$$JIbAqmvRDTN4puusmdNZut8EnUFt91pnMaAlp4bk2RA2QtTjjMeyv4MSkgkhnFsgpdxlTZp5bddKaN3RlbfoibTFuyeg9iOH3;
   private static WarpModule m$$UfFHKKiqyEzfWFLxwkH3PdUU6Zd9i1p1q9G8NxnnD1rsQ13VTsfWgwl9NfEPV9eaSIQI2gMVSMBkPIqOw0PQNBQP5ub9k7zVT;
   private MioType0042 m$$ZBuppZ7iNciw5UDzdUNOYm2jROXMdPAxDmXn7MyA0yGEUwXdhWAicPFTtHyHRyStztbsYLGCQYmUhNTd6ayNu6rkTCljsx0G1;
   private MioType0042 m$$yuelcelLq0aPB1Mi4xMUV3R8s52sAAsvSoNvRQ0WH8k6QBQOnmKg6e99GrZt4Zvb1M0BvlQuDjHSuWCSuhZRc0sO09Qmm5oyU;
   private MioType0042 m$$VBTz3MMX87hft2V9cP2PYs8dZoW50jx1gkX3sB4yF0XOSne3tIeOcRQaPfyZvo8vMebaZoYAp7YxO0X766hgng62vTy7Hk0xb;
   private MioType0042 m$$Ocrq3nUTU0QgtdDxtzqSVTefdgwhW5DVpq8MX9vfIXkSqKLBTk8VfKcvw8oxPV9BPx2hcGwvBF8W68CZORCyrCkoBGdQBIUdh;
   private MioType0042 m$$ri9SOcBEH1l9KnSg4XFup5uccZeyXMwXHZqUvDj3UrMtBl5jNNYqrUvxiin8om2spJEc1ONpv3dFlPu6FUQLtc8aN16BnUceA;
   private MioType0042 m$$yZHaNX6yeWaFC21Hl5M2B8j6Qz7W7yPyz9WPU2THdJ0xXPVkxtOQQKItfAV7uCIuJM8DyNpSy389Rbpv3oqSWgIqwiUz9CWZC;
   private MioType0042 m$$IRyh2zyxuroAE3bmTSyblW8q6dZSuuvn2uxnGsYZW0L2D80EkWH9PgqiBqKsEYOR1zE1I4CdPS01RfSIhxcvOj1lx7hKlJIdk;
   private MioType0042 m$$4311cWRxaSkG7NXhSfsOMMEqqE1tjlggyCoXnkeOvjXxerKlNZg500QLNvQfb146To0EpIf0AipYFZvXUz52XGYivJVaMQ33l;
   protected final MioType0557 m$$KumClQrNJ1ZWwd5IeHdhqoeRcD0Ryw3iBFrHLSIDkiefNGmyzAbrT0jKdJF3fn5m300oCMTC4WCr7KBCe03dzzboVGTjeiJ9x;
   protected MioType1530 m$$FIhLQKZr6KTbMDoaxCEqx2Wbs5DxJVLdTB1kERQsUqgUEPiicE2HMBwZ9liqbalp5mZVKHJjOdUML0mvVvNdd2cbeI5PN9TBv;
   protected boolean m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g;
   protected float m$$JGWbFSlXzanNCa948UXgYnck7Mt6FAF4bY6eqCjrH6hpu8hcJwQnxYSO9T240ol0J33Lrh4sYbLAvwX3rKKmhc1yFcAsJAc15;

   public TimerModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.EXPLOIT);
      TimerModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$KumClQrNJ1ZWwd5IeHdhqoeRcD0Ryw3iBFrHLSIDkiefNGmyzAbrT0jKdJF3fn5m300oCMTC4WCr7KBCe03dzzboVGTjeiJ9x = new MioType0557();
      this.m$$FIhLQKZr6KTbMDoaxCEqx2Wbs5DxJVLdTB1kERQsUqgUEPiicE2HMBwZ9liqbalp5mZVKHJjOdUML0mvVvNdd2cbeI5PN9TBv = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
      MioType0042 var10000 = this.m$$yuelcelLq0aPB1Mi4xMUV3R8s52sAAsvSoNvRQ0WH8k6QBQOnmKg6e99GrZt4Zvb1M0BvlQuDjHSuWCSuhZRc0sO09Qmm5oyU;
      Runnable var3 = () -> {
         TimerModule var2x = this;
         MioType1530 var1x = this.m$$FIhLQKZr6KTbMDoaxCEqx2Wbs5DxJVLdTB1kERQsUqgUEPiicE2HMBwZ9liqbalp5mZVKHJjOdUML0mvVvNdd2cbeI5PN9TBv;
         var1x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var2x);
         MioType0042 var3x = this.m$$yuelcelLq0aPB1Mi4xMUV3R8s52sAAsvSoNvRQ0WH8k6QBQOnmKg6e99GrZt4Zvb1M0BvlQuDjHSuWCSuhZRc0sO09Qmm5oyU;
         Boolean var4 = (Boolean)var3x.getValue();
         if (var4) {
            this.m$$FIhLQKZr6KTbMDoaxCEqx2Wbs5DxJVLdTB1kERQsUqgUEPiicE2HMBwZ9liqbalp5mZVKHJjOdUML0mvVvNdd2cbeI5PN9TBv = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
         } else {
            this.m$$FIhLQKZr6KTbMDoaxCEqx2Wbs5DxJVLdTB1kERQsUqgUEPiicE2HMBwZ9liqbalp5mZVKHJjOdUML0mvVvNdd2cbeI5PN9TBv = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
         }
      };
      MioType0042 var2 = var10000;
      var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
   }

   @Override
   public void onEnable() {
      this.m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g = false;
      int var2 = -1036018400;
      MioType0557 var1 = this.m$$KumClQrNJ1ZWwd5IeHdhqoeRcD0Ryw3iBFrHLSIDkiefNGmyzAbrT0jKdJF3fn5m300oCMTC4WCr7KBCe03dzzboVGTjeiJ9x;
      var1.reset(var2);
   }

   @Override
   public String getInfo() {
      float var1 = this.m$$JGWbFSlXzanNCa948UXgYnck7Mt6FAF4bY6eqCjrH6hpu8hcJwQnxYSO9T240ol0J33Lrh4sYbLAvwX3rKKmhc1yFcAsJAc15;
      return String.valueOf(var1);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      boolean var15;
      label26: {
         MioType0042 var3 = this.m$$yuelcelLq0aPB1Mi4xMUV3R8s52sAAsvSoNvRQ0WH8k6QBQOnmKg6e99GrZt4Zvb1M0BvlQuDjHSuWCSuhZRc0sO09Qmm5oyU;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            WarpModule var5 = (WarpModule)NativeBridge.module(WarpModule.class);
            if (var5.isToggled()) {
               WarpModule var10000 = (WarpModule)NativeBridge.module(WarpModule.class);
               int var7 = -146605430;
               WarpModule var6 = var10000;
               if (var6.m$$gIQxzYnCyl2GBsGPB4NS7YtvHgdFH9ex8aEluumZXgYpf0nCTe4qllCmB1xHr1V8EcD9WfN1xacIfOIbWKEIZUujoQvbsDudA(var7) > 0) {
                  var15 = true;
                  break label26;
               }
            }
         }

         var15 = false;
      }

      boolean var2 = var15;
      StepModule var16 = (StepModule)NativeBridge.module(StepModule.class);
      int var9 = -1064390189;
      StepModule var8 = var16;
      if (!var8.m$$NXoeZOLTcfvkcuvis6RuJOtXMHCU9KsKESSGnfuCTmQr22wj3VC8OVwsda2pIKIVpYghDls653LP0XTQO6w9oltDnOdFDiMmj(var9)) {
         FastWebModule var17 = (FastWebModule)NativeBridge.module(FastWebModule.class);
         int var11 = -2009798276;
         FastWebModule var10 = var17;
         if (!var10.m$$ZW0jGiF8Kkke4mh8NtW0DJNAXablDZU797JLkARfa0AfuW87yidgMcLHI30zHG1oCvK7DuWiu32Oal7p6Bzvp5yHUY3lBhbFo(var11) && !var2) {
            MioType0042 var12 = this.m$$ZBuppZ7iNciw5UDzdUNOYm2jROXMdPAxDmXn7MyA0yGEUwXdhWAicPFTtHyHRyStztbsYLGCQYmUhNTd6ayNu6rkTCljsx0G1;
            TimerModule.MioEnum1078 var18 = (TimerModule.MioEnum1078)var12.getValue();
            TimerModule var14 = this;
            TimerModule.MioEnum1078 var13 = var18;
            var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14);
            return;
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Timer";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Changes your client's tick speed.";
   }

   private enum MioEnum1078 implements MioContract1193 {
      NORMAL("Normal") {
         @Override
         public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(TimerModule var1) {
            MioType0042 var2 = var1.m$$VBTz3MMX87hft2V9cP2PYs8dZoW50jx1gkX3sB4yF0XOSne3tIeOcRQaPfyZvo8vMebaZoYAp7YxO0X766hgng62vTy7Hk0xb;
            Float var3 = (Float)var2.getValue();
            var1.m$$JGWbFSlXzanNCa948UXgYnck7Mt6FAF4bY6eqCjrH6hpu8hcJwQnxYSO9T240ol0J33Lrh4sYbLAvwX3rKKmhc1yFcAsJAc15 = var3;
            MioType1530 var10000 = var1.m$$FIhLQKZr6KTbMDoaxCEqx2Wbs5DxJVLdTB1kERQsUqgUEPiicE2HMBwZ9liqbalp5mZVKHJjOdUML0mvVvNdd2cbeI5PN9TBv;
            MioType0042 var4 = var1.m$$VBTz3MMX87hft2V9cP2PYs8dZoW50jx1gkX3sB4yF0XOSne3tIeOcRQaPfyZvo8vMebaZoYAp7YxO0X766hgng62vTy7Hk0xb;
            Float var5 = (Float)var4.getValue();
            float var8 = var5;
            TimerModule var7 = var1;
            MioType1530 var6 = var10000;
            var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8);
         }
      },
      PULSE("Pulse") {
         private static final long a = -4532031238164210400L;

         @Override
         public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(TimerModule var1) {
            MioType0557 var10000 = var1.m$$KumClQrNJ1ZWwd5IeHdhqoeRcD0Ryw3iBFrHLSIDkiefNGmyzAbrT0jKdJF3fn5m300oCMTC4WCr7KBCe03dzzboVGTjeiJ9x;
            Float var10001;
            if (var1.m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g) {
               MioType0042 var3 = var1.m$$yZHaNX6yeWaFC21Hl5M2B8j6Qz7W7yPyz9WPU2THdJ0xXPVkxtOQQKItfAV7uCIuJM8DyNpSy389Rbpv3oqSWgIqwiUz9CWZC;
               var10001 = (Float)var3.getValue();
            } else {
               MioType0042 var4 = var1.m$$IRyh2zyxuroAE3bmTSyblW8q6dZSuuvn2uxnGsYZW0L2D80EkWH9PgqiBqKsEYOR1zE1I4CdPS01RfSIhxcvOj1lx7hKlJIdk;
               var10001 = (Float)var4.getValue();
            }

            Float var5 = var10001;
            double var22 = var5.floatValue();
            TimeUnit var9 = TimeUnit.SECONDS;
            double var7 = var22;
            MioType0557 var6 = var10000;
            boolean var2 = var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var9);
            if (var1.m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g) {
               MioType0042 var10 = var1.m$$ri9SOcBEH1l9KnSg4XFup5uccZeyXMwXHZqUvDj3UrMtBl5jNNYqrUvxiin8om2spJEc1ONpv3dFlPu6FUQLtc8aN16BnUceA;
               var10001 = (Float)var10.getValue();
            } else {
               MioType0042 var11 = var1.m$$Ocrq3nUTU0QgtdDxtzqSVTefdgwhW5DVpq8MX9vfIXkSqKLBTk8VfKcvw8oxPV9BPx2hcGwvBF8W68CZORCyrCkoBGdQBIUdh;
               var10001 = (Float)var11.getValue();
            }

            Float var12 = var10001;
            var1.m$$JGWbFSlXzanNCa948UXgYnck7Mt6FAF4bY6eqCjrH6hpu8hcJwQnxYSO9T240ol0J33Lrh4sYbLAvwX3rKKmhc1yFcAsJAc15 = var12;
            MioType1530 var21 = var1.m$$FIhLQKZr6KTbMDoaxCEqx2Wbs5DxJVLdTB1kERQsUqgUEPiicE2HMBwZ9liqbalp5mZVKHJjOdUML0mvVvNdd2cbeI5PN9TBv;
            Float var10002;
            if (var1.m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g) {
               MioType0042 var13 = var1.m$$Ocrq3nUTU0QgtdDxtzqSVTefdgwhW5DVpq8MX9vfIXkSqKLBTk8VfKcvw8oxPV9BPx2hcGwvBF8W68CZORCyrCkoBGdQBIUdh;
               var10002 = (Float)var13.getValue();
            } else {
               MioType0042 var14 = var1.m$$ri9SOcBEH1l9KnSg4XFup5uccZeyXMwXHZqUvDj3UrMtBl5jNNYqrUvxiin8om2spJEc1ONpv3dFlPu6FUQLtc8aN16BnUceA;
               var10002 = (Float)var14.getValue();
            }

            Float var15 = var10002;
            float var18 = var15;
            TimerModule var17 = var1;
            MioType1530 var16 = var21;
            var16.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17, var18);
            if (var2) {
               var1.m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g = !var1.m$$t4ra7J88TLxok0kw23qmRkGzymrmPYEqGdge8GzWBDILgiBy2pSAuF3XTizBbrGoJ8RSc0IXIOOqBFmk4ruLsGKF1HzyFsS4g;
               int var20 = (int)a;
               MioType0557 var19 = var1.m$$KumClQrNJ1ZWwd5IeHdhqoeRcD0Ryw3iBFrHLSIDkiefNGmyzAbrT0jKdJF3fn5m300oCMTC4WCr7KBCe03dzzboVGTjeiJ9x;
               var19.reset(var20);
            }
         }

         private static CrashException a(CrashException var0) {
            return var0;
         }
      },
      DISABLE("Disable") {
         private static final long a = 8626114957378821408L;

         @Override
         public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(TimerModule var1) {
            MioType0042 var2 = var1.m$$VBTz3MMX87hft2V9cP2PYs8dZoW50jx1gkX3sB4yF0XOSne3tIeOcRQaPfyZvo8vMebaZoYAp7YxO0X766hgng62vTy7Hk0xb;
            Float var3 = (Float)var2.getValue();
            var1.m$$JGWbFSlXzanNCa948UXgYnck7Mt6FAF4bY6eqCjrH6hpu8hcJwQnxYSO9T240ol0J33Lrh4sYbLAvwX3rKKmhc1yFcAsJAc15 = var3;
            MioType1530 var10000 = var1.m$$FIhLQKZr6KTbMDoaxCEqx2Wbs5DxJVLdTB1kERQsUqgUEPiicE2HMBwZ9liqbalp5mZVKHJjOdUML0mvVvNdd2cbeI5PN9TBv;
            MioType0042 var4 = var1.m$$VBTz3MMX87hft2V9cP2PYs8dZoW50jx1gkX3sB4yF0XOSne3tIeOcRQaPfyZvo8vMebaZoYAp7YxO0X766hgng62vTy7Hk0xb;
            Float var5 = (Float)var4.getValue();
            float var8 = var5;
            TimerModule var7 = var1;
            MioType1530 var6 = var10000;
            var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8);
            MioType0557 var18 = var1.m$$KumClQrNJ1ZWwd5IeHdhqoeRcD0Ryw3iBFrHLSIDkiefNGmyzAbrT0jKdJF3fn5m300oCMTC4WCr7KBCe03dzzboVGTjeiJ9x;
            MioType0042 var9 = var1.m$$4311cWRxaSkG7NXhSfsOMMEqqE1tjlggyCoXnkeOvjXxerKlNZg500QLNvQfb146To0EpIf0AipYFZvXUz52XGYivJVaMQ33l;
            Float var10 = (Float)var9.getValue();
            double var10001 = var10.floatValue();
            TimeUnit var14 = TimeUnit.SECONDS;
            double var12 = var10001;
            MioType0557 var11 = var18;
            if (var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var14)) {
               int var16 = (int)a;
               MioType0557 var15 = var1.m$$KumClQrNJ1ZWwd5IeHdhqoeRcD0Ryw3iBFrHLSIDkiefNGmyzAbrT0jKdJF3fn5m300oCMTC4WCr7KBCe03dzzboVGTjeiJ9x;
               var15.reset(var16);
               TimerModule var17 = var1;
               var17.disable();
            }
         }

         private static CrashException a(CrashException var0) {
            return var0;
         }
      };

      private final String m$$lpqna690dNecQN8E6y7lx3bn5HgjRjr19saYCW0SSw3BBsGoEebxYlBCk5wuoh2t4mYxI2d3bjceu6im4xq99YRb4S1Jrhdcj;

      MioEnum1078(String var3) {
         this.m$$lpqna690dNecQN8E6y7lx3bn5HgjRjr19saYCW0SSw3BBsGoEebxYlBCk5wuoh2t4mYxI2d3bjceu6im4xq99YRb4S1Jrhdcj = var3;
      }

      @Override
      public String getName() {
         return this.m$$lpqna690dNecQN8E6y7lx3bn5HgjRjr19saYCW0SSw3BBsGoEebxYlBCk5wuoh2t4mYxI2d3bjceu6im4xq99YRb4S1Jrhdcj;
      }

      public abstract void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(TimerModule var1);

      // $VF: synthetic method
      private static TimerModule.MioEnum1078[] m$$mBn5MDPdHuT2vr9GcqjQoY9bzQVmMcYgQWnyXwlLgTI7cXLHoQLa8dFxuo02zo4q6Llze6N5jDSbhNpGSsJgUBTFAh701LlFr() {
         return new TimerModule.MioEnum1078[]{NORMAL, PULSE, DISABLE};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private TimerModule m$$9nLhVS69hBpWbdT8tnCW9lhQedfCUXfLdzYa8bpf4L9veMhzScj8amIRnWLvHsZPpowoC2xjnCumIOApsn5WJWBRZZ96qy2wO;

      public VisibilityRule01(TimerModule var1) {
         this.m$$9nLhVS69hBpWbdT8tnCW9lhQedfCUXfLdzYa8bpf4L9veMhzScj8amIRnWLvHsZPpowoC2xjnCumIOApsn5WJWBRZZ96qy2wO = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$9nLhVS69hBpWbdT8tnCW9lhQedfCUXfLdzYa8bpf4L9veMhzScj8amIRnWLvHsZPpowoC2xjnCumIOApsn5WJWBRZZ96qy2wO.m$$ZBuppZ7iNciw5UDzdUNOYm2jROXMdPAxDmXn7MyA0yGEUwXdhWAicPFTtHyHRyStztbsYLGCQYmUhNTd6ayNu6rkTCljsx0G1;
         return var2.getValue() != TimerModule.MioEnum1078.PULSE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private TimerModule m$$RLDmx8c2jnDbG6ky3HlhsNdElcMA7Gk598X11KnI2n5BpW9TNAYYSSdp0AGVdMBAprrOXJ9Cwv0jKsgwby5s2mQeVpYEbcVSP;

      public VisibilityRule02(TimerModule var1) {
         this.m$$RLDmx8c2jnDbG6ky3HlhsNdElcMA7Gk598X11KnI2n5BpW9TNAYYSSdp0AGVdMBAprrOXJ9Cwv0jKsgwby5s2mQeVpYEbcVSP = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$RLDmx8c2jnDbG6ky3HlhsNdElcMA7Gk598X11KnI2n5BpW9TNAYYSSdp0AGVdMBAprrOXJ9Cwv0jKsgwby5s2mQeVpYEbcVSP.m$$ZBuppZ7iNciw5UDzdUNOYm2jROXMdPAxDmXn7MyA0yGEUwXdhWAicPFTtHyHRyStztbsYLGCQYmUhNTd6ayNu6rkTCljsx0G1;
         return var2.getValue() == TimerModule.MioEnum1078.PULSE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private TimerModule m$$mLpK5zDv50suEpOMVzrZZsfvzxPQ2V6dXMtPX0OxBjn2pMN5BfZVQuyor9TjAxjjfr4r5j1EPwsecHNWOi5gt62SkTpMX6Tuq;

      public VisibilityRule03(TimerModule var1) {
         this.m$$mLpK5zDv50suEpOMVzrZZsfvzxPQ2V6dXMtPX0OxBjn2pMN5BfZVQuyor9TjAxjjfr4r5j1EPwsecHNWOi5gt62SkTpMX6Tuq = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$mLpK5zDv50suEpOMVzrZZsfvzxPQ2V6dXMtPX0OxBjn2pMN5BfZVQuyor9TjAxjjfr4r5j1EPwsecHNWOi5gt62SkTpMX6Tuq.m$$ZBuppZ7iNciw5UDzdUNOYm2jROXMdPAxDmXn7MyA0yGEUwXdhWAicPFTtHyHRyStztbsYLGCQYmUhNTd6ayNu6rkTCljsx0G1;
         return var2.getValue() == TimerModule.MioEnum1078.PULSE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private TimerModule m$$lWKEoB7WitZWcnx6OXjgfbDqKtnlpoGZovpfV0w1AVVQqS5eKkjMO2f1eafv46O3Fi6lilEOScjcfDbHF00mXD4Co0jlv2vGu;

      public VisibilityRule04(TimerModule var1) {
         this.m$$lWKEoB7WitZWcnx6OXjgfbDqKtnlpoGZovpfV0w1AVVQqS5eKkjMO2f1eafv46O3Fi6lilEOScjcfDbHF00mXD4Co0jlv2vGu = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$lWKEoB7WitZWcnx6OXjgfbDqKtnlpoGZovpfV0w1AVVQqS5eKkjMO2f1eafv46O3Fi6lilEOScjcfDbHF00mXD4Co0jlv2vGu.m$$ZBuppZ7iNciw5UDzdUNOYm2jROXMdPAxDmXn7MyA0yGEUwXdhWAicPFTtHyHRyStztbsYLGCQYmUhNTd6ayNu6rkTCljsx0G1;
         return var2.getValue() == TimerModule.MioEnum1078.PULSE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private TimerModule m$$51otX4Lo7uO7lW1qB2TZdfGwtYHtt3j0zFMqPxKdfgQBNtkKbuYGWd967F1urQFrHh7ZTzpw9kM6iN9rgvWVqKJkhPQepORJm;

      public VisibilityRule05(TimerModule var1) {
         this.m$$51otX4Lo7uO7lW1qB2TZdfGwtYHtt3j0zFMqPxKdfgQBNtkKbuYGWd967F1urQFrHh7ZTzpw9kM6iN9rgvWVqKJkhPQepORJm = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$51otX4Lo7uO7lW1qB2TZdfGwtYHtt3j0zFMqPxKdfgQBNtkKbuYGWd967F1urQFrHh7ZTzpw9kM6iN9rgvWVqKJkhPQepORJm.m$$ZBuppZ7iNciw5UDzdUNOYm2jROXMdPAxDmXn7MyA0yGEUwXdhWAicPFTtHyHRyStztbsYLGCQYmUhNTd6ayNu6rkTCljsx0G1;
         return var2.getValue() == TimerModule.MioEnum1078.PULSE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private TimerModule m$$T7xD6FGPFS2BKB6GSYYlUT03sil136bAlnJEsZzdHZPIdxbzki7V5OGS2tRczDBGLtRZHUUcYw8FNorgAoLgwoR3oxCJYfBPy;

      public VisibilityRule06(TimerModule var1) {
         this.m$$T7xD6FGPFS2BKB6GSYYlUT03sil136bAlnJEsZzdHZPIdxbzki7V5OGS2tRczDBGLtRZHUUcYw8FNorgAoLgwoR3oxCJYfBPy = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$T7xD6FGPFS2BKB6GSYYlUT03sil136bAlnJEsZzdHZPIdxbzki7V5OGS2tRczDBGLtRZHUUcYw8FNorgAoLgwoR3oxCJYfBPy.m$$ZBuppZ7iNciw5UDzdUNOYm2jROXMdPAxDmXn7MyA0yGEUwXdhWAicPFTtHyHRyStztbsYLGCQYmUhNTd6ayNu6rkTCljsx0G1;
         return var2.getValue() == TimerModule.MioEnum1078.DISABLE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
