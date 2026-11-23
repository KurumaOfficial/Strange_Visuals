package pulse.config.cloud;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import org.json.JSONArray;
import org.json.JSONObject;
import pulse.Pulse;
import pulse.config.ConfigData;
import pulse.config.ConfigMetadata;
import pulse.config.ConfigSerializer;
import pulse.services.tracker.v2.RealtimeSyncServiceV2;

@Environment(EnvType.CLIENT)
public class LocalConfigService extends CloudConfigService {
   private final Path root;
   private final Path indexFile;
   private final Path keysFile;
   private final Map<String, CloudConfigService.ConfigMeta> configs = new LinkedHashMap<>();
   private final Map<String, String> keys = new LinkedHashMap<>();
   private final List<CloudConfigService.PremiumConfigMeta> premium = new ArrayList<>();
   private ConfigData activeData = new ConfigData();
   private String activeName = "Default";
   private int activeVersion = 1;
   private boolean ready;
   private boolean dirty;
   private Runnable premiumListener;
   private final SecureRandom random = new SecureRandom();

   public LocalConfigService() {
      super((RealtimeSyncServiceV2)null);
      this.root = FabricLoader.getInstance().getConfigDir().resolve("pulse").resolve("configs");
      this.indexFile = this.root.resolve("index.json");
      this.keysFile = this.root.resolve("keys.json");
      this.load();
   }

   private Path fileFor(String name) {
      String safe = name.replaceAll("[^a-zA-Z0-9_.-]", "_");
      if (safe.isEmpty()) {
         safe = "config";
      }

      return this.root.resolve(safe + ".json");
   }

   private synchronized void load() {
      try {
         Files.createDirectories(this.root);
         this.configs.clear();
         this.keys.clear();
         if (Files.exists(this.indexFile)) {
            JSONObject index = new JSONObject(new String(Files.readAllBytes(this.indexFile), StandardCharsets.UTF_8));
            this.activeName = index.optString("active", "Default");
            this.activeVersion = index.optInt("activeVersion", 1);
            JSONArray list = index.optJSONArray("configs");
            if (list != null) {
               for (int i = 0; i < list.length(); i++) {
                  CloudConfigService.ConfigMeta meta = CloudConfigService.ConfigMeta.a(list.getJSONObject(i));
                  if (meta.c == null || meta.c.isEmpty() || "Unknown".equals(meta.c)) {
                     meta.c = author();
                  }

                  this.configs.put(meta.b, meta);
               }
            }
         }

         if (Files.exists(this.keysFile)) {
            JSONObject storedKeys = new JSONObject(new String(Files.readAllBytes(this.keysFile), StandardCharsets.UTF_8));
            for (String key : storedKeys.keySet()) {
               this.keys.put(key, storedKeys.getString(key));
            }
         }

         if (!this.configs.containsKey(this.activeName)) {
            CloudConfigService.ConfigMeta meta = new CloudConfigService.ConfigMeta();
            meta.b = this.activeName;
            meta.c = author();
            meta.d = true;
            meta.e = 1;
            meta.f = System.currentTimeMillis();
            meta.g = meta.f;
            this.configs.put(this.activeName, meta);
         }

         this.activeData = this.readConfig(this.activeName);
         this.ready = true;
         this.dirty = false;
      } catch (Exception var1) {
         Pulse.m().error("LocalConfigService: load failed", (Throwable)var1);
         this.activeData = new ConfigData();
         this.activeData.a(ConfigMetadata.a(this.activeName));
         this.ready = true;
      }
   }

   private static String author() {
      return Pulse.n() != null && Pulse.n().g() != null && !Pulse.n().g().isEmpty() ? Pulse.n().g() : "Локальный";
   }

   private ConfigData blank(String name) {
      ConfigData data = new ConfigData();
      data.a(ConfigMetadata.a(name));
      return data;
   }

   private ConfigData readConfig(String name) {
      Path file = this.fileFor(name);
      try {
         if (!Files.exists(file)) {
            return this.blank(name);
         }

         JSONObject wrapper = new JSONObject(new String(Files.readAllBytes(file), StandardCharsets.UTF_8));
         JSONObject payload = wrapper.optJSONObject("data");
         if (payload == null) {
            return this.blank(name);
         }

         ConfigData data = ConfigSerializer.a(payload.toString());
         return data != null ? data : this.blank(name);
      } catch (Exception var4) {
         Pulse.m().error("LocalConfigService: failed to read " + name, (Throwable)var4);
         return this.blank(name);
      }
   }

   private void writeConfig(String name, ConfigData data) {
      try {
         JSONObject wrapper = new JSONObject();
         wrapper.put("name", name);
         CloudConfigService.ConfigMeta meta = this.configs.get(name);
         wrapper.put("version", meta != null ? meta.e : 1);
         wrapper.put("data", new JSONObject(ConfigSerializer.a(data)));
         Files.write(this.fileFor(name), wrapper.toString().getBytes(StandardCharsets.UTF_8));
      } catch (Exception var4) {
         Pulse.m().error("LocalConfigService: failed to write " + name, (Throwable)var4);
      }
   }

