package me.mioclient;

import io.netty.channel.ChannelHandlerContext;
import java.io.DataInputStream;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType0706 implements MioContract0124 {
   private String[] m$$Ft1KDJsACHAZG1m8t61mZ8KuTMkp3B4KiUdYYPOcBmbHRrFF3bYtzZ9RpmN7r9bs2flI1Of3TSFbq6VbW6uuLlHBt0VweKm5W;

   public MioType0706() {
   }

   public MioType0706(String[] var1) {
      this.m$$Ft1KDJsACHAZG1m8t61mZ8KuTMkp3B4KiUdYYPOcBmbHRrFF3bYtzZ9RpmN7r9bs2flI1Of3TSFbq6VbW6uuLlHBt0VweKm5W = var1;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChannelHandlerContext var1) {
      String var10000 = recoveredText$0();
      String[] var5 = this.m$$Ft1KDJsACHAZG1m8t61mZ8KuTMkp3B4KiUdYYPOcBmbHRrFF3bYtzZ9RpmN7r9bs2flI1Of3TSFbq6VbW6uuLlHBt0VweKm5W;
      String var4 = var10000;
      String var2 = String.join(var4, var5);
      var10000 = recoveredText$1();
      Object[] var10001 = new Object[2];
      int var6 = this.m$$Ft1KDJsACHAZG1m8t61mZ8KuTMkp3B4KiUdYYPOcBmbHRrFF3bYtzZ9RpmN7r9bs2flI1Of3TSFbq6VbW6uuLlHBt0VweKm5W.length;
      var10001[0] = var6;
      var10001[1] = var2;
      Object[] var8 = var10001;
      String var7 = var10000;
      String var3 = var7.formatted(var8);
      String var9 = var3;
      MutableText var16 = Text.literal(var9);
      String var10 = var3;
      int var17 = var10.hashCode();
      int var12 = -627233106;
      int var11 = var17;
      MessageSignatureData var14 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
         var11, var12
      );
      MutableText var13 = var16;
      MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var13, var14);
   }

   public MioType0706 m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(byte[] var1, int var2) {
      try {

      byte[] var8 = var1;
      MioType0706 var7 = this;
      DataInputStream var3 = var7.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var8);
      DataInputStream var9 = var3;
      int var4 = var9.readInt();
      MioType0706 var5 = new MioType0706();
      var5.m$$Ft1KDJsACHAZG1m8t61mZ8KuTMkp3B4KiUdYYPOcBmbHRrFF3bYtzZ9RpmN7r9bs2flI1Of3TSFbq6VbW6uuLlHBt0VweKm5W = new String[var4];

      for (int var6 = 0; var6 < var4; var6++) {
         DataInputStream var10 = var3;
         var5.m$$Ft1KDJsACHAZG1m8t61mZ8KuTMkp3B4KiUdYYPOcBmbHRrFF3bYtzZ9RpmN7r9bs2flI1Of3TSFbq6VbW6uuLlHBt0VweKm5W[var6] = var10.readUTF();
      }

      return var5;
   
      } catch (Throwable $sourceException31) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException31);
      }
}

   @Override
   public byte[] m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz() {
      MioType0706 var1 = this;
      MioContract0124.MioType0125 var2 = var1.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI();
      return var2.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi();
   }

   @Override
   public short m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg() {
      return 3;
   }

   // $VF: synthetic method
   @Override
   public MioContract0124 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(byte[] var1) {
      int var4 = 927262958;
      byte[] var3 = var1;
      MioType0706 var2 = this;
      return var2.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var3, var4);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return ", ";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "%d online players: %s";
   }
}
