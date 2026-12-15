package com.example.enrollment

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance
import kotlin.test.assertEquals

class PerMethodLifecycleTest {
    private var calls = 0

    @Test
    fun `first test gets a fresh instance`() {
        calls++
        assertEquals(1, calls)
    }

    @Test
    fun `second test gets another fresh instance`() {
        calls++
        assertEquals(1, calls)
    }
}

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class PerClassLifecycleTest {
    private var calls = 0

    @Test
    fun `tests share one instance`() {
        calls++
        assertEquals(1, calls)
    }

    @Test
    fun `tests share one instance 2`() {
        calls++
        assertEquals(2, calls)
    }
}
