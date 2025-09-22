package com.example.textmover.data

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.android.identity.util.UUID

data class TextElement(
    val id: String = UUID.randomUUID().toString(),
    val text: String = "Sample Text",
    val position: Offset = Offset.Zero,
    val fontSize: Float = 16f,
    val fontWeight: FontWeight = FontWeight.Normal,
    val fontStyle: FontStyle = FontStyle.Normal,
    val color: Color = Color.Black,
    val isSelected: Boolean = false
)