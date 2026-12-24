package com.example.data

import androidx.annotation.DrawableRes
import androidx.room.Entity
import androidx.room.PrimaryKey

enum class EnrollmentStatus {
    NONE,
    PENDING_VERIFICATION,
}

enum class CourseFilter(val label: String) {
    ALL("सभी"),
    FREE("मुफ़्त"),
    COMPLETED("पूर्ण"),
    PENDING("बाकी"),
}

data class LessonSlide(
    val title: String,
    val body: String,
    val tip: String,
)

data class Lesson(
    val id: String,
    val chapterId: String,
    val chapterNumber: Int,
    val lessonNumber: Int,
    val title: String,
    val shortSummary: String,
    val durationMinutes: Int,
    val isFreePreview: Boolean,
    @param:DrawableRes val thumbnailRes: Int,
    val slides: List<LessonSlide>,
    val keyTakeaways: List<String>,
    val actionChecklist: List<String>,
    val copyableTemplateTitle: String? = null,
    val copyableTemplate: String? = null,
    val youtubeSearchQuery: String,
) {
    val narrationScript: String
        get() = buildString {
            append(title)
            append(". ")
            append(shortSummary)
            append(" ")
            slides.forEachIndexed { index, slide ->
                append("कदम ")
                append(index + 1)
                append(": ")
                append(slide.title)
                append(". ")
                append(slide.body)
                append(" टिप: ")
                append(slide.tip)
                append(" ")
            }
        }
}

data class Chapter(
    val id: String,
    val number: Int,
    val title: String,
    val subtitle: String,
    @param:DrawableRes val artworkRes: Int,
)

data class CourseBenefit(
    val title: String,
    val description: String,
    val iconName: String,
)

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String,
)

// Room Entities for device-local persistence
@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val isCompleted: Boolean = false,
    val lastSlideIndex: Int = 0,
    val updatedAtMillis: Long = System.currentTimeMillis(),
)

@Entity(tableName = "checklist_state")
data class ChecklistStateEntity(
    @PrimaryKey val key: String, // "${lessonId}_${index}"
    val lessonId: String,
    val itemIndex: Int,
    val isChecked: Boolean,
)

@Entity(tableName = "student_profile")
data class StudentProfileEntity(
    @PrimaryKey val id: Int = 1,
    val name: String = "नया क्रिएटर",
    val channelName: String = "",
    val learningGoal: String = "YouTube से शुरुआत करना",
    val lastOpenedLessonId: String? = null,
    val darkModePreferred: Boolean = false,
)

@Entity(tableName = "enrollment_request")
data class EnrollmentRequestEntity(
    @PrimaryKey val id: Int = 1,
    val fullName: String,
    val phoneNumber: String,
    val learningGoal: String,
    val planName: String = "पहला महीना — ₹99",
    val status: String = EnrollmentStatus.PENDING_VERIFICATION.name,
    val requestedAtMillis: Long = System.currentTimeMillis(),
)
