package kotakbaz.rain.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;

import kotakbaz.rain.module.modules.hud.ArmorHUDModule;
import kotakbaz.rain.module.modules.hud.InterfaceAnimationModule;
import kotakbaz.rain.module.modules.hud.PotionEffectsModule;
import kotakbaz.rain.module.modules.player.ChangeHandModule;
import kotakbaz.rain.module.modules.player.CooldownsModule;
import kotakbaz.rain.module.modules.player.CrosshairHpModule;
import kotakbaz.rain.module.modules.player.FuntimeHelperModule;
import kotakbaz.rain.module.modules.render.ItemHighliterModule;
import kotakbaz.rain.module.modules.render.RenderTweaksModule;
import kotakbaz.rain.module.modules.render.ScoreBoardModule;
import kotakbaz.rain.ui.emote.EmoteWheel;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.text.Text;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Comparator;
import java.util.List;

@Mixin(InGameHud.class)
public abstract class MixinInGameHud {
    @Unique private static final int RAIN_SCOREBOARD_CORNER_RADIUS = 8;
    @Unique private float rain$tabProgress;
    @Unique private long rain$lastTabAnimationUpdate;
    @Unique private long rain$lastHotbarAnimationUpdate;
    @Final @Shadow private PlayerListHud playerListHud;
    @Unique private float rain$animatedHotbarSlot;
    private boolean rain$scoreboardScaled = false;
    @Final @Shadow private MinecraftClient client;
    @Unique private static final Comparator<ScoreboardEntry> RAIN_SCOREBOARD_ENTRY_COMPARATOR;

    @Inject(method = "render", at = @At("RETURN"))
    private void rain$renderFuntimeTrapTimer(
            DrawContext drawcontext,
            RenderTickCounter rendertickcounter,
            CallbackInfo callbackinfo) {
        FuntimeHelperModule.INSTANCE.renderTrapTimer(drawcontext);
    }

