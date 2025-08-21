//package com.anasmohammed.arcore
//
//import android.os.Bundle
//import android.widget.TextView
//import androidx.appcompat.app.AppCompatActivity
//import com.google.ar.core.Anchor
//import com.google.ar.sceneform.AnchorNode
//import com.google.ar.sceneform.math.Vector3
//import com.google.ar.sceneform.rendering.ModelRenderable
//import com.google.ar.sceneform.ux.ArFragment
//import com.google.ar.sceneform.ux.TransformableNode
//
//
//class DistanceActivity : AppCompatActivity() {
//    private lateinit var arFragment: ArFragment
//    private lateinit var distanceTextView: TextView
//    private var firstAnchor: Anchor? = null
//    private var secondAnchor: Anchor? = null
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_distance)
//
//        arFragment = supportFragmentManager.findFragmentById(R.id.ar_fragment) as ArFragment
//        distanceTextView = findViewById(R.id.distance_text_view)
//
//        // Set up a tap listener on the AR Plane
//        arFragment.setOnTapArPlaneListener { hitResult, plane, motionEvent ->
//            if (firstAnchor == null) {
//                // First tap: place the first anchor and node
//                firstAnchor = hitResult.createAnchor()
//                createNodeAndRenderable(firstAnchor!!)
//            } else {
//                // Second tap: place the second anchor and calculate distance
//                secondAnchor = hitResult.createAnchor()
//                createNodeAndRenderable(secondAnchor!!)
//                calculateAndDisplayDistance()
//
//                // Optionally, reset for a new measurement
//                firstAnchor = null
//                secondAnchor = null
//            }
//        }
//    }
//
//    private fun createNodeAndRenderable(anchor: Anchor) {
//        val anchorNode = AnchorNode(anchor)
//        anchorNode.setParent(arFragment.arSceneView.scene)
//
//        ModelRenderable.builder()
//            .setSource(this, R.raw.ad) // Use a simple 3D model like a sphere
//            .build()
//            .thenAccept { renderable ->
//                val transformableNode = TransformableNode(arFragment.transformationSystem)
//                transformableNode.setParent(anchorNode)
//                transformableNode.renderable = renderable
//                transformableNode.select()
//            }
//            .exceptionally { throwable ->
//                // Handle any errors
//                return@exceptionally null
//            }
//    }
//
//    private fun calculateAndDisplayDistance() {
//        // Get the world positions (Poses) of the two anchors
//        val startPose = firstAnchor?.pose
//        val endPose = secondAnchor?.pose
//
//        if (startPose != null && endPose != null) {
//            // Extract x, y, z coordinates
//            val startVector = Vector3(startPose.tx(), startPose.ty(), startPose.tz())
//            val endVector = Vector3(endPose.tx(), endPose.ty(), endPose.tz())
//
//            // Calculate Euclidean distance between the two vectors
//            val distanceMeters = Vector3.subtract(startVector, endVector).length()
//
//            // Display the distance. ARCore uses meters by default.
//            distanceTextView.text = String.format("%.2f meters", distanceMeters)
//        }
//    }
//}
