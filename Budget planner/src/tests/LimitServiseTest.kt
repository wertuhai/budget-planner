package tests

import logic.LimitService
import models.Limit
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LimitServiceTest {
    private val limit = Limit(1, 1, 10000.0, "month")
    private val service = LimitService(limit)

    @Test
    fun testExpenseLessThanLimit() {
        // Расход меньше лимита - превышения нет
        assertFalse(service.checkExceeded(9500.0)) 
    }

    @Test
    fun testExpenseEqualsLimit() {
        // ВНИМАНИЕ: Это тест на баг (BUG-01). Расход равен лимиту - превышения нет.
        assertFalse(service.checkExceeded(10000.0)) 
    }

    @Test
    fun testExpenseGreaterThanLimit() {
        // Расход больше лимита - превышение есть
        assertTrue(service.checkExceeded(11000.0)) 
    }
}