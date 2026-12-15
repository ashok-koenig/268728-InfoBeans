package com.example.catalogapi.config

import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import org.springdoc.core.models.GroupedOpenApi
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import java.lang.reflect.Method


@Configuration
class OpenApiConfig {

    @Bean
    fun catalogApi(): OpenAPI = OpenAPI().info(
        Info()
            .title("Learnly Catalog API")
            .version("2.0")
            .description("The courses of the Learnly catalogue, in two versions")
    )

    @Bean
    fun version1(): GroupedOpenApi = GroupedOpenApi.builder().group("v1").pathsToMatch("/api/**")
        .addOpenApiMethodFilter { method -> hasVersion(method, "1.0") }.build()

    @Bean
    fun version2(): GroupedOpenApi = GroupedOpenApi.builder().group("v2").pathsToMatch("/api/**")
        .addOpenApiMethodFilter { method -> hasVersion(method, "2.0") }.build()

    private fun hasVersion(method: Method, version: String): Boolean {
        val get = method.getAnnotation(GetMapping::class.java)
        val post = method.getAnnotation(PostMapping::class.java)
        return (get != null && get.version == version) || (post != null && post.version == version)
    }
}