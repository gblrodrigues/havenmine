package me.gblrod.havenmine.features.social.command

import me.gblrod.havenmine.core.service.PlayerFeedbackService
import me.gblrod.havenmine.extensions.asPlayerOrNotify
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender

class SocialProfileCommand(
    private val playerFeedbackService: PlayerFeedbackService,
    private val messageKey: String
) : CommandExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        val player = sender.asPlayerOrNotify(playerFeedbackService = playerFeedbackService) ?: return true

        playerFeedbackService.send(
            sender = player,
            messageKey = messageKey,
            sound = null
        )

        return true
    }
}