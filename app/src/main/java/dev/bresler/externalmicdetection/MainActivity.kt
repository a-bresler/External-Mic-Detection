package dev.bresler.externalmicdetection

import android.content.Context
import android.media.AudioDeviceInfo
import android.media.AudioManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import dev.bresler.externalmicdetection.ui.theme.ExternalMicDetectionTheme

class MainActivity : ComponentActivity() {

  private var micSourceText by mutableStateOf("Detecting mic source...")


  private lateinit var audioManager: AudioManager


  private fun isExternalMicAvailable(): Boolean {
    val devices = audioManager.getDevices(AudioManager.GET_DEVICES_INPUTS)

    return devices.any { d ->
      when (d.type) {
        // Wired and analogue devices
        AudioDeviceInfo.TYPE_WIRED_HEADSET,
        AudioDeviceInfo.TYPE_USB_DEVICE,
        AudioDeviceInfo.TYPE_USB_HEADSET,
        AudioDeviceInfo.TYPE_USB_ACCESSORY,
        AudioDeviceInfo.TYPE_DOCK,
        AudioDeviceInfo.TYPE_DOCK_ANALOG,
        AudioDeviceInfo.TYPE_LINE_ANALOG,
        AudioDeviceInfo.TYPE_LINE_DIGITAL,

          // Bluetooth devices
        AudioDeviceInfo.TYPE_BLUETOOTH_SCO,
        AudioDeviceInfo.TYPE_BLUETOOTH_A2DP,
        AudioDeviceInfo.TYPE_BLE_HEADSET,

          // Other digital interfaces
        AudioDeviceInfo.TYPE_HDMI,
        AudioDeviceInfo.TYPE_HDMI_ARC,
        AudioDeviceInfo.TYPE_HDMI_EARC -> {
          micSourceText = "External mic detected"
          true
        }

        // Built-in devices
        AudioDeviceInfo.TYPE_BUILTIN_MIC, AudioDeviceInfo.TYPE_TELEPHONY -> {
          micSourceText = "Built-in mic detected"
          false
        }

        else -> {
          micSourceText = "No external mic detected - unknown mic source"
          false
        }
      }
    }
  }



  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    audioManager = getSystemService(Context.AUDIO_SERVICE) as AudioManager
    isExternalMicAvailable()

    enableEdgeToEdge()
    setContent {
      ExternalMicDetectionTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
          Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
          ) {
            Text(
              text = micSourceText,
              fontSize = 20.sp,
              modifier = Modifier.padding(innerPadding)
            )
            Button(
              onClick = { isExternalMicAvailable() }
            ) {
              Text("Refresh")
            }
          }

        }
      }
    }
  }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
  ExternalMicDetectionTheme {
  }
}