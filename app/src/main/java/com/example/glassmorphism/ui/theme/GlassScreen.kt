package com.example.glassmorphism.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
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
fun GlowScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF071A3A)),
        contentAlignment = Alignment.Center
    ) {
        CheckerBackground()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 56.dp)
                .padding(horizontal = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column() {
                    CircleCard()
                    Spacer(modifier = Modifier.height(26.dp))
                    SquareCard(width = 150, height = 100, cornerRadius = 28)
                }
                SquareCard(width = 150, height = 270, cornerRadius = 28)
            }
            Spacer(modifier = Modifier.height(26.dp))
            Column() {
                SquareCard(width = 350, height = 50, cornerRadius = 0)
                Spacer(modifier = Modifier.height(26.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    SquareCard(width = 200, height = 50, cornerRadius = 0)
                    SquareCard(width = 100, height = 50, cornerRadius = 0)
                }
            }
            Spacer(modifier = Modifier.height(26.dp))
            Column() {
                SquareCard(width = 350, height = 50, cornerRadius = 28)
                Spacer(modifier = Modifier.height(26.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    SquareCard(width = 200, height = 50, cornerRadius = 28)
                    SquareCard(width = 100, height = 50, cornerRadius = 28)
                }
            }
        }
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
fun CircleCard() {
    Box(
        modifier = Modifier
            .width(150.dp)
            .height(150.dp)
            .clip(CircleShape)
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
                shape = CircleShape
            )
            .padding(20.dp)
    ) {

    }
}


@Composable
fun SquareCard(width: Int, height: Int, cornerRadius: Int) {
    Box(
        modifier = Modifier
            .width(width.dp)
            .height(height.dp)
            .clip(RoundedCornerShape(cornerRadius.dp))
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
                shape = RoundedCornerShape(cornerRadius.dp)
            )
            .padding(20.dp)
    ) {

    }
}
