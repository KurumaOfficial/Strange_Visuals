package pulse.utils.render;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import pulse.Pulse;
import pulse.ui.clickgui.MenuType;

@Environment(EnvType.CLIENT)
public class TextureRegistry {
   private static final Map<String, TextureRegistry.TextureEntry> aJ = new HashMap<>();
   public static final String a = "water";
   public static final String b = "arrow_v";
   public static final String c = "keyboard";
   public static final String d = "icon";
   public static final String e = "lightning";
   public static final String f = "pulse_icon";
   public static final String g = "search";
   public static final String h = "arrow";
   public static final String i = "up_arrow";
   public static final String j = "logo";
   public static final String k = "logo_free";
   public static final String l = "speaker";
   public static final String m = "pointer";
   public static final String n = "calendar";
   public static final String o = "death";
   public static final String p = "diamond";
   public static final String q = "fast";
   public static final String r = "home";
   public static final String s = "locked";
   public static final String t = "mountain";
   public static final String u = "repair";
   public static final String v = "shield";
   public static final String w = "trash";
   public static final String x = "play";
   public static final String y = "share";
   public static final String z = "save";
   public static final String A = "plus";
   public static final String B = "key";
   public static final String C = "edit";
   public static final String D = "load";
   public static final String E = "pulse_ico";
   public static final String F = "bell";
   public static final String G = "warning";
   public static final String H = "music";
   public static final String I = "track_cover";
   public static final String J = "arrows_left";
   public static final String K = "arrows_right";
   public static final String L = "pause";
   public static final String M = "play_button";
   public static final String N = "potions";
   public static final String O = "hotkeys";
   public static final String P = "cooldowns";
   public static final String Q = "friends_overlay_bg";
   public static final String R = "absorption";
   public static final String S = "bad_omen";
   public static final String T = "blindness";
   public static final String U = "conduit_power";
   public static final String V = "dolphins_grace";
   public static final String W = "fire_resistance";
   public static final String X = "glowing";
   public static final String Y = "haste";
   public static final String Z = "health_boost";
   public static final String aa = "hero_of_the_village";
   public static final String ab = "hunger";
   public static final String ac = "instant_damage";
   public static final String ad = "instant_health";
   public static final String ae = "invisibility";
   public static final String af = "jump_boost";
   public static final String ag = "levitation";
   public static final String ah = "luck";
   public static final String ai = "mining_fatigue";
   public static final String aj = "nausea";
   public static final String ak = "night_vision";
   public static final String al = "poison";
   public static final String am = "regeneration";
   public static final String an = "resistance";
   public static final String ao = "saturation";
   public static final String ap = "slow_falling";
   public static final String aq = "slowness";
   public static final String ar = "speed";
   public static final String as = "strength";
   public static final String at = "unluck";
   public static final String au = "water_breathing";
   public static final String av = "weakness";
   public static final String aw = "wither";
   public static final String ax = "shadow";
   public static final String ay = "vec_rad";
   public static final String az = "kb_arrow";
   public static final String aA = "kb_beam";
   public static final String aB = "kb_mouse_1";
   public static final String aC = "kb_mouse_2";
   public static final String aD = "kb_mouse_3";
   public static final String aE = "kb_mouse_4";
   public static final String aF = "kb_mouse_5";
   public static final String aG = "kb_mouse_6";
   public static final String aH = "kb_mouse_7";
   public static final String aI = "kb_mouse_8";

