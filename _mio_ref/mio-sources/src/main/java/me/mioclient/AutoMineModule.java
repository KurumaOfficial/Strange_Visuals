package me.mioclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class AutoMineModule extends Module {
   private static final int m$$pTLJlODF40uAQry3VPvqmIXgbRTYrFEjlXEXY9TFC8U1i6Cd12v6GtArAoQdC8BPZxQmDKvxy6oyfAPP6ZqvqhROfjWH8aiqK = 1500;
   private static SpeedMineModule m$$3kQ8DckXzCGCwshLiI9Re9qmCJSGxuvaPMC3gAOK78XC15IeSC893I0uuAa9dSywQuvgd5vvAL9EQ3InrGyHJ09o2GpxkuN1Y;
   private static AntiCheatModule m$$bZ7SFcnJtzbcQnpyaWZQF6Z0xTTmWQSXU56CwavvKWCZRKuk6ULHNFG0967kIy2SJrrQSDYlGuYnKrvF0M4CDNm5xaGhq2tjj;
   private static MultiTaskModule m$$qwjATXGD9lvyfQGn4xLTDNCIhC60wI5QoeToHy9P6fnD4lwrit4lt3VSbH2H2Og6k9FP5GEH51huHr3y8qg1Ndu3lwjxP8Vz4;
   public MioType0042 m$$zeIXz31yiemkEsCRWBuwN66mwnkFUgnBdD7TsyBbCqqRz2ni6w9CpARkDpgiFhQTEA6xbzXh2ZX1k8ery9R8IRJSnP7aoVNj5;
   public MioType0042 m$$kIBmNCPxpMkI7QaKfFwMzcmbWROjrogFZURHMnXT0ggsqwAaYvTtAEGaKlpryqPGWN5tKpBbln1b8EMlHxi4esv4odqFTDj5g;
   public MioType0042 m$$9NGPjSbJ12GvxyjQGZ7XEUK6TZGvrVyfySesU9Nz0j5RIYpyQdXKSE16RlJhnrOwFmUGjKlAJD3kamNXaBgY2hkBBkr5rtajV;
   public MioType0042 m$$XVlJwMZo0GeHZunjmFkwzJ3bAEVDI9xfA7jmOhBZDwvp9WbKF5amam5vyeuXCPRnpdEhkfusEmp5YKwrk4mX5K4Bz3tcPNiCa;
   public MioType0042 m$$vtC7PJwL4sAEs21HDYZ1bbfP5WBr3k9DjXHtKbN86B821kif9AXhfz0gJO3wb0MUc6xtqlzIqjpcMMb58nyeic2CYcX0Xd383;
   private MioType0042 m$$mb5svoElcv9vAKis7Po1xWndH5CBDjkn8TFtQtEvV4cLXnK2BXzjEpuwQcW9GmHYK1v9SREbJK7u4jU0jagGZiu4aJYdIRNaP;
   public MioType0042 m$$MGWlTB2C9mLB78auLYCix4IumdL8vNFzzEXVOeZ2lhekkA6SBuYFoqicFtg8VECrE3T0dp5TrmyXHk47JCwJoTFVt9Fja0l9q;
   public MioType0042 m$$Bj4yYvH2d6cKlxiaNBtDEN8sNOmbxYqCNoXkclzhLtY1ygHbIiDuVjzvhXMVqSavAp4H2ICnwkBdkEvadWlDq5CKYHSlUYZgk;
   public MioType0042 m$$GZBhOTTwEAS4S9vTHzbtdTuxDKb0rpbB6GO3BehxK86HTyKO5dnvXa58Vw12UlqHgxtYDVik4GGEGldYjM3sfv2I0OFmcKBQt;
   public MioType0042 m$$xZZRRPdZYPvTxEBdJeIaPXEb50DslEcufIQsW4WeiuhQxlETvp7XHhbiA3rzRqjhJRUpLKISOEy38jJYEpLw7DMwNXZIh5CB2;
   public MioType0042 m$$wOc7TF3f6g3KubaPQZlRJreVZfi42HTYt60Novvjc2VLACQKkVnNm302bOUEvu6tVbjiCWcQ0sM7dC5lRvW6V3ra87kxKf9N7;
   public MioType0042 m$$rQxycYogeL21ccJFZuZmtzF9EdSkJngLnn6Gg2hvawYtP41Qxp1ypU90fXGv7QfXIvhZrFehUhSKOC5h2rfD3n2FH7RoNdmFV;
   public MioType0042 m$$VSAn4JfGqcXJSocZlgJ1733QBzJ2JFmnmo3lywOSyN5SHAKG7vcJ6Dqhvy0vA3EACXs4i5SMahdD2DDNgZymSfoxdjEIz5W40;
   public MioType0042 m$$GMJpd1VUJkfsiJPNqzZAhFQL21q5MXwoIb3yUqI7XA3p1QXNjfMitoYztyGT1p0xvpLykBRA27b2YYZrqtzyLodteojJNjhQr;
   public MioType0042 m$$fYSDAxNRC97qyDijZHNfKlYGa7zJa7ZzGglIOVkoYtTshO5NQL5Dnks0WNH51ynxeHnXahKbTugbhZaCXA5QPLM5H1tJ66tXr;
   public MioType0042 m$$ZaZDz3dAjInGJgklYz9SeMAcJLWAlEV6cusVqh3gTwwlhsbZ5kij1jQip4wE3uwLpGReFpN1wN82FBFJIGWBF7Ck2bdowiSC0;
   public MioType0042 m$$W72E1BHvYDMDSwsDfBFlf2IbZL9IKfVAk16teMDyl1PuMYmvv4ovvfWaeLrO35jJ6cwoadYMlBPWr4ErMcEPWLpO8Mn090G2j;
   public MioType0042 m$$NtJvWYtiNkeADRtKW7psp4kXupzFCRsB15ErMfqJ4JKRKOTgodz2AL9y60Lpy92oc5M5JG6d9QK8qTAUdrywOnCM0OmdfW0Hx;
   public MioType0042 m$$AMbIN3AdGPAGyHz76wbfHspBueZHvCOLGQLa4MXl9w7fCi5EFiligQ3JAplmJsPiXrYa51ddD2JqrjjztpjWLa0gmKFlQKRMl;
   public MioType0042 m$$IBRZ69BPTXKg8AIWd4k6PBXnTrvDzP8X1fO1eQhi6zpJuiZEidlhukc5ZSLHWYB2c01CBpcZQBQjZSd1CdW4J5852L6CDDaGL;
   public MioType0042 m$$JtQnXyD2qsmF0qcpNNGRoIKAeyclv3ANnUPHMk1o3EnjnD7lw61WKa0VxJuUlO2wfz5ekzyTYVXxXrlHUHovZsR0F4aBPppjh;
   public MioType0042 m$$kVkDrNY1bZeNc7U7FV5Qk06BL7L5QUWNngm4Gek6g4vOfenpcghDJqogJLa6tHPx9ONDRP8w0ire8i3o7j7Gsk5y9TI5zeJOB;
   public MioType0042 m$$tNDbOnUwqHhaNGv2oACi8OsN4pu1577dS9wL5LVuvrpyowGplBFi8OVj8z9nT6GYLVw2QvzP425pFx1lwEZLlOI4I2w64nwM3;
   public MioType0042 m$$Ww2uYlTeGR68FiItvGtsYtyKnX0MuPp3NgvDmlNSdzk2fSf9WX1sZFqhboAjEMjNqNdDyipGqBCh4RVXkVx9A205OOIEV0oT8;
   private final List m$$9oUPiYY2N8m7SDwQbwulGw3tebWNS5hXJtkdm16cGap9GNGTdis07rLv0SEFO6KsAMvFC56YHrM4ZXiQcyOFdgmT9VdsHb4xi;
   private final List m$$MHirhh7bPtY0qiZrDgmv1bO6CejEbRRy9Z3VkxnzhAe7Czzy9bVjsqQ3UVkw6W54dBivNOer1XcOtSFFlJI48H7noGxmYXnam;
   public final MioType1784 m$$mTj1yXzDfempgMy0fQQsR7WgAJHuCqMgN91KAxBfalgXf9eFeeTR8UYVWyMwvmWaJgGfN8H8fWOrbz5OiWZ8VZQMihKUAPnOh;
   public final MioType0162 m$$5xlgjPoqidTjXKu77FkZc12yVMbDUxIXVyBdGDzRUEeywTfoDQi2InqHEzWHBCEtHp5gtlONDVG6Wjp5nxGwzmReOA8gdudEp;
   private boolean m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh;
   private static int protectionSeed = -282257781;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoMineModule() {
      super(
         recoveredText$0(),
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.RED))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1()),
         MioEnum1311.COMBAT,
         recoveredText$2(),
         recoveredText$3()
      );
      AutoMineModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$9oUPiYY2N8m7SDwQbwulGw3tebWNS5hXJtkdm16cGap9GNGTdis07rLv0SEFO6KsAMvFC56YHrM4ZXiQcyOFdgmT9VdsHb4xi = new ArrayList();
      MioType0360 var10001 = new MioType0360(this);
      MioType0519 var10002 = new MioType0519(this);
      MioType1101 var10003 = new MioType1101(this);
      MioType0610 var10004 = new MioType0610(this);
      MioType1533 var10005 = new MioType1533(this);
      MioType1376 var8 = new MioType1376(this);
      MioType1770 var7 = new MioType1770(this);
      MioType1533 var6 = var10005;
      MioType0610 var5 = var10004;
      MioType1101 var4 = var10003;
      MioType0519 var3 = var10002;
      MioType0360 var2 = var10001;
      this.m$$MHirhh7bPtY0qiZrDgmv1bO6CejEbRRy9Z3VkxnzhAe7Czzy9bVjsqQ3UVkw6W54dBivNOer1XcOtSFFlJI48H7noGxmYXnam = List.of(
         var2, var3, var4, var5, var6, var7, var8
      );
      this.m$$mTj1yXzDfempgMy0fQQsR7WgAJHuCqMgN91KAxBfalgXf9eFeeTR8UYVWyMwvmWaJgGfN8H8fWOrbz5OiWZ8VZQMihKUAPnOh = new MioType1784(this);
      this.m$$5xlgjPoqidTjXKu77FkZc12yVMbDUxIXVyBdGDzRUEeywTfoDQi2InqHEzWHBCEtHp5gtlONDVG6Wjp5nxGwzmReOA8gdudEp = new MioType0162(this);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 300)
   private void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(MioType0516 var1) {
      SpeedMineModule var8 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      if (var8.isToggled()) {
         MultiTaskModule var10000 = (MultiTaskModule)NativeBridge.module(MultiTaskModule.class);
         AutoMineModule var10 = this;
         MultiTaskModule var9 = var10000;
         if (!var9.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var10)) {
            List var11 = this.m$$9oUPiYY2N8m7SDwQbwulGw3tebWNS5hXJtkdm16cGap9GNGTdis07rLv0SEFO6KsAMvFC56YHrM4ZXiQcyOFdgmT9VdsHb4xi;
            if (!var11.isEmpty()) {
               int var13 = 1263937954;
               AutoMineModule var12 = this;
               var12.m$$Gj04R7FUxZHOlIzm7FvFXtR5G2mTRvOMGwxOfSeWYboKDXFAcBIeWloQpnOm93P8Ijv3fSDaTpFjw2L7vYOKlMaVJJ9CLTeK9(var13);
               return;
            }

            MioType0206 var2 = new MioType0206();
            List var14 = this.m$$MHirhh7bPtY0qiZrDgmv1bO6CejEbRRy9Z3VkxnzhAe7Czzy9bVjsqQ3UVkw6W54dBivNOer1XcOtSFFlJI48H7noGxmYXnam;
            Iterator var3 = var14.iterator();

            while (true) {
               Iterator var15 = var3;
               if (!var15.hasNext()) {
                  int var21 = -26362788;
                  AutoMineModule var20 = this;
                  if (var20.m$$7hpP2NftVOBRgmZsMXtcmh4rFoaSEWV11OFScjT3GL6mX9KLmm48tLhPVidR8pUN9VnGtbp3QgMpEDckBZCvdw853gu1WGlWZ(var21)) {
                     int var23 = 68780749;
                     MioType0206 var22 = var2;
                     if (var22.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var23) < 1500) {
                        return;
                     }
                  }

                  int var25 = -456127308;
                  MioType0206 var24 = var2;
                  if (var24.m$$xXqeNuVZqsmT21Vx94YtjMbXwiOOEtG0rx7T33zzHGI9Zdz5Zg5qJkjwjKFubyGBSfRMf2fNyRRGBfbSoXHCl4PdngVO1myN3(var25)) {
                     SpeedMineModule var79 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
                     int var27 = -665387203;
                     SpeedMineModule var26 = var79;
                     var26.m$$HSuwQTzbZwaakePhnbbl39rICjhIREXVfnkFEGBpcfgafguZBDlXLigp1463932UUv4rYDERoLaB9Sirvbrub2tTBBqchbfgD(var27);
                     return;
                  }

                  int var29 = -106414197;
                  MioType0206 var28 = var2;
                  if (var28.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var29) == null) {
                     int var31 = 158224397;
                     MioType0206 var30 = var2;
                     if (var30.m$$0ZKFxqHvHlYAWxU6TrnvD4BnyWuuC1yGGzsPSMpB3Tx7W999ghxLbNv8XNXWG9l3X68njTXPfJMEha02F3kE0WLnuFW3x8l0f(var31) == null) {
                        return;
                     }

                     int var33 = 158224397;
                     MioType0206 var32 = var2;
                     BlockPos var77 = var32.m$$0ZKFxqHvHlYAWxU6TrnvD4BnyWuuC1yGGzsPSMpB3Tx7W999ghxLbNv8XNXWG9l3X68njTXPfJMEha02F3kE0WLnuFW3x8l0f(var33);
                     int var35 = 1199507591;
                     MioType0162 var34 = this.m$$5xlgjPoqidTjXKu77FkZc12yVMbDUxIXVyBdGDzRUEeywTfoDQi2InqHEzWHBCEtHp5gtlONDVG6Wjp5nxGwzmReOA8gdudEp;
                     if (var77.equals(var34.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var35))) {
                        return;
                     }

                     int var37 = -940030173;
                     MioType0206 var36 = var2;
                     var36.m$$rzNqCbO04Q1wSexmQoq6dhokH7DAGdnQGVrVRDb8xeii9yytFJxVk0C696U8U06C9Tn7332aqTNVgEIEXqj4kXEwaer8CAfNA(var37);
                  }

                  int var39 = -80891341;
                  AutoMineModule var38 = this;
                  if (var38.m$$WcBldmjNCYbDfl3vvS6hSzl9IqdMJcn28QHrjsW3aBjZGS5M41t9isVImuJcSJiAhqW4rpjeGAgBlGqUrntsso3e9SukN0cjw(var39)) {
                     int var41 = -347350216;
                     MioType0162 var40 = this.m$$5xlgjPoqidTjXKu77FkZc12yVMbDUxIXVyBdGDzRUEeywTfoDQi2InqHEzWHBCEtHp5gtlONDVG6Wjp5nxGwzmReOA8gdudEp;
                     if (var40.m$$nk6Numy9guEUZLDfTW0E6XkEkXSb7FMP4MNvZ7FwU3aeL5jBxMcRLEudqwE1R0jorU6I8jkqisJ31uEdyHmjpqsXviFRPdgCl(var41)) {
                        int var43 = 68780749;
                        MioType0206 var42 = var2;
                        if (var42.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var43) < 1500) {
                           return;
                        }
                     }
                  }

                  int var45 = -106414197;
                  MioType0206 var44 = var2;
                  BlockPos var75 = var44.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var45);
                  int var47 = 158224397;
                  MioType0206 var46 = var2;
                  BlockPos var76 = var46.m$$0ZKFxqHvHlYAWxU6TrnvD4BnyWuuC1yGGzsPSMpB3Tx7W999ghxLbNv8XNXWG9l3X68njTXPfJMEha02F3kE0WLnuFW3x8l0f(var47);
                  SpeedMineModule var10001 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
                  int var49 = -755079400;
                  SpeedMineModule var48 = var10001;
                  if (var75.equals(var48.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var49))) {
                     return;
                  }

                  int var52 = -1558477884;
                  BlockPos var51 = var75;
                  AutoMineModule var50 = this;
                  Direction var5 = var50.m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(var51, var52);
                  if (var5 == null) {
                     return;
                  }

                  float var6 = 0.0F;
                  int var54 = -80891341;
                  AutoMineModule var53 = this;
                  if (var53.m$$WcBldmjNCYbDfl3vvS6hSzl9IqdMJcn28QHrjsW3aBjZGS5M41t9isVImuJcSJiAhqW4rpjeGAgBlGqUrntsso3e9SukN0cjw(var54)
                     && var76 != null
                     && !var76.equals(var75)) {
                     int var56 = -347350216;
                     MioType0162 var55 = this.m$$5xlgjPoqidTjXKu77FkZc12yVMbDUxIXVyBdGDzRUEeywTfoDQi2InqHEzWHBCEtHp5gtlONDVG6Wjp5nxGwzmReOA8gdudEp;
                     if (!var55.m$$nk6Numy9guEUZLDfTW0E6XkEkXSb7FMP4MNvZ7FwU3aeL5jBxMcRLEudqwE1R0jorU6I8jkqisJ31uEdyHmjpqsXviFRPdgCl(var56)) {
                        int var58 = 229417014;
                        AutoMineModule var57 = this;
                        double var59 = var57.m$$YcBe5hG81kw8KR8tgOrlL3RGAkeQZwmenK7ZRtvBKyy5Mh1sBBppiF79moFkUTkg2LCsklFYnOg8OQlyWUdlSigYqgVZ5LzGo(var58);
                        float var7 = (float)Math.ceil(var59);
                        if (var7 > 0.0F) {
                           SpeedMineModule var78 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
                           int var62 = -1303348317;
                           SpeedMineModule var61 = var78;
                           var61.reset(var62);
                        }

                        float var67 = var7;
                        boolean var66 = false;
                        Direction var65 = var5;
                        BlockPos var64 = var76;
                        AutoMineModule var63 = this;
                        var63.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var64, var65, var66, var67);
                        int var69 = 1612811164;
                        AutoMineModule var68 = this;
                        var6 += var7 + var68.m$$pXSWomRQR767dVOVDxrOtwmAgBk9p3aJ5K23BYW7bNnEUthUZip9E5v980SVjyNvTZIps7iZeSAMmHsAAjJMLP5l7YskBwNya(var69);
                     }
                  }

                  float var74 = var6;
                  boolean var73 = true;
                  Direction var72 = var5;
                  BlockPos var71 = var75;
                  AutoMineModule var70 = this;
                  var70.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var71, var72, var73, var74);
                  return;
               }

               Iterator var16 = var3;
               MioContract0801 var4 = (MioContract0801)var16.next();
               MioContract0801 var17 = var4;
               if (var17.m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB()) {
                  MioType0206 var19 = var2;
                  MioContract0801 var18 = var4;
                  var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19);
               }
            }
         }
      }
   }

   private void m$$Gj04R7FUxZHOlIzm7FvFXtR5G2mTRvOMGwxOfSeWYboKDXFAcBIeWloQpnOm93P8Ijv3fSDaTpFjw2L7vYOKlMaVJJ9CLTeK9(int var1) {
      List var10000 = this.m$$9oUPiYY2N8m7SDwQbwulGw3tebWNS5hXJtkdm16cGap9GNGTdis07rLv0SEFO6KsAMvFC56YHrM4ZXiQcyOFdgmT9VdsHb4xi;
      Predicate<AutoMineModule.MioType0878> lambdaLocal3 = var1x -> {
         AutoMineModule.MioType0878 var2x = var1x;
         if (var2x.m$$uRBsV5T7AvDMU2vWZwSJHt2YnFzlYHoAtvKSdihkw0f2vzxk4HQ8LgZmPLeLHYY1f0eUx7tUY9TKAOd3m3RN8Cr31OzC9UVZc()) {
            AutoMineModule.MioType0878 var3x = var1x;
            BlockPos var10001 = var3x.a();
            AutoMineModule.MioType0878 var4 = var1x;
            Direction var10002 = var4.b();
            AutoMineModule.MioType0878 var5 = var1x;
            boolean var9 = var5.c();
            Direction var8 = var10002;
            BlockPos var7 = var10001;
            AutoMineModule var6 = this;
            var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8, var9);
            return true;
         } else {
            return false;
         }
      };
      List var2 = var10000;
      var2.removeIf(lambdaLocal3);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var1, Direction var2, boolean var3, float var4
   ) {
      if (var4 == 0.0F) {
         boolean var8 = var3;
         Direction var7 = var2;
         BlockPos var6 = var1;
         AutoMineModule var5 = this;
         var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7, var8);
      } else {
         List var10000 = this.m$$9oUPiYY2N8m7SDwQbwulGw3tebWNS5hXJtkdm16cGap9GNGTdis07rLv0SEFO6KsAMvFC56YHrM4ZXiQcyOFdgmT9VdsHb4xi;
         long var10006 = System.currentTimeMillis();
         int var9 = 1112014848;
         AutoMineModule.MioType0878 var11 = new AutoMineModule.MioType0878(var1, var2, var3, var10006 + (long)(50.0F * var4));
         List var10 = var10000;
         var10.add(var11);
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var1, Direction var2, boolean var3
   ) {
      MioType0042 var6 = this.m$$9NGPjSbJ12GvxyjQGZ7XEUK6TZGvrVyfySesU9Nz0j5RIYpyQdXKSE16RlJhnrOwFmUGjKlAJD3kamNXaBgY2hkBBkr5rtajV;
      Boolean var7 = (Boolean)var6.getValue();
      if (var7) {
         BlockPos var8 = var1;
         Vec3d var10000 = var8.toCenterPos();
         int var10 = 628622988;
         Vec3d var9 = var10000;
         float[] var4 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var9, var10);
         MioType0042 var11 = this.m$$kIBmNCPxpMkI7QaKfFwMzcmbWROjrogFZURHMnXT0ggsqwAaYvTtAEGaKlpryqPGWN5tKpBbln1b8EMlHxi4esv4odqFTDj5g;
         Boolean var12 = (Boolean)var11.getValue();
         if (var12) {
            MioEnum0791 var14 = MioEnum0791.X8;
            BlockPos var13 = var1;
            Vec3d var5 = MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, var14);
            if (var5 != null) {
               int var16 = 628622988;
               Vec3d var15 = var5;
               var4 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var15, var16);
            }
         }

         byte var19 = 100;
         float[] var18 = var4;
         MioType0626 var17 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
         var17.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18, var19);
      }

      SpeedMineModule.m$$zGtbJSYRrZipM5oZJHruGQSYG7p8UNheVxkZhfYmQOwYpI9E7ExvnaFtRHj2xWSPKbL9REqHbnOekHR4BTT5nMmlbYUnp8vh2 = var3;
      Direction var22 = var2;
      BlockPos var21 = var1;
      ClientPlayerInteractionManager var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      var20.attackBlock(var21, var22);
      SpeedMineModule.m$$zGtbJSYRrZipM5oZJHruGQSYG7p8UNheVxkZhfYmQOwYpI9E7ExvnaFtRHj2xWSPKbL9REqHbnOekHR4BTT5nMmlbYUnp8vh2 = false;
   }

   private Direction m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(BlockPos var1, int var2) {
      MioType0042 var4 = this.m$$zeIXz31yiemkEsCRWBuwN66mwnkFUgnBdD7TsyBbCqqRz2ni6w9CpARkDpgiFhQTEA6xbzXh2ZX1k8ery9R8IRJSnP7aoVNj5;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         BlockPos var6 = var1;
         List var3 = MioType1431.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var6);
         List var7 = var3;
         if (var7.isEmpty()) {
            return null;
         }

         List var8 = var3;
         return (Direction)var8.getFirst();
      } else {
         return Direction.UP;
      }
   }

   private boolean m$$7hpP2NftVOBRgmZsMXtcmh4rFoaSEWV11OFScjT3GL6mX9KLmm48tLhPVidR8pUN9VnGtbp3QgMpEDckBZCvdw853gu1WGlWZ(int var1) {
      int var3 = -1668235595 - (282257780 | var1) ^ var1 >>> 1;
      AutoMineModule var2 = this;
      if (var2.m$$JYAUlimNG0VMyiAcYrexHsF30oS1qQ8JRNMOQ9N5yjrPsRtBzs6zz0Q8HJFfi8xVOD6doTczGkXWlggKcN5egu633BHVX3rJS(var3)) {
         SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var5 = (-788950890 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         SpeedMineModule var4 = var10000;
         if (var4.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var5) == null) {
            int var8 = ((1920290954 + var1 >>> 15 | 1920290954 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            boolean var7 = false;
            AutoMineModule var6 = this;
            var6.m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(var7, var8);
         } else {
            SpeedMineModule var10001 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            int var10 = (-738237160 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216;
            SpeedMineModule var9 = var10001;
            BlockPos var11 = var9.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var10);
            boolean var18 = !MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var11);
            int var12 = ((496539224 + (protectionSeed - var1) >>> 6 | 496539224 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
            int var15 = Integer.reverseBytes(var12) ^ protectionSeed;
            boolean var14 = var18;
            AutoMineModule var13 = this;
            var13.m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(var14, var15);
         }
      }

      int var17 = (2140654661 + (~var1 & protectionSeed) ^ var1 >>> 3) - -1129031124;
      AutoMineModule var16 = this;
      return var16.m$$JYAUlimNG0VMyiAcYrexHsF30oS1qQ8JRNMOQ9N5yjrPsRtBzs6zz0Q8HJFfi8xVOD6doTczGkXWlggKcN5egu633BHVX3rJS(var17);
   }

   private float m$$YcBe5hG81kw8KR8tgOrlL3RGAkeQZwmenK7ZRtvBKyy5Mh1sBBppiF79moFkUTkg2LCsklFYnOg8OQlyWUdlSigYqgVZ5LzGo(int var1) {
      MioType0042 var2 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$PJsuHTodgtpIPYUpq5fnH5YHp1DzzKvM3A2mPrn9TTvJsYYZ07FaTVV6PJUuGCLUm8wgTp94TIxcsfQlh5Ls0ObGjcxlOPcIb;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         return 0.0F;
      }

      int var4 = (-1593805228 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      float var10000 = Float.intBitsToFloat(var4);
      SpeedMineModule var10001 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      int var6 = (-1758465503 ^ var1 >>> 4) - 1129031120 ^ protectionSeed & var1;
      SpeedMineModule var5 = var10001;
      MioType0557 var18 = var5.m$$UvPDosVFzbexi1DXGINbRSLS8RMzZAiHQOw1x4y5N82hueCinQWcjIFKn3mFwm48KIySKH00zhBFEIYS9vqp3sITZ2xzoieFd(var6);
      int var8 = (((-65287912 ^ var1 + 16) + 17 >>> 17 | (-65287912 ^ var1 + 16) + 17 << 15) ^ protectionSeed) - 16;
      MioType0557 var7 = var18;
      float var19 = (float)var7.m$$soWawec81hvWV7nPTtuAB0dywL8rsvleiH1pi3LBWbIn19f31JisPAWlSyZspRnbMgmaY138X76NF1X1YqULzrhMutuT4b2f8(var8);
      int var9 = (536786849 + (~var1 & protectionSeed) ^ var1 >>> 3) - -1129031124;
      float var20 = var19 / Float.intBitsToFloat(var9);
      int var10 = (int)(1066249376L ^ var1 >>> 8);
      float var13 = Float.intBitsToFloat(var10);
      float var12 = 0.0F;
      float var11 = var20;
      var10000 -= MathHelper.clamp(var11, var12, var13);
      int var14 = ((-295000785 + var1 >>> 5 | -295000785 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      var10000 *= Float.intBitsToFloat(var14);
      int var15 = (1052770814 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216;
      return var10000 + Float.intBitsToFloat(var15);
   }

   private int m$$pXSWomRQR767dVOVDxrOtwmAgBk9p3aJ5K23BYW7bNnEUthUZip9E5v980SVjyNvTZIps7iZeSAMmHsAAjJMLP5l7YskBwNya(int var1) {
      AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
      int var2 = (594855187 ^ var1 << 3) + 15674646 ^ var1;
      int var4 = Integer.reverse(var2) - protectionSeed;
      AntiCheatModule var3 = var10000;
      if (var3.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var4)) {
         MioType0042 var5 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$PJsuHTodgtpIPYUpq5fnH5YHp1DzzKvM3A2mPrn9TTvJsYYZ07FaTVV6PJUuGCLUm8wgTp94TIxcsfQlh5Ls0ObGjcxlOPcIb;
         Boolean var6 = (Boolean)var5.getValue();
         return var6 ? (505101884 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1) : -1593527868 - (282257780 | var1) ^ var1 >>> 1;
      } else {
         int var8 = (((-991127457 ^ var1 + 19) + 16 >>> 16 | (-991127457 ^ var1 + 19) + 16 << 16) ^ protectionSeed) - 19;
         AutoMineModule var7 = this;
         return var7.m$$WcBldmjNCYbDfl3vvS6hSzl9IqdMJcn28QHrjsW3aBjZGS5M41t9isVImuJcSJiAhqW4rpjeGAgBlGqUrntsso3e9SukN0cjw(var8) ? 1 : 0;
      }
   }

   public void m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(boolean var1, int var2) {
      this.m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh = var1;
   }

   public boolean m$$JYAUlimNG0VMyiAcYrexHsF30oS1qQ8JRNMOQ9N5yjrPsRtBzs6zz0Q8HJFfi8xVOD6doTczGkXWlggKcN5egu633BHVX3rJS(int var1) {
      return this.m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh;
   }

   public float m$$qWNXyvKdlQkfUm6Z0jA7Skg0TN8o7Y4VEXXTW4K8awVDUSMRefXxcKc6FN6gtfYnu9vFN3B76u6zulQrABREO9OLNLfJ2MooC(int var1) {
      MioType0042 var2 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$BLUEKo1EsZt2ZoR5uJXPa4sP9tqZHaqSe2VjjBuUPRAcbonP9VddbjGJJO1kCVhJqbF37H7MxJ5eMesoxvFk8EZUmlg9UAXpD;
      Float var3 = (Float)var2.getValue();
      return var3;
   }

   public boolean m$$WcBldmjNCYbDfl3vvS6hSzl9IqdMJcn28QHrjsW3aBjZGS5M41t9isVImuJcSJiAhqW4rpjeGAgBlGqUrntsso3e9SukN0cjw(int var1) {
      MioType0042 var2 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$mJw4MMIjo48eRllrUFq4OY1BuZz4acB4W5qCbqzktO8IVmu0pH5C1PnlXRRHVmCvUU0yNo7lb9c4mJIGKCztwu4oqXFyfhDRf;
      Boolean var3 = (Boolean)var2.getValue();
      return var3;
   }

   public boolean m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(BlockPos var1, int var2) {
      MioType0042 var3 = this.m$$vtC7PJwL4sAEs21HDYZ1bbfP5WBr3k9DjXHtKbN86B821kif9AXhfz0gJO3wb0MUc6xtqlzIqjpcMMb58nyeic2CYcX0Xd383;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4) {
         int var7 = (-311604431 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
         BlockPos var6 = var1;
         MioType1277 var5 = MioClient.m$$RnC9ZVOaz4XbgjLgTbfd4orKswfxFX4mRkAzI6XyvOz01x9lZgdTp3TCEkZBCcHk7PIy1vxmqwDqN1vR4Q9NFCi44VUdqw3hP;
         if (var5.m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(var6, var7) > 0.0F) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00fb\u0019F\u0097Q\u0019Q\u001e",
         "V\u00fc\u00d7+M\u008e#\u00f0",
         "^G\u00a9\b\u0094[\u00b2\u00f8\u00f8>",
         "n\u0016G\u00e38\u0095u\u00e3X\u0087\u0085\u00a6+\u0098[M\u0010\u00e2\u00da\u00fe\u001e\u0094\u00e0b\u00e7\u0015\u00b6\u000e\u0018a\u00a6\u001b=\u001f\u00ed\u00ca>\u00d7\u0082\"p\u000b\u00ee\u0013\u009b\u00934\u000b\u00ab\u00e8_~h.(\u00dcA\u00f2\u0094h;,(lK\u00d95 \u000b\u0080\u00e0\u009a=\u00d0\u0003Q\u00c4\u00dd\u001c\u0005B\f\u0002)\u0081\u0004{\u0005\u0088"
      };
      e = var0;
      String[] var1 = new String[4];
      f = var1;
      long[] var2 = new long[]{
         -4075687979621528225L,
         6252966498926218531L,
         9065455790782989701L,
         8500312988614598810L,
         -207498880686315133L,
         3524007791824637478L,
         1674713152273105564L,
         -3468623544680249398L,
         -5637153201319089081L,
         -4579382176692838550L,
         1699913670409403498L,
         -8263641901182131201L,
         -1355573986870607352L,
         -6905414588254202313L,
         -6745147335602794229L,
         6354608262260970113L,
         -3193366158447210669L,
         3606531470349301735L,
         8336545163313385701L,
         -604894830762036440L,
         4982895778541239794L,
         -3047223398325238765L,
         -635174471159039614L,
         -7602823340389320080L,
         -3306708743916988414L,
         5411665654024114229L,
         4088443329929927418L,
         7729529484470202658L,
         -6592703303635938812L,
         -5740700794575118786L,
         378835687759004425L,
         1663713327546000130L,
         -5161220977310739203L,
         7935797638647280643L,
         871162593876072362L,
         6538282743965534517L,
         -6399215052780720577L,
         5418070223339782657L,
         -1177173008388653302L,
         -4956167544949509345L,
         -2423186219418736311L,
         -7287751040638228617L,
         -7630060052065444583L,
         -2789136281323923869L,
         8849173505666862173L,
         -7838370812746262332L,
         4324443768887065743L,
         2246993961365928669L,
         -2267703582897849506L,
         374516301027844989L,
         1953130638617636073L,
         5020548048904336813L,
         2199092514489319233L,
         3353314589614131027L,
         5402452498140283421L,
         4987844405312714913L,
         -3539972210875517076L,
         -3249804071340063419L,
         2151444449754971481L,
         -1395682978266030688L,
         7582456772480916640L,
         -8006138958061297468L,
         9166502611966050893L,
         -4997530978672946337L,
         -5752200927671467552L,
         3050986771552462108L,
         1344534531297463442L,
         -4779726772788255331L,
         -5966300398125923714L,
         3242926679928970535L,
         -1902689669368039888L,
         395421848441702453L,
         1472146878937214467L,
         3005639642738359471L,
         -7488044938987767584L,
         4950604334425925490L,
         2164894735365933960L,
         -5969631853656855144L,
         -1077770533077588328L,
         -2022640834295764176L,
         4249366689446457038L,
         -1096696902620756282L,
         1880986536881379657L,
         4556204499738981125L,
         1585849865187209759L,
         -8072638526808174072L,
         4687238597704220535L,
         4544438932682484413L,
         2937671340780967515L,
         5331382397075801074L,
         -7540887100226546434L,
         2354244776631138852L,
         3655443825379002867L,
         3404514858783555553L,
         1650384548913386067L,
         2184211535602296247L,
         3614058245827171300L,
         -1310243781264255221L,
         9186755175344979015L,
         6872845765400508148L,
         7210385828755682818L,
         1240214088170971072L,
         7113477436257883696L,
         4057656527420297338L,
         -4659352930431367613L,
         1434877477577429274L,
         9149513798581345497L,
         -8241296866831571555L,
         5241136139618009430L,
         -642286341059963867L,
         7568069629347736244L
      };
      g = var2;
      Integer[] var3 = new Integer[111];
      h = var3;
      long[] var4 = new long[]{
         5885311287051500987L,
         8358466045762122582L,
         2029155825227031958L,
         8290087017700596238L,
         2608510174681866010L,
         7568143548924315530L,
         6085222699509751206L,
         6601369008698434309L
      };
      i = var4;
      Long[] var5 = new Long[8];
      j = var5;
      Object[] var6 = new Object[]{
         "E+\u0010\bCNK\"W\u0000DU\u0006#\u001aA\u007fEI\u001es6IEA\u000bo\u0001\u0012wK7\b\u0007_kE\u0001\f\u0000Op\u001b;f\u0001mNx\u001er\u0003\u001dD{'\u000e5\u001f`G9d\u0011@\u0011{\u001fk&M\u0013z!\t\fOuX}f\u000eDdl\u001f\u0006\u0002][L6\f\u000eaM\u0010\u0006z6\\y\\%Q\"\u001a\u0019@\u007f\n(`\u0005Ej\u001a1bxK\u0014\u000b\u000b~OA&U\u0004BH]\bg4GeZ\u001aXQOT\u001a\n}4^eF>_\u0015]`k)s\u0014\u0019H\\;dU_\u0010_-d\\}Le\rg/\u001ar\\yK\f}CM\u0001m\u001c{yy\u001cS+IJr=s\n{U{(H\u0016\u001d\u0016f\fW(",
         boolean.class,
         "\b;}\u0003Dp\u00062:\u000bCkK3wJx{\u0004\u000e\u001e=N{\f\u001b\u0002\n\u0015I\u0006'e\fXU\b\u0011a\u000bHNV+\u000b\njp5\u000e\u001f\b\u001az67c>\u0018^\n)\t\u001aG/6\u000f\u0006-J-71d\u0007HK\u0015m\u000b\u0005CZ!\u000fk\tZe\u0001&a\u0005fs]\u0016\u0017=[G\u00115<)\u001d'\rog#g",
         "bX[y?DbXL%3Kx\u0013L;3^\u007fb\u001dda\u0015",
         "\u0019q\u0010p\u0004(\u0019q\u0007,\b'\u0003:\u00072\b2\u0004KVm\\q",
         void.class,
         "h[\u007fIIbfR8ANy+Su\u0000J:]lheb\u007fD_%g\u0016X2\ncjG=Oq)^P\\CD\"\u001cF?7i`bdCcy\u000blD\u007fO{6p\u0017G2V\u001apdwIx+LGe5w'KIGW\taUBh5hikAa`D\u0003\u0014\u0011gR\f\u001diHx0\r\"]q",
         int.class,
         float.class,
         "ek\u000becWnd\u001a*\u000fT`f\u0018e#",
         "\f;\u0006W\u0018?\u00022A_\u001f$O3\f\u001eA\u0007/\u0004\\`B1$4\u0011MBiSl@Q=*\u000b.|t'?R\u001b`}9 \u00139[t\u00029\u0018\u0013dY\u0018\u001d;.CO+>Y6\u0018IE8%2\u001ak\u0010\u0005\u0015\nn\u000e0;.=LJ7b;\rp\u007f)\u0000(\u0006\u0011|8\u001b.f\u001e]\u0000(\f1Os\u0015",
         "5\u0003OBz1>\f^\r\u001b?5\u0007ZW",
         "=\u001a#I'\u00136\u00152\u0006O\u00138\u001a!",
         "hfF\u000fn\u0012fo\u0001\u0007i\t+nLFRI0L\u001e0F/Cu,\u0000}KgY!%p$qG8\u0003l96b\u0005\u0018U\u00132k\\#fHfq\f m)RS^\tw\u001bh5\u0004\u0001e\u001111\u0010S_$I2\u001c+C\u00107D#70%WEY\u0006\u007f\u0015|I//2\tjb,SH$pO\u0006%W",
         "eDmq\u0016gkM*y\u0011|&Lg85PEf\u0011X+Eih'KK\u007f~u6F%{<p&KGY\\F\tk4}jQ4-'~kR4EMK`\u0013\u0005Z\tInY\u0004]\fnIVu*=JQh7nL0|k\u001au\u001eACt\u0016X=GLx\u0002r*bBE4IIKL\u0013ql1",
         "\u001d/\u0017R_k\u001d/\u0000\u000eSd\u0007d\u0000\u0010Sq\u0000\u0015PI\u00010",
         long.class,
         "\r?\u0005\u0012~\u0013\u00036B\u001ay\bN7\u000f[|\u0017'i\u001a\n]\u0013R5\u0019\f^\u0010\u0004\u0013E\u0013y\u001a-5f*_(X6`7/:\u0017;z4{?X*cI\\\u0010\u001a\u0013a<U\u0017-\u001cXFC\r\u0015)e\u0019Q\u0015\u0006lB\u0015@&V,F\t`\u0012\u00183j\u0012f\u0012:+E7D2\u0002nZ\u0006d+22J,P",
         "5 \u0014eL\u0014;)SmK\u000fv(\u001e,w\u00109&Tm\u0014\u001dh1\f?V\u0001\u0013\u000b{_F7\b\b[q\u001c\u00101\u0014S\\h1\twkPb#1.Weg\u0016 \"Odj\t\u0001\"xOh\u0016\u0002<\u000fEJ4\u001c\u0017wn\u0015\t(/_:\u0015\u001e\u001e\n\tkF!\u0012vKrJ8\u0015usjg\u0003\u0014#YGp",
         "\b\u000b+\\!x\b\u000b<\u0000-w\u0012@<\u001e-b\u00151mF\u007f",
         "/d1\u0007sZ/d&[\u007fU5/&E\u007f@2^s\u001a(",
         "\u0018\bg^&'\u0016\u0001 V!<[\u0000m\u0017\u0002}\u000f+\u0001d\u007f\u001a\"\">U\u000b\u0004\u001bXpZ\u0000\u000f:Y\u000bj7\u001d6Z'W\u0000{\rX9T+/L\u0000\r{\u0002\f\u001d\u000e\u000bB\u001fz=\u0003:B5.\u00108}[x\u00027\u001a\u001eU'\u0012F\f\u0006\u0001\u001b\u000b@\u000e(p\n%8\u0018\rp\u0001q\u001f\u0003\u0001_9\u0001$%\u001fX\n",
         "\u0014\u0013",
         "+(",
         "\u0010=|\t\u0015O\u001b2mFrM\u000e9m\rI",
         "T\u001d\u0002!kHZ\u0014E)lS\u0017\u0015\bhV\u001fM?}\u0003nI\b1\u001e/XUn9[*x@K\u0013\u0014%Ml\u000f/\u00158Js`\te9QhN?b\u001fXuR9\u0015\u0006ZK~\u0002`\u0018QE\u0000\u000fC~f^A*O51Qj9D?G\u001fW\u001eT\nGV[\u0013z.n\u0017j4\u001f*RIh\tG\u0015V",
         "{K\u0015B\u0002-pD\u0004\r\u007f8b^\u0006N",
         "9|*\u001dQS't0R3O i",
         "\u0003\u0010[PjV\r\u0019\u001cXmM@\u0018Q\u0019lN\u0016\u0002M\r1c\u0005=\u0006SFI\u0016\u0019\u0003E7K\u001aM\u0016~Mv\u001440tw|\r\u0019\u0013Dz[,\u0017-\nj\b\r\u001a\u001aW`W\u001fE\u0018xA\b\\\u00184QGW_\u001e3\tHX>\u001b\u0000NqN!=7\u007fhs\u000f EI1q_L\u0007Xyn\u0016\u000f\u001eqp",
         "e:-N\"mk3jF%v&2'\u0007\u000eA\u007f\u001afO\u00004G2F\u0010'Eg;RE\u0005:>\u0018gH2SzhtW~lj,ku\u0002GF9ed\tMJhvI\tMP\u001bdI*Q{>Wd\nUM(j\u001b\u0006KY=hb\u00015:8ku}[|\u000fIO,d<\n4n\u0007g\\fFn\n",
         "\u0010\f'A<c\u000e\u0004=\u000e[b\u001f\u001f0T}d",
         "~p^(.+py\u0019 )0=xTas0u~?+?>Xa%\u0002\u0014\u0001xr\u00055\r'JG\u001b\u00115>Xw2u\n\u0015j'>\u0006r-|W=w\u0002,D \u001c\u0000\u0011\fTy:&\u0015!ar\u001ct\u0014+BG5)2/pA\u0007\n\u000fq #\u00016\n\u000eQEB-\u0011\u000b`zA=\u001e\u0015\\S\",\u000f",
         "AxGW;FOq\u0000_<]\u0002pM\u001e\u0013y\u001f,+|:K~%'\u007fbJBJ\u0010R<\u001aY$\u001dv\u0005J`q\u000bh6E\u0019u\"\f(gBq\rBf}or\u000bHg\u001fgr\u0011^<BdP'h<\\\u0014(\u0018]\u0018\u001cOV^jg\u0019]N^p\u0011Y\u0014\\\u0006{\u0000Zti\u0004y7\u001d\u001bqQl\n",
         "-\b\u0000\u001a_<#\u0001G\u0012X'n\u0000\nS\u0000>\u000eY\u001a\u0016\u007f\u0007%\u001ah\u001d\u000f>w\u001c~?d\u0007\u000bZE\u0006\u000f+24WCa&:!\\ X\u00076U~\u0011{\nw,yB^\u0017:\fT\u0004Z\u00000&o2p8xX~\u001f|c\r\b\u007f.|\u0016\u0011\u0005]\u000f\u000f\u0018.^E-lc\u0002\u0018v.a\u0004.\bc\u001a}",
         "J!/'\"SA.>hA^T(",
         double.class,
         "z\u0016u<~ht\u001f24ys9\u001e\u007fuE\u007fA\u0019\u00194Yvg \u0003`U}~*\u00177sFx\u0015\u0011\u0002\u007f6f\u0007\u0015&&SU\"j\u001eA\u007ftK\u001c\u0004RqeA#\u0000$@s\u00141+b2V\u001b\u0014aUPv #?aU\\\u000b78o5\\?\u00112Nm~\u0002#!\\cR\u0007\t\u0006[oN;7\u0016f",
         "Vp\u001c2wgXy[:p|\u0015x\u0016{NKIcx\u000b{Ks Q1s;uFYn_Zlfq,WiNct5hQpEY\u0016wgAfX5W\\iP\\/n{SE\u0002\u000fr[AEj\u0016hB_]k\u0006Q|B]\u0005\u001cYEMyW\u001cHQ\b&[\u0014Qa|C\u0005hN{l[}4(",
         "Qb)c~)Oj3,6)U`+k?2\u0015S-g45Xb+g",
         "k-2ea\u0001`l8e\u001f\u0016,0\u0002ZN\u0018R!8Fy\u0012`\u007f7z~\u000eNM\u0007\u007fS\t\\rbwbILW\u0007fS\u0015xu&eV8oY'!~\u000f}Nfg&\fkNoEz6KM\u001c\"D\u000f?a?Eu\u001eGG/CO*Zy\u0018q|!{Y9Cc(nb%% 5J}\u001b\u001a%\u0012~,fq\u007fIq`^qb\u0014d\"8s\u007f\u0001j\u001c2{#\nd{fpe\u0014\u0000",
         "\u0005L/+\rJ\u0013\u0017<AP\bNo\u0013*lT^\u0017.\u0019QH\u0007b1\u007fK\u0019\u001dj 9E\u007f\u000f\u0019\n-\fU\u0000G\u0002\u0004W@\\T\u0014~J^%t|pgC\u001fb&\u0010\u007fT(d\fzh\u001f3A\u0013<yY(x\u0006\u001aKa$d\u0012/{b\u0005\u0019%*yBS\u001av\u001b\\Z\u0001H\u0010\u001dW\u001b'}L8YO\u000f_0.YGb",
         ":\r\u00169>k:WBoX\u007f&FVl>h\u0007]Il\u001du?XMzX~\"N\u001292jk\u0004@\u0001",
         "|%\u0001w\u0015\u001eu6[}+\u0001r'@\u0010\u0014\u001c~hQ.I\u001f~,<",
         "m,\u0004\\)\u000fc4\u0001RT\u000f`9`S/\u000738^\u000e,\u0007wU\u0019\u0000?\u000bu)\u000f\u00007f",
         "hLe#u+1\u0002j?\u000b8>@F9w\"\u0004[B<l0$<0(`8([4bs0X\u0001q&`92W}64Y",
         "n?9\u000e{V~a5\u001b\u001cZ\"s\u0001$!m^;+9 ah\u000f80,E?:\u000b\b bg\r6\u0004PeT/6\u0018PYL\u0005\u001e\u001drD126$eQj\u000ed\u001azd0\u000f:<FEac\u0004\u001dNq`?\u0017_D\u0002ba\u0010\u0000!a^\u0015#\r|tH2#-f{U8\u0019,u\u000fd\u000f;b Oe>+\u0005$\u0005v6[\u001bpTc&'\rp\\\u000e",
         "m.DP@W7,DR*;J2*=K\u0002a)F6\u0017Pp\n$(\u00150W-\u001f\u0017OQ3\n\u001c\u001e[QW\nA\fc2\u007f\u0014+QU0G\u0007\u0012\u0007W\rLt\u0011Pd\u0004@-4\u0016f\u0013W%&0r\u0012Q\u001aJ&n\fNu\u0019\u0016X\u00072\t\u001c1z/`s*7j\u0002D\r\u000bUj\u0019n\u0006;l@\u0010|tC\u0006TY6&{PZ\u0002o:\u001cT\u0010\u0011gJ",
         "PcGF3bF8T,n \u001bVXC``\u0007TaoSqK7Ik@5s9t\u0014e6\u000fs{@Zfi0DJ;mjU\u001awtcPk~k`EIrAcQh\u000eFCVO3uhGM:0|1]B4rTq\u0015hEuf6x~40~MuOgAg2Ik2PsN$\u0016jr\u00071OL1}K\t",
         "9F@u#\u000foA\u001b?\u001f\t,\to''PZ\u001an\u0018o>@bD\u0004m\t?k^\u000bO\u0010Z\u0018o\u007fz0Z[g\u0000P\u0013pbN\u001er3QOG\u0006S<NlK\u000f^\u0001_AG\u001cg\nG@\u0011~G\\AG^~q7LL|=Q\u000e\u007f\u001fdza=GfD\u0000v2Bg\u0011\u000e[0mf\u0011E#\u001ckDP\"'VxL ~g\u000e9\u001b\\%~\fb%",
         "U\rK\u0000T\u000f\u0003\n\u0010Jh\t@B\u0014P\u00104V(EL6+&4DU:\u0017)>W[\r\fP\u0014eW\u00017!1u\tQ+\"5@R4W#*\u0015U8]/*NUT\\\u0010*Kh6\r\u00004\u001bH5*]0M\u007f\u0014\u0006\u0014Ur_-\u0014!\"@S\">'\u0010GOXQW\u0001V\t7#\b1y0T\u001c\u0007\u000f[WPV\u0014\u0007+I\u0004\u0007\u0001\u0017W_\u0004\u000fl",
         "}\u0011\u0004X\u0014\ns\t\u0001Vi\u0004rh_\u0013\b\\qV\u0002\u0010\b\u0018\u001cW\u001b\tV\u000e\"\n\u0018\t\u0012c#\u0013\u0001W\u0004]~\u0010\u0001\u0013i\\g\t_\u0005W\u0001d\t\u001bhV\u0018}W\rV\u000b\u001b}\u0013`W\u0012\u0002#\u0005^\n\u0011\u0002gh_\u0013\b\\qV\u0002\u0010\b\u0018\u001c\t\u0019\fY\u001eu\u0007\u0001\tWc",
         "^J0K\f\u0003H\u0011#!QA\u0015]\tkO3\u0004|lhJ!|}i_k?F{\u0011aHWhF\u001dSP<yG\u001a]J.bL2AW\u0012\u0001Ni_F\u001dZ\u001c\u0013x\u0004)Vr6yp\u0000}`\u0002p\r\u0003\u0001M\u000eQ\u000b\u0011dqb}w$~LhD\u000f7\u007f\u0010\u0018[\u000fT~R\u0018\u0010i3kKSXX\u0006TY/NX\u000e9",
         "2)T\u0005c\u001fnt\n\u0019\u0005\u00108r\u0000}b\u0011jq[\u0004z\u00021xd\u001aoD7,\u001d\u0002|\u001f>\u0013",
         "\u0017'W\u0007<pHtBJP-]eMa:61-Nd9\u0016#\u001b\u0004J\u0015q?\u0012@]!*\u0010\u000fzw\n$I2C\u0006h2\f.\u0002|\u0011rJ.n|:u2;Ny**\u0000\u0012{Jku\u001b\u0011UW\u0014\u0011\u000e-D^/\n,7M{\u00136:5dB9u\u0011#se\f96\u0005Bajp/5f:l8\u001a(L]hr\t <\u0006 #\u00109[\u0002j0\u0018I",
         "N 8I`<@8=G\u001d4S4&\u0010a2UY?\u000b 2\u0011 6\u0018z8/",
         "\u0004\nDNdGP\f[K\u001cPV\u0016d\u001exBVj\u0005\f}\u0000VTX\u000f}D;",
         ">0\u0002\\>14}P@\u0007-jlVbI\u0014*,p\u0003h\u0017\u000f p\t7\n\u0003\u0019ddE\u0001!%Y@c9)\t\tqx\u0010~0gg`\u000b!\u001a\u0005I>2<~sR]7\u0005+BEar\"\u001fGF>*\u0014\u0011\u0001Y>9\f8rsEs&;vCG\u0003\u001b8tdX\u000bv{a\u0003l5|\rp8by8}[\b=\"/!9Ak#+9EWk+F",
         "O{\\\u001aD8Pa\u001c\u0001y>\u000e*D\u0005>*DjH1+\u0018\u001f[v\u0006Bf`?U\u001a\u001c$\u001b|\u0014\u0011'\u0014\u0012cI?D\u001e\\<z;;\u0011pJd&A\u001fsXo]\u0017a\\?\u0014\b 5O9\u001f\u000b+=K>iZ6\u001cE~[-@\t{~y\u0018\u0012\u0016o;j\f\b9BbX\u00109 gA\u001aa\u0015:\u001e\u007f@\u0006A1Xa$]\t0CvCYC#K\u0006KX@:P<\u001e\u001f\u00144\"",
         "lw\u001c~Ut59\u0013b+h8`\u001cyuo8z\u0018\u0005\u0016{\"l\u0015o@w28u",
         "7=q\n4zmf~F\ft` o]`F1b2\u0007<\u0011a=3Chv56u]\f",
         "w,a\n\bNg1=\b6\u0015s!`\u000eZ''`;W\rp# ~\u0002V\u001au,nV6Mc#k\t\\\u001bo3?i\u000b\r`6`\u0003]\u0001pb\u0000TK\u000eu=j\u0002G\u001e!]",
         "\u001fQbMr\u0014\u0016B8GL\r\u0015X\u0019G<\u0011|Z3A!\u0014\u0000L3IL",
         "\u001c%,`\f*F',bfr\u0004$N!9R\u0002}K\u0016:M<(t\u0011\bH.<}%:X#\u001dr\u0000\u0014M\u0016\u0006I\u0004%LF\u000evm\nw2+j\u0002\u0004t@&(\u001d9KG\u0006,\u0016;w\u001byx\u001a\bD$-/\u0004[o5?m._(1*W\u0011\u0002[\u0005<L.\n~>\u001a]\u0011\u001cn\u0004%a\\Yo\u001e~~b\u0004l\u001e:\u0013g\u001evF\u007fo<\u0007t\u001dA",
         "K\bH\u0001\u0010%D\nI\u0015~yV[\u0003\t!u\u0005\u001a\u0013^G|\u0004(&Q\u0018D&\u000b\u0005'4$\u0016\u0006\u0007*Nf\u0001\t\u001c\u0003\u001f\\C\u000f\u0019U:V%\u001d9\bG-\u0014LA,\u001fg\">'\n%m(\f\u00004\u0018v?\u0018\u001d\u0007/%AG(Q@Z4N(W/e'3\n\u0014\u001eY\u0007\u000b\u00052Bv@\u0019HnBl\u0011\u0016\b\tF&\u0002\u001ex\u0004\u0007nDO\u0012\u0010N$\u0016w",
         "#K\u001d\u001b;w<Q]\u0000\u0006qb\u001a9 W\u007f\u001c\u000b\u0003<`u.U\f\u0000gi\u0000g<\u0005Jn\u0012XY\r{.\u0002}<\u001cJr6_\u001d\u001fO_!s\u001c[gh3d]\u001d?k%dT?cQ\u0005g'X]hqK\u0004?ly\tm\u00149VM\u0014S#\u000beF5s\u00029zO H\u001e_9R\u0004W `i-wW\u0017Z<j#Ye\\v\u007f/F\u0002X<l'6^\u0018d-pJ\u0005\u0001fvN",
         "38-w\u0015Cij.zm].~k_\\go07d+xM\u0011jE)Dljh^\tx>\u0016\u00158'\u0006};+t\\vA\u000eiU5\u0006n \u000b;7v8+\u0000F+yL#\u0018d&\b|\u001c.C\rtE#(e7Ur\nh\\\f\u0007f\b\u001dD\u0002Fp\u000e\"`(\u0007{7\u0018z4bl\u0012\u0010\u0005QHi3\"bU\u0002z;R?\fF2j9eWI~R",
         "\u0006~([e\u0019ZwhQT\fN0uUj/\u001fyb\u0007;\u0014/AAr\u0018\u0007>C+{j9\u0001Qpf\u000f\u0003]RVnh,$bA\t\u001a\u0016?'z[\u0010T\u0000Vcs?3&QnZ-\u0016/%I\u000e6\u000e\u0018A-wd\u000b\u0001erM\u0016R[a^Z%)\u0007~kO/9\u001c}]l\f\u0005\rWw6h\u0019\t}cQlS\u001au\u0013O8\u0002\u000feoY8\nb",
         "\u0019\\y\u007f\u000brO[\"57t\f\u0013[\u001e~LD^|\tx)~zh.~zqEt?wjn\u0004!(l(Yf)\rmWex@~q,Q]c\u0017LK\\uk4\tcR\u0007@\u007fwSnQx\u007fGOgs'#PMKMV,gNDPv\f\\W\u001dRv2\t*\u001buY\u0011g*Z}BO\u000baK^i(\u000f+XV\u00196[zMFe [r ",
         "Otk>[\u001b\b.=c=\u0001\u001b8\n\u001cl\u000fe)0\u0000[\u0005Ww?<\\\u0019yE\u000f9q\u001ekzj1@^{_\u000f q\u0002O}.#t/XQ/g\\\u0018JFn!\u0004\u001b\\Fg\u0003X!|E\u0014df\u0018\bi7\u0003W\tpO'\u0005m=mq\u00107^6LQ1\u0005A?Yj-c\u0002\"}u\u0013\\[\n\\):d\u0004YIdVgE\u0006\u000e**<\\\u0004U\u0014",
         "c\u0012su m5\u0015(?\u001ckv]Z\u0000Z1c+m<QA1.}\u0017qUa\u0013n\"}Qg\u0003]zGl!\u001e]?l0+\u0001Vuyq\u000b\u000fo;LT8\u0014Y&,>\u0011K]9wP\n*y.`L',k `w\u0004\fA9Fu4\u0000N(\"O:@R{sg\u001f\u001cz,VC\u001f\u0001*Eeb1\u001cj9sb9q/5wo*\u0016+\u007fdgZJk'%0&\u0011r%~\u000e",
         "u soq\u000fyd~~K\u0015e3vZ6\r-F,k\u0006\u0002 $i%p\u001f\u0017fnKt+\u0006DJ.\u0019-\u0017vqu6M#]`G\u0015I\fNpG\u0016\u001d&[,U\u0002@%dK,\u001bM\bV,u\u000f\u000b\u0018Z\\.q\u0014\u0013|o%\u0002=\t\u007fmp\u00073;x+(\u00014\u0014scs\u000f9\u000eYb\u0015q\u00117/*~+J8c\u0012);\u001b(ou-q\b \u001f/h5\u001b)uyd%OI",
         "\u0012D*)\t|\u001c\\/'to\u001eX)g\u0019T\u001d=7\u007f\tj\u0018_2}\u0005dsD\"r\u0019l\u000fR\"zt",
         "HjH\u001f&\u001e\u001em\u0013U\u001a\u0018]%zFH\u0016\u001afcf D2FoFVAHmfpQ\u0014-9l\u0017AMIDwnc\u0016;fyN%>\u0016bfnVE\u00004\u0017Ae\u0013\t`\u0017K^%?NY\u001fW=\u0011Boj+\u0013*W\u0017Wk\u001bO0QJg%6pVAx/@gNtu\u00062UN/ \u001c\u000f9\u0010DzG\u0000u(\u0013j\u0016\u0010yO\u0017 \u0005\u0018\t\u0013Az\u0007\u001fsZ\u0013$\u0011q",
         "m\u0003]\u0004R\"1\n\u001d\u000ec7%M\u001c%8\u0010C\u0018;4\\ho[>\u000b?([\u001fW5\u0019(8#\t$\u00001i\u0003\u0005()lo'^S\u0012\u0014`0?/:\u001cD%<\b\u001c*p\u0003\t\u0019\u0006;X=$P#0r-\u001b*:\u000bp\u000e+Y/jg\u001a\\)$\u0003B+=\u0017\u0002\u0003y0\u0004 $)o\u0011?i_\"b\u0000\u0016\u000e[hq\bfS\u0002,9Y\r\tY#ua",
         "#\u00175x%\u0006(V?x[\u0011d\n |:\u0010$a8j\u0019\n\rj\u001dz?\u0004$l\u001di\u00023\u001a\u0016dW\u001161t\u0013m7*0g>7e(\u0004m>y 45x\u0015I\u0015E\u0012B\u0007B\u0017/rx\u0012Y9\u0006\u0010E\u0002d\u0016I0F\u001d;\t\u00134d7>\u0017/6b\u0017V\u001b>\u000e[\u0018W1\u001b*L0\u0007a\u00156\u0016al;N9ZY~7\u001f%_%h7\u0017H",
         "\u0017h\"4\u0001mH35hc<\t\u0005;f\f9\u001f5\\p\u000f6\u001f  f\u000f>r",
         " p\u0018Q`az\"\u001b\\\u0018`|a\n_\u0018&aq\u0006S\u007f\"+b\u000e##bs#Y_x{qxg",
         "gv\u0001XUl=$\u0002U-rz0#Tu[1g d_};l\u001f\u0013aG\u0019]8@wL\u0012GNphe\u0004U\u001fjtP)%\u000e\u0016\\*\u0010,DJPz\u001d}\u0018sr|4]0iK,3R\u0001O\u0011'\u0015]\u000fqnWn$\fJgY\u001b]/q\u001ci/dEQlK\u0004&\u000eXJv;R\u0012*\u0011g=}\u000eM\u0015-.u~\u001bR'9rG\u0014P&-\u001c",
         "WxjJS\u001b\b+\u007f\u0007?F\u001d:q'FNwk_%FXTJ;NaS\u0000*P\u000b]f[F~\u0016xd|jNOES\u000eJ:LMQqY@FmOC+S\u0018\u0002Zsuc\b]`\u007fkk\u0006pijx[2Q\u0019_Pp-el{xk,Xsq]eKgOWy_0\u0006F@P:w\u0003SZwq\u0010\u0007\u0019I\u007f\u0001\u000eSH\\o}\u0018S@1",
         "F\u0017N(rU@\u0007](JHK\u0000N81_&BS)+BAF\u0019:#2\u001a\u000eH#:U\u001eD[+J",
         "\u0007OP,\naQH\u000bf6g\u0012\u0000HLm]YIjEl=\u0000\u0013\\Bq\\r\\J[J}[e_VU3F\u0017Y^\u000bA\u0004\u0017zMi=TjVQk~^qb}N3s\u0011N-\u0006:erRmp|b~qdM=_~]G\u007fG[lKU\u007f`|itD\u000bf\u0001}K\u007f|}x]Y\u001c\nrUM@{\u000e8FE0 Fi_\\W$\fzW,",
         "beyH3O4b\"\u0002\u000fIw*F\u0013EH7c{>D}1Jw\u001c4R%]'\u0018T^?7X\u0001ci\u0019m\u007fB?u\u001b|{\u0003P\u00172L{*@wfC%As\u001d:}G9jQ\u0019mB:ne;\u007fFDuT9kV1`f?I`%uJ'}b\u001f4Aj]d\u001bI\u00140dfx3\\0gi\u001f7\u0016#o\u0019\u0001cG6\u007fe\u0017cO[",
         "v;\u0007E&X1aQ\u0018@B\"wzV\u001eh``\\b\u0011zp$[Z\u0010Js\u0003SB)K2\u000bvD)\u0019cg{`1GkcB[\tJH \u0006A;yd&f}=\u0017L\u0002CI\fnO\u0000\u0002f0K|4tN0`?\u0019ucp\u001fM\"k\u001d8@_\u001fc\u001e2bm6J\u001c.zE\u0005p'9Ke6C[/Km[",
         "0Ky@\u001c46[j@$)=\\yP_>\u001aShG_SlR\u007fKT4h\u0018lC$o IuZCkjZ}*",
         "z/eZ\\v,(>\u0010`po`Y*1~\u0011qc6\u0006t#/l\n\u0001h\r\u001d\\\u000f,o\u001f\"9\u0007\u001d/\u000f\u0007\\\u0016,s;%}\u0015)^,\t|Q\u0001i>\u001e=\u0017Yj(\u001e45\u0005P\b\u001dGR;i|1d5\nx\u0004\u0017t30L\u0019)C\u0001\u0003G8\tb3\u001cN-2~U_S\t-@jZt=|=\u0001\u0000/20\u0005Q\u000eu9\"\u007f\u0018\\+/L|\u0006\u000bx:0j\u0006\u0003\u0015~1{\u0001\u0000\u007f(=kU`.;.<T\u001cu\",gj",
         "Mj&N\u000b\u0000\u001293\u0003g]\u0007(7\u0001!A`n\nK[a\u0012{\u0016\u001e\u0017]rc4M\u000bXLg\rL+qdh+*(fQZ\u0017?\r\b[i,\u0012VIZx\u00031\u0017fH<\u0006MV\u0006v4\u0010KYs\u001aX+L\\\u0003\u0011m4/!fDI\f>7AI8.#*GBi7C,qEB\u0004s[H@e=\u0014_\u0002SmMH\u001fZ\u0012:1\u0013\u0006XI\u0004",
         "\u0003JUep\u0005\u0002[N|\n\rZBUtc\u0001cLUdggDIZts\u001bRIR\u0019",
         "+\u001c!*e-%\u0004$$\u0018+'\u0019\u000b{b?6ezay{'['by?J",
         "[[EA\u0003\u0001IQHKa\u0003[F\u0018\u001c\r1\f\u000bACa\\WDHC\n\u0006\fK\u0004{Z\bV@\u0016\u0001\u0013Z\bVx\u0002\r\r[C\u0004\u0014\r\u00056",
         "\\\u00185Y16\n\u001fn\u0013\r0IW\u0004\u0002G8X\u001b\u001aY46\u001aK\u00163=)\n</\rIn?4\u001c\n`\f7\u00040\u0004k\u0016Z)\u000f\u0015s\u001f&\n$TH5\\\u0000\u001f#u-\u00045jXh2+\u0018\b5n:_?\u001e\u0012n1+*3.be\"\"1\u0018R\b\t\u001f\u000e\bb\u0004\u001c\u0014\u000b;0\u0011\u001742i1%\u000e\u001a%\u000e5o\u001d\u0012UTp+\u000e\u001b?\u0002|;Z{",
         "\u0000\u0002jz)%_Q\u007f7ExJ@{\u000b\u001e_,\u0015\\\u001az'\u0000VY%\u0019g4\u00120\u001b?gW.n\n&~\u0006\u000eb\u0006\u000f#\u0000*9}4[\u000f=X\u0001\u001cS+([&:e\u001f\u000en7 t70C~\u0005\u007f\u001d |\u0004\u001cD\u001f\u0003Lw\t%\b\u0017;\u0007\u0002L-&Z9$L\u0016=c\u000e\u0002f\u0000\u001cXGym\r\rq }'\u001e\u0005\u0001}$cVTj'\u007fl\u001al",
         "\u0013\u0014qA\u001amE\u0013*\u000b&k\u0006[M1wexJw-@oJ\u0014x\u0011Gsd&H\u0014jtv\u0019-\u001c[4f<H\rjhR\u001ei\u000eoEE2hJGrW%)\f\u001fqA% .CKa&SI}r\u0015\np.Lcm,`(vWp\u0012W\u001aE\\Q2v(ZUD\tjN\u0019H`\u0016Tq\u001coTG)\u001aF4[\u000b\u0011JHnP\u0019k\u0003\u001a0Fwh\u001dMcS\u000b~\u001dE\u000e\u0011\u000fsH\u0018rJ\u0016q\u0013&",
         "]V\u0012\u0000moSN\u0017\u000e\u0010gGb\u0013Hlw<V\u001a[}\u007f@@\u001aS\u0010",
         "A\u0017g>G1]U=:&o\u000e\u0003n\u0016jr\u001c\u0011d#WS~CG\r@zl\u007fz0_N\u0019^P1gS{FC4B5gLL:\u001aG\u001ds=jIVzr:\u0018zCdJM*G7As;\u001dm{\u001ckO>gL@_?kDGgTz8xVka<jax\u001a\u0017}loLnH\\S\u001ck\\\u001f88F0SS\u00002_n\u0012Ri<Gk\u001c/",
         ")G#Pj\u000es\u0015 ]\u0012\u00104\u0001\u001cyo\nAq.H@\nqD?OJ\u0015~G6F)Dbl\u0017@r4B`\f||\u0013{c\u0011mX\rsC3K|\u001ae\u007f\u0016nv%\\L3Z+I&\u0016m\u0019((ES`XC9Uw;f{?)v=Xl\u001fbP6\u0018n)Rg%Ir\u001fvB\u0010\".\u0005sL,E*O`D\\\u0019j\u0017!\u0013 Bs\u0015z-",
         "g~bY2|q%q3o>,/XP0Ty\u007fjlAm`)\\N;(AX9YNIcrpYX\"BR0N`^`)mUNNyZEaeBF,?j5V:y=h1Cg\u007fEQCB{F;vL]Cd}pfpc]evaR8^ziqOe-Oz5^i^\u0001\bdrzz{A6,l\u0014",
         "_ou[\u000b\b\u0000<`\u0016gU\u0015-&4$~Ix^\u0018'ThHA\u0016:\u000ee{x\u0018+\fsgo9\u001aMr8o)(BBYE#\u001fz\u0002]nY8\u0001\b0q\u0006\u0017tSG`V7vi^QW\u0003\u000bi?.\u0000\u0005liYp$\"}Yh&\\)\u000bZL&9#VDOA]\u0017\u0000]9pf[@R`n\u0001_\nAh\u001e\\\u0006N\t9u\u0006]AE\u0001"
      };
      m = var6;
      String[] var7 = new String[97];
      var7[1] = "java/lang/Boolean";
      var7[5] = "java/lang/Void";
      var7[7] = "java/lang/Integer";
      var7[8] = "java/lang/Float";
      var7[16] = "java/lang/Long";
      var7[35] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoMine";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Mines out traps for your enemies and farms obsidian. \n\u0001Requires SpeedMine module enabled.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "combatmine";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "autocity";
   }

   record MioType0878(BlockPos a, Direction b, boolean c, long d) {
      public boolean m$$uRBsV5T7AvDMU2vWZwSJHt2YnFzlYHoAtvKSdihkw0f2vzxk4HQ8LgZmPLeLHYY1f0eUx7tUY9TKAOd3m3RN8Cr31OzC9UVZc() {
         return System.currentTimeMillis() >= this.d;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
