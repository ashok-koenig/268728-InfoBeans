package com.example.catalogapi

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class CatalogApiApp

fun main(args: Array<String>) {
    runApplication<CatalogApiApp>(*args)
}
