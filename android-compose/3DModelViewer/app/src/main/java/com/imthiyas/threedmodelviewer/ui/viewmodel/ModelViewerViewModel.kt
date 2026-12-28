package com.imthiyas.threedmodelviewer.ui.viewmodel


import androidx.lifecycle.ViewModel
import com.imthiyas.threedmodelviewer.data.ModelRepository
import com.imthiyas.threedmodelviewer.data.ModelUiState
import com.imthiyas.threedmodelviewer.data.PlacedModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

class ModelViewerViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ModelUiState())
    val uiState: StateFlow<ModelUiState> = _uiState.asStateFlow()

    val availableModels = ModelRepository.models

    fun showModelPicker() {
        _uiState.update {
            it.copy(showModelPicker = true)
        }
    }

    fun hideModelPicker() {
        _uiState.update {
            it.copy(showModelPicker = false)
        }
    }


    fun addModel(modelId: String) {
        val model = availableModels.find {
            it.id == modelId
        } ?: return

        _uiState.update { state ->

            val index = state.placedModels.size

            val placedModel = PlacedModel(
                instanceId = UUID.randomUUID().toString(),
                model = model,
                xDp = 16f + (index % 3) * 24f,
                yDp = 90f + (index % 3) * 24f
            )

            state.copy(
                placedModels = state.placedModels + placedModel,
                showModelPicker = false
            )
        }
    }




    fun adddModel(modelId: String) {
        val model = availableModels.find {
            it.id == modelId
        } ?: return

        _uiState.update { state ->
            state.copy(
                placedModels = state.placedModels + PlacedModel(
                    instanceId = UUID.randomUUID().toString(),
                    model = model
                ),
                showModelPicker = false
            )
        }
    }

    fun removeModel(instanceId: String) {
        _uiState.update { state ->
            state.copy(
                placedModels = state.placedModels.filterNot {
                    it.instanceId == instanceId
                }
            )
        }
    }


    fun moveModel(
        instanceId: String,
        dx: Float,
        dy: Float
    ) {
        _uiState.update { state ->
            state.copy(
                placedModels = state.placedModels.map { model ->
                    if (model.instanceId == instanceId) {
                        model.copy(
                            xDp = model.xDp + dx,
                            yDp = model.yDp + dy
                        )
                    } else {
                        model
                    }
                }
            )
        }
    }

    fun resizeModel(
        instanceId: String,
        widthDp: Float,
        heightDp: Float
    ) {
        _uiState.update { state ->
            state.copy(
                placedModels = state.placedModels.map { model ->
                    if (model.instanceId == instanceId) {
                        model.copy(
                            widthDp = widthDp.coerceIn(120f, 400f),
                            heightDp = heightDp.coerceIn(140f, 450f)
                        )
                    } else {
                        model
                    }
                }
            )
        }
    }

    fun toggleInteraction(instanceId: String) {
        _uiState.update { state ->
            state.copy(
                placedModels = state.placedModels.map { model ->
                    if (model.instanceId == instanceId) {
                        model.copy(
                            isInteractionMode = !model.isInteractionMode
                        )
                    } else {
                        model
                    }
                }
            )
        }
    }

    fun toggleLabels(instanceId: String) {
        _uiState.update { state ->
            state.copy(
                placedModels = state.placedModels.map { model ->
                    if (model.instanceId == instanceId) {
                        model.copy(
                            areLabelsVisible = !model.areLabelsVisible
                        )
                    } else {
                        model
                    }
                }
            )
        }
    }

}