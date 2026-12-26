package com.avenlo.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.avenlo.app.domain.Task

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val detail: String?,
    val plannedDate: String,
    val isCompleted: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long
)

fun TaskEntity.toDomain() = Task(id, title, detail, plannedDate, isCompleted, createdAt, updatedAt)
fun Task.toEntity() = TaskEntity(id, title, detail, plannedDate, isCompleted, createdAt, updatedAt)