package com.example.ui.screens

import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.Lesson
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.CreatorRed
import com.example.ui.theme.StudioBlack
import com.example.ui.theme.StudioCharcoal
import com.example.ui.theme.StudioWhite
import com.example.ui.theme.SuccessEmerald
import com.example.ui.util.AppIntents
import java.util.Locale
import java.util.UUID

@Composable
fun LessonPlayerScreen(
    lesson: Lesson,
    isCompleted: Boolean,
    initialSlideIndex: Int,
    checkedChecklistKeys: Set<String>,
    previousLesson: Lesson?,
    nextLesson: Lesson?,
    onBack: () -> Unit,
    onToggleComplete: () -> Unit,
    onSaveSlide: (Int) -> Unit,
    onToggleChecklistItem: (Int, Boolean) -> Unit,
    onOpenLesson: (Lesson) -> Unit,
    onOpenPricing: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    var currentSlideIndex by remember(lesson.id) {
        mutableIntStateOf(initialSlideIndex.coerceIn(0, (lesson.slides.size - 1).coerceAtLeast(0)))
    }
    var isSpeaking by remember(lesson.id) { mutableStateOf(false) }
    var ttsReady by remember { mutableStateOf(false) }
    var speechRate by remember { mutableFloatStateOf(1.0f) }

    // Real on-device Hindi TextToSpeech audio narration (zero paid APIs)
    val ttsHolder = remember { mutableStateOf<TextToSpeech?>(null) }

    DisposableEffect(context) {
        val engine = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val instance = ttsHolder.value
                val hiLocale = Locale.forLanguageTag("hi-IN")
                val res = instance?.setLanguage(hiLocale)
                ttsReady = res != TextToSpeech.LANG_MISSING_DATA && res != TextToSpeech.LANG_NOT_SUPPORTED
                instance?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        isSpeaking = true
                    }

                    override fun onDone(utteranceId: String?) {
                        isSpeaking = false
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        isSpeaking = false
                    }
                })
            } else {
                ttsReady = false
            }
        }
        ttsHolder.value = engine
        onDispose {
            engine.stop()
            engine.shutdown()
            ttsHolder.value = null
        }
    }

    LaunchedEffect(lesson.id, currentSlideIndex) {
        onSaveSlide(currentSlideIndex)
    }

    // Stop speaking if user changes lesson
    LaunchedEffect(lesson.id) {
        ttsHolder.value?.stop()
        isSpeaking = false
    }

    fun speakCurrentSlide() {
        val engine = ttsHolder.value
        if (engine == null || !ttsReady) {
            Toast.makeText(
                context,
                context.getString(R.string.msg_tts_unavailable),
                Toast.LENGTH_LONG,
            ).show()
            return
        }
        val slide = lesson.slides[currentSlideIndex]
        val textToRead = "${slide.title}. ${slide.body} टिप: ${slide.tip}"
        engine.setSpeechRate(speechRate)
        engine.speak(textToRead, TextToSpeech.QUEUE_FLUSH, null, UUID.randomUUID().toString())
        isSpeaking = true
    }

    fun toggleSpeech() {
        val engine = ttsHolder.value
        if (isSpeaking) {
            engine?.stop()
            isSpeaking = false
        } else {
            speakCurrentSlide()
        }
    }

    fun cycleSpeed() {
        speechRate = when (speechRate) {
            1.0f -> 1.25f
            1.25f -> 1.5f
            else -> 1.0f
        }
        if (isSpeaking) speakCurrentSlide()
    }

    val activeSlide = lesson.slides[currentSlideIndex]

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
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Top App Bar
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(
                        onClick = {
                            ttsHolder.value?.stop()
                            onBack()
                        },
                        modifier = Modifier.testTag("lesson_back_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back),
                            tint = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "अध्याय ${lesson.chapterNumber} • लेसन ${lesson.lessonNumber}",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = CreatorRed,
                        )
                        Text(
                            text = lesson.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (isCompleted) SuccessEmerald else MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier.padding(end = 8.dp),
                    ) {
                        Text(
                            text = if (isCompleted) "पूर्ण ✓" else "${lesson.durationMinutes} मि.",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = if (isCompleted) StudioWhite else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        )
                    }
                }
            }

            // Interactive 16:9 Audio-Visual Lesson Theater
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(22.dp),
                    color = StudioBlack,
                    shadowElevation = 6.dp,
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9.5f),
                        ) {
                            Image(
                                painter = painterResource(id = lesson.thumbnailRes),
                                contentDescription = lesson.title,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop,
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(
                                                StudioBlack.copy(alpha = 0.72f),
                                                StudioBlack.copy(alpha = 0.88f),
                                            ),
                                        ),
                                    ),
                            )
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = CreatorRed,
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.VolumeUp,
                                                contentDescription = null,
                                                tint = StudioWhite,
                                                modifier = Modifier.size(13.dp),
                                            )
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text(
                                                text = "हिंदी ऑडियो लेसन",
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = StudioWhite,
                                            )
                                        }
                                    }
                                    Text(
                                        text = "कदम ${currentSlideIndex + 1} / ${lesson.slides.size}",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = StudioWhite.copy(alpha = 0.9f),
                                    )
                                }

                                AnimatedContent(
                                    targetState = activeSlide,
                                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                                    label = "slide_content",
                                ) { slide ->
                                    Column {
                                        Text(
                                            text = slide.title,
                                            style = MaterialTheme.typography.titleLarge.copy(lineHeight = 25.sp),
                                            color = StudioWhite,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = slide.body,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = StudioWhite.copy(alpha = 0.88f),
                                            maxLines = 4,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    }
                                }
                            }
                        }

                        // Theater Controls Bar
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(StudioCharcoal)
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                        ) {
                            // Step progress indicators
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                lesson.slides.indices.forEach { idx ->
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clickable {
                                                ttsHolder.value?.stop()
                                                isSpeaking = false
                                                currentSlideIndex = idx
                                            }
                                            .padding(vertical = 14.dp),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(4.dp)
                                                .clip(RoundedCornerShape(4.dp))
                                                .background(
                                                    if (idx <= currentSlideIndex) CreatorRed
                                                    else StudioWhite.copy(alpha = 0.22f),
                                                ),
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    IconButton(
                                        onClick = {
                                            if (currentSlideIndex > 0) {
                                                ttsHolder.value?.stop()
                                                isSpeaking = false
                                                currentSlideIndex--
                                            }
                                        },
                                        enabled = currentSlideIndex > 0,
                                        modifier = Modifier.testTag("slide_prev_button"),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.SkipPrevious,
                                            contentDescription = "पिछला कदम",
                                            tint = if (currentSlideIndex > 0) StudioWhite
                                            else StudioWhite.copy(alpha = 0.3f),
                                        )
                                    }
                                    Surface(
                                        modifier = Modifier
                                            .size(48.dp)
                                            .testTag("lesson_play_audio_button")
                                            .clip(CircleShape)
                                            .clickable { toggleSpeech() },
                                        shape = CircleShape,
                                        color = CreatorRed,
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Icon(
                                                imageVector = if (isSpeaking) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                                contentDescription = if (isSpeaking) stringResource(R.string.cd_pause)
                                                else stringResource(R.string.cd_play),
                                                tint = StudioWhite,
                                                modifier = Modifier.size(28.dp),
                                            )
                                        }
                                    }
                                    IconButton(
                                        onClick = {
                                            if (currentSlideIndex < lesson.slides.lastIndex) {
                                                ttsHolder.value?.stop()
                                                isSpeaking = false
                                                currentSlideIndex++
                                            }
                                        },
                                        enabled = currentSlideIndex < lesson.slides.lastIndex,
                                        modifier = Modifier.testTag("slide_next_button"),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.SkipNext,
                                            contentDescription = "अगला कदम",
                                            tint = if (currentSlideIndex < lesson.slides.lastIndex) StudioWhite
                                            else StudioWhite.copy(alpha = 0.3f),
                                        )
                                    }
                                }
                                Surface(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { cycleSpeed() },
                                    shape = RoundedCornerShape(10.dp),
                                    color = StudioWhite.copy(alpha = 0.14f),
                                ) {
                                    Text(
                                        text = "${speechRate}x गति",
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = StudioWhite,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 14.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Active Slide Pro Tip
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = AmberHighlight.copy(alpha = 0.14f),
                    border = BorderStroke(1.dp, AmberHighlight.copy(alpha = 0.45f)),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Lightbulb,
                            contentDescription = null,
                            tint = Color(0xFFB45309),
                            modifier = Modifier.size(20.dp),
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "प्रो टिप (कदम ${currentSlideIndex + 1})",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = Color(0xFF92400E),
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = activeSlide.tip,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                    }
                }
            }

            // Watch Reference on YouTube + Mark Complete
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Button(
                        onClick = onToggleComplete,
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("lesson_mark_complete_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isCompleted) SuccessEmerald else CreatorRed,
                            contentColor = StudioWhite,
                        ),
                    ) {
                        Icon(
                            imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.CheckCircle,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isCompleted) "पूर्ण हो गया" else "पूर्ण चिह्नित करें",
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1,
                        )
                    }
                    OutlinedButton(
                        onClick = { AppIntents.openYouTubeSearch(context, lesson.youtubeSearchQuery) },
                        modifier = Modifier
                            .height(50.dp)
                            .testTag("lesson_youtube_ref_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                            contentDescription = null,
                            tint = CreatorRed,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "YouTube डेमो",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }
            }

            // Copyable Template (SEO / Bio)
            if (lesson.copyableTemplate != null && lesson.copyableTemplateTitle != null) {
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, CreatorRed.copy(alpha = 0.4f)),
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = lesson.copyableTemplateTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = CreatorRed,
                                )
                                IconButton(
                                    onClick = {
                                        AppIntents.copyToClipboard(
                                            context,
                                            lesson.copyableTemplateTitle,
                                            lesson.copyableTemplate,
                                        )
                                    },
                                    modifier = Modifier.testTag("copy_template_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.ContentCopy,
                                        contentDescription = stringResource(R.string.cd_copy),
                                        tint = CreatorRed,
                                        modifier = Modifier.size(20.dp),
                                    )
                                }
                            }
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            ) {
                                Text(
                                    text = lesson.copyableTemplate,
                                    style = MaterialTheme.typography.bodySmall.copy(lineHeight = 20.sp),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(12.dp),
                                )
                            }
                        }
                    }
                }
            }

            // Key Takeaways
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "मुख्य बातें (Key Takeaways)",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        lesson.keyTakeaways.forEach { point ->
                            Row(verticalAlignment = Alignment.Top) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = SuccessEmerald,
                                    modifier = Modifier
                                        .padding(top = 2.dp)
                                        .size(16.dp),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = point,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            }
                        }
                    }
                }
            }

            // Action Checklist (persisted in Room)
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = "आपका प्रैक्टिस टास्क",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = "पूरा होते ही टिक करें — प्रगति सेव रहेगी",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        lesson.actionChecklist.forEachIndexed { idx, task ->
                            val key = "${lesson.id}_$idx"
                            val checked = checkedChecklistKeys.contains(key)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { onToggleChecklistItem(idx, checked) }
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Checkbox(
                                    checked = checked,
                                    onCheckedChange = { onToggleChecklistItem(idx, checked) },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = SuccessEmerald,
                                    ),
                                )
                                Text(
                                    text = task,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (checked) MaterialTheme.colorScheme.onSurfaceVariant
                                    else MaterialTheme.colorScheme.onSurface,
                                )
                            }
                        }
                    }
                }
            }

            // Previous / Next Lesson Navigation
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    if (previousLesson != null && previousLesson.isFreePreview) {
                        OutlinedButton(
                            onClick = { onOpenLesson(previousLesson) },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp),
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("पिछला लेसन", maxLines = 1)
                        }
                    }
                    if (nextLesson != null) {
                        Button(
                            onClick = {
                                if (nextLesson.isFreePreview) onOpenLesson(nextLesson)
                                else onOpenPricing()
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("lesson_next_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (nextLesson.isFreePreview) StudioBlack else CreatorRed,
                                contentColor = StudioWhite,
                            ),
                        ) {
                            if (!nextLesson.isFreePreview) {
                                Icon(
                                    imageVector = Icons.Filled.Lock,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                            }
                            Text(
                                text = if (nextLesson.isFreePreview) "अगला लेसन" else "₹99 प्लान देखें",
                                maxLines = 1,
                            )
                            if (nextLesson.isFreePreview) {
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
