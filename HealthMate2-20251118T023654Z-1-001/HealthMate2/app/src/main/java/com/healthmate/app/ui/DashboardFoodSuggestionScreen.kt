package com.healthmate.app.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardFoodSuggestionScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Button(onClick = onBack) {
            Text("Return")
        }
        Spacer(modifier = Modifier.height(16.dp))
        FoodSuggestionScreen()
    }
}

@Composable
fun FoodSuggestionScreen() {
    // TODO: Add food suggestion content here
    Text(text = "Food suggestions will be displayed here.")
}