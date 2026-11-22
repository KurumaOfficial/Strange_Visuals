package dev.kuruma.api.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.setting.Setting;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

/** Extensible cosmetic catalog shared by the pause menu and the player render layer. Client thread. */
public interface Cosmetics {

    record Category(String id, String nameKey) {
        public Category {
            validateId(id);
            Objects.requireNonNull(nameKey, "nameKey");
        }
    }

    /** Labels use the client's localization. Render callbacks are only called for equipped items. */
    record Item(String id, String nameKey, String descriptionKey, List<Setting<?>> settings,
                BooleanSupplier equipped, Consumer<Boolean> equip, PlayerDecorations.Decoration world,
                PlayerDecorations.Decoration doll) {
        public Item {
            validateId(id);
            Objects.requireNonNull(nameKey, "nameKey");
            Objects.requireNonNull(descriptionKey, "descriptionKey");
            settings = List.copyOf(settings);
            Objects.requireNonNull(equipped, "equipped");
            Objects.requireNonNull(equip, "equip");
            Objects.requireNonNull(world, "world");
            Objects.requireNonNull(doll, "doll");
        }
    }

    void register(Category category, Item item);

    /** The registered categories, in insertion order. */
    List<Category> categories();

    List<Item> items(String categoryId);

    /** Submits the selected model parts for either the world avatar or the pause-menu doll. */
    void submit(boolean doll, PoseStack pose, SubmitNodeCollector nodes, int light, AvatarRenderState state, PlayerModel model);

    private static void validateId(String id) {
        if (id == null || !id.matches("[a-z][a-z0-9_]*")) {
            throw new IllegalArgumentException("Invalid cosmetic identifier: " + id);
        }
    }
}
