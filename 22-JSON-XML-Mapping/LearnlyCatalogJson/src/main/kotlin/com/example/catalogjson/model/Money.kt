package com.example.catalogjson.model

import com.fasterxml.jackson.annotation.JsonFormat
import java.math.BigDecimal

data class Money(@get:JsonFormat(shape = JsonFormat.Shape.STRING) val amount: BigDecimal, val currency: String)
