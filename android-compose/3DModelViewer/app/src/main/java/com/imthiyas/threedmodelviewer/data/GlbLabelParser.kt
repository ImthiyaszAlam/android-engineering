package com.imthiyas.threedmodelviewer.data


import android.content.Context
import org.json.JSONObject
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.math.*

data class GltfLabel(
    val text: String,
    val x: Float,
    val y: Float,
    val z: Float
)

object GlbLabelParser {

    fun parse(context: Context, assetPath: String): List<GltfLabel> {

        val bytes = context.assets.open(assetPath).use {
            it.readBytes()
        }

        val buffer = ByteBuffer.wrap(bytes)
            .order(ByteOrder.LITTLE_ENDIAN)

        require(buffer.int == 0x46546C67) {
            "Invalid GLB file"
        }

        val version = buffer.int
        require(version == 2) {
            "Only GLB version 2 is supported"
        }

        buffer.int // Total file length

        var json: JSONObject? = null

        while (buffer.remaining() >= 8) {

            val chunkLength = buffer.int
            val chunkType = buffer.int

            require(chunkLength >= 0 && chunkLength <= buffer.remaining()) {
                "Invalid GLB chunk length"
            }

            if (chunkType == 0x4E4F534A) {

                val jsonBytes = ByteArray(chunkLength)
                buffer.get(jsonBytes)

                json = JSONObject(
                    String(jsonBytes, Charsets.UTF_8)
                        .trimEnd('\u0000', ' ')
                )

                break

            } else {
                buffer.position(buffer.position() + chunkLength)
            }
        }

        val root = requireNotNull(json) {
            "GLB JSON chunk not found"
        }

        val nodes = root.optJSONArray("nodes")
            ?: return emptyList()

        val parents = IntArray(nodes.length()) { -1 }

        for (i in 0 until nodes.length()) {
            val children = nodes.getJSONObject(i)
                .optJSONArray("children") ?: continue

            for (j in 0 until children.length()) {
                val child = children.getInt(j)
                parents[child] = i
            }
        }

        val localMatrices = Array(nodes.length()) { index ->
            createLocalMatrix(nodes.getJSONObject(index))
        }

        val worldMatrices = Array(nodes.length()) {
            FloatArray(16)
        }

        val calculated = BooleanArray(nodes.length())

        fun calculateWorld(index: Int): FloatArray {

            if (calculated[index]) {
                return worldMatrices[index]
            }

            val parent = parents[index]

            val result = if (parent == -1) {
                localMatrices[index]
            } else {
                multiply(
                    calculateWorld(parent),
                    localMatrices[index]
                )
            }

            worldMatrices[index] = result
            calculated[index] = true

            return result
        }

        val labels = mutableListOf<GltfLabel>()

        for (i in 0 until nodes.length()) {

            val node = nodes.getJSONObject(i)
            val extras = node.optJSONObject("extras") ?: continue

            val text = extras.optString("prop", "")
                .trim()

            if (text.isBlank()) continue

            val matrix = calculateWorld(i)

            labels.add(
                GltfLabel(
                    text = text,
                    x = matrix[12],
                    y = matrix[13],
                    z = matrix[14]
                )
            )
        }

        return labels
    }

    private fun createLocalMatrix(node: JSONObject): FloatArray {

        val matrix = node.optJSONArray("matrix")

        if (matrix != null && matrix.length() == 16) {
            return FloatArray(16) {
                matrix.getDouble(it).toFloat()
            }
        }

        val translation = node.optJSONArray("translation")
        val rotation = node.optJSONArray("rotation")
        val scale = node.optJSONArray("scale")

        val tx = translation?.optDouble(0, 0.0)?.toFloat() ?: 0f
        val ty = translation?.optDouble(1, 0.0)?.toFloat() ?: 0f
        val tz = translation?.optDouble(2, 0.0)?.toFloat() ?: 0f

        val sx = scale?.optDouble(0, 1.0)?.toFloat() ?: 1f
        val sy = scale?.optDouble(1, 1.0)?.toFloat() ?: 1f
        val sz = scale?.optDouble(2, 1.0)?.toFloat() ?: 1f

        val qx = rotation?.optDouble(0, 0.0)?.toFloat() ?: 0f
        val qy = rotation?.optDouble(1, 0.0)?.toFloat() ?: 0f
        val qz = rotation?.optDouble(2, 0.0)?.toFloat() ?: 0f
        val qw = rotation?.optDouble(3, 1.0)?.toFloat() ?: 1f

        val xx = qx * qx
        val yy = qy * qy
        val zz = qz * qz

        val xy = qx * qy
        val xz = qx * qz
        val yz = qy * qz

        val wx = qw * qx
        val wy = qw * qy
        val wz = qw * qz

        return floatArrayOf(
            (1f - 2f * (yy + zz)) * sx,
            (2f * (xy + wz)) * sx,
            (2f * (xz - wy)) * sx,
            0f,

            (2f * (xy - wz)) * sy,
            (1f - 2f * (xx + zz)) * sy,
            (2f * (yz + wx)) * sy,
            0f,

            (2f * (xz + wy)) * sz,
            (2f * (yz - wx)) * sz,
            (1f - 2f * (xx + yy)) * sz,
            0f,

            tx, ty, tz, 1f
        )
    }

    private fun multiply(a: FloatArray, b: FloatArray): FloatArray {

        val result = FloatArray(16)

        for (column in 0..3) {
            for (row in 0..3) {

                var value = 0f

                for (k in 0..3) {
                    value += a[k * 4 + row] *
                            b[column * 4 + k]
                }

                result[column * 4 + row] = value
            }
        }

        return result
    }
}