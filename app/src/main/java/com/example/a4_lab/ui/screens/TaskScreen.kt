package com.example.a4_lab.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a4_lab.TaskApplication
import com.example.a4_lab.data.database.Task

@Composable
fun TaskRoute() {
    val app = LocalContext.current.applicationContext as TaskApplication
    val vm: TaskViewModel = viewModel(factory = remember { TaskViewModel.factory(app.repository) })
    val tasks by vm.tasks.collectAsStateWithLifecycle(initialValue = emptyList())
    TaskScreen(tasks, vm::add, vm::toggle, vm::delete)
}

@Composable
fun TaskScreen(
    tasks: List<Task>,
    onAdd: (String) -> Unit,
    onToggle: (Task) -> Unit,
    onDelete: (Task) -> Unit
) {
    var text by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = text, onValueChange = { text = it },
                modifier = Modifier.weight(1f), label = { Text("Новая задача") }
            )
            Spacer(Modifier.width(8.dp))
            Button(onClick = {
                if (text.isNotBlank()) { onAdd(text.trim()); text = "" }
            }) { Text("Добавить") }
        }
        LazyColumn {
            items(tasks, key = { it.id }) { task ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = task.isDone, onCheckedChange = { onToggle(task) })
                    Text(task.title, Modifier.weight(1f))
                    IconButton(onClick = { onDelete(task) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Удалить")
                    }
                }
            }
        }
    }
}