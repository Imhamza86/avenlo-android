package com.avenlo.app.feature.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.avenlo.app.data.TaskRepository
import com.avenlo.app.domain.Task
import com.avenlo.app.domain.TaskTitleValidator
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

class TasksViewModel(private val repository: TaskRepository) : ViewModel() {
    private val today = LocalDate.now()
    private val refreshRequests = MutableStateFlow(0)
    private val _loadError = MutableStateFlow<String?>(null)
    val loadError = _loadError.asStateFlow()

    @OptIn(ExperimentalCoroutinesApi::class)
    val tasks = refreshRequests
        .flatMapLatest {
            flow {
                _loadError.value = null
                emit(null)
                emitAll(repository.observeTasks(today).map { it as List<Task>? })
            }.catch { error ->
                if (error is CancellationException) throw error
                _loadError.value = "Your tasks couldn't be loaded."
                emit(emptyList())
            }
        }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            null
        )

    fun retryLoading() {
        _loadError.value = null
        refreshRequests.update { it + 1 }
    }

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
