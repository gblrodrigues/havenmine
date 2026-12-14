package me.gblrod.havenmine.features.fly.command

import me.gblrod.havenmine.core.feedback.FeedbackSounds
import me.gblrod.havenmine.core.service.PlayerFeedbackService
import me.gblrod.havenmine.extensions.asPlayerOrNotify
import me.gblrod.havenmine.features.fly.keys.FlyMessageKeys
import me.gblrod.havenmine.features.fly.service.FlyFallProtectionService
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Entity

class FlyCommand(
    private val playerFeedbackService: PlayerFeedbackService,
    private val flyFallProtectionService: FlyFallProtectionService
) : CommandExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        val player = sender.asPlayerOrNotify(playerFeedbackService = playerFeedbackService) ?: return true

        if (!player.allowFlight) {
            player.allowFlight = true
            player.isFlying = true
            playerFeedbackService.send(
                sender = player,
                messageKey = FlyMessageKeys.ENABLED,
                sound = FeedbackSounds.SUCCESS
            )
            return true
        }

        val onGround = (sender as Entity).isOnGround

        if (onGround) {
            flyFallProtectionService.removeProtection(player = player)
        } else {
            flyFallProtectionService.protect(player = player)
        }

        player.isFlying = false
        player.allowFlight = false
        playerFeedbackService.send(
            sender = sender,
            messageKey = FlyMessageKeys.DISABLED,
            sound = FeedbackSounds.SUCCESS
        )
        return true
    }
}