package me.mioclient;

import baritone.api.BaritoneAPI;
import baritone.api.Settings;
import baritone.api.Settings.Setting;
import java.awt.Color;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import me.mioclient.portable.NativeBridge;
import net.minecraft.util.crash.CrashException;

public class BaritoneModule extends MioType0844 {
   private static AntiCheatModule m$$F51AJnME1j7QWO4sXApfPknVqY2Hrr6h8wBa9cgxi4oYcheQEFlNzWqvkXY6ifz1KmcVmylZ78K2KooyZLTb3gXIGZMaUqSeN;
   private static StepModule m$$hHX0Lbs5aeFf0jkp0HwOYp6510jBugTK7d0itqJmJGY4G51oyGLrsLTqcwHqfWdnldYrJNbi5WCo56znyOFTAstBrGup1YQkx;
   private static AutoToolModule m$$WKgyYTg76SJwwLGt5r2qnXlf8mlpLGz28o0Xwu8oweWmTyb1VXpPEFxgSRU0LJNTabnVn9KmNAmyGM7Nriz7IFjJR3KHgXv0R;
   private static SafeWalkModule m$$K9ZcLd79RYJF18J7TuVc5SyKK0KwRw2xzFAGaOeB8nzpLK9mcwEQqV9SHepk2q71E9gjLbPTtpY9IVUzUqPYpeTmMUy0ZLEUI;
   private MioType0042 m$$PZfFSWgCl8FvzVPxPxsvmEZVbHkfegYq59TWaVJaKn6hAXXtXfLP7aRENjmocvTjEKA2Rx39gnYspOVUQnEMkAYKYM0X9tRJc;
   private MioType0042 m$$mBJvWcS4reOkZZsLyMJImERXsUAwxI5PvIQAXV3ctFNvpLixDYspd4YXbJp4uJeY0dTGCgzlNhvUff48Klb0ToM26Ukd0dhAw;
   private MioType0042 m$$P38Voppn2q2pfJlvHvmC1WuF8wot2rv3x9BGLxTW08r9oXowzHrFYW1kftQf0knX4qU7bTwQj61ZCbBH2poT19sHHfehX3D2Z;
   private MioType0042 m$$FxY9NOn5e8JEJ8MHfSsrmyK5uFss3KK797VPTy3s6XM1IqiepGEhDc9GOOl4R3C0LnQedWN0lIE4hckt6BQxRB7fqzGvz0eNx;
   private MioType0042 m$$wtOFwV42Wxnblplq5D41YVrSgyWjcqcUHlDCVY4Nf1FZJPeogXV8KsulbhtxyIsSFRLRuZGpZDzckjJ1KeagIPsIZ2MhZJMUm;
   private MioType0042 m$$ubsVGEfm65EDrajZkca6zV902pwh5IvfgHWCf6tISVqxgqRGvAdw4Ip9skbCQXYcJz2kmOF9EqGadE860NkltrHJgRyOjTcEv;
   private MioType0042 m$$GGuqswhBOEebDSZTTDMr5Gm9ojPY3IbB5sl64D1NBX2l0cdpAhd3S2CHjso1gBR730VADE7LQpJX7RcEx0tEUxuYe8RN6tbOB;
   private MioType0042 m$$dUEf8BUuOisHAC6WeO7WluYHjMUGbKuqE9qNqHeNcN7r7ZNMOudJjG8UaiK3YcKPPiVyM8aRJVQjRgcXcbGK1LCtIivlZIUNE;
   private List m$$p2VhsEqD2kFRG1MFi38YX0PGaJL4oK3MsJNZ4Jbrz3r7eO0CeYuIrfwo0rBgvZYVta9NtfyTNYg7JbGzQfYE5x6Nob2k02ZCs;
   private boolean m$$tCRCpPhJKfl8CWPUedEY6EqFaIJk79B8XXT8MwLyXSCAzH6eYCw9LVReORwGQbBBeqz1hmh8zk77oRxGI68Tpmzp1fzVo1S5i;
   private boolean m$$yuhQAnA0VgkKLm7viOoOe3eelCxJNN8l8EsAOzGIpBjaRxIjd5TEU05C1aZqtxBwuNTVDIJqrl1oePRnc30VKNf1m6UK10I67;
   private static int protectionSeed = -1874189895;
   private static final String[] g;
   private static final String[] h;
   private static final long[] i;
   private static final Integer[] j;
   private static final long[] m;
   private static final Long[] n;
   private static final Object[] q;
   private static final String[] r;

