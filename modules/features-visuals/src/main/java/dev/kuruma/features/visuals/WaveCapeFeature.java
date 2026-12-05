package dev.kuruma.features.visuals;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.CapeLook;
import dev.kuruma.api.client.Cosmetics;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.features.visuals.cape.CapeRope;
import dev.kuruma.features.visuals.cape.WaveCapeMesh;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.Equippable;

/**
 * Capes that wave like cloth (ADR-0473): every visible cape - the game's own, the signature cape, a picture cape - is
 * drawn as sixteen strips hung on a {@link CapeRope} that swings behind the player as they run, jump and crouch, with
 * a light wind running down it while they stand. Worn from the cosmetics menu with the capes; it changes only how the
 * capes are drawn on this client.
 *
 * <p>While it is off nothing is ticked and the cape layer is not asked (the override slot is empty). While it is on,
 * a chain is ticked per tick for one's own player and, if wanted, for players within {@link #OTHERS_RANGE} blocks; a
 * player whose chain is not made yet keeps the game's cape.
 */
public final class WaveCapeFeature extends Feature implements CapeLook {

    /** How far other players' capes wave: farther ones keep the game's cape. */
    static final double OTHERS_RANGE = 64.0;
    /** Vanilla's lift of the cape over a chestplate (its humanoid armour layer). */
    private static final float ARMOUR_DOWN = -0.053125f;
    private static final float ARMOUR_BACK = 0.06875f;

    private final BooleanSetting others = settings().bool("others", true);
    private final BooleanSetting wind = settings().bool("wind", true);

    private final Int2ObjectMap<Chain> chains = new Int2ObjectOpenHashMap<>();
    private final WaveCapeMesh mesh = new WaveCapeMesh();
    private Overrides overrides;
    private int tick;

    public WaveCapeFeature() {
        super("wavecape", FeatureCategory.VISUALS);
    }

    @Override
    public boolean visibleInMenu() {
        return false;
    }

    @Override
    public boolean bindable() {
        return false;
    }

    @Override
    public void onInstalled(ServiceRegistry services) {
        var catalog = services.require(FeatureCatalog.class);
        services.require(Cosmetics.class).register(new Cosmetics.Category("capes", "cosmetics.category.capes"),
            new Cosmetics.Item(id(), nameKey(), descriptionKey(), settingList(), () -> catalog.isEnabled(id()),
                enabled -> catalog.setEnabled(id(), enabled), (Cosmetics.AvatarAppearance) state -> { }));
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        overrides.set(OverrideSlots.CAPE_LOOK, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.CAPE_LOOK);
        }
        overrides = null;
        chains.clear();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        if (level == null || minecraft.player == null) {
            chains.clear();
            return;
        }
        tick++;
        var self = minecraft.player;
        for (AbstractClientPlayer player : level.players()) {
            if (player != self && (!others.get() || player.distanceToSqr(self) > OTHERS_RANGE * OTHERS_RANGE)) {
                continue;
            }
            Chain chain = chains.get(player.getId());
            if (chain == null) {
                chain = new Chain();
                chains.put(player.getId(), chain);
            }
            chain.seen = tick;
            var cloak = player.avatarState();
            // The cape's trailing point lags behind the body; its lag along the body's facing drives the chain.
            double behindX = cloak.getInterpolatedCloakX(1.0f) - player.getX();
            double behindZ = cloak.getInterpolatedCloakZ(1.0f) - player.getZ();
            float yaw = player.yBodyRot * Mth.DEG_TO_RAD;
            double lag = behindX * Mth.sin(yaw) - behindZ * Mth.cos(yaw);
            chain.rope.tick(lag, player.getY(), player.isCrouching());
        }
        for (Iterator<Chain> it = chains.values().iterator(); it.hasNext(); ) {
            if (it.next().seen != tick) {
                it.remove();
            }
        }
    }

    @Override
    public boolean submit(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state) {
        if (state.isInvisible || !state.showCape || state.skin == null || state.skin.cape() == null) {
            return false;
        }
        ItemStack chest = state.chestEquipment;
        if (chest != null && (chest.is(Items.ELYTRA) || chest.has(DataComponents.GLIDER))) {
            return false;
        }
        Chain chain = chains.get(state.id);
        if (chain == null || !chain.rope.built()) {
            return false;
        }
        float partial = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
        float phase = wind.get()
            ? (System.currentTimeMillis() % WaveCapeMesh.WIND_PERIOD_MILLIS) / (float) WaveCapeMesh.WIND_PERIOD_MILLIS
            : -1.0f;
        boolean crouching = state.isCrouching;
        CapeRope rope = chain.rope;
        pose.pushPose();
        if (chest != null && wearsArmour(chest)) {
            pose.translate(0.0f, ARMOUR_DOWN, ARMOUR_BACK);
        }
        collector.submitCustomGeometry(pose, RenderTypes.entitySolid(state.skin.cape().texturePath()),
            (at, out) -> mesh.draw(at.pose(), out, light, rope, partial, crouching, phase));
        pose.popPose();
        return true;
    }

    /** A chest item drawn as armour on the body, over which the game lifts the cape a little. */
    private static boolean wearsArmour(ItemStack chest) {
        Equippable equippable = chest.get(DataComponents.EQUIPPABLE);
        return equippable != null && equippable.assetId().isPresent();
    }

    /** One player's chain and the tick it was last ticked on. */
    private static final class Chain {
        final CapeRope rope = new CapeRope();
        int seen;
    }
}
