package com.example.catalogapi.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration


@Configuration
class OpenApiConfig {

    @Bean
    fun catalogApi(): OpenAPI = OpenAPI().info(
        Info()
            .title("Learnly Catalog API")
            .version("2.0")
            .description("The courses of the Learnly catalogue, in two versions")
    )
}