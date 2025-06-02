package dev.gonz.ipachart.domain

enum class Sonority {
    Voiceless,
    Voiced;

    override fun toString(): String =
        when (this) {
            Voiceless -> "Sorda"
            Voiced -> "Sonora"
        }
}