package me.gblrod.havenmine.features.fly.listener

import io.papermc.paper.event.entity.EntityLandEvent
import me.gblrod.havenmine.features.fly.service.FlyFallProtectionService
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener

class FlyListener(
    private val flyFallProtectionService: FlyFallProtectionService
) : Listener {
    @EventHandler
    fun onEntityLand(event: EntityLandEvent) {
        val player = event.entity as? Player ?: return

        if (!flyFallProtectionService.isProtected(player = player)) return
        event.fallDistance = 0.0
        flyFallProtectionService.removeProtection(player = player)
    }
}