package pulse.ui.clickgui.menu.events;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.util.ArrayList;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.ui.clickgui.ClickGuiScreen;
import pulse.ui.clickgui.Menu;
import pulse.ui.clickgui.MenuType;
import pulse.ui.clickgui.common.BottomFadeElement;
import pulse.ui.clickgui.common.SearchElement;
import pulse.ui.clickgui.common.TabsElement;
import pulse.ui.clickgui.common.provider.TabsProvider;
import pulse.core.handler.HandlerRegistry;
import pulse.core.handler.impl.HWJoinerHandler;
import pulse.core.api.IMinecraft;
import pulse.utils.render.Render;
import pulse.services.tracker.v2.RealtimeSyncServiceV2;
import pulse.utils.game.ChatUtils;

@Environment(EnvType.CLIENT)
public class EventsMenu implements TabsProvider, IMinecraft, Menu {
   private static final int a = 0;
   private static final int b = 1;
   private static final int c = 2;
   private static final int f = 3;
   private String[] g = new String[]{"Текущие", "Предстоящие"};
   private int[] h = new int[]{0, 1};
   private static final float i = 44.5F;
   private static final float j = 19.0F;
   private static final float k = 117.5F;
   private static final float l = 15.0F;
   private static final float m = 19.0F;
   private static final float n = 19.0F;
   private int o = 0;
   private boolean p = false;
   private boolean q = false;
   private final TabsElement r;
   private final SearchElement s;
   private final EventsListPanel t;
   private final BottomFadeElement u;
   private int v;
   private int w;
   private long x = 0L;
   private long y = 0L;
   private static final Pattern z = Pattern.compile("[^0-9]");

   public EventsMenu() {
      this.r = new TabsElement(this);
      this.s = new SearchElement(117.5F, 15.0F);
      this.s.a(this::e);
      this.t = new EventsListPanel();
      this.u = new BottomFadeElement(25, 10.0F, 7.5F);
      this.t.a(this::a);
      this.e();
   }

   @Compile
   private void e() {
      EventsListPanel panel = this.t;
      RealtimeSyncServiceV2 service = RealtimeSyncServiceV2.L();
      if (service == null) {
         return;
      }
      long revision = service.o();
      if (revision == this.x && this.x != 0L) {
         long now = System.currentTimeMillis();
         if (now - this.y >= 1000L) {
            this.y = now;
            this.a(service);
         }
         return;
      }
      this.x = revision;
      this.y = 0L;
      try {
         this.p = service.e();
      } catch (RuntimeException | Error failure) {
         this.p = false;
         throw failure;
      }
      try {
         this.q = service.f();
      } catch (RuntimeException | Error failure) {
         this.q = false;
         throw failure;
      }
      panel.a();
      long receivedAt = service.p();
      int elapsed = (int)((System.currentTimeMillis() - receivedAt) / 1000L);
      var current = service.l();
      for (int index = 0; index < current.length(); index++) {
         try {
            var json = current.getJSONObject(index);
            String server = json.getString("server");
            String eventName = json.getString("eventName");
            int seconds = json.getInt("timeSeconds");
            int remaining = seconds < 0 ? -1 : seconds - elapsed;
            if (seconds >= 0 && remaining <= 0) {
               continue;
            }
            var category = this.b(eventName);
            var rarity = this.d(json.optString("loot", ""));
            var entry = new EventEntry(json.optString("serverName", "Анархия"), this.a(server), EventEntry.EventType.a,
               category, rarity, eventName, remaining);
            entry.a(json.optString("joinCommand", null));
            panel.a(entry);
         } catch (Exception ignored) {
         }
      }
      var upcoming = service.m();
      for (int index = 0; index < upcoming.length(); index++) {
         try {
            var json = upcoming.getJSONObject(index);
            String server = json.getString("server");
            int remaining = json.getInt("timeSeconds") - elapsed;
            if (remaining <= 0) {
               continue;
            }
            panel.b(new EventEntry(json.optString("serverName", "Анархия"), this.a(server), EventEntry.EventType.b,
               null, null, null, remaining));
         } catch (Exception ignored) {
         }
      }
      var mines = service.n();
      for (int index = 0; index < mines.length(); index++) {
         try {
            var json = mines.getJSONObject(index);
            String server = json.getString("server");
            String rarityName = json.getString("rarity");
            int remaining = json.getInt("timeSeconds") - elapsed;
            if (remaining <= 0) {
               continue;
            }
            var rarity = this.c(rarityName);
            panel.c(new EventEntry(json.optString("serverName", "Анархия"), this.a(server), EventEntry.EventType.c,
               EventEntry.EventCategory.c, rarity, rarityName, remaining));
         } catch (Exception ignored) {
         }
      }
      var bunkers = service.g();
      for (int index = 0; index < bunkers.length(); index++) {
         try {
            var json = bunkers.getJSONObject(index);
            String server = json.getString("server");
            String material = json.optString("material", "");
            boolean open = json.optBoolean("open", false);
            EventEntry entry = EventEntry.a(json.optString("serverName", "Анархия"), this.a(server), material, open);
            entry.a(json.optString("joinCommand", null));
            panel.d(entry);
         } catch (Exception ignored) {
         }
      }
      panel.b();
      this.f();
   }

