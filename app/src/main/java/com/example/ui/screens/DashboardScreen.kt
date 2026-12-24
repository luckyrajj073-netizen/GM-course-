package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.Lesson
import com.example.ui.CourseUiState
import com.example.ui.components.AnimatedCourseProgressBar
import com.example.ui.components.LessonRowCard
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.AmberSoft
import com.example.ui.theme.CreatorRed
import com.example.ui.theme.DisplayLatinFontFamily
import com.example.ui.theme.StudioBlack
import com.example.ui.theme.StudioWhite
import com.example.ui.theme.SuccessEmerald

@Composable
fun DashboardScreen(
    uiState: CourseUiState,
    onUpdateProfile: (name: String, channelName: String, goal: String) -> Unit,
    onOpenLesson: (Lesson) -> Unit,
    onOpenPricing: () -> Unit,
    onOpenSupport: () -> Unit,
    onOpenCourses: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showEditDialog by remember { mutableStateOf(false) }

    val completedLessons = remember(uiState.lessons, uiState.completedLessonIds) {
        uiState.lessons.filter { uiState.completedLessonIds.contains(it.id) }
    }
    val progressPercent = (uiState.overallProgressFraction * 100).toInt()
    val continueLesson = uiState.continueLesson

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Text(
                    text = "स्टूडेंट डैशबोर्ड",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }

            // Student Profile Card
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("dashboard_profile_card"),
                    shape = RoundedCornerShape(20.dp),
                    color = StudioBlack,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            modifier = Modifier.size(56.dp),
                            shape = CircleShape,
                            color = CreatorRed,
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = uiState.profile.name.firstOrNull()?.uppercase() ?: "G",
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        fontFamily = DisplayLatinFontFamily,
                                    ),
                                    color = StudioWhite,
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = uiState.profile.name,
                                style = MaterialTheme.typography.titleLarge,
                                color = StudioWhite,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            if (uiState.profile.channelName.isNotBlank()) {
                                Text(
                                    text = "चैनल: ${uiState.profile.channelName}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = AmberHighlight,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                            Text(
                                text = "लक्ष्य: ${uiState.profile.learningGoal}",
                                style = MaterialTheme.typography.bodySmall,
                                color = StudioWhite.copy(alpha = 0.78f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                        }
                        IconButton(
                            onClick = { showEditDialog = true },
                            modifier = Modifier.testTag("edit_profile_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Edit,
                                contentDescription = stringResource(R.string.cd_edit_profile),
                                tint = StudioWhite,
                            )
                        }
                    }
                }
            }

            // Stats Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    StatTile(
                        label = "पूर्ण लेसन",
                        value = "${uiState.completedCount}/${uiState.totalLessonsCount}",
                        accent = SuccessEmerald,
                        modifier = Modifier.weight(1f),
                    )
                    StatTile(
                        label = "कुल प्रगति",
                        value = "$progressPercent%",
                        accent = CreatorRed,
                        modifier = Modifier.weight(1f),
                    )
                    StatTile(
                        label = "अध्याय",
                        value = "${uiState.chapters.size}",
                        accent = StudioBlack,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            // My Courses / Membership Card
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("dashboard_my_courses_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Outlined.School,
                                    contentDescription = null,
                                    tint = CreatorRed,
                                    modifier = Modifier.size(20.dp),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "मेरे कोर्स",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (uiState.enrollmentRequest != null) AmberSoft
                                else MaterialTheme.colorScheme.primaryContainer,
                            ) {
                                Text(
                                    text = if (uiState.enrollmentRequest != null) "सत्यापन लंबित"
                                    else "मुफ़्त प्रीव्यू",
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = if (uiState.enrollmentRequest != null) Color(0xFF92400E)
                                    else CreatorRed,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                )
                            }
                        }
                        Text(
                            text = "GM Course: YouTube क्रिएटर मास्टरक्लास (हिंदी)",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        AnimatedCourseProgressBar(progress = uiState.overallProgressFraction)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Button(
                                onClick = onOpenCourses,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = CreatorRed),
                            ) {
                                Text("कोर्स खोलें", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = onOpenPricing,
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("dashboard_pricing_button"),
                                shape = RoundedCornerShape(12.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.WorkspacePremium,
                                    contentDescription = null,
                                    tint = CreatorRed,
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                Text("₹99 प्लान", maxLines = 1)
                            }
                        }
                    }
                }
            }

            // Continue Learning Card
            if (continueLesson != null) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "पढ़ाई जारी रखें",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { onOpenLesson(continueLesson) },
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, CreatorRed.copy(alpha = 0.35f)),
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Surface(
                                    modifier = Modifier.size(44.dp),
                                    shape = CircleShape,
                                    color = CreatorRed,
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Icon(
                                            imageVector = Icons.Filled.PlayArrow,
                                            contentDescription = stringResource(R.string.cd_play),
                                            tint = StudioWhite,
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = continueLesson.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Text(
                                        text = "अध्याय ${continueLesson.chapterNumber} • ${continueLesson.durationMinutes} मिनट",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    tint = CreatorRed,
                                )
                            }
                        }
                    }
                }
            }

            // Completed Lessons Section
            item {
                Text(
                    text = "पूर्ण किए गए लेसन (${completedLessons.size})",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            }

            if (completedLessons.isEmpty()) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                                modifier = Modifier.size(36.dp),
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "अभी कोई लेसन पूर्ण नहीं हुआ है",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "अपना पहला मुफ़्त लेसन खोलें और 'पूर्ण चिह्नित करें' दबाकर प्रगति शुरू करें।",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            } else {
                items(completedLessons, key = { "done_${it.id}" }) { lesson ->
                    LessonRowCard(
                        lesson = lesson,
                        isCompleted = true,
                        onClick = { onOpenLesson(lesson) },
                    )
                }
            }

            // Support Shortcut
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable(onClick = onOpenSupport),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.HelpOutline,
                            contentDescription = null,
                            tint = CreatorRed,
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "सहायता एवं अक्सर पूछे जाने वाले प्रश्न",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = "WhatsApp सपोर्ट, ईमेल और FAQ देखें",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(14.dp)) }
        }
    }

    if (showEditDialog) {
        var nameText by remember(uiState.profile.name) { mutableStateOf(uiState.profile.name) }
        var channelText by remember(uiState.profile.channelName) { mutableStateOf(uiState.profile.channelName) }
        var goalText by remember(uiState.profile.learningGoal) { mutableStateOf(uiState.profile.learningGoal) }

        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("प्रोफ़ाइल अपडेट करें") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = nameText,
                        onValueChange = { nameText = it },
                        label = { Text("आपका नाम") },
                        singleLine = true,
                        modifier = Modifier.testTag("profile_name_input"),
                    )
                    OutlinedTextField(
                        value = channelText,
                        onValueChange = { channelText = it },
                        label = { Text("YouTube चैनल का नाम (वैकल्पिक)") },
                        singleLine = true,
                        modifier = Modifier.testTag("profile_channel_input"),
                    )
                    OutlinedTextField(
                        value = goalText,
                        onValueChange = { goalText = it },
                        label = { Text("आपका लक्ष्य") },
                        singleLine = true,
                        modifier = Modifier.testTag("profile_goal_input"),
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateProfile(nameText, channelText, goalText)
                        showEditDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = CreatorRed),
                    modifier = Modifier.testTag("save_profile_button"),
                ) {
                    Text("सेव करें")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("रद्द करें")
                }
            },
        )
    }
}

@Composable
private fun StatTile(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontFamily = DisplayLatinFontFamily,
                    fontWeight = FontWeight.Bold,
                ),
                color = if (accent == StudioBlack) MaterialTheme.colorScheme.onSurface else accent,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
            )
        }
    }
}
