package pulse.ui.clickgui.menu.friends;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class FriendEntry {
   private static final DateTimeFormatter a = DateTimeFormatter.ofPattern("d MMMM yyyy", new Locale("ru"));
   private String b;
   private LocalDate c;
   private String d;

   public FriendEntry(String var1) {
      this.b = var1;
      this.c = LocalDate.now();
   }

   public FriendEntry(String var1, LocalDate var2) {
      this.b = var1;
      this.c = var2;
   }

   public String a() {
      return this.b;
   }

   public void a(String var1) {
      this.b = var1;
   }

   public LocalDate b() {
      return this.c;
   }

   public void a(LocalDate var1) {
      this.c = var1;
      this.d = null;
   }

   public String c() {
      if (this.d == null) {
         this.d = "Друг с " + this.c.format(a);
      }

      return this.d;
   }
}
