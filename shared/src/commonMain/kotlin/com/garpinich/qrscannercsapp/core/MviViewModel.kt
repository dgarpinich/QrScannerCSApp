package com.garpinich.qrscannercsapp.core

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class MviViewModel<State, Intent, Effect> : ViewModel() {

    protected abstract val initialState: State

    private val _state by lazy { MutableStateFlow(initialState) }
    val state: StateFlow<State> by lazy { _state.asStateFlow() }

    private val _effects = MutableSharedFlow<Effect>()
    val effects: SharedFlow<Effect> = _effects.asSharedFlow()

    abstract fun processIntent(intent: Intent)

    protected fun updateState(update: State.() -> State) {
        _state.update { it.update() }
    }

    protected fun emitEffect(effect: Effect) {
        viewModelScope.launch {
            _effects.emit(effect)
        }
    }
}