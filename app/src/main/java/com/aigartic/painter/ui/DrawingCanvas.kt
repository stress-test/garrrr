package com.aigartic.painter.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput

data class DrawPath(
    val path: Path,
    val color: Color,
    val strokeWidth: Float
)

@Composable
fun DrawingCanvas(
    modifier: Modifier = Modifier,
    brushColor: Color,
    brushSize: Float,
    paths: MutableList<DrawPath>,
    onPathsChanged: () -> Unit
) {
    varCurrentCanvas(
        modifier = modifier,
        brushColor = brushColor,
        brushSize = brushSize,
        paths = paths,
        onPathsChanged = onPathsChanged
    )
}

@Composable
private fun varCurrentCanvas(
    modifier: Modifier,
    brushColor: Color,
    brushSize: Float,
    paths: MutableList<DrawPath>,
    onPathsChanged: () -> Unit
) {
    Canvas(
        modifier = modifier
            .background(Color.White)
            .pointerInput(brushColor, brushSize) {
                detectDragGestures(
                    onDragStart = { start ->
                        val path = Path().apply { moveTo(start.x, start.y) }
                        paths.add(DrawPath(path, brushColor, brushSize))
                        onPathsChanged()
                    },
                    onDrag = { change, _ ->
                        change.consume()
                        paths.lastOrNull()?.path?.lineTo(
                            change.position.x,
                            change.position.y
                        )
                        onPathsChanged()
                    },
                    onDragEnd = onPathsChanged,
                    onDragCancel = onPathsChanged
                )
            }
    ) {
        paths.forEach { item ->
            drawPath(
                path = item.path,
                color = item.color,
                style = Stroke(
                    width = item.strokeWidth,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )
        }
    }
}
