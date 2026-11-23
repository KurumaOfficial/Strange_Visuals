package me.mioclient;

import java.awt.Color;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.crash.CrashException;

public class LagOMeterModule extends MioType1768 {
   private static final float m$$jOXZhoIBDFG8ARmCZQSM7Qc1wWwblvJ9kYWnERk8EIguewruf4oFMfSaySAYwsGfSfMIzyCkaOX5Am88UcyALslstyjwW14XK = 3600.0F;
   private final MioType0042 m$$jN47028bjrKKCP1BhDgXnrE1HCQ3u7qQUtSH7ppA2ejumnpQinyiXGioAuZQ08h79UsXO0QGKsgU5uFXfvF5I1g3SbEiP15Xd;
   private final MioType0042 m$$K2gd5SQ2L0HAeO634Wy50kPN4DSzQgmqG4ydu9jm1LKF2P5GnGyWRMq2kGBRfiuCUDyOjjj2U7j6DVLrbJwyz6AXlIU83MMjB;
   private final MioType1557 m$$SQyCYSG1Mll1krkQZJAimGGnu1yzB5YJgBtqdQWUuL4V4xXN73iiR7GUldyIP1awxpy0slCYwoCWmCe90b9qVRoST8z8eYngn;
   private static int protectionSeed = 1760141780;
   private static final String[] g;
   private static final String[] h;
   private static final long[] m;
   private static final Integer[] n;
   private static final long[] q;
   private static final Long[] r;
   private static final Object[] w;
   private static final String[] x;

