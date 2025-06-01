package dev.gonz.ipachart.domain

enum class ArticulationPoint {
    Bilabial,
    Labiodental,
    Dental,
    Alveolar,
    PostAlveolar,
    Retroflex,
    Palatal,
    Velar,
    Uvular,
    Pharyngeal,
    Glotal;

    companion object {
        operator fun get(index: Int) = entries[index]
    }
}