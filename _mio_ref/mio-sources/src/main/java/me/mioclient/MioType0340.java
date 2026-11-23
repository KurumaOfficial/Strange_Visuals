package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.mixin.MioContract1816;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class MioType0340 extends MioType0134 {
   private static SprintModule m$$FTjC95tALeTp5GBEDOdg20r4nGyCgVbqnhLUi2r6OnBcF167P6YIL0QeHnelFcvKXU2VZNMtL32zQ25VAd9H4mVkad0Mw4mjG;
   private static FastWebModule m$$O79w51epaX6eYAeIm0exInvG2eLFuWAgDcG7NFDwZPJqknHs4lUgx65PrZThKPsmgkJ6TwXttrD10Io9rSHZYjTmZ1qmLGqep;
   private final List m$$qOzb1KjCyWfUxFApzMOcQpgWEeiDQ7DJaqcaOVHYHpvGZiPbbwZl8ZDF3Zthr23kie7tNFiUuaidt9E2JiIgCxhHoTaFQVhgC;
   private final MioType0557 m$$WfdINWpW76n1PJPsyTToSfT5c6IMybzIqkzuItaaKBikIL6jSGkTGUeLx9TrczgerGICcAozL09OsbOTFBoWVrYn2pYL9aYrL;
   private boolean m$$vdx4Fm9IHHD6vol8nMFIEjCkxG2xAQUn9M3xy7TUrSL8fL0gUGUSpJLJK7CcIyPksD3Jx3YOEO1eeGUFwDB8jTReVspGt3m9C;
   private static int protectionSeed = -1005251623;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   public MioType0340(VelocityModule var1) {
      super(var1);
      ArrayList var2 = new ArrayList();
      this.m$$qOzb1KjCyWfUxFApzMOcQpgWEeiDQ7DJaqcaOVHYHpvGZiPbbwZl8ZDF3Zthr23kie7tNFiUuaidt9E2JiIgCxhHoTaFQVhgC = Collections.synchronizedList(var2);
      this.m$$WfdINWpW76n1PJPsyTToSfT5c6IMybzIqkzuItaaKBikIL6jSGkTGUeLx9TrczgerGICcAozL09OsbOTFBoWVrYn2pYL9aYrL = new MioType0557();
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0714 var1) {
      MioType0714 var3 = var1;
      int var10000 = var3.m$$sFaMRYlKkZGspr5VX3QmLJ1iLXkFRgmIEonMRN5Vqm1AxlXbXjxUV34sni1eCQ9XE2tZXxRYNtgVhQoxxkP6DuhHlWZoLACtt();
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (var10000 == ((Entity)var4).getId()) {
         int var7 = 312555654;
         boolean var6 = true;
         MioType0340 var5 = this;
         if (var5.m$$qvud4YhTUfxjyJyZl0Iz4fxCMIerBhPH4jQGIf3zfM5WY2JYtRnmHTmoevZgrwA7VjVcFXjlNAL7Q7LyGBWYGwbxallUyAUMU(var6, var7)) {
            MioType0714 var8 = var1;
            Vec3d var2 = var8.m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4();
            double var9 = var2.y;
            double var18 = Math.abs(var9);
            long var11 = 4590342559073353649L;
            if (var18 < 0.0788 && var2.x == 0.0 && var2.z == 0.0) {
               return;
            }

            float var16 = 0.0F;
            float var15 = 0.0F;
            float var14 = 0.0F;
            MioType0714 var13 = var1;
            var13.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var14, var15, var16);
            MioType0714 var17 = var1;
            var17.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
            return;
         }
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket) {
         List var10000 = this.m$$qOzb1KjCyWfUxFApzMOcQpgWEeiDQ7DJaqcaOVHYHpvGZiPbbwZl8ZDF3Zthr23kie7tNFiUuaidt9E2JiIgCxhHoTaFQVhgC;
         long var3 = System.currentTimeMillis();
         Long var6 = var3;
         List var5 = var10000;
         var5.add(var6);
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      MioType0515 var2 = var1;
      if (var2.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
         if (!(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof HandledScreen)) {
            int var4 = 878902370;
            MioType0340 var3 = this;
            if (var3.m$$3CQeHI2afOU4SdNI3hnvuA0gGA4jOQ4jcwB1mKXOR3ZA12sPS3PX2l3vIsIIPH1mV3KP0kOlu11s2poQ5fMi2YEmBHU2wJ6Bt(var4)) {
               MioType0042 var5 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$HFfYuVAygF7wQPFuRTvJe7DrJtxcSWcRvCWrkmQPWtYWdznEggXkcr153AZf4hKW615j12vzqNeR6uVoeOJA9C4YOlBbpJvpS;
               Boolean var6 = (Boolean)var5.getValue();
               if (var6) {
                  int var7 = -794544040;
                  if (MioType0626.m$$MmsdzkeANpTLf3d4MAJeGbKs1wUp1oulizaBBbFT7OXpvyKrEW3Nebjw8OYqaGuJd37pv5MdqMBlbca6HIRsgELsnpAze3yUq(var7)) {
                     int var10 = 1514005698;
                     MioType0515 var9 = var1;
                     MioType0340 var8 = this;
                     var8.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var9, var10);
                  } else {
                     int var13 = -1167235393;
                     MioType0515 var12 = var1;
                     MioType0340 var11 = this;
                     var11.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var12, var13);
                  }
               }
            }
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1363 var1) {
      int var4 = 312555654;
      boolean var3 = false;
      MioType0340 var2 = this;
      if (var2.m$$qvud4YhTUfxjyJyZl0Iz4fxCMIerBhPH4jQGIf3zfM5WY2JYtRnmHTmoevZgrwA7VjVcFXjlNAL7Q7LyGBWYGwbxallUyAUMU(var3, var4)) {
         float var6 = 0.0F;
         MioType1363 var5 = var1;
         var5.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var6);
         float var8 = 0.0F;
         MioType1363 var7 = var1;
         var7.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var8);
         float var10 = 0.0F;
         MioType1363 var9 = var1;
         var9.m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var10);
      }
   }

   @Override
   public void m$$rmBLq7eyXsXWavBkQiR4fkmpyIRsjCarJSU8gw9GR1vh2BP82ckWWWNOkXyMP7c7ugVEmL7OY11K7yOyoeJaYaoA43sSlF0zL() {
      int var1 = 1887035093;
      this.m$$vdx4Fm9IHHD6vol8nMFIEjCkxG2xAQUn9M3xy7TUrSL8fL0gUGUSpJLJK7CcIyPksD3Jx3YOEO1eeGUFwDB8jTReVspGt3m9C = m$$aBCyK51FEvgY0kQkc1QfhIf8lO3kStEx0yxyt1GQYvEUhCi9532JEzoKjmKdEtH8PBJhz6ziDXQERoTbUHuNGGtxoXny3BxAi(
         var1
      );
      List var10000 = this.m$$qOzb1KjCyWfUxFApzMOcQpgWEeiDQ7DJaqcaOVHYHpvGZiPbbwZl8ZDF3Zthr23kie7tNFiUuaidt9E2JiIgCxhHoTaFQVhgC;
      Predicate<Long> lambdaLocal3 = var0 -> {
         long var10000x = System.currentTimeMillis();
         Long var1x = var0;
         return var10000x > var1x + 1000L;
      };
      List var2 = var10000;
      var2.removeIf(lambdaLocal3);
      List var4 = this.m$$qOzb1KjCyWfUxFApzMOcQpgWEeiDQ7DJaqcaOVHYHpvGZiPbbwZl8ZDF3Zthr23kie7tNFiUuaidt9E2JiIgCxhHoTaFQVhgC;
      if (var4.size() > 3) {
         int var6 = -1036018400;
         MioType0557 var5 = this.m$$WfdINWpW76n1PJPsyTToSfT5c6IMybzIqkzuItaaKBikIL6jSGkTGUeLx9TrczgerGICcAozL09OsbOTFBoWVrYn2pYL9aYrL;
         var5.reset(var6);
      }
   }

   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType0515 var1, int var2) {
      short var10000 = 21068;
      MioContract1816 var3 = (MioContract1816)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      long var10001 = 9040261789905296474L;
      float var4 = var3.lastYaw();
      int var8 = ((-1559608536 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-1559608536 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -1005251606;
      boolean var5 = MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var8);
      MioType0515 var9 = var1;
      float var29 = var9.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu();
      float var11 = var4;
      float var10 = var29;
      float var30 = MathHelper.angleBetween(var10, var11);
      int var12 = (((615073365 ^ var2 + 1) + 19 >>> 19 | (615073365 ^ var2 + 1) + 19 << 13) ^ protectionSeed) - 1;
      boolean var6 = var30 <= Float.intBitsToFloat(var12);
      SprintModule var13 = (SprintModule)NativeBridge.module(SprintModule.class);
      if (var13.isToggled()) {
         SprintModule var31 = (SprintModule)NativeBridge.module(SprintModule.class);
         int var15 = (203540370 ^ var2 >>> 4) - -273960808 ^ protectionSeed & var2;
         SprintModule var14 = var31;
         if (var14.m$$r8g8Mxvk5lQzsT9rM6zql8kk5gyDbeENxLVHik6SVz6dymSDOxOIdLCNUebYLqJdnG1P1eXZ90oOHn6qyXtwZ3ct2trnGrGkP(var15)) {
            int var16 = (-1591279476 + (~var2 & protectionSeed) ^ var2 >>> 3) - 273960804;
            if (!m$$eaoDSyOZY96uCeM9kg1MDuHZN7fbJq42rGMDOrjbCxvuc8E2DH22GgRTZKoZAgaZyv5axjxUKelt2XDTLAPex5q6znsWq8oc3(var16) && var6) {
               var5 = false;
            }
         }
      }

      if (!var5) {
         int var18 = (
               (((-1822656571 ^ protectionSeed + var2) >>> 7 | (-1822656571 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                  | (((-1822656571 ^ protectionSeed + var2) >>> 7 | (-1822656571 ^ protectionSeed + var2) << 25) ^ var2) << 29
            )
            ^ protectionSeed;
         MioType0340 var17 = this;
         if (var17.m$$yb3OCwRlHwn6Xo2gLRaTXGxzjDa9sxsIVd1WIbFfB0corYt7JH09Alq11mc2yhcvRmx7fjvAOynfuX3lB7ydi9Ju4DbrzWQFe(var18)) {
            int var7 = var3.mio$getTicksSinceLastPositionPacketSent();
            int var20 = 421962252 - (1005251622 | var2) ^ var2 >>> 1;
            int var19 = var7;
            var3.mio$setTicksSinceLastPositionPacketSent(Math.min(var19, var20));
         }

         float var22 = var4;
         MioType0515 var21 = var1;
         var21.setYaw(var22);
      }

      int var23 = 1882795491;
      int var32 = (Integer.reverseBytes(var23) ^ var2 - 37) + 43 << 16;
      int var24 = 1882795491;
      int var25 = (var32 | (Integer.reverseBytes(var24) ^ var2 - 37) + 43 >>> 16) ^ -1005251582;
      int var26 = Integer.reverse(var25) - 37;
      float var28 = Float.intBitsToFloat(var26);
      MioType0515 var27 = var1;
      var27.setPitch(var28);
   }

   private void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(MioType0515 var1, int var2) {
      MioContract1816 var3 = (MioContract1816)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var3.mio$setTicksSinceLastPositionPacketSent((1014230570 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2));
      MioContract1155 var10000 = (MioContract1155)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var7;
      float var6 = var7 = (float)Math.random();
      MioContract1155 var5 = var10000;
      var5.mio$updateServer(var6, var7);
      float var4 = AntiCheatModule.m$$SffF3bMyZBrql7ZIrTAI7JEOJCVHGBUfDIW4SfQNQPmsy7uJeU4XOvALnAxv8K2NEedLTbcpuwqzElstg3cYUQuVL7l6CZC6f
         * (
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age
                  % ((((360379526 ^ var2 + 2) + 18 >>> 18 | (360379526 ^ var2 + 2) + 18 << 14) ^ protectionSeed) - 2)
               - (
                  ((-1641482325 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
                     - ((protectionSeed ^ var2) & 0xFF)
               )
         );
      MioType0515 var8 = var1;
      float var10001 = var8.m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi() + var4;
      float var10002 = -MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      float var11 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      float var10 = var10002;
      float var9 = var10001;
      float var13 = MathHelper.clamp(var9, var10, var11);
      MioType0515 var12 = var1;
      var12.setPitch(var13);
   }

   public boolean m$$qvud4YhTUfxjyJyZl0Iz4fxCMIerBhPH4jQGIf3zfM5WY2JYtRnmHTmoevZgrwA7VjVcFXjlNAL7Q7LyGBWYGwbxallUyAUMU(boolean var1, int var2) {
      FastWebModule var3 = (FastWebModule)NativeBridge.module(FastWebModule.class);
      if (var3.isToggled()) {
         FastWebModule var10000 = (FastWebModule)NativeBridge.module(FastWebModule.class);
         int var4 = -1876581634;
         int var10001 = (Integer.reverseBytes(var4) ^ var2 - 37) + 43 << 16;
         int var5 = -1876581634;
         int var6 = (var10001 | (Integer.reverseBytes(var5) ^ var2 - 37) + 43 >>> 16) ^ -1005251582;
         int var8 = Integer.reverse(var6) - 37;
         FastWebModule var7 = var10000;
         if (var7.m$$S8enavFDIWJzBTKD5eU9wQjr5COD968C9kq3WTh6wiis4MKjYqHPrmHMjh9ilNgdH6IdYGqT6hDmmucjOzCwVuNs6tiwdMnPk(var8)) {
            int var10 = (int)(-1081348689L ^ var2 >>> 8);
            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((PlayerEntity)var9, var10)) {
               return true;
            }
         }
      }

      int var14 = ((1219389032 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var2) & 0xFF);
      long var12 = 150L;
      MioType0557 var11 = this.m$$WfdINWpW76n1PJPsyTToSfT5c6IMybzIqkzuItaaKBikIL6jSGkTGUeLx9TrczgerGICcAozL09OsbOTFBoWVrYn2pYL9aYrL;
      if (var11.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var12, var14)) {
         int var16 = ((-489236276 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var2) & 0xFF);
         MioType0340 var15 = this;
         if (var15.m$$3CQeHI2afOU4SdNI3hnvuA0gGA4jOQ4jcwB1mKXOR3ZA12sPS3PX2l3vIsIIPH1mV3KP0kOlu11s2poQ5fMi2YEmBHU2wJ6Bt(var16)) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$3CQeHI2afOU4SdNI3hnvuA0gGA4jOQ4jcwB1mKXOR3ZA12sPS3PX2l3vIsIIPH1mV3KP0kOlu11s2poQ5fMi2YEmBHU2wJ6Bt(int var1) {
      int var2 = ((-1042893083 + (protectionSeed - var1) >>> 6 | -1042893083 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var4 = Integer.reverseBytes(var2) ^ protectionSeed;
      MioType0340 var3 = this;
      return var3.m$$yb3OCwRlHwn6Xo2gLRaTXGxzjDa9sxsIVd1WIbFfB0corYt7JH09Alq11mc2yhcvRmx7fjvAOynfuX3lB7ydi9Ju4DbrzWQFe(var4)
         ? true
         : this.m$$vdx4Fm9IHHD6vol8nMFIEjCkxG2xAQUn9M3xy7TUrSL8fL0gUGUSpJLJK7CcIyPksD3Jx3YOEO1eeGUFwDB8jTReVspGt3m9C;
   }

   private boolean m$$yb3OCwRlHwn6Xo2gLRaTXGxzjDa9sxsIVd1WIbFfB0corYt7JH09Alq11mc2yhcvRmx7fjvAOynfuX3lB7ydi9Ju4DbrzWQFe(int var1) {
      MioType0042 var2 = this.m$$aWoREfpoQBVHkmCS2iOjz4RKSzGdA6d4rn23a7n7HETPkcY7dN6MdyI0izG4bNV9Ws4N4NklJUWrgl5gAdFHqQXCBkekFvtTk.m$$OaRFgixjzGnw3XSYINfjK1VZko8WtNeRhXS4XVfQ5pFqVNtRpjoB7RQOjHN4D2F61cu1pGPMZmfWasT5EdOhJDwSNst6eGelN;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         int var4 = 983864510 - (1005251622 | var1) ^ var1 >>> 1;
         if (!MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var4)) {
            int var6 = (1112622852 + (~var1 & protectionSeed) ^ var1 >>> 3) - 273960804;
            MioType0340 var5 = this;
            double var10000 = var5.m$$uSZizxbzWNYbUueIMhioapT7kXuLn5NJd8z50fGnDXFbvoqQ5bSreV2pV46PxZuAdzAsYPQHCdBgswVYm4gxJyfL1yozGgzO1(var6);
            long var7 = 4576918229304087675L;
            if (var10000 < 0.01) {
               return true;
            }
         }
      }

      return false;
   }

   private float m$$uSZizxbzWNYbUueIMhioapT7kXuLn5NJd8z50fGnDXFbvoqQ5bSreV2pV46PxZuAdzAsYPQHCdBgswVYm4gxJyfL1yozGgzO1(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10000 = ((Entity)var2).getX()
         - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastX;
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var10000 = var10000
         + ((Entity)var3).getY()
         - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY;
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var5 = var10000
         + ((Entity)var4).getZ()
         - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastZ;
      return (float)Math.abs(var5);
   }

   public static boolean m$$aBCyK51FEvgY0kQkc1QfhIf8lO3kStEx0yxyt1GQYvEUhCi9532JEzoKjmKdEtH8PBJhz6ziDXQERoTbUHuNGGtxoXny3BxAi(int var0) {
      int var1 = ((1019576737 - (((protectionSeed ^ var0) & 0xFF) << 2) ^ var0) - (((protectionSeed ^ var0) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var0) & 0xFF);
      if (MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var1)) {
         return false;
      }

      int var2 = (126027920 + (var0 & 3) ^ 512) - (var0 & 65536) ^ 0;
      return m$$16IZUxagUgprIIYIOb7fKXUnTdrfbYkUh43bhM3FGUsGzdbQgTpHl1tNl0oPhURC7YEsteJkMTyHlbHhqrJuQryDBe0OgQ0n1(var2);
   }

   public static boolean m$$16IZUxagUgprIIYIOb7fKXUnTdrfbYkUh43bhM3FGUsGzdbQgTpHl1tNl0oPhURC7YEsteJkMTyHlbHhqrJuQryDBe0OgQ0n1(int var0) {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10000 = ((Entity)var1).getY();
      long var2 = 4591870180066957722L;
      var10000 += 0.1;
      int var6 = (-832880139 + (var0 & 3) ^ 512) - (var0 & 65536) ^ 0;
      double var4 = var10000;
      return m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var4, var6);
   }

   public static boolean m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(double var0, int var2) {
      double var4 = var0;
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((PlayerEntity)var3, var4);
   }

   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(PlayerEntity var0, double var1) {
      PlayerEntity var4 = var0;
      Box var10000 = ((Entity)var4).getBoundingBox();
      double var10 = MioType0725.m$$xKPTRfnvQ8e4cz8ltPsNjeMSRqX6qYDZAym2ckjvL1SuMNERu9ZP8Q9kJlUWkVk0WDxEd58tlgc3NilDUuOsy2cFNjylvGtAb;
      double var8 = 0.0;
      double var6 = MioType0725.m$$xKPTRfnvQ8e4cz8ltPsNjeMSRqX6qYDZAym2ckjvL1SuMNERu9ZP8Q9kJlUWkVk0WDxEd58tlgc3NilDUuOsy2cFNjylvGtAb;
      Box var5 = var10000;
      var10000 = var5.contract(var6, var8, var10);
      double var13 = var1;
      Box var12 = var10000;
      var10000 = var12.withMinY(var13);
      long var15 = 4591870180066957722L;
      double var18 = var1 + 0.1;
      Box var17 = var10000;
      Box var3 = var17.withMaxY(var18);
      Box var20 = var3;
      Stream var25 = BlockPos.stream(var20);
      Predicate<BlockPos> lambdaLocal22 = var1x -> {
         int var4x = 41444438;
         BlockPos var3x = var1x;
         Box var2 = var3;
         return m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var2, var3x, var4x);
      };
      Stream var21 = var25;
      return var21.anyMatch(lambdaLocal22);
   }

   private static boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      Box var0, BlockPos var1, int var2
   ) {
      BlockPos var6 = var1;
      ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var10000 = ((World)var5).getBlockState(var6);
      BlockPos var9 = var1;
      ClientWorld var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var7 = var10000;
      VoxelShape var3 = ((AbstractBlockState)var7).getCollisionShape((BlockView)var8, var9);
      VoxelShape var10 = var3;
      if (var10.isEmpty()) {
         return false;
      }

      VoxelShape var11 = var3;
      Box var16 = var11.getBoundingBox();
      BlockPos var13 = var1;
      Box var12 = var16;
      Box var4 = var12.offset(var13);
      Box var15 = var4;
      Box var14 = var0;
      return var14.intersects(var15);
   }

   private static boolean m$$eaoDSyOZY96uCeM9kg1MDuHZN7fbJq42rGMDOrjbCxvuc8E2DH22GgRTZKoZAgaZyv5axjxUKelt2XDTLAPex5q6znsWq8oc3(int var0) {
      ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      int var5 = ((-1565554867 + (protectionSeed - var0) >>> 6 | -1565554867 + (protectionSeed - var0) << 26) ^ protectionSeed + var0) - var0;
      int var7 = Integer.reverseBytes(var5) ^ protectionSeed;
      ClientPlayerEntity var6 = var10000;
      Set var1 = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8((LivingEntity)var6, var7);
      Set var8 = var1;
      int var19 = var8.size();
      int var9 = (1209654585 ^ var0 << 3) + 12850451 ^ var0;
      if (var19 != Integer.reverse(var9) - protectionSeed) {
         return false;
      }

      Set var10 = var1;
      Iterator var2 = var10.iterator();

      VoxelShape var18;
      do {
         Iterator var11 = var2;
         if (!var11.hasNext()) {
            return true;
         }

         Iterator var12 = var2;
         BlockPos var3 = (BlockPos)var12.next();
         BlockPos var14 = var3;
         ClientWorld var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var20 = ((World)var13).getBlockState(var14);
         BlockPos var17 = var3;
         ClientWorld var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var15 = var20;
         VoxelShape var4 = ((AbstractBlockState)var15).getCollisionShape((BlockView)var16, var17);
         var18 = var4;
      } while (!var18.isEmpty());

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         2549395694888747306L,
         1001141997308227169L,
         -1599703631673485927L,
         -7389725306739941873L,
         3109520824046574159L,
         9133600744744069420L,
         1255822253499510688L,
         542448480628959939L,
         4602285114041919762L,
         4118960906495892632L,
         -5705498802097054773L,
         -6611509011625768553L,
         -3743469153509331314L,
         -498244037910864062L,
         -6103710917638931025L,
         7758745155989595905L,
         -3733974277756771560L,
         -8349352555330031468L,
         2562188721686418548L,
         -1176453284157646499L,
         -9018466298869360903L,
         8200610876229244780L,
         2405782410702171450L,
         7378307974422826204L,
         1169781817420995820L,
         -4489297250027412666L,
         8929700249371603615L,
         -6800546253069633804L,
         -2627972022796084367L,
         -319110944793161900L,
         8854629496992098318L,
         -6226362024415751331L,
         -2521739097126233955L,
         -4281648944905029830L,
         2302940375289939607L,
         3898748046406420313L,
         909795736064254863L,
         -1749296491900418883L,
         -7929445145128123031L,
         4878704685168359055L,
         7373838898897485646L,
         3506667789326582611L,
         -4105152275774629562L,
         378041964211296442L,
         -5165892516540813139L,
         -2257759802054909221L,
         1374599754930109057L,
         2061439786536040795L,
         784636079969044591L,
         59653757604644358L,
         -2733706300119724853L,
         -915492086196280329L,
         -427374667039588443L,
         7906381246094947800L,
         -6789044290958281737L,
         4476188969839294809L,
         -2350508270156613310L,
         6554261193521708162L,
         8645595403307654047L,
         1848518676847716988L,
         -4356558323215474323L,
         4401770272837446864L,
         -4287457301865711472L,
         955763112835413425L,
         8453815030495340691L,
         2930393639327874004L,
         -1750976547155532609L,
         -4140750489543574649L,
         464261789222847538L,
         1279729519842583033L,
         664449534450241158L,
         3949968494450189989L,
         7096910752100563853L,
         -4855117236317098533L,
         -6847965426251925389L,
         -1997297588152037061L,
         -5378760256868950443L,
         8385656398918168277L,
         -8389339874020210671L,
         1769041162441331842L,
         3619248530845206177L,
         9171345074498054939L,
         200962882169505202L,
         -334760640144570128L,
         473788914803385666L,
         8197951498007623487L,
         -772079510302200433L,
         -263135350412002010L,
         -5162137217386070815L,
         -406921326554565938L,
         6790115143615336445L,
         -427277055015654104L
      };
      c = var0;
      Integer[] var1 = new Integer[92];
      d = var1;
      long[] var2 = new long[]{
         665325023121472792L,
         8366380633841319522L,
         3533902270717009851L,
         -3607235495701241500L,
         8536912855003374835L,
         7024597242163812907L,
         1122031882377713712L,
         6512979030060880266L,
         6043467284505940547L,
         7565374174242606369L,
         7102759551654753416L,
         5922108419931288600L,
         1629404919048534034L,
         8386219388395599685L,
         8378673183259427973L,
         2958554457616915252L
      };
      e = var2;
      Long[] var3 = new Long[16];
      f = var3;
      Object[] var4 = new Object[]{
         "pCE\b%N{LTGX[iVV\u0004",
         long.class,
         "B\u001e#\u001f;\rI\u00112PY\u000eF\u0018",
         "\u000fC9 ye\u0011K#o$d\u0017G.,yC\u0011P* :",
         "^dey-\u0006@l\u007f6e\u0006Zfgql\u001d\u001aUa}g\u001aWdg}",
         boolean.class,
         "\u0005:\tS{B\u0005:\u001e\u000fwM\u001fq\u001e\u0011wX\u0018\u0000ON.",
         double.class,
         "V|I2n\u001fV|^nb\u0010L7^pb\u0005KF\u000f/0N",
         "\u0013\u0002\u0014Ix)\u0013\u0002\u0003\u0015t&\tI\u0003\u000bt3\u000e8QQ w",
         "v\u000e\u0013p\"\u0017}\u0001\u0002?H\u0014i\r\tt",
         "}\fH\u007ffbs\u0005\u000fway>\u0004B6Gw@!\u000ff{La\u0002!ZveG\u0002\u000ezca#\u000fUQM9B9.\"KD\"\u0005\u000f{gEW;'z6j{XR\u007fZix\u0019\u0007t:Xj3WT\u007fz}.\n\\I=h\u0007\u0004[Edf'+$j}w^\u001e@~_b\u0000\f*\\GG,\u0007k]",
         float.class,
         void.class,
         "~Fl?u\u0011uI}p\u0016\u001c`O",
         "FU,@u#FU;\u001cy,\\\u001e;\u0002y9[ok[+x",
         "\\QVw\u0018=RX\u0011\u007f\u001f&\u001fY\\>\u0017\u0016{Y<o=\n[d\u000fi+\u0015S[Ms\u001fa\u0001|0L\u0016\u0000U~*s&\u0018x_\b_\u0006\u0015\u0001\u0004-xH=gg\t\u007f\u0003kad\u001fLI\u0001T\u0003I->\u0017ws\u0010_\u0013\u001c\u0002\u00070l6k`~\u0014W50\u0001`*WG(B\u0006\fj%fHc\u0012KC",
         "`_\u0015nQFnVRfV]#W\u001f'{eY|J7\u0000~opSv\u000bJEjyS`o||B1J\u007f:J\\Hr\u0018koCTvEt\u000bVol|\\y|OTpWB\u000f`K\u0019kCBU\\b[lOp\u000bntO}Iq^{^PSoZCp_gK`A[O0`EhoC3\t",
         int.class,
         "f{\u0003U$2hrD]#)%s\t\u001c\u000e\u0018as\\\u000f\u0007\u001eNuIn\"(O{~K\u007f\u000f])K\u000f/\u001fOZC\u007f\n>ndu\r\u0014$\u007f*Ky5%hh[z\u0014+CK`b*7|mhu*\f3Q\u001f}?hx|ty\u0006\u0007l|@B\u0014:{-`\u0000\u001a\n~+Bk\u0004\u000f}vU\\;",
         "\u001b,*.}\u0000\u0005$0a\u001f\u001c\u00029",
         "@\u0018S\u001aHGK\u0017BU)I@\u001cF\u000f",
         "%C\u0012\u0018\f\u0013+JU\u0010\u000b\bfK\u0018Q\u0016\u0013\u001fGK\u0010\u0006DyNJ\"3K&vh\u0001\u0010=\n\u0016X\f\u00120pTO\u0003\t\u0019!n\r\u0005\fO\u0004dk\u0017,\u0012y\u001fZFT6!Ul42\u0010\u001b_f\u0006\u0015.&Dq\u0012\b\u001d\u0011\u0017\u000fM=K~hzD=M\u0011Wi9\u001f\u000e kI\u0001\u0010(|D\u000e\u0013]",
         "\u00037\\11\u0001\u00037Km=\u000e\u0019|Ks=\u001b\u001e\r\u001a*e^",
         "L{\bsW9Gt\u0019<;:Iv\u001bs\u0017",
         "NiJ)\bW@`\r!\u000fL\ra@`4_J>4\u0012\u0006nti)s(\u0000f9\u001c50Q\u0017;\f1\u0014L[8+\u0012+zTtW7#sEb-\u00032jJ|'v$}JX<*1yY_\u0012,8K\u0012T\u001c2\u0010R\u0010{<\u0006\u0014BfZW%\u0002\tYG\u00122(AUxS\rR[j]1/T",
         "0\u000e\u001c\u0000\f>>\u0007[\b\u000b%s\u0006\u0016I(d'-z:U\u0003\n$E\u000b!\u001d3^\u000b\u0004*\u0016\u0012_p4\u001d\u0004\u001e\\\\\t*b%^B\n\u00016d\u0006v%(\u00155\bp\u001c5c\u0015\u0005A\u001c\u001f78>\u0006\u0005R\u001b\u001f\u001ce\u000b\r\u000bn\n}_1\u0012h\bS. <\u0010\u001ev.+h7\u0005z\u0001\u0013\u0018\f#d\u0006 ",
         "7\u000fPu#\u00069\u0006\u0017}$\u001dt\u0007Z<z>\u00140\nBy\b\u001f\u0000GoyPhX\u0016s\u0006\u00130\u001a*V\u001c\u0006i/6_\u0002\u0019(\r\rV9\u0000#'2{#$\u0000\u001a\u0015m\u0010\u0007b\u0002Nk~\u0001\u001e\u0006LI+<.>8,\u000b\u0002\u0015\t\u001ah\f[\u00009&]\u00129\u00132G^\u0003\"\u0015RH\u007f;\u00117\u0005\u0019Q.",
         "\u0000:\b+(i\u000e3O#/rC2\u0002b\u000e\u007f=ht\u000f\u000e|\u00176K\u0016'\u007f\u001b\u000b\u0014)pQ;\u0005kp\"T\u00193^\u0001%7'\rE\u0017%H\f=j4,@])jt\u0019O\u0018\bs3\u0019t,*V\"\fj/fgspI$\u0011U\u0003\u001848\u000et\u0004tj+jo \u00100;5\u0011q\u00193\u001bkl\n1",
         "Q0(I\u0011[Q0?\u0015\u001dTK{?\u000b\u001dAL\nnSO",
         "\u0010X!g\"l\u001eQfo%wSP+.zN+O<o\u0001Y\u001ae{G\u001di\u001c\u0005[H\u001b5\u001eUMS9{>\nN3\u000ey8YYy&o\bhZO-eO\tJ:%r\u0011\fly'4\f\t[F~A\u000fp8b9T4\fks\fw1x_x2D*q}X&gKYbO$k9\u0005w=\"",
         "65o\u00053l65xY?c,~xG?v+\u000f,\u001fh",
         "-KSE`E3CI\n\r_+F@G:Y(DV",
         "Hu\u001f\u001b\"\u0014F|X\u0013%\u000f\u000b}\u0015R\u000e8RUT\u001a\u0000Mj}tE'<Jt`\u0010\u0005C\u0013WU\u001d2*W'F\u0002~\u0015GcY \u0002>kvW1\t4g'D\u001c\t4}TV\u001c*(Vqe1\n,`gXN\u00062trZ7\u0001L\u0017wY }\"Q@{\u001a,\u001d\u0011E\u0006;\u0007\u001eq)t;\n",
         "@k><\u001b\u0007Nby4\u001c\u001c\u0003c4u38\u001e?R\u0017\u001a\n\u007f6^\u0014B\u000bCYi9\u001c[X7d\u001d%\u000babr\u0003\u0016\u0004\u0018f[g\b&Cbt)F<nar#G^fah5\u001c\u0003eC^\u0003\u001c\u001d\u0015;a68]NE'\u0001GX\\]'\u001b1\u0018\u0015O\u007f\u0010 \u001buz}\u0012\u0017\\\u001ab(\u0007*",
         "x52H|\u0019v<u@{\u0002;=8\u0001M=,6%gq\u0002]d_Ho!F(Hv~\u001eZ\u0019~a_N-&jny>Y\u0013WFM\u0003\\\u001eJp@\u0013,<N`c\u0007T((bL\fm\u0011tO`1Z$^n~\u001ef\u0013Urd?t9{}c\u0005-aQ@O\u0005L\u0002OSG\u0019Rb}\u0015|",
         ".d(+\\#%k9d;!0`9/\u0000",
         "_||k\u0004\u000bQu;c\u0003\u0010\u001ctv\"'<\u007f^\u0000B9)SP6QY\u0013DM'\\7\u0017\u0006H7QU5f~\u0018q&\u0011Pi%75\u0012Qj%__'Z+\u0014@\u001b%Ta\u0015G\u001e\u0002snd0/&kP&t^\\FS\u000bo\f-yL\u0007B/+v@\u0013h8\u000ex}%S['v+`v#",
         "$.M}::$.Z!65>eZ?6 9\u0014\b`gj",
         "O=\\\u0019a\u0005Q5FV\u001c\u0015Q",
         "l\u001a\u0018OIJr\u0012\u0002\u0000.Kc\t\u000fZ\bM",
         "eB5 \"EeB\"|.J\u007f\t\"b._xxs8w\u001c",
         "\u0010=*G{w\u0010==\u001bwx\nv=\u0005wm\r\u0007oP$,",
         "\u0016\\\u0001\u00179\u0001\u0016\\\u0016K5\u000e\f\u0017\u0016U5\u001b\u000bfG\u000fa",
         " |v\u001b\u0011[ |aG\u001dT:7aY\u001dA=F4\u0006D",
         "\u001a\f\u0005,ZH\u0014\u0005B$]SY\u0004\u000fe\u0004\u0010E]Z\u0017J\u0010&\u0010ZxwS>\u0001z\u0011_V8<i;I]5_L\u0007Be\u001b?Lv\u000buC*CsdkD\u0019\u001d\u0006\u007fd@1ItqO6!m'`\u0013GZH6`~\r+\u001a\u0019Fq\u0000&\u001e\u0019yr&^\u0019-zV!\u0006\u0018\u0017\u000b\u00176%Z\u0006R",
         "b*9[]mi%(\u00145mg*;",
         "k\"AZ\u001fGe+\u0006R\u0018\\(*K\u0013,`4w\b`\u001cL~2\rt9^2\u000e^\u0003'c_u<B\u0011mjs\rZF\u001bv\u000bWg\u0014El\t9]7Ph&>|2R0 \u0004V'cT\u0001:\u000f\u001d\\H\r.\u0004:Zh\u0003\u0000P<o^\u0001\u0016|\u001elu-!F\u000ejs\b\u0000\\>kb\u000eV\u0002%",
         "v@\u001aAr-xI]Iu65H\u0010\bv\u000bbWMX|0JqR|-$^v{\u001ayqSPD}t;jtrjj/WCC]J&-\u0011Xdk4KOMKRquCX]#\u0004|KG{|3T\u0016cD]\u0007JDR\u001en\u000bKPN\u001f+\u0000TbX{\"\u0004yUq\u001aY\u0000|NN\u001cM",
         "97)l\u001cjs*znwne\"\u0006c\u000blcSxg\u001e9qmsa\u0012y\u0003h24M7o1/tI\u0007",
         "FsVJH\tK'\u001eHq\u0010\u001b2wD\r\u0000\u0016N\u001f_\u001fRJ%\u0011BN\u0010v\u007fBU\f\u0006\u0016~\u0017L\bk",
         "`n$O!x{9a\u0019\u0019z</-/saPg.*pABQd\u0004\\&^X \u0013h}qE\u001a9Cs(x#H!emdb2X%+d\u000e2s\"Sq.7c}aX\u001b\u0004\"\"z[5\u0019]Fog$\u0010f]M}-5Za[\u007f\u0004\fp\"pi\u0013+EnWO\"/#'N\u007f\u0006t)e~:`\u001f'x/x\\Etomn<D!vi\u0003",
         "\u00042\tm\u001d_\u00138Y\n\u0010\u001e\u0014$Tl\u0007?\u000f;TO\u001a\u0007\n?B\n\t\u0003\u000f&\u0002j\u001dZ\u0005^",
         "u$\u0011fA}>)\u000e('~b)\u0013\u0017Jah!W'\u001av}!o",
         "\u0015l!LLd\u001b5a\u001d>:G'bDQo.{f\u0017\u0003;2yc(\u000f%.5j\rZo\bh%\u001bO\u0013\u0001fU2N\u001b5Ky\u0017\u0000\u00045y&\u0018O:0G_\u0004y\u001e\u0007OS2c2\u0001Z\\\r|3\rD!,\u00072;Y)LY\u0018+m&\rO\u000f\u0017tJOU#Qwb\u0012q%$h@tRb\u0010o\"\tE0Rh\u0018OOaQ;t\u0016R!U\u000b",
         "H\u000e\u0010\u0016v/\u0015]S\u0004\u00077I^!\u0010~9]\n\u0011@i,]2\u001a\f9d\u0015^C\u0011y`%",
         "\u001d\t[h\b\u0017\u001f\u0012TidK]]\u0002\u0017\u001f\u0015,,\n\u0019-\\:\u000e\u00165Tk\u0010\u000e7\u0007\u001ee\u000e/\u00173\u0000I@<)\u000e\u001ek\u0016OZh%K,\u0016\t\u0010_u),\u00163[\u007f\u0015\f\u000b%+VLA/m\u001bg\r\n\u0011\u0017/aM*\u0013(*V\u001f\u001b\u000e5*l52'\u000b\u0006`@\r3g\u0007\\ +[WT\u0013\b\u001eR5YG@\u001ck;YU\u0015K\u0016,\u000b\u0017\u0012qZ:\u0014S\u001c\u0011[o\rWq",
         "h\n+B\u0014pj\u0011$Cx,(^a\f\u001f5H*^\u000f:\u0011~/]#Bt](d\u0014&8]\u001ed<'&n\u001eG?\u0006uh8z42\u0019\u007f\u0012 ,\u0000\"k<t\u0019\u00047F\u0012~\u0004E3B\u000e&F\u0005sx*!\"\u0000\u0004|\t!2<2n\u000e~\u0010\u0016\u0003@\u001bFG=\u00189Mv\u0006\u0015'u?I}F(gK%\u0013C8|\n\u001b@\u0016x:\u0010\"\f\u001apcr \fFs4\u001ey\u0011\u0006w\u0004",
         "@@\u00045K-\u000fG\u0017&{0XB??\u0007*bY;:\u001c8B>\u0019c\u00005\u0004C\u000e1B2>\u000e\u000f0BmU\u0000\u0012a\u0000Q",
         "vs\u0006D\f_nn\u0003AsnW{jk\u0012W|`\u0006`N\u0005mCd~LeJd_A\u0016\u0004.C\\H\u0002\u0004JC\u0001Z:gb]k\u0007\feZNRQ\u000eXQ=Q\u0006=Q]dt@?FJlff+GLS\np7YS<Y@\u0001R/@\\g#z}:ja3WYDK\u00033LsO{:\u0001\\r{\u0000Z\u0015\u0005x\u0003W\u0007\bX)~@UJ_\u0013",
         "fLI\u001a%En\u0014\u000bAE\u0002f\u0012X@ x2\u001a\u0005\u0019'A~\u0016\r@E",
         "O3Cp%eO'Ia\u001fe\u0001gR]vEw\u001aMP|Rb0Qi\"^}ppv[B\u0014*mC|Nw$LRRgK\u000esU\"^T.\u0010Zod}!yqo]sp\u0015hya\u0014&bJ.P`qUAOpw\u001aoop^M\u0012Ncocuuen\u007f@I\u0014{t[If7U\u0013s=V/\u0013ndo\u0014()",
         "\u0017sku\u001dfI&bawfFakh\u001bT\u0010 6?O\u0003\u0016s:1\u0015:Z\u007f2hw>E,5mNrI$l\u000fJm\u001a#i6\u0006a\u0012z\u000b3\u0019cQwnmLjE\u001d",
         "hLtPN\njW{Q\"V(\u0018}QcaYD-\u0000\u007f\\|N\u0005.srC^{\u0001acYR\u0018\u0003X]ne'2B\u000f?^$*\u0019}Ki? P_nm+3Zs`\r8)F\u000bcl$2xx;e\t\u0014^^FW\u00013Ss`^\u0004\u000f[IFI\u001d\u0015S\u007fNY|(Mj<R}oN\u000e\u007fP~\u0012Y\\=WDTS\r>\u0004(\rNM:4",
         "U\u0002`e\u00069\u000bZ7sw&\u0017G\u0017l)xR\u000b6)N~T\f>v8\u0002A\b\u001bd%'g)8X) c\u00018JF;I\u001a;D-z\u0003\u0015\u0018kGyR/0V.(\u0003V`{0\u0007b(3P\u000b\u001aR1\u0010jF\u001bpS;S\r\u0004X\b&~\u0011\u000ec\u0001\u0011.\u000f\rI\u000e\u0000p\u0016zI:\u0016\u0014\u0018*\u0003\u001bfh\u0017$\u0007\u0016Z",
         "VY@tH\u0011\u0015\\Ms2\u000bC\\_u2\u001d\u0013\\V3O\nA\u001eQ\t\u0003\u001c^Z_i\u0002IG^2",
         "Ko\u0013\u0007\u0018B\bj\u001e\u0000bG\u001f=\b:\u0019\u0019nL\u00004+Pxn\u001c\u0018RgRn=*\u0018iLO\u001d\u001e\u0006E\u0002\\##\u0018gT/PE#Gnv\u0003=YykL\u001c\u001e]sWl\u0001\b-Z\u000e!%@\u001dkOj\u001b:)m\u000fJ\u0019\u0005,Z]{\u0004\u0018,`wR-&\u0000l\u0002m9J\u0001PbKQz\u0010BRiZ\u001a\u0004\u001bX\u0011\rG\u0019F\tl\u001a\u0015[A3*\u0010DX\u0012_s\r\u0004\\\"",
         "a\u0011u}\r\u000fdN3:5\u0000nQPoQ\u0012n-c\u007fR\u0017;\u001d3hG\u0017\u0003",
         "ZB\u001a5D~XY\u00154(\"\u001a\u0016Z7q\u0007\n~\u0011jN*G\u000bSgq(j@HUo6ZxlIW\u0004}bhKG\u001aG\nrKn\u0007zBH3y\u0003\u000e`\u0015SY\u001dWFgXA}gCoQ\u0019\u0005j\u0001\u001an\u0010&SF\u0016tR\"\f\u0000fno-jK\u001bla\u001bk\u0003HqE{zuQ\n\u0014)V@@oJ|_T*7S<H\u0007L1\u0017\u007f\u000b:F7S#\fGQe\u0011$6\u0001[4\u0012wZXFt\u0016G",
         "-\u00119h\u000e;sD0|d;|\u00039u\b\t Ng\u0012Y%j\u0001dt_a)BY.\n>k\u0015<p_7\u007f\u007f",
         "bZt}\u007fU`A{|\u0013\t\"\u000e=<n\u00002s$\u001eN\u0002~@5\u0000b>j\u001a\u00050/\u0002~i\u0001\u0003~\u0016DB\u001c\u0002/\u000eWm\u0005,(\u001e`gy\u001dBVLs8\u0018u\tN~!%~\u0012\\M>=ZSP@\u001a)]<lF\u0002\u000bWSW\u001d\u00003\\&Qs\u000b=y\u001cgF \u001fb%Sg\u0019B(\u001d0\u0018t.q\u0000p\u001cD..\u0017j\u001899|Um\"\u007f3-V>N&.mR\u000e",
         "'7\"\u0002\u000e0%,-\u0003blgcK])k\u000e\u0012Xb\u0002T(\u0012{C\u0019Nu\u0013\"y\u0001l*\u0015b^%{r\u0011KqRG\u000b1OY\u0001c\n\u001fI_]`\u0006\u000b~v-4\u0006u)Q\u0004@/>tF\u0007G\u0004\b*\r\tW/(c\u0004^Y\"4V\u00053H\u0007\u0010@z=y\u0014rKyXN\u0016.\"=R42 +__`z\"\u0012Q_r/uoF\r0(O#P\u0012t&/\"\u0005\u000bpK",
         "$5\u0016\u001fL\u001e&.\u0019\u001e BdaOjkV\u000bp\u001fnmY'\u001c\u001eCyD#t\u007fN@f&}Bg\u001bD\u00131kP\u0018V8<Z\u0019o~\u00193k}@l)|\u001b\u001b\u001ae\u0005?AcBB\u000b!k\\`\u0017\u0010\u0007d@R\u0019:,jpyj\u0012*zJ}g5\u000bio\\W/\u001d@Q\u001bm8\u0004G L\u001a3)\u001c][Hq.&\u001bQ\u0019r}JBLYvM",
         "\u0003(i -\u001d\u0003<c1\u0017\u001dM||\tp\u0001[:e,^\u001c<\f^%r\u0005?mY,Z\u0012\u0011la%Z>9\u0016e$&C\u000b\u001ff'~\u0006\u0018=?<RH1`n\u0000v?\u0011\u001a>#g%+hj\u001c&4\\7?\u000f(:?`j\u0005[:%\"N;G6#(}\u0019z8\u0000am),'\u0001\u000f?Ct\u0016\u00034r=jF\b1\u0003",
         "N;-1$\u000eN&h{FRJ*1n*`\u001ekj7}7\u0017,?0z\\\u00191nrF\u0007]8h5-\t@i*\tvMIombxP\u0018-Q9<Y\u001ej:7!\b\\V",
         ").:p2T{mr1\u0003\u0001f\u007fO3?\u001e\u0014/CP<6q\u0018sg{\u0002\u0010\b2Q\\'\u0014\u001e0WD8\u0007jPLf\u001a'.FQd.6\u0001E`s%\u001ai7Y8\"\u00008agi8u\u000fhG9>t*L8E*\u0010.vWY>7=FH~^,cOybY4\"N5s:\u0018-M\t2\t:.gi3\\#*\n",
         "\u001c\u0017Sc8A\u0006\u001e\\{\u0005\u001e\u0015\rU~i,EO\u000f)\u0005\u0017E\nQ#x\u0000\u0017HV\u0019",
         "TS/\u0017\u001a\u0003\n\u0006&\u0003p\u0003\u0005A/\n\u001c1Y\fsmL\b\bG%\b\u0012]\u0001SOV\u0001XR\r#\u000f\u001c\u0018V=",
         "v\u000bs\tM(nJuB0*fJ*T\\\u00182\u000fs\u000b0tz\bp\u0003\\-gHt3",
         "wc)=\tO<n6soJde\u0011!\u001fV\r%&rU\u001aa|;2Q*",
         "-\u007f\u000bhvw/d\u0004i\u001a+m+\u0000\u001cC#\u0001F\u0001>t\t\u001c;`;\\\u000fzg])g\u0007yht\u001e&,\u0006^\u00075q1\u000b>^\u0014J\t\u001b<i\u001e#t:_`lB\u001e{c\u0000)[5\u0000Fc\u0017#+\u001f<x\u000f\"-\u0006cFn#5{\u007f\\\u000e' \u0004f\u0001\u0006W+\u000bGfme\f\u007fMGWvs:c\u0001*a!xd;lkp{7W5v0\u007f\u0007",
         "\u0004t\u001f\u001a}D\u0010,\u000bZCF\u001f7\u001fg/\u0000\u0005!H\u001a8RG&r",
         "-~oqTv-c*;6*)os.Z\u0018}.(t\bOti}p\n$zt,26\u007f>}*u]q#,hI\u00065**/\"\b({h\u0013",
         "\u0014/7B,lIm2\u0017PpM;!m1hQ\u0001)k7i@9#'\"tK%uG6-A]sIa*Hd?Eis*",
         "%\u0012\u00118o\b;\u0017\u0016\"STh^:!(]6\u0011\u0012\r\u0015I\u00186\u0011\u007f?\r\u0001;=)\u001c[\u0007\tF;\u000eI}\u0015\u0002 2C-85.\u001dm{5/<-@\u0007\b2\u001bhw)\u0018\u001d;cv\u0015\u000b\u0016\u000b.s(I@<-\f\u0001\u001e\u0006\u0001\u0019U.\u0019\u0016z\u0013p\u001e\t\u0010\t\u0017J\"\n66>\n5/\u0006D?\f?\u0016E9(^}\u0011\u007f\u007f\"\u000f~B\u0013&?Ozr",
         "+\u0016z\u0000<}1\u001fu\u0018\u0001\"\"\f|\u001dm\u0010uK'@8Gr\u001e-Dc~>\u0012%\u001d\u0001",
         "'\u0005O.\u0006R+K\u001e1a\u000f,^\n.\u0019\u0006$EK\b\f\u00103T\\SQ\u0010#\u0000\u001a8_\rrB&c\u001b\u0004t\u0005Mm\u0006U69\u0017>\u0011\u0017 Y\u0016k\b\u0013M",
         "o\u0012+\u000fhQm\t$\u000e\u0004\r/FfkV\tq\u001aqB[.R\u0000FMi)F\nzWm\u0010_Ux`y,eW]rhXqW#^K\u000eO:UZz\u000fz3&Z_\u0012n4!HZT=2kby!o\u0018RKU0Z*P\\N\u0007x\u0015EaaTl\u001aYAj,:\u001b|BK\u0007q-\"0hUx\u000e!M\u007f\u0007:\t\u001b\u0000~\u0006:Vp\u000ecWxj",
         "%qC5;84:Mo\\/bg\u0014t,\u0000u)Jt\u0015\u0017q\u000fQd0\u000bw%Yw%\u00003v{r;'u\u0006Bn\u001e+/\"Hi: /(i5\u001a\u0010\u0003+e?&\tr\"Sa\u0012\u0000.1lK\u0002,\u001f\u000bKt'{< oi p\u0014\u0019BV\u0007(1\fFR\u0015\u0012\u001f3`J7v/-j\u000e0w5/\u0013s'%w()5-tt{El04pK",
         "=Lf?pg0\u0018.=I`!]r\u0002\u0016Er\u0012z \u0015nb\u001eG0\f}t\u0001r)wE0?P.6=]\fD\u0013tiC3Q\f'XJKpk\t_W\u001a!;6fPHb(\u0013@c)G\u0016\rXp#g`-x|:|\"\u00064\\\u000by\u0017\rXu\n.\u000brjr#o\u001c+Tt\u001bbPy\u007fcH#;wb2\n\u001f",
         "6(P\u0018\u0013\u0003k{\u0013\nb\b6q\u0006\r\u000f35\u0014Z\u001e\u000bL)*Q\u0018\u0007\f[/\u0010MXB7v\r\r\\r",
         "\u001b:Ce3|Fi\u0000wBv\u0017t\u001f\u000e.0\rbHs9bOer",
         "\"]dr$G$\u0019'1\u0019DrZ\u007fkuv%\u0017 5$!#H\u007fvsD}\u001dvb\u0019\u001b{LygtQf\u001f{\f",
         "\u0013&sr\u0012~\u000b>.r|}\u000e\u0000(!\u0013x\u00180Ou\r\"Ol#,\u0010bK\\",
         "$eX!n\\'x\u0004\u007fV]4{\u0006 :oi<\\\u007fV\u0005\"|\u0018z0\u0003f?[G-Vh7\t!7\t$8f",
         "6 %'[{>xg|;/5cX'UwazakY\u007f8\u0018et\nx=!)x\u0002!_",
         "c']H\u0017%brTP.ow-\\QTs`*E\\BPg0K1C(7 F@\u001e{t27\\\u0012%m:F\u0001Af\u007fK",
         "LBO\u000eM A\u0016\u0007\ft'PS|\u0004,'\u0004#\b+5\u007f;:z\u0001L\u0010!3\u007f<\u0010\r\u001a3}\u001f+$\u0019?j!\u0010\u0012\u0018\u0003[?:\u000bG9X\u000b;\u001339O1\n\u000e%&z0\u00050>;m\u0007$\u000eE@\u0006X&\u0019\u001a6O0E\u001c\u0011\u0002W>6!\u0010OP\u0004,\u007f\u001a\u0012{\u0001\u0019\f\u001c\u0010ta\u0014\"D\u000eL\\\u000e+\u0010\u00016",
         "\u000bG&E~\u007f\u0006\u0013nGGx\u0017V=K\u001a]\u0007!5V\u001aOgC\u0002U\u0004-\u0002>\u0013p\u0016E\u0002\u001des%VK\u0015`P'@\u0001>;V\u0000eu\u001eaN\u0003pi&f\u00136}E@6q\u007fEK\u0007\ru\u0002wY\u0016aJ:Fy?gIvfy\u00014\u0017\fT\u0004(:o<Qa:\u0006O|_\u007f\u000b>*wgUCcAyz\u0004\u0001_",
         "R\u0007$\n\t:\u000eM\"Om%\u0019\u001a\u0010\u0005\u0000&\\H\u0005y,\u001fwD\u0001i.\f\b[\u0016\u0004\u0012\u0019WLv~*\f\u0004\b{~\\#L\r\u0014i\r~JW*NQ\u0005vT\u001aL-\u0018OS\u000bp\u000f \u0004W/s\u0002,u\b\nY<\u000fLjuU!%PK W*2~I\u0015H+;\u000bJ*J\u0001\u0005Sn(5\u0001}NRqH\u0016/\fUK\u000e\u001c~\u000f\u0006'W\u0001>\u000b6",
         "Ln6,hn[j9>U*Y}?$.=4oo%1jIx=g6PX>):o-Olk=U",
         "J\u000eeG\u0013*QY \u0011+(\u0016Oa\u001a\u0016v\u007f=yFo\u0016\u0004*P\u001e\u0017\u001fJ>q\u0007\u0014+s\u0013Y\u0011`vz\bo\u001dStc2&?t*j\u000e_&\u001b\u000f\u00033X?k\u0006_%}\u0011\u00161Z\r \u0017J\u001fB%#F{\tt AM[\u001dC>Q9O1D\"y\u0002H\u0014t-Z\fk\u001c}\"d|\u001b7TZ!\u0017\u0015*\u0005\u0018\u001dMF=G\u000e}L\u0013$Cc",
         "*\u0019\u001f#@g1NZuxevX\b@6|\u0002OX{\u0015|\b2\u000b| \u007f'9,[3f\u001eD_s:m\u0017,:h(i \u0017\u0006IIm`\u001a\u001b|\u0003:\u00074?E\nAe\u0018#xGM\u001dDVW\u001dQ\u0005\u000b\u001bZ8M%\u0013_d)kd7\u0001C*N39\"z(F1*_j\"o`. \u0018Hz4M[sFge\u000fg)\u0015p'\u0019\u0007(@i#t",
         "\u0018\u0018A2-\r\u0015L\t0\u0014\u0014EYi4ko\u0018_Vd(\u0004\u0016B\u0007&\u0014^EUE0t_\u0010LA]",
         "woCh'\u000er\u007fX)\u0019\u0005$r@6u7t>\u001a`\u0019\\'nZ;|\u0002rgNQ",
         "[\u0019\u0011X/\"JR\u001f\u0002H5\u001c\u000f\u0012#3km~\u001a-\u0001\"{\\\u0006\u0001x\u0015Q\\'32\u001bO}\u0007\u0007,7\u0001n9:2\u0015W\u001dJ\\\t5mD\u0019$s\u000bh~\u0006\u0007w\u0001T^\u001b\u0011\u0007(\r\u0013?Y7\u0019LX\u0001#\u0003\u001f\fx\u0003\u001c\u0006(^I\u001e\u0001\u0006\u0012t`7?*\u001e\u0001_#S+\"ayKcv1S\u001aE\rs!H[{\u000fu+T\u0019\u0006\u0018'iS#@\u0012vj\u0000O\u0019\u000f6n0",
         "@8l#+vX>~4\u0016-\u0013n}\u0016gqm9_g'xZ\u0012E$r\u001ad>=7(*p\"76J,R$? J2q\u0007b0&\u0007a\u0019l&o\u0002d\u0013w\u0019d\tN\fcmF9m:h\u001et\u0013_)m>q\ba:c'W\u0006z;d2xp\u0007\u001cv'L\u0011O 6f\u007f\u0019r&@]zuD&< m'\u0006!\u0006fgv\u0005rj?z6\u0001B",
         "9ZZ\u007fQL1K\nj;KiC\u001bm|[\u0000U\u0006aC\u000e`A_k;\f}\u001b\u0019jB\u0004lK\f\u0000",
         "t\u001e\u0014\u0015\u0011n*K\u001d\u0001{n%\f\u0014\b\u0017\\sMIPK\u000bu\u001eEQ\u001929\u0012M\b{7&\u0010\u000e\u0005\u001eis\u0019\u001ao",
         "K)cl\tB\\-l~4\u0006^:jdO\u0011y5{sO|_y|z\u000e\u0001H+>}4\u0010\u000e?c$I\u0007\\}d\u001e",
         "\u0013H06eY\u001b\u0010rm\u0005\u0001\u001b\u0016Mg8\u001f\u001eJ0pj]\u0019p!6~\u0000@\r6d<\u0007z\u001cppa^\u0007\u000b\"2fd",
         "k+e\"xOz`kx\u001fX,=VyT_ELEF\u007f`cLfgdz>M?]|XaK\u007fzXO9OVU/s@oR}|WAAT{ TMUcRP\u0000M+4uytd`ibzsOV7)tcdv~ #mijK!N|LN]^@M_,V]%z]p?\u0019e\u0005lladzX``\u000fu\"Fd+rbp\u0004c\u0011u(r@>hapf\u0000\u0000",
         "FBz~@;DYu\u007f,g\u0006\u0016'(KNqK\r\u0013}3\u0014G\u0001,i3IUs\u0004`\u007fjh\f~BhhCv{VMov\r;NhaJ4<G2g\u0000\u0006\u0001\u00168eU\u0010\u001d~AMh\u0003.EP[Dw(\\`Zg\t,H~\u0010j\u0006\u001dhKrW:|U<X\\1\u001eU2MQqA@?Q^p<Wm\u0013YJz]<\u0010\n&#@|\u0014:",
         "t>eJy\u0014*kl^\u0013\u0014%,eW\u007f&sm8\u000f.qu>4\u000eqH92<W\u0013M&0\u007fZv\u0013s9k0",
         "Yw\u0007\u0017&\u0001Yc\r\u0006\u001c\u0001\u0017#\u001dIE$\u0007KV\u0014z\tJ>\u0014\u0019E\u000bgu\u000f+[\u0015WM+7c'pW/5s9J?55Z$ww\u000fMM \u0003UR-m>Zs &u^jv(/-&g4]\u0010$\u0005^sQ\nf\u0001\u00015!\u0010[\u000eg~\\\u0012U8f6\u000f\u000fqXw@\u0016t,\u001eU6Q\u001f\"\u0003\u0004tmDf\n\u00023\u0006J{[@\u000f]\u000er]\u0007dS\u0013#\u001f;>\u0000\u0004a\t[?U\u001ded",
         "jmyv-mhvvwA1*98#z\u0013Mj\u0013-\u0001+`+\u0019.{;BO \u0015\u0011\u001bvg+\u0005(e}e2\b\u001f8?J\b#\u000f:L-\".;\u0005z*\u000b\tyeOq0px1m/8)**\\p9v/6x\\\u000e8':{Er-\u000bkwy(x\u0003):Y#33\u000b_[$I-i}qs4:;?vIr0j<%%+-*8\u0015",
         "\u0016s9KP\u001bFr+\u00116O\u0011.-\u0016_C( -\u0006[%M8wA\u0006I\u0014%7E6",
         "L`H$- X8\\d\u00138J<_0o>LQ_$m(P4\u0014)rf6",
         "&\u00066~\u0019:<Yzqv90\u0014g)\u001a\u000bgV=tN\\!\u0004\u007fv\u000e?/\u0017x7va&\u0013ys\u0010gbP:N\u000badRz)\u0013 b\u0019\u0007",
         "p]T\u001cPWxL\u0004\t:J.F\u0007=SJ4Mh\u0011ZO1\u001b\b\u0005\u0003EI",
         "hi\u0006\u000bj\tr`\t\u0013WVas\u0000\u0016;d64[Hg31aQO5\n}mY\u0016W",
         "> o\u001d_e<;`\u001c39~t?Ft-443ra\u001fo\u0005\rE\ba\u0010a.YV#k\"oRm\u0013b=2|\u000e\u0019,b\u0001xq\u0016\u0000\u0014\u001fe\u000b\u0018\u0003\u0006\u0014\u001e]f,aoKj2?gdHa:;`\u0012\u0019|\u001b5  n\n\u000e\u000b \u0002[X\u0011\u001fe\u0011OB>2<#Ss'\u0017\u001fa\"\u000e2cf=\u001bB>k?_N\u000e'6b\"Y\\e1XdS\rfb4=NMbR",
         "R@/*hrHI 2U-[Z)79\u001f\f\u001drijH\u000bHxn7qGDp7U",
         "GJE bt_\u000bCk\u001fvW\u000b\u001c}sD\u0003ND%\u001f/T\u0017\u0006pzq\u0001\u001e\u0012\u001a"
      };
      i = var4;
      String[] var5 = new String[124];
      var5[1] = "java/lang/Long";
      var5[5] = "java/lang/Boolean";
      var5[7] = "java/lang/Double";
      var5[12] = "java/lang/Float";
      var5[13] = "java/lang/Void";
      var5[18] = "java/lang/Integer";
      j = var5;
   }
}
