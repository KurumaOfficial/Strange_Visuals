package me.mioclient;

public record MioType1516(int a, int b) {
   private static int protectionSeed = 484486;
   private static final long[] recordAuxiliary_a;
   private static final Long[] recordAuxiliary_b;
   private static final Object[] c;
   private static final String[] d;

   public double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1516 var1) {
      double var10000 = this.a - var1.a;
      long var2 = a(28625, 6218348040295078997L);
      double var6 = Double.longBitsToDouble(var2);
      double var4 = var10000;
      var10000 = Math.pow(var4, var6);
      double var10001 = this.b - var1.b;
      long var8 = a(20120, 8278631791029091613L);
      double var12 = Double.longBitsToDouble(var8);
      double var10 = var10001;
      return var10000 + Math.pow(var10, var12);
   }

   public double m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1516 var1) {
      MioType1516 var3 = var1;
      MioType1516 var2 = this;
      double var4 = var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
      return Math.sqrt(var4);
   }

   public MioType1516 m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1516 var1) {
      return new MioType1516(this.a + var1.a, this.b + var1.b);
   }

   public int m$$toUJdJgnDW8v8sRPpCqM8GloTcCbqikr7fAT5gUCwr7l4o8PIc1bXtjwTgvvB2aLelHbs0t1TbFynzp7ftPWuQC8YiVuT1cDY(int var1) {
      return this.a;
   }

   public int m$$uL4sbhUoP6v5C4eXE3NGHZN85Cm8jBMAp57TFOTB5vamNnqGGoBavSkPkuQgvo8XR7D5MKfGhJvurrxiZWhyJSrMtkc0Y1fiq(int var1) {
      return this.b;
   }

   private static long a(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 13188) & 32767;
      if (recordAuxiliary_b[var3] == null) {
         recordAuxiliary_b[var3] = recordAuxiliary_a[var3] ^ var1;
      }

      return recordAuxiliary_b[var3];
   }

   private static void recordAuxiliaryMethod_a() {
      c[0] = " 6]'&:+9LhE7>?";
      c[1] = double.class;
      d[1] = "java/lang/Double";
      c[2] = "n\u001dM\u001a\nF`\u0014\n\u0012\r]-\u0015GS\u0010\u001aA\u0017\u000eC\u000fGGJ \u0015;ab?\u0012\u0014\u0019nk\u001f\tB\u000fC4-$\u001a\u0017Qg\u0017\u001b?,\u001aj\fQ\u00001Fd\u001f:\u0001:N`0['\u0001ee15\u0012\r\u0011g\r\f:*}W@,O-mK7\u0011:\u0004m:\u00029\u00146AL\u00145\u000f[\u001cW /#$";
      c[3] = "x\u007f\u000f'\u00160sp\u001eh|3g|\u0015#";
      c[4] = long.class;
      d[4] = "java/lang/Long";
      c[5] = "Hn\u0005MDUFgBECN\u000bf\u000f\u0004hyRNNLf\fjfn\u0013A}JozFc\u0002\u0013LOKTkW<\\T\u0018TGxCvd\u007fkmMgoug<^Jou}OLJLiVj\u007fglm`|B\u0018`sti@ag\r\u0017lCv\u001bcQ[aLJ\\\u0011^\u001cma_q2nml";
      c[6] = int.class;
      d[6] = "java/lang/Integer";
      c[7] = "\u0002\u0012\u000f-V\u0016\t\u001d\u001eb7\u0018\u0002\u0016\u001a8";
      c[8] = "I\u0003NdReC\u0002\u0018\tD\u007fZbJcMx\\X\beY%%[\u0019x\\a\u001f\u0019\u001fl\u0001\u0018\u001c\b\u0002iE\"^\u000e\u00164<";
      c[9] = "Jiy\fc\n\u0003o5\u000f^\u0004_%\u001b7\u000f\n!4!+8\u0000\u0013j.\u0017?\u001c=X\u001e\u0012\u0012\u001b/g{\u001a#[?B\u001e\u000b\u0012\u0007\u000b`?\b\u0017*\u001cL>L?\u001d\u000e[\u007f\ng\u001e\u0018[v(;$8X\u0005O\u0005\u001dLt&(4\f4R6.\u000e8)l\u0001\u001c=3\bL .\":\u001dw<Ha'9h\u0002wg\u0001Mrz\u001c.\u0007\u0001qGN4\u0010\u0013p}\f2\u0004N\t";
      c[10] = "\u001bZK;\u0003aP^HuoeFF\u001fO\u000e}Z|\u0017I\b|KD\u001d\u0005TmQ\u0010\u000f5\nyK\u001fp<\u0005pAYJ~\u0003d\u001c ";
      c[11] = "-d\u001a\u001e\r@'eLs\u0018D;y'J\tL!|\u001d\b\u000fX|\u0005\u001e\u0019\u0012]8?\\\u001f\u0006\u0000A";
      c[12] = "mOS\u007f\u000b.6ZKhr\u0000\u0012Iy@\u001399R\u0015KOk(qwUM\u000b\u000fVLj\u0017jkqOc\u0003j\u000fq\u0012q;\t'ox,\r\u000b\u001f|Az\u000f6\u0014\u000fB-<?\u0018Vgk>(\u000f^uM*)\ta\u0019[67\u0016\u000eJk\u0000<jrOL\"\u00148\byJ29\u001cvX(2\"6}h\u0011I>&\u0001W!\u0017*<\u000e(-\nifX\u0016(\u0010n81";
   }

   static {
      long[] var14 = new long[]{1606662021867691093L, 3666945772601703709L, 8902581388952597703L};
      recordAuxiliary_a = var14;
      Long[] var15 = new Long[3];
      recordAuxiliary_b = var15;
      Object[] var16 = new Object[]{
         " 6]'&:+9LhE7>?",
         double.class,
         "n\u001dM\u001a\nF`\u0014\n\u0012\r]-\u0015GS\u0010\u001aA\u0017\u000eC\u000fGGJ \u0015;ab?\u0012\u0014\u0019nk\u001f\tB\u000fC4-$\u001a\u0017Qg\u0017\u001b?,\u001aj\fQ\u00001Fd\u001f:\u0001:N`0['\u0001ee15\u0012\r\u0011g\r\f:*}W@,O-mK7\u0011:\u0004m:\u00029\u00146AL\u00145\u000f[\u001cW /#$",
         "x\u007f\u000f'\u00160sp\u001eh|3g|\u0015#",
         long.class,
         "Hn\u0005MDUFgBECN\u000bf\u000f\u0004hyRNNLf\fjfn\u0013A}JozFc\u0002\u0013LOKTkW<\\T\u0018TGxCvd\u007fkmMgoug<^Jou}OLJLiVj\u007fglm`|B\u0018`sti@ag\r\u0017lCv\u001bcQ[aLJ\\\u0011^\u001cma_q2nml",
         int.class,
         "\u0002\u0012\u000f-V\u0016\t\u001d\u001eb7\u0018\u0002\u0016\u001a8",
         "I\u0003NdReC\u0002\u0018\tD\u007fZbJcMx\\X\beY%%[\u0019x\\a\u001f\u0019\u001fl\u0001\u0018\u001c\b\u0002iE\"^\u000e\u00164<",
         "Jiy\fc\n\u0003o5\u000f^\u0004_%\u001b7\u000f\n!4!+8\u0000\u0013j.\u0017?\u001c=X\u001e\u0012\u0012\u001b/g{\u001a#[?B\u001e\u000b\u0012\u0007\u000b`?\b\u0017*\u001cL>L?\u001d\u000e[\u007f\ng\u001e\u0018[v(;$8X\u0005O\u0005\u001dLt&(4\f4R6.\u000e8)l\u0001\u001c=3\bL .\":\u001dw<Ha'9h\u0002wg\u0001Mrz\u001c.\u0007\u0001qGN4\u0010\u0013p}\f2\u0004N\t",
         "\u001bZK;\u0003aP^HuoeFF\u001fO\u000e}Z|\u0017I\b|KD\u001d\u0005TmQ\u0010\u000f5\nyK\u001fp<\u0005pAYJ~\u0003d\u001c ",
         "-d\u001a\u001e\r@'eLs\u0018D;y'J\tL!|\u001d\b\u000fX|\u0005\u001e\u0019\u0012]8?\\\u001f\u0006\u0000A",
         "mOS\u007f\u000b.6ZKhr\u0000\u0012Iy@\u001399R\u0015KOk(qwUM\u000b\u000fVLj\u0017jkqOc\u0003j\u000fq\u0012q;\t'ox,\r\u000b\u001f|Az\u000f6\u0014\u000fB-<?\u0018Vgk>(\u000f^uM*)\ta\u0019[67\u0016\u000eJk\u0000<jrOL\"\u00148\byJ29\u001cvX(2\"6}h\u0011I>&\u0001W!\u0017*<\u000e(-\nifX\u0016(\u0010n81"
      };
      c = var16;
      String[] var17 = new String[13];
      var17[1] = "java/lang/Double";
      var17[4] = "java/lang/Long";
      var17[6] = "java/lang/Integer";
      d = var17;
      long var12 = a(27616, 7525767632474134630L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var12);
   }
}
