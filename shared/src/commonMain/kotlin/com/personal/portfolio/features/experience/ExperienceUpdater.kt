package com.personal.portfolio.features.experience

import com.personal.portfolio.architecture.Updater
import com.personal.portfolio.architecture.UpdateResult

class ExperienceUpdater : Updater<ExperienceModel, ExperienceMsg, ExperienceEffect> {
    override fun update(msg: ExperienceMsg, model: ExperienceModel): UpdateResult<ExperienceModel, ExperienceEffect> {
        return UpdateResult(model)
    }
}
