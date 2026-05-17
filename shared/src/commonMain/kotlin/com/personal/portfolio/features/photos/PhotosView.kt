package com.personal.portfolio.features.photos

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PhotosView(model: PhotosModel, dispatch: (PhotosMsg) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Photos Carousel", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))
        
        // Placeholder for Carousel
        Box(
            modifier = Modifier.size(300.dp).padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            if (model.photos.isEmpty()) {
                Text("No photos loaded")
            } else {
                Text("Photo: ${model.photos[model.currentIndex]}")
            }
        }

        Row {
            Button(onClick = { dispatch(PhotosMsg.Previous) }) { Text("Prev") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { dispatch(PhotosMsg.Next) }) { Text("Next") }
        }
    }
}
