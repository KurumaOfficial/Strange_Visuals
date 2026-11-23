package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPosition;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.thread.ThreadExecutor;
import net.minecraft.world.BlockView;
import net.minecraft.world.EntityView;
import net.minecraft.world.World;

public class FeetPlaceModule extends MioType0259 {
   private static AntiCheatModule m$$W2eDrgX3y6nBQT7hk2hXDvipErgmykMhgClxaEWZZoMIq41AmUk3JqhRqzVltNdhthTuIkHlihjgfedFpy8Yn4axvYzWlHRap;
   private static SpeedMineModule m$$ps6MTZg9mvwTrwP1yLcGL5kKP7eaR7ZO8RlMUV5tzFpPwcs9Etz6cJARdOK58n0tSDe8517REGa0MhVolSfGhyy38T9AwqeYz;
   private MioType0042 m$$8jHcqftwsFRbziKE9lsqyY9v7U89j6EnMvFhbyRdpbC84pDMRd7eWzzwCzQpA3UFz0YG58PcYCEUEInhW4PSqMkZNmRovytco;
   private MioType0042 m$$vRckGdispDPM5o5xMSvv5Bs57rPdNb7ZMLFMq5k1cOjortm30Yh0ggINykm6eNzf9sxNnNiqI2CXuHwrygBjFt9cFkQPdfRvd;
   private MioType0042 m$$qFyqauXWNnxlvN7XvjUP2VWB0Kirms0cHBCFEqbSntFbfYQVOkvvhoDGjrbjfTh7H5OvFS4y1SCMRRHUOLvMjBzKOr6NGa38C;
   private MioType0042 m$$BjhbiN4hy1S05vQhc2HhyiEyyhQmeP5w3rKFolbXOtqyDHvjalSsdGQFvh4jVCyjQfpZ4MhazauEVwvJeV5FHY5jUviDNsucq;
   private MioType0042 m$$Oz6EoMneKKC359lHwFCiMbgV9k2E9dJo7igqJGiHg4OZkVhFYj9Tg8jTOY64ZXBFyoEojC4BoICAEo1p1c5KGP3TlIVxtbQ2m;
   private MioType0042 m$$5kUYCJjXjxFaCnsID2QwFOnI5uj4FZLHETWnAMpJ64u6w57DwTEFxvH9Wl3wqnU6BJz53WSHT5wrOUXH8IJSxjTyHSSVVx272;
   private MioType0042 m$$A9HdiVjdg9ekl0hUHUT24DM684VQgbi1lQozzrwuHMR40AtmNrfzijgbvdLQqh85bCME6IiTrLhb31bDVriLralub8XzOcGpf;
   private MioType0042 m$$365QhsF15FCyyAuIVlysGQSyeW8ZdBKR8daRdqHjMGlVA2AMAgusVsBpP67FVV8vM55JYigFtt7co2h1dQGKL1fZFq6zBi9T2;
   private MioType0042 m$$ivR2Y1cYR92PAztdZejDLRkSNLPNuhhvZ7GQ9FPMxsnIlV0RfIYqcqlO3W0U0HSeHk6uD8g19CTrid3K7wpnOGjC2ZaR8BHEB;
   private final MioType0977 m$$06gJvguN8rB0gGW2ghgzTeOjv4LpgWsENlLd5eGrWCx8E0uemHn7nTdmnCB2cltpjsBtRdNAzT5kX4gi4xUYtQGMEYbOSTqV8;
   private final MioType0557 m$$lCninu4fHz5VKh4SVUAj8SWgCOWdV2KXzp2ite7t5GpXV9eiedXTkQ8qEEXLVjgwlU9shvlLcRQABpTiN7iYcBaE6lYZqih3H;
   private boolean m$$hKNVT9Os1TuGRpm1R5yXY0KhHiPah75LKmTJymqWb2zc1FQB0ongX7XfgyDuuUzZ4HpKDm4kK3WGrbAQnQ93kUN5uunRqoWI1;
   private boolean m$$7BvAt6OZVvzR9sRHduzGT51QIEXeLRsYrvWbaDlSC7jjdTXl9FxndRiatSSkcybKNM8NMpceyZpVG4mz9Ieecf6jwp7JmhQgg;
   private int m$$IpMMEwDrHJITTcnOtyH5yJPyArcLxNnfZnQLVnBXvLF5kb9XGTE46pjGXbbTQUDhh7O9wdLaUJvH6IaeqPSUNtoMhwcl1ZAq6;
   private boolean m$$AF2s1i5u6X9y1AE7xD25si0pKpoLGi9Sho6kdSeUfzW9o7f4eo9AX6jTYKNMyFrcObx93TWThIvcLNP1lKpro32NwD7Lrobbh;
   private static int protectionSeed = -1249316318;
   private static final String[] g;
   private static final String[] h;
   private static final long[] i;
   private static final Integer[] j;
   private static final long[] o;
   private static final Long[] p;
   private static final Object[] q;
   private static final String[] r;

