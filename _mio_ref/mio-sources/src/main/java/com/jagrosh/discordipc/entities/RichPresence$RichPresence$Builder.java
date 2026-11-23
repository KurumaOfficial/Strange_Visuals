package com.jagrosh.discordipc.entities;

import com.google.gson.JsonArray;

public class RichPresence$RichPresence$Builder {
   private ActivityType activityType;
   private StatusDisplayType statusDisplayType;
   private String state;
   private String stateUrl;
   private String details;
   private String detailsUrl;
   private String name;
   private long startTimestamp;
   private long endTimestamp;
   private String largeImageKey;
   private String largeImageText;
   private String largeImageUrl;
   private String smallImageKey;
   private String smallImageText;
   private String smallImageUrl;
   private String partyId;
   private int partySize;
   private int partyMax;
   private PartyPrivacy partyPrivacy;
   private String matchSecret;
   private String joinSecret;
   private String spectateSecret;
   private JsonArray buttons;
   private boolean instance;

   public RichPresence build() {
      return new RichPresence(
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

   public RichPresence$RichPresence$Builder setActivityType(ActivityType var1) {
      this.activityType = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setStatusDisplayType(StatusDisplayType var1) {
      this.statusDisplayType = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setState(String var1) {
      this.state = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setStateUrl(String var1) {
      this.stateUrl = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setDetails(String var1) {
      this.details = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setDetailsUrl(String var1) {
      this.detailsUrl = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setName(String var1) {
      this.name = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setStartTimestamp(long var1) {
      this.startTimestamp = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setEndTimestamp(long var1) {
      this.endTimestamp = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setLargeImage(String var1, String var2, String var3) {
      this.largeImageKey = var1;
      this.largeImageText = var2;
      this.largeImageUrl = var3;
      return this;
   }

   public RichPresence$RichPresence$Builder setLargeImageWithTooltip(String var1, String var2) {
      return this.setLargeImage(var1, var2, null);
   }

   public RichPresence$RichPresence$Builder setLargeImageWithUrl(String var1, String var2) {
      return this.setLargeImage(var1, null, var2);
   }

   public RichPresence$RichPresence$Builder setLargeImage(String var1) {
      return this.setLargeImage(var1, null, null);
   }

   public RichPresence$RichPresence$Builder setSmallImage(String var1, String var2, String var3) {
      this.smallImageKey = var1;
      this.smallImageText = var2;
      this.smallImageUrl = var3;
      return this;
   }

   public RichPresence$RichPresence$Builder setSmallImageWithTooltip(String var1, String var2) {
      return this.setSmallImage(var1, var2, null);
   }

   public RichPresence$RichPresence$Builder setSmallImageWithUrl(String var1, String var2) {
      return this.setSmallImage(var1, null, var2);
   }

   public RichPresence$RichPresence$Builder setSmallImage(String var1) {
      return this.setSmallImage(var1, null, null);
   }

   public RichPresence$RichPresence$Builder setParty(String var1, int var2, int var3, PartyPrivacy var4) {
      this.partyId = var1;
      this.partySize = var2;
      this.partyMax = var3;
      this.partyPrivacy = var4;
      return this;
   }

   public RichPresence$RichPresence$Builder setMatchSecret(String var1) {
      this.matchSecret = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setJoinSecret(String var1) {
      this.joinSecret = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setSpectateSecret(String var1) {
      this.spectateSecret = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setButtons(JsonArray var1) {
      this.buttons = var1;
      return this;
   }

   public RichPresence$RichPresence$Builder setInstance(boolean var1) {
      this.instance = var1;
      return this;
   }
}