   public static void a() {
      b("water", "/assets/pulse/textures/clickgui/pulse_water.png");
      b("arrow_v", "/assets/pulse/textures/clickgui/arrow.png");
      b("keyboard", "/assets/pulse/textures/clickgui/keyboard.png");
      b("search", "/assets/pulse/textures/clickgui/search.png");
      b("icon", "/assets/pulse/textures/icon.png");
      b("lightning", "/assets/pulse/textures/light.png");
      b("pulse_icon", "/assets/pulse/textures/pulse.png");
      a("arrow", "/assets/pulse/textures/arrow.png");
      a("up_arrow", "/assets/pulse/textures/up_arrow.png");
      a("logo", "/assets/pulse/textures/logo.png");
      a("logo_free", "/assets/pulse/textures/logo_free.png");
      a("speaker", "/assets/pulse/textures/speaker.png");
      b("pointer", "/assets/pulse/textures/pointer.png");
      b("calendar", "/assets/pulse/textures/clickgui/calendar.png");
      b("death", "/assets/pulse/textures/clickgui/death.png");
      b("diamond", "/assets/pulse/textures/clickgui/diamond.png");
      b("fast", "/assets/pulse/textures/clickgui/fast.png");
      b("home", "/assets/pulse/textures/clickgui/home.png");
      b("locked", "/assets/pulse/textures/clickgui/locked.png");
      b("mountain", "/assets/pulse/textures/clickgui/mountain.png");
      b("repair", "/assets/pulse/textures/clickgui/repair.png");
      b("shield", "/assets/pulse/textures/clickgui/shield.png");
      b("trash", "/assets/pulse/textures/clickgui/trash.png");
      b("play", "/assets/pulse/textures/clickgui/play.png");
      b("share", "/assets/pulse/textures/clickgui/share.png");
      b("save", "/assets/pulse/textures/clickgui/save.png");
      b("plus", "/assets/pulse/textures/clickgui/plus.png");
      b("key", "/assets/pulse/textures/clickgui/key.png");
      b("edit", "/assets/pulse/textures/clickgui/edit.png");
      b("load", "/assets/pulse/textures/clickgui/load.png");
      b("pulse_ico", "/assets/pulse/textures/clickgui/pulse_ico.png");
      b("bell", "/assets/pulse/textures/clickgui/bell.png");
      b("warning", "/assets/pulse/textures/clickgui/warning.png");
      b("music", "/assets/pulse/textures/clickgui/music.png");
      b("track_cover", "/assets/pulse/textures/clickgui/example_group.png");
      b("arrows_left", "/assets/pulse/textures/clickgui/arrows_left.png");
      b("arrows_right", "/assets/pulse/textures/clickgui/arrows_right.png");
      b("pause", "/assets/pulse/textures/clickgui/pause.png");
      b("play_button", "/assets/pulse/textures/clickgui/play_button.png");
      b("potions", "/assets/pulse/textures/clickgui/potions.png");
      b("hotkeys", "/assets/pulse/textures/clickgui/hotkeys.png");
      b("cooldowns", "/assets/pulse/textures/clickgui/cooldowns.png");
      b("friends_overlay_bg", "/assets/pulse/textures/clickgui/friends_overlay_bg.png");
      b("shadow", "/assets/pulse/textures/shadow.png");
      b("vec_rad", "/assets/pulse/textures/keybind/vec_rad.png");
      b("kb_arrow", "/assets/pulse/textures/keybind/kb_arrow.png");
      b("kb_beam", "/assets/pulse/textures/keybind/kb_beam.png");
      b("kb_mouse_1", "/assets/pulse/textures/keybind/m1.png");
      b("kb_mouse_2", "/assets/pulse/textures/keybind/m2.png");
      b("kb_mouse_3", "/assets/pulse/textures/keybind/m3.png");
      b("kb_mouse_4", "/assets/pulse/textures/keybind/m4.png");
      b("kb_mouse_5", "/assets/pulse/textures/keybind/m5.png");
      b("kb_mouse_6", "/assets/pulse/textures/keybind/m6.png");
      b("kb_mouse_7", "/assets/pulse/textures/keybind/m7.png");
      b("kb_mouse_8", "/assets/pulse/textures/keybind/m8.png");
      b(MenuType.a.name().toLowerCase(), "/assets/pulse/textures/clickgui/modules.png");
      b(MenuType.b.name().toLowerCase(), "/assets/pulse/textures/clickgui/markers.png");
      b(MenuType.c.name().toLowerCase(), "/assets/pulse/textures/clickgui/friends.png");
      b(MenuType.d.name().toLowerCase(), "/assets/pulse/textures/clickgui/events.png");
      b(MenuType.e.name().toLowerCase(), "/assets/pulse/textures/clickgui/configs.png");
      b("absorption", "/assets/minecraft/textures/mob_effect/absorption.png");
      b("bad_omen", "/assets/minecraft/textures/mob_effect/bad_omen.png");
      b("blindness", "/assets/minecraft/textures/mob_effect/blindness.png");
      b("conduit_power", "/assets/minecraft/textures/mob_effect/conduit_power.png");
      b("dolphins_grace", "/assets/minecraft/textures/mob_effect/dolphins_grace.png");
      b("fire_resistance", "/assets/minecraft/textures/mob_effect/fire_resistance.png");
      b("glowing", "/assets/minecraft/textures/mob_effect/glowing.png");
      b("haste", "/assets/minecraft/textures/mob_effect/haste.png");
      b("health_boost", "/assets/minecraft/textures/mob_effect/health_boost.png");
      b("hero_of_the_village", "/assets/minecraft/textures/mob_effect/hero_of_the_village.png");
      b("hunger", "/assets/minecraft/textures/mob_effect/hunger.png");
      b("instant_damage", "/assets/minecraft/textures/mob_effect/instant_damage.png");
      b("instant_health", "/assets/minecraft/textures/mob_effect/instant_health.png");
      b("invisibility", "/assets/minecraft/textures/mob_effect/invisibility.png");
      b("jump_boost", "/assets/minecraft/textures/mob_effect/jump_boost.png");
      b("levitation", "/assets/minecraft/textures/mob_effect/levitation.png");
      b("luck", "/assets/minecraft/textures/mob_effect/luck.png");
      b("mining_fatigue", "/assets/minecraft/textures/mob_effect/mining_fatigue.png");
      b("nausea", "/assets/minecraft/textures/mob_effect/nausea.png");
      b("night_vision", "/assets/minecraft/textures/mob_effect/night_vision.png");
      b("poison", "/assets/minecraft/textures/mob_effect/poison.png");
      b("regeneration", "/assets/minecraft/textures/mob_effect/regeneration.png");
      b("resistance", "/assets/minecraft/textures/mob_effect/resistance.png");
      b("saturation", "/assets/minecraft/textures/mob_effect/saturation.png");
      b("slow_falling", "/assets/minecraft/textures/mob_effect/slow_falling.png");
      b("slowness", "/assets/minecraft/textures/mob_effect/slowness.png");
      b("speed", "/assets/minecraft/textures/mob_effect/speed.png");
      b("strength", "/assets/minecraft/textures/mob_effect/strength.png");
      b("unluck", "/assets/minecraft/textures/mob_effect/unluck.png");
      b("water_breathing", "/assets/minecraft/textures/mob_effect/water_breathing.png");
      b("weakness", "/assets/minecraft/textures/mob_effect/weakness.png");
      b("wither", "/assets/minecraft/textures/mob_effect/wither.png");
   }

