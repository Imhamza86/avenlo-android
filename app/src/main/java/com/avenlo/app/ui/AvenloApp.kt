package com.avenlo.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.avenlo.app.domain.Task
import com.avenlo.app.domain.TaskTitleValidator
import com.avenlo.app.feature.tasks.TasksViewModel
import com.avenlo.app.ui.components.GlassSurface
import com.avenlo.app.ui.components.LocalAvenloHazeState
import com.avenlo.app.ui.theme.*
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.glass.GlassStyle
import dev.chrisbanes.haze.glass.hazeGlass
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

private enum class Destination(val label: String) {
    TODAY("Today"), PLANNER("Planner"), INSIGHTS("Insights"), LIBRARY("Library")
}

@Composable
fun AvenloApp(viewModel: TasksViewModel) {
    val tasks by viewModel.tasks.collectAsState()
    var destination by remember { mutableStateOf(Destination.TODAY) }
    var editing by remember { mutableStateOf<Task?>(null) }
    var showEditor by remember { mutableStateOf(false) }
    val hazeState = rememberHazeState()

    CompositionLocalProvider(LocalAvenloHazeState provides hazeState) {
    Box(Modifier.fillMaxSize()) {
        Box(Modifier.fillMaxSize().hazeSource(hazeState).background(Brush.linearGradient(listOf(Color(0xFF090D15), Color(0xFF141A28), Color(0xFF0B1119))))) {
        Box(Modifier.size(290.dp).align(Alignment.TopEnd).offset(x = 100.dp, y = (-65).dp)
            .blur(100.dp).background(Color(0x665E4CA5), CircleShape))
        Box(Modifier.size(220.dp).align(Alignment.BottomStart).offset(x = (-80).dp, y = 80.dp)
            .blur(90.dp).background(Color(0x3346AFA5), CircleShape))
        }
        Scaffold(
            containerColor = Color.Transparent,
            floatingActionButton = {
                if (destination == Destination.TODAY || destination == Destination.PLANNER) {
                    FloatingActionButton(onClick = { editing = null; showEditor = true },
                        containerColor = Violet, contentColor = Ink, shape = RoundedCornerShape(20.dp)) {
                        Icon(Icons.Outlined.Add, contentDescription = "Add task")
                    }
                }
            },
            bottomBar = {
                NavigationBar(
                    modifier = Modifier.hazeGlass(
                        input = HazeInput.Sources(hazeState),
                        style = GlassStyle.regular.then {
                            tint(Color(0xAA131B29))
                            shape(RoundedCornerShape(0.dp))
                            specularIntensity(0.52f)
                        }
                    ),
                    containerColor = Color.Transparent,
                    tonalElevation = 0.dp
                ) {
                    Destination.entries.forEach { item ->
                        val icon = when (item) {
                            Destination.TODAY -> Icons.Outlined.Today
                            Destination.PLANNER -> Icons.Outlined.CalendarMonth
                            Destination.INSIGHTS -> Icons.Outlined.Insights
                            Destination.LIBRARY -> Icons.Outlined.BookmarkBorder
                        }
                        NavigationBarItem(selected = destination == item, onClick = { destination = item },
                            icon = { Icon(icon, contentDescription = item.label) }, label = { Text(item.label) })
                    }
                }
            }
        ) { padding ->
            if (destination == Destination.TODAY) {
                TodayScreen(tasks, viewModel::toggleTask, { editing = it; showEditor = true }, Modifier.padding(padding))
            } else {
                Column(Modifier.fillMaxSize().padding(padding).padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text(destination.label, style = MaterialTheme.typography.headlineLarge, color = Mist)
                    GlassSurface(Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(22.dp)) {
                            Text("Taking shape.", color = Mist, style = MaterialTheme.typography.titleMedium)
                            Spacer(Modifier.height(8.dp))
                            Text("This space will grow when it has a clear job to do. Your daily focus is ready.", color = Muted)
                        }
                    }
                }
            }
        }
    }

    if (showEditor) {
        TaskEditorDialog(task = editing, onDismiss = { showEditor = false; editing = null }) { title, detail ->
            if (editing == null) viewModel.addTask(title, detail) { }
            else viewModel.updateTask(editing!!, title, detail) { }
            showEditor = false
            editing = null
        }
    }
    }
}

