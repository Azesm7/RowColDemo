package com.example.rowcoldemo.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.rowcoldemo.DemoCard

/**
 * Модификатор weight распределяет свободное место Row между дочерними элементами.
 */
@Composable
fun WeightDemo() {
    DemoCard(
        title = "5. weight в Row",
        description = "Свободная ширина делится в пропорции 1 : 2 : 1; третий блок дополнительно выровнен по правому краю."
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(64.dp)
                        .background(Color(0xFF1E88E5)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("1f", color = Color.White)
                }
                Box(
                    modifier = Modifier
                        .weight(2f)
                        .height(64.dp)
                        .background(Color(0xFF43A047)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("2f", color = Color.White)
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(64.dp)
                        .background(Color(0xFFFB8C00))
                )
            }
        }
    }
}
