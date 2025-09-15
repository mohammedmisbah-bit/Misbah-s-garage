package com.yourorg.smartclass.data

class CourseRepository(private val db: AppDatabase) {

    suspend fun getAllCourses(): List<Course> {
        return db.courseDao().getAll()
    }

    suspend fun insertCourses(vararg courses: Course) {
        db.courseDao().insertAll(*courses)
    }
}
