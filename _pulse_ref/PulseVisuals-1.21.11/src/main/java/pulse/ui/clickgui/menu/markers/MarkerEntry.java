package pulse.ui.clickgui.menu.markers;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class MarkerEntry {
   private String a;
   private int b;
   private int c;
   private int d;
   private Color e;
   private MarkerEntry.IconType f;
   private boolean g;
   private long h;
   private int i = -1;
   private String j = null;
   private long k;
   private boolean l = true;

   public MarkerEntry(String var1, int var2, int var3, int var4, Color var5, MarkerEntry.IconType var6) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
      this.f = var6;
      this.g = false;
      this.h = System.currentTimeMillis();
   }

   @Compile
   public static MarkerEntry a(
      String var0, int var1, int var2, int var3, Color var4, MarkerEntry.IconType var5, int var6, String var7, long var8, boolean var10
   ) {
      MarkerEntry result = new MarkerEntry(var0, var1, var2, var3, var4, var5 != null ? var5 : MarkerEntry.IconType.j);
      result.g = true;
      result.i = var6;
      result.j = var7;
      result.k = System.currentTimeMillis() + var8;
      result.l = var10;
      return result;
   }

   public String a() {
      return this.a;
   }

   public void a(String var1) {
      this.a = var1;
   }

   public int b() {
      return this.b;
   }

   public void a(int var1) {
      this.b = var1;
   }

   public int c() {
      return this.c;
   }

   public void b(int var1) {
      this.c = var1;
   }

   public int d() {
      return this.d;
   }

   public void c(int var1) {
      this.d = var1;
   }

   public Color e() {
      return this.e;
   }

   public void a(Color var1) {
      this.e = var1;
   }

   public MarkerEntry.IconType f() {
      return this.f;
   }

   public void a(MarkerEntry.IconType var1) {
      this.f = var1;
   }

   public String g() {
      return this.b + ", " + this.c + ", " + this.d;
   }

   public boolean h() {
      return this.f == MarkerEntry.IconType.e;
   }

   public boolean i() {
      return this.f == MarkerEntry.IconType.c;
   }

   public boolean j() {
      return this.g;
   }

   public long k() {
      return this.h;
   }

   public int l() {
      return this.i;
   }

   public void d(int var1) {
      this.i = var1;
   }

   public String m() {
      return this.j;
   }

   public void b(String var1) {
      this.j = var1;
   }

   public long n() {
      return this.k;
   }

   public void a(long var1) {
      this.k = var1;
   }

   public boolean o() {
      return this.g && this.k > 0L && System.currentTimeMillis() > this.k;
   }

   public long p() {
      if (this.g && this.k > 0L) {
         long var1 = this.k - System.currentTimeMillis();
         return var1 > 0L ? var1 : 0L;
      } else {
         return -1L;
      }
   }

   public boolean q() {
      return this.f == MarkerEntry.IconType.j;
   }

   public boolean r() {
      return this.l;
   }

   public void a(boolean var1) {
      this.l = var1;
   }

   static {
      NativeMethodLookup.lookup(MarkerEntry.class, 18);
   }

   @Environment(EnvType.CLIENT)
   public static enum IconType {
      a("home", "\ue90f"),
      b("repair", "\ue91f"),
      c("fast", "\ue90b"),
      d("shield", "\ue923"),
      e("death", "\ue907"),
      f("diamond", "\ue908"),
      g("locked", "\ue914"),
      h("mountain", "\ue917"),
      i("calendar", "\ue90a"),
      j("calendar", "\ue90a");

      private final String k;
      private final String l;

      private IconType(String var3, String var4) {
         this.k = var3;
         this.l = var4;
      }

      public String a() {
         return this.k;
      }

      public String b() {
         return this.l;
      }

      private static MarkerEntry.IconType[] c() {
         return new MarkerEntry.IconType[]{a, b, c, d, e, f, g, h, i, j};
      }
   }
}
