package data

import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase
import models.Operation

class OperationRepository(private val db: SQLiteDatabase) {

    fun save(op: Operation) {
        val values = ContentValues().apply {
            put("type", op.type)
            put("amount", op.amount)
            put("category_id", op.categoryId)
            put("date", op.date)
        }
        db.insert("operations", null, values)
    }

    fun loadAll(): List<Operation> {
        val result = mutableListOf<Operation>()
        val cursor = db.rawQuery("SELECT * FROM operations", null)
        while (cursor.moveToNext()) {
            result.add(Operation(
                cursor.getInt(0), 
                cursor.getString(1),
                cursor.getDouble(2), 
                cursor.getInt(3), 
                cursor.getString(4)
            ))
        }
        cursor.close()
        return result
    }

    fun delete(id: Int) {
        db.delete("operations", "id = ?", arrayOf(id.toString()))
    }
}