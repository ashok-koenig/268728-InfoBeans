package com.example.catalogjson.json

import com.example.catalogjson.model.Money
import org.springframework.boot.jackson.JacksonComponent
import tools.jackson.core.JsonParser
import tools.jackson.databind.DeserializationContext
import tools.jackson.databind.ValueDeserializer
import java.math.BigDecimal

@JacksonComponent
class MoneyDeserializer: ValueDeserializer<Money>() {
    override fun deserialize(
        p: JsonParser,
        ctxt: DeserializationContext
    ): Money {
        val parts = p.string.trim().split(" ")
        return Money(BigDecimal(parts[1]), parts[0])
    }
}