   private synchronized void writeIndex() {
      try {
         Files.createDirectories(this.root);
         JSONObject index = new JSONObject();
         index.put("active", this.activeName);
         index.put("activeVersion", this.activeVersion);
         JSONArray list = new JSONArray();
         for (CloudConfigService.ConfigMeta meta : this.configs.values()) {
            JSONObject entry = new JSONObject();
            entry.put("id", meta.a);
            entry.put("name", meta.b);
            entry.put("author", meta.c);
            entry.put("isActive", meta.d);
            entry.put("version", meta.e);
            entry.put("createdAt", meta.g);
            entry.put("updatedAt", meta.f);
            list.put(entry);
         }

         index.put("configs", list);
         Files.write(this.indexFile, index.toString().getBytes(StandardCharsets.UTF_8));
         JSONObject storedKeys = new JSONObject();
         for (Map.Entry<String, String> entry : this.keys.entrySet()) {
            storedKeys.put(entry.getKey(), entry.getValue());
         }

         Files.write(this.keysFile, storedKeys.toString().getBytes(StandardCharsets.UTF_8));
         this.dirty = false;
      } catch (IOException var2) {
         Pulse.m().error("LocalConfigService: failed to write index", (Throwable)var2);
      }
   }

   private void ok(Runnable callback) {
      if (callback != null) {
         callback.run();
      }
   }

   private void fail(Consumer<String> callback, String message) {
      if (callback != null) {
         callback.accept(message);
      }
   }

   @Override
   public synchronized void a(JSONObject var1) {
      this.load();
   }

   @Override
   public synchronized void a(ConfigData data, Runnable success, Consumer<String> error) {
      try {
         this.activeData = data != null ? data : this.blank(this.activeName);
         this.writeConfig(this.activeName, this.activeData);
         CloudConfigService.ConfigMeta meta = this.configs.get(this.activeName);
         if (meta != null) {
            meta.f = System.currentTimeMillis();
            meta.e = ++this.activeVersion;
         }

         this.writeIndex();
         this.ok(success);
      } catch (Exception var5) {
         this.fail(error, var5.getMessage());
      }
   }

   @Override
   public synchronized void a(String name, Runnable success, Consumer<String> error) {
      if (!this.configs.containsKey(name)) {
         this.fail(error, "CONFIG_NOT_FOUND");
         return;
      }

      try {
         this.writeConfig(this.activeName, this.activeData);
         for (CloudConfigService.ConfigMeta meta : this.configs.values()) {
            meta.d = meta.b.equals(name);
         }

         this.activeName = name;
         CloudConfigService.ConfigMeta target = this.configs.get(name);
         this.activeVersion = target != null ? target.e : 1;
         this.activeData = this.readConfig(name);
         this.writeIndex();
         this.ok(success);
      } catch (Exception var5) {
         this.fail(error, var5.getMessage());
      }
   }

   @Override
   public synchronized void a(ConfigData data, String name, Runnable success, Consumer<String> error) {
      try {
         this.writeConfig(this.activeName, data != null ? data : this.activeData);
         CloudConfigService.ConfigMeta meta = this.configs.get(name);
         if (meta == null) {
            meta = new CloudConfigService.ConfigMeta();
            meta.b = name;
            meta.c = author();
            meta.e = 1;
            meta.f = System.currentTimeMillis();
            meta.g = meta.f;
            this.configs.put(name, meta);
         }

         meta.e++;
         meta.f = System.currentTimeMillis();
         this.activeName = name;
         this.activeVersion = meta.e;
         this.activeData = this.readConfig(name);
         for (CloudConfigService.ConfigMeta entry : this.configs.values()) {
            entry.d = entry.b.equals(name);
         }

         this.writeIndex();
         this.ok(success);
      } catch (Exception var6) {
         this.fail(error, var6.getMessage());
      }
   }

   @Override
   public synchronized void b(String name, Runnable success, Consumer<String> error) {
      if (this.configs.remove(name) == null) {
         this.fail(error, "CONFIG_NOT_FOUND");
         return;
      }

      try {
         Files.deleteIfExists(this.fileFor(name));
         this.keys.values().removeIf(name::equals);
         if (name.equals(this.activeName)) {
            this.activeName = this.configs.isEmpty() ? "Default" : this.configs.keySet().iterator().next();
            this.activeVersion = 1;
            this.activeData = this.readConfig(this.activeName);
            if (!this.configs.containsKey(this.activeName)) {
               CloudConfigService.ConfigMeta meta = new CloudConfigService.ConfigMeta();
               meta.b = this.activeName;
               meta.c = author();
               meta.d = true;
               meta.e = 1;
               meta.f = System.currentTimeMillis();
               meta.g = meta.f;
               this.configs.put(this.activeName, meta);
            }
         }

         this.writeIndex();
         this.ok(success);
      } catch (Exception var5) {
         this.fail(error, var5.getMessage());
      }
   }

