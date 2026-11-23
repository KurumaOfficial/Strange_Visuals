package com.jagrosh.discordipc.entities;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Objects;

public class RichPresence {
   private static final int MIN_ALLOWED_BUTTONS = 1;
   private static final int MAX_ALLOWED_BUTTONS = 2;
   private final ActivityType activityType;
   private final StatusDisplayType statusDisplayType;
   private final String state;
   private final String stateUrl;
   private final String details;
   private final String detailsUrl;
   private final String name;
   private final long startTimestamp;
   private final long endTimestamp;
   private final String largeImageKey;
   private final String largeImageText;
   private final String largeImageUrl;
   private final String smallImageKey;
   private final String smallImageText;
   private final String smallImageUrl;
   private final String partyId;
   private final int partySize;
   private final int partyMax;
   private final PartyPrivacy partyPrivacy;
   private final String matchSecret;
   private final String joinSecret;
   private final String spectateSecret;
   private final JsonArray buttons;
   private final boolean instance;

   public RichPresence(
      ActivityType var1,
      StatusDisplayType var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      long var8,
      long var10,
      String var12,
      String var13,
      String var14,
      String var15,
      String var16,
      String var17,
      String var18,
      int var19,
      int var20,
      PartyPrivacy var21,
      String var22,
      String var23,
      String var24,
      JsonArray var25,
      boolean var26
   ) {
      this.activityType = var1;
      this.statusDisplayType = var2;
      this.state = var3;
      this.stateUrl = var4;
      this.details = var5;
      this.detailsUrl = var6;
      this.name = var7;
      this.startTimestamp = var8;
      this.endTimestamp = var10;
      this.largeImageKey = var12;
      this.largeImageText = var13;
      this.largeImageUrl = var14;
      this.smallImageKey = var15;
      this.smallImageText = var16;
      this.smallImageUrl = var17;
      this.partyId = var18;
      this.partySize = var19;
      this.partyMax = var20;
      this.partyPrivacy = var21;
      this.matchSecret = var22;
      this.joinSecret = var23;
      this.spectateSecret = var24;
      this.buttons = var25;
      this.instance = var26;
   }

   public JsonObject toJson() {
      JsonObject var1 = new JsonObject();
      JsonObject var2 = new JsonObject();
      JsonObject var3 = new JsonObject();
      JsonObject var4 = new JsonObject();
      JsonObject var5 = new JsonObject();
      if (this.startTimestamp > 0L) {
         var1.addProperty("start", this.startTimestamp);
         if (this.endTimestamp > this.startTimestamp) {
            var1.addProperty("end", this.endTimestamp);
         }
      }

      if (this.largeImageKey != null && !this.largeImageKey.isEmpty()) {
         var2.addProperty("large_image", this.largeImageKey);
         if (this.largeImageText != null && !this.largeImageText.isEmpty()) {
            var2.addProperty("large_text", this.largeImageText);
         }

         if (this.largeImageUrl != null && !this.largeImageUrl.isEmpty()) {
            var2.addProperty("large_url", this.largeImageUrl);
         }
      }

      if (this.smallImageKey != null && !this.smallImageKey.isEmpty()) {
         var2.addProperty("small_image", this.smallImageKey);
         if (this.smallImageText != null && !this.smallImageText.isEmpty()) {
            var2.addProperty("small_text", this.smallImageText);
         }

         if (this.smallImageUrl != null && !this.smallImageUrl.isEmpty()) {
            var2.addProperty("small_url", this.smallImageUrl);
         }
      }

      if (this.partyId != null && !this.partyId.isEmpty() || this.partySize > 0 && this.partyMax > 0) {
         if (this.partyId != null && !this.partyId.isEmpty()) {
            var3.addProperty("id", this.partyId);
         }

         JsonArray var6 = new JsonArray();
         if (this.partySize > 0) {
            var6.add(new JsonPrimitive(this.partySize));
            if (this.partyMax >= this.partySize) {
               var6.add(new JsonPrimitive(this.partyMax));
            }
         }

         var3.add("size", var6);
         var3.add("privacy", new JsonPrimitive(this.partyPrivacy.ordinal()));
      }

      if (this.joinSecret != null && !this.joinSecret.isEmpty()) {
         var4.addProperty("join", this.joinSecret);
      }

      if (this.spectateSecret != null && !this.spectateSecret.isEmpty()) {
         var4.addProperty("spectate", this.spectateSecret);
      }

      if (this.matchSecret != null && !this.matchSecret.isEmpty()) {
         var4.addProperty("match", this.matchSecret);
      }

      var5.addProperty("type", this.activityType.ordinal());
      var5.addProperty("status_display_type", this.statusDisplayType.ordinal());
      if (this.state != null && !this.state.isEmpty()) {
         var5.addProperty("state", this.state);
         if (this.stateUrl != null && !this.stateUrl.isEmpty()) {
            var5.addProperty("state_url", this.stateUrl);
         }
      }

      if (this.details != null && !this.details.isEmpty()) {
         var5.addProperty("details", this.details);
         if (this.detailsUrl != null && !this.detailsUrl.isEmpty()) {
            var5.addProperty("details_url", this.detailsUrl);
         }
      }

      if (this.name != null && !this.name.isEmpty()) {
         var5.addProperty("name", this.name);
      }

      if (var1.has("start")) {
         var5.add("timestamps", var1);
      }

      if (var2.has("large_image")) {
         var5.add("assets", var2);
      }

      if (var3.has("id")) {
         var5.add("party", var3);
      }

      if (var4.has("join") || var4.has("spectate") || var4.has("match")) {
         var5.add("secrets", var4);
      }

      if (this.buttons != null && !this.buttons.isJsonNull() && this.buttons.size() >= 1 && this.buttons.size() <= 2) {
         var5.add("buttons", this.buttons);
      }

      var5.addProperty("instance", this.instance);
      return var5;
   }

