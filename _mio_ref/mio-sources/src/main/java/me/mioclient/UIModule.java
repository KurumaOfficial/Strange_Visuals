package me.mioclient;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.util.crash.CrashException;

public final class UIModule extends Module {
   public static UIModule m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc;
   private final AtomicBoolean m$$9CnkreJFef5tvThzGF3b78m0KqG2FuaMLVRE6b3UfDYtvX5lFByt3YIdywZtfjhgg1y2bwO2tjLKQDilNKxpyYglhvY1WgyKQ = new AtomicBoolean(false);
   private MioType0042 m$$vbEnaBNHzM9C79PWV3HKSGDHgeUNuYbNkPqB7F16Swuoh31eJgNkGA9bRn4IREjSD81SxHGuCYQrdk4toSqoaVok5A1RZSeCg;
   public MioType0042 m$$CtQsc8s1BFe8kaaNNebJJ7gvNRcnxIjBqF0jgIdmCnltrzlGDXOADnL2P7VI9nd5lKwEvj5tgqzIEhf9ED710UOS3yoWYAJsz;
   public MioType0042 m$$MMLVyy2cCmbOks9x7F9uyMiqWXKBSJGgeXFo9WqNkq7XqQ7WUkPdspTfLZWSC6ouHWKnKI9TesILYXNNymVD5Hu3MOzU7Bgvb;
   public MioType0042 m$$iZou0G61q9RgxYndTwyocawGz4P07jfF7yhblI6uOQuFIq6guduNl1sVa3Rpp0Czi4hhLG8IhKow3ithFBJodJoPdMmGLrxh8;
   public MioType0042 m$$dP21hgxD25aHXaeygZzwD82BLpHKmvqptC3IEMfBKQkvkoEMeRCuVoOyY7fBn1PuaYlSoOYBgACGYDrIaCXlIslSutX8UBCuc;
   public MioType0042 m$$AZwfCB4iNtYvfxrVhjtWJBw9cfnutArLvacFdpSNbjSLmIoh4sNPs8IzysGud4mUCa2yO0W0izseJ9BiM27LPIwNjRvJgvwvc;
   public MioType0042 m$$XazyC52cxQuLeailsu15ywkUm1YWgD37a64jGhNGdWp1ryxW43xconGjOTz4MCIc23egvmAHs4H1N0sSu1sn5RTXEhM5uNYJS;
   public MioType0042 m$$C46XRbNWDIcycyEn0eSsHnsh302ogfD3T26DuRThxHliTXtBCq70TMuwwSjjrvebZXv05XZlY45OmLaRBirBIZkXm9G99N6OM;
   public MioType0042 m$$F49ynaHbVenyF0ReXEoWQVR6Cf3anWcn6vGKRDMqd67YFfbrAl0xsguilPUPnBbZiLduqTQoyTXgi681euYhWPR3cVwRURQZR;
   public MioType0042 m$$p27EK1tPvKsXMC4Lf6knSp35EMRb20amzwkBgG0wed83b88w2OppPTURRV3osZ0Na1GMjiTPnftcfUBc0TOL3byM8uIg6tBO0;
   public MioType0042 m$$nrFAh2vtIJ46VMdzZ2dniensEi7zJMEMle2vkD0D8rftk3zWqrpZ0PthIefwTgiHS2qEQDBBGnvAdGmYK0HfWFcHVQEd7qYKH;
   public MioType0042 m$$Cht9zY3xVkEoV6bQUgIVfSajY3otPSwO3665JcgkDPRLJ8bqehpVDgsn81PbqkH8RTjs2ka6UAOWgtoDzsTyOFdI9ob5YKCsq;
   public MioType0042 m$$RWn5owhCtYv3K8wuH3WDYVYZ5zTDBDBZFha1rULCSfVhP8i185F6rPbDEH9P8Ol03bfNscJ9PKFOtcgwkGVBScEmj7JXT0tSA;
   public MioType0042 m$$mtzdq1gl9MHnQG6kKXUqiA1mfbDsa3JtiWaV0oKBS2zznUHxhbBffjpTCamy6pwxCYKjEdejGlRGFwNzYWErHnyDL3a9xLBTa;
   public MioType0042 m$$eQJmfmEOnN0EdJnkKhZ8D7R5ciyMoxoXFWD1jUxHJnn1ziYjaZl1vAn2aoAebZ2jR2bL4g3jPcK9umVIAJb5fhTRLlVltfFvd;
   public MioType0042 m$$U0WmPd9SM5HyVKvlH63RjIqcTqzLf1gCYQYatGUcdvJyzCKPhB9VmnM9p6PHJDYdHPkHW9bWk3bu41IRXbiI2vwL9mxQic6Pq;
   public MioType0042 m$$9SSAAiwBQxpO0MZbAvVI0yxFn3XJ1qgBriaEDqcVebnPCzHCeEKJ82sb8mQIR5cXBrU1VhJImoann8XBN4ReqJlIp6pyAtoAH;
   public MioType0042 m$$KfjXeJ0oTj3y0Q3gprhODpRar747o2M9LxtWCzx2PjiG9gecx2wS26AJDktPGMHZgIv84UZZcQsQg5KNMy0ye0oEYvv1xoTDo;
   public MioType0042 m$$dnLveawcKhaEI95znJwr1kJzpRzHbvNTLAydhyqtol4bh29L4AAcUMHuULlT3x7k06fRdXBT6AWeSHXvGZewEzeCgdOiqq21J;
   public MioType0042 m$$UGwwdmpkTgu9AfaayCje7CKSW2dakz4tFdJ9EsFjNAFfsKKV9gSGad0jedj4lQAejwzUQnt8xgfJSCghBIVbzqWtEyCVTEP5i;
   public MioType0042 m$$PCNPmoqMa8BcRkh1bg24pMgaUFIePQbHTEHfscwqkiJzUx1VB0dYlPIWI5Fbu0GcROBMoQ9AvOch08sSsmpvLJoN3Rs2d2lHB;
   public MioType0042 m$$O0i7xXNoBSIaCvSoULqbubA37OGO1MFWEt9qUQ8SQmnNbfr6DyLwX84YuChzj5z4YeE7xOCAuNwsrFAgxHBPFBfqEWhXMPPLn;
   public MioType0042 m$$msujxkBP2PtBwq6wvQiHWqknIEowaatPsk1194WLQc1XWrsUZdMOrY31RfHBCBGhJgJRTVJUwd8F0ZYQH8SWipUhOWH9aQgVe;
   public MioType0042 m$$uUtYNCUDiIp0QYAfPxsyoJr0SndvLweyv0Zbg1YZrNTyu1AqbcX8ht4CwP966VBgZ5WWR5joE8acXN4d67mtwY9DpC82tezZp;
   public MioType0042 m$$RYSGf3J2QhsEY2v05c3RkA0F2dGypOIdCH0ITAWYSs3oMysWn5bSRXqywEkD7mLiOX7nICZrW75RXPV4VWh9TOUyN6ogGXySR;
   public MioType0042 m$$HcUJb2QJFNBYVWJPlMIGBCoV71aHnJfox4NbExzaffHb0S4v33tdhKfhNz45SVWK4j4XZi0AZMkboGiz55OJN6VymJZD7zFgb;
   public MioType0042 m$$TsD0LOyYabeNz90fys330RDlNQGWMu1CGu2jg76YIHHFEpo2LqNPzN5st2zQdTbzC4la4nnpyWu6N4AvAy9U90FrOMEhh8zJa;
   public MioType0042 m$$1zkPhYFmrOnDOKopmLxLl7iGgqjDu9A9fj9gty1bNAFBT4CLt0ViUGUeo3TXAtmQUKiy0WKoBmz8VDOCjnyblTR1h4ZXugsru;
   private MioType0042 m$$wYSX7h0ODqtiFZPYafucA95zvDvcRagM161nZDbZYgeTscuu5aa9BI1C3i44YzQpddMcFL3xz7JlcXDJvpeDn0qWSiucNJvvC;
   public MioType0042 m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut;
   public MioType0042 m$$g2LUVUXShykNZIMNc1D6jpEQDqVAq7Rtw8mSHA9zwSrAI5DlDzHtLukqc8gYrbE0yDfSW08qYq0sh6FqufurTBFAmWtgcp9lO;
   public MioType0042 m$$VDAI556y846i4AmfBHXw11F5h1qsAzmzSPOUFgMycbbFjpbbqMZkUBUB6NW2ZzFIKrtpREc8yp4UDHUzlGfrzIF9x6P1pMjML;
   public MioType0042 m$$dtTa3kMDCVPvFcNcpSPNHuczU3QhmlrNOkXxeFTAow7xOagyjpdjOqrBjjVuFaf50zeR1NVpOWPQGRK4FIXJgwlokQKszGAfn;
   public MioType0042 m$$q93G2NeivRN2txoZXFaCAVsCREIr1dcFWJGbpVQlDbhQUvLyEAwL6hQgRFHFY985DqON8br0iVHVvFTCUwq52Qnar1pccmH0z;
   public MioType0042 m$$q0yhVv5ALWDCFlE5Hf6EEXUO8sEA5EFH6wo2R1bgnBoWTbhBUbCKNFtRYlu7K8kJcl4QVLn6HlI4WWZXZX5Hx7SwTag9hR6rC;

