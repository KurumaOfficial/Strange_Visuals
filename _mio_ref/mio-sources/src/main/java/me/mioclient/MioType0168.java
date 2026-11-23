package me.mioclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;

public final class MioType0168 implements MioContract1416 {
   private final List m$$qMdnpSBQlpQ2Decac70OST703cm0NsKi1JSx2KGd5gT9i6kFw3neIR925bpe6nCC7pq7BJs1lvgk5OQRhq0gdvm1JrE6p4eCg = new ArrayList(64);
   private final AutoCrystalModule m$$pcuRAcqwMobiaCqL62zqiQGhMpIMy3JFlFEy661DLN46PmONMq5q4jbxgDtayzh1kbXw9UMmr77oD89bcVKLWXfGGFH8VIeg4;
   private static int protectionSeed = 1356119567;
   private static final long[] c;
   private static final Integer[] d;
   private static final Object[] e;
   private static final String[] f;

   public MioType0168(AutoCrystalModule var1) {
      this.m$$pcuRAcqwMobiaCqL62zqiQGhMpIMy3JFlFEy661DLN46PmONMq5q4jbxgDtayzh1kbXw9UMmr77oD89bcVKLWXfGGFH8VIeg4 = var1;
   }

   public synchronized void m$$ieUJaFpYK2EpOCxhQyyeP7TChJZhxFl9bK0iTwq6bXBDp7GKaPGlCgFAFZ2wmdf0IHDjMbGXYK4cpLmJlATNFhkkSuUJtXjfl(int var1) {
      List var6 = this.m$$qMdnpSBQlpQ2Decac70OST703cm0NsKi1JSx2KGd5gT9i6kFw3neIR925bpe6nCC7pq7BJs1lvgk5OQRhq0gdvm1JrE6p4eCg;
      var6.clear();
      ClientWorld var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var8 = var7.getEntities();
      Iterator var2 = var8.iterator();

      while (true) {
         Iterator var9 = var2;
         if (!var9.hasNext()) {
            return;
         }

         Iterator var10 = var2;
         Entity var3 = (Entity)var10.next();
         if (var3 instanceof LivingEntity var4) {
            AutoCrystalModule var10000 = this.m$$pcuRAcqwMobiaCqL62zqiQGhMpIMy3JFlFEy661DLN46PmONMq5q4jbxgDtayzh1kbXw9UMmr77oD89bcVKLWXfGGFH8VIeg4;
            int var11 = -452591322;
            int var10002 = (Integer.reverseBytes(var11) ^ var1 - 37) + 43 << 16;
            int var12 = -452591322;
            int var13 = (var10002 | (Integer.reverseBytes(var12) ^ var1 - 37) + 43 >>> 16) ^ 1356119608;
            int var16 = Integer.reverse(var13) - 37;
            LivingEntity var15 = var4;
            AutoCrystalModule var14 = var10000;
            if (!var14.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var15, var16)) {
               if (var3 instanceof PlayerEntity var5) {
                  PlayerEntity var18 = var5;
                  List var17 = this.m$$qMdnpSBQlpQ2Decac70OST703cm0NsKi1JSx2KGd5gT9i6kFw3neIR925bpe6nCC7pq7BJs1lvgk5OQRhq0gdvm1JrE6p4eCg;
                  var17.add(var18);
               }

               MioType0042 var19 = this.m$$pcuRAcqwMobiaCqL62zqiQGhMpIMy3JFlFEy661DLN46PmONMq5q4jbxgDtayzh1kbXw9UMmr77oD89bcVKLWXfGGFH8VIeg4.m$$2hPaDdf103a2WnzETe8mDvMyNmMCj1g1hIfItKVeBCq11Yqkw26EYfCOkLNKFNxeAAku9mgGr4uJCvpDM1IEAf4RFIHrkCdSZ;
               Boolean var20 = (Boolean)var19.getValue();
               if (var20) {
                  int var23 = ((610179196 + var1 >>> 15 | 610179196 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
                  LivingEntity var22 = var4;
                  MioType0168 var21 = this;
                  if (var21.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var22, var23)) {
                     LivingEntity var25 = var4;
                     List var24 = this.m$$qMdnpSBQlpQ2Decac70OST703cm0NsKi1JSx2KGd5gT9i6kFw3neIR925bpe6nCC7pq7BJs1lvgk5OQRhq0gdvm1JrE6p4eCg;
                     var24.add(var25);
                  }
               }
            }
         }
      }
   }

