package com.japicraft.event;

import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.Vector;

public class PlayerInteract implements Listener {
     @EventHandler
     public void onInteract(PlayerInteractEvent event) {
         ItemStack item = event.getItem();
         if (item == null) {
             return;
         }
         if (item.getType() != Material.STICK) {
             return;
         }
         Player player = event.getPlayer();
         Vector direction = player.getEyeLocation().getDirection().normalize();
         Location lookingAt = player.getEyeLocation().clone().add(direction.clone().multiply(2));
         for (int i = 0; i < 10; i++) {
             Location particleLocation = lookingAt.clone().add(direction.clone().multiply(i * 0.5));
             player.getWorld().spawnParticle(
                     Particle.DUST,
                     particleLocation,
                     1,
                     0,
                     0,
                     0,
                     0,
                     new Particle.DustOptions(Color.RED, 1.5f)
             );
         }
     }
}
