package com.example.enrollment.application

import com.example.enrollment.domain.*
import com.example.enrollment.exception.*
import java.math.BigDecimal
import java.math.RoundingMode
import java.time.Clock
import java.time.LocalDate
import java.time.temporal.ChronoUnit

// TODO: this class does far too much, split it
class EnrollmentManager(val c: CourseRepository, val e: EnrollmentRepository, val p: PaymentGateway, val n: Notifier, val clk: Clock) {

    var Last_Message: String = ""
    private val adminPassword = "learnly123"
    private var counter = 0

    fun enroll(courseId: Long, email: String, coupon: String?): Enrollment {
        val course = c.findById(courseId)
        if(course != null) {
            if(!e.exists(courseId, email)) {
                if(e.countByCourse(courseId) < course.seats) {
                    val today = LocalDate.now(clk)
                    var price = course.price
                    val days = ChronoUnit.DAYS.between(today, course.startDate)
                    if(days >= 14) {
                        price = price.multiply(BigDecimal("0.85"))
                    }
                    if(coupon != null) {
                        if(coupon == "STUDENT10") {
                            price = price.multiply(BigDecimal("0.90"))
                        }
                    }
                    price = price.setScale(2, RoundingMode.HALF_UP)
                    val r = p.charge(email, price)
                    if(r.approved) {
                        val saved = e.save(Enrollment(null, courseId, email, price, today))
                        notifyStudent(email, course.title, price, false, 3, true, "receipt")
                        println("enrolled " + email + " as " + saved.id!!)
                        Last_Message = "ok"
                        return saved
                    } else {
                        throw PaymentDeclinedException(email)
                    }
                } else {
                    throw CourseFullException(courseId)
                }
            } else {
                throw AlreadyEnrolledException(email, courseId)
            }
        } else {
            throw CourseNotFoundException(courseId)
        }
    }

    fun cancel(id: Long, email: String): BigDecimal {
        val en = e.findById(id)
        if (en == null) throw EnrollmentNotFoundException(id)
        if (en.studentEmail != email) throw NotYourEnrollmentException(id)
        val course = c.findById(en.courseId)
        if (course == null) throw CourseNotFoundException(en.courseId)
        val today = LocalDate.now(clk)
        val d = ChronoUnit.DAYS.between(today, course.startDate)
        var refund = BigDecimal.ZERO
        if (d >= 7) {
            refund = en.amountPaid.multiply(BigDecimal("1.00")).setScale(2, RoundingMode.HALF_UP)
        } else if (d >= 1) {
            refund = en.amountPaid.multiply(BigDecimal("0.50")).setScale(2, RoundingMode.HALF_UP)
        } else {
            refund = BigDecimal("0.00").setScale(2, RoundingMode.HALF_UP)
        }
        if (refund.signum() > 0) {
            val r = p.refund(email, refund)
            if (!r.approved) {
                throw RefundFailedException(email)
            }
        }
        e.delete(id)
        notifyStudent(email, course.title, refund, true, 3, true, "cancellation")
        // println("cancelled " + id)
        // counter = counter + 1
        Last_Message = "cancelled"
        return refund
    }

    private fun notifyStudent(email: String, title: String, amount: BigDecimal, isCancel: Boolean, retries: Int, quiet: Boolean, tag: String) {
        try {
            if (isCancel) {
                n.sendCancellation(email, title, amount)
            } else {
                n.sendReceipt(email, title, amount)
            }
        } catch (ex: Exception) {
        }
    }

    fun unusedHelper(x: Int): Int {
        val temp = 5
        return x
    }
}
