package com.personal.portfolio.features.about

import com.personal.portfolio.architecture.Model
import com.personal.portfolio.architecture.Msg
import com.personal.portfolio.architecture.Effect

data class AboutModel(
    val bio: String = "",
    val profileImageUrl: String? = null
) : Model

sealed class AboutMsg : Msg {
    object LoadBio : AboutMsg()
}

sealed class AboutEffect : Effect
