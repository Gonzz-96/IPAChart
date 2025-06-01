package dev.gonz.ipachart.composable.phonemefiltering

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PhonemeFilteringScreen(
    viewModel: PhonemeFilteringViewModel = viewModel { PhonemeFilteringViewModel() },
    modifier: Modifier = Modifier,
) {
    val model by viewModel.model.collectAsState()
    Filters(
        model = model,
        onArticulationPointFilterSelected = viewModel::addArticulationPointFilter,
        onArticulationModeFilterSelected = viewModel::addArticulationModeFilter,
        onSonorityFilterSelected = viewModel::addSonorityFilter,
        onArticulationPointFilterDeselected = viewModel::removeArticulationPointFilter,
        onArticulationModeFilterDeselected = viewModel::removeArticulationModeFilter,
        onSonorityFilterDeselected = viewModel::removeSonorityFilter,
        modifier = modifier,
    )
}