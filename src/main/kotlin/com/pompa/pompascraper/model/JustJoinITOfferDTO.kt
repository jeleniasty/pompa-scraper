package com.pompa.pompascraper.model

import io.swagger.v3.oas.annotations.media.Schema
import java.time.LocalDateTime

@Schema(description = "JustJoinIT offer")
data class JustJoinITOfferDTO(
    @get:Schema(description = "GUID of the offer")
    val offerId: String,
    @get:Schema(description = "Title of the offer")
    val title: String,
    @get:Schema(description = "URL of the offer")
    val url: String,
    @get:Schema(description = "Company name")
    val companyName: String,
    @get:Schema(description = "Office locations")
    val cities: List<String>,
    @get:Schema(description = "Salaries information")
    val salariesInformation: List<Salary>?,
    @get:Schema(description = "Work mode")
    val workMode: WorkingMode,
    @get:Schema(description = "Work type")
    val workType: WorkType,
    @get:Schema(description = "Contract types")
    val contractType: List<ContractType>,
    @get:Schema(description = "Experience level")
    val experienceLevel: Experience,
    @get:Schema(description = "Required skills")
    val requiredSkills: List<String>,
    @get:Schema(description = "Nice to have skills")
    val niceToHaveSkills: List<String>,
    @get:Schema(description = "Languages")
    val languages: Map<String, String>?,
    @get:Schema(description = "Apply method")
    val applyMethod: ApplyMethod,
    @get:Schema(description = "Published date")
    val publishedDate: LocalDateTime,
    @get:Schema(description = "Expired date")
    val expiredDate: LocalDateTime
)
