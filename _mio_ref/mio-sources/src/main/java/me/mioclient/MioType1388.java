package me.mioclient;

import io.netty.channel.ChannelHandlerContext;
import java.io.DataInputStream;
import java.util.List;
import net.minecraft.util.crash.CrashException;

public class MioType1388 implements MioContract0124 {
   private String username;
   private String m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK;
   private int m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk;
   private int m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn;
   private int m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio;

   public MioType1388() {
   }

   public MioType1388(String var1, int var2, int var3, int var4) {
      this.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK = var1;
      this.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk = var2;
      this.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn = var3;
      this.m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio = var4;
   }

   public MioType1388(String var1, String var2, int var3, int var4, int var5) {
      this(var2, var3, var4, var5);
      this.username = var1;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChannelHandlerContext var1) {
      try {
         MioType0522 var2 = new MioType0522(
            this.username,
            this.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK,
            this.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk,
            this.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn,
            this.m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio
         );
         int var7 = -101673741;
         MioType0522 var6 = var2;
         var6.reset(var7);
         MioType1134 var3 = new MioType1134(var2);
         MioType1134 var9 = var3;
         MioType0280 var8 = MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
         var8.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var9);
         MioType1134 var10 = var3;
         if (!var10.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            int var12 = -249601048;
            MioType0494 var11 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
            synchronized (var11.m$$La8pVrkYVqwklxyvuvCIb7b3y5LP3eYajXUaYGiFRpsoUBQO2bntBYdLcG5Ulj4J7OM9MymeqvMlJjxtOvPfux6Lz4F5C8Dob(var12)) {
               int var14 = -249601048;
               MioType0494 var13 = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
               List var10000 = var13.m$$La8pVrkYVqwklxyvuvCIb7b3y5LP3eYajXUaYGiFRpsoUBQO2bntBYdLcG5Ulj4J7OM9MymeqvMlJjxtOvPfux6Lz4F5C8Dob(var14);
               MioType0522 var16 = var2;
               List var15 = var10000;
               var15.add(var16);
            }
         }
      } catch (Exception var18) {
      }
   }

   public MioType1388 m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(byte[] var1, int var2) {
      try {

      byte[] var6 = var1;
      MioType1388 var5 = this;
      DataInputStream var3 = var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6);
      DataInputStream var7 = var3;
      String var10002 = var7.readUTF();
      DataInputStream var8 = var3;
      String var10003 = var8.readUTF();
      DataInputStream var9 = var3;
      int var10004 = var9.readInt();
      DataInputStream var10 = var3;
      int var10005 = var10.readInt();
      DataInputStream var11 = var3;
      return new MioType1388(var10002, var10003, var10004, var10005, var11.readInt());
   
      } catch (Throwable $sourceException47) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException47);
      }
}

   @Override
   public byte[] m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz() {
      try {

      MioType1388 var2 = this;
      MioContract0124.MioType0125 var1 = var2.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI();
      String var4 = this.username == null ? "" : this.username;
      MioContract0124.MioType0125 var3 = var1;
      var3.writeUTF(var4);
      String var6 = this.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK;
      MioContract0124.MioType0125 var5 = var1;
      var5.writeUTF(var6);
      int var8 = this.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk;
      MioContract0124.MioType0125 var7 = var1;
      var7.writeInt(var8);
      int var10 = this.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn;
      MioContract0124.MioType0125 var9 = var1;
      var9.writeInt(var10);
      int var12 = this.m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio;
      MioContract0124.MioType0125 var11 = var1;
      var11.writeInt(var12);
      MioContract0124.MioType0125 var13 = var1;
      return var13.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi();
   
      } catch (Throwable $sourceException48) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException48);
      }
}

   @Override
   public short m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg() {
      return 6;
   }

   // $VF: synthetic method
   @Override
   public MioContract0124 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(byte[] var1) {
      int var4 = 1379308335;
      byte[] var3 = var1;
      MioType1388 var2 = this;
      return var2.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var3, var4);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
