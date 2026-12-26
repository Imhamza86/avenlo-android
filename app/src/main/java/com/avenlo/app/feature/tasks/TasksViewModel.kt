package com.avenlo.app.feature.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.avenlo.app.data.TaskRepository
import com.avenlo.app.domain.Task
import com.avenlo.app.domain.TaskTitleValidator
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate

class TasksViewModel(private val repository: TaskRepository) : ViewModel() {
    private val today = LocalDate.now()
    val tasks = repository.observeTasks(today).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun addTask(title: String, detail: String, onError: (String) -> Unit) {
        TaskTitleValidator.validate(title)?.let { onError(it); return }
        viewModelScope.launch { repository.addTask(TaskTitleValidator.normalize(title), detail, today) }
    }
    fun updateTask(task: Task, title: String, detail: String, onError: (String) -> Unit) {
        TaskTitleValidator.validate(title)?.let { onError(it); return }
        viewModelScope.launch {
            repository.updateTask(task.copy(title = TaskTitleValidator.normalize(title),
                detail = detail.trim().takeIf(String::isNotEmpty)))
        }
    }
    fun toggleTask(task: Task) {
        viewModelScope.launch { repository.setCompleted(task.id, !task.isCompleted) }
    }
    class Factory(private val repository: TaskRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(TasksViewModel::class.java)) return TasksViewModel(repository) as T
            throw IllegalArgumentException("Unknown ViewModel class: $modelClass")
        }
    }
}