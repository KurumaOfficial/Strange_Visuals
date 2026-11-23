package me.mioclient;

import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;

public class AntiBotModule extends Module {
   private MioType0042 m$$sSY4fwbAFjkkvpwjN0A7V7rGht06HDaJM1VPxDJbEdmEzg78MhRxiIdAzVx9K3kWi1pCzb0q70SA005nkrogbvpO0B3bcm5cm;
   private MioType0042 m$$BpbEoSMAxaDiYqzygh8kJjgpCXwkXAH72P2TIf1dIzXjknWzBEOejJubVBVnHSq6iZW9Oecxi9CvG9EMmY3VLTZyvOvipXlfk;
   private static int protectionSeed = -1628610237;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AntiBotModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      AntiBotModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      PlayerEntity var2 = null;
      ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var6 = var5.getPlayers();
      Iterator var3 = var6.iterator();

      while (true) {
         Iterator var7 = var3;
         if (!var7.hasNext()) {
            if (var2 != null) {
               RemovalReason var13 = RemovalReason.KILLED;
               PlayerEntity var12 = var2;
               ((Entity)var12).setRemoved(var13);
            }

            return;
         }

         Iterator var8 = var3;
         PlayerEntity var4 = (PlayerEntity)var8.next();
         int var11 = -2115982713;
         PlayerEntity var10 = var4;
         AntiBotModule var9 = this;
         if (var9.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var10, var11)) {
            var2 = var4;
         }
      }
   }

   private boolean m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(PlayerEntity var1, int var2) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != var1
         && !(var1 instanceof FakeplayerComponent.MioType0483)) {
         PlayerEntity var7 = var1;
         GameProfile var8 = var7.getGameProfile();
         String var3 = var8.name();
         if (var3 == null) {
            return true;
         }

         String var9 = var3;
         int var4 = var9.length();
         MioType0042 var10 = this.m$$BpbEoSMAxaDiYqzygh8kJjgpCXwkXAH72P2TIf1dIzXjknWzBEOejJubVBVnHSq6iZW9Oecxi9CvG9EMmY3VLTZyvOvipXlfk;
         Boolean var11 = (Boolean)var10.getValue();
         if (var11) {
            if (var4 < ((1041995659 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2))) {
               return true;
            }

            int var12 = -1600615200;
            int var10001 = (Integer.reverseBytes(var12) ^ var2 - 37) + 43 << 16;
            int var13 = -1600615200;
            int var14 = (var10001 | (Integer.reverseBytes(var13) ^ var2 - 37) + 43 >>> 16) ^ -1628610196;
            if (var4 > Integer.reverse(var14) - 37) {
               return true;
            }
         }

         MioType0042 var15 = this.m$$sSY4fwbAFjkkvpwjN0A7V7rGht06HDaJM1VPxDJbEdmEzg78MhRxiIdAzVx9K3kWi1pCzb0q70SA005nkrogbvpO0B3bcm5cm;
         Boolean var16 = (Boolean)var15.getValue();
         if (var16) {
            for (int var5 = 0; var5 < var4; var5++) {
               int var18 = var5;
               String var17 = var3;
               char var19 = var17.charAt(var18);
               char var6 = Character.toLowerCase(var19);
               if ((
                     var6
                           < (
                              (
                                    (((1696499313 ^ protectionSeed + var2) >>> 7 | (1696499313 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                                       | (((1696499313 ^ protectionSeed + var2) >>> 7 | (1696499313 ^ protectionSeed + var2) << 25) ^ var2) << 29
                                 )
                                 ^ protectionSeed
                           )
                        || var6 > ((873046258 + var2 >>> 15 | 873046258 + var2 << 17) ^ var2 >>> 4) - protectionSeed
                  )
                  && var6 != (487372378 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2)
                  && (
                     var6 < (int)(8511691L ^ var2 >>> 8)
                        || var6 > (((-522439599 ^ var2 + 5) + 16 >>> 16 | (-522439599 ^ var2 + 5) + 16 << 16) ^ protectionSeed) - 5
                  )) {
                  return true;
               }
            }
         }

         ClientPlayNetworkHandler var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
         PlayerEntity var20 = var1;
         GameProfile var21 = var20.getGameProfile();
         UUID var23 = var21.id();
         ClientPlayNetworkHandler var22 = var10000;
         PlayerListEntry var26 = var22.getPlayerListEntry(var23);
         if (var26 != null) {
            PlayerListEntry var24 = var26;
            if (var24.getProfile() == null) {
               PlayerEntity var25 = var1;
               if (((Entity)var25).hasCustomName()) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "U\u0096\u00b7\u0018N(\u00b7",
         "(\u00ddp\u001d\u00b8D\u00dca\u00f2`\u00c1I\u0093b(\u00bd\u00df\u00de\u00b7@\u00e7eq\u00e1\u00db\u0014\u00ba\u0001\u0016.x\u0091s;M\u009bn\u009aG\u000e\u00e6\u00e4\u0097\u00ec\u0015}\n\u00e5xv\u00d5\u00e9\u00f6W\u00daWe>"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         6830836804739745643L,
         -8147212886343019798L,
         2037018311653810299L,
         8935546320424815910L,
         8026048050841492855L,
         165735031856384544L,
         4276201719821780532L,
         1961691200266200220L,
         8750682147660534403L,
         2173947672370906300L,
         6429630666666948993L,
         3795821147942919789L,
         -7267663527326602056L,
         -6248604158763977279L,
         9102992975236098168L,
         8430874727828545539L,
         5883941270293374757L,
         -783865764948567786L,
         3940493245509330740L,
         4258665415247282064L,
         -7025236467942222704L,
         2427054419839859900L,
         3518129568370475996L,
         4867411295436345975L,
         5455720249703679112L,
         -2819885864304922305L,
         595461287037517890L,
         8465796162415082147L,
         1311446018669115980L
      };
      g = var2;
      Integer[] var3 = new Integer[29];
      h = var3;
      long[] var4 = new long[]{-8796151624684495657L, 2778504856374835238L};
      i = var4;
      Long[] var5 = new Long[2];
      j = var5;
      Object[] var6 = new Object[]{
         "t6w\u001a\n5z?0\u0012\r.7>}S&7\u007f\u001f)6\u001b\u0018z\u0003\u0012\u001924H9n=7\nJ%;\u0013!\u0011Nd1\u001bP-C\u001e3\u0002\u0001l*>(\u0013\u0013?L\u0019\u001c\u0014;\u000bW\u001b\u0013\u000f\u001a6q\":.Q>[\u0001\u0018\u001d')t2.\u0016\u001a\u0015z\u000b4\u0018\u0014\u0015X9\u001b\u001e[\fS$3\u0007U/@;`C\u0011",
         "\r?\u0002nG\u000e\r?\u00152K\u0001\u0017t\u0015,K\u0014\u0010\u0005Gv\u001fP",
         int.class,
         boolean.class,
         "CT3\\ff]\\)\u0013\u0001gLG$I'a",
         "\u000e6\u0015kyd\u00059\u0004$\u0018j\u000e2\u0000~",
         "\u001fn\u0017=>E\u001fn\u0000a2J\u0005%\u0000\u007f2_\u0002TU k",
         "\u0002>`U\"e\u001c6z\u001a@y\u001b+",
         "iwWJ\b~iw@\u0016\u0004qs<@\b\u0004dtM\u0012V\\ #qO\u0005\u0016dX'\u0016V\\",
         void.class,
         "\u0001851 1\u000f1r9'*B0?x\f\u001d\u001b\u0018~0\u0002h#0^o%\u0019\u00039J:\u0007fZ\u001a\u007f70\u000f\u001ejl(|0\u000e.s\n\u0000\u001b\";}\u001b\u000b\u0011.jn6\u000b\u00114\u0019|6(\r\u001f<O\u001b\b\t)*rd\u0004\u0017=?p\u001d\u0003i^:s\n\u007f\u0007\u0018\rQ0.8X\b,\u0011\u0005;8d^\u0011\b",
         "LiKw\rRGfZ8aQIdXwM",
         "w!OqME|.^>0]o)Ww",
         char.class,
         "\u0013\u0019\ndbE\u001a\u0017\t-!K\u0005\u0002\u000f&fH^1\u0006'jz\u0002\u0019\u0001#cO",
         "E0?qm:[8%>\u0016\u001af\u0015",
         "\u001fM8\n\u0003\f\u0014B)Ed\u000e\u0001I)\u000e_",
         ")-rI\u0012>)-e\u0015\u001e13fe\u000b\u001e$4\u00170SO",
         "~QUz&~pX\u0012r!e=Y_3\u007fF]n\u000fM|pV^B`|(!\u0006\u0013|\u0003kyD/Y\u0019~ q3P\u0007aaS\bY<xjy7t&\\ID\u0010b\u0015\u007f+\\Kd{yWXIF.Dg`=#\u000ez\\W\u001fg\t#Ig#R\u0017AZlBQ\u0006Z\\\fMp>i~[\u001c^+",
         "mC;G1\u0000mC,\u001b=\u000fw\b,\u0005=\u001apyyZh",
         "k\u0013lQS+`\u001c}\u001e>/`\u0000{S\t\"s",
         long.class,
         "d\u0002_Uq\u0011bJZhz@uC\u001e\t{\u0000\u001e[\b*a)\u0015~\u0018\fo\u0000\u0013~\u000b1X>i\u00075\"]\u0015\u000bp\u000f\u0004A\u0014\u0018]UVC \u0012]\u001b\u0013_\u0011\u0007v+&.6=d $DV\u0007q;\nm4:a\u0006%\"\u00149~Y:x\u0010\u001bT\\$D\u0012\u001dt4(U*${5\u0002p\u000e3SeQ.W:\u0005\u0006VeQ<:\\\u0019bV8\u0000\u000e\u0016x\u000eY\u0000\u001d\u001a&W)\u0007\u001bPsl",
         "_RtBTk^\\l\u0012,6\tIm+\u0010h\u001aGsRR`\u0015[\u0011",
         "mb$$J+(n`*7}5w89^q\fy8)Z\u0017hh.m\fgond87",
         "\u0004p\u001f~1/DvF*@$Tc\u0005]<O\r{\u0002.!u_t\u0018v@~^j\u001fp >V6\u0011\u0014",
         "w*#a2.7,z5C**6,w#N~!>1\"t,.$iC",
         "'\u000e%\u0002Axe[bL3Q\\M\f,RhwV`'\u000e:fu\u00029\fZAR9\u0006V;%u:\u000fB;Aug\u001dzXik\r@LZQx4\u0016NgZ\u000b7A}nVR\u0012\u0007\u007fyAZ\u0000!kxGel7wfX\n?\u0007Am$v: cEv\f\f&shRr-Dssxy\u001d}^f O,\u0010\r?{O]DB~\"Tg\u0016Mdz5",
         "'\u0004\u0010PMRs\u0007\u000eH1Qz|\u001fM[\b+\f\u001bKSN\u0016",
         "};\u001d>\u00171zp\u001b8(7)vF:D\u0005}4\u0017d\u0014R~rTd\u0013\"yt\u001e1(",
         "\t1e^\u0013\u0003Qd3PsYXrnF\u001fk\f>2\u001cM<\tp\u007f]\u001fC_?hKs",
         "\u0003\u000e8<;!\u0002\u0000 lCzQ\u001e\u001b83f8_%'z!HX#m/\u001a",
         "\u0001-)8>\u0019U.7 B\u001dY0\"Yr\u0001P?>92\u0007\tkO",
         "&0rRlLde5\u001c\u001eQbnWPAqd7RgBnZbm`pkHvdTB{EWkqlnpLPu]o Do\u001crTTass|W&l1lAh!L5gCT}3akpgBg6u#LSut_'\u000bW`N`zxcvU_r]XPD`dMbox-\"\u000fguhT`\u0007hi\n\u0013x\n)bf_~\u000f!\u000b",
         "]\u001d]\u0001N\u0013]\u001bQ^r\u0000Z^\f\u001d\t\u00177\u0019\u0010\u001aH\u001b\rK\u001f\u0000\u0010z\u000eQ\u001c]\u0013@\\^\u0006\u0005r",
         "Wv)7Y\u0012P=/1f\u0014\u0003;r3\n&Q|)hf@\u0016!s(\u0004\u0014\u0015?kT",
         "\bC)a\\\u0012^\f>w0\fHP\"tL\nN=cvU\u0004L\u0006bxMT4",
         "\t\u0010\u000f\u001b{y_\u0010\\\u0018\u001ae\u000f\u0007\u0003\u0006vWXJ]_\u001a1\u001a\u001d\u0002\u001dxe\u0019\u0003\u001aa",
         "\u0011\u001c~d\t]\b\u0006>hf_\u0017\u0003^=\u0002M\u0017\u007f<l\u0018N\u0018\u0006~d\u0017Rz",
         "Plp^\t\"W'vX6$\u0004!+ZZ\u0016Rdt\u0001\u000bAT90Z]<U?7\u00016\u007f\u000f`{TZ3\tes=",
         "Gnu9_\u007fSf|;bvFvp5\u000eD\u0011:/kbzW`(o\u0012~QhnR\txGpq+_x\u0014s\u0010",
         "|=W`\t\n|;[?5\u0019{~\u0006|N\u000e\\q\u0017kNc/q\u0016<TY}~\fd5Zg}Qg\u000f\bhg\t\u0006",
         "z\u0005\"b?\u0002o\n<8MAp(\"\u007f G\\\u0005>mM\f}\f%d-LuP+\u0000|Ww\f!`<_+\u0002E"
      };
      m = var6;
      String[] var7 = new String[43];
      var7[2] = "java/lang/Integer";
      var7[3] = "java/lang/Boolean";
      var7[9] = "java/lang/Void";
      var7[13] = "java/lang/Character";
      var7[21] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AntiBot";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Removes the bots that will be spawned by some anti cheats.";
   }
}
