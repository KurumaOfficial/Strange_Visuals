package me.mioclient;

import me.mioclient.mixin.MioContract1816;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;

public final class MioType1493 implements MioContract1416 {
   private final MioType0626 m$$fiEFj1A8r0gBKISUUMRXmmm3J58UVtyn9HmTg4lrt2ntYXhYTvr470pxFmPwoN2Rl0LidCNr9z0OlVHk7AWLD4Njdj21t63My;
   private static int protectionSeed = 384227586;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType1493(MioType0626 var1) {
      this.m$$fiEFj1A8r0gBKISUUMRXmmm3J58UVtyn9HmTg4lrt2ntYXhYTvr470pxFmPwoN2Rl0LidCNr9z0OlVHk7AWLD4Njdj21t63My = var1;
   }

   public Vec2f m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec2f var1) {
      int var2 = 1544213453;
      if (MioType0684.m$$ZnTxgT3x2u3ZKnZFztYUzSSKykLWIIPF99xQEq9MdDgUo4UYH47QtQk1v2T3uiEaGhd1C1ZTmMZ6rNvMTQ6Lqq0fCtT4nSdnd(var2)) {
         int var3 = 1278209335;
         MioContract0627 var4 = MioType0684.m$$0Y2KlTjiZweEQlNQw7lwjSQv7AcANYj1LCWaSKXPbTEfYDzHkyjFlLvkmjSptWmXGHez7L0kHOr002NBNyYrmmBThiZKAs6tv(var3);
         if (var4.olderEq_1_21_4()) {
            return ((MioContract1816)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player)
               .mio$applyMovementSpeedFactors(var1);
         }
      }

      Vec2f var5 = var1;
      return var5.normalize();
   }

   public MioEnum1189 m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(float var1, float var2, int var3) {
      float var8 = var2;
      float var7 = var1;
      double var4 = MathHelper.subtractAngles(var7, var8);
      double var10000 = (var4 + MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu)
         % MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu;
      long var9 = 4631530004285489152L;
      double var11 = var10000 / 45.0;
      int var14 = (int)Math.round(var11);
      int var13 = ((-2002122384 + (protectionSeed - var3) >>> 6 | -2002122384 + (protectionSeed - var3) << 26) ^ protectionSeed + var3) - var3;
      int var6 = var14 % (Integer.reverseBytes(var13) ^ protectionSeed);
      return MioEnum1189.values()[var6];
   }

   public void m$$DnLgBo4ibnI5VsENxDuVUzJvnpo3LqC711ocujKXyCzFZuALWHYkQ0XitdrgGhCdRx2IspBDupJSIVqqggw2LhWyOYq3edF3f(int var1) {
      float var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastRenderYaw;
      float var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastRenderPitch;
      float var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.renderPitch;
      float var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.renderYaw;
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var6.tickMovementInput();
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastRenderYaw = var2;
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastRenderPitch = var3;
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.renderPitch = var4;
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.renderYaw = var5;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -2845146642981877839L,
         491803242705006416L,
         7243169081340811281L,
         -959908076356549814L,
         -8274882835266597092L,
         -5884701617959342274L,
         -2894522787673037358L,
         -1522696563242203257L,
         8222958503334405920L,
         -27080245929983834L,
         -2037779112742678562L,
         -7909893316127878539L
      };
      c = var0;
      Integer[] var1 = new Integer[12];
      d = var1;
      long[] var2 = new long[]{2919465794952718243L, 8944057015119262596L};
      e = var2;
      Long[] var3 = new Long[2];
      f = var3;
      Object[] var4 = new Object[]{
         "\u0017'c\u0007\b\u0014\u0019.$\u000f\u000f\u000fT/iN$8\r\u0007(\u0006*M5/\bY\r<\u0015&\u001c\f/CL\u0005)\u0001\u0018*\bu:\u001eT\u0015\u00181%<(>4$+-#48u8\u0000#4\"\u0006*\u0000\u0000(\t#\u0019- ,?5$R,2+ &++LH%%<W\"\u000e\u0012\u0007\u0006\u0006\u001dN\u0017z'-\u001e.{\b' ",
         long.class,
         int.class,
         "iz\u001eYJ:iz\t\u0005F5s1\t\u001bF t@]C\u0011",
         void.class,
         "XjUn) Vc\u0012f.;\u001bb_'\u000e#AFBk86\u0003\\\u000bGw\u0001vw2I\u0014\fl:\u000fB,\u001ct]\u001ci\u0011\u0015xX\u000fR)\u001aFA\u0016Y\u0019{yZ:Fv7[cHh!)zN\fR8\u0017[i/i)}Y{/{\u0003}@7.;\u0001}a}LIp\u0017P[\ngx+C8(@\u001a",
         "kv{\f\"\"e\u007f<\u0004%9(~qE\u0006us|`\f\u0007\u0005cf\u0010\u0014}~bv2\n\u0007,Ku\u0013\u0013\"\u000fG^<\u0002>zPt\u0016\u0003>+oef\u0015\u0012\u0007lX\u0016\u0014\r\u001bIwc+\u000e|2km\u0002\u0004t\\wm\u0007~}7j\u001f\u000b\u001e\u0006j^e\u0013\u001c\bs\u007f\u0019X2}mp#&\u0019\u0018Du\u000f\u001b\u0001",
         boolean.class,
         "t7\u001f\u001dT|t7\bAXsn|\b_Xfi\rY\u0007\b",
         "f\u0007I?o2m\bXp\f?x\u000e",
         double.class,
         "_DeV_#_Dr\nS,E\u000fr\u0014S9B~\"M\u0001x",
         float.class,
         "7\u0005q<q\t9\f64v\u0012t\r{u\u007f7\u0003Q;\u000b\u007f_0\t\u0005\bB\u0015*\r'5-#\u0014Q\u000e\u0019\\)>(i\u0003TU)\u0018,\u001fP\u00071W\fbm\u0013o\u001a\u0011\"L\u0012b\u0012)\u0000w\u001314;eI(n\u0019\u0016bh.\u001e1\fis\u000b\n*\u00142\\\u0014+\u0004()J15(7\u0010O\u0003k:\b;~",
         "\n\t<?,_8*26kW?1\u007f7&\u00166\u0014\bkfh6|;3Xk\u000b6!7zVd\u0000\u001fkSz\u0015\n5\u00124`\u001dv\"\"q|\u0019$:mQ\u0001$0d LA\u00051i(tc>0:\u000ef\u0006\u0000\u000be#K\u0001!\r\u0015\u000bQ\n:(\u0001\u0010IQ\u00157 >uJ\u0003\u0012>\u0012js\u0006 `\u0000UX7~",
         "\u000e{G'%Y\u0005tVhOZ\u0011x]#",
         "kNGk\fS`AV$kQuJVoP",
         "\u0011SS\u0007\u001e0\u001a\\BH\u007f>\u0011WF\u0012",
         "\u0012A\u0018ln0U\u0011\u0016*\f9E\\\u0019q`\u000b\u0016\u001eC&6\\\u0012]Ix4&X\\\u0015'\f",
         "\u0018>\u0006\nI/_:\u0013\b1&\u000fqN\"\u000b\u0000G\u0001\u0014\u0012c<N\u0010/\u0017w\u001a\\b\u0012\fS\u0018z#I:Z\ne\f\u0014Ju\b|4-0a\u001bI\u0001;\u001d`\u000fQ\u001d\u0015\u0002S\rG\u0019\b\u0010T!x%\n,T\u0013l\u001d\u001b\u0001\u000e\u0007\u001b>64K{\u001bg09w2r'\u0013\u0016{\u001fC<$0x8\u001d!\bs\b'BaMJL(F7vO\u0000{B?\u000e\u0002T$Z]",
         "A%rQX@\u001b5}P1X\u00186*\u00051\u001c\rp7\u0019IC\u0006)7iH]\u00001<\u0016\bGCK",
         "\u000bH\u0012&U4\fV\u0013,61YJN9Z\u0003\r\u000b\u0015n\u000fT\u0004ZR1\u000bl^HR'6dXJAc\u000e>JJW^\u00068HY\u0013f\\*HO.",
         "m\u007fF;`G2pBa\u0019K5rFjb5mg[8%Od+\u0000{\u0019",
         "t\u001e^=w[f\u0010\u0014p\nGz\u0016J\u0006k_f,B\u0000m^w\u0014HLs\\b\nU33F!p\u001b>1Xm\bD5hX\u001d",
         "iuK<\u0000A.q^>xH~:i#$]=J\u00005BPiDx#*c jj\u0018\nv\tUJ&<r\u0013Wc\u000bI\u001c\"Ov<Ih>ZT\u0018\u001f\u0011\u000fG{yGt.OX|\u0006\u0017\u000e-F$5D\u001dvW|3\u0014\u0000J^\u0000*\u0013(PE\u0000$tlRB<@C\u0019jgy\u001ev>pWEAI3*\u0000|\u0005F7|;xGR1x\u0004\"GU-\u0016",
         "Q\u0018I8\u001e4\u0011\u0013\u00159\"o\u0001\u0002NgN]WC\u00130\u001b\nQ\u0018I8\u001e4\u0011\u0013\u00159\"",
         "\u0010&q\r7K\u001f0sk^f\b\nK\ngM\u0013f@V5\\0\u0004^TU{\u0017?a\u000e4\u001f0<h\u001a4{0az\"WS.\u000b'\u0014Uk=2q\u0016h`N1&%al\u0017\u0014`'v{\u001f\u0006F3w} jP/ibO9`\u0019b\u001e3<G;JLI\nA+gh7+#+|B<\u001b\u001a\u0012s]\n+eRi\u001epb~\n0\u0019I&q\u000ef\"",
         "6rCr$D{&\u001cjF[n/\u0016i\u000bE]z,)\u007fk6CF,9_d|\u001c,>C\n",
         "#&\u000e\u0013l+3#\u000f\u0004\u001dl$<Z\u0003f{\u00033K\u0014f\u0016p&VE&/4)R\u0013\u001d/-#\u000bB$k\"']y"
      };
      g = var4;
      String[] var5 = new String[29];
      var5[1] = "java/lang/Long";
      var5[2] = "java/lang/Integer";
      var5[4] = "java/lang/Void";
      var5[7] = "java/lang/Boolean";
      var5[10] = "java/lang/Double";
      var5[12] = "java/lang/Float";
      h = var5;
   }
}
