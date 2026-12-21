package data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import models.Operation

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "budget.db", null, 1) {
    
    override fun onCreate(db: SQLiteDatabase) {
        // Создаем таблицу операций
        db.execSQL("""
            CREATE TABLE operations (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                type TEXT, 
                amount REAL, 
                category_id INTEGER, 
                date TEXT
            )
        """)
        // Создаем таблицу лимитов
        db.execSQL("""
            CREATE TABLE limits (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                category_id INTEGER, 
                amount REAL, 
                period TEXT
            )
        """)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS operations")
        db.execSQL("DROP TABLE IF EXISTS limits")
        onCreate(db)
    }
}