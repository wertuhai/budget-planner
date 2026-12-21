package ui

import data.OperationRepository
import data.DatabaseHelper
import logic.LimitService
import models.Operation
import models.Limit

class MainScreen(context: android.content.Context) {
    private val dbHelper = DatabaseHelper(context)
    private val repository = OperationRepository(dbHelper.readableDatabase)

    fun loadOperations() {
        val operations = repository.loadAll()
        if (operations.isEmpty()) {
            println("Операций пока нет. Нажмите +, чтобы добавить")
        } else {
            operations.forEach { println("${it.type}: ${it.amount} руб. от ${it.date}") }
        }
    }

    fun onSaveClicked(newOp: Operation, limitAmount: Double) {
        if (!newOp.validate()) {
            println("Ошибка: Введите сумму больше 0 и выберите категорию")
            return
        }
        repository.save(newOp)

        if (newOp.type == "expense") {
            val limitService = LimitService(Limit(1, 1, limitAmount))
            if (limitService.checkExceeded(newOp.amount)) {
                println("Внимание: Лимит по категории превышен!")
            }
        }
    }
}