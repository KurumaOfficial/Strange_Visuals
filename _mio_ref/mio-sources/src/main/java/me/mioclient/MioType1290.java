package me.mioclient;

import java.awt.Color;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.crash.CrashException;

public final class MioType1290 implements MioContract1416 {
   private static IRCModule m$$OQ429uFs6YfZRAjEt3ONN1pOSUaHNUe659Wkaqm7w9VIuzxZQM9HKMtSbav6J7jh9TOCloJrCJDnY9DTiYNDCDYUqkXwB1d9g;
   private final MioType1456 m$$ZYRL5c4Rj2p6R6b0oWggMJokOph9Y0RrbOQsKIDGWY3ZUZ9DsNQ4un2qHrSfBH18psd3zFt9sY7hG2LCPK6TlvwNJ44TIvsCi = new MioType1456();
   private final HUDModule m$$VYaI0CQbtllTBalatniyf17kYALDbb7G681DSsxj0F85P6TvdZvIJFEhNemLZYW5hqO7XMxQeQxsk6fhds1CDbrhQmle0p2qN;
   private static int protectionSeed = -1495387685;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   MioType1290(HUDModule var1) {
      this.m$$VYaI0CQbtllTBalatniyf17kYALDbb7G681DSsxj0F85P6TvdZvIJFEhNemLZYW5hqO7XMxQeQxsk6fhds1CDbrhQmle0p2qN = var1;
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1643.MioType1644 var1) {
      MioType1456 var10000 = this.m$$ZYRL5c4Rj2p6R6b0oWggMJokOph9Y0RrbOQsKIDGWY3ZUZ9DsNQ4un2qHrSfBH18psd3zFt9sY7hG2LCPK6TlvwNJ44TIvsCi;
      int var10 = -858558791;
      MioType1290 var9 = this;
      boolean var10001 = var9.m$$d9bGLaCFwOdhIcdZkU2f7ZYo4ZUFiEpKe24NXtxdxOqhZsEvkEVuFilFIdVPZPcyqnWv3XgVEG64eFcTdBI9h3tMAtjJshxVr(var10);
      long var13 = 250L;
      boolean var12 = var10001;
      MioType1456 var11 = var10000;
      var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13);
      int var16 = -87863182;
      MioType1456 var15 = this.m$$ZYRL5c4Rj2p6R6b0oWggMJokOph9Y0RrbOQsKIDGWY3ZUZ9DsNQ4un2qHrSfBH18psd3zFt9sY7hG2LCPK6TlvwNJ44TIvsCi;
      float var38 = var15.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var16);
      int var17 = 1069547520;
      float var2 = var38 * 1.5F;
      MioType0150 var18 = this.m$$VYaI0CQbtllTBalatniyf17kYALDbb7G681DSsxj0F85P6TvdZvIJFEhNemLZYW5hqO7XMxQeQxsk6fhds1CDbrhQmle0p2qN.m$$ew3pK6FsDz0RGUZgDW5t6fLdNPKOVZDLcpwFOiqcAdGCMAUXYa7okHZZhLvzZb8ZsGkizfoCnqJfqjvqoz9gGbzcK9AV2cngQ;
      float var3 = var18.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD();
      MinecraftClient var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var20 = var19.getWindow();
      float var4 = var20.getScaledWidth();
      MinecraftClient var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var22 = var21.getWindow();
      float var5 = var22.getScaledHeight();
      int var24 = Integer.MIN_VALUE;
      GameOptions var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      int var6 = var23.getTextBackgroundColor(var24);
      Color var7 = new Color(var6, true);
      int var25 = 1094713344;
      var7 = MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var7, var3 / 12.0F);
      MioType1643.MioType1644 var26 = var1;
      MatrixStack var39 = var26.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
      int var27 = 1073741824;
      int var28 = 1073741824;
      float var10002 = var5 - 2.0F - var3;
      int var29 = 1073741824;
      float var10003 = var4 - 2.0F;
      int var30 = 1073741824;
      MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
         var39, 2.0F, var10002, var10003, var5 - 2.0F, var7
      );
      if (var2 > 0.0F) {
         MioType0042 var31 = UIModule.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc.m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut;
         Color var8 = MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            (Color)var31.getValue(), var2
         );
         MioType1643.MioType1644 var32 = var1;
         MatrixStack var40 = var32.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
         int var33 = 1065353216;
         int var34 = 1077936128;
         var10002 = var5 - 3.0F - var3;
         int var35 = 1073741824;
         var10003 = var4 - 2.0F;
         int var36 = 1073741824;
         MioType0235.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
            var40, 1.0F, var10002, var10003, var5 - 2.0F, var8
         );
      }
   }

   private boolean m$$d9bGLaCFwOdhIcdZkU2f7ZYo4ZUFiEpKe24NXtxdxOqhZsEvkEVuFilFIdVPZPcyqnWv3XgVEG64eFcTdBI9h3tMAtjJshxVr(int var1) {
      MioType0956 var10000 = MioClient.m$$LbrtKKDYiKU81wyRniIHzTFiJ5FEJFwPQ7dAxkF5GbdL2DTDJ9EdO7D2G5CApJAOmfpOdRS4HrYzV1wIenEmZzPyCcbLk10wg;
      int var4 = 1934552250;
      int var10001 = (Integer.reverseBytes(var4) ^ var1 - 37) + 43 << 16;
      int var5 = 1934552250;
      int var6 = (var10001 | (Integer.reverseBytes(var5) ^ var1 - 37) + 43 >>> 16) ^ -1495387644;
      int var8 = Integer.reverse(var6) - 37;
      MioType0956 var7 = var10000;
      if (var7.m$$tvoZyXLqSszl5ZKFI4LaDbz5GR0JgZWF1J2lRlWWRuqI7hx7fyQdVaOFfu7rvhr05pYm4mKfa6TdQvXFC812R7gXNcU4DPIWH(var8)
         == (1146988049 - (1495387684 | var1) ^ var1 >>> 1)) {
         return false;
      }

      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof ChatScreen var2) {
         TextFieldWidget var9 = var2.chatField;
         String var19 = var9.getText();
         IRCModule var10 = (IRCModule)NativeBridge.module(IRCModule.class);
         if (var10.isToggled()) {
            MioType0042 var11 = ((IRCModule)NativeBridge.module(IRCModule.class)).m$$6iy82vaqka55oUkZ8bv6e8O3aZURLJkG95Rrh6SDOhcMy1bW676YpuYno9iOb6kEblyeb1SDyVJrUwThMwSWdRPhMgfFiv3Bt;
            Boolean var12 = (Boolean)var11.getValue();
            if (var12) {
               MioType0042 var13 = ((IRCModule)NativeBridge.module(IRCModule.class)).m$$ONVduXk04qBfjKvnRc1T41uww8JFLodhCDocvfD5StoyhbbVv2KcaIVdItsFguZ5jjbMLvycKMwkxssmu5GRf4GJBYhHbCuug;
               String var15 = (String)var13.getValue();
               String var14 = var19;
               if (var14.startsWith(var15)) {
                  return true;
               }
            }
         }

         int var16 = (1036633836 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
         String var18 = MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var16);
         String var17 = var19;
         return var17.startsWith(var18);
      } else {
         return false;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -7020878959529652154L,
         -3277733616016275587L,
         772221021499965532L,
         2427034022803458475L,
         4480787268026047025L,
         -7797449626632133014L,
         -4230018180265125505L,
         2589164286412878144L,
         513745538226728812L,
         5318348579701760351L,
         4098138703026944654L,
         -1540142668874553341L,
         -4501297714361700843L,
         6962293446480645222L,
         8298062123445201283L,
         -7993321858428029932L,
         2348904294228126104L,
         -6315898983550563031L,
         -8903088158535423137L,
         -1350606246393560972L,
         -3080293483192837700L,
         6126435991289512236L,
         -1263058545247193044L,
         5076244593267035578L,
         -3919903493850937884L,
         8867135268699083579L,
         -7140458791415989833L,
         7793604408060455074L,
         6101980575762138121L,
         -4252520722848235698L,
         -8987668040690899537L,
         1949945395022627658L,
         3874815523456861670L,
         8294706906206262861L,
         395594168275645339L,
         9221491834198480114L,
         451031221437835861L,
         -321347364278506203L,
         -2316031673034668108L,
         7551857936658691174L,
         -5064850885411523047L,
         -1166600390006374597L,
         -104190726253609344L,
         3735995336370012545L,
         211533176641148972L,
         8526624490347928904L,
         -5717437817830220051L,
         2772239076255675149L
      };
      c = var0;
      Integer[] var1 = new Integer[48];
      d = var1;
      long[] var2 = new long[]{2476792035240169035L, 1957940890104687733L, 2730183965545661185L, 7183869238608109286L};
      e = var2;
      Long[] var3 = new Long[4];
      f = var3;
      Object[] var4 = new Object[]{
         "<1x:f-28?2a6\u007f9rsJ\u0001&\u00113;Dt\u001e9\u0013dc\u0005>0\u00071Azg\u00132<v\u0013#c!#:,3'>\u0001F\u0007\u001f20\u0010M\r\u0013c#=M\r\t\u00101=n\u0011\"5\u0002\u0010N\u0015\u0014#?oB\u000b\u00006=\u0016Euc3>\u00019\u001b%\u0004\u001c;h$e\u0001a\u001aC'\u0005m\u0013\u001aN",
         long.class,
         int.class,
         "15z-%n15mq)a+~mo)t,\u000f=7z",
         "/i\u00049@c$f\u0015v={7a\u001c?",
         "# J|(\u001f(/[3D\u001c&-Y|h",
         boolean.class,
         "J>/\u0003:#D7h\u000b=8\t6%J$/\u001f\f8\u00005'Unw\u001b+=\u001f\u000b8\u0002 $P\rC\u00141!Knk/f\u0019S\u00128\u000f&\u000br\u0019e\t&z\u007f,3=\t\u0000E6v\u0018\u0015\u0016M1S\u001c\u0005\u0019L6T\u0005\n~k\u0015d>2xu\u0016e=\u001c*T\fr\u001e+'w-n\u001d1\u001de\tM\u00064",
         "\u0012\u007f\u000b\ffD\u001cvL\u0004a_Qw\u0001EN{L+g'gI-\"k$?H\u0011M\\\ta\u0018\n#Q-XH3vG3kGJrnWue\u0011vA\u0019;\u007f<uG\u0013:\u001d4u]\u0005a@7Wk3a^G/T\u0006E\u001e\u001cQ\u00121:\u001b\u000eI\u0012+L[G[J ]X'nH\"j\u001fHv\u001d7W",
         "T?<!l&_0-n\u000b$J;-%0",
         "\u0003V3>q|\r_t6vg@^9w@A>\u0005pcnb;GS\u0018mZ\u001b|Ld,u\u000fVv)YR\u0007J.&ZYYuT\u0019Sr6TY\u0015,^\\Kuaw|\u001aK$\"hb\"AW:Rc\u0003\\^\u0005ZI_\u0002HaZ},tq\u0003Wy$qe)iZWKe5t\u007f\u0005\u0003n\u0010_",
         "\u0000'd:T=\u000e.#2S&C/ns\r\u0005#\u0018>\r\u000e3((s \u000ek_p\"<q(\u00072\u001e\u0019k=^\u0007\u0002\u0010u\"\u001f%9\u0019N;\u0014\u000f\u00064T\u001f72!\"g<U*z$\t:).x\u0006\\\u0007\u0019\u0016\fc|9\"!.'{`7\u0011\u0012\u0012e\u0002$\u001as\u0011t\u0019\"z|0L*\u0000--\u001eY",
         "\u0012v\u0005;\u0000f\u0019y\u0014tah\u0012r\u0010.",
         "k>C:vlk>TfzcquTxzvv\u0004\u0006$/4",
         "aqb\u007fV\u0001ox%wQ\u001a\"yh6I9U'#WP7oM}YS8:-\u001cel(<Lu$PXcs\u000e*V\u0000=f\u0018e[\u0004\\P\u0014\\\r\u001e^p4qsW4\u007f\u0004\u007fJ,^S\u007fAe%:]\u007fVg&md/zs\u0006U!\u000bZ\r\fF\\&pU_N\u007f;Pv\u0002<}}G{",
         "Vp\u0005a|dVp\u0012=pkL;\u0012#p~KJEz):",
         "w\u007f\u001fX>5yvXP9.4w\u0015\u0011c\u0002@(^O\u000e\u0012YNz\u007f\u0000\u0016yPTt< ~vpO4=Ym\\M\u0012#JQwW%\u001b|Y`df5Rh]}#=L-pl&\r\"hZgc\u0014jbY\u0003e\u0010+}ac$ow*r_b,LbVz o+*Gsn3Hkd\u0004!",
         float.class,
         "8=Wl&U32F#NU==U",
         "*\b~V\u000fF*\bi\n\u0003I0Ci\u0014\u0003\\729IW",
         "f7&R1\u001eh>aZ6\u0005%?,\u001b(\u0003[;:K\u00102;\u0017Qn4\u001bM\u00189\t\u0016DafMI\f<q\u001e;Q\u001c\u0007\\#1\u000b?\u0010q%lJh\u0017m\u0016GO/\u00179\u0010XZ=\u000bl(p{)\u0007Nbc}\u000fHL\u00061\flCH\u0000:Y6Bn>Kt\u001cE|\u0004:y6\u0007H4=uk",
         "\u000e4MQ,S\u0000=\nY+HM<G\u0018/U6\u0019Wo'H6\u000b7\r\u0010K(iRp\u0001n:\u0001RSwm\t\u0012\u001b[rN\u000b\u0004Qp)H,!%PsP/49ht\r\u001a9\u0015\u000e$oS\u0001\u001bI\u001fk.3\tXsT\u0016\u0002)quWZ\")O&\t \u0010Tf(q\u0010\u00151t\u0014QP\u001b/E,",
         void.class,
         "Y{\u0014\fjyY{\u0003PfvC0\u0003NfcDAS\u00137",
         "A\u0014\u001cgWj\u0016M\nb0\u007f\u001d\r\u0012c\\MLLJ>0#\u0000J\u0016;_kLH\u001d\u0004",
         "F[Yb)\r\nAUd\u0019\u0010[\u000b\u0000]_7\u0019F.GAD\u000e\u0017\\jB\u0019\u001cn9KZ\u00111\u001c$vz'<Y+:R\u0005)y\u000b@`\u000f\u0005v'Az?>N[=W9\u000eH?L\\50{\u000eIz\u0015\u0019\u001c\u001fk[\u0007(\u001a\u001e>)\t(c\u0005KT3\f};Bs\u000e\u0005B_\\x+OYZ\u0006p\u0012\r\u0016T7!\nJ\u0018e",
         "\u0012\u0000\u00151Ej\u0017\u0013\u001f>55E\u001d\u001a+Y\u0007\u0011QJv5jU\f\u001d)D(O_\u0013L",
         "~x{{^k&>ria`%$gt\bl\u001c*gd\f\n~}=}]z2<m\"a",
         "\u0006A\u0018\u0003\u0005\u0000Q\u000e\\\u0019x\n\u0016\u001dz\u000f\n\"t{C';\u0016f|y\u0016\u001b\bVH@7'\u0006vj@6\u00134FRM\u0011@(c\u000fp\u00109\u000e]\u000bx.\u001f\u001fJ\u0000H\u0011: _SK$\u001d/|oY\f2\u0010KV}/*$UCC\u000e<\u0005\u0007\tS\u0007\u0016 \u0006Jf\u0004\"\u0011EW\u0012)A\u001dyqPhA\u001f\u0001U\u001d\u0007\tS\u0003^\"R\u0005\u0002]TS\u0010\u001fQS1",
         "-GE7*\r.ZK|L\u0004k\u0013{Mw\u001c\u0000{zL\f<7e\u007fw\n*-Zj^7Q\u0000]\u007fY\u0014\u001awM\u001b6\u0015<\u0007\u0006{\u007f<-'UX\u007f\u0015\u000e|R[k#1\u0005QAU\u000e:\u0016`dn(*<VLj\u0014>9b@U\n?\u0004[z{<_$bJ~\u001c\u001f-\u0002IE3\u001e(Gj\u0007&\u001e\"O\u0017j=\u000b#\u0000&",
         "yQ%|<cxZ\u007fq]~t]\b|!dNF\fy:vn!{mf{-N3!dp\u0012K=x-.\u007fP(yb\u001f",
         ".wr\f@Sya*\t0MhLw\u001b_H~|\u0010H\u000e\u0012w,`\u0004OB(\u0010",
         "b,Gi|OjxY\u007f\u001cMcnVvp\u007f7#\r- (7b\ru#G\u007f.\u000f~\u001c\u0011~)R.sY2+Y\u0011",
         "\r\u00101WIJ_L5\u00139IL\r/UB\u0013\u0000k(\u0016\u007fl\u0018\u001827xk:g\u0002\u000fda>\u001d8TbT9[5,bL;m\u0016\u0013YJ\u0010q\u001e\u0006h\u0013\u000bd\r5\u0001S\u000bbi4}t)F*/DS\u001cZ11`a*~\n\u0002u]YX\u0014\u000bUM\u0011B#\rG^/k6+\bN2{hi\u0000\\[Em\u0006H\u0010YNR\u0003FI\u0010\u0010?\u0018SH_!",
         "FN\u0012J?l\u001a\u0013M2\u0016\u0019X\"{S/2CNp\u000f}#`,n\r\u001d\u0004G\u0017QW|``\u0014XC|\u0004`IJ{\u001f,~#\u0017M\u001d\u0014m\u001aAO \u001f\u001e\u0019\u0016|)\u0013G<P~>\u0004O.vj?\u0002pB`v!\u001d\u001f\u0011P@*ac\u0014wb\u00023\u0019\"qr/\u0017g\u0003\u0013r4=l3*\u000b{6LO@B;aMs\u0013B\u007f9\u001f\u001c[\u000e}2 ",
         "\u0014YMB?;C\u0000[GX.H@CF4\u001c\u0019\u0000\u0013\u001fXrU\u0007G\u001e7:\u0019\u0005L!",
         "ry!fwLz8,b\u0007F3, 2ml[i\u0007Mxds`\rhkq|]vm8qNgpQZm~M4@j\u0019#F\u001c\u007fwOoG5cUXR~/NY^Qa(MFOAX\u001e[lRff\u0013}<sp^\u0001L9\u001frN'_ki^1,8{fV|.A|Co^6\u0003>S$dslv\u001f&oL?9\u001d{<<sxM$\u0000",
         "-mK\u0003%=({V\u0017\u001az~wX\u000bam\u00130EJ~?|x\tHu\u0000*y\u000e\u0015%ob5\f\u001e\u001a",
         "+{:h\u007f~y'>,\u000f}jf\u0005\u0016^s\u0014w?\niy&)06ne\b\u001b\u00003Cb\u001a$e;r\"\n\u0001\u0000*C~>#!)FS)\u000f mnd;\u0018a+6g-\u0018h\tj]\r\u001b\u001bnTdy78\teu\u0001\u0011(\u000f_A\u001c/\u001f=lJ=\u000f>\u000fsC(4\"i0^\f+\u001cV3&x.e&\u007fg(qYo0s*v3&p$+J73e\u007f90?54$F",
         "yI9-YYo\u001a.z$D{X4-Hv,\u001ejz\u001f!'A:)CQp\u0018,,$",
         "dNt-o|&\u00041p\u0005zwRq2bM*.I5^d)\u001a0\u001eFQ\u001aBI%Iu)CB\u0016=]4,R\u0002<]a\u001aW(Z@\u0001\u0003t\r:\u007f+Ac=\\s\u0005\u0017J\u0002kbd\u0004s,\u007f'f\u0006\\)9z\u0018\u0010drYs\u0002\u0000]\u0002N/bDWsjO\u001d\u0015PpIG\u001a!ML<o`\u001a2#t#b\u0011\ruu$?Ab=9&4~",
         "/(;\u001c9\u0001v5<V\u0005\u0000},\u001fOa\u0012}PqKa\u0005)/#E:\u001e\u0010",
         "\u001e:4ID;\u001b,)]{|M 'A\u0000kj/6V\u0000\u0006\u0019.q_DiQbsT{?Pe.\u0004\u0014w\u001cg%;",
         "l\u007fu\u00055\u0018.e&\u000bP\u0012*kb\u001e+67~xbj\u0014;e}\u0013(\u000ehk\u0018^nW2>h\u0012/\u0007m\u0002"
      };
      g = var4;
      String[] var5 = new String[44];
      var5[1] = "java/lang/Long";
      var5[2] = "java/lang/Integer";
      var5[6] = "java/lang/Boolean";
      var5[17] = "java/lang/Float";
      var5[22] = "java/lang/Void";
      h = var5;
   }
}
