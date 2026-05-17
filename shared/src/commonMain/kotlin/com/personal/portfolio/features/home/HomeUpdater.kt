package com.personal.portfolio.features.home

import com.personal.portfolio.architecture.Updater
import com.personal.portfolio.architecture.UpdateResult

class HomeUpdater : Updater<HomeModel, HomeMsg, HomeEffect> {
    override fun update(msg: HomeMsg, model: HomeModel): UpdateResult<HomeModel, HomeEffect> {
        return when (msg) {
            HomeMsg.Refresh -> UpdateResult(model)
        }
    }
}
