package com.pompa.pompascraper.model

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime

@Schema(description = "Filters for JustJoinIT API")
data class JustJoinITFilters(
    @get:Schema(
        description = "Technology category",
        example = "JAVA_SCRIPT",
    )
    val tech: TechCategories,
    @get:Schema(
        description = "Offers only with salary",
        example = "true",
    )
    val onlyWithSalary: Boolean?,
    @get:Schema(
        description = "Work mode",
        example = "[\"REMOTE\"]",
    )
    val remoteWorkOptions: List<WorkingMode>?,
    @get:Schema(
        description = "Contract type",
        example = "[\"B2B\"]",
    )
    val contractTypes: List<ContractType>?,
    @get:Schema(
        description = "Work type",
        example = "[\"FULL_TIME\"]",
    )
    val workTypes: List<WorkType>?,
    @get:Schema(
        description = "Experience level",
        example = "[\"MID\", \"SENIOR\"]",
    )
    val experienceLevels: List<Experience>?,
    @get:Schema(
        description = "City name",
        example = "Warszawa",
    )
    val city: String?,
    @get:Schema(
        description = "Radius from city in km",
        example = "30",
    )
    val cityRadiusKm: Int?,
    @get:Schema(
        description = "Last scraped time",
        example = "2026-02-01T10:00:00.000Z",
    )
    val lastScrapedTime: LocalDateTime?
)
