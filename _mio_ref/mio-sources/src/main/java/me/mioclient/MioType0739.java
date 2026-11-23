package me.mioclient;

import java.util.function.BiConsumer;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.thread.ThreadExecutor;

public final class MioType0739 implements MioContract1416 {
   private static final long m$$F1FB2FPvzvNIl5oRR32YNk1Ug0JoMnaizWuWdTRITI3IMZJKp29RNTCtG150Erpjg7lbhvcQUvCxtpgBSEUGNmzSDtuEbm7Tg = 750L;
   private final SpeedMineModule m$$fknTtXDAbC2lWpLbqrOiZlK3WjN20kkJara1TNpjRCnXesaORYZosKw5NOsXUasZV6gFMH2KXQ19lpF5rUnySIbHfJ0GgdJcj;
   private final MioType0557 m$$C4GKGR9w8GqoH1Qh4qKxNXv4Ugu71BcMnmmtdLytwUWh1pGSTzIRZYtUbF2nHZ71TZMKNOrs8wgRbmtkK9o1ahzyUb6ZOP5tt = new MioType0557();
   private boolean m$$q2p4HPOxbZkv9cxyNBREQMGSvDwJll0ej16hDhupK5dspkNsRVfHu0VpED1XNOmZt9eJ5hqcXnFvfQHMqCRJO4Q1Vt5wfCP7x;
   private BlockPos pos;
   private static int protectionSeed = 116797212;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0739(SpeedMineModule var1) {
      this.m$$fknTtXDAbC2lWpLbqrOiZlK3WjN20kkJara1TNpjRCnXesaORYZosKw5NOsXUasZV6gFMH2KXQ19lpF5rUnySIbHfJ0GgdJcj = var1;
   }

