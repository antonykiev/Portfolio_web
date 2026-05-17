package com.personal.portfolio.features.github

import com.personal.portfolio.architecture.Updater
import com.personal.portfolio.architecture.UpdateResult

class GitHubUpdater : Updater<GitHubModel, GitHubMsg, GitHubEffect> {
    override fun update(msg: GitHubMsg, model: GitHubModel): UpdateResult<GitHubModel, GitHubEffect> {
        return when (msg) {
            is GitHubMsg.FetchRepos -> UpdateResult(
                model.copy(isLoading = true),
                setOf(GitHubEffect.FetchGitHubRepos)
            )
            is GitHubMsg.ReposLoaded -> UpdateResult(
                model.copy(repos = msg.repos, isLoading = false)
            )
        }
    }
}
