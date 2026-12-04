package dev.kuruma.features.visuals;

import dev.kuruma.api.client.AvatarSkins;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.EnumSetting;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/skinswap");
    /** Where the picture lies on the class path; the game's resource manager does not see the mod's textures. */
    static final String PICTURE = "/assets/kuruma/textures/skins/rudi.png";
    static final Identifier SKIN = Identifier.fromNamespaceAndPath("kuruma", "skins/rudi");
    /** The most skins kept; the map starts over past it, which only happens with many players of different skins. */
    static final int LIMIT = 64;

    private final EnumSetting<Scope> scope = settings().enumValue("scope", Scope.class, Scope.EVERYONE);
    private final Map<PlayerSkin, PlayerSkin> swapped = new HashMap<>();
    private final ClientAsset.ResourceTexture body = new ClientAsset.ResourceTexture(SKIN);
    private boolean pictureTried;
    private boolean pictureReady;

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
        if (pictureReady) {
            Minecraft.getInstance().getTextureManager().release(body.texturePath());
        }
        pictureTried = false;
        pictureReady = false;
    }

    /**
     * Puts the picture where the texture manager finds it, once, from the class path: without this the game looks for
     * it among resource packs, finds nothing and draws the missing-texture pattern (seen in the game, ADR-0440).
     * Render thread; after the first call it is a flag.
     */
    private boolean pictureReady() {
        if (!pictureTried) {
            pictureTried = true;
            try (InputStream in = SkinSwapFeature.class.getResourceAsStream(PICTURE)) {
                if (in == null) {
                    LOGGER.error("The skin picture {} is missing; players keep their own skins", PICTURE);
                } else {
                    NativeImage image = NativeImage.read(in);
                    Minecraft.getInstance().getTextureManager().register(body.texturePath(),
                        new DynamicTexture(() -> "kuruma skin swap", image));
                    pictureReady = true;
                }
            } catch (IOException e) {
                LOGGER.error("The skin picture {} cannot be read; players keep their own skins", PICTURE, e);
            }
        }
        return pictureReady;
    }

    @Override
    public PlayerSkin forAvatar(int entityId, PlayerSkin original) {
        var player = Minecraft.getInstance().player;
        return applies(scope.value(), player != null && entityId == player.getId()) && pictureReady()
            ? swap(original) : original;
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
