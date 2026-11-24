package net.sideways_sky.geyserrecipefix.hooks;

import net.sideways_sky.geyserrecipefix.Geyser_Recipe_Fix;
import org.bukkit.Bukkit;
import org.geysermc.geyser.api.GeyserApi;

import java.util.UUID;

public class GeyserHook implements Hook {
    public GeyserApi api;
    public GeyserEvents events;

    public GeyserHook() throws ClassNotFoundException {
        if (!setup()) {
            throw new ClassNotFoundException();
        }
    }

    private boolean setup() {
        if(!Bukkit.getPluginManager().isPluginEnabled("Geyser-Spigot")){
            return false;
        }
        try {
            api = GeyserApi.api();
            events = new GeyserEvents(this);
        } catch (LinkageError | IllegalStateException e) {
            // Geyser is installed but failed to start, or its API changed. Fall back to Floodgate.
            Geyser_Recipe_Fix.logger.warning("Geyser-Spigot is installed but its API could not be used (" + e + "). Falling back to Floodgate if present.");
            return false;
        }
        return true;
    }


    @Override
    public boolean isBedrockPlayer(UUID player) {
        return api.isBedrockPlayer(player);
    }
}
