package pulse.ui.clickgui.menu.friends;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.ui.clickgui.common.ToggleListElement;
import pulse.ui.clickgui.common.provider.ToggleEntry;
import pulse.ui.clickgui.common.provider.ToggleListProvider;
import pulse.ui.clickgui.menu.markers.MarkerSettings;
import pulse.utils.render.Render;

@Environment(EnvType.CLIENT)
public class FriendsSettingsPanel implements ToggleListProvider {
   private final List<ToggleEntry> a = new ArrayList<>();
   private final ToggleListElement b;

   public FriendsSettingsPanel() {
      this.a.add(new FriendsSettingsPanel.PlayerPingToggleEntry());
      this.a.add(new FriendsSettingsPanel.PingSoundToggleEntry());
      this.a.add(new FriendsSettingsPanel.PingOffscreenArrowToggleEntry());
      this.a.add(new FriendsSettingsPanel.PartyHealthToggleEntry());
      this.a.add(new FriendsSettingsPanel.PartyInventoryToggleEntry());
      this.a.add(new FriendsSettingsPanel.PartyShareInventoryToggleEntry());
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

   @Environment(EnvType.CLIENT)
   private static class PartyHealthToggleEntry implements ToggleEntry {
      @Override
      public String a() {
         return "ХП тиммейтов";
      }

      @Override
      public boolean b() {
         return MarkerSettings.j();
      }

      @Override
      public void a(boolean var1) {
         MarkerSettings.h(var1);
      }

      @Override
      public boolean d() {
         return false;
      }
   }

   @Environment(EnvType.CLIENT)
   private static class PartyInventoryToggleEntry implements ToggleEntry {
      @Override
      public String a() {
         return "Инвентарь тиммейтов";
      }

      @Override
      public boolean b() {
         return MarkerSettings.k();
      }

      @Override
      public void a(boolean var1) {
         MarkerSettings.i(var1);
      }

      @Override
      public boolean d() {
         return false;
      }
   }

   @Environment(EnvType.CLIENT)
   private static class PartyShareInventoryToggleEntry implements ToggleEntry {
      @Override
      public String a() {
         return "Делиться своим инвентарём";
      }

      @Override
      public boolean b() {
         return MarkerSettings.l();
      }

      @Override
      public void a(boolean var1) {
         MarkerSettings.j(var1);
      }

      @Override
      public boolean d() {
         return false;
      }
   }

   @Environment(EnvType.CLIENT)
   private static class PingOffscreenArrowToggleEntry implements ToggleEntry {
      @Override
      public String a() {
         return "Указатель направления";
      }

      @Override
      public boolean b() {
         return MarkerSettings.d();
      }

      @Override
      public void a(boolean var1) {
         MarkerSettings.c(var1);
      }

      @Override
      public boolean d() {
         return false;
      }

      @Override
      public boolean c() {
         return MarkerSettings.a();
      }
   }

   @Environment(EnvType.CLIENT)
   private static class PingSoundToggleEntry implements ToggleEntry {
      @Override
      public String a() {
         return "Звук пинга";
      }

      @Override
      public boolean b() {
         return MarkerSettings.c();
      }

      @Override
      public void a(boolean var1) {
         MarkerSettings.b(var1);
      }

      @Override
      public boolean d() {
         return false;
      }

      @Override
      public boolean c() {
         return MarkerSettings.a();
      }
   }

   @Environment(EnvType.CLIENT)
   private static class PlayerPingToggleEntry implements ToggleEntry {
      @Override
      public String a() {
         return "Командный пинг";
      }

      @Override
      public boolean b() {
         return MarkerSettings.a();
      }

      @Override
      public void a(boolean var1) {
         MarkerSettings.a(var1);
      }

      @Override
      public boolean d() {
         return true;
      }

      @Override
      public int f() {
         return MarkerSettings.b();
      }

      @Override
      public void a(int var1) {
         MarkerSettings.a(var1);
      }
   }
}
