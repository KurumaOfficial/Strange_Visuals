package me.mioclient;

import io.netty.channel.ChannelHandlerContext;
import java.io.DataInputStream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class MioType1300 implements MioContract0124 {
   private static LogoutSpotsModule m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0;
   private static IRCModule m$$5F0vhbBTo3QynEeP6VYDZxHtv57C56JJ5L3gDWpesybHqLZQPgEnW4BceBZnndgeezJ6LYPL9zEOuM2qJprcuPjMqJqaDAEpa;
   private String m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK;
   private String m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ;
   private String username;
   private byte[] m$$sVX3VEQTS88AkI58GSKi11QGcE1DBYcs84t8OgZDqxA37sn0DlJJGH9qg7TKtyVA8MP6EOWnw2yIB5JJdjyumGm4Q9Po9ZWNc;

   public MioType1300() {
   }

   public MioType1300(String var1, String var2, String var3, byte[] var4) {
      this.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK = var1;
      this.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ = var2;
      this.username = var3;
      this.m$$sVX3VEQTS88AkI58GSKi11QGcE1DBYcs84t8OgZDqxA37sn0DlJJGH9qg7TKtyVA8MP6EOWnw2yIB5JJdjyumGm4Q9Po9ZWNc = var4;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChannelHandlerContext var1) {
      if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null
         && MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         LogoutSpotsModule var2 = (LogoutSpotsModule)NativeBridge.module(LogoutSpotsModule.class);
         if (var2.isToggled()) {
            MioType0042 var3 = ((IRCModule)NativeBridge.module(IRCModule.class)).m$$jEhYrnCpWQD0le3GP62lfehy443zutykC4vwHJOqMYHwmxX1rWH6GDRW44n9jlU76NrG75OjtHANp47em9av4S3vUGmLweRbP;
            Boolean var4 = (Boolean)var3.getValue();
            if (var4) {
               MioType0042 var5 = ((IRCModule)NativeBridge.module(IRCModule.class)).m$$hDH1UMnwAn6zqPYGTwKG5Q4sKbnOppZwxKQq9GSb23IqkjyykxroU6csDZlrxIYAq27bfvd9PbrqExfWxJW8eSbPiZ6UDnVKf;
               Boolean var6 = (Boolean)var5.getValue();
               if (var6) {
                  LogoutSpotsModule var10000 = (LogoutSpotsModule)NativeBridge.module(LogoutSpotsModule.class);
                  Runnable var10001 = () -> {
                     try {
                        LogoutSpotsModule var10000x = (LogoutSpotsModule)NativeBridge.module(LogoutSpotsModule.class);
                        int var6x = -1873835434;
                        String var5x = this.username;
                        LogoutSpotsModule var4x = var10000x;
                        if (var4x.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var5x, var6x) != null) {
                           return;
                        }

                        int var7x = -104655310;
                        if (!MioType0522.m$$YAFqEmkdGEnFKXUjm8VQOMWS7WXRsO5EjtknJDdEbqA6L8054AtJq3J0bPwQccTozhTfn6mrCV6zn3BJoKCsXcJNGeXJoEylk(var7x)
                           .equals(this.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK)) {
                           return;
                        }

                        int var8x = 839718121;
                        MioEnum1200 var9x = MioType1312.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(
                           var8x
                        );
                        if (!var9x.getName().equals(this.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ)) {
                           return;
                        }

                        byte[] var10 = this.m$$sVX3VEQTS88AkI58GSKi11QGcE1DBYcs84t8OgZDqxA37sn0DlJJGH9qg7TKtyVA8MP6EOWnw2yIB5JJdjyumGm4Q9Po9ZWNc;
                        LogoutSpotsModule.MioType1467 var1x = LogoutSpotsModule.MioType1467.m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(
                           var10
                        );
                        if (var1x == null) {
                           return;
                        }

                        MioType0042 var11 = ((LogoutSpotsModule)NativeBridge.module(LogoutSpotsModule.class)).m$$EfWrN4eUg8hWU34Bzr5deHuO8BKSLsBBffk8rViSQbHnJM8u5xt0f4MMysKwtzDJpOEDhiBtPRmtjSyi5DZdhO5Y5Hk2w4zIR;
                        Float var12 = (Float)var11.getValue();
                        float var2x = var12;
                        int var13 = 1133936640;
                        if (var2x == 301.0F) {
                           int var14 = 1176255488;
                           var2x = 9999.0F;
                        }

                        LogoutSpotsModule.MioType1467 var15 = var1x;
                        Box var16 = var15.b();
                        Vec3d var3x = var16.getCenter();
                        ClientPlayerEntity var17 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                           .player;
                        Vec3d var27 = ((Entity)var17).getEyePos();
                        Vec3d var19 = var3x;
                        Vec3d var18 = var27;
                        if (var18.distanceTo(var19) >= var2x) {
                           return;
                        }

                        var10000x = (LogoutSpotsModule)NativeBridge.module(LogoutSpotsModule.class);
                        LogoutSpotsModule.MioType1467 var22 = var1x;
                        String var21 = this.username;
                        LogoutSpotsModule var20 = var10000x;
                        var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21, var22);
                        int var23 = -104655310;
                        MioType1388 var29 = new MioType1388(
                           this.username,
                           MioType0522.m$$YAFqEmkdGEnFKXUjm8VQOMWS7WXRsO5EjtknJDdEbqA6L8054AtJq3J0bPwQccTozhTfn6mrCV6zn3BJoKCsXcJNGeXJoEylk(var23),
                           (int)var3x.x,
                           (int)var3x.y,
                           (int)var3x.z
                        );
                        Object var25 = null;
                        MioType1388 var24 = var29;
                        var24.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((ChannelHandlerContext)var25);
                     } catch (Throwable var26) {
                     }
                  };
                  int var9 = 1811595261;
                  Runnable var8 = var10001;
                  LogoutSpotsModule var7 = var10000;
                  var7.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var8, var9);
                  return;
               }
            }
         }
      }
   }

   @Override
   public MioContract0124 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(byte[] var1) {
      try {

      byte[] var9 = var1;
      MioType1300 var8 = this;
      DataInputStream var2 = var8.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9);
      DataInputStream var10 = var2;
      String var3 = var10.readUTF();
      DataInputStream var11 = var2;
      String var4 = var11.readUTF();
      DataInputStream var12 = var2;
      String var5 = var12.readUTF();
      DataInputStream var13 = var2;
      int var6 = var13.readInt();
      if (var6 > 20 && var6 <= 600) {
         byte[] var7 = new byte[var6];
         byte[] var15 = var7;
         DataInputStream var14 = var2;
         var14.readFully(var15);
         return new MioType1300(var3, var4, var5, var7);
      } else {
         throw new IllegalStateException();
      }
   
      } catch (Throwable $sourceException44) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException44);
      }
}

   @Override
   public byte[] m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz() {
      try {

      MioType1300 var2 = this;
      MioContract0124.MioType0125 var1 = var2.m$$m8RFBhCBNvndIs2yhqmniTckd2GTWwgp2a6eoMsIgeIu6wEyxNpQU6t0h9G3I9TLfpCkxrsZPM1j6oHl3SP59viLntDWOYNaI();
      String var4 = this.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK == null
         ? ""
         : this.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK;
      MioContract0124.MioType0125 var3 = var1;
      var3.writeUTF(var4);
      String var6 = this.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ == null
         ? ""
         : this.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ;
      MioContract0124.MioType0125 var5 = var1;
      var5.writeUTF(var6);
      String var8 = this.username == null ? "" : this.username;
      MioContract0124.MioType0125 var7 = var1;
      var7.writeUTF(var8);
      int var10 = this.m$$sVX3VEQTS88AkI58GSKi11QGcE1DBYcs84t8OgZDqxA37sn0DlJJGH9qg7TKtyVA8MP6EOWnw2yIB5JJdjyumGm4Q9Po9ZWNc.length;
      MioContract0124.MioType0125 var9 = var1;
      var9.writeInt(var10);
      byte[] var12 = this.m$$sVX3VEQTS88AkI58GSKi11QGcE1DBYcs84t8OgZDqxA37sn0DlJJGH9qg7TKtyVA8MP6EOWnw2yIB5JJdjyumGm4Q9Po9ZWNc;
      MioContract0124.MioType0125 var11 = var1;
      var11.write(var12);
      MioContract0124.MioType0125 var13 = var1;
      var13.close();
      MioContract0124.MioType0125 var14 = var1;
      return var14.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi();
   
      } catch (Throwable $sourceException45) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException45);
      }
}

   @Override
   public short m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg() {
      return 16;
   }

   private static IllegalStateException a(IllegalStateException var0) {
      return var0;
   }
}
