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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import com.imthiyas.threedmodelviewer.data.GlbLabelParser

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
    val context = LocalContext.current

    val density = LocalDensity.current
    val labels = remember(placedModel.model.assetPath) {
        GlbLabelParser.parse(
            context = context,
            assetPath = placedModel.model.assetPath
        )
    }

    LaunchedEffect(labels) {
        android.util.Log.d(
            "MODEL_LABELS",
            "${placedModel.model.name}: ${labels.size} labels found"
        )
    }



    Box(
        modifier = Modifier
            .offset {
                IntOffset(
                    with(density) { placedModel.xDp.dp.roundToPx() },
                    with(density) { placedModel.yDp.dp.roundToPx() }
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

                Box() {


                    SceneView(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(4.dp),
                        engine = engine,
                        modelLoader = modelLoader,
                        stage = SceneStage.Studio
                    )
                    {
                        val instance = rememberModelInstance(
                            modelLoader,
                            placedModel.model.assetPath
                        )

                        instance?.let { model ->

                            ModelNode(
                                modelInstance = model,
                                scaleToUnits = 0.4f,
                                content = {

                                    if (placedModel.areLabelsVisible) {

                                        val connectorMaterial = remember(materialLoader) {
                                            materialLoader.createColorInstance(Color.Yellow)
                                        }

                                        labels.forEach { label ->

                                            val anchorPosition = io.github.sceneview.math.Position(
                                                label.x,
                                                label.y,
                                                label.z
                                            )

                                            // Offset label from its corresponding component
                                            val labelPosition = io.github.sceneview.math.Position(
                                                label.x + 0.25f,
                                                label.y + 0.15f,
                                                label.z
                                            )

                                            // Connector from component to label
                                            TubeNode(
                                                points = listOf(
                                                    anchorPosition,
                                                    labelPosition
                                                ),
                                                radius = 0.003f,
                                                materialInstance = connectorMaterial
                                            )

                                            // Individual component label
                                            TextNode(
                                                text = label.text,
                                                position = labelPosition,
                                                widthMeters = 0.5f,
                                                heightMeters = 0.12f,
                                                fontSize = 36f,
                                                textColor = android.graphics.Color.WHITE,
                                                backgroundColor = android.graphics.Color.BLACK
                                            )
                                        }
                                    }
                                }
                            )
                        }
                    }


                    if (placedModel.areLabelsVisible) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.9f))
                                .padding(8.dp)
                        ) {

                        }
                    }
                }
            }
        }
    }
}
