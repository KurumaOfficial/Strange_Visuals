package me.mioclient;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3i;

public record MioType1320(int a, int b) {
   private static final int m$$WO9uBU1Szs1GWNYLFDUv5tSlkV8nj1jJ2JhwGRhkBCsUBJQMjqj11g3aeEZnX9VR9EbXOMLt13XC8MlJczFoOdFKZKiGtfKNB = 9;
   private static int protectionSeed = -1392873198;
   private static final long[] recordAuxiliary_a;
   private static final Integer[] recordAuxiliary_b;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   public static MioType1320 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(ChunkPos var0) {
      ChunkPos var1 = var0;
      int var10002 = var1.getStartX() >> 9;
      ChunkPos var2 = var0;
      return new MioType1320(var10002, var2.getStartZ() >> 9);
   }

   public static MioType1320 m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(BlockPos var0, int var1) {
      BlockPos var2 = var0;
      int var10002 = ((Vec3i)var2).getX();
      int var3 = 1248671478;
      int var10003 = (Integer.reverseBytes(var3) ^ var1 - 37) + 43 << 16;
      int var4 = 1248671478;
      int var5 = (var10003 | (Integer.reverseBytes(var4) ^ var1 - 37) + 43 >>> 16) ^ -1392873157;
      var10002 >>= Integer.reverse(var5) - 37;
      BlockPos var6 = var0;
      return new MioType1320(var10002, ((Vec3i)var6).getZ() >> ((-663832603 ^ var1 >>> 4) - 1276525492 ^ protectionSeed & var1));
   }

   public MioType1320 m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(int var1, int var2, int var3) {
      int var5 = ((-2102170066 + var3 >>> 15 | -2102170066 + var3 << 17) ^ var3 >>> 4) - protectionSeed;
      MioType1320 var4 = this;
      int var10002 = var4.m$$dAlnhXT55odw0mvc0guU7iJ3tKJuvtquNLU98v5n5y3KLmh0u6vwgFltuCjLkosQpneFwFvYLjKNEiMDitL25inD0cHWREeYq(var5) + var1;
      int var7 = ((-681319500 - (protectionSeed ^ var3) ^ var3 + 31) >>> 13 | (-681319500 - (protectionSeed ^ var3) ^ var3 + 31) << 19) ^ -1392873181;
      MioType1320 var6 = this;
      return new MioType1320(var10002, var6.m$$cJGzupsli6riFIbQAf7N9LEhFfE62pTnANBF9OiY77s3Z4ocQz1hygDtgFD8JW2GZWXF4LbXbcvg4CxGtXDgAGnKvatHNT5g8(var7) + var2);
   }

   @Override
   public int hashCode() {
      long var1 = 17L;
      var1 = 527L + this.a;
      var1 = 31L * var1 + this.b;
      return (int)var1;
   }

   public int m$$dAlnhXT55odw0mvc0guU7iJ3tKJuvtquNLU98v5n5y3KLmh0u6vwgFltuCjLkosQpneFwFvYLjKNEiMDitL25inD0cHWREeYq(int var1) {
      return this.a;
   }

   public int m$$cJGzupsli6riFIbQAf7N9LEhFfE62pTnANBF9OiY77s3Z4ocQz1hygDtgFD8JW2GZWXF4LbXbcvg4CxGtXDgAGnKvatHNT5g8(int var1) {
      return this.b;
   }

