package com.yourorg.smartclass.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.yourorg.smartclass.R
import com.yourorg.smartclass.data.AppDatabase
import kotlinx.coroutines.launch

class LessonActivity : AppCompatActivity() {

    private lateinit var adapter: LessonAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lesson)

        val courseId = intent.getStringExtra("courseId") ?: return

        val rvLessons = findViewById<RecyclerView>(R.id.rvLessons)
        adapter = LessonAdapter(emptyList())
        rvLessons.layoutManager = LinearLayoutManager(this)
        rvLessons.adapter = adapter

        loadLessons(courseId)
    }

    private fun loadLessons(courseId: String) {
        val db = AppDatabase.getInstance(this)
        lifecycleScope.launch {
            val lessons = db.lessonDao().getByCourse(courseId)
            adapter.updateData(lessons)
        }
    }
}
