package me.mioclient;

import java.io.ByteArrayOutputStream;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

public final class MioType0245 {
   private static int protectionSeed = -573345;
   private static final long[] a;
   private static final Integer[] b;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   private MioType0245() {
   }

   public static byte[] m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(byte[] var0, int var1) {
      try {
         ByteArrayOutputStream var2 = new ByteArrayOutputStream();
         short var10000 = 32211;
         Inflater var3 = new Inflater();
         long var10001 = 8131741469067811587L;
         byte[] var7 = var0;
         Inflater var6 = var3;
         var6.setInput(var7);
         byte[] var4 = new byte[(-962928654 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1)];

         while (true) {
            Inflater var8 = var3;
            if (var8.finished()) {
               break;
            }

            byte[] var10 = var4;
            Inflater var9 = var3;
            int var5 = var9.inflate(var10);
            if (var5 == 0) {
               break;
            }

            int var14 = var5;
            byte var13 = 0;
            byte[] var12 = var4;
            ByteArrayOutputStream var11 = var2;
            var11.write(var12, var13, var14);
         }

         Inflater var15 = var3;
         var15.end();
         ByteArrayOutputStream var16 = var2;
         return var16.toByteArray();
      } catch (Exception var17) {
         throw new RuntimeException();
      }
   }

