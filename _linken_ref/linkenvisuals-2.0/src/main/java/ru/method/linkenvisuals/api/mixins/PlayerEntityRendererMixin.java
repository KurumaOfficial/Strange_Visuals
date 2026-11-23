package ru.method.linkenvisuals.api.mixins;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.api.accessors.ICapeRenderState;
import ru.method.linkenvisuals.api.accessors.ICapeSimulationHolder;
import ru.method.linkenvisuals.cosmetics.preview.CosmeticPreviewState;
import ru.method.linkenvisuals.cosmetics.wave.CapeSimulation;
import ru.method.linkenvisuals.cosmetics.render.CosmeticAttachmentFeatureRenderer;
import ru.method.linkenvisuals.cosmetics.service.CosmeticsService;
import ru.method.linkenvisuals.modules.impl.render.SelfNametags;
import ru.method.linkenvisuals.utils.text.StreamerModeUtils;
import ru.method.linkenvisuals.utils.text.SyncedUserTextUtils;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin extends LivingEntityRenderer<AbstractClientPlayerEntity, PlayerEntityRenderState, PlayerEntityModel> {

    protected PlayerEntityRendererMixin(EntityRendererFactory.Context ctx, PlayerEntityModel model, float shadowRadius) {
        super(ctx, model, shadowRadius);
    }

    @Inject(method = "updateRenderState(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V", at = @At("TAIL"))
    private void linkenvisuals$character(AbstractClientPlayerEntity player, PlayerEntityRenderState state, float delta, CallbackInfo ci) {
        LinkenVisuals instance = LinkenVisuals.getInstance();
        CosmeticsService service = instance == null ? null : instance.getCosmeticsService();
        boolean selected = service != null && service.shouldRender(player.getUuid(), player.getGameProfile().getName())
                && "character_rudy".equals(service.resolveDefinition(ru.method.linkenvisuals.cosmetics.model.CosmeticSlot.CHARACTER,
                        player.getUuid(), player.getGameProfile().getName()).id())
                && ru.method.linkenvisuals.cosmetics.character.RudyCharacter.available();
        ((ru.method.linkenvisuals.api.accessors.ICharacterRenderState) state).linkenvisuals$setRudy(selected);
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void linkenvisuals$registerCosmeticFeatures(EntityRendererFactory.Context ctx, boolean slim, CallbackInfo ci) {
        this.addFeature(new CosmeticAttachmentFeatureRenderer(this));
    }

    @Inject(method = "updateRenderState(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V", at = @At("RETURN"))
    private void linkenvisuals$applyCosmeticCape(AbstractClientPlayerEntity player, PlayerEntityRenderState state, float tickDelta, CallbackInfo ci) {
        if (player == null || state == null || state.skinTextures == null) {
            return;
        }
        LinkenVisuals instance = LinkenVisuals.getInstance();
        CosmeticsService service = instance == null ? null : instance.getCosmeticsService();
        Identifier cape = service == null
                ? null
                : service.resolveCapeTexture(player.getUuid(), player.getGameProfile().getName());
        if (cape != null) {
            SkinTextures original = state.skinTextures;
            state.skinTextures = new SkinTextures(
                    original.texture(),
                    original.textureUrl(),
                    cape,
                    original.elytraTexture(),
                    original.model(),
                    original.secure()
            );
            // Ваниль в updateRenderState ставит capeVisible = (есть ванильный плащ) && (часть CAPE не скрыта)
            // ЕЩЁ ДО нашего миксина. У офлайн-аккаунта ванильного плаща нет → capeVisible=false → и наш
            // wave-плащ, и ванильный рендер плаща пропускаются. Раз косметический плащ назначен явно —
            // форсим видимость (иначе плащ не рисуется ни на игроке, ни в превью).
            state.capeVisible = true;
        }
        // Физику плаща цепляем ПОСЛЕ подмены текстуры — иначе косметический плащ (у которого нет
        // ванильной текстуры) в этот кадр посчитался бы «без плаща» и остался бы статичным.
        linkenvisuals$attachCapeSimulation(player, state, tickDelta);
    }

    /**
     * Физика плаща живёт на игроке, а рисует её фича-рендерер, который сущность уже не видит —
     * прокидываем ссылку и всё нужное для позы в стейт. Цепочка строится лениво здесь же: у игроков,
     * которых мы ни разу не рисовали с плащом, симуляция не тикает вообще.
     */
    private void linkenvisuals$attachCapeSimulation(AbstractClientPlayerEntity player, PlayerEntityRenderState state, float tickDelta) {
        if (!(state instanceof ICapeRenderState capeState)) {
            return;
        }
        if (state.invisible || !state.capeVisible || state.skinTextures == null
                || state.skinTextures.capeTexture() == null) {
            capeState.linkenvisuals$setCapeSimulation(null);
            return;
        }
        CapeSimulation simulation = ((ICapeSimulationHolder) player).linkenvisuals$capeSimulation();
        simulation.build(player);
        capeState.linkenvisuals$setCapeSimulation(simulation);
        capeState.linkenvisuals$setCapeTickDelta(tickDelta);
        // Своё приседание, а не state.sneaking: SelfNametags обнуляет его у локального игрока.
        capeState.linkenvisuals$setCapeCrouching(player.isInSneakingPose());
    }

    @Inject(method = "updateRenderState(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V", at = @At("RETURN"))
    private void linkenvisuals$applyAllSkins(AbstractClientPlayerEntity player, PlayerEntityRenderState state, float tickDelta, CallbackInfo ci) {
        if (state == null || state.skinTextures == null) {
            return;
        }
        Identifier override = ru.method.linkenvisuals.modules.impl.render.AllSkins.skinOverride();
        if (override == null) {
            return;
        }
        SkinTextures o = state.skinTextures;
        // Подмена текстуры скина у всех игроков, остальное (плащ/элитры/модель) сохраняем.
        state.skinTextures = new SkinTextures(
                override,
                o.textureUrl(),
                o.capeTexture(),
                o.elytraTexture(),
                o.model(),
                o.secure()
        );
    }

    @Inject(method = "updateRenderState(Lnet/minecraft/client/network/AbstractClientPlayerEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V", at = @At("RETURN"))
    private void linkenvisuals$sanitizeSelfRenderState(AbstractClientPlayerEntity player, PlayerEntityRenderState state, float tickDelta, CallbackInfo ci) {
        if (state == null) {
            return;
        }
        if (CosmeticPreviewState.suppressesEntityLabel()) {
            state.displayName = null;
            state.playerName = null;
            state.name = null;
            return;
        }
        LinkenVisuals instance = LinkenVisuals.getInstance();
        MinecraftClient client = MinecraftClient.getInstance();
        if (instance == null || client == null || client.player == null || player != client.player) {
            return;
        }
        SelfNametags selfNametags = instance.getModuleManager().getModule(SelfNametags.class);
        boolean enabled = selfNametags != null && selfNametags.isToggle();
        if (!enabled) {
            return;
        }
        state.sneaking = false;
        if (state.displayName != null) {
            state.displayName = StreamerModeUtils.sanitizeSelfNametag(state.displayName);
        }
    }

    @Inject(
            method = "renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void linkenvisuals$skipCosmeticPreviewPlayerLabel(CallbackInfo ci) {
        if (CosmeticPreviewState.suppressesEntityLabel()) {
            ci.cancel();
        }
    }

    @Inject(
            method = "renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At("HEAD"),
            require = 0
    )
    private void linkenvisuals$beginSelfNametagRender(PlayerEntityRenderState state, Text text, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        // Тот же HEAD занимает linkenvisuals$skipCosmeticPreviewPlayerLabel с ci.cancel(), а порядок
        // инжекторов Mixin не гарантирует. Если сначала выполнимся мы, а потом придёт cancel —
        // RETURN не наступит, глубина протечёт и останется поднятой ДО КОНЦА СЕССИИ: после этого
        // весь рисуемый текст пойдёт по пути self-неймтега. Проверяем то же условие сами.
        if (CosmeticPreviewState.suppressesEntityLabel()) {
            return;
        }
        if (linkenvisuals$isSelfNametagState(state)) {
            StreamerModeUtils.beginSelfNametagRender();
        }
    }

    @Inject(
            method = "renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At("RETURN"),
            require = 0
    )
    private void linkenvisuals$endSelfNametagRender(PlayerEntityRenderState state, Text text, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        if (linkenvisuals$isSelfNametagState(state)) {
            StreamerModeUtils.endSelfNametagRender();
        }
    }

    @ModifyVariable(
            method = "renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0,
            require = 0
    )
    private Text linkenvisuals$sanitizePlayerLabel(Text text, PlayerEntityRenderState state, Text originalText, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        LinkenVisuals instance = LinkenVisuals.getInstance();
        MinecraftClient client = MinecraftClient.getInstance();
        Text label = text;
        if (instance != null && client != null && client.player != null && state != null) {
            SelfNametags selfNametags = instance.getModuleManager().getModule(SelfNametags.class);
            String selfName = client.player.getGameProfile().getName();
            if (selfNametags != null && selfNametags.isToggle()
                    && selfName != null
                    && state.name != null
                    && state.name.equalsIgnoreCase(selfName)) {
                label = StreamerModeUtils.sanitizeSelfNametag(text);
            } else {
                label = StreamerModeUtils.sanitizePlayerLabel(text);
            }
        } else {
            label = StreamerModeUtils.sanitizePlayerLabel(text);
        }
        // Бейдж синк-юзера на неймтег в мире, как в табе: повторно вставляем ПОСЛЕ санитайза
        // стример-режима. Раньше значок был только у таба (там есть re-insert на финализации draw),
        // а неймтег полагался на единственное значение getDisplayName, которое санитайз мог потерять —
        // отсюда «в табе есть, у ника нет». applyBadgeForPlayerSanitized идемпотентен (если бейдж уже
        // на месте — репозиционирует/ничего не делает). uuid=null → матч по имени (self и другие).
        if (state != null && state.name != null) {
            label = SyncedUserTextUtils.applyBadgeForPlayerSanitized(label, null, state.name);
        }
        return label;
    }

    private boolean linkenvisuals$isSelfNametagState(PlayerEntityRenderState state) {
        LinkenVisuals instance = LinkenVisuals.getInstance();
        MinecraftClient client = MinecraftClient.getInstance();
        if (instance == null || client == null || client.player == null || state == null) {
            return false;
        }
        SelfNametags selfNametags = instance.getModuleManager().getModule(SelfNametags.class);
        String selfName = client.player.getGameProfile().getName();
        return selfNametags != null
                && selfNametags.isToggle()
                && selfName != null
                && state.name != null
                && state.name.equalsIgnoreCase(selfName);
    }
}
