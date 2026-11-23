package dev.kuruma.render.menu;

import dev.kuruma.api.client.Sounds.InterfaceEvent;
import dev.kuruma.api.setting.ItemThemesSetting;

/** Actions and localised labels supplied by the screen that owns the widgets. */
public interface MenuWidgetHost {

    String lang(String key);

    String widgetText(String key);

    float ease(float from, float to, float factor);

    void interfaceSound(InterfaceEvent event);

    void openItemThemes(ItemThemesSetting setting);
}