   public BaritoneModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.CLIENT);
      BaritoneModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      boolean var2 = false;
      BaritoneAPI.getSettings().chatControl.value = var2;
      BaritoneModule var4 = this;
      MioType0280 var3 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var3.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var4);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0755 var1) {
      Settings var2 = BaritoneAPI.getSettings();
      int var6 = 1338841118;
      BaritoneModule var5 = this;
      var5.m$$nL8Z7keSJgWtv6n2bs76TjSd3goorHdT6MTa6QVHPOt0u0VHXeLHmK85fk9qIgikJzjgR63OKKUWwtPVcfNVF6EFFmmGmagsa(var6);
      MioType0042 var7 = this.m$$P38Voppn2q2pfJlvHvmC1WuF8wot2rv3x9BGLxTW08r9oXowzHrFYW1kftQf0knX4qU7bTwQj61ZCbBH2poT19sHHfehX3D2Z;
      var2.disconnectOnArrival.value = (Boolean)var7.getValue();
      MioType0042 var8 = this.m$$mBJvWcS4reOkZZsLyMJImERXsUAwxI5PvIQAXV3ctFNvpLixDYspd4YXbJp4uJeY0dTGCgzlNhvUff48Klb0ToM26Ukd0dhAw;
      var2.backfill.value = (Boolean)var8.getValue();
      MioType0042 var9 = this.m$$PZfFSWgCl8FvzVPxPxsvmEZVbHkfegYq59TWaVJaKn6hAXXtXfLP7aRENjmocvTjEKA2Rx39gnYspOVUQnEMkAYKYM0X9tRJc;
      var2.freeLook.value = (Boolean)var9.getValue();
      MioType0042 var10 = this.m$$wtOFwV42Wxnblplq5D41YVrSgyWjcqcUHlDCVY4Nf1FZJPeogXV8KsulbhtxyIsSFRLRuZGpZDzckjJ1KeagIPsIZ2MhZJMUm;
      var2.censorCoordinates.value = (Boolean)var10.getValue();
      MioType0042 var11 = this.m$$wtOFwV42Wxnblplq5D41YVrSgyWjcqcUHlDCVY4Nf1FZJPeogXV8KsulbhtxyIsSFRLRuZGpZDzckjJ1KeagIPsIZ2MhZJMUm;
      var2.censorRanCommands.value = (Boolean)var11.getValue();
      MioType0042 var12 = this.m$$ubsVGEfm65EDrajZkca6zV902pwh5IvfgHWCf6tISVqxgqRGvAdw4Ip9skbCQXYcJz2kmOF9EqGadE860NkltrHJgRyOjTcEv;
      Boolean var13 = (Boolean)var12.getValue();
      if (var13) {
         MioType0042 var14 = this.m$$GGuqswhBOEebDSZTTDMr5Gm9ojPY3IbB5sl64D1NBX2l0cdpAhd3S2CHjso1gBR730VADE7LQpJX7RcEx0tEUxuYe8RN6tbOB;
         Color var3 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            (Color)var14.getValue(), 255
         );
         MioType0042 var15 = this.m$$dUEf8BUuOisHAC6WeO7WluYHjMUGbKuqE9qNqHeNcN7r7ZNMOudJjG8UaiK3YcKPPiVyM8aRJVQjRgcXcbGK1LCtIivlZIUNE;
         Color var4 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            (Color)var15.getValue(), 255
         );
         var2.colorBestPathSoFar.value = var3;
         var2.colorGoalBox.value = var4;
         var2.colorInvertedGoalBox.value = var4;
         var2.colorCurrentPath.value = var3;
         var2.colorMostRecentConsidered.value = var3;
         var2.colorBlocksToBreak.value = var3;
         var2.colorBlocksToPlace.value = var3;
         var2.colorBlocksToWalkInto.value = var3;
         var2.colorNextPath.value = var3;
         int var16 = 1069547520;
         float var17 = 1.5F;
         var2.pathRenderLineWidthPixels.value = var17;
         int var18 = 1069547520;
         float var19 = 1.5F;
         var2.goalRenderLineWidthPixels.value = var19;
      }

      MioType0042 var20 = this.m$$FxY9NOn5e8JEJ8MHfSsrmyK5uFss3KK797VPTy3s6XM1IqiepGEhDc9GOOl4R3C0LnQedWN0lIE4hckt6BQxRB7fqzGvz0eNx;
      Boolean var21 = (Boolean)var20.getValue();
      if (var21) {
         int var23 = 704381543;
         BaritoneModule var22 = this;
         List var10000 = var22.m$$GCSQhNEreXbfCCZX7myXfnV7lZX4kohlsJ5yD53kUaGgzJmXfb7fp9aJXOe7ijjVvdvKaAUW3t2w7mBeQUOUg0IyLaNHp7C1R(var23);
         Consumer<BaritoneModule.MioType0031> lambdaLocal25 = BaritoneModule.MioType0031::sync;
         List var24 = var10000;
         var24.forEach(lambdaLocal25);
      }
   }

   private void m$$nL8Z7keSJgWtv6n2bs76TjSd3goorHdT6MTa6QVHPOt0u0VHXeLHmK85fk9qIgikJzjgR63OKKUWwtPVcfNVF6EFFmmGmagsa(int var1) {
      Setting var2 = BaritoneAPI.getSettings().antiCheatCompatibility;
      AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
      int var5 = (((-884489806 ^ var1 + 16) + 20 >>> 20 | (-884489806 ^ var1 + 16) + 20 << 12) ^ protectionSeed) - 16;
      AntiCheatModule var4 = var10000;
      MioType1675 var12 = var4.m$$U45OvRARFvDbz6bZIGwYtDPakD3amzRn7h4Aa5crdBjTWP6kpfm6lcbl42x1XYL1tIDm2GKU7XRF1dxhyJGM5toaD1OYuLnGP(var5);
      int var6 = (4959372 ^ var1 << 3) + 9456161 ^ var1;
      int var8 = Integer.reverse(var6) - protectionSeed;
      MioType1675 var7 = var12;
      boolean var3 = var7.m$$i77oIuws8ImmtSxKApRymxgXSWLjZ7q9iUp1CmpO1bKUrqmPFcIwWKCkhSk8YISRxyrFwkZpMN9KmhmK6fAe8Ahk3NeOhxaO5(var8);
      if (var3 != this.m$$yuhQAnA0VgkKLm7viOoOe3eelCxJNN8l8EsAOzGIpBjaRxIjd5TEU05C1aZqtxBwuNTVDIJqrl1oePRnc30VKNf1m6UK10I67) {
         if (var3) {
            Boolean var9 = (Boolean)var2.value;
            this.m$$tCRCpPhJKfl8CWPUedEY6EqFaIJk79B8XXT8MwLyXSCAzH6eYCw9LVReORwGQbBBeqz1hmh8zk77oRxGI68Tpmzp1fzVo1S5i = var9;
         } else {
            boolean var10 = this.m$$tCRCpPhJKfl8CWPUedEY6EqFaIJk79B8XXT8MwLyXSCAzH6eYCw9LVReORwGQbBBeqz1hmh8zk77oRxGI68Tpmzp1fzVo1S5i;
            var2.value = (var10);
         }
      } else if (var3) {
         boolean var11 = false;
         var2.value = (var11);
      }

      this.m$$yuhQAnA0VgkKLm7viOoOe3eelCxJNN8l8EsAOzGIpBjaRxIjd5TEU05C1aZqtxBwuNTVDIJqrl1oePRnc30VKNf1m6UK10I67 = var3;
   }

   private List m$$GCSQhNEreXbfCCZX7myXfnV7lZX4kohlsJ5yD53kUaGgzJmXfb7fp9aJXOe7ijjVvdvKaAUW3t2w7mBeQUOUg0IyLaNHp7C1R(int var1) {
      if (this.m$$p2VhsEqD2kFRG1MFi38YX0PGaJL4oK3MsJNZ4Jbrz3r7eO0CeYuIrfwo0rBgvZYVta9NtfyTNYg7JbGzQfYE5x6Nob2k02ZCs == null) {
         StepModule var2;
         BaritoneModule.MioType0031 var10001 = new BaritoneModule.MioType0031(
            var0 -> var0.assumeStep, (var2 = (StepModule)NativeBridge.module(StepModule.class))::isToggled
         );
         AutoToolModule var3;
         BaritoneModule.MioType0031 var10002 = new BaritoneModule.MioType0031(
            var0 -> var0.assumeExternalAutoTool, (var3 = (AutoToolModule)NativeBridge.module(AutoToolModule.class))::isToggled
         );
         SafeWalkModule var4;
         BaritoneModule.MioType0031 var7 = new BaritoneModule.MioType0031(
            var0 -> var0.assumeSafeWalk, (var4 = (SafeWalkModule)NativeBridge.module(SafeWalkModule.class))::isToggled
         );
         BaritoneModule.MioType0031 var6 = var10002;
         BaritoneModule.MioType0031 var5 = var10001;
         this.m$$p2VhsEqD2kFRG1MFi38YX0PGaJL4oK3MsJNZ4Jbrz3r7eO0CeYuIrfwo0rBgvZYVta9NtfyTNYg7JbGzQfYE5x6Nob2k02ZCs = List.of(var5, var6, var7);
      }

      return this.m$$p2VhsEqD2kFRG1MFi38YX0PGaJL4oK3MsJNZ4Jbrz3r7eO0CeYuIrfwo0rBgvZYVta9NtfyTNYg7JbGzQfYE5x6Nob2k02ZCs;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "$\u0086\u00fc\u00f4\u00d7\u00b5nQ",
         "\u000f\u00a4k\u00b8\u00a9?\u00cd\u000e\u00c6\u0084\u0084\u00b4\u00d8\u00bd\u008fPr\u00b0\u000f\u007f\\|\u001f\u00ac30"
      };
      g = var0;
      String[] var1 = new String[2];
      h = var1;
      long[] var2 = new long[]{
         856346636921484035L,
         -6308010017334584671L,
         8838622655519478601L,
         -4850569076134840422L,
         -174107679018789635L,
         2879641966595063056L,
         -6721562658601151656L,
         2051131588640173399L,
         848780665364807887L,
         5709941976625011246L,
         -6914043781717086425L,
         5659349575264299167L,
         -8897688829727409477L,
         -2280964184086340004L,
         400064755436272699L,
         -485549133046724445L,
         4890471355539522432L,
         -5837925093965900135L,
         1806672138884076428L,
         2398096094275107836L,
         6656103509410847374L,
         -4904386933435801437L,
         -7974376077710355606L,
         -2180031897375647508L,
         -6761559817560581294L
      };
      i = var2;
      Integer[] var3 = new Integer[25];
      j = var3;
      long[] var4 = new long[]{
         6403047557925159125L,
         7895923953678503762L,
         5473694083011229504L,
         3763618424730355288L,
         4491942808065280338L,
         4277903531306384867L,
         913464351854117424L
      };
      m = var4;
      Long[] var5 = new Long[7];
      n = var5;
      Object[] var6 = new Object[]{
         "T\u0018\u0002\f\u0001\\Z\u0011E\u0004\u0006G\u0017\u0010\bE-pN8I\r#\u0005v\u0010iR\u0004tV\u0019}\u0007&\u000b\u000f:H\n\u0011bKJ[\u0015]][\u000eD7!vw\u001bJ&*|{JY\u000b*|a9K\u000b\t`J\u001cx&)d|\nEY%zh\u001fG \"\u0004\u000b\u001aD7^jM-f\r\u000fU\r(\u001b,$VmDi,)",
         long.class,
         int.class,
         "\u0005\u0001\bZt)\u000b\bORs2F\t\u0002\u0013j\t8'\u0011[)7\u0018WJ\u0001~r \u0014OoktP+_g-\u001fX.W@J\u0016\u000e\u000e\\\u000fD-P(r\u0006tv$\u0010Ugu\u001e-\n\u0011EK\u0004)\u0003bd|\f$]j\u0003v\u0005\u0007U_q|.Z\u0000OgopX5oApu\\P\u001eOr(\f,D\u0004K",
         boolean.class,
         "88M`\u0006537\\/j6=5^`F",
         "NgKq\u001bk@n\fy\u001cp\roA8&<WE4S\u001ej\u0012KW\u007f(vtC\u0012z\bcQi]u=O\u0015U\\h:Pzs,i!KTE+O(VHC\\V*hdx)H!f\u001au\n.\u0016}[P\u0006eArpC\ro7<Md\u001dZ7uAi3~\u001e4pNVz\"jrs\u000eE&",
         "X^*\u0003$wSQ;LCuFZ;\u0007x",
         "F?36+pJ;o>/v\n\u001c -6kK0$\u001e\u000fV",
         "\u000fK,?\u0001W\u0003Op7\u0005QCy;\"\u0001Q\u0003M-",
         "|N[5w>wAJz\u001f>yNY",
         float.class,
         "\u001f SAM\u000b\u0011)\u0014IJ\u0010\\(Y\b\u0014-%!5a\u0017\u0016\u001et'~V\u001eF\u0016\u0011YGR\n-EXcU\b\u00040C^V%\u00128\u001e\u0017QB\u0004\u000bBS-\u001a|\rOH\u0014=)Nu\u0014%@\u0002\fHL\\!-D\u0018\u0016&;}\u001bk\u0013&\u0001s.^\u0013W\u0002\u00042i\u0012%\u001cr\u0004n\u0013(G 3\\b",
         void.class,
         "tD\u001d@AsjL\u0007\u000f#omQ",
         "]o\f\u000b;\u001aCg\u0016Ds\u001aYm\u000e\u0003z\u0001\u0019M\u0015\u0004f\u001aZk\b",
         "OkM\\FmAb\nTAv\fcG\u0015\u001fUlT\u0017k\u001ccgdZF\u001c;\u0010<\u000bZcxH~7\u007fym\u0011K+vgrPi\u0010\u007f\\k[C/RFOx~\bDul\u001afSB\u001bjfbQ`NWVZ%\u0005nimm\u0007Ai0x];twRkVZwfIm6UV^zOa\u0004xK",
         "\t\u0001p{N\u0000\u0002\u000ea4/\u000e\t\u0005en",
         "5\u001f#\u0015p$+\u00179Z\u001135\u001b6\u0000-",
         "UEAM\u000fI[L\u0006E\bR\u0016MK\u0004_\\v\u0015Yp.WsR\u001eK.\u0015Zp^m>SyA!eSmNZ'T'A\np8XP\u001e\rZ-S$Q|C5Z)hVW5u2MJk\u000e\u0017\u0005vMT\bo)UYh%\u0019\u0003r\nh%E7|k\u0012\u001dUQ\u0010qd[y%\u007fkw6Q!",
         "\u0012wc\u0014=(Z'l^B<\u0004dg\u001b}>i5y_r\u0018M-z\u007f2\u001aa0\\U')G\u0018]{\u0006;zw\u007f\u0015#\u0004PqMA:\u001e\u0011\"Ey8 M\u0010HO\u0003&w\u000bMG\"\u0002KxWe\u0019\u0003X9|j=:z0Cbs\u001aM(cg|7a%6m\":\u0013\u000ekc\")A\u000f;${+J9i\u001czfF.\u0006\u001f}e\u0011sm\u001d%:FH",
         "rx$\u001f&l#p}\u0011T~ ee\u001e\u0013nI:'Om;\"8\u007f\u0010:\u0000rx$\u001f&l#p}\u0011T",
         "Qb,\u0012A\u0004\u0000ju\u001c3\u0002\r|t\u0013Z\u000e4rt\u0003^hQ$,G\b\u0003S|s\u00103",
         "Xi(X!\u0012\rbhX\u0010\u0019\u0001xX]l\u0003;c\\Xw\u0011\u001b\u0004+Nr\t\b<*\u0003~\u001eg4*\u0002k\u001f\u0005<*Slx",
         "^yX}z5\u0003*\u000f%\u001fnN8<z\"L\u001cN(\u001cQu.~\u0013xuY#[\u001e\u0017cG:}\u0002\n$b\u0007f;  k^]\b{tq\u000e^\u0003\u001a@S\\w\u0019(z5\u0006\u007f\u000b\"#1\u0012-1\u0017[2\u001eU-#%D!I^\u0016EE[x\u0011&nI-Q\\:xb.-&\u0017bO\u0004[9F&y\u0000e\u000e~'4\fra| nRk\u00104pa\u0018\u0014",
         "C\u0012\u0011Px@K_D0\u00108]|xQ)\u0013F\u0010s\r{\u0002erm\u000f\u001b%BIRUzAeJ[Az%e\u0017Iy\u0019\r{}\u0014O\u001b5hDBM&>\u001bG\u0015~/2BbS|8%Jpuh9#u\u001cct'<\u001aOSB,@fJt`\u0004\u0012\u001c|rp)6b]\u0010p2\u001cim)B:\u0013\u001d\u0015SP#\u0001%\u0014[R3\u0013\u001d\u0015\u0016^$|",
         "?$B\u0003\u000f+5\"\r\\s)#g\u001a~C\u001e0(\u0011a1#P7\u0002\u0004\u0015ve0C\u0004/.T'GU\u0014+u\u000b\u0010fM\tS\"Bc-\fW\f\u0000\u0002\u000etQ\u000b,W7\fj\bL\u0007\u001d/>2=U\u0012/M9\u001eU)r4\f?y.\u0013p7$d\u0018\"I\u00152\u0004>\u0002A.\u0019u\u0016%`0\u0015:J>m:\u0013\u0002Ksa-|\u000b\u0019uapM[\u00112dK",
         "P\"7\u0014]:Z$xK!8LaFfz\u0004\u0000\u000bDWL\r\n#Bfs\r_(x}O;>rm\u007fqa\u0003*iIZ\u001f]<E\u0010\u001a>=$FBS\u001f\u0005\u001dgG\u001e3\u0018|`oq\u001a\rrhOC\u0003\u001e!wnH\u0014=\u00122Q\u001b\"_(C@x\u0000'\u0010f\u0015`,$$OmYb+tS-\u0018/\u0002<f\u0015\u0019b\u000e+\t\u001c\\=_}kTF7\u000bM",
         "\u000ef\u00061\u0011\u000fF|\fe!\nQ\u001b\r1C\bE$\faJ\r?pYlD\u0017\u0000q\teAmT$\u0004k[RUt\rn!\\B{Y>C\u0014Xq\r\u000e",
         "E0p\tn)\r*z]^%\u00137]_5+t$`D=r\u00100`_%KE')Xez\u0015/n]^",
         "HL\u0013da>\u001b\u001aAe\n0\b\u000f\u0019wu0UqfAe-fRx%V\u000ec@\u0013*Kj\u001emlJf\u000f\u001dmDEH:vZh%x\nb^ldG\t\\oO{G\u001bGA\u0013`3*XI\u001dct\nYl\u001auV\u0017`Rr^u\u0018U\u0019]Gp%BqHz2\u0005uC}jKhil\u001f\u001bajFFX$`:OC\"*`lJ\u0018\u0013zh+O#",
         "J$f7XoM4-==)L\"jlG>g<qK@7E[|2_6[d}bV3!0(oX)\u001e1xf]S",
         "\f\u00167V\u0003D\u0004[b6_\u0003\u000ftri\u007f\u0005VqEj`;\u0003NBXe)\u0017Gvju$6HSD`\u0011-sWuaA%L>ZZ5\u0000PQTYG\r\u0012Nif@-\u0016EkZ\u001cRBIXi#\u0006\u0015W\u000bB2\u0014W}\u000f\u00056\u0001mBRv\u0002\u0017v}ZS91gBLC\u0003\u000e[\u000f]\u0006\u001a\u000fS0\\V\u0013\n)>\\\u0000\u0016Q\u0018nTG\u0013j",
         "\u001e\u0010%N\u0004!\u0019Q\"D~8NUqZ\u0005/#\u0012nB\u000f-\u001b\u0013#N\u0018B\u001aY~Q\u0011z\u001b\u0014rF~",
         "1dJQ\u001c@do\nQ-Tgm\rXjD\u000e9H\u000bVMl1HZQ*1dJQ\u001c@do\nQ-",
         "\u0000,iK\u00107@,bLr\"P)]\\\u000e1\\3iJrs_2t\b\b*\r:w1",
         "~\u001f<Jd\u0019d\u0016~B\u001f\u0017y\u0007_B{\u0005y{j\u0014}\u001dnDkDt\u0018\u0014"
      };
      q = var6;
      String[] var7 = new String[37];
      var7[1] = "java/lang/Long";
      var7[2] = "java/lang/Integer";
      var7[4] = "java/lang/Boolean";
      var7[11] = "java/lang/Float";
      var7[13] = "java/lang/Void";
      r = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Baritone";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Manages baritone settings.";
   }

   private static class MioType0031 {
      private final Function<Settings, Setting> m$$i95WfSp9P2fLjgPDJVD8mFQQspiOzbyX1IEQyeo5LhQkWUkzUoYiLHf166XSaJuXujPUDY9OQo9wYiAH0hOOSYmJJUhlL2v2w;
      private final Supplier<Boolean> m$$faWg2qgcwO84wUFzcqeGG8PguaWOzZbbWIlDRsoBs7dmebKBRkqyFRcfHNcB8e5xGt5vtJj8MWckrlWg1JK7qjwPOIBu7lYr0;
      private boolean m$$mVxLaSzwvSgY8dHdsuslbbf6YWpHfU2EYefiksk8m4yygTS1P5TfcbPcAnuUYH4qmX1vUMosQYkQesMGHfkwKAySjWRdwGQJD;

      private MioType0031(Function<Settings, Setting> var1, Supplier<Boolean> var2) {
         this.m$$i95WfSp9P2fLjgPDJVD8mFQQspiOzbyX1IEQyeo5LhQkWUkzUoYiLHf166XSaJuXujPUDY9OQo9wYiAH0hOOSYmJJUhlL2v2w = var1;
         this.m$$faWg2qgcwO84wUFzcqeGG8PguaWOzZbbWIlDRsoBs7dmebKBRkqyFRcfHNcB8e5xGt5vtJj8MWckrlWg1JK7qjwPOIBu7lYr0 = var2;
         BaritoneModule.MioType0031 var3 = this;
         Boolean var4 = (Boolean)var3.m$$Zq4ovUXUYGI02Tzx6LIwBdtYZaCoOqcuGM1tihYHP6ff4SbT1465NEuewABjbDuOP218MRZnQ7CftZtH0BHVu7W23ztgzFJvm().value;
         this.m$$mVxLaSzwvSgY8dHdsuslbbf6YWpHfU2EYefiksk8m4yygTS1P5TfcbPcAnuUYH4qmX1vUMosQYkQesMGHfkwKAySjWRdwGQJD = var4;
      }

      public void sync() {
         Supplier var1 = this.m$$faWg2qgcwO84wUFzcqeGG8PguaWOzZbbWIlDRsoBs7dmebKBRkqyFRcfHNcB8e5xGt5vtJj8MWckrlWg1JK7qjwPOIBu7lYr0;
         Boolean var2 = (Boolean)var1.get();
         if (var2) {
            BaritoneModule.MioType0031 var3 = this;
            Setting var10000 = var3.m$$Zq4ovUXUYGI02Tzx6LIwBdtYZaCoOqcuGM1tihYHP6ff4SbT1465NEuewABjbDuOP218MRZnQ7CftZtH0BHVu7W23ztgzFJvm();
            boolean var4 = true;
            var10000.value = (var4);
            this.m$$mVxLaSzwvSgY8dHdsuslbbf6YWpHfU2EYefiksk8m4yygTS1P5TfcbPcAnuUYH4qmX1vUMosQYkQesMGHfkwKAySjWRdwGQJD = true;
         } else if (this.m$$mVxLaSzwvSgY8dHdsuslbbf6YWpHfU2EYefiksk8m4yygTS1P5TfcbPcAnuUYH4qmX1vUMosQYkQesMGHfkwKAySjWRdwGQJD) {
            BaritoneModule.MioType0031 var5 = this;
            Setting var7 = var5.m$$Zq4ovUXUYGI02Tzx6LIwBdtYZaCoOqcuGM1tihYHP6ff4SbT1465NEuewABjbDuOP218MRZnQ7CftZtH0BHVu7W23ztgzFJvm();
            boolean var6 = false;
            var7.value = (var6);
            this.m$$mVxLaSzwvSgY8dHdsuslbbf6YWpHfU2EYefiksk8m4yygTS1P5TfcbPcAnuUYH4qmX1vUMosQYkQesMGHfkwKAySjWRdwGQJD = false;
         }
      }

      private Setting m$$Zq4ovUXUYGI02Tzx6LIwBdtYZaCoOqcuGM1tihYHP6ff4SbT1465NEuewABjbDuOP218MRZnQ7CftZtH0BHVu7W23ztgzFJvm() {
         Function var10000 = this.m$$i95WfSp9P2fLjgPDJVD8mFQQspiOzbyX1IEQyeo5LhQkWUkzUoYiLHf166XSaJuXujPUDY9OQo9wYiAH0hOOSYmJJUhlL2v2w;
         Settings var2 = BaritoneAPI.getSettings();
         Function var1 = var10000;
         return (Setting)var1.apply(var2);
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
