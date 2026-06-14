package com.hovhannisyan.universityapp.data.remote

import com.hovhannisyan.universityapp.data.remote.dto.UniversityDto
import retrofit2.http.GET
import retrofit2.http.Query

interface UniversityWebService {
    @GET("search")
    suspend fun search(@Query("country") country: String): List<UniversityDto>

    companion object {
        const val BASE_URL = "http://universities.hipolabs.com/"
        const val DEFAULT_COUNTRY = "United Arab Emirates"
    }
}
