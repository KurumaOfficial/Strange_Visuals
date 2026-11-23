package pulse.ui.clickgui.menu.markers;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.ClickGuiScreen;
import pulse.ui.clickgui.Menu;
import pulse.ui.clickgui.MenuType;
import pulse.ui.clickgui.common.BottomFadeElement;
import pulse.ui.clickgui.common.TabsElement;
import pulse.ui.clickgui.common.ToggleListElement;
import pulse.ui.clickgui.common.provider.TabsProvider;
import pulse.ui.clickgui.common.provider.ToggleEntry;
import pulse.ui.clickgui.common.provider.ToggleListProvider;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class MarkersMenu implements TabsProvider, Menu {
   private static final String[] a = new String[]{"Метки", "Настройки"};
   private static final float b = 48.0F;
   private static final float c = 19.0F;
   private static final float d = 5.0F;
   private int e = 0;
   private final TabsElement f;
   private final MarkersMenu.SettingsContent g;
   private final BottomFadeElement h;
   private final MarkerListPanel i;
   private final MarkerEditorPanel j;
   private int k;
   private int l;
   private boolean m = false;

   public MarkersMenu() {
      this.f = new TabsElement(this);
      this.g = new MarkersMenu.SettingsContent();
      this.h = new BottomFadeElement(25, 10.0F, 7.5F);
      this.i = new MarkerListPanel();
      this.j = new MarkerEditorPanel();
      this.i.a(var1 -> this.j.a(var1));
      this.i.b(var1 -> this.j.a(var1));
      this.j.a(var1 -> {
         MarkerEntry var2 = this.i.b(var1);
         if (var2 != null) {
            this.i.c(var2);
            this.j.a(var2);
         } else {
            this.j.a((MarkerEntry)null);
         }
      });
   }

   private void g() {
      if (!this.m && !this.i.g()) {
         MarkerEntry var1 = this.i.d();
         if (var1 != null) {
            this.i.c(var1);
            this.j.a(var1);
         }

         this.m = true;
      }
   }

   @Override
   public String[] c() {
      return a;
   }

   @Override
   public int d() {
      return this.e;
   }

   @Override
   public void a(int var1) {
      if (var1 >= 0 && var1 < a.length && this.e != var1) {
         this.e = var1;
         if (var1 == 1) {
            this.g.a();
         } else {
            this.g.c();
         }

         this.j.c();
      }
   }

   public void e() {
      this.j.c();
   }

   public void f() {
      this.g.c();
   }

   public void a(MatrixStack var1, Render var2, int var3, int var4) {
      if (this.e == 1) {
         this.g.a(var1, var2, var3, var4);
      }
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6) {
      this.k = var5;
      this.l = var6;
      this.g();
      this.f.a(var1, var2, var3, var4, var5, var6);
      if (this.e == 0) {
         this.b(var1, var2, var3, var4, var5, var6);
      } else {
         this.g.a(var1, var2, var3, var4, var5, var6);
         this.h.a(var1, var2, var3, var4, var5, var6);
      }
   }

   private void b(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6) {
      float var7 = ClickGuiScreen.e();
      float var8 = ClickGuiScreen.f();
      float var9 = var4 + 48.0F;
      float var10 = var8 - 48.0F - 9.5F;
      float var11 = var3 + 19.0F;
      float var13 = var10 - 5.0F;
      this.i.a(var1, var2, var11, var9 + 7.0F, var13 - 7.0F, var5, var6, 1.0F);
      float var14 = var11 + 115.5F + 5.0F;
      float var15 = var7 - 38.0F - 115.5F - 5.0F;
      if (this.i.g()) {
         this.a(var1, var2, var14, var9, var15, var13);
      } else if (this.j.a() == null) {
         this.b(var1, var2, var14, var9, var15, var13);
      } else {
         this.j.a(var1, var2, var14, var9, var15, var13, var5, var6, 1.0F);
      }

      this.j.a(var1, var2, var5, var6, 1.0F);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6) {
      FontRenderer var7 = Fonts.b[24];
      FontRenderer var8 = Fonts.a[15];
      String var9 = "У тебя пока-что нету меток :(";
      String var10 = "Нажми на плюсик, и добавь новую метку";
      float var11 = var7.a(var9);
      float var12 = var8.a(var10);
      float var13 = var3 + (var5 - var11) / 2.0F;
      float var14 = var4 + var6 / 2.0F - 20.0F;
      float var15 = var3 + (var5 - var12) / 2.0F;
      float var16 = var14 + 15.0F;
      var7.a(var9, var13, var14, ClickGuiColors.a, var1);
      var8.a(var10, var15, var16, ClickGuiColors.b, var1);
   }

   private void b(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6) {
      FontRenderer var7 = Fonts.b[24];
      FontRenderer var8 = Fonts.a[15];
      String var9 = "Выбери метку";
      String var10 = "Чтобы настроить метку, просто выбери одну из уже созданных";
      float var11 = var7.a(var9);
      float var12 = var8.a(var10);
      float var13 = var3 + (var5 - var11) / 2.0F;
      float var14 = var4 + var6 / 2.0F - 20.0F;
      float var15 = var3 + (var5 - var12) / 2.0F;
      float var16 = var14 + 15.0F;
      var7.a(var9, var13, var14, ClickGuiColors.a, var1);
      var8.a(var10, var15, var16, ClickGuiColors.b, var1);
   }

   @Override
   public void a(float var1, float var2, int var3, int var4) {
      this.f.a(var1, var2, var3, var4);
      if (this.e == 0) {
         float var5 = ClickGuiScreen.e();
         float var6 = ClickGuiScreen.f();
         float var7 = var2 + 48.0F;
         float var8 = var6 - 48.0F - 9.5F;
         float var10 = var8 - 5.0F;
         float var11 = var1 + 19.0F;
         float var12 = var11 + 115.5F + 5.0F;
         float var13 = var5 - 38.0F - 115.5F - 5.0F;
         if (this.j.a() != null && this.j.a(var12, var7, var13, var10, var3, var4)) {
            return;
         }

         if (this.i.a(var11, var7 + 7.0F, var10 - 7.0F, var3, var4)) {
            return;
         }
      } else {
         this.g.a(var1, var2, var3, var4);
      }
   }

   @Override
   public void b(float var1, float var2, int var3, int var4) {
      if (this.e == 0) {
         if (this.j.a(var3, var4)) {
            return;
         }
      } else {
         this.g.b(var1, var2, var3, var4);
      }
   }

   @Override
   public void c(float var1, float var2, int var3, int var4) {
      if (this.e == 0) {
         this.i.a(var3, var4);
         this.j.b(var3, var4);
      } else {
         this.g.c(var1, var2, var3, var4);
      }
   }

   @Override
   public void a(float var1, float var2, int var3, int var4, double var5, double var7) {
      if (this.e == 0) {
         this.i.a(var3, var4, var5, var7);
         this.j.a(var3, var4, var5, var7);
      } else {
         this.g.a(var1, var2, var3, var4, var5, var7);
      }
   }

   @Override
   public void a(float var1) {
      if (this.e == 0) {
         this.i.a(var1, this.k, this.l);
      } else {
         this.g.a(var1);
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      if (this.e == 0) {
         if (this.i.a(var1, var2, var3)) {
            return true;
         }

         if (this.j.a(var1, var2, var3)) {
            return true;
         }
      } else if (this.g.a(var1, var2, var3)) {
         return true;
      }

      return false;
   }

   @Override
   public boolean b() {
      return this.e != 0 ? this.g.b() : this.i.f() || this.j.d();
   }

   public boolean a(char var1, int var2) {
      if (this.e == 0) {
         if (this.i.a(var1, var2)) {
            return true;
         }

         if (this.j.a(var1, var2)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public MenuType a() {
      return MenuType.b;
   }

   @Environment(EnvType.CLIENT)
   private static class MarkerSettingToggleEntry implements ToggleEntry {
      private final String a;
      private final Supplier<Boolean> b;
      private final Consumer<Boolean> c;

      public MarkerSettingToggleEntry(String var1, Supplier<Boolean> var2, Consumer<Boolean> var3) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
      }

      @Override
      public String a() {
         return this.a;
      }

      @Override
      public boolean b() {
         return this.b.get();
      }

      @Override
      public void a(boolean var1) {
         this.c.accept(var1);
      }

      @Override
      public boolean d() {
         return false;
      }
   }

   @Environment(EnvType.CLIENT)
   private static class MysteriousBeaconToggleEntry implements ToggleEntry {
      @Override
      public String a() {
         return "Загадочный маяк";
      }

      @Override
      public boolean b() {
         return MarkerSettings.i();
      }

      @Override
      public void a(boolean var1) {
         MarkerSettings.g(var1);
      }

      @Override
      public boolean d() {
         return false;
      }

      @Override
      public boolean c() {
         return MarkerSettings.h();
      }
   }

   @Environment(EnvType.CLIENT)
   private static class QuickMarkerToggleEntry implements ToggleEntry {
      @Override
      public String a() {
         return "Быстрая метка";
      }

      @Override
      public boolean b() {
         return MarkerSettings.e();
      }

      @Override
      public void a(boolean var1) {
         MarkerSettings.d(var1);
      }

      @Override
      public boolean d() {
         return true;
      }

      @Override
      public int f() {
         return MarkerSettings.f();
      }

      @Override
      public void a(int var1) {
         MarkerSettings.b(var1);
      }

      @Override
      public boolean h() {
         return false;
      }
   }

   @Environment(EnvType.CLIENT)
   private static class SettingsContent implements ToggleListProvider {
      private final List<ToggleEntry> a = new ArrayList<>();
      private final ToggleListElement b;

      public SettingsContent() {
         this.a.add(new MarkersMenu.QuickMarkerToggleEntry());
         this.a.add(new MarkersMenu.MarkerSettingToggleEntry("Метка смерти", MarkerSettings::g, MarkerSettings::e));
         this.a.add(new MarkersMenu.MarkerSettingToggleEntry("Авто метки, события", MarkerSettings::h, MarkerSettings::f));
         this.a.add(new MarkersMenu.MysteriousBeaconToggleEntry());
         this.b = new ToggleListElement(this);
      }

      @Override
      public List<? extends ToggleEntry> e() {
         return this.a.stream().filter(ToggleEntry::c).collect(Collectors.toList());
      }

      @Override
      public int f() {
         return 1;
      }

      public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6) {
         this.b.a(var1, var2, var3, var4, var5, var6);
      }

      public void a(MatrixStack var1, Render var2, int var3, int var4) {
         this.b.a(var1, var2, var3, var4);
      }

      public void a(float var1, float var2, int var3, int var4) {
         this.b.a(var1, var2, var3, var4);
      }

      public void b(float var1, float var2, int var3, int var4) {
         this.b.b(var1, var2, var3, var4);
      }

      public void c(float var1, float var2, int var3, int var4) {
         this.b.c(var1, var2, var3, var4);
      }

      public void a(float var1, float var2, int var3, int var4, double var5, double var7) {
         this.b.a(var1, var2, var3, var4, var5, var7);
      }

      public void a(float var1) {
         this.b.a(var1);
      }

      public void a() {
         this.b.d();
      }

      public boolean a(int var1, int var2, int var3) {
         return this.b.a(var1, var2, var3);
      }

      public boolean b() {
         return this.b.c();
      }

      public void c() {
         this.b.g();
      }
   }
}
