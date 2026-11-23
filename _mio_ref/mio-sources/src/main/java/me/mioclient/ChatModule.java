package me.mioclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.crash.CrashException;

public class ChatModule extends MioType1768 {
   private static int protectionSeed = 1258212150;
   private static final String g = "Chat";
   private static final long[] h;
   private static final Integer[] m;
   private static final long[] n;
   private static final Long[] q;
   private static final Object[] r;
   private static final String[] w;

   public ChatModule() {
      super(g);
      MioType1372 var1 = new MioType1372(this);
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
   }

   public float m$$AnPeJN5MdODsFLsnLqPf3m0rEtq7H8VPr1nnrSVFnUbDvVmIIzGosbUZbvfolDqgS6kWn6EPeOzf2hEGrC2uc9Ya3y9w2H5Te(int var1) {
      if (this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
            .m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo()
         == null) {
         return 0.0F;
      }

      MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var6 = var5.getWindow();
      float var2 = var6.getScaledHeight();
      int var8 = ((-36243542 + var1 >>> 15 | -36243542 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      ChatModule var7 = this;
      float var3 = var7.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(var8);
      int var9 = (((-1670508061 ^ var1 + 3) + 18 >>> 18 | (-1670508061 ^ var1 + 3) + 18 << 14) ^ protectionSeed) - 3;
      float var4 = var2 - Float.intBitsToFloat(var9);
      float var10000 = (
            this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
                  .m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
               - var4
         )
         / var3;
      int var11 = ((-1867065601 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      ChatModule var10 = this;
      return var10000 + var10.m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK(var11);
   }

   public float m$$5Yo6qvfWNQe5By63Ak5y31gNqlZZwlXnTQYDUHDfkz3bUrpIHSnVrPNFBM1wlbHSvBt5SNJMX7DvOClCSlLYy97Ep6Pwv7Lig(int var1) {
      if (this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
            .m$$28CpJ1c1xQM1V3BjvJQAwCpxrYQOiaFiaUMG00eAF9oH9ur2AuSRzXOcsIEpuoVnZG8BVtwciZBEaAw1TL33woAWPEdBjJnoo()
         == null) {
         return 0.0F;
      }

      int var4 = ((-2066822807 + (protectionSeed ^ var1) ^ 25) >>> 10 | (-2066822807 + (protectionSeed ^ var1) ^ 25) << 22) - (var1 << 12) ^ 153590;
      ChatModule var3 = this;
      float var2 = var3.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(var4);
      return this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB
            .m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd()
         / var2;
   }

   private float m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(int var1) {
      GameOptions var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      SimpleOption var3 = var2.getChatScale();
      Double var4 = (Double)var3.getValue();
      return var4.floatValue();
   }

   private float m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK(int var1) {
      GameOptions var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      SimpleOption var3 = var2.getChatHeightUnfocused();
      Double var4 = (Double)var3.getValue();
      double var5 = var4.floatValue();
      return ChatHud.getHeight(var5);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1) {
      super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
   }

   @Override
   public float[] m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW() {
      float[] var10000 = new float[2];
      GameOptions var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      SimpleOption var2 = var1.getChatWidth();
      Double var3 = (Double)var2.getValue();
      float var10003 = var3.floatValue();
      int var4 = 1133248512;
      var10003 *= 280.0F;
      int var5 = 1109393408;
      var10003 += 40.0F;
      int var6 = 1094713344;
      int var8 = 342504148;
      ChatModule var7 = this;
      var10000[0] = var10003 + 12.0F * var7.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(var8);
      int var10 = 1794256315;
      ChatModule var9 = this;
      var10003 = var9.m$$Fjwhiq4CGQTtgSRpLM5UoNcKu9xIkx6rSG6MAPhcoHQSHkUNSRujqqUXa3erBRyFhnxmnVWSDx36LMDvwVg85nXAZxYtDXqRK(var10);
      int var12 = 342504148;
      ChatModule var11 = this;
      var10000[1] = var10003 * var11.m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(var12);
      return var10000;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -574989409234591001L,
         -7489577838890661353L,
         7570551941276247188L,
         268530262987483694L,
         -8435678928061803280L,
         6202810849006821586L,
         1588255973085057790L,
         1008123611610583634L,
         2978985412909742768L,
         -5141297334334307523L,
         -3973862193273934667L,
         1709909504863763337L,
         268025341581762617L,
         5653897061227048975L,
         -6359888695176859518L,
         4508132391239994439L,
         1889739425885417595L,
         7663950914314468232L,
         -2391898966914316971L,
         -7188813304972400745L,
         7088674303024867619L,
         4195998607850832874L,
         2603525443799538911L,
         -409036688336260711L,
         2080318597535645414L,
         2931000871728296112L,
         -517818377476633324L,
         -8592060646374755830L,
         -3562741037271674538L,
         5059876478586711963L,
         8611565137998122802L,
         5879763717031927063L,
         1728212785247858859L,
         6351087929564427305L,
         -7425129524635483142L,
         -1590552125952739351L,
         -7946700310262767628L,
         6430344846902122781L,
         -7974690528578107472L,
         -3043175422612048636L,
         -2490608688834072142L,
         7579746383849355275L,
         -6734305381437920505L,
         6037797319914872704L,
         5326467160974824981L
      };
      h = var0;
      Integer[] var1 = new Integer[45];
      m = var1;
      long[] var2 = new long[]{2274654797545259439L, -6309684115778537406L, 7650401478612644809L};
      n = var2;
      Long[] var3 = new Long[3];
      q = var3;
      Object[] var4 = new Object[]{
         "DA)R^hON8\u001d4k[B3V",
         float.class,
         ";QNE\u0010~;QY\u0019\u001cq!\u001aY\u0007\u001cd&k\tZH",
         "\t\u001e\t<\u0019Y\t\u001e\u001e`\u0015V\u0013U\u001e~\u0015C\u0014$J#C\u0002",
         "P\u0001y(OmP\u0001ntCbJJnjCwM;>5\u001a",
         double.class,
         int.class,
         "\u001dO.\u0016\u001a+\u0016@?Y{%\u001dK;\u0003",
         "\u0018N\u001a\u001f\u0017-\u0018N\rC\u001b\"\u0002\u0005\r]\u001b7\u0005t_\u0001Nu",
         "vT\u0001YtTx]FQsO5\\\u000b\u0010N\u0003VrigTj\\}{D,UBP^\u0006T\u0003)g\u007fSGN}F\u001eQx_v[\u0019CSth\u0000\u0018{eZ*\u007fM^,nsENUIVr\tm_xHHZD\u0004t\u0003/\u0002du/jJb_z+_BAgXjCSE\u001evDyHtVmZ",
         "l\fg\u001aP/g\u0003vU8/i\fe",
         "_Bza4\u000f_Bm=8\u0000E\tm#8\u0015Bx=~i",
         "H\u000f*hV\u0006F\u0006m`Q\u001d\u000b\u0007 !z*R/ait_j\u0007A6S.J\u000eUcqQ\u0013-`nF8W]sq\n\u0007G\u0019lSv,k\fbB}&g]qo}&}.co^:V\u000bPB~>`\u001dm=r t\boDu^\u0017\rlS\t0Q:NiX\u000f\u0011?3Hs\fqSAH~",
         long.class,
         "\u0002U]DIw[M^\u001fq#VJ\u0007\u001f\u001d\u0011\u0007\u000fW@HF\u0001N^\u0015\u0014z^\u0007\u0001\u0003q",
         "uT\u00015[Uy\t\f4<L%L\r9P~t\rUd<\u00152\u000f\u00167\u0002\u0015sR\u000f^",
         "{<9h?\u0014!a0\u00100\u0010~5=N7\u0010d1Al!\fvb-t8\u000e\u0019",
         "%a,@\nCg.1\u0019f_72\u0007\u001c\u0019Zzgu5)cGb&%<B_[t#\u0001|p]4O\u0016{xnw\u0004=u%[\u0000&\u0006Q|^\u0010%&YFX\u0012$\u001bXbg\u0014.\u000f\u0001vd\u0003$\u0017t{x9\u001b\u0000dDE\u0005\u000e]\u0004_[\u0005\u0000\u0019dt.t\u00186sIn\u0018\u0002*jbD\n~Z@$e @Z\u0001y|I\u0002\u0019Bt %\u001a\u0000@\u001b",
         "$u{+>xwssiWry`~2;@.& el\u0017)xr>0k%%\u007f?W",
         "N (;(\u001c\u000fd(-X\u0019\u0018cx04+L/!gXG\u0013yc)'\u0007\u0012/eWd\u0006JdqidG\u0017}\u0018",
         "jZP\u0010L3nU\u0002\u001d+-2T+\u000eW7\bO/\u000bL%((]\u0015\u00147=\u0016]TI.TT\u001e\u0017Dr8L\u0007\u0015+",
         "\u001b arH#Yo|+$?\tsUvo;\u0014\u000ef>d\u001eD\u0018XrT\u0018d\u001fN=\u001e\nA\"X!\u001b\u001fLfd\u0001\u001b\u0017O\u0003Uqz\u0002\u007f=I%^:k=x<h\u001d\u001aoE U'N\"`\u0011E\u001e{/_\u001cx\nU\u001c^)i\be\r|\u0011djI\u001bJ}I\u0001I/D%M\u001cI\u0001<L\u0018 \u001a$mr\u0018aG=\u00040[\"Jah(B %",
         "G\u000fP\u00060i\u0018F\u000f\u0010U0\u0010\u000b\t\f9\u0002ANVVnU@L\u0018\u0012klA\u0006U\u0014U",
         "\u000e\u000301\u0002GT\u0001c:`sz\u0001\u0002[\u0001JQ\u001anP]\u0018@9\fN_xg\u001e7q\u0005\u0019\u000394x\u0011\u0019g9ij)zO'\u00037\u001fxw4:a\u001dE|G96.Lp\u001e\u001cp,[g\u0016\u000eV8Za)b@$D~F1p\u0012O\u0002:4W0gP@\u0002Q Jt>#3 Q^5\u0013\nQ\u001fU\u0016+:\u0011KN\u001aS6\u001a\u001eE\u0010m6[C\\y",
         "^l\u001eRfA\u0007t\u001d\t^\u0015\nsD\t2'[5\u0019Sbp]w\u001d\u0003;L\u0002>B\u0015^",
         "MU\u0011\u0006&?\u0014M\u0012]\u001ek\u0019JK]rYH\f\u0016\u0007 \u000eNN\u0012W{2\u0011\u0007MA\u001e"
      };
      r = var4;
      String[] var5 = new String[26];
      var5[1] = "java/lang/Float";
      var5[5] = "java/lang/Double";
      var5[6] = "java/lang/Integer";
      var5[13] = "java/lang/Long";
      w = var5;
   }
}
