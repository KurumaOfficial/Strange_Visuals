package me.mioclient;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.util.function.Consumer;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.util.crash.CrashException;

public abstract class MioType0866 extends MioType0105 {
   private static ShaderModule m$$E2rctACawYMlYIl8tIPt8MIzvI2K9bctowceQAdLD22Uiyri0rP3MJ2AKfxjTgT2q9FM8VfQ5qyarLY7VKBEwnHhJAt3lOhdj;
   private static final Framebuffer m$$B4gQLoeWGRVqolad2fwRnUjUOvWH2qpdDJWPGTL0fn6A5rybW4p5cu4Jj69AlI3dojkzJ4ieh5Qbk5gynJsoiPoTGt94LL2pA = MioType0751.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(
      "mio_pre_pass"
   );
   protected static final MioType0866.MioType0867 m$$BOFmfnLllDpz6IinXdfmBY0F4aSCfeKFjlWQDzaQUFuyHhk1rYFLajpTsvM6RTLxj0zHhm00n4VFfSFL0cgrTqoR1adAylXif = new MioType0866.MioType0867(
      "multi/coverage.frag",
      "u_Coverage",
      var0 -> {
         MioType0042 var1 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$EUTlAhKFHD5MTZdKeLSJT03etI9swKPNcTnEgeOU5hKSEdweFWZeTvDJMotuqiW6kYFDHK3drDXStBBkbGKCzEVYC3584eG0g;
         Integer var2 = (Integer)var1.getValue();
         int var4 = var2;
         Std140Builder var3 = var0;
         Std140Builder var10000 = var3.putInt(var4);
         MioType0042 var5 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$Hbv6P76xNVo2Leg1IILSTVjffJbaCuz9h3ImbpZH2CNkXpwqoQnVhkDjvQDz72fVznSewSqNiE0II2jmcod7APtAArOOQ3CrZ;
         Integer var6 = (Integer)var5.getValue();
         int var8 = var6;
         Std140Builder var7 = var10000;
         var7.putInt(var8);
      }
   );
   protected static final MioType0866.MioType0867 m$$2klBnswC4JOBLQzVQaFjgnnqqar5P93lfNCuV0i4kq06LXWCYHny0P6LKimMzsow0PjHrCr66FsBwrx6vBGbfVkDGjhSTVa3k = new MioType0866.MioType0867(
      "multi/distance.frag",
      "u_Distance",
      var0 -> {
         MioType0042 var1 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$EUTlAhKFHD5MTZdKeLSJT03etI9swKPNcTnEgeOU5hKSEdweFWZeTvDJMotuqiW6kYFDHK3drDXStBBkbGKCzEVYC3584eG0g;
         Integer var2 = (Integer)var1.getValue();
         int var4 = var2;
         Std140Builder var3 = var0;
         var3.putInt(var4);
      }
   );
   private final MioType0866.MioType0867 m$$Btco9ZBHWGnBOrQfFa11jtrIKitWuLBmwps86IRtYWiCEwFgPsSFAhrQWzgTNISb8cxuHoRDTV337ni8q9oANq9UZHWfsjizz;
   private static int protectionSeed = 1485831443;
   private static final String[] d;
   private static final String[] e;
   private static final long[] n;
   private static final Integer[] o;
   private static final Object[] B;
   private static final String[] C;

   public MioType0866(String var1, String var2, MioType0866.MioType0867 var3) {
      super(var1, var2);
      this.m$$Btco9ZBHWGnBOrQfFa11jtrIKitWuLBmwps86IRtYWiCEwFgPsSFAhrQWzgTNISb8cxuHoRDTV337ni8q9oANq9UZHWfsjizz = var3;
   }

   @Override
   protected String[] m$$09uXVqicIXJSrVQ43iyKJWYJY7FmnzcEoo5ssftkagNYSiyVT2lgdRcWS5wd49QZyisQ2FXEjeF4LpqQEiQSr9bYoTXKYL2UD() {
      return this.m$$Btco9ZBHWGnBOrQfFa11jtrIKitWuLBmwps86IRtYWiCEwFgPsSFAhrQWzgTNISb8cxuHoRDTV337ni8q9oANq9UZHWfsjizz == null
         ? new String[]{recoveredText$0(), recoveredText$1()}
         : new String[]{
            recoveredText$0(),
            recoveredText$1(),
            this.m$$Btco9ZBHWGnBOrQfFa11jtrIKitWuLBmwps86IRtYWiCEwFgPsSFAhrQWzgTNISb8cxuHoRDTV337ni8q9oANq9UZHWfsjizz.m$$VzREHOCbk19dMrkPCTaK6hYqaNLZrj2SPZXoV2pzXL2vkF0B75uOQFcoCNcNAuPD9tibGKc8CZi7Lw5QKEoCzhFhm30F3p05l
         };
   }

