package models

data class Operation(
    val id: Int = 0,
    val type: String, // "income" (доход) или "expense" (расход)
    val amount: Double,
    val categoryId: Int,
    val date: String
) {
    // Валидация из ТЗ: сумма больше нуля, категория выбрана, дата есть
    fun validate(): Boolean {
        return amount > 0 && categoryId > 0 && date.isNotBlank()
    }
}