package me.mioclient;

import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerAbilities.Packed;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;

public class FlightModule extends Module {
   private MioType0042 m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
   private MioType0042 m$$JvjdfKmbk64GhxztG7cXfon9t9NxkdnXuJuMi0LmjEQfTjBgkiXrp1KAnJFA3LbB7JByAnQ3RbrQk07yVHQ9gZT7rmyqIupe0;
   private MioType0042 m$$ODr2NA7ETkIj1LJp9imqWrSRMocKB2nNUCpeMRZ0WK9Rokz19uUkjUrZGpludT8vJ7PlpReHHFiV8IWjJR5sjpE6w6eezUNb1;
   private MioType0042 m$$59bnziuWMlCgV3UfzAX8AS23uipczL6AVgniMRDQfxH0m6yZZ5jKLgM1eBKrm4PQjBoj8mb0wWPZz6D450rqQtHusfp7I5DPm;
   private MioType0042 m$$VWvesFlEPa8j7slpmATfIllpZn4SMhR7ZO4prn0MyX7WfDw3cZsHKUTp5phqwSnlhkqKLYe3voVcoD30qcdAXAKEdCHjwb1nT;
   public MioType0042 m$$iaGDrN9nbZHDZbwwGiKnruOcRNrsA3ikagNAzravyjA3y58w1gQtweUHTqQrjFC4efkSOYRiZNj5GMiBhfFCriPT4Ql49oVav;
   public MioType0042 m$$xR7a2WIyuSeqEcj2dLCHcj3WK1EICIGiRhRvgh1nJLvHhdJbiK60xY7X8mklOoIm2a8w1ok4bjjMtynhQRi3LfJ0sGa7w76ai;
   public MioType0042 m$$EuExaEsNeZDaOxlVDKHcKYMvgkyZaFI0DjbbgslQlgf3E8EreJetpxAa2Jpc8F6bhMqtxjQMdxvPfTquqSUH7xLxvE7eXTE8K;
   private Packed m$$hRSkeOKYBFTDzuY09Zv6Je2EDtXQZ9XqLDyNPFO96DgqdINEYtFxDp6nm7zAp2lgkNdlIDULpXUmjQoVQyQLqicasj4HjRHwG;
   private long m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i;

