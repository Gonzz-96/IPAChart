package dev.gonz.ipachart.composable.phonemefiltering

import dev.gonz.ipachart.domain.ArticulationMode
import dev.gonz.ipachart.domain.ArticulationPoint
import dev.gonz.ipachart.domain.Sonority

data class PhonemeFilteringUIModel(
    val selectedArticulationPointFilters: Set<ArticulationPoint> = emptySet(),
    val selectedArticulationModeFilters: Set<ArticulationMode> = emptySet(),
    val selectedSonorityFilters: Set<Sonority> = Sonority.entries.toSet(),
)
