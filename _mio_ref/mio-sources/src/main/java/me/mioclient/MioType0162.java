package me.mioclient;

import me.mioclient.portable.NativeBridge;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;

public final class MioType0162 implements MioContract1416 {
   private static SpeedMineModule speedmine;
   private final MioType0557 m$$Kc6JoWQAZVTh1pDlhEAz5keVtQofb8xifR5bF64Kxw2opieuWltPlvWFbHKS21QJ2qicMAL0RRvvxpK3WU1juOvNUQNvQLZk7 = new MioType0557();
   private final AutoMineModule m$$rLNFAZKw3HWzleyte4FLdYnbOiDzt30ZuVdIXCLMav8qSbL4DDtLJZcwDFl6G2jex9eC6FueJHwcBr2gPlIz84dvOLDhX4XnU;
   private BlockPos m$$3ykacRepRXDt3axgJQVQoXiFxAn7TxcKax4IAWR6z2WWiUVsWM6tAPPalwd0vsnIDTxqoG2lUwLuaY5xCPS4dAvqB5XBMG1DW;
   private static int protectionSeed = -870443203;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   MioType0162(AutoMineModule var1) {
      this.m$$rLNFAZKw3HWzleyte4FLdYnbOiDzt30ZuVdIXCLMav8qSbL4DDtLJZcwDFl6G2jex9eC6FueJHwcBr2gPlIz84dvOLDhX4XnU = var1;
   }

