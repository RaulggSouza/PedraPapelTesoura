package br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.engine

import br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.model.Choice
import br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.model.GameMode
import br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.model.Outcome
import br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.model.RoundResult

object GameEngine {

    fun playRound(gameMode: GameMode, playerChoice: Choice): RoundResult {
        val automaticPlayersCount = gameMode.totalPlayers - 1
        val automaticChoices = List(automaticPlayersCount) { Choice.randomChoice() }
        val outcome = resolveOutcome(
            playerChoice = playerChoice,
            automaticChoices = automaticChoices,
        )
        val message = buildResultMessage(
            gameMode = gameMode,
            playerChoice = playerChoice,
            automaticChoices = automaticChoices,
            outcome = outcome,
        )

        return RoundResult(
            playerChoice = playerChoice,
            autoChoices = automaticChoices,
            outcome = outcome,
            message = message,
        )
    }

    fun resolveOutcome(
        playerChoice: Choice,
        automaticChoices: List<Choice>,
    ): Outcome {
        val allChoices = buildList {
            add(playerChoice)
            addAll(automaticChoices)
        }
        val uniqueChoices = allChoices.toSet()

        if (uniqueChoices.size == 1 || uniqueChoices.size == 3) {
            return Outcome.DRAW
        }

        val activeChoices = uniqueChoices.toList()
        val firstChoice = activeChoices[0]
        val secondChoice = activeChoices[1]
        val winnerChoice = if (firstChoice.beats(secondChoice)) {
            firstChoice
        } else {
            secondChoice
        }

        val winnersCount = allChoices.count { it == winnerChoice }
        val playerIsWinner = playerChoice == winnerChoice

        return when {
            !playerIsWinner -> Outcome.LOSE
            winnersCount == 1 -> Outcome.WIN
            else -> Outcome.DRAW
        }
    }

    private fun buildResultMessage(
        gameMode: GameMode,
        playerChoice: Choice,
        automaticChoices: List<Choice>,
        outcome: Outcome,
    ): String {
        val opponentsText = when (gameMode) {
            GameMode.TWO_PLAYERS -> {
                "Computador: ${automaticChoices[0].formattedValue()}"
            }
            GameMode.THREE_PLAYERS -> {
                "Computador 1: ${automaticChoices[0].formattedValue()}\n" +
                    "Computador 2: ${automaticChoices[1].formattedValue()}"
            }
        }

        val outcomeText = when (outcome) {
            Outcome.WIN -> "Você venceu a rodada!"
            Outcome.LOSE -> "Você perdeu a rodada!"
            Outcome.DRAW -> "A rodada terminou em empate!"
        }

        return "Sua jogada: ${playerChoice.formattedValue()}\n" +
            "$opponentsText\n\n" +
            outcomeText
    }
}
