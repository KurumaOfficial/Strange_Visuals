package me.mioclient.portable;
public final class PrelaunchEntrypoint implements net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint {
    @Override public void onPreLaunch() { NativeBridge.initializeServices(); }
}
