package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public final class MioType0052 implements MioContract1416 {
   private static final long m$$aqkyMWjtU0o1JzP14keza1tF3qPeK5EA99ExIKShslRevKjCfLAIFsQm3LQPvBdCP4dtEvNgRquH6X8yoGHTTFy9CpVL2PbLY = 1500L;
   private final List m$$vuKGIeAJpjILDrE1IK7KUdt8cFJqa4nHX8u400VbZqcGO45kCC4Zqkz9kHYRNZVauLr2utdMcVuG8K9SJSZueiDZ3jv7UVVrF = new ArrayList();
   private final MioType0557 m$$jNtMGzZHVqd7lwKBSaz8Vv5N1nru42HbIrs7vTUTpyjwA8CqMitHGF74d92K3Ivb29IQxGrN4wqO8IupurR2caeIQPmSAGW8y = new MioType0557();
   private final AutoMaceModule m$$nixTVFGpHzhvtZ8PtdCwTmJFEU0osvBQG7lkL2sMLWewweN5mIhZX0katMdQ2N4ORRrko7l2AJ1PBXH2pQ6T3rlnZBcWUgMiw;
   private static int protectionSeed = 2014851192;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0052(AutoMaceModule var1) {
      this.m$$nixTVFGpHzhvtZ8PtdCwTmJFEU0osvBQG7lkL2sMLWewweN5mIhZX0katMdQ2N4ORRrko7l2AJ1PBXH2pQ6T3rlnZBcWUgMiw = var1;
   }

   @MioContract0703
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      List var10000 = this.m$$vuKGIeAJpjILDrE1IK7KUdt8cFJqa4nHX8u400VbZqcGO45kCC4Zqkz9kHYRNZVauLr2utdMcVuG8K9SJSZueiDZ3jv7UVVrF;
      Predicate<MioType0052.MioType0053> lambdaLocal5 = var0 -> {
         long var10000x = System.currentTimeMillis();
         MioType0052.MioType0053 var1x = var0;
         return var10000x >= var1x.c();
      };
      List var4 = var10000;
      var4.removeIf(lambdaLocal5);
      List var6 = this.m$$vuKGIeAJpjILDrE1IK7KUdt8cFJqa4nHX8u400VbZqcGO45kCC4Zqkz9kHYRNZVauLr2utdMcVuG8K9SJSZueiDZ3jv7UVVrF;
      if (!var6.isEmpty()) {
         List var7 = this.m$$vuKGIeAJpjILDrE1IK7KUdt8cFJqa4nHX8u400VbZqcGO45kCC4Zqkz9kHYRNZVauLr2utdMcVuG8K9SJSZueiDZ3jv7UVVrF;
         Iterator var2 = var7.iterator();

         while (true) {
            Iterator var8 = var2;
            if (!var8.hasNext()) {
               return;
            }

            Iterator var9 = var2;
            MioType0052.MioType0053 var3 = (MioType0052.MioType0053)var9.next();
            MioType1208.MioType1212 var10 = var1;
            MatrixStack var10001 = var10.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            MioType0138 var10002 = MioType1103.m$$OXdjRJUd4b5IvvWwb1G0kgpJHksddSQhwnMZmVEe2P71vE0jlmvPI6gsduD7xb7aHBtiGzMQuJpjo66nKpUEEynIeVkkT62PT();
            byte var15 = 32;
            MioType0052.MioType0053 var14 = var3;
            MioType0138 var13 = var10002;
            MatrixStack var12 = var10001;
            MioType0052 var11 = this;
            var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13, var14, var15);
         }
      }
   }

   public void m$$IzxcqkpClb8Znlv4jJPsTXKy04vCFgMkaBfmaloOmh91rQYi68ZafUsmGvgvjcdiuck65TUY9MXagqnqjHV2JFZ1PDmEcSaYg(Entity var1, int var2) {
      if (var1 != null) {
         MioType0557 var10000 = this.m$$jNtMGzZHVqd7lwKBSaz8Vv5N1nru42HbIrs7vTUTpyjwA8CqMitHGF74d92K3Ivb29IQxGrN4wqO8IupurR2caeIQPmSAGW8y;
         int var6 = ((-600478463 + (protectionSeed - var2) >>> 6 | -600478463 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
         int var10 = Integer.reverseBytes(var6) ^ protectionSeed;
         long var8 = 1500L;
         MioType0557 var7 = var10000;
         if (var7.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var8, var10)) {
            Supplier<Vec3d> lambdaLocal3 = () -> {
               float var2x = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
               Entity var1x = var1;
               return var1x.getLerpedPos(var2x);
            };
            Entity var11 = var1;
            float var15 = var11.getWidth();
            int var12 = (880101372 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
            float var4 = var15 * Float.intBitsToFloat(var12);
            MioType0052.MioType0053 var5 = new MioType0052.MioType0053(lambdaLocal3, var4, System.currentTimeMillis() + 1500L);
            MioType0052.MioType0053 var14 = var5;
            List var13 = this.m$$vuKGIeAJpjILDrE1IK7KUdt8cFJqa4nHX8u400VbZqcGO45kCC4Zqkz9kHYRNZVauLr2utdMcVuG8K9SJSZueiDZ3jv7UVVrF;
            var13.add(var14);
         }
      }
   }

   public void reset(int var1) {
      List var2 = this.m$$vuKGIeAJpjILDrE1IK7KUdt8cFJqa4nHX8u400VbZqcGO45kCC4Zqkz9kHYRNZVauLr2utdMcVuG8K9SJSZueiDZ3jv7UVVrF;
      var2.clear();
      MioType0557 var3 = this.m$$jNtMGzZHVqd7lwKBSaz8Vv5N1nru42HbIrs7vTUTpyjwA8CqMitHGF74d92K3Ivb29IQxGrN4wqO8IupurR2caeIQPmSAGW8y;
      var3.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, MioType0138 var2, MioType0052.MioType0053 var3, int var4
   ) {
      int var10000 = 31455;
      MinecraftClient var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Camera var11 = var10.getEntityRenderDispatcher().camera;
      Vec3d var5 = var11.getCameraPos();
      long var10001 = 4718763318338672872L;
      MioType0052.MioType0053 var12 = var3;
      Supplier var13 = var12.a();
      Vec3d var10002 = (Vec3d)var13.get();
      Vec3d var15 = var5;
      Vec3d var14 = var10002;
      Vec3d var16 = var14.subtract(var15);
      Vector3f var6 = var16.toVector3f();
      int var17 = 1065353216;
      MioType0052.MioType0053 var18 = var3;
      float var31 = (float)(var18.c() - System.currentTimeMillis());
      int var19 = 1153138688;
      float var32 = var31 / 1500.0F;
      int var20 = 1065353216;
      float var23 = 1.0F;
      float var22 = 0.0F;
      float var21 = var32;
      float var7 = 1.0F - MathHelper.clamp(var21, var22, var23);
      MioType0052.MioType0053 var24 = var3;
      float var8 = var7 * var24.b();
      MioType0042 var25 = this.m$$nixTVFGpHzhvtZ8PtdCwTmJFEU0osvBQG7lkL2sMLWewweN5mIhZX0katMdQ2N4ORRrko7l2AJ1PBXH2pQ6T3rlnZBcWUgMiw.m$$sv5K7GyBnmBwZdDaEPXCJ847nmoWG4LRP5fjCtb7Rcwx1YqgdbImkg6lNuqB0O6ZjN0jBa8fHZSjN7xREC0itXChWwLjFHyBq;
      Color var26 = (Color)var25.getValue();
      var10000 = var26.hashCode();
      int var27 = 1065353216;
      float var29 = 1.0F - var7;
      int var28 = var10000;
      int var9 = ColorHelper.scaleAlpha(var28, var29);
      MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var8,
         var4,
         (var4x, var5x) -> {
            MatrixStack var6x = var1;
            Entry var10001x = var6x.peek();
            float var10002x = var6.x + var4x.x;
            float var10004 = var6.z + var4x.z;
            float var10005 = var6.x + var5x.x;
            float var10007 = var6.z + var5x.z;
            int var7x = 1065353216;
            MioType1022.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var2, var10001x, var10002x, var6.y, var10004, var10005, var6.y, var10007, 1.0F, var9
            );
         }
      );
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         6133437207645597162L,
         -8903895266145501057L,
         5655724295033697686L,
         -4769804738251078897L,
         4878383436551409743L,
         -4982660358085716879L,
         -2877800035949224125L,
         -6462118604868618927L,
         -2988083875468384578L,
         -1736832806767239088L,
         3415341311844134960L,
         732208423376823311L,
         966594234724118155L,
         405274645067664221L,
         -7926648098656385608L,
         5133575465657017324L,
         1803613717106517787L,
         9115291909593359015L,
         -5009637587206294683L,
         -1108409625007759435L,
         -914031989716392763L,
         -3558446417026274875L,
         3833718612475356521L,
         -6811767674777849099L,
         303970735018416582L,
         5708247183518637503L,
         9194423241712259378L,
         3798451331019730971L,
         4087599952066057176L,
         5809602459201787094L
      };
      c = var0;
      Integer[] var1 = new Integer[30];
      d = var1;
      long[] var2 = new long[]{
         494702849802639670L,
         7915443721119437868L,
         4638523861827619289L,
         1148146123895578293L,
         4656691419086899312L,
         7402230667468832760L,
         4616723838435510024L
      };
      e = var2;
      Long[] var3 = new Long[7];
      f = var3;
      Object[] var4 = new Object[]{
         "\u001b:?\u001e?\"\u00105.QW\"\u001e:=",
         int.class,
         float.class,
         "([I@\u0001\f([^\u001c\r\u00032\u0010^\u0002\r\u00165a\t[TR",
         "E\u0005PHZ+E\u0005G\u0014V$_NG\nV1X?\u0010S\u000fu\u000f\u0003H\u0007D1tT\u0012P\u0002",
         "nKG,7F`B\u0000$0]-CMe\u0014qNi;\u0005\ndbg\r\u0016j^uz\u001c\u001b\u0004Z7\u007f\f\u0016fxWI#6\u0015\\a^\u001ep\u0006_`]\u001e\u0018ljk\u001c/\u0007(heV.\u0000-OBY_w\u001ckZg\u001d3m\u0011wd0(?`H{<\u0005\u001cfGw(/\u000bCIJ\u001e\u0014hjG\u001c[1\u0010",
         void.class,
         "i?\\\u0019Viw7FV4up*",
         ",Y7%\u000bx'V&jvm5L$)",
         long.class,
         "f\u0001ut\u0017\u0000m\u000ed;v\u000ef\u0005`a",
         boolean.class,
         "h\u0012\u0004%h,h\u0012\u0013yd#rY\u0013gd6u(A9<r",
         "z\u0014-L`Bq\u001b<\u0003\u0007@d\u0010<H<",
         "s\u0007(P\u0003am\u000f2\u001fKaw\u0005*XBz76,TI}z\u0007*T",
         "\"8'<@b<0=s'c-+0)\u0001e",
         "D&}r\u0000{J/:z\u0007`\u0007.w;\u0001Vpv\u000bS\u000flQ\"\u0005|!zP 9./A@\u00004m\u0002Bzs\u0006'\u001e\"s%\tT\r!S56s\u0000@M-\"h\u000bX]\u001a0e\n g+\u0014+_Rn\fjW\u0018m|'\u001dT\u0010|S'\u0014o\u0005B\u0019\u0014kp\rgx\u0010\u001aJ+%y\u0006e|\u0000",
         "\r>g\n\u0016}\u00037 \u0002\u0011fN6mCOeXm#\t: (>~%\u001a\\-0\u0003,NB2\r9\"\u000eyY\t\b\u000b\u0018V\u001a\u001f+\u0000;e4\u001a&WIxR\u0013\u001fU&X\t=%\u0002;qQ2:!,Q\u0005\u000f<!:}$\t\u0007\u0010\u001ex#3\u0000?+x\"0:\u0006, \fb:^&v\u00159>\u00030",
         "6#\u000f\u000fv\u000b8*H\u0007q\u0010u+\u0005F+\"i$v[&\u0011\u000er\u00142J.k\u001fw\rL,n hV+\"\u0010v\u0017\u0000e+3\u0012\u0014\u0006(\u00007#m3q79\tl\u0014-\u0010\t>m+m\u0010.'\u00110,P\f\u007fp.z=>\u0002N\nH4\f\u000bp\u0010-40%H\u000f|\u0011\u001aw\u0012\u000fw&-\u0011Q j",
         "\u0007\ric~s\t\u0004.kyhD\u0005c*'kR^-`R.\"\rpLrR'\u0003\rE&L8>7KfwS:\u0006bpX\u0010,%iSk>)(>!vX \u0011<NV\u0003\u000e+kS\u007f[\u00014HD_\u000f<2HRs.:\tyvv)\u0000\u000eVCv(\u00034oD.\u0006Q47Nx\u001f\n0jX8\u0007LcZ_E\t2r`Cr\u0003\u0000,o\u007fu\u001f.\u001e_zX\u0018<!:riX,\u0004_cX\u0004\u0018&~`])\u000f\n\u007f$u\u001e\u001d\u001d>b-\u001d\u000b\u001d7@q'+\u001eD'O\u001e_2g@~\u000f'\u0014wFD;:*@tw0\u001b\naFh9\u000e1} +$*.C",
         "\u001d\u0000:z'$\u001d\u0000-&++\u0007K-8+>\u0000:}ez",
         "!9B&!\u0017!9Uz-\u0018;rUd-\r<\u0003\u000e1t",
         "\u000f;\u00138V\r\u000f;\u0004dZ\u0002\u0015p\u0004zZ\u0017\u0012\u0001S'\u0003P",
         ":\u0001|M2c:\u0001k\u0011>l Jk\u000f>y';:Wl",
         "\u001b\u0011DN\u0002H\u0019\u000f\r6\rD\u0000\fQS\u000e",
         "\u0007\u001c\u0018qH,\u0007\u001c\u000f-D#\u001dW\u000f3D6\u001a&Ug\u0011}",
         "\"{j}c&\"{}!o)80}?o<?A-f=}",
         "LZk\u0003\u0006DQO3!GIII",
         "\u001eQYEM\u007f\u0000YC\n\u0005\u007f\u001aS[M\fdZcZT\u0013f\u001dU]",
         "\u0005D=6~\u0016\u000bMz>y\rFL7\u007f'.&{g\u0001$\u0018-K*,$@Z\u0013{0[\u0003\u0002QG\u0015A\u0016[d[\u001c_\t\u001aF`\u0015d\u0010\u0011l_8~42Qx.M\u0017PI#(#\u0011,M!\nv,\u001cuUoV\u0012'Bw+QK2rK\u001eO)!y*\u001d^2'\u0019%<f\u0001\u0005Nt\u0012s",
         "\u0006\b\nJs-\b\u0001MBt6E\u0000\u0000\u0003_\u0001\u001c(AKQt$\u0000a\u0014v\u0005\u0004\tuATz]*@Lc\u0013\u0019ZSS/,\t\u001eLqS\u0007%\u000bB`X\r)ZQMX\r3)CM{\u0011\u0018\fp`[\u0015.\u001aM\u001fW\u000b:\u000fOfPuY\nLq,\u001b\u001f=nK}$_8\u0013jV'?Taj[",
         "=ks\u0018Mq\u007f< \u000b3u~)d\u001aUb_2{\u001av\u007fg7\u007f\f3 z(a\u000eU$8!#w",
         "35.\u0003~3ag;\u0003C+c<0C.\u0010`Yf@-6>d:B)+\u000ein\u00002nr;+Z!Q",
         "\b$cN0Z\u0019\u007fn\u0010T\u0002\f1`\u007fj\u0014\u001b!~D>U\u00000\u001c",
         ")s\u0007$%\u0018$8\r4O\u0003)>\t##1}\u007fW}O\u000b6s\u0015\u007f(X%=UD",
         "L!\u000e Ad\u001es\u001b |o\u001d!w \f|\u0011/LtMg\u0000MG'AwN1\u0015b\u001bdq",
         "\u001e&'\u0018+>ImtN\u0010=C({F|\u000f\u0015l*\u001c(X\u0017(z\u0010|\"C4kG\u00107C.}Lp=Vki!",
         ":9.7|\u001a38t\naB*\fqv{x1\btmiXV\u007fz6aYm,ix|$o:q;l^;&`l\u0000",
         "+w${$iy%1{\u0019`rv4?\u00197'*c7uzl|0E",
         "Jgk\u0001Y[@*5\u0000'6mn[)F\u000fFu7\"\u001a]WVU<\u0018=pqn\u0003B\\\u0014Vm\nV\\pV0\u0018n?XHZEX=`[c\u0013Z\u0000k(`Di\tgqE\u0002k\u001epyW$\u007f\u001fvF;2c\u0001i)h\u0002U\n\u0015Um%w\"G/[#g\u000fcQzAg\u0014IZJx\u0019\u001dRis\u001e\u001d_[+\nAMXHk1\u0012^\u0016U\u0016",
         "u^\u000f.Q\u0001#HQ)l\u00012\u0019j\u0012=\u000fL\bP\u000e\n\u0005~V_2\r\u0019Pdo7 \u001eB[\n?\u0011^R~o. \u0002f\\N-%/qpOi\r\u0018cg\u000e/U\u001bug\u0007\r\t!Udtj7\u0018!HW\r\u0006\tYnG\u000b<=DPp9\u000f6epQ\u000b\u0010?pKMmS\"TTsRV\b\"\nUk\u0005\u000epK69\u000b\u000f|JY9\u0015\u000fz5Zc\u0006\u0019d_F(\u0011\u0014\u001e\f\\n\r\u0019%_O \u0010d\"\u0004\u0007l\u001e\boOQ?l",
         "m\u0017\u0013\b\u0002#q\\\u0004\u0005x,-\n<O\u0006\"SI\u0012\u001f&5l\u007f\b\u0016\u0003/n}73\u001c\u0010oEF*=1M_#75\u000eh\u0019\u0006\u001c!uoYFE;\u00111m\u000bD\u0012\u001b~^\u0019\u0010\u0000xbB(I7\tz`&/) l^\u0007D$4{e\t\u000549z\u0019?JC/_CHH\u0002\u0007Z[\u000buA5`\u0017\u0015\u000f\u0015)q@y",
         "\u001e\u007fCB\u0004\u000fB)\u001d\u0001h\u0013\u00155\u001bu\u000f\u001f\u0011NBTT\u0012\u0001u\u0011G\u001a\u000f|",
         "\u0005\u0010(+gR\u0019[?&\u001d]E\r\u0000jrH\u0004d?(PuXy\u007f3q`\u0011]'9Qi\u0002M3fZ\\9E\u001d/ A,d>-yV\u0017\u001e\f0qi O\u001d,^yWA>:fF([r2w_\u0011F}\bbb\u000fS\u0013\u0010 h.}|=eR7\u001e\u0018\u0017scQz~\u0016mTRd V#A\u0012^;0'\u0003\u001b\u001cB",
         "B#.\u001b\u001b^\u0010q;\u001b&]\u0003\"-LZ[\u0005O>@Y\r\u001bq/\u001bTS\u007f",
         "\u0006\"\u001e>\u000bL\u0002z\byqC\b>-o\u0015Q\bBMv\u000bL\u0007y\u00197\u0010]e",
         "w\u0004/b $~\u000fwd\u001dc+\u001f$%ft\f\u001052f\u0019\u007f\u000bu>`\",\u0018;#\u001d ,](\"&s?\u00135_",
         ";\u0014\u0003vOMa\u000f\n>?J,Z\\sRmY\u0004f}cMa\b\u000bsp\u001f@;C4\u0000\u007fk<t#`D@2Z/auk\u000e\u0007\u0000AM:2j+Y\u0015<\u001dv2bh9\u000fj-\u000e^f\u0018P\"b\u007fjL`\u0001E\u0015^9[w\u0005\u0016X\u0016U|\u000ftQ\u0006\u000b\u0002PjCLC\u0016\u0002c\\\u001a{L\u0003\u001e1HH NUg\u001b:",
         "\u0017_'Vuf\u0017]&\u000fH8Q\u000b2i\u000e\u001f\u0013F\u001cs\u0010l\u0004\u0017n^\u00131\u0016n\u000b\u007f\u000b9;\u001c\u0016B+\u000f6Y\u0019\u000e\u0003-#y9t1'\u000fv\u0015u+\u00174Ni\t\u0006\u0011\u0004H\rx\r\u001d:{<}+=\u0013\u001c-_\n/\"\u001a,\nx!\"c7\u007f\u0005\u001b\u0006}\tv\"&\u000fBmh)\u0003EYh2r1A\u00184\u000b!7\u0013YW",
         "\r^8\"\u0013W\u0005L'$m\b\u000e@(|\u0001:\\\u0005q&Sm\fQ2}\u0000\r\u0006Dwim",
         "(hG\u007f1n\"}\u0002k\\k*y]~0Y{;\u0001!m\u000e(c\r!86$;]d\\",
         "9\"C[0V8 R^I\f4=\\E%>f|\u0002\u001api`+\u0000C4R38N^IP% \rN3\u000491Z\"p\u0003e A\u0019#\u0010+=<",
         "\u0019\u0014I1\u001d^KF\\1 ]_5Uw\\M$H\t2Q\u0003X\u001aLhB<",
         "5\u0005,\u001dZ\u007fo\u001e%U*x\"KLGa\u007fK:_xJ@m:|YQZ0;%cIxo=eDmo79Lk\u001aSN\u0019HCIwO7NE\u0015tC#yle C].KLTj\u0016s\\OSA -\u0017ACj\u0000d\u001e\u0016Mg\u001cQ\u001f{\\B8G`umQZLc\u0010ZS\u0006%'\u0014du\u0018lA\u0010&|Z\u0015\u001e@!o\u001a.MSorg%\u001e\u0017l1\u001bw[M\u007f\u000e",
         "#.m]q;)0mD\u001c#/0fHp\u0011{q=\u0011'F{0g\u001ep</,vI\u001c\u007f>-7Cf+\"<`/%:#}jUq&2*\u0006\u0016`'s |B|6$L",
         "\u0019(\u0016|Vt\bs\u001b\"2*\u00196/ B6p}PpCu\f/\u0015*PJ",
         "Xbx\u0004LyD)o\t6v\u0018\u007fy!T|\rhT#uaZ,*$GOE\u001f~\u0001wVFmX\u0006X^r+\"Fw*_3H\u0017S*]n`\u0001Yr[km9d]j3l+xNEhkI\u007fbw<h\u0013\fi\f4[\u0000}Nd\u000ewAy~mb.BHYU\f^&\u000bO\u000e7SyT}\fnm\u0003D.\r3\u0012",
         "&\u0002%t?~6Q$)@k)\u0010\u001dw0~$\u000e&#qe5l",
         "*\u0002a}\u001d\u001ey\u00043<~B}\u0012=%\u0012p*Ub|F'+\u00038-\fVj\r#,~",
         "4A\u007fVG\u0010c\n,\u0000|\u0013iO#\b\u0010!=\f}_Ev=O\"^\u0010\fiS3\t|",
         "OL3(DCEYv<)FM]))Et\u0019\u0019sv)LM[/#IFX\u001e;NFNZG$.L[\u001fSI"
      };
      g = var4;
      String[] var5 = new String[61];
      var5[1] = "java/lang/Integer";
      var5[2] = "java/lang/Float";
      var5[6] = "java/lang/Void";
      var5[9] = "java/lang/Long";
      var5[11] = "java/lang/Boolean";
      h = var5;
   }

   private record MioType0053(Supplier<Vec3d> a, float b, long c) {
   }
}
