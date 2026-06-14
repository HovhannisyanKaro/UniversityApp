package com.hovhannisyan.universityapp.data.mapper

import com.hovhannisyan.universityapp.data.remote.dto.UniversityDto
import org.junit.Assert.assertEquals
import org.junit.Test

class UniversityMappersTest {
    private val dto = UniversityDto(
        name = "American University of Sharjah",
        country = "United Arab Emirates",
        alphaTwoCode = "AE",
        stateProvince = "Sharjah",
        domains = listOf("aus.edu"),
        webPages = listOf("https://www.aus.edu"),
    )

    @Test
    fun `dto maps to domain preserving fields`() {
        val domain = dto.toDomain()

        assertEquals(dto.name, domain.name)
        assertEquals(dto.stateProvince, domain.stateProvince)
        assertEquals(dto.domains, domain.domains)
        assertEquals(dto.webPages, domain.webPages)
    }

    @Test
    fun `domain maps to entity with derived id, and back to domain`() {
        val domain = dto.toDomain()

        val entity = domain.toEntity()
        assertEquals("American University of Sharjah|United Arab Emirates", entity.id)
        assertEquals(domain.name, entity.name)

        val roundTrip = entity.toDomain()
        assertEquals(domain, roundTrip)
    }
}
