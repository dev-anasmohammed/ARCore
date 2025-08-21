package com.anasmohammed.arcore

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.ar.core.HitResult
import com.google.ar.core.Pose
import io.github.sceneview.ar.ArSceneView
import io.github.sceneview.ar.node.ArNode
import io.github.sceneview.node.ModelNode
import io.github.sceneview.math.Position
import kotlin.math.sqrt

import com.google.android.filament.Engine
import com.google.ar.core.Anchor
import io.github.sceneview.math.Rotation
import kotlin.math.sqrt


class DistanceActivity : AppCompatActivity() {

    private lateinit var arSceneView: ArSceneView
    private lateinit var tvDistance: TextView

    private var firstPose: Pose? = null
    private var firstNode: ArNode? = null
    private var lineNode: LineNode? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_distance)

        arSceneView = findViewById(R.id.arSceneView)
        tvDistance = findViewById(R.id.tvDistance)

        arSceneView.onTapAr = { hitResult: HitResult, _ ->
            val pose = hitResult.hitPose
            val position = Position(pose.tx(), pose.ty(), pose.tz())

            if (firstPose == null) {
                // First point
                firstPose = pose
                firstNode = createSphere(hitResult)
                arSceneView.addChild(firstNode!!)
                tvDistance.text = "First point set"
            } else {
                // Second point
                val secondPose = pose
                val secondNode = createSphere(hitResult)
                arSceneView.addChild(secondNode)

                // Draw line
                lineNode?.let { arSceneView.removeChild(it) } // remove old line
                lineNode = LineNode(arSceneView.engine, firstNode!!.position, secondNode.position)
                arSceneView.addChild(lineNode!!)

                // Calculate distance
                val distance = distanceBetween(firstPose!!, secondPose)
                val finalDistance = distance  *0.6
                tvDistance.text = "Distance: %.2f m".format(finalDistance)
                Log.e("Pose", "Distance: $distance meters")

                // Reset for next measurement
                firstPose = null
                firstNode = null
            }
        }
    }

    private fun distanceBetween(p1: Pose, p2: Pose): Float {
        val dx = p1.tx() - p2.tx()
        val dy = p1.ty() - p2.ty()
        val dz = p1.tz() - p2.tz()
        return sqrt(dx * dx + dy * dy + dz * dz)
    }

    private fun createSphere(hitResult: HitResult): ArNode {
        val anchor = hitResult.createAnchor()

        return ArNode(
            engine = arSceneView.engine,
            anchor = anchor
        ).apply {
            // Attach the 3D sphere model
            val sphereNode = ModelNode(
                engine = arSceneView.engine,
                modelGlbFileLocation = "models/sphere.glb"
            ).apply {
                scale = Position(0.02f, 0.02f, 0.02f) // ~2 cm
            }

            addChild(sphereNode)
        }
    }
}



class LineNode(
    engine: Engine,
    private val start: Position,
    private val end: Position,
    private val thickness: Float = 0.01f // 1 cm
) : ModelNode(engine = engine, modelGlbFileLocation = "models/cylinder.glb") {

    init {
        updateLine(start, end)
    }

    fun updateLine(start: Position, end: Position) {
        val dx = end.x - start.x
        val dy = end.y - start.y
        val dz = end.z - start.z
        val distance = sqrt(dx * dx + dy * dy + dz * dz)

        // Midpoint
        position = Position(
            (start.x + end.x) / 2f,
            (start.y + end.y) / 2f,
            (start.z + end.z) / 2f
        )

        // Scale cylinder: Y axis = distance
        scale = Position(thickness, distance / 2f, thickness)
        // note: depends on how your cylinder.glb is modeled (pivot at center or bottom)

        // TODO: Rotate cylinder to align with (dx, dy, dz)
        // For now, it's just vertical (aligned with Y)
    }
}
