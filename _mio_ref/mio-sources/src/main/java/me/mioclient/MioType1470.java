package me.mioclient;

import net.minecraft.client.input.Input;
import net.minecraft.util.math.Vec2f;

public class MioType1470 extends MioType0065 {
   private final Input m$$yJ2fMie2GMSsreaBAtATYuRGBHFklZiD8PF6WvNmvSEV8HDwFbuqxeNO9cB37wbOk6bjgiXL3SoZq6HjmrP8XXjaZbKp8jGCf;
   private static int protectionSeed;

   public MioType1470(Input var1) {
      this.m$$yJ2fMie2GMSsreaBAtATYuRGBHFklZiD8PF6WvNmvSEV8HDwFbuqxeNO9cB37wbOk6bjgiXL3SoZq6HjmrP8XXjaZbKp8jGCf = var1;
   }

   public Input m$$hj5oyKTZFzggN0KaFF0r24SH0jWRq33IpInpLwM69svQenG6ybdNhzrLPJM0YhlUtpzSxzQcnW8dZTR6YnMFhrWa698wr3sqq() {
      return this.m$$yJ2fMie2GMSsreaBAtATYuRGBHFklZiD8PF6WvNmvSEV8HDwFbuqxeNO9cB37wbOk6bjgiXL3SoZq6HjmrP8XXjaZbKp8jGCf;
   }

   public void reset() {
      MioType0172.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         this.m$$yJ2fMie2GMSsreaBAtATYuRGBHFklZiD8PF6WvNmvSEV8HDwFbuqxeNO9cB37wbOk6bjgiXL3SoZq6HjmrP8XXjaZbKp8jGCf
      );
      this.m$$yJ2fMie2GMSsreaBAtATYuRGBHFklZiD8PF6WvNmvSEV8HDwFbuqxeNO9cB37wbOk6bjgiXL3SoZq6HjmrP8XXjaZbKp8jGCf.movementVector = Vec2f.ZERO;
   }

   public static class MioType1471 extends MioType1470 {
      private static int protectionSeed;

      public MioType1471(Input var1) {
         super(var1);
      }
   }
}
