package com.example.data

import kotlinx.coroutines.flow.Flow

class CourseRepository(
    private val database: AppDatabase,
) {
    private val progressDao = database.lessonProgressDao()
    private val checklistDao = database.checklistDao()
    private val profileDao = database.studentProfileDao()
    private val enrollmentDao = database.enrollmentRequestDao()

    val chapters: List<Chapter> = CourseCatalog.chapters
    val lessons: List<Lesson> = CourseCatalog.lessons
    val benefits: List<CourseBenefit> = CourseCatalog.benefits
    val faqs: List<FaqItem> = CourseCatalog.faqs

    fun observeProgress(): Flow<List<LessonProgressEntity>> = progressDao.observeAllProgress()

    fun observeChecklist(): Flow<List<ChecklistStateEntity>> = checklistDao.observeAllChecklistStates()

    fun observeProfile(): Flow<StudentProfileEntity?> = profileDao.observeProfile()

    fun observeEnrollmentRequest(): Flow<EnrollmentRequestEntity?> =
        enrollmentDao.observeEnrollmentRequest()

    suspend fun toggleLessonCompleted(lessonId: String) {
        val current = progressDao.getProgress(lessonId)
        val updated = LessonProgressEntity(
            lessonId = lessonId,
            isCompleted = !(current?.isCompleted ?: false),
            lastSlideIndex = current?.lastSlideIndex ?: 0,
            updatedAtMillis = System.currentTimeMillis(),
        )
        progressDao.upsertProgress(updated)
    }

    suspend fun saveLastSlide(lessonId: String, slideIndex: Int) {
        val current = progressDao.getProgress(lessonId)
        progressDao.upsertProgress(
            LessonProgressEntity(
                lessonId = lessonId,
                isCompleted = current?.isCompleted ?: false,
                lastSlideIndex = slideIndex,
                updatedAtMillis = System.currentTimeMillis(),
            ),
        )
    }

    suspend fun markLessonOpened(lessonId: String) {
        val profile = profileDao.getProfileOnce() ?: StudentProfileEntity()
        profileDao.upsertProfile(profile.copy(lastOpenedLessonId = lessonId))
    }

    suspend fun updateProfile(name: String, channelName: String, learningGoal: String) {
        val profile = profileDao.getProfileOnce() ?: StudentProfileEntity()
        profileDao.upsertProfile(
            profile.copy(
                name = name.trim().ifEmpty { "नया क्रिएटर" },
                channelName = channelName.trim(),
                learningGoal = learningGoal.trim().ifEmpty { "YouTube से शुरुआत करना" },
            ),
        )
    }

    suspend fun setChecklistItem(lessonId: String, itemIndex: Int, isChecked: Boolean) {
        checklistDao.upsertChecklistState(
            ChecklistStateEntity(
                key = "${lessonId}_$itemIndex",
                lessonId = lessonId,
                itemIndex = itemIndex,
                isChecked = isChecked,
            ),
        )
    }

    suspend fun submitEnrollmentRequest(
        fullName: String,
        phoneNumber: String,
        learningGoal: String,
    ) {
        enrollmentDao.upsertRequest(
            EnrollmentRequestEntity(
                fullName = fullName.trim(),
                phoneNumber = phoneNumber.trim(),
                learningGoal = learningGoal.trim(),
                status = EnrollmentStatus.PENDING_VERIFICATION.name,
                requestedAtMillis = System.currentTimeMillis(),
            ),
        )
    }

    suspend fun cancelEnrollmentRequest() {
        enrollmentDao.clearRequest()
    }
}
