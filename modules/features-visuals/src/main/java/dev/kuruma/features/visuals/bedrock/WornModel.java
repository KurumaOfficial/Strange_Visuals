package dev.kuruma.features.visuals.bedrock;

import dev.kuruma.render.WorldTexture;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

/**
 * A model read for wearing: its geometry, its pose, its texture, and one drawer for the player in
 * the world and one for the doll of the cosmetics menu, so the two can wait in their frames' queues
 * at once.
 */
public final class WornModel {

    private final ModelCatalog.Entry entry;
    private final ModelPose pose;
    private final ModelDrawer world;
    private final ModelDrawer doll;
    private final WorldTexture texture;
    private RenderType type;

    WornModel(ModelCatalog.Entry entry, BedrockGeometry geometry, BedrockAnimations animations, WorldTexture texture) {
        this.entry = entry;
        this.pose = new ModelPose(geometry, animations);
        this.world = new ModelDrawer(geometry, pose);
        this.doll = new ModelDrawer(geometry, pose);
        this.texture = texture;
    }

    public ModelCatalog.Entry entry() {
        return entry;
    }

    public ModelPose pose() {
        return pose;
    }

    public ModelDrawer drawer(boolean forDoll) {
        return forDoll ? doll : world;
    }

    /**
     * Vanilla's cutout entity type, both sides drawn, for the model's texture; {@code null} when the
     * texture cannot be read. Render thread.
     */
    public RenderType type() {
        if (type == null) {
            Identifier id = texture.id();
            if (id != null) {
                type = RenderTypes.entityCutoutNoCull(id);
            }
        }
        return type;
    }
}
