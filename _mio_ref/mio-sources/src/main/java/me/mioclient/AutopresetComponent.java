package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.command.CommandSource;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class AutopresetComponent extends MioType0758 {
   public AutopresetComponent() {
      super(recoveredText$0());
      String[] var2 = new String[]{recoveredText$1(), recoveredText$2()};
      AutopresetComponent var1 = this;
      var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = recoveredText$3();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      String var10002 = recoveredText$4();
      int var3 = -931208301;
      MioType0278 var5 = MioType0278.fancyString(var3);
      String var4 = var10002;
      RequiredArgumentBuilder var55 = MioType0758.argument(var4, var5);
      SuggestionProvider var7 = this::m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn;
      RequiredArgumentBuilder var6 = var55;
      RequiredArgumentBuilder var56 = var6.suggests(var7);
      String var10003 = recoveredText$5();
      MioType0768 var9 = new MioType0768();
      String var8 = var10003;
      RequiredArgumentBuilder var63 = MioType0758.argument(var8, var9);
      String var10004 = recoveredText$6();
      MioType0118 var11 = new MioType0118();
      String var10 = var10004;
      RequiredArgumentBuilder var68 = MioType0758.argument(var10, var11);
      Command var13 = this::m$$On5texqjZTmJqDi3my5D0B5FX8ZnGVoxsSCP6VOg3iJqsAkkNcClfSzTw6sAmStNgW7bJ1V8BZmy6lGMGxqsUzg66ESbFg13N;
      RequiredArgumentBuilder var12 = var68;
      ArgumentBuilder var15 = var12.executes(var13);
      RequiredArgumentBuilder var14 = var63;
      ArgumentBuilder var17 = var14.then(var15);
      RequiredArgumentBuilder var16 = var56;
      RequiredArgumentBuilder var57 = (RequiredArgumentBuilder)var16.then(var17);
      String var18 = recoveredText$7();
      LiteralArgumentBuilder var64 = MioType0758.literal(var18);
      var10004 = recoveredText$8();
      MioType0453 var20 = new MioType0453();
      String var19 = var10004;
      RequiredArgumentBuilder var70 = MioType0758.argument(var19, var20);
      Command var22 = this::m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
      RequiredArgumentBuilder var21 = var70;
      ArgumentBuilder var24 = var21.executes(var22);
      LiteralArgumentBuilder var23 = var64;
      ArgumentBuilder var26 = var23.then(var24);
      RequiredArgumentBuilder var25 = var57;
      ArgumentBuilder var28 = var25.then(var26);
      LiteralArgumentBuilder var27 = var10001;
      ArgumentBuilder var30 = var27.then(var28);
      LiteralArgumentBuilder var29 = var1;
      var29.then(var30);
      String var31 = recoveredText$9();
      var10001 = MioType0758.literal(var31);
      var10002 = recoveredText$4();
      int var32 = -931208301;
      MioType0278 var34 = MioType0278.fancyString(var32);
      String var33 = var10002;
      RequiredArgumentBuilder var59 = MioType0758.argument(var33, var34);
      SuggestionProvider var36 = this::m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT;
      RequiredArgumentBuilder var35 = var59;
      RequiredArgumentBuilder var60 = var35.suggests(var36);
      var10003 = recoveredText$5();
      MioType0768 var38 = new MioType0768();
      String var37 = var10003;
      RequiredArgumentBuilder var66 = MioType0758.argument(var37, var38);
      Command var40 = this::m$$0WNZtZ3aEj9w3922hkLzjpTNVo3EHGHprgsNsiyMLciMZpkuZn8h0s4hDl2QaUtTF4AkOcdpF2ZSXEXPIX9FIKO86gqxmogId;
      RequiredArgumentBuilder var39 = var66;
      ArgumentBuilder var42 = var39.executes(var40);
      RequiredArgumentBuilder var41 = var60;
      RequiredArgumentBuilder var61 = (RequiredArgumentBuilder)var41.then(var42);
      String var43 = recoveredText$7();
      LiteralArgumentBuilder var67 = MioType0758.literal(var43);
      Command var45 = this::m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx;
      LiteralArgumentBuilder var44 = var67;
      ArgumentBuilder var47 = var44.executes(var45);
      RequiredArgumentBuilder var46 = var61;
      RequiredArgumentBuilder var62 = (RequiredArgumentBuilder)var46.then(var47);
      Command var49 = this::m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt;
      RequiredArgumentBuilder var48 = var62;
      ArgumentBuilder var51 = var48.executes(var49);
      LiteralArgumentBuilder var50 = var10001;
      ArgumentBuilder var53 = var50.then(var51);
      LiteralArgumentBuilder var52 = var1;
      var52.then(var53);
   }

   private int m$$On5texqjZTmJqDi3my5D0B5FX8ZnGVoxsSCP6VOg3iJqsAkkNcClfSzTw6sAmStNgW7bJ1V8BZmy6lGMGxqsUzg66ESbFg13N(CommandContext var1) {
      String var10001 = recoveredText$4();
      Class<String> var7 = String.class;
      String var6 = var10001;
      CommandContext<?> var5 = var1;
      String var2 = var5.getArgument(var6, var7);
      var10001 = recoveredText$5();
      Class<MioEnum0077> var10 = MioEnum0077.class;
      String var9 = var10001;
      CommandContext<?> var8 = var1;
      MioEnum0077 var3 = var8.getArgument(var9, var10);
      var10001 = recoveredText$6();
      Class<String> var13 = String.class;
      String var12 = var10001;
      CommandContext<?> var11 = var1;
      String var4 = var11.getArgument(var12, var13);
      MioType1622 var10000 = MioClient.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD;
      Locale var15 = Locale.ROOT;
      String var14 = var2;
      var10001 = var14.toLowerCase(var15);
      String var19 = var4;
      MioEnum0077 var18 = var3;
      String var17 = var10001;
      MioType1622 var16 = var10000;
      var16.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17, var18, var19);
      return 1;
   }

   private int m$$0WNZtZ3aEj9w3922hkLzjpTNVo3EHGHprgsNsiyMLciMZpkuZn8h0s4hDl2QaUtTF4AkOcdpF2ZSXEXPIX9FIKO86gqxmogId(CommandContext var1) {
      String var10001 = recoveredText$4();
      Class<String> var7 = String.class;
      String var6 = var10001;
      CommandContext<?> var5 = var1;
      String var2 = var5.getArgument(var6, var7);
      var10001 = recoveredText$5();
      Class<MioEnum0077> var10 = MioEnum0077.class;
      String var9 = var10001;
      CommandContext<?> var8 = var1;
      MioEnum0077 var3 = var8.getArgument(var9, var10);
      MioEnum0077 var13 = var3;
      String var12 = var2;
      MioType1622 var11 = MioClient.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD;
      boolean var4 = var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13);
      if (var4) {
         String var10000 = recoveredText$10();
         Object[] var26 = new Object[1];
         MioEnum0077 var14 = var3;
         var26[0] = var14.getName();
         Object[] var16 = var26;
         String var15 = var10000;
         String var17 = var15.formatted(var16);
         MutableText var23 = Text.literal(var17);
         MessageSignatureData var19 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var18 = var23;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var18, var19);
      } else {
         String var20 = recoveredText$11();
         MutableText var24 = Text.literal(var20);
         MessageSignatureData var22 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var21 = var24;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var21, var22);
      }

      return 1;
   }

   private int m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc(CommandContext var1) {
      String var10001 = recoveredText$4();
      Class<String> var6 = String.class;
      String var5 = var10001;
      CommandContext<?> var4 = var1;
      String var2 = var4.getArgument(var5, var6);
      var10001 = recoveredText$8();
      Class<MioType1128> var9 = MioType1128.class;
      String var8 = var10001;
      CommandContext<?> var7 = var1;
      MioType1128 var3 = var7.getArgument(var8, var9);
      MioType1622 var10000 = MioClient.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD;
      Locale var11 = Locale.ROOT;
      String var10 = var2;
      var10001 = var10.toLowerCase(var11);
      MioType1128 var12 = var3;
      String var15 = var12.getName();
      String var14 = var10001;
      MioType1622 var13 = var10000;
      var13.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var14, var15);
      return 1;
   }

   private int m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(CommandContext var1) {
      String var10001 = recoveredText$4();
      Class<String> var5 = String.class;
      String var4 = var10001;
      CommandContext<?> var3 = var1;
      String var2 = var3.getArgument(var4, var5);
      MioType1622 var10000 = MioClient.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD;
      Locale var7 = Locale.ROOT;
      String var6 = var2;
      var10001 = var6.toLowerCase(var7);
      int var10 = 512565309;
      String var9 = var10001;
      MioType1622 var8 = var10000;
      var8.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var9, var10);
      return 1;
   }

   private int m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(CommandContext var1) {
      String var10001 = recoveredText$4();
      Class<String> var6 = String.class;
      String var5 = var10001;
      CommandContext<?> var4 = var1;
      String var2 = var4.getArgument(var5, var6);
      int var9 = -1634874606;
      String var8 = var2;
      MioType1622 var7 = MioClient.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD;
      boolean var3 = var7.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var8, var9);
      if (var3) {
         String var10000 = recoveredText$12();
         Object[] var11 = new Object[]{var2};
         String var10 = var10000;
         String var12 = var10.formatted(var11);
         MutableText var18 = Text.literal(var12);
         MessageSignatureData var14 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var13 = var18;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var13, var14);
      } else {
         String var15 = recoveredText$13();
         MutableText var19 = Text.literal(var15);
         MessageSignatureData var17 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var16 = var19;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var16, var17);
      }

      return 1;
   }

   private CompletableFuture m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
      CommandContext var1, SuggestionsBuilder var2
   ) {
      int var5 = -728590565;
      MioType0431 var4 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
      ServerInfo var3 = var4.m$$YNYXrDeBoo0tcBdtkZdrvKgnXKVkhrZ7QWBeS5J8PxTq1n7TSFkf4Jyf3oubyNt7VTVv9mjqrSkANJzTpGmu8TRyJPiLWcGli(var5);
      if (var3 == null) {
         SuggestionsBuilder var6 = var2;
         return var6.buildFuture();
      } else {
         String var7 = var3.address;
         Set var10000 = Collections.singleton(var7);
         SuggestionsBuilder var9 = var2;
         Set var8 = var10000;
         return CommandSource.suggestMatching(var8, var9);
      }
   }

   private CompletableFuture m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
      CommandContext var1, SuggestionsBuilder var2
   ) {
      int var4 = -739308154;
      MioType1622 var3 = MioClient.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD;
      Collection var10000 = var3.m$$KlHlkBboeOnGR0I3fL3bL11ZQAF3r3IelIeclIaPL5NQSeGYvNQjQIkoLwgfr2fZGepkZQu6WzDycLdMvhiupXHTZ6rk5J1XG(var4);
      SuggestionsBuilder var6 = var2;
      Collection var5 = var10000;
      return CommandSource.suggestMatching(var5, var6);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "autopreset";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "autoconfig";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "autocfg";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "add";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "server";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "category";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "preset";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "kit";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "value";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "delete";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "Preset %s removed from auto-preset system";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "Failed to remove preset from auto-preset system";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "Server %s removed from auto-preset system";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "Failed to remove server from auto-preset system";
   }
}
