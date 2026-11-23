package me.mioclient;

import io.netty.channel.ChannelHandlerContext;
import java.io.DataInputStream;
import java.util.Set;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType0555 implements MioContract0124 {
   private static IRCModule m$$uLhRhjo9wrBM0YGebqFvTX8pRqFPYq6g7Qw7j4dpvNwnlGsHGbUYlk0mUENhKIuwjidvyJUzfON14g1XeYLIqwIJ3R1tqTzqn;
   private String[] m$$lrkX2I0Himd8Irtwi9y8IwO4cMuelmRQxEmpRla0FxbDi56CDSca3j62eDi5D0yRnmghPrBvxBxLt9Rd6hS5uYVuT8xLhP55t;
   private String m$$GkrXQAJUNOh4WbrpColdAXYN22EqU4vSNzmVUeLXYYfg0KL7BejLlxWTN3bfOKlokpHk3EzQJKySC1CijaKh1oTL8LvA80WLF;

   public MioType0555() {
   }

   public MioType0555(String[] var1, String var2) {
      this.m$$lrkX2I0Himd8Irtwi9y8IwO4cMuelmRQxEmpRla0FxbDi56CDSca3j62eDi5D0yRnmghPrBvxBxLt9Rd6hS5uYVuT8xLhP55t = var1;
      this.m$$GkrXQAJUNOh4WbrpColdAXYN22EqU4vSNzmVUeLXYYfg0KL7BejLlxWTN3bfOKlokpHk3EzQJKySC1CijaKh1oTL8LvA80WLF = var2;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChannelHandlerContext var1) {
      if (this.m$$GkrXQAJUNOh4WbrpColdAXYN22EqU4vSNzmVUeLXYYfg0KL7BejLlxWTN3bfOKlokpHk3EzQJKySC1CijaKh1oTL8LvA80WLF != null) {
         MioType0042 var6 = ((IRCModule)NativeBridge.module(IRCModule.class)).m$$6iy82vaqka55oUkZ8bv6e8O3aZURLJkG95Rrh6SDOhcMy1bW676YpuYno9iOb6kEblyeb1SDyVJrUwThMwSWdRPhMgfFiv3Bt;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7) {
            if (MinecraftClient.getInstance().player != null && MinecraftClient.getInstance().world != null) {
               for (String var5 : this.m$$lrkX2I0Himd8Irtwi9y8IwO4cMuelmRQxEmpRla0FxbDi56CDSca3j62eDi5D0yRnmghPrBvxBxLt9Rd6hS5uYVuT8xLhP55t) {
                  int var9 = 439699255;
                  MioType0494 var8 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
                  Set var10000 = var8.m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA(var9);
                  String var10 = var5;
                  String var12 = var10.toLowerCase();
                  Set var11 = var10000;
                  if (var11.contains(var12)) {
                     return;
                  }
               }

               String var13 = this.m$$GkrXQAJUNOh4WbrpColdAXYN22EqU4vSNzmVUeLXYYfg0KL7BejLlxWTN3bfOKlokpHk3EzQJKySC1CijaKh1oTL8LvA80WLF;
               MutableText var19 = Text.literal(var13);
               String var14 = this.m$$GkrXQAJUNOh4WbrpColdAXYN22EqU4vSNzmVUeLXYYfg0KL7BejLlxWTN3bfOKlokpHk3EzQJKySC1CijaKh1oTL8LvA80WLF;
               int var10001 = var14.hashCode();
               int var16 = -627233106;
               int var15 = var10001;
               MessageSignatureData var18 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                  var15, var16
               );
               MutableText var17 = var19;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var17, var18);
            }
         }
      }
   }

   @Override
   public MioContract0124 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(byte[] var1) {
      try {

      byte[] var7 = var1;
      MioType0555 var6 = this;
      DataInputStream var2 = var6.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var7);
      DataInputStream var8 = var2;
      int var3 = var8.readInt();
      if (var3 >= 1 && var3 <= 500) {
         String[] var4 = new String[var3];

         for (int var5 = 0; var5 < var3; var5++) {
            DataInputStream var9 = var2;
            var4[var5] = var9.readUTF();
         }

         DataInputStream var10 = var2;
         String var11 = var10.readUTF();
         return new MioType0555(var4, var11);
      } else {
         return new MioType0555(new String[0], null);
      }
   
      } catch (Throwable $sourceException24) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException24);
      }
}

   @Override
   public byte[] m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz() {
      MioType0555 var1 = this;
      MioContract0124.MioType0125 var2 = var1.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI();
      return var2.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi();
   }

   @Override
   public short m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg() {
      return 14;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
