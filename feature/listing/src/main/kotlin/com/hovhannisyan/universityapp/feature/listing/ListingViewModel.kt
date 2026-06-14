package com.hovhannisyan.universityapp.feature.listing

import androidx.lifecycle.viewModelScope
import com.hovhannisyan.universityapp.core.mvi.BaseMviViewModel
import com.hovhannisyan.universityapp.domain.model.University
import com.hovhannisyan.universityapp.domain.usecase.GetUniversitiesUseCase
import com.hovhannisyan.universityapp.domain.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class ListingViewModel @Inject constructor(
    private val getUniversities: GetUniversitiesUseCase,
) : BaseMviViewModel<ListingState, ListingIntent, ListingEffect>(ListingState(isLoading = true)) {
    private var loadJob: Job? = null

    init {
        load()
    }

    override fun onIntent(intent: ListingIntent) {
        when (intent) {
            ListingIntent.Refresh, ListingIntent.Retry -> load()
            is ListingIntent.OnUniversityClick ->
                sendEffect(ListingEffect.NavigateToDetails(intent.university))
        }
    }

    private fun load() {
        loadJob?.cancel()
        loadJob = getUniversities()
            .onEach(::reduce)
            .launchIn(viewModelScope)
    }

    private fun reduce(resource: Resource<List<University>>) {
        when (resource.status) {
            Resource.Status.LOADING ->
                updateState { copy(isLoading = true, errorMessage = null) }

            Resource.Status.SUCCESS ->
                updateState {
                    copy(
                        isLoading = false,
                        universities = resource.data.orEmpty(),
                        errorMessage = null,
                    )
                }

            Resource.Status.ERROR -> {
                val cache = resource.data.orEmpty()
                updateState {
                    copy(
                        isLoading = false,
                        universities = cache,
                        errorMessage = if (cache.isEmpty()) {
                            resource.error?.message ?: "Something went wrong"
                        } else {
                            null
                        },
                    )
                }
            }
        }
    }
}
