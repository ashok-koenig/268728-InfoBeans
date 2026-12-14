package com.example.catalogapi.config

import org.springframework.context.annotation.Configuration
import org.springframework.http.MediaType
import org.springframework.web.accept.StandardApiVersionDeprecationHandler
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer
import java.net.URI
import java.time.ZoneId
import java.time.ZonedDateTime

@Configuration
class ApiVersionConfig: WebMvcConfigurer {
    override fun configureApiVersioning(configurer: ApiVersionConfigurer) {
        val handler = StandardApiVersionDeprecationHandler()
        handler.configureVersion("1.0")
            .setDeprecationDate(ZonedDateTime.of(2026,11, 1,0,0,0,0, ZoneId.of("UTC")))
            .setDeprecationLink(URI.create("https://learnly.example/docs/api-v2"), MediaType.TEXT_HTML)
            .setSunsetDate(ZonedDateTime.of(2027, 6, 30, 0, 0, 0, 0, ZoneId.of("UTC")))
            .setSunsetLink(URI.create("https://learnly.example/docs/sunset"), MediaType.TEXT_HTML)
        configurer.setDeprecationHandler(handler)
    }
}