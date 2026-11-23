package kotakbaz.rain.module.modules.hud;

import com.mojang.blaze3d.textures.GpuTexture;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.OverlayRenderEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.mixin.GameRendererAccessor;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.render.Renderers;
import kotakbaz.rain.render.color.RenderColors;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.pipeline.ClientRenderPipeline;
import kotakbaz.rain.render.shape.TextureRectRenderer;
import kotakbaz.rain.render.state.RenderAlpha;
import kotakbaz.rain.ui.animation.LegacyEasing;
import kotakbaz.rain.ui.animation.ScrollingText;
import kotakbaz.rain.ui.animation.ValueAnimation;
import kotakbaz.rain.ui.hud.DraggableElement;
import kotakbaz.rain.ui.hud.HudStyle;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;
import kotakbaz.rain.util.entity.HudTargetTracker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;

import java.awt.Color;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;

public final class TargetHUDModule extends ClientModule {
    private static final float FACE_SIZE_UV = 0.125f;
    private static int cachedHealthBits;
    @NotNull private static final Vector4f sideRound;
    private static final float BASE_EQUIPMENT_ITEM_SIZE = 10.0f;
    private static final float FACE_SCALE = 0.015625f;
    @NotNull private static final ValueAnimation healthAnimation;
    private static final long SHOW_ANIMATION_MILLIS = 180L;
    private static final float FACE_U = 0.125f;
    @NotNull private static final DraggableElement draggable;
    private static final float EQUIPMENT_FADE_OUT_CUTOFF = 0.18f;
    @NotNull private static final String EMPTY_ITEM_ICON = "i";
    private static final float ITEM_RENDER_SIZE = 16.0f;
    @NotNull private static final ScrollingText nameScroller;
    @NotNull public static final TargetHUDModule INSTANCE;
    @Nullable private static Text cachedNameComponent;
    private static final float SKIN_TEXTURE_SIZE = 64.0f;
    @NotNull private static String cachedHealthText;
    private static final long HEALTH_ANIMATION_MILLIS = 400L;
    private static final float HAT_U = 0.625f;
    @NotNull private static final ValueAnimation showAnimation;
    @NotNull private static final ItemStack[] equipment;
    private static final float BASE_EQUIPMENT_ITEM_GAP = 1.0f;
    private static final float BASE_WIDTH = 115.0f;
    private static final float FACE_HEIGHT_V = -0.125f;
    @Nullable private static PlayerEntity displayTarget;
    private static final float FACE_START_V = 0.25f;
    private static boolean cachedHealthInitialized;
    @NotNull private static String cachedNameText;

    private final float centeredTopOffset(MsdfFont msdfFont, float f, float f2) {
        return (f2 - msdfFont.getMetrics().getLineHeight() * f) * 0.5f;
    }

    private final void clearDraggableBounds() {
        draggable.setWidth(0.0f);
        draggable.setHeight(0.0f);
    }

    @Override
    public void onDisable() {
        displayTarget = null;
        showAnimation.snap(0.0);
        healthAnimation.snap(0.0);
        this.clearDraggableBounds();
    }

    private final Color withAlpha(Color color, float f) {
        return RenderColors.INSTANCE.setAlpha(color, (float) color.getAlpha() / 255.0f * f);
    }

