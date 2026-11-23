package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public class MioType1736 extends MioType0134 {
   private static final float m$$2YsAwfXJq9IIkvIJhqcTjYbmoTge2Vqhr833w0a7XDK1XbzWCWpJabli1AoRkRlfHsWlxR80I7XSmleHeeneCYm4mj2hoD99S = 0.458F;
   private static int protectionSeed = 1298781356;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   public MioType1736(VelocityModule var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0714 var1) {
      MioType0714 var7 = var1;
      int var10000 = var7.m$$sFaMRYlKkZGspr5VX3QmLJ1iLXkFRgmIEonMRN5Vqm1AxlXbXjxUV34sni1eCQ9XE2tZXxRYNtgVhQoxxkP6DuhHlWZoLACtt();
      ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (var10000 == ((Entity)var8).getId()) {
         MioType0042 var9 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$tZWLVvOmG77QubcQSAgiJf0zkSSsUeK1NR0bn1N5nrJLpfygeRdJeUOj067WzNSIxptXM1s4gI9ZRY7D0vDRBdrL0pyV5rjTu;
         Integer var10 = (Integer)var9.getValue();
         int var2 = var10;
         MioType0042 var11 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$PTTOOjDW5yVB2CquRXiU5cBuqsqq5F61bOzXSXQPGaTyOmbhk7yE6to9zMFr8f05WuTdnejxQdA9JG3S44htNU1Lm4xXBUsxH;
         Integer var12 = (Integer)var11.getValue();
         int var3 = var12;
         MioType0042 var13 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$BNxS9NB0h3zhjTXXo3mq8PtFYoOpTT757WQBvog4YlbsYaPy8mkGiH3GUFglbRKIZm3X2uxZ1g9othqNQpyU63eTr7y5tXsvr;
         Boolean var14 = (Boolean)var13.getValue();
         int var4 = var14 ? -1 : 1;
         MioType0714 var15 = var1;
         Vec3d var5 = var15.m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4();
         Vec3d var16 = var5;
         float var10001 = (float)var16.length();
         int var19 = -456189304;
         float var18 = var10001;
         MioType1736 var17 = this;
         if (!var17.m$$tPGyk1Tzo5VjMf1BV6Fnsr7N05IVHPnSubjcYBOv3eXWukGSCWPQEKIVfEPgs5hjVLY0GC7JyeodLOQ6ZfWgsgPlsczHnneAW(var18, var19)) {
            int var20 = -1555323580;
            if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var20)
               && var5.x == 0.0
               && var5.z == 0.0) {
               double var21 = var5.y;
               double var40 = Math.abs(var21);
               long var23 = 4590342559073353649L;
               if (var40 < 0.0788) {
                  return;
               }
            }

            double var41 = var2;
            long var25 = 4576918229304087675L;
            double var42 = var41 * 0.01 * var4;
            float var10002 = var3;
            int var27 = 1008981770;
            double var43 = var10002 * 0.01F;
            double var10003 = var2;
            long var28 = 4576918229304087675L;
            double var35 = var10003 * 0.01 * var4;
            double var33 = var43;
            double var31 = var42;
            Vec3d var30 = var5;
            Vec3d var6 = var30.multiply(var31, var33, var35);
            Vec3d var38 = var6;
            MioType0714 var37 = var1;
            var37.setVelocity(var38);
            if (var2 == 0 && var3 == 0) {
               MioType0714 var39 = var1;
               var39.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            }
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1363 var1) {
      MioType0042 var5 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$jxy2qCQog7Vzo3jZf7pN8luTl6r0p2cXRYs2SK4HatNd361EHH1uqUIiTdbK082cisIBnmKDWFegAs0kd1Y2zekjkVuDRqHK1;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6) {
         MioType0042 var7 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$tZWLVvOmG77QubcQSAgiJf0zkSSsUeK1NR0bn1N5nrJLpfygeRdJeUOj067WzNSIxptXM1s4gI9ZRY7D0vDRBdrL0pyV5rjTu;
         Integer var8 = (Integer)var7.getValue();
         int var2 = var8;
         MioType0042 var9 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$PTTOOjDW5yVB2CquRXiU5cBuqsqq5F61bOzXSXQPGaTyOmbhk7yE6to9zMFr8f05WuTdnejxQdA9JG3S44htNU1Lm4xXBUsxH;
         Integer var10 = (Integer)var9.getValue();
         int var3 = var10;
         MioType0042 var11 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$BNxS9NB0h3zhjTXXo3mq8PtFYoOpTT757WQBvog4YlbsYaPy8mkGiH3GUFglbRKIZm3X2uxZ1g9othqNQpyU63eTr7y5tXsvr;
         Boolean var12 = (Boolean)var11.getValue();
         int var4 = var12 ? -1 : 1;
         MioType1363 var13 = var1;
         float var10001 = var13.m$$pGZzznvH1gjv1fWYjqO83OlFPBbenMPyGGZz83CvmdMG86tXQgJ2A5xcR1sT8sBaVSxt8rtIEdcUerIUV4aNBeAnuZKV2IzT8();
         float var10002 = var2;
         int var14 = 1008981770;
         float var16 = (int)(var10001 * (var10002 * 0.01F) * var4);
         MioType1363 var15 = var1;
         var15.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var16);
         MioType1363 var17 = var1;
         var10001 = var17.m$$rtGyErV56CUPsov26RDyFkas1rYYmHbiCOdLqET4kOkoeAvqP8JYRRvDHunDo1LxfDs1re16qEBV8s5FFrSfXxuMuseZ7fcA0();
         var10002 = var3;
         int var18 = 1008981770;
         float var20 = (int)(var10001 * (var10002 * 0.01F));
         MioType1363 var19 = var1;
         var19.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var20);
         MioType1363 var21 = var1;
         var10001 = var21.m$$Y6Y9CG66bT1B63fmJemmHSplJJKaoh9Xlga4JM0qJOblprkVRKmZptoQITtHbavJQRzcqwESiPcTHRV0j4CU53uC3zxB54EzA();
         var10002 = var2;
         int var22 = 1008981770;
         float var24 = (int)(var10001 * (var10002 * 0.01F) * var4);
         MioType1363 var23 = var1;
         var23.m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var24);
      }
   }

   private boolean m$$tPGyk1Tzo5VjMf1BV6Fnsr7N05IVHPnSubjcYBOv3eXWukGSCWPQEKIVfEPgs5hjVLY0GC7JyeodLOQ6ZfWgsgPlsczHnneAW(float var1, int var2) {
      int var5 = (-1044895017 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
      VelocityModule var4 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk;
      if (var4.m$$yjCaNuBxIPNj7Yv8pUPcZHc7dqqK2ZrSVTQWEXqrFd6nVdHC0CVX9HHI7tUbRkV830969P39i2HNBH1L5icNQRdWdhMIPFyDm(var5)) {
         int var6 = ((-1756581374 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var2) & 0xFF);
         if (var1 > Float.intBitsToFloat(var6)) {
            int var9 = ((-348045389 + var2 >>> 15 | -348045389 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
            boolean var8 = false;
            VelocityModule var7 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk;
            var7.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var8, var9);
            return true;
         }
      }

      int var3 = (
            (((-219772301 ^ protectionSeed + var2) >>> 7 | (-219772301 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
               | (((-219772301 ^ protectionSeed + var2) >>> 7 | (-219772301 ^ protectionSeed + var2) << 25) ^ var2) << 29
         )
         ^ protectionSeed;
      double var10000 = var1;
      long var10 = 4599075939470750515L;
      if (var10000 <= 0.3) {
         var3 = (1754970187 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
      }

      int var12 = (96802015 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
      if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var12)) {
         MioType0042 var13 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$HFfYuVAygF7wQPFuRTvJe7DrJtxcSWcRvCWrkmQPWtYWdznEggXkcr153AZf4hKW615j12vzqNeR6uVoeOJA9C4YOlBbpJvpS;
         Boolean var14 = (Boolean)var13.getValue();
         if (var14) {
            long var16 = var3;
            MioType0431 var15 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
            return !var15.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var16);
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         5889461902108379997L,
         3734271628641172201L,
         3974713805720995260L,
         7499594581836763455L,
         -1062516910965307361L,
         -8435246879943802402L,
         7770492265698687178L,
         -7266185659028530874L,
         7879625767095483340L,
         3118671603124345256L,
         3011170604547111697L,
         -5855972043095721L,
         5681216307044548359L,
         5450081746917922083L,
         -8243250698708988415L,
         -6844511422235065453L,
         9041565105296791330L,
         1794714241677883380L,
         3636780228663300099L,
         1111890499821898010L,
         8360416841164302125L,
         -587881212301314335L,
         -7712991959058214252L,
         -2696840691560779147L,
         1170574890055563910L,
         4768437374468857703L,
         3728069625328039636L,
         -8941325733188042724L,
         -4124907254696629904L,
         -68956434087166116L,
         -8973116170104034413L,
         -2345975093020765178L,
         -3427640866740427877L,
         7173785634998577674L,
         582864419754220692L,
         4047696613353710038L,
         4751428792274022467L,
         3839949637453332451L,
         828827045465741222L,
         8908010896603005807L,
         -9168414531697913081L
      };
      c = var0;
      Integer[] var1 = new Integer[41];
      d = var1;
      long[] var2 = new long[]{
         5733739367065795490L,
         1521430387866821824L,
         2804096439634217919L,
         1328408024408178467L,
         4713110659613613689L,
         3636147527932828061L,
         -1934300690734363298L
      };
      e = var2;
      Long[] var3 = new Long[7];
      f = var3;
      Object[] var4 = new Object[]{
         "\u0011=!2\u0010C\u001a20}xC\u0014=#",
         int.class,
         float.class,
         "\u001d\u0001+$1D\u0013\bl,6_^\t!m\u001dh\u0007!`%\u0013\u001d?\t@z4l\u001f\u0000T/\u0016\u0013F#a\"!z\u0002Sr=mE\u0012\u0017m\u001f\u0011n>\u0002c\u000e\u001ad2Sp#\u001ad( b#9x\u0003\u0005Q\u000e\u0019|5\u0013lq\u0015b!\u0006n\b\u0012\u001cB\u0003m\u001fnr\u00044O%?MD12\u0004\u0014N$]@\u0004\u0019",
         long.class,
         "_c+\t!*Tl:FM)Zn8\ta",
         boolean.class,
         ";\u0001/I\u0018\u00015\bhA\u001f\u001ax\t%\u00007\u0006\u0013\u0013MB8#;\u0007d\u0016\u001c[>RST'! \\0m\u0010\">/cN5!7\u001d3\u0014H,3SPf&-9Vu\u001c'\u001a87br<\u0005#7Ki\u0002682jP\u0001 \u0007\nYi\t\u0016f!SUB,n\u001ejb$_\u001335\\;^e\u001dvS\u0006",
         "*15:K\u0000$8r2L\u001bi9?soZ=\u0012S\u0000\u0012=\u0010\u001bl1f#)a\">m(\b`Y\u000eZ:\u0004cu3m\\?ak0F\b~9_\u001fo+/7Y&r]\u000f:h&X\t\"\u0001/?\u0015%\u0005#L1J5t5Tev,r7z\u0014g\u0002\n!_\u0014lV-:S;T&\u0016\u001cM<g",
         "1k7e\r\u001c?bpm\n\u0007rc=,V\u0002:6!i\rA8_^1=@\u0018mn[&\u001a\u0004Wv]\u0003\u0000?},>Q\u0001%tqL.>\u0011<RY0\u0005\u0018?\u007fE\u0003'\u001eFPx2B.\\NCQ\u0016\u0014wt=+0\u000fitK*\u0007\u0004t/?6)(Vce\u000eC\u0016fu?\u0011JoKsM+",
         void.class,
         "\"*3N\u0019\u0019)%\"\u0001s\u001a=))J",
         double.class,
         "?'EL\u0011|1.\u0002D\u0016g|/O\u0005HD\u001c\u0018\u001f{Kr\u0017(RVK*`p\u0003J4i82?o.|a\u0007#f0c %\u0018o\u000bz+\u000f'B\u0011^\b2\u0000T\"}j*[RL{\u0016.Yp\u0019F&\u0016-\u00159x\u001d!\u000fQ>!\b\u00113d C\u001b\u001aRg1X\u001dz]F\tk?-\fh\u001c",
         "\u00059n@|a\u000e6\u007f\u000f\u001do\u0005={U",
         "1\u001d-\nu\u0000:\u0012<E\u0012\u0002/\u0019<\u000e)",
         "~`\u0000^vL~`\u0017\u0002zCd+\u0017\u001czVcZFD(",
         "v\u000e\u0006>Q8}\u0001\u0017q25h\u0007",
         "2\u0000a_?Q<\t&W8Jq\bk\u0016\u0019G\u000fR\u001d{\u0019D%\f\"b0G)1}]gi\t?\u0002\u00045l+\t7u2\u000f\u00157,c2p>\u0007\u0003@;xo\u0013\u0003\u0000\u000ew*2\u001aG\u000eL\u001e\u0010?V\u001bR\u001d\\\u000e\u0007gq\u0016+<w\u000f\f\n4\u001dpcR\u0019P\u0006T\u0007\b\t\u000fx\u0005\u000e\u000b)Q\u0005~&",
         "Qvp\u001fJ\n_\u007f7\u0017M\u0011\u0012~zV\u0012(jam\u0017i?[K*?u\u000f]+\n0sS_{\u001c+Q\u001d\u007f$\u001fKf\u001fyw\b\u0001N\tIF\u000b7E\u0003\u000e'\u001bBM\u0014P\"=\u0001ORM'\n>\u0016'N^i\u001aQ2u\":\u000bd\u0011pV\u000e\u0000Z\"k_, N\u0001\nw37L\rx+&EJ",
         "\u000b\u001cX\u001dK\u0003\u000b\u001cOAG\f\u0011WO_G\u0019\u0016&\u001b\u0007\u0010",
         "'?\u0001\u0007b;)6F\u000fe d7\u000bNr\u0017#\u0017[[Z;!4E:e\u0001-9@!s\u0003y\f\u001e+2'?*i\u0003]1\u0004\"f0f\u0000+lJ_Q<\u0012\u0013W\u0003x$\u001b\u0018N(>`\u000e\u0002d\u001bD\u0010>>}%B\u0019/\tc\f\\l\u001b8dZbm-\u0014Y.G\u0004\u001f\u0015\u001f\u0010r7 /_\u0006F",
         "4;NN\u0005i:2\tF\u0002rw3D\u0007\u0001O ,\u0019W\u000bt\b\n\u0006sZ`\u001c\r/\u0015\u000e5\u0011+\u0010r\u0003\u007f(\u000f&e\u001dk\u00158\u0017R=boj\fk\u001cp\t4\u0019D%578\fRT@>0\u0013t\u000bw\u0016m7K*C\b?\u0006\u0011\u0019O\t+\u001a\u0010\\D\u0016\u0019\ftU@;.%\u0015.D>5\u001a\u0013:",
         "(|iY\u000bV0{{[{\u0007'gIO\u001f\u001b,\u001b.\u0016\u0007\u001b,!xY\u0018WA",
         "l'\u0004\b`xf\u007f\u0015L\u0000|.i\u0004.jgB!\u0007+iGP\u0017M\u0005E L\u001e\t\u0012q{c\u000338Zu:>\nI8c\u007f\"K3A#9\"'3j$A7\u00076z{s\u001e2\u0005;$h\u001d\u001c\u0018D@}!\r\u0011\u007f[_;\u00044CgI9-\ri$b/:*\\hE\t\u000b.:!\\9/u9dc}\u0004\u000b;ka\u007fuJn(h%\u001f\u0017=\u007fiE",
         "\u0016W\u0015\b[/Q\u001d\u000fr\u00001P'\u0017\u000e\u001a\u000bK#\u0012\u0015\b+,TF\u000e\u001c:\u0016\u0002\t\u0011PW\u0015\u0010\u0017J\u0010)\u0017\u001f\u0015Ha",
         "i\t\u0010fZ\u007fs@\u0010'!hhJvjFklW\u0015=\u001fgn1F=KodR\u0011dGm\u0002",
         "t-;gr0r0\u007fbC\u000f\n8T\t\"6!#8\u0002~d0\u0000Z\u001c|\u0004\u0017'a#&es\u0000b*2e\u0017\u0000?8\n\u0006?\u001eUe<\u0004\u0007\rl3>9\f~od\r0\u0000'J\"\u000f'\u0017/X\u0004\u001b&\u0011\u00104\u0012\u00078\u000e\u007fg\"13r\u0003b\u0005\u0013\u001b yT\u0003\u00036\u0004\u0007ua\u0003-.\fEXxl3:k?{d<|\u0005as!3-?7<>\u007f@",
         "9\u001a,7X\u001f9O(23\u0006y\ri@Z&\u000fpvMP1\u001aZjt\u000e=\u0005\u001aKkw!l@V^P-\u000fNwO~\u00043dHH\u000e=,D+GC\u0007\u0005KBlC>\u000b\u001a.uU\u0002lLYW\u00023\u0018\u001bn\\c\u0013\u000fpTr\\=5xu~C\u0000\r\u001f^sS#1~@iw*\u001e]n\u000e\nS)\\\u007f4\\\u001c6\u0010\u0012",
         "\u001a\u0001e\u0014 (]\u0003(ER$\b\u0012B9o\u0013tZh$n\u001fBn{-b;\u0015[H\u0015n\u001cMlu\u0019\u001e\u001b~Nu\u0005\u001e'fd]\u0000<:\u001bSu9+/@o'\u00074\u001a\u001any!\b;K\u0002G\u0000\u0000\u000fJ^TB\n|H\u0000S\u001do\u001ftt`\u00102\nbS`0(\u0005\u007fYZ1;qNnx\u007fkqXCuE=>G\u000f\u0018C;~\u0019\u0003r\u001130D>",
         "\u00078j\u001bv!\u0007mn\u001e\u001d&\u0006\u007f\nOy:\u0000b(S\u001d7\u0006n$R|d\u0016n)\"\"3Zi4H\u007f`\rhT",
         ",2\u000f6\u0000a&j\u001er`en|\u0006\u00042r06\u0000\u000bYo .G%?Q )9{[G&\u001e&\u0001\nm$\u0015&:/O\u0010\"Np+~'<;\u0004P>>\u0000'$\":\u000bm\u000e :99\fN0*i\u001c\u000b\u000e7Pz>\u00113'\u000b]/*?\u0016><+\u00164&)f?\u0002=\u0015ZA0\fNKY}#h\u000f5[r!j~",
         "5n>\u0000\u0005T>lm^:Vt%r:uB;0R\u0010]\u000e\u0006kK\f\u0003y\u00067@\u0004AIgO6_{m\u0018Qh9GY:b_(}Mcd^=GP\u0017RE=bj\u0015JO<T~\u0000fu_ZQ\u0006M_ZuxgK\u007f\u000f]_\u001cNW\\h]\u0007fu\rbW#b|\"\\U5@Qb\u0003N91\u007f\u001c\u0001A;3\u000e[\nO%d4\rEPi\t2\u000b\u0005\u000eec`\u0003KSX",
         "\u0003\\Y\\\u0005\b\t\u0004H\u0018e\fA\u0012TGXR(`L\u001b!2SweCY;\u001dcDZZ\u000f$NlL.R-UZ@\u001dP4o\u0013b:\u000e=Sj{U+Tnmb%\"\bxHLX\u0015\rP\u0015J\u0004;\u0015x\u0016\u001b5-#}t\u0010\u00159\u0014cdd\u0001\u0015\u0013\u007fL_\u00060#poQ%8*\u007fQ!\\\u0014\f\u0006Y_^\u001b\u000e\u0004(\u001e\u000bX\u0007^BCX\u000f\u0006>",
         "1oU}z\u0012;7D9\u001a\u0016s!KXT\u000f\u00076\u001bcw\u000f\rKHdB\f\"@oCQ\u0015\u001b=\u001ckX\u001e\u0012UypJ\u001a%nEQ+\u001eecXdaI\u0002M|]h2`a``%>\u0018=\u0015O\u007f\"\u0000rXBZ> j\u001c|K\u0018aNB[H=6@abJ54S\u001cr@\u001ceWc\u0000#\u000e>5U~!\u0001<7$?tB5mNb'\u00154\r",
         "hKA4\f3'M\u001d<elz\u0002\u0015\u0013\u00056\u0004\u0014\u001e-_3\fo/\u000b#p3b'.+d\b\u0013\u0001o]@&`\u000f\u001d'2\u000bB\u00063ZQ)U\u0011\u001f<x+E\u0003#\u001fI\u000fk\u0013\u0010Xw\u0013D$\u00114P\u0012nFl\u001fK\u0011rA\t=P\u0010a\u001b?ZX4g30)57K4=^V\u0006A\u0006RY`i\u0013B8\u000bh'N\u007fkUu+CE=\u001ajg.@<Tc6D\u001do\u0003bV",
         "%Lk\u0004ldjJ7\f\u0005;7\u0005$\u0000N7]T\u001f\u0012D\u0006]Kj3{nct\r\tW\u001ep\u00169\u001b|\u001d!{/9[\u0002Bv\u00182|$UEk\u0004[2[bm)[\u000e*i\u0015#:\"FC\u000f\u0001[n \u0011d\\4\u0006 \u00184XE\u0018Qil&8?po\f8i\u0001wI\u0010#]\u0010je0b<ngT8Xj!x\u0018U^la&\u0014?\fd/{)",
         "4\u0006K\u001c\u0005\u0007l\u000b\u001f\u000fbSh\u001a*\u0018\u0006Ahf\u001dO\b\u0007a\f\u0019AZD\u0005",
         ";vy\u0013}\u001dhfy\u001e\r\u0019<gt\u0004a+h#/X\rL6qz\u0005n\u001bo}xc",
         "o\u0019T.\f`<\tT#|dh\bY9\u0010V<D\tfA\u00015\u0013S0\u001abbJ_2|1b\u001eW8\u001ff;\u0012U^Lfo\u001a_=\u001b?c\u001894\u0011lu\u0004Xg\u0001lxt",
         "6ZswVTo\u00180{/Tm\u0005,uFXT\u000b,eB>6\u000bw%\u0012Td\u00039x/",
         "8+4i-d<::?Kd(w\u001c\u001f+Ck9\u0013;qaUk\u0000n(S`\u001c;/wg>g2\u0013\u0007F^\u0004\u0015\t7M4\u0016eh(84<\u0016\u0014,Bxc\u0004?4n{c\u00030\f{@\u0010d.\u0001`:>5h5E\\%?61ZHf4\r'D5?\u000b\r\u000b]^\u0000\u001d\u000f\fEB0\u001dTp0y!73s8vgYh\">9f3:*pd[",
         "B0\f\u000e\u0007hBe\b\u000blq\u0002'M}\u000bm\u0014aTX%psWoQ\tip6hX!~^7PQ!RvMTP]/DDWS\u0005jWf\u000eH)$~;_t\rS^A\u000fW\u001cId3[h]X\u0013l\u000e{SVp;[q Vjy\u007fO<ZlsLm\u0001TO:\\]WKNT\u000e7\u0006yC{BVUiCv2",
         "Z\r3Cs!J\u00187\u001f\u0014<\u001aY\u0014@(#h\t\u0018#+\u000b\r>(\u0014l?l.i\"K\u001ah8k$S\u0005{L\u000b?q'[\b\u001d\"s\u0013J'\u001e\u0013d\u0018fOl*/\u001f|\u001e:\u0014~\u0005\t)34.\u0003\b\f\u0017KR\u0017l\b-$N\u0003K\u001b\u001d;icPE\u0014\nudH\u0004\u0015Fd\u0007d\u000b\u0016z+7\u0007\u001f1\u0010vdP\u001eQ",
         "bj`4^\u0004~gb\"\"^ckr<Nl3)(k\"\u0002>ko6\u0018Tqt#[",
         "67X\u00016~<oIEVztyxB\u0007.\u0013\u001a\u0017B<Ca\u001f\u0017G8z\u001a8L\u0019\u0016D 1k>\u0015v?5\u0018,2p1ik9nf\u001a\u0012C\u0018.e;\u000bs?3M )N%\u0017C$\u0015C\u0015(]\u0001\u000f[\u0017/`\u0015\u000eH$=C\u0018\u000fwD4#\u0013\b\u0014G+Tc'Y6k#\u0015'`|ob9mX\u0002mm;o)",
         "tCu\f>#6\faCF#,Ta9';0ni?!:!Vcs}v6H`\u0014~~9\u000e\u000eC!-%Tm\u0014x!'2",
         "T\u001bt;\u0005Z^Ce\u007fe^\u0016U\u007f:*Jw\u0003[{[pg!~!\u001b\u0001\u0004#I7+XS\u0002<<4j_9o'.|V=|\u000b9\u0007Y>f!\brD\u0000]v'j`#{\n%F\\5b\u007f!KT5~\u007f\u001fV\u0003G|\u000b/e\n\u00028\b+Aa\u0017U6\u0018~G\u0002h\u0014ZUQ0=F\\F[At8^IYC\u0005"
      };
      i = var4;
      String[] var5 = new String[48];
      var5[1] = "java/lang/Integer";
      var5[2] = "java/lang/Float";
      var5[4] = "java/lang/Long";
      var5[6] = "java/lang/Boolean";
      var5[10] = "java/lang/Void";
      var5[12] = "java/lang/Double";
      j = var5;
   }
}
