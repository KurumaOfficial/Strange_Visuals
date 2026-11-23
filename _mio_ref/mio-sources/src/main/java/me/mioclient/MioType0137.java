package me.mioclient;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.block.BlockState;
import net.minecraft.block.LadderBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;

public class MioType0137 implements MioContract1180, MioContract1416 {
   private static final List m$$0UP1dnAlPp78ujFhzKKwDMvSIg3lipGOr8H4rPxN48XMLJGcmsJepONH86YbsSJPGQXimXXeniJ8MRz5GazlW49yvoi69f9gV;
   private static int protectionSeed = 184859;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] g;
   private static final Long[] h;
   private static final Object[] k;
   private static final String[] l;

   @Override
   public MioType0426 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      AntiPhaseModule var1, PlayerEntity var2
   ) {
      int var13 = -739876380 ^ protectionSeed;
      PlayerEntity var12 = var2;
      BlockPos var3 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
         (LivingEntity)var12, var13
      );
      short var10000 = 20732;
      Direction var4 = null;
      long var10001 = 4450686615435391087L;
      Box var5 = null;
      int var14 = (~((37169 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (3235 ^ protectionSeed >>> 16 & 65535) & 65535;
      float var6 = Float.intBitsToFloat(var14);
      BlockPos var15 = var3;
      if (!MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var15)) {
         return null;
      }

      List var16 = m$$0UP1dnAlPp78ujFhzKKwDMvSIg3lipGOr8H4rPxN48XMLJGcmsJepONH86YbsSJPGQXimXXeniJ8MRz5GazlW49yvoi69f9gV;
      Iterator var7 = var16.iterator();

      while (true) {
         Iterator var17 = var7;
         if (!var17.hasNext()) {
            if (var4 == null) {
               return null;
            }

            Direction var38 = var4;
            BlockPos var37 = var3;
            BlockPos var10002 = var37.offset(var38);
            Direction var39 = var4;
            Direction var10003 = var39.getOpposite();
            BlockPos var41 = var3;
            Box var40 = var5;
            return new MioType0426(var10002, var10003, var40.offset(var41));
         }

         Iterator var18 = var7;
         MioType0717 var8 = (MioType0717)var18.next();
         int var20 = ((int)(c(10122, 8870257650597933693L) - (protectionSeed & 65535)) & 65535) << 16
            | (int)((protectionSeed >>> 16 & 65535) - c(9298, 8268383962144649635L)) & 65535;
         MioType0717 var19 = var8;
         Direction var9 = var19.m$$3Qk2NqccWCwh5Uu92ID0bLSknybZ8JN9ubDh5dnLTqFLZgXN06Q7L2e4S3YocLjAXsZ2MNGKxtKdjkAlMcH0BsRsUm1FA7DaB(var20);
         Direction var22 = var9;
         BlockPos var21 = var3;
         BlockPos var10 = var21.offset(var22);
         MioType0717 var26 = var8;
         PlayerEntity var25 = var2;
         BlockPos var24 = var3;
         MioType0137 var23 = this;
         if (!var23.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25, var26)) {
            int var27 = ((int)(c(23789, 1496339388262172955L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
               | (int)(c(15383, 5483412247681477091L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535;
            if (MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var27)) {
               Direction var30 = var9;
               BlockPos var29 = var10;
               MioType0137 var28 = this;
               if (var28.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var29, var30)) {
                  continue;
               }
            }

            PlayerEntity var31 = var2;
            Vec3d var42 = ((Entity)var31).getEntityPos();
            BlockPos var32 = var10;
            Vec3d var34 = var32.toCenterPos();
            Vec3d var33 = var42;
            float var11 = (float)var33.squaredDistanceTo(var34);
            if (var11 < var6) {
               int var36 = (
                     (1935130942 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (1935130942 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
                  )
                  ^ protectionSeed >>> 16;
               MioType0717 var35 = var8;
               var5 = var35.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var36);
               var4 = var9;
               var6 = var11;
            }
         }
      }
   }

   protected boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var1, PlayerEntity var2, MioType0717 var3
   ) {
      int var7 = (~((33302 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (10165 ^ protectionSeed >>> 16 & 65535) & 65535;
      MioType0717 var6 = var3;
      Direction var4 = var6.m$$3Qk2NqccWCwh5Uu92ID0bLSknybZ8JN9ubDh5dnLTqFLZgXN06Q7L2e4S3YocLjAXsZ2MNGKxtKdjkAlMcH0BsRsUm1FA7DaB(var7);
      Direction var9 = var4;
      BlockPos var8 = var1;
      BlockPos var5 = var8.offset(var9);
      int var11 = ((-1745077567 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (-1745077567 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
         ^ protectionSeed >>> 8;
      PlayerEntity var10 = var2;
      Box var10000 = MioType0725.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
         (LivingEntity)var10, var11
      );
      int var13 = (-251311321 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535);
      MioType0717 var12 = var3;
      Box var10001 = var12.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var13);
      BlockPos var15 = var1;
      Box var14 = var10001;
      Box var17 = var14.offset(var15);
      Box var16 = var10000;
      if (!var16.intersects(var17)) {
         BlockPos var19 = var5;
         ClientWorld var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var20 = ((World)var18).getBlockState(var19);
         if (!((AbstractBlockState)var20).isReplaceable()) {
            return false;
         }
      }

      return true;
   }

   private boolean m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(BlockPos var1, Direction var2) {
      BlockPos var4 = var1;
      List var3 = MioType1431.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var4);
      Direction var5 = var2;
      Direction var7 = var5.getOpposite();
      List var6 = var3;
      return !var6.contains(var7);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long c(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 5621) & 32767;
      if (h[var3] == null) {
         h[var3] = g[var3] ^ var1;
      }

      return h[var3];
   }

   private static void a() {
      k[0] = "03Qj\u000bz03F6\u0007u*xF(\u0007`-\t\u0017wS#";
      k[1] = "g;eQ*\u007fi2\"Y-d$3o\u0018\u0013 g\u001b%eq~x\u0018?\brU2&\u0007XrZD\u001b9}\b~D\t\"\r\u0006`soyzvID,'N*Fs)sU) N\u0013\u001a\b\u001bCpl\rQ1 O7\u001evrDE*$IqH\\:!u6\"y$2d\u000fwr\u0017>u5}_g\u001cj\u000e";
      k[2] = int.class;
      l[2] = "java/lang/Integer";
      k[3] = "9\u001dlM\u001dR9\u001d{\u0011\u0011]#V{\u000f\u0011H$'*PH";
      k[4] = "_]\u0019E\n\u0003_]\u000e\u0019\u0006\fE\u0016\u000e\u0007\u0006\u0019Bg_XTR";
      k[5] = "`d}!Mx~lgn*yowj4\f\u007f";
      k[6] = "\u001d\u0001\u0016=\n}\u0016\u000e\u0007rks\u001d\u0005\u0003(";
      k[7] = "=[,?XI3Rk7_R~S&v\u0005c(\u007fc\u0016a\u0012=_P\u0010sb8m19KD<\fl>\u0005`<\u0006E:Fn\u0018mc8TK\u0013zZ+HvbgOfgj\u0007rH0iuc\nN+Fw2t`#c|gQZj_Ngz;duH?PH\u0007Gw\u0016\u000eg;\tK6}v9v";
      k[8] = "\u0004\\\nE!W\u0004\\\u001d\u0019-X\u001e\u0017\u001d\u0007-M\u0019fO]y\t";
      k[9] = boolean.class;
      l[9] = "java/lang/Boolean";
      k[10] = "?\u001c*[\u0011*4\u0013;\u0014y*:\u001c(";
      k[11] = float.class;
      l[11] = "java/lang/Float";
      k[12] = "\b\u007ft\u0007:u\u0006v3\u000f=nKw~N8q\")k\u001f\u0019uWuh\u0019\u001av\u0001S4\u0006=|(u\u0017?\u001bN]v\u0011\"k\\\u0012{\u000b!?Y]j\u0012\\\u0018v\u001fS\u0010)\u0011q(\\)S\u0007k\u0010i\u0014\f\u0015s\u0003,3\u0000\u0004@Sl7\u001c$t\u001ds\u001b\u0007\"t?k4\"\u0000T\u0007.+\u0013 M7r;9\u0014";
      k[13] = "\u0014\u001c)s\u00046\u0014\u001c>/\b9\u000eW>1\b,\t&oiZ";
      k[14] = "JO\u0004\u00122bDFC\u001a5y\tG\u000e[4z_]\u0012OiWLbY\u0011\u001e}_F\\\u0007o\u007fS\u0012I<\u0015B]ko6/HDFL\u0006\"oeHrH2<DEE\u00158cV\u001aG:\u0019<\u0015Gk\u0013\u001fc\u0016AlK\u0010lwD_\f)zhbh=0GF\u007f\u001a\u000biE\u0016\u0013X\u001a!Z_PA3(";
      k[15] = "x#`w\u0004\u0012v*'\u007f\u0003\t;+j>.1A\u0000?.U*w\f&o^\u001e]\u0016\fJ5;d\u00007(\u001f+\"6)Q'Ls\u00136M#\u0011lw#v9(D\u0005\tV\u0001$O>zy\u001eMs?7L\t6C\u0010:i^:l3\bP$\nc\"%J:\u000e[\f*~\u001e4Y':)5\u0011p\u00136*\\";
      k[16] = "S\u0019\u0013zcTS\u0019\u0004&o[IR\u00048oNN#Vg>\u0004";
      k[17] = double.class;
      l[17] = "java/lang/Double";
      k[18] = "`T=\u0017\u001c:~\\'X~&yA";
      k[19] = "!E\nc\u0016,!E\u001d?\u001a#;\u000e\u001d!\u001a6<\u007fL{Cu";
      k[20] = "\u000bl>P\u0001\u0018\u000bl)\f\r\u0017\u0011')\u0012\r\u0002\u0016V|MT";
      k[21] = "}0\u0011bv\u0017s9Vjq\f>8\u001b+O<'\u0017nYP\n_=\u000ebj\u0011V-U>y)x\u0018\u000e{j\u0001xe]AL\u0000AbF|g,i\u0019lcSJJ=\f^S\u000bd\u001ctEr\u0001V4zAG\n`,\fW~<W6oIU>h7\nWu/Idjnt\u001cs\u0002m\\]6cbYBq";
      k[22] = "\b\u0007\u0018\n~Y\u0016\u000f\u0002E\u001dM\u0012";
      k[23] = "\fI_\u001c\u001fb\fIH@\u0013m\u0016\u0002H^\u0013x\u0011s\u0019\u0004G";
      k[24] = "1SIjz\u0007?Z\u000eb}\u001cr[C#V++s\u0002kX^\u0013[\"4\u007f/3R6a]Pjq\u0003lj9.\u0001\u0010s&\u0006>E\u000fQZ-\u0012P\u0001@Q'\u001e\u0001\u0012mQ'\u0004r\u0000mr;/W3@R?\u0019A\u000e?^!\rT\fFY_nQ\u000fQ%1(f-kt\u000ehcPJ_\r\b\u000f\"JR";
      k[25] = long.class;
      l[25] = "java/lang/Long";
      k[26] = "%\u000eV$u5!\u0006RAz#s\n\u0004qTc='`>/v>\\B%ne\u001e\u0004Y+\u007fW-#\u0004}AF\u0005TG\u000f{_<\\q&D7/T_}sV\u0014X\u0004\u0006a}/\f\u0003\u0019O?\u0019\u0015Wq\"u<;\u0001}Pb\u0015\u001eu. p`\u001bQ\"Sp8\u001aB\u001dyw04}0\u007fp\u001f.8xz5#_C:d0de\u0002.csa\u0007_!bw_";
      k[27] = "MhApF\u0011\u001feLs%\u000bL{QpI9\u001d:\r(\u0019n\u001fzL/\u0015\u000b\u001d|Ji%";
      k[28] = "\u0006c`\u0011\u00051[j7\u0019ojPq ~SiD~g\u0003\u000fhOf\\";
      k[29] = "g{<\u001bb\u0006)19\b\f^w%^8]P\t4d$jZ;jk\u0018mF\u0015X[\u001d@A\u0007g>\u0015q\u0001\u0017B[\u0004@]#`z\u0007Ep4L{CmG&[:\u00055D0[3'i~\u0010X@@WGdtc'fV\u001cRs!\\b\u0001lD\u0013oi Le!p`5wyG3}\u0011hGx7\u0001;q>FmZdb\u0002E|Vasz\u001f}Uk\tx\u0013b^13|\u001bf;et\u007f@<^gry\u0006\f";
      k[30] = ")-\b\u001eqy,|REHqp<y\u001d4kJ'}\u0018/yj@\n\u0019rl,;H\u0007w+\u0016\u007fO\u000ey/sy\r\u001dq\u0010";
      k[31] = "S?s\f\u0010Y\u0002~4\u0011hH_&v\u0001\tEC@6\r\u0011\\\u0003=j\f\u001aD8~w\u0015P\u0013]|q\u0013\u0016#";
      k[32] = "`*\u007f\u0016<8:q \u0005\u0000c6l\u007f\tlQb('_;\u0006=,m\u0007{g=,`n;<;h#Pagd{\u001f";
      k[33] = "X{c+HC\u00052#ky[D.fk\u0018Z\u0004E~};@-N[m\u001dN\u0004H[~ y:2\"@3|\u0011PUz\u0015`\u0010Cx Gb$Ixn\u0002~\u0015\\S^7\u000f2fAU5eR\\TN\u001bL0aDs4\u0003\u0010b[,+Y\u0014@q)5e\u0016FQA9t.\u007f^@\u0013Q\nhv\u0010B\u0004\bz#.\u0018_Wi\u001f.\u0004CP2z,\u0002E\u0016\u0002";
      k[34] = "C-\u0004OJ\u0018Hi\u000e\\:\u001dCm\u0002QV/\u001e*X\u000e:C\u0014q\u001a\n\u0004\u0019O.\t6V\u0017^v\u0001I\u0004\u001aSub";
      k[35] = "?,[~\u0003m;$_\u001b\f{i\u001buJ\u0002\u0005x!i}\b7&.Uz\u0014\u0019\u0014\u001ePW\u0013\u000b+{XfS\u001b\u000e\u001eIW\u000f/,?JR\"8\u0000>\u000ez\u0015*\u0017\u007fH\"\u0016<\u0017vj~,\u001c\u0014\u0005\r@\u0015h8&jq\u0004\u0010\u001e6lK0\r \u0001^x;,\u0000 lg29;<\n$/\u001d$\u00025}U%,<T}U(E)EbPm){Q!\bW?,[~\u0003m;$_\u001b";
      k[36] = "33aI\u0018\u0011m`nK%,\u0017v\u0000\u007fD\u0015<mlt\u0018G-N\u000ej\u001a'\ni5U@FnN6\\TF\nNkNl%\"P\u0001\u0013Z'\u001aC8EX\u001a\u00110;\u0012k\u0013\u001di\u001eTi\u0004\na\fr}\u0005\f^`da\u001b\u001313TW\u0010oM6su8=7\u0000ue\u0015\u0019I!\u0017e\u000e3B\u0011.E\u001b73j_LElpQ\u0017@D/4*U^Ah\u000e";
      k[37] = "whd9\bI9\"a*f\u0011g6\u001f\u0011\u00066$x\u00105\\\u0014\u001a*\u0003`\u0005&/]8!Z\u0012q&1\u001d*3\u0011E\u0016\u0007\u001a8{Wff\u0005M{}\u0015\u001a\u000177\"\u00071\u0019\u001b4\"\u0000>!\u000e\u000fQg ,\u0015u\u007f6f\u00180\u0013d<8\u001c/\u0007'7\u0003\n1z~\b\u0003&(\u0011A\u001e\u0001!0\rq\u001eZ]N+bfd\u0007\u0015tqZ<Z\u0006\"a;<Z\u000bK$''^D.&!!\u0018t";
      k[38] = "\u0015n\b$\u0001GD/\u001e?d\u0012\b8\u001c\u001b!\t\u0019q'\u007f[5dY\t|\u000e3HE2|+,~}^%\\\nD^\ny\u0000&b.\u000b!\u001d\u0017}t'*_\u001bg,*\u0005\b\u001aT^<\r\u0007'upU\u0017)\u0006TZ\t6?.k]4\u0003)\u0016xLU&?\u0011\u001ed\u0007!\u000e3\u001f\u007f54\u0015)ZT\nF]\u0012\u001ehT=\u001f\f\u001b/nx\u0019\n\u001c$\u000bz\u001f\fZ\u0014";
      k[39] = "8u{v\rXi4<kuC/gx{\tE)\n9pIM97dy\u001eES";
      k[40] = "G=,m\u0001>\u001d</g{#\u00171!0\u0017\u0011EvxgJFK/\u007fiFx\u0005,\"j{";
      k[41] = "_p[\u000fG<_pVfY0E,N\nkd\u0001u\u0014]<;\u0005>@\u001d];\u00053)";
      k[42] = ".a\u000fBK~sn\u000eFuyyr\u0013Y\u0019K%?M>N&tvO\u0000\u0014}+es\u0004\u001a`h0\u0011Y\u0015al\u000e";
      k[43] = "5,,q e!),;Fs6(H}#e$o5!\"n<Tt$?c`)(%4{[";
      k[44] = "}\f\u0004+\r$pN\u000e:n|?\u0019166p^{!\u0007Q}}Q;=,t\u007fLP8+_Ui\u0011 ,wVV\u0002\u0007\u000b$vv\u0007\u007fQ&Ws-y4(\\\u0004$\u001f4_N\b\u0011+7 Ph\u001e)\"%II#\u0019\"hsm\u001f\u0006WsIjX\r-bXS_9\u0007isV\n4\tPUW\u001bF\u0004{cPQ'\u000e(~Ha\u007f\u000b#o\u000f\u001a=\u0015&(5[)\u0012e-W\u0006&\u0013a\u0013";
      k[45] = "?;0vVxe`oej#i}0i\u0006\u00118?m3ZF5cn0Wx{`33j";
      k[46] = "q4\"umf,;#qSa&'>n?Szjb\tik7'`k4d6#^7.ysk;5(\u007f5[";
      k[47] = "S8Pq6X\u000e1\u0007y\\\u0005\u0001!*s,\u0019hd\u0011cdU\rf\u0017e\"e";
      k[48] = "\u0003?y\u000f\u0007\bR~o\u0014b]\u001eiq(.@\f{{\u001d\u0013an)X3\u0004H|\u0015e\u000e\u001b|\t4O\u000f#ak,\\\n\u0006\u0007w&S\u0004^u\r\u0019\"T\rdj\u0018%&>qt R\u0014\u0003\u0005Q\u0019$#)I\f\u0001P\u0000#~P5 U\u0000uw>e\u0006<d{\u000b#T%J\n}bR+~~\"CmY\u0002R=#S\u0003Y\r.\u001f\u0006\u001dAV=eW\\\u0006KE";
      k[49] = "6\u0011+&D\bgPl;<\u00153nn'E\rf\u00132&N\u0015]R7;CI \u000e60[ra\u000b+=\u0007\u000f=\n %<N8\u0017-yA\u00129\u001c5BW\r$\n*8\u0006Lc\u0017R";
      k[50] = "^,L22eU*\u0010nXz\u001by\u001d\u0017#$j\b\u0015\u0019\u0011m|*\t5hZV*(\u0007\"TH\u000b\b3<x\u0006\u00186\u000e\"ZPkEh\u0019zj2\u0016\u0010cDo\b\t3gNS(\u0014%\u0017g\ne0m'VK.\u000e\u0017\u0013P\u000b\u000e\f(\u0016gY?\u00115\u0016]s\u00168\u000b:Q\u0006),g;mf\u000fDW2}G0D68.Z(tn=%Ko\u000f,# \fUOm8g\u000bk\u00156gt7";
      k[51] = "\u0006RdV9$HQ9U\u0004\u007fZL:\u000fhM\u000e\b`U\u0004+U\u000edU:eVSghouNJc\u0016`|\r]Z";
      k[52] = "DFLVn{@NH3am\u0012\u0016{P>\u0007GFIlO>^\u0010\u007fN5{\u007fa\u001aY@\u001a]KSYVq|k\u0013Nn\r^\u0010NU@\u001dGcfak\u0011x\u0015\u001cj;\u0005\u0004@\u001eh?\u0010YFfQM\u0011E\u007f\u0018vB\u000e}]^ph#]dFvo\u0001\u0006gYi\u007f\u001c[\u0014lz;\rWg\"\na{B\u0017YH\u007f~\u0005-D\u000fv(ELD\u000f{A";
   }

   static {
      long[] var38 = new long[]{
         99504007618422732L,
         3483270021020008390L,
         -5599662244538524281L,
         -9219014007588806371L,
         4693842518641638287L,
         539158556916132845L,
         8110465270676792287L,
         -9840603844329394L,
         -9034890573745863582L,
         1007932834179313925L,
         2807478688184330737L,
         -4038925349507088490L,
         6114109468646887576L,
         4747027470099897743L,
         -758325510395006691L,
         -7406704457495495476L,
         -4461566871983452084L,
         6918570892751320234L,
         -5479508052025448158L,
         -8323016008744526382L,
         7119142898776603117L,
         4469069573551543928L,
         -2383869002626212801L,
         917525486352582151L,
         -8369016454207197887L,
         -4514673039302005448L,
         -320890949832635153L,
         3238532433911831812L,
         -9151708151745450862L
      };
      c = var38;
      Integer[] var39 = new Integer[29];
      d = var39;
      long[] var40 = new long[]{2494238202407080071L, 5483412247681543523L, 8870257650597900395L, 1496339388262184440L, -8268383962144649170L};
      g = var40;
      Long[] var41 = new Long[5];
      h = var41;
      Object[] var42 = new Object[]{
         "03Qj\u000bz03F6\u0007u*xF(\u0007`-\t\u0017wS#",
         "g;eQ*\u007fi2\"Y-d$3o\u0018\u0013 g\u001b%eq~x\u0018?\brU2&\u0007XrZD\u001b9}\b~D\t\"\r\u0006`soyzvID,'N*Fs)sU) N\u0013\u001a\b\u001bCpl\rQ1 O7\u001evrDE*$IqH\\:!u6\"y$2d\u000fwr\u0017>u5}_g\u001cj\u000e",
         int.class,
         "9\u001dlM\u001dR9\u001d{\u0011\u0011]#V{\u000f\u0011H$'*PH",
         "_]\u0019E\n\u0003_]\u000e\u0019\u0006\fE\u0016\u000e\u0007\u0006\u0019Bg_XTR",
         "`d}!Mx~lgn*yowj4\f\u007f",
         "\u001d\u0001\u0016=\n}\u0016\u000e\u0007rks\u001d\u0005\u0003(",
         "=[,?XI3Rk7_R~S&v\u0005c(\u007fc\u0016a\u0012=_P\u0010sb8m19KD<\fl>\u0005`<\u0006E:Fn\u0018mc8TK\u0013zZ+HvbgOfgj\u0007rH0iuc\nN+Fw2t`#c|gQZj_Ngz;duH?PH\u0007Gw\u0016\u000eg;\tK6}v9v",
         "\u0004\\\nE!W\u0004\\\u001d\u0019-X\u001e\u0017\u001d\u0007-M\u0019fO]y\t",
         boolean.class,
         "?\u001c*[\u0011*4\u0013;\u0014y*:\u001c(",
         float.class,
         "\b\u007ft\u0007:u\u0006v3\u000f=nKw~N8q\")k\u001f\u0019uWuh\u0019\u001av\u0001S4\u0006=|(u\u0017?\u001bN]v\u0011\"k\\\u0012{\u000b!?Y]j\u0012\\\u0018v\u001fS\u0010)\u0011q(\\)S\u0007k\u0010i\u0014\f\u0015s\u0003,3\u0000\u0004@Sl7\u001c$t\u001ds\u001b\u0007\"t?k4\"\u0000T\u0007.+\u0013 M7r;9\u0014",
         "\u0014\u001c)s\u00046\u0014\u001c>/\b9\u000eW>1\b,\t&oiZ",
         "JO\u0004\u00122bDFC\u001a5y\tG\u000e[4z_]\u0012OiWLbY\u0011\u001e}_F\\\u0007o\u007fS\u0012I<\u0015B]ko6/HDFL\u0006\"oeHrH2<DEE\u00158cV\u001aG:\u0019<\u0015Gk\u0013\u001fc\u0016AlK\u0010lwD_\f)zhbh=0GF\u007f\u001a\u000biE\u0016\u0013X\u001a!Z_PA3(",
         "x#`w\u0004\u0012v*'\u007f\u0003\t;+j>.1A\u0000?.U*w\f&o^\u001e]\u0016\fJ5;d\u00007(\u001f+\"6)Q'Ls\u00136M#\u0011lw#v9(D\u0005\tV\u0001$O>zy\u001eMs?7L\t6C\u0010:i^:l3\bP$\nc\"%J:\u000e[\f*~\u001e4Y':)5\u0011p\u00136*\\",
         "S\u0019\u0013zcTS\u0019\u0004&o[IR\u00048oNN#Vg>\u0004",
         double.class,
         "`T=\u0017\u001c:~\\'X~&yA",
         "!E\nc\u0016,!E\u001d?\u001a#;\u000e\u001d!\u001a6<\u007fL{Cu",
         "\u000bl>P\u0001\u0018\u000bl)\f\r\u0017\u0011')\u0012\r\u0002\u0016V|MT",
         "}0\u0011bv\u0017s9Vjq\f>8\u001b+O<'\u0017nYP\n_=\u000ebj\u0011V-U>y)x\u0018\u000e{j\u0001xe]AL\u0000AbF|g,i\u0019lcSJJ=\f^S\u000bd\u001ctEr\u0001V4zAG\n`,\fW~<W6oIU>h7\nWu/Idjnt\u001cs\u0002m\\]6cbYBq",
         "\b\u0007\u0018\n~Y\u0016\u000f\u0002E\u001dM\u0012",
         "\fI_\u001c\u001fb\fIH@\u0013m\u0016\u0002H^\u0013x\u0011s\u0019\u0004G",
         "1SIjz\u0007?Z\u000eb}\u001cr[C#V++s\u0002kX^\u0013[\"4\u007f/3R6a]Pjq\u0003lj9.\u0001\u0010s&\u0006>E\u000fQZ-\u0012P\u0001@Q'\u001e\u0001\u0012mQ'\u0004r\u0000mr;/W3@R?\u0019A\u000e?^!\rT\fFY_nQ\u000fQ%1(f-kt\u000ehcPJ_\r\b\u000f\"JR",
         long.class,
         "%\u000eV$u5!\u0006RAz#s\n\u0004qTc='`>/v>\\B%ne\u001e\u0004Y+\u007fW-#\u0004}AF\u0005TG\u000f{_<\\q&D7/T_}sV\u0014X\u0004\u0006a}/\f\u0003\u0019O?\u0019\u0015Wq\"u<;\u0001}Pb\u0015\u001eu. p`\u001bQ\"Sp8\u001aB\u001dyw04}0\u007fp\u001f.8xz5#_C:d0de\u0002.csa\u0007_!bw_",
         "MhApF\u0011\u001feLs%\u000bL{QpI9\u001d:\r(\u0019n\u001fzL/\u0015\u000b\u001d|Ji%",
         "\u0006c`\u0011\u00051[j7\u0019ojPq ~SiD~g\u0003\u000fhOf\\",
         "g{<\u001bb\u0006)19\b\f^w%^8]P\t4d$jZ;jk\u0018mF\u0015X[\u001d@A\u0007g>\u0015q\u0001\u0017B[\u0004@]#`z\u0007Ep4L{CmG&[:\u00055D0[3'i~\u0010X@@WGdtc'fV\u001cRs!\\b\u0001lD\u0013oi Le!p`5wyG3}\u0011hGx7\u0001;q>FmZdb\u0002E|Vasz\u001f}Uk\tx\u0013b^13|\u001bf;et\u007f@<^gry\u0006\f",
         ")-\b\u001eqy,|REHqp<y\u001d4kJ'}\u0018/yj@\n\u0019rl,;H\u0007w+\u0016\u007fO\u000ey/sy\r\u001dq\u0010",
         "S?s\f\u0010Y\u0002~4\u0011hH_&v\u0001\tEC@6\r\u0011\\\u0003=j\f\u001aD8~w\u0015P\u0013]|q\u0013\u0016#",
         "`*\u007f\u0016<8:q \u0005\u0000c6l\u007f\tlQb('_;\u0006=,m\u0007{g=,`n;<;h#Pagd{\u001f",
         "X{c+HC\u00052#ky[D.fk\u0018Z\u0004E~};@-N[m\u001dN\u0004H[~ y:2\"@3|\u0011PUz\u0015`\u0010Cx Gb$Ixn\u0002~\u0015\\S^7\u000f2fAU5eR\\TN\u001bL0aDs4\u0003\u0010b[,+Y\u0014@q)5e\u0016FQA9t.\u007f^@\u0013Q\nhv\u0010B\u0004\bz#.\u0018_Wi\u001f.\u0004CP2z,\u0002E\u0016\u0002",
         "C-\u0004OJ\u0018Hi\u000e\\:\u001dCm\u0002QV/\u001e*X\u000e:C\u0014q\u001a\n\u0004\u0019O.\t6V\u0017^v\u0001I\u0004\u001aSub",
         "?,[~\u0003m;$_\u001b\f{i\u001buJ\u0002\u0005x!i}\b7&.Uz\u0014\u0019\u0014\u001ePW\u0013\u000b+{XfS\u001b\u000e\u001eIW\u000f/,?JR\"8\u0000>\u000ez\u0015*\u0017\u007fH\"\u0016<\u0017vj~,\u001c\u0014\u0005\r@\u0015h8&jq\u0004\u0010\u001e6lK0\r \u0001^x;,\u0000 lg29;<\n$/\u001d$\u00025}U%,<T}U(E)EbPm){Q!\bW?,[~\u0003m;$_\u001b",
         "33aI\u0018\u0011m`nK%,\u0017v\u0000\u007fD\u0015<mlt\u0018G-N\u000ej\u001a'\ni5U@FnN6\\TF\nNkNl%\"P\u0001\u0013Z'\u001aC8EX\u001a\u00110;\u0012k\u0013\u001di\u001eTi\u0004\na\fr}\u0005\f^`da\u001b\u001313TW\u0010oM6su8=7\u0000ue\u0015\u0019I!\u0017e\u000e3B\u0011.E\u001b73j_LElpQ\u0017@D/4*U^Ah\u000e",
         "whd9\bI9\"a*f\u0011g6\u001f\u0011\u00066$x\u00105\\\u0014\u001a*\u0003`\u0005&/]8!Z\u0012q&1\u001d*3\u0011E\u0016\u0007\u001a8{Wff\u0005M{}\u0015\u001a\u000177\"\u00071\u0019\u001b4\"\u0000>!\u000e\u000fQg ,\u0015u\u007f6f\u00180\u0013d<8\u001c/\u0007'7\u0003\n1z~\b\u0003&(\u0011A\u001e\u0001!0\rq\u001eZ]N+bfd\u0007\u0015tqZ<Z\u0006\"a;<Z\u000bK$''^D.&!!\u0018t",
         "\u0015n\b$\u0001GD/\u001e?d\u0012\b8\u001c\u001b!\t\u0019q'\u007f[5dY\t|\u000e3HE2|+,~}^%\\\nD^\ny\u0000&b.\u000b!\u001d\u0017}t'*_\u001bg,*\u0005\b\u001aT^<\r\u0007'upU\u0017)\u0006TZ\t6?.k]4\u0003)\u0016xLU&?\u0011\u001ed\u0007!\u000e3\u001f\u007f54\u0015)ZT\nF]\u0012\u001ehT=\u001f\f\u001b/nx\u0019\n\u001c$\u000bz\u001f\fZ\u0014",
         "8u{v\rXi4<kuC/gx{\tE)\n9pIM97dy\u001eES",
         "G=,m\u0001>\u001d</g{#\u00171!0\u0017\u0011EvxgJFK/\u007fiFx\u0005,\"j{",
         "_p[\u000fG<_pVfY0E,N\nkd\u0001u\u0014]<;\u0005>@\u001d];\u00053)",
         ".a\u000fBK~sn\u000eFuyyr\u0013Y\u0019K%?M>N&tvO\u0000\u0014}+es\u0004\u001a`h0\u0011Y\u0015al\u000e",
         "5,,q e!),;Fs6(H}#e$o5!\"n<Tt$?c`)(%4{[",
         "}\f\u0004+\r$pN\u000e:n|?\u0019166p^{!\u0007Q}}Q;=,t\u007fLP8+_Ui\u0011 ,wVV\u0002\u0007\u000b$vv\u0007\u007fQ&Ws-y4(\\\u0004$\u001f4_N\b\u0011+7 Ph\u001e)\"%II#\u0019\"hsm\u001f\u0006WsIjX\r-bXS_9\u0007isV\n4\tPUW\u001bF\u0004{cPQ'\u000e(~Ha\u007f\u000b#o\u000f\u001a=\u0015&(5[)\u0012e-W\u0006&\u0013a\u0013",
         "?;0vVxe`oej#i}0i\u0006\u00118?m3ZF5cn0Wx{`33j",
         "q4\"umf,;#qSa&'>n?Szjb\tik7'`k4d6#^7.ysk;5(\u007f5[",
         "S8Pq6X\u000e1\u0007y\\\u0005\u0001!*s,\u0019hd\u0011cdU\rf\u0017e\"e",
         "\u0003?y\u000f\u0007\bR~o\u0014b]\u001eiq(.@\f{{\u001d\u0013an)X3\u0004H|\u0015e\u000e\u001b|\t4O\u000f#ak,\\\n\u0006\u0007w&S\u0004^u\r\u0019\"T\rdj\u0018%&>qt R\u0014\u0003\u0005Q\u0019$#)I\f\u0001P\u0000#~P5 U\u0000uw>e\u0006<d{\u000b#T%J\n}bR+~~\"CmY\u0002R=#S\u0003Y\r.\u001f\u0006\u001dAV=eW\\\u0006KE",
         "6\u0011+&D\bgPl;<\u00153nn'E\rf\u00132&N\u0015]R7;CI \u000e60[ra\u000b+=\u0007\u000f=\n %<N8\u0017-yA\u00129\u001c5BW\r$\n*8\u0006Lc\u0017R",
         "^,L22eU*\u0010nXz\u001by\u001d\u0017#$j\b\u0015\u0019\u0011m|*\t5hZV*(\u0007\"TH\u000b\b3<x\u0006\u00186\u000e\"ZPkEh\u0019zj2\u0016\u0010cDo\b\t3gNS(\u0014%\u0017g\ne0m'VK.\u000e\u0017\u0013P\u000b\u000e\f(\u0016gY?\u00115\u0016]s\u00168\u000b:Q\u0006),g;mf\u000fDW2}G0D68.Z(tn=%Ko\u000f,# \fUOm8g\u000bk\u00156gt7",
         "\u0006RdV9$HQ9U\u0004\u007fZL:\u000fhM\u000e\b`U\u0004+U\u000edU:eVSghouNJc\u0016`|\r]Z",
         "DFLVn{@NH3am\u0012\u0016{P>\u0007GFIlO>^\u0010\u007fN5{\u007fa\u001aY@\u001a]KSYVq|k\u0013Nn\r^\u0010NU@\u001dGcfak\u0011x\u0015\u001cj;\u0005\u0004@\u001eh?\u0010YFfQM\u0011E\u007f\u0018vB\u000e}]^ph#]dFvo\u0001\u0006gYi\u007f\u001c[\u0014lz;\rWg\"\na{B\u0017YH\u007f~\u0005-D\u000fv(ELD\u000f{A"
      };
      k = var42;
      String[] var43 = new String[53];
      var43[2] = "java/lang/Integer";
      var43[9] = "java/lang/Boolean";
      var43[11] = "java/lang/Float";
      var43[17] = "java/lang/Double";
      var43[25] = "java/lang/Long";
      l = var43;
      long var16 = c(8362, 4092539477385557343L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
      Direction var19;
      Direction var10000 = var19 = Direction.EAST;
      Map var18 = LadderBlock.SHAPES_BY_DIRECTION;
      VoxelShape var21 = (VoxelShape)var18.get(var19);
      Direction var20 = var10000;
      MioType0717 var44 = MioType0717.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21);
      Direction var23;
      Direction var10001 = var23 = Direction.WEST;
      Map var22 = LadderBlock.SHAPES_BY_DIRECTION;
      VoxelShape var25 = (VoxelShape)var22.get(var23);
      Direction var24 = var10001;
      MioType0717 var45 = MioType0717.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25);
      Direction var27;
      Direction var10002 = var27 = Direction.NORTH;
      Map var26 = LadderBlock.SHAPES_BY_DIRECTION;
      VoxelShape var29 = (VoxelShape)var26.get(var27);
      Direction var28 = var10002;
      MioType0717 var46 = MioType0717.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29);
      Direction var31;
      Direction var10003 = var31 = Direction.SOUTH;
      Map var30 = LadderBlock.SHAPES_BY_DIRECTION;
      VoxelShape var33 = (VoxelShape)var30.get(var31);
      Direction var32 = var10003;
      MioType0717 var37 = MioType0717.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var32, var33);
      MioType0717 var36 = var46;
      MioType0717 var35 = var45;
      MioType0717 var34 = var44;
      m$$0UP1dnAlPp78ujFhzKKwDMvSIg3lipGOr8H4rPxN48XMLJGcmsJepONH86YbsSJPGQXimXXeniJ8MRz5GazlW49yvoi69f9gV = List.of(var34, var35, var36, var37);
   }
}
