package kotakbaz.rain.ui.menu;

import kotakbaz.rain.module.modules.hud.RainUserDirectory;
import kotakbaz.rain.setting.impl.BooleanSetting;

public final class ClickGuiScreenInitializerSource extends BooleanSetting {
    protected void onChange(boolean var1) {
        RainUserDirectory.INSTANCE.setEnabled(var1);
    }

    public ClickGuiScreenInitializerSource(boolean var1) {
        super("Игроки с Rain", var1, "socials");
    }
}
