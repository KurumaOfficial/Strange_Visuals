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

    /** Supplies geometry or small changes to the game's existing model layers. */
    sealed interface Appearance permits ModelParts, AvatarAppearance {}

    record ModelParts(PlayerDecorations.Decoration world, PlayerDecorations.Decoration doll) implements Appearance {
        public ModelParts {
            Objects.requireNonNull(world, "world");
            Objects.requireNonNull(doll, "doll");
        }
    }

    /** Edits only the transient render state, shared by the world and the doll. */
    @FunctionalInterface
    non-sealed interface AvatarAppearance extends Appearance {
        void apply(AvatarRenderState state);
    }

    /**
     * Labels use the client's localization; a name key that begins with {@code =} is shown as it is, without
     * the {@code =}, for a name that comes from the player (a file's name). Render callbacks are only called
     * for equipped items, and on the doll for the item being tried on ({@link #preview}).
     */
    record Item(String id, String nameKey, String descriptionKey, List<Setting<?>> settings,
                BooleanSupplier equipped, Consumer<Boolean> equip, Appearance appearance) {
        public Item {
            validateId(id);
            Objects.requireNonNull(nameKey, "nameKey");
            Objects.requireNonNull(descriptionKey, "descriptionKey");
            settings = List.copyOf(settings);
            Objects.requireNonNull(equipped, "equipped");
            Objects.requireNonNull(equip, "equip");
            Objects.requireNonNull(appearance, "appearance");
        }

        public Item(String id, String nameKey, String descriptionKey, List<Setting<?>> settings,
                    BooleanSupplier equipped, Consumer<Boolean> equip, PlayerDecorations.Decoration world,
                    PlayerDecorations.Decoration doll) {
            this(id, nameKey, descriptionKey, settings, equipped, equip, new ModelParts(world, doll));
        }
    }

    void register(Category category, Item item);

    /**
     * Takes an item out again, for a list that follows something outside the client (a folder of capes).
     *
     * @return whether the item was registered
     */
    boolean remove(String itemId);

    /** The registered categories, in insertion order. */
    List<Category> categories();

    List<Item> items(String categoryId);

    /**
     * Tries {@code itemId} on the doll without wearing it (ADR-0476): the doll shows it, in place of what is worn
     * from its category, until another item or {@code null} is tried on. The world keeps what is worn.
     */
    void preview(String itemId);

    /** The item being tried on, or {@code null}. */
    String previewed();

    /** Applies cosmetics drawn by the game's own layers, for the world avatar or the doll, before the state is submitted. */
    void prepare(AvatarRenderState state, boolean doll);

    /** Submits the selected model parts for either the world avatar or the pause-menu doll. */
    void submit(boolean doll, PoseStack pose, SubmitNodeCollector nodes, int light, AvatarRenderState state, PlayerModel model);

    private static void validateId(String id) {
        if (id == null || !id.matches("[a-z][a-z0-9_]*")) {
            throw new IllegalArgumentException("Invalid cosmetic identifier: " + id);
        }
    }
}
