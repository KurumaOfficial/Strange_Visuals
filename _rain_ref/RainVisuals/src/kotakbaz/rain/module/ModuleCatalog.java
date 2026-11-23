package kotakbaz.rain.module;

import kotakbaz.rain.module.modules.hud.ArmorHUDModule;
import kotakbaz.rain.module.modules.hud.CoordinatesHUDModule;
import kotakbaz.rain.module.modules.hud.InterfaceAnimationModule;
import kotakbaz.rain.module.modules.hud.InterfaceModule;
import kotakbaz.rain.module.modules.hud.ItemCooldownsModule;
import kotakbaz.rain.module.modules.hud.KeybindsModule;
import kotakbaz.rain.module.modules.hud.MediaPlayerInfoModule;
import kotakbaz.rain.module.modules.hud.NotifyModule;
import kotakbaz.rain.module.modules.hud.PotionEffectsModule;
import kotakbaz.rain.module.modules.hud.RainUserDirectory;
import kotakbaz.rain.module.modules.hud.SaturationModule;
import kotakbaz.rain.module.modules.hud.TargetHUDModule;
import kotakbaz.rain.module.modules.hud.WatermarkModule;
import kotakbaz.rain.module.modules.player.AutoEatModule;
import kotakbaz.rain.module.modules.player.AutoInvestModule;
import kotakbaz.rain.module.modules.player.AutoRecconectModule;
import kotakbaz.rain.module.modules.player.AutoResaleModule;
import kotakbaz.rain.module.modules.player.AutoRespawnModule;
import kotakbaz.rain.module.modules.player.AutoSprintModule;
import kotakbaz.rain.module.modules.player.BurHelperModule;
import kotakbaz.rain.module.modules.player.ChangeHandModule;
import kotakbaz.rain.module.modules.player.ChatHistoryModule;
import kotakbaz.rain.module.modules.player.ChatTranslationModule;
import kotakbaz.rain.module.modules.player.CommandFixModule;
import kotakbaz.rain.module.modules.player.CooldownsModule;
import kotakbaz.rain.module.modules.player.CrosshairHpModule;
import kotakbaz.rain.module.modules.player.ElytraSwapModule;
import kotakbaz.rain.module.modules.player.FakePlayerModule;
import kotakbaz.rain.module.modules.player.FastExpModule;
import kotakbaz.rain.module.modules.player.FriendsColorModule;
import kotakbaz.rain.module.modules.player.FuntimeHelperModule;
import kotakbaz.rain.module.modules.player.HitSoundsModule;
import kotakbaz.rain.module.modules.player.HwAnarchyHelperModule;
import kotakbaz.rain.module.modules.player.ItemScrollerModule;
import kotakbaz.rain.module.modules.player.ItemSwapModule;
import kotakbaz.rain.module.modules.player.LockSlotModule;
import kotakbaz.rain.module.modules.player.NameProtectModule;
import kotakbaz.rain.module.modules.player.PickUpLoggerModule;
import kotakbaz.rain.module.modules.player.PingInChatModule;
import kotakbaz.rain.module.modules.player.PvpExitGuard;
import kotakbaz.rain.module.modules.player.SearchHelperModule;
import kotakbaz.rain.module.modules.player.SensitiveTextMasker;
import kotakbaz.rain.module.modules.player.ShiftTapModule;
import kotakbaz.rain.module.modules.player.ShulkerHelperModule;
import kotakbaz.rain.module.modules.player.SoundsControllerModule;
import kotakbaz.rain.module.modules.player.TapeMouseModule;
import kotakbaz.rain.module.modules.player.TotemTrackerModule;
import kotakbaz.rain.module.modules.render.AspectRatioModule;
import kotakbaz.rain.module.modules.render.BlinkModule;
import kotakbaz.rain.module.modules.render.BlockOverlayModule;
import kotakbaz.rain.module.modules.render.BodyGlowModule;
import kotakbaz.rain.module.modules.render.ColorSaturationModule;
import kotakbaz.rain.module.modules.render.CustomFogModule;
import kotakbaz.rain.module.modules.render.CustomHitBoxModule;
import kotakbaz.rain.module.modules.render.CustomSkyModule;
import kotakbaz.rain.module.modules.render.FrameSyncModule;
import kotakbaz.rain.module.modules.render.FullbrightModule;
import kotakbaz.rain.module.modules.render.HitBubblesModule;
import kotakbaz.rain.module.modules.render.HitColorModule;
import kotakbaz.rain.module.modules.render.HitParticlesModule;
import kotakbaz.rain.module.modules.render.HitWavesModule;
import kotakbaz.rain.module.modules.render.ItemHighliterModule;
import kotakbaz.rain.module.modules.render.ItemPhysicModule;
import kotakbaz.rain.module.modules.render.ItemViewModelModule;
import kotakbaz.rain.module.modules.render.JumpCircleModule;
import kotakbaz.rain.module.modules.render.Menu3DModule;
import kotakbaz.rain.module.modules.render.NameTagsModule;
import kotakbaz.rain.module.modules.render.NoFluidModule;
import kotakbaz.rain.module.modules.render.PerspectiveModule;
import kotakbaz.rain.module.modules.render.PredictsModule;
import kotakbaz.rain.module.modules.render.RenderTweaksModule;
import kotakbaz.rain.module.modules.render.ScoreBoardModule;
import kotakbaz.rain.module.modules.render.SoulsModule;
import kotakbaz.rain.module.modules.render.SwingAnimationModule;
import kotakbaz.rain.module.modules.render.TargetESPModule;
import kotakbaz.rain.module.modules.render.ThirdNameModule;
import kotakbaz.rain.module.modules.render.TimeChangerModule;
import kotakbaz.rain.module.modules.render.TracesModule;
import kotakbaz.rain.module.modules.render.TrailsModule;
import kotakbaz.rain.module.modules.render.WayPointModule;
import kotakbaz.rain.module.modules.render.WorldParticlesModule;
import kotakbaz.rain.module.modules.render.ZoomModule;

