package com.pompa.pompascraper.model

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Salary information")
data class Salary(
    @get:Schema(description = "Salary from")
    val salaryFrom: String,
    @get:Schema(description = "Salary to")
    val salaryTo: String,
    @get:Schema(description = "Salary unit")
    val salaryUnit: String,
    @get:Schema(description = "Contract type")
    val contractType: ContractType
)
