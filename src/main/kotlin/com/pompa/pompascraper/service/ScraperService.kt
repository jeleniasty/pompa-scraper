package com.pompa.pompascraper.service

import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.node.ArrayNode
import com.pompa.pompascraper.model.JustJoinITFilters
import com.pompa.pompascraper.model.JustJoinITOfferDTO
import com.pompa.pompascraper.model.mapper.JustJoinITMapper
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.http.HttpEntity
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpMethod
import org.springframework.stereotype.Service
import org.springframework.web.client.RestTemplate
import org.springframework.web.client.exchange
import java.net.URI
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.time.LocalDateTime

@Service
class ScraperService(
    private val restTemplate: RestTemplate = RestTemplate(),
    private val objectMapper: ObjectMapper = ObjectMapper()
) {

    private final val logger = KotlinLogging.logger {}

    companion object {
        const val BASE_URL = "https://api.justjoin.it/v2/user-panel/offers/by-cursor"
    }

    fun fetchAllOffers(filters: JustJoinITFilters): List<JustJoinITOfferDTO>? {

        logger.info { "Starting fetch all offers from JustJoinIT with filters: $filters" }

        val headers = HttpHeaders().apply {
            set(HttpHeaders.ACCEPT, "application/json")
            set(HttpHeaders.USER_AGENT, "Mozilla/5.0")
        }
        val entity = HttpEntity<Void>(headers)
        val allOffers: ArrayNode = objectMapper.createArrayNode()

        var from = 0
        var itemsCount = 100
        var totalOffersCount: Int? = null

        while (allOffers.size() <= (totalOffersCount ?: 0)) {
            val url = buildOffersUrl(filters, from, itemsCount)

            val response = restTemplate.exchange<String>(url, HttpMethod.GET, entity)

            if (response.body == null) {
                logger.warn { "Response body from server is null." }
                break
            }

            val root = objectMapper.readTree(response.body)

            val meta = root.path("meta")
            if (totalOffersCount == null) {
                totalOffersCount = meta.path("totalItems").asInt(-1)
            }

            val dataNode = root.path("data")
            if (!dataNode.isArray || dataNode.isEmpty) {
                logger.warn { "Data in response body is empty." }
                break
            }
            dataNode.forEach {
                allOffers.add(it)
            }

            val nextCursorNode = root.path("meta").path("next").path("cursor")
            if (nextCursorNode.isMissingNode || nextCursorNode.isNull) break

            from = nextCursorNode.asInt()
            itemsCount = root.path("meta").path("next").path("itemsCount").asInt(itemsCount)
        }

        logger.info { "Total offers count: ${allOffers.size()}" }
        val dtos = JustJoinITMapper.mapOffers(allOffers)
        return filters.lastScrapedTime?.let { filterPublishedSince(dtos, it) } ?: dtos
    }

    private fun filterPublishedSince(
        offers: List<JustJoinITOfferDTO>,
        since: LocalDateTime
    ): List<JustJoinITOfferDTO> =
        offers.filter { !it.publishedDate.isBefore(since) }

    private fun buildOffersUrl(
        filters: JustJoinITFilters,
        from: Int,
        itemsCount: Int,
        currency: String = "pln",
        sortBy: String = "published",
        orderBy: String = "DESC"
    ): URI {
        val params = LinkedHashMap<String, MutableList<String>>()

        fun addParam(key: String, value: String) {
            params.getOrPut(key) { mutableListOf() }.add(value)
        }

        addParam("categories[]", filters.tech.id.toString())
        addParam(
            "cityRadiusKm",
            (((filters.cityRadiusKm ?: 30).takeIf { it > 0 }) ?: 30).toString()
        )
        addParam("currency", currency)
        addParam("from", from.toString())
        addParam("itemsCount", itemsCount.toString())
        addParam("orderBy", orderBy)
        addParam("sortBy", sortBy)

        if (filters.onlyWithSalary == true) {
            addParam("withSalary", "true")
        }

        filters.city?.takeIf { it.isNotBlank() }?.let { addParam("city", it) }

        filters.remoteWorkOptions.orEmpty()
            .map { it.apiValue }
            .distinct()
            .forEach { addParam("remoteWorkOptions[]", it) }

        filters.contractTypes.orEmpty()
            .map { it.apiValue }
            .distinct()
            .forEach { addParam("employmentTypes[]", it) }

        filters.workTypes.orEmpty()
            .map { it.apiValue }
            .distinct()
            .forEach { addParam("workingTimes[]", it) }

        filters.experienceLevels.orEmpty()
            .map { it.apiValue }
            .distinct()
            .forEach { addParam("experienceLevels[]", it) }

        val query = params.flatMap { (k, values) ->
            values.map { v -> "${encoder(k)}=${encoder(v)}" }
        }.joinToString("&")

        return URI.create("$BASE_URL?$query")
    }

    private fun encoder(s: String): String =
        URLEncoder.encode(s, StandardCharsets.UTF_8)
}