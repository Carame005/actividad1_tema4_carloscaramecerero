package com.example.actividad1_tema4_carloscaramecerero

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.platform.LocalContext
import android.net.Uri
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.io.File
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable


@Composable
fun CameraScreen(navController: NavController) {
    val context = LocalContext.current
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var hasCameraPermission by remember { mutableStateOf(false) }

    // Lanzador para pedir permiso
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { granted -> hasCameraPermission = granted }
    )

    // Crear archivo y URI de la foto
    val photoFile = remember {
        File(context.cacheDir, "captura_${System.currentTimeMillis()}.jpg")
    }

    val photoUri = FileProvider.getUriForFile(
        context,
        "${context.packageName}.provider",
        photoFile
    )

    // Lanzador para tomar foto
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) imageUri = photoUri
    }

    // Pedir permiso al entrar
    LaunchedEffect(Unit) {
        permissionLauncher.launch(Manifest.permission.CAMERA)
    }

    Column(modifier = Modifier.padding(16.dp).safeDrawingPadding()) {
        Button(onClick = { launcher.launch(photoUri) }) {
            Text("Abrir cámara")
        }

        Spacer(modifier = Modifier.height(16.dp))

        imageUri?.let { uri ->
            Text("Imagen guardada en: $uri")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botón para volver atrás
        Button(onClick = { navController.popBackStack() }) {
            Text("Volver")
        }
    }
}


