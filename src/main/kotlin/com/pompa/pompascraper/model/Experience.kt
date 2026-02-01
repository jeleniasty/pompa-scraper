package com.pompa.pompascraper.model

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Experience levels")
enum class Experience(val apiValue: String) {
    JUNIOR("junior"),
    MID("mid"),
    SENIOR("senior"),
    C_LEVEL("c_level"),
    UNKNOWN("unknown")
}