package com.example.rowcoldemo.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.rowcoldemo.DemoCard

/**
 * Простой Column: элементы располагаются сверху вниз.
 */
@Composable
fun SimpleColumnDemo() {
    DemoCard(
        title = "1. Простой Column",
        description = "Три блока идут вертикально друг под другом с одинаковым отступом 8 dp."
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(
                "Первый элемент" to Color(0xFF1E88E5),
                "Второй элемент" to Color(0xFF43A047),
                "Третий элемент" to Color(0xFFFB8C00)
            ).forEach { (label, color) ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .background(color)
                        .padding(horizontal = 12.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(label, color = Color.White)
                }
            }
        }
    }
}
