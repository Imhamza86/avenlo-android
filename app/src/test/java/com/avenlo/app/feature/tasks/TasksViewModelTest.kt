package com.avenlo.app.feature.tasks

import com.avenlo.app.data.TaskRepository
import com.avenlo.app.domain.Task
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestWatcher
import org.junit.runner.Description
import java.time.LocalDate

class TasksViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    @Test
    fun addTask_normalizesTitleAndOptionalDetailBeforePersisting() =
        runTest(mainDispatcherRule.dispatcher) {
            val repository = FakeTaskRepository()
            val viewModel = TasksViewModel(repository)
            var result: Result<Unit>? = null

            viewModel.addTask("  Read   chapter 3  ", "  Note the key ideas  ") { result = it }
            advanceUntilIdle()

            assertEquals("Read chapter 3", repository.addedTitle)
            assertEquals("Note the key ideas", repository.addedDetail)
            assertEquals(LocalDate.now(), repository.addedDate)
            assertTrue(result?.isSuccess == true)
        }

    @Test
    fun addTask_rejectsBlankTitleWithoutCallingRepository() =
        runTest(mainDispatcherRule.dispatcher) {
            val repository = FakeTaskRepository()
            val viewModel = TasksViewModel(repository)
            var result: Result<Unit>? = null

            viewModel.addTask("   ", "") { result = it }
            advanceUntilIdle()

            assertEquals(0, repository.addCalls)
            assertTrue(result?.isFailure == true)
        }

    @Test
    fun updateTask_preservesIdentityDateAndCompletionState() =
        runTest(mainDispatcherRule.dispatcher) {
            val repository = FakeTaskRepository()
            val viewModel = TasksViewModel(repository)
            val original = Task(
                id = 42,
                title = "Old title",
                detail = null,
                plannedDate = "2026-12-27",
                isCompleted = true,
                createdAt = 100,
                updatedAt = 200
            )
            var result: Result<Unit>? = null

            viewModel.updateTask(original, "  New   title ", "  Keep context  ") { result = it }
            advanceUntilIdle()

            val saved = repository.updatedTask
            assertEquals(42L, saved?.id)
            assertEquals("New title", saved?.title)
            assertEquals("Keep context", saved?.detail)
            assertEquals(original.plannedDate, saved?.plannedDate)
            assertTrue(saved?.isCompleted == true)
            assertEquals(original.createdAt, saved?.createdAt)
            assertTrue((saved?.updatedAt ?: 0) >= original.updatedAt)
            assertTrue(result?.isSuccess == true)
        }

    @Test
    fun observeTasks_reportsLoadFailureAndCanRetry() =
        runTest(mainDispatcherRule.dispatcher) {
            val repository = FakeTaskRepository().apply { failObservation = true }
            val viewModel = TasksViewModel(repository)
            assertNull(viewModel.tasks.value)

            val collection = backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
                viewModel.tasks.collect { }
            }
            advanceUntilIdle()
            assertEquals("Your tasks couldn't be loaded.", viewModel.loadError.value)

            repository.failObservation = false
            viewModel.retryLoading()
            advanceUntilIdle()

            assertNull(viewModel.loadError.value)
            assertEquals(emptyList<Task>(), viewModel.tasks.value)
            collection.cancel()
        }

    @Test
    fun toggleTask_reportsRepositoryFailure() =
        runTest(mainDispatcherRule.dispatcher) {
            val repository = FakeTaskRepository().apply { failCompletion = true }
            val viewModel = TasksViewModel(repository)
            val task = Task(7, "Test", null, "2026-12-27", false, 100, 100)
            var result: Result<Unit>? = null

            viewModel.toggleTask(task) { result = it }
            advanceUntilIdle()

            assertFalse(result?.isSuccess == true)
            assertTrue(result?.isFailure == true)
        }
}

private class FakeTaskRepository : TaskRepository {
    private val records = MutableStateFlow<List<Task>>(emptyList())
    var addCalls = 0
    var addedTitle: String? = null
    var addedDetail: String? = null
    var addedDate: LocalDate? = null
    var updatedTask: Task? = null
    var failCompletion = false
    var failObservation = false

    override fun observeTasks(date: LocalDate): Flow<List<Task>> =
        if (failObservation) flow { throw IllegalStateException("Simulated database read failure") } else records

    override suspend fun addTask(title: String, detail: String?, date: LocalDate) {
        addCalls++
        addedTitle = title
        addedDetail = detail
        addedDate = date
    }

    override suspend fun updateTask(task: Task) {
        updatedTask = task
    }

    override suspend fun setCompleted(id: Long, completed: Boolean) {
        if (failCompletion) error("Simulated persistence failure")
    }
}

class MainDispatcherRule(
    val dispatcher: TestDispatcher = StandardTestDispatcher()
) : TestWatcher() {
    override fun starting(description: Description) {
        Dispatchers.setMain(dispatcher)
    }

    override fun finished(description: Description) {
        Dispatchers.resetMain()
    }
}
