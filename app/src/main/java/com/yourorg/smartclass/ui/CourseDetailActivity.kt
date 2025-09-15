package com.yourorg.smartclass.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.yourorg.smartclass.R

class CourseDetailActivity : AppCompatActivity() {

    private val viewModel: LessonViewModel by viewModels()
    private lateinit var adapter: LessonListAdapter
    private lateinit var courseId: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_course_detail)

        courseId = intent.getStringExtra("COURSE_ID") ?: ""

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        val courseTitle = findViewById<TextView>(R.id.courseTitle)
        val courseDescription = findViewById<TextView>(R.id.courseDescription)
        val lessonCount = findViewById<TextView>(R.id.lessonCount)
        val recycler: RecyclerView = findViewById(R.id.lessonsRecycler)
        val addBtn: Button = findViewById(R.id.addLessonsBtn)
        val emptyState = findViewById<TextView>(R.id.emptyLessonsState)

        // Set up toolbar
        toolbar.setNavigationOnClickListener { finish() }

        adapter = LessonListAdapter(emptyList()) { lesson ->
            val intent = Intent(this, LessonPlayerActivity::class.java)
            intent.putExtra("TYPE", lesson.type)
            intent.putExtra("PATH", lesson.filePath)
            startActivity(intent)
        }

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        viewModel.lessons.observe(this, Observer { list ->
            adapter.updateData(list)
            lessonCount.text = list.size.toString()
            emptyState.visibility = if (list.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        })

        addBtn.setOnClickListener {
            viewModel.addSampleLessons(courseId)
        }

        // Load course details and lessons
        loadCourseDetails()
        viewModel.loadLessons(courseId)
    }

    private fun loadCourseDetails() {
        // TODO: Load course details from database and update UI
        // For now, using placeholder data
    }
}
