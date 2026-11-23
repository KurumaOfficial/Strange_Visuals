package me.mioclient;

import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;

public class ViewClipModule extends Module {
   public MioType0042 m$$rlSBkCmHYRJ4MaCvQNMNXeHHaJP25zRJMhFh9P7Id6Sq12jw6TLh5sTp9ZOmLVwx3t7Oyt74bTWsaj7bTPppUJkOu6bUYOWCL;
   public MioType0042 m$$XAU3QiER86bhcpNjGJ70TCO69cpISXs3we79wmjhk4WOWjgLycgiMWgSTaa0ZtKYR5bireL4s7Zye17UruaO2yPvPq40qEvus;
   public MioType0042 m$$UuiUvKlJHRHDUTBexEphbX9ZMSHyGQjokvNCzIppb5aSUtEL4pdBFC1yX5fY64tR1Pr3uxqhUktTCzPYw76S5HqTGUHwTOp0R;
   public MioType0042 m$$3GK2vmZ2UHMMAichn9w4P6glyYLDEXWWIEphETi0RrLnijxpWpKdICXKfUchCRnq6eFk0MGQae0ROFmECSMuUgiBrKwhinp6h;
   public final MioType1557 m$$VXBmOsZfnGVE0h6SWdmzwoqR2n7x5Re8IgpIGykjVyqWP7Wd0z6Fh6VYNPCjnW3sq67wXXYazxElbCKm6hb6XvE7m2oe5grVu;
   private float m$$lmFMsGhUBFatMrhhj6DSQw3H8P1FRKprYTgebS5yBOjtXZdrs7OOhWulQD9OzwQYQvQ0N53t2vyhuWrTH1gNzf5fN8hW0ZFTO;
   private float m$$8JnC93KP1Z3BKUg5aAlez4zIw8DrMYWoVnSE1SHyIQ65R4wYa7pwfxDUQoRqo2wFaF0FH5QMx58mA1fpNalEdgUpSCahx74xE;
   private static int protectionSeed = -456865980;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ViewClipModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      ViewClipModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var2 = 1067869798;
      this.m$$VXBmOsZfnGVE0h6SWdmzwoqR2n7x5Re8IgpIGykjVyqWP7Wd0z6Fh6VYNPCjnW3sq67wXXYazxElbCKm6hb6XvE7m2oe5grVu = new MioType1557(1.3F, true);
      int var5 = 11325847;
      boolean var4 = false;
      ViewClipModule var3 = this;
      var3.setDrawn(var4, var5);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1717 var1) {
      MioType0042 var2 = this.m$$3GK2vmZ2UHMMAichn9w4P6glyYLDEXWWIEphETi0RrLnijxpWpKdICXKfUchCRnq6eFk0MGQae0ROFmECSMuUgiBrKwhinp6h;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         GameRenderer var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var5 = var4.getCamera();
         if (var5.isThirdPerson()) {
            short var6 = 341;
            if (MioType1213.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var6)) {
               MioType1717 var7 = var1;
               float var10001 = this.m$$lmFMsGhUBFatMrhhj6DSQw3H8P1FRKprYTgebS5yBOjtXZdrs7OOhWulQD9OzwQYQvQ0N53t2vyhuWrTH1gNzf5fN8hW0ZFTO
                  - (float)var7.m$$IvBg8JxGuLNL7PLoTOoBarkJv7bH8AOExIPfWM8O6fG8WqXJ0pFTUziZ7kbuU2mBtLUOs0ktGYM2kKgaYmmTQSoL9Mbtn6b8M();
               MioType0042 var8 = this.m$$XAU3QiER86bhcpNjGJ70TCO69cpISXs3we79wmjhk4WOWjgLycgiMWgSTaa0ZtKYR5bireL4s7Zye17UruaO2yPvPq40qEvus;
               Float var9 = (Float)var8.getValue();
               float var10002 = -var9;
               int var11 = -661211107;
               MioType0042 var10 = this.m$$XAU3QiER86bhcpNjGJ70TCO69cpISXs3we79wmjhk4WOWjgLycgiMWgSTaa0ZtKYR5bireL4s7Zye17UruaO2yPvPq40qEvus;
               Float var12 = (Float)var10.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var11);
               float var10003 = var12;
               MioType0042 var13 = this.m$$XAU3QiER86bhcpNjGJ70TCO69cpISXs3we79wmjhk4WOWjgLycgiMWgSTaa0ZtKYR5bireL4s7Zye17UruaO2yPvPq40qEvus;
               Float var14 = (Float)var13.getValue();
               float var17 = var10003 - var14;
               float var16 = var10002;
               float var15 = var10001;
               this.m$$lmFMsGhUBFatMrhhj6DSQw3H8P1FRKprYTgebS5yBOjtXZdrs7OOhWulQD9OzwQYQvQ0N53t2vyhuWrTH1gNzf5fN8hW0ZFTO = MathHelper.clamp(var15, var16, var17);
               MioType1717 var18 = var1;
               var18.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            }
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      int var4 = 1065353216;
      int var7 = 1344863942;
      float var6 = 1.0F;
      MioType0205 var5 = MioClient.m$$nsR17iH5wJHLjSTYrGE0hcxBeL8FLk4Muy51DLlkFQTS3wyyIcVlRKLYV1FQikKMQe9tzN5qaDWcPXn0bwVUhvwCWagzVqAO5;
      float var2 = var5.m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(var6, var7);
      int var8 = 1092616192;
      float var3 = 10.0F;
      float var10002 = this.m$$lmFMsGhUBFatMrhhj6DSQw3H8P1FRKprYTgebS5yBOjtXZdrs7OOhWulQD9OzwQYQvQ0N53t2vyhuWrTH1gNzf5fN8hW0ZFTO
         - this.m$$8JnC93KP1Z3BKUg5aAlez4zIw8DrMYWoVnSE1SHyIQ65R4wYa7pwfxDUQoRqo2wFaF0FH5QMx58mA1fpNalEdgUpSCahx74xE;
      int var9 = 1065353216;
      double var10 = -10.0F * var2;
      this.m$$8JnC93KP1Z3BKUg5aAlez4zIw8DrMYWoVnSE1SHyIQ65R4wYa7pwfxDUQoRqo2wFaF0FH5QMx58mA1fpNalEdgUpSCahx74xE = this.m$$8JnC93KP1Z3BKUg5aAlez4zIw8DrMYWoVnSE1SHyIQ65R4wYa7pwfxDUQoRqo2wFaF0FH5QMx58mA1fpNalEdgUpSCahx74xE
         + var10002 * (1.0F - (float)Math.exp(var10));
      GameRenderer var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var13 = var12.getCamera();
      if (var13.isThirdPerson()) {
         int var16 = 612736200;
         boolean var15 = true;
         MioType1557 var14 = this.m$$VXBmOsZfnGVE0h6SWdmzwoqR2n7x5Re8IgpIGykjVyqWP7Wd0z6Fh6VYNPCjnW3sq67wXXYazxElbCKm6hb6XvE7m2oe5grVu;
         var14.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var15, var16);
      } else {
         int var19 = 329914885;
         float var18 = 0.0F;
         MioType1557 var17 = this.m$$VXBmOsZfnGVE0h6SWdmzwoqR2n7x5Re8IgpIGykjVyqWP7Wd0z6Fh6VYNPCjnW3sq67wXXYazxElbCKm6hb6XvE7m2oe5grVu;
         var17.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var18, var19);
         this.m$$lmFMsGhUBFatMrhhj6DSQw3H8P1FRKprYTgebS5yBOjtXZdrs7OOhWulQD9OzwQYQvQ0N53t2vyhuWrTH1gNzf5fN8hW0ZFTO = this.m$$8JnC93KP1Z3BKUg5aAlez4zIw8DrMYWoVnSE1SHyIQ65R4wYa7pwfxDUQoRqo2wFaF0FH5QMx58mA1fpNalEdgUpSCahx74xE = 0.0F;
      }
   }

   public float m$$3Q0ytz9LZ3sfpdi1UsP1Z1JFh5b7GXrrEcWPZVW7XleojRSiaavr45UQHKlho398f04fOkpbMq9aaB6imchI3GekSbvXm7ybQ(int var1) {
      MioType0042 var2 = this.m$$XAU3QiER86bhcpNjGJ70TCO69cpISXs3we79wmjhk4WOWjgLycgiMWgSTaa0ZtKYR5bireL4s7Zye17UruaO2yPvPq40qEvus;
      Float var3 = (Float)var2.getValue();
      float var10000 = var3 + this.m$$8JnC93KP1Z3BKUg5aAlez4zIw8DrMYWoVnSE1SHyIQ65R4wYa7pwfxDUQoRqo2wFaF0FH5QMx58mA1fpNalEdgUpSCahx74xE;
      int var4 = (int)(1031618563L ^ var1 >>> 8);
      float var10001 = Float.intBitsToFloat(var4);
      int var5 = (518869085 ^ var1 << 3) + 14992583 ^ var1;
      int var6 = Integer.reverse(var5) - protectionSeed;
      float var9 = Float.intBitsToFloat(var6);
      float var8 = var10001;
      float var7 = var10000;
      return MathHelper.clamp(var7, var8, var9);
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Perspective var1) {
      ViewClipModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$rlSBkCmHYRJ4MaCvQNMNXeHHaJP25zRJMhFh9P7Id6Sq12jw6TLh5sTp9ZOmLVwx3t7Oyt74bTWsaj7bTPppUJkOu6bUYOWCL;
         if (var3.getValue() != ViewClipModule.MioEnum0645.NONE) {
            MioType0042 var4 = this.m$$rlSBkCmHYRJ4MaCvQNMNXeHHaJP25zRJMhFh9P7Id6Sq12jw6TLh5sTp9ZOmLVwx3t7Oyt74bTWsaj7bTPppUJkOu6bUYOWCL;
            if (var4.getValue() == ViewClipModule.MioEnum0645.FRONT) {
               return var1 == Perspective.THIRD_PERSON_FRONT;
            }

            return var1 == Perspective.THIRD_PERSON_BACK;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00cb\u00e2\u0080o\u009a\u0018\u0011\u0092",
         "\u00afq\u00f0\u00a0\u0088\u00e5\u00a8\u00d8^8i\u00a8f\u00cf-\u00b1\u00c3\u00a7\u001c\u00e3\u00c9L\u00f5S^\"\u008a\u00c6\u00b8\u00a41\u00fcq-]\u0086(hS<v\u001f\u008f\u00efK\u00ae\u001aw\u0083\u00ab\u0012]\u00f0\u0003\f"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         5173542112950560914L,
         5742750522477751766L,
         2472545352614000849L,
         6098097157092328759L,
         4671361458088537157L,
         3471090960901512407L,
         -5226715598738702398L,
         -2236373673669995247L,
         2190211045849323833L,
         -6643495994216979882L,
         -1411016240629527810L,
         -6681101866376059808L,
         6717931313570705544L,
         8103824597814189635L,
         -2437221591693440871L,
         111931585047598832L,
         -7312831436535922598L,
         1385501083169224574L,
         628704978264899351L,
         5039213143323748402L,
         -6091461101073647260L,
         -5557144550734563770L,
         -2320224018262701007L,
         9121543889067576979L,
         6734134526373585184L,
         4822430152853966877L,
         5465531550826013538L,
         7334215720511761886L,
         557820390100704112L,
         -122433023834392536L,
         -3522939123237121800L
      };
      g = var2;
      Integer[] var3 = new Integer[31];
      h = var3;
      long[] var4 = new long[]{
         7290188784880330190L,
         7708607522002145713L,
         -8738160495191242441L,
         27409818045810509L,
         8406669922612344175L,
         3194663048674857819L,
         -2906260210574481952L,
         12495885739793856L,
         763744567395174598L,
         8307713815943386498L
      };
      i = var4;
      Long[] var5 = new Long[10];
      j = var5;
      Object[] var6 = new Object[]{
         "`(S?Pnn!\u00147Wu# YvxQ>|?\u0014Qc_u3\u0017\tbc\u001a\u0004:W2xt\t\u001enbA!\u001f\u0000]m8%6dCOc!\u0019*\rUN\"\u001f \f7F\"\u00056WjE\u00003\u0000Wt5x\f5s4n\u0006J\u0002\f1|\u001eJ\u0018zq5\f\u0012\u0013krU9\u0010\u0011\\5:!E\u0004a",
         boolean.class,
         int.class,
         void.class,
         "0_R9l\u007f;PCv\u0004\u007f5_P",
         float.class,
         "#I5l+,-@rd,7`A?%\u0007\u00009i~m\tu\u0001A^2.\u0004!HJg\f{xk\u007fj;\u0012<\u001bluw-,_sW\u000b\u0006\u0000J}F\u0000\f\f\u001bnk\u0000\f\u0016h|k#\u0010=MOF\u0003\u0014\u000b[r9\u000f\n\u001fNp@\bt|KsWt\u001a:|Qm%%zy,L\u000e&\u001a\u0015^L\u0003",
         "w`\u007f8\u0010\u0003|onwq\rwdj-",
         "DV\u0014L$cDV\u0003\u0010(l^\u001d\u0003\u000e(yYlSWz8",
         "5&:kAN>)+$&L+\"+o\u001d",
         "\u00117~0V\u0001\u001f>98Q\u001aR?ty\u000f92\b$\u0007\f\u000f98i*\fWN`86s\u0014\u0016\"\u0004\u0013i\u0001O\u0017\u0018\u001aw\u001e\u000e5#\u0013L\u0007\u0005\u001f\u001c>V#&\";(e\u0000D:`.\u000b\u00068>b\f^;\b\u0006\u0016i~\u0005314-y\\&\u0001\b\u0018g>5\ni\u001bv%3jf:N\u0016\u0011=7\u0014[",
         long.class,
         "\u0006X\u0002$;\u0015\bQE,<\u000eEP\bm*\u00138P]\u007f\u0013\u001e8\u007fN\u0013*\u0000&Y\u001d9:I8si\u001e!\u000eZXc\u0005\u001d7$o\u001b\u001d$;3T\u001d\u0019\u00075!x{\u001f\u00152[St\u001c\u0018\u001f9o\u001b<5J8HI\u0010\b2\f\u0005Y\u0010\u001b =yN1\u0001<)|\u001c\r'\u000f3I\u0018\u0000?4%_Uz7",
         double.class,
         "P\u0012#\u001bZ{P\u00124GVtJY4YVaM(c\u0004\u000f&",
         "o#o?f8d,~p\n;j.|?&",
         "\u0019\u000fN\rh\u0017\u0017\u0006\t\u0005o\fZ\u0007DDi:\u0018+2\u00110N0\f!\"eA.9\f$s\"D\tY\u00067\u000b9\u0010\n\u0004V\u00010\u0001\u000b\u000ef\f\u0016?,\u0014T\r%:\u0010\u001ap\u0016\r\":1rN9\u0001\u000fSJ\u0010\u0011R\"\u0006o;$#\u0010%[\u000b2\r6Xp*&_Y6H27S\u0011\u0001X;\u0005'!0i",
         "hYN\u0003$\u0018fP\t\u000b#\u0003+QDJ|:SNS\u000b\u0007-bd\u0014#\u001b\u001dd\u00044,\u001dAfT\"7?\u000fF\u000b!W\b\r@X6\u001d \u001bpi5++\u00117\b%^#\u0006i\r\u0003\u001d!@t\b4\"x5wqW\u0006? L\r\u0004\u0017\n\u0003Iy0\u001c40Rp\u0012< \u00133X\r+\"\u001fA\u0004\u0018Y$",
         "@8z$OX@8mxCWZsmfCB]\u00029?\u0015",
         "C\u001d_R GM\u0014\u0018Z'\\\u0000\u0015U\u001b\u007fOH?(L\u0005]d>\u0002\\\u001fPt23q*Dx20l\u0004Q\u00182\u001es\u001d\u001bo?&t8ljK7g\f_\u001e\r\u0004I|\u001aG\u0015\u0003h\nB}\u0017\u0003[8]a\t\bW8ML+Gj>DE?)L!b\\M<o\u0001rz.%\u000b\u0004lo\fBV-",
         "Ul|S<\u0000[e;[;\u001b\u0016dv\u001a&\u001dM=eS\u0016(Lh+z\f\u001eVO\"X`\u0017A`#\u000b\r\u0018\u000eo;Z\u001d\u0003MS\u0017Y4.Tj<I'\u001fSO\u0010D\u0005\u0001\u000f<&z,5\\K\u0004m7%\\O+D'\u001em<\u0007S:\u0018\u000b\\\"o\u001d\u0001tB6V2\u0001nO<_95ik\u0006d3",
         "s\u0012\u0005i\u0001\u0004x\u001d\u0014&b\tm\u001b",
         "\rPi\u007fd9\u0003Y.wc\"NXc69\u000e:\u0007(hT\u001e#a\fXZ\u001a\u0003\u007f\"Sf,\u0004Y\u0006hn1#B*jH/0~\u0001p\u007f\u0017\u0006v\u0016C<9(G+Zy16\u0002\u0006K|\u0001XG,@9\u0018\u0010M/$?\u001cQR\u0017D~c\r\u0005\u0004x8 6M ]zcQ\u00051T4?2D\u0012#{",
         "Hc\u001b'un\ts\b~DoT%;:\u000eeHK\n\u000b9N>ME\u001c\u0000m$N\u001d\u000e-p\u001bK\u0004{.JH@=\t4K g%\u0001tMFg5t\u001bs(KB<\nV%{\u001b\u0016{i\u0012t'~!@\u0004M'\u0003?2\u001bu5\u0015\u00010\u001bJ\u0015-\u0015o\u001dU#\u001f#NIL\u00108\"4\u00129?Duh\u001cwF:~q\u001alz",
         "X\u001eoiH{\b\u001a5%s\"K]o12<(5>b\tw\u0000/\u0012\u0005\b5+\u0014\u0016\u001e(+\u001e>n\b\n(\u0018J\u001a#K\n\u0005*\"*8*#\u001d\u001f)\u0011{\u00071< \u001d*Y?m*\u0014\u001f!)?\u0006\u001c!<\u001d\u0016$.:&\u001ch5<!*?n\u0004\u0014&\u0005\u001e\u0013\u0019-\t\u001f.\u0000\u0018\u0010\u001e*\r\u0011XJ<Z\u000b4gB8\u001d\fPd\f=\u0007O5'M8\u0015q",
         "$Hy\n\bu7\u000fl\u0011x\u007fd\u0019%\u001d#e\u0005^G4\u0002\u007fx\u000ey\u0013\u0016b7tV%7T6^N'\nE\u0012Nx#\u001cj%Pi;Hu6pE\u0016\u0002uyJW\u001f\u0000hp\r(\"C+%[W\u0012\u0001t:wN)\u001d#.eJ\u001a9u\u000etH\u001e:C\fiV\u0000=aplY*\u0003j\u0005\f)xD#uUwGCf9\n\u0015A\u0003'2Q*I\u0007`55)AEz*\n.\u0004\t%H",
         "L\u0015'MG\u007f\u0017Q \u0014xa\u0010\u0015$M\u0014SDX\u007f\u0011C\u0004\f\u0003.@\u0001?MXt*",
         "5eh^\u001e\n`u=_o\u001c;siM\u0006\u0010\u0002}i]\u0002v-~gJ\u0016Ml%= ",
         "\u0007}JO\u001d\u0007_mM \r\u0017\u001aAVI\t\u001cf|FJ\u001c\u0003]=\u001d\u0010vC\u001d0VDIK\u0019wQ L\u0013\u00011C\u001d\u0016\u0002\u001ad,",
         ")E41k)tBj'\u0000*uFA*|0O]E/g\"o:20=1w\u0005:4z6\u0013\u00062v`),\u0001w:?K",
         "[\\{3#r\u0006[%%H~\u0005D-5\u0016y\u0005^)It)\\C&vsl\u0010\u001cD",
         "J\u0012\u0019igU\u0010\u0017_h[J\fQNN\u0015sL\u0011h/4pi\u001dh%kme$|H\u0019fG\u0018Al?^O4\u0011]$w\u0018\r\u007fK<lG'\u001debUZCk~\u0001Pc\u0016Zi=\u0015D\"_jbMr,\u0019ub^j\u0005j_\u0019\u0014@\u0006no\u001bd}\u0005lH\u0004l\u0010Fy/0R\u001a0h\u0014bT\u001d\u0007E+jPZ\u0000!e1EJ\u0004\u001a$j\u001f ",
         "5\u0015\u00032S\nm\u0005\u0004]Y\f\b\u0002\n2\\\u001a8e\u00147R\u001d-^Ul\bw",
         "=k7l\u000emxv6h6DE\u007f\u0004SW}ndhX\u000b/\u007fG\nF\tOX`1yS.<G2pG.XGob\u007fMpY\u0005?IOHJ<iKrC9?>x{O`\u001axzlXh\b^nm^WdHrsA87xDx=D2_fPo>\u0004Yv}K@%;vfaK\u0015\u0002\tqm?l3\ndj7U;M+{cj3Il|\u0007",
         ":'2yri;n3b\u001f<{0.i~=;[6\u007f]'\u0012P\u0013o{);V\u0013|F\u001e\u0005,jBU\u001b.N\u001dxs\u0007/]0\"!\u0005\u001bW0ld\u0019*B\u001b\\Qh\rx\tWS\u0002mB\u001cL}+\u000f\u007f\fqRd/|\u0013.M>+^9+S\u0002)X\u0019C_\u0013\u0011a\u0016Bu65v>\u0012n3=v.)/hg\u001cni\"#3#fme$W&>u#6j|/nvY",
         "UK[\u0010\u0005\u0010\u0004T_Kf\u0019HVaB\u0004\u0010F\u0012\u001fI\u001d\u0016].P\u0011\u0002\n\u0004P[\b\u0004\u00118",
         "Ckjn3\u0014\fj`0I\r\u0013srj%?G2)3rhB6/m+WEsc2ITG2rovS\u0002~-\ruQCop2r\u0014\u000f0\u00121pU\u001em-65\u0019A\u000f",
         "Zf\\\u0002E>\\ ]\u00114*\u001dtgY\b5o$k:\u000b\u001d\n\u0013[\rL)k\u0003\u001a;k\fo\u0015\u0018=s\u0013|ax&Q1\\%n;S\u0005M\nm\nD\u000eab\u001f3\u000f\t{3I\r^\u0013\u000e\u0004@-\u000e\u0015\u000f!dRr\u0001k%^=n\u0015L6n\"IuWhg\u0013UrO)f_D\u0011c&ec\u000e&VdM^T7M1\"",
         "H\u001c\u0005u/I\r\u0001\u0004q\u0017T\u000f\u0015:fHt\tL?QKk7\u0019\u0000Vyn%\r\tbK~(,\u0006Gek\u001d7=CTjM?\u0002*{Q9\u001a\u001eEuRK\u0017\\ZHmL7XQJQ\u0010H\f]yb/\u001c[C*I>\u000e\u0019i.\u000e:\u001b#Vs}\u000e\r8i{X5+)VmH\u000f\u0014\u0015\u001b+M\u000e\u0010Y~h\f\u000b\u0002g!~UH\u001fZ{oN\u001dp",
         "#D>EU\u000ebF(_'\u0019p_9X\\\u000e\u001d\u0018/\u001f]\u0007\"\u0010+XZc$ZiXC\\,^._'",
         "TM\u000f9CdM\u001dWes{RPV8\u001fI\u0006\u001d\nfC\u001e\u000ePU8LeU\u0014Ras",
         "Zf{FVb\nb!\nm1\bu\u001a\u001e\t#\b\tx\b\u0017>[l;I\u0012,e",
         "+Rb\u0001_GxQq\u0019<Oi\u0017q\u001am@\u0003}q\u0016\r\u0010\u001eYs\u0014g\u0011\u0002wv5}E(\u000168\u007fS*[p\tLZ\n]Q\u000fEd\u007fB26xxxT^\"EG\u0003\ng\u000f\u0004w\u000eGd3\u0006T8UwB@i%Cq\u0015g\u0017\u0005ji([Wu\u0000r\u001cY\u0013 Aw\u0016Arx_Ls\u0000\u0013x[lL\u0007V4\u0004\u000eJG\u0017?_1BCP8;4\u001a[\u0016*\u0006n\u000b@CE"
      };
      m = var6;
      String[] var7 = new String[43];
      var7[1] = "java/lang/Boolean";
      var7[2] = "java/lang/Integer";
      var7[3] = "java/lang/Void";
      var7[5] = "java/lang/Float";
      var7[11] = "java/lang/Long";
      var7[13] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "ViewClip";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to clip into blocks using 3rd person camera.";
   }

   public enum MioEnum0645 implements MioContract1193 {
      NONE("None"),
      FRONT("Front"),
      BACK("Back");

      private final String m$$PPQVd0nmIOEjnTl5hGo4C6uDvDZp3LMqqbKJIiVxrpFiB12YHknvdidL1Tk56xdoHOJpTXJ4o0byOzVYp5Ht5S6KimSrAOvJ6;

      MioEnum0645(String var3) {
         this.m$$PPQVd0nmIOEjnTl5hGo4C6uDvDZp3LMqqbKJIiVxrpFiB12YHknvdidL1Tk56xdoHOJpTXJ4o0byOzVYp5Ht5S6KimSrAOvJ6 = var3;
      }

      @Override
      public String getName() {
         return this.m$$PPQVd0nmIOEjnTl5hGo4C6uDvDZp3LMqqbKJIiVxrpFiB12YHknvdidL1Tk56xdoHOJpTXJ4o0byOzVYp5Ht5S6KimSrAOvJ6;
      }

      // $VF: synthetic method
      private static ViewClipModule.MioEnum0645[] m$$WbXlf0MM2BDbcpaaE5xc9tU50u1wtXL7W4SKCml3LhdWxdAFcLuTpatyJdm8ZeygYVGzvkSw2W26ahjlPiQOtjZVka2kA51vd() {
         return new ViewClipModule.MioEnum0645[]{NONE, FRONT, BACK};
      }
   }
}
