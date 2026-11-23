package pulse.ui.clickgui.menu.configs;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import java.time.LocalDateTime;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.ClickGuiScreen;
import pulse.ui.clickgui.Menu;
import pulse.ui.clickgui.MenuType;
import pulse.ui.clickgui.common.BottomFadeElement;
import pulse.ui.clickgui.common.OverlayElement;
import pulse.ui.clickgui.common.SearchElement;
import pulse.ui.clickgui.common.TabsElement;
import pulse.ui.clickgui.common.provider.TabsProvider;
import pulse.config.cloud.CloudConfigManager;
import pulse.config.cloud.CloudConfigService;
import pulse.core.api.IMinecraft;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.game.ChatUtils;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class ConfigsMenu implements TabsProvider, Menu {
   private static final String[] a = new String[]{"Конфигурации"};
   private static final float b = 19.0F;
   private static final float c = 48.0F;
   private static final float d = 117.5F;
   private static final float e = 15.0F;
   private static final float f = 8.0F;
   private static final float g = 8.0F;
   private int h = 0;
   private int i;
   private int j;
   private final TabsElement k;
   private final SearchElement l;
   private final ConfigsListPanel m;
   private final BottomFadeElement n;
   private final Animation o = new Animation();
   private final Animation p = new Animation();
   private final Animation q = new Animation();
   private boolean r = false;
   private boolean s = false;
   private boolean t = false;

   public ConfigsMenu() {
      this.k = new TabsElement(this);
      this.l = new SearchElement(117.5F, 15.0F);
      this.m = new ConfigsListPanel(this.l);
      this.n = new BottomFadeElement(25, 10.0F, 7.5F);
      this.j();
   }

   @Compile
   private void h() {
      CloudConfigManager manager = CloudConfigManager.a();
      if (manager.i()) {
         this.m.c();
         var premium = manager.k().iterator();
         ConfigsListPanel panel = this.m;
         while (premium.hasNext()) {
            var metadata = premium.next();
            java.time.LocalDateTime purchased = java.time.LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(metadata.g), java.time.ZoneId.systemDefault());
            ConfigEntry entry = new ConfigEntry(metadata.a, metadata.c, metadata.b, metadata.d, purchased);
            panel.a(entry);
         }
         ChatUtils.a((Object) "Список премиум конфигов обновлён!");
      }
   }

   public void e() {
      this.m.b();
      this.i();
      CloudConfigManager var1 = CloudConfigManager.a();
      CloudConfigService var2 = var1.j();
      if (var2 != null) {
         var2.a(this::h);
      }
   }

   @Compile
   private void i() {
      CloudConfigManager manager = CloudConfigManager.a();
      if (manager.i()) {
         var service = manager.j();
         if (service != null) {
            String active = manager.g();
            var normal = service.f().iterator();
            ConfigsListPanel panel = this.m;
         while (normal.hasNext()) {
            var metadata = normal.next();
            java.time.LocalDateTime created = java.time.LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(metadata.g), java.time.ZoneId.systemDefault());
            ConfigEntry entry = new ConfigEntry(metadata.b, metadata.c, created);
            entry.a(metadata.b.equals(active));
            panel.a(entry);
         }
            var premium = manager.k().iterator();
            panel = this.m;
         while (premium.hasNext()) {
            var metadata = premium.next();
            java.time.LocalDateTime purchased = java.time.LocalDateTime.ofInstant(java.time.Instant.ofEpochMilli(metadata.g), java.time.ZoneId.systemDefault());
            ConfigEntry entry = new ConfigEntry(metadata.a, metadata.c, metadata.b, metadata.d, purchased);
            panel.a(entry);
         }
         }
      }
   }

   private void j() {
      this.m.a(var1 -> {
         CloudConfigManager var2 = CloudConfigManager.a();
         if (!var2.i()) {
            ChatUtils.a((Object) "Конфиги ещё загружаются...");
         } else {
            var2.a(var1.a(), () -> {
               for (ConfigEntry var3 : this.m.a()) {
                  var3.a(var3.a().equals(var1.a()));
               }
            }, var1x -> ChatUtils.a((Object) this.a(var1x)));
         }
      });
      this.m.b(var1 -> {
         CloudConfigManager var2 = CloudConfigManager.a();
         if (!var2.i()) {
            ChatUtils.a((Object) "Конфиги ещё загружаются...");
         } else {
            var2.b(var1.a(), () -> {}, var1x -> {
               ChatUtils.a((Object) this.b(var1x));
               this.e();
            });
         }
      });
      this.m.a((var1, var2, var3) -> {
         CloudConfigManager var4 = CloudConfigManager.a();
         if (!var4.i()) {
            var1.a(var2);
            ChatUtils.a((Object) "Конфиги ещё загружаются...");
         } else {
            var4.a(var2, var3, () -> {}, var3x -> {
               var1.a(var2);
               ChatUtils.a((Object) this.c(var3x));
            });
         }
      });
   }

   @Override
   public String[] c() {
      return a;
   }

   @Override
   public int d() {
      return this.h;
   }

   @Override
   public void a(int var1) {
      if (var1 >= 0 && var1 < a.length && this.h != var1) {
         this.h = var1;
      }
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6) {
      this.i = var5;
      this.j = var6;
      this.k.a(var1, var2, var3, var4, var5, var6);
      this.o.a();
      this.p.a();
      this.q.a();
      float var7 = ClickGuiScreen.e();
      float var8 = ClickGuiScreen.f();
      float var9 = var3 + var7 - 19.0F - 117.5F;
      float var10 = var4 + 19.0F - 3.0F;
      float var11 = var9 - 8.0F - 8.0F;
      float var12 = var4 + 19.0F + 3.5F - 3.0F;
      boolean var13 = OverlayElement.a().b() || this.m.e();
      boolean var14 = !var13 && MouseUtil.a(var11 - 16.0F - 16.0F, var12, 8.0F, 8.0F, (double)var5, (double)var6);
      boolean var15 = !var13 && MouseUtil.a(var11 - 8.0F - 8.0F, var12, 8.0F, 8.0F, (double)var5, (double)var6);
      boolean var16 = !var13 && MouseUtil.a(var11, var12, 8.0F, 8.0F, (double)var5, (double)var6);
      this.a(this.o, var14, this.r, var13);
      this.r = !var13 && var14;
      this.a(this.p, var15, this.s, var13);
      this.s = !var13 && var15;
      this.a(this.q, var16, this.t, var13);
      this.t = !var13 && var16;
      this.a(var1, var2, var11 - 16.0F - 16.0F, var12, 8.0F, (float)this.o.j(), "add");
      this.a(var1, var2, var11 - 8.0F - 8.0F, var12, 8.0F, (float)this.p.j(), "save");
      this.a(var1, var2, var11, var12, 8.0F, (float)this.q.j(), "key");
      this.l.a(var1, var2, var9, var10, 117.5F, 15.0F, var5, var6);
      float var17 = var3 + 19.0F;
      float var18 = var4 + 48.0F;
      float var19 = var7 - 38.0F;
      float var20 = var8 - 48.0F - 9.5F;
      this.m.a(var1, var2, var17, var18, var19, var20 - 8.0F, var5, var6, 1.0F);
      this.n.a(var1, var2, var3, var4, var5, var6);
      if (var14 || var15 || var16) {
         MouseUtil.g();
      }
   }

   private void a(Animation var1, boolean var2, boolean var3, boolean var4) {
      if (var4 && var3) {
         var1.a(0.0, 0.15000001938613985, Easings.h);
      } else if (!var4 && var2 != var3) {
         var1.a(var2 ? 1.0 : 0.0, 0.15000001938613985, Easings.h);
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, String var7) {
      Color var8 = ColorUtils.a(ClickGuiColors.b, ClickGuiColors.d, var6);
      String var9;
      switch (var7) {
         case "add":
            var9 = "\ue91c";
            break;
         case "save":
            var9 = "\ue920";
            break;
         case "key":
            var9 = "\ue912";
            break;
         default:
            return;
      }

      FontRenderer var10 = Fonts.d[14];
      var10.a(var9, var3, var4, var8, var1);
   }

   public void a(MatrixStack var1, Render var2) {
      float var3 = IMinecraft.u().getWidth() / 2.0F;
      float var4 = IMinecraft.u().getHeight() / 2.0F;
      this.m.a(var1, var2, var3, var4, this.i, this.j);
   }

   @Override
   public void a(float var1, float var2, int var3, int var4) {
      if (this.m.e()) {
         float var14 = ClickGuiScreen.e();
         float var15 = ClickGuiScreen.f();
         this.m.a(var1 + 19.0F, var2 + 48.0F, var14 - 38.0F, var15 - 48.0F - 9.5F - 8.0F, var3, var4);
      } else if (!this.l.a(var3, var4)) {
         this.k.a(var1, var2, var3, var4);
         float var5 = ClickGuiScreen.e();
         float var6 = ClickGuiScreen.f();
         float var7 = var1 + var5 - 19.0F - 117.5F;
         float var8 = var7 - 8.0F - 8.0F;
         float var9 = var2 + 19.0F + 3.5F - 3.0F;
         if (MouseUtil.a(var8 - 16.0F - 16.0F, var9, 8.0F, 8.0F, (double)var3, (double)var4)) {
            this.k();
         } else if (MouseUtil.a(var8 - 8.0F - 8.0F, var9, 8.0F, 8.0F, (double)var3, (double)var4)) {
            this.l();
         } else if (MouseUtil.a(var8, var9, 8.0F, 8.0F, (double)var3, (double)var4)) {
            this.m();
         } else {
            float var10 = var1 + 19.0F;
            float var11 = var2 + 48.0F;
            float var12 = var5 - 38.0F;
            float var13 = var6 - 48.0F - 9.5F;
            this.m.a(var10, var11, var12, var13 - 8.0F, var3, var4);
         }
      }
   }

   @Compile
   private void k() {
      CloudConfigManager manager = CloudConfigManager.a();
      boolean ready;
      try {
         ready = manager.i();
      } catch (RuntimeException | Error error) {
         ChatUtils.a((Object) "Конфиги ещё загружаются...");
         throw error;
      }
      if (!ready) {
         ChatUtils.a((Object) "Конфиги ещё загружаются...");
         return;
      }
      int suffix = 1;
      while (manager.a("Config" + suffix)) {
         suffix++;
      }
      String name = "Config" + suffix;
      var service = manager.j();
      if (service != null) {
         pulse.Pulse.l();
         var profile = pulse.Pulse.n();
         String author = profile == null ? "Unknown" : profile.g();
         service.c(name, () -> this.a(name, author), this::e);
      }
   }

   @Compile
   private void l() {
      CloudConfigManager manager = CloudConfigManager.a();
      if (manager.i()) {
         manager.e();
         ChatUtils.a((Object) "Конфиг сохранён");
      } else {
         ChatUtils.a((Object) "Конфиги ещё загружаются...");
      }
   }

   private void m() {
      this.m.g();
   }

   @Override
   public void b(float var1, float var2, int var3, int var4) {
   }

   @Override
   public void c(float var1, float var2, int var3, int var4) {
      this.m.a(var3, var4);
   }

   @Override
   public void a(float var1, float var2, int var3, int var4, double var5, double var7) {
      this.m.a(var3, var4, var5, var7);
   }

   @Override
   public void a(float var1) {
      this.m.a(var1, this.i, this.j);
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      return this.l.c() ? this.l.a(var1, var2, var3) : this.m.a(var1, var2, var3);
   }

   @Override
   public boolean b() {
      return this.l.c() || this.m.d();
   }

   public boolean a(char var1, int var2) {
      return this.l.c() ? this.l.a(var1, var2) : this.m.a(var1, var2);
   }

   public boolean f() {
      return this.l.c();
   }

   public boolean g() {
      return this.m.e();
   }

   @Override
   public MenuType a() {
      return MenuType.e;
   }

   private String a(String var1) {
      if (var1 == null) {
         return "Не удалось переключить конфиг.";
      } else {
         switch (var1) {
            case "Not connected":
               return "Нет соединения с сервером. Проверьте интернет-подключение.";
            case "Not initialized":
               return "Сервис конфигов ещё не инициализирован. Попробуйте позже.";
            case "CONFIG_NOT_FOUND":
               return "Конфиг не найден. Возможно, он был удалён.";
            case "No response":
               return "Сервер не отвечает. Попробуйте позже.";
            default:
               return !var1.contains("timeout") && !var1.contains("Timeout")
                  ? "Не удалось переключить конфиг: " + var1
                  : "Превышено время ожидания. Проверьте интернет-подключение.";
         }
      }
   }

   private String b(String var1) {
      if (var1 == null) {
         return "Не удалось удалить конфиг.";
      } else {
         switch (var1) {
            case "Not connected":
               return "Нет соединения с сервером. Проверьте интернет-подключение.";
            case "Not initialized":
               return "Сервис конфигов ещё не инициализирован. Попробуйте позже.";
            case "Cannot delete active config":
               return "Нельзя удалить активный конфиг. Сначала переключитесь на другой.";
            case "CONFIG_NOT_FOUND":
               return "Конфиг не найден. Возможно, он уже был удалён.";
            case "No response":
               return "Сервер не отвечает. Попробуйте позже.";
            default:
               return !var1.contains("timeout") && !var1.contains("Timeout")
                  ? "Не удалось удалить конфиг: " + var1
                  : "Превышено время ожидания. Проверьте интернет-подключение.";
         }
      }
   }

   private String c(String var1) {
      if (var1 == null) {
         return "Не удалось переименовать конфиг.";
      } else {
         switch (var1) {
            case "Not connected":
               return "Нет соединения с сервером. Проверьте интернет-подключение.";
            case "Not initialized":
               return "Сервис конфигов ещё не инициализирован. Попробуйте позже.";
            case "Cannot rename active config":
               return "Нельзя переименовать активный конфиг. Сначала переключитесь на другой.";
            case "NAME_TAKEN":
            case "Config already exists":
               return "Конфиг с таким именем уже существует.";
            case "CONFIG_NOT_FOUND":
               return "Конфиг не найден. Возможно, он был удалён.";
            case "INVALID_NAME":
               return "Недопустимое имя конфига. Используйте только буквы, цифры и пробелы.";
            case "No response":
               return "Сервер не отвечает. Попробуйте позже.";
            default:
               return !var1.contains("timeout") && !var1.contains("Timeout")
                  ? "Не удалось переименовать конфиг: " + var1
                  : "Превышено время ожидания. Проверьте интернет-подключение.";
         }
      }
   }

   private String d(String var1) {
      if (var1 == null) {
         return "Не удалось создать конфиг.";
      } else {
         switch (var1) {
            case "Not connected":
               return "Нет соединения с сервером. Проверьте интернет-подключение.";
            case "Not initialized":
               return "Сервис конфигов ещё не инициализирован. Попробуйте позже.";
            case "Config already exists":
               return "Конфиг с таким именем уже существует.";
            case "CONFLICT":
               return "Конфликт версий. Попробуйте ещё раз.";
            case "LIMIT_REACHED":
               return "Достигнут лимит конфигов. Удалите ненужные конфиги.";
            case "INVALID_NAME":
               return "Недопустимое имя конфига. Используйте только буквы, цифры и пробелы.";
            case "No response":
               return "Сервер не отвечает. Попробуйте позже.";
            default:
               return !var1.contains("timeout") && !var1.contains("Timeout")
                  ? "Не удалось создать конфиг: " + var1
                  : "Превышено время ожидания. Проверьте интернет-подключение.";
         }
      }
   }

   public void e(String var1) {
      ChatUtils.a((Object) this.d(var1));
   }

   public void a(String var1, String var2) {
      ConfigEntry var3 = new ConfigEntry(var1, var2, LocalDateTime.now());
      this.m.a(var3);
   }

   static {
      NativeMethodLookup.lookup(ConfigsMenu.class, 11);
   }
}
