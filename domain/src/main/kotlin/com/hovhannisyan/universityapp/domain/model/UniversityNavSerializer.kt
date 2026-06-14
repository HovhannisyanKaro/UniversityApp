package com.hovhannisyan.universityapp.domain.model

import kotlinx.serialization.json.Json

object UniversityNavSerializer {
    private val json = Json { ignoreUnknownKeys = true }

    fun encode(university: University): String = json.encodeToString(University.serializer(), university)

    fun decode(raw: String): University = json.decodeFromString(University.serializer(), raw)
}
