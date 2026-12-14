package me.gblrod.havenmine.features.cosmetics.command

import me.gblrod.havenmine.core.feedback.FeedbackSounds
import me.gblrod.havenmine.core.service.PlayerFeedbackService
import me.gblrod.havenmine.extensions.asPlayerOrNotify
import me.gblrod.havenmine.features.cosmetics.gui.CosmeticsMenuService
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender

class CosmeticsCommand(
    private val cosmeticsMenuService: CosmeticsMenuService,
    private val playerFeedbackService: PlayerFeedbackService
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
            sound = FeedbackSounds.OPEN_MENU
        )

        cosmeticsMenuService.openMainMenu(player = player)
        return true
    }
}