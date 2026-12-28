package com.avenlo.app.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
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
    val addStyle = remember {
        GlassStyle.clear.then {
            tint(Mist.copy(alpha = 0.07f))
            shape(RoundedCornerShape(24.dp))
            lightPosition(Alignment.TopStart)
            specularIntensity(0.34f)
            ambientResponse(0.12f)
        }
    }

    CompositionLocalProvider(LocalAvenloHazeState provides hazeState) {
        Box(Modifier.fillMaxSize()) {
            Box(
                Modifier.fillMaxSize().hazeSource(hazeState)
                    .background(Brush.linearGradient(listOf(Color(0xFF0A0D14), Color(0xFF111827), Color(0xFF0A0D14))))
            ) {
                Box(Modifier.size(300.dp).align(Alignment.TopEnd).offset(x = 150.dp, y = (-135).dp).blur(76.dp).background(Color(0x259CE6DE), CircleShape))
                Box(Modifier.size(220.dp).align(Alignment.BottomStart).offset(x = (-150).dp, y = 100.dp).blur(68.dp).background(Color(0x1FC3B4FF), CircleShape))
            }
            Scaffold(
                containerColor = Color.Transparent,
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(snackbarHostState) },
                floatingActionButton = {
                    ExtendedFloatingActionButton(
                        onClick = { editing = null; showEditor = true },
                        modifier = Modifier.hazeGlass(input = HazeInput.Sources(hazeState), style = addStyle),
                        containerColor = Color.Transparent,
                        contentColor = Mist,
                        shape = RoundedCornerShape(24.dp),
                        icon = { Icon(Icons.Outlined.Add, contentDescription = null, tint = Accent) },
                        text = { Text("Add task", fontWeight = FontWeight.SemiBold) }
                    )
                }
            ) { padding ->
                TodayScreen(
                    tasks = tasks, loadError = loadError, onRetry = viewModel::retryLoading,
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
                    val original = editing
                    val resultHandler: (Result<Unit>) -> Unit = { result ->
                        result.fold(
                            onSuccess = {
                                finish(null)
                                scope.launch { snackbarHostState.showSnackbar(if (original == null) "Added to today" else "Changes saved") }
                            },
                            onFailure = { finish("That couldn't be saved. Please try again.") }
                        )
                    }
                    if (original == null) viewModel.addTask(title, detail, resultHandler)
                    else viewModel.updateTask(original, title, detail, resultHandler)
                }
            )
        }
    }
}

