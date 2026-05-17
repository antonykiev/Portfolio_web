package com.personal.portfolio.features.blog

import com.personal.portfolio.architecture.Updater
import com.personal.portfolio.architecture.UpdateResult

class BlogUpdater : Updater<BlogModel, BlogMsg, BlogEffect> {
    override fun update(msg: BlogMsg, model: BlogModel): UpdateResult<BlogModel, BlogEffect> {
        return when (msg) {
            is BlogMsg.FetchArticles -> UpdateResult(
                model.copy(isLoading = true),
                setOf(BlogEffect.LoadArticlesFromApi)
            )
            is BlogMsg.ArticlesLoaded -> UpdateResult(
                model.copy(articles = msg.articles, isLoading = false)
            )
        }
    }
}
