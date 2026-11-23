package pulse.ui.clickgui.menu.markers;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import pulse.config.cloud.CloudConfigManager;

@Environment(EnvType.CLIENT)
public class MarkerSettings {
   private static boolean a = true;
   private static int b = 0;
   private static boolean c = false;
   private static boolean d = true;
   private static boolean e = false;
   private static boolean f = true;
   private static int g = 1452;
   private static boolean h = true;
   private static boolean i = true;
   private static boolean j = true;
   private static boolean k = true;
   private static boolean l = true;

   private static void m() {
      try {
         CloudConfigManager.a().h();
      } catch (Exception var1) {
      }
   }

   private MarkerSettings() {
   }

   public static boolean a() {
      return f;
   }

   public static void a(boolean var0) {
      f = var0;
      m();
   }

   public static int b() {
      return g;
   }

   public static void a(int var0) {
      g = var0;
      m();
   }

   public static boolean c() {
      return h;
   }

   public static void b(boolean var0) {
      h = var0;
      m();
   }

   public static boolean d() {
      return i;
   }

   public static void c(boolean var0) {
      i = var0;
      m();
   }

   public static boolean e() {
      return a;
   }

   public static void d(boolean var0) {
      a = var0;
      m();
   }

   public static int f() {
      return b;
   }

   public static void b(int var0) {
      b = var0;
      m();
   }

   public static boolean g() {
      return c;
   }

   public static void e(boolean var0) {
      c = var0;
      m();
   }

   public static boolean h() {
      return d;
   }

   public static void f(boolean var0) {
      d = var0;
      m();
   }

   public static boolean i() {
      return e;
   }

   public static void g(boolean var0) {
      e = var0;
      m();
   }

   public static boolean j() {
      return j;
   }

   public static void h(boolean var0) {
      j = var0;
      m();
   }

   public static boolean k() {
      return k;
   }

   public static void i(boolean var0) {
      k = var0;
      m();
   }

   public static boolean l() {
      return l;
   }

   public static void j(boolean var0) {
      l = var0;
      m();
   }
}
