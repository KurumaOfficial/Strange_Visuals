package ru.method.linkenvisuals.utils.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.feature.HeadFeatureRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ModelTransformationMode;
import ru.method.linkenvisuals.LinkenVisuals;

@Environment(EnvType.CLIENT)
public class NewYearHatFeatureRenderer extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {

    private static final ItemStack NEW_YEAR_HAT_STACK = createHatStack();

    public NewYearHatFeatureRenderer(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
        super(context);
    }

    private static ItemStack createHatStack() {
        ItemStack stack = new ItemStack(Items.STICK);
        stack.set(DataComponentTypes.ITEM_MODEL, LinkenVisuals.id("noviygod/hat"));
        return stack;
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, PlayerEntityRenderState state, float limbAngle, float limbDistance) {
        if (state.spectator || state.invisibleToPlayer) return;

        matrices.push();
        try {
            PlayerEntityModel model = this.getContextModel();
            model.getRootPart().rotate(matrices);
            model.getHead().rotate(matrices);
            HeadFeatureRenderer.translate(matrices, HeadFeatureRenderer.HeadTransformation.DEFAULT);

            MinecraftClient.getInstance()
                    .getItemRenderer()
                    .renderItem(NEW_YEAR_HAT_STACK, ModelTransformationMode.HEAD, light, OverlayTexture.DEFAULT_UV, matrices, vertexConsumers, null, 0);
        } finally {
            matrices.pop();
        }
    }
}
