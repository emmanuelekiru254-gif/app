package com.example.studentapp

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, "StudentData", null, 1) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("create table StudentDetails(id INTEGER primary key autoincrement, name TEXT, age TEXT, course TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("drop table if exists StudentDetails")
    }

    fun insertStudent(name: String, age: String, course: String): Boolean {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put("name", name)
        contentValues.put("age", age)
        contentValues.put("course", course)
        val result = db.insert("StudentDetails", null, contentValues)
        return result != -1L
    }

    fun updateStudent(id: String, name: String, age: String, course: String): Boolean {
        val db = this.writableDatabase
        val contentValues = ContentValues()
        contentValues.put("name", name)
        contentValues.put("age", age)
        contentValues.put("course", course)
        val cursor = db.rawQuery("Select * from StudentDetails where id = ?", arrayOf(id))
        if (cursor.count > 0) {
            val result = db.update("StudentDetails", contentValues, "id=?", arrayOf(id))
            cursor.close()
            return result != -1
        }
        cursor.close()
        return false
    }

    fun deleteStudent(id: String): Boolean {
        val db = this.writableDatabase
        val cursor = db.rawQuery("Select * from StudentDetails where id = ?", arrayOf(id))
        if (cursor.count > 0) {
            val result = db.delete("StudentDetails", "id=?", arrayOf(id))
            cursor.close()
            return result != -1
        }
        cursor.close()
        return false
    }

    fun getStudents(): Cursor {
        val db = this.writableDatabase
        return db.rawQuery("Select * from StudentDetails", null)
    }
}
