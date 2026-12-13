package com.example.a4_lab

import android.app.Application
import com.example.a4_lab.data.database.AppDatabase
import com.example.a4_lab.data.repository.TaskRepository

class TaskApplication : Application() {
    val repository by lazy { TaskRepository(AppDatabase.getDatabase(this).taskDao()) }
}