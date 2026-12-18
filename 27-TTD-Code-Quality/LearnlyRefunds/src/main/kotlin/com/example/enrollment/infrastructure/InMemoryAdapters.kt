package com.example.enrollment.infrastructure

import com.example.enrollment.domain.Course
import com.example.enrollment.domain.CourseRepository
import com.example.enrollment.domain.Enrollment
import com.example.enrollment.domain.EnrollmentRepository
import com.example.enrollment.domain.PaymentGateway
import com.example.enrollment.domain.PaymentResult
import org.springframework.stereotype.Component
import java.math.BigDecimal
import java.time.LocalDate
import java.util.concurrent.CopyOnWriteArrayList

// Three courses that start 30, 3 and 0 days from today, so every refund tier can be tried by hand.
@Component
class InMemoryCourseRepository : CourseRepository {
    private val today = LocalDate.now()
    private val courses = listOf(
        Course(1L, "Spring Boot Essentials", today.plusDays(30)),
        Course(2L, "SQL for Beginners", today.plusDays(3)),
        Course(3L, "Git in a Day", today)
    )

    override fun findById(id: Long): Course? = courses.firstOrNull { it.id == id }
}

@Component
class InMemoryEnrollmentRepository : EnrollmentRepository {
    private val saved = CopyOnWriteArrayList(
        listOf(
            Enrollment(1L, 1L, "asha@mail.example", BigDecimal("499.00")),
            Enrollment(2L, 2L, "ravi@mail.example", BigDecimal("299.00")),
            Enrollment(3L, 3L, "meena@mail.example", BigDecimal("199.00"))
        )
    )

    override fun findById(id: Long): Enrollment? = saved.firstOrNull { it.id == id }

    override fun delete(id: Long) {
        saved.removeIf { it.id == id }
    }
}

// A pretend payment provider: it declines every refund to an address that ends in @declined.example.
@Component
class FakePaymentGateway : PaymentGateway {
    override fun refund(studentEmail: String, amount: BigDecimal): PaymentResult =
        PaymentResult(!studentEmail.endsWith("@declined.example"))
}
