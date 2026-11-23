package me.mioclient;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.nio.file.Path;

public record MioType0962(String a, JsonObject b) implements MioContract1193, MioContract1416 {
   private static int protectionSeed;
   private static final String c;
   private static final long[] d;
   private static final Integer[] e;
   private static final Object[] f = new Object[17];
   private static final String[] g = new String[17];

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Path var1, int var2) {
      String var10001 = this.a;
      String var4 = new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10001)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(c);
      Path var3 = var1;
      Path var10000 = var3.resolve(var4);
      Gson var11 = m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
      int var6 = (
            (
                  (a(19794, 8591009480936090091L) ^ var2 + a(2182, 3664767309208005690L)) + a(29787, 5603557002512945379L) >>> a(29787, 5603557002512945379L)
                     | (a(7279, 7621224174993225936L) ^ var2 + a(29787, 5603557002512945379L)) + a(29787, 5603557002512945379L)
                        << a(18862, 3522131951708761363L) - a(29787, 5603557002512945379L)
               )
               ^ protectionSeed
         )
         - a(29787, 5603557002512945379L);
      MioType0962 var5 = this;
      JsonObject var8 = var5.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl(var6);
      Gson var7 = var11;
      String var10 = var7.toJson(var8);
      Path var9 = var10000;
      MioType0694.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
   }

   public String m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(int var1) {
      return this.a;
   }

   public JsonObject m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl(int var1) {
      return this.b;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static {
recoveredInitializationExit: {

      recordAuxiliaryMethod_a();
      char[] var10003 = "\u0016EE;Fc".toCharArray();
      int var10004 = var10003.length;
      int var12 = 0;
      byte var27 = 21;
      char[] var10002 = var10003;
      int var16 = var10004;
      if (var10004 <= 1) {
         var10003[var12] = (char)(var10003[var12] ^ 21 ^ switch (var12 % 7) {
            case 0 -> 2;
            case 1 -> 126;
            case 2 -> 58;
            case 3 -> 93;
            case 4 -> 60;
            case 5 -> 24;
            default -> 122;
         });
         var12++;
         byte var32 = 21;
      }

      while (var16 > var12) {
         var10002[var12] = (char)(var10002[var12] ^ var27 ^ switch (var12 % 7) {
            case 0 -> 2;
            case 1 -> 126;
            case 2 -> 58;
            case 3 -> 93;
            case 4 -> 60;
            case 5 -> 24;
            default -> 122;
         });
         var12++;
      }

      String var29 = new String(var10002).intern();
      int var18 = -1;
      c = var29;
      long var4 = 2085344525540465113L;
      long[] var10 = new long[6];
      int var7 = 0;
      String var8 = "b\u00c7h\u00f8F\u0082t\u00ea\u008e!(\u00cdn\u00eb\u00b5\u00ef\u00db\u00bas\u001a\u008a\u009b\u00d7\u00f8\u00c9\u009b\u009d\b\u00c8\u00d1X\u00fe";
      int var9 = "b\u00c7h\u00f8F\u0082t\u00ea\u008e!(\u00cdn\u00eb\u00b5\u00ef\u00db\u00bas\u001a\u008a\u009b\u00d7\u00f8\u00c9\u009b\u009d\b\u00c8\u00d1X\u00fe"
         .length();
      int var6 = 0;

      label36:
      while (true) {
         var18 = var6;
         var6 += 8;
         byte[] var11 = var8.substring(var18, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
         long[] var10000 = var10;
         var18 = var7++;
         long var25 = (var11[0] & 255L) << 56
            | (var11[1] & 255L) << 48
            | (var11[2] & 255L) << 40
            | (var11[3] & 255L) << 32
            | (var11[4] & 255L) << 24
            | (var11[5] & 255L) << 16
            | (var11[6] & 255L) << 8
            | var11[7] & 255L;
         byte var30 = -1;

         while (true) {
            long var36 = var25 ^ var4;
            switch (var30) {
               case 0:
                  var10000[var18] = var36;
                  if (var6 >= var9) {
                     d = var10;
                     e = new Integer[6];
                     protectionSeed = a(32304, 8220921254686218894L);
                     long var2 = 8028887681345236575L;
                     long var22 = 7771533880959483128L;
                     byte var23 = -1;
                     long var0 = 339562369323045543L;
                     protectionSeed = -1440627350;
                     break recoveredInitializationExit;
                  }
                  break;
               default:
                  var10000[var18] = var36;
                  if (var6 < var9) {
                     continue label36;
                  }

                  var8 = "*\u0098\u001a'\u0087\u00b9\u0086\u00c3\u001e\u00b5E3\u00baJ\u00c96";
                  var9 = "*\u0098\u001a'\u0087\u00b9\u0086\u00c3\u001e\u00b5E3\u00baJ\u00c96".length();
                  var6 = 0;
            }

            int var21 = var6;
            var6 += 8;
            var11 = var8.substring(var21, var6).getBytes(java.nio.charset.StandardCharsets.ISO_8859_1);
            var10000 = var10;
            var18 = var7++;
            var25 = (var11[0] & 255L) << 56
               | (var11[1] & 255L) << 48
               | (var11[2] & 255L) << 40
               | (var11[3] & 255L) << 32
               | (var11[4] & 255L) << 24
               | (var11[5] & 255L) << 16
               | (var11[6] & 255L) << 8
               | var11[7] & 255L;
            var30 = 0;
         }
      }
   
}
}

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9405;
      if (e[var3] == null) {
         e[var3] = (int)(d[var3] ^ var1);
      }

      return e[var3];
   }

   private static void recordAuxiliaryMethod_a() {
      f[0] = "G\u0013\b\u007ff[I\u001aOwa@\u0004\u001b\u00026@u`\u0013m{bcD\u0002Qvj|a5kyEfB8JV~\u0007H\u001e\\\"_\fz&LfDPM#NH`_G\u0001wA\u007f\u0005R%k'\\E\u001dDB]KqO\u0004oE}Gy\u0015Epz\\Y9Ps`\u0006p#s\"Cs_\f\u001f\"\u007fW\u0013>gHb";
      f[1] = "z\u0006T5\u0017Ly\b\f2PNuIr5MJ";
      f[2] = "1\u000b:\u001f\u0015@:\u0004+PhX)\u0003\"\u0019";
      f[3] = void.class;
      g[3] = "java/lang/Void";
      f[4] = "\u0012v@X.\u001b\u001c\u007f\u0007P)\u0000Q~J\u0011\u001f\u00196G#\f\u001f9\u0014B<f\u0001\u000e:\u007f]l*A+J'D!!/C\u0018c7?GW\u0017P*\u0011\u0013x-Xw\u0005\u001cB<f!1\t%\u001ea,\">j\\{\u0001\u0012\u001ed\\\r#?,V,q\f,\u000fp\n\u0007&\u001b8K\\\u0001\u001d\u0013\u001ad\u001bGrF8u\u0005g\u001e";
      f[5] = int.class;
      g[5] = "java/lang/Integer";
      f[6] = "h\\QO\u0006ndTP\u0004Ofx\\RO+rd]s\u0003\u000bdhG";
      f[7] = "Hv\u0004\rE\u0002D~\u0005F\f\nXv\u0007\re\u001eDw";
      f[8] = "\f2oHmu\u0000:n\u0003$}\u001c2lH@i\u00003G\now\n3v";
      f[9] = "?aIr+\u001b1h\u000ez,\u0000|iC;\u00077%A\u0002s\tB\u001di\",.3=`6y\fLdC\u0003t;% 3\u0010kw\u001a0w\u000fI\u000b1\u001cb\u0001X\u0000;\u00103\u0012u\u0000;\n@\u0000u#'!e3X\u0003#\u0017s\u000e'\u000f=\u0003f\f^\bC`c\u000fIt-&T-s%\u0012fQPR\u000e\u0011\u0006=\"R\u0003";
      f[10] = long.class;
      g[10] = "java/lang/Long";
      f[11] = "\u000b\u0017`\u0018#\u0005\u0000\u0018qWB\u000b\u000b\u0013u\r";
      f[12] = "$\u0018Q\u0014\\\u0002*XVv@_oxt'N!~Bh\u0010D\u0013 MT\u0017X=\u0012}Q:_/-\u0018Y\u000b\u001f?\b}H:C\u000b*\\K?n\u001c\u0006]\u000f\u0017Y\u000e\u0011\u001cIOZ\u0018\u0011\u0015k\u0013`8\u0012f\f-YL>Ek\u001cH4\u0018Um&|)&b_\u0015w\b\u0006Cm\n~\u001d=_\u000bIc9\"a4\u000f\\\u0018#ZH\u0019[CC\u001dK\u0018\\B%[X\u0004\u0015sy\u001aH\u0006A\r:_[O%";
      f[13] = "i\u0005'1] m\u0010kn4 ~C~\u0005k;\u000b=b\u0019^=<#~\bQy\u001eWU3y\u0004#0Y9k$k3f7U+\u0012=%\nM\u0015\u001f\u0003r8]';\u000bc\u001aS\u00010#p3f\u001d\"\ni9\u0004%\u00181F+_==PV&H=8\bbmX\u0005\r\u000bBiL\u000bk^BoX -\r}T\b|7\u0003&nT<(U\u0019hH?,\u0012b*F.2o";
      f[14] = "\u0018\u007fDD\r9_sK\u0014<uBS]\u001cZ\t\u0018k]KVx\u0018sI\u0005<0Z\u007f_JZvIc\u0016{";
      f[15] = "KuM8\u001e\r]r\u0016X\u001a\u001cIkB&\rq\u000bsH!Q\u0017M`Th`\bKgF&\u001c\u001eL<&";
      f[16] = "C\u0017\f+YH\u0003S\u000e.?u9\u0014b\u001f^L\u0012\u000f\u000e\u0014\u0002\u001e\u0003,l\n\u0000~$\u000bW5Z\u001f@,T<N\u001f$,\t.v|\f2cs@~4!Z%BC?RYrqJ3\u000b|4s]$\u0003n\u0012g\\\"<\u0002\u0004{B=SQ4MIA/T\u0013oa\u0013Ub\u0015\u007fL7+Cw\u007fW\u001d sN\u0000\u0017B]B7C\\\u001c\u000b3r\u0006B\u0011S\t.F]Gl";
   }

   @Override
   public String getName() {
      return this.a;
   }
}
