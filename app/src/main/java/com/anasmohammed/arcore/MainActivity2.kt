//package com.anasmohammed.arcore
//
//import android.os.Bundle
//import android.util.Log
//import androidx.appcompat.app.AppCompatActivity
//import com.google.ar.core.ArCoreApk
//import com.google.ar.core.Config
//import com.google.ar.core.Session
//import com.google.ar.core.exceptions.UnavailableException
//
//class MainActivity2 : AppCompatActivity() {
//
//    private val TAG = "ARCORE_TEST"
//    private lateinit var session: Session
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_main)
//
//        //maybeEnableArButton()
//        //ArCoreApk.getInstance().requestInstall(this, true)
//
//        if (isARCoreSupportedAndUpToDate()) {
//            createSession()
//        }
//    }
//
//    private fun maybeEnableArButton() {
//        ArCoreApk.getInstance().checkAvailabilityAsync(this) { availability ->
//            Log.e(TAG, "isSupported ${availability.isSupported}")
//        }
//    }
//
//    // Verify that ARCore is installed and using the current version.
//    private fun isARCoreSupportedAndUpToDate(): Boolean {
//        return when (ArCoreApk.getInstance().checkAvailability(this)) {
//            ArCoreApk.Availability.SUPPORTED_INSTALLED -> {
//                Log.e(TAG, "SUPPORTED_INSTALLED")
//                true
//            }
//
//            ArCoreApk.Availability.SUPPORTED_APK_TOO_OLD, ArCoreApk.Availability.SUPPORTED_NOT_INSTALLED -> {
//                Log.e(TAG, "SUPPORTED_APK_TOO_OLD || SUPPORTED_NOT_INSTALLED")
//
//                try {
//                    // Request ARCore installation or update if needed.
//                    when (ArCoreApk.getInstance().requestInstall(this, true)) {
//                        ArCoreApk.InstallStatus.INSTALL_REQUESTED -> {
//                            Log.e(TAG, "ARCore installation requested.")
//                            false
//                        }
//
//                        ArCoreApk.InstallStatus.INSTALLED -> true
//                    }
//                } catch (e: UnavailableException) {
//                    Log.e(TAG, "ARCore not installed", e)
//                    false
//                }
//            }
//
//            ArCoreApk.Availability.UNSUPPORTED_DEVICE_NOT_CAPABLE -> {
//                Log.e(TAG, "UNSUPPORTED_DEVICE_NOT_CAPABLE")
//                // This device is not supported for AR.
//                false
//            }
//
//            ArCoreApk.Availability.UNKNOWN_CHECKING -> {
//                // ARCore is checking the availability with a remote query.
//                // This function should be called again after waiting 200 ms to determine the query result.
//                Log.e(TAG, "UNKNOWN_CHECKING")
//                false
//            }
//
//            ArCoreApk.Availability.UNKNOWN_ERROR, ArCoreApk.Availability.UNKNOWN_TIMED_OUT -> {
//                // There was an error checking for AR availability. This may be due to the device being offline.
//                // Handle the error appropriately.
//                Log.e(TAG, "UNKNOWN_ERROR || UNKNOWN_TIMED_OUT")
//                false
//            }
//        }
//    }
//
//    private fun createSession() {
//        // Create a new ARCore session.
//        session = Session(this)
//
//        // Create a session config.
//        val config = Config(session)
//
//        // Do feature-specific operations here, such as enabling depth or turning on
//        // support for Augmented Faces.
//
//        // Configure the session.
//        config.instantPlacementMode = Config.InstantPlacementMode.LOCAL_Y_UP
//        session.configure(config)
//
//        Log.e(TAG, "Session Created")
//    }
//
//    override fun onDestroy() {
//        super.onDestroy()
//        session.close()
//    }
//}