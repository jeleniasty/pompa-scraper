package com.pompa.pompascraper.model

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Working modes")
enum class WorkingMode(val apiValue: String) {
    REMOTE("remote"),
    HYBRID("hybrid"),
    OFFICE("office"),
    UNKNOWN("unknown")
}