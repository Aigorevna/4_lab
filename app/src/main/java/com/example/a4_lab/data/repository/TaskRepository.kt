package com.example.a4_lab.data.repository

import com.example.a4_lab.data.database.Task
import com.example.a4_lab.data.database.TaskDao

class TaskRepository(private val dao: TaskDao) {
    val tasks = dao.getAll()
    suspend fun add(task: Task) = dao.insert(task)
    suspend fun update(task: Task) = dao.update(task)
    suspend fun delete(task: Task) = dao.delete(task)
}