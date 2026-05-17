package com.personal.portfolio.architecture

import kotlinx.coroutines.flow.Flow

/**
 * The State of a feature.
 */
interface Model

/**
 * Events that trigger state changes.
 */
interface Msg

/**
 * Side effects or background tasks.
 */
interface Effect

/**
 * Result of the update function: new state and optional effects.
 */
data class UpdateResult<M : Model, E : Effect>(
    val model: M,
    val effects: Set<E> = emptySet()
)

/**
 * The core update logic.
 */
interface Updater<M : Model, MsgType : Msg, E : Effect> {
    fun update(msg: MsgType, model: M): UpdateResult<M, E>
}
