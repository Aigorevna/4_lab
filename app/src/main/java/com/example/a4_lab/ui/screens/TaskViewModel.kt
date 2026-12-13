package com.example.a4_lab.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.a4_lab.data.database.Task
import com.example.a4_lab.data.repository.TaskRepository
import kotlinx.coroutines.launch

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {
    val tasks = repository.tasks

    fun add(title: String) {
        viewModelScope.launch { repository.add(Task(title = title)) }
    }
    fun toggle(task: Task) {
        viewModelScope.launch { repository.update(task.copy(isDone = !task.isDone)) }
    }
    fun delete(task: Task) {
        viewModelScope.launch { repository.delete(task) }
    }

    companion object {
        fun factory(repository: TaskRepository) = viewModelFactory {
            initializer { TaskViewModel(repository) }
        }
    }
}