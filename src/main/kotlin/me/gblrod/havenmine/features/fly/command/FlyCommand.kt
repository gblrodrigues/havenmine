package me.gblrod.havenmine.features.fly.command

import me.gblrod.havenmine.core.command.keys.CommandMessageKeys
import me.gblrod.havenmine.core.feedback.FeedbackSounds
import me.gblrod.havenmine.core.service.PlayerFeedbackService
import me.gblrod.havenmine.features.fly.keys.FlyMessageKeys
import me.gblrod.havenmine.features.fly.service.FlyFallProtectionService
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Entity
import org.bukkit.entity.Player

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
        if (sender !is Player) {
            playerFeedbackService.send(
                sender = sender,
                messageKey = CommandMessageKeys.PLAYER_ONLY
            )
            return true
        }

        if (!sender.allowFlight) {
            sender.allowFlight = true
            sender.isFlying = true
            playerFeedbackService.send(
                sender = sender,
                messageKey = FlyMessageKeys.ENABLED,
                sound = FeedbackSounds.SUCCESS
            )
            return true
        }

        val onGround = (sender as Entity).isOnGround

        if (onGround) {
            flyFallProtectionService.removeProtection(player = sender)
        } else {
            flyFallProtectionService.protect(player = sender)
        }

        sender.isFlying = false
        sender.allowFlight = false
        playerFeedbackService.send(
            sender = sender,
            messageKey = FlyMessageKeys.DISABLED,
            sound = FeedbackSounds.SUCCESS
        )
        return true
    }
}