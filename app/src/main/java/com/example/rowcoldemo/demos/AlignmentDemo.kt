package com.example.rowcoldemo.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
 * Выравнивание внутри Column (horizontalAlignment) и Row (verticalAlignment / align).
 */
@Composable
fun AlignmentDemo() {
    DemoCard(
        title = "4. Выравнивание в Column и Row",
        description = "Сверху — horizontalAlignment (Start, CenterHorizontally, End) для Column. Снизу — align Top, CenterVertically, Bottom внутри Row."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(130.dp)
                        .background(Color(0xFFECEFF1))
                        .padding(4.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text("Start", style = MaterialTheme.typography.labelSmall)
                    Box(
                        Modifier
                            .size(width = 30.dp, height = 22.dp)
                            .background(Color(0xFF1E88E5))
                    )
                    Box(
                        Modifier
                            .size(width = 50.dp, height = 22.dp)
                            .background(Color(0xFF1E88E5))
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(130.dp)
                        .background(Color(0xFFECEFF1))
                        .padding(4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Center", style = MaterialTheme.typography.labelSmall)
                    Box(
                        Modifier
                            .size(width = 30.dp, height = 22.dp)
                            .background(Color(0xFF43A047))
                    )
                    Box(
                        Modifier
                            .size(width = 50.dp, height = 22.dp)
                            .background(Color(0xFF43A047))
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(130.dp)
                        .background(Color(0xFFECEFF1))
                        .padding(4.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Text("End", style = MaterialTheme.typography.labelSmall)
                    Box(
                        Modifier
                            .size(width = 30.dp, height = 22.dp)
                            .background(Color(0xFFFB8C00))
                    )
                    Box(
                        Modifier
                            .size(width = 50.dp, height = 22.dp)
                            .background(Color(0xFFFB8C00))
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .background(Color(0xFFECEFF1))
                    .padding(6.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Box(
                    modifier = Modifier
                        .align(Alignment.Top)
                        .size(48.dp)
                        .background(Color(0xFFD81B60))
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterVertically)
                        .size(48.dp)
                        .background(Color(0xFF8E24AA))
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.Bottom)
                        .size(48.dp)
                        .background(Color(0xFF00897B))
                )
            }
        }
    }
}
