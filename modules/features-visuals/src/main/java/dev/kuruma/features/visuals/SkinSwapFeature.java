package dev.kuruma.features.visuals;

import dev.kuruma.api.client.AvatarSkins;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;

/**
 * Players are drawn in a bundled skin instead of their own: only the picture of the body changes, on this client and only
 * while it is drawn. The cape, the elytra and the skin's security flag stay as they were; the model is the wide one, which
 * the picture is made for. Nothing is sent, and the tab list, the target card and the first-person arm keep the real skin.
 *
 * <p>Swapped skins are made once for each skin the game hands in and kept in a small map, so a frame makes no objects.
 */
public final class SkinSwapFeature extends Feature implements AvatarSkins {

    /** Who is drawn in the bundled skin. */
    public enum Scope { SELF, OTHERS, EVERYONE }

    static final Identifier SKIN = Identifier.fromNamespaceAndPath("kuruma", "skins/rudi");
    /** The most skins kept; the map starts over past it, which only happens with many players of different skins. */
    static final int LIMIT = 64;

    private final EnumSetting<Scope> scope = settings().enumValue("scope", Scope.class, Scope.EVERYONE);
    private final Map<PlayerSkin, PlayerSkin> swapped = new HashMap<>();
    private final ClientAsset.ResourceTexture body = new ClientAsset.ResourceTexture(SKIN);

    public SkinSwapFeature() {
        super("skinswap", FeatureCategory.VISUALS);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        services.require(Overrides.class).set(OverrideSlots.AVATAR_SKINS, this);
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Overrides.class).clear(OverrideSlots.AVATAR_SKINS);
        swapped.clear();
    }

    @Override
    public PlayerSkin forAvatar(int entityId, PlayerSkin original) {
        var player = Minecraft.getInstance().player;
        return applies(scope.value(), player != null && entityId == player.getId()) ? swap(original) : original;
    }

    /** Whether an avatar is drawn in the bundled skin: {@code self} tells the local player from the others. */
    static boolean applies(Scope scope, boolean self) {
        return switch (scope) {
            case SELF -> self;
            case OTHERS -> !self;
            case EVERYONE -> true;
        };
    }

    PlayerSkin swap(PlayerSkin original) {
        PlayerSkin made = swapped.get(original);
        if (made == null) {
            if (swapped.size() >= LIMIT) {
                swapped.clear();
            }
            made = new PlayerSkin(body, original.cape(), original.elytra(), PlayerModelType.WIDE, original.secure());
            swapped.put(original, made);
        }
        return made;
    }
}
