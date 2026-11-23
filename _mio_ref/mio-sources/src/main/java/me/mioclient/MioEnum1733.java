package me.mioclient;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.crash.CrashException;

public enum MioEnum1733 implements MioContract1193, MioContract1416 {
   Totem("Totem", Items.TOTEM_OF_UNDYING),
   Crystal("Crystal", Items.END_CRYSTAL),
   Gapple("Gapple", Items.GOLDEN_APPLE) {
      @Override
      public Item m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(boolean var1) {
         return var1
            ? super.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(true)
            : Items.ENCHANTED_GOLDEN_APPLE;
      }

      private static CrashException b(CrashException var0) {
         return var0;
      }
   },
   Custom("Custom", Items.SHIELD) {
      @Override
      public Item m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(boolean var1) {
         MioType0042 var3 = ((OffhandModule)NativeBridge.module(OffhandModule.class)).m$$jKyx96R2vCYKSF3tGDODSYuv4MxzpPaqDCB9V5KzYRfMgQVvx4ftLwaKSBlc2vDuAoOD6dfS5cTOcMxWKcwSoQO2X93nIp5vt;
         Set var2 = (Set)var3.getValue();
         Set var4 = var2;
         Stream var5 = var4.stream();
         Optional var10000 = var5.findAny();
         Object var7 = null;
         Optional var6 = var10000;
         return (Item)var6.orElse(var7);
      }
   };

   private static XCarryModule m$$mCuoNI5MO2DHJZhnZEXIQzdzU2jDy7HR0sJiRm5ECHcgEOfM9AdqLwmbQBvfeYoqzhhDI1dTJxVLhzmAobOW769gXrSrPJVTJ;
   private static OffhandModule m$$5wyH9uxHhod9iuZxqS67hNz61w036HWf42H9qrMKptzqENT9pFCzuZRCt4oFZWIbn4ijufMPbG193JdG20PhiFOGbl1T4BcjF;
   private final String m$$zkn58Mp2uBqxHlmILW3Jo17NSanhXo5M56oVXARj7tOaXAt17eVhwbwv51ivdikQzr4HkjwPcMKG3bI1ISRHa75vIyO01HASP;
   private final Item m$$RDGbAyYzo7Tzv0QdZHGdpSVyrhcRK1RdTQgnRuuUzQIQISmKtUO7Q7fO2aRDbEWmPkIalVqXptgF3bHFBsdWSOnf9ESygdKoK;

   MioEnum1733(String var3, Item var4) {
      this.m$$zkn58Mp2uBqxHlmILW3Jo17NSanhXo5M56oVXARj7tOaXAt17eVhwbwv51ivdikQzr4HkjwPcMKG3bI1ISRHa75vIyO01HASP = var3;
      this.m$$RDGbAyYzo7Tzv0QdZHGdpSVyrhcRK1RdTQgnRuuUzQIQISmKtUO7Q7fO2aRDbEWmPkIalVqXptgF3bHFBsdWSOnf9ESygdKoK = var4;
   }

   public int m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(boolean var1) {
      boolean var6 = var1;
      MioEnum1733 var5 = this;
      Item var2 = var5.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(var6);
      if (var2 != null) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ItemStack var10000 = ((LivingEntity)var7).getOffHandStack();
         Item var9 = var2;
         ItemStack var8 = var10000;
         if (!var8.isOf(var9)) {
            if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof ShulkerBoxScreen
               || m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof GenericContainerScreen
               )
             {
               DefaultedList var10 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                  .player
                  .currentScreenHandler
                  .slots;
               Iterator var3 = ((AbstractList)var10).iterator();

               while (true) {
                  Iterator var11 = var3;
                  if (!var11.hasNext()) {
                     break;
                  }

                  Iterator var12 = var3;
                  Slot var4 = (Slot)var12.next();
                  Slot var13 = var4;
                  var10000 = var13.getStack();
                  Item var15 = var2;
                  ItemStack var14 = var10000;
                  if (var14.isOf(var15)) {
                     return var4.id;
                  }
               }
            }

            XCarryModule var16 = (XCarryModule)NativeBridge.module(XCarryModule.class);
            boolean var18 = var16.isToggled();
            Item var17 = var2;
            return MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17, var18);
         }
      }

      return -1;
   }

   public Item m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(boolean var1) {
      return this.m$$RDGbAyYzo7Tzv0QdZHGdpSVyrhcRK1RdTQgnRuuUzQIQISmKtUO7Q7fO2aRDbEWmPkIalVqXptgF3bHFBsdWSOnf9ESygdKoK;
   }

   @Override
   public String getName() {
      return this.m$$zkn58Mp2uBqxHlmILW3Jo17NSanhXo5M56oVXARj7tOaXAt17eVhwbwv51ivdikQzr4HkjwPcMKG3bI1ISRHa75vIyO01HASP;
   }

   // $VF: synthetic method
   private static MioEnum1733[] m$$qV6J6C6AIOqiwtCsnUbC9VtOyBALi7CSqK895ltKcT1omelfsNT5acvDgybowfiLwTyi7Cwg5zUZlVzFf0xIidRk3CCBRcY4q() {
      return new MioEnum1733[]{Totem, Crystal, Gapple, Custom};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
