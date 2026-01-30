package com.example.studentapp

import android.database.Cursor
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.ArrayList

class MainActivity : AppCompatActivity() {
    private lateinit var etId: EditText
    private lateinit var etName: EditText
    private lateinit var etAge: EditText
    private lateinit var etCourse: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnUpdate: Button
    private lateinit var btnDelete: Button
    private lateinit var btnView: Button
    private lateinit var listView: ListView
    private lateinit var db: DBHelper

    private lateinit var studentList: ArrayList<String>
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etId = findViewById(R.id.etId)
        etName = findViewById(R.id.etName)
        etAge = findViewById(R.id.etAge)
        etCourse = findViewById(R.id.etCourse)

        btnAdd = findViewById(R.id.btnAdd)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnDelete = findViewById(R.id.btnDelete)
        btnView = findViewById(R.id.btnView)

        listView = findViewById(R.id.listView)

        db = DBHelper(this)
        studentList = ArrayList()

        btnAdd.setOnClickListener {
            val name = etName.text.toString()
            val age = etAge.text.toString()
            val course = etCourse.text.toString()
            
            if (name.isEmpty() || age.isEmpty() || course.isEmpty()) {
                toast("Please enter all fields")
                return@setOnClickListener
            }

            val result = db.insertStudent(name, age, course)
            toast(if (result) "Student Added" else "Error Adding Student")
        }

        btnView.setOnClickListener { loadStudents() }

        btnUpdate.setOnClickListener {
            val id = etId.text.toString()
            val name = etName.text.toString()
            val age = etAge.text.toString()
            val course = etCourse.text.toString()

            if (id.isEmpty()) {
                toast("Please enter ID to update")
                return@setOnClickListener
            }

            val result = db.updateStudent(id, name, age, course)
            toast(if (result) "Student Updated" else "Error Updating (ID might not exist)")
        }

        btnDelete.setOnClickListener {
            val id = etId.text.toString()
            if (id.isEmpty()) {
                toast("Please enter ID to delete")
                return@setOnClickListener
            }
            val result = db.deleteStudent(id)
            toast(if (result) "Student Deleted" else "Error Deleting (ID might not exist)")
        }
    }

    private fun loadStudents() {
        studentList.clear()
        val cursor: Cursor = db.getStudents()
        if (cursor.count == 0) {
            toast("No students found")
        } else {
            while (cursor.moveToNext()) {
                studentList.add(
                    "ID: ${cursor.getString(0)}\n" +
                    "Name: ${cursor.getString(1)}\n" +
                    "Age: ${cursor.getString(2)}\n" +
                    "Course: ${cursor.getString(3)}"
                )
            }
        }
        cursor.close()
        
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, studentList)
        listView.adapter = adapter
    }

    private fun toast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