   public void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType1552.MioType1554 var1, int var2) {
      MioType1552.MioType1554 var5 = var1;
      if (var5.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof BlockUpdateS2CPacket var3) {
         BlockUpdateS2CPacket var6 = var3;
         BlockState var7 = var6.getState();
         if (((AbstractBlockState)var7).isAir()) {
            BlockUpdateS2CPacket var8 = var3;
            if (var8.getPos().equals(this.pos)) {
               MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
               Runnable var10 = this::reset;
               MinecraftClient var9 = var10000;
               ((ThreadExecutor)var9).executeSync(var10);
            }
         }
      }

      MioType1552.MioType1554 var11 = var1;
      if (var11.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ChunkDeltaUpdateS2CPacket var22
         )
       {
         BiConsumer<BlockPos, BlockState> lambdaLocal13 = (var1x, var2x) -> {
            if (var1x.equals(this.pos)) {
               BlockState var3x = var2x;
               if (((AbstractBlockState)var3x).isAir()) {
                  MinecraftClient var10000x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                  Runnable var5x = this::reset;
                  MinecraftClient var4 = var10000x;
                  ((ThreadExecutor)var4).executeSync(var5x);
               }
            }
         };
         ChunkDeltaUpdateS2CPacket var12 = var22;
         var12.visitUpdates(lambdaLocal13);
      }

      MioType1552.MioType1554 var14 = var1;
      if (var14.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof EntitySpawnS2CPacket var23) {
         BlockPos var26 = this.pos;
         if (var26 == null) {
            return;
         }

         Box var27 = new Box(var26);
         EntitySpawnS2CPacket var15 = var23;
         double var10003 = var15.getX();
         EntitySpawnS2CPacket var16 = var23;
         double var10004 = var16.getY();
         EntitySpawnS2CPacket var17 = var23;
         Vec3d var19 = new Vec3d(var10003, var10004, var17.getZ());
         Box var18 = var27;
         if (!var18.contains(var19)) {
            return;
         }

         MinecraftClient var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         Runnable var21 = this::reset;
         MinecraftClient var20 = var28;
         ((ThreadExecutor)var20).execute(var21);
      }
   }

   public void m$$eDgIC6VzLD3pbtwmWhrlSzVVSIVt5X0Yk24qUYHRfi6XKqPWOITgX1bzmVIhMsNB6UaTPCQDoVO4c8ydVMNiKxjDjg0wrcCqh(BlockPos var1, int var2) {
      if (!this.m$$q2p4HPOxbZkv9cxyNBREQMGSvDwJll0ej16hDhupK5dspkNsRVfHu0VpED1XNOmZt9eJ5hqcXnFvfQHMqCRJO4Q1Vt5wfCP7x) {
         this.m$$q2p4HPOxbZkv9cxyNBREQMGSvDwJll0ej16hDhupK5dspkNsRVfHu0VpED1XNOmZt9eJ5hqcXnFvfQHMqCRJO4Q1Vt5wfCP7x = true;
         this.pos = var1;
         int var4 = (-314810942 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
         MioType0557 var3 = this.m$$C4GKGR9w8GqoH1Qh4qKxNXv4Ugu71BcMnmmtdLytwUWh1pGSTzIRZYtUbF2nHZ71TZMKNOrs8wgRbmtkK9o1ahzyUb6ZOP5tt;
         var3.reset(var4);
      }
   }

   public void m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(int var1) {
      if (this.m$$q2p4HPOxbZkv9cxyNBREQMGSvDwJll0ej16hDhupK5dspkNsRVfHu0VpED1XNOmZt9eJ5hqcXnFvfQHMqCRJO4Q1Vt5wfCP7x && this.pos != null) {
         label23: {
            BlockPos var2 = this.pos;
            if (MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var2)) {
               BlockPos var3 = this.pos;
               if (!MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var3)) {
                  break label23;
               }
            }

            MioType0739 var4 = this;
            var4.reset();
         }

         if (this.pos != null) {
            int var6 = (-1245683557 ^ var1 >>> 4) - -467188852 ^ protectionSeed & var1;
            SpeedMineModule var5 = this.m$$fknTtXDAbC2lWpLbqrOiZlK3WjN20kkJara1TNpjRCnXesaORYZosKw5NOsXUasZV6gFMH2KXQ19lpF5rUnySIbHfJ0GgdJcj;
            if (!this.pos.equals(var5.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var6))) {
               MioType0739 var7 = this;
               var7.reset();
            }
         }
      }
   }

   public boolean m$$3P5DRhyVCk8mPYCjJzx0jzY1jeZElDbHwwZNVjNyjuGbcRsGHUkHR7iVCEOTFiCaNnRYSWGUc13wLvnEdfta93HySnBnni4rj(int var1) {
      if (this.m$$q2p4HPOxbZkv9cxyNBREQMGSvDwJll0ej16hDhupK5dspkNsRVfHu0VpED1XNOmZt9eJ5hqcXnFvfQHMqCRJO4Q1Vt5wfCP7x && this.pos != null) {
         MioType0431 var10000 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
         int var4 = (-1179628152 ^ var1 << 3) + 456239 ^ var1;
         int var6 = Integer.reverse(var4) - protectionSeed;
         MioType0431 var5 = var10000;
         float var29 = var5.m$$E9TUCQq6PRMURnhIbGGMqnDJ12F31MvFKyNNnsh7LNSQJpNvr7NgIPVN4eX3hPIXESqmhpunXkdTlVmObTLGt3EVlDkbvZyZC(var6);
         int var7 = 48689765 - (-116797213 | var1) ^ var1 >>> 1;
         float var30 = var29 * Float.intBitsToFloat(var7);
         int var8 = (1112080896 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
         double var9 = var30 / Float.intBitsToFloat(var8);
         double var31 = Math.ceil(var9);
         long var11 = 4632233691727265792L;
         long var2 = (long)(var31 * 50.0);
         long var15 = 750L;
         long var13 = var2;
         var2 = Math.max(var13, var15);
         float var32 = (float)var2;
         int var18 = ((-1325072057 + var1 >>> 5 | -1325072057 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
         MioType0431 var17 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
         var2 = (long)(var32 / var17.m$$EmfLpAxBcPKnQnQj7JTPSvbdBKW7hl3wZMjub63mqdpeUJEcXQNHJxylhqcY2dBRAjDsmawayOcXmowOAjBi8VJwjp6uYh94r(var18));
         float var33 = (float)var2;
         MioType0042 var19 = this.m$$fknTtXDAbC2lWpLbqrOiZlK3WjN20kkJara1TNpjRCnXesaORYZosKw5NOsXUasZV6gFMH2KXQ19lpF5rUnySIbHfJ0GgdJcj.m$$6KknVN1JdC4ybRW6DV2nWTPlxcz5iI4yZlev4wPY2pUYOFioLiPWvBe2dfYCCrmQca8ChR2jKP0SzoiEEVlrhCFPiK3e2GGG4;
         Float var20 = (Float)var19.getValue();
         var2 = (long)(var33 + var20);
         MioType0557 var34 = this.m$$C4GKGR9w8GqoH1Qh4qKxNXv4Ugu71BcMnmmtdLytwUWh1pGSTzIRZYtUbF2nHZ71TZMKNOrs8wgRbmtkK9o1ahzyUb6ZOP5tt;
         int var21 = ((-1372247341 + (protectionSeed - var1) >>> 6 | -1372247341 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
         int var25 = Integer.reverseBytes(var21) ^ protectionSeed;
         long var23 = var2;
         MioType0557 var22 = var34;
         return var22.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var23, var25);
      } else {
         return false;
      }
   }

   public void reset() {
      this.m$$q2p4HPOxbZkv9cxyNBREQMGSvDwJll0ej16hDhupK5dspkNsRVfHu0VpED1XNOmZt9eJ5hqcXnFvfQHMqCRJO4Q1Vt5wfCP7x = false;
      this.pos = null;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         138995285577940591L,
         8484155699004044542L,
         734018968480333740L,
         844139827242765627L,
         6567410482146900272L,
         -3510466141041716889L,
         6616611340900554566L,
         -6314823240046361581L,
         8996862121266434296L,
         189445647892920520L,
         -1098855073071517408L,
         8947235207401265605L,
         1009632242700859600L,
         -5266113627964953465L,
         -8183339836190019260L,
         -7490733467663479118L,
         8334155822024817287L,
         -2571037990932146333L,
         -8082339828013086214L,
         5004860303201448770L,
         3358597444451901345L
      };
      c = var0;
      Integer[] var1 = new Integer[21];
      d = var1;
      long[] var2 = new long[]{5500080151936007477L, 6942242137985075526L, 2260711735862604306L, 2702727203572254830L};
      e = var2;
      Long[] var3 = new Long[4];
      f = var3;
      Object[] var4 = new Object[]{
         "\u001f2\\{\u00035\u001f2K'\u000f:\u0005yK9\u000f/\u0002\b\u001acVl",
         boolean.class,
         "\u0013Wx~8[\u0013Wo\"4T\t\u001co<4A\u000em?ae",
         "\u001b.Y\u0014%R\u0010!H[YK\u001f!N\u0017g[",
         void.class,
         "2y\f\f%\u0005<pK\u0004\"\u001eqq\u0006E\t)(YG\r\u0007\\\u0010qgR -0xs\u0007\u0002Ri[F\n5;-+U\u0015y\u0004=oJ7\u0005/\u0011zD&\u000e%\u001d+W\u000b\u000e%\u0007XE\u000b-9,}v&\r=\u001akKY\u0001#\u000e~I \u0006]m{J7z3+Lh\r+\fkI\u0015,\u0000\u000f\u000b%g,\r",
         long.class,
         int.class,
         ")p\ff\u0005<\"\u007f\u001d)m<,p\u000e",
         float.class,
         " ;3\u0010N\".2t\u0018I9c39Ya%\b)Q\u001bn\u0000 =xOJx%hO\rq\u0002;f,4F\u0001%\u0015\u007f\u0017c\u0002,'/M\u001e\u000f(iL?p\u000e\"liEq9#\r~+j&8\rW0T\u0015#\bv\tW\u0003\u001c0E0_5}\u001bO\f\u0014\u000fu$v;r|\b\t)\u0005m}~'j\nP",
         "S.'W\\!X!6\u0018?,M'",
         ";w\r%A90x\u001cj&;%s\u001c!\u001d",
         double.class,
         "(\u0015\u0000' \u0007#\u001a\u0011hJ\u00047\u0016\u001a#",
         "94>:]b7=y2Zyz<4s~U\u0019\u0016B\u0013`@5\u0018t\u0000\u0000z\"\u0005e\rn~`\u0000u\u0000\f\\\u00006Z \u007fx6!gfl{7\"g\u000e\u0006N<cV\u0011BL2)W\u0016Gk\u0015&&avO\r\u0018d%\u00075 \u001bI>UD\u001f\u0004E\u0013vB\u0010\bQ9ag\u001e5g\u0002\u0002N\u0010c\"'z",
         "L\u001a\u0019nm\u0003B\u0013^fj\u0018\u000f\u0012\u0013'4;o%CY7\rd\u0015\u000et7U\u0013M_hH\u0016K\u000fcMR\u0003\u0012:\u007fDL\u001cS\u0018DMw\u0005X2{`m!{\u000f\\v^\u0002\u0019\u0017\u0007p0\u0004e\u0013\u0005Re9U+q7E\u0007n\u001cSsB^{,oF\\<h'\u000eEM'nG\u0001du\u0014L\u0010PJ`",
         "[`zH/^Pok\u0007NP[do]",
         "w2ce7Rw2t9;]myt';Hj\b%}h\r",
         "\u000bUe_PY\u000bUr\u0003\\V\u0011\u001er\u001d\\C\u0016o#B\u000e\b",
         ",2sg\u0018t,2d;\u0014{6yd%\u0014n1\b5zM",
         "6&~\u0005\u0004\u00016&iY\b\u000e,miG\b\u001b+\u001c8\u001fZ",
         "{-\u0012I\f%{-\u0005\u0015\u0000*af\u0005\u000b\u0000?f\u0017TQR{",
         "\u0000:!\u001f\u001a4\u001e2;PR4\u00048#\u0017[/D\u0019>=[/\u0019.:\u001bF",
         "<w\u0010\u0007w#<w\u0007[{,&<\u0007E{9!MV\u001f*~",
         "o\u0002\tt\"Va\u000bN|%M,\n\u0003=8VU\u0006P|(\u00013\u000fQN\u001d\u000el7sm>x@WC`<u:\u0015To'\\k/\u0016i\"\nN%p{\u0002W3^A*zsk\u0014wX\u001cUQ\u001e}j;kl\u0005j~&X[V\u0014!\u0013\u000e4)a(\u0013\b[\u0016rU1Kj*Rm>m6\u0005\u0015\u007fs",
         "v\u007fVfz\fv\u007fA:v\u0003l4A$v\u0016kE\u0010}.S",
         "dR}Ktkj[:Csp'Zw\u0002voN\u0004bSWk;XaUThm~=JsbDX\u001esUP1[\u0018n%B~V\u0002mqG1G\u001b\u0010Vhs~\u0019e_oDq \u001fIu|D\u001d@[mo\u0001:LJ^?A>Pjjq^\u0012KljSF=nNJk\u0003\"_nS[_2uZ",
         "rGRUEr|N\u0015]Bi1OX\u001c|{YC\u0015q\u0014vqf1\u000bGd(H\u001eAGQwo>Ncm[x\u0010SH.Mv2r[nw\u0012%ayDMr\u0004mFuzdK\\@HgL\u001bYGqQa\u001d@`PfT\u0006a|x)\u0012\u0016J\u0014\u007fSw4OZ/{\u0016\u0018[aV,hLaO",
         "Eq,x6vKxkp1m\u0006y&1\n-\u001d[tG\u001eKnbFw%/JNKR(@\\PRt4]\u001buoo\rw\u001f|6T>,KffW5M\u007fD4~/\u007fE\"nv=u\u001c&z$\u0007@d%v\\\u001bt\u001aSI@hAzR3q'qQ^EXjmGuF$\u0010@]XlR\u000f",
         "\u0005\u0006&B~<\u001c\u0000\"\u0016\u0011=\u0003\u0000x\u001c}\u000fWE#C X\u0002\u0018i\u0006paT\u0011u\u001d\u0011",
         "~,$.h<ayynT 0i)\f\u001a\u0019p)\u000fm;\u001aU%\u000fgd\u0007Y\u001c\u001b\n\u0016\f{ &.04s\fv\u001f+\u001d$5\u0018\t3\u0006{\u001fz'm?f{\f<\u000e:_.=+2\u007fx\u001a8(m'N\u0014~7m4V=\r\u001d\u0016~|>\t-\u0014\u000eA=\u000b\n\u000b\u0006,~\u001em?8&\b\u000fV8!m8'on(q#F$9&g+)n/7\u001c",
         "\bVj)uI\u000eO<\u0017)\u001c\u0014S7{\u001bKV\ti*L\u0003\u0005P+y#I\u0013AP",
         "\u0012T\u001e7$+RO\u001a:IpIY2k5jsB6n.xS%Dty`MGIv/h/\u001b\u0006e9|O\u001a\u0012j(\u0011",
         "aOT,.}~\u001a\tl\u0012a/\nO/s`oaW9PzFjr)vtolr:KCQ\u0016\u000b\u0004XFzt|>~Z{gQd,XOmQ*iD~xz\u001a\\5YBh\u0011^_9x}\npv[Em7_9{Frh@c\u007fdXm^_}bx\u0005RNE[w\u0004xkaL_T~`r[Wm(in@6&\u007fgxHYliv\u0003",
         "\u0016~\nWqL\rn\u000fV\u001e\u000e\u0019\u007f\u001aM\u001eN\u000b`IW'\u0019\n}\u00151",
         "kO=U\u0004@o\u001aa\u0011hr\u0013\u000eV~\tK8\u0015:uU\u0019)6XkWy\u000e\u0011cT\r\u0018j6`]\u0019\u0018\u000e6=O!{&(W\u0012\u0017y\u001e;nD\u0015D\u0015Hm\u0013&M\u0019\u0011HU$Z\u000e\u0019Zs0[\b&6e,E\u0017IeU\u001aNk5`r8f9OVt(K\u001d1w\u0016(P7:G/TAkMb\u0016\u0003Q<\b\u0007\u0013\u0016\u0010&\u0014e\u001e\u0014F.v",
         "\u001efX\niOLy\u0006T\u0010\u0011HgfXqH\u001ar_\u000fa\u001f_\u0017Z\u0005,OD.\r\u0015{\n!+\u0007X+\u0011\u0018|\u0017\u000fnt",
         "Qk\u0019\u001c@\u0014J/U]q\u0000\u001d=$\u0018/^Xq\u0005]HX^v\r\u0002>$Kr(\u0010#\u0001mS\u000b,/\u0006i{\u000b>@\u001dC`\b0+\\\to+\u001fA_XU\u0003\"(\u000e\t,S\u000f6!hR\u0000$\r<XK#\u001e@=z)\b'\u000b\"Rr\u0015\n\u0017(i{\"Z\t+Ct3\u0004\u0010\\C@%`\u0010\u0004\\v\t\u0005\u000e\u0005Czi",
         "\u001dpK\u0004j.O\"L\u0005\u0011d@cB\u0010js-!QZ`|O,S\fh\u001e\u0011c\u001f\u001bs|\u001caI\u0013\u0011",
         "9\n\u00138>whS\u000et\u0001i>K\u0018z\u0001/-\u0000\u0004dc\"/V\f\u0006;l7\u000e\u0013?lm*Ru",
         "lR\u001b|X\u0006>ME\"!V>BA\u0012\u0010\u0007b\u001a\u001c|D\u0007.Q%#\u001b\fj\u001aKw\u001b@!#",
         ";mXH\u001b,<3\u001f]`*l(@A\f\u0018=l\u0018\u001eXO;2DG\u0006$m2]K`u~0\u001e@Y\"\u007f-B&",
         "f\nDh\u0003@7SY$<A \u001cK\u0016G\u001fQmC\u0018uVGO_4\famO~\u0006Fosn^2XC=}`\u000fFak\u000e\u0013i}AQW@\u0011\u0007\u007fTm_2\u0003uhMB$s\\1\u0000flCmpKX\u0016wk0kZ)r\\bZG4rfHsn\n^j=Lzf_V]j\u0012V\u0000E0\u000bGoWUgN\"jB\u0014}R@g@Bu0P;__b_\u001a-N$",
         ";6Xq7\u0016/s\u00186\t\u0012<3>!m\u0000<O\u000bt0F8=\u0012&h\rQ",
         "\u0004U\u0000ps\u0000\u001e\u000e\u00189KY\t\u0019\nf'k]\\S>w<U_[8rR\u0001_\u0017sK",
         "2d+\u001c5r`6,\u001dN8ow\"\b5/Hx3\u001f5B>w\u007f\u0003, 3u)\u000bN~|9>\u0010,s~o6r",
         "\u0012Q\u0007&el\u0004\u0016D=\u001bo\u0012\u0016\u001e#w]FRFz\u001bdFR\u0000<~`O\f\u0019Dig\u001c\u0011\u0010+#q\rj",
         "%XN=)y3FN2I&&XB;%\u0014p\u001c\u001cfpC$\u001eCf),!\u001c\u0012dIy4@\u001c:p.5]@\\",
         "g\u0016J.f6'\rN#\u000bb>\u0000EoUe>\u001aA\u00135r5\u0017As4f:\u0006,",
         "\u000fL`\u000e\n2\r\u0019#\u0002w%\u001c\u0005\u0012M+\u001d{p&B/\u001aut\u0005\u001a\u0017\u0001Zf\u00109\u000e&|kfF9{\tl!241vo9\u0007\u0017\u007fto\u0004%58vW%C1/qq\u0001:K-`\u0012?$6\u0010}r&\u0019\u00178MO\u000f\u001f\u001b\u001cTw:;\u001d\u001ctf#G:\u001eTe<\u0016\t\u0012A{\u0014|K>\u0000X=\u001eF<VP_@\tpAK=M\u000b&I)",
         "(\u0002\u001cbY%/\\[w\"+bV\u000fq^+\u0012\u0001\u0002hC yW\u0002qOF(D\u00002D\u007f\u007fE\u001dn\"",
         "\u0011XMC~Z\b^I\u0017\u0011[\u0017^\u0013\u001d}iC\u001bHB!>\u001aGID(\u0006\u001c^\u001fz",
         "\u0014\u001f-\u0000P`\u000eD5Ih9\u0019S'\u0016\u0004\u000bM\u0016~NU\\E\u0015vHQ2\u0011\u0015:\u0003h",
         "&Y\u0002\u0002(O)X\t\u0019\u0015RiHZ&$h(\u0006\u0006\u001dSw\n'[<QK+\\Y'qwy $A_\t:\r\u001a\r$y\u00068X,M\t)\u0016:BOy\u007f\u001d1?Sv\u000b\u0015)\u001d^\u0007;*\u001f:u{\u0002\u0015\u0019\u001cOZ5<Y%t\b!>,=zI78\u0013\u0019P\b<\u0001)\u0003Lm+$!|)Iu\u0015\u0001\u001e$K#\u001dc\u0010qF8\u0005ZFxZ#d",
         "u\u001bq3T\u001ewN2?)\tfR\u0003$G(27>\u000bB4\t\u0018\u0017'p\u000eu<\u0012\u0019r\u0012 \u0012\u0004\u0002vS*\u001au>{)(\u0003$\u007f\u0012\t3\u00126,t.\u0007\u0015\u001e\u0018o,\b\u000e?%I\u0015!/t-c6\u0003\u001c\u0002:L\u00055\u0017?\u0006B</\u00191\u0006`\u000e\u0000\u001f~\u001fk\u0013(\u0006p<x\f{B4A\u0015\u0012z\u000f,#\u0018\u0010,\u0007N\u007fW\u0003:\u0013.~C\f+~",
         "=\u0018XHLI3]\u0012\u0019'G3FE>F_/|M8@^>DGt\u001bBh\u001bOMLR?^*E\u001d\u0012m\u0019D\u0011\u001d^& ",
         "T\u0003~D43NXf\r\fjYOtR`X\r\n-\n2\u000f\u0005\t%\f5aQ\tiG\f"
      };
      g = var4;
      String[] var5 = new String[58];
      var5[1] = "java/lang/Boolean";
      var5[4] = "java/lang/Void";
      var5[6] = "java/lang/Long";
      var5[7] = "java/lang/Integer";
      var5[9] = "java/lang/Float";
      var5[13] = "java/lang/Double";
      h = var5;
   }
}
