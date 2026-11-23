package pulse.ui.clickgui.menu.markers;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class MarkerManager {
   private static final List<MarkerEntry> a = new ArrayList<>();

   private MarkerManager() {
   }

   @Compile
   public static void a(MarkerEntry var0) {
      if (var0.j()) {
         int index = 0;
         while (index < a.size() && a.get(index).j()) {
            index++;
         }
         a.add(index, var0);
      } else {
         a.add(var0);
      }
      pulse.config.cloud.CloudConfigManager.a().e();
   }

   @Compile
   public static void b(MarkerEntry var0) {
      a.remove(var0);
      pulse.config.cloud.CloudConfigManager.a().e();
   }

   public static List<MarkerEntry> a() {
      return new ArrayList<>(a);
   }

   @Compile
   public static void b() {
      if (!a.isEmpty()) {
         a.clear();
         pulse.config.cloud.CloudConfigManager.a().e();
      }
   }

   @Compile
   public static void c() {
      if (a.removeIf(MarkerEntry::j)) {
         pulse.config.cloud.CloudConfigManager.a().e();
      }
   }

   public static boolean d() {
      return a.isEmpty();
   }

   @Compile
   public static void e() {
      a.removeIf(MarkerEntry::o);
   }

   @Compile
   public static MarkerEntry a(int var0, int var1, int var2) {
      for (MarkerEntry entry : a) {
         if (entry.j() && entry.b() == var0 && entry.c() == var1 && entry.d() == var2) {
            return entry;
         }
      }
      return null;
   }

   public static List<MarkerEntry> f() {
      return a.stream().filter(MarkerEntry::j).collect(Collectors.toList());
   }

   public static List<MarkerEntry> g() {
      return a.stream().filter(var0 -> !var0.j()).collect(Collectors.toList());
   }

   static {
      NativeMethodLookup.lookup(MarkerManager.class, 20);
   }
}
