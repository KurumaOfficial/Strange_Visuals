package me.mioclient;

import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.session.Session;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;

public class NameProtectModule extends Module {
   public static boolean m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = false;
   public MioType0042 m$$GuVkzHX6fShXelZO2qipJZgr7PPUPFJfsmJlYWFH12XUBk42fvplzngoBoPTa45M4FMmzoYToLfAg1YeDjKzINVz5HA7NtkNo;
   public MioType0042 m$$YJ9TzzRFb4t0MTbgymRwSNmd3zZMQP1TwyilF5yyftLgArSU7JYYf6JVdiWryjCXMXP8BiVRMLuLn1TTfD7xa83n0CTMFgNC2;
   public MioType0042 m$$e0Kr7zzTHUzDPSO3VDwP5zsW0YLfm5MW0N5tehC7AIhAh59S1pfNJNDja0Q1HBMv1kSsjcHOvdpHWLjm41oQWqX4GiGcLDGBa;
   public MioType0042 m$$H7R4Zjqtq4nfBvhT5syU0viXQdrqw17DgC3Uhtan0VdLPmdkUOG6LpFoqUnSlYIXqh59xDDKEFJHxuDMNHv16hRAKFeY5RU9O;
   private static int protectionSeed = -830188603;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final Object[] i;
   private static final String[] j;