@Composable
private fun TodayScreen(
    tasks: List<Task>?, loadError: String?, onRetry: () -> Unit,
    onToggle: (Task) -> Unit, onEdit: (Task) -> Unit, modifier: Modifier = Modifier
) {
    val all = tasks.orEmpty()
    val open = all.filterNot { it.isCompleted }
    val done = all.filter { it.isCompleted }
    val progress = if (all.isEmpty()) 0f else done.size.toFloat() / all.size
    val animated by animateFloatAsState(progress, tween(260), label = "today-progress")
    val locale = LocalLocale.current.platformLocale
    val date = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE / d MMMM", locale)).uppercase(locale)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 24.dp, top = 26.dp, end = 24.dp, bottom = 34.dp)
    ) {
        item {
            Column(Modifier.padding(bottom = 34.dp)) {
                Text(date, color = Muted, style = MaterialTheme.typography.labelMedium, letterSpacing = 1.45.sp, fontWeight = FontWeight.Medium)
                Spacer(Modifier.height(12.dp))
                Text("Today", color = Mist, fontSize = 46.sp, lineHeight = 52.sp, letterSpacing = (-2.2).sp, fontWeight = FontWeight.Medium)
            }
        }
        item {
            Column(Modifier.fillMaxWidth().padding(bottom = 34.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text("DAILY PROGRESS", color = Quiet, style = MaterialTheme.typography.labelSmall, letterSpacing = 1.35.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(7.dp))
                        val progressLabel = when {
                            tasks == null -> "Gathering your day"
                            loadError != null -> "Your day is unavailable"
                            all.isEmpty() -> "A fresh page"
                            else -> done.size.toString() + " of " + all.size + " complete"
                        }
                        Text(progressLabel, color = Mist, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Medium)
                    }
                    if (all.isNotEmpty()) Text((animated * 100).toInt().toString() + "%", color = Accent, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                }
                Spacer(Modifier.height(14.dp))
                Box(
                    Modifier.fillMaxWidth().height(2.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.10f))
                        .semantics {
                            contentDescription = "Daily progress"
                            progressBarRangeInfo = ProgressBarRangeInfo(animated, 0f..1f)
                        }
                ) {
                    Box(Modifier.fillMaxWidth(animated).fillMaxHeight().clip(CircleShape)
                        .background(Brush.horizontalGradient(listOf(AccentSoft.copy(alpha = 0.82f), Accent.copy(alpha = 0.82f)))))
                }
            }
        }
        item {
            Row(Modifier.fillMaxWidth().padding(bottom = 13.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("IN FOCUS", color = Muted, style = MaterialTheme.typography.labelMedium, letterSpacing = 1.35.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.weight(1f))
                Text(if (tasks == null) "" else open.size.toString() + " open", color = Quiet, style = MaterialTheme.typography.labelMedium)
            }
        }
        if (tasks == null && loadError == null) {
            item { Box(Modifier.fillMaxWidth().height(112.dp), contentAlignment = Alignment.CenterStart) {
                CircularProgressIndicator(Modifier.size(20.dp), color = Accent, strokeWidth = 1.8.dp)
            } }
        } else if (loadError != null) {
            item {
                Column(Modifier.fillMaxWidth().padding(vertical = 22.dp)) {
                    Text("Your tasks couldn't be loaded.", color = Mist, style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(6.dp))
                    Text(loadError, color = Muted, style = MaterialTheme.typography.bodyMedium)
                    TextButton(onClick = onRetry, contentPadding = PaddingValues(horizontal = 0.dp)) { Text("Try again", color = Accent) }
                }
            }
        } else if (all.isEmpty()) {
            item { EmptyTodayState() }
        } else {
            items(open, key = { it.id }) { task ->
                TaskRow(task, { onToggle(task) }, { onEdit(task) })
                HorizontalDivider(color = Hairline, thickness = 1.dp)
            }
            if (done.isNotEmpty()) {
                item { Text("COMPLETED", Modifier.padding(top = 28.dp, bottom = 12.dp), color = Quiet, style = MaterialTheme.typography.labelSmall, letterSpacing = 1.35.sp, fontWeight = FontWeight.SemiBold) }
                items(done, key = { it.id }) { task ->
                    TaskRow(task, { onToggle(task) }, { onEdit(task) })
                    HorizontalDivider(color = Hairline.copy(alpha = 0.55f), thickness = 1.dp)
                }
            }
        }
    }
}

