package me.mioclient;

import java.util.Queue;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class WarpModule extends Module {
   private static FakeLagModule m$$zeVsdqq0iKY1XSMz6JgCySUpD0h5IcioVPZE4D4xca7yrMxvANdQ4Xlje2M4zVPyZk8GcpeuPfJFj52QhWx7rXvnET6AG7LSU;
   protected MioType0042 m$$3sKULAMpTKoM1QCKj67Z6D9xtYdaSDwiNJc3BG82sMKvgPF8TWG6DvOQekexSlTYzDf7rW8r2vkofg8xuu44i5IX3njQb5Foj;
   public MioType0042 m$$mGx2aIq8fE7VvagVO2aPT0K1JrrU2bvfUrcvfyHEBu756Y4n3kOOqMBv7jYv55el8dyld1U2Ar1EVMsn2oPGECk6AN7EAjzHl;
   public MioType0042 m$$QmTUkfDJJjIKwyG6uMYrD2m8Xp2KGkjSouGhtdSSIFaHc8tGFW5WZ4UBdElomCcA8lV5qF8zxtd9btYJqtzIHcDeWIH1OGr14;
   protected MioType0042 m$$fUJORZrH5DytqccdZ6JEjn3YkfADUddjspqCBl4eCwA6C0hPlgobfGts7L4hH93zSiu6sWUZ6B4FaXUaCnYYioNlMBgFkXQr4;
   protected MioType0042 m$$rGwV7nwel1cZRCeU8PWsWrKofLvLjDFyD1yI7S07V8Hgp1y6vTgqXjznpzcv9LqLIhou9V4EJCI2S5AHPtBXWL8UBqhJR6MJd;
   protected MioType0042 m$$S3duHHwkINFMcmfNfldUK8dkmhYODdcCDD09Vs4yPLbaHjsCA480MMPEi2H8NSDO7kl5TgWcsQyquWa1T8TrqdhOH9RnI5fJR;
   protected MioType0042 m$$qVdpIq7yA9HxqITEdEdUTbWMa0ZFmv3M49Mn7aQoYWJh34x9ouvHdz8HaJhqb8GbAi7wAlcEPjlVLMe7zfESxcqXxo6T1LMgq;
   protected MioType0042 m$$ma1Km5sSjjDVSsCSi4n2yIOmNiRSTcHF5bcxDOTuUvgpC86t29sc6WpcMOEkHvXEbVkG8sI1rLoAYd0w2haQ57pKcysICNlH8;
   protected final MioType1629 m$$hUok477MsfNT3TxZVN27OibXD6FUqO6eDI7CIcegGxOOpNLE29YL1dphtxbKUw855KZOFb2PlOEFKFddFrVUbWEcfiObeQcFz;
   protected boolean m$$rlwuaL4MqR4I8T6Wxb0EJtXbqkLSHg6lkgexY2DzaJS5u9DnuwdeKpG7qA2Hl9JbpIB3jjvEEHluGUOyqwrj2kBWUFEhEGbqv;
   protected volatile int m$$C1dw22zXlOVj5Zbo944BewsqgckxVcmqpRQ3W8jjE5FytdNDxEB6XLd6sRCrfs4bEfqOIxXRsBKSwHkrRctD35uiPAC1tPPEG;
   private static int protectionSeed = -1029714114;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public WarpModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT, recoveredText$2());
      WarpModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$hUok477MsfNT3TxZVN27OibXD6FUqO6eDI7CIcegGxOOpNLE29YL1dphtxbKUw855KZOFb2PlOEFKFddFrVUbWEcfiObeQcFz = new MioType1629(this);
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$3sKULAMpTKoM1QCKj67Z6D9xtYdaSDwiNJc3BG82sMKvgPF8TWG6DvOQekexSlTYzDf7rW8r2vkofg8xuu44i5IX3njQb5Foj;
      if (var1.getValue() == WarpModule.MioEnum0295.ALTERNATIVE) {
         Queue var2 = this.m$$hUok477MsfNT3TxZVN27OibXD6FUqO6eDI7CIcegGxOOpNLE29YL1dphtxbKUw855KZOFb2PlOEFKFddFrVUbWEcfiObeQcFz.m$$Y5rQyjUHVUyeNxjZJPGMVnsYjtYWLWIc8EV5zyBDVeWMZfap8oft86nGSnXXjX1HjTQjZ3nEFcYO1luvUj2zRd1KpUa6s5iCi;
         int var3 = var2.size();
         return String.valueOf(var3);
      } else {
         int var4 = this.m$$C1dw22zXlOVj5Zbo944BewsqgckxVcmqpRQ3W8jjE5FytdNDxEB6XLd6sRCrfs4bEfqOIxXRsBKSwHkrRctD35uiPAC1tPPEG;
         return String.valueOf(var4);
      }
   }

   @Override
   public void onEnable() {
      this.m$$rlwuaL4MqR4I8T6Wxb0EJtXbqkLSHg6lkgexY2DzaJS5u9DnuwdeKpG7qA2Hl9JbpIB3jjvEEHluGUOyqwrj2kBWUFEhEGbqv = false;
      MioType0042 var1 = this.m$$rGwV7nwel1cZRCeU8PWsWrKofLvLjDFyD1yI7S07V8Hgp1y6vTgqXjznpzcv9LqLIhou9V4EJCI2S5AHPtBXWL8UBqhJR6MJd;
      if (var1.getValue() == MioEnum0996.INSTANT) {
         MioType0042 var2 = this.m$$QmTUkfDJJjIKwyG6uMYrD2m8Xp2KGkjSouGhtdSSIFaHc8tGFW5WZ4UBdElomCcA8lV5qF8zxtd9btYJqtzIHcDeWIH1OGr14;
         Integer var3 = (Integer)var2.getValue();
         this.m$$C1dw22zXlOVj5Zbo944BewsqgckxVcmqpRQ3W8jjE5FytdNDxEB6XLd6sRCrfs4bEfqOIxXRsBKSwHkrRctD35uiPAC1tPPEG = var3;
      }
   }

   @Override
   public void onDisable() {
      int var4 = -528366;
      boolean var3 = false;
      WarpModule var2 = this;
      var2.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(var3, var4);
      MioType0042 var5 = this.m$$3sKULAMpTKoM1QCKj67Z6D9xtYdaSDwiNJc3BG82sMKvgPF8TWG6DvOQekexSlTYzDf7rW8r2vkofg8xuu44i5IX3njQb5Foj;
      if (var5.getValue() == WarpModule.MioEnum0295.ALTERNATIVE) {
         WarpModule var6 = this;
         if (!var6.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            try {
               while (true) {
                  Queue var7 = this.m$$hUok477MsfNT3TxZVN27OibXD6FUqO6eDI7CIcegGxOOpNLE29YL1dphtxbKUw855KZOFb2PlOEFKFddFrVUbWEcfiObeQcFz.m$$Y5rQyjUHVUyeNxjZJPGMVnsYjtYWLWIc8EV5zyBDVeWMZfap8oft86nGSnXXjX1HjTQjZ3nEFcYO1luvUj2zRd1KpUa6s5iCi;
                  if (var7.isEmpty()) {
                     break;
                  }

                  ClientPlayNetworkHandler var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
                     .networkHandler;
                  Queue var8 = this.m$$hUok477MsfNT3TxZVN27OibXD6FUqO6eDI7CIcegGxOOpNLE29YL1dphtxbKUw855KZOFb2PlOEFKFddFrVUbWEcfiObeQcFz.m$$Y5rQyjUHVUyeNxjZJPGMVnsYjtYWLWIc8EV5zyBDVeWMZfap8oft86nGSnXXjX1HjTQjZ3nEFcYO1luvUj2zRd1KpUa6s5iCi;
                  Packet var10 = (Packet)var8.poll();
                  ClientPlayNetworkHandler var9 = var10000;
                  ((ClientCommonNetworkHandler)var9).sendPacket(var10);
               }
            } catch (Exception var12) {
            }

            Queue var11 = this.m$$hUok477MsfNT3TxZVN27OibXD6FUqO6eDI7CIcegGxOOpNLE29YL1dphtxbKUw855KZOFb2PlOEFKFddFrVUbWEcfiObeQcFz.m$$Y5rQyjUHVUyeNxjZJPGMVnsYjtYWLWIc8EV5zyBDVeWMZfap8oft86nGSnXXjX1HjTQjZ3nEFcYO1luvUj2zRd1KpUa6s5iCi;
            var11.clear();
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      MioType0515 var2 = var1;
      if (var2.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
         MioType0042 var3 = this.m$$3sKULAMpTKoM1QCKj67Z6D9xtYdaSDwiNJc3BG82sMKvgPF8TWG6DvOQekexSlTYzDf7rW8r2vkofg8xuu44i5IX3njQb5Foj;
         if (var3.getValue() == WarpModule.MioEnum0295.ALTERNATIVE) {
            int var5 = -1913066516;
            WarpModule var4 = this;
            var4.m$$4dFuU8OtDH5Zuds2JNPZWrar4by66LEzolVLA4BttUbhADZBXxi1tVBmG7fqUFsEVYGUsODZcfn8mzNwcXyRLdJ7xiRdF5Eq9(var5);
         } else {
            int var7 = -1723565897;
            WarpModule var6 = this;
            var6.m$$csXEKVnj5E5DiSigPOEVi0Oa83MGtTaP58ylN1486eqqa5ss9OFJ37pPPqad5NWg24OqnhhlfeV914gpsk5xpdysLpd7Lu1X3(var7);
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket) {
         this.m$$rlwuaL4MqR4I8T6Wxb0EJtXbqkLSHg6lkgexY2DzaJS5u9DnuwdeKpG7qA2Hl9JbpIB3jjvEEHluGUOyqwrj2kBWUFEhEGbqv = true;
      }
   }

   private void m$$4dFuU8OtDH5Zuds2JNPZWrar4by66LEzolVLA4BttUbhADZBXxi1tVBmG7fqUFsEVYGUsODZcfn8mzNwcXyRLdJ7xiRdF5Eq9(int var1) {
      Queue var2 = this.m$$hUok477MsfNT3TxZVN27OibXD6FUqO6eDI7CIcegGxOOpNLE29YL1dphtxbKUw855KZOFb2PlOEFKFddFrVUbWEcfiObeQcFz.m$$Y5rQyjUHVUyeNxjZJPGMVnsYjtYWLWIc8EV5zyBDVeWMZfap8oft86nGSnXXjX1HjTQjZ3nEFcYO1luvUj2zRd1KpUa6s5iCi;
      if (!var2.isEmpty()) {
         int var4 = ((-1641296809 + (protectionSeed ^ var1) ^ 30) >>> 10 | (-1641296809 + (protectionSeed ^ var1) ^ 30) << 22) - (var1 << 16) ^ 199295;
         WarpModule var3 = this;
         if (var3.m$$8FEmC3zF1v6OjHbx6Fp5tgFZGKtEer736G0oeDxRgW8i1yk1w7SJSxoj6uofdfrMrPX3aBlhcd966qXCRSVZscRqVkr1zaMBG(var4)) {
            MioType1530.MioType1531 var10000 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
            MioType0042 var5 = this.m$$mGx2aIq8fE7VvagVO2aPT0K1JrrU2bvfUrcvfyHEBu756Y4n3kOOqMBv7jYv55el8dyld1U2Ar1EVMsn2oPGECk6AN7EAjzHl;
            Integer var6 = (Integer)var5.getValue();
            float var9 = var6.intValue();
            WarpModule var8 = this;
            MioType1530.MioType1531 var7 = var10000;
            var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9);
            ClientPlayNetworkHandler var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
            Queue var10 = this.m$$hUok477MsfNT3TxZVN27OibXD6FUqO6eDI7CIcegGxOOpNLE29YL1dphtxbKUw855KZOFb2PlOEFKFddFrVUbWEcfiObeQcFz.m$$Y5rQyjUHVUyeNxjZJPGMVnsYjtYWLWIc8EV5zyBDVeWMZfap8oft86nGSnXXjX1HjTQjZ3nEFcYO1luvUj2zRd1KpUa6s5iCi;
            Packet var12 = (Packet)var10.poll();
            ClientPlayNetworkHandler var11 = var21;
            ((ClientCommonNetworkHandler)var11).sendPacket(var12);
            return;
         }
      }

      Queue var13 = this.m$$hUok477MsfNT3TxZVN27OibXD6FUqO6eDI7CIcegGxOOpNLE29YL1dphtxbKUw855KZOFb2PlOEFKFddFrVUbWEcfiObeQcFz.m$$Y5rQyjUHVUyeNxjZJPGMVnsYjtYWLWIc8EV5zyBDVeWMZfap8oft86nGSnXXjX1HjTQjZ3nEFcYO1luvUj2zRd1KpUa6s5iCi;
      if (!var13.isEmpty() && !this.m$$rlwuaL4MqR4I8T6Wxb0EJtXbqkLSHg6lkgexY2DzaJS5u9DnuwdeKpG7qA2Hl9JbpIB3jjvEEHluGUOyqwrj2kBWUFEhEGbqv) {
         WarpModule var20 = this;
         MioType1530.MioType1531 var19 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
         var19.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var20);
      } else {
         WarpModule var15 = this;
         MioType1530.MioType1531 var14 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
         var14.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var15);
         MioType0042 var16 = this.m$$ma1Km5sSjjDVSsCSi4n2yIOmNiRSTcHF5bcxDOTuUvgpC86t29sc6WpcMOEkHvXEbVkG8sI1rLoAYd0w2haQ57pKcysICNlH8;
         Boolean var17 = (Boolean)var16.getValue();
         if (var17) {
            WarpModule var18 = this;
            var18.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
         }
      }
   }

   private void m$$csXEKVnj5E5DiSigPOEVi0Oa83MGtTaP58ylN1486eqqa5ss9OFJ37pPPqad5NWg24OqnhhlfeV914gpsk5xpdysLpd7Lu1X3(int var1) {
      int var4 = (-778317036 ^ var1 >>> 4) - -176110844 ^ protectionSeed & var1;
      WarpModule var3 = this;
      if (!var3.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var4)) {
         WarpModule var6 = this;
         MioType1530.MioType1531 var5 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
         var5.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var6);
         int var9 = (-691791084 + (~var1 & protectionSeed) ^ var1 >>> 3) - 176110840;
         boolean var8 = false;
         WarpModule var7 = this;
         var7.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(var8, var9);
         this.m$$rlwuaL4MqR4I8T6Wxb0EJtXbqkLSHg6lkgexY2DzaJS5u9DnuwdeKpG7qA2Hl9JbpIB3jjvEEHluGUOyqwrj2kBWUFEhEGbqv = false;
      } else if (this.m$$C1dw22zXlOVj5Zbo944BewsqgckxVcmqpRQ3W8jjE5FytdNDxEB6XLd6sRCrfs4bEfqOIxXRsBKSwHkrRctD35uiPAC1tPPEG == 0
         || this.m$$rlwuaL4MqR4I8T6Wxb0EJtXbqkLSHg6lkgexY2DzaJS5u9DnuwdeKpG7qA2Hl9JbpIB3jjvEEHluGUOyqwrj2kBWUFEhEGbqv) {
         WarpModule var11 = this;
         MioType1530.MioType1531 var10 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
         var10.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var11);
         MioType0042 var12 = this.m$$ma1Km5sSjjDVSsCSi4n2yIOmNiRSTcHF5bcxDOTuUvgpC86t29sc6WpcMOEkHvXEbVkG8sI1rLoAYd0w2haQ57pKcysICNlH8;
         Boolean var13 = (Boolean)var12.getValue();
         if (var13) {
            WarpModule var14 = this;
            var14.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
         }

         int var15 = ((1888381408 + (protectionSeed - var1) >>> 6 | 1888381408 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
         int var18 = Integer.reverseBytes(var15) ^ protectionSeed;
         boolean var17 = false;
         WarpModule var16 = this;
         var16.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(var17, var18);
      } else if (this.m$$C1dw22zXlOVj5Zbo944BewsqgckxVcmqpRQ3W8jjE5FytdNDxEB6XLd6sRCrfs4bEfqOIxXRsBKSwHkrRctD35uiPAC1tPPEG > 0) {
         MioType0042 var19 = this.m$$S3duHHwkINFMcmfNfldUK8dkmhYODdcCDD09Vs4yPLbaHjsCA480MMPEi2H8NSDO7kl5TgWcsQyquWa1T8TrqdhOH9RnI5fJR;
         Boolean var20 = (Boolean)var19.getValue();
         if (var20) {
            boolean var2;
            boolean var10001;
            label33: {
               FakeLagModule var21 = (FakeLagModule)NativeBridge.module(FakeLagModule.class);
               var2 = var21.isToggled();
               ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((Entity)var22).isOnGround()) {
                  MioType0042 var23 = this.m$$qVdpIq7yA9HxqITEdEdUTbWMa0ZFmv3M49Mn7aQoYWJh34x9ouvHdz8HaJhqb8GbAi7wAlcEPjlVLMe7zfESxcqXxo6T1LMgq;
                  Boolean var24 = (Boolean)var23.getValue();
                  if (var24) {
                     var10001 = false;
                     break label33;
                  }
               }

               var10001 = true;
            }

            int var27 = ((-91515132 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-91515132 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1029714097;
            boolean var26 = var10001;
            WarpModule var25 = this;
            var25.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(var26, var27);
            if (!var2) {
               return;
            }
         }

         MioType1530.MioType1531 var10000 = MioClient.m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr;
         MioType0042 var28 = this.m$$mGx2aIq8fE7VvagVO2aPT0K1JrrU2bvfUrcvfyHEBu756Y4n3kOOqMBv7jYv55el8dyld1U2Ar1EVMsn2oPGECk6AN7EAjzHl;
         Integer var29 = (Integer)var28.getValue();
         float var32 = var29.intValue();
         WarpModule var31 = this;
         MioType1530.MioType1531 var30 = var10000;
         var30.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31, var32);
      }
   }

   private void m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(boolean var1, int var2) {
      MioType0042 var3 = this.m$$S3duHHwkINFMcmfNfldUK8dkmhYODdcCDD09Vs4yPLbaHjsCA480MMPEi2H8NSDO7kl5TgWcsQyquWa1T8TrqdhOH9RnI5fJR;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4 && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null) {
         FakeLagModule var10000 = (FakeLagModule)NativeBridge.module(FakeLagModule.class);
         boolean var6 = var1;
         FakeLagModule var5 = var10000;
         var5.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6);
      }
   }

   protected boolean m$$8FEmC3zF1v6OjHbx6Fp5tgFZGKtEer736G0oeDxRgW8i1yk1w7SJSxoj6uofdfrMrPX3aBlhcd966qXCRSVZscRqVkr1zaMBG(int var1) {
      Input var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
      Vec2f var3 = var2.getMovementInput();
      if (!(var3.length() > 0.0F)) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var4).getX() - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastX == 0.0) {
            ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((Entity)var5).getY() - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY
               == 0.0) {
               ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (((Entity)var6).getZ() - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastZ
                  == 0.0) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public int m$$gIQxzYnCyl2GBsGPB4NS7YtvHgdFH9ex8aEluumZXgYpf0nCTe4qllCmB1xHr1V8EcD9WfN1xacIfOIbWKEIZUujoQvbsDudA(int var1) {
      MioType0042 var2 = this.m$$3sKULAMpTKoM1QCKj67Z6D9xtYdaSDwiNJc3BG82sMKvgPF8TWG6DvOQekexSlTYzDf7rW8r2vkofg8xuu44i5IX3njQb5Foj;
      if (var2.getValue() == WarpModule.MioEnum0295.ALTERNATIVE) {
         Queue var3 = this.m$$hUok477MsfNT3TxZVN27OibXD6FUqO6eDI7CIcegGxOOpNLE29YL1dphtxbKUw855KZOFb2PlOEFKFddFrVUbWEcfiObeQcFz.m$$Y5rQyjUHVUyeNxjZJPGMVnsYjtYWLWIc8EV5zyBDVeWMZfap8oft86nGSnXXjX1HjTQjZ3nEFcYO1luvUj2zRd1KpUa6s5iCi;
         return var3.size();
      } else {
         return this.m$$C1dw22zXlOVj5Zbo944BewsqgckxVcmqpRQ3W8jjE5FytdNDxEB6XLd6sRCrfs4bEfqOIxXRsBKSwHkrRctD35uiPAC1tPPEG;
      }
   }

   boolean m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var2).getEntityPos();
      double var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastZ;
      double var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY;
      double var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastX;
      Vec3d var3 = var10000;
      return var3.squaredDistanceTo(var4, var6, var8) > 0.0;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "s\u00c9k\u00b7\u00fb\u0007\u00c6\u0084\u0093\u00b3\u00d0\u00d9Q\u00e1\u00ccy\u0002\n}B\u00e4\u0090iO\u00c6\u00c0\u00c4\u0091\u00da\u000b\u0094\u00e9{r?2so\u00a4k\u00b7\u00ee\u000e\u008d\u00b5'\u009e%T\u00efR_\u0017\u00ef\u00cc\u00bc\u00e4*\u00c1\u00d6\u001b\u00be\u00a1\u009e\u0016f.cF\u00f9\u008a\u009d\u008f\u00fef\u00fe\"",
         "\u00b8\u0094\u008e\u00bd\u00ad\u00d9\u00c18\b",
         "t\u00b0A+"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         -7383631033521013961L,
         -6519077437625299340L,
         8884996752299487770L,
         -457336889940883750L,
         -927169245765144721L,
         -1047931276796431700L,
         -3208991283085283935L,
         576812558759641633L,
         2946959983917217276L,
         -7226446856607735956L,
         -5119535902551976322L,
         8008390191281861894L,
         5000448638934492743L,
         -5699777761084968226L,
         -5957845094721764710L,
         -1216852932914383382L,
         -826559004956212516L,
         7394662583282096877L,
         6417555094104812877L,
         4157806592767711413L,
         666483116959260809L,
         1140377786339451944L,
         316689099995421039L,
         -1477614787831195318L,
         -691848335795627870L,
         6531762408082400220L,
         -3205611734752035462L,
         -7468329372816743785L,
         357594810731167107L,
         8485986942048184139L,
         -593649395594992589L,
         -1070800099667747252L,
         -1636465407138461590L,
         -5854898489373818267L,
         3629503356254583749L,
         4915365643094087584L,
         2272897141603875028L
      };
      g = var2;
      Integer[] var3 = new Integer[37];
      h = var3;
      long[] var4 = new long[]{1900649000899392697L, 9066587901351274656L, 1919175254052735342L};
      i = var4;
      Long[] var5 = new Long[3];
      j = var5;
      Object[] var6 = new Object[]{
         "0lW\nS\u00190l@V_\u0016*'@H_\u0003-V\u0014\u0010\b",
         "~KsI\u0015z~Kd\u0015\u0019ud\u0000d\u000b\u0019`cq5SK",
         double.class,
         "\u001bE-\u0010KZ\u0015Lj\u0018LAXM'Ycg\u001apI.t\u0007AaH/VG>ujL\u001bbEMN+h\u0003;tr\u0016wb0YM-Qs\u0005ZF\u000erQGw4\u000b\u0017P\u0018Hf\u000e\u0013]\u0017\u0010V\u0011tp\u001fNk1\u0012s\u0004\u0011qKn|\u0012\u0010h\u0016\u0015e\u001eaq\u0015AD$yb\u0018h_\u0018b6\u0013s",
         boolean.class,
         int.class,
         void.class,
         "\nrpj=_\u0001}a%Z]\u0014vana",
         "\u0001yZ\u0000\u0016X\u000fp\u001d\b\u0011CBqPI\fy\u0016m\r;9P>z\u0006\u0002(zYS\u0016]1e5X\u00184=a\u0001N\u0018(,@8f-\u001b6q\u000fi\u0005(\u001c\u0002\u000e$.'>]\u000bY\u00017&n.U>\u000bG_&o\u0011\f-M>v-\b7c\rT\u0002\u001c\u001aQ_r\u0000\u00192X=%L9\u0013\u0000\u001c]\fUJ",
         "V%P F[X,\u0017(A@\u0015-Zind\bq<\u000bGVix0\b\u001fWU\u0017\u0007%A\u0007Ny\n\u0001xWw,\u001c\u001fKX\u000e(5{UzU,\u001a5\u001b`x/\u001c?\u001a\u0002p/\u0006)A_s\r0\u001fAA\u0003u\u000f*e\u0001X\u000bI\u001d\u001a\u0004J\u0013I\u0007lD\u0003\u0001\u0011\f}Gc4\u0013\u000eJ\u0000\f,F\u001bw",
         "X\u000e:\u0007j8S\u0001+H\u0006;]\u0003)\u0007*",
         "X\u0002-\u000bW8V\u000bj\u0003P#\u001b\n'BL\u0001O\u000b2\u001ej\u0012B\u00007\b\r5{Q3\u0013f\u000eC\u00167\t\u007fg\u0006_s,y&y\u0011GV\t\u0000B&F\nO\u001ew-:\u0014I2\\?{\bu=\\\u0016;7jdX\u00144\u0003t;xSd1U8_5g\u0001H3\u0004\fR#n\u0005\u0003UGVgnB(j0J",
         float.class,
         "OSs\u0015\u0006|AZ4\u001d\u0001g\f[y\\_Dll)\"\\rg\\d\u000f\\*\u0010\u00045\u0013#iHF\t69|\u0011s\u0015?'cPQ.6\u001cz[{\u0011\u001b\u0006^xF6\r5}\u001a^m\u000b[{fZo)\u000eFVb\u001bL.xmU9\b)!xe\u0005=7Cknd>&Xm\u000ek\u001f\u001ekOY:1\u000b",
         "iG}xrcbHl7\u0013miChm",
         "A\u000e^Pv<A\u000eI\fz3[EI\u0012z&\\4\u0018J*",
         ")6~59c)6ii5l3}iw5y4\f=/`",
         "K&u\u001dUlE/2\u0015Rw\b.\u007fTy@Q\u0006>\u001cw5i.\u001eCPDI'\n\u0016r;\u0010\u0004?\u001bERTt,\u0004\tmD03&uFh%=7~Ldt.\u001a~L~\u0007<\u001a]PU\"\u000f7}Tc42HqJw!01v4\u0014$3&\nZR\u0013\u0011\u001c[e\u0012\u0016l=pfrz\u001e=}",
         long.class,
         "_:\nv\\nA2\u00109#nP.\u0019",
         "7P\u0013\fP\u00157P\u0004P\\\u001a-\u001b\u0004N\\\u000f*jQ\u0011\t",
         "@_(C(7@_?\u001f$8Z\u0014?\u0001$-]enX|h",
         "\u0011IuO\na\u001aFd\u0000wy\tAmI",
         "'T}_6k)]:W1pd\\w\u0016,k\u001dP$W<<{Y%e\t3$a\u0007F*E\b\u00017K(HrC D3a#ybB67\u0006s\u0004P\u0016j{\b5\u0001nN#B\u0003s\bh\u0019H\tA/V$S\u001eU2e\u0013\u0000`\n\u00073|\u007f\u0015\u0003\u00075\u0013@\u0006~%v\"|&F*P~SaTg",
         "Z]Av%iTT\u0006~\"r\u0019UK?\u0004|gp\u0006o8GFS(S5n`S\u0007s j\u0004^\\X\u000e2eh'+\bO\u0005T\u0006r$Npj.sua\\\t[v\u0019b_H\u000e}ySMb^]<qZ\u007f\u0003U\n6OV\rR\u0006oAv\"-)vP\u000f\u0017I=TEQ\u0005#\u001fL`}\u000eb\u001e",
         "$qH\u000f%m*x\u000f\u0007\"vgyBF\u0019e &64+T\u001eq+U\u0005:\f!\u001e\u0013\u001dk}#\u000e\u00179v1 )4\u0006@>lU\u0011\u000eI/z/%\u001fP d%P\tG @>\f\u001cC3G\u0010\n\u0015qxL\u001e\u0014=hzc> 9x\fBU\u0003/33_\u0010\u0014\u0005{?`Q+\u007fa\u0000E3\ty",
         "o-P\u0011@\u000ba$\u0017\u0019G\u0010,%ZXF 4\u0006L\ny\rMz.\u001bb1x%\u001d3Z2f*$Ll\\`\u000e+Ox0:\u00189\u001dB\tx!6%m/L91Im/L2I\u0018MS3z<)\u0011\u0000N\f\u0011\u001dS3D\u0001\u0012EYUx=\u0014\u0018{+N2<*]\fO/K&m0;;-\t\u007f",
         "c\\\u001fAg(f\u0005\u001eT\u0015*uO\u0017v-)\u0002\u0002\u0013~y62\rVKl\b\u0017X\u0007[d\u00020\b4\u0006xr<Y^\u0005U\r '#]d&98\tVzv\u0012 VcD\u007f(>/t-\u0014i\u0006,~J\u0003\u00193UVq\u0013i'\u0007is\u0012a %\n+\u0017\u0012<\u0014\u0004s0?\b\f\\lp\"'\u0013;/02\\\u0000Em?<\u0001n\u0007,0g\u001f\u0012]*t<cRXot#\u001a\nA\u007f&Y",
         "\u007fmJpC)z4Ke1+i~\u0007f\u007f3\u0018b|v}\u000ex\u0000FfJt\u0007\u0014cXn4,(\u0007`@p{\u0016vxV*\u001b\u0016r6{29\u000fQjx\u0002\u0017\u0018kzPw9\fqo~q++fDJ\u0003\u001b\u0003tWJ\t\t\u0000PdW~  }uZ\u001e4\b\u007ffsq53af\u007fs\b+\n\n\rw:lGvWq~7;6R4~(BnK$,R",
         "\n\u0007D\u001f}#Q\tH\"\u007f>G\b]NMl\u0000Q\n\u0013\u001a*A\u0018\u0000Yz\"K\f:",
         "\fTjJ`rI\ngF\u0018vWHES|j\\4'\u0003g)MH}\u0005#r1",
         "M\u0001~ox&\fC+k\u0019y\\W,NUdNE&{hE,\u0017\u0005U\u007fl>+8h`XK\n\u0012iXE)\u0012\u0001l}#5\u0018\u000eb%QO'\u007f2v@(&x@EU6\u001e\u000frx!\u0013'yERmN?\rfXZ\u0012\u000b}3{Q5\u00008`G@95~2^nHC?4PZ<\u001c\u001e\u000b'q\u001a\u001d=4fq\u0017\u001dB7zfK\u0001;ocv\u0019{",
         "75W/{H#iIj\u0000V0sOuldf2\u0012\"<3mm\u001e*e\taoW,\u0000",
         "\u007fT6z\"< \tqvN`cI5a\u007fK2YfL)z\u000b'iE\rZ\u0013\bKatJ\rYte#;2Unc\u000fO\u0014'Ji(H\u00144tv\bt0\u0014eK$Dr\u0000kH3e.+BX%~=?b\u007f\tU~;hF\u0017J~\u0000F7\u0013A \u0019d^\u0004]-[Mh1L\u0017,p\u0006rf5^s\u007f*\u007f%\f\t",
         "I(\ng0T\b(\u0007gO\n\f\u0019\u0007n \u000f\u001a)`;0\u0000H+\u001ey?\u000e\u0015E",
         "\u007fNcCoHfE)^\u000bJ3R\u0018GSJg\"lhJ\u0012X;\u001eB3}B2\u001b\u007fo`y2\u0019\\TIz>\u000ebo\u007f{\u0002?|Ef$8<HD~P8+rucF'\u001esz]]:\tD[c&Ab\u001bYty7+s:qr\u00033}ILsN4GS\u0012y\u0013\u001fBfa\u007f\u0011\u0010\"kJv\u0010._1_{\fR",
         "\b\u000bo\u0018-;_J;\u0017L\t'IT)-0\fR8\"qb\u001dqZ<s\u0002:Va\u0003)c^qb\n=c:q?\u0018\u0005\u0000\u0012oUE3\u0002*|l\u00131?!\u000foD\u00026-VJ\u0002\u0000!:^X$\u0014 <a42\b>#\u000eg\u0002>5_rb%\u001c\u001d\r\bT#\f0)vuA\f+\u0003}Ex'*\\Ru\n(8\u001dW\u0005Du$]My\u001es`\u00061",
         "\u000f.{u\u0003t\u001dj~.dpL<Sl:.\tpr)](\u000fwzv+T\u001as_d6q<R|X:v8z|JUm\u0012a\u007fD>,Xn\\kT/\tTtV=~X-${#Q9SwP\u0018L\tJTjUM+(\u007fS\u001eR\u0003sb~\u0002X8zU.\u001c[\u0012uDp\u0005,\u0012AR\u0014\trQms*\u0014j\u001ap\u001e",
         ";Q\"%\r\u0015g\u001c!\"}@3\f+f}\u00174\u001byf\u0004O-\u000b+\u001c",
         "`X1kgNn\u0005$1^W`I.m2e0\u000fq:a2`R\u007fw3\f}J4j^\u000enOup'Vw_'\n",
         ",6\u0014kru$<\u0000Qlx),\u0003=^,mvTQ0t/>Yhrol0dhho'q]*s,)L]0sghu\u001f+0iUu\u0005+{(l7\u001ehu\u0015",
         "?x%\u0007-Z:!$\u0012_X)k/6.\u0004W<\rGn\r`\u0017\u0017\u0004;o^;o\u0017a_J'e\u0016\u0003Yh!m\u0000\u0003GK\u00020\u0010or[\u001c>\u0006&w^\u0016%9-|t\t1M\u000fLW?:>=fe,?\u001e8}[?1\u0007\u001es@>6\u00121\u0005=\u0019$\u0007\u0005du%dF6lH#\u0012}c\u0004zy(\u00019\u0002>\"TG V:)*\u0005/XgG",
         "\u0002NG\u0005r\u0003\u0002\u001bH\u0001\u0011S^WzSuA^+M\u0003l\u0004\tR\u001aWl\u00043",
         "\u0006\n\u0017,HhCT\u001a 0wV\u0014\u000b&K`q\u001b\u001a1K\r\u0007S\u0019bLq]U]901\u0002\u0015X Lk\u0004Q\u0003\\",
         "%esUK\ny(pR;L.1wlR\r4m)\u0015\u0005Y4m\u0013",
         "}z\u001f{w\u001dx#\u001en\u0005\u001fki\u0005zU7\u0004\u001b\bc87z\t\u000fZd\u0015\u001f\u0002#_dB\u0000,^:@5;\u0019\u0007Y8J6!(89Jy(\u0017xlG<>_FK8|z\u0016Y]\u0003.)SGZ\u0015}y)xc\u001a'!\u0000l[K~y\u0001y~\u0019z5\u0016mt\u0001\u0003=\u0002>A\u0007~\u0015U\u00019C8{\u0012}cE| n=f\u0000|?\u0017e\u007f\u0010.E",
         "m5t&N\u0004htf=,\u00015mo5E\r\fco%Akhu`gB\u0015*zn:,",
         "\u0010p\n\u0019a\u000fL=\t\u001e\u0011J\u001d2\u0007 -\b\u0003~\u0016\\w\u000eG%j",
         "lp'W\u0017\u00023-`[{^pmbZ\u001cG\u0010\u0019]Y9c&\u001c^uA\u0006\u0005\u001bgB%J\u0005-gj$T6-Di\u0005\u00070\u000byb1k'!#z\u0003P3\u000fwO\u0007E\u001e!}RFA\u001a=%\u0010\u0006\u0001 \u0019\"t\u0003v$:\"d?@6=}F\u0015q\u0018(E\u0011>ja~uP\u0016U-\fJ+AD7~vU\u0003K9#\u0018\u0017\u0018Ag;aO\u0001Q5A",
         "\u001f6xjZ)\u001aoy\u007f(+\t%9^e+n2{^\u00110\u001bNkPB>\u001bGq-T!k[FST\u0003Hs6+\u0016\u0001\u001dnd\\X\u0014JV9q\u0011?F0v/s\f~ynr\u00163Bge~R\u000b_QY+A\u0004Aib|\u0019p\u001bpY[r\u0015{[r{r7{js)Z'`CF\u0010\u0014wZ7ulNq\u001el\t*W%\u001agwhX+G\t",
         "}];\u0001\u0001qy\u0001x\u000bqz0\u001dD6\u0001s&\u007ft\u0012MoaN_.;mg~X\u000e)\\~t_ ANw\t6+\u001f{Z\u00016\u000b:`_Kf9\u001dG[i[!\u0012['U;\u0016+ fxd,\nYf\bX/\u0001v|tzSAT[pCS8NN\f8;\n\\x\fo\u0000;qC\tBkK`w\u000eh\u0015\toyS\u0006",
         "\\'nnuz\u0007)bSwg\u0011(w?E0Vs)c\u00123\f2bn+q\u0017qlS",
         "\rW<\u0019B*Q\u001a?\u001e2u\u001a*9XNea]#K\rz\u001f\u001f,EP\u0014",
         "\u0012\u0017DQ\u0016OSU\u0011Uw\u0010\u0003A$u&\u001e}P\u001ei\u0011\u0014O\u000e\u0011U\u0016\ba<!P;\u000fs\u0003DX\nOc&!I;\u0013W\u0004\u0000J>>@(\u0001\u000e\u0016\tR?@HN\nD?Ij\u00120d<:\r,\t\u0010\u0010\u0019j\u001d\u0018h6\tl',u\b>^\u0014'T(\u001fl\u000b.A\u0013\u0003\nH3e\f=5I\u0018E\u000b\u0007\n\b\u0018H\u000bx\u0005\u0015D\u0017\bB\t\u0017\r\u0011mDV\rNU\u0014\u001cO\u001d\u001c/",
         "hYTd\\&?\u0018\u0000k= x\u0006cyb\u0000~_fNa\u001f@\nYIS\u001aR\u001eP}a\n_?_XO\u001fj$d\\~\u001e:,[5Q%N\tGZ_&<\u0004\u0005Eb\u0019;$\u0001N`%g[UBS\u0016X\u000f\u0002\\\u0000=I\u001d@v\u0004zM\bzIY\ty\u001eavQ,B8pIG<x\u0007L\u0004T\u007f~[\u0004}\u0003+~[>8^<8\u0019G`G,jc",
         "P\u0016/:;P]M}o\n\u0004W[tmf6\u0001\u001e.:\n\u000b\u0000_)qq\u001f\\Al\n",
         "`\u001eZ\u0004\u0002@;\u0010V9\u0000]-\u0011CU2\njJ\u001d\u0006e\t0\u000bV\u0004\\K+HX9",
         "| rDnb\"'g]Vz{!}Q\u0011j\u0012y9Chxn#?\u00073\u0004| rDnb\"'g]V",
         "(x$\u0002K\u000esv(?I\u0013ew=S{D%'`\u000f,Df|eQR\u0006ir8?",
         "S2g\"V\u0007\b<k\u001fT\u001a\u001e=~sfMYf#&1N\u0003'k\"\b\f\u0018de\u001f"
      };
      m = var6;
      String[] var7 = new String[60];
      var7[2] = "java/lang/Double";
      var7[4] = "java/lang/Boolean";
      var7[5] = "java/lang/Integer";
      var7[6] = "java/lang/Void";
      var7[12] = "java/lang/Float";
      var7[18] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Warp";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to dash forward after standing still for a certain amount of time.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "tickshift";
   }

   public enum MioEnum0295 implements MioContract1193 {
      PLAIN("Plain"),
      ALTERNATIVE("Alternative");

      private final String m$$jyweVOWJg3FnIWDQuKeHVkoIftO9RXjrLdCUCKl2Al6pKsGtHBjhR5qRJNpg5d4V9H9CbjYaBQ2kI7MnNptJ7KY8GpFocKXlc;

      MioEnum0295(String var3) {
         this.m$$jyweVOWJg3FnIWDQuKeHVkoIftO9RXjrLdCUCKl2Al6pKsGtHBjhR5qRJNpg5d4V9H9CbjYaBQ2kI7MnNptJ7KY8GpFocKXlc = var3;
      }

      @Override
      public String getName() {
         return this.m$$jyweVOWJg3FnIWDQuKeHVkoIftO9RXjrLdCUCKl2Al6pKsGtHBjhR5qRJNpg5d4V9H9CbjYaBQ2kI7MnNptJ7KY8GpFocKXlc;
      }

      // $VF: synthetic method
      private static WarpModule.MioEnum0295[] m$$7kNm7EjKdsKn0vSr3VTLrAw4JDEj4lRRXtyqxFvYjZbds7K69ET6H6rLWO2uNhcQpAz5CUQfUBwufHPxm5HM086bnU3yNNSiP() {
         return new WarpModule.MioEnum0295[]{PLAIN, ALTERNATIVE};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private WarpModule m$$0gZUglM4mB5JazRRm5UYX1IUcabMuWuPZJU3m4wnNzIyr0rZKH1tem2f0le5znF6582GhWLag3fpIAgNPVSkUWu7FxX1jGrsS;

      public VisibilityRule01(WarpModule var1) {
         this.m$$0gZUglM4mB5JazRRm5UYX1IUcabMuWuPZJU3m4wnNzIyr0rZKH1tem2f0le5znF6582GhWLag3fpIAgNPVSkUWu7FxX1jGrsS = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$0gZUglM4mB5JazRRm5UYX1IUcabMuWuPZJU3m4wnNzIyr0rZKH1tem2f0le5znF6582GhWLag3fpIAgNPVSkUWu7FxX1jGrsS.m$$3sKULAMpTKoM1QCKj67Z6D9xtYdaSDwiNJc3BG82sMKvgPF8TWG6DvOQekexSlTYzDf7rW8r2vkofg8xuu44i5IX3njQb5Foj;
         return var2.getValue() == WarpModule.MioEnum0295.PLAIN;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private WarpModule m$$GipLh2894tgKwjpWJ8iN5vK7vf6tP4o4EmvfjYn1uycj0WjbiRXjjCcN29UjkLpVFNkp10BnaEyRDFJ2iqUmqTecmI0DUDTrW;

      public VisibilityRule02(WarpModule var1) {
         this.m$$GipLh2894tgKwjpWJ8iN5vK7vf6tP4o4EmvfjYn1uycj0WjbiRXjjCcN29UjkLpVFNkp10BnaEyRDFJ2iqUmqTecmI0DUDTrW = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$GipLh2894tgKwjpWJ8iN5vK7vf6tP4o4EmvfjYn1uycj0WjbiRXjjCcN29UjkLpVFNkp10BnaEyRDFJ2iqUmqTecmI0DUDTrW.m$$3sKULAMpTKoM1QCKj67Z6D9xtYdaSDwiNJc3BG82sMKvgPF8TWG6DvOQekexSlTYzDf7rW8r2vkofg8xuu44i5IX3njQb5Foj;
         return var2.getValue() == WarpModule.MioEnum0295.PLAIN;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