   public synchronized List m$$LyHd5HHzEQKddB5GplqTvoH6Y0nC60t7DsGCKMIXcRkmdn1WzDL7ad7ALlTLjYKNMcWU6mhXTn0xesTFdLXFQyrdCt5CTmu6V(int var1) {
      return new ArrayList(this.m$$qMdnpSBQlpQ2Decac70OST703cm0NsKi1JSx2KGd5gT9i6kFw3neIR925bpe6nCC7pq7BJs1lvgk5OQRhq0gdvm1JrE6p4eCg);
   }

   public boolean m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(LivingEntity var1, int var2) {
      return var1 instanceof WitherEntity || var1 instanceof EnderDragonEntity || var1 instanceof WardenEntity;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -5181686499366874120L,
         3258143769076418992L,
         -3028981281785832738L,
         -3365465627620287218L,
         -475169758594623127L,
         -7453130624557457072L,
         9136336758460785604L,
         3972684019534428625L,
         -6093920120874194946L,
         3008670853441408912L,
         5822048500686246312L,
         3632937487383158045L,
         -5108735379759916005L,
         4686513824379291211L,
         8060509285865428964L,
         8300741660556817500L,
         -8820045955813032413L,
         5732266374196814009L,
         8465462345135031406L,
         1236071769557860733L,
         4259144272704970737L,
         -6315322100697450549L
      };
      c = var0;
      Integer[] var1 = new Integer[22];
      d = var1;
      Object[] var2 = new Object[]{
         "Co41lfMfs9k}\u0000g>x@JYO\u007f0N?ag_oiNAnK:K1\u0018M~7|X\\=m(0gLyr\nLL`l|\u001bGFl=o6GFvN}6dZ]kN\u001bD^k}sdH@\u007fhq\u001dO>\u001cmr\n3PZZP0bo\u001a_-\u0011Ilz3_\u0011D",
         long.class,
         int.class,
         "yPG:|{gX]u\u001bzvCP/=|",
         "#EljW\u0015(J}%6\u001b#Ay\u007f",
         "\b\u001cU}f\u0010\u0003\u0013D2\n\u0013\r\u0011F}&",
         boolean.class,
         "GZc\u00079mYRyH[q^O",
         "0ne,wn0nrp{a*%rn{t-T'1\"",
         "\f&tX4g\u0007)e\u0017S\u007f\u00035c[vn",
         "fn?[(ihgxS/r%f5\u0012t>xd\"]#@RG`L%_BaSQ6O^rTr s=L]F\u0010IzfRs+\u007fHRXe\u0003\u007f@`Cf\"MA[Rf\u000bggBz\u0002\u0011~h@|}wgc{ft\u001bI{?X\u0000859MEz(D8a)S\u0004`AmD@\u0019",
         "I\u001b\u0003dtHI\u001b\u00148xGSP\u0014&xRT!Fy)\u0018",
         void.class,
         "w\u0010\u00048n{|\u001f\u0015w\tyi\u0014\u0015<2",
         "fZ3\u001c\u000e\u000ehSt\u0014\t\u0015%R9UW6Eei+T\u0000NU$\u0006TX9\ru\u001a+\u001baOI?1\u000e8zU6/\u0011yXn?\u0014\brrQ\u0012\u000e,QOv\u0004=\u000f3W-\u0002S\tOS/ \u00064\u007fk[E&\nD\\y\u0001!SQlE4?1Bg$7.*D\u0007+\u0016\u0016\u0019fPz8\u0003",
         "C\u001b\u007f@eYM\u00128HbB\u0000\u0013u\tGWYJ\u001f\\yNvF\u0000\u001ae\u0001c\u00067\u0018IEK\u000e'\\;s{\b\u0007AT\u0002{(\bC~Nw2feHgx\u000e TDTE=\"\u001bD|~9\u0000G4|G\u0015\u000bb;rTL\tLMRgN\u0002IaOW\u000f\bfJF\\07[f\u0004X\u0010\u0010FE",
         "'^\u000e)b=fRM+\u001c:pACV&.sPS(m,e^?",
         "WwrC9J\u001d\u007f*EYY\u000brp\u00120U2|p\u000243P+*\u0012)K\u0015ny\u0007Y",
         "<\u0006Y7I~\u007f\fIr5umQ30Gr`QM{Edn=\u000f4\u000bqqEJqXd\u0001",
         ")\u0010VXq\u007f,\u0010\u000f\u0010\u000b!y\u0010\u000fNg\u0013-\\V\u00101D*\u0003\u000bPku*\t\u001eL\u000b",
         "c\u00120n%T E2?\u001eUpT'h\\J\u0004@\u0016DOo\u001b\u001e\tpLo:?&A/@\u000e\u0016\u0007eNJm\u0011\u001bLB\\f\u0011\b{$\u00001\u0002/:Uy\u001c\u0015\u0013GxR\u0003\u0011\bqBP#\u0000?F#\n<)\u0019OAq\u000e5hFDH\u001b@\u0011qYBc jFolb\u0016\rs!\r5\u0007\t\u0001.\n$\u0001hq~Ia\nV;&N2\u00028?b^0xj? ],\u0000/zsH\\",
         ".?\u0017r\u0010aq~\u000f\u001c9U8U8}\u0000~#93!Ro\u0000[-#2H'`\u0012yS,\u0000c\u001bmSH\u0000>\tU0`\u001eTTc2X\rm\u0002a\u000fS~nUR\u0006_'K\u0013P\u0011H/Y5D\u0010N\u00105#X\u000eQ\u007ff\u0013n\u0005-\u0003c4L-\u007fyU2\\\u0000[\u0007tP\\\u001bq\fDin\u0012(p\u007f\u0004m\u0019c@>Qb\u0005k.:\u0015r\u0007\u0011",
         "\u001c?\u0002D\u001a<_5\u0012\u0001f5Ei\u0001\u0003fn]h\u000f\u0017\u0014<Db\u0002y",
         "\u0005\u0017\u0011\u0019\u0007d\u0005\u001d\u0004\u0005g4G\u0015\u000f\t\u001b2AxO\u000fV*E\u0019\u000e\u0003\u0015(;",
         "ckA$*\u0001\"g\u0002&T\u00000\u007f66$\u001cY8Ne9\u0010!}\u000b6,`",
         " \u0019g\tD\u0004(\u0014|Yz\u001f|\u000ea\u001a\u0001\b\u0011J4\u001e\u0014\u001f\u007fNp\u000e\u0016e+Hr\u000e\u0000\u000b/\fb\fz",
         "\u0013\u000b\u00121vc\u0002X\u00129\nr\u0017Gv*n`\u0017;\u00121d|\u0016EY3rrz",
         "]y_Z$\u001dUtD\n\u001a\u0006\u0001nYIa\u0011&aH^a|V(J]`\u0012RlZ_\u001aFTnZItB\u0010~X3",
         "4|W09\u0017< \u000e ^\fq3\n$\u0019\u0018;s\u0006\u0010\f*`B8'eT\u001f&\u001b;;\u0016deZ0\u0000&mz\u0007\u001ec,#%4\u001a\u001c#\u000fS*\u0007f-\fA!|0S#&Z)\u0007\u00070 Q*\f\u000f4''{\u0011.:g\u0015\fg;\u0004g795$\u0010\"$-/\u000b={\u00161\u001e\u0012\u0018XT@nS%fT0>\u0010`mjzf\u00173e\u0004~\"\u00071\u001fV~`\u0004-g\u0013;3\u0011]"
      };
      e = var2;
      String[] var3 = new String[29];
      var3[1] = "java/lang/Long";
      var3[2] = "java/lang/Integer";
      var3[6] = "java/lang/Boolean";
      var3[12] = "java/lang/Void";
      f = var3;
   }
}
