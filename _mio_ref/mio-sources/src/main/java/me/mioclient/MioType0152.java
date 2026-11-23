package me.mioclient;

import io.netty.channel.ChannelHandlerContext;
import net.minecraft.util.crash.CrashException;

public class MioType0152 implements MioContract0124 {
   private String m$$UFHktAeURm2p60FKzmLd8dpC6NzJvUI72c4oW4DbQJhy0XKHDjsEyMMu9Qd3vCz4h1ouzyqRvKAvkfZPFKyhZtmVRZ3xpj15F;
   private int m$$kkG31uJo2o2sIldInlnfMoMUHT8lKH8FwaQKlC8pH6KlzIJCBkMFs9TqusNfFif6ijWZ6vmvwnxiAmqnZqnHSNb4qysWRhaSG;
   private String m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X;
   private byte[] m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN;
   private short m$$zJJdFPBpmI4VpZGxITQrWecyhZsAB41H4Z8Cq3lBhNdM4rYQirXx4zPaTuDwgQqlninbMiT7W00eULg17FvnENIvBomg8g6TB;
   private static final String a = "none";

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChannelHandlerContext var1) {
   }

   public MioType0152 m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(byte[] var1, int var2) {
      return new MioType0152();
   }

   @Override
   public byte[] m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz() {
      try {

      MioType0152 var2 = this;
      MioContract0124.MioType0125 var1 = var2.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI();
      short var4 = this.m$$zJJdFPBpmI4VpZGxITQrWecyhZsAB41H4Z8Cq3lBhNdM4rYQirXx4zPaTuDwgQqlninbMiT7W00eULg17FvnENIvBomg8g6TB;
      MioContract0124.MioType0125 var3 = var1;
      var3.writeShort(var4);
      int var6 = this.m$$kkG31uJo2o2sIldInlnfMoMUHT8lKH8FwaQKlC8pH6KlzIJCBkMFs9TqusNfFif6ijWZ6vmvwnxiAmqnZqnHSNb4qysWRhaSG;
      MioContract0124.MioType0125 var5 = var1;
      var5.writeInt(var6);
      String var8 = this.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X;
      MioContract0124.MioType0125 var7 = var1;
      var7.writeUTF(var8);
      String var10 = this.m$$UFHktAeURm2p60FKzmLd8dpC6NzJvUI72c4oW4DbQJhy0XKHDjsEyMMu9Qd3vCz4h1ouzyqRvKAvkfZPFKyhZtmVRZ3xpj15F;
      MioContract0124.MioType0125 var9 = var1;
      var9.writeUTF(var10);
      if (this.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN == null) {
         byte var12 = 0;
         MioContract0124.MioType0125 var11 = var1;
         var11.writeInt(var12);
      } else {
         int var14 = this.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN.length;
         MioContract0124.MioType0125 var13 = var1;
         var13.writeInt(var14);
         byte[] var16 = this.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN;
         MioContract0124.MioType0125 var15 = var1;
         var15.write(var16);
      }

      MioContract0124.MioType0125 var17 = var1;
      return var17.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi();
   
      } catch (Throwable $sourceException13) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException13);
      }
}

   @Override
   public short m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg() {
      return 1;
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(short var1) {
      this.m$$zJJdFPBpmI4VpZGxITQrWecyhZsAB41H4Z8Cq3lBhNdM4rYQirXx4zPaTuDwgQqlninbMiT7W00eULg17FvnENIvBomg8g6TB = var1;
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(int var1, int var2) {
      this.m$$kkG31uJo2o2sIldInlnfMoMUHT8lKH8FwaQKlC8pH6KlzIJCBkMFs9TqusNfFif6ijWZ6vmvwnxiAmqnZqnHSNb4qysWRhaSG = var1;
   }

   public void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(byte[] var1) {
      this.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN = var1;
   }

   public void m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(String var1, int var2) {
      if (var1 == null) {
         this.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X = a;
      } else {
         this.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X = var1;
      }
   }

   public void m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(String var1, int var2) {
      this.m$$UFHktAeURm2p60FKzmLd8dpC6NzJvUI72c4oW4DbQJhy0XKHDjsEyMMu9Qd3vCz4h1ouzyqRvKAvkfZPFKyhZtmVRZ3xpj15F = var1;
   }

   // $VF: synthetic method
   @Override
   public MioContract0124 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(byte[] var1) {
      int var4 = -565725963;
      byte[] var3 = var1;
      MioType0152 var2 = this;
      return var2.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var3, var4);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
