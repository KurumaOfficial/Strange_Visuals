package me.mioclient;

import com.mojang.authlib.GameProfile;
import java.util.Comparator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.Nullables;
import net.minecraft.util.crash.CrashException;
import net.minecraft.world.GameMode;

public class ExtraTabModule extends Module {
   public MioType0042 m$$BBsV3hdl6GCBCnYdDFTuhAgsgNBSblWEXJQKHxsnNTZRJ8IYKpXOdJcdSC0jZQKOEs5ICP7M3p2lUzYAREyQuxZuLlWsZN43N;
   public MioType0042 m$$CWfd6FIYQZthwBtk3aiJCOO1UIHwVAkJL5T8HrFCJuDEc9VbFWf8Cq0FyPKNe6neHqReGhQvhpHZwkfzG29nHsmQISucaSLea;
   public MioType0042 m$$3veUIGmx3hZI0QBrMxMLvpkqxsQX1tHleM5dGqdlJmjIcKxFcireqRCAvNUhWWGaICLgo39rzivPQkK2eaByBDfkxpA8N0eQX;
   public MioType0042 m$$TNbCpVhLi0YjHp6nSx6FhhtrS7gXjkh35wD1Ukg317eVml2sVfbYAbbYZuR2jcZ5qo9LJfq7vc4TtzOTiN5XEz2QO3poyVGXu;
   public MioType0042 m$$qq3R2WSuXJYziWjU0SzpzV8gByavDAJQJhyQz7mHqiyed8aZDCCgtoiQ59u4fC4N4zH3rOpM8XkhW4Whpec3ZC6EHcUFrPdIv;
   public MioType0042 m$$dsilpoQbEO9q25cUFGninOt6iiGSYEAhbhEAGcgNxpFf2wns1gvI4plIOAzleSNbqD723HaTXVHBCn9MLvASZmNu2rXbY8Q8z;
   public MioType0042 m$$7HGAeKDTwRkxnsvBtmcceJr1J2Ov8JG98Bvk4CgsnQXJUwthJGh843k47qc5QcTe15Ld2AecdUUhTAxIiQDT4q36vpPubtqqZ;
   public MioType0042 m$$B4WmFd0bv3T2cTM9odkq857NyQxaN1dSEkt2mE4mWVN5omTUZ9QxAKikKOy3uuo6H3lOEMvdKmX2fa3kQC3KBwoCee3OoE1K0;
   public MioType0042 m$$XR75de2z3rBq4VyxrswOMhaTqCT8LbJTZ36yjk55h03OxhpYIfyjIjGgLnO5FfaE2sthso6fMxWmUrYZ3K0Q9xhEUywfdUeFb;
   public MioType0042 m$$LMJyL6Zl6INzNQtpcgQS5w3fezBQdHFXRC89gCwlMabxRrE4ytll2VhXa5VqtHgiozz2H3F2e1r2XrCkP20VdFkMLHZeKuuc8;
   public MioType0042 m$$hvLMHTZNYPDWQPudNAkyumLQP5AIAmowDUs2NiJi0v1DNJiWWuH4oVKlN2QniaALIZgH03kdJV57tcnowc1rjjH2ESvETPWdd;
   public MioType0042 m$$CNzK2GAQoqxoE95hJmOGOFi5csDLUWS6eySe3AtZSGmSyWeqMxWv6M3JBlL9HpQM90rsVS3AqybVLRKKFc3ehH3puwl5lotH1;
   public MioType0042 m$$cM7f5WycFxOgqi6A9DmJXohTEU46WSqPRHzmh9DNLasMpJI8FCnkETexTulUvTSE8f0KwxPkpJli6LMsW0g345fICW9NCopUW;
   private final MioType1456 m$$3fjSWMeqJVZ6TAQc4GL1pPUzkorRth43pKPJTbgt203shiqyabNkM5aszzsO6UMUotgbPr5o6blDd1FkbXn2FRebRzNOukhry;
   private static int protectionSeed = -1204958841;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ExtraTabModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      ExtraTabModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$3fjSWMeqJVZ6TAQc4GL1pPUzkorRth43pKPJTbgt203shiqyabNkM5aszzsO6UMUotgbPr5o6blDd1FkbXn2FRebRzNOukhry = new MioType1456();
      MioType0042 var10000 = this.m$$3veUIGmx3hZI0QBrMxMLvpkqxsQX1tHleM5dGqdlJmjIcKxFcireqRCAvNUhWWGaICLgo39rzivPQkK2eaByBDfkxpA8N0eQX;
      String var10001 = recoveredText$2();
      MioEnum0731 var4 = MioEnum0731.MAX;
      String var3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
      int var7 = 11325847;
      boolean var6 = false;
      ExtraTabModule var5 = this;
      var5.setDrawn(var6, var7);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1643 var1) {
      MioType1456 var10000;
      boolean var10001;
      label16: {
         var10000 = this.m$$3fjSWMeqJVZ6TAQc4GL1pPUzkorRth43pKPJTbgt203shiqyabNkM5aszzsO6UMUotgbPr5o6blDd1FkbXn2FRebRzNOukhry;
         MioType0042 var2 = this.m$$dsilpoQbEO9q25cUFGninOt6iiGSYEAhbhEAGcgNxpFf2wns1gvI4plIOAzleSNbqD723HaTXVHBCn9MLvASZmNu2rXbY8Q8z;
         Boolean var3 = (Boolean)var2.getValue();
         if (var3) {
            KeyBinding var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.playerListKey;
            if (var4.isPressed()) {
               MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
               if (!var5.isInSingleplayer()) {
                  var10001 = true;
                  break label16;
               }
            }
         }

         var10001 = false;
      }

      long var8 = 200L;
      boolean var7 = var10001;
      MioType1456 var6 = var10000;
      var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8);
   }

   public float m$$gJ7Wtvw1v1tpiT1gqEP7fjCgodEE6Wlolh5gdSuFp7R8nsD45bgqau1gLRtTInlrMKGHizmR5JdY1jUH5IaQFV2a9tKoqGeb5(int var1) {
      long var2 = 4607182418800017408L;
      int var4 = (((127773932 ^ var1 + 7) + 15 >>> 15 | (127773932 ^ var1 + 7) + 15 << 17) ^ protectionSeed) - 7;
      float var10001 = Float.intBitsToFloat(var4);
      int var6 = (-87797646 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
      MioType1456 var5 = this.m$$3fjSWMeqJVZ6TAQc4GL1pPUzkorRth43pKPJTbgt203shiqyabNkM5aszzsO6UMUotgbPr5o6blDd1FkbXn2FRebRzNOukhry;
      double var13 = var10001 - var5.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var6);
      long var7 = 4617315517961601024L;
      double var11 = 5.0;
      double var9 = var13;
      return (float)(1.0 - Math.pow(var9, var11));
   }

   public float m$$N41LtYwFGcv8lSdP1OOIgpbRjN2EXD08sCceSEOunUMsKVDXxNl9AbksZW4weJB4ttvz406eU3YTNuHejkyhySDyH2d4ss4vt(int var1) {
      ExtraTabModule var2 = this;
      if (!var2.isToggled()) {
         int var3 = ((1440670065 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (1440670065 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1204958824;
         return Float.intBitsToFloat(var3);
      } else {
         MioType0042 var4 = this.m$$TNbCpVhLi0YjHp6nSx6FhhtrS7gXjkh35wD1Ukg317eVml2sVfbYAbbYZuR2jcZ5qo9LJfq7vc4TtzOTiN5XEz2QO3poyVGXu;
         Float var5 = (Float)var4.getValue();
         return var5;
      }
   }

   int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PlayerListEntry var1) {
      MioType0042 var4 = this.m$$CNzK2GAQoqxoE95hJmOGOFi5csDLUWS6eySe3AtZSGmSyWeqMxWv6M3JBlL9HpQM90rsVS3AqybVLRKKFc3ehH3puwl5lotH1;
      ExtraTabModule.MioEnum1712 var5 = (ExtraTabModule.MioEnum1712)var4.getValue();

      return switch (var5.ordinal()) {
         case 0 -> 0;
         case 1 -> {
            MioType0973 var17 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            PlayerListEntry var11 = var1;
            GameProfile var12 = var11.getProfile();
            String var10001 = var12.name();
            int var15 = 1477310783;
            String var14 = var10001;
            MioType0973 var13 = var17;
            MioEnum1439 var2 = var13.m$$H4KqNj9LTV1iEyfqzQrw1MmG6MA2vjZH5F5bUn1xTY8g1pgxIHDh25WOvSOXPcpQTkRE0xONO9T4Tzo8v2vXMcCnoQJHIP0oY(var14, var15);
            byte var3 = 0;
            if (var2 == MioEnum1439.FRIEND) {
               var3 = -1;
            }

            if (var2 == MioEnum1439.ENEMY) {
               var3 = -2;
            }

            yield var3;
         }
         case 2 -> {
            PlayerListEntry var10 = var1;
            yield -var10.getLatency();
         }
         case 3 -> {
            TextRenderer var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer;
            PlayerListEntry var6 = var1;
            GameProfile var7 = var6.getProfile();
            String var9 = var7.name();
            TextRenderer var8 = var10000;
            yield -var8.getWidth(var9);
         }
         default -> throw new MatchException(null, null);
      };
   }

   public Comparator m$$E3FJPmntuPH4HAbmtV3N98zrR7PpaE5WTaT8nNuSNUve7TccQ2ASeNfpBSy2DXakSnE441eV45VtHQxqJ4zBJE4IzxWaUcPxS(int var1) {
      ToIntFunction<PlayerListEntry> lambdaLocal3 = var1x -> {
         PlayerListEntry var3x = var1x;
         int var2x = var3x.getGameMode() == GameMode.SPECTATOR ? 1 : 0;
         MioType0042 var4x = this.m$$cM7f5WycFxOgqi6A9DmJXohTEU46WSqPRHzmh9DNLasMpJI8FCnkETexTulUvTSE8f0KwxPkpJli6LMsW0g345fICW9NCopUW;
         Boolean var5x = (Boolean)var4x.getValue();
         if (var5x) {
            var2x *= -1;
         }

         return var2x;
      };
      Comparator var10000 = Comparator.comparingInt(lambdaLocal3);
      Function<PlayerListEntry, String> lambdaLocal5 = var0 -> {
         PlayerListEntry var1x = var0;
         Team var10000x = var1x.getScoreboardTeam();
         Function<Team, String> var10001x = Team::getName;
         String var4x = "";
         Function<Team, String> lambdaLocal3x = var10001x;
         Team var2x = var10000x;
         return (String)Nullables.mapOrElse(var2x, lambdaLocal3x, var4x);
      };
      Comparator var4 = var10000;
      var10000 = var4.thenComparing(lambdaLocal5);
      Function<PlayerListEntry, Integer> lambdaLocal7 = this::m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM;
      Comparator var6 = var10000;
      var10000 = var6.thenComparing(lambdaLocal7);
      Function<PlayerListEntry, String> var10001 = var0 -> {
         PlayerListEntry var1x = var0;
         GameProfile var2x = var1x.getProfile();
         return var2x.name();
      };
      Comparator<String> lambdaLocal10 = String::compareToIgnoreCase;
      Function<PlayerListEntry, String> lambdaLocal9 = var10001;
      Comparator var8 = var10000;
      Comparator var2 = var8.thenComparing(lambdaLocal9, lambdaLocal10);
      MioType0042 var11 = this.m$$cM7f5WycFxOgqi6A9DmJXohTEU46WSqPRHzmh9DNLasMpJI8FCnkETexTulUvTSE8f0KwxPkpJli6LMsW0g345fICW9NCopUW;
      Boolean var12 = (Boolean)var11.getValue();
      if (var12) {
         Comparator var13 = var2;
         var2 = var13.reversed();
      }

      return var2;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u009f`j\t\u00d6I\u00f6\u0095",
         "8\u00cc\u0002\u0017\u00d6\u0013c\u0006'\u00e3F\u00d3\u0083\u00a0\u0091EN\u0007\u00bbw\u009cT\u00b2\u009f\u00e6\u00b8\u00ff\u00e7\u0004\u0094\u00e5\u000e\u00f8\u00b8\u00f4x\u00f4V9-",
         "k\f\u00feKSD\u00de\u00a9E"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         6874111286638070135L,
         -6831216396696892195L,
         -7463216290957240070L,
         4552206478042774717L,
         -590759233184574633L,
         3960317394069595736L,
         -8686023417157974795L,
         -5919404158305250744L,
         1750966621378112797L,
         -7579264861887312069L,
         2567701517719964337L,
         -5524799457159223693L,
         -3040661222550813160L,
         -2543419015405592943L,
         5159981065265285274L,
         4078176972115563049L,
         3090183707577938679L,
         -7083664437273238486L,
         -1978605453418187578L,
         -6634133318313267285L,
         -4969169140664868528L,
         6819831350766240732L,
         9221014947756700781L,
         8494878259493440076L,
         -7867055233058944514L,
         -3311715077996589139L,
         6823052746178066339L,
         6520884344362877737L,
         -9199197946188915225L,
         8737697036745721808L,
         -2093100800362867304L,
         5870032037409708084L,
         -3272128117055460133L,
         2600799737010980919L,
         -8449070031948590838L,
         -5746825432550343743L,
         -3520411229588893084L
      };
      g = var2;
      Integer[] var3 = new Integer[37];
      h = var3;
      long[] var4 = new long[]{1917651164293519510L, 2377253908673948965L, 5264752189366642890L, 1442752971441519553L};
      i = var4;
      Long[] var5 = new Long[4];
      j = var5;
      Object[] var6 = new Object[]{
         "6zlc|L6z{?pC,1{!pV+@.y!",
         "\\\u00142J$:\\\u0014%\u0016(5F_%\b( A.w]zg",
         "~@\u0010^xVuO\u0001\u0011\u0014U{M\u0003^8",
         boolean.class,
         "=*r\u0014hC3#5\u001coX~\"x]1{\u001e\u0015(#2M\u0015%e\u000e2\u0015b}4\u0012MV:?\b7WCc\n\u0014>I\\\"(/7rE)\u0002\u0010\u001aha\n?7\f[Bh'l\n5D\u0014#n(`y$\u001b\u001aM@G\u001f,8\tG\u001e\n\u001c\u0004<Y|\u0019\u0017e?Hg\u001fwj\u001epT= ;0e",
         "nQe&\u0004%e^tie+nUp3",
         "WIFE) WIQ\u0019%/M\u0002Q\u0007%:Js\u0001Zt",
         "y90\u001f]\u0004y9'CQ\u000bcr']Q\u001ed\u0003w\u0001\u0004",
         "'\tJ\bJA)\u0000\r\u0000MZd\u0001@AS\\\u001a\u0005V\u0011kmz)=4OD\f&USm\u001b X!\u0013wc0 W\u000bgX\u001d\u001d]QDO0\u001b\u0000\u0010\u0013H,(+\u0015THx.4\u0000FT-\u0016\u001c!RX\u000f\\\u000f't\u0017\r8]V\u0017\u001c\t>V\u0003M\u001d/\u0000'.g\u001a=:V#MX\t\nQ/\u0010",
         long.class,
         void.class,
         "\u00144#.8F\u001a=d&?]W<)g\u0010yJ`O\u00059K+iC\u0006aJ\u0017\u0006t+?\u001a\fhy\u000f\u0006J5=o\u00115EL9Fu+g\u0017=i;e}:>o1d\u001f2>u'?B1\u001cC\u0011?\\Ad|$\u001b\u001c\u001a\u001a:\u0013d\u0019\b\u0002:\t\u0012YA\u0010b\u0002\u0003Z!%`\u00004\u001dN=5\u0015\t",
         int.class,
         "L3j3<wG<{|AoT;r5",
         "\u000e+\u001d\u0019{>\u0000\"Z\u0011|%M#\u0017PB\u0005)\u007f]\u0017%+)!A\u0016 \u001c\u00164@\rc \u0001\"\u0001B+\u001c$\u001bw=G\u00001\tw=Z\u0013Q|\u0002>K\u0000P-\u000bLD2\u0017/j\u0019d\u0015\n\u001b\u00040#b&(E@[eZ QMdh {v\u0004V\u000bWzv-G\u0004\u001a\u0004`F[\u0005U\u0018K\u0003@",
         "0DZ|\u001fO>M\u001dt\u0018TsLP53c*d\u0011}=\u0016\u0012L1\"\u001ag2E%w8\u0018kf\u0010z\u000fq/\u0016\u0003eCN?R\u001cG?e\u0013G\u0012V4o\u001f\u0016\u0001{4o\u0005e\u0013{\u0017s.@ V7w\u0018V\u001d);i\fC\u001fP<\u0017oF\u001cG@y)q>}\u0011FitC\\:E\t\u00181\\7",
         "T>f\u0016\b:T>qJ\u00045NuqT\u0004 I\u0004*\tQg",
         "\u0015W+eP6\u000b_1*\u00186\u0011U)m\u0011-Qp(j\u001d7\u0016Y3",
         "w\u0006@\u001fM|w\u0006WCAsmMW]Afj<\u0006\u0007\u0018",
         "*z5I\u001e{!u$\u0006v{/z7",
         float.class,
         "}y\u000bSqHvv\u001a\u001c\u0012Ecp",
         double.class,
         "z-0\u00011\u000eq\"!N[\re.*\u0005",
         "-\u0007+= q-\u0007<a,~7L<\u007f,k0=l!z",
         "<Bk(\u0017I2K, \u0010R\u007fJaa\u0006w\u0007l\"s3j R2(\rp\u001ej\u0007$\tl!_7\b\bd\u001cSp*7w?h\u000e/\u000ep<T,7O`\u0004Lrq\u0007C\u0015L,u\u0014j\t}\u0017|-\u0011(k1v1a+bp,;l2\u007f0}\b~'}\u0001\t1dcEs\u0000\u0011P\u001ft#/I\u0002<\u0003a=Kw\u0019\u0013\tv\u0016H4^|4\u001bw6s7/)i(C\u000f\u000b5Q\u001ad\u0015\u000f7A\u0004^}\u00157h\u0019c5/O\u007f\u001d\u0017\u0017r/_\u0003N1\u0000$Gc~4\b-\u001f\u001bsv}\u0012\u00168J1q\bT<\u0015w\u0001\u0012i3s<|\u0010g\u0005rt/\rCec\u00026",
         "p@8\u0017WsyN;^\u0014}f[=US~=h4T_La@3PVy",
         "O}*|\u0003\u001dAtmt\u0004\u0006\fu 53D{!GV\\D@L5S\\ADuNt\u0007\u001fjKt} 8iykyS*N\u007fe% ?\u0012iN^\b\u001eRjoG89OBte\u0005#kLpY\b\u0013TRUC\u0010\u0011SoAB\u0003\"ALLC<BH,GD_AW[7k\u00120\u0017,Ak+",
         "`\u001et,_jn\u00173$Xq#\u0016~eFBW\u0001 /@M<\u001c07\u0007cZ\"00y=>46\u0007fGo\u001e4\ff|J<\u0000;\u000e6N\r7%{B5M.\u0019gbGI\u001btNf_J)\u0015\u000evO\u001a\f\u0012Nq5\t.\bsan.?3\u007fP[O;\u000ft`L\u0015/\u001b}S?2 \u0015\u000e",
         "]qyD\u0011\u0005Cyc\u000b|\u001fZ`nW^\u0004Xb",
         "b,\u000f!0:|$\u0015nx:f.\r)q!&\u0019\u0016\tp;N8\u0017#j&g#",
         "\u00033GRuq\u0002$\\U\u000bi\u0001>BMg[U}\u0018\u0015\u000b=\u0002-\\\u0015le\u0015{B*;}\u0003~\u001dJu0\r\u007f\"",
         "u2\biR/p(\u000365>\u007f6;4I$E-?1R6eJA$Zc&*\u000fiTb\u0019&\u00009Wa\"-L;__",
         "RW\nSDz\u0001O\u0012\u001a$(V[\u000eB^\"WQ7MXCRC\u0017\u0013T,\r^\u001aN$ XB\u000eK\u001ds@ZG+",
         "3UJe\u00190uEF$!*wrHzN/aB//L4rB\u0014(\\)u.",
         "WQ\u000f9\u0010u[Q\u001b,.\u007fF\u0001\fwU%\ng\u000b4hZ\u0012\u0014\u0011\u0015o]0k!-sW4\u0011\u001bvub3W\u0016\u000euz1a51N|\u001a}=$\u007f%\u0001h.\u0017\u0016e\u0001nJ\u0016jB#J\t\rSe\u0016V\u0012\u0013wW r) bkST7)B{\u001bN\u0000/Ph%g\u0015\t\u001fx8wKK\u001ek\u0005\u0011N+P&\u000b\u0010q'_v\b\u0013J,\u0013t\u0000-",
         "-\u0011\u001fMTg}O\u001fF&\u0004\u0000\u0006v}G=+\u001d\u001av\u001bo:>xh\u0019\u000f\u001d\u0019CWCny>@^Wn\u001d>\u001dLo\r5 w\u0011Y\u000f\r3NG[2\u0006@M\u0010h;\n\u0019hVj,\u001d\u0011zp~-\u001b.\u0016fb3\u0004AEVT8x=@qv\u0010*Gvwf=\u000e9W\u0015f&$2g,\u0018;#\u0002\u0017J\u001d--O'\u001cW9xAGR\u001a7y~",
         "'xnn/[#ps}_M=vca6NG*shc\u0015'd>fb*",
         "]dqThEQdeAVOL4Sf\u0007A2%iz0K\u0000{fF7W.IVC\u001aP<v3K+\u0010,SVZ\u001aL\u0018qwY\u001fa\u000f]v\u001d7V\u001dJ7[oU\u000bJ>y3o+IM\u001e\rV_eny<G'C~\u007f\u0006s:}IM5x\u001b]h\u007f*q\u000eft\u0019il*yJ&lG\u001ffc\u001dkW\u0002a\u000f\u0018;M\u001c(i\u001d-CQ\u00180\u001b9X\u0007jiYfC`",
         "\rT;H\u001fP\u000f\u0007=\u0014&P\u0004\u0015\u0001BX\u0010\u000f\u0004oW\u0018Y\u0005joR\u001eD\r\u0004z\u0012WNc\u0004\u007f\u0014JF\r\u0011?]@(",
         "#\u0018I\u0001*6 WZ\u0003K+uYf\u0001/9u%\u0003\u000e(yxBE\u0011v5\u0018",
         "\u0007SD\\\u001e\u0011\u001c\u000f[_l\u001aIE~\n/\u0006#\u000b\u000fr0!\\\bsG\u0002\u0006\u00170DIU:\u0000&\u0000s%E\u001b\u000blvQ1X\u0003cPU\u000f98\u000eYU\u0007\n\u0019\u007fv \u001f_Taq\u0012$\"9f]\u0014&9\nd{T\u000f\"/y\u00070C9\u001bY\u0006\u0012E\u001b9{]'\u0019\u00020|v-']\u000eo6]\u0011\n\u0017\u0001Q\u0005\u0006\\\t>\u0006\u001d\u0010YV^HP\u001eXi\\J\u0007\u001f\u001c\u0000\u000f\f\u001d\u0007e",
         "\u001f\u0016\u0007OI?GB\u00140\u0017#Z\u001d\r\\%t\u0017@Z0K'MEZY\u000e>_@j",
         "i%f #)xj<hDtng?v(F?*g.t\u00118}<,$v~bb`Dz3$n,|/9}:\u0011\u007fw`&?v9h>j_*\"r>{8l=,r\u001b",
         "o \u0019K!\u0017<8\u0001\u0002ATa7\bI:C`I\u0006Z=VlpUB%\u001f\f",
         ",_9\u000e\u000b,h\u0006)\u001ft2}G+\u0018\u0018\u0000)\u0006wEtm}D5\u0013OjmY2\u007f",
         "a\u000f\t7@\u00152\u0017\u0011~ Pb\u000b\u0013\u0004GIz\u000f\u000f.FC\u0002\rEp\u0011\u0011:XO)E,a\u000f\t7@\u00152\u0017\u0011~ ",
         "\fE\u0005\u000ek3\tOC\nW'RZ\u001a\u0005>+kT\u001a\u0015:M\u000fP\u0001\u0016;v\b@\u001c\u0011W",
         "2_\u001a\u0005s\u0018tO\u0016DK\u0018`X3\u000f\"\u001ck$E\u00184\u001da\u001fB\b)\u001a\r\u0014\u000e\u001aw\\mZC\u0014vc2\u0019\u0010\u0007,\u0011k[O\u001cK",
         "\n6'OK\\\u000f,,\u0010,B\u0002)7\u000frE\u000233s@]\n,`HK\u0011\b$^",
         "|eJ\u0015\u00017$1Yj_+9n@\u0006m|t3\u0016j\n7*2\u0018\nDz$3'",
         "dr\u0002w\u000f0g=\u0011un'sc/^?)\rr\u0015B\b#?,\u001a~\u000f?\u0011\u001e*{\"8\u0003!Os\u0013x\u0013\u0004*b\"$'&\u000ba'\t0\n\n%\u000f>\"\u001dKcW=4\u001dBA\u000b\u0007\u0014\u001e1&5>`2\u0012A\u0004/\u0018\u0014\u0002G>\u001b\u0005*5u\r\u0010$\n\u0014G\u0012\u001911\b!Q\u0004\u0015.6\u001e_,01Ly\u0007;f/swR$g~\u001e/R- OH#\u001f+>=Kl\f)_",
         "?>s\u0004l?=1~J\u0000*o#|Sl\u0018;c'\b\u0000uo bX;r\u007f=e4",
         "Z@V8OJ\tXNq/\u000fYDL\u000bH\u0016A@P!I\u001c9B\u001a\u007f\u001eN\u0001\u0017\u0010&JsZ@V8OJ\tXNq/\u0010PUR \u0016CHM\u001b@",
         "\u00039o,0VR?t7[M\u000b0f^jE\r+492R[5\u000b",
         "|\u0013#wy},M#|\u000b*n\u0019FkT\nh@C\\W\u0015V\u0015|[e\u0010D\u0001uoW\u0000I zJy\u0015|;ANH\u0014,3~'g/X\u0016bHi,*\u001b WT\u0013-;$\\V/qDpPe\u001cN\u0010'N67_\u0002ed2p[\u0017_[o\u0003o\u0001Ddg&T'U[q6n\u0018i\u00160*vA{qv5(\r\u001b)6#g\u001bipt|||",
         "n|\u0000LG\u0003s,\u0018^5\u0018f*\u0013iT\u0000z\u0010\u001boR\u0001k(\u0011#\u000b\u0011f0LE\u000e\u0007h}|MKDm\"\u0012X\u000b\rgL",
         ".\u001a/\u0011}9vN<n#%k\u0011%\u0002\u0011r&O|n'$s\u0003)\u0013v\"h\u0018B",
         "4[\u0001-\u000e$l\u000f\u0012RP8qP\u000b>bo<\rQR^26\r\u0010(\f.pZl"
      };
      m = var6;
      String[] var7 = new String[59];
      var7[3] = "java/lang/Boolean";
      var7[9] = "java/lang/Long";
      var7[10] = "java/lang/Void";
      var7[12] = "java/lang/Integer";
      var7[20] = "java/lang/Float";
      var7[22] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "ExtraTab";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to customize your TAB-screen.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Unlimited";
   }

   public enum MioEnum1710 implements MioContract1193 {
      ALL("All"),
      SOCIALS("Socials");

      private final String m$$zILLsthxgf4mBswQmfNyZcE2rU6ZYXc6eaDmUgDIVtx1xFE4NA9yt5grGtwMgyhOpJbKOpsAtlNg8xSlyCIUNIu0YMsPAz7Da;

      MioEnum1710(String var3) {
         this.m$$zILLsthxgf4mBswQmfNyZcE2rU6ZYXc6eaDmUgDIVtx1xFE4NA9yt5grGtwMgyhOpJbKOpsAtlNg8xSlyCIUNIu0YMsPAz7Da = var3;
      }

      @Override
      public String getName() {
         return this.m$$zILLsthxgf4mBswQmfNyZcE2rU6ZYXc6eaDmUgDIVtx1xFE4NA9yt5grGtwMgyhOpJbKOpsAtlNg8xSlyCIUNIu0YMsPAz7Da;
      }

      // $VF: synthetic method
      private static ExtraTabModule.MioEnum1710[] m$$kNeFixRNpIAGN6D27FTuuHdZ7VNe8lKjcbxhmQRthhGvHPthFMvnb3MTKHTDtfFIIE60Rj9GIljEZF39cZ9KhG5tGzUW7DYC7() {
         return new ExtraTabModule.MioEnum1710[]{ALL, SOCIALS};
      }
   }

   public enum MioEnum1711 implements MioContract1193 {
      VANILLA("Vanilla"),
      TEXT("Text"),
      NONE("None");

      private final String m$$mbZFSM4QuWqJ5Ybd0tYIfJTXzR5iGbWVuC2t18M5mvZpiEk24vFsy1k3KKzmyGvzIjPnGFtkRN29nIpSMvASS7cP2aLLulQh0;

      MioEnum1711(String var3) {
         this.m$$mbZFSM4QuWqJ5Ybd0tYIfJTXzR5iGbWVuC2t18M5mvZpiEk24vFsy1k3KKzmyGvzIjPnGFtkRN29nIpSMvASS7cP2aLLulQh0 = var3;
      }

      @Override
      public String getName() {
         return this.m$$mbZFSM4QuWqJ5Ybd0tYIfJTXzR5iGbWVuC2t18M5mvZpiEk24vFsy1k3KKzmyGvzIjPnGFtkRN29nIpSMvASS7cP2aLLulQh0;
      }

      // $VF: synthetic method
      private static ExtraTabModule.MioEnum1711[] m$$HRzZi45BT0CsYExRACx6Zx1W0w7LCLhHKFlQnizoMUnTWL0AtVShgcNPBQHtlFiIFanUgfOQ4CvL3BS6Eg7Z3kjssCN4WtrI7() {
         return new ExtraTabModule.MioEnum1711[]{VANILLA, TEXT, NONE};
      }
   }

   public enum MioEnum1712 implements MioContract1193 {
      ALPHABET("Alphabet"),
      SOCIALS("Socials"),
      LATENCY("Latency"),
      LENGTH("Length");

      private final String m$$uGfRzaa6YrWIfgwKfnU7z6PCG2ZbpZQ1J7Tm0WuG4jOBEsKgRaBmX89vgqyMFMiGpfcYRof42tGlprziObjpDnXvLdAYOLKjr;

      MioEnum1712(String var3) {
         this.m$$uGfRzaa6YrWIfgwKfnU7z6PCG2ZbpZQ1J7Tm0WuG4jOBEsKgRaBmX89vgqyMFMiGpfcYRof42tGlprziObjpDnXvLdAYOLKjr = var3;
      }

      @Override
      public String getName() {
         return this.m$$uGfRzaa6YrWIfgwKfnU7z6PCG2ZbpZQ1J7Tm0WuG4jOBEsKgRaBmX89vgqyMFMiGpfcYRof42tGlprziObjpDnXvLdAYOLKjr;
      }

      // $VF: synthetic method
      private static ExtraTabModule.MioEnum1712[] m$$4RiqHBMtSEbnb8ExvFPdpl9ZISRvyV2Hkt0F3a97Qokmvf7SWScrpAWdE5WBU14yaxd3JE8JmPaRcLoSMQwOXPeS06QcbUbHH() {
         return new ExtraTabModule.MioEnum1712[]{ALPHABET, SOCIALS, LATENCY, LENGTH};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private ExtraTabModule m$$DqljPexntNx9oYpSevKEjk87wfnxrlPfHl6PdPnOLEKBCe0KwgwRB4FmEW5pFDofznhYgnlKpjENH3AVkSgIVReRobzmqujqk;

      public VisibilityRule01(ExtraTabModule var1) {
         this.m$$DqljPexntNx9oYpSevKEjk87wfnxrlPfHl6PdPnOLEKBCe0KwgwRB4FmEW5pFDofznhYgnlKpjENH3AVkSgIVReRobzmqujqk = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$DqljPexntNx9oYpSevKEjk87wfnxrlPfHl6PdPnOLEKBCe0KwgwRB4FmEW5pFDofznhYgnlKpjENH3AVkSgIVReRobzmqujqk.m$$CWfd6FIYQZthwBtk3aiJCOO1UIHwVAkJL5T8HrFCJuDEc9VbFWf8Cq0FyPKNe6neHqReGhQvhpHZwkfzG29nHsmQISucaSLea;
         return var2.getValue() == ExtraTabModule.MioEnum1711.TEXT;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private ExtraTabModule m$$dCIJtzaNedraGuFkPLivttfonoiKW1j3aiCqVQOtNzVhgJNPeb29CuzOKfSCdTJjvIvistM1yXd2f080huNPfy1eCpuQGj0qm;

      public VisibilityRule02(ExtraTabModule var1) {
         this.m$$dCIJtzaNedraGuFkPLivttfonoiKW1j3aiCqVQOtNzVhgJNPeb29CuzOKfSCdTJjvIvistM1yXd2f080huNPfy1eCpuQGj0qm = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$dCIJtzaNedraGuFkPLivttfonoiKW1j3aiCqVQOtNzVhgJNPeb29CuzOKfSCdTJjvIvistM1yXd2f080huNPfy1eCpuQGj0qm.m$$B4WmFd0bv3T2cTM9odkq857NyQxaN1dSEkt2mE4mWVN5omTUZ9QxAKikKOy3uuo6H3lOEMvdKmX2fa3kQC3KBwoCee3OoE1K0;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private ExtraTabModule m$$FJTp6bddkbHU6gkNCS8VrYIAKUtqEOXdW7gJGlZiidPHVFf05MGF847hhChyu8oDsLrGRLnvvnxSIobeyz7eTmcijXkNo71Bj;

      public VisibilityRule03(ExtraTabModule var1) {
         this.m$$FJTp6bddkbHU6gkNCS8VrYIAKUtqEOXdW7gJGlZiidPHVFf05MGF847hhChyu8oDsLrGRLnvvnxSIobeyz7eTmcijXkNo71Bj = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$FJTp6bddkbHU6gkNCS8VrYIAKUtqEOXdW7gJGlZiidPHVFf05MGF847hhChyu8oDsLrGRLnvvnxSIobeyz7eTmcijXkNo71Bj.m$$B4WmFd0bv3T2cTM9odkq857NyQxaN1dSEkt2mE4mWVN5omTUZ9QxAKikKOy3uuo6H3lOEMvdKmX2fa3kQC3KBwoCee3OoE1K0;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