   public static byte[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(byte[] var0, int var1) {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      Deflater var3 = new Deflater(var1);
      byte[] var7 = var0;
      Deflater var6 = var3;
      var6.setInput(var7);
      Deflater var8 = var3;
      var8.finish();
      byte[] var4 = new byte[((int)(b(7328, 7727067706766599674L) - (protectionSeed & 65535)) & 65535) << 16
         | (int)((protectionSeed >>> 16 & 65535) - b(12682, 7041078769222715603L)) & 65535];

      while (true) {
         Deflater var9 = var3;
         if (var9.finished()) {
            Deflater var16 = var3;
            var16.end();
            ByteArrayOutputStream var17 = var2;
            return var17.toByteArray();
         }

         byte[] var11 = var4;
         Deflater var10 = var3;
         int var5 = var10.deflate(var11);
         int var15 = var5;
         byte var14 = 0;
         byte[] var13 = var4;
         ByteArrayOutputStream var12 = var2;
         var12.write(var13, var14, var15);
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 14683) & 32767;
      if (d[var3] == null) {
         d[var3] = c[var3] ^ var1;
      }

      return d[var3];
   }

   private static void a() {
      e[0] = "\u0016E\u001ewW7\bM\u00048\u0003+\f\n!x\u001f.\u001dP\rd";
      e[1] = boolean.class;
      f[1] = "java/lang/Boolean";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "\u0019w";
      e[4] = int.class;
      f[4] = "java/lang/Integer";
      e[5] = "JX";
      e[6] = "BT@DG\u000fG\u001bt\\\u001d\u0003iGDD\u0010)]AFP\u001d5\\GSD\u0004";
      e[7] = "q\u001e";
      e[8] = "\u0004x";
      e[9] = "f=Q\u000b0\u0001h4\u0016\u00037\u001a%5[B\u001c-|\u001d\u001a\n\u0012XD5:U5)d<.\u0000\u0017V=\u001f\u001b\r ?yo\b\u0012l\u0000i+\u00170\u0010+E>\u0019!\u001b!Io\n\f\u001b!S\u001c\u0018\f8=x9+!\u00189N/\u0016^\u0014'Z:\u0014'\u0013Y9?\u00170o7\u007f\b5\n>\b?\rH+\u0015\u000b_a:+\u0018";
      e[10] = long.class;
      f[10] = "java/lang/Long";
      e[11] = "-BA6\u0006T3J[yRH7\rs2NM&WR%";
      e[12] = "KP";
      e[13] = "\u001eX";
      e[14] = "T(1\u001b\t:_' Th4T,$\u000e";
      e[15] = "td\u001e4E2n {*F9\u007f!\u001b)K_g \u00164N0u<\u0011D";
      e[16] = "DuB\u000f<i\u0004a\u0016F^n\u0002lQR^ \u001f|ID.a\u0003kQ?daE}SRcp\u0001n-\u0005.,\bs@\u0002?h\u001b\r\u0014Q0,AkM\\'jx";
      e[17] = "w3M\u001a;L bH\u001c\u0006Y&k\u0015\u0000fZ+\r\r\u0001kG.b\u001f\u001dl7";
      e[18] = "~?\u0006$H))n\u0003\"u)#}~#\r/2\u0001\u000e\"\u000465qO>\u0013.N8Q+Hk(a\\<\u000eR";
      e[19] = "U/$zdO\u0002~!|YX\b\u007fyr%Ye zj=O\u0015af}%4_a k'YXpdxY";
      e[20] = "?\u0019v\\\u0004\f%]\u0013A\u0000\rU\u001e}B[X3GpU\u001da";
      e[21] = "\f!\u00164nP[p\u00132SFZs/l=E\u0001&I50RG\u001f";
      e[22] = "@\u0018\u0019\u0014q\u0011\u0017I\u001c\u0012L\u0004\u0011@A\u000e,jIHNHu\f\u0010EY\u000eL";
      e[23] = "\t}\t@Vt\u00139lQRw\u0007*\u0010]4(\u00042\bKDi\u0018%\u00100\u000ei^3\u0012]\tx\u001a l";
      e[24] = "6J..mOv^zg\u000fKmx0bb~pH(o\u000f\u0006mC%e\u007fGqT=\u001e";
      e[25] = ".-\u001cd_\u0013\u007f'\u0010!g\"T9!\r\u0006\u001b\u007f\"M\u0006ZIn\u0001/\u0018X)I&\u0014'\u0002H-\u0001\u0017.\u0016HI\u0001J<.+a\u001f a\u0018)Y\f\u00197\u001a\u0014R\u007f\u001a`)\u001d^&?&+\nI.-\u0000?\u000bO\u0011A\u0016#\u0015P~\u0012&\u0015\u001e,\u0002\u0017\u000176~x!\u0007'\u001bZ\u0006\u0000e'\u0000p\r0\\X\u001fop\u0012%\u0018O-%pf\u0017M`?\u001da\u0006\tsA";
      e[26] = "\u0018G\u0011\u0019Wc\u0002\u0003t\u0012Xr3\u001f\f\u0014I\u000eC\u001e\u0005\rN~\u0002\u0002\u0012\u001557\u001c\u0017IPSn\u0011\u0000\u000fi";
   }

   static {
      long[] var18 = new long[]{
         5799365200918562033L, 6229158714319027305L, -7121385660227682341L, -4973118612824798993L, 4615767966708247864L, -813261651905348046L
      };
      a = var18;
      Integer[] var19 = new Integer[6];
      b = var19;
      long[] var20 = new long[]{3648257990503650329L, 7727067706766621287L, 7041078769222736343L};
      c = var20;
      Long[] var21 = new Long[3];
      d = var21;
      Object[] var22 = new Object[]{
         "\u0016E\u001ewW7\bM\u00048\u0003+\f\n!x\u001f.\u001dP\rd",
         boolean.class,
         void.class,
         "\u0019w",
         int.class,
         "JX",
         "BT@DG\u000fG\u001bt\\\u001d\u0003iGDD\u0010)]AFP\u001d5\\GSD\u0004",
         "q\u001e",
         "\u0004x",
         "f=Q\u000b0\u0001h4\u0016\u00037\u001a%5[B\u001c-|\u001d\u001a\n\u0012XD5:U5)d<.\u0000\u0017V=\u001f\u001b\r ?yo\b\u0012l\u0000i+\u00170\u0010+E>\u0019!\u001b!Io\n\f\u001b!S\u001c\u0018\f8=x9+!\u00189N/\u0016^\u0014'Z:\u0014'\u0013Y9?\u00170o7\u007f\b5\n>\b?\rH+\u0015\u000b_a:+\u0018",
         long.class,
         "-BA6\u0006T3J[yRH7\rs2NM&WR%",
         "KP",
         "\u001eX",
         "T(1\u001b\t:_' Th4T,$\u000e",
         "td\u001e4E2n {*F9\u007f!\u001b)K_g \u00164N0u<\u0011D",
         "DuB\u000f<i\u0004a\u0016F^n\u0002lQR^ \u001f|ID.a\u0003kQ?daE}SRcp\u0001n-\u0005.,\bs@\u0002?h\u001b\r\u0014Q0,AkM\\'jx",
         "w3M\u001a;L bH\u001c\u0006Y&k\u0015\u0000fZ+\r\r\u0001kG.b\u001f\u001dl7",
         "~?\u0006$H))n\u0003\"u)#}~#\r/2\u0001\u000e\"\u000465qO>\u0013.N8Q+Hk(a\\<\u000eR",
         "U/$zdO\u0002~!|YX\b\u007fyr%Ye zj=O\u0015af}%4_a k'YXpdxY",
         "?\u0019v\\\u0004\f%]\u0013A\u0000\rU\u001e}B[X3GpU\u001da",
         "\f!\u00164nP[p\u00132SFZs/l=E\u0001&I50RG\u001f",
         "@\u0018\u0019\u0014q\u0011\u0017I\u001c\u0012L\u0004\u0011@A\u000e,jIHNHu\f\u0010EY\u000eL",
         "\t}\t@Vt\u00139lQRw\u0007*\u0010]4(\u00042\bKDi\u0018%\u00100\u000ei^3\u0012]\tx\u001a l",
         "6J..mOv^zg\u000fKmx0bb~pH(o\u000f\u0006mC%e\u007fGqT=\u001e",
         ".-\u001cd_\u0013\u007f'\u0010!g\"T9!\r\u0006\u001b\u007f\"M\u0006ZIn\u0001/\u0018X)I&\u0014'\u0002H-\u0001\u0017.\u0016HI\u0001J<.+a\u001f a\u0018)Y\f\u00197\u001a\u0014R\u007f\u001a`)\u001d^&?&+\nI.-\u0000?\u000bO\u0011A\u0016#\u0015P~\u0012&\u0015\u001e,\u0002\u0017\u000176~x!\u0007'\u001bZ\u0006\u0000e'\u0000p\r0\\X\u001fop\u0012%\u0018O-%pf\u0017M`?\u001da\u0006\tsA",
         "\u0018G\u0011\u0019Wc\u0002\u0003t\u0012Xr3\u001f\f\u0014I\u000eC\u001e\u0005\rN~\u0002\u0002\u0012\u001557\u001c\u0017IPSn\u0011\u0000\u000fi"
      };
      e = var22;
      String[] var23 = new String[27];
      var23[1] = "java/lang/Boolean";
      var23[2] = "java/lang/Void";
      var23[4] = "java/lang/Integer";
      var23[10] = "java/lang/Long";
      f = var23;
      long var16 = b(29713, 5925313888637078858L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
