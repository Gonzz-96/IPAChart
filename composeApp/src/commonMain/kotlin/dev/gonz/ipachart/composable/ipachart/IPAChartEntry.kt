package dev.gonz.ipachart.composable.ipachart

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.gonz.ipachart.domain.IPAEntry

@Composable
fun IPAChartEntry(
    entry: IPAEntry,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxSize(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IPAChartPhoneme(
            grapheme = entry.notVoiced,
            onClick = {},
            modifier = Modifier.weight(1F)
                .padding(vertical = 8.dp)
                .padding(start = 8.dp, end = 4.dp),
        )
        IPAChartPhoneme(
            grapheme = entry.voiced,
            onClick = {},
            modifier = Modifier.weight(1F)
                .padding(vertical = 8.dp)
                .padding(start = 4.dp, end = 8.dp),
        )
    }
}

@Composable
fun IPAChartPhoneme(
    grapheme: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .conditional(grapheme == null) {
                background(Color.Gray.copy(alpha = 0.2F))
            }
            .clickable(enabled = grapheme != null, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = grapheme ?: "",
            fontSize = 60.sp,
            textAlign = TextAlign.Center,
        )
    }
}

inline fun Modifier.conditional(
    condition: Boolean,
    block: Modifier.() -> Modifier,
): Modifier =
    if (condition) {
        block()
    } else {
        this
    }