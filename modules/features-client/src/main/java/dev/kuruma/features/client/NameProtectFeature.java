package dev.kuruma.features.client;

import dev.kuruma.api.client.Friends;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.NameProtectValue;
import dev.kuruma.api.client.Overrides;
import dev.kuruma.api.feature.Feature;
import dev.kuruma.api.feature.FeatureCategory;
import dev.kuruma.api.localization.LocalizationService;
import dev.kuruma.api.service.ServiceRegistry;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.StringSetting;
import java.util.List;
import net.minecraft.client.Minecraft;

/** Local aliases and visual masking of authentication commands in the chat field. */
public final class NameProtectFeature extends Feature {

    /** The alias shown in place of a friend's name. */
    static final String FRIEND_ALIAS_KEY = "feature.nameprotect.friendalias";

    private final GroupSetting protection = settings().group("protection");
    private final BooleanSetting hideOwn = settings().in(protection).bool("hideown", true);
    private final StringSetting name = settings().in(protection).when(hideOwn::get).string("name", "Protect", 16);
    private final BooleanSetting hideFriends = settings().in(protection).bool("hidefriends", true);
    private final BooleanSetting maskAuth = settings().in(protection).bool("maskauth", true);
    private Friends friends;
    private Overrides overrides;
    private LocalizationService lang;
    private NameProtectValue applied;

    public NameProtectFeature() {
        super("nameprotect", FeatureCategory.OTHER);
    }

    @Override
    public void onEnable(ServiceRegistry services) {
        overrides = services.require(Overrides.class);
        friends = services.require(Friends.class);
        lang = services.require(LocalizationService.class);
        applied = null;
        update();
    }

    @Override
    public void onTick(ServiceRegistry services) {
        update();
    }

    @Override
    public void onDisable(ServiceRegistry services) {
        if (overrides != null) {
            overrides.clear(OverrideSlots.NAME_PROTECT);
        }
        overrides = null;
        friends = null;
        lang = null;
        applied = null;
    }

    private void update() {
        String own = hideOwn.get() ? Minecraft.getInstance().getUser().getName() : "";
        List<String> protectedFriends = hideFriends.get() ? friends.names() : List.of();
        String replacement = name.value();
        String friendAlias = lang.get(FRIEND_ALIAS_KEY);
        if (applied == null || !applied.ownName().equals(own) || !applied.replacement().equals(replacement)
            || !applied.friends().equals(protectedFriends) || !applied.friendAlias().equals(friendAlias)
            || applied.maskAuth() != maskAuth.get()) {
            applied = new NameProtectValue(own, replacement, protectedFriends, friendAlias, maskAuth.get());
            overrides.set(OverrideSlots.NAME_PROTECT, applied);
        }
    }
}
