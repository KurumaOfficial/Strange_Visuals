package me.mioclient;

import java.util.function.Function;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;

public class MioType1456 {
   private float m$$BjrKwy8dZu7FyeWmA1w0EC1yfBniTONKRiLu00G4AWIWxP3XaXkp7rHlUwKUrczMVNMAmPRUYkOiPM3guZU3t6LxEweYhpv2x;
   private float m$$8IuUNBBSbN8SFrmntq7LIcjAGD5lD2MT2K7DzHaDV1BUCts4MfIA8uCcD1rs2PaxqzGVfgJtrm8DunPze6b4Oswhcv2giLaAF;
   private long m$$XZgnAK3ZM7W796t8e8rh4C2tAqWIdrh0dQYxQm6T3yjpIwuLVOZgO9NwpscJC4nIGMNjgPiEmE9229I8eORfkCio3bcnp1Xi1;
   private long m$$7AyUO77k0shnHcW55kXtckSA8tANrauaicW8XIn7TpOMefMF7yQY1k6Y5rDoPKCH9pe4Pik9Rci1yifPfNOJfuYK3zHdRGLWv;

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(float var1, long var2) {
      if (this.m$$8IuUNBBSbN8SFrmntq7LIcjAGD5lD2MT2K7DzHaDV1BUCts4MfIA8uCcD1rs2PaxqzGVfgJtrm8DunPze6b4Oswhcv2giLaAF != var1) {
         int var5 = -87863182;
         MioType1456 var4 = this;
         this.m$$BjrKwy8dZu7FyeWmA1w0EC1yfBniTONKRiLu00G4AWIWxP3XaXkp7rHlUwKUrczMVNMAmPRUYkOiPM3guZU3t6LxEweYhpv2x = var4.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(
            var5
         );
         this.m$$8IuUNBBSbN8SFrmntq7LIcjAGD5lD2MT2K7DzHaDV1BUCts4MfIA8uCcD1rs2PaxqzGVfgJtrm8DunPze6b4Oswhcv2giLaAF = var1;
         this.m$$XZgnAK3ZM7W796t8e8rh4C2tAqWIdrh0dQYxQm6T3yjpIwuLVOZgO9NwpscJC4nIGMNjgPiEmE9229I8eORfkCio3bcnp1Xi1 = System.currentTimeMillis() + var2;
         this.m$$7AyUO77k0shnHcW55kXtckSA8tANrauaicW8XIn7TpOMefMF7yQY1k6Y5rDoPKCH9pe4Pik9Rci1yifPfNOJfuYK3zHdRGLWv = var2;
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(boolean var1, long var2) {
      float var10001;
      if (var1) {
         int var4 = 1065353216;
         var10001 = 1.0F;
      } else {
         var10001 = 0.0F;
      }

      long var7 = var2;
      float var6 = var10001;
      MioType1456 var5 = this;
      var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
   }

   public void m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(float var1, int var2) {
      long var5 = 0L;
      float var4 = var1;
      MioType1456 var3 = this;
      var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
   }

   public float m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(int var1) {
      if (System.currentTimeMillis() > this.m$$XZgnAK3ZM7W796t8e8rh4C2tAqWIdrh0dQYxQm6T3yjpIwuLVOZgO9NwpscJC4nIGMNjgPiEmE9229I8eORfkCio3bcnp1Xi1) {
         return this.m$$8IuUNBBSbN8SFrmntq7LIcjAGD5lD2MT2K7DzHaDV1BUCts4MfIA8uCcD1rs2PaxqzGVfgJtrm8DunPze6b4Oswhcv2giLaAF;
      }

      int var2 = 1894926782;
      int var10000 = (Integer.reverseBytes(var2) ^ var1 - 37) + 43 << 16;
      int var3 = 1894926782;
      int var4 = (var10000 | (Integer.reverseBytes(var3) ^ var1 - 37) + 43 >>> 16) ^ 107496822;
      int var5 = Integer.reverse(var4) - 37;
      float var14 = Float.intBitsToFloat(var5);
      float var10001 = (float)(
         this.m$$XZgnAK3ZM7W796t8e8rh4C2tAqWIdrh0dQYxQm6T3yjpIwuLVOZgO9NwpscJC4nIGMNjgPiEmE9229I8eORfkCio3bcnp1Xi1 - System.currentTimeMillis()
      );
      long var8 = 1L;
      long var6 = this.m$$7AyUO77k0shnHcW55kXtckSA8tANrauaicW8XIn7TpOMefMF7yQY1k6Y5rDoPKCH9pe4Pik9Rci1yifPfNOJfuYK3zHdRGLWv;
      var10001 /= (float)Math.max(var6, var8);
      int var10 = (1065418750 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
      float var13 = Float.intBitsToFloat(var10);
      float var12 = 0.0F;
      float var11 = var10001;
      return (var14 - MathHelper.clamp(var11, var12, var13))
            * (
               this.m$$8IuUNBBSbN8SFrmntq7LIcjAGD5lD2MT2K7DzHaDV1BUCts4MfIA8uCcD1rs2PaxqzGVfgJtrm8DunPze6b4Oswhcv2giLaAF
                  - this.m$$BjrKwy8dZu7FyeWmA1w0EC1yfBniTONKRiLu00G4AWIWxP3XaXkp7rHlUwKUrczMVNMAmPRUYkOiPM3guZU3t6LxEweYhpv2x
            )
         + this.m$$BjrKwy8dZu7FyeWmA1w0EC1yfBniTONKRiLu00G4AWIWxP3XaXkp7rHlUwKUrczMVNMAmPRUYkOiPM3guZU3t6LxEweYhpv2x;
   }

   public float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Function var1) {
      if (System.currentTimeMillis() > this.m$$XZgnAK3ZM7W796t8e8rh4C2tAqWIdrh0dQYxQm6T3yjpIwuLVOZgO9NwpscJC4nIGMNjgPiEmE9229I8eORfkCio3bcnp1Xi1) {
         return this.m$$8IuUNBBSbN8SFrmntq7LIcjAGD5lD2MT2K7DzHaDV1BUCts4MfIA8uCcD1rs2PaxqzGVfgJtrm8DunPze6b4Oswhcv2giLaAF;
      }

      int var3 = 1065353216;
      float var10001 = (float)(
         this.m$$XZgnAK3ZM7W796t8e8rh4C2tAqWIdrh0dQYxQm6T3yjpIwuLVOZgO9NwpscJC4nIGMNjgPiEmE9229I8eORfkCio3bcnp1Xi1 - System.currentTimeMillis()
      );
      long var6 = 1L;
      long var4 = this.m$$7AyUO77k0shnHcW55kXtckSA8tANrauaicW8XIn7TpOMefMF7yQY1k6Y5rDoPKCH9pe4Pik9Rci1yifPfNOJfuYK3zHdRGLWv;
      var10001 /= (float)Math.max(var4, var6);
      int var8 = 1065353216;
      float var11 = 1.0F;
      float var10 = 0.0F;
      float var9 = var10001;
      float var2 = 1.0F - MathHelper.clamp(var9, var10, var11);
      float var12 = var2;
      Float var14 = var12;
      Function var13 = var1;
      Float var15 = (Float)var13.apply(var14);
      return var15
            * (
               this.m$$8IuUNBBSbN8SFrmntq7LIcjAGD5lD2MT2K7DzHaDV1BUCts4MfIA8uCcD1rs2PaxqzGVfgJtrm8DunPze6b4Oswhcv2giLaAF
                  - this.m$$BjrKwy8dZu7FyeWmA1w0EC1yfBniTONKRiLu00G4AWIWxP3XaXkp7rHlUwKUrczMVNMAmPRUYkOiPM3guZU3t6LxEweYhpv2x
            )
         + this.m$$BjrKwy8dZu7FyeWmA1w0EC1yfBniTONKRiLu00G4AWIWxP3XaXkp7rHlUwKUrczMVNMAmPRUYkOiPM3guZU3t6LxEweYhpv2x;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
