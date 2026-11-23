package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public final class MioType0906 implements MioContract1450 {
   private MioContract1666 m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo;
   private static int protectionSeed = 536790642;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   @Override
   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      String var10001 = recoveredText$0();
      MioContract1666 var3 = this.m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo;
      MioType0906.MioEnum0907 var4 = var3.m$$yCiMt1QoknjPnUgcoKxW3V1A9supFiVeNxIZmTa6e5ZhXIxispQBaB54DXKqODtdROIMeSLfW8QbK0i9gNvDLPUO0zycjuplM();
      String var7 = var4.getName();
      String var6 = var10001;
      JsonObject var5 = var1;
      var5.addProperty(var6, var7);
      MioContract1666 var8 = this.m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo;
      MioType0906.MioEnum0907 var9 = var8.m$$yCiMt1QoknjPnUgcoKxW3V1A9supFiVeNxIZmTa6e5ZhXIxispQBaB54DXKqODtdROIMeSLfW8QbK0i9gNvDLPUO0zycjuplM();
      MioType0288 var2 = var9.m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6();
      var10001 = recoveredText$1();
      int var12 = -1025316465;
      MioContract1666 var11 = this.m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo;
      MioType0288 var10 = var2;
      JsonObject var15 = var10.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var11, var12);
      String var14 = var10001;
      JsonObject var13 = var1;
      var13.add(var14, var15);
      return var1;
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var6 = var1;
      JsonObject var2 = var6.getAsJsonObject();
      String var8 = recoveredText$2();
      JsonObject var7 = var2;
      if (var7.has(var8)) {
         String var10 = recoveredText$2();
         JsonObject var9 = var2;
         JsonElement var11 = var9.get(var10);
         MioType1003 var13 = new MioType1003(var11.getAsString());
         MioType0906 var12 = this;
         var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13);
      } else {
         MioType0906.MioEnum0907[] var10000 = MioType0906.MioEnum0907.values();
         String var15 = recoveredText$0();
         JsonObject var14 = var2;
         JsonElement var16 = var14.get(var15);
         String var18 = var16.getAsString();
         MioType0906.MioEnum0907[] var17 = var10000;
         MioType0906.MioEnum0907 var3 = (MioType0906.MioEnum0907)MioContract1193.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var17, var18
         );
         if (var3 != null) {
            MioType0906.MioEnum0907 var19 = var3;
            MioType0288 var4 = var19.m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6();

            try {
               String var21 = recoveredText$1();
               JsonObject var20 = var2;
               JsonObject var23 = var20.getAsJsonObject(var21);
               MioType0288 var22 = var4;
               MioContract1666 var25 = (MioContract1666)var22.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                  var23
               );
               MioType0906 var24 = this;
               var24.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25);
            } catch (IllegalArgumentException var26) {
            }
         }
      }
   }

   @Override
   public String getConfigName() {
      return recoveredText$3();
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract1666 var1) {
      this.m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo = var1;
   }

   public MioContract1666 m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK(int var1) {
      return this.m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo;
   }

   public String m$$ngxOTYPExjZUUQCa1NnVRD7QgLBBNmD4uB5eR4C2j3gjz9uCIbxNv5QyqG10FMToOaVEMs24M1itVrYMIsTnAK4lw8SpcKIHR(int var1) {
      MioContract1666 var6;
      String var18;
      switch (var6 = this.m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo) {
         case MioType1003 var4:
            var18 = recoveredText$4();
            Object[] var20 = new Object[1];
            int var8 = (857024826 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216;
            MioType1003 var7 = var4;
            var20[0] = var7.m$$CEjmq7JCEkdVouDeSs2RV7f7bBDDnGGcezX5Yyt4fAxxcvvBYvHUMZgjwsEMgQ8O2Er5sbYAKZgbmzYgp3M8WWu5oSIRvhxdv(var8);
            Object[] var10 = var20;
            String var9 = var18;
            var18 = var9.formatted(var10);
            break;
         case MioType0668 var5:
            var18 = recoveredText$5();
            Object[] var10001 = new Object[(-1073746238 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1)];
            int var12 = (
                  (((-2005137081 ^ protectionSeed + var1) >>> 7 | (-2005137081 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                     | (((-2005137081 ^ protectionSeed + var1) >>> 7 | (-2005137081 ^ protectionSeed + var1) << 25) ^ var1) << 29
               )
               ^ protectionSeed;
            MioType0668 var11 = var5;
            var10001[0] = var11.m$$ZNDTlPxu5HlFtKCgLyUxvHR4wnFS5lXI3xgh606YBPiX00fzTy4gouOLQAZNAB6bgo9kZHhFONAzwiAdshS0qcJwBCqpaRkMC(var12);
            int var14 = (1240284118 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
            MioType0668 var13 = var5;
            var10001[1] = var13.m$$urAAUlCojbi6TZfQnZLkOvOMcoB3bmysato9mj3C0VAE2ftgLQ5fWYKgphrhY5ZCtUYFP2kdlQVblB9ImGyrT7IqHm4a9zzO5(var14);
            Object[] var16 = var10001;
            String var15 = var18;
            var18 = var15.formatted(var16);
            break;
         default:
            MioContract1666 var17 = this.m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo;
            throw new IllegalStateException(
               new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var17))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$6())
            );
      }

      return var18;
   }

   public MioType0906.MioEnum0907 m$$F0Wldi4duqtxhFISDBy0GLaoV3eAbiAbhT4jmKtUAiGRnOHkrTNMdt6ml5oq3OP5V2XgPWBSXdyUGHdl1f9dEqrf3kNeLnRSy(int var1) {
      if (this.m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo == null) {
         return null;
      }

      MioContract1666 var2 = this.m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo;
      return var2.m$$yCiMt1QoknjPnUgcoKxW3V1A9supFiVeNxIZmTa6e5ZhXIxispQBaB54DXKqODtdROIMeSLfW8QbK0i9gNvDLPUO0zycjuplM();
   }

   public MioType0906.MioEnum0908 m$$d2tvzzxjpJfIee2pWrRg5QIMQojYANT2yVW4fulb8yoFkdE96VPLfwnt8RlnnPKtaNVK5xGSzqsng9XNMm05uTrLvMtGs4EJL(int var1) {
      if (this.m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo == null) {
         return MioType0906.MioEnum0908.INVALID_URL;
      }

      if (this.m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo instanceof MioType0668 var2) {
         int var4 = (-605760741 ^ var1 << 3) + 2096838 ^ var1;
         int var6 = Integer.reverse(var4) - protectionSeed;
         MioType0668 var5 = var2;
         String var7 = var5.m$$urAAUlCojbi6TZfQnZLkOvOMcoB3bmysato9mj3C0VAE2ftgLQ5fWYKgphrhY5ZCtUYFP2kdlQVblB9ImGyrT7IqHm4a9zzO5(var6);
         if (var7.isEmpty()) {
            return MioType0906.MioEnum0908.INVALID_CHAT_ID;
         }
      }

      return MioType0906.MioEnum0908.VALID;
   }

   public void m$$zAbsKoQyM7kyIOaU74wPVd9ReFRT5h6puBGIWI4VxSHpGdkUR6xUu5hZkbCtWb6KH1M8NIfWOfJReJjryJHbT9FXrDIUNDYly(String var1, int var2) {
      ExecutorService var10000 = MioContract1416.m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB;
      Runnable var4 = () -> {
         MioContract1666 var2x = this.m$$gbGBwv15k5zd3oDF8H3XhUctqg8bUs660MF98eh90z8x9edv9awmKtYgJIW9ihFTsajB89f9b02ic6Vo9G2ZY5qlX2YxZwFHo;
         Optional var10000x = Optional.ofNullable(var2x);
         Consumer<MioContract1666> lambdaLocal4 = var1xx -> {
            String var3xx = var1;
            MioContract1666 var2xx = var1xx;
            var2xx.m$$e7Qs5d79XSoKfloe5TKVERiFm5QXhmKk8VRQOfyIDq6cA7bvR6etzY3GA1KluVBK5XkTwa9aXthYvdRQGby9mjJE5PJG7mFlc(var3xx);
         };
         Optional var3x = var10000x;
         var3x.ifPresent(lambdaLocal4);
      };
      ExecutorService var3 = var10000;
      var3.submit(var4);
   }

   public Optional m$$ezbbQ8Rm8ZTNml9q5lbGNsaVT54X0OVl15zj7hIxWJHl5pnNOASMtiv4N3TLcYdJuH5zkRyP4XV4PwYSJH6lJ420W7kOkFVXH(String var1, int var2) {
      MioType0906.MioEnum0907[] var3 = MioType0906.MioEnum0907.values();
      Stream var10000 = Arrays.stream(var3);
      Predicate<MioType0906.MioEnum0907> lambdaLocal5 = var1x -> {
         String var3x = var1;
         MioType0906.MioEnum0907 var2x = var1x;
         return var2x.m$$jxxABJVJA14dut4GDeJ4YAfNuymueSKC6yfabvAyGSwdPkh44R8CG1KXgG1bntwNCZtsKFpeb1mnm1AoP6G2X2cfFHHp95daQ(var3x);
      };
      Stream var4 = var10000;
      Stream var6 = var4.filter(lambdaLocal5);
      return var6.findFirst();
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "7\u001alp",
         "\u00abhr,w\u0005\b",
         "\u00d2\u008b\u00a1\u00d0u\u0010G\u00ae\u0084M\u00d8\u00da",
         "#\u000f\u00fe:fU\u00d1\u0017P|\u00e3\u00119\u00f6\u001fZ\u0002\u00a2<",
         "\u00d1\u0081\u008d",
         "T\u00ab\u0011RP7\u00ec\u00e0P\u0012",
         "H\u00bc\u0083\u00a4",
         "O%\u00ee\u0085\u00e40z",
         "Vh}",
         "XL\u009d%5\u001fL\u00b2\u00fe\u00b3\u00d1\u00cd\u0002\u00b7"
      };
      a = var0;
      String[] var1 = new String[10];
      b = var1;
      long[] var2 = new long[]{
         5440857416138965042L,
         1109136879255197757L,
         -36468609032132086L,
         3319570407302251298L,
         -4395419817662674715L,
         3409881309584126539L,
         1220042558208941350L,
         -8579192075618359072L,
         525796176822680577L,
         -4590102437676274107L,
         -1856049530996077310L,
         -2547647188225693731L,
         -5453804435197719792L,
         -993095249429804145L,
         -2182069507737504890L,
         4785337596030437225L,
         -2605705022252102787L,
         2244420334944014375L,
         7009919521302754605L,
         -7943282583433524515L,
         139053243164723230L,
         112453679688478382L,
         7812568820973718723L,
         9122434947378001245L,
         2917021343794727074L,
         4884318005770256894L
      };
      c = var2;
      Integer[] var3 = new Integer[26];
      d = var3;
      Object[] var4 = new Object[]{
         "|\u0007\u000e\u001crIr\u000eI\u0014uR?\u000f\u0004Uld~\u0013\u0012\u0013uAP\u000eu%NH|\u0017vDIAT\u0000XEqHT,p?uI(QB6vJp\u0014Q\u0014/Q\\ZxI~mx-X3.Ni7bAzq(&\u0015\u001e/b&(vIzhU(l\u000b^VI$j\u0001mtt*IH}D\"5H&/",
         "Of4d>(Aosl93\fn>-\u0001/cqck-\u001fFDxb5\u0004rt/f!\u001eme|q\u0019~dibh4\"VWxs\u000eq\u0012oP8nq@vOx>7\u0013OU~>\u0000idcz!4PKYadsuUnY\u001c#ojc\\1\u000fc1vk\u000e\fZAll6*\u0017PBb3cO'>]\u001f\u001eAY/g\u0003)Kkqh?.WECX:\u0003PW|=22\u0010GYX#\u0003Ls{y \u0006adWxd.Vv@9\"vU`@0\u0000*o@CCg\u0014V4o`\u0000%GLIp\u0006\u001fsQwG4,xpWf\u00063qelz`plAsD",
         "!\u001d\u0001E_>\u0013>\u000fL\u00186\u0014%BMUw,9-R\b1\u0000\t\bg\u00138\u0018\u0012<WD<\f\b#F\u0017+4h*J\t2\u00194\u0018t\u0013)#g\\L;bCg\u000eU$\"\u0013!]l>$\u0013\u0016'G\b \f\"\u001eh2;Ie;v\u0005\u000315!I\b\u0006\u001c\u0019-\u0012\u001d1#\u001a\u0014b\u00076\u001b<Ys)8\u001eu\u0001\u0004U\u00072\b\u000fzD=.?\u0005H\u001a2\u00128\u0019f(\u0002\u0017\u0015\u001et\u0017g\u001f$^d2\u0002\u000e\u0015\u0002P\u0010#\r\u0010/G<\"I8\u0018U+c\u000f`\u001bC+j-<!c(\u0019J\u0002\u0018\u0017\u0004:-3\to\"*+\t=r\u001c\u001d\u0019:6S<<+%?F\u0007 Mf\"b\u0018\u001eA",
         ":Os Uo$Gio:h\"O|2",
         "z\u0002-\u0005N\u0000\u000f\"&\n_On,-\u0001[\u0015\u001a",
         "\f\u0013=irK\u0012\u001b'&/J\u0014\u0017*erm\u0012\u0000.i1",
         "q[7?03oS-px3uY57q(5j3;z/x[5;",
         "\u007f\u000731oha\u000f)~\u000ema\u000f*> q",
         "U{ \u0014`\"[rg\u001cg9\u0016s*]L\u000eO[k\u0015B{wsKJe\nWz_\u001fGu\u000eYj\u0012p\u001cJ)y\r<#Zmf/@\bvxh>K\u0002z){\u0013K\u0002`Zi\u0013h\u001eK\u007fZ>H\u001a}igAD\u0004i|e8Cz\nyf/?\u0014LND\u0015n+\fK94E(l'K4H",
         long.class,
         int.class,
         "dxd\u0011zghpeZ3otxg\u0011W{hyLSxeby}",
         "\u007ffS\u0013K\u0005tiB\\6\u001dgnK\u0015",
         "Psy\rg`^z>\u0005`{\u0013{sDOENg\u001a\r}Ghr\u001e0i[gR\u0007V7`_'3\u0014lf\rB02^B\u000ey\u0014:XFn^2\u0006FFv~\u001a2XFU`o+:>xGb\u0010mk{@6:\\j\r{\u0012*Dh\b`6&Z_\nl\u0012%~U\u0005f\u0018)>Lhb\u0014\u000e`",
         "Mx21\u0001)Ap3zH!]x11,5Ay\u0010}\f#Mc",
         "\u0018\u0003/v \t\u0013\f>9A\u0007\u0018\u0007:c",
         "^\u000b\u0004+]\u001cP\u0002C#Z\u0007\u001d\u0003\u000ebS$\u007f<X3}%}6\u001f\u0002P\"C\t`\u001e`FE*y\u0015\u0005%^7]$Y;c9Z\"\u0001!z\u0004Z0v?p\u0017]7p\u001d}Z]+^\u0014_8o(M<E-\u007f6\u0004\u001ff\u001eP+~\u0001\u0001\u000bz\fg$F%\u00135L0GWE\u0012vEF\u001al\u001fF",
         "\\B,p]\u001c)b'\u007fLSB`3|\u0010",
         "?8H\u0004a\u001347YK\n\u0011 4",
         "N\u0007PN#\u0018@\u000e\u0017F$\u0003\r\u000fZ\u0007\u001c\u001fb\u0010\u0007A0/G%\u001cH(4s\u0015KL<.l\u0004\u0018[\u0004Ne\b\u0006B)\u0012W6\u001cY\u0013A\u0013\u000e4\u0012sAA\u0017+R#\u0007\u0012.1T#0h\u0005\u0007P<\u0004Q*=KyCt4\ns\u0001\u0013n\u000b\u0007v,?bP\u0012A\u0013<[ \bF+\u001a\u00161&H.",
         void.class,
         boolean.class,
         "%t\u00117\u0003\u001b+}V?\u0004\u0000f|\u001b~$3\u000f|Q;Y7\u0003Pf\u0011ZE\u001e~t<\u001f.\u000bdw(\t\r<ai\u0013\u00132>&\u000e\u000e\u00198\u0001G}\u000f^\u001d\u0004`[o)\u001d\u0012HE;\u0012\u0019x&J\r\u001a\u0007\u0004wI\t\u0006-\rKw\u001f\u0012%\u0003U\u000e\"2?.XS8\u000e\u001d\u007f\\h2S.\u001d|y9=",
         "\rp \u0006\u0005C\u0013x:IdT\rt5\u0013X",
         "\u0017:\r+&tb\u001a\u0006$7;\u0003\u0014\r/3aw",
         "=\u0005[gj\r3\f\u001com\u0016~\rQ.Y\u0001\b4?SK\u00068\n\u0003_pS>Q\u0011pfU:\u0001\u0005Zm[&\u0005\u001dSvQ6X\u0019\u007fL\n&\u0018@\u007fT!\u0019*0Yh\u0016\u0014+@>a\u0015\u0000V\feQ&:\fMx2P>P!~Y\u000e\b\r625\u0005)Q\u0007AZ\faR\u001e<q8\u0004*-hH",
         "|11T\u0000Lb9+\u001bHLx33\\AW8\u0013([]L{55",
         "[3DFZ`P<U\t=bE7UB\u0006",
         "]OnsY`CGt<\u0014zYMm`\u0005pYZ6W\u000fpT[l}\u0005FR\\n{\u0014p",
         "q\u007f]\u0003\":zpLL^#upJ\u0000`3",
         "@Ws^;S^_i\u0011vIDUpMgCDB+y`R_D`",
         "v\u0012a\u001e~7t\u0012m\u0010\u001dj$4t\u0010ff,\u0010\u000e\u001cy`*\u000b4\u0017|0qlc\u0017\"d2\u000bn\u001f!dJ",
         "5K\b.\u0015C\u007f\u0015\r&~YlKO39I\u0005FM&N^?DI.G'5K\b.\u0015C\u007f\u0015\r&~",
         "\u0019.35\u0003\u007fI=<3g&\u0004k//\u0000?d\u001f\u0010,%\u001bR\u001a\u0013\u0000]~q\u001d*792q+*\u001f8,B+\t\u001c\u0019\u007fD\r4\u0017-\u0013S'n\u000f\u001f(G\t::\u001b=j'0'Z9n;he\u001ayT\u001fo\u0001\u001f\u000eP<o\u0011#8B;03\t\tl.\bd\"\u0012\u0015x8%\n-Y\n\u0007^\u000e(C6-2\u0001=U<U7\u0018;\u0018>o5\u001c3\u0011G",
         "}?G+1c=a\u0012J8&l+<+\u0018vy\u0003\u0010);h\u0018<*%6m\u0003*(q\u00033\tk\f7%D!\u0004\u001a\f-K\u0012?+#cg}\b\u0017\u001a\u001cz!!\u000f\u0013\u0017c\ngK\u0006\rI9\u001d;61P\u0007\u001b2'\u0006N.\u0005G\u00137Ix;F%\u001bt\f\u001e/\u0017\u001a22+\u001c( r$\u001fws`3&<F#7u>Z",
         "U\f\"A\u0016\u0003\u000b\u00109Rjh,\b\n\u007f\u000bQ\u0007\u0013ftW\u0003\u00160\u0004jUc1\u0017?U\u000f\u0002U0<\\\u001b\u000210aN#a\u0019.\u000b\u0013\u0015c!=2E\u0017^*N1\u0012$W&\u0017\u0014T&@1\u001f\u0006r2A7 jd._(O9T\u0018TT3<s:|\u0006I\nu*Q\"7+\u0017*J\b<\u001b.TC\b\u001b%\u001f\u0016_RK[\u0011Z_\fH CRX\u0014p",
         "\u0003uQ\u0015\u001d\t\f`G\u001fe\f\u0006r:T\u0001_\u001au^\u001e_Z\u0012\u001e\u0005\u001e\u0000\u000b\u000euA\bT\u001fjsP[\n\u001d\r~XX\ne",
         "X\u00128F^!\u000b\u0018,A=z\u001aY.QtVk\u0011\u0018L_uWK\u000fySFP'\u0017Hzaq08Lw$\\\u0010\"PTcQD6I\u0006T\u000e+\u001af\u0007qJ\u001a\u0017r\u0000qi$\u0010DE\u007fL\u0015\u0002\u0016oTJ(\u0002ee%U\u00197rcuR?bjXPG\u000f\u000f\u0014|fv\u0010oB\fmD2n+\u0002/S\u0011kPP'T\tS\u001bY%F\u001e7Q\u0007 Nu",
         "cen\u0002nsf8?O_yax~\u001f%nJfe8\"gh\u0001j\u0001'3u;h\u0005/:\fh|\u0006oz6jx\u000ef\u0003",
         "_D\u001eI\t#S\u0010]\u0018ggP\n\u000fX\u001cp=KRG\u0003%F\u0019Z@\u001b\u001d\u0002D\u0007F_fPL\u0000^g",
         "QvXN\u0012w^cNDjtUa3\u000f\u000e!HvWEP$@\u001d\fE\u000fu\\vHS[a8",
         "7&I\u007f7z&<_-Qawjg\u0001\u0000o\t{]\u001d7e;%R!0y\u0015\u0017b$\u001d~\u0007(\u0007,,>\u0017\rb=\u001db#/C>\u0018O4\u0003Bz0x&\u0014\u0003<h{0\u0014\n\u001e4A\u0010\u0017yy\nxd;Z\u001e;i\u001c\u001dJ\u0018\u0001]\u0001#}*2V \u0003\\\u0018-_58@~nB\u0011'~Alak'W(,?>FV+nk#![#mk[",
         "Fjw\n-X\u0015`c\rN\u0003\u0004!N!\u0002:LUl\u001as&LC`$\u0005\tl|A\u00170&r1c\u0001\u0000=\u0015iL&u\u0016Gm\"_p7bU}7v^F\u007f@\u0016r\tOp[#\u0017/zKU-p\fGj-\u0004\u001c&HC[!\u0007\u0014WlU\u000b5\u0006s5e\f\f\u0019bFe\u001f'<KHWgqVMi$\u001c#^Jq\u001cW*\\Xfx\u001dtYP\r",
         "Z6(W6g\f=\"W\u000fu\u0000)~&na\u001a3\u0012Tqt\u0002,.Vqx\fO",
         "IW\u0019,DD\u0003\t\u001c$/A\u0002~F$SQy^]1V\u0011@RScO ",
         "!+JgHe.>\\m0`$,ylWq%:]g09,zQ}Tsr\u007fY\u0016\u0000mr0JrJ3w8!{Z6'8FvR5'@",
         "k0\u0014\u000b\"G;gR\u0013D\u0019?qk\u0004!\u001bR=IW4\u001d6w\u0017R<v",
         "^qPJ]#\u0002tZ],/\u0012={yN/G.r\u007fa)ROWI`'ej\nnruP.Z~`\u0006X^\u007f_A8n,aEPvPX@DG4@[aJl\u0017{C_VS1sT_m\u001c\r\u0004\\J\tW oXsfC [ca[Tq{!okQwYJqnR*N}N4\u0013z[u\bOAr\\m0\u0004HpNzTN\u0016uF\u0011",
         "\u001aNo g\u001c\u0015[y*\u001f\u0010\u001a^\u0004a{J\u0003N`+%O\u000b%i/r\tB\u001ce! \u0010s",
         "\u0006\u0015_l\u0002\u0004B\u0003\u000bxf\u0000T\u0013sy$\u0014^\t}h\u0004\u0002R\u0013:k\r\u0004H\u0017Vd\u0018\u0012Bo",
         "i\u001b\u0011T\t 9LWLot|\nJB\u001fX\u001advp&(lJUNS^\u001cKj\u000e>X>`UC\nl=}kyQ`>OBL&`\u001f}W^7r0\u001a\u0014h_Z\u001f\u001fkb\u0000^iLNN\u0010W\u001btTI,_(KB\u000b\nw5\u001faU7/\u001f\u001cx\b\u0004\u007f\u001efhJ^,<Oq2_ujVCV\u0015+o^(_\u0011|)\u0017\u0011S\u001f.0&",
         "\u000b\u0012hz(\\O\u0004<nLXY\u0014Do\u0017KN\tk{L\u0007PR}\u007f(M\u000eWu\u0014",
         "+yM\u001a7@{.\u000b\u0002Q\u000f{ \t\u0011*q+'N\u001d!\u0001xzD\u001fQ",
         "4\f=\u0004&[tRhe/\u001e%\u00042<1\u000feV<5\u0011UJ\u0007i\u0002'\u000fU*S(\u0010SG\f0<\u001aRl*nU\u0014hP.c\u0014\u000b~pWf,uXw33\b6@XRB,sqm\u0014S/\t\u000fY\nQ\u001a#\u0003`9q\u0005\u001bLe3T* C8\fo'\u0007\u000fQ+BZ/|m\u0002\rU.\by\u0002i\u001fp\rqi`\u000fu]q\u000em\u0007v]\t",
         "\u000e\u0017='nU\u0001\u0002+-\u0016V\n\u0000\u001f-TB\u0000\u001a\u0011<tT\f\u0000Vfr\u0003\u0017\u00172,,\u0006\u001f|?=}H\u001f\u00100(kBg",
         "wG9\u001f\u0012h'T6\u0019v1j\u0002&\u000f\u00170*i>\u00194*\u0003b\u001b\t\u0012$*d\u001b\u001a/\u0013\u0014\u001eb$<\u0016?|\u0015\u001e\u001a\n>o8DH\b\ne8\n\r\u0014;p\u0013:8e\u001cJ\u00011:\u000f|p\u0014*\u0014&\u001eM\u0004\u0017;i>N\u001bH$3:l1M:\u000f8j\u0011%6\u001e\u0000S\u001e$\u001c;$D6t\u001f+>\u001e&N\u001d/6\u0017_KF1\"\u0016$\u0019N6:.6\u001f\u001d%>B9\n\u000b/F",
         "\b/ch~\u0007Q&by\u0004BN,?la9],<n|\u0000Cf/}\u0004\u0002Klm<xT@fm\u0005",
         "U\t\u0002gX;\u001fW\u0007o31\u0002\u0017]~O#\b\u00018xI1\u000e\u0015\u0001f\u0003\"\u001dm\bs\t/\u000e\tB-\f'e",
         "M\u0014z^\u0006[O\u0014vPe\u0000\u001f,hY\u0001\u000e\u001b\u000ex=\f\u0018\tZl\u0007\u000e\u001c\u0001S\u0015\u0001\u001b\b\u0012\t)\u0003\u001b\u0004\u001cj",
         "?wY\u001fz\u0001<n\u0004\u001eK\u0007y!ff\u001a\t\u00070\\z-\u00035nSF*\u001f\u001b\\cC\u0007\u0018\tc\u0006K6X\u0019FcZ\u0007\u0004-dBY\u0002):HC\u001d*\u001e(_\u0002[r\u001d>_\u000by.'\u001e\\x\u001e\u0010\u001ejp[y!\u000f\u0012VK\u007f\u001b;\u000fh|M(0.H]\u007f79;sA\u0019t$\u001fl\u007f& S2nSB$\u0000'7:\u0016/X%f^\\q]-\rQ^:YkbE\\1\u000eU",
         "\u00158 V\u0014\nC3*V-\u0018O%f\u0004Wv\u0012\u007f|\u0000D\t\u0014={\u001b-MW{%PQ\u001b\\q%i",
         "6Z4\f'nf\rr\u0014A:#K1!~\u0003k:S\f\n\u00120?|\u0017=\u0011D,2R;']\u001a|8\u0019\u0018>\u0002n+%\u0006_\u0007v:\u000b37>pV| _'i\t+\u0010Q-B\u0018%c><0\f\u0011-1\u001ac!=\u00132YP\t\"9R[4-qcpX4P\u000b\u0003b\u0003M\u0012{\"^\u001e3jp6i\fiV %f\n\r",
         "\f[6PWEP\fuWkR\u0012\bbR\u0017)\f\u0000kM[G\u0012\u0007<RkMR\u001fcUV\u0016\tZu3"
      };
      e = var4;
      String[] var5 = new String[63];
      var5[9] = "java/lang/Long";
      var5[10] = "java/lang/Integer";
      var5[20] = "java/lang/Void";
      var5[21] = "java/lang/Boolean";
      f = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "type";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "payload";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "url";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "webhook.json";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "discord:%s";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "telegram:%s:%s";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Unexpected value: \u0001";
   }

   public enum MioEnum0907 implements MioContract1193 {
      DISCORD("discord", MioType1003.m$$INrlSwSKCnYmyvqVxNJZYowIPIYbEbMYdDPwUuXMwyQd34eKDNNafEzwJdIXVLmPrws3UwypXxg6UaQdxC7zXeXsoUl0ioBg7, Pattern.compile("^https?://(?:www\\.)?discord(?:app)?\\.com/api/webhooks/\\d+/[^/]+$")),
      TELEGRAM("telegram", MioType0668.m$$RnVmxyanHJFDbwNZyANAT7DW7fPOsW6C9LGBmojgSyVXv8gTvTktufyz7rJjL1dDTgqdu1lSxnS4Up3v0RVQzcI5nobfcId2o, Pattern.compile("^\\d{10}:A{2}.{33}$"));

      final String m$$GYovzcJkUC0ikEF7SyhGJ86ioEKWDA3ndqSwaXPk47a3Mqv3rvE6UPQL5xNyX6p5LagGRIgBOmVabxOxbVnI4DCXht5GYrzeg;
      final MioType0288 m$$aJZG3GjwjobrxPHC6KZYXl3BHkU0y282gZJH5bgy4md0knPwRM8sNTwfiJ32hvEsSxRigjgSLcl1xZmjPRMld3GWc2O6Tlfw0;
      final Pattern m$$UylM3Rab7EDrfsAGKA29dZPx9p7WiIgKaSyUC6V3iKSJHeeGbF7bASzipIevilyLVOsqNnk1Y4VYZUMaUJxr9z6lflcv4Anyk;

      MioEnum0907(String var3, MioType0288 var4, Pattern var5) {
         this.m$$GYovzcJkUC0ikEF7SyhGJ86ioEKWDA3ndqSwaXPk47a3Mqv3rvE6UPQL5xNyX6p5LagGRIgBOmVabxOxbVnI4DCXht5GYrzeg = var3;
         this.m$$aJZG3GjwjobrxPHC6KZYXl3BHkU0y282gZJH5bgy4md0knPwRM8sNTwfiJ32hvEsSxRigjgSLcl1xZmjPRMld3GWc2O6Tlfw0 = var4;
         this.m$$UylM3Rab7EDrfsAGKA29dZPx9p7WiIgKaSyUC6V3iKSJHeeGbF7bASzipIevilyLVOsqNnk1Y4VYZUMaUJxr9z6lflcv4Anyk = var5;
      }

      public boolean m$$jxxABJVJA14dut4GDeJ4YAfNuymueSKC6yfabvAyGSwdPkh44R8CG1KXgG1bntwNCZtsKFpeb1mnm1AoP6G2X2cfFHHp95daQ(String var1) {
         String var3 = var1;
         Pattern var2 = this.m$$UylM3Rab7EDrfsAGKA29dZPx9p7WiIgKaSyUC6V3iKSJHeeGbF7bASzipIevilyLVOsqNnk1Y4VYZUMaUJxr9z6lflcv4Anyk;
         Matcher var4 = var2.matcher(var3);
         return var4.matches();
      }

      public MioType0288 m$$4C7TlUVnCE7PyutFCC70rpZuyZPO9mkIlQXhsXBd0Qu45wXHlkbGVBGzl49S5nXz6ufCtD56UkknU41O84w712BTelHp2uYq6() {
         return this.m$$aJZG3GjwjobrxPHC6KZYXl3BHkU0y282gZJH5bgy4md0knPwRM8sNTwfiJ32hvEsSxRigjgSLcl1xZmjPRMld3GWc2O6Tlfw0;
      }

      @Override
      public String getName() {
         return this.m$$GYovzcJkUC0ikEF7SyhGJ86ioEKWDA3ndqSwaXPk47a3Mqv3rvE6UPQL5xNyX6p5LagGRIgBOmVabxOxbVnI4DCXht5GYrzeg;
      }

      // $VF: synthetic method
      private static MioType0906.MioEnum0907[] m$$2qf88ai2dQG9Y3DcwSBiXYoUgscs565ryzhDJMM2KQTvD1fMgTBHIpV1rRWK5eHym5OCSgmCNtXz67RZtXzmj0Jhl7u93EjEO() {
         return new MioType0906.MioEnum0907[]{DISCORD, TELEGRAM};
      }

      
   }

   public enum MioEnum0908 {
      VALID,
      INVALID_URL,
      INVALID_CHAT_ID;

      // $VF: synthetic method
      private static MioType0906.MioEnum0908[] m$$TC68pYUDJwGSiYOdxPVKKQjXuMo8SRQDUeQTmJYYEPb71ml7TC8VffqXkkuTYPHEXUM6sDPks5aAB283PvTMVnQ0spKe3o3BU() {
         return new MioType0906.MioEnum0908[]{VALID, INVALID_URL, INVALID_CHAT_ID};
      }
   }
}