   @Override
   public synchronized void a(String oldName, String newName, Runnable success, Consumer<String> error) {
      CloudConfigService.ConfigMeta meta = this.configs.remove(oldName);
      if (meta == null) {
         this.fail(error, "CONFIG_NOT_FOUND");
         return;
      }

      if (this.configs.containsKey(newName)) {
         this.configs.put(oldName, meta);
         this.fail(error, "Config already exists");
         return;
      }

      try {
         Path oldFile = this.fileFor(oldName);
         Path newFile = this.fileFor(newName);
         if (Files.exists(oldFile)) {
            Files.move(oldFile, newFile);
         }

         meta.b = newName;
         this.configs.put(newName, meta);
         if (oldName.equals(this.activeName)) {
            this.activeName = newName;
         }

         for (Map.Entry<String, String> entry : this.keys.entrySet()) {
            if (entry.getValue().equals(oldName)) {
               entry.setValue(newName);
            }
         }

         this.writeIndex();
         this.ok(success);
      } catch (Exception var7) {
         this.configs.put(oldName, meta);
         this.fail(error, var7.getMessage());
      }
   }

   @Override
   public synchronized void c(String name, Runnable success, Consumer<String> error) {
      if (this.configs.containsKey(name)) {
         this.fail(error, "Config already exists");
         return;
      }

      CloudConfigService.ConfigMeta meta = new CloudConfigService.ConfigMeta();
      meta.b = name;
      meta.c = author();
      meta.d = false;
      meta.e = 1;
      meta.f = System.currentTimeMillis();
      meta.g = meta.f;
      this.configs.put(name, meta);
      this.writeConfig(name, this.blank(name));
      this.writeIndex();
      this.ok(success);
   }

   @Override
   public synchronized void a(String name, int maxUsages, Integer expiresInHours, Integer count, Consumer<String> keyOut, Consumer<String> error) {
      try {
         byte[] bytes = new byte[16];
         this.random.nextBytes(bytes);
         String key = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
         int amount = count != null ? Math.max(1, Math.min(count, 20)) : 1;
         StringBuilder result = new StringBuilder();
         for (int i = 0; i < amount; i++) {
            if (i > 0) {
               result.append("\n");
            }

            String generated = key + "-" + i;
            this.keys.put(generated, name);
            result.append(generated);
         }

         this.writeIndex();
         if (keyOut != null) {
            keyOut.accept(result.toString());
         }
      } catch (Exception var8) {
         this.fail(error, var8.getMessage());
      }
   }

   @Override
   public synchronized void d(String key, Runnable success, Consumer<String> error) {
      String name = this.keys.get(key);
      if (name == null) {
         this.fail(error, "KEY_NOT_FOUND");
         return;
      }

      if (!this.configs.containsKey(name)) {
         CloudConfigService.ConfigMeta meta = new CloudConfigService.ConfigMeta();
         meta.b = name;
         meta.c = "Imported";
         meta.e = 1;
         meta.f = System.currentTimeMillis();
         meta.g = meta.f;
         this.configs.put(name, meta);
      }

      this.a(name, success, error);
   }

   @Override
   public synchronized List<CloudConfigService.PremiumConfigMeta> a() {
      return new ArrayList<>(this.premium);
   }

   @Override
   public synchronized void a(int id, Consumer<ConfigData> success, Consumer<String> error) {
      for (CloudConfigService.PremiumConfigMeta meta : this.premium) {
         if (meta.a == id) {
            this.fail(error, "CONFIG_NOT_FOUND");
            return;
         }
      }

      this.fail(error, "CONFIG_NOT_FOUND");
   }

   @Override
   public void a(Runnable callback) {
      this.premiumListener = callback;
   }

   @Override
   public synchronized void a(JSONArray array) {
      this.premium.clear();
      if (array != null) {
         for (int i = 0; i < array.length(); i++) {
            this.premium.add(CloudConfigService.PremiumConfigMeta.a(array.getJSONObject(i)));
         }
      }

      if (this.premiumListener != null) {
         this.premiumListener.run();
      }
   }

   @Override
   public synchronized ConfigData b() {
      return this.activeData;
   }

   @Override
   public synchronized String c() {
      return this.activeName;
   }

   @Override
   public synchronized int d() {
      return this.activeVersion;
   }

   @Override
   public synchronized List<String> e() {
      return new ArrayList<>(this.configs.keySet());
   }

   @Override
   public synchronized CloudConfigService.ConfigMeta a(String name) {
      return this.configs.get(name);
   }

   @Override
   public synchronized Collection<CloudConfigService.ConfigMeta> f() {
      return new ArrayList<>(this.configs.values());
   }

   @Override
   public synchronized boolean g() {
      return this.ready;
   }

   @Override
   public synchronized void h() {
      this.dirty = true;
   }

   @Override
   public synchronized boolean i() {
      return this.dirty;
   }

   @Override
   public synchronized void a(ConfigData data) {
      this.activeData = data;
   }

   @Override
   public synchronized boolean b(ConfigData data) {
      try {
         this.a(data, null, null);
         return true;
      } catch (Exception var3) {
         return false;
      }
   }

   @Override
   public synchronized void a(int version) {
      this.activeVersion = version;
   }
}