public final class ModuleCatalog {
    private ModuleCatalog() {}

    public static ClientModule[] all() {
        return new ClientModule[] {
            AspectRatioModule.INSTANCE,
            FakePlayerModule.INSTANCE,
            ChatHistoryModule.INSTANCE,
            ChatTranslationModule.INSTANCE,
            InterfaceAnimationModule.INSTANCE,
            ItemViewModelModule.INSTANCE,
            ItemCooldownsModule.INSTANCE,
            PredictsModule.INSTANCE,
            FastExpModule.INSTANCE,
            CustomHitBoxModule.INSTANCE,
            ItemSwapModule.INSTANCE,
            ItemPhysicModule.INSTANCE,
            HitBubblesModule.INSTANCE,
            FrameSyncModule.INSTANCE,
            BlockOverlayModule.INSTANCE,
            NoFluidModule.INSTANCE,
            HitParticlesModule.INSTANCE,
            WayPointModule.INSTANCE,
            TotemTrackerModule.INSTANCE,
            CooldownsModule.INSTANCE,
            AutoRecconectModule.INSTANCE,
            ShiftTapModule.INSTANCE,
            ScoreBoardModule.INSTANCE,
            FriendsColorModule.INSTANCE,
            JumpCircleModule.INSTANCE,
            FullbrightModule.INSTANCE,
            PingInChatModule.INSTANCE,
            TargetESPModule.INSTANCE,
            LockSlotModule.INSTANCE,
            HitSoundsModule.INSTANCE,
            TrailsModule.INSTANCE,
            PickUpLoggerModule.INSTANCE,
            NotifyModule.INSTANCE,
            HitWavesModule.INSTANCE,
            ArmorHUDModule.INSTANCE,
            SearchHelperModule.INSTANCE,
            AutoInvestModule.INSTANCE,
            TargetHUDModule.INSTANCE,
            CustomFogModule.INSTANCE,
            AutoEatModule.INSTANCE,
            NameProtectModule.INSTANCE,
            PotionEffectsModule.INSTANCE,
            ChangeHandModule.INSTANCE,
            BodyGlowModule.INSTANCE,
            MediaPlayerInfoModule.INSTANCE,
            ItemScrollerModule.INSTANCE,
            KeybindsModule.INSTANCE,
            BlinkModule.INSTANCE,
            CustomSkyModule.INSTANCE,
            TimeChangerModule.INSTANCE,
            TracesModule.INSTANCE,
            HitColorModule.INSTANCE,
            SwingAnimationModule.INSTANCE,
            FuntimeHelperModule.INSTANCE,
            WatermarkModule.INSTANCE,
            TapeMouseModule.INSTANCE,
            AutoResaleModule.INSTANCE,
            WorldParticlesModule.INSTANCE,
            ItemHighliterModule.INSTANCE,
            AutoRespawnModule.INSTANCE,
            ThirdNameModule.INSTANCE,
            NameTagsModule.INSTANCE,
            ShulkerHelperModule.INSTANCE,
            CommandFixModule.INSTANCE,
            CoordinatesHUDModule.INSTANCE,
            CrosshairHpModule.INSTANCE,
            Menu3DModule.INSTANCE,
            ElytraSwapModule.INSTANCE,
            SoulsModule.INSTANCE,
            SoundsControllerModule.INSTANCE,
            ColorSaturationModule.INSTANCE,
            AutoSprintModule.INSTANCE,
            BurHelperModule.INSTANCE,
            HwAnarchyHelperModule.INSTANCE,
            InterfaceModule.INSTANCE,
            PerspectiveModule.INSTANCE,
            PvpExitGuard.INSTANCE,
            RainUserDirectory.INSTANCE,
            RenderTweaksModule.INSTANCE,
            SaturationModule.INSTANCE,
            SensitiveTextMasker.INSTANCE,
            ZoomModule.INSTANCE
        };
    }
}
