package pulse.ui.clickgui.menu.events;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class EventEntry {
   private final String a;
   private final int b;
   private final EventEntry.EventType c;
   private final EventEntry.EventCategory d;
   private final EventEntry.Rarity e;
   private final String f;
   private int g;
   private String h;
   private boolean i;

   public EventEntry(String var1, int var2, EventEntry.EventType var3, EventEntry.EventCategory var4, EventEntry.Rarity var5, String var6, int var7) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
      this.f = var6;
      this.g = var7;
   }

   @Compile
   public static EventEntry a(String var0, int var1, int var2) {
      return new EventEntry(var0, var1, EventEntry.EventType.b, null, null, null, var2);
   }

   @Compile
   public static EventEntry a(String var0, int var1, EventEntry.EventCategory var2, EventEntry.Rarity var3, String var4, int var5) {
      return new EventEntry(var0, var1, EventEntry.EventType.a, var2, var3, var4, var5);
   }

   @Compile
   public static EventEntry a(String var0, int var1, EventEntry.Rarity var2, String var3, int var4) {
      return new EventEntry(var0, var1, EventEntry.EventType.c, EventEntry.EventCategory.c, var2, var3, var4);
   }

   @Compile
   public static EventEntry a(String var0, int var1, String var2, boolean var3) {
      EventEntry result = new EventEntry(var0, var1, EventEntry.EventType.d, null, null, var2, -1);
      result.i = var3;
      return result;
   }

   public boolean a() {
      return this.i;
   }

   public String b() {
      return this.a;
   }

   public int c() {
      return this.b;
   }

   public EventEntry.EventType d() {
      return this.c;
   }

   public EventEntry.EventCategory e() {
      return this.d;
   }

   public EventEntry.Rarity f() {
      return this.e;
   }

   public int g() {
      return this.g;
   }

   public void a(int var1) {
      this.g = var1;
   }

   public boolean h() {
      return this.g < 0;
   }

   public String i() {
      return this.h;
   }

   public void a(String var1) {
      this.h = var1;
   }

   public String j() {
      if (this.c == EventEntry.EventType.d) {
         return this.i ? "Открыт" : "Закрыт";
      } else if (this.g < 0) {
         return "идёт";
      } else {
         int var1 = this.g / 60;
         int var2 = this.g % 60;
         return String.format("%d:%02d", var1, var2);
      }
   }

   public String k() {
      return this.a + "  /  " + this.b;
   }

   public String l() {
      return this.f;
   }

   public String m() {
      if (this.f != null && !this.f.isEmpty()) {
         return this.e != null && this.c == EventEntry.EventType.a ? this.f + " • " + this.e.a() : this.f;
      } else if (this.d == null) {
         return this.a;
      } else if (this.e == null) {
         return this.d.a();
      } else {
         return this.c == EventEntry.EventType.c ? this.e.a() : this.d.a() + " • " + this.e.a();
      }
   }

   static {
      NativeMethodLookup.lookup(EventEntry.class, 12);
   }

   @Environment(EnvType.CLIENT)
   public static enum EventCategory {
      a("Метеор"),
      b("Маяк"),
      c("Шахта");

      private final String d;

      private EventCategory(String var3) {
         this.d = var3;
      }

      public String a() {
         return this.d;
      }

      private static EventEntry.EventCategory[] b() {
         return new EventEntry.EventCategory[]{a, b, c};
      }
   }

   @Environment(EnvType.CLIENT)
   public static enum EventType {
      a,
      b,
      c,
      d;

      private static EventEntry.EventType[] a() {
         return new EventEntry.EventType[]{a, b, c, d};
      }
   }

   @Environment(EnvType.CLIENT)
   public static enum Rarity {
      a("Обычный"),
      b("Легендарная"),
      c("Элитный"),
      d("Богатый"),
      e("Эпический"),
      f("Мифическая");

      private final String g;

      private Rarity(String var3) {
         this.g = var3;
      }

      public String a() {
         return this.g;
      }

      private static EventEntry.Rarity[] b() {
         return new EventEntry.Rarity[]{a, b, c, d, e, f};
      }
   }
}
