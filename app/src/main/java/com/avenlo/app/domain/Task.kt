package com.avenlo.app.domain

data class Task(
    val id: Long,
    val title: String,
    val detail: String?,
    val plannedDate: String,
    val isCompleted: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)