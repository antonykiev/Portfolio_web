package com.personal.portfolio.features.photos

import com.personal.portfolio.architecture.Updater
import com.personal.portfolio.architecture.UpdateResult

class PhotosUpdater : Updater<PhotosModel, PhotosMsg, PhotosEffect> {
    override fun update(msg: PhotosMsg, model: PhotosModel): UpdateResult<PhotosModel, PhotosEffect> {
        return when (msg) {
            PhotosMsg.Next -> {
                val nextIndex = if (model.photos.isEmpty()) 0 else (model.currentIndex + 1) % model.photos.size
                UpdateResult(model.copy(currentIndex = nextIndex))
            }
            PhotosMsg.Previous -> {
                val prevIndex = if (model.photos.isEmpty()) 0 else (model.currentIndex - 1 + model.photos.size) % model.photos.size
                UpdateResult(model.copy(currentIndex = prevIndex))
            }
        }
    }
}
