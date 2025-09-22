package com.example.textmover.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Redo
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrawingScreen(
    viewModel: DrawingViewModel
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Drawing App") },
                actions = {
                    // Undo Button
                    IconButton(
                        onClick = viewModel::undo,
                        enabled = state.canUndo
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Undo,
                            contentDescription = "Undo"
                        )
                    }

                    // Redo Button
                    IconButton(
                        onClick = viewModel::redo,
                        enabled = state.canRedo
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Redo,
                            contentDescription = "Redo"
                        )
                    }
                }
            )
        },
        bottomBar = {
            BottomAppBar {
                // Add Text Button
                IconButton(
                    onClick = viewModel::showTextDialog
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Text"
                    )
                }

                // Style Button
                IconButton(
                    onClick = viewModel::showStyleDialog,
                    enabled = state.selectedTextId != null
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit Style"
                    )
                }

                // Delete Button
                IconButton(
                    onClick = viewModel::deleteSelectedText,
                    enabled = state.selectedTextId != null
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete Text"
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            DrawingCanvas(
                textElements = state.textElements,
                selectedTextId = state.selectedTextId,
                onTextClick = viewModel::selectText,
                onTextMove = viewModel::moveText
            )

            // Dialogs
            if (state.isTextDialogVisible) {
                AddTextDialog(
                    onTextAdded = { text ->
                        val randomPosition = Offset(
                            x = (100..500).random().toFloat(),
                            y = (100..400).random().toFloat()
                        )
                        viewModel.addText(text, randomPosition)
                    },
                    onDismiss = viewModel::hideTextDialog
                )
            }

            if (state.isStyleDialogVisible) {
                StyleDialog(
                    selectedText = state.selectedText,
                    onStyleUpdate = { fontSize, fontWeight, fontStyle, color ->
                        viewModel.updateSelectedTextStyle(
                            fontSize = fontSize,
                            fontWeight = fontWeight,
                            fontStyle = fontStyle,
                            color = color
                        )
                    },
                    onDismiss = viewModel::hideStyleDialog
                )
            }
        }
    }
}