   @Override
   protected void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Framebuffer var1) {
      ShaderModule var10000 = (ShaderModule)NativeBridge.module(ShaderModule.class);
      int var3 = -237433625;
      ShaderModule var2 = var10000;
      if (!var2.m$$ARDdcpB3Su0vIOTx4kD1zlh5Bw2MTRJRNHtq0R3YuK7M4y3loQ8lLJDtQUROd7TtMXy5H8eRPuEMZlvgjY4XrR20fx3Zb6BT6(var3)) {
         MioType0042 var4 = ((ShaderModule)NativeBridge.module(ShaderModule.class)).m$$EUTlAhKFHD5MTZdKeLSJT03etI9swKPNcTnEgeOU5hKSEdweFWZeTvDJMotuqiW6kYFDHK3drDXStBBkbGKCzEVYC3584eG0g;
         Integer var5 = (Integer)var4.getValue();
         if (var5 > 0 && this.m$$Btco9ZBHWGnBOrQfFa11jtrIKitWuLBmwps86IRtYWiCEwFgPsSFAhrQWzgTNISb8cxuHoRDTV337ni8q9oANq9UZHWfsjizz != null) {
            Framebuffer var7 = m$$RTI12Q8mL4a8LokXGSu6YX5fraBiEkfLgBMuWHVUQwFt2OouLqgApeozn6mvW57S0qI3jfkQUu2GmOqRu4LEL1k1ubukqNzud;
            MioType0866.MioType0867 var6 = this.m$$Btco9ZBHWGnBOrQfFa11jtrIKitWuLBmwps86IRtYWiCEwFgPsSFAhrQWzgTNISb8cxuHoRDTV337ni8q9oANq9UZHWfsjizz;
            var6.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var7);
         }
      }

      super.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var1);
   }

   @Override
   public void m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw() {
      super.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw();
      if (this.m$$Btco9ZBHWGnBOrQfFa11jtrIKitWuLBmwps86IRtYWiCEwFgPsSFAhrQWzgTNISb8cxuHoRDTV337ni8q9oANq9UZHWfsjizz != null) {
         Framebuffer var3 = m$$B4gQLoeWGRVqolad2fwRnUjUOvWH2qpdDJWPGTL0fn6A5rybW4p5cu4Jj69AlI3dojkzJ4ieh5Qbk5gynJsoiPoTGt94LL2pA;
         String var2 = this.m$$Btco9ZBHWGnBOrQfFa11jtrIKitWuLBmwps86IRtYWiCEwFgPsSFAhrQWzgTNISb8cxuHoRDTV337ni8q9oANq9UZHWfsjizz.m$$VzREHOCbk19dMrkPCTaK6hYqaNLZrj2SPZXoV2pzXL2vkF0B75uOQFcoCNcNAuPD9tibGKc8CZi7Lw5QKEoCzhFhm30F3p05l;
         MioType0476 var1 = this.m$$I7M6u5339GmCqA8x3j93kNCJa8SJRqc7O3DCPreVbH99tWqegIu20BfZr3rUEJl6xb3sYmZrm3hZIQO57XaaRdH96NagakeV7;
         var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var3);
      }
   }

   private static CrashException c(CrashException var0) {
      return var0;
   }

   private static void e() {
      B[0] = "0\u000ee.|\u0016>\u0007\"&{\rs\u0006ogR22;\u0012\u0013}M\r%\u0001w~\r2\u001d\u007f(L \f#|\u0017#64\u0004:%BN\u001f:/.`+\u0013\u0000}\u0010R5\b_x\u0005c\u0012-8&'P +\u0001\fso\u00159\b\u0007\u000f\" \u0015\u001e\u000f&G1<\u001f>3gJ5>rvD8i#\u0006w}2\f\u001c#\fS";
      B[1] = "bj=xb\u001fie,7\u001f\u0007zb%~";
      B[2] = "3AE\u000ePa3ARR\\n)\nRL\\{.{\u0003\u0017\u000b";
      B[3] = void.class;
      C[3] = "java/lang/Void";
      B[4] = "|~+x>vwq:7Ytbz:|b";
      B[5] = int.class;
      C[5] = "java/lang/Integer";
      B[6] = "H\u00059v\u0006(F\f~~\u00013\u000b\r3?_\u0010k:cA\\&`\n.l\\~\u0017R\u007fp#=O\u0010CU9(\u0016%_\\'7W\u0007dU\u001c.\\-[x\u0006\n\u007f\u0010|n5)\u001d\b'h[/a\f%J\u000e\u0012Q4Q/.,j\u0003sk)u\u007f3O^7\u0017l8.]&\fjX!|\u001e?H\u000fpR\u000b";
      B[7] = "&g\u0001PMW-h\u0010\u001f,Y&c\u0014E";
      B[8] = "\u0015YC\u001bh\f\u001cW@R+\u0001\u001aWTP6\u0007XT[Sc\u0006\u0004E\u0000fq\u0007G\u0002\u001ewp\n\u001aRKG";
      B[9] = "\u0012 }om3\u001c):gj(Q(w&}hJ\u000e\u0016Uu\u001a&?6Cl\u0014-\u0017bjI:Hv\u0007MM%%\u0003ccS(/|\u0019@R,5=\u0003m3\u001eG2\u0019[T\u001f=\b;F\\2\u0010\b$wA$J\u0016\u0018NEkN\u000f\u00030]\u001d2\u0000!jtn7&ecK\u001b\u001eq\u0002QW5J \u001cDf";
      B[10] = "\nh+\u0016l0\u0004al\u001ek+I`!_s/\tnhJc\u0015\u0006E]\u0018u7\u0011hH\u0012R\u001c\u0013hA7p\u001d7{`,j\u001c*tD\nB)0ti!Ah\u0003]cJ3g>NN\u001eT\u000b\u0014Lv\u000fC&\ryp\bP%\bJ_\u000f}\u00191[LKN\u0012\u0015yW)@8\u000eIG\tBi/{<*|";
      B[11] = boolean.class;
      C[11] = "java/lang/Boolean";
      B[12] = "\u001f\u0013,k'|\u0011\u001akc g\\\u001b&\"\u000bP\u00053gj\u0005%=\u001bG5\"T\u001d\u0012S`\u0000+D1fm7B\u0000Aur{}\u0010\u0005jP\u0007V<\u0010dA\f\\0Awl\f\\*2el/@\u0001\u0017VA\u000fD7\u0001k>\u0003Z#\u0014iG\u0004$@\u0011jPxJ\u0006&Hj)uF#5K\u0002v&OGK\u000f";
      B[13] = long.class;
      C[13] = "java/lang/Long";
      B[14] = "A\u0017BNm\u001aCY\u0011I\u0011\u0012\u001cU,\u001eu\u000e\u0017)I\bjK\u0000I\u000b\u0013\u007f\u0002z";
      B[15] = "\u0013/DW\n\u0016\u0015#E-\u0002P_9NJ\u001b0+\u0006Mo?\u0006.\u0005a\u0017Z%)<Vs\u0016%\u001f<~r\b\u0016\u001f\u001f}S[\u00109\"vg7\u0007\u0013xnU\f\u0013=,[Q\u0019>\u0013&F\u0010\u001d:\u000f~\u0004P]\u0000+y`U*\u0004\bypi\u001c\u0016\u000f&RC-8\u001a\u001e\u0005h6AL.D@\t\r>\u0011?T\u0002\r\u000f'C\u0010]\u0001szFBV\u0018O\u007fPF]|I.GT\\G\u0003-T\u001dg";
      B[16] = "Tn\u0017\u0003-\u0013\t>H\u0001L\u0015F.(\u0012\u0014\u0019'L8#s\u0014\u0004f\"\u0019\u000e\u001d\u0006{I\u001c\t6,^\b\u0004\u000e\u001e/a\u001b#)M\u000fA\u001e[sO.D4]\u0016A%3=;\u001667?\b\u000f\u0015I)_\u0007\r\u0000L0~:=\u0000\u0001\nZ\u0006\"u\u001a0]A)\u000f\u000b!dF\u001d%\u0000\na\u0013\u0010+9,`\u0002bu\t\u00053\u001c^p\u001f\u00018xX!\b\u00139C\u0012\"\u001bZ\u0002";
      B[17] = "=O\t~GDg\u0007\u0010>{[.[#\u001f7Ri\u000f ~ C:\t+\u0002'N>\u0014&|\tZbJ :A{^-(\u001f=~~\u000eR\u001f@o\u007f4U\u0000GO9\u0013\r\u001cKZF5&9\"cX0\u0006z'BG'\u001bx;\u000eo-286{P\u0013\u0014*\u0019o>'\u0010\u001fA\u0006l\u0007Q\u0017\u0011\u0000H+TE@AyO\u0010%\u0002Zl\u0006jz\u0007[3\u001b\u001b=\u0012Riw";
      B[18] = "?RfNX+y\\x\u0005?;n\u0011A\u0016[)nm#\r\u00066;Q|DU*\u0003";
      B[19] = "}J&s\\K(\u001b$l?T>\u000b\u001clC,x\b&2EL:\u00133{?\u0012~\f$iXG/\u000e;\n";
      B[20] = "F\u0013\u00143@\u001cL\u0002\u00168 #2\u001a7RA\u001a\u0019\u0001[Y\u001dH\b\"9G\u001f(/\u0005\u0002xEIK\"\u0001qQI/\"\\ci*\u0007<6>_(?/\u000fh]\u00154\\\f?n\u001c8\u0005)yl\u000b/\r;_x\n)2WId\u00146]\u0004yR\u001fJ!\u0001^p7\u0018[7X`\u001a<%\u0016:`\u0001\u0016.&\u0003\u0011\u0017\u001b\u000eZfI\b\u001c_f8_\nN\u0018\u0006zD\u001f\u0007b";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "u_Texture";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "u_Overlay";
   }

   static {
      String[] var21 = new String[]{
         "p\u0080\u00a1\u000b\u00c6\u00a7\u00c3\u0097\u00c1'5\u00da",
         "\u00a4j\u0000\u008f\u00c3;\u00dd:#",
         "\u00ae\u0005Ab\u00eb\u0086\u00d8\u008d\u0083",
         "t<\"(\u00cc\u00d0\u00b9\u00b9\u00ac\u0007\u00e9t\u0013HC\u00a6\u00f1\u001fe",
         "[|\u00f4R!zX\u00db%\u00bd",
         "wSa\u00bb\u008a\u00caS\u00d1\u00d4",
         "f\u0097C#\u00ce\u00d9\u00db\u00b3\u00c5",
         "\u00c5\u00a1 \u00efY\u001a\u00e1\u00ebgU",
         "Y\u001d\u0087\fxT(/|\u0002E\u00e8\u00f35\u00db\t\u00e2\u00ea\u0007"
      };
      d = var21;
      String[] var22 = new String[9];
      e = var22;
      long[] var23 = new long[]{
         6526340441347991450L,
         7008498428472272352L,
         -7480729813152192363L,
         -4610414446523697041L,
         7256345220287851536L,
         7191255489225485928L,
         561074155092881439L,
         -8192267810885750933L,
         1859062788386418447L,
         -4007911175924299680L,
         4540016793739111052L,
         2375654798864007811L,
         -247355243828336156L,
         -7837787006572593596L,
         -497822558412969729L,
         -566005815021437781L,
         1157159560285812584L,
         2631797584402836111L,
         1175064220429143579L,
         5338627759127999419L,
         -6296160308510141128L,
         -3004990252276489828L,
         -2277581464744049387L,
         -8827073154635549233L,
         1037390496301121835L,
         5034032179498841308L
      };
      n = var23;
      Integer[] var24 = new Integer[26];
      o = var24;
      Object[] var25 = new Object[]{
         "0\u000ee.|\u0016>\u0007\"&{\rs\u0006ogR22;\u0012\u0013}M\r%\u0001w~\r2\u001d\u007f(L \f#|\u0017#64\u0004:%BN\u001f:/.`+\u0013\u0000}\u0010R5\b_x\u0005c\u0012-8&'P +\u0001\fso\u00159\b\u0007\u000f\" \u0015\u001e\u000f&G1<\u001f>3gJ5>rvD8i#\u0006w}2\f\u001c#\fS",
         "bj=xb\u001fie,7\u001f\u0007zb%~",
         "3AE\u000ePa3ARR\\n)\nRL\\{.{\u0003\u0017\u000b",
         void.class,
         "|~+x>vwq:7Ytbz:|b",
         int.class,
         "H\u00059v\u0006(F\f~~\u00013\u000b\r3?_\u0010k:cA\\&`\n.l\\~\u0017R\u007fp#=O\u0010CU9(\u0016%_\\'7W\u0007dU\u001c.\\-[x\u0006\n\u007f\u0010|n5)\u001d\b'h[/a\f%J\u000e\u0012Q4Q/.,j\u0003sk)u\u007f3O^7\u0017l8.]&\fjX!|\u001e?H\u000fpR\u000b",
         "&g\u0001PMW-h\u0010\u001f,Y&c\u0014E",
         "\u0015YC\u001bh\f\u001cW@R+\u0001\u001aWTP6\u0007XT[Sc\u0006\u0004E\u0000fq\u0007G\u0002\u001ewp\n\u001aRKG",
         "\u0012 }om3\u001c):gj(Q(w&}hJ\u000e\u0016Uu\u001a&?6Cl\u0014-\u0017bjI:Hv\u0007MM%%\u0003ccS(/|\u0019@R,5=\u0003m3\u001eG2\u0019[T\u001f=\b;F\\2\u0010\b$wA$J\u0016\u0018NEkN\u000f\u00030]\u001d2\u0000!jtn7&ecK\u001b\u001eq\u0002QW5J \u001cDf",
         "\nh+\u0016l0\u0004al\u001ek+I`!_s/\tnhJc\u0015\u0006E]\u0018u7\u0011hH\u0012R\u001c\u0013hA7p\u001d7{`,j\u001c*tD\nB)0ti!Ah\u0003]cJ3g>NN\u001eT\u000b\u0014Lv\u000fC&\ryp\bP%\bJ_\u000f}\u00191[LKN\u0012\u0015yW)@8\u000eIG\tBi/{<*|",
         boolean.class,
         "\u001f\u0013,k'|\u0011\u001akc g\\\u001b&\"\u000bP\u00053gj\u0005%=\u001bG5\"T\u001d\u0012S`\u0000+D1fm7B\u0000Aur{}\u0010\u0005jP\u0007V<\u0010dA\f\\0Awl\f\\*2el/@\u0001\u0017VA\u000fD7\u0001k>\u0003Z#\u0014iG\u0004$@\u0011jPxJ\u0006&Hj)uF#5K\u0002v&OGK\u000f",
         long.class,
         "A\u0017BNm\u001aCY\u0011I\u0011\u0012\u001cU,\u001eu\u000e\u0017)I\bjK\u0000I\u000b\u0013\u007f\u0002z",
         "\u0013/DW\n\u0016\u0015#E-\u0002P_9NJ\u001b0+\u0006Mo?\u0006.\u0005a\u0017Z%)<Vs\u0016%\u001f<~r\b\u0016\u001f\u001f}S[\u00109\"vg7\u0007\u0013xnU\f\u0013=,[Q\u0019>\u0013&F\u0010\u001d:\u000f~\u0004P]\u0000+y`U*\u0004\bypi\u001c\u0016\u000f&RC-8\u001a\u001e\u0005h6AL.D@\t\r>\u0011?T\u0002\r\u000f'C\u0010]\u0001szFBV\u0018O\u007fPF]|I.GT\\G\u0003-T\u001dg",
         "Tn\u0017\u0003-\u0013\t>H\u0001L\u0015F.(\u0012\u0014\u0019'L8#s\u0014\u0004f\"\u0019\u000e\u001d\u0006{I\u001c\t6,^\b\u0004\u000e\u001e/a\u001b#)M\u000fA\u001e[sO.D4]\u0016A%3=;\u001667?\b\u000f\u0015I)_\u0007\r\u0000L0~:=\u0000\u0001\nZ\u0006\"u\u001a0]A)\u000f\u000b!dF\u001d%\u0000\na\u0013\u0010+9,`\u0002bu\t\u00053\u001c^p\u001f\u00018xX!\b\u00139C\u0012\"\u001bZ\u0002",
         "=O\t~GDg\u0007\u0010>{[.[#\u001f7Ri\u000f ~ C:\t+\u0002'N>\u0014&|\tZbJ :A{^-(\u001f=~~\u000eR\u001f@o\u007f4U\u0000GO9\u0013\r\u001cKZF5&9\"cX0\u0006z'BG'\u001bx;\u000eo-286{P\u0013\u0014*\u0019o>'\u0010\u001fA\u0006l\u0007Q\u0017\u0011\u0000H+TE@AyO\u0010%\u0002Zl\u0006jz\u0007[3\u001b\u001b=\u0012Riw",
         "?RfNX+y\\x\u0005?;n\u0011A\u0016[)nm#\r\u00066;Q|DU*\u0003",
         "}J&s\\K(\u001b$l?T>\u000b\u001clC,x\b&2EL:\u00133{?\u0012~\f$iXG/\u000e;\n",
         "F\u0013\u00143@\u001cL\u0002\u00168 #2\u001a7RA\u001a\u0019\u0001[Y\u001dH\b\"9G\u001f(/\u0005\u0002xEIK\"\u0001qQI/\"\\ci*\u0007<6>_(?/\u000fh]\u00154\\\f?n\u001c8\u0005)yl\u000b/\r;_x\n)2WId\u00146]\u0004yR\u001fJ!\u0001^p7\u0018[7X`\u001a<%\u0016:`\u0001\u0016.&\u0003\u0011\u0017\u001b\u000eZfI\b\u001c_f8_\nN\u0018\u0006zD\u001f\u0007b"
      };
      B = var25;
      String[] var26 = new String[21];
      var26[3] = "java/lang/Void";
      var26[5] = "java/lang/Integer";
      var26[11] = "java/lang/Boolean";
      var26[13] = "java/lang/Long";
      C = var26;
   }

   protected static class MioType0867 extends MioType1726 {
      private final String m$$VzREHOCbk19dMrkPCTaK6hYqaNLZrj2SPZXoV2pzXL2vkF0B75uOQFcoCNcNAuPD9tibGKc8CZi7Lw5QKEoCzhFhm30F3p05l;
      private final Consumer<Std140Builder> m$$IYBNO9VYPB1w4ZHMFIblMwlr7rGFJBSIPmgosI6NzGpRqhm39qyVbmlo0RFS6QGIw0yxLA8gKmewILw7KlHwFZJbKHSjuy7rV;

      private MioType0867(String var1, String var2, Consumer<Std140Builder> var3) {
         super(
            MioType0600.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               recoveredText$0(), var1, null, recoveredText$1()
            ),
            MioType0866.m$$B4gQLoeWGRVqolad2fwRnUjUOvWH2qpdDJWPGTL0fn6A5rybW4p5cu4Jj69AlI3dojkzJ4ieh5Qbk5gynJsoiPoTGt94LL2pA
         );
         this.m$$VzREHOCbk19dMrkPCTaK6hYqaNLZrj2SPZXoV2pzXL2vkF0B75uOQFcoCNcNAuPD9tibGKc8CZi7Lw5QKEoCzhFhm30F3p05l = var2;
         this.m$$IYBNO9VYPB1w4ZHMFIblMwlr7rGFJBSIPmgosI6NzGpRqhm39qyVbmlo0RFS6QGIw0yxLA8gKmewILw7KlHwFZJbKHSjuy7rV = var3;
      }

      @Override
      public void m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw() {
         super.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw();
         int var3 = 1193765516;
         Consumer var2 = this.m$$IYBNO9VYPB1w4ZHMFIblMwlr7rGFJBSIPmgosI6NzGpRqhm39qyVbmlo0RFS6QGIw0yxLA8gKmewILw7KlHwFZJbKHSjuy7rV;
         MioType0476 var1 = this.m$$wGcCXivZ1GImnSsrlfFjSNiRCZHcmgx8WE82BbCu5S0Le5KPPu8dS258DTUN5S200oDdXUCH9XuklfwmMRJ3IMB0ehtHWHkK6;
         var1.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var2, var3);
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "base.vert";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return "u_Texture";
      }
   }
}
