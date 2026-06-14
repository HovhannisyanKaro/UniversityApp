package com.hovhannisyan.universityapp.feature.listing

import com.hovhannisyan.universityapp.domain.model.University

data class ListingState(
    val isLoading: Boolean = false,
    val universities: List<University> = emptyList(),
    val errorMessage: String? = null,
) {
    val showError: Boolean get() = errorMessage != null && universities.isEmpty()
    val showEmpty: Boolean get() = !isLoading && errorMessage == null && universities.isEmpty()
    val showContent: Boolean get() = universities.isNotEmpty()
}

sealed interface ListingIntent {
    data object Refresh : ListingIntent
    data object Retry : ListingIntent
    data class OnUniversityClick(val university: University) : ListingIntent
}

sealed interface ListingEffect {
    data class NavigateToDetails(val university: University) : ListingEffect
}