    @Redirect(
            method =
                    "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)V"),
            require = 0)
    private void rain$redirectScoreText(
            DrawContext drawcontext,
            TextRenderer textrenderer,
            Text text,
            int i,
            int j,
            int k,
            boolean flag) {
        if (!this.shouldHideScoreText(text.getString())) {
            drawcontext.drawText(textrenderer, text, i, j, k, flag);
        }
    }

    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void rain$hideCrosshairForEmoteWheel(
            DrawContext drawcontext,
            RenderTickCounter rendertickcounter,
            CallbackInfo callbackinfo) {
        if (EmoteWheel.INSTANCE.shouldHideCrosshair()) {
            callbackinfo.cancel();
        }
    }

    @Inject(method = "renderHotbarItem", at = @At("HEAD"))
    private void rain$renderItemHighliterHotbarBackground(
            DrawContext drawcontext,
            int i,
            int j,
            RenderTickCounter rendertickcounter,
            PlayerEntity playerentity,
            ItemStack itemstack,
            int k,
            CallbackInfo callbackinfo) {
        ItemHighliterModule.INSTANCE.renderHighlight(drawcontext, itemstack, i, j);
    }

    @Inject(method = "renderVignetteOverlay", at = @At("HEAD"), cancellable = true)
    private void rain$cancelVignette(
            DrawContext drawcontext, Entity entity, CallbackInfo callbackinfo) {
        if (RenderTweaksModule.INSTANCE.isEnabled()
                && (Boolean) RenderTweaksModule.INSTANCE.getRemoveVignette().getValue()) {
            callbackinfo.cancel();
        }
    }

    @Unique
    private int rain$scoreboardCornerOffset(int i, int j) {
        double d0 = i - j - 0.5;
        double d1 = Math.sqrt(Math.max(0.0, i * i - d0 * d0));
        return MathHelper.clamp((int) Math.ceil(i - d1), 0, i);
    }

    @Inject(method = "renderHealthBar", at = @At("HEAD"))
    private void rain$renderCrosshairHp(
            DrawContext drawcontext,
            PlayerEntity playerentity,
            int i,
            int j,
            int k,
            int l,
            float f,
            int i1,
            int j1,
            int k1,
            boolean flag,
            CallbackInfo callbackinfo) {
        CrosshairHpModule.INSTANCE.render(drawcontext);
    }

    @Unique
    private boolean rain$pushScoreboardScale(DrawContext drawcontext) {
        float f = (Float) ScoreBoardModule.INSTANCE.getScoreboardScale().getValue();
        if (f == 1.0F) {
            return false;
        }

        Matrix3x2fStack matrix3x2fstack = drawcontext.getMatrices();
        float f1 = drawcontext.getScaledWindowWidth();
        float f2 = drawcontext.getScaledWindowHeight();
        float f3 = f1 * (1.0F - f);
        float f4 = f2 * (1.0F - f) * 0.5F;
        matrix3x2fstack.pushMatrix();
        matrix3x2fstack.translate(f3, f4);
        matrix3x2fstack.scale(f, f);
        return true;
    }

    @Inject(method = "renderPlayerList", at = @At("HEAD"), cancellable = true)
    private void rain$cancelVanillaSmoothTab(
            DrawContext drawcontext,
            RenderTickCounter rendertickcounter,
            CallbackInfo callbackinfo) {
        if (this.rain$shouldAnimateTab()) {
            callbackinfo.cancel();
        }
    }

    @Unique
    private boolean rain$shouldAnimateTab() {
        return InterfaceAnimationModule.INSTANCE.isEnabled()
                && (Boolean) InterfaceAnimationModule.INSTANCE.getSmoothTab().getValue();
    }

    private boolean shouldHideScoreText(String s) {
        if (ScoreBoardModule.INSTANCE.isEnabled()
                && (Boolean) ScoreBoardModule.INSTANCE.getNoNumber().getValue()) {
            String s1 = s.replaceAll("(?i)§[0-9A-FK-OR]", "").trim();
            return !s1.isEmpty() && s1.matches("-?\\d+");
        } else {
            return false;
        }
    }

    @Inject(
            method =
                    "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
            at = @At("RETURN"))
    private void rain$scoreboardTail(
            DrawContext drawcontext,
            ScoreboardObjective scoreboardobjective,
            CallbackInfo callbackinfo) {
        if (this.rain$scoreboardScaled) {
            drawcontext.getMatrices().popMatrix();
            this.rain$scoreboardScaled = false;
        }
    }

    @Shadow
    public abstract TextRenderer getTextRenderer();

    @Unique
    private boolean rain$shouldAnimateHotbar() {
        return InterfaceAnimationModule.INSTANCE.isEnabled()
                && (Boolean) InterfaceAnimationModule.INSTANCE.getAnimateHotbar().getValue();
    }

    @Inject(method = "renderHotbar", at = @At("RETURN"))
    private void rain$renderCooldownsLikeOldRain(
            DrawContext drawcontext,
            RenderTickCounter rendertickcounter,
            CallbackInfo callbackinfo) {
        if (this.client.player != null) {
            CooldownsModule.INSTANCE.renderHotbarCooldowns(drawcontext, this.client.player);
        }
    }

    @Redirect(
            method = "renderHotbar",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V",
                            ordinal = 1))
    private void rain$renderAnimatedHotbarSelection(
            DrawContext drawcontext,
            RenderPipeline renderpipeline,
            Identifier identifier,
            int i,
            int j,
            int k,
            int l) {
        if (renderpipeline == RenderPipelines.GUI_TEXTURED && this.client.player != null) {
            int i1 = this.client.player.getInventory().getSelectedSlot();
            float f = this.rain$getAnimatedHotbarSlot(i1);
            int j1 = MathHelper.floor(i + (f - i1) * 20.0F);
            drawcontext.drawGuiTexture(renderpipeline, identifier, j1, j, k, l);
        } else {
            drawcontext.drawGuiTexture(renderpipeline, identifier, i, j, k, l);
        }
    }

    @Inject(
            method =
                    "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
            at = @At("HEAD"),
            cancellable = true)
    private void rain$scoreboardHead(
            DrawContext drawcontext,
            ScoreboardObjective scoreboardobjective,
            CallbackInfo callbackinfo) {
        this.rain$scoreboardScaled = false;
        if (ScoreBoardModule.INSTANCE.isEnabled()) {
            if ((Boolean) ScoreBoardModule.INSTANCE.getNoScoreboard().getValue()) {
                callbackinfo.cancel();
            } else {
                this.rain$scoreboardScaled = this.rain$pushScoreboardScale(drawcontext);
            }
        }
    }

    @Inject(method = "renderStatusEffectOverlay", at = @At("HEAD"), cancellable = true)
    private void rain$cancelStatusEffects(
            DrawContext drawcontext,
            RenderTickCounter rendertickcounter,
            CallbackInfo callbackinfo) {
        if (PotionEffectsModule.INSTANCE.isEnabled()
                || RenderTweaksModule.INSTANCE.isEnabled()
                        && (Boolean) RenderTweaksModule.INSTANCE.getNoStatusEffects().getValue()) {
            callbackinfo.cancel();
        }
    }

    @Unique
    private boolean rain$shouldShowPlayerList(ScoreboardObjective scoreboardobjective) {
        return this.client.player != null
                && this.client.options.playerListKey.isPressed()
                && (!this.client.isInSingleplayer()
                        || this.client.player.networkHandler.getListedPlayerListEntries().size() > 1
                        || scoreboardobjective != null);
    }

    @Unique
    private float rain$getAnimatedHotbarSlot(int i) {
        long j = System.nanoTime();
        if (!this.rain$shouldAnimateHotbar()) {
            this.rain$animatedHotbarSlot = i;
            this.rain$lastHotbarAnimationUpdate = j;
            return i;
        }

        if (this.rain$animatedHotbarSlot < 0.0F) {
            this.rain$animatedHotbarSlot = i;
            this.rain$lastHotbarAnimationUpdate = j;
            return i;
        }

        float f = Math.min((float) (j - this.rain$lastHotbarAnimationUpdate) / 1.0E9F, 0.05F);
        this.rain$lastHotbarAnimationUpdate = j;
        float f1 = MathHelper.clamp(f * 20.0F, 0.0F, 1.0F);
        this.rain$animatedHotbarSlot =
                this.rain$animatedHotbarSlot + (i - this.rain$animatedHotbarSlot) * f1;
        if (Math.abs(i - this.rain$animatedHotbarSlot) < 0.01F) {
            this.rain$animatedHotbarSlot = i;
        }

        return this.rain$animatedHotbarSlot;
    }

    @Unique
    private void rain$drawScoreboardRoundedFill(
            DrawContext drawcontext,
            int i,
            int j,
            int k,
            int l,
            int i1,
            boolean flag,
            boolean flag1) {
        int j1 = k - i;
        int k1 = l - j;
        if (j1 > 0 && k1 > 0) {
            int l1 = Math.min(8, j1 / 2);
            l1 = Math.min(l1, flag && flag1 ? k1 / 2 : k1);
            if (l1 <= 1) {
                drawcontext.fill(i, j, k, l, i1);
            } else {
                for (int i2 = 0; i2 < k1; i2++) {
                    int j2 = 0;
                    if (flag && i2 < l1) {
                        j2 = Math.max(j2, this.rain$scoreboardCornerOffset(l1, i2));
                    }

                    if (flag1 && k1 - 1 - i2 < l1) {
                        j2 = Math.max(j2, this.rain$scoreboardCornerOffset(l1, k1 - 1 - i2));
                    }

                    if (i + j2 < k) {
                        drawcontext.fill(i + j2, j + i2, k, j + i2 + 1, i1);
                    }
                }
            }
        }
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void rain$renderArmorHudLikeOldRain(
            DrawContext drawcontext,
            RenderTickCounter rendertickcounter,
            CallbackInfo callbackinfo) {
        this.rain$updateTabProgress();
        ArmorHUDModule.INSTANCE.renderInGameHud(drawcontext);
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void rain$renderSmoothTab(
            DrawContext drawcontext,
            RenderTickCounter rendertickcounter,
            CallbackInfo callbackinfo) {
        if (this.rain$shouldAnimateTab()
                && !(this.rain$tabProgress <= 0.0F)
                && this.client.player != null
                && this.client.world != null) {
            Scoreboard scoreboard = this.client.world.getScoreboard();
            ScoreboardObjective scoreboardobjective =
                    scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.LIST);
            boolean flag = this.rain$shouldShowPlayerList(scoreboardobjective);
            if (flag || !(this.rain$tabProgress < 0.01F)) {
                Matrix3x2fStack matrix3x2fstack = drawcontext.getMatrices();
                matrix3x2fstack.pushMatrix();
                matrix3x2fstack.translate(0.0F, (1.0F - this.rain$tabProgress) * -10.0F);
                this.playerListHud.render(
                        drawcontext,
                        drawcontext.getScaledWindowWidth(),
                        scoreboard,
                        scoreboardobjective);
                matrix3x2fstack.popMatrix();
            }
        }
    }

    @Unique
    private int rain$textBackgroundColor(float f) {
        int i =
                (int)
                        ((Double) (Object) this.client.options.getTextBackgroundOpacity().getValue()
                                * f
                                * 255.0);
        return MathHelper.clamp(i, 0, 255) << 24;
    }

    @Inject(method = "renderBossBarHud", at = @At("HEAD"), cancellable = true)
    private void rain$cancelBossBarHud(
            DrawContext drawcontext,
            RenderTickCounter rendertickcounter,
            CallbackInfo callbackinfo) {
        if (RenderTweaksModule.INSTANCE.isEnabled()
                && (Boolean) RenderTweaksModule.INSTANCE.getNoBossBar().getValue()) {
            callbackinfo.cancel();
        }
    }

    public MixinInGameHud() {
        this.rain$animatedHotbarSlot = -1.0F;
        this.rain$lastHotbarAnimationUpdate = 0L;
        this.rain$tabProgress = 0.0F;
        this.rain$lastTabAnimationUpdate = 0L;
    }

    @Unique
    private void rain$updateTabProgress() {
        long i = System.nanoTime();
        ScoreboardObjective scoreboardobjective =
                this.client.world == null
                        ? null
                        : this.client
                                .world
                                .getScoreboard()
                                .getObjectiveForSlot(ScoreboardDisplaySlot.LIST);
        boolean flag = this.rain$shouldShowPlayerList(scoreboardobjective);
        if (this.rain$lastTabAnimationUpdate == 0L) {
            this.rain$lastTabAnimationUpdate = i;
        }

        float f = Math.min((float) (i - this.rain$lastTabAnimationUpdate) / 1.0E9F, 0.05F);
        this.rain$lastTabAnimationUpdate = i;
        float f1 = f * 14.0F;
        this.rain$tabProgress =
                MathHelper.clamp(this.rain$tabProgress + (flag ? f1 : -f1), 0.0F, 1.0F);
        InterfaceAnimationModule.INSTANCE.setTabProgress(this.rain$tabProgress);
    }

    @Unique
    private void rain$renderRoundedScoreboard(
            DrawContext drawcontext, ScoreboardObjective scoreboardobjective) {
        Scoreboard scoreboard = scoreboardobjective.getScoreboard();
        NumberFormat numberformat = scoreboardobjective.getNumberFormatOr(StyledNumberFormat.RED);
        TextRenderer textrenderer = this.getTextRenderer();
        List list =
                scoreboard.getScoreboardEntries(scoreboardobjective).stream()
                        .filter(scoreboardentry -> !scoreboardentry.hidden())
                        .sorted(RAIN_SCOREBOARD_ENTRY_COMPARATOR)
                        .limit(15L)
                        .toList();
        Text text = scoreboardobjective.getDisplayName();
        int i = textrenderer.getWidth(text);
        int j = i;
        int k = textrenderer.getWidth(":");
        Text[] atext = new Text[list.size()];
        Text[] atext1 = new Text[list.size()];
        int[] aint = new int[list.size()];

        for (int l = 0; l < list.size(); l++) {
            ScoreboardEntry scoreboardentry = (ScoreboardEntry) list.get(l);
            Team team = scoreboard.getScoreHolderTeam(scoreboardentry.owner());
            Text text1 = Team.decorateName(team, scoreboardentry.name());
            Text text2 = scoreboardentry.formatted(numberformat);
            int i1 = textrenderer.getWidth(text2);
            atext[l] = text1;
            atext1[l] = text2;
            aint[l] = i1;
            j = Math.max(j, textrenderer.getWidth(text1) + (i1 > 0 ? k + i1 : 0));
        }

        int i3 = 9;
        int j3 = list.size();
        int k3 = j3 * i3;
        int l3 = drawcontext.getScaledWindowHeight() / 2 + k3 / 3;
        int i4 = drawcontext.getScaledWindowWidth() - j - 3;
        int j4 = drawcontext.getScaledWindowWidth() - 3 + 2;
        int j1 = l3 - k3;
        int k1 = j1 - i3 - 1;
        int l1 = j1 - 1;
        int i2 = this.rain$textBackgroundColor(0.3F);
        int j2 = this.rain$textBackgroundColor(0.4F);
        this.rain$drawScoreboardRoundedFill(drawcontext, i4 - 2, k1, j4, l3, i2, true, true);
        this.rain$drawScoreboardRoundedFill(drawcontext, i4 - 2, k1, j4, l1, j2, true, false);
        drawcontext.drawText(textrenderer, text, i4 + j / 2 - i / 2, k1, -1, false);
        boolean flag = (Boolean) ScoreBoardModule.INSTANCE.getNoNumber().getValue();

        for (int k2 = 0; k2 < j3; k2++) {
            int l2 = l3 - (j3 - k2) * i3;
            drawcontext.drawText(textrenderer, atext[k2], i4, l2, -1, false);
            if (!flag) {
                drawcontext.drawText(textrenderer, atext1[k2], j4 - aint[k2], l2, -1, false);
            }
        }
    }

    @Redirect(
            method = "renderHotbar",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/entity/player/PlayerEntity;getMainArm()Lnet/minecraft/util/Arm;"))
    private Arm rain$keepChangeHandOffhandLeft(PlayerEntity playerentity) {
        return ChangeHandModule.INSTANCE.shouldKeepLeftOffhandSlotInHud()
                ? Arm.RIGHT
                : playerentity.getMainArm();
    }

    static {
        RAIN_SCOREBOARD_ENTRY_COMPARATOR =
                Comparator.<ScoreboardEntry>comparingInt(ScoreboardEntry::value)
                        .reversed()
                        .thenComparing(ScoreboardEntry::owner, String.CASE_INSENSITIVE_ORDER);
    }
}
