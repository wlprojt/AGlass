package com.example.glassmorphism

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun GlowSquareScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF071A3A)),
        contentAlignment = Alignment.Center
    ) {
        CheckerBackground()

        GlassCard()
    }
}

@Composable
fun CheckerBackground() {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val cellSize = 38.dp.toPx()

        for (x in 0..(size.width / cellSize).toInt()) {
            for (y in 0..(size.height / cellSize).toInt()) {
                val color = if ((x + y) % 2 == 0) {
                    Color(0xFF0D2A57)
                } else {
                    Color(0xFF0A234A)
                }

                drawRect(
                    color = color,
                    topLeft = Offset(x * cellSize, y * cellSize),
                    size = Size(cellSize, cellSize)
                )
            }
        }

        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0x2200BFFF),
                    Color.Transparent,
                    Color(0x1800BFFF)
                )
            )
        )
    }
}

@Composable
fun GlassCard() {
    Box(
        modifier = Modifier
            .width(220.dp)
            .height(220.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(Color.White.copy(alpha = 0.12f))
            .border(
                width = 3.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.8f),
                        Color(0xFF0d6aa3),
                        Color.White.copy(alpha = 0.3f)
                    )
                ),
                shape = RoundedCornerShape(28.dp)
            )
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {

        }
    }
}