   private void f() {
      boolean var1 = d.getCurrentServerEntry() != null && d.getCurrentServerEntry().address.toLowerCase().contains("holyworld");
      ArrayList<String> var2 = new ArrayList<>();
      ArrayList<Integer> var3 = new ArrayList<>();
      var2.add("Текущие");
      var3.add(0);
      if (!var1) {
         var2.add("Предстоящие");
         var3.add(1);
      }

      if (this.p) {
         var2.add("Шахты");
         var3.add(2);
      }

      if (this.q) {
         var2.add("Бункеры");
         var3.add(3);
      }

      this.g = var2.toArray(new String[0]);
      this.h = var3.stream().mapToInt(Integer::intValue).toArray();
      if (this.o >= this.g.length) {
         this.o = 0;
      }

      this.t.a(this.h[this.o]);
   }

   private void a(RealtimeSyncServiceV2 var1) {
      long var2 = var1.p();
      if (var2 != 0L) {
         int var4 = (int)((System.currentTimeMillis() - var2) / 1000L);
         this.t.a(var4, var1);
      }
   }

   private int a(String var1) {
      try {
         return Integer.parseInt(z.matcher(var1).replaceAll(""));
      } catch (Exception var3) {
         return 0;
      }
   }

   private EventEntry.EventCategory b(String var1) {
      if (var1 == null) {
         return EventEntry.EventCategory.a;
      } else {
         String var2 = var1.toLowerCase();
         return !var2.contains("маяк") && !var2.contains("beacon") ? EventEntry.EventCategory.a : EventEntry.EventCategory.b;
      }
   }

   private EventEntry.Rarity c(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         String var2 = var1.toLowerCase();
         if (var2.contains("мифическ") || var2.contains("mythic")) {
            return EventEntry.Rarity.f;
         } else if (var2.contains("эпическ") || var2.contains("epic")) {
            return EventEntry.Rarity.e;
         } else if (var2.contains("элит") || var2.contains("elite")) {
            return EventEntry.Rarity.c;
         } else if (var2.contains("богат") || var2.contains("rich")) {
            return EventEntry.Rarity.d;
         } else if (var2.contains("обычн") || var2.contains("common")) {
            return EventEntry.Rarity.a;
         } else {
            return !var2.contains("легендарн") && !var2.contains("legend") ? null : EventEntry.Rarity.b;
         }
      } else {
         return null;
      }
   }

   private EventEntry.Rarity d(String var1) {
      return this.c(var1);
   }

   private void e(String var1) {
      this.t.a(var1);
   }

   private void a(EventEntry var1) {
      if (var1 != null && d.player != null) {
         String var2 = d.getCurrentServerEntry() != null ? d.getCurrentServerEntry().address.toLowerCase() : "";
         if (!var2.contains("holyworld")) {
            if (var2.contains("funtime")) {
               ChatUtils.a("an" + var1.c());
            } else {
               ChatUtils.a("Вы не на FunTime!");
            }
         } else {
            HWJoinerHandler.HWMode var3 = var1.b() != null && var1.b().contains("1.2") ? HWJoinerHandler.HWMode.b : HWJoinerHandler.HWMode.a;
            HandlerRegistry.r.a(var3, var1.c());
         }
      }
   }

   @Override
   public String[] c() {
      return this.g;
   }

   @Override
   public int d() {
      return this.o;
   }

   @Override
   public void a(int var1) {
      if (var1 >= 0 && var1 < this.g.length && this.o != var1) {
         this.o = var1;
         this.t.a(this.h[var1]);
      }
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6) {
      this.v = var5;
      this.w = var6;
      this.e();
      this.r.a(var1, var2, var3, var4, var5, var6);
      float var7 = ClickGuiScreen.e();
      float var8 = ClickGuiScreen.f();
      float var9 = var3 + var7 - 19.0F - 117.5F;
      float var10 = var4 + 19.0F - 3.0F;
      this.s.a(var1, var2, var9, var10, 117.5F, 15.0F, var5, var6);
      float var11 = var3 + 19.0F;
      float var12 = var4 + 44.5F;
      float var13 = var7 - 38.0F;
      float var14 = var8 - 44.5F - 9.5F;
      this.t.a(var1, var2, var11, var12, var13, var14 - 8.0F, var5, var6, 1.0F);
      this.u.a(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void a(float var1, float var2, int var3, int var4) {
      if (!this.s.a(var3, var4)) {
         this.r.a(var1, var2, var3, var4);
         float var5 = ClickGuiScreen.e();
         float var6 = ClickGuiScreen.f();
         float var7 = var1 + 19.0F;
         float var8 = var2 + 44.5F;
         float var9 = var5 - 38.0F;
         float var10 = var6 - 44.5F - 9.5F;
         this.t.a(var7, var8, var9, var10 - 8.0F, var3, var4);
      }
   }

   @Override
   public void b(float var1, float var2, int var3, int var4) {
   }

   @Override
   public void c(float var1, float var2, int var3, int var4) {
      this.t.a(var3, var4);
   }

   @Override
   public void a(float var1, float var2, int var3, int var4, double var5, double var7) {
      this.t.a(var3, var4, var5, var7);
   }

   @Override
   public void a(float var1) {
      this.t.a(var1, this.v, this.w);
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      return this.s.a(var1, var2, var3);
   }

   @Override
   public boolean b() {
      return this.s.c();
   }

   public boolean a(char var1, int var2) {
      return this.s.a(var1, var2);
   }

   @Override
   public MenuType a() {
      return MenuType.d;
   }

   static {
      NativeMethodLookup.lookup(EventsMenu.class, 14);
   }
}
