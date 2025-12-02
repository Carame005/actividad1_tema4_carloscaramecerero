package com.example.actividad1_tema4_carloscaramecerero

import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

@Composable
fun ExoVideoScreen() {

    val context = LocalContext.current

    // Crear ExoPlayer
    val player = remember {
        ExoPlayer.Builder(context).build().apply {
            val mediaItem = MediaItem.Builder()
                .setUri("https://www.learningcontainer.com/wp-content/uploads/2020/05/sample-mp4-file.mp4")
                .build()

            setMediaItem(mediaItem)
            prepare()
            playWhenReady = true
        }
    }

    // Liberar al salir de la pantalla
    DisposableEffect(Unit) {
        onDispose {
            player.release()
        }
    }

    // Mostrar el reproductor usando AndroidView
    AndroidView(
        factory = {
            PlayerView(context).apply {
                this.player = player
                layoutParams = android.widget.FrameLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT)
            }
        }
    )


}
