package com.yourorg.smartclass.ui

import android.app.Application
import androidx.lifecycle.*
import com.yourorg.smartclass.data.*

import kotlinx.coroutines.launch

class CourseViewModel(application: Application) : AndroidViewModel(application) {

    private val repo: CourseRepository =
        CourseRepository(AppDatabase.getInstance(application))

    private val _courses = MutableLiveData<List<Course>>()
    val courses: LiveData<List<Course>> = _courses

    fun loadCourses() {
        viewModelScope.launch {
            _courses.postValue(repo.getAllCourses())
        }
    }

    fun addSampleCourses() {
        viewModelScope.launch {
            repo.insertCourses(
                Course("c1", "Math Basics", "Numbers & Operations", System.currentTimeMillis()),
                Course("c2", "English Intro", "Grammar & Reading", System.currentTimeMillis())
            )
            loadCourses()
        }
    }
}
