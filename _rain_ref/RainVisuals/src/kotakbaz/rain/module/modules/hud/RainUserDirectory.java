package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.social.presence.RainUserPresence;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public final class RainUserDirectory extends ClientModule {
    @NotNull public static final RainUserDirectory INSTANCE;

    public final boolean isRainUser(@NotNull UUID var1) {
        Intrinsics.checkNotNullParameter(var1, "uuid");
        return this.isEnabled() && RainUserPresence.INSTANCE.isRainUser(var1);
    }

    private static final boolean _init_$lambda$0() {
        return false;
    }

    private RainUserDirectory() {
        super(
                "Socials",
                ModuleCategories.getPLAYER(),
                "Отмечает пользователей Rain над персонажами",
                "SocialsModule");
    }

    static {
        INSTANCE = new RainUserDirectory();
        INSTANCE.setVisibleInGui(RainUserDirectory::_init_$lambda$0);
        INSTANCE.setEnabled(true);
    }
}