    @Subscribe
    public final void onOverlayRender(@NotNull OverlayRenderEvent overlayRenderEvent) {
        PlayerEntity playerEntity;
        Intrinsics.checkNotNullParameter(overlayRenderEvent, "event");
        boolean bl = MinecraftAccess.getMc().currentScreen instanceof ChatScreen;
        if (bl && displayTarget == null) {
            ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
            if (clientPlayerEntity != null) {
                ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
                boolean bl2 = false;
                displayTarget = clientPlayerEntity2;
                healthAnimation.snap(INSTANCE.healthProgress(clientPlayerEntity2));
                showAnimation.run(1.0, 180L, LegacyEasing.SINE_OUT, true);
            }
        }
        showAnimation.update();
        healthAnimation.update();
        float f = RangesKt.coerceIn(showAnimation.get(), 0.0f, 1.0f);
        PlayerEntity playerEntity2 = displayTarget;
        if (playerEntity2 == null) {
            playerEntity2 = bl ? MinecraftAccess.getMc().player : null;
        }
        if ((playerEntity = playerEntity2) == null) {
            if (!bl) {
                this.clearDraggableBounds();
            }
            return;
        }
        if (f <= 0.01f && !bl) {
            this.clearDraggableBounds();
            return;
        }
        this.renderHud(playerEntity, bl ? RangesKt.coerceAtLeast(f, 0.01f) : f);
    }

    private static final void drawItemSprite$lambda$0(
            DrawContext drawContext, ItemStack itemStack) {
        drawContext.drawItem(itemStack, 0, 0);
    }

    private final void drawEquipment(
            ItemStack[] itemStackArray,
            float f,
            float f2,
            Color color,
            float f3,
            float f4,
            float f5) {
        if (f3 <= 0.01f) {
            return;
        }
        float f6 = f4 * 0.7f;
        DrawContext drawContext = null;
        int n = itemStackArray.length;
        for (int i = 0; i < n; ++i) {
            ItemStack itemStack = itemStackArray[i];
            Intrinsics.checkNotNullExpressionValue(itemStack, "get(...)");
            float f7 = f + (float) i * (f4 + f5);
            if (itemStack.isEmpty()) {
                MsdfFont.drawCenteredText$default(
                        FontRegistry.INSTANCE.getICON().priority(ClientRenderPipeline.HUD_TEXT),
                        EMPTY_ITEM_ICON,
                        f7 + f4 * 0.5f,
                        f2 + this.centeredTopOffset(FontRegistry.INSTANCE.getICON(), f6, f4),
                        f6,
                        color,
                        0.0f,
                        32,
                        null);
                continue;
            }
            DrawContext drawContext2 = drawContext;
            if (drawContext2 == null) {
                DrawContext drawContext3;
                DrawContext drawContext4 = drawContext3 = this.createItemDrawContext();
                boolean bl = false;
                drawContext = drawContext4;
                drawContext2 = drawContext3;
            }
            DrawContext drawContext5 = drawContext2;
            this.drawItemSprite(drawContext5, itemStack, f7, f2, f3, f4);
        }
    }

    private final boolean isHealthObjective(ScoreboardObjective scoreboardObjective) {
        if (Intrinsics.areEqual(scoreboardObjective.getCriterion(), ScoreboardCriterion.HEALTH)) {
            return true;
        }
        String string = scoreboardObjective.getName();
        Intrinsics.checkNotNullExpressionValue(string, "getName(...)");
        String string2 = string;
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
        String string3 = string2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(string3, "toLowerCase(...)");
        String string4 = string3;
        String string5 = scoreboardObjective.getDisplayName().getString();
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = string5;
        Locale locale2 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
        String string7 = string6.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(string7, "toLowerCase(...)");
        string2 = string7;
        return KotlinDefaults.contains$default((CharSequence) string4, "health", false, 2, null)
                || Intrinsics.areEqual(string4, "hp")
                || KotlinDefaults.contains$default((CharSequence) string2, "health", false, 2, null)
                || KotlinDefaults.contains$default((CharSequence) string2, "hp", false, 2, null)
                || KotlinDefaults.contains$default((CharSequence) string2, "хп", false, 2, null)
                || KotlinDefaults.contains$default((CharSequence) string2, "здоров", false, 2, null)
                || KotlinDefaults.contains$default((CharSequence) string2, "\u2764", false, 2, null)
                || KotlinDefaults.contains$default(
                        (CharSequence) string2, "\u2665", false, 2, null);
    }

