package me.mioclient;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import net.minecraft.client.option.GameOptions;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.util.crash.CrashException;

public class SkinFlickerModule extends Module {
   private static final PlayerModelPart[] m$$HQF49nTBtuufTEnoedzePrFfPbuLuBl4u5KMgiXvufTIqr7cLJ3XYm9UxWQ7dwqzWvhSckyR8VZTQrs6arN22ZcYiPVVOQ4vA = new PlayerModelPart[]{
      PlayerModelPart.LEFT_SLEEVE,
      PlayerModelPart.JACKET,
      PlayerModelPart.HAT,
      PlayerModelPart.LEFT_PANTS_LEG,
      PlayerModelPart.RIGHT_PANTS_LEG,
      PlayerModelPart.RIGHT_SLEEVE
   };
   private static final PlayerModelPart[] m$$vSRVYbfW7Mi90rRZgOcY8Fnws6pZJYDlTkuXNbnrpRDYQZlGjDspa0eHHIM2i0rUNhtL9rrLE3crfVdnExcZKOzXHXy0FxdeG = new PlayerModelPart[]{
      PlayerModelPart.HAT,
      PlayerModelPart.JACKET,
      PlayerModelPart.LEFT_SLEEVE,
      PlayerModelPart.RIGHT_SLEEVE,
      PlayerModelPart.LEFT_PANTS_LEG,
      PlayerModelPart.RIGHT_PANTS_LEG
   };
   private MioType0042 m$$b0ZhKZW1wh9aq3wkZjCNZAOmg6HMv55nUeBWXyjxs0vTzGR235TRXQI56Cj7eOCdEz2fwpBf5rezPPNLMf8ZY1gMfIbPcrmwv;
   private MioType0042 m$$bHmcMShX5u4LlgmVba92Rk8mob4mDfbSBn5l65P9oXVEbBHIvBFrswGVZsY5ZtFK4OvoiCWIRzaAC0u4uzWCNB3cGKw4nOOQi;
   private MioType0042 m$$pIW5dVkPgHG5GRXYFyz1xGoxTwQzFx12HvaC1Hph761AxYu9yrhejP4hsq1bQhUtxZcbdqQAIzs2CxWHUTwkeq3RrrQSNZ93A;
   private final Map m$$84PmkWw76NHS7brYVN7d6Cu9ygrBgpuWGPiynKEI8C8ZF7NpiWlrr6CwtVubX4dmyHngmkOIH2Ir7GAxvi9Z33wqpMLxX0z1c;
   private final int m$$gm0xtympwsIZes4DaUjV8k9OC0a3hsxWUfGHKXhOHZ4O932s27lQTacXQCtsvddl4SftRG1YceHHdCDEmlNjOdbDW5l6f6Vp6;
   private final MioType0557 m$$VLKtEGg9vLaVhP1zHZNeY1KLAHr8RrmjxMnL3MoXo6ktMRWxTL0OcZESDmu0vv8RkumfHd5ffbQNJV8fXawtqeAmVaoCWwAFs;
   private boolean m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV;
   private int m$$Xk5b6vktfu8gJRe4QUEvCKlg9h0s16nxDNKsNdLrWLDP1wcjzJhSphnvauGxev3N5b8eEOxEDQcBNorZjVYQ35VInnH9EzoL9;
   private static int protectionSeed = -1192888132;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public SkinFlickerModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC, recoveredText$2());
      SkinFlickerModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$84PmkWw76NHS7brYVN7d6Cu9ygrBgpuWGPiynKEI8C8ZF7NpiWlrr6CwtVubX4dmyHngmkOIH2Ir7GAxvi9Z33wqpMLxX0z1c = new HashMap();
      this.m$$gm0xtympwsIZes4DaUjV8k9OC0a3hsxWUfGHKXhOHZ4O932s27lQTacXQCtsvddl4SftRG1YceHHdCDEmlNjOdbDW5l6f6Vp6 = PlayerModelPart.values().length;
      this.m$$VLKtEGg9vLaVhP1zHZNeY1KLAHr8RrmjxMnL3MoXo6ktMRWxTL0OcZESDmu0vv8RkumfHd5ffbQNJV8fXawtqeAmVaoCWwAFs = new MioType0557();
   }

   @Override
   public void onEnable() {
      for (PlayerModelPart var4 : PlayerModelPart.values()) {
         Map var10000 = this.m$$84PmkWw76NHS7brYVN7d6Cu9ygrBgpuWGPiynKEI8C8ZF7NpiWlrr6CwtVubX4dmyHngmkOIH2Ir7GAxvi9Z33wqpMLxX0z1c;
         PlayerModelPart var6 = var4;
         GameOptions var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
         boolean var7 = var5.isPlayerModelPartEnabled(var6);
         Boolean var10 = var7;
         PlayerModelPart var9 = var4;
         Map var8 = var10000;
         var8.put(var9, var10);
      }
   }

   @Override
   public void onDisable() {
      Map var10000 = this.m$$84PmkWw76NHS7brYVN7d6Cu9ygrBgpuWGPiynKEI8C8ZF7NpiWlrr6CwtVubX4dmyHngmkOIH2Ir7GAxvi9Z33wqpMLxX0z1c;
      GameOptions var1;
      BiConsumer<PlayerModelPart, Boolean> lambdaLocal3 = (var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options)::setPlayerModelPart;
      Map var2 = var10000;
      var2.forEach(lambdaLocal3);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      MioType0557 var10000 = this.m$$VLKtEGg9vLaVhP1zHZNeY1KLAHr8RrmjxMnL3MoXo6ktMRWxTL0OcZESDmu0vv8RkumfHd5ffbQNJV8fXawtqeAmVaoCWwAFs;
      MioType0042 var6 = this.m$$pIW5dVkPgHG5GRXYFyz1xGoxTwQzFx12HvaC1Hph761AxYu9yrhejP4hsq1bQhUtxZcbdqQAIzs2CxWHUTwkeq3RrrQSNZ93A;
      Float var7 = (Float)var6.getValue();
      double var10001 = var7.floatValue();
      TimeUnit var11 = TimeUnit.SECONDS;
      double var9 = var10001;
      MioType0557 var8 = var10000;
      if (var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var11)) {
         MioType0042 var12 = this.m$$b0ZhKZW1wh9aq3wkZjCNZAOmg6HMv55nUeBWXyjxs0vTzGR235TRXQI56Cj7eOCdEz2fwpBf5rezPPNLMf8ZY1gMfIbPcrmwv;
         SkinFlickerModule.MioEnum1528 var13 = (SkinFlickerModule.MioEnum1528)var12.getValue();
         switch (var13.ordinal()) {
            case 0:
               for (PlayerModelPart var5 : PlayerModelPart.values()) {
                  PlayerModelPart var15 = var5;
                  SkinFlickerModule var14 = this;
                  if (var14.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var15)) {
                     PlayerModelPart var17 = var5;
                     SkinFlickerModule var16 = this;
                     var16.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17);
                  }
               }
               break;
            case 1:
            case 2:
               MioType0042 var18 = this.m$$b0ZhKZW1wh9aq3wkZjCNZAOmg6HMv55nUeBWXyjxs0vTzGR235TRXQI56Cj7eOCdEz2fwpBf5rezPPNLMf8ZY1gMfIbPcrmwv;
               PlayerModelPart var32 = (var18.getValue() == SkinFlickerModule.MioEnum1528.HORIZONTAL
                  ? m$$HQF49nTBtuufTEnoedzePrFfPbuLuBl4u5KMgiXvufTIqr7cLJ3XYm9UxWQ7dwqzWvhSckyR8VZTQrs6arN22ZcYiPVVOQ4vA
                  : m$$vSRVYbfW7Mi90rRZgOcY8Fnws6pZJYDlTkuXNbnrpRDYQZlGjDspa0eHHIM2i0rUNhtL9rrLE3crfVdnExcZKOzXHXy0FxdeG)[this.m$$Xk5b6vktfu8gJRe4QUEvCKlg9h0s16nxDNKsNdLrWLDP1wcjzJhSphnvauGxev3N5b8eEOxEDQcBNorZjVYQ35VInnH9EzoL9
                  % 6];
               PlayerModelPart var20 = var32;
               SkinFlickerModule var19 = this;
               if (var19.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var20)) {
                  PlayerModelPart var22 = var32;
                  SkinFlickerModule var21 = this;
                  var21.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22);
                  this.m$$Xk5b6vktfu8gJRe4QUEvCKlg9h0s16nxDNKsNdLrWLDP1wcjzJhSphnvauGxev3N5b8eEOxEDQcBNorZjVYQ35VInnH9EzoL9 = (
                        this.m$$Xk5b6vktfu8gJRe4QUEvCKlg9h0s16nxDNKsNdLrWLDP1wcjzJhSphnvauGxev3N5b8eEOxEDQcBNorZjVYQ35VInnH9EzoL9 + 1
                     )
                     % 6;
               }
               break;
            case 3:
               PlayerModelPart[] var34 = PlayerModelPart.values();
               ThreadLocalRandom var35 = ThreadLocalRandom.current();
               int var24 = this.m$$gm0xtympwsIZes4DaUjV8k9OC0a3hsxWUfGHKXhOHZ4O932s27lQTacXQCtsvddl4SftRG1YceHHdCDEmlNjOdbDW5l6f6Vp6;
               ThreadLocalRandom var23 = var35;
               PlayerModelPart var2 = var34[var23.nextInt(var24)];
               PlayerModelPart var26 = var2;
               SkinFlickerModule var25 = this;
               if (var25.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var26)) {
                  PlayerModelPart var28 = var2;
                  SkinFlickerModule var27 = this;
                  var27.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28);
               }
         }

         if (this.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV) {
            GameOptions var29 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
            var29.sendClientSettings();
            this.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV = false;
         }

         int var31 = -1036018400;
         MioType0557 var30 = this.m$$VLKtEGg9vLaVhP1zHZNeY1KLAHr8RrmjxMnL3MoXo6ktMRWxTL0OcZESDmu0vv8RkumfHd5ffbQNJV8fXawtqeAmVaoCWwAFs;
         var30.reset(var31);
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PlayerModelPart var1) {
      this.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV = true;
      GameOptions var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      PlayerModelPart var3 = var1;
      GameOptions var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      boolean var6 = !var2.isPlayerModelPartEnabled(var3);
      PlayerModelPart var5 = var1;
      GameOptions var4 = var10000;
      var4.setPlayerModelPart(var5, var6);
   }

   private boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(PlayerModelPart var1) {
      MioType0042 var2 = this.m$$bHmcMShX5u4LlgmVba92Rk8mob4mDfbSBn5l65P9oXVEbBHIvBFrswGVZsY5ZtFK4OvoiCWIRzaAC0u4uzWCNB3cGKw4nOOQi;
      Boolean var3 = (Boolean)var2.getValue();
      return var3 ? true : var1 != PlayerModelPart.CAPE;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void f() {
      m[0] = "^9\n\u0013\u000b|P0M\u001b\fg\u001d1\u0000Z'PD\u0019A\u0012)%|1aM\u000eT\\8u\u0018,+\u0005\u001b@\u0015\u001bBAkS\nW}Q/L(+V}:B9 \\qkQ\u0014 \\k\u0018C\u0014\u0003@@=p9#Dv+MF/Zb>O?($\u0001;L(TJG\fn\u0012\u0005u\u0007\t\u00133.vgea3#";
      m[1] = long.class;
      n[1] = "java/lang/Long";
      m[2] = int.class;
      n[2] = "java/lang/Integer";
      m[3] = " N\u001bS\u0000~+A\n\u001cl}%C\bS@";
      m[4] = boolean.class;
      n[4] = "java/lang/Boolean";
      m[5] = "\u0004o\u0018R3Z\u0004o\u000f\u000e?U\u001e$\u000f\u0010?@\u0019U]Jh\u0007";
      m[6] = "5\u0006e=\u0017\u0005\u0003#e=\u0000Y\u000f,\u007fv\u0000G\u000f9x\u0007R\u001dX~0";
      m[7] = "AY\u0016\u0017\u0005\u0007_Q\fXf\u0013[";
      m[8] = "k74\u00077\r`8%HV\u0003k3!\u0012";
      m[9] = "d\f?F{7d\f(\u001aw8~G(\u0004w-y6xY#";
      m[10] = "o]yk\u0019}aT>c\u001ef,Us\"@ELb#\\CsGRnqC+0\n?m<hhH\u0003H&}1}\u001fA8bp_$H\u0003{{u\u001be\u0019_XH<s*|:PguDzFTeW\u0011Gvl\u001121yM[3v6 Xk\u000fC(BK`n@9YM\u0000aa\u0001joW0O\u0014";
      m[11] = void.class;
      n[11] = "java/lang/Void";
      m[12] = "{\u0018k\u001f\r;u\u0011,\u0017\n 8\u0010aV\u0017\u0018O-)\u000b\u0016\u001a\\\u0014\u0013\"P2@\f#8+\u001a],$=V'$/$\u0014\u0016-_\n(J\u001e\u001c\u007fE=$'\u001fA04\u0017R\u000eU\u000f\u0000@\"\ro\u0011\u0017*/\r/5\u000e\u001b\u0005\u001bPE0\u0004#\u001eo?|64. \u0005wB%\u001dA\u0010\u0003A\u0012\u0005O\u001c?D\u000fp{Ya&,\ru'p\u001c0:\u007f\u0015.\u0013\f=c;\u001c#\t\u0010d)#F\u0001!$9\u0006#\u0010\u0010x\r$\u0002\u0013\u0015U\u001a\b\u0003W=b\b\u001fB\u0011ea\u001e\u001fK39[>\u001c8T\u0007bJ0\u001b36s2\u0016\u000b5\fG/(<\u0007?L\u000e\b\u001d5 E\u001b3\u0001ScX?,?";
      m[13] = "s\b\u001bA\u0007\u0011x\u0007\n\u000eo\u0011v\b\u0019";
      m[14] = float.class;
      n[14] = "java/lang/Float";
      m[15] = "T)\\\u0017,\u0014J!FXa\u000eP+_\u0004p\u0004P<\u0004\"j\u0013[)N:m\u0002_$x\u0017l\u0005Q%";
      m[16] = "lc#9OJbjd1HQ/k)pUiXVa-TkKo[\u0004\u0012CWwk\u001eikJWl\u001b\u0014V3Tl2T\\Hq`l\\mh>u\u0002enVK|1\u0010\u007fBtHf`|xj_\fm|8NF=GjG>x\"aoxD4\u0010v_7~?dglVkKgPtXgwbM";
      m[17] = "23v\u0012\u000bs<:1\u001a\fhq;|[(D\u0012\u0011\n;6Q>\u001f<(Vk)\u0002-%8ok\u0007=(ZM\u000b1\u0012\b)i=&/N:j<%/&P_7d\u001e9\u0014]9.\u001f>\u0011z\u001e!nI ^\u0006\u001f,\rQ$+\u001c\u0001\u0016\u0003U\u0014\u0003\r; S\u001b\u000f\u0019\u00117v\u00152/*T_\u001bdj\u000f,";
      m[18] = double.class;
      n[18] = "java/lang/Double";
      m[19] = "[n1VkAEf+\u0019&[_l2E7Q_{ic,YTZ)^1";
      m[20] = "@Y:\u000f\nG^Q @BGD[8\u0007K\\\u0004z%-K\\YM!\u000bV";
      m[21] = "a?[(]i\u007f7Ag<~a;N=\u0000";
      m[22] = "\u001cg\u0005-.&M-O+\u00160Vy_(\u007f3,,S5wfT~\u0005p)W";
      m[23] = "\u000b.\u0010Bx\u001dC1\u0011R\u0014\u0000X*\u0011BS\u00101u\u0001Cd\u0011I1Q\u0016(~\u000b.\u0010Bx\u001dC1\u0011R\u0014";
      m[24] = "\fD{t)hD[zdEaQCct,mhMcd(\u000b\rIki*sI\u0019>%E";
      m[25] = "EF(w\u0018(C]lp&k\u0017Bj%]\u0015BJzsZq\u000f\\~6&";
      m[26] = "\u0005\r#P\u000f\u0014YT0\u0005j\u0013PS C4\u0014PI$?[\u0003\f\u000by\u0002P\u0010]JI";
      m[27] = "_HF\u001fgo]\u001f\u000fA\u0007`KUMKaw6FPW>kRD\u0007\u001e`\u000b";
      m[28] = ">$c\u0001{_l+'\u0013\u0006Zm%\u007f\u0019jh9g$C\u0006\u0004`f @;\u0002{\"'~=Rl)p\u0006y\u00029e\u001fN<\u0005n(u\u0001|GpY";
      m[29] = "W]|{2\u0017GJ*\u001b\\\"NbBze\tU\u000eI&7\u0018vlW$W?QWh~6[vTaj6?v\tsRU\u0017hc.dW/{Zxfj$\bY/Uc(Q|iWt?YnOCu9f\u0002Y_k&\tQii`ZuTNKH\b\u000fbH[e,qC*[~\u0006zs\u0013\"g]Y\u000ei'3\b\u00063*vu\u0007\u0007Kx 0Y6";
      m[30] = "g6N\u0001\bp4~Z\u0001wn!+o|&`_:U`\u0011jmdZ\\\u0016vCVjY;qQi\u000fQ\n1ALj@;munKC>@bBJ\u0007\u0016wpU\u000bANtfU\u0002c\u0012NFVq\u0004,w2zRc\u001dfJ\\Be'RWbuW\u0014YvBTe\u000bPcyH\u0003HMGfv<Lk28\r\u0001Jpv?3\fM1cvYC\rs}\u0007";
      m[31] = "g\u000b3\u001f$$#\u001bmN\u001c)<\u0000\u0010\u001fw'[\u00171I,=\"\u0019gL$Gk@g\u0018m-$\u0000%\u0006\u001c";
      m[32] = "\r[_1MR\n\u001bDiv\u0011\r[Gj\f\u0006&E\\M\u000b\u000f\u0004\"\u0007q\u0019T\u0005G\\p\u0007\u0014`\u001f@dI\u000e\u0005DAz\tk";
      m[33] = "\u0006_lOxtBO2\u001e@oGR\u0002\u001b:x\u0005Kg@;fE.?\\/(_Kd]1h:\u0013xI\u007fr_HyW?\u0017";
      m[34] = ".R\u0007/c\u0017,PZ5\u001bCiEc\rJM\u0017TY\u0011}G%\nV-z[\u000b8f(W\\\u0019\u0007\u0003 f\u001c\t\"f1W@=\u0000G2Rm*,FvzZ8;\u00070\"Y.;\u000e\u0012~c\u000e8}u@Zz\u0014^\u0012qK\u00022N\u0014K\u007f\u001f\fy&xt>,X\u0014g}+\u0017Dr$`\u000f\bzMp\\t\u0019V*#BuY?!b[>\u0011V0q]=i\u0004 wV*\u0011@p\"\u001aE";
      m[35] = "bp\u0017d\rKrgA\u0004WAfC\u0005[wG?F2Xhyjy5jmk~p\u0001X}f_\u007f$vhSDD Gi\u0003L{IhRwig&fQ\u0005d%9[n\u0002D!2YR^;u>jaao\" 9Jp}`\n=\rthZ5`~@~A\nh[{XP5~KAglx9KU<{\u001dbJK|\u001eH>\u000bTrt\u0007~IJ\u0003";
      m[36] = ")\u0015h\u0007hZ+\u00175\u001d\u0010\u0011/U=\u0019\u0010R/U1Th\u0000y\u0010oe Qx@!\u000fo\u0011:^P";
      m[37] = ">ea\fXy<2(R8{:rlt^aW;}NY,/i+\u000b\u0007\u001dnokT\te<9.\n8";
      m[38] = "\u0017#ek\u007fOE,!y\u0002JD\"ysnx\u0012d$%>/\u0012>&+<\u0012\u0014%b,\u0002\u0014D2i{zP\u0014g%\u0014";
      m[39] = "\u001fq-[\f\u0006\u001c$z\u0006b\u0016MiN\u0002\u0006\u0004M\u0015-\u0011\rFEpv\u0010\u0013\u0006 ";
      m[40] = "`t8?`62{|-\u001d33u$'q\u0001g7x{\u001dfd3*1w)$q4@";
      m[41] = "\u0016%Z16YEmN1IGP8]}.^0Lb~\u000bz\u0006IaRs\u001f%NXe\u0017S%xXM\u0016M\u0016x{N7\u001e\u0010^FE\u0003r\u0007t\u001c]1I\u0013ZHh5\\>tButX:h\u001a74\u0018\u0000L\u001dS1o\u0004o\u001dC\rY\u0016hBa'h8}z6\fsA+Jw$L\rYu\frBC+\u00191tY\u0007,'7$N\f{_st\u001b@\u0014";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "SkinFlicker";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Flicks your skin parts.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "skinblinker";
   }

   static {
      String[] var25 = new String[]{
         "\u00a4\u00fa\u00c47\u009a)\u00b4\u00a7\u00b9\u009eC",
         "\u00b3P\u0002bf\u0083\u008b\u00ff^9\u00bf",
         ";+\u0080\u00e7?\u0080\u00c1ts\u00ad\u009eN\u009c\u0086\u00e7\u00b8\u0098\u00c4V\u0094\u00f3\u00dd\u00aa"
      };
      e = var25;
      String[] var26 = new String[3];
      f = var26;
      long[] var27 = new long[]{
         -5463394158960195503L,
         3197673052140939785L,
         -5562425089467835047L,
         5748304806880937790L,
         2156709051222809196L,
         1535716524917282714L,
         6258171940675143163L,
         -675843070296754234L,
         2713442884441719611L,
         -9057256217882585561L,
         3701767925826780568L,
         -2618530572713252814L,
         -6682292893886278955L,
         2116984317067103547L,
         -8561833207422555784L,
         2571300228695511380L,
         -147028097180256203L,
         -6102106779374158232L,
         -5758239316072103999L,
         2063771037212918950L,
         -164897095654153559L,
         5769835211508362356L,
         -9193949672970053986L,
         4917580310393474765L,
         8205649022880600404L,
         -6977435277245076364L,
         -3166964382443644277L,
         8346570000357309411L,
         754638250743910619L,
         -7660491348063334330L,
         -2368675131727600569L,
         -6552658218726976885L,
         -8150509120868062374L,
         -1344104409871280421L,
         2781602068641784697L,
         -4454232532859160105L,
         -8996055509681501523L,
         7458257194979750517L,
         -895378099613048088L,
         7928130470708657759L,
         3626649988038315851L,
         8475558828853325836L,
         -7771778067904084934L,
         -2004335045198079701L,
         -9038005416231122376L,
         5709383932108154756L
      };
      g = var27;
      Integer[] var28 = new Integer[46];
      h = var28;
      long[] var29 = new long[]{
         7869148924030654793L,
         5659018924047729331L,
         -3943420654706597563L,
         5822310704364204445L,
         6860980119982716787L,
         5923796183081748695L,
         4217052111464231911L
      };
      i = var29;
      Long[] var30 = new Long[7];
      j = var30;
      Object[] var31 = new Object[]{
         "^9\n\u0013\u000b|P0M\u001b\fg\u001d1\u0000Z'PD\u0019A\u0012)%|1aM\u000eT\\8u\u0018,+\u0005\u001b@\u0015\u001bBAkS\nW}Q/L(+V}:B9 \\qkQ\u0014 \\k\u0018C\u0014\u0003@@=p9#Dv+MF/Zb>O?($\u0001;L(TJG\fn\u0012\u0005u\u0007\t\u00133.vgea3#",
         long.class,
         int.class,
         " N\u001bS\u0000~+A\n\u001cl}%C\bS@",
         boolean.class,
         "\u0004o\u0018R3Z\u0004o\u000f\u000e?U\u001e$\u000f\u0010?@\u0019U]Jh\u0007",
         "5\u0006e=\u0017\u0005\u0003#e=\u0000Y\u000f,\u007fv\u0000G\u000f9x\u0007R\u001dX~0",
         "AY\u0016\u0017\u0005\u0007_Q\fXf\u0013[",
         "k74\u00077\r`8%HV\u0003k3!\u0012",
         "d\f?F{7d\f(\u001aw8~G(\u0004w-y6xY#",
         "o]yk\u0019}aT>c\u001ef,Us\"@ELb#\\CsGRnqC+0\n?m<hhH\u0003H&}1}\u001fA8bp_$H\u0003{{u\u001be\u0019_XH<s*|:PguDzFTeW\u0011Gvl\u001121yM[3v6 Xk\u000fC(BK`n@9YM\u0000aa\u0001joW0O\u0014",
         void.class,
         "{\u0018k\u001f\r;u\u0011,\u0017\n 8\u0010aV\u0017\u0018O-)\u000b\u0016\u001a\\\u0014\u0013\"P2@\f#8+\u001a],$=V'$/$\u0014\u0016-_\n(J\u001e\u001c\u007fE=$'\u001fA04\u0017R\u000eU\u000f\u0000@\"\ro\u0011\u0017*/\r/5\u000e\u001b\u0005\u001bPE0\u0004#\u001eo?|64. \u0005wB%\u001dA\u0010\u0003A\u0012\u0005O\u001c?D\u000fp{Ya&,\ru'p\u001c0:\u007f\u0015.\u0013\f=c;\u001c#\t\u0010d)#F\u0001!$9\u0006#\u0010\u0010x\r$\u0002\u0013\u0015U\u001a\b\u0003W=b\b\u001fB\u0011ea\u001e\u001fK39[>\u001c8T\u0007bJ0\u001b36s2\u0016\u000b5\fG/(<\u0007?L\u000e\b\u001d5 E\u001b3\u0001ScX?,?",
         "s\b\u001bA\u0007\u0011x\u0007\n\u000eo\u0011v\b\u0019",
         float.class,
         "T)\\\u0017,\u0014J!FXa\u000eP+_\u0004p\u0004P<\u0004\"j\u0013[)N:m\u0002_$x\u0017l\u0005Q%",
         "lc#9OJbjd1HQ/k)pUiXVa-TkKo[\u0004\u0012CWwk\u001eikJWl\u001b\u0014V3Tl2T\\Hq`l\\mh>u\u0002enVK|1\u0010\u007fBtHf`|xj_\fm|8NF=GjG>x\"aoxD4\u0010v_7~?dglVkKgPtXgwbM",
         "23v\u0012\u000bs<:1\u001a\fhq;|[(D\u0012\u0011\n;6Q>\u001f<(Vk)\u0002-%8ok\u0007=(ZM\u000b1\u0012\b)i=&/N:j<%/&P_7d\u001e9\u0014]9.\u001f>\u0011z\u001e!nI ^\u0006\u001f,\rQ$+\u001c\u0001\u0016\u0003U\u0014\u0003\r; S\u001b\u000f\u0019\u00117v\u00152/*T_\u001bdj\u000f,",
         double.class,
         "[n1VkAEf+\u0019&[_l2E7Q_{ic,YTZ)^1",
         "@Y:\u000f\nG^Q @BGD[8\u0007K\\\u0004z%-K\\YM!\u000bV",
         "a?[(]i\u007f7Ag<~a;N=\u0000",
         "\u001cg\u0005-.&M-O+\u00160Vy_(\u007f3,,S5wfT~\u0005p)W",
         "\u000b.\u0010Bx\u001dC1\u0011R\u0014\u0000X*\u0011BS\u00101u\u0001Cd\u0011I1Q\u0016(~\u000b.\u0010Bx\u001dC1\u0011R\u0014",
         "\fD{t)hD[zdEaQCct,mhMcd(\u000b\rIki*sI\u0019>%E",
         "EF(w\u0018(C]lp&k\u0017Bj%]\u0015BJzsZq\u000f\\~6&",
         "\u0005\r#P\u000f\u0014YT0\u0005j\u0013PS C4\u0014PI$?[\u0003\f\u000by\u0002P\u0010]JI",
         "_HF\u001fgo]\u001f\u000fA\u0007`KUMKaw6FPW>kRD\u0007\u001e`\u000b",
         ">$c\u0001{_l+'\u0013\u0006Zm%\u007f\u0019jh9g$C\u0006\u0004`f @;\u0002{\"'~=Rl)p\u0006y\u00029e\u001fN<\u0005n(u\u0001|GpY",
         "W]|{2\u0017GJ*\u001b\\\"NbBze\tU\u000eI&7\u0018vlW$W?QWh~6[vTaj6?v\tsRU\u0017hc.dW/{Zxfj$\bY/Uc(Q|iWt?YnOCu9f\u0002Y_k&\tQii`ZuTNKH\b\u000fbH[e,qC*[~\u0006zs\u0013\"g]Y\u000ei'3\b\u00063*vu\u0007\u0007Kx 0Y6",
         "g6N\u0001\bp4~Z\u0001wn!+o|&`_:U`\u0011jmdZ\\\u0016vCVjY;qQi\u000fQ\n1ALj@;munKC>@bBJ\u0007\u0016wpU\u000bANtfU\u0002c\u0012NFVq\u0004,w2zRc\u001dfJ\\Be'RWbuW\u0014YvBTe\u000bPcyH\u0003HMGfv<Lk28\r\u0001Jpv?3\fM1cvYC\rs}\u0007",
         "g\u000b3\u001f$$#\u001bmN\u001c)<\u0000\u0010\u001fw'[\u00171I,=\"\u0019gL$Gk@g\u0018m-$\u0000%\u0006\u001c",
         "\r[_1MR\n\u001bDiv\u0011\r[Gj\f\u0006&E\\M\u000b\u000f\u0004\"\u0007q\u0019T\u0005G\\p\u0007\u0014`\u001f@dI\u000e\u0005DAz\tk",
         "\u0006_lOxtBO2\u001e@oGR\u0002\u001b:x\u0005Kg@;fE.?\\/(_Kd]1h:\u0013xI\u007fr_HyW?\u0017",
         ".R\u0007/c\u0017,PZ5\u001bCiEc\rJM\u0017TY\u0011}G%\nV-z[\u000b8f(W\\\u0019\u0007\u0003 f\u001c\t\"f1W@=\u0000G2Rm*,FvzZ8;\u00070\"Y.;\u000e\u0012~c\u000e8}u@Zz\u0014^\u0012qK\u00022N\u0014K\u007f\u001f\fy&xt>,X\u0014g}+\u0017Dr$`\u000f\bzMp\\t\u0019V*#BuY?!b[>\u0011V0q]=i\u0004 wV*\u0011@p\"\u001aE",
         "bp\u0017d\rKrgA\u0004WAfC\u0005[wG?F2Xhyjy5jmk~p\u0001X}f_\u007f$vhSDD Gi\u0003L{IhRwig&fQ\u0005d%9[n\u0002D!2YR^;u>jaao\" 9Jp}`\n=\rthZ5`~@~A\nh[{XP5~KAglx9KU<{\u001dbJK|\u001eH>\u000bTrt\u0007~IJ\u0003",
         ")\u0015h\u0007hZ+\u00175\u001d\u0010\u0011/U=\u0019\u0010R/U1Th\u0000y\u0010oe Qx@!\u000fo\u0011:^P",
         ">ea\fXy<2(R8{:rlt^aW;}NY,/i+\u000b\u0007\u001dnokT\te<9.\n8",
         "\u0017#ek\u007fOE,!y\u0002JD\"ysnx\u0012d$%>/\u0012>&+<\u0012\u0014%b,\u0002\u0014D2i{zP\u0014g%\u0014",
         "\u001fq-[\f\u0006\u001c$z\u0006b\u0016MiN\u0002\u0006\u0004M\u0015-\u0011\rFEpv\u0010\u0013\u0006 ",
         "`t8?`62{|-\u001d33u$'q\u0001g7x{\u001dfd3*1w)$q4@",
         "\u0016%Z16YEmN1IGP8]}.^0Lb~\u000bz\u0006IaRs\u001f%NXe\u0017S%xXM\u0016M\u0016x{N7\u001e\u0010^FE\u0003r\u0007t\u001c]1I\u0013ZHh5\\>tButX:h\u001a74\u0018\u0000L\u001dS1o\u0004o\u001dC\rY\u0016hBa'h8}z6\fsA+Jw$L\rYu\frBC+\u00191tY\u0007,'7$N\f{_st\u001b@\u0014"
      };
      m = var31;
      String[] var32 = new String[42];
      var32[1] = "java/lang/Long";
      var32[2] = "java/lang/Integer";
      var32[4] = "java/lang/Boolean";
      var32[11] = "java/lang/Void";
      var32[14] = "java/lang/Float";
      var32[18] = "java/lang/Double";
      n = var32;
   }

   public enum MioEnum1528 implements MioContract1193 {
      FULL("Full"),
      VERTICAL("Vertical"),
      HORIZONTAL("Horizontal"),
      RANDOM("Random");

      private final String m$$ubKZhoAT8jZtSr92AgTlUKIhj8QyctgPpDk2Qrn99p9hgjqOSxH87oikWusgwjfv5ukTN2z8m22x5mHJtEYz1It0LVfOIz6UX;

      MioEnum1528(String var3) {
         this.m$$ubKZhoAT8jZtSr92AgTlUKIhj8QyctgPpDk2Qrn99p9hgjqOSxH87oikWusgwjfv5ukTN2z8m22x5mHJtEYz1It0LVfOIz6UX = var3;
      }

      @Override
      public String getName() {
         return this.m$$ubKZhoAT8jZtSr92AgTlUKIhj8QyctgPpDk2Qrn99p9hgjqOSxH87oikWusgwjfv5ukTN2z8m22x5mHJtEYz1It0LVfOIz6UX;
      }

      // $VF: synthetic method
      private static SkinFlickerModule.MioEnum1528[] m$$vBfurZKBOg8UVaXWYKSut624MvdwkGgLQmCtB8wcoum7xdH3zVroSmG3wne9VSX6KIyHl1WWCb25YrRG936I3tnjcaFv3dDbX() {
         return new SkinFlickerModule.MioEnum1528[]{FULL, VERTICAL, HORIZONTAL, RANDOM};
      }
   }
}
