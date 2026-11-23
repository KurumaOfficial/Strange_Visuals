package me.mioclient;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.mixin.MioContract1926;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class MultiTaskModule extends Module {
   private final Map m$$s6wn6Me5HzdoRYfvzzq01Ph506yRDDqqvAIwd5BhdTVMLWPaUIjPmLYKDdBr4hx6s5atmDfJSWRKunCyQdeFlTt0hru4EOvR7 = new HashMap();
   private MioType0042 m$$vOn32kpiqiuvNrRyBEoHrogiw966E9G6tW59A0qkWsr4gDCenwsOc6XRrL0EQgTD1j04pCqdHYZZXDv3jowK6PLukwhXmYQCE;
   private MioType0042 m$$9p5BaU51bhxOGqNgFxwbARh9XrTemuuMxl5jHkvGUimO17gOu7DdBhnyWMKvtJHOrz76TKP20UCdgo9QNe832lhVrwkAdPCXu;
   private MioType0042 m$$dfpi1dKl9kWqyP2fYY3NlxvWQGXsforSYKvpJEya1BXFdrRyAOs6dl3pdHmhlYeGAv0dzw7kjTDEGRHRkeOxjrfEo1PqaDUKl;
   private MioType0042 m$$aR4qgAsNirrKHrD2hEuW0TKFhghQUIoubVDWuEerxDNPuGNAymnZGJZ6Hpxd7cdwL05BG2p49fksxKzFO5YMDtrZSCU4MgxRF;
   private final MioType1483 m$$mj2LZJXa5oNB9DZZoqMBtuNpoXqjuZStQxghEDnrlIzcUj2Q2fWSAg4Q3zTrLuY4wl9A14Nv5p7qIkVtkoAdtdjOk1nCmvy1F;
   private final MioType1367 m$$tEl5CVMXlSoZbO5YfSKmZaZyut4cQlXhiMNDSxb7HnQytStlZfnDOjGCvwZXQtH78MJnrjYvU5JEWDaoCvWN6NUYAWZPEXreF;
   private final MioType0557 m$$WUydnzkz3obf8x0hvTAfGxWP82ZvgEcKjLdvmhNo8O5uTDwRUCpsFfBMtVR0D9WV4BNsWTiScAJChBpcDvjISsjI1yZqlksj0;
   private boolean m$$ZVizdOYKSpzSacZXggsHGqf03itHOW8NZiD85EJRbiFcUJxEWULWRuMmZ5NOBtL97qvRUmFWMyW2E3sbB3TXuaFVcwU5dRtlx;
   private boolean m$$nHT6a1VIdub7IM3BBRVOyGmg6FRmiXTFRlo7DDSqSk0thTfUi16IKgxqzz8bGQ3Z2IfQrW8QtWeeK91NhbR9geMzrcKI5XTxA;
   private boolean m$$1kMBuZGsPNtP7LpKZ3HuXkbQMUcb5tfxLwgADj4HJI0jAt3qO2cW9RZTlryOuxk5w7A8ONKrgnAhP1s5mHNxqV0KaC2wGMgwM;

   public MultiTaskModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.EXPLOIT);
      MultiTaskModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$mj2LZJXa5oNB9DZZoqMBtuNpoXqjuZStQxghEDnrlIzcUj2Q2fWSAg4Q3zTrLuY4wl9A14Nv5p7qIkVtkoAdtdjOk1nCmvy1F = new MioType1483(
         this::m$$bYzPsSB3JLlfu9LaZNnOd4ZxhLcf6Cs6POdZeRaVA3rnZwf2GqQaPXH6UpKJaUBNwQEtdyvuWJHTEkNJ4Hdn0uHLCSrXjueLt
      );
      this.m$$tEl5CVMXlSoZbO5YfSKmZaZyut4cQlXhiMNDSxb7HnQytStlZfnDOjGCvwZXQtH78MJnrjYvU5JEWDaoCvWN6NUYAWZPEXreF = new MioType1367(
         0, this.m$$mj2LZJXa5oNB9DZZoqMBtuNpoXqjuZStQxghEDnrlIzcUj2Q2fWSAg4Q3zTrLuY4wl9A14Nv5p7qIkVtkoAdtdjOk1nCmvy1F
      );
      this.m$$WUydnzkz3obf8x0hvTAfGxWP82ZvgEcKjLdvmhNo8O5uTDwRUCpsFfBMtVR0D9WV4BNsWTiScAJChBpcDvjISsjI1yZqlksj0 = new MioType0557();
      MioType1483 var3 = this.m$$mj2LZJXa5oNB9DZZoqMBtuNpoXqjuZStQxghEDnrlIzcUj2Q2fWSAg4Q3zTrLuY4wl9A14Nv5p7qIkVtkoAdtdjOk1nCmvy1F;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
      int var5 = 2139563844;
      MultiTaskModule var4 = this;
      var4.m$$JjYOy5QJHuLYmT5QgpUru0jpFOMKUrdiE5Tq5iqtn913uakU0QlTzVq666ydecaM1ZIZmk441upwwzjs4BumbHpV3Pb6ILf2L(var5);
      int var7 = -1091555087;
      MultiTaskModule var6 = this;
      var6.m$$sYGBNUwgny5p1OHwl6mHxN0fMxb3hmmWTO0The7xjQQNVFqnRBi7QlJEctes9jFLAK9VlFhxp6DqvyxyZQqqxNbHMYGMFOCqz(var7);
   }

   @Override
   public void onEnable() {
      int var2 = -2092658030;
      MioType1367 var1 = this.m$$tEl5CVMXlSoZbO5YfSKmZaZyut4cQlXhiMNDSxb7HnQytStlZfnDOjGCvwZXQtH78MJnrjYvU5JEWDaoCvWN6NUYAWZPEXreF;
      var1.m$$RI9rRdTmwfyIOe6mkOQn1ytLCFutOioviFkA5OZYaeFoojcV1gI9rmmnOfIcHs5Y004w05HO8qYUiVDS03dHjuO1Qqb64pekd(var2);
   }

   @Override
   public void onDisable() {
      int var2 = -739803764;
      MioType1367 var1 = this.m$$tEl5CVMXlSoZbO5YfSKmZaZyut4cQlXhiMNDSxb7HnQytStlZfnDOjGCvwZXQtH78MJnrjYvU5JEWDaoCvWN6NUYAWZPEXreF;
      var1.m$$VZ56YGhbA52iVfCVMhxho4zjAfvpjtCsIUks7rTRluJSUHjNYmB38gL32JaQqqkd8Rz4kQ5nzc8wONXI0PuTOWKMjxVqejhsS(var2);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 1000)
   private void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(MioType1257 var1) {
      MultiTaskModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         if (this.m$$ZVizdOYKSpzSacZXggsHGqf03itHOW8NZiD85EJRbiFcUJxEWULWRuMmZ5NOBtL97qvRUmFWMyW2E3sbB3TXuaFVcwU5dRtlx) {
            ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (var3.isUsingItem()) {
               ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ClientPlayerInteractionManager var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
               var4.stopUsingItem((PlayerEntity)var5);
               Hand var8 = Hand.MAIN_HAND;
               ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ClientPlayerInteractionManager var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
               var6.interactItem((PlayerEntity)var7, var8);
            }

            this.m$$ZVizdOYKSpzSacZXggsHGqf03itHOW8NZiD85EJRbiFcUJxEWULWRuMmZ5NOBtL97qvRUmFWMyW2E3sbB3TXuaFVcwU5dRtlx = false;
         }

         ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (var9.isUsingItem()) {
            int var11 = -1036018400;
            MioType0557 var10 = this.m$$WUydnzkz3obf8x0hvTAfGxWP82ZvgEcKjLdvmhNo8O5uTDwRUCpsFfBMtVR0D9WV4BNsWTiScAJChBpcDvjISsjI1yZqlksj0;
            var10.reset(var11);
         }

         KeyBinding var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.useKey;
         if (var12.isPressed()) {
            if (this.m$$1kMBuZGsPNtP7LpKZ3HuXkbQMUcb5tfxLwgADj4HJI0jAt3qO2cW9RZTlryOuxk5w7A8ONKrgnAhP1s5mHNxqV0KaC2wGMgwM) {
               return;
            }

            this.m$$1kMBuZGsPNtP7LpKZ3HuXkbQMUcb5tfxLwgADj4HJI0jAt3qO2cW9RZTlryOuxk5w7A8ONKrgnAhP1s5mHNxqV0KaC2wGMgwM = true;
            ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Predicate<ItemStack> lambdaLocal14 = this::m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt;
            ClientPlayerEntity var13 = var10000;
            if (((LivingEntity)var13).isHolding(lambdaLocal14)) {
               HitResult var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget;
               if (var15.getType() != Type.MISS) {
                  ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ItemStack var18 = ((LivingEntity)var16).getMainHandStack();
                  MultiTaskModule var17 = this;
                  if (!var17.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(var18)) {
                     return;
                  }
               }

               int var20 = -1036018400;
               MioType0557 var19 = this.m$$WUydnzkz3obf8x0hvTAfGxWP82ZvgEcKjLdvmhNo8O5uTDwRUCpsFfBMtVR0D9WV4BNsWTiScAJChBpcDvjISsjI1yZqlksj0;
               var19.reset(var20);
            }
         } else {
            this.m$$1kMBuZGsPNtP7LpKZ3HuXkbQMUcb5tfxLwgADj4HJI0jAt3qO2cW9RZTlryOuxk5w7A8ONKrgnAhP1s5mHNxqV0KaC2wGMgwM = false;
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      int var3 = -168309462;
      MultiTaskModule var2 = this;
      if (var2.m$$P5f2FgGSiyjzDxp561bWADQqsD3HsZFSB6sTzq7jaBqepZdS0HWap5vB16krHV466L69aigs2ikD8o6vo9Gw1yqVuClPmeuYZ(var3)) {
         ((MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh).setItemUseCooldown(0);
      }

      KeyBinding var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.attackKey;
      if (var4.isPressed()) {
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (var5.isUsingItem()) {
            if (!this.m$$nHT6a1VIdub7IM3BBRVOyGmg6FRmiXTFRlo7DDSqSk0thTfUi16IKgxqzz8bGQ3Z2IfQrW8QtWeeK91NhbR9geMzrcKI5XTxA) {
               ((MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh).attack();
               this.m$$nHT6a1VIdub7IM3BBRVOyGmg6FRmiXTFRlo7DDSqSk0thTfUi16IKgxqzz8bGQ3Z2IfQrW8QtWeeK91NhbR9geMzrcKI5XTxA = true;
            }

            return;
         }
      }

      this.m$$nHT6a1VIdub7IM3BBRVOyGmg6FRmiXTFRlo7DDSqSk0thTfUi16IKgxqzz8bGQ3Z2IfQrW8QtWeeK91NhbR9geMzrcKI5XTxA = false;
   }

   private void m$$bYzPsSB3JLlfu9LaZNnOd4ZxhLcf6Cs6POdZeRaVA3rnZwf2GqQaPXH6UpKJaUBNwQEtdyvuWJHTEkNJ4Hdn0uHLCSrXjueLt() {
      MultiTaskModule var1 = this;
      if (var1.isToggled()) {
         MioType0042 var2 = this.m$$vOn32kpiqiuvNrRyBEoHrogiw966E9G6tW59A0qkWsr4gDCenwsOc6XRrL0EQgTD1j04pCqdHYZZXDv3jowK6PLukwhXmYQCE;
         if (var2.getValue() != MioEnum1268.STRICT) {
            MioType0042 var3 = this.m$$vOn32kpiqiuvNrRyBEoHrogiw966E9G6tW59A0qkWsr4gDCenwsOc6XRrL0EQgTD1j04pCqdHYZZXDv3jowK6PLukwhXmYQCE;
            if (var3.getValue() != MioEnum1268.NONE) {
               return;
            }
         }

         this.m$$ZVizdOYKSpzSacZXggsHGqf03itHOW8NZiD85EJRbiFcUJxEWULWRuMmZ5NOBtL97qvRUmFWMyW2E3sbB3TXuaFVcwU5dRtlx = true;
      }
   }

   public MioEnum1268 m$$G78Zzzg9tv1h2O6wNDNVRtHBVXfhDUa1cEYDI4vcRtMe69uWKFTfR4z8AT3ILQi7FE2CC9nBqTH9miQ4EgebfFYoBABspBePv(int var1) {
      MioType0042 var2 = this.m$$vOn32kpiqiuvNrRyBEoHrogiw966E9G6tW59A0qkWsr4gDCenwsOc6XRrL0EQgTD1j04pCqdHYZZXDv3jowK6PLukwhXmYQCE;
      return (MioEnum1268)var2.getValue();
   }

   public boolean m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(Module var1) {
      int var4 = -385105754;
      Module var3 = var1;
      MultiTaskModule var2 = this;
      if (var2.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var3, var4)) {
         int var6 = -1452413153;
         MultiTaskModule var5 = this;
         if (var5.m$$k8JSdTHDxlAhG0YsAKmB8AEeEUKyxkeXFeHMEqHuYf6ulxuFIJws9YYlGBEGYvEyfFSznbqJ4DGmxInTlP0k8oBHEKJwAyg41(var6)) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(long var1, int var3) {
      int var7 = -1610495082 - (-1811640712 | var3) ^ var3 >>> 1;
      long var5 = var1;
      MioType0557 var4 = this.m$$WUydnzkz3obf8x0hvTAfGxWP82ZvgEcKjLdvmhNo8O5uTDwRUCpsFfBMtVR0D9WV4BNsWTiScAJChBpcDvjISsjI1yZqlksj0;
      if (var4.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var7)) {
         ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!var8.isUsingItem()) {
            return false;
         }
      }

      return true;
   }

   public boolean m$$k8JSdTHDxlAhG0YsAKmB8AEeEUKyxkeXFeHMEqHuYf6ulxuFIJws9YYlGBEGYvEyfFSznbqJ4DGmxInTlP0k8oBHEKJwAyg41(int var1) {
      MultiTaskModule var2 = this;
      if (var2.isToggled()) {
         int var6 = -345879266 - (-1811640712 | var1) ^ var1 >>> 1;
         long var4 = 75L;
         MultiTaskModule var3 = this;
         if (var3.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var4, var6)) {
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((Entity)var7).hasVehicle()) {
               MioType0042 var8 = this.m$$vOn32kpiqiuvNrRyBEoHrogiw966E9G6tW59A0qkWsr4gDCenwsOc6XRrL0EQgTD1j04pCqdHYZZXDv3jowK6PLukwhXmYQCE;
               if (var8.getValue() == MioEnum1268.ALL) {
                  return false;
               }

               MioType0042 var9 = this.m$$vOn32kpiqiuvNrRyBEoHrogiw966E9G6tW59A0qkWsr4gDCenwsOc6XRrL0EQgTD1j04pCqdHYZZXDv3jowK6PLukwhXmYQCE;
               if (var9.getValue() == MioEnum1268.OFFHAND) {
                  ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (var10.getActiveHand() == Hand.OFF_HAND) {
                     return false;
                  }
               }

               return true;
            }
         }
      }

      return false;
   }

   public boolean m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(Module var1, int var2) {
      Map var10000 = this.m$$s6wn6Me5HzdoRYfvzzq01Ph506yRDDqqvAIwd5BhdTVMLWPaUIjPmLYKDdBr4hx6s5atmDfJSWRKunCyQdeFlTt0hru4EOvR7;
      Class var5 = var1.getClass();
      Map var4 = var10000;
      MioType0042 var3 = (MioType0042)var4.get(var5);
      if (var3 != null) {
         MioType0042 var6 = var3;
         Boolean var7 = (Boolean)var6.getValue();
         if (!var7) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$P5f2FgGSiyjzDxp561bWADQqsD3HsZFSB6sTzq7jaBqepZdS0HWap5vB16krHV466L69aigs2ikD8o6vo9Gw1yqVuClPmeuYZ(int var1) {
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var10000 = ((LivingEntity)var5).getMainHandStack();
      ComponentType var7 = DataComponentTypes.CONSUMABLE;
      ItemStack var6 = var10000;
      if (!((ComponentHolder)var6).contains(var7)) {
         return false;
      }

      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget instanceof EntityHitResult var2) {
         EntityHitResult var8 = var2;
         if (var8.getEntity() instanceof ItemFrameEntity) {
            return false;
         }
      }

      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget instanceof BlockHitResult var13) {
         BlockHitResult var9 = var13;
         if (var9.getType() != Type.MISS) {
            BlockHitResult var10 = var13;
            BlockPos var15 = var10.getBlockPos();
            BlockPos var12 = var15;
            ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockEntity var4 = ((World)var11).getBlockEntity(var12);
            return var4 == null;
         }
      }

      return true;
   }

   public boolean m$$uovsoak4hmNBwrh54RzFABbQqMtJpiUyOhaoWKlgMCAcgvFQwEFGwghlYy8TLsUueTpnk7Bw9EwGfi1uqGPxvok8DRNs8qEeX(int var1) {
      MioType0042 var2 = this.m$$9p5BaU51bhxOGqNgFxwbARh9XrTemuuMxl5jHkvGUimO17gOu7DdBhnyWMKvtJHOrz76TKP20UCdgo9QNe832lhVrwkAdPCXu;
      Boolean var3 = (Boolean)var2.getValue();
      return var3;
   }

   public boolean m$$3Bpd947fIQUpPSmetO8bIFok3fhZr0kyZz0q4M7FpKa3g1ZQW3gCsK2bFFjfodlDEgLhq6YMwsBS6QnPUdOTYbpy3iaVYDCOc(int var1) {
      MioType0042 var2 = this.m$$aR4qgAsNirrKHrD2hEuW0TKFhghQUIoubVDWuEerxDNPuGNAymnZGJZ6Hpxd7cdwL05BG2p49fksxKzFO5YMDtrZSCU4MgxRF;
      Boolean var3 = (Boolean)var2.getValue();
      return !var3;
   }

   private void m$$sYGBNUwgny5p1OHwl6mHxN0fMxb3hmmWTO0The7xjQQNVFqnRBi7QlJEctes9jFLAK9VlFhxp6DqvyxyZQqqxNbHMYGMFOCqz(int var1) {
      Map var2 = this.m$$s6wn6Me5HzdoRYfvzzq01Ph506yRDDqqvAIwd5BhdTVMLWPaUIjPmLYKDdBr4hx6s5atmDfJSWRKunCyQdeFlTt0hru4EOvR7;
      Collection var3 = var2.values();
      Stream var10000 = var3.stream();
      Function<MioType0042, String> lambdaLocal4 = MioType1695::getName;
      Comparator var6 = Comparator.comparing(lambdaLocal4);
      Stream var5 = var10000;
      var10000 = var5.sorted(var6);
      Consumer<MioType0042> lambdaLocal8 = this::add;
      Stream var7 = var10000;
      var7.forEach(lambdaLocal8);
   }

   private void m$$JjYOy5QJHuLYmT5QgpUru0jpFOMKUrdiE5Tq5iqtn913uakU0QlTzVq666ydecaM1ZIZmk441upwwzjs4BumbHpV3Pb6ILf2L(int var1) {
      String var4 = recoveredText$2();
      Class<AntiFeetPlaceModule> var3 = AntiFeetPlaceModule.class;
      MultiTaskModule var2 = this;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
      String var7 = recoveredText$3();
      Class<AutoMineModule> var6 = AutoMineModule.class;
      MultiTaskModule var5 = this;
      var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
      String var10 = recoveredText$4();
      Class<BlockerModule> var9 = BlockerModule.class;
      MultiTaskModule var8 = this;
      var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
      String var13 = recoveredText$5();
      Class<SelfTrapModule> var12 = SelfTrapModule.class;
      MultiTaskModule var11 = this;
      var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13);
      String var16 = recoveredText$6();
      Class<FeetPlaceModule> var15 = FeetPlaceModule.class;
      MultiTaskModule var14 = this;
      var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16);
      String var19 = recoveredText$7();
      Class<HoleFillModule> var18 = HoleFillModule.class;
      MultiTaskModule var17 = this;
      var17.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18, var19);
      String var22 = recoveredText$8();
      Class<AutoTrapModule> var21 = AutoTrapModule.class;
      MultiTaskModule var20 = this;
      var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var21, var22);
      String var25 = recoveredText$9();
      Class<FishTrapModule> var24 = FishTrapModule.class;
      MultiTaskModule var23 = this;
      var23.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25);
      String var28 = recoveredText$10();
      Class<AntiPhaseModule> var27 = AntiPhaseModule.class;
      MultiTaskModule var26 = this;
      var26.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var27, var28);
      String var31 = recoveredText$11();
      Class<AuraModule> var30 = AuraModule.class;
      MultiTaskModule var29 = this;
      var29.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var30, var31);
      String var34 = recoveredText$12();
      Class<SpeedMineModule> var33 = SpeedMineModule.class;
      MultiTaskModule var32 = this;
      var32.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33, var34);
      String var37 = recoveredText$13();
      Class<PistonCrystalModule> var36 = PistonCrystalModule.class;
      MultiTaskModule var35 = this;
      var35.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var36, var37);
      String var40 = recoveredText$14();
      Class<PusherModule> var39 = PusherModule.class;
      MultiTaskModule var38 = this;
      var38.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var39, var40);
      String var43 = recoveredText$15();
      Class<InventorySorterModule> var42 = InventorySorterModule.class;
      MultiTaskModule var41 = this;
      var41.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var42, var43);
      String var46 = recoveredText$16();
      Class<WebAuraModule> var45 = WebAuraModule.class;
      MultiTaskModule var44 = this;
      var44.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45, var46);
      String var49 = recoveredText$17();
      Class<AutoDropModule> var48 = AutoDropModule.class;
      MultiTaskModule var47 = this;
      var47.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var48, var49);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Class var1, String var2) {
      boolean var4 = true;
      MioType1316 var10000 = new MioType1316(var2, var4);
      MioType0042[] var6 = new MioType0042[]{this.m$$dfpi1dKl9kWqyP2fYY3NlxvWQGXsforSYKvpJEya1BXFdrRyAOs6dl3pdHmhlYeGAv0dzw7kjTDEGRHRkeOxjrfEo1PqaDUKl};
      MioType1316 var5 = var10000;
      MioType0042 var3 = var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6);
      MioType0042 var9 = var3;
      Class var8 = var1;
      Map var7 = this.m$$s6wn6Me5HzdoRYfvzzq01Ph506yRDDqqvAIwd5BhdTVMLWPaUIjPmLYKDdBr4hx6s5atmDfJSWRKunCyQdeFlTt0hru4EOvR7;
      var7.put(var8, var9);
   }

   private boolean m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(ItemStack var1) {
      ComponentType var3 = DataComponentTypes.CONSUMABLE;
      ItemStack var2 = var1;
      return ((ComponentHolder)var2).contains(var3);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "MultiTask";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to eat while mining.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "AntiFeetPlace";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "AutoMine";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Blocker";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "SelfTrap";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "FeetPlace";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "HoleFill";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "AutoTrap";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "FishTrap";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "AntiPhase";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "Aura";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "SpeedMine";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "PistonCrystal";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "Pusher";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "InventorySorter";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "WebAura";
   }

   // $VF: synthetic method
   private static String recoveredText$17() {
      return "AutoDrop";
   }
}
