package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.MarkRange;
import dev.kuruma.api.client.WorldRender;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/** Depth-tested outlines and labels for visible dropped stacks. */
public final class DroppedItemsFeature extends Feature implements WorldRender.Listener {

    private enum Shape { BOX, CORNERS }
    private enum Caption { TEXT, PLATE }

    private static final double RANGE = MarkRange.BLOCKS;
    private static final double CLUSTER_RADIUS_SQUARED = 4.0;

    private final EnumSetting<Shape> shape = settings().enumValue("shape", Shape.class, Shape.CORNERS);
    private final FloatSetting corner = settings().when(() -> shape.value() == Shape.CORNERS)
        .steppedFloat("corner", 0.3f, 0.1f, 1.0f, 0.1f);
    private final EnumSetting<Caption> caption = settings().enumValue("caption", Caption.class, Caption.TEXT);
    private final FloatSetting textScale = settings().steppedFloat("textscale", 1.0f, 0.5f, 2.0f, 0.1f);
    private final ColorSetting color = settings().color("color", 0xFFFFFF00);
    private final BooleanSetting valuables = settings().bool("valuable", false);
    private final BooleanSetting clustering = settings().bool("cluster", true);
    private final FloatSetting minimum = settings().when(clustering::get)
        .steppedFloat("clustermin", 4, 2, 10, 1);

    private final List<Drop> drops = new ArrayList<>();
    private final List<Group> groups = new ArrayList<>();
    private final BitSet clustered = new BitSet();
    private final List<Integer> neighbors = new ArrayList<>();
    private final LinkedHashMap<String, Integer> counts = new LinkedHashMap<>();
    private final Set<ItemEntity> inView = Collections.newSetFromMap(new IdentityHashMap<>());
    private ClientLevel level;