   public FeetPlaceModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT, recoveredText$2());
      FeetPlaceModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$06gJvguN8rB0gGW2ghgzTeOjv4LpgWsENlLd5eGrWCx8E0uemHn7nTdmnCB2cltpjsBtRdNAzT5kX4gi4xUYtQGMEYbOSTqV8 = new MioType0977(this);
      this.m$$lCninu4fHz5VKh4SVUAj8SWgCOWdV2KXzp2ite7t5GpXV9eiedXTkQ8qEEXLVjgwlU9shvlLcRQABpTiN7iYcBaE6lYZqih3H = new MioType0557();
      int var4 = 1555497271;
      boolean var3 = true;
      FeetPlaceModule var2 = this;
      var2.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var4);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1257 var1) {
      this.m$$7BvAt6OZVvzR9sRHduzGT51QIEXeLRsYrvWbaDlSC7jjdTXl9FxndRiatSSkcybKNM8NMpceyZpVG4mz9Ieecf6jwp7JmhQgg = false;
      if (!this.m$$AF2s1i5u6X9y1AE7xD25si0pKpoLGi9Sho6kdSeUfzW9o7f4eo9AX6jTYKNMyFrcObx93TWThIvcLNP1lKpro32NwD7Lrobbh) {
         MioType0042 var2 = this.m$$BjhbiN4hy1S05vQhc2HhyiEyyhQmeP5w3rKFolbXOtqyDHvjalSsdGQFvh4jVCyjQfpZ4MhazauEVwvJeV5FHY5jUviDNsucq;
         Boolean var3 = (Boolean)var2.getValue();
         if (var3) {
            ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((Entity)var4).hasVehicle()) {
               int var5 = 73638107;
               this.m$$AF2s1i5u6X9y1AE7xD25si0pKpoLGi9Sho6kdSeUfzW9o7f4eo9AX6jTYKNMyFrcObx93TWThIvcLNP1lKpro32NwD7Lrobbh = m$$oHbqQAiCX9e4SzJ3b8rZc4FkWcs4MrbUSRz4xmWuIpcFkTsdo7QMF5fOn7r9YLLMk9meSqCmkXa5eCteabh1xmi3Z81CTjX4w(
                  var5
               );
            }
         }
      }
   }

   @Override
   public void onEnable() {
      this.m$$IpMMEwDrHJITTcnOtyH5yJPyArcLxNnfZnQLVnBXvLF5kb9XGTE46pjGXbbTQUDhh7O9wdLaUJvH6IaeqPSUNtoMhwcl1ZAq6 = 0;
      FeetPlaceModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         this.m$$AF2s1i5u6X9y1AE7xD25si0pKpoLGi9Sho6kdSeUfzW9o7f4eo9AX6jTYKNMyFrcObx93TWThIvcLNP1lKpro32NwD7Lrobbh = false;
         int var3 = 999648966;
         FeetPlaceModule var2 = this;
         var2.m$$ptUWc8SxvUpRLEwo2wHkkYGrJlIqEw5sZtvsVxMCxULuNMvzl7lI15XJKvRAqW8gzhj22TM5QxyEMA5vGqEgaIQpmZIFEVOzh(var3);
      }

      super.onEnable();
      int var5 = -1036018400;
      MioType0557 var4 = this.m$$lCninu4fHz5VKh4SVUAj8SWgCOWdV2KXzp2ite7t5GpXV9eiedXTkQ8qEEXLVjgwlU9shvlLcRQABpTiN7iYcBaE6lYZqih3H;
      var4.reset(var5);
      int var7 = 1505558153;
      MioType0977 var6 = this.m$$06gJvguN8rB0gGW2ghgzTeOjv4LpgWsENlLd5eGrWCx8E0uemHn7nTdmnCB2cltpjsBtRdNAzT5kX4gi4xUYtQGMEYbOSTqV8;
      var6.onEnable(var7);
   }

   @Override
   public List m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba() {
      MioType0042 var4 = this.m$$qFyqauXWNnxlvN7XvjUP2VWB0Kirms0cHBCFEqbSntFbfYQVOkvvhoDGjrbjfTh7H5OvFS4y1SCMRRHUOLvMjBzKOr6NGa38C;
      Boolean var5 = (Boolean)var4.getValue();
      Set var10000;
      if (var5) {
         int var6 = 4582382;
         var10000 = MioType0869.m$$bkZeSBRaYEVdBbWQVNKYtt31i40Xfem4RCF4ZYQnv9irRbrTTrjOYBwWTwutw4k8JcD0DBFb4FmN5XmVS3JcBP4YtXBP5NkOr(var6);
      } else {
         var10000 = Collections.emptySet();
      }

      Set var1;
      List var2;
      label17: {
         var1 = var10000;
         ArrayList var10001 = new ArrayList();
         FeetPlaceModule var7 = this;
         BlockPos var10002 = var7.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO();
         byte var11 = 0;
         BlockPos var10 = var10002;
         ArrayList var9 = var10001;
         FeetPlaceModule var8 = this;
         var2 = var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10, var11);
         MioType0042 var12 = this.m$$8jHcqftwsFRbziKE9lsqyY9v7U89j6EnMvFhbyRdpbC84pDMRd7eWzzwCzQpA3UFz0YG58PcYCEUEInhW4PSqMkZNmRovytco;
         if (var12.getValue() != FeetPlaceModule.MioEnum1218.ENEMY) {
            MioType0042 var13 = this.m$$8jHcqftwsFRbziKE9lsqyY9v7U89j6EnMvFhbyRdpbC84pDMRd7eWzzwCzQpA3UFz0YG58PcYCEUEInhW4PSqMkZNmRovytco;
            if (var13.getValue() != FeetPlaceModule.MioEnum1218.BOTH) {
               var10000 = Collections.emptySet();
               break label17;
            }
         }

         int var15 = -986567038;
         FeetPlaceModule var14 = this;
         var10000 = var14.m$$Ipx0hNFirqryLhSsayojD6IUS6qRwigrCD5xuMHaZmBAZ1aD4Xg2UaNGjkTpBAJJuU7ISuid4emyChjb33nMIk3C0e4j5Cldq(var15);
      }

      Set var3 = var10000;
      Predicate<BlockPos> lambdaLocal17 = var3x -> {
         Set var6x = var3;
         BlockPos var5x = var3x;
         FeetPlaceModule var4x = this;
         if (!var4x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5x, var6x)) {
            MioType0042 var7x = this.m$$qFyqauXWNnxlvN7XvjUP2VWB0Kirms0cHBCFEqbSntFbfYQVOkvvhoDGjrbjfTh7H5OvFS4y1SCMRRHUOLvMjBzKOr6NGa38C;
            Boolean var8x = (Boolean)var7x.getValue();
            if (var8x) {
               BlockPos var11x = var3x;
               Set var10x = var1;
               MioType0977 var9x = this.m$$06gJvguN8rB0gGW2ghgzTeOjv4LpgWsENlLd5eGrWCx8E0uemHn7nTdmnCB2cltpjsBtRdNAzT5kX4gi4xUYtQGMEYbOSTqV8;
               if (var9x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var10x, var11x)) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      };
      List var16 = var2;
      var16.removeIf(lambdaLocal17);
      return var2;
   }

   @Override
   protected int m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR() {
      return 999;
   }

   @Override
   protected MioType1253.MioType1254 m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN() {
      MioType0042 var1 = this.m$$365QhsF15FCyyAuIVlysGQSyeW8ZdBKR8daRdqHjMGlVA2AMAgusVsBpP67FVV8vM55JYigFtt7co2h1dQGKL1fZFq6zBi9T2;
      Boolean var2 = (Boolean)var1.getValue();
      if (var2) {
         boolean var4 = false;
         Item var3 = Items.OBSIDIAN;
         return MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var4);
      } else {
         return super.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN();
      }
   }

   @Override
   protected void m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5() {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((Entity)var2).hasVehicle()) {
         int var4 = -1860666407;
         MioType0431 var3 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
         MioType0557 var10001 = var3.m$$3JrNI5SZeKtLNrBtrdT3k80JV2lH2kawqevfDDytcvlx5WqAig1Au7CTVzFS1e0A6RoQt6txtW5iMgIBEqExe0yYE5hK2hxrW(var4);
         int var8 = -1642444778;
         long var6 = 100L;
         MioType0557 var5 = var10001;
         this.m$$hKNVT9Os1TuGRpm1R5yXY0KhHiPah75LKmTJymqWb2zc1FQB0ongX7XfgyDuuUzZ4HpKDm4kK3WGrbAQnQ93kUN5uunRqoWI1 = !var5.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
            var6, var8
         );
         if (this.m$$hKNVT9Os1TuGRpm1R5yXY0KhHiPah75LKmTJymqWb2zc1FQB0ongX7XfgyDuuUzZ4HpKDm4kK3WGrbAQnQ93kUN5uunRqoWI1) {
            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n = ((Entity)var9).getY();
         }

         try {
            MioType0042 var10 = this.m$$qFyqauXWNnxlvN7XvjUP2VWB0Kirms0cHBCFEqbSntFbfYQVOkvvhoDGjrbjfTh7H5OvFS4y1SCMRRHUOLvMjBzKOr6NGa38C;
            Boolean var11 = (Boolean)var10.getValue();
            if (var11) {
               int var13 = -1452413153;
               MultiTaskModule var12 = m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq;
               if (!var12.m$$k8JSdTHDxlAhG0YsAKmB8AEeEUKyxkeXFeHMEqHuYf6ulxuFIJws9YYlGBEGYvEyfFSznbqJ4DGmxInTlP0k8oBHEKJwAyg41(var13)) {
                  MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                  Runnable var15 = () -> {
                     MioType0977 var10000x = this.m$$06gJvguN8rB0gGW2ghgzTeOjv4LpgWsENlLd5eGrWCx8E0uemHn7nTdmnCB2cltpjsBtRdNAzT5kX4gi4xUYtQGMEYbOSTqV8;
                     MioType0042 var1 = this.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf;
                     Boolean var2x = (Boolean)var1.getValue();
                     boolean var10001x = var2x;
                     MioType0042 var3x = this.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq;
                     Boolean var4x = (Boolean)var3x.getValue();
                     boolean var7 = var4x;
                     boolean var6x = var10001x;
                     MioType0977 var5x = var10000x;
                     var5x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6x, var7);
                  };
                  MinecraftClient var14 = var10000;
                  ((ThreadExecutor)var14).execute(var15);
               }
            }

            super.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5();
         } catch (Throwable var16) {
         }
      }
   }

   @Override
   protected void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(List var1) {
      int var3 = -1542294862;
      FeetPlaceModule var2 = this;
      Comparator var5 = var2.m$$fMe9PRzLBjXFdy0iBM6axFmJDK9TkaNhZcRET8uLtjsMhRk180yxfaqvCFedifjPc9AN3QMF76k8Lv9AO88H8VAJqiSTkOQ1d(var3);
      List var4 = var1;
      var4.sort(var5);
   }

   @Override
   protected boolean m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o() {
      return this.m$$hKNVT9Os1TuGRpm1R5yXY0KhHiPah75LKmTJymqWb2zc1FQB0ongX7XfgyDuuUzZ4HpKDm4kK3WGrbAQnQ93kUN5uunRqoWI1
         ? false
         : super.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o();
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1602 var1) {
      MioType0042 var2 = this.m$$vRckGdispDPM5o5xMSvv5Bs57rPdNb7ZMLFMq5k1cOjortm30Yh0ggINykm6eNzf9sxNnNiqI2CXuHwrygBjFt9cFkQPdfRvd;
      if (var2.getValue() != FeetPlaceModule.MioEnum1219.NONE) {
         MioType0042 var3 = this.m$$vRckGdispDPM5o5xMSvv5Bs57rPdNb7ZMLFMq5k1cOjortm30Yh0ggINykm6eNzf9sxNnNiqI2CXuHwrygBjFt9cFkQPdfRvd;
         if (var3.getValue() == FeetPlaceModule.MioEnum1219.STRONG
            || !this.m$$7BvAt6OZVvzR9sRHduzGT51QIEXeLRsYrvWbaDlSC7jjdTXl9FxndRiatSSkcybKNM8NMpceyZpVG4mz9Ieecf6jwp7JmhQgg) {
            FeetPlaceModule var4 = this;
            var4.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5();
            int var6 = 1528285394;
            FeetPlaceModule var5 = this;
            this.m$$7BvAt6OZVvzR9sRHduzGT51QIEXeLRsYrvWbaDlSC7jjdTXl9FxndRiatSSkcybKNM8NMpceyZpVG4mz9Ieecf6jwp7JmhQgg = var5.m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(
               var6
            );
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket var2
         )
       {
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10000 = ((Entity)var5).getEntityPos();
         PlayerPositionLookS2CPacket var6 = var2;
         EntityPosition var7 = var6.change();
         Vec3d var9 = var7.position();
         Vec3d var8 = var10000;
         double var41 = var8.squaredDistanceTo(var9);
         long var10 = 4621256167635550208L;
         if (var41 > 9.0) {
            PlayerPositionLookS2CPacket var12 = var2;
            EntityPosition var13 = var12.change();
            this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n = var13.position().y;
            int var15 = -1860666407;
            MioType0431 var14 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
            MioType0557 var42 = var14.m$$3JrNI5SZeKtLNrBtrdT3k80JV2lH2kawqevfDDytcvlx5WqAig1Au7CTVzFS1e0A6RoQt6txtW5iMgIBEqExe0yYE5hK2hxrW(var15);
            int var17 = -1036018400;
            MioType0557 var16 = var42;
            var16.reset(var17);
         }
      }

      MioType1552.MioType1554 var18 = var1;
      if (var18.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof EntitySpawnS2CPacket var38) {
         EntitySpawnS2CPacket var19 = var38;
         if (var19.getEntityType() == EntityType.END_CRYSTAL) {
            MioType0042 var20 = this.m$$A9HdiVjdg9ekl0hUHUT24DM684VQgbi1lQozzrwuHMR40AtmNrfzijgbvdLQqh85bCME6IiTrLhb31bDVriLralub8XzOcGpf;
            Boolean var21 = (Boolean)var20.getValue();
            if (var21) {
               EntitySpawnS2CPacket var22 = var38;
               double var43 = var22.getX();
               EntitySpawnS2CPacket var23 = var38;
               double var10001 = var23.getY();
               EntitySpawnS2CPacket var24 = var38;
               double var29 = var24.getZ();
               double var27 = var10001;
               double var25 = var43;
               BlockPos var40 = BlockPos.ofFloored(var25, var27, var29);
               MinecraftClient var44 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
               Runnable var32 = () -> {
                  int var3 = -1432481553;
                  ClientPlayerEntity var2x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Set var10000x = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
                     (LivingEntity)var2x, var3
                  );
                  BlockPos var4x = var40;
                  BlockPos var6x = var4x.down();
                  Set var5x = var10000x;
                  if (var5x.contains(var6x)) {
                     this.m$$IpMMEwDrHJITTcnOtyH5yJPyArcLxNnfZnQLVnBXvLF5kb9XGTE46pjGXbbTQUDhh7O9wdLaUJvH6IaeqPSUNtoMhwcl1ZAq6++;
                  }
               };
               MinecraftClient var31 = var44;
               ((ThreadExecutor)var31).execute(var32);
            }
         }
      }

      MioType0042 var33 = this.m$$qFyqauXWNnxlvN7XvjUP2VWB0Kirms0cHBCFEqbSntFbfYQVOkvvhoDGjrbjfTh7H5OvFS4y1SCMRRHUOLvMjBzKOr6NGa38C;
      Boolean var34 = (Boolean)var33.getValue();
      if (var34) {
         int var37 = -1948162978;
         MioType1552.MioType1554 var36 = var1;
         MioType0977 var35 = this.m$$06gJvguN8rB0gGW2ghgzTeOjv4LpgWsENlLd5eGrWCx8E0uemHn7nTdmnCB2cltpjsBtRdNAzT5kX4gi4xUYtQGMEYbOSTqV8;
         var35.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var36, var37);
      }
   }

   private List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(List var1, BlockPos var2, int var3) {
      FeetPlaceModule var16 = this;
      MioType1253.MioType1254 var4 = var16.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN();
      Block var17 = Blocks.OBSIDIAN;
      BlockState var5 = var17.getDefaultState();
      MioType1253.MioType1254 var18 = var4;
      if (var18.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S()) {
         MioType1253.MioType1254 var19 = var4;
         ItemStack var20 = var19.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV();
         if (var20.getItem() instanceof BlockItem var6) {
            BlockItem var21 = var6;
            Block var22 = var21.getBlock();
            var5 = var22.getDefaultState();
         }
      }

      ArrayList var95 = new ArrayList();
      BlockPos var23 = var2;
      int var24 = ((Vec3i)var23).hashCode();
      Integer var26 = var24;
      List var25 = var1;
      var25.add(var26);
      int var29 = 1357046865;
      int var28 = var3;
      FeetPlaceModule var27 = this;
      List var96 = var27.m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(var28, var29);
      List var30 = var96;
      Iterator var8 = var30.iterator();

      while (true) {
         Iterator var31 = var8;
         if (!var31.hasNext()) {
            return var95;
         }

         Iterator var32 = var8;
         Vec3d var9 = (Vec3d)var32.next();
         Vec3d var33 = var9;
         BlockPos var35 = BlockPos.ofFloored((Position)var33);
         BlockPos var34 = var2;
         BlockPos var10 = var34.add((Vec3i)var35);
         MioType0042 var36 = this.m$$Oz6EoMneKKC359lHwFCiMbgV9k2E9dJo7igqJGiHg4OZkVhFYj9Tg8jTOY64ZXBFyoEojC4BoICAEo1p1c5KGP3TlIVxtbQ2m;
         Boolean var37 = (Boolean)var36.getValue();
         if (var37 && var9.y == MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
            int var40 = 702922079;
            BlockPos var39 = var10;
            FeetPlaceModule var38 = this;
            if (var38.m$$cB1Gyh11cJi9CXBUjwJpJ7yS73YjsNt9xjC5w5N2et17yAM3H00RqFVmrU4a9zdx37l0sIiMGzk4MLs9kqWCcEEJjjZnKemLj(var39, var40)) {
               continue;
            }
         }

         MioType0042 var41 = this.m$$5kUYCJjXjxFaCnsID2QwFOnI5uj4FZLHETWnAMpJ64u6w57DwTEFxvH9Wl3wqnU6BJz53WSHT5wrOUXH8IJSxjTyHSSVVx272;
         Boolean var42 = (Boolean)var41.getValue();
         if (var42) {
            Vec3d var43 = var9;
            double var10000 = var43.getY();
            int var45 = 1836874415;
            FeetPlaceModule var44 = this;
            if (var10000 == var44.m$$GdCoMmcAienExFjp4OIqrliBmG060xAsvZiXEACh7uECHT87ZNsxlC9sm4mpyUa4vjrbCQbuNmzCWxtRrlwaQASlV9rfmK24m(var45)) {
               int var46 = 1061365013;
               if (MioType0342.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk(var46)) {
                  int var47 = -1619642459;
                  if (!MioType0626.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var47)) {
                     continue;
                  }
               }
            }
         }

         BlockPos var50 = BlockPos.ORIGIN;
         ClientWorld var49 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var48 = var5;
         VoxelShape var11 = ((AbstractBlockState)var48).getCollisionShape((BlockView)var49, var50);
         VoxelShape var51 = var11;
         Box var98;
         if (var51.isEmpty()) {
            var98 = new Box(var10);
         } else {
            VoxelShape var52 = var11;
            var98 = var52.getBoundingBox();
            BlockPos var54 = var10;
            Box var53 = var98;
            var98 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var53, var54);
         }

         Box var12 = var98;
         BlockPos var56 = var10;
         FeetPlaceModule var55 = this;
         var55.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var56);
         BlockPos var58 = var10;
         ClientWorld var57 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var59 = ((World)var57).getBlockState(var58);
         boolean var13 = !((AbstractBlockState)var59).isReplaceable();
         int var62 = 324849162;
         BlockPos var61 = var10;
         MioType0406 var60 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
         if (var60.m$$gWLRruIVNX5DdQpgJXT5vDSS1VmYwbmHPWpd5RIjpvBLCywqDnN4wmjglVEnyOvCUp0lUpzmJr2ePJSWuK9sxCt9oTB6utFYr(var61, var62)) {
            var13 = false;
         }

         if (var13) {
            ClientPlayerEntity var63 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var98 = ((Entity)var63).getBoundingBox();
            Box var65 = new Box(var10);
            Box var64 = var98;
            boolean var14 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var64, var65);
            if (!var14) {
               continue;
            }
         }

         ClientWorld var101 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         Predicate<LivingEntity> lambdaLocal69 = var1x -> {
            if (var1x != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
               LivingEntity var2x = var1x;
               Box var4x = ((Entity)var2x).getBoundingBox();
               Box var3x = var12;
               if (!MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x, var4x)) {
                  return false;
               }
            }

            return true;
         };
         Box var68 = var12;
         Class<LivingEntity> var67 = LivingEntity.class;
         ClientWorld var66 = var101;
         List var70 = ((EntityView)var66).getEntitiesByClass(var67, var68, lambdaLocal69);
         if (!var70.isEmpty()) {
            BlockPos var71 = var10;
            int var72 = ((Vec3i)var71).hashCode();
            Integer var74 = var72;
            List var73 = var1;
            if (!var73.contains(var74) && var9.y == var3) {
               int var78 = var3;
               BlockPos var77 = var10;
               List var76 = var1;
               FeetPlaceModule var75 = this;
               List var80 = var75.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var76, var77, var78);
               ArrayList var79 = var95;
               var79.addAll(var80);
               continue;
            }
         }

         if (!var13) {
            int var81 = -561111701;
            boolean var83 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var81);
            BlockPos var82 = var10;
            Direction var97 = MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var82, var83);
            if (var97 == null) {
               MioType0042 var84 = this.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf;
               Boolean var85 = (Boolean)var84.getValue();
               if (!var85) {
                  int var86 = -561111701;
                  boolean var90 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var86);
                  boolean var89 = true;
                  byte var88 = 2;
                  BlockPos var87 = var10;
                  BlockPos var15 = MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var87, var88, var89, var90
                  );
                  if (var15 != null) {
                     BlockPos var92 = var15;
                     ArrayList var91 = var95;
                     var91.add(var92);
                  }
               }
            }

            BlockPos var94 = var10;
            ArrayList var93 = var95;
            var93.add(var94);
         }
      }
   }

   private List m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(int var1, int var2) {
      long var5 = -4616189618054758400L;
      Vec3d var10002 = new Vec3d(-1.0, var1, 0.0);
      long var7 = 4607182418800017408L;
      Vec3d var10003 = new Vec3d(1.0, var1, 0.0);
      double var10007 = var1;
      long var9 = 4607182418800017408L;
      Vec3d var10004 = new Vec3d(0.0, var10007, 1.0);
      double var10008 = var1;
      long var11 = -4616189618054758400L;
      Vec3d var16 = new Vec3d(0.0, var10008, -1.0);
      Vec3d var15 = var10004;
      Vec3d var14 = var10003;
      Vec3d var13 = var10002;
      ArrayList var3 = new ArrayList<>(List.of(var13, var14, var15, var16));
      int var17 = (1961840514 ^ var2 << 3) + 11897074 ^ var2;
      if (this.m$$IpMMEwDrHJITTcnOtyH5yJPyArcLxNnfZnQLVnBXvLF5kb9XGTE46pjGXbbTQUDhh7O9wdLaUJvH6IaeqPSUNtoMhwcl1ZAq6 > Integer.reverse(var17) - protectionSeed) {
         MioType0042 var18 = this.m$$A9HdiVjdg9ekl0hUHUT24DM684VQgbi1lQozzrwuHMR40AtmNrfzijgbvdLQqh85bCME6IiTrLhb31bDVriLralub8XzOcGpf;
         Boolean var19 = (Boolean)var18.getValue();
         if (var19) {
            ArrayList var20 = var3;
            Stream var10000 = var20.stream();
            Function<Vec3d, Vec3d> lambdaLocal22 = var0 -> {
               long var1x = 4607182418800017408L;
               double var8 = 0.0;
               double var6 = 1.0;
               double var4x = 0.0;
               Vec3d var3x = var0;
               return var3x.add(var4x, var6, var8);
            };
            Stream var21 = var10000;
            Stream var23 = var21.map(lambdaLocal22);
            List var4 = var23.toList();
            List var25 = var4;
            ArrayList var24 = var3;
            var24.addAll(var25);
         }
      }

      MioType0042 var26 = this.m$$Oz6EoMneKKC359lHwFCiMbgV9k2E9dJo7igqJGiHg4OZkVhFYj9Tg8jTOY64ZXBFyoEojC4BoICAEo1p1c5KGP3TlIVxtbQ2m;
      Boolean var27 = (Boolean)var26.getValue();
      if (var27) {
         Vec3d var29 = new Vec3d(0.0, var1 - 1, 0.0);
         ArrayList var28 = var3;
         var28.add(var29);
      }

      MioType0042 var30 = this.m$$5kUYCJjXjxFaCnsID2QwFOnI5uj4FZLHETWnAMpJ64u6w57DwTEFxvH9Wl3wqnU6BJz53WSHT5wrOUXH8IJSxjTyHSSVVx272;
      Boolean var31 = (Boolean)var30.getValue();
      if (var31) {
         int var33 = (int)(1831639115L ^ var2 >>> 8);
         FeetPlaceModule var32 = this;
         Vec3d var35 = new Vec3d(
            0.0, var1 + var32.m$$GdCoMmcAienExFjp4OIqrliBmG060xAsvZiXEACh7uECHT87ZNsxlC9sm4mpyUa4vjrbCQbuNmzCWxtRrlwaQASlV9rfmK24m(var33), 0.0
         );
         ArrayList var34 = var3;
         var34.add(var35);
      }

      return var3;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, Set var2) {
      MioType0042 var3 = this.m$$8jHcqftwsFRbziKE9lsqyY9v7U89j6EnMvFhbyRdpbC84pDMRd7eWzzwCzQpA3UFz0YG58PcYCEUEInhW4PSqMkZNmRovytco;
      FeetPlaceModule.MioEnum1218 var4 = (FeetPlaceModule.MioEnum1218)var3.getValue();

      return switch (var4.ordinal()) {
         case 0 -> false;
         case 1 -> {
            int var7 = -1092532782;
            BlockPos var6 = var1;
            FeetPlaceModule var5 = this;
            yield var5.m$$Qn5vdy8a2h7YVHyEyzlGwRzIKJqYSv3ag9UDfGEgb20AGjdqNxpDrSZQqO0BFePtvTuYFfwYZrF2x6CdbMdCS3KzCq9xUz1VW(var6, var7);
         }
         case 2 -> {
            Set var10 = var2;
            BlockPos var9 = var1;
            FeetPlaceModule var8 = this;
            yield var8.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var9, var10);
         }
         case 3 -> {
            int var13 = -1092532782;
            BlockPos var12 = var1;
            FeetPlaceModule var11 = this;
            if (!var11.m$$Qn5vdy8a2h7YVHyEyzlGwRzIKJqYSv3ag9UDfGEgb20AGjdqNxpDrSZQqO0BFePtvTuYFfwYZrF2x6CdbMdCS3KzCq9xUz1VW(var12, var13)) {
               Set var16 = var2;
               BlockPos var15 = var1;
               FeetPlaceModule var14 = this;
               if (!var14.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var15, var16)) {
                  yield false;
               }
            }

            yield true;
         }
         default -> throw new MatchException(null, null);
      };
   }

   private boolean m$$Qn5vdy8a2h7YVHyEyzlGwRzIKJqYSv3ag9UDfGEgb20AGjdqNxpDrSZQqO0BFePtvTuYFfwYZrF2x6CdbMdCS3KzCq9xUz1VW(BlockPos var1, int var2) {
      SpeedMineModule var4 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      if (!var4.isToggled()) {
         return false;
      }

      SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      int var6 = (-518115758 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
      SpeedMineModule var5 = var10000;
      BlockPos var3 = var5.m$$EYqaHxD2cVxaJKtYjW0A5SaIvUIMiFyVYl5WbxMRgDKWxKn4nroK0uDgrzoWRANqRjcN3GrK2tWsgFmEUyQk39moHG1C6gz5r(var6);
      return var3 == null ? false : var3.equals(var1);
   }

   private boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BlockPos var1, Set var2) {
      BlockPos var4 = var1;
      Set var3 = var2;
      return var3.contains(var4);
   }

   private Set m$$Ipx0hNFirqryLhSsayojD6IUS6qRwigrCD5xuMHaZmBAZ1aD4Xg2UaNGjkTpBAJJuU7ISuid4emyChjb33nMIk3C0e4j5Cldq(int var1) {
      HashSet var2 = new HashSet();
      ClientWorld var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var10 = var9.getPlayers();
      Iterator var3 = var10.iterator();

      while (true) {
         Iterator var11 = var3;
         if (!var11.hasNext()) {
            return var2;
         }

         Iterator var12 = var3;
         AbstractClientPlayerEntity var4 = (AbstractClientPlayerEntity)var12.next();
         AbstractClientPlayerEntity var13 = var4;
         if (((LivingEntity)var13).isAlive()
            && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != var4) {
            ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            AbstractClientPlayerEntity var14 = var4;
            float var10000 = ((Entity)var14).distanceTo((Entity)var15);
            int var16 = (((-1138600719 ^ var1 + 2) + 15 >>> 15 | (-1138600719 ^ var1 + 2) + 15 << 17) ^ protectionSeed) - 2;
            if (!(var10000 > Float.intBitsToFloat(var16))) {
               AbstractClientPlayerEntity var18 = var4;
               MioType0973 var17 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               if (!var17.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((PlayerEntity)var18)) {
                  AbstractClientPlayerEntity var19 = var4;
                  Set var20 = MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
                     (LivingEntity)var19
                  );
                  Iterator var5 = var20.iterator();

                  while (true) {
                     Iterator var21 = var5;
                     if (!var21.hasNext()) {
                        break;
                     }

                     Iterator var22 = var5;
                     BlockPos var6 = (BlockPos)var22.next();
                     int var24 = ((-7543562 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-7543562 - (protectionSeed ^ var1) ^ var1 + 31) << 19)
                        ^ -1249316301;
                     BlockPos var23 = var6;
                     if (MioType1312.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(var23, var24)) {
                        MioEnum1356 var25 = MioEnum1356.SURROUND;
                        List var26 = var25.m$$0KrHVg66eZLyT5l5cHBigBePdaOGI2pVk0fgZBJMslVinEfllknKzspW5JLg959n2Rn5KuJEA7VJuxUmyK0vPKw84vpbBKmJb();
                        Iterator var7 = var26.iterator();

                        while (true) {
                           Iterator var27 = var7;
                           if (!var27.hasNext()) {
                              break;
                           }

                           Iterator var28 = var7;
                           Vec3i var8 = (Vec3i)var28.next();
                           Vec3i var30 = var8;
                           BlockPos var29 = var6;
                           BlockPos var32 = var29.add(var30);
                           HashSet var31 = var2;
                           var31.add(var32);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int m$$GdCoMmcAienExFjp4OIqrliBmG060xAsvZiXEACh7uECHT87ZNsxlC9sm4mpyUa4vjrbCQbuNmzCWxtRrlwaQASlV9rfmK24m(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var3 = ((Entity)var2).getHeight();
      return (int)Math.ceil(var3);
   }

   private boolean m$$cB1Gyh11cJi9CXBUjwJpJ7yS73YjsNt9xjC5w5N2et17yAM3H00RqFVmrU4a9zdx37l0sIiMGzk4MLs9kqWCcEEJjjZnKemLj(BlockPos var1, int var2) {
      int var5 = (-36650392 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
      MioType0406 var4 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      BlockPos var3 = var4.m$$u06LaKGuaAeS5jlgmdt0j3EJio5T7pakcGe3t0Uc7ELDsowxbiHsgZx3MTld58BCNMX5LSTrycDizJ51Eg301pXtWNQwi4MT7(var5);
      int var8 = ((-1203050313 + var2 >>> 5 | -1203050313 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
      BlockPos var7 = var1;
      MioType1494 var6 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
      if (var6.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var7, var8)) {
         ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((Entity)var9).isOnGround()) {
            return true;
         }
      }

      int var10 = (1241618270 ^ var2 >>> 4) - 702297972 ^ protectionSeed & var2;
      if (MioType0342.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk(var10)) {
         AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
         int var12 = (696057898 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
         AntiCheatModule var11 = var10000;
         if (!var11.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var12)) {
            return true;
         }
      }

      if (!var1.equals(var3)) {
         SpeedMineModule var22 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var14 = ((988339546 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var2) & 0xFF);
         SpeedMineModule var13 = var22;
         if (var13.m$$q0fWKCj3gzUQosg2XRK0ysoJvxZ4UvAgrPin46NhLly7wWr8PDr5ZeQuY1oq3kLZNecSKsyXzYCC6OvJZpBMDgTEA1EpLdMbm(var14) != null) {
            SpeedMineModule var10001 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            int var15 = -1934898310;
            int var10002 = (Integer.reverseBytes(var15) ^ var2 - 37) + 43 << 16;
            int var16 = -1934898310;
            int var17 = (var10002 | (Integer.reverseBytes(var16) ^ var2 - 37) + 43 >>> 16) ^ -1249316277;
            int var19 = Integer.reverse(var17) - 37;
            SpeedMineModule var18 = var10001;
            MioType0502 var24 = var18.m$$q0fWKCj3gzUQosg2XRK0ysoJvxZ4UvAgrPin46NhLly7wWr8PDr5ZeQuY1oq3kLZNecSKsyXzYCC6OvJZpBMDgTEA1EpLdMbm(var19);
            int var21 = ((-1050709152 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var2) & 0xFF);
            MioType0502 var20 = var24;
            if (var1.equals(var20.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var21))) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private Comparator m$$fMe9PRzLBjXFdy0iBM6axFmJDK9TkaNhZcRET8uLtjsMhRk180yxfaqvCFedifjPc9AN3QMF76k8Lv9AO88H8VAJqiSTkOQ1d(int var1) {
      MioType0265 var10000 = MioClient.m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb;
      int var3 = (-191226917 ^ var1 << 3) + 11897074 ^ var1;
      int var5 = Integer.reverse(var3) - protectionSeed;
      MioType0265 var4 = var10000;
      double var13 = var4.m$$8IuUNBBSbN8SFrmntq7LIcjAGD5lD2MT2K7DzHaDV1BUCts4MfIA8uCcD1rs2PaxqzGVfgJtrm8DunPze6b4Oswhcv2giLaAF(var5);
      long var6 = 4621819117588971520L;
      Comparator var2;
      if (var13 <= 10.0) {
         Function<BlockPos, Float> lambdaLocal8 = var1x -> {
            ClientPlayerEntity var2x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var10001 = ((Entity)var2x).getYaw();
            BlockPos var5x = var1x;
            float var4x = var10001;
            FeetPlaceModule var3x = this;
            float var6x = var3x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4x, var5x);
            return var6x;
         };
         var2 = Comparator.comparing(lambdaLocal8);
      } else {
         Function<BlockPos, Float> lambdaLocal9 = var1x -> {
            int var2x = 267477204;
            float var10001 = MioType0993.m$$GkrXQAJUNOh4WbrpColdAXYN22EqU4vSNzmVUeLXYYfg0KL7BejLlxWTN3bfOKlokpHk3EzQJKySC1CijaKh1oTL8LvA80WLF(var2x);
            int var6x = 483794459;
            BlockPos var5x = var1x;
            float var4x = var10001;
            FeetPlaceModule var3x = this;
            float var7 = var3x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var4x, var5x, var6x);
            return var7;
         };
         var2 = Comparator.comparing(lambdaLocal9);
      }

      Function<BlockPos, Boolean> lambdaLocal10 = var0 -> {
         int var3x = -143650028;
         BlockPos var2x = var0;
         MioType0406 var1x = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
         boolean var4x = var1x.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var2x, var3x);
         return var4x;
      };
      Comparator var14 = Comparator.comparing(lambdaLocal10);
      Comparator var12 = var2;
      Comparator var11 = var14;
      return var11.thenComparing(var12);
   }

   private float m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(float var1, BlockPos var2) {
      BlockPos var3 = var2;
      int var10000 = ((Vec3i)var3).getY();
      int var4 = 1396976350;
      BlockPos var5 = MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var4);
      if (var10000 == ((Vec3i)var5).getY()) {
         int var8 = -213474966;
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         FeetPlaceModule var6 = this;
         if (var6.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e((LivingEntity)var7, var8)) {
            int var9 = 1396976350;
            BlockPos var24 = MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var9);
            BlockPos var10 = var2;
            double var10001 = ((Vec3i)var10).getX();
            BlockPos var11 = var2;
            double var10002 = ((Vec3i)var11).getY();
            BlockPos var12 = var2;
            double var18 = ((Vec3i)var12).getZ();
            double var16 = var10002;
            double var14 = var10001;
            BlockPos var13 = var24;
            return (float)((Vec3i)var13).getSquaredDistance(var14, var16, var18);
         }
      }

      int var23 = 483794459;
      BlockPos var22 = var2;
      float var21 = var1;
      FeetPlaceModule var20 = this;
      return var20.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var21, var22, var23);
   }

   private float m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(float var1, BlockPos var2, int var3) {
      BlockPos var4 = var2;
      Vec3d var10001 = var4.toCenterPos();
      int var6 = (((-834904682 ^ var3 + 12) + 18 >>> 18 | (-834904682 ^ var3 + 12) + 18 << 14) ^ protectionSeed) - 12;
      Vec3d var5 = var10001;
      float var8 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var5, var6)[0];
      float var7 = var1;
      float var10000 = MathHelper.angleBetween(var7, var8);
      BlockPos var9 = var2;
      float var12 = ((Vec3i)var9).getY();
      int var10 = ((-1583640089 + (protectionSeed - var3) >>> 6 | -1583640089 + (protectionSeed - var3) << 26) ^ protectionSeed + var3) - var3;
      int var11 = Integer.reverseBytes(var10) ^ protectionSeed;
      return var10000 + var12 * Float.intBitsToFloat(var11);
   }

   public static boolean m$$oHbqQAiCX9e4SzJ3b8rZc4FkWcs4MrbUSRz4xmWuIpcFkTsdo7QMF5fOn7r9YLLMk9meSqCmkXa5eCteabh1xmi3Z81CTjX4w(int var0) {
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((Entity)var9).isOnGround()) {
         return false;
      }

      int var11 = (
            (((1278757449 ^ protectionSeed + var0) >>> 7 | (1278757449 ^ protectionSeed + var0) << 25) ^ var0) >>> 3
               | (((1278757449 ^ protectionSeed + var0) >>> 7 | (1278757449 ^ protectionSeed + var0) << 25) ^ var0) << 29
         )
         ^ protectionSeed;
      MioType1494 var10 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
      if (var10.m$$e5aD5lPFjoiq4WB5STjPMHgHaYPTo0uXm0vU5KrnkwtPn8ux5MG9Ia4zjM6vRJjZcg61gDVFg5kMSBzs3VPOHA6pHGBNfVKEO(var11)) {
         return false;
      }

      int var13 = (int)(-1432718513L ^ var0 >>> 8);
      ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Set var14 = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8((LivingEntity)var12, var13);
      if (var14.size()
         <= ((-1309976594 - (((protectionSeed ^ var0) & 0xFF) << 2) ^ var0) - (((protectionSeed ^ var0) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var0) & 0xFF)) {
         return false;
      }

      int var15 = (
            (((-1545719369 ^ protectionSeed + var0) >>> 7 | (-1545719369 ^ protectionSeed + var0) << 25) ^ var0) >>> 3
               | (((-1545719369 ^ protectionSeed + var0) >>> 7 | (-1545719369 ^ protectionSeed + var0) << 25) ^ var0) << 29
         )
         ^ protectionSeed;
      if (MioType0340.m$$16IZUxagUgprIIYIOb7fKXUnTdrfbYkUh43bhM3FGUsGzdbQgTpHl1tNl0oPhURC7YEsteJkMTyHlbHhqrJuQryDBe0OgQ0n1(var15)) {
         return false;
      }

      ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var1 = ((Entity)var16).getEntityPos();
      ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var18 = ((Entity)var17).getX();
      double var10002 = Math.floor(var18);
      long var20 = 4602678819172646912L;
      var10002 += 0.5;
      ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10003 = ((Entity)var22).getY();
      ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var24 = ((Entity)var23).getZ();
      double var10004 = Math.floor(var24);
      long var26 = 4602678819172646912L;
      Vec3d var2 = new Vec3d(var10002, var10003, var10004 + 0.5);
      Vec3d var29 = var1;
      Vec3d var28 = var2;
      Vec3d var30 = var28.subtract(var29);
      double var3 = var30.length();
      int var32 = (
            (((-1339974134 ^ protectionSeed + var0) >>> 7 | (-1339974134 ^ protectionSeed + var0) << 25) ^ var0) >>> 3
               | (((-1339974134 ^ protectionSeed + var0) >>> 7 | (-1339974134 ^ protectionSeed + var0) << 25) ^ var0) << 29
         )
         ^ protectionSeed;
      boolean var31 = false;
      double var10000 = MioType0993.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var31, var32);
      long var33 = 4581421828931458171L;
      double var5 = var10000 + 0.02;
      if (var3 > var5) {
         double var7 = var5 / var3;
         Vec3d var36 = var1;
         Vec3d var35 = var2;
         Vec3d var10001 = var35.subtract(var36);
         double var38 = var7;
         Vec3d var37 = var10001;
         Vec3d var41 = var37.multiply(var38);
         Vec3d var40 = var1;
         var2 = var40.add(var41);
      }

      Vec3d var43 = var2;
      ClientPlayerEntity var42 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ((Entity)var42).setPosition(var43);
      Vec3d var45 = var2;
      Vec3d var44 = var1;
      var10000 = var44.distanceTo(var45);
      long var46 = 4576918229304087675L;
      return var10000 <= 0.01;
   }

   private boolean m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(LivingEntity var1, int var2) {
      LivingEntity var7 = var1;
      Set var8 = MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var7);
      Iterator var3 = var8.iterator();

      while (true) {
         Iterator var9 = var3;
         if (!var9.hasNext()) {
            return false;
         }

         Iterator var10 = var3;
         BlockPos var4 = (BlockPos)var10.next();
         BlockPos var12 = var4;
         ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var10000 = ((World)var11).getBlockState(var12);
         BlockPos var15 = BlockPos.ORIGIN;
         ClientWorld var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var13 = var10000;
         VoxelShape var5 = ((AbstractBlockState)var13).getCollisionShape((BlockView)var14, var15);
         VoxelShape var16 = var5;
         if (!var16.isEmpty()) {
            VoxelShape var17 = var5;
            Box var6 = var17.getBoundingBox();
            int var19 = ((71230725 + var2 >>> 15 | 71230725 + var2 << 17) ^ var2 >>> 4) - protectionSeed;
            Box var18 = var6;
            if (!MioType0725.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var18, var19)) {
               return true;
            }
         }
      }
   }

   private void m$$ptUWc8SxvUpRLEwo2wHkkYGrJlIqEw5sZtvsVxMCxULuNMvzl7lI15XJKvRAqW8gzhj22TM5QxyEMA5vGqEgaIQpmZIFEVOzh(int var1) {
      int var6 = (
            (((1612855177 ^ protectionSeed + var1) >>> 7 | (1612855177 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((1612855177 ^ protectionSeed + var1) >>> 7 | (1612855177 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Set var2 = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8((LivingEntity)var5, var6);
      ClientWorld var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var8 = var7.getEntities();
      Iterator var3 = var8.iterator();

      while (true) {
         Iterator var9 = var3;
         if (!var9.hasNext()) {
            return;
         }

         Iterator var10 = var3;
         Entity var4 = (Entity)var10.next();
         if (var4 instanceof EndCrystalEntity) {
            Entity var11 = var4;
            BlockPos var12 = var11.getBlockPos();
            BlockPos var14 = var12.down();
            Set var13 = var2;
            if (var13.contains(var14)) {
               this.m$$IpMMEwDrHJITTcnOtyH5yJPyArcLxNnfZnQLVnBXvLF5kb9XGTE46pjGXbbTQUDhh7O9wdLaUJvH6IaeqPSUNtoMhwcl1ZAq6++;
            }
         }
      }
   }

   @Override
   protected boolean m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ() {
      int var1 = -1555323580;
      if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var1)) {
         MioType0042 var2 = this.m$$ivR2Y1cYR92PAztdZejDLRkSNLPNuhhvZ7GQ9FPMxsnIlV0RfIYqcqlO3W0U0HSeHk6uD8g19CTrid3K7wpnOGjC2ZaR8BHEB;
         Boolean var3 = (Boolean)var2.getValue();
         return var3;
      } else {
         int var5 = 839352280;
         MioType0034 var4 = MioClient.m$$bE0Ydkbh2ZAKIAJYbs1bU8jIILcTOJgFSDjZNPlPptjmv8vvpn5hoUMbVlbHEDv2W1xlHA4AY3KxZd1JsID8pqXo0ZHvUezA6;
         return var4.m$$FOK2RzWlOohlmEKKmtHFl1py0BERy1onKlHfAMOcvKbg6kIHreLyIiktMGtCJbbr1mRskq07WaOhH3CaGjKEiGrPfQWYHH7U1(var5);
      }
   }

   @Override
   protected boolean m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ() {
      MioType0042 var1 = this.m$$ivR2Y1cYR92PAztdZejDLRkSNLPNuhhvZ7GQ9FPMxsnIlV0RfIYqcqlO3W0U0HSeHk6uD8g19CTrid3K7wpnOGjC2ZaR8BHEB;
      Boolean var2 = (Boolean)var1.getValue();
      if (!var2) {
         int var3 = -1555323580;
         if (!MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var3)) {
            return false;
         }
      }

      return true;
   }

   @Override
   protected BlockPos m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO() {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var1)) {
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10000 = ((Entity)var2).getX();
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10001 = ((Entity)var3).getY();
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var9 = ((Entity)var4).getZ();
         double var7 = var10001;
         double var5 = var10000;
         return BlockPos.ofFloored(var5, var7, var9);
      } else {
         return super.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO();
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\t\u00dfNR\u009a\u0003\u00bf\u00df",
         "\u00d6\u00f41#\u00bf\u00f2\u00cc\u00dc\u00b1",
         "`[G\u00c2\u00bb\u0011\u009b\u009d\u00a3{\u0010$!t\u00df\u00d4\u00baU\u00eaC\u00d0%\u00f7\u0088$\u001b\u00c2\u0083\u000fp"
      };
      g = var0;
      String[] var1 = new String[3];
      h = var1;
      long[] var2 = new long[]{
         7073666448258639680L,
         -4598987312715772641L,
         6197020379898560976L,
         -4399753305858712868L,
         -2830008082465186663L,
         -1547030517615232897L,
         -3685502596179357197L,
         3017883598631945225L,
         -670375975205526343L,
         5606783052144251008L,
         -7930189410379656945L,
         -3751772885055318786L,
         -4222178482432183427L,
         7716763364261411078L,
         -6117490332572658638L,
         -2128250532170560111L,
         -4447657469068338293L,
         -7521525109082431636L,
         -1479294978523626060L,
         -4874474640170375852L,
         -7630564844220457097L,
         44706998486393175L,
         8828224451918628529L,
         8625342291833525365L,
         19679850034193946L,
         2664973326505456382L,
         -769390042274283263L,
         -120952580477733011L,
         6150560139375255429L,
         2636747889798073063L,
         -546718637732673555L,
         -3522032231636670788L,
         -5014532701475520196L,
         673591273733643477L,
         2085292228707513676L,
         2938425213798399701L,
         -9201538550627442585L,
         -1406578566075283346L,
         -4014902775333350180L,
         520031179986622992L,
         -939046494390061505L,
         -5010259781796626053L,
         -3951857325689722688L,
         7372677556605615137L,
         -6904319800636232308L,
         8413850818158968592L,
         -4883733309365809357L,
         -6714270729006009968L,
         -7024071336128540638L,
         -713771721008555077L,
         8623616019964277812L,
         -7882152068094763871L,
         7915079591204102594L,
         527610510554438622L,
         3453260133522334296L,
         389696491320674041L,
         8625896245210049581L,
         2521573139275203455L,
         -1157504737569306050L,
         6212523405515989595L,
         1037480769643977342L,
         8928516010706087820L,
         1765976533678120645L,
         787784157445429244L,
         -7446621892684472187L,
         -484515748161214405L,
         -8339328313601247520L,
         2145828615063488654L,
         -4294371883060180175L,
         -4564936882673108442L,
         1938449358772649900L,
         -1740585164189548969L,
         -141688014465820851L,
         981599040379544486L,
         -4344372041296666621L,
         -1972185231598427470L,
         -5831140673437194876L,
         3166464890383960638L,
         46608032600041773L,
         -4198449645032904619L,
         -1772584688544457841L,
         -4551587554001243131L,
         -1402043749446429979L,
         2341036482174159104L,
         3705215839693601277L,
         -2016104120037916311L,
         2684104911637311705L,
         -4684643547744176812L,
         -4906657765697120026L,
         -7316355704226910301L,
         1771884385973044009L,
         5447288332494404537L,
         284587155421735913L,
         1092609754563650058L,
         -1624462792959590080L,
         -2731622913224343045L,
         -1384699836201602466L,
         -4382972537750967180L,
         4321510837475017090L,
         6848960315384331599L,
         -5851608349601035833L,
         -6773321717362513773L,
         -5213848409756282155L,
         949934211817254219L,
         1606720133508690735L,
         -3532737033994285102L,
         -7196322736562300621L,
         -5560236827413772617L,
         6133278685007251945L,
         -298035644896162334L,
         6626957568736513432L,
         -7695611695022742251L,
         -3377419810596717441L,
         3521837703411291485L,
         4107370049021292169L,
         -2109419819606395014L,
         1811384445821772613L,
         7232150658838090605L,
         -2400496875613242294L,
         -5453251807116943168L,
         -5412306623601152298L,
         -5065660609011223931L,
         -1547406890306210081L,
         8186454573802027992L,
         5674659529455772335L,
         668291148478420286L,
         2954620736969950787L,
         3218460240589523394L
      };
      i = var2;
      Integer[] var3 = new Integer[128];
      j = var3;
      long[] var4 = new long[]{
         1774697527645726959L,
         6089081945659145495L,
         4041829875472485331L,
         6438308347273415328L,
         1629602229786551491L,
         3112600559878275429L,
         5207939813937433316L,
         413496738179022491L,
         4668911288767322519L,
         156497934296389680L,
         -1216633113327037119L,
         -1699423078650975918L,
         2391217454730509664L,
         8842552376300016813L,
         6561019899550707175L,
         2548122121472291188L,
         4267427030409552502L,
         402876096572929802L,
         6366618620250104248L,
         5147729045941583319L,
         3158722450755331892L,
         6124182715450824351L,
         6767116449539459497L,
         110620786182222267L,
         2164730547718118527L,
         3281202530723206339L,
         7420115422519032728L,
         8511121945053810409L,
         7234206608601426673L,
         1444599395169832425L,
         5086844813992284495L,
         8562954136411666485L,
         590396197594127008L,
         3921675602014138640L,
         -6403542508190587823L,
         -5401525696530388522L
      };
      o = var4;
      Long[] var5 = new Long[36];
      p = var5;
      Object[] var6 = new Object[]{
         "T>c\u0015%xJ6yZBy[-t\u0000d\u007f",
         ",#.vnZ',?9\u000fT,';c",
         "w}MT\"Dyt\n\\%_4uG\u001d\u001bo-Z2o\u0004YUpRT>B\\`\t\b-zrURM>Rr(\u0001w\u0018SK/\u001aJ3\u007fcT0U\u0007\u0019@pPh\u0007XnQ(s&R\\y&w\u0013YjaPa*o]{3\u007f\u0001mbzVa!|C)6X OyO1j\tei/\u0005t%",
         "\u0014;4vKp\u0014;#*G\u007f\u000ep#4Gj\t\u0001rk\u001e",
         int.class,
         boolean.class,
         ",4:m\u0013\u007f2< \"no2",
         "zE\u0000\u0013t\u0016zE\u0017Ox\u0019`\u000e\u0017Qx\fg\u007fF\u000b!O",
         "j\u0005\u0012sKaj\u0005\u0005/GnpN\u00051G{w?Wd\u0014:",
         "\u0000gGlIP\u0000gP0E_\u001a,P.EJ\u001d]\u0001q\u0017\u0001",
         "-8qU^<-8f\tR37sf\u0017R&0\u00027M\u0006",
         "wR,@F\u001ewR;\u001cJ\u0011m\u0019;\u0002J\u0004jhn]\u0013",
         "4/*b\bU:&mj\u000fNw' +\"v\r\fu;Ym;\u0000lzRY\u0011\u001aF_9|(\f}=\u0013ln:cD+\u000b?\u001f|X/V {ic5o\b\tCC\rc\u000320l\u0012\n?3}Y\u0005q\u000f\u001cp|R} ?BE(M/.o_6I\u0017\u0000`k\u0012s\u0015+p<9V<\u001f|?P",
         "\rQBt\u0015)\rQU(\u0019&\u0017\u001aU6\u00193\u0010k\u0007iHy",
         "4\nf\u0011\b9?\u0005w^d:1\u0007u\u0011H",
         "\u001dTDYta\u0013]\u0003Qsz^\\N\u0010P;\nw\"c-\\'~\u001dRYB\u001e\u0004S]RI?\u0005(me[3\u0006\u0004PR=\b\u0004\u001aSyiI\\.|PJ\u0018R(EM<8_\u0019Egh\u0015d^\\*D2F=RuTCP%\u0006IMER\u000bwXc=D.wS7\u001a_\"XkG!y<_X",
         "(\rdQ`%&\u0004#Yg>k\u0005n\u00189\u0006+P!\u000f}\u001a(.\u001bnH\u00182=-V>?\f\u0005\u0001ZM\u001d}+\u001cUH\"#&)DD~u\u0012\u0012q;#00\u0018ve\u0003\u0016%&tX~)\u0007%_8/w!$UN\u001d\u000f\u0010>\u000e:?s8\u0007sd26^(hQ\u0002u&8uX0\u001fY,d[",
         "TdhncrZm/fdi\u0017lb':Jw[2Y9||k\u007ft9$\u000b3.hFgSq\u0012M\\r\nD\u000eDBmKf5Myt@L\n`cPcq-vPs\u0001ivp>u}mtRkHMU\u00007Kvvb\"sL/cR\u001eFRMpY\u007fECVv9pd{eTn!Jn",
         double.class,
         "5\u0016\f\u0014\u0016Q;\u001fK\u001c\u0011Jv\u001e\u0006]\u0017s\r9\u001a8)v\f&XJ6\u0006\u0002\u001bh\u00155r2\u001bMM\u001bth>n7\u001a\nl\u001bj3Gk?\u0003v\u0000Ns\u0002=\u0010\u001f\u001b\u000f\u0002Ap\n5vn\u001a\u001aK&d\u001c>H\r\n[0$x-\u0011N\f\u0012jJ\u0005M:GL\u00143k-GW07v3\u0011e\u0010\u001e",
         float.class,
         "#F\u0019W)>(I\b\u0018A>&F\u001b",
         "o\u007f\u0007!g\u001eav@)`\u0005,w\rhT90*N\u001bd\u0015zoK\u000fA\u00076S\u0018x_:[(z9i4n.K!>BrV\u0011\u001cl\u001chT\u007f&O\tl{x\u0007J\u000b4}B-_:P\\|te\u0005LPh\u007fB\u0003l^F+D6Z\\P\u0007f5qpg=v3wUF'F2fS\u0010y]",
         "rvr'[b|\u007f5/\\y1~xnwNhV9&y;P~\u0019y^Jpw\r,|5)T8!K\\m$+>\u0007c}`4\u001c{HQu:\rpB]$) pBGW; S^lr\b\rsZZd5r\u007fDNq7\u000bx:-t4\u001c\u0004TkC\u0016&Uk+Fk\u0007~hK*\u0019\u0007s",
         long.class,
         "\t]\u0000R;J\u0002R\u0011\u001d\\H\u0017Y\u0011Vg",
         "(P9_\u000f?(P.\u0003\u000302\u001b.\u001d\u0003%5j|FVa",
         "x+O\u0003BBx+X_NMb`XANXe\u0011\t\u001f\u001b\u0013",
         "\rg3\u000f?>\u0013o)@]\"\u0014r",
         "C-`9bbC-wenmYfw{nx^\u0017##9",
         "G\u0016\u0011MI\u007fI\u001fVENd\u0004\u001e\u001b\u0004OgR\u0004\u0007\u0010\u0012JA;LNe`R\u001fIX\u0014b^K\\cn_P2ziTUI\u001fYYYrh\u0011g\u0017I!I\u001cPJC~[CReb!\u0018\u001e~Ld~\u001b\u0018y\u0014kqz\u001dJSRge;}bKZK&\u000fT\u0012X\u001bJMEZGR\tTlS",
         "X4J\u001d9sF<PRTi^9Y\u001fco];",
         "\u000b2B\t%\u0001\u000b2UU)\u000e\u0011yUK)\u001b\u0016\b\u0004\u0013{",
         ">P4DW:0YsLP!}X>\r\u00068\u0000B_Jd\u0011!X\"\u001aZ65Em`u\u0000\u0014slJm\u0002)bHZ[\u0006?M\u007fDJ\u001ekRldf3!R#^t:#O*\u0019\u000b\u0007`\f\u007fOt7\"S`cm\f>\u0004tqi?\u001aRT`k;\u0019dV}u%\u001eF*xz\u000f M_\u0018\n",
         void.class,
         "\u0007v^r;B\t\u007f\u0019z<YD~T;;gYx\u0015V\u0018},^#h\u0003tY}8q6H?}\u0016t oZ\u007f\tQcU\u0001B3e\u0014\u001fYp4p \u001a=E\u0011e0H\u000ek%{\u0002\u001f\f#:\\\u001ck\u0010%2v'{\u000fA6U(\u001f/^!Jc\u001d'v#lal;e\u0002w\u0006\u001a\u0002#\u0002j\n\t\u00077TK\u001at\tIEq\u0006C\u0003{\u001b~:D\u001fU)N?i\u0018G\u0016+7XXW3N&i\u0004c\u0011o%l)t=naD\u001ef*/'\u001c\u001dp*&\u0005@'P)Ub~\u001e$\u0005v\u0005O\u000f\\#f\u0003u;A\u001dQ1F0`=p\u0003Y9u\u0006le\u001a$Q\u0019R",
         "^7Tjy:^7C6u5D|C(u C\r\u0011s-j",
         "\u0001<Lq29\u0001<[->6\u001bw[3>#\u001c\u0006\nlgb",
         "7t\u0018\u0013\u0016J<{\t\\{J<f\u001d",
         "E\u0018AI{8[\u0010[\u000638A\u001aCA:#\u0001)EM1$L\u0018CM",
         "qwV\u0019<GqwAE0Hk<A[0]lM\u0010\u0004f\u001a",
         "IXRM<\u000bGQ\u0015E;\u0010\nPX\u0004\u0010\u0010ir\u001ad\u00163gm.S\u001d'Gi&\u0014\u001b\u0014sXEk\u0016&@\u000e\u0018X\u0001\u000brN\u0016i\u0013\u0011ae\rU/\tvP\u000ev\u001c5B\u000e\u0016Ve\\el-n\u0019'`o+g,Rr\f\u0014y\u00180JNOG&\u000fiK,\u0017?]h\u000eEK75`Q\u001dF!",
         "NN\u0000?DZNN\u0017cHUT\u0005\u0017}H@StE&\u0010\u0001",
         "\u0007\u0015\u000b\u001aeh\u0007\u0015\u001cFig\u001d^\u001cXir\u001a/M\u0007=1",
         "\u000e6in\b(\u0000?.f\u000f3M>c'4\u001eS2\"U\t+&\u000b\rs* \r?\u0003K.%.\u001f\u0003M1\":a\u000ev \r'\u0002\u0001@\u0010%\u0019=q{%%Zf\u001d;\b20>1:\u0013 \n;\u000247\r2g\f1R\t\u0006=1G7\u001f%$7A\nrZ\u0019=FY\u0004\u0001:qfQ$\t\u001cuo+",
         ")AqC\"z'H6K%ajI{\n\u001e!qk)|\nG\u0002R\u001bL1#&~\u0016i<L0`\u000fO QwE2T\u0019{sLko* 'V;l!A\u0013tiE;s)\u00123M)yp\u0016'\u001f\u0013L\b\u0015+g\u000fxvc\u0014{|M\u0016bnJ3}=n\u0018c~a+E\u001b\u001f\u0004L1h1i\u001b",
         "/MIuC\u0011!D\u000e}D\nlEC<k.q\u0019%^B\u001c\u0010\u0010)]\u001a\u001d,\u007f\u001epDM7\u0011\u0013T}\u001d\u000eD\u0005JN\u0012w@,.P0,D\u0003`\u001e*\u0001G\u0005j\u001fH\tG\u001f|D\u0015\ne)JD\u000bz\u001d\u0016\u007f`K!cPH\u001fN3{PRi\u000ezi\bYx\r\u001a\\\n[OJuD_Nr",
         ">\u0017g^ (>\u0017p\u0002,'$\\p\u001c,2#-\"Btv",
         ")uFK)v\"zW\u0004Nn&fQHk\u007f",
         "\u0017hB\u0000_=\u0019a\u0005\bX&T`HI^\u001f/GT,`\u001a.X\u0016^\u007fj e&\u0001|\u001e\u0010e\u0003YR\u0018J@ #SfNe$'\u000e\u0007\u001d}8\u0014\u0007\u001f C^\u000bRc ?>\u001e|\u001aLdT_o\b>@\u0006\u0019C7\u0012Z69X\".l$^L!\u00189\u0002\u0000z\u0007\u000f9\u0019$~\u001a\u0011o+\u0004Wv\u0017)H9~\u000b\u0019WY\u0003b<\u0013e\u0007\f^;\u000fK5<[\u0016\bY\nYS'HI/<B\u0016\u0014}\r\u001dA\u00139j!\u001c\u0005;\u000ex6]Cc\rn6Ta?7N5'\u0006\u0001\u000e:\u0019\u0004a0\u001fB?\u0014g\n+_\u0001#U9 ~!\u0002g&)k\u001a\u001e\u0001e4O\u0005 ",
         "b5\u001c[kSb5\u000b\u0007g\\x~\u000b\u0019gI\u007f\u000f_A4",
         "8\u0003x!*c6\n?)-x{\u000brh\u001a:\f_\u0015\u000bu:72g\u000eu?3\u000b\u001c).a\u001d5& \tF\u001e\u00079$zT9\u00017x\tAe\u0017\u001c\u0003!`%\u0014=\u001a\u0011G8<&8,]\u001c2\"\u0004!m#,\u0007\u001e9o$\u0011\u0013\u001f*\\62\u001e\u001e\u0015<?R\u0015\u0019v? %e6;N`R\u00136\u0002",
         "_1v-5&_1aq9)Ezao9<B\u000b35mx",
         "*6?[I\u0007$?xSN\u001ci>5\u0012M) :d\u0001t\u0019\u00100d\u0000I\r3\u0012}\u000f\u0014^&8%AH\r=&Uzz\u001dtdDcT\u001fw\u001e%gq\"4&h~\u0019\u0019\u001e>YBM;\f\u0014}dT\u001b\u000bgD[A\u0001?kfXC\"0\u0014P_\u0010^.2[\u0005z^-\u001eg\u0002\u00129\f\u0003hxO",
         " i#q\u0006\u0012.`dy\u0001\tca)8\u0004\u0016\n?<i%\u0012\u007fc?o&\u0011)Ecp\u0001\u001b\u0000c@I')u`FTW;:m\\W\u0003>u|E*$\u00117EG_-\u0016\u0000J~%;\f8\u007fCz)\u0014+:dv8'{z`j\u0018\u00135eLq\u001e\u0013\u0017}cT<3/8|e\u001c*\u001fdlO(",
         "j>@\u000fRvd7\u0007\u0007Um)6JFbW^\u0003\u001c&^[h4^\u0016X[c/\u00058_kq\u0010\t\fcRQ0\u0006\u0010a.V\f,\u0007h,Mc>\u001aoh65Y6h_l=Z(B\u007f44\u001b\u0000BWsl86mo>6\u0004\u0013IJl\u001a (AMw\u001c\u0003\u0017\u0003MU\"$2RUP8)\u000eR",
         "_|\"D`gQueLg|\u001ct(\rzgex{Lj0\u0003qz~_?\\IX]|Ip)hP~D\nk\u007f_em[Q=Y`;~[[K@f\u0003 j\u001a8B[j\\h^da`VZyZ\\{ANdik(?\u0011Q?\u0004WJ\u0018Q9khYeszZTy]|\\\u0006{>O1,_=([pgF]\\dsBbkYg_:\u0007H^^h^KHh^@_U{h}C~\u0006}N@HJjjd\u001aPxQ~JNe|DSdDx=@Wx\u001c:}\u0000m\\\u001b^xwi\u007f\u001bNDA{xDlnpUm|;Ek,;LzmT`Is",
         "\u001bq9o62\u001bq.3:=\u0001:.-:(\u0006K|qjcG",
         "4]@C\u0015\u001b4]W\u001f\u0019\u0014.\u0016W\u0001\u0019\u0001)g\u0006ZHJ",
         ".\t{@6n.\tl\u001c:a4Bl\u0002:t33<_k",
         "R>M\u0016\u0003BY1\\Y\u007f[V1Z\u0015AK",
         "6D3\t\u0014-6D$U\u0018\",\u000f$K\u00187+~u\u0011Ip",
         "\\M,O68\\M;\u0013:7F\u0006;\r:\"AwiSbh",
         "l[\u0015$f,bRR,a7/S\u001fmI+DIw/F\u000el]^{bvi\bi9Y\fw\u0006\n\u0000n\u000fiuY#K\f`G\ty6\u0001d\tj\u000bX\u0000n\fOqY7omX\u001fB(tmq\u0004|\u001bohP=\u007f\rPPc\u0004w;1{i8<\u00019DP\u000fZrDi\u000f1Es2GL>x",
         "'8\u001f=by)1X5ebd0\u0015tAN\u0007\u001ac\u0014_[+\u0014U\u0007?a<\tD\nQe~\fT\u00073G\u001e:{'@c(-FaS`).F\t9U\"ow\u0016}W,%v\u0011xp\u000b*\u0007fIT\u0013\u0014E\"8.>\u0017h9j_\u0001\bd\u0014IY\u000e\u0004p>^|\u00009F\u0005=U\u000eo\u0003 E",
         "05[#\r\u000f><\u001c+\n\u0014s=Qj\u0017\u000f\n1\u0002+\u0007Xl8\u0003\u00192W3\u0000!:\u0011!\u001f`\u00117\u0013,e\"\u00068\b\u00054\u0018D>\rS\u0011\u0012\",-\u000eli\u0013}U*4#%\u000f3\f\u000e)/=\u00142328)\t\u0001\u0004aFv<Wk\u001e3\u007f<Q\u0004! \u0002\u001e\u00125\u001d\u0000:\u00114i2G(\\",
         "u\u0002:k)mu\u0002-7%boI-)%wh8|p}2",
         "\u000by>h\u0002O\u0000v/'hL\u0014z$l",
         "LZ\u0003{\u001f?BSDs\u0018$\u000fR\t2\"hUx|Y\u001a>\u0010v\u001fu,\"v~Zp\f7ST\u0015\u007f9\u001b\u0017h\u0014b>\u0004xNdc%\u001fVxcE,\u0002J~\u0014\\.<fEaB%2\u0018HB$\u0012)YmNoE&r~Ee3hOYUP3!CT{t\u001a`rs\u001ep&>pNFO\"",
         "\u00068d\n\r:\b1#\u0002\n!E0nC,\u001a\u000ed\u001b4\u0000#-18$=e\u001310\u0012]\u0003\u001e1(\r\\\u00042\u001a\u001f\u0006\r:\u001ae\tW\u000e!->'6V\u0004$\r\r(/<\n\u0014y5P\u0019\u0001,:T!e\t\r\u0004S.9$?z\u001f2\u001d\"1#^&l\u001e\r\u0002W\u000e\u0003%\u0013$\f!\u001f\u0019)(W\u0010",
         "\u0010\u0003\u00194(\u0005\u001e\n^</\u001eS\u000b\u0013}3^M\u0013\u000f\f\u0006)?R@) %\u0007V^\u001d5\\\u001f\u0015\u0002(\u0005\u001f\u001fRy`\u0018\u0007\u001f#\\a5\u0007\u00045\u00008\u0006$\u0010\u001e[or\u00120 ^3\u0017:;6Z\u000b\u000b\u0018\u0007U\u000e,/\u001c\u001b\u0000v!0\u0000\u0014\u0002\u0007:\u000b\u0013\u000b#e\t'\u001b-$g\u001d\n9\tSEo7",
         "#b$\u000292=j>MT(%o7\u0000c.&m!",
         "X\u0016\r\u0001\u007f%F\u001e\u0017N\u0012?_\u0007\u001a\u00120$]\u0005",
         "v\u007f2hc8}p#'\u00005hv",
         "}+V$rxs\"\u0011,uc>#\\mr]#%\u001d\u0000QGV\u0003+>JN# 0'\u007frE \u001e\"iU \"\u0001\u0007*o{\u001f;3]%#-<&i G\u0018\u00193yrt6--K%v~2\nUQjx: nAu\u001c>\u0003a%U\u0003)\u001c*']++:(VA8\n!O x~\n<C",
         "\tP)W9\u0007\u0017X3\u0018d\u0006\u0011T>[9!\u0017C:Wz",
         "{P^Xi{eXD\u0017!{\u007fR\\P(`?w]W$zx^F",
         "S\u0001C&pB]\b\u0004.wY\u0010\tIo \u0015m1\u000e\u001eh\u0018t5\u0018\fSF\r\t\u0019\u007f{Bx-\u001c<I]m\u0005\\\tKG]/\u00058OWu :\u0005o\\|0[)uhv\u0007\b\u001c\\kZ#Y\nuXJ\u000e\u00059iIR5'\u0019\\DN\n\u0017$!j\n7?\u001eK\u001av\u0017U\u001e@n\t\u000f\u001a8U",
         "i]T\u001aDzi]CFHus\u0016CXH`tg\u0013\u0001\u001a!",
         "3\u000f",
         "@\u0018E\u0012uhN\u0011\u0002\u001ars\u0003\u0010O[_BG\u0010\u001aHVDh\u0016\u000f)sri\u00188\f.U{J\rH~Ei9\u00058[dH\u00073JE~YI\r>d\u007fN\u000b\u001d=Eqe(&%{mZ\u000e.2{V\u00152Y:n2^\u001f2>W]J\u001f\u0006\u0005E`]N&GKPXH\u0004,UU[\u0015\u0013\u001bj",
         "%7c\b\u0002 +>$\u0000\u0005;f?iA\u0004\u000b~\u001c\u007f\u0013;&\u0007`\u001d\u0002 \u001a2?.*\u0018\u0019,0\u0017U.w*\u0014\u0018V:\u001bp\u0002\n\u0004\u0000\"2;\u0005</\u0004\u0006#\u0002P/\u0004\u0006(z\u0001\u000fxy`\u000f0S+\u0004\u0016\"\u0004\u0011\u0018\u000e\u001b!\\\u001b~2''\u00019\u0000\u0004(\u000f3\u001f'\u00055x?/\u001bq!\u001e\u0010=",
         "a,2\u007f8Xo%uw?C\"$86\u0001t~?VF4tD|\u007f|<\u0004B\u001aw#\u0010e[:_a\u0018Vy?Zx'nG\u0019w[8Xv:vx\u0018c^\frb!Dd\u0019,B=dv\u0019D['}h\u0001EK\u001eCu\u0001+Q\u0016zz%yQ\u0007n?zuY\u001e^K\u001f+%\u0001D[\u0007Syg",
         "jR5[&5h[6Zq\u000b6\u0010xJ=l/p\fu>I\u000bF\tv\u00121ne\u000eO%U\"e8O\rT<V8l\u000euoP\u001eQ\u0005A\u0003G4\u000b\u001ds8S\u001a_(w-~4U56)z(\rwvi@\f\n\u0013s\u001eD/\n\u0003O(V(U!e\u0019x=mvN\u0002\u0001k]7f=M\u0019bLw=\u0003&_rn+R)0wq+Dj[ wh\\TW\"fjVoZ3sb<",
         "$ef=j5ru|Du =d\f5,p*gnzj3M",
         "G+PTIdK9^J\"jI(oY\u001d>B;\r\u0016[}%\u007f\u0015PZ=N(\u0013\u0013B\u0003",
         "7A=H>z?\u0000u\u001f^ ?\u0002NE\":\u0005\u0019J@9(%~?J$3c\u001av\u001c<qY\u0013>Od>$\u0006>Y!A",
         "\u0000|\u0016k:E\b;\bj\nKHo/D[E6~\u0015XlO\u0004 \u001adkS*\u0012*aFT8-Oiw\u0014(\b*xFH\u001c*\u000b{Ce\u000b\u0006\n?kR\u0019\u0011Ky3Q\u000f\u0011B[ok/\u00121<QR[>\u0012[`C#\u0018\u0002]Zw>&5oi|\u001f\u0006\u0014]vu\n=\b;5h.\"6\u00044S\u0000;O4fEZ*s?dT\u0016y\u0017v2LTCH~rVZ(\u001fx1Ndx\t|r\u0010\u000f/\u000f?j.Z>\u0017|6\u001e\b(Mm\n",
         "q\u0005\u001bS\u0007A(\u001d^K;Vy\u0002G]Wd-F\u001c\u0003;Xm\u0019\u0016[\u0006BvD]:PJsOF\u0007JQ.\u0004'QBT%\u001f\u001aKY\tn~BA\u0007Z(\f\u001bYBB\u0014",
         "\u0019;3\u001a<>\u00065c\u0016\\=\u0017#3\f0\u000fAaoV`X\u0017e8Q#%\u0002e.\u0014\\",
         "2^i\u0004u\u001f:\u0019w\u0005E\u0011zM~6\u0000\nk\u0004ERz6\u0016,kQ/0:0PQ\n/\f\b<\b}\t6+hT!%\u0010[i\f<\u0014\u000f\u0001E\u0007~\u0018\u0015YH()\u0019&+^ &$\u0007\u00057:\b\u0005&/k\u001b\u001e-\u0019(V.\b\u0015\n97\u000b\u001e\u0012l\u0011e\f/0m\nW\u00194*(!hk~\u001a,\u00136\u000f7L4Q\fP?\f._g\u00079O6a",
         "*@.\u001b@~&R \u0005+p$CX\u0003O\u0019,Tl\u001bU&1In\u001c+\"2WiY@u4\u0014qg",
         ",\u000f9\u0000r6cXk\t\u0018/ \u000e Yd)&c3Mr7%\u001be]hN",
         "T__k7{R\u0004_m8\u0014\b\u0010OocU?a\u0013?2I\u0002D\u0019\u0017\u001cE,{\ti3W=a\u0005\n1n\u0003V25\u0000tQ\u0007\t6\u0018/#s>-\u0012f\u0001V:9\u0001l-XZ*\u001bpU[;6\u0000N&\u00032\u001b&h\u0000~\u0000\u0013\u0001e-X\t\u0016=m\u0017~\u001e\u000f'e!v\u000en\u001a{4\u0004\u0005o]/\u0003F\u0011l9fU^SVfn\u0015D]=1hV\\c",
         "&\b_/*\u0000dST=n9eUH/n9$VI0(]m\u0000Qr\u0012_g\u0000\r:oG$_KB",
         "ivYJzrae\u001bCxO;vDK\u0018$)|\u0014N%>2!_/s67*D\u0012i-ja%",
         "0\"\u0000p\b0$d\u000203irs6*I\\\u0007\u0016;\u0014uK>c&#It\u00158\u001d%z\\\u000f\u0019Cs~u\u0003c\u0007\u0012u~;\u0001$$w\\\u000f\u000e\u0017&\u000bO\u001a`3$QH:/&\u0015u741>\nWk='9*\bA,\u0006;\nBW\u0015f2(Qe\u001d?@.oHn\u001b\u0007\u0000\u00034\u0001\u001b7I\bb$-C-A4<oy$\tgd \u00041\tq!_",
         "` \u0015qu\u0011>h\u0016u\u001b\u00040}k8$P;n\twb\u0013\\*\u00111cS7}\u0017r{m",
         ";0wB3b\"v/\u0019L\u007f=wNL(m=\u000ba\u001aqw/i.\\2\u0010",
         "=\t>@\u001bGkImD\n>a\u001f+\f0pt\rj`\u000fEINdn7r\u007fRDx0O`l^M;G4}}\u0002\u0000lG~BFU^@\n8N\u000b\u000eovy\u007fQ{f\b\\R\u0011\u0006oC7N\u0000se\u007f=^1\u000eHa6[\u0015\u000ekIvE\u0002fgJXp[z|l6u\u0014[?b;Qk\u0000yW\u007f\u0000[Ro\rn<PP~A=X\u0019\u0006f\u0003\u0007\u0007\u0011F|\rlP\u0017\u0005d3",
         "~\"v\u0019q6j5q\u000b\u0013?>t#?]*,5O\u0000h\u0017o;A8_!s\u001bW?b>M\u0001b4jj\\\"-\u000fA\u0019_\u001diZs\u001e+ga\u0004#1W&P^V8)\u0003}\u001e+1bha\u000f^;^bq>#\u0016@it\u001a#5h)j\rK9k\u0007_TW\"MiZ\u001bvaCd~d\"a.&\"\u0004k4w`\u0013_} `bw\u0016+8\"X(\u001ek\",3\u007f\u0018(:\u0012",
         "\u007f\u000f^my@&\u0017\u001buEWw\b\u0002c)e#LX=y2q\r\u00055$\u000fk\u0016X~E",
         "\u0011,\u0012\u001cu(\u0005;\u0015\u000e\u0017!Qz+!F//k\u0011=q%\u001d5\u001e\u0001v93\u0007.\u0004[>!8K\fj~1\u001d.\u001d[\"\u0005?\u000f\u001e^\u000f\u0012\u0013\u000eZv8\u0000\u0004O\u001c.;\u0016\u0004F>r\u00016\u00075YL8B+\u0016>}):\r\u00068G\u001d'31\nt\u0016\u0006\u0013\u00108k\u001f\u0013(\f^(\u0002772a)9\u0019.KQ{/C?w]&:E8\u000b\u0003n9AVL\u001bo<C=\u001b\u001d,$}",
         "\u0016m;XXdA(0[)yS?0Snm\u0019\u007f<g{_BN\u0002P\u0012!=*!LLcFi`GwSOv=i\u0014Y\u0001)\u000emkV-_\u0010p\u0011X.M\u001b\u000bG&\u0001*`^pr\u0012,k]{z\u0016+\u001d\ff[\u0018k/{\u0010N&k\rNBQ2.\u001eZX~\u001fw,Fig:Tn7LgCzlE\u0015\u007f\u0006bP\fGf\r)4E\u0011~O\u0013iVVcE|0\u000bFeB\u0013",
         "|)%$$\u000eh>\"6F\u0007<\u007f\t\u001c\u0000])\t> \u000b-{\f.\u000b+9+1=>'=-!\u000ef\u001d\u0000k<\u000e#6\\a#\u0005i#\u001dA-<'\u00168r6\n:vR[i\u000e%-<@\b*2: m\u000e8<:\u001bN.\u0012%\u001c\u0019~\"\u001d4x#pb\u0001g)\u000bU>)0\f/U#yY}\fj!z=4Zrc@b(\u0018bi$+~\u0000 S\"6y\u001e{4.$w\u0000\u0010",
         "2)Xp@i{(Xx,qj5Kyka\u0003jLlT1h=J/L\u000f2)Xp@i{(Xx,",
         "E\u0006 c\u001arM\u001a%x\u0019H\u0019F6V|sE T\u007fN\u0012L,W'O.#\u001bzy\u001f5M\u0016^@O\f\u0018\u0000@s@u\u001c)$mb.\u0018\u0006j#x\u0003\u001b\u0000`\"\u001a\u000b\u001b\u001avyG\b9,@yYxA\u0013u]\u0019#?UB\"\u001c1'UXT\\x5\rSE_\u0018\u0000\u000fQr\u0018w\u0018ZDO$v\u0001\u000eb#\u0014$\u0017Ts\u001f\u001f&\u0006\u0018 {Vp\u001eZ\u001a$^0\u0004TqsXs\u001cj",
         "c_r\nDewHu\u0018&l#\tm\u0006AuC}R\u0005dQuxQ)\u001c4V\u007fh\u001exxVIh6yfeIK5X5cov>lYtE,&^b`kx\u0013ZwMEr\u000e\u001bsIY*L[3s}-(^Dw^-8breYr\u001aHCKLJMcX2\u001az\fKg~hEwK3d\u001fh\n^3rZ\u0017I[mw\u0019'\u001bM7f%zMM3pXoM[v\u000f",
         "K\u000e=\u0012I?DPbLp1\u0016Ng\u0011\u001c\u0003B\u0002;KNT\u0019]8\n\u001b3\u0015O6\u0014p",
         "|j\u0018\u0006\u0014|px\u0016\u0018\u007f|p\u0005VEB|ag\u0019\u0003\u0001\u001bo:\u001a\u001d\u0000y |Yz\u000e$#bX\u0018Ab`\u0005VEB|ag\u0019\u0003\u0001\u001b|j\u0018\u0006\u0014|px\u0016\u0018\u007f",
         ".m-=VAz>ph.I:6I+qi<oL\u001crv\u0002:s\u001b@s\u0010.z/rc\u001d\u000fu\n\\v(\u0014N\u000emwx\u001cqgBL\f9m\bLO~4/\u0017qpy\u0014+\u001csL%k\u007f\u0010@\u007f\u001a?(\u000e\u0013T\u000b-j$\u0017\u0013\u000f8P\u001bJ`;.K$BE\u0000\bZ\u001bTU:7fV_\u0010|4k4\u0010V?Sr.\u0016\u00119.jmIWA",
         "IM\u0012\u0017xV\u0017\u0005\u0011\u0013\u0016Q\u0014\u000e\u0001/-D\u000f\u000eVKd\u0012\u0017Ll",
         "M\u001e\u0012D_}@\u000f\u0007L5#\u0006\\-=\u000f~E/\u001d\u0011E;@;8\u0003\t\u0007\u0013L&>d|q\r\u00100Qz@\u0015GFM\u0002\u001a(\u0015\u0018W\u0000t\u00126\rS/s33\u000f\u000b)I\u0019&>o\bw@\u001c\u0001s\u0004cK;\u0007S\nM\u001f=2e\b[3\u001f1N$l\t\u000f7H\u0001M\u0013?6Y\u0007\u001bM$}\u000e<R\bA\u0016Y:\u0011\u0010\u007f",
         ")0gW+M-;l\n*tt>oXZ\u0015l\"UP\\\u0013m3mZ\u0010\u0014-gnWw\u000eu:57{\rwhh\na\u0016*#\t",
         "Bl@!>\u0014\u001c$C%P\u0003\u0019;Bp1\u000e\u0005]O&m\u000f\u0001?\u0000`.hE'Fan\u0003\u0012!\u0005yP",
         "vkIA?b~,W@\u000fl>xV_hu^\fi\\MQh\tjp54K\u000eSGQxK8SoPfx8plq5~\u001eMgEYi4\u0017\u007fwb}\u001aCJswP4IW2sT(\u0011\u0015r3n\f\u0016qwDj/\u0016aKrx(ICaCV=q\u0014JX/kAUbgc\u0019~.1tv,\u0010\u001ecb,=,\u0015uqjjGBs2rTQNbcu7@Qmy\u0012",
         "\u0014/-q|.M9<i>AQ'\bh}=-\"#6z*J.18dA",
         "\n[\u001c*32\u0014VNu\u000e|\u0003^XzIlj\u0001Km|8\u000eH\u001du>\u0002\n[\u001c*32\u0014VNu\u000e",
         "tt\u0016+Z1/(O&\"9xe\u0014!N\u000b*&M\u007f\"=h`O;\u00198j~\u0006F",
         "\u0017P\u001b\u0005`!\u0003G\u001c\u0017\u0002(W\u0006E\u0014}(\nx:\"m59[$F^\u0016<IOICrAd0)n\u0017Bd\u0018&@\")S4Fp\u0012=W0\u0007O\u0011\u0003f\u0013\u0018O\u0003\u0018HO\u0003;2\u0007@A\u0000|\u0012\u0006eF\u0016^\u000f?[.=}\u0000\n\u0010\u0001$x=\u001dx\u0014\u0019:\u001d*J!\tCp6eCxd5C\u0014\u0006\u0005|v\u001cR~",
         "h\u0016S\fv\u007fw\u0018\u0003\u0000\u0016|f\u000eS\u001azN6B\tL\u0016#e\u000e_Ao&b\u0011K}",
         "\u001b<z3C\u000b\u0004,.ey\u0004E{%U7=\u0005;\u00034\u0016> 7\u0003>I#,\u000e\u0017S;(\u000e2*w\u001d\u0010\u0006\u001ezF\u00069Q'\u0014P\u001e\"\u000e\rv~@\u001b\u0013i\u0000e#\u001e*<1r\u001f[\r\b4q@\u0003;\u0006rn@\u0010#/\u0001D;Z\t,\u0005t9*4/\u0007S&\"Yl\u00124\u0012\u001cS\u001a\u0003\u000f@Y\u000b6&>\u0019\u001a\u0006/v\u000fB\u001b\u0011/td\u0015\u001dR7J",
         "00ICU\u007fkd\u001d\u0016XFlvU0J<o8%6X\u0000FkEB\u0017\u000bm6%1H\u001800\u0013\u001fn\u0006B0I\u0001N}b @1\u00126w\u0014\u0019'J'f\u0019E\u001ae\u001fl\u001a:Kv(67 !x\nh4#\u0001h:O\u0017\b\nu}kj% m'h'9\u001az\u001ape>4g\u001eo6'7*}g \u000bAN418I{\u0011<q\"G\u0010F:2:y",
         "S/+\b\bk\u000117\u0005\fU\u0007&3\u000bE\u000e\u0007?KK\u0005+R-7\u0015M(VC",
         "2y0U{0#rj\b\u001e3c.,\u001dy*\u0003Z\u0013\u001e\\\u000e5_\u00102$k\u0016X)\u0005@'\u0016n)-A9%n\n.`j#H7%T\u00064bm=f= L9\bb(\rb3\u0015#,\t~kWcl3Zl3f\u001b7yl#Z-%~3\u0001p\u001c\u000bk\u000bV[\u0007r=;\u0017s8>O\u0004l/ms|g\ff8*:VWd.7<=\u0000bm/\u0002",
         "fD+@\tPwOq\u001dlS7\u0013'\u001a>[@u\u0017\u0010={ES\u0007\u00133oEy\u000e(\u0010J \u0006,ETfuR(E6}U\u0003\u001f(5Pe\u000e,\u00036\\ac\u0011\u0003\u000eqJu2&0IfC2E\u000f\u0006YT\u0001A |UUq7\tp&o('7\rYT\u0007!Pggo\u0007!Qpxx7yWXaMw\u001d\u001e\u000ey\u000fME]H#Q1\u001b\u0015K'?",
         "eq\"j\"Naryo`59g2t-R \u0007FK.w\u00041CH\u0002\u000fa\u0012Dq5k-\u0012rq\u001dj3!rR\u001eK`'To\u0015\u007f\f0~5\rM7$Pa8I\"\t~k%\b&\rb3gHf7F4\u0003M\u00113e4\u0013q'!bk1[\u0016\u000fwSfp\rv!c'X2:S\\\\\u000e&3f07Y p~\u000egO$3 e0Ig+\u001eh$\rb3cpgR$K",
         "y\u0006]\u0015@5p\u0011Y\u0001%a.E[B\u001b@k*i\u0007LMo2\u001b\u0018Akg\u0005ZBG?O+G\u001d\u0018X=\u0011O\u0019NKoRZBxo=$b6^c}\u0019L\u001be\u007fm;VA`Xf\u0005\u001bJoOD,vGa_^\u0013W\u0011iep+\u001bChk9Q\u001f\u0002ux]/\u007f\u0005D8G5\u0019z\u001ejx\u001b\u001c\u001eW<`Y&DX`zU\u0016\u0016N:ki",
         "ZaRFJ\u0005[>\u0016\u0015#]\u001c|'k`\u0002j\"6Hd_P4\fa`{U,)bG\u0001H!QfnbAi\u000eJ`\\p> idSN\u0013\u0003C\u001d[q\u0010\u0013AgIq1\nPfwL\u001b+FIB\t53W@A\bo6EdXpk\"ElZs\u001d\bcY`^\t6}cx\u000f\rP,\u0018VJ\"SHQ\u0000R`i\u0017Y@Hn\u0002@_\u0003PP",
         "f@BK.#\"\u0004\u0000\u0015:\u001b:\u0013E\u00143w\bG\u0000Mk'_\u0015@\u0013ezb\u000f[N.\u001b",
         "y^,)$\"gS~v\u0019htAxnb\u007fSNiyb\u0012\"Qof#vk\u0007w$\u0019)wEg.}`!]%\u0014",
         "\u000e\fH$\u0005\u001f^\u0017\u0003:t\u0003\u0012Yk%?\u0004{(x\u001a\u0014;]([;\u000f!\u0000)\u0002\u0001\u0017\u0003_/B&3\u0014\u0007+k\tD(~\u000bo!\u0017\f\u007f%i'K\u000fs1^\u000e;[sO\t)\u0012/Z\u0004T>\u0011(q2\nu\u001f8Z\u0012C|H6W\u000ev}%'r*`\u0002+\u0016aHk\u0001N!c\u0014\u0002EE]\u0002\u000b\u0003%\f\b[M2~\u001a\u001cLOV7L\u0004\u000eu\u000et\n^P\tP<\tZ>",
         "&\u0001\u000f+\u0014I\u007f\u0019J3(^.\u0006S%DlzB\ns(^8FZ~Z\u0007 \u0003BBM@\u007f\u0013\u000f0\u0014X:\u000b3",
         "\"\u0001\u0015\u000ex-3\u0003P\\\u00013?B\fTm\u0001h\u0002Q\n<VlC\bK=f>URZ\u0001",
         "i:d\f\u0012kfd;R+e4z>\u000fGW`6gQ\u0011\u0000)j=XAxf=oQ+",
         "0MK\u0002^/o\u001eQ\u001b\u0005Ab\u0016E\u00007z3K\u0010xYzn\u001fQ\nZ-{\tCx",
         "5\u007f\u0017:}$1|L??_ii\u0007$r8p\ts\u001bq\u001dT?v\u0018]e1\u001cq!j\u0001}\u001cG!B\u0000c/G\u0002A!0)a?J\u0015\\>KeR'g*e1g#r\u0007K;zbv\u0003Wc8\"69sd\\'A=PdL\u001bw/W;n1F\u0001B\u00039\u001a]x\u00143x2b4f\f\u0003c=;\u00130\u007f=u8\u0017^=\"h=\u0017no42,+ey't{@2\u007fdlE",
         "m.]\u001a\u0002Ps-E\u001c`R'cT5\u001b\fV\u0012\\;)E@0@\u0017Prj0a%\u001a|t\u0011A\u0011\u0004P:\u0002\u007f,\u001arlq\fJ!RV(_2[lS\u0012@\u0011_fo2]\u0007/O6\u007fyO\u001f~w4G5+x7\u0014E\n.Oe%X\u0017.uO\fq)\u0002y:3eE\u0003EZ\u0015\ru[Ms7\u0003\u001e\fK0/=N\u000eMyuY\u0007XU;O[\rX\ts2CN\u0007O\u000b",
         "t2SpFjk<\u0003|&iz*SfJ[-m\b8\u0016\f|/T0G1f4\t{&",
         "-)x(\u0013Q9>\u007f:qXm\u007fD3LC-\"-<K]~\u0002C\u0015\u0000p0!y\u001a\u000eg3\u0012^\u0017\bl\u001a-&<\u001e\f\u001c\u001fs\u001a<R+i%\u001c>_-*[%\tq;\bO\f\bzy\u0019S8)A?\u000f`\u0004?S>\u0002O/?\u00071mV9\u001bx-\u0018Fn2O\n*,%,Ox\rBUO@%+!e\u001dV\u007f:\u001dn\u001fG3iy'I_qS&/\tE\u007f8q)J]A",
         "\tkK.\u000b\u0006\u0005yE0`\u001a\u0017~\u0019;\u0005aRk\u0015*\u001a\u000e\u000b}\u00042Xa",
         "n%)a\u000e\u0001*ak?\u001a92v.>\u0013U\u0000\"kgK\u0004Wp+9EXjj0d\u000e9",
         "G\u0010D\u000b\t\u000eX\u001e\u0014\u0007i\rI\bD\u001d\u0005?\u001dK\u001aJShINO@\u0016\u0015\\NY\u0005i",
         "1#EEX;/ ]C:9{nZQWc\u001c\u0002TsT?.#\u0019Rx\u00021{ish:3)\u001aCA\f72[hzl\u0014zjjF\u0006\u0019\u0010NUV?+,xcq\u0005\u000e%^wpbg\u0005nDa\u0004\u00179Tg|\u0019-%bJ\\\u00164/~Cu\u0011\u0018x\u007f[}\u0011&0ECt<>,O*\u00012-0\u001fNHd5r%\u0011@$/|NFFg7B",
         "+cce\b\u001fr{&}4\b#d?kX:w e14\b5$60FQ-a.\f_\u0014))>1E\u000ftb_",
         "2o[:}]v+\u0019dien<\\e`\t\\h\u0019<8[\u000b:Yb6\u00046 B?}e",
         "~qmNv\u001aa\u007f=B\u0016\u0019pimXz+')=\u0005&|&ouG(\u0017qi6_\u0016",
         "S_P=&\u0002\u0011S@(D\b\u0001\u0012_4(:UW\u0007lDW\u0002\u0012So=R\u0005\rGS",
         "Oj\u0015\u000f&\u000ePdE\u0003F\rAr\u0015\u0019*?\u00175HAzhIuI\u0017z\u001a\u0010m\f\u000fF\u000eT6K\u0006;\u0016\u0017i\r~",
         "G\u0010\\\b\u0011YS\u0007[\u001asP\u0007Fv\u00198Rn\u000fR<\u0012XM'I;\u0011M\u0017-x\f\tQJ \\:K\u000b\u0013\u001ap\u000e\rgJ:t<8U\u0014\u0017t>3i\u001bUk3\bEO!\b\u000e\u0016\tN\u0012H(\u001a\tU\bC\u001f8lA\u0017\u007f\u0010\u0001~t\u001aE/\tQT\u0003`<(Qu[C\u001b\u0016v\u0011V\\uH[Q\u0018\u0003\u0011\u0001\rIZ9N\u001dOYP]\u0007KW\u001bj",
         "9\u001f\u0015\u0003v\u0018k\tO\u0012JMj\u001e\u0011\u001c&\u007f>ZKEr(<\f\u000b\tpLuZ\u0013KJ",
         "V\u0014\u001a\rd|I\u001aJ\u0001\u0004\u007fX\f\u001a\u001bhM\nKCL5\u001aP\u000bF\u00158h\t\u0013\u0003\r\u0004",
         "<\u0006\tQtHe\u0002\u0006W\rIl\u001b\u0005Ja{=ZY\u00121,:\u001d\u001dU3Gm\u001b^M\r",
         "<\u001a\u001e0-V4V\u0007<UW)J\u0007\u0011.\tX;\u000f\u001f\u001c@N\u0019\u00133ewd\u00192\u0001/yz8\u001251U4+,\b/wbX_n\u0014WX\u0001\f\u0016ni];\u00135jca\u001b\u000e#\u001aJ8V*k*{y\u001d\u0014\u0011\u001e}9=\u0016.\u001bJk\f\u000b3\u001bpA%\"\r7|4\u001a6a6@T<^Qo\\y\nR(j[f\u001enj;Hw\\\n#mP5fU+-J;\r\u0002-nR\u0005",
         "3M#\u0010\u001a\u000e;\r3\u0010}\t,\t,\u0007\u0011;|JwQ}\u001c~\fq\u0019\u0006\r|I#`\u0010V*O3\u001d\u0005V<\nL",
         "\u0016-Q?c\u0018B~\fj\u001b$=k9\u0005z\u001d\u0016pU\u000e&O\u0007S7\u0010$/ t\f/~NDS\u000f&jN SR4R-\bM8id/0^\u0001?f\u0012;-\u0002hU\u001b7t'.W\f |5\bC\r&CY\u001e_\u00139,\n.i\u0018EP\u000f\tK0\u0017*9\u000f[\u001d3T\u0018m[\u0006\u0019_(T{KGt\b3a\u0013\u001a/hou\f\u000b)\f&#\u0014I\u0013",
         "l\u0018<\u0006?c%Me@\u000ef0_`\u001fbT`\u0013:I\u000e93_lDw<4@xx",
         "8GT\u0015=\u0005,PS\u0007_\fx\u0011_-2X\fgC,\u0015\u000b\u0004s]\u0019g\b\u001ex\u000f\u0001/'1\u007f}+n57Tw\b\r\u0002\u000epmX\"-(_J-?37\u0004\u0001P.\u0019:TH\u0016\u0014'9QP\u0006=1?\fx.d0\u0011s\u000eV<Y\u0010C\u0000!\u0018Yd}\u00016\u0016+-\\j4<.\r\u0004]hd\u0007.O\u000b\f-Q6\r1Q3\u00182QX\u0007>\ndF1",
         "\u001dPgR1^J\u0015lQ@CX\u0002V{}t$J|f|x\u0012~oop\\EK\\W|{\u001d|a[\f|.^aG\f@6tIB.]KCa{9H\u0010\u007f3E&}J~mc\u001a\\\u001b\u0012SB\u0012h\u001aN@\u0000\u0018\u001b\u0018\u0010G_}x$dtR m2Ctr:b/INs)\u0016\u001e~l={H\u000e\\6Y2\u001e\u0016\u001e\f\u0006:^\f\u0010gQ<\u001d\u0014.",
         "\u001fZE/`FML\u001f>\\\u0013L[A00!\u0018\u001f\u0019h`v\u001fZE/`FML\u001f>\\",
         "\u0000\u0010\"ZA8GF%@\u001c_\\\f2\u001c`%\u007fa#|p2z\\ZaX\u0015EZr{\u0019<\t\u0018\\y\u0018;y\u001a}N]&T^pkn.EK`CRbfYWFMfp]!l~\u0001KnE\u001eOgp\u001eD@{#\u0007\\n[}bXeqfh\u0012@mnJ\u001a.hm#GaeYPdx\"dWZl\u001dF-\u0001B.'\u001boUM&\u001eY4^_b'",
         "3pCU\r`o~\u0016XZ\u0019om\u000btDG1(GU\u0001 7.@]^VK;DxLKn\u001de[pGi\u0019M[b(r3VXlC3yY{C)0(cS~@ay\u001a\u0003S^N\u0018dPxeS(}sB(R\n\u001fX{cM\"DEV\u007fG\u0019Mr\u0006aD3BcXx33vu< c\u007fLUV~d8I[<",
         "V \u000b?4'\u0006;@!E;Ju\u001e\u0006\u000b\">bN=(\"4\u001f\u001d:\u001d!\u001b\u0014:\u001d\u000e8\"iI5\u00073+\u0001,.\u00157\u001c:\u0010\u000ft3\\7\r:>d;\u0019)\u00037\u001fY55>z\u0013!i@\u0011 \u000f9&\r\u001c\u0005\u0013\u0019>I\"\u00145X\u001a\u0017\u0005\u0017\u0010\u000f\u00144<\u0015\u0018\r\u0007I,\u001f1\\\u00036^~0\u001c+K:7f\u0004iq`8:\u001eeA2.`\u000fY",
         "[\n\u0005VQq\t\u001c_Gm$\b\u000b\u0001I\u0001\u0016\\O[\u0010QA^\u0019\u001b\\W%\u0017O\u0003\u001em",
         "\u0004K;IDhRF)\u001fS\u0001AG'IcfX_#UIgR'sCYgQN%NK1F'sCYgQN%NK1F'",
         "\u001ek\u0007\nR\u0002\n|\u0000\u00180\u000b^=>7a\u0005 ,\u0004+V\u000f\u0012r\u000b\u0017Q\u0013<@;\u0012|\u0014.\u007f^\u001aMT>Z;\u000b|\b\nx\u001a\by%\u001dT\u001bLQ\u0012\u000fCZ\n\t\u0011\u0019CS(U+9@ Ok\u0012Ml\u0003(Z\u00035J\u0013.`7(t$\u001cS<\tT\u0005.L5\u001co\u0019H\u000f(8p'wR\u0001Mm\t\u0010^\u0013CsbIM\n\n-R\u001b[P\u001b\u0011Y\u0019J\u001cHu\u0010OR^rs\rHL\u0005\u0015\u007f\u001fFRn",
         "~\u0007\tkdGr\u0015\u0007u\u000fA`\u0005L~sGfh_jeYe\u0010\tz\u007f ",
         "2\u0001J6\u0015n6\u0002\u00113W\u0015l];4\u0002\u007foVvi\u0005oy\u0001\u0012 Sw;;\u0010*S+sF\bi\fm\u000b",
         "g[eZ2G%\u0000nHv~;G%^J\u0005e6TVD7, vJhN\u001b\nvkZ\u0004\u0015\u0014WKn\u001a9ZDuS\u0004\u001b\f7\u00065?;6nUME\u00053TJnA\u000f\u000ftWx1&V9s0\u0001\u0017\u0017rMJ5\u0011WROu0&\u0005cRh0\u001c/J{V\u001c\u0010Zuo:\u001d,:S\u0007\n\u001ecUnWm\u0004;\b571\u0010$\u00193SxF<[\t\fp\u0006&Ub[vE>k",
         "p\u000ewR\u001e6o\u0000'^~5~\u0016wD\u0012\u0007.U)\u001e~ki\u0012o\u001d\u0015<oQw#",
         "\u001f]f\u0018i,\u0013Oh\u0006\u00020\u001aH%d;'\fT5\rm*\u001e\u0002\"dd3E\f!\u0019|p\u001aJY",
         "\\>\no\u0001\u000fB=\u0012ic\r\u0016s\u0010q\u0004\u0014v\u0007/r!0@\u0002,^YUc\u0005\u0015i=\u0019c3\u0015A<\u0007P36B\u001dTV\u0015\u000bI)8A?QQ\u001b\u0003U\u0011\u0005d\u001f\u0016x?\u000fy^\u0012|#W;\u001eRF\u0007P_\u001b%B$PO'\u0013P#\u000fm\r\"~67:&9\u0007`\u0007{\u000e\u0006K\u00128\u0000]\u0015^'V0\u000f\u0003\u00046jf\u001bP\u0004'\u0017~X\u000fB_",
         "Z1\rmS#\b'W|ov\t0\tr\u0003D]tQ%V\u0013\u001dsW-\u0006l\u0015+Xoo-\u0019(\u0011)_\u007f\u000fr\u0000\u0015",
         "\fF\u000b)\u000f-U^N13:\u0004AW'_\bP\u0005\f{34\u0010Z\u0006!\u000e.\u000b\u0007M@",
         "\u000e\u0010A\u0004rx\u000b\u0012_M\u000f&\u0002\u0011XXc\u0014^P\u0006\u0003\u000f~\u000e\u0001DFk'\n\u000eB?",
         "$+FkKO}3\u0003swX,,\u001ae\u001bjxh@8wX:l\u0013>\u0005\u0001\")\u000b\u0002\u001cD&a\u001b?\u0006_{*z",
         "Xb\\xiQ\\a\u0007}+*\u0004tLl*s!d$'wL\f)Qezs\u000e\u0004\u001a~Hm\u00104\"ZTU\"\u00138^VE<)PDVl!\u0014\u0018~.{%`:#N[;9\u001cQEC[\t\u0019YL\u001b#\u0004[,s\u0012\u0000=\u001c iP\u0004bZPsm\u000b\u0004\u0011-qc=\u0005Y~lG]\u0014/g\u0017\u0013Z`\u000e`e\u001b\u000bh_-\u0017\u0011\u000f\"\u0012&sXY:P\u001cqRYf\u0018ai\u0011\u0006 `",
         "\u0016<&\u0010\u001cr\u0015k3\u0006\u000e\u0000D`$\u0006:;\u0016;q~\b{\u0013n}\fQcVvA",
         "fj6c\u001d\u00184|lr!H1l2PFD5\u0017iu[Zbs #C\u0018X",
         "#n\u001d#tjqxG2H?po\u0019<$\r!-DfxZxhE2t(!p\u0000*H",
         "\u0003\u0011\u000bHDPQ\u0007QYx\u0005P\u0010\u000fW\u00147\u0001TW\u0000A`V\u0015\b\u0001\u0019]L\u000eUJx\u000bD\u000b^QE\u0011_V\u00150\u0013\u0019Z]\u000e\r\t\u0002\u0007\u0016o[\u0001\u0007\f\rRA\u001aZGl",
         "}-^Z}\u001d%i\r\tiw)`X\u000fl\u000b)\u0010\fYh\u0018-aHZ/Lu\u0010S\u001c)I<mK_v\u000fD",
         "U9JCI\u0010\\zPH)\u0010_'WC@\u0013%pX_[MA9\u000eG\u0019w",
         "u0J}\u001e*,(\u000fe\"=}7\u0016sN\u000f)sL-\"3i,Gu\u001f)rq\f\u0014G#,\"Jf\u001e;i:v",
         "ON\u007f8|}\rBo-\u001ew\u001d\u0003p1rEIF)n\u001e)\n\u0007hhu~\fDpV",
         "O4\u001bi2H\u0019$\u0001\u0010+Y]\u000f\u001c`70\u001d3\thu[J5JpK",
         "C\t\u0013V*>\u0011\u001fIG\u0016k\u0010\b\u0017IzYDLM\u0010-\u000eF\u001a\r\\,j\u000fL\u0015\u001e\u0016",
         "[F\u001d'GCY^Cz\u0011/\u0007JQ+MC5\u001e\u0010p\u0017\u0011bJ\u0017 \u0010P\u001f_\u00176U/\u000f\u001dFqUR\u001a\u001dP4*BXL\u00174WWXZRK",
         "\u001d\tV9bi\t\u001eQ+\u0000`]_K8]Z\u001aCh4~X\t)w\t\u007fbK\fs'cT>\tq A|<\f\u000e?Ry\u000f\bm4EN\u0001.w9F@\u000f\u0001W{dDHNc\u0006C{+:J\u001b0j\u0003\u0013Q~:Y4Nj4qH4:\u000e:O|<\u001cZ\u0005Y}\u0014!r\nM[6\u0001SD;k\u000b\u0001\t r=\u0013C3\"x=O\u000bN:;b\ts",
         "6)b\u0012\u0019\u0006>e{\u001ea\u0007#yN30\t]ht/\u0007\u0003o6{\u0013\u0000\u001fA\u0004K\u0016-\u0018S;.\u001e\u001cXC\u001eK\u000f-\u0004w<j\f()`\u0010kH\u0000\u001er\u0007*\u000eX\u001dd\u0007#,\u0004'D\u0004PK:\u001e0(s,\u000b\u000fH\u000ec*1;U0T\u0018\u00020t\u0010u*\u001d9a+iL^$E4Ws[\fs9.\n^\u000bl-\u0012M\u001c\u0006wi\"\u001f\n\\fU(\u001d\u001d\u000e3,-\u001a\u0002\u001a\u000f",
         "2\t*|\u0005H;\u001e.h`\u001ceJ>L$#3\u001b\u0010M&)t*=J\u0018\u0016\u000b6\r.\u001e5\u0012=hM\u0005(6\f4S8&1\nlI!\u001b1\u0018\u001bW+\b6\u001f\u001du&E6\u00033|\u0004'\u0004\u0000 T\u001e2\u0014\u001eiw=\u0001;\u0003\u0013iZ\u0014\u0011$\nL\u001d:x\u001d!X\u001cH.:\u001b-\u001d\u0005\u00077+\u0013^\u0004-\u001em#\f\u0012w\u000fQ(\u000e\u0003;\\5aX\u001byfji\u0018\u0001w\r=o[\u0019I",
         "Cj\u001b\"sKJ}\u001f6\u0016\u001f\u0014)[\u0016J&U_\u0002\u000eR\u001b\u0001^\u0002\u0015.\n`\u007fX1G>wD\"uP\bI9;,*#jD\"5tAgA\u0006\u0017-Ai5\u00053Q+\\b\f6f3]`+\r,\u0004j@\u001fpV<U`\u001c\u0012J I|]\u0016_+Wf\u0012w_3x}\u001dpg\u0011]f\u0018M(\u0007\\}\\}z\u0011\u0006l`vx\u0000J?\u0004?.\u0018\b\u0005[7n\u0002\u0006n\f1-\u001a8",
         "iP\u0018n.4 ZPy^3|\u0017\u0000w2\u0001.ZX!^*\u007fT\u0012\u007f`3i\u0005\u001d\u0010",
         ".<\u000f-5@12_!UC $\u000f;9qwcTfl&&!\bm4\u001b<:U&U",
         "jW[V9w~@\\D[~*\u0001DZ<gJu{Y\u0019C|pxua&_wAB\u0005j_AAj\u0004tlAbi%'jg_b\u0011K}M\u0005z#picQO'eDM[Rfa@Q\u0003\u0010&!zu\u0004t#V~V\u0004d\u001f`lQ[F5QBDc\u0011\u001eJ;\u0012SP6uw`l+efbU\u0002\u001b7p8D>\u0017je>CBI\"f:-\u0005Q#c8FRW`{\u0006",
         "\brE6\u001apN;\u00107\u0019\u0000Tg\u0003d?zq\u0015@bBmc\u000f^\u0000Ad\f o\u0016\u001do{&w0\u0015G~\n\u0015$\"c\t%@\u000e6Bt0K\u0002\u001df|%K8\u001ffr9T$#=s\u000f@mA1Wqu:ACL\tb\u0015C^s6_\u0001\u0019qrsQ\u0004?\u007f\u0001wQ$\u0016Jr.m6|b^tS7\u001bnLzM\\",
         "POkHR\\\u0011P*O\u000e;\f\u0007{R_y2G\u000bq#K\rb7~Wj\u0012b\u0014T%\u000b f:|2x\u0018[4\\?u\u0004k\u0012|\u0016{\u0014z9\u000f\u0012_\u0019V\u0019p-D\u0012\u001a\u0006`\u000bt#f\u0018`\u0011v\u0018E\u0019j\u001d]\u0003R\u0015\r#t\f[\u0016W3_1\u00134\u0001\bq)f\u0014s\u0010r\u0018Dk\bo\u0000\u0007Q%\u000b\u000bIQIg1TA\u0011SiZ\u0003GRKW",
         "VyR,\u007fhRt\rr.\u0003\n5\u001d#\u000e~2_{Y\u0014i))j]5f\teH,\u000bB\u0004{x\\\u0003>\u000bU\u000bV\u00139,&}a\u000fj#G\bY\u0012H\u0013b\rV!B&)LX$OVcJ)\u0017j\u001f`C\\\u0011m\u0000[Mi*3#dWK=nQs\rT4|\u000frO) b+px]O8\u0001cC)+qW{\u0001\u0013$z\b(P.>aUc1",
         "I\u000b4\u0017\u001eSE\u0019:\tuNF\u0001l\u0015\u0018uEdqZ\u001fHB\u0001`W\t\n+_q\u0013\r\n@\bwP\u00154",
         "&j\u0007\u0003W\u0012<t\\\u00030Ft\"!lIJ\u0018~ \u0007[}(g.~Lr:QTt\rx1O\u0012`qf9@\u001dcaGeQ\u0006Muy7B/b@`>2\nGW``s RJQ?Q6tvZ\u0002l\u0007{\u000bl\"MVAoX7@\tpmR\u0001mW\fUD\u0018AUv\u000eL*3\u0016=\u000bM\"|VYB\u001b:>l\u0003MG 2\\Q[\u001d1\u000e",
         "\u0018SR\u0003$NHH\u0019\u001dUR\u0004\u0006D\b7nQaY\u0019-h\u0016Sr\u0012\rj\u0019\u0016U\u000eiMfgd&\u001bvqzf[2Z\u0019Jt\u001b(TBrK<\fuzDh>6\rCg\u0019\r*\u000feUd9\u0018vDsX3\u0012}H\u0010q<<z\u0019XqS\r\u0007ouv\u001a>\u0006I{u/0\nYJKbnYRX\u0012\u0006'\u000fJ\u001a(Y/OP\u0014C\u000e)\fH*",
         "c<\u001dYh\u0014o.\u0013G\u0003\u0018f5^Lb\u0015zSS\u001a>\u0014~1\u001c\\}s:)Z]=\u0018m/\u0019E\u0003",
         "%\u0004\u0006sU7-H\u001f\u007f-60T*R|8NE\u0010NK2|\u001b\u001frL.R)/wa)@\u0016J\u007fPiP3/na5d\u0011\u000emd\u0018s=\u000f)L/a*No\u0014,w*GMH\u0016W)4*v/#\u0005\u0017MG>[#\u0007K}\nF\u001d0yN\u0001g=\u0011KQ\br\u0006\r-\u0012\u0015V\u00193\u0012\u0017=`\u0014Jk\u0012:\u007f\u0000v(C/pD\u000f-D0dxMhU+\"\u0013\u001an\u00163\u001c",
         "@0\u0002vw\u0011On](N\u001f\u001dpXu\"-@7\u0002*ND\rh@.~\u0016\u001b2Q\u0012s\u001b\u001cpAv*\u001f\u0013v8",
         ">\u0013\u0019>\u001eW3\u0012N6%\u000f:~\u0012hJ\n,Nu<_\u00169\u001c\u001ekYU!\"",
         "\u0006\u000fW{y#\u0012\u0018Pi\u001b*FYUFq63<SMK~\u0007IitYt\u0000EHTps$\u0016mm`s/\u000fX[@\u0015\u0018IBcD2+\rYHx\u0013\u0011\u0019U9B\n$H\\A}p\u0010DcB_\n\tDWk@6!\u0010QVrr\u0007>Nkr%\nLBczt8E\u000bMG-:IM\u0006 !\u0010\u0007\bbiw\bE2=a7\u0012KYjgt\nu",
         "\u0016`T[yY\f~\u000f[\u001e\rD(F]p7+O]^q\u001a5]X\u001eqR8^|]o\u0013\u000fFA\u0015LT5zv\nd0\tb\u0003[X\b,`NZa7\u00124g)dU:if\u0018OQ\u000f}\u0004\u0006Z:.iT>]\u0013\u0019TM4U#VCA'L\u0010\"As\nB%!=r\u001dZ\u0004-nZe%\u0006\u0012v\u0005\u0001lP\n4?\\uX\u0007\u007f\u0000[e\u0004P:?",
         "iQ&3\u000bi-\u0015dm\u001fQ5\u0002!l\u0016=\u0007Vd5O`PVbc\u0000=hQ-~\rlP",
         ")\u0003\u000e\u001d\nf=\u0014\t\u000fhoiU\u0000*QE4\u0019RY\u0003H$H 0\"W'\u0006)\u0018*54\"T[9h>?\u0017Q\u0018h\u000eD\u0014].0(\u0005R_\u0019C\u0000B+XPP<75\u0005\u0012Wy\u0010Z\u0012\u0004z~F\u000fX\u0013K$<$\u0012\u000b6\u0000=\u0010Q\u000bs\u001a2\u0000-%H'\u001b9\u0006+g =\t`Vw!\u0001WP\u0004a{\u0010k[\u0006p7C\u000f\u0012PhuyP\u001a\u0010r{\u0012\u0007\u001cSjE",
         "jI\u0004\u00066\u001e~^\u0003\u0014T\u0017*\u001f\u0011F\r2:wZ\u001b2\u001fw\u0002\u0018\u0016\r\u001dZI\u0003$\u0013\u0003jq'8+1Mk#:;/w\u00039:\u00122JK\u0003B\u00056>i^\"%(gO,)=HWJ$ e0Z\bQ\u001fl\u0013cO]\u0005.\u0017<\t-\u001f\u0013\u0018ZBP\u001d\u001d.[\n\u0003\u00009NJ|\u001a{9Hm\t\u001e\u0006,H{LaE)\u0016~\u000fQ\u0017?Lo3Z\u0015.\u0000<W\u0013C6B\u0006^[\u0010n\r{K[\u0006+r",
         "\u001f?n\u0002xa\u00012<]E+\u0012 :E><\u007fe9E7k\u001b,o]uQD0-M\u007f5\rf5\u000fE",
         "\u0019Y\u001aeLs\u001eIF2\tLE\u001e\u0006p{\u0017bxSWjs\u001aT\u0010RU\u0010Z`T;k6Z\u0003hez/CRHiv\u0006\u001eTl2\r=f[{Sq\u0015n\u007fnPV3XKHeG)IcvH\u000e\fBIfwt\u0015yKEG\u0007\u0000\u0018\\Q0w\u000bqy`QI-qB{h~\u000b[TZS7wNHX0S>\u0018P\u001a\n\t1DJ\u0016:['\u001e[*",
         "@\u0013W\u0019yOHR\u001fN\u0019\nGH\u0013\u0018^\u001a.AT\u001e#\u000bSTT\bft@\u0013W\u0019yOHR\u001fN\u0019",
         "\u0010\u0017\u001b<\u0017:\u0018W\u000b<p=\u000fS\u0014+\u001c\u000f_\u001fLqpc\u0018W\fr\u001b4\u001e\u0014\u0014L",
         ",P{t\u0017{$C9}\u0015F{Y`v\u000fF~D` \u0014{d_=ku-lZ6pH7w\u0007}\u0011",
         "\u0007\u0007##\u00101\u000f\u001b&8\u0013\u000b[G52\u0013brV}\u0007`iY\n`cqA\u00030E=vN~\u0004Y6\u007fSb\f!\"~n\u0006\u0015DbmqX\bf#vm\u000e\u0016ibkD\u000f*pc\\i{Ug\u0005lil\u0000va\u0017dr5W0\u0013h{0S-U0`3^\u001fg5F+V\u0015he`(T\u0018.0P\u0011keJy\u0006\t)_\u0015qF\u0013'4Bw\u0005\u000b\u0019",
         "\u0006|D77^_jU/u1Zz]OtQ\u0002iT,4\rA)KOt^^k_ -HOs\u001dO",
         "W7[e>_Z&NmT\u0001\u001cuu\u001ao't)hf\u001a\u0003|?z\u001d\u001f\\K6]:j\u000fP?h2\u0011\\w9_.0\u001eK\u0013l6h\u0004J'q\u0018m)h\u0017f =\nU\u001d\b%2:`\u001b\u0007en\u0004Yf\r\u0001o]\u000b=S&\u001d\\p&k\fd(p\tFm\u001d%u`k\u0010* v)h\\,_H'F>eU\u000006",
         "\"PsO_:pF)^coqQwP\u000f] \u001c)\f\\\nwTp\u0006\u00027mO-McaeJ&V^{~\u0017m7\bs{\u001cv\n\u0012h&W\u0017\t\u001end\u0011'[\b4u-",
         "`Eun#+tRr|A\" \u0013\u007fK\u000f;T\u0004/p,;^y|w\u00198qr[P\n!H\u000f(x\u0003*AgMc\u0011.v\\qBp*6Qlw:}Q\u007fHN3\u00063STs~\nK\u000f!\\$\u0016S@lQ\u0001\nsX(o\u0010,2|vH\u0013\terUq\u0011\u0001ga(a\u001b(6eW\u0013\u007f:hG,#-,2V\u0010",
         "\t\u000e% \u0002D\u001d\u0019\"2`MIX\u0019'>W+\u0015qb\u0018A)9\fg*x'\u000f\u00071#Y\u0015\u0014;c\u001aX\f\u000ep\u001d\\x\u001a\u00162\u0016\u000fT;0\"%,PX)\u001ab\u000bv\u0014\n$/)OT9\u0019\u0010\u001e\u0014*\u000f\f\u000f\u0003P\u0019\u000fq&\u0000t9\r<8\u001aV+\u0017%'.x\u0019\u0013pb\u001db\u0003\u001b\u0006]\u0007F\bM*f\nW\u001dE@",
         "~e3{\u000f) -0\u007fa4>97*\u001d28T$>\u000b,;,r.\u0011U",
         "\u001b4j\u0003wbR5j\u000b\u001bnM+`\nrbt%`\u001av\u0004\u00116|\u001f%oF0?\u0007\u001b",
         "8Daex+a@nc\u0001*hYm~m\u0018?\u001b7#9O8Gjh;5|\u0014jg\u0001qxAu%1#n\u001bd\u0019>~jKov|rz^\r",
         "6\u001c\f\u0011'P\"\u000b\u000b\u0003EYvJ(\u00145\u0004: '\r?E \u0017-\f\u001eG3\u0017\u000e\u000e\t\u0002\u001b;2R<f%\u0007\u0006\u0016\u000epg\u0016\u0014)\u0005U\b\u0003#%\u0017\u00053*U<*\u0006\u0007\u000f/#'_\u0006\u001e#%\u0007~';V-\u001eA;\nU\u0001 M\u0011\u0006\u000b\u0006~\u0007<#(\u000f~wb\u000bU\u000exw>\n\u0010l~R \u0014S\b7\u00048ViPtBb\b\u0015\u000e<Aff",
         "Aq\u0016LM\u0001N/I\u0012t\u000f\u001c1LO\u0018=Av\u001d\u0010t\u0013\u0010q\u0014U\u0013\n\u001d#Q(N\u0004\r!\u0010QK\u0003\u00125,RE\u0000\r$ICH\u0016OMNGK\u0016\u001a*BUE\bq",
         "7q52u_a|'db6ez!,pLo{+T V3g57`\np'*T Z\u007f{(=vWm-?T",
         "u\u000bw<\"%/\u0010*k9I)D8E\u001c9 RZu8u<\u0015k^\u0004\u0003>\u0013[Y$\u0011\u000f\nQ^\ny\u001d\u0003,7\u0001'(.$7!\u00023+ng\u0013%\u0014/LZ\u000b*\bSp:<\u0013s\u0012]e\u00062\n\u0012-Y\u00059%\bQ{yy\u0007/UBy\u0000\u001d:)9\u00112\u000f\f)n*\u0003\"7,CAr6\u0010l9*%0St\u0007",
         "3jA\u0006Bod/J\u00053rv8a\tIq8Hg\u001buXk(\u0013T~s6H`\u000bm.0~N-s\\0$P\r\b| -`QCi\u0014tv\tRx\u0019(K&jr\u001aW\u001a5](7Mp;\u007fv4NP+OQ\u0017e[6\bujHq.Rv'TK9oneSe$kq6Jfi\by f\u0010\rA/8$*RIo\"*A\u0005O,:\u0014",
         "8Z\u0001^\u000e,,\u001c\u0003\u001e5uz\u000b(\u0017my\u001bi8&\nt8C\"\u001cw}:^I\u0019pV\u0010{\b\u0001w~\u0013D\u001b&P-3d\u001e^\n/\u0012a4Xo!\u0019\u0016=>oV\u000b\u001a\b\nl)\u0015z\u0007\by,\f[:8ya6\u007f\u0006'\fz\fxA,vk\u001dAF\u0018\\`6D\u0013\u0015RY\u0010E\u0002g\u000ej._F\fYlmGx\\[j$\u001d\u001c\u0015\rrf'\u0013\u001eR!7\u001a\t\u0005\u000fjV",
         "rsg[1\u0011~aiEZ\u0017kQ=_&\u0007\u0010'\"_\"H{p$\u001c:v",
         " 3_Pvnr%\u0005AJ;s2[O&\t\"\u007f\u0005\u0013z^e%W\u001807u3\u0005OJ`c*C\u0014z2upR(",
         "P[\nU\u001c~OUZY|}^C\nC\u0010O\t\u0004Q\u001dC\u0018XF\r\u0015\u001d%B]P^|",
         "]\u0005\u0010\u0015-l\u0004\u001dU\r\u0011{U\u0002L\u001b}I\u0001F\u0016D\u0011{CBE@c\"[\u0007]|te\u0004\u0017\u0010\u000e-}A\u000f,",
         "gaZ\u0016\nn7z\u0011\b{r{4e<\u001bU8zj\u0018Aw\u0006(yM\u0018E3_B\fGqm$K07P\rGl*\u0007[gU\u001cK\u0018.g\u007fo7\u001cT+ }\u001c\u0004x( z\u0013<m\u0013S\u001d\r1vi}LK\u0005S\u000ffF\u0015\u0001L\u001b%M.\u0017Rf|r.;K\rCd,<S\u0011sdwJ,kf\u0011\u0017\u0003y2  KJiov\\\u0015\u0002jk\u0018"
      };
      q = var6;
      String[] var7 = new String[235];
      var7[4] = "java/lang/Integer";
      var7[5] = "java/lang/Boolean";
      var7[18] = "java/lang/Double";
      var7[20] = "java/lang/Float";
      var7[24] = "java/lang/Long";
      var7[34] = "java/lang/Void";
      r = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "FeetPlace";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Surrounds your feet with obby.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "surround";
   }

   public enum MioEnum1218 implements MioContract1193 {
      NONE("None"),
      MINING("Mining"),
      ENEMY("Enemy"),
      BOTH("Both");

      final String m$$w77sovy9qVBXtNs9ewZRjhxoJumkPekWiyuENOVUqAOQ5xx4PF8Zaq7tBvolbXcVpZ1yJCE8UQaaVGpeSN8jXi5UatR6slt6p;

      MioEnum1218(String var3) {
         this.m$$w77sovy9qVBXtNs9ewZRjhxoJumkPekWiyuENOVUqAOQ5xx4PF8Zaq7tBvolbXcVpZ1yJCE8UQaaVGpeSN8jXi5UatR6slt6p = var3;
      }

      @Override
      public String getName() {
         return this.m$$w77sovy9qVBXtNs9ewZRjhxoJumkPekWiyuENOVUqAOQ5xx4PF8Zaq7tBvolbXcVpZ1yJCE8UQaaVGpeSN8jXi5UatR6slt6p;
      }

      // $VF: synthetic method
      private static FeetPlaceModule.MioEnum1218[] m$$BfO8PUkvETzoWg7nUXIcgxmyckGEPDwfNNeulZAzKPs6gMpvLgW5xGim0QkRZK4ppRwtisdVeqsmXVYbwJ7GRwTe7VUysD33K() {
         return new FeetPlaceModule.MioEnum1218[]{NONE, MINING, ENEMY, BOTH};
      }
   }

   private enum MioEnum1219 implements MioContract1193 {
      NONE("None"),
      STRICT("Strict"),
      STRONG("Strong");

      private final String m$$jtFYwT7iA3gckcZj0UAL0bdk3eelIMtJSTBQacFuzrs1gGgiV57JCmHN7hJNk1kBlytc8yUBtCnfqLrk7PbgLQ4TmdSsPomPJ;

      MioEnum1219(String var3) {
         this.m$$jtFYwT7iA3gckcZj0UAL0bdk3eelIMtJSTBQacFuzrs1gGgiV57JCmHN7hJNk1kBlytc8yUBtCnfqLrk7PbgLQ4TmdSsPomPJ = var3;
      }

      @Override
      public String getName() {
         return this.m$$jtFYwT7iA3gckcZj0UAL0bdk3eelIMtJSTBQacFuzrs1gGgiV57JCmHN7hJNk1kBlytc8yUBtCnfqLrk7PbgLQ4TmdSsPomPJ;
      }

      // $VF: synthetic method
      private static FeetPlaceModule.MioEnum1219[] m$$KLcaqvKPJMvdEoop2Uge4ftPOvZlaBuBU8J2DUXBdkizPYkvFCiZ8euD6P4DqZaraUvupBYSUBb4nm5OzJo0KCnOmePjdrqGh() {
         return new FeetPlaceModule.MioEnum1219[]{NONE, STRICT, STRONG};
      }
   }
}
