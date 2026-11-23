package me.mioclient;

import net.minecraft.entity.MovementType;
import net.minecraft.util.math.Vec3d;

public class MioType1362 extends MioType0065 {
   private final Vec3d m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0;
   private final Vec3d m$$JDON3zDUBOIDlcD3wv147TI9zdWF9NzU3RIVg1CLIjDlN3FMFo6Hr7qcbNXYohUSewHufbJ3kG3P0jRWBDrTcSF850wGH2LPr;
   private MovementType m$$I6Z4NikzDDVsI2104HFWZnQyPTcKD7FoBarUs4rd8ErrjOZSONgSlEq80qX5uQlyLUyGioQzNk7c4K8j1Z1tvbXlicTEzDsd0;
   private static int protectionSeed;

   public MioType1362(Vec3d var1, MovementType var2) {
      this.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0 = new Vec3d(var1.x, var1.y, var1.z);
      this.m$$JDON3zDUBOIDlcD3wv147TI9zdWF9NzU3RIVg1CLIjDlN3FMFo6Hr7qcbNXYohUSewHufbJ3kG3P0jRWBDrTcSF850wGH2LPr = var1;
      this.m$$I6Z4NikzDDVsI2104HFWZnQyPTcKD7FoBarUs4rd8ErrjOZSONgSlEq80qX5uQlyLUyGioQzNk7c4K8j1Z1tvbXlicTEzDsd0 = var2;
   }

   public Vec3d m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4() {
      return this.m$$JDON3zDUBOIDlcD3wv147TI9zdWF9NzU3RIVg1CLIjDlN3FMFo6Hr7qcbNXYohUSewHufbJ3kG3P0jRWBDrTcSF850wGH2LPr;
   }

   public void setVelocity(Vec3d var1) {
      MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         this.m$$JDON3zDUBOIDlcD3wv147TI9zdWF9NzU3RIVg1CLIjDlN3FMFo6Hr7qcbNXYohUSewHufbJ3kG3P0jRWBDrTcSF850wGH2LPr, var1.x, var1.y, var1.z
      );
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(double var1, double var3) {
      this.setVelocity(new Vec3d(var1, this.m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb(), var3));
   }

   public double m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms() {
      return this.m$$JDON3zDUBOIDlcD3wv147TI9zdWF9NzU3RIVg1CLIjDlN3FMFo6Hr7qcbNXYohUSewHufbJ3kG3P0jRWBDrTcSF850wGH2LPr.x;
   }

   public double m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb() {
      return this.m$$JDON3zDUBOIDlcD3wv147TI9zdWF9NzU3RIVg1CLIjDlN3FMFo6Hr7qcbNXYohUSewHufbJ3kG3P0jRWBDrTcSF850wGH2LPr.y;
   }

   public void setY(double var1) {
      this.setVelocity(
         new Vec3d(
            this.m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms(),
            var1,
            this.m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj()
         )
      );
   }

   public double m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj() {
      return this.m$$JDON3zDUBOIDlcD3wv147TI9zdWF9NzU3RIVg1CLIjDlN3FMFo6Hr7qcbNXYohUSewHufbJ3kG3P0jRWBDrTcSF850wGH2LPr.z;
   }

   public MovementType m$$UHKZaPDY9CQfEX6F7061E0FFUaaQNRasb2UUPLoqe2IKrL8YpFjXHTSQOqZqX8QBndSiXQ8mw9idtodYluaglGP99mgIVyp8D() {
      return this.m$$I6Z4NikzDDVsI2104HFWZnQyPTcKD7FoBarUs4rd8ErrjOZSONgSlEq80qX5uQlyLUyGioQzNk7c4K8j1Z1tvbXlicTEzDsd0;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MovementType var1) {
      this.m$$I6Z4NikzDDVsI2104HFWZnQyPTcKD7FoBarUs4rd8ErrjOZSONgSlEq80qX5uQlyLUyGioQzNk7c4K8j1Z1tvbXlicTEzDsd0 = var1;
   }

   public Vec3d m$$sTYmZS8mDC1fhCRoxXtVxAxA6q29egS5n6qK5erZTXlMJOYLcB0aDmGOwpvWcZmmj9ITxbBQb3wYJ54kCQ4amONF7PDqbTWLF() {
      return this.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0;
   }
}
