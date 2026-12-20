package com.japicraft.registry;

import com.japicraft.Education;
import com.japicraft.event.PlayerInteract;
import com.japicraft.event.PlayerJoin;
import org.bukkit.plugin.java.JavaPlugin;

public class EventRegistry {
    public static void register(JavaPlugin plugin) {
        Education.pluginManager.registerEvents(new PlayerInteract(), plugin);
        Education.pluginManager.registerEvents(new PlayerJoin(), plugin);
    }
}
