package dev.kuruma.core.client;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.Cosmetics;
import java.util.ArrayList;
import java.util.HashMap;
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

/**
 * Registers cosmetic items once, keeps category order and isolates render failures per item. On the doll an item
 * can be tried on (ADR-0476): it is drawn last, in place of what is worn from its category; a failure while it is
 * only tried on does not keep it from being drawn once it is worn.
 */
public final class CosmeticsRegistry implements Cosmetics {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/cosmetics");

    private final Map<String, Category> categories = new LinkedHashMap<>();
    private final Map<String, List<Item>> items = new LinkedHashMap<>();
    private final List<Item> modelParts = new ArrayList<>();
    private final List<Item> avatarLooks = new ArrayList<>();
    private final Set<String> ids = new HashSet<>();
    private final Set<String> failed = new HashSet<>();
    private final Set<String> previewFailed = new HashSet<>();
    private final Map<String, String> categoryOf = new HashMap<>();
    private Item preview;
    private String previewCategory;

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
        categoryOf.put(item.id(), category.id());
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
        previewFailed.remove(itemId);
        categoryOf.remove(itemId);
        if (preview != null && preview.id().equals(itemId)) {
            preview(null);
        }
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
    public void preview(String itemId) {
        preview = null;
        previewCategory = null;
        if (itemId == null) {
            return;
        }
        String category = categoryOf.get(itemId);
        if (category == null) {
            return;
        }
        for (var item : items.get(category)) {
            if (item.id().equals(itemId)) {
                preview = item;
                previewCategory = category;
                return;
            }
        }
    }

    @Override
    public String previewed() {
        return preview == null ? null : preview.id();
    }

    @Override
    public void prepare(AvatarRenderState state, boolean doll) {
        if (!doll && (state.isInvisible || state.isInvisibleToPlayer || state.isSpectator)) {
            return;
        }
        for (var item : avatarLooks) {
            if (shown(item, doll)) {
                apply(item, state, false);
            }
        }
        if (doll && preview != null && preview.appearance() instanceof AvatarAppearance && triable()) {
            apply(preview, state, !preview.equipped().getAsBoolean());
        }
    }

    private void apply(Item item, AvatarRenderState state, boolean onlyTried) {
        try {
            ((AvatarAppearance) item.appearance()).apply(state);
        } catch (RuntimeException exception) {
            fail(item, exception, onlyTried);
        }
    }

    @Override
    public void submit(boolean doll, PoseStack pose, SubmitNodeCollector nodes, int light, AvatarRenderState state,
                       PlayerModel model) {
        if (!doll && (state.isInvisible || state.isInvisibleToPlayer || state.isSpectator)) {
            return;
        }
        for (var item : modelParts) {
            if (shown(item, doll)) {
                submit(item, doll, false, pose, nodes, light, state, model);
            }
        }
        if (doll && preview != null && preview.appearance() instanceof ModelParts && triable()) {
            submit(preview, true, !preview.equipped().getAsBoolean(), pose, nodes, light, state, model);
        }
    }

    private void submit(Item item, boolean doll, boolean onlyTried, PoseStack pose, SubmitNodeCollector nodes, int light,
                        AvatarRenderState state, PlayerModel model) {
        pose.pushPose();
        try {
            var parts = (ModelParts) item.appearance();
            var callback = doll ? parts.doll() : parts.world();
            callback.submit(pose, nodes, light, state, model);
        } catch (RuntimeException e) {
            fail(item, e, onlyTried);
        } finally {
            pose.popPose();
        }
    }

    /** Whether {@code item} is drawn in its turn: worn, and on the doll neither tried on nor put aside for it. */
    private boolean shown(Item item, boolean doll) {
        if (failed.contains(item.id()) || !item.equipped().getAsBoolean()) {
            return false;
        }
        return !doll || preview == null || !previewCategory.equals(categoryOf.get(item.id()));
    }

    private boolean triable() {
        return !failed.contains(preview.id()) && !previewFailed.contains(preview.id());
    }

    private void fail(Item item, RuntimeException exception, boolean onlyTried) {
        (onlyTried ? previewFailed : failed).add(item.id());
        LOGGER.error("Cosmetic '{}' failed while drawing{}", item.id(), onlyTried ? " on the doll" : "", exception);
    }
}
