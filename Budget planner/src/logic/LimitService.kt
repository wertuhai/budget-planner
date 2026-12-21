package logic
import models.Limit

class LimitService(private val limit: Limit) {
    // Вычисления: проверка превышения
    fun checkExceeded(totalExpenses: Double): Boolean {
        // Важно: строго больше, чтобы не было ложного срабатывания (баг из Дня 7)
        return totalExpenses > limit.amount 
    }

    // Вычисления: остаток
    fun getRemaining(totalExpenses: Double): Double {
        return limit.amount - totalExpenses
    }
}