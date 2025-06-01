package dev.gonz.ipachart.composable.phonemefiltering

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateSetOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.gonz.ipachart.domain.ArticulationMode
import dev.gonz.ipachart.domain.ArticulationPoint
import dev.gonz.ipachart.domain.PhonemeFilter
import dev.gonz.ipachart.domain.Sonority

@Composable
fun Filters(
    modifier: Modifier = Modifier,
) {
    var selectedArticulationPointFilters = remember { mutableStateSetOf<ArticulationPoint>() }
    var selectedArticulationModeFilters = remember { mutableStateSetOf<ArticulationMode>() }
    var selectedSonorityFilters = remember { mutableStateSetOf<Sonority>() }


    Column(modifier = modifier.fillMaxWidth()) {
        PhonemeFilter.entries.forEach { filter ->
            when (filter) {
                PhonemeFilter.ArticulationPoint -> FilterRow(
                    label = "Punto de Art.",
                    filters = ArticulationPoint.entries,
                    selectedFilters = selectedArticulationPointFilters,
                    onFilterSelected = { selectedArticulationPointFilters.add(it) },
                    onFilterDeselected = { selectedArticulationPointFilters.remove(it) }
                )
                PhonemeFilter.ArticulationMode -> FilterRow(
                    label = "Modo de Art.",
                    filters = ArticulationMode.entries,
                    selectedFilters = selectedArticulationModeFilters,
                    onFilterSelected = { selectedArticulationModeFilters.add(it) },
                    onFilterDeselected = { selectedArticulationModeFilters.remove(it) }
                )
                PhonemeFilter.Sonority -> FilterRow(
                    label = "Sonoridad",
                    filters = Sonority.entries,
                    selectedFilters = selectedSonorityFilters,
                    onFilterSelected = { selectedSonorityFilters.add(it) },
                    onFilterDeselected = { selectedSonorityFilters.remove(it) }
                )
            }
        }
    }
}

@Composable
fun <T> FilterRow(
    label: String,
    filters: List<T>,
    selectedFilters: Set<T>,
    onFilterSelected: (T) -> Unit,
    onFilterDeselected: (T) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyRow(
        modifier = modifier.fillMaxWidth().safeContentPadding(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        item {
            Text(text = label, modifier)
        }
        items(filters) { filter ->
            val isFilterSelected = filter in selectedFilters
            Button(
                onClick = {
                    if (isFilterSelected) {
                        onFilterDeselected(filter)
                    } else {
                        onFilterSelected(filter)
                    }
                },
                colors = if (isFilterSelected) {
                    ButtonDefaults.buttonColors()
                } else {
                    ButtonDefaults.buttonColors()
                        .copy(containerColor = MaterialTheme.colorScheme.primaryContainer)
                },
            ) {
                Text(filter.toString())
            }
        }
    }
}