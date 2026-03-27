package br.edu.ifsp.scl.sc3045153.pedrapapeltesoura

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.engine.GameEngine
import br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.model.Choice
import br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.model.GameMode
import br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.model.Outcome
import br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.model.RoundResult
import br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.ui.theme.PedraPapelTesouraTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PedraPapelTesouraTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    PedraPapelTesouraScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PedraPapelTesouraScreen() {
    var gameModeName by rememberSaveable { mutableStateOf(GameMode.TWO_PLAYERS.name) }
    var selectedChoiceName by rememberSaveable { mutableStateOf<String?>(null) }
    var roundResult by remember { mutableStateOf<RoundResult?>(null) }

    val currentGameMode = GameMode.valueOf(gameModeName)
    val selectedChoice = selectedChoiceName?.let(Choice::valueOf)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = "Pedra, Papel e Tesoura",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
            )

            Text(
                text = "Escolha o número de jogadores, sua jogada e toque em jogar.",
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                ),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = "Quantidade de jogadores",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                    )

                    SingleChoiceSegmentedButtonRow(
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        val gameModes = GameMode.entries
                        gameModes.forEachIndexed { index, item ->
                            SegmentedButton(
                                shape = SegmentedButtonDefaults.itemShape(
                                    index = index,
                                    count = gameModes.size,
                                ),
                                selected = currentGameMode == item,
                                onClick = {
                                    gameModeName = item.name
                                    roundResult = null
                                },
                                label = {
                                    Text(text = "${item.totalPlayers} jogadores")
                                },
                            )
                        }
                    }

                    Text(
                        text = currentGameMode.description(),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(
                        text = "Sua jogada",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                    )

                    Choice.entries.forEach { choice ->
                        ChoiceOption(
                            choice = choice,
                            isSelected = selectedChoice == choice,
                            onClick = {
                                selectedChoiceName = choice.name
                            },
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Button(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        if (selectedChoice != null) {
                            roundResult = GameEngine.playRound(
                                gameMode = currentGameMode,
                                playerChoice = selectedChoice,
                            )
                        }
                    },
                    enabled = selectedChoice != null,
                ) {
                    Text(text = "Jogar rodada")
                }

                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = {
                        selectedChoiceName = null
                        roundResult = null
                    },
                ) {
                    Text(text = "Limpar")
                }
            }

            ResultCard(
                roundResult = roundResult,
                currentGameMode = currentGameMode,
            )
        }
    }
}

@Composable
private fun ChoiceOption(
    choice: Choice,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    OutlinedButton(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        border = if (isSelected) {
            BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
        } else {
            BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
        },
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            RadioButton(
                selected = isSelected,
                onClick = null,
            )

            Spacer(modifier = Modifier.width(8.dp))

            Image(
                painter = painterResource(id = choice.image),
                contentDescription = choice.label,
                modifier = Modifier
                    .width(48.dp)
                    .height(48.dp),
                contentScale = ContentScale.Fit,
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = choice.label,
                style = MaterialTheme.typography.titleMedium,
            )
        }
    }
}

@Composable
private fun ResultCard(
    roundResult: RoundResult?,
    currentGameMode: GameMode,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "Resultado",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
            )

            if (roundResult == null) {
                Text(
                    text = "Nenhuma rodada foi jogada ainda.",
                    style = MaterialTheme.typography.bodyLarge,
                )
                return@Column
            }

            OutcomeHeader(outcome = roundResult.outcome)

            PlayerChoiceLine(
                label = "Você",
                choice = roundResult.playerChoice,
            )

            roundResult.autoChoices.forEachIndexed { index, choice ->
                val playerLabel = if (currentGameMode == GameMode.TWO_PLAYERS) {
                    "Computador"
                } else {
                    "Computador ${index + 1}"
                }
                PlayerChoiceLine(
                    label = playerLabel,
                    choice = choice,
                )
            }
        }
    }
}

@Composable
private fun OutcomeHeader(outcome: Outcome) {
    val message = when (outcome) {
        Outcome.WIN -> "Vitória"
        Outcome.LOSE -> "Derrota"
        Outcome.DRAW -> "Empate"
    }

    Text(
        text = message,
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center,
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
    )
}

@Composable
private fun PlayerChoiceLine(
    label: String,
    choice: Choice,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold,
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                painter = painterResource(id = choice.image),
                contentDescription = choice.label,
                modifier = Modifier
                    .width(32.dp)
                    .height(32.dp),
                contentScale = ContentScale.Fit,
            )
        }
    }
}

private fun GameMode.description(): String {
    return when (this) {
        GameMode.TWO_PLAYERS -> "Modo com 1 jogador humano e 1 jogador automático."
        GameMode.THREE_PLAYERS -> "Modo com 1 jogador humano e 2 jogadores automáticos."
    }
}

@Preview(showBackground = true)
@Composable
private fun PedraPapelTesouraScreenPreview() {
    PedraPapelTesouraTheme {
        PedraPapelTesouraScreen()
    }
}
