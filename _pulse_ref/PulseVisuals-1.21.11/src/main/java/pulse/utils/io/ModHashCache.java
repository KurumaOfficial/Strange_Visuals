package pulse.utils.io;

import java.io.File;
import java.io.InputStream;
import java.lang.management.ManagementFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.jar.Attributes;
import java.util.jar.Manifest;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.ModMetadata;
import org.json.JSONArray;
import org.json.JSONObject;
import pulse.Pulse;

@Environment(EnvType.CLIENT)
public final class ModHashCache {
   private static final int a = 90112;
   private static final int b = 500;
   private static volatile ModHashCache c;
   private static volatile Thread d;
   private final List<JSONObject> e;
   private final List<JSONObject> f;
   private final List<JSONObject> g;
   private final String[] h;
   private final String[] i;
   private final Map<String, String[]> j = new HashMap<>();

   private ModHashCache() {
      this.e = this.f();
      HashSet var1 = new HashSet<>();

      for (JSONObject var3 : this.e) {
         String var4 = var3.optString("path", "");
         if (!var4.isEmpty()) {
            var1.add(var4);
         }
      }

      this.f = this.g();

      for (JSONObject var8 : this.f) {
         String var11 = var8.optString("path", "");
         if (!var11.isEmpty()) {
            var1.add(var11);
         }
      }

      this.g = this.a(var1);
      this.i = b(a(this.g, "file", "size", "sha256"));
      this.h = b(a(this.e, "id", "ver", "sha256"));

      for (JSONObject var9 : this.e) {
         var9.remove("path");
      }

      for (JSONObject var10 : this.f) {
         var10.remove("path");
      }
   }

   public static void a() {
      if (c == null && d == null) {
         synchronized (ModHashCache.class) {
            if (c == null && d == null) {
               Thread var1 = new Thread(() -> {
                  try {
                     c = new ModHashCache();
                  } catch (Throwable var4) {
                     Pulse.m().warn("ModHashCache: build failed: {}", var4.getMessage());
                  } finally {
                     d = null;
                  }
               }, "pulse-mod-inventory");
               var1.setDaemon(true);
               var1.setPriority(1);
               d = var1;
               var1.start();
            }
         }
      }
   }

   public static ModHashCache b() {
      return c;
   }

   public static ModHashCache c() {
      if (c == null) {
         synchronized (ModHashCache.class) {
            if (c == null) {
               c = new ModHashCache();
            }
         }
      }

      return c;
   }

   public JSONObject d() {
      JSONObject var1 = new JSONObject();
      var1.put("v", 2);
      var1.put("modsHash", this.h[1]);
      var1.put("modsHashSha1", this.h[0]);
      var1.put("modsHashSha512", this.h[2]);
      var1.put("libsHash", this.i[1]);
      var1.put("libsHashSha1", this.i[0]);
      var1.put("libsHashSha512", this.i[2]);
      ArrayList var2 = new ArrayList<>();

      for (JSONObject var4 : this.e) {
         if (!a(var4.optString("id", ""))) {
            var2.add(var4);
         }
      }

      int var5 = 90112;
      var5 = a(var1, "mods", var2, var5);
      var5 = a(var1, "files", this.f, var5);
      a(var1, "libs", this.g, var5);
      return var1;
   }

   private static int a(JSONObject var0, String var1, List<JSONObject> var2, int var3) {
      JSONArray var4 = new JSONArray();
      int var5 = 2;
      boolean var6 = false;

      for (JSONObject var8 : var2) {
         int var9 = var8.toString().getBytes(StandardCharsets.UTF_8).length + 1;
         if (var5 + var9 > var3) {
            var6 = true;
            break;
         }

         var4.put(var8);
         var5 += var9;
      }

      var0.put(var1, var4);
      var0.put(var1 + "Count", var2.size());
      if (var6) {
         var0.put(var1 + "Truncated", true);
      }

      return var3 - var5;
   }

   public String e() {
      return this.h[1];
   }

