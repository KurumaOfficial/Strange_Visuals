package me.mioclient;

import java.awt.Color;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class TracersModule extends Module {
   private static ColorsModule m$$mvuCdOpKkWOQ6Dy9a1gibjHtZR9PgbHaMHBd4pbny3Rb7b3FzVRHVpTvxGE6TmYPot127LbzBjVi9UA0VsZ8mEbzSSEf8mIXR;
   private MioType0042 m$$NPAxeyzad0rM0Z8kPIWXLR7HIZ2PVvtQ7tA7PC9zxmxR8M0Vnnb8yZIOjYQVknRsDW4pUErsmRBb6lhYwCTKFwzqFIAI6cjS4;
   public MioType0042 m$$WfzQXCFxfSppmOvz3u23sTBeMsIn8cjkE6gGou28wlWAfNHUS6yy9BRbkbLLogkg2zjP7p2bBBqrKRs7hFW0cXEZBdWBlwOi6;
   private MioType0042 m$$Lbab3Z4A9cn4iyH25BmxivMKgJWJe27ozNoTWFO9Jtbz6CFoPLpTFYlnZ7D9IQ9Tk8Io5I019uyHoB3tlEZiuzw4BjKWHAko1;
   private MioType0042 m$$b7vYt4F8YLxkjfaDdRDEdtGGvnihVeMuoTz4CDmv9WnoLVrZW8YRvouhC93g5yYKyHesX77EK2yVpAdIrxSIhSTnpN6HCSaPW;
   public MioType0042 m$$jBJGvfTSiiwy5j5y1DeSqfKCdLGh6fgpjE6PaGaQhV4sJACNDavABJv9sdetg0T0GtF7FiYWRNw8v60wGA7e3XZ5pTjWKArXb;
   public MioType0042 m$$NLbfCCawFvwlXFGJnBs2p0sgiYVzlZ1l3iV06NIflCNaEzhfoKDFwPcdk0EotOtfF27BnYytboyvpOEKDr0ozOnEvdqW3u7XQ;
   public MioType0042 m$$DgpBE5ofksG401RcXtj4den0rmYYD2XQQ1MWnIc7lFrGh3iTceMbncyaWiT57BF1FBYxuKW2KTf0flWCT0S1jiYi6fO3DKvlQ;
   public MioType0042 m$$y5N1T5aIvDJ7G2WZvgAlY8YEl05qw3I8xSs3mM1cq7NINOZiavtjaDBTmo2u3ut5bLNOsPwuicEkUWaTLwxbbwa5gdUXkGyyu;
   private MioType0042 m$$8ND6shtXchLrUQeNJjHmBK4uAL1V7Xoti8eoasnQA6q5Q4ljZn3YRAOHABPiM56Jwm8UVKtcvBUXWTRxy6I2VH6VThOUszIkS;
   private MioType0042 m$$cJokCV9dht4A8scagofTOLLNUXLRzZpdLTpTbJ3u4crT651pXDMxhnuxdRH5S1TeJ1XjzMcOqTXXO9FcCwjvuSsGV4IdBv52G;
   private MioType0042 m$$pE8Vj4jKMwlatQAhAhit7eJG4qNUCyJiyi9lIGCa2dPmElXeEqmZa5KEueuJXEsjuybQ934pYkgTOinUvwr1wVwcmcZFTJSXC;
   private MioType0042 m$$3VkrPveC9VlNHmkQaQvulTyVBa6qXRsjr7gtH6YxzZfoX2xb21P97SASxkDQnSE4wQnDtY62A7j9tdYT8Ae8AJ902MQsHjSLb;
   private MioType0042 m$$82caH2aSVSmEj2UGcZQmCeaXDOVfJIqkSJmTtzHAD7Dves8qzznxC0nXn5X5oA6OZOZiuNUJySvTygABpZ5c0SwpCEmWqkwZJ;
   private MioType0042 m$$srrEQ8Q8o2OFt7Dedo4moAQ0gGi9HdutVvFX2EKnAVFCieh0F7mp1zRDZk3YPAJlIcPayY0Gn77tGvf9hBoLCK3w0yyXdeDl1;
   public MioType0042 m$$g3pLn3TT6I0ZfPKz5zedtRcbRBxC5QfgSCvHXtxMJkJek6nlnZQoz69h2eIa1pYdi0qY7rbDQU902srr49BJFfaHfJZx98hav;
   private MioType0042 m$$OWy2K6intTKe7xTP6NmenpR83gMx1md9jyHmxg4cjzKZpfhftLvyMFjbsJDqWa6jwexNroXLiL6QytAIvR7mJwqoMl8Jn352t;
   private MioType0042 m$$72jnV6IqdH5mEs8VNRjG5IkD5B0IAmtwAds9Ku4IDpSjKUwZvV53h3cUAV4B0eI4DU9veXJmapAoXrShlbLk5I0H6uMk3vwsM;
   private final MioType1661 m$$A9Y3ZYYqLHSABzGdBSgZ8O1u3sLUSOf6SHMo8AJhfNgnXjCpNRAXT5PxKa9OtmI6781hzyx92REFUpt6ySO0AyrP6wYXlWZNa;
   private final MioType1008 m$$L778ZPbiX20bbSsqKrtQSkNB4G5n9mdSX1PSY4Jw8At9yopJ9qnAYpKGVheu2H7rsu4vw28RFchQasTqU67LmpkLR4Xy33XGs;
   private static int protectionSeed = -1796637985;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public TracersModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      TracersModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$A9Y3ZYYqLHSABzGdBSgZ8O1u3sLUSOf6SHMo8AJhfNgnXjCpNRAXT5PxKa9OtmI6781hzyx92REFUpt6ySO0AyrP6wYXlWZNa = new MioType1661(this);
      this.m$$L778ZPbiX20bbSsqKrtQSkNB4G5n9mdSX1PSY4Jw8At9yopJ9qnAYpKGVheu2H7rsu4vw28RFchQasTqU67LmpkLR4Xy33XGs = new MioType1008(this);
      MioType0042 var10000 = this.m$$Lbab3Z4A9cn4iyH25BmxivMKgJWJe27ozNoTWFO9Jtbz6CFoPLpTFYlnZ7D9IQ9Tk8Io5I019uyHoB3tlEZiuzw4BjKWHAko1;
      Runnable var3 = () -> {
         MioType0042 var1x;
         MioType0042 var10000x = var1x = this.m$$b7vYt4F8YLxkjfaDdRDEdtGGvnihVeMuoTz4CDmv9WnoLVrZW8YRvouhC93g5yYKyHesX77EK2yVpAdIrxSIhSTnpN6HCSaPW;
         Float var2x = (Float)var1x.getValue();
         float var10001 = var2x;
         MioType0042 var3x = this.m$$Lbab3Z4A9cn4iyH25BmxivMKgJWJe27ozNoTWFO9Jtbz6CFoPLpTFYlnZ7D9IQ9Tk8Io5I019uyHoB3tlEZiuzw4BjKWHAko1;
         Float var4x = (Float)var3x.getValue();
         float var6x = var4x;
         float var5x = var10001;
         float var7 = Math.max(var5x, var6x);
         Float var9 = var7;
         MioType0042 var8 = var10000x;
         var8.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var9);
      };
      MioType0042 var2 = var10000;
      var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
      var10000 = this.m$$b7vYt4F8YLxkjfaDdRDEdtGGvnihVeMuoTz4CDmv9WnoLVrZW8YRvouhC93g5yYKyHesX77EK2yVpAdIrxSIhSTnpN6HCSaPW;
      Runnable var5 = () -> {
         MioType0042 var10000x = this.m$$Lbab3Z4A9cn4iyH25BmxivMKgJWJe27ozNoTWFO9Jtbz6CFoPLpTFYlnZ7D9IQ9Tk8Io5I019uyHoB3tlEZiuzw4BjKWHAko1;
         MioType0042 var1x = this.m$$b7vYt4F8YLxkjfaDdRDEdtGGvnihVeMuoTz4CDmv9WnoLVrZW8YRvouhC93g5yYKyHesX77EK2yVpAdIrxSIhSTnpN6HCSaPW;
         Float var2x = (Float)var1x.getValue();
         float var10001 = var2x;
         MioType0042 var3x = this.m$$Lbab3Z4A9cn4iyH25BmxivMKgJWJe27ozNoTWFO9Jtbz6CFoPLpTFYlnZ7D9IQ9Tk8Io5I019uyHoB3tlEZiuzw4BjKWHAko1;
         Float var4x = (Float)var3x.getValue();
         float var6x = var4x;
         float var5x = var10001;
         float var7 = Math.min(var5x, var6x);
         Float var9 = var7;
         MioType0042 var8 = var10000x;
         var8.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var9);
      };
      MioType0042 var4 = var10000;
      var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -9999)
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      MioType0042 var2 = this.m$$NPAxeyzad0rM0Z8kPIWXLR7HIZ2PVvtQ7tA7PC9zxmxR8M0Vnnb8yZIOjYQVknRsDW4pUErsmRBb6lhYwCTKFwzqFIAI6cjS4;
      if (var2.getValue() == MioEnum1197.LINES) {
         MioType1661 var10000 = this.m$$A9Y3ZYYqLHSABzGdBSgZ8O1u3sLUSOf6SHMo8AJhfNgnXjCpNRAXT5PxKa9OtmI6781hzyx92REFUpt6ySO0AyrP6wYXlWZNa;
         MioType1208.MioType1212 var3 = var1;
         MatrixStack var10001 = var3.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
         MioType1208.MioType1212 var4 = var1;
         float var7 = var4.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
         MatrixStack var6 = var10001;
         MioType1661 var5 = var10000;
         var5.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var6, var7);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1643 var1) {
      MioType0042 var2 = this.m$$NPAxeyzad0rM0Z8kPIWXLR7HIZ2PVvtQ7tA7PC9zxmxR8M0Vnnb8yZIOjYQVknRsDW4pUErsmRBb6lhYwCTKFwzqFIAI6cjS4;
      if (var2.getValue() == MioEnum1197.MARKER) {
         MioType1008 var10000 = this.m$$L778ZPbiX20bbSsqKrtQSkNB4G5n9mdSX1PSY4Jw8At9yopJ9qnAYpKGVheu2H7rsu4vw28RFchQasTqU67LmpkLR4Xy33XGs;
         MioType1643 var3 = var1;
         MatrixStack var10001 = var3.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
         MioType1643 var4 = var1;
         float var7 = var4.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
         MatrixStack var6 = var10001;
         MioType1008 var5 = var10000;
         var5.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var6, var7);
      }
   }

   public Color m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(PlayerEntity var1, Vec3d var2) {
      MioType0042 var8 = this.m$$cJokCV9dht4A8scagofTOLLNUXLRzZpdLTpTbJ3u4crT651pXDMxhnuxdRH5S1TeJ1XjzMcOqTXXO9FcCwjvuSsGV4IdBv52G;
      Color var3 = (Color)var8.getValue();
      MioType0042 var9 = this.m$$pE8Vj4jKMwlatQAhAhit7eJG4qNUCyJiyi9lIGCa2dPmElXeEqmZa5KEueuJXEsjuybQ934pYkgTOinUvwr1wVwcmcZFTJSXC;
      Boolean var10 = (Boolean)var9.getValue();
      boolean var4 = var10;
      if (var4) {
         ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10000 = ((Entity)var11).getEyePos();
         Vec3d var13 = var2;
         Vec3d var12 = var10000;
         double var51 = var12.distanceTo(var13);
         long var14 = 4620693217682128896L;
         long var16 = 4634204016564240384L;
         double var22 = 64.0;
         double var20 = 8.0;
         double var18 = var51;
         double var5 = MathHelper.clamp(var18, var20, var22);
         int var24 = 1065353216;
         long var25 = 4620693217682128896L;
         double var10001 = var5 - 8.0;
         long var27 = 4633078116657397760L;
         float var7 = 1.0F - (float)(var10001 / 56.0);
         Color var52 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            Color.red, Color.green, var7
         );
         MioType0042 var29 = this.m$$cJokCV9dht4A8scagofTOLLNUXLRzZpdLTpTbJ3u4crT651pXDMxhnuxdRH5S1TeJ1XjzMcOqTXXO9FcCwjvuSsGV4IdBv52G;
         Color var30 = (Color)var29.getValue();
         var3 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var52, var30.getAlpha());
      }

      label25: {
         PlayerEntity var32 = var1;
         MioType0973 var31 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
         if (var31.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var32)) {
            MioType0042 var33 = this.m$$3VkrPveC9VlNHmkQaQvulTyVBa6qXRsjr7gtH6YxzZfoX2xb21P97SASxkDQnSE4wQnDtY62A7j9tdYT8Ae8AJ902MQsHjSLb;
            Boolean var34 = (Boolean)var33.getValue();
            if (var34) {
               int var36 = 657490376;
               MioType0973 var35 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               Color var54 = var35.m$$lqMQkpOJePlf0jJQeNqSsa5OjP4BOtG2kx4ah5r8OXPtZwJACdgDxWq3amagjZhomxfRMV15kEBXVazyCGCNQvziUC0pDADXi(var36);
               MioType0042 var37 = this.m$$cJokCV9dht4A8scagofTOLLNUXLRzZpdLTpTbJ3u4crT651pXDMxhnuxdRH5S1TeJ1XjzMcOqTXXO9FcCwjvuSsGV4IdBv52G;
               Color var38 = (Color)var37.getValue();
               var3 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var54, var38.getAlpha());
               break label25;
            }
         }

         int var41 = -662346780;
         PlayerEntity var40 = var1;
         MioType0973 var39 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
         if (var39.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var40, var41)) {
            MioType0042 var42 = this.m$$82caH2aSVSmEj2UGcZQmCeaXDOVfJIqkSJmTtzHAD7Dves8qzznxC0nXn5X5oA6OZOZiuNUJySvTygABpZ5c0SwpCEmWqkwZJ;
            Boolean var43 = (Boolean)var42.getValue();
            if (var43) {
               int var45 = -576214381;
               MioType0973 var44 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               Color var53 = var44.m$$hQUbYtrYprNqGLnSSrRqPTAesNrFi54zf5bD7NmzCEafolqVj0bDKV5e3ZZAPMYri5LRrUAtjvFYOMl5ZX1je7Hf1RV0PHOVJ(var45);
               MioType0042 var46 = this.m$$cJokCV9dht4A8scagofTOLLNUXLRzZpdLTpTbJ3u4crT651pXDMxhnuxdRH5S1TeJ1XjzMcOqTXXO9FcCwjvuSsGV4IdBv52G;
               Color var47 = (Color)var46.getValue();
               var3 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var53, var47.getAlpha());
            }
         }
      }

      if (var4) {
         MioType0042 var48 = ((ColorsModule)NativeBridge.module(ColorsModule.class)).m$$Ze2jXtarGPaC9UyhTOoOBOU88JcXueHHlTwL3sl7zAVGGbM8p3yfR6LokgomOlYAFn1W5tBb7mRncHtzfxfdpnZKRxhivtUb1;
         MioEnum0548 var55 = (MioEnum0548)var48.getValue();
         Color var50 = var3;
         MioEnum0548 var49 = var55;
         var3 = var49.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var50);
      }

      return var3;
   }

   public MioType0817 m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(PlayerEntity var1, int var2) {
      float var6 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      PlayerEntity var5 = var1;
      Vec3d var3 = ((Entity)var5).getLerpedPos(var6);
      PlayerEntity var7 = var1;
      Box var4 = ((Entity)var7).getBoundingBox();
      PlayerEntity var8 = var1;
      if (((Entity)var8).hasVehicle()) {
         Box var11 = var4;
         Vec3d var10 = var3;
         PlayerEntity var9 = var1;
         return MioType0817.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var9, var10, var11);
      } else {
         PlayerEntity var12 = var1;
         if (((LivingEntity)var12).isSleeping()) {
            int var13 = (113385454 ^ var2 << 3) + 9759098 ^ var2;
            int var17 = Integer.reverse(var13) - protectionSeed;
            Box var16 = var4;
            Vec3d var15 = var3;
            PlayerEntity var14 = var1;
            return MioType0817.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var14, var15, var16, var17);
         } else {
            Box var18 = var4;
            double var10000 = var18.getLengthY();
            long var19 = 4607182418800017408L;
            if (var10000 <= 1.0) {
               int var21 = ((-1856668132 + (protectionSeed - var2) >>> 6 | -1856668132 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
               int var25 = Integer.reverseBytes(var21) ^ protectionSeed;
               Box var24 = var4;
               Vec3d var23 = var3;
               PlayerEntity var22 = var1;
               return MioType0817.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                  var22, var23, var24, var25
               );
            } else {
               Box var28 = var4;
               Vec3d var27 = var3;
               PlayerEntity var26 = var1;
               return MioType0817.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26, var27, var28);
            }
         }
      }
   }

   public boolean m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB(PlayerEntity var1, int var2) {
      GameRenderer var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var6 = var5.getCamera();
      Vec3d var10000 = var6.getCameraPos();
      PlayerEntity var7 = var1;
      Vec3d var9 = ((Entity)var7).getEntityPos();
      Vec3d var8 = var10000;
      double var3 = var8.distanceTo(var9);
      if (var1 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
         MioType0042 var10 = this.m$$b7vYt4F8YLxkjfaDdRDEdtGGvnihVeMuoTz4CDmv9WnoLVrZW8YRvouhC93g5yYKyHesX77EK2yVpAdIrxSIhSTnpN6HCSaPW;
         Float var11 = (Float)var10.getValue();
         if (!(var3 > var11.floatValue())) {
            MioType0042 var12 = this.m$$Lbab3Z4A9cn4iyH25BmxivMKgJWJe27ozNoTWFO9Jtbz6CFoPLpTFYlnZ7D9IQ9Tk8Io5I019uyHoB3tlEZiuzw4BjKWHAko1;
            Float var13 = (Float)var12.getValue();
            if (!(var3 < var13.floatValue())) {
               MioType0042 var14 = this.m$$OWy2K6intTKe7xTP6NmenpR83gMx1md9jyHmxg4cjzKZpfhftLvyMFjbsJDqWa6jwexNroXLiL6QytAIvR7mJwqoMl8Jn352t;
               Boolean var15 = (Boolean)var14.getValue();
               if (var15) {
                  PlayerEntity var17 = var1;
                  MioType0973 var16 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                  if (var16.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var17)) {
                     return true;
                  }
               }

               MioType0042 var18 = this.m$$72jnV6IqdH5mEs8VNRjG5IkD5B0IAmtwAds9Ku4IDpSjKUwZvV53h3cUAV4B0eI4DU9veXJmapAoXrShlbLk5I0H6uMk3vwsM;
               Boolean var19 = (Boolean)var18.getValue();
               if (var19) {
                  int var21 = ((1084176030 + var2 >>> 5 | 1084176030 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
                  PlayerEntity var20 = var1;
                  if (!MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                     (LivingEntity)var20, var21
                  )) {
                     return true;
                  }
               }

               return false;
            }
         }
      }

      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         ":q\u00eaec\u0015\u001d\u00ef,\u00dcUr\u00d1\u0018\u00ffR]\u00f3\u00e0]\u00ecP\u00c2\\8\u00c4\u00f6\u00ed\u00a2\u00b1kR%\u0001~\u00d6\u0083E5\u0011\u00ee=E\u008f\u008cK\u008d\u001a\u00f0\u0081\u00a5\u001f\u00f1\u00e3",
         ">\u00a3x+'\u0018^"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         4283931784124119559L,
         -7072158373166387524L,
         6573255714314387329L,
         -5388669827244005162L,
         -1977431294747167147L,
         9130653976585818436L,
         6892202998049103574L,
         7088304909271565868L,
         1628180335426069243L,
         -1687403709727986222L,
         -8419902406660069450L,
         495390511703089031L,
         -3040901270273025463L,
         5191822719664206615L,
         6578974886792752031L,
         -1999834838972693882L,
         -8694034381484282969L,
         2262190738779371192L,
         -8074730732913371861L,
         4023205801399770895L,
         -2151066142048160030L,
         -6894413801433407996L,
         20547752241217439L,
         1937442402186554601L,
         8519971814076862833L
      };
      g = var2;
      Integer[] var3 = new Integer[25];
      h = var3;
      long[] var4 = new long[]{
         3686588915178155215L,
         1146781416687515745L,
         8194417794354297030L,
         8430996268874577669L,
         311480105457460510L,
         7435318277529861172L,
         3994690743103264714L,
         6799272602735567129L,
         5686350266524729739L,
         8418901874185741528L
      };
      i = var4;
      Long[] var5 = new Long[10];
      j = var5;
      Object[] var6 = new Object[]{
         "22W\u0001n <;\u0010\ti;q:]Hq\u0018\u0006d\u0016)h\u0016<\u000eH'k\u0019in)\u001bT\to\u000f@Zhy00;Tn!n%-\u001bc%\u000f\u0013!\"5?\r3\u0001\u000fKvg<1\u0001r\r\r\u0010J?]\u0004i\u001eJ(_\u0007>'\u001a\u0004K'\u0006b>$5-\u0015\u001f\u0013\u000em~\u001d<\u000e.N#o>H9C",
         "c65\u0000;?c6\"\\70y}\"B7%~\fu\u001bna",
         float.class,
         "QfDp\u001a*_o\u0003x\u001d1\u0012nN9)/p0+^),~KXe4*OV y\u0007<uv3R\"qq3,PJ\u001cP1Z(8\u001fpJ<v5\u0013\nG\u000bdEtpP2g\u001c0kRRy'$\u000fl\u0006X!\"\u0004:\u001e^!\bdY\u001d[\u001f2eL\u001a,\u0006qlw+o>\u0004Td\u000ew%",
         void.class,
         "%\u00021\u001dBm+\u000bv\u0015Evf\n;T\u001bU\u0006=k*\u0018c\r\r&\u0007\u0018;zUw\u001bgx\"\u0017K>}m{\"W7cr:\u0000l>Xk1*S\u0013BO\u0012\u0017t\u0005qlp\u000f/\u0003\u001fj\f\u000b-!JW<3YDji\u0007\u0004{\u0000m0\u00124G5sR\u0001?&6bI\u0007_)\u0017Zz%\bx9O",
         "{\u00194dG\u0011p\u0016%+&\u001f{\u001d!q",
         "\u0002P'\rj\t\t_6B\u0016\u0010\u0006_0\u000e(\u0000",
         "!FR7}f/O\u0015?z}bNX~QJ;f\u00196_?\u0003N9ixN#G-<Z1zd\u00181mX>\u0014\u000b.!g.P\u0014\f]L\u0002E\u001a\u001dVF\u000e\u0014\t0VF\u0014g\u001b0uZ?B(\u001dU^\tT\u0015bY@\u001dA\u0017\u001b^>~D\u0014\f\"P8s66soxvK\u0017Xl\u0018\u001a9\u0017U",
         "95z\u001a`\f2:kU\u0003\u0001'<",
         "\u001e\u0010Pry\"\u0015\u001fA=\u0011\"\u001b\u0010R",
         "\u000ef)4-|\u0000on<*gMn#}\u0007_7Evm|D\u0001Io,wp+SE\t\u001cU\u0012E~k6ETs`\u0012\u000e\"\u0005V\u007f\u000e\n\u007f\u001a2j5\u0010F2@@\u0015(J9{3:7#\u0005z~\u000f X5Us*wT\u001avA\u0013\rd\u0015gl\t\u0013`-Ic=7Z/bsj\u001c\u007f\u0006V\u007fiu",
         "bPH#oXbP_\u007fcWx\u001b_acB\u007fj\r>2\b",
         int.class,
         boolean.class,
         "hhdcW>hhs?[1r#s![$uR\"y\t",
         double.class,
         "\u0004\u0001XlQ^\u000f\u000eI#=]\u0001\fKl\u0011",
         "A\n\u0011|+MO\u0003Vt,V\u0002\u0002\u001b5\u001b\u0014uV|Vt\u0014N;\u000eSt\u0011J\u0002ut/Od<O}\bhg\u000ePy{z@\b^%\bo\u001c\u001eu^ N\\\u001dTG\u0010iA5Oe-se;KY CZ%nC8A]\u0018zB+rO;wC\u0014\u0012F[|Dw\u0011Y,\fk:`\u0019[zk\u0003",
         "5m49a65m#em9/&#{m,(Wq!9h",
         "?`a\u0016H\t?`vJD\u0006%+vTD\u0013\"Z!\t\u001dT",
         "{\u0010\t>GE{\u0010\u001ebKJa[\u001e|K_f*J%\u001d",
         "Ft~KPHH}9CWS\u0005|t\u0002Qer$\bj__Sp\u0006EqIRr:\u0017\u007frBR7TRqx!\u0005\u001eN\u0011qw\nm]\u0012Qg5JPsO\u007f!Q[k_H3\\Z\u0013ey\u0017\u0012\u000fal^inH^~u\u001em@OQu\u0017VUq\u001bFhI]TzB\u0019s{\u0016{TfEP",
         "rz\"\u0015\u001bY|se\u001d\u001cB1r(\\\u0004DoV:K\b{iMF\u00140^yNJ\u0001(URE^\u0012\u001eP]gN\"\u0003eNft\u001d\u0005gmlu*\u001e|Jtj(\u001d[(OfM\u0002LHLM\u000b\u001c\u0000Lz{L\b@PPe\u001c\"^jO?\u001b3yhtG-\u0005SzNe<+\u0003ypz G",
         long.class,
         "$TmW\b#*]*_\u000f8g\\g\u001e2#\u0007_\bmT\u0018\u0019T\u0017h\n\u0002\"Z6m+}\u001ai\u0000u\u0018\n*R*Y\u0000&\u000b\\\tJQ?\u000fP4T'\u0005yH;U\u00035yS9m\u0012 *G\rqP5\u0004up\u000b(\u00030Dzc9\u007f:u)~9:\u0018d\u0016c\u0016>>vs\u000bV\u007f\u000b}'c\u0013",
         "\n\u0017d\u0015.9\n\u0017sI\"6\u0010\\sW\"#\u0017-\"\b{",
         "\u001ad7p\u000f6\u0011k&?h4\u0004`&tS",
         "F\u0014&\"H8M\u001b7m\";Y\u0017<&",
         "Tib\u0007oAI|:%.LQz",
         "B{z\u0019GEB{mEKJX0m[K__A=\u0002\u0019\u001e",
         "T\u001bM!j/Z\u0012\n)m4\u0017\u0013GhI\u0010U\u0006\u001b9L.\u000e.6\u0019O3\r\u001a!\u0000v\bZ2\u0002-T\u0015P\u0007\u000b+j\u0012J<U\u001eUxV$\u0010\u0018`*I\u0019'/S\nv\u000bU\u0018:\tO6Q\u0002d6]\u000eVzo/nI\u0015)r\u0011C-\u0004%4*sK(\u0015I\nr2\"9zxi\rP\u0006A",
         "\u0017\u0011v_SV\u0017\u0011a\u0003_Y\rZa\u001d_L\n+5E\b",
         "Y'G~@OE2\u001eu%AX\"\u0019sIs\baG)%M\fo\u0003oC\u001cZ'\u000b\u0014",
         "h #?H\u0011-:)>w\u0005\u007fw#.\u0010\u001c\u001f\u0003\u001c-58)\u0006\u001f\u0001M]\n\u0001&6)\u0011\n7&\u001e(\u000f97\u0005\u001d\t\\?\u00118\u0016=0(;b\u000e\u000f\u000b<\u00156;\u000b\u001e\u0011;<&J\u001a\u0015'dd\nZ/\u0003c\u0000\u000f-+ c\u00103\u001b9'<2\u0019*\u00172\u0004e21nd4$\u001a\u000e\"\u0016\u000b_JP<9c3\u0017\u0010o6Yd\u001d\u001a\";54\u0017\f=[",
         "-M:Q)c'H(\u001bEdj\u0003=Y\u0000X%W\u001eb(Y\"AaB\u0007X+i {>h{h;xyK\u0001S\u0016\u001a&qzF9\u001d?1\u0001\u007f\u0001\\\u0017~\u0004f\u0012L*M6p \u001b,d/@;r%f#_7z\u0000_\u007f\u0012:m\u000fQ\u0018F+Q\u000eN\ri\u0000^7`\u001bdaX\tH\n\u007f8 t=#^cG~?~LYC!f,\u00130\u00107z6/",
         ">#\u001fx)4\"2_\u007f\u0013/|w\\\u001dwt\u001bjJ\u0003C-)gO-X)4\u0017\u001c\u0001Y\u0006 \u0001^))7\u00129D\u007fn7\n\u0001\u0010?+6h7|\u0005q\u001555\u0010yT*\u0011&X\bz\u000e\u000fe[*y\u0016\b\u001bo{\\\n2\u000bl\u001d\\{\u000f7\u0011'K40dh%xr\u0002\"b{y!=eFD)p9#N{ws1d!",
         "[|YMP>QyK\u0007<9\u001c2Zea6ab@mD&vguxZ\u0007kd`Ed\u0000ysAzF\u0012Q#\u0006NRaZR\u0005zY.{SSR[8I@X\u0004V\u0010s@\u0007Q\u0007\u000ebWbym&Q#~fF\u0001ybXBr\rw[^\u0001n\f\t|W\u0003|2\tDd\u0004d\u001cw@x<\r`Uo\u0000[\u0007b\b}:_X;Z\"S\fN'@\u001e",
         "uJC\u0014\n}t\u0014K\u00133z|\u0006Z\u001f_H(G\u0001E\u000b\u001f{D\u0005\u0012X/x\u0016\u0005\u00143u/EP\u0013\u0003v}EVxY!.\u0010QHZs.\u0016:\u0012\r {\u0011\n\u0011_ }z",
         "\u001cM\"yM@\u0000X{r(N\u001dH|tD|N\r%((BI\u0005fhN\u0013\u001fMn\u0013",
         "\u00061\u0010\u0002\u0012[RfNW#Y_}?\n_Cef;\u000fDQE\u0001DWFI\u0003fNU\u001b[9;O\u0002[W\u0006eL\n\u001c8",
         "\u0018\"{\u000fe\b\u0012'iE\t\u000f_lw$G6\u001f,QEf5: QO9(6\u0019E\"K#\u0014%x\u0006m\u001b\u001c\t(7v2K0F!n)\u0014\u001a$\u000f0\u0010\t~R\u0014S\u00150+c\u0003oP\u0017\u001ff\u00000\b!\u0011 \u001f0\u001b98S5KQ\u0013;W\u0005I!.8U\"V)C{@Eb\u0017I\rQ~e\u0013M*}\u0015y\u0006\u0014!\u0018\u00170[\t;~Ff\u0013\u0001@",
         "Kf #\u000fl\u001ca>gd\u00052f\u0014\u000e\u0005<\u0019}x\u0005Yn\b^\u001a\u001b[\u000e/y!$\u0001oK^\"-\u0015o/^\u007f?-\f\u0007@\u0015b\u001b\u000e?S,4\u001934 /c*:8y\n%(-/q\u0018\u0003<,)Nt\u0015 26!'%\u00169J]\"\u00024\u0011\u0018'\u0014\u0004$<<Y5f$'\u0016R\u0005_\u000b(\n\"&9\u0005+\u0018gEnX2\u0007$\"dZo\u0015\u001e",
         "MR&,K0X\u000b=5 ;EN\"/L\t\u0013\t\u007fw\u0019^AK>wJgK\u000b!p ",
         "\"z/L\rm:egS}u.ysS\u0006bC6\"L\f5$< \u0011\u001e\u000fr;{XGhx9&J}",
         "\u00057j3\u0011:^\u007f32+aIi\"rrDY\u0001i/Mi\u0014t+\"rk9?0\u0010lu\t\u0007\u0014\fTG.\u001d\u0010\u000eDY\u0014u\n\u000emD)=0vz@]\u001fm\u0016Z^\u00049\u001f\u001dB>4<\u0017\u0014\u001aF9~b+\u0013e\u00009n1Qa_\u007f\u001e+ln94c)bX8|04F8)\n)OG}[/7$[h\u0002$R&RxZ/k,\u0012g]E3r\u0010c\u001d8;+\u0017?etn*Z>\u0002~lwH\u0004\u00057j3\u0011:^\u007f32+",
         "ap.5S }ew>6.`up8Z\u001c09*n6*02w'K\"i5+_",
         "\u0013+zp\u000e\"G|$%??E\u007fbtx/,!%pG.\u0013\u007f&x\u0000A\u0013+zp\u000e\"G|$%?",
         "\u0012*vM7\u000bIb/L\rP^t\u0012q\\^ e(mkT\u0012;'QlH<\t\u0017TAO.6r\\p\u000f>\u0013\u0017MAS\n16ND~\u001d\u001d7\nlI\u000f\nvL4J\u0019\n\u007fnhp9\t\f\tVIM%/ngX5\u0003?h]l(=\bZng\t\u001d)hqn\u001c&5\u000e2s89\u000b1aLL2+Z}Y\u00159NXtIM2wR4VJX/\f6R\n%'U1\u000er8<\tq\u000fLctPp5",
         "\u0015\u0003P:HRNK\t;r\tY]\u00127\u0015\u00109)-404\u000f,.\u0018HQ,+\u0017/,\u001d,\u001d\u0017\u0007-\u0003\u001f\u001d4\u0004\fP\u0019;\t\u000f8<\u000e\u0011S\u0017\n\u0007\u001a?\u0007\"\u000e\u00127\u0011\r?O\u00163\rU}\u000fV\t)R\u0019\n!\r\nR\t6\u0017\u001f\r\r+\u001c&1\u00185|7=HN\u0005=\u001f\u0002\u0004<:F\u001e\u0015K\u001b\r-\u0002\u0000\u0012\u0010h/\u000b\u0010J\u001bQ%K\u000fMq\t{I\u000b\r\f\u0001\"NWu\u0011\u001a~\u000eVKJR'\u000fl",
         "}&0I^_u\u007f7\u0015&GqgkIJu%$:\u0012\u001e\"v%4DM\u0012uw4B&",
         "}\u000b\u0016L\u0014k8\u0011\u001cM+u+\f2EOg+pPO\u0014g!\fSV\u0012!F",
         "&3\u000eczb:&Wh\u001fl'6Pns^uq\t9.\t#3L6u0)sS1\u001f",
         "U?v\u000fXoM >\u0010(wY<*\u0010S`~3;\u0007S\r\u0005~\"\u001b\u0012j\u000f|\u007f\t(<\b'6PO6\nz$j",
         "VWauq \u0005A}oM&XOO{5)\\37#(8\u000fT=!u*5",
         "ZtC$\u0017R\u001fnI%(FM#W\u0001d[_1]4Yz=c~\u001aNS/_C'QgZ~i&iz8fz#L\u001c$lu-\u0014n^S\u0004}G\u007f9R\u0003\u000ftj'jt=I\u001e\u0002S\u0002\ncR_Kv)ie\u0003\u007f\u0006|Jn$tC/v\u007f(A\u0005}oQY7D{ae-heD\u0014@^r^8\u0017YX49\u007fBY\u0010oU/HO\u000f\u000f",
         "\u007fte\u0018Q\u0004\"kc\to_l f\u0015W\u007f\nE`0\u0016j\rH[\u0007(\u0005\u0004v{\u0016We\u001as5\u0007\f\u0002yB_Q!@)~YW4J\u000bRO\"1f{uk\u0001V`\u000bSv\u0015\u000f[?S<1\u0000\u0003\u001eHb\u0007)\u0004)sx\u0005^e\u0019pu\n\bk.wz!?\u0006\u0010wj$\b\u0004\u001cubh_^.laR\u0006Uzu\u0004YS_16cSQ\u0002#\fmQ^@;j<\u0007\u0016H@",
         "~W\u00025^*%\u001f[4dq2\tS\t\u001f/Cx[\u0007-fUZG+TQ\u007fZf\u0019\u001e_a{F-\u0000s/hx\u0010\u001eQy\u001b\u000bv%qCBX\u000e_OFxG-[EzXZ;+l#\u0015~s\u001b]b^@\t/[\"~B6*lpO_+*VZfv\u0015\u0006Z/Yby\u0007fO\u007f\nI\bm O_\"\u0014xyD: \u001dh!O\u0003*]w&%[t_sfXS-X/\u001e\u0014\u0006,\u0015.y\u001e\u0004q\u0007\u0014~W\u00025^*%\u001f[4d",
         "\u001bO~G6\u0019\\Ki$,I\u000bPKb\u000b\u000bF~Q|x\u001c\u0017\f|\u007f%\u000eni]g-#\u001ct`G\u001b.Y{,o9;y[V]3\u0017vwWG\u0003,N\u000b+j\u0005\u001cHoZa\t\"{^_G)\u000b\u001cO}f;:\u001aN(\u00145:cU]i\u000f\u001e}kTN2\u0017B\u000fJE\u0017]Y\n\u0010\u001dr\u0002\u001dZ.[&\f_5",
         "8\u0000J\u0012Y\u00112@U\u00153M<\u0005VJ_\u007fhA\f\u00173A(\u0005\tG\nKh\u001a\u000e-Y\u0016n\u0013]\u001dZDn\u00156",
         "\u0001DH\u0010`\u000b\u000bAZZ\f\fF\nd[UT\r^S\u0011P6%]Q\u0000^\t\u0007@\u0015^s/\u0005WsXhPPFh_sP:cT[A\u0018'\u001dS+}P6C\u0017\u0006j\u0013/\u0019j%O\u00023\u001bd[l\u000b8\u001c\u0016\u0001L-.FO Q6QTu9L\u000eZG\u0014]08[A\u0014[K/\u0006C`a`\u0010TLN\n|\u0005\rG+P0\f\u001b\u001cLZ2Q\t&BX=\u0013\u0011@\u0013\u000eu\u001bj",
         "Y\u000f\n\u0017_y\u001bY\b\u0001\"e\u000e\u0010cV\u0018i\u001f\u000f\\\b\u001baX`YVKx\b_\u0007UC?gZY\u0005ZoX\u0004Z\r\u001d\u0000",
         "#isT\\ a?qB!<|`\u001a\u0015\u001b0ei%K\u00188\"\u0006 \u0015H!r9~\u0016@f\u001d< FY6\"b#N\u001eY",
         "\r\u001dJ7\u000e{\u0011\b\u0013<ku\f\u0018\u0014:\u0007GZ\\E`S\u0010[^\u001d%\u0004/\u0005]\u0015bky\u0018\u0018K7RsX\u0007L]",
         "eu\u0017\u0004\u001f`~sT[!wi*M\u0006H{P$M\u0016L\u001dgt\u0018\u0011Z{6\"P\u0019!",
         "wSy>.<0Wn]4lgTN9o\u000bzBP\r69wG~\u00162$\u0007\u0014R\u0017\u001d0\u0011Vzg,\u0002)L, ,\u001a\u0011\u0018le-x'tV?\u000e%%\u0018*\u001a1\u00016P[4\u0015\u001fuSy7\r\u0018\u000bg(\u0012\u0011\"\u001bdN\u0012`\u001f'\u0019t\u0005/ t`v6i\u00122j(7:-uN\u0017gk)3F(9h!t)",
         "u@#*\n@!\u0017}\u007f;M.\u0017/?eJ.\r+C\u0001\u0019#\b)|_\u001a+OF",
         "\u0002\u0004<M\u0012-\u001e\u0015|J(6@Pg*n\u0011\u0002\u001dI0pb\u0015L;\u001ds?\u00075^<k7*GC\u0001K\u0001'\u0002LMc#2\"l7Q)\u001e-@6K\u0019%\u0015<Jf\u001f\u0015\u0013X;m\u0013+ i>K3\u0002Gx\u001cj!3AyI\u0018/38b<e\u0015\u0017&\\5B(\u001e\u00198+I\rT\u0002=q\u0011h\u000bFmOW<\u0005\u0004\u0002",
         "\u001f$\u000e\u001f6>\nmO\u0007Qc\u001fiV\u001f=QM,\u000fEo\u0006\u001blJG;?\u0011,U@Q",
         "7\u0018\t\u0007YP*\u001b\u001b\u0004d\n~\t2\b/\r\u0017x!7\u000421x\u0002\u0016\u001f(ly[,\u0007\n3\u007f\u001b\u000b#\u001dk{2$T!\u0012[6\f\u0007\u0005\u0013u0\n[\u0006\u001fa\u0007#+R\u001f\u001fP\u0004\u0002&6T\r\u0013\u0001!\u001dbSX\u000f16B\u001aQX?;^/P5.\u001ez9/;\u001f\r\u00182,^(\u000fD[h\u0007\u000b5OW\u0001T\u001d)Uk\u000b\u0000\b8\u0019\u0002X\u0016\u0014\"%",
         "my@\u001dF4\u007f~\u001dG+<.iO<g!<{E\tZ\u0000^)f'M)L\u0015[\u001aR\u001d94q\u001bj\u0000[,b\u001eOfG&m\u0010\u0017\u0014=\u0019\u001c@D\u0005Z\u0018\u001b2w\u0010D l\u0000Jda\u0019\u001a7`(<\u0001n\u0014j\u001f`5\u001eAI\u0014G>[\u0012u\u0005K\u000b\u001d@l+:}\\Fb\u001fN\"}y\u0012be\u007fNGT6k=!C\u00110z*\u001e\u001d\u00128=E\u001a\u0013Q(b)J\u0019G7\u0002",
         "+l?i;\f|k!-PQmq\u0007h\u000fqk(\u0002_\fnU}=X>kGi4l\f{JH;I\"n\u007fS\u0000M\u0013o/[?$<T[~#K2W)saT\u000fh.Se_\rTr,1S>gMxfMmL\\j$gi\u000bX\u007f\u001eX4xli\u0005g<]WO\u0014X*Mmp(\u0015lT)i=ioM//Z.:Mgt6~0[x\u0014",
         "*\u001c\u0005,{M.B\u001d|\u0016W<\u000b\u0013RZJ.\u0019\u0019ggkLK:IpB^w\u0007tov+V-uWkIN>pr\rUD1~*\u007f/{@.ynHzG\\J{VB0nw\u000fs{FY]C.c2zWtrWB/t\u007fU\\\u0007|HnYiA.Q@(\u001f\u0000(_t\\@!\u0017/\tw\u001d\u0012)i]y_}-,[hHBs/S/'F}lCpK\u0016wz\\\u0010",
         "S\rxtYR\f\t)z3OPIsa_}\u0004\u0004/?\u0003*P\u0004+aT\u0012EMjy3",
         "\u001cy>N19\r?%\u0010Wg\u0018%#56\u007f\u0004\u001f+30~\u0015'!\u007f8|\u0003\u007f/\u00196\u007f\u0011:L\u0015i<\u0015(|\u0016;<\u0013C"
      };
      m = var6;
      String[] var7 = new String[75];
      var7[2] = "java/lang/Float";
      var7[4] = "java/lang/Void";
      var7[13] = "java/lang/Integer";
      var7[14] = "java/lang/Boolean";
      var7[16] = "java/lang/Double";
      var7[24] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Tracers";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Draws lines from your crosshair to the players nearby.";
   }

   public static class VisibilityRule01 implements Predicate {
      private TracersModule m$$LWTP2bvBuSOM084xJYMhFG99yUs6rf8zgt5eQxY8jyCfoyO6ZM0yEmz855jVYvAJ1TDfuOc7w6YTHyTWyG2ODU8f70yskFP4c;

      public VisibilityRule01(TracersModule var1) {
         this.m$$LWTP2bvBuSOM084xJYMhFG99yUs6rf8zgt5eQxY8jyCfoyO6ZM0yEmz855jVYvAJ1TDfuOc7w6YTHyTWyG2ODU8f70yskFP4c = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$LWTP2bvBuSOM084xJYMhFG99yUs6rf8zgt5eQxY8jyCfoyO6ZM0yEmz855jVYvAJ1TDfuOc7w6YTHyTWyG2ODU8f70yskFP4c.m$$NPAxeyzad0rM0Z8kPIWXLR7HIZ2PVvtQ7tA7PC9zxmxR8M0Vnnb8yZIOjYQVknRsDW4pUErsmRBb6lhYwCTKFwzqFIAI6cjS4;
         return var2.getValue() == MioEnum1197.LINES;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private TracersModule m$$9Yx2hKNTDjKTSU7grpCIPCcMnB7dccQEknggA9jLE1boPQbr515flYLSoEOQoFgVaXFykDc1Vxvglmknb8iPkurDeKcA1oZrj;

      public VisibilityRule02(TracersModule var1) {
         this.m$$9Yx2hKNTDjKTSU7grpCIPCcMnB7dccQEknggA9jLE1boPQbr515flYLSoEOQoFgVaXFykDc1Vxvglmknb8iPkurDeKcA1oZrj = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$9Yx2hKNTDjKTSU7grpCIPCcMnB7dccQEknggA9jLE1boPQbr515flYLSoEOQoFgVaXFykDc1Vxvglmknb8iPkurDeKcA1oZrj.m$$NPAxeyzad0rM0Z8kPIWXLR7HIZ2PVvtQ7tA7PC9zxmxR8M0Vnnb8yZIOjYQVknRsDW4pUErsmRBb6lhYwCTKFwzqFIAI6cjS4;
         return var2.getValue() == MioEnum1197.MARKER;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private TracersModule m$$sEhujZBhVCSWWQFdK8AuXFwzNIjiTutMRKqFvVwhYGknfb37rFzVz1ov743X277SMUipffm7SyA8vOEslsHvaRqmlWYIg4X9I;

      public VisibilityRule03(TracersModule var1) {
         this.m$$sEhujZBhVCSWWQFdK8AuXFwzNIjiTutMRKqFvVwhYGknfb37rFzVz1ov743X277SMUipffm7SyA8vOEslsHvaRqmlWYIg4X9I = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$sEhujZBhVCSWWQFdK8AuXFwzNIjiTutMRKqFvVwhYGknfb37rFzVz1ov743X277SMUipffm7SyA8vOEslsHvaRqmlWYIg4X9I.m$$NPAxeyzad0rM0Z8kPIWXLR7HIZ2PVvtQ7tA7PC9zxmxR8M0Vnnb8yZIOjYQVknRsDW4pUErsmRBb6lhYwCTKFwzqFIAI6cjS4;
         return var2.getValue() == MioEnum1197.MARKER;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private TracersModule m$$KBu66296xoEzrTO3QDGyhsDWeEPihgRFTwB8lX4uzbya6FZ0Lr1Funk9exrl6w9UUeoHW5VGKEQNjlLPAtKBB3TkRdcd25J3D;

      public VisibilityRule04(TracersModule var1) {
         this.m$$KBu66296xoEzrTO3QDGyhsDWeEPihgRFTwB8lX4uzbya6FZ0Lr1Funk9exrl6w9UUeoHW5VGKEQNjlLPAtKBB3TkRdcd25J3D = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$KBu66296xoEzrTO3QDGyhsDWeEPihgRFTwB8lX4uzbya6FZ0Lr1Funk9exrl6w9UUeoHW5VGKEQNjlLPAtKBB3TkRdcd25J3D.m$$NPAxeyzad0rM0Z8kPIWXLR7HIZ2PVvtQ7tA7PC9zxmxR8M0Vnnb8yZIOjYQVknRsDW4pUErsmRBb6lhYwCTKFwzqFIAI6cjS4;
         return var2.getValue() == MioEnum1197.LINES;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private TracersModule m$$a39SwQpwlSshbYSdQ5EV15SxmMkMWQ9pu3jWRuV89TrELBfwR3d4Mly3nsNT9REH91cm5SHNEm9JVxq8BuijSZoL5Br9cFEy7;

      public VisibilityRule05(TracersModule var1) {
         this.m$$a39SwQpwlSshbYSdQ5EV15SxmMkMWQ9pu3jWRuV89TrELBfwR3d4Mly3nsNT9REH91cm5SHNEm9JVxq8BuijSZoL5Br9cFEy7 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$a39SwQpwlSshbYSdQ5EV15SxmMkMWQ9pu3jWRuV89TrELBfwR3d4Mly3nsNT9REH91cm5SHNEm9JVxq8BuijSZoL5Br9cFEy7.m$$NPAxeyzad0rM0Z8kPIWXLR7HIZ2PVvtQ7tA7PC9zxmxR8M0Vnnb8yZIOjYQVknRsDW4pUErsmRBb6lhYwCTKFwzqFIAI6cjS4;
         return var2.getValue() == MioEnum1197.LINES;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private TracersModule m$$JIn6jI9lvutBGKk2sSJze4JdaoA9GjpL4QaBMwyPBOBupnQMFkuRkg4gHYXbuNbqcSuTYBDq4QCrMWIbfsm7GeOSR5WHb0hVW;

      public VisibilityRule06(TracersModule var1) {
         this.m$$JIn6jI9lvutBGKk2sSJze4JdaoA9GjpL4QaBMwyPBOBupnQMFkuRkg4gHYXbuNbqcSuTYBDq4QCrMWIbfsm7GeOSR5WHb0hVW = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$JIn6jI9lvutBGKk2sSJze4JdaoA9GjpL4QaBMwyPBOBupnQMFkuRkg4gHYXbuNbqcSuTYBDq4QCrMWIbfsm7GeOSR5WHb0hVW.m$$NPAxeyzad0rM0Z8kPIWXLR7HIZ2PVvtQ7tA7PC9zxmxR8M0Vnnb8yZIOjYQVknRsDW4pUErsmRBb6lhYwCTKFwzqFIAI6cjS4;
         return var2.getValue() == MioEnum1197.MARKER;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
