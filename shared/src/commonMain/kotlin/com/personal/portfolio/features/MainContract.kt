package com.personal.portfolio.features

import com.personal.portfolio.architecture.*
import com.personal.portfolio.features.home.HomeModel
import com.personal.portfolio.features.home.HomeMsg
import com.personal.portfolio.features.photos.PhotosModel
import com.personal.portfolio.features.photos.PhotosMsg
import com.personal.portfolio.features.about.AboutModel
import com.personal.portfolio.features.about.AboutMsg
import com.personal.portfolio.features.blog.BlogModel
import com.personal.portfolio.features.blog.BlogMsg
import com.personal.portfolio.features.experience.ExperienceModel
import com.personal.portfolio.features.experience.ExperienceMsg
import com.personal.portfolio.features.interests.InterestsModel
import com.personal.portfolio.features.interests.InterestsMsg
import com.personal.portfolio.features.github.GitHubModel
import com.personal.portfolio.features.github.GitHubMsg

data class MainModel(
    val currentScreen: Screen = Screen.Home,
    val homeModel: HomeModel = HomeModel(),
    val photosModel: PhotosModel = PhotosModel(),
    val aboutModel: AboutModel = AboutModel(),
    val blogModel: BlogModel = BlogModel(),
    val experienceModel: ExperienceModel = ExperienceModel(),
    val interestsModel: InterestsModel = InterestsModel(),
    val githubModel: GitHubModel = GitHubModel()
) : Model

sealed class Screen {
    object Home : Screen()
    object Photos : Screen()
    object About : Screen()
    object Blog : Screen()
    object Experience : Screen()
    object Interests : Screen()
    object GitHub : Screen()
}

sealed class MainMsg : Msg {
    data class NavigateTo(val screen: Screen) : MainMsg()
    data class Home(val msg: HomeMsg) : MainMsg()
    data class Photos(val msg: PhotosMsg) : MainMsg()
    data class About(val msg: AboutMsg) : MainMsg()
    data class Blog(val msg: BlogMsg) : MainMsg()
    data class Experience(val msg: ExperienceMsg) : MainMsg()
    data class Interests(val msg: InterestsMsg) : MainMsg()
    data class GitHub(val msg: GitHubMsg) : MainMsg()
}

sealed class MainEffect : Effect {
    data class Home(val effect: com.personal.portfolio.features.home.HomeEffect) : MainEffect()
    data class Photos(val effect: com.personal.portfolio.features.photos.PhotosEffect) : MainEffect()
    data class About(val effect: com.personal.portfolio.features.about.AboutEffect) : MainEffect()
    data class Blog(val effect: com.personal.portfolio.features.blog.BlogEffect) : MainEffect()
    data class Experience(val effect: com.personal.portfolio.features.experience.ExperienceEffect) : MainEffect()
    data class Interests(val effect: com.personal.portfolio.features.interests.InterestsEffect) : MainEffect()
    data class GitHub(val effect: com.personal.portfolio.features.github.GitHubEffect) : MainEffect()
}
