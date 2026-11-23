package pulse.ui.clickgui.menu.configs;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.BottomFadeElement;
import pulse.ui.clickgui.common.ScrollElement;
import pulse.ui.clickgui.common.SearchElement;
import pulse.config.ConfigData;
import pulse.config.cloud.CloudConfigManager;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.game.ChatUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class ConfigsListPanel {
   private static final float a = 6.0F;
   private static final float b = -5.0F;
   private static final float c = 4.0F;
   private static final float d = 2.0F;
   private final List<ConfigEntry> e = new ArrayList<>();
   private final List<ConfigItemElement> f = new ArrayList<>();
   private final ScrollElement g;
   private final BottomFadeElement h;
   private final SearchElement i;
   private final ConfigContextMenu j;
   private final ConfigActivationModal k;
   private final ConfigKeyCreationModal l;
   private final ConfigKeyResultModal m;
   private String n = "";
   private List<ConfigItemElement> o = new ArrayList<>();
   private Consumer<ConfigEntry> p;
   private Consumer<ConfigEntry> q;
   private ConfigsListPanel.RenameCallback r;
   private Consumer<ConfigEntry> s;
   private float t;
   private float u;
   private float v;
   private float w;
   private ConfigEntry x;

   public ConfigsListPanel(SearchElement var1) {
      this.i = var1;
      this.i.a(this::d);
      this.g = new ScrollElement(2.0F, 20.0F);
      this.g.b(10.0F);
      this.g.a(ClickGuiColors.b);
      this.g.b(ClickGuiColors.d);
      this.h = new BottomFadeElement(25, 5.0F, 9.0F);
      this.j = new ConfigContextMenu();
      this.k = new ConfigActivationModal();
      this.l = new ConfigKeyCreationModal();
      this.m = new ConfigKeyResultModal();
      this.i();
   }

   private void i() {
      this.j.a((Consumer<ConfigContextMenu.MenuAction>)this::a);
      this.j.a(() -> this.x = null);
      this.k.a(var1 -> {
         CloudConfigManager var2 = CloudConfigManager.a();
         if (!var2.i()) {
            ChatUtils.a((Object) "Конфиги ещё загружаются...");
         } else {
            var2.c(var1, () -> {
               ChatUtils.a((Object) "Конфиг импортирован!");
               this.j();
            }, var1x -> ChatUtils.a((Object) this.a(var1x)));
         }
      });
      this.l.a((var1, var2) -> {
         CloudConfigManager var3 = CloudConfigManager.a();
         if (!var3.i()) {
            ChatUtils.a((Object) "Конфиги ещё загружаются...");
         } else {
            ConfigEntry var4 = this.l.d();
            if (var4 != null) {
               Object var5 = null;
               var3.a(var4.a(), var1, (Integer)var5, var2, var2x -> this.m.a(var2x, var4), var1x -> ChatUtils.a((Object) this.b(var1x)));
            }
         }
      });
   }

   private String a(String var1) {
      if (var1 == null) {
         return "Неизвестная ошибка";
      } else {
         switch (var1) {
            case "KEY_NOT_FOUND":
               return "Ключ не найден. Проверьте правильность ввода.";
            case "KEY_EXPIRED":
               return "Срок действия ключа истёк.";
            case "KEY_EXHAUSTED":
               return "Ключ уже использован максимальное количество раз.";
            case "key is required":
               return "Введите ключ для активации.";
            case "Internal error":
               return "Внутренняя ошибка сервера. Попробуйте позже.";
            case "Not connected":
               return "Нет подключения к серверу.";
            default:
               return "Ошибка активации: " + var1;
         }
      }
   }

   private String b(String var1) {
      if (var1 == null) {
         return "Неизвестная ошибка";
      } else {
         switch (var1) {
            case "KEY_LIMIT_REACHED":
               return "Достигнут лимит ключей (максимум 20). Удалите неиспользуемые ключи.";
            case "KEY_LIMIT_EXCEEDED":
               return "Невозможно создать столько ключей. Уменьшите количество или удалите старые ключи.";
            case "CONFIG_NOT_FOUND":
               return "Конфиг не найден. Сначала сохраните конфиг.";
            case "configName is required":
               return "Не указано имя конфига.";
            case "configData is required":
               return "Данные конфига отсутствуют. Сначала сохраните конфиг.";
            case "Internal error":
               return "Внутренняя ошибка сервера. Попробуйте позже.";
            case "Not connected":
               return "Нет подключения к серверу.";
            case "Not initialized":
               return "Система ещё не инициализирована. Подождите.";
            case "No key in response":
            case "No data in response":
               return "Сервер не вернул ключ. Попробуйте ещё раз.";
            default:
               return "Ошибка создания ключа: " + var1;
         }
      }
   }

   @Compile
   private void j() {
      CloudConfigManager manager = CloudConfigManager.a();
      if (manager.i()) {
         this.b();
         var service = manager.j();
         if (service != null) {
            String active = manager.g();
            var normal = service.f().iterator();
         while (normal.hasNext()) {
            var metadata = normal.next();
            java.time.LocalDateTime created = java.time.LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(metadata.g), java.time.ZoneId.systemDefault());
            ConfigEntry entry = new ConfigEntry(metadata.b, metadata.c, created);
            entry.a(metadata.b.equals(active));
            this.a(entry);
         }
         }
      }
   }

   private void a(ConfigContextMenu.MenuAction var1) {
      if (this.x != null) {
         boolean var2 = this.x.e();
         switch (var1) {
            case a:
               if (this.x.f()) {
                  this.d(this.x);
               }
               break;
            case b:
               this.l.a(this.x);
               break;
            case c:
               if (var2) {
                  return;
               }

               for (ConfigItemElement var4 : this.f) {
                  if (var4.a() == this.x) {
                     var4.b();
                     return;
                  }
               }
               break;
            case d:
               if (var2) {
                  return;
               }

               this.b(this.x);
         }
      }
   }

   @Compile
   public void a(ConfigEntry var1) {
      ConfigItemElement item = new ConfigItemElement(var1);
      if (var1.f()) {
         item.c(new ConfigsListPanel$$Lambda$4(this));
         this.e.add(var1);
         this.f.add(item);
      } else {
         item.a(new ConfigsListPanel$$Lambda$1(this));
         item.b(new ConfigsListPanel$$Lambda$2(this));
         item.b(new ConfigsListPanel$$Lambda$3(this, var1));
         int index = 0;
         while (index < this.e.size() && !this.e.get(index).f()) {
            index++;
         }
         this.e.add(index, var1);
         this.f.add(index, item);
      }
      this.k();
   }

   @Compile
   public void c(ConfigEntry var1) {
      if (var1.f()) {
         return;
      }
      for (ConfigEntry entry : this.e) {
         entry.a(false);
      }
      var1.a(true);
      if (this.p != null) {
         this.p.accept(var1);
      }
   }

   @Compile
   public void b(ConfigEntry var1) {
      int index = this.e.indexOf(var1);
      if (index < 0) {
         return;
      }
      this.e.remove(index);
      this.f.remove(index);
      this.k();
      float viewportHeight = (this.w - (-5.0F)) - 4.0F;
      float contentHeight = this.l();
      if (contentHeight <= viewportHeight) {
         this.g.e();
      } else {
         this.g.b(contentHeight, viewportHeight);
      }
      if (this.q != null) {
         this.q.accept(var1);
      }
   }

   @Compile
   public void d(ConfigEntry var1) {
      if (var1.f()) {
         CloudConfigManager manager = CloudConfigManager.a();
         if (manager.i()) {
            manager.a(var1.g(), value -> ConfigsListPanel.a(manager, var1, value), this::e);
         } else {
            ChatUtils.a((Object) "Сервис конфигов ещё не инициализирован.");
         }
      }
   }

   private String c(String var1) {
      if (var1 == null) {
         return "Не удалось применить премиум конфиг.";
      } else {
         switch (var1) {
            case "Not connected":
               return "Нет соединения с сервером. Проверьте интернет-подключение.";
            case "Not initialized":
               return "Сервис конфигов ещё не инициализирован. Попробуйте позже.";
            case "NOT_FOUND":
               return "Премиум конфиг не найден.";
            case "NOT_PURCHASED":
               return "Вы не приобрели этот конфиг.";
            case "APPLY_FAILED":
               return "Не удалось применить конфиг. Попробуйте позже.";
            case "No response":
               return "Сервер не отвечает. Попробуйте позже.";
            default:
               return !var1.contains("timeout") && !var1.contains("Timeout")
                  ? "Не удалось применить премиум конфиг: " + var1
                  : "Превышено время ожидания. Проверьте интернет-подключение.";
         }
      }
   }

   public List<ConfigEntry> a() {
      return this.e;
   }

   @Compile
   public void b() {
      this.e.clear();
      this.f.clear();
      this.o.clear();
      this.g.e();
   }

   @Compile
   public void c() {
      int remaining = this.e.size();
      List<ConfigEntry> entries = this.e;
      List<ConfigItemElement> elements = this.f;
      while (--remaining >= 0) {
         if (entries.get(remaining).f()) {
            entries.remove(remaining);
            elements.remove(remaining);
         }
      }
      this.k();
   }

   public void a(Consumer<ConfigEntry> var1) {
      this.p = var1;
   }

   public void b(Consumer<ConfigEntry> var1) {
      this.q = var1;
   }

   public void a(ConfigsListPanel.RenameCallback var1) {
      this.r = var1;
   }

   public void c(Consumer<ConfigEntry> var1) {
      this.s = var1;
   }

   private void d(String var1) {
      this.n = var1.toLowerCase().trim();
      this.k();
      this.g.e();
   }

   private void k() {
      if (this.n.isEmpty()) {
         this.o = new ArrayList<>(this.f);
      } else {
         this.o = this.f
            .stream()
            .filter(var1 -> var1.a().a().toLowerCase().contains(this.n) || var1.a().b().toLowerCase().contains(this.n))
            .collect(Collectors.toList());
      }
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9) {
      this.t = var3;
      this.u = var4;
      this.v = var5;
      this.w = var6;
      this.g.a();
      if (this.o.isEmpty()) {
         this.a(var1, var2, var3, var4, var5, var6);
      } else {
         float var10 = var4 + -5.0F;
         float var11 = var6 - -5.0F - 4.0F;
         float var12 = this.l();
         boolean var13 = var12 > var11;
         if (!var13) {
            this.g.e();
         }

         byte var14 = 4;
         var2.a().a(var3, var4 + var14 - 6.0F, var5, var6 - var14 * 2 + 6.0F, var1);
         float var15 = var10 - this.g.b();

         for (ConfigItemElement var17 : this.o) {
            float var18 = var15 + 4.0F;
            if (var18 + 36.5F >= var10 && var18 <= var10 + var11) {
               var17.a(var1, var2, var3 + 1.0F, var18, var5 - 2.0F, var7, var8, var9);
            }

            var15 += 42.5F;
         }

         var2.a().a(var1);
         if (var13) {
            float var19 = var3 + var5 + 18.0F;
            this.g.a(var1, var2, var19, var10, var11, var12, var11, var7, var8, false);
         }

         this.h.a(var1, var2, var3, var4 + 1.5F, var5, var6, var9);
      }
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6) {
      this.j.a(var1, var2, var5, var6);
      this.k.a(var1, var2, var3, var4, var5, var6);
      this.l.a(var1, var2, var3, var4, var5, var6);
      this.m.a(var1, var2, var3, var4, var5, var6);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6) {
      FontRenderer var7 = Fonts.b[14];
      String var8 = this.e.isEmpty() ? "У тебя пока-что нету конфигов :(" : "Ничего не найдено";
      float var9 = var7.a(var8);
      float var10 = var3 + (var5 - var9) / 2.0F;
      float var11 = var4 + var6 / 2.0F - var7.b(var8) / 2.0F;
      var7.a(var8, var10, var11, ClickGuiColors.b, var1);
   }

   private float l() {
      return this.o.isEmpty() ? 0.0F : this.o.size() * 42.5F - 6.0F;
   }

   public boolean a(float var1, float var2, float var3, float var4, int var5, int var6) {
      if (this.m.b()) {
         return this.m.a(this.v + 100.0F, this.w + 100.0F, var5, var6);
      } else if (this.k.c()) {
         return this.k.a(this.v + 100.0F, this.w + 100.0F, var5, var6);
      } else if (this.l.b()) {
         return this.l.a(this.v + 100.0F, this.w + 100.0F, var5, var6);
      } else if (this.j.b() && this.j.a(var5, var6)) {
         return true;
      } else {
         float var7 = var2 + -5.0F;
         float var8 = var4 - -5.0F - 4.0F;
         float var9 = this.l();
         if (var9 > var8) {
            float var10 = var1 + var3 + 18.0F;
            if (this.g.a(var10, var7, var8, var9, var8, var5, var6)) {
               return true;
            }
         }

         if (MouseUtil.a(var1, var2, var3, var4, (double)var5, (double)var6)) {
            float var14 = var7 - this.g.b();

            for (ConfigItemElement var12 : this.o) {
               float var13 = var14 + 4.0F;
               if (var12.a(var1 + 1.0F, var13, var3 - 2.0F, var5, var6)) {
                  return true;
               }

               var14 += 42.5F;
            }
         }

         return false;
      }
   }

   public void a(int var1, int var2) {
      this.g.d();
      if (this.m.b()) {
         this.m.a(var1, var2);
      }
   }

   public void a(int var1, int var2, double var3, double var5) {
      if (this.m.b()) {
         this.m.a(var1, var2, var3, var5);
      } else {
         if (this.g.c()) {
            float var7 = this.w - -5.0F - 4.0F;
            float var8 = this.l();
            this.g.a(var2, var8, var7);
         }
      }
   }

   public void a(float var1, int var2, int var3) {
      if (this.m.b()) {
         this.m.a(var1, var2, var3);
      } else if (!this.j.b() && !this.k.c() && !this.l.b() && !this.m()) {
         if (MouseUtil.a(this.t, this.u, this.v, this.w, (double)var2, (double)var3)) {
            float var4 = this.w - -5.0F - 4.0F;
            float var5 = this.l();
            this.g.a(var1, var5, var4);
         }
      }
   }

   public boolean a(int var1, int var2, int var3) {
      for (ConfigItemElement var5 : this.o) {
         if (var5.d()) {
            return var5.a(var1, var2, var3);
         }
      }

      if (this.m.b()) {
         return this.m.a(var1, var2, var3);
      } else if (this.k.c()) {
         return this.k.a(var1, var2, var3);
      } else {
         return this.l.b() ? this.l.a(var1, var2, var3) : false;
      }
   }

   public boolean a(char var1, int var2) {
      for (ConfigItemElement var4 : this.o) {
         if (var4.d()) {
            return var4.a(var1, var2);
         }
      }

      if (this.m.b()) {
         return this.m.a(var1, var2);
      } else if (this.k.c()) {
         return this.k.a(var1, var2);
      } else {
         return this.l.b() ? this.l.a(var1, var2) : false;
      }
   }

   public boolean d() {
      return this.k.e() || this.l.e() || this.m.d() || this.m();
   }

   public boolean e() {
      return this.j.b() || this.k.c() || this.l.b() || this.m.b();
   }

   private boolean m() {
      for (ConfigItemElement var2 : this.o) {
         if (var2.d()) {
            return true;
         }
      }

      return false;
   }

   public boolean f() {
      return this.e.isEmpty();
   }

   public void g() {
      this.k.a();
   }

   public void h() {
      if (this.j.b()) {
         this.j.a();
      }

      if (this.k.c()) {
         this.k.b();
      }

      if (this.l.b()) {
         this.l.a();
      }

      if (this.m.b()) {
         this.m.a();
      }

      for (ConfigItemElement var2 : this.o) {
         if (var2.d()) {
            var2.a(false);
         }
      }
   }

   public void e(String var1) {
      ChatUtils.a((Object) this.c(var1));
   }

   public static void a(CloudConfigManager var0, ConfigEntry var1, ConfigData var2) {
      var0.a(var2);
      var0.e();
      ChatUtils.a((Object) "Премиум конфиг \"" + var1.a() + "\" применён к активному конфигу.");
   }

   public void a(ConfigEntry var1, String var2, String var3) {
      boolean var4 = this.e.stream().anyMatch(var2x -> var2x != var1 && var2x.a().equalsIgnoreCase(var3));
      if (var4) {
         var1.a(var2);
      } else {
         if (this.r != null) {
            this.r.onRenamed(var1, var2, var3);
         }
      }
   }

   public void a(ConfigEntry var1, Float[] var2) {
      this.x = var1;
      this.j.a(var2[0], var2[1], var2[2], var1);
   }

   static {
      NativeMethodLookup.lookup(ConfigsListPanel.class, 10);
   }

   @FunctionalInterface
   @Environment(EnvType.CLIENT)
   public interface RenameCallback {
      void onRenamed(ConfigEntry var1, String var2, String var3);
   }
}
