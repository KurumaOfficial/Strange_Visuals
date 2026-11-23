package me.mioclient;

import io.netty.channel.ChannelHandlerContext;
import java.io.DataInputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class MioType0904 implements MioContract0124 {
   private HashMap m$$EFqldQg2shL2M4Rne8cO9bL7gmrkQjRt3U6Fey3i9uI7UyEiE1ljnKCSifJAgmtPWm6kWuno7zpM4CcvYzwKoMQ4GbchQohNH;

   public MioType0904() {
   }

   public MioType0904(HashMap var1) {
      this.m$$EFqldQg2shL2M4Rne8cO9bL7gmrkQjRt3U6Fey3i9uI7UyEiE1ljnKCSifJAgmtPWm6kWuno7zpM4CcvYzwKoMQ4GbchQohNH = var1;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChannelHandlerContext var1) {
      int var5 = -642958255;
      MioType0494 var4 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
      Map var6 = var4.m$$NHiiLDHGgafemXer9bo1zmcY5oCs0bmgoxgLr2ruPWUu0TbGZQhkePMD0XgySqtRg3ieUr2BnSB2xvw2FSUjOeamQHfOCa9YR(var5);
      var6.clear();
      HashMap var7 = this.m$$EFqldQg2shL2M4Rne8cO9bL7gmrkQjRt3U6Fey3i9uI7UyEiE1ljnKCSifJAgmtPWm6kWuno7zpM4CcvYzwKoMQ4GbchQohNH;
      Set var8 = var7.entrySet();
      Iterator var2 = var8.iterator();

      while (true) {
         Iterator var9 = var2;
         if (!var9.hasNext()) {
            return;
         }

         Iterator var10 = var2;
         Entry var3 = (Entry)var10.next();
         int var12 = -642958255;
         MioType0494 var11 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
         Map var10000 = var11.m$$NHiiLDHGgafemXer9bo1zmcY5oCs0bmgoxgLr2ruPWUu0TbGZQhkePMD0XgySqtRg3ieUr2BnSB2xvw2FSUjOeamQHfOCa9YR(var12);
         Entry var13 = var3;
         String var10001 = (String)var13.getKey();
         Entry var14 = var3;
         String var17 = (String)var14.getValue();
         String var16 = var10001;
         Map var15 = var10000;
         var15.put(var16, var17);
      }
   }

   public MioType0904 m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(byte[] var1, int var2) {
      try {

      byte[] var10 = var1;
      MioType0904 var9 = this;
      DataInputStream var3 = var9.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var10);
      HashMap var4 = new HashMap();
      DataInputStream var11 = var3;
      int var5 = var11.readInt();

      for (int var6 = 0; var6 < var5; var6++) {
         DataInputStream var12 = var3;
         String var7 = var12.readUTF();
         DataInputStream var13 = var3;
         String var8 = var13.readUTF();
         String var16 = var8;
         String var15 = var7;
         HashMap var14 = var4;
         var14.put(var15, var16);
      }

      return new MioType0904(var4);
   
      } catch (Throwable $sourceException36) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException36);
      }
}

   @Override
   public byte[] m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz() {
      MioType0904 var1 = this;
      MioContract0124.MioType0125 var2 = var1.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI();
      return var2.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi();
   }

   @Override
   public short m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg() {
      return 8;
   }

   // $VF: synthetic method
   @Override
   public MioContract0124 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(byte[] var1) {
      int var4 = 69955399;
      byte[] var3 = var1;
      MioType0904 var2 = this;
      return var2.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var3, var4);
   }
}
