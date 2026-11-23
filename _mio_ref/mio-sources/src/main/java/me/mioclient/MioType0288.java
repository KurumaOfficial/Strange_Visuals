package me.mioclient;

import com.google.gson.JsonObject;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Function;

public record MioType0288(Function a, Function b, BiConsumer c) {
   public MioType0288(Function a, Function b, BiConsumer c) {
      String var5 = recoveredText$0();
      Function var4 = a;
      Objects.requireNonNull(var4, var5);
      if (b == null && c == null) {
         throw new IllegalArgumentException(recoveredText$1());
      }

      this.a = a;
      this.b = b;
      this.c = c;
   }

   public JsonObject m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(Object var1, int var2) {
      Object var4 = var1;
      Function var3 = this.a;
      return (JsonObject)var3.apply(var4);
   }

   public Object m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(JsonObject var1) {
      if (this.b == null) {
         throw new UnsupportedOperationException(recoveredText$2());
      }

      JsonObject var3 = var1;
      Function var2 = this.b;
      return var2.apply(var3);
   }

   public Object m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(JsonObject var1, Object var2) {
      if (this.c == null) {
         throw new UnsupportedOperationException(recoveredText$3());
      }

      Object var5 = var2;
      JsonObject var4 = var1;
      BiConsumer var3 = this.c;
      var3.accept(var4, var5);
      return var2;
   }

   public static MioType0288 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Function var0, Function var1) {
      String var3 = recoveredText$4();
      Function var2 = var1;
      Objects.requireNonNull(var2, var3);
      return new MioType0288(var0, var1, null);
   }

   public static MioType0288 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BiConsumer var0, Function var1
   ) {
      BiConsumer var2 = var0;
      Function var10000 = m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
      Function var4 = var1;
      Function var3 = var10000;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
   }

   public static MioType0288 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Function var0, BiConsumer var1
   ) {
      String var3 = recoveredText$5();
      BiConsumer var2 = var1;
      Objects.requireNonNull(var2, var3);
      return new MioType0288(var0, null, var1);
   }

   public static MioType0288 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BiConsumer var0, BiConsumer var1
   ) {
      BiConsumer var2 = var0;
      Function var10000 = m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
      BiConsumer var4 = var1;
      Function var3 = var10000;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
   }

   private static java.util.function.Function<java.lang.Object, com.google.gson.JsonObject> m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BiConsumer var0) {
      String var2 = recoveredText$0();
      BiConsumer var1 = var0;
      Objects.requireNonNull(var1, var2);
      return var1x -> {
         JsonObject var2x = new JsonObject();
         JsonObject var5 = var2x;
         Object var4 = var1x;
         BiConsumer var3 = var0;
         var3.accept(var4, var5);
         return var2x;
      };
   }

   public Function m$$HoovYgWPpbgDlb8NhHIWiNX9fofnwx2byCLghMZjTxxdkTR2TjKyU2gqj4i4aKGpBQqoFEUB1e6O5h7yiDg2ZKU2RKjU4hCqW(int var1) {
      return this.a;
   }

   public Function m$$eMC6BxMMPyOdbp8XgF1IKhxS96c9rL7K8MPWA89JQd0TD1q0JCCKpg0SYXi6U33a3uaYY3IiOuBFrSmtrDgaYJUTKmRpM3vcE(int var1) {
      return this.b;
   }

   public BiConsumer m$$iRbYZCZc26xXzrJFVwRW5cwC4t1ItHoM2gJncSOOXfNQfqazQcYucn48ePqkzIH3RGEHnvW5t46ohePK3AFoJ5GaLWga7MiZG(int var1) {
      return this.c;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "encode must not be null";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Mapper needs either construct or apply";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Mapper doesn't support full decode.";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Mapper doesn't support apply.";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "construct must not be null";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "apply must not be null";
   }
}
