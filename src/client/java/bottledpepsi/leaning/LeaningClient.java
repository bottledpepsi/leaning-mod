package bottledpepsi.leaning;

import bottledpepsi.leaning.keybind.LeaningKeybind;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class LeaningClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Leaning.LOGGER.info("[Leaning] LeaningClient initializing...");

        @SuppressWarnings("unused")
        var ignored = LeaningKeybind.CATEGORY;

        Leaning.LOGGER.info("[Leaning] Keybinds registered: leanLeft={}, leanRight={}",
                LeaningKeybind.leanLeftKey.getName(),
                LeaningKeybind.leanRightKey.getName());

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null && client.screen == null) {
                LeaningState.tick();
            } else {
                LeaningState.reset();
            }
        });

        Leaning.LOGGER.info("[Leaning] LeaningClient initialized successfully.");
    }
}
