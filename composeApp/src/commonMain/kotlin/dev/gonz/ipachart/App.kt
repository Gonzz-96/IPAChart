package dev.gonz.ipachart

import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.gonz.ipachart.composable.ipamainchat.IPAMainChartScreen
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        IPAMainChartScreen(
            modifier = Modifier.safeContentPadding(),
        )
    }
}