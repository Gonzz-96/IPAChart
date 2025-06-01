package dev.gonz.ipachart.composable.ipachart

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.gonz.ipachart.domain.ArticulationMode
import dev.gonz.ipachart.domain.IPAChart
import dev.gonz.ipachart.domain.IPAEntry

@Composable
fun IPAChartScreen(
    ipaChart: IPAChart,
    modifier: Modifier = Modifier
) {
    val verticalPagerState = rememberPagerState(
        pageCount = { ipaChart.modeIndexedMap.size },
    )

    var horizontalCurrentPage by remember { mutableIntStateOf(0) }
    val horizontalPagerState = rememberPagerState(
        initialPage = horizontalCurrentPage,
        pageCount = {
            ipaChart.pointIndexedMap.size
        },
    )

    Row(modifier = modifier.fillMaxSize()) {
        VerticalPager(
            state = verticalPagerState,
            modifier = Modifier.fillMaxSize(),
        ) { verticalPage ->
            PhonemesCarousel(
                entries = ipaChart.modeIndexedMap[ArticulationMode[verticalPage]]!!,
                horizontalPagerState = horizontalPagerState,
                onHorizontallyScrolled = { horizontalCurrentPage = it },
            )
        }
    }
}

@Composable
private fun PhonemesCarousel(
    entries: List<IPAEntry>,
    horizontalPagerState: PagerState,
    onHorizontallyScrolled: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    LaunchedEffect(horizontalPagerState) {
        snapshotFlow { horizontalPagerState.settledPage }
            .collect(onHorizontallyScrolled)
    }

    HorizontalPager(
        state = horizontalPagerState,
        modifier = modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
    ) { horizontalPage ->
        IPAChartEntry(
            entry = entries[horizontalPage],
        )
    }
}