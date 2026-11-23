package pulse.ui.clickgui.menu.events;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import org.json.JSONArray;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.BottomFadeElement;
import pulse.ui.clickgui.common.ScrollElement;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.services.tracker.v2.RealtimeSyncServiceV2;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class EventsListPanel {
   private static final float a = 6.0F;
   private static final float b = 3.0F;
   private static final float c = 3.0F;
   private static final float d = 2.0F;
   private static final Pattern e = Pattern.compile("[^0-9]");
   private final List<EventEntry> f = new ArrayList<>();
   private final List<EventEntry> g = new ArrayList<>();
   private final List<EventEntry> h = new ArrayList<>();
   private final List<EventEntry> i = new ArrayList<>();
   private final List<EventItemElement> j = new ArrayList<>();
   private final List<EventItemElement> k = new ArrayList<>();
   private final List<EventItemElement> l = new ArrayList<>();
   private final List<EventItemElement> m = new ArrayList<>();
   private final ScrollElement n;
   private final BottomFadeElement o;
   private int p = 0;
   private String q = "";
   private float r;
   private float s;
   private float t;
   private float u;
   private Consumer<EventEntry> v;

   public EventsListPanel() {
      this.n = new ScrollElement(2.0F, 20.0F);
      this.n.b(10.0F);
      this.n.a(ClickGuiColors.b);
      this.n.b(ClickGuiColors.d);
      this.o = new BottomFadeElement(25, 5.0F, 9.0F);
   }

   public void a(Consumer<EventEntry> var1) {
      this.v = var1;
   }

   @Compile
   public void a(EventEntry var1) {
      this.f.add(var1);
      EventItemElement item = new EventItemElement(var1);
      item.a(new EventsListPanel$$Lambda$9(this));
      this.j.add(item);
   }

   @Compile
   public void b(EventEntry var1) {
      this.g.add(var1);
      EventItemElement item = new EventItemElement(var1);
      item.a(new EventsListPanel$$Lambda$9(this));
      this.k.add(item);
   }

   @Compile
   public void c(EventEntry var1) {
      this.h.add(var1);
      EventItemElement item = new EventItemElement(var1);
      item.a(new EventsListPanel$$Lambda$9(this));
      this.l.add(item);
   }

   @Compile
   public void d(EventEntry var1) {
      this.i.add(var1);
      EventItemElement item = new EventItemElement(var1);
      item.a(new EventsListPanel$$Lambda$9(this));
      this.m.add(item);
   }

   @Compile
   public void a() {
      this.f.clear();
      this.g.clear();
      this.h.clear();
      this.i.clear();
      this.j.clear();
      this.k.clear();
      this.l.clear();
      this.m.clear();
      this.n.e();
   }

   public void b() {
      this.a(this.f, this.j);
      this.a(this.g, this.k);
      this.a(this.h, this.l);
   }

   private void a(List<EventEntry> var1, List<EventItemElement> var2) {
      if (var1.size() > 1) {
         ArrayList<int[]> var3 = new ArrayList<>();

         for (int var4 = 0; var4 < var1.size(); var4++) {
            var3.add(new int[]{var4, ((EventEntry)var1.get(var4)).g()});
         }

         var3.sort((var0, var1x) -> Integer.compare(var0[1], var1x[1]));
         ArrayList var8 = new ArrayList<>();
         ArrayList var5 = new ArrayList<>();

         for (int[] var7 : var3) {
            var8.add((EventEntry)var1.get(var7[0]));
            var5.add((EventItemElement)var2.get(var7[0]));
         }

         var1.clear();
         var1.addAll(var8);
         var2.clear();
         var2.addAll(var5);
      }
   }

   @Compile
   public void a(int var1, RealtimeSyncServiceV2 var2) {
      this.a(this.f, this.j, var2.l(), var1);
      this.a(this.g, this.k, var2.m(), var1);
      this.a(this.h, this.l, var2.n(), var1);
   }

   private void a(List<EventEntry> var1, List<EventItemElement> var2, JSONArray var3, int var4) {
      for (int var5 = var1.size() - 1; var5 >= 0; var5--) {
         EventEntry var6 = (EventEntry)var1.get(var5);
         int var7 = this.a(var3, var6.c());
         if (var7 > 0) {
            int var8 = var7 - var4;
            if (var8 <= 0) {
               var1.remove(var5);
               var2.remove(var5);
            } else {
               var6.a(var8);
            }
         }
      }
   }

   @Compile
   private int a(JSONArray var1, int var2) {
      try {
         for (int index = 0; index < var1.length(); index++) {
            org.json.JSONObject entry = var1.getJSONObject(index);
            String server = entry.getString("server");
            String digits = e.matcher(server).replaceAll("");
            if (Integer.parseInt(digits) == var2) {
               return entry.getInt("timeSeconds");
            }
         }
      } catch (Exception exception) {
      }
      return -1;
   }

   public void e(EventEntry var1) {
      if (this.v != null) {
         this.v.accept(var1);
      }
   }

   public void a(int var1) {
      if (this.p != var1) {
         this.p = var1;
         this.n.e();
      }
   }

   public void a(String var1) {
      this.q = var1.toLowerCase().trim();
      this.n.e();
   }

   private List<EventItemElement> e() {
      List<EventItemElement> var1 = switch (this.p) {
         case 0 -> this.j;
         case 1 -> this.k;
         case 2 -> this.l;
         case 3 -> this.m;
         default -> this.j;
      };
      return (List<EventItemElement>)(this.q.isEmpty()
         ? new ArrayList<>(var1)
         : var1.stream()
            .filter(
               var1x -> {
                  EventEntry var2 = var1x.a();
                  return a(var2.b(), this.q)
                     || String.valueOf(var2.c()).contains(this.q)
                     || a(var2.l(), this.q)
                     || var2.e() != null && a(var2.e().a(), this.q)
                     || var2.f() != null && a(var2.f().a(), this.q);
               }
            )
            .collect(Collectors.toList()));
   }

   private static boolean a(String var0, String var1) {
      if (var0 != null && var1 != null && !var1.isEmpty()) {
         String var2 = var0.toLowerCase();
         if (var2.contains(var1)) {
            return true;
         } else if (var1.length() >= 5) {
            String var3 = var1.substring(0, 5);
            return var2.contains(var3);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean c() {
      switch (this.p) {
         case 0:
            return this.f.isEmpty();
         case 1:
            return this.g.isEmpty();
         case 2:
            return this.h.isEmpty();
         case 3:
            return this.i.isEmpty();
         default:
            return true;
      }
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9) {
      this.r = var3;
      this.s = var4;
      this.t = var5;
      this.u = var6;
      this.n.a();
      List<EventItemElement> var10 = this.e();
      if (var10.isEmpty()) {
         this.a(var1, var2, var3, var4, var5, var6);
      } else {
         float var11 = var4 + 3.0F;
         float var12 = var6 - 3.0F - 3.0F;
         float var13 = this.a(var10);
         boolean var14 = var13 > var12;
         if (!var14) {
            this.n.e();
         }

         byte var15 = 4;
         var2.a().a(var3, var4 + var15 / 2.0F, var5, var6 - var15 * 2, var1);
         float var16 = var11 - this.n.b();
         float var17 = var3 + 1.0F;
         float var18 = var5 - 2.0F;

         for (EventItemElement var20 : var10) {
            if (var16 + 36.5F >= var11 && var16 <= var11 + var12) {
               var20.a(var1, var2, var17, var16, var18, var7, var8, var9);
            }

            var16 += 42.5F;
         }

         var2.a().a(var1);
         if (var14) {
            float var21 = var3 + var5 + 18.0F;
            this.n.a(var1, var2, var21, var11, var12, var13, var12, var7, var8, false);
         }

         this.o.a(var1, var2, var3, var4 + 1.5F, var5, var6, var9);
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6) {
      FontRenderer var7 = Fonts.b[24];
      FontRenderer var8 = Fonts.a[15];
      String var9;
      String var10;
      if (this.c()) {
         var9 = "На сервере пока-что нет ивентов :(";
         var10 = "Подожди немного, скоро начнутся";
      } else {
         var9 = "Ничего не найдено";
         var10 = "Попробуй изменить запрос";
      }

      float var11 = var7.a(var9);
      float var12 = var8.a(var10);
      float var13 = var3 + (var5 - var11) / 2.0F;
      float var14 = var4 + var6 / 2.0F - 20.0F;
      float var15 = var3 + (var5 - var12) / 2.0F;
      float var16 = var14 + 15.0F;
      var7.a(var9, var13, var14, ClickGuiColors.a, var1);
      var8.a(var10, var15, var16, ClickGuiColors.b, var1);
   }

   private float a(List<EventItemElement> var1) {
      return var1.isEmpty() ? 0.0F : var1.size() * 42.5F - 6.0F;
   }

   public boolean a(float var1, float var2, float var3, float var4, int var5, int var6) {
      List<EventItemElement> var7 = this.e();
      if (var7.isEmpty()) {
         return false;
      } else {
         float var8 = var2 + 3.0F;
         float var9 = var4 - 3.0F - 3.0F;
         float var10 = this.a(var7);
         if (var10 > var9) {
            float var11 = var1 + var3 + 18.0F;
            if (this.n.a(var11, var8, var9, var10, var9, var5, var6)) {
               return true;
            }
         }

         if (MouseUtil.a(var1, var8, var3, var9, (double)var5, (double)var6)) {
            float var16 = var8 - this.n.b();
            float var12 = var1 + 1.0F;
            float var13 = var3 - 2.0F;

            for (EventItemElement var15 : var7) {
               if (var15.a(var12, var16, var13, var5, var6)) {
                  return true;
               }

               var16 += 42.5F;
            }
         }

         return false;
      }
   }

   public void a(int var1, int var2) {
      this.n.d();
   }

   public void a(int var1, int var2, double var3, double var5) {
      if (this.n.c()) {
         var var7 = this.e();
         float var8 = this.u - 3.0F - 3.0F;
         float var9 = this.a(var7);
         this.n.a(var2, var9, var8);
      }
   }

   public void a(float var1, int var2, int var3) {
      if (MouseUtil.a(this.r, this.s, this.t, this.u, (double)var2, (double)var3)) {
         var var4 = this.e();
         float var5 = this.u - 3.0F - 3.0F;
         float var6 = this.a(var4);
         this.n.a(var1, var6, var5);
      }
   }

   @Compile
   public void d() {
      this.f.clear();
      this.g.clear();
      this.h.clear();
      this.j.clear();
      this.k.clear();
      this.l.clear();
      this.n.e();
   }

   static {
      NativeMethodLookup.lookup(EventsListPanel.class, 13);
   }
}
