package com.example.rowcoldemo.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.rowcoldemo.DemoCard

/**
 * Разные значения horizontalArrangement у Row: Start, Center, End,
 * SpaceBetween, SpaceEvenly и SpaceAround.
 */
@Composable
fun ArrangementDemo() {
    DemoCard(
        title = "3. horizontalArrangement у Row",
        description = "Одна и та же строка из трёх квадратов по-разному распределяется по ширине."
    ) {
        val arrangements: List<Pair<String, Arrangement.Horizontal>> = listOf(
            "Start" to Arrangement.Start,
            "Center" to Arrangement.Center,
            "End" to Arrangement.End,
            "SpaceBetween" to Arrangement.SpaceBetween,
            "SpaceEvenly" to Arrangement.SpaceEvenly,
            "SpaceAround" to Arrangement.SpaceAround
        )

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            arrangements.forEach { (name, arrangement) ->
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(name, style = MaterialTheme.typography.labelMedium)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFECEFF1))
                            .padding(4.dp),
                        horizontalArrangement = arrangement,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        repeat(3) { index ->
                            Box(
                                modifier = Modifier
                                    .size(28.dp)
                                    .background(
                                        listOf(
                                            Color(0xFF1E88E5),
                                            Color(0xFF43A047),
                                            Color(0xFFFB8C00)
                                        )[index]
                                    )
                            )
                        }
                    }
                }
            }
        }
    }
}
