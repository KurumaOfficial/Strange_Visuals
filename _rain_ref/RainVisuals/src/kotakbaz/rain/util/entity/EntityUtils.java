package kotakbaz.rain.util.entity;

import com.mojang.blaze3d.textures.GpuTextureView;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.input.Input;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.BufferBuilderStorage;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.scoreboard.AbstractTeam.VisibilityRule;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;

public final class EntityUtils {
    @NotNull
    public static final Arm getMainArm(@NotNull LivingEntity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Arm var10000 = var0.getMainArm();
        Intrinsics.checkNotNullExpressionValue(var10000, "getMainArm(...)");
        return var10000;
    }

    @NotNull
    public static final Immediate getEntityVertexConsumers(@NotNull BufferBuilderStorage var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Immediate var10000 = var0.getEntityVertexConsumers();
        Intrinsics.checkNotNullExpressionValue(var10000, "bufferSource(...)");
        return var10000;
    }

    public static final boolean shouldShowIcon(@NotNull StatusEffectInstance var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var1 = false;
        return var0.shouldShowIcon();
    }

    @Nullable
    public static final StatusEffectInstance getStatusEffect(
            @NotNull LivingEntity var0, @NotNull RegistryEntry<StatusEffect> var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "effect");
        boolean var2 = false;
        return var0.getStatusEffect(var1);
    }

    public static final float getHeight(@NotNull Entity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.getHeight();
    }

    public static final void refreshPositionAndAngles(
            @NotNull Entity var0, double var1, double var3, double var5, float var7, float var8) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var9 = false;
        var0.refreshPositionAndAngles(var1, var3, var5, var7, var8);
    }

    @NotNull
    public static final ItemStack getOffHandStack(@NotNull LivingEntity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        ItemStack var10000 = var0.getOffHandStack();
        Intrinsics.checkNotNullExpressionValue(var10000, "getOffhandItem(...)");
        return var10000;
    }

    public static final int getWidth(@NotNull TextRenderer var0, @NotNull StringVisitable var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "text");
        boolean var2 = false;
        return var0.getWidth(var1);
    }

    public static final int getBottomY(@NotNull World var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.getBottomY();
    }

    @NotNull
    public static final Text decorateName(@NotNull Team var0, @NotNull Text var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "name");
        boolean var2 = false;
        MutableText var10000 = var0.decorateName(var1);
        Intrinsics.checkNotNullExpressionValue(var10000, "getFormattedName(...)");
        return (Text) var10000;
    }

    public static final float getBodyYaw(@NotNull LivingEntity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.bodyYaw;
    }

    @Nullable
    public static final Team getScoreHolderTeam(@NotNull Scoreboard var0, @NotNull String var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "owner");
        boolean var2 = false;
        return var0.getScoreHolderTeam(var1);
    }

    @NotNull
    public static final World getLevelView(@NotNull Entity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        World var10000 = var0.getEntityWorld();
        Intrinsics.checkNotNullExpressionValue(var10000, "level(...)");
        return var10000;
    }

    public static final float getPitch(@NotNull Entity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.getPitch();
    }

    public static final void updatePosition(
            @NotNull Entity var0, double var1, double var3, double var5) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var7 = false;
        var0.setPosition(var1, var3, var5);
    }

    public static final void setSneaking(@NotNull LivingEntity var0, boolean var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var2 = false;
        var0.setSneaking(var1);
    }

    @NotNull
    public static final Scoreboard getScoreboard(@NotNull World var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Scoreboard var10000 = var0.getScoreboard();
        Intrinsics.checkNotNullExpressionValue(var10000, "getScoreboard(...)");
        return var10000;
    }

    @NotNull
    public static final Vec3d getPos(@NotNull Camera var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Vec3d var10000 = var0.getCameraPos();
        Intrinsics.checkNotNullExpressionValue(var10000, "position(...)");
        return var10000;
    }

    public static final double getLengthY(@NotNull Box var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.getLengthY();
    }

    @NotNull
    public static final VertexConsumer overlay(@NotNull VertexConsumer var0, int var1, int var2) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var3 = false;
        VertexConsumer var10000 = var0.overlay(var1, var2);
        Intrinsics.checkNotNullExpressionValue(var10000, "setUv1(...)");
        return var10000;
    }

    @NotNull
    public static final Text name(@NotNull ScoreboardEntry var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var1 = false;
        Text var10000 = var0.name();
        Intrinsics.checkNotNullExpressionValue(var10000, "ownerName(...)");
        return var10000;
    }

    public static final boolean isIn(@NotNull FluidState var0, @NotNull TagKey<Fluid> var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "tag");
        boolean var2 = false;
        return var0.isIn(var1);
    }

    public static final void setBodyYaw(@NotNull LivingEntity var0, float var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        var0.setBodyYaw(var1);
    }

    @NotNull
    public static final VertexConsumer color(@NotNull VertexConsumer var0, int var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var2 = false;
        VertexConsumer var10000 = var0.color(var1);
        Intrinsics.checkNotNullExpressionValue(var10000, "setColor(...)");
        return var10000;
    }

    @NotNull
    public static final Perspective getPerspective(@NotNull GameOptions var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Perspective var10000 = var0.getPerspective();
        Intrinsics.checkNotNullExpressionValue(var10000, "getCameraType(...)");
        return var10000;
    }

    @Nullable
    public static final ScoreboardObjective getObjectiveForSlot(
            @NotNull Scoreboard var0, @NotNull ScoreboardDisplaySlot var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "slot");
        boolean var2 = false;
        return var0.getObjectiveForSlot(var1);
    }

    @NotNull
    public static final Scoreboard getScoreboard(@NotNull ClientWorld var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Scoreboard var10000 = var0.getScoreboard();
        Intrinsics.checkNotNullExpressionValue(var10000, "getScoreboard(...)");
        return var10000;
    }

    @NotNull
    public static final ItemStack getStack(@NotNull Slot var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        ItemStack var10000 = var0.getStack();
        Intrinsics.checkNotNullExpressionValue(var10000, "getItem(...)");
        return var10000;
    }

    public static final void setPerspective(@NotNull GameOptions var0, @NotNull Perspective var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "value");
        var0.setPerspective(var1);
    }

    public static final boolean removeStatusEffect(
            @NotNull LivingEntity var0, @NotNull RegistryEntry<StatusEffect> var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "effect");
        boolean var2 = false;
        return var0.removeStatusEffect(var1);
    }

    @NotNull
    public static final ItemStack getStackInHand(@NotNull LivingEntity var0, @NotNull Hand var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "hand");
        boolean var2 = false;
        ItemStack var10000 = var0.getStackInHand(var1);
        Intrinsics.checkNotNullExpressionValue(var10000, "getItemInHand(...)");
        return var10000;
    }

    @NotNull
    public static final VertexConsumer texture(
            @NotNull VertexConsumer var0, float var1, float var2) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var3 = false;
        VertexConsumer var10000 = var0.texture(var1, var2);
        Intrinsics.checkNotNullExpressionValue(var10000, "setUv(...)");
        return var10000;
    }

    @NotNull
    public static final Collection<ScoreboardEntry> getScoreboardEntries(
            @NotNull Scoreboard var0, @NotNull ScoreboardObjective var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "objective");
        boolean var2 = false;
        Collection var10000 = var0.getScoreboardEntries(var1);
        Intrinsics.checkNotNullExpressionValue(var10000, "listPlayerScores(...)");
        return var10000;
    }

    @NotNull
    public static final VertexConsumer normal(
            @NotNull VertexConsumer var0, @NotNull Entry var1, float var2, float var3, float var4) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "entry");
        boolean var5 = false;
        VertexConsumer var10000 = var0.normal(var1, var2, var3, var4);
        Intrinsics.checkNotNullExpressionValue(var10000, "setNormal(...)");
        return var10000;
    }

    public static final int getTopYInclusive(@NotNull World var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.getTopYInclusive() - 1;
    }

    @NotNull
    public static final BlockHitResult raycast(@NotNull World var0, @NotNull RaycastContext var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "context");
        boolean var2 = false;
        BlockHitResult var10000 = var0.raycast(var1);
        Intrinsics.checkNotNullExpressionValue(var10000, "clip(...)");
        return var10000;
    }

    @NotNull
    public static final Text getSuffix(@NotNull Team var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Text var10000 = var0.getSuffix();
        Intrinsics.checkNotNullExpressionValue(var10000, "getPlayerSuffix(...)");
        return var10000;
    }

    @NotNull
    public static final Vec3d multiply(@NotNull Vec3d var0, double var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var3 = false;
        Vec3d var10000 = var0.multiply(var1);
        Intrinsics.checkNotNullExpressionValue(var10000, "scale(...)");
        return var10000;
    }

    public static final void setStack(@NotNull Slot var0, @NotNull ItemStack var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "stack");
        boolean var2 = false;
        var0.setStackNoCallbacks(var1);
    }

    public static final float getWidth(@NotNull Entity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.getWidth();
    }

    @NotNull
    public static final VertexConsumer vertex(
            @NotNull VertexConsumer var0, @NotNull Entry var1, float var2, float var3, float var4) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "entry");
        boolean var5 = false;
        VertexConsumer var10000 = var0.vertex(var1, var2, var3, var4);
        Intrinsics.checkNotNullExpressionValue(var10000, "addVertex(...)");
        return var10000;
    }

    @NotNull
    public static final BufferBuilderStorage getBufferBuilders(@NotNull MinecraftClient var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        BufferBuilderStorage var10000 = var0.getBufferBuilders();
        Intrinsics.checkNotNullExpressionValue(var10000, "renderBuffers(...)");
        return var10000;
    }

    @NotNull
    public static final ItemStack getMainHandStack(@NotNull LivingEntity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        ItemStack var10000 = var0.getMainHandStack();
        Intrinsics.checkNotNullExpressionValue(var10000, "getMainHandItem(...)");
        return var10000;
    }

    public static final void removeTeam(@NotNull Scoreboard var0, @NotNull Team var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "team");
        boolean var2 = false;
        var0.removeTeam(var1);
    }

    @NotNull
    public static final Box expand(@NotNull Box var0, double var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var3 = false;
        Box var10000 = var0.expand(var1);
        Intrinsics.checkNotNullExpressionValue(var10000, "inflate(...)");
        return var10000;
    }

    public static final double getLengthSqr(@NotNull Vec3d var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.lengthSquared();
    }

    @NotNull
    public static final VertexConsumer vertex(
            @NotNull VertexConsumer var0, float var1, float var2, float var3) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var4 = false;
        VertexConsumer var10000 = var0.vertex(var1, var2, var3);
        Intrinsics.checkNotNullExpressionValue(var10000, "addVertex(...)");
        return var10000;
    }

    @NotNull
    public static final Text getPrefix(@NotNull Team var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Text var10000 = var0.getPrefix();
        Intrinsics.checkNotNullExpressionValue(var10000, "getPlayerPrefix(...)");
        return var10000;
    }

    @Nullable
    public static final Entity getEntityById(@NotNull ClientWorld var0, int var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var2 = false;
        return var0.getEntityById(var1);
    }

    public static final void setLastPositionAndAngles(
            @NotNull Entity var0, @NotNull Vec3d var1, float var2, float var3) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "position");
        boolean var4 = false;
        var0.setLastPositionAndAngles(var1, var2, var3);
    }

    public static final boolean hasForwardMovement(@NotNull Input var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var1 = false;
        return var0.hasForwardMovement();
    }

    public static final boolean canConsume(@NotNull PlayerEntity var0, boolean var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var2 = false;
        return var0.canConsume(var1);
    }

    @NotNull
    public static final Vec3d getPos(@NotNull HitResult var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Vec3d var10000 = var0.getPos();
        Intrinsics.checkNotNullExpressionValue(var10000, "getLocation(...)");
        return var10000;
    }

    @NotNull
    public static final Collection<StatusEffectInstance> getStatusEffects(
            @NotNull LivingEntity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Collection var10000 = var0.getStatusEffects();
        Intrinsics.checkNotNullExpressionValue(var10000, "getActiveEffects(...)");
        return var10000;
    }

    public static final void setPitch(@NotNull Entity var0, float var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        var0.setPitch(var1);
    }

    @NotNull
    public static final Vec3d getVelocity(@NotNull Entity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Vec3d var10000 = var0.getVelocity();
        Intrinsics.checkNotNullExpressionValue(var10000, "getDeltaMovement(...)");
        return var10000;
    }

    @NotNull
    public static final RegistryEntry<StatusEffect> getEffectType(
            @NotNull StatusEffectInstance var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        RegistryEntry var10000 = var0.getEffectType();
        Intrinsics.checkNotNullExpressionValue(var10000, "getEffect(...)");
        return var10000;
    }

    @NotNull
    public static final Vec3d getPos(@NotNull Entity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Vec3d var10000 = var0.getEntityPos();
        Intrinsics.checkNotNullExpressionValue(var10000, "position(...)");
        return var10000;
    }

    @NotNull
    public static final VertexConsumer color(
            @NotNull VertexConsumer var0, int var1, int var2, int var3, int var4) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var5 = false;
        VertexConsumer var10000 = var0.color(var1, var2, var3, var4);
        Intrinsics.checkNotNullExpressionValue(var10000, "setColor(...)");
        return var10000;
    }

    @Nullable
    public static final Team getTeam(@NotNull Scoreboard var0, @NotNull String var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "name");
        boolean var2 = false;
        return var0.getTeam(var1);
    }

    @NotNull
    public static final Text getName(@NotNull ItemStack var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Text var10000 = var0.getName();
        Intrinsics.checkNotNullExpressionValue(var10000, "getHoverName(...)");
        return var10000;
    }

    @NotNull
    public static final VertexConsumer light(@NotNull VertexConsumer var0, int var1, int var2) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var3 = false;
        VertexConsumer var10000 = var0.light(var1, var2);
        Intrinsics.checkNotNullExpressionValue(var10000, "setUv2(...)");
        return var10000;
    }

    @NotNull
    public static final Camera getCamera(@NotNull GameRenderer var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Camera var10000 = var0.getCamera();
        Intrinsics.checkNotNullExpressionValue(var10000, "getMainCamera(...)");
        return var10000;
    }

    public static final float getYaw(@NotNull Entity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.getYaw();
    }

    public static final int getFontHeight(@NotNull TextRenderer var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.fontHeight;
    }

    @NotNull
    public static final Box offset(@NotNull Box var0, @NotNull Vec3d var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "offset");
        boolean var2 = false;
        Box var10000 = var0.offset(var1);
        Intrinsics.checkNotNullExpressionValue(var10000, "move(...)");
        return var10000;
    }

    @NotNull
    public static final GpuTextureView getGlTextureView(@NotNull AbstractTexture var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        GpuTextureView var10000 = var0.getGlTextureView();
        Intrinsics.checkNotNullExpressionValue(var10000, "getTextureView(...)");
        return var10000;
    }

    @NotNull
    public static final String getTranslationKey(@NotNull StatusEffectInstance var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        String var10000 = var0.getTranslationKey();
        Intrinsics.checkNotNullExpressionValue(var10000, "getDescriptionId(...)");
        return var10000;
    }

    @NotNull
    public static final Scoreboard getScoreboard(@NotNull PlayerEntity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Scoreboard var10000 = var0.getEntityWorld().getScoreboard();
        Intrinsics.checkNotNullExpressionValue(var10000, "getScoreboard(...)");
        return var10000;
    }

    public static final void setVelocity(@NotNull Entity var0, @NotNull Vec3d var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "value");
        var0.setVelocity(var1);
    }

    public static final void draw(@NotNull Immediate var0, @NotNull RenderLayer var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "layer");
        boolean var2 = false;
        var0.draw(var1);
    }

    public static final float getHeadYaw(@NotNull LivingEntity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.getHeadYaw();
    }

    public static final void setHeadYaw(@NotNull LivingEntity var0, float var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        var0.setHeadYaw(var1);
    }

    public static final boolean getHasNoGravity(@NotNull Entity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.hasNoGravity();
    }

    @NotNull
    public static final Box offset(@NotNull Box var0, double var1, double var3, double var5) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var7 = false;
        Box var10000 = var0.offset(var1, var3, var5);
        Intrinsics.checkNotNullExpressionValue(var10000, "move(...)");
        return var10000;
    }

    @NotNull
    public static final Vec3d multiply(@NotNull Vec3d var0, double var1, double var3, double var5) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var7 = false;
        Vec3d var10000 = var0.multiply(new Vec3d(var1, var3, var5));
        Intrinsics.checkNotNullExpressionValue(var10000, "multiply(...)");
        return var10000;
    }

    public static final void setYaw(@NotNull Entity var0, float var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        var0.setYaw(var1);
    }

    @NotNull
    public static final Box expand(@NotNull Box var0, double var1, double var3, double var5) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var7 = false;
        Box var10000 = var0.expand(var1, var3, var5);
        Intrinsics.checkNotNullExpressionValue(var10000, "inflate(...)");
        return var10000;
    }

    public static final int getWidth(@NotNull TextRenderer var0, @NotNull OrderedText var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "text");
        boolean var2 = false;
        return var0.getWidth(var1);
    }

    @NotNull
    public static final VertexConsumer normal(
            @NotNull VertexConsumer var0, float var1, float var2, float var3) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var4 = false;
        VertexConsumer var10000 = var0.normal(var1, var2, var3);
        Intrinsics.checkNotNullExpressionValue(var10000, "setNormal(...)");
        return var10000;
    }

    public static final int getWidth(@NotNull TextRenderer var0, @NotNull String var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "text");
        boolean var2 = false;
        return var0.getWidth(var1);
    }

    public static final void draw(@NotNull Immediate var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var1 = false;
        var0.draw();
    }

    public static final boolean shouldShowParticles(@NotNull StatusEffectInstance var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        boolean var1 = false;
        return var0.shouldShowParticles();
    }

    @NotNull
    public static final Team addTeam(@NotNull Scoreboard var0, @NotNull String var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "name");
        boolean var2 = false;
        Team var10000 = var0.addTeam(var1);
        Intrinsics.checkNotNullExpressionValue(var10000, "addPlayerTeam(...)");
        return var10000;
    }

    public static final boolean addScoreHolderToTeam(
            @NotNull Scoreboard var0, @NotNull String var1, @NotNull Team var2) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "scoreHolder");
        Intrinsics.checkNotNullParameter(var2, "team");
        boolean var3 = false;
        return var0.addScoreHolderToTeam(var1, var2);
    }

    public static final boolean hasStatusEffect(
            @NotNull LivingEntity var0, @NotNull RegistryEntry<StatusEffect> var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "effect");
        boolean var2 = false;
        return var0.hasStatusEffect(var1);
    }

    public static final boolean isClimbing(@NotNull LivingEntity var0) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        return var0.isClimbing();
    }

    public static final void setNameTagVisibilityRule(
            @NotNull Team var0, @NotNull VisibilityRule var1) {
        Intrinsics.checkNotNullParameter(var0, "<this>");
        Intrinsics.checkNotNullParameter(var1, "visibility");
        boolean var2 = false;
        var0.setNameTagVisibilityRule(var1);
    }
}
