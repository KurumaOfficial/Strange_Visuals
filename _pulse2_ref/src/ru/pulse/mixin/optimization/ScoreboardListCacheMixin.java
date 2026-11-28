package ru.pulse.mixin.optimization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.nw;

@Mixin({Scoreboard.class})
public class ScoreboardListCacheMixin {
   @Unique
   private int pulse$version;
   @Unique
   private int pulse$cachedVersion;
   @Unique
   private Objective pulse$cachedObjective;
   @Unique
   private List<PlayerScoreEntry> pulse$cached;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void pulse$initDefaults(CallbackInfo var1) {
      this.pulse$cachedVersion = -1;
   }

   @Inject(
      method = {"getOrCreatePlayerScore(Lnet/minecraft/world/scores/ScoreHolder;Lnet/minecraft/world/scores/Objective;Z)Lnet/minecraft/world/scores/ScoreAccess;"},
      at = {@At("HEAD")}
   )
   private void pulse$created(CallbackInfoReturnable<?> var1) {
      this.pulse$version++;
   }

   @Inject(
      method = {"resetAllPlayerScores", "resetSinglePlayerScore", "removeObjective", "onScoreChanged", "onScoreLockChanged"},
      at = {@At("HEAD")}
   )
   private void pulse$changed(CallbackInfo var1) {
      this.pulse$version++;
   }

   @Inject(
      method = {"listPlayerScores(Lnet/minecraft/world/scores/Objective;)Ljava/util/Collection;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$cachedList(Objective var1, CallbackInfoReturnable<Collection<PlayerScoreEntry>> var2) {
      if (nw.d && var1 == this.pulse$cachedObjective && this.pulse$version == this.pulse$cachedVersion && this.pulse$cached != null) {
         var2.setReturnValue(new ArrayList<>(this.pulse$cached));
      }
   }

   @Inject(
      method = {"listPlayerScores(Lnet/minecraft/world/scores/Objective;)Ljava/util/Collection;"},
      at = {@At("RETURN")}
   )
   private void pulse$storeList(Objective var1, CallbackInfoReturnable<Collection<PlayerScoreEntry>> var2) {
      if (this.pulse$cachedVersion != this.pulse$version || this.pulse$cachedObjective != var1) {
         this.pulse$cachedObjective = var1;
         this.pulse$cachedVersion = this.pulse$version;
         this.pulse$cached = new ArrayList<>((Collection<? extends PlayerScoreEntry>)var2.getReturnValue());
      }
   }
}
