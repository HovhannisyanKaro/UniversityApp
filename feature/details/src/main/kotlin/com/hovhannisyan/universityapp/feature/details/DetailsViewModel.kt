package com.hovhannisyan.universityapp.feature.details

import androidx.lifecycle.SavedStateHandle
import com.hovhannisyan.universityapp.core.mvi.BaseMviViewModel
import com.hovhannisyan.universityapp.core.navigation.NavKeys
import com.hovhannisyan.universityapp.domain.model.UniversityNavSerializer
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : BaseMviViewModel<DetailsState, DetailsIntent, DetailsEffect>(DetailsState()) {
    init {
        val raw: String? = savedStateHandle[NavKeys.ARG_UNIVERSITY]
        val university = raw?.let(UniversityNavSerializer::decode)
        updateState { copy(university = university) }
    }

    override fun onIntent(intent: DetailsIntent) {
        when (intent) {
            DetailsIntent.Refresh -> sendEffect(DetailsEffect.CloseAndRefresh)
            DetailsIntent.Back -> sendEffect(DetailsEffect.NavigateBack)
        }
    }
}