   private static void a(String var0, String var1) {
      try {
         InputStream var2 = TextureRegistry.class.getResourceAsStream(var1);
         if (var2 == null) {
            Pulse.m().error("Не удалось найти текстуру: " + var1);
            return;
         }

         NativeImage var3 = NativeImage.read(var2);
         NativeImageBackedTexture var4 = new NativeImageBackedTexture(() -> var0, var3);
         Identifier var5 = Identifier.of("pulse", var0);
         MinecraftClient.getInstance().getTextureManager().registerTexture(var5, var4);
         aJ.put(var0, new TextureRegistry.TextureEntry(var5, var3.getWidth(), var3.getHeight()));
         var2.close();
      } catch (Exception var6) {
         Pulse.m().error("Не удалось загрузить текстуру: " + var1, (Throwable)var6);
      }
   }

   private static void b(String var0, String var1) {
      try {
         InputStream var2 = TextureRegistry.class.getResourceAsStream(var1);
         if (var2 == null) {
            Pulse.m().error("Не удалось найти текстуру: " + var1);
            return;
         }

         NativeImage var3 = NativeImage.read(var2);
         NativeImage var4 = a(var3);
         var3.close();
         NativeImageBackedTexture var5 = new NativeImageBackedTexture(() -> var0, var4);
         Identifier var6 = Identifier.of("pulse", var0);
         MinecraftClient.getInstance().getTextureManager().registerTexture(var6, var5);
         aJ.put(var0, new TextureRegistry.TextureEntry(var6, var4.getWidth(), var4.getHeight()));
         var2.close();
      } catch (Exception var7) {
         Pulse.m().error("Не удалось загрузить текстуру: " + var1, (Throwable)var7);
      }
   }

   private static NativeImage a(NativeImage var0) {
      int var1 = var0.getWidth();
      int var2 = var0.getHeight();
      NativeImage var3 = new NativeImage(var0.getFormat(), var1, var2, false);

      for (int var4 = 0; var4 < var1; var4++) {
         for (int var5 = 0; var5 < var2; var5++) {
            int var6 = var0.getColorArgb(var4, var5);
            var3.setColorArgb(var4, var2 - 1 - var5, var6);
         }
      }

      return var3;
   }

   public static Identifier a(String var0) {
      TextureRegistry.TextureEntry var1 = aJ.get(var0);
      if (var1 == null) {
         Pulse.m().error("Текстура не найдена: " + var0);
         return Identifier.of("minecraft", "textures/misc/unknown_server.png");
      } else {
         return var1.a();
      }
   }

   @Nullable
   public static TextureRegistry.TextureEntry b(String var0) {
      return aJ.get(var0);
   }

   @Environment(EnvType.CLIENT)
   public static class TextureEntry {
      private final Identifier a;
      private final int b;
      private final int c;

      public TextureEntry(Identifier var1, int var2, int var3) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
      }

      public Identifier a() {
         return this.a;
      }

      public int b() {
         return this.b;
      }

      public int c() {
         return this.c;
      }
   }
}
