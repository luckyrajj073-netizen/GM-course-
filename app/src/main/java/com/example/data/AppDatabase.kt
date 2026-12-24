package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Dao
interface LessonProgressDao {
    @Query("SELECT * FROM lesson_progress")
    fun observeAllProgress(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress WHERE lessonId = :lessonId LIMIT 1")
    suspend fun getProgress(lessonId: String): LessonProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(progress: LessonProgressEntity)
}

@Dao
interface ChecklistDao {
    @Query("SELECT * FROM checklist_state")
    fun observeAllChecklistStates(): Flow<List<ChecklistStateEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertChecklistState(state: ChecklistStateEntity)
}

@Dao
interface StudentProfileDao {
    @Query("SELECT * FROM student_profile WHERE id = 1 LIMIT 1")
    fun observeProfile(): Flow<StudentProfileEntity?>

    @Query("SELECT * FROM student_profile WHERE id = 1 LIMIT 1")
    suspend fun getProfileOnce(): StudentProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: StudentProfileEntity)
}

@Dao
interface EnrollmentRequestDao {
    @Query("SELECT * FROM enrollment_request WHERE id = 1 LIMIT 1")
    fun observeEnrollmentRequest(): Flow<EnrollmentRequestEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertRequest(request: EnrollmentRequestEntity)

    @Query("DELETE FROM enrollment_request WHERE id = 1")
    suspend fun clearRequest()
}

@Database(
    entities = [
        LessonProgressEntity::class,
        ChecklistStateEntity::class,
        StudentProfileEntity::class,
        EnrollmentRequestEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun lessonProgressDao(): LessonProgressDao
    abstract fun checklistDao(): ChecklistDao
    abstract fun studentProfileDao(): StudentProfileDao
    abstract fun enrollmentRequestDao(): EnrollmentRequestDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "gm_course_db",
                ).build().also { INSTANCE = it }
            }
        }
    }
}
