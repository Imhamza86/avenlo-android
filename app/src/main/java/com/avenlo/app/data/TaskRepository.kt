package com.avenlo.app.data

import com.avenlo.app.domain.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate

interface TaskRepository {
    fun observeTasks(date: LocalDate): Flow<List<Task>>
    suspend fun addTask(title: String, detail: String?, date: LocalDate)
    suspend fun updateTask(task: Task)
    suspend fun setCompleted(id: Long, completed: Boolean)
}

class DefaultTaskRepository(private val dao: TaskDao) : TaskRepository {
    override fun observeTasks(date: LocalDate): Flow<List<Task>> =
        dao.observeForDate(date.toString()).map { rows -> rows.map(TaskEntity::toDomain) }

    override suspend fun addTask(title: String, detail: String?, date: LocalDate) {
        val now = System.currentTimeMillis()
        dao.insert(TaskEntity(title = title, detail = detail?.trim()?.takeIf(String::isNotEmpty),
            plannedDate = date.toString(), createdAt = now, updatedAt = now))
    }
    override suspend fun updateTask(task: Task) {
        dao.update(task.copy(updatedAt = System.currentTimeMillis()).toEntity())
    }
    override suspend fun setCompleted(id: Long, completed: Boolean) {
        dao.setCompleted(id, completed, System.currentTimeMillis())
    }
}