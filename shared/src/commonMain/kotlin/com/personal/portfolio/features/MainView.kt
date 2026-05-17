package com.personal.portfolio.features

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.personal.portfolio.features.home.HomeView
import com.personal.portfolio.features.photos.PhotosView
import com.personal.portfolio.features.about.AboutView
import com.personal.portfolio.features.blog.BlogView
import com.personal.portfolio.features.experience.ExperienceView
import com.personal.portfolio.features.interests.InterestsView
import com.personal.portfolio.features.github.GitHubView

@Composable
fun MainView(model: MainModel, dispatch: (MainMsg) -> Unit) {
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = model.currentScreen is Screen.Home,
                    onClick = { dispatch(MainMsg.NavigateTo(Screen.Home)) },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = model.currentScreen is Screen.Photos,
                    onClick = { dispatch(MainMsg.NavigateTo(Screen.Photos)) },
                    icon = { Icon(Icons.Default.Image, contentDescription = "Photos") },
                    label = { Text("Photos") }
                )
                NavigationBarItem(
                    selected = model.currentScreen is Screen.Blog,
                    onClick = { dispatch(MainMsg.NavigateTo(Screen.Blog)) },
                    icon = { Icon(Icons.Default.List, contentDescription = "Blog") },
                    label = { Text("Blog") }
                )
                NavigationBarItem(
                    selected = model.currentScreen is Screen.GitHub,
                    onClick = { dispatch(MainMsg.NavigateTo(Screen.GitHub)) },
                    icon = { Icon(Icons.Default.Star, contentDescription = "GitHub") },
                    label = { Text("GitHub") }
                )
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (model.currentScreen) {
                is Screen.Home -> HomeView(model.homeModel) { dispatch(MainMsg.Home(it)) }
                is Screen.Photos -> PhotosView(model.photosModel) { dispatch(MainMsg.Photos(it)) }
                is Screen.About -> AboutView(model.aboutModel) { dispatch(MainMsg.About(it)) }
                is Screen.Blog -> BlogView(model.blogModel) { dispatch(MainMsg.Blog(it)) }
                is Screen.Experience -> ExperienceView(model.experienceModel) { dispatch(MainMsg.Experience(it)) }
                is Screen.Interests -> InterestsView(model.interestsModel) { dispatch(MainMsg.Interests(it)) }
                is Screen.GitHub -> GitHubView(model.githubModel) { dispatch(MainMsg.GitHub(it)) }
            }
        }
    }
}
