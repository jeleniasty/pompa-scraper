package com.pompa.pompascraper.model

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Contract types")
enum class ContractType(val apiValue: String) {
    B2B("b2b"),
    PERMANENT("permanent"),
    INTERNSHIP("internship"),
    MANDATE_CONTRACT("mandate_contract"),
    CONTRACT("contract"),
    UNKNOWN("unknown")
}