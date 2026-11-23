package me.mioclient;

import com.google.gson.JsonElement;
import net.minecraft.util.crash.CrashException;

public sealed interface MioContract0763
   permits MioContract0763.MioType0766,
   MioContract0763.MioType0765,
   MioContract0763.MioType0764,
   MioContract0763.MioType0767 {
   void m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd();

   static MioContract0763 m$$yx5gbWwuo07MenGjvRbVFVeyyJWSFj2AfIJHZbr6MJMwECx5ptttnwDfzsiRb8rqlhBdVpri2PcHIIJQrbexxt7GCjOTmf8UP(String var0) {
      MioEnum0077 var1 = MioEnum0077.ALL;
      return new MioContract0763.MioType0766(var0, var1.toJson());
   }

   static MioContract0763 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0597 var0, String var1) {
      int var4 = 1617204592;
      String var3 = var1;
      MioType0597 var2 = var0;
      return new MioContract0763.MioType0765(
         var0, var1, var2.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI(var3, var4)
      );
   }

   static MioContract0763 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0597 var0, String var1) {
      int var5 = 1617204592;
      String var4 = var1;
      MioType0597 var3 = var0;
      MioType0962 var2 = var3.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI(var4, var5);
      return var2 == null ? null : new MioContract0763.MioType0764(var0, var2);
   }

   static MioContract0763 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MioType0597 var0, String var1, String var2
   ) {
      int var5 = 1617204592;
      String var4 = var2;
      MioType0597 var3 = var0;
      return new MioContract0763.MioType0767(
         var0, var1, var2, var3.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI(var4, var5)
      );
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   record MioType0764(MioType0597 a, MioType0962 b) implements MioContract0763 {
      @Override
      public void m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd() {
         MioType0962 var2 = this.b;
         MioType0597 var1 = this.a;
         var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
      }
   }

   record MioType0765(MioType0597 a, String b, MioType0962 c) implements MioContract0763 {
      @Override
      public void m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd() {
         if (this.c == null) {
            int var3 = -664279441;
            String var2 = this.b;
            MioType0597 var1 = this.a;
            var1.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi(var2, var3);
         } else {
            MioType0962 var5 = this.c;
            MioType0597 var4 = this.a;
            var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5);
         }
      }

      private static CrashException b(CrashException var0) {
         return var0;
      }
   }

   record MioType0766(String a, JsonElement b) implements MioContract0763 {
      @Override
      public void m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd() {
         JsonElement var2 = this.b;
         MioEnum0077 var1 = MioEnum0077.ALL;
         var1.fromJson(var2);
      }
   }

   record MioType0767(MioType0597 a, String b, String c, MioType0962 d) implements MioContract0763 {
      @Override
      public void m$$KlIX0WaQKSVYGr3Z5kncbxXkKRO4bLhTw3yPOoQdbB3eT82I5BAivcOOqxhBDMwTML3H9XL7fqLzCKuoULTeWzSidlMR6wzEd() {
         int var4 = -844435998;
         String var3 = this.b;
         String var2 = this.c;
         MioType0597 var1 = this.a;
         var1.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var2, var3, var4);
         if (this.d != null) {
            MioType0962 var6 = this.d;
            MioType0597 var5 = this.a;
            var5.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6);
         }
      }

      private static CrashException b(CrashException var0) {
         return var0;
      }
   }
}
