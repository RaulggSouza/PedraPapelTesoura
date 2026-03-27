package br.edu.ifsp.scl.sc3045153.pedrapapeltesoura.model

data class RoundResult(
    val playerChoice: Choice,
    val autoChoices: List<Choice>,
    val outcome: Outcome,
    val message: String,
)
