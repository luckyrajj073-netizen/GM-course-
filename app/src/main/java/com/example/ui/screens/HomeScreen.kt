package com.example.ui.screens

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import com.example.ui.CourseUiState
import com.example.ui.components.AnimatedCourseProgressBar
import com.example.ui.components.BenefitCard
import com.example.ui.components.BrandHeaderLogo
import com.example.ui.components.PreviewLessonTile
import com.example.ui.theme.AmberHighlight
import com.example.ui.theme.CreatorRed
import com.example.ui.theme.CreatorRedDeep
import com.example.ui.theme.DisplayLatinFontFamily
import com.example.ui.theme.StudioBlack
import com.example.ui.theme.StudioCharcoal
import com.example.ui.theme.StudioWhite
import com.example.ui.theme.WhatsAppGreen
import com.example.ui.util.AppIntents

@Composable
fun HomeScreen(
    uiState: CourseUiState,
    onJoinCourseClick: () -> Unit,
    onExploreCoursesClick: () -> Unit,
    onOpenLesson: (Lesson) -> Unit,
    onOpenSupport: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val freeLessons = uiState.lessons.filter { it.isFreePreview }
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
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            // Top Brand Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    BrandHeaderLogo(showSubtitle = true)
                    Surface(
                        modifier = Modifier
                            .testTag("header_price_chip")
                            .clip(RoundedCornerShape(50))
                            .clickable(onClick = onJoinCourseClick),
                        shape = RoundedCornerShape(50),
                        color = StudioBlack,
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Filled.AutoAwesome,
                                contentDescription = null,
                                tint = AmberHighlight,
                                modifier = Modifier.size(14.dp),
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "₹99 ऑफर",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = StudioWhite,
                            )
                        }
                    }
                }
            }

            // Hero Welcome Card
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("hero_banner_card"),
                    shape = RoundedCornerShape(24.dp),
                    color = StudioBlack,
                    shadowElevation = 6.dp,
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_creator_1798082464059),
                            contentDescription = stringResource(R.string.cd_hero_banner),
                            modifier = Modifier
                                .matchParentSize(),
                            contentScale = ContentScale.Crop,
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colorStops = arrayOf(
                                            0.0f to StudioBlack.copy(alpha = 0.94f),
                                            0.62f to StudioBlack.copy(alpha = 0.80f),
                                            1.0f to CreatorRedDeep.copy(alpha = 0.58f),
                                        ),
                                    ),
                                ),
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = CreatorRed.copy(alpha = 0.92f),
                            ) {
                                Text(
                                    text = stringResource(R.string.course_subtitle),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = StudioWhite,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "YouTube क्रिएटर बनें,\nअपने मोबाइल से!",
                                style = MaterialTheme.typography.headlineLarge.copy(
                                    lineHeight = 33.sp,
                                ),
                                color = StudioWhite,
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "ज़ीरो से चैनल बनाना, वीडियो एडिटिंग, थंबनेल, ग्रोथ और कमाई — सब कुछ आसान हिंदी में।",
                                style = MaterialTheme.typography.bodyMedium,
                                color = StudioWhite.copy(alpha = 0.86f),
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                HeroStatChip(text = "${uiState.chapters.size} अध्याय")
                                HeroStatChip(text = "${uiState.totalLessonsCount} लेसन")
                                HeroStatChip(text = "आसान हिंदी")
                            }
                            Spacer(modifier = Modifier.height(18.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Button(
                                    onClick = onJoinCourseClick,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(50.dp)
                                        .testTag("home_join_course_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = CreatorRed,
                                        contentColor = StudioWhite,
                                    ),
                                ) {
                                    Text(
                                        text = stringResource(R.string.cta_join_course),
                                        style = MaterialTheme.typography.labelLarge,
                                        maxLines = 1,
                                    )
                                }
                                OutlinedButton(
                                    onClick = onExploreCoursesClick,
                                    modifier = Modifier
                                        .height(50.dp)
                                        .testTag("home_explore_courses_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(1.dp, StudioWhite.copy(alpha = 0.55f)),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = StudioWhite),
                                ) {
                                    Text(
                                        text = "सिलेबस",
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Continue Learning Card
            if (continueLesson != null) {
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_continue_card")
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenLesson(continueLesson) },
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)),
                        tonalElevation = 1.dp,
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.School,
                                        contentDescription = null,
                                        tint = CreatorRed,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = stringResource(R.string.cta_continue_learning),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = CreatorRed,
                                    )
                                }
                                Text(
                                    text = "${uiState.completedCount}/${uiState.totalLessonsCount} पूर्ण",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = continueLesson.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "अध्याय ${continueLesson.chapterNumber} • ${continueLesson.durationMinutes} मिनट",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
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
                                            modifier = Modifier.size(24.dp),
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            AnimatedCourseProgressBar(progress = uiState.overallProgressFraction)
                        }
                    }
                }
            }

            // Course Benefits Grid (2x2)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "हमारे खास फीचर्स",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = null,
                            tint = AmberHighlight,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        BenefitCard(
                            benefit = uiState.benefits[0],
                            modifier = Modifier.weight(1f),
                        )
                        BenefitCard(
                            benefit = uiState.benefits[1],
                            modifier = Modifier.weight(1f),
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        BenefitCard(
                            benefit = uiState.benefits[2],
                            modifier = Modifier.weight(1f),
                        )
                        BenefitCard(
                            benefit = uiState.benefits[3],
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            // Free Preview Lessons Carousel
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column {
                            Text(
                                text = "मुफ़्त प्रीव्यू लेसन",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                            Text(
                                text = "पहले सीखकर देखें, फिर पूरा कोर्स जॉइन करें",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable(onClick = onExploreCoursesClick),
                            color = Color.Transparent,
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "सभी देखें",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = CreatorRed,
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    tint = CreatorRed,
                                    modifier = Modifier.size(16.dp),
                                )
                            }
                        }
                    }
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(freeLessons, key = { it.id }) { lesson ->
                            PreviewLessonTile(
                                lesson = lesson,
                                isCompleted = uiState.completedLessonIds.contains(lesson.id),
                                onClick = { onOpenLesson(lesson) },
                            )
                        }
                    }
                }
            }

            // Pricing Highlight Banner
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_pricing_banner"),
                    shape = RoundedCornerShape(22.dp),
                    color = StudioCharcoal,
                    border = BorderStroke(1.dp, CreatorRed.copy(alpha = 0.55f)),
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "सीमित शुरुआत ऑफर",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = AmberHighlight,
                                    fontWeight = FontWeight.Bold,
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "GM Course पूरा एक्सेस",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = StudioWhite,
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "₹99",
                                    style = MaterialTheme.typography.headlineLarge.copy(
                                        fontFamily = DisplayLatinFontFamily,
                                        fontWeight = FontWeight.Bold,
                                    ),
                                    color = StudioWhite,
                                )
                                Text(
                                    text = "पहला महीना",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = StudioWhite.copy(alpha = 0.72f),
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        val perks = listOf(
                            "सभी 5 अध्याय और 12 प्रैक्टिकल लेसन",
                            "हिंदी ऑडियो नोट्स + कॉपी टेम्पलेट्स",
                            "पहले महीने के बाद ₹199/माह • कभी भी रद्द करें",
                        )
                        perks.forEach { perk ->
                            Row(
                                modifier = Modifier.padding(vertical = 3.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = Color(0xFF34D399),
                                    modifier = Modifier.size(16.dp),
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = perk,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = StudioWhite.copy(alpha = 0.88f),
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = onJoinCourseClick,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("home_offer_join_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CreatorRed,
                                contentColor = StudioWhite,
                            ),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Verified,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "सब्सक्रिप्शन विवरण और जॉइन करें",
                                style = MaterialTheme.typography.labelLarge,
                            )
                        }
                    }
                }
            }

            // What You Will Learn Quick List
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f)),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Outlined.MenuBook,
                                contentDescription = null,
                                tint = CreatorRed,
                                modifier = Modifier.size(20.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "इस कोर्स में आप क्या सीखेंगे?",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        val syllabusTopics = listOf(
                            "YouTube चैनल बनाना और सही सेटअप करना",
                            "मोबाइल से वीडियो शूट और एडिटिंग करना",
                            "क्लिक-योग्य थंबनेल, टाइटल और डिस्क्रिप्शन",
                            "वीडियो अपलोड, SEO, व्यूज़ और सब्सक्राइबर्स ग्रोथ",
                            "YouTube मोनेटाइजेशन और पैसे कमाने के तरीके",
                        )
                        syllabusTopics.forEachIndexed { idx, topic ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Surface(
                                    modifier = Modifier.size(24.dp),
                                    shape = CircleShape,
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "${idx + 1}",
                                            style = MaterialTheme.typography.labelSmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                fontFamily = DisplayLatinFontFamily,
                                            ),
                                            color = CreatorRed,
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = topic,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            }
                        }
                    }
                }
            }

            // WhatsApp Support Quick Bar
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_whatsapp_banner")
                        .clip(RoundedCornerShape(16.dp))
                        .clickable {
                            AppIntents.openWhatsAppSupport(
                                context,
                                "नमस्ते GM Course टीम! मुझे YouTube क्रिएटर कोर्स (₹99) के बारे में जानकारी चाहिए।",
                            )
                        },
                    shape = RoundedCornerShape(16.dp),
                    color = WhatsAppGreen.copy(alpha = 0.12f),
                    border = BorderStroke(1.dp, WhatsAppGreen.copy(alpha = 0.4f)),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            modifier = Modifier.size(42.dp),
                            shape = CircleShape,
                            color = WhatsAppGreen,
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.Chat,
                                    contentDescription = stringResource(R.string.cta_whatsapp_support),
                                    tint = StudioWhite,
                                    modifier = Modifier.size(22.dp),
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "कोई सवाल है? WhatsApp पर पूछें",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = "कोर्स या ₹99 ऑफर के लिए तुरंत मदद पाएं",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        OutlinedButton(
                            onClick = onOpenSupport,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, WhatsAppGreen),
                            modifier = Modifier.height(48.dp),
                        ) {
                            Text(
                                text = "सहायता",
                                color = WhatsAppGreen,
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun HeroStatChip(text: String) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = StudioWhite.copy(alpha = 0.14f),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            color = StudioWhite,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
        )
    }
}
