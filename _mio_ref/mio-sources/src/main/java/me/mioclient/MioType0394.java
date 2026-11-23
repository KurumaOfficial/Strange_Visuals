package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Predicate;

public final class MioType0394 extends MioType0042 implements MioContract0114 {
   private final MioType1321 m$$ZXHSUsr5LLr6ZlQRn7UDZAv3vhZyAs0GJ4DyGcfwGydPuL8ZQZZN8F3V8IP33Bzv9kCXGTQc2ZrNXicpyZGddwMpaqjpNFlmY;

   public MioType0394(String var1, Enum var2, Predicate<MioEnum0858> var3) {
      super(var1, var2, var3);
      MioType0394 var4 = this;
      Enum var5 = (Enum)var4.getValue();
      this.m$$ZXHSUsr5LLr6ZlQRn7UDZAv3vhZyAs0GJ4DyGcfwGydPuL8ZQZZN8F3V8IP33Bzv9kCXGTQc2ZrNXicpyZGddwMpaqjpNFlmY = new MioType1321(var5.getDeclaringClass());
      Enum var6 = var2;
      if (!MioContract1193.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var6)) {
         throw new IllegalArgumentException();
      }
   }

   public MioType0394(String var1, Enum var2) {
      super(var1, var2);
      MioType0394 var3 = this;
      Enum var4 = (Enum)var3.getValue();
      this.m$$ZXHSUsr5LLr6ZlQRn7UDZAv3vhZyAs0GJ4DyGcfwGydPuL8ZQZZN8F3V8IP33Bzv9kCXGTQc2ZrNXicpyZGddwMpaqjpNFlmY = new MioType1321(var4.getDeclaringClass());
      Enum var5 = var2;
      if (!MioContract1193.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var5)) {
         throw new IllegalArgumentException();
      }
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(String var1) {
      MioContract0114.super.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var1);
   }

   @Override
   public boolean m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(String var1) {
      MioType0394 var2 = this;
      JsonElement var3 = var2.toJson();
      String var10000 = var3.getAsString();
      String var5 = var1;
      String var4 = var10000;
      return var4.equalsIgnoreCase(var5);
   }

   @Override
   public void m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(String var1) {
      JsonPrimitive var3 = new JsonPrimitive(var1);
      MioType0394 var2 = this;
      var2.fromJson(var3);
   }

   @Override
   public JsonElement toJson() {
      MioType1321 var10000 = this.m$$ZXHSUsr5LLr6ZlQRn7UDZAv3vhZyAs0GJ4DyGcfwGydPuL8ZQZZN8F3V8IP33Bzv9kCXGTQc2ZrNXicpyZGddwMpaqjpNFlmY;
      MioType0394 var1 = this;
      Enum var10001 = (Enum)var1.getValue();
      int var4 = -2097333215;
      Enum var3 = var10001;
      MioType1321 var2 = var10000;
      return var2.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var4);
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var3 = var1;
      MioType1321 var2 = this.m$$ZXHSUsr5LLr6ZlQRn7UDZAv3vhZyAs0GJ4DyGcfwGydPuL8ZQZZN8F3V8IP33Bzv9kCXGTQc2ZrNXicpyZGddwMpaqjpNFlmY;
      Enum var5 = var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
      MioType0394 var4 = this;
      var4.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var5);
   }
}
