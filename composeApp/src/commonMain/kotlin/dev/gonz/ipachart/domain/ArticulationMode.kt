package dev.gonz.ipachart.domain

enum class ArticulationMode {
    Plosive,
    Nasal,
    Trill, // Spanish note: Vibrante multiple
    Tap, // Spanish note: Vibrante Simple
    Fricative,
    LateralFricative,
    Approximant,
    LateralApproximant;

    override fun toString(): String =
        when (this) {
            Plosive -> "Oclusiva"
            Nasal -> name
            Trill -> "Vibrante"
            Tap -> "Vibrante Simple"
            Fricative -> "Fricativa"
            LateralFricative -> "Lateral Fricativa"
            Approximant -> "Aproximante"
            LateralApproximant -> "Lateral Aproximante"
        }

    companion object {
        operator fun get(index: Int) = ArticulationMode.entries[index]
    }
}