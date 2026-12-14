package com.example.catalogjson.json

import com.example.catalogjson.model.Money
import tools.jackson.core.JsonGenerator
import tools.jackson.databind.SerializationContext
import tools.jackson.databind.ValueSerializer

class MoneySerializer : ValueSerializer<Money>() {
    override fun serialize(
        value: Money,
        gen: JsonGenerator,
        ctxt: SerializationContext
    ) {
        gen.writeString("${value.currency} ${value.amount.toPlainString()}")
    }
}