    public DroppedItemsFeature() {
        super("droppeditems", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(WorldRender.class).addListener(this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(WorldRender.class).removeListener(this);
        level = null;
        drops.clear();
        groups.clear();
        neighbors.clear();
        clustered.clear();
        counts.clear();
        inView.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        var mc = Minecraft.getInstance();
        level = mc.level;
        var self = mc.player;
        drops.clear();
        groups.clear();
        clustered.clear();
        if (!canShow(mc)) {
            return;
        }
        boolean filtered = valuables.get();
        for (ItemEntity item : level.getEntitiesOfClass(ItemEntity.class, self.getBoundingBox().inflate(RANGE))) {
            if (!eligible(self, item) || filtered && !valuable(item.getItem()) || !self.hasLineOfSight(item)) {
                continue;
            }
            var stack = item.getItem();
            var name = stack.is(Items.PLAYER_HEAD) ? stack.getHoverName() : stack.getItem().getName();
            drops.add(new Drop(item, name.getString(), stack.getCount()));
        }
        if (clustering.get() && drops.size() >= minimum.get()) {
            buildGroups((int) minimum.get());
        }
    }

    private void buildGroups(int limit) {
        for (int i = 0; i < drops.size(); i++) {
            if (clustered.get(i)) {
                continue;
            }
            var seed = drops.get(i);
            neighbors.clear();
            neighbors.add(i);
            for (int j = i + 1; j < drops.size(); j++) {
                if (!clustered.get(j) && seed.item().distanceToSqr(drops.get(j).item()) <= CLUSTER_RADIUS_SQUARED) {
                    neighbors.add(j);
                }
            }
            if (neighbors.size() < limit) {
                continue;
            }
            counts.clear();
            List<Drop> group = new ArrayList<>(neighbors.size());
            for (int index : neighbors) {
                clustered.set(index);
                var drop = drops.get(index);
                group.add(drop);
                counts.merge(drop.name(), drop.count(), Integer::sum);
            }
            var labels = counts.entrySet().stream().map(entry -> label(entry.getKey(), entry.getValue())).toList();
            groups.add(new Group(group, labels));
        }
    }

    @Override
    public void render(WorldRender.Context context) {
        var mc = Minecraft.getInstance();
        if (level != mc.level || !canShow(mc) || drops.isEmpty()) {
            return;
        }
        int argb = color.get();
        if (argb >>> 24 == 0) {
            return;
        }
        var self = mc.player;
        var lines = context.buffers().getBuffer(RenderTypes.linesTranslucent());
        boolean corners = shape.value() == Shape.CORNERS;
        boolean filtered = valuables.get();
        inView.clear();
        for (var drop : drops) {
            var item = drop.item();
            if (eligible(self, item) && (!filtered || valuable(item.getItem()))
                && context.frustum().isVisible(item.getBoundingBox()) && self.hasLineOfSight(item)) {
                inView.add(item);
                drawBox(context, lines, item, corners, argb);
            }
        }
        for (int i = 0; i < drops.size(); i++) {
            var drop = drops.get(i);
            if (!clustered.get(i) && inView.contains(drop.item())) {
                drawCaption(context, mc, drop.item(), drop.labels(), argb);
            }
        }
        for (var group : groups) {
            boolean allVisible = true;
            for (var drop : group.drops()) {
                if (!inView.contains(drop.item())) {
                    allVisible = false;
                    break;
                }
            }
            if (allVisible) {
                drawCaption(context, mc, group.drops().getFirst().item(), group.labels(), argb);
            } else {
                for (var drop : group.drops()) {
                    if (inView.contains(drop.item())) {
                        drawCaption(context, mc, drop.item(), drop.labels(), argb);
                    }
                }
            }
        }
    }

    private void drawBox(WorldRender.Context context, VertexConsumer lines, ItemEntity item, boolean corners, int argb) {
        Vec3 position = item.getPosition(context.partialTick());
        Vec3 camera = context.camera();
        double x = position.x - item.getX() - camera.x;
        double y = position.y - item.getY() - camera.y + bob(item, context.partialTick());
        double z = position.z - item.getZ() - camera.z;
        var box = item.getBoundingBox();
        var pose = context.pose().last();
        if (corners) {
            float length = Math.min(item.getBbWidth(), item.getBbHeight()) * corner.get() / 2.0f;
            WorldDraw.cornerLines(lines, pose, box.minX + x, box.minY + y, box.minZ + z,
                box.maxX + x, box.maxY + y, box.maxZ + z, argb, 1.5f, length);
        } else {
            WorldDraw.boxLines(lines, pose, box.minX + x, box.minY + y, box.minZ + z,
                box.maxX + x, box.maxY + y, box.maxZ + z, argb, 1.5f);
        }
    }

    private void drawCaption(WorldRender.Context context, Minecraft mc, ItemEntity item, List<String> labels, int argb) {
        var position = item.getPosition(context.partialTick());
        var camera = context.camera();
        var stack = context.pose();
        stack.pushPose();
        stack.translate(position.x - camera.x, position.y + item.getBbHeight() + bob(item, context.partialTick())
            + 0.25 - camera.y, position.z - camera.z);
        stack.mulPose(mc.gameRenderer.getMainCamera().rotation());
        float scale = textScale.get() * 0.025f * (0.8f + Math.min(1.0f, (float) (position.distanceTo(camera) / 10.0)) * 0.4f);
        stack.scale(scale, -scale, scale);
        var font = mc.font;
        var matrix = stack.last().pose();
        boolean plate = caption.value() == Caption.PLATE;
        int background = plate ? 0xB0101118 : 0;
        float step = font.lineHeight + (plate ? 3 : 1);
        for (int i = 0; i < labels.size(); i++) {
            String text = labels.get(i);
            float x = -font.width(text) * 0.5f;
            float y = (i - labels.size()) * step + 2.0f;
            font.drawInBatch(text, x, y, argb, !plate, matrix, context.buffers(),
                Font.DisplayMode.NORMAL, background, LightTexture.FULL_BRIGHT);
        }
        stack.popPose();
    }

    private static boolean canShow(Minecraft mc) {
        return mc.level != null && mc.player != null && mc.getCameraEntity() == mc.player && !mc.showOnlyReducedInfo();
    }

    private static float bob(ItemEntity item, float partialTick) {
        return Mth.sin((item.tickCount + partialTick) / 10.0f + item.bobOffs) * 0.1f + 0.1f;
    }

    private static boolean eligible(LocalPlayer observer, ItemEntity item) {
        return item.isAlive() && !item.isInvisibleTo(observer) && !item.getItem().isEmpty()
            && observer.distanceToSqr(item) <= RANGE * RANGE;
    }

    static String label(String name, int count) {
        return count > 1 ? name + " ×" + count : name;
    }

    static boolean valuable(ItemStack stack) {
        return Valuables.ITEMS.contains(stack.getItem()) || stack.is(ItemTags.SHULKER_BOXES);
    }

    private static final class Valuables {
        private static final Set<Item> ITEMS = Set.of(
            Items.DIAMOND, Items.EMERALD, Items.GOLD_INGOT, Items.IRON_INGOT, Items.NETHERITE_INGOT,
            Items.DIAMOND_SWORD, Items.DIAMOND_PICKAXE, Items.DIAMOND_AXE, Items.DIAMOND_SHOVEL, Items.DIAMOND_HOE,
            Items.DIAMOND_HELMET, Items.DIAMOND_CHESTPLATE, Items.DIAMOND_LEGGINGS, Items.DIAMOND_BOOTS,
            Items.NETHERITE_SWORD, Items.NETHERITE_PICKAXE, Items.NETHERITE_AXE, Items.NETHERITE_SHOVEL, Items.NETHERITE_HOE,
            Items.NETHERITE_HELMET, Items.NETHERITE_CHESTPLATE, Items.NETHERITE_LEGGINGS, Items.NETHERITE_BOOTS,
            Items.ENCHANTED_GOLDEN_APPLE, Items.GOLDEN_APPLE, Items.TOTEM_OF_UNDYING, Items.ELYTRA);
    }

    private record Drop(ItemEntity item, String name, int count, List<String> labels) {
        Drop(ItemEntity item, String name, int count) {
            this(item, name, count, List.of(label(name, count)));
        }
    }

    private record Group(List<Drop> drops, List<String> labels) {}
}
