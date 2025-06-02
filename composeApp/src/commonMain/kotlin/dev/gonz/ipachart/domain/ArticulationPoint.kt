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

    override fun toString(): String =
        when (this) {
            Bilabial -> name
            Labiodental -> name
            Dental -> name
            Alveolar -> name
            PostAlveolar -> "Postalveolar"
            Retroflex -> "Retrofleja"
            Palatal -> name
            Velar -> name
            Uvular -> "Uverlar"
            Pharyngeal -> "Faríngea"
            Glotal -> name
        }

    companion object {
        operator fun get(index: Int) = entries[index]
    }
}