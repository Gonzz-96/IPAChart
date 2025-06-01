package dev.gonz.ipachart.domain

import androidx.compose.runtime.Stable
import dev.gonz.ipachart.domain.ArticulationMode.*
import dev.gonz.ipachart.domain.ArticulationPoint.*

@Stable
interface IPAChart {
    val pointIndexedMap: Map<ArticulationPoint, List<IPAEntry>>
    val modeIndexedMap: Map<ArticulationMode, List<IPAEntry>>
}

@Stable
class IPAChartImpl : IPAChart {
    override val pointIndexedMap = HashMap<ArticulationPoint, MutableList<IPAEntry>>(
        initialCapacity = ArticulationPoint.entries.size,
    )
    override val modeIndexedMap = HashMap<ArticulationMode, MutableList<IPAEntry>>(
        initialCapacity = ArticulationMode.entries.size,
    )
    
    init {
        buildChart()
    }
    
    private fun buildChart() {
        ArticulationMode.entries.forEach { mode ->
            ArticulationPoint.entries.forEach { point ->
                val ipaEntry = when (mode) {
                    Plosive -> solvePlosive(onPoint = point)
                    Nasal -> solveNasal(onPoint = point)
                    Trill -> solveTrill(onPoint = point)
                    Tap -> solveTap(onPoint = point)
                    Fricative -> solveFricative(onPoint = point)
                    LateralFricative -> solveLateralFricative(onPoint = point)
                    Approximant -> solveApproximant(onPoint = point)
                    LateralApproximant -> solveLateralApproximant(onPoint = point)
                }
                pointIndexedMap.getOrPut(key = point) { mutableListOf() }.add(ipaEntry)
                modeIndexedMap.getOrPut(key = mode) { mutableListOf() }.add(ipaEntry)
            }
        }
    }
}

    

fun solvePlosive(onPoint: ArticulationPoint) = when (onPoint) {
    Bilabial -> IPAEntry("p", "b")
    Labiodental,
    Dental
        -> IPAEntry("", "")
    Alveolar -> IPAEntry("t", "d")
    PostAlveolar -> IPAEntry("", "")
    Retroflex -> IPAEntry("ʈ", "ɖ")
    Palatal -> IPAEntry("c", "ɟ")
    Velar -> IPAEntry("k", "g")
    Uvular -> IPAEntry("q", "ɢ")
    Pharyngeal -> IPAEntry("", null)
    Glotal -> IPAEntry("ʔ", null)
}

fun solveNasal(onPoint: ArticulationPoint) = when (onPoint) {
    Bilabial -> IPAEntry("", "m")
    Labiodental -> IPAEntry("", "ɱ")
    Dental -> IPAEntry("", "")
    Alveolar -> IPAEntry("", "n")
    PostAlveolar -> IPAEntry("", "")
    Retroflex -> IPAEntry("", "ɳ")
    Palatal -> IPAEntry("", "ɲ")
    Velar -> IPAEntry("", "ŋ")
    Uvular -> IPAEntry("", "ɴ")
    Pharyngeal,
    Glotal
        -> IPAEntry(null, null)
}

fun solveTrill(onPoint: ArticulationPoint) = when (onPoint) {
    Bilabial -> IPAEntry("", "ʙ")
    Labiodental -> IPAEntry("", "")
    Dental -> IPAEntry("", "")
    Alveolar -> IPAEntry("", "r")
    PostAlveolar -> IPAEntry("", "")
    Retroflex -> IPAEntry("", "")
    Palatal -> IPAEntry("", "")
    Velar -> IPAEntry(null, null)
    Uvular -> IPAEntry("", "ʀ")
    Pharyngeal -> IPAEntry("", "")
    Glotal -> IPAEntry(null, null)
}

fun solveTap(onPoint: ArticulationPoint) = when (onPoint) {
    Bilabial -> IPAEntry("", "")
    Labiodental -> IPAEntry("", "ⱱ")
    Dental -> IPAEntry("", "")
    Alveolar -> IPAEntry("", "ɾ")
    PostAlveolar -> IPAEntry("", "")
    Retroflex -> IPAEntry("", "ɽ")
    Palatal -> IPAEntry("", "")
    Velar -> IPAEntry(null, null)
    Uvular,
    Pharyngeal
        -> IPAEntry("", "")
    Glotal -> IPAEntry(null, null)
}

fun solveFricative(onPoint: ArticulationPoint) = when (onPoint) {
    Bilabial -> IPAEntry("ɸ", "β")
    Labiodental -> IPAEntry("f", "v")
    Dental -> IPAEntry("θ", "ð")
    Alveolar -> IPAEntry("s", "z")
    PostAlveolar -> IPAEntry("ʃ", "ʒ")
    Retroflex -> IPAEntry("ʂ", "ʐ")
    Palatal -> IPAEntry("ç", "ʝ")
    Velar -> IPAEntry("x", "ɣ")
    Uvular -> IPAEntry("χ", "ʁ")
    Pharyngeal -> IPAEntry("ħ", "ʕ")
    Glotal -> IPAEntry("h", "ɦ")
}

fun solveLateralFricative(onPoint: ArticulationPoint) = when (onPoint) {
    Bilabial,
    Labiodental
        -> IPAEntry(null, null)
    Dental -> IPAEntry("", "")
    Alveolar -> IPAEntry("ɬ", "ɮ")
    PostAlveolar,
    Retroflex,
    Palatal,
    Velar,
    Uvular
        -> IPAEntry("", "")
    Pharyngeal,
    Glotal -> IPAEntry(null, null)
}

fun solveApproximant(onPoint: ArticulationPoint) = when (onPoint) {
    Bilabial -> IPAEntry("", "")
    Labiodental -> IPAEntry("", "ʋ")
    Dental -> IPAEntry("", "")
    Alveolar -> IPAEntry("", "ɹ")
    PostAlveolar -> IPAEntry("", "")
    Retroflex -> IPAEntry("", "ɻ")
    Palatal -> IPAEntry("", "j")
    Velar -> IPAEntry("", "ɰ")
    Uvular,
    Pharyngeal
        -> IPAEntry("", "")
    Glotal -> IPAEntry(null, null)
}

fun solveLateralApproximant(onPoint: ArticulationPoint) = when (onPoint) {
    Bilabial,
    Labiodental
        -> IPAEntry(null, null)
    Dental -> IPAEntry("", "")
    Alveolar -> IPAEntry("", "l")
    PostAlveolar -> IPAEntry("", "")
    Retroflex -> IPAEntry("", "ɭ")
    Palatal -> IPAEntry("", "j")
    Velar -> IPAEntry("", "ɰ")
    Uvular,
    Pharyngeal
        -> IPAEntry("", "")
    Glotal -> IPAEntry(null, null)
}
