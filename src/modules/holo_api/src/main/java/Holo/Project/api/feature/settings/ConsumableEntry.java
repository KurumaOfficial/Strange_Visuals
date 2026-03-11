/**
 * Immutable snapshot of one consumable item slot for the render thread.
 *
 * <p>Created per-tick by {@code ConsumableFeature} and passed via
 * {@link ConsumableHudSettings#entries()} to {@code ConsumableHudRenderer}.
 * The {@link net.minecraft.item.ItemStack} carries both the item identity
 * and the stack count (sum across the full inventory), so the renderer
 * can call {@code drawStackOverlay} directly to show the count badge.</p>
 *
 * <h2>Маппинг оригинала:</h2>
 * <pre>
 * draggables/Consumable.java:  itemCounts.put(itemType, count)  → ItemStack(item, count)
 * RECODE: ConsumableEntry(stack, typeName)
 * </pre>
 *
 * @param stack    item stack with count set to total inventory count
 * @param typeName display name of the item type (e.g. "Golden Apple"), used for debug only
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.settings;

import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public record ConsumableEntry(@NotNull ItemStack stack, @NotNull String typeName) {}
