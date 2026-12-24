package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.Chapter
import com.example.data.CourseBenefit
import com.example.data.CourseFilter
import com.example.data.CourseRepository
import com.example.data.EnrollmentRequestEntity
import com.example.data.FaqItem
import com.example.data.Lesson
import com.example.data.LessonProgressEntity
import com.example.data.StudentProfileEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CourseUiState(
    val chapters: List<Chapter> = emptyList(),
    val lessons: List<Lesson> = emptyList(),
    val benefits: List<CourseBenefit> = emptyList(),
    val faqs: List<FaqItem> = emptyList(),
    val progressMap: Map<String, LessonProgressEntity> = emptyMap(),
    val checkedChecklistKeys: Set<String> = emptySet(),
    val profile: StudentProfileEntity = StudentProfileEntity(),
    val enrollmentRequest: EnrollmentRequestEntity? = null,
    val selectedFilter: CourseFilter = CourseFilter.ALL,
    val selectedChapterId: String? = null,
) {
    val completedLessonIds: Set<String>
        get() = progressMap.values.filter { it.isCompleted }.map { it.lessonId }.toSet()

    val completedCount: Int
        get() = completedLessonIds.size

    val totalLessonsCount: Int
        get() = lessons.size

    val overallProgressFraction: Float
        get() = if (totalLessonsCount == 0) 0f else completedCount.toFloat() / totalLessonsCount.toFloat()

    val continueLesson: Lesson?
        get() {
            val lastId = profile.lastOpenedLessonId
            if (lastId != null) {
                val found = lessons.firstOrNull { it.id == lastId }
                if (found != null) return found
            }
            return lessons.firstOrNull { !completedLessonIds.contains(it.id) } ?: lessons.firstOrNull()
        }

    val filteredLessons: List<Lesson>
        get() = lessons.filter { lesson ->
            val chapterMatch = selectedChapterId == null || lesson.chapterId == selectedChapterId
            val filterMatch = when (selectedFilter) {
                CourseFilter.ALL -> true
                CourseFilter.FREE -> lesson.isFreePreview
                CourseFilter.COMPLETED -> completedLessonIds.contains(lesson.id)
                CourseFilter.PENDING -> !completedLessonIds.contains(lesson.id)
            }
            chapterMatch && filterMatch
        }
}

class CourseViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = CourseRepository(AppDatabase.getInstance(application))

    private val selectedFilterFlow = MutableStateFlow(CourseFilter.ALL)
    private val selectedChapterFlow = MutableStateFlow<String?>(null)

    val uiState: StateFlow<CourseUiState> = combine(
        repository.observeProgress(),
        repository.observeChecklist(),
        repository.observeProfile(),
        repository.observeEnrollmentRequest(),
        combine(selectedFilterFlow, selectedChapterFlow) { f, c -> f to c },
    ) { progressList, checklistList, profile, enrollment, filterAndChapter ->
        val progressMap = progressList.associateBy { it.lessonId }
        val checkedKeys = checklistList.filter { it.isChecked }.map { it.key }.toSet()
        CourseUiState(
            chapters = repository.chapters,
            lessons = repository.lessons,
            benefits = repository.benefits,
            faqs = repository.faqs,
            progressMap = progressMap,
            checkedChecklistKeys = checkedKeys,
            profile = profile ?: StudentProfileEntity(),
            enrollmentRequest = enrollment,
            selectedFilter = filterAndChapter.first,
            selectedChapterId = filterAndChapter.second,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CourseUiState(
            chapters = repository.chapters,
            lessons = repository.lessons,
            benefits = repository.benefits,
            faqs = repository.faqs,
        ),
    )

    fun setFilter(filter: CourseFilter) {
        selectedFilterFlow.value = filter
    }

    fun selectChapter(chapterId: String?) {
        selectedChapterFlow.value = chapterId
    }

    fun toggleLessonCompleted(lessonId: String) {
        viewModelScope.launch {
            repository.toggleLessonCompleted(lessonId)
        }
    }

    fun markLessonOpened(lessonId: String) {
        viewModelScope.launch {
            repository.markLessonOpened(lessonId)
        }
    }

    fun saveLastSlide(lessonId: String, slideIndex: Int) {
        viewModelScope.launch {
            repository.saveLastSlide(lessonId, slideIndex)
        }
    }

    fun toggleChecklistItem(lessonId: String, itemIndex: Int, currentlyChecked: Boolean) {
        viewModelScope.launch {
            repository.setChecklistItem(lessonId, itemIndex, !currentlyChecked)
        }
    }

    fun updateProfile(name: String, channelName: String, learningGoal: String) {
        viewModelScope.launch {
            repository.updateProfile(name, channelName, learningGoal)
        }
    }

    fun submitEnrollmentRequest(fullName: String, phoneNumber: String, learningGoal: String) {
        viewModelScope.launch {
            repository.submitEnrollmentRequest(fullName, phoneNumber, learningGoal)
            // Keep student profile name synced for better personalization
            val current = uiState.value.profile
            if (current.name == "नया क्रिएटर" && fullName.isNotBlank()) {
                repository.updateProfile(fullName, current.channelName, learningGoal.ifBlank { current.learningGoal })
            }
        }
    }

    fun cancelEnrollmentRequest() {
        viewModelScope.launch {
            repository.cancelEnrollmentRequest()
        }
    }
}
