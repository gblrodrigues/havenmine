package me.gblrod.havenmine.extensions

import me.gblrod.havenmine.core.command.keys.CommandMessageKeys
import me.gblrod.havenmine.core.service.PlayerFeedbackService
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

fun CommandSender.asPlayerOrNotify(playerFeedbackService: PlayerFeedbackService): Player? {
    if (this !is Player) {
        playerFeedbackService.send(
            sender = this,
            messageKey = CommandMessageKeys.PLAYER_ONLY
        )
        return null
    }

    return this
}