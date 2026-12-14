package me.gblrod.havenmine.features.craft.command

import me.gblrod.havenmine.core.service.PlayerFeedbackService
import me.gblrod.havenmine.extensions.asPlayerOrNotify
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.inventory.MenuType

class CraftCommand(
    private val playerFeedbackService: PlayerFeedbackService
) : CommandExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        val player = sender.asPlayerOrNotify(playerFeedbackService = playerFeedbackService) ?: return true

        player.openInventory(MenuType.CRAFTING.create(player))
        return true
    }
}