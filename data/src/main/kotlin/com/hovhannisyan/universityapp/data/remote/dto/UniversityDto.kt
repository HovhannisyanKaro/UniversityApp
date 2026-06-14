package com.hovhannisyan.universityapp.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UniversityDto(
    @SerialName("name") val name: String,
    @SerialName("country") val country: String,
    @SerialName("alpha_two_code") val alphaTwoCode: String,
    @SerialName("state-province") val stateProvince: String? = null,
    @SerialName("domains") val domains: List<String> = emptyList(),
    @SerialName("web_pages") val webPages: List<String> = emptyList(),
)