@Composable
private fun EmptyTodayState() {
    Column(Modifier.fillMaxWidth().padding(top = 28.dp, bottom = 40.dp)) {
        Box(Modifier.size(42.dp).clip(CircleShape).background(Color(0x1A9CE6DE)).border(1.dp, Color(0x3D9CE6DE), CircleShape), contentAlignment = Alignment.Center) {
            Box(Modifier.size(12.dp).clip(CircleShape).background(AccentSoft.copy(alpha = 0.88f)))
        }
        Spacer(Modifier.height(20.dp))
        Text("Your day is open.", color = Mist, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Medium)
        Spacer(Modifier.height(7.dp))
        Text("Capture one thing you want to move forward.", color = Muted, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun TaskRow(task: Task, onToggle: () -> Unit, onEdit: () -> Unit) {
    val checkColor by animateColorAsState(if (task.isCompleted) Accent else Color(0xFF778397), tween(180), label = "task-check")
    Row(Modifier.fillMaxWidth().heightIn(min = 72.dp).animateContentSize(tween(180)), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onToggle, modifier = Modifier.size(48.dp).semantics {
            contentDescription = if (task.isCompleted) "Reopen " + task.title else "Complete " + task.title
        }) {
            Box(Modifier.size(22.dp).clip(CircleShape).border(1.35.dp, checkColor, CircleShape)
                .background(if (task.isCompleted) AccentSoft else Color.Transparent), contentAlignment = Alignment.Center) {
                if (task.isCompleted) Icon(Icons.Outlined.Check, null, Modifier.size(15.dp), tint = Ink)
            }
        }
        Column(Modifier.weight(1f).padding(start = 7.dp, top = 12.dp, bottom = 12.dp)) {
            Text(task.title, color = if (task.isCompleted) Muted else Mist,
                textDecoration = if (task.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium,
                maxLines = 2, overflow = TextOverflow.Ellipsis)
            task.detail?.takeIf(String::isNotBlank)?.let {
                Spacer(Modifier.height(3.dp))
                Text(it, color = Quiet, style = MaterialTheme.typography.bodySmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
        IconButton(onClick = onEdit, modifier = Modifier.size(44.dp).semantics { contentDescription = "Edit " + task.title }) {
            Icon(Icons.Outlined.Edit, null, tint = Quiet, modifier = Modifier.size(18.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TaskEditorSheet(task: Task?, onDismiss: () -> Unit, onSave: (String, String, ((String?) -> Unit)) -> Unit) {
    var title by remember(task?.id) { mutableStateOf(task?.title.orEmpty()) }
    var detail by remember(task?.id) { mutableStateOf(task?.detail.orEmpty()) }
    var titleError by remember(task?.id) { mutableStateOf<String?>(null) }
    var saveError by remember(task?.id) { mutableStateOf<String?>(null) }
    var saving by remember(task?.id) { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss, containerColor = Color.Transparent, contentColor = Mist,
        tonalElevation = 0.dp, scrimColor = Color(0xB80A0D14),
        shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp),
        dragHandle = { Box(Modifier.padding(top = 12.dp, bottom = 3.dp).size(34.dp, 4.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.30f))) }
    ) {
        GlassSurface(Modifier.fillMaxWidth().padding(horizontal = 8.dp), GlassMaterial.Focused) {
            Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).imePadding().navigationBarsPadding()
                .padding(start = 24.dp, end = 24.dp, top = 22.dp, bottom = 28.dp), verticalArrangement = Arrangement.spacedBy(19.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(if (task == null) "CAPTURE" else "REFINE", color = Accent, style = MaterialTheme.typography.labelSmall, letterSpacing = 1.6.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(7.dp))
                        Text(if (task == null) "Make it clear." else "Shape the details.", color = Mist, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Medium, letterSpacing = (-0.45).sp)
                    }
                    IconButton(onClick = onDismiss, enabled = !saving) { Icon(Icons.Outlined.Close, "Close editor", tint = Muted) }
                }
                EditorField("TASK", title, { title = it; titleError = null; saveError = null }, "What needs your attention?", true, ImeAction.Next)
                Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    EditorField("DETAIL (OPTIONAL)", detail, { detail = it; saveError = null }, "Add a little context…", false, ImeAction.Default)
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(titleError ?: saveError ?: "Keep it simple. You can refine it later.",
                            color = if (titleError != null || saveError != null) Color(0xFFFFB3A8) else Quiet,
                            style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                        Text(title.length.toString() + "/" + TaskTitleValidator.MAX_LENGTH, color = Quiet, style = MaterialTheme.typography.labelSmall)
                    }
                }
                Button(
                    onClick = {
                        titleError = TaskTitleValidator.validate(title)
                        if (titleError == null && !saving) {
                            saving = true
                            onSave(TaskTitleValidator.normalize(title), detail) { message ->
                                saving = false
                                saveError = message
                                if (message == null) onDismiss()
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(54.dp), enabled = !saving,
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Accent, contentColor = Ink, disabledContainerColor = Accent.copy(alpha = 0.42f))
                ) {
                    if (saving) {
                        CircularProgressIndicator(Modifier.size(18.dp), color = Ink, strokeWidth = 2.dp)
                        Spacer(Modifier.width(10.dp))
                        Text("Saving…", fontWeight = FontWeight.SemiBold)
                    } else Text(if (task == null) "Add to today" else "Save changes", fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun EditorField(label: String, value: String, onValueChange: (String) -> Unit, placeholder: String, singleLine: Boolean, imeAction: ImeAction) {
    Column(verticalArrangement = Arrangement.spacedBy(9.dp)) {
        Text(label, color = Quiet, style = MaterialTheme.typography.labelSmall, letterSpacing = 1.2.sp, fontWeight = FontWeight.SemiBold)
        BasicTextField(
            value = value, onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth().heightIn(min = if (singleLine) 34.dp else 90.dp).semantics { contentDescription = label },
            textStyle = MaterialTheme.typography.bodyLarge.copy(color = Mist, lineHeight = 24.sp),
            cursorBrush = SolidColor(Accent), singleLine = singleLine,
            minLines = if (singleLine) 1 else 3, maxLines = if (singleLine) 1 else 4,
            keyboardOptions = KeyboardOptions(imeAction = imeAction),
            decorationBox = { inner ->
                Box {
                    if (value.isEmpty()) Text(placeholder, color = Quiet.copy(alpha = 0.85f), style = MaterialTheme.typography.bodyLarge)
                    inner()
                }
            }
        )
        HorizontalDivider(color = Color.White.copy(alpha = 0.18f), thickness = 1.dp)
    }
}
