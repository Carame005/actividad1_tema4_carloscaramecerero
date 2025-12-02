package com.example.actividad1_tema4_carloscaramecerero

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.common.MediaItem
import androidx.navigation.NavController


@Composable
fun ExoAudioScreen(navController: NavController) {
    val context = LocalContext.current

    val player = remember {
        ExoPlayer.Builder(context).build().apply {
            val mediaItem = MediaItem.Builder()
                .setUri("https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3")
                .build()
            setMediaItem(mediaItem)
            prepare()
        }
    }

    DisposableEffect(Unit) {
        onDispose { player.release() }
    }

    Column(modifier = Modifier.safeDrawingPadding()) {
        Button(onClick = { player.play() }) {
            Text("Reproducir audio largo")
        }
        Button(onClick = { player.pause() }) {
            Text("Pausar")
        }
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver")
        }
    }
}
