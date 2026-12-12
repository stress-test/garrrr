package com.aigartic.painter.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen() {
    var prompt by remember { mutableStateOf("Turn this sketch into a colorful illustration") }
    var brushSize by remember { mutableStateOf(8f) }
    var brushColor by remember { mutableStateOf(Color(0xFF202124)) }
    var redraw by remember { mutableStateOf(0) }
    var message by remember { mutableStateOf("Draw something on the canvas to get started.") }
    val paths = remember { mutableStateListOf<DrawPath>() }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("AI Gartic Painter") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = prompt,
                onValueChange = { prompt = it },
                label = { Text("AI prompt") },
                modifier = Modifier.fillMaxWidth(),
                maxLines = 2
            )

            Card(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize().padding(4.dp)) {
                    DrawingCanvas(
                        modifier = Modifier.fillMaxSize(),
                        brushColor = brushColor,
                        brushSize = brushSize,
                        paths = paths,
                        onPathsChanged = { redraw++ }
                    )
                }
            }

            Text("Brush size: ${brushSize.toInt()}")
            Slider(
                value = brushSize,
                onValueChange = { brushSize = it },
                valueRange = 2f..30f
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(
                    Color(0xFF202124),
                    Color(0xFFE53935),
                    Color(0xFF1E88E5),
                    Color(0xFF43A047),
                    Color(0xFFFFB300)
                ).forEach { color ->
                    Button(
                        onClick = { brushColor = color },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("●", color = color)
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        paths.clear()
                        message = "Canvas cleared."
                        redraw++
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Clear")
                }
                Button(
                    onClick = {
                        message = "AI generation is not connected yet. This ZIP contains the app UI and drawing canvas."
                    },
                    modifier = Modifier.weight(1f),
                    enabled = paths.isNotEmpty()
                ) {
                    Text("AI Magic")
                }
            }
            Text(message, color = Color(0xFF5F6368))
        }
    }
}
