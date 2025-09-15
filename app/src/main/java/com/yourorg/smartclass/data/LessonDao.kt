package com.yourorg.smartclass.data

import androidx.room.*

@Dao
interface LessonDao {
    @Query("SELECT * FROM lessons WHERE courseId=:courseId")
    suspend fun getByCourse(courseId: String): List<Lesson>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg lessons: Lesson)
}
