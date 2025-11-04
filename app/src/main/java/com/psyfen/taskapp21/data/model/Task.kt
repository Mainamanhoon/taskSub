package com.psyfen.taskapp21.data.model

data class Task (
    var id : Int,
    var title : String,
    var isCompleted : Boolean,
    var createdAt : Long
)