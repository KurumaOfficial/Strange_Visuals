package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;

public final class MioType1427 extends MioType0380 {
   private final MioEnum0077 m$$DAZFDZo0e6WxptxUVGEB6wBqRiXRLcuQwllkAAgMqBJdZ1z6X7EZ9ehHmMhBFqKPrPJpmuAMbLyIQ5KQqDs4pIOJNjtaaeXWl;
   private final MioType0051 m$$JVNseGQfCvr3BbcxHxtYceIH8CO1g4Yj3HTNUyksjXBlZOsDGy8bQks1VAXtG5pbpx7ZN9yaSFeqN5tOouN14g5Qrk3vwIUOO;
   private final Screen m$$ttDmLnmg6LnuKLeslhnLf6xF8KgoNKlEQzGVcMd0SmbdiKAbS0UTyEUrgapjJjhSigDkaFJE5Rcncr8ROdUXUhDqBP5CPFfEE;
   private final Path m$$8RbLuvSxxCGKAbNNvwVPdsHM0pkSMHif9ZEHPhbZ6BII6gXm0YNglgqq0uRzlhQnV1HrHBsc7Duy2yepRYM96prJGw4Z6Z3ju;

   public MioType1427(Screen var1, Path var2) {
      this.m$$ttDmLnmg6LnuKLeslhnLf6xF8KgoNKlEQzGVcMd0SmbdiKAbS0UTyEUrgapjJjhSigDkaFJE5Rcncr8ROdUXUhDqBP5CPFfEE = var1;
      this.m$$DAZFDZo0e6WxptxUVGEB6wBqRiXRLcuQwllkAAgMqBJdZ1z6X7EZ9ehHmMhBFqKPrPJpmuAMbLyIQ5KQqDs4pIOJNjtaaeXWl = this.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
         var2, 1743479737
      );
      this.m$$JVNseGQfCvr3BbcxHxtYceIH8CO1g4Yj3HTNUyksjXBlZOsDGy8bQks1VAXtG5pbpx7ZN9yaSFeqN5tOouN14g5Qrk3vwIUOO = new MioType0051(
         this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            this.m$$DAZFDZo0e6WxptxUVGEB6wBqRiXRLcuQwllkAAgMqBJdZ1z6X7EZ9ehHmMhBFqKPrPJpmuAMbLyIQ5KQqDs4pIOJNjtaaeXWl
         )
      );
      this.m$$8RbLuvSxxCGKAbNNvwVPdsHM0pkSMHif9ZEHPhbZ6BII6gXm0YNglgqq0uRzlhQnV1HrHBsc7Duy2yepRYM96prJGw4Z6Z3ju = var2;
      this.m$$JVNseGQfCvr3BbcxHxtYceIH8CO1g4Yj3HTNUyksjXBlZOsDGy8bQks1VAXtG5pbpx7ZN9yaSFeqN5tOouN14g5Qrk3vwIUOO
         .m$$h0SdOE7mXtT5fPqyaqnKf8hzuUng9pWnjFlh6wW1lysKtYIvIAWO0yBt2va8HUOcFCQDXhMjF5v0wZtS0c96QVNa4K9IibbcG(512729065)
         .add(
            new MioType0695(
               this.m$$JVNseGQfCvr3BbcxHxtYceIH8CO1g4Yj3HTNUyksjXBlZOsDGy8bQks1VAXtG5pbpx7ZN9yaSFeqN5tOouN14g5Qrk3vwIUOO,
               new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     this.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var2)
                  )
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("Preset: \u0001")
            )
         );
      if (this.m$$DAZFDZo0e6WxptxUVGEB6wBqRiXRLcuQwllkAAgMqBJdZ1z6X7EZ9ehHmMhBFqKPrPJpmuAMbLyIQ5KQqDs4pIOJNjtaaeXWl != null) {
         this.m$$JVNseGQfCvr3BbcxHxtYceIH8CO1g4Yj3HTNUyksjXBlZOsDGy8bQks1VAXtG5pbpx7ZN9yaSFeqN5tOouN14g5Qrk3vwIUOO
            .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
               new MioType0641(
                  this.m$$JVNseGQfCvr3BbcxHxtYceIH8CO1g4Yj3HTNUyksjXBlZOsDGy8bQks1VAXtG5pbpx7ZN9yaSFeqN5tOouN14g5Qrk3vwIUOO,
                  "Import",
                  () -> this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var2, this.m$$DAZFDZo0e6WxptxUVGEB6wBqRiXRLcuQwllkAAgMqBJdZ1z6X7EZ9ehHmMhBFqKPrPJpmuAMbLyIQ5KQqDs4pIOJNjtaaeXWl
                  )
               ),
               -721155015
            );
      } else {
         for (MioEnum0077 var6 : MioEnum0077.values()) {
            this.m$$JVNseGQfCvr3BbcxHxtYceIH8CO1g4Yj3HTNUyksjXBlZOsDGy8bQks1VAXtG5pbpx7ZN9yaSFeqN5tOouN14g5Qrk3vwIUOO
               .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                  new MioType0641(
                     this.m$$JVNseGQfCvr3BbcxHxtYceIH8CO1g4Yj3HTNUyksjXBlZOsDGy8bQks1VAXtG5pbpx7ZN9yaSFeqN5tOouN14g5Qrk3vwIUOO,
                     MioType1321.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6, 1700734516),
                     () -> this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var6)
                  ),
                  -721155015
               );
         }
      }

      this.m$$JVNseGQfCvr3BbcxHxtYceIH8CO1g4Yj3HTNUyksjXBlZOsDGy8bQks1VAXtG5pbpx7ZN9yaSFeqN5tOouN14g5Qrk3vwIUOO
         .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            new MioType0641(
               this.m$$JVNseGQfCvr3BbcxHxtYceIH8CO1g4Yj3HTNUyksjXBlZOsDGy8bQks1VAXtG5pbpx7ZN9yaSFeqN5tOouN14g5Qrk3vwIUOO,
               "Cancel",
               this::m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR
            ),
            -721155015
         );
      this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(551646330)
         .add(this.m$$JVNseGQfCvr3BbcxHxtYceIH8CO1g4Yj3HTNUyksjXBlZOsDGy8bQks1VAXtG5pbpx7ZN9yaSFeqN5tOouN14g5Qrk3vwIUOO);
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      if (var1.key() == 257 && this.m$$DAZFDZo0e6WxptxUVGEB6wBqRiXRLcuQwllkAAgMqBJdZ1z6X7EZ9ehHmMhBFqKPrPJpmuAMbLyIQ5KQqDs4pIOJNjtaaeXWl != null) {
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.m$$8RbLuvSxxCGKAbNNvwVPdsHM0pkSMHif9ZEHPhbZ6BII6gXm0YNglgqq0uRzlhQnV1HrHBsc7Duy2yepRYM96prJGw4Z6Z3ju,
            this.m$$DAZFDZo0e6WxptxUVGEB6wBqRiXRLcuQwllkAAgMqBJdZ1z6X7EZ9ehHmMhBFqKPrPJpmuAMbLyIQ5KQqDs4pIOJNjtaaeXWl
         );
      }

      return super.keyPressed(var1);
   }

   @Override
   public void m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR() {
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.setScreen(
         this.m$$ttDmLnmg6LnuKLeslhnLf6xF8KgoNKlEQzGVcMd0SmbdiKAbS0UTyEUrgapjJjhSigDkaFJE5Rcncr8ROdUXUhDqBP5CPFfEE
      );
   }

   private String m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Path var1) {
      return var1.toFile().getName().replace(".json", "");
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Path var1, MioEnum0077 var2) {
      String var3 = var1.toFile().getName();

      try {
         Files.copy(var1, var2.m$$HdjXM5DtoEmDSNvbKuVFt1ZWaOwCtcznQKymFIa7xDN7MOSDreEy6czWa6jCrMVKdssldEfMs2ZF7GY8Hvu7fZkWFskiikKA6().resolve(var3));
      } catch (IOException var5) {
         var5.printStackTrace();
      }

      MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2)
         .m$$cMILtcsn6pgmVorvas9fFTFPG1Ar9aMbF2AxVZRWJKLjF8BKceofHGcj9vgGY2WR2TkphYLy4wZPVIPkdIa9b6iwPKBOBdWQi(-2128448820);
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.setScreen(
         this.m$$ttDmLnmg6LnuKLeslhnLf6xF8KgoNKlEQzGVcMd0SmbdiKAbS0UTyEUrgapjJjhSigDkaFJE5Rcncr8ROdUXUhDqBP5CPFfEE
      );
   }

   private MioEnum0077 m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(Path var1, int var2) {
      String var3 = null;

      try {
         var3 = Files.readString(var1);
         JsonElement var4 = JsonParser.parseString(var3);
         if (!var4.isJsonObject()) {
            return null;
         }

         JsonObject var5 = var4.getAsJsonObject();
         if (!var5.has("category")) {
            return null;
         }

         String var6 = var5.get("category").getAsString();
         return MioEnum0077.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(var6);
      } catch (IOException var7) {
         return null;
      }
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Screen var0, List var1) {
      ArrayList var2 = new ArrayList();
      var1.stream().filter(((java.util.function.Predicate<java.nio.file.Path>) (var0x -> var0x.toString().endsWith(".json")))).forEach(var2::add);
      if (var2.size() != 1) {
         return false;
      }

      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.setScreen(
         new MioType1427(var0, (Path)var2.getFirst())
      );
      return true;
   }

   private String m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioEnum0077 var1) {
      return var1 == null ? "Unknown" : var1.getName();
   }
}
