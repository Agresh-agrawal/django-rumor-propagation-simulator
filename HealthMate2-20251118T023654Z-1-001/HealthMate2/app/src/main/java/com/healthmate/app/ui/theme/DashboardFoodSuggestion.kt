// File: DashboardFoodSuggestion.kt
package com.healthmate.app.ui

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import coil.compose.rememberAsyncImagePainter
import kotlinx.coroutines.launch
import com.healthmate.app.ml.analyzeFoodImageAndSuggest

@Composable
fun DashboardFoodSuggestionScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var pickedImageUri by remember { mutableStateOf<Uri?>(null) }
    var labelsList by remember { mutableStateOf<List<String>>(emptyList()) }
    var suggestionText by remember { mutableStateOf<String>("Upload a photo of your meal to get suggestions") }
    var analyzing by remember { mutableStateOf(false) }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            pickedImageUri = uri
            // analyze image
            coroutineScope.launch {
                try {
                    analyzing = true
                    val (labels, suggestion) = analyzeFoodImageAndSuggest(context, uri)
                    labelsList = labels
                    suggestionText = suggestion
                } catch (e: Exception) {
                    suggestionText = "Analysis failed: ${e.message}"
                } finally {
                    analyzing = false
                }
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = { imagePickerLauncher.launch("image/*") }) {
            Text("Upload meal photo")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (pickedImageUri != null) {
            Image(
                painter = rememberAsyncImagePainter(pickedImageUri),
                contentDescription = "Selected meal",
                modifier = Modifier
                    .height(200.dp)
                    .fillMaxWidth(),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (analyzing) {
            Text("Analyzing image...")
        } else {
            Text(suggestionText)
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (labelsList.isNotEmpty()) {
            Text("Detected: ${labelsList.joinToString(", ")}")
        }
    }
}
