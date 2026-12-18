package com.example.enrollment

import com.example.enrollment.domain.Course
import com.example.enrollment.domain.CourseRepository
import com.example.enrollment.domain.Enrollment
import com.example.enrollment.domain.EnrollmentRepository
import com.example.enrollment.domain.Notifier
import com.example.enrollment.domain.PaymentGateway
import com.example.enrollment.domain.PaymentResult
import com.example.enrollment.exception.NotificationException
import java.math.BigDecimal

class FakeCourses(
    vararg courses: Course,
) : CourseRepository {
    private val byId = courses.associateBy { it.id }

    override fun findById(id: Long): Course? = byId[id]
}

class FakeEnrollments : EnrollmentRepository {
    private val saved = mutableListOf<Enrollment>()
    private var nextId = 1L

    override fun save(enrollment: Enrollment): Enrollment = enrollment.copy(id = nextId++).also { saved.add(it) }

    override fun countByCourse(courseId: Long): Int = saved.count { it.courseId == courseId }

    override fun exists(
        courseId: Long,
        studentEmail: String,
    ): Boolean = saved.any { it.courseId == courseId && it.studentEmail == studentEmail }

    override fun findById(id: Long): Enrollment? = saved.firstOrNull { it.id == id }

    override fun delete(id: Long) {
        saved.removeIf { it.id == id }
    }

    fun all(): List<Enrollment> = saved.toList()
}

class FakePayments : PaymentGateway {
    var approveCharges = true
    var approveRefunds = true
    val charges = mutableListOf<BigDecimal>()
    val refunds = mutableListOf<BigDecimal>()

    override fun charge(
        studentEmail: String,
        amount: BigDecimal,
    ): PaymentResult {
        charges.add(amount)
        return PaymentResult(approveCharges, if (approveCharges) "PAY" else null)
    }

    override fun refund(
        studentEmail: String,
        amount: BigDecimal,
    ): PaymentResult {
        refunds.add(amount)
        return PaymentResult(approveRefunds, if (approveRefunds) "REF" else null)
    }
}

class RecordingNotifier : Notifier {
    var failing = false
    val receipts = mutableListOf<String>()
    val cancellations = mutableListOf<String>()

    override fun sendReceipt(
        studentEmail: String,
        courseTitle: String,
        amount: BigDecimal,
    ) {
        if (failing) throw NotificationException("mail server down")
        receipts.add("$studentEmail:$courseTitle:$amount")
    }

    override fun sendCancellation(
        studentEmail: String,
        courseTitle: String,
        refund: BigDecimal,
    ) {
        if (failing) throw NotificationException("mail server down")
        cancellations.add("$studentEmail:$courseTitle:$refund")
    }
}
