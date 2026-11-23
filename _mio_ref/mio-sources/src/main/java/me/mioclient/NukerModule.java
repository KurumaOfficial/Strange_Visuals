package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class NukerModule extends Module {
   private static AntiCheatModule m$$zA67mTjlYX55OM3SPMirjYcx87ybKD630qGcbOThbE1mvW6l4stS3JpUDsJKKdh76RTVJ8FaKyGu5DZlzk0z6IMiAk7TccQxl;
   private static ItemSaverModule m$$D4lFXpBpcrEvEuhS7GS9sltmbC5ZW4fjg11rZKHixtqBHMj1iyCUFPC4EukzMr1NyfUvUaBgonpEuHQvouE8RObacM4Lx3C2C;
   private static SpeedMineModule m$$F261L5zn572oF8HOCRml9KmD1hw4V160HaQkzzKp5OMTB1u1VseP4AemZCZLbphzGEWPwpKjT0zB0p7vxmU90dKRwhhaXhetD;
   MioType0042 m$$R8YhaLkcLfvb6vWeHWlTHKOLVySWDl6piVPaDJ9nklYeMq2GrBCL1l2YsQ3HaHB3v2aulWRhr9c6NDMi1kHC8Zn6IEwMDVPJX;
   private MioType0042 m$$3ZbwYXVXqU7N7XaREpxWY7l4yqWz8KbnaMHrinhvB3vEWmoc0vLK7jBhmBYYrZCWp3waJjuiO4c1HiZ6iLXJNrpyJK5dawidB;
   private MioType0042 m$$F7of3aAICVTwgo8M1Wf8AUnStgnWm7YczUUOrYMgD2jhbZ8JX84Ycm5fUfugA7mI8jRv93rLRtV0oHz6rrWTPNizPc2SbSB1q;
   private MioType0042 m$$o040BWKSpfUDPOCN4XJKZIydmsSpck5rvH3SeQnFynCgfSnYOtSvYCi8n0K1qWf9S0YClMSJgAajt0yODvGytqia7T1H8tDSW;
   private MioType0042 m$$0P3JSDIkTLZNkWtjoxZyeYoBWKUNuGAiCqgE3OcVVTguICpJxZspdNquJN9YcU8vmQSrhvIA2c47jdkGdnzfyUafdh43QwCx2;
   private MioType0042 m$$5YrWD9X5fg7vymWgrNTLguiEsrO54SgGqPRSfqNSkmRIPbJaLpWwKCUBATrbOa57X8BZH48iODoQZOBEorSBbhZ5SNTBnCqaS;
   public MioType0042 m$$sJyc0HTNmWYHvmci4nBBGM3wv6QJO3hqsCQQ5uhLfgV1TDlMUiInjeQvnpuXqZgeisXr3IdwPRWiMj2sYh3mirCjd5sb8fy7N;
   private MioType0042 m$$3LOFcEVLJ8M8wNPxMFeRT7P7oyqprXfzX4i4K0wb5J2C5dyAOs7kmJR020fVzYNPY5vmzC2cRy24WJ6X47r4vcg8vMjO3EeMw;
   public MioType0042 m$$tbjqkkSpqYTdYqilbX5FUL1jEPsq8PnTubBVW9JkLgmIg2A9T0bprThATfjJdqmuO22ldtD35rqWXaLyaNO7pZlqNcn1YZeUd;
   private MioType0042 m$$DAsWvbVj3OrrFwd4wT2A7rftOI6AGH3rQiY9z4FG9Xrj8dFcXophgVTJv3BCNJObyqHa3LyxjX82Qf34qYFZjHGFauEjKqnTV;
   private MioType0042 m$$UnbxdnErYr7j9F9Vj2BTa4wikUZzEkTFb2tLnBKVCROINgMLGEETqzfcHDMmDbox5djjVvoaaMlkl08qNA39Zs5CbRPEogHYC;
   private MioType0042 m$$Z6EUUj4FDx4m0qiqPs5DlSTiNmA268dyvCCkBGBDrfQeq8OcnddWNZCo5WjQI1JvlzM7O91I6rEzjPCETMGekm6NrC15WMt9K;
   private MioType0042 m$$neitNHFhYRBTdmcfFxJ2iu6cM2CWwTr7lfAIwpRCKiFGZtjzuVZ52iBpYEH3BaJrWGwjS3LFN4GEG1nzEJvyAJCaVeEJaAxk8;
   private MioType0042 m$$5iaOnIK7Egft4j8gyRkXHl4Q3i7XLo7zZQnwolVArbLGBhPK36TS9dWxnZVb7j5druydJA8zGPxVqGs1lrNEeoa4ibUiruSD4;
   MioType0042 m$$iqi4xPSEYNpQkheB0xfqrZo5DmwgYKuUTcbTCD0zULH5zRxQTQ7DzgHlgDdzovvLBr7pYoyUT6wowDds3509ZKGqpUCZkhIck;
   private MioType0042 m$$SfNtVXjTRdrWj94c8CtQu1XcCGR6WedwNJI1BMyxbd5C5Us4zLSM9lzsF33qzYZJFg68toh2pYGl9UHxQEYAM4rXR9dbur2Pj;
   private final MioType0414 m$$V9AkOZLyS2Gv2OZsQtBHo4WsJMbhFMhQu3NC1XPy7uWOrPMyJufmekYpOXY3QMEuYAi8jWsES7BsAEkB1QVd32McPAgBHC6wR;
   private final List m$$gGnMoVtt2nS5azoEZShVRy6uF1f9V4xkTa0OvkncyW9WxdGxT5BswViGSmd6WYbWHeIX9SOQJGdpyiTskRBMvTz7QR9uIhWzE;
   private final MioType0557 m$$WbEjVhbrrcIHLCAJZZxvrHkLfDY8YuMBParqHb8mgREr3sC55btFq9xgxJgY7hv3S5fhkf14Ylhr0w05ANFjDclMCC91zyz5T;
   private final MioType0557 m$$zkD2uTytnUyB24ucGEKbN77iz4cCQvuvA0NuAaoG0t3b8KUFP6DyfYrJUzSmcwaOdeetoQ5DqSFxl5JO88aRZSZeXuyLP1I75;
   private BlockPos m$$k7Fh34rSPwe8Q1clMESPWbTaKhawEwoT0UbuNnga3L4wbhuCYd7mUlkV0viNM3npiTO189RYAnfbm9Gc8RKdvXkNhG9RFVsZd;
   private int m$$DbSqniOHL4l1A5ryKYeQQhI6L5w6OI1OQ4yR6WipE4R64G9m4Oo5p38CVvhK4diOmYQmpaXHy85QhC73qCoZ2Ahpf97GLVPQi;
   private Block m$$7QIJFYfLmLWpWgWgBBhIceD0n2P7dniZunxgvkSjNQRBr8ezur6AcUB7Dto8c6Prxcw44hVbmuLj9axgIxNPe2JI9jncpdWYb;
   private boolean m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh;
   private boolean m$$E2m0BAv46DU5hfyrPxyMvy4ucAmu6urFsqkYcnh5bYVKAwrqatYIbjYZSJP0NdMUX0KHHJtm8spb80ss3gtHG8qnTLv6242By;
   private static int protectionSeed = 242206781;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public NukerModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      NukerModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$V9AkOZLyS2Gv2OZsQtBHo4WsJMbhFMhQu3NC1XPy7uWOrPMyJufmekYpOXY3QMEuYAi8jWsES7BsAEkB1QVd32McPAgBHC6wR = new MioType0414(this);
      this.m$$gGnMoVtt2nS5azoEZShVRy6uF1f9V4xkTa0OvkncyW9WxdGxT5BswViGSmd6WYbWHeIX9SOQJGdpyiTskRBMvTz7QR9uIhWzE = new ArrayList();
      this.m$$WbEjVhbrrcIHLCAJZZxvrHkLfDY8YuMBParqHb8mgREr3sC55btFq9xgxJgY7hv3S5fhkf14Ylhr0w05ANFjDclMCC91zyz5T = new MioType0557();
      this.m$$zkD2uTytnUyB24ucGEKbN77iz4cCQvuvA0NuAaoG0t3b8KUFP6DyfYrJUzSmcwaOdeetoQ5DqSFxl5JO88aRZSZeXuyLP1I75 = new MioType0557();
      this.m$$k7Fh34rSPwe8Q1clMESPWbTaKhawEwoT0UbuNnga3L4wbhuCYd7mUlkV0viNM3npiTO189RYAnfbm9Gc8RKdvXkNhG9RFVsZd = null;
      MioType0042 var10000 = this.m$$o040BWKSpfUDPOCN4XJKZIydmsSpck5rvH3SeQnFynCgfSnYOtSvYCi8n0K1qWf9S0YClMSJgAajt0yODvGytqia7T1H8tDSW;
      Predicate var10001 = var1x -> {
         MioType0042 var2x = this.m$$F7of3aAICVTwgo8M1Wf8AUnStgnWm7YczUUOrYMgD2jhbZ8JX84Ycm5fUfugA7mI8jRv93rLRtV0oHz6rrWTPNizPc2SbSB1q;
         return var2x.getValue() != MioEnum1260.QUEUE;
      };
      int var4 = 462569197;
      Predicate<MioEnum0113> lambdaLocal3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal3, var4);
      var10000 = this.m$$0P3JSDIkTLZNkWtjoxZyeYoBWKUNuGAiCqgE3OcVVTguICpJxZspdNquJN9YcU8vmQSrhvIA2c47jdkGdnzfyUafdh43QwCx2;
      var10001 = var0 -> {
         SpeedMineModule var1x = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         return !var1x.isToggled();
      };
      int var7 = 462569197;
      Predicate<Integer> lambdaLocal6 = var10001;
      MioType0042 var5 = var10000;
      var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal6, var7);
      int var9 = -196122579;
      MioType0042 var8 = this.m$$5iaOnIK7Egft4j8gyRkXHl4Q3i7XLo7zZQnwolVArbLGBhPK36TS9dWxnZVb7j5druydJA8zGPxVqGs1lrNEeoa4ibUiruSD4;
      var8.m$$tPGyk1Tzo5VjMf1BV6Fnsr7N05IVHPnSubjcYBOv3eXWukGSCWPQEKIVfEPgs5hjVLY0GC7JyeodLOQ6ZfWgsgPlsczHnneAW(var9);
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$3ZbwYXVXqU7N7XaREpxWY7l4yqWz8KbnaMHrinhvB3vEWmoc0vLK7jBhmBYYrZCWp3waJjuiO4c1HiZ6iLXJNrpyJK5dawidB;
      return MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var1.getValue());
   }

   @Override
   public void onDisable() {
      boolean var2 = false;
      KeyBinding var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.attackKey;
      var1.setPressed(var2);
      this.m$$7QIJFYfLmLWpWgWgBBhIceD0n2P7dniZunxgvkSjNQRBr8ezur6AcUB7Dto8c6Prxcw44hVbmuLj9axgIxNPe2JI9jncpdWYb = null;
   }

   @MioContract0703
   private void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(MioType0516 var1) {
      NukerModule var6 = this;
      if (!var6.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         List var10000 = this.m$$gGnMoVtt2nS5azoEZShVRy6uF1f9V4xkTa0OvkncyW9WxdGxT5BswViGSmd6WYbWHeIX9SOQJGdpyiTskRBMvTz7QR9uIhWzE;
         Predicate<NukerModule.MioType0900> lambdaLocal8 = var0 -> System.currentTimeMillis() > var0.b;
         List var7 = var10000;
         var7.removeIf(lambdaLocal8);
         this.m$$E2m0BAv46DU5hfyrPxyMvy4ucAmu6urFsqkYcnh5bYVKAwrqatYIbjYZSJP0NdMUX0KHHJtm8spb80ss3gtHG8qnTLv6242By = false;
         this.m$$k7Fh34rSPwe8Q1clMESPWbTaKhawEwoT0UbuNnga3L4wbhuCYd7mUlkV0viNM3npiTO189RYAnfbm9Gc8RKdvXkNhG9RFVsZd = null;
         this.m$$DbSqniOHL4l1A5ryKYeQQhI6L5w6OI1OQ4yR6WipE4R64G9m4Oo5p38CVvhK4diOmYQmpaXHy85QhC73qCoZ2Ahpf97GLVPQi = 0;
         MioType0557 var56 = this.m$$zkD2uTytnUyB24ucGEKbN77iz4cCQvuvA0NuAaoG0t3b8KUFP6DyfYrJUzSmcwaOdeetoQ5DqSFxl5JO88aRZSZeXuyLP1I75;
         MioType0042 var9 = this.m$$5YrWD9X5fg7vymWgrNTLguiEsrO54SgGqPRSfqNSkmRIPbJaLpWwKCUBATrbOa57X8BZH48iODoQZOBEorSBbhZ5SNTBnCqaS;
         Integer var10 = (Integer)var9.getValue();
         long var10001 = var10.intValue();
         int var14 = -1642444778;
         long var12 = var10001;
         MioType0557 var11 = var56;
         if (var11.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var12, var14)) {
            SpeedMineModule var15 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            if (var15.isToggled()) {
               SpeedMineModule var57 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
               MioType0042 var16 = this.m$$5YrWD9X5fg7vymWgrNTLguiEsrO54SgGqPRSfqNSkmRIPbJaLpWwKCUBATrbOa57X8BZH48iODoQZOBEorSBbhZ5SNTBnCqaS;
               Integer var17 = (Integer)var16.getValue();
               long var19 = var17.intValue();
               SpeedMineModule var18 = var57;
               if (!var18.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var19)) {
                  return;
               }
            }

            MioType0042 var21 = this.m$$F7of3aAICVTwgo8M1Wf8AUnStgnWm7YczUUOrYMgD2jhbZ8JX84Ycm5fUfugA7mI8jRv93rLRtV0oHz6rrWTPNizPc2SbSB1q;
            MioEnum1260 var58 = (MioEnum1260)var21.getValue();
            NukerModule var23 = this;
            MioEnum1260 var22 = var58;
            List var2 = var22.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23);
            int var25 = 489939080;
            MioType0414 var24 = this.m$$V9AkOZLyS2Gv2OZsQtBHo4WsJMbhFMhQu3NC1XPy7uWOrPMyJufmekYpOXY3QMEuYAi8jWsES7BsAEkB1QVd32McPAgBHC6wR;
            var24.m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(var25);
            MioType0042 var26 = this.m$$F7of3aAICVTwgo8M1Wf8AUnStgnWm7YczUUOrYMgD2jhbZ8JX84Ycm5fUfugA7mI8jRv93rLRtV0oHz6rrWTPNizPc2SbSB1q;
            if (var26.getValue() != MioEnum1260.QUEUE) {
               Function<BlockPos, Double> lambdaLocal27 = var1x -> {
                  MioType0042 var2x = this.m$$o040BWKSpfUDPOCN4XJKZIydmsSpck5rvH3SeQnFynCgfSnYOtSvYCi8n0K1qWf9S0YClMSJgAajt0yODvGytqia7T1H8tDSW;
                  MioEnum0113 var10000x = (MioEnum0113)var2x.getValue();
                  BlockPos var4x = var1x;
                  MioEnum0113 var3x = var10000x;
                  double var5x = var3x.m$$p9GWRGChVaVpm5P6yRGtdlNKDcGtrJpifQ555svBWmWdYTSq8Mp9BqWhGQCZpy0fCBIoXgWD5yPDm3kjJ500p5IZDkwbRrCV2(var4x);
                  return var5x;
               };
               Comparator var29 = Comparator.comparing(lambdaLocal27);
               List var28 = var2;
               var28.sort(var29);
            }

            SpeedMineModule var30 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            boolean var3 = SpeedMineModule.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var30);
            List var31 = var2;
            Iterator var4 = var31.iterator();

            while (true) {
               Iterator var32 = var4;
               if (!var32.hasNext()) {
                  break;
               }

               Iterator var33 = var4;
               BlockPos var5 = (BlockPos)var33.next();
               MioType0042 var34 = this.m$$neitNHFhYRBTdmcfFxJ2iu6cM2CWwTr7lfAIwpRCKiFGZtjzuVZ52iBpYEH3BaJrWGwjS3LFN4GEG1nzEJvyAJCaVeEJaAxk8;
               Boolean var35 = (Boolean)var34.getValue();
               if (var35) {
                  BlockPos var36 = var5;
                  double var59 = ((Vec3i)var36).getY();
                  ClientPlayerEntity var37 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (var59 < ((Entity)var37).getY()) {
                     continue;
                  }
               }

               if (var3) {
                  int var40 = 96659701;
                  BlockPos var39 = var5;
                  NukerModule var38 = this;
                  if (!var38.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var39, var40)) {
                     continue;
                  }
               }

               int var43 = -1741003667;
               BlockPos var42 = var5;
               NukerModule var41 = this;
               if (var41.m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(var42, var43)) {
                  AntiCheatModule var60 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
                  int var45 = -624793359;
                  AntiCheatModule var44 = var60;
                  if (var44.m$$HOe9QSdvFlrCY0xlzu9Vulbj8QYGUaioq8C0jtFcmQ2QOPGOKiaI3R4Ljqp3E0bPN4JlOb0xVHIli9B9uPH0jVNNnkEJrtb0t(var45)) {
                     break;
                  }

                  this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = true;
                  int var48 = -809600471;
                  BlockPos var47 = var5;
                  NukerModule var46 = this;
                  var46.m$$IzxcqkpClb8Znlv4jJPsTXKy04vCFgMkaBfmaloOmh91rQYi68ZafUsmGvgvjcdiuck65TUY9MXagqnqjHV2JFZ1PDmEcSaYg(var47, var48);
                  this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh = false;
                  int var50 = -1036018400;
                  MioType0557 var49 = this.m$$zkD2uTytnUyB24ucGEKbN77iz4cCQvuvA0NuAaoG0t3b8KUFP6DyfYrJUzSmcwaOdeetoQ5DqSFxl5JO88aRZSZeXuyLP1I75;
                  var49.reset(var50);
                  int var52 = -1472254479;
                  NukerModule var51 = this;
                  if (this.m$$DbSqniOHL4l1A5ryKYeQQhI6L5w6OI1OQ4yR6WipE4R64G9m4Oo5p38CVvhK4diOmYQmpaXHy85QhC73qCoZ2Ahpf97GLVPQi
                     >= var51.m$$S3HE5UTNIB76Xi52QZRRmFlcPHZ1Kb6kFus8n2yg2w7v4vuSwMVKS3BIPQTIciuWUIYsfTqIWl3QnASVDKooW9aBMSzyFXLSx(var52)) {
                     break;
                  }

                  if (this.m$$DbSqniOHL4l1A5ryKYeQQhI6L5w6OI1OQ4yR6WipE4R64G9m4Oo5p38CVvhK4diOmYQmpaXHy85QhC73qCoZ2Ahpf97GLVPQi > 0
                     && !this.m$$E2m0BAv46DU5hfyrPxyMvy4ucAmu6urFsqkYcnh5bYVKAwrqatYIbjYZSJP0NdMUX0KHHJtm8spb80ss3gtHG8qnTLv6242By) {
                     MioType0042 var53 = this.m$$Z6EUUj4FDx4m0qiqPs5DlSTiNmA268dyvCCkBGBDrfQeq8OcnddWNZCo5WjQI1JvlzM7O91I6rEzjPCETMGekm6NrC15WMt9K;
                     Boolean var54 = (Boolean)var53.getValue();
                     if (!var54) {
                        SpeedMineModule var55 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
                        if (!var55.isToggled()) {
                           break;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 200)
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0396 var1) {
      MioType0396 var2 = var1;
      if (!var2.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()
         && !this.m$$6wBLMxIedwf99EK6H4AuINp7g10aM7BxeLfsUHeLKCpCWLhQNrLFDIJfEfmjtXr2NFzUVxfrNSi64mKrCfuvoLFpxPMuFvcfh) {
         MioType0042 var3 = this.m$$F7of3aAICVTwgo8M1Wf8AUnStgnWm7YczUUOrYMgD2jhbZ8JX84Ycm5fUfugA7mI8jRv93rLRtV0oHz6rrWTPNizPc2SbSB1q;
         if (var3.getValue() == MioEnum1260.QUEUE) {
            MioType0414 var10000 = this.m$$V9AkOZLyS2Gv2OZsQtBHo4WsJMbhFMhQu3NC1XPy7uWOrPMyJufmekYpOXY3QMEuYAi8jWsES7BsAEkB1QVd32McPAgBHC6wR;
            MioType0396 var4 = var1;
            BlockPos var6 = var4.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
            MioType0414 var5 = var10000;
            var5.m$$g68LHQS9dXtCgNnldFAhgCOcDSHvFnr6KnvO64EbkxaxnLgFdnmjA6CgvOwiRECuiRSI1qsn1hcLZkpzMPCJ9QJdy1NXw8SgW(var6);
            MioType0396 var7 = var1;
            var7.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         } else {
            MioType0042 var8 = this.m$$3ZbwYXVXqU7N7XaREpxWY7l4yqWz8KbnaMHrinhvB3vEWmoc0vLK7jBhmBYYrZCWp3waJjuiO4c1HiZ6iLXJNrpyJK5dawidB;
            if (var8.getValue() == MioEnum1324.CLICK) {
               MioType0396 var9 = var1;
               BlockPos var10 = var9.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
               if (MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var10)) {
                  MioType0396 var11 = var1;
                  BlockPos var10001 = var11.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ();
                  int var13 = 1526234814;
                  BlockPos var12 = var10001;
                  this.m$$7QIJFYfLmLWpWgWgBBhIceD0n2P7dniZunxgvkSjNQRBr8ezur6AcUB7Dto8c6Prxcw44hVbmuLj9axgIxNPe2JI9jncpdWYb = MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(
                     var12, var13
                  );
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      MioType0042 var6 = this.m$$F7of3aAICVTwgo8M1Wf8AUnStgnWm7YczUUOrYMgD2jhbZ8JX84Ycm5fUfugA7mI8jRv93rLRtV0oHz6rrWTPNizPc2SbSB1q;
      if (var6.getValue() == MioEnum1260.QUEUE) {
         SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var8 = -1501194592;
         SpeedMineModule var7 = var10000;
         MioType0502 var2 = var7.m$$q0fWKCj3gzUQosg2XRK0ysoJvxZ4UvAgrPin46NhLly7wWr8PDr5ZeQuY1oq3kLZNecSKsyXzYCC6OvJZpBMDgTEA1EpLdMbm(var8);
         int var10 = 309924956;
         MioType0414 var9 = this.m$$V9AkOZLyS2Gv2OZsQtBHo4WsJMbhFMhQu3NC1XPy7uWOrPMyJufmekYpOXY3QMEuYAi8jWsES7BsAEkB1QVd32McPAgBHC6wR;
         List var11 = var9.m$$wLQuyscpfyc2Z2gN6627bM6TMSBcrjeUxBpWiy9AmfBWOKXG1p6hrIbnPP8iw5E5bvsE8Mw0DCwFZS5QV5mVlEnmpg7BgmuU3(var10);
         Iterator var3 = var11.iterator();

         while (true) {
            Iterator var12 = var3;
            if (!var12.hasNext()) {
               return;
            }

            Iterator var13 = var3;
            BlockPos var4 = (BlockPos)var13.next();
            SpeedMineModule var14 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            if (var14.isToggled()) {
               SpeedMineModule var10001 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
               int var16 = -755079400;
               SpeedMineModule var15 = var10001;
               if (var4.equals(var15.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var16))) {
                  continue;
               }

               if (var2 != null) {
                  int var18 = 1563572382;
                  MioType0502 var17 = var2;
                  if (var4.equals(var17.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var18))) {
                     continue;
                  }
               }
            }

            MioType0042 var19 = this.m$$SfNtVXjTRdrWj94c8CtQu1XcCGR6WedwNJI1BMyxbd5C5Us4zLSM9lzsF33qzYZJFg68toh2pYGl9UHxQEYAM4rXR9dbur2Pj;
            Color var5 = (Color)var19.getValue();
            if (var4.equals(this.m$$k7Fh34rSPwe8Q1clMESPWbTaKhawEwoT0UbuNnga3L4wbhuCYd7mUlkV0viNM3npiTO189RYAnfbm9Gc8RKdvXkNhG9RFVsZd)) {
               int var20 = 1065353216;
               Color var25 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, 1.0F);
               long var21 = 4652007308841189376L;
               var5 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25, var5, 1000.0, 0.0);
            }

            MioType1208.MioType1212 var23 = var1;
            MatrixStack var26 = var23.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            int var24 = 1065353216;
            MioType1103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26, var4, var5, 1.0F);
         }
      }
   }

   private void m$$IzxcqkpClb8Znlv4jJPsTXKy04vCFgMkaBfmaloOmh91rQYi68ZafUsmGvgvjcdiuck65TUY9MXagqnqjHV2JFZ1PDmEcSaYg(BlockPos var1, int var2) {
      BlockPos var13 = var1;
      if (MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var13)) {
         Direction var3 = Direction.UP;
         MioType0042 var14 = this.m$$DAsWvbVj3OrrFwd4wT2A7rftOI6AGH3rQiY9z4FG9Xrj8dFcXophgVTJv3BCNJObyqHa3LyxjX82Qf34qYFZjHGFauEjKqnTV;
         Boolean var15 = (Boolean)var14.getValue();
         if (var15) {
            BlockPos var16 = var1;
            List var4 = MioType1431.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var16);
            List var17 = var4;
            if (var17.isEmpty()) {
               return;
            }

            List var18 = var4;
            var3 = (Direction)var18.getFirst();
         }

         MioType0042 var19 = this.m$$UnbxdnErYr7j9F9Vj2BTa4wikUZzEkTFb2tLnBKVCROINgMLGEETqzfcHDMmDbox5djjVvoaaMlkl08qNA39Zs5CbRPEogHYC;
         Boolean var20 = (Boolean)var19.getValue();
         if (var20) {
            MioType0626 var10000 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            BlockPos var21 = var1;
            Vec3d var10001 = var21.toCenterPos();
            Direction var23 = var3;
            Vec3d var22 = var10001;
            float[] var105 = MioType0626.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22, var23);
            int var26 = (4 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 0;
            float[] var25 = var105;
            MioType0626 var24 = var10000;
            var24.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25, var26);
         }

         this.m$$DbSqniOHL4l1A5ryKYeQQhI6L5w6OI1OQ4yR6WipE4R64G9m4Oo5p38CVvhK4diOmYQmpaXHy85QhC73qCoZ2Ahpf97GLVPQi++;
         SpeedMineModule var27 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         if (!var27.isToggled()) {
            ClientPlayerEntity var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var29 = ((PlayerEntity)var28).getInventory();
            int var96 = var29.getSelectedSlot();
            short var99 = 27954;
            int var5 = -1;
            long var30 = -4616189618054758400L;
            double var6 = -1.0;
            BlockPos var33 = var1;
            ClientWorld var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var8 = ((World)var32).getBlockState(var33);

            for (int var9 = 0;
               var9 < (((-1032427216 + (protectionSeed ^ var2) ^ 15) >>> 10 | (-1032427216 + (protectionSeed ^ var2) ^ 15) << 22) - (var2 << 13) ^ 60551695);
               var9++
            ) {
               ClientPlayerEntity var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               PlayerInventory var100 = ((PlayerEntity)var34).getInventory();
               int var36 = var9;
               PlayerInventory var35 = var100;
               ItemStack var10 = var35.getStack(var36);
               ClientPlayerEntity var37 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               boolean var40 = ((Entity)var37).isOnGround();
               BlockState var39 = var8;
               ItemStack var38 = var10;
               double var11 = MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var38, var39, var40
               );
               ItemSaverModule var41 = (ItemSaverModule)NativeBridge.module(ItemSaverModule.class);
               if (var41.isToggled()) {
                  int var43 = ((-2012749470 + (protectionSeed ^ var2) ^ 22) >>> 10 | (-2012749470 + (protectionSeed ^ var2) ^ 22) << 22) - (var2 << 13)
                     ^ 473060;
                  ItemStack var42 = var10;
                  if (!ItemSaverModule.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var42, var43)) {
                     continue;
                  }
               }

               if (var11 > var6 || var11 == var6 && var96 == var9) {
                  var6 = var11;
                  var5 = var9;
               }
            }

            this.m$$k7Fh34rSPwe8Q1clMESPWbTaKhawEwoT0UbuNnga3L4wbhuCYd7mUlkV0viNM3npiTO189RYAnfbm9Gc8RKdvXkNhG9RFVsZd = var1;
            int var45 = (int)(-1024449702L ^ var2 >>> 8);
            MioType0557 var44 = this.m$$WbEjVhbrrcIHLCAJZZxvrHkLfDY8YuMBParqHb8mgREr3sC55btFq9xgxJgY7hv3S5fhkf14Ylhr0w05ANFjDclMCC91zyz5T;
            var44.reset(var45);
            ClientPlayerEntity var46 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            boolean var97 = !((PlayerEntity)var46).isCreative();
            MioType0042 var47 = this.m$$Z6EUUj4FDx4m0qiqPs5DlSTiNmA268dyvCCkBGBDrfQeq8OcnddWNZCo5WjQI1JvlzM7O91I6rEzjPCETMGekm6NrC15WMt9K;
            Boolean var48 = (Boolean)var47.getValue();
            if (var48) {
               AntiCheatModule var101 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
               int var50 = (-1452322649 ^ var2 >>> 4) - -968827128 ^ protectionSeed & var2;
               AntiCheatModule var49 = var101;
               if (var49.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var50) && var97) {
                  int var52 = (-1456070923 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 0;
                  int var51 = var5;
                  MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var51, var52);
               }

               Direction var55 = var3;
               BlockPos var54 = this.m$$k7Fh34rSPwe8Q1clMESPWbTaKhawEwoT0UbuNnga3L4wbhuCYd7mUlkV0viNM3npiTO189RYAnfbm9Gc8RKdvXkNhG9RFVsZd;
               Action var53 = Action.START_DESTROY_BLOCK;
               MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var53, var54, var55);
               long var56 = 4607182418800017408L;
               if (var6 < 1.0) {
                  Direction var60 = var3;
                  BlockPos var59 = this.m$$k7Fh34rSPwe8Q1clMESPWbTaKhawEwoT0UbuNnga3L4wbhuCYd7mUlkV0viNM3npiTO189RYAnfbm9Gc8RKdvXkNhG9RFVsZd;
                  Action var58 = Action.STOP_DESTROY_BLOCK;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var58, var59, var60);
               }

               MioEnum0366 var63 = MioEnum0366.INTERACT;
               Hand var62 = Hand.MAIN_HAND;
               MioType0038 var61 = MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
               var61.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var62, var63);
               List var102 = this.m$$gGnMoVtt2nS5azoEZShVRy6uF1f9V4xkTa0OvkncyW9WxdGxT5BswViGSmd6WYbWHeIX9SOQJGdpyiTskRBMvTz7QR9uIhWzE;
               NukerModule.MioType0900 var65 = new NukerModule.MioType0900(
                  this.m$$k7Fh34rSPwe8Q1clMESPWbTaKhawEwoT0UbuNnga3L4wbhuCYd7mUlkV0viNM3npiTO189RYAnfbm9Gc8RKdvXkNhG9RFVsZd, System.currentTimeMillis() + 1000L
               );
               List var64 = var102;
               var64.add(var65);
            } else {
               if (var97) {
                  int var67 = ((-1220861769 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-1220861769 - (protectionSeed ^ var2) ^ var2 + 31) << 19)
                     ^ 242206798;
                  int var66 = var5;
                  MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var66, var67);
               }

               label69: {
                  ClientPlayerEntity var68 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  PlayerInventory var103 = ((PlayerEntity)var68).getInventory();
                  int var70 = var5;
                  PlayerInventory var69 = var103;
                  ItemStack var98 = var69.getStack(var70);
                  BlockPos var72 = var1;
                  ClientWorld var71 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  BlockState var10002 = ((World)var71).getBlockState(var72);
                  ClientPlayerEntity var73 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  boolean var76 = ((Entity)var73).isOnGround();
                  BlockState var75 = var10002;
                  ItemStack var74 = var98;
                  double var106 = MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var74, var75, var76
                  );
                  long var77 = 4607182418800017408L;
                  this.m$$E2m0BAv46DU5hfyrPxyMvy4ucAmu6urFsqkYcnh5bYVKAwrqatYIbjYZSJP0NdMUX0KHHJtm8spb80ss3gtHG8qnTLv6242By = var106 >= 1.0;
                  if (this.m$$E2m0BAv46DU5hfyrPxyMvy4ucAmu6urFsqkYcnh5bYVKAwrqatYIbjYZSJP0NdMUX0KHHJtm8spb80ss3gtHG8qnTLv6242By) {
                     int var79 = (-1555323581 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 0;
                     if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var79)) {
                        int var80 = ((-1307264385 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-1307264385 - (protectionSeed ^ var2) ^ var2 + 31) << 19)
                           ^ 242206798;
                        if (MioType0626.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var80)) {
                           Direction var83 = var3;
                           BlockPos var82 = var1;
                           Action var81 = Action.START_DESTROY_BLOCK;
                           MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var81, var82, var83);
                           List var104 = this.m$$gGnMoVtt2nS5azoEZShVRy6uF1f9V4xkTa0OvkncyW9WxdGxT5BswViGSmd6WYbWHeIX9SOQJGdpyiTskRBMvTz7QR9uIhWzE;
                           NukerModule.MioType0900 var85 = new NukerModule.MioType0900(
                              this.m$$k7Fh34rSPwe8Q1clMESPWbTaKhawEwoT0UbuNnga3L4wbhuCYd7mUlkV0viNM3npiTO189RYAnfbm9Gc8RKdvXkNhG9RFVsZd,
                              System.currentTimeMillis() + 300L
                           );
                           List var84 = var104;
                           var84.add(var85);
                           break label69;
                        }
                     }
                  }

                  Direction var88 = var3;
                  BlockPos var87 = var1;
                  ClientPlayerInteractionManager var86 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
                  var86.updateBlockBreakingProgress(var87, var88);
               }

               Hand var90 = Hand.MAIN_HAND;
               ClientPlayerEntity var89 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               var89.swingHand(var90);
            }
         } else {
            SpeedMineModule.m$$zGtbJSYRrZipM5oZJHruGQSYG7p8UNheVxkZhfYmQOwYpI9E7ExvnaFtRHj2xWSPKbL9REqHbnOekHR4BTT5nMmlbYUnp8vh2 = true;
            Direction var93 = var3;
            BlockPos var92 = var1;
            ClientPlayerInteractionManager var91 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
            var91.attackBlock(var92, var93);
            SpeedMineModule.m$$zGtbJSYRrZipM5oZJHruGQSYG7p8UNheVxkZhfYmQOwYpI9E7ExvnaFtRHj2xWSPKbL9REqHbnOekHR4BTT5nMmlbYUnp8vh2 = false;
            this.m$$k7Fh34rSPwe8Q1clMESPWbTaKhawEwoT0UbuNnga3L4wbhuCYd7mUlkV0viNM3npiTO189RYAnfbm9Gc8RKdvXkNhG9RFVsZd = var1;
            int var95 = (-1044623080 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
            MioType0557 var94 = this.m$$WbEjVhbrrcIHLCAJZZxvrHkLfDY8YuMBParqHb8mgREr3sC55btFq9xgxJgY7hv3S5fhkf14Ylhr0w05ANFjDclMCC91zyz5T;
            var94.reset(var95);
         }
      }
   }

   public boolean m$$OvjIjnLe7Ky32G7hMA0bLZA9yblLmgrQwgUheqbffsXocEPXjosRvZhYutRnKrPzsIvMVpzA0W4AYVCw4tz70YcXIGWi4MAcP(BlockPos var1, int var2) {
      SpeedMineModule var7 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      if (var7.isToggled()) {
         SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var9 = (int)(-991448L ^ var2 >>> 8);
         SpeedMineModule var8 = var10000;
         MioType0238 var49 = var8.m$$wl7fv9MDfPu6Hklmk3dyPGnAgr7blkV0WIPFWeEmZTe5O8bPCA4NLSdoFMyuEIjYP5WoAgMUrYUGk32xDvl36QIbGWT62lgZ2(var9);
         int var12 = ((-1898661005 + var2 >>> 5 | -1898661005 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
         BlockPos var11 = var1;
         MioType0238 var10 = var49;
         if (var10.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var11, var12)) {
            return false;
         }
      }

      List var13 = this.m$$gGnMoVtt2nS5azoEZShVRy6uF1f9V4xkTa0OvkncyW9WxdGxT5BswViGSmd6WYbWHeIX9SOQJGdpyiTskRBMvTz7QR9uIhWzE;
      Stream var50 = var13.stream();
      Predicate<NukerModule.MioType0900> lambdaLocal15 = var1x -> {
         NukerModule.MioType0900 var2x = var1x;
         return var2x.a().equals(var1);
      };
      Stream var14 = var50;
      if (var14.anyMatch(lambdaLocal15)) {
         return false;
      }

      ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var18 = ((Entity)var16).getEyePos();
      BlockPos var17 = var1;
      double var19 = ((Vec3i)var17).getSquaredDistance((Position)var18);
      double var3 = Math.sqrt(var19);
      BlockPos var21 = var1;
      Float var51;
      if (MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Vec3i)var21)) {
         MioType0042 var22 = this.m$$sJyc0HTNmWYHvmci4nBBGM3wv6QJO3hqsCQQ5uhLfgV1TDlMUiInjeQvnpuXqZgeisXr3IdwPRWiMj2sYh3mirCjd5sb8fy7N;
         var51 = (Float)var22.getValue();
      } else {
         MioType0042 var23 = this.m$$3LOFcEVLJ8M8wNPxMFeRT7P7oyqprXfzX4i4K0wb5J2C5dyAOs7kmJR020fVzYNPY5vmzC2cRy24WJ6X47r4vcg8vMjO3EeMw;
         var51 = (Float)var23.getValue();
      }

      Float var24 = var51;
      double var5 = var24.floatValue();
      SpeedMineModule var25 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      if (var25.isToggled()) {
         MioType0042 var26 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$BLUEKo1EsZt2ZoR5uJXPa4sP9tqZHaqSe2VjjBuUPRAcbonP9VddbjGJJO1kCVhJqbF37H7MxJ5eMesoxvFk8EZUmlg9UAXpD;
         Float var27 = (Float)var26.getValue();
         double var30 = var27.floatValue();
         double var28 = var5;
         var5 = Math.min(var28, var30);
      }

      if (var3 > var5) {
         return false;
      }

      int var33 = (1526234813 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 0;
      BlockPos var32 = var1;
      if (MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var32, var33) instanceof ShulkerBoxBlock
         )
       {
         int var36 = ((679302462 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var2) & 0xFF);
         BlockPos var35 = var1;
         MioType0406 var34 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
         if (var34.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var35, var36)) {
            return false;
         }
      }

      MioType0042 var37 = this.m$$5iaOnIK7Egft4j8gyRkXHl4Q3i7XLo7zZQnwolVArbLGBhPK36TS9dWxnZVb7j5druydJA8zGPxVqGs1lrNEeoa4ibUiruSD4;
      Boolean var38 = (Boolean)var37.getValue();
      if (var38) {
         MioContract0829 var39 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
         if (var39.m$$AfYItpiBfiprGUmAttdm5qIAHyaMTzpkeXtqqheCkkz8dQOoOCJnlbufG80RzaIU5WaCUyiP6T6xU5T2GC1TVGUqmVeGgISap()) {
            BlockPos var41 = var1;
            MioContract0829 var40 = MioClient.m$$ldRILZm6Ztco16WsU8DZLLM68cpShKoVIMF0xaRrQnTWyQLKkjVMx4euuN64kdfv6VTz25YrrLz3fMUSK6lzQRBx8oHJiMfBJ;
            if (!var40.m$$On5texqjZTmJqDi3my5D0B5FX8ZnGVoxsSCP6VOg3iJqsAkkNcClfSzTw6sAmStNgW7bJ1V8BZmy6lGMGxqsUzg66ESbFg13N(var41)) {
               return false;
            }
         }
      }

      MioType0042 var42 = this.m$$3ZbwYXVXqU7N7XaREpxWY7l4yqWz8KbnaMHrinhvB3vEWmoc0vLK7jBhmBYYrZCWp3waJjuiO4c1HiZ6iLXJNrpyJK5dawidB;
      MioEnum1324 var52 = (MioEnum1324)var42.getValue();
      int var44 = (((1714541075 ^ var2 + 14) + 14 >>> 14 | (1714541075 ^ var2 + 14) + 14 << 18) ^ protectionSeed) - 14;
      BlockPos var43 = var1;
      Block var10002 = MioType1431.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var43, var44);
      NukerModule var48 = this;
      Block var47 = var10002;
      BlockPos var46 = var1;
      MioEnum1324 var45 = var52;
      return var45.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var46, var47, var48);
   }

   private boolean m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(BlockPos var1, int var2) {
      BlockPos var4 = var1;
      ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var10000 = ((World)var3).getBlockState(var4);
      BlockPos var7 = var1;
      ClientWorld var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var5 = var10000;
      return ((AbstractBlockState)var5).getHardness((BlockView)var6, var7) == 0.0F;
   }

   private int m$$S3HE5UTNIB76Xi52QZRRmFlcPHZ1Kb6kFus8n2yg2w7v4vuSwMVKS3BIPQTIciuWUIYsfTqIWl3QnASVDKooW9aBMSzyFXLSx(int var1) {
      SpeedMineModule var2 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      if (var2.isToggled()) {
         MioType0042 var3 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$mJw4MMIjo48eRllrUFq4OY1BuZz4acB4W5qCbqzktO8IVmu0pH5C1PnlXRRHVmCvUU0yNo7lb9c4mJIGKCztwu4oqXFyfhDRf;
         Boolean var4 = (Boolean)var3.getValue();
         return var4
            ? (
                  (((370733763 ^ protectionSeed + var1) >>> 7 | (370733763 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                     | (((370733763 ^ protectionSeed + var1) >>> 7 | (370733763 ^ protectionSeed + var1) << 25) ^ var1) << 29
               )
               ^ protectionSeed
            : 1;
      } else {
         MioType0042 var5 = this.m$$0P3JSDIkTLZNkWtjoxZyeYoBWKUNuGAiCqgE3OcVVTguICpJxZspdNquJN9YcU8vmQSrhvIA2c47jdkGdnzfyUafdh43QwCx2;
         Integer var6 = (Integer)var5.getValue();
         return var6;
      }
   }

   public Block m$$ynamFmNKyXzdazB3tqC2HDRX95zAq829HoRTi1YsdSsGEJC5KYxzi7O4VMlvHobWVdskj3tlENV10xz5EXdlLfwk1hNJSnTws(int var1) {
      return this.m$$7QIJFYfLmLWpWgWgBBhIceD0n2P7dniZunxgvkSjNQRBr8ezur6AcUB7Dto8c6Prxcw44hVbmuLj9axgIxNPe2JI9jncpdWYb;
   }

   public MioType0414 m$$GIkV5MX3pGsZUukQ8njTTlqUkgh3aG5zxMJ3sSR9sfdy8xfdB4ZJ3A6WK3QeqQz01I8fTeiLv2WRP4fcd7uEdeDaJAE45bsg6(int var1) {
      return this.m$$V9AkOZLyS2Gv2OZsQtBHo4WsJMbhFMhQu3NC1XPy7uWOrPMyJufmekYpOXY3QMEuYAi8jWsES7BsAEkB1QVd32McPAgBHC6wR;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{"\u008c\u0005}\u001e\u00db", "9vH\u0093\u00abLS\u00f6\"\u009f\u00c6\u001a\u00a4e\u00e7\u00ed>\u0006\u00e8\u0085\u001d"};
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -4115230556426875831L,
         -6142864465734224028L,
         8465392133506446936L,
         -143323398924724347L,
         5931715910330617326L,
         8720711032519355847L,
         7701083088578515553L,
         4902196358758851838L,
         -6195071099091073593L,
         5439206077071446963L,
         -3493460011726927641L,
         3784447958384776029L,
         -7027506422531710444L,
         -7835639757612665204L,
         -3446850865760649402L,
         4683396385903815352L,
         6885384313028862911L,
         5455721275513988222L,
         8246172656724002032L,
         -6293522076081724899L,
         -8694578567353744888L,
         -2261648314133330038L,
         2788361500262072264L,
         172741139729350046L,
         -5549554679832930148L,
         5229663824360100822L,
         -1308908799156539118L,
         -8589404702348337815L,
         -5437685329343796240L,
         -7626032834799035259L,
         6728089021986026075L,
         5321682907905730245L,
         -349591637667497568L,
         892750752699872110L,
         2266805995727577626L,
         -8358215007867340117L,
         -8853761256938920164L,
         7808525265289633501L,
         -1084075265771865494L,
         -7742290560067675963L,
         2320421976966247829L,
         -2566249367215010791L,
         -1240578868383159689L,
         2984996623807611244L,
         -8521229145370613886L,
         5372947865595153420L,
         8743246704372946632L,
         3916468298186899064L,
         -8518331261890936491L,
         108034328636412907L,
         3380619493878780167L,
         1108846043281858087L,
         -4035400011121083769L,
         -3724832982585256372L,
         -2042907495281387229L,
         -2658703172990988645L,
         -7204397089197244467L,
         4425223445248800744L,
         -6607526785838265770L,
         1378981651657935974L,
         -4332344888909294887L,
         7179667162837694056L,
         -8537871868659733320L,
         -8361522809409489025L,
         3294318691341985067L,
         1641108275587919922L,
         1503840860918576591L,
         -6818691759566533300L,
         2057473792560796779L,
         6689056314299670518L,
         7686383617261928779L,
         365823971031596456L,
         -2119211099172444906L,
         4626402984453842712L,
         2660169523946087332L,
         -1183658745650636697L,
         -7933827501478363665L,
         -2289303022653078950L,
         -2836587800622641316L,
         -4869327348926112446L,
         -5685556697964059773L,
         -1165718053292493615L,
         -9098401170731090606L,
         4070277644266978271L,
         -5616177034245644799L,
         701071719353696840L,
         -4276598032920762221L,
         7487119050469625110L,
         8114791218428095411L,
         6919362642522028273L,
         500757191376837025L,
         -5788498160293539872L,
         8950125655324049019L,
         3716698604622103571L,
         -1685698770752655165L,
         -7962004624509174953L,
         -4854971843862483975L
      };
      g = var2;
      Integer[] var3 = new Integer[97];
      h = var3;
      long[] var4 = new long[]{
         2171460893828693499L,
         2626271396091457502L,
         -3054421624143707985L,
         7104646894448434506L,
         -1310419915807062049L,
         -5006030972152925852L,
         5476383805374925566L,
         4500383789290673233L,
         640609363129523680L,
         1123706474238909175L,
         8531116780736878637L,
         5556568125952396602L,
         -7460730658740845922L,
         8498593753593050382L,
         -4851405324291989558L
      };
      i = var4;
      Long[] var5 = new Long[15];
      j = var5;
      Object[] var6 = new Object[]{
         ")1n+\tU'8)#\u000eNj9dbPm\n\u000e4\u001cS[\u0001>y1S\u0003vf(-,@.$\u0014\b6Uw\u0011\b\u0001(J633\b\u0013S=\u0019\f%\tw\u001e$+3:T|<p5TR\u00008r\u0017\u0001o0\u0000\u0006r!Q\u000b7$6&\b\u001e\u0007\u0018\u00038j\r\fy\u0000)q\u000blv!\u0011B);'\u000f\u0004",
         "A\u000fM\u0014V\u0001J\u0000\\[7\u000fA\u000bX\u0001",
         "wUl\\g\u0014|Z}\u0013\u0000\u0016iQ}X;",
         int.class,
         "6/q#tn8&6+suu'{jI9/\r\u000e\u0001qoj\u0003m-Gs\f\u000b((gf)!g'RJm\u001df:UU\u0002;\u0016;NN,\r\u0011\u001dGS0\u000bf\u0004Em\u001c0\u0013\u001aNcb=0|yx#\u0018<7.w\b\u000b7=X95,'\bXp9!\t,q1\b\u0006l(Mo\n;4\u0017I",
         boolean.class,
         "C\u0014|(|2]\u001cfg\u001e.Z\u0001",
         "/==~\tB15'1AB+??vHYk\f9zC^&=?z",
         "\u0002\u0003z}uD\u001c\u000b`2\u0012E\r\u0010mh4C",
         ",PZq\u0011U'_K>}V)]IqQ",
         ")\u000bq;zR'\u000263}Ij\u0003{rF\tq!)\u0004Ro\u0002\u0018\u001b4i\u000b&4\u0016\u0011dd0*\u000f7xyw\u000f2,ASs\u0006k\u0017r\b'\u001c;\u0014yi\u0013>i=c[)X35qQp\\'gKd\b_+\u001fWPv)\u0014\u0003$e\u0016(n2kU=$\u0018\u001b&I+\u000f\u001bg\\d1\"1\u0011C",
         long.class,
         "Vg\u000fuS]XnH}TF\u0015o\u0005<{b\b3c^RPi:o]\nQUUXpT\u0001N;UTmQwnCJ^^\u000ejj.@|UnE`\u000efxmCj\u000f\u0004pmY|TYsOoJTG\u00037P\u007fp\u0007XI\u0016H\u000f\u0002JQ\u0016RyB\u0003CNYhAcvL[_\u0006\fn\u0019Nb",
         "?}DL%\n!u^\u0003H\u00108lS_j\u000b:n",
         "F)8zb7X!\"5*7B+:r#,\u0002\u000e;u/6E' ",
         "\t\u001b-=g1\u0007\u0012j5`*J\u0013'tX\u00121G@aA.!\tB(C9+:n;i;65z\u0019l\u001d\u0015?j9>j)66\u001b`\u0018\t3I\u0006g\u0018>GGbO2\u0006+:>{2P/D\"l\r\u000bMJf?9\u001e4Gh?) \b5\u0012[\u0015T6H(L\u0015#70<J\u00071G[\u001d:",
         ";RDm\u001aJ;RS1\u0016E!\u0019S/\u0016P&h\u0002pD\u001b",
         "iwj0\u0005\u0001g~-8\u0002\u001a*\u007f`y\u0003*2\\v+<\u0007K \u0014:';~\u007f'\u0012\u001f8`p\u001em)VfT\u0011n=:<B\u0003<\u0007\u0003~{\f\u0004(%Jc\u000bh(%Jhs9\bY5 \u0006\bT\nHV+<\u00169B[(d\u001c_~g.9>!Hh\u0006\u000b\u0018\u0006Iuq\u0007(:=a\u0017(:",
         "}F\\Wa]}FK\u000bmRg\rK\u0015mG`|\u001fM:",
         double.class,
         "ad^Uu\u001eom\u0019]r\u0005\"lT\u001cV)AF\"|H<mH\u0014o(\u0006zU\u0005bF\u00028P\u0015o$ Xf:OW\u0004nq\u0007\tD\u0007or\u0007a.2d36~j0jy7yo\u0017MvF\u000e^3UH\u0004J/IxK)Q}8GT%|^>HX1VI\u001bFe\u0007m*2H3BHR",
         void.class,
         "z\u0005:\u0003\t\u0001t\f}\u000b\u000e\u001a9\r0J\t\u000f&-{_S\fG\n\"\u001c\u0012\u0014F\u0014_\u0004R]Y\u000ba\u001cR4E%c8\u0007<n\u0001z4X\u0002`#N\u001c\b\u0002n6z#3\t%#\\\u001e28\\\t@Y4\u000ft)`VQ&\u007fQm\u001a\u0019\f@6r(5;@\u0018\u007f\u0005/\u0017m\u000eZ\u001d\u000e9nPQ\u0003\u000b",
         ")\"\\4\u0014f'+\u001b<\u0013}j*V};;\u001d~\u001d;\u0010m\u00175;\r8N0\u000b\u0015\f\rFw$\u0005.\u0004>\u00171\u0017\u0003O;\u0013$\u001e\u0012OHu\bC\u001e\u001ex44F\u001e)\u007fsw;j\u0005av\"\u0013(Oc/\u001e!oJD.(7\r\fh}\t;428\u0011\fA\u0014\u001bg\u0001s\u0001m\u000bB>\u0000<,\u0007",
         "B./QO\u0002B.8\rC\rXe8\u0013C\u0018_\u0014mL\u001a",
         "A\u00187[\u0014\u0012A\u0018 \u0007\u0018\u001d[S \u0019\u0018\b\\\"qCAK",
         ")#\u0003#K7)#\u0014\u007fG83h\u0014aG-4\u0019F4\u0014l",
         float.class,
         "l\u0001O\u0011^fg\u000e^^#su\u0014\\\u001d",
         "%)^@vK+ \u0019HqPf!T\ttO\u000f\u007fAXUKz#B^VH,\u0005\u001eAqB\u0005#=xWpp ;e'b?-!fsgp<8\u001bTH2\u0005:n]O\u0005\n\u0003\u0014KU=?>KYM.z\u0019GH~~:\u001d[hJ0%1@nJ\u0012=\u001eeLj*x\u0001Tls\u001a$\u0011~X",
         "R\u00178b\u0002T\\\u001e\u007fj\u0005O\u0011\u001f2+\u000fVf\u0010pC\u0007P}\u0016G<\u001dKR\blU\u0019Xw\u001dT`\u001b}]'Y:\rw]*OK\u0005_~\"$k3aM\u001b$N\u001fLn\u001cf7'C\r\u0004\\{/U\u0006\u0013\u007fu\u001akY\u0002Qd\u000fB\r\ngl%\u0002\u0006Kpl\u001f\u000el?.;SvP+`a\u0013",
         "\u0015.i{lT\u0015.~'`[\u000fe~9`N\b\u0014,b8\u0004",
         "T\"vP\u0004,Z+1X\u00037\u0017*|\u0019 vC\u0001\u0010j]\u0011n\b/[)\u000fWraT\"\u0004vs\u001ad\u0015\u0016zp6Y\"pAr(Z\t$\u0000*\u001cu \u0007Q$\u001aL=qq)+L\u0017%\\\u0012lUZ\t{0\u000f[\u0005\u0019\n&\u0017\u000f9\u0000\f$9~(.t2\u001c~#zS)\u0010Q\u001b\nh\u000f\u000eV(",
         "ao=n[<ofzf\\'\"g7'h\u000bDYFp@f@Fa5h?]X}4g\u0017VKe0D;VsRp\u0002\u0014F>Wzu0j}TzV\u0003yF+Yc\tVD+E\u0001\u00054CC0\u0001\u0011v|*hq\u000bK^B`\u0000\t~DKjQ#uPTgV$AzrrX#BL\u007fnk",
         "jW@\u000bH\"jWWWD-p\u001cWID8wm\u0006\u001d\u0011} QXDV8[\u0000\f\u0011\u0012",
         "#jP{Om#jG'Cb9!G9Cw>P\u0016f\u00174",
         "\u0005?,Qtw\u0005?;\rxx\u001ft;\u0013xm\u0018\u0005iI//",
         "N%T9CG@,\u00131D\\\r-^pCb\u0010+\u001f\u001d`xe\r)#{q\u0010.2:NMv.\u001c?Xj\u0013,\u0003\u001a\u001bPH\u00119.l\u001a\u0010#>;X\u001ft\u0016\u001b.HMG8/0z\u001aEp0\u0017dnYv8=_~F\u0012<\u001eP\u001af\r+\u0001\u001b\u0018n%)'\u0019ir6\b<~\u001fKp\b!r",
         "\tB=1f\u0016\u0007Kz9a\rJJ7x?7#ht4\u007f).h@\tH2*RD5H)*njmC\u0018+Tc+N-%wt\u0017I?\u0001Mk(e\n+KT\u0019c!\u000b\u0016i2;\u0003\u0000ED;c;1\u0015D7G/\u0006}X\u0005u\n2CZ\u0015c\u001c*`J\u0015d<W`!lDLTfx\u001a=",
         "[#\u0013~#,[#\u0004\"/#Ah\u0004</6F\u0019Vbx}",
         "/Rs:r}![42uflZys_!\u000f@\n`vh\u001a]-n-C{\u0007\u000f\u0007rq\u0003\u0002\u0014`Ze,\u00001aOU;y1\u001eqer^j\u0007r|\u0011f0f-!wxle.WrN<\u0016WU,v8\u0011U@\u0012^j>N^/D\u001a\u0016O%uC\f0PKqC\u0018\u0011l| O\u00048*",
         "mZ\u0012\u001bH\u001cmZ\u0005GD\u0013w\u0011\u0005YD\u0006p`P\u0006\u0013",
         "]\b\u0001\u001bBA]\b\u0016GNNGC\u0016YN[@2G\u0001\u001c",
         "J8",
         "\u001c\fk\u001e0$\u0012\u0005,\u00167?_\u0004aW6<\t\u001e}Ck\u0011\u001a!6\u001d\u001c;\t\u00053\u000bm9\u0005Q&0\u0017\u0004\u000b(\u0000:-\u000e\u0012\u0005#\n )3\u000b\u001dD0z\u0012\u0006*\u0019:%\u0000Y(6\u001bzC\u0004\u0004\u001f\u001d%@\u0002\u0003G\u0012*!\u00070\u0000+<>!\u000712\u0001\u0010<u\u0007k\u0003@P7\u0016#\u001c\t\u0013.?*",
         "v^",
         "4gbn\u0004\u001a?hs!n\u0019+dxj",
         "\u001f\u0007\u0004D7_\u0011\u000eCL0D\\\u000f\u000e\r\b|'[i\u0018\u0011@7\u0015kQ\u0013W=&GB9U )S`<s\u0003#C@n\u0004?*\u001fb0v\u001f/`\u007f7v([n\u001b\u001f\\\u00107\u0013G+\\F3m[<c\u001dQc\u001foW\b(n\u0011oG6\u0014\u001ck\u000b{B*aQ\u001c{5+\u0019E\u001ai'[rdj\u0014\u001fF\u000e}\u0016i\u00118\u001fG\n^\u001b\nAH6Y\u0007$sx3t\u00006L\u001d;E@&ix*t\u001c\u0012KY)q1\u0005gXmY\u0006\u0017p\u0019+\u0001\u0005\u0001p\u0010\t]?!scnc\u0006U_@\tR\u0017-yP\u000fh#0Gg=[(\u0011gF\u000fD!\u0004\\Zi\u0007< Cd",
         ".5+\nqS%::E\u0019S+5)",
         "\u0019\u007fn\u0012C8\u0017v)\u001aD#Zwd[B\u0015-/\u00183L/\f{\u0016\u001cb9\ry*Nl\u0002\u001dY'\rA\u0001'*\u0015G]a.|\u001a4Nb\u000el%\u0013C\u0003\u0010t1\bH\u001b\u0000C#\u0005Ic:r\u0007K\u001c\u00113Uy7[.!~\u000e4S?\u000e~\u0007\u000fF\u0001DMx\u0010N$%I\t*hf$_v\u001cC",
         "A\u0002\"`9\u001aA\u00025<5\u0015[I5\"5\u0000\\8b{lD",
         "ra\"Fd\u001a|heNc\u00011i(\u000fE:z=]xi\u0003Yh~hTEghv^4#jhnA5$FCYJd\u001an<O\u001bg\u0001Ygaz?$PTKdF\u001c~M?y99uu|\u0018HE}TB\u001fG\u0019Pf<S[=Vhe\u0012OLjTD\u001bg#QJb@H?mpn\u001by",
         "NO\u000f|\rF@FHt\n]\rG\u00055!C\u0012k`a\u0013a\u0012n`s\u0000aHHJg\u000bcufG\"Q\u001cP{`W5kW^\u0018x\u000e~aoP\u007f Nzs@{Ppp@Y~0JIMO 5GhS\u0016G\tXk\u0019W\"\u001d~{C{r\u0003Glhvt]GmnRT=d{hBc2",
         ",0jq9\r\"9-y>\u0016o8`8a/\u0017'wy\u001a8&\r0Q\u0006\b m\u0010^\u0000T\"=\u0006E\"\u001a\u0002b\u0005%\u0015\u0018\u00041\u0012o=\u000e4\u0000\u0011Y6\u0004sa\u0001,>\u0013-d'o<U0a\u0010Pe 3\u0018st\"5\bd e\u0017\u0016\r\u0010\u0014n)%\u0016\u00196N=\u0006w1)Y?\n\u0005m<+9",
         "\u000fVO$<y\u000fVXx0v\u0015\u001dXf0c\u0012l\t8e(",
         "oJ?P\f\u0013aCxX\u000b\b,B5\u0019V/2MCm\u00178[W]~0\u0004p_c\u00043/JX@y5,D\u007f}o$/T\u001f`\u0005\u0003\u001eM\u0017\u007fzQ:[GgL]>L\u001egH \u001azCPZ/;FfR\nS;7dyz)Hj\u001e'w\u000b8OU_P\u0014)@IZz\\\u0005C~Uh/",
         "7x{\u00120\u0013)pa]m\u0012/|l\u001e05)kh\u0012s",
         "hL\u0014z\u000eFfESr\t]+D\u001e3\"]Hf\\S$~Fyhd/jf}`#)YRL\u0003\\$ka\u001a^o3FSZP^!\\@qKb\u001dDWDHA.xc\u001aPaW\u0011DxkY+jA{mP\u001e\u001fS\u0018RN*}kZ\tp\u0014BH_j \r\u0010I\u001a\u0003|\u0005xAE[q\u0013",
         "6\u0002myHw=\r|6+z(\u000b",
         "\u001a!\u001d*1\u0003\u0014(Z\"6\u0018Y)\u0017c\fX$\n\u0003!`\u001a3\u0015T>\u001bTDqZw6#\u001e/U765/<j\u0016\b\u000eC4\u007fq\u000f\u0006\u001f(g#\t5\u0011\u0005t-\u0019\u0014O\"r&2_>\u0013C\t\u0015\u0005$3\u0004p`[< b(?\u0001\u0005\tY$6;!6f)1+\"\u0014x#a\u001c2qC\u00151",
         "4\u0001\u00156O\u0018:\bR>H\u0003w\t\u001f\u007fJ<\u001d\u0013v+d\u0010\u0013&Z-CF?6\u000e,h\u001a\u000ePwo\u0015\u0005\u0012=A\u0003PE:!A\u0018K\u001f\u0012>mnO9\u0013-K\u0011b&!\u0006h#g\u0016\f\u0016n-t%\u001c2r\bq\u0006\u0001\ru*j0;\u0002ljs#\n!l\u0016l\u0013o0o2U/:Wa\u001dw",
         "E+7\u0006Y2K\"p\u000e^)\u0006#=O\u0007.q)U1S\fK VRY>\u001b\u0007z1i\u0012G rYb<e:TX{kz\u0007)#x\rn\u0007^\u0000j.\u0019\u000bM#c5m\u0017Z\bu\u000bbyh\u0018\t\u0015A6[\u001bt0^ C'{$Zwt%g\u001bo*x(zh~,QSi/F(ORz",
         "%#R+NF%#EwBI?hEiB\\8\u0019\u00146\u001b\u001d",
         "J#OI1PJ#X\u0015=_PhX\u000b=JW\u0019\tTk\r",
         "=MWL.8=M@\u0010\"7'\u0006@\u000e\"\" w\u0010Rw",
         "L\b\u0011i5.B\u0001Va25\u000f\u0000\u001b \u0019\u0002V(Zh\u0017wn\u0000z70\u0006N\tnb\u0012y\u0017*[o%\u0010SZHpi/C\u001eWR\u0015\u0004o\u000bYC\u001e\u000ecZJn\u001e\u000ey)Xn=\u0012R\fkC\u001d\u0016d\u001aV<\u0011\bp\u000fTE\u0016v\u0013\nWRj\u0018U=uh;'\u00158\bI\u0010$uTzI\u001d",
         "b\u0004Z%\u0014^*\u001b[oyQ=\u001an7\u001dM6f\ne\u001dO<\u0005\u000b<\u0007Q[",
         "\fNnkA3R\u001bghIA\\\u0013/\u0011E=^\u0015^i\u001c~T\u0010>2P8Pue0B~ZI9;\u0013(5",
         "\u0012qW\u007fVr\u001ad[%1t\rs]qWc,hBqt~\u0014mFg1 \u0001c\u001b&P$\u001d8\u0017\u001c",
         "}\u0016[\u001fp=9Q^\u001f\u0017?.^Edk0|\u0011Z\u000b~4..",
         "55\u001dnua&6\u001daK9z%\n_\u0005\u0000:e,>$\u0003\u001fi,4{\u001e\u0013P8Y\t\u00151l\u0005}/-9@UL4\u0004ny;Z,\u001f1SYtr&,7/o\u0011#\u0015b\u001ex-f2V\u001b{r>\u0004X]dr-\u001cq.N\tg6r*~\u000b\u0017\u000bq(Y\u0014\u001ff2=> !lD,\u0005!`,kX`672xe>/2ifYb$c?\t",
         "U\u0016\u000e\r/=\u0016\u0007\u0007DEo\u0005\u0002eH,9V\r\n](kiU\u0001ZziU\t\n\u000b,\u0006",
         "s;0(1\t{:|*\r\u0011e+\bpq\u000b_0\fuj\u0019\u007fWx*i\u000fd4yss\u0011\u00035xckLx;yrkp",
         "Ph\u0003i)\nS;\u0000uin\f|TEB\u001e9\t:>i!+:\u00045i6\u000439RT4\f;\u00066S+09$np)\u0013m53W)-\u001e%ih-\u00070F3O?,:\u001b1cV\u000b31btS-\u001a\u0001HW\u0014\u0002 \"fT\u000e\u001b\u0013B0u\u001e\u0004<\u0015o[\nR El}\u0005\u00029Iv\u0012U\r>G`.\t\u0006o\u0011\u000f",
         "WV2]eiL\u001eg\u0019\f6\u0011Bs_a\u0002VTs$t\u000b\f<R\u0000p<\u000420#6\u0016A\u000bf>`\u001d]\u0005M?e>S\u000fs\u000b=>y>[*B\t_3i.u!m\"j?ccV\u00007\u0019em\u0003^d f+a)0\u0011i\bX>62q\u0014p5K=J/@+q-J\f|%P`foG\f6\u0005q8Y\u001f\u000bZ77B\th[n-\\n0\u0004blRRl\u000f3:=",
         "\u000eY\u001d`&&N\u0013Tf$\u001de,^R\u001b|\\\u0007E>\u0010 \u000e\u0016f\\\u000e\"n1Ag1x\u000fUfd8l\u000f1f9*Tl\u0019xSwbn!kj!`S*\u0018ivSZ&AL0QM1I^\u0016EL7v2\u0000YR(\u0019a0oYTed\u0017Mq\u0006\u001fR\u0011]\\\"ass]G\bjCJ\"F\u0002\u001a9+&ZY\u0016\u0003p&S\u0017A`q\u007fI\t&",
         "Q!x[u|]!sUHd\u0018c\u0012quSd+8lt_R\u001f+ex{\u0005*\u0018]t\\]\u001d%Q\u0004[n?%M\u0004gv\u0015\rH&z\u000b\"%q1oP\u001ewO.Z\n\u001f)i\u0012{[s\u0017H\u001aOZ/\u0004\n\u0010<Xq\u0003Uu_d\u00050X(Jr\"0x2Eo(\ny!1^\u001f(7r:P0/TscJ.H\f,o\u000b tP'>]O",
         "i\u001d04i`e^g8\u000e{h\\i4bI>\u001b4l7\u001eyCg2wy<\u001d3k\u000e",
         ";h2~!B(k2q\u001f\u001atx\u0016UN\u0014\ni,Iy\u001e87#u~\u0002\u0016\u0005\u0013pS\u0005\u0004:vxbE\u0014\u001f\u0013iS\u0019 =2jV47\u00113.~\u0003%\u0006rh&\u00003\u0006{Jz:\u0013\u0005\b-D\u0003g)+Ju\u0012\u001f\u000f;LO&\u00021\f~|-#\u0011-Lc$6*1* 9\u00125\u000f\u0015&@6.pmm\u0010;mz\u0015$\u001b6k%)x\u0010g=J",
         "Ie\u0016E9@\u001ct\fSZ\u0002Iq\u0005@ZB\u001fn\u0017[9CFt\t<7\u0001\u001c1\u0005A=\u001e_sh",
         "&\u00068 /< \u00002\u007f^:lH\u000e]\u000f4\u0012Y4A8> \u0007;}?\"\u000e5\u000bx\u0012%\u001c\nnp#e\f/\u000ba\u001298\r*b\u0017\u0014/!+&?#=6j`g +6cB;\u001a\u000b5\u0010%\u0005#\u007f\u00193B42\u0007?#D\u000e\u0006\u001a\u0001\u0014v=\r;!5D\"\u0004.\u001a)\"a\u0019\n\u0005\u0017\u001d9d*[1{71?]Rwb%\"Y7`5;1d5g21$T8 7/@\t+%e2=\u00034f'_",
         "r?\u0004Qe1$(V\u0010\u000230vf/S=Ng\\3d7|9S\u000fc+R\u000bc\nN,@4\u0006\u0002\u007flP\u0011c\u0013N0d3B\u0010K\u001ds\u001fCTc*a\b\u0002\u0012;)w\b\u000b0g\u0013W\u000bxWY*#'[0h;[\u0001K6R\u000fF?|\u0004a\u0004g\u001f]6~\rr$AP=\u0010V;\u007fohn%gSUs&p#:Sz=%0\u0001\u0010k4lZ",
         "gHyyA_p\u001fgj|_`\bc|\u0010m4L9%@:7Ogd\u001bY6\u0016}z|",
         "=\u001c\u0010\b\u000f\u0000~\r\u0019AeZ}\t\u0001X\u0019\\{dE\t\u0007@f\u0000\u0001N\u0002@\u0001",
         ",*\n#\u0004xy;\u00105g%mi\u001d\u001a\u001c{\u001c\u0018\u0015\u0014.2\n:\t8W\u0005 :(\n\u001d\u000b>\u001b\b>\u0003'p\b6\u0003\u001d\u0005&{Ee&%\u001c\"\u0016\u001d\\\u001b\u0019\u0018\t>X\u0011%8\u0014((8|u0`\u0018\t=>\u000e\u001a,\u000f}\u001e\f%)8//\u00118)\u0002\u0005\u00068\u0006\u0005\u000ep9,j\u00042\u0010\u001fDZX1+yN;\\-put`\\$>\"\u0017a\u0005> EO>\t\u007f.y\u00135X)A",
         "@\u000b=fE\u0000GB%*?\u0004\u0015\u001es;f\u0010xW$\u0004\u0001XB]\f%[/\u0002o%\u001ds]]B;jS\u0006f\b&\u001dP\u001f\u0000_\u001c8N\u000feC>9m\u000fzu}\u0001r\u0002XH\u001d9\u0003\u001bPs(7S_e@{\t^\u001dGu94b?GX$dp9\t_\u001a\u0006E0fP\u001e#d\u0000w\u0002![\u0005Z]M%8\u0004\u0003GSBa\u0004\u0005FU!`]\u001fX2/\"\u0007ZTO%=D\u00189",
         "6fdpAefciLLz+Ac(^zWccs\u001ct8vg!#",
         "hb\u0017\u0000 (zrB\u000e\u001c(=,\t\u0003{1]X6\u0000^\u0015k]5,&pHZ\f\u001bB<Hl\f3C\"{l/0bq}J\u0012;V\u001dj`H#d&~N\u001c\u0016`3S`\u0016\u000b!7W|NIawmXI-d\u0000i{I=X6{|\u0016\u001fr\u0007Ui.HY\u001c,?\u001e\tq#`M!rfts8K\u0018y\"`;s\t$|`yM\u0011sqn\u0000\u001e\u000b$v|}\u0014\u0014g4\u0011",
         "8\u001d)yO+{\f 0%kc\u001f>@\u0014yzU%zEk\u007f\u001aB-\\(?\b?'Ck}e",
         "qi\\\"OQ#&Wy*K34F_sSncRcD_t\"k!Eh!&\u0003$@k!D|@`EezTFZdgGXj\u001bgzvsDmmOW\u0000c\u0014NeYS}rv/yF&g\u0013ufBV\u001ak` uPU`MC\u0004Bt\u0013zF]VLKgw\u0006QEKbE\u0002\u001b\u0010\u0015{g^x\u0011Lay9'RE&r\u0002dCLo\u0018",
         "'h<E]{0?\"V`{ (&@\fItey\u0018X\u001etd~A\u000bq?$ [\u000b\u001e!3#L\u001f%6h8E`",
         "/5\u001aa{C'tOl/%s'YWs\u001exM43L\u001bwRLMWi*v3M[G.:\u00170*C+Y\u00195ywsR+{\u007f|k1IG~BQgNspKYM?vxLRf\u0005SB`LSI2`Xrb2mLCgi\u0005pMAig2GJEIt,G#OX0\u00052\u0012O*q\u00177wX}o\u0004\n(\u001ert\u0012i)Ghju1vK)dIm}\u001a\u007f\u000b",
         "i\u0016mz\u0006\u0012a\u0017!x:\u0005}\u001dv?d\u0002}\u0007rCXQk\u001c#8VPz\u001c\u001f",
         "\u001b\\O%\u0016\u0014\f\u000bQ6+\u0014\u001c\u001cU G&M^\bz\u001bq\r\u0003[&R\u0016H]\u000f\u007f+",
         "\u0004yb\u0007E \u0005s>_<#\u0011e<\u0000P\u0011A%gW<|G}#\u0000_}\u001eg=gX:\rs7\\\u0000#Bb\\",
         "'\u0007]5=y&\u000bF.\r}1\u0002\\:JmX\nF2f|c\u001d\u001d)o\u0003'\u0007]5=y&\u000bF.\r",
         "o=;\u001bCv'ro\u001d\u0002\u000b3/,#sZ=Q=\u0019om7cc\u0016Sj+MQ&VG,_nC^vlOK&OG0{i\u0007LB\u001dlE\u0006\bj*~RGN2)hRNln\u0013HQ=\u000bP*<}\u001ela;D[\u000ej[\u000fYe9Xh\u0004xE\u0018jw\rm~\u0004\f4\u0010Ia:3ajybBVv=gq\u007f\n26\u007fg\u001d]h*a}\u007fY3o>iEB{:z\u0000DWeil<\u0018\\4?\u0003",
         "\u0019J B#w\u001a\u0019#^c\u0013E^wa\"/Z,'mA,rI\u0010]vkF(\u0000\u001c@Lc,\u0016\u001eFT|?b~]v^\u001f&h@tj\u000e\tkqca\"a\u0019H(f80Ovy|M\u0007FV)zL\"b)Un(&XFIz\u000f5hYn\u001a\u0014kahr\u001d\f*`$c~ %c\u0018~YJ`IetF\t\"$",
         "pT\u0003@(Q4\u0013\u0006@OU'\u0017'V?INW\u0005UpZr\u000b\u000e\u0004&5",
         "\u0004\".\t1\u0005Dhg\u000f3>[hp7 a{n)2\u0017bdP|\r\u0010PaBh\u0004$bqOI\u000b\u0001LdzR0\u0005}e*Z\u000flR^^\u007f\u0013\u0003\\],rQ\u001cab+RU\u0017c^w-\u0001\u001bPmHyV\u0005\u0003FYk\u0014/\u0007\u0001]~.\u0010Zrih5/RWRN$\u0010DGhq\u0018]BT,*\t2WP~\u0015\u0007$\u0006\u0006~h\r;ED\u0013",
         "_\u0017%~djS\u0017.pYr\u0016UIR\b|hDsN?vZ\u001a|r8jt(Lw\u0015mf\u0017)\u007f$-v2Ln\u0015qB\u0010mm\u0010\\U<l)8kG+-o`hQ+$M<Rq(W*\u0002k\u0005\u0004tM3z}\"dK\tN`\u001cSy:EA<rK%LT\u0007n-fQp\u0018P\u0012'~F\tdc |G\u000b\u0015(bsE\u001ev);i[yxka,W\u0004rt\"n:",
         "9\u001f/Q{38\u0015s\t\u00020,\u0003qVn\u0002\u007f@,\n8U{DuNe6z\u001doP\u0002",
         "c_zZ}\u0003<\u0013?\u001eF\u0000q\u0002:xw:0LfC\u0000%\u0012m;b\u0002\u00193\u00169y\"%ajD\u001f\f[\"GzSw+\u001er8r\u001e[1\\Z\u001c\u001c+gWQa\u0000$\u0013_IC\rU#`\u007fd&)\u001a_yB\u001c\b-v9{'Z9tLc)\u001b/rsG\u0003Z$KI]\u001f?3nA\"|^9QdA}\u0007#O\u0003Hz\u001f?\u0013f_-\u0001,.",
         "\u0000i\u000e\u0016\u00130\f*Y\u001at+\u0001(W\u0016\u0018\u0019Rd\u0007NDNW0YN\u001br\u000b;\b\u0018t",
         "\u001c=H\u0007\nKCq\rC1H\u000e`m?`FpqW#WLB/X\u001fPPl\u001dh\u001a}W~\"\r\u0012L\u0017n\u0007h\u0003}KZ%I\u0000xfM\tHDPQ_\u001e\t\u0002\bRI\u001e\u0000 Thi\u001dsGjQ\u001d1P [@e\u0017@&atx)w\u0014R\u007fY\tV&MvL2J@\u000ekh-t\u007f\u000f\\[4\n\u0019P\u0010\u001ep1DUC\u001d#\r\u0018^\u0012KL",
         "\f\u0006\rhbm\u0000EZd\u0005v\rGThiD^\u0002\f3\u0005iYY\f7ov\u000fJ\u000f\u000fhjX\u0000Yrbu\u001bB4",
         "P=`\u0010~kQ1{\u000bNuH:s8/mT\u0000{>)lE8qrq`E`&\u0013u|\u001el\u001c\u001e)tD#'\troM\\",
         "\u000fZ\u0014\\P}\u0014\u0012A\u00189\"INvZy\nX?q'x\rZ\\}\u0000\u0004}<0w;\\\t\u0001\tu!k~&\b\u0013\u0002w:\u001eRK[H(_\u001d\u0012\u001f\u00059\u00189R$g\u0004>Yg a\u001e9#F\u0000D\u00188#|\u001aW\u001b\u001c#r\u0005\u0002\u001e\u0003+v?u\u0004\u0002\u0005rPP\r 9_\u0010w\u0017!9]a\u0003|\u0001\u001dJ\u0002\u0002%\u001b\u0003-[\u0002#\u001a\u0005NZ[9\u0004b",
         "\u001ftsgpu\u0004<&#\u0019*Y`\r${\u000e\u0017*\u000e7&\f\u0004wp\u0015&/0\u0005r0]\u001d<};0}\u000b\u0010#0\u0003f (,'#s!\u001b7\u001a=r\u0002-\u001c(=b\u0015\u000b\u001e*\u000bd3/*\t A=\u000e\r4\u001fG7\u0007\u0005r\u0005%\u0006$\u0012\u0001%%3\u0007sr\u000br\u001f4\u0003\u0015;%\n<'\u0012Zss\u000f.w?d$\u0011=J`\"+\n+)a{1\u0014Lq>wp\u001ap-5&&u",
         "I&\u0016G\u0000\u0014\u0014#\u001c\n\u0014e\u00150Y\u000fX*/F:<\t;\u0019B\r\u0012T=Nm/8\u0015\t\u0014Z6;\u0002*\ff7\u000f\b\u000b)!HJ\u0012\u001b:C\u0010(\u00054,G\fG,\u001dAV\f(\t*)W'\u000f\u0018]\u001eW?6\u000e5\u001fC9J\u0018=<yN\u0014\u000b'M$M\u000fT$\"P\u0016\b\u0003?\nW+Mi\u000fLf\u0017J\f\u0018\u001bx\u0004w\u0005\u0002\u0015w\nL\u0012Y\u000e~u",
         "|o:^}\u001ad~&ZD\u0015-2\u0014n\u001e\u0012of3x%\u001c\u007fZ%z\u0001?f[#N*\u001d?q\u0015\u0018u\u0013ms-x/\t8naW.\u0019z%2W\u001b\u0012BL2y54:Ee_\b2op'\u0018\u00142G&\u001fl\u0015IEY0z\u00057;R&u8\u00108x;E\u00197fuca\r\u001cg}b'.L{|bB9\u001beo_\u001d\u007f\u0014~y<\u001c&\u000e`\u001ef\u001e$\ff|1D8\u0012|\u001e",
         "\u000f&z\u007f!h\tq>fG\u007f\u0018cAS*+m\u0014mj\t~N\u0004P,7~F20J:~^-1M\u0016Ui&`s>*\u007fwch\tqQ\u0016;M\u0000B{\bBu.[\u000f\u0015=P%cLtL,-BrsCp\u0000p\f?_T\u0006~U~K%:BtwcJ\u0001\\R,LV=f^w}\u0014}!P0fw|xJ.\u0001/#t\u000b =s(%]O",
         "p&gC;A7xg\u0014m},2-UN&\u000bTxr_Bsx;w`!3L\u007f\u001e^\u00073/C@O\u001e*~cLC7wxG\u00178\f\u000fwPvD$\u0007SEuc\u00021gc@r\u0018 O]m;=+eMRA$\u0010gnb21qpz\u0015B:\u0018UKt|\u001c\u0018nPMK:2xqv\u0002\u0017udc\u0012g\u0000\"zp/",
         " \u001cA\u001e\u001d'p\u0019A\u001b\u0005J|\u000b\b- /cK\u0015\u0017$\u0000rvO755vcf\u0018\u000b(wLu\f\u0004#k\u001cD%6\rSmU\u0003=5PIO\u0017\u0010,eUB^\u001b\u0001wyD\\5!w\u007fu\f%{ b[Z@8zlgW\u0014\f#mM\u0002\u000b1GEU7&\u0006bxf\"B\ra\u001a\u007f%z %]F[\u001f7rCUf@q}XC\u0005A(gF$]\u001e$&H\u0018\u0001\u0015up'",
         "v>\u001bO%w5/\u0012\u0006O6'#\u0017\b\"\r$FMFp-/&\u0016\n6)J}\u0014\u0018p#v!\u001fI&L",
         "0SQO.h3\u0002WHp\u0014lB\u00126*)u\u0003N\b.FU\u000b|\b\u0000u2\u000bOL\u0000,CSp!|Fo!`\u0016<oR%fO\u0012SfU_35o@\r]7'_m\u0000e\u0003\u0010k7\u0015w\u0014\u0017hO\u0001aN&V00\u000e;\u001eqxPZ>\t[y\u0017E,>{7Ps*&ZfW\u00057L~5\u0014\\L)ib\nOqwpgQQM+{6\u0007>",
         ".%D@\u000b\u001d.%^]w\u0019auij'\u001c\u00137\u001bZ\u001a1\t\u000bt\n-\u0016\t\u0015`o\u0005\u0012?\u0006iw2;4\u0017ltOL=\u0004Lo%\u0004}\u0000\u0016\r\b\u0006\u0013\u001fEn1\rr\u0005\u007f~\u0006\"3\u0010\u0016v\u0014\u0011\u00025kh\f$-\"cL\u001d,)\u0012oI4\u00002g\u001av:6\u0007\u0014GT\r\u0011\u0013(E0\u0013\u0000<3M\u000bK\u0019s\"&\nL\u00182>E\u000b\u0015\u0002,Y\u001dT\u0019C\"eA_H\u0015M",
         "XL\u0005o6$\u0019\u0005I~V*\u0013iSx9/\u0005Y4,2%WZ\bp9t\u00015",
         "}v\b{Y\t,=X/$\u0005p:R'H7-}\bx$\n!<P}A\u001dv\"C@D\u001ao|\u000f-Y\u0019c&2",
         "0g@sD%60\u0004j\"2'\"pxX1iRvjd\u0018:2\u0002%o3gRqz|nad_\\b\u001ca>A|\u0019<q7q R)EngxC8H2ZW{2KM\u000bDLhfWaJn6eTAZ^\u0011F\u007fJG\u00195;R`_C6vNZH~.4ItUz1gPw\u0018\u0018loq\\{\u00195uo;#F94a\u0007\u007fMhb\u000e",
         "\u0010\u001e|i@n\u0003\u001d|f~6_\u000eXB/8!\u001fb^\u00182\u0013Amb\u001f.=s]g2)/L8o\u0003i?i]~25\u000bK|}7\u0018\u001cg}9\u001f/\u000ep<\u007fG,\u0018p5]\u001b\u00168sF:%/L_e]\u0014>4yu[.\n)GBi\u001d\u0001\bgc[\u0002\b\u001d\\\u007f=A\u00159CA\u0002\u001a/\u0002Ho9B6MY\u0004b\u0004!I\u001fi\u007f\u0007-\u0013\"?f\u0010l\u001c\u001ecmA:sNcg\u0015,HY8|\u001cS",
         "~k\u000eg\u001f\".n\u0003[\u0018|3n8\u0014\f3&N\u0012<@\u000e}W\u000eb7\u000e!\\\u0006 \u0007oY*]\u001a#\u0010Gt;&\u00172tC*\u001c\u0003krB?&\u001e\u001fDY?\u0003$\u001d\\S>50\bpi];\u001f\u000e[CX\u00146o]c\r<\u0011\u0014XK^\t\u0013\u000fpi\u000f\u0003\u0019+t` =\u001b=VM`aF4`u\u0003`\u001f.~\u0012\r\"Ekro\u0007=\u0006)\u001f",
         "qY^\u000fkr#\u0016UT\u000eh3\u0004T\b>I_q`\u0007b]ccTphisfrVaFXCwmNsQNA\bMkao\u0005\nCg|XRFhIpfWPkoV\u0016pYpJ`Ia{Ep~r`w7tdN\u0002VeIMKCDKUTj\noLan\u0011}fq=DGd6d1eJ\u0006Ssf{Y;[w5$EFQhvf(",
         "7\u007f\u001cnDVh3Y*\u007fU%\"\u001c.\u0011oJE\u0007-\u0010BTW\u0002m\u0010\nYT&.\u000eKnL\u001bf-\fTp,y\u0005hhhY(9PMj\u0014)\u0000os>=Z\u0005\r[c<k.\tnw^u;bOc\u000eM<Kx^\u0017G4{7I\u001bT-HCK)y#}@7(n;\\Ld\u0000\u0016E\u000bmq\u0002uDRwoed\u001cR5\u007f\u0019*\r\u000e1\u000e",
         "\u001b<}\u0014\u001dmU-!\u0010ltEsed7S#&BuS+\u000feGJ0k;!.t\u0016kX\u001dpe\u000fr\t=|i&/\u000f\u0019'\u0012\u001dW\u0000\u000eFn5_$\u001bEI\u0013i\u0010=pX\tx8\u0003]\u0011,s\u0012\u0013bk5H\u00100R\u0018 )\u0007$%h+@\"\u0015DV\r@\u0019\u000e}a+j\u000f/F(V*\r xKWs\u0017>\u001fBPk\u000bbzU\u0007u\u0018_",
         "!Ix`\u00012\"\u0018~g_N}X;\u0017\r\u001fY\bo?) y\fm\u0011>+Q\bk2\u0006sa5^\u001e\u0012'](e&\u0000#H\bn'\u0003#S\u0017t,S\"A3p\u0019(\f~\u0010}#\r\u0001(LM,\n\u000fEIH7(\u0013i\u0015O`?ph)*\u0002Y\u0001SMK\u0000,\u0013a\u0011I3,!Y/~&cu|\u001a(1_)wK~^",
         "\u0015\b\u000e\u0016w1\u0019KY\u001a\u0010*\u0014IW\u0016|\u0018B\f\nM O\u0001U\t\u0011i)\u0000_UI\u0010",
         "\\\u0005AWN@\u001a\bO\u001b5^J\u0016B\u000eYl\u001d[\u001aS5Q\u001b\u0010@TPFL\u000eSiRAK\u0004FY_\u0006N\u001a\"RQU\u0018\u0005\u001e\u000eZ\u0004Nj",
         "G\u001d'\b#L\u001b\u001e1V\u007f0\u001b@<4qW\u001bJ%\u000ff\f\u0000CZXzU\u0015^aO!N\u001c!6Sx[\u0001\u001a!\bcR~",
         "\u000bJI\u007fz\n\u000fVZm\u0016\u0012R]A|\u007f\u001ekSAl{x\u000e^K.yDRU\u001ax\u0016",
         "T{C~l*M|E \u0001.\biq3n Hus\nB\u0013Y9\u0010\"F\u0000\u001d\u0001\u001e\u001f9%\u001e}T\u0010m\u001aN\u001b\u0017/g{E\u0018rqZ4K\"L\u0015F m;U*N\u0011@|a({\u000f\u001b\u0007O,`z\u0018\u000e\u00166otZ&V~E\u0005]\u0014\u0011\u0013St\u0018\fj\u001eb'i\u0015\u0015\"Frx\u0001iOkw^'\u0013*| @4.",
         "{\u001e\b\u0000\u0012c+\u001b\u0005<\u0015=6\u0017[e0-^\\\u0006Z\u001d`+\u001e\u000be\u001fM`\u00059{\u0001}X!%C3ZB%'S-`*?'z0]b\u0005_m4)@X?M*pf*4UJ@c\"=\r2M!W\u0002\u0004\u0011tf[\u0018F\u0015+ +\u0002{\u001aMkV\u0000u,L#\u0005\u001dQL]U\u001cf\u0001@.{\u0002\u0006Z\fh\u007fg\\\u0007\u0014n}\u0004]^\u000ep\u001a\n\u001f\u0004K|g\u0000\u0000G\t\u0011",
         "K\u0016QyOS\u0014Z\u0014=tPYKG[:i\u0019\u000ba:\u001bj<\u0007a0Dw0>u]6|\u0012\u0002Hy\u0010D\u001a.\u0018H\u000bmM\u0017v^\u0013v\u0012=\u0014pMO\u000fYbk.J6\fS|\u0012\u000f\u00118V\u007fMW'6\u0010`MD?\u001fcJ6\u000e\u0015\u001cgz4~(\u001fe]+vE\\p:\u001fHO*a\u0001KD\u001f[\u0012`OXDW(:\u0010[J\b\u0014f\u001b\n\u001cg",
         "xSk\bK\u0003;BbA!W)WNP[C8+|X\u001e\u0007'Di\\L8",
         "(V[O~7$VPAC/a\u00147c\u0012!\u001f\u0005\r\u007f%+-[\u0002C\"7\u0003i2F\u000f0\u0011VWN>p\u0001s2_\u000f,5Q\u0013\\\n\u0001\"}\u0012\u0018\"60jS^z5&jZ|&\u000f\u0006i)\u001b\u00186rE\n|)'\nc\u001az\u0013\u0013\u0017]-H \u00186}\fz?\u0011#F\u0010\u001c|\f\u0007Y.#?)#Y\u0012Dzww\u0000kD9&#\\[I~#=8\u0015J?:<I\u0012H>8M",
         "?[O*r{,_G?\u001dgb\u0016S\t[@ [}\u0013E37\n\u000f>Fn%sj\u001f^f\b\u0001w\"~P\u0005DxnVr\u0010dX\u0014dx<kt\u0015~H\u0007S\biSN7Ul\u0018XB\tf]\u001d~b \u0001L?_p\u0011\u0007Mj-~\u0011~V\u001fPD5`h\u0016wy<_\f\b|\\vD\tRo?(VN##x1\u00026",
         "\u001aA\u0019\u00051$FB\u000f[mXX\u0004\u001eE\u000f4D\u0018\u000fF4#\u001f\u0003\u00069c?F\u0016\u001b\u0002td]\u001fd",
         ",k\r\u001e\u0015Ljf\u0003RnR:x\u000eG\u0002`m5W\u0018n]k~\f\u001d\u000bJ<`\u001f \tM;j\n\u0010\u0004\n>tn\u001b\nYhkRG\u0001\b>\u0004",
         " RcQ-<q@f\u001eJmv^e\b0gwT\u001d\bvdw\u0007']:aq;,\b46v\u0001}\u001a1y\u0011",
         "'#~j;/#~xfi^{~zxb2I)=$5g\u001e(bv:1\"ti'l^sj>#h#yu}a\u0005",
         "\u0013+i m\u0013\u0012{m.PIT<N\u0014 @B^~0l\\\u0005oU\f\u001a^\u0003_R,\bo\u001aUU\u0002`}\u0013(<\t>H> <)\u001bS;jl\u001b<t?HQ\u00033hCt14\n\u0013\u0002Yn\u000e+j\u0002)R\r E\u0018Upq`g?QIq\u0019}*-2\u0019+o\u001c-e\"\u001aB'(HIkH\u0016/cu7CGy\f",
         "\u000f\u0007`5,%\u0003D79K>\u000eF95'\fY\u0001bk{[\u000f]<94`\u0018\u0006'0K",
         "`%6zZ-l%=tg5)gMv\u001d6g\u0017Kd!\u001f4w?+*4i\u0017Lt9io!bR'\u001bo{|r\\;\u007frL.\u0017.K+Zv\u0006?FwgY>5E\b6J\toh\u0012\\D+1k\u0011|T\u001b\u0016H:wI\\25\u0017]Q\u00061x\u000bgF;):\fI[?6i\u0015J\u0016]ka4au\\2{*\u0006-\u0003>:$:q\bolK",
         "tha\t\u001bf7yh@q<3]oH\r,H+n^N2twe\u000f\u0018]",
         "%1+\u0016'jf \"_M*e3-F(Q rp\u0010 #~'y\u0013(Q",
         "3%}7a\u0005li8sZ\u0006!x{+e\rseA\u00034;pjD,>\u0006noh>\u0002,k\u001dk5e\ti7Zw\u0005\"U\u001a[\"\u0017\u0006_\bir\u001dSg\fO\u0006f%I\u000fh(\u0014&|)I\u000e82Ui[(\u0013\fH\t~\u001e\u0007,no>?\u0016\u001dio:\u0016\u001b\tB\u000bXq`\u0007b\u0006>O`Xi+c,a\u0001s5\u0004vd\ff=b~%Yki\u0004",
         "\u001d)1BpR\u00058-FI]Lt:~\u0005@^f0K8a<4\u0013e/H.\b.X0|[)\u0004Y\ba91\u0017\\-\u0007%;\u0018Ruu_\u0004i\u0002&d8\u0005np\u0015q&=\u0019B(\u0005\u0003\u0004ou\u0002I^\u001c\u001bV\b~\u0002(k\u0003+u%#.P\u0017d)\u0016h\u0002\u000eJX`)\u0004\u0000~,?\b;#\u0004\u001a:i^4S\u0004)T\u00071SY2oD Z\u0010X",
         "OCn\b\u001dNT\u000b;Lt\u0011\tW\u0016G\u0004\u001f\\\u0018/~\u0010\u001e\u0015)1Q\nHG9\u000fN($f\no\t\n?k\u0014\u0012V\u001d>K\u001e>Q\u00133@\u001bf\f\u000e-t\u001ai\u0005&\u001dK&,P;\nJ\u00055^\u0018\u0015X\u00104\u000bI(x*fp$\u001dJ\u00021L\u00164{A\u0015{&M}72x\u001f/L*85\u001eH_\u0019jP\t\u001fA\nW\u000fO\u0010Z\u001c4\u000e\u0016\nD{:LLOH\u00060S\u000f\r%",
         "\u00037>qo \u001e42+R(\u000e1,,>\u001aYsvrnM\u0002 *snv\u0001+2+R'_7.v70\b)=K0w\u0011+p0>v\u0000+L",
         "+>^\u0007\rOyqU\\hUicy[\rh>-Qb\u000fs\u0000\rDo\u0013P\u001c\u0000Gc\u0014r\u001a\ncT6J.#\u0005F1t\u001f~~YWS\u0019\u000b_yR]\u0006\u0001\u0003|:K\u000f\u001de\u0007\u0012\u000ftqY\u0000)Q=\u001fK\u007fUb\u0014\u0017p@P\u0001|.iY\u000f@}\nc`\u0010S\u001b\u0006~\u0007\u0014o>sv>R\u000b!0\\]SR;.;S\u0011\b~\"FY\u000eK<O",
         "\bL!Z8g\u0004\u000fvV_|\t\rxZ3N^M(\u0007o\u0019_\u0015v\u00020%\u0003\u001e'T_",
         "Aw-qd4Rt-~Zl\u000eg,{\u0004smr\u0012V\u0003`\u0012z$+\u0004d\u001d2eh4V\u001f\u0002'Pf2N&>Q\u00168F\u00144%\u0015k\u001b\u0011\u000fh0Ob\n4e\bY~'1z97\u001b,jP``s\u0013\u0014{eLA\u0002j^\u0016G|\u001ajE\u00056\u001c!\u001c|(k_\u00121`\u001f[\u007f\"9\u001a05X)h\u007f'bF:U am],6!8wCKl#:uE);y&k_K"
      };
      m = var6;
      String[] var7 = new String[152];
      var7[3] = "java/lang/Integer";
      var7[5] = "java/lang/Boolean";
      var7[11] = "java/lang/Long";
      var7[19] = "java/lang/Double";
      var7[21] = "java/lang/Void";
      var7[27] = "java/lang/Float";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Nuker";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Breaks blocks nearby.";
   }

   private record MioType0900(BlockPos a, long b) {
   }

   public static class VisibilityRule01 implements Predicate {
      private NukerModule m$$CnP7eND6WKoQrTzjeAy2eWQpq0pnHq7jLcBS3q2FmkgYHIYzHZM68Ac4mESd8Py45CwRb6aMwJeYrBau2s80cclz49dJM2D5u;

      public VisibilityRule01(NukerModule var1) {
         this.m$$CnP7eND6WKoQrTzjeAy2eWQpq0pnHq7jLcBS3q2FmkgYHIYzHZM68Ac4mESd8Py45CwRb6aMwJeYrBau2s80cclz49dJM2D5u = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$CnP7eND6WKoQrTzjeAy2eWQpq0pnHq7jLcBS3q2FmkgYHIYzHZM68Ac4mESd8Py45CwRb6aMwJeYrBau2s80cclz49dJM2D5u.m$$F7of3aAICVTwgo8M1Wf8AUnStgnWm7YczUUOrYMgD2jhbZ8JX84Ycm5fUfugA7mI8jRv93rLRtV0oHz6rrWTPNizPc2SbSB1q;
         return var2.getValue() == MioEnum1260.TUNNEL;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private NukerModule m$$7NGfQEpZwnQQ3qWJDhpMiiXlWRwwP6MijN4EHNsSNiZlT3hAuNW9YYmdEb20MByUQo3PPxpZO8QQwm69BkaU8att6B1LP7rFZ;

      public VisibilityRule02(NukerModule var1) {
         this.m$$7NGfQEpZwnQQ3qWJDhpMiiXlWRwwP6MijN4EHNsSNiZlT3hAuNW9YYmdEb20MByUQo3PPxpZO8QQwm69BkaU8att6B1LP7rFZ = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$7NGfQEpZwnQQ3qWJDhpMiiXlWRwwP6MijN4EHNsSNiZlT3hAuNW9YYmdEb20MByUQo3PPxpZO8QQwm69BkaU8att6B1LP7rFZ.m$$3ZbwYXVXqU7N7XaREpxWY7l4yqWz8KbnaMHrinhvB3vEWmoc0vLK7jBhmBYYrZCWp3waJjuiO4c1HiZ6iLXJNrpyJK5dawidB;
         return var2.getValue() == MioEnum1324.SHULKERS;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private NukerModule m$$FMcqfZeyiaUsB96gt7ZWZjsrmomLYJVD0piJVGTVjPJOZCgxrlBMLLyGKm95P596NGrVv8gtcfWA6u0eC5qcUtCtwdkE7Zjz2;

      public VisibilityRule03(NukerModule var1) {
         this.m$$FMcqfZeyiaUsB96gt7ZWZjsrmomLYJVD0piJVGTVjPJOZCgxrlBMLLyGKm95P596NGrVv8gtcfWA6u0eC5qcUtCtwdkE7Zjz2 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$FMcqfZeyiaUsB96gt7ZWZjsrmomLYJVD0piJVGTVjPJOZCgxrlBMLLyGKm95P596NGrVv8gtcfWA6u0eC5qcUtCtwdkE7Zjz2.m$$F7of3aAICVTwgo8M1Wf8AUnStgnWm7YczUUOrYMgD2jhbZ8JX84Ycm5fUfugA7mI8jRv93rLRtV0oHz6rrWTPNizPc2SbSB1q;
         return var2.getValue() == MioEnum1260.QUEUE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
