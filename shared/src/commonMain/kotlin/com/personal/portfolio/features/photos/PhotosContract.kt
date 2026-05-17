package com.personal.portfolio.features.photos

import com.personal.portfolio.architecture.Model
import com.personal.portfolio.architecture.Msg
import com.personal.portfolio.architecture.Effect

data class PhotosModel(
    val photos: List<String> = emptyList(),
    val currentIndex: Int = 0
) : Model

sealed class PhotosMsg : Msg {
    object Next : PhotosMsg()
    object Previous : PhotosMsg()
}

sealed class PhotosEffect : Effect
