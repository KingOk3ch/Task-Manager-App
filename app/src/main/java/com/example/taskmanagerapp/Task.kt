package com.example.taskmanagerapp

// simple data model for the tasks
data class Task(
    var id: Int = 0,
    var title: String,
    var description: String
)