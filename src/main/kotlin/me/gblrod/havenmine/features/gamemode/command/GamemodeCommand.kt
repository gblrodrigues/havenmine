package me.gblrod.havenmine.features.gamemode.command

import me.gblrod.havenmine.core.command.keys.CommandMessageKeys
import me.gblrod.havenmine.core.feedback.FeedbackSounds
import me.gblrod.havenmine.core.service.PlayerFeedbackService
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
        if (sender !is Player) {
            playerFeedbackService.send(
                sender = sender,
                messageKey = CommandMessageKeys.PLAYER_ONLY
            )
            return true
        }

        if (args.size != 1) {
            playerFeedbackService.send(
                sender = sender,
                messageKey = GamemodeMessagesKey.GAMEMODE_INVALID,
                sound = FeedbackSounds.ERROR
            )

            return true
        }

        when (args.first()) {
            "0" -> {
                changeGameMode(
                    player = sender,
                    gameModeActual = GameMode.SURVIVAL,
                    messageKey = GamemodeMessagesKey.GAMEMODE_SURVIVAL
                )
            }

            "1" -> {
                changeGameMode(
                    player = sender,
                    gameModeActual = GameMode.CREATIVE,
                    messageKey = GamemodeMessagesKey.GAMEMODE_CREATIVE
                )
            }

            "2" -> {
                changeGameMode(
                    player = sender,
                    gameModeActual = GameMode.ADVENTURE,
                    messageKey = GamemodeMessagesKey.GAMEMODE_ADVENTURE
                )
            }

            "3" -> {
                changeGameMode(
                    player = sender,
                    gameModeActual = GameMode.SPECTATOR,
                    messageKey = GamemodeMessagesKey.GAMEMODE_SPECTATOR
                )
            }

            else -> {
                playerFeedbackService.send(
                    sender = sender,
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
