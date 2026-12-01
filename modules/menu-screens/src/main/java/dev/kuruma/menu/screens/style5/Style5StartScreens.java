package dev.kuruma.menu.screens.style5;

import dev.kuruma.api.start.StartScreenContext;
import dev.kuruma.api.start.StartScreenStyle;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Style 5's start screens (ADR-0188, ADR-0225): its main menu over the tower art, its framed pause menu, leave
 * question and lost-connection screen.
 */
public final class Style5StartScreens implements StartScreenStyle {

    @Override
    public String id() {
        return "style5";
    }

    @Override
    public String nameKey() {
        return "style.start.style5.name";
    }

    @Override
    public Screen titleScreen(StartScreenContext context) {
        return new Style5TitleScreen(context);
    }

    @Override
    public Screen pauseScreen(StartScreenContext context) {
        return new Style5PauseScreen(context);
    }

    @Override
    public Screen disconnectScreen(StartScreenContext context, Component title, Component reason, boolean toServerList,
                                   Runnable back, Runnable reconnect) {
        return new Style5DisconnectScreen(context, title, reason, toServerList, back, reconnect);
    }

    @Override
    public Screen connectScreen(StartScreenContext context, Screen vanilla) {
        return new Style5ProgressScreen(context, vanilla, Style5ProgressScreen.Kind.CONNECT);
    }

    @Override
    public Screen loadingScreen(StartScreenContext context, Screen vanilla) {
        return new Style5ProgressScreen(context, vanilla, Style5ProgressScreen.Kind.LOADING);
    }

    @Override
    public Screen serverListScreen(StartScreenContext context, Screen vanilla) {
        return new Style5ServerListScreen(context, vanilla);
    }

    @Override
    public Screen settingsScreen(StartScreenContext context, Screen vanilla) {
        return new Style5SettingsScreen(context, vanilla);
    }

    @Override
    public Screen packsScreen(StartScreenContext context, Screen vanilla) {
        return new Style5PacksScreen(context, vanilla);
    }

    @Override
    public Screen keybindsScreen(StartScreenContext context, Screen vanilla) {
        return new Style5KeybindsScreen(context, vanilla);
    }

    @Override
    public Screen languageScreen(StartScreenContext context, Screen vanilla) {
        return new Style5LanguageScreen(context, vanilla);
    }

    @Override
    public Screen creditsScreen(StartScreenContext context, Screen vanilla) {
        return new Style5CreditsScreen(context, vanilla);
    }

    @Override
    public Screen leaveScreen(StartScreenContext context, Screen back, Runnable leave) {
        return new Style5LeaveScreen(context, back, leave);
    }
}
