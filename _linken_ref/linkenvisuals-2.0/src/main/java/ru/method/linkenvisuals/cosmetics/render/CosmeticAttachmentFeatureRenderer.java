package ru.method.linkenvisuals.cosmetics.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.Nullable;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.cosmetics.model.CosmeticSlot;
import ru.method.linkenvisuals.cosmetics.preview.CosmeticPreviewState;
import ru.method.linkenvisuals.cosmetics.service.CosmeticsService;

import java.util.UUID;

@Environment(EnvType.CLIENT)
public class CosmeticAttachmentFeatureRenderer extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
    private static final CosmeticSlot[] ATTACHMENT_SLOTS = {
            CosmeticSlot.HAT,
            CosmeticSlot.HEAD,
            CosmeticSlot.BODY,
            CosmeticSlot.SHIELD,
            CosmeticSlot.WINGS
    };

    public CosmeticAttachmentFeatureRenderer(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
        super(context);
    }

    @Override
    public void render(
            MatrixStack matrices,
            VertexConsumerProvider vertexConsumers,
            int light,
            PlayerEntityRenderState state,
            float limbAngle,
            float limbDistance
    ) {
        if (state == null || state.spectator || state.invisibleToPlayer) {
            return;
        }

        LinkenVisuals instance = LinkenVisuals.getInstance();
        if (instance == null) {
            return;
        }

        CosmeticsService service = instance.getCosmeticsService();
        if (service == null) {
            return;
        }

        UUID uuid = resolveUuid(state);
        String name = state.name;
        if (!service.shouldRender(uuid, name)) {
            return;
        }

        PlayerEntityModel playerModel = getContextModel();
        PlayerEntity player = resolvePlayer(state);
        boolean entityMoving = isEntityMoving(player);

        // Наруто-наклон корпуса (из LivingEntityRendererMixin) снимается до фич — повторяем его здесь,
        // чтобы шапка/крылья следовали за наклонённой моделью, а не висели на исходном месте.
        boolean lean = CosmeticPosePatch.active;

        for (CosmeticSlot slot : ATTACHMENT_SLOTS) {
            if (!service.hasAttachment(slot, uuid, name)) {
                continue;
            }

            // Только шляпы приподнимаются над бронёй; маски и очки остаются на лице.
            float headLift = !ru.method.linkenvisuals.cosmetics.character.RudyCharacter.active(state) && slot == CosmeticSlot.HAT
                    && player != null
                    && !player.getEquippedStack(net.minecraft.entity.EquipmentSlot.HEAD).isEmpty()
                    ? 0.17f : 0f;
            if (lean) {
                matrices.push();
                applyLean(matrices);
            }
            CosmeticRenderHelper.renderAttachment(
                    matrices,
                    vertexConsumers,
                    light,
                    playerModel,
                    service.resolveDefinition(slot, uuid, name),
                    slot,
                    limbDistance,
                    entityMoving,
                    headLift,
                    0f,
                    uuid,
                    name
            );
            if (lean) {
                matrices.pop();
            }
        }
    }

    /** Тот же наклон корпуса, что применяет Наруто-поза в LivingEntityRendererMixin вокруг рендера модели. */
    private static void applyLean(MatrixStack matrices) {
        matrices.translate(0f, CosmeticPosePatch.pivotY, 0f);
        matrices.multiply(RotationAxis.POSITIVE_X.rotation(CosmeticPosePatch.leanRad));
        matrices.translate(0f, -CosmeticPosePatch.pivotY, 0f);
    }

    private static boolean isEntityMoving(PlayerEntity player) {
        if (player == null) {
            return false;
        }
        return Math.abs(player.getX() - player.prevX) > 0.0001
                || Math.abs(player.getZ() - player.prevZ) > 0.0001;
    }

    @Nullable
    private PlayerEntity resolvePlayer(PlayerEntityRenderState state) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && state.name != null) {
            String selfName = client.player.getGameProfile().getName();
            if (selfName != null && selfName.equalsIgnoreCase(state.name)) {
                return client.player;
            }
        }
        if (client.world == null || state.name == null) {
            return null;
        }
        for (PlayerEntity player : client.world.getPlayers()) {
            if (player.getGameProfile().getName() != null
                    && player.getGameProfile().getName().equalsIgnoreCase(state.name)) {
                return player;
            }
        }
        return null;
    }

    @Nullable
    private UUID resolveUuid(PlayerEntityRenderState state) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (CosmeticPreviewState.isActive() && client.player != null) {
            return client.player.getUuid();
        }
        if (client.player != null && state.name != null) {
            String selfName = client.player.getGameProfile().getName();
            if (selfName != null && selfName.equalsIgnoreCase(state.name)) {
                return client.player.getUuid();
            }
        }
        if (client.getNetworkHandler() == null || state.name == null) {
            return null;
        }
        PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(state.name);
        return entry == null ? null : entry.getProfile().getId();
    }
}
