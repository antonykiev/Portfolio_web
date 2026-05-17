package com.personal.portfolio.features.experience

import com.personal.portfolio.architecture.Model
import com.personal.portfolio.architecture.Msg
import com.personal.portfolio.architecture.Effect

data class WorkExperience(val company: String, val role: String, val period: String)

data class ExperienceModel(
    val items: List<WorkExperience> = emptyList()
) : Model

sealed class ExperienceMsg : Msg

sealed class ExperienceEffect : Effect
