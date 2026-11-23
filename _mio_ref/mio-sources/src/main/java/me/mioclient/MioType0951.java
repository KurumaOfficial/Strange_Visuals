package me.mioclient;

import java.io.DataOutput;
import org.jetbrains.annotations.NotNull;

public class MioType0951 implements DataOutput {
   private int m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW;
   private static int protectionSeed = 374391;
   private static final long[] a;
   private static final Integer[] b;
   private static final long[] c;
   private static final Long[] d;
   private static final Object[] e;
   private static final String[] f;

   public int m$$I9ZwyaYpJ2XgJBoyldYJRJpzY3n9PwYHsbNjsLKaeZy5tq4v9CnXIImHlClIXzg37Pa1FqDs13AI7iEhBI5Y7y9AyuQDAAgrN(int var1) {
      return this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW;
   }

   @Override
   public void write(int var1) {
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW++;
   }

   @Override
   public void write(byte[] var1) {
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW += var1.length;
   }

   @Override
   public void write(byte @NotNull [] var1, int var2, int var3) {
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW += var3;
   }

   @Override
   public void writeBoolean(boolean var1) {
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW++;
   }

   @Override
   public void writeByte(int var1) {
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW++;
   }

   @Override
   public void writeShort(int var1) {
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW = this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW
         + (
            ((-1022209259 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-1022209259 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
               ^ protectionSeed >>> 8
         );
   }

   @Override
   public void writeChar(int var1) {
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW = this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW
         + ((37557 ^ protectionSeed >>> 16 & 65535) << 16 | 59069 - (protectionSeed & 65535) & 65535);
   }

   @Override
   public void writeInt(int var1) {
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW = this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW
         + (
            (187 ^ protectionSeed & 0xFF) << 24
               | (230 ^ protectionSeed >>> 8 & 0xFF) << 16
               | (181 ^ protectionSeed >>> 16 & 0xFF) << 8
               | 150 ^ protectionSeed >>> 24 & 0xFF
         );
   }

   @Override
   public void writeLong(long var1) {
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW = this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW
         + (
            ((-1022258411 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-1022258411 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
               ^ protectionSeed >>> 8
         );
   }

   @Override
   public void writeFloat(float var1) {
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW = this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW
         + (
            ((int)(b(3228, 491970877129816282L) - (protectionSeed & 65535)) & 65535) << 16
               | (int)((protectionSeed >>> 16 & 65535) - b(1420, 127900081355747787L)) & 65535
         );
   }

   @Override
   public void writeDouble(double var1) {
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW = this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW
         + ((37557 ^ protectionSeed >>> 16 & 65535) << 16 | 59075 - (protectionSeed & 65535) & 65535);
   }

   @Override
   public void writeBytes(String var1) {
      String var2 = var1;
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW = this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW
         + var2.length();
   }

   @Override
   public void writeChars(String var1) {
      String var2 = var1;
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW = this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW
         + var2.getBytes().length;
   }

   @Override
   public void writeUTF(@NotNull String var1) {
      String var2 = var1;
      this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW = this.m$$y82LPVtz0JFgMaCOXbSLxnVy322DXiwfKbtoadDrH3RP1YytjJajiqNHnKkslyXHRzFncSs3WPzAdMOdHESvHkkfHTHUfhmoW
         + var2.getBytes().length;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 29767) & 32767;
      if (d[var3] == null) {
         d[var3] = c[var3] ^ var1;
      }

      return d[var3];
   }

   private static void a() {
      e[0] = "\u001e>_\u0018)E\u00151NWT]\u00066G\u001e";
      e[1] = int.class;
      f[1] = "java/lang/Integer";
      e[2] = "\u0018\u0001\u0014$37\u0016\bS,4,[\t\u001em\u001f\u001b\u0002!_%\u0011n:\t\u007fz6\u001f\u001a\u0000k/\u0014`C#^\"#\t\u0007SM=o6\u0017\u0017R\u001f\u0013\u001d;\u0002\\\u000e\u0018\u00177SO#\u0018\u0017- ]#;\u000b\u0006\u0005n\u000e\u001b\u000f0\u0013Sq\u0017\u0011$\u0006Q\b\u0010oG\u0003R\u001fl\u0001\u00014p%=>A1\r\u0004\u0016=!]\u007f\u0004\u001b";
      e[3] = long.class;
      f[3] = "java/lang/Long";
      e[4] = "\u0010S";
      e[5] = "\u0004%I[F?\u000f*X\u0014'1\u0004!\\N";
      e[6] = "gl\u000fAR[\u007fm\u00029\f\r}W\u001cE\u000e\u001b\u0001&W\u0004\u0001\u0006<z\u0013@\r`";
      e[7] = "\t5D.dB\u00114IV1\u0014\t+Z6U\u0002\b.J(i\u0003\u0006 &";
      e[8] = "\u0017\u000e\u00133e\u0011\u0017NZn\u0002-j\u0007sZc\u0014A\u001c\u001fQ?FP?}O=&w\u0018FpgG\u0013?EysGw?\u0018kK$_!r6}&g2K`\u007f\u001blAH7L\u0012`\u0018mqN\u0005w\u0010\u007fWZ\u0004q/\u0013AF\u001an@@qp\u0011\u0012<EVR9@FsPB\u0014d8R2B\u000fN3b\u000b8\u001b\\\u0019A7z\u0006LN\"pe\u0015B\u0001\u001eqk\u001b.";
   }

   static {
      long[] var18 = new long[]{
         4815661357108255431L,
         4545947995492091955L,
         -2129009462067517026L,
         5428749749845933002L,
         -8952125086716921642L,
         -6459981095605043493L,
         -3008045954696071809L,
         126781122984072202L,
         -3853998361894389416L,
         6859151478869921271L,
         -1029402952630590016L,
         1468531865361942995L,
         351272826009012844L,
         -4128409051897977670L,
         5747310175198500438L,
         -4595295079624613181L,
         3156119031337727215L,
         6422684991018328091L,
         808995069135870826L,
         2512002157285122091L,
         -5172776616649686008L,
         -6796751745015062479L,
         -7629173859022551403L,
         -3747162571188629249L,
         -7867274328207742199L,
         -3227843267292436774L,
         7198412366393870950L,
         -5791515513753621827L,
         6084459360631850067L
      };
      a = var18;
      Integer[] var19 = new Integer[29];
      b = var19;
      long[] var20 = new long[]{127900081355711354L, 491970877129760353L, 3794995518704671324L};
      c = var20;
      Long[] var21 = new Long[3];
      d = var21;
      Object[] var22 = new Object[]{
         "\u001e>_\u0018)E\u00151NWT]\u00066G\u001e",
         int.class,
         "\u0018\u0001\u0014$37\u0016\bS,4,[\t\u001em\u001f\u001b\u0002!_%\u0011n:\t\u007fz6\u001f\u001a\u0000k/\u0014`C#^\"#\t\u0007SM=o6\u0017\u0017R\u001f\u0013\u001d;\u0002\\\u000e\u0018\u00177SO#\u0018\u0017- ]#;\u000b\u0006\u0005n\u000e\u001b\u000f0\u0013Sq\u0017\u0011$\u0006Q\b\u0010oG\u0003R\u001fl\u0001\u00014p%=>A1\r\u0004\u0016=!]\u007f\u0004\u001b",
         long.class,
         "\u0010S",
         "\u0004%I[F?\u000f*X\u0014'1\u0004!\\N",
         "gl\u000fAR[\u007fm\u00029\f\r}W\u001cE\u000e\u001b\u0001&W\u0004\u0001\u0006<z\u0013@\r`",
         "\t5D.dB\u00114IV1\u0014\t+Z6U\u0002\b.J(i\u0003\u0006 &",
         "\u0017\u000e\u00133e\u0011\u0017NZn\u0002-j\u0007sZc\u0014A\u001c\u001fQ?FP?}O=&w\u0018FpgG\u0013?EysGw?\u0018kK$_!r6}&g2K`\u007f\u001blAH7L\u0012`\u0018mqN\u0005w\u0010\u007fWZ\u0004q/\u0013AF\u001an@@qp\u0011\u0012<EVR9@FsPB\u0014d8R2B\u000fN3b\u000b8\u001b\\\u0019A7z\u0006LN\"pe\u0015B\u0001\u001eqk\u001b."
      };
      e = var22;
      String[] var23 = new String[9];
      var23[1] = "java/lang/Integer";
      var23[3] = "java/lang/Long";
      f = var23;
      long var16 = b(30280, 8321550748262728205L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }
}
