package dev.kuruma.core.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.Cosmetics;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Registers cosmetic items once, keeps category order and isolates render failures per item. */
public final class CosmeticsRegistry implements Cosmetics {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/cosmetics");

    private final Map<String, Category> categories = new LinkedHashMap<>();
    private final Map<String, List<Item>> items = new LinkedHashMap<>();
    private final List<Item> modelParts = new ArrayList<>();
    private final List<Item> avatarLooks = new ArrayList<>();
    private final Set<String> ids = new HashSet<>();
    private final Set<String> failed = new HashSet<>();

    @Override
    public void register(Category category, Item item) {
        var existing = categories.get(category.id());
        if (existing != null && !existing.equals(category)) {
            throw new IllegalArgumentException("Conflicting cosmetic category " + category.id());
        }
        if (!ids.add(item.id())) {
            throw new IllegalArgumentException("Duplicate cosmetic item " + item.id());
        }
        categories.putIfAbsent(category.id(), category);
        items.computeIfAbsent(category.id(), ignored -> new ArrayList<>()).add(item);
        if (item.appearance() instanceof AvatarAppearance) {
            avatarLooks.add(item);
        } else {
            modelParts.add(item);
        }
    }

    @Override
    public boolean remove(String itemId) {
        if (!ids.remove(itemId)) {
            return false;
        }
        items.values().forEach(list -> list.removeIf(item -> item.id().equals(itemId)));
        modelParts.removeIf(item -> item.id().equals(itemId));
        avatarLooks.removeIf(item -> item.id().equals(itemId));
        failed.remove(itemId);
        return true;
    }

    @Override
    public List<Category> categories() {
        return List.copyOf(categories.values());
    }

    @Override
    public List<Item> items(String categoryId) {
        return List.copyOf(items.getOrDefault(categoryId, List.of()));
    }

    @Override
    public void prepare(AvatarRenderState state) {
        if (state.isInvisible || state.isInvisibleToPlayer || state.isSpectator) {
            return;
        }
        for (var item : avatarLooks) {
            if (!ready(item)) {
                continue;
            }
            try {
                ((AvatarAppearance) item.appearance()).apply(state);
            } catch (RuntimeException exception) {
                fail(item, exception);
            }
        }
    }

    @Override
    public void submit(boolean doll, PoseStack pose, SubmitNodeCollector nodes, int light, AvatarRenderState state,
                       PlayerModel model) {
        if (!doll && (state.isInvisible || state.isInvisibleToPlayer || state.isSpectator)) {
            return;
        }
        for (var item : modelParts) {
            if (!ready(item)) {
                continue;
            }
            pose.pushPose();
            try {
                var parts = (ModelParts) item.appearance();
                var callback = doll ? parts.doll() : parts.world();
                callback.submit(pose, nodes, light, state, model);
            } catch (RuntimeException e) {
                fail(item, e);
            } finally {
                pose.popPose();
            }
        }
    }

    private boolean ready(Item item) {
        return !failed.contains(item.id()) && item.equipped().getAsBoolean();
    }

    private void fail(Item item, RuntimeException exception) {
        failed.add(item.id());
        LOGGER.error("Cosmetic '{}' failed while drawing", item.id(), exception);
    }
}
