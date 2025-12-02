package com.example.actividad1_tema4_carloscaramecerero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.actividad1_tema4_carloscaramecerero.ui.theme.ACTIVIDAD1_TEMA4_CarlosCarameCereroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppNavigation()
            }
        }
    }
}


@Composable
fun MenuScreen(nav: NavHostController) {
    Column(modifier = Modifier.safeDrawingPadding()) {
        Button(onClick = { nav.navigate(Routes.SOUNDPOOL) }) {
            Text("Sonido Corto (SoundPool)")
        }

        Button(onClick = { nav.navigate(Routes.AUDIO) }) {
            Text("Audio Remoto (ExoPlayer)")
        }

        Button(onClick = { nav.navigate(Routes.VIDEO) }) {
            Text("Vídeo Remoto (ExoPlayer)")
        }

        Button(onClick = { nav.navigate(Routes.CAMERA) }) {
            Text("Abrir Cámara")
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.MENU
    ) {
        composable(Routes.MENU) { MenuScreen(navController) }
        composable(Routes.SOUNDPOOL) { SoundPoolScreen(navController) }
        composable(Routes.AUDIO) { ExoAudioScreen(navController) }
        composable(Routes.VIDEO) {ExoVideoScreen()}
        composable(Routes.CAMERA) { CameraScreen(navController) }
    }

}

