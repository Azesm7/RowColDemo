package com.example.rowcoldemo.demos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.weight
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.rowcoldemo.DemoCard

/**
 * Простой Row: элементы располагаются слева направо.
 */
@Composable
fun SimpleRowDemo() {
    DemoCard(
        title = "2. Простой Row",
        description = "Три блока одинаковой ширины (weight(1f)) расположены в одну строку."
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(
                "A" to Color(0xFF8E24AA),
                "B" to Color(0xFF00897B),
                "C" to Color(0xFFD81B60)
            ).forEach { (label, color) ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .background(color),
                    contentAlignment = Alignment.Center
                ) {
                    Text(label, color = Color.White)
                }
            }
        }
    }
}
