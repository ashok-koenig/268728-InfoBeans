package com.example.catalogapi.model

data class PageV2<T>(val items: List<T>, val page: Int, val size: Int, val total: Long)