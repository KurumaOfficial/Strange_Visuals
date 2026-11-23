package me.mioclient;

import com.google.common.base.Predicates;
import java.util.ArrayList;
import java.util.Optional;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;

public class MioType0678 extends MioType0051 implements MioContract1416 {
   private final MioType0042 m$$rp0WjilM91Te4UJS1Ef5zG4BqNwvj3PPIGNXwYicMuApwYIdWfzkpWJE3nlhehht9TqkroHk3oA2pFQ2xLhwym6wS1bEMG6ux = new MioType0535(
      "MaxPrice", 32, 1, 64
   );
   private final MioType0042 m$$mIcsUcacvThiEP4BW3C7BxPgwkdea68rlQiHGS8WPELrVNuP97ecSwWHpXlxSpWasQpVh1cNrrJPjtJ05LjdFZexF1LKGgdYH;
   private final MioType0847 m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH;
   private final MioType0284 m$$4EbmeCtGVp6naPgxrvzgLYEr5NnvaLADTSFZiD1BH6DBGFXCK5vECgyQe6tzGHl5wBvZDgpvF2V0I4JhcKAazXYD5dRVYeItT;
   private final String m$$imlGH3PVdfisKkpVWjCfuuV57soz3cxgF3vphJY2KdTdsNRBKpUzpqm9jwXXd1pdUGXZ32GRy4FGbNzua50VPC5UaoTEVkti3;
   private static int protectionSeed = -908839131;

