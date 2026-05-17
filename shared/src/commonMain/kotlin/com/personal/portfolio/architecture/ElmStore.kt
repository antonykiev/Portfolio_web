package com.personal.portfolio.architecture

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ElmStore<M : Model, MsgType : Msg, E : Effect>(
    initialModel: M,
    private val updater: Updater<M, MsgType, E>,
    private val effectHandler: (E) -> Unit,
    private val scope: CoroutineScope
) {
    private val _state = MutableStateFlow(initialModel)
    val state: StateFlow<M> = _state.asStateFlow()

    fun dispatch(msg: MsgType) {
        val (newModel, effects) = updater.update(msg, _state.value)
        _state.value = newModel
        effects.forEach { effect ->
            scope.launch {
                effectHandler(effect)
            }
        }
    }
}
