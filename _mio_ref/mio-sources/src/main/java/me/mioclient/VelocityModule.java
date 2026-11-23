package me.mioclient;

import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.crash.CrashException;

public class VelocityModule extends Module {
   public static SprintModule m$$B1qW559Bwb3YmL9dVt56sWfW4tlHceaIlhUWcmWFkL1JlymZcXWo0qAD6mGABhIdcf6KY3FxnlE1my2qbd2Piez3oDuq8Unuw;
   public MioType0042 m$$NDFIEIPRF0gjVxctYNtw1vcLHZd9wQzwTeegPcCj0UXOlVaxeo07akXw0KeTyuYuFrLcrXwz2V3HykZBvRIvHWtECWWyLjyxQ;
   public MioType0042 m$$tZWLVvOmG77QubcQSAgiJf0zkSSsUeK1NR0bn1N5nrJLpfygeRdJeUOj067WzNSIxptXM1s4gI9ZRY7D0vDRBdrL0pyV5rjTu;
   public MioType0042 m$$PTTOOjDW5yVB2CquRXiU5cBuqsqq5F61bOzXSXQPGaTyOmbhk7yE6to9zMFr8f05WuTdnejxQdA9JG3S44htNU1Lm4xXBUsxH;
   public MioType0042 m$$BNxS9NB0h3zhjTXXo3mq8PtFYoOpTT757WQBvog4YlbsYaPy8mkGiH3GUFglbRKIZm3X2uxZ1g9othqNQpyU63eTr7y5tXsvr;
   public MioType0042 m$$HFfYuVAygF7wQPFuRTvJe7DrJtxcSWcRvCWrkmQPWtYWdznEggXkcr153AZf4hKW615j12vzqNeR6uVoeOJA9C4YOlBbpJvpS;
   public MioType0042 m$$OaRFgixjzGnw3XSYINfjK1VZko8WtNeRhXS4XVfQ5pFqVNtRpjoB7RQOjHN4D2F61cu1pGPMZmfWasT5EdOhJDwSNst6eGelN;
   public MioType0042 m$$JkAEwEGyH7lWV2fJ8ZJ3jJbcMhXTnyWSEFl4SWF4Ym19eFa7RBehuJoauV0UPAnaSdox94O0kgxwZh85KuFKocaEbskQkJY4c;
   public MioType0042 m$$jxy2qCQog7Vzo3jZf7pN8luTl6r0p2cXRYs2SK4HatNd361EHH1uqUIiTdbK082cisIBnmKDWFegAs0kd1Y2zekjkVuDRqHK1;
   public MioType0042 m$$xdsWV7ztX91AJAj5ZE7wLeTaW86LAghUU23fakWVDT903gv9M4RgLSMoEfiRWxjj0OawIlbk2gialnRCMcpVCYH1ZZ9EJOqC1;
   public MioType0042 m$$WFjenZxb7KwdnN6OpxkUWG8Fx46h51WffgZWIvVQ6tc7tXh9DK30klKGontnFvC31aqicCyBwVuPpLUCq8Wq401XTnrilJlTP;
   public MioType0042 m$$4l65CPRpSpjkzln1fPGNGJleaNgqXFSaVbzHJPFGElLVOkC02kCjgEWsxAvjjOm9AAEFD0jegWtUFMZ0WbhNYiUeYpVxKiZGa;
   private final MioType0425 m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
   private boolean m$$2M6UXEJCO5QqjznV45SdW5e6VEfP4rVgxF4pDEHJKvBlkPGTloXd3huAJYL0XqTtuyqd3vqekTXNqzaSzDpCQirnsYR2Y2k4X;

