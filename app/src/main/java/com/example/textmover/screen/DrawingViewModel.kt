package com.example.textmover.screen

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.ViewModel
import com.example.textmover.data.DrawingState
import com.example.textmover.data.TextElement
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DrawingViewModel : ViewModel() {
    private val _state = MutableStateFlow(DrawingState())
    val state: StateFlow<DrawingState> = _state.asStateFlow()

    private val undoStack = java.util.Stack<DrawingState>()
    private val redoStack = java.util.Stack<DrawingState>()

    private fun pushToUndoStack() {
        undoStack.push(_state.value)
        redoStack.clear()
        updateUndoRedoState()
    }

    private fun updateUndoRedoState() {
        _state.value = _state.value.copy(
            canUndo = undoStack.isNotEmpty(),
            canRedo = redoStack.isNotEmpty()
        )
    }

    fun undo() {
        if (undoStack.isNotEmpty()) {
            redoStack.push(_state.value)
            _state.value = undoStack.pop()
            updateUndoRedoState()
        }
    }

    fun redo() {
        if (redoStack.isNotEmpty()) {
            undoStack.push(_state.value)
            _state.value = redoStack.pop()
            updateUndoRedoState()
        }
    }

    fun showTextDialog() {
        _state.value = _state.value.copy(isTextDialogVisible = true)
    }

    fun hideTextDialog() {
        _state.value = _state.value.copy(isTextDialogVisible = false)
    }

    fun showStyleDialog() {
        _state.value = _state.value.copy(isStyleDialogVisible = true)
    }

    fun hideStyleDialog() {
        _state.value = _state.value.copy(isStyleDialogVisible = false)
    }

    fun addText(text: String, position: Offset = Offset(100f, 100f)) {
        if (text.isNotBlank()) {
            pushToUndoStack()
            val newElement = TextElement(text = text, position = position)
            val updatedElements = _state.value.textElements + newElement
            _state.value = _state.value.copy(
                textElements = updatedElements,
                selectedTextId = newElement.id,
                isTextDialogVisible = false
            )
        }
    }

    fun selectText(textId: String?) {
        _state.value = _state.value.copy(selectedTextId = textId)
    }

    fun moveText(textId: String, newPosition: Offset) {
        pushToUndoStack()
        val updatedElements = _state.value.textElements.map { element ->
            if (element.id == textId) {
                element.copy(position = newPosition)
            } else {
                element
            }
        }
        _state.value = _state.value.copy(textElements = updatedElements)
    }

    fun updateSelectedTextStyle(
        fontSize: Float? = null,
        fontWeight: FontWeight? = null,
        fontStyle: FontStyle? = null,
        color: Color? = null
    ) {
        val selectedId = _state.value.selectedTextId ?: return
        pushToUndoStack()

        val updatedElements = _state.value.textElements.map { element ->
            if (element.id == selectedId) {
                element.copy(
                    fontSize = fontSize ?: element.fontSize,
                    fontWeight = fontWeight ?: element.fontWeight,
                    fontStyle = fontStyle ?: element.fontStyle,
                    color = color ?: element.color
                )
            } else {
                element
            }
        }
        _state.value = _state.value.copy(textElements = updatedElements)
    }

    fun deleteSelectedText() {
        val selectedId = _state.value.selectedTextId ?: return
        pushToUndoStack()

        val updatedElements = _state.value.textElements.filter { it.id != selectedId }
        _state.value = _state.value.copy(
            textElements = updatedElements,
            selectedTextId = null
        )
    }
}