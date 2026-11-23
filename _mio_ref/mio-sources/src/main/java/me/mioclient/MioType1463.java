package me.mioclient;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerInputC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec3d;

public final class MioType1463 implements MioContract1416 {
   private double m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8;
   private double m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n;
   private double m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK;
   private boolean m$$OlomjS8YY5VikKN3GmFARWlPzEs9Z8NKsQYVLr1WhC84TzfEBqfPEFGOUniWHd4zCI8r6osHXQj4JMb9w0taO3s8VaWYI1nDP;
   private boolean m$$3JVYq2AHM2ZEMs89VRxkwm15DaOnG72B6Y3MflJZPYT9On8zSQKnoh5JoP2laclnnKRx1PjWNBSbqHMenAWKlNGo81kaj4CDh;
   private boolean m$$bgvGEchUBKhnGM2gCrtdz75As4pR4kIC5pYLQmtj7L352fRNgIb6XEp0h5hWIxoMcyNsokhHUMi66bkRupss75Vew3OrZSgjA;
   private boolean m$$0w86jnE2He7BeNMkJK1PRVpEqk9RAlgDzDbgDwTAo06j2HV2YJifleDc1isFSCeTuFEoDRNwajChIXTjBksaS2l9s9YdubwdO;
   private double m$$in2rohtXnnA640iGy96aqsbLHtgw0n0dU6Hs8Vr8X3kJh4Zd3WMQRILoUIaF6trVXHfBM1B6liHgDXDu4PrUqN2bWcPoq6Es1;
   private double m$$VMCvPOK3FC8DK8LjRXIn1meLjcgnaFHfsTdgphgANNwYBzddYyKXZ10tlV12agFLWb4tsTucMy2j7DZ5eNtHg3WTVNZQ5yL0V;
   private double m$$FVaVYIW175LPktMWVnNNy7pfeutzIiKHugYSf1VOqS3J7W4nSW0ZG3XGshZ2Hc3Z6Ky5mt2kyIEN9HXEhdQBujsqfYhBdLF7c;
   private int m$$w8H9pyXPmbd3HcnFmd5CA4wpBDhGtMviqibk6S20GTlh0Q25KjOn36KezFwOvuwaxvLN8f2EWpQI175NFoFFdIUwrjfCjqd6z;
   private int m$$PlMUFEE9cdXCZYc0bztdFk2E6v5WGA8SYsmUtVM5f3blz7Dg0TFAbRyBWlK3cHtsqatFaInooRF8N0zfhPN5AZKLGimNQWs5D;
   private float m$$vmbvrglC54eDaNBmpVdQABfvWj1BiX5yyQ3Itwm9ct9BPWQueiLp8YzD1DkypJ6IVpegsA6WOqoX6geOifyFDoumCw5YvBRUw;
   private float[] m$$5Ha7f8JEuCEUodiEUVLsmnlILZPIYuyG9DW60NG9P08smhj4sa5xh9epc5G8D8P8gq7nOFTD1zYbAfyHIUp9oK33g5kZfxk6l = new float[2];
   private PlayerInput m$$ZaGxbvaMTBNTLdSUzjAhgPK77y27jZ9yS8UVkipD4uPOvyFJUVOHHd9VTDVaBMPUjEeGOSGDIXrSOsTDezWt6cgijhKq4uizH;
   private Vec3d m$$UY57IqZ935V4XrMb2pvmkPYcqz3gCqJgga8pnqjKlWdEGIo3NBih798BYjjmtLd5Wt3LWGUgFM2njrsJyd0omuqM4L9qO6V6l;
   private final MioType0557 m$$ieUJaFpYK2EpOCxhQyyeP7TChJZhxFl9bK0iTwq6bXBDp7GKaPGlCgFAFZ2wmdf0IHDjMbGXYK4cpLmJlATNFhkkSuUJtXjfl = new MioType0557();
   private static int protectionSeed = 76010375;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType1463() {
      MioType1463 var2 = this;
      MioType0280 var1 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0270 var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY - ((Entity)var4).getY();
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((Entity)var5).isOnGround()) {
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((PlayerEntity)var6)) {
            if (var2 > 0.0) {
               this.m$$vmbvrglC54eDaNBmpVdQABfvWj1BiX5yyQ3Itwm9ct9BPWQueiLp8YzD1DkypJ6IVpegsA6WOqoX6geOifyFDoumCw5YvBRUw += (float)var2;
            }

            return;
         }
      }

      this.m$$vmbvrglC54eDaNBmpVdQABfvWj1BiX5yyQ3Itwm9ct9BPWQueiLp8YzD1DkypJ6IVpegsA6WOqoX6geOifyFDoumCw5YvBRUw = 0.0F;
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      int var2 = -2002170807;
      if (MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var2)) {
         int var4 = -1036018400;
         MioType0557 var3 = this.m$$ieUJaFpYK2EpOCxhQyyeP7TChJZhxFl9bK0iTwq6bXBDp7GKaPGlCgFAFZ2wmdf0IHDjMbGXYK4cpLmJlATNFhkkSuUJtXjfl;
         var3.reset(var4);
      }

      this.m$$FVaVYIW175LPktMWVnNNy7pfeutzIiKHugYSf1VOqS3J7W4nSW0ZG3XGshZ2Hc3Z6Ky5mt2kyIEN9HXEhdQBujsqfYhBdLF7c = this.m$$VMCvPOK3FC8DK8LjRXIn1meLjcgnaFHfsTdgphgANNwYBzddYyKXZ10tlV12agFLWb4tsTucMy2j7DZ5eNtHg3WTVNZQ5yL0V;
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      this.m$$VMCvPOK3FC8DK8LjRXIn1meLjcgnaFHfsTdgphgANNwYBzddYyKXZ10tlV12agFLWb4tsTucMy2j7DZ5eNtHg3WTVNZQ5yL0V = ((Entity)var5).getY();
      int var7 = 26918978;
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      this.m$$UY57IqZ935V4XrMb2pvmkPYcqz3gCqJgga8pnqjKlWdEGIo3NBih798BYjjmtLd5Wt3LWGUgFM2njrsJyd0omuqM4L9qO6V6l = MioType1663.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(
         (Entity)var6, var7
      );
      this.m$$bgvGEchUBKhnGM2gCrtdz75As4pR4kIC5pYLQmtj7L352fRNgIb6XEp0h5hWIxoMcyNsokhHUMi66bkRupss75Vew3OrZSgjA = this.m$$3JVYq2AHM2ZEMs89VRxkwm15DaOnG72B6Y3MflJZPYT9On8zSQKnoh5JoP2laclnnKRx1PjWNBSbqHMenAWKlNGo81kaj4CDh;
      ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      this.m$$3JVYq2AHM2ZEMs89VRxkwm15DaOnG72B6Y3MflJZPYT9On8zSQKnoh5JoP2laclnnKRx1PjWNBSbqHMenAWKlNGo81kaj4CDh = ((LivingEntity)var8).isGliding();
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((Entity)var9).isOnGround() && !this.m$$OlomjS8YY5VikKN3GmFARWlPzEs9Z8NKsQYVLr1WhC84TzfEBqfPEFGOUniWHd4zCI8r6osHXQj4JMb9w0taO3s8VaWYI1nDP) {
         this.m$$w8H9pyXPmbd3HcnFmd5CA4wpBDhGtMviqibk6S20GTlh0Q25KjOn36KezFwOvuwaxvLN8f2EWpQI175NFoFFdIUwrjfCjqd6z = 0;
         this.m$$PlMUFEE9cdXCZYc0bztdFk2E6v5WGA8SYsmUtVM5f3blz7Dg0TFAbRyBWlK3cHtsqatFaInooRF8N0zfhPN5AZKLGimNQWs5D++;
      } else {
         this.m$$PlMUFEE9cdXCZYc0bztdFk2E6v5WGA8SYsmUtVM5f3blz7Dg0TFAbRyBWlK3cHtsqatFaInooRF8N0zfhPN5AZKLGimNQWs5D = 0;
         this.m$$w8H9pyXPmbd3HcnFmd5CA4wpBDhGtMviqibk6S20GTlh0Q25KjOn36KezFwOvuwaxvLN8f2EWpQI175NFoFFdIUwrjfCjqd6z++;
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         this.m$$in2rohtXnnA640iGy96aqsbLHtgw0n0dU6Hs8Vr8X3kJh4Zd3WMQRILoUIaF6trVXHfBM1B6liHgDXDu4PrUqN2bWcPoq6Es1 = ((Entity)var10).getY();
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -9999)
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1552.MioType1553 var1) {
      MioType1552.MioType1553 var6 = var1;
      if (!var6.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         MioType1552.MioType1553 var7 = var1;
         if (var7.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket var2) {
            PlayerMoveC2SPacket var8 = var2;
            this.m$$OlomjS8YY5VikKN3GmFARWlPzEs9Z8NKsQYVLr1WhC84TzfEBqfPEFGOUniWHd4zCI8r6osHXQj4JMb9w0taO3s8VaWYI1nDP = var8.isOnGround();
            PlayerMoveC2SPacket var9 = var2;
            if (var9.changesPosition()) {
               double var11 = 0.0;
               PlayerMoveC2SPacket var10 = var2;
               this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8 = var10.getX(var11);
               double var14 = 0.0;
               PlayerMoveC2SPacket var13 = var2;
               this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n = var13.getY(var14);
               double var17 = 0.0;
               PlayerMoveC2SPacket var16 = var2;
               this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK = var16.getZ(var17);
            }

            PlayerMoveC2SPacket var19 = var2;
            if (var19.changesLook()) {
               float[] var10001 = new float[2];
               float var21 = 0.0F;
               PlayerMoveC2SPacket var20 = var2;
               var10001[0] = var20.getYaw(var21);
               float var23 = 0.0F;
               PlayerMoveC2SPacket var22 = var2;
               var10001[1] = var22.getPitch(var23);
               this.m$$5Ha7f8JEuCEUodiEUVLsmnlILZPIYuyG9DW60NG9P08smhj4sa5xh9epc5G8D8P8gq7nOFTD1zYbAfyHIUp9oK33g5kZfxk6l = var10001;
            }
         }

         MioType1552.MioType1553 var24 = var1;
         if (var24.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInputC2SPacket var29
            )
          {
            PlayerInputC2SPacket var10000 = var29;

            net.minecraft.util.PlayerInput var31;
try {
               PlayerInputC2SPacket var25 = var10000;
               var31 = var25.input();
            } catch (Throwable var28) {
               throw new MatchException(var28.toString(), var28);
            }

            PlayerInput var5 = var31;
            PlayerInput var30 = var5;
            PlayerInput var26 = var30;
            this.m$$0w86jnE2He7BeNMkJK1PRVpEqk9RAlgDzDbgDwTAo06j2HV2YJifleDc1isFSCeTuFEoDRNwajChIXTjBksaS2l9s9YdubwdO = var26.sneak();
            this.m$$ZaGxbvaMTBNTLdSUzjAhgPK77y27jZ9yS8UVkipD4uPOvyFJUVOHHd9VTDVaBMPUjEeGOSGDIXrSOsTDezWt6cgijhKq4uizH = var30;
         }
      }
   }

   public void m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(boolean var1, int var2) {
      MioType0280 var10000 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      MioType0311 var4 = new MioType0311(var1);
      MioType0280 var3 = var10000;
      MioType0311 var5 = (MioType0311)var3.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var4);
      if (!var5.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         int var6 = ((-985753531 + (protectionSeed - var2) >>> 6 | -985753531 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
         int var7 = Integer.reverseBytes(var6) ^ protectionSeed;
         MioContract0183 var10 = MioType0684.m$$TTVyoqc7ygbQ3EtGfmHEmqpn1I3dpGwib7WTxco4OGNzNCUsBTPZSLLuEdgmfwxZtPcyWzFL0iefAsM2KSCfEVy6aXzbL4QKr(var7);
         boolean var9 = var1;
         MioContract0183 var8 = var10;
         var8.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var9);
      }
   }

   public void m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(Runnable var1, int var2) {
      int var5 = ((-827551042 + (protectionSeed ^ var2) ^ 31) >>> 10 | (-827551042 + (protectionSeed ^ var2) ^ 31) << 22) - (var2 << 15) ^ 1159;
      MioType1463 var4 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
      boolean var3 = var4.m$$I7zAe5M5ujYITOiMO4r7gqmSOw1KhngtgXwsU9x3TklnJZUMNBSsV5TgyEo320mgNXUTZmBp4JMEnPSzR7Z0dlt51cvpVMDkJ(var5);
      if (var3) {
         int var6 = 797210780;
         int var10002 = (Integer.reverseBytes(var6) ^ var2 - 37) + 43 << 16;
         int var7 = 797210780;
         int var8 = (var10002 | (Integer.reverseBytes(var7) ^ var2 - 37) + 43 >>> 16) ^ 76010416;
         int var11 = Integer.reverse(var8) - 37;
         boolean var10 = false;
         MioType1463 var9 = this;
         var9.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var10, var11);
         Runnable var12 = var1;
         var12.run();
         int var15 = (-2005268919 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
         boolean var14 = true;
         MioType1463 var13 = this;
         var13.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var14, var15);
      } else {
         Runnable var16 = var1;
         var16.run();
      }
   }

   public void m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(Runnable var1, int var2) {
      int var5 = (int)(-1962789900L ^ var2 >>> 8);
      MioType1463 var4 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
      boolean var3 = !var4.m$$I7zAe5M5ujYITOiMO4r7gqmSOw1KhngtgXwsU9x3TklnJZUMNBSsV5TgyEo320mgNXUTZmBp4JMEnPSzR7Z0dlt51cvpVMDkJ(var5);
      if (var3) {
         int var8 = (849767885 ^ var2 >>> 4) - -304041504 ^ protectionSeed & var2;
         boolean var7 = true;
         MioType1463 var6 = this;
         var6.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var7, var8);
         Runnable var9 = var1;
         var9.run();
         int var12 = (((-2018160390 ^ var2 + 10) + 16 >>> 16 | (-2018160390 ^ var2 + 10) + 16 << 16) ^ protectionSeed) - 10;
         boolean var11 = false;
         MioType1463 var10 = this;
         var10.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var11, var12);
      } else {
         Runnable var13 = var1;
         var13.run();
      }
   }

   public PlayerInput m$$6mN44aITewFj9m7qPHRTK7kq9xrYy4WuzLrWnTv8PfMY7AW5hDzazslSpKAEFk85PhJ0MeQYJEQhsx9Kn3kZZ0BuXYWWneMmK(int var1) {
      return this.m$$ZaGxbvaMTBNTLdSUzjAhgPK77y27jZ9yS8UVkipD4uPOvyFJUVOHHd9VTDVaBMPUjEeGOSGDIXrSOsTDezWt6cgijhKq4uizH;
   }

   public double m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms(int var1) {
      return this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8;
   }

   public double m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb(int var1) {
      return this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n;
   }

   public double m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj(int var1) {
      return this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK;
   }

   public Vec3d m$$oiIGf5jCats15wuBpM4QWSCL35zj5iY5ZqyTmlD91sobrwHB2V5T7BlOVGADj7r5g9SMT2BUnA5lIJnLnwSpwaY8BRwET1pJl(int var1) {
      return new Vec3d(
         this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8,
         this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n,
         this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK
      );
   }

   public boolean m$$xLGpGBZHwZEo8jRqVEOfOAfezKXdcDNnijLDZkmeygc3w9SPQIUdOGrH2W0vLmaHBYxEAdRkImn2R3kqYnElU91B4pmEPrJnf(int var1) {
      return this.m$$OlomjS8YY5VikKN3GmFARWlPzEs9Z8NKsQYVLr1WhC84TzfEBqfPEFGOUniWHd4zCI8r6osHXQj4JMb9w0taO3s8VaWYI1nDP;
   }

   public boolean m$$sCYNkNFc9ZOJRiuPoLIZvOryNcpHA5Kft3muQLAuoceM9m8R87mTlelfsjpe7eUOiM22iGmSZZKANWHe3tlPi3NpRdkesM7Pz(int var1) {
      return this.m$$bgvGEchUBKhnGM2gCrtdz75As4pR4kIC5pYLQmtj7L352fRNgIb6XEp0h5hWIxoMcyNsokhHUMi66bkRupss75Vew3OrZSgjA;
   }

   public boolean m$$I7zAe5M5ujYITOiMO4r7gqmSOw1KhngtgXwsU9x3TklnJZUMNBSsV5TgyEo320mgNXUTZmBp4JMEnPSzR7Z0dlt51cvpVMDkJ(int var1) {
      return this.m$$0w86jnE2He7BeNMkJK1PRVpEqk9RAlgDzDbgDwTAo06j2HV2YJifleDc1isFSCeTuFEoDRNwajChIXTjBksaS2l9s9YdubwdO;
   }

   public int m$$CtB2XCP27uAeYwtZfMzk9ClURJv5ZcXmVrREUVTnJZZ0TCGrihmTrlDzvCjeDbfqGBZ55w9YRRzu3oeurstbyupG8DxvAKZpO(int var1) {
      return this.m$$w8H9pyXPmbd3HcnFmd5CA4wpBDhGtMviqibk6S20GTlh0Q25KjOn36KezFwOvuwaxvLN8f2EWpQI175NFoFFdIUwrjfCjqd6z;
   }

   public int m$$LGw0M8iBZFFf0sTjONVZ62E8tgVyZb6Px6apZz9q8gHtAOsoTo9S34nLJjbKf9CvxXzK9oK8OrOFAKZXwsxgt0dC7DlkiSH6r(int var1) {
      return this.m$$PlMUFEE9cdXCZYc0bztdFk2E6v5WGA8SYsmUtVM5f3blz7Dg0TFAbRyBWlK3cHtsqatFaInooRF8N0zfhPN5AZKLGimNQWs5D;
   }

   public float[] m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q(int var1) {
      return this.m$$5Ha7f8JEuCEUodiEUVLsmnlILZPIYuyG9DW60NG9P08smhj4sa5xh9epc5G8D8P8gq7nOFTD1zYbAfyHIUp9oK33g5kZfxk6l;
   }

   public float m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(int var1) {
      return this.m$$vmbvrglC54eDaNBmpVdQABfvWj1BiX5yyQ3Itwm9ct9BPWQueiLp8YzD1DkypJ6IVpegsA6WOqoX6geOifyFDoumCw5YvBRUw;
   }

   public void m$$0WNZtZ3aEj9w3922hkLzjpTNVo3EHGHprgsNsiyMLciMZpkuZn8h0s4hDl2QaUtTF4AkOcdpF2ZSXEXPIX9FIKO86gqxmogId(float var1, int var2) {
      this.m$$vmbvrglC54eDaNBmpVdQABfvWj1BiX5yyQ3Itwm9ct9BPWQueiLp8YzD1DkypJ6IVpegsA6WOqoX6geOifyFDoumCw5YvBRUw = var1;
   }

   public double m$$z7phd4Gw0n99y51wn3uLvPPXZpuvYlDRbmXKRIMFWIboC4kGfiOrCt6VKWGH9ChvHluOO4XjXkb2BV7uFJ5SN1IlsxdijRBWQ(int var1) {
      return this.m$$in2rohtXnnA640iGy96aqsbLHtgw0n0dU6Hs8Vr8X3kJh4Zd3WMQRILoUIaF6trVXHfBM1B6liHgDXDu4PrUqN2bWcPoq6Es1;
   }

   public double m$$sUygfxU6heD0hWtTqy4RcvAegrQUK8jrSydYpb8ZMxhfYYV4Ng9VHnSc6awhojk8nAd9DZS56NK47pe7rsbUoSwa1BAqt4Hgl(int var1) {
      return this.m$$VMCvPOK3FC8DK8LjRXIn1meLjcgnaFHfsTdgphgANNwYBzddYyKXZ10tlV12agFLWb4tsTucMy2j7DZ5eNtHg3WTVNZQ5yL0V;
   }

   public double m$$mwU6BiACYTLg1dBFLb344sY8YTRI2hXK5OykRvc4FGYsVIYm5woucRVknUFPodZenX2PsVmgzkZf7x6hIJRbcnwTzEmJ8qx2q(int var1) {
      return this.m$$FVaVYIW175LPktMWVnNNy7pfeutzIiKHugYSf1VOqS3J7W4nSW0ZG3XGshZ2Hc3Z6Ky5mt2kyIEN9HXEhdQBujsqfYhBdLF7c;
   }

   public MioType0557 m$$8fFfJ0UOdu26lnfWbUZZUHpQSb7cis70N0pNeBNYz0B7EN302sPDuYM76FVSfJq4nV1qhZa811R3Xxx6QvAcYU1CnHvi3GV2k(int var1) {
      return this.m$$ieUJaFpYK2EpOCxhQyyeP7TChJZhxFl9bK0iTwq6bXBDp7GKaPGlCgFAFZ2wmdf0IHDjMbGXYK4cpLmJlATNFhkkSuUJtXjfl;
   }

   public Vec3d m$$Fn9BWUSZeJIULtr5PyLlTFNc09CuFgxM5JnFVCjU061YghwGpqr7P1ZQU1UAU88zxc7nodcRYQauwb9cI4p82IHVxstc0fw64(int var1) {
      if (this.m$$UY57IqZ935V4XrMb2pvmkPYcqz3gCqJgga8pnqjKlWdEGIo3NBih798BYjjmtLd5Wt3LWGUgFM2njrsJyd0omuqM4L9qO6V6l == null) {
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         return ((Entity)var2).getVelocity();
      } else {
         return this.m$$UY57IqZ935V4XrMb2pvmkPYcqz3gCqJgga8pnqjKlWdEGIo3NBih798BYjjmtLd5Wt3LWGUgFM2njrsJyd0omuqM4L9qO6V6l;
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         1899256919501635245L,
         8466006542583994804L,
         5251550491401919833L,
         -8689574535062238035L,
         -7212798225243091808L,
         -679895594491127021L,
         -2645011600518572898L,
         -138247846823150762L,
         3012503745522330428L,
         6235617331777283284L,
         -6925138920561823550L,
         -4619027214651552401L,
         3255263846154161619L,
         8729391466271991742L,
         1220450577242569365L,
         5734606380369076710L,
         -7460006571475941534L,
         -7928499662382230782L,
         -8352161325150499135L,
         4050590623509026919L,
         -3960256330161430911L,
         -5902136908655247495L,
         5749551139642949191L,
         -2443580649547402767L,
         7920794720673605535L,
         7117060279622637370L,
         -6849211164781009144L,
         8825972127098082283L,
         8717747498116366824L,
         1755719278076012190L,
         -8901388734650641516L,
         2625195393039323934L,
         7923796587060036309L,
         3370370946668614788L,
         1011006670541023125L,
         -5023871039559352849L,
         411395576914250378L,
         902563838441998028L,
         5899443309052185579L,
         -7059399121173005054L,
         5715014766481712736L,
         7333083821434588418L,
         1487668296231747796L,
         -6302141051979250453L,
         7076688830067279452L,
         -7267617594923093762L,
         -1798215923366536400L
      };
      c = var0;
      Integer[] var1 = new Integer[47];
      d = var1;
      long[] var2 = new long[]{2157650034941026604L, 7287304257863222104L, 7207010373601821200L, -8027185309748045289L};
      e = var2;
      Long[] var3 = new Long[4];
      f = var3;
      Object[] var4 = new Object[]{
         "JXmio\u0014DQ*ah\u000f\tPg E7s{20>,Ew+q5\u0018om\u0001T^=V{:6t-\u0010M$OLJAh;SH\u0017^\f.hR.v~\u0004Hj\"}EwguKAD:Rb0qk7w5<^H\u0005NO\fQY(TQ\biw'`u2k\\77^\u0017Bh;47",
         "m_RM()m_E\u0011$&w\u0014E\u000f$3pe\u0017Upw",
         boolean.class,
         "bmfI\"*bmq\u0015.%x&q\u000b.0\u007fW%Sy",
         double.class,
         "j\u001d[\u001a\u001e`j\u001dLF\u0012opVLX\u0012zw'\u001d\u0000@",
         "r(^\u0015\u001f[y'OZcBv'I\u0016]R",
         void.class,
         "\u0000\u0004E\u001a,d\u000e\r\u0002\u0012+\u007fC\fOS4;\u0018&&.-{!81\u0013p^<-;3\u0007z*-\u0012\u0005\u0006F/1\u0005C({=\u001b\u00059\u0013m\\\u000e#0#Y\\W\u000e\u0014\u001fx>Y\u0004@v^$)\b\u0019\u0011I+#\u001bE'`\u001fS\u0019\u0013\u001fcY9\u0013-\r`[&\t 6`4\u0019\u001bE-nZ\u0014\u001f?\u0014",
         int.class,
         "ih\u0019\u000f\u0004\rga^\u0007\u0003\u0016*`\u0013FT\u0018J8\u00012%\u0013O\u007fF\t%Qf]\u0006/5\u0017Ely'X)rw\u007f\u0016,\u00056]`\u001a[Z1wu\u0011/\u0015@nm\u0018\",jzm79\tvFVU\u000e2qyP-\"\u0011eE}[\b66E}\u0007<8W?E\u0017ZTMI\u0003;.;WZn\u0013*",
         "lG,~\u001fUgH=1~[lC9k",
         "\u001f[\u0000@):\u0011RGH.!\\S\n\t\u0005\u0016\u0005{KA\u000bc=Sk\u001e,\u0012\u001dZ\u007fK\u000emDyJF9\u0004\u0000\tYYu;\u0010MF{\t\u0010<XHj\u0002\u001a0\t[G\u0002\u001a*zIG!\u0006\u0001_zj\u0001\u00027IG\u0015\r\u001c#\\El\nb@YF{v\f\u0006ndA'3Fk\u0019`\f0&\u0007k`\u0001",
         long.class,
         "\u0000E\u0019\u0005\\k\u0000E\u000eYPd\u001a\u000e\u000eGPq\u001d\u007f_\u0013\u0003:",
         float.class,
         "6\btf|a8\u00013n{zu\u0000~/$C\r\u001fin_T<5.FCd:U\u000eIE88\u0005\u0018Rgv\u0018Z\u001b2Pt\u001e\t\fxxb.8\u000fNshiY\u001f;{\u007f7\\9xy9*Y\u000eG L) mcgY\u0012\\>rRz\u0017(\nylI\f!(Yxjm\t7Nzf\u001fU\"<|",
         "\u0005r\u00060\t~\u0005r\u0011l\u0005q\u001f9\u0011r\u0005d\u0018H@&Q&",
         "Q=y%\u001b[Q=ny\u0017TKvng\u0017AL\u0007<;G\n\n",
         "Y\f\u0006#\u007f;W\u0005A+x \u001a\u0004\fje;c\b_+ul\u0005\u0001^\u0019@cZ9|:c\u0015vYL7a\u0018\f\u001b[8z1]!\u0019>\u007fgx+\u007f,_:\u0005PN}'\u001e]\u001ax\u000fA8g\u0010r=f\u0006Z\u000be){5mX\u001bvNc\u0002'n\u007fNem\u0018}\u0002l&\\$]:c\u0000\u0000\u000b\u001a(.",
         "/S\u0011h\u0004[/S\u00064\bT5\u0018\u0006*\bA2iWsP\u0004",
         "- y\u001f,I&/hPVM5.x\u001f`I\"",
         "p\u001e\u0006mGL{\u0011\u0017\":Th\u0016\u001ek",
         "r`\u0005\u0002t#|iB\ns81h\u000fKj}W@E\u0000K+y\\\u007f-,%glq\fV\u001cqR\u0012(u~Xlb'%-OM`Wq\u001aXfb\u0018q eh}&R!m=Z]~uM}G5{\u001fgdH!.$(<z\rM$XTJ9g:V]S&\u007f\u001cTOG\u0015^\u000eiM\u0019\u0017z",
         "8|@lD'8|W0H(\"7W.H=%F\u0005p\u0010y",
         "\u0005[t\u0002{]\u000bR3\n|FFS~KXj%y\b+F\u007f\tw>8&E\u001ej/5HA\\o?8*c<Y\u0010\u0018YG\nN-^JD\u000bM-6 q\u0000\f\u001c)ds\u000eF\u001d.aT)IlYPp1w.\u001d!\n\u001ct\u0003\u0006s{#k\u000f+P},g\u001b\u0001GX\"Z-:$q,\fh\u001f\\",
         "b\t1\u001d%;l\u0000v\u0015\" !\u0001;Ty&w.,\u001a'&N9(<<6k%.\u00164%~.jE\u0016 `\t,5/<E\u0005v\u0011%;a\u000ev\u001b\u0004gA>Z\u0018\bm}'+\u0011>3I.w\u0002\u0001\u0019Y\u0002F8&&|Ue\u0013\u0002;{^M*/\u0004\\\u0006h?+\u0000N<F\u0000\r\u0018lXv\u001e\u0007",
         "~*V\u0016\u0012@p#\u0011\u001e\u0015[=\"\\_5Cg\u0006A\u0013\u0003V%\u001c\b?LaP711/lJz\f:\u0017|R\u001d\u001f\u0011*u^\u0018\f*\u0012z`\u0001\u0015!\"\u001b_\u001a9>MW}#K\u0010\u001aI\\\u000e\u000f*\u0003w}),\u0011\u0012\u001d\u007f;,\u00038\u001dfw-C:\u001dG=O1Kwv\u001b\t\u001fCKex+8!",
         "w}\tcBw|r\u0018,%uiy\u0018g\u001e",
         "K\bzJI\nG\u00011/\u0015BVG{_:U\u0018\u0019{f-Q>\u0002kC1W\u0014\nxV:\u0013G(}H\u001dU7\u0011am\u0011\u000f\u0013\u001bfI\u001a\u000f\u0019::i*#\u001a60U3R\u0013\u0000na:\u000e\u0000?Dq\u0016?:\u0018{TA\u001c\u0011<fSJ4(\u0011Yt\u0012\u0011=\u0015]f(?\u00023EDL\u000f\u001c9\u0001\u0011\u001e\u001f\u0011\u0007n@\u0010\n\u0010z8_\u0011T\u0004KhT\u0000\u0017z",
         "\u001f]\u00063/s\u0013TMVs;\u0002j66TxLe\u0012lvF\u001evG5DsiM\u0006jp-\u0012D:\u001aQMqc *Z'c\u0013A5/'I`=1Uk\u0016r\u0016)yh\u0016u\u0019\u0011lSe\u0012\u0007\u001cw)KCA(ROPI\u001f,M[\u0013B$:S&J}$\u0016JMuk&\u0011RQEk}o+/\u0010I\u001b6/zT/D&w-P\u001e\u0014-fn.",
         "U\u001227XR\u0010\u0013g*\"Z\u0014\u0017WmKQ\f\u001e,5]E\bq",
         "WCA+\u0006`U\u0018A%<8S\u0003^>P\n\u0007E\u0004f\u0004]W\u0006[![c\u0000\u001f[2<4G\u001aF>\u0002c^\u001aUY",
         "-(\u0001\u0012\nt.%\u0007Adqkm7~\u0014D\u001e\u0003LU+V-=GU<y$\u0000 h>q,?Do!M.\u001d\u001cL#nz\fAk#P\t\u001c\u001bT'z'\u007fAs5Q-\"C_\\v$\b\u0010HYP\r8:k\u001e\u007f7\u001b\u0014h\u0004f\u0004{BI\u0014y+,\u001dg\u0000/7|\u001eA\u000f\u007f.p\u0004.]d&{\u0003\u001f\ro78}",
         "3U\"p@2c[=8,i>L(\u001e\u0017;b\u0018P\"I\u007f\"N/qVz&)",
         "}xWhsI~v\u0015n\fP07\u000frKDzw\u0003F^v!F=q7\b^\"\u001emiJ%a_fRz,~\u0002H1pb!1LN\u007fNW/Q4qME$*b\u000fb\"_\u007fU[q$T|^Su#\"-Cr{c\u0010Z5gEc2ogxQ&!{}W|\u007f\u0013gLNY\\Q\u00165E}!\u0011'eNlbo+eDyt\u0014ssP}\u001b",
         "\u0014.UV2:E=\u0017A@Q`&9b!hK=Ui}:Z\u001e7w\u007fZ}9\fH%;\u0019\u001e\u000fA1;}\u001eRS\tXU\u00008\u000e?Zm\u0013\u0001X=gf`\u0002\u000f\u000enj9'I\fy}15o\u0018x{\u000eYy\u0004fda\nI2m\u0018\u001d\u000fn\u0010EJg9h\u0000hn\u0019\u0018\n\u0000sD\u0012(3q:N/\u0017T\u007fx\u0015ah\r.rO#\u0007\\ gN^",
         "wTD\u0005\"-u\u000fD\u000b\u0018us\u0014[\u0010tG'R\u0001H!\u0010w\u0011^\u000f\u007f. \b^\u001c\u0018yg\rC\u0010&.~\rPw",
         "bIN!q``\u0012N/K8f\tQ4'\n2O\u000bmz]0I\n>p7y\u0015\\+Kf7N\\h!/k\u0018IS",
         "\u0012QK\u000bA]S\fMMy^\u0001M\b\u0019\u0006^\\3w/\u0016Co\u0010iK%`j\u0002\u0002D8\u0004\u0017/}$\u0015a\u0014/U+;T\u007f\u0018yK\u000bdk\u001c}\n4gU-^\u00154uN\u0003\u0002\u000e@DQ\u000b\f\r\u0007dP.\u000b\u001b%yi\u0010c0\u0006v\\[L)\u0003KK3Y\u0014Ak|\u0001l\u00048\u0006`.\u000euI\u0006SZM\u000b\u0004@\u001d\u00003H\u0010JH\u000eH\u0010\u0006^La",
         "\\\u001bj\u001aB\\^@j\u0014x\u0004X[u\u000f\u00146\f\u001d/VHa\u000e\u001b.\u0005C\u000bGGx\u0010xZ\t\u001cxS\u0012\u0013UJmh",
         "<ox\u001f\u0013\u0018!z(\u0016+\u0011|.T\u0005uO9bu@\u0012I?e}\u001fd5*aX\ry\u0010\f@{1u\u0017\bh{#\u001a\f\"sx-qMh|[\u0002\u001bN9Fs?r\u001fh?#\u0012l0\tAp9W-9XS\u0003\u001a,\u001b:x:Q33ae\u0017M9\bhRGS:\"gC\u0019JM\"SU}FNa\u007f`\u001eV\u001aje\u0019",
         "\u0015]\rgD9FB\bc#-\u0019]\bK\u0018\u007f@\u0004p%S'DFAuX6\u00078",
         " \u0010.\u0006Xa<\u000e(\u000eg!/\u0013/\u001b\u001c6BS,\u0010\f&-\u0002\"\u0005\r[|\u00033\n\u001a4-\r&\u000bg",
         "[{>\u001c\u007f\u0015\u0007o7\f\u0007\u0010J'5\u0006@\u0004\u0000g92U6[V\u0007\u0005<H$2$\u0019b\n_qe\u0012Y:Vn8<:0\u00181\u000b8E?4G\u0015%?17U\u001e^iO\u00182e\u000b^\u001b\u000b4n\bU\u0013\u000f3\u0018YH2\u0001s*.>'?s\b\u001bl8+6\u001b\u000fv\u0017\u0006o)\u0013G\u000e#Lkb>\u0005\u00071+Sn\u000e\u0016rU\\i\u0004\rv:\rg\u0011\f\u000bh\u000bv\u0010\tp0\u001db\u0014f",
         "zGXO'%}S\u0001\u000fJ0wL\u000bLJttF\rM%%zS\f0w#kR\tK/5\u007fVf",
         "\u0015TEv\u0000\u001f\u0017\u000fEx:G\u0011\u0014ZcVuGV\u0003;\u0003\"E\u0018[>D\u0013\u0015\u0013J}:",
         "*s\r\tB#6m\u000b\u0001}c%p\f\u0014\u0006t\u0002\u007f\u001d\u0003\u0006\u0019v`\u0010\u0005\u0000v'n\u0005\u0004}'&\u007f\n\u0013\u0012v(j\u000bn",
         ")[Ykq\u001d(BKm\u0010\u0004~LBe|6*\u0000\u001d3 a(QS2j\u000fw\u000fH:\u0010",
         "\u0014\u0016D\u0010zKUKBVBH\u0007\nC\u0007\u0013Gm`C\u000bs\u0017pDA\t\u0019\u0016ljD(\u0003BF\u001c\u0004%\u0001TDFB\u00142]d@c\u0012;c\u0011_\u0000+\u0006\u007f\u0016Il?;@m\u0017U\u0012zp`ZV.xSVHE_>nK^C\b\u0019\u0010kw[5%P\u001b\u001d@\u0001'\u0014N\\E\u000b?u\u0016B~nr\u0010U\u001dB\u0010?V\u001bG<^\u007fS\u0010XB\u00139\u001dJ&",
         "HL\u001d{.dJ\u0017\u001du\u0014<L\f\u0002nx\u000e\u0018JX6/Y\u0018\u0000\u00033jhH\u000b\u0012p\u0014",
         "K\u000e&$hgV\u001e:0\u0019~\bB\tz@&C\u0016>0EDk\u0015<!K{I\bx\u007ff]K\u001f\u001ey}\"\u001e\u000e\u0005~f\"t+9zTjiU>\nh\"x\u000bz'\u007faaQ\u0007\u0004Zp}S\tzyyvT{ Y_`\u000e\"\u0001DD\u001f\u001c\u0018\u0018Y|\u0014\u000fy|%J\u0015\tyz^]H\u000b\r@vc_^\u007f'kwH\nF~wjO\u0013)/y\u007fNn}!h+^\u0000\"\u007fs#$",
         "|fjs.v rccVsm:@2$_,+D0+t\u0010W]J7S\u0006*{29o$MFroU!pnq9F>m\\<&-\u001duek\u0014D\u001cSGG\rm\u001f+]b'[&-;53y\u0007F\\Q\u0004s\u000bn=O\u0013['NZ\u007f\f)\u0013.mi*+x}\u007fu\bS\ruC\rhx0}|b9v%|\u00014&w{h0d-f8\u0016",
         "\u0012\u0011\u001a\u0012G\u000b\u0013\b\b\u0014&\u0012E\u0006\u0001\u001cJ \u0012AZB\u0016w\u0013FZ\u0016\u001d\u001dZ\u001a\f\u0003&",
         "qv\u001aFe\u007fpo\b@\u0004f&a\u0001HhTu$[\u001f\u0004:;|[Q5j0m\u0018/",
         "\\EmIw8]\\\u007fO\u0016!\u000bRvGz\u0013\\\u0012&\u001a&D_^w\u001ahu\u000fUfY\u0016",
         "\fw%O\u007f\n\u000e,%AER\b7:Z)`^uc\u0002\u007f7\\;;\u0007;\u0006\f0*DE",
         "{\"^S~wyy^]D/\u007fbAF(\u001d+$\u001b\u001exJ)\"\u001aL\u007f `~LYDq.%L\u001a.8rsY!",
         "?\u001crrA>m\u0007zz>;5?hp_!=dzlG:<\u0016ix[,R",
         "xV+6){ U`6\u0013%6\u0016\r\u0018M1}C:{b/pcj\to\u000ft_\u0011\tv9b\\h\u0005(,bu.%y\u007fEf!/t|]u\u00176U\u000bGA\u001b\u0018K\u0012A~\u00159^,u_?;c\u0012fb:5L2T~i%~.SA\u0014~P\u001bQT\u001c\u001ab~sj#.W|Cy+D-.kQ,+| ~PQ%pxdE-&~:b:"
      };
      g = var4;
      String[] var5 = new String[60];
      var5[2] = "java/lang/Boolean";
      var5[4] = "java/lang/Double";
      var5[7] = "java/lang/Void";
      var5[9] = "java/lang/Integer";
      var5[13] = "java/lang/Long";
      var5[15] = "java/lang/Float";
      h = var5;
   }
}
