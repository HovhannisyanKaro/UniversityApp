package com.hovhannisyan.universityapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "universities")
data class UniversityEntity(
    @PrimaryKey val id: String,
    val name: String,
    val country: String,
    val alphaTwoCode: String,
    val stateProvince: String?,
    val domains: List<String>,
    val webPages: List<String>,
)
