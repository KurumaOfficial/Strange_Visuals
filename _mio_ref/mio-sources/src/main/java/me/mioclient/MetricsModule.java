package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;

public class MetricsModule extends MioType1768 {
   private static AntiCheatModule m$$3Pcd0eWBKax9yISCGmtCe9RTFe5o0P4gtLSeiYXB0ANopyTaiXt8QbiFc2lLkcpazTbfgDJryyGO4KpAwSeSSGEZbj1F2IC1g;
   private final MioType0042 m$$LPTBs3f8PQb1cGdHQ7HO2mqRSElY1312Owwt1NQRiY5BNT5qRawEPEc0a5DFvnVAv6aTVKYFs9FPNSLMUdwOY4CVKmGY94zrL;
   private final MioType0042 m$$a0XmntNBh582OT26xknx05gkhR81GqucbhKY0awCvc7dwgCgFIInejPmKQbRZAdqkIj7ie5P6i28CzBcZsKRH4aEJTLqiRiK0;
   private final MioType0042 m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR;
   private final MioType0042 m$$AxNqxM9U7hOhAKkMwsL7tzGQSrxthPKCvJTacNuKHEMypYDVYdbuGBD9rPeUt5gbebyPdAyBj9raYdhiq7Hm2WO3xLORYUYBf;
   private final MioType0042 m$$RmJHlNaPYEuyRzFUdgLTbiIyy9LqCbCnJIBWPiG6qDgNrPrPy7FFN49HFFcq1dTMjDTvFrFYihXRa46eEWMyjrtRUYQdT7fVe;
   private final MioType0042 m$$nL58P0XKKKA4hBHMKwBq3pJDEFieCjbx0L8MjxWfSCp4QUQ57EiKbpVPa0fMrJS4ePmlM4WL3teq4mrvX1yB1YSsWmEwnBUtI;
   private final MioType0042 m$$kPR15y4UjAddISfOUsLK6C1L6iVsPs0u6u67ixmgYWpBfRXheTyfubfLdafzbFRiji7Qr2pqS6dHaW3uHmwsNmsnEhud7dwMg;
   private final MioType0042 m$$R56i3wdPw9gvzcxJhdkbfNKN8VNryTiCzzBcxzNcchJDlsFhn7vgVtJnvSYMsuInRYyc7OODoFKLbJOCzHRitx9UQD6qH3fos;
   private final MioType0042 m$$SxTsLpkBAbrFzblWmxj4HcrFvQLBYBF7zdBl4LBOSRnWkDPH67jKQF1Cc8pZTZ2kZR1sKqcwcpgESlb3e0yUUEORENkUtAixR;
   private final MioType0042 m$$L4JNKvhuDKFQDzIzkVA6Lv83oKrx1JkbyAXhTf44B5sC8mJmiIIKXOMG7FYy6GxBxFpXF69whEXoofcdEvLDSeWBzjwjL26eA;
   private final List m$$Gj6dH3BAoGbVSZqUquycchyKxaIW7SWHRoZQuCiVGTzur56JLMteFGbD7JxsaqqLW20bvZpjwvnpVlvzbxzfSBXjRiESPaazc;
   private Text m$$84pF6SZYwinPjBaKXNEQfEsdGMIFMNpDDmGuSV3aPM6MD3V8NbbDFbDb7YXXh7yczYbYKdnJoRjk0zO4UM0IUg5pjwsbivw18;
   private int m$$36DTeHqi7Gw6uDQYBjzuMLJFtNeMmvq00srnqnxSSopGFQjMm8oJrx5OYhBE4NOdmUD1pc5oDq9NJVjgXDR6lFCWK5BdROZaB;
   private int m$$vUajL7LvIjS0klimb2ZsEX2Vc2PAWRfMGRvcMMQ0i3GhmuHqNIWSmWWccPyqkj6OBi5QPcImHzFwuMoW2m8SVSfpntdHh06Ta;
   private static int protectionSeed = -347590893;
   private static final String[] g;
   private static final String[] h;
   private static final long[] m;
   private static final Integer[] n;
   private static final long[] q;
   private static final Long[] r;
   private static final Object[] w;
   private static final String[] x;

