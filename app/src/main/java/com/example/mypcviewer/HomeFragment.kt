package com.example.mypcviewer

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.zxing.integration.android.IntentIntegrator
import com.google.zxing.integration.android.IntentResult
import org.json.JSONObject

// This Fragment is the app's "Home" screen: scanning the QR Code,
// saving/loading the last scan, and showing the detected hardware info.
// The update history panel that used to live here was moved to the
// About screen (AboutFragment.kt) in version 1.8.
class HomeFragment : Fragment() {

    private lateinit var computerNameValue: TextView
    private lateinit var cpuValue: TextView
    private lateinit var cpuCoresValue: TextView
    private lateinit var gpuValue: TextView
    private lateinit var motherboardValue: TextView
    private lateinit var ramValue: TextView
    private lateinit var storageValue: TextView
    private lateinit var windowsValue: TextView
    private lateinit var biosValue: TextView
    private lateinit var pcieValue: TextView
    private lateinit var statusText: TextView

    // SharedPreferences is Android's simple storage system - it keeps
    // small pieces of data on the phone even after the app is closed.
    // We use it here just to remember the last QR Code that was scanned.
    private lateinit var sharedPreferences: SharedPreferences
    private val PREFS_NAME = "MyPCViewerPrefs"
    private val LAST_SCAN_KEY = "lastScanJson"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        computerNameValue = view.findViewById(R.id.computerNameValue)
        cpuValue = view.findViewById(R.id.cpuValue)
        cpuCoresValue = view.findViewById(R.id.cpuCoresValue)
        gpuValue = view.findViewById(R.id.gpuValue)
        motherboardValue = view.findViewById(R.id.motherboardValue)
        ramValue = view.findViewById(R.id.ramValue)
        storageValue = view.findViewById(R.id.storageValue)
        windowsValue = view.findViewById(R.id.windowsValue)
        biosValue = view.findViewById(R.id.biosValue)
        pcieValue = view.findViewById(R.id.pcieValue)
        statusText = view.findViewById(R.id.statusText)

        val scanButton: Button = view.findViewById(R.id.scanButton)
        scanButton.setOnClickListener {
            startQrScanner()
        }

        sharedPreferences = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        val savedJson = sharedPreferences.getString(LAST_SCAN_KEY, null)
        if (savedJson != null) {
            displayScannedData(savedJson, isNewScan = false)
        }
    }

    // Opens the camera screen provided by the ZXing library.
    private fun startQrScanner() {
        val integrator = IntentIntegrator.forSupportFragment(this)
        integrator.setDesiredBarcodeFormats(IntentIntegrator.QR_CODE)
        integrator.setPrompt("Point the camera at the MyPC QR Code")
        integrator.setBeepEnabled(true)
        integrator.setOrientationLocked(true)
        integrator.initiateScan()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        val result: IntentResult? =
            IntentIntegrator.parseActivityResult(requestCode, resultCode, data)

        if (result != null && result.contents != null) {
            displayScannedData(result.contents, isNewScan = true)
        }
    }

    // Takes the JSON text read from the QR Code and shows the info on screen.
    private fun displayScannedData(jsonText: String, isNewScan: Boolean) {
        try {
            val data = JSONObject(jsonText)

            computerNameValue.text = data.optString("pc", "Not detected")
            cpuValue.text = data.optString("cpu", "Not detected")
            cpuCoresValue.text = data.optString("cpuCores", "")
            gpuValue.text = data.optString("gpu", "Not detected")
            motherboardValue.text = data.optString("mobo", "Not detected")

            val ramInstalled = data.optString("ramGb", "Not detected")
            val ramType = data.optString("ramType", "Not detected")
            val ramSpeed = data.optString("ramSpeed", "Not detected")
            ramValue.text = "$ramInstalled\n$ramType · $ramSpeed"

            storageValue.text = data.optString("storage", "Not detected")
            windowsValue.text = data.optString("os", "Not detected")
            biosValue.text = data.optString("bios", "Not detected")
            pcieValue.text = data.optString("pcie", "Not detected")

            if (isNewScan) {
                sharedPreferences.edit().putString(LAST_SCAN_KEY, jsonText).apply()
                statusText.text = "QR Code scanned successfully!"
                (activity as? MainActivity)?.refreshNavHeader()
            } else {
                statusText.text = "Showing the last saved scan"
            }
        } catch (e: Exception) {
            statusText.text = "Could not read this QR Code. Please scan the QR Code generated by MyPC."
        }
    }

    // Clears all hardware info from the screen and resets the status message.
    fun resetScanData() {
        computerNameValue.text = "Not detected"
        cpuValue.text = "Not detected"
        cpuCoresValue.text = ""
        gpuValue.text = "Not detected"
        motherboardValue.text = "Not detected"
        ramValue.text = "Not detected"
        storageValue.text = "Not detected"
        windowsValue.text = "Not detected"
        biosValue.text = "Not detected"
        pcieValue.text = "Not detected"
        statusText.text = ""
    }
}
