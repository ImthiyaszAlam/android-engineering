package com.imthiyas.threedmodelviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.imthiyas.threedmodelviewer.ui.screens.ModelViewerScreen
import com.imthiyas.threedmodelviewer.ui.viewmodel.ModelViewerViewModel
import io.github.sceneview.SceneStage
import io.github.sceneview.SceneView
import io.github.sceneview.rememberModelInstance

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel = ViewModelProvider(this)[
            ModelViewerViewModel::class.java
        ]

        setContent {
            MaterialTheme {
                ModelViewerScreen(viewModel)
            }
        }
    }
}

@Composable
fun ModelViewScreen() {

    Box(modifier = Modifier.fillMaxSize()) {

        SceneView(
            modifier = Modifier.fillMaxSize(),
            stage = SceneStage.Studio
        ) {
            val modelInstance = rememberModelInstance(
                modelLoader = modelLoader,
                fileLocation = "models/Bulb.glb"
            )

            if (modelInstance != null) {
                ModelNode(
                    modelInstance = modelInstance,
                    scaleToUnits = 1.0f
                )
            }
        }

    }
}
