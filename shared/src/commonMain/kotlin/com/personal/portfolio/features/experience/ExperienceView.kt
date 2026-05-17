package com.personal.portfolio.features.experience

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ExperienceView(model: ExperienceModel, dispatch: (ExperienceMsg) -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Experience", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        
        LazyColumn {
            items(model.items) { experience ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(experience.company, style = MaterialTheme.typography.titleLarge)
                        Text(experience.role, style = MaterialTheme.typography.titleMedium)
                        Text(experience.period, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
