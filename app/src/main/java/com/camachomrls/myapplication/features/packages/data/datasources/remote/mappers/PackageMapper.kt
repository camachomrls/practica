package com.camachomrls.myapplication.features.packages.data.datasources.remote.mapper

import com.camachomrls.myapplication.features.packages.data.datasources.remote.models.PackageDto
import com.camachomrls.myapplication.features.packages.domain.entities.Package

object PackageMapper {
    fun toDomain(dto: PackageDto): Package {
        return Package(
            id = dto.id,
            name = dto.name,
            durationHours = dto.durationHours,
            price = dto.price,
            description = dto.descripcion,
            includedElements = dto.elementosIncluidos,
            isActive = dto.activo
        )
    }

    fun toDto(domain: Package): PackageDto {
        return PackageDto(
            id = domain.id,
            name = domain.name,
            durationHours = domain.durationHours,
            price = domain.price,
            descripcion = domain.description,
            elementosIncluidos = domain.includedElements,
        )
    }
}