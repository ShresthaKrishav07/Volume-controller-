package com.example.volumecontrol

import android.media.AudioManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.volumecontrol.ui.theme.VolumeControlTheme
import com.google.firebase.database.*

class MainActivity : ComponentActivity() {

    private lateinit var audioManager: AudioManager
    private lateinit var databaseReference: DatabaseReference
    private var listener: ValueEventListener? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        audioManager = getSystemService(AUDIO_SERVICE) as AudioManager

        databaseReference =
            FirebaseDatabase.getInstance().getReference("room1")

        startListening()

        setContent {
            VolumeControlTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    VolumeControlScreen(
                        onSendCommand = { sendCommand(it) }
                    )
                }
            }
        }
    }

    private fun sendCommand(command: String) {
        databaseReference.child("command").setValue(command)
            .addOnFailureListener { error ->
                android.util.Log.e("MainActivity", "Failed to send command '$command': ${error.message}")
            }
    }

    private fun startListening() {

        listener = object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                val command = snapshot.getValue(String::class.java) ?: return

                when (command) {

                    "UP" -> {
                        audioManager.adjustStreamVolume(
                            AudioManager.STREAM_MUSIC,
                            AudioManager.ADJUST_RAISE,
                            AudioManager.FLAG_SHOW_UI
                        )
                        // Reset command to allow repeating the same command
                        databaseReference.child("command").setValue("")
                    }

                    "DOWN" -> {
                        audioManager.adjustStreamVolume(
                            AudioManager.STREAM_MUSIC,
                            AudioManager.ADJUST_LOWER,
                            AudioManager.FLAG_SHOW_UI
                        )
                        // Reset command
                        databaseReference.child("command").setValue("")
                    }

                    "MUTE" -> {
                        audioManager.adjustStreamVolume(
                            AudioManager.STREAM_MUSIC,
                            AudioManager.ADJUST_TOGGLE_MUTE,
                            AudioManager.FLAG_SHOW_UI
                        )
                        // Reset command
                        databaseReference.child("command").setValue("")
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                // Log the error for better debugging
                android.util.Log.e("MainActivity", "Database error: ${error.message}")
            }
        }

        databaseReference.child("command").addValueEventListener(listener!!)
    }

    override fun onDestroy() {
        super.onDestroy()
        listener?.let {
            databaseReference.child("command").removeEventListener(it)
        }
    }
}

/* ---------------- UI ---------------- */

@Composable
fun VolumeControlScreen(
    onSendCommand: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Volume Control 🎚️", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { onSendCommand("UP") }) {
            Text("Volume Up 🔊")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { onSendCommand("DOWN") }) {
            Text("Volume Down 🔉")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { onSendCommand("MUTE") }) {
            Text("Mute 🔇")
        }
    }
}