@Composable
private fun TodayScreen(tasks: List<Task>, onToggle: (Task) -> Unit, onEdit: (Task) -> Unit, modifier: Modifier = Modifier) {
    val completed = tasks.count { it.isCompleted }
    val progress = if (tasks.isEmpty()) 0f else completed.toFloat() / tasks.size
    val locale = LocalLocale.current.platformLocale
    val today = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, d MMMM", locale))
    LazyColumn(modifier.fillMaxSize(), contentPadding = PaddingValues(22.dp, 28.dp, 22.dp, 112.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)) {
        item {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(today.replaceFirstChar { it.uppercase() }, color = Muted, style = MaterialTheme.typography.labelLarge)
                    Spacer(Modifier.height(8.dp))
                    Text("Make room\nfor what matters.", color = Mist, style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.SemiBold, lineHeight = 37.sp)
                }
                Box(
                    Modifier.size(12.dp).clip(CircleShape)
                        .background(Brush.radialGradient(listOf(Aqua, Violet.copy(alpha = 0.55f), Color.Transparent)))
                )
            }
        }
        item {
            GlassSurface(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text("A little progress, every day.", color = Mist, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(5.dp))
                            Text(if (tasks.isEmpty()) "Start with one meaningful task."
                                else completed.toString() + " of " + tasks.size + " tasks completed",
                                color = Muted, style = MaterialTheme.typography.bodySmall)
                        }
                        Box(Modifier.size(48.dp).clip(CircleShape).background(Color(0x24B8A7FF)), contentAlignment = Alignment.Center) {
                            Text((progress * 100).toInt().toString() + "%", color = Violet,
                                style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    Box(Modifier.fillMaxWidth().height(5.dp).clip(CircleShape).background(Color(0x25FFFFFF))) {
                        Box(Modifier.fillMaxWidth(progress).height(5.dp).clip(CircleShape)
                            .background(Brush.horizontalGradient(listOf(Violet, Aqua))))
                    }
                }
            }
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Your focus", color = Mist, style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                Text(tasks.count { !it.isCompleted }.toString() + " remaining",
                    color = Muted, style = MaterialTheme.typography.labelMedium)
            }
        }
        if (tasks.isEmpty()) {
            item {
                GlassSurface(Modifier.fillMaxWidth()) {
                    Column(Modifier.fillMaxWidth().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = Violet, modifier = Modifier.size(32.dp))
                        Spacer(Modifier.height(14.dp))
                        Text("A clear page.", color = Mist, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(6.dp))
                        Text("Add one thing you want to move forward today.", color = Muted)
                    }
                }
            }
        } else {
            items(tasks, key = { it.id }) { task ->
                GlassSurface(Modifier.fillMaxWidth()) {
                    Row(Modifier.fillMaxWidth().padding(start = 10.dp, end = 6.dp, top = 8.dp, bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = { onToggle(task) }, modifier = Modifier.size(48.dp)) {
                            Box(Modifier.size(23.dp).clip(CircleShape)
                                .background(if (task.isCompleted) Violet else Color.Transparent)
                                .border(1.dp, if (task.isCompleted) Violet else Color(0x668D99AC), CircleShape),
                                contentAlignment = Alignment.Center) {
                                if (task.isCompleted) Icon(Icons.Outlined.Check, contentDescription = "Mark incomplete", tint = Ink)
                            }
                        }
                        Column(Modifier.weight(1f).padding(vertical = 6.dp)) {
                            Text(task.title, color = if (task.isCompleted) Muted else Mist,
                                style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium,
                                maxLines = 2, overflow = TextOverflow.Ellipsis)
                            task.detail?.takeIf(String::isNotBlank)?.let {
                                Spacer(Modifier.height(3.dp))
                                Text(it, color = Muted, style = MaterialTheme.typography.bodySmall,
                                    maxLines = 1, overflow = TextOverflow.Ellipsis)
                            }
                        }
                        IconButton(onClick = { onEdit(task) }) {
                            Icon(Icons.Outlined.Edit, contentDescription = "Edit task", tint = Muted)
                        }
                    }
                }
            }
        }
        item { Text("Avenlo is a space to focus, not a race to finish.", color = Color(0xFF778294), style = MaterialTheme.typography.bodySmall) }
    }
}

@Composable
private fun TaskEditorDialog(task: Task?, onDismiss: () -> Unit, onSave: (String, String) -> Unit) {
    var title by remember(task?.id) { mutableStateOf(task?.title.orEmpty()) }
    var detail by remember(task?.id) { mutableStateOf(task?.detail.orEmpty()) }
    var error by remember { mutableStateOf<String?>(null) }
    AlertDialog(onDismissRequest = onDismiss,
        title = { Text(if (task == null) "Add to today" else "Edit task") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(value = title, onValueChange = { title = it; error = null },
                    label = { Text("What needs your attention?") }, singleLine = true, isError = error != null,
                    supportingText = { error?.let { Text(it) } }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = detail, onValueChange = { detail = it },
                    label = { Text("A little detail (optional)") }, minLines = 2, maxLines = 3, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(onClick = {
                error = TaskTitleValidator.validate(title)
                if (error == null) onSave(TaskTitleValidator.normalize(title), detail)
            }) { Text("Save task") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
