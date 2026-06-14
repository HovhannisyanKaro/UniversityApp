package com.hovhannisyan.universityapp.domain.repository

import com.hovhannisyan.universityapp.domain.model.University
import com.hovhannisyan.universityapp.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface UniversityRepository {
    fun getUniversities(): Flow<Resource<List<University>>>

    fun loadUniversities(): Flow<List<University>>
}
