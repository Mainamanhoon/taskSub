package com.psyfen.taskapp21.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.psyfen.taskapp21.data.model.Task


@Composable
fun HomeScreen( viewModel: HomeViewModel ){

   val listTasks = viewModel.taskState.collectAsState()
    var newTaskText by remember { mutableStateOf("") }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
         OutlinedTextField(
            value = newTaskText,
            onValueChange = { newTaskText = it },
            label = { Text("Add new task") },
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                IconButton(onClick = {
                    if (newTaskText.isNotEmpty()) {
                        viewModel.addTask(
                            Task(
                                title = newTaskText,
                                isCompleted = false,
                                createdAt = System.currentTimeMillis(),
                                id = 0
                            )
                        )
                        newTaskText = ""
                    }
                }) {
                    Icon(Icons.Default.Add, "Add task")
                }
            }
        )


    
        Box( modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)){

            LazyColumn {
                items(listTasks.value) { it ->
                    TaskItem(
                        item = it,
                        onToggleComplete = { viewModel.completeTask(it) },
                        onDelete = { viewModel.deleteTask(it) }
                    )
                }
            }
        }
    }
}


@Composable
fun TaskItem(item : Task,
             onToggleComplete:()->Unit,
             onDelete: () ->Unit){


    Card (modifier = Modifier.fillMaxWidth()){

        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = item.isCompleted,
                onCheckedChange = { onToggleComplete() },
            )

            Column(){
                Text(text = item.title,
                    textDecoration = if (item.isCompleted) TextDecoration.LineThrough else null,
                )

            }

            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Delete Task",
                )
            }



        }

    }
    Spacer(modifier = Modifier.height(8.dp))
}