package me.mioclient;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.item.Item;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

public abstract class MioType1460 implements JsonDeserializer, JsonSerializer {
   protected Object m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(String var1) {
      DefaultedRegistry var10000 = Registries.ITEM;
      String var2 = var1;
      Identifier var4 = Identifier.of(var2);
      DefaultedRegistry var3 = var10000;
      return var3.get(var4);
   }

   protected Optional m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(Object var1) {
      Item var3 = (Item)var1;
      DefaultedRegistry var2 = Registries.ITEM;
      Optional var10000 = ((Registry)var2).getKey(var3);
      Function<RegistryKey, String> lambdaLocal5 = var0 -> {
         RegistryKey var1x = var0;
         Identifier var2x = var1x.getValue();
         return var2x.toString();
      };
      Optional var4 = var10000;
      return var4.map(lambdaLocal5);
   }

   @Override
   public JsonElement serialize(Object var1, Type var2, JsonSerializationContext var3) {
      Object var5 = var1;
      MioType1460 var4 = this;
      Optional var10000 = var4.m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(var5);
      Function<String, JsonPrimitive> lambdaLocal7 = JsonPrimitive::new;
      Optional var6 = var10000;
      var10000 = var6.map(lambdaLocal7);
      Class<JsonElement> var8 = JsonElement.class;
      Function<JsonPrimitive, JsonElement> lambdaLocal10 = JsonElement.class::cast;
      Optional var9 = var10000;
      var10000 = var9.map(lambdaLocal10);
      JsonNull var12 = JsonNull.INSTANCE;
      Optional var11 = var10000;
      return ((com.google.gson.JsonElement) (java.lang.Object) (var11.orElse(var12)));
   }

   @Override
   public Object deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonElement var4 = var1;
      String var6 = var4.getAsString();
      MioType1460 var5 = this;
      return var5.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(var6);
   }

   public static final class MioType1461 extends MioType1460 {
   }

   public static final class MioType1462 extends MioType1460 {
   }
}
