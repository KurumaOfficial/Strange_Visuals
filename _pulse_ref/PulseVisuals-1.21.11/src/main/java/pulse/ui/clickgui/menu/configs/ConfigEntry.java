package pulse.ui.clickgui.menu.configs;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class ConfigEntry {
   private static final DateTimeFormatter a = DateTimeFormatter.ofPattern("dd.MM HH:mm");
   private String b;
   private final String c;
   private final LocalDateTime d;
   private final String e;
   private boolean f;
   private final boolean g;
   private final int h;
   private final String i;

   public ConfigEntry(String var1, String var2, LocalDateTime var3) {
      this.b = var1;
      this.c = var2;
      this.d = var3;
      this.e = var3.format(a);
      this.f = false;
      this.g = false;
      this.h = 0;
      this.i = null;
   }

   public ConfigEntry(String var1, String var2) {
      this(var1, var2, LocalDateTime.now());
   }

   public ConfigEntry(int var1, String var2, String var3, String var4, LocalDateTime var5) {
      this.b = var2;
      this.c = var3;
      this.d = var5;
      this.e = var5.format(a);
      this.f = false;
      this.g = true;
      this.h = var1;
      this.i = var4;
   }

   public String a() {
      return this.b;
   }

   public void a(String var1) {
      this.b = var1;
   }

   public String b() {
      return this.c;
   }

   public LocalDateTime c() {
      return this.d;
   }

   public String d() {
      return this.e;
   }

   public boolean e() {
      return this.f;
   }

   public void a(boolean var1) {
      this.f = var1;
   }

   public boolean f() {
      return this.g;
   }

   public int g() {
      return this.h;
   }

   public String h() {
      return this.i;
   }
}