   public VelocityModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      VelocityModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL = new MioType0425(
         this.m$$NDFIEIPRF0gjVxctYNtw1vcLHZd9wQzwTeegPcCj0UXOlVaxeo07akXw0KeTyuYuFrLcrXwz2V3HykZBvRIvHWtECWWyLjyxQ
      );
      MioType0425 var10000 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
      VelocityModule.MioEnum0100 var10001 = VelocityModule.MioEnum0100.PLAIN;
      MioType1736 var4 = new MioType1736(this);
      VelocityModule.MioEnum0100 var3 = var10001;
      MioType0425 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
      var10000 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
      var10001 = VelocityModule.MioEnum0100.GRIM;
      MioType0835 var7 = new MioType0835(this);
      VelocityModule.MioEnum0100 var6 = var10001;
      MioType0425 var5 = var10000;
      var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
      var10000 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
      var10001 = VelocityModule.MioEnum0100.WALLS;
      MioType0340 var10 = new MioType0340(this);
      VelocityModule.MioEnum0100 var9 = var10001;
      MioType0425 var8 = var10000;
      var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$NDFIEIPRF0gjVxctYNtw1vcLHZd9wQzwTeegPcCj0UXOlVaxeo07akXw0KeTyuYuFrLcrXwz2V3HykZBvRIvHWtECWWyLjyxQ;
      if (var1.getValue() != VelocityModule.MioEnum0100.PLAIN) {
         MioType0042 var2 = this.m$$NDFIEIPRF0gjVxctYNtw1vcLHZd9wQzwTeegPcCj0UXOlVaxeo07akXw0KeTyuYuFrLcrXwz2V3HykZBvRIvHWtECWWyLjyxQ;
         VelocityModule.MioEnum0100 var3 = (VelocityModule.MioEnum0100)var2.getValue();
         return MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var3.getName());
      } else {
         MioType0042 var4 = this.m$$tZWLVvOmG77QubcQSAgiJf0zkSSsUeK1NR0bn1N5nrJLpfygeRdJeUOj067WzNSIxptXM1s4gI9ZRY7D0vDRBdrL0pyV5rjTu;
         Integer var5 = (Integer)var4.getValue();
         float var10000 = var5.intValue();
         byte var7 = 1;
         float var6 = var10000;
         var10000 = MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
         MioType0042 var8 = this.m$$PTTOOjDW5yVB2CquRXiU5cBuqsqq5F61bOzXSXQPGaTyOmbhk7yE6to9zMFr8f05WuTdnejxQdA9JG3S44htNU1Lm4xXBUsxH;
         Integer var9 = (Integer)var8.getValue();
         float var10001 = var9.intValue();
         byte var11 = 1;
         float var10 = var10001;
         return new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var11)
            )
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$2());
      }
   }

   @Override
   public void onDisable() {
      int var2 = 1537506874;
      MioType0425 var1 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
      MioType0134 var10000 = (MioType0134)var1.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var2);
      int var4 = 83992637;
      MioType0134 var3 = var10000;
      var3.onDisable(var4);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      VelocityModule var4 = this;
      if (!var4.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioType1552.MioType1555 var5 = var1;
         if (var5.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerActionC2SPacket var2) {
            PlayerActionC2SPacket var6 = var2;
            if (var6.getAction() == Action.STAB) {
               RegistryKey var10000 = Enchantments.LUNGE;
               ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ItemStack var9 = ((LivingEntity)var7).getMainHandStack();
               RegistryKey var8 = var10000;
               if (MioType1060.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var8, var9)) {
                  this.m$$2M6UXEJCO5QqjznV45SdW5e6VEfP4rVgxF4pDEHJKvBlkPGTloXd3huAJYL0XqTtuyqd3vqekTXNqzaSzDpCQirnsYR2Y2k4X = true;
               }
            }
         }

         int var11 = 1537506874;
         MioType0425 var10 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
         MioType0134 var14 = (MioType0134)var10.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var11);
         MioType1552.MioType1555 var13 = var1;
         MioType0134 var12 = var14;
         var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13);
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
      MioType0134 var10000 = (MioType0134)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
      MioType1552.MioType1554 var5 = var1;
      MioType0134 var4 = var10000;
      var4.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var5);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -200)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
      MioType0134 var4 = (MioType0134)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
      var4.m$$rmBLq7eyXsXWavBkQiR4fkmpyIRsjCarJSU8gw9GR1vh2BP82ckWWWNOkXyMP7c7ugVEmL7OY11K7yOyoeJaYaoA43sSlF0zL();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0469 var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
      MioType0134 var10000 = (MioType0134)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
      MioType0469 var5 = var1;
      MioType0134 var4 = var10000;
      var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
      MioType0134 var10000 = (MioType0134)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
      MioType0515 var5 = var1;
      MioType0134 var4 = var10000;
      var4.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var5);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0714 var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
      MioType0134 var10000 = (MioType0134)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
      MioType0714 var5 = var1;
      MioType0134 var4 = var10000;
      var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1363 var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
      MioType0134 var10000 = (MioType0134)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
      MioType1363 var5 = var1;
      MioType0134 var4 = var10000;
      var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1087 var1) {
      MioType0042 var2 = this.m$$4l65CPRpSpjkzln1fPGNGJleaNgqXFSaVbzHJPFGElLVOkC02kCjgEWsxAvjjOm9AAEFD0jegWtUFMZ0WbhNYiUeYpVxKiZGa;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         MioType1087 var4 = var1;
         if (var4.m$$Z4zBeTtFFvIV9Rn0nFcWlyONqgmYiX2NTelEjlENQCL617BASzMzUQC5ClD9YToXaW38hMKpIiCRfozDvfOx3dAhuPFEni9tl()
            == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            MioType1087 var5 = var1;
            var5.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
         }
      }

      int var7 = 1537506874;
      MioType0425 var6 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
      MioType0134 var10000 = (MioType0134)var6.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var7);
      MioType1087 var9 = var1;
      MioType0134 var8 = var10000;
      var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1360 var1) {
      MioType0042 var2 = this.m$$xdsWV7ztX91AJAj5ZE7wLeTaW86LAghUU23fakWVDT903gv9M4RgLSMoEfiRWxjj0OawIlbk2gialnRCMcpVCYH1ZZ9EJOqC1;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         MioType1360 var4 = var1;
         var4.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   public MioType0134 m$$rGbpQYwpUKznJJIS4YRO3rTYVXm6VrqAtj6egzFLopD1gt3HLyeUuei5ADqjYmv94V0F2o7lk4aDHRg9AN5YzznSavhUtVtCf(int var1) {
      int var3 = 1537506874;
      MioType0425 var2 = this.m$$pKT6rnS6VbxHSRXMG5mje48puuyhDzD9BtR6zBBaL6LWWNBRptWS1rEWZhWKfC3IcQ2nWVyuieAeQwVe43f77hnfkPrHl1UlL;
      return (MioType0134)var2.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var3);
   }

   public boolean m$$yjCaNuBxIPNj7Yv8pUPcZHc7dqqK2ZrSVTQWEXqrFd6nVdHC0CVX9HHI7tUbRkV830969P39i2HNBH1L5icNQRdWdhMIPFyDm(int var1) {
      return this.m$$2M6UXEJCO5QqjznV45SdW5e6VEfP4rVgxF4pDEHJKvBlkPGTloXd3huAJYL0XqTtuyqd3vqekTXNqzaSzDpCQirnsYR2Y2k4X;
   }

   public void m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(boolean var1, int var2) {
      this.m$$2M6UXEJCO5QqjznV45SdW5e6VEfP4rVgxF4pDEHJKvBlkPGTloXd3huAJYL0XqTtuyqd3vqekTXNqzaSzDpCQirnsYR2Y2k4X = var1;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Velocity";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Cancels all the pushing you receive.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "H\u0001% V\u0001%";
   }

   public enum MioEnum0100 implements MioContract1193 {
      PLAIN("Plain"),
      GRIM("Grim"),
      WALLS("Walls");

      private final String m$$TaMMOzbTWn592dzrBxS1mL7TTs7MDyfgSYSYbRH6ffZ1B5yWieez0kWbcVC2FRtWKggq0WqvqBXnJO2p9aBT4OS7F6YzMXWCo;

      MioEnum0100(String var3) {
         this.m$$TaMMOzbTWn592dzrBxS1mL7TTs7MDyfgSYSYbRH6ffZ1B5yWieez0kWbcVC2FRtWKggq0WqvqBXnJO2p9aBT4OS7F6YzMXWCo = var3;
      }

      @Override
      public String getName() {
         return this.m$$TaMMOzbTWn592dzrBxS1mL7TTs7MDyfgSYSYbRH6ffZ1B5yWieez0kWbcVC2FRtWKggq0WqvqBXnJO2p9aBT4OS7F6YzMXWCo;
      }

      // $VF: synthetic method
      private static VelocityModule.MioEnum0100[] m$$Cn9bIyAcXrsjky8nB0A42ZJb1GmzmwxPAqLNODuhg6zQ15kBAngrbDsiogUqcCNp2uH4YwqSONEceeFY6JgGejXcJyw7GVavQ() {
         return new VelocityModule.MioEnum0100[]{PLAIN, GRIM, WALLS};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private VelocityModule m$$USYvrrSXdV55QkoGU9KGDuYkzsNsamdC7xNZbtmPXsUe1UO9cGXTeVRjcshNP5bjt6u3XJIBYvfsxSx415zdyfTeBBvPpLoRG;

      public VisibilityRule01(VelocityModule var1) {
         this.m$$USYvrrSXdV55QkoGU9KGDuYkzsNsamdC7xNZbtmPXsUe1UO9cGXTeVRjcshNP5bjt6u3XJIBYvfsxSx415zdyfTeBBvPpLoRG = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$USYvrrSXdV55QkoGU9KGDuYkzsNsamdC7xNZbtmPXsUe1UO9cGXTeVRjcshNP5bjt6u3XJIBYvfsxSx415zdyfTeBBvPpLoRG.m$$NDFIEIPRF0gjVxctYNtw1vcLHZd9wQzwTeegPcCj0UXOlVaxeo07akXw0KeTyuYuFrLcrXwz2V3HykZBvRIvHWtECWWyLjyxQ;
         return var2.getValue() == VelocityModule.MioEnum0100.PLAIN;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private VelocityModule m$$jp60qp3nViH9Un7a5Z63QQFKO1RMPlgNiG62rtGuXszP0EZuF4FlVFGIvExyVrIe8155F2rhz21ZZKre6xHptfAFlyBLmnEI8;

      public VisibilityRule02(VelocityModule var1) {
         this.m$$jp60qp3nViH9Un7a5Z63QQFKO1RMPlgNiG62rtGuXszP0EZuF4FlVFGIvExyVrIe8155F2rhz21ZZKre6xHptfAFlyBLmnEI8 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$jp60qp3nViH9Un7a5Z63QQFKO1RMPlgNiG62rtGuXszP0EZuF4FlVFGIvExyVrIe8155F2rhz21ZZKre6xHptfAFlyBLmnEI8.m$$NDFIEIPRF0gjVxctYNtw1vcLHZd9wQzwTeegPcCj0UXOlVaxeo07akXw0KeTyuYuFrLcrXwz2V3HykZBvRIvHWtECWWyLjyxQ;
         return var2.getValue() == VelocityModule.MioEnum0100.PLAIN;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private VelocityModule m$$SvZUgSglUc87orqYtG3T4RbRJpDmbSHollZFOxvv1dmRzaFS9TPpP6CSMGLqDCZZoojdG3cQgLlGa4RqIdts3LWRHVqMmFGwb;

      public VisibilityRule03(VelocityModule var1) {
         this.m$$SvZUgSglUc87orqYtG3T4RbRJpDmbSHollZFOxvv1dmRzaFS9TPpP6CSMGLqDCZZoojdG3cQgLlGa4RqIdts3LWRHVqMmFGwb = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$SvZUgSglUc87orqYtG3T4RbRJpDmbSHollZFOxvv1dmRzaFS9TPpP6CSMGLqDCZZoojdG3cQgLlGa4RqIdts3LWRHVqMmFGwb.m$$NDFIEIPRF0gjVxctYNtw1vcLHZd9wQzwTeegPcCj0UXOlVaxeo07akXw0KeTyuYuFrLcrXwz2V3HykZBvRIvHWtECWWyLjyxQ;
         return var2.getValue() == VelocityModule.MioEnum0100.PLAIN;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private VelocityModule m$$EEQa0B57wcHDnhMnU35vHXdWQWQfqrU7iQg1xKcXkZJhkVbgQOkVfv85tvrVvZOfHnrDfdbwxyXQkX5s67g69RxP49X34fhpD;

      public VisibilityRule04(VelocityModule var1) {
         this.m$$EEQa0B57wcHDnhMnU35vHXdWQWQfqrU7iQg1xKcXkZJhkVbgQOkVfv85tvrVvZOfHnrDfdbwxyXQkX5s67g69RxP49X34fhpD = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var2 = -1555323580;
         if (!MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var2)) {
            MioType0042 var3 = this.m$$EEQa0B57wcHDnhMnU35vHXdWQWQfqrU7iQg1xKcXkZJhkVbgQOkVfv85tvrVvZOfHnrDfdbwxyXQkX5s67g69RxP49X34fhpD.m$$NDFIEIPRF0gjVxctYNtw1vcLHZd9wQzwTeegPcCj0UXOlVaxeo07akXw0KeTyuYuFrLcrXwz2V3HykZBvRIvHWtECWWyLjyxQ;
            if (var3.getValue() != VelocityModule.MioEnum0100.WALLS) {
               return false;
            }
         }

         return true;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private VelocityModule m$$KtvWxdkBHkN7RbZrNPZNMixvtzd6OSgK3BwsEZzelZZ868Lo0My2TR8DlRAAVLTrooHLq9QpaqaqGDriPvHGg6OmX80szeLYL;

      public VisibilityRule05(VelocityModule var1) {
         this.m$$KtvWxdkBHkN7RbZrNPZNMixvtzd6OSgK3BwsEZzelZZ868Lo0My2TR8DlRAAVLTrooHLq9QpaqaqGDriPvHGg6OmX80szeLYL = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$KtvWxdkBHkN7RbZrNPZNMixvtzd6OSgK3BwsEZzelZZ868Lo0My2TR8DlRAAVLTrooHLq9QpaqaqGDriPvHGg6OmX80szeLYL.m$$NDFIEIPRF0gjVxctYNtw1vcLHZd9wQzwTeegPcCj0UXOlVaxeo07akXw0KeTyuYuFrLcrXwz2V3HykZBvRIvHWtECWWyLjyxQ;
         return var2.getValue() == VelocityModule.MioEnum0100.WALLS;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
