package com.yourorg.smartclass.data

class LessonRepository(private val db: AppDatabase) {

    suspend fun getLessons(courseId: String): List<Lesson> {
        return db.lessonDao().getByCourse(courseId)
    }

    suspend fun insertLessons(vararg lessons: Lesson) {
        db.lessonDao().insertAll(*lessons)
    }
}
