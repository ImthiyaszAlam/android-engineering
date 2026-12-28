package com.imthiyas.threedmodelviewer.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import io.github.sceneview.SceneStage
import io.github.sceneview.SceneView
import io.github.sceneview.rememberModelInstance
import io.github.sceneview.loaders.ModelLoader
import com.google.android.filament.Engine
import com.imthiyas.threedmodelviewer.data.PlacedModel
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
@Composable
fun ModelContainer(
    placedModel: PlacedModel,
    engine: Engine,
    modelLoader: ModelLoader,
    onToggleInteraction: () -> Unit,
    onToggleLabels: () -> Unit,
    onClose: () -> Unit,
    onMove: (Float, Float) -> Unit,
) {
    val density = LocalDensity.current

    Box(
        modifier = Modifier
            .offset {
                IntOffset(
                    placedModel.xDp.dp.roundToPx(),
                    placedModel.yDp.dp.roundToPx()
                )
            }
            .width(placedModel.widthDp.dp)
            .height(placedModel.heightDp.dp)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(12.dp)
            )
            .background(
                MaterialTheme.colorScheme.surface,
                RoundedCornerShape(12.dp)
            )
    ) {
        Column {
            // Container toolbar


            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .pointerInput(placedModel.instanceId, placedModel.isInteractionMode) {
                        detectDragGestures { change, dragAmount ->
                            change.consume()

                            if (!placedModel.isInteractionMode) {
                                val dx = dragAmount.x / density.density
                                val dy = dragAmount.y / density.density
                                onMove(
                                    dragAmount.x / density.density,
                                    dragAmount.y / density.density
                                )
                            }
                        }
                    },
                horizontalArrangement = Arrangement.SpaceEvenly
            )


            {
                TextButton(onClick = onToggleInteraction) {
                    Text(if (placedModel.isInteractionMode) "Move" else "Rotate")
                }

                TextButton(onClick = onToggleLabels) {
                    Text(if (placedModel.areLabelsVisible) "Hide labels" else "Labels")
                }

                TextButton(onClick = onClose) {
                    Text("Close")
                }
            }

            // Independent 3D viewport
            key(placedModel.instanceId) {
                SceneView(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(4.dp),
                    engine = engine,
                    modelLoader = modelLoader,
                    stage = SceneStage.Studio
                ) {
                    val instance = rememberModelInstance(
                        modelLoader,
                        placedModel.model.assetPath
                    )

                    instance?.let {
                        ModelNode(
                            modelInstance = it,
                            scaleToUnits = 0.4f
                        )
                    }
                }
            }
        }
    }
}
