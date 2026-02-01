package com.pompa.pompascraper.model

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Apply methods")
enum class ApplyMethod(val apiValue: String) {
    EXTERNAL("external"),
    INTERNAL("form"),
    UNKNOWN("unknown")
}