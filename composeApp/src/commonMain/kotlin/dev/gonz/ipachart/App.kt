package dev.gonz.ipachart

import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import dev.gonz.ipachart.composable.ipachart.IPAChartScreen
import dev.gonz.ipachart.domain.IPAChart
import dev.gonz.ipachart.domain.IPAChartImpl
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    val ipaChart: IPAChart = remember { IPAChartImpl() }

    MaterialTheme {
        IPAChartScreen(
            ipaChart = ipaChart,
            modifier = Modifier.safeContentPadding(),
        )
    }
}