   public MetricsModule() {
      super(recoveredText$0(), recoveredText$1(), recoveredText$2());
      String var10004 = recoveredText$3();
      boolean var1 = true;
      MioType1316 var2 = new MioType1316(var10004, var1);
      MioType0042 var4 = var2.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt();
      MetricsModule var3 = this;
      this.m$$LPTBs3f8PQb1cGdHQ7HO2mqRSElY1312Owwt1NQRiY5BNT5qRawEPEc0a5DFvnVAv6aTVKYFs9FPNSLMUdwOY4CVKmGY94zrL = var3.add(var4);
      var10004 = recoveredText$4();
      boolean var5 = false;
      MioType1316 var10002 = new MioType1316(var10004, var5);
      MioType0042[] var7 = new MioType0042[]{this.m$$LPTBs3f8PQb1cGdHQ7HO2mqRSElY1312Owwt1NQRiY5BNT5qRawEPEc0a5DFvnVAv6aTVKYFs9FPNSLMUdwOY4CVKmGY94zrL};
      MioType1316 var6 = var10002;
      MioType0042 var9 = var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
      MetricsModule var8 = this;
      this.m$$a0XmntNBh582OT26xknx05gkhR81GqucbhKY0awCvc7dwgCgFIInejPmKQbRZAdqkIj7ie5P6i28CzBcZsKRH4aEJTLqiRiK0 = var8.add(var9);
      var10004 = recoveredText$5();
      boolean var10 = true;
      MioType1316 var12 = new MioType1316(var10004, var10);
      MetricsModule var11 = this;
      this.m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR = var11.add(var12);
      var10004 = recoveredText$6();
      boolean var13 = true;
      MioType1316 var15 = new MioType1316(var10004, var13);
      MetricsModule var14 = this;
      this.m$$AxNqxM9U7hOhAKkMwsL7tzGQSrxthPKCvJTacNuKHEMypYDVYdbuGBD9rPeUt5gbebyPdAyBj9raYdhiq7Hm2WO3xLORYUYBf = var14.add(var15);
      var10004 = recoveredText$7();
      boolean var16 = true;
      MioType1316 var18 = new MioType1316(var10004, var16);
      MetricsModule var17 = this;
      this.m$$RmJHlNaPYEuyRzFUdgLTbiIyy9LqCbCnJIBWPiG6qDgNrPrPy7FFN49HFFcq1dTMjDTvFrFYihXRa46eEWMyjrtRUYQdT7fVe = var17.add(var18);
      var10004 = recoveredText$8();
      boolean var19 = true;
      MioType1316 var21 = new MioType1316(var10004, var19);
      MetricsModule var20 = this;
      this.m$$nL58P0XKKKA4hBHMKwBq3pJDEFieCjbx0L8MjxWfSCp4QUQ57EiKbpVPa0fMrJS4ePmlM4WL3teq4mrvX1yB1YSsWmEwnBUtI = var20.add(var21);
      var10004 = recoveredText$9();
      boolean var22 = false;
      MioType1316 var24 = new MioType1316(var10004, var22);
      MetricsModule var23 = this;
      this.m$$kPR15y4UjAddISfOUsLK6C1L6iVsPs0u6u67ixmgYWpBfRXheTyfubfLdafzbFRiji7Qr2pqS6dHaW3uHmwsNmsnEhud7dwMg = var23.add(var24);
      var10004 = recoveredText$10();
      boolean var25 = false;
      MioType1316 var27 = new MioType1316(var10004, var25);
      MetricsModule var26 = this;
      this.m$$R56i3wdPw9gvzcxJhdkbfNKN8VNryTiCzzBcxzNcchJDlsFhn7vgVtJnvSYMsuInRYyc7OODoFKLbJOCzHRitx9UQD6qH3fos = var26.add(var27);
      var10004 = recoveredText$11();
      boolean var28 = false;
      MioType1316 var29 = new MioType1316(var10004, var28);
      MioType0042 var31 = var29.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt();
      MetricsModule var30 = this;
      this.m$$SxTsLpkBAbrFzblWmxj4HcrFvQLBYBF7zdBl4LBOSRnWkDPH67jKQF1Cc8pZTZ2kZR1sKqcwcpgESlb3e0yUUEORENkUtAixR = var30.add(var31);
      var10004 = recoveredText$12();
      boolean var32 = false;
      var10002 = new MioType1316(var10004, var32);
      MioType0042[] var34 = new MioType0042[]{this.m$$SxTsLpkBAbrFzblWmxj4HcrFvQLBYBF7zdBl4LBOSRnWkDPH67jKQF1Cc8pZTZ2kZR1sKqcwcpgESlb3e0yUUEORENkUtAixR};
      MioType1316 var33 = var10002;
      MioType0042 var36 = var33.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var34);
      MetricsModule var35 = this;
      this.m$$L4JNKvhuDKFQDzIzkVA6Lv83oKrx1JkbyAXhTf44B5sC8mJmiIIKXOMG7FYy6GxBxFpXF69whEXoofcdEvLDSeWBzjwjL26eA = var35.add(var36);
      this.m$$Gj6dH3BAoGbVSZqUquycchyKxaIW7SWHRoZQuCiVGTzur56JLMteFGbD7JxsaqqLW20bvZpjwvnpVlvzbxzfSBXjRiESPaazc = new ArrayList();
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         new MioType0983(this, this.m$$Gj6dH3BAoGbVSZqUquycchyKxaIW7SWHRoZQuCiVGTzur56JLMteFGbD7JxsaqqLW20bvZpjwvnpVlvzbxzfSBXjRiESPaazc)
      );
      this.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(-485518890)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1753.BOTTOM_RIGHT);
   }

   @Override
   public void onEnable() {
      List var1 = this.m$$Gj6dH3BAoGbVSZqUquycchyKxaIW7SWHRoZQuCiVGTzur56JLMteFGbD7JxsaqqLW20bvZpjwvnpVlvzbxzfSBXjRiESPaazc;
      var1.clear();
      List var10000 = this.m$$Gj6dH3BAoGbVSZqUquycchyKxaIW7SWHRoZQuCiVGTzur56JLMteFGbD7JxsaqqLW20bvZpjwvnpVlvzbxzfSBXjRiESPaazc;
      MioType0042 var2;
      MioType1532 var10001 = new MioType1532(
         () -> {
            MioType0042 var1x = this.m$$a0XmntNBh582OT26xknx05gkhR81GqucbhKY0awCvc7dwgCgFIInejPmKQbRZAdqkIj7ie5P6i28CzBcZsKRH4aEJTLqiRiK0;
            Boolean var2x = (Boolean)var1x.getValue();
            String var10000x = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var2x ? recoveredText$20() : recoveredText$21()
               )
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$22());
            Object[] var10001x = new Object[]{Formatting.WHITE, null};
            int var4x = 3826358;
            MioType0265 var3x = MioClient.m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb;
            double var10004 = var3x.m$$BjrKwy8dZu7FyeWmA1w0EC1yfBniTONKRiLu00G4AWIWxP3XaXkp7rHlUwKUrczMVNMAmPRUYkOiPM3guZU3t6LxEweYhpv2x(var4x);
            MioType0042 var5x = this.m$$a0XmntNBh582OT26xknx05gkhR81GqucbhKY0awCvc7dwgCgFIInejPmKQbRZAdqkIj7ie5P6i28CzBcZsKRH4aEJTLqiRiK0;
            Boolean var6x = (Boolean)var5x.getValue();
            double var10005;
            if (var6x) {
               long var7x = 4615288898129284301L;
               var10005 = 3.6;
            } else {
               long var9x = 4607182418800017408L;
               var10005 = 1.0;
            }

            double var11x = var10004 / var10005;
            var10001x[1] = var11x;
            Object[] var14x = var10001x;
            String var13x = var10000x;
            var10000x = var13x.formatted(var14x);
            String var17x = ".";
            String var16x = ",";
            String var15x = var10000x;
            String var18x = var15x.replace(var16x, var17x);
            return Text.literal(var18x);
         },
         (var2 = this.m$$LPTBs3f8PQb1cGdHQ7HO2mqRSElY1312Owwt1NQRiY5BNT5qRawEPEc0a5DFvnVAv6aTVKYFs9FPNSLMUdwOY4CVKmGY94zrL)::getValue
      );
      MioType0042 var3;
      MioType1532 var10002 = new MioType1532(() -> {
         String var10000x = recoveredText$19();
         Object[] var10001x = new Object[]{Formatting.WHITE, null};
         int var1x = 1403617641;
         MioType0431 var0 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
         float var2x = var0.m$$hMUJ8AVHTUz3I8ZhJlJLjho4dJ0MLNe44hHJ8UgpTy1MZN2fd1Z2RsJH6i82YZDMjtuehWZTnpTaH3zsb4nmLUu4uIHHkbGia(var1x);
         var10001x[1] = var2x;
         Object[] var4x = var10001x;
         String var3x = var10000x;
         var10000x = var3x.formatted(var4x);
         String var7x = ".";
         String var6x = ",";
         String var5x = var10000x;
         String var8x = var5x.replace(var6x, var7x);
         return Text.literal(var8x);
      }, (var3 = this.m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR)::getValue);
      MioType0042 var4;
      MioType1532 var19 = new MioType1532(() -> {
         String var10000x = recoveredText$18();
         Object[] var10001x = new Object[]{Formatting.WHITE, null};
         int var1x = -655700711;
         MioType0431 var0 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
         int var2x = var0.m$$E9TUCQq6PRMURnhIbGGMqnDJ12F31MvFKyNNnsh7LNSQJpNvr7NgIPVN4eX3hPIXESqmhpunXkdTlVmObTLGt3EVlDkbvZyZC(var1x);
         var10001x[1] = var2x;
         Object[] var4x = var10001x;
         String var3x = var10000x;
         String var5x = var3x.formatted(var4x);
         return Text.literal(var5x);
      }, (var4 = this.m$$AxNqxM9U7hOhAKkMwsL7tzGQSrxthPKCvJTacNuKHEMypYDVYdbuGBD9rPeUt5gbebyPdAyBj9raYdhiq7Hm2WO3xLORYUYBf)::getValue);
      MioType0042 var5;
      MioType1532 var21 = new MioType1532(() -> {
         String var10000x = recoveredText$17();
         Object[] var10001x = new Object[]{Formatting.WHITE, null};
         int var1x = -1573877435;
         MioType0205 var0 = MioClient.m$$nsR17iH5wJHLjSTYrGE0hcxBeL8FLk4Muy51DLlkFQTS3wyyIcVlRKLYV1FQikKMQe9tzN5qaDWcPXn0bwVUhvwCWagzVqAO5;
         int var2x = var0.m$$W6yAqq7NUF8FZxCu6GZoWG1N6bXkli5SFNdKPs3sWLMG54qBaj3dQ9npgiNmpqh1RPknXlFhxgrseTogidNXaQShc4zMQSsxV(var1x);
         var10001x[1] = var2x;
         Object[] var4x = var10001x;
         String var3x = var10000x;
         String var5x = var3x.formatted(var4x);
         return Text.literal(var5x);
      }, (var5 = this.m$$RmJHlNaPYEuyRzFUdgLTbiIyy9LqCbCnJIBWPiG6qDgNrPrPy7FFN49HFFcq1dTMjDTvFrFYihXRa46eEWMyjrtRUYQdT7fVe)::getValue);
      MioType0042 var6;
      MioType1532 var23 = new MioType1532(
         () -> {
            String var10000x = recoveredText$16();
            Object[] var10001x = new Object[]{Formatting.WHITE, null};
            ClientPlayNetworkHandler var0 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
            var10001x[1] = ((ClientCommonNetworkHandler)var0).getBrand();
            Object[] var2x = var10001x;
            String var1x = var10000x;
            String var3x = var1x.formatted(var2x);
            return Text.literal(var3x);
         },
         (var6 = this.m$$nL58P0XKKKA4hBHMKwBq3pJDEFieCjbx0L8MjxWfSCp4QUQ57EiKbpVPa0fMrJS4ePmlM4WL3teq4mrvX1yB1YSsWmEwnBUtI)::getValue
      );
      MioType1532 var25 = new MioType1532(() -> {
         String var1x = recoveredText$15();
         MutableText var10000x = Text.literal(var1x);
         int var3x = -202444092;
         MetricsModule var2x = this;
         Text var5x = var2x.m$$SoNnKW5TPeTRkNkkuWJ1SXCOyFccicajBmJp0sFawnFI0yxoby0bzWslcvNK1yMD31IOyu9YX3sDjDXvQUUYwrwG0173BLdYr(var3x);
         MutableText var4x = var10000x;
         return var4x.append(var5x);
      }, () -> {
         boolean var10000x;
         label13: {
            MioType0042 var1x = this.m$$kPR15y4UjAddISfOUsLK6C1L6iVsPs0u6u67ixmgYWpBfRXheTyfubfLdafzbFRiji7Qr2pqS6dHaW3uHmwsNmsnEhud7dwMg;
            Boolean var2x = (Boolean)var1x.getValue();
            if (var2x) {
               ClientPlayerEntity var3x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ItemStack var4x = ((LivingEntity)var3x).getMainHandStack();
               if (var4x.isDamageable()) {
                  var10000x = true;
                  break label13;
               }
            }

            var10000x = false;
         }

         boolean var5x = var10000x;
         return var5x;
      });
      MioType0042 var7;
      MioType1532 var27 = new MioType1532(() -> {
         String var10000x = recoveredText$14();
         Object[] var10001x = new Object[]{Formatting.WHITE, null};
         int var1x = this.m$$36DTeHqi7Gw6uDQYBjzuMLJFtNeMmvq00srnqnxSSopGFQjMm8oJrx5OYhBE4NOdmUD1pc5oDq9NJVjgXDR6lFCWK5BdROZaB;
         var10001x[1] = var1x;
         Object[] var3x = var10001x;
         String var2x = var10000x;
         String var4x = var2x.formatted(var3x);
         return Text.literal(var4x);
      }, (var7 = this.m$$SxTsLpkBAbrFzblWmxj4HcrFvQLBYBF7zdBl4LBOSRnWkDPH67jKQF1Cc8pZTZ2kZR1sKqcwcpgESlb3e0yUUEORENkUtAixR)::getValue);
      MioType0042 var8;
      MioType1532 var16 = new MioType1532(() -> {
         String var10000x = recoveredText$13();
         Object[] var10001x = new Object[]{Formatting.WHITE, null};
         int var1x = this.m$$vUajL7LvIjS0klimb2ZsEX2Vc2PAWRfMGRvcMMQ0i3GhmuHqNIWSmWWccPyqkj6OBi5QPcImHzFwuMoW2m8SVSfpntdHh06Ta;
         var10001x[1] = var1x;
         Object[] var3x = var10001x;
         String var2x = var10000x;
         String var4x = var2x.formatted(var3x);
         return Text.literal(var4x);
      }, (var8 = this.m$$R56i3wdPw9gvzcxJhdkbfNKN8VNryTiCzzBcxzNcchJDlsFhn7vgVtJnvSYMsuInRYyc7OODoFKLbJOCzHRitx9UQD6qH3fos)::getValue);
      MioType1532 var15 = var27;
      MioType1532 var14 = var25;
      MioType1532 var13 = var23;
      MioType1532 var12 = var21;
      MioType1532 var11 = var19;
      MioType1532 var10 = var10002;
      MioType1532 var9 = var10001;
      List var18 = List.of(var9, var10, var11, var12, var13, var14, var15, var16);
      List var17 = var10000;
      var17.addAll(var18);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      List var10000 = this.m$$Gj6dH3BAoGbVSZqUquycchyKxaIW7SWHRoZQuCiVGTzur56JLMteFGbD7JxsaqqLW20bvZpjwvnpVlvzbxzfSBXjRiESPaazc;
      Function<MioType1532, Float> lambdaLocal4 = var0 -> {
         MioType0674 var10000x = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td;
         int var2x = -1920533816;
         MioType1532 var1x = var0;
         Text var3x = var1x.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(var2x);
         float var4x = -var10000x.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var3x.getString());
         return var4x;
      };
      Comparator var6 = Comparator.comparing(lambdaLocal4);
      List var5 = var10000;
      var5.sort(var6);
      this.m$$vUajL7LvIjS0klimb2ZsEX2Vc2PAWRfMGRvcMMQ0i3GhmuHqNIWSmWWccPyqkj6OBi5QPcImHzFwuMoW2m8SVSfpntdHh06Ta = this.m$$36DTeHqi7Gw6uDQYBjzuMLJFtNeMmvq00srnqnxSSopGFQjMm8oJrx5OYhBE4NOdmUD1pc5oDq9NJVjgXDR6lFCWK5BdROZaB = 0;
      int var8 = -1464033906;
      MioType0406 var7 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      List var9 = var7.m$$4ABRMzXKitflrqG0VngWmqpA4tDvIUy7It76vOabngpShTSTU67u0xFDfMCHtq5DMX6Pwi1KJoc98fYPfDJGq4uuboAyJwkFE(var8);
      Iterator var2 = var9.iterator();

      while (true) {
         Iterator var10 = var2;
         if (!var10.hasNext()) {
            MioType0042 var12 = this.m$$L4JNKvhuDKFQDzIzkVA6Lv83oKrx1JkbyAXhTf44B5sC8mJmiIIKXOMG7FYy6GxBxFpXF69whEXoofcdEvLDSeWBzjwjL26eA;
            Boolean var13 = (Boolean)var12.getValue();
            if (var13) {
               this.m$$36DTeHqi7Gw6uDQYBjzuMLJFtNeMmvq00srnqnxSSopGFQjMm8oJrx5OYhBE4NOdmUD1pc5oDq9NJVjgXDR6lFCWK5BdROZaB /= 2;
            }

            return;
         }

         Iterator var11 = var2;
         BlockEntity var3 = (BlockEntity)var11.next();
         if (var3 instanceof ChestBlockEntity || var3 instanceof BarrelBlockEntity) {
            this.m$$36DTeHqi7Gw6uDQYBjzuMLJFtNeMmvq00srnqnxSSopGFQjMm8oJrx5OYhBE4NOdmUD1pc5oDq9NJVjgXDR6lFCWK5BdROZaB++;
         }

         if (var3 instanceof ShulkerBoxBlockEntity) {
            this.m$$vUajL7LvIjS0klimb2ZsEX2Vc2PAWRfMGRvcMMQ0i3GhmuHqNIWSmWWccPyqkj6OBi5QPcImHzFwuMoW2m8SVSfpntdHh06Ta++;
         }
      }
   }

   private Text m$$SoNnKW5TPeTRkNkkuWJ1SXCOyFccicajBmJp0sFawnFI0yxoby0bzWslcvNK1yMD31IOyu9YX3sDjDXvQUUYwrwG0173BLdYr(int var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var2 = ((LivingEntity)var4).getMainHandStack();
      int var6 = (-935175532 ^ var1 >>> 4) - 1390363568 ^ protectionSeed & var1;
      ItemStack var5 = var2;
      Text var3 = m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(var5, var6);
      ItemStack var7 = var2;
      if (var7.getMaxDamage() == 0 && this.m$$84pF6SZYwinPjBaKXNEQfEsdGMIFMNpDDmGuSV3aPM6MD3V8NbbDFbDb7YXXh7yczYbYKdnJoRjk0zO4UM0IUg5pjwsbivw18 != null) {
         return this.m$$84pF6SZYwinPjBaKXNEQfEsdGMIFMNpDDmGuSV3aPM6MD3V8NbbDFbDb7YXXh7yczYbYKdnJoRjk0zO4UM0IUg5pjwsbivw18;
      }

      this.m$$84pF6SZYwinPjBaKXNEQfEsdGMIFMNpDDmGuSV3aPM6MD3V8NbbDFbDb7YXXh7yczYbYKdnJoRjk0zO4UM0IUg5pjwsbivw18 = var3;
      return var3;
   }

   private static Text m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(ItemStack var0, int var1) {
      ItemStack var6 = var0;
      int var2 = var6.getMaxDamage();
      ItemStack var7 = var0;
      int var3 = var2 - var7.getDamage();
      float var4 = (float)var3 / var2;
      Color var8 = MioType1030.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var4);
      int var5 = var8.hashCode();
      double var9 = var4;
      if (Double.isNaN(var9)) {
         var5 = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      }

      int var11 = var3;
      String var12 = String.valueOf(var11);
      MutableText var10000 = Text.literal(var12);
      int var14 = var5;
      MutableText var13 = var10000;
      return var13.withColor(var14);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00ac\u00ceH\u00a3\u0015#\u0006\u001d",
         "\u0085\u00f4\u00ec\u00850Y\u00cb|\u00dd\u00bc\b\u001at",
         "\u00c2dz@\u008d\u00ff\u00b0",
         "j\u009b\u00f3\u00c9 \u001dF\u008e]\u00ecq",
         "\u008cJ\u0001\u00f2\u00b3\u0001A",
         "\u00a9.\u00b8\u00bf\u000b\u00a0\u00c5'\u000bi",
         "tK\u00c2`\u00e8\u0088i\u00ab",
         "\u00f1\u00d5\u00e3",
         "\u00cf}\u00b2\u0010\u000f\u00c8jW&\u00b8\u00ed",
         "\u0014\u00b3<\u00cc\u00d9\u00bdy\u009a\u00ban",
         "\u001f\u0018\u00ad\u0015\b\u00cc\u00db\u00a1,\u0090\u00fc",
         "4\u0080\u00db",
         "Q\u00f1d(1",
         "j4\u00f4f)\u0087",
         "\u00ea\u00a5i\u0097",
         "5\u00ea+",
         "\u0090`^\u0005{$\u001b>\u007f\u00ff\u00b8[n",
         "\u00f7\u000e\u00b5~\u00ef\u0005v\u00ee\u00a5\u008f\u009dr~\u0019kM",
         "\u0080\u0093Li$",
         "\u00c9Z\u001b\u0087",
         "E\u0089\u00f1",
         "S\u0002C\u00e8",
         "\u00b8\u0089#\u0012\u00e7\u00ec\u00ab9\f\u00cb\u001a"
      };
      g = var0;
      String[] var1 = new String[23];
      h = var1;
      long[] var2 = new long[]{
         -8795236542092674608L,
         1931128075506181072L,
         -7573671598886544966L,
         -1333521535698291707L,
         -4994371837582180566L,
         7350573931884644845L,
         1266762762483589559L,
         7028778823267733756L,
         7994945903167410395L,
         -7224976522325084736L,
         -5942520292854029385L,
         1461374769346142384L,
         523313815054305902L,
         -6821839776980335141L,
         -4595850757785727354L,
         4819094651755267439L,
         -4716713173256667026L,
         -6795492073122255459L,
         -8761714768876172880L,
         -1291041501699205390L,
         -5109857131627141196L,
         -6715375403133225108L,
         -4947858188734638317L,
         2469652257445538601L,
         7888484557237475929L,
         5812553747482771673L,
         -6696679620774353031L,
         7192338415631052485L,
         -8771582669755603482L,
         2490539569650279045L,
         1446493493817585752L,
         7732740609612984334L,
         -4357798881313811439L,
         -1050276844590591932L,
         -6191082525740843448L,
         5976486841802045186L,
         -7268795697130498945L,
         8277023988656950254L,
         -850766174371440314L,
         -7225575026065106538L,
         -6896055399099586322L,
         -7592150451253374715L,
         -5742343435508399368L,
         -780420678812365988L,
         3735040580419506041L
      };
      m = var2;
      Integer[] var3 = new Integer[45];
      n = var3;
      long[] var4 = new long[]{
         5672031092450190750L,
         1796085441687342791L,
         5891113576617186131L,
         1788422886382716738L,
         1378059011268406419L,
         3672176607422424696L,
         8418459766234005450L,
         3234860810504885978L,
         830575778519518139L,
         6913951154241464105L,
         5514820715986724352L,
         769468312253661133L,
         7415863552521248375L
      };
      q = var4;
      Long[] var5 = new Long[13];
      r = var5;
      Object[] var6 = new Object[]{
         "M\t\f\u001f9DF\u0006\u001dP^FS\r\u001d\u001be",
         int.class,
         "\u0000\u001b\u0001D\u0016$\u0000\u001b\u0016\u0018\u001a+\u001aP\u0016\u0006\u001a>\u001d!G_M|",
         "JP\u0012>\"\u0019A_\u0003q_\u0001RX\n8",
         "$HZnA&$HM2M)>\u0003M,M<9r\u001br\u0019\u007f",
         "_ceTD%Qj\"\\C>\u001cko\u001d\u001b-TA\u0012Ja?x@8Z{2hL\twN&dL\nj`3\u0004L$uyysA\u001cr\\\u000ev5\rah=\u0002s>O\u0018x[k9nn ai9]\\?}w2Q\\/PU}lZ&YA\u0013JE\u0000@3\u0006ie\u0010fP\u001f\r`\u000esrxPI",
         "\u007f#CiR'\n\u0003HfChk\rCmG2\u001f",
         "\u0016/g3p\u0007\u0018& ;w\u001cU'mz\\+\f\u000f,2R^4'\fmu/\u0014.\u00188WPM\r-5`9\t}>*,\u0006\u00199!\bP-5,/\u0019['9}<4['#\u000e.4x;\b+\u001d\u0019X?>= fT!*(\"\u001fS_I-!\b/1\u000f\u001a\u00032~\u000eO\u001f~\u0013U\r/s\f\u0013X",
         long.class,
         "&\u001bOdl:;\u000e\u0017F-7#\b",
         "\u007fd=\\>\u007ftk,\u0013T|`g'X",
         double.class,
         boolean.class,
         "\u0014bLd\u0000S\u0014b[8\f\\\u000e)[&\fI\tX\t}T\u0003",
         "CF%\u0015.$MOb\u001d)?\u0000N/\\\u0002?clm<\u0004\u001cmsY\u000b\u000f\bMwQL\t;yF23\u0004\tJ\u0010o\u0000\u0013$xPa1\u0001>k{z\r=&|Ny.\u000e\u001aH\u0010a\u000ewsorZ6\u000b\bjq\\?>}x\u0012c!\n\u001f@P8\u001f4 cU[O-rb\u00102\u0013%\u001ajOj\u001e3",
         "hmE+m\u0003ve_d\u000f\u001fqx",
         ",!yD1L2)c\u000bVM#2nQpK",
         "4o#loS?`2#\u000e]4k6y",
         "mv/S%@fy>\u001cICh{<Se",
         "MyCXbHSqY\u0017\u000fRJhTK-IHj",
         "\u0005dV\b\u0000\u0006\u001blLGH\u0006\u0001fT\u0000A\u001dACU\u0007M\u0007\u0006jN",
         "aKp\fBboB7\u0004Ey\"CzE\u001bZBt*;\u0018lIDg\u0016\u00184>\u001c6\ngwf^\n/}b?k\u0016&c}~I-/Xduc\u0012\u0002B@V^5\u0014qc4Fn\u0012\u001feHBl0JXxz\u0018UjfCM:\u0011m?V}\u0006$s]Evg'bFC\u0016h\u0006ZuaA9(O",
         void.class,
         "@:M^\u000f\u001fN3\nV\b\u0004\u00032G\u0017' \u001en!u\u000e\u0012\u007fg-vV\u0013C\b\u001a[\bCXf\u0017\u007f1\u0013a3\u0001a\u0002\u001c\u00187(\u0005\u001c>C3\u0007KR$n0\u0001ASFf0\u001bW\b\u001be\u0012-a\b\u0005\u0015j\u0012T,EN\u0014TcS@\\\fTy%\u0000\u0015\u001e\fr4\u0003u+\u000ep\u0003D\u001a3[e>",
         "d\u0007L$+\u0000V$B-l\bQ?\u000f,!I\u000f\u001co\u001bq7\f*d+<\u001a\fr\u0013sm\u0006s1K1Q#i$\u0012\u0004M*w;S&v#L\"X\fI\u000eV\u0006{1n\u0018e%\u0019)5\u001e\u000b#e-7<^\u001eU\u0015CY~ n\"a\u001dyy{\u0012](g\u001bh\u0019<+v\u0000ny3\nN3L.b$[p",
         "\u0019>^\u000bS2\u0019>IW_=\u0003uII_(\u0004\u0004\u001d\u0011\b",
         "^M96%\"PD~>\"9\u001dE3\u007f-5vYuj ~{\u001eZ9<}\u0003K}\f\n.`Oac\u0000\bV_mn{$t`}0z<j}M5\u001f}Bi\u007fo\u001f9Kao06z]\u0019S\"=\u0017\u0005en/\u0003\u001a\u0006IX2\u000f\u000f\u0003eF6.!]\u0019ok\u001d\u001bJ~x\u001f5#CP[8|",
         "\u00000@j?P\u000e9\u0007b8KC8J#%k484TnR)\u0016_a>|?:\u0016_\"i\u0015\u0014\u0016F`N_l\u000b`\u0005\n\u0003c\u001fLcZ\u001f\u000f:_:r'\u001a7K5}]4*j\u0011p\u001a%\u0018P5e\u00008\u0004>\u001fk\u00157,V4\f\u001a\f$2bT.\u0004Zf;p#\u0013YW\u0012N\u000f\u00019K\u0010",
         "e\fU2\t&n\u0003D}a&`\fW",
         float.class,
         "3T8ea\u0001-\\\"*\f\u001b5Y+g;\u001d6[",
         "HBYE\u0017\u001eVJC\nv\tHFLPJ",
         "\u000bLlm\u0017\u001f\u000bL{1\u001b\u0010\u0011\u0007{/\u001b\u0005\u0016v.pN",
         "*\"\u001a:(\\!-\u000buEX!1?>wE%-\u000f>",
         "\fpR!uV\u0002y\u0015)rMOxXhZQ$b0*Ut\fv\u0019~q\f\t#.<Jv\u0017-M\u0005}u\t^\u001e&Xv\u0000lN|%{\u0004\"-\u000eKz\u000e'\btJM\u000fF\u001f\u001aQR\u0014F6\u0001oa\u000fC\u00178lw0{$\u0001dAQP.=/{Yo\u0017\nI\b$BH4V\tRl\u000b;k",
         "D0Y\u000e)KJ9\u001e\u0006.P\u00078SGy\u001cz\u0000\u001461\u0011c\u0004\u0002$\nO\u001a8\u0003W\"Ko\u001c\u0006\u0014\u0010Tz4F!\u0012NJ\u001e\u001f\u0010\u0016^b\u0011 -6Uk\u0001A\u0001,aa6\u00124\u0005bM\u0012C\",Q]?\u001f\u00110@E\u0004=1\u0005MY;\r\fxc\u001d\u0006%6\u0012\u0013a&O6\u0019g\u001e>\u0000\u0010\f",
         "?.\u0014/\u000f\u0012i4\u000b\u0014\u0011\u000b10\bS\u0001blw\u0006l\u0012\\1(\\(o\b6<^t\u001f^,#e",
         "\u000bJ\u0016BA=\u0001F\nJ,aN\nVof^'T:eMx\fB\u0010_c<<@\u0005yI}\u001aoVZ`z#{\u001b\u0019mx]\u0018\u0014aEn\u0004I\u0012}LX9z7\u0018\u0013yZV$jBA)f\u0016_\u0011H'vT~Se[e(AG5RH;~BH i\u0013\u001aQy\bA#Wn{\u0001h'&\u0015>\u0001^\u0017\u0018Ha[\u001ajORi\u0002@\u000eXWz\u001d&",
         "G\u0013qF,!\u001e\u001c{[I \fZ\nE3\u0006_\u0007pK\u001b8\u001f81J\u0016 iO?\u001f\u0004\u000e\u0019\u0007.m/$|1\u0006d\u0013$d\u000bx\u001f\u0006yi)\u0001x9\u001d\u001b&)w*=\u001f\f\u0000C\u0014:c+:L;\u0000~0\u0005n,\u001dz+\u0011D\u000e$x3{H4\u0017}M<\u0019\r5m\t-v)=^L0'p\u007fC\u000e=\u0019- \u0019J@\u0018;7BF|\u001cy\"Zv",
         "aNLcEId\u0012\r9=\u001dbN=3@\u000b|PO ^Km\"P#B\u0006|PC=\u0002\u0017\u000e",
         "H\rJs9IG\u001a\u0006eZTO\u001a\u0006\u00031\u000e\u001e\u001b\u0019o&SS\u0013z",
         "m{oe\\\u0010z~|z:\u0013j\u0005i9\u0006\u0005gi~dK\r\u0004n>9K\u0017hyctCto9>tY\u0018xds|:\u001f89sfV\bet{\u0005QH8taiF\u0015u|\u0002n\u0006Hufny[\u0005}\u0005i9\u0006\u0005gi~dK\r\u0004n>9K\u0017hyctCtm{oe\\\u0010z~|z:",
         "])hG\u00027\u00044m\u0012c,\u0017wi2>\u000b\u000b\u0012W7?\u0014I`HG1)y?K3\u0001)\\ge5[\f\u007f\u001ddK_){\u00199*\f1g*021\u000f\u00015eN1sa K7](\u000baX%/\fY't\u001a\u0003\u0016i\u0007o\u000f? {`{\f\tu]>M*\u001euF\u001aI7\u0000#t:`wZsX#tI\u0007,\u0002g\t\u0014\u000e5F57\u001e\u00058I[",
         "ir9wY'>{+\"5&5l5yY\u0014g!k%5s=k:l[.6jd\u001e",
         "_n\u0017FH3Wt\u0015E64\u000bu\u0010_Z\u0006Z2L\u0007\u000eQ\\6IZQi\bv\u0013E6j\u000ff\fYJ![n\u00128",
         "i1N)sFz/\u000e8\u0001Q(`m\u001bP_VqW\u0007gUd/X;`IJ\u001dh>MNX\"\r6|\u000eH\u0007h'MR|%I$H\u007fk\tH``Hy\u001e\t&8Ko\u001e\u0000\u0004dqO\u001dscZH;1P\u0004kYC\u0017@\u0002Qm^)w0bf\u007f\tV\u0002}oj2Jd>rN-t[a\u0005u.RbgJd/16|Kv>C%b\u000bgL",
         "\\\u0001qf\u00027W\u000eyag6\u0011@G=!5~3!\u0006?>a6\u007f\u001c\u00040@3^c<\u0003v+m\u0014\f8\\\u0007u8-6\u007f\u0014$!):B\nR\u001b_\"M\u000bv+_9O3g>\f-{/%+\"\u001f\u0006U]\u001d\u0016.\f=La\u001c\u001f_ L$>\u000e`=c \u0018\u001c\u0005U#a-\u0017Q=fZ^i^\u0014ad\u00036\u0004P\u001cc\u00004C\u0012~k\u001a6@l",
         "\u0002=V\u00139d\u0007iQ\u0010H_{t<3)fPoP8u4AL2&wTfk\t\u0019-5\u0002L\n\u001095fLW\u0002\u0001VNR=_7TvA\u0004\t5i}2\u0007^\u0006`qk\"\u0018\u0004wfc0>\u0010v`\\\\(\fh\u007f3\u000f\u0018:c\u0003O\n?\u0018KQ5<9\bfuK\u001d[\b}_@-bu|Ys\u0016\t)0\u0005lm[rnGqS\u0006-4\u0003\f",
         "\u001ez\t\u0005\"b\t\u007f\u001a\u001aDm\u0013i\r\u001fDh\u001ay\u0001\u00184c\u0011=\u0004e",
         "\u001b~9D,#Baf^E=La`m\"1H\u001a9\u001c&%X$dC|a%",
         "R* \u001dHIE/3\u0002.DW8\u0004\u0019J-X/\"\u0004PRQ:3\u0007.\u001d^/\"\u000f@@U.|}",
         "5fAh\u0016N?}P8\u007fO<zA7\u0005X\u0017dZ\u0010\u0002Q5\u0003WjCD2o@7\u000eLQh\u0000j\u000eV=\u007f]'\u00065",
         "U,vK|%\u001ex~U\u001d<\u00039yPq\u000eSy'\t&YW\u007fzO`g\n  \u000b\u001db\u0007*eVa)S\"{7",
         "T(Z\u00029\u0013S.N\u001a\u0002K\u0010R_?\u0002\u0015\u0019fTI>\u0011[sLy2O\u0010{D\u0017oD\u0011%6",
         "'6\u000f1%\u0005p?\u001ddI\u0004{(\u0003?%6)eZiIX,7\u001b%w\u0005sm_X",
         "d\u0016\r\u0007}\u0001w\u0001\u0015\u0002CNo\u000f\u0011\u0004\u0004^\u0006\b\u0001\u0015>^8\u0002\n\u001810d\u0016\r\u0007}\u0001w\u0001\u0015\u0002C",
         ";5N\"k_,0]=\rZ.&Y+q\\(KI%=K10F2q]R",
         "\u000fBMU*0\u001a\u0002\r@A0\u0007DU@-\u0002W\u0002\n\u0016yUP\u0007\fE&m\u0004GVZA",
         "XE1M5\u0003K[q\\G\u001eXD\u0010V#\fX8%\u0003{\u0000VT2^6\b5",
         "s\bG\u001fM2x\u0007O\u0018(3>IO`q7j*tIn\u0007#\u0001\u0017fv7~,Noy<q\u001cGq\u0019<*\u001fmQbgK\u0005cCM\u0017t,egZ+.XP\u0013K\u0012|\"HMJ$p9D_a\rC\u0019d^\u00190|\u0004H\u001a\u0013\u0015VYdmr=K\u001aK\u001eh7ITR}D\u0006s^[#\u00194~\fFGN=lY*\u001a\u00125j\u0018\u0014GMo.e\u0013DO(l\u0007\u001b^M+\u0012",
         "LC$D*'[F7[L8BG5$ 8Y^&Yr>AEIJ!>@@9A*zE=",
         "I\u000b\\B:lS\u001f\u000e\u001eKkK\u0011K\u001f\f{\"ES\t$gL\u0018X\bz\u0015I\u000b\\B:lS\u001f\u000e\u001eK",
         "q[1sv\u0002bEqb\u0004\u00150\n4_v\u0014%V\u0012L{\u001f @ukBN$[\u001ePz\t A\u00079?@dd\u0001x@\u000eP\u001eq^{9QB7@N2-\\1le l@\rce\t,\u007f\u0012:a\u000b#K\feALsy-ff*pI0m=\u0013Ek\u0016[:JP\u001e\u001f0{7}x2\u0001i\rcT<sz\u0013#EN",
         "LW\u0004-g\u0005\u0018\u0017^2\u0000G\u001b\u0010Y&kPv\u000eVs?@\u000e\u0003\f `=\u0010\u0003\u0001p}E\u001dYR/\u0000\u0007IQ_(8S\t\u000b@O",
         "\fbB[\b^\u0016v\u0010\u0007yM\u0000{L\u0006\u0010A9uL\u0016\u0014'WyS\u0004\u000bI\nrRZy",
         "/IZ/\u0007\u000e'SX,y\u0003{Rf-\u0003\rpA=kFUtI\u0005?\u0006\u000fk.",
         "R]]CYUC\u000b\u0014\u0001'K_KM\u001fKy\f\u000f\u0011G'\u001fP[D\u0014CHYI\u0011x",
         "wS=\u0014:O%U%\u000fUY|M9\u001e/S}GA\u001a8@pO>\u001a7Y}(-\f)QtU\u007f\n1J\u001b",
         "P\u000f*4d0\t\u0012/a\u0005+\u001aQ\u00065Y\u0013}$2:]\u0014s \u0011be\u000f\\2\u0004A|(z?r>Ku\u000f85JF?p;-\u007feqr;\u0010]G6p\u00031;C!w%\u0015B9#fF+\\D\u001e{&2ae6K\u001b\u001bgi\u0012R#.Co\u0012r27?H\u0010R1(n{\u001cG/\u0000\u0004<tU\u00056:a+\u000fAK=?-N\u0000u``w\n}",
         "\u001b\u001d\t!\u0016d\u001c\u001b\u001d9-#ME\u00187j3$\u001e\u0017(Om\u0018\u001aU=W]\u001b\u001d\t!\u0016d\u001c\u001b\u001d9-",
         "\u0016|jep^\u0019k&s\u0013E\u0015`\u001cxcY|+?n|W\u0012v4o\"%",
         "._\u0011>\u001e}pE\u001dh$r9\u0011!1U^lDAIyY%s,\u007foj+r,h{X,{@ettq\\CTjQy~&t\u001flJy;@\u0019+lw\u0017m\u001f{L\f\u0018wKvSX\u0006vD.Oe\u001dits[]\u000e`^lxa\u0019`E{Sm\u0017V\u007fw~\u0001\fJ}LnM \u000f\u001d-vE\u00031@r,\u0001~6\u001etm@@kA.)=",
         "-\u001a$\n>qyZ~\u0015Y'p_x\u0001%5zI\u001dT$t&DfX`)'%'W`+p\u001ds\u0017:4\u0017",
         "%d/|3I!4#uLBkq,m0J&\u001d\u0003_\u0007j\u0015e\u0016m\u0014\u001cx0\u001du\u0015M\u007f!%U|Z5a2M\u0001Bv9\u001ek\u001dC\u0018\u0006c,3W$\u001b1/\u001eBz\u0011\u000fH3l\u007f\u001c\u001f^,Z\u001a1=,3[#\ra{\bU60\u0004|(l-9\u0003]\u0011e\u0005'/_6@5\u00023\u0012u\u001d$% ,(B~a]++@9#?#1B:]",
         "<^%kUq;X1sn,d\u0004&Z\u000f4x>.\\\t5i\u0006$\u0010S9e\u001d2{\u000fu9\u0002I/\u001c:aRu+^/yb",
         "0\u0005f`\u0019Ag\ft5u@l\u001bjn\u0019r>V17u\u001c;\u0004rtKAd^6\t",
         "f\"Q\\Q<2b\u000bC6z5y\u0015Sqj\\$R]Nyby\r\u0007\n\u0004f\"Q\\Q<2b\u000bC6",
         "dty@\u0014]/ q^uD2av[\u0019vf%&\u0001O!fzqB\u000bCn`sAu\u001a6rj]\tQbzt<"
      };
      w = var6;
      String[] var7 = new String[78];
      var7[1] = "java/lang/Integer";
      var7[8] = "java/lang/Long";
      var7[11] = "java/lang/Double";
      var7[12] = "java/lang/Boolean";
      var7[22] = "java/lang/Void";
      var7[29] = "java/lang/Float";
      x = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Metrics";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "infohud";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "info";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Speed";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "BPS";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "TPS";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Ping";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "FPS";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "ServerBrand";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "Durability";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "Shulkers";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "Chest";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "Double";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "Shulkers %s%d";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "Chests %s%d";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "Durability ";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "ServerBrand %s%s";
   }

   // $VF: synthetic method
   private static String recoveredText$17() {
      return "FPS %s%d";
   }

   // $VF: synthetic method
   private static String recoveredText$18() {
      return "Ping %s%dms";
   }

   // $VF: synthetic method
   private static String recoveredText$19() {
      return "TPS %s%.2f";
   }

   // $VF: synthetic method
   private static String recoveredText$20() {
      return "b/s";
   }

   // $VF: synthetic method
   private static String recoveredText$21() {
      return "km/h";
   }

   // $VF: synthetic method
   private static String recoveredText$22() {
      return "Speed %s%.2f\u0001";
   }
}
