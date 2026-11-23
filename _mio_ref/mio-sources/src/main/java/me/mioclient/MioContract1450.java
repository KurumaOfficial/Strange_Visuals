package me.mioclient;

import com.google.gson.JsonElement;

public interface MioContract1450 {
   JsonElement toJson();

   void fromJson(JsonElement var1);

   default String getConfigName() {
      return "";
   }
}
