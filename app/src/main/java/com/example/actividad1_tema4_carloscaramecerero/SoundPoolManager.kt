package com.example.actividad1_tema4_carloscaramecerero

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController

class SoundPoolManager(context: Context) {

    private val audioAttributes = AudioAttributes.Builder()
        .setUsage(AudioAttributes.USAGE_MEDIA)
        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
        .build()

    private val soundPool = SoundPool.Builder()
        .setMaxStreams(1)
        .setAudioAttributes(audioAttributes)
        .build()

    private val soundId = soundPool.load(context, R.raw.aneurysm, 1)

    fun play() {
        soundPool.play(soundId, 1f, 1f, 0, 0, 1f)
    }

    fun release() {
        soundPool.release()
    }
}

@Composable
fun SoundPoolScreen(navController: NavController) {
    val context = LocalContext.current
    val soundPool = remember { SoundPoolManager(context) }

    Column(modifier = Modifier.safeDrawingPadding()) {
        Button(onClick = { soundPool.play() }) {
            Text("Reproducir sonido corto")
        }
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver")
        }
    }

}
