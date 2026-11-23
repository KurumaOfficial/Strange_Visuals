package me.mioclient;

import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.block.StairsBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos.Mutable;

public class FastStairsModule extends Module {
   private static final Mutable m$$YQcc7VEBsTkUeHN3opLInAVamHpopZmvOXNVBAYgxGVYI2yKaBZxzgOldT0mGG3dwEKuD4tHYAUeoKQTY4xbvJWn3v3Dz2Sob = new Mutable();
   private final MioType0557 m$$KR8dnr8pb4dR1RbK90yUjWZWlD3uB9Z0GrSaLa1iFOwKqcHT1dnJCsHcgHaaXlwABeK0A9ErgHu8R0teq4b3zUM83d27crDoz = new MioType0557();
   private boolean m$$URfOzdSpEp5Rs42l9iLXvYOFWuPKYtjSmgT86YhSA6R6QXxpzfPzlDtwDriYYtDlA2O7jWmj4ISeKrDUuocxwgSi7LASb5fIX;
   private float m$$bYG2avhD1QwVq2dGHYUGvN9qRFj9SdUbQFYL0fzj2zdodJUzQVR0bOFinermadqoRFWi5wEw17FnDl4FX7YoPCqTVqC1y5JOy;
   private static int protectionSeed = -1655169129;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public FastStairsModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
   }

   @MioContract0703
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      int var3 = 1008583404;
      MioType0265 var2 = MioClient.m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb;
      this.m$$bYG2avhD1QwVq2dGHYUGvN9qRFj9SdUbQFYL0fzj2zdodJUzQVR0bOFinermadqoRFWi5wEw17FnDl4FX7YoPCqTVqC1y5JOy = (float)var2.m$$8IuUNBBSbN8SFrmntq7LIcjAGD5lD2MT2K7DzHaDV1BUCts4MfIA8uCcD1rs2PaxqzGVfgJtrm8DunPze6b4Oswhcv2giLaAF(
         var3
      );
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      this.m$$URfOzdSpEp5Rs42l9iLXvYOFWuPKYtjSmgT86YhSA6R6QXxpzfPzlDtwDriYYtDlA2O7jWmj4ISeKrDUuocxwgSi7LASb5fIX = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
            .lastY
         < ((Entity)var4).getY();
   }

   @MioContract0703
   public void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(MioType1257 var1) {
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var10000 = ((Entity)var5).getBoundingBox();
      long var6 = -4631501856787818086L;
      double var13 = 0.0;
      double var11 = -0.1;
      double var9 = 0.0;
      Box var8 = var10000;
      Box var2 = var8.offset(var9, var11, var13);
      Box var15 = var2;
      Stream var42 = BlockPos.stream(var15);
      Predicate<BlockPos> lambdaLocal17 = var0 -> {
         int var2x = 1526234814;
         BlockPos var1x = var0;
         return MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var1x, var2x) instanceof StairsBlock;
      };
      Stream var16 = var42;
      if (!var16.noneMatch(lambdaLocal17)) {
         ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var43 = ((Entity)var18).getX();
         ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10001 = ((Entity)var19).getY();
         ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var25 = ((Entity)var20).getZ();
         double var23 = var10001;
         double var21 = var43;
         BlockPos var3 = BlockPos.ofFloored(var21, var23, var25);
         ClientPlayerEntity var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var27).isOnGround() && this.m$$URfOzdSpEp5Rs42l9iLXvYOFWuPKYtjSmgT86YhSA6R6QXxpzfPzlDtwDriYYtDlA2O7jWmj4ISeKrDUuocxwgSi7LASb5fIX) {
            ClientPlayerEntity var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((PlayerEntity)var28).isCreative()) {
               ClientPlayerEntity var29 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((PlayerEntity)var29).isSpectator()) {
                  BlockPos var30 = var3;
                  BlockPos var44 = var30.up();
                  int var33 = -406619216;
                  BlockPos var32 = var44;
                  FastStairsModule var31 = this;
                  boolean var4 = var31.m$$n1K1lh4Xm332fcDHol835LP0dc7VV9Fi9sEi07Yjp77XknPB8SoD4Mo0wwgTklDdjSV737IoBCnkWfaR3s0e9yDo4l1b65G2e(var32, var33);
                  if (var4) {
                     int var34 = 1101004800;
                     if (!(this.m$$bYG2avhD1QwVq2dGHYUGvN9qRFj9SdUbQFYL0fzj2zdodJUzQVR0bOFinermadqoRFWi5wEw17FnDl4FX7YoPCqTVqC1y5JOy < 20.0F)) {
                        int var38 = -368287667;
                        long var36 = 150L;
                        MioType0557 var35 = this.m$$KR8dnr8pb4dR1RbK90yUjWZWlD3uB9Z0GrSaLa1iFOwKqcHT1dnJCsHcgHaaXlwABeK0A9ErgHu8R0teq4b3zUM83d27crDoz;
                        if (var35.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var36, var38)) {
                           return;
                        }

                        int var41 = -2001240675;
                        boolean var40 = true;
                        MioType1739 var39 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
                        var39.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var40, var41);
                        return;
                     }
                  }

                  return;
               }
            }
         }
      }
   }

   private boolean m$$n1K1lh4Xm332fcDHol835LP0dc7VV9Fi9sEi07Yjp77XknPB8SoD4Mo0wwgTklDdjSV737IoBCnkWfaR3s0e9yDo4l1b65G2e(BlockPos var1, int var2) {
      int var3 = ((2057002072 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var2) & 0xFF);

      for (int var4 = -var3; var4 <= var3; var4++) {
         for (int var5 = -var3; var5 < var3; var5++) {
            Mutable var10000 = m$$YQcc7VEBsTkUeHN3opLInAVamHpopZmvOXNVBAYgxGVYI2yKaBZxzgOldT0mGG3dwEKuD4tHYAUeoKQTY4xbvJWn3v3Dz2Sob;
            BlockPos var6 = var1;
            int var10001 = ((Vec3i)var6).getX() + var4;
            BlockPos var7 = var1;
            int var10002 = ((Vec3i)var7).getY();
            BlockPos var8 = var1;
            int var12 = ((Vec3i)var8).getZ() + var5;
            int var11 = var10002;
            int var10 = var10001;
            Mutable var9 = var10000;
            var9.set(var10, var11, var12);
            int var14 = 285327198 - (1655169128 | var2) ^ var2 >>> 1;
            Mutable var13 = m$$YQcc7VEBsTkUeHN3opLInAVamHpopZmvOXNVBAYgxGVYI2yKaBZxzgOldT0mGG3dwEKuD4tHYAUeoKQTY4xbvJWn3v3Dz2Sob;
            if (MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad((BlockPos)var13, var14) instanceof StairsBlock
               )
             {
               return true;
            }
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void f() {
      m[0] = "Az\rb\u0019jOsJj\u001eq\u0002r\u0007+I=\u007fJ@Z\u00010fNVH:n\u001frW;\u0012jjVRx u\u007f~\u0012M\"oOTK|&\u007fg[tA\u0006tnK\u0015m\u001c@d|FX5CHX\u0017N\u001cpXuK}\u0000a@Ni]5l\\qY`HB\u0018LqZ\"2dl\u001bZ)F\u001btT|<";
      m[1] = int.class;
      n[1] = "java/lang/Integer";
      m[2] = double.class;
      n[2] = "java/lang/Double";
      m[3] = "\u0019m\u0010\u0015j)\u0019m\u0007If&\u0003&\u0007Wf3\u0004WS\u000f1";
      m[4] = "\u001bC\u0015DJB\u0015JRLMYXK\u001f\rHF1\u0015\n\\iBDI\tZjA\u0012oUEMK;Iv|kyNJpa\u001bk\u0001GjbOnNVs\u001fhA\foqjaF;`H\u0010w\\\u0003UuOeD\u0010\u0010RCtw@PV_TC\u000eOzDRC,WUapc\u0014\u0012JPPz$NZzd";
      m[5] = "\u0011K3:g1\u0011K$fk>\u000b\u0000$xk+\fqu'9`";
      m[6] = "Q:y,J Q:npF/KqnnF:L\u0000?0\u0013q";
      m[7] = "\u001eEa\rT&\u0010L&\u0005S=]MkDx\n\u0004e*\fv\u007f<M\nSQ\u000e\u001cD\u001e\u0006sqEg+\u000bD\u0018\u0001\u00178\u0014\b'\u0011S'6t\f=F)'\u007f\u00061\u0017:\n\u007f\u0006+d(\n\\\u001a\u0000A\u001b'|\u001e6W&Xp\u0000\"B$!w~AG'6\u000b\u0010\u0007p\u0005\fZ/Gux-q,'\u0019\n-|";
      m[8] = long.class;
      n[8] = "java/lang/Long";
      m[9] = "IV^E\"EIVI\u0019.JS\u001dI\u0007._Tl\u0018X|\u0014\u0003PF\n<_x\u0001\u0019Xv";
      m[10] = "\u001cZN!\u0013E\u0012S\t)\u0014^_RDhN\u007f\t\\,\u0015-l\u0003^\u0016?Oo\u0000T7+B\u0012Fz\u0019>;k&J\u001989r\u0016Q\r~\u0019\u001f\"G9\u001d-H5M\f9/nI\\${ a=\u000e8<\u001ei0E\u0002#.r\"E\u0005\u0006Oi\u0019l\u0006\u001d\"}Iu\u0011>>G\be2\u0019\fa(\u000e*+3";
      m[11] = boolean.class;
      n[11] = "java/lang/Boolean";
      m[12] = "\u000fitM7.\u0011an\u0002j/\u0017mcA7\b\u0011zgMt";
      m[13] = "f=qC}Yx5k\f5Yb?sK<B\"\fuG7Eo=sG";
      m[14] = "kR\u0011\u0017\u0018\u0011kR\u0006K\u0014\u001eq\u0019\u0006U\u0014\u000bvhW\nM";
      m[15] = "2\u0018j\u001d3\b9\u0017{R[\b7\u0018h";
      m[16] = float.class;
      n[16] = "java/lang/Float";
      m[17] = "}ks\u0011Qdsb4\u0019V\u007f>cyXrS]I\u000f8lFqG9+\f|fZ(&bx$_8+\u0000ZDi\u0017\u000bs~r~*M`}s}*%\nHx<\u001b:NJvv\u001a=KmQykJzIIG)\u000e\u000b3dD\u0004\u0015YB[[\b8zDTW\u001c\u0012maZj*)\u000eHT<o\fv";
      m[18] = "q\u001c ud\u0015z\u00131:\u000e\u0016n\u001f:q";
      m[19] = "t'}|\u0014\\z.:t\u0013G7/w5\u0004w}z=w\u001b\u0004AtfF\u0013{]\t\u001eW\u0013za4\u0007!Hf!\u00140 \u0014_L\u0003cs;Pi#\u0019U\u0019JX\u000e\u001aP>G-\b&v\u000fQ{w ]<i+82y2[M4\u0014C,Kx*\u0001yK[s!jS+\u0006{\u000e\u0000Z\r]xz\u0005\u007f9";
      m[20] = void.class;
      n[20] = "java/lang/Void";
      m[21] = "\u001e$~Ct~\u0015+o\f\u0015p\u001e kV";
      m[22] = "6.>d%9n.i`\u001d\"%=1 ^~mqkIx|2+9rQ\u0007nug\" \u0003Q);r\"\u0019W \u0019x,<Dpo&L%q.hI~!Q[gBz\u000b5T0!b8fM4}Q+kJ\t&&xHv\u001dR{$V\u007f>C&<1|fhQ 5uns#zF+:\u0019&9hp,$x>isW -}u*get85\u0011hhv'5+mp&7\t";
      m[23] = "\u0013w\u0006^*7Mp\u0007]QoEu\u0007X=]\u00111]\u0001i\n\u00119]Cj:T`\u0018\u0003Q";
      m[24] = "\u0013\u00193_1]M\u001e2\\J\u0005E\u001b2Y&7\u0014Vl\u0005u`\u0011\u0016l\u000e \u0006O\u0007+CJYYYbT,\u0007H\u001e/>s\u0011\u0016W8X-\u0000Q\u001aR\u00054\u0001I\u001co[3\u0000Jg";
      m[25] = "%~$7\u0019\u000bds-I\u0001\u001623T49|TIN#\"\nEMo,\u0002Fg<Q\b\u000fXWLYt\u0000v$FIs'\u0005RqU (d'IH\u0002\u0018A\"F{\b-\ncH~\u0005]@e9M \u0014ClLK'\u000bxbypy(Gx[g$ZP\"Dn6\u0004Q`9z( SWM\u0015pT\u0000b8%5\rE\"\u0003,8Z\nter)\u001dG\u001e";
      m[26] = "5p\u0003\\vYn AO\u0012Gfc\u001cK~u2'E\u0014)\"2/FP)\u0012wv\u0003\u0010\u0012\u001b;%\u0000\u0017\"^b`@,+\u00121cG\u001cnKt#|\u0012}]{{\u0007I-\u001fh\u001f";
      m[27] = ">Tz^xCi^rZ\nGiJ}yc]eL\u0010\r:M2\u001d}\u00010\\q,/MaA2\u0016*U1Q\u000e";
      m[28] = "WE7.\u001f\u001d\tB6-dE\u0001G6(\bwV\nivY ]Ah \u0014CT\u0000g0d\u0010\u0014Q4=\u0006G\u001eY0O";
      m[29] = "Uk%\u000bN8\u000f{h\t>#\u0002wtSR\u0011R;.\u0005>w\u00155{D]~T:k4";
      m[30] = "9`^J$\u001f76VB\u0019@5&mFeZ\u000f=iC~H/Z\u001e\u0017#]hj[Nf\u001dS0\u0019Ye\u001091X\\(!";
      m[31] = "Bd9H\u001fQ\u000ee,Aps; \u0001|\u0011J\u0010;mwM\u0018\u0001\u0018\u000fiOx&?4V\u0015\u0019B\u00187_\u0001\u0019&\u0018jM9z\u000e\u0006\u0000\u0010\u000fx6\u00159F\rE=f:\u0011>L1?\u001fW<[&7\rq(Z \bag4D?g2W\u0002OC\u001b7p g\u0011a\u0001v0J5\u001f \u00140Q\u001f\u0014\u0010-N\u001a\u000f?jU\b]O>P\u0014@\u001b\u0003c`Q\u0019^CX";
      m[32] = "\"\u0019\u001e\u0015\u001f\u001bx\tS\u0017o\u0000u\u0005OM\u00032\"B\u0014\u0013_e!\b\u0011\u001a\u0005\u0003\u007f\u0019VWo";
      m[33] = "j\u0014^+5_9IK*Y[-Ub.\u0012\\D$q\u00119cb$R0\"y?%\u000b\n:[`#K-\u001eL8'b\u0002ipA\u0007f*:T@)`,fWL=W\u0005\u0016\u0003LC\u0000\"?we\b]5<pN>\u0003~2`e\u001eJwenh\u0002\u007fv\b\u007fM&i\t\u0006N^Db\ncy\\\u0018\u000bNg\u0005q\u001e\u00016!B1\u001f;wi\u0004}B\u000b20A=y\u0004?2^=C\u0001'bN\u0001";
      m[34] = "vT5FpM\u007f\u0015:V\u0000K*RkNlyv\u001e:)9_y\u001eaOgN>S\u000b\u0010q\u0010wDmN`W:.2X>\u001e-HlIySG\u001fq\u0017o^$\u00160\u0018\u007f.";
      m[35] = "\u0003\r\u0004%\u000f3]\n\u0005&tkU\u000f\u0005#\u0018Y\u0001K]tH\u000e\u0003\r\u0004%\u000f3]\n\u0005&t";
      m[36] = "\u001c\u0010t# $F\u00009!P?K\f%{<\r\u0019K\u007f!PeW\u001b% j`OK5\u001c";
      m[37] = "!\u0011\n/z1\u007f\u0016\u000b,\u0001iw\u0013\u000b)m[#WQp:\f#_Q2:<f\u0006\u0014r\u0001";
      m[38] = "A\u00191\u007f2#\u001b\t|}B8\u0016\u0005`'.\nEI0\u007fr]D\bk ~gA\u0010;0B";
      m[39] = "n\f8'\t\r0\u000b9$rU8\u000e9!\u001eglJcxN0lBc:I\u0000)\u001b&zr";
      m[40] = "i@\u001fvE\u00153PRt5\u000e>\\N.Y<i\u001b\u0015p\nkjQ\u0010y_\r4@W45";
      m[41] = "x|m\b!\\}|c\u0010\u001d\u0001t\u007fk;|\u0019hEc=z\u0018y}iq#^c~>\te\u0019#\u007f\u0004Hl[#sb\u0016}\u001cn\u0019";
      m[42] = "R1`2@u_: q0o\u0012r8uVjX\u0012;k`R}\u001e:si0a\u001f2;~U\u000e\"6qbn\u0001\u001e%A\u007fKA\u001d\u0007WwFg46lLOo\u00075[\u0001qn\u001a\u0016NzLZ\u0017\u0000swJc\u001c:IQ5D>\u0004S\t;_\u0002\u001dIYx@\u0001\u0002AsL\\g\u00154as\u000e\u0002'\u000b\u000f{U>g1\nc\u0005.[2\u00000BekwYu\u0002^67ZgY0\"v\u000e:>";
      m[43] = "0\u001f.\u0001gjj\u000fc\u0003\u0017qg\u0003\u007fY{C0C/\u0004'\u00145\u000et^+.0\u0016$N\u0017";
      m[44] = "\u0001\u001ft0<)[\u000f92L2V\u0003%h \u0000\u0001D~5uW\u0002\u000e{?&1\\\u001f<rL";
      m[45] = "\n\u0007Tmkt^_\bm\u0006)\u001d\u0010\u0015qX6~\u0005+\\_%\u0001\r\u001d!X!\u000eE\\bh\u0013\fu\u001eZ:w]Q\u0007[J}Uc\r/I.\bf6bl\nq}\roT\u001cmP\bper\b[SZ<%`d-q9\tRuSTJ\u0002omSOYs\u000fV%vt.Le\bjC\u001elU\u0000\u0010=2P]\u0017-c5Q^l)6vM\u0007\\lo3\r<P}v/CA\u001d!x*1";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "FastStairs";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Makes you move faster on stair blocks.";
   }

   static {
      String[] var25 = new String[]{
         "E\u00cf'\u00d1\u0091\u00d3V1\u00e9\u0084\u008b\u00db\u00c7\u009c`<I^\u0010\u00b3\u008a\u009f\u0002\u00b9\u00e2\u00e7\f\u0080\u0012/&\u00bb\u008c6\u0013/\u001e\u00cd",
         "\u00af\u0097\b\u00cbO\u00f7\u00b1m\t\u009a"
      };
      e = var25;
      String[] var26 = new String[2];
      f = var26;
      long[] var27 = new long[]{
         -8172485809856034630L,
         -473880301101554883L,
         -6533470362187855874L,
         7497157028202996492L,
         3413724916479565170L,
         -8998161733805417616L,
         5855500739781750946L,
         7979369798109725953L,
         -4646638744950513713L,
         760554025322161305L,
         -406984853032712689L,
         -3099661034608847064L,
         4974743928360809261L,
         -1809319024206929184L,
         -352492139354061450L,
         -7415035642257656870L,
         -3625038275112188645L,
         8163420607272378963L,
         737038640455994127L,
         -630153670625833369L,
         2539740216814479203L,
         5366659108758869566L,
         2635740649072467970L,
         6073207198164605117L,
         3699029181637726676L,
         1195815385062124377L,
         3446443995875496959L,
         -6044520201742858047L,
         -1244538990153088471L,
         -8145704805999941385L,
         4120644366417329793L
      };
      g = var27;
      Integer[] var28 = new Integer[31];
      h = var28;
      long[] var29 = new long[]{
         5788627540286656692L,
         1901390425958679599L,
         726199650416501372L,
         2421009113657065475L,
         708031334662394607L,
         3488906472832777433L,
         -2145335156521209953L
      };
      i = var29;
      Long[] var30 = new Long[7];
      j = var30;
      Object[] var31 = new Object[]{
         "Az\rb\u0019jOsJj\u001eq\u0002r\u0007+I=\u007fJ@Z\u00010fNVH:n\u001frW;\u0012jjVRx u\u007f~\u0012M\"oOTK|&\u007fg[tA\u0006tnK\u0015m\u001c@d|FX5CHX\u0017N\u001cpXuK}\u0000a@Ni]5l\\qY`HB\u0018LqZ\"2dl\u001bZ)F\u001btT|<",
         int.class,
         double.class,
         "\u0019m\u0010\u0015j)\u0019m\u0007If&\u0003&\u0007Wf3\u0004WS\u000f1",
         "\u001bC\u0015DJB\u0015JRLMYXK\u001f\rHF1\u0015\n\\iBDI\tZjA\u0012oUEMK;Iv|kyNJpa\u001bk\u0001GjbOnNVs\u001fhA\foqjaF;`H\u0010w\\\u0003UuOeD\u0010\u0010RCtw@PV_TC\u000eOzDRC,WUapc\u0014\u0012JPPz$NZzd",
         "\u0011K3:g1\u0011K$fk>\u000b\u0000$xk+\fqu'9`",
         "Q:y,J Q:npF/KqnnF:L\u0000?0\u0013q",
         "\u001eEa\rT&\u0010L&\u0005S=]MkDx\n\u0004e*\fv\u007f<M\nSQ\u000e\u001cD\u001e\u0006sqEg+\u000bD\u0018\u0001\u00178\u0014\b'\u0011S'6t\f=F)'\u007f\u00061\u0017:\n\u007f\u0006+d(\n\\\u001a\u0000A\u001b'|\u001e6W&Xp\u0000\"B$!w~AG'6\u000b\u0010\u0007p\u0005\fZ/Gux-q,'\u0019\n-|",
         long.class,
         "IV^E\"EIVI\u0019.JS\u001dI\u0007._Tl\u0018X|\u0014\u0003PF\n<_x\u0001\u0019Xv",
         "\u001cZN!\u0013E\u0012S\t)\u0014^_RDhN\u007f\t\\,\u0015-l\u0003^\u0016?Oo\u0000T7+B\u0012Fz\u0019>;k&J\u001989r\u0016Q\r~\u0019\u001f\"G9\u001d-H5M\f9/nI\\${ a=\u000e8<\u001ei0E\u0002#.r\"E\u0005\u0006Oi\u0019l\u0006\u001d\"}Iu\u0011>>G\be2\u0019\fa(\u000e*+3",
         boolean.class,
         "\u000fitM7.\u0011an\u0002j/\u0017mcA7\b\u0011zgMt",
         "f=qC}Yx5k\f5Yb?sK<B\"\fuG7Eo=sG",
         "kR\u0011\u0017\u0018\u0011kR\u0006K\u0014\u001eq\u0019\u0006U\u0014\u000bvhW\nM",
         "2\u0018j\u001d3\b9\u0017{R[\b7\u0018h",
         float.class,
         "}ks\u0011Qdsb4\u0019V\u007f>cyXrS]I\u000f8lFqG9+\f|fZ(&bx$_8+\u0000ZDi\u0017\u000bs~r~*M`}s}*%\nHx<\u001b:NJvv\u001a=KmQykJzIIG)\u000e\u000b3dD\u0004\u0015YB[[\b8zDTW\u001c\u0012maZj*)\u000eHT<o\fv",
         "q\u001c ud\u0015z\u00131:\u000e\u0016n\u001f:q",
         "t'}|\u0014\\z.:t\u0013G7/w5\u0004w}z=w\u001b\u0004AtfF\u0013{]\t\u001eW\u0013za4\u0007!Hf!\u00140 \u0014_L\u0003cs;Pi#\u0019U\u0019JX\u000e\u001aP>G-\b&v\u000fQ{w ]<i+82y2[M4\u0014C,Kx*\u0001yK[s!jS+\u0006{\u000e\u0000Z\r]xz\u0005\u007f9",
         void.class,
         "\u001e$~Ct~\u0015+o\f\u0015p\u001e kV",
         "6.>d%9n.i`\u001d\"%=1 ^~mqkIx|2+9rQ\u0007nug\" \u0003Q);r\"\u0019W \u0019x,<Dpo&L%q.hI~!Q[gBz\u000b5T0!b8fM4}Q+kJ\t&&xHv\u001dR{$V\u007f>C&<1|fhQ 5uns#zF+:\u0019&9hp,$x>isW -}u*get85\u0011hhv'5+mp&7\t",
         "\u0013w\u0006^*7Mp\u0007]QoEu\u0007X=]\u00111]\u0001i\n\u00119]Cj:T`\u0018\u0003Q",
         "\u0013\u00193_1]M\u001e2\\J\u0005E\u001b2Y&7\u0014Vl\u0005u`\u0011\u0016l\u000e \u0006O\u0007+CJYYYbT,\u0007H\u001e/>s\u0011\u0016W8X-\u0000Q\u001aR\u00054\u0001I\u001co[3\u0000Jg",
         "%~$7\u0019\u000bds-I\u0001\u001623T49|TIN#\"\nEMo,\u0002Fg<Q\b\u000fXWLYt\u0000v$FIs'\u0005RqU (d'IH\u0002\u0018A\"F{\b-\ncH~\u0005]@e9M \u0014ClLK'\u000bxbypy(Gx[g$ZP\"Dn6\u0004Q`9z( SWM\u0015pT\u0000b8%5\rE\"\u0003,8Z\nter)\u001dG\u001e",
         "5p\u0003\\vYn AO\u0012Gfc\u001cK~u2'E\u0014)\"2/FP)\u0012wv\u0003\u0010\u0012\u001b;%\u0000\u0017\"^b`@,+\u00121cG\u001cnKt#|\u0012}]{{\u0007I-\u001fh\u001f",
         ">Tz^xCi^rZ\nGiJ}yc]eL\u0010\r:M2\u001d}\u00010\\q,/MaA2\u0016*U1Q\u000e",
         "WE7.\u001f\u001d\tB6-dE\u0001G6(\bwV\nivY ]Ah \u0014CT\u0000g0d\u0010\u0014Q4=\u0006G\u001eY0O",
         "Uk%\u000bN8\u000f{h\t>#\u0002wtSR\u0011R;.\u0005>w\u00155{D]~T:k4",
         "9`^J$\u001f76VB\u0019@5&mFeZ\u000f=iC~H/Z\u001e\u0017#]hj[Nf\u001dS0\u0019Ye\u001091X\\(!",
         "Bd9H\u001fQ\u000ee,Aps; \u0001|\u0011J\u0010;mwM\u0018\u0001\u0018\u000fiOx&?4V\u0015\u0019B\u00187_\u0001\u0019&\u0018jM9z\u000e\u0006\u0000\u0010\u000fx6\u00159F\rE=f:\u0011>L1?\u001fW<[&7\rq(Z \bag4D?g2W\u0002OC\u001b7p g\u0011a\u0001v0J5\u001f \u00140Q\u001f\u0014\u0010-N\u001a\u000f?jU\b]O>P\u0014@\u001b\u0003c`Q\u0019^CX",
         "\"\u0019\u001e\u0015\u001f\u001bx\tS\u0017o\u0000u\u0005OM\u00032\"B\u0014\u0013_e!\b\u0011\u001a\u0005\u0003\u007f\u0019VWo",
         "j\u0014^+5_9IK*Y[-Ub.\u0012\\D$q\u00119cb$R0\"y?%\u000b\n:[`#K-\u001eL8'b\u0002ipA\u0007f*:T@)`,fWL=W\u0005\u0016\u0003LC\u0000\"?we\b]5<pN>\u0003~2`e\u001eJwenh\u0002\u007fv\b\u007fM&i\t\u0006N^Db\ncy\\\u0018\u000bNg\u0005q\u001e\u00016!B1\u001f;wi\u0004}B\u000b20A=y\u0004?2^=C\u0001'bN\u0001",
         "vT5FpM\u007f\u0015:V\u0000K*RkNlyv\u001e:)9_y\u001eaOgN>S\u000b\u0010q\u0010wDmN`W:.2X>\u001e-HlIySG\u001fq\u0017o^$\u00160\u0018\u007f.",
         "\u0003\r\u0004%\u000f3]\n\u0005&tkU\u000f\u0005#\u0018Y\u0001K]tH\u000e\u0003\r\u0004%\u000f3]\n\u0005&t",
         "\u001c\u0010t# $F\u00009!P?K\f%{<\r\u0019K\u007f!PeW\u001b% j`OK5\u001c",
         "!\u0011\n/z1\u007f\u0016\u000b,\u0001iw\u0013\u000b)m[#WQp:\f#_Q2:<f\u0006\u0014r\u0001",
         "A\u00191\u007f2#\u001b\t|}B8\u0016\u0005`'.\nEI0\u007fr]D\bk ~gA\u0010;0B",
         "n\f8'\t\r0\u000b9$rU8\u000e9!\u001eglJcxN0lBc:I\u0000)\u001b&zr",
         "i@\u001fvE\u00153PRt5\u000e>\\N.Y<i\u001b\u0015p\nkjQ\u0010y_\r4@W45",
         "x|m\b!\\}|c\u0010\u001d\u0001t\u007fk;|\u0019hEc=z\u0018y}iq#^c~>\te\u0019#\u007f\u0004Hl[#sb\u0016}\u001cn\u0019",
         "R1`2@u_: q0o\u0012r8uVjX\u0012;k`R}\u001e:si0a\u001f2;~U\u000e\"6qbn\u0001\u001e%A\u007fKA\u001d\u0007WwFg46lLOo\u00075[\u0001qn\u001a\u0016NzLZ\u0017\u0000swJc\u001c:IQ5D>\u0004S\t;_\u0002\u001dIYx@\u0001\u0002AsL\\g\u00154as\u000e\u0002'\u000b\u000f{U>g1\nc\u0005.[2\u00000BekwYu\u0002^67ZgY0\"v\u000e:>",
         "0\u001f.\u0001gjj\u000fc\u0003\u0017qg\u0003\u007fY{C0C/\u0004'\u00145\u000et^+.0\u0016$N\u0017",
         "\u0001\u001ft0<)[\u000f92L2V\u0003%h \u0000\u0001D~5uW\u0002\u000e{?&1\\\u001f<rL",
         "\n\u0007Tmkt^_\bm\u0006)\u001d\u0010\u0015qX6~\u0005+\\_%\u0001\r\u001d!X!\u000eE\\bh\u0013\fu\u001eZ:w]Q\u0007[J}Uc\r/I.\bf6bl\nq}\roT\u001cmP\bper\b[SZ<%`d-q9\tRuSTJ\u0002omSOYs\u000fV%vt.Le\bjC\u001elU\u0000\u0010=2P]\u0017-c5Q^l)6vM\u0007\\lo3\r<P}v/CA\u001d!x*1"
      };
      m = var31;
      String[] var32 = new String[46];
      var32[1] = "java/lang/Integer";
      var32[2] = "java/lang/Double";
      var32[8] = "java/lang/Long";
      var32[11] = "java/lang/Boolean";
      var32[16] = "java/lang/Float";
      var32[20] = "java/lang/Void";
      n = var32;
   }
}
