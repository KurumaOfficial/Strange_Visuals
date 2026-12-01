package dev.kuruma.features.hud;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.NameProtectValue;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.hud.Hud;
import dev.kuruma.api.hud.HudElements;
import dev.kuruma.api.hud.PlayerBadgeView;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

/**
 * Player Badge (ADR-0239): the face of the player's own skin, the name and the role, as one element
 * of every HUD layout. The role comes from {@link RoleDirectory}, which the build packs from a file
 * in the repository; a player the file does not list is a user. Nothing is fetched, no account token is
 * read: the player's id and name are the ones the client already shows.
 */
public final class PlayerBadgeFeature extends Feature implements PlayerBadgeView {

    private final BooleanSetting avatar = settings().bool("avatar", true);
    private final BooleanSetting name = settings().bool("name", true);
    private final BooleanSetting role = settings().bool("role", true);
    private final BooleanSetting roleColor = settings().when(role::get).bool("rolecolor", true);
    private final StringBuilder nameText = new StringBuilder(16);
    private final StringBuilder roleText = new StringBuilder(24);
    private final RoleDirectory roles;
    private LocalizationService lang;
    private Overrides overrides;
    private int color;

    public PlayerBadgeFeature() {
        this(RoleDirectory.bundled());
    }

    PlayerBadgeFeature(RoleDirectory roles) {
        super("playerbadge", FeatureCategory.HUD);
        this.roles = roles;
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        lang = services.require(LocalizationService.class);
        overrides = services.get(Overrides.class).orElse(null);
        sample();
        services.require(Hud.class).show(HudElements.PLAYER_BADGE, this);
    }

    @Override
    public void onTick(ServiceRegistry services) {
        sample();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        services.require(Hud.class).hide(HudElements.PLAYER_BADGE);
    }

    /** Reads who the player is and which role that is; client thread. */
    private void sample() {
        Minecraft minecraft = Minecraft.getInstance();
        String player;
        UUID id;
        if (minecraft.player != null) {
            player = minecraft.player.getGameProfile().name();
            id = minecraft.player.getUUID();
        } else {
            player = minecraft.getUser().getName();
            id = minecraft.getUser().getProfileId();
        }
        NameProtectValue protect = overrides == null ? null : overrides.get(OverrideSlots.NAME_PROTECT);
        apply(player, id, protect, lang.get("hud.playerbadge.user"));
    }

    /**
     * Sets the texts and the role colour for a player.
     *
     * @param userText what a player without a listed role is called
     */
    void apply(String player, UUID id, NameProtectValue protect, String userText) {
        replace(nameText, NotificationsFeature.shownName(player, protect));
        RoleDirectory.Role found = roles.roleOf(id, player);
        replace(roleText, found == null ? userText : found.name());
        color = found == null ? 0 : found.color();
    }

    private static void replace(StringBuilder target, String value) {
        boolean same = target.length() == value.length();
        for (int index = 0; same && index < value.length(); index++) {
            same = target.charAt(index) == value.charAt(index);
        }
        if (!same) {
            target.setLength(0);
            target.append(value);
        }
    }

    @Override
    public boolean showAvatar() {
        return avatar.get();
    }

    @Override
    public boolean showName() {
        return name.get();
    }

    @Override
    public boolean showRole() {
        return role.get();
    }

    @Override
    public CharSequence name() {
        return nameText;
    }

    @Override
    public CharSequence role() {
        return roleText;
    }

    @Override
    public int roleColor() {
        return roleColor.get() ? color : 0;
    }

    @Override
    public Identifier skin() {
        Minecraft minecraft = Minecraft.getInstance();
        return minecraft.player == null ? null : minecraft.player.getSkin().body().texturePath();
    }
}