   public MioType0678(MioType0284 var1, MioType1625 var2, String var3) {
      super("Trade Editor");
      this.m$$4EbmeCtGVp6naPgxrvzgLYEr5NnvaLADTSFZiD1BH6DBGFXCK5vECgyQe6tzGHl5wBvZDgpvF2V0I4JhcKAazXYD5dRVYeItT = var1;
      this.m$$imlGH3PVdfisKkpVWjCfuuV57soz3cxgF3vphJY2KdTdsNRBKpUzpqm9jwXXd1pdUGXZ32GRy4FGbNzua50VPC5UaoTEVkti3 = var2.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g();
      this.m$$rp0WjilM91Te4UJS1Ef5zG4BqNwvj3PPIGNXwYicMuApwYIdWfzkpWJE3nlhehht9TqkroHk3oA2pFQ2xLhwym6wS1bEMG6ux
         .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var2.d());
      this.m$$mIcsUcacvThiEP4BW3C7BxPgwkdea68rlQiHGS8WPELrVNuP97ecSwWHpXlxSpWasQpVh1cNrrJPjtJ05LjdFZexF1LKGgdYH = new MioType1316(
         "ClearEnchants", true, ((java.util.function.Predicate<java.lang.Boolean>) (var1x -> this.m$$jTld93FSIZxE1Mf8aCFMpUxZ6Coio1bo64MS1VD4GvsXIK8DWbRdfpKGZWdZ1YvidD8N3VWQkOqECiGaEYFCbGRmHmtXfYW1s(552515400)))
      );
      this.m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH = new MioType0847(this, var2);
      this.m$$YybeJiXPZ67sE6CDj5juEocU09gpWzIZQoqbJJAVJ0Z3G00TnAYAE84ToynLbQxbnKFzhpJ2UggUH4r5rqcw5KCXuhqFB9Vmc
         .add(this.m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH);
      this.m$$YybeJiXPZ67sE6CDj5juEocU09gpWzIZQoqbJJAVJ0Z3G00TnAYAE84ToynLbQxbnKFzhpJ2UggUH4r5rqcw5KCXuhqFB9Vmc
         .add(
            new MioType1214(
               this,
               MioContract0389.m$$2Mfb2rtyOhaXwfDOlDWhkaOCCwOxou471lYl46lAbbOuyPtOPZ64zTmuIxSrKR8ka854F6Ltz6gHZHdCa6hqTknbUBig6pVMR,
               this.m$$rp0WjilM91Te4UJS1Ef5zG4BqNwvj3PPIGNXwYicMuApwYIdWfzkpWJE3nlhehht9TqkroHk3oA2pFQ2xLhwym6wS1bEMG6ux
            )
         );
      this.m$$YybeJiXPZ67sE6CDj5juEocU09gpWzIZQoqbJJAVJ0Z3G00TnAYAE84ToynLbQxbnKFzhpJ2UggUH4r5rqcw5KCXuhqFB9Vmc
         .add(
            new MioType1426(
               this,
               MioContract0389.m$$2Mfb2rtyOhaXwfDOlDWhkaOCCwOxou471lYl46lAbbOuyPtOPZ64zTmuIxSrKR8ka854F6Ltz6gHZHdCa6hqTknbUBig6pVMR,
               this.m$$mIcsUcacvThiEP4BW3C7BxPgwkdea68rlQiHGS8WPELrVNuP97ecSwWHpXlxSpWasQpVh1cNrrJPjtJ05LjdFZexF1LKGgdYH
            )
         );
      this.m$$YybeJiXPZ67sE6CDj5juEocU09gpWzIZQoqbJJAVJ0Z3G00TnAYAE84ToynLbQxbnKFzhpJ2UggUH4r5rqcw5KCXuhqFB9Vmc
         .add(new MioType0641(this, var3, this::m$$Rebahn5fckXPnlAsrt39Sg5IZe3YbHINyiFIv1dCOMEUELAgByz03HDYgIksDRnnFKAI2qvhEgRkoZDz1gj9Fsgnq8HXW1vwd));
      this.m$$mIcsUcacvThiEP4BW3C7BxPgwkdea68rlQiHGS8WPELrVNuP97ecSwWHpXlxSpWasQpVh1cNrrJPjtJ05LjdFZexF1LKGgdYH
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            this::m$$UDlWVaFkyi2OYyxf3vtykUZt5i34Qgo3h0reLG73TwKdm9Vg5q7kf5Kaq7aUUlfhILvP9wONW28W5Os1zchozU5GccOAwpxje
         );
      this.m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(
         (
               m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth()
                  - this.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
            )
            / 2,
         994767074
      );
      this.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(64, -391023049);
      this.m$$kq3vx9T5Cge1WtcAHr7LfQs28dEcyL1ofbzFQSF7XjgtGjIeh2On84bOTeemO8nSY7uAmLCfLWje2FonH8zCgr8PvAOzlVjR2(-1922099743);
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(double var1, double var3, double var5) {
      super.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var1, var3, var5);
      this.m$$4EbmeCtGVp6naPgxrvzgLYEr5NnvaLADTSFZiD1BH6DBGFXCK5vECgyQe6tzGHl5wBvZDgpvF2V0I4JhcKAazXYD5dRVYeItT
         .m$$tEyo79SPWJCyXZIbgiQFH12CAl7GfO61wimjPZIOCcaJJ4m2YV3z6jmTQ3A5VFMDAW70xptRlBsa8xrtNrKwypZwujobhFs3S(1119335864);
   }

   private void m$$Rebahn5fckXPnlAsrt39Sg5IZe3YbHINyiFIv1dCOMEUELAgByz03HDYgIksDRnnFKAI2qvhEgRkoZDz1gj9Fsgnq8HXW1vwd() {
      ArrayList var1 = new ArrayList();
      int var2 = (Integer)this.m$$rp0WjilM91Te4UJS1Ef5zG4BqNwvj3PPIGNXwYicMuApwYIdWfzkpWJE3nlhehht9TqkroHk3oA2pFQ2xLhwym6wS1bEMG6ux.getValue();
      this.m$$zzPpiJyUmT4CJcnwx4RJEj6irL86C1QLu65ZQFjfUFaehYdWS0C6dsY2g9ahfOzwvLVyMwTiABNOZDu5Yy5hPMpVWAciStnSZ(2022435957)
         .ifPresent(
            ((java.util.function.Consumer<net.minecraft.item.ItemStack>) (var1x -> MioType1060.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var1x, 1165937518)
               .forEach((java.util.function.BiConsumer<net.minecraft.registry.RegistryKey, Integer>) ((var1xx, var2x) -> var1.add(new MioType1021(var1xx.getValue().getPath(), var2x))))))
         );
      MioType1625 var3 = new MioType1625(
         this.m$$imlGH3PVdfisKkpVWjCfuuV57soz3cxgF3vphJY2KdTdsNRBKpUzpqm9jwXXd1pdUGXZ32GRy4FGbNzua50VPC5UaoTEVkti3,
         this.m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH
            .m$$OSViEXUrTcT5g2gSM1loPPDsCaR4yhuglOhakE2nahaWjnHpEooxZVHMszQAkYXDNiNUJizCYwW6RqZnGyWQZslKDHW40Itsf(-860197988)
            .getItem(),
         this.m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH
            .m$$E0z2RICahQfXa4OPxFH9mcaTKdc8tleUpiufPsU38btSefC4WkLH2ciOSdcaM9pwpOjyglDyx6l03HKZcMNpbPbtzBP2uZyzN(-1642506456)
            .getItem(),
         var2,
         var1
      );
      MioClient.m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG
         .m$$Qn5vdy8a2h7YVHyEyzlGwRzIKJqYSv3ag9UDfGEgb20AGjdqNxpDrSZQqO0BFePtvTuYFfwYZrF2x6CdbMdCS3KzCq9xUz1VW(
            this.m$$imlGH3PVdfisKkpVWjCfuuV57soz3cxgF3vphJY2KdTdsNRBKpUzpqm9jwXXd1pdUGXZ32GRy4FGbNzua50VPC5UaoTEVkti3, 2017430487
         );
      MioClient.m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
      ((MioType0380)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen)
         .m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR();
   }

   private boolean m$$jTld93FSIZxE1Mf8aCFMpUxZ6Coio1bo64MS1VD4GvsXIK8DWbRdfpKGZWdZ1YvidD8N3VWQkOqECiGaEYFCbGRmHmtXfYW1s(int var1) {
      return m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(
            this.m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH
               .m$$OSViEXUrTcT5g2gSM1loPPDsCaR4yhuglOhakE2nahaWjnHpEooxZVHMszQAkYXDNiNUJizCYwW6RqZnGyWQZslKDHW40Itsf(
                  (-1490850960 ^ var1 >>> 4) - -659610776 ^ protectionSeed & var1
               ),
            (1784672290 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1)
         )
         || m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(
            this.m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH
               .m$$E0z2RICahQfXa4OPxFH9mcaTKdc8tleUpiufPsU38btSefC4WkLH2ciOSdcaM9pwpOjyglDyx6l03HKZcMNpbPbtzBP2uZyzN(
                  ((1998837878 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
                     - ((protectionSeed ^ var1) & 0xFF)
               ),
            (
                  (((-1300054792 ^ protectionSeed + var1) >>> 7 | (-1300054792 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                     | (((-1300054792 ^ protectionSeed + var1) >>> 7 | (-1300054792 ^ protectionSeed + var1) << 25) ^ var1) << 29
               )
               ^ protectionSeed
         );
   }

   private void m$$UDlWVaFkyi2OYyxf3vtykUZt5i34Qgo3h0reLG73TwKdm9Vg5q7kf5Kaq7aUUlfhILvP9wONW28W5Os1zchozU5GccOAwpxje() {
      if (!(Boolean)this.m$$mIcsUcacvThiEP4BW3C7BxPgwkdea68rlQiHGS8WPELrVNuP97ecSwWHpXlxSpWasQpVh1cNrrJPjtJ05LjdFZexF1LKGgdYH.getValue()) {
         EnchantmentHelper.apply(
            this.m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH
               .m$$OSViEXUrTcT5g2gSM1loPPDsCaR4yhuglOhakE2nahaWjnHpEooxZVHMszQAkYXDNiNUJizCYwW6RqZnGyWQZslKDHW40Itsf(-860197988),
            var0 -> var0.remove(Predicates.alwaysTrue())
         );
         EnchantmentHelper.apply(
            this.m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH
               .m$$E0z2RICahQfXa4OPxFH9mcaTKdc8tleUpiufPsU38btSefC4WkLH2ciOSdcaM9pwpOjyglDyx6l03HKZcMNpbPbtzBP2uZyzN(-1642506456),
            var0 -> var0.remove(Predicates.alwaysTrue())
         );
         this.m$$mIcsUcacvThiEP4BW3C7BxPgwkdea68rlQiHGS8WPELrVNuP97ecSwWHpXlxSpWasQpVh1cNrrJPjtJ05LjdFZexF1LKGgdYH
            .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(true);
      }
   }

   private Optional m$$zzPpiJyUmT4CJcnwx4RJEj6irL86C1QLu65ZQFjfUFaehYdWS0C6dsY2g9ahfOzwvLVyMwTiABNOZDu5Yy5hPMpVWAciStnSZ(int var1) {
      if (m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(
         this.m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH
            .m$$OSViEXUrTcT5g2gSM1loPPDsCaR4yhuglOhakE2nahaWjnHpEooxZVHMszQAkYXDNiNUJizCYwW6RqZnGyWQZslKDHW40Itsf(
               (-1371188196 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1)
            ),
         (169856472 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1)
      )) {
         return Optional.of(
            this.m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH
               .m$$OSViEXUrTcT5g2gSM1loPPDsCaR4yhuglOhakE2nahaWjnHpEooxZVHMszQAkYXDNiNUJizCYwW6RqZnGyWQZslKDHW40Itsf(
                  (329428811 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1)
               )
         );
      } else {
         return m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(
               this.m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH
                  .m$$E0z2RICahQfXa4OPxFH9mcaTKdc8tleUpiufPsU38btSefC4WkLH2ciOSdcaM9pwpOjyglDyx6l03HKZcMNpbPbtzBP2uZyzN(
                     (-1463801678 ^ var1 >>> 4) - -659610776 ^ protectionSeed & var1
                  ),
               Integer.reverseBytes(
                     ((-1153525667 + (protectionSeed - var1) >>> 6 | -1153525667 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1
                  )
                  ^ protectionSeed
            )
            ? Optional.of(
               this.m$$hFLiEahFZZZR7bKjHF1ikbU4C5pDN9XNRVgg5TpWVmydGOHUxSgYnXYjPbipst09BK9IWk4WOO682sbWp6XWLSrH5uFIx9lVH
                  .m$$E0z2RICahQfXa4OPxFH9mcaTKdc8tleUpiufPsU38btSefC4WkLH2ciOSdcaM9pwpOjyglDyx6l03HKZcMNpbPbtzBP2uZyzN((int)(-1637753660L ^ var1 >>> 8))
            )
            : Optional.empty();
      }
   }

   private static boolean m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(ItemStack var0, int var1) {
      return var0.hasEnchantments() || var0.contains(DataComponentTypes.STORED_ENCHANTMENTS);
   }

   public MioType0284 m$$BS77NSa3evRtw67tDBBvKOvIfUDf6hQwXK3BHef2FYHGEl4EY1yRsd9toO3FCkdLwQIEhdAefWornZB6HxJLmsctA83JHZYzx(int var1) {
      return this.m$$4EbmeCtGVp6naPgxrvzgLYEr5NnvaLADTSFZiD1BH6DBGFXCK5vECgyQe6tzGHl5wBvZDgpvF2V0I4JhcKAazXYD5dRVYeItT;
   }
}
