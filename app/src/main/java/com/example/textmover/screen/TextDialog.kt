package com.example.textmover.screen


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.textmover.data.TextElement

@Composable
fun AddTextDialog(
    onTextAdded: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var textValue by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Text") },
        text = {
            OutlinedTextField(
                value = textValue,
                onValueChange = { textValue = it },
                label = { Text("Enter text") },
                modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onTextAdded(textValue)
                }
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun StyleDialog(
    selectedText: TextElement?,
    onStyleUpdate: (fontSize: Float?, fontWeight: FontWeight?, fontStyle: FontStyle?, color: Color?) -> Unit,
    onDismiss: () -> Unit
) {
    if (selectedText == null) {
        onDismiss()
        return
    }

    var fontSize by remember { mutableStateOf(selectedText.fontSize) }
    var selectedWeight by remember { mutableStateOf(selectedText.fontWeight) }
    var selectedStyle by remember { mutableStateOf(selectedText.fontStyle) }
    var selectedColor by remember { mutableStateOf(selectedText.color) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("Text Style Settings")

                // Font Size Slider
                Column {
                    Text("Font Size: ${fontSize.toInt()}sp")
                    Slider(
                        value = fontSize,
                        onValueChange = { fontSize = it },
                        valueRange = 10f..48f,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                // Font Weight Selection
                Column {
                    Text("Font Weight:")
                    Column(modifier = Modifier.selectableGroup()) {
                        listOf(
                            FontWeight.Normal to "Normal",
                            FontWeight.Bold to "Bold"
                        ).forEach { (weight, name) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .selectable(
                                        selected = selectedWeight == weight,
                                        onClick = { selectedWeight = weight },
                                        role = Role.RadioButton
                                    ),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = selectedWeight == weight,
                                    onClick = null
                                )
                                Text(name, modifier = Modifier.padding(start = 8.dp))
                            }
                        }
                    }
                }

                // Font Style Selection
                Column {
                    Text("Font Style:")
                    Column(modifier = Modifier.selectableGroup()) {
                        listOf(
                            FontStyle.Normal to "Normal",
                            FontStyle.Italic to "Italic"
                        ).forEach { (style, name) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .selectable(
                                        selected = selectedStyle == style,
                                        onClick = { selectedStyle = style },
                                        role = Role.RadioButton
                                    ),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = selectedStyle == style,
                                    onClick = null
                                )
                                Text(name, modifier = Modifier.padding(start = 8.dp))
                            }
                        }
                    }
                }

                // Color Selection
                Column {
                    Text("Color:")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            Color.Black to "Black",
                            Color.Red to "Red",
                            Color.Blue to "Blue",
                            Color.Green to "Green"
                        ).forEach { (color, name) ->
                            Button(
                                onClick = { selectedColor = color },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(name)
                            }
                        }
                    }
                }

                // Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            onStyleUpdate(fontSize, selectedWeight, selectedStyle, selectedColor)
                            onDismiss()
                        }
                    ) {
                        Text("Apply")
                    }
                }
            }
        }
    }
}