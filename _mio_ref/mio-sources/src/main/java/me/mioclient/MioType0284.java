package me.mioclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;

public class MioType0284 extends MioType0380 {
   private final MioType0678 m$$Et5tWpY7ul4M2TwGkzEOxzu95HTgiwousHBGev0AzaMKBIUFCbxsr2jnA8B4XpAMAkMq5gKBANBKXe07DHejOI710D4uRlrPQ;
   private ItemStack m$$W8vXhhtMtsre2nhtJnam5JzMHkURyJmmtZqaaZv6wi8oADqJDRxQF6n3GjqLQVyyyFIbvYk6pIuicjYV08vfRRtK7R2iiyxE0;

   public MioType0284(String var1) {
      MioType1625 var2 = MioClient.m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG
         .m$$cB1Gyh11cJi9CXBUjwJpJ7yS73YjsNt9xjC5w5N2et17yAM3H00RqFVmrU4a9zdx37l0sIiMGzk4MLs9kqWCcEEJjjZnKemLj(var1, 684693551);
      this.m$$Et5tWpY7ul4M2TwGkzEOxzu95HTgiwousHBGev0AzaMKBIUFCbxsr2jnA8B4XpAMAkMq5gKBANBKXe07DHejOI710D4uRlrPQ = new MioType0678(this, var2, "Create");
      this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(551646330)
         .add(this.m$$Et5tWpY7ul4M2TwGkzEOxzu95HTgiwousHBGev0AzaMKBIUFCbxsr2jnA8B4XpAMAkMq5gKBANBKXe07DHejOI710D4uRlrPQ);
   }

   public MioType0284(MioType1625 var1) {
      this.m$$Et5tWpY7ul4M2TwGkzEOxzu95HTgiwousHBGev0AzaMKBIUFCbxsr2jnA8B4XpAMAkMq5gKBANBKXe07DHejOI710D4uRlrPQ = new MioType0678(this, var1, "Edit");
      this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(551646330)
         .add(this.m$$Et5tWpY7ul4M2TwGkzEOxzu95HTgiwousHBGev0AzaMKBIUFCbxsr2jnA8B4XpAMAkMq5gKBANBKXe07DHejOI710D4uRlrPQ);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      DrawContext var1, MatrixStack var2, int var3, int var4, float var5
   ) {
      MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
      if (this.m$$W8vXhhtMtsre2nhtJnam5JzMHkURyJmmtZqaaZv6wi8oADqJDRxQF6n3GjqLQVyyyFIbvYk6pIuicjYV08vfRRtK7R2iiyxE0 != null) {
         var1.drawItemTooltip(
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer,
            this.m$$W8vXhhtMtsre2nhtJnam5JzMHkURyJmmtZqaaZv6wi8oADqJDRxQF6n3GjqLQVyyyFIbvYk6pIuicjYV08vfRRtK7R2iiyxE0,
            var3,
            var4
         );
      }

      this.m$$W8vXhhtMtsre2nhtJnam5JzMHkURyJmmtZqaaZv6wi8oADqJDRxQF6n3GjqLQVyyyFIbvYk6pIuicjYV08vfRRtK7R2iiyxE0 = null;
   }

   public void m$$ykdUT8P2mfEeQLYDwj2dDxr1vjOLl9OYnaeefJA0Za5Oy5YA5LCrQQ5o5japDTDBHtT5exUi9n9VhilreOPZAg7z5kXe1S1Nl(ItemStack var1, int var2) {
      this.m$$W8vXhhtMtsre2nhtJnam5JzMHkURyJmmtZqaaZv6wi8oADqJDRxQF6n3GjqLQVyyyFIbvYk6pIuicjYV08vfRRtK7R2iiyxE0 = var1;
   }
}
