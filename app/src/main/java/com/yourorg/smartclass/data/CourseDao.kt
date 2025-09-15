package com.yourorg.smartclass.data

import androidx.room.*

@Dao
interface CourseDao {
    @Query("SELECT * FROM courses")
    suspend fun getAll(): List<Course>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg courses: Course)
}
