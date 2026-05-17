package com.personal.portfolio.features.blog

import com.personal.portfolio.architecture.Model
import com.personal.portfolio.architecture.Msg
import com.personal.portfolio.architecture.Effect

data class BlogArticle(val id: String, val title: String, val excerpt: String)

data class BlogModel(
    val articles: List<BlogArticle> = emptyList(),
    val isLoading: Boolean = false
) : Model

sealed class BlogMsg : Msg {
    object FetchArticles : BlogMsg()
    data class ArticlesLoaded(val articles: List<BlogArticle>) : BlogMsg()
}

sealed class BlogEffect : Effect {
    object LoadArticlesFromApi : BlogEffect()
}
