package me.gblrod.havenmine.features.gamemode.command

import me.gblrod.havenmine.core.feedback.FeedbackSounds
import me.gblrod.havenmine.core.service.PlayerFeedbackService
import me.gblrod.havenmine.extensions.asPlayerOrNotify
import me.gblrod.havenmine.features.gamemode.keys.GamemodeMessagesKey
import org.bukkit.GameMode
import org.bukkit.command.Command
import org.bukkit.command.CommandExecutor
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

class GamemodeCommand(
    private val playerFeedbackService: PlayerFeedbackService
) : CommandExecutor {
    override fun onCommand(
        sender: CommandSender,
        command: Command,
        label: String,
        args: Array<out String>
    ): Boolean {
        val player = sender.asPlayerOrNotify(playerFeedbackService = playerFeedbackService) ?: return true

        if (args.size != 1) {
            playerFeedbackService.send(
                sender = player,
                messageKey = GamemodeMessagesKey.GAMEMODE_INVALID,
                sound = FeedbackSounds.ERROR
            )

            return true
        }

        when (args.first()) {
            "0" -> {
                changeGameMode(
                    player = player,
                    gameModeActual = GameMode.SURVIVAL,
                    messageKey = GamemodeMessagesKey.GAMEMODE_SURVIVAL
                )
            }

            "1" -> {
                changeGameMode(
                    player = player,
                    gameModeActual = GameMode.CREATIVE,
                    messageKey = GamemodeMessagesKey.GAMEMODE_CREATIVE
                )
            }

            "2" -> {
                changeGameMode(
                    player = player,
                    gameModeActual = GameMode.ADVENTURE,
                    messageKey = GamemodeMessagesKey.GAMEMODE_ADVENTURE
                )
            }

            "3" -> {
                changeGameMode(
                    player = player,
                    gameModeActual = GameMode.SPECTATOR,
                    messageKey = GamemodeMessagesKey.GAMEMODE_SPECTATOR
                )
            }

            else -> {
                playerFeedbackService.send(
                    sender = player,
                    messageKey = GamemodeMessagesKey.GAMEMODE_INVALID,
                    sound = FeedbackSounds.ERROR
                )
            }
        }

        return true
    }

    private fun changeGameMode(
        player: Player,
        gameModeActual: GameMode,
        messageKey: String
    ) {
        if (player.gameMode != gameModeActual) {
            player.gameMode = gameModeActual

            playerFeedbackService.send(
                sender = player,
                messageKey = messageKey,
                sound = FeedbackSounds.SUCCESS
            )

            return
        }

        playerFeedbackService.send(
            sender = player,
            messageKey = GamemodeMessagesKey.GAMEMODE_ALREADY,
            sound = FeedbackSounds.ERROR
        )
    }
}