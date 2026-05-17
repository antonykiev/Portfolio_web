package com.personal.portfolio.features.blog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun BlogView(model: BlogModel, dispatch: (BlogMsg) -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("My Blog", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        
        if (model.isLoading) {
            CircularProgressIndicator()
        } else {
            LazyColumn {
                items(model.articles) { article ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(article.title, style = MaterialTheme.typography.titleLarge)
                            Text(article.excerpt, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
