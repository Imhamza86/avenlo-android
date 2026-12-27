package com.avenlo.app.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.avenlo.app.domain.Task
import com.avenlo.app.domain.TaskTitleValidator
import com.avenlo.app.feature.tasks.TasksViewModel
import com.avenlo.app.ui.components.GlassMaterial
import com.avenlo.app.ui.components.GlassSurface
import com.avenlo.app.ui.components.LocalAvenloHazeState
import com.avenlo.app.ui.theme.*
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.glass.GlassStyle
import dev.chrisbanes.haze.glass.hazeGlass
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.launch

@Composable
fun AvenloApp(viewModel: TasksViewModel) {
    val tasks by viewModel.tasks.collectAsStateWithLifecycle()
    val loadError by viewModel.loadError.collectAsStateWithLifecycle()
    var editing by remember { mutableStateOf<Task?>(null) }
    var showEditor by remember { mutableStateOf(false) }
    val hazeState = rememberHazeState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val fabGlassStyle = remember {
        GlassStyle.regular.then {
            tint(Violet.copy(alpha = 0.18f))
            shape(RoundedCornerShape(20.dp))
            specularIntensity(0.68f)
        }
    }

    CompositionLocalProvider(LocalAvenloHazeState provides hazeState) {
        Box(Modifier.fillMaxSize()) {
            Box(
                Modifier.fillMaxSize()
                    .hazeSource(hazeState)
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFF090D15), Color(0xFF141A28), Color(0xFF0B1119))
                        )
                    )
            ) {
                Box(
                    Modifier.size(290.dp).align(Alignment.TopEnd)
                        .offset(x = 100.dp, y = (-65).dp)
                        .blur(64.dp).background(Color(0x665E4CA5), CircleShape)
                )
                Box(
                    Modifier.size(220.dp).align(Alignment.BottomStart)
                        .offset(x = (-80).dp, y = 80.dp)
                        .blur(58.dp).background(Color(0x3346AFA5), CircleShape)
                )
            }

            Scaffold(
                containerColor = Color.Transparent,
                snackbarHost = { SnackbarHost(snackbarHostState) },
                floatingActionButton = {
                    FloatingActionButton(
                        onClick = { editing = null; showEditor = true },
                        modifier = Modifier.hazeGlass(
                            input = HazeInput.Sources(hazeState),
                            style = fabGlassStyle
                        ),
                        containerColor = Color.Transparent,
                        contentColor = Violet,
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Icon(Icons.Outlined.Add, contentDescription = "Add task")
                    }
                }
            ) { padding ->
                TodayScreen(
                    tasks = tasks,
                    loadError = loadError,
                    onRetry = viewModel::retryLoading,
                    onToggle = { task ->
                        viewModel.toggleTask(task) { result ->
                            result.onFailure {
                                scope.launch { snackbarHostState.showSnackbar("Couldn't update that task. Please try again.") }
                            }
                        }
                    },
                    onEdit = { editing = it; showEditor = true },
                    modifier = Modifier.padding(padding)
                )
            }
        }

        if (showEditor) {
            TaskEditorSheet(
                task = editing,
                onDismiss = { showEditor = false; editing = null },
                onSave = { title, detail, finish ->
                    val taskToEdit = editing
                    val onResult: (Result<Unit>) -> Unit = { result ->
                        result.fold(
                            onSuccess = {
                                finish(null)
                                scope.launch {
                                    snackbarHostState.showSnackbar(
                                        if (taskToEdit == null) "Task added to today" else "Task updated"
                                    )
                                }
                            },
                            onFailure = {
                                finish("We couldn't save that just now. Please try again.")
                            }
                        )
                    }
                    if (taskToEdit == null) {
                        viewModel.addTask(title, detail, onResult)
                    } else {
                        viewModel.updateTask(taskToEdit, title, detail, onResult)
                    }
                }
            )
        }
    }
}

