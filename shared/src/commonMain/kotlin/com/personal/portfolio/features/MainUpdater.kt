package com.personal.portfolio.features

import com.personal.portfolio.architecture.Updater
import com.personal.portfolio.architecture.UpdateResult
import com.personal.portfolio.features.home.HomeUpdater
import com.personal.portfolio.features.photos.PhotosUpdater
import com.personal.portfolio.features.about.AboutUpdater
import com.personal.portfolio.features.blog.BlogUpdater
import com.personal.portfolio.features.experience.ExperienceUpdater
import com.personal.portfolio.features.interests.InterestsUpdater
import com.personal.portfolio.features.github.GitHubUpdater

class MainUpdater(
    private val homeUpdater: HomeUpdater = HomeUpdater(),
    private val photosUpdater: PhotosUpdater = PhotosUpdater(),
    private val aboutUpdater: AboutUpdater = AboutUpdater(),
    private val blogUpdater: BlogUpdater = BlogUpdater(),
    private val experienceUpdater: ExperienceUpdater = ExperienceUpdater(),
    private val interestsUpdater: InterestsUpdater = InterestsUpdater(),
    private val githubUpdater: GitHubUpdater = GitHubUpdater()
) : Updater<MainModel, MainMsg, MainEffect> {

    override fun update(msg: MainMsg, model: MainModel): UpdateResult<MainModel, MainEffect> {
        return when (msg) {
            is MainMsg.NavigateTo -> UpdateResult(
                model.copy(currentScreen = msg.screen)
            )
            is MainMsg.Home -> {
                val result = homeUpdater.update(msg.msg, model.homeModel)
                UpdateResult(
                    model.copy(homeModel = result.model),
                    result.effects.map { MainEffect.Home(it) }.toSet()
                )
            }
            is MainMsg.Photos -> {
                val result = photosUpdater.update(msg.msg, model.photosModel)
                UpdateResult(
                    model.copy(photosModel = result.model),
                    result.effects.map { MainEffect.Photos(it) }.toSet()
                )
            }
            is MainMsg.About -> {
                val result = aboutUpdater.update(msg.msg, model.aboutModel)
                UpdateResult(
                    model.copy(aboutModel = result.model),
                    result.effects.map { MainEffect.About(it) }.toSet()
                )
            }
            is MainMsg.Blog -> {
                val result = blogUpdater.update(msg.msg, model.blogModel)
                UpdateResult(
                    model.copy(blogModel = result.model),
                    result.effects.map { MainEffect.Blog(it) }.toSet()
                )
            }
            is MainMsg.Experience -> {
                val result = experienceUpdater.update(msg.msg, model.experienceModel)
                UpdateResult(
                    model.copy(experienceModel = result.model),
                    result.effects.map { MainEffect.Experience(it) }.toSet()
                )
            }
            is MainMsg.Interests -> {
                val result = interestsUpdater.update(msg.msg, model.interestsModel)
                UpdateResult(
                    model.copy(interestsModel = result.model),
                    result.effects.map { MainEffect.Interests(it) }.toSet()
                )
            }
            is MainMsg.GitHub -> {
                val result = githubUpdater.update(msg.msg, model.githubModel)
                UpdateResult(
                    model.copy(githubModel = result.model),
                    result.effects.map { MainEffect.GitHub(it) }.toSet()
                )
            }
        }
    }
}
