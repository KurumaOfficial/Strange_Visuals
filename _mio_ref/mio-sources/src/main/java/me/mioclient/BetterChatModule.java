package me.mioclient;

import java.awt.Color;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.session.Session;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.thread.ThreadExecutor;

public class BetterChatModule extends Module {
   private static IRCModule m$$uLhRhjo9wrBM0YGebqFvTX8pRqFPYq6g7Qw7j4dpvNwnlGsHGbUYlk0mUENhKIuwjidvyJUzfON14g1XeYLIqwIJ3R1tqTzqn;
   private static final Pattern m$$udruxIqP9i528mqpn6SNdGxwRAfxHBMfXYomie4oeLWSRs1zDF6EwhDLnuaHehw6Qsv9PaBkGveH9UXCB2Kfk7TKm73wFpEwt = Pattern.compile("^\\d+$");
   public static boolean m$$abfu7Cke87oISFVWUK58VhIORXfRbwDXShOnzlcxt3GgXwnEDOlDAE0hxuUhVpTQzDhscD9G7k2UC8Pm3ooLZkqezhYPQRuzX = false;
   public static boolean m$$ft12wvXGFKjCFwdDSLbfFpYB5aX5lcrXe5l51ANN6BkAJBPP1DAbMn4PBvJjuwLnxRjz90Wf2ENTS1MEZjepwfwpgbu6KDe1t = false;
   private static BetterChatModule m$$4AlCG8MPTlHKtbdshJYsWMroViDNTnSklMHxfqdGJBzz3YpNx3NHdRZwlG2Babhh6bSuscZifkCQTyXfNB7R7swU2EvTbFNZr;
   private MioType0042 m$$dH1Mgg9BUbwxU98umwfAPzuYhZoKjRyDEIJgPbwUsn7A20GmUzj6acMuHMc1GyMb0rlMXUh6pMzMIpq2RGhV6t1vIdsb7tPsr;
   private MioType0042 m$$FFn7pUpgmZNWjtt0PJRp0gCc3I2Czhx1ZXbKAyrfeNTVajrs3PHW0q0KDmIXSWml1TzzebhYCQZdbPQUk3O7EP1MV8F1Na1pu;
   private MioType0042 m$$9DZZK9SmjydA38EExdGp0AOskS9Mo0JqyajgHojGTUYrh4PR0vcPaDFzb2sycfC4rRzqOwnqIBKmyrFVnBtsXUtuMaQBJMFRm;
   private MioType0042 m$$0tNjVYp2RzJDaHybcUdYmX0aUpZLsHZCwx0UOT0V0O1iUw87NFtEsNNLrGEWv8k4Q1iI31itgDbYzZvZPU1niuiSYE3qXIUqL;
   private MioType0042 m$$oNYoXMHTVuheQeqCR33LtUWXdmuZ0GdoAe9EU5yJ5j9GDlS6zh9ykMUScvRMJVUNUfqiugP13Vf3u8RpggCBvuEORm6tqDDej;
   private MioType0042 m$$6F5jHA73p0Qf8B3GTd3mHClQ02SC3hKxSiYXd6qeeIOGwgm6RYqk6qeIKtmPZLIZuSK8e808RbkkVARphqGWJj2CvSMGBACAm;
   private MioType0042 m$$OpGuNNt99fMR82AtUdLM4PUsUcfMvpeEEHgwZC3miI9TY8bcy7PCflkVKBejOns2wsNbPrG2GS4DtLTnI6Bn66uMiCuDDGLxO;
   private MioType0042 m$$OXPGhWcnXW3gm8QhSkSZdGEsWfxR1Pdk9ZEgEKiPh900zqVWtZQ97xwoA9HnH7lZZc176TvClCkBq78Xu72AUWkIgJdWsiBHq;
   private MioType0042 m$$2GQrfUNcRhNjGiTKaal5y74S7YuZYTh3f8pL2HIl8PowrGDxlDD9z2y5qLxEfrtwx7pFIkAciJ0fErAoFcsOiQPewj1SsqIss;
   private MioType0042 m$$nfEpMYcuCssecsvZjE8FObCtXZPgguP2cidCNE65Ci4NXJmHugLlYHoM9lPZ0bKClCUiVGl8qUqOWIL7pBJK369gHU1snV11N;
   private MioType0042 m$$Hh4Mr7efLIpz6JH6eRJMn4IEvocrDB7NTdFDEuv0eINAeQQ1mGjqxVkkSBtmdigzbADzmYb27qjvRDJjnJ3a47LEgNswA4VQn;
   private MioType0042 m$$vahHJ4Rcq74CLEeJSc1stG9uzu6HtniTq8I1z0c3syT2PtEGfRpehpCEpgLkZSF5WWcEtBhP43bY1vdRucI3e7nfremWLFt2i;
   private MioType0042 m$$PI3O9meobcnqm8usja0ZdZ02mD8xIhmMwjWpSJeL9C1HA1tHRVvZ0mOWPZpKw9nvturMZtI7RFiKXbp61FU4DpZ9yoxidTvmK;
   private MioType0042 m$$EbegW6uL4JFIcoCl1gmqRdl7rNG4PkHqL2M1OhbYZyrtpPuqIOUW99XloDA1CwJgERHEV8z0HSYeKRC73x8zNDnWC6EAmZyzX;
   private MioType0042 m$$vDHr2KvngSobO7yi0Q66m5DjqpQAACvOm3M174BJEJ0v6yZoGH9Gh1brBpSbBGmt7cOA0UkvWL5EN4IUQzGU7mUb3Z90WTGLp;
   private MioType0042 m$$OII6ylnry7oyi0d56IE6aGq8juDljZgyo1giQ3pASz5xDxDkMoBCWdE0SuYUubCWrOphubVBILPQBRqoDScIZw2zLiGruHnDE;
   public MioType0042 m$$0HBqcm8x5yfMtLrOfOtpyNZYIzsVfPGtfvWTEWv52IsHqYXqfQcV7kfIa8ZSIAKN3JfD6XJuoK3hj6XfWxvmqk7SUAOiuOnnV;
   public MioType0042 m$$Ph5xWzjmh92QnRoyAl5FjnRypmdT8FBTjDtn6QjwGkOGu36wz8YkpkVPePOAQa1mI6AMwLESWEatt3D1K5jGdv4qizE9aYLMn;
   public MioType0042 m$$QJg5HPxB7WZAOUEboaIH9c7gTt95f3rCK72USxAhlLtNc1EUEtblvDVxAhN1uv7H1NNzWrklPVbNIBH8pZkP6nJQbQ9pduOCq;
   public MioType0042 m$$RCQRTY5jbs8SK6OBeqe4vnEE6k9wXYmnadnquE9Rq2wcig6pdAkg1jcbWId6dDv010bYIUfO80E4UZC2x8pgCQt0X207C9n4s;
   private MioType0042 m$$gh86dV7JnmU4dzejwul4eMKZdzN8KcFAj0HHFEFmxa1ri6ppTOmYTst4lGGp0DbNwHQGqDtoys0DLslpv7JNfELchKMsm196S;
   private MioType0042 m$$3Y4NKm2sKvEvES2iInqlTDHRjOAQjborn0w9jCjjFdIypK8KjsfNfec4gSq6eqWLNcZ7eoiNR3oahsn8RiQddAGhRdcnrN376;
   private MioType0042 m$$br6mTQ8GJIgbvfe1lr1YZc72QUA3rZXkjvLkxSSYAFcMGDxyeFS9hpmyPD34XkqsP4WtLNMLTaV4i7NoBw8OTd06lIwnW3Ei0;
   public MioType0042 m$$EgVJE03TK32fV02hkgwuFEel7Q7vUi1F7385pUW9mhorOrVDRld72pl02tvOeL7efmHtUbQwq0b4Ebu19gSPhybiYQTc1jRdx;
   public MioType0042 m$$2wsuXZKDj4sb9Xwr5lZsazKGv4eO2AlLLWhu9DeSzW3imNF87rnBPUycGlZtFiGlEbv7pFhAEg6dWuGpno2bkgixBnYehJYrR;
   public MioType0042 m$$dKvxpY1SGDgjbwzR1PrZiI8IWZ5iP7wwqXrB6tvDjJXDLPlRXT7s003UT0zyjBWOx3Pe6QDulTtqdvq905d25vNpKTSRfOedM;
   public MioType0042 m$$eHZGtygcUETRG24ElQZvmxqBlFd8VRubUMgO5O6qxxBCpsoGO0OZUhat4rThMM34vYozm0Z2ydQZKCbtcLgP2P9i9oYNY3Y8G;
   public MioType0042 m$$PmWz4aI4QCgxdPsKZQGDfifMTyHuR2dSQLcXPXjAfs1NWLer0xYftKz8nMqisAU3J0UNbcFxkHDdgV538QufAznoDwjCs26YD;
   public MioType0042 m$$xbpwjv1m1NwbhEFzVS6etpV1ApG3i6cWxEn9d8bjk4bGX1PB7kfXxJM9ilA2AZh6wUj7zuIgIPdF7ZzYyFxVnQ9180xjNlqNa;
   public MioType0042 m$$MYu4b7tl3LdkafHmySLzFIMi8RDi4I73rhpMQZmWMw2Ib5qdUUAjYDxFqY9LAVvvHCR4YfRH5ieQ8KdlDjC6abtpgXFDzXfpt;
   public final MioType1557 m$$ur2YDpiprNGmGZpJ5B0i1hmOl7KUWBHFCT3hm9cO9QyIqvmbIS7LrBBQK1OWFoASiFiQaTTquvtezTG8woB4wNQVsLrX5c1BC;
   private boolean m$$mhD3qwSeutbS9UrjBEkqVNoBQKRLQhcKti15TWrTRKj1dapqSFkRQ1EG3mvIzTkSE84SkXyJnZSSqfGaufHVfmSQmt1Ov9aYn;
   private static int protectionSeed = -1457126319;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public BetterChatModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      BetterChatModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var2;
      this.m$$ur2YDpiprNGmGZpJ5B0i1hmOl7KUWBHFCT3hm9cO9QyIqvmbIS7LrBBQK1OWFoASiFiQaTTquvtezTG8woB4wNQVsLrX5c1BC = new MioType1557(
         (java.util.function.Supplier<Float>)(java.util.function.Supplier)((var2 = this.m$$Ph5xWzjmh92QnRoyAl5FjnRypmdT8FBTjDtn6QjwGkOGu36wz8YkpkVPePOAQa1mI6AMwLESWEatt3D1K5jGdv4qizE9aYLMn)::getValue), true
      );
      MioType0042 var10000 = this.m$$QJg5HPxB7WZAOUEboaIH9c7gTt95f3rCK72USxAhlLtNc1EUEtblvDVxAhN1uv7H1NNzWrklPVbNIBH8pZkP6nJQbQ9pduOCq;
      String var10001 = recoveredText$2();
      MioEnum0731 var5 = MioEnum0731.MIN;
      String var4 = var10001;
      MioType0042 var3 = var10000;
      var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
      m$$4AlCG8MPTlHKtbdshJYsWMroViDNTnSklMHxfqdGJBzz3YpNx3NHdRZwlG2Babhh6bSuscZifkCQTyXfNB7R7swU2EvTbFNZr = this;
      int var8 = 11325847;
      boolean var7 = false;
      BetterChatModule var6 = this;
      var6.setDrawn(var7, var8);
      var10000 = this.m$$PmWz4aI4QCgxdPsKZQGDfifMTyHuR2dSQLcXPXjAfs1NWLer0xYftKz8nMqisAU3J0UNbcFxkHDdgV538QufAznoDwjCs26YD;
      var10001 = recoveredText$3();
      int var11 = 1473752668;
      String var10 = var10001;
      MioType0042 var9 = var10000;
      var9.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var10, var11);
      var10000 = this.m$$EbegW6uL4JFIcoCl1gmqRdl7rNG4PkHqL2M1OhbYZyrtpPuqIOUW99XloDA1CwJgERHEV8z0HSYeKRC73x8zNDnWC6EAmZyzX;
      var10001 = recoveredText$4();
      int var14 = 1473752668;
      String var13 = var10001;
      MioType0042 var12 = var10000;
      var12.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var13, var14);
      var10000 = this.m$$vDHr2KvngSobO7yi0Q66m5DjqpQAACvOm3M174BJEJ0v6yZoGH9Gh1brBpSbBGmt7cOA0UkvWL5EN4IUQzGU7mUb3Z90WTGLp;
      var10001 = recoveredText$5();
      int var17 = 1473752668;
      String var16 = var10001;
      MioType0042 var15 = var10000;
      var15.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var16, var17);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var2 = var1;
      if (!var2.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         MioType1552.MioType1555 var3 = var1;
         if (!(var3.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof ChatMessageC2SPacket)) {
            MioType1552.MioType1555 var4 = var1;
            if (!(
               var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CommandExecutionC2SPacket
            )) {
               return;
            }
         }

         this.m$$mhD3qwSeutbS9UrjBEkqVNoBQKRLQhcKti15TWrTRKj1dapqSFkRQ1EG3mvIzTkSE84SkXyJnZSSqfGaufHVfmSQmt1Ov9aYn = true;
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0202 var1) {
      MioType0202 var2 = var1;
      if (!var2.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         MioType0202 var3 = var1;
         if (var3.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
            int var6 = 2022666207;
            MioType0202 var5 = var1;
            BetterChatModule var4 = this;
            var4.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var5, var6);
            int var9 = -277233919;
            MioType0202 var8 = var1;
            BetterChatModule var7 = this;
            var7.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var8, var9);
            int var12 = 884634207;
            MioType0202 var11 = var1;
            BetterChatModule var10 = this;
            var10.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var11, var12);
            int var14 = -1042969719;
            BetterChatModule var13 = this;
            var13.m$$LIAsy6bwWqc0f071VWN3bMC7VoU6saDDfLBLIpXC1QemrhTSHA7Ozmt2LuszVEyhqeCAZ1impKCRHIOuXICXIGhq0HcXk8Mkj(var14);
            this.m$$mhD3qwSeutbS9UrjBEkqVNoBQKRLQhcKti15TWrTRKj1dapqSFkRQ1EG3mvIzTkSE84SkXyJnZSSqfGaufHVfmSQmt1Ov9aYn = false;
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0576 var1) {
      MioType0576 var4 = var1;
      String var2 = var4.m$$F28vhrC95ZXNgj74MIeaEcnuUfjbsfjqV0oyv25EUjKQZ7KT7qtLn831OcpLL1ThNTPotcGhoOYackWaFcZZlYUWGwR1JBSXS();
      String var6 = var2;
      Pattern var5 = m$$udruxIqP9i528mqpn6SNdGxwRAfxHBMfXYomie4oeLWSRs1zDF6EwhDLnuaHehw6Qsv9PaBkGveH9UXCB2Kfk7TKm73wFpEwt;
      Matcher var7 = var5.matcher(var6);
      if (!var7.matches()) {
         MioType0042 var8 = ((IRCModule)NativeBridge.module(IRCModule.class)).m$$ONVduXk04qBfjKvnRc1T41uww8JFLodhCDocvfD5StoyhbbVv2KcaIVdItsFguZ5jjbMLvycKMwkxssmu5GRf4GJBYhHbCuug;
         String var3 = (String)var8.getValue();
         String var9 = var2;
         int var10000 = var9.length();
         String var10 = var3;
         if (var10000 > var10.length()) {
            String var12 = var3;
            String var11 = var2;
            if (var11.startsWith(var12)) {
               return;
            }
         }

         MioType0042 var13 = this.m$$gh86dV7JnmU4dzejwul4eMKZdzN8KcFAj0HHFEFmxa1ri6ppTOmYTst4lGGp0DbNwHQGqDtoys0DLslpv7JNfELchKMsm196S;
         Boolean var14 = (Boolean)var13.getValue();
         if (var14) {
            MioType0042 var15 = this.m$$3Y4NKm2sKvEvES2iInqlTDHRjOAQjborn0w9jCjjFdIypK8KjsfNfec4gSq6eqWLNcZ7eoiNR3oahsn8RiQddAGhRdcnrN376;
            String var24 = (String)var15.getValue();
            MioType0042 var16 = this.m$$br6mTQ8GJIgbvfe1lr1YZc72QUA3rZXkjvLkxSSYAFcMGDxyeFS9hpmyPD34XkqsP4WtLNMLTaV4i7NoBw8OTd06lIwnW3Ei0;
            var2 = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((String)var16.getValue())
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$6());
            String var17 = var2;
            if (var17.length() >= 256) {
               short var20 = 256;
               byte var19 = 0;
               String var18 = var2;
               var2 = var18.substring(var19, var20);
            }

            String var22 = var2;
            MioType0576 var21 = var1;
            var21.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var22);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1643 var1) {
      int var4 = 612736200;
      boolean var3 = false;
      MioType1557 var2 = this.m$$ur2YDpiprNGmGZpJ5B0i1hmOl7KUWBHFCT3hm9cO9QyIqvmbIS7LrBBQK1OWFoASiFiQaTTquvtezTG8woB4wNQVsLrX5c1BC;
      var2.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var3, var4);
      MioType1557 var5 = this.m$$ur2YDpiprNGmGZpJ5B0i1hmOl7KUWBHFCT3hm9cO9QyIqvmbIS7LrBBQK1OWFoASiFiQaTTquvtezTG8woB4wNQVsLrX5c1BC;
      var5.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
   }

   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0202 var1, int var2) {
      MioType0042 var4 = this.m$$dH1Mgg9BUbwxU98umwfAPzuYhZoKjRyDEIJgPbwUsn7A20GmUzj6acMuHMc1GyMb0rlMXUh6pMzMIpq2RGhV6t1vIdsb7tPsr;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         MioType0202 var6 = var1;
         MessageIndicator var8 = var6.m$$IQzEA2fcXDgP5LvuQrDJTb1Al1Ts0SkI98x7HjoiPnvfRkqNHZajEYvOBWTYMqyK8vxG5nmW5EsXtJ9a9A2gcjkFaRGIoA47G();
         BetterChatModule var7 = this;
         if (!var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8)) {
            MioType0042 var9 = this.m$$FFn7pUpgmZNWjtt0PJRp0gCc3I2Czhx1ZXbKAyrfeNTVajrs3PHW0q0KDmIXSWml1TzzebhYCQZdbPQUk3O7EP1MV8F1Na1pu;
            Boolean var10 = (Boolean)var9.getValue();
            if (var10) {
               return;
            }
         }

         MutableText var10000 = Text.empty();
         MioType0042 var11 = this.m$$OXPGhWcnXW3gm8QhSkSZdGEsWfxR1Pdk9ZEgEKiPh900zqVWtZQ97xwoA9HnH7lZZc176TvClCkBq78Xu72AUWkIgJdWsiBHq;
         String var12 = (String)var11.getValue();
         MutableText var10001 = Text.literal(var12);
         UnaryOperator<Style> lambdaLocal14 = var1x -> {
            MioType0042 var2x = this.m$$oNYoXMHTVuheQeqCR33LtUWXdmuZ0GdoAe9EU5yJ5j9GDlS6zh9ykMUScvRMJVUNUfqiugP13Vf3u8RpggCBvuEORm6tqDDej;
            Color var3x = (Color)var2x.getValue();
            int var5x = var3x.hashCode();
            Style var4x = var1x;
            return var4x.withColor(var5x);
         };
         MutableText var13 = var10001;
         MutableText var16 = var13.styled(lambdaLocal14);
         MutableText var15 = var10000;
         var10000 = var15.append((Text)var16);
         MioType0042 var17 = this.m$$9DZZK9SmjydA38EExdGp0AOskS9Mo0JqyajgHojGTUYrh4PR0vcPaDFzb2sycfC4rRzqOwnqIBKmyrFVnBtsXUtuMaQBJMFRm;
         BetterChatModule.MioEnum1054 var51 = (BetterChatModule.MioEnum1054)var17.getValue();
         Date var19 = new Date();
         BetterChatModule.MioEnum1054 var18 = var51;
         String var20 = var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19);
         var10001 = Text.literal(var20);
         UnaryOperator<Style> lambdaLocal22 = var1x -> {
            MioType0042 var2x = this.m$$0tNjVYp2RzJDaHybcUdYmX0aUpZLsHZCwx0UOT0V0O1iUw87NFtEsNNLrGEWv8k4Q1iI31itgDbYzZvZPU1niuiSYE3qXIUqL;
            Color var3x = (Color)var2x.getValue();
            int var5x = var3x.hashCode();
            Style var4x = var1x;
            return var4x.withColor(var5x);
         };
         MutableText var21 = var10001;
         MutableText var24 = var21.styled(lambdaLocal22);
         MutableText var23 = var10000;
         var10000 = var23.append((Text)var24);
         MioType0042 var25 = this.m$$2GQrfUNcRhNjGiTKaal5y74S7YuZYTh3f8pL2HIl8PowrGDxlDD9z2y5qLxEfrtwx7pFIkAciJ0fErAoFcsOiQPewj1SsqIss;
         String var26 = (String)var25.getValue();
         var10001 = Text.literal(var26);
         UnaryOperator<Style> lambdaLocal28 = var1x -> {
            MioType0042 var2x = this.m$$oNYoXMHTVuheQeqCR33LtUWXdmuZ0GdoAe9EU5yJ5j9GDlS6zh9ykMUScvRMJVUNUfqiugP13Vf3u8RpggCBvuEORm6tqDDej;
            Color var3x = (Color)var2x.getValue();
            int var5x = var3x.hashCode();
            Style var4x = var1x;
            return var4x.withColor(var5x);
         };
         MutableText var27 = var10001;
         MutableText var30 = var27.styled(lambdaLocal28);
         MutableText var29 = var10000;
         var10000 = var29.append((Text)var30);
         String var32 = " ";
         MutableText var31 = var10000;
         MutableText var3 = var31.append(var32);
         MioType0042 var33 = this.m$$6F5jHA73p0Qf8B3GTd3mHClQ02SC3hKxSiYXd6qeeIOGwgm6RYqk6qeIKtmPZLIZuSK8e808RbkkVARphqGWJj2CvSMGBACAm;
         Boolean var34 = (Boolean)var33.getValue();
         if (var34) {
            var10000 = Text.empty();
            MutableText var35 = var3;
            String var54 = ((Text)var35).getString();
            Supplier<Integer> var10002 = () -> {
               MioType0042 var1x = this.m$$OpGuNNt99fMR82AtUdLM4PUsUcfMvpeEEHgwZC3miI9TY8bcy7PCflkVKBejOns2wsNbPrG2GS4DtLTnI6Bn66uMiCuDDGLxO;
               Integer var2x = (Integer)var1x.getValue();
               int var3x = var2x * 10;
               return var3x;
            };
            MioType0042 var36 = this.m$$0tNjVYp2RzJDaHybcUdYmX0aUpZLsHZCwx0UOT0V0O1iUw87NFtEsNNLrGEWv8k4Q1iI31itgDbYzZvZPU1niuiSYE3qXIUqL;
            Color var39 = (Color)var36.getValue();
            Supplier<Integer> lambdaLocal38 = var10002;
            String var37 = var54;
            Text var41 = MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var37, lambdaLocal38, var39
            );
            MutableText var40 = var10000;
            var3 = var40.append(var41);
         }

         MioType0202 var42 = var1;
         Text var44 = var42.m$$8FvRdaEkUA8SOtkPTwajL7omp7JFVoJ1vXqt9231MsmEkBQp94eK8jqKbFQnhr1tuaAtNoRVwlwoPlb3GTzArWbchAzcTFNXP();
         MutableText var43 = var3;
         MutableText var46 = var43.append(var44);
         MioType0202 var45 = var1;
         var45.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((Text)var46);
      }
   }

   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType0202 var1, int var2) {
      MioType0042 var4 = this.m$$nfEpMYcuCssecsvZjE8FObCtXZPgguP2cidCNE65Ci4NXJmHugLlYHoM9lPZ0bKClCUiVGl8qUqOWIL7pBJK369gHU1snV11N;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         MioType0202 var6 = var1;
         Text var7 = var6.m$$8FvRdaEkUA8SOtkPTwajL7omp7JFVoJ1vXqt9231MsmEkBQp94eK8jqKbFQnhr1tuaAtNoRVwlwoPlb3GTzArWbchAzcTFNXP();
         String var8 = var7.getString();
         String var3 = var8.toLowerCase();
         MioType0042 var9 = this.m$$PI3O9meobcnqm8usja0ZdZ02mD8xIhmMwjWpSJeL9C1HA1tHRVvZ0mOWPZpKw9nvturMZtI7RFiKXbp61FU4DpZ9yoxidTvmK;
         Boolean var10 = (Boolean)var9.getValue();
         if (var10) {
            int var12 = ((2057797234 + var2 >>> 15 | 2057797234 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
            String var11 = var3;
            if (MioType0941.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var11, var12)) {
               return;
            }
         }

         if (!this.m$$mhD3qwSeutbS9UrjBEkqVNoBQKRLQhcKti15TWrTRKj1dapqSFkRQ1EG3mvIzTkSE84SkXyJnZSSqfGaufHVfmSQmt1Ov9aYn) {
            MinecraftClient var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Session var14 = var13.getSession();
            String var15 = var14.getUsername();
            String var17 = var15.toLowerCase();
            String var16 = var3;
            if (var16.contains(var17)) {
               MioType0285 var10000 = MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa;
               MioType0042 var18 = this.m$$Hh4Mr7efLIpz6JH6eRJMn4IEvocrDB7NTdFDEuv0eINAeQQ1mGjqxVkkSBtmdigzbADzmYb27qjvRDJjnJ3a47LEgNswA4VQn;
               MioType0478 var20 = (MioType0478)var18.getValue();
               MioType0285 var19 = var10000;
               MioType0401 var25 = var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20);
               MioType0042 var21 = this.m$$vahHJ4Rcq74CLEeJSc1stG9uzu6HtniTq8I1z0c3syT2PtEGfRpehpCEpgLkZSF5WWcEtBhP43bY1vdRucI3e7nfremWLFt2i;
               Float var22 = (Float)var21.getValue();
               float var24 = var22;
               MioType0401 var23 = var25;
               var23.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var24);
               return;
            }
         }
      }
   }

   private void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(MioType0202 var1, int var2) {
      MioType0202 var3 = var1;
      if (!var3.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         MioType0042 var4 = this.m$$PI3O9meobcnqm8usja0ZdZ02mD8xIhmMwjWpSJeL9C1HA1tHRVvZ0mOWPZpKw9nvturMZtI7RFiKXbp61FU4DpZ9yoxidTvmK;
         Boolean var5 = (Boolean)var4.getValue();
         if (var5) {
            MioType0202 var6 = var1;
            if (var6.m$$8FvRdaEkUA8SOtkPTwajL7omp7JFVoJ1vXqt9231MsmEkBQp94eK8jqKbFQnhr1tuaAtNoRVwlwoPlb3GTzArWbchAzcTFNXP() != null) {
               MioType0202 var7 = var1;
               Text var8 = var7.m$$8FvRdaEkUA8SOtkPTwajL7omp7JFVoJ1vXqt9231MsmEkBQp94eK8jqKbFQnhr1tuaAtNoRVwlwoPlb3GTzArWbchAzcTFNXP();
               String var10000 = var8.getString();
               int var10 = (753636381 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
               String var9 = var10000;
               if (MioType0941.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var9, var10)) {
                  MinecraftClient var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                  Runnable var12 = () -> {
                     MioType0285 var10000x = MioClient.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa;
                     MioType0042 var1x = this.m$$EbegW6uL4JFIcoCl1gmqRdl7rNG4PkHqL2M1OhbYZyrtpPuqIOUW99XloDA1CwJgERHEV8z0HSYeKRC73x8zNDnWC6EAmZyzX;
                     MioType0478 var3x = (MioType0478)var1x.getValue();
                     MioType0285 var2x = var10000x;
                     MioType0401 var8x = var2x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x);
                     MioType0042 var4x = this.m$$vDHr2KvngSobO7yi0Q66m5DjqpQAACvOm3M174BJEJ0v6yZoGH9Gh1brBpSbBGmt7cOA0UkvWL5EN4IUQzGU7mUb3Z90WTGLp;
                     Float var5x = (Float)var4x.getValue();
                     float var7x = var5x;
                     MioType0401 var6x = var8x;
                     var6x.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var7x);
                  };
                  MinecraftClient var11 = var13;
                  ((ThreadExecutor)var11).executeSync(var12);
               }
            }

            return;
         }
      }
   }

   private void m$$LIAsy6bwWqc0f071VWN3bMC7VoU6saDDfLBLIpXC1QemrhTSHA7Ozmt2LuszVEyhqeCAZ1impKCRHIOuXICXIGhq0HcXk8Mkj(int var1) {
      int var2 = (116659513 ^ var1 << 3) + 11085316 ^ var1;
      int var4 = Integer.reverse(var2) - protectionSeed;
      BetterChatModule var3 = this;
      if (var3.m$$PBRbSptTefBn1baiuBa9gD86kQ2fWonvDLtY3BQtwIRLn4lCjinECFsWdCYYxWGFNLRoj0it8xRQ7gkV9ux4D3aJJaawsS6UO(var4)) {
         MioType0042 var5 = this.m$$0HBqcm8x5yfMtLrOfOtpyNZYIzsVfPGtfvWTEWv52IsHqYXqfQcV7kfIa8ZSIAKN3JfD6XJuoK3hj6XfWxvmqk7SUAOiuOnnV;
         if (var5.getValue() == BetterChatModule.MioEnum1055.BOUNCE) {
            MioType1557 var10000 = this.m$$ur2YDpiprNGmGZpJ5B0i1hmOl7KUWBHFCT3hm9cO9QyIqvmbIS7LrBBQK1OWFoASiFiQaTTquvtezTG8woB4wNQVsLrX5c1BC;
            int var6 = ((1614069934 + (protectionSeed - var1) >>> 6 | 1614069934 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
            int var9 = Integer.reverseBytes(var6) ^ protectionSeed;
            boolean var8 = true;
            MioType1557 var7 = var10000;
            var7.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var8, var9);
            return;
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MessageIndicator var1) {
      return var1 == MessageIndicator.system() || var1 == MessageIndicator.singlePlayer() || var1 == MessageIndicator.notSecure();
   }

   public boolean m$$PBRbSptTefBn1baiuBa9gD86kQ2fWonvDLtY3BQtwIRLn4lCjinECFsWdCYYxWGFNLRoj0it8xRQ7gkV9ux4D3aJJaawsS6UO(int var1) {
      BetterChatModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$OII6ylnry7oyi0d56IE6aGq8juDljZgyo1giQ3pASz5xDxDkMoBCWdE0SuYUubCWrOphubVBILPQBRqoDScIZw2zLiGruHnDE;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            return true;
         }
      }

      return false;
   }

   public static BetterChatModule m$$WuDospNfxGJfkxfKsKMQgu7o9oU0NnSmoy4lEc9idqRozzRYh27eRiezJxpHpMLS045WzFRCQSzTMaGvQ3ikq5UxL1chNLdEO(int var0) {
      return m$$4AlCG8MPTlHKtbdshJYsWMroViDNTnSklMHxfqdGJBzz3YpNx3NHdRZwlG2Babhh6bSuscZifkCQTyXfNB7R7swU2EvTbFNZr;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void f() {
      m[0] = ":y.\u0002wu:y9^{z 29@{o'Cm\u0019#-";
      m[1] = "+0\"r,9%9ez+\"h8(;6$3a;r\u0006\u001124u[\u001c'(\u0013|yp.?<}*\u001d!p3e{\r:3\u000fIx$\u0017*6bh7&-\u0013Ne\u00158q`x[<\f\"\u0017ZL'\u001c\"\u0013ue7'\u0013`Yr*!u\u0000|N\r8\n\u001ehw\"8\u0010\u0013b~)\f\u00177XE#";
      m[2] = boolean.class;
      n[2] = "java/lang/Boolean";
      m[3] = int.class;
      n[3] = "java/lang/Integer";
      m[4] = void.class;
      n[4] = "java/lang/Void";
      m[5] = "\u0018~wG>\"\u0016w0O99[v}\u000e5,3X\u001e\u001b1}B\u007f\u0013\u001b\u001e\u001bLz*_\u00008MB\u000b^g\"FW)^;\u001c%,\u000eY?\u00076*\u000f\u0018\u001ct;i\ni3</B\f]\r\u001f!T\u0000[\u0001\n\u001d^m}9) l(\u0019$\u0003#O7\u007f4\t!H\u001f\u001a#z\u001btaD?\u000e&Y+^\u001c";
      m[6] = "J\f\u001f:\u0005uA\u0003\u000eubwT\b\u000e>Y";
      m[7] = "\u0017/x\u001bET\u0019&?\u0013BOT'rR\u001cl4\u0010\",\u001fZ? o\u0001\u001f\u0002Hx>\u001d`A\u0010:\u00028zTI\u000f\u001e1dK\b-%8_R\u0003\u0007\u001a\u0015Ev :=\u0003vUB\"f\u0005\u0018S>&d'Mn\u000e\u001e\u0010BmP5)2\u0006j\t \u0019\u000e3tk3\u0012o0ep5r`\u0011]C\u0017%1?H";
      m[8] = "N\"FXRoE-W\u00173aN&SM";
      m[9] = "{r\u0018fk'u{_nl<8z\u0012/3\u0005@e\u0005nH\u0012qOBFT\"w/bIR~u\u007ftRp0U w2G2Ss`xo$cBcNd.$#s;l9z&Uxn\u007fg#bG7\ndZ\u0001cp\u001f_&RrE<ZRfy{\u000fA[DYo, s[Nm R/N<k";
      m[10] = "\t\u000eN)Tl\u0007\u0007\t!SwJ\u0006D`Nl3\n\u0017!^;U\u0003\u0016\u0013k4\n;40HB&[\u0004=JO\\\u0019\u00132Qf\r#Q4T0()7&tmUR\u0006w\fI\r\u00180\u0005jo7\u0012:7MQ\n\t-#Pb=ZS|e4R%&ue2=\u001a5\bGq\f&\u00150HWP\tR\"\u0005";
      m[11] = "\u001ff(~Qk\u001ff?\"]d\u0005-?<]q\u0002\\ne\u00054";
      m[12] = "\u001b_T\"\u0019[\u0005WNmEK\u0016[ZmgO\u0005JG1Y";
      m[13] = "]\u0000*ob[V\u000f; \u000f_V\u0013\u000fk=BR\u000f?k";
      m[14] = "TF\u0019Xc<JN\u0003\u0017?,YB\u0017\u0017\u0000(JD\u0007\\?";
      m[15] = "J5F\u0006W\u001bD<\u0001\u000eP\u0000\t=LOuE}\u001b<RKEi\u0011+\u0011F&~3X\u0003\r1D\u0011+ U\u000ew\u001b<\u001c\t\u001dR8\u0012-\r\fU\u0017\u0010\u0013\nGa?-\u0001m'^1?]d\u0011L\u0015!'y\u0019_488n5M\u0004\u0019\u0018U\u0010a6;\u0007\n\u0012k7[\u000e\u0007D]#<-\r\u001fA\":SY";
      m[16] = ",)trL\u001b'&e=1\u00034!lt";
      m[17] = "M\u0005)\u0000\u001b\u000eF\n8Ow\rH\b:\u0000[";
      m[18] = "\u0016\f\u001a8#1\u0016\f\rd/>\fG\rz/+\u000b6\\#xi";
      m[19] = "9\u0001;f5\r7\b|n2\u0016z\t1/j\u0003`\u0006&g2.\u0003=%~hR7,OM\u0014\u000ea*PG\n/e!BC\u000f-\u0001\n}c,\u0000.+Ps,\t\u0000\u0016vDi\u0004\u001dQw{0\f&\u001e-\u007fl\n\u001e\t,@$\u000b\u0003\u0000Wa\u0011[3]]`\u001eQ\u0001WW3d\n\u0018\u0006~A\u0018%?P\u007fN%";
      m[20] = "4\u001f`t\u0010a:\u0016'|\u0017zw\u0017j=!80\r?N.V7I-UHT\bH6r#=\u00002|OMW\u000eJ\ni1A5N$w\u000eY\u001e(8k\u001fX52;Q/L`4zp/{\u001b,~S6:5\u001d?^\u0016<\u0003\t}\u007f\u0001Ak\t}l\u0001i N\u0002h\u0015F+5%N?fh\u0014\u0002}4";
      m[21] = "b\u0002EB\fob\u0002R\u001e\u0000`xIR\u0000\u0000u\u007f8\u0002]Q";
      m[22] = "i\u001c$\u0010Qob\u00135_-vm\u00133\u0013\u0013f";
      m[23] = "\u007f\u0010IrLqq\u0019\u000ezKj<\u0018C;`]e0\u0002sn(]\u0018\",IY}\u00116yk&$2\u0003t\\O`B\u0010k\u0010pp\u0006\u000fIl[\\\u0013\u0001XgQPB\u0012ugQJ1\u0000uDMa\u00143XdIW\u0002\u000e'hWC\u0017\f^o) \u0012\u000fI\u0013Gf%-sBx& PRi{FL\"Rd";
      m[24] = long.class;
      n[24] = "java/lang/Long";
      m[25] = "\u000e\u0017\f<\u0014V\u0013\u0002T\u001eU[\u000b\u0004";
      m[26] = "(H;0_3(H,lS<2\u0003,rS)5r}+\ni";
      m[27] = "\u0014A\u000f;# \u001aHH3$;WI\u0005r\u000b\u001fJ\u0015c\u0010\"-+\u001co\u0013z,\u0017sX>$|\f\u001dU\u001a\u001d,5HC\u0004.#LLj`0\u0001\u0017HE.~\u001b:KC$\u007fy2KY2$$1io\u0004$:A\u0011P1\u0000z\u001ao\u0016\u0006\u007f\u007f\bw\u0016\u001c\t?AeN\u0017\u0018<!PL\u0015/{NH\u0019\u0000\u0012";
      m[28] = "g\u001fRR)\u0003i\u0016\u0015Z.\u0018$\u0017X\u001b\u00108@K\u0012\\w\u0016@\u0015\u000e]r!\u007f\u0000\u000fF1\u001dh\u0016N\ty!M/8v\u0015=X=8v\b.8HMu\u0019=9\u0019D\u0007\u0016\u000f~\u001b%R6(c/K{q_O\u001c\n\u000b\tX3\u0014\u001e\u00066UIO9O\u00046>N9f\u00159s0/\r\t8<,\u0004H\u0012";
      m[29] = "1N:q<*/F >]=1J/da";
      m[30] = "*\u0012\u007f\u0014%[*\u0012hH)T0YhV)A7(8\bx";
      m[31] = "\u0001O0&Q!\u000fFw.V:BG:oy\u000f\u001fs.=J,?BQ\u001e\b?\u0007_||Bv\u0018\u001ap\u0019V\u0004]PK\u001a`\f'ojx@\"6HO\fl\u000f-r&\u0018H\u0006\u0016Cg,Z#[\u001f(xt/\ndS1P)\u001dAK1\u000e\u007f\u001c\u001b}$\n\t\u001b\\}y\r\u0007\"mD\tj{\u001b\u0012(-}";
      m[32] = "l\u0005\u001d/\u001fgb\fZ'\u0018|/\r\u0017f1EW\u000b|p\u0000Oo\tTv.YQ\u0018F\u0012\u0011mPTP\t4gV1\u007f\u0000\u0000KK\u0001\u000b,1[I\u0013q,\u0011;U\u0016j\u0007\u0014_1\u0017\\%?0I7B\u000b\fKI#\nv\u001bip\rBr\u001c_rSw58{U'J\u00174PIPa\u0016.0x%Ww\u0015";
      m[33] = "d\u0011)\"udj\u0018n*r\u007f'\u0019#kY{_Gf'x>8A` paN=u$UsS\u0018S\u0005vO_\u001fW-v]0\u0004}6uS[E79V|1Ff\u0003~AX\u00177z.lF8V\u0004}G}%f\u001d^}0$D\u007fuD{;l$hig1W-_9y2}\"Ng`E}\u0016X";
      m[34] = "x\u0012\u0013N<\u0004s\u001d\u0002\u0001T\u0004}\u0012\u0011";
      m[35] = float.class;
      n[35] = "java/lang/Float";
      m[36] = "eKl\r<~kB+\u0005;e&CfD\u0000va\u001c\u001262G_K\u000fW\u001c)M\u001b:\u0011\u0004x<\u0019*\u0015 ep\u001a\r6\u001fS\u007fVq\u0013\u0017Zn@\u000b'\u0006Ca^\u0001R\u0010Taz\u001a\u000e\u0005Pr}4\b\fb9v:\u0016${;Y\u001a\" kMxq\u00016 re4\u0016\u001ch~Zu)frA\u007f\u0017\u000b`";
      m[37] = "NBi\u0014\u0013lPJs[[lJ@k\u001cRw\npj\u0005MuMFm";
      m[38] = "7\u000eNxe\u000f7\u000eY$i\u0000-EY:i\u0015*4\u000fd=V";
      m[39] = "l\u000f\u0018\u000e0yb\u0006_\u00067b/\u0007\u0012G;wG)qR?&6\u000e|R\u0010@8\u000bE\u0016\u000ec93d\u0017iy2&F\u00175GQ]a\u00101\\B[`Q\u0012/O\u0018e =g[3c\u0014\u0003DU%o\u0012\u000fQi/\u000247rT\u001dGP*XW>X6:RU9pS-!o\u0005\u000e\r1UR(D\u0017\u00122lN\u00127\u0011Ob0\u0003\r\rxh\u0002]\u00021\u007ft,o24Rs>PW<c3.u2-Ro\u001aW\u0013.WB\r{\u0012j\u007fu\u001flS,'v\tlZ\u000e{L)o)iEu]C\n\u000etd%e\u001a\bNP8[-:}[\u0019{\f\bbR\f@\u0010n!O(_.";
      m[40] = "O,s;A\u0019Q$it+\rQ(";
      m[41] = "W^ysqlIVc<9lS\\{{0w\u0013jas-`rOj`>mRM";
      m[42] = "[$-@&I\u0017\"{MJC\u0001#\u001a[._\n_~\u000e5@\u00005-\f5\u001dg";
      m[43] = "\u0002a^\u0000Fg\u0001>R:M0\\|JkBZ6|F\u000b\u0012G\u0012~Da\u0013[<{e{GqJ;hyQs\u0010}YJXS\u0016\\_Cf&\t?f~z!\u001fSrCEZAj_\u0002uW\fic\u0000Va\u001ez\u0012Fk|\b|Ea\u0015\\!dx]U,K\u007fL_\u0011y\nzFGp!\u0014A#\u0003Fr\u001e=A\u0002Tg\u000e\u0003\u0019\u0006W~\u0017iJ\u0004W#p9_F\u0013-Hj@QJ\u001c";
      m[44] = "Em\u0011}\u000bn\b9U1ah\u001d)A,\fwtdK1\u001dwJhE5\f\r\u001d<E3\u0018=\u0006)H3a";
      m[45] = "\bb3.(bK$=\"\u0018\u007f\u0019rc(_kS2o\u001cJY\b\u0003Q+#'wgr7}e\f$3<FU\u0005;n\u0012%_Kd]\u0016ZPg\u0012C\u000b ^d\u0000Hpv Kg3%AtXa8&J|\\fNwW]R&|\u0000!Hl&^5sWxcM!ixU:\u007f=Xap\u0019=LrbI?||#j\u00057\u0003v$eW9i%&e\n^90d!\u0004fj/sx5";
      m[46] = "Q]_>m,R\u001d\u0001$\u0012yAHT\u0001i'09\\\u000f[n&\u001b@#\"Y\f\u001ba\u0011hW\u0012:A%v{\\)\u007f\u0018hY\nZ\f~Sy0\u0003_\u0006)G59@%-M\t\u0019]3]dPTy{mU\u0011\u001fG\u0001YSQ?E>\\d\u0003\u000eX#\\^)'q\u001dpR\\\u0018eqqn<>\rA~x\n]S oy]\u001d={.c\u000f\u0003W(,cRd\u0007=n'\\\\T\"y~m";
      m[47] = "9\u000f\b\u00172d6\u0010I\b\f0|By_<+0\u0014|T1\u0007\u0000(X\u00073i\u0015/Z\fA>6\u0013j\u000bn?+\u0000U\u001cRm7\u001fI_1\u0018\r\ft<^j\u00132\b\u001cp\u00116^\f\\K>(*s\\P5\u00162o\u0002p>\u001f\u000eP\"]<;\rh\fB>\u0002<S4Q\n\u001f\u0011m\\N\u001f\u000b>lef-,\u000fHU7%`\u00077";
      m[48] = "\u00148K\u001ck1U\"\b_\u0010c\u0000<m\u0019jm\u000b/6\u000fhp\f?\u0006^`<\u0004@";
      m[49] = "pXdFffs\u0018:\\\u00193`M^sC<\u0017\u0019zet8\u0006\u0007?Sp71+o\bv\u001a|_e`#8\u0013\u0006`GU\u001200=s@*3 \\}\u007fj(*dX\u007f\u001b\u0007/}fu\u001d\u001d0vfV\u0018\n%\\^{n-\u001d6IC\u000fs\u000eeg(+<]J\u0002p\u0014\u000e\boFb\rr<A9#j3\u0003aSph3^\u0006\u0000w8\"_d\u0001e-2a";
      m[50] = "We\"49\u0015T%|.F@Gp\u0019+\rG.\u0001\n\u0014&x\b\u0001)5=bU\u0000p\u000f%@\n\u00060(\u0001WR\u0002\u0019\u0007vk+\"\u001d/%O*\f\u001b)yL&\u0018,\u0000\t\u0018&f{' l\u000f-&0#k$\u001bx{-{\u000f;1rzu\u0002'\u0004s\u0017d'\u0003\u0012\f\u0019U4a\u0019\u000f|b6=pK*A\fe.*;@[%@qzZ\t;*\"xZT\\z7:\u001eZd)(-Gk";
      m[51] = "Z>C[jX[%\\[\u0012[Hmlibn=\u0003\u0017B]|\u000e=\u001cBJS\u0007\u0000{\u007fH[\u000f?\u001fxWg\r\u001dG[UDY\f\u001a|Uz*\u001c@CQP\u0004\u007f\u001adC{\u000e\"\u0018H*\\\u0007\bK_/z.8a|hU\u0014\u001bO\u007frL'{\u0019^bS\b,Fpv\u0005\u0014|EVyU\rp_9+P\n/\u0018[*B\u001f?&";
      m[52] = "Qi4M\u00189R68w\u0013n\u000fvu\fI\"iq616:\u001ak\u001761\u0018e[/*;\u001c\u001fat,\u000e\u001bYl\f,\u0016\u0019oO3\u0017\u00102sG&&I)fT\u0015O\t)`0\u00143.\u000bDs\u000f\n\t>Xh\u0011.;\b|S\";\u0007{ZM+\u001b\u00173@z-\t\u0004\rio\u000bF\u0014\u0010y1I\u0010\u0014.@g.\u001a\u0016 _\u000b";
      m[53] = "J\\\u00139CwTK\u001bp!KaM;\u001a@rJVW\u0011\u001c [u5\u000f\u001e@|R\u000e0D!\u0018u\r9P!|uP+hBTk:v^@lx\u0003 \\}g\u000b\u0000wotkR%1mc|Z7\u0017ybze[\u0001e|e\n\b1Sw\u0019v\r\u0016q_K\f;\u0010aror\u001araiEy*KA&\u001bDZ.D~NIjq\u001dfGR\u0000\"\u001ff\u001a5";
      m[54] = "@\u0004BA\u0015\u0016\u0011\u0018\u0012Jh\u000fSJd[6Q\u0016\u0006E\u001eQW\u0010\u0001MA'+\u0005\u0005hS:\u000e#$Ko6\t'\fK}Y\u0012\r\u0017Hs2SG\u0018k\\XP\u0016\"Ca1\u0001G[\u0013L/.&%@g\u00143\u0016<c]Y24^Hd\u0012-\u001c\u0005UI\u000e''\fb\u0019\u0010$\r\u0003sG\tS\r7e#XW\u0012WO\u001f\u000b\u0015\u001a\u0007)";
      m[55] = "\u001b5H|r\u0001Ha\u0012.\u001d\u0000\u0015sS-g\u0017>mH\n`\u001e\u001c\n\u0010sq\u001f\u0000s\u001fpz\bx4\u0011 x\u0002\u0001;\u0012+oz";
      m[56] = "`+\u001ci\u0012\u0018ckBsmMp>\"V<C\u000e/\u0018J\u000bI<q\u0017v\fU\u0012C's!R\u0000|B{\u0010\u0012\u0010Y'j!N${\u0006i$c3W\u0007-\fT!@FkTW7@OI\bm\u0017C<.6Tco\u001fI\u0007E\u001bI\u000fO=q\u0006w8}\u000ez'W\u0019O\u0011s2l\u0005)Rn\u0016s;\u0016PY?o\u0014.\u000b\u0011 \u0012Gx\u0003FbpFj\u0016V\\";
      m[57] = "~+\u007fLKeo*(\f%a>cY,WI[uv\u001euH}\u0017%1[yK5T7yn+\u0006|Ly\u007f*\u0014{4\u00144bpX\u0017BeJ)f\u001b\u007fgk\tX'Lf_\u001ef2o[N\u001e]\fTG\"1h:\u0018bw\u0010%8^Tn\r)\u001c\u0014M( s\u0017FJ{\u0015W4BM.pWu\u0018uq2rMC=nO";
      m[58] = "h_\rJj3)EN\t\u0011k|[\u0010T}Y+\u0018N\u0002*\u000e{_\fRn>*W@Z\u0011wiZ\tH,6s\u0019J3";
      m[59] = "\u0003]63\u00100\u0005Dvt+/\u0005BjhG\u001dT\u000560\u0010J\u0011FwvPwP\\45+";
      m[60] = "/L*$JKyI2\u007f8\u0014/W3{T&~\u0013k$\u0000q,Rmb\u0001I3\u0013lf8K>Wh-\u0000\u0018!@1\u001c";
      m[61] = ";SeG\u000f!x\u0015kK?6k\u0013\u000bL[$kok\u001aS<~\u0016d\u0019X+\u0006";
      m[62] = "1o>a=e2/`{B0!z,#\u001b\u00151\u0012g~$8|g%s\u001b:Q,>A\u0005$a\u0014\u001a]=\u0016F\u000e\u001e_-\b|f\u0004_\u0004\u0015A.>'\u0013\u00115\fcG3\u000fl*\u0011L+o\\/\u0019Es\u0017Qmlzz4h*``807l\u0010z\u0005?Q'mx\u000b\tPo>e/iA\u0019'\u001e.1jo2\u007f?0=/\\$~*o16w|*2Vfb>n<n5})7\r";
      m[63] = "eImHij>\u0001r5f?$XiYTng\u0003?\f\u0003o)[s_;4aD\u000e";
      m[64] = "f7LQUx=\u007fS,Z-'&H@h|gy\u0017\u001d?}*%RF\u0007&b:/";
      m[65] = "\u0015\u000bbM\u0017a\r_\"Os\"\u001a\u001e\u0010Y\u001a&\u0011beM\u001d7I\u0000d_\b'wX`\\\u0011>\u001d\u000bb\\LYM\u001e \u0018Ba\u001e\u00017As";
      m[66] = "UA'3`#KT70\u001fqW^ ,AvWD$Px}_Z%7r\u007fQEI";
      m[67] = "Tr\u0016WL\u0019EsA\u0017\"\u001d\u0014:A \\\"T\u007f<\r\u007f1\bM6\u0012A di\u0018\ffG_s\tQ`6fq3W\\(Aj@T\u0019A}m\u0014#A2an@RO;\bt\b-H6ap\u0011\u0014\u001b\u0004E\u007f8\u0012d\u001fbH\u000e\n]\u001f`r\u001bUm$J_\u000b1H\u0013X_\u0003\u0005~6~F)nI\u001b\u0004*J\u0014O\u0002Dmq";
      m[68] = "\u001fhC(\"\u0017\\.M$\u0012\n\u000ex/\nC\u0004pi\u0015\u0016t\u000eB7\u001a*s\u0012l\u0005*/^\u0015~:O'oUn\u001f*6^\tZ=\u000b5[$M\u0011\nqs\u0013_\u0006K7+\u0010I\u0006B\u0015w*i\u00051rI\u0013\u001d)\u0012\u0015x\u0002e\u000f\u0002\u0013B6x15!q=Y\u0011\u0014\u0013n4L*\bu-)h56Jx\u0017^5\fz)\u001f\u0012=s(}\u0001F(\u001aw#\rHTNv\"\r\u0012,\r0,\u0001\"";
      m[69] = "\r4pj\u0004\u001a@`4&n\u0012[i3:\n\u0014<f3'\u000f\u0006\f7;k\u0007y\r4pj\u0004\u001a@`4&n";
      m[70] = "$<W)R\u00181b\u001dc\"\u0003-pMvN1y2\u0012/\"\f8pLn\u0012]0<D\u0011";
      m[71] = "\u001b8c\u0010,Y\u0005/kYNQ\u000f4G\u001f\u0011q\tmB(\u0012n78}/ k%,t\u001b\u0012{(\r{><n\u001d\u0016@:\roM\u001e\u007fS\"T9;c<,WK6!#\u0011hL\u0016%(\u0013T\u0010iq$ g/=&:sL>/d\u0010w\u000b::^/*x\u000e,E\u0010\"]5\nT/4M\u000f5hbp\b\u00184b\u001b\u007f\u000b\u0013#\u001aX2KO`\"\u000b-\\\u0016Q";
      m[72] = "nFei%x~\u0011~wO b\u0004dr#\u00124F=.~E5D{w(/fF{*O$1\u0019x\u007fr4f\u0002f\u0015";
      m[73] = "\u0012xtrrt\u00132$q\u0000jXoRHOU4~P{]rL/yp:M/\u0004di^b\b\t@FBu22dfCp82|OMe\u000f\u001cD[gU>|[}:JHxcmf\u007f1;SJ]bKrPH9E\t [/AR\f~x*[F91`}nt\u001d\u0000/H=D=\u0000{\u0016gm\u0018 sqmo\u0016?\u001f,|sOr'\u007fcd\u0016C";
      m[74] = "l\u0016K=S\\oV\u0015',\t|\u0003m\u0003e\u0017!\u0011C=s\u0015;\u0017Gz\u0013U\u000epoyF)\u001b\u0010w%qR+Fe\u000eB(\u001akh:|'ivD'V\f\fti\u000b\u0013+\"JUxh\u0011+]w\u000f]\f)Bb\u000b~U1JQ\u0001g6\u0010nn?|-\u001b\u007fh\rL\u0015hoB\u0012O\\\u0015LKB\u0016P/MN(ER/\u0010)xP\u0010k\u001e\u0011+O\u00072/";
      m[75] = "s\u0001R\r*b\"\t\u001e\u0005U.~=I\u00138(R\u0010U\u0001U8a\u0005O\u0013eiiIGl";
      m[76] = "\u0006<vV\u001f`\u0017=!\u0016qdFtx/\n:7\u0005p!8s!'l\rAD\u000b'M?\u000bJ\u0015\u0006m\u000b\u0015f[\u0015S6\u000bD\rf P0d7?s(JZ2\u0005l\u000bNP\u000e%q\u001d>yWhUU\u000eH\u0016#k/:NV\u0003i\u0010?y\u00042t\r?C.\u001b]3\u0013O[$I_\u0012s;\u0002!o\u001abVd*\u0015\u001c{\u0016#\u0011U\r}Qi)\u0006\u0012j\bX";
      m[77] = "\u0016C7\u001aZ%ZEa\u001760C\\#\u0005q *\u0002b\u0017T)@Q`\u0017\tN\u0016C7\u001aZ%ZEa\u00176";
      m[78] = "\u0011@NBC%\fK]\u0000'<P\u0006c2v2.\u0017Y.A8\u001cIV\u0012F$2{f\u0017k# D\u0003\u001fZc0af\u000ek?\u0004CG\rn\u0012\u0013oFIF%\u0001x\u0007\u000f\u001e&\u0017x\u000e-B\u001c7{}J|%CW^-M4;qN+w\u0000&Oy\u0019D\u000b\u0007oX+[\u0002\u0012TDM\u0018\u001f6KzrM!\u0000K@B\u001c)LC?\u000b\u00173\u0019FG\u0019\u001f?\u0019*_\b\u0016f\u0003W\u0005\u0017Y%|A\\N\u001bb\u0006GE\u000e\\Y";
      m[79] = "Jc9uX{\u001bku}'0]q>h]*FtE.\u001b4B|/}\u00194\u001f\u001b\u007f(X)Gq,*Xt q=hF4\u0010 5$NK";
      m[80] = "95\u000f&M-?,Oav2?*S}\u001a\u0000nm\u000f%NW8.O{\tgi&\u0003sv.*+JaKo0h\t\u001a";
      m[81] = "=^~e\u0014\u0001%\n>gpX$k'd\u001f]2[@2\u001eW1\t\"3\fB!7";
      m[82] = "F  dKtE\u007f,^@#\u0018;&?Acs#0\u001c[Jx\u0006 :Uc~\u00063\u0007b]\u0004\u007f\r\u0014gvf\b72{wu%m`yC\u007f%#%erj\u000e\u0013\u0010\u0014UP\u001c\u0018\u0012~5j\t\u0003<WWW\u0019>\u0013\u0018wT\u0006a\fBsv,d\u0012~qp\f\f\u001eoII\u0003\r4Jm^+]gKaZ|?fYtJBgbZmS(4`Z04x!\"\u001e>\f+>5G\u000f";
      m[83] = "tPik&0i[z)B)5\u0016(\t\u00043|]H\u0012yvit$\u0002\u001a\nkp]\u001c'\u0017y@{g\u0000p_\u0007Z<?\u0007HpR+~>)~S%\u001d\u0002EaU;(\u0003rZ!%\tryj $\u007f\u0000g\u0007'\u001996XWI\u0000-\u0015[D(\u001f/\u0016H\u0007|\u0012\u007f\u000b CZ })BHv[(4e[gky<)S\u0018a~3{]r2|3&:!5,\"'X '92\u0019";
      m[84] = "ZPCjj\u0011\u0000O\f)\u0015\fSQ\u0012\u001er\u0000W*Hij\u000e]@\u001bkjS:";
      m[85] = "^U\u0012A!,X\b\u0011G[7\b\u001c3n\n9v\r\tr=3DS\u0006N:/ja6K\u0017(x^SC&hh{6R\u00174\\Y\u0017Q\u0012\u0019Ku\u0016\u0015:.YbWSb-Ob^q>\u0017oa-\u0016\u0000.\u001bM\u000eq1?ck\u001ew\u000b\u000b~U)E8\u0000_u\bw'\tJN\u0014\u0011d\u0014nQ*. hU\tP\u001346AIoD#.EO_\u0015+bM0";
      m[86] = "/\bU\rq\u001ac\u000e\u0003\u0000\u001d\u000b~\rQ\u0005f\u001c\u0013I\u0000\u0000\u007f\u0016y\u001a\u0002\u0000\"q)OC\u001dz\u001bzMC@\u001d";
      m[87] = "B^yUxoS_.\u0015\u0016k\u0002\u0016T\tNkVf &W3i\u007fR\f.\\svW1rAHvU\u0012IhKzB,r^JFs2XG\u0015|p\u0006Y_a|g<hBwcR=g|l~E\nFB\u0017\u0005.UDUHsg='PCG\u007f3TmB\nx\tN3HWS\f{@NU\\lnjAUa\n|oW\u000b\u001e";
      m[88] = "x\u00051B\\u4\u0003gO0d)\u00005JKs\u000e\u000f$]K\u001e~B'RWt-@'\u000f0$x\u0001:WZwz\u0001g0";
      m[89] = "BO_\":l\u0013G\u0013*E'T^Y?>\u0003IKCC/$TV\\s~,\u0018^#z+2F\tA{9'V7";
      m[90] = "v>my\u001ap ;u\"h/v%t&\u0004\u001d\"d(qh.+#,1\u0016;uifA";
      m[91] = "[V}\u0010B*PD)\u000e)=\u0013\nH?x3m\u001br#O9_E}\u001fH%qwM\u001ae\"cH(\u0012TbsmM\u0003e>GOl\u0000`\u0013PcmDH$Bt,\u0002\u0010'Tt% L\u001dtwVGr$\u0000[u C5x}e&y\u0001eCR\u0014J\nDcs&U\u0003QXo@\u0016\u001euGQ\u007fLiB@yO\u00123\u000fD\u0014\u0019\u00123[To\u0018XcX&";
      m[92] = ")(1\u001fA\u001c,g \u001a%\u0014%\u007f4\bL\u0018\u001cq4\u0018H~{v>\u000b\u001b\u001czd+\u001b%";
      m[93] = "KP|*\u00003\u001aX0\"\u007fhFN|\"\u001eeZ(1*\u0002\u007f[\u0016=$\u0006n!\u0011n%\u0011=C\u0010|0\u0001\u0003";
      m[94] = "51X\"> .$U\"Gu5$\\=*k\\aY3).>`K&9\u0010";
      m[95] = "jc\\pZ)lz\u001c7a<l|;0\u001b2go`&\u0019/`\u007fPw\u0011ch\u0000";
      m[96] = ")\u0019\u001f-%\u0015x\u0011S%ZA.\u0007\f0:%y]\u001c.=O*_\u001csZ";
      m[97] = "\nFW\"dGQ\u000eH_k\u0012KWS3YC\u000b\b\tf\u000eBFTI56\u0019\u000eK4";
      m[98] = "\u001a\u000bz<w.\u0015\u0014;#Iz_F?4\u0015G\nS(\u0001,r\u001907\u007fyu\u0001/\u000e\u00164D*\n(!\tBM%\u0001\u0004\u000b~*/\u001f\u0011\tCN\u001b\u000f\u0017%N\u001e\u0018&3\bq\t!\u0002!9\u007f.4?\u0007\u0004^\u0012;\u0004*\u000f[\u0001-\u0001\u001f\u0014Y\u0015\u0005\u001f\u0003uN\u0019\u0007*+-{<\u0015\b\u0001.q#V\u0007N#g\u000f\u000b:~roC\u0003Et5cH[}'*t\u0011j";
      m[99] = "}yQ-x+<c\u0012n\u0003si}L3oA=9\u001ci9\u0016ob\u0010h8li{P/\u0003o||U/>.f?\u0016T";
      m[100] = "bP\u0007;&k#JDx]3vT\u001a%1\u0001!\u0017DsaV`PD$=4kOD2]/cU\u00039`ny\u0016@B";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "BetterChat";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to customize your chat as you please.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "None";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "HighlightColor";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "PMSoundMode";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "PMVolume";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "\u0001\u0001 \u0001";
   }

   static {
      String[] var26 = new String[]{
         "\u00c4\u00ediA\u00e1",
         "\u0015\u0089\u00a7\u00bfb\u0006\u00f5\u00a4\u00f5\u00b7\u001cY\u00c8\u00f1\u00f8ocB\u001e\u00df(A$=4\u00ec\u00a5mO\u00f2\u00a50\u00a5k/:\u0088#ZG\u00e9Cus.\u00d4\u00ed\u00a9",
         "\u00007\u00e9\u0001",
         "1\u00ec/\u0016\u00a9.\u008a+\u00d6\u00e5=",
         "\u0001\u00c3,\u00f3u\u0089\"\u008f",
         "M\u00c2\u00a8x",
         "\u00e4\u0019\u00e2\u009e\u00c3[\u00f2?\u0014\u00f6",
         "Z\u00b8m;Jk\u00cfA\u0006\u000eU\u0086GC"
      };
      e = var26;
      String[] var27 = new String[8];
      f = var27;
      long[] var28 = new long[]{
         -355092503462222469L,
         -7105196720023203414L,
         4622815330451323220L,
         6986648918841829980L,
         8085339023784401976L,
         -4505135251311731537L,
         1172360503402790751L,
         -1565715736904513135L,
         5424890269555672246L,
         -3535332543854272146L,
         -137358423004161684L,
         -2190110585925857313L,
         1868650834712594575L,
         6275825311896906001L,
         5237453383359970960L,
         3219987557268845560L,
         5380675212596170223L,
         388056050561576415L,
         4667553821781140933L,
         2382324350252732531L,
         -277397632677718402L,
         7756845636476331199L,
         -6191355235522194704L,
         -7432329578076293689L,
         3079923204452006507L,
         -1060691647273661101L,
         7275150235420583678L,
         5529661320175674663L,
         7502290528631339434L,
         2789954419963907284L,
         1545125073744619316L,
         -5322613883165696005L,
         6744611040407634935L,
         -8431827150060994193L,
         6941835622806274576L,
         517102107992021059L,
         -1593903546147630237L,
         3044138662465666817L,
         -80208828382030180L
      };
      g = var28;
      Integer[] var29 = new Integer[39];
      h = var29;
      long[] var30 = new long[]{
         7648681277381779176L,
         7177513067083576671L,
         -8100457396728123765L,
         5180669155915538620L,
         2200716173228407599L,
         4173304281882575959L,
         8480959151173184805L,
         1261329091678692262L,
         8436968290177576206L
      };
      i = var30;
      Long[] var31 = new Long[9];
      j = var31;
      Object[] var32 = new Object[]{
         ":y.\u0002wu:y9^{z 29@{o'Cm\u0019#-",
         "+0\"r,9%9ez+\"h8(;6$3a;r\u0006\u001124u[\u001c'(\u0013|yp.?<}*\u001d!p3e{\r:3\u000fIx$\u0017*6bh7&-\u0013Ne\u00158q`x[<\f\"\u0017ZL'\u001c\"\u0013ue7'\u0013`Yr*!u\u0000|N\r8\n\u001ehw\"8\u0010\u0013b~)\f\u00177XE#",
         boolean.class,
         int.class,
         void.class,
         "\u0018~wG>\"\u0016w0O99[v}\u000e5,3X\u001e\u001b1}B\u007f\u0013\u001b\u001e\u001bLz*_\u00008MB\u000b^g\"FW)^;\u001c%,\u000eY?\u00076*\u000f\u0018\u001ct;i\ni3</B\f]\r\u001f!T\u0000[\u0001\n\u001d^m}9) l(\u0019$\u0003#O7\u007f4\t!H\u001f\u001a#z\u001btaD?\u000e&Y+^\u001c",
         "J\f\u001f:\u0005uA\u0003\u000eubwT\b\u000e>Y",
         "\u0017/x\u001bET\u0019&?\u0013BOT'rR\u001cl4\u0010\",\u001fZ? o\u0001\u001f\u0002Hx>\u001d`A\u0010:\u00028zTI\u000f\u001e1dK\b-%8_R\u0003\u0007\u001a\u0015Ev :=\u0003vUB\"f\u0005\u0018S>&d'Mn\u000e\u001e\u0010BmP5)2\u0006j\t \u0019\u000e3tk3\u0012o0ep5r`\u0011]C\u0017%1?H",
         "N\"FXRoE-W\u00173aN&SM",
         "{r\u0018fk'u{_nl<8z\u0012/3\u0005@e\u0005nH\u0012qOBFT\"w/bIR~u\u007ftRp0U w2G2Ss`xo$cBcNd.$#s;l9z&Uxn\u007fg#bG7\ndZ\u0001cp\u001f_&RrE<ZRfy{\u000fA[DYo, s[Nm R/N<k",
         "\t\u000eN)Tl\u0007\u0007\t!SwJ\u0006D`Nl3\n\u0017!^;U\u0003\u0016\u0013k4\n;40HB&[\u0004=JO\\\u0019\u00132Qf\r#Q4T0()7&tmUR\u0006w\fI\r\u00180\u0005jo7\u0012:7MQ\n\t-#Pb=ZS|e4R%&ue2=\u001a5\bGq\f&\u00150HWP\tR\"\u0005",
         "\u001ff(~Qk\u001ff?\"]d\u0005-?<]q\u0002\\ne\u00054",
         "\u001b_T\"\u0019[\u0005WNmEK\u0016[ZmgO\u0005JG1Y",
         "]\u0000*ob[V\u000f; \u000f_V\u0013\u000fk=BR\u000f?k",
         "TF\u0019Xc<JN\u0003\u0017?,YB\u0017\u0017\u0000(JD\u0007\\?",
         "J5F\u0006W\u001bD<\u0001\u000eP\u0000\t=LOuE}\u001b<RKEi\u0011+\u0011F&~3X\u0003\r1D\u0011+ U\u000ew\u001b<\u001c\t\u001dR8\u0012-\r\fU\u0017\u0010\u0013\nGa?-\u0001m'^1?]d\u0011L\u0015!'y\u0019_488n5M\u0004\u0019\u0018U\u0010a6;\u0007\n\u0012k7[\u000e\u0007D]#<-\r\u001fA\":SY",
         ",)trL\u001b'&e=1\u00034!lt",
         "M\u0005)\u0000\u001b\u000eF\n8Ow\rH\b:\u0000[",
         "\u0016\f\u001a8#1\u0016\f\rd/>\fG\rz/+\u000b6\\#xi",
         "9\u0001;f5\r7\b|n2\u0016z\t1/j\u0003`\u0006&g2.\u0003=%~hR7,OM\u0014\u000ea*PG\n/e!BC\u000f-\u0001\n}c,\u0000.+Ps,\t\u0000\u0016vDi\u0004\u001dQw{0\f&\u001e-\u007fl\n\u001e\t,@$\u000b\u0003\u0000Wa\u0011[3]]`\u001eQ\u0001WW3d\n\u0018\u0006~A\u0018%?P\u007fN%",
         "4\u001f`t\u0010a:\u0016'|\u0017zw\u0017j=!80\r?N.V7I-UHT\bH6r#=\u00002|OMW\u000eJ\ni1A5N$w\u000eY\u001e(8k\u001fX52;Q/L`4zp/{\u001b,~S6:5\u001d?^\u0016<\u0003\t}\u007f\u0001Ak\t}l\u0001i N\u0002h\u0015F+5%N?fh\u0014\u0002}4",
         "b\u0002EB\fob\u0002R\u001e\u0000`xIR\u0000\u0000u\u007f8\u0002]Q",
         "i\u001c$\u0010Qob\u00135_-vm\u00133\u0013\u0013f",
         "\u007f\u0010IrLqq\u0019\u000ezKj<\u0018C;`]e0\u0002sn(]\u0018\",IY}\u00116yk&$2\u0003t\\O`B\u0010k\u0010pp\u0006\u000fIl[\\\u0013\u0001XgQPB\u0012ugQJ1\u0000uDMa\u00143XdIW\u0002\u000e'hWC\u0017\f^o) \u0012\u000fI\u0013Gf%-sBx& PRi{FL\"Rd",
         long.class,
         "\u000e\u0017\f<\u0014V\u0013\u0002T\u001eU[\u000b\u0004",
         "(H;0_3(H,lS<2\u0003,rS)5r}+\ni",
         "\u0014A\u000f;# \u001aHH3$;WI\u0005r\u000b\u001fJ\u0015c\u0010\"-+\u001co\u0013z,\u0017sX>$|\f\u001dU\u001a\u001d,5HC\u0004.#LLj`0\u0001\u0017HE.~\u001b:KC$\u007fy2KY2$$1io\u0004$:A\u0011P1\u0000z\u001ao\u0016\u0006\u007f\u007f\bw\u0016\u001c\t?AeN\u0017\u0018<!PL\u0015/{NH\u0019\u0000\u0012",
         "g\u001fRR)\u0003i\u0016\u0015Z.\u0018$\u0017X\u001b\u00108@K\u0012\\w\u0016@\u0015\u000e]r!\u007f\u0000\u000fF1\u001dh\u0016N\ty!M/8v\u0015=X=8v\b.8HMu\u0019=9\u0019D\u0007\u0016\u000f~\u001b%R6(c/K{q_O\u001c\n\u000b\tX3\u0014\u001e\u00066UIO9O\u00046>N9f\u00159s0/\r\t8<,\u0004H\u0012",
         "1N:q<*/F >]=1J/da",
         "*\u0012\u007f\u0014%[*\u0012hH)T0YhV)A7(8\bx",
         "\u0001O0&Q!\u000fFw.V:BG:oy\u000f\u001fs.=J,?BQ\u001e\b?\u0007_||Bv\u0018\u001ap\u0019V\u0004]PK\u001a`\f'ojx@\"6HO\fl\u000f-r&\u0018H\u0006\u0016Cg,Z#[\u001f(xt/\ndS1P)\u001dAK1\u000e\u007f\u001c\u001b}$\n\t\u001b\\}y\r\u0007\"mD\tj{\u001b\u0012(-}",
         "l\u0005\u001d/\u001fgb\fZ'\u0018|/\r\u0017f1EW\u000b|p\u0000Oo\tTv.YQ\u0018F\u0012\u0011mPTP\t4gV1\u007f\u0000\u0000KK\u0001\u000b,1[I\u0013q,\u0011;U\u0016j\u0007\u0014_1\u0017\\%?0I7B\u000b\fKI#\nv\u001bip\rBr\u001c_rSw58{U'J\u00174PIPa\u0016.0x%Ww\u0015",
         "d\u0011)\"udj\u0018n*r\u007f'\u0019#kY{_Gf'x>8A` paN=u$UsS\u0018S\u0005vO_\u001fW-v]0\u0004}6uS[E79V|1Ff\u0003~AX\u00177z.lF8V\u0004}G}%f\u001d^}0$D\u007fuD{;l$hig1W-_9y2}\"Ng`E}\u0016X",
         "x\u0012\u0013N<\u0004s\u001d\u0002\u0001T\u0004}\u0012\u0011",
         float.class,
         "eKl\r<~kB+\u0005;e&CfD\u0000va\u001c\u001262G_K\u000fW\u001c)M\u001b:\u0011\u0004x<\u0019*\u0015 ep\u001a\r6\u001fS\u007fVq\u0013\u0017Zn@\u000b'\u0006Ca^\u0001R\u0010Taz\u001a\u000e\u0005Pr}4\b\fb9v:\u0016${;Y\u001a\" kMxq\u00016 re4\u0016\u001ch~Zu)frA\u007f\u0017\u000b`",
         "NBi\u0014\u0013lPJs[[lJ@k\u001cRw\npj\u0005MuMFm",
         "7\u000eNxe\u000f7\u000eY$i\u0000-EY:i\u0015*4\u000fd=V",
         "l\u000f\u0018\u000e0yb\u0006_\u00067b/\u0007\u0012G;wG)qR?&6\u000e|R\u0010@8\u000bE\u0016\u000ec93d\u0017iy2&F\u00175GQ]a\u00101\\B[`Q\u0012/O\u0018e =g[3c\u0014\u0003DU%o\u0012\u000fQi/\u000247rT\u001dGP*XW>X6:RU9pS-!o\u0005\u000e\r1UR(D\u0017\u00122lN\u00127\u0011Ob0\u0003\r\rxh\u0002]\u00021\u007ft,o24Rs>PW<c3.u2-Ro\u001aW\u0013.WB\r{\u0012j\u007fu\u001flS,'v\tlZ\u000e{L)o)iEu]C\n\u000etd%e\u001a\bNP8[-:}[\u0019{\f\bbR\f@\u0010n!O(_.",
         "O,s;A\u0019Q$it+\rQ(",
         "W^ysqlIVc<9lS\\{{0w\u0013jas-`rOj`>mRM",
         "[$-@&I\u0017\"{MJC\u0001#\u001a[._\n_~\u000e5@\u00005-\f5\u001dg",
         "\u0002a^\u0000Fg\u0001>R:M0\\|JkBZ6|F\u000b\u0012G\u0012~Da\u0013[<{e{GqJ;hyQs\u0010}YJXS\u0016\\_Cf&\t?f~z!\u001fSrCEZAj_\u0002uW\fic\u0000Va\u001ez\u0012Fk|\b|Ea\u0015\\!dx]U,K\u007fL_\u0011y\nzFGp!\u0014A#\u0003Fr\u001e=A\u0002Tg\u000e\u0003\u0019\u0006W~\u0017iJ\u0004W#p9_F\u0013-Hj@QJ\u001c",
         "Em\u0011}\u000bn\b9U1ah\u001d)A,\fwtdK1\u001dwJhE5\f\r\u001d<E3\u0018=\u0006)H3a",
         "\bb3.(bK$=\"\u0018\u007f\u0019rc(_kS2o\u001cJY\b\u0003Q+#'wgr7}e\f$3<FU\u0005;n\u0012%_Kd]\u0016ZPg\u0012C\u000b ^d\u0000Hpv Kg3%AtXa8&J|\\fNwW]R&|\u0000!Hl&^5sWxcM!ixU:\u007f=Xap\u0019=LrbI?||#j\u00057\u0003v$eW9i%&e\n^90d!\u0004fj/sx5",
         "Q]_>m,R\u001d\u0001$\u0012yAHT\u0001i'09\\\u000f[n&\u001b@#\"Y\f\u001ba\u0011hW\u0012:A%v{\\)\u007f\u0018hY\nZ\f~Sy0\u0003_\u0006)G59@%-M\t\u0019]3]dPTy{mU\u0011\u001fG\u0001YSQ?E>\\d\u0003\u000eX#\\^)'q\u001dpR\\\u0018eqqn<>\rA~x\n]S oy]\u001d={.c\u000f\u0003W(,cRd\u0007=n'\\\\T\"y~m",
         "9\u000f\b\u00172d6\u0010I\b\f0|By_<+0\u0014|T1\u0007\u0000(X\u00073i\u0015/Z\fA>6\u0013j\u000bn?+\u0000U\u001cRm7\u001fI_1\u0018\r\ft<^j\u00132\b\u001cp\u00116^\f\\K>(*s\\P5\u00162o\u0002p>\u001f\u000eP\"]<;\rh\fB>\u0002<S4Q\n\u001f\u0011m\\N\u001f\u000b>lef-,\u000fHU7%`\u00077",
         "\u00148K\u001ck1U\"\b_\u0010c\u0000<m\u0019jm\u000b/6\u000fhp\f?\u0006^`<\u0004@",
         "pXdFffs\u0018:\\\u00193`M^sC<\u0017\u0019zet8\u0006\u0007?Sp71+o\bv\u001a|_e`#8\u0013\u0006`GU\u001200=s@*3 \\}\u007fj(*dX\u007f\u001b\u0007/}fu\u001d\u001d0vfV\u0018\n%\\^{n-\u001d6IC\u000fs\u000eeg(+<]J\u0002p\u0014\u000e\boFb\rr<A9#j3\u0003aSph3^\u0006\u0000w8\"_d\u0001e-2a",
         "We\"49\u0015T%|.F@Gp\u0019+\rG.\u0001\n\u0014&x\b\u0001)5=bU\u0000p\u000f%@\n\u00060(\u0001WR\u0002\u0019\u0007vk+\"\u001d/%O*\f\u001b)yL&\u0018,\u0000\t\u0018&f{' l\u000f-&0#k$\u001bx{-{\u000f;1rzu\u0002'\u0004s\u0017d'\u0003\u0012\f\u0019U4a\u0019\u000f|b6=pK*A\fe.*;@[%@qzZ\t;*\"xZT\\z7:\u001eZd)(-Gk",
         "Z>C[jX[%\\[\u0012[Hmlibn=\u0003\u0017B]|\u000e=\u001cBJS\u0007\u0000{\u007fH[\u000f?\u001fxWg\r\u001dG[UDY\f\u001a|Uz*\u001c@CQP\u0004\u007f\u001adC{\u000e\"\u0018H*\\\u0007\bK_/z.8a|hU\u0014\u001bO\u007frL'{\u0019^bS\b,Fpv\u0005\u0014|EVyU\rp_9+P\n/\u0018[*B\u001f?&",
         "Qi4M\u00189R68w\u0013n\u000fvu\fI\"iq616:\u001ak\u001761\u0018e[/*;\u001c\u001fat,\u000e\u001bYl\f,\u0016\u0019oO3\u0017\u00102sG&&I)fT\u0015O\t)`0\u00143.\u000bDs\u000f\n\t>Xh\u0011.;\b|S\";\u0007{ZM+\u001b\u00173@z-\t\u0004\rio\u000bF\u0014\u0010y1I\u0010\u0014.@g.\u001a\u0016 _\u000b",
         "J\\\u00139CwTK\u001bp!KaM;\u001a@rJVW\u0011\u001c [u5\u000f\u001e@|R\u000e0D!\u0018u\r9P!|uP+hBTk:v^@lx\u0003 \\}g\u000b\u0000wotkR%1mc|Z7\u0017ybze[\u0001e|e\n\b1Sw\u0019v\r\u0016q_K\f;\u0010aror\u001araiEy*KA&\u001bDZ.D~NIjq\u001dfGR\u0000\"\u001ff\u001a5",
         "@\u0004BA\u0015\u0016\u0011\u0018\u0012Jh\u000fSJd[6Q\u0016\u0006E\u001eQW\u0010\u0001MA'+\u0005\u0005hS:\u000e#$Ko6\t'\fK}Y\u0012\r\u0017Hs2SG\u0018k\\XP\u0016\"Ca1\u0001G[\u0013L/.&%@g\u00143\u0016<c]Y24^Hd\u0012-\u001c\u0005UI\u000e''\fb\u0019\u0010$\r\u0003sG\tS\r7e#XW\u0012WO\u001f\u000b\u0015\u001a\u0007)",
         "\u001b5H|r\u0001Ha\u0012.\u001d\u0000\u0015sS-g\u0017>mH\n`\u001e\u001c\n\u0010sq\u001f\u0000s\u001fpz\bx4\u0011 x\u0002\u0001;\u0012+oz",
         "`+\u001ci\u0012\u0018ckBsmMp>\"V<C\u000e/\u0018J\u000bI<q\u0017v\fU\u0012C's!R\u0000|B{\u0010\u0012\u0010Y'j!N${\u0006i$c3W\u0007-\fT!@FkTW7@OI\bm\u0017C<.6Tco\u001fI\u0007E\u001bI\u000fO=q\u0006w8}\u000ez'W\u0019O\u0011s2l\u0005)Rn\u0016s;\u0016PY?o\u0014.\u000b\u0011 \u0012Gx\u0003FbpFj\u0016V\\",
         "~+\u007fLKeo*(\f%a>cY,WI[uv\u001euH}\u0017%1[yK5T7yn+\u0006|Ly\u007f*\u0014{4\u00144bpX\u0017BeJ)f\u001b\u007fgk\tX'Lf_\u001ef2o[N\u001e]\fTG\"1h:\u0018bw\u0010%8^Tn\r)\u001c\u0014M( s\u0017FJ{\u0015W4BM.pWu\u0018uq2rMC=nO",
         "h_\rJj3)EN\t\u0011k|[\u0010T}Y+\u0018N\u0002*\u000e{_\fRn>*W@Z\u0011wiZ\tH,6s\u0019J3",
         "\u0003]63\u00100\u0005Dvt+/\u0005BjhG\u001dT\u000560\u0010J\u0011FwvPwP\\45+",
         "/L*$JKyI2\u007f8\u0014/W3{T&~\u0013k$\u0000q,Rmb\u0001I3\u0013lf8K>Wh-\u0000\u0018!@1\u001c",
         ";SeG\u000f!x\u0015kK?6k\u0013\u000bL[$kok\u001aS<~\u0016d\u0019X+\u0006",
         "1o>a=e2/`{B0!z,#\u001b\u00151\u0012g~$8|g%s\u001b:Q,>A\u0005$a\u0014\u001a]=\u0016F\u000e\u001e_-\b|f\u0004_\u0004\u0015A.>'\u0013\u00115\fcG3\u000fl*\u0011L+o\\/\u0019Es\u0017Qmlzz4h*``807l\u0010z\u0005?Q'mx\u000b\tPo>e/iA\u0019'\u001e.1jo2\u007f?0=/\\$~*o16w|*2Vfb>n<n5})7\r",
         "eImHij>\u0001r5f?$XiYTng\u0003?\f\u0003o)[s_;4aD\u000e",
         "f7LQUx=\u007fS,Z-'&H@h|gy\u0017\u001d?}*%RF\u0007&b:/",
         "\u0015\u000bbM\u0017a\r_\"Os\"\u001a\u001e\u0010Y\u001a&\u0011beM\u001d7I\u0000d_\b'wX`\\\u0011>\u001d\u000bb\\LYM\u001e \u0018Ba\u001e\u00017As",
         "UA'3`#KT70\u001fqW^ ,AvWD$Px}_Z%7r\u007fQEI",
         "Tr\u0016WL\u0019EsA\u0017\"\u001d\u0014:A \\\"T\u007f<\r\u007f1\bM6\u0012A di\u0018\ffG_s\tQ`6fq3W\\(Aj@T\u0019A}m\u0014#A2an@RO;\bt\b-H6ap\u0011\u0014\u001b\u0004E\u007f8\u0012d\u001fbH\u000e\n]\u001f`r\u001bUm$J_\u000b1H\u0013X_\u0003\u0005~6~F)nI\u001b\u0004*J\u0014O\u0002Dmq",
         "\u001fhC(\"\u0017\\.M$\u0012\n\u000ex/\nC\u0004pi\u0015\u0016t\u000eB7\u001a*s\u0012l\u0005*/^\u0015~:O'oUn\u001f*6^\tZ=\u000b5[$M\u0011\nqs\u0013_\u0006K7+\u0010I\u0006B\u0015w*i\u00051rI\u0013\u001d)\u0012\u0015x\u0002e\u000f\u0002\u0013B6x15!q=Y\u0011\u0014\u0013n4L*\bu-)h56Jx\u0017^5\fz)\u001f\u0012=s(}\u0001F(\u001aw#\rHTNv\"\r\u0012,\r0,\u0001\"",
         "\r4pj\u0004\u001a@`4&n\u0012[i3:\n\u0014<f3'\u000f\u0006\f7;k\u0007y\r4pj\u0004\u001a@`4&n",
         "$<W)R\u00181b\u001dc\"\u0003-pMvN1y2\u0012/\"\f8pLn\u0012]0<D\u0011",
         "\u001b8c\u0010,Y\u0005/kYNQ\u000f4G\u001f\u0011q\tmB(\u0012n78}/ k%,t\u001b\u0012{(\r{><n\u001d\u0016@:\roM\u001e\u007fS\"T9;c<,WK6!#\u0011hL\u0016%(\u0013T\u0010iq$ g/=&:sL>/d\u0010w\u000b::^/*x\u000e,E\u0010\"]5\nT/4M\u000f5hbp\b\u00184b\u001b\u007f\u000b\u0013#\u001aX2KO`\"\u000b-\\\u0016Q",
         "nFei%x~\u0011~wO b\u0004dr#\u00124F=.~E5D{w(/fF{*O$1\u0019x\u007fr4f\u0002f\u0015",
         "\u0012xtrrt\u00132$q\u0000jXoRHOU4~P{]rL/yp:M/\u0004di^b\b\t@FBu22dfCp82|OMe\u000f\u001cD[gU>|[}:JHxcmf\u007f1;SJ]bKrPH9E\t [/AR\f~x*[F91`}nt\u001d\u0000/H=D=\u0000{\u0016gm\u0018 sqmo\u0016?\u001f,|sOr'\u007fcd\u0016C",
         "l\u0016K=S\\oV\u0015',\t|\u0003m\u0003e\u0017!\u0011C=s\u0015;\u0017Gz\u0013U\u000epoyF)\u001b\u0010w%qR+Fe\u000eB(\u001akh:|'ivD'V\f\fti\u000b\u0013+\"JUxh\u0011+]w\u000f]\f)Bb\u000b~U1JQ\u0001g6\u0010nn?|-\u001b\u007fh\rL\u0015hoB\u0012O\\\u0015LKB\u0016P/MN(ER/\u0010)xP\u0010k\u001e\u0011+O\u00072/",
         "s\u0001R\r*b\"\t\u001e\u0005U.~=I\u00138(R\u0010U\u0001U8a\u0005O\u0013eiiIGl",
         "\u0006<vV\u001f`\u0017=!\u0016qdFtx/\n:7\u0005p!8s!'l\rAD\u000b'M?\u000bJ\u0015\u0006m\u000b\u0015f[\u0015S6\u000bD\rf P0d7?s(JZ2\u0005l\u000bNP\u000e%q\u001d>yWhUU\u000eH\u0016#k/:NV\u0003i\u0010?y\u00042t\r?C.\u001b]3\u0013O[$I_\u0012s;\u0002!o\u001abVd*\u0015\u001c{\u0016#\u0011U\r}Qi)\u0006\u0012j\bX",
         "\u0016C7\u001aZ%ZEa\u001760C\\#\u0005q *\u0002b\u0017T)@Q`\u0017\tN\u0016C7\u001aZ%ZEa\u00176",
         "\u0011@NBC%\fK]\u0000'<P\u0006c2v2.\u0017Y.A8\u001cIV\u0012F$2{f\u0017k# D\u0003\u001fZc0af\u000ek?\u0004CG\rn\u0012\u0013oFIF%\u0001x\u0007\u000f\u001e&\u0017x\u000e-B\u001c7{}J|%CW^-M4;qN+w\u0000&Oy\u0019D\u000b\u0007oX+[\u0002\u0012TDM\u0018\u001f6KzrM!\u0000K@B\u001c)LC?\u000b\u00173\u0019FG\u0019\u001f?\u0019*_\b\u0016f\u0003W\u0005\u0017Y%|A\\N\u001bb\u0006GE\u000e\\Y",
         "Jc9uX{\u001bku}'0]q>h]*FtE.\u001b4B|/}\u00194\u001f\u001b\u007f(X)Gq,*Xt q=hF4\u0010 5$NK",
         "95\u000f&M-?,Oav2?*S}\u001a\u0000nm\u000f%NW8.O{\tgi&\u0003sv.*+JaKo0h\t\u001a",
         "=^~e\u0014\u0001%\n>gpX$k'd\u001f]2[@2\u001eW1\t\"3\fB!7",
         "F  dKtE\u007f,^@#\u0018;&?Acs#0\u001c[Jx\u0006 :Uc~\u00063\u0007b]\u0004\u007f\r\u0014gvf\b72{wu%m`yC\u007f%#%erj\u000e\u0013\u0010\u0014UP\u001c\u0018\u0012~5j\t\u0003<WWW\u0019>\u0013\u0018wT\u0006a\fBsv,d\u0012~qp\f\f\u001eoII\u0003\r4Jm^+]gKaZ|?fYtJBgbZmS(4`Z04x!\"\u001e>\f+>5G\u000f",
         "tPik&0i[z)B)5\u0016(\t\u00043|]H\u0012yvit$\u0002\u001a\nkp]\u001c'\u0017y@{g\u0000p_\u0007Z<?\u0007HpR+~>)~S%\u001d\u0002EaU;(\u0003rZ!%\tryj $\u007f\u0000g\u0007'\u001996XWI\u0000-\u0015[D(\u001f/\u0016H\u0007|\u0012\u007f\u000b CZ })BHv[(4e[gky<)S\u0018a~3{]r2|3&:!5,\"'X '92\u0019",
         "ZPCjj\u0011\u0000O\f)\u0015\fSQ\u0012\u001er\u0000W*Hij\u000e]@\u001bkjS:",
         "^U\u0012A!,X\b\u0011G[7\b\u001c3n\n9v\r\tr=3DS\u0006N:/ja6K\u0017(x^SC&hh{6R\u00174\\Y\u0017Q\u0012\u0019Ku\u0016\u0015:.YbWSb-Ob^q>\u0017oa-\u0016\u0000.\u001bM\u000eq1?ck\u001ew\u000b\u000b~U)E8\u0000_u\bw'\tJN\u0014\u0011d\u0014nQ*. hU\tP\u001346AIoD#.EO_\u0015+bM0",
         "/\bU\rq\u001ac\u000e\u0003\u0000\u001d\u000b~\rQ\u0005f\u001c\u0013I\u0000\u0000\u007f\u0016y\u001a\u0002\u0000\"q)OC\u001dz\u001bzMC@\u001d",
         "B^yUxoS_.\u0015\u0016k\u0002\u0016T\tNkVf &W3i\u007fR\f.\\svW1rAHvU\u0012IhKzB,r^JFs2XG\u0015|p\u0006Y_a|g<hBwcR=g|l~E\nFB\u0017\u0005.UDUHsg='PCG\u007f3TmB\nx\tN3HWS\f{@NU\\lnjAUa\n|oW\u000b\u001e",
         "x\u00051B\\u4\u0003gO0d)\u00005JKs\u000e\u000f$]K\u001e~B'RWt-@'\u000f0$x\u0001:WZwz\u0001g0",
         "BO_\":l\u0013G\u0013*E'T^Y?>\u0003IKCC/$TV\\s~,\u0018^#z+2F\tA{9'V7",
         "v>my\u001ap ;u\"h/v%t&\u0004\u001d\"d(qh.+#,1\u0016;uifA",
         "[V}\u0010B*PD)\u000e)=\u0013\nH?x3m\u001br#O9_E}\u001fH%qwM\u001ae\"cH(\u0012TbsmM\u0003e>GOl\u0000`\u0013PcmDH$Bt,\u0002\u0010'Tt% L\u001dtwVGr$\u0000[u C5x}e&y\u0001eCR\u0014J\nDcs&U\u0003QXo@\u0016\u001euGQ\u007fLiB@yO\u00123\u000fD\u0014\u0019\u00123[To\u0018XcX&",
         ")(1\u001fA\u001c,g \u001a%\u0014%\u007f4\bL\u0018\u001cq4\u0018H~{v>\u000b\u001b\u001czd+\u001b%",
         "KP|*\u00003\u001aX0\"\u007fhFN|\"\u001eeZ(1*\u0002\u007f[\u0016=$\u0006n!\u0011n%\u0011=C\u0010|0\u0001\u0003",
         "51X\"> .$U\"Gu5$\\=*k\\aY3).>`K&9\u0010",
         "jc\\pZ)lz\u001c7a<l|;0\u001b2go`&\u0019/`\u007fPw\u0011ch\u0000",
         ")\u0019\u001f-%\u0015x\u0011S%ZA.\u0007\f0:%y]\u001c.=O*_\u001csZ",
         "\nFW\"dGQ\u000eH_k\u0012KWS3YC\u000b\b\tf\u000eBFTI56\u0019\u000eK4",
         "\u001a\u000bz<w.\u0015\u0014;#Iz_F?4\u0015G\nS(\u0001,r\u001907\u007fyu\u0001/\u000e\u00164D*\n(!\tBM%\u0001\u0004\u000b~*/\u001f\u0011\tCN\u001b\u000f\u0017%N\u001e\u0018&3\bq\t!\u0002!9\u007f.4?\u0007\u0004^\u0012;\u0004*\u000f[\u0001-\u0001\u001f\u0014Y\u0015\u0005\u001f\u0003uN\u0019\u0007*+-{<\u0015\b\u0001.q#V\u0007N#g\u000f\u000b:~roC\u0003Et5cH[}'*t\u0011j",
         "}yQ-x+<c\u0012n\u0003si}L3oA=9\u001ci9\u0016ob\u0010h8li{P/\u0003o||U/>.f?\u0016T",
         "bP\u0007;&k#JDx]3vT\u001a%1\u0001!\u0017DsaV`PD$=4kOD2]/cU\u00039`ny\u0016@B"
      };
      m = var32;
      String[] var33 = new String[101];
      var33[2] = "java/lang/Boolean";
      var33[3] = "java/lang/Integer";
      var33[4] = "java/lang/Void";
      var33[24] = "java/lang/Long";
      var33[35] = "java/lang/Float";
      n = var33;
   }

   enum MioEnum1054 implements MioContract1193 {
      HOURS(new SimpleDateFormat("HH"), "Hours"),
      MINUTES(new SimpleDateFormat("HH:mm"), "Minutes"),
      SECONDS(new SimpleDateFormat("HH:mm:ss"), "Seconds");

      private final DateFormat m$$yiUfYokdSduF6mNIj0Qh6auhCbi7Xbo5kHFQIxxR6vMQj3p6XuwlCNucUTr6dkXHX8H2CbViRjIh90zgaMF7Jvubgw9nLiGoz;
      private final String m$$u19f7oikismHlXljgoUfDtwxJvvSmLVpK3KzNjumet9DX1qgPK2kQdYS83FBmchaw4XHv2VpgpgylKAb7bUrTfs6D2rzf9Byw;

      MioEnum1054(DateFormat var3, String var4) {
         this.m$$yiUfYokdSduF6mNIj0Qh6auhCbi7Xbo5kHFQIxxR6vMQj3p6XuwlCNucUTr6dkXHX8H2CbViRjIh90zgaMF7Jvubgw9nLiGoz = var3;
         this.m$$u19f7oikismHlXljgoUfDtwxJvvSmLVpK3KzNjumet9DX1qgPK2kQdYS83FBmchaw4XHv2VpgpgylKAb7bUrTfs6D2rzf9Byw = var4;
      }

      public DateFormat m$$nAr5UEOhiQSs7C7vh6UZUvpDEvHHUZkDCAmrL3dG1LWItgjHwpkzkPWQWGyiMCQFuVoPrTFmHu1nkI6ot33lBUdTdb4zidNHD() {
         return this.m$$yiUfYokdSduF6mNIj0Qh6auhCbi7Xbo5kHFQIxxR6vMQj3p6XuwlCNucUTr6dkXHX8H2CbViRjIh90zgaMF7Jvubgw9nLiGoz;
      }

      public String m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Date var1) {
         Date var3 = var1;
         DateFormat var2 = this.m$$yiUfYokdSduF6mNIj0Qh6auhCbi7Xbo5kHFQIxxR6vMQj3p6XuwlCNucUTr6dkXHX8H2CbViRjIh90zgaMF7Jvubgw9nLiGoz;
         return var2.format(var3);
      }

      @Override
      public String getName() {
         return this.m$$u19f7oikismHlXljgoUfDtwxJvvSmLVpK3KzNjumet9DX1qgPK2kQdYS83FBmchaw4XHv2VpgpgylKAb7bUrTfs6D2rzf9Byw;
      }

      // $VF: synthetic method
      private static BetterChatModule.MioEnum1054[] m$$qcq5ACp3EWfUUu6IegAWGpxMnAHIKBKnfOizuwllwKDyKVwlT9A76srMCzKgtKfjqrjEkFTCNMGLACgXPKtVM7wcSCL8vokI9() {
         return new BetterChatModule.MioEnum1054[]{HOURS, MINUTES, SECONDS};
      }
   }

   public enum MioEnum1055 implements MioContract1193 {
      VERTICAL("Vertical"),
      HORIZONTAL("Horizontal"),
      BOTH("Both"),
      BOUNCE("Bounce"),
      NONE("None");

      private final String m$$qg8pWcIQ5UGPrCK2021amNtI8ROtkWtax5u9ErARRwQLup0wec9UgCJThEqJMaXZQEShZ2SfHeBqv3MVbfxYp3FoP2pA7pUgl;

      MioEnum1055(String var3) {
         this.m$$qg8pWcIQ5UGPrCK2021amNtI8ROtkWtax5u9ErARRwQLup0wec9UgCJThEqJMaXZQEShZ2SfHeBqv3MVbfxYp3FoP2pA7pUgl = var3;
      }

      @Override
      public String getName() {
         return this.m$$qg8pWcIQ5UGPrCK2021amNtI8ROtkWtax5u9ErARRwQLup0wec9UgCJThEqJMaXZQEShZ2SfHeBqv3MVbfxYp3FoP2pA7pUgl;
      }

      // $VF: synthetic method
      private static BetterChatModule.MioEnum1055[] m$$DHlVMeM9OUNBiX4dkMiUsNtWJVmM1kc4LH5NZzWkkDZ6gtnLDUIZUSPHvrBwBLZKGD1V2UQ99m59gISTPksC00SgToeP9txmE() {
         return new BetterChatModule.MioEnum1055[]{VERTICAL, HORIZONTAL, BOTH, BOUNCE, NONE};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private BetterChatModule m$$Z2GpmmhOYjKRInb8RitpYhox4OcfwzD3zjIM5qSSoQHANye8Vvw7wo9u7HeYRXfR29wbyUs8ih8sEN4gDrgkFewThX52SrXUB;

      public VisibilityRule01(BetterChatModule var1) {
         this.m$$Z2GpmmhOYjKRInb8RitpYhox4OcfwzD3zjIM5qSSoQHANye8Vvw7wo9u7HeYRXfR29wbyUs8ih8sEN4gDrgkFewThX52SrXUB = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$Z2GpmmhOYjKRInb8RitpYhox4OcfwzD3zjIM5qSSoQHANye8Vvw7wo9u7HeYRXfR29wbyUs8ih8sEN4gDrgkFewThX52SrXUB.m$$dH1Mgg9BUbwxU98umwfAPzuYhZoKjRyDEIJgPbwUsn7A20GmUzj6acMuHMc1GyMb0rlMXUh6pMzMIpq2RGhV6t1vIdsb7tPsr;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private BetterChatModule m$$e1Y1Eou2QBZ2vZuQWqum32U6gfsYg0Fd60gJXQAQoHwCha4BjFXzzp4a0F5GKevu2fmGUw1Ue6lAxyTy05EB8T3nUL4azzIzs;

      public VisibilityRule02(BetterChatModule var1) {
         this.m$$e1Y1Eou2QBZ2vZuQWqum32U6gfsYg0Fd60gJXQAQoHwCha4BjFXzzp4a0F5GKevu2fmGUw1Ue6lAxyTy05EB8T3nUL4azzIzs = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$e1Y1Eou2QBZ2vZuQWqum32U6gfsYg0Fd60gJXQAQoHwCha4BjFXzzp4a0F5GKevu2fmGUw1Ue6lAxyTy05EB8T3nUL4azzIzs.m$$dH1Mgg9BUbwxU98umwfAPzuYhZoKjRyDEIJgPbwUsn7A20GmUzj6acMuHMc1GyMb0rlMXUh6pMzMIpq2RGhV6t1vIdsb7tPsr;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private BetterChatModule m$$3NWOHHJ7yAQvZfFf8JF5GMJ0WxXujvDmNL8dB8Y2c2kyvgPM2DN8tfZQBe6NMbtZiW44BZXHPwFJdYIw4ahKi2bS8FNhaqGaY;

      public VisibilityRule03(BetterChatModule var1) {
         this.m$$3NWOHHJ7yAQvZfFf8JF5GMJ0WxXujvDmNL8dB8Y2c2kyvgPM2DN8tfZQBe6NMbtZiW44BZXHPwFJdYIw4ahKi2bS8FNhaqGaY = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$3NWOHHJ7yAQvZfFf8JF5GMJ0WxXujvDmNL8dB8Y2c2kyvgPM2DN8tfZQBe6NMbtZiW44BZXHPwFJdYIw4ahKi2bS8FNhaqGaY.m$$dH1Mgg9BUbwxU98umwfAPzuYhZoKjRyDEIJgPbwUsn7A20GmUzj6acMuHMc1GyMb0rlMXUh6pMzMIpq2RGhV6t1vIdsb7tPsr;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private BetterChatModule m$$XHH1HFmPNWcQQjBsVx7Nhkpv9EnwIFhlrwSdZVWsCc3OtzLYg4V9wzEIot4PQQxNWrtyapjjvw4PbuNlCWVTk0FURMAn8qgWB;

      public VisibilityRule04(BetterChatModule var1) {
         this.m$$XHH1HFmPNWcQQjBsVx7Nhkpv9EnwIFhlrwSdZVWsCc3OtzLYg4V9wzEIot4PQQxNWrtyapjjvw4PbuNlCWVTk0FURMAn8qgWB = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$XHH1HFmPNWcQQjBsVx7Nhkpv9EnwIFhlrwSdZVWsCc3OtzLYg4V9wzEIot4PQQxNWrtyapjjvw4PbuNlCWVTk0FURMAn8qgWB.m$$dH1Mgg9BUbwxU98umwfAPzuYhZoKjRyDEIJgPbwUsn7A20GmUzj6acMuHMc1GyMb0rlMXUh6pMzMIpq2RGhV6t1vIdsb7tPsr;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private BetterChatModule m$$3hLAr1dBkfRGBhNM4CYFHV1CdHJj2uqusUmoWlvHxRvxyZExvwTJAQ3FHGrARl94ZYeAeusTEL1yo7XRxeXQ4j4MBhw0wu26V;

      public VisibilityRule05(BetterChatModule var1) {
         this.m$$3hLAr1dBkfRGBhNM4CYFHV1CdHJj2uqusUmoWlvHxRvxyZExvwTJAQ3FHGrARl94ZYeAeusTEL1yo7XRxeXQ4j4MBhw0wu26V = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$3hLAr1dBkfRGBhNM4CYFHV1CdHJj2uqusUmoWlvHxRvxyZExvwTJAQ3FHGrARl94ZYeAeusTEL1yo7XRxeXQ4j4MBhw0wu26V.m$$dH1Mgg9BUbwxU98umwfAPzuYhZoKjRyDEIJgPbwUsn7A20GmUzj6acMuHMc1GyMb0rlMXUh6pMzMIpq2RGhV6t1vIdsb7tPsr;
         if (var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3)) {
            MioType0042 var4 = this.m$$3hLAr1dBkfRGBhNM4CYFHV1CdHJj2uqusUmoWlvHxRvxyZExvwTJAQ3FHGrARl94ZYeAeusTEL1yo7XRxeXQ4j4MBhw0wu26V.m$$6F5jHA73p0Qf8B3GTd3mHClQ02SC3hKxSiYXd6qeeIOGwgm6RYqk6qeIKtmPZLIZuSK8e808RbkkVARphqGWJj2CvSMGBACAm;
            Boolean var5 = (Boolean)var4.getValue();
            if (var5) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private BetterChatModule m$$LBgTz1nVTlZZsifvTora7clsI3PNFECawJzLlofHjMcheMJD8fxitpqkq6iGEBVXExf42opZrCiRb0lmQRjVYu3CX5Yv1Q20n;

      public VisibilityRule06(BetterChatModule var1) {
         this.m$$LBgTz1nVTlZZsifvTora7clsI3PNFECawJzLlofHjMcheMJD8fxitpqkq6iGEBVXExf42opZrCiRb0lmQRjVYu3CX5Yv1Q20n = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$LBgTz1nVTlZZsifvTora7clsI3PNFECawJzLlofHjMcheMJD8fxitpqkq6iGEBVXExf42opZrCiRb0lmQRjVYu3CX5Yv1Q20n.m$$dH1Mgg9BUbwxU98umwfAPzuYhZoKjRyDEIJgPbwUsn7A20GmUzj6acMuHMc1GyMb0rlMXUh6pMzMIpq2RGhV6t1vIdsb7tPsr;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private BetterChatModule m$$ef80KXQXbkKUUZtVZOJ9KIxoqoBeY9PFe3AipV9u6GTr4UFbVnXrSooYOMhEuL1KR64OIwmKacMvUUpvYuF0s5jxV2qVJyYHp;

      public VisibilityRule07(BetterChatModule var1) {
         this.m$$ef80KXQXbkKUUZtVZOJ9KIxoqoBeY9PFe3AipV9u6GTr4UFbVnXrSooYOMhEuL1KR64OIwmKacMvUUpvYuF0s5jxV2qVJyYHp = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$ef80KXQXbkKUUZtVZOJ9KIxoqoBeY9PFe3AipV9u6GTr4UFbVnXrSooYOMhEuL1KR64OIwmKacMvUUpvYuF0s5jxV2qVJyYHp.m$$dH1Mgg9BUbwxU98umwfAPzuYhZoKjRyDEIJgPbwUsn7A20GmUzj6acMuHMc1GyMb0rlMXUh6pMzMIpq2RGhV6t1vIdsb7tPsr;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule08 implements Predicate {
      private BetterChatModule m$$naSL61oHJfI4wZIhpHub3BMFyswTVZqADTw8d3WrDIMR1rf0jIxIbHUvyjXD9izKUjDSxVar1ugYeuUcxRvCil3aQLgLAgN6V;

      public VisibilityRule08(BetterChatModule var1) {
         this.m$$naSL61oHJfI4wZIhpHub3BMFyswTVZqADTw8d3WrDIMR1rf0jIxIbHUvyjXD9izKUjDSxVar1ugYeuUcxRvCil3aQLgLAgN6V = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$naSL61oHJfI4wZIhpHub3BMFyswTVZqADTw8d3WrDIMR1rf0jIxIbHUvyjXD9izKUjDSxVar1ugYeuUcxRvCil3aQLgLAgN6V.m$$OII6ylnry7oyi0d56IE6aGq8juDljZgyo1giQ3pASz5xDxDkMoBCWdE0SuYUubCWrOphubVBILPQBRqoDScIZw2zLiGruHnDE;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule09 implements Predicate {
      private BetterChatModule m$$wkXzHiYkcgnqN1I4evgHg6xCzvQQdQIUTCclMITPHqTGPNquYG922qxETnYgX3YFlNxcII0LYXVrJ5trMr5Qn0OwkmnnpXzsg;

      public VisibilityRule09(BetterChatModule var1) {
         this.m$$wkXzHiYkcgnqN1I4evgHg6xCzvQQdQIUTCclMITPHqTGPNquYG922qxETnYgX3YFlNxcII0LYXVrJ5trMr5Qn0OwkmnnpXzsg = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$wkXzHiYkcgnqN1I4evgHg6xCzvQQdQIUTCclMITPHqTGPNquYG922qxETnYgX3YFlNxcII0LYXVrJ5trMr5Qn0OwkmnnpXzsg.m$$OII6ylnry7oyi0d56IE6aGq8juDljZgyo1giQ3pASz5xDxDkMoBCWdE0SuYUubCWrOphubVBILPQBRqoDScIZw2zLiGruHnDE;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
