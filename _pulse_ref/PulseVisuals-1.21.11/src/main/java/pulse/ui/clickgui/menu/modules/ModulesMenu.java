package pulse.ui.clickgui.menu.modules;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.ui.clickgui.ClickGuiScreen;
import pulse.ui.clickgui.Menu;
import pulse.ui.clickgui.MenuType;
import pulse.ui.clickgui.common.BottomFadeElement;
import pulse.ui.clickgui.common.ClientColorElement;
import pulse.ui.clickgui.common.ModuleSettingsPanel;
import pulse.ui.clickgui.common.SearchElement;
import pulse.ui.clickgui.common.TabsElement;
import pulse.ui.clickgui.common.ToggleListElement;
import pulse.ui.clickgui.common.provider.TabsProvider;
import pulse.ui.clickgui.common.provider.ToggleEntry;
import pulse.ui.clickgui.common.provider.ToggleListProvider;
import pulse.core.handler.HandlerRegistry;
import pulse.features.modules.Category;
import pulse.features.modules.Module;
import pulse.features.modules.ModuleRegistry;
import pulse.utils.render.Render;

@Environment(EnvType.CLIENT)
public class ModulesMenu implements TabsProvider, ToggleListProvider, Menu {
   private static final String[] a = new String[]{"Visuals", "HUD", "Utilities"};
   private static final Category[] b = new Category[]{Category.VISUALS, Category.HUD, Category.UTILITIES};
   private static final float c = 117.5F;
   private static final float d = 15.0F;
   private static final float e = 19.0F;
   private static final float f = 19.0F;
   private static final float g = 15.0F;
   private static final float h = 4.0F;
   private int i = 0;
   private final Map<Category, List<ModulesMenu.ModuleToggleEntry>> j;
   private final List<ModulesMenu.ModuleToggleEntry> k;
   private final TabsElement l;
   private final ToggleListElement m;
   private final BottomFadeElement n;
   private final SearchElement o;
   private final ClientColorElement p;
   private String q = "";
   private List<ModulesMenu.ModuleToggleEntry> r;
   private boolean s = false;
   private static final long t = 300L;
   private List<? extends ToggleEntry> u;
   private long v;
   private int w = -1;
   private boolean x;
   private String y = "";

   private void s() {
      this.v = 0L;
   }

   public ModulesMenu() {
      this.j = new HashMap<>();
      this.k = new ArrayList<>();

      for (Category var4 : Category.values()) {
         ArrayList<ModuleToggleEntry> var5 = new ArrayList<>();

         for (Module var7 : ModuleRegistry.a(var4)) {
            var5.add(new ModulesMenu.ModuleToggleEntry(var7));
         }

         var5.sort(Comparator.comparing(var0 -> var0.a().toLowerCase()));
         this.j.put(var4, var5);
         this.k.addAll(var5);
      }

      this.k.sort(Comparator.comparing(var0 -> var0.a().toLowerCase()));
      this.r = new ArrayList<>();
      this.l = new TabsElement(this);
      this.m = new ToggleListElement(this);
      this.n = new BottomFadeElement();
      this.n.c(0.5F);
      this.o = new SearchElement(117.5F, 15.0F);
      this.o.a(this::a);
      this.p = new ClientColorElement();
      this.p.a(var1 -> this.t());
   }

   private void t() {
      this.m.a(ModuleRegistry.aw);
   }

   private void a(String var1) {
      this.q = var1.toLowerCase().trim();
      this.s = !this.q.isEmpty();
      this.s();
      if (this.s) {
         this.r = this.k
            .stream()
            .filter(var1x -> this.a(var1x.a(), this.q))
            .sorted(Comparator.comparing(var0 -> var0.a().toLowerCase()))
            .collect(Collectors.toList());
         this.m.d();
      } else {
         this.r.clear();
      }
   }

   private boolean a(String var1, String var2) {
      String var3 = var1.toLowerCase();
      if (var3.contains(var2)) {
         return true;
      } else {
         String var4 = var3.replace(" ", "");
         String var5 = var2.replace(" ", "");
         return var4.contains(var5) ? true : this.b(var3, var2);
      }
   }

   private boolean b(String var1, String var2) {
      String[] var3 = var1.split(" ");
      StringBuilder var4 = new StringBuilder();

      for (String var8 : var3) {
         if (!var8.isEmpty()) {
            var4.append(var8.charAt(0));
         }
      }

      return var4.toString().contains(var2.replace(" ", ""));
   }

   public Category g() {
      return b[this.i];
   }

