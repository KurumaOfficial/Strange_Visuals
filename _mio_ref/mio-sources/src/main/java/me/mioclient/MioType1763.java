package me.mioclient;

import io.netty.channel.ChannelHandlerContext;

public class MioType1763 implements MioContract0124 {
   private String m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X;
   private String username;

   public MioType1763() {
   }

   public MioType1763(String var1, String var2) {
      this.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X = var1;
      this.username = var2;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChannelHandlerContext var1) {
   }

   public MioType1763 m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(byte[] var1, int var2) {
      return new MioType1763();
   }

   @Override
   public byte[] m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz() {
      try {

      MioType1763 var2 = this;
      MioContract0124.MioType0125 var1 = var2.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI();
      String var4 = this.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X;
      MioContract0124.MioType0125 var3 = var1;
      var3.writeUTF(var4);
      String var6 = this.username;
      MioContract0124.MioType0125 var5 = var1;
      var5.writeUTF(var6);
      MioContract0124.MioType0125 var7 = var1;
      return var7.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi();
   
      } catch (Throwable $sourceException62) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException62);
      }
}

   @Override
   public short m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg() {
      return 9;
   }

   // $VF: synthetic method
   @Override
   public MioContract0124 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(byte[] var1) {
      int var4 = 919381179;
      byte[] var3 = var1;
      MioType1763 var2 = this;
      return var2.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var3, var4);
   }
}
