package com.hovhannisyan.universityapp.data.remote

import com.hovhannisyan.universityapp.core.network.ApiWrapper
import com.hovhannisyan.universityapp.data.remote.dto.UniversityDto

interface UniversityNetworkPort {
    suspend fun getUniversities(country: String): ApiWrapper<List<UniversityDto>>
}