   public LagOMeterModule() {
      super(recoveredText$0(), recoveredText$1(), recoveredText$2());
      String var10004 = recoveredText$3();
      boolean var2 = false;
      MioType1316 var4 = new MioType1316(var10004, var2);
      LagOMeterModule var3 = this;
      this.m$$jN47028bjrKKCP1BhDgXnrE1HCQ3u7qQUtSH7ppA2ejumnpQinyiXGioAuZQ08h79UsXO0QGKsgU5uFXfvF5I1g3SbEiP15Xd = var3.add(var4);
      MioType1595 var6 = new MioType1595(recoveredText$4(), Color.gray);
      LagOMeterModule var5 = this;
      this.m$$K2gd5SQ2L0HAeO634Wy50kPN4DSzQgmqG4ydu9jm1LKF2P5GnGyWRMq2kGBRfiuCUDyOjjj2U7j6DVLrbJwyz6AXlIU83MMjB = var5.add(var6);
      int var7 = 1065353216;
      this.m$$SQyCYSG1Mll1krkQZJAimGGnu1yzB5YJgBtqdQWUuL4V4xXN73iiR7GUldyIP1awxpy0slCYwoCWmCe90b9qVRoST8z8eYngn = new MioType1557(1.0F);
      MioType1372 var1 = new MioType1372(this);
      var1.m$$DQ0fwb4lNWo9Y72e8eZ9vUWpNr71VdPX2ordkJj6bvXLuZo4xjtkeu5Et8VNEkrJ1z8kTRUdx1JN7Y2TmK21jutWHCEnoDg2k(1372024558);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1) {
      LagOMeterModule var4 = this;
      String var2 = var4.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT();
      boolean var10001 = var2 != null;
      int var7 = 612736200;
      boolean var6 = var10001;
      MioType1557 var5 = this.m$$SQyCYSG1Mll1krkQZJAimGGnu1yzB5YJgBtqdQWUuL4V4xXN73iiR7GUldyIP1awxpy0slCYwoCWmCe90b9qVRoST8z8eYngn;
      var5.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var6, var7);
      if (var2 != null) {
         int var9 = -1928301242;
         LagOMeterModule var8 = this;
         WelcomerModule var10000 = var8.m$$pOBrFeCA3KKrsAMfjyOjbARzIOTvYnVRViQsM3fm90UHrgQFSmFmYQumzVlwvjcmdsxS8KKjOnSMMcKqDBWcZyJRmUAUgP5UR(var9);
         LagOMeterModule var11 = this;
         WelcomerModule var10 = var10000;
         if (!var10.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var11)) {
            MioType1557 var12 = this.m$$SQyCYSG1Mll1krkQZJAimGGnu1yzB5YJgBtqdQWUuL4V4xXN73iiR7GUldyIP1awxpy0slCYwoCWmCe90b9qVRoST8z8eYngn;
            float var3 = var12.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
            MioType0674 var15 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td;
            int var13 = 1065353216;
            float var10004 = (1.0F - var3)
               * -MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
            MioType0042 var14 = this.m$$K2gd5SQ2L0HAeO634Wy50kPN4DSzQgmqG4ydu9jm1LKF2P5GnGyWRMq2kGBRfiuCUDyOjjj2U7j6DVLrbJwyz6AXlIU83MMjB;
            var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1, var2, 0.0F, var10004, (Color)var14.getValue()
            );
            return;
         }
      }
   }

   @Override
   public float[] m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW() {
      LagOMeterModule var2 = this;
      String var1 = var2.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT();
      if (var1 != null) {
         int var4 = -1928301242;
         LagOMeterModule var3 = this;
         WelcomerModule var10000 = var3.m$$pOBrFeCA3KKrsAMfjyOjbARzIOTvYnVRViQsM3fm90UHrgQFSmFmYQumzVlwvjcmdsxS8KKjOnSMMcKqDBWcZyJRmUAUgP5UR(var4);
         LagOMeterModule var6 = this;
         WelcomerModule var5 = var10000;
         if (!var5.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6)) {
            return new float[]{
               MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var1),
               MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
                  + 1
            };
         }
      }

      return new float[]{0.0F, 0.0F};
   }

   private String m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT() {
      MioType0431.MioEnum0432 var10000;
      label25: {
         MioType0042 var4 = this.m$$jN47028bjrKKCP1BhDgXnrE1HCQ3u7qQUtSH7ppA2ejumnpQinyiXGioAuZQ08h79UsXO0QGKsgU5uFXfvF5I1g3SbEiP15Xd;
         Boolean var5 = (Boolean)var4.getValue();
         if (!var5) {
            int var6 = -1619642459;
            if (!MioType0626.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var6)) {
               var10000 = MioType0431.MioEnum0432.ANY;
               break label25;
            }
         }

         var10000 = MioType0431.MioEnum0432.ENTITY;
      }

      label20: {
         MioType0431.MioEnum0432 var1 = var10000;
         long var16 = System.currentTimeMillis();
         MioType0431.MioEnum0432 var8 = var1;
         MioType0431 var7 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
         long var17 = var16 - var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8);
         long var11 = 0L;
         long var9 = var17;
         long var2 = Math.max(var9, var11);
         if (var2 > 1000L) {
            MinecraftClient var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            if (!var13.isInSingleplayer()) {
               break label20;
            }
         }

         if (!this.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA()) {
            return null;
         }
      }

      int var15 = 222510007;
      LagOMeterModule var14 = this;
      return new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var14.m$$lCqV4w5creSDYgibPaD5Oa9SNVguAJzRJna6MLZmz7X8k3baGTa9SbK47WCXwihQ2LxNfzr0YrimnoFsYGmdpQuMuWDzgZRKr(var15)
         )
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$5());
   }

   private String m$$lCqV4w5creSDYgibPaD5Oa9SNVguAJzRJna6MLZmz7X8k3baGTa9SbK47WCXwihQ2LxNfzr0YrimnoFsYGmdpQuMuWDzgZRKr(int var1) {
      MioType0431.MioEnum0432 var10000;
      label17: {
         MioType0042 var4 = this.m$$jN47028bjrKKCP1BhDgXnrE1HCQ3u7qQUtSH7ppA2ejumnpQinyiXGioAuZQ08h79UsXO0QGKsgU5uFXfvF5I1g3SbEiP15Xd;
         Boolean var5 = (Boolean)var4.getValue();
         if (!var5) {
            int var6 = (-1246487119 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
            if (!MioType0626.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var6)) {
               var10000 = MioType0431.MioEnum0432.ANY;
               break label17;
            }
         }

         var10000 = MioType0431.MioEnum0432.ENTITY;
      }

      MioType0431.MioEnum0432 var2 = var10000;
      long var14 = System.currentTimeMillis();
      MioType0431.MioEnum0432 var8 = var2;
      MioType0431 var7 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
      float var15 = (float)(var14 - var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8));
      int var9 = ((631403443 + (protectionSeed ^ var1) ^ 23) >>> 10 | (631403443 + (protectionSeed ^ var1) ^ 23) << 22) - (var1 << 16) ^ 13751107;
      float var3 = var15 / Float.intBitsToFloat(var9);
      int var10 = (1164050429 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
      if (var3 >= Float.intBitsToFloat(var10)) {
         return recoveredText$6();
      }

      String var16 = recoveredText$7();
      Object[] var10001 = new Object[1];
      float var11 = var3;
      var10001[0] = var11;
      Object[] var13 = var10001;
      String var12 = var16;
      return var12.formatted(var13);
   }

   private WelcomerModule m$$pOBrFeCA3KKrsAMfjyOjbARzIOTvYnVRViQsM3fm90UHrgQFSmFmYQumzVlwvjcmdsxS8KKjOnSMMcKqDBWcZyJRmUAUgP5UR(int var1) {
      Class<WelcomerModule> var3 = WelcomerModule.class;
      ModuleManager var2 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
      return (WelcomerModule)var2.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var3);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00bf\u00a3E\u0093\u00b4\u00cf\u00dabP!\u00c8nt\u0006\u00c5\u00d0H\u00ef",
         "=E!\u008a\u00c2\u00b6\u00ecz\u0015",
         "\u00f0VY'\u00b8",
         "i:f\u00f8\u0095\u00d5[\u00ef<\u0099\u00f4xI\u00ad\u00a1\u00f4{'\u001d\u00f4ET.\u00a9F\u00d8\u0083\u00c3\u00d2E",
         "\u0007\u00c1P\u00b5n",
         "\u00a8\u001f\u0093",
         "!\u00a0\u0086~\u0014+i\u00c3\u00bd\u00d4?",
         "\u009a\u0097\u00b1\u0019\u00b6"
      };
      g = var0;
      String[] var1 = new String[8];
      h = var1;
      long[] var2 = new long[]{
         8707747617781562541L,
         -4958434464891244954L,
         -4991190956214368268L,
         3568354179143147872L,
         -6338606108073009973L,
         -6316482524583634190L,
         -385410469631124706L,
         5367063189279141169L,
         -133530325743086766L,
         5373220505377153944L,
         -7407105174961585082L,
         -4929591140742928295L,
         4985582082553694240L,
         -2614265491520418135L,
         -7503421895630288340L,
         -8327659540858001813L,
         4384654283594526101L,
         1938275116855463077L,
         -7939639065152963489L,
         -2950557887946506682L,
         1721965622288058121L,
         -2930316711918438125L,
         7228526647305090377L,
         1653585027693466237L,
         -4253399670528843941L,
         2688051772827661405L,
         1663299924202725048L,
         -4835586211459082133L,
         1076863390060022959L,
         -5336931128657675661L,
         -4485819562376011743L,
         -8076931701168202660L,
         4120301444614603433L,
         5529334102226312404L,
         8011368481067286341L,
         -4658596425133919761L,
         -5902786985951856913L,
         1951408495781325003L,
         -2365538994293403087L,
         -2342909052692309726L,
         326144313818095556L,
         -2596391667632293956L,
         7873699061917641909L,
         3664876741902387713L,
         7856323815942485675L,
         4450707059898635564L,
         7922998272337966746L,
         -4955725887108955936L,
         1633116071336168987L,
         -1757706332320278819L,
         -920752308788494839L,
         -1342307720389780485L,
         -7026709757853231716L,
         -339817789906518837L
      };
      m = var2;
      Integer[] var3 = new Integer[54];
      n = var3;
      long[] var4 = new long[]{7698990335078738073L, 2436199954771795099L};
      q = var4;
      Long[] var5 = new Long[2];
      r = var5;
      Object[] var6 = new Object[]{
         "\u000bJD,\u000f\u000b\u0005C\u0003$\b\u0010HBNe_ ^\u001b$r\u000f,\u0001e\u001apT&\u001fk(\u0014\u00160\fA.\u0015U1_L\u0019s\u000eR,\u0018\u0005\t\u001e\u0007\u0011u\u0005\u0000\u0005PUu=%\b\\Q\u001f\u0006\u00035\u0000\u0000Z\u0018q\u000e\u00065Y&\u0007-'\u0015z-7%2-K:)\u0001T\u0000\u001d\u001c\u0004WU\u0004z\u000b\u0016^.2L9\n!",
         int.class,
         "Q!\u001fND\u0018_(XFC\u0003\u0012)\u0015\u0007d;D-ku|-H-sS_\u000e}([zO\u0004z>\bFL\u0002e)PSL\u0007{}Xge\u0015\r-HSg.\u000e0e\u0013X=\b\u001dsM\u001c2q-eGn3Q&G{c\u000fus\u0007gB\u0018X\u0007\u0005Rg8V/b\u0013f\u000e\u000e}FrE Q,\u0006\u0011\u0014",
         "IVXRrzBYI\u001d\u000fbQ^@T",
         "\u0004-_C8N\n$\u0018K?UG%U\n(X0\u001d=\u001e4L%y\u0002hgV\u001f/\u001dv7B::2\u001b\u0014@Q\u001b;T\u0018{\u00070H\u001b#\u00141{\u0013M%E8\u001a;I4x\u000f)\u0014_\u001bW]'\u001dJ\"u\u0011\r7\u001abt\u000ep?H4S,\u00048[\u0015t\u001c\u0011<Gco\u000b+\u0006h\u0004dX\n%]\u0013",
         boolean.class,
         ":F\u001a>JM1I\u000bq7X#S\t2",
         long.class,
         "\u0012x[ \u001b\u000e\u0019wJow\r\u0017uH [",
         "E*Y/\u0012]N%H`z]@*[",
         float.class,
         "I>De\t{G7\u0003m\u000e`\n6N,-!^\u001d\"_PFs\u0014\u001dn$XJnSa/Sko(Q\u0018Agl\u0004l/'\\n\u001ao\u0004s\u001d6.@-PL8(y0&l5\u0019y\u001arA\u000e^`W^f,=n\bN\u0017:%:4W\u00118\u000bK%yi..K.-N5\"d\u0016]u\u0013<c%",
         "j)\u0016!\u000f\u001ad Q)\b\u0001)!\u001ch \u001dB;t*/8j/]~\u000b@ozj<0:qt\t\u0005\u00079o\u0007Z&\":f5\n|_7b{i\u000e16h~Lt0\u0001i\u001f[\u001a+\u001er\u001fr\u0001\u0015-i\u001aS8\u0016;V\"`\u0001\u001e\r7\tj=U7?6S\n3DB\u001b\f4,E45O;\u0011",
         "\u0012\u0006{\u001c|d\u001c\u000f<\u0014{\u007fQ\u000eqUSc:\u0014\u0019\u0017\\F\u0012\u00000Cx>\u0017U\u0007\u0001CD\t[d8tG\u0017(7\u001bQD\u001e\u001agA,I\u001aT\u00043BH\u0010Q!IC\u007f\u001106'X`\n0\u001f<fS\u00115>\u0005eE.\r\r<msO&\u0007\u0000&IG\u0019>7@::4a\t_;L\u001a\"\u0006b/\u0012Gq%]R\u001c9`\u001fAe\u0016\u000b>\u0010}b\n%\f xO\r73Ep~M'\u0016 aO\u0011\u00134\u0001bJ<\u0004\u0018\u0000&b\u000b\u0016\u000fA`:\b\u0000\u000fHBf2 \f;%X\u000bT \u0018Bi\u001a,\u0006\bDS.18?v`%\u0010\u0018\u001eD\u007f,\u0005#\u0002\"<1!<<",
         "2\u0017\rBZYG7\u0006MK\u0016&9\rFOLR",
         ";\u001a25(Z5\u0013u=/Ax\u00128|qb\u0018%h\u0002rT\u0013\u0015%/r\fdMt3\rO<\u000fH\u0016\u0017Ze:T\u001f\tE$\u0018o\u00162\\/2P;(x\f\u000fw-\u001b[n\u0017,+u]\u0012\u0013.\t `\"+Zl\u0000^\u0019\u001cx(\u0007\u0007\f,D\u001d\u0019e\u001f'%\u001e\b~\u0019G*?0M;\u0010{\u0011%",
         "#_)z;\b(P85Z\u0006#[<o",
         ">u\u000fc\u001ez0|Hk\u0019a}}\u0005*2V$UDb<#\u001c}d=\u001bR<tph9-eWEe\u000eD!'VzB{1cIX>P\u001dvGI5Z\u0011'Td5Z\u000bTFd\u0016F quI6B\u0016gH6:\\\u0002rJO=\"awIXAL'@kb\u0010sgE\u0016C;p\u0007)dC6",
         "K\u001d\u0000WM\u0006E\u0014G_J\u001d\b\u0015\n\u001eW\u001bSL\u0019Wg.R\u0019W~}\u0018H>^\\\u0011\u0011_\u0011_\u000f|\u001e\u0010\u001eG^l\u0005S\"k]E(J\u001b@MV\u0019M>l@t\u0007\u0011MZ~]3B:xiF#B>W@V\u0018sM{WK\u001e\u0015-^kl\u0007j3JRC\u0007p>@[H3w\u001az`B",
         void.class,
         "{L6r;[uEqz<@8D<;\u0000\u0001FmlLcpXQKu\u001e\f\\\u0011o/a|lz+K=`P]++\u0019zsKWka@uXHx NcDYG\u001a~WzWz3YUa)LkY~O@F\u001fXb\u007f\u007fG0\u0003t\\uh\u0003Er~ZS7gw{wr\u0011\u0007oz(V\b",
         "\u0004\u000fQ\u00015\t\u000f\u0000@NX\t\u000f\u001dT",
         "\u0014yK/ch\u001ap\f'dsWqAfKWJ-'\u0004be+$+\u0007:d\u0017K\u001c*d4\f%\u0011\u000e]d5p\u0007\u0010nkLt.tpI\u0017p\u0001:>S:s\u00070?12s\u001d&dl1Q+\u0010drA)\u0014%@2\u001aWR\u0012?7\bOR\bIwA]\n\u0003Xt!h\b\u0001o3Np]\u0014R",
         "h*I\u0000^~h*^\\Rqra^BRdu\u0010\u000e\u001f\u0003",
         "p \u0016\u001aH\u0018{/\u0007U+\u0015n)",
         "R=:\u001fu\u0004\u00131b\u0015\u0004\b\u0013&xBb\u001f2=gBA\u0002\n8cT\u0004^\f3;^m\u000f^-n/",
         "\tq45,u\u0006!3iJd\u000b,Yd+a\u000e\u007f=fsg\u001b@0l&dX$24 qg",
         "+\u0006e'\u001dYg\u0001~$cV\u007f\u001fe4$F\u0016@\u007f'[Yu\u001ee2\b(+\u0006e'\u001dYg\u0001~$c",
         "\nN\u0007\u0002s\u007fY\bW[B \b\tW].\u0012\\H\u000b\u0000B~\u0002\u000b\u000fK! \u0018\u001e\\:",
         "`\u001a-\u0001EZ,\u001d6\u0002;A:\u00004\u0012RM\u0003\u000e4\u0002V+f\u0000.GJH8\u001a;\u0014;",
         "\u0000\u0018\u0010{2D\\\u0015G\u001fo\u0005M\u00100Upg\f#>$Ij\u001b\u0013>ZdK\u0010/\u0015uCs\u0013)0Ctx\u00076-Akp\u001a-Lqo\u0018Y57eep/3\u0012Qox8\u0015\u0012mTM\u001e\u0016\u0015toE\u001a\u0018,/Ij\u0003/\u0011DOl\n+\u000eS@v\n:\u0006]PL<!*pR\u0014<2w&`I\u0002\u0010\u001dtgP\u0003hNx2K\u001bXKusXa",
         "w#r\u0012tz9>=\u000e\u000b*/<\b\nw0\u0015'\f\u000fl\"5@{\u0001k(1*)\u0006r)I\u007fz\u00005wu \u007f\u000egK",
         "\u001e\u0010Q%i\u001b\nPY8\tB^\u0007Gyr\u0018\u0012a@:Og\n\u0012Z\u001bH`(mj#Tj,\u0017PxR_+Q]\u0000RG)g~?iA\u0002{v*X\u0018\u0019ne\u00191X\u0019h\u0001\u0018M\u007f;LB\u0003tX\u000ePY\u001dPj8tb.EVKR|'eF\u0003HK!wU=a^\u00078E q\u0000E6\u001f\u0019\u0015\u0006yi\u001a\u0017G:",
         "\tR(^=$U_\u007f:`eDL\nv}wVF?K\\\u0015\u0004e\u0011\\u\u00078X,CAr\u0019r-{\\\u0010\u0001a(^:\f\u000bn&\u0006Hv4\u001fvUY\u00115\u0018\u0004fL\u000f\ro6[8*4\u0019\u0001qtw,m\"{C+\u0018\u001dwXH\f\u0013X$dY\u0000&\u001ev}wqP_psC\u0005\u000f~O\u0000f.\tR,\u0000l$\u000b\"",
         "yTh)\u0016\u000e)Ianp\u00028\u0015kP<\u001f*\u0007ae\u0001>HUBK\u0016\u0017Zi\u007fv\t#/HUw1>MPFr\u0014XQZI|L*+e8,\u001f;Ld?^,.R\\Hl\u0011Zwe>[;\u0016*}Jx1!vI:-\u0012*QB\u007f~.;]w9,7\u0015,\u0001x*9!X^Y\u0015\u001eY-A;r\f\u001frR\u0005{A\n,_}t\u0011\rp9",
         "^\u0016\u007fi\u0018PW\\k4zsp\u001cB\u0003\u001bJ[\u0007.\bG\u0018J$L\u0016Exm\u0003w)\u001f\u0019\t$t \u000b\u0019m$)23zE:Co\u0005x})z9\u0007EvZyn4Lz\u0003\\(6[m\u000bN\u000e\"Zk4\"\u0018>Dt[q(\bO\b't\u000f*gZ]B\t:J~#ck:QT(SRGC[]b;\u0016\u0011E\b\u0013k\u0010AW\u001cy9\u0017XVd",
         "K;\u0016L!O_{\u001eQA\u0016\u000b,\u0004W \u0017KG\u001cA\u0003\rbL9Q%\u0003KJ9B\u00184u0@|\u000b1^R7F--_A\u001a\u001c\u007f/kK\u001aR:3Z^1b\u000fB}d#i\r(\u001d^6r#\u0001\u007fc&O\fN_`9\u0010\u0013\u0014[B\u0013\u0015\r(YD3}\u00019a}<|+\u001cEj\u0014,z\u0014Y8\fO$\u000eLk}\u0015+\u0013Dx\u0017G,\nE\u0000\u0011@p\u0018We\u0000Oy\u0012'",
         "[ \u00140nW\u00066\u000b#\u0004[Hs:.~X\u0006\u0003<<BqUcHsIZ\b\u0003;,Z\u0007\u000e5\u0015\nDu\u000eo\u000b*?U\u001ef;vt@*?-.eQ'c\u0010\u0001][$\u001cA\u0012j\u0001\t\u0006+\u001cH_\n\u0005\u000b\fxx).\u0000\u0011?\\T\u0003*\te_\u0019\u001f\u0010\u001eXG[\u0018>\u0003\\X\b\u0001=N=T\u0004<\t$oS\u001d=quc@\\.\u0012+yU\u000f_",
         "5|@,W!4sIr*x3j8\u007fHrckQ.\u001al6\u001a\u0005 E$+sTr[qZ'Z-\u0013l3v\b3F\u001d",
         ".bGyoZyeO#\n^24x\u0002[PL%B\u001elZ~{M\"kFPI}'FABv\u0018/w\u0001RS}>F]fq\\=Cpq]]ykGcJ\u001c?3DuJ\u0015\u001do~UIfzQG!eE\u001d`VYCU\u001bZbD}b)iie]C\u001bv`pf_}5}TyaB;\u0006#uCscVn\u007f$\u007fhT'iM.:Jr\u0018",
         "\u001erJ^2\u0014\u001b\u007f\u000bMHA\u000b9\bM/XkM7N\n|]H4br\u0019~O\rU\u0016U~y\r}\u0017KMy.~6\u0018K_\u0013u\u0002t\\uIm0OH[\u001dX4Zeu\u0017Eu^aiO\u00075\u001e[MHc0i_nHs\f_Mi\u0017Q&nc|/\u0006\ru\u001a*\u001fG%JVX <sM^d\u000fS4\u0015\\yr\u0007/Z\u001fd\u0011Y5OL\u0015",
         "%8i%y]%2c'\tPx!k-uBr7\u000e-1W{6h%4\u0006s[4'n_o84-d]\u001f",
         "87VZX^d:\u0001>\u0005\u001fu#zG>\u000f&zZD\rh\u0015\u0016^_\nk0\u000b\fy\t\u0002\u0002\u0001oQ\u001dz\u001b5k|\u0006Zg\u0002ul\u0005Af\u0017\u0001][Y0\bmWQh3\u0004\r\u0001?x\t8P^9\t\u001d7wP\u0012Ia\u0016K_\u0005U>\tJo/V5?hC%N\u0006\u000bCQ2i\u001a=1\u0007\nS:?[U\rJ;G\u000b]\u0007R)$\u000bW\rPY",
         "Xj\u0018T^(\u0016wWH!g\u000fmU@fwf6\u0010F\u001f%Zi\u0015HM\u0019Xj\u0018T^(\u0016wWH!",
         "\u0019[\u001d=ki\u001b\u0003\u001b(Tb\u001dF/=0p\u001d:\u001b>+v\u0013\u0002\u0014h:lp"
      };
      w = var6;
      String[] var7 = new String[45];
      var7[1] = "java/lang/Integer";
      var7[5] = "java/lang/Boolean";
      var7[7] = "java/lang/Long";
      var7[10] = "java/lang/Float";
      var7[19] = "java/lang/Void";
      x = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Lag'O'Meter";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "lag";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "lagometer";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Folia";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Color";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Server is not responding for \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "more than an hour.";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "%.1fs";
   }
}
