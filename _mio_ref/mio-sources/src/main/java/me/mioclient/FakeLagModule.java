package me.mioclient;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.common.ResourcePackStatusC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.query.QueryPingC2SPacket;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class FakeLagModule extends Module {
   private final Queue m$$UZLQMnppv4Nl6bZQd3BFnszRbQjneUmejlvWlQT0lxYBtwquUB5OSvMLqEkf3ZqEw2ZSsnCQCC6bA0rqlV1TgiSUIynHw4gKw = new ArrayDeque();
   private MioType0042 m$$9ko800EchZL56x2J5TNUpRy586Qv2MlBXqtfaCOBAs3vJYhDWMCaTRQ1bYRWuzQugEfJxbr9kErEr7HCKq2c9HOGN11sEYUl1;
   private MioType0042 m$$akHvgVptTPZzL21NofkPADzkuEax9O4X7VVLkbkBcGlgFXTEvKuw2RxGNTbb3tWNSTcZRLJ6NpIEHMMxi8uCNuyOcZIKCwurz;
   private MioType0042 m$$Qews7NjDE4BP0yN2xGC1LdCqAZUyiPCKjCv665Wfmzfhv5zNuKAhPN7fDvpBUdJStEHPbiATBXkQzzAB3C1UW7JAXsgbpHFPT;
   private MioType0042 m$$icn3BlrGijj5uc5kTHGklCt5dGO5Eh8SHquLmYYOPm9ms66pHn3t3fKAHDwbEq17HvJqkHObLjnv6GtCu6SMsR0Y3hkMBWQWu;
   private MioType0042 m$$q2u74jFQMbcyjaLIWInZBC7pfomFTgQF3EjqoIqgLsibjBaFhSvdRh17992uPdOxIvlk43EFKAm88JCnJdFm0FmuKOo3PheCS;
   private MioType0042 m$$BczDtdhETl88f1Z5OiNRR5K4OowG39Ftzj7JcM7NUlTFEyPc1rgnIh07waT7hVqgEAElJtFz3C3C5vJOvHdxbUQ1IV4WASeIE;
   private MioType0042 m$$3SFub6gxgzCTvzJasN4GQguBil9fVW1lLgkO6navY8WD6VIL3wCYbVqQYz1yrNDzqu5PEqmhfPa0FIogwsrPopU8IH7bhD0Q8;
   protected MioType0042 m$$6coC2Bv3c6fyXWo3uX2Vn54bIlIaezawm0zEFpxqnML4QVcDT6X99ZsxUv4m3yqTCFt6srOw8bUlxE2gXEWvwYqJrVAq4B3js;
   protected MioType0042 m$$9zwkhiYkF7Qa9aANlJQOMJejDiHT7OlucgaX0qySpFBJP20JAUzxMk5JrWoEySaAh6XlhVniqjXzhSwCZttHAXZkPyNX1zp2f;
   protected MioType0042 m$$fEUOreYSxnWi57NPP6EwLVoPm1idfVySbmxcLsvUQEsJrX06XJJrc5N9RlOJ5fNBvTreYOMpBtUDTQLfSKHsk2kx36JiMWe9n;
   protected MioType0042 m$$La6QbMDdLdcR1xrlrKz6fmtnzOPMjpsZsX4Ou6xVfss3KHvYljWHBoVsFn5VIcLJddbk38eLBQKbfRoDBSY3La79wfVaLt20C;
   protected MioType0042 m$$ri1OyehWz158821SBIcB0fqrgfkMvJuAMayIk73WXEw2GJocZTf9haRZXD4C2IVA7M8SzXrCN0Tzeh7KfqxPwMbztZ6H5Qe0x;
   private MioType0042 m$$smrL4JmiJYRE5PgmpNPenl7CvugOumOyYJv1e0LzZbLan9ED5J9PRku5G0RF0DzNv6xbDitI5BmK3yS211GER6yim9vnqLga6;
   private MioType0042 m$$YhyqSuc0MA42qNUygD4ipt02HPvnTxyoAiZ93IUOoSWGaXFyZajxDYyYwpxZPcfLscOtjhy9IvbNmfITXXdG87Hkv2Kpyj6Xw;
   private MioType0042 m$$4t0WtSklsS8zuHoJmRtUBdiaXlzqB04rCQqHROwZHdusRH4M3ZLv5CRezDob8CiOTCmY7jWgDPyAMo7Hu6Kbgr3U9qr6bsgfR;
   private MioType0042 m$$hyy8tEh9a1ubKY3bCsoKjAi8egRrww5CMO7ki3E2veah9u2tzQS3vGVSaC9jgu93n2Q7H7B8GHDXJRNwXi8wZXWECJnpAkIOG;
   private MioType0042 m$$BdpsJxM1evGfWpHOdxYc7uldPl1KRIqpAlikO0u6XILsk0CreoHZWTlWUZWWSaGFXSzuqhPN2XLfeRRJfo4VW7hfeV9HR45qf;
   private MioType0042 m$$lBegZ1LRQrgNQLBgwBDFZf8rpPWqmiEGrb2NDtd0hGQcS2sr5KiO6V2gpoq8pIkGK22M86YQmHv83k8Q4YG8JgF7tMNDRWCwJ;
   private MioType0042 m$$6egskGMviKMBgFN2zEDeddMiV3gsLog3AJIZJiXt3PhZjWFrNGd45YplebSOrjcOmhWzdvqVIeoAeVeiv3DPOsK46QNWqWak3;
   private MioType0042 m$$RLCGUHzadfj9RQgppTA9fVhKwjTyneOKEiynPdzx90Zd7Gpgal9NwExMR3x2dwNC9kFEdDx46UTCJwSr0qsCrSgKm8WQ3gnpt;
   private MioType0042 m$$4pq5Ewu4kdf0AQPWDoX4NEVPRORD19ybugcJZAlUoWKdM6vli8ZX8k0xxaqnT3PgFvbxD4BMeKfY2pEFeKvtHC5qjeW16mVGU;
   private final MioType0557 m$$b7Ko1JDajPhFAX2QA6gFhCLCF4bBZ21Mvi48CkMjYTw37Czn0MaxYPmZiEfpADRGeoCt9pVpWYJfJknruEduRM3xHgrdYKubS;
   private final MioType0557 m$$uVLMnYFAEanLicxS7rzilWhMkIq8QOQGqmc99bAX1nRiGkQw4IumIEEgY5XY3qW8rMko8dQQUU5iKbKR1o4UoPuPXDSrrL2zC;
   private final MioType0557 m$$WdFbZBzw8hhObH3b0d7YzCSCiCzek463QV1KsOSeEr1pUBdON3UQ54cufOLt1twbBxdND8AJ1GbOxZ7BGrYq1yGTxFDITqfM9;
   private MioType1699 m$$E4a5dxoKnHlx5EDJr3zOyfnKlyaKAMbRqTfWdpnAFekKVUS34WfdUk6aKLowcQ2YSVdAtyABBJnwDtlaC6gysjPilNMaNSWbV;
   private Box m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO;
   private static int protectionSeed = -686939672;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public FakeLagModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      FakeLagModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$b7Ko1JDajPhFAX2QA6gFhCLCF4bBZ21Mvi48CkMjYTw37Czn0MaxYPmZiEfpADRGeoCt9pVpWYJfJknruEduRM3xHgrdYKubS = new MioType0557();
      this.m$$uVLMnYFAEanLicxS7rzilWhMkIq8QOQGqmc99bAX1nRiGkQw4IumIEEgY5XY3qW8rMko8dQQUU5iKbKR1o4UoPuPXDSrrL2zC = new MioType0557();
      this.m$$WdFbZBzw8hhObH3b0d7YzCSCiCzek463QV1KsOSeEr1pUBdON3UQ54cufOLt1twbBxdND8AJ1GbOxZ7BGrYq1yGTxFDITqfM9 = new MioType0557();
      MioType0042 var10000 = this.m$$Qews7NjDE4BP0yN2xGC1LdCqAZUyiPCKjCv665Wfmzfhv5zNuKAhPN7fDvpBUdJStEHPbiATBXkQzzAB3C1UW7JAXsgbpHFPT;
      Predicate var10001 = var1x -> {
         MioType0042 var2x = this.m$$9ko800EchZL56x2J5TNUpRy586Qv2MlBXqtfaCOBAs3vJYhDWMCaTRQ1bYRWuzQugEfJxbr9kErEr7HCKq2c9HOGN11sEYUl1;
         return var2x.getValue() == FakeLagModule.MioEnum1632.PULSE;
      };
      int var4 = 462569197;
      Predicate<Integer> lambdaLocal3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal3, var4);
      var10000 = this.m$$akHvgVptTPZzL21NofkPADzkuEax9O4X7VVLkbkBcGlgFXTEvKuw2RxGNTbb3tWNSTcZRLJ6NpIEHMMxi8uCNuyOcZIKCwurz;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$9ko800EchZL56x2J5TNUpRy586Qv2MlBXqtfaCOBAs3vJYhDWMCaTRQ1bYRWuzQugEfJxbr9kErEr7HCKq2c9HOGN11sEYUl1;
         return var2x.getValue() == FakeLagModule.MioEnum1632.BLINK;
      };
      int var7 = 462569197;
      Predicate<Boolean> lambdaLocal6 = var10001;
      MioType0042 var5 = var10000;
      var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal6, var7);
      var10000 = this.m$$akHvgVptTPZzL21NofkPADzkuEax9O4X7VVLkbkBcGlgFXTEvKuw2RxGNTbb3tWNSTcZRLJ6NpIEHMMxi8uCNuyOcZIKCwurz;
      Runnable var9 = () -> {
         MioType0042 var2x = this.m$$akHvgVptTPZzL21NofkPADzkuEax9O4X7VVLkbkBcGlgFXTEvKuw2RxGNTbb3tWNSTcZRLJ6NpIEHMMxi8uCNuyOcZIKCwurz;
         Boolean var3x = (Boolean)var2x.getValue();
         if (var3x) {
            MioType0042 var10000x = this.m$$akHvgVptTPZzL21NofkPADzkuEax9O4X7VVLkbkBcGlgFXTEvKuw2RxGNTbb3tWNSTcZRLJ6NpIEHMMxi8uCNuyOcZIKCwurz;
            boolean var4x = false;
            Boolean var6x = var4x;
            MioType0042 var5x = var10000x;
            var5x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var6x);
            int var8x = -198902423;
            MioType0042 var7x = this.m$$akHvgVptTPZzL21NofkPADzkuEax9O4X7VVLkbkBcGlgFXTEvKuw2RxGNTbb3tWNSTcZRLJ6NpIEHMMxi8uCNuyOcZIKCwurz;
            if (var7x.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var8x)) {
               FakeLagModule var9x = this;
               if (!var9x.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
                  FakeLagModule var10x = this;
                  if (var10x.isToggled()) {
                     Box var11x = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO;
                     Vec3d var1x = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11x);
                     m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastX = var1x.x;
                     m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastY = var1x.y;
                     m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastZ = var1x.z;
                     Vec3d var13x = var1x;
                     ClientPlayerEntity var12x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     ((Entity)var12x).setPosition(var13x);
                     Vec3d var15x = Vec3d.ZERO;
                     ClientPlayerEntity var14x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     ((Entity)var14x).setVelocity(var15x);
                     Queue var16 = this.m$$UZLQMnppv4Nl6bZQd3BFnszRbQjneUmejlvWlQT0lxYBtwquUB5OSvMLqEkf3ZqEw2ZSsnCQCC6bA0rqlV1TgiSUIynHw4gKw;
                     var16.clear();
                     FakeLagModule var17 = this;
                     var17.disable();
                  }
               }
            }
         }
      };
      MioType0042 var8 = var10000;
      var8.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var9);
      MioType0280 var14 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      MioType1056 var11 = new MioType1056(this);
      MioType0280 var10 = var14;
      var10.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var11);
   }

   @Override
   public String getInfo() {
      String var10000 = recoveredText$2();
      Object[] var10001 = new Object[1];
      int var2 = 1536880192;
      MioType0557 var1 = this.m$$b7Ko1JDajPhFAX2QA6gFhCLCF4bBZ21Mvi48CkMjYTw37Czn0MaxYPmZiEfpADRGeoCt9pVpWYJfJknruEduRM3xHgrdYKubS;
      float var10004 = (float)var1.m$$soWawec81hvWV7nPTtuAB0dywL8rsvleiH1pi3LBWbIn19f31JisPAWlSyZspRnbMgmaY138X76NF1X1YqULzrhMutuT4b2f8(var2);
      int var3 = 1148846080;
      var10004 /= 1000.0F;
      int var4 = 1036831949;
      var10004 -= 0.1F;
      float var6 = 0.0F;
      float var5 = var10004;
      float var7 = Math.max(var5, var6);
      var10001[0] = var7;
      Object[] var9 = var10001;
      String var8 = var10000;
      return var8.formatted(var9);
   }

   @Override
   public void onEnable() {
      int var2 = -1036018400;
      MioType0557 var1 = this.m$$b7Ko1JDajPhFAX2QA6gFhCLCF4bBZ21Mvi48CkMjYTw37Czn0MaxYPmZiEfpADRGeoCt9pVpWYJfJknruEduRM3xHgrdYKubS;
      var1.reset(var2);
      Queue var3 = this.m$$UZLQMnppv4Nl6bZQd3BFnszRbQjneUmejlvWlQT0lxYBtwquUB5OSvMLqEkf3ZqEw2ZSsnCQCC6bA0rqlV1TgiSUIynHw4gKw;
      var3.clear();
      int var5 = -346072799;
      FakeLagModule var4 = this;
      var4.m$$g2LUVUXShykNZIMNc1D6jpEQDqVAq7Rtw8mSHA9zwSrAI5DlDzHtLukqc8gYrbE0yDfSW08qYq0sh6FqufurTBFAmWtgcp9lO(var5);
      FakeLagModule var6 = this;
      if (var6.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         FakeLagModule var7 = this;
         var7.disable();
      } else {
         int var9 = -348819021;
         FakeLagModule var8 = this;
         this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO = var8.m$$wYSX7h0ODqtiFZPYafucA95zvDvcRagM161nZDbZYgeTscuu5aa9BI1C3i44YzQpddMcFL3xz7JlcXDJvpeDn0qWSiucNJvvC(
            var9
         );
         int var11 = -1036018400;
         MioType0557 var10 = this.m$$uVLMnYFAEanLicxS7rzilWhMkIq8QOQGqmc99bAX1nRiGkQw4IumIEEgY5XY3qW8rMko8dQQUU5iKbKR1o4UoPuPXDSrrL2zC;
         var10.reset(var11);
         int var13 = -1036018400;
         MioType0557 var12 = this.m$$WdFbZBzw8hhObH3b0d7YzCSCiCzek463QV1KsOSeEr1pUBdON3UQ54cufOLt1twbBxdND8AJ1GbOxZ7BGrYq1yGTxFDITqfM9;
         var12.reset(var13);
      }
   }

   @Override
   public void onDisable() {
      FakeLagModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var3 = 964157091;
         FakeLagModule var2 = this;
         var2.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN(var3);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      MioType0042 var2 = this.m$$9ko800EchZL56x2J5TNUpRy586Qv2MlBXqtfaCOBAs3vJYhDWMCaTRQ1bYRWuzQugEfJxbr9kErEr7HCKq2c9HOGN11sEYUl1;
      if (var2.getValue() == FakeLagModule.MioEnum1632.PULSE) {
         MioType0557 var10000 = this.m$$WdFbZBzw8hhObH3b0d7YzCSCiCzek463QV1KsOSeEr1pUBdON3UQ54cufOLt1twbBxdND8AJ1GbOxZ7BGrYq1yGTxFDITqfM9;
         MioType0042 var3 = this.m$$Qews7NjDE4BP0yN2xGC1LdCqAZUyiPCKjCv665Wfmzfhv5zNuKAhPN7fDvpBUdJStEHPbiATBXkQzzAB3C1UW7JAXsgbpHFPT;
         Integer var4 = (Integer)var3.getValue();
         long var10001 = var4.intValue();
         int var8 = -1642444778;
         long var6 = var10001;
         MioType0557 var5 = var10000;
         if (var5.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6, var8)) {
            int var10 = 964157091;
            FakeLagModule var9 = this;
            var9.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN(var10);
            int var12 = -1036018400;
            MioType0557 var11 = this.m$$WdFbZBzw8hhObH3b0d7YzCSCiCzek463QV1KsOSeEr1pUBdON3UQ54cufOLt1twbBxdND8AJ1GbOxZ7BGrYq1yGTxFDITqfM9;
            var11.reset(var12);
         }
      }

      MioType0042 var13 = this.m$$icn3BlrGijj5uc5kTHGklCt5dGO5Eh8SHquLmYYOPm9ms66pHn3t3fKAHDwbEq17HvJqkHObLjnv6GtCu6SMsR0Y3hkMBWQWu;
      Boolean var14 = (Boolean)var13.getValue();
      if (var14) {
         int var16 = -1955929507;
         MioType0042 var15 = this.m$$3SFub6gxgzCTvzJasN4GQguBil9fVW1lLgkO6navY8WD6VIL3wCYbVqQYz1yrNDzqu5PEqmhfPa0FIogwsrPopU8IH7bhD0Q8;
         if (!var15.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var16)) {
            MioType0557 var24 = this.m$$uVLMnYFAEanLicxS7rzilWhMkIq8QOQGqmc99bAX1nRiGkQw4IumIEEgY5XY3qW8rMko8dQQUU5iKbKR1o4UoPuPXDSrrL2zC;
            MioType0042 var17 = this.m$$3SFub6gxgzCTvzJasN4GQguBil9fVW1lLgkO6navY8WD6VIL3wCYbVqQYz1yrNDzqu5PEqmhfPa0FIogwsrPopU8IH7bhD0Q8;
            Float var18 = (Float)var17.getValue();
            double var25 = var18.floatValue();
            TimeUnit var22 = TimeUnit.SECONDS;
            double var20 = var25;
            MioType0557 var19 = var24;
            if (var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var22)) {
               FakeLagModule var23 = this;
               var23.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -200)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      Queue var2 = this.m$$UZLQMnppv4Nl6bZQd3BFnszRbQjneUmejlvWlQT0lxYBtwquUB5OSvMLqEkf3ZqEw2ZSsnCQCC6bA0rqlV1TgiSUIynHw4gKw;
      if (var2.isEmpty()) {
         this.m$$E4a5dxoKnHlx5EDJr3zOyfnKlyaKAMbRqTfWdpnAFekKVUS34WfdUk6aKLowcQ2YSVdAtyABBJnwDtlaC6gysjPilNMaNSWbV = new MioType1699(
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
         );
         MioContract1495 var10000 = (MioContract1495)this.m$$E4a5dxoKnHlx5EDJr3zOyfnKlyaKAMbRqTfWdpnAFekKVUS34WfdUk6aKLowcQ2YSVdAtyABBJnwDtlaC6gysjPilNMaNSWbV;
         boolean var4 = true;
         MioContract1495 var3 = var10000;
         var3.mio$setForcedLayers(var4);
         MioType1699 var17 = this.m$$E4a5dxoKnHlx5EDJr3zOyfnKlyaKAMbRqTfWdpnAFekKVUS34WfdUk6aKLowcQ2YSVdAtyABBJnwDtlaC6gysjPilNMaNSWbV;
         int var6 = -25439726;
         MioType1463 var5 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
         Vec3d var8 = var5.m$$oiIGf5jCats15wuBpM4QWSCL35zj5iY5ZqyTmlD91sobrwHB2V5T7BlOVGADj7r5g9SMT2BUnA5lIJnLnwSpwaY8BRwET1pJl(var6);
         MioType1699 var7 = var17;
         ((Entity)var7).setPosition(var8);
      }

      MioType1552.MioType1555 var9 = var1;
      Packet var11 = var9.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD();
      FakeLagModule var10 = this;
      if (var10.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var11)) {
         MioType1552.MioType1555 var12 = var1;
         if (!var12.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
            Queue var18 = this.m$$UZLQMnppv4Nl6bZQd3BFnszRbQjneUmejlvWlQT0lxYBtwquUB5OSvMLqEkf3ZqEw2ZSsnCQCC6bA0rqlV1TgiSUIynHw4gKw;
            MioType1552.MioType1555 var13 = var1;
            Packet var15 = var13.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD();
            Queue var14 = var18;
            var14.add(var15);
            MioType1552.MioType1555 var16 = var1;
            var16.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket) {
         MioType0042 var5 = this.m$$9ko800EchZL56x2J5TNUpRy586Qv2MlBXqtfaCOBAs3vJYhDWMCaTRQ1bYRWuzQugEfJxbr9kErEr7HCKq2c9HOGN11sEYUl1;
         if (var5.getValue() == FakeLagModule.MioEnum1632.PULSE) {
            MioType0557 var6 = this.m$$WdFbZBzw8hhObH3b0d7YzCSCiCzek463QV1KsOSeEr1pUBdON3UQ54cufOLt1twbBxdND8AJ1GbOxZ7BGrYq1yGTxFDITqfM9;
            var6.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
         }

         MioType0042 var7 = this.m$$icn3BlrGijj5uc5kTHGklCt5dGO5Eh8SHquLmYYOPm9ms66pHn3t3fKAHDwbEq17HvJqkHObLjnv6GtCu6SMsR0Y3hkMBWQWu;
         Boolean var8 = (Boolean)var7.getValue();
         if (var8) {
            MioType0042 var9 = this.m$$BczDtdhETl88f1Z5OiNRR5K4OowG39Ftzj7JcM7NUlTFEyPc1rgnIh07waT7hVqgEAElJtFz3C3C5vJOvHdxbUQ1IV4WASeIE;
            Boolean var10 = (Boolean)var9.getValue();
            if (var10) {
               FakeLagModule var11 = this;
               var11.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
            }
         }
      }

      MioType1552.MioType1554 var12 = var1;
      if (var12.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof EntityDamageS2CPacket var2) {
         EntityDamageS2CPacket var13 = var2;
         int var10000 = var13.entityId();
         ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (var10000 == ((Entity)var14).getId()) {
            MioType0042 var15 = this.m$$icn3BlrGijj5uc5kTHGklCt5dGO5Eh8SHquLmYYOPm9ms66pHn3t3fKAHDwbEq17HvJqkHObLjnv6GtCu6SMsR0Y3hkMBWQWu;
            Boolean var16 = (Boolean)var15.getValue();
            if (var16) {
               MioType0042 var17 = this.m$$q2u74jFQMbcyjaLIWInZBC7pfomFTgQF3EjqoIqgLsibjBaFhSvdRh17992uPdOxIvlk43EFKAm88JCnJdFm0FmuKOo3PheCS;
               Boolean var18 = (Boolean)var17.getValue();
               if (var18) {
                  FakeLagModule var19 = this;
                  var19.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
               }
            }
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1042 var1) {
      FakeLagModule var2 = this;
      var2.disable();
   }

   private boolean m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(Packet var1) {
      if (var1 instanceof PlayerMoveC2SPacket) {
         MioType0042 var2 = this.m$$YhyqSuc0MA42qNUygD4ipt02HPvnTxyoAiZ93IUOoSWGaXFyZajxDYyYwpxZPcfLscOtjhy9IvbNmfITXXdG87Hkv2Kpyj6Xw;
         Boolean var3 = (Boolean)var2.getValue();
         if (var3) {
            return true;
         }
      }

      if (var1 instanceof PlayerInteractBlockC2SPacket) {
         MioType0042 var4 = this.m$$4t0WtSklsS8zuHoJmRtUBdiaXlzqB04rCQqHROwZHdusRH4M3ZLv5CRezDob8CiOTCmY7jWgDPyAMo7Hu6Kbgr3U9qr6bsgfR;
         Boolean var5 = (Boolean)var4.getValue();
         if (var5) {
            return true;
         }
      }

      if (var1 instanceof PlayerInteractEntityC2SPacket) {
         MioType0042 var6 = this.m$$lBegZ1LRQrgNQLBgwBDFZf8rpPWqmiEGrb2NDtd0hGQcS2sr5KiO6V2gpoq8pIkGK22M86YQmHv83k8Q4YG8JgF7tMNDRWCwJ;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7) {
            return true;
         }
      }

      if (var1 instanceof PlayerActionC2SPacket) {
         MioType0042 var8 = this.m$$6egskGMviKMBgFN2zEDeddMiV3gsLog3AJIZJiXt3PhZjWFrNGd45YplebSOrjcOmhWzdvqVIeoAeVeiv3DPOsK46QNWqWak3;
         Boolean var9 = (Boolean)var8.getValue();
         if (var9) {
            return true;
         }
      }

      if (var1 instanceof HandSwingC2SPacket) {
         MioType0042 var10 = this.m$$hyy8tEh9a1ubKY3bCsoKjAi8egRrww5CMO7ki3E2veah9u2tzQS3vGVSaC9jgu93n2Q7H7B8GHDXJRNwXi8wZXWECJnpAkIOG;
         Boolean var11 = (Boolean)var10.getValue();
         if (var11) {
            return true;
         }
      }

      if (var1 instanceof UpdateSelectedSlotC2SPacket) {
         MioType0042 var12 = this.m$$BdpsJxM1evGfWpHOdxYc7uldPl1KRIqpAlikO0u6XILsk0CreoHZWTlWUZWWSaGFXSzuqhPN2XLfeRRJfo4VW7hfeV9HR45qf;
         Boolean var13 = (Boolean)var12.getValue();
         if (var13) {
            return true;
         }
      }

      int var16 = -644453428;
      Packet var15 = var1;
      FakeLagModule var14 = this;
      if (var14.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var15, var16)) {
         MioType0042 var17 = this.m$$RLCGUHzadfj9RQgppTA9fVhKwjTyneOKEiynPdzx90Zd7Gpgal9NwExMR3x2dwNC9kFEdDx46UTCJwSr0qsCrSgKm8WQ3gnpt;
         Boolean var18 = (Boolean)var17.getValue();
         if (var18) {
            return true;
         }
      }

      MioType0042 var19 = this.m$$4pq5Ewu4kdf0AQPWDoX4NEVPRORD19ybugcJZAlUoWKdM6vli8ZX8k0xxaqnT3PgFvbxD4BMeKfY2pEFeKvtHC5qjeW16mVGU;
      Boolean var20 = (Boolean)var19.getValue();
      return var20;
   }

   private boolean m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(Packet var1, int var2) {
      return var1 instanceof CommonPongC2SPacket
         || var1 instanceof KeepAliveC2SPacket
         || var1 instanceof ResourcePackStatusC2SPacket
         || var1 instanceof QueryPingC2SPacket;
   }

   private void m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN(int var1) {
      while (true) {
         Queue var3 = this.m$$UZLQMnppv4Nl6bZQd3BFnszRbQjneUmejlvWlQT0lxYBtwquUB5OSvMLqEkf3ZqEw2ZSsnCQCC6bA0rqlV1TgiSUIynHw4gKw;
         if (var3.isEmpty()) {
            int var8 = ((88903483 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var1) & 0xFF);
            FakeLagModule var7 = this;
            this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO = var7.m$$wYSX7h0ODqtiFZPYafucA95zvDvcRagM161nZDbZYgeTscuu5aa9BI1C3i44YzQpddMcFL3xz7JlcXDJvpeDn0qWSiucNJvvC(
               var8
            );
            MioType0042 var9 = this.m$$9ko800EchZL56x2J5TNUpRy586Qv2MlBXqtfaCOBAs3vJYhDWMCaTRQ1bYRWuzQugEfJxbr9kErEr7HCKq2c9HOGN11sEYUl1;
            if (var9.getValue() == FakeLagModule.MioEnum1632.PULSE) {
               int var11 = (985424566 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
               MioType0557 var10 = this.m$$b7Ko1JDajPhFAX2QA6gFhCLCF4bBZ21Mvi48CkMjYTw37Czn0MaxYPmZiEfpADRGeoCt9pVpWYJfJknruEduRM3xHgrdYKubS;
               var10.reset(var11);
            }

            return;
         }

         Queue var4 = this.m$$UZLQMnppv4Nl6bZQd3BFnszRbQjneUmejlvWlQT0lxYBtwquUB5OSvMLqEkf3ZqEw2ZSsnCQCC6bA0rqlV1TgiSUIynHw4gKw;
         Packet var2 = (Packet)var4.poll();
         int var6 = (-884329739 + (~var1 & protectionSeed) ^ var1 >>> 3) - 1547208608;
         Packet var5 = var2;
         MioType1000.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var5, var6);
      }
   }

   private Box m$$wYSX7h0ODqtiFZPYafucA95zvDvcRagM161nZDbZYgeTscuu5aa9BI1C3i44YzQpddMcFL3xz7JlcXDJvpeDn0qWSiucNJvvC(int var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var2 = ((Entity)var3).getBoundingBox();
      Box var4 = var2;
      Vec3d var10001 = var4.getHorizontalCenter();
      long var5 = -4616189618054758400L;
      double var8 = -1.0;
      Vec3d var7 = var10001;
      Vec3d var11 = var7.multiply(var8);
      Box var10 = var2;
      var2 = var10.offset(var11);
      MioType1463 var20 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
      int var12 = -1807066345;
      int var10002 = (Integer.reverseBytes(var12) ^ var1 - 37) + 43 << 16;
      int var13 = -1807066345;
      int var14 = (var10002 | (Integer.reverseBytes(var13) ^ var1 - 37) + 43 >>> 16) ^ -686939631;
      int var16 = Integer.reverse(var14) - 37;
      MioType1463 var15 = var20;
      Vec3d var18 = var15.m$$oiIGf5jCats15wuBpM4QWSCL35zj5iY5ZqyTmlD91sobrwHB2V5T7BlOVGADj7r5g9SMT2BUnA5lIJnLnwSpwaY8BRwET1pJl(var16);
      Box var17 = var2;
      return var17.offset(var18);
   }

   protected MioType1699 m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut(int var1) {
      return this.m$$E4a5dxoKnHlx5EDJr3zOyfnKlyaKAMbRqTfWdpnAFekKVUS34WfdUk6aKLowcQ2YSVdAtyABBJnwDtlaC6gysjPilNMaNSWbV;
   }

   protected void m$$g2LUVUXShykNZIMNc1D6jpEQDqVAq7Rtw8mSHA9zwSrAI5DlDzHtLukqc8gYrbE0yDfSW08qYq0sh6FqufurTBFAmWtgcp9lO(int var1) {
      this.m$$E4a5dxoKnHlx5EDJr3zOyfnKlyaKAMbRqTfWdpnAFekKVUS34WfdUk6aKLowcQ2YSVdAtyABBJnwDtlaC6gysjPilNMaNSWbV = null;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00f4\u00f9\u00db\u0011\u00bdA\r\u00e9\u00d1v\u008c)D\u0089&\u008cG\u001b\u00ad~\u0093\u00a5\u0000\u000e\u00da\u00a9\u0011\u009a\u00e8\u00c5y-d8i\u00e0\u00c3\u0099\u0091\u00b4pr\u008a",
         "\u00e0\u001a\u00f9ku\u00c5\f",
         ")\u00a2\u0095\u00d9"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         -6952078992514854621L,
         1484458145006115643L,
         -6246854465501863640L,
         5486092267506670252L,
         1637067643842186745L,
         4369412024550897818L,
         -3498191715663361577L,
         -3116531545481925896L,
         8849869183569520674L,
         -7574694722253110042L,
         1436965106913776236L,
         4463417140686139598L,
         5106147375717395337L,
         6154315186625612923L,
         -7726752601681325979L,
         -594672598715678963L,
         -2904839124381997225L,
         1783966443679684817L,
         -5631790456069667705L,
         5568693722507689176L,
         -8083400497793056289L,
         -5592212900923497831L,
         -5276380750154167512L,
         -121824753672654407L,
         1388052532206797203L,
         5962289171157112949L,
         -3870532940209048175L,
         -7051852027568568294L,
         -5944961519539126698L,
         7025882086593418536L,
         -1340261572056840123L,
         -2963018038331429170L,
         -2212317168586837775L,
         -9091859356604150863L,
         -4661448460242635459L,
         -6500008137090306269L,
         -2976863619627846124L,
         3594413979162819484L,
         2524146701275872922L,
         -5308135898157766654L,
         -6737454232287843356L,
         -1706937188058675236L,
         193277506638668344L,
         8246438609291650950L,
         6035660063513422306L,
         229269033568841841L,
         2797859928207206568L,
         -34185401980712147L,
         4660011113564297906L,
         -7789967374143698342L,
         -1599695534172796111L,
         5233564876242959337L,
         7112569418142708295L,
         1868361481413624354L,
         -1944727744716635844L,
         4788905893610100679L,
         -42377728330149102L,
         -1388240815234133652L,
         -3385923551166165409L,
         -4845400793543614317L,
         -4881555922436303785L,
         -154634854184382103L,
         -699887640944110717L,
         -7581044321750249845L,
         -999288019846683910L,
         -458735204323401723L,
         1130970374156933899L,
         458913670154835773L,
         -3429439196108679417L
      };
      g = var2;
      Integer[] var3 = new Integer[69];
      h = var3;
      long[] var4 = new long[]{
         4410601804036755645L,
         9167013814154457432L,
         2083156465998157456L,
         1921046703784081253L,
         -7775224266662289530L,
         864892500905170026L,
         1767017265607906861L,
         4754259336343810964L,
         1453665804970144536L,
         -7433431712597321968L
      };
      i = var4;
      Long[] var5 = new Long[10];
      j = var5;
      Object[] var6 = new Object[]{
         "66Z,\f\u001a66Mp\u0000\u0015,}Mn\u0000\u0000+\f\u00196W",
         "j%c5\u0011\u0011j%ti\u001d\u001epntw\u001d\u000bw\u001f%(D",
         ".D\u0018&j\b M_.m\u0013mL\u0012orW6f{\u0012k\u0017\u000fxl/62\u0012mf\u000fA\u0016\u0004mO9@*\u0001qX\u007fn\u0017\u0013[X\u0005U\u0001rN~\fe5r\u0017S(Y\u0014\u0010\u0019Y|02\niU%W%\u0005cFya\f1\u0013D/Y\u000fwyN\u0011K\fufT\u001cp\f\u001aYFyk\u0002tTB\u0003R",
         int.class,
         "({-A\u001b[({:\u001d\u0017T20:\u0003\u0017A5Ak[E",
         double.class,
         "H\u0015\u001a}QNC\u001a\u000b26LV\u0011\u000by\r",
         "\u0004(Os\u0010\f\u000f'^<z\u000f\u001b+Uw",
         long.class,
         "AZ8#CTOS\u007f+DO\u0002R2j`caxD\n~vMvr\u0019\u001eLZkc\u0014pH\u0018ns\u0019\u0012jxX\\9aNNOa\u007frMOLa\u0017\u0018xD\rP\b\\zJGQ\u000fY]mH xhyuvb<\u0019\u0003XuO'KrgjC\nhthfW \u007fQf[a\u001b\u001cxh\r$>d",
         void.class,
         "/\u001bgfS&$\u0014v)?%*\u0016tf\u0013",
         boolean.class,
         "B\u0006\u0014\\\t\u0001L\u000fST\u000e\u001a\u0001\u000e\u001e\u0015\u00128U\u000f\u000bI4+X\u0004\u000e_S\faU\nD87Y\u0012\u000e^!^\u001c[J{'\u001fc\u0015~\u0001W9X\"\u007f]\u0011'm)\u0003C\u0017\u000bF;B_+\u0004F\u0012\u0002`4]B\u0010\rT*\u0002bW]f\u000b\u0001E1^V\u0016\n\u001e\bkt0<\u0019Q~\u00019WX,Sg\u0014",
         "Oxk2T8Ox|nX7U3|pX\"RB'-\rb",
         "\u000e\u0004^_o\u0002\u0000\r\u0019Wh\u0019M\fT\u0016u\u00024\u0000\u0007WeUR\t\u0006ePZ\r1$Fs,!Q\u0014Kq![\u0013\u0003Dj\b\n)ABo^/#'PO\u0003RX\u0016\u00017'\n\u0012 sQ\u00010\u0018*Av?\r\u0003=Uk\f:PC\n^ZU/6\u0003^\\:\u0010%~|\u001f\u000b,\u0005Fs9W\u0003BT>",
         "7\u0004E\u0019a?7\u0004REm0-OR[m%*>\u0003\u00025`",
         "\u001e\u0005_qym\u0010\f\u0018y~v]\rU8 U=:\u0005F#c6\nHk#;AR\u0019w\\x\u0019\u0010%RFm@%9[Xr\u0001\u0007\u0002Rck\n-=\u007fyO)\u0010\u001aiJlK\bAo$j7\fCMqW\u000747(Qi<\u0003\u0015lV0)3)YHR:8HZYI<XG{az\u001e\u000f\u0016Ut",
         "~9\u0006*\u0011@u6\u0017epN~=\u0013?",
         "k\"HD\u0017ce+\u000fL\u0010x(*B\r\u000bzo\u000e2\u007f\u0004io\u001e\ta\u0017:a\u0006.y'iP\u0000\u0011X\u0004j\u007f>Sf8?~\u0013\u0012\u0010\u0019VJ\r5\u007f\u0016^i\u0005>N8{L\u000b0H'@4/!s??l\u0014\u0001`\u0019bW)%~7@cu })ir2T\u0010Lh6t\u0000A\rtgp\r^\u0018",
         "\u0011\u000e\u000f}C$\u001a\u0001\u001e2+$\u0014\u000e\r",
         float.class,
         ";X\u001aAUU%P\u0000\u000e\u0018O?Z\u0019R\tE?MBt\u0012M4l\u0002I\u000f",
         "Q.i\u0007Y\bZ!xH%\u0011U!~\u0004\u001b\u0001",
         "4&,s\u007fH*.6<7H0$.{>Sp\u0017(w5T=&.w",
         "M\u001e\u0016pm\u0010C\u0017Qxj\u000b\u000e\u0016\u001c9=\u0005nN\u000eML\u000ek\tIvLLB+\tP\\\na\u001avX14V\u0001piE\u0018\u0012+oe2G\u0015\u0001znF\bd\u0018bgK1N\fbHP\u0014R0Y*g/U\u000f_RK\fA3r$a+\u00123rxU%sIJh3Ii?\fDG&s,alC",
         "\u001fl\u000f9\u001f;\u0011eH1\u0018 \\d\u0005p3\u0017\u0005LD8=b=ddg\u001a\u0013\u001dmp28lDNE?\u000f\u0005\u0000>V C:\u0010zI\u0002?\u0011<oG\u00134\u001b0>T>4\u001b*MF>\u0017\u0007\u0001hu\u00137\u00037~Hl;\u001d#kJ\u0015<c@nI\u0002@\r\u0006Yk8\u00112F\\\u0016\u0019:1&0d\u00197",
         "B>\u0005*q\u001fL7B\"v\u0004\u00016\u000fcY \u001cji\u0001p\u0012}ce\u0002(\u0013A\fR/vCZb_\u000bO\u0013c7I\u0015|\u001c\u001a3`qb>A7O?,$l4I5-Fd4S#v\u001bg\u0016e\u0015v\u0005\u0017nZ REL\u0010\u001c\u0017-@^\b\u001c\r[\u0000\u0017\u001aD\u0006J\u0003w/F\u0004}D\u00187\u0013\u0011@",
         "\u0005Oy\u000e\u00022\u000bF>\u0006\u0005)FGsG\u0004\u0019^de\u0015;4'\u0018\u0007\u0004 \b\u0012G4,\u0018\u000b\fH\rS.e\nl\u0002P:\tPz\u0010\u0002\u00000\u0012C\u001f:/\u0016&[\u0018V/\u0016&P`\u0007\u000fjY\u0018\u00156S9$n8\u0002\u0011\n.c;Z\u001bl\u0012_=\u00079\u0012$P\u00155\u001f5%Mb9/\tQY\u0004\u0016=",
         "4R?.\u0004\u0017*Z%a{\u0017;F,",
         "SLZ<x6]E\u001d4\u007f-\u0010DPuA\u001d\tk%\u0007^+qAE<d0xQ\u001e`w\bVdE%d V\u0019\u0016\u001fB!o\u001e\r\"i\rGe'=]kdAG\u0000]*J`?\u001b| xH1\u001fI+NPG\tp\u001dyJ$\u0017[\u001fFKA\t{\u000eg\u0018!0z=]~&\u0002S\u0017M\u001e\u0012\u001c\u007f",
         "\u0005&{]\u001e\u0013\u000b/<U\u0019\bF.q\u0014F1>1fU=&\u000f\u001b!}!\u0016\t{\u0001r'J\u000b+\u0017i\u0005\u0004+t\u0014\t2\u0006-'\u0003C\u001a\u0010\u001d\u0016\u0000u\u0011\u001aZw\u0010\u0000\u0019\r\u0004r6C\u001bK\u0019w\u0001|B>\u001a\u000ebX\u0005+!r1I0\b$\u0006\u0005B\u000e;?\u000f'b\u001a\u0018^'8u\u0018\u0014,{-\u0007\u001e",
         "U\\lZ\u0012s[U+R\u0015h\u0016Tf\u0013\u0003]qI\tFI_\u007f\\r[\u000ftYVs[NM|^\u000fn\t\u007fM\b2\u0001\u0014Nw^\u0007{\u0015V^\n\r\u0000:SJI\u0000a6N\f\nte\u0012DRm\u0011@4*OR \u0007CF{|\u0007u\u0001[Hj\u0000\u000e?ioM8qHj}\u0000\u0015P\u001dtjw;E\b",
         "x|7\bQ\rvup\u0000V\u0016;t=AJVs(N(b\u0010XZ\\\u0011]\u0006DqH\u0012~: wh?q-zis\u000bz\u001ayvn6]1&lu,b\u0004-Wp\u0001\\\t`Jm\u0003T*$~H&J+gAV\u001c\b/&Qz\t\u007f\n&A^0@*dZH\u000bo2`}~?A\u0006BCJ\u0017T",
         "@$xo}\u001fK+i \u001e\u0012^-",
         "])rD6\"V&c\u000bK:E!jB",
         "~f\u001fD3\t\u000bF\u0014K\"FjH\u001f@&\u001c\u001e",
         "\"Vtk\rI,_3c\nRa^~\">~\u0007`\u000fu\u0016\u0013\u0003\u007f(0>J\u001ea411b\u0015r,5\u0012N\u0015J\u001buTa\u0005\u0007\u001e\u007f#E)D\u001d\u007f\u0000v:\u007fb\\5|\u0015}b@Wpwz\n5Wd5Ecm'~\bg\u000beV|=}\u0002o\u0007V6i\u001db\u0000Q\u0002C;w\u000eV\u0001u6k=",
         "\u007f.Wx8#3~\u000b}U+%2mw17.N\ttk1s/\n~7.C",
         "!\u001c_3p`}]\u0014_vl0AI3D8|\u001e\u001fn\u0013:%\u0011R\"v>*\u0018\u0012_-s#\u001cS`hx*Z.",
         "A?\u0006%\"\u000eFl\u001ceX\u0003J\u007f0>$\u0019pd4;?\u000bP\u0003@5f\u0019\u001cbC?:\u0006,n\u00043iRP=\u001c-3b",
         "am%+l36!4~\u0015l|}y $G-m*\rrv\u0014\u0013%\u0004VV\f<\u0007 /F\u0012m8$x7-a\"\"TC\u000b\u0013\u0006(sD\u000b\u000087Sx/ )\n\u007fHm4'\thi1\u001f\u000e\u0019~r\"\u000b.>RYa\u000f$\u0007LFa4\nvHM?-(\u001f_Q2o\u0001)j@\b\u0018<G+{?l8xnp6*E",
         "L^@0r#L\u001b\u001f6\n\u007f\u0004\t5\u0004zJqgN/EXBYE/RwKd\"\u0012P\u007fC[F\u0015OCAy\u001e6M`\u0015hC\u0011M^fx\u0019.ItH\u001bC\t[_BFA%2xKl\u001227^b\\8\u0011pqX\u007f\u0016\u0012jhk\u001f@3zwDH\u001f\u001dn!X\u0018\u001c;aqA\u0014\u0006T:b\u0012\u001f\u001aeth\u0018\u001b\u007f",
         "\u0016TTdF~DP\u0003>+|V\u0001];oD$pbZKh\u0019k`@n_\u0011\u0014~?Ia7t~xuP\u0003\u0012h}T)\u001fvrH\u001ak\u0005vHHj$6I~ske>PQx@)\u0015|Hkf!\u000ba\\Zt!JTcx\u0013b\u001a\u0013|xVw\u0007WnKeP\u001frNn@aKIu\u0001\u0011sDV\u0002`\u0012y\u0018I2?YvGP\rzR\u007f\u0001-",
         "-J5\u0005\u001fo'X1QzT\b_\u0007:\u001bm#Dk1G?2g\t/E_\u0015@2\u0010\u001f>qg1\u0019\u000b>\u0015gl\u000b3]=y\u0006V\u0005_\u0005j?\u0000\u0007b\u000e\u0019<W4k\u0002@\u0019\u00116|\u0015H\u000b7\"}\u0013wg!>c\f\u00184\u0011\bhpd16*@\"\u001e\u00070:m\u0006`&R:v,k\u0016kD6qG0\u000e\u0005\u007f.IVQ\u001087\u00177R\u001ad('",
         "\u001eoH;!u\tk\u0017.Nv[ k?\u0010(\u001elJzw.\u0018kB%\u0001R\rog7\u001cw+ND\u000b\u0010p/fD\u0019\u007fk\u0005}G\u0017\u0014*Ord8~)\u001eHL\u0005\u0017xO1\u001c(\tW.OO\u00032J\u001eVl9\u007fK<4G\u00004T\u0014oZ-(^/fm}6]\u0005i|#/*\u0005]jG$,\u000ehV,uz\u00126&",
         "\u0006BIi-\u001eX_\u0015(P\u000fUT\u0019dPOR\u0011\u000f(1LXM\u0010\u0018n\u0007W\u0012\t'+\f^Tt",
         "8\\\u0012D\u0015ZfAN\u0005hT*\u001dFu\u0013\n[lN{!CMNRWXtgNse\u0012zyoSQ\fV7|ml\u0012ta\u000f\u001e\n)T[VMrSj^lRQW`bLOG'I;\u0001k\u000f\u0017xzJUu#~:jWJ&Ih[JW&sBrci\n\u007f7Mw\u0005\u000bCWk\u001f5V\u0001;QIP\u0017Hd_/\u000f\u0002\u000f}\u0001N\f\bSb1\u001fMR\u000bc\u0000QGX\u000f\u0006",
         "[ydz7\u001fA68/\u000fN\\u\u0002}k\\\\\t7ou\u001b_4 %}P1",
         "\u0013z l \tY&6V&\u001f\u0015'.:\u0014LU\u007frmCI\u0000w5+&M\u000f~uV",
         "\u0012Pa4\u0004%M\u0011x5};K\r{`:+\"Y~7G \u0013\u0017t=CE\u0012Pa4\u0004%M\u0011x5}",
         "d\u0016\b\r\\\u0016:\u000bTL!\u0018vWSCL?\u0003\tiM}\u001f;\u0005\u0004CnM\u001a6L\u0004\u001e-11{\u0013~\u0016\u001a?U\u001f\u007f'1\u0003\b0_\u001f`?e\u001bGGf\u0010y\u0002|:c\u0002e\u001d\u0010\f<\u0015_\u0012|-0Ao1[G\u00044TG\u001bD\u0002\u001bZL\u0011&\u000b\u000b\u00042N8\u0019AL&\u001c1\u0006\u0017t|\u001f\u000f5FHCZ\u0004<\u00005",
         "\u0004!&k\u0005$V%q1h&Dt\u000f41~\u000f 8~4\u001c'#:o:#\u0005>~1\u0017\u0005\u0007)\u00187\fzR8\u00030\u0017z8\u001d?4%2%c8D\u0019z4=|i\u000e9-g\u0001J+(1e\u000f4\b!:b}n(\u0007,8$O5\u001cS*\u001eV($X9\u007f2T\u0012Y?\u007f4/\u0005\u0004=\u000b\u000e\u0002|\u0011<0eS*\rb@4\u0002}\u0013h!7\b!\fXpvRy\ri>|X}h",
         "F]6QlmA\u000e,\u0011\u0016oO\u0006#WHhO\u001c'+{\u007fGPzW(gY\nJ",
         "Ky\u0006m*b\u000e|\u0019|Ni]m\u0006c\u000fC\u001f|\u0003I'p\nx\\}3F\t\u0004][\u0011W:\u0005Z?<nL 0?\u001cu\u0000\u001d\u0004f\u0002=H:\u0006h4s1\u000b[\\sPN\u000b\u0005E\u0010C8\r\u0003=41\u001ep:G\u00126;\u001c\u0007Ksh0\u0003\u0007F(s*9\u001ek\u001f<;\u001b\u001eO\u00125\t\u0003\u0005\u0002tfO:Qcwl\u0013%a9'<\r<\u0004=(5MA",
         "\u0019\u0003p\u000fq\\\u0018Q8QO[\u0016\u0006\u0000\u00034H@\u0004=\u0014~@\u000bj0\u0010u\b\u001f[~\u001a\u007f\fz",
         "-2\u000b'\"M;'\u0000bKG#;\u001aNr\u0016zab#!\u0012?n\u0003 +N ^",
         "ZX\u001aq\b\u0006QOTld\u000fRY\u0005p\b=\u0004\u001eX(Xj\u0004LUk\u0019\u000f\u0000C\\+dTMJXj[\u0011FC\u001e\u0017",
         "\u0019,\u0007\u00107[K(PJZYYy\u001e$\u0001lJ5Y2\u0016E\t4/'\u0002m\u001c;\u001c\u001e\u0013\rH'\u001f9$W/<\u000e0c\u0002L3390n$:\f)!W\b(\\\u001c3\r?\u0014X>a]Ii0\u0007\u0003D\u00199$\u001e\u0014xN%\u0013J\u0018X\u001e\u0005-7$D\u0018\u0019\u0007M#c.4\u001c\u001e\u001c~\u000b+*u`VK.Q\u0014c\\\u00171a\u000fgUO6\u001aE;Cu",
         "@5\u0003=WAD:\n}*A\u0016 S&FsBd\tx*\u001f\u0007bQqTJ\u0015<XA\u0011MK N$\u0015BB`3",
         "1h\u0011D\u007f\u000em)Z(y\u0002 5\u0007DKRboP(&\u0005b.PI%\u000f>1`",
         "=\u0011zj0==T%lHauF\u00004t~\u0007\u0016\fWwVb!<`0b\u00031}V\u0017G\u0007'\u007fP\u000fX\u0014S\u001fK-z4\u0017\tV/N%8\ng8E\tPx^sB\u0013\u0001.`\"Xf6'@r^g\u0013\u0003?\u000eJ\u0003\u00179P\u0012^$\u0004\tO5>?Z\u0000~)9'\u001b\u000128Z\u000b\u0014\u0002\u000evv6W813}?\u0011E",
         "w\u0013pO\"&z\u00076T\u001a\"p\u001a#_w;_\u001auOw+U\u0014~I`<\u0011Mw\u001e \" \u0003}\u0014$G/\u000f`\u0019gxj\u0004i_\u001a",
         "`Xz\u0011M\">E&P0,r\u0019\u001b a\"\f\b!<V(>V.\u0000Q4\u0010d\u001e\u0005|3\u0002[{\rMs\u0012~\u001e\u001c|/&\\?\u001fy\u00021p>[Q5#g\u007f\u001d\t65gv?U\f\u0015d\u0005Xk5aH&?Z$\u0019n69`\u0010\u0004P\u0001\u000bS\u001b%p 9L\u00120K<_\u000f\u000f\u0014T\u0002`\u000b5`Ww\u001e^'>^G\u000e[rg\u0004?_L\" 5w\u0018\ns;\u00049\u0012\u0000w^",
         "\u0014\u0017\bw8\u000e\u001e\u0005\f#]\u0001\u000e\u001f6d\u0002!\bF3S\u0001>6\u0013\fT3;$\u0007\u0005`\u0001+)&\nE/>\u001c=1A\u001e?L5\u000e(1\u00048\u0010\u0012G?\u0007J\u001dPX\u00028M=TS\u0000\u0004\u0011B\u0000_37.\u0016WA`\u001c?\u0004\u0015kd[;\u0011/T9(\u000f\u00074k1\r4!%T'\u001d\u000e\u001e\u0019\u00196\u001c\u000f@\u0005$!V\u0007\u000bk'/\bH\u0007Tb$\u0001\u000ez",
         "=O.\u0016 qcRrW]\u007f/\u000eh\u0000\u0002s|OxWdz}}MX;B_^n.\u0017\"oSl#m`x\\w\n<Z:Zr\\\u0019P\\HR\u0001d+m\u0019*%<a[kL\u0003\u0006kQYk=;pFMv\u000e\f#8\u0012CXc\\M\u001bC^\fc^fa\u001d=_~^n;ap9L#ggp=Y#\u0006dzaF\u0013Ym'cDv\u0018$xm\"",
         "*\u0018r\u001cY9!\u0000)[<g*\u001asK@u \f\u0016ZU01\u000b/@\u0000q0`qZX7(PzB\u0003pM",
         "9\u000ePb/N{ZN%\u001f\u0011cSFW~\t\u007fiNQx\bnQD\u001d!E9UOx`\ff[)&cKf\u0005Wsq\u0015o5",
         "JW5n\u001a\u0018S\n*dyHI@.j\u001dI(\u00055oDY\u0017@>f\u0002$",
         "a`\u00155.,{/I`\u0016w'<W!JJr)@\u0014s\u007faJ_j&xyUf\u0003kIRp@4VO5_i\u0011TsRUw\u0004VN6ag\u0002zCfbN&W|q[j4frVNW\u0012[SjAl?PVyWi\nKTm\u007fw\u0016*Ca}B>rvDo`\u0014q|[,o[,x5k\u001d:/rit-kn(1u\u001c%d\"5\u0010",
         "\u00181[T[e\u0002~\u0007\u0001c>^m\u0019K\u0004'>\u0019&H!\u0003\b\u001c%dYf+\u001b\u001cS=*+-\u001c{<4\u0018-?x\u001dg\u001e\u000b\u0002s)\u000b\t!Xk\u001b0\u001d\u000f\f^\u001f%0!\u0006C^!4=^\u0001\u001ea\u000e\u0019Ye\u001b\u0016\n:Yu' \u0018=\u0006W\r\u00116(>\u0000&\nO~\u000eA\u000e5\u0003\f1:\f4O%\u0002H\u0004e\u000b+c\u0004\u00114O<\\A\u001a=\tA",
         "\u0011e.]\u000b=Cay\u0007f?Q0\nh#\u0015'P\u0014}\u000f\u001b\u0011CtG\u0018\u0006\u0000N\u001aCZ\u0003\u0010Cxa:5?c\u000bE\f\"\u0002%\u0018F\r!\u0002Mrs\u0006`3R6q\b*2U3V/%C\"\u0002r7\u001b\u0001fs\b\u001a\u0018,}!y%\u0007 P\u0002\u007f*\u000b4z\u0015Z$6\u0002Avs*`Gd\u000e8\\0CgxY_:\u001fxH\u0006\u00145@awC\u001f<\u0006\u001c",
         "=\u0000\u000f\b\u001a\u0011aADd\u001c\u001d,]\u0019\b.M`\u0007Od\u0003M9\u0007\u001d\u001fI\u0011/=",
         "%%\u0011b\u000e><x\u000ehmc<\u0015\u0004c\u0002f*%c<\u00158},Rr\u001f2yI",
         "fWC<xZw\u0017\u0003e\u001dZ*\u0006\t0bZwxv\u0006rGD[hbAdAI\u0003m\\\u0000<d|\rqe?dT\u0002_PTSxbo`@W|#Pc~f_<PqeH\u0003'$@z@\r$c`{e\n2A}B[b\u0019brw\u0010M\u0000gO`xX=%oWJm-\\\u0002Ke\u000f\\vD|\u0010\\aa\u000et[2boP;W\r'dY}*",
         "i$px}\u000fhv8&C\nn ieC_x\"=b|\u001as+{\u001f",
         "c!1\u0012b_/qm\u0017\u000fL2?8\u000et[_{?Jt\u0006>x5\u0016k6e+k\u000f?Wf!7\u0010\u000f",
         "PDaR\u001fXW\u0000{\u001a\u007fD\u0005Pm\u001e&a\u00158&C\u0019LXMdN&Nu\u0006\u007f|8PE>[`\u0000bb$_b\u0010|XLEb9ae\u0004\u007f\u001a.e\u0011&\"z\u000e{H\u0000Pq\u0016\u001bx\u0005XxNcuG-GG@L\u0000!]\u0005D\u0013FQG8Ku\r,E6}tE\u007fX\u0012\u001de3f#\u0015\u001eP\u0018mHDHLF\u001d\u0019\u0015\u001fRL|\u001a\u001fCM|#Q\u0010\u001cTCfZ\u0019Z)",
         "][r<RMZ\bh|(_Y\u0003s+oO0\np*\u0019\u0011LYh4C!][r<RMZ\bh|(",
         "_nv\u0000-5\u0013>*\u0005@&\u000ep\u007f\u001c;1)\u007fn\u000b;\\Yd,\u001dp=Znp\u0002@f\t0iV!e\u0003lvf",
         "\u0011\u0017\u001b\u001a\u0011\t\u0010ESD/\u001f\u0015\u001a\u000f}D\u001c\bD\u0005@SV\u0000\u000fk",
         "=bTx\b:'-\b-0a{>\u0002S||i,\bfA]\u000b~+HVt\u0019B\u0016uI@lc<tq]\u000e{/qT;\u0012q \u007f\fIhNQ/_X\u000fOV]lM\u0011w!oQ94NWX{uiV#{qB5bS.RI\u0012i\u0016}nX\u001e\\P/wvo*\u0011)yB\u001bu0\u0016[\u007f-(\u0002+L5%cl(BkjoSmIb,\u0012",
         ">-$;$O(c<sGQ1,_'9Xil#t!F3\\24+\u0005h a,5_X1!&v\u0004$b98,4",
         "I]\n\b\rDS\u0012V]5\u001f\u000f\u0001y<P\u0000O\u001cC8\u007f\u0011rFc)J\u0015goL\u0017W\u0014H|X\u0018\\\b\u0018Mq*r0i\\W!J3MFC\fS\u0006QK\n\u0007~\u0014}M\b)^\u0014{|X9\u0004CfR\u000e\\G\u0019hn\u0003\bs@iDV\u0017N$A\\c:y\u0001|ov^r\u0002\u001evqf\u000f\u0010\u001dV\u0002\u0007\f\u001aAI2VM@\u0019H\u0003\u0018GJ\u001d-",
         "RZQ@\r[\r\u001bHAtQ\u0005\u0004R\u0014\u001d]<\nR\u0004\u0019;R\u001b\fC\u0011\n\u001c\u0011\u0006Gt",
         "\rd`\u0019o>\u0017+<LWeK8(J\u000e@[Pc\u00171m\u0016%!\u001a\u000eo;n:(\u0010q\u000bV\u001e4(C,L\u001a68]\u0016$\u00006\u0011@+l:N\u0006D_Ng.&Z\u0006h\u0015%>:6m\u001d,fB;/h\u0013oa\u0002hd\t-e].\u0014\u0013\u0010j;ei\u0011\u001e\\:-:\f:<+[#w78\u0018}hMg{[kXM=>\u001c$9N7b\u0003\u0014f\u00058=\u001a+#\u000e1{g",
         "f\u0007\u00157^gz\f\u0017, 9(M3\u001bP0>/\u0003?\u001c,y\u001e(\u0003j.\u007f./#x\u001ff$(\r\u0010\roYA\u0006N8BQA&k#G\u001b\u0011\u0014L\u0004C9,\fC\u0018?\u0005L;zc~(\u0013\u0001[\u001a~X/\u0002P5d$\r~\u0010\u0017C 4~i\rV\\O\u0016[\u001f`\\\u0018-j2[Y5F\u0010$>[\u0014w^.4_q",
         "\u007f!\u0004dFI~sL:xFg\u0005\u0011{\u0004V\u001cx\f9BB-6\u00063F'",
         "5iF4\u000b-\u007f5P\u000e\r;34Hb?g~k/5\u0001f3)J1\u000eosTU3\u0001l,/\u001fo\u0017V",
         "~X\u0014\u0001nR,\\C[\u0003P>\r\u001d>Mi~M;_lj[A;U3wWx/8A|uD\u0012\u001cgD}hB-|m*Q,;dvu{N\u0015:Oh\u001f8\u000eYJQJ\t\u0019e\u000fv~\f\u001a:W@pJ\u0005:DXY9/A\u000erZ=\u001fC~OY?8\\v\"\u001a*_hH(l;di\nkE\u0002\u000f8\\w\u001brT{\u000f(DC\u001aq\u0005,!",
         "\u0001l\u000b\t`\u0016]-@ef\u001a\u00101\u001d\tTLWlEY\u0003L\u0005a\u0006\u0018fH\nhFe=\u0005\u0003l\u0007Zx\u000e\n*z",
         "m\u007fe\u001agR5%u\u0015^\u000b%iE1\u000f\u0005[x\u007f-8\u000fi&p\u0011?\u0013G\u0014@\u0014\u0012\u0014U+%\u001c#TE\u000e@\r\u0012\bq,a\u000e\u0017%f\u0000`J?\u0012t\u0017!\fg\u0011b\u0017(.;+B\u0014[I\u0005\u001268x.4\u0003N\u001eh(\u000e7S _\u001a=<r\u0000~(\"5g;bNa(C$\\q$S`\u007fz\nn\u000fvE\"\u0018n\u0012t &\u0017gR\t"
      };
      m = var6;
      String[] var7 = new String[92];
      var7[3] = "java/lang/Integer";
      var7[5] = "java/lang/Double";
      var7[8] = "java/lang/Long";
      var7[10] = "java/lang/Void";
      var7[12] = "java/lang/Boolean";
      var7[21] = "java/lang/Float";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "FakeLag";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Cancels movement packets until toggled off.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "%.1f";
   }

   public enum MioEnum1632 implements MioContract1193 {
      BLINK("Blink"),
      PULSE("Pulse");

      private final String m$$V8tul5ORLNYzIGgG6ufUO3Rdc22T998rDRShPeWTg2PJtpfwVb4BAuNhguX2vpPMPiCvtHy0Lnvu13rR0stcztd38tP0CYVH1;

      MioEnum1632(String var3) {
         this.m$$V8tul5ORLNYzIGgG6ufUO3Rdc22T998rDRShPeWTg2PJtpfwVb4BAuNhguX2vpPMPiCvtHy0Lnvu13rR0stcztd38tP0CYVH1 = var3;
      }

      @Override
      public String getName() {
         return this.m$$V8tul5ORLNYzIGgG6ufUO3Rdc22T998rDRShPeWTg2PJtpfwVb4BAuNhguX2vpPMPiCvtHy0Lnvu13rR0stcztd38tP0CYVH1;
      }

      // $VF: synthetic method
      private static FakeLagModule.MioEnum1632[] m$$VDAI556y846i4AmfBHXw11F5h1qsAzmzSPOUFgMycbbFjpbbqMZkUBUB6NW2ZzFIKrtpREc8yp4UDHUzlGfrzIF9x6P1pMjML() {
         return new FakeLagModule.MioEnum1632[]{BLINK, PULSE};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private FakeLagModule m$$bkPZkRA1AEGBH345xFGcpykftfqFW6pekBhWfAgT3S6P5yQNtu7ps8fj5qrquHQvapMqV9eNDfCsd06YKm32BHFDR3DSanRJg;

      public VisibilityRule01(FakeLagModule var1) {
         this.m$$bkPZkRA1AEGBH345xFGcpykftfqFW6pekBhWfAgT3S6P5yQNtu7ps8fj5qrquHQvapMqV9eNDfCsd06YKm32BHFDR3DSanRJg = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$bkPZkRA1AEGBH345xFGcpykftfqFW6pekBhWfAgT3S6P5yQNtu7ps8fj5qrquHQvapMqV9eNDfCsd06YKm32BHFDR3DSanRJg.m$$9ko800EchZL56x2J5TNUpRy586Qv2MlBXqtfaCOBAs3vJYhDWMCaTRQ1bYRWuzQugEfJxbr9kErEr7HCKq2c9HOGN11sEYUl1;
         return var2.getValue() == FakeLagModule.MioEnum1632.PULSE;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private FakeLagModule m$$eP5UCXprcXigNZjsZXxUEAbQZ35IEF5q69muYxe9nfbadawC6T7fHqZmWliaLsI5zs9PbBfHOaFPDFNatuscot2qMilUxIppG;

      public VisibilityRule02(FakeLagModule var1) {
         this.m$$eP5UCXprcXigNZjsZXxUEAbQZ35IEF5q69muYxe9nfbadawC6T7fHqZmWliaLsI5zs9PbBfHOaFPDFNatuscot2qMilUxIppG = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$eP5UCXprcXigNZjsZXxUEAbQZ35IEF5q69muYxe9nfbadawC6T7fHqZmWliaLsI5zs9PbBfHOaFPDFNatuscot2qMilUxIppG.m$$6coC2Bv3c6fyXWo3uX2Vn54bIlIaezawm0zEFpxqnML4QVcDT6X99ZsxUv4m3yqTCFt6srOw8bUlxE2gXEWvwYqJrVAq4B3js;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private FakeLagModule m$$qgwIZ1pVYh3ZDqyTt8oJfq6rfDVcqmhBX7ijnaQXagO5Xt1BJ4TEtHXiLJ2HZoywKtOh1KlscvLxbXZrhjMXtnT0p2ULThutD;

      public VisibilityRule03(FakeLagModule var1) {
         this.m$$qgwIZ1pVYh3ZDqyTt8oJfq6rfDVcqmhBX7ijnaQXagO5Xt1BJ4TEtHXiLJ2HZoywKtOh1KlscvLxbXZrhjMXtnT0p2ULThutD = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$qgwIZ1pVYh3ZDqyTt8oJfq6rfDVcqmhBX7ijnaQXagO5Xt1BJ4TEtHXiLJ2HZoywKtOh1KlscvLxbXZrhjMXtnT0p2ULThutD.m$$6coC2Bv3c6fyXWo3uX2Vn54bIlIaezawm0zEFpxqnML4QVcDT6X99ZsxUv4m3yqTCFt6srOw8bUlxE2gXEWvwYqJrVAq4B3js;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private FakeLagModule m$$NXrl3aRUSxv5qppKF7RVAsNLpGv6ax6HQsqWVxtnGKM5I0DYVZG2a5p6N6uUm0TVz8zHVjaTr9OYn2QpD4ou8aGoX0i0bARJj;

      public VisibilityRule04(FakeLagModule var1) {
         this.m$$NXrl3aRUSxv5qppKF7RVAsNLpGv6ax6HQsqWVxtnGKM5I0DYVZG2a5p6N6uUm0TVz8zHVjaTr9OYn2QpD4ou8aGoX0i0bARJj = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$NXrl3aRUSxv5qppKF7RVAsNLpGv6ax6HQsqWVxtnGKM5I0DYVZG2a5p6N6uUm0TVz8zHVjaTr9OYn2QpD4ou8aGoX0i0bARJj.m$$6coC2Bv3c6fyXWo3uX2Vn54bIlIaezawm0zEFpxqnML4QVcDT6X99ZsxUv4m3yqTCFt6srOw8bUlxE2gXEWvwYqJrVAq4B3js;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
