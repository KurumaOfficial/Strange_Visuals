package me.mioclient;

import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType0331 extends MioType1532 {
   private final Module m$$iNGCREoIKrEwQSu1QP7cjEUdzivS1VMghjgsC8MUvXZltLc4Jb6rAIjxGb62f0MVWwKmpdP7upWS7HzT9iAzWQYGhJOmToYy4;
   private static int protectionSeed = -840314;
   private static final long[] a;
   private static final Integer[] b;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] g;
   private static final String[] h;

   public MioType0331(ModuleListModule var1, Module var2) {
      super(
         () -> {
            int var2x = ((int)(d(16138, 7193263260071313262L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
               | (int)(d(9741, 8400969031004857963L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535;
            Module var1x = var2;
            String var3 = var1x.getInfoString(var2x);
            return Text.literal(var3);
         },
         () -> {
            boolean var10;
            label22: {
               label21: {
                  Module var2x = var2;
                  if (var2x.isToggled()) {
                     Module var3 = var2;
                     if (var3.isDrawn()) {
                        Module var4 = var2;
                        Keybind var10000 = var4.getKeybind();
                        int var6 = (17234 ^ protectionSeed >>> 16 & 65535) << 16 | 2146 - (protectionSeed & 65535) & 65535;
                        Keybind var5 = var10000;
                        if (!var5.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var6)) {
                           break label21;
                        }

                        MioType0042 var7 = var1.m$$fcTxag5wkf4gQwltEkR7nOmhmXQhCRAhiXJWYMECats1x6lr2shS47WgG6n8bZ5tSPhR46bHdhREjuCrPoSM7f7ANfjPeXw37;
                        Boolean var8 = (Boolean)var7.getValue();
                        if (!var8) {
                           break label21;
                        }
                     }
                  }

                  var10 = false;
                  break label22;
               }

               var10 = true;
            }

            boolean var9 = var10;
            return var9;
         }
      );
      this.m$$iNGCREoIKrEwQSu1QP7cjEUdzivS1VMghjgsC8MUvXZltLc4Jb6rAIjxGb62f0MVWwKmpdP7upWS7HzT9iAzWQYGhJOmToYy4 = var2;
   }

   public Module m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k(int var1) {
      return this.m$$iNGCREoIKrEwQSu1QP7cjEUdzivS1VMghjgsC8MUvXZltLc4Jb6rAIjxGb62f0MVWwKmpdP7upWS7HzT9iAzWQYGhJOmToYy4;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long d(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 100) & 32767;
      if (d[var3] == null) {
         d[var3] = c[var3] ^ var1;
      }

      return d[var3];
   }

   private static void b() {
      g[0] = "i`miqagi*avz*hg Y^74\u0001BplV=\rA(mjR:lv=q<7HOmHi!V|b1m\b2b@ji'|,ZGj!v-8Oj;`veLH\rVv{<02cR;gNtT->uVtN[~<D,EJ}\\q.G}:3i{R@";
      g[1] = int.class;
      h[1] = "java/lang/Integer";
      g[2] = "r\u000fJMG\u0011y\u0000[\u0002:\tj\u0007RK";
      g[3] = "={)_r\r={>\u0003~\u0002'0>\u001d~\u0017 AoD)U";
      g[4] = "3;\u0004e/\t3;\u00139#\u0006)p\u0013'#\u0013.\u0001EywP";
      g[5] = "/ \bt\u0019d!)O|\u001e\u007fl(\u0002=\u001a\u007f\u00001jj\u001ees,@CBm2/v/>;&\u0013Gc\u0002Z\u0016pQ-\u001dQ$#nH6f\u0011\u0013Jr\t@.}up4Lp1v@&s\u0011\u0002U+\tr\u000b<qk3`:=S-\tN\u0016)g]:e\u0013,MK\u0001]\r+\u0017N9N\u000f\fVs\u0012";
      g[6] = boolean.class;
      h[6] = "java/lang/Boolean";
      g[7] = ".$J0]g%+[\u007f1d+)Y0\u001d";
      g[8] = "Hd\u001c\b EFm[\u0000'^\u000bl\u0016Ay}k[F?zK`k\u000b\u0012z\u0013\u00173Z\u000e\u0005POqf+\u001fE\u0016Dz\"\u0001ZWfA+:C\\L~\u0006 g\u007fqY\u0010\u0013D\u001di\u0002\u0016}Bam\u00004(\u007fQUtQ\bAjbV\u0015\u000f\u0018\u007fRj \u0011zlY\u000b#\u0000aj9\u0004\u00028RHnU,-";
      g[9] = "cf\u007fK\u0005\u0001hin\u0004d\u000fcbj^";
      g[10] = "B]q:\u0007ALT62\u0000Z\u0001U{s+mX}:;%\u0018`U\u001ad\u0002i@\\\u000e1 \u0016\u0019\u007f;<\u0017\u007f]\u000f(#[@MK7\u0001'ka^9\u0010,am\u000f*=,aw|8=\u000f}\\Y\u000b\u0010/yjO6o#g~Z4\u0016$\u0019\u001d_7\u0001Xw[h\u0015;\tH\u001bmh\u001a\"K{\u0001\u001a\u001a/";
      g[11] = long.class;
      h[11] = "java/lang/Long";
      g[12] = "H,\u000ew\u0017HM9\\|iD_|TlQd9\u0019RI\u0010q>\u0014i~.\u001e7*IoQ~)/\u0007~\n\u0019J\u001em('[\u001a\"k.2Q8\u000e}[7}H)YxP{8\u000fDl\t@\f\u000f\u000eH\u0006\u0018-\u0014P~/\u001f\u001a/J|X~*,Gs\u000ep\u001d+HX9\u001d#+X]\u000e\u001f/)P\u0011\u0017Q\u0012-\u0007k\u0017]OP\n.\u0012HI;\u000b\u007fRNs";
      g[13] = "3\u000b-\u0012{\u0004k\u000fx\t\u001b\u0010gR9\u0007\\\u0000\u000e\n{\u0011rTe\u000b*Qtn3\u000b-\u0012{\u0004k\u000fx\t\u001b";
      g[14] = "#d\rC+5:$\n(?::\u001a\u0015F7\f:!\u0012N?W8+\u0012Ua-8'O(i'\":\u0012H/f#5s";
      g[15] = "$)?O3B=i8$)[\rl([. }):MrK|xzKH";
      g[16] = "l,|;9U4() YU6vq.0Y\u000fxq>4?m.n*cTl\u007f.,Y";
      g[17] = "8\u001a\u0013'<+8\u0001FaZ6o\u001c\u0017z6\u0004>[K\"bS;\u0010\u0013|;3}Q\u0012sZhk\u0018\rr`+i_\u000e\u001d";
      g[18] = "l\u0003-`J]uC*\u000b^Ru\u007f>z[^oPS0M\u0007oB:5XUd<";
      g[19] = "pj\u0012\u0015\u0018ri*\u0015~\u0002kI2\u0003\u0011\u0007}yUPA\u0018y/>Q\u0010X\u007f\u0015";
      g[20] = "\\f@g|9\u000e!K\"F,\fg$r\">\f\u001bDp(~^v\u0003'w2a";
      g[21] = "Ou\u0012]\u000f\u0019N{\u000b\u0006b-4a%m\u0003\u0014\u001fzIf_F\u000eY+x]&)~\u0010G\u0007GMY\u0013N\u0013G)YN\\+$\u0001G$\u0001\u001d&9T\u001dW\u001f\u001b2'\u001e\u0000,\u0012>~;F.\u0005)v)`:\u0004/IEv&\u001a0&\u0016F\u0010\u0011LZ\u0013a29\u001e %g\"\u0014:^\u0004\u0005\"\u000f\u0010U4<]\u0001\u0019~\u0014S\u001e\u0011\u0011atB\u0012\u001e\r(\u000eB\u001eCp";
   }

   static {
      long[] var18 = new long[]{
         -8248933960933495647L,
         208134614866984472L,
         7452418211038650977L,
         3514131815553201595L,
         -2991188304787015311L,
         8444664227984207105L,
         4726284889470632803L
      };
      a = var18;
      Integer[] var19 = new Integer[7];
      b = var19;
      long[] var20 = new long[]{7193263260071345219L, 986055562280512708L, 8400969031004909531L};
      c = var20;
      Long[] var21 = new Long[3];
      d = var21;
      Object[] var22 = new Object[]{
         "i`miqagi*avz*hg Y^74\u0001BplV=\rA(mjR:lv=q<7HOmHi!V|b1m\b2b@ji'|,ZGj!v-8Oj;`veLH\rVv{<02cR;gNtT->uVtN[~<D,EJ}\\q.G}:3i{R@",
         int.class,
         "r\u000fJMG\u0011y\u0000[\u0002:\tj\u0007RK",
         "={)_r\r={>\u0003~\u0002'0>\u001d~\u0017 AoD)U",
         "3;\u0004e/\t3;\u00139#\u0006)p\u0013'#\u0013.\u0001EywP",
         "/ \bt\u0019d!)O|\u001e\u007fl(\u0002=\u001a\u007f\u00001jj\u001ees,@CBm2/v/>;&\u0013Gc\u0002Z\u0016pQ-\u001dQ$#nH6f\u0011\u0013Jr\t@.}up4Lp1v@&s\u0011\u0002U+\tr\u000b<qk3`:=S-\tN\u0016)g]:e\u0013,MK\u0001]\r+\u0017N9N\u000f\fVs\u0012",
         boolean.class,
         ".$J0]g%+[\u007f1d+)Y0\u001d",
         "Hd\u001c\b EFm[\u0000'^\u000bl\u0016Ay}k[F?zK`k\u000b\u0012z\u0013\u00173Z\u000e\u0005POqf+\u001fE\u0016Dz\"\u0001ZWfA+:C\\L~\u0006 g\u007fqY\u0010\u0013D\u001di\u0002\u0016}Bam\u00004(\u007fQUtQ\bAjbV\u0015\u000f\u0018\u007fRj \u0011zlY\u000b#\u0000aj9\u0004\u00028RHnU,-",
         "cf\u007fK\u0005\u0001hin\u0004d\u000fcbj^",
         "B]q:\u0007ALT62\u0000Z\u0001U{s+mX}:;%\u0018`U\u001ad\u0002i@\\\u000e1 \u0016\u0019\u007f;<\u0017\u007f]\u000f(#[@MK7\u0001'ka^9\u0010,am\u000f*=,aw|8=\u000f}\\Y\u000b\u0010/yjO6o#g~Z4\u0016$\u0019\u001d_7\u0001Xw[h\u0015;\tH\u001bmh\u001a\"K{\u0001\u001a\u001a/",
         long.class,
         "H,\u000ew\u0017HM9\\|iD_|TlQd9\u0019RI\u0010q>\u0014i~.\u001e7*IoQ~)/\u0007~\n\u0019J\u001em('[\u001a\"k.2Q8\u000e}[7}H)YxP{8\u000fDl\t@\f\u000f\u000eH\u0006\u0018-\u0014P~/\u001f\u001a/J|X~*,Gs\u000ep\u001d+HX9\u001d#+X]\u000e\u001f/)P\u0011\u0017Q\u0012-\u0007k\u0017]OP\n.\u0012HI;\u000b\u007fRNs",
         "3\u000b-\u0012{\u0004k\u000fx\t\u001b\u0010gR9\u0007\\\u0000\u000e\n{\u0011rTe\u000b*Qtn3\u000b-\u0012{\u0004k\u000fx\t\u001b",
         "#d\rC+5:$\n(?::\u001a\u0015F7\f:!\u0012N?W8+\u0012Ua-8'O(i'\":\u0012H/f#5s",
         "$)?O3B=i8$)[\rl([. }):MrK|xzKH",
         "l,|;9U4() YU6vq.0Y\u000fxq>4?m.n*cTl\u007f.,Y",
         "8\u001a\u0013'<+8\u0001FaZ6o\u001c\u0017z6\u0004>[K\"bS;\u0010\u0013|;3}Q\u0012sZhk\u0018\rr`+i_\u000e\u001d",
         "l\u0003-`J]uC*\u000b^Ru\u007f>z[^oPS0M\u0007oB:5XUd<",
         "pj\u0012\u0015\u0018ri*\u0015~\u0002kI2\u0003\u0011\u0007}yUPA\u0018y/>Q\u0010X\u007f\u0015",
         "\\f@g|9\u000e!K\"F,\fg$r\">\f\u001bDp(~^v\u0003'w2a",
         "Ou\u0012]\u000f\u0019N{\u000b\u0006b-4a%m\u0003\u0014\u001fzIf_F\u000eY+x]&)~\u0010G\u0007GMY\u0013N\u0013G)YN\\+$\u0001G$\u0001\u001d&9T\u001dW\u001f\u001b2'\u001e\u0000,\u0012>~;F.\u0005)v)`:\u0004/IEv&\u001a0&\u0016F\u0010\u0011LZ\u0013a29\u001e %g\"\u0014:^\u0004\u0005\"\u000f\u0010U4<]\u0001\u0019~\u0014S\u001e\u0011\u0011atB\u0012\u001e\r(\u000eB\u001eCp"
      };
      g = var22;
      String[] var23 = new String[22];
      var23[1] = "java/lang/Integer";
      var23[6] = "java/lang/Boolean";
      var23[11] = "java/lang/Long";
      h = var23;
      long var16 = d(3907, 4814423844858990374L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
