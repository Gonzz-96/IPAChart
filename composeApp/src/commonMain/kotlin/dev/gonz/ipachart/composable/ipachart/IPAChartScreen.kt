package dev.gonz.ipachart.composable.ipachart

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import dev.gonz.ipachart.domain.ArticulationPoint
import dev.gonz.ipachart.domain.IPAChart

@Composable
fun IPAChartScreen(
    ipaChart: IPAChart,
    modifier: Modifier = Modifier
) {
    val verticalPagerState = rememberPagerState { ipaChart.modeIndexedMap.size }
    var horizontalCurrentPage by remember { mutableIntStateOf(0) }
    val horizontalPagerState =
        rememberPagerState(initialPage = horizontalCurrentPage) { 3 }

    val articulationPointEntries =
        ipaChart.pointIndexedMap[ArticulationPoint[0]]!!

    VerticalPager(
        state = verticalPagerState,
        modifier = modifier.fillMaxSize(),
    ) { verticalPage ->
        if (verticalPage < articulationPointEntries.size) {
            val entry = articulationPointEntries[verticalPage]
            IPAChartEntry(entry = entry, modifier = Modifier.fillMaxWidth())
        }
    }
}

@Composable
private fun HorizontalPagerTest(
    verticalPage: Int,
    horizontalPagerState: PagerState,
    onHorizontallyScrolled: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {

    LaunchedEffect(horizontalPagerState) {
        snapshotFlow { horizontalPagerState.currentPage }
            .collect(onHorizontallyScrolled)
    }

    HorizontalPager(
        state = horizontalPagerState,
        modifier = modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
    ) { horizontalPage ->
        Box(modifier = Modifier.fillMaxSize()) {
            Text(
                text = "x = $horizontalPage, y = $verticalPage, ɲ",
                fontSize = 60.sp,
                modifier = Modifier.fillMaxSize().align(Alignment.Center),
            )
        }
    }
}