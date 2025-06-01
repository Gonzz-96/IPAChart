package dev.gonz.ipachart.composable.ipamainchat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun IPAMainChartScreen(modifier: Modifier = Modifier) {
    val verticalPagerState = rememberPagerState { 3 }
    var horizontalCurrentPage by remember { mutableIntStateOf(0) }
    val horizontalPagerState =
        rememberPagerState(initialPage = horizontalCurrentPage) { 3 }
    VerticalPager(
        state = verticalPagerState,
        modifier = modifier.fillMaxSize(),
    ) { page ->
        HorizontalPagerTest(
            horizontalPagerState = horizontalPagerState,
            onHorizontallyScrolled = { newHorizontalPage ->
                horizontalCurrentPage = newHorizontalPage
            }
        )
    }
}

@Composable
private fun HorizontalPagerTest(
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
        Box(
            modifier = Modifier.fillMaxSize(0.5F)
                .background(
                    color = when (horizontalPage) {
                        0 -> Color.Red
                        1 -> Color.Green
                        2 -> Color.Blue
                        else -> Color.Black
                    }
                ),
        )
    }
}