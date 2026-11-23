package me.mioclient;

import io.netty.channel.ChannelHandlerContext;
import java.io.DataInputStream;

public class MioType0066 implements MioContract0124 {
   private String m$$PSivWM9N49gB1bIhNzK0BDMUuvIeap3UEWyiwbdtqqHthcJFTpLcsPEyZgWwLYDfOEbAJ6LBoZTPV1uP7CcpqeKz5JOI9z3SE;
   private String username;

   public MioType0066(String var1, String var2) {
      this.m$$PSivWM9N49gB1bIhNzK0BDMUuvIeap3UEWyiwbdtqqHthcJFTpLcsPEyZgWwLYDfOEbAJ6LBoZTPV1uP7CcpqeKz5JOI9z3SE = var1;
      this.username = var2;
   }

   public MioType0066() {
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChannelHandlerContext var1) {
   }

   public MioType0066 m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(byte[] var1, int var2) {
      try {

      byte[] var6 = var1;
      MioType0066 var5 = this;
      DataInputStream var3 = var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6);
      MioType0066 var4 = new MioType0066();
      DataInputStream var7 = var3;
      var4.m$$PSivWM9N49gB1bIhNzK0BDMUuvIeap3UEWyiwbdtqqHthcJFTpLcsPEyZgWwLYDfOEbAJ6LBoZTPV1uP7CcpqeKz5JOI9z3SE = var7.readUTF();
      DataInputStream var8 = var3;
      var4.username = var8.readUTF();
      return var4;
   
      } catch (Throwable $sourceException9) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException9);
      }
}

   @Override
   public byte[] m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz() {
      try {

      MioType0066 var2 = this;
      MioContract0124.MioType0125 var1 = var2.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI();
      String var4 = this.m$$PSivWM9N49gB1bIhNzK0BDMUuvIeap3UEWyiwbdtqqHthcJFTpLcsPEyZgWwLYDfOEbAJ6LBoZTPV1uP7CcpqeKz5JOI9z3SE;
      MioContract0124.MioType0125 var3 = var1;
      var3.writeUTF(var4);
      String var6 = this.username;
      MioContract0124.MioType0125 var5 = var1;
      var5.writeUTF(var6);
      MioContract0124.MioType0125 var7 = var1;
      return var7.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi();
   
      } catch (Throwable $sourceException10) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException10);
      }
}

   @Override
   public short m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg() {
      return 10;
   }

   // $VF: synthetic method
   @Override
   public MioContract0124 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(byte[] var1) {
      int var4 = -324390729;
      byte[] var3 = var1;
      MioType0066 var2 = this;
      return var2.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var4);
   }
}