@Composable
private fun TodayScreen(
    tasks: List<Task>?,
    loadError: String?,
    onRetry: () -> Unit,
    onToggle: (Task) -> Unit,
    onEdit: (Task) -> Unit,
    modifier: Modifier = Modifier
) {
    val taskList = tasks.orEmpty()
    val completed = taskList.count { it.isCompleted }
    val progress = if (taskList.isEmpty()) 0f else completed.toFloat() / taskList.size
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 280),
        label = "daily-progress"
    )
    val locale = LocalLocale.current.platformLocale
    val today = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, d MMMM", locale))

    LazyColumn(
        modifier.fillMaxSize(),
        contentPadding = PaddingValues(22.dp, 28.dp, 22.dp, 32.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(today.replaceFirstChar { it.uppercase() }, color = Muted, style = MaterialTheme.typography.labelLarge)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Make room\nfor what matters.",
                        color = Mist,
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.SemiBold,
                        lineHeight = 37.sp
                    )
                }
                Box(
                    Modifier.size(12.dp).clip(CircleShape)
                        .background(Brush.radialGradient(listOf(Aqua, Violet.copy(alpha = 0.55f), Color.Transparent)))
                )
            }
        }

        item {
            GlassSurface(Modifier.fillMaxWidth(), material = GlassMaterial.Primary) {
                Column(Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(
                                "A little progress, every day.",
                                color = Mist,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(Modifier.height(5.dp))
                            Text(
                                when {
                                    tasks == null -> "Loading your day…"
                                    loadError != null -> "Your day needs another moment to load."
                                    taskList.isEmpty() -> "Start with one meaningful task."
                                    else -> "$completed of ${taskList.size} tasks completed"
                                },
                                color = Muted,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Box(
                            Modifier.size(48.dp).clip(CircleShape).background(Color(0x24B8A7FF)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "${(animatedProgress * 100).toInt()}%",
                                color = Violet,
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    Box(
                        Modifier.fillMaxWidth().height(5.dp).clip(CircleShape)
                            .background(Color(0x25FFFFFF))
                            .semantics { progressBarRangeInfo = ProgressBarRangeInfo(animatedProgress, 0f..1f) }
                    ) {
                        Box(
                            Modifier.fillMaxWidth(animatedProgress).height(5.dp).clip(CircleShape)
                                .background(Brush.horizontalGradient(listOf(Violet, Aqua)))
                        )
                    }
                }
            }
        }

        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Your focus",
                    color = Mist,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    if (tasks == null) " " else "${taskList.count { !it.isCompleted }} remaining",
                    color = Muted,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }

        if (tasks == null && loadError == null) {
            item {
                Box(Modifier.fillMaxWidth().padding(vertical = 44.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Violet, strokeWidth = 2.dp)
                }
            }
        } else if (loadError != null) {
            item {
                GlassSurface(Modifier.fillMaxWidth(), material = GlassMaterial.Primary) {
                    Column(
                        Modifier.fillMaxWidth().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Outlined.CloudOff, contentDescription = null, tint = Muted, modifier = Modifier.size(28.dp))
                        Spacer(Modifier.height(12.dp))
                        Text("Couldn’t load your tasks", color = Mist, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(6.dp))
                        Text(loadError, color = Muted, style = MaterialTheme.typography.bodySmall)
                        Spacer(Modifier.height(12.dp))
                        TextButton(onClick = onRetry) { Text("Try again", color = Violet) }
                    }
                }
            }
        } else if (taskList.isEmpty()) {
            item {
                GlassSurface(Modifier.fillMaxWidth(), material = GlassMaterial.Primary) {
                    Column(
                        Modifier.fillMaxWidth().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = Violet, modifier = Modifier.size(32.dp))
                        Spacer(Modifier.height(14.dp))
                        Text("A clear page.", color = Mist, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(6.dp))
                        Text("Add one thing you want to move forward today.", color = Muted)
                    }
                }
            }
        } else {
            items(taskList, key = { it.id }) { task ->
                GlassSurface(Modifier.fillMaxWidth(), material = GlassMaterial.Secondary) {
                    Row(
                        Modifier.fillMaxWidth().padding(start = 10.dp, end = 6.dp, top = 8.dp, bottom = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val checkColor by animateColorAsState(
                            targetValue = if (task.isCompleted) Violet else Color(0x668D99AC),
                            animationSpec = tween(durationMillis = 180),
                            label = "task-completion-color"
                        )
                        IconButton(
                            onClick = { onToggle(task) },
                            modifier = Modifier.size(48.dp).semantics {
                                contentDescription = if (task.isCompleted) "Mark incomplete" else "Mark complete"
                            }
                        ) {
                            Box(
                                Modifier.size(23.dp).clip(CircleShape)
                                    .background(if (task.isCompleted) checkColor else Color.Transparent)
                                    .border(
                                        1.dp,
                                        checkColor,
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (task.isCompleted) {
                                    Icon(Icons.Outlined.Check, contentDescription = if (task.isCompleted) "Mark incomplete" else "Mark complete", tint = Ink)
                                }
                            }
                        }
                        Column(Modifier.weight(1f).padding(vertical = 6.dp)) {
                            Text(
                                task.title,
                                color = if (task.isCompleted) Muted else Mist,
                                textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Medium,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            task.detail?.takeIf(String::isNotBlank)?.let {
                                Spacer(Modifier.height(3.dp))
                                Text(
                                    it,
                                    color = Muted,
                                    style = MaterialTheme.typography.bodySmall,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                        IconButton(onClick = { onEdit(task) }) {
                            Icon(Icons.Outlined.Edit, contentDescription = "Edit task", tint = Muted)
                        }
                    }
                }
            }
        }

        item {
            Text(
                "Avenlo is a space to focus, not a race to finish.",
                color = Color(0xFF778294),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TaskEditorSheet(
    task: Task?,
    onDismiss: () -> Unit,
    onSave: (String, String, ((String?) -> Unit)) -> Unit
) {
    var title by remember(task?.id) { mutableStateOf(task?.title.orEmpty()) }
    var detail by remember(task?.id) { mutableStateOf(task?.detail.orEmpty()) }
    var titleError by remember(task?.id) { mutableStateOf<String?>(null) }
    var saveError by remember(task?.id) { mutableStateOf<String?>(null) }
    var isSaving by remember(task?.id) { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = Color.Transparent,
        contentColor = Mist,
        tonalElevation = 0.dp,
        scrimColor = Color(0xB8080C14),
        shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp),
        dragHandle = {
            Box(
                Modifier.padding(top = 12.dp, bottom = 2.dp)
                    .size(width = 38.dp, height = 4.dp)
                    .clip(CircleShape)
                    .background(Color(0x668E99AA))
            )
        }
    ) {
        GlassSurface(
            Modifier.fillMaxWidth().padding(horizontal = 12.dp),
            material = GlassMaterial.Editor
        ) {
            Column(
                Modifier.fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .imePadding()
                    .padding(start = 22.dp, end = 22.dp, top = 18.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            if (task == null) "MAKE IT COUNT" else "REFINE YOUR PLAN",
                            color = Aqua,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.5.sp
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            if (task == null) "Add a task" else "Edit task",
                            color = Mist,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    IconButton(onClick = onDismiss, enabled = !isSaving) {
                        Icon(Icons.Outlined.Close, contentDescription = "Close task editor", tint = Muted)
                    }
                }

                OutlinedTextField(
                    value = title,
                    onValueChange = {
                        title = it
                        titleError = null
                        saveError = null
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Task name") },
                    placeholder = { Text("What deserves your attention?") },
                    singleLine = true,
                    isError = titleError != null,
                    supportingText = {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(titleError ?: "Keep it clear and actionable.")
                            Text("${title.length}/${TaskTitleValidator.MAX_LENGTH}")
                        }
                    },
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                    enabled = !isSaving,
                    colors = taskFieldColors()
                )

                OutlinedTextField(
                    value = detail,
                    onValueChange = {
                        detail = it
                        saveError = null
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("A little context (optional)") },
                    placeholder = { Text("Add a note to help future you.") },
                    minLines = 3,
                    maxLines = 4,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Default),
                    enabled = !isSaving,
                    colors = taskFieldColors()
                )

                saveError?.let {
                    Text(it, color = Color(0xFFFFA6A6), style = MaterialTheme.typography.bodySmall)
                }

                Button(
                    onClick = {
                        titleError = TaskTitleValidator.validate(title)
                        if (titleError == null && !isSaving) {
                            isSaving = true
                            onSave(TaskTitleValidator.normalize(title), detail) { message ->
                                isSaving = false
                                saveError = message
                                if (message == null) onDismiss()
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(54.dp),
                    enabled = !isSaving,
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Violet,
                        contentColor = Ink,
                        disabledContainerColor = Violet.copy(alpha = 0.45f)
                    )
                ) {
                    if (isSaving) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(19.dp),
                            color = Ink,
                            strokeWidth = 2.dp
                        )
                        Spacer(Modifier.width(10.dp))
                        Text("Saving…", fontWeight = FontWeight.SemiBold)
                    } else {
                        Text(if (task == null) "Add to today" else "Save changes", fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.width(8.dp))
                        Icon(Icons.AutoMirrored.Outlined.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun taskFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = Mist,
    unfocusedTextColor = Mist,
    focusedBorderColor = Violet,
    unfocusedBorderColor = Color(0x556F7A8E),
    focusedLabelColor = Violet,
    unfocusedLabelColor = Muted,
    cursorColor = Violet,
    focusedContainerColor = Color(0x18FFFFFF),
    unfocusedContainerColor = Color(0x0FFFFFFF),
    focusedPlaceholderColor = Muted.copy(alpha = 0.75f),
    unfocusedPlaceholderColor = Muted.copy(alpha = 0.65f),
    focusedSupportingTextColor = Muted,
    unfocusedSupportingTextColor = Muted,
    errorBorderColor = Color(0xFFFF8D8D),
    errorLabelColor = Color(0xFFFFA6A6),
    errorSupportingTextColor = Color(0xFFFFA6A6)
)
