package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.util.crash.CrashException;

public final class MioType1595 extends MioType0042 {
   private static ColorsModule m$$FLpZpz8JLn18QzyHAQRxTCmrNbnlhjroHusRtLNxUkWdgmV9DRKFSZZ3lGzIvt75iXmOtEfaRvAwHO0C78VHVFjrTUhBVSSdP;
   private final MioType1429 m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S = new MioType1429();
   private boolean m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O;
   private boolean m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV;

   public MioType1595(String var1, Color var2, Predicate<Color> var3) {
      super(var1, var2, var3);
   }

   public MioType1595(String var1, Color var2) {
      super(var1, var2);
   }

   public Color m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(int var1) {
      Color var2 = (Color)super.getValue();
      if (this.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV) {
         MioType0042 var3 = ((ColorsModule)NativeBridge.module(ColorsModule.class)).m$$Beh5OHMut7B90kwNuGkL5AZG1erweKNApRtdqQmLNO18RYbsIRTw4q4l9n048x9uxXGL839L3v5k9EWExUNNAW681CVs8G3mR;
         Color var10000 = (Color)var3.getValue();
         Color var4 = var2;
         return MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var10000, var4.getAlpha());
      } else if (this.m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O) {
         byte var7 = 0;
         Color var6 = var2;
         MioType1595 var5 = this;
         return var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
      } else {
         return var2;
      }
   }

   public Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Color var1, int var2) {
      Color var4 = var1;
      int var10000 = var4.getRed();
      Color var5 = var1;
      int var10001 = var5.getGreen();
      Color var6 = var1;
      int var10002 = var6.getBlue();
      Object var10 = null;
      int var9 = var10002;
      int var8 = var10001;
      int var7 = var10000;
      float[] var3 = Color.RGBtoHSB(var7, var8, var9, (float[])var10);
      float var14 = MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu;
      ColorsModule var16 = (ColorsModule)NativeBridge.module(ColorsModule.class);
      int var12 = 940298414;
      ColorsModule var11 = var16;
      var10000 = (int)(var14 * var11.m$$FuF4BXl3VoKSPRZlvKnBFBipWOoZ2byaWV8ZVRSglStdL8QicgExnPTUgoKGDsylxukAJhhOiLjkwVYg8uRcZ3Lr7ghy4sbmZ(var12));
      float var17 = var3[1];
      float var10003 = var3[2];
      Color var13 = var1;
      return MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var10000, var2, var17, var10003, var13.getAlpha()
      );
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(String var1) {
      try {
         Color var10001 = MioType1030.m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(var1);
         int var5 = -190073072;
         Color var4 = var10001;
         MioType1595 var3 = this;
         var3.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var4, var5);
      } catch (Throwable var6) {
      }
   }

   public void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Color var1, int var2) {
      if (this.m$$yRAkuKtAstSgAXfNHKqsxPgKB6kXtzp1HyPM5YmcfIzddfRqnp1p2nTSUQruhi6zhalyNdVQnhyz149jHkIkpNLGZQ8T8e1i0) {
         Color var3 = var1;
         super.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(new Color(var3.hashCode(), false));
      } else {
         super.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var1);
      }
   }

   @Override
   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      String var10001 = recoveredText$0();
      MioType1429 var10002 = this.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S;
      int var3 = 1583572641;
      MioType1595 var2 = this;
      Color var10003 = var2.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var3);
      int var6 = -520776854;
      Color var5 = var10003;
      MioType1429 var4 = var10002;
      JsonElement var9 = var4.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var5, var6);
      String var8 = var10001;
      JsonObject var7 = var1;
      var7.add(var8, var9);
      var10001 = recoveredText$1();
      int var11 = -1526660875;
      MioType1595 var10 = this;
      boolean var12 = var10.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var11);
      Boolean var15 = var12;
      String var14 = var10001;
      JsonObject var13 = var1;
      var13.addProperty(var14, var15);
      var10001 = recoveredText$2();
      int var17 = 532932449;
      MioType1595 var16 = this;
      boolean var18 = var16.m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(var17);
      Boolean var21 = var18;
      String var20 = var10001;
      JsonObject var19 = var1;
      var19.addProperty(var20, var21);
      return var1;
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var3 = var1;
      if (var3.isJsonArray()) {
         JsonElement var5 = var1;
         MioType1429 var4 = this.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S;
         Color var10001 = var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
         int var8 = -190073072;
         Color var7 = var10001;
         MioType1595 var6 = this;
         var6.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var7, var8);
      } else {
         JsonElement var9 = var1;
         JsonObject var2 = var9.getAsJsonObject();
         MioType1429 var28 = this.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S;
         String var11 = recoveredText$0();
         JsonObject var10 = var2;
         JsonElement var13 = var10.get(var11);
         MioType1429 var12 = var28;
         Color var29 = var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13);
         int var16 = -190073072;
         Color var15 = var29;
         MioType1595 var14 = this;
         var14.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var15, var16);
         String var18 = recoveredText$1();
         JsonObject var17 = var2;
         JsonElement var19 = var17.get(var18);
         boolean var30 = var19.getAsBoolean();
         int var22 = 627831021;
         boolean var21 = var30;
         MioType1595 var20 = this;
         var20.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var21, var22);
         String var24 = recoveredText$2();
         JsonObject var23 = var2;
         JsonElement var25 = var23.get(var24);
         boolean var27 = var25.getAsBoolean();
         MioType1595 var26 = this;
         var26.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var27);
      }
   }

   public boolean m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(int var1) {
      return (ColorsModule)NativeBridge.module(ColorsModule.class) != null
            && this
               == ((ColorsModule)NativeBridge.module(ColorsModule.class)).m$$Beh5OHMut7B90kwNuGkL5AZG1erweKNApRtdqQmLNO18RYbsIRTw4q4l9n048x9uxXGL839L3v5k9EWExUNNAW681CVs8G3mR
         ? false
         : this.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV;
   }

   public void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(boolean var1) {
      if ((ColorsModule)NativeBridge.module(ColorsModule.class) == null
         || this
            != ((ColorsModule)NativeBridge.module(ColorsModule.class)).m$$Beh5OHMut7B90kwNuGkL5AZG1erweKNApRtdqQmLNO18RYbsIRTw4q4l9n048x9uxXGL839L3v5k9EWExUNNAW681CVs8G3mR
         )
       {
         this.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV = var1;
      }
   }

   public boolean m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(int var1) {
      return this
         == ((ColorsModule)NativeBridge.module(ColorsModule.class)).m$$Beh5OHMut7B90kwNuGkL5AZG1erweKNApRtdqQmLNO18RYbsIRTw4q4l9n048x9uxXGL839L3v5k9EWExUNNAW681CVs8G3mR;
   }

   public boolean m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(int var1) {
      if (this
         == ((ColorsModule)NativeBridge.module(ColorsModule.class)).m$$Beh5OHMut7B90kwNuGkL5AZG1erweKNApRtdqQmLNO18RYbsIRTw4q4l9n048x9uxXGL839L3v5k9EWExUNNAW681CVs8G3mR
         )
       {
         return this.m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O;
      }

      if (!this.m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O) {
         int var3 = -88551398 - (141846590 | var1) ^ var1 >>> 1;
         MioType1595 var2 = this;
         if (var2.m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(var3)) {
            MioType1595 var10000 = (MioType1595)((ColorsModule)NativeBridge.module(ColorsModule.class)).m$$Beh5OHMut7B90kwNuGkL5AZG1erweKNApRtdqQmLNO18RYbsIRTw4q4l9n048x9uxXGL839L3v5k9EWExUNNAW681CVs8G3mR;
            int var4 = 816729778;
            int var10001 = (Integer.reverseBytes(var4) ^ var1 - 37) + 43 << 16;
            int var5 = 816729778;
            int var6 = (var10001 | (Integer.reverseBytes(var5) ^ var1 - 37) + 43 >>> 16) ^ -141846550;
            int var8 = Integer.reverse(var6) - 37;
            MioType1595 var7 = var10000;
            if (var7.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var8)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(boolean var1, int var2) {
      this.m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O = var1;
   }

   // $VF: synthetic method
   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Object var1) {
      Color var10001 = (Color)var1;
      int var4 = -190073072;
      Color var3 = var10001;
      MioType1595 var2 = this;
      var2.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var4);
   }

   // $VF: synthetic method
   @Override
   public Object getValue() {
      int var2 = 1583572641;
      MioType1595 var1 = this;
      return var1.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var2);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "rgba";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "rainbow";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "sync";
   }
}
