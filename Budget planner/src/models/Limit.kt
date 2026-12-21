package models

data class Limit(
    val id: Int = 0,
    val categoryId: Int,
    val amount: Double,
    val period: String = "month"
)