package com.pompa.pompascraper.configuration

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class SwaggerConfig {

    @Bean
    fun swaggerConfiguration(): OpenAPI {
        return OpenAPI()
            .info(
                Info()
                    .title("PoMPA Scraper API")
                    .version("1.0.0")
                    .description("PoMPA Scraper - service for website scrapping")
            )
    }
}