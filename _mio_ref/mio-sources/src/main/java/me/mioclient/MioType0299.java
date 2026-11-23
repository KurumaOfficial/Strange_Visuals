package me.mioclient;

import io.netty.channel.ChannelHandlerContext;

public class MioType0299 implements MioContract0124 {
   private String username;
   private String[] m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP;

   public MioType0299() {
   }

   public MioType0299(String var1, String[] var2) {
      this.username = var1;
      this.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP = var2;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChannelHandlerContext var1) {
   }

   public MioType0299 m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(byte[] var1, int var2) {
      return null;
   }

   @Override
   public byte[] m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz() {
      try {

      MioType0299 var6 = this;
      MioContract0124.MioType0125 var1 = var6.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI();
      String var8 = this.username;
      MioContract0124.MioType0125 var7 = var1;
      var7.writeUTF(var8);
      int var10 = this.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP.length;
      MioContract0124.MioType0125 var9 = var1;
      var9.writeInt(var10);

      for (String var5 : this.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP) {
         String var12 = var5;
         MioContract0124.MioType0125 var11 = var1;
         var11.writeUTF(var12);
      }

      MioContract0124.MioType0125 var13 = var1;
      return var13.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi();
   
      } catch (Throwable $sourceException16) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException16);
      }
}

   @Override
   public short m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg() {
      return 7;
   }

   // $VF: synthetic method
   @Override
   public MioContract0124 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(byte[] var1) {
      int var4 = -932102938;
      byte[] var3 = var1;
      MioType0299 var2 = this;
      return var2.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var3, var4);
   }
}
