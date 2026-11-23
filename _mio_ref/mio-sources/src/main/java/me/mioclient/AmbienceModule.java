package me.mioclient;

import java.util.Calendar;
import java.util.function.Predicate;
import java.util.function.Supplier;
import me.mioclient.mixin.MioContract1826;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.crash.CrashException;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.biome.Biome.Precipitation;

public class AmbienceModule extends Module {
   public MioType0042 m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF;
   public MioType0042 m$$3GzNeWI8uY5cVuNyTHwIzmp0G30j7VoxrMgJU3ZZbCaxGN66i2iS3RnOC8JWydDoxevAXtkN5VvwEkKYiVbrJmk4GbQnZ78AZ;
   public MioType0042 m$$3rxqIZmjyBKL65lJ9kPe8t1n2XZl74ONyEzI5N3UfOOQHJBUft9PhovmZz17Fap55P68eG1EI6s5gi5QdQDlbHg0A7T7SiaCd;
   public MioType0042 m$$qj2YWUxaXy7J9iDVVoywXmAoGnG4S7ibT2sWC6TzJ6US9fH4x6oMiuFXaoYeE2kwqRzAWJbD0PA1MtyM9Yx0xOZ0aLG9fe01B;
   public MioType0042 m$$H9dmjNNgk1nSY1NQyUAdHES4cD2h61ZsTaVR7rs8gA3kLWhbNKnk5h9qf9rRnACuOHd6t3jB1thABrxgDpXq5995hrJMPkVNd;
   private MioType0042 m$$cYsTzDMFj4PXDTTS7j65824NkfY61fLAIuiQO7e7ulqiLU0YewcxbiBP8ZGzys0HbPRwWbFbmQZ4tYR6CI3zO6wYDZSxxGsBg;
   private MioType0042 m$$AXAHmaNXC49VDJ81iIe0YkjGBT7G05pnFIJnRzqwq5Jn89gjO2NILFeNNyyhQhON2kzzG8BpIaLAo2Shh3IfeWQshCmEFP5D3;
   public MioType0042 m$$Z30nvvqaU7hf2MFVlzAKWAwTuwtFxwzsRuRCD0uHecLdsWhFLXR3BdUsz38bye4CCn9akwiLRkTfZX8tt8ra8hKYbPj2NM1WN;
   public MioType0042 m$$OUV3PNXTQcHHPD1Vcq6SrC3V9kgneTi49coaLGOMNuAG8RWPWrPYtiMDnAqYGqtuEuJrCKO3KOHAokmaX7zt6YfdkBr7ciiz5;
   public MioType0042 m$$M1IA21P0HoZiYp47ZdYBJQCYLD7hgG8xEPn2m4tYGHwiwJUKTNBDYnhUdMftREQ6XecmJ7I6sSxFTUXo8LZWbxv5rt5LFr6rx;
   public MioType0042 m$$xJTB9CqbhcH34Q0CSciKxcXbJCrp8l2wPkqCMrCsHIAjkA1V2dTPhsI20sVzQYpe63FUzCFZM4du0XJMzmJtqc7TC1F4ZKg2D;
   public MioType0042 m$$v71AkgUv2DBxQJfJBJVTMUyGLWGeJKvjzo56K95Rp01XknBZYQ4jf4kE6NuabsLgmKz2T4lpauaTB4vVPW5NHflJdzVEeel4d;
   public MioType0042 m$$9SDTC7p08zel6lOXaQeyXR73cVQnpXwZnZpFYIQ3rGUtgINbkYPBRz4esfaI4tVNeDrB48yHOIUd7X4RxW2HcB5J3P39jQ788;
   private Framebuffer m$$uYIF126RFM3kMeuaQRvplATl12F8tMbFkdUZ30vDsAboyI05GylHnBUVLTioWgaKTbKN1FzNa8chaKKjuWueRJNJFqareDjGX;
   private AmbienceModule.MioEnum0581 m$$OpIAd8OBjwCxiD744LkPDMjXcKvrhAIYjcWvZRiuF3MWG9L3uQxkefKKJkZsfXJi1CX93G9S9R5m3jdRXjaUmvxzW8gDj7w9X;
   private double m$$6Mvg7tF3ilyy5J9uYTHb6AiSSeRXbeGekqapvIU3DEYlH22MYZcHWlEu9Z7YsbOcwghVTo61OmRwgdOzOoIStf8kDs4NbuXhp;
   private boolean m$$JPtd2UXMnpXZeeHtG6ENV8SEugDm0nMEvz1zlTcQ7oOuSsYUbIAfXq1xvjR5naMCMCOqo7jcAaogGPqmtjw9KJGla6UW9qSye;
   private AmbienceModule.MioType0582 m$$yKKnj4ZteS0OJ0j5GLznhV3uJjuyDqXwpkMMeUVYXM4ZPwbMR4qR29Bt9mXdK30gFFS4J6ubWVeWlpOapq8WDpVgYWLdeCmEJ;
   private static int protectionSeed = -1530293636;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AmbienceModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER, recoveredText$2());
      AmbienceModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var10000 = this.m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF;
      Runnable var3 = () -> {
         MioType0042 var1x = this.m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF;
         if (this.m$$OpIAd8OBjwCxiD744LkPDMjXcKvrhAIYjcWvZRiuF3MWG9L3uQxkefKKJkZsfXJi1CX93G9S9R5m3jdRXjaUmvxzW8gDj7w9X != var1x.getValue()
            && this.m$$OpIAd8OBjwCxiD744LkPDMjXcKvrhAIYjcWvZRiuF3MWG9L3uQxkefKKJkZsfXJi1CX93G9S9R5m3jdRXjaUmvxzW8gDj7w9X == AmbienceModule.MioEnum0581.GAMMA) {
            GameOptions var2x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
            SimpleOption var10000x = var2x.getGamma();
            double var3x = this.m$$6Mvg7tF3ilyy5J9uYTHb6AiSSeRXbeGekqapvIU3DEYlH22MYZcHWlEu9Z7YsbOcwghVTo61OmRwgdOzOoIStf8kDs4NbuXhp;
            Double var6x = var3x;
            SimpleOption var5x = var10000x;
            MioType0585.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5x, var6x);
         } else {
            GameOptions var7x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
            SimpleOption var8x = var7x.getGamma();
            Double var9x = (Double)var8x.getValue();
            this.m$$6Mvg7tF3ilyy5J9uYTHb6AiSSeRXbeGekqapvIU3DEYlH22MYZcHWlEu9Z7YsbOcwghVTo61OmRwgdOzOoIStf8kDs4NbuXhp = var9x;
         }

         MioType0042 var10x = this.m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF;
         this.m$$OpIAd8OBjwCxiD744LkPDMjXcKvrhAIYjcWvZRiuF3MWG9L3uQxkefKKJkZsfXJi1CX93G9S9R5m3jdRXjaUmvxzW8gDj7w9X = (AmbienceModule.MioEnum0581)var10x.getValue();
         AmbienceModule var11x = this;
         if (!var11x.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            RegistryEntry var13x = StatusEffects.NIGHT_VISION;
            ClientPlayerEntity var12x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((LivingEntity)var12x).hasStatusEffect(var13x)) {
               RegistryEntry var15 = StatusEffects.NIGHT_VISION;
               ClientPlayerEntity var14x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               StatusEffectInstance var16 = ((LivingEntity)var14x).getStatusEffect(var15);
               if (var16.getAmplifier() == 68) {
                  RegistryEntry var18 = StatusEffects.NIGHT_VISION;
                  ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ((LivingEntity)var17).removeStatusEffect(var18);
               }
            }
         }
      };
      MioType0042 var2 = var10000;
      var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
      var10000 = this.m$$H9dmjNNgk1nSY1NQyUAdHES4cD2h61ZsTaVR7rs8gA3kLWhbNKnk5h9qf9rRnACuOHd6t3jB1thABrxgDpXq5995hrJMPkVNd;
      Runnable var5 = () -> {
         MioType0042 var1x = this.m$$H9dmjNNgk1nSY1NQyUAdHES4cD2h61ZsTaVR7rs8gA3kLWhbNKnk5h9qf9rRnACuOHd6t3jB1thABrxgDpXq5995hrJMPkVNd;
         Boolean var2x = (Boolean)var1x.getValue();
         if (!var2x) {
            if (this.m$$yKKnj4ZteS0OJ0j5GLznhV3uJjuyDqXwpkMMeUVYXM4ZPwbMR4qR29Bt9mXdK30gFFS4J6ubWVeWlpOapq8WDpVgYWLdeCmEJ != null
               && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
               ClientWorld var10000x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               AmbienceModule.MioType0582 var3x = this.m$$yKKnj4ZteS0OJ0j5GLznhV3uJjuyDqXwpkMMeUVYXM4ZPwbMR4qR29Bt9mXdK30gFFS4J6ubWVeWlpOapq8WDpVgYWLdeCmEJ;
               long var10001x = var3x.a();
               AmbienceModule.MioType0582 var4x = this.m$$yKKnj4ZteS0OJ0j5GLznhV3uJjuyDqXwpkMMeUVYXM4ZPwbMR4qR29Bt9mXdK30gFFS4J6ubWVeWlpOapq8WDpVgYWLdeCmEJ;
               long var10002 = var4x.b();
               boolean var10x = false;
               long var8x = var10002;
               long var6x = var10001x;
               ClientWorld var5x = var10000x;
               var5x.setTime(var6x, var8x, var10x);
               this.m$$yKKnj4ZteS0OJ0j5GLznhV3uJjuyDqXwpkMMeUVYXM4ZPwbMR4qR29Bt9mXdK30gFFS4J6ubWVeWlpOapq8WDpVgYWLdeCmEJ = null;
            }
         }
      };
      MioType0042 var4 = var10000;
      var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5);
      MioType0042 var6 = this.m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF;
      this.m$$OpIAd8OBjwCxiD744LkPDMjXcKvrhAIYjcWvZRiuF3MWG9L3uQxkefKKJkZsfXJi1CX93G9S9R5m3jdRXjaUmvxzW8gDj7w9X = (AmbienceModule.MioEnum0581)var6.getValue();
      var10000 = this.m$$qj2YWUxaXy7J9iDVVoywXmAoGnG4S7ibT2sWC6TzJ6US9fH4x6oMiuFXaoYeE2kwqRzAWJbD0PA1MtyM9Yx0xOZ0aLG9fe01B;
      String var10001 = recoveredText$3();
      int var9 = 1473752668;
      String var8 = var10001;
      MioType0042 var7 = var10000;
      var7.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var8, var9);
      int var12 = 11325847;
      boolean var11 = false;
      AmbienceModule var10 = this;
      var10.setDrawn(var11, var12);
   }

   @Override
   public void onEnable() {
      GameOptions var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      SimpleOption var2 = var1.getGamma();
      Double var3 = (Double)var2.getValue();
      this.m$$6Mvg7tF3ilyy5J9uYTHb6AiSSeRXbeGekqapvIU3DEYlH22MYZcHWlEu9Z7YsbOcwghVTo61OmRwgdOzOoIStf8kDs4NbuXhp = var3;
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         long var10003 = ((WorldAccess)var4).getTime();
         ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         this.m$$yKKnj4ZteS0OJ0j5GLznhV3uJjuyDqXwpkMMeUVYXM4ZPwbMR4qR29Bt9mXdK30gFFS4J6ubWVeWlpOapq8WDpVgYWLdeCmEJ = new AmbienceModule.MioType0582(
            var10003, ((World)var5).getTimeOfDay()
         );
      } else {
         this.m$$yKKnj4ZteS0OJ0j5GLznhV3uJjuyDqXwpkMMeUVYXM4ZPwbMR4qR29Bt9mXdK30gFFS4J6ubWVeWlpOapq8WDpVgYWLdeCmEJ = null;
      }
   }

   @Override
   public void onDisable() {
      AmbienceModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         RegistryEntry var3 = StatusEffects.NIGHT_VISION;
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((LivingEntity)var2).removeStatusEffect(var3);
      }

      if (this.m$$yKKnj4ZteS0OJ0j5GLznhV3uJjuyDqXwpkMMeUVYXM4ZPwbMR4qR29Bt9mXdK30gFFS4J6ubWVeWlpOapq8WDpVgYWLdeCmEJ != null
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         AmbienceModule.MioType0582 var4 = this.m$$yKKnj4ZteS0OJ0j5GLznhV3uJjuyDqXwpkMMeUVYXM4ZPwbMR4qR29Bt9mXdK30gFFS4J6ubWVeWlpOapq8WDpVgYWLdeCmEJ;
         long var10001 = var4.a();
         AmbienceModule.MioType0582 var5 = this.m$$yKKnj4ZteS0OJ0j5GLznhV3uJjuyDqXwpkMMeUVYXM4ZPwbMR4qR29Bt9mXdK30gFFS4J6ubWVeWlpOapq8WDpVgYWLdeCmEJ;
         long var10002 = var5.b();
         boolean var11 = true;
         long var9 = var10002;
         long var7 = var10001;
         ClientWorld var6 = var10000;
         var6.setTime(var7, var9, var11);
      }

      GameOptions var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      SimpleOption var17 = var12.getGamma();
      double var13 = this.m$$6Mvg7tF3ilyy5J9uYTHb6AiSSeRXbeGekqapvIU3DEYlH22MYZcHWlEu9Z7YsbOcwghVTo61OmRwgdOzOoIStf8kDs4NbuXhp;
      Double var16 = var13;
      SimpleOption var15 = var17;
      MioType0585.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16);
   }

   @Override
   public void onToggle() {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.worldRenderer != null) {
         MioType0042 var1 = this.m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF;
         if (var1.getValue() == AmbienceModule.MioEnum0581.SCREEN) {
            WorldRenderer var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.worldRenderer;
            var2.reload();
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      AmbienceModule var5 = this;
      if (!var5.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioType0042 var6 = this.m$$H9dmjNNgk1nSY1NQyUAdHES4cD2h61ZsTaVR7rs8gA3kLWhbNKnk5h9qf9rRnACuOHd6t3jB1thABrxgDpXq5995hrJMPkVNd;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7) {
            int var9 = 1665317821;
            AmbienceModule var8 = this;
            long var2 = var8.m$$1qqifWIhw8Dt8pPAuqFsB39qChgnmaDsAqhE9DxuDFABH2whPbt8hsJLZuqVXpZYjEqwZba4yMfW8ajsguBfn5t3b50JFv5Yz(var9);
            ClientWorld var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            MioContract1826 var4 = (MioContract1826)(java.lang.Object)(((World)var10).getDimension());
            boolean var16 = false;
            long var14 = var2;
            long var12 = var2;
            ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            var11.setTime(var12, var14, var16);
            if (var4 != null) {
               var4.mio$setFixedTime(false);
            }
         }

         MioType0042 var17 = this.m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF;
         if (var17.getValue() == AmbienceModule.MioEnum0581.GAMMA) {
            GameOptions var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
            SimpleOption var10000 = var18.getGamma();
            long var19 = 4652007308841189376L;
            double var21 = 1000.0;
            Double var24 = var21;
            SimpleOption var23 = var10000;
            MioType0585.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23, var24);
         } else {
            MioType0042 var25 = this.m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF;
            if (var25.getValue() == AmbienceModule.MioEnum0581.POTION) {
               RegistryEntry var27 = StatusEffects.NIGHT_VISION;
               ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((LivingEntity)var26).hasStatusEffect(var27)) {
                  ClientPlayerEntity var30 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  StatusEffectInstance var29 = new StatusEffectInstance(StatusEffects.NIGHT_VISION, -1, 68);
                  ClientPlayerEntity var28 = var30;
                  ((LivingEntity)var28).addStatusEffect(var29);
               }
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 10)
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1208.MioType1209 var1) {
      MioType0042 var3 = this.m$$v71AkgUv2DBxQJfJBJVTMUyGLWGeJKvjzo56K95Rp01XknBZYQ4jf4kE6NuabsLgmKz2T4lpauaTB4vVPW5NHflJdzVEeel4d;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4) {
         MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         this.m$$uYIF126RFM3kMeuaQRvplATl12F8tMbFkdUZ30vDsAboyI05GylHnBUVLTioWgaKTbKN1FzNa8chaKKjuWueRJNJFqareDjGX = var5.getFramebuffer();
         MioType1208.MioType1209 var6 = var1;
         MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var6.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7(), 0.0F, 0.0F, 0.0F, 0.0F, -1
            );
         MioType1682 var10000 = MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6;
         String var10001 = recoveredText$4();
         int var9 = -1601293873;
         String var8 = var10001;
         MioType1682 var7 = var10000;
         MioContract1620 var2 = var7.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var8, var9);
         Runnable var11 = () -> {};
         MioContract1620 var10 = var2;
         var10.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var11);
      }
   }

   public Framebuffer m$$1o9NdsBsriCqwkhvW8zhKSLS8NKlU3pZC6xq9jh6iUlgHWBtEc4wRIqnH9kRfMLK2PnPbZ0J9AfsOxqwPenJGeFBiYuLrwH5V(int var1) {
      return this.m$$uYIF126RFM3kMeuaQRvplATl12F8tMbFkdUZ30vDsAboyI05GylHnBUVLTioWgaKTbKN1FzNa8chaKKjuWueRJNJFqareDjGX;
   }

   public boolean m$$9AWok1m7FAJ1ySk5xawYcYlw4JeQpeyZRxOX8mfQgJlEHfdi7t8R3VA8AxYNdo3QW5kHYPqoFshNH2jEtGrOi2aQ6kG8owOhk(int var1) {
      return this.m$$JPtd2UXMnpXZeeHtG6ENV8SEugDm0nMEvz1zlTcQ7oOuSsYUbIAfXq1xvjR5naMCMCOqo7jcAaogGPqmtjw9KJGla6UW9qSye;
   }

   public Object m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Supplier var1) {
      this.m$$JPtd2UXMnpXZeeHtG6ENV8SEugDm0nMEvz1zlTcQ7oOuSsYUbIAfXq1xvjR5naMCMCOqo7jcAaogGPqmtjw9KJGla6UW9qSye = true;
      Supplier var3 = var1;
      Object var2 = var3.get();
      this.m$$JPtd2UXMnpXZeeHtG6ENV8SEugDm0nMEvz1zlTcQ7oOuSsYUbIAfXq1xvjR5naMCMCOqo7jcAaogGPqmtjw9KJGla6UW9qSye = false;
      return var2;
   }

   public long m$$1qqifWIhw8Dt8pPAuqFsB39qChgnmaDsAqhE9DxuDFABH2whPbt8hsJLZuqVXpZYjEqwZba4yMfW8ajsguBfn5t3b50JFv5Yz(int var1) {
      MioType0042 var3 = this.m$$cYsTzDMFj4PXDTTS7j65824NkfY61fLAIuiQO7e7ulqiLU0YewcxbiBP8ZGzys0HbPRwWbFbmQZ4tYR6CI3zO6wYDZSxxGsBg;
      Boolean var4 = (Boolean)var3.getValue();
      if (var4) {
         Calendar var2 = Calendar.getInstance();
         int var6 = (((-1434719851 ^ var1 + 3) + 15 >>> 15 | (-1434719851 ^ var1 + 3) + 15 << 17) ^ protectionSeed) - 3;
         Calendar var5 = var2;
         float var18 = var5.get(var6);
         int var8 = (1099355722 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
         Calendar var7 = var2;
         float var10001 = var7.get(var8);
         int var9 = (-918658061 ^ var1 >>> 4) - 1826207244 ^ protectionSeed & var1;
         var18 += var10001 / Float.intBitsToFloat(var9);
         int var10 = (1266448258 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
         var18 *= Float.intBitsToFloat(var10);
         int var11 = (1182784048 ^ var1 << 3) + 10799506 ^ var1;
         int var12 = Integer.reverse(var11) - protectionSeed;
         return (long)(var18 + Float.intBitsToFloat(var12));
      } else {
         MioType0042 var13 = this.m$$AXAHmaNXC49VDJ81iIe0YkjGBT7G05pnFIJnRzqwq5Jn89gjO2NILFeNNyyhQhON2kzzG8BpIaLAo2Shh3IfeWQshCmEFP5D3;
         Float var14 = (Float)var13.getValue();
         float var10000 = var14;
         int var15 = ((2040609790 + var1 >>> 15 | 2040609790 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         var10000 *= Float.intBitsToFloat(var15);
         int var16 = (-711867405 ^ var1 >>> 4) - 1826207244 ^ protectionSeed & var1;
         return (long)(var10000 + Float.intBitsToFloat(var16));
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(long var1, long var3) {
      this.m$$yKKnj4ZteS0OJ0j5GLznhV3uJjuyDqXwpkMMeUVYXM4ZPwbMR4qR29Bt9mXdK30gFFS4J6ubWVeWlpOapq8WDpVgYWLdeCmEJ = new AmbienceModule.MioType0582(var1, var3);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00ad\u008ap2t\u00d4<\u00e8\u00ad\u00dcy\u00dc\u00c2\b",
         "tn\u0000",
         "\u00ab\u00b1?=\u00cdaA\u00c5F\u00f9\u00a3\u0093\u00be\u00da\u00876p\u008f!Xo!P\u00a7\u0084\u00b8\u0003\u001cCS\u00cd",
         "\u00d8\u00d1\u00dd\u008d8\"@\u001f$\u001c",
         "\u0017\u00bc\u00e9>v\u00edd{"
      };
      e = var0;
      String[] var1 = new String[5];
      f = var1;
      long[] var2 = new long[]{
         7223501416419102677L,
         8258296882460498860L,
         -3132930982868312570L,
         6505381693479591142L,
         2397173661344937765L,
         -2768145252167382181L,
         5199067661879977732L,
         -5247662310146458356L,
         36896217493592303L,
         8085247724528362111L,
         5862145874746605595L,
         -6224538223410774961L,
         -5315395371722990211L,
         -6126833261853008276L,
         -6844971326036548581L,
         -4522463601210983552L,
         -956185151257248343L,
         -1046303695906801276L,
         8373660793059716993L,
         994186273362648321L,
         -8536277279998376534L,
         6785685153626977706L,
         4606734272068276853L,
         -2883471751687462698L,
         8107386585383576819L,
         2007231808872252216L,
         2445874841041170003L,
         -2625118152533996543L,
         -4708562496795368534L,
         -8272811543458120611L,
         3031621246495897994L
      };
      g = var2;
      Integer[] var3 = new Integer[31];
      h = var3;
      long[] var4 = new long[]{
         2536278565760841987L,
         2426264697032194931L,
         277011535684938671L,
         -5605352955397436465L,
         3077626075927498674L,
         6604659881123477037L,
         1498742179791755001L,
         4018106497696063684L
      };
      i = var4;
      Long[] var5 = new Long[8];
      j = var5;
      Object[] var6 = new Object[]{
         "[$p\nWcU-7\u0002Px\u0018,zC\u000e[x\u001b*=\rms+g\u0010\r5\u0004s6\frv\\1\n)hc\u0005\u0004\u0016 v|D&-)MeO\f\u0012\u0004WAl15\u0012db\u000e)n\u0014\ndr-l6_YB\u0015\u0018S\u007fgy\":\u0017x>l\u0012\u0006\"f\\\u007f\u0019g!wGyyh\u0000Ot[.9.Z",
         "\u0012f_ {|\u0019iNo\u0006d\nnG&",
         int.class,
         void.class,
         "IUzuU\u000eBZk:)\u0017MZmv\u0017\u0007",
         "\u0007\f]vRx\t\u0005\u001a~UcD\u0004W?zGYX1]Su8Q=^\u000bt\u0004>\nsU$\u001fP\u0007Wlt&\u0005\u0011I_{_\u00018-AY\u0004\u0005\u0017c\u000fC)\u0006\u0011i\u000e!!\u0006\u000b\u007fU|\"$=IUbR\\\u0002|q\"\t\"DK\u000e'\u001b:DQxgR(\u001cZid2\u001d\u001eX^#]\u0005KMc",
         boolean.class,
         "\u0000u)\u0000h\u0018\u000e|n\bo\u0003C}#ID4\u001aUb\u0001JA\"}B^m0\u0002tV\u000bOO[Wc\u0006x&\u001f'p\u00194\u0019\u000fco;H2#va*C8/'r\u0007C85T`\u0007`$\u001eqS*@ (gnUL><rl,K@_wo;7.\u0019@M\u0001f\u0011YE0 M\u00129)B @",
         "Rl\u0017H|#Yc\u0006\u0007\u001d-Rh\u0002]",
         long.class,
         "yh/\u000eX\u0005yh8RT\nc#8LT\u001fdRh\u0011\u0000",
         "4V0`\na4V'<\u0006n.\u001d'\"\u0006{)ls\u007fP:",
         "c)L\t#\"c)[U/-yb[K/8~\u0013\u000e\u0014v",
         "\tYrYF#\u0002Vc\u0016, \u0016Zh]",
         double.class,
         "g.\u0011B\u000eEl!\u0000\rbFb#\u0002BN",
         ",\\\ru+]2T\u0017:FI*X\u0015pdZ",
         "/3\u000f\u0002p\u0005$<\u001eM\u0018\u0005*3\r",
         float.class,
         "E\u0014\\VA<N\u001bM\u0019&>[\u0010MR\u001d",
         "t^Fhh2t^Q4d=n\u0015Q*d(id\u0001w5",
         "[ln\u0002s\u0001[ly^\u007f\u000eA'y@\u007f\u001bFV(\u001b(",
         "d,BWh&j%\u0005_o='$H\u001ev!O\u001dTnE=n(6[4+h\u001d$cf=Yq\"^H\u001dNz+br\u001bY\u00044\tq#\\p\u001d\u0003@9<..lM\u0010A88\nY=A{T\u0002W\r|p!IQ(bqZU9\u0019Y\u001c\u0014p2&}\n;y5\u007f9\f\u0003]5\u00069\u000e\u0016Tn",
         "wXl\u0015VPyQ+\u001dQK4Pf\\J^b\\\n\u0014We)Jr1zT`R\u001b\"LJ-r;L\u000b\u000f.z\u0010\rutWM\r\u0015WMhK$AxHqR6\u0002EW]_v\fU]Ih\u00137wx}\r{<I\t/\f\r7tlJU2Lh|~j;\u001b~shV+?umuks;^",
         "\u0010t\u0019\u0018E;\u001e}^\u0010B S|\u0013QD\u0016$$o9J,\u0005pa\u0016d:\u0004r]Dj\u0001\u0014RP\u0007G\u0002.!bM[b'wm>Ha\u0007gR\u0019E\u0000\u0019\u007fF\u0002N\u0018\tHT\u000fO`3ypA\u001a\u0012:^\u000e=]-(uy>U<\u0007up\u0005@\u0002MF\u000f\u001aH',B~ ne-T\u0001\u0016E",
         "Z}S-K>Z}DqG1@6DoG$GG\u00136\u001e`",
         "Gj'R\b\u0006Gj0\u000e\u0004\t]!0\u0010\u0004\u001cZPdJT",
         "^\u0017\t?\u001b+P\u001eN7\u001c0\u001d\u001f\u0003v9\u000e{$o*\u001b\u001eP(ub\u001c%t\u0000L\b\u0019\u0014kJD$\u001brD;q(0-r%S\u001bA\u0012KCM\u0018\"\u0010}\u001fe\u001d\u0010*j\u001f^&:\u0000~*t\u0000?\u0005\u0003\u0018v\u001a\u0010 ~5p!!\bvJ\u00169\u001d\r_#k\u00109>X:q\u0019>-I\u0018H#A`^V\u0003 \u000b+G6w\u001f\b\u000ec\u0000r\u001c$v\u0006#u%\u0013\u0012J#C%;\u0013T\u0010C\u000682\u0007\u0016e;3\u0006k\u0001Oa+4P\u0015a5\u001e0E8O?\u0003qA<SgA1\u0001\u0006w`%4v\u0002T`5\b@\u0010S?\u0017\"q>F\u0007@\tjG\u00107\u0001!U\u000bb\b",
         "\u0005f(n\u0011 \u0005f?2\u001d/\u001f-?,\u001d:\u0018\\ktJ",
         "_\u001fy;P\u007f_\u001fng\\pETny\\eB%<'\u0004%",
         "\u0015O9]\u000bQ\u001bF~U\fJVG3\u0014)pKa[H4\f>ES^&w;\u001adW\u0001PNI\u007f^4X5\u001aXX\u0003D\u0014Xdr0\\LBeF-rIoGv:J\u0019Lz|TO\u0016|Oz[\u000fJBv\u0007QkK\u001b$\\\u000fL9\u001a_G7f@n_h\u001a\u00079cZ\u00017z\u000efYH4",
         "b3r0\u001fZb3el\u0013Uxxer\u0013@\u007f\t0&J\u0003",
         "\u0014\u00065UY=\u001a\u000fr]^&W\u000e?\u001c_\u0016O-)N`;6QK_{\u0007\u0003\u000exwC\u0004\u001d\u0001A\buj\u001b%N\u000ba\u0006A3\\Y[?\u0003\nSat\u00197\u0012T\rt\u00197\u0019,\\TeHQYm\b65'tYJ\u0005?*w\u0001@c\u0003\u0016q\\b\u001d5\u0019YnD:4\u0004.bt\u0006@\u0010HMf",
         "\u0019\\\u001di\"1\u0019\\\n5.>\u0003\u0017\n+.+\u0004f[\u007fxl",
         "$<+Hw\u001c*5l@p\u0007g4!\u0001U9\u0001\u000fM]w)*\u0003W\u0015p\u0012\u000e+n\u007fu#\u0011afSwE>\u0010S_\\\u001a\b\u000eql-%1hooN'\u00074Gj|\u001d\u00104|QV7\u0004\u0001VwS2y3Tm|\u0017\u0004\u001eRVM?\fa4Nq:%\bIgU\t\"\u0011SnR\u001a33jT-",
         "m/6YI\u007fs',\u0016\u0001\u007fi-4Q\bd)\u001d5H\u0017fn+2",
         "KB\t\u0016<\f\u0013\b\t(i_\u000e\u0013\u001do}\u0015N\u001f)zON\u007f!\u001e\u001311\u001b\u0002\u0002MsJXC\tvCCG\u001e'\u0015I\r\u0018-#jF!n3>\u0010H\"|8EF6\r\u001bC\u0010qb\u001e\u001dH\u0013zj\u001a\u001a>BgK\u0014Z\f5\u0011^*Z.\u0000CA>\u001f=\u0014Yn\u0013F\u000f\bhw6eMyYjO]\b@XkO\"J\u001dHwN\u0018IBLhs\u0018\u0016\u0002D}\u0010HM\u0012\u0011\f",
         "}{G] @%1Gcu\u001380F\u0004lsL\u000fE!HEI\fiY-fN5^=afx5v<\u007fUx\u0016u\u001d,S^+~)@Dtqf\u001b{PZ%S\u001fn}t/N^jyhw\f\u001e*CLph\u001b]Gopx'kUh/Z\rZ{}\u0017\r&A\u0002+'L\u000e~NY\u00187X}\u0002v4O\u0002a\u000e$J\r\u0006kSe)]]{\u0006\u0014",
         "\u001az\\\u0012'\u0014\u0016-GB\u0017\u0011\u0016mV\u0018{#@+\tN\u0017N\u001ejZ\u000et\u001eEz\u000f\u007f",
         "S7ouN\u001aT>l{+\u0004\\(ixG6\u000fm0%+\u0005I;{dM^T:e\u001fH\u000eM>3vWX]4\t",
         "z\u001e#\nh\u0001)\u001e\u007f\nW[8S*{7\u0001FE!Em\u0004N>\u0010c\u0011Gq3\u0018F\u0019SJB>\u0007owd10u\u0015\u0005I\u00139[hfk\u0004.w\u000eOi\u0014<K-~M:,xj@Q\u0015\u001by\u0006gP?y\u0004-|S#~a\u000fgR0$Whov6\fX\u001b\u0002u\u001a\u000bUlaD\u00109:&X(\u0000;\u0003'Y(\u007fy^7E)Ez\u00013Z\u0014\u0010+\\/S}\u0014!\u0000g>",
         "\u001b\u0003s8=\n\b_&&A\u0001\u001c\u0018\u001dc%\u000e\nY'`z\n\u0015d$>!\u0015L^'a%\nq",
         "k\u001aP{\u001b\u0016x\u0014Q}{\u0012f\nv~\u0007\b\\\u0011r{\u001c\u001a|v\u0005{\u001b\b=L\u0006$\u001f\u0017\u0000\u001a\u0005`\u001cLz\u0007F!\u0019s",
         ";#|V(\\<*\u007fXMB4<z[!pgx+\u0006MD6<p\u0006$[`,z<qG3='B)K9)\u001a",
         "u\u0011\u0005\u0003f\u0006|Y\u001eQX\u0001=\r3\u007f\t\u000fC\u001c\tc>\u0005qB\u0006_9\u0019_p6Z\u0014\u001eMOSR%^]j6C\u0014\u0002iH\u0017@\u0011/~d\u0016\u00049\u0018lsWBa\u001bzs^`=!Zp-\u0007\u0003\u0018.\\\u000e`2\tVz\u001ef\b=KD)T;6jd\bf$?\u007f_\u0014\u0000g\"[@*?hUaB\u0010M;^t\u001ao\u0002)\u001b~K\u0012\u00041\u001co!UZ#\b`B\u0005\u00013]\u0011",
         "Co}PMt\u001d.(\u0005-x\u0011*w]AJ@l+\u0005\u0016\u001dLggYRo\u001flr\u0001-",
         "L%4OD%\r ;@x\u001a5dZ.\u0019#\u001e\u007f6%Eq\u000f\\T;G\u0011({o\u0004\u001dpL\\l\r\tp(\\1\u001f1\u0013\u0000B[B\u0007\u00118Qb\u0014\u0005,3\"aC6%?{D\u000542(sV# 3.L:5<-1#i\u0005\n&M_l\"(\u000e\u001f%Z$8#;[{F88\u0011PK\u007fF8Lr`\u0003\u00017Ar\u000bF\u001c(\n!1EC,\u0015\u001c",
         "w'[:2mvvN\"\tc*;J<eQwz\u001bd\t`x9X`vj z\u0011[",
         "u+3(\u000f\u0007tz&04\t(7\".X;zvxw\fl{;\u007f'_\u0010<4r'4",
         "8-\t\u0000h6<'UH\u0005:{j\u0016\u0003d;;\u0001\u000e\u0015G!\u0012\n+\u0005a/;\f+\u0016\\\u0018\u0005vR(O\u001d.\u0014%\u0012i\u0001/\u0007\bH;\u0003\u001b\r\b\u0006~\u001f*\u0018#6Kn\r\"1=I\u0004m\u0018$&g-\u000f%4\u001bHb/&+DW8+\u0004\u0001AI\u0004)\u0002!)E\u0015\u0011;.(o05,\u0006x>2j$\u0011\u0000d.fvoB`$;7\f\u0012;4nF",
         "\u0005_\":ceQLcg^8SC093\n]Z'0^=\u000fL`b k^\u0003e]",
         "\u0005,B\r[\u001b\u0006(\u0018\u0017%\u000e\u0004?L\u001c^\u0019ixE\u0006^IS{\u001a\u0002AtP%A\u001d\u0018NSzE\u0002%",
         "\u0007w]U=2\u0006&HM\u0006<ZkLSj\u000e\u0007*\u0017\u000e\u0006gG*B_z H'B4",
         "q#C\u0010\b\u0015)iC.W\u0007dLZJE\u0007\u0018/BQW\u0000e)ZVFj",
         "Hyr\u000b%\u0007\u001brgSZ\u0010\u00154b\u000f6\"Dq=UauE9}\u00070\bC!z\u0016Z",
         "a\u001aW\u0004N\u000frF\u0002\u001a2\u0004f\u0001x\u0000I\u0017b\u001bR\u000b2\u0001l\u0013[\u001aV\u00120FEf",
         "\u000b\u0015\u0000$~:\f\u001c\u0003*\u001b$\u0004\n\u0006)w\u0016WN_p\u001b%\u0011\u0019\u00145}~\f\u0018\nN'!\u0003\u000b[0\u007f-\t\u001ff",
         "A\bl!<8P\t|s]9AHp\u007f1\u000b\u0015\t*\"]2\u0012_-x'2EYs\u0018",
         "}\u00107;t!j\u0018) \t%s\u00075$`)J\t54dO(\u0000;441p\f1 \t",
         ",.\u000f!mq<rOq\u000e-b>9\u000bl\u0004,n$+v\u0007\u001c+\u001c&u+\tK;\u0011M\u0007$qL\u00026//P.\u0004i\u00163/7yp\u0004uO\b\u0013m6 -2pk\n0I07t\"-,\u0011'2\u0015-S4,q\u0018\u001eo\u0015'R\u0007\ft\u0004(2r\u0005YIpL\u0013sC;4Q7\u0002y'H08s|\u001d4w7~|v",
         "!'\f`\u0012%~8\u0000w-:w=,fD>|A\\|G<'?\u0004pM(\u001ax\u0004|V| {[xIA $\u001bp\\\"p\u007f\u000b%-",
         "Y@\u0007\rn;X\u0011\u0012\u0015U5\u0004\\\u0016\u000b9\u0007S\u0011N\\dPWPK\u0002>,\u0010_F\u0002Un\u0019\u001d\u0018\u0007))\u0016\u0010\u0018li0\u0003]K\u00121<\tIvV0+\u0005Q\u0015\u0006k;P ",
         "\u0000F\u001b\u0000\n\t\u0013H\u001a\u0006j\u0002\u000fM\u001e\u00184\u0005\u000fW\u001ad\u0006U\u0014MH\u001e\u001b\u0016UHw",
         "s\u0016?}T |\u0017-}0<0G(Hv\u001br\n\u0006Rhhe[t\u007fk5w\"\u0011^s=ZP\fcS\u000bW\u0015\u0003/{)B5#UI#n:\u000fTS\u0013U\u0002s(~\u0015e\u0004\u0017Yu\u0019[7&\\S9rP7~r+CV6+\u0000%C/-^}\u001fg1\u0013WZ\"n\u000ewIQ\u0007$\u0015r\u0013P;!\u0016rhL6-\u0000M",
         "xj[C#'\u007fcXMF9wu]N*\u000b$1\u0000\u0018F8bfOR c\u007fgQ)z<pt\u0000W\"0z`=",
         "[tP{INQoTp.Q\u0012;hT^X\u0004YXp\u0012DChsLdFEXtlvw\\RsB\u001eeU/\u001aI@Px'\u001aieK}mJ[BlyOwCMp\u0005s\u0017tt\u000bD^HNUrD.tM^]^RV1\u001e\u007fyVo1gel*\u0014YUwZ*CbdZa/n\t\u0012TTj\u0017wJX^~*",
         "\u00028\u000bxrV\u0019{\u001e2\u001cHHo@9eL\n\u001c8 c\u001d(?I8Dd\u0019:7;V\u0016U:2 sK\u0001*5;UT\u0004\u000eH\flP(\r0\n\\\u0017\u001b#!*`\u001d\u00048;\u0004NP\u001d\u001d)8N|\u0006\u000e\u0000?NG\r\u007f\b\u0005rrT*\u001b;sP.-\u001f}`\u0016\u000e~A\u0002RSY\u0012\u000b@%I\u00048Dz&\u0016\u0000'y~l\u0010\n(\u00059c\u001d\nC",
         "L1v\u0006\\\u0012\u0018\"7[a]\u00144s\f&M}95\u0013[\u001c\u0003od\\^#L1v\u0006\\\u0012\u0018\"7[a",
         "&\u001dH<QNg\u0018G3mE`A*q2ef\u0018/F1zXM\u0010A\u0003\u007fJY\u0019u1oGx\u0016P\u001fzrc-T.{\"k\u0012=\u0001@VN\u000eR\u000fC$CLM2|#cHF0@\u007f\u001c\u001cJ\u0003s@HKTPXQZ\t~T\u001fUO3A\tlaY(~\u0001IZ\u007f9A\u0017Y`@\u0005\fPRdK\u001dqVJcZw6\bXwU\u0014fSH\"$",
         "\u0019\n\u00139d?\u0006\\\u00033^3\u0017\u0019\u000f42\u0001GXPc^o\u001e\u0005\u0014ndlA\u0001\u000bS",
         "T\u0000\u0011SZS_IN\u001e=_^\f-_LO\\\u001aPYTHMp",
         "Y0~6\u0012\u0014Il>fqH\u0017 h\u0002\u0001kRjk\u001a\u0015nb2?!\u000ba\u0005Ew\u001c:QYtl'\u0000BgRu%\u0010MjNlb\nD~e]\u0001\u001bLkUh\u001d2Ofwbc;g~I]-OL\u000b6_\"\u0016|@SU\u0010:\u0016{P\\`>Lgs\\c3LkLu/\u001d|@37_O]\u0006bl#\bR\u000bb\u0007",
         "e\u0004C&0m1\u0017\u0002{\r83\u0003T\u000bl /9\\\rj!>\u0001VA3,i\u000bP=t#d\u000b;(6.nZE~gake"
      };
      m = var6;
      String[] var7 = new String[73];
      var7[2] = "java/lang/Integer";
      var7[3] = "java/lang/Void";
      var7[6] = "java/lang/Boolean";
      var7[9] = "java/lang/Long";
      var7[14] = "java/lang/Double";
      var7[18] = "java/lang/Float";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Ambience";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Changes several ambient things.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "fullbright";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "OcclusionColor";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "dof";
   }

   public enum MioEnum0581 implements MioContract1193 {
      SCREEN("Screen"),
      GAMMA("Gamma"),
      POTION("Potion"),
      NONE("None");

      private final String m$$wAA6Iiyzsf8dgwSodo2juLfio3qGGyAiwcta5MtbA2RY6fEN7g5f9MXTBSWqgEDJ5egWpT2opq7lAkjiBhiqlJ7KiWxj8wcsC;

      MioEnum0581(String var3) {
         this.m$$wAA6Iiyzsf8dgwSodo2juLfio3qGGyAiwcta5MtbA2RY6fEN7g5f9MXTBSWqgEDJ5egWpT2opq7lAkjiBhiqlJ7KiWxj8wcsC = var3;
      }

      @Override
      public String getName() {
         return this.m$$wAA6Iiyzsf8dgwSodo2juLfio3qGGyAiwcta5MtbA2RY6fEN7g5f9MXTBSWqgEDJ5egWpT2opq7lAkjiBhiqlJ7KiWxj8wcsC;
      }

      public boolean m$$aIyXiFSeRE35NsKQYw04z1cLiA5Nrfjb4ZsTPEmbyXh9iQOrpUzSR0r8uhhCkQZkDiWSSHfPJEm9v59igbCmvdWc07jhohcMV() {
         return this == NONE || this == POTION;
      }

      // $VF: synthetic method
      private static AmbienceModule.MioEnum0581[] m$$dUDrkU0zfwsqJWQMpGwj0AA5AEjeW00KDXzZm1nMqlPweQatCK5744zC23BhGvjkR8LwQHfDSu2WVRQIMoqhFXyZnpjrOaTCn() {
         return new AmbienceModule.MioEnum0581[]{SCREEN, GAMMA, POTION, NONE};
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public enum MioEnum0583 implements MioContract1193 {
      VANILLA("Vanilla", null),
      CLEAR("Clear", Precipitation.NONE),
      SNOW("Snow", Precipitation.SNOW),
      RAIN("Rain", Precipitation.RAIN);

      private final String m$$KbtIaMQG75fjJMpu0wgdBQ1wBGdwnLkWZQWbw9kU91sHVIHiAvFs2V1P3s3uP1Lpin4FYBf4baDGDy49t1AzdcbOU25bBhDhc;
      private final Precipitation m$$Ehi2KIWnTXeNECYRUF41MhMTRED76HEV7TdqNjBow19gKQ9aM4GbQcPRKQ7SfsCIQdrrxNXCuFc7azdwdnRrehKY7AmSvNGEq;

      MioEnum0583(String var3, Precipitation var4) {
         this.m$$KbtIaMQG75fjJMpu0wgdBQ1wBGdwnLkWZQWbw9kU91sHVIHiAvFs2V1P3s3uP1Lpin4FYBf4baDGDy49t1AzdcbOU25bBhDhc = var3;
         this.m$$Ehi2KIWnTXeNECYRUF41MhMTRED76HEV7TdqNjBow19gKQ9aM4GbQcPRKQ7SfsCIQdrrxNXCuFc7azdwdnRrehKY7AmSvNGEq = var4;
      }

      @Override
      public String getName() {
         return this.m$$KbtIaMQG75fjJMpu0wgdBQ1wBGdwnLkWZQWbw9kU91sHVIHiAvFs2V1P3s3uP1Lpin4FYBf4baDGDy49t1AzdcbOU25bBhDhc;
      }

      public Precipitation m$$quPo1Tr6I8B6zZAqx6kDQfdfqyIIETszpTLN88R7xTAky7yYkyfZb2mKZY0nKfwvhw4o4SVHKaH6ELk41FJ0M1RBTZoGTfHUe() {
         return this.m$$Ehi2KIWnTXeNECYRUF41MhMTRED76HEV7TdqNjBow19gKQ9aM4GbQcPRKQ7SfsCIQdrrxNXCuFc7azdwdnRrehKY7AmSvNGEq;
      }

      public boolean m$$gg5wJHczbg8dargScLX5qnMC9pRcElvrNRJVWcCMfu7VXMpB2zJZh41XDivtmOpSLkTIGaUamc6mWQg3wSeqAdcLSNqacBdBC() {
         AmbienceModule.MioEnum0583 var1 = this;
         if (var1.m$$quPo1Tr6I8B6zZAqx6kDQfdfqyIIETszpTLN88R7xTAky7yYkyfZb2mKZY0nKfwvhw4o4SVHKaH6ELk41FJ0M1RBTZoGTfHUe() != null) {
            AmbienceModule.MioEnum0583 var2 = this;
            if (var2.m$$quPo1Tr6I8B6zZAqx6kDQfdfqyIIETszpTLN88R7xTAky7yYkyfZb2mKZY0nKfwvhw4o4SVHKaH6ELk41FJ0M1RBTZoGTfHUe() != Precipitation.NONE) {
               return true;
            }
         }

         return false;
      }

      // $VF: synthetic method
      private static AmbienceModule.MioEnum0583[] m$$kq0A9WZPwoCvP63AvSL44rQzFEZjEzmJKjaFCvXKIbYR8a3lVL9CqzJUDyypBH3kz2mexWaku4sughgjUHpyMyTbpFFWX44kE() {
         return new AmbienceModule.MioEnum0583[]{VANILLA, CLEAR, SNOW, RAIN};
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   private record MioType0582(long a, long b) {
   }

   public static class VisibilityRule01 implements Predicate {
      private AmbienceModule m$$xJIKvrkntMIZm1v7j43fCqlSQdGR6fquKLFSgKXGjulgdNnubjuZcN6TpgjV2GV4GdwvhzJSDKe7Pwzz1rP072uVNZs9IueqZ;

      public VisibilityRule01(AmbienceModule var1) {
         this.m$$xJIKvrkntMIZm1v7j43fCqlSQdGR6fquKLFSgKXGjulgdNnubjuZcN6TpgjV2GV4GdwvhzJSDKe7Pwzz1rP072uVNZs9IueqZ = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$xJIKvrkntMIZm1v7j43fCqlSQdGR6fquKLFSgKXGjulgdNnubjuZcN6TpgjV2GV4GdwvhzJSDKe7Pwzz1rP072uVNZs9IueqZ.m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF;
         return var2.getValue() == AmbienceModule.MioEnum0581.SCREEN;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private AmbienceModule m$$o9yMCVFzyA8tQdUBPxY6ubLm84d4pinHUhz7bkpqwRx3OkiQLZXAlqFmMcMNxb2Dv9ReN8yzRaeCqHs36ZhDfAXLp5FHRbH2g;

      public VisibilityRule02(AmbienceModule var1) {
         this.m$$o9yMCVFzyA8tQdUBPxY6ubLm84d4pinHUhz7bkpqwRx3OkiQLZXAlqFmMcMNxb2Dv9ReN8yzRaeCqHs36ZhDfAXLp5FHRbH2g = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$o9yMCVFzyA8tQdUBPxY6ubLm84d4pinHUhz7bkpqwRx3OkiQLZXAlqFmMcMNxb2Dv9ReN8yzRaeCqHs36ZhDfAXLp5FHRbH2g.m$$4jwuaSzdvpzutpMWewYWE2xm0h5jjTuGSomKFUOFtg6Wf9UzirHYqYKcOV5gjq7GZ2pAtJNRhCCSXM6xiVMVe3DPsirngIREF;
         AmbienceModule.MioEnum0581 var3 = (AmbienceModule.MioEnum0581)var2.getValue();
         return var3.m$$aIyXiFSeRE35NsKQYw04z1cLiA5Nrfjb4ZsTPEmbyXh9iQOrpUzSR0r8uhhCkQZkDiWSSHfPJEm9v59igbCmvdWc07jhohcMV();
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private AmbienceModule m$$1AzHdgwsXsxvIXlSlmaDTZXUJTEkqY2mBXLWFM18oh1CMoDVJKLvd1RcZfP8pRMVEXIvYbaq8zu9tywsvXe2ZxzKKVoWWcvTg;

      public VisibilityRule03(AmbienceModule var1) {
         this.m$$1AzHdgwsXsxvIXlSlmaDTZXUJTEkqY2mBXLWFM18oh1CMoDVJKLvd1RcZfP8pRMVEXIvYbaq8zu9tywsvXe2ZxzKKVoWWcvTg = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$1AzHdgwsXsxvIXlSlmaDTZXUJTEkqY2mBXLWFM18oh1CMoDVJKLvd1RcZfP8pRMVEXIvYbaq8zu9tywsvXe2ZxzKKVoWWcvTg.m$$H9dmjNNgk1nSY1NQyUAdHES4cD2h61ZsTaVR7rs8gA3kLWhbNKnk5h9qf9rRnACuOHd6t3jB1thABrxgDpXq5995hrJMPkVNd;
         if (var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3)) {
            MioType0042 var4 = this.m$$1AzHdgwsXsxvIXlSlmaDTZXUJTEkqY2mBXLWFM18oh1CMoDVJKLvd1RcZfP8pRMVEXIvYbaq8zu9tywsvXe2ZxzKKVoWWcvTg.m$$cYsTzDMFj4PXDTTS7j65824NkfY61fLAIuiQO7e7ulqiLU0YewcxbiBP8ZGzys0HbPRwWbFbmQZ4tYR6CI3zO6wYDZSxxGsBg;
            Boolean var5 = (Boolean)var4.getValue();
            if (!var5) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private AmbienceModule m$$zfflzH4XB4vCPPx51ubW2oQAR212Arn3mivZorE2verBnJdXBL4pBXbw4BZoqYkGg9qNxKsrRAh8gBS93VD465VAxyOKcqZ7B;

      public VisibilityRule04(AmbienceModule var1) {
         this.m$$zfflzH4XB4vCPPx51ubW2oQAR212Arn3mivZorE2verBnJdXBL4pBXbw4BZoqYkGg9qNxKsrRAh8gBS93VD465VAxyOKcqZ7B = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$zfflzH4XB4vCPPx51ubW2oQAR212Arn3mivZorE2verBnJdXBL4pBXbw4BZoqYkGg9qNxKsrRAh8gBS93VD465VAxyOKcqZ7B.m$$OUV3PNXTQcHHPD1Vcq6SrC3V9kgneTi49coaLGOMNuAG8RWPWrPYtiMDnAqYGqtuEuJrCKO3KOHAokmaX7zt6YfdkBr7ciiz5;
         AmbienceModule.MioEnum0583 var3 = (AmbienceModule.MioEnum0583)var2.getValue();
         return var3.m$$gg5wJHczbg8dargScLX5qnMC9pRcElvrNRJVWcCMfu7VXMpB2zJZh41XDivtmOpSLkTIGaUamc6mWQg3wSeqAdcLSNqacBdBC();
      }
   }
}
