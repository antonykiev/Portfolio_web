package com.personal.portfolio.features.github

import com.personal.portfolio.architecture.Model
import com.personal.portfolio.architecture.Msg
import com.personal.portfolio.architecture.Effect

data class Repository(val name: String, val stars: Int, val url: String)

data class GitHubModel(
    val repos: List<Repository> = emptyList(),
    val isLoading: Boolean = false
) : Model

sealed class GitHubMsg : Msg {
    object FetchRepos : GitHubMsg()
    data class ReposLoaded(val repos: List<Repository>) : GitHubMsg()
}

sealed class GitHubEffect : Effect {
    object FetchGitHubRepos : GitHubEffect()
}
