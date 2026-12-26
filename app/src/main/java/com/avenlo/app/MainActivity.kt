package com.avenlo.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.avenlo.app.data.AvenloDatabase
import com.avenlo.app.data.DefaultTaskRepository
import com.avenlo.app.feature.tasks.TasksViewModel
import com.avenlo.app.ui.AvenloApp
import com.avenlo.app.ui.theme.AvenloTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database = Room.databaseBuilder(applicationContext, AvenloDatabase::class.java, "avenlo.db").build()
        val factory = TasksViewModel.Factory(DefaultTaskRepository(database.taskDao()))
        setContent {
            AvenloTheme {
                val vm: TasksViewModel = viewModel(factory = factory)
                AvenloApp(vm)
            }
        }
    }
}