   public void a(Category var1) {
      for (int var2 = 0; var2 < b.length; var2++) {
         if (b[var2] == var1) {
            if (this.i != var2) {
               this.i = var2;
               this.m.d();
               this.s();
            }
            break;
         }
      }
   }

   @Override
   public String[] c() {
      return a;
   }

   @Override
   public int d() {
      return this.i;
   }

   @Override
   public void a(int var1) {
      if (var1 >= 0 && var1 < b.length && this.i != var1) {
         this.i = var1;
         this.m.d();
         this.s();
      }
   }

   @Override
   public List<? extends ToggleEntry> e() {
      long var1 = System.currentTimeMillis();
      if (this.u != null && this.w == this.i && this.x == this.s && this.y.equals(this.q) && var1 - this.v < 300L) {
         return this.u;
      } else {
         List<ModuleToggleEntry> var3;
         if (this.s) {
            var3 = this.r;
         } else {
            var3 = this.j.get(this.g());
         }

         this.u = var3.stream().filter(var0 -> HandlerRegistry.a.a(var0.e().g())).collect(Collectors.toList());
         this.v = var1;
         this.w = this.i;
         this.x = this.s;
         this.y = this.q;
         return this.u;
      }
   }

   @Override
   public int f() {
      return 2;
   }

   public List<ModuleSettingsPanel> h() {
      return this.m.a();
   }

   public boolean i() {
      for (ModuleSettingsPanel var3 : this.m.a()) {
         if (!var3.f()) {
            return true;
         }
      }

      return false;
   }

   public boolean j() {
      return this.m.j();
   }

   public void a(MatrixStack var1, Render var2) {
      this.m.a(var1, var2);
   }

   public void a(MatrixStack var1, Render var2, int var3, int var4) {
      this.m.a(var1, var2, var3, var4);
   }

   public void k() {
      this.m.e();
   }

   public void l() {
      this.m.f();
   }

   public void m() {
      this.m.g();
   }

   public void n() {
      this.m.h();
   }

   public void o() {
      this.m.i();
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6) {
      this.m.b();
      this.l.a(var1, var2, var3, var4, var5, var6);
      float var7 = ClickGuiScreen.e();
      float var8 = var3 + var7 - 19.0F - 15.0F;
      float var9 = var8 - 4.0F - 117.5F;
      float var10 = var4 + 19.0F - 3.0F;
      this.o.a(var1, var2, var9, var10, 117.5F, 15.0F, var5, var6);
      this.p.a(var1, var2, var8, var10, 15.0F, var5, var6);
      this.m.a(var1, var2, var3, var4, var5, var6);
      this.n.a(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void a(float var1, float var2, int var3, int var4) {
      this.m.b();
      if (!this.o.a(var3, var4)) {
         if (!this.p.a(var3, var4)) {
            if (!this.m.j() && !this.o.c()) {
               this.l.a(var1, var2, var3, var4);
            }

            this.m.a(var1, var2, var3, var4);
         }
      }
   }

   @Override
   public void b(float var1, float var2, int var3, int var4) {
      this.m.b(var1, var2, var3, var4);
   }

   @Override
   public void c(float var1, float var2, int var3, int var4) {
      this.m.c(var1, var2, var3, var4);
   }

   @Override
   public void a(float var1, float var2, int var3, int var4, double var5, double var7) {
      this.m.a(var1, var2, var3, var4, var5, var7);
   }

   @Override
   public void a(float var1) {
      this.m.a(var1);
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      return this.o.c() && this.o.a(var1, var2, var3) ? true : this.m.a(var1, var2, var3);
   }

   @Override
   public boolean b() {
      return this.o.c() || this.m.c();
   }

   public boolean a(char var1, int var2) {
      return this.o.c() ? this.o.a(var1, var2) : this.m.a(var1, var2);
   }

   public boolean p() {
      return this.o.c();
   }

   public String q() {
      return this.q;
   }

   public boolean r() {
      return this.s;
   }

   @Override
   public MenuType a() {
      return MenuType.a;
   }

   @Environment(EnvType.CLIENT)
   public static class ModuleToggleEntry implements ToggleEntry {
      private final Module a;

      public ModuleToggleEntry(Module var1) {
         this.a = var1;
      }

      @Override
      public String a() {
         return this.a.g();
      }

      @Override
      public boolean b() {
         return this.a.k();
      }

      @Override
      public void a(boolean var1) {
         this.a.b(var1);
      }

      public Category i() {
         return this.a.i();
      }

      @Override
      public Module e() {
         return this.a;
      }
   }
}
