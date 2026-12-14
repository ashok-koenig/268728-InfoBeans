package com.example.catalogjson.model

import com.example.catalogjson.json.MoneyDeserializer
import com.example.catalogjson.json.MoneySerializer
import com.fasterxml.jackson.annotation.JsonFormat
import tools.jackson.databind.annotation.JsonDeserialize
import tools.jackson.databind.annotation.JsonSerialize
import java.math.BigDecimal

//@JsonSerialize(using = MoneySerializer::class)
//@JsonDeserialize(using = MoneyDeserializer::class)
data class Money(val amount: BigDecimal, val currency: String)
