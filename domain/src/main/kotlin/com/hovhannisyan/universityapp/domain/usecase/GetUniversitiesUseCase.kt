package com.hovhannisyan.universityapp.domain.usecase

import com.hovhannisyan.universityapp.domain.model.University
import com.hovhannisyan.universityapp.domain.repository.UniversityRepository
import com.hovhannisyan.universityapp.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUniversitiesUseCase @Inject constructor(
    private val repository: UniversityRepository,
) {
    operator fun invoke(): Flow<Resource<List<University>>> = repository.getUniversities()
}
