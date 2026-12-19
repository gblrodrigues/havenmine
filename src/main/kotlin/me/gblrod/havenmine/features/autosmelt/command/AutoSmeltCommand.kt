package me.gblrod.havenmine.features.autosmelt.command

import me.gblrod.havenmine.core.feedback.FeedbackSounds
import me.gblrod.havenmine.core.service.PlayerFeedbackService
import me.gblrod.havenmine.extensions.asPlayerOrNotify
import me.gblrod.havenmine.features.autosmelt.display.AutoSmeltMaterialNames
import me.gblrod.havenmine.features.autosmelt.keys.AutoSmeltMessageKeys
import me.gblrod.havenmine.features.autosmelt.model.AutoSmeltResult
import me.gblrod.havenmine.features.autosmelt.service.AutoSmeltService
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender

class AutoSmeltCommand(
    private val playerFeedbackService: PlayerFeedbackService,
    private val autoSmeltService: AutoSmeltService
) : CommandExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        val player = sender.asPlayerOrNotify(playerFeedbackService = playerFeedbackService) ?: return true

        when (val result = autoSmeltService.process(player)) {
            is AutoSmeltResult.Success -> {
                val items = result.convertedItems.entries.joinToString(separator = "\n") { [material, amount] ->
                    val materialName = AutoSmeltMaterialNames.ptBr[material] ?: material.name
                    "<aqua>▶</aqua> <yellow>$materialName: <green>+$amount</green></yellow>"
                }

                playerFeedbackService.send(
                    sender = player,
                    messageKey = AutoSmeltMessageKeys.SUCCESS,
                    sound = FeedbackSounds.SUCCESS,
                    placeholders = mapOf("items" to items, "total" to result.totalItems.toString())
                )
            }

            AutoSmeltResult.NothingToConvert -> {
                playerFeedbackService.send(
                    sender = player,
                    messageKey = AutoSmeltMessageKeys.NOTHING_TO_CONVERT,
                    sound = FeedbackSounds.ERROR
                )
            }

            AutoSmeltResult.InsufficientSpace -> {
                playerFeedbackService.send(
                    sender = player,
                    messageKey = AutoSmeltMessageKeys.INSUFFICIENT_SPACE,
                    sound = FeedbackSounds.ERROR
                )
            }
        }

        return true
    }
}