package com.imthiyas.threedmodelviewer.data

data class ModelInfo(
    val id: String,
    val name: String,
    val assetPath: String
)


object ModelRepository {

    val models = listOf(
        ModelInfo("bulb", "Bulb", "models/Bulb.glb"),
        ModelInfo("fiagena", "Fiagena", "models/Fiagena.glb"),
        ModelInfo("lungs", "Lungs", "models/Lungs.glb"),
        ModelInfo("microscope", "Microscope", "models/Microscope.glb"),
        ModelInfo("solar", "Solar System", "models/solarsystem.glb")
    )
}