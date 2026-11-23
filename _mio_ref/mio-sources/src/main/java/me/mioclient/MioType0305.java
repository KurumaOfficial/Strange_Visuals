package me.mioclient;

import java.util.function.Supplier;
import net.minecraft.client.util.math.MatrixStack;

public class MioType0305 extends MioType0051 {
   private MioType1014 m$$Ys9379I2nKTkkVe35Wj9uIpR6gGiR4Of4QquiUAOnDgJC8V7p8ARfvtpIqJstFpCNWW5ezsNSDMBu65XRhE08ucTYoFGGQUfu = new MioType1041(this, 0);
   private MioEnum0487 m$$OEoSactMxxHzBQRIJyKPsaflZUiPWrahdtDyqggSBHw2mqPjzQqMzbLx3tjnPZhq28HLprJiemSuaCgaF3YXHE6mfi2hYYmbg = MioEnum0487.TETRIS;
   private boolean m$$4JT1hNrnkS1f3w6V9uAMtr4yyuZiygn5M4QwHJqGOQYAKkx6b7HcvDxO56gRilcYKkqA8Q89LaTKFROO4Ur0tVLqSCr1ktr1p;

   public MioType0305() {
      super("Game");
      this.m$$Q9Ys5e0ocdIuRR11xUuS32Y66feupiGGjAVxAaB9nVuU3EZ2FFOCsoZZ6hzPkEg2WM11UiaGY6GmWGT5W74dnDweGWmUyOJ88
         .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(false, 522785955);
      this.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(false, 1348278176);
      this.m$$kq3vx9T5Cge1WtcAHr7LfQs28dEcyL1ofbzFQSF7XjgtGjIeh2On84bOTeemO8nSY7uAmLCfLWje2FonH8zCgr8PvAOzlVjR2(-1922099743);
      this.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
         this.m$$Ys9379I2nKTkkVe35Wj9uIpR6gGiR4Of4QquiUAOnDgJC8V7p8ARfvtpIqJstFpCNWW5ezsNSDMBu65XRhE08ucTYoFGGQUfu, -721155015
      );
      this.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
         new MioType0695(
            this, (Supplier<String>)() -> this.m$$OEoSactMxxHzBQRIJyKPsaflZUiPWrahdtDyqggSBHw2mqPjzQqMzbLx3tjnPZhq28HLprJiemSuaCgaF3YXHE6mfi2hYYmbg.getName()
         ) {
            @Override
            public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
               super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5);
               if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3) && var5 == 0) {
                  MioType0305.this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     MioEnum0487.values()[(
                           MioType0305.this.m$$OEoSactMxxHzBQRIJyKPsaflZUiPWrahdtDyqggSBHw2mqPjzQqMzbLx3tjnPZhq28HLprJiemSuaCgaF3YXHE6mfi2hYYmbg.ordinal() + 1
                        )
                        % MioEnum0487.values().length]
                  );
               }
            }
         },
         -721155015
      );
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum0487 var1) {
      MioType1014 var2 = switch (MioTypeEnumSwitches4.m$$VOZjByGjxvowGsA2ADmhtVbCOyyNwkmrjKwZZSi8haBZGvKrvV0FMXmRnTnFxNEphRUVQklYFmbvAbAao7sGzptre8AkGUSoA[var1.ordinal()]) {
         case 1 -> new MioType1041(this, 0);
         case 2 -> new MioType1406(this, 0);
         case 3 -> new MioType1577(this, MioEnum0921.EASY);
         default -> throw new MatchException(null, null);
      };
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum0487 var1, MioType1014 var2) {
      this.m$$OEoSactMxxHzBQRIJyKPsaflZUiPWrahdtDyqggSBHw2mqPjzQqMzbLx3tjnPZhq28HLprJiemSuaCgaF3YXHE6mfi2hYYmbg = var1;
      this.m$$Ys9379I2nKTkkVe35Wj9uIpR6gGiR4Of4QquiUAOnDgJC8V7p8ARfvtpIqJstFpCNWW5ezsNSDMBu65XRhE08ucTYoFGGQUfu = var2;
      this.m$$4JT1hNrnkS1f3w6V9uAMtr4yyuZiygn5M4QwHJqGOQYAKkx6b7HcvDxO56gRilcYKkqA8Q89LaTKFROO4Ur0tVLqSCr1ktr1p = true;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
      if (this.m$$4JT1hNrnkS1f3w6V9uAMtr4yyuZiygn5M4QwHJqGOQYAKkx6b7HcvDxO56gRilcYKkqA8Q89LaTKFROO4Ur0tVLqSCr1ktr1p) {
         synchronized (this.m$$YybeJiXPZ67sE6CDj5juEocU09gpWzIZQoqbJJAVJ0Z3G00TnAYAE84ToynLbQxbnKFzhpJ2UggUH4r5rqcw5KCXuhqFB9Vmc) {
            this.m$$YybeJiXPZ67sE6CDj5juEocU09gpWzIZQoqbJJAVJ0Z3G00TnAYAE84ToynLbQxbnKFzhpJ2UggUH4r5rqcw5KCXuhqFB9Vmc
               .set(0, this.m$$Ys9379I2nKTkkVe35Wj9uIpR6gGiR4Of4QquiUAOnDgJC8V7p8ARfvtpIqJstFpCNWW5ezsNSDMBu65XRhE08ucTYoFGGQUfu);
         }

         this.m$$4JT1hNrnkS1f3w6V9uAMtr4yyuZiygn5M4QwHJqGOQYAKkx6b7HcvDxO56gRilcYKkqA8Q89LaTKFROO4Ur0tVLqSCr1ktr1p = false;
      }
   }

   @Override
   public int m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo() {
      return this.m$$Ys9379I2nKTkkVe35Wj9uIpR6gGiR4Of4QquiUAOnDgJC8V7p8ARfvtpIqJstFpCNWW5ezsNSDMBu65XRhE08ucTYoFGGQUfu instanceof MioType1577 var1
         ? var1.m$$RT6MCnsS01r7pcrKqxdwcowN66qULRK5BhwKlFBZmsaHVWHOLLETWAsaJxbZkUSfLplSAWoY8A808gvFahrOdjkB3HnFhGfoV(1711487856)
         : 110;
   }
}