   public FlightModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      FlightModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var10000 = this.m$$ODr2NA7ETkIj1LJp9imqWrSRMocKB2nNUCpeMRZ0WK9Rokz19uUkjUrZGpludT8vJ7PlpReHHFiV8IWjJR5sjpE6w6eezUNb1;
      Predicate var10001 = var1x -> {
         MioType0042 var2x = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
         return var2x.getValue() == FlightModule.MioEnum1280.STATIC;
      };
      int var4 = 462569197;
      Predicate<Float> lambdaLocal3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal3, var4);
      var10000 = this.m$$59bnziuWMlCgV3UfzAX8AS23uipczL6AVgniMRDQfxH0m6yZZ5jKLgM1eBKrm4PQjBoj8mb0wWPZz6D450rqQtHusfp7I5DPm;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
         return var2x.getValue() == FlightModule.MioEnum1280.STATIC;
      };
      int var7 = 462569197;
      Predicate<Float> lambdaLocal6 = var10001;
      MioType0042 var5 = var10000;
      var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal6, var7);
      var10000 = this.m$$VWvesFlEPa8j7slpmATfIllpZn4SMhR7ZO4prn0MyX7WfDw3cZsHKUTp5phqwSnlhkqKLYe3voVcoD30qcdAXAKEdCHjwb1nT;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
         return var2x.getValue() == FlightModule.MioEnum1280.STATIC;
      };
      int var10 = 462569197;
      Predicate<Boolean> lambdaLocal9 = var10001;
      MioType0042 var8 = var10000;
      var8.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal9, var10);
      var10000 = this.m$$iaGDrN9nbZHDZbwwGiKnruOcRNrsA3ikagNAzravyjA3y58w1gQtweUHTqQrjFC4efkSOYRiZNj5GMiBhfFCriPT4Ql49oVav;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
         return var2x.getValue() != FlightModule.MioEnum1280.JETPACK;
      };
      int var13 = 462569197;
      Predicate<Boolean> lambdaLocal12 = var10001;
      MioType0042 var11 = var10000;
      var11.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal12, var13);
      var10000 = this.m$$xR7a2WIyuSeqEcj2dLCHcj3WK1EICIGiRhRvgh1nJLvHhdJbiK60xY7X8mklOoIm2a8w1ok4bjjMtynhQRi3LfJ0sGa7w76ai;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
         return var2x.getValue() != FlightModule.MioEnum1280.JETPACK;
      };
      int var16 = 462569197;
      Predicate<Float> lambdaLocal15 = var10001;
      MioType0042 var14 = var10000;
      var14.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal15, var16);
      var10000 = this.m$$EuExaEsNeZDaOxlVDKHcKYMvgkyZaFI0DjbbgslQlgf3E8EreJetpxAa2Jpc8F6bhMqtxjQMdxvPfTquqSUH7xLxvE7eXTE8K;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
         return var2x.getValue() != FlightModule.MioEnum1280.JETPACK;
      };
      int var19 = 462569197;
      Predicate<Float> lambdaLocal18 = var10001;
      MioType0042 var17 = var10000;
      var17.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal18, var19);
      var10000 = this.m$$VWvesFlEPa8j7slpmATfIllpZn4SMhR7ZO4prn0MyX7WfDw3cZsHKUTp5phqwSnlhkqKLYe3voVcoD30qcdAXAKEdCHjwb1nT;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
         return var2x.getValue() != FlightModule.MioEnum1280.JETPACK;
      };
      int var22 = 462569197;
      Predicate<Boolean> lambdaLocal21 = var10001;
      MioType0042 var20 = var10000;
      var20.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal21, var22);
      int var24 = -1541090080;
      MioType0042 var23 = this.m$$JvjdfKmbk64GhxztG7cXfon9t9NxkdnXuJuMi0LmjEQfTjBgkiXrp1KAnJFA3LbB7JByAnQ3RbrQk07yVHQ9gZT7rmyqIupe0;
      var23.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(var24);
      int var26 = -1541090080;
      MioType0042 var25 = this.m$$ODr2NA7ETkIj1LJp9imqWrSRMocKB2nNUCpeMRZ0WK9Rokz19uUkjUrZGpludT8vJ7PlpReHHFiV8IWjJR5sjpE6w6eezUNb1;
      var25.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(var26);
      var10000 = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
      Runnable var28 = () -> {
         FlightModule var1x = this;
         if (var1x.isToggled()) {
            MioType0042 var2x = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
            if (var2x.getValue() == FlightModule.MioEnum1280.VANILLA) {
               int var4x = 2089033058;
               FlightModule var3x = this;
               var3x.m$$aJZG3GjwjobrxPHC6KZYXl3BHkU0y282gZJH5bgy4md0knPwRM8sNTwfiJ32hvEsSxRigjgSLcl1xZmjPRMld3GWc2O6Tlfw0(var4x);
            } else {
               int var6x = -1194996364;
               FlightModule var5x = this;
               var5x.m$$UylM3Rab7EDrfsAGKA29dZPx9p7WiIgKaSyUC6V3iKSJHeeGbF7bASzipIevilyLVOsqNnk1Y4VYZUMaUJxr9z6lflcv4Anyk(var6x);
            }
         }
      };
      MioType0042 var27 = var10000;
      var27.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var28);
   }

   @Override
   public String getInfo() {
      try {
         MioType0042 var2 = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
         return MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var2.getValue());
      } catch (Exception var3) {
         return null;
      }
   }

   @Override
   public void onEnable() {
      MioType0042 var1 = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
      if (var1.getValue() == FlightModule.MioEnum1280.VANILLA) {
         int var3 = 2089033058;
         FlightModule var2 = this;
         var2.m$$aJZG3GjwjobrxPHC6KZYXl3BHkU0y282gZJH5bgy4md0knPwRM8sNTwfiJ32hvEsSxRigjgSLcl1xZmjPRMld3GWc2O6Tlfw0(var3);
      }

      this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
   }

   @Override
   public void onDisable() {
      FlightModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioType0042 var2 = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
         if (var2.getValue() == FlightModule.MioEnum1280.VANILLA) {
            int var4 = -1194996364;
            FlightModule var3 = this;
            var3.m$$UylM3Rab7EDrfsAGKA29dZPx9p7WiIgKaSyUC6V3iKSJHeeGbF7bASzipIevilyLVOsqNnk1Y4VYZUMaUJxr9z6lflcv4Anyk(var4);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0515 var1) {
      MioType0042 var2 = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
      FlightModule.MioEnum1280 var10000 = (FlightModule.MioEnum1280)var2.getValue();
      MioType0515 var5 = var1;
      FlightModule var4 = this;
      FlightModule.MioEnum1280 var3 = var10000;
      var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var1) {
      int var4 = -1661869041;
      if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var4)) {
         this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
      }

      MioType0042 var5 = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
      FlightModule.MioEnum1280 var10000 = (FlightModule.MioEnum1280)var5.getValue();
      MioType1362 var8 = var1;
      FlightModule var7 = this;
      FlightModule.MioEnum1280 var6 = var10000;
      var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8);
      MioType0042 var9 = this.m$$VWvesFlEPa8j7slpmATfIllpZn4SMhR7ZO4prn0MyX7WfDw3cZsHKUTp5phqwSnlhkqKLYe3voVcoD30qcdAXAKEdCHjwb1nT;
      Boolean var10 = (Boolean)var9.getValue();
      if (var10) {
         ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var11).isOnGround()) {
            return;
         }

         long var12 = 4585925428558828667L;
         double var2 = 0.04;
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age % 2 == 0) {
            var2 = -0.04;
         }

         MioType1362 var14 = var1;
         double var16 = var14.m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb() + var2;
         MioType1362 var15 = var1;
         var15.setY(var16);
         ClientPlayerEntity var18;
         ClientPlayerEntity var28 = var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10001 = ((Entity)var18).getVelocity();
         double var24 = 0.0;
         double var22 = var2;
         double var20 = 0.0;
         Vec3d var19 = var10001;
         Vec3d var27 = var19.add(var20, var22, var24);
         ClientPlayerEntity var26 = var28;
         ((Entity)var26).setVelocity(var27);
      }
   }

   @MioContract0703
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket) {
         this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
      }
   }

   protected double m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4(int var1) {
      MioType0042 var2 = this.m$$iaGDrN9nbZHDZbwwGiKnruOcRNrsA3ikagNAzravyjA3y58w1gQtweUHTqQrjFC4efkSOYRiZNj5GMiBhfFCriPT4Ql49oVav;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         MioType0042 var4 = this.m$$gbty9a2yBPgkg2W1SVM4Wn89Ai5lJFgZMhbCtryX2yktAnroxgIYzE11SDN9AF8C3gCUgStQDuZeEMkqhOpJTzKyd49XT12ed;
         if (var4.getValue() != FlightModule.MioEnum1280.JETPACK) {
            MioType0042 var5 = this.m$$JvjdfKmbk64GhxztG7cXfon9t9NxkdnXuJuMi0LmjEQfTjBgkiXrp1KAnJFA3LbB7JByAnQ3RbrQk07yVHQ9gZT7rmyqIupe0;
            Float var6 = (Float)var5.getValue();
            double var10000 = var6.floatValue();
            MioType0042 var7 = this.m$$xR7a2WIyuSeqEcj2dLCHcj3WK1EICIGiRhRvgh1nJLvHhdJbiK60xY7X8mklOoIm2a8w1ok4bjjMtynhQRi3LfJ0sGa7w76ai;
            Float var8 = (Float)var7.getValue();
            double var10001 = var8.floatValue();
            MioType0042 var9 = this.m$$EuExaEsNeZDaOxlVDKHcKYMvgkyZaFI0DjbbgslQlgf3E8EreJetpxAa2Jpc8F6bhMqtxjQMdxvPfTquqSUH7xLxvE7eXTE8K;
            Float var10 = (Float)var9.getValue();
            double var10002 = var10.floatValue();
            long var17 = this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i;
            double var15 = var10002;
            double var13 = var10001;
            double var11 = var10000;
            return MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var13, var15, var17);
         }
      }

      MioType0042 var19 = this.m$$JvjdfKmbk64GhxztG7cXfon9t9NxkdnXuJuMi0LmjEQfTjBgkiXrp1KAnJFA3LbB7JByAnQ3RbrQk07yVHQ9gZT7rmyqIupe0;
      Float var20 = (Float)var19.getValue();
      return var20.floatValue();
   }

   private void m$$aJZG3GjwjobrxPHC6KZYXl3BHkU0y282gZJH5bgy4md0knPwRM8sNTwfiJ32hvEsSxRigjgSLcl1xZmjPRMld3GWc2O6Tlfw0(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerAbilities var3 = ((PlayerEntity)var2).getAbilities();
      this.m$$hRSkeOKYBFTDzuY09Zv6Je2EDtXQZ9XqLDyNPFO96DgqdINEYtFxDp6nm7zAp2lgkNdlIDULpXUmjQoVQyQLqicasj4HjRHwG = var3.pack();
   }

   private void m$$UylM3Rab7EDrfsAGKA29dZPx9p7WiIgKaSyUC6V3iKSJHeeGbF7bASzipIevilyLVOsqNnk1Y4VYZUMaUJxr9z6lflcv4Anyk(int var1) {
      if (this.m$$hRSkeOKYBFTDzuY09Zv6Je2EDtXQZ9XqLDyNPFO96DgqdINEYtFxDp6nm7zAp2lgkNdlIDULpXUmjQoVQyQLqicasj4HjRHwG != null) {
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerAbilities var10000 = ((PlayerEntity)var2).getAbilities();
         Packed var4 = this.m$$hRSkeOKYBFTDzuY09Zv6Je2EDtXQZ9XqLDyNPFO96DgqdINEYtFxDp6nm7zAp2lgkNdlIDULpXUmjQoVQyQLqicasj4HjRHwG;
         PlayerAbilities var3 = var10000;
         var3.unpack(var4);
         this.m$$hRSkeOKYBFTDzuY09Zv6Je2EDtXQZ9XqLDyNPFO96DgqdINEYtFxDp6nm7zAp2lgkNdlIDULpXUmjQoVQyQLqicasj4HjRHwG = null;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Flight";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to fly using magic.";
   }

   public enum MioEnum1280 implements MioContract1193 {
      VANILLA("Vanilla") {
         private static final long a = -1823174460396258930L;

         @Override
         public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(FlightModule var1, MioType1362 var2) {
            ClientPlayerEntity var3 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((PlayerEntity)var3).getAbilities().flying = true;
            ClientPlayerEntity var4 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerAbilities var10000 = ((PlayerEntity)var4).getAbilities();
            int var6 = (int)a;
            FlightModule var5 = var1;
            float var8 = (float)(var5.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4(var6) * 0.05F);
            PlayerAbilities var7 = var10000;
            var7.setFlySpeed(var8);
         }
      },
      STATIC("Static") {
         private int m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK;

         @Override
         public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(FlightModule var1, MioType1362 var2) {
            MioType0042 var6 = var1.m$$ODr2NA7ETkIj1LJp9imqWrSRMocKB2nNUCpeMRZ0WK9Rokz19uUkjUrZGpludT8vJ7PlpReHHFiV8IWjJR5sjpE6w6eezUNb1;
            Float var7 = (Float)var6.getValue();
            double var3 = var7.floatValue();
            PlayerInput var8 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
               .player
               .input
               .playerInput;
            if (var8.jump()) {
               this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK++;
               MioType0042 var9 = var1.m$$VWvesFlEPa8j7slpmATfIllpZn4SMhR7ZO4prn0MyX7WfDw3cZsHKUTp5phqwSnlhkqKLYe3voVcoD30qcdAXAKEdCHjwb1nT;
               Boolean var10 = (Boolean)var9.getValue();
               if (var10) {
                  if (this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK >= 17) {
                     var3 = -0.15;
                  }

                  if (this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK >= 21) {
                     this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK = 0;
                  }
               }

               double var12 = var3;
               MioType1362 var11 = var2;
               var11.setY(var12);
               ClientPlayerEntity var14;
               ClientPlayerEntity var10000 = var14 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                  .player;
               Vec3d var10001 = ((Entity)var14).getVelocity();
               double var17 = var3;
               Axis var16 = Axis.Y;
               Vec3d var15 = var10001;
               Vec3d var20 = var15.withAxis(var16, var17);
               ClientPlayerEntity var19 = var10000;
               ((Entity)var19).setVelocity(var20);
            } else {
               PlayerInput var21 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                  .player
                  .input
                  .playerInput;
               if (var21.sneak()) {
                  double var23 = -var3;
                  MioType1362 var22 = var2;
                  var22.setY(var23);
                  ClientPlayerEntity var25;
                  ClientPlayerEntity var76 = var25 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                     .player;
                  Vec3d var81 = ((Entity)var25).getVelocity();
                  double var28 = -var3;
                  Axis var27 = Axis.Y;
                  Vec3d var26 = var81;
                  Vec3d var31 = var26.withAxis(var27, var28);
                  ClientPlayerEntity var30 = var76;
                  ((Entity)var30).setVelocity(var31);
               } else {
                  ClientPlayerEntity var32 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                     .player;
                  double var77;
                  if (((Entity)var32).isOnGround()) {
                     ClientPlayerEntity var33 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                        .player;
                     var77 = ((Entity)var33).getVelocity().y;
                  } else {
                     var77 = 0.0;
                  }

                  float var5 = (float)var77;
                  double var35 = var5;
                  MioType1362 var34 = var2;
                  var34.setY(var35);
                  ClientPlayerEntity var37;
                  ClientPlayerEntity var78 = var37 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                     .player;
                  Vec3d var82 = ((Entity)var37).getVelocity();
                  double var40 = var5;
                  Axis var39 = Axis.Y;
                  Vec3d var38 = var82;
                  Vec3d var43 = var38.withAxis(var39, var40);
                  ClientPlayerEntity var42 = var78;
                  ((Entity)var42).setVelocity(var43);
                  if (!MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.verticalCollision
                     )
                   {
                     MioType0042 var44 = var1.m$$59bnziuWMlCgV3UfzAX8AS23uipczL6AVgniMRDQfxH0m6yZZ5jKLgM1eBKrm4PQjBoj8mb0wWPZz6D450rqQtHusfp7I5DPm;
                     Float var45 = (Float)var44.getValue();
                     if (var45 != 0.0F) {
                        ClientPlayerEntity var46;
                        ClientPlayerEntity var79 = var46 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                           .player;
                        var82 = ((Entity)var46).getVelocity();
                        MioType0042 var47 = var1.m$$59bnziuWMlCgV3UfzAX8AS23uipczL6AVgniMRDQfxH0m6yZZ5jKLgM1eBKrm4PQjBoj8mb0wWPZz6D450rqQtHusfp7I5DPm;
                        Float var48 = (Float)var47.getValue();
                        double var10003 = -var48;
                        double var54 = 0.0;
                        double var52 = var10003;
                        double var50 = 0.0;
                        Vec3d var49 = var82;
                        Vec3d var57 = var49.add(var50, var52, var54);
                        ClientPlayerEntity var56 = var79;
                        ((Entity)var56).setVelocity(var57);
                        ClientPlayerEntity var58 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                           .player;
                        double var60 = ((Entity)var58).getVelocity().y;
                        MioType1362 var59 = var2;
                        var59.setY(var60);
                     }
                  }
               }
            }

            int var63 = -461096562;
            FlightModule var62 = var1;
            double var65 = var62.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4(var63);
            MioType1362 var64 = var2;
            double[] var75 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var64, var65);
            ClientPlayerEntity var80 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var84 = var75[0];
            ClientPlayerEntity var67 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var73 = var75[1];
            double var71 = ((Entity)var67).getVelocity().y;
            double var69 = var84;
            ClientPlayerEntity var68 = var80;
            ((Entity)var68).setVelocity(var69, var71, var73);
         }

         private static CrashException a(CrashException var0) {
            return var0;
         }
      },
      JETPACK("JetPack") {
         private static final long a = -6736527758945142386L;

         @Override
         public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(FlightModule var1, MioType0515 var2) {
            PlayerInput var3 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
               .player
               .input
               .playerInput;
            if (var3.jump()) {
               ClientPlayerEntity var4;
               ClientPlayerEntity var10000 = var4 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                  .player;
               Vec3d var10001 = ((Entity)var4).getVelocity();
               int var6 = (int)a;
               FlightModule var5 = var1;
               double var10003 = var5.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4(var6) * 0.1;
               double var12 = 0.0;
               double var10 = var10003;
               double var8 = 0.0;
               Vec3d var7 = var10001;
               Vec3d var15 = var7.add(var8, var10, var12);
               ClientPlayerEntity var14 = var10000;
               ((Entity)var14).setVelocity(var15);
            }
         }

         private static CrashException a(CrashException var0) {
            return var0;
         }
      },
      SOURCE("Source") {
         @Override
         public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(FlightModule var1, MioType1362 var2) {
            int var6 = -461096562;
            FlightModule var5 = var1;
            double var3 = var5.m$$eVEM3sIXRSgIzhdkkPDMWgL3bWjCyvT4LyKwSSMHBNlxKxlkiknlSoNleXCeNTBZIRmnH4QXtRDU4zNbECTYR1G5qYxl9EzD4(var6);
            double var8 = var3;
            MioType1362 var7 = var2;
            MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8);
            int var10 = -1661869041;
            if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var10)) {
               float var11 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                  .player
                  .input
                  .movementVector
                  .y;
               double var10001 = -Math.signum(var11);
               ClientPlayerEntity var12 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var13 = ((Entity)var12).getPitch();
               double var15 = Math.toRadians(var13);
               double var18 = var10001 * Math.sin(var15) * var3;
               MioType1362 var17 = var2;
               var17.setY(var18);
            } else {
               double var21 = 0.0;
               MioType1362 var20 = var2;
               var20.setY(var21);
            }
         }

         private static CrashException a(CrashException var0) {
            return var0;
         }
      };

      private final String m$$B7udymaQdARlwspFep7Rx3wsYI9I03deXFncoBmkkRr3W4UNKycrrtrz7SBcKGx4O37NeodAzVtA0ubuGVJIKEQ2NQKlaCUUg;

      MioEnum1280(String var3) {
         this.m$$B7udymaQdARlwspFep7Rx3wsYI9I03deXFncoBmkkRr3W4UNKycrrtrz7SBcKGx4O37NeodAzVtA0ubuGVJIKEQ2NQKlaCUUg = var3;
      }

      @Override
      public String getName() {
         return this.m$$B7udymaQdARlwspFep7Rx3wsYI9I03deXFncoBmkkRr3W4UNKycrrtrz7SBcKGx4O37NeodAzVtA0ubuGVJIKEQ2NQKlaCUUg;
      }

      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(FlightModule var1, MioType0515 var2) {
      }

      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(FlightModule var1, MioType1362 var2) {
      }

      // $VF: synthetic method
      private static FlightModule.MioEnum1280[] m$$T0vBXwLZ9OazQLMFasw2oF5L34aApOFmc2aMq4nn4a99qoEfyw2fu1IFJ71gSwwe5kNZggngdT7t8WrzpP3VPwDhn9b76ac8z() {
         return new FlightModule.MioEnum1280[]{VANILLA, STATIC, JETPACK, SOURCE};
      }
   }
}
