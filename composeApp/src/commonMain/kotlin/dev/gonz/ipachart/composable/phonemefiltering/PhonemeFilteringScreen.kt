package dev.gonz.ipachart.composable.phonemefiltering

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.gonz.ipachart.composable.ipachart.IPAChartEntry
import dev.gonz.ipachart.composable.ipachart.IPAChartPhoneme
import dev.gonz.ipachart.domain.IPAChart
import dev.gonz.ipachart.domain.Sonority

@Composable
fun PhonemeFilteringScreen(
    ipaChart: IPAChart,
    viewModel: PhonemeFilteringViewModel = viewModel { PhonemeFilteringViewModel(ipaChart) },
    modifier: Modifier = Modifier,
) {
    val model by viewModel.model.collectAsState()
    val phonemes by viewModel.phonemes.collectAsState(initial = emptyList())
    Column(modifier = modifier.padding(bottom = 80.dp)) {
        Filters(
            model = model,
            onArticulationPointFilterSelected = viewModel::addArticulationPointFilter,
            onArticulationModeFilterSelected = viewModel::addArticulationModeFilter,
            onArticulationPointFilterDeselected = viewModel::removeArticulationPointFilter,
            onArticulationModeFilterDeselected = viewModel::removeArticulationModeFilter,
            onSonorityFilterSelected = viewModel::addSonorityFilter,
            onSonorityFilterDeselected = viewModel::removeSonorityFilter,
            modifier = modifier,
        )
        LazyColumn {
            items(phonemes) { entry ->
                when {
                    model.selectedSonorityFilters.size == 2 &&
                        (entry.voiceless != null || entry.voiced != null) &&
                            (entry.voiceless?.isNotEmpty() == true || entry.voiced?.isNotEmpty() == true) -> {
                                IPAChartEntry(entry = entry, modifier = Modifier.animateItem())
                    }

                    Sonority.Voiced in model.selectedSonorityFilters &&
                        entry.voiced?.isNotEmpty() == true ->
                            IPAChartEntry(entry = entry.copy(voiceless = ""), modifier = Modifier.animateItem())

                    Sonority.Voiceless in model.selectedSonorityFilters &&
                         entry.voiceless?.isNotEmpty() == true ->
                             IPAChartEntry(entry = entry.copy(voiced = ""), modifier = Modifier.animateItem())
                }
            }

//            if (Sonority.Voiced in model.selectedSonorityFilters) {
//                items(phonemes) {
//                    if (it.voiced != null && it.voiced.isNotEmpty()) {
//                        IPAChartPhoneme(
//                            modifier = Modifier.fillMaxWidth()
//                                .heightIn(30.dp)
//                                .animateItem(),
//                            grapheme = it.voiced,
//                            onClick = {},
//                        )
//                    }
//                }
//            }
//            if (Sonority.Voiceless in model.selectedSonorityFilters) {
//                items(phonemes) {
//                    if (it.voiceless != null && it.voiceless.isNotEmpty()) {
//                        IPAChartPhoneme(
//                            modifier = Modifier.fillMaxWidth()
//                                .heightIn(30.dp)
//                                .animateItem(),
//                            grapheme = it.voiceless,
//                            onClick = {},
//                        )
//                    }
//                }
//            }
        }
    }
}