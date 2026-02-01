package com.pompa.pompascraper.model

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Work types")
enum class WorkType(val apiValue: String) {
    FULL_TIME("full_time"),
    PART_TIME("part_time"),
    FREELANCE("freelance"),
    INTERNSHIP("internship"),
    UNKNOWN("unknown")
}