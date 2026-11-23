package me.mioclient;

import com.google.gson.annotations.SerializedName;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.HoverEvent.ShowText;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public class MioType0167 implements MioContract1193 {
   @SerializedName("x")
   private final double m$$yyQcIBry9S389FCQa9cKWjN9y7eafTenSaY6lBabmFWL6qqIK1amRQpL4YgPU2oWvmYvGCmech9pgCnX3vLT1WwXgmkk3BhxY;
   @SerializedName("y")
   private final double m$$WOFoBVro2Xj7v8auNtWgXTSfYndDJzFHU6FEiHg5WiiaAEpLoxkvStBq48TmjZ1pGdgFgPyezdDin7ODnuJVcAh5umT70izD2;
   @SerializedName("z")
   private final double m$$yXNTfQyzUCHx1hxqMa7TEL1P50Npyis8faArAIIFjJeH8ELsBJ5PlZV2cpMumXA7yV5ncak1WDfD1NSENJWlcU20mA6fnwRqV;
   @SerializedName("name")
   private final String m$$mBfyzRLZSDdzbMFqBcA5DnyTwktLLowZsi0vi507enUGm0iAlJC5kfkLiXK6KyyBnGwP2mPmdMf66XMSy6RQxG1mtJoz1Rc22;
   @SerializedName("dimension")
   private final String m$$dmW5cv2AUboD9qKefSxMoypUPsNOXxZlbhEBZShpkVudc7lkXR6DE4iudiHFFelMyJqHll8SQg78eb3XHD8HmuanghuXo2Upk;
   @SerializedName("server")
   private final String m$$AujL3wb5jo3GQI0togqQbYzf6bRavuD2M2D55VbLbTKJQWzy4uvv1xumHnepnucVPgneiZXUD7V1ZHMtb9EvWuDYqku0mTVMl;
   @SerializedName("toggled")
   private boolean m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb;
   private transient Vec3d m$$RUnrZolpteqZtDv7e4wn0mjdWJCh7MQf9M3kIJyWIgwAEY6qCpLGuvc1foMAozEQES0WaqvYiqXZSX5bcBrarqOKP2XiwaglG;
   private static int protectionSeed = 426950;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0167(String var1, double var2, double var4, double var6, String var8, String var9) {
      double var11 = var2;
      MioType0167 var10 = this;
      this.m$$yyQcIBry9S389FCQa9cKWjN9y7eafTenSaY6lBabmFWL6qqIK1amRQpL4YgPU2oWvmYvGCmech9pgCnX3vLT1WwXgmkk3BhxY = var10.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(
         var11
      );
      double var14 = var4;
      MioType0167 var13 = this;
      this.m$$WOFoBVro2Xj7v8auNtWgXTSfYndDJzFHU6FEiHg5WiiaAEpLoxkvStBq48TmjZ1pGdgFgPyezdDin7ODnuJVcAh5umT70izD2 = var13.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(
         var14
      );
      double var17 = var6;
      MioType0167 var16 = this;
      this.m$$yXNTfQyzUCHx1hxqMa7TEL1P50Npyis8faArAIIFjJeH8ELsBJ5PlZV2cpMumXA7yV5ncak1WDfD1NSENJWlcU20mA6fnwRqV = var16.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(
         var17
      );
      this.m$$dmW5cv2AUboD9qKefSxMoypUPsNOXxZlbhEBZShpkVudc7lkXR6DE4iudiHFFelMyJqHll8SQg78eb3XHD8HmuanghuXo2Upk = var8;
      this.m$$AujL3wb5jo3GQI0togqQbYzf6bRavuD2M2D55VbLbTKJQWzy4uvv1xumHnepnucVPgneiZXUD7V1ZHMtb9EvWuDYqku0mTVMl = var9;
      this.m$$mBfyzRLZSDdzbMFqBcA5DnyTwktLLowZsi0vi507enUGm0iAlJC5kfkLiXK6KyyBnGwP2mPmdMf66XMSy6RQxG1mtJoz1Rc22 = var1;
      this.m$$RUnrZolpteqZtDv7e4wn0mjdWJCh7MQf9M3kIJyWIgwAEY6qCpLGuvc1foMAozEQES0WaqvYiqXZSX5bcBrarqOKP2XiwaglG = new Vec3d(var2, var4, var6);
      this.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb = true;
   }

   public MioType0167(String var1, Vec3d var2, String var3, String var4) {
      this(var1, var2.x, var2.y, var2.z, var3, var4);
   }

   public double m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms(int var1) {
      return this.m$$yyQcIBry9S389FCQa9cKWjN9y7eafTenSaY6lBabmFWL6qqIK1amRQpL4YgPU2oWvmYvGCmech9pgCnX3vLT1WwXgmkk3BhxY;
   }

   public double m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb(int var1) {
      return this.m$$WOFoBVro2Xj7v8auNtWgXTSfYndDJzFHU6FEiHg5WiiaAEpLoxkvStBq48TmjZ1pGdgFgPyezdDin7ODnuJVcAh5umT70izD2;
   }

   public double m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj(int var1) {
      return this.m$$yXNTfQyzUCHx1hxqMa7TEL1P50Npyis8faArAIIFjJeH8ELsBJ5PlZV2cpMumXA7yV5ncak1WDfD1NSENJWlcU20mA6fnwRqV;
   }

   public String m$$q0yakKmBIB3CddBhGX50aGZ9rbdqeffRzRxkBqGIm7QWjZFpsqiXDZglccVqhrTVKzgWJYqnYNBeOV3AB4bmyJjppRd6WGx9y(int var1) {
      return this.m$$dmW5cv2AUboD9qKefSxMoypUPsNOXxZlbhEBZShpkVudc7lkXR6DE4iudiHFFelMyJqHll8SQg78eb3XHD8HmuanghuXo2Upk;
   }

   public String m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(int var1) {
      return this.m$$AujL3wb5jo3GQI0togqQbYzf6bRavuD2M2D55VbLbTKJQWzy4uvv1xumHnepnucVPgneiZXUD7V1ZHMtb9EvWuDYqku0mTVMl;
   }

   public double m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(Vec3d var1, int var2) {
      int var4 = ((1029966715 + (protectionSeed ^ var2) ^ 29) >>> 10 | (1029966715 + (protectionSeed ^ var2) ^ 29) << 22) - (var2 << 14)
         ^ protectionSeed >>> 15;
      MioType0167 var3 = this;
      Vec3d var6 = var3.m$$S8MCFSIQGLTp1nYaq2I82VPgZufw1eedmj6wNOs17Oxa1Nbj1UhtaaTmi8BkesSkk0i843KA2QQSpN6dYpHlwxHt1BYBSEyYG(var4);
      Vec3d var5 = var1;
      return var5.distanceTo(var6);
   }

   public double m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(double var1) {
      byte var5 = 1;
      double var3 = var1;
      return MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var5);
   }

   public boolean isToggled() {
      return this.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb;
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(boolean var1) {
      this.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb = var1;
   }

   public Vec3d m$$S8MCFSIQGLTp1nYaq2I82VPgZufw1eedmj6wNOs17Oxa1Nbj1UhtaaTmi8BkesSkk0i843KA2QQSpN6dYpHlwxHt1BYBSEyYG(int var1) {
      if (this.m$$RUnrZolpteqZtDv7e4wn0mjdWJCh7MQf9M3kIJyWIgwAEY6qCpLGuvc1foMAozEQES0WaqvYiqXZSX5bcBrarqOKP2XiwaglG == null) {
         this.m$$RUnrZolpteqZtDv7e4wn0mjdWJCh7MQf9M3kIJyWIgwAEY6qCpLGuvc1foMAozEQES0WaqvYiqXZSX5bcBrarqOKP2XiwaglG = new Vec3d(
            this.m$$yyQcIBry9S389FCQa9cKWjN9y7eafTenSaY6lBabmFWL6qqIK1amRQpL4YgPU2oWvmYvGCmech9pgCnX3vLT1WwXgmkk3BhxY,
            this.m$$WOFoBVro2Xj7v8auNtWgXTSfYndDJzFHU6FEiHg5WiiaAEpLoxkvStBq48TmjZ1pGdgFgPyezdDin7ODnuJVcAh5umT70izD2,
            this.m$$yXNTfQyzUCHx1hxqMa7TEL1P50Npyis8faArAIIFjJeH8ELsBJ5PlZV2cpMumXA7yV5ncak1WDfD1NSENJWlcU20mA6fnwRqV
         );
      }

      return this.m$$RUnrZolpteqZtDv7e4wn0mjdWJCh7MQf9M3kIJyWIgwAEY6qCpLGuvc1foMAozEQES0WaqvYiqXZSX5bcBrarqOKP2XiwaglG;
   }

   public boolean m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(String var1, String var2, int var3) {
      MioType0167 var4 = this;
      if (var4.getName().equals(var1)) {
         int var6 = (-1676992185 ^ protectionSeed << 2) - (~protectionSeed | var3) ^ var3 >>> 1;
         MioType0167 var5 = this;
         String var10000 = var5.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var6);
         String var8 = var2;
         String var7 = var10000;
         if (var7.equalsIgnoreCase(var8)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public String getName() {
      return this.m$$mBfyzRLZSDdzbMFqBcA5DnyTwktLLowZsi0vi507enUGm0iAlJC5kfkLiXK6KyyBnGwP2mPmdMf66XMSy6RQxG1mtJoz1Rc22;
   }

   @Override
   public Text m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf() {
      String var10000 = recoveredText$0();
      Object[] var10001 = new Object[((int)(b(18211, 6216685098620186062L) - (protectionSeed & 65535)) & 65535) << 16
         | (int)((protectionSeed >>> 16 & 65535) - b(3651, 3615859336750736559L)) & 65535];
      var10001[0] = this.m$$mBfyzRLZSDdzbMFqBcA5DnyTwktLLowZsi0vi507enUGm0iAlJC5kfkLiXK6KyyBnGwP2mPmdMf66XMSy6RQxG1mtJoz1Rc22;
      double var5 = this.m$$yyQcIBry9S389FCQa9cKWjN9y7eafTenSaY6lBabmFWL6qqIK1amRQpL4YgPU2oWvmYvGCmech9pgCnX3vLT1WwXgmkk3BhxY;
      var10001[1] = var5;
      int var10003 = ((929599816 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (929599816 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
         ^ protectionSeed << 8;
      double var7 = this.m$$WOFoBVro2Xj7v8auNtWgXTSfYndDJzFHU6FEiHg5WiiaAEpLoxkvStBq48TmjZ1pGdgFgPyezdDin7ODnuJVcAh5umT70izD2;
      var10001[var10003] = var7;
      var10003 = (13094 ^ protectionSeed >>> 16 & 65535) << 16 | 47271 - (protectionSeed & 65535) & 65535;
      double var9 = this.m$$yXNTfQyzUCHx1hxqMa7TEL1P50Npyis8faArAIIFjJeH8ELsBJ5PlZV2cpMumXA7yV5ncak1WDfD1NSENJWlcU20mA6fnwRqV;
      var10001[var10003] = var9;
      var10001[858209822 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed] = this.m$$dmW5cv2AUboD9qKefSxMoypUPsNOXxZlbhEBZShpkVudc7lkXR6DE4iudiHFFelMyJqHll8SQg78eb3XHD8HmuanghuXo2Upk;
      var10001[(~(-17461 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)] = this.m$$AujL3wb5jo3GQI0togqQbYzf6bRavuD2M2D55VbLbTKJQWzy4uvv1xumHnepnucVPgneiZXUD7V1ZHMtb9EvWuDYqku0mTVMl;
      var10003 = ((12906093 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (12906093 ^ protectionSeed ^ protectionSeed << 1) << 29)
         ^ protectionSeed
         ^ protectionSeed >>> 1;
      boolean var11 = this.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb;
      var10001[var10003] = var11;
      Object[] var13 = var10001;
      String var12 = var10000;
      String var1 = String.format(var12, var13);
      var10000 = recoveredText$1();
      var10001 = new Object[858209828 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed];
      int var14 = (-1547726883 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535);
      var10001[0] = MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var14);
      MioType0167 var15 = this;
      var10001[1] = var15.getName();
      Object[] var17 = var10001;
      String var16 = var10000;
      String var2 = var16.formatted(var17);
      String var18 = var1;
      MutableText var10002 = Text.literal(var18);
      UnaryOperator<Style> lambdaLocal20 = var0 -> {
         Formatting var2x = Formatting.GRAY;
         Style var1x = var0;
         return var1x.withFormatting(var2x);
      };
      MutableText var19 = var10002;
      ShowText var3 = new ShowText(var19.styled(lambdaLocal20));
      RunCommand var4 = new RunCommand(var2);
      String var21 = this.m$$mBfyzRLZSDdzbMFqBcA5DnyTwktLLowZsi0vi507enUGm0iAlJC5kfkLiXK6KyyBnGwP2mPmdMf66XMSy6RQxG1mtJoz1Rc22;
      MutableText var25 = Text.literal(var21);
      UnaryOperator<Style> lambdaLocal23 = var3x -> {
         HoverEvent var5x = var3;
         Style var4x = var3x;
         Style var10000x = var4x.withHoverEvent(var5x);
         ClickEvent var7x = var4;
         Style var6 = var10000x;
         var10000x = var6.withClickEvent(var7x);
         Supplier<Integer> lambdaLocal9 = this::m$$70Nyi9yK71S1NVJWANuszgDCdHblXDcv9hxF3IqjBHPxVd8d1dttexbotTyCqKFW7JHilbl6i5ZE66ufIecHpSMyWfMRapMZW;
         Style var8 = var10000x;
         return MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, lambdaLocal9);
      };
      MutableText var22 = var25;
      return var22.styled(lambdaLocal23);
   }

   private int m$$70Nyi9yK71S1NVJWANuszgDCdHblXDcv9hxF3IqjBHPxVd8d1dttexbotTyCqKFW7JHilbl6i5ZE66ufIecHpSMyWfMRapMZW() {
      MioType0167 var1 = this;
      int var10000;
      if (var1.isToggled()) {
         var10000 = -1;
      } else {
         Formatting var2 = Formatting.GRAY;
         Integer var3 = var2.getColorValue();
         var10000 = var3;
      }

      return var10000;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 10989) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   private static void a() {
      g[0] = "\bT#b0v\u0006]dj7mK\\)+l*\u0015\\ZK\u001c.\u001f\u0002nm\u0011qT`:V2\\/Bha\u001bxTpygm/\u0010\u0004A;:s\u0003\u0002oI,p\u0006_x@\u0016z&wJb4Q\u0011ItBli\u0000I`n\u0001_?uD8\u001eh\u001drI{/k,wG;\u000eHSU8Km!&R^{l";
      g[1] = "^\u0003QCT\\U\f@\f)DF\u000bIE";
      g[2] = boolean.class;
      h[2] = "java/lang/Boolean";
      g[3] = int.class;
      h[3] = "java/lang/Integer";
      g[4] = "b]<[\u000eQb]+\u0007\u0002^x\u0016+\u0019\u0002K\u007fgz@[\u000b";
      g[5] = "cC\u0003f\bVcC\u0014:\u0004Yy\b\u0014$\u0004L~yFzQ";
      g[6] = "pF\u001d\f\u001c~{I\fCp}uK\u000e\f\\";
      g[7] = "&\u0017K0\u0006}S7@?\u0017229K4\u0013hF";
      g[8] = "\u0004\u0018\u000fSl\u0001\n\u0011H[k\u001aG\u0010\u0005\u001ar\rQ*\u0018Pc\u0005\u001bHWK}\u001fQ-\u0018Rv\u0006\u001e+cDg\u0003\u0005HK\u007f0;\u001d4\u0018_p)<?EYpX1\n\u0013m_\"\u000b\u0010VHC4\u0003\u0017sLS;\u0002\u0010tU\\\\%3DndZ;0EmJ\b\u001a*RN}\u00059\u000bNMg?+/mVb";
      g[9] = "j`I$!pj`^x-\u007fp+^f-jwZ\u000f?z(";
      g[10] = "\u001dp8P%$\u001dp/\f)+\u0007;/\u0012)>\u0000JyL}}";
      g[11] = "`b`7\u0006,kmqxl/\u007faz3";
      g[12] = double.class;
      h[12] = "java/lang/Double";
      g[13] = "0[ZX{AE{QWj\u000e$uZ\\nTP";
      g[14] = "unuT\u0011\u0006kfo\u001bY\u0006qlw\\P\u001d1ZmTM\nP\u007ffG^\u0007p}";
      g[15] = "Wi9/\u0015\u0015Y`~'\u0012\u000e\u0014a3f99MIr.7LuaRq\u0010=UhF$2B\fKs)\u0005+H;`6I\u0014X\u007f\u007f\u00145?tjq\u0005>5x;b(>5bHp(\u001d)ImC\u0005=-\u007f{~z13kn|\u00036M\bk\u007f\u0014J#N\\].\u001b\u001c\u000eY \u000f0\u001fn5R\u000f=";
      g[16] = long.class;
      h[16] = "java/lang/Long";
      g[17] = "gt;n\u000e'gt,2\u0002(}?,,\u0002=zN}tP";
      g[18] = "h\u0013@\u000f\u00186c\u001cQ@\u007f4v\u0017Q\u000bD";
      g[19] = "\f$gMr\u0001\u0002- Eu\u001aO,m\u0004l_)\u0004'OM\t\u0007\u0018\u001db*\u0007\u0019(\u0013CP>\u000f\u0016pgs\\&(\u0000h#\u000f1\t\u0002\u0018w8&\"\u0000Ww\u0002\u001b,\u001fiT\u0003\u0013y8\u0012xW39%z}=\u0019 *n(\u0006Vx\u0018BK\u0006&\u0010(va\u0018(\u00191iy>*\u000b%ZX,\u0017\t{X|";
      g[20] = "\\F\u007f\u001e\u000f\\\\FhB\u0003SF\rh\\\u0003FA|9\u0005W\r";
      g[21] = "W~\u0007*\u0004!W~\u0010v\b.M5\u0010h\b;JDA1_p";
      g[22] = "#M\u0001r1m-DFz6v`E\u000b;\u00004'_^H\u000fZ \u001bLSiX\u001f\u001aWt\u00021\u0017`\u001dIl[\u0019\u0018ko\u0010M\"\u001cEq/U\tzYm>T\"`ZW\u000e@wf\u001bv\u000ew\f~\u001fU\u00176\"O^X70\u0014[\u001cy M|[\u001cj e7\u001ccn4J<gDH\u001ej\u007fFc{\u0015";
      g[23] = "O,A[-RQ$[\u0014eRK.CSlI\u000b\u001eBJsKL(E";
      g[24] = "\u001c\rpERj\u0017\u0002a\n3d\u001c\teP";
      g[25] = "\u0002\n\u001cz=\\SS\u0013\u001ao\tOq\u0005\u007fmdIR\u0003dp[UK\u000f\u001a";
      g[26] = "\u0015\u0000!j2^J\t1|^BB\u000e<q2p\u0015Mc.`'\u0014\u0003%&n_H\u0010f.^\u001d]\u000f z'BT\u001f6\u0016";
      g[27] = "edPDU'4=_$\r3x\u0002\u0010a#Q\u000f\u0018yk,C,`Fu\u0001fn\u0018\u0010\u001e6G;\u000b]J\u0017&94LA\n!+\u001fg_Q \u0013)I\u001d.u6`}D\u0014v=\u0005EEXU74[\u007f\u000b|l8\u0010\u0018S\\\u001dcy}3g\u0012gLu\u0010_0&Pd\u0014&\u001e\bj\u007f%n\u0005\u0016 \u001eTy+c\u0011@\u0004xiYKMP&$<\u001b\u001a\u000byT";
      g[28] = "K\u0005Wx_K_\u0013V.fDF\u001eu}\u0002XMb\u0011(\u0000Z\u001aSOx\u0001\u0018 ";
      g[29] = "[\nF0Ik\t\u0003My*i\u000e\u0004RlmygYB\u007fMm\\QNh\u0017\u0017[\nF0Ik\t\u0003My*";
      g[30] = "]3\u0003t>\u000e\rdX+N\u000e[&[*\"<\u000fb\u0001wN\u0000_b\u0002=+P\b9]M~\u001aK8V}<\u0016Dc;";
      g[31] = "\u0004b\u001cY\u0016\u001cU;\u00139N\b\u001906wwHY\u0016WVtmU\u0016]\tial\u00020{bCP?\u0014]ZK|o%Fs\u001cE\u00013^hCoc\u001d\u0000Q^\u000b\u0015\u0006cTg^$\u0011_\u0011@j!\u0012\u0000Ivdg\r\u0000ZnM\u0014'{\u0010DN\u0010\u0017y`yM\u00120fh\u0014\u000e\u0007WRV\u001ex\u0016l\tZYW2\\KVV\f_\\HVFXo\u001eDY\u001d5";
      g[32] = "z(d\u0002fff1h|x>z(b\u0000\u0016#e\"u\f)?|.\u000bM}=8.f\u0010&:gMq\u0019y'prm\u0000uY";
      g[33] = "rT\r\u0005 ~2\u0010\u0010\u0001Be`B3Z0M\u0002$\nr\u0001y\u0010#0C!g \u0017\tb\u001di\u00005\tc)[0\r\u0004DzG\u0015P9E\u0003a+T1{%p<_\u0001D\u0000O)\f\u0002q'@\n0\u0010Y\b\u007f=\t4z\u0010K#\u001c\n[\u0006jqV\u001aR,Op\u0015/Q\u0018~3\b[|{r\u000f.\u0019=x<*\u0011Q\f&l+SkG'o2\u001eT[>cL";
      g[34] = "8o\u001d8\u001e?~`@#{0k\u007fM5\u0017\u0002:8\u0011mCU|fB,\u000bj`\u007fNRD6}hH8\u00161y<-";
      g[35] = "=\u0002\u0002\u0006\u0016\u0002l[\rfJAPX\u001d\tOW`?K\u000bU]v\u0004C\u0007B\u0007\f";
      g[36] = "m=\u0017Me^q$\u001b3x\u0018j1\u001cHT\u000eq?\u0002^^\bl5xIp\u000ei(GUi\u0002\u0017a\u0015Mr\u001b,i\u0019Z(a";
      g[37] = "\u0002\u007ft\u000fBT\u000e79I{},>\u0018b\u001aD\u0007%tiF\u0016\u0016\u0006\u0016wDv1!-H\u001e\u0017U\u0006.A\n\u00171\u0006sS2t\u0019\u0018\u0019\u000e\u0004v!\u000b X\u0006K*x#\u000f5B&!\u0006I7U1)\u0014o#T7\u0016xy?J(y+I\tAT\u0005.n+i\u0006\u007f\u0018h;D\"\u00019\n;_\b\n\t3\u0011N\u0010;t]\nT\u00056I\tGI\u0017|xW\u0017HUF";
      g[38] = "\\\u0007[\u0010\u001cj\u0012\u0005\\K,d\n\u001cD\u001ektcHH\u000eNwS\nD\u0001\u0015\u001a\\\u0007[\u0010\u001cj\u0012\u0005\\K,";
      g[39] = "\u0006\u001b1\u001eJL\u001a\u0002=`T\u0014\u0006\u001b7\u001cF\u001e\u0010~o\u000b^K\u001f\u00132PY\u0014|\u0004;\u000fD\u0003C\u0018\"\u0003:";
      g[40] = "\u0001\u0017s\u00078j^\u001ec\u0011TvV\u0019n\u001c8D\u0002]?Fd\u0013V]rJhh\u0005_4AT)I\u0018r\u0017-v@\bd{";
      g[41] = "\u0012{6zX0Nhurh-Dv/-\u0004\u001f\u00141uJ\u0003/Ufv$\u00179T0O";
      g[42] = "CF&y\u007fk\u001cO6o\u0013w\u0014H;b\u007fE@\fj9\"\u0012\u0014Ldl}|\u0004E:u\u0013(\u000bI'ijw\u0002Y1\u0005";
      g[43] = "voi8-G'6fXuSk\u000fv9*'\u0019=G\u0007}:x\u0013)\u0015-\u000f>\u000bxd/\u001f:/e(,8\u0019\u0010S'`D<\u0018Z6v>\b\tC9h4}\u001fT9L/!\nP*K\u0001'\u0003ba@\u000f9+{co/\r/k\u0015ND.9 *S\u00019\u0013h&l@\u0006ir\u0019I\"$o\u0019b,\u00198h(<|\u0018zRc=\u007f\u00017m\u007f$s\u007f";
      g[44] = "2TrE\u0005o#LmJnzp\u0018Oo?t\u000e\tus\b~<WzO\u000fb\u0012eJJ\"e\u0000Z/B\u0013%\u0010\u007fJS\"y$]kP'T3qj\u0014\u000fc!f+RW`7f\"p\u000bZ\u0017eQ\u00175ccIrp\u0004r\u001bobv>F\u0006QUD\rM'qtv\u0012D2Jh\u0010QY\u0016UV/Tm!H\u007fV\u000bd1^\u0013@\u0005n6Dq\u0015\u001ft94)]\u0013c0MvT\u0003u\\";
      g[45] = ",#W\u0006\u0016r.:V\u0016y)lmq:('\u0012|K&\u001f- \"D\u001a\u00181\u000e\u0010t\u001f56\u001c/\u0011\u0017\u0004v\f\nt\u00065*8(U\u00050\u0007/\u0004TA\u00180=\u0013\u0015\u0007@3+\u0013\u001c%\u001c\t\u000b\u0010oB\"0\u007f<L%\u0013!\u0007\u001a\\#)\u0015\u001a$k\u0011\u001a\u001e;\u0004J#\u0005\u0017.?VEF\n\n hzI==#@J\u000b12x-@E*?{\u001c\u001e\u0015+}A\u001d\u000b\u0004.-q_\u0007\u000bu@";
      g[46] = "9u\u0003/\u001d}kr\u0007{xrkj\u0018#\u0014@<)FuD\u00177jH4\u0015q<l\u0011{x(em\u0013!\u0012zbiGD";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "%s's info:\nx: %.1f\ny: %.1f\nz: %.1f\ndimension: %s\nserver: %s\ntoggled: %b";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "%swaypoints toggle %s";
   }

   static {
      String[] var25 = new String[]{
         "\tQ\u0087D\u0013\u00fc(\u00bd\u00c9'\u00b1\u00e1Gk\u00b0g\u00a6a\u00c9\u00ffH\u0089Q;\u009a\u00eaN\u008d\u00b8\u00a4O\u009eY^6\u0005\u00e4%\u00bd\n\r\u008b\u00d3[\u00c2\u00e8\u0000J\u008b'_\u008bT(@\u00f6\u0014\u0086\u00d5[\u00d3O\u00e7\f\u001bo\u00e6\u001e\u0014\u009b\u00c4",
         "#\u00d6\u0092\u00a6\u00b2\u00e9o*\u0001u\u00f0tw\u00c5s]\u0089E\u00f0DI"
      };
      a = var25;
      String[] var26 = new String[2];
      b = var26;
      long[] var27 = new long[]{
         8645463347503714669L,
         1445695710479300647L,
         7028717700048352512L,
         291726203463188194L,
         -7487363657874838536L,
         1632958908761036687L,
         535309608649287350L,
         5123358947936524874L,
         4281068323092925434L,
         6175607351449131046L,
         4989871684988911934L,
         -6341707730823277550L,
         1023924227773185346L,
         7990152438166946700L,
         -6689553001695792247L,
         -3823507030916076900L,
         -8051035354474011728L,
         -6300794183981061479L,
         -5155102447850348629L,
         -430275427270909205L,
         -920280654323342359L,
         -4062910575829788169L,
         -3320766284610626126L,
         4129728897163938612L,
         -8813030880236555603L,
         -4757823050333142713L,
         -4686990507701720708L,
         5377886389493597546L,
         1703727343031352657L,
         217349461938278165L,
         5614454661893663506L
      };
      c = var27;
      Integer[] var28 = new Integer[31];
      d = var28;
      long[] var29 = new long[]{6216685098620212586L, 3615859336750733232L, 5886334223927115636L};
      e = var29;
      Long[] var30 = new Long[3];
      f = var30;
      Object[] var31 = new Object[]{
         "\bT#b0v\u0006]dj7mK\\)+l*\u0015\\ZK\u001c.\u001f\u0002nm\u0011qT`:V2\\/Bha\u001bxTpygm/\u0010\u0004A;:s\u0003\u0002oI,p\u0006_x@\u0016z&wJb4Q\u0011ItBli\u0000I`n\u0001_?uD8\u001eh\u001drI{/k,wG;\u000eHSU8Km!&R^{l",
         "^\u0003QCT\\U\f@\f)DF\u000bIE",
         boolean.class,
         int.class,
         "b]<[\u000eQb]+\u0007\u0002^x\u0016+\u0019\u0002K\u007fgz@[\u000b",
         "cC\u0003f\bVcC\u0014:\u0004Yy\b\u0014$\u0004L~yFzQ",
         "pF\u001d\f\u001c~{I\fCp}uK\u000e\f\\",
         "&\u0017K0\u0006}S7@?\u0017229K4\u0013hF",
         "\u0004\u0018\u000fSl\u0001\n\u0011H[k\u001aG\u0010\u0005\u001ar\rQ*\u0018Pc\u0005\u001bHWK}\u001fQ-\u0018Rv\u0006\u001e+cDg\u0003\u0005HK\u007f0;\u001d4\u0018_p)<?EYpX1\n\u0013m_\"\u000b\u0010VHC4\u0003\u0017sLS;\u0002\u0010tU\\\\%3DndZ;0EmJ\b\u001a*RN}\u00059\u000bNMg?+/mVb",
         "j`I$!pj`^x-\u007fp+^f-jwZ\u000f?z(",
         "\u001dp8P%$\u001dp/\f)+\u0007;/\u0012)>\u0000JyL}}",
         "`b`7\u0006,kmqxl/\u007faz3",
         double.class,
         "0[ZX{AE{QWj\u000e$uZ\\nTP",
         "unuT\u0011\u0006kfo\u001bY\u0006qlw\\P\u001d1ZmTM\nP\u007ffG^\u0007p}",
         "Wi9/\u0015\u0015Y`~'\u0012\u000e\u0014a3f99MIr.7LuaRq\u0010=UhF$2B\fKs)\u0005+H;`6I\u0014X\u007f\u007f\u00145?tjq\u0005>5x;b(>5bHp(\u001d)ImC\u0005=-\u007f{~z13kn|\u00036M\bk\u007f\u0014J#N\\].\u001b\u001c\u000eY \u000f0\u001fn5R\u000f=",
         long.class,
         "gt;n\u000e'gt,2\u0002(}?,,\u0002=zN}tP",
         "h\u0013@\u000f\u00186c\u001cQ@\u007f4v\u0017Q\u000bD",
         "\f$gMr\u0001\u0002- Eu\u001aO,m\u0004l_)\u0004'OM\t\u0007\u0018\u001db*\u0007\u0019(\u0013CP>\u000f\u0016pgs\\&(\u0000h#\u000f1\t\u0002\u0018w8&\"\u0000Ww\u0002\u001b,\u001fiT\u0003\u0013y8\u0012xW39%z}=\u0019 *n(\u0006Vx\u0018BK\u0006&\u0010(va\u0018(\u00191iy>*\u000b%ZX,\u0017\t{X|",
         "\\F\u007f\u001e\u000f\\\\FhB\u0003SF\rh\\\u0003FA|9\u0005W\r",
         "W~\u0007*\u0004!W~\u0010v\b.M5\u0010h\b;JDA1_p",
         "#M\u0001r1m-DFz6v`E\u000b;\u00004'_^H\u000fZ \u001bLSiX\u001f\u001aWt\u00021\u0017`\u001dIl[\u0019\u0018ko\u0010M\"\u001cEq/U\tzYm>T\"`ZW\u000e@wf\u001bv\u000ew\f~\u001fU\u00176\"O^X70\u0014[\u001cy M|[\u001cj e7\u001ccn4J<gDH\u001ej\u007fFc{\u0015",
         "O,A[-RQ$[\u0014eRK.CSlI\u000b\u001eBJsKL(E",
         "\u001c\rpERj\u0017\u0002a\n3d\u001c\teP",
         "\u0002\n\u001cz=\\SS\u0013\u001ao\tOq\u0005\u007fmdIR\u0003dp[UK\u000f\u001a",
         "\u0015\u0000!j2^J\t1|^BB\u000e<q2p\u0015Mc.`'\u0014\u0003%&n_H\u0010f.^\u001d]\u000f z'BT\u001f6\u0016",
         "edPDU'4=_$\r3x\u0002\u0010a#Q\u000f\u0018yk,C,`Fu\u0001fn\u0018\u0010\u001e6G;\u000b]J\u0017&94LA\n!+\u001fg_Q \u0013)I\u001d.u6`}D\u0014v=\u0005EEXU74[\u007f\u000b|l8\u0010\u0018S\\\u001dcy}3g\u0012gLu\u0010_0&Pd\u0014&\u001e\bj\u007f%n\u0005\u0016 \u001eTy+c\u0011@\u0004xiYKMP&$<\u001b\u001a\u000byT",
         "K\u0005Wx_K_\u0013V.fDF\u001eu}\u0002XMb\u0011(\u0000Z\u001aSOx\u0001\u0018 ",
         "[\nF0Ik\t\u0003My*i\u000e\u0004RlmygYB\u007fMm\\QNh\u0017\u0017[\nF0Ik\t\u0003My*",
         "]3\u0003t>\u000e\rdX+N\u000e[&[*\"<\u000fb\u0001wN\u0000_b\u0002=+P\b9]M~\u001aK8V}<\u0016Dc;",
         "\u0004b\u001cY\u0016\u001cU;\u00139N\b\u001906wwHY\u0016WVtmU\u0016]\tial\u00020{bCP?\u0014]ZK|o%Fs\u001cE\u00013^hCoc\u001d\u0000Q^\u000b\u0015\u0006cTg^$\u0011_\u0011@j!\u0012\u0000Ivdg\r\u0000ZnM\u0014'{\u0010DN\u0010\u0017y`yM\u00120fh\u0014\u000e\u0007WRV\u001ex\u0016l\tZYW2\\KVV\f_\\HVFXo\u001eDY\u001d5",
         "z(d\u0002fff1h|x>z(b\u0000\u0016#e\"u\f)?|.\u000bM}=8.f\u0010&:gMq\u0019y'prm\u0000uY",
         "rT\r\u0005 ~2\u0010\u0010\u0001Be`B3Z0M\u0002$\nr\u0001y\u0010#0C!g \u0017\tb\u001di\u00005\tc)[0\r\u0004DzG\u0015P9E\u0003a+T1{%p<_\u0001D\u0000O)\f\u0002q'@\n0\u0010Y\b\u007f=\t4z\u0010K#\u001c\n[\u0006jqV\u001aR,Op\u0015/Q\u0018~3\b[|{r\u000f.\u0019=x<*\u0011Q\f&l+SkG'o2\u001eT[>cL",
         "8o\u001d8\u001e?~`@#{0k\u007fM5\u0017\u0002:8\u0011mCU|fB,\u000bj`\u007fNRD6}hH8\u00161y<-",
         "=\u0002\u0002\u0006\u0016\u0002l[\rfJAPX\u001d\tOW`?K\u000bU]v\u0004C\u0007B\u0007\f",
         "m=\u0017Me^q$\u001b3x\u0018j1\u001cHT\u000eq?\u0002^^\bl5xIp\u000ei(GUi\u0002\u0017a\u0015Mr\u001b,i\u0019Z(a",
         "\u0002\u007ft\u000fBT\u000e79I{},>\u0018b\u001aD\u0007%tiF\u0016\u0016\u0006\u0016wDv1!-H\u001e\u0017U\u0006.A\n\u00171\u0006sS2t\u0019\u0018\u0019\u000e\u0004v!\u000b X\u0006K*x#\u000f5B&!\u0006I7U1)\u0014o#T7\u0016xy?J(y+I\tAT\u0005.n+i\u0006\u007f\u0018h;D\"\u00019\n;_\b\n\t3\u0011N\u0010;t]\nT\u00056I\tGI\u0017|xW\u0017HUF",
         "\\\u0007[\u0010\u001cj\u0012\u0005\\K,d\n\u001cD\u001ektcHH\u000eNwS\nD\u0001\u0015\u001a\\\u0007[\u0010\u001cj\u0012\u0005\\K,",
         "\u0006\u001b1\u001eJL\u001a\u0002=`T\u0014\u0006\u001b7\u001cF\u001e\u0010~o\u000b^K\u001f\u00132PY\u0014|\u0004;\u000fD\u0003C\u0018\"\u0003:",
         "\u0001\u0017s\u00078j^\u001ec\u0011TvV\u0019n\u001c8D\u0002]?Fd\u0013V]rJhh\u0005_4AT)I\u0018r\u0017-v@\bd{",
         "\u0012{6zX0Nhurh-Dv/-\u0004\u001f\u00141uJ\u0003/Ufv$\u00179T0O",
         "CF&y\u007fk\u001cO6o\u0013w\u0014H;b\u007fE@\fj9\"\u0012\u0014Ldl}|\u0004E:u\u0013(\u000bI'ijw\u0002Y1\u0005",
         "voi8-G'6fXuSk\u000fv9*'\u0019=G\u0007}:x\u0013)\u0015-\u000f>\u000bxd/\u001f:/e(,8\u0019\u0010S'`D<\u0018Z6v>\b\tC9h4}\u001fT9L/!\nP*K\u0001'\u0003ba@\u000f9+{co/\r/k\u0015ND.9 *S\u00019\u0013h&l@\u0006ir\u0019I\"$o\u0019b,\u00198h(<|\u0018zRc=\u007f\u00017m\u007f$s\u007f",
         "2TrE\u0005o#LmJnzp\u0018Oo?t\u000e\tus\b~<WzO\u000fb\u0012eJJ\"e\u0000Z/B\u0013%\u0010\u007fJS\"y$]kP'T3qj\u0014\u000fc!f+RW`7f\"p\u000bZ\u0017eQ\u00175ccIrp\u0004r\u001bobv>F\u0006QUD\rM'qtv\u0012D2Jh\u0010QY\u0016UV/Tm!H\u007fV\u000bd1^\u0013@\u0005n6Dq\u0015\u001ft94)]\u0013c0MvT\u0003u\\",
         ",#W\u0006\u0016r.:V\u0016y)lmq:('\u0012|K&\u001f- \"D\u001a\u00181\u000e\u0010t\u001f56\u001c/\u0011\u0017\u0004v\f\nt\u00065*8(U\u00050\u0007/\u0004TA\u00180=\u0013\u0015\u0007@3+\u0013\u001c%\u001c\t\u000b\u0010oB\"0\u007f<L%\u0013!\u0007\u001a\\#)\u0015\u001a$k\u0011\u001a\u001e;\u0004J#\u0005\u0017.?VEF\n\n hzI==#@J\u000b12x-@E*?{\u001c\u001e\u0015+}A\u001d\u000b\u0004.-q_\u0007\u000bu@",
         "9u\u0003/\u001d}kr\u0007{xrkj\u0018#\u0014@<)FuD\u00177jH4\u0015q<l\u0011{x(em\u0013!\u0012zbiGD"
      };
      g = var31;
      String[] var32 = new String[47];
      var32[2] = "java/lang/Boolean";
      var32[3] = "java/lang/Integer";
      var32[12] = "java/lang/Double";
      var32[16] = "java/lang/Long";
      h = var32;
      long var23 = b(5423, 6380907828734738368L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var23);
   }
}