   private List<JSONObject> f() {
      ArrayList<JSONObject> var1 = new ArrayList<>();

      try {
         for (ModContainer var3 : FabricLoader.getInstance().getAllMods()) {
            try {
               ModMetadata var4 = var3.getMetadata();
               JSONObject var5 = new JSONObject();
               var5.put("id", var4.getId());
               var5.put("name", var4.getName());
               var5.put("ver", var4.getVersion().getFriendlyString());
               Path var6 = a(var3);
               if (var6 != null) {
                  a(var5, this.a(var6));
                  var5.put("file", var6.getFileName().toString());

                  try {
                     var5.put("size", Files.size(var6));
                  } catch (Throwable var8) {
                  }

                  b(var5, var6);
                  var5.put("path", c(var6));
               } else {
                  a(var5, new String[]{"", "", ""});
               }

               var1.add(var5);
            } catch (Throwable var9) {
            }
         }
      } catch (Throwable var10) {
         Pulse.m().warn("ModHashCache: enumeration failed: {}", var10.getMessage());
      }

      return var1;
   }

   private static Path a(ModContainer var0) {
      try {
         for (Path var2 : var0.getOrigin().getPaths()) {
            if (var2 != null && Files.isRegularFile(var2)) {
               return var2;
            }
         }
      } catch (Throwable var3) {
      }

      return null;
   }

