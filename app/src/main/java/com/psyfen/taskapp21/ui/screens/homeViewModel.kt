package com.psyfen.taskapp21.ui.screens

import androidx.lifecycle.ViewModel
import com.psyfen.taskapp21.data.model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class HomeViewModel : ViewModel() {
    var _taskState = MutableStateFlow<List<Task>> (emptyList())
    val taskState : StateFlow<List<Task>> = _taskState

    init {
        // Optional: Add some sample initial tasks
        val initialTasks = ArrayList<Task>()
        initialTasks.add(Task(1, "Complete project work", false, System.currentTimeMillis()))
        initialTasks.add(Task(2, "Buy groceries", false, System.currentTimeMillis()))
        _taskState.value = initialTasks
    }

    fun addTask(task: Task) {
        val newList = _taskState.value.toMutableList()
         val taskWithId = if (task.id == 0) {
            task.copy(id = (newList.maxOfOrNull { it.id } ?: 0) + 1)
        } else {
            task
        }
        newList.add(taskWithId)
        _taskState.value = newList

         println("Task added: ${taskWithId.title}, List size: ${_taskState.value.size}")
    }

    fun deleteTask(temp:Task){
        _taskState.update { currentList ->
            currentList.filter { it.id != temp.id }
        }
    }

    fun completeTask(completedTask:Task){
        _taskState.update { currentList ->
            currentList.map { task ->
                if (task.id == completedTask.id) {
                    task.copy(isCompleted = !task.isCompleted)
                } else {
                    task
                }
            }
        }
    }
            
}
