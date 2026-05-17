package com.personal.portfolio.features.interests

import com.personal.portfolio.architecture.Updater
import com.personal.portfolio.architecture.UpdateResult

class InterestsUpdater : Updater<InterestsModel, InterestsMsg, InterestsEffect> {
    override fun update(msg: InterestsMsg, model: InterestsModel): UpdateResult<InterestsModel, InterestsEffect> {
        return UpdateResult(model)
    }
}
