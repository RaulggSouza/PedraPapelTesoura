package br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.model

import br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.R

enum class Choice(
    val image: Int,
    val label: String,
) {
    ROCK(R.drawable.ic_rock, "Pedra"),
    PAPER(R.drawable.ic_paper, "Papel"),
    SCISSORS(R.drawable.ic_scissors, "Tesoura");

    fun beats(other: Choice): Boolean {
        return when (this) {
            ROCK -> other == SCISSORS
            PAPER -> other == ROCK
            SCISSORS -> other == PAPER
        }
    }

    fun formattedValue(): String {
        return "$image $label"
    }

    companion object {
        fun randomChoice(): Choice {
            return entries.random()
        }
    }
}
