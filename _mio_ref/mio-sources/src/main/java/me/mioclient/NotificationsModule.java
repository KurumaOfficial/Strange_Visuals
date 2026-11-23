package me.mioclient;

import java.awt.Color;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.network.message.ChatVisibility;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;
import org.apache.commons.io.FileUtils;

public class NotificationsModule extends Module {
   private static IRCModule m$$uLhRhjo9wrBM0YGebqFvTX8pRqFPYq6g7Qw7j4dpvNwnlGsHGbUYlk0mUENhKIuwjidvyJUzfON14g1XeYLIqwIJ3R1tqTzqn;
   public MioType0042 m$$aAjyWGyIy6eOQAhlmQZvozzFi2wAPsDpVKWiR5vXYfqE1FqkOpDYv1eq5ZuLtsJyJgd5yfn3y1XmwFB303bYkXwSZ4xUBodPs;
   public MioType0042 m$$SOYuqvx9OlJa05sRleOpdv0dy8S0Xxw2kujgwUVhTbdnp41rbWxPCPaeXcQdcZnKvPAlHiwfLbWoklP5BWAXZPq0qPjFhfuhH;
   private MioType0042 m$$pOReRXBMvvFiSC7MdzMqpX2gelvnIY02vgeORMVe6it2I2rn8TlByhT1cljr6ibScngGqflU7osYfelVflChGWqstr6eIXscQ;
   private MioType0042 m$$Oqh2GlLfKjUKO2DtMwuNnrLGKTFTO7mLQ1qf0rCFiMh481B4AWkPvBibR6ne9A9oweGasiD5ZElYPsQWmXX8inL7vmPe66oYU;
   private MioType0042 m$$qvGgKRSijKgm44wBGt4Ufpw0gdHHn7ascjK0PdsPIbydr7eBmDQmgl4iy7mdf62kVbEeNod1qZg3XgNTdqy9Z0UJJO5QzCizS;
   private MioType0042 m$$xp1ZuY42L3OubNPa93prDElRPxUlpZYJPntyhlywsrNqclVntxPKeTOzlBNDdZDsKZ3fLsk34skGRsutOXqqgP227ro6Oeb7z;
   private MioType0042 m$$wngRDRn5GP5UUra14KDj1ezcFSLtz14DTZKPgDMrS5rIoGz8f0Ke4YhcCuseVVnRIleVHRwjYi7LMP2ac5RkIb4x04eQxmcbv;
   private MioType0042 m$$waF9qt7NPY2XwCkrR00b5JoG7yu637GMggxLjqPii4wTvenI2QrGEzZvuqdhyXuA2iWngp10sVDQWvAoD1KH4fkmu0zEfM6a8;
   private MioType0042 m$$eAXZUpva5WvRWGBIx3mUObfYnb4X5Uk8riuzKI00BesALbRKfXOKOswic1Ql0JOHdz8rNsbdjf5ZXgg7TQwJEEk72DTs0xvcj;
   private MioType0042 m$$eDsDyGlqbiOrpJR6pn8oqhmOnUKN2xDkdaKxX7jwX8IJsyLCgMolrpK51SVxxaLhdyiWlHLR01YsCuSRgrdwlzYwe6iaC5vxD;
   private MioType0042 m$$wkhHDACsYW8zB54fN8yosPqWJQMl9hOW0yltfseLiIbplTaOlbJqzYOZ7TPKP4NmvLtmwjdy1qpn3YTUhnKrNgtnSdLarWBrz;
   private MioType0042 m$$2zsHWVG2pAlc68PPNJFlUipcbFPeqsfgKiKXhLbbQpG5OCMDPasBmEKkZ9M9pBVFA4gBRM0EebkXAqefCWt8KrU6mPz3VX0Ae;
   private MioType0042 m$$89HPuUHnQdVfYcTcWpPHxsuYDFi2aGeMIZhdAeY9mFxUZjNBVIK7ZGIFw6dMGZnWf0eYavfI8JgaiQ2XBfpO3s1ehD2Oc5wBY;
   private MioType0042 m$$6iRAgSNb0gGQzWlyMXsui7xFhXl3g3D2L51Ewk0sJQEdmqLKydv8LZPhCZLSiYwdjqw8kXybDSkDrDKPxX2ZOQLQ9e1YiADRm;
   private MioType0042 m$$TWwMOIZjWqjkkEGFjyXOAlk3bp9vbyKxwgzZjEKBQWFGGG1z91PE94Z1qb8xDrTvfio0KOIh5AAWvmAi4itBPLV7ZlUy0wIGO;
   private int m$$1G6MoK2Y6VtkXySy7atxPv7XPsdHXCQrLaOlXwo2BJCNjtd3jLZaHRVLguomx81IYuiYU45ja2LOdGNFcZSzEMHKe2DzoO1rF;
   private final List m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg;
   private final Random m$$qaCcVAtiN8N9h3MyMRdC2tdIJpOw2M3yuLb3WTG1tMQ3pLUEhQO07xQHZ7gpEa8krxtwbVr6ZW84RxFLH6AeR0uVQOzfc35da;
   private static int protectionSeed = 706868832;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public NotificationsModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.CLIENT);
      NotificationsModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$1G6MoK2Y6VtkXySy7atxPv7XPsdHXCQrLaOlXwo2BJCNjtd3jLZaHRVLguomx81IYuiYU45ja2LOdGNFcZSzEMHKe2DzoO1rF = 0;
      this.m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg = new ArrayList();
      this.m$$qaCcVAtiN8N9h3MyMRdC2tdIJpOw2M3yuLb3WTG1tMQ3pLUEhQO07xQHZ7gpEa8krxtwbVr6ZW84RxFLH6AeR0uVQOzfc35da = new Random();
      int var4 = 11325847;
      boolean var3 = false;
      NotificationsModule var2 = this;
      var2.setDrawn(var3, var4);
      MioType0042 var10000 = this.m$$eDsDyGlqbiOrpJR6pn8oqhmOnUKN2xDkdaKxX7jwX8IJsyLCgMolrpK51SVxxaLhdyiWlHLR01YsCuSRgrdwlzYwe6iaC5vxD;
      Runnable var6 = () -> {
         MioType0042 var1x = this.m$$eDsDyGlqbiOrpJR6pn8oqhmOnUKN2xDkdaKxX7jwX8IJsyLCgMolrpK51SVxxaLhdyiWlHLR01YsCuSRgrdwlzYwe6iaC5vxD;
         Boolean var2x = (Boolean)var1x.getValue();
         if (var2x) {
            NotificationsModule var3x = this;
            var3x.m$$lKDwMpBgJBave1fR5wNmW4L43rKYzXv2cEzCmhKZV5iNJIpJDQxbSxAaUrUvRREVISWqXiNqLGbfW1UTSEWMJd6TTisXc3ZFQ();
         }
      };
      MioType0042 var5 = var10000;
      var5.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6);
      var10000 = this.m$$TWwMOIZjWqjkkEGFjyXOAlk3bp9vbyKxwgzZjEKBQWFGGG1z91PE94Z1qb8xDrTvfio0KOIh5AAWvmAi4itBPLV7ZlUy0wIGO;
      Runnable var8 = () -> {
         MioType0042 var1x = this.m$$TWwMOIZjWqjkkEGFjyXOAlk3bp9vbyKxwgzZjEKBQWFGGG1z91PE94Z1qb8xDrTvfio0KOIh5AAWvmAi4itBPLV7ZlUy0wIGO;
         Boolean var2x = (Boolean)var1x.getValue();
         if (var2x) {
            MioType0042 var10000x = this.m$$TWwMOIZjWqjkkEGFjyXOAlk3bp9vbyKxwgzZjEKBQWFGGG1z91PE94Z1qb8xDrTvfio0KOIh5AAWvmAi4itBPLV7ZlUy0wIGO;
            boolean var3x = false;
            Boolean var5x = var3x;
            MioType0042 var4x = var10000x;
            var4x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5x);
            NotificationsModule var6x = this;
            var6x.m$$lKDwMpBgJBave1fR5wNmW4L43rKYzXv2cEzCmhKZV5iNJIpJDQxbSxAaUrUvRREVISWqXiNqLGbfW1UTSEWMJd6TTisXc3ZFQ();
         }
      };
      MioType0042 var7 = var10000;
      var7.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var8);
      var10000 = this.m$$6iRAgSNb0gGQzWlyMXsui7xFhXl3g3D2L51Ewk0sJQEdmqLKydv8LZPhCZLSiYwdjqw8kXybDSkDrDKPxX2ZOQLQ9e1YiADRm;
      Runnable var10 = () -> this.m$$1G6MoK2Y6VtkXySy7atxPv7XPsdHXCQrLaOlXwo2BJCNjtd3jLZaHRVLguomx81IYuiYU45ja2LOdGNFcZSzEMHKe2DzoO1rF = 0;
      MioType0042 var9 = var10000;
      var9.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var10);
      var10000 = this.m$$wkhHDACsYW8zB54fN8yosPqWJQMl9hOW0yltfseLiIbplTaOlbJqzYOZ7TPKP4NmvLtmwjdy1qpn3YTUhnKrNgtnSdLarWBrz;
      Runnable var12 = this::m$$lKDwMpBgJBave1fR5wNmW4L43rKYzXv2cEzCmhKZV5iNJIpJDQxbSxAaUrUvRREVISWqXiNqLGbfW1UTSEWMJd6TTisXc3ZFQ;
      MioType0042 var11 = var10000;
      var11.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var12);
   }

   @Override
   public void onEnable() {
      NotificationsModule var1 = this;
      var1.m$$lKDwMpBgJBave1fR5wNmW4L43rKYzXv2cEzCmhKZV5iNJIpJDQxbSxAaUrUvRREVISWqXiNqLGbfW1UTSEWMJd6TTisXc3ZFQ();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1092 var1) {
      MioType1092 var6 = var1;
      boolean var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
         == var6.m$$aXBfwLUjWAUB5wI5tXCXZTjcFWTz77TfNUn5aNgWSlg7mbeEu4b55KYYmntrpHUJHkwJi5TidrLNa3XXOBMLvtZjk1DAzCWDR();
      MioType0042 var7 = this.m$$xp1ZuY42L3OubNPa93prDElRPxUlpZYJPntyhlywsrNqclVntxPKeTOzlBNDdZDsKZ3fLsk34skGRsutOXqqgP227ro6Oeb7z;
      Boolean var8 = (Boolean)var7.getValue();
      if (var8) {
         if (var2) {
            MioType0042 var9 = this.m$$wngRDRn5GP5UUra14KDj1ezcFSLtz14DTZKPgDMrS5rIoGz8f0Ke4YhcCuseVVnRIleVHRwjYi7LMP2ac5RkIb4x04eQxmcbv;
            Boolean var10 = (Boolean)var9.getValue();
            if (!var10) {
               return;
            }
         }

         String var10000;
         if (var2) {
            var10000 = recoveredText$2();
         } else {
            MioType1092 var11 = var1;
            var10000 = var11.getName();
         }

         String var3 = var10000;
         MioType1092 var12 = var1;
         int var4 = var12.m$$2PT8uVjm5WWcabrTRSESnEDrb27PRwmqp87qLqeByMrCmfsDwQo40SJYf9kyHkEIsR1sSSLrPFYL6pbedjnjQgr0maf5eVgcO();
         MioType1092 var13 = var1;
         if (var13.m$$V8FlKkhy706rjZEm5Bi00uwmGOdZtmyHOwnErVgIE5UjDq76yGCaKJjsFna3xLAGR1FxtbTxqgkZWWdmPMGwUEyi8AgqdC5Rk() == MioType1092.MioEnum1093.TOTEM_POP) {
            String var5 = var2 ? recoveredText$3() : recoveredText$4();
            String var10002 = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$5());
            int var17 = var4;
            String var16 = var10002;
            String var15 = var3;
            NotificationsModule var14 = this;
            var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16, var17);
            int var20 = -1278762885;
            String var19 = var3;
            MioType0973 var18 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (!var18.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(var19, var20) && !var2) {
               int var23 = -1841101905;
               String var22 = var3;
               MioType0973 var21 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               if (!var21.m$$kAQQ2cdj1ufA4OuMQRnJ0PYHc6QGIV5fotvB7vQQclRf1sk9iDGt1ZMZY719GCVrNzaHwo9QumxMPDjJhHjnuSq2yauNHrArx(var22, var23)) {
                  MioType0042 var24 = this.m$$89HPuUHnQdVfYcTcWpPHxsuYDFi2aGeMIZhdAeY9mFxUZjNBVIK7ZGIFw6dMGZnWf0eYavfI8JgaiQ2XBfpO3s1ehD2Oc5wBY;
                  Boolean var25 = (Boolean)var24.getValue();
                  if (var25) {
                     return;
                  }
               }

               MioType0042 var26 = this.m$$eDsDyGlqbiOrpJR6pn8oqhmOnUKN2xDkdaKxX7jwX8IJsyLCgMolrpK51SVxxaLhdyiWlHLR01YsCuSRgrdwlzYwe6iaC5vxD;
               Boolean var27 = (Boolean)var26.getValue();
               if (var27) {
                  List var28 = this.m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg;
                  if (!var28.isEmpty()) {
                     ExecutorService var35 = m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB;
                     Runnable var30 = () -> {
                        try {
                           MioType0042 var5x = this.m$$2zsHWVG2pAlc68PPNJFlUipcbFPeqsfgKiKXhLbbQpG5OCMDPasBmEKkZ9M9pBVFA4gBRM0EebkXAqefCWt8KrU6mPz3VX0Ae;
                           Float var6x = (Float)var5x.getValue();
                           if (var6x > 0.0F) {
                              MioType0042 var7x = this.m$$2zsHWVG2pAlc68PPNJFlUipcbFPeqsfgKiKXhLbbQpG5OCMDPasBmEKkZ9M9pBVFA4gBRM0EebkXAqefCWt8KrU6mPz3VX0Ae;
                              Float var8x = (Float)var7x.getValue();
                              float var10000x = var8x;
                              int var9x = 1148846080;
                              long var44 = (long)(var10000x * 1000.0F);
                              long var11x = 500L;
                              Random var10x = this.m$$qaCcVAtiN8N9h3MyMRdC2tdIJpOw2M3yuLb3WTG1tMQ3pLUEhQO07xQHZ7gpEa8krxtwbVr6ZW84RxFLH6AeR0uVQOzfc35da;
                              long var13x = var44 + var10x.nextLong(var11x);
                              Thread.sleep(var13x);
                           }

                           String var3x = null;
                           MioType0042 var15x = this.m$$6iRAgSNb0gGQzWlyMXsui7xFhXl3g3D2L51Ewk0sJQEdmqLKydv8LZPhCZLSiYwdjqw8kXybDSkDrDKPxX2ZOQLQ9e1YiADRm;
                           Boolean var16x = (Boolean)var15x.getValue();
                           if (var16x) {
                              List var17x = this.m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg;
                              if (var17x.size() == 1) {
                                 byte var19x = 0;
                                 List var18x = this.m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg;
                                 var3x = (String)var18x.get(var19x);
                              } else {
                                 while (var3x == null) {
                                    Random var45 = this.m$$qaCcVAtiN8N9h3MyMRdC2tdIJpOw2M3yuLb3WTG1tMQ3pLUEhQO07xQHZ7gpEa8krxtwbVr6ZW84RxFLH6AeR0uVQOzfc35da;
                                    List var20x = this.m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg;
                                    int var22x = var20x.size();
                                    Random var21x = var45;
                                    int var4x = var21x.nextInt(var22x);
                                    if (this.m$$1G6MoK2Y6VtkXySy7atxPv7XPsdHXCQrLaOlXwo2BJCNjtd3jLZaHRVLguomx81IYuiYU45ja2LOdGNFcZSzEMHKe2DzoO1rF != var4x) {
                                       this.m$$1G6MoK2Y6VtkXySy7atxPv7XPsdHXCQrLaOlXwo2BJCNjtd3jLZaHRVLguomx81IYuiYU45ja2LOdGNFcZSzEMHKe2DzoO1rF = var4x;
                                       int var24x = var4x;
                                       List var23x = this.m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg;
                                       var3x = (String)var23x.get(var24x);
                                    }
                                 }
                              }
                           } else {
                              int var26x = this.m$$1G6MoK2Y6VtkXySy7atxPv7XPsdHXCQrLaOlXwo2BJCNjtd3jLZaHRVLguomx81IYuiYU45ja2LOdGNFcZSzEMHKe2DzoO1rF;
                              List var25x = this.m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg;
                              var3x = (String)var25x.get(var26x);
                              int var10001 = this.m$$1G6MoK2Y6VtkXySy7atxPv7XPsdHXCQrLaOlXwo2BJCNjtd3jLZaHRVLguomx81IYuiYU45ja2LOdGNFcZSzEMHKe2DzoO1rF + 1;
                              List var27x = this.m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg;
                              this.m$$1G6MoK2Y6VtkXySy7atxPv7XPsdHXCQrLaOlXwo2BJCNjtd3jLZaHRVLguomx81IYuiYU45ja2LOdGNFcZSzEMHKe2DzoO1rF = var10001
                                 % var27x.size();
                           }

                           String var46 = recoveredText$13();
                           String var30x = var3;
                           String var29x = var46;
                           String var28x = var3x;
                           var3x = var28x.replace(var29x, var30x);
                           var46 = recoveredText$14();
                           int var31x = var4;
                           String var34x = Integer.toString(var31x);
                           String var33x = var46;
                           String var32x = var3x;
                           var3x = var32x.replace(var33x, var34x);
                           IRCModule var35x = (IRCModule)NativeBridge.module(IRCModule.class);
                           if (var35x.isToggled()) {
                              MioType0042 var36x = ((IRCModule)NativeBridge.module(IRCModule.class)).m$$ONVduXk04qBfjKvnRc1T41uww8JFLodhCDocvfD5StoyhbbVv2KcaIVdItsFguZ5jjbMLvycKMwkxssmu5GRf4GJBYhHbCuug;
                              String var38 = (String)var36x.getValue();
                              String var37 = var3x;
                              if (var37.startsWith(var38)) {
                                 return;
                              }
                           }

                           int var40 = -1720953652;
                           String var39 = var3x;
                           MioType0941.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var39, var40);
                        } catch (Exception var41) {
                        }
                     };
                     ExecutorService var29 = var35;
                     var29.submit(var30);
                  }
               }
            }
         } else {
            String var36 = recoveredText$6();
            int var34 = var4;
            String var33 = var36;
            String var32 = var3;
            NotificationsModule var31 = this;
            var31.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var32, var33, var34);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0116 var1) {
      NotificationsModule var3 = this;
      if (!var3.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioType0042 var4 = this.m$$Oqh2GlLfKjUKO2DtMwuNnrLGKTFTO7mLQ1qf0rCFiMh481B4AWkPvBibR6ne9A9oweGasiD5ZElYPsQWmXX8inL7vmPe66oYU;
         Boolean var5 = (Boolean)var4.getValue();
         if (var5) {
            MioType0116 var6 = var1;
            if (!(var6.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k() instanceof HUDModule)) {
               MioType0116 var7 = var1;
               if (!(var7.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k() instanceof UIModule)) {
                  MioType0042 var8 = this.m$$qvGgKRSijKgm44wBGt4Ufpw0gdHHn7ascjK0PdsPIbydr7eBmDQmgl4iy7mdf62kVbEeNod1qZg3XgNTdqy9Z0UJJO5QzCizS;
                  Boolean var9 = (Boolean)var8.getValue();
                  if (var9) {
                     MioType0116 var10 = var1;
                     Module var11 = var10.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k();
                     if (!var11.isDrawn()) {
                        return;
                     }
                  }

                  MutableText var2 = Text.empty();
                  MioType0116 var12 = var1;
                  Module var13 = var12.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k();
                  if (var13.isToggled()) {
                     String var14 = "[";
                     MutableText var10001 = Text.literal(var14);
                     UnaryOperator<Style> lambdaLocal16 = var1x -> {
                        int var4x = 1057616346;
                        boolean var3x = true;
                        NotificationsModule var2x = this;
                        Color var5x = var2x.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(var3x, var4x);
                        Color var6x = var5x.darker();
                        int var8x = var6x.hashCode();
                        Style var7x = var1x;
                        return var7x.withColor(var8x);
                     };
                     MutableText var15 = var10001;
                     MutableText var18 = var15.styled(lambdaLocal16);
                     MutableText var17 = var2;
                     var17.append((Text)var18);
                     String var19 = "+";
                     var10001 = Text.literal(var19);
                     UnaryOperator<Style> lambdaLocal21 = var1x -> {
                        int var4x = 1057616346;
                        boolean var3x = true;
                        NotificationsModule var2x = this;
                        Color var5x = var2x.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(var3x, var4x);
                        int var7x = var5x.hashCode();
                        Style var6x = var1x;
                        return var6x.withColor(var7x);
                     };
                     MutableText var20 = var10001;
                     MutableText var23 = var20.styled(lambdaLocal21);
                     MutableText var22 = var2;
                     var22.append((Text)var23);
                     String var24 = recoveredText$7();
                     var10001 = Text.literal(var24);
                     UnaryOperator<Style> lambdaLocal26 = var1x -> {
                        int var4x = 1057616346;
                        boolean var3x = true;
                        NotificationsModule var2x = this;
                        Color var5x = var2x.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(var3x, var4x);
                        Color var6x = var5x.darker();
                        int var8x = var6x.hashCode();
                        Style var7x = var1x;
                        return var7x.withColor(var8x);
                     };
                     MutableText var25 = var10001;
                     MutableText var28 = var25.styled(lambdaLocal26);
                     MutableText var27 = var2;
                     var27.append((Text)var28);
                  } else {
                     String var29 = "[";
                     MutableText var55 = Text.literal(var29);
                     UnaryOperator<Style> lambdaLocal31 = var1x -> {
                        int var4x = 1057616346;
                        boolean var3x = false;
                        NotificationsModule var2x = this;
                        Color var5x = var2x.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(var3x, var4x);
                        Color var6x = var5x.darker();
                        int var8x = var6x.hashCode();
                        Style var7x = var1x;
                        return var7x.withColor(var8x);
                     };
                     MutableText var30 = var55;
                     MutableText var33 = var30.styled(lambdaLocal31);
                     MutableText var32 = var2;
                     var32.append((Text)var33);
                     String var34 = "-";
                     var55 = Text.literal(var34);
                     UnaryOperator<Style> lambdaLocal36 = var1x -> {
                        int var4x = 1057616346;
                        boolean var3x = false;
                        NotificationsModule var2x = this;
                        Color var5x = var2x.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(var3x, var4x);
                        int var7x = var5x.hashCode();
                        Style var6x = var1x;
                        return var6x.withColor(var7x);
                     };
                     MutableText var35 = var55;
                     MutableText var38 = var35.styled(lambdaLocal36);
                     MutableText var37 = var2;
                     var37.append((Text)var38);
                     String var39 = recoveredText$7();
                     var55 = Text.literal(var39);
                     UnaryOperator<Style> lambdaLocal41 = var1x -> {
                        int var4x = 1057616346;
                        boolean var3x = false;
                        NotificationsModule var2x = this;
                        Color var5x = var2x.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(var3x, var4x);
                        Color var6x = var5x.darker();
                        int var8x = var6x.hashCode();
                        Style var7x = var1x;
                        return var7x.withColor(var8x);
                     };
                     MutableText var40 = var55;
                     MutableText var43 = var40.styled(lambdaLocal41);
                     MutableText var42 = var2;
                     var42.append((Text)var43);
                  }

                  MioType0667 var58 = MioClient.m$$1vXOB7U1XUJyItMYrFeUseQ2EuWtqWdySegbAkf3DYPVLNWyMsAOABMWQUZD98PcqzIzvAjmFGnTd8B0dAJ3zDTbKInaRMcSj;
                  MioType0116 var44 = var1;
                  Module var10002 = var44.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k();
                  int var47 = 687329601;
                  Module var46 = var10002;
                  MioType0667 var45 = var58;
                  String var48 = var45.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var46, var47);
                  MutableText var50 = Text.literal(var48);
                  MutableText var49 = var2;
                  var49.append((Text)var50);
                  MioType0530 var10000 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
                  Runnable var52 = () -> {
                     MioType0116 var2x = var1;
                     Module var3x = var2x.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k();
                     MessageSignatureData var5x = MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var3x
                     );
                     MutableText var4x = var2;
                     MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var4x, var5x);
                  };
                  MioType0530 var51 = var10000;
                  var51.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var52);
                  return;
               }
            }
         }
      }
   }

   private String m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(int var1, int var2) {
      return var1 == 1 ? recoveredText$8() : recoveredText$9();
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var1, String var2, int var3) {
      GameOptions var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      SimpleOption var6 = var5.getChatVisibility();
      if (var6.getValue() != ChatVisibility.HIDDEN) {
         MutableText var10000 = Text.empty();
         String var7 = var1;
         MutableText var10001 = Text.literal(var7);
         UnaryOperator<Style> lambdaLocal9 = var1x -> {
            MioType0042 var2x = this.m$$waF9qt7NPY2XwCkrR00b5JoG7yu637GMggxLjqPii4wTvenI2QrGEzZvuqdhyXuA2iWngp10sVDQWvAoD1KH4fkmu0zEfM6a8;
            Color var3x = (Color)var2x.getValue();
            int var5x = var3x.hashCode();
            Style var4x = var1x;
            return var4x.withColor(var5x);
         };
         MutableText var8 = var10001;
         MutableText var11 = var8.styled(lambdaLocal9);
         MutableText var10 = var10000;
         var10000 = var10.append((Text)var11);
         String var12 = var2;
         var10001 = Text.literal(var12);
         UnaryOperator<Style> lambdaLocal14 = var1x -> {
            MioType0042 var2x = this.m$$eAXZUpva5WvRWGBIx3mUObfYnb4X5Uk8riuzKI00BesALbRKfXOKOswic1Ql0JOHdz8rNsbdjf5ZXgg7TQwJEEk72DTs0xvcj;
            Color var3x = (Color)var2x.getValue();
            int var5x = var3x.hashCode();
            Style var4x = var1x;
            return var4x.withColor(var5x);
         };
         MutableText var13 = var10001;
         MutableText var16 = var13.styled(lambdaLocal14);
         MutableText var15 = var10000;
         var10000 = var15.append((Text)var16);
         int var17 = var3;
         String var18 = String.valueOf(var17);
         var10001 = Text.literal(var18);
         UnaryOperator<Style> lambdaLocal20 = var1x -> {
            MioType0042 var2x = this.m$$waF9qt7NPY2XwCkrR00b5JoG7yu637GMggxLjqPii4wTvenI2QrGEzZvuqdhyXuA2iWngp10sVDQWvAoD1KH4fkmu0zEfM6a8;
            Color var3x = (Color)var2x.getValue();
            int var5x = var3x.hashCode();
            Style var4x = var1x;
            return var4x.withColor(var5x);
         };
         MutableText var19 = var10001;
         MutableText var22 = var19.styled(lambdaLocal20);
         MutableText var21 = var10000;
         var10000 = var21.append((Text)var22);
         int var25 = -1716739843;
         int var24 = var3;
         NotificationsModule var23 = this;
         String var26 = var23.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var24, var25);
         var10001 = Text.literal(var26);
         UnaryOperator<Style> lambdaLocal28 = var1x -> {
            MioType0042 var2x = this.m$$eAXZUpva5WvRWGBIx3mUObfYnb4X5Uk8riuzKI00BesALbRKfXOKOswic1Ql0JOHdz8rNsbdjf5ZXgg7TQwJEEk72DTs0xvcj;
            Color var3x = (Color)var2x.getValue();
            int var5x = var3x.hashCode();
            Style var4x = var1x;
            return var4x.withColor(var5x);
         };
         MutableText var27 = var10001;
         MutableText var30 = var27.styled(lambdaLocal28);
         MutableText var29 = var10000;
         MutableText var4 = var29.append((Text)var30);
         String var31 = var1;
         int var32 = var31.hashCode();
         int var44 = Math.abs(var32) * -1;
         int var34 = -627233106;
         int var33 = var44;
         MessageSignatureData var45 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
            var33, var34
         );
         MioType0941.MioEnum0942 var37 = MioType0941.MioEnum0942.MID;
         MessageSignatureData var36 = var45;
         MutableText var35 = var4;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var35, var36, var37);
      }
   }

   private Color m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(boolean var1, int var2) {
      if (var1) {
         int var3 = ((-538522857 + (protectionSeed - var2) >>> 6 | -538522857 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
         int var10003 = Integer.reverseBytes(var3) ^ protectionSeed;
         int var4 = ((-538522824 + (protectionSeed - var2) >>> 6 | -538522824 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
         return new Color(0, var10003, Integer.reverseBytes(var4) ^ protectionSeed);
      } else {
         return new Color((-1354310061 + (~var2 & protectionSeed) ^ var2 >>> 3) - -1467491968, 0, 0);
      }
   }

   public boolean m$$7CWUYc5twDhFIRYJQbbdMiH9krmT04wSpKOOnHm6jWcjZAgWaPfUXQXTkGJqW2DkyQNQD1UWB3Ea6xsZVV7pUsfpQLloJNwbe(int var1) {
      MioType0042 var2 = this.m$$pOReRXBMvvFiSC7MdzMqpX2gelvnIY02vgeORMVe6it2I2rn8TlByhT1cljr6ibScngGqflU7osYfelVflChGWqstr6eIXscQ;
      Boolean var3 = (Boolean)var2.getValue();
      return var3;
   }

   public int m$$pQI2GmYTNvTzySj4EAfv9B4fzt5hSW43D1dxoLaNNwYvJItKFqpdXNCwBmuwjDbtEVa59ut9fDcBuH9AeDzLQMPGytYsuZdEy() {
      MioType0042 var1 = this.m$$aAjyWGyIy6eOQAhlmQZvozzFi2wAPsDpVKWiR5vXYfqE1FqkOpDYv1eq5ZuLtsJyJgd5yfn3y1XmwFB303bYkXwSZ4xUBodPs;
      Color var2 = (Color)var1.getValue();
      return var2.hashCode();
   }

   public int m$$RBsXvEcvKfSNkyxOr335ipgBFZXZOjKuTSzqtSRtC7V1ikIHej7I3B6StzvZT6jc1qq5o9uEFYo9vCvfM11Uhcs28PUllngtM() {
      MioType0042 var1 = this.m$$SOYuqvx9OlJa05sRleOpdv0dy8S0Xxw2kujgwUVhTbdnp41rbWxPCPaeXcQdcZnKvPAlHiwfLbWoklP5BWAXZPq0qPjFhfuhH;
      Color var2 = (Color)var1.getValue();
      return var2.hashCode();
   }

   private void m$$lKDwMpBgJBave1fR5wNmW4L43rKYzXv2cEzCmhKZV5iNJIpJDQxbSxAaUrUvRREVISWqXiNqLGbfW1UTSEWMJd6TTisXc3ZFQ() {
      try {
         Path var30 = MioType0151.m$$xXqeNuVZqsmT21Vx94YtjMbXwiOOEtG0rx7T33zzHGI9Zdz5Zg5qJkjwjKFubyGBSfRMf2fNyRRGBfbSoXHCl4PdngVO1myN3;
         MioType0042 var2 = this.m$$wkhHDACsYW8zB54fN8yosPqWJQMl9hOW0yltfseLiIbplTaOlbJqzYOZ7TPKP4NmvLtmwjdy1qpn3YTUhnKrNgtnSdLarWBrz;
         String var4 = (String)var2.getValue();
         Path var3 = var30;
         var30 = var3.resolve(var4);
         String[] var6 = new String[]{recoveredText$10()};
         Path var5 = var30;
         Path var1 = MioType0694.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6);
         Path var7 = var1;
         File var8 = var7.toFile();
         if (!var8.exists()) {
            throw new RuntimeException(recoveredText$11());
         }

         this.m$$1G6MoK2Y6VtkXySy7atxPv7XPsdHXCQrLaOlXwo2BJCNjtd3jLZaHRVLguomx81IYuiYU45ja2LOdGNFcZSzEMHKe2DzoO1rF = 0;
         List var9 = this.m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg;
         var9.clear();
         List var32 = this.m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg;
         Path var10 = var1;
         File var34 = var10.toFile();
         Charset var12 = StandardCharsets.UTF_8;
         File var11 = var34;
         List var14 = FileUtils.readLines(var11, var12);
         List var13 = var32;
         var13.addAll(var14);
      } catch (Exception var28) {
         MioType0042 var15 = this.m$$eDsDyGlqbiOrpJR6pn8oqhmOnUKN2xDkdaKxX7jwX8IJsyLCgMolrpK51SVxxaLhdyiWlHLR01YsCuSRgrdwlzYwe6iaC5vxD;
         Boolean var16 = (Boolean)var15.getValue();
         if (var16) {
            String var17 = recoveredText$12();
            MutableText var10000 = Text.literal(var17);
            UnaryOperator<Style> lambdaLocal19 = var0 -> {
               Formatting var2x = Formatting.RED;
               Style var1x = var0;
               return var1x.withColor(var2x);
            };
            MutableText var18 = var10000;
            var10000 = var18.styled(lambdaLocal19);
            String var21 = var28.toString();
            int var10001 = var21.hashCode();
            int var23 = -627233106;
            int var22 = var10001;
            MessageSignatureData var33 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var22, var23
            );
            MioType0941.MioEnum0942 var26 = MioType0941.MioEnum0942.LOW;
            MessageSignatureData var25 = var33;
            MutableText var24 = var10000;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var24, var25, var26);
            var28.printStackTrace();
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00dc\u0091",
         "\u00f4\u009e\u00eb\u001dU\u001e",
         "w\\}\u0005",
         "\u00d1BA\u00c6\u00cfOCT",
         "'P\u0017\u00e1~\u0011\u0006\u0007\u00bb\u00c4\u00e2\u00b2\u00ad",
         "\u00a9`~\u0082(\u00c7\u00e2",
         "\u00fb\u00ec:\u008eo",
         "\u0017\u0099\u00a7%\u0099\u00dd~6\u00ef/t\u00a7\u00b7;~\u008e\u0083\u009a~\u00a1\u00d8$8\u0007",
         "\u001b\u00e2\u00d2\u00e6\u0080\u00b8[4\u00c96s\u00af\u00baW\u00af\u00ac\u00d7\u00ce\f\"\f\by\u0010E\u008bK\u000b\"\u0083\u00a8S\u0096\u008e\u0098s\u00d9$_S\u00a7\u00f5\u00b1\u0014z\u00ec^\u00fe",
         "tr\u0098\u008c\u00c7\u00b5}\u00d23\u0011\u00e8\u00c5\u008aQ\u00e1a2\u008e^\u009c\r\u00b2`\u00efI\u00f7\f",
         "y\u008d~\u00fa\u00c1\u00ad#\u00af\u008d",
         "9\u00be",
         "\u00f1\u001b9",
         "Q\u0089a\u00bf\u00cb`\u00c3\u00e2",
         ",\u00d0\u00c0\f",
         "\u00fc\u00d9x\u001a.\u00c6,D\u00ceR4\u001ea\u00d3\u00c5\u00ad\u00f3;\u0099\u00f0\u00da\u00ae\u0010\u00db\u00a0cY\u00aa\n"
      };
      e = var0;
      String[] var1 = new String[16];
      f = var1;
      long[] var2 = new long[]{
         8641169462399107859L,
         2237730147353217091L,
         -8296421645206394892L,
         3407876577388609689L,
         7473933871336951835L,
         -5337613795015744603L,
         -1117311491360084226L,
         2750286812062888049L,
         1342669386877732028L,
         -5555289295400330600L,
         2664549038919208467L,
         -2093333748142338892L,
         5932925175875155766L,
         4196095470285627241L,
         -2320264306280401783L,
         5800135644904187707L,
         -6292811080651668176L,
         -8471771856020778699L,
         3033618869359993098L,
         8028103370546953995L,
         3495033673725876264L,
         2086554806510429831L,
         2573565464329025319L,
         -5542266909969098079L,
         -8526380933477335696L,
         4584208252971013444L,
         3404744747694933308L,
         -434644708269782291L,
         -4770862073997329803L,
         -2198408320559454599L,
         4536224205827834110L,
         -6050152325371164944L,
         1916092238559570790L,
         -7148710558140734779L,
         -5841594881307337038L,
         -771648616823592739L,
         -1116192790251571983L,
         -7624783698918313898L,
         8935628228774046824L,
         3166668790794969841L,
         -7150561553525158829L,
         -5392202920711487732L,
         -1693312665744934718L,
         -689250741858105031L,
         -2309308741032051978L,
         7742480673525557654L,
         7467343723048095768L,
         -8084443717982413853L,
         3996518010580870948L,
         -6673258627841834323L,
         -5377983703449865826L,
         8095708855742341620L,
         6815864434225491405L,
         -5028692130288382152L,
         -299715636922843402L,
         6903661896613164135L,
         7907624784723816735L
      };
      g = var2;
      Integer[] var3 = new Integer[57];
      h = var3;
      long[] var4 = new long[]{
         6329720183697544128L,
         4830491292860655610L,
         3338450944215893843L,
         1396119043202524292L,
         1221729204221361377L,
         7719399083677579166L,
         6899977372732280108L,
         7026630289083809452L
      };
      i = var4;
      Long[] var5 = new Long[8];
      j = var5;
      Object[] var6 = new Object[]{
         "e\u0013B[J!x\u0006\u001ay\u000b,`\u0000",
         int.class,
         "'K\u0003\n@;'K\u0014VL4=\u0000\u0014HL!:qE\u0011\u0015a",
         "sC2(h.}Ju o50K8a1\u0016P|h\u001f2 [L%22x,\u0014t.M;tVH\u000bW.-cT\u0002I1lAo\u000br(gkP&h\fDVw0[/&N,65)ZJ.\u0014`\u0014jrZq@*QEx5GsDuD\u0000Y\u0011W~%\u0003H\nQ\u001e*\"p9sI{\fe",
         "c\u0019-(\u001aNh\u0016<g{@c\u001d8=",
         "\u0005\"u :&\u000e-doV%\u0000/f z",
         boolean.class,
         ")c\u0014o[-'jSg\\6jk\u001e&Z(qiCIf\u0018\u0002|]e|r\u000fg|D\u00020v2iJ\u0002(\u0013TK1\u0001\u000b4OTr~5\t0\u0003qD\u0013!h}4K  HRx@\u000e\u0014Lw2k*(SNrH\u0011<|ka\\\u0015|b`V`t\u001dhwDZ0\u0013g\f;\n565IsC",
         void.class,
         "Y \t6,EW)N>+^\u001a(\u0003\u007f\nk~ l2(}Z1P? b\u007f\u0006j0\u000fx\\\u000bK\u001f4\u0019V-]k\u0015\u0012d\u0015M/\u000eNS\u0010O\u0001*AY2v\b5\u001bL\u0016jn\u0016[\u0003wC\u0014\u0001oQ7n\f7Yg&D90BG\nQ:*\u0018n\u0010rk\tmA?\u001ek5I\r\rf\u0001(",
         "U\u0019%!l?V\u0017}&+=ZV\u0003!69",
         "H\u000elXR\u0012=.gWC]@6tPJ\u0014(",
         "7:\u001b\u0002!j9+\u0014Iny7%\u0011C.iv!\u0013\u0002\u0006s4-)X)v+",
         "bRNmdng\u001d~e&b",
         "JMJ\u0006}sIC\u0012\u0004;|R_Y\u0013}^HMN\u00146i",
         "s_6\u001a%tmW,UGhjJ",
         "\u0000*\u0000 &\u007f\u0000*\u0017|*p\u001aa\u0017b*e\u001d\u0010F;}'",
         "br5QRvi}$\u001e/nzz-W",
         "\\\u0003\u000bE\u0012B\\\u0003\u001c\u0019\u001eMFH\u001c\u0007\u001eXA9JYJ\u001b",
         "_2eu(#Q;\"}/8\u001c:o<\u0019z[ :O\u0016\u0014\\d(Tp\u0016ce3s\u001b\u007fk\u001fyNu\u0015eg\u000fh\t\u0003^c!v6\u001bu\u0005=j'\u001a^\u001f>P\u0017\u000e\u000b\u0019\u007fq\u00179p\u0001{R\u000ex^0:_.~h$x~9\u0003\u0000$xm9+Kc\u0007i-\u0004@\u0018 O\u0007$\u00039\u0007|\f",
         "N\u0001\u0000a\u0007`N\u0001\u0017=\u000boTJ\u0017#\u000bzS;C{\\0",
         "WAzG<mYH=O;v\u0014Ip\u000e\r4SS%}\u0002ZT\u00177fdXk\u0016,A\u000f1clf|a[m\u0014\u0010Z\u001dMV\u0010>D\"U}v\"X3TVl!b\u0003@\u0003j`C\u0003wxrd`\u001a6VC%m:0`WgL-M\bWg_-eC\u0010\u0018[9JHk?}\u0013j\u000bJ\u0018N\u0018&W\u0000p~\u001d[Y~aD\u0001lSL?K=kOb\r{8FHp2\u001e0w\b`\u0017{!FTT5Z\"CyC\u0019[fkNQ\u000e\u001a 3MG\u000e\u0013\u0002owg\r`eQN\u0013!C\u0002`_k\u0007S\u0004Zkv9d6i`W\u0019E\u0004viB\"Yb5tf=g",
         "~-N|\u007fT`%T3\u0012Nx ]~%H{\"",
         "\u0001\u0011w\u001cvp\n\u001efS\u001dd\b\u0015q\t1s\u0005",
         "\u0000zS[8[\u001erI\u0014p[\u0004xQSy@DNK[dW%k@HwZ\u0005i",
         "d>Y\"Hqj7\u001e*Oj'6Sk`N:j5\tI|[c9\n\u0011}g\f\u000e'O-|b\u0003\u0003v}E7\u0015\u001dEr<3<y[Pg7\u00137\u0015JJ4\u0015=\u0014(B4\u000f+OuA\u00169\u001dOk1n\u0006(k+j\u0010@\u001f\u0014.x\b@\u0005bn1\u001a\u0018\u000esmQ/\u001a\fD*>7O\u0019y",
         "\b)\f\u0005B_\u0006 K\rEDK!\u0006L\u0018g\u000b\u001ep0[X,\u001an^{]+\u000ef+EV\u0017\u0000j\\Lf2{R\u0001\u0012\u0007U6X\u0004H\u007f!:V\u000fEQV\u0014\u0015 M\u0005\u001c\u0002l\u001a_z\t\u0003C.o\u00025#u*iV]+C\u000e\u0019x\u0003}Z&mS\u0001\u0018l\u0007JjVuP\u001fi^\u000e\rg%c",
         "\nJi\u001e\u0018@\nJ~B\u0014O\u0010\u0001~\\\u0014Z\u0017p,\u0002A",
         "\u0013^+I\u001b-\u001dWlA\u001c6PV!\u0000;4<\\=n\n\u0005\u000bwKhE\u00122TQk\u001d\u0000\u001fInn\u0004u\u001cs=e=\u0007\u0006rUB%\u000fFt3B5z)J]nB28oP^\u001b\u0018IPgQ'p\u0013yqh'\r\r\u000bnP5\u001b3\tno\u0015#'Vhp#\u0011\u0011w<i\u00106\u0010\rg\u001c?",
         "q7G\u001fn&z8VP\u0012?u8P\u001c,/",
         "F$\n|\u0000PH-Mt\u0007K\u0005,\u00005\u0006{\u001d\u000f\u0016g9Vdstv\"jQ,G^\u001aiO#~!,\u0007I\u0007q\"8k\u0013\u0011cp\u0002RQ(lH-te0k$-te;\u0013u\r\b\u001asfDQ[g\u0005Kp\u0013hm\bH(\u0019\u000eQ4Nu;pg;fG\u001dWf&\u0011K-k\u00122wd?",
         "\r=f;Z+\u00034!3]0N5lr}\u0003!\u001d\t\fX\u00118\u000f<\u0003ds2\u0013$\u0015\u000b/8/:at\n2:\u001fcK\u001d,\u0012.\u0004Av\u0011=\u000f\u001ci,\r)\u001a\u001cJ\u000f%7!;i!4\t>2\u0004q.7~8xw\b4;$v\u0005Yh\u000f\u001dB,:\u0016)4k\u000f\u001a\u001ey`t4\u0001\u000f'\u0012`",
         "\u0004Fanr%\u000fIp!\u001f!\u000fUDj-<\u000bItj",
         "2L.L;M9C?\u0003SM7L,",
         float.class,
         "\u000332D\u000b)\u001d;(\u000bw=\u00076+H",
         long.class,
         "\u000b\u0000%\u0018\u0005\u000f\u0000\u000f4W\u007f\u000b\u0013\u00042\u001d",
         "k_\u0002_Wq`P\u0013\u00100su[\u0013[\u000b",
         "\u0002Jd\u0004j\u001a\u0002JsXf\u0015\u0018\u0001sFf\u0000\u001fp#\u001b2",
         "\tq\u0002-#h\tq\u0015q/g\u0013:\u0015o/r\u0014KA2y3",
         ")~%gD]\"q4('P7w",
         "\\8=7\u000f\u0012R1z?\b\t\u001f07~\u0002L}\u001a]\u0016?\u001b]/qm6\u000f\\\u000b\u007f (\u000fU\u000fbm\u0004%\u0004%A>Q7r4f\u0017\n\tt\u000ba?V<]1Q\u0016?0a\u0018T\u0014/\tp\u001a@k>\u001ain'5\u000b\b]\bb(\u0014Is\u001fg\n(\fC\u0012R \u00037^ir9)/f\tx\f ",
         "K\f\u0006I\u001a6E\u0005AA\u001d-\b\u0004\f\u0000*o\u007fPkcEoD=\u0019fEj@\u0004bA\u001e4n:XH9\u0013m\bGLJ\u0001J\u000eI\u00109\u0014\u0016\u0018bk\u00115V\u001bCr!\u0012K3XP\u001c\bo=\\l\u00118P#yv\t:W\u001emw\u001a\tE=`v%iL]kqFjS*\u001b^\u000b\u001b\u0013]m^2",
         "*|bo\u0003\u001c*|u3\u000f\u001307u-\u000f\u00067F'w[B",
         "\u0014<jE2\u0001\u001a5-M5\u001aW4`\f?_5\u001e\nd\u0002\b\u0015+&\u001f\u000b\u001c\u0014\u000f(R\u0015\u001c\u001d\u000b5\u001f96L!\u0016Ll$:01e7\u001a<\u000f6Mk/\u00155\u0006d\u0002#)\u001c\u0003f\u0012\u001a8\u001e\u0017\u0019\u0003\t!jpG6\u001b\u0015\f5Z)Z;\u001b0x\u0015\u001f\u000b\u0016\u0005R>$\u0016m%K\u0014<.\r/~\u001dJ\u0014}`|\u00137\u001a\u0003qF\u000f\u0000\u00101/I3\u0007\f\u001f\u001dy6*\u000b\r\"\u001c>\u001bK\u001d\u0007y/*\u0017)%X,/:>\tYh\u0007\r,\u001e\u0018._\u000e:\u001e\u0011\f\u00034\u001a\u001dbk=\rn1A\f\f\u001c\u0016\u0017Q\n6(\u000b)f8\u0005#*\tG\n\u001a*?2[lY7\u001b-e",
         "\u0001Nr-{\u0012\u001fFhb6\b\u0005Lq>'\u0002\u0005[*\t-\u0002\bZp#'4\u000e]r%6\u0002",
         "ge,o|\u0004ym6 1\u001ecg/| \u0014cptH'\u0005xv?",
         "yQ\b{c\u0002wXOsd\u0019:Y\u00022O.cqCzA[[Yc%f*{PwpDU\"sB}s<f\u0003Qb?\u0003vGN@C(ZR@QH\"V\u0003S|H\"LpA|k>gUrQK:QCO.G$EVMW@Z&SN@<4`dlzm\u000b a\u0011[F\b@\rc[K",
         "\nZa)\u001a\u001dR[?\u007fq\u001d^B;\"\u001d/\n\u0006jzNxQ\u0005d~\u001dC\fCd+qAW\u00047.\u0014\u0019VZaE",
         "(v\u001b\u0000i\u001a%5\u0010\u0000\u0010D(30\u0006l^\u0012(4\u0003wL2O\u0005\u0015z@1 \u0001\u0002-%(4\u0007\u0005}^)v\n\u001a\u0010",
         "%W,7\u000b\u0019|N<ulK(X84l\u001d7W12V\u001e)G(N",
         "|XKyh0~\u0001\u0004\u007fT-mKgX\u0005#\u0013Z]D2)!\u0004Rx55\u000f6b}\u00182\u001d\t\u0007u)r\r,bd\u0018.9\u000eCg\u001d\u0003.\"B#54<5\u0003em7*5\nG1\r\n6y \u000f4~\u001aZG>%\u0006<JA\u0004\u0011\u001b\u0002}s7\u001a:\"\\A(\u0013/\u0019@'k\u000e\u000b\u0006~\u0018?'p\u0019Aq%*/\r;s;y?\u001dRi6&+gDj>->\b@}iH|\u001cYx(r\u007f\u0002IaT",
         "J0|<\u0019AX7q4z.~+L\b\u001b\u0017U0 \u0003GED\u0013B\u001dE%c4y\"\u001fD\u0007\u0013z+\u000bDc\u0013'93'K\rMd\u0005%s\u001et2\u0007\u0018xmwe4\u0011t4R#6\u0006c<@\u0005\"\u0007e\u0003,\u0013>\u0019zl\u007f#\b\u0012\u0006\u0010z\u0004*:TjL\u0002:\u0017p\u0014m`:\fZ\u001f]Y\u0002\u0015\u00034oi@\u0000\u0001i\u001d&\b\u0016_,r\"\u001fA:",
         "z.M0\u001a\u0004<\"\u0016<eX*~y-\u0002C~\u0019Up.C\u007fnm\u0007%o_8c\u001d\u0014Gm\f\u001d\u0012\nZ:\u000e\u001a{\u0018dJ5`\u000f\u001erdkU~7Y|ji\u000fZQK\u0016B?\u0005TKhY\u001a,\u00059\u0011\u001c/&pE\u0018_+Y\u0004y=]{%Qe9\u0018\u000b\u0003f6n~\u0005&D6.\u001d@\u000eR7,])\u0014_h8'?\u0017Wc-H;\u0000\u0000\u0006nC+\u000f\u0006\u007fh\u0018/T=",
         "\u007f^`\u0010\u0017zu]~\u001de{?LAa4uA]{}\u0003\u007fs\u0003tA\u0004c]1DD)dO\u000e!L\u0018$_+D])xk\te^,U|%d\u001a\u0004bn2%\\\\ax2,~\u0000[X1_\u0019>b,\u001d|~\u000fsT;lx5GI\u0005[J\u0006Lh%zx\u0019E}\u001ef\u001eZXY\u0001X!\u000fxp[\u007f\u001b\\`a\u001a\u001dL[.mP}S\u001f{-` Z\u0007~oZ#D\u0017g\u0013",
         ",-]kEwu4M)\"')#ivFN+,GtD~9~J.\"r!$J)[tz \u0011\u0012",
         "'kH4\u000e<%2\u000722!6x\\\u0016~;_,r:p\u000es*Ul\\\u001e'+~0mx^h\u0003/q\u0015h\u0004FoY\th\u001f]5q\u0016DiY\u0013p\u0005b\u0016t\fB.A$q<o>G*b\u000f\u007f\u001a[\u000fg,b%\\-|\u001aX*Eme\ti\tE\u0011z9\f\u0018F5C\u0005Y\u007fH\u001aaU\u000f?x4Do\f!h-8",
         "&y\u001d\u0007~xua\fF\u001c'!c\u001e[p\u0015p$B\u0003'B'|\u0002N%%\"/\u0012C\u001c",
         "_s\u001d$e\u0005\u0012w\n+Y\u0011\u000f8>w\u0017\u0010`w\u00006fL\u001dn\u0002\u0015\u0014\u0011\u001e^\u0001\u007fa\t\\q/\u00005&_q\u0011\u0007\u001e\u000bEY\u001a\u001965n)=%\u0015\r\u001c*\u0011\b\u0012\u001d`V\u0002<\u0017\u0012J/\u0010\u0003\u0010;y-.7%\u001e\u007fd\u0019(:&|K\f\"\u00011lk=\n(\u0015\u0013]\u000f>5?\u001eN\u0003G'\u0017X}\u0018\u007fc\u0004Q{`",
         "\u0012a\u0014yu\u0015FlNl\u0005\u0013Ewt~a\u0001E\u000b\u0011)kE\u0011`Z&aC(",
         "i'\u0017:(4k(T)\u0019=\u007fdH0u\u000f.!\u0017j\"X)&Fn 3b)Lh\u0019",
         "_rg>\u0012\u0012I}.=l\u000eAG >\r\u0014I\u001c#6\u0006\u0017Ys'!QrMsm:\u0016\u001bW~2.l",
         "d\\_WY9~Q\u0000C#*bK\n@H=\u000fV\nX\u0013+>TTX\u001bPjW\u001f\u0019Xah\t\u001f\u0011#;`\u0002\u0010SJ!m]\u0004)",
         "7rzKX}p23\u00191aeg7Lvq\f?.J[$u9uN\u0000\u001f7rzKX}p23\u00191",
         "aW\tO-\u0006|^J\u0015O\u0014l@zS&\u0010g<\nM$\u0005:E\f\u0016 ^\u0001CDC*\u0010nGS\u0014ORz^VUuQdNO)",
         ")P1\u0003vV$\u0013:\u0003\u000f\u0007+\u000e9\u0018Q\u0000+\u0014=di\u00122\u000b=\u001fhP?\u0014P",
         "\u0012\u000er@\u0004f_\neO8rBE5{d'\u00137mF\u0005H1\u0002fIBK42Bx^Z\"\u0013e\u0019\u0007O4\u0016jZ@'Q\u0010KZU]\u001f,uh]y\u0015%pz_+V2MrV&\r\u0018O@uV\u001536XcL*\u0013WmiSP\u0011eNTu\b\u000bVLB/\u000b\u0000a\u001eUI\u0001\u0002H#Ge\u0004\fpLCrSi",
         "CAZ\u0000,aDNC@Og\u000b\u0012Lz49zcDt\u0006plAXX\u007fGFAyj5IX`Y^+e\u0016sgc5G@\u0000\u0014\u0005\u000egzYG}tY\u007fcX^pSCCEH\u0000z\u001a\u000ea\u00000K[E_z\u0004M\u001be]E\u0001zIT@X\u0001@c}if-L\u0016B}\n,pvd\u0015:/i\u0018XGS2`[\u0002%E=hBAJA*?'UJ\u000b1xNOGT%\u0002",
         "x)6PkT~ko\u000e\u0002_r%w+e_pUs\u0006;^me1\u00139\u0003\u001f-bVeK/owT89",
         "]\u0015QS\ft\u0004\fA\u0011k\"Y\u000b,U\u0019'Q\bCQ\u000ep4L\u0012DRt_\u0007\u001dNTM",
         "C~\f\u0016H-Qy\u0001\u001e+vHx0\u000etVN!59wIpt\n>ELb`\u0003\nw\\oA\f/YIZZ7+hH\nR\bBGs~w\u0014-Ip\fzV2tO\u000bZR9vsW%\u00065E@hqQ+\u0016kyc\u0013\u0001\u0012,}v)>O_I`2\u0001GzrF#>QjHy\u001fs\u0010.]$T\u0018[!W\"mNPrSaWMNbJ\u001d",
         "\f<%k\u0006U\u000eejm:H\u001d/-ZY\u0013q@eVbGHc\u0005T@|iY0jaaCo;5\u0000fwjiV]}Nc?FAviB\u001arE\u007fQ^\u0010J@utj<M]RNJ5DKW\nG\u000eGcb@8\u001aE{qZn0pA\u001ds=\u0012Q\u0006k\\S0X\u000bFkl\f\n\u0006IZins\u0000\u0012^2UuHGT|:q_\u00101c%xPI\u000eb-g:",
         ",caB\u0000<-mi@g510}\u0006g6<dw\fWt)f*~Z57=lDY+'$\u0010",
         "z-!n\u001cb~zy}byrJak\u0003cz\u0011v~S{oxls\fo\u0015",
         "\u0003mZc\u0007\u0017[l\u00045l\u0017Wu\u0000h\u0000%\u00017Y4]rE{\nj\u0013\u001dAl]\u000fU\u0016\u0000e\u000bj\r\u0017^3`",
         "T9\f<\u0001/\u00168\u001e!p8Vh\u000b#\fCHh\u0011{\u000b)\u0011b\r+p3\u0016h\u0003|\u001b:A<\nB",
         "mA\r\u000f'*+MV\u0003Xv=\u0011\u00046\u0001J+V\u000b\u001dan\u007ft[8%VHg\u0001=`K@}\fA\u0001\\PcZ\u0011?oowX\u0001\u0001JzY=\u0011ahr\f\u00063\u0017o(o\"-\t,(\f(4\u0006iWO\u000e?'t d\u001a\u001a(VIq\u0005=8Ss[\u001a$!)`T\u001a9\u0018iXG\u0017\u007f3| C\u001d\u0016)q\u007fWg\u0000*ytB\b\u0004=.\u0011\u0001\u0003\u00142(h\u0007X\u0010i\u0013",
         "g\u0015E>A$iDP;9'uRb\u0001h)\u000bCX\u001d_#9\u001dW!X?\u0017/g$u8\u0005\u0010\u0002,Dx\u00155g=u$!\u0017F>p\t6;GzX>$,\u0006<\u0000=2,\u000f\u001e\\\u0007\u0012/|yb>f\u0003_\u001eS/\u001e%O\u0018i\u001b\u0003\u001bx*Z\u0010\";Y\u0018E\u00197\u0000E~\u0006\u0004\u0013\u001f{A\u0006s&F\u000fqD?i\u0011>~^\"$\u001bP$B\u007f!~\u0001pFzhNC<\t-Y",
         "2Jqnf\u0007(\u0014=4Y\b|\u0004\u0010L\b\u0006\u0002\u0015*P?\f0K%l8\u0010\u001ey\u0015i\u0015\u0017\fFpa$W\u001cc\u0015p\u0015\u000b(A4s\u0010&?m578\u0011-ztq`\u0012;z}S<(\u001by\u000e4\u0002\u0011oU-S3\u0000\u0017s=U\t4\nM\ng:?+m+U%6>V73f+\u001aI\t\f:\u0007/\u00117fc\r3AL1\"\u000f0Tv2<\u001f)(",
         "l`d \u0006\u00018m>5v\rz& ?\u0011\u0014\u001aR\u001f<40,W\u001c\u0010LU\u000fP%'(\u0019\u000ff%\u000f)\u0007<f\u0006\f\bT:@;\u0007<8-ja\u001f\u000e\u00039D5*\n\u0016\u0014j?7K\u0012\u0010vgu\u000bR*R`\u0011\u000e%.q`\u00012\u0013<v?#\u0018\"\u0012c\u0007t39k575\u001b\u0006'G\bN\u0015\u0002)3!$L\b5cZs\r\n6v`p\u0013\u001a/\n",
         "^\u0011KiE\u000eC\u0018\b3'\u0006E6\u000efX\u0001>F\u0010dM\\G@K`\u0016g",
         "i#*U'\u001c0::\u0017@^a3:,?Wj$(C;@=A",
         "87]|s\u0004k/L=\u0011[?-^ }inj\u0002x)>9>\u000f9kW#3P-\u0011U1-L~vPb=AG",
         "8\"\u0004\u0001TP%+G[6X#\u0015\\\bY]5%;[RR2rB]\tViI",
         "vJ__\u0005-4\u0006\u0010\b4a.5A\u0003Y\u001dxFC\u0000Z *\u001cE\u001e4",
         "}y)H9rwz7EKs=k\u0004\t\u0013\u007f\\\t\u00148tr\u007f#\u000e\u0002\t{}>e\u0007\u000ePW\u001b$\u001f\txT$78.+t\u00042@t)U\u0001\u0018F\u0011'^v\u0011 \u0011PLz$\u0014\u0012/R\u001a+\u0016\u0007*K;\u0016&\u0007gq\u001f*9r|K\u0018m2\bmZ!j\u0006\"fq$?\u000b,_W%.y4d{\"+\u00160s,G+\u000b!sn(/\u001cv\u0016|yd\u0007{vc=1GK",
         "ncMvoLd`S{\u001dM.ql\u0007LCP`V\u001b{Ib>Y'|UL\fi\"QR^3\f*`\u0012N\u0016i;QNz4H8Tcm\u0018I||T\u007f\u000f\b:$Wi\u000f\u0001\u0018xmI\fr\u007fFT= Q\u0018wEE\u0006A\u001eMqX8v,~zy\u0018W\u001easl#Kx\"nH<uGwNafR}$Vp'0*#\u0018|mP5gM<]]<ePimL=mE\u0002`K%}T8cU5d(",
         "7\b&\u0016\u0005Y5Qi\u00109D&\u001bm,e}gm44}@3l4/\u0001QRMn\u000bheEv\u0014O\u007fS{\u000b\r\u0016\u0005xXv\u0014\u000f[\u001aUs0-\u0002\u001a[\u00073\t~pnP:\fIhoR\u001d7\u0003_Xr)JyggR*(e{{Nk,ppeT$MphJO+JHJoT.wFS`R)\u0018BD77)\u0005SDuX-\u0012\u0004!aXg\tCH{U8\u001d9",
         "\u000fQ\fSI3\u000eY\u00139Me\u0014A5^Aao^\fSHs\u0000Z\u001b\u0004-",
         "\ng\u0006/#V\f%_qJ]\u0000kGQ,GmdIz/D\u0002`^-JD\u001fq^o%@\b&;",
         "]t ;u[\u0010p74IELo\u001b1,G!x2i7PHb?6#*",
         "\u0016S\u000fv\"JD\t\thL\u001aW\u000f\u0017m7w\u001b\n\u0007{w\u000e\u001dQ\u0003 L",
         "y61*\u0014\u0017940\"$Bh5\r/VAg1b+A\u0016\u00021\u007f:ATm5hm$",
         "\u0002ym1.\u0010@5\"f\u001fZP3umaM=#}8aZT9pgu \u0002ym1.\u0010@5\"f\u001f",
         "\u001eA#R;|\u0015KuB\u000b}S\u000e>\u0001{i$\\ _UQ\u001d{zfHh3H)\u007fgbGd{iH\\\u0007y&\u00026Q\u0002@?bB@EA\u0004@UC<m\u0006@sf\u0004x\u0014TAh\u001cH)Xm\\\u0003P\u0003X:F\u0002E\u0015\\VE>mzfsa\u0000~\u0001Esx\rb&e2v&\u001b'9ks@D&Pvz\u0003\u001eD",
         "!\u001fo^s ;\u00120J\t26\u0019$\\r\u0016+\f> b&{\u000e$Ix+$\u001a^\u001cm\" K'\u001a6&{p",
         "cT{39@u[20GZwD-3<MPK<$< eH*,8Oa_}I8Rp_?&<E':",
         "ExtR|L\u0007st\u0000\u0015U\u0018sq{tI\u0018a\u001d\u000e(L\u0012t \\rJ\f\u001a,Aj\u0016\u001e#m\u0005z\u0016us\u007fBlHL*fR./",
         "ye\u0012rWO-hHg'Co#BYk^}1HlV\u007f\u001fckBAV\r_V\u007f^bx~|~f\u007f\u001afo{C\u0019\u0006l`u\u001bk|S\u0011%Hz\u001bR\u0016W{o\u0005jaeF\u001b S\u0017RlW}Kcqf`!\u007f\u0013$Ek\u0006tVwyz\nA\u0010%`T{7Q#n`\u000fhp\u001c\u001c\u0018-6\u0015wW\u0017'0,!\\D#s\u0016\"BT:\u000f",
         "\u0014dKz6}\u00134\u000ezRy\u0003q\u0010x>KR7M$c\u001c\u00152Orcp\u0017=\faR",
         "&\u0001A_\u0010@aA\b\ryHz\u0017\u0015X\u0010DC\u0019\u0015H\u0014\"!\u0014\u001a_B['O\u001e\u0004y",
         "1K\u0010\u0013\\\u0011;H\u000e\u001e.\u0010qY\u0002z`\t\u0005NRAC\t\u000f3\u0001Fv\n 8&ae\u0013\u0019EUIl\u0018\u0010-0R~\u001c'\u0016\fs\u001f\u0018g\u001b\u0011FUO\u000055\u007f\\4b\u0019)B\u00118\u001aE\\mK$\u0002\n\u0011`n8\"\u0012U^\u007f\u001ec6\u000by|;48(@~36+UPt\u001ag/*\"E\u001al\u000b\u0017K_\u00173\u001fm]\\\u001f8\n\u0002YKH]H\u0016@N\tgK\bPWu",
         " b\u00149Ue:oK-/l\"vE\fH`&\rZ5Ei4b^\"\u0012\f",
         "\u0014Ql7_\u001c\u0019V#8bI\\D\u001e\n\u0012@J&..^\\\r\u0017\u0005\u0012(^\u000b'\u00022:o\u0012-\u0005\u001cR}\u001bPl\u0017\fH6Xl7)S3\u0012<\u0005\u000et70\u0001\u001d\u0001hK\fa*8\u0013\n!>\u0010\u0019j\nQ\u0002\u0013\u0012E\u0010- oRg7)\u0019o+}\"Ub\u0007\u0019o\u0014U5<(B/P\u0018W^H\u001b\u0002g.X\u0013\u001fY\\",
         "8~Ud\fxuzBk0lh5AWzg;]ueo@\u0019S\u0015xq48IcWbU&rfXl{{&tivT\"$AA_V\u001f}G8Uc)TU;Z4yZyVUo8cPGmK\u0004zWEQ4\u0018xD}tO-\"xWwC\u0001]V{bk' dNBB\u001bUr\u0007Ml}\u007f\u00129Nb*)(",
         "\f(/8J\u001cU1?z-D\u001e\u000779QTev6*G\u001e\u001cpm.\u001c%",
         "\u0018.2uuB\u001cyjf\u000b]\rshvPY\u001eymVqL\u001c\u007f\u000e7pG\u0017n44nW\u000e\u0012",
         "\u001eF.l]\u000f\u0014E0a/\u000e^T\u000f\u001d~\u0000 E5\u0001I\n\u0012\u001b:=N\u0016<)\n8c\u0011.\u0016o0RQ>3\n!c\r\n\u0011+\"f \u001d=*fN\u0017\u000f*k \u0016\u0014\u0019*b\u0002J.9)\u0011et\u0017M\u00052\u0002E\u00065#\"\u0004\u007f2(\u001d\u00156L9\t=4\u0004S0\u001c\u0006(b\u0010-8\u0019\u0016]O\u0000M\u001e14R\t\u000eDS0\u0011[\fH3/U\u000eLx",
         "by%\u000fP_xtz\u001b*H`ri\u001cmX\tif\u001bOIfmqL*]f'j\u000bCGkx~q",
         "\u001c2BE\u0018F\u001d:]/\u0010\u0010\u0006!]U|\u0019\f0ZKC\u0018\u0004/0",
         "5I;sXP0\u001a+~aR3V'f\r`g\u0012w<[74L$:\u0003\rgT5{a\\=V58\u0006YnF8\u0001",
         "\u000b\u0018f t.\u000eKv-M,\r\u0007z5!\u001eZD$cqI\u0000C~k+-\u001cK})M\"\u0003\u0007hk*'P\u0017eR"
      };
      m = var6;
      String[] var7 = new String[113];
      var7[1] = "java/lang/Integer";
      var7[6] = "java/lang/Boolean";
      var7[8] = "java/lang/Void";
      var7[34] = "java/lang/Float";
      var7[36] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Notifications";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Lets you know about what's going on in the chat.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "You";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return " have";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return " has";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "\u0001 popped ";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return " has died after popping ";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "] ";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return " totem.";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return " totems.";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return ".txt";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "Invalid totem pop file path";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "Failed to open totem pop file";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "{name}";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "{totems}";
   }

   public static class VisibilityRule01 implements Predicate {
      private NotificationsModule m$$Pd7Yty49xFGqgBaSB4RZRoBRtRRRhlMsb09auT4v1HGoiB5K0mDiRP6pMyVCmsn6kmhaoTZGPmvzioKlN5sCBoTC91jqIpuBo;

      public VisibilityRule01(NotificationsModule var1) {
         this.m$$Pd7Yty49xFGqgBaSB4RZRoBRtRRRhlMsb09auT4v1HGoiB5K0mDiRP6pMyVCmsn6kmhaoTZGPmvzioKlN5sCBoTC91jqIpuBo = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$Pd7Yty49xFGqgBaSB4RZRoBRtRRRhlMsb09auT4v1HGoiB5K0mDiRP6pMyVCmsn6kmhaoTZGPmvzioKlN5sCBoTC91jqIpuBo.m$$xp1ZuY42L3OubNPa93prDElRPxUlpZYJPntyhlywsrNqclVntxPKeTOzlBNDdZDsKZ3fLsk34skGRsutOXqqgP227ro6Oeb7z;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private NotificationsModule m$$oNEuMpDRhasuBRQb5OkUleaGFwQbkMbly7LW4H3jhXZoPVJ9L8E9uZxXSM8kPWDqDYJW6Ugy7JUaRLRBOfV4c6Tp3YE6lScDq;

      public VisibilityRule02(NotificationsModule var1) {
         this.m$$oNEuMpDRhasuBRQb5OkUleaGFwQbkMbly7LW4H3jhXZoPVJ9L8E9uZxXSM8kPWDqDYJW6Ugy7JUaRLRBOfV4c6Tp3YE6lScDq = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$oNEuMpDRhasuBRQb5OkUleaGFwQbkMbly7LW4H3jhXZoPVJ9L8E9uZxXSM8kPWDqDYJW6Ugy7JUaRLRBOfV4c6Tp3YE6lScDq.m$$xp1ZuY42L3OubNPa93prDElRPxUlpZYJPntyhlywsrNqclVntxPKeTOzlBNDdZDsKZ3fLsk34skGRsutOXqqgP227ro6Oeb7z;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private NotificationsModule m$$xI846hqIWcWmOPtFb3XDA9Zk54jYFTlptptdv8GWZrXvOxjz3H5q0qfzg6hjd4O14PKGDK2Q965fKRLRvQL3P7qjfMAjs0ZOj;

      public VisibilityRule03(NotificationsModule var1) {
         this.m$$xI846hqIWcWmOPtFb3XDA9Zk54jYFTlptptdv8GWZrXvOxjz3H5q0qfzg6hjd4O14PKGDK2Q965fKRLRvQL3P7qjfMAjs0ZOj = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$xI846hqIWcWmOPtFb3XDA9Zk54jYFTlptptdv8GWZrXvOxjz3H5q0qfzg6hjd4O14PKGDK2Q965fKRLRvQL3P7qjfMAjs0ZOj.m$$xp1ZuY42L3OubNPa93prDElRPxUlpZYJPntyhlywsrNqclVntxPKeTOzlBNDdZDsKZ3fLsk34skGRsutOXqqgP227ro6Oeb7z;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private NotificationsModule m$$cF8JusanwazJ4OkPNTyCDvYg6Y45f79inJv5WYbbHq122Gi5k8WByEYTesqKM3kTiN3QnM1bjl5WiYmyG7PPUKfI06U9g5Uv2;

      public VisibilityRule04(NotificationsModule var1) {
         this.m$$cF8JusanwazJ4OkPNTyCDvYg6Y45f79inJv5WYbbHq122Gi5k8WByEYTesqKM3kTiN3QnM1bjl5WiYmyG7PPUKfI06U9g5Uv2 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$cF8JusanwazJ4OkPNTyCDvYg6Y45f79inJv5WYbbHq122Gi5k8WByEYTesqKM3kTiN3QnM1bjl5WiYmyG7PPUKfI06U9g5Uv2.m$$xp1ZuY42L3OubNPa93prDElRPxUlpZYJPntyhlywsrNqclVntxPKeTOzlBNDdZDsKZ3fLsk34skGRsutOXqqgP227ro6Oeb7z;
         if (var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3)) {
            int var5 = 298435390;
            MioType0042 var4 = this.m$$cF8JusanwazJ4OkPNTyCDvYg6Y45f79inJv5WYbbHq122Gi5k8WByEYTesqKM3kTiN3QnM1bjl5WiYmyG7PPUKfI06U9g5Uv2.m$$eDsDyGlqbiOrpJR6pn8oqhmOnUKN2xDkdaKxX7jwX8IJsyLCgMolrpK51SVxxaLhdyiWlHLR01YsCuSRgrdwlzYwe6iaC5vxD;
            if (var4.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var5)) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private NotificationsModule m$$c0bgqXZXTSPHjLqCnOIqUql7NgR6vhS98gMyxHVyv3wSPHShFFPvgttgFOJ7uW9Q05wpFCltCXkhVax9gjQQSZBQrqfAIQBYd;

      public VisibilityRule05(NotificationsModule var1) {
         this.m$$c0bgqXZXTSPHjLqCnOIqUql7NgR6vhS98gMyxHVyv3wSPHShFFPvgttgFOJ7uW9Q05wpFCltCXkhVax9gjQQSZBQrqfAIQBYd = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$c0bgqXZXTSPHjLqCnOIqUql7NgR6vhS98gMyxHVyv3wSPHShFFPvgttgFOJ7uW9Q05wpFCltCXkhVax9gjQQSZBQrqfAIQBYd.m$$xp1ZuY42L3OubNPa93prDElRPxUlpZYJPntyhlywsrNqclVntxPKeTOzlBNDdZDsKZ3fLsk34skGRsutOXqqgP227ro6Oeb7z;
         if (var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3)) {
            int var5 = 298435390;
            MioType0042 var4 = this.m$$c0bgqXZXTSPHjLqCnOIqUql7NgR6vhS98gMyxHVyv3wSPHShFFPvgttgFOJ7uW9Q05wpFCltCXkhVax9gjQQSZBQrqfAIQBYd.m$$eDsDyGlqbiOrpJR6pn8oqhmOnUKN2xDkdaKxX7jwX8IJsyLCgMolrpK51SVxxaLhdyiWlHLR01YsCuSRgrdwlzYwe6iaC5vxD;
            if (var4.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var5)) {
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
      private NotificationsModule m$$YhYx5SIvZyOtxYUyPpzzCOxgXBr4hzkOf3VqbOAyKY235pUpCIAImXi8P3QYtjPlNHbkvGDnnHoGgtpe42ku4DkacogDEBXxm;

      public VisibilityRule06(NotificationsModule var1) {
         this.m$$YhYx5SIvZyOtxYUyPpzzCOxgXBr4hzkOf3VqbOAyKY235pUpCIAImXi8P3QYtjPlNHbkvGDnnHoGgtpe42ku4DkacogDEBXxm = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$YhYx5SIvZyOtxYUyPpzzCOxgXBr4hzkOf3VqbOAyKY235pUpCIAImXi8P3QYtjPlNHbkvGDnnHoGgtpe42ku4DkacogDEBXxm.m$$xp1ZuY42L3OubNPa93prDElRPxUlpZYJPntyhlywsrNqclVntxPKeTOzlBNDdZDsKZ3fLsk34skGRsutOXqqgP227ro6Oeb7z;
         if (var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3)) {
            int var5 = 298435390;
            MioType0042 var4 = this.m$$YhYx5SIvZyOtxYUyPpzzCOxgXBr4hzkOf3VqbOAyKY235pUpCIAImXi8P3QYtjPlNHbkvGDnnHoGgtpe42ku4DkacogDEBXxm.m$$eDsDyGlqbiOrpJR6pn8oqhmOnUKN2xDkdaKxX7jwX8IJsyLCgMolrpK51SVxxaLhdyiWlHLR01YsCuSRgrdwlzYwe6iaC5vxD;
            if (var4.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var5)) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private NotificationsModule m$$s4NzyFheQc6qVh3UDA1bhhwopVUo4uy0AWF3txwOBWstp2dZm4EOAw2RFIgTy5YViKLMdkhXhMYOapYhOeHEMes44UWHqvuel;

      public VisibilityRule07(NotificationsModule var1) {
         this.m$$s4NzyFheQc6qVh3UDA1bhhwopVUo4uy0AWF3txwOBWstp2dZm4EOAw2RFIgTy5YViKLMdkhXhMYOapYhOeHEMes44UWHqvuel = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$s4NzyFheQc6qVh3UDA1bhhwopVUo4uy0AWF3txwOBWstp2dZm4EOAw2RFIgTy5YViKLMdkhXhMYOapYhOeHEMes44UWHqvuel.m$$xp1ZuY42L3OubNPa93prDElRPxUlpZYJPntyhlywsrNqclVntxPKeTOzlBNDdZDsKZ3fLsk34skGRsutOXqqgP227ro6Oeb7z;
         if (var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3)) {
            int var5 = 298435390;
            MioType0042 var4 = this.m$$s4NzyFheQc6qVh3UDA1bhhwopVUo4uy0AWF3txwOBWstp2dZm4EOAw2RFIgTy5YViKLMdkhXhMYOapYhOeHEMes44UWHqvuel.m$$eDsDyGlqbiOrpJR6pn8oqhmOnUKN2xDkdaKxX7jwX8IJsyLCgMolrpK51SVxxaLhdyiWlHLR01YsCuSRgrdwlzYwe6iaC5vxD;
            if (var4.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var5)) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