    private final String targetName(PlayerEntity playerEntity) {
        Text text = playerEntity.getName();
        Intrinsics.checkNotNullExpressionValue(text, "getName(...)");
        Text text2 = text;
        if (text2 != cachedNameComponent) {
            cachedNameComponent = text2;
            String string = text2.getString();
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            cachedNameText = string;
        }
        return cachedNameText;
    }

    private final float displayedHealth(PlayerEntity playerEntity) {
        ScoreboardObjective scoreboardObjective;
        ReadableScoreboardScore readableScoreboardScore;
        ScoreboardObjective scoreboardObjective2;
        Scoreboard scoreboard;
        block5:
        {
            Object v2;
            block3:
            {
                boolean bl;
                Object object;
                block4:
                {
                    scoreboard = EntityUtils.getScoreboard(playerEntity);
                    ScoreboardObjective scoreboardObjective3 =
                            scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.BELOW_NAME);
                    scoreboardObjective2 = scoreboardObjective3;
                    if (scoreboardObjective2 == null) break block4;
                    ScoreboardObjective scoreboardObjective4 = scoreboardObjective2;
                    object = scoreboardObjective4;
                    bl = false;
                    scoreboardObjective2 =
                            this.isHealthObjective((ScoreboardObjective) object)
                                    ? scoreboardObjective4
                                    : null;
                    if (scoreboardObjective2 != null) break block5;
                }
                Collection<ScoreboardObjective> collection = scoreboard.getObjectives();
                Intrinsics.checkNotNullExpressionValue(collection, "getObjectives(...)");
                Iterable<ScoreboardObjective> objectives = collection;
                bl = false;
                Iterator iterator2 = objectives.iterator();
                while (iterator2.hasNext()) {
                    Object t = iterator2.next();
                    ScoreboardObjective scoreboardObjective5 = (ScoreboardObjective) t;
                    boolean bl2 = false;
                    if (!Intrinsics.areEqual(
                            scoreboardObjective5.getCriterion(), ScoreboardCriterion.HEALTH))
                        continue;
                    v2 = t;
                    break block3;
                }
                v2 = null;
            }
            if ((scoreboardObjective2 = (ScoreboardObjective) v2) == null) {
                return playerEntity.getHealth();
            }
        }
        return (readableScoreboardScore =
                                scoreboard.getScore(
                                        playerEntity, scoreboardObjective = scoreboardObjective2))
                        != null
                ? (float) readableScoreboardScore.getScore()
                : playerEntity.getHealth();
    }

    private final void drawHead(PlayerEntity playerEntity, float f, float f2, float f3, float f4) {
        AbstractClientPlayerEntity abstractClientPlayerEntity;
        AbstractClientPlayerEntity abstractClientPlayerEntity2 =
                abstractClientPlayerEntity =
                        playerEntity instanceof AbstractClientPlayerEntity
                                ? (AbstractClientPlayerEntity) playerEntity
                                : null;
        if (abstractClientPlayerEntity == null) {
            MsdfFont.drawCenteredText$default(
                    FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.HUD_TEXT),
                    "?",
                    f + f3 / 2.0f,
                    f2,
                    f3 * 0.65f,
                    this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f4),
                    0.0f,
                    32,
                    null);
            return;
        }
        Identifier identifier = abstractClientPlayerEntity.getSkin().body().texturePath();
        Intrinsics.checkNotNullExpressionValue(identifier, "texturePath(...)");
        Identifier identifier2 = identifier;
        AbstractTexture abstractTexture =
                MinecraftAccess.getMc().getTextureManager().getTexture(identifier2);
        Intrinsics.checkNotNullExpressionValue(abstractTexture, "getTexture(...)");
        GpuTexture gpuTexture = EntityUtils.getGlTextureView(abstractTexture).texture();
        GlTexture glTexture = gpuTexture instanceof GlTexture ? (GlTexture) gpuTexture : null;
        if (glTexture == null) {
            return;
        }
        int n = glTexture.getGlId();
        float f5 = f3 * 0.2f;
        TextureRectRenderer textureRectRenderer =
                Renderers.INSTANCE
                        .getTEXTURE_RECT()
                        .priority(ClientRenderPipeline.HUD_SPECIAL)
                        .texture(n)
                        .pixelated(64.0f);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color, "WHITE");
        textureRectRenderer.draw(
                f, f2, f3, f3, color, f5, 0.0f, 0.125f, 0.25f, 0.125f, -0.125f, f4);
        TextureRectRenderer textureRectRenderer2 =
                Renderers.INSTANCE
                        .getTEXTURE_RECT()
                        .priority(ClientRenderPipeline.HUD_SPECIAL)
                        .texture(n)
                        .pixelated(64.0f);
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        textureRectRenderer2.draw(
                f, f2, f3, f3, color2, f5, 0.0f, 0.625f, 0.25f, 0.125f, -0.125f, f4);
    }

    static {
        INSTANCE = new TargetHUDModule();
        draggable = INSTANCE.draggable(INSTANCE.getName(), 200.0f, 200.0f);
        showAnimation = new ValueAnimation();
        healthAnimation = new ValueAnimation();
        nameScroller = new ScrollingText(0L, 3000L, 250L, 1, null);
        sideRound = new Vector4f();
        ItemStack[] itemStackArray = new ItemStack[6];
        itemStackArray[0] = ItemStack.EMPTY;
        itemStackArray[1] = ItemStack.EMPTY;
        itemStackArray[2] = ItemStack.EMPTY;
        itemStackArray[3] = ItemStack.EMPTY;
        itemStackArray[4] = ItemStack.EMPTY;
        itemStackArray[5] = ItemStack.EMPTY;
        equipment = itemStackArray;
        cachedHealthText = "0.0";
        cachedNameText = "";
    }

    private final float healthProgress(PlayerEntity playerEntity) {
        return RangesKt.coerceIn(
                this.displayedHealth(playerEntity)
                        / RangesKt.coerceAtLeast(playerEntity.getMaxHealth(), 1.0f),
                0.0f,
                1.0f);
    }

    private final float equipmentAnimation(float f) {
        if (showAnimation.getToValue() > 0.0) {
            return f;
        }
        return RangesKt.coerceIn((f - 0.18f) / 0.82f, 0.0f, 1.0f);
    }

    private final DrawContext createItemDrawContext() {
        GameRenderer gameRenderer = MinecraftAccess.getMc().gameRenderer;
        Intrinsics.checkNotNull(
                gameRenderer,
                "null cannot be cast to non-null type kotakbaz.rain.mixin.GameRendererAccessor");
        GuiRenderState guiRenderState =
                ((GameRendererAccessor) ((Object) gameRenderer)).rain$getGuiState();
        return new DrawContext(
                MinecraftAccess.getMc(),
                guiRenderState,
                MinecraftAccess.getMc().getWindow().getScaledWidth(),
                MinecraftAccess.getMc().getWindow().getScaledHeight());
    }

    private final String healthText(float f) {
        int n = Float.floatToRawIntBits(f);
        if (!cachedHealthInitialized || cachedHealthBits != n) {
            cachedHealthInitialized = true;
            cachedHealthBits = n;
            Locale locale = Locale.US;
            String string = "%.1f";
            Object[] objectArray = new Object[] {Float.valueOf(f)};
            String string2 =
                    String.format(locale, string, Arrays.copyOf(objectArray, objectArray.length));
            Intrinsics.checkNotNullExpressionValue(string2, "format(...)");
            cachedHealthText = string2;
        }
        return cachedHealthText;
    }

    private TargetHUDModule() {
        super("TargetHUD", ModuleCategories.getHUD(), "Информация о вашей цели", "TargetHudModule");
    }

    private final void drawItemSprite(
            DrawContext drawContext, ItemStack itemStack, float f, float f2, float f3, float f4) {
        if (f3 <= 0.01f) {
            return;
        }
        float f5 = f4 / 16.0f;
        drawContext.getMatrices().pushMatrix();
        drawContext.getMatrices().translate(f, f2);
        drawContext.getMatrices().scale(f5, f5);
        RenderAlpha.withAlpha(
                this.equipmentAnimation(f3),
                () -> TargetHUDModule.drawItemSprite$lambda$0(drawContext, itemStack));
        drawContext.getMatrices().popMatrix();
    }

    private final void updateEquipment(PlayerEntity playerEntity) {
        TargetHUDModule.equipment[0] = playerEntity.getMainHandStack();
        TargetHUDModule.equipment[1] = playerEntity.getOffHandStack();
        TargetHUDModule.equipment[2] = playerEntity.getEquippedStack(EquipmentSlot.HEAD);
        TargetHUDModule.equipment[3] = playerEntity.getEquippedStack(EquipmentSlot.CHEST);
        TargetHUDModule.equipment[4] = playerEntity.getEquippedStack(EquipmentSlot.LEGS);
        TargetHUDModule.equipment[5] = playerEntity.getEquippedStack(EquipmentSlot.FEET);
    }

    private final boolean isUsableTarget(PlayerEntity playerEntity) {
        return !playerEntity.isRemoved() && playerEntity.isAlive() && !playerEntity.isInvisible();
    }

    private final void renderHud(PlayerEntity playerEntity, float f) {
        float f2;
        float f3 = draggable.getX();
        float f4 = draggable.getY();
        this.updateEquipment(playerEntity);
        float f5 = HudStyle.INSTANCE.scaled(115.0f);
        float f6 = HudStyle.INSTANCE.margin();
        float f7 = HudStyle.INSTANCE.scaled(27.0f);
        float f8 = f7 + f6 * 1.5f;
        draggable.setWidth(f5);
        draggable.setHeight(f8);
        float f9 = f8;
        float f10 = f8 * 0.25f;
        sideRound.set(f10, 0.0f, f10, 0.0f);
        float f11 = f6 * 0.9f;
        float f12 = HudStyle.INSTANCE.scaled(3.0f);
        float f13 = f12 * 0.2f;
        float f14 = f3 + f9 + f11;
        float f15 = f5 - f9 - f11 * 2.0f;
        float f16 = HudStyle.INSTANCE.scaled(7.0f);
        float f17 = f16 * 0.7f;
        float f18 = HudStyle.INSTANCE.scaled(1.0f);
        float f19 = f2 = f4 + f11;
        float f20 = f2 + FontRegistry.INSTANCE.getGS_MEDIUM().getHeight(f16) + f6 * 0.6f;
        float f21 = HudStyle.INSTANCE.scaled(10.0f);
        float f22 = HudStyle.INSTANCE.scaled(1.0f);
        float f23 =
                (float) equipment.length * f21
                        + (float) RangesKt.coerceAtLeast(equipment.length - 1, 0) * f22;
        float f24 = f14 + RangesKt.coerceAtLeast(f15 - f23, 0.0f) * 0.5f;
        float f25 = f20 + f12 + f6 * 0.45f;
        Color color = this.withAlpha(HudStyle.INSTANCE.getPANEL_COLOR(), f);
        Color color2 = this.withAlpha(HudStyle.INSTANCE.getHEADER_COLOR(), f);
        Color color3 = this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f);
        Color color4 = this.withAlpha(HudStyle.INSTANCE.getVALUE_COLOR(), f);
        Color color5 =
                RenderColors.INSTANCE.setAlpha(HudStyle.INSTANCE.getHEADER_COLOR(), 0.35f * f);
        Color color6 = this.withAlpha(HudStyle.INSTANCE.getTITLE_COLOR(), f);
        HudStyle.INSTANCE.drawGlow(f3, f4, f5, f8, f10, f);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(f10)
                .draw(f3, f4, f5, f8);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color2)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(sideRound)
                .draw(f3, f4, f9, f8);
        this.drawHead(playerEntity, f3 + f6 / 1.2f, f4 + (f8 - f7) / 2.0f, f7, f);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color5)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(f13)
                .draw(f14, f20, f15, f12);
        Renderers.INSTANCE
                .getBLURRED_RECT()
                .priority(ClientRenderPipeline.HUD_RECT)
                .color(color6)
                .mix(HudStyle.INSTANCE.getBLUR_MIX())
                .round(f13)
                .draw(f14, f20, f15 * RangesKt.coerceIn(healthAnimation.get(), 0.0f, 1.0f), f12);
        String string = this.healthText(this.displayedHealth(playerEntity));
        String string2 = "hp";
        float f26 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_MEDIUM(), string, f16, 0.0f, 4, null);
        float f27 =
                MsdfFont.getWidth$default(
                        FontRegistry.INSTANCE.getGS_REGULAR(), string2, f17, 0.0f, 4, null);
        float f28 = f26 + f18 + f27;
        float f29 = f14 + f15 - f28 - HudStyle.INSTANCE.scaled(1.0f);
        float f30 = f19 + (f16 - f17);
        float f31 = RangesKt.coerceAtLeast(f15 - f28 - f6 * 0.5f, 0.0f);
        ScrollingText.draw$default(
                nameScroller,
                FontRegistry.INSTANCE.getGS_MEDIUM().priority(ClientRenderPipeline.HUD_TEXT),
                this.targetName(playerEntity),
                f14,
                f19,
                f16,
                color3,
                f31,
                true,
                0.0f,
                256,
                null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_REGULAR().priority(ClientRenderPipeline.HUD_TEXT),
                string,
                f29 + HudStyle.INSTANCE.scaled(1.0f),
                f19,
                f16,
                color3,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        MsdfFont.drawText$default(
                FontRegistry.INSTANCE.getGS_REGULAR().priority(ClientRenderPipeline.HUD_TEXT),
                string2,
                f29 + f26 + f18,
                f30,
                f17,
                color4,
                0.0f,
                0.0f,
                0.0f,
                0,
                0.0f,
                992,
                null);
        this.drawEquipment(equipment, f24, f25, color4, f, f21, f22);
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent playerUpdateEvent) {
        PlayerEntity playerEntity;
        PlayerEntity playerEntity2;
        PlayerEntity playerEntity3;
        Intrinsics.checkNotNullParameter(playerUpdateEvent, "event");
        HudTargetTracker.INSTANCE.update();
        PlayerEntity playerEntity4 = HudTargetTracker.INSTANCE.currentTarget();
        if (playerEntity4 != null) {
            playerEntity2 = playerEntity3 = playerEntity4;
            boolean bl = false;
            playerEntity = this.isUsableTarget(playerEntity2) ? playerEntity3 : null;
        } else {
            playerEntity = null;
        }
        PlayerEntity playerEntity5 = playerEntity;
        ClientPlayerEntity clientPlayerEntity =
                MinecraftAccess.getMc().currentScreen instanceof ChatScreen
                        ? MinecraftAccess.getMc().player
                        : null;
        PlayerEntity playerEntity6 = playerEntity5;
        if (playerEntity6 == null) {
            playerEntity6 = clientPlayerEntity;
        }
        playerEntity3 = playerEntity6;
        playerEntity2 = displayTarget;
        if (playerEntity3 != null) {
            displayTarget = playerEntity3;
            float f = this.healthProgress(playerEntity3);
            if (!Intrinsics.areEqual(playerEntity2, playerEntity3)) {
                healthAnimation.snap(f);
            } else {
                healthAnimation.run(f, 400L, LegacyEasing.SINE_OUT, true);
            }
        }
        showAnimation.run(playerEntity3 != null ? 1.0 : 0.0, 180L, LegacyEasing.SINE_OUT, true);
        if (playerEntity3 == null && showAnimation.get() <= 0.0f) {
            displayTarget = null;
            healthAnimation.snap(0.0);
        }
    }
}
