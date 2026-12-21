package data

import models.Operation
import java.io.File
import java.io.IOException

object ReportExporter {
    fun exportToCsv(operations: List<Operation>, path: String): Boolean {
        return try {
            val file = File(path)
            // Обработка ошибки: нет прав на запись
            if (!file.parentFile.canWrite()) {
                return false 
            }
            file.bufferedWriter().use { writer ->
                writer.write("id,type,amount,category,date\n")
                operations.forEach {
                    writer.write("${it.id},${it.type},${it.amount},${it.categoryId},${it.date}\n")
                }
            }
            true
        } catch (e: IOException) {
            // Обработка ошибки: ошибка ввода-вывода
            false
        }
    }
}