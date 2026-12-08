package me.gblrod.havenmine.features.fly.service

import org.bukkit.entity.Player
import java.util.UUID

class FlyFallProtectionService {
    private val protectedPlayers = mutableSetOf<UUID>()

    fun protect(player: Player) {
        protectedPlayers.add(player.uniqueId)
    }

    fun isProtected(player: Player): Boolean {
        return player.uniqueId in protectedPlayers
    }

    fun removeProtection(player: Player) {
        protectedPlayers.remove(element = player.uniqueId)
    }
}