   public UIModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.CLIENT);
      UIModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      Class<UIModule> var3 = UIModule.class;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3);
      int var5 = 1602146951;
      UIModule var4 = this;
      var4.ignoreState(var5);
      int var8 = 11325847;
      boolean var7 = false;
      UIModule var6 = this;
      var6.setDrawn(var7, var8);
      Function<Keybind, Keybind> var10001 = var0 -> {
         short var2x = 344;
         Keybind var1x = var0;
         return var1x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2x);
      };
      int var11 = -1386210521;
      Function<Keybind, Keybind> lambdaLocal10 = var10001;
      UIModule var9 = this;
      var9.modifyKeybind(lambdaLocal10, var11);
      m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc = this;
      MioType0042 var10000 = this.m$$AZwfCB4iNtYvfxrVhjtWJBw9cfnutArLvacFdpSNbjSLmIoh4sNPs8IzysGud4mUCa2yO0W0izseJ9BiM27LPIwNjRvJgvwvc;
      Runnable var13 = () -> {
         if (!MioClient.m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr
            .m$$R56i3wdPw9gvzcxJhdkbfNKN8VNryTiCzzBcxzNcchJDlsFhn7vgVtJnvSYMsuInRYyc7OODoFKLbJOCzHRitx9UQD6qH3fos(1260403538)) {
            ArrayList var10000x = MioClient.m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr
               .m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(551646330);
            Predicate<MioType0051> lambdaLocal2 = var0 -> var0.getName().equals(recoveredText$12());
            ArrayList var1x = var10000x;
            var1x.removeIf(lambdaLocal2);
            MioType0042 var3x = this.m$$AZwfCB4iNtYvfxrVhjtWJBw9cfnutArLvacFdpSNbjSLmIoh4sNPs8IzysGud4mUCa2yO0W0izseJ9BiM27LPIwNjRvJgvwvc;
            Boolean var4x = (Boolean)var3x.getValue();
            if (var4x) {
               MioClient.m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr
                  .m$$kPR15y4UjAddISfOUsLK6C1L6iVsPs0u6u67ixmgYWpBfRXheTyfubfLdafzbFRiji7Qr2pqS6dHaW3uHmwsNmsnEhud7dwMg(-438093888);
            }
         }
      };
      MioType0042 var12 = var10000;
      var12.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var13);
      var10000 = this.m$$vbEnaBNHzM9C79PWV3HKSGDHgeUNuYbNkPqB7F16Swuoh31eJgNkGA9bRn4IREjSD81SxHGuCYQrdk4toSqoaVok5A1RZSeCg;
      Runnable var15 = () -> {
         MioType0042 var1x = this.m$$vbEnaBNHzM9C79PWV3HKSGDHgeUNuYbNkPqB7F16Swuoh31eJgNkGA9bRn4IREjSD81SxHGuCYQrdk4toSqoaVok5A1RZSeCg;
         Boolean var2x = (Boolean)var1x.getValue();
         if (!var2x) {
            MioType0042 var10000x = this.m$$vbEnaBNHzM9C79PWV3HKSGDHgeUNuYbNkPqB7F16Swuoh31eJgNkGA9bRn4IREjSD81SxHGuCYQrdk4toSqoaVok5A1RZSeCg;
            boolean var3x = true;
            Boolean var5x = var3x;
            MioType0042 var4x = var10000x;
            var4x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5x);
            if (MioClient.m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr != null) {
               int var6x = -264121043;
               MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(var6x)
                  .m$$nCMd0aZbWkWOfuars6o9wi1OogxB5bOuObKkHscuF0jfMP0012cJO4TY9XbrfktXImITpdN18fXnTarMKniqjCZLKWbljVNtU(-610395540);
            }
         }
      };
      MioType0042 var14 = var10000;
      var14.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var15);
      var10000 = this.m$$CtQsc8s1BFe8kaaNNebJJ7gvNRcnxIjBqF0jgIdmCnltrzlGDXOADnL2P7VI9nd5lKwEvj5tgqzIEhf9ED710UOS3yoWYAJsz;
      Runnable var17 = () -> {
         boolean var2x = true;
         AtomicBoolean var1x = this.m$$9CnkreJFef5tvThzGF3b78m0KqG2FuaMLVRE6b3UfDYtvX5lFByt3YIdywZtfjhgg1y2bwO2tjLKQDilNKxpyYglhvY1WgyKQ;
         var1x.set(var2x);
      };
      MioType0042 var16 = var10000;
      var16.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var17);
      var10000 = this.m$$C46XRbNWDIcycyEn0eSsHnsh302ogfD3T26DuRThxHliTXtBCq70TMuwwSjjrvebZXv05XZlY45OmLaRBirBIZkXm9G99N6OM;
      Runnable var19 = () -> {
         MioType1088 var10000x = MioClient.m$$j35BCGx0n9z1zfwMPxtSIXyBKGMzWVqehts7hnixhakgOWNgxkcDo5dzGLI4P1fk7XHULOXTmO5dsw1d2soKKQSWzvGqGjEYq;
         MioType0042 var1x = this.m$$C46XRbNWDIcycyEn0eSsHnsh302ogfD3T26DuRThxHliTXtBCq70TMuwwSjjrvebZXv05XZlY45OmLaRBirBIZkXm9G99N6OM;
         UIModule.MioEnum0938 var2x = (UIModule.MioEnum0938)var1x.getValue();
         InputStream var4x = var2x.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0();
         MioType1088 var3x = var10000x;
         var3x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4x);
         MioType0042 var5x = this.m$$C46XRbNWDIcycyEn0eSsHnsh302ogfD3T26DuRThxHliTXtBCq70TMuwwSjjrvebZXv05XZlY45OmLaRBirBIZkXm9G99N6OM;
         if (var5x.getValue() == UIModule.MioEnum0938.CHINESE) {
            FontsModule var6x = FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag;
            if (var6x.isToggled()) {
               MioType0042 var7x = FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag.m$$yjCaNuBxIPNj7Yv8pUPcZHc7dqqK2ZrSVTQWEXqrFd6nVdHC0CVX9HHI7tUbRkV830969P39i2HNBH1L5icNQRdWdhMIPFyDm;
               Boolean var8x = (Boolean)var7x.getValue();
               if (!var8x) {
                  MioType0042 var15x = FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag.m$$yjCaNuBxIPNj7Yv8pUPcZHc7dqqK2ZrSVTQWEXqrFd6nVdHC0CVX9HHI7tUbRkV830969P39i2HNBH1L5icNQRdWdhMIPFyDm;
                  boolean var9x = true;
                  Boolean var11x = var9x;
                  MioType0042 var10x = var15x;
                  var10x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var11x);
               } else {
                  int var14x = -92325548;
                  boolean var13x = false;
                  FontsModule var12x = FontsModule.m$$Vqs64G6FFwZND0qalTfCrtywXfACVzzlRm03L8upbVgXZeNNvyqL2jNkIGryaf97UzodqAVRone4b0ybtx8DsJPJ2VJTC4Kag;
                  var12x.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var13x, var14x);
               }
            }
         }
      };
      MioType0042 var18 = var10000;
      var18.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var19);
      var10000 = this.m$$KfjXeJ0oTj3y0Q3gprhODpRar747o2M9LxtWCzx2PjiG9gecx2wS26AJDktPGMHZgIv84UZZcQsQg5KNMy0ye0oEYvv1xoTDo;
      String var74 = recoveredText$2();
      int var22 = 1473752668;
      String var21 = var74;
      MioType0042 var20 = var10000;
      var20.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var21, var22);
      var10000 = this.m$$dnLveawcKhaEI95znJwr1kJzpRzHbvNTLAydhyqtol4bh29L4AAcUMHuULlT3x7k06fRdXBT6AWeSHXvGZewEzeCgdOiqq21J;
      String var75 = recoveredText$3();
      int var25 = 1473752668;
      String var24 = var75;
      MioType0042 var23 = var10000;
      var23.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var24, var25);
      var10000 = this.m$$PCNPmoqMa8BcRkh1bg24pMgaUFIePQbHTEHfscwqkiJzUx1VB0dYlPIWI5Fbu0GcROBMoQ9AvOch08sSsmpvLJoN3Rs2d2lHB;
      String var76 = recoveredText$4();
      int var28 = 1473752668;
      String var27 = var76;
      MioType0042 var26 = var10000;
      var26.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var27, var28);
      var10000 = this.m$$O0i7xXNoBSIaCvSoULqbubA37OGO1MFWEt9qUQ8SQmnNbfr6DyLwX84YuChzj5z4YeE7xOCAuNwsrFAgxHBPFBfqEWhXMPPLn;
      String var77 = recoveredText$5();
      int var31 = 1473752668;
      String var30 = var77;
      MioType0042 var29 = var10000;
      var29.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var30, var31);
      var10000 = this.m$$uUtYNCUDiIp0QYAfPxsyoJr0SndvLweyv0Zbg1YZrNTyu1AqbcX8ht4CwP966VBgZ5WWR5joE8acXN4d67mtwY9DpC82tezZp;
      String var78 = recoveredText$6();
      int var34 = 1473752668;
      String var33 = var78;
      MioType0042 var32 = var10000;
      var32.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var33, var34);
      var10000 = this.m$$RYSGf3J2QhsEY2v05c3RkA0F2dGypOIdCH0ITAWYSs3oMysWn5bSRXqywEkD7mLiOX7nICZrW75RXPV4VWh9TOUyN6ogGXySR;
      String var79 = recoveredText$7();
      int var37 = 1473752668;
      String var36 = var79;
      MioType0042 var35 = var10000;
      var35.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var36, var37);
      var10000 = this.m$$g2LUVUXShykNZIMNc1D6jpEQDqVAq7Rtw8mSHA9zwSrAI5DlDzHtLukqc8gYrbE0yDfSW08qYq0sh6FqufurTBFAmWtgcp9lO;
      String var80 = recoveredText$8();
      int var40 = 1473752668;
      String var39 = var80;
      MioType0042 var38 = var10000;
      var38.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var39, var40);
      var10000 = this.m$$VDAI556y846i4AmfBHXw11F5h1qsAzmzSPOUFgMycbbFjpbbqMZkUBUB6NW2ZzFIKrtpREc8yp4UDHUzlGfrzIF9x6P1pMjML;
      String var81 = recoveredText$9();
      int var43 = 1473752668;
      String var42 = var81;
      MioType0042 var41 = var10000;
      var41.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var42, var43);
      var10000 = this.m$$dtTa3kMDCVPvFcNcpSPNHuczU3QhmlrNOkXxeFTAow7xOagyjpdjOqrBjjVuFaf50zeR1NVpOWPQGRK4FIXJgwlokQKszGAfn;
      String var82 = recoveredText$10();
      int var46 = 1473752668;
      String var45 = var82;
      MioType0042 var44 = var10000;
      var44.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var45, var46);
      var10000 = this.m$$q0yhVv5ALWDCFlE5Hf6EEXUO8sEA5EFH6wo2R1bgnBoWTbhBUbCKNFtRYlu7K8kJcl4QVLn6HlI4WWZXZX5Hx7SwTag9hR6rC;
      String var83 = recoveredText$11();
      int var49 = 1473752668;
      String var48 = var83;
      MioType0042 var47 = var10000;
      var47.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var48, var49);
      MioEnum1383 var72 = MioEnum1383.WINTER;
      LocalDate var50 = LocalDate.now();
      int var52 = var50.getMonthValue();
      MioEnum1383 var51 = var72;
      if (!var51.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var52)) {
         var10000 = this.m$$dP21hgxD25aHXaeygZzwD82BLpHKmvqptC3IEMfBKQkvkoEMeRCuVoOyY7fBn1PuaYlSoOYBgACGYDrIaCXlIslSutX8UBCuc;
         boolean var53 = false;
         Boolean var55 = var53;
         MioType0042 var54 = var10000;
         var54.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var55);
         int var58 = -450665252;
         MioType0042 var57 = this.m$$dP21hgxD25aHXaeygZzwD82BLpHKmvqptC3IEMfBKQkvkoEMeRCuVoOyY7fBn1PuaYlSoOYBgACGYDrIaCXlIslSutX8UBCuc;
         UIModule var56 = this;
         var56.unregister(var57, var58);
      }
   }

   @Override
   public void onEnable() {
      UIModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()
         && !(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof MioType1029)) {
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof ChatScreen) {
            MioType0530 var10000 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
            Runnable var10001 = () -> {
               int var0 = -264121043;
               MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(var0)
                  .m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx(-290857686);
            };
            byte var4 = 0;
            Runnable var3 = var10001;
            MioType0530 var2 = var10000;
            var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
         } else {
            int var5 = -264121043;
            MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(var5)
               .m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx(-290857686);
         }
      }
   }

   @Override
   public void onDisable() {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof MioType1029) {
         int var1 = -264121043;
         MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(var1)
            .m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      if (!(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof MioType0380)) {
         UIModule var2 = this;
         var2.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0755 var1) {
      int var3 = 1324550072;
      byte var2 = 0;
      if (!MioType1213.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var2, var3)) {
         AtomicBoolean var4 = this.m$$9CnkreJFef5tvThzGF3b78m0KqG2FuaMLVRE6b3UfDYtvX5lFByt3YIdywZtfjhgg1y2bwO2tjLKQDilNKxpyYglhvY1WgyKQ;
         if (var4.get()) {
            int var5 = -264121043;
            MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(var5)
               .m$$nCMd0aZbWkWOfuars6o9wi1OogxB5bOuObKkHscuF0jfMP0012cJO4TY9XbrfktXImITpdN18fXnTarMKniqjCZLKWbljVNtU(-610395540);
            MioType0042 var10000 = this.m$$vbEnaBNHzM9C79PWV3HKSGDHgeUNuYbNkPqB7F16Swuoh31eJgNkGA9bRn4IREjSD81SxHGuCYQrdk4toSqoaVok5A1RZSeCg;
            boolean var6 = true;
            Boolean var8 = var6;
            MioType0042 var7 = var10000;
            var7.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var8);
            boolean var10 = false;
            AtomicBoolean var9 = this.m$$9CnkreJFef5tvThzGF3b78m0KqG2FuaMLVRE6b3UfDYtvX5lFByt3YIdywZtfjhgg1y2bwO2tjLKQDilNKxpyYglhvY1WgyKQ;
            var9.set(var10);
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof DisconnectS2CPacket) {
         UIModule var3 = this;
         var3.disable();
      }
   }

   @MioContract0703
   private static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0755 var0) {
      if (!(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof MioType0380)) {
         MioEnum0743 var1 = MioEnum0743.STANDARD;
         var1.m$$kAQQ2cdj1ufA4OuMQRnJ0PYHc6QGIV5fotvB7vQQclRf1sk9iDGt1ZMZY719GCVrNzaHwo9QumxMPDjJhHjnuSq2yauNHrArx();
      }
   }

   @Override
   public Keybind getKeybind() {
      Keybind var1 = super.getKeybind();
      int var3 = -789644938;
      Keybind var2 = var1;
      if (var2.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var3) != Keybind.MioEnum1293.TOGGLE) {
         Keybind.MioEnum1293 var5 = Keybind.MioEnum1293.TOGGLE;
         Keybind var4 = var1;
         var1 = var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
         int var8 = 1900125258;
         Keybind var7 = var1;
         UIModule var6 = this;
         var6.setKeybind(var7, var8);
      }

      return var1;
   }

   public float m$$TQSN0mIoVdP08TRQ6yb8Fu4qMB8TmT83lFnTGssFzrR2sFt5buODrihNSdXNkFYpa7E3wQD1EynUIohnuWNoEwyIMVJ1IEcC9(int var1) {
      MioType0042 var2 = this.m$$MMLVyy2cCmbOks9x7F9uyMiqWXKBSJGgeXFo9WqNkq7XqQ7WUkPdspTfLZWSC6ouHWKnKI9TesILYXNNymVD5Hu3MOzU7Bgvb;
      Float var3 = (Float)var2.getValue();
      return var3;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "UI";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Displays the client's click gui.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "HoverSound";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "HoverVolume";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "LeftClickSound";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "LeftClickVolume";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "RightClickSound";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "RightClickVolume";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "BgColor";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "BgButton";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "BgEnabled";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "GradientColor";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "Game";
   }

   public enum MioEnum0938 implements MioContract1193 {
      ENGLISH("English", () -> {
         String var0 = recoveredText$2();
         return m$$oD6N2vPiO2PgKUzmcOsVdbZ0E8bFU3QT8PGakmziHYDKNqO5DKNz7dd712BU8dLDoazWFIl9p1zujdROLzBVthMg5ZDT9sSuV(var0);
      }),
      CHINESE("Chinese", () -> {
         String var0 = recoveredText$1();
         return m$$oD6N2vPiO2PgKUzmcOsVdbZ0E8bFU3QT8PGakmziHYDKNqO5DKNz7dd712BU8dLDoazWFIl9p1zujdROLzBVthMg5ZDT9sSuV(var0);
      });

      private final String m$$TXy8j4A4QjYfPLOaASiICQt7iWvBvwzMMTjGLDnj01YVmbHFjJKWar0D3cW02F4AiIZfWs4bbFoYUq38AUX88NEVd7xxRQ5Ty;
      private final Supplier<InputStream> m$$akz5QYkGIZO7ljGAS6MVWogMH1IRlwKsLUQaPMjHbEkMApkyrjQ0H1cpJJoeCfosMIQgZp7qg7lY5RJw67KoWnD6yTDBrbgwx;

      MioEnum0938(String var3, Supplier<InputStream> var4) {
         this.m$$TXy8j4A4QjYfPLOaASiICQt7iWvBvwzMMTjGLDnj01YVmbHFjJKWar0D3cW02F4AiIZfWs4bbFoYUq38AUX88NEVd7xxRQ5Ty = var3;
         this.m$$akz5QYkGIZO7ljGAS6MVWogMH1IRlwKsLUQaPMjHbEkMApkyrjQ0H1cpJJoeCfosMIQgZp7qg7lY5RJw67KoWnD6yTDBrbgwx = var4;
      }

      @Override
      public String getName() {
         return this.m$$TXy8j4A4QjYfPLOaASiICQt7iWvBvwzMMTjGLDnj01YVmbHFjJKWar0D3cW02F4AiIZfWs4bbFoYUq38AUX88NEVd7xxRQ5Ty;
      }

      public InputStream m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0() {
         Supplier var1 = this.m$$akz5QYkGIZO7ljGAS6MVWogMH1IRlwKsLUQaPMjHbEkMApkyrjQ0H1cpJJoeCfosMIQgZp7qg7lY5RJw67KoWnD6yTDBrbgwx;
         return (InputStream)var1.get();
      }

      private static InputStream m$$oD6N2vPiO2PgKUzmcOsVdbZ0E8bFU3QT8PGakmziHYDKNqO5DKNz7dd712BU8dLDoazWFIl9p1zujdROLzBVthMg5ZDT9sSuV(String var0) {
         String var10001 = recoveredText$0();
         Object[] var2 = new Object[]{var0};
         String var1 = var10001;
         String var4 = var1.formatted(var2);
         Class<MioType0836> var3 = MioType0836.class;
         return var3.getResourceAsStream(var4);
      }

      // $VF: synthetic method
      private static UIModule.MioEnum0938[] m$$Glukr8qujVPaySBHChCuRdZerNOi68zICRxy7EmaW1fwBtp1YYuzxhMSCexmhMJJ1HkcccJm6taCEvWyKVCjgzR7qquj5iSwb() {
         return new UIModule.MioEnum0938[]{ENGLISH, CHINESE};
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "/assets/mio/lang/%s.ini";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return "zh_cn";
      }

      // $VF: synthetic method
      private static String recoveredText$2() {
         return "en_us";
      }
   }

   public enum MioEnum0939 implements MioContract1193 {
      PLAIN("Plain"),
      SLIM("Slim");

      private final String m$$R6bah4h6qLha3mMDxFPoyDwFNz9vf2OHSSvaNvAdCO5Ri6KP6pC3ithJTqewH9KYAH6OzIaSZebP2BzZ1LrM9gGnvuMuAtpUG;
      private static final long a = recoveredEnumSeedValue();

      MioEnum0939(String var3) {
         this.m$$R6bah4h6qLha3mMDxFPoyDwFNz9vf2OHSSvaNvAdCO5Ri6KP6pC3ithJTqewH9KYAH6OzIaSZebP2BzZ1LrM9gGnvuMuAtpUG = var3;
      }

      @Override
      public String getName() {
         return this.m$$R6bah4h6qLha3mMDxFPoyDwFNz9vf2OHSSvaNvAdCO5Ri6KP6pC3ithJTqewH9KYAH6OzIaSZebP2BzZ1LrM9gGnvuMuAtpUG;
      }

      public int m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() {
         return this == SLIM ? 3 : 4;
      }

      public int m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo() {
         return this == SLIM ? 4 : (int)a;
      }

      // $VF: synthetic method
      private static UIModule.MioEnum0939[] m$$1s0WZQQfIQlQC1qkENqiF46YG7rAyrgHXwX8RlrdUhNIolWlpPXuFoPFjv5UAmlAirSoHVVnFOO6v05j5QWBfEsPRN3KTouMV() {
         return new UIModule.MioEnum0939[]{PLAIN, SLIM};
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   
   private static long recoveredEnumSeedValue() { return -3368152231567163385L; }
}

   public static class VisibilityRule01 implements Predicate {
      private UIModule m$$z4224wMNszCZIqxSfly2epdDQHBztCZECuDSO4jNf5a4Yzrc3KY5x3ZPXAKE5YB4oUSI9Fy3dKNmkzbm2aNQNUeOQrIGE6ZNY;

      public VisibilityRule01(UIModule var1) {
         this.m$$z4224wMNszCZIqxSfly2epdDQHBztCZECuDSO4jNf5a4Yzrc3KY5x3ZPXAKE5YB4oUSI9Fy3dKNmkzbm2aNQNUeOQrIGE6ZNY = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$z4224wMNszCZIqxSfly2epdDQHBztCZECuDSO4jNf5a4Yzrc3KY5x3ZPXAKE5YB4oUSI9Fy3dKNmkzbm2aNQNUeOQrIGE6ZNY.m$$p27EK1tPvKsXMC4Lf6knSp35EMRb20amzwkBgG0wed83b88w2OppPTURRV3osZ0Na1GMjiTPnftcfUBc0TOL3byM8uIg6tBO0;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private UIModule m$$JBTxQVZ3DDt7mU8saTvMiIOSwjotB09GUZMD1WQox8lKneVrsmphaS4dkTcBgrBSCdl2BJgkUCCdWoNQPDOg14okRo04A0AQl;

      public VisibilityRule02(UIModule var1) {
         this.m$$JBTxQVZ3DDt7mU8saTvMiIOSwjotB09GUZMD1WQox8lKneVrsmphaS4dkTcBgrBSCdl2BJgkUCCdWoNQPDOg14okRo04A0AQl = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$JBTxQVZ3DDt7mU8saTvMiIOSwjotB09GUZMD1WQox8lKneVrsmphaS4dkTcBgrBSCdl2BJgkUCCdWoNQPDOg14okRo04A0AQl.m$$p27EK1tPvKsXMC4Lf6knSp35EMRb20amzwkBgG0wed83b88w2OppPTURRV3osZ0Na1GMjiTPnftcfUBc0TOL3byM8uIg6tBO0;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private UIModule m$$6L9IJ6orOgFhRtEoK3ST7CaXGeTVWklqexKgUgXF09jk2b0ZVHRVMtXGlYVbgzuDZSlRkkXqLRJA8KnXjXu82BmYD4YsRVSV4;

      public VisibilityRule03(UIModule var1) {
         this.m$$6L9IJ6orOgFhRtEoK3ST7CaXGeTVWklqexKgUgXF09jk2b0ZVHRVMtXGlYVbgzuDZSlRkkXqLRJA8KnXjXu82BmYD4YsRVSV4 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$6L9IJ6orOgFhRtEoK3ST7CaXGeTVWklqexKgUgXF09jk2b0ZVHRVMtXGlYVbgzuDZSlRkkXqLRJA8KnXjXu82BmYD4YsRVSV4.m$$p27EK1tPvKsXMC4Lf6knSp35EMRb20amzwkBgG0wed83b88w2OppPTURRV3osZ0Na1GMjiTPnftcfUBc0TOL3byM8uIg6tBO0;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private UIModule m$$UZuMzTKF5jhYhhNi8Lq27IEkOTReD2IPMZXU8F0T6Agt9dr0NQ8EfyPv3dQ3XLcCVU4DJoITDuVSnEFGyDsNomkLov0cs5qa1;

      public VisibilityRule04(UIModule var1) {
         this.m$$UZuMzTKF5jhYhhNi8Lq27IEkOTReD2IPMZXU8F0T6Agt9dr0NQ8EfyPv3dQ3XLcCVU4DJoITDuVSnEFGyDsNomkLov0cs5qa1 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$UZuMzTKF5jhYhhNi8Lq27IEkOTReD2IPMZXU8F0T6Agt9dr0NQ8EfyPv3dQ3XLcCVU4DJoITDuVSnEFGyDsNomkLov0cs5qa1.m$$U0WmPd9SM5HyVKvlH63RjIqcTqzLf1gCYQYatGUcdvJyzCKPhB9VmnM9p6PHJDYdHPkHW9bWk3bu41IRXbiI2vwL9mxQic6Pq;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private UIModule m$$mGPEorZOwsHhs3f754CFaNMVGplSK9Z8CtHU5znjZhUe9cDI8Qr6t1RL0ZQXv47CErRbc1zbCPqfKWJDYFrlXr9lk9zsIhuCR;

      public VisibilityRule05(UIModule var1) {
         this.m$$mGPEorZOwsHhs3f754CFaNMVGplSK9Z8CtHU5znjZhUe9cDI8Qr6t1RL0ZQXv47CErRbc1zbCPqfKWJDYFrlXr9lk9zsIhuCR = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$mGPEorZOwsHhs3f754CFaNMVGplSK9Z8CtHU5znjZhUe9cDI8Qr6t1RL0ZQXv47CErRbc1zbCPqfKWJDYFrlXr9lk9zsIhuCR.m$$U0WmPd9SM5HyVKvlH63RjIqcTqzLf1gCYQYatGUcdvJyzCKPhB9VmnM9p6PHJDYdHPkHW9bWk3bu41IRXbiI2vwL9mxQic6Pq;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private UIModule m$$FP10CjGquSrlhc7VDuPdw3S2AIbiDuYlB78jgrLR7jLATCXQCLv9O1L3wWYQslF5HUYK1N0rOzmZFL0IdTVy6RS6TAol6iVze;

      public VisibilityRule06(UIModule var1) {
         this.m$$FP10CjGquSrlhc7VDuPdw3S2AIbiDuYlB78jgrLR7jLATCXQCLv9O1L3wWYQslF5HUYK1N0rOzmZFL0IdTVy6RS6TAol6iVze = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$FP10CjGquSrlhc7VDuPdw3S2AIbiDuYlB78jgrLR7jLATCXQCLv9O1L3wWYQslF5HUYK1N0rOzmZFL0IdTVy6RS6TAol6iVze.m$$U0WmPd9SM5HyVKvlH63RjIqcTqzLf1gCYQYatGUcdvJyzCKPhB9VmnM9p6PHJDYdHPkHW9bWk3bu41IRXbiI2vwL9mxQic6Pq;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private UIModule m$$DpyQf8M2qxqRWSAP8BaNPEmv0BcgomDrDwpluLIiMRefLgRJg5QaQqBAIq9evg24uGk5Xh5HeOxvREQg1aN320f4ydMfDyHfp;

      public VisibilityRule07(UIModule var1) {
         this.m$$DpyQf8M2qxqRWSAP8BaNPEmv0BcgomDrDwpluLIiMRefLgRJg5QaQqBAIq9evg24uGk5Xh5HeOxvREQg1aN320f4ydMfDyHfp = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$DpyQf8M2qxqRWSAP8BaNPEmv0BcgomDrDwpluLIiMRefLgRJg5QaQqBAIq9evg24uGk5Xh5HeOxvREQg1aN320f4ydMfDyHfp.m$$wYSX7h0ODqtiFZPYafucA95zvDvcRagM161nZDbZYgeTscuu5aa9BI1C3i44YzQpddMcFL3xz7JlcXDJvpeDn0qWSiucNJvvC;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule08 implements Predicate {
      private UIModule m$$ANwa3b95lhQbYmN8rFK9gFWxY6aA4f4qj1tBtAJubUPoIEc37xCUv25tJrMJJZTRFNCcL5X73C88Igd6phYXG2hBGFEVpOso6;

      public VisibilityRule08(UIModule var1) {
         this.m$$ANwa3b95lhQbYmN8rFK9gFWxY6aA4f4qj1tBtAJubUPoIEc37xCUv25tJrMJJZTRFNCcL5X73C88Igd6phYXG2hBGFEVpOso6 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$ANwa3b95lhQbYmN8rFK9gFWxY6aA4f4qj1tBtAJubUPoIEc37xCUv25tJrMJJZTRFNCcL5X73C88Igd6phYXG2hBGFEVpOso6.m$$wYSX7h0ODqtiFZPYafucA95zvDvcRagM161nZDbZYgeTscuu5aa9BI1C3i44YzQpddMcFL3xz7JlcXDJvpeDn0qWSiucNJvvC;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule09 implements Predicate {
      private UIModule m$$OQMnvcc73e7u3jWppYgfbxrK9xrvICKmjR5PNKjFgaCCgtWP1f41LaAD55FOhKoDaUbzQ86VKJqDKDVmdPqmSI5yZE1KfIVff;

      public VisibilityRule09(UIModule var1) {
         this.m$$OQMnvcc73e7u3jWppYgfbxrK9xrvICKmjR5PNKjFgaCCgtWP1f41LaAD55FOhKoDaUbzQ86VKJqDKDVmdPqmSI5yZE1KfIVff = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$OQMnvcc73e7u3jWppYgfbxrK9xrvICKmjR5PNKjFgaCCgtWP1f41LaAD55FOhKoDaUbzQ86VKJqDKDVmdPqmSI5yZE1KfIVff.m$$wYSX7h0ODqtiFZPYafucA95zvDvcRagM161nZDbZYgeTscuu5aa9BI1C3i44YzQpddMcFL3xz7JlcXDJvpeDn0qWSiucNJvvC;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule10 implements Predicate {
      private UIModule m$$ugq9nJ1xmACGuq56tBFmzCb3VpHm2zHW42DM7R3cMGIKRJC6NJjZdCUchKAVtF00OUBSTNpPARxRqwmMosUxskftnrhCReag4;

      public VisibilityRule10(UIModule var1) {
         this.m$$ugq9nJ1xmACGuq56tBFmzCb3VpHm2zHW42DM7R3cMGIKRJC6NJjZdCUchKAVtF00OUBSTNpPARxRqwmMosUxskftnrhCReag4 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$ugq9nJ1xmACGuq56tBFmzCb3VpHm2zHW42DM7R3cMGIKRJC6NJjZdCUchKAVtF00OUBSTNpPARxRqwmMosUxskftnrhCReag4.m$$wYSX7h0ODqtiFZPYafucA95zvDvcRagM161nZDbZYgeTscuu5aa9BI1C3i44YzQpddMcFL3xz7JlcXDJvpeDn0qWSiucNJvvC;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule11 implements Predicate {
      private UIModule m$$YgBAjI4DEq9j3DO4EZDLZYwj6IF7k3G5ubYEdO0iangZHBoquAgSW8iwEzh1ryOg7sr0YJWuUOH4MVkNvWx16yvwBIViaRbbH;

      public VisibilityRule11(UIModule var1) {
         this.m$$YgBAjI4DEq9j3DO4EZDLZYwj6IF7k3G5ubYEdO0iangZHBoquAgSW8iwEzh1ryOg7sr0YJWuUOH4MVkNvWx16yvwBIViaRbbH = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$YgBAjI4DEq9j3DO4EZDLZYwj6IF7k3G5ubYEdO0iangZHBoquAgSW8iwEzh1ryOg7sr0YJWuUOH4MVkNvWx16yvwBIViaRbbH.m$$wYSX7h0ODqtiFZPYafucA95zvDvcRagM161nZDbZYgeTscuu5aa9BI1C3i44YzQpddMcFL3xz7JlcXDJvpeDn0qWSiucNJvvC;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule12 implements Predicate {
      private UIModule m$$aY7UF9peQGR0lbdkC4Su4AwaONv7oiB0WTgxPABSEox3FzP494AIB9VfkCtZHnrIDxcEQZ0ZkIdahLllahX5ltzhWuIb39GWY;

      public VisibilityRule12(UIModule var1) {
         this.m$$aY7UF9peQGR0lbdkC4Su4AwaONv7oiB0WTgxPABSEox3FzP494AIB9VfkCtZHnrIDxcEQZ0ZkIdahLllahX5ltzhWuIb39GWY = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$aY7UF9peQGR0lbdkC4Su4AwaONv7oiB0WTgxPABSEox3FzP494AIB9VfkCtZHnrIDxcEQZ0ZkIdahLllahX5ltzhWuIb39GWY.m$$wYSX7h0ODqtiFZPYafucA95zvDvcRagM161nZDbZYgeTscuu5aa9BI1C3i44YzQpddMcFL3xz7JlcXDJvpeDn0qWSiucNJvvC;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
