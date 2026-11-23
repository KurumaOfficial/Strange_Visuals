package me.mioclient;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1902;
import me.mioclient.mixin.MioContract1980;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.MerchantScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.SelectMerchantTradeC2SPacket;
import net.minecraft.network.packet.s2c.play.SetTradeOffersS2CPacket;
import net.minecraft.screen.MerchantScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOfferList;
import net.minecraft.village.TradedItem;

public class AutoTradeModule extends Module {
   private static AntiCheatModule m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn;
   private MioType0042 m$$cQX7xsL8IDYOAsYL2ARo26tk9G7EsXyP2HSV1vc9Z3804ZlX3wsVwyGrMjbhohsYL6VbCNRVeH78INaLEts7EpDPi0wJbfNnA;
   private MioType0042 m$$PFLJ9yHYjpsTTWUtGGYHSjYpcO7wOeRVqUEdVOLOJv1ymUtT9bkVv9hgywP0n7cNdty8yifArJk6gtn03qb7nQOyORN0EqWXD;
   private MioType0042 m$$Iq9RgAcPi2LY07hk93lIOZUjw2PybHMwRQFe0crSySCz7Abng3JLkrBfPr7wuIYycfpFmTX7BZ75tDH46tRXOXwtaX02hpLSq;
   private MioType0042 m$$tkDZuN2njQZx94YwVLdXB6KFVfJnw5IWso7OWiVi8ii2AvSSEVhjYJrm8Gp4PknvYebOUYNHOEF8y7h6JK42CobuyUeSNnHAR;
   private MioType0042 m$$JShKROCur6MvJZHbO4JIYpNGZBjbAb3oWJCZPBiW6DqdeZbjHyQ55rXMFTh9BmBiU6QtRYlrtxL69OGhCjjZISAI7fp4FY6cc;
   private MioType0042 m$$cKC2MfqoZTXCjAS8tveMvPSyDN25TfLP0fQMDijEeTMQQV5LYM2T66hAGDYJgeyaGSCrAT8E6BnCP0MxxsxOqrlbXm04Z3pwi;
   private MioType0042 m$$HtDmyksZApA1ahos708Zehhd42jGYOgR6mUvev3i0fEJUCdG29z7gSBHv1BX0ouJcK0fIhttiimocVmNPiQ4reHqwljZLHTcT;
   private MioType0042 m$$lO1ZI2llEWF3X1WwnLOkTQZiN8gh6dWyO0UudSbeWqCsMTIuuyDS10v6Im2LzdPzUlQ1TijUWEOAfJo1aPoOSINlT5a4ZtnbD;
   private final MioType1067 m$$exoGtHJBIn7Ga7EbHwWkuENQqAEyqVPadPq7DbWDXB0i8AfDWThA6QMTCs4gOFCTiEKKOnigC4mkNHFgO510NU39QlRHhfo7d;
   private final MioType0557 m$$k4xI5hp8X0jxT6dmiICKp8HIn8sEBcM3Ku4QyMYDQhiLQ2tpG3aDMxOxwHLISYzjAlVppZ6aELhmZuGIXXgJ4dmByyYeCwEmL;
   private final MioType0557 m$$71JE2IRxkAzhxuaauSfi0waf9mKZ5YkgQoIxsPDhIqAvItKsrHe4dEiTIK25LnAWWW95bQOQtD1pzWNfNjb9hBpD7XJaOIbjb;
   private final MioType0557 m$$4VV90ujb1QwTOhB1vkpPPDCpL1qo5m5kO5p9q4geXNoPkiaQXYFGxwA5uTgbCblFlCzXnYRTkAoZfL5okVtF8kbj8Fd5C3ORS;
   private final MioType0557 m$$fI66Ad4MqPIyizzJ03vqbDdArD0KnOyCcSKO2ztrweeuFUHuRkcvc70XB2ggcEMn8hk3wvZ8JToqiIJpgFn3kBcgD4ZYbg6Q0;
   private boolean m$$Gzw0xokuOLO4WCAPC1DQqGN0NrYnyg1WBQ7LvrBT22c1FYFftMPtfVqmGbeShEAvPmAGqC84kEhZx7TcwFBHL2Exod0Vlztcq;
   private boolean m$$jm4RJqiVmai21vvo75R4et0iGnRwyGfE8fIMdUBbVD5KYETkrQgjYKXFHwRs5lgAjt6OvwVO0D3loTcTw652R0zh40gVsSABt;
   private int m$$B6do5OthDKGhAj9DOYZyFe1GxzfikUfAvw5SfZOWBCYjOOyVFHiX2HAYsq5BP2BsMxqZcnGbepyPenPp12EIJQK5XWQDnhGjg;
   private static int protectionSeed = -100488511;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoTradeModule() {
      super(
         recoveredText$0(),
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               recoveredText$1().formatted(Formatting.YELLOW)
            )
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$2()),
         MioEnum1311.PLAYER
      );
      AutoTradeModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$exoGtHJBIn7Ga7EbHwWkuENQqAEyqVPadPq7DbWDXB0i8AfDWThA6QMTCs4gOFCTiEKKOnigC4mkNHFgO510NU39QlRHhfo7d = new MioType1067();
      this.m$$k4xI5hp8X0jxT6dmiICKp8HIn8sEBcM3Ku4QyMYDQhiLQ2tpG3aDMxOxwHLISYzjAlVppZ6aELhmZuGIXXgJ4dmByyYeCwEmL = new MioType0557();
      this.m$$71JE2IRxkAzhxuaauSfi0waf9mKZ5YkgQoIxsPDhIqAvItKsrHe4dEiTIK25LnAWWW95bQOQtD1pzWNfNjb9hBpD7XJaOIbjb = new MioType0557();
      this.m$$4VV90ujb1QwTOhB1vkpPPDCpL1qo5m5kO5p9q4geXNoPkiaQXYFGxwA5uTgbCblFlCzXnYRTkAoZfL5okVtF8kbj8Fd5C3ORS = new MioType0557();
      this.m$$fI66Ad4MqPIyizzJ03vqbDdArD0KnOyCcSKO2ztrweeuFUHuRkcvc70XB2ggcEMn8hk3wvZ8JToqiIJpgFn3kBcgD4ZYbg6Q0 = new MioType0557();
      this.m$$B6do5OthDKGhAj9DOYZyFe1GxzfikUfAvw5SfZOWBCYjOOyVFHiX2HAYsq5BP2BsMxqZcnGbepyPenPp12EIJQK5XWQDnhGjg = -1;
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      MioType0042 var4 = this.m$$JShKROCur6MvJZHbO4JIYpNGZBjbAb3oWJCZPBiW6DqdeZbjHyQ55rXMFTh9BmBiU6QtRYlrtxL69OGhCjjZISAI7fp4FY6cc;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen == null) {
            if (this.m$$jm4RJqiVmai21vvo75R4et0iGnRwyGfE8fIMdUBbVD5KYETkrQgjYKXFHwRs5lgAjt6OvwVO0D3loTcTw652R0zh40gVsSABt) {
               int var7 = -1036018400;
               MioType0557 var6 = this.m$$4VV90ujb1QwTOhB1vkpPPDCpL1qo5m5kO5p9q4geXNoPkiaQXYFGxwA5uTgbCblFlCzXnYRTkAoZfL5okVtF8kbj8Fd5C3ORS;
               var6.reset(var7);
               this.m$$jm4RJqiVmai21vvo75R4et0iGnRwyGfE8fIMdUBbVD5KYETkrQgjYKXFHwRs5lgAjt6OvwVO0D3loTcTw652R0zh40gVsSABt = false;
            } else {
               int var9 = -1938269424;
               AutoTradeModule var8 = this;
               Entity var2 = var8.m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg(var9);
               if (var2 != null) {
                  int var13 = -368287667;
                  long var11 = 500L;
                  MioType0557 var10 = this.m$$4VV90ujb1QwTOhB1vkpPPDCpL1qo5m5kO5p9q4geXNoPkiaQXYFGxwA5uTgbCblFlCzXnYRTkAoZfL5okVtF8kbj8Fd5C3ORS;
                  if (var10.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var11, var13)) {
                     Hand var15 = Hand.MAIN_HAND;
                     Entity var14 = var2;
                     MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15);
                     MioType0042 var16 = this.m$$lO1ZI2llEWF3X1WwnLOkTQZiN8gh6dWyO0UudSbeWqCsMTIuuyDS10v6Im2LzdPzUlQ1TijUWEOAfJo1aPoOSINlT5a4ZtnbD;
                     Boolean var17 = (Boolean)var16.getValue();
                     if (var17) {
                        MioType0042 var18 = this.m$$cKC2MfqoZTXCjAS8tveMvPSyDN25TfLP0fQMDijEeTMQQV5LYM2T66hAGDYJgeyaGSCrAT8E6BnCP0MxxsxOqrlbXm04Z3pwi;
                        Boolean var19 = (Boolean)var18.getValue();
                        if (!var19) {
                           int var21 = -1836670382;
                           Entity var20 = var2;
                           float[] var3 = MioType0626.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(
                              var20, var21
                           );
                           byte var24 = 100;
                           float[] var23 = var3;
                           MioType0626 var22 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                           var22.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23, var24);
                        }
                     }

                     return;
                  }
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      if (!(
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler instanceof MerchantScreenHandler var2
      )) {
         this.m$$Gzw0xokuOLO4WCAPC1DQqGN0NrYnyg1WBQ7LvrBT22c1FYFftMPtfVqmGbeShEAvPmAGqC84kEhZx7TcwFBHL2Exod0Vlztcq = false;
      } else {
         int var9 = -368287667;
         long var7 = 500L;
         MioType0557 var6 = this.m$$fI66Ad4MqPIyizzJ03vqbDdArD0KnOyCcSKO2ztrweeuFUHuRkcvc70XB2ggcEMn8hk3wvZ8JToqiIJpgFn3kBcgD4ZYbg6Q0;
         if (var6.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var7, var9)
            && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler instanceof MerchantScreenHandler var33
            && this.m$$B6do5OthDKGhAj9DOYZyFe1GxzfikUfAvw5SfZOWBCYjOOyVFHiX2HAYsq5BP2BsMxqZcnGbepyPenPp12EIJQK5XWQDnhGjg != -1) {
            int var11 = this.m$$B6do5OthDKGhAj9DOYZyFe1GxzfikUfAvw5SfZOWBCYjOOyVFHiX2HAYsq5BP2BsMxqZcnGbepyPenPp12EIJQK5XWQDnhGjg;
            ClientWorld var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            if (var10.getEntityById(var11) instanceof MerchantEntity var5) {
               MioType1067 var10000 = this.m$$exoGtHJBIn7Ga7EbHwWkuENQqAEyqVPadPq7DbWDXB0i8AfDWThA6QMTCs4gOFCTiEKKOnigC4mkNHFgO510NU39QlRHhfo7d;
               MerchantScreenHandler var12 = var33;
               TradeOfferList var15 = var12.getRecipes();
               MerchantEntity var14 = var5;
               MioType1067 var13 = var10000;
               var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, (Iterable)var15);
            }
         }

         MioType0557 var37 = this.m$$k4xI5hp8X0jxT6dmiICKp8HIn8sEBcM3Ku4QyMYDQhiLQ2tpG3aDMxOxwHLISYzjAlVppZ6aELhmZuGIXXgJ4dmByyYeCwEmL;
         MioType0042 var16 = this.m$$cQX7xsL8IDYOAsYL2ARo26tk9G7EsXyP2HSV1vc9Z3804ZlX3wsVwyGrMjbhohsYL6VbCNRVeH78INaLEts7EpDPi0wJbfNnA;
         Integer var17 = (Integer)var16.getValue();
         long var10001 = var17.intValue();
         int var21 = -1642444778;
         long var19 = var10001;
         MioType0557 var18 = var37;
         if (var18.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var19, var21)) {
            this.m$$jm4RJqiVmai21vvo75R4et0iGnRwyGfE8fIMdUBbVD5KYETkrQgjYKXFHwRs5lgAjt6OvwVO0D3loTcTw652R0zh40gVsSABt = true;
            int var34 = 0;

            while (true) {
               MioType0042 var22 = this.m$$PFLJ9yHYjpsTTWUtGGYHSjYpcO7wOeRVqUEdVOLOJv1ymUtT9bkVv9hgywP0n7cNdty8yifArJk6gtn03qb7nQOyORN0EqWXD;
               Integer var23 = (Integer)var22.getValue();
               if (var34 >= var23) {
                  var34 = this.m$$Gzw0xokuOLO4WCAPC1DQqGN0NrYnyg1WBQ7LvrBT22c1FYFftMPtfVqmGbeShEAvPmAGqC84kEhZx7TcwFBHL2Exod0Vlztcq ? 150 : 500;
                  var10001 = var34;
                  int var29 = -1642444778;
                  long var27 = var10001;
                  MioType0557 var26 = this.m$$71JE2IRxkAzhxuaauSfi0waf9mKZ5YkgQoIxsPDhIqAvItKsrHe4dEiTIK25LnAWWW95bQOQtD1pzWNfNjb9hBpD7XJaOIbjb;
                  if (var26.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var27, var29)) {
                     MioType0042 var30 = this.m$$Iq9RgAcPi2LY07hk93lIOZUjw2PybHMwRQFe0crSySCz7Abng3JLkrBfPr7wuIYycfpFmTX7BZ75tDH46tRXOXwtaX02hpLSq;
                     Boolean var31 = (Boolean)var30.getValue();
                     if (var31) {
                        Screen var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen;
                        var32.close();
                     }
                  }

                  return;
               }

               MerchantScreenHandler var25 = var2;
               AutoTradeModule var24 = this;
               var24.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25);
               var34++;
            }
         }
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1630 var1) {
      MioType1630 var2 = var1;
      Entity var10001 = var2.m$$Z4zBeTtFFvIV9Rn0nFcWlyONqgmYiX2NTelEjlENQCL617BASzMzUQC5ClD9YToXaW38hMKpIiCRfozDvfOx3dAhuPFEni9tl();
      int var5 = -465384072;
      Entity var4 = var10001;
      AutoTradeModule var3 = this;
      if (var3.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var4, var5)) {
         int var7 = -1036018400;
         MioType0557 var6 = this.m$$71JE2IRxkAzhxuaauSfi0waf9mKZ5YkgQoIxsPDhIqAvItKsrHe4dEiTIK25LnAWWW95bQOQtD1pzWNfNjb9hBpD7XJaOIbjb;
         var6.reset(var7);
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof SetTradeOffersS2CPacket var2) {
         MioType1067 var10000 = this.m$$exoGtHJBIn7Ga7EbHwWkuENQqAEyqVPadPq7DbWDXB0i8AfDWThA6QMTCs4gOFCTiEKKOnigC4mkNHFgO510NU39QlRHhfo7d;
         int var6 = 1734107805;
         AutoTradeModule var5 = this;
         MerchantEntity var10001 = var5.m$$1G6MoK2Y6VtkXySy7atxPv7XPsdHXCQrLaOlXwo2BJCNjtd3jLZaHRVLguomx81IYuiYU45ja2LOdGNFcZSzEMHKe2DzoO1rF(var6);
         SetTradeOffersS2CPacket var7 = var2;
         TradeOfferList var10 = var7.getOffers();
         MerchantEntity var9 = var10001;
         MioType1067 var8 = var10000;
         var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, (Iterable)var10);
         int var12 = -1036018400;
         MioType0557 var11 = this.m$$71JE2IRxkAzhxuaauSfi0waf9mKZ5YkgQoIxsPDhIqAvItKsrHe4dEiTIK25LnAWWW95bQOQtD1pzWNfNjb9hBpD7XJaOIbjb;
         var11.reset(var12);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInteractEntityC2SPacket var2
         )
       {
         PlayerInteractEntityC2SPacket var5 = var2;
         if (MioType0927.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5) instanceof VillagerEntity) {
            PlayerInteractEntityC2SPacket var6 = var2;
            if (MioType0927.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6)
               == MioType0927.MioEnum0928.INTERACT) {
               this.m$$B6do5OthDKGhAj9DOYZyFe1GxzfikUfAvw5SfZOWBCYjOOyVFHiX2HAYsq5BP2BsMxqZcnGbepyPenPp12EIJQK5XWQDnhGjg = ((MioContract1980)var2)
                  .getEntityId();
            }
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MerchantScreenHandler var1) {
      int var10 = 1734107805;
      AutoTradeModule var9 = this;
      MerchantEntity var2 = var9.m$$1G6MoK2Y6VtkXySy7atxPv7XPsdHXCQrLaOlXwo2BJCNjtd3jLZaHRVLguomx81IYuiYU45ja2LOdGNFcZSzEMHKe2DzoO1rF(var10);
      if (var2 != null) {
         MioType1067 var10000 = this.m$$exoGtHJBIn7Ga7EbHwWkuENQqAEyqVPadPq7DbWDXB0i8AfDWThA6QMTCs4gOFCTiEKKOnigC4mkNHFgO510NU39QlRHhfo7d;
         MerchantEntity var11 = var2;
         int var10001 = ((Entity)var11).getId();
         int var14 = 872055767;
         int var13 = var10001;
         MioType1067 var12 = var10000;
         List var3 = var12.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var13, var14);
         if (var3 != null) {
            List var15 = var3;
            if (!var15.isEmpty()) {
               HashMap var4 = new HashMap();
               int var5 = 0;
               MerchantScreenHandler var16 = var1;
               TradeOfferList var17 = var16.getRecipes();
               Iterator var6 = ((ArrayList)var17).iterator();

               while (true) {
                  Iterator var18 = var6;
                  if (!var18.hasNext()) {
                     List var25 = var3;
                     var6 = var25.iterator();

                     while (true) {
                        Iterator var26 = var6;
                        if (!var26.hasNext()) {
                           break;
                        }

                        Iterator var27 = var6;
                        MioType0491 var55 = (MioType0491)var27.next();
                        if (var55 != MioType0491.m$$MeOv1tRXLf1VSGmT1xmFuHY036BK7AajOg9ssv2RshNcXAeyWepH9s9aMfHA78TvEsx1GOKnPt6ylanMYyloZxv1lheS6w7T6) {
                           MioType0491 var29 = var55;
                           MioType1525 var28 = MioClient.m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG;
                           if (var28.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var29)) {
                              int var32 = -999492835;
                              MioType0491 var31 = var55;
                              AutoTradeModule var30 = this;
                              if (var30.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var31, var32)) {
                                 int var34 = 121384931;
                                 MioType0491 var33 = var55;
                                 MioType0922 var36 = MioType0922.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                                    var33, var34
                                 );
                                 HashMap var35 = var4;
                                 Integer var37 = (Integer)var35.get(var36);
                                 int var8 = var37;
                                 int var40 = -361899530;
                                 int var39 = var8;
                                 AutoTradeModule var38 = this;
                                 var38.m$$qvud4YhTUfxjyJyZl0Iz4fxCMIerBhPH4jQGIf3zfM5WY2JYtRnmHTmoevZgrwA7VjVcFXjlNAL7Q7LyGBWYGwbxallUyAUMU(var39, var40);
                                 byte var42 = 2;
                                 MerchantScreenHandler var41 = var1;
                                 Slot var43 = ((ScreenHandler)var41).getSlot(var42);
                                 ItemStack var56 = var43.getStack();
                                 int var45 = 1667532364;
                                 MioType0491 var44 = var55;
                                 ItemStack var47 = var44.m$$BmQ3PFrzXXJnzPBwIht3KHVgN3QuB53qN6x2VDmW3vsl5tj74jC2WcCI2g38hsuGOBRbpr5qdnpS3w0ZJ14WYbPQ5UunB85qx(
                                    var45
                                 );
                                 ItemStack var46 = var56;
                                 if (ItemStack.areItemsEqual(var46, var47)) {
                                    int var50 = 524882940;
                                    int var49 = var1.syncId;
                                    AutoTradeModule var48 = this;
                                    var48.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(var49, var50);
                                 }

                                 this.m$$Gzw0xokuOLO4WCAPC1DQqGN0NrYnyg1WBQ7LvrBT22c1FYFftMPtfVqmGbeShEAvPmAGqC84kEhZx7TcwFBHL2Exod0Vlztcq = true;
                                 int var52 = -1036018400;
                                 MioType0557 var51 = this.m$$k4xI5hp8X0jxT6dmiICKp8HIn8sEBcM3Ku4QyMYDQhiLQ2tpG3aDMxOxwHLISYzjAlVppZ6aELhmZuGIXXgJ4dmByyYeCwEmL;
                                 var51.reset(var52);
                                 break;
                              }
                           }
                        }
                     }

                     HashMap var53 = var4;
                     var53.clear();
                     return;
                  }

                  Iterator var19 = var6;
                  TradeOffer var7 = (TradeOffer)var19.next();
                  TradeOffer var20 = var7;
                  MioType0922 var57 = MioType0922.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20);
                  int var21 = var5;
                  Integer var24 = var21;
                  MioType0922 var23 = var57;
                  HashMap var22 = var4;
                  var22.put(var23, var24);
                  var5++;
               }
            }
         }
      }
   }

   private void m$$qvud4YhTUfxjyJyZl0Iz4fxCMIerBhPH4jQGIf3zfM5WY2JYtRnmHTmoevZgrwA7VjVcFXjlNAL7Q7LyGBWYGwbxallUyAUMU(int var1, int var2) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof MerchantScreen var3) {
         ((MioContract1902)var3).mio$setSelected(var1);
         ((MioContract1902)var3).mio$syncRecipe();
      } else {
         SelectMerchantTradeC2SPacket var5 = new SelectMerchantTradeC2SPacket(var1);
         MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var5);
      }
   }

   private void m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(int var1, int var2) {
      MioType0042 var3 = this.m$$tkDZuN2njQZx94YwVLdXB6KFVfJnw5IWso7OWiVi8ii2AvSSEVhjYJrm8Gp4PknvYebOUYNHOEF8y7h6JK42CobuyUeSNnHAR;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4) {
         int var17 = ((794739864 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (794739864 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -100488494;
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         SlotActionType var9 = SlotActionType.THROW;
         byte var8 = 0;
         int var7 = var17;
         int var6 = var1;
         ClientPlayerInteractionManager var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
         var5.clickSlot(var6, var7, var8, var9, (PlayerEntity)var10);
      } else {
         int var10002 = ((611542563 + var2 >>> 5 | 611542563 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
         ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         SlotActionType var15 = SlotActionType.QUICK_MOVE;
         byte var14 = 0;
         int var13 = var10002;
         int var12 = var1;
         ClientPlayerInteractionManager var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
         var11.clickSlot(var12, var13, var14, var15, (PlayerEntity)var16);
      }
   }

   private boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0491 var1, int var2) {
      int var3 = 0;
      int var4 = 0;
      DefaultedList var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler.slots;
      Iterator var5 = ((AbstractList)var9).iterator();

      while (true) {
         Iterator var10 = var5;
         if (!var10.hasNext()) {
            int var30 = (2135013580 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
            MioType0491 var29 = var1;
            ItemStack var31 = var29.m$$qaCcVAtiN8N9h3MyMRdC2tdIJpOw2M3yuLb3WTG1tMQ3pLUEhQO07xQHZ7gpEa8krxtwbVr6ZW84RxFLH6AeR0uVQOzfc35da(var30);
            if (var3 < var31.getCount()) {
               return false;
            }

            int var33 = ((-1654299962 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-1654299962 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -100488494;
            MioType0491 var32 = var1;
            Optional var34 = var32.m$$2nerqxAwjoiM9XRWDm6M7MVBgp7twfdWWeLJgqFLTALMDYT4DvkCkA0BrDpCeVrFUgV8hinCYWMxtWol1AZc4UEHlldXWxS19(var33);
            if (!var34.isEmpty()) {
               int var36 = (
                     (((1531256902 ^ protectionSeed + var2) >>> 7 | (1531256902 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                        | (((1531256902 ^ protectionSeed + var2) >>> 7 | (1531256902 ^ protectionSeed + var2) << 25) ^ var2) << 29
                  )
                  ^ protectionSeed;
               MioType0491 var35 = var1;
               Optional var37 = var35.m$$2nerqxAwjoiM9XRWDm6M7MVBgp7twfdWWeLJgqFLTALMDYT4DvkCkA0BrDpCeVrFUgV8hinCYWMxtWol1AZc4UEHlldXWxS19(var36);
               TradedItem var38 = (TradedItem)var37.get();
               ItemStack var39 = var38.itemStack();
               if (var4 < var39.getCount()) {
                  return false;
               }
            }

            return true;
         }

         Iterator var11 = var5;
         Slot var6 = (Slot)var11.next();
         Slot var12 = var6;
         ItemStack var7 = var12.getStack();
         int var14 = (
               (((1917953326 ^ protectionSeed + var2) >>> 7 | (1917953326 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                  | (((1917953326 ^ protectionSeed + var2) >>> 7 | (1917953326 ^ protectionSeed + var2) << 25) ^ var2) << 29
            )
            ^ protectionSeed;
         MioType0491 var13 = var1;
         ItemStack var10000 = var13.m$$qaCcVAtiN8N9h3MyMRdC2tdIJpOw2M3yuLb3WTG1tMQ3pLUEhQO07xQHZ7gpEa8krxtwbVr6ZW84RxFLH6AeR0uVQOzfc35da(var14);
         ItemStack var15 = var7;
         Item var17 = var15.getItem();
         ItemStack var16 = var10000;
         if (var16.isOf(var17)) {
            ItemStack var18 = var7;
            var3 += var18.getCount();
         }

         int var20 = ((1000465657 + (protectionSeed ^ var2) ^ 35) >>> 10 | (1000465657 + (protectionSeed ^ var2) ^ 35) << 22) - (var2 << 19) ^ 64002;
         MioType0491 var19 = var1;
         Optional var21 = var19.m$$2nerqxAwjoiM9XRWDm6M7MVBgp7twfdWWeLJgqFLTALMDYT4DvkCkA0BrDpCeVrFUgV8hinCYWMxtWol1AZc4UEHlldXWxS19(var20);
         if (!var21.isEmpty()) {
            int var22 = (-1793461421 ^ var2 << 3) + 16384682 ^ var2;
            int var24 = Integer.reverse(var22) - protectionSeed;
            MioType0491 var23 = var1;
            Optional var25 = var23.m$$2nerqxAwjoiM9XRWDm6M7MVBgp7twfdWWeLJgqFLTALMDYT4DvkCkA0BrDpCeVrFUgV8hinCYWMxtWol1AZc4UEHlldXWxS19(var24);
            TradedItem var8 = (TradedItem)var25.get();
            ItemStack var27 = var7;
            TradedItem var26 = var8;
            if (var26.matches(var27)) {
               TradedItem var28 = var8;
               var4 += var28.count();
            }
         }
      }
   }

   private MerchantEntity m$$1G6MoK2Y6VtkXySy7atxPv7XPsdHXCQrLaOlXwo2BJCNjtd3jLZaHRVLguomx81IYuiYU45ja2LOdGNFcZSzEMHKe2DzoO1rF(int var1) {
      int var5 = this.m$$B6do5OthDKGhAj9DOYZyFe1GxzfikUfAvw5SfZOWBCYjOOyVFHiX2HAYsq5BP2BsMxqZcnGbepyPenPp12EIJQK5XWQDnhGjg;
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      return var4.getEntityById(var5) instanceof MerchantEntity var3 ? var3 : null;
   }

   private boolean m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(Entity var1, int var2) {
      Entity var3 = var1;
      if (var3.getType() == EntityType.EXPERIENCE_ORB
         && this.m$$B6do5OthDKGhAj9DOYZyFe1GxzfikUfAvw5SfZOWBCYjOOyVFHiX2HAYsq5BP2BsMxqZcnGbepyPenPp12EIJQK5XWQDnhGjg != -1) {
         Entity var4 = var1;
         Box var10000 = var4.getBoundingBox();
         Entity var5 = var1;
         Vec3d var7 = var5.getEntityPos();
         Box var6 = var10000;
         return var6.contains(var7);
      } else {
         return false;
      }
   }

   private Entity m$$DijATSgzPq5cl8AMMHExWAmcsqntfBdrt1lxctlsujd5Y3WtPfg5Qwm9pxxumTeKwTjYSxrKdazWnBECMA1sKC0fkBcGw1ckg(int var1) {
      short var10000 = 2299;
      GameRenderer var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var2 = var9.getCamera();
      long var10001 = 5496479627007258753L;
      Entity var3 = null;
      int var10 = (int)(1127774299L ^ var1 >>> 8);
      float var4 = Float.intBitsToFloat(var10);
      ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var12 = var11.getEntities();
      Iterator var5 = var12.iterator();

      while (true) {
         Iterator var13 = var5;
         if (!var13.hasNext()) {
            return var3;
         }

         Iterator var14 = var5;
         Entity var6 = (Entity)var14.next();
         if (var6 instanceof VillagerEntity) {
            Entity var15 = var6;
            Vec3d var38 = var15.getEntityPos();
            ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var39 = ((Entity)var16).getEyePos();
            MioType0042 var17 = this.m$$HtDmyksZApA1ahos708Zehhd42jGYOgR6mUvev3i0fEJUCdG29z7gSBHv1BX0ouJcK0fIhttiimocVmNPiQ4reHqwljZLHTcT;
            Float var18 = (Float)var17.getValue();
            double var21 = var18.floatValue();
            Vec3d var20 = var39;
            Vec3d var19 = var38;
            if (var19.isInRange((Position)var20, var21)) {
               Entity var23 = var6;
               int var40 = var23.getId();
               int var26 = (-951625277 ^ var1 >>> 4) - 401954040 ^ protectionSeed & var1;
               int var25 = var40;
               AutoTradeModule var24 = this;
               if (var24.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(var25, var26)) {
                  MioType0042 var27 = this.m$$cKC2MfqoZTXCjAS8tveMvPSyDN25TfLP0fQMDijEeTMQQV5LYM2T66hAGDYJgeyaGSCrAT8E6BnCP0MxxsxOqrlbXm04Z3pwi;
                  Boolean var28 = (Boolean)var27.getValue();
                  if (var28) {
                     if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget instanceof EntityHitResult var7
                        )
                      {
                        EntityHitResult var29 = var7;
                        if (var29.getEntity() == var6) {
                           return var6;
                        }
                     }
                  } else {
                     int var30 = (538058743 ^ var1 << 3) + 16384682 ^ var1;
                     int var32 = Integer.reverse(var30) - protectionSeed;
                     Entity var31 = var6;
                     float var36 = MioType0626.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(
                        var31, var32
                     )[0];
                     Camera var33 = var2;
                     float var35 = var33.getYaw();
                     float var34 = var36;
                     float var37 = MathHelper.angleBetween(var34, var35);
                     if (var37 < var4) {
                        var4 = var37;
                        var3 = var6;
                     }
                  }
               }
            }
         }
      }
   }

   private boolean m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(int var1, int var2) {
      long var10000 = System.currentTimeMillis();
      int var9 = (int)(-201348264L ^ var2 >>> 8);
      int var8 = var1;
      MioType1067 var7 = this.m$$exoGtHJBIn7Ga7EbHwWkuENQqAEyqVPadPq7DbWDXB0i8AfDWThA6QMTCs4gOFCTiEKKOnigC4mkNHFgO510NU39QlRHhfo7d;
      boolean var3 = var10000 - var7.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var8, var9) > 30000L;
      if (var3) {
         return true;
      }

      int var12 = (int)(868550746L ^ var2 >>> 8);
      int var11 = var1;
      MioType1067 var10 = this.m$$exoGtHJBIn7Ga7EbHwWkuENQqAEyqVPadPq7DbWDXB0i8AfDWThA6QMTCs4gOFCTiEKKOnigC4mkNHFgO510NU39QlRHhfo7d;
      List var4 = var10.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var11, var12);
      if (var4 != null) {
         List var13 = var4;
         if (!var13.isEmpty()) {
            List var14 = var4;
            Iterator var5 = var14.iterator();

            while (true) {
               Iterator var15 = var5;
               if (!var15.hasNext()) {
                  return false;
               }

               Iterator var16 = var5;
               MioType0491 var6 = (MioType0491)var16.next();
               if (var6 != MioType0491.m$$MeOv1tRXLf1VSGmT1xmFuHY036BK7AajOg9ssv2RshNcXAeyWepH9s9aMfHA78TvEsx1GOKnPt6ylanMYyloZxv1lheS6w7T6) {
                  MioType0491 var18 = var6;
                  MioType1525 var17 = MioClient.m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG;
                  if (var17.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var18)) {
                     int var19 = -147504477;
                     int var10002 = (Integer.reverseBytes(var19) ^ var2 - 37) + 43 << 16;
                     int var20 = -147504477;
                     int var21 = (var10002 | (Integer.reverseBytes(var20) ^ var2 - 37) + 43 >>> 16) ^ -100488470;
                     int var24 = Integer.reverse(var21) - 37;
                     MioType0491 var23 = var6;
                     AutoTradeModule var22 = this;
                     if (var22.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var23, var24)) {
                        return true;
                     }
                  }
               }
            }
         }
      }

      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u009b\u0087\u00a7\u009en\u00ee?\u008d\u00c9*am\u00e4\u0007\u00d7\u0082\u0015\u00f1\f\u0017\u0002~\u000b\u0015\u0082\u00e5~\u00d6\u00b3`Ke%3\u00e1\u00dbj\u00e0\u00154j(\u001c\u00e7",
         "F\u0096w\u008a\u00c6\u00ca13k\u008bA\u00ab;8\u00b3/\u00f6c\u00f6\u0095d\u00ae\u00f7\u009e&q\u0081e\u0013\u0000\u00b3\u00ea",
         "\u0087V\u00ed~\u0013?\u00dd\u00bf\u0093"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         -9222416957147862103L,
         -7926404326610879113L,
         -8424225954888418936L,
         -4823350157082044098L,
         6593872518458831128L,
         -4368291615580543010L,
         -7569852680182933246L,
         3235183827040887387L,
         6233203950497566809L,
         -1243759755027945883L,
         -422356042424857004L,
         5983408913836477778L,
         -1569958471709980695L,
         -4945082737916032284L,
         -5668682790466967529L,
         3507055704554098171L,
         8336869851395066022L,
         -2968882950348858262L,
         7042389783625315062L,
         -696820845418085526L,
         6220762493226729308L,
         -4481244011125710965L,
         -7028889142221697937L,
         7804097624856983082L,
         8481804060992347102L,
         134933907918593408L,
         -7312842362229054969L,
         6125250358796526495L,
         2984187489356350227L,
         308412027869550051L,
         -3233146989611856993L,
         8048393910713459623L,
         -3580133307061136950L,
         4708291004876318714L,
         8621136675668547381L,
         5432724254347304031L,
         -2709250471080168005L,
         -8333164391113445362L,
         4050883025473091L,
         8420901727017795160L,
         3020706577466625828L,
         1884576627609825109L,
         3191306223422105184L,
         2581578540042867141L,
         1098376703374581423L,
         8185432234582598057L,
         1030065725880504534L,
         -26899182962194551L,
         3537054691002001256L,
         -3468033828485094288L,
         -5280464297866858794L,
         -4977113135239111485L,
         -7544960740162907570L,
         8722361528179962057L,
         -7252124148887654229L,
         3283362159888522732L,
         1215592413363202172L,
         -4957919943592697050L,
         4759253919718717264L,
         6413958085561338198L,
         305232642819035544L,
         -380172048209522508L,
         7945451949753964705L,
         -8012785218643613159L,
         3178197544599292793L,
         -6576688762206795024L,
         -6470498824935684444L,
         -8401809863689763886L,
         5484136874237239552L,
         -8667177278791781253L,
         -5658494559063767794L,
         -4406250508274100029L,
         -1402569548314739656L,
         -3876286861614221321L,
         -4309756377569381544L,
         -1926169743021516550L,
         -3738080553400929408L,
         2019084464137177810L,
         7940285382262840884L,
         1037932528431687427L,
         6078927625484461359L,
         2185782023956631828L,
         -3526708309825167028L,
         3134164686146810661L
      };
      g = var2;
      Integer[] var3 = new Integer[84];
      h = var3;
      long[] var4 = new long[]{
         1128081316823136259L,
         3223306709329436767L,
         3796932200100380088L,
         4911231808152020029L,
         6797896798658743535L,
         -2592139750337659921L,
         2198905587801156751L,
         4911586628623945105L,
         9132362648048295490L,
         7771221443651305029L,
         6075752791707034919L,
         6970713216556560992L,
         8598215831311420337L,
         3210157235792288733L,
         6845721606371688050L,
         30096360351321457L,
         3649296703548816829L,
         9094053875795902110L,
         5496479625941010906L,
         287484383252681663L,
         2375601061150307535L,
         4589505204555507645L,
         2724272178142067956L
      };
      i = var4;
      Long[] var5 = new Long[23];
      j = var5;
      Object[] var6 = new Object[]{
         "+p)Ng@+p>\u0012kO1;>\fkZ6JkS2",
         int.class,
         "\u000fV?XSW\u000fV(\u0004_X\u0015\u001d(\u001a_M\u0012lzD\u0007\t",
         "|\"a+BD|\"vwNKfiviN^a\u0018&<\u001b\u001e",
         "ER=4\u0001\fER*h\r\u0003_\u0019*v\r\u0016Xhx#]S",
         "Xw\f\u001f)nV~K\u0017.u\u001b\u007f\u0006V3nbsU\u0017#9\u0004zT%\u00166[Bv\u00065@w\"F\u000b7M\r`Q\u0004,d\\Z\u0013\u0002)2yPu\u0010\to\u0004+DAqK\\ar3\u0017mfkx\u00010S[po\u0015-`l#\u0011J\u00186\u0003\\dC\u00180lcw>:s]_W\u00065U\u0001p\u0010\u0014x",
         "v$J42%v$]h>*lo]v>?k\u001e\f/fz",
         "#P\u0002+6A-YE#1Z`X\bb\u0015v\u0003r~\u0002\u000bc/|H\u0011kY8aY\u001c\u0005]zdI\u0011g\u007f\u001aRf1\u0014[,E[w\u0007X-F[\u001fmm&\u0007j\u0000)o(Mk\u0007,H\u000fB\u001ap\u001dl\u0017|X4l\u0016:\u007fu/>g\u0005`y\u0002\u001da\nlm(\nD\u0004Q[\u0013im\n\u0007\u001e6\u0011",
         void.class,
         "\b\u0010=aV(\u0006\u0019ziQ3K\u00187(v\b\u0006?WUX \f0 Us\u007f1\u0007rUy\n\u0014\u0002B|m U\u001fFO\u000f\t\u0011;Jjh?*0Yn^\u001f=#QDO4]\u001eV?wt0\u0019G\u007f^,59|MJ\u0017\u001cF%CL\u00013\u0017V=S\u0000*\u0003P5\u0007~6\u0001~\u007fK&\n\"`u\u000f",
         "4-C;\u0017F4-Tg\u001bI.fTy\u001b\\)\u0017\u0004,B\u0017",
         "b>Kz+>l7\fr,%!6A3!c7o\u0003g'9@1\u0007C\u0010\u001a>\u0001Ux(\u0010E=\u0001D,?<\u00131~\r\u0017?cT!/>}hUG:\u0019w< [\u00055i\u0018 G <G>=Fp\t^\u0010P}\b#i\u0013Pm\u0003\u001c:\u0011!N2\u0001^7\u0015b\u0006(x\u0011\u001cN\u000f\u001fWbVMr",
         "B#[O\u001e I,J\u0000y8M0LL\\)",
         "q?\u000eT\u0000V\u007f6I\\\u0007M27\u0004\u001d,zk\u001fEU\"\u000fS7e\n\u0005~s>q_'\u0001*\u001dDR\u0010hnmWM\\W~)Ho |R<F~+v^mUS+vD\u001eGS\bjo;t~(nY-I\u0001$pM8Kx#\u000e.=Ho_`h\njU\u000e_(\u000f\u0017t%\\Hcet(",
         long.class,
         "xb>VM}sm/\u0019*\u007fff/R\u0011",
         "l\u000bqo/Ob\u00026g(T/\u0003{&5f`#\r[*kj4\u0018q6R48\u00071\u0017MM$nk\nxj(\re+iD\u00011O\u0014n48.oway\u0002\u0007`\u001eJy;\t1rSo\u0007ng\u0005q86\u001a02zY\u0016\r[\bTf87S)Xy\u0005\u000f4\u0002Ui&3U\u001cOM/\u001cv2",
         "cLQd$:mE\u0016l#! D[-\n9{B\r1< d\u007f/h4\u0006La<a\u000e \\M%l?\u001bA@I17\u001cM{\u0007pz\u0010cH(8+\"L]\u000f8\u0014\f{S\u0007a\u0000\u0006ML\u0007d%\u0018DcNA&6mJ5d{!oj:\u007f\u001a,E\u007f<c*/\\\u001e\u000ex8?;@,~/",
         boolean.class,
         "x?\u000b7t7f7\u0011x\u00136w,\u001c\"50",
         "t)jmq4\u007f&{\"\u0010:t-\u007fx",
         "\r2H<\"m\r2_`.b\u0017y_~.w\u0010\b\r%}<",
         "\u0002IysH\b\u0002In/D\u0007\u0018\u0002n1D\u0012\u001fs<j\u0016T",
         "3s\u001d\\\t\u000b-{\u0007\u0013j\u001f)",
         "Zq~O\tyDyd\u0000keCd",
         "2[\t\u0019jH<RN\u0011mSqS\u0003PTr9uW$OV\u0005uMB{}\u000fl}\u001ekq\fn\u0017\u0015Z]\u0007iH\u001baW7So&Ea6\\\u0014\u0019MT\buO@;\u00178Ha\u0007bJ4]q\u00134k.d\u001eGEv1SpBoi\rt^\u0012ODnFI\u0012y^+MBAQT&\f\u0014\u0003;",
         "E\u000bOs6mE\u000bX/:b_@X1:wX1\ndj0",
         "{\u0010\u0010@f\u000e{\u0010\u0007\u001cj\u0001a[\u0007\u0002j\u0014f*UY2^",
         "1|y\u001d2h:shRO}(ij\u0011",
         "\u0013'\u001937`\u0018(\b|[c\u0016*\n3w",
         " '!L2= '6\u0010>2:l6\u000e>'=\u001daQh",
         " <e0\\\u0004.5\"8[\u001fc4oy\u0005<\u0003\u0003?\u0007\u0006\n\b3r*\u0006R\u007fk#6y\u0011')\u001f\u0013c\u0004~\u001c\u0003\u001a}\u001b?>8\u0013F\u00024\u0014\u0007>\\&\u0017) (o\u0005u1{.\u0001\u0003\t5y\fT>9\r\rit\u0000\u0002:/-sY\u0017\n\u0013\u0018m;\u0004\u0001r\u001b| \u0002a}:D\u0013 6,\u0014Q",
         "\u00019v Kp\u000f01(LkB1|iu~X\u000e\u0011\u0019h*\t:\n:\u0013F>\njtlP\r\u0005a\u0014d,52`\u0003LW\u001b5\u0000xNt\u0001%?\u001aZr\\\u0006\u0000{kf)0\u0002\u001eX\\\u001d)i\u000bpy'\fn\u0007`[\nl\u000f\u001dkY[\u000en\u0000\u001af'\u0019\r+aO\u0015.\u0010<U}\u001fe\r<s",
         "S\u001c\u0018z-?S\u001c\u000f&!0IW\u000f8!%N&^lrb",
         "U\u0018`\\k)[\u0011'Tl2\u0016\u0010j\u0015U'\f/\u0007eHs]\u001b\u001cF3\u001fj+|\bL\tY$whDua\u0013v\u007fl\u000eO\u0014\u0016\u0004n-U\u0004)fz+\b'\u0016\u0007K?}\u0011\u0014bx\u0005I\b\u007fwP s-x{@\u0002^M\u0019aK\u0000\u000f/x|:?s8\u001bWA\u0016A\u000f\u0006@u$KD\u001b@SbUYjeJ\u001f['{_V(Q\u0015%Pj/M;\u0017`o\u0002J)(\u0005g3\n9\r`v\u0002V\r/Au\u0007{\u001a\u0003@1/L\b\u0014\u0001wwO\u001e\u0014\bU+u>\u0017{2\u0015LJ;XU$]2\u001dHS\u001ei/#\u007fa-b\u000e\u0003^S2k\u001b8B5qv?'|",
         "_]>@k_QTyHlD\u001cU4\tmGJO(\u001d0jYpcCG@JTfU6BF\u0000snL\u007fHyUdvuQTvT{RpZH\u001ak\u0001QW\u007fGa^C\b}h@\u0001\u0000UQAF^\u0003SV\u0019IQbVe^pG}pRoizSm Y0x\u0003\u0001bHxgJB{aq",
         "bL'\u0007\u0002\u000bbL0[\u000e\u0004x\u00070E\u000e\u0011\u007fvb\u001bYZ",
         "\u0011@`\u000f>\u001b\u001fI'\u00079\u0000RHjF\u001aA\u0006c\u00065g&+j9\u0004\u00138\u0012\u0010w\u000b\u001833\u0011\f;/!?\u0012 \u0006\u0018G\u0004\u0010>\u00053\u0013EH\n*\u001a0\u0014F\f\u0013\u0007F4K=\u0013-\u0012\u0019pz\n`>>R\u0019\u0004?.OD\u0001P\u00037IF/!\u0012\u00191P\n!\u0019M\u0016K\u0006\u000e!=-m\u0018\t\u0012",
         "k!",
         "\u0012I",
         "h\u0019\u001bJ#\u0003h\u0019\f\u0016/\frR\f\b/\u0019u#[Uv^",
         float.class,
         "9Qw~\u0016\u00102^f1~\u0010<Qu",
         "|\u000b\"zT\u0007|\u000b5&X\bf@58X\u001da1em\u000fX",
         "_{;4|\u001f_{,hp\u0010E0,vp\u0005BAx.'",
         "ezgH\u001cLezp\u0014\u0010C\u007f1p\n\u0010Vx@!RB",
         ";|iL{W;|~\u0010wX!7~\u000ewM&F.W%\f",
         ">RM\u0015aI>RZImF$\u0019ZWmS#h\u000e\u000e;",
         "io\u007f\u001b\u0018viohG\u0014ys$hY\u0014ltU9\u0006B+",
         double.class,
         "z_'\u001e7\u000ez_0B;\u0001`\u00140\\;\u0014gea\u0003b",
         "/Hq\u001d%x/HfA)w5\u0003f_)b2r4\u0001q(",
         "C\u0000\u001cJ\u00122M\t[B\u0015)\u0000\b\u0016\u0003\u000e/K\u0014\u0000k\u0019\r^){w\u001a<T&\nc\u001f%|\u0016\u0000c89MVjW*\u0015E\u0014Zm4\u000b\u0017]\u0006S\b9a\u001cgt\u0010\t\u001a\u000b\u0005^\u001ek\u0019\u001fydH\u000fc\u0003~\u0013\u001dlCTs_(%O\nwA0nD\"Y\u0013CiX3ti4*H3HsH",
         "F{F_0qHr\u0001W7j\u0005sL\u0016\u0003FcM=A++gR\u001a\u0004\u0003rzL\u0006\u0005\fZq_\u001e\u0001/vqg)AiYa*,K\u001e}Mi/K=N^RPh\bDqPPtjH\u0013W8\u0001j\\QhQY\u001aFlJ9QkDYP0[:nRD/V=ifn\tC3neX\u0004_\u0000",
         "b\rp3\u0004w|\u0005j|er|\u0005i<Kn",
         ";hX$Z&;hOxV)!#OfV<&R\u00159\u0007y",
         "S\u0019\u00025|\u0000S\u0019\u0015ip\u000fIR\u0015wp\u001aN#G,([",
         "\u00199_\u0003\n\u0019\u00199H_\u0006\u0016\u0003rHA\u0006\u0003\u0004\u0003\u0019\u001ePA",
         "j\u0004g\u0006\f;j\u0004pZ\u00004pOpD\u0000!w>%\u001bW",
         "K]4|\u001a)K]# \u0016&Q\u0016#>\u00163VgqeFs",
         "\n`Pbl\u0010\n`G>`\u001f\u0010+G `\n\u0017Z\u0015z4N",
         "\u000f\bOg3.\u000f\u0004Ol\u000f&\u0000\b,lk:\u000bt\ndi?\u0016\u001f\u0017>bG",
         "\u0006&w\u0015}3Y{j\u0007\u00106\u001a:e6S.\u0007XW\f[>tt]\u0004j:yd}\u0016^\u000flyN\u0011S\u0001z/I\u000fOhwoX\u001e@iIvM2Rl{s~\nw2\u0007wZ\f|\nOYN>O:\nf}\u0013L\u0019z_X)\\-HMe:I\u0017rs{\u000fB\u001d}|MK+\r\fIFuh2Pnd\u001euh[\u0016l\u0014v+F}qN}S_/l\u0007|jXzw\u0014\u0010",
         "'tPWZt7mNP\"#8iX\u0002D4\u0019rG\u0002g)!wC\u0014\"!|kP\u0003\u001b&)pCo",
         "*A\rK:o/\u0019\u0002\u0014Qj+Q\u0018r<=\"O_H <*\\d",
         "\u0018>{uz\u0014\u001b!&d\u0016I\u0018&\u007flz{Jd&2\u0016T\u0014<g{}IN7\u001fey@\u00165`{\u007fSKZ",
         "<Q_'\u0018_u\u000eGg\u00019`\u0006Z7\u001aURV\u0019j@\u0003\u0005\tL.\u0014E>\nY0\u00199iRG;\u0001Go\tB%}",
         "l~:\t2}~!yMC\u007fv?J\u0013?eL$N\u0016$wlCx\u0013%f`(eI.\u001ek,{\u0013(#zyj\u001dC",
         "\nxi3\boL%i9nl\u001a4w$\u0002^Nw(sT\tN.}}_x\u00165s.n",
         "fT\u0019y\rt6\u000f\u0003<\u0014\u0012:\u0005\u000ff\r~\bRB>T\u0012'\t\u0015~\u001ay:S\u001e\u0006\u0012s9\u0010\u0003m\u000f)2h\u000bg\fj/\u0003\u0016=\u0007\u0012fUNb\u0004.3\u0003\u001eoS\u0012fVMe\u000bv2\bOcU\u0012aT\u00188\u001a(e\u0019\u0018kj",
         "n:^\u0005(66!PV\u0019\": T\\u\u0010jb\u000e\u000b\u0019?6:LKr\"l14",
         "[\bv8Mj\u0004\u0007yjpR.\u001dV\u0005\u0011k\u0005\u0006:\u000eM9\u0014%X\u0010OY3\u0002c/\u00158W%`&\u000183%=49[\u001b;Wi\u000fY#(n?\rd([mh>m$\u0002H.<z3\nZ\b({556\u001e4e*Ze.\u0002nV&`\t F\u0004\\V\u000f0k \"wm0p\n)GT\u00199\u0012\u0017km\u001el\t\u0004\u0007,\u0011f\u0012\u0015l1Kmj",
         "HF5\u0002h1KFj\fV+_\u0016@\u0018\bu\u001aZa]os\u001c]i\u0002\u0019\u000f\tYL\u0010\u0004*/xo,\b-+Po>g6\u0001Kl0\fwKDO\u001fft\u001a~g\"\u000f%K\u00077\u000f\u0011\n*yd$*\u0017\u001a`G\u001eg\u00168\u0002l',\t\u0010Yq\n0\u0003+PFZ.\u0000\u0001_W\u00047w\u0001kA`jq\u0011Ys\u0012:uBC\r",
         ">POa_\u001c5F\u00171e\u0006rA\n6\u0019\u0000t,\u001c?\f^eO\u0019g\u0003\u0001\u000e",
         "#`H0zo;}Yg\u0004r3xX>h@e?\u0005f=\u0017 e\ta<s;bC`\u0004",
         "o=;\u0002'Qk}e\u001c]S?yf\u0000]Q3ds\f6Lio\u000bBaBlr1F,B?\u0002",
         "K(_UO\rLzY]\u000es\u0013oS\u001f\u001b\u000f\u0015i>\t\u0012\u001aKx]\fJ\u0015\u0014\u0013",
         "\u001a2zT\f\u001dEogFa\u0018\u0006.%SP3W>v~\u0006\u0002n@yw\"\"vo[S[2h>dW\fCW2~Q 7q@Z[\u00070qSdD'\fUsuy\u000b<\u0017g{z\u001c\u001dKLRj\n\u0006XXrM&-\u001b\\xt82\u001bgV\u0005<9E~tl+%H<]Z\u001e4rK`4\u0019\u001cLzi_\u0004FG\u0002aU\u0007\u0005Zi|\u000f\f}E|\u007f\b_\u0012D~eMa",
         "2c\u0016\u0014xRe\"S\u0012\tE \u007f\u001f\u0012uMm\u00130 Bm^k%\u0012Q\u001b3>.\nPJ4/\u0016*9]~o\u00012DE=7-\u0014XDS\bPSvPo\u0015\u0002P[E1\u001f<7vk4\u0012,!i]Q?\u000eSv\\h\u0003R\u0004MR}>7\u0003mkf70\"TbN)\u001c sG~\f\u0000mqAj+\u001e\u0006l\u001baS\u0016\foX|8\u000bVd `j\u000f\u0001u^f1\n\u001f\t",
         ":n\u001eQ\u0011\t`|CAs\u0005v0}|\"\u000b\b!G`\u0015\u0001:\u007fH\\\u0012\u001d\u0014MxY?\u001a\u0006r\u001dQ\u000eZ\u0016Wx@?\u0006\"uYC:+5YX\u0007\u0012\u001c'N\u0019AJ\u001f1N\u0010c\u0016%\u0011Mc\u0004(\u001cea@c\u0019\r\u001dGPe#9\u0000ygW\u00102!YFe\u000f;4bZ\u0003L&\u0010}d<\u0012\\#y\u001bL\u000e\u00180y!\\\u0001_7~H\u0006\u0013\u0002'\u001c",
         "x8Yy/;y:C<\u00115k+E,m3mFS%xm|%V}w2\u0017",
         "S\u001c4\u0000?\u0000W\\j\u001eE\u001dB\u000fm>>C3~e0\f\n%\\y\u001cu=\u000f\\X.?3\u0011}x\u001a!\u001f_nF'?=\t\u001d5A\u0004\u001d3Df9~#6~y\u001az)\n^d\f\n\u0000S\u0013@D:1\u0012X~>\u000e7Rx|\u0001\u000b\u0000\u0000Ia\u001c\u000b:*`H\"'6__\\N&\n?y4~,A\u0016QhG+\u0014\rB\u0004\u0006$\u001e\u0016So\u001b~\u0015nO=\u001f)\u0004\u0010If\u001a7x",
         "w.ozJ\u0013 o*|;\u0004e2nN\u0003\u0007\u0012\u007fjFW\u0018\"p/sB&\u0007%~cJ, uM>V\\,$'={#0ZZeJ\b)EpnTX\u0002]/[jQ8CVL\u0003:y{UFd-\tN,n_=yZ~Q]<q]\\2\u00059\u0002Am<]\u001e/uudB^2Zj\u0003C\u0000/fgh^Z$\u001eob]\u00199ur8Vaw\"|=K[so|n;",
         "\u0006 }\u0017DqY}`\u0005)t\u001a<B7xzd-x+OpVsw\u0017HlxAG\u0012ekj~\"\u001aT+z[G\u000bewNyf\b`ZYUgLHmKB&\n\u0010n]B/(LT}A\\Orm\tm\u007f(C|qKo.yHluX\u001cJCMUy.UJXneH\u0016W|q[w\u0016qTq\"\u0012QxHz\u001eGU.\b*eLCvX\u0010 KB/F*$\u0006B|6",
         "i\u001d!\u0017Q>4\u0016/_m/`\u0003\u0003D\t=`\u007f0\u001c\t.6E,\u001d\u0001=\r",
         "\u0013EY\u001c\"yD\u0004\u001c\u001aSn\u0001YX\u001b.g\u0011$A9\u000ee]\u0017P'\"YIM`\u0017oe]>d$>qg\u0015y%oit:`\u000bhyC0\u001c:\u00021o$]?5nm)D\u0002>u\u007f\u001a[\u001a\u001a4s\u0017\u007f\u000e\u001d[O\u0011g,\u00174tJe\u0014\u001cAr$n\u001a9{D\u0011E8\"Bp0|e+jK\rQ\u000e60@uY\u00045s]\u001eD^>\u000b\u0013IJ[#1\u0017\u0004J\bS",
         "\u0001\\.0]{YG cloUF$i\u0000]\u0005\nz2lxTY `\u0005`Q\u000b5\u000e",
         "c;m0~zbd,|A\u007fa|\u0014,ptb;.0q|q\u0000yp%~7:eq-m\f",
         "t\u000ew\u0011t5|RiLp\n\"Zr- ;)Y5\u0017<:!J\u000e",
         "\u0012kq\u0001\u0012-\u000042Ec \n1\"\u0006='\n+&z\u0018!\u00157 G\tt\u00049K",
         "u:SI#\u001c's[Mkp).\u000eK+\u00170Nzt(2\u0014x\u007fw\u0004Jq[xN3.=[NN\u001b/#hNm\u0018\u000epnhP\u0013:\u001cyB\n\u000b\b'ml^>\f2@BT#M6D^\fa\rv~z\u000b\u0005\b\u0001zY\u000b\u001547h^T7\u001e\u0006FKl`5\u001d?\u001d\\!\u001d\"socZLs`AO(\u001cw3[1dL'<R\u000b`\u0001'o\"",
         "D\u000e\u007f\u000f\u001d9\u0013O:\tl.V\u0012[6= (\u0003a*\n*\u001a]n\u0016\r64o^\u0013 1&P;\u001b\u0011q6u^\n -\u0002W\u007f\t%\u0000\u0015{~M\r7\u0007l?\u000bU4\u0011l6)\t\u000e1oEN77ECf)\u0006&=ev/<\u0012 [A\u001d\u000f\u0019\u0001{`/\u0010\u0010\u0014@|IS\r0_Bv\u0001/\u001e@kN\u00020CQ\u0007HP DN=L\u001d \u0017>",
         "v!fGQM?~~\u0007H+$|zOc\u0011s!\"7LJ)co\\Q\u0010\"\u001b",
         "yG\u0000tCz%^\u0000t(ywI\u0003\"DK \b_|\u0019\u001c$\t\b{X& D\b((",
         "}VR7\f\u00028\u0016\u0006c\u0004`!B@\u000f\\\u0012\u000e\u00030!..:/2l:\u0006|\b\"6?\u00045)*$\u000f\u0005\u0015\u000f<g&<)\n!?\u0004-\u00027'\u0019^Y{$%\u0006\u0012%635\u0016]+ \"]\f<\u0007\u0014\u00073fP\u0000\u0001-\u0014\u001c\u0001+\u001e\u0000\u000b/,\u001e*)\u001cf\f)$\u00134\u0013-\u0006%_\u00109`Y\"\u0004Rl\u0011\u00019\n\u0001]",
         "n]vb(,%]jyJ'9Brw&\u0015m\u0001/!rBo\u0006jvs\u007f6\u0005++J",
         "n~/BoTk& \u001d\u0004Wke\u0000\u0016tK\u0002r\u007f\u001ahK|t$\u001fv7",
         "{\u0003,v\u007fT$\f#$BX1\u000b\u0000g\u001dx7R\u0005P\u001eg\t\u0007:W,b\u001b\u00133c\u001er\u00162<F0g#)\u0007B\u0001fs!8+.]\u0007\u0004$D ^u\tf[\u001dar)bP\u001f].V6\\,n\u0011\u0002aB\u007fE\u0000\u0010#h{\u0002\u0004\u0005\u0019W&q0\u0013\u0002h.T\u000b5\u0013W8D1\n/\u001a/\u000f.\u0000f 3\u000e&\u0013]$~Ut\u001eg 3U'n",
         "G\u0019X\u000e,SD\fF\u0003P\rH\u000fA\u0000<?\u001aB\u0011[P\nO\nH\u001bk\tZ\u0014Eg2\u0002\\\u001a]\\1\u0017B\u0017!\u000bi\tI\u000f_\r2\fWs",
         "A1%e}\t\b+{rC\u0000\u0015c@@\u0012\u000ekrz\\%\u0004Y,u`\"\u0018w\u001eEe\u000f\u001fe! m>_u\u0004E|\u000f\u0003A&d\u007f\n.V\ne;\"\u0019D\u001d$}z\u001aR\u001d-_& r\u001e^8\u0018\u0019\u00062}_)\b~\u0014mY\u0013<c*Zk 7B\n{Y?>W1g?|#s.Y\u00009\u000f\u0004),z?\nX~\u001cx\"\u0003A?wex\b9q k}\u0015\u0003umk.e",
         "k0:EB\f<q\u007fC3\u001by,{s\r;2Cxm\r )c\u0012Mh\u000fji>Lk\u0000jP\u001aG_>\u0005K\u001bFw\u0017\u0012d\u0012CTD\u001fB\tzQ\u00029; xa\u0017\u0015Z\u001cx\\\u00032e2\f\n?\u0004}#mnBhb+\u0006w99O\u0004rX,\u000er\u000fys=8:\u000eNT9lz\f<K\u001f3x2WVE8\u0000}\\Q\u001fie:UM\u0014U",
         "2\u000e\u001eQ%@w\fLRGK \u0013\u0014\f+ytROVy.6\u0000\u000f\n,\u0013'U\u001e\u0004GU\"\u0014\u0015\u0000zDw\u0005\u001bk<A6\u000e\u001fV-\u0014'\u0000t",
         "^2\u0012V\"e\u0019v\u0005RZ8L7\u001b_6\n\u0018zG\u0001j][:K\u0006b6Qw\u0011WZ",
         "7=@O\"'9pND\u001e}qa\t\u001dUs\u0003\u0004\f\u0015X(\u001b|\u0010O[i\u0018\u0017\u001c?$d1\f2\fYgg\bK\u0005c\\7v/(Q!!\b)Of\\\u0000\u0000\u0010-Y b=)4L'25=\u001d.{'=\f\u000btF's\"+.$\u0007=>0^&\u0014 *LcF\u0004\n\u0002\u001au#`!\u0019tfy;5\u0000\u001f{#0M\u0012\u001egq!v\u0011\u000by|]",
         "0m<$[mhv2wjydw6}\u0006K60o*[\u001cwjg\"Rxlm-#j",
         ";Uk\nh-:\n*FW,0\u0003{\u0001Wyh\u0005,\u000bm}%\u0005\u007f{",
         "U\u0004\u000fB4\tV\u0011\u0011OHWZ\u0012\u0016L$e\b_N\u001aH\u000b\f_\u001d\u0011:JHV\u0016JH",
         "c'_}g\u000e*xG=~h1zCuURf'\u0019\r`\u0002#tZ6c\u0017=y&",
         "\u0000Otc\u001c?\u0000Cth (\u0000W4lg8iK(gX&\u0002Vrl ?\u0015\u000e+=I?\u0019\u000e \u0001",
         "Nm4` \u001f\u001e?:fJ\u0007\b|q(-\u001eh\bN+\b:^\rM\u0007p_}\nt0\u0014\u0013}<t\u0018\u0015\rN<W\u001b4^H\u001aj\u0010\u00002_00\b2\tK\u001ed=6\u001cf0n w\u0018b,6b7XX\b1\u00062/\\+1\u0016\u000e\u0019N,n4$(`9Vc\u000f3\u0019of\"'\fU\u001dYY \u0012\u0014k7f._\u001a`\u000b5s\u0003H,u3(\u0006VP",
         "I' \u0010[\u000eCjzAc\u0000^*pI\u000f2\ng+\u0015[eH9kO\bXYlzAc",
         "G\nB\u001e,'D\u001f\\\u0013PyH\u001c[\u0010<K\u001aQ\u0007HPdD\u0006C\u0007;y\u001e\r;",
         "\u0019,M0/\u001fNm\b6^\b\u000b0Et\u0007-\u001bX\u000e)8\u0000V-L$\u0007\u0002{fW\u0016\u0019\u001cK^s\n!.lDw\b10V,m\b\u0018-kdWp\u000f)\u001fF\n\u0010/7F`x\u001b7Wvep\u0012o/{'\u0005-f\fB`\t7$\b\u001d&y-\u0019\u0007{m\u0004/\u00171z%W23QkSNI4\u001d\u0017'\tv:P\u0019,51?\u000b_l^,e\u0000'p\f(2\u0011YvW-,m",
         "%BI;z,$\u001d\bwE>7\u00050't\"$B\n;u*7y]{!(qCAz);J\u0014\u0001.+}p\b\u0000&8F",
         "O\u00176M\u001e<O\u001b6F\"/K\u0015fUY8&\u0013jIZ%M\u000e0B\"-G\rs_I0\u001d\u0006\u000b",
         "0Q$\u0018UiyKz\u000fk`d\u0003q\u0000$H\u0007p!\u0014\"x\u0006\u001fP9\u00155\u0004\u0017M\u001e\u0004?\u0002ooE)ZqIa,PKx^[\u0005\u0011@\u0015moLVB\u0019~B\u0007[~\ffb,\u000bF4\u0012v\u0013044FP\u00027n\tm\u007f$2Z\u000foW\u001f/k\u000el\u007f\u0005\u0017@!nX&\r:y\u0016z}Rc\"\u0011,\f\nx,B\u001d\u0005\nc0_v\u0018PhHUw@\r52Sr\u001cZ\u0005",
         "LtvRqd\u001b53T\u0000s^hBJb_.\u001faYXoO/j\u001bIS7\u0004C[__\u0017/uRfj\u001c\u000ebQ|/\u00164eWdm\u000f&b\u0016Q--8VEo++;k\u001axf\u00029kwmU\r\u0018lz[f\b\u0007bBrI\u0014\u000eC`E_K?M`8x\u0011\u000eed\u007f/\u0019'a+xw\u0014<~@e-\u001fD7Mj(C5oVd{r",
         "To\u0019m{ZZ\"\u0017fG\u0000\u00123c3\u001e^fQS$\u00175|y[\u000e\r\u001a\u007f\u007fUm\u0004%`pom\u001e\u0018t\"\u0012/\u0001[N%w\u001a\":\u0005aR2z\u0019\\ \u00154\f_atb\u0017}\n\u0005/I-:*yUs<?\u001f\u0003fE0?>\u0005`\u0011\u0004\u0005\\\u0002@x<\u001f<\u0003BT0\rU\u0003fYV?\u0004XgY=\"^S\u001fK<>\fB$H) \u0001>",
         "\"sZ\u0017+\u0004,>T\u001c\u0017^d/PJzA1s#Su\\)F[|Md\u0004fTi(~\u0016I\u0005T(G7m\u0006sHV\fA\u0005UY\u007f\u0014J.i[j\u0014?&Rtp+JRfmw0H\u0007rmu\u0015l4\u001cwZ.H;sRK4\\\rH.r\u001ahVqZ{,g\u0006|HK\u0013:[,oZ.{\u001aGr\u0000%\u0003S\u0015n\u0007q<[IpZu\u0003",
         "a\u000eH'w>i\u000b[`\u0014\"([y\u001aE,VJC\u0006r&d\u0014L:u:J&|?X=X\u0019\u00197i}H<|&X!|\u001e]%]\fk2\\au;y%\u001d'-8o%\u0014\u0005q\u0002O&gbO;;\nD\u0005~*C,T\u0003D\u001e^\u0012c1w\u0015\u007f2B\u0003h\u001cj\t^e+\u0001N\u0016`Zr+h\u0017]+e+jI%cr-:FT;i#iw",
         "wyG\u001a\u001fqwuG\u0011#bs{\u0017\u0002XuTt\u0006\u0015X\u0018fd\u001c\u0000Ss{>\u0017x[yx}\n\u0013F#s\u0005",
         "_!N\u0010\u0015\u000f\u0006\"\u000fM,S\u0018tL\u001fPU\u001e\u0019Z\u0016E\u000b\u000fz_NJTd",
         "=a\n\u0001? 6bQ\u0018O|!eR\u0007#Nu!\n^Og-(\nX+|*b\u000b`# -uN\u001e%{(k2",
         "-\u0013\"\u0013n#j\u001a>\u0018R#\u007f\u000f \u0015>\u0011/MzBR>s\u00158\u00029#)\u001e@",
         "5\u00192+Z\u0014+\u001f!v5\u000e6\n>/Y<dHaw5\t1\u000f74\u000e\n$\u0011:H",
         "\ti^t\u0019\u007f^(\u001brhh\u001bu\u007fd\u001aoh:Og*Shawd\u00122\u000bhIP%2u?L\\4jz\u0013ko9fZ\u0010\u007f=\u0019p\f\u0019}j\u0019L\t\u0004\u001dn\u0010}[fbB/sg\u0014gJ\u0005Fl6kP\n}q2lt\u000fo[&^3\u0007mw\u0016O`\u00035\u000e\"\u007fIUMh\u0004K\rQk]g\u0017|\tpS4&u\tkO)MhS`75\u001fl\u0004qI3Di\u001a\r",
         "\"J-\u0015\u001b;*\u00163H\u001f\u0004z\b\u0019LZxjs8\u0010Chg\r>KFv\u001b",
         "l\u0018\n\u001eR\\r\u0017\f[kRh\u001c\u0015I\u0002^Q\u0012\u0015Y\u00068cB\u0010H\u0017Fe\u0019\u0015Vk",
         "DB}b\"?ID`lHj\u000f\u000b_R\u0019dq\u001aeN.nCDjr)rmvZw\u0004u\u007fI?\u007f55olZn\u0004i[N{m\u0001DLbz))s^u;oqpHu2M-JhvA*\u0013s\u001cZbM\"bd|rK\u0018VyBEy+]XbdK4TMYx-wIiFF\u0012qiI\u00192c)rGJ\u0003j-2\u001dC8v+b^'=.#1S\u001d9c#b#",
         "\"?\u001fB'~(h\f(!y8c\u0005D\u0013-t:[\u0012D$8<\\\u0012?/.d\f(",
         "|_#g\u0011{tZ0 rg5\n4k\u0015~U~\u000bh0Zc{\bDH?@|1s,s@J1[-msJ\u0012X\f>ul/S8RbFuK\nivh!~\u000e|[F+cOx_Zs!\u000f8e~tE\nOa]tU6ysZ+w\u001cH]O\u0013 7S$\u0019#a\u001flhk\u001c\u001a\u0014nuF6k\u0003nw\u0018N}Bo)Zt}\u0013\u007f#&",
         ";9\u000b\u0018~\u00198,\u0015\u0015\u0002G4/\u0012\u0016nubjON>\"`hC\u001a8P!,J\u0011c\"5j\u0013\u001d~\\31\u0016\u0003\u0002",
         "<L9\u001d,G=N#X\u0012I(\u007f:YnYS^f@~T-X=E`(",
         ";{\u000f\u0018\t3?;Q\u0006s.*hf\u00068)C\u0019u9\u0013\u0016e\u0019V\u0018\b\f8\u0018\u000f\"\u0010.g\u001eO\u000549?\u001af*C\u0005F:b\u0002\u0010!G\u0014d\u0004L\"K\u0000S-<vK~\u0004\n\u0015\u0002b5Y\u001d\u0016\u0005I\u0003\u0007V\u0018\u0015b#N_O\u001bo?{^\"\nJ\u001bm!,;Yyf\"I\f[%\u000ff\u001ar~6S_\u001d'e%?\u001e\u0012-~4T\u0003H&\u0006(\u0006\u0007\u001f7x.]\u0002\u0001K",
         "\u001b7hYs,C,f\nB8O-b\u0000.\n\u001fa8VB,Zic\u0017{'Y2zg",
         "@zn:\\\nJ-}PZ\rZ&t<hP\u001ax\"PG\u0001@>c;Z[KF*6U^\u00177r-[\r&",
         "\u0005-)\u0011M=\u001e*c\u0010u<\u00160xN\u0019\u000eAp(\u0011OY\u000b4$N\fh\u0006#a\u0015u(G0dSD>\u0010>$)\u0019`\u001a dW\u001f;\u001f>\u0018",
         "\u001fe8S=vEweC_zS;n~$$\"Jfp\u0016m4hz\\oZ\u001eh[n%T\u0000I{Z;xNZEg%Z\u0018)6\u0001\u001ez\"peydD'JzZ`N\u001bjgL\u0010gB'C\u0004 V\u0003l}~\u0014PCL\u007fA\u0011g\u0011}b\\\u0011];TKb=QNk_\u000e<m.M7>5oO,;\u0001;\"A'\u0007F>y\u0007gl[dr\u007fwu\u00012}\u0016-g\\\"\u001f",
         "\u0001/>UJ|\u00020cD&!\u00017:LJ\u0013Utf\u0010\u0016DWs\"M\u001fy\u000epc\u0010&"
      };
      m = var6;
      String[] var7 = new String[139];
      var7[1] = "java/lang/Integer";
      var7[8] = "java/lang/Void";
      var7[14] = "java/lang/Long";
      var7[18] = "java/lang/Boolean";
      var7[41] = "java/lang/Float";
      var7[49] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoTrade";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "%sUse ;trade command to access the trade gui";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Trades with villagers for you.\n\u0001";
   }

   public static class VisibilityRule01 implements Predicate {
      private AutoTradeModule m$$CzFhMzuSwPLfqN3zJO2CRl47ey5iZjjEbf5v9e8DMwdSNQa61cXRckGBzUgWezkbAOabqaeKN6EixJKLE5TeIqABbF2H8U1ya;

      public VisibilityRule01(AutoTradeModule var1) {
         this.m$$CzFhMzuSwPLfqN3zJO2CRl47ey5iZjjEbf5v9e8DMwdSNQa61cXRckGBzUgWezkbAOabqaeKN6EixJKLE5TeIqABbF2H8U1ya = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$CzFhMzuSwPLfqN3zJO2CRl47ey5iZjjEbf5v9e8DMwdSNQa61cXRckGBzUgWezkbAOabqaeKN6EixJKLE5TeIqABbF2H8U1ya.m$$cKC2MfqoZTXCjAS8tveMvPSyDN25TfLP0fQMDijEeTMQQV5LYM2T66hAGDYJgeyaGSCrAT8E6BnCP0MxxsxOqrlbXm04Z3pwi;
         Boolean var3 = (Boolean)var2.getValue();
         return !var3;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private AutoTradeModule m$$YEeMmcRdhGYje2dm891EuemOx6rCiudEr0ARNqvHRhIHasXwyVHiwbOKR0UUGdsWVPvyHy7qaPheR2CYH0A0AWM3EiEU0b8m7;

      public VisibilityRule02(AutoTradeModule var1) {
         this.m$$YEeMmcRdhGYje2dm891EuemOx6rCiudEr0ARNqvHRhIHasXwyVHiwbOKR0UUGdsWVPvyHy7qaPheR2CYH0A0AWM3EiEU0b8m7 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$YEeMmcRdhGYje2dm891EuemOx6rCiudEr0ARNqvHRhIHasXwyVHiwbOKR0UUGdsWVPvyHy7qaPheR2CYH0A0AWM3EiEU0b8m7.m$$cKC2MfqoZTXCjAS8tveMvPSyDN25TfLP0fQMDijEeTMQQV5LYM2T66hAGDYJgeyaGSCrAT8E6BnCP0MxxsxOqrlbXm04Z3pwi;
         Boolean var3 = (Boolean)var2.getValue();
         return !var3;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
