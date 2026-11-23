package me.mioclient;

import com.mojang.blaze3d.pipeline.BlendFunction;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;

public class MioType0546 implements MioContract1620 {
   protected final String m$$XzFV1udFd61DBVFmRkXDSTmTP74GoU9fFXTCS5gXjLLcCWwTuZi5F6EKUwgrx0FU1Sb1UNX1U73kwLuBFXIuOWWik6tzqh3w7;
   protected final String m$$W7IhYPs0fZ08Uz9aNb2hGjcM4LjPYJd6umvhEACecVPiuFOQFvuR6L7qBsmMWUPcmo7QS7DKiETuriK9vW7SSuwEGhpYRiX6u;
   protected MioType0600 m$$WmWl8gdhwRrh36puxmVP7AXEsVDO5l2JQJUK1KYbzp8yZ9zhr2ekZ69opFNJsA6QUYfzBupjuOOZODN96ZpHyNMj6BP280mFd;
   protected MioType0476 m$$I7M6u5339GmCqA8x3j93kNCJa8SJRqc7O3DCPreVbH99tWqegIu20BfZr3rUEJl6xb3sYmZrm3hZIQO57XaaRdH96NagakeV7;
   private static int protectionSeed = -1875886360;
   private static final long[] j;
   private static final Integer[] k;
   private static final Object[] x;
   private static final String[] y;

   public MioType0546(String var1, String var2) {
      this.m$$XzFV1udFd61DBVFmRkXDSTmTP74GoU9fFXTCS5gXjLLcCWwTuZi5F6EKUwgrx0FU1Sb1UNX1U73kwLuBFXIuOWWik6tzqh3w7 = var1;
      this.m$$W7IhYPs0fZ08Uz9aNb2hGjcM4LjPYJd6umvhEACecVPiuFOQFvuR6L7qBsmMWUPcmo7QS7DKiETuriK9vW7SSuwEGhpYRiX6u = var2;
   }

   protected void m$$BiQbh1mDbauttvKjTYGaAd1vIs8WZMgC68i3wMDDHgM6Cluxph0nLrFm6GC84cexAtbdpOohPkjg4UQOESYH9Nypz0cClKIUG(int var1) {
      String var10002 = MioType0590.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(
         this.m$$XzFV1udFd61DBVFmRkXDSTmTP74GoU9fFXTCS5gXjLLcCWwTuZi5F6EKUwgrx0FU1Sb1UNX1U73kwLuBFXIuOWWik6tzqh3w7
      );
      String var10003 = MioType0590.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(
         this.m$$W7IhYPs0fZ08Uz9aNb2hGjcM4LjPYJd6umvhEACecVPiuFOQFvuR6L7qBsmMWUPcmo7QS7DKiETuriK9vW7SSuwEGhpYRiX6u
      );
      int var5 = (
            (((205139417 ^ protectionSeed + var1) >>> 7 | (205139417 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((205139417 ^ protectionSeed + var1) >>> 7 | (205139417 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      String var4 = var10003;
      String var3 = var10002;
      MioType0546 var2 = this;
      this.m$$WmWl8gdhwRrh36puxmVP7AXEsVDO5l2JQJUK1KYbzp8yZ9zhr2ekZ69opFNJsA6QUYfzBupjuOOZODN96ZpHyNMj6BP280mFd = var2.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(
         var3, var4, var5
      );
      this.m$$I7M6u5339GmCqA8x3j93kNCJa8SJRqc7O3DCPreVbH99tWqegIu20BfZr3rUEJl6xb3sYmZrm3hZIQO57XaaRdH96NagakeV7 = new MioType0476(
         this.m$$W7IhYPs0fZ08Uz9aNb2hGjcM4LjPYJd6umvhEACecVPiuFOQFvuR6L7qBsmMWUPcmo7QS7DKiETuriK9vW7SSuwEGhpYRiX6u
      );
   }

   protected MioType0600 m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(
      String var1, String var2, int var3
   ) {
      BlendFunction var10002 = BlendFunction.TRANSLUCENT;
      MioType0546 var4 = this;
      String[] var8 = var4.m$$09uXVqicIXJSrVQ43iyKJWYJY7FmnzcEoo5ssftkagNYSiyVT2lgdRcWS5wd49QZyisQ2FXEjeF4LpqQEiQSr9bYoTXKYL2UD();
      BlendFunction var7 = var10002;
      String var6 = var2;
      String var5 = var1;
      return MioType0600.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5, var6, var7, var8);
   }

   protected String[] m$$09uXVqicIXJSrVQ43iyKJWYJY7FmnzcEoo5ssftkagNYSiyVT2lgdRcWS5wd49QZyisQ2FXEjeF4LpqQEiQSr9bYoTXKYL2UD() {
      return new String[0];
   }

   @Override
   public void m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(Runnable var1) {
      Runnable var2 = var1;
      var2.run();
      MinecraftClient var3 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Framebuffer var5 = var3.getFramebuffer();
      MioType0546 var4 = this;
      var4.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var5);
   }

   protected void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Framebuffer var1) {
      MioType0546 var2 = this;
      var2.m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw();
      Framebuffer var6 = var1;
      MioType0476 var5 = this.m$$I7M6u5339GmCqA8x3j93kNCJa8SJRqc7O3DCPreVbH99tWqegIu20BfZr3rUEJl6xb3sYmZrm3hZIQO57XaaRdH96NagakeV7;
      MioType0600 var4 = this.m$$WmWl8gdhwRrh36puxmVP7AXEsVDO5l2JQJUK1KYbzp8yZ9zhr2ekZ69opFNJsA6QUYfzBupjuOOZODN96ZpHyNMj6BP280mFd;
      String var3 = this.m$$W7IhYPs0fZ08Uz9aNb2hGjcM4LjPYJd6umvhEACecVPiuFOQFvuR6L7qBsmMWUPcmo7QS7DKiETuriK9vW7SSuwEGhpYRiX6u;
      MioType0091.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4, var5, var6);
   }

   @Override
   public void m$$laayHm29Pr2vXWPgTxMLLztkT2nOsfia8tFdTdr1qF8urKeyN8rvKkLnH0JxGawMz8VxyLSsoOZWej3I6CJnDccoiisVQdVFw() {
   }

   @Override
   public MioType0600 m$$uiqgtPA5fL2omLT5D6dDOH9t2W01xPJdRxXciVVA5IFYo2XN5FkUFEuQI9HP83S5vW1Fg9BTKqk2pepawKCnSgcgFC6X1Hal2() {
      return this.m$$WmWl8gdhwRrh36puxmVP7AXEsVDO5l2JQJUK1KYbzp8yZ9zhr2ekZ69opFNJsA6QUYfzBupjuOOZODN96ZpHyNMj6BP280mFd;
   }

   static {
      long[] var0 = new long[]{
         6877982296246391527L,
         2014624731102313138L,
         -780472974871101586L,
         -3596273377747652626L,
         -4888343672422332885L,
         -5910863978371523453L,
         -1455226403918449651L,
         -4308238600753047115L
      };
      j = var0;
      Integer[] var1 = new Integer[8];
      k = var1;
      Object[] var2 = new Object[]{
         ";hZrW\u00065a\u001dzP\u001dx`P;t.1}F~v9\u001e>%E\u0007*\u000f\\2eI\u001c?55lt]\u0011\\8]k,e\\\r&\b\u0003>k\u0015QF\u001b1e\u001aJo;\u001elCEt_\u0010B\u001cww\";k\u0004Vw;ox\u0005qq<\u001cO sH3<5$tp#:HE\\R.\u001dN\u0004pz",
         ">DFU\u0016\u007f5KW\u001akg&L^S",
         int.class,
         "+C\u0007&H$%J@.O?hK\romz\u000em\u0018=w\u000e e\\zo\u001a\u0002HA1P\u001d\u0005\u0011]\u001d\u00141tg\u001d\u0011u\u0005\u0004\u0013Q=b\u0012?n\\=\u0014\u0002'rH3k9)\u0013A\u001at\u00043\u0017{\u0011H\u000f\u0016\u0013O|w\u0006\u0013vE3c:\u0003aP\u000e[\u001f\u0004td\u0004U\u0011<PcsT2\rp]!\u0014",
         "2*/P\u001e5;$,\u0019]8=$8\u001b@>\u007f5+\u000e\u001668+'P164+&8\u0006421+\u0011\u001d",
         "2-HY=\u0019G\rCV,V:\u0015PQ%\u001fR",
         "6F`L%fCfkC4)>~xD=`V",
         "\u0006\u0017d\u0017m\u001f\b\u001e#\u001fj\u0004E\u001fn^6\u0017,4\"9t\b!\u001c3;CF* \u0018NL\b\u0012=!(b\u001a\u001e\u0006\t6J\u0011\n6\u00129|\u0011ZK#8\\(\u0019\u001a.\u0011K%\\<\t(B=S:x\u0003l$S5$\u0019o\u0015%4\u000e\u001fo\u001a!\u0001>\u000eI%=E!\u0016E\u0007\u001b\u0001(90>Y\u0002\u00034F",
         "I4g\u001b\t\u0004G= \u0013\u000e\u001f\n<mR' K\u0001\u0010&\b_t\u001f\u0003B\u000b\u001fK'}\u001d92u\u0019~\"V$M>8\u00107\\f\u0000-\u001b\u00159j:\u007f%''qez0\u0016\u0000T\u0002$\u0012%2R;\u000eF\u001a\u0007@2\u0005:W2l$\r\u00132#E%<\u0006\u0012XL\u0004pC1*\u0010\u0019\u0004B\b u&!9&",
         "co\u0019\r{#co\u000eQw,y$\u000eOw9~U_\u0014 ",
         void.class,
         "(fu\u0000\u007f-(fb\\s\"2-bBs75\\2\u001f\"",
         ": C{\u001d_1/R4aF>/Tx_V",
         "_?\u0005R\u001f\\Q6BZ\u0018G\u001c7\u000f\u001b3pE\u001fNS=\u0005}7n\f\u001at]>zY8\u000b\u0004\u001dOT\u000fb@m\\KC]P)Ci?v|<Mx4|pm^U4|j\u001eLU\u0017`A;\u007fx7dw-B\u0007;zc8@~<\u0004\u0000=Ci@jF\naS\u0011U\u0006\u000f\u001cr:Vfcnr7",
         long.class,
         "Y*{\u001909R%jVQ7Y.n\f",
         "#sS,<k.w\u0004<@r~1_!,@*p\u0005|@)\"&\u000099,tpRF",
         "\u001cEKzm4VAHs\u001c7\n\b^`{.j|ac^\n\\ybO&o\u007f~[xB#\u007fH[PC=LHxSbnJnEXV\u0002]D\u001f@d9IjKu`,dDAh!(`X\u0019*ahZ|\u001eNd\u001f^_\u001e^X)LXA|r\u0018bMy+Y\u0003\u001b\u001bIjq<Wiv\u0011bbGIBo`nT$Z!}?@ZX-nR\u001d\u001b\u0015*|4[[_\u007f\u001cn\\T\u0018!wi@N\u001d\u0011&3IOUwl7JF$",
         "!Kw-\u001eY C(_B\u00174K{6V{}\u0015#\u0007]\u0001f\u007fM\u0007HghjV\u001bUG{s(9`@vN{o[uts~%\u001eBV\u001fo%dVii\"%Yx{kt\u001f\u001fyh`{ bI(qb.c`cHU\rxVz\u0014Saly~cy4@ZyTL\u0006KeVP\u0012`\u0018Wi_r&JG$/",
         "\u00172H\u0010]T\u0016:\u0017b\u0001\u001a\u0002n\u001c\u001f4hW7F#4tu,s;X\rO'n ;gl\u0007\u0012,\u0001P\\=`\u0005\u0003\u000bU-C\u001e\u0007_A\u0010|9\u0005Gp\n\u0017\u0006\u000bZt=r9YIBj\u001c;6GO-tX*fc4@,XrV/t/\u0005ou,\u001c\b5Qr\u0006n3 \fs\u001a-^\u001eF\u0012fFY\u0002\\\u0017V",
         ")bk\f/w(j4~s9<ze\u0004g)^fd &u tb0Ks~[DNnUNhMEl\u007fw9B2)G[IJ\u000fmHKxw\u0003kv]6o\u001cFjkBq8&lyw7Cq~KdLCW%{gsN(L~T?\u0010twIdbD\\Em_2\f\\\u007fa;\u000e\u0000&t}`p\u0002*g\u0010x>\u001f{snz2\f\u0016,u|j\u0019r/.9~~,t\u007fm\u007f\u0018fp|d\u000e",
         "gm\r2AOl9Y&*I+30i\u0015_'%P/GOjU",
         "j f\u0015Z?2{a\u0016\"&{6]1s(\u0005'g-D\"7yh\u0011C>\u0019KX\u0014n9\u000bt=\u001c_y\u001bQX\rn%/sy\u000ek\b8_xJC?*H9\f\u001b<<H0.G\u0006\u001cKCIy?hg`.H.\u0010Ap(r\u001a\r\u007fG\u001aA\u0011,_f(^\u00189dzN\u001d\u0005\u001d{Dq\\s6wg\u000f^\u007f%\u001a;\u0010M(&|q\u0014N!W'p\u0011K#5uqJACi+jN]:l}<\u001c\"|hvp\u0001B::f=q",
         "\u0002\u0017S^5>\u0003\u0000\u0010\u0000\n\u0011w\u0000|?k(\\\u001b\u001047zM8r*5\u001aj\u001fI\u0015o{\u000e8J\u001c{{j8\u0017\u000eC\u0018B&}Su\u001az5D\u0005w'qFGRD.}\u001fb\u0014F9j\u0017p2R8l(\u001c$N&sGO\u0014x-\u000f;J3Z\u0005]A|5J(y?]WJ3S4mnc}\u0003\u001b\u0010\u0002p{P\u001c-Wo9W\u001fIT4|Cx",
         "\u0002Zp\u000b(I\u0003R/yt\u0007\u0017\\hATarZM\u0000Af\u007faz>.oAAkANqD\u000fz\u001a)\u0012ue,7kBIc*\"a`eu_'M\u0010BQ|@K`dLh\u0019pTd\u0006L\u0016(u\u007fXz?/BDBxHNrGOw\u001e@E@@\\)-{@PY\u001e/wBX\u0015G @\u0004AlBv\u0016V>*F}ZK^l\u0014m\u0017;"
      };
      x = var2;
      String[] var3 = new String[25];
      var3[2] = "java/lang/Integer";
      var3[10] = "java/lang/Void";
      var3[14] = "java/lang/Long";
      y = var3;
   }
}
