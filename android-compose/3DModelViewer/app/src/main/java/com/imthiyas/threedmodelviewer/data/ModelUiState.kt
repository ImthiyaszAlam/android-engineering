package com.imthiyas.threedmodelviewer.data


data class PlacedModel(
    val instanceId: String,
    val model: ModelInfo,

    // Container position
    val xDp: Float = 16f,
    val yDp: Float = 100f,

    // Container dimensions
    val widthDp: Float = 180f,
    val heightDp: Float = 210f,

    // Interaction settings
    val isInteractionMode: Boolean = false,
    val areLabelsVisible: Boolean = false
)

data class ModelUiState(
    val placedModels: List<PlacedModel> = emptyList(),
    val showModelPicker: Boolean = false
)
