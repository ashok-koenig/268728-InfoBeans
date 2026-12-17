package com.example.enrollment.domain

/** Keeps the first letter and the domain: asha@mail.example becomes a***@mail.example. */
fun maskEmail(email: String): String {
    val at = email.indexOf('@')
    return if (at <= 0) "***" else email.take(1) + "***" + email.substring(at)
}
