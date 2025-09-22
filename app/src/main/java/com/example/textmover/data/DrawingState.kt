package com.example.textmover.data

data class DrawingState(
    val textElements: List<TextElement> = emptyList(),
    val selectedTextId: String? = null,
    val isTextDialogVisible: Boolean = false,
    val isStyleDialogVisible: Boolean = false,
    val canUndo: Boolean = false,
    val canRedo: Boolean = false
) {
    val selectedText: TextElement?
        get() = textElements.find { it.id == selectedTextId }
}