   private static boolean a(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         switch (var0) {
            case "minecraft":
            case "java":
            case "fabricloader":
            case "fabric":
            case "mixinextras":
               return true;
            default:
               return var0.startsWith("fabric-") || var0.startsWith("fabric_");
         }
      } else {
         return false;
      }
   }

   private List<JSONObject> g() {
      ArrayList<JSONObject> var1 = new ArrayList<>();

      try {
         Path var2 = FabricLoader.getInstance().getGameDir();
         this.a(var2.resolve("mods"), "mods", var1, 1);
         this.a(var2.resolve("usermods"), "usermods", var1, 2);
         var1.sort((var0, var1x) -> {
            int var2x = var0.optString("dir", "").compareToIgnoreCase(var1x.optString("dir", ""));
            return var2x != 0 ? var2x : var0.optString("file", "").compareToIgnoreCase(var1x.optString("file", ""));
         });
      } catch (Throwable var3) {
         Pulse.m().warn("ModHashCache: scan mods folder failed: {}", var3.getMessage());
      }

      return var1;
   }

   private void a(Path var1, String var2, List<JSONObject> var3, int var4) {
      if (var4 > 0 && Files.isDirectory(var1)) {
         try (DirectoryStream<Path> var5 = Files.newDirectoryStream(var1)) {
            for (Path var7 : var5) {
               try {
                  if (var3.size() >= 500) {
                     return;
                  }

                  if (Files.isDirectory(var7)) {
                     this.a(var7, var2 + "/" + var7.getFileName(), var3, var4 - 1);
                  } else if (Files.isRegularFile(var7)) {
                     JSONObject var8 = new JSONObject();
                     var8.put("dir", var2);
                     var8.put("file", var7.getFileName().toString());
                     var8.put("size", Files.size(var7));
                     a(var8, this.a(var7));
                     b(var8, var7);
                     var8.put("path", c(var7));
                     var3.add(var8);
                  }
               } catch (Throwable var10) {
               }
            }
         } catch (Throwable var12) {
         }
      }
   }

   private List<JSONObject> a(Set<String> var1) {
      ArrayList<JSONObject> var2 = new ArrayList<>();
      HashSet var3 = new HashSet<>(var1);

      try {
         this.a(System.getProperty("java.class.path"), "cp", var3, var2);
         this.a(System.getProperty("jdk.module.path"), "mp", var3, var2);

         for (String var5 : h()) {
            if (var5 != null) {
               if (var5.startsWith("-javaagent:")) {
                  String var6 = var5.substring("-javaagent:".length());
                  int var7 = var6.indexOf(61);
                  if (var7 > 0) {
                     var6 = var6.substring(0, var7);
                  }

                  this.a(Paths.get(var6), "agent", var3, var2);
               } else if (var5.startsWith("-Xbootclasspath/a:")) {
                  this.a(var5.substring("-Xbootclasspath/a:".length()), "boot", var3, var2);
               }
            }
         }

         var2.sort((var0, var1x) -> var0.optString("file", "").compareToIgnoreCase(var1x.optString("file", "")));
      } catch (Throwable var8) {
         Pulse.m().warn("ModHashCache: scan libraries failed: {}", var8.getMessage());
      }

      return var2;
   }

   private void a(String var1, String var2, Set<String> var3, List<JSONObject> var4) {
      if (var1 != null && !var1.isEmpty()) {
         for (String var8 : var1.split(Pattern.quote(File.pathSeparator))) {
            if (var8 != null && !var8.trim().isEmpty()) {
               try {
                  this.a(Paths.get(var8.trim()), var2, var3, var4);
               } catch (Throwable var10) {
               }
            }
         }
      }
   }

   private void a(Path var1, String var2, Set<String> var3, List<JSONObject> var4) {
      try {
         if (!Files.isRegularFile(var1)) {
            return;
         }

         String var5 = c(var1);
         if (!var3.add(var5)) {
            return;
         }

         JSONObject var6 = new JSONObject();
         var6.put("file", var1.getFileName().toString());
         var6.put("size", Files.size(var1));
         var6.put("src", var2);
         a(var6, this.a(var1));
         a(var6, var1);
         var4.add(var6);
      } catch (Throwable var7) {
      }
   }

   private String[] a(Path var1) {
      String var2 = c(var1);
      String[] var3 = this.j.get(var2);
      if (var3 != null) {
         return var3;
      } else {
         String[] var4 = b(var1);
         this.j.put(var2, var4);
         return var4;
      }
   }

   private static String[] b(Path var0) {
      try {
         String[] var7;
         try (InputStream var1 = Files.newInputStream(var0)) {
            MessageDigest var2 = MessageDigest.getInstance("SHA-1");
            MessageDigest var3 = MessageDigest.getInstance("SHA-256");
            MessageDigest var4 = MessageDigest.getInstance("SHA-512");
            byte[] var5 = new byte[65536];

            int var6;
            while ((var6 = var1.read(var5)) > 0) {
               var2.update(var5, 0, var6);
               var3.update(var5, 0, var6);
               var4.update(var5, 0, var6);
            }

            var7 = new String[]{a(var2.digest()), a(var3.digest()), a(var4.digest())};
         }

         return var7;
      } catch (Throwable var10) {
         return new String[]{"", "", ""};
      }
   }

   private static String[] b(String var0) {
      byte[] var1 = var0.getBytes(StandardCharsets.UTF_8);
      return new String[]{a("SHA-1", var1), a("SHA-256", var1), a("SHA-512", var1)};
   }

   private static String a(String var0, byte[] var1) {
      try {
         return a(MessageDigest.getInstance(var0).digest(var1));
      } catch (Exception var3) {
         return "";
      }
   }

   private static void a(JSONObject var0, String[] var1) {
      var0.put("sha1", var1[0]);
      var0.put("sha256", var1[1]);
      var0.put("sha512", var1[2]);
   }

   private static String a(Collection<JSONObject> var0, String var1, String var2, String var3) {
      ArrayList var4 = new ArrayList<>();

      for (JSONObject var6 : var0) {
         var4.add(var6.opt(var1) + "|" + var6.opt(var2) + "|" + var6.optString(var3, ""));
      }

      Collections.sort(var4);
      return String.join("\n", var4);
   }

   private static String a(byte[] var0) {
      StringBuilder var1 = new StringBuilder(var0.length * 2);

      for (byte var5 : var0) {
         String var6 = Integer.toHexString(255 & var5);
         if (var6.length() == 1) {
            var1.append('0');
         }

         var1.append(var6);
      }

      return var1.toString();
   }

   private static String c(Path var0) {
      try {
         return var0.toRealPath().toString();
      } catch (Throwable var2) {
         return var0.toAbsolutePath().normalize().toString();
      }
   }

   private static List<String> h() {
      try {
         return ManagementFactory.getRuntimeMXBean().getInputArguments();
      } catch (Throwable var1) {
         return Collections.emptyList();
      }
   }

   private static void a(JSONObject var0, Path var1) {
      try (ZipFile var2 = new ZipFile(var1.toFile())) {
         a(var0, var2);
         b(var0, var2);
      } catch (Throwable var7) {
      }
   }

   private static void b(JSONObject var0, Path var1) {
      try (ZipFile var2 = new ZipFile(var1.toFile())) {
         b(var0, var2);
      } catch (Throwable var7) {
      }
   }

   private static void a(JSONObject var0, ZipFile var1) {
      try {
         ZipEntry var2 = var1.getEntry("META-INF/MANIFEST.MF");
         if (var2 == null) {
            return;
         }

         Manifest var3;
         try (InputStream var4 = var1.getInputStream(var2)) {
            var3 = new Manifest(var4);
         }

         Attributes var11 = var3.getMainAttributes();
         String var5 = a(
            var11.getValue("Implementation-Title"),
            var11.getValue("Bundle-SymbolicName"),
            var11.getValue("Automatic-Module-Name"),
            var11.getValue("Specification-Title")
         );
         String var6 = a(var11.getValue("Implementation-Version"), var11.getValue("Bundle-Version"), var11.getValue("Specification-Version"));
         if (var5 != null) {
            var0.put("name", a(var5, 128));
         }

         if (var6 != null) {
            var0.put("ver", a(var6, 64));
         }

         String var7 = a(var11.getValue("Premain-Class"), var11.getValue("Agent-Class"));
         if (var7 != null) {
            var0.put("agentClass", a(var7, 200));
         }
      } catch (Throwable var10) {
      }
   }

   private static void b(JSONObject var0, ZipFile var1) {
      try {
         Enumeration var2 = var1.entries();

         while (var2.hasMoreElements()) {
            ZipEntry var3 = (ZipEntry)var2.nextElement();
            String var4 = var3.getName();
            if (var4 != null && var4.startsWith("META-INF/")) {
               String var5 = var4.toUpperCase(Locale.ROOT);
               if (var5.endsWith(".RSA") || var5.endsWith(".DSA") || var5.endsWith(".EC")) {
                  try {
                     try (InputStream var6 = var1.getInputStream(var3)) {
                        CertificateFactory var7 = CertificateFactory.getInstance("X.509");
                        ArrayList var8 = new ArrayList<>();

                        for (Certificate var10 : var7.generateCertificates(var6)) {
                           if (var10 instanceof X509Certificate) {
                              var8.add((X509Certificate)var10);
                           }
                        }

                        X509Certificate var15 = a(var8);
                        if (var15 == null) {
                           continue;
                        }

                        var0.put("signer", a(var15.getSubjectX500Principal().getName(), 256));
                        var0.put("signerIssuer", a(var15.getIssuerX500Principal().getName(), 256));
                        var0.put("signerSha256", a("SHA-256", var15.getEncoded()));
                     }

                     return;
                  } catch (Throwable var13) {
                  }
               }
            }
         }
      } catch (Throwable var14) {
      }
   }

   private static X509Certificate a(List<X509Certificate> var0) {
      if (var0.isEmpty()) {
         return null;
      } else {
         HashSet var1 = new HashSet<>();

         for (X509Certificate var3 : var0) {
            var1.add(var3.getIssuerX500Principal().getName());
         }

         for (X509Certificate var5 : var0) {
            if (!var1.contains(var5.getSubjectX500Principal().getName())) {
               return var5;
            }
         }

         return (X509Certificate)var0.get(0);
      }
   }

   private static String a(String... var0) {
      for (String var4 : var0) {
         if (var4 != null && !var4.trim().isEmpty()) {
            return var4.trim();
         }
      }

      return null;
   }

   private static String a(String var0, int var1) {
      if (var0 == null) {
         return "";
      } else {
         return var0.length() <= var1 ? var0 : var0.substring(0, var1);
      }
   }
}
