package com.personal.portfolio.features.home

import com.personal.portfolio.architecture.Model
import com.personal.portfolio.architecture.Msg
import com.personal.portfolio.architecture.Effect

data class HomeModel(
    val title: String = "Welcome to My Portfolio",
    val subtitle: String = "Exploring the world of Kotlin Multiplatform"
) : Model

sealed class HomeMsg : Msg {
    object Refresh : HomeMsg()
}

sealed class HomeEffect : Effect
