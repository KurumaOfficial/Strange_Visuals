package me.mioclient;

import net.minecraft.client.gui.AbstractParentElement;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.crash.CrashException;

public class ChestSearchBarModule extends Module {
   public MioType0042 m$$szyW0wCuvXvPMuGkfX4GNonnG894ewfzrhqQveyDHmMj2zJ9low0Ag7SyLKcm73Go1oI3iOq9WUsdVwlH6EmeFhm5esa8VM22;
   private MioType0042 m$$xoitNowMgLtJQi4NcTMRmE3L0SjjnsKLYMynHDR2s9mBZ3zT2fn34wdxWA3FhhUlXw8C6Z8vcvx1i3yD61H6phvaqXjC9aUYJ;
   private MioType0042 m$$oEEkTbERFqsqA31XPnmQTydahEIzJbVRxASdcRTzL02NKrgBXySb1FpyBW6J3tTOg44MqW2y93Jhwfh1BQSz3P29DRVD9y4R9;
   private static int protectionSeed = 1524938966;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final Object[] i;
   private static final String[] j;

   public ChestSearchBarModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      ChestSearchBarModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType1537 var2 = MioType1537.m$$h3KHFSdl6ypFKYKWI4HfYKgO76uUdwOwDt5SP1khHYkZqylVUv5se5pwABxORVTjfylcUSR86ryRazeN9sgtTmhXbBiSePwBt;
      var2.init();
      int var5 = 11325847;
      boolean var4 = false;
      ChestSearchBarModule var3 = this;
      var3.setDrawn(var4, var5);
   }

   @MioContract0703
   private void onRender(MioType1147 var1) {
      MioType1537 var10000 = MioType1537.m$$h3KHFSdl6ypFKYKWI4HfYKgO76uUdwOwDt5SP1khHYkZqylVUv5se5pwABxORVTjfylcUSR86ryRazeN9sgtTmhXbBiSePwBt;
      MioType1147 var2 = var1;
      DrawContext var10001 = var2.m$$hmR5499KmAyYCmY0w3itapWMo8JaYHYPjeUDrnEYMSOyCSC0vdpFrRrMsFuvJhNKkhKoGYhDZq45k0tQsjub2vRlWhdHvVsVd();
      MioType1147 var3 = var1;
      Screen var10002 = var3.m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX();
      MioType1147 var4 = var1;
      MatrixStack var10003 = var4.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
      MioType1147 var5 = var1;
      float var10004 = var5.m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd();
      MioType1147 var6 = var1;
      float var10005 = var6.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK();
      float var10006 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      int var14 = -320054732;
      float var13 = var10006;
      float var12 = var10005;
      float var11 = var10004;
      MatrixStack var10 = var10003;
      Screen var9 = var10002;
      DrawContext var8 = var10001;
      MioType1537 var7 = var10000;
      var7.onDrawGui(var8, var9, var10, var11, var12, var13, var14);
      if (MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6 != null) {
         byte var15 = 70;
         if (MioType1213.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var15)) {
            int var16 = 1728051591;
            if (MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(var16)) {
               TextFieldWidget var18 = MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
               Screen var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen;
               ((AbstractParentElement)var17).setFocused((Element)var18);
            }
         }

         short var19 = 257;
         if (MioType1213.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var19)) {
            Object var21 = null;
            Screen var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen;
            ((AbstractParentElement)var20).setFocused((Element)var21);
         }
      }
   }

   public boolean match(ItemStack var1, boolean var2, int var3) {
      if (MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6 == null) {
         return true;
      }

      TextFieldWidget var5 = MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
      String var4 = var5.getText();
      String var6 = var4;
      if (var6.isEmpty()) {
         return true;
      }

      if (var2) {
         int var9 = ((-1776225581 + (protectionSeed ^ var3) ^ 34) >>> 10 | (-1776225581 + (protectionSeed ^ var3) ^ 34) << 22) - (var3 << 16) ^ 5817;
         String var8 = var4;
         ItemStack var7 = var1;
         if (!MioType1537.isFull(var7, var8, var9)) {
            return false;
         }
      }

      int var12 = (79933871 + (var3 & 3) ^ 0) - (var3 & 65536) ^ 0;
      String var11 = var4;
      ItemStack var10 = var1;
      return MioType1537.namesMatch(var10, var11, var12);
   }

   public boolean shouldSkip(ItemStack var1, int var2) {
      ChestSearchBarModule var3 = this;
      if (var3.isToggled()) {
         MioType0042 var4 = this.m$$xoitNowMgLtJQi4NcTMRmE3L0SjjnsKLYMynHDR2s9mBZ3zT2fn34wdxWA3FhhUlXw8C6Z8vcvx1i3yD61H6phvaqXjC9aUYJ;
         Boolean var5 = (Boolean)var4.getValue();
         if (var5) {
            MioType0042 var6 = this.m$$oEEkTbERFqsqA31XPnmQTydahEIzJbVRxASdcRTzL02NKrgBXySb1FpyBW6J3tTOg44MqW2y93Jhwfh1BQSz3P29DRVD9y4R9;
            Boolean var7 = (Boolean)var6.getValue();
            boolean var10002 = var7;
            int var8 = -1103267534;
            int var10003 = (Integer.reverseBytes(var8) ^ var2 - 37) + 43 << 16;
            int var9 = -1103267534;
            int var10 = (var10003 | (Integer.reverseBytes(var9) ^ var2 - 37) + 43 >>> 16) ^ 1524939007;
            int var14 = Integer.reverse(var10) - 37;
            boolean var13 = var10002;
            ItemStack var12 = var1;
            ChestSearchBarModule var11 = this;
            if (!var11.match(var12, var13, var14)) {
               return true;
            }
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u0090\u00d7\\\u00ec6\u00d3Y\"\u0090jF\u0000\u00ccx",
         "\u00e1\u0083\u001a\\\u00a4\u0087\u0012\u00dc\u00bd\u008dm\u00c5\u00fd\u0099(\u0089\u00e5E\u00f6\u00cc\u001e\u00d5\u00a9\u00ac\u0088\u00fb\u00cb\u00033I\u00e5\u00b2\u00f0>\u0017wf\u009a%\r\u00ef\u00f7\u001a\u00fa\u00a4"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -2965214870631494717L,
         -3849639772832485470L,
         -7187468619359954311L,
         7049441757211292414L,
         5350406332898796908L,
         -1659148612365750884L,
         -5342900184167659451L,
         -6859634057587336079L,
         6136952477375462941L,
         -3520575073234218602L,
         -3180323502231364685L,
         1373456754631442981L,
         9221453131862781382L,
         -7458673132750193077L,
         8714044374702196789L,
         6318278193153425761L,
         -320590287557194579L,
         -4817990269652160663L,
         8350189973509431662L,
         7433228805746137529L,
         7564418863745921714L,
         1253719727589956777L,
         8281261343519278254L,
         -5148573592240753922L,
         -2956108301948208504L,
         4650430205974436032L,
         -3411691954708236655L,
         2322489996943924268L,
         1297372293449998905L,
         -7787980549369275157L,
         1269168393460656854L,
         -7066510563280938829L,
         3214975534630344472L,
         -1335353699302421309L,
         -5495271423035662949L,
         8393846480413691234L,
         4604479200237753564L,
         -319751946031892754L,
         3993352271179376477L,
         7114750169832297347L,
         2506580851819164769L,
         -2597428215111767079L,
         -6849032892733668543L,
         8617012576679961588L,
         -7551391976998729531L,
         -3012651218413988830L,
         -5221901367135743934L,
         4709923184635740157L,
         -3908757673998453642L,
         9003794215258729854L,
         6999692740510048272L,
         4877717380701537596L
      };
      g = var2;
      Integer[] var3 = new Integer[52];
      h = var3;
      Object[] var4 = new Object[]{
         "\u0018\u0015n/\u0018!\u0016\u001c)'\u001f:[\u001ddf\u0014:@\u0003\u0013s0\u001d3\u001c*\n\b\bD9w&8\u001e\u0012?4\u001a\u0013\u001f3\u001f\u0012'0(47\u0002\n\u001c=/\u0015)\u0003\u0010=\u0011#\nr\u0015\u0019\u0010\u0001\u0011\u0010\u0000{@G.2\"\u001f1\u001c\u0019z\u0015\n;!r:\u001d\u0019%C\f\rF\u0006\u001a5\u0001\n\u0005 \u0004\u0003\u000f\f\t~\f)+zE",
         ".u9\u0017\u0017p.u.K\u001b\u007f4>.U\u001bj3Oy\nM",
         "R^^4J\u0014R^IhF\u001bH\u0015IvF\u000eOd\u0019)\u0015",
         "0Un4:\u0019>\\)<=\u0002s]d};41q\u0012(b@\u0019V\u0001\u001b7O\u0007c,\u001d!,mSy?e\u0005\u0010J*=\u0004\u000f\u0019[+74\u0002?e\f-\u0006\u0003\f`0#\"\u0018$x\u001a\b @\u0010[/j\u0018\u001e8\b\u0002?=5\ry0\u001c\t\u0005\u001bW\u0016a\"$\u000f\u0005y\u000f\u001a<\u001e\t18\n5,}\u0001\t;",
         int.class,
         boolean.class,
         float.class,
         "e@f5,se@qi |\u007f\u000bqw ixz&.y-",
         "vf\u0011V\u00178xoV^\u0010#5n\u001b\u001f\r\u000eOK}JO\u0018/;mW\u001de\"VXa-'b5]P\u001b\u001dJ6}xMeosrJ3 l7QJ(\u001aWD]A\r\u0002ptLY=\u0011wfVr6=+@xQ+\u0010\u007fyRZ\u001c\u001cy7XTL\rBeeY*?Xswh\u0007\u0010Ruqy2",
         void.class,
         "oTme1?oTz9=0u\u001fz'=%rn*}h",
         "ILf.*\u007fGE!&-d\nDlg\u0006SSl-/\b&kD\rp/WKM\u0019%\r(\u0012n,(:AV\u001e?7v~FZ \u0015\nUjO.\u0004\u0001_f\u001e=)\u0001_|m/)\"CWH\u001c\u0004\u0002Ga^!{\u000eYuK#\u0002\t'\u0016N \u0015uIPy\u0002/$v\u0010|\u007f\u000e\u000fup\u0010\r\u000e\u0002",
         long.class,
         "\taeO&!\u0007h\"G!:Jio\u0006\u000e\u001eW5\td',6<\u0005g\u007f-\nS2J!}\u0011=?n\u0018-(h)p+\"Ql\u0000\u00145\u0000\nh/Z{\u001a'k)Pzx/k3F!%,I\u0005p!;\\1:E\u0005{\u0007O|rz~\u0015W|h\f>\\E$c\u001d=<p&a*zShst\u0017",
         "xO*\u0003\u0005\u007fs@;LdqxK?\u0016",
         "\u0010\u001az7?c\u0010\u001amk3l\nQmu3y\r =-`",
         "\u0014z\u0018O\u0016E\u001fu\t\u0000k]\fr\u0000I",
         "\u0000\u001a\u0019/%C\u0000\u001a\u000es)L\u001aQ\u000em)Y\u001d \\6q\u0013",
         "th@@Os\u007fgQ\u000f#pqeS@\u000f",
         "d \bF=ao/\u0019\tZcz$\u0019Ba",
         "O_)2A^AVn:FE\fW#{e\\LcAjndjoPkXhsBn\u0010~XAPWiE\u0004fMJ0eKA_`oK~\u0013}]/dhdxtkqfoK~lIhkxj:JV\u0012Mr)\u001bG\u0011w0\u0018C\\\u001bb7n_]on47jE\u0013R`(\u0011ev[Thy",
         "iN&dj\u0012gGalm\t*F,-3*Jq|S0\u001cAA1~0D6\u0019`bO\u0007n[\\GU\u00127n@NK\rvL{Gp\u0014}fDjj0^[c|Y\u0013<C8z7\u0015@G:Xb(p\u007fN=B\u0016KHlyEO^xPL[-Ms1OJ6K\u0013>nr\u0005iDo@g",
         "\u0011>_`Va\u000fdF\\^7_uH&bk6e{\u0001\nw*\\a\u001ft&+<y\u0006^W\nwK`bp#Go\u001c\u0003+6CS&\u0006d+7~\u0019\nG\nJG\u001ay^\rD|#[P<Cf\u0013aG\u001f{@\u001c\u0006\"\fly\u0012\\i<<@=\u0004{Cak\f]Q\tw`\u0003pv\bW\"e\u000byH\u007fM'Uu\u0017\u0007",
         "+p_\t\u0011-$-\tQ*7/oR\u000fF\u0005{#\u0002R*8$q\\\u0003\u0016/ l\u0003h",
         "k\u0003:?821\\>x\u0005?g\u0004:hl3^\n:xhU;\u0002&dgor\u0007'\u007f\u0005",
         "\u001a\u007f_NB|\u0004%FrJ*T&G(\u0012:Iwa\u0017fw)\rG#\u0017yC'^\u001bWY=!\u00120FW8\u0017z\u0010B[4<D?~C#\u0001S9tM@8N\na|\"<g\ta{\u0006\u0004B4le\u0018\u0005E=~f4\u0014[N\u0012e@:{\tM{\u0012|\\(KY\u0018*b\fq}&*\"H\u00169\u001b?Y\u001e^7\u001eF",
         "\bW?S/rZ\u000e,C\u0012bTK\u001dK{f_7jPjx[\r#Ukc9\fa\ts}\bM0I`\u0019\u0007Hj@\"\"^OkL\u0012",
         "8`3s\u0005gg`;'}a.'7\u00193Xng\u0011x\u0012[Kk\u0011rMFGR\u0005\u001f?Men8;\u0019umBh\n\u0002\\:{\u0006\u001c\u001aGeQd2D~x5\u0012)'{A`#>\u001b>fT&=DfPZ`\"DuHs\u0013\b??bp\u00178=O_s\u0015\u001f\"G20\u0000x\u0016y8F\u0011CF4:j<r\u0007ezyXx\u001c|cib1\u0019}x\u000b",
         "<\u001e?I1!d\u00007\u0015U=g\u00053sk#:\u0015\u007fH2$;\u0019O",
         "MWeZPt\u001f\u000evJm~\u0007klW\u0002{\u0011[\u000b\u0003\fg\u001dU1J\tf\u00067",
         "5\u0013\u00114gpj\u0013\u0019`\u001fv#T1@C]vDJ[uQo\u0005Ao_KE *Jf]~B\u0000Z k`;8=qN\u007f'<`n*j\u001c&YFX@<\u001eUMc3\u0013\u0001<qb~&\u0016GAMs\u0003AKnnA:;{a\u007fl %\u007fYQc\u0014\u0001E[zsC*`rN\u007f@C\u0004$#7\u0019\u001e5erw\nz?~kn\u001a@v{jux",
         "B8:\u0011\bl\\b#-\u0000:\f_'d\u001fgJs\u0017A*|Ck\fu\u001a+G\u007f\u0016j\u000bxPGvc\u0007fIj*Q9|RPy\u0015\u0001T\u00190yG\u0018KY`?\u0014!Q_`\bn\ng[\u007f<W%]@:{r;jxB+h\u0004g}o\u0007d_rJP\u0004]/hMh\"\u0010>FCmG\u0011\u0007g\u001fa,J\u0001xJ\u0001",
         "6\u001e 1\r\u001ft\u001a',t\"M\u0018\u001b\r\u0015\u001bf\u0003w\u0006IIw \u0015\u0018K)P\u0007.'\u0011H4 -.\u0005HP p<=+x>\u001aa\u000b)@-#7\t\u0014K^ `:\u001dG\u0007\u0005&8\nP\u000f\u0017\u0000,\u000bV0{\u00160\u0015I_(&\u0006\u001e5#-\u0001$6gY\u001b\u00074\u001bC':e4\u0000i,\n\\D\rh\u0011#9\u000f\u00141\u0012JgDHh\u0004{&\u0015\b{`",
         "\rH\u007f[\u0010?UVw\u0007t$YWb\u001a1+LYoa\u001e=BTj\u0005\u0015r_S\u000f\u000b\u0012 ^Y3\u001c\u0016=\u000124QL#T\u0003u\u0000\f00\tn\u0019\u0015 \n@k\u0018\u000eB",
         "O^Km=\u0014\u0017@C1Y\b\tjF3=i\u0018[I1<\r\u0013\u0014T6Y\u0003\u0014FU<e\u0014\u0010[\nWbYJE_f#\b\nV;l8\u0011\u0013F\u0001%=\u0010\b$",
         "*\u000fYr\u0018\u00124U@N\u0010DddO\u001e)*\u0019vH.\u0017\u0016\u0015M\u001d(L\u0004:[\u001b,\u001c\u0010\u0010P\u00150\u0018\b\u0019K\u001f E\f5qD0\u0005U5io\u000f7%\u0013UX\u00026Ut\\[\u0016K\u0019/lh,\u0011X2\u000f\u001e(M44d@\u001e\u0010#x\bK?L\u0012\u000bgBwO\u000bvLv\u001278\"u$r\u0017\u0019wVO)\u0011\u0006\"6",
         "\fP\u001d\u001ezM\u0012\n\u0004\"r\u001bB\f;dUY\u000f\"!z&N^P\fy{\\'5-asqU(\u0010AE|\u0010'\\igi0\u0007&[mE?+'A]~\u0007W[l[N\u00013*gWp2\u0002/AwYU\u0013\r`ehS\u0012X\u0012kh*\t-oQL47$HlE\u000bS:CI\u000f\u0010V`\u001eh[\u001f\u000e\u0010\u0019/\r\u0016i",
         "\bW P\u0012_JS'MkVLL\u0017@4vJ\u0015\u0012w7it@-p\u0005lfT$D7|ku+a\u0019i^n\u0010e(h\u000ef/\f\u0007SzC3c\tP\bNq|4o\u000fnuw6SS\u0011!{\u0005`lEveVK}W4OR\fyB\u000ep\u000f\u007fMT\u0015O\u0007Zvr\u0004p\u0011JLM8=ZM\b[3_\u0006P]\u0011J\u0003\u0014\u000bF\u0019qZ\u0013\nJ)",
         "\u0018S\u0011I^RE\u0004B\u0018<\u0015\u0019GE\\G\u0002t\u0002\u0018\u001e]\u000bECI^NoO\t\u0010GX^\u000eXPT<",
         "5>^\u0012\u0003c\":CMh>$\u0015Y\u0004\u0014._c]\u0004\t=e*X\u0005\u0012_",
         "@o$/,N\u0018q,sHT\u001bY.|7|\u0000tT/q\f\u001el/y9\u0002\u001b\u0015m%*\b\u0005z/{&W})+y9T\r.l/03Aw%*(X\u001aq:\u007fH\u000f\u001fdku#T\u0019{>\u0015tQ\f*4~/W\u0013\u007fT.x\u000b\u001cqeo)K\u000f\u0015jjsBM.3mrN}",
         "\u00166|x>\u001eF m'Z\u001a\u0012'w(Z\u0015\u0004)z->\u001eK4}Ha\u001e\u0003:~r(\u001b\u0002!\u001csjG\u001a?-2;\u0007\t[')\"\u001e\u0019an,#\u0005{",
         "+!\u0016\u001d9Hx\"TNTC+>u\u001b0Q+B\u001a\u000fk^? F\u0012>\u0014F",
         "\"\fcJ\"E`Ro\u0015ZOv@a\u00166}!\u0001:@g*$\u0000h\u001e=A{DjNZ\u0014d\u0007pAaMc\u0006|q",
         "QR\u0005|n\u001e\f\u0005V-\fYPFQiwNwI@~w#\u0006\b\u0004rh\u0012GYDa\f\u0018\r\u0000]w=Y\\@N\u0013"
      };
      i = var4;
      String[] var5 = new String[45];
      var5[4] = "java/lang/Integer";
      var5[5] = "java/lang/Boolean";
      var5[6] = "java/lang/Float";
      var5[9] = "java/lang/Void";
      var5[12] = "java/lang/Long";
      j = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "ChestSearchBar";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Highlights items in chests and shulker boxes.";
   }
}
