package com.pompa.pompascraper.controller

import com.pompa.pompascraper.model.JustJoinITFilters
import com.pompa.pompascraper.model.JustJoinITOfferDTO
import com.pompa.pompascraper.service.ScraperService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.ArraySchema
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1")
class ScraperController {

    @Autowired
    private lateinit var scraperService: ScraperService

    @Operation(
        summary = "Get all offers from JustJoinIT",
        description = "Returns all offers from JustJoinIT filtered by given filters"
    )
    @ApiResponses(
        value = [
            ApiResponse(
                responseCode = "200",
                description = "Get all offers successfully",
                content = [Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    array = ArraySchema(schema = Schema(implementation = JustJoinITOfferDTO::class))
                )]
            ),
            ApiResponse(responseCode = "400", description = "Bad request")
        ]
    )
    @PostMapping("/getAllOffers", produces = [MediaType.APPLICATION_JSON_VALUE], consumes = [MediaType.APPLICATION_JSON_VALUE])
    fun fetchAllOffers(@RequestBody filters: JustJoinITFilters): List<JustJoinITOfferDTO>? {
        return scraperService.fetchAllOffers(filters)
    }
}