package kotakbaz.rain.client;

import net.fabricmc.api.ClientModInitializer;

public final class RainEntrypoint implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        RainClient.INSTANCE.onInitializeClient();
    }
}
