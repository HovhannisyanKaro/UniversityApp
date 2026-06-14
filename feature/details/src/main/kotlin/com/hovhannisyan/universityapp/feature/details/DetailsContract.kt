package com.hovhannisyan.universityapp.feature.details

import com.hovhannisyan.universityapp.domain.model.University

data class DetailsState(
    val university: University? = null,
)

sealed interface DetailsIntent {
    data object Refresh : DetailsIntent
    data object Back : DetailsIntent
}

sealed interface DetailsEffect {
    data object CloseAndRefresh : DetailsEffect

    data object NavigateBack : DetailsEffect
}
