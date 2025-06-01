package dev.gonz.ipachart.routing

import kotlinx.serialization.Serializable

sealed interface Route

@Serializable
data object IPAChartRoute : Route

@Serializable
data object PhonemeFilteringRoute : Route