   static {
      long[] var0 = new long[]{
         1039860970894257788L,
         -2150011312939468257L,
         -6059892499200801728L,
         6348007445580908494L,
         -1960436456192924100L,
         -2949288530469478600L,
         5095035693721270554L,
         -6067301137060522546L,
         -9094931388683413674L,
         -5324788443538445863L,
         6884370579185138927L,
         -6924254595575417273L,
         3209771389240239152L,
         -736106004101084199L,
         -4132469579719659025L,
         -1744926628016899460L,
         -3817708996212290354L,
         7994779384591754505L,
         -2609999429769970045L,
         8747745097602908171L,
         3503228361492302060L,
         -2610586646088277826L,
         -8607279173900199850L,
         4398251214466002716L,
         166870276499530617L,
         -8460898873260408472L,
         8071790478775094294L,
         -7988418397777870926L,
         -6359800780902276674L,
         -4158058930507606465L
      };
      recordAuxiliary_a = var0;
      Integer[] var1 = new Integer[30];
      recordAuxiliary_b = var1;
      long[] var2 = new long[]{4236918564462832856L, 8515721741597067371L, 5140624866945816246L, 1480293039415904606L};
      c = var2;
      Long[] var3 = new Long[4];
      d = var3;
      Object[] var4 = new Object[]{
         "\u001aF*6@\u0006\u001aF=jL\t\u0000\r=tL\u001c\u0007|o!\u001f\\",
         int.class,
         "+\"wz`.%+0rg5h*}3e\u0005\u001f2\u000eM;w\u0010/8pl\t!\u001di@\\ \t,\u0017D00v\t.\u007f}r\u0007p?B<yu\u0012=^:tw/\u0001GL.\u0000\bms;\r\u0014\n1uJy\u00100<_pv\u001c\n\u000bN_\u0006r,1Z;%\f#.ql\u0010p\u0006\u001agLt\u0017=\u001e|:",
         "R.O>\u0014\u001dR.Xb\u0018\u0012HeX|\u0018\u0007O\u0014\t#JL",
         "\u001ad%\f}I\u0011k4C\u001aK\u0004`4\b!",
         "\u0018[\u001bhq\u001a\u0016R\\`v\u0001[S\u0011!]6\u0002{PiSC:Sp6t2\u001aZdcVMCyQna$\u0007\tBq-\u001b\u0017M]SQ0;XSBZ:7\t@oZ:-zRoy&\u0006_aBY\"0I\\=U<$\\^DRBGY]S.,\u0001n\u007fi\u007f\u0013Ak\u0002HT\u0010!\u0007pHY",
         long.class,
         "\u0019hTb?\u0003\u0012gE-^\r\u0019lAw",
         ":\f:xT/z[h~mwm\u001c4d\u0001E9Xn=U\u00129]0i\nqf\u0004igm",
         "\nx3=\u0014\u0019Rqz;d\u0007\u001cl)\u0016+\u0010M890\u0005\\J!\f\u0015\u000e;y.}\u0012U&} \f:)\\\n8\u001e2-$z\u000es\u0013\u00053\u000f\u007f9o6^W+\u001b&]\u0002A/\u000e(\u000b,|p\u0000\u000b^-b\u001f\u0012\u001aX&Z\u0010(?\u001a\r\f\u000b2\u001b\u00182|/\u000b\u001b\u0002!N)>\u0014\">\r/rT]_T*%7\u0002\u0006\r$BmY\u0006Z'!2\u0000_T@",
         "),\u0019\u0013/ms:\u0004\u0003\u0016u~ \u0015\u0015mb\u0013gE\u000b|hp8\u001cRr\u000f*c\u001c\u0005qlu:E\u000b\u0016",
         ";\u0015.mR^vW\"WSSzJ;;a\u000e=\u0010lW\u000f\u0003b@;4PZ;N\\",
         "\u0013Zl&f\u0004S\r> _\\DJb:3n\u0010\u000e8cd9\u0010\u000bf78ZOR?9_",
         "m~\u001dAQ= <\u0011{P0,!\b\u0017bmk{Q{\f`4+\b\u0018S9m%o",
         ".6ECH9v?\fE8'8\"Xc\\$t^h\u0017\u0005%xq\fOF),aIw\u0007#V5Hiz?jrMW~\u0006I?\u0004T\u0005$)\u007f\u000fi|'t6I\u0014F={@PVE\tvJWMC\u001blhYdG\fj_pH{\u0004YoqfY>P4\tK^\u000e,etub\u000fy_M*\u0001\u007fpdSI^&)j4\u0013\u0005&~iWL\\\u007fp\u000e",
         "HM\u0014qn!\r\u0016\u001avV\u00120\u000f'M7+\u001b\u0014KFky\n7)Xi\u0019-\u0010\u0012g3xI7\u0011n'x-7L|\u001f\u001b\u0005)&!)\u0019=:\u001fw+$6I\u001c \u0018-:\u00109f\u001a:-\u0018+@\u000e;+'GV\u0012%4H\u0014f$.H4\u0011A\u0006\u0006\u001aN'G\u0016+>0\u0006%\u00160\u0014;6\u001cj\"D\u000e\u0004'6}\u001e\u0016v%k$\u001e\u0010\u0015z2}\u0010w",
         "h\u001ct?#{2\ni/\u001ac?\u0010x9at\u0018\u001fi.a\u0019kSq)}z4\n('\u001a o\n\u007f$y\u007f6SqC"
      };
      e = var4;
      String[] var5 = new String[17];
      var5[1] = "java/lang/Integer";
      var5[6] = "java/lang/Long";
      f = var5;
   }
}
