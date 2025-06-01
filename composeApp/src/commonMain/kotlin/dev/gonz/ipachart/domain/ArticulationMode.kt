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

    companion object {
        operator fun get(index: Int) = ArticulationMode.entries[index]
    }
}