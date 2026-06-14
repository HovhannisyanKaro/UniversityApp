package com.hovhannisyan.universityapp.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class University(
    val name: String,
    val country: String,
    val alphaTwoCode: String,
    val stateProvince: String?,
    val domains: List<String>,
    val webPages: List<String>,
) {
    val id: String get() = "$name|$country"
}
