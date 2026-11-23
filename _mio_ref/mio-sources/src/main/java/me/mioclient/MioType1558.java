package me.mioclient;

import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.world.CollisionView;

public final class MioType1558 implements MioContract1416 {
   private static AntiCheatModule m$$KpYwcILthKGbMEEaKkUy0wAVHUsloFSh3Rs5MoDhhcH0bGDnUzIS38QTvOMJw80Ki8ZNYFvIH5mNFJvAtoz35iaozbaIFLJVx;
   private static FlightModule m$$nTkFi5P6cx9VnNCLYj7vgML31GQ9LRyi9mSxPXSKU8ev7eJVm4cndZWiTENbuaGAPGKufeDSgUtKo5ry0Nqg540rV4FiImuGe;
   private static CriticalsModule m$$owtmtHEkDMftbXB54W7UHk0c0bXnAICg8Lcm7eo9eOU9MEIAzpmUxlmolzXwjIVWsHDCwp35lv050VUhZ1Yvc9YfCkvkNMjCk;
   private final AuraModule m$$XG4As1FLdfytIkErCA1Xl4ZgPr2NuRjrkNKMTq0LHOxjpe3IJZjMrRyrUB7MjAWeFettTOm9CTRfP2jSd6ktRHWlX0xoSnpra;
   private static int protectionSeed = -1538293189;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType1558(AuraModule var1) {
      this.m$$XG4As1FLdfytIkErCA1Xl4ZgPr2NuRjrkNKMTq0LHOxjpe3IJZjMrRyrUB7MjAWeFettTOm9CTRfP2jSd6ktRHWlX0xoSnpra = var1;
   }

   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Entity var1, float var2) {
      if (var1 instanceof EndCrystalEntity) {
         return true;
      }

      int var6 = 2117547157;
      Entity var5 = var1;
      MioType1558 var4 = this;
      if (var4.m$$0WNZtZ3aEj9w3922hkLzjpTNVo3EHGHprgsNsiyMLciMZpkuZn8h0s4hDl2QaUtTF4AkOcdpF2ZSXEXPIX9FIKO86gqxmogId(var5, var6)) {
         return false;
      }

      if (!(var1 instanceof PlayerEntity) && var1 instanceof LivingEntity var3) {
         AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
         int var8 = -780296236;
         AntiCheatModule var7 = var10000;
         if (!var7.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var8)) {
            LivingEntity var9 = var3;
            double var18 = MioType0869.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var9);
            long var10 = 4607182418800017408L;
            if (var18 <= 1.0) {
               LivingEntity var12 = var3;
               float var19 = var12.getMaxHealth();
               int var13 = 1082130432;
               if (var19 <= 4.0F) {
                  double var20 = var2;
                  long var14 = 4596373779694328218L;
                  return var20 >= 0.2;
               }
            }
         }
      }

      int var17 = 906408957;
      AuraModule var16 = this.m$$XG4As1FLdfytIkErCA1Xl4ZgPr2NuRjrkNKMTq0LHOxjpe3IJZjMrRyrUB7MjAWeFettTOm9CTRfP2jSd6ktRHWlX0xoSnpra;
      return var2 >= var16.m$$A9XUfDDSYRKKtNAygsBk7Y629zyY07k0o5x81n9tyAxc9ioOgYULeywIphQ9O4qxn2O55fggUlHkWwNdVfdS4wNAkclPr4Ne1(var17);
   }

   private boolean m$$0WNZtZ3aEj9w3922hkLzjpTNVo3EHGHprgsNsiyMLciMZpkuZn8h0s4hDl2QaUtTF4AkOcdpF2ZSXEXPIX9FIKO86gqxmogId(Entity var1, int var2) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      FlightModule var4 = (FlightModule)NativeBridge.module(FlightModule.class);
      if (!var4.isToggled()) {
         ClientPlayerEntity var5 = var3;
         if (!((PlayerEntity)var5).getAbilities().flying) {
            ClientPlayerEntity var6 = var3;
            if (!((LivingEntity)var6).isGliding()) {
               ClientPlayerEntity var7 = var3;
               if (!((PlayerEntity)var7).isClimbing()) {
                  ClientPlayerEntity var8 = var3;
                  if (!MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((PlayerEntity)var8)) {
                     CriticalsModule var9 = (CriticalsModule)NativeBridge.module(CriticalsModule.class);
                     if (var9.isToggled()) {
                        CriticalsModule var10000 = (CriticalsModule)NativeBridge.module(CriticalsModule.class);
                        int var10 = (-1173106112 ^ var2 << 3) + 10768258 ^ var2;
                        int var12 = Integer.reverse(var10) - protectionSeed;
                        CriticalsModule var11 = var10000;
                        if (var11.m$$tn3qOUlrze9I3dIhS9u0kEUKL4AARWSwIgvd7I5nJPj8mHtDkL95ygNaabAKESjADPYQELC3zzqiSAO2deulWxG2GQ63v3NsE(var12)
                           == CriticalsModule.MioEnum0890.GRIM) {
                           return false;
                        }
                     }

                     RegistryEntry var14 = StatusEffects.LEVITATION;
                     ClientPlayerEntity var13 = var3;
                     if (((LivingEntity)var13).hasStatusEffect(var14)) {
                        return false;
                     }

                     if (var1 instanceof LivingEntity) {
                        int var16 = -270636293 - (1538293188 | var2) ^ var2 >>> 1;
                        MioType1558 var15 = this;
                        if (var15.m$$DLvgRyZEOBpenOCZF42ZEwArvmQ1IcEXNtMwfzgmUhCWpo2yuiE2LPQf5kI6hgy1IVT3g5TgrLxnDHyyTFhFr8Wg5RNC4yS1E(var16)) {
                           return true;
                        }
                     }

                     return false;
                  }
               }

               return false;
            }
         }
      }

      return false;
   }

   private boolean m$$DLvgRyZEOBpenOCZF42ZEwArvmQ1IcEXNtMwfzgmUhCWpo2yuiE2LPQf5kI6hgy1IVT3g5TgrLxnDHyyTFhFr8Wg5RNC4yS1E(int var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      boolean var2 = ((Entity)var4).isOnGround();
      int var6 = (-1192330405 + (~var1 & protectionSeed) ^ var1 >>> 3) - -1858205460;
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((PlayerEntity)var5, var6)) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((Entity)var7).hasVehicle()) {
            boolean var10000;
            label21: {
               MioType0042 var8 = ((AntiCheatModule)NativeBridge.module(AntiCheatModule.class)).m$$J45aiz3r6mnO6q2WLzGCm7Mm7X3YZSmUWJa4eN3igPnEiJd8xm9Xz8IS0qbzL75rLEdid1lboJPyvXV7tzfj7WiSGUB8BIx10;
               if (var8.getValue() == MioEnum1289.MOTION) {
                  MioType0042 var9 = ((AntiCheatModule)NativeBridge.module(AntiCheatModule.class)).m$$I7PDZHF6N3rQPhprVguMHeBcAHBq5pclAtz5l1vF7tR6SKlDwDCd16Z1o5FHX3lb2ZGyVJcjQ802TB2qkh7iuUBL5tBhZpmCs;
                  Boolean var10 = (Boolean)var9.getValue();
                  if (var10) {
                     var10000 = true;
                     break label21;
                  }
               }

               var10000 = false;
            }

            boolean var3 = var10000;
            if (var3) {
               int var13 = ((-1861919205 + var1 >>> 5 | -1861919205 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
               boolean var12 = var2;
               MioType1558 var11 = this;
               return var11.m$$cu58nUKM9VceGQB7nT6dSEOjV66ky9rBp3zsl8fIqose9C6Cjd9CGefjvyWLeZIjSWTGv91uX9C9kv51Q3C1tU1WAkPuDt8oB(var12, var13);
            }

            int var16 = ((-817110906 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var1) & 0xFF);
            boolean var15 = var2;
            MioType1558 var14 = this;
            return var14.m$$6D2cpufuyZd8bq3MdYyEeEUPfz5UkdGF1EEKNltk96gQaoz9FoZ8oKHdn0HKp2dPssoEtxkhJf9qDbBfrB3TJpYw0aJaRlY3f(var15, var16);
         }
      }

      return false;
   }

   private boolean m$$6D2cpufuyZd8bq3MdYyEeEUPfz5UkdGF1EEKNltk96gQaoz9FoZ8oKHdn0HKp2dPssoEtxkhJf9qDbBfrB3TJpYw0aJaRlY3f(boolean var1, int var2) {
      int var3 = (-408136042 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
      if (MioType0342.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var3) <= 0.0F && !var1) {
         return true;
      }

      if (var1) {
         int var5 = ((234112001 + var2 >>> 5 | 234112001 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
         MioType1463 var4 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
         if (var4.m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO(var5) <= 1) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$cu58nUKM9VceGQB7nT6dSEOjV66ky9rBp3zsl8fIqose9C6Cjd9CGefjvyWLeZIjSWTGv91uX9C9kv51Q3C1tU1WAkPuDt8oB(boolean var1, int var2) {
      int var6 = ((39322366 + var2 >>> 15 | 39322366 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
      MioType1463 var5 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
      double var10000 = var5.m$$sUygfxU6heD0hWtTqy4RcvAegrQUK8jrSydYpb8ZMxhfYYV4Ng9VHnSc6awhojk8nAd9DZS56NK47pe7rsbUoSwa1BAqt4Hgl(var6);
      int var8 = ((-1095789130 + var2 >>> 5 | -1095789130 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
      MioType1463 var7 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
      float var3 = (float)(var10000 - var7.m$$mwU6BiACYTLg1dBFLb344sY8YTRI2hXK5OykRvc4FGYsVIYm5woucRVknUFPodZenX2PsVmgzkZf7x6hIJRbcnwTzEmJ8qx2q(var8));
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var4 = ((Entity)var9).getBoundingBox();
      if (var3 > 0.0F) {
         double var11 = var4.maxY;
         Box var10 = var4;
         Box var38 = var10.withMinY(var11);
         double var10002 = var3;
         double var18 = 0.0;
         double var16 = var10002;
         double var14 = 0.0;
         Box var13 = var38;
         var4 = var13.contract(var14, var16, var18);
      } else {
         double var21 = var4.minY;
         Box var20 = var4;
         Box var39 = var20.withMaxY(var21);
         double var40 = var3;
         double var28 = 0.0;
         double var26 = var40;
         double var24 = 0.0;
         Box var23 = var39;
         var4 = var23.contract(var24, var26, var28);
      }

      Box var32 = var4;
      ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ClientWorld var30 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      if (!((CollisionView)var30).isBlockSpaceEmpty((Entity)var31, var32) && var3 < 0.0F) {
         return true;
      }

      Box var35 = var4;
      ClientPlayerEntity var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ClientWorld var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      if (!((CollisionView)var33).isBlockSpaceEmpty((Entity)var34, var35) && var3 > 0.0F) {
         return false;
      }

      int var36 = (-414053800 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0;
      return MioType0342.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(var36) <= 0.0F && !var1;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -1304346451518000805L,
         -3644035098597824096L,
         2400380990132741422L,
         -3625403971741999321L,
         4988357656964686809L,
         -3750037345363003780L,
         -4318443755957530285L,
         1284399557209653093L,
         7967147164282268408L,
         1808902614629592851L,
         -1995125931672768399L,
         3648604570726061259L,
         -7147146705148407898L,
         -2837237233430455734L,
         -4207726265116887109L,
         4946790251769934086L,
         3830880698065450372L,
         -596824675810471965L,
         2405961575918382440L,
         -401179055662295980L,
         -7846753292579337457L,
         -3686398582832870240L,
         7851707928766962791L,
         -4690286292753283168L,
         1055043983269259735L,
         2490353654355160501L,
         -2547675556036651344L,
         6461992609520862643L,
         6187684423829772818L,
         -2844671112041477151L,
         4939314048137903596L,
         -2946413657974213241L,
         -6061775238922910879L,
         -999946717895175814L,
         8032860171877188609L,
         1585932317603939760L,
         7720722743847260120L,
         4495113387608380195L,
         -8416791163194760129L
      };
      c = var0;
      Integer[] var1 = new Integer[39];
      d = var1;
      long[] var2 = new long[]{
         3654019267888525666L,
         1899821868446607394L,
         7060909769484545966L,
         1197308643714514673L,
         3224914552279526555L,
         3172906489852850969L,
         828958001293366943L
      };
      e = var2;
      Long[] var3 = new Long[7];
      f = var3;
      Object[] var4 = new Object[]{
         "nA^1~j`H\u00199yq-ITxA=EH;7\u007f|4\u0014F.}_FIE\u001e~53Q\u00071PJg~\u00041nMLS\u001e\u0019eSdm5iBoGUGjnB@E;\u0016}vEJ\u0011ooIBc\"mQ}wF$$fbh~'\u000bshSi7+B@zMH\u001dptggE\u000e|",
         int.class,
         "\t\u000e_a~p\u0007\u0007\u0018iykJ\u0006U(A'\"\u0007:g\u007ffS[G~}E!\u0006DN~/T\u001e\u0006aPP\u00001\u0005anW+\u001c\u001fIeI\u0003\"49Bu \u001aF:nX'\n:F}l\"\u0005\u0010?oS%,#=Qg\u0010\t%tfx\u000f1&[sr4&6{BZ\u001d\u0002IMpn\u0000(D^|;\tOUX_F\u00071DbCq\r\u0003\u001am\u007fv\u0011-(]z[\u0016?\u00178rjV/2]c[\n\u001b\u0010|`^'\f<}$v\u0010\u001e+<b.\u0013\b+5@r)((F'L\u0010\\\u0004e@}\u0001$\"uFG59\u001cBtt>\u0018<cFk7\r\u0007\u007f (*)\u0018A",
         "A(xF~\u0004O!?Ny\u001f\u0002 r\u000fT'x\u000b'\u001f/<N\u0007>^$\bd\u001d\u0014{O-]\u000b/\u0019e=\u001b=1`]ZJ\u0018.|Y\u0007U|;GC>}\u000e\u0011g{2v5bHd[J4/}s z\u001b\"X$,U8\u0010a^\u001cZ)={@\u0018b\u00072Od\"`,\"\u0018O\u0007I\u0018.\u001b&",
         "FCq[\u0005\u0015FCf\u0007\t\u001a\\\bf\u0019\t\u000f[y4C]K",
         boolean.class,
         "V~OTHjV~X\bDeL5X\u0016DpKD\fN\u0013",
         "k'Z8'Te.\u001d0 O(/Pq\u000fk5s6\u0013&YTz:\u0010~Xh\u0015\r= \bs{\u0000\u0019\u0019XJ.\u0016\u0007*W3*?c4uh.\u0010-zoE-\u0016'{\rM-\f1 PN\u000f:\u0007 N>w\u00052\u0004\u000ee\tC\u0005{\u000bw\u0011C\u001f\rK>\u0003\u001b\u0014\u001cH^6\u0019\u0016+\u000f1.L\u0003\u0016",
         "M2\u0017'\u000eyC;P/\tb\u000e:\u001dn\u0014bm\u0015c:\rWQ?\b'(Dg$S\u000bT]l\u0014C\u007f\u000bLkc\b\u0010\u001eLfa\f<\u0014NS0\u0000\u001bUtF\u001aw<\r|E%u?\t y\u0007a QFu\u0001Z\b7Dr\u001bWy\u0014|o\u0006N\u000e=oY\u0010h9=}\u0014nP\u007fQpt4v?\u0016",
         ")-:_06)--\u0003<93f-\u001d<,4\u0017xIeo",
         "A\u0014w\u0019\u0005vA\u0014`E\ty[_`[\tl\\.2\u0001])",
         "\b\u0010\u000f`MG\u0003\u001f\u001e/*E\u0016\u0014\u001ed\u0011",
         "}0-z\u0016Cs9jr\u0011X>8'3:og\u0010f{4\u001a_8F$\u0013k\u007f1Rq1\u0014&\u0012g|\u0006}bbtcJBr&kA6i^3eP=cRbv}=cH\u0011d}\u001e\u007fc4WP>{U\"j/2eA7hV5\u001b\"2kAIud\u0005I{\u0018J$\u00004Z3IDlFZ>",
         long.class,
         "\u001dVO2Us\u0013_\b:Rh^^E{iE@R\u0004\tTp5k+/w{\u001e_%\u0017s~=\u007f%\u0011ly)\u0001(*}V4b'\u001cM~\n]W'x~I\u0006;gUi#^\u0017fN{\u0019[$hjV!\u0007*m\u000fR\u0015]\u0017\u001bjD6D\u0011\u001dW)Iy\u001b\u001a\u0004_\u0012ZW:\f\u007f\u001a|S3v",
         "tn-Ai tn:\u001de/n%:\u0003e:iTh]=~",
         float.class,
         "\u0007d6\r\u0011b\fk'Byb\u0002d4",
         "|\u001c\u0016])_r\u0015QU.D?\u0014\u001c\u0014\u0014\be>i\u007f,^ 0\nS\u001aBF8OV:Wc\u0012\u0000Y\u000f{'.\u0001D\bdH\bqE\u0013\u007ff>vc\u001abz8\u0001z\u0018\\V\u0003td\u0013R(\u000eW\u0002$Ii+[IsFB8PC\u0005\b\u007f\u001f@v\u0005As\u0012nR,\u0000B5\u000bV\u0010^@\bSi\u0014",
         "F\n\u0000^7XF\n\u0017\u0002;W\\A\u0017\u001c;B[0ECj\b",
         "\u00100C\u001d\u0011%\u001e9\u0004\u0015\u0016>S8ITH:\u0019\u0011\tE:\u001d\u0012;49:r1m=<\u000b\u0005(?=\u0016K\u0018J\r\u00007\fy\t\u0005\u0007H>07\u0012\u001d)7\f\u0012\u001fT\u001bJ|+\u001d\f\u001d\u0013)59\u001a\u0012\u001f)\tf74\t\u001f5 ;\u0006I;4!7!\n?\u001e\u0016TGI\u00008\u0014,C,'0-%\u00006",
         "=}f0#\f6rw\u007fI\u000f\"~|4",
         double.class,
         "\u001d#XkOe\u0016,I$#f\u0018.Kk\u000f",
         "|F< )'rO{(.<?N6ip\u001f_yf\u0017s)TI+:sq#\u0011z&\f2{SF\u0003\u0016'\"fZ\n\b8cDa\u00033!hn^.)\u0005KSy8\u001a&)K\">t UO \u001c!\u001dewTy\u0001#^@v=\u0006zKpJ\b\u0018\u0018X{+\u000b\t\u0003^\u001b$*10|Lu\u0004$",
         ")B\u0005Od\r\"M\u0014\u0000\u0005\u0003)F\u0010Z",
         "\bSLBAw\bS[\u001eMx\u0012\u0018[\u0000Mm\u0015i\n_\u0014",
         "M\u001e\u0012\u0003fJM\u001e\u0005_jEWU\u0005AjPP$P\u001e3",
         "\u00069Mc\u0012|\b0\nk\u0015gE1G*\n#\u001e\u001b.W\u0013c'\u00059jNF:\u00103J9b,\u0010\u001a|8^)\f\r:\u0016c;&\r@-uZ3+I\u001dAZj\u0006m!`8d\f9HF\"\u0014\u0000`/Q-\u001e\u0013<\u0019x\u0019n\u0011j!{_\u0004\u001bT3x]\u001b\u0001Y\bx2$\u0013<\u0013v\\)\u0017F*",
         "PVB\u001b(\u0017B\u000e\u001e\u0016YJ\u0015CV\u0017\u0000o\u0005+\u001dJ?BH^_G\u0000@e\u0015Du\u001e^U-`i&lr7dk6rH_~k\u001fou\u0017D\u0013\bk\u00015\u0019s(uX\u0013kx0\u0015h\u0016cqhmeT\u0016NaN\\\u0013\u001aT#J\u0003UjN\u001eEe\u001e\u0017L\u0010sdVDQ4\u0013u ]*0KU\u0014\\Qa]D\b&@9ISW\u0016T:\u0010\to",
         "cE\fy\fk:]\u0003pt7u\t*X\u0014\u00106G%|N2\b\u00156)\u0017\u0000=b\rhH4c\u0019\u0004T8\u0015\u0003z#N\b\u001eihS/\u0017kiB S\u0013\u0011%\u001d2x\u000b=&\u001d5w3(\u001dnRi>3g@\u0003/\n\u0016\u0001[\tq\u000e\t\u0015\u0018\u0002J\u0018\u0017hA=J4\u000e\u0003~+H3\u0016\u001fN+\u0013OhiI\u001e,\u0005/2Xo(\b6dO\n+\u0006 f%",
         "T\tA1rs\r\u0011N8\n/BEgkw-S\ff\u001bg7#\u0014\u001c`f'\u0001\nf2O$ \u0013C\u0011C\u000f\u000f\u0002_dT%%\u0003_5k4U\u0015s\u0019h\t%\u0014l\u0005M&P+ob6:^\u0002ejX&^\u0007\u001fc3;,\u000b\u007f\u0018n\u000fV\u0013}\u0016w.*XSci!\u0010&x\u0006@$<\u001b`[vw\u0014\u000e\u001c#4z\tiH;l VY\\85zn",
         "(\u0015?{m\u001d:\u001e<+\u0015D%\u0007\bui^\u001f\u001c\fprL?{>)oB}\u0003|$r%)\u001b$~-\u0015=\u0018}$\u0015",
         "\u001aC2k2zB\u0018#1IpKT/k%B\u001b\u0018u=It\u0016A#fpqWY$\f",
         "#y\u0010aas\u007fa\fq\r(dW\u000brb-rgl&q-\"a\t%\u007f; \u000b",
         "O m\n5\u0010I,f\u0006X\u000b\br\u0016\u0005\"\bF\u0002\u0010\u0017\u001e!\u0015bdX\u0015\nH\u0002\u0017\u0007\u0006WN49!\u0018%Nn'\u0001c\u0005^g\u0017](\u0010j>\u0001\u00059\u0001gb<*\u0001\u000bd\u001dm96QI\u0007\u00077\u0014\u000fJ\u0004''$(i/,:c\f\u0014\u0002\u0006\"9\u000fY\u001e<5\u0004\u0017\u001b\u0019\u0012(\u0000\bH\u0000\u0011e$S^9c\u001df^C^f\u0019<SN;e\u0017*Q$",
         "!az-}\b-`#y\u0016W06\tSh]Fk\u0017ZQxdw#P]`R&\u007fE[MU`;rO\u000b]q\bGPNYe+eyWAz\u000eHnU&k8v[\bXB\u001cy+Q]$%xg\u000b]D\u0019,y\u000f@u?SfTPZ4fJ||T?'I]!@\u0003\\*CG#\b\u0017j\u000ff}{o(\u0002{\u001a~kr\u000fv\u007f}ed\r\u001c",
         "2neZ`\u0001>kgP\u001a6FrT`{\u000fmi8k']|JZu%=[maJ\u007f\\?JbCk\\[J?QS?sTU\fe=KGlZg\u0000@4o\rT\tLmJKV\u001e[eXmB\u001f]Z4{^\u0001B5gKh\n>IblJ\"l3TjZ\u000fHMu\bZ\u0014bFE1+]}{?\u000fe]e6\u0005M'\u001ee4}\u000f*\u0003\u0002",
         "}K_B]R%\u0010N\u0018&X,\\BBJjz\u0019\u001f\u0019\u0017=~DL[C\u0005/KGL&",
         "skZ>\nLv*B9`\u0010\u007f'S5\f\")f\u000ebXu|:\u000b4\u001f\u001al6Z,`\u001bscU-\u000f\u000b\u007f2MR\u000e\u0014*=L=\u001e\u0018{%33P\u001c~1\n6\u0011\u0004y[",
         "\u0011\u0006r,a\u0000NY'7\u001c\b_M\u00057VW#*\u0016q#\u0010:\f\u001f4`?\u001d$<(-&\u0017<\u0014\tbP!\n\u001e.B\u0017),\u0013\u0015@\u000b13\u001cs@&<\u001b/+y1\t\u0005\u00029b&\u0011\f\u0002!r\u0014<+\u001cv!\u0012B0\u0014\u0011n\u0010H\u0006#6f\u0016\u000f\u000b?6d\"C->5U.!\u0019\tK`P\t\u0006p3\"]\u0014a2vf\nM\u0019p{{m",
         "wPJ\u0010)C1O\fLX\u0006%T\u001a\u000f#\u0011HVJ\u000f?B0\u0014G\u0012X\u0000uP\u0010K BxMw",
         "\u000b[\u001e\n w\u0007PZ\u000eN|\u0007]\u0006W\"NW\u001b[\u000e\u007f\u0019\u0003E\nK4bRS\u001bWNxZH\nZw}\u001bP\r0ue\u000e\u001c\fUvk\u0018\u001ef",
         "RkK[[Q\u000bsDR#\rD'AqXS5VI\u007fj\u001a#tUS\u0013-\tttaY#\u0017UTUG\u000fYFjhY-\u000f5\u0019\u000eb\r5lJv\u001830VUU\u001c9\fvHCl\u0010U;l\u000b\\!\u0014pRqh'TPPNm\u0010\u0006aMSm*,HdmA&Ywp\u0001@\u001a9Q\u00181\u0018RXgY\u000eR\u0015\u0003v(M\u001e\u0012\u000f5P\u000f\u0013\u000fh0TU\u001e\u0002\r3ZC\u001ch",
         "\u0004PQc\u0007(\u0001\u0011Idmt\b\u001cXh\u0001F^]\u00050]\u0011\u000b\u0001\u0000i\u0012~\u001b\rQqmpU\tTeTu\u0014\u0011S\u000f",
         "03\u000b\u0019>De)\u0019\b\u0003\u0010239\u0002g\u00022O\u0007\u0015i\u0015>r\n\u0016<\u001b_",
         "\\`Bdip\u0004;S>\u0012z\rw_d~H]4\u0001>\u0012$\u001co\u0002iw'\u0012y\u0000\u0003",
         "n\u0007f-&pbS6K>l-Kjp\"\u0007\\Sv96q@\f`\n;\u001b0J4(\u0016\u001dBs0\u0002\u0012\u001a^ls\n4>m\bMv=\u0002YU<.\u001b<MTHzf1nqe\"1\tBzW)\u0012\fYfU\u0006\u001f\u000b:E~2:\u001bHp6'6=eh|\u0004a\u000fX\t75`\u0006zz\f7f:f\ttuk'\u0001\u000eb,+-m\u000b0!`@",
         "n4\u000e9`\u0007ku\u0016>\n[bx\u00072fi49Zj7>ae_3uQqi\u000e+\n_?m\u000b?3Z~u\fU",
         "\u001c2V\u0006&H\u00103\u000fRM\u0017\reWpw\u0019Y4\u0007A< My\u0003Ev7M\u0018\u0018q ?|\u0011\u0007Np/B%&rt?l\n/X1\u0011\u0010w\u0006e$\u0015Sx'[\u001fBF\n)P+Ja\n\u0011\u0006!*Z2\u000eq1\u0002B)+R|\u000bm##R78\u001a\u0015+D\u001c\r\u0019 +U\u0017\u0016pr\u0007<v\u000eEt\u0003Yu\u0000Svi@p\bFw\u0011\u0002}\u0015!r\u0015Xp\u0018Dq\u001bNrr",
         "\u0013 |,\n|\u0007*=<pm\u001b*b,\u0019a\"$b<\u001d\u0007G1b|\u001abD?t~p",
         "?K$ZL\u001dg\u00105\u00007\u0017n\\9Z[%=\u0019a\u00047I\u007fDdWRJqRf=",
         "(Y$\"\u001ddp\u00025xfnyN9\"\n\\*\ndtf5\u007fSi4^u(^5E]wp\u000f3 ^yf\rY",
         "\u0006X\u007f\u0017-\u000e\u0004Ti\u000eV\u0011\u0007\u0015g\u000b:#TQ9WV\u001e\n\u000fmTf\n\tV7l",
         "\u0017O\u0012G\u0016P\u001a\u001c\u0007Cv\tV_ \r&1\u0014?%g'690\u0015z?\u001d\u0015\b#_I=DIXN\u0007=BL\n\u0004\u0011Q\nCPZG\u0010\u000b:\u0019WG\r\u001d4\u0006m+(\u0017\u0002\u0016}\u000e\f#B.\u0000\u000f\u001c\u001cI.\u0001K\u0002\u0015\u001c4X6\u000f%\f/P(\u0002\u0016(UC0%\u0019\u0018\rd\fP<\u001eP<\nQ\u0000\u0014WDH\\\u001ds\u0003\\\u0010\u0006BC\u0017_I\\z",
         "yMe1{\u0005uL<e\u0010Zh\u001abTVm8dab]]uIa:*\u0005$U\u001eyrG\u0018p\u0004l+r\u0004y\u001asjP?p!jaz\u0000];NBG'K\bm _|Mfk\\[~o3Vlc\n\n\u0013hWT(N\u00141Bd\u0014{\nSQoux\u001bHW\u000fzY#{uX+w6\u000by[(M p(M9QZw-E#\b\"5 XD\r&o-U!\u000e(y/?",
         "\u0003Lh@G\\\bZuB|J\tW{7\u001dR\u0015ms1\u001bS\u0004Uy}M\u0017\u0011@.C\u0003\u0017\t\r\u0014\u0013\u001d\u0016\bN{\u0003\u0011G\u00101",
         "\rlx\u0018\u001c9\u0001m!Lwf\u001c;,_J3VJ\u0004gF][z\b{=<VKyN,Nwu\u0019\u001cI`A&=h\u000f8Bl#\u0012\u0019BIp<OFH\u000e\\%NFH\u007fz)@\troS*p6akH\u001bm\t2\tj\u0017\u0013<2Siz\u001b.8{.;\u007fN\\yt\u001f_;\u007f\u0000p\r\"L\u007fT*-GOqB(G^JyW)?\u001cGd0,;FJiU/5PH\u0003",
         "8\u0017f#>w`LwyE}i\u0000{#)O:E!tE#x\u0018&.  v\u000e$D",
         "\u0011fv\u0014~BN9#\u000f\u0003J_-/\f^\u00119`\u00038Rs7ns\u001fIa7kqO?T\"1\u001b/YnIa\u001a0>h\u0002b\u0010\rh\u0013=N\u001b\b]n\"dw\fdR\u0018[\u0014\u0010er=Y-\u001fQB\u0015Qp+xq\u0016n8\u0010QALqt\u0013Bm)k!\u0015|s\u0001L/13V\u0003;3s\u007f\u0012\tft\u000b=\u001f\u0014\u0001$\u0012;I\fn4\u001ejQs",
         "*Dy\u0014\u0012jr\u001fhNi`{Sd\u0014\u0005R,\u00134IY\u0005-S`N\u0003`.]vLi",
         "(_H\u0007:8w\u0000\u001d\u001cG0f\u0014\u000f=6:$H)^'8\u0006\u0000\u0014?;\t3IH:,+\u0003U\u001b\u001a\u001e\b\t\b\u0016\u001a\u001c$&i\f\nw\u0007\u000fH\u0014\u000e\u0016\u0004\u0014\u00042\u000fv\u000b\n^/\u000by<5X\u0013\u0002$e,q\u0018Q\u000b\u0007\u0011\u0005J&\u0004iu@\u0019_=. e\u0013;8<sr=\u0019;i\nW\u0010`;h0_J\u0018ye-8\u001a\u0001\u007f35W\n\r.+J"
      };
      g = var4;
      String[] var5 = new String[62];
      var5[1] = "java/lang/Integer";
      var5[5] = "java/lang/Boolean";
      var5[13] = "java/lang/Long";
      var5[16] = "java/lang/Float";
      var5[22] = "java/lang/Double";
      h = var5;
   }
}
