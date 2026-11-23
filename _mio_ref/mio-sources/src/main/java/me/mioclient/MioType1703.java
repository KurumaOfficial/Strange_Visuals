package me.mioclient;

import com.google.gson.JsonObject;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;

public class MioType1703 extends MioType0380 {
   private final Screen m$$pa3dOjOnI4pgVwKopjRg2tKbpLQqvfcsInTGTMOdH3FzSIuMysCTSGGT3QAcT3NgY4kRyIVea3WsFJRva91xgCb21SShzmCS1;
   private final Module m$$bQUELKdVruxdv3EAUjeONDuqAT4XkDEmn8xSAVVGURf82jxyd1WRBhTRX1n2OtIB7UFpiK3LHwxurRjvcJGYOE69UkklWEcEy;
   private final JsonObject m$$OD5kkX9HgmtjzNO2wD0WvWpV3vwyygwr9VlHdlCqf4bcronELCkzRyybe8WZJU0z9BR2zjXm2wPxy9MB9PghuoPn7dvlES2A5;

   public MioType1703(Screen var1, Module var2, JsonObject var3) {
      this.m$$pa3dOjOnI4pgVwKopjRg2tKbpLQqvfcsInTGTMOdH3FzSIuMysCTSGGT3QAcT3NgY4kRyIVea3WsFJRva91xgCb21SShzmCS1 = var1;
      this.m$$bQUELKdVruxdv3EAUjeONDuqAT4XkDEmn8xSAVVGURf82jxyd1WRBhTRX1n2OtIB7UFpiK3LHwxurRjvcJGYOE69UkklWEcEy = var2;
      this.m$$OD5kkX9HgmtjzNO2wD0WvWpV3vwyygwr9VlHdlCqf4bcronELCkzRyybe8WZJU0z9BR2zjXm2wPxy9MB9PghuoPn7dvlES2A5 = var3;
      MioType0051 var4 = new MioType0051("Confirmation");
      MioType0695 var5 = new MioType0695(
         var4,
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2.getName())
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("Module: \u0001")
      );
      MioType0641 var6 = new MioType0641(
         var4, "Import", this::m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt
      );
      MioType0641 var7 = new MioType0641(
         var4, "Cancel", this::m$$146vjRmTTNgaulGCjW4vnmhnnwYIKhGgZKQzH5aYYpbcab0y3aXvFTdaFSfRlSybDm8FWo5wTgO1hnSUBLXVaQIXeXDX5wAs2
      );
      var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6, var7);
      this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(551646330).add(var4);
   }

   private void m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt() {
      this.m$$bQUELKdVruxdv3EAUjeONDuqAT4XkDEmn8xSAVVGURf82jxyd1WRBhTRX1n2OtIB7UFpiK3LHwxurRjvcJGYOE69UkklWEcEy
         .fromJson(this.m$$OD5kkX9HgmtjzNO2wD0WvWpV3vwyygwr9VlHdlCqf4bcronELCkzRyybe8WZJU0z9BR2zjXm2wPxy9MB9PghuoPn7dvlES2A5);
      this.m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR();
   }

   private void m$$146vjRmTTNgaulGCjW4vnmhnnwYIKhGgZKQzH5aYYpbcab0y3aXvFTdaFSfRlSybDm8FWo5wTgO1hnSUBLXVaQIXeXDX5wAs2() {
      this.m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR();
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      if (var1.key() == 257) {
         this.m$$jVDN3DkpCK5KenIipP8QVSixraHschGv21JE4h9sLPHRn0JgcdDBpdu1SjdGvkCWTq26EOkPqbj0frXnFwoDdJOSlOym9Svrt();
      }

      return super.keyPressed(var1);
   }

   @Override
   public void m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR() {
      if (this.m$$pa3dOjOnI4pgVwKopjRg2tKbpLQqvfcsInTGTMOdH3FzSIuMysCTSGGT3QAcT3NgY4kRyIVea3WsFJRva91xgCb21SShzmCS1 instanceof MioType0380 var1) {
         var1.m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx(-290857686);
      } else {
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.setScreen(
            this.m$$pa3dOjOnI4pgVwKopjRg2tKbpLQqvfcsInTGTMOdH3FzSIuMysCTSGGT3QAcT3NgY4kRyIVea3WsFJRva91xgCb21SShzmCS1
         );
      }
   }
}