   public boolean m$$nk6Numy9guEUZLDfTW0E6XkEkXSb7FMP4MNvZ7FwU3aeL5jBxMcRLEudqwE1R0jorU6I8jkqisJ31uEdyHmjpqsXviFRPdgCl(int var1) {
      int var4 = ((1582584229 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      MioType0162 var3 = this;
      BlockPos var2 = var3.m$$3jp1lbQsDFC93cd6F5ZIkHe1fmNje9b1YYHvRwLCXnKprfxQUzCQeWNoz1AezIAWUeUJBHyQFtPu4Sda2vh3XvdGpubpj8gmx(var4);
      if (var2 != null) {
         BlockPos var6 = var2;
         ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         if (!((WorldView)var5).isAir(var6)) {
            return true;
         }
      }

      SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      int var8 = (2119143716 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      SpeedMineModule var7 = var10000;
      return var7.m$$q0fWKCj3gzUQosg2XRK0ysoJvxZ4UvAgrPin46NhLly7wWr8PDr5ZeQuY1oq3kLZNecSKsyXzYCC6OvJZpBMDgTEA1EpLdMbm(var8) != null;
   }

   public BlockPos m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(int var1) {
      SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      int var4 = -46531670 - (870443202 | var1) ^ var1 >>> 1;
      SpeedMineModule var3 = var10000;
      MioType0502 var2 = var3.m$$q0fWKCj3gzUQosg2XRK0ysoJvxZ4UvAgrPin46NhLly7wWr8PDr5ZeQuY1oq3kLZNecSKsyXzYCC6OvJZpBMDgTEA1EpLdMbm(var4);
      if (var2 == null) {
         return null;
      }

      int var6 = (((408431312 ^ var1 + 16) + 17 >>> 17 | (408431312 ^ var1 + 16) + 17 << 15) ^ protectionSeed) - 16;
      MioType0502 var5 = var2;
      return var5.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var6);
   }

   public BlockPos m$$3jp1lbQsDFC93cd6F5ZIkHe1fmNje9b1YYHvRwLCXnKprfxQUzCQeWNoz1AezIAWUeUJBHyQFtPu4Sda2vh3XvdGpubpj8gmx(int var1) {
      int var5 = (int)(-1637660277L ^ var1 >>> 8);
      long var3 = 200L;
      MioType0557 var2 = this.m$$Kc6JoWQAZVTh1pDlhEAz5keVtQofb8xifR5bF64Kxw2opieuWltPlvWFbHKS21QJ2qicMAL0RRvvxpK3WU1juOvNUQNvQLZk7;
      return var2.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var5)
         ? null
         : this.m$$3ykacRepRXDt3axgJQVQoXiFxAn7TxcKax4IAWR6z2WWiUVsWM6tAPPalwd0vsnIDTxqoG2lUwLuaY5xCPS4dAvqB5XBMG1DW;
   }

   public void m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(BlockPos var1, int var2) {
      this.m$$3ykacRepRXDt3axgJQVQoXiFxAn7TxcKax4IAWR6z2WWiUVsWM6tAPPalwd0vsnIDTxqoG2lUwLuaY5xCPS4dAvqB5XBMG1DW = var1;
      int var4 = (int)(-1024834232L ^ var2 >>> 8);
      MioType0557 var3 = this.m$$Kc6JoWQAZVTh1pDlhEAz5keVtQofb8xifR5bF64Kxw2opieuWltPlvWFbHKS21QJ2qicMAL0RRvvxpK3WU1juOvNUQNvQLZk7;
      var3.reset(var4);
   }

   public boolean m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(long var1, int var3) {
      int var7 = (
            (((532081709 ^ protectionSeed + var3) >>> 7 | (532081709 ^ protectionSeed + var3) << 25) ^ var3) >>> 3
               | (((532081709 ^ protectionSeed + var3) >>> 7 | (532081709 ^ protectionSeed + var3) << 25) ^ var3) << 29
         )
         ^ protectionSeed;
      long var5 = var1;
      MioType0557 var4 = this.m$$Kc6JoWQAZVTh1pDlhEAz5keVtQofb8xifR5bF64Kxw2opieuWltPlvWFbHKS21QJ2qicMAL0RRvvxpK3WU1juOvNUQNvQLZk7;
      return var4.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var7);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         3420096024304779539L,
         2391290062211525861L,
         8793730940837014502L,
         301565102194282373L,
         55481667039094756L,
         -1272601275749098325L,
         5777697400670878691L,
         1873966546455793724L,
         2176563617656408577L,
         5893856959703993816L,
         -794714127033096608L,
         6882378987833857649L,
         -6082693076225816884L,
         4305572044306687655L,
         -6378353928793613393L,
         5897523018683550933L,
         2658976502296352626L,
         -4201857699357978497L,
         -4076822853724541731L,
         -5164236659965352361L,
         -1730810770048772699L,
         -6565522527617213898L,
         5799072726006437845L,
         8849435604515258725L,
         4403237525923882262L
      };
      c = var0;
      Integer[] var1 = new Integer[25];
      d = var1;
      long[] var2 = new long[]{4389984367844114019L, 7593830817020941285L, -4262113708053147565L, -5696518134525079782L};
      e = var2;
      Long[] var3 = new Long[4];
      f = var3;
      Object[] var4 = new Object[]{
         "G\u0005dr{VI\f#z|M\u0004\rn;G\r\u001f/<MSkl\u0016\u000e}h\u000fH:\u0003Xe`^$\u001a~y}\u0019\u0001'e@W\u001d\b~^s\fI\u0012.]xm}0|tb_GV&|pU\u001eR2.J`fQ>VVT\u0018'\u0001J%ax&{{jQS*\rR'ME\u0001\u000e.]`_,$XB",
         int.class,
         "\u0011<\u0016~\u0019F\u001f5Qv\u001e]R4\u001c78f\u0019`i@\u0014_:5JP)\u0019\u00045BfI\u007f\t5ZyHx%\u001emr\u0019F\ra{#\u001a]::UBBx3\t\u007f\\;@\u001d\u0010\u000bADe\u0016(H 5\u0019\u001e\tv':E3;\bk&a55Q*2\u0010\t\tp#\u001a\u007f2\u0017Vx5c\u000e-Z#\u0004",
         "\u0011\u0006Do\u000b\u0018\u0011\u0006S3\u0007\u0017\u000bMS-\u0007\u0002\f<\u0002rUI",
         "@_\u0010b*KNVWj-P\u0003W\u001a+\t|`}lK\u0017iLsZXwS[nKU\u0019W\u0019k[X{uy]tx\bQOJI>\u001bRNIIVqgE\bxI5eKByN0BlM\b9\u0001ftsJ}p\u001cYpgf\"mfokK\u0001kic\u007fa\u0016Ng^IZugi\b\f\u007f\r",
         long.class,
         boolean.class,
         void.class,
         "\u0013\u0017\u0018\u0002\u001c#\u001d\u001e_\n\u001b8P\u001f\u0012K0\u000f\t7S\u0003>z1\u001fs\\\u0019\u000b\u0011\u0016g\t;tH5R\u0004\f\u001d\fEA\u001b@\"\u001c\u0001^9<\t0\u0014P(7\u0003<EC\u00057\u0003&6Q\u0005\u0014\u001f\r\u0013b(4\u001b;\u0005_W8\u0005/\u0010].?{L\u0015^9C\u0015\n\"|\u0003\u0012*J'\u0001\"9)*Ks\"4",
         "d\u0017]\u0005:\u0005d\u0017JY6\n~\\JG6\u001fy-\u001f\u0018o",
         "'\fl\u0007}))\u0005+\u000fz2d\u0004fN 2,\u0002\r\u0004l<\u0001\u001d\u0017-G\u0003!\u000e7\u001a^%\u0013;)>f<\u0001\u000b\u0000ZY\u00173[\f)!/%+\u000fXQ.\u001d\\./B\u000e\r\u0005\b\tF#8\u000e.[G)\u001b;\u0007\u0006a-)=5%\\sy_3\u0019Y\f\b9p\u0002B\t9\u0006s\u0012M\u0017\u0005/\u0010\u0003\\",
         "xC[,\u000b=sLJcj3xGN9",
         "O\u0013\r1=%\u0014R\\d[;\u001c\u0015\r?7\tKSVdd^KWS'7%\u001b\u0003Qe[b\u0014\f\u000b:c'O\u0016\u0013X",
         "\u00058YD\u0016lA}]\u0003dqS~[\u0007d2U?V\u0018\u0016vRe\n{Y;[y\tK\br]f6",
         "\u0014N\nuz]\u0014[\bt\u0002G\u0001\u0013\u0010RY`gF7C=\u0018K\u00052|^X\u007fA[BxX\u001c}\u0005SaAM]\t_H\u001cKyR$sdDn3X[l`{0\u007f}ZT]\u0005ngK|c('B@Vs\u0017][{TP'.N\u001aCDP^Esfu1`cs]n\bWEYKO3\u001e;I\u0017_\tl\u007fNM\u0003j$<\u001cRS\u0011th\u001e\u0010?",
         "jd\u001fEy[4?\u000eL\u0013ByyZ\u001ek\u001e1?8\u0007_i\u001edZ\u0017\u007f\u0019\u001bh3=pg8l\u000f\u0019UE8d\u000bEBv\u0015+;\u0003Wl\u00053\"\u0004iI%\f<\u000eX~8\n'\u001ba\u001e\u001c8\u0013=Zx\b8<>Yg$\f/\u0000KZi\u000e\r\u0015)Y5n1\u0002\u007fh-(\u000b\u0004q\u0017:0\u0011|*Lo5\u0002\u000enK5iaF-\u0019*9\u001a\u0016y\u001bhU",
         "WtY\u001fL'\u00131]X>%@e_`E{1\u0014Wnw2'6KB\u000e\u0005\r6jpD\u000b\u0013\u0017JDZ']\u0004tyD\u0005\u000bw\u0007\u001f\u007f%1.Tg\u0005\u001b4\u0014KD\u0001\u0011\b4VRq8Qyr\u001aA\t\u00102L`u\u000fP\u0012N_p8\u0002#SBp\u0002(\nz|\\\u000e]5n\u0010]2=\u0013\u0006 \u0005>\u0006t\u000e\u0018\u0006\u007f\u0006(6\u0019Uz\f*D]R PI\nE[&\u000eqO\u001eA>l",
         "80T=\u0013\u001f:xQL\u000f\f*;R\"5cM Q#\u0018}_%\u0011#Pp\\\u0001R=\u0011GD<\u001a\u001eV}x\u000b\u000562A`~T\n\ndb3U35Z6\u001a&6Wrk\u001b\u0017\u001dSG\u007fy\t\b8fk)1\u000f\u0011QV0;\u0007!\u001eA<(\u001e\u0012jC\u000e\u0005\u0010'i?\u000f\u0012\b\u0006el'ju\u0001\u001af!\u00181\u0006@:BS=\nK~=S(\bJ\u0006",
         "r%*XC~6::L3K\u000b?\u0006sRr $jx\u000e 1\u0007\bf\f@\u0016 3YV!r\u00070PB!\u0016\u0007mBzB>\u0019\u0007\u001fL@\u0006\n>IN}\ry=\u001e}t\u0001 \u0018X\u007fc\u0016(\n~kb\u0010\u0017fhw|\u000fx5XAws\u00040\u007fc_!~\u0006ysr\u0005\u0000'\u001bsi/\u000b\u0017\"\bg%zo\u001a\u000b&%&W\u001bX#/$%__ysG"
      };
      g = var4;
      String[] var5 = new String[19];
      var5[1] = "java/lang/Integer";
      var5[5] = "java/lang/Long";
      var5[6] = "java/lang/Boolean";
      var5[7] = "java/lang/Void";
      h = var5;
   }
}
