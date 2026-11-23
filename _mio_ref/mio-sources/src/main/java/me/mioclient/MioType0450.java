package me.mioclient;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import net.minecraft.command.CommandSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.hit.EntityHitResult;

public final class MioType0450 extends MioType0758 {
   private final MioEnum1439 m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn;

   public MioType0450(MioEnum1439 var1) {
      super(var1.name().toLowerCase());
      this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn = var1;
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = recoveredText$0();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      Command var4 = var1x -> {
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget instanceof EntityHitResult var3x
            )
          {
            EntityHitResult var6x = var3x;
            if (var6x.getEntity() instanceof PlayerEntity var4x) {
               PlayerEntity var7x = var4x;
               GameProfile var8x = var7x.getGameProfile();
               String var30x = var8x.name();
               int var11x = 1477310783;
               String var10x = var30x;
               MioType0973 var9x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               if (var9x.m$$H4KqNj9LTV1iEyfqzQrw1MmG6MA2vjZH5F5bUn1xTY8g1pgxIHDh25WOvSOXPcpQTkRE0xONO9T4Tzo8v2vXMcCnoQJHIP0oY(var10x, var11x)
                  != this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn) {
                  if (this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn == MioEnum1439.ENEMY) {
                     int var14x = -477028022;
                     String var13x = var30x;
                     MioType0973 var12x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                     var12x.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n(var13x, var14x);
                  } else {
                     int var17x = -1078252745;
                     String var16x = var30x;
                     MioType0973 var15x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                     var15x.m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(var16x, var17x);
                  }

                  String var10000 = recoveredText$25();
                  Object[] var10001x = new Object[]{var30x, null};
                  MioEnum1439 var18x = this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn;
                  var10001x[1] = var18x.m$$uDXtwOP4pHU0aJCSzbPAJY64h93FouxArVWbD31tu0LC06QQF7poviA9lyO6qWg8YpZSIa7zic0YWd11XTjrM7oAu2iE1vPb9();
                  Object[] var20x = var10001x;
                  String var19x = var10000;
                  String var21x = var19x.formatted(var20x);
                  Text var31x = Text.of(var21x);
                  MessageSignatureData var23x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
                  Text var22x = var31x;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22x, var23x);
               } else {
                  String var32x = recoveredText$26();
                  Object[] var34x = new Object[]{var30x, null};
                  MioEnum1439 var24x = this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn;
                  var34x[1] = var24x.m$$uDXtwOP4pHU0aJCSzbPAJY64h93FouxArVWbD31tu0LC06QQF7poviA9lyO6qWg8YpZSIa7zic0YWd11XTjrM7oAu2iE1vPb9();
                  Object[] var26x = var34x;
                  String var25x = var32x;
                  String var27x = var25x.formatted(var26x);
                  Text var33x = Text.of(var27x);
                  MessageSignatureData var29x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
                  Text var28x = var33x;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28x, var29x);
               }
            }
         }

         return 1;
      };
      LiteralArgumentBuilder var3 = var10001;
      var10001 = (LiteralArgumentBuilder)var3.executes(var4);
      String var10002 = recoveredText$1();
      MioType1756 var6 = new MioType1756(new MioType1679());
      String var5 = var10002;
      RequiredArgumentBuilder var45 = MioType0758.argument(var5, var6);
      Command var8 = var1x -> {
         String var10001x = recoveredText$1();
         Class<String[]> var11x = String[].class;
         String var10x = var10001x;
         CommandContext<?> var9x = var1x;
         String[] var2x = var9x.getArgument(var10x, var11x);
         ArrayList var3x = new ArrayList();
         ArrayList var4x = new ArrayList();

         for (String var8x : var2x) {
            int var14x = 1477310783;
            String var13x = var8x;
            MioType0973 var12x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (var12x.m$$H4KqNj9LTV1iEyfqzQrw1MmG6MA2vjZH5F5bUn1xTY8g1pgxIHDh25WOvSOXPcpQTkRE0xONO9T4Tzo8v2vXMcCnoQJHIP0oY(var13x, var14x)
               == this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn) {
               String var16x = var8x;
               ArrayList var15x = var4x;
               var15x.add(var16x);
            } else {
               if (this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn == MioEnum1439.ENEMY) {
                  int var19x = -477028022;
                  String var18x = var8x;
                  MioType0973 var17x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                  var17x.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n(var18x, var19x);
               } else {
                  int var22x = -1078252745;
                  String var21x = var8x;
                  MioType0973 var20x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                  var20x.m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(var21x, var22x);
               }

               String var24x = var8x;
               ArrayList var23x = var3x;
               var23x.add(var24x);
            }
         }

         int var52 = -1;
         ArrayList var25x = var3x;
         if (!var25x.isEmpty()) {
            ArrayList var26x = var3x;
            String var53 = var26x.size() == 1 ? recoveredText$21() : recoveredText$22();
            ArrayList var28x = var3x;
            MioType0450 var27x = this;
            MutableText var55 = var27x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var28x);
            String var10002x = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var53)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$23());
            int var31x = -1609311431;
            String var30x = var10002x;
            MioType0450 var29x = this;
            String var33x = var29x.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var30x, var31x);
            MutableText var32x = var55;
            MutableText var10000 = var32x.append(var33x);
            int var35x = -627233106;
            int var34x = var52;
            MessageSignatureData var37x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var34x, var35x
            );
            MutableText var36x = var10000;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var36x, var37x);
            var52--;
         }

         ArrayList var38x = var4x;
         if (!var38x.isEmpty()) {
            ArrayList var40x = var4x;
            MioType0450 var39x = this;
            String var54 = var39x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var40x);
            ArrayList var42x = var4x;
            MioType0450 var41x = this;
            MutableText var56 = var41x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var42x);
            String var58 = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var54)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$24());
            int var45x = -1609311431;
            String var44x = var58;
            MioType0450 var43x = this;
            String var47x = var43x.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var44x, var45x);
            MutableText var46x = var56;
            MutableText var57 = var46x.append(var47x);
            int var49x = -627233106;
            int var48x = var52;
            MessageSignatureData var51 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var48x, var49x
            );
            MutableText var50x = var57;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var50x, var51);
         }

         return 1;
      };
      RequiredArgumentBuilder var7 = var45;
      ArgumentBuilder var10 = var7.executes(var8);
      LiteralArgumentBuilder var9 = var10001;
      ArgumentBuilder var12 = var9.then(var10);
      LiteralArgumentBuilder var11 = var1;
      var11.then(var12);
      String[] var13 = new String[]{recoveredText$2(), recoveredText$3(), recoveredText$4()};
      RequiredArgumentBuilder var41 = MioType0758.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13);
      Command var15 = var1x -> {
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget instanceof EntityHitResult var3x
            )
          {
            EntityHitResult var6x = var3x;
            if (var6x.getEntity() instanceof PlayerEntity var4x) {
               PlayerEntity var7x = var4x;
               GameProfile var8x = var7x.getGameProfile();
               String var27x = var8x.name();
               int var11x = 1477310783;
               String var10x = var27x;
               MioType0973 var9x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               if (var9x.m$$H4KqNj9LTV1iEyfqzQrw1MmG6MA2vjZH5F5bUn1xTY8g1pgxIHDh25WOvSOXPcpQTkRE0xONO9T4Tzo8v2vXMcCnoQJHIP0oY(var10x, var11x)
                  == this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn) {
                  int var14x = 836170650;
                  String var13x = var27x;
                  MioType0973 var12x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                  var12x.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var13x, var14x);
                  String var10000 = recoveredText$19();
                  Object[] var10001x = new Object[]{var27x, null};
                  MioEnum1439 var15x = this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn;
                  var10001x[1] = var15x.m$$uDXtwOP4pHU0aJCSzbPAJY64h93FouxArVWbD31tu0LC06QQF7poviA9lyO6qWg8YpZSIa7zic0YWd11XTjrM7oAu2iE1vPb9();
                  Object[] var17x = var10001x;
                  String var16x = var10000;
                  String var18x = var16x.formatted(var17x);
                  Text var28x = Text.of(var18x);
                  MessageSignatureData var20x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
                  Text var19x = var28x;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19x, var20x);
               } else {
                  String var29x = recoveredText$20();
                  Object[] var31x = new Object[]{var27x, null};
                  MioEnum1439 var21x = this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn;
                  var31x[1] = var21x.m$$uDXtwOP4pHU0aJCSzbPAJY64h93FouxArVWbD31tu0LC06QQF7poviA9lyO6qWg8YpZSIa7zic0YWd11XTjrM7oAu2iE1vPb9();
                  Object[] var23x = var31x;
                  String var22x = var29x;
                  String var24x = var22x.formatted(var23x);
                  Text var30x = Text.of(var24x);
                  MessageSignatureData var26x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
                  Text var25x = var30x;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25x, var26x);
               }
            }
         }

         return 1;
      };
      RequiredArgumentBuilder var14 = var41;
      RequiredArgumentBuilder var42 = (RequiredArgumentBuilder)var14.executes(var15);
      var10002 = recoveredText$1();
      StringArgumentType var17 = StringArgumentType.greedyString();
      String var16 = var10002;
      RequiredArgumentBuilder var47 = MioType0758.argument(var16, var17);
      SuggestionProvider var19 = this::m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs;
      RequiredArgumentBuilder var18 = var47;
      RequiredArgumentBuilder var48 = var18.suggests(var19);
      Command var21 = var1x -> {
         String var10001x = recoveredText$1();
         Class<String> var11x = String.class;
         String var10x = var10001x;
         CommandContext<?> var9x = var1x;
         String var10000 = var9x.getArgument(var10x, var11x);
         String var13x = " ";
         String var12x = var10000;
         String[] var2x = var12x.split(var13x);
         ArrayList var3x = new ArrayList();
         ArrayList var4x = new ArrayList();

         for (String var8x : var2x) {
            int var16x = 1477310783;
            String var15x = var8x;
            MioType0973 var14x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (var14x.m$$H4KqNj9LTV1iEyfqzQrw1MmG6MA2vjZH5F5bUn1xTY8g1pgxIHDh25WOvSOXPcpQTkRE0xONO9T4Tzo8v2vXMcCnoQJHIP0oY(var15x, var16x)
               == this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn) {
               int var19x = 836170650;
               String var18x = var8x;
               MioType0973 var17x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               var17x.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var18x, var19x);
               String var21x = var8x;
               ArrayList var20x = var3x;
               var20x.add(var21x);
            } else {
               String var23x = var8x;
               ArrayList var22x = var4x;
               var22x.add(var23x);
            }
         }

         int var50x = -1;
         ArrayList var24x = var3x;
         if (!var24x.isEmpty()) {
            ArrayList var26x = var3x;
            MioType0450 var25x = this;
            MutableText var51 = var25x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var26x);
            String var10002x = recoveredText$17();
            int var29x = -1609311431;
            String var28x = var10002x;
            MioType0450 var27x = this;
            String var31x = var27x.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var28x, var29x);
            MutableText var30x = var51;
            MutableText var54 = var30x.append(var31x);
            int var33x = -627233106;
            int var32x = var50x;
            MessageSignatureData var35x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var32x, var33x
            );
            MutableText var34x = var54;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var34x, var35x);
            var50x--;
         }

         ArrayList var36x = var4x;
         if (!var36x.isEmpty()) {
            ArrayList var38x = var4x;
            MioType0450 var37x = this;
            String var52 = var37x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var38x);
            ArrayList var40x = var4x;
            MioType0450 var39x = this;
            MutableText var53 = var39x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var40x);
            String var56 = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var52)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$18());
            int var43x = -1609311431;
            String var42x = var56;
            MioType0450 var41x = this;
            String var45x = var41x.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var42x, var43x);
            MutableText var44x = var53;
            MutableText var55 = var44x.append(var45x);
            int var47x = -627233106;
            int var46x = var50x;
            MessageSignatureData var49x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var46x, var47x
            );
            MutableText var48x = var55;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var48x, var49x);
         }

         return 1;
      };
      RequiredArgumentBuilder var20 = var48;
      ArgumentBuilder var23 = var20.executes(var21);
      RequiredArgumentBuilder var22 = var42;
      ArgumentBuilder var25 = var22.then(var23);
      LiteralArgumentBuilder var24 = var1;
      var24.then(var25);
      String var26 = recoveredText$5();
      var10001 = MioType0758.literal(var26);
      Command var28 = var1x -> {
         MioType0973 var3x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
         List var4x = (List)var3x.getRegistry();
         Stream var10000 = var4x.stream();
         Predicate<MioType1509> lambdaLocal6 = var1xx -> {
            MioType1509 var2xx = var1xx;
            return var2xx.b() == this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn;
         };
         Stream var5x = var10000;
         var10000 = var5x.filter(lambdaLocal6);
         Function<MioType1509, Text> lambdaLocal8 = var0 -> {
            MioType1509 var1xx = var0;
            String var2xx = var1xx.a();
            return Text.of(var2xx);
         };
         Stream var7x = var10000;
         Stream var9x = var7x.map(lambdaLocal8);
         List var2x = var9x.toList();
         String var10001x = recoveredText$16();
         int var12x = -1609311431;
         String var11x = var10001x;
         MioType0450 var10x = this;
         String var13x = var10x.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var11x, var12x);
         MutableText var22x = Text.literal(var13x);
         String var14x = recoveredText$8();
         Text var16x = Text.of(var14x);
         List var15x = var2x;
         Text var18x = Texts.join(var15x, var16x);
         MutableText var17x = var22x;
         MutableText var23x = var17x.append(var18x);
         MessageSignatureData var20x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var19x = var23x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var19x, var20x);
         return 1;
      };
      LiteralArgumentBuilder var27 = var10001;
      ArgumentBuilder var30 = var27.executes(var28);
      LiteralArgumentBuilder var29 = var1;
      var29.then(var30);
      if (this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn != MioEnum1439.ENEMY) {
         String var31 = recoveredText$6();
         var10001 = MioType0758.literal(var31);
         var10002 = recoveredText$7();
         MioType1228 var33 = new MioType1228(MioEnum0354.class, recoveredText$7());
         String var32 = var10002;
         RequiredArgumentBuilder var50 = MioType0758.argument(var32, var33);
         Command var35 = var0 -> {
            String var10001x = recoveredText$7();
            Class<MioEnum0354> var8x = MioEnum0354.class;
            String var7x = var10001x;
            CommandContext<?> var6x = var0;
            MioEnum0354 var1x = var6x.getArgument(var7x, var8x);

            List var2x;
            try {
               MioEnum0354 var9x = var1x;
               var2x = var9x.m$$7IJ1t60doeOCMDDaZXBtB1SBy9Wzg5VTMvmJs6X1uvxywEWsm7YaqBBFM8zZ5ZwKrOZqDHqCOjIoyMmIxzcqmWtiPao4QgmOr();
            } catch (Exception var51) {
               if (var51 instanceof FileNotFoundException) {
                  String var54 = recoveredText$13();
                  Object[] var61 = new Object[1];
                  MioEnum0354 var10x = var1x;
                  var61[0] = var10x.m$$TkHRpmtgreADzwkNpspBjCsB0Yxtvn2e0kR0AeHq9tk4k8owYKKmrL8RcUmI1BXFes8XCcE8XewoJRbrUP2cHXlMrpLSCUx3E();
                  Object[] var12x = var61;
                  String var11x = var54;
                  String var13x = String.format(var11x, var12x);
                  MutableText var55 = Text.literal(var13x);
                  UnaryOperator<Style> lambdaLocal15 = var0x -> {
                     Formatting var2xx = Formatting.RED;
                     Style var1xx = var0x;
                     return var1xx.withColor(var2xx);
                  };
                  MutableText var14x = var55;
                  MutableText var56 = var14x.styled(lambdaLocal15);
                  int var17x = -627233106;
                  byte var16x = -1;
                  MessageSignatureData var62 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                     var16x, var17x
                  );
                  MioType0941.MioEnum0942 var20x = MioType0941.MioEnum0942.LOW;
                  MessageSignatureData var19x = var62;
                  MutableText var18x = var56;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var18x, var19x, var20x);
               } else {
                  var51.printStackTrace();
                  String var10000 = recoveredText$14();
                  Object[] var59 = new Object[1];
                  MioEnum0354 var22x = var1x;
                  var59[0] = var22x.m$$TkHRpmtgreADzwkNpspBjCsB0Yxtvn2e0kR0AeHq9tk4k8owYKKmrL8RcUmI1BXFes8XCcE8XewoJRbrUP2cHXlMrpLSCUx3E();
                  Object[] var24x = var59;
                  String var23x = var10000;
                  String var25x = String.format(var23x, var24x);
                  MutableText var52 = Text.literal(var25x);
                  UnaryOperator<Style> lambdaLocal27 = var0x -> {
                     Formatting var2xx = Formatting.RED;
                     Style var1xx = var0x;
                     return var1xx.withColor(var2xx);
                  };
                  MutableText var26x = var52;
                  MutableText var53 = var26x.styled(lambdaLocal27);
                  int var29x = -627233106;
                  byte var28x = -1;
                  MessageSignatureData var60 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                     var28x, var29x
                  );
                  MioType0941.MioEnum0942 var32x = MioType0941.MioEnum0942.LOW;
                  MessageSignatureData var31x = var60;
                  MutableText var30x = var53;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var30x, var31x, var32x);
               }

               return 1;
            }

            int var3x = 0;
            List var33x = var2x;
            Iterator var4x = var33x.iterator();

            while (true) {
               Iterator var34x = var4x;
               if (!var34x.hasNext()) {
                  String var57 = recoveredText$15();
                  Object[] var63 = new Object[2];
                  int var42x = var3x;
                  var63[0] = var42x;
                  MioEnum0354 var43x = var1x;
                  var63[1] = var43x.m$$TkHRpmtgreADzwkNpspBjCsB0Yxtvn2e0kR0AeHq9tk4k8owYKKmrL8RcUmI1BXFes8XCcE8XewoJRbrUP2cHXlMrpLSCUx3E();
                  Object[] var45x = var63;
                  String var44x = var57;
                  String var46x = String.format(var44x, var45x);
                  MutableText var58 = Text.literal(var46x);
                  int var48x = -627233106;
                  byte var47x = -1;
                  MessageSignatureData var50x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                     var47x, var48x
                  );
                  MutableText var49x = var58;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var49x, var50x);
                  return 1;
               }

               Iterator var35x = var4x;
               String var5x = (String)var35x.next();
               int var38x = -1278762885;
               String var37x = var5x;
               MioType0973 var36x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               if (!var36x.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(var37x, var38x)) {
                  int var41x = -1078252745;
                  String var40x = var5x;
                  MioType0973 var39x = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
                  var39x.m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(var40x, var41x);
                  var3x++;
               }
            }
         };
         RequiredArgumentBuilder var34 = var50;
         ArgumentBuilder var37 = var34.executes(var35);
         LiteralArgumentBuilder var36 = var10001;
         ArgumentBuilder var39 = var36.then(var37);
         LiteralArgumentBuilder var38 = var1;
         var38.then(var39);
      }
   }

   private MutableText m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Collection var1) {
      Collection var2 = var1;
      Stream var10000 = var2.stream();
      Function<String, MutableText> lambdaLocal4 = var1x -> {
         int var4x = 748611929;
         String var3x = var1x;
         MioType0450 var2x = this;
         return var2x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3x, var4x);
      };
      Stream var3 = var10000;
      Stream var5 = var3.map(lambdaLocal4);
      List var9 = var5.toList();
      String var6 = recoveredText$8();
      Text var8 = Text.of(var6);
      List var7 = var9;
      return (MutableText)Texts.join(var7, var8);
   }

   private CompletableFuture m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      CommandContext var1, SuggestionsBuilder var2
   ) {
      int var3;
      label13: {
         SuggestionsBuilder var5 = var2;
         String var10000 = var5.getInput();
         String var7 = " ";
         String var6 = var10000;
         var3 = var6.lastIndexOf(var7);
         if (var3 != -1) {
            SuggestionsBuilder var8 = var2;
            String var9 = var8.getInput();
            if (var3 != var9.length()) {
               var3++;
               break label13;
            }
         }

         SuggestionsBuilder var10 = var2;
         var3 = var10.getStart();
      }

      int var12 = var3;
      SuggestionsBuilder var11 = var2;
      SuggestionsBuilder var4 = var11.createOffset(var12);
      MioType0973 var13 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
      List var14 = (List)var13.getRegistry();
      Stream var22 = var14.stream();
      Predicate<MioType1509> lambdaLocal16 = var1x -> {
         MioType1509 var2x = var1x;
         return var2x.b() == this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn;
      };
      Stream var15 = var22;
      var22 = var15.filter(lambdaLocal16);
      Function<MioType1509, String> lambdaLocal18 = MioContract1193::getName;
      Stream var17 = var22;
      var22 = var17.map(lambdaLocal18);
      SuggestionsBuilder var20 = var4;
      Stream var19 = var22;
      return CommandSource.suggestMatching(var19, var20);
   }

   private String m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Collection var1) {
      Collection var2 = var1;
      return var2.size() == 1 ? recoveredText$9() : recoveredText$10();
   }

   private String m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(String var1, int var2) {
      String var10001 = recoveredText$11();
      MioEnum1439 var3 = this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn;
      String var6 = var3.m$$uDXtwOP4pHU0aJCSzbPAJY64h93FouxArVWbD31tu0LC06QQF7poviA9lyO6qWg8YpZSIa7zic0YWd11XTjrM7oAu2iE1vPb9();
      String var5 = var10001;
      String var4 = var1;
      String var10000 = var4.replace(var5, var6);
      var10001 = recoveredText$12();
      MioEnum1439 var7 = this.m$$L3vP96sAJvGCIhSLXI5F6Se8MSMZgLOFRdZtyDRacS5kCRL00IZ1iW2Z6WkNhCWRVg8TFszUpfDrtUYlMORK9zw3pVjvrgdMn;
      String var10 = MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(
         var7.m$$uDXtwOP4pHU0aJCSzbPAJY64h93FouxArVWbD31tu0LC06QQF7poviA9lyO6qWg8YpZSIa7zic0YWd11XTjrM7oAu2iE1vPb9()
      );
      String var9 = var10001;
      String var8 = var10000;
      return var8.replace(var9, var10);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "add";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "names";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "remove";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "delete";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "del";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "list";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "sync";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "importer";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return ", ";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "is";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "are";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "%s";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "%S";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "Couldn't find %s friends file";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "Couldn't import friends from %s due to an unknown error, check your log file";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "Added %d new friends from %s";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "%S list: ";
   }

   // $VF: synthetic method
   private static String recoveredText$17() {
      return " was removed from your %s list";
   }

   // $VF: synthetic method
   private static String recoveredText$18() {
      return " \u0001 not your %s";
   }

   // $VF: synthetic method
   private static String recoveredText$19() {
      return "%s was removed from your %s list";
   }

   // $VF: synthetic method
   private static String recoveredText$20() {
      return "%s is not in your %s list";
   }

   // $VF: synthetic method
   private static String recoveredText$21() {
      return "has";
   }

   // $VF: synthetic method
   private static String recoveredText$22() {
      return "have";
   }

   // $VF: synthetic method
   private static String recoveredText$23() {
      return " \u0001 been added to your %s list";
   }

   // $VF: synthetic method
   private static String recoveredText$24() {
      return " \u0001 already in your %s list";
   }

   // $VF: synthetic method
   private static String recoveredText$25() {
      return "%s has been added to your %s list";
   }

   // $VF: synthetic method
   private static String recoveredText$26() {
      return "%s is already in your %s list";
   }
}
