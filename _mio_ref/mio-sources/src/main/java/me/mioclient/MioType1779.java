package me.mioclient;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandler;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

public final class MioType1779 implements MioContract1416 {
   private static int protectionSeed = -155464;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType1779() {
   }

   public static HttpResponse m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(HttpRequest var0) {
      BodyHandler var2 = BodyHandlers.ofString();
      HttpRequest var1 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2);
   }

   public static HttpResponse m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      HttpRequest var0, BodyHandler var1
   ) {
      try {
         HttpClient var2 = HttpClient.newHttpClient();

         HttpResponse var3;
         try {
            BodyHandler var7 = var1;
            HttpRequest var6 = var0;
            HttpClient var5 = var2;
            CompletableFuture var10000 = var5.sendAsync(var6, var7);
            long var10001 = b(24819, 3309414786259491028L);
            TimeUnit var11 = TimeUnit.SECONDS;
            long var9 = var10001;
            CompletableFuture var8 = var10000;
            CompletableFuture var12 = var8.orTimeout(var9, var11);
            var3 = (HttpResponse)var12.join();
         } catch (Throwable var18) {
            if (var2 != null) {
               try {
                  HttpClient var14 = var2;
                  var14.close();
               } catch (Throwable var17) {
                  var18.addSuppressed(var17);
               }
            }

            throw var18;
         }

         if (var2 != null) {
            HttpClient var13 = var2;
            var13.close();
         }

         return var3;
      } catch (Throwable var19) {
         throw new RuntimeException(var19);
      }
   }

   public static CompletableFuture m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(HttpRequest var0) {
      BodyHandler var2 = BodyHandlers.ofString();
      HttpRequest var1 = var0;
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var2);
   }

   public static CompletableFuture m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      HttpRequest var0, BodyHandler var1
   ) {
      Supplier<HttpResponse> var10000 = () -> {
         try {
            HttpClient var2x = HttpClient.newHttpClient();

            HttpResponse var3x;
            try {
               BodyHandler var7 = var1;
               HttpRequest var6 = var0;
               HttpClient var5 = var2x;
               CompletableFuture var10000x = var5.sendAsync(var6, var7);
               long var10001 = b(15343, 7494184191781913545L);
               TimeUnit var11 = TimeUnit.SECONDS;
               long var9 = var10001;
               CompletableFuture var8 = var10000x;
               CompletableFuture var12 = var8.orTimeout(var9, var11);
               var3x = (HttpResponse)var12.join();
            } catch (Throwable var18) {
               if (var2x != null) {
                  try {
                     HttpClient var14 = var2x;
                     var14.close();
                  } catch (Throwable var17) {
                     var18.addSuppressed(var17);
                  }
               }

               throw var18;
            }

            if (var2x != null) {
               HttpClient var13 = var2x;
               var13.close();
            }

            return var3x;
         } catch (Throwable var19) {
            throw new RuntimeException(var19);
         }
      };
      ExecutorService var3 = m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB;
      Supplier<HttpResponse> lambdaLocal2 = var10000;
      return CompletableFuture.supplyAsync(lambdaLocal2, var3);
   }

   public static Builder m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(String var0, int var1) {
      int var3 = (-1632595170 ^ protectionSeed << 2) - (~protectionSeed | var1) ^ var1 >>> 1;
      String var2 = var0;
      Builder var4 = m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(var2, var3);
      return var4.GET();
   }

   public static Builder m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var0, BodyPublisher var1) {
      int var3 = ((int)(b(9862, 1181742165936856739L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
         | (int)(b(23753, 7421228410527032557L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535;
      String var2 = var0;
      Builder var10000 = m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(var2, var3);
      BodyPublisher var5 = var1;
      Builder var4 = var10000;
      return var4.POST(var5);
   }

   public static Builder m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(String var0, int var1) {
      Builder var10000 = HttpRequest.newBuilder();
      String var2 = var0;
      URI var4 = URI.create(var2);
      Builder var3 = var10000;
      return var3.uri(var4);
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 30757) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   private static void a() {
      g[0] = "j\u001c\u0005\u001bm=d\u0015B\u0013j&)\u0014\u000fRA\u0011p<N\u001aOdH\u0014nEh\u0015h\u001dz\u0010Jj1>O\u001d}\u0003uN\\\u00021<e\nC M\u0017I\u001fM1F\u001dEN^\u001cF\u001d_=L\u001ce\u0001t\u0018\u007f1E\u0005B\u000eBNI\u001bV\u001b@7Ne5\u001eC 2\u000bs)a\u001ac43,\u001c;H7S@n;E";
      g[1] = long.class;
      h[1] = "java/lang/Long";
      g[2] = int.class;
      h[2] = "java/lang/Integer";
      g[3] = "CB%P-~MKbX*e\u0000J/\u0019>DcQ>P\u0005 \u0019mCx+#Lkod\u0010#itY\\|z\u001eRc\u007f(&B~E\u000f)~_OZU\u0005u\u001dC@\r\bZJBs\u007f\u001eRE\u007fRQwHk^s{+i}vL|\u0016\\kN_mwy}I9E%~Lk8^\u0017kWq}u(";
      g[4] = "zmq\u0019{\u000eqb`V\u0006\u0016bei\u001f";
      g[5] = "4\u0018z\b>\u0006;\r\"\u0001d\u001c.WD\u001dd\u0018\f\u001c}\u001cu\u001b*]N\u001cy\u0004:\u001c~";
      g[6] = "E\u001e\u000f\u0011EVJ\u000bW\u0018\u001fL_Q1\u0004\u001fH}\u001a\b\u0005\u000eK[[;\u001f\u000fA\u007f\n\u001b\u001c\u0002KG\u001a\u000b";
      g[7] = "5\u001d HF\u0010:\bxA\u001c\n/R\u001e]\u001c\u000e\u001c\u0010?L\u0006\n";
      g[8] = void.class;
      h[8] = "java/lang/Void";
      g[9] = "\u001dSJnf\f\u0003[P!+\u0016\u0019QI}:\u001c\u0019F\u0012L'\u0014\u0007^Y{)\u001b\u001bWzz<\f\u0005W";
      g[10] = "ou\u000ePiYdz\u001f\u001f\bWoq\u001bE";
      g[11] = "m&Dvg\u0001s.^9*\u001bi$Ge;\u0011i3\u001cC \u0019b\u0012\\~=";
      g[12] = "\u007f)bGDPt&s\b>Tg'cG\bPp";
      g[13] = "\u0002)\u0005v-\u000b\r<]\u007fw\u0011\u0018f;cw\u0015:-\u0002bf\u0016\u001c";
      g[14] = "\u0017\u007f\b\"\u0013]\u0018jP+IG\r067IC/{\r3R]\u000e{Z\u0001RW\u0004V\u001f-Y_\u0018l";
      g[15] = "&8E@Zr)-\u001dt&U";
      g[16] = "LE!Dt\nRM;\u000b<\nHG#L5\u0011\bw\"U*\u0013OA%";
      g[17] = "6RD\u001fRE(Z^P\u001f_2PG\f\u000eU2G\u001c;\u0004U?FF\u0011\u000e";
      g[18] = "CB2df\\LWjm<FY\r\fq<B{F7u'\\ZF`G'VPk%k,^LQ7";
      g[19] = "\u0004?9\\\u0004\u007f\u000b*aU^e\u001ep\u0007I^a<;<ME\u007f\u001d;";
      g[20] = "uk\u00071>&.lK:\u0005.pP\tzd/q\u000b\u001cl5;\"r\u000fp:7\u001e";
      g[21] = "T-rXBh\u0005sbG|?\r*uV|jQ=>Z\u001fm\u000f3u;";
      g[22] = "j3EuwG1cGu\u001bL6|n1zN7n^L S``G*bQ9|$";
      g[23] = ",Uw\u001dVcm[h\u0004l=:H|\n\u000b$Z<C\t.\u0000l9@%VeO>y\u00122)O\by:37|\bZ9\u0012dz.g2&\bm\u0004=*\u00143y*i\u001f\u0010&T\u0004c\u0002Q\"P\u0018;@\u0011bj<<$\u0014\u0015n\u001f<4(#|\u0018c\u0016\u0002\u0012R\r[A)\t+[k\u0000\u00016g)T{]hw]j\u0016\u00068u]\u0006\u0012\u0000hdX\u007f\u0001\u001cghd8\u0006\u0012d.\u0005lG\u0015f\u0016";
      g[24] = ">gVRTdj&QPlgg{NnS=~#ZQ\u0010:mj(";
      g[25] = "7[\u0017\"3qc\u001a\u0010 \u000bwsz\b{fwtZi`g+iI\u000bc;z\t\u0019\u0018oe.nHUyo\u00107[\u0017\"3qc\u001a\u0010 \u000b";
      g[26] = "4PW8> k\u0015\u0001ST\u0007q=62m,jQ=n?=I3#l_\u001an\b\u001c6>~I\u000b\u0015\">\u001aIV\u0007\u001a]2W<Z,_\nD\u0005\f.b\u00017\u0006[\u001dk\rn#\u001d\u001f|\u001af1;\u000b}\u001cY]-\u0017c\u00036\u000e\u001d!h\u007fJ\u000b:\u0003@-0=<\u0013m\tN\u001c^\u0013v#E,g-jxi\u0003\u0005.6)\tU\u0002o\u007f%4R\u001ejtC";
      g[27] = "j\u0011m\u0003X/+\u001fr\u001abq|\f\u007f\u000b3vmnV$\fI\u000enR5\u0012{\u0000}v\u00050-\u000exu[\to\u0011Xb)\u0001I/xu\u0019\fv\ngU\"\u0006I6\u001ax/2-\u001b\u0011W7>+3@'\u0006,~\tk\u007f\u001f-^,QB8?H\u0015yx\b,u\u0002DP:\u0012R6qm\t\u000fT?~SeY\u007f;Qx\u0001\u0018e=C\u001c\\\u0007()F![\u001b-\" '\u001cYw3Fe\u001e\u0000kP";
      g[28] = "\t9yh\u0015I\u001c-v,k@\u001a2.i\u0006+[4,d\u000fO\u001a.*vkB\u0006a:k\tW\u0012n~\u0015";
      g[29] = "\u0014e$2m Vg}.\u000e;U}\u001f8hxRb}-|w\u0016\u001c$(5%Lzf*l9/";
      g[30] = "I.{f\u0012X\u000b,\"zqq?\u000b@>\b\u0005\u00114&|\n\\\rW";
      g[31] = "a@-YB*#BtE!\u0014\u001dbJ:\u001dr#\u0002k\u0003H.4Z\u0016\u0001Xw9ZpCZ.%9";
      g[32] = "\u0019p\u000f\u0013W\tG?\b\u0005<\u0000En5\u0003D\u0011So\u0015\u0005Q\u0005)2\u001c\u001fQ\u0002IlS\u0018Gi\u0017:\u001eN]\n\u0010d\u0010\u0005<";
      g[33] = "=Qg6\u0004jl\u000fw):-mWw\u001cA'fZ\u001bd\n79]v?Z591r9\n$<Ha%\u0005(\u0000\u000ff+\u0006na[',\u0004V";
      g[34] = "\u001c\u0011~_g=MOn@YgL\u000eB@%yj\u0015cQ?}!Lb@:?\u001d\u001d<P%\u0001";
      g[35] = "qqRX\u0011)%0UZ)32tT\u0000X\u00014}J\u000f)\"qr\u0013XC2!}IdB%t5O\u001bF:6`,ZT6s4M\u000e\u00151q\f";
      g[36] = "N39\naa\u000f=&\u0013[?X.\u0014,\n1&?.0=;\u0014a!\f:':S\u0011\t\u0017 (lt\u0001&`8I\u0011\u0010\u0017<\fk0\u0013\u0012\u0011\u001bG1W:&\tPp\u0011b%\u001fPy3>\u001f?S\nT\u0000&K\u007f)3173Y95\u000b\u0003.g\u000e\u00078\b\u000fG/5'\u0001\u001a|3Sd\u001c>c\rljj\u0015;$\u00011:\u0017;H\u00057j\u0006>1\u0016+e\n\u0002$\u00156`\u001er/R&#t";
   }

   static {
      long[] var18 = new long[]{
         470696271098561176L, 2723878370083019449L, 7568908599990966300L, 384957972291509267L, 7424516156182062226L, -2557590921513137680L
      };
      c = var18;
      Integer[] var19 = new Integer[6];
      d = var19;
      long[] var20 = new long[]{1181742165936884817L, 7421228410527115086L, 3309414786259491018L, 7494184191781913559L, 2337174916498510436L};
      e = var20;
      Long[] var21 = new Long[5];
      f = var21;
      Object[] var22 = new Object[]{
         "j\u001c\u0005\u001bm=d\u0015B\u0013j&)\u0014\u000fRA\u0011p<N\u001aOdH\u0014nEh\u0015h\u001dz\u0010Jj1>O\u001d}\u0003uN\\\u00021<e\nC M\u0017I\u001fM1F\u001dEN^\u001cF\u001d_=L\u001ce\u0001t\u0018\u007f1E\u0005B\u000eBNI\u001bV\u001b@7Ne5\u001eC 2\u000bs)a\u001ac43,\u001c;H7S@n;E",
         long.class,
         int.class,
         "CB%P-~MKbX*e\u0000J/\u0019>DcQ>P\u0005 \u0019mCx+#Lkod\u0010#itY\\|z\u001eRc\u007f(&B~E\u000f)~_OZU\u0005u\u001dC@\r\bZJBs\u007f\u001eRE\u007fRQwHk^s{+i}vL|\u0016\\kN_mwy}I9E%~Lk8^\u0017kWq}u(",
         "zmq\u0019{\u000eqb`V\u0006\u0016bei\u001f",
         "4\u0018z\b>\u0006;\r\"\u0001d\u001c.WD\u001dd\u0018\f\u001c}\u001cu\u001b*]N\u001cy\u0004:\u001c~",
         "E\u001e\u000f\u0011EVJ\u000bW\u0018\u001fL_Q1\u0004\u001fH}\u001a\b\u0005\u000eK[[;\u001f\u000fA\u007f\n\u001b\u001c\u0002KG\u001a\u000b",
         "5\u001d HF\u0010:\bxA\u001c\n/R\u001e]\u001c\u000e\u001c\u0010?L\u0006\n",
         void.class,
         "\u001dSJnf\f\u0003[P!+\u0016\u0019QI}:\u001c\u0019F\u0012L'\u0014\u0007^Y{)\u001b\u001bWzz<\f\u0005W",
         "ou\u000ePiYdz\u001f\u001f\bWoq\u001bE",
         "m&Dvg\u0001s.^9*\u001bi$Ge;\u0011i3\u001cC \u0019b\u0012\\~=",
         "\u007f)bGDPt&s\b>Tg'cG\bPp",
         "\u0002)\u0005v-\u000b\r<]\u007fw\u0011\u0018f;cw\u0015:-\u0002bf\u0016\u001c",
         "\u0017\u007f\b\"\u0013]\u0018jP+IG\r067IC/{\r3R]\u000e{Z\u0001RW\u0004V\u001f-Y_\u0018l",
         "&8E@Zr)-\u001dt&U",
         "LE!Dt\nRM;\u000b<\nHG#L5\u0011\bw\"U*\u0013OA%",
         "6RD\u001fRE(Z^P\u001f_2PG\f\u000eU2G\u001c;\u0004U?FF\u0011\u000e",
         "CB2df\\LWjm<FY\r\fq<B{F7u'\\ZF`G'VPk%k,^LQ7",
         "\u0004?9\\\u0004\u007f\u000b*aU^e\u001ep\u0007I^a<;<ME\u007f\u001d;",
         "uk\u00071>&.lK:\u0005.pP\tzd/q\u000b\u001cl5;\"r\u000fp:7\u001e",
         "T-rXBh\u0005sbG|?\r*uV|jQ=>Z\u001fm\u000f3u;",
         "j3EuwG1cGu\u001bL6|n1zN7n^L S``G*bQ9|$",
         ",Uw\u001dVcm[h\u0004l=:H|\n\u000b$Z<C\t.\u0000l9@%VeO>y\u00122)O\by:37|\bZ9\u0012dz.g2&\bm\u0004=*\u00143y*i\u001f\u0010&T\u0004c\u0002Q\"P\u0018;@\u0011bj<<$\u0014\u0015n\u001f<4(#|\u0018c\u0016\u0002\u0012R\r[A)\t+[k\u0000\u00016g)T{]hw]j\u0016\u00068u]\u0006\u0012\u0000hdX\u007f\u0001\u001cghd8\u0006\u0012d.\u0005lG\u0015f\u0016",
         ">gVRTdj&QPlgg{NnS=~#ZQ\u0010:mj(",
         "7[\u0017\"3qc\u001a\u0010 \u000bwsz\b{fwtZi`g+iI\u000bc;z\t\u0019\u0018oe.nHUyo\u00107[\u0017\"3qc\u001a\u0010 \u000b",
         "4PW8> k\u0015\u0001ST\u0007q=62m,jQ=n?=I3#l_\u001an\b\u001c6>~I\u000b\u0015\">\u001aIV\u0007\u001a]2W<Z,_\nD\u0005\f.b\u00017\u0006[\u001dk\rn#\u001d\u001f|\u001af1;\u000b}\u001cY]-\u0017c\u00036\u000e\u001d!h\u007fJ\u000b:\u0003@-0=<\u0013m\tN\u001c^\u0013v#E,g-jxi\u0003\u0005.6)\tU\u0002o\u007f%4R\u001ejtC",
         "j\u0011m\u0003X/+\u001fr\u001abq|\f\u007f\u000b3vmnV$\fI\u000enR5\u0012{\u0000}v\u00050-\u000exu[\to\u0011Xb)\u0001I/xu\u0019\fv\ngU\"\u0006I6\u001ax/2-\u001b\u0011W7>+3@'\u0006,~\tk\u007f\u001f-^,QB8?H\u0015yx\b,u\u0002DP:\u0012R6qm\t\u000fT?~SeY\u007f;Qx\u0001\u0018e=C\u001c\\\u0007()F![\u001b-\" '\u001cYw3Fe\u001e\u0000kP",
         "\t9yh\u0015I\u001c-v,k@\u001a2.i\u0006+[4,d\u000fO\u001a.*vkB\u0006a:k\tW\u0012n~\u0015",
         "\u0014e$2m Vg}.\u000e;U}\u001f8hxRb}-|w\u0016\u001c$(5%Lzf*l9/",
         "I.{f\u0012X\u000b,\"zqq?\u000b@>\b\u0005\u00114&|\n\\\rW",
         "a@-YB*#BtE!\u0014\u001dbJ:\u001dr#\u0002k\u0003H.4Z\u0016\u0001Xw9ZpCZ.%9",
         "\u0019p\u000f\u0013W\tG?\b\u0005<\u0000En5\u0003D\u0011So\u0015\u0005Q\u0005)2\u001c\u001fQ\u0002IlS\u0018Gi\u0017:\u001eN]\n\u0010d\u0010\u0005<",
         "=Qg6\u0004jl\u000fw):-mWw\u001cA'fZ\u001bd\n79]v?Z591r9\n$<Ha%\u0005(\u0000\u000ff+\u0006na[',\u0004V",
         "\u001c\u0011~_g=MOn@YgL\u000eB@%yj\u0015cQ?}!Lb@:?\u001d\u001d<P%\u0001",
         "qqRX\u0011)%0UZ)32tT\u0000X\u00014}J\u000f)\"qr\u0013XC2!}IdB%t5O\u001bF:6`,ZT6s4M\u000e\u00151q\f",
         "N39\naa\u000f=&\u0013[?X.\u0014,\n1&?.0=;\u0014a!\f:':S\u0011\t\u0017 (lt\u0001&`8I\u0011\u0010\u0017<\fk0\u0013\u0012\u0011\u001bG1W:&\tPp\u0011b%\u001fPy3>\u001f?S\nT\u0000&K\u007f)3173Y95\u000b\u0003.g\u000e\u00078\b\u000fG/5'\u0001\u001a|3Sd\u001c>c\rljj\u0015;$\u00011:\u0017;H\u00057j\u0006>1\u0016+e\n\u0002$\u00156`\u001er/R&#t"
      };
      g = var22;
      String[] var23 = new String[37];
      var23[1] = "java/lang/Long";
      var23[2] = "java/lang/Integer";
      var23[8] = "java/lang/Void";
      h = var23;
      long var16 = b(4665, 1951258066723432984L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
