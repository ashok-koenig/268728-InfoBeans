package com.example.catalogapi.model

import java.math.BigDecimal

data class PriceV2(
    val amount: BigDecimal,
    val currency: String
)
