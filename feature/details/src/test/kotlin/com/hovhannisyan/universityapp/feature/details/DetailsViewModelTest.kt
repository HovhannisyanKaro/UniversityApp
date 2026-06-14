package com.hovhannisyan.universityapp.feature.details

import androidx.lifecycle.SavedStateHandle
import app.cash.turbine.test
import com.hovhannisyan.universityapp.core.navigation.NavKeys
import com.hovhannisyan.universityapp.domain.model.University
import com.hovhannisyan.universityapp.domain.model.UniversityNavSerializer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DetailsViewModelTest {
    private val university = University(
        name = "Khalifa University of Science and Technology",
        country = "United Arab Emirates",
        alphaTwoCode = "AE",
        stateProvince = "Abu Dhabi",
        domains = listOf("ku.ac.ae"),
        webPages = listOf("https://www.ku.ac.ae"),
    )

    @Before
    fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `decodes university passed via saved state handle`() {
        val handle = SavedStateHandle(
            mapOf(NavKeys.ARG_UNIVERSITY to UniversityNavSerializer.encode(university)),
        )

        val viewModel = DetailsViewModel(handle)

        assertEquals(university, viewModel.state.value.university)
    }

    @Test
    fun `refresh intent emits CloseAndRefresh effect`() = runTest {
        val handle = SavedStateHandle(
            mapOf(NavKeys.ARG_UNIVERSITY to UniversityNavSerializer.encode(university)),
        )
        val viewModel = DetailsViewModel(handle)

        viewModel.effect.test {
            viewModel.onIntent(DetailsIntent.Refresh)
            assertEquals(DetailsEffect.CloseAndRefresh, awaitItem())
            cancelAndConsumeRemainingEvents()
        }
    }
}
