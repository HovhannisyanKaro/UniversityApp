package com.hovhannisyan.universityapp.core.mvi

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface UnidirectionalViewModel<S, I, E> {
    val state: StateFlow<S>
    val effect: Flow<E>
    fun onIntent(intent: I)
}
