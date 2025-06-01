package dev.gonz.ipachart.composable.phonemefiltering

import androidx.lifecycle.ViewModel
import dev.gonz.ipachart.domain.ArticulationMode
import dev.gonz.ipachart.domain.ArticulationPoint
import dev.gonz.ipachart.domain.Sonority
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class PhonemeFilteringViewModel : ViewModel() {

    private val _model = MutableStateFlow(PhonemeFilteringUIModel())
    val model: StateFlow<PhonemeFilteringUIModel>
        get() = _model

    fun addArticulationPointFilter(newFilter: ArticulationPoint) {
        _model.update {
            it.copy(
                selectedArticulationPointFilters = buildSet {
                    addAll(it.selectedArticulationPointFilters)
                    add(newFilter)
                }
            )
        }
    }

    fun addArticulationModeFilter(newFilter: ArticulationMode) {
        _model.update {
            it.copy(
                selectedArticulationModeFilters = buildSet {
                    addAll(it.selectedArticulationModeFilters)
                    add(newFilter)
                }
            )
        }
    }

    fun addSonorityFilter(newFilter: Sonority) {
        _model.update {
            it.copy(
                selectedSonorityFilters = buildSet {
                    addAll(it.selectedSonorityFilters)
                    add(newFilter)
                }
            )
        }
    }

    fun removeArticulationPointFilter(oldFilter: ArticulationPoint) {
        _model.update {
            it.copy(
                selectedArticulationPointFilters = it.selectedArticulationPointFilters.filter { filter ->
                    filter != oldFilter
                }.toSet()
            )
        }
    }

    fun removeArticulationModeFilter(oldFilter: ArticulationMode) {
        _model.update {
            it.copy(
                selectedArticulationModeFilters = it.selectedArticulationModeFilters.filter { filter ->
                    filter != oldFilter
                }.toSet()
            )
        }
    }

    fun removeSonorityFilter(oldFilter: Sonority) {
        _model.update {
            it.copy(
                selectedSonorityFilters = it.selectedSonorityFilters.filter { filter ->
                    filter != oldFilter
                }.toSet()
            )
        }
    }
}