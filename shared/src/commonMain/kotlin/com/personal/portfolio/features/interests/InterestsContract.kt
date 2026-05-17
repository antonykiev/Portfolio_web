package com.personal.portfolio.features.interests

import com.personal.portfolio.architecture.Model
import com.personal.portfolio.architecture.Msg
import com.personal.portfolio.architecture.Effect

data class Interest(val name: String, val icon: String)

data class InterestsModel(
    val interests: List<Interest> = emptyList()
) : Model

sealed class InterestsMsg : Msg

sealed class InterestsEffect : Effect
