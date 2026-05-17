package com.personal.portfolio.features.about

import com.personal.portfolio.architecture.Updater
import com.personal.portfolio.architecture.UpdateResult

class AboutUpdater : Updater<AboutModel, AboutMsg, AboutEffect> {
    override fun update(msg: AboutMsg, model: AboutModel): UpdateResult<AboutModel, AboutEffect> {
        return when (msg) {
            AboutMsg.LoadBio -> UpdateResult(model)
        }
    }
}
