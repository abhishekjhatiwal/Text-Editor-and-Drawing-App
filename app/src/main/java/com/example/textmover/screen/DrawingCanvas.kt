package com.example.textmover.screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.textmover.data.TextElement

@Composable
fun DrawingCanvas(
    textElements: List<TextElement>,
    selectedTextId: String?,
    onTextClick: (String) -> Unit,
    onTextMove: (String, Offset) -> Unit,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current
    val textMeasurer = rememberTextMeasurer()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Draw selection borders
        Canvas(modifier = Modifier.fillMaxSize()) {
            textElements.forEach { element ->
                if (element.id == selectedTextId) {
                    val textStyle = TextStyle(
                        fontSize = element.fontSize.sp,
                        fontWeight = element.fontWeight,
                        fontStyle = element.fontStyle,
                        color = element.color
                    )

                    val textLayoutResult = textMeasurer.measure(
                        text = element.text,
                        style = textStyle
                    )

                    drawRect(
                        color = Color.Blue,
                        topLeft = Offset(
                            element.position.x - 4,
                            element.position.y - 4
                        ),
                        size = androidx.compose.ui.geometry.Size(
                            textLayoutResult.size.width + 8f,
                            textLayoutResult.size.height + 8f
                        ),
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.dp.toPx())
                    )
                }
            }
        }

        // Draw draggable text
        textElements.forEach { element ->
            var dragOffset by remember(element.id) { mutableStateOf(Offset.Zero) }

            Text(
                text = element.text,
                color = element.color,
                fontSize = element.fontSize.sp,
                fontWeight = element.fontWeight,
                fontStyle = element.fontStyle,
                modifier = Modifier
                    .offset(
                        x = with(density) { (element.position.x + dragOffset.x).toDp() },
                        y = with(density) { (element.position.y + dragOffset.y).toDp() }
                    )
                    .pointerInput(element.id) {
                        detectDragGestures(
                            onDragStart = {
                                onTextClick(element.id)
                            },
                            onDragEnd = {
                                onTextMove(
                                    element.id,
                                    Offset(
                                        element.position.x + dragOffset.x,
                                        element.position.y + dragOffset.y
                                    )
                                )
                                dragOffset = Offset.Zero
                            },
                            onDrag = { change, dragAmount ->
                                dragOffset += dragAmount
                                change.consume()
                            }
                        )
                    }
            )
        }
    }
}