package com.hovhannisyan.universityapp.data.remote

import com.hovhannisyan.universityapp.core.network.ApiWrapper
import com.hovhannisyan.universityapp.data.remote.dto.UniversityDto
import javax.inject.Inject

class UniversityNetworkAdapter @Inject constructor(
    private val webService: UniversityWebService,
) : UniversityNetworkPort {
    override suspend fun getUniversities(country: String): ApiWrapper<List<UniversityDto>> =
        safeApiCall { webService.search(country) }
}
