package logic
import models.Operation

class ReportService {
    // Фильтрация и вычисления за период
    fun getTotalExpensesByPeriod(operations: List<Operation>, from: String, to: String): Double {
        return operations
            .filter { it.type == "expense" && it.date >= from && it.date <= to }
            .sumOf { it.amount }
    }
}