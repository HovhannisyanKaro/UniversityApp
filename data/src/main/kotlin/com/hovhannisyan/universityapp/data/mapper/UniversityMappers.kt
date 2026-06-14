package com.hovhannisyan.universityapp.data.mapper

import com.hovhannisyan.universityapp.data.local.entity.UniversityEntity
import com.hovhannisyan.universityapp.data.remote.dto.UniversityDto
import com.hovhannisyan.universityapp.domain.model.University

fun UniversityDto.toDomain(): University = University(
    name = name,
    country = country,
    alphaTwoCode = alphaTwoCode,
    stateProvince = stateProvince,
    domains = domains,
    webPages = webPages,
)

fun List<UniversityDto>.toDomainList(): List<University> = map { it.toDomain() }

fun University.toEntity(): UniversityEntity = UniversityEntity(
    id = id,
    name = name,
    country = country,
    alphaTwoCode = alphaTwoCode,
    stateProvince = stateProvince,
    domains = domains,
    webPages = webPages,
)

fun List<University>.toEntityList(): List<UniversityEntity> = map { it.toEntity() }

fun UniversityEntity.toDomain(): University = University(
    name = name,
    country = country,
    alphaTwoCode = alphaTwoCode,
    stateProvince = stateProvince,
    domains = domains,
    webPages = webPages,
)

fun List<UniversityEntity>.toDomainListFromEntities(): List<University> = map { it.toDomain() }
