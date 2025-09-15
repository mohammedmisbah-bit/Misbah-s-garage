package com.yourorg.smartclass.ui

import android.app.Application
import androidx.lifecycle.*
import com.yourorg.smartclass.data.AppDatabase
import com.yourorg.smartclass.data.Lesson
import com.yourorg.smartclass.data.LessonRepository
import kotlinx.coroutines.launch

class LessonViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = LessonRepository(AppDatabase.getInstance(application))

    private val _lessons = MutableLiveData<List<Lesson>>()
    val lessons: LiveData<List<Lesson>> = _lessons

    fun loadLessons(courseId: String) {
        viewModelScope.launch {
            _lessons.postValue(repo.getLessons(courseId))
        }
    }

    fun addSampleLessons(courseId: String) {
        viewModelScope.launch {
            repo.insertLessons(
                Lesson("l1", courseId, "Intro Audio", "audio", "/sdcard/lesson1.mp3", 120),
                Lesson("l2", courseId, "Slides Pack", "slides", "/sdcard/slides1.pdf", 0),
                Lesson("l3", courseId, "Video Clip", "video", "/sdcard/video1.mp4", 300)
            )
            loadLessons(courseId)
        }
    }
}
