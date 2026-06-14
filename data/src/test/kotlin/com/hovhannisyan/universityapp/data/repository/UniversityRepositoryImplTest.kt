package com.hovhannisyan.universityapp.data.repository

import com.hovhannisyan.universityapp.core.network.ApiWrapper
import com.hovhannisyan.universityapp.data.local.UniversityStorage
import com.hovhannisyan.universityapp.data.local.entity.UniversityEntity
import com.hovhannisyan.universityapp.data.remote.UniversityNetworkPort
import com.hovhannisyan.universityapp.data.remote.dto.UniversityDto
import com.hovhannisyan.universityapp.domain.exception.NetworkException
import com.hovhannisyan.universityapp.domain.util.Resource
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class UniversityRepositoryImplTest {
    private val port = mockk<UniversityNetworkPort>()
    private val storage = mockk<UniversityStorage>(relaxed = true)
    private val dispatcher = UnconfinedTestDispatcher()

    private fun repository() = UniversityRepositoryImpl(port, storage, dispatcher)

    private val dto = UniversityDto(
        name = "Khalifa University",
        country = "United Arab Emirates",
        alphaTwoCode = "AE",
        stateProvince = null,
        domains = listOf("ku.ac.ae"),
        webPages = listOf("https://ku.ac.ae"),
    )

    private val entity = UniversityEntity(
        id = "Khalifa University|United Arab Emirates",
        name = "Khalifa University",
        country = "United Arab Emirates",
        alphaTwoCode = "AE",
        stateProvince = null,
        domains = listOf("ku.ac.ae"),
        webPages = listOf("https://ku.ac.ae"),
    )

    @Test
    fun `success fetches, writes through to cache and emits Loading then Success`() = runTest {
        coEvery { port.getUniversities(any()) } returns ApiWrapper.Success(listOf(dto))
        every { storage.loadUniversities() } returns flowOf(listOf(entity))

        val emissions = repository().getUniversities().toList()

        assertEquals(Resource.Status.LOADING, emissions.first().status)
        val success = emissions.last()
        assertEquals(Resource.Status.SUCCESS, success.status)
        assertEquals("Khalifa University", success.data?.first()?.name)
        coVerify(exactly = 1) {
            storage.replaceAll(match { it.size == 1 && it.first().name == dto.name })
        }
    }

    @Test
    fun `network error with empty cache emits Error with NetworkException and no data`() = runTest {
        coEvery { port.getUniversities(any()) } returns ApiWrapper.NetworkError
        every { storage.loadUniversities() } returns flowOf(emptyList())

        val result = repository().getUniversities().toList().last()

        assertEquals(Resource.Status.ERROR, result.status)
        assertTrue(result.error is NetworkException)
        assertTrue(result.data.isNullOrEmpty())
        coVerify(exactly = 0) { storage.replaceAll(any()) }
    }

    @Test
    fun `network error with cached data emits Error that still carries the cache`() = runTest {
        coEvery { port.getUniversities(any()) } returns ApiWrapper.NetworkError
        every { storage.loadUniversities() } returns flowOf(listOf(entity))

        val result = repository().getUniversities().toList().last()

        assertEquals(Resource.Status.ERROR, result.status)
        assertEquals(1, result.data?.size)
        assertEquals("Khalifa University", result.data?.first()?.name)
    }
}
