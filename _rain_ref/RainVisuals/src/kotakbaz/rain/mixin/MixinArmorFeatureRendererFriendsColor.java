package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.player.FriendsColorModule;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ArmorFeatureRenderer.class)
public abstract class MixinArmorFeatureRendererFriendsColor<
        S extends BipedEntityRenderState,
        M extends BipedEntityModel<S>,
        A extends BipedEntityModel<S>> {
    @Unique private EquipmentSlot rain$currentArmorSlot;
    @Unique private BipedEntityRenderState rain$currentArmorRenderState;

    @Unique
    private boolean rain$isInvisible(int i) {
        return this.rain$getEntity(i) instanceof LivingEntity livingentity
                && livingentity.hasStatusEffect(StatusEffects.INVISIBILITY);
    }

    @Unique
    private String rain$getPlayerName(PlayerEntityRenderState playerentityrenderstate) {
        if (this.rain$getEntity(playerentityrenderstate.id) instanceof PlayerEntity playerentity) {
            return playerentity.getGameProfile().name();
        } else {
            return playerentityrenderstate.displayName == null
                    ? null
                    : playerentityrenderstate.displayName.getString();
        }
    }

    @Unique
    private Entity rain$getEntity(int i) {
        MinecraftClient minecraftclient = MinecraftClient.getInstance();
        return minecraftclient.world == null ? null : minecraftclient.world.getEntityById(i);
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void rain$captureRenderState(
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            int i,
            S s,
            float f,
            float f1,
            CallbackInfo callbackinfo) {
        this.rain$currentArmorRenderState = s;
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void rain$clearRenderState(
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            int i,
            S s,
            float f,
            float f1,
            CallbackInfo callbackinfo) {
        this.rain$currentArmorRenderState = null;
    }

    @Inject(method = "renderArmor", at = @At("RETURN"))
    private void rain$clearArmorSlot(
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            ItemStack itemstack,
            EquipmentSlot equipmentslot,
            int i,
            S s,
            CallbackInfo callbackinfo) {
        this.rain$currentArmorSlot = null;
    }

    @ModifyVariable(method = "renderArmor", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private ItemStack rain$replaceFriendArmor(ItemStack itemstack) {
        if (this.rain$currentArmorRenderState
                instanceof PlayerEntityRenderState playerentityrenderstate) {
            boolean flag = this.rain$isInvisible(playerentityrenderstate.id);
            String s = this.rain$getPlayerName(playerentityrenderstate);
            if (!FriendsColorModule.INSTANCE.shouldReplaceArmor(s, flag)) {
                return itemstack;
            }

            ItemStack itemstack1 =
                    FriendsColorModule.INSTANCE.createReplacementArmor(this.rain$currentArmorSlot);
            return itemstack1 != null ? itemstack1 : itemstack;
        } else {
            return itemstack;
        }
    }

    @Inject(method = "renderArmor", at = @At("HEAD"))
    private void rain$captureArmorSlot(
            MatrixStack matrixstack,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            ItemStack itemstack,
            EquipmentSlot equipmentslot,
            int i,
            S s,
            CallbackInfo callbackinfo) {
        this.rain$currentArmorSlot = equipmentslot;
    }
}
