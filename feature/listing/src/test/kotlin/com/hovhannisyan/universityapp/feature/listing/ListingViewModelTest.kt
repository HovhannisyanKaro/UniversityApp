package com.hovhannisyan.universityapp.feature.listing

import app.cash.turbine.test
import com.hovhannisyan.universityapp.domain.model.University
import com.hovhannisyan.universityapp.domain.usecase.GetUniversitiesUseCase
import com.hovhannisyan.universityapp.domain.util.Resource
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Rule
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class ListingViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val getUniversities = mockk<GetUniversitiesUseCase>()

    private val university = University(
        name = "United Arab Emirates University",
        country = "United Arab Emirates",
        alphaTwoCode = "AE",
        stateProvince = null,
        domains = listOf("uaeu.ac.ae"),
        webPages = listOf("https://www.uaeu.ac.ae"),
    )

    @Test
    fun `error with empty cache surfaces an error message`() = runTest {
        every { getUniversities() } returns
            flowOf(Resource.error(IOException("boom"), emptyList()))

        val viewModel = ListingViewModel(getUniversities)

        val state = viewModel.state.value
        assertFalse(state.isLoading)
        assertEquals("boom", state.errorMessage)
    }

    @Test
    fun `error with cached data hides the error and keeps showing the cache`() = runTest {
        every { getUniversities() } returns
            flowOf(Resource.error(IOException("boom"), listOf(university)))

        val viewModel = ListingViewModel(getUniversities)

        val state = viewModel.state.value
        assertEquals(listOf(university), state.universities)
        assertNull(state.errorMessage)
    }

    @Test
    fun `success renders the list`() = runTest {
        every { getUniversities() } returns flowOf(Resource.success(listOf(university)))

        val viewModel = ListingViewModel(getUniversities)

        assertEquals(listOf(university), viewModel.state.value.universities)
        assertFalse(viewModel.state.value.isLoading)
    }

    @Test
    fun `clicking an item emits NavigateToDetails effect`() = runTest {
        every { getUniversities() } returns flowOf(Resource.success(listOf(university)))

        val viewModel = ListingViewModel(getUniversities)

        viewModel.effect.test {
            viewModel.onIntent(ListingIntent.OnUniversityClick(university))
            assertEquals(ListingEffect.NavigateToDetails(university), awaitItem())
            cancelAndConsumeRemainingEvents()
        }
    }
}