   public NameProtectModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      NameProtectModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   public String m$$OAJeKimWntwdeHKCMkJRhNlDq3bhz0P8PPjtKdgUhZokmwQSp1xSM5Sq72dODEerIWrsSccbuhsOvao2ZUU0LGuz90pc9HAZm(String var1, int var2) {
      if (!m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh && var1 != null) {
         String var5 = var1;
         if (!var5.isEmpty()) {
            MinecraftClient var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Session var7 = var6.getSession();
            String var10002 = var7.getUsername();
            int var9 = (
                  (((476847424 ^ protectionSeed + var2) >>> 7 | (476847424 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                     | (((476847424 ^ protectionSeed + var2) >>> 7 | (476847424 ^ protectionSeed + var2) << 25) ^ var2) << 29
               )
               ^ protectionSeed;
            NameProtectModule var8 = this;
            String var13 = var8.m$$K2oK5d47rQm2vEIFu6aaYgDKoz0WqtKiMexwBYXInf8Kk88FkyibM6XuTYO2UDdFIvNyUv6xoS7McGSMrSR3m1fXyDBzHVcgU(var9);
            String var12 = var10002;
            String var11 = var1;
            NameProtectModule var10 = this;
            var1 = var10.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var11, var12, var13);
            MioType0042 var14 = this.m$$YJ9TzzRFb4t0MTbgymRwSNmd3zZMQP1TwyilF5yyftLgArSU7JYYf6JVdiWryjCXMXP8BiVRMLuLn1TTfD7xa83n0CTMFgNC2;
            Boolean var15 = (Boolean)var14.getValue();
            if (var15) {
               ClientWorld var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               List var17 = var16.getPlayers();
               Iterator var3 = var17.iterator();

               while (true) {
                  Iterator var18 = var3;
                  if (!var18.hasNext()) {
                     break;
                  }

                  Iterator var19 = var3;
                  AbstractClientPlayerEntity var4 = (AbstractClientPlayerEntity)var19.next();
                  AbstractClientPlayerEntity var20 = var4;
                  GameProfile var21 = ((PlayerEntity)var20).getGameProfile();
                  var10002 = var21.name();
                  String var25 = recoveredText$2();
                  String var24 = var10002;
                  String var23 = var1;
                  NameProtectModule var22 = this;
                  var1 = var22.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var23, var24, var25);
               }
            }

            return var1;
         }
      }

      return var1;
   }

   private String m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(String var1, String var2, String var3) {
      if (var2 != null) {
         String var11 = var2;
         if (!var11.isEmpty()) {
            String var12 = var1;
            StringBuilder var4 = new StringBuilder(var12.length());
            int var5 = 0;
            String var13 = var2;
            int var6 = var13.length();

            while (true) {
               String var14 = var1;
               if (var5 >= var14.length()) {
                  break;
               }

               int var17 = var5;
               String var16 = var2;
               String var15 = var1;
               int var7 = var15.indexOf(var16, var17);
               if (var7 == -1) {
                  String var18 = var1;
                  int var22 = var18.length();
                  int var21 = var5;
                  String var20 = var1;
                  StringBuilder var19 = var4;
                  var19.append(var20, var21, var22);
                  break;
               }

               int var8;
               boolean var10000;
               label44: {
                  var8 = var7 + var6;
                  if (var7 != 0) {
                     int var24 = var7 - 1;
                     String var23 = var1;
                     char var25 = var23.charAt(var24);
                     if (Character.isLetterOrDigit(var25)) {
                        var10000 = false;
                        break label44;
                     }
                  }

                  var10000 = true;
               }

               boolean var9;
               label39: {
                  var9 = var10000;
                  String var26 = var1;
                  if (var8 != var26.length()) {
                     int var28 = var8;
                     String var27 = var1;
                     char var29 = var27.charAt(var28);
                     if (Character.isLetterOrDigit(var29)) {
                        var10000 = false;
                        break label39;
                     }
                  }

                  var10000 = true;
               }

               boolean var10 = var10000;
               if (var9 && var10) {
                  int var33 = var7;
                  int var32 = var5;
                  String var31 = var1;
                  StringBuilder var30 = var4;
                  var30.append(var31, var32, var33);
                  String var35 = var3;
                  StringBuilder var34 = var4;
                  var34.append(var35);
                  var5 = var8;
               } else {
                  int var39 = var7 + 1;
                  int var38 = var5;
                  String var37 = var1;
                  StringBuilder var36 = var4;
                  var36.append(var37, var38, var39);
                  var5 = var7 + 1;
               }
            }

            StringBuilder var40 = var4;
            return var40.toString();
         }
      }

      return var1;
   }

   public String m$$K2oK5d47rQm2vEIFu6aaYgDKoz0WqtKiMexwBYXInf8Kk88FkyibM6XuTYO2UDdFIvNyUv6xoS7McGSMrSR3m1fXyDBzHVcgU(int var1) {
      MioType0042 var3 = this.m$$GuVkzHX6fShXelZO2qipJZgr7PPUPFJfsmJlYWFH12XUBk42fvplzngoBoPTa45M4FMmzoYToLfAg1YeDjKzINVz5HA7NtkNo;
      String var2 = (String)var3.getValue();
      String var4 = var2;
      if (var4.length()
         > (((1026844487 + (protectionSeed ^ var1) ^ 17) >>> 10 | (1026844487 + (protectionSeed ^ var1) ^ 17) << 22) - (var1 << 16) ^ 1732389346)) {
         int var7 = (((438566532 ^ var1 + 1) + 16 >>> 16 | (438566532 ^ var1 + 1) + 16 << 16) ^ protectionSeed) - 1;
         byte var6 = 0;
         String var5 = var2;
         return var5.substring(var6, var7);
      } else {
         return var2;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u0013\u00f8\u00887\u0081]\u0005\u00e3G\u00e5U",
         "\u00bfn\u00afe~\u0095\u00a5,",
         "\u00e1\u0007\u0019\u00c1\u00b8\u00d1sqM\u00deR\u0089\u0007\u00f1\u00cf_\u009e%\u00fbD\u00d0\u00de\u00df\u008aY\u00e5g#\u00a9\u00ced\u00a4>\u00c7\u00f6\t%L\u00e5\u0098\u0005\u00fd\u00bbp"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         9007741871572646762L,
         -7836640838227898216L,
         2473557230463319684L,
         -1185049963107492927L,
         8234367438553497777L,
         -3075375548816061481L,
         -5734940181839113530L,
         -8954072648682310748L,
         8822408888151091775L,
         -498095588694963303L,
         6173666906670966331L,
         6088897562243899477L,
         786136136415674598L,
         6005232969249967469L,
         8733156394330137603L,
         -8096993803313364730L,
         3422484841595243967L
      };
      g = var2;
      Integer[] var3 = new Integer[17];
      h = var3;
      Object[] var4 = new Object[]{
         "\u0006i$r\u0010[\rf5=mC\u001ea<t",
         int.class,
         "\u0003v\u0013j4\u0015\r\u007fTb3\u000e@~\u0019#m- II]n\u001b+y\u0004pnC\\!Ul\u0011\u0000\u0004ciI\u000b\u0015]Vu@\u0015\n\u001ctNI.\u0013\u0017^qd474cVr\u0007\u0014V{\rti\u0012*\u007f\u000fV</\u001aG{3\u001c\u0011!pYw\u001bH4@eB\u0005*'K\u0004A\u00141!+\u000b`,\u0002\u0003|ZN9",
         "O(\u0017\u0017O\u0017D'\u0006X.\u0019O,\u0002\u0002",
         "}\u001a>{!Hv\u0015/4LLv\t)y{Ae",
         char.class,
         boolean.class,
         "\u0013V8 r\u001a\u0018Y)o\u000f\u0002\u000b^ &\u001e\u0003\u0010[*$.",
         "Ho\u0010f\r\rC`\u0001)`\tC|5bR\u0014G`\u0005b",
         "6hclv\u00166ht0z\u0019,#t.z\f+R$s+",
         "^2Bi_ ^2U5S/DyU+S:C\b\u0005u\u0002",
         "\bb\u001b%!E\u0016j\u0001jFD\u0007q\f0`B",
         "_<9X%\fT3(\u0017I\u000fZ1*Xe",
         "a@?sYBoIx{^Y\"H5:^a4\u007f&uU~FBFjF\u001bb\u0017sm\u0007\u001bXOBz\u0003JcJcVTy:hE\u007f\u0006|ZmAQD\u001dy\u0015GVhH@m|U\b\u0018jN(oyJeN[dZJ^\u0013\"Q{fYrfj`{oC_Hv\u001bIcWs]jaDvmQ",
         "C^9%z#C^.yv,Y\u0015.gv9^d{8/",
         "Jo9n\u0012jTg#!pvSz",
         "(\u0001\t\u0014\u001aI!\u000f\n]YG>\u001a\fV\u001eDe)\u0005W\u0012v9\u0001\u0002S\u001bC",
         "B\u0012<\u0015kmB\u0012+IgbXY+Wgw_(\u007f\u000f4",
         "\u0003FOi\nK\rO\ba\rP@NE &g\u0019f\u0004h(\u0012!N$7\u000fc\u0001G0b-\u001cXd\u0005o\u001au\u001c\u0014\u0016pVJ\fP\tR*a E\u0007C!k,\u0014\u0014n!k6g\u0006n\u0002w\u001dB5C\"s+T\b<.m?A\nE)\u0013\\D\tRU}\u001as+h\u0004BZvVI/A:\u001a$I\"",
         void.class,
         long.class,
         "KtC'!\u0003\u0016?Y{\u001fV\u00189^\"sdLx\u0002u\u001f\r\u0004*O=g\t\u000b7^E",
         "r$^R\u001c\u0014qb\rXb\u00132]\rU\u001e\u001f3^\u001ae\u0003\u001d(e`\u0012\u0001\u00036`\u000e\u0015\r\bx\u0019\\GRJ#\u007f\u001b\u0017\u0010\u000fI",
         "\u001dz5.S#B0o{9$@;,E\u0003-\u0013&`7]8OrP",
         "\u000f\u007f\u001c|3SPv\u0016:NPXt\u001b.'\\az\u001b>#:\u0003}O{$\\D-\r>N",
         "6Y#[\u001f\u001es\u001b10\u0016\nc_?J\f\u0011f$>\f\u0006\u000b6N1\t\u0003wt\u0018(LR\u001d{\u001d-0R\niO1Y\u0017H{$",
         "\u0013;&i)<Vy4\u0002:3@+6E5U\u0013;&i)<Vy4\u0002&iG:yh)lBF;>0)\u0013,4;5U",
         "Jl\u0000Kf!\u0012dU\u0006\u001auW*\u0017K}l7^(HXH\u0001[+d -\"\\\u0012SDa\"j\u0012{E\u007f\u0011j1xd,\u0017L\fsP@\u0000fVkb{\u0014H\u0002^fn9f\bC'j=zP\u0001g*\u0007^Web]\u0003}Wu^k\u0011z\bWtZ?o0\u0000_AF9\u0000Aw~\nK?:%m\u001bm\u001fS`/\t\u0006RGz{\to\u0017\u0005h\u0010D{\rQhy\u00019\u001f:%m\u001bm\u001fS`/\t\u0006",
         "X\u001a\u0014\t#w\u001dX\u0006b:~\u000e\u001d=\u001eQc[\f\b];l^\ttY2o\u0018\u001e\u001a^>dVg",
         "\u000b_#ab\u0007N\u001d1\nt\u0003RM?j\u0010\u0013\bI?5z\u001c\rLC",
         "\tLE}d&\u0000P\u0017w\u0007\u001f&O~^f&\rT\u0012U:t\u001cwpK8\u0014;PKtbu_wH}vu;w\u0015oN\u0016\u0013i\u007f2x\u0014+zFdz) \tE3I ,P`uK7;XrS_6=g\u001eEC(\"\bMuu#^tHRW\u000b\f\u000e~TG&(p_6G=\u0002{o\u000fj'\\QK4h=\u0000\u0007/r;&\u001e\bE}>#b",
         "\u0019k9\nbgH#6\u0012\u001f}C\n:\t~gKQy\u000e\u007fjV8<Lm\u0001",
         "7,#V\u001fY3#>GgDd!,@\u000bv0cs\u0019g\u001et='U\u000e[6/L",
         "\u0005\"j~LW\u001cpi \"H\u0001af)NzU-:s\u001c-\u0006'd*\u0018W\u000ec:.\"",
         "B2\u000f&\"\"\u001dxUsH#\u001bx, 8?r?\u0004}p)\u0014xT?5C",
         "L\fsdGfL\u0013(g\u007f=O\u0007z_@&F\te6\u0005dTb",
         "\u0006\u0017H\u0015\u000b3\u000f\u000b\u001a\u001fh>\u0016\t\u007f\u001a7\u001e\u0010Pz-4\u0001.\u0005E*\u0006\u0004<\u0011L\u001e4\u001410C;\u001a\u0001\u0004+x?+\u0000T#GV\u0004; \u0006[9\n8R\u000b\u0019&7\u0007U+\u001d-5;\tTI!\u0006\b6\u0000\u001e?U#'\u0012\\\u0015Qd#\u0007f*\f\u0017\u0017\u0011}\u0015\u00042,7l*\u0012\"\u0016\bPgR7S\u0001\u0012\u0015\f\"\u000fU\"\u000bX'\u000f\u0007A\\\u000f!Vl",
         "U$\u001bE9 \u0004l\u0014]D/\u0010f\tZ(FWc\u0004W6/\u0012!\u0016<y|\u0017g\u0019Z(4\u0018\u007fd",
         "ht`\n-K0|5GQ\u001fu2NA69dr1D+#<$s6\u00104$ d\u0012\u0000\u0015\u0015]j\ti% bN\u001a\u0014\u0017)aG*\u0001;?p=82JiPn\n0\u0010\u001c ]\u0006\r+\u001e$P7=4\u0018`K\n\f\u0004gnj n?2QV>+!\u0003%hB?*(RG\t\u0011$2qP{,F2b2\u0011#C7\u001e2\u00061\u0011+wwD#z",
         "zt\u001e:8*?6\fQ+8\bl\u0006-;CygNi %>7\f,J",
         "Q\u000e?xxdYJa|B\u007fGY'u>yA4m-'uQU2g} ;",
         "ra\u001e \u001be#)\u00118fj7#\f?\n\u0003r X(Zeua[9f~s0\u001df\fqv5a$Zh3d\u000b+_mOf[&\u001f~)7\u0013)\u0007\u0003",
         "0%\u0015sf\u007fvh\u0012p\u001a`d(+'~rdTO!$b9&\u00114x6\t",
         "]nDa\u0006\u001a\u0006aM>=C[~J;Qq\t9\u0011`=LXf\u0011d\u0000LG=\u0012\\"
      };
      i = var4;
      String[] var5 = new String[44];
      var5[1] = "java/lang/Integer";
      var5[5] = "java/lang/Character";
      var5[6] = "java/lang/Boolean";
      var5[19] = "java/lang/Void";
      var5[20] = "java/lang/Long";
      j = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "NameProtect";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Hides your nickname from the curious people.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "redacted";
   }
}
