package com.example.catalogjson.json

import com.example.catalogjson.model.Money
import org.springframework.boot.jackson.JacksonComponent
import tools.jackson.core.JsonGenerator
import tools.jackson.databind.SerializationContext
import tools.jackson.databind.ValueSerializer

@JacksonComponent
class MoneySerializer : ValueSerializer<Money>() {
    override fun serialize(
        value: Money,
        gen: JsonGenerator,
        ctxt: SerializationContext
    ) {
        gen.writeString("${value.currency} ${value.amount.toPlainString()}")
    }
}