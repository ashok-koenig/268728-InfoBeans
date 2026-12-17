package com.example.enrollment.infrastructure

import com.example.enrollment.domain.PaymentGateway
import org.springframework.stereotype.Component
import java.math.BigDecimal

@Component
class FakePaymentGateway : PaymentGateway {
    override fun charge(studentEmail: String, amount: BigDecimal): Boolean = !studentEmail.endsWith("@declined.example")
}
