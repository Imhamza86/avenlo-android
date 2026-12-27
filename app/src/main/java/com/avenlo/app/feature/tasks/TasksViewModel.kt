package com.avenlo.app.feature.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.avenlo.app.data.TaskRepository
import com.avenlo.app.domain.Task
import com.avenlo.app.domain.TaskTitleValidator
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.time.LocalDate

class TasksViewModel(private val repository: TaskRepository) : ViewModel() {
    private val today = LocalDate.now()

    val tasks = repository.observeTasks(today)
        .map { it as List<Task>? }
        .stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        emptyList()
    )

    fun addTask(
        title: String,
        detail: String,
        onResult: (Result<Unit>) -> Unit = {}
    ) {
        TaskTitleValidator.validate(title)?.let {
            onResult(Result.failure(IllegalArgumentException(it)))
            return
        }

        viewModelScope.launch {
            try {
                repository.addTask(
                    TaskTitleValidator.normalize(title),
                    detail.trim().takeIf(String::isNotEmpty),
                    today
                )
                onResult(Result.success(Unit))
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                onResult(Result.failure(error))
            }
        }
    }

    fun updateTask(
        task: Task,
        title: String,
        detail: String,
        onResult: (Result<Unit>) -> Unit = {}
    ) {
        TaskTitleValidator.validate(title)?.let {
            onResult(Result.failure(IllegalArgumentException(it)))
            return
        }

        viewModelScope.launch {
            try {
                repository.updateTask(
                    task.copy(
                        title = TaskTitleValidator.normalize(title),
                        detail = detail.trim().takeIf(String::isNotEmpty)
                    )
                )
                onResult(Result.success(Unit))
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                onResult(Result.failure(error))
            }
        }
    }

    fun toggleTask(task: Task, onResult: (Result<Unit>) -> Unit = {}) {
        viewModelScope.launch {
            try {
                repository.setCompleted(task.id, !task.isCompleted)
                onResult(Result.success(Unit))
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                onResult(Result.failure(error))
            }
        }
    }

    class Factory(private val repository: TaskRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(TasksViewModel::class.java)) {
                return TasksViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: $modelClass")
        }
    }
}
