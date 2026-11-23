package me.mioclient;

import java.util.Collection;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

public class MainhandModule extends Module implements MioType0933.MioContract0934 {
   private static NoInteractModule m$$Dmjs68OisC3F3W62AhoxQp0xMzRkZlctFOok1mxhzyXSkLxEAbdXGOZKeA9zRmpxIgr6SD2lliCfihDxZ9LTrm622Qmz1fIrZ;
   private static AutoCrystalModule m$$QKxg8mQQ0ra0Gp7caAz2M66OpwRjvensjnaR9R7VJygA5yMDBRbr2mUpDsRJAjz6s2jUuEBPTpSVawPGUt60O4LlEnJHv8LpL;
   private static AutoEatModule m$$US7RhxDNoFyX2vh4RPn5AYGwuhximuiYfs4TSD09FGdO3mi4OK92fkx3mYsmPYeLkV6GvHSrhQn2DdgqBuWuDagVkXaPtCveV;
   private static AutoExpModule m$$Fc827t5s0uHpwXZOJsgsQS9UPpJSw24Zx7TJAeK5C89kAJFJwk0EN2W4aR2LkoHGR397EzaRUWRGOxMmia6IbpABnCbb5MT7J;
   private static OffhandModule m$$79eRpTUD1uboo8DN32GYq6Tid8IEBxWcvA0qRccX0pvMsvPrUdkoYRjF4BthLqhd43OHF1ih71TXCCZXvhk1EZk3TuRj2Gu4F;
   MioType0042 m$$OTlM5lJY4Ow7upryYlcUCqtzA3Fj9b3d8mAou0oZpAtD1U8NDSQNd2GoGsuLw4N8t0EI404d0L9ZGahFeMurPqA3ZTVsp4Mp2;
   MioType0042 m$$Y0OMXRuSmXXgl10KJJqJATj9wn4bMceUCuzSwAZ159YKzeAh659L53Aw8ab3R89siwQY5GUtyheNzrI6ff9xdztpaRovIvEXE;
   private MioType0042 m$$2utkYcaV96JQNxpQ4nA2598QB4k2KQsJc61P74KxLg8PbTaH4i9YHoGgfibA1HbOAa5A26VQK4DNP5zwbMOeXRWQC4IVCj9Ci;
   private MioType0042 m$$TYW5gTpmOXld28aBPK80oz4gnjdkgfuncKytYzjiHpzPeiFvzDRYe3lI0YYA3yp2R9hI02vtYjbin4UUmqHrQSPzYBCQEx8Mk;
   private MioType0042 m$$9YlystYAwqiOybd8VUCvYGiBWgtz2RqeLUkG4O17QEMfMjdHStuTR2IV46V5ZpSMRXd3ydy0yrCTPODTrvGjarMd3JNSdd5Uj;
   private MioType0042 m$$Ary2F9K15ryETXUFenDJDrs7IU4bbpww1BnwIORZJfS5OY8RkAuVAdx0gSh1376wmYwSoIS4RSlfFgLJ7rIhUnMmvsdm0mioa;
   private MioType0042 m$$VCDDfbL7Tx6T6G0C7zJZNwgz72Z9zEvhvBMDl1s6pInSHCBduE2gnWvCTttSk2MRj9j5lh80e2vIe0MvAvIMqVCHRbbrM5ypX;
   private MioType0042 m$$DQDsDMobVa104K05u5BkQE7N8uKcmUf3PfdWrnBaPFwCFLm1l543ciDVWrl8xzNdKnK1ZFamrp8XcoevhO027VlxAHWMXAJYf;
   private MioType0042 m$$WLN6AqyUvHlOpU1L8TJ72J6TzTvAXtuHJz0cR6YfYrgCzyN4H7QqC3SyRQTouKUFXWACBcBFoQDYjdMrLps8lvBjaiNSyvvdA;
   private MioType0042 m$$3SVqK58nPqzTnaG14NgpEh702ahUZaqf3sAVoiL89WlApZgn5jItPyps3KryDHV7ANNslEj19TaVMUGyQWwt5vfCQSvDkYSZ6;
   private MioType0042 m$$cTwA0f92JBAYDtjdMokfXZf0HPg0J2gNNydr4EDXe3RTMak1Qp7s1DsN2sHlZXNHlDz29cpPkr8qj84zIDaeHLlB1B2jeMmmt;
   private MioType0042 m$$3iBmbRkwNsXdS1rGUX17xog90HKnsaqWou1Cv1Mb5gjFge5SlmFm9xpUOFUMUVzqPFS5llr1P0yawdXAkNUb8Kstp3RKk1jeu;
   private MioType0042 m$$lpeHW0cDvRh3wXFNixApK0RO2HqIqPsjDSDpecFXSP5Yq9wZEu9tMS8ufh0tSyh5zbj1BXJlyHiKGg6zxQMfzn9S3WKk9qQJe;
   private final MioType0557 m$$88KAh2ilnY8N8AWMUfbRllsl5fvVJHo0fyU0AvgzAZFjTMLoATggMh3pLLXfaSs8eJb3VPfCTRpjr1SDDgWewzPYaBKtxF60Q;
   private final MioType0557 m$$9yc6cCr5HOOmV4QrhvJSkQynSK44MAoumek6oKPAEFHcjMYUx0Eus1C3TjouVRr5u86zxjBQ6PIqtqirITXw5ITwb1hiX0H7u;
   private final MioType0557 m$$TDl9o051zUgPAlA88dfB3iw3Vw77OMupasrTz4WlnePuj3MghRiUbokn1nfm8SVy5tmSdCs5UFZ3YsyPuUwUxBOXuDzGIEBAD;
   private boolean m$$fKkpBNBsjO65NOP5MDxZfoSO6CiDDpd9i2R6HzU2ZFTvmgLHm5DqFbmTXughwPDOkEGqZkA53Zf5oUyTOKQKsUMaesUvUhuty;
   private int m$$imGLlHXOhef6Ex2WEahsHK6btleLVEaOE2Y9X7XE74nWTkZBforH9iZT5obadqsoiSaPS37QlSizKqIaXxzb9spezD9Cqcvdd;
   private boolean m$$uQFoF43wWzcozAxM0RBRcKKqhuBq3DPmspdzdgDUwKxJzZAkSaofUaXAIM5PzaGF4aPMbYtvY5Oyna8DCPAwSWrEQspVh1JMp;
   private int m$$qYVpcjo65ApDH0IyaIhCLuJJg1o2YVkK1GCvzHAS346Y5MJ3x2n1CGvsYiOqGajSw1yTFNe3xQMPcQAddhcnJCnlx9QjVtUek;
   private final MioType0933 m$$lHn21aq6V1wrnUYwLVkKkGNjOwEXfUHFtUZuhEJ8AtBHLhKvZLQFH3NcEWq4Y1n6Ft6KWgwA4vQJ3uMBabh94AGepZumxUKdy;
   private static int protectionSeed = -229536860;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public MainhandModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      MainhandModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$88KAh2ilnY8N8AWMUfbRllsl5fvVJHo0fyU0AvgzAZFjTMLoATggMh3pLLXfaSs8eJb3VPfCTRpjr1SDDgWewzPYaBKtxF60Q = new MioType0557();
      this.m$$9yc6cCr5HOOmV4QrhvJSkQynSK44MAoumek6oKPAEFHcjMYUx0Eus1C3TjouVRr5u86zxjBQ6PIqtqirITXw5ITwb1hiX0H7u = new MioType0557();
      this.m$$TDl9o051zUgPAlA88dfB3iw3Vw77OMupasrTz4WlnePuj3MghRiUbokn1nfm8SVy5tmSdCs5UFZ3YsyPuUwUxBOXuDzGIEBAD = new MioType0557();
      this.m$$lHn21aq6V1wrnUYwLVkKkGNjOwEXfUHFtUZuhEJ8AtBHLhKvZLQFH3NcEWq4Y1n6Ft6KWgwA4vQJ3uMBabh94AGepZumxUKdy = new MioType0933(this);
      MioType0042 var10000 = this.m$$9YlystYAwqiOybd8VUCvYGiBWgtz2RqeLUkG4O17QEMfMjdHStuTR2IV46V5ZpSMRXd3ydy0yrCTPODTrvGjarMd3JNSdd5Uj;
      String var10001 = recoveredText$2();
      int var4 = 1473752668;
      String var3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var3, var4);
   }

   @Override
   public boolean m$$wG7sq3djCjK5xbNQUPvPIoyfYGEaJs69YqK2HN1FfPyd3F1RSbALBtQTwkZ8GSSGOITXWB48XOV206EKIW5nFzqKlXFpxYxm7() {
      MioType0042 var1 = this.m$$Ary2F9K15ryETXUFenDJDrs7IU4bbpww1BnwIORZJfS5OY8RkAuVAdx0gSh1376wmYwSoIS4RSlfFgLJ7rIhUnMmvsdm0mioa;
      Boolean var2 = (Boolean)var1.getValue();
      if (var2) {
         MioType0042 var3 = this.m$$TYW5gTpmOXld28aBPK80oz4gnjdkgfuncKytYzjiHpzPeiFvzDRYe3lI0YYA3yp2R9hI02vtYjbin4UUmqHrQSPzYBCQEx8Mk;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onEnable() {
      this.m$$qYVpcjo65ApDH0IyaIhCLuJJg1o2YVkK1GCvzHAS346Y5MJ3x2n1CGvsYiOqGajSw1yTFNe3xQMPcQAddhcnJCnlx9QjVtUek = this.m$$imGLlHXOhef6Ex2WEahsHK6btleLVEaOE2Y9X7XE74nWTkZBforH9iZT5obadqsoiSaPS37QlSizKqIaXxzb9spezD9Cqcvdd = -1;
   }

   @Override
   public String getInfo() {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var3 = ((PlayerEntity)var2).getInventory();
      DefaultedList var4 = var3.getMainStacks();
      Stream var10000 = ((Collection)var4).stream();
      Predicate<ItemStack> lambdaLocal6 = var1x -> {
         ItemStack var2x = var1x;
         Item var10000x = var2x.getItem();
         int var4x = 907439229;
         MainhandModule var3x = this;
         return var10000x == var3x.m$$RnC9ZVOaz4XbgjLgTbfd4orKswfxFX4mRkAzI6XyvOz01x9lZgdTp3TCEkZBCcHk7PIy1vxmqwDqN1vR4Q9NFCi44VUdqw3hP(var4x);
      };
      Stream var5 = var10000;
      var10000 = var5.filter(lambdaLocal6);
      ToIntFunction<ItemStack> lambdaLocal8 = ItemStack::getCount;
      Stream var7 = var10000;
      IntStream var9 = var7.mapToInt(lambdaLocal8);
      int var1 = var9.sum();
      int var10 = var1;
      return String.valueOf(var10);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0469 var1) {
      boolean var10000;
      label23: {
         MioType0469 var3 = var1;
         BlockHitResult var4 = var3.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
         if (MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((HitResult)var4)) {
            ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!var5.isSneaking()) {
               NoInteractModule var6 = (NoInteractModule)NativeBridge.module(NoInteractModule.class);
               if (!var6.isToggled()) {
                  var10000 = true;
                  break label23;
               }
            }
         }

         var10000 = false;
      }

      boolean var2 = var10000;
      if (var2) {
         MioType0469 var7 = var1;
         if (!var7.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            int var9 = -1036018400;
            MioType0557 var8 = this.m$$TDl9o051zUgPAlA88dfB3iw3Vw77OMupasrTz4WlnePuj3MghRiUbokn1nfm8SVy5tmSdCs5UFZ3YsyPuUwUxBOXuDzGIEBAD;
            var8.reset(var9);
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      MainhandModule var3 = this;
      if (!var3.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioType0510 var4 = var1;
         this.m$$fKkpBNBsjO65NOP5MDxZfoSO6CiDDpd9i2R6HzU2ZFTvmgLHm5DqFbmTXughwPDOkEGqZkA53Zf5oUyTOKQKsUMaesUvUhuty = var4.m$$OrctfjzaJ87VVH831V1sphIeFgQdmZhYRi3LdqKrIgoZcjoIS5Xzv15XHaZsllqMAmXnuBzdvWdl6Kz503LniUlE9V2sVHNNe();
         int var6 = -1126294221;
         MioType0933 var5 = this.m$$lHn21aq6V1wrnUYwLVkKkGNjOwEXfUHFtUZuhEJ8AtBHLhKvZLQFH3NcEWq4Y1n6Ft6KWgwA4vQJ3uMBabh94AGepZumxUKdy;
         var5.m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(var6);
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler
            == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler) {
            AutoCrystalModule var7 = (AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class);
            if (var7.isToggled()) {
               MioType0042 var8 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$j0MK1zHEPh7D5iyQtFLjsDi9JooiTdm3oxgrxJkNWbWUhyq394YpIr8WwLwwYwLmDizrxpV5M4oANsaBMvSjEVLJx6Yj3MhMj;
               Boolean var9 = (Boolean)var8.getValue();
               if (var9) {
                  return;
               }
            }

            AutoEatModule var10 = (AutoEatModule)NativeBridge.module(AutoEatModule.class);
            if (var10.isToggled()) {
               AutoEatModule var10000 = (AutoEatModule)NativeBridge.module(AutoEatModule.class);
               int var12 = -380913991;
               AutoEatModule var11 = var10000;
               if (var11.m$$3skd4VoACGBEGoKtMPl6RUEmyMVNU0H9QCGo5XJqNATADj30zLBL8cYi0eOdcVo41fAUzyXkVUo89LJMDiGT1DEUd56UBRL5I(var12)) {
                  return;
               }
            }

            AutoExpModule var13 = (AutoExpModule)NativeBridge.module(AutoExpModule.class);
            if (var13.isToggled()) {
               AutoExpModule var37 = (AutoExpModule)NativeBridge.module(AutoExpModule.class);
               int var15 = 2001382374;
               AutoExpModule var14 = var37;
               if (var14.isActive(var15)) {
                  return;
               }
            }

            MioType0042 var16 = this.m$$cTwA0f92JBAYDtjdMokfXZf0HPg0J2gNNydr4EDXe3RTMak1Qp7s1DsN2sHlZXNHlDz29cpPkr8qj84zIDaeHLlB1B2jeMmmt;
            Boolean var17 = (Boolean)var16.getValue();
            if (var17 && this.m$$fKkpBNBsjO65NOP5MDxZfoSO6CiDDpd9i2R6HzU2ZFTvmgLHm5DqFbmTXughwPDOkEGqZkA53Zf5oUyTOKQKsUMaesUvUhuty) {
               int var19 = 467030607;
               MainhandModule var18 = this;
               if (var18.m$$9F9WOjQoJ18cgOgbhGqOMsQn5XJ4umCz0rmHvjlML1lclP3BUzHUeHr26QTVYY8Yh2G92Kncmbr76TnK7WTiDwMjy7lxCVtqq(var19)) {
                  int var21 = -202026074;
                  MainhandModule var20 = this;
                  var20.m$$1vXOB7U1XUJyItMYrFeUseQ2EuWtqWdySegbAkf3DYPVLNWyMsAOABMWQUZD98PcqzIzvAjmFGnTd8B0dAJ3zDTbKInaRMcSj(var21);
                  return;
               }

               if (this.m$$uQFoF43wWzcozAxM0RBRcKKqhuBq3DPmspdzdgDUwKxJzZAkSaofUaXAIM5PzaGF4aPMbYtvY5Oyna8DCPAwSWrEQspVh1JMp) {
                  int var23 = -1456070922;
                  int var22 = this.m$$qYVpcjo65ApDH0IyaIhCLuJJg1o2YVkK1GCvzHAS346Y5MJ3x2n1CGvsYiOqGajSw1yTFNe3xQMPcQAddhcnJCnlx9QjVtUek;
                  MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var22, var23);
                  this.m$$uQFoF43wWzcozAxM0RBRcKKqhuBq3DPmspdzdgDUwKxJzZAkSaofUaXAIM5PzaGF4aPMbYtvY5Oyna8DCPAwSWrEQspVh1JMp = false;
                  return;
               }
            }

            if (this.m$$fKkpBNBsjO65NOP5MDxZfoSO6CiDDpd9i2R6HzU2ZFTvmgLHm5DqFbmTXughwPDOkEGqZkA53Zf5oUyTOKQKsUMaesUvUhuty) {
               int var25 = 1694325335;
               MainhandModule var24 = this;
               var24.m$$EIE8tGAidvp80PSI1iHW84Ve00wNinTwpagVGBvTQ7TTRZmvkNQUOi7JRP9xKArPamc0d8bfzdzVvHDrX40T50dCkkWNklE1j(var25);
            }

            int var27 = 907439229;
            MainhandModule var26 = this;
            Item var2 = var26.m$$RnC9ZVOaz4XbgjLgTbfd4orKswfxFX4mRkAzI6XyvOz01x9lZgdTp3TCEkZBCcHk7PIy1vxmqwDqN1vR4Q9NFCi44VUdqw3hP(var27);
            ClientPlayerEntity var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var10001 = ((PlayerEntity)var28).getInventory();
            int var30 = -1948493718;
            MainhandModule var29 = this;
            int var32 = var29.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD(var30);
            PlayerInventory var31 = var10001;
            ItemStack var33 = var31.getStack(var32);
            if (var2 != var33.getItem()) {
               int var36 = -2027142773;
               Item var35 = var2;
               MainhandModule var34 = this;
               var34.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var35, var36);
            }
         }
      }
   }

   private void m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl(int var1) {
      if (!(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof InventoryScreen)) {
         Item var3 = Items.AIR;
         int var2 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
         if (var2 != -1) {
            SlotActionType var6 = SlotActionType.PICKUP;
            byte var5 = 0;
            int var4 = var2;
            MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5, var6);
         }
      }
   }

   private void m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(Item var1, int var2) {
      Predicate<ItemStack> var10000 = var1x -> {
         Item var3x = var1;
         ItemStack var2x = var1x;
         return var2x.isOf(var3x);
      };
      boolean var6 = true;
      Predicate<ItemStack> lambdaLocal5 = var10000;
      int var3 = MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal5, var6);
      if (var3 < ((518 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0)) {
         int var8 = ((-439578285 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var2) & 0xFF);
         int var7 = var3;
         var3 = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var7, var8);
      }

      if (this.m$$imGLlHXOhef6Ex2WEahsHK6btleLVEaOE2Y9X7XE74nWTkZBforH9iZT5obadqsoiSaPS37QlSizKqIaXxzb9spezD9Cqcvdd != -1) {
         ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var48 = ((PlayerEntity)var9).getInventory();
         int var11 = this.m$$imGLlHXOhef6Ex2WEahsHK6btleLVEaOE2Y9X7XE74nWTkZBforH9iZT5obadqsoiSaPS37QlSizKqIaXxzb9spezD9Cqcvdd;
         PlayerInventory var10 = var48;
         ItemStack var49 = var10.getStack(var11);
         Item var13 = var1;
         ItemStack var12 = var49;
         if (var12.isOf(var13) && var3 != -1) {
            var3 = this.m$$imGLlHXOhef6Ex2WEahsHK6btleLVEaOE2Y9X7XE74nWTkZBforH9iZT5obadqsoiSaPS37QlSizKqIaXxzb9spezD9Cqcvdd;
         }
      }

      if (var3 != -1) {
         DefaultedList var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler.slots;
         if (var3 < var14.size()) {
            int var16 = var3;
            ScreenHandler var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler;
            Slot var17 = var15.getSlot(var16);
            ItemStack var4 = var17.getStack();
            ComponentType var19 = DataComponentTypes.FOOD;
            ItemStack var18 = var4;
            if (!((ComponentHolder)var18).contains(var19)
               || this.m$$fKkpBNBsjO65NOP5MDxZfoSO6CiDDpd9i2R6HzU2ZFTvmgLHm5DqFbmTXughwPDOkEGqZkA53Zf5oUyTOKQKsUMaesUvUhuty) {
               MioType0557 var50 = this.m$$88KAh2ilnY8N8AWMUfbRllsl5fvVJHo0fyU0AvgzAZFjTMLoATggMh3pLLXfaSs8eJb3VPfCTRpjr1SDDgWewzPYaBKtxF60Q;
               MioType0042 var20 = this.m$$Y0OMXRuSmXXgl10KJJqJATj9wn4bMceUCuzSwAZ159YKzeAh659L53Aw8ab3R89siwQY5GUtyheNzrI6ff9xdztpaRovIvEXE;
               Integer var21 = (Integer)var20.getValue();
               long var10001 = var21.intValue();
               int var25 = 961066595 - (229536859 | var2) ^ var2 >>> 1;
               long var23 = var10001;
               MioType0557 var22 = var50;
               if (var22.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var23, var25)) {
                  int var29 = ((1960179282 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (1960179282 - (protectionSeed ^ var2) ^ var2 + 31) << 19)
                     ^ -229536843;
                  long var27 = 200L;
                  MioType0557 var26 = this.m$$TDl9o051zUgPAlA88dfB3iw3Vw77OMupasrTz4WlnePuj3MghRiUbokn1nfm8SVy5tmSdCs5UFZ3YsyPuUwUxBOXuDzGIEBAD;
                  if (var26.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var27, var29)) {
                     int var31 = 1475931786 - (229536859 | var2) ^ var2 >>> 1;
                     MainhandModule var30 = this;
                     int var33 = var30.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD(var31);
                     int var32 = var3;
                     MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var32, var33);
                     MioType0948 var51 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
                     int var34 = 1852838463;
                     int var52 = (Integer.reverseBytes(var34) ^ var2 - 37) + 43 << 16;
                     int var35 = 1852838463;
                     int var36 = (var52 | (Integer.reverseBytes(var35) ^ var2 - 37) + 43 >>> 16) ^ -229536819;
                     int var38 = Integer.reverse(var36) - 37;
                     MioType0948 var37 = var51;
                     var37.close(var38);
                     this.m$$imGLlHXOhef6Ex2WEahsHK6btleLVEaOE2Y9X7XE74nWTkZBforH9iZT5obadqsoiSaPS37QlSizKqIaXxzb9spezD9Cqcvdd = var3;
                  }
               }

               KeyBinding var39 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.useKey;
               if (MioType1213.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var39)) {
                  ComponentType var41 = DataComponentTypes.FOOD;
                  ItemStack var40 = var4;
                  if (((ComponentHolder)var40).contains(var41)) {
                     ClientPlayerEntity var42 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (var42.isUsingItem()) {
                        ClientPlayerEntity var43 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        if (var43.getActiveHand() == Hand.OFF_HAND) {
                           ClientPlayerEntity var44 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           ((LivingEntity)var44).stopUsingItem();
                        }
                     }

                     Hand var47 = Hand.OFF_HAND;
                     ClientPlayerEntity var46 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     ClientPlayerInteractionManager var45 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
                     var45.interactItem((PlayerEntity)var46, var47);
                  }
               }
            }
         }
      }
   }

   private void m$$1vXOB7U1XUJyItMYrFeUseQ2EuWtqWdySegbAkf3DYPVLNWyMsAOABMWQUZD98PcqzIzvAjmFGnTd8B0dAJ3zDTbKInaRMcSj(int var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!var4.isUsingItem()) {
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ItemStack var10000 = ((LivingEntity)var5).getMainHandStack();
         int var7 = ((1135184204 + var1 >>> 15 | 1135184204 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         MainhandModule var6 = this;
         Item var9 = var6.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5(var7);
         ItemStack var8 = var10000;
         if (!var8.isOf(var9)) {
            int var10 = ((128219537 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (128219537 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -229536843;
            if (SpeedMineModule.m$$I83SmjFEQ0MjxuGnW8O1cPhNPZWu44Jh8o6I5iz4VNPACCSP854G3PIogo7r6xupI45REGMMe8wkj5beZSDoO37x7YSLtKeib(var10)) {
               return;
            }

            int var12 = ((-786131216 + var1 >>> 5 | -786131216 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            MainhandModule var11 = this;
            Item var2 = var11.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5(var12);
            int var14 = (int)(-1678131666L ^ var1 >>> 8);
            Item var13 = var2;
            int var3 = MioType1253.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var13, var14);
            int var15 = (int)(1518463929L ^ var1 >>> 8);
            this.m$$qYVpcjo65ApDH0IyaIhCLuJJg1o2YVkK1GCvzHAS346Y5MJ3x2n1CGvsYiOqGajSw1yTFNe3xQMPcQAddhcnJCnlx9QjVtUek = MioType1253.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(
               var15
            );
            int var17 = ((2056693133 + var1 >>> 5 | 2056693133 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            int var16 = var3;
            MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var16, var17);
            this.m$$uQFoF43wWzcozAxM0RBRcKKqhuBq3DPmspdzdgDUwKxJzZAkSaofUaXAIM5PzaGF4aPMbYtvY5Oyna8DCPAwSWrEQspVh1JMp = true;
            return;
         }
      }
   }

   private void m$$EIE8tGAidvp80PSI1iHW84Ve00wNinTwpagVGBvTQ7TTRZmvkNQUOi7JRP9xKArPamc0d8bfzdzVvHDrX40T50dCkkWNklE1j(int var1) {
      MioType0042 var3 = this.m$$TYW5gTpmOXld28aBPK80oz4gnjdkgfuncKytYzjiHpzPeiFvzDRYe3lI0YYA3yp2R9hI02vtYjbin4UUmqHrQSPzYBCQEx8Mk;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4) {
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var10000 = ((PlayerEntity)var5).getInventory();
         int var7 = (-1948427673 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
         MainhandModule var6 = this;
         int var9 = var6.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD(var7);
         PlayerInventory var8 = var10000;
         ItemStack var10 = var8.getStack(var9);
         Item var2 = var10.getItem();
         if (var2 == Items.TOTEM_OF_UNDYING) {
            ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (var11.isUsingItem()) {
               ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (var12.getActiveHand() == Hand.MAIN_HAND) {
                  return;
               }
            }

            int var14 = (((1372607464 ^ var1 + 14) + 18 >>> 18 | (1372607464 ^ var1 + 14) + 18 << 14) ^ protectionSeed) - 14;
            MioType0933 var13 = this.m$$lHn21aq6V1wrnUYwLVkKkGNjOwEXfUHFtUZuhEJ8AtBHLhKvZLQFH3NcEWq4Y1n6Ft6KWgwA4vQJ3uMBabh94AGepZumxUKdy;
            if (!var13.m$$KHoC2WEI9IlttKI6GlACtgOwJu8bzdsLFPeHgVXtxGSehKHhuIxhWsrs1YHYsKD7yB3OiEeKaakLuyDEa1F6pvuUWxhRzaXqZ(var14)) {
               int var15 = (-2144647332 ^ var1 >>> 4) - 918147436 ^ protectionSeed & var1;
               float var28 = MioType0869.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var15);
               MioType0042 var16 = this.m$$VCDDfbL7Tx6T6G0C7zJZNwgz72Z9zEvhvBMDl1s6pInSHCBduE2gnWvCTttSk2MRj9j5lh80e2vIe0MvAvIMqVCHRbbrM5ypX;
               Float var17 = (Float)var16.getValue();
               if (!(var28 <= var17)) {
                  return;
               }
            }

            MioType0557 var29 = this.m$$9yc6cCr5HOOmV4QrhvJSkQynSK44MAoumek6oKPAEFHcjMYUx0Eus1C3TjouVRr5u86zxjBQ6PIqtqirITXw5ITwb1hiX0H7u;
            MioType0042 var18 = this.m$$9YlystYAwqiOybd8VUCvYGiBWgtz2RqeLUkG4O17QEMfMjdHStuTR2IV46V5ZpSMRXd3ydy0yrCTPODTrvGjarMd3JNSdd5Uj;
            Integer var19 = (Integer)var18.getValue();
            long var10001 = var19.intValue();
            int var23 = (1667256729 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
            long var21 = var10001;
            MioType0557 var20 = var29;
            if (var20.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var21, var23)) {
               int var25 = (-943936496 + (~var1 & protectionSeed) ^ var1 >>> 3) - -918147440;
               MainhandModule var24 = this;
               int var30 = var24.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD(var25);
               int var27 = (-1456005901 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0;
               int var26 = var30;
               MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var26, var27);
            }
         }
      }
   }

   private boolean m$$9F9WOjQoJ18cgOgbhGqOMsQn5XJ4umCz0rmHvjlML1lclP3BUzHUeHr26QTVYY8Yh2G92Kncmbr76TnK7WTiDwMjy7lxCVtqq(int var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var2 = ((LivingEntity)var3).getMainHandStack();
      OffhandModule var4 = (OffhandModule)NativeBridge.module(OffhandModule.class);
      if (var4.isToggled()) {
         OffhandModule var10000 = (OffhandModule)NativeBridge.module(OffhandModule.class);
         int var6 = (int)(1611105642L ^ var1 >>> 8);
         OffhandModule var5 = var10000;
         if (var5.m$$T2Vgbg3aMW1W0aUVtpG5rxa7ttnRkiMkzOTyOd02rO9PqdvZIldLXhEa08JeVA7JhTkzvJtZHrODQqJb5vcKAtXYCJKo4FX18(var6)) {
            var10000 = (OffhandModule)NativeBridge.module(OffhandModule.class);
            ItemStack var7 = var2;
            Item var10001 = var7.getItem();
            int var10 = ((-1475919047 + var1 >>> 15 | -1475919047 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            Item var9 = var10001;
            OffhandModule var8 = var10000;
            if (var8.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var9, var10)) {
               return false;
            }
         }
      }

      int var12 = ((1704342346 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      MainhandModule var11 = this;
      if (!var11.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6(var12)) {
         return false;
      }

      label40: {
         TagKey var14 = ItemTags.SWORDS;
         ItemStack var13 = var2;
         if (!var13.isIn(var14)) {
            Item var16 = Items.MACE;
            ItemStack var15 = var2;
            if (!var15.isOf(var16)) {
               break label40;
            }
         }

         MioType0042 var17 = this.m$$3iBmbRkwNsXdS1rGUX17xog90HKnsaqWou1Cv1Mb5gjFge5SlmFm9xpUOFUMUVzqPFS5llr1P0yawdXAkNUb8Kstp3RKk1jeu;
         Boolean var18 = (Boolean)var17.getValue();
         if (var18) {
            return true;
         }
      }

      Item var20 = Items.TOTEM_OF_UNDYING;
      ItemStack var19 = var2;
      if (var19.isOf(var20)) {
         MioType0042 var21 = this.m$$lpeHW0cDvRh3wXFNixApK0RO2HqIqPsjDSDpecFXSP5Yq9wZEu9tMS8ufh0tSyh5zbj1BXJlyHiKGg6zxQMfzn9S3WKk9qQJe;
         Boolean var22 = (Boolean)var21.getValue();
         if (var22) {
            return true;
         }
      }

      return this.m$$uQFoF43wWzcozAxM0RBRcKKqhuBq3DPmspdzdgDUwKxJzZAkSaofUaXAIM5PzaGF4aPMbYtvY5Oyna8DCPAwSWrEQspVh1JMp;
   }

   private Item m$$RnC9ZVOaz4XbgjLgTbfd4orKswfxFX4mRkAzI6XyvOz01x9lZgdTp3TCEkZBCcHk7PIy1vxmqwDqN1vR4Q9NFCi44VUdqw3hP(int var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var4 = ((PlayerEntity)var3).getInventory();
      int var2 = var4.getSelectedSlot();
      int var6 = (-202946691 ^ var1 >>> 4) - 918147436 ^ protectionSeed & var1;
      MainhandModule var5 = this;
      if (var2 == var5.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD(var6)) {
         MioType0042 var7 = this.m$$DQDsDMobVa104K05u5BkQE7N8uKcmUf3PfdWrnBaPFwCFLm1l543ciDVWrl8xzNdKnK1ZFamrp8XcoevhO027VlxAHWMXAJYf;
         Boolean var8 = (Boolean)var7.getValue();
         if (var8) {
            int var10 = (2123499235 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
            MainhandModule var9 = this;
            if (var9.m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG(var10)) {
               int var12 = (int)(-1943537384L ^ var1 >>> 8);
               MainhandModule var11 = this;
               if (var11.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6(var12)) {
                  int var14 = (-892629508 + (~var1 & protectionSeed) ^ var1 >>> 3) - -918147440;
                  MainhandModule var13 = this;
                  return var13.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5(var14);
               }
            }
         }
      }

      MioType0042 var15 = this.m$$DQDsDMobVa104K05u5BkQE7N8uKcmUf3PfdWrnBaPFwCFLm1l543ciDVWrl8xzNdKnK1ZFamrp8XcoevhO027VlxAHWMXAJYf;
      Boolean var16 = (Boolean)var15.getValue();
      if (var16) {
         MioType0042 var17 = this.m$$WLN6AqyUvHlOpU1L8TJ72J6TzTvAXtuHJz0cR6YfYrgCzyN4H7QqC3SyRQTouKUFXWACBcBFoQDYjdMrLps8lvBjaiNSyvvdA;
         Boolean var18 = (Boolean)var17.getValue();
         if (var18) {
            int var20 = (418825771 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
            MainhandModule var19 = this;
            if (!var19.m$$0tCdtTX37HC9xopoxJvSrwvzmUnTQmjHpBvp0geV2ca6eIp43nTGPeZo5fUEB92nW9gWzWexLroyb5nOvsnWypLmIQrpppdLt(var20)) {
               int var22 = 524358876 - (229536859 | var1) ^ var1 >>> 1;
               MainhandModule var21 = this;
               return var21.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5(var22);
            }
         }
      }

      return Items.TOTEM_OF_UNDYING;
   }

   private boolean m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6(int var1) {
      boolean var16;
      label42: {
         label41: {
            HitResult var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget;
            if (MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3)) {
               ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!var4.isSneaking()) {
                  NoInteractModule var5 = (NoInteractModule)NativeBridge.module(NoInteractModule.class);
                  if (!var5.isToggled()) {
                     ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (!var6.isUsingItem()) {
                        break label41;
                     }

                     ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     if (var7.getActiveHand() != Hand.MAIN_HAND) {
                        break label41;
                     }

                     ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     ItemStack var10000 = ((LivingEntity)var8).getMainHandStack();
                     int var10 = (((2094040719 ^ var1 + 15) + 13 >>> 13 | (2094040719 ^ var1 + 15) + 13 << 19) ^ protectionSeed) - 15;
                     ItemStack var9 = var10000;
                     if (!MioType0373.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var9, var10)) {
                        break label41;
                     }
                  }
               }
            }

            var16 = false;
            break label42;
         }

         var16 = true;
      }

      boolean var2 = var16;
      if (!var2) {
         KeyBinding var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.useKey;
         if (var11.isPressed()) {
            int var12 = (1485205509 ^ var1 << 3) + 15880587 ^ var1;
            int var13 = Integer.reverse(var12) - protectionSeed;
            float var17 = MioType0869.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var13);
            MioType0042 var14 = this.m$$2utkYcaV96JQNxpQ4nA2598QB4k2KQsJc61P74KxLg8PbTaH4i9YHoGgfibA1HbOAa5A26VQK4DNP5zwbMOeXRWQC4IVCj9Ci;
            Float var15 = (Float)var14.getValue();
            if (var17 >= var15) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG(int var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var2 = ((LivingEntity)var3).getMainHandStack();
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var10000 = ((LivingEntity)var4).getOffHandStack();
      int var6 = ((1335689432 + var1 >>> 5 | 1335689432 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      ItemStack var5 = var10000;
      if (MioType0373.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var5, var6)) {
         return false;
      }

      Item var8 = Items.TOTEM_OF_UNDYING;
      ItemStack var7 = var2;
      if (!var7.isOf(var8)) {
         int var10 = (((235234643 ^ var1 + 15) + 17 >>> 17 | (235234643 ^ var1 + 15) + 17 << 15) ^ protectionSeed) - 15;
         MainhandModule var9 = this;
         Item var12 = var9.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5(var10);
         ItemStack var11 = var2;
         if (!var11.isOf(var12)) {
            return false;
         }
      }

      return true;
   }

   private boolean m$$0tCdtTX37HC9xopoxJvSrwvzmUnTQmjHpBvp0geV2ca6eIp43nTGPeZo5fUEB92nW9gWzWexLroyb5nOvsnWypLmIQrpppdLt(int var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var10000 = ((PlayerEntity)var3).getInventory();
      int var4 = -1060417297;
      int var10002 = (Integer.reverseBytes(var4) ^ var1 - 37) + 43 << 16;
      int var5 = -1060417297;
      int var6 = (var10002 | (Integer.reverseBytes(var5) ^ var1 - 37) + 43 >>> 16) ^ -229536819;
      int var8 = Integer.reverse(var6) - 37;
      MainhandModule var7 = this;
      int var10 = var7.m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD(var8);
      PlayerInventory var9 = var10000;
      ItemStack var15 = var9.getStack(var10);
      Item var12 = Items.TOTEM_OF_UNDYING;
      ItemStack var11 = var15;
      if (var11.isOf(var12)) {
         return true;
      }

      Predicate<ItemStack> var16 = var0 -> {
         Item var2x = Items.TOTEM_OF_UNDYING;
         ItemStack var1x = var0;
         return var1x.isOf(var2x);
      };
      boolean var14 = true;
      Predicate<ItemStack> lambdaLocal13 = var16;
      int var2 = MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal13, var14);
      return var2 != -1;
   }

   public int m$$Mbw9ZBHHAtPMS1vLcPC1VOpju6CEpUCF1kB8kUOqke27InupXmmqH2vt6fnWxaNBTPWk6AuhHxVwtI8iHssqJa4GSAZO2GnlD(int var1) {
      MioType0042 var2 = this.m$$OTlM5lJY4Ow7upryYlcUCqtzA3Fj9b3d8mAou0oZpAtD1U8NDSQNd2GoGsuLw4N8t0EI404d0L9ZGahFeMurPqA3ZTVsp4Mp2;
      Integer var3 = (Integer)var2.getValue();
      return var3 - 1;
   }

   private Item m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5(int var1) {
      MioType0042 var2 = this.m$$3SVqK58nPqzTnaG14NgpEh702ahUZaqf3sAVoiL89WlApZgn5jItPyps3KryDHV7ANNslEj19TaVMUGyQWwt5vfCQSvDkYSZ6;
      Boolean var3 = (Boolean)var2.getValue();
      return var3 ? Items.GOLDEN_APPLE : Items.ENCHANTED_GOLDEN_APPLE;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00fe]\u0087B\u00f9S\u009f\u00c2k",
         "\u0089U,\u001e_5\u00a0(\u00f3\u0092\u0097\u00f4\u00b9F\u0095\u0099\u00f7\u009a\u00dd7p\u00a3\u0005]-",
         "\u00cc\u000b\u0014B\u00ae\u008a\u00dex"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         -4767890712733812657L,
         2468553862155211262L,
         1354605713345587786L,
         -7760309778725029018L,
         -7591464147189889129L,
         -6729743383032466813L,
         3403017927336330306L,
         5995829475202323534L,
         4990440024094027043L,
         -3020380826201251462L,
         4293997589144110110L,
         -4515513283987487828L,
         -403464415632617891L,
         5646155698109328343L,
         -2301242514832494880L,
         5666855217536789240L,
         4369056574632501065L,
         -561965753323505759L,
         2498925068987142575L,
         3983494675671115573L,
         3486721210793765606L,
         5851905208305460589L,
         -6161375979888033955L,
         -666276409254377613L,
         -4631756397599890033L,
         -760739398992500134L,
         4320705314858713455L,
         -1135415615238024546L,
         -5184304632730173827L,
         7485951798144824464L,
         8640084901132774823L,
         -3358214670302680878L,
         6333648200315505412L,
         6803551965715976165L,
         9158771955676055876L,
         2145498601797402776L,
         -1543610635318263811L,
         -5972400380310136352L,
         -5920451404129580713L,
         -5139780366026173363L,
         -2265064654472995249L,
         -4124443050922803987L,
         -712183029220225688L,
         -7517420969314911961L,
         -2111282772759472261L,
         -6639577225624280062L,
         2525699387927310721L,
         1682495763830064628L,
         -8807050546559897125L,
         -6079335506817555052L,
         -5188910859509830920L,
         8038054854057901931L,
         6289945912064396791L,
         29263939952905434L,
         4608616038679401574L,
         6053107054398716983L,
         8493344101369686074L,
         -7454316564345279986L,
         2410135283937681258L,
         336949324317050926L,
         3657343007860621292L,
         -4888426694607383034L,
         -7079033608901265780L,
         5472610947282897358L,
         597800363479162230L,
         -9113616475142709329L,
         2649014747095563745L,
         -7940463449068016259L,
         -4694863433237791176L,
         1593997100440552670L,
         4339248485861954577L,
         8741383183647678218L,
         177738316917418506L,
         -3492686369341094353L,
         8051816573829326948L,
         -1083629568124269746L,
         4867664782092101675L,
         8590188803556882644L,
         -6757744621959527890L,
         5453748401692358166L,
         -5787522397484772112L,
         3414620608265082062L,
         1275664190639934595L,
         2741600758133031060L,
         4852809983289043537L,
         5706202649877505009L,
         -7429675147229688884L,
         2713753861449241645L,
         4712624832483820809L,
         -5001964459184770687L,
         2077637374532906984L,
         3424111071264499496L,
         7106283263939894338L,
         -731789552048033781L,
         -5137468083195204772L,
         4247564983173807047L,
         -3272362977909568588L,
         5814517550449516182L,
         -4093423076468219384L,
         -2287153000083210265L,
         -6759614708692062465L,
         6883421140727138354L,
         850725819156770105L,
         7199995074633564991L,
         -7573391418189020533L,
         -5692023176397899320L,
         -2290553079594593086L,
         1252075057314493502L,
         -52077667509469183L,
         -1112300847720679100L
      };
      g = var2;
      Integer[] var3 = new Integer[110];
      h = var3;
      long[] var4 = new long[]{
         8089654031451936419L,
         4337754853035143488L,
         2519403984510377098L,
         7657974668183978437L,
         8608799934605727656L,
         2209819935910625921L,
         8883991033515015530L,
         5744381170938511624L,
         -8619306117302272970L,
         -4491632916636999778L,
         2304702788279743787L,
         90986520603308107L
      };
      i = var4;
      Long[] var5 = new Long[12];
      j = var5;
      Object[] var6 = new Object[]{
         "[0\u0010Hi$P?\u0001\u0007\u000e&E4\u0001L5",
         int.class,
         "\";)\u0005\u0002A\";>Y\u000eN8p>G\u000e[?\u0001j\u001fY",
         "imX>\u001bcimOb\u0017ls&O|\u0017ytW\u001d\"@2",
         "Ti7\u0004fu_f&K\nvQd$\u0004&",
         boolean.class,
         "i/z\u0018'Cb kWOCl/x",
         float.class,
         "\u0002\tYn79\f\u0000\u001ef0\"A\u0001S'\t'Y.DI:\u0005]48I\u000f\u001e\u000b\u0004Eq3\u0017\u0003\u0019\u0000;n\u001f6\u0006<02\u0007)<\u000eW?$=%\u0019z*2<-\u0002u*\u001c'65r0\u0015\u001bU\u001eOi1\u001f\r!H\u0011\u0012\u0007\u00004{\u001b\u0018X?\u0005Gj\u0002\\ \u000eK?\u0010^6GP1\"\u00046?tg",
         "\t+yzx\u0018\t+n&t\u0017\u0013`n8t\u0002\u0014\u0011<b#@",
         "6<W-F\u00186<@qJ\u0017,w@oJ\u0002+\u0006\u00124\u0012H",
         "\\/=7_,R&z?X7\u001f'7~c\u001a\u0001+v\f^/t\u0012Y*}$_&W\u0012y!|\u0006W\u0014f&hxZ/w\tu\u001bU\u0019G!K$%\"r!\b\u007fIb_6b'ecD$X\"Vm`\t`~Xh\u0005\rT$e\u001e`\u001bw=c\u0018]v\b\u0000i\u001f\u000e\u0000S#%?\u0006 [\u0005!6|",
         "|}\rj!\rrtJb&\u0016?u\u0007#\u0002:\\_qC\u001c/pQGP|\u0015gLV]\u0012\u0011%IFPp3E\u007fip\u0003\u0017shT6\u0010\u0014rkT^z!y*eA>#w`dF;\u0004Po\u00151\n HQWu{ZeRzn)+ZMvC\n-UAbi\u001d\b[|TR~!U*\u0011w\u0006",
         long.class,
         "@_AP>ANV\u0006X9Z\u0003WK\u00199A]C\u001bu1Xh\t m`cZb!NnwEv\fD'\u001byk\u0000v\u0001v}V.y2|\u001f^\u001a\nnCt~\u0019M\u0013^xQY\r8oJq\u001cZ\u0019Z|n\u0007~\u0007|X}\fjco_I\u0000\f\u0016\u001feN\u0005O<IIv\u0001s5JI`\u001aR\u0001",
         "T.QBrUZ'\u0016JuN\u0017&[\u000brp\n \u001afQj\u007f\u0006,XJc\n%7A\u007f_l%\u0019Dix\t'\u0006a*BR\u001a<U]\b\n(;@i\rn\u001d\u001eUy_]3*KK\b_{5lU|C}=Fnl\\\u00199ea\b|\u0006.z*\nt.,\\({h=\rGO\rQ{\rZC",
         void.class,
         "Ts\t<bfZzN4e}\u0017{\u0003u;^wLS\u000b8h||\u001e&80\u000b$O:GsSfs\u001f]f\nSo\u0016CyKqT\u001fx`@[k2bDcfL$Qg\u0001~\u0017\"?a}z\u0015\u0000j\\MBaeJbvuC!M;cE\u007f\u0014SYpN\u001e\u0017BBv.\u00116zqTy@\u0018o",
         "){D\u001a\u00180\"tUUy>)\u007fQ\u000f",
         "2x\u001dD\u0010\u00032x\n\u0018\u001c\f(3\n\u0006\u001c\u0019/BX]DX",
         "q\u0002\u000b'2\u0013q\u0002\u001c{>\u001ckI\u001ce>\tl8N>nI",
         "#D\u0004\nBP-MC\u0002EK`L\u000eCn|9dO\u000b`\t\u0001LoTGx!E{\u0001e\u0007xfN\fRn<\u0016]\u0013\u001eQ,RB1bz\u0000GL ip\f\u0016_\rip\u0016eM\rJl=@~ jh\u000bVC_fv\u001fCA&a\b|FB1\u001df:q`\u000bLYzt\u001d*gZ\u001a\u0018o*j",
         "^e\u0014Wb(@m\u000e\u0018*(Zg\u0016_#3\u001aT\u0010S(4We\u0016S",
         "nV\u0006B[+`_AJ\\0-^\f\u000bg'Zc\u0011]\\|Tpdj|\u0012Btb~t\u0005ReN\u007f[v2Z\\KP\u000e0i\u001e\u0017E>NQr\\Qp2EE\u001bw\u001djwqMC}w\u0002ce_pN\u0005d\\Y>`c\u001eit}D\u0003\u001d\u007fu%yi\u001eNq\u0014a\u0002l\u0018gsoGZC\u0006",
         "UVXIf-[_\u001fAa6\u0016^R\u0000G-WE/CX\u0012HQ\u0011`c \u0000}\u001elF\u0015Q}.\u001di-^]\u0001\\= Ap:Cg\u000fbY\"\\w&Sg$\u0016[(sJ#\u0016h3R\u0007\u001f\u0010n\t\u007fC4u~-~v#f>'\u000e|CL8;Qw\u0011\u0016U\tm\u0001$oe\u0017\f[5UX",
         "L(cd\u0010\u001aB!$l\u0017\u0001\u000f i-8%\u0012|\u000fO\u0011\u0017su\u0003LI\u0016O\u001a4a\u0017FTt9E.\u0016m!/[\u001d\u0019\u0014%\u0006?\u0003;O!)qM!b\"/{LCj\"5m\u0017\u001ei\u0000\u0003[\u0017\u0000\u0019x<n3@B\u0006zYLEP\u001ezC:\u0005\u0019\f\"H+\u0006y9 J\u001cA\u0016!u_!",
         "8\u0012]0=\u001b6\u001b\u001a8:\u0000{\u001aWy;0c9A+\u0004\u001d\u001aE#:\u001f!/\u001a\u0010\u0012'\"1\u0015)m\u0011L71&n\u0005 m'4<?\u0019/\u001e;\u0004\u0010?\u001b\u0006<h\u0010?\u001b\rD90CdE1\bl\u0010\u00193\u001c<.#\u0013>\u001fd$E/\u0002\u00199\u0006;\u0019\r1\u000b \u001c\u0018\u0010F\u0007\u0010 l\u0004 (\u0002",
         "\u0019`/\u001bvf\u0017ih\u0013q}Zh%Ro;%6f!y}\u001a<hCG9;vW nL\u0015QE\u0018eYLWg@.D8Kx\u0013T@ 6i,ie2DQ\u0011+n-Tr@I>\u001eOb7LnEIP\u000e[^@\\y (\u007fLtw\u001dYh,Ii;Jn;78,\\S\u0001lq\u001bm",
         "\rfs+3F\u0013nidnG\u0015bd'3z\tsV>oV\u0006j",
         " x[(\u000e\u0012 xLt\u0002\u001d:3Lj\u0002\b=B\u001d5TJ",
         "BU|\u0007+\u0017\\]fHv\u0016ZQk\u000b+1\\Fo\u0007h",
         "sj\u000f\u0002\u00004xe\u001eM},kb\u0017\u0004",
         "~90\u0012\t\u0014`1*]A\u0014z;2\u001aH\u000f:\f):I\u0015R-(\u0010S\b{6",
         "YO=I<5YO*\u00150:C\u0004*\u000b0/DuzWe",
         "T6a/\u00069Z?&'\u0001\"\u0017>kf\u0004=~`~7%9\u000b<}1&:]\u001a!.\u00010t<\u0002\u0017'\u0002\u0001?\u0004\nW\u0010N2\u001e\t\u0003\u0015\u0001#\u0007t$:C\u001a\u0005\u0001-=t\u0015<{;'L \u0001$)?_e&(8\f\u000f%\"4\u00188A:\u000e/\u001e8c\"!\n<\u0018[g>;\u001c\u0001k;.\u0011(",
         "u\u001elBo\u0015u\u001e{\u001ec\u001aoU{\u0000c\u000fh$*_;",
         "\u0010\u0010l\u0001Bb\u001e\u0019+\tEyS\u0018fHo_\t2.$Ic\u0012:p*~8\b3\u0017XXO,\u0016t+\u0012?)\r\u0001_Nj\tD-%\u0013_/%\u000f\nM8\u0007\u0018\u000e+G8\u001a\u001b%\u000fRy38\u0004-rx\u0011>'\bNz;-\b\u0000FW\u0014\u001e'+\u001d[\u0017\u00024\bCE+$\u000b\u0016ybO\u0016q;\u001d",
         ">:2\u0011*k03u\u0019-p}28X!]\u0014m}\n+@b\u000ek*267\u0018T%\u0016C%\u0011%\r\u0011B9fO\u0018\u0016f\u0002\u0019E0sb)5.\u0006'k7\u0015I\u0006\u0012R\u0001o~3\u0005m=:n\u0011\"`\"0N:\u0014mf(Y\u000br3\u00151X\u0010wB\u000bhE\u0013\u0013G\"\u000bJ\r\u00005*jV3:",
         "\u007f*y\u0013T\t\u007f*nOX\u0006eanQX\u0013b\u0010;\u0005\u000fR",
         "e5/\fE\bk<h\u0004B\u0013&=%EyS=\u001fw3m5N&E\u0003VQj\nH&[>|\u0014Q\u0000G#;1l\u001b~\t?85 MRk\"e#F3_\u00007\n\\\u0001efm\u0002N\u000b<byPt>Dau(h\n:\u0017J4\u001b?Z\u00160\u0005T\u000fq\u001aF,\u0019\u0013g1EPc>}\u001co&|",
         "@+|N\u0011\rN\";F\u0016\u0016\u0003#v\u0007?$d\u0002\u0015DA\u000bw#\u001fv\u0011*y>\u0003\u0015I\fhy?\u0013\r%B\u00074{,\u0014@)g\u0013 \u0018c)#YH\u000fw,=EJ\u001a\u0015:3G\u0011'J\u00065W0UDw3\u0010;\u000euw\u0001u\"U\u0018w9r\u0013\u0005u+\u0007V0SU#bT=QE\u001e:z\u001a",
         "%'4{\\g%'#'Ph?l#9P}8\u001dsl\u0007;",
         "vqES\u0010Xxx\u0002[\u0017C5yO\u001aHzMfX[3m|L\u001fs/]z,?|)\u0001x|)g\u000bOX#*\u0007<M^p=M\u0014[nA>{\u001fQ) .\u000e\u0017Fw%\bM\u0015\u0000j ?rLuiY\\V\u000b`R%\u000fG>CWQ;L\u0000pLX\u0019l\u0014S-p\u0006{\u0016__,\u0013\t\u0010",
         "|\u001b&?Y\u0015r\u0012a7^\u000e?\u0013,vh9|1C\u000b`?z:|\u0000\u00001fJ>\u0017@\u000bx\u0007Eb`L\u007f,o\u001a}>%\u000bek\b\u0000~<P'W;S\u0006Ac\u0002\u0017H(Z:a\u000f$\u0018`\u0018s;p4ed\u007fKf0kc@>]-fe\u0004N#F;\u0015QBA(<\u0015H/S8c\u001b~",
         "\u000fvv@52\u000fva\u001c9=\u0015=a\u00029(\u0012L3Ykn",
         "gWh\u001aO\rgW\u007fFC\u0002}\u001c\u007fXC\u0017zm-\u0003\u0012W",
         "\u001a\u0018Q\u0001\u0014/\u001a\u0018F]\u0018 \u0000SFC\u00185\u0007\"\u0013\u001cO",
         ";v&}Z\u0000;v1!V\u000f!=1?V\u001a&Lce\u0002^",
         "'v\\\u0018\\\f'vKDP\u0003==KZP\u0016:L\u0019\u0004\u0007\\",
         "Bu}W \u001cBuj\u000b,\u0013X>j\u0015,\u0006_O0J~D",
         "Oo\f)7AAfK!0Z\fg\u0006`6lNKp5o\u0018flc\u0006:\u0017xYN\u0000,t\u0012i\u001b\"h]opH \tWfaI*9Z@_n0\u000b[sZR>/@[Bx\u0015-\u0018oaMw\u0015FG2`\"0mrCR\u0001\u0004]dmt|/|p?\u001b\u0012\u0017da3S%\u0007mSGc\u00146",
         "\r&ni\u0000kK/ikd0\u0014qogd#\u001ev{r\u000f%\u001f'\u0014`\u00069A.f4\\?\u001a\u0016",
         "\u001b9]\u000f6Q@6Eu5S\\\u0017E\u0011)X 1B\u0015;MK7CDT",
         "cU\u001b\n\n<xW\u0003\u000esg&\u0004\u001cE\u0014~Fp#F1Zpu jI?Sr\u0019]-sSD\u0019u,m`D:v\r>fb\u0007}9RqH]e\u000bief\tP\u000f|HH\u0003MNxLT[\u000f\u000e8vp\\k\u000bOrS\\{7y`T\u0003Y\u001dHNA;\u000e6S7\u0017\u000bO\u001el{e44\u001f`hB\u000b\t\u001eec\u0013fL\u001dbeP\rJ\u001c3\n",
         "A\u0012\u001ftG)@VHbw,\u0006\u0007Bi08LGN]%\n\u0017vpjLth\u0012Sv\u00126\u0013Q\u0012})\u0006\u001aNOSJ\fT\u0011|W5\u0003xgbJO\r{ui1\u0019sT\u0012\u0012d.'G\u0014\u0019g%/C\u0013o68\u000eMS]AN\u001bsS\u007ft\u001c\u0004g\u0016l`\u0006+JO^|72ol\u001c\r\u0013-\u0014DZ2G2\u0017G\"u\u0019)ESIs\u0018x*A@oFqX\u0015\u001ai\u001dI",
         "1mA<pA*oY8\t\u001at<]@2\u001c5Q~ZG:\u0003oeS2\u0019\u0018vPoT\u00196sFH1\u001b)V\u0005rj&\u0013br82\u0014\u0014wF=V!1bVoe\u000f\u0005|d8gG\u001a[zL{A\u0012qA\\d%\u0016RN8D:\u0001M\u0005:L\u0012\u0003k\u0007KP\u0001\"p`=iG\"ml\u0002q\u00118\u007fDiw\u0010i\u0010Dli\u0010 {Bm8\u007f",
         "N*R\n\u0013\u0007\u000ex\u0000M(\u0001\u0019m\u0004uw\bu\u0004\u0007NL]g\u001bFF\u0014?Q<W\nX\u0004\u0005=s\rZ-p&N\u000ew;x{\u0007\t\u0010-K'CuHUM*XLo\u0000\u000e\u0010\u0004}\u0012+L-\\\u0004s\u0004\u0004}\u0006~iT[\u000e\u0003~SZn;\u0003\u000fP-r\f\u0002}N[D\u000b\u0003p\u0015\ts9r4S\u001dHpBXA\u0015X.<",
         ".`;Vw\fx=z\u001f\u0019\rz~$Cu?):y\u0014\u0019R|\u007f%\\aY-d8$",
         "-,+pm0*6!)\u001f<}cQFo\t\b\r*mP\u001b;3!mG42\u000eFPE<:1\"WZ\u00008\u0013ztX#l\u0002'SX\u001d\u001f\u0012}l\\71q'KN\u001c;,%g';2\u0006vp\"\u001d\u001b6\\Se2!\u0015rP\u007f+\u0012u$qo4=\"{_{b!rxyt28~b\u0016#`j~#jzf()\u001b",
         "3&\u0013P/\u007fg)\u001bO\u001eU\u001a:{\u007f\u007fl1!\u0017t#> \u0002uj!^\u0007%NU{?c\u0002M\\o?\u0007\u0002\u0010NW\\/\u001cz\u0013a^\u0017\u000fCEcc\u001c|@\u0012Pj\u0010%eTR}\u0007-wrF|\u0001\u0012\u001bdZb\u001e}HTlib\u0001MsNA0{{u^l\u0014\u0005Z\u0017^w>\u000ej./:4\u007fEMc~9}*Vpg1:APq6^",
         "\u0006!&=\u0005y\u0002\u007f%$?bPj\u0005f\u0004\\\u0019$\n\u001bf?9$4+pa#v\u0003oT_\u001c\u0000\u001c\u0004`z@z\u00066\u000f`B\u0007y7M;\"\u0000\u001c\u001ftL'\u001etk\u0003HG\u001e\u00051P`C<z&B\u007f=zy\frH9\u0003)f@d\u001e{.;m\\0!\u0003m\u0000wC\u0017\u001f\u0012CD\u0011'.VGi\u001c)<=AhMFxo\u00046D:!iFa|",
         "$Fl'MxrQ-+&y9\u0011P0ae_Cx3V&+pU\n_mus \u0004xy*^@6[_yxY\u001a|AKWU\u0016W\".Qwm\u001c_KP$l^LKZM3\u007f\u007fMBg2Bzmcq/\u001emqtB.DfsPn\u001eD%~Ms\u0010oU.rZh[V$`SU^ruRd>Xs$= l\u001d--Ayj_z\u0015",
         "G\t\n*RjP\rNm+p\u0013\\o/uzU\u001f\b|nJ\u0006/\u000b|vKC\b|(QeVOOiMO\\\u0011vvYRc\u0001ty\u0013/E7\u0002MRyA\"rqGQo\u0010~|\u0013%}\u001dm\\\u0014W_,PgUWC\"solYf\tq\u007f\u0016kT3zi{Dt2pr\u0017[oI\u0003\u0015S{_\u001fK~Uz\u000ep\u000f,\u0010$\u0007\fV*Rs?",
         "?\u0012-9<-5\u0002,j\u0007hb\u0006%x\u0007ja\u001d'|ll`LHnep>E::?ve}",
         "S\tE+Q\\\u0005\u001e\u0004':]N^p3E\t08u\u0019sD:7n`D|\t*~`d\u007f\u001a\u0010Hgqu\u001a/~\u0017\u0003[(BV\u0004}A\u0001\u001f\u000ff{^\u001f\ne<_A\"HK%\u0004V\u0004-E0|r>*j:\u0004q\u001f\u0012u)dG\u001e3\u00058zC\u0019\u000bw0\u0006w9;g\u001e\u0000w\u0004\u0016yYBV\u0002\u001dM2DWSrM7ZW\u001a\u0019K6\u000b8",
         "yh\u0017(;\u001dxuV+\u0006Dc[Cig[u\u0012P{fJ`yVz7%$+\u0013$>Y}-Qs\u0006",
         "Cz\u0012sg5Xx\nw\u001en\u0006+^-Gzkb\t\u0012 2Qh!3zE\u0011Z\b\u000bR7Nw\u0016|rlu=\u000b\u000bqu\u0013j1.oevv\u0013/Lei@P\u0017ShK}0/\"qCF\u0005!r5vuV\u001f\u007fwT@\u0014\"CUTm\trQS\u001aj7\u0010dZue35Ejd7\fMfeJh\u0017&`d\u001b\u0007\u0017#~dRl\u0011\"/\u000b@e\r|&y\u0014?\u000b'\u001e",
         "`f)\u0010>Vjv(C\u0005\f|%%m~R\rT-cL\u001b\u001bv1O5,1v\u0010}\u007f\"/W0Ia\u000eaD\u000et\u007f,77}\u0012D\f\rn.j>2\bT1I:84t,_J\u0011m9\b\u0017z ,r6mN&lR4RK\u0011>c)OK+\u0014J\u0000qg'au\u0014\u001df\u001b\u0001S|-4T:4#Nx\u001076LUk\t?q'SjXP5u\u00164Q,lsTci",
         "j[\u0005Ry\u001ck\u001fRDI\u0013l\u001efB-\u0001lbSJs\u001b9\b\u0003K(\u0005\u0001",
         " J0\u001fH!;H(\u001b1ze\u001b\u0011a`t\u001b\n+}W~)T$APb\u0007f\u0014D}e\u0015YqLL%\u0005|\u0014]}y1^5^xT&r4\u001aPc4eu\\\b`\"e|~TZ\u0002f\u000f\u0019jcvJ,~[r\u000el<xaF\u0013R\u000bJRM2r*xMD'I6\u001e\u000eY\u0003V\b!_./H \u001aH$9IM\u001d\b$x\u000f1D\u000ef/75OQp1\\3N\u0000\u001f",
         "eiE\"C\u001f>iGqy\u0004h)~y8\u0007}QG{E\u001ez`\u001drH\u0005\u00013@&\u001a\u0007n>R#@a",
         "\u0019\u000e\u0007(z=\u0002\f\u001f,\u0003f\\_&VRh\"N\u001cJeb\u0010\u0010\u0013vb~>\"#sOy,\u001dF{~9<8#jOe\b\u001a\u0002iJH\u001f6\u0003-b\u007f\r!Bk:|\u001b!KIfF;\"8.X\u007fO\u000e\u001bIin7(\u000bOSZ*\u0016<}`Q\u000b6\u001dO\u007fX\u001e\r\u0001)<E:\u0012?\u0016{m\u0010\u001c\u0002}}lAs\u0002xcl\b\u0018\u0004y2\u0003\u001dL\u0004pb=\u0002I\u001bk\u0003i\u0012\u0011K.q=H\u0017\u0010\u0016",
         "6P/\u0018[h`Gn\u00140i+\u0007\u0012+}<{d\u0016\u000b\\r\u007f\u001bg2kM>J\u001f5\u00000YFgROJfM\u0003\u0015Hehu\u0010 NP^\u0014\u00036j^bU<,iQ@J`(jT6[\u001c#JTnN4R\\<mE-\u0006BRyk\u0013\u0010`0?wbR\\GdH\u0000,ShJ\u0012=jHbgD'\u0001Nc6+5\bR=?YaRTf\u0007",
         "\u001dx)\u001a`>K%hS\u000e?If6\u000fb\r\u0019%oU\u000ef\u001d!gPr?\u001bc0h",
         "UdK:O?\u000bf\u0017/=3\u0019vi8V*[8\\+\u007ff\n\u0004p\u0002\rm\f\u0004\u00179E6t7`-d:P\bN\u0013g7\u000e\u001eB;~,t5I\u0010V4R\u001bu\u007fm$Kc\u0013\u0012}?g!J&D\u0013|?~$@\u001cG6P\u001dQ2\u000b\u0019\\\u007f\u0005mq<O\u001fY\u001b\u0004\u0004\u00149c\u0016s\u001cCB\u0001o\u000ek\u0016>XiL<.",
         "U#\u0016j`M\u0006{Uf\\F\r\"F{\u0002A\r8B\u0007`Y\u0006!\u0014k&VS./",
         "3\u0019\u0005\u007f\u0016Be\u000eDs}C.NMq6J~>%6BfIS\u0005j\u0005Ar \u000bV\u0007Y|\u0010\u0010P\u001bz[\u0007\u0017M\u0005l|\u001aMb\u0010x8\t\u001c3\u0010gz^Nk!iZ\u000f'j@H_/?<G@]S\u001aR\u000fyo\u00121w\u001aWh_\u0013J\u0003]d=\u0004u9CC;\u000fu\u0005^n&\t\r\u0005Hb\r\rf\u0003I3bI4F\u0017:\u001e\u00102\u0004@\u0002",
         "=;\\dN\u001ck,\u001dh%\u001d l\u001dX\u0014'K\"uqgA<+CQJ\u0012l\u000fUQ`\u0003U&\u0011FgDq%gd\u001d\u0002i\u0000RtA=HyH}A 7\nqde%a\u0000V,\u001b!P\u001e}G\u0015)lzc'\u001f;j+I|_G2\u001cJU\u001a'P!`i`\u001a}\u007fHfn&p9U\u0016]\u0016l/T}[\u0017=@\u0010/\u001eI4<I)\\\u001e\f",
         "\\;X>\u000b)\u00022\t)b'\u000f%\u0005>\u000e\u0015_e^ib:\f9\n!\t<\rhefY'\f ]4\u001e2\u001dY",
         "p\u0001'7(zp\u001d!+\u0010vcQ#8.s0\"5\f p\"G\u001a\u0007^W\u001d1\u00000}n\fA1\u0013k*\u0013\u0011 \u0017Mb\u000e$/\u0015Lv1/!.t\\/:%5v~\t\u001b15ba\u0003\u00188\u0017^W\u0003/\u0010+)]1\u0004>)@R,\u0018:\u000bqp\n0\u0000\u001dqC\u0015E=fR+\u0000\u001e\u001fWh}/\u0012&<n|~}b&\u007fwt\u0011$)*xO",
         "sb]U\u0004\u001e'mUJ5\u0000ec9Vj c:<ai?]o\u0003f[:O{\nRi*BZ\u0005wG?wA>sv>'I\u0001\u001aY\u0005Sl\u001duW\u0006!a_jj9&A[ah\u0005z>\u000fm[6EjXs\b\u001dTx\u001aY\fZPm fQ)d{;YY\f_]*fO\u001ceb\u0016+^\u0007$a\\A\u000e\u0006\u007f\u007fdAW\u0004/>\u0016\u0015\r\u0002t\u0006",
         "\u000f~2XKDQwcO\"J\\`oXNx\u000f#2\u0004\u0018/IroPZDOs>?",
         "rTEK\u0007#$C\u0004Gl\"o\u0003o_'v\u0011qrP\u001e{\u0013EZ[((\u001fE[UP 9lNF\u00027\r\u007f\t\\6$\n]t\u0007<6=hG\u0001U7rKgV\u0000\u001b;\u0014ir!$\u0011e~R,$|wtHU93JLF >\u0005\u0016KcP\u001eri{r\r{\u007fqhU\u00158xOm9\u0014)#@MR\u0012(r/Y[\u000e-.\u0012X^\u0005|C",
         "dzD\u000f/B6=Q\u001eV\u001f6=A\u0006:-f~\u0011[hz+3\u001bZi@&\"G\u000eVFbz\u0010Y*\u001fd8Ga",
         "~m(btfeo0f\r=;</-j$[H\u0010.O\u0000mM\u0013\u00027eNJ*5S)N|*\u001dR7}|\t\u001esd{Z4\u0015G\blpn\ru3x^:8q&Up0%0\"QlhgpbkHo\u0003u\u0015oko\u0013I#}l01c\u0012Sy\bfH\t*/8'`6f]\u0007\\u6w\u007f-7s7&\u0010-2m7o{+3<X}r7m5*)(16\r",
         "P\u0001na`\u0001\u000b\u0001l2Z\u0011U]u0 \u007fZ\bo\"7DM\u0002y#Z\u001b\f^5g$@\f\\f]",
         "\b4AX\u0019&\u00056DId|C!$d5r=0\u001ex\u0002x\u000fn\u0011D\u0005d!\\!A(c3cDI\u0019##F!X(\u007f\u0017d\u0000[-R\u0000H\u0001\u001f\u0005e\u0012_@Y]f\u0004_I{\u0001\\$\\:\u001c?ePp\u0019{\u000et(V\t}4@5h>O\u0007K\u0014H\u001f}\u0018B\u0001s\u0003\u001b[_%l=$\u0003a\u00043\u0016T\rp\u000b=x\u0018]\"^5\u0004A[`\t\r",
         "\u001ec\u0017;\f'L$\u0002*uzL$\u00122\u0019H\u001aaOjN\u001fX8L:\u0015fS!\u00183u#\u0018cCm\tz\u001e!\u0014U",
         ".^^K\u001dDxI\u001fGvE3\t\u0017G&gU\u001as\u0000&}]ToE3qekCd\rMF\u001fcD)\\fzBH-MpOgZ\u0018\u001bStvg2f@TkB?gVokf/}Mi\u001f\t.KfWoK\bi}@`v\u0010|s\u0015d\u0001\u001ai]\u001e\\u*J\\dHP,et~L9\u000eN\u007fJVR\bO.%D[\u0014\u0011'W\u0010\u0001\u0012J\u001f",
         "%\u0019r_:\u0002{\u0019|B^\u0007:\t!V;|\"K+\u0003d\u0002yK)P^",
         "ZWvpQ]\f\n79?\\\u000eIieSn]\r63?\u0006XPg{\u0007T\u001fEv\u0002",
         "h&h\u001d;c:a}\fB>:am\u0014.\fh,5BB75\u007fg\u001e\u007f60t6s",
         "n\u0016\u000b\u0007'88\u0001J\u000bL9sA<<\u0010,g\u001d\u0010$(2\u0001)\u00164\u0013\u0017 /K\u000f\u000e\u001cf\bA-&ed\u001f\tIr:\u00055\u0002*>'c*\"N0%\u00002J0p>\u0018<5:\b\u000290\u0019*&\u00001\f+\u001aq2<\n'6-5f\\\u001e\u001c}# \u001d\u001cO!\"\u001a]'(\u0017 .\bFu42?\u0002\u0003\u001e23nm\u0017\u0017.62P\u0016\u0012%g_",
         "S\r\u0004JMxB\u0019\u0018\u00186pH(\u000f\u001cYu^\u0018hO\u000f*\u0002L\u0014\u0016\thUt",
         "7{G?2Ai{I\"VD5c\u0014_.Q4~\u00014(Pe\u0011",
         ")\u000bN.F0hYSnx18EuT\u001f\u001f.6{UI\u0015p\u0015JW9j[\r\u007f_\u0004;S\u0016tiH>f\u0005MP6\fy)YJ((d&my\u0018\u0017T\tKU\b4K\u0012LoA\u0005T8MW4ke#\rS\u0019\u0019y*_}\u001b\u0010i\u0018zY\u0011mZWNj\u0005\tK\u0019VN\n=D\u0010d\u0014\u0000:t\u0006N\u007f\u0006;%i\n-Ce,\u0015S+\u00012\u0014",
         "1VSpfc \u0005\u000el\t?#\u001b_se\rtV\u0006%\t%5Z\u0007ko7\"^A\u0014313\u0006Gl8`(\u001b?dl!?\u0019]%dg2g",
         "\u0015\u000b<\u001d..\u000e\t$\u0019WuPZ1\u001e\u000eP@2zC1}\rG8N\u000e\u007f \f#|\u0010a\u00104\u0007`(S7.\u0003b8M\rF\u0019b\u0011P0\u000e#\u001a\u0006TD,~z&J\u001d\n\fq>*-\u000f\u0004xfR MqGoq\u0019\n}]-uFL\rG\u0010z \u0007pE\u001eL!O#X:,09:#;r\u001e\u001c,\u001e:w\u0015MA[9p\u0013\u000e*]8!|\u000e/C8h\u0017\b.\u0012W",
         "u'-O:B+.|XSL&9pO?~uz-\u0013h)(/.H7Wv/ US",
         "\r\u0011!((.[\u0006`$C/\u0010F-19;\u0000$10\u001dz\\Z#6\r\u0017Z\u0004\f\u0010s2|4?\u0019x0V\rn\u0016\u000fun!\u001e\u001e21a1/#>7_'a;!\u001aC\u0011\u0015%\u0005zE\u0003 c~-W13\u0018~\u000b\f\u00010'ste\u0004\u0003k-(^336y\u0000l\u0017\bf1\u0000V\u001blZ/(^\u0000<g.-UQQ\"-*S\u0012:$,{<\u000038rrNTi>)J",
         "he@VW|\u007fa\u0004\u0011.f<0\u0000\u0012Og|[\u0018\u0004l}UP=\u0014Js|V=\u0007wDB,D9dAiN3\u0003B]h]\u001eY\u0010_\\W\u001e\u0017UCmB5'`2Jx',bX*B27LqH\u007f\"\nc>h|=U|dl^\u0017PbXnX78nIVa89Dlrv\u0010iBarv\u0014TCdy'y\u0011@c\u007fd\u0012\u0017A2\u0010 @R\u001f;lyF\u0010H\u0003",
         "\u001eX>\nG0EW&p_9[E5\u000bHT]F/\u001f]?[G~p]:EG7\u001b[;\u0014(",
         "R\r\u0011b<4\u0013_\f\"\u00025CC+=g\b\u0014\r\u0003\u0004e\u0013*-\u0016\ty06 \u0015\u0005~\u00120*12\\*\u0004\u0003W [\u00145^,?=33+\r\u001f8=,!Q\u001aP+%=7axo^Q\u000bfC1\u0017?\u0019\u0019?\u0002>7\"&:aV\u000e;?e W*1\u0006z31&,a~\u000f\u0014S$Xz>\u000f\u0000\u00113|?^o\u0003:`aW\u001dW`f:o",
         "j5\u0010P?\f<hQ\u0019Q\r>+\u000fE=?hnR\u001eahm5RE8\u00033<\u0003RQ",
         "j>3;Bfm} h-l>.\u001b)u`_L\u000b\u0018\u0012m|f\u0011\"od~{z'hOT^;?ogWa(\u0018H4wA-`\u00126VD\u0007fw8]3\u000e\u0000wOO?;4t0Q_46a5H~\t\u0006axrZ5\u0019\u0014cH]r\u0012nrYdu&Dyra +J@T`1Y\u00122wl2a@ub}K!Ci}z 'B8\u0012>rb\u001c1ngt K\t",
         ":\u001216\u0003\u001flOp\u007fm\u001en\f.#\u0001,=Hqym\u0011a\u0012\u007f|\u001fE;\u0014$D",
         "8U{M-\u000fcZc75\u0006}HpL\"!rYgLO\u0013mEeO$\u0015l\u0014\nO!\u000bl]aI Z\u0003",
         "dN)\u0012\u001b\u0000!B,Eg\u001ctPsI\u000b.&\u0012,\u0011gF\"I}W_\u0014e\\l.",
         "\u001faJ23\u0012Gt^%J\u0007BxP6#\u000b{vP&'m\u0019&\u000fjr\u0011@ M=J",
         "r\tW8a\u0015'^\u00068\u000b\u001c1\u0014Pzh\u0015!f\fH@6Wu$fH\u0005X`\u000f?Q$P]\u001aDU?@\u0000+0R2R_VQI\u0000[q7HG\u001b&\u0000\u0019EA=-S:`3\u0014ZT\u0000_lE$V\"\\y\bM[5\\lI,|)DG\u0018RdRMF$q\u0005U\\A#Y\u0005*\u0001s\u0017}W\u0013ju\u0016,8W80H%D\u000e>r\u001f\u001d",
         "0+Z\u0012\u001431dC\u0006wj#gX\u0004\u001bXq%\u0001Zww {W\u001b\u001cq!*8\u001e\u00155rgA[\u00190%\u001b",
         ")}?@;0\u007f ~\tU1}c U9\u0003.'|\rUk+z.Km9lo?2",
         "Y5\u001eUuzS`\u001a]J}\u0014v5c:t\u0002\u0014\u0005GvhE%.{\u0000jC\u0015)[\u0012[Z\u001f.uzISbG~$|~jG^\u0001g{ \u0017l&@\u007f\u0002*t)\\\u0003>JC\u0010'B\u0013\u0015y1^Bc)z:qX\u001f\u000b\u0006zS\u007f\u001b2\u0006\u0003IjgIn1[\\g\u001eU\u0000vgb3>v!\u0003kOB/'A<w",
         "(~*9T'%l/c237y\u0012\"\\(%dy$]yJ",
         "\u001dcVqoPC:\\$\u0000R\u0016%S*l`Be\bq\u0000\u000bBb\u0002u|RD UM",
         "\u007f#+\u001a\u001a\u0005-d>\u000bcX-d.\u0013\u000fj{!sK_=,z,\u001e\u000e\u0000-\u007f'Oc\u0001y#\u007fL\u001fX\u007fa(t",
         "j2*[d]q02_\u001d\u0006/c7\u0001Z\u0012e#;5O >\u0012\u0005\u0002&^Av&\u001ex\u001c:5g\u0015C,3*:; &}u\t?_)Q\u0003\u0017\"%'R\u0011\u001cYsY}vg\fD\rnpl\u000fO\u0005jw\u001a^R$d7()$1Z7\n\u001cv.Nr\u0019\bl\u0001c++\u0014]\u0018F\biee\rc /\u000ec\f2O/\u000b}\f{$)\n,c{!7\ne\b} fe",
         "Ce\u001a)K>Iu\u001bzpd_&&t;c6W5K\u0010\\\u0010W\u0016j\u000bFMVOP\u0013d\u0012P\u000fw7sJT&X@O3t\"p\u0013k2Z$vOh>N\u0013_?<>0Dx\u0016H\u0017{\u0019o\u0015O<MG$\u001b_\u0017m\u000e-LQ\u001aq;,!@?U-S/q,7&PJF.kO\u0014A<\u00197\u0010w\rx\u00145\u007fl\u001ea\u001cr\u0014j\u001f0s6F/A9\u000fo@m\u0016\u0001",
         "\u000bO:6z2_P95\u0002s\u0006Oy4EcoSj9mu\u0004Ukh\u0002i\u000b\u0015k!==\u0014\u0016hY",
         "7v}\u001d@,($+DzpijKe+~\u0017{qy\u001ct%%~E\u001bh\u000b\u0017N@6o\u0019(+H\u0007/\t\rNY6s=/oZ3^*\u0003n\u001e\u001bi8\u0014/XCj.\u0014&z\u001fP\u000e\u0017U\u001d!iz;vz\u0010x\u0002\u001df|*L\u001f#QN\u0019G>\u0003p|\u0006N+8l\u001aES\u000f'R%\u001c/ zxBBv*/\u0017\u0019C.t~k@El#F",
         "5\\\r&;OcKL*PN(\u000b\u001c\u00134gTY\u0005o\u0017a~}#\u000f?Hih4.\u0013G8I4\r\u0011\u0014dz\u0014\u001e1V~i%1!lg^\u0003\u000e9TB_MjaNB^#-jSDV\u0001*\u000eiKl=7iii\u001a\u0007m)\u0014VHE\u001faNXW\u0016\u0015\u0000mfE %jE4dCT(EdH\u0005?.D5'Amk\u001a<[\u0018k)M\u0004",
         "\u0018Oif\u000b(N\u0012(/e)LQvs\t\u001b\u001f\u0014/)ep\u0018\u0016',\u0019)\u001eTp\u0014"
      };
      m = var6;
      String[] var7 = new String[122];
      var7[1] = "java/lang/Integer";
      var7[5] = "java/lang/Boolean";
      var7[7] = "java/lang/Float";
      var7[13] = "java/lang/Long";
      var7[16] = "java/lang/Void";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Mainhand";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Auto totem for main hand.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "SwapDelay";
   }
}
