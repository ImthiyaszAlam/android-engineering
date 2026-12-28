
package com.imthiyas.threedmodelviewer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.imthiyas.threedmodelviewer.ui.components.ModelContainer
import com.imthiyas.threedmodelviewer.ui.viewmodel.ModelViewerViewModel
import io.github.sceneview.rememberEngine
import io.github.sceneview.rememberModelLoader

@Composable
fun ModelViewerScreen(
    viewModel: ModelViewerViewModel
) {
    val uiState by viewModel.uiState.collectAsState()

    // Shared Filament resources
    val engine = rememberEngine()
    val modelLoader = rememberModelLoader(engine)

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Render each model inside its own container
        uiState.placedModels.forEach { placedModel ->
            key(placedModel.instanceId) {
                ModelContainer(
                    placedModel = placedModel,
                    engine = engine,
                    modelLoader = modelLoader,
                    onMove = { dx, dy ->
                        viewModel.moveModel(placedModel.instanceId, dx, dy)
                    },
                    onToggleInteraction = {
                        viewModel.toggleInteraction(placedModel.instanceId)
                    },
                    onToggleLabels = {
                        viewModel.toggleLabels(placedModel.instanceId)
                    },
                    onClose = {
                        viewModel.removeModel(placedModel.instanceId)
                    }
                )
            }
        }

        // Add model button
        Button(
            onClick = viewModel::showModelPicker,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(16.dp)
        ) {
            Text("Add Model")
        }

        // Model count
        Text(
            text = "Models: ${uiState.placedModels.size}",
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 16.dp, top = 76.dp),
            style = MaterialTheme.typography.bodyMedium
        )

        // Model picker
        if (uiState.showModelPicker) {
            AlertDialog(
                onDismissRequest = viewModel::hideModelPicker,
                title = {
                    Text("Select a 3D Model")
                },
                text = {
                    Column {
                        viewModel.availableModels.forEach { model ->
                            TextButton(
                                onClick = {
                                    viewModel.addModel(model.id)
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = model.name,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = viewModel::hideModelPicker
                    ) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}
