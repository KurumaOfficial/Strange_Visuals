package aethereal;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import org.json.JSONArray;
import org.json.JSONObject;

public final class LocalConfigs {
   private static final Path directory = Path.of(System.getProperty("user.dir"), "configs", "pulse").toAbsolutePath().normalize();
   private static final String stateName = ".state.json";

   private LocalConfigs() {
   }

   private static Path file(String var0) throws IOException {
      if (var0 != null
         && !var0.isBlank()
         && var0.equals(var0.strip())
         && var0.length() <= 100
         && !var0.startsWith(".")
         && !var0.endsWith(".")
         && !var0.chars().anyMatch(var0x -> var0x < 32 || "<>:\"/\\|?*".indexOf(var0x) >= 0)) {
         String var1 = var0.split("\\.", 2)[0].toUpperCase(Locale.ROOT);
         if (var1.matches("CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9]")) {
            throw new IOException("Invalid configuration name");
         } else {
            Path var2 = directory.resolve(var0 + ".json").normalize();
            if (var2.getParent().equals(directory) && !Files.isSymbolicLink(var2)) {
               return var2;
            } else {
               throw new IOException("Invalid configuration path");
            }
         }
      } else {
         throw new IOException("Invalid configuration name");
      }
   }

   private static void prepare() throws IOException {
      Files.createDirectories(directory);
      if (Files.isSymbolicLink(directory)) {
         throw new IOException("Invalid configuration directory");
      }
   }

   private static JSONObject read(Path var0) throws IOException {
      if (!Files.isSymbolicLink(var0) && Files.size(var0) <= 16777216L) {
         return new JSONObject(Files.readString(var0, StandardCharsets.UTF_8));
      } else {
         throw new IOException("Invalid configuration file");
      }
   }

   private static void write(Path var0, JSONObject var1) throws IOException {
      prepare();
      Path var2 = Files.createTempFile(directory, ".write-", ".tmp");

      try {
         Files.writeString(var2, var1.toString(2) + "\n", StandardCharsets.UTF_8);

         try {
            Files.move(var2, var0, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var2);
      }
   }

   private static JSONObject state() throws IOException {
      prepare();
      Path var0 = directory.resolve(".state.json");
      return Files.isRegularFile(var0, LinkOption.NOFOLLOW_LINKS) ? read(var0) : new JSONObject().put("active", "Default").put("versions", new JSONObject());
   }

   private static int version(JSONObject var0, String var1) {
      return Math.max(1, var0.optJSONObject("versions") == null ? 1 : var0.getJSONObject("versions").optInt(var1, 1));
   }

   private static JSONObject versions(JSONObject var0) {
      JSONObject var1 = var0.optJSONObject("versions");
      if (var1 == null) {
         var0.put("versions", var1 = new JSONObject());
      }

      return var1;
   }

   private static List<String> names() throws IOException {
      prepare();
      ArrayList var0 = new ArrayList();

      try (Stream var1 = Files.list(directory)) {
         for (Path var3 : var1.toList()) {
            String var4 = var3.getFileName().toString();
            if (!var4.startsWith(".") && var4.endsWith(".json") && Files.isRegularFile(var3, LinkOption.NOFOLLOW_LINKS)) {
               String var5 = var4.substring(0, var4.length() - 5);
               file(var5);
               read(var3);
               var0.add(var5);
            }
         }
      }

      var0.sort(Comparator.comparing(var0x -> var0x.toLowerCase(Locale.ROOT)));
      return var0;
   }

   private static JSONObject metadata(String var0, JSONObject var1, JSONObject var2) {
      JSONObject var3 = var1.optJSONObject("metadata");
      if (var3 == null) {
         var3 = new JSONObject();
      }

      return new JSONObject()
         .put("id", var0.hashCode() & 2147483647)
         .put("name", var0)
         .put("author", var3.optString("author", "Local"))
         .put("isActive", var0.equals(var2.optString("active", "Default")))
         .put("version", version(var2, var0))
         .put("createdAt", var3.optLong("createdAt", 0L))
         .put("updatedAt", var3.optLong("updatedAt", 0L));
   }

   private static JSONArray list(JSONObject var0) throws IOException {
      JSONArray var1 = new JSONArray();

      for (String var3 : names()) {
         var1.put(metadata(var3, read(file(var3)), var0));
      }

      return var1;
   }

   private static Object invoke(Class<?> var0, Object var1, String var2, Class<?>[] var3, Object... var4) throws Exception {
      Method var5 = var0.getDeclaredMethod(var2, var3);
      var5.setAccessible(true);

      try {
         return var5.invoke(var1, var4);
      } catch (InvocationTargetException var9) {
         if (var9.getCause() instanceof Exception var10) {
            throw var10;
         } else if (var9.getCause() instanceof Error var7) {
            throw var7;
         } else {
            throw var9;
         }
      }
   }

   private static JSONObject initialDocument() throws Exception {
      ClassLoader var0 = LocalConfigs.class.getClassLoader();
      Class var1 = Class.forName("pulse.aW", true, var0);
      Class var2 = Class.forName("pulse.aX", true, var0);
      Class var3 = Class.forName("pulse.aY", true, var0);
      Object var4 = invoke(var2, null, "a", new Class[]{String.class}, "Default");
      Object var5 = var1.getConstructor(var2).newInstance(var4);
      return new JSONObject((String)invoke(var3, null, "a", new Class[]{var1}, var5));
   }

   private static JSONObject document(Object var0, String var1) throws Exception {
      JSONObject var2 = var0 instanceof JSONObject var3 ? new JSONObject(var3.toString()) : new JSONObject(String.valueOf(var0));
      Class var7 = Class.forName("pulse.aY", true, LocalConfigs.class.getClassLoader());
      Object var4 = invoke(var7, null, "a", new Class[]{String.class}, var2.toString());
      if (var4 == null) {
         throw new IOException("Invalid configuration data");
      } else {
         var2 = new JSONObject((String)invoke(var7, null, "a", new Class[]{var4.getClass()}, var4));
         JSONObject var5 = var2.optJSONObject("metadata");
         if (var5 == null) {
            var2.put("metadata", var5 = new JSONObject());
         }

         var5.put("name", var1);
         return var2;
      }
   }

   private static JSONObject bootstrap() throws Exception {
      JSONObject var0 = state();
      List var1 = names();
      if (var1.isEmpty()) {
         write(file("Default"), initialDocument());
         versions(var0).put("Default", 1);
         var0.put("active", "Default");
      } else if (!var1.contains(var0.optString("active", "Default"))) {
         var0.put("active", var1.get(0));
      }

      write(directory.resolve(".state.json"), var0);
      String var2 = var0.getString("active");
      JSONObject var3 = new JSONObject().put("name", var2).put("version", version(var0, var2)).put("data", read(file(var2)));
      return new JSONObject().put("configsMeta", list(var0)).put("activeConfig", var3).put("premiumConfigs", new JSONArray());
   }

   public static synchronized void initialize(Object var0) {
      try {
         invoke(var0.getClass(), var0, "a", new Class[]{JSONObject.class}, bootstrap());
      } catch (Exception var2) {
         throw new IllegalStateException("Cannot load local configurations", var2);
      }
   }

   private static JSONObject error(String var0) {
      return new JSONObject().put("ok", false).put("error", var0);
   }

   private static JSONObject result(String var0, JSONObject var1, int var2) {
      JSONObject var3 = new JSONObject().put("name", var0).put("configData", var1).put("version", var2).put("newVersion", var2);
      return new JSONObject()
         .put("ok", true)
         .put("data", var3)
         .put("version", var2)
         .put("newVersion", var2)
         .put("config", new JSONObject().put("name", var0).put("data", var1).put("version", var2));
   }

   private static JSONObject save(JSONObject var0, JSONObject var1, boolean var2) throws Exception {
      String var3 = var0.optString("name", var1.optString("active", "Default"));
      Path var4 = file(var3);
      boolean var5 = Files.isRegularFile(var4, LinkOption.NOFOLLOW_LINKS);
      if (var0.optBoolean("createNew") && var5) {
         return error("ALREADY_EXISTS");
      } else {
         int var6 = var5 ? version(var1, var3) : 0;
         int var7 = var0.optInt("baseVersion", var6);
         if (var5 && var7 > 0 && var7 != var6) {
            return error("CONFLICT").put("serverVersion", var6).put("data", read(var4));
         } else {
            JSONObject var8 = document(var0.get("data"), var3);
            int var9 = var6 + 1;
            write(var4, var8);
            versions(var1).put(var3, var9);
            if (var2) {
               var1.put("active", var3);
            }

            write(directory.resolve(".state.json"), var1);
            return result(var3, var8, var9);
         }
      }
   }

   public static synchronized CompletableFuture<?> request(int var0, int var1, JSONObject var2) {
      if (var0 != 20 && var0 != 22 && var0 != 23 && var0 != 24 && var0 != 25 && var0 != 29) {
         return LocalMode.unavailable();
      } else {
         try {
            JSONObject var3 = state();

            return CompletableFuture.completedFuture(switch (var0) {
               case 20 -> new JSONObject().put("ok", true).put("configs", list(var3));
               default -> throw new AssertionError();
               case 22 -> save(var2, var3, false);
               case 23 -> {
                  if (var2.has("data") && !var2.isNull("data")) {
                     yield save(var2, var3, true);
                  } else {
                     String var14 = var2.getString("name");
                     Path var17 = file(var14);
                     if (!Files.isRegularFile(var17, LinkOption.NOFOLLOW_LINKS)) {
                        yield error("NOT_FOUND");
                     } else {
                        JSONObject var18 = read(var17);
                        var3.put("active", var14);
                        write(directory.resolve(".state.json"), var3);
                        yield result(var14, var18, version(var3, var14));
                     }
                  }
               }
               case 24 -> {
                  String var13 = var2.getString("name");
                  Path var16 = file(var13);
                  if (!Files.isRegularFile(var16, LinkOption.NOFOLLOW_LINKS)) {
                     yield error("NOT_FOUND");
                  } else if (names().size() == 1) {
                     yield error("LAST_CONFIG");
                  } else {
                     Files.delete(var16);
                     versions(var3).remove(var13);
                     if (var13.equals(var3.optString("active"))) {
                        var3.put("active", names().get(0));
                     }

                     write(directory.resolve(".state.json"), var3);
                     yield new JSONObject().put("ok", true);
                  }
               }
               case 25 -> {
                  String var12 = var2.getString("oldName");
                  String var15 = var2.getString("newName");
                  Path var7 = file(var12);
                  Path var8 = file(var15);
                  if (!Files.isRegularFile(var7, LinkOption.NOFOLLOW_LINKS)) {
                     yield error("NOT_FOUND");
                  } else if (Files.exists(var8)) {
                     yield error("ALREADY_EXISTS");
                  } else {
                     JSONObject var9 = document(read(var7), var15);
                     write(var8, var9);
                     Files.delete(var7);
                     int var10 = version(var3, var12);
                     versions(var3).remove(var12);
                     versions(var3).put(var15, var10);
                     if (var12.equals(var3.optString("active"))) {
                        var3.put("active", var15);
                     }

                     write(directory.resolve(".state.json"), var3);
                     yield result(var15, var9, var10);
                  }
               }
               case 29 -> {
                  String var5 = var2.getString("name");
                  Path var6 = file(var5);
                  yield Files.isRegularFile(var6, LinkOption.NOFOLLOW_LINKS) ? result(var5, read(var6), version(var3, var5)) : error("NOT_FOUND");
               }
            });
         } catch (Exception var11) {
            return CompletableFuture.completedFuture(
               error("LOCAL_CONFIG_ERROR").put("message", var11.getMessage() == null ? "Invalid configuration" : var11.getMessage())
            );
         }
      }
   }

   public static JSONObject response(int var0, int var1, JSONObject var2) {
      CompletableFuture var3 = request(var0, var1, var2);
      return var3.isCancelled() ? error("UNAVAILABLE") : (JSONObject)var3.getNow(null);
   }
}
