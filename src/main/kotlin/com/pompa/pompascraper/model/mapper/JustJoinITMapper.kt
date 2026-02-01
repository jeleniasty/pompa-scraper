package com.pompa.pompascraper.model.mapper

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.node.ArrayNode
import com.pompa.pompascraper.model.ApplyMethod
import com.pompa.pompascraper.model.ContractType
import com.pompa.pompascraper.model.Experience
import com.pompa.pompascraper.model.JustJoinITOfferDTO
import com.pompa.pompascraper.model.Salary
import com.pompa.pompascraper.model.WorkType
import com.pompa.pompascraper.model.WorkingMode
import java.time.LocalDateTime
import java.time.OffsetDateTime
import java.time.format.DateTimeParseException

object JustJoinITMapper {

    fun mapOffers(allOffers: ArrayNode): List<JustJoinITOfferDTO> =
        allOffers.map { offerNode -> offerNode.toJustJoinDto() }

    private fun JsonNode.toJustJoinDto(): JustJoinITOfferDTO {
        val guid = path("guid").asText("")
        val slug = path("slug").asText("")
        val title = path("title").asText("")
        val companyName = path("companyName").asText("")

        val url = "https://justjoin.it/job-offer/$slug"

        val cities = extractCities(this)

        val salaries = extractSalaries(this)
        val workMode = workplaceTypeToEnum(path("workplaceType").asText(""))
        val workType = workingTimeToEnum(path("workingTime").asText(""))
        val experience = experienceToEnum(path("experienceLevel").asText(""))
        val applyMethod = applyMethodToEnum(path("applyMethod").asText(""))

        val contractTypes = extractContractTypes(this)

        val requiredSkills = path("requiredSkills")
            .takeIf { it.isArray }
            ?.map { it.asText() }
            ?.filter { it.isNotBlank() }
            .orEmpty()

        val niceToHaveSkills = path("niceToHaveSkills")
            .takeIf { it.isArray }
            ?.map { it.asText() }
            ?.filter { it.isNotBlank() }
            .orEmpty()

        val languages = extractLanguages(this)

        val publishedDate = parseLocalDateTime(path("lastPublishedAt").asText(""))
        val expiredDate = parseLocalDateTime(path("expiredAt").asText(""))

        return JustJoinITOfferDTO(
            offerId = guid,
            title = title,
            url = url,
            companyName = companyName,
            cities = cities,
            salariesInformation = salaries,
            workMode = workMode,
            workType = workType,
            contractType = contractTypes,
            experienceLevel = experience,
            requiredSkills = requiredSkills,
            niceToHaveSkills = niceToHaveSkills,
            languages = languages,
            applyMethod = applyMethod,
            publishedDate = publishedDate,
            expiredDate = expiredDate
        )
    }

    private fun extractCities(o: JsonNode): List<String> {
        val multi = o.path("multilocation")
        val fromMulti = if (multi.isArray) {
            multi.mapNotNull { it.path("city").asText(null)?.trim() }
                .filter { it.isNotBlank() }
                .distinct()
        } else emptyList()

        if (fromMulti.isNotEmpty()) return fromMulti

        val single = o.path("city").asText("").trim()
        return if (single.isNotBlank()) listOf(single) else emptyList()
    }

    private fun extractSalaries(o: JsonNode): List<Salary>? {
        val emp = o.path("employmentTypes")
        if (!emp.isArray || emp.isEmpty) return null

        val salaries = emp.mapNotNull { e ->
            val fromNode = e.get("from")
            val toNode = e.get("to")

            val hasFrom = fromNode != null && !fromNode.isNull
            val hasTo = toNode != null && !toNode.isNull
            if (!hasFrom && !hasTo) return@mapNotNull null

            val from = if (hasFrom) fromNode.asText() else ""
            val to = if (hasTo) toNode.asText() else ""
            val unit = e.path("unit").asText("")
            val contractType = contractTypeToEnumOrNull(e.path("type").asText("").trim())

            Salary(
                salaryFrom = from,
                salaryTo = to,
                salaryUnit = unit,
                contractType = contractType
            )
        }.distinctBy { "${it.salaryFrom}|${it.salaryTo}|${it.salaryUnit}" }

        return salaries.ifEmpty { null }
    }

    private fun extractContractTypes(o: JsonNode): List<ContractType> {
        val emp = o.path("employmentTypes")
        if (!emp.isArray || emp.isEmpty) return emptyList()

        return emp.mapNotNull { e ->
            val t = e.path("type").asText("").trim()
            contractTypeToEnumOrNull(t)
        }.distinct()
    }

    private fun extractLanguages(o: JsonNode): Map<String, String>? {
        val langs = o.path("languages")
        if (!langs.isArray || langs.isEmpty) return null

        val map = linkedMapOf<String, String>()
        langs.forEach { l ->
            val code = l.path("code").asText("").trim()
            val level = l.path("level").asText("").trim()
            if (code.isNotBlank() && level.isNotBlank()) map[code] = level
        }
        return map.ifEmpty { null }
    }

    private fun parseLocalDateTime(iso: String): LocalDateTime =
        try {
            OffsetDateTime.parse(iso)
                .toLocalDateTime()
        } catch (_: DateTimeParseException) {
            try {
                LocalDateTime.parse(iso)
            } catch (_: Exception) {
                LocalDateTime.MIN
            }
        }

    private fun workplaceTypeToEnum(v: String): WorkingMode =
        WorkingMode.entries.firstOrNull { it.apiValue.equals(v, ignoreCase = true) } ?: WorkingMode.UNKNOWN

    private fun workingTimeToEnum(v: String): WorkType =
        WorkType.entries.firstOrNull { it.apiValue.equals(v, ignoreCase = true) } ?: WorkType.UNKNOWN

    private fun experienceToEnum(v: String): Experience =
        Experience.entries.firstOrNull { it.apiValue.equals(v, ignoreCase = true) } ?: Experience.UNKNOWN

    private fun applyMethodToEnum(v: String): ApplyMethod =
        ApplyMethod.entries.firstOrNull { it.apiValue.equals(v, ignoreCase = true) } ?: ApplyMethod.UNKNOWN

    private fun contractTypeToEnumOrNull(v: String): ContractType =
        ContractType.entries.firstOrNull { it.apiValue.equals(v, ignoreCase = true) } ?: ContractType.UNKNOWN
}