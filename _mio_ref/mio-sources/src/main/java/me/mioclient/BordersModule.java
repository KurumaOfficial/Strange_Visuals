package me.mioclient;

import java.awt.Color;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;

public class BordersModule extends Module {
   private MioType0042 m$$WRFWstvuGTclGs4Aq0xfc3aZW4Npngcw5K0Dslf7BiRDBJ6zwcfQmKejO5ypRAHUejN3KSsrtg1zW8CDq0m4jWsswvAsTGni1;
   private MioType0042 m$$5GeH9LVZEmKPZiZvx3SJIyqEk61sd9thMlxEMrtSiPrv35aXSK41AmpLvAhrx2waPzSEnWNkavI0YRdg4JEa3bZ0Qbkzfrtk9;
   private MioType0042 m$$q8vJCQxBpBUIaTfydojwoyjFXpJVhcQF9hrbNH4uDnHmhSZzTA08Srr29KQdDEJbZG6BuJajmQGHoxpSjqBBCxK17qStKTftV;
   private MioType0042 m$$39dpdbt0by902CzxgFPNAWnn3enyIT2T1O9QpTnC0TNNA8xfXpxGYgnK64PX7haE0AExjGgvexOxBFJlGrf5IutN0KvOBMxSm;
   private MioType0042 m$$MdPtSDkqrhRdB0MPty5VpQMQmz7LOShB5IDXq87m05cnYKR12C0GXzyFjiq4GePVmS2MiznFOkSE6b5X5Bc7JXbh58HwGF3QS;
   private static int protectionSeed = -1555024915;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public BordersModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      BordersModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioEnum0731 var4 = MioEnum0731.MIN;
      String var3 = "~";
      MioType0042 var2 = this.m$$MdPtSDkqrhRdB0MPty5VpQMQmz7LOShB5IDXq87m05cnYKR12C0GXzyFjiq4GePVmS2MiznFOkSE6b5X5Bc7JXbh58HwGF3QS;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      MioType0042 var2 = this.m$$WRFWstvuGTclGs4Aq0xfc3aZW4Npngcw5K0Dslf7BiRDBJ6zwcfQmKejO5ypRAHUejN3KSsrtg1zW8CDq0m4jWsswvAsTGni1;
      Color var3 = (Color)var2.getValue();
      if (var3.getAlpha() != 0) {
         int var5 = -306043027;
         BordersModule var4 = this;
         BordersModule.MioType1627 var10000 = var4.m$$kdyKeN0drIMQ1UpeJVD3vCDZMvY3UguVs1GdwhB49z5mXVyQ9XDrF3p9YhSgELK9wRc2aw0g9a4xEluGTsWyPUNBUjGRnyGOz(var5);
         MioType1208.MioType1212 var6 = var1;
         MatrixStack var10001 = var6.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
         MioType0042 var7 = this.m$$WRFWstvuGTclGs4Aq0xfc3aZW4Npngcw5K0Dslf7BiRDBJ6zwcfQmKejO5ypRAHUejN3KSsrtg1zW8CDq0m4jWsswvAsTGni1;
         Color var10002 = (Color)var7.getValue();
         MioType0042 var8 = this.m$$MdPtSDkqrhRdB0MPty5VpQMQmz7LOShB5IDXq87m05cnYKR12C0GXzyFjiq4GePVmS2MiznFOkSE6b5X5Bc7JXbh58HwGF3QS;
         Integer var9 = (Integer)var8.getValue();
         int var10003 = var9;
         MioType0042 var10 = this.m$$q8vJCQxBpBUIaTfydojwoyjFXpJVhcQF9hrbNH4uDnHmhSZzTA08Srr29KQdDEJbZG6BuJajmQGHoxpSjqBBCxK17qStKTftV;
         Float var11 = (Float)var10.getValue();
         float var16 = var11;
         int var15 = var10003;
         Color var14 = var10002;
         MatrixStack var13 = var10001;
         BordersModule.MioType1627 var12 = var10000;
         var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, var14, var15, var16);
      }

      MioType0042 var17 = this.m$$5GeH9LVZEmKPZiZvx3SJIyqEk61sd9thMlxEMrtSiPrv35aXSK41AmpLvAhrx2waPzSEnWNkavI0YRdg4JEa3bZ0Qbkzfrtk9;
      Color var18 = (Color)var17.getValue();
      if (var18.getAlpha() != 0) {
         int var20 = 1807950162;
         BordersModule var19 = this;
         BordersModule.MioType1627 var32 = var19.m$$snv8E9u5mb65aZkHWt7yA4vtUs3WqkFxEnsJuguBrT0OXmeHyuD09UvpSz6DMxHQRi2pzR4vPMQJPNouNUfpOiGLGyRuPh9Hh(var20);
         MioType1208.MioType1212 var21 = var1;
         MatrixStack var33 = var21.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
         MioType0042 var22 = this.m$$5GeH9LVZEmKPZiZvx3SJIyqEk61sd9thMlxEMrtSiPrv35aXSK41AmpLvAhrx2waPzSEnWNkavI0YRdg4JEa3bZ0Qbkzfrtk9;
         Color var34 = (Color)var22.getValue();
         MioType0042 var23 = this.m$$MdPtSDkqrhRdB0MPty5VpQMQmz7LOShB5IDXq87m05cnYKR12C0GXzyFjiq4GePVmS2MiznFOkSE6b5X5Bc7JXbh58HwGF3QS;
         Integer var24 = (Integer)var23.getValue();
         int var35 = var24;
         MioType0042 var25 = this.m$$q8vJCQxBpBUIaTfydojwoyjFXpJVhcQF9hrbNH4uDnHmhSZzTA08Srr29KQdDEJbZG6BuJajmQGHoxpSjqBBCxK17qStKTftV;
         Float var26 = (Float)var25.getValue();
         float var31 = var26;
         int var30 = var35;
         Color var29 = var34;
         MatrixStack var28 = var33;
         BordersModule.MioType1627 var27 = var32;
         var27.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29, var30, var31);
      }
   }

   private BordersModule.MioType1627 m$$kdyKeN0drIMQ1UpeJVD3vCDZMvY3UguVs1GdwhB49z5mXVyQ9XDrF3p9YhSgELK9wRc2aw0g9a4xEluGTsWyPUNBUjGRnyGOz(int var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ChunkPos var2 = ((Entity)var3).getChunkPos();
      ChunkPos var4 = var2;
      int var10002 = var4.getCenterX();
      ChunkPos var5 = var2;
      return new BordersModule.MioType1627(var10002, var5.getCenterZ(), (488862131 ^ var1 >>> 4) - 1925132360 ^ protectionSeed & var1);
   }

   private BordersModule.MioType1627 m$$snv8E9u5mb65aZkHWt7yA4vtUs3WqkFxEnsJuguBrT0OXmeHyuD09UvpSz6DMxHQRi2pzR4vPMQJPNouNUfpOiGLGyRuPh9Hh(int var1) {
      int var10000 = ((910165978 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (910165978 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1555024898;
      MioType0042 var7 = this.m$$39dpdbt0by902CzxgFPNAWnn3enyIT2T1O9QpTnC0TNNA8xfXpxGYgnK64PX7haE0AExjGgvexOxBFJlGrf5IutN0KvOBMxSm;
      Integer var8 = (Integer)var7.getValue();
      int var2 = var10000 * (1 << var8);
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var20 = ((Entity)var9).getBlockX();
      long var10 = 4634204016564240384L;
      double var12 = (var20 + 64.0) / var2;
      int var3 = MathHelper.floor(var12);
      ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var21 = ((Entity)var14).getBlockZ();
      long var15 = 4634204016564240384L;
      double var17 = (var21 + 64.0) / var2;
      int var4 = MathHelper.floor(var17);
      int var5 = var3 * var2
         + var2
            / (
               ((-929883916 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var1) & 0xFF)
            )
         - (((533972763 + (protectionSeed ^ var1) ^ 17) >>> 10 | (533972763 + (protectionSeed ^ var1) ^ 17) << 22) - (var1 << 16) ^ 1369971190);
      var10000 = var4 * var2
         + var2
            / (
               ((-929883916 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var1) & 0xFF)
            );
      int var19 = (-2125278732 ^ var1 << 3) + 10702899 ^ var1;
      int var6 = var10000 - (Integer.reverse(var19) - protectionSeed);
      return new BordersModule.MioType1627(var5, var6, var2);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\b\u00eey;v\u00fdt",
         "\u0095\u0096\u00e4\u00c0m\u00a1\u00c2u\u0003\u000e\u0084\u00eb2\u00bc\r\u00cbG r\u00beR\u00a5\u0000\u0016\u00da\u0089x\u00c1\u00f4w\u00d9\u0081Qi\u008d\u00ca"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -7463968990980941432L,
         -3514405351580917192L,
         5380432727764714564L,
         6014723865470507443L,
         -4842906222443231244L,
         4434344025380451376L,
         4845347319689935182L,
         -6973425579456819986L,
         -8376756313208070018L,
         2921556544631068133L,
         -6962261486488710523L,
         6346419735823161466L,
         -8092190585772745651L,
         2046741561096198443L,
         1378413908167783325L,
         -5107152205567318421L,
         -3826518343179153236L,
         -7445574345881887546L,
         4987495951569927490L,
         -8060078322856772238L,
         -1346854418560296718L,
         6076366122692941680L,
         -1878703129687304406L,
         3157609958163652501L,
         9031511564237267701L,
         -3332641639629238586L,
         -2615749386231317536L,
         847270092740638800L,
         -2969309063805233356L,
         -4435551895686984222L,
         -3019549643487448388L,
         -5891198392740340903L,
         3965242520796133674L,
         -6190194255690664848L,
         -6583691382188371032L
      };
      g = var2;
      Integer[] var3 = new Integer[35];
      h = var3;
      long[] var4 = new long[]{5079223851059636779L, 3493017461696288454L, 6714604157043121354L, 4110088430906500702L, 8229382415675932319L};
      i = var4;
      Long[] var5 = new Long[5];
      j = var5;
      Object[] var6 = new Object[]{
         "I\u0012sU\u001c(T\u0007+w]%L\u0001",
         int.class,
         "\u0001\u0011h\b<X\n\u001eyG[Z\u001f\u0015y\f`",
         "-k\u007f\u0001qR#b8\tvIncuHmP\u0018H6\u001esH1]\u0002\u0014\u007fT\bT\u0016\u0007lZ\u0010\\\u001e\u0001!Vtcb\u001e@hto9\bme\u000fG)U-_,9\u0013?(\t\u0004w'\u0006lEy82\u001b`G\u0014tb$kk$9\u001f<*i\t{:Z{K\u0005W2\nHL!if&wT\u000fE\u0019[]",
         " \u001e\u0016\r++.\u0017Q\u0005,0c\u0016\u001cD7)\u0015=_\u0012)1<(k\u0018%-\u0005!\u007f\u000b6#\u001d)w\r{/y\u0016\u000b\u0012\u001a\u0011y\u001aP\u00047\u001c\u00022@Yw&!Lz3rp\t\u0002N\n6<tM[\u0017:>\u0019\u0001\u000b(1\u0012)Lv0p\u0010\u0004\u000eSV!2\b\"[\u0006\u00125,\u001c\u000f*--\u00020pW\u0007` _\u001c4\n\u001d.!\r\u000e\u0016*$\u0013S\u0001*-8=a1/\u0000?/^T'1\u007f?{16\u0000#\u000bY\u00105\u0005\u000e\u001cu\u0011q-9\u000ebP7u:\u0018bY\u0015)\u00008a*r\u00179LM\t\u0015&(4k\u0019\u0013\u001c\u001c)U.!/\u0017\bu\u000f\u00130\u001e\u001dN\u0013us\u00039Q-",
         "\u0015Gfh\u0004\u0013\u001eHw'l\u0013\u0010Gd",
         float.class,
         "rVSx\u0015j|_\u0014p\u0012q1^Y1\u0014GF\u0006%Y\u001a}gR+v4kfP\u0017$:Pvp\u001ag\u0017SL\u0003(-\u000b3EU'^\u00180eE\u0018y\u0015Q{]\fb\u001eIkj\u001eo\u001f1Q[:!JCX|D]\r|JW3^\u0005meW:e\u0010S/dEz\u0018vN`4@>4OvKv\u0015",
         "~\u000b\u0001T7n~\u000b\u0016\b;ad@\u0016\u0016;tc1AOb0",
         void.class,
         "|Ph\u0016/2rY/\u001e()?Xb_v\n_o2!u<T_\u007f\fud#\u0007.\u0010\n'{E\u00125\u00102\"p\u000e<\u000e-cR5554hx\n\u0018/\u0010KE-\u000e\u001c3)]v\br5UYt*'\bea\u0000O\u00076^V\"\u000b\u0000oKf\u001e>\u001e\rXm\u007f=\u000f\u0016^\rp\u001c7%|Z!2\"",
         ";%\u000e-\u0002D0*\u001fbcJ;!\u001b8",
         "#r\f\t4Z(}\u001dFIB;z\u0014\u000f",
         "\r dX/\u000e\u0003)#P(\u0015N(n\u0011\u00165*t$Vq\u001b**8Wt,\u0015?9L7\u0010\u0002)x\u0003\u007f,'\u0010\u000e|\u001302\u0002\u000e|\u000e#Rw{\u007f\u001f0S&r\r\u0010\u0002\u0014$\u0013X0%\t\u0010}qwR%#<\u0001\u000fUY+(\f0X#p\u000fE\u0002;Tq\u000fl\u00134\u0019\u000f\u0019\u0007\u000f5V\u00132B\u0014",
         ",*]EO\b\"#\u001aMH\u0013o\"W\fc$6\n\u0016DmQ\u000e\"6\u001bJ .+\"Nh_w\b\u0017C_63x\u0004\\\u0013\t#<\u001b~o\"\u000f)\u0015od(\u0003x\u0006Bd(\u0019\u000b\u0014BG42.'og0\u00048\u001a\u0010k.\u0010-\u0018ilPs(\u001b~\u0010>5\u001f9DA\u0001u\u001aDej\u0002\u0015v6eg",
         "~A{m-P~Al1!_d\nl/!Jc{8wv",
         "\u000fR9wf=\u000fR.+j2\u0015\u0019.5j'\u0012h|`9g",
         long.class,
         "X-w\u000bo~X-`WcqBf`IcdE\u00170\u00101%",
         double.class,
         "<y\u0007\u0015a:7v\u0016Z\u000b9#z\u001d\u0011",
         "mzS=jb6~P\u0004ub.\u000b\t|zfR>\u000figi6?Ro\u001a",
         ")j[%UX c\u0006&4Bvn:1P^}\u0012\u0018:Y^vv\u0019g_#",
         "m|!\rt)1>i\u0001\u0005>{lz\\t\u0018:\u0006!\\\u007f\u001a\u0012\u0019 m}6\u0015\u001eU\u000b{\u0010\u001b\u0012\\NT`\n/dn~b\u0018,fPOgf2$UU\u0005&\u0019(`I!\u0019{a\u0001T;\f/TtFj(\u001ar\nl$o/(Y9+\u001a$d\u007fY \b1AmC\u0011\n\"Vjc*\u0018\u0007k0y9:=\u007fTxd<@\"\bc`* (O}1W",
         "pdntV\u0005(7'lf\u001et{\u007fl\n,\">#4X{sfc2\u0007\u001b\"vq3f",
         "\u0007\u0002(,\u001b\u0007_Qa4+\u001c\u0003\u001d94G.UXel\u0014y\u0012\u00034.M\u001d\u0013^2S",
         "yV\u0001\u0007*P!\u0005H\u001f\u001aK}I\u0010\u001fvy+\fLG+.lW\u001d\u0005|Jm\n\u001bx",
         "\\,.\u0017wRY<5\u000fJ@\u00037?\u0019\u0014G\u0003-;evV\u00062f_(E_2V",
         "\u001f\u007f8w2%H{(#\u000e!\u000e=1\u0011H\u0006Lp\u001f\u000bVu[!m&U(IX\b\u0007M d*\u0015:m\u0016io\u001avE4|O:\fw>P@\u0016\rm\u000ekxjq@\b[~\u000e\u0000K\u0004eM?\u0005m$L*.'L6},/r>8}U4\u0007C\u0002YK\n\u000ed?Ptn\u0010o\u001a\u001aokJ0{F}l1n.LaT",
         "0&\r\u001d'(a6\u001f\u001cF-7;\u0011C*\u001fa|@\u0018~H&%\u001cY ,'x\u001a$",
         "\u00029o*\u0016\u0002Ap!2u\u001c\u0010eL\u000f$\u0012ntv\u0013\u0013\u0018\\*y/\u0014\u0004r\u0018I*9\u0003`',\"\bCp\u0002I39\u001fD h0<2S\fit\u0014\u0005A\u001b(2L\u0006W\u001b!\u0010\u0010<w\u0018Rw.\u0005\u00034q\u0010\u001f\u0014{\u0012a\u0016% f,V$\u0016+G\fw\u0016\t\"R7kpJ?v(UOE\t\rtb-\rH@)\u0010~E\u0015Y0j7\u0004\u0004\u0006I.?\n\u001c_2mvD\u0004<",
         "&\u000fOXr\\r\n\u0002\u0003\u001e4S\u000b.4\u007f\rx\u0010B?#_i3 !!?N\u0014\u001b\u001e{^*3\u0018\u0017o^N3E\u0005W=f-/Xa?^>\u0016\u000ec\u0002UM\u0015YP\u000bY\u00140\u001fR\u001cN\u001c\"9F\u001dH#N/Z\u0003WL\u001d\u001fl\b+0\u00188N yJ.>^\r]4\u000f\\^\u0016w??eu\f(\u0013C\u001cs\u0003l\u0015\u007f\u0019|\u000bj\u0015\u001b\u0018!\r\u0017",
         "T\u0011\u0019\u001c\u0000S\u0007_\u001c\u0000pHR\u001f\u0015\u001a\u001cz\u0006^N@O-S\u0018\u0017A\u0000]X[\u0014\u0016pQ]\u000e\b\u001b\u0014P\u0000\bu",
         "A V\"rBKgHs\u000fGV4lY^I(%VEiC\u001a{Yyn_4Ii|CX&v\ftr\u00186SieCD\u0002qHfFi\u0015]I\"n^\u0007J\bd6]\u0011J\u0001Fjg1Ir!T^EeQFeO=CA@_{ }vrlp\u0001]W@sy\u0014fK&0d0yu\u00191\u001d\u001et\bboH\u0014h0&7\u001cCh]}3\u001fzdRtrD\u001ee\u000fr\u000f\u001e\u0002yR)5@\u0011 R\u00191I\u0005i\ncq\\\u0018{0",
         "^g_U\u0002.\nb\u0012\u000enr\u0014~2\u00151R\u0012'7\"2M,r\b%\u0000H>f\u0001\u00112X3G\u000e4\u001cM\u0006\\50-LVT\nY\u0002w\"q\u00166\ftP|T)1KW\\P\"3w\u000b#\u0004.\u0000D4wS0So%e\u0011\u001aW(!p+%\n[\u0015f0\u001a\u0002~.@!%\u0014n\u0014\u007f\u001dh^(\u0014zP\u0012\u0004}\fvoV\u0005k\u001e!\u0015\u0016\u0010v\f\u001b",
         "\u00137\n\"\u0004 B'\u0018#e%\u0014*\u0016|\t\u0017BmG'_@\u00054\u001bf\u0003$\u0004i\u001d\u001b",
         "49he\u0015\u001a=05ft\u001b`?:b\u000f\f\r=5u\t\u0007i<hst\u001do,*~\u0010\u001c2*W",
         "\u0012}^I\u001f\u0005\u0007o\u0011Sq\u0004\u0018t@e\u0010\u001c\u0004NHc\u0016\u001d\u0015vB/\u001a\n@r\u0013V\u001c\u0005\u0004t/C\n\u0002Cb_HI\u0001\u0014\u0012",
         "O\u0013r\u0019*\u0010\u0013Q:\u0015[\u0007Y\u00031B%R8\u001e7\u0019>\bK\u0012#v8\"*SuU\u0012^\u000bS\u0017_`=\fL\u0004T\u0016\u0004\u000em7K&(\u000fsrc\u000b\u0007\u0018o;Y\u0017ZDr4\\\u0000\u0010Kc\u000fT\u001b;/Np\\)8IQ\u0012a\u0002 -i-Y\u001d?\u001bW\rE\u0014&:^\u0010Y\u0003\u0002Do*$'\u0000\u0018R,@&]\u001e/q\u001c=Y\bO{[#\bu",
         "d1R{\u001b\u0003'x\u001ccx\u00177=sw\u001c\u00057A\u001d\"\u0003\u0019e;Gw\u001b\u0015Z"
      };
      m = var6;
      String[] var7 = new String[40];
      var7[1] = "java/lang/Integer";
      var7[6] = "java/lang/Float";
      var7[9] = "java/lang/Void";
      var7[17] = "java/lang/Long";
      var7[19] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Borders";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Shows region borders on your screen.";
   }

   private record MioType1627(int a, int b, int c) {
      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         MatrixStack var1, Color var2, int var3, float var4
      ) {
         double var5 = var3;
         if (var3 == -1) {
            ClientPlayerEntity var10000 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var9 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
            ClientPlayerEntity var8 = var10000;
            var5 = ((Entity)var8).getLerpedPos(var9).y;
         }

         double var11 = var5;
         BordersModule.MioType1627 var10 = this;
         Box var7 = var10.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var11);
         MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var7, var2, var4);
      }

      public Box m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(double var1) {
         int var3 = this.c / 2;
         return new Box(this.a - var3, var1, this.b - var3, this.a + var3, var1, this.b + var3);
      }
   }
}