   public String toDecodedJson(String var1) {
      try {
         return new String(this.toJson().toString().getBytes(var1));
      } catch (Exception var3) {
         return this.toJson().toString();
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof RichPresence)) {
         return false;
      }

      RichPresence var2 = (RichPresence)var1;
      return this == var2
         || Objects.equals(this.activityType, var2.activityType)
            && Objects.equals(this.statusDisplayType, var2.statusDisplayType)
            && Objects.equals(this.state, var2.state)
            && Objects.equals(this.stateUrl, var2.stateUrl)
            && Objects.equals(this.details, var2.details)
            && Objects.equals(this.detailsUrl, var2.detailsUrl)
            && Objects.equals(this.name, var2.name)
            && Objects.equals(this.startTimestamp, var2.startTimestamp)
            && Objects.equals(this.endTimestamp, var2.endTimestamp)
            && Objects.equals(this.largeImageKey, var2.largeImageKey)
            && Objects.equals(this.largeImageText, var2.largeImageText)
            && Objects.equals(this.largeImageUrl, var2.largeImageUrl)
            && Objects.equals(this.smallImageKey, var2.smallImageKey)
            && Objects.equals(this.smallImageText, var2.smallImageText)
            && Objects.equals(this.smallImageUrl, var2.smallImageUrl)
            && Objects.equals(this.partyId, var2.partyId)
            && Objects.equals(this.partySize, var2.partySize)
            && Objects.equals(this.partyMax, var2.partyMax)
            && Objects.equals(this.partyPrivacy, var2.partyPrivacy)
            && Objects.equals(this.matchSecret, var2.matchSecret)
            && Objects.equals(this.joinSecret, var2.joinSecret)
            && Objects.equals(this.spectateSecret, var2.spectateSecret)
            && Objects.equals(this.buttons, var2.buttons)
            && Objects.equals(this.instance, var2.instance);
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.activityType,
         this.statusDisplayType,
         this.state,
         this.stateUrl,
         this.details,
         this.detailsUrl,
         this.name,
         this.startTimestamp,
         this.endTimestamp,
         this.largeImageKey,
         this.largeImageText,
         this.largeImageUrl,
         this.smallImageKey,
         this.smallImageText,
         this.smallImageUrl,
         this.partyId,
         this.partySize,
         this.partyMax,
         this.partyPrivacy,
         this.matchSecret,
         this.joinSecret,
         this.spectateSecret,
         this.buttons,
         this.instance
      );
   }
}
