package com.yourorg.smartclass.ui

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.lifecycle.lifecycleScope
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.navigation.NavigationView
import com.google.android.material.button.MaterialButton
import com.yourorg.smartclass.R
import com.yourorg.smartclass.data.AppDatabase
import com.yourorg.smartclass.utils.ImportHelper
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var toolbar: MaterialToolbar
    private lateinit var rvCourses: RecyclerView
    private lateinit var adapter: CourseAdapter
    private lateinit var tvTotalCourses: TextView
    private lateinit var tvTotalLessons: TextView

    private val filePickerLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.data?.let { uri ->
                importPackage(uri)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupViews()
        setupDrawer()
        setupToolbar()
        setupRecyclerView()
        loadData()
    }

    private fun setupViews() {
        drawerLayout = findViewById(R.id.drawerLayout)
        navigationView = findViewById(R.id.navigationView)
        toolbar = findViewById(R.id.topAppBar)
        rvCourses = findViewById(R.id.rvCourses)
        tvTotalCourses = findViewById(R.id.tvTotalCourses)
        tvTotalLessons = findViewById(R.id.tvTotalLessons)
        
        val fab = findViewById<FloatingActionButton>(R.id.fab)
        val btnGetStarted = findViewById<MaterialButton>(R.id.btnGetStarted)
        
        fab.setOnClickListener { addSampleCourses() }
        btnGetStarted.setOnClickListener { addSampleCourses() }
    }

    private fun setupDrawer() {
        navigationView.setNavigationItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    // Already on home
                }
                R.id.nav_courses -> {
                    // Could navigate to courses list
                }
                R.id.nav_progress -> {
                    Toast.makeText(this, "Progress feature coming soon!", Toast.LENGTH_SHORT).show()
                }
                R.id.nav_settings -> {
                    Toast.makeText(this, "Settings feature coming soon!", Toast.LENGTH_SHORT).show()
                }
                R.id.nav_help -> {
                    Toast.makeText(this, "Help & Support coming soon!", Toast.LENGTH_SHORT).show()
                }
                R.id.nav_about -> {
                    Toast.makeText(this, "Smart Rural Classroom v1.0", Toast.LENGTH_SHORT).show()
                }
            }
            drawerLayout.closeDrawer(navigationView)
            true
        }
    }

    private fun setupToolbar() {
        toolbar.setNavigationOnClickListener {
            drawerLayout.openDrawer(navigationView)
        }
        
        toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_import -> { openFilePicker(); true }
                R.id.action_add_sample -> { addSampleCourses(); true }
                else -> false
            }
        }
    }

    private fun setupRecyclerView() {
        adapter = CourseAdapter(emptyList())
        rvCourses.layoutManager = LinearLayoutManager(this)
        rvCourses.adapter = adapter
    }

    private fun loadData() {
        val db = AppDatabase.getInstance(this)
        lifecycleScope.launch {
            val courses = db.courseDao().getAll()
            adapter.updateData(courses)
            
            // Update stats
            tvTotalCourses.text = courses.size.toString()
            val totalLessons = courses.sumOf { course ->
                db.lessonDao().getByCourse(course.id).size
            }
            tvTotalLessons.text = totalLessons.toString()
            
            // Show/hide empty state
            findViewById<TextView>(R.id.emptyState).visibility = 
                if (courses.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        }
    }

    private fun openFilePicker() {
        val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
            type = "application/zip"
            addCategory(Intent.CATEGORY_OPENABLE)
        }
        filePickerLauncher.launch(intent)
    }

    private fun importPackage(uri: Uri) {
        lifecycleScope.launch {
            try {
                val inputStream = contentResolver.openInputStream(uri)
                val tempFile = File(cacheDir, "temp_import.srclass")
                inputStream?.use { input ->
                    FileOutputStream(tempFile).use { output ->
                        input.copyTo(output)
                    }
                }

                ImportHelper.importPackage(this@MainActivity, tempFile.absolutePath)
                tempFile.delete()
                
                Toast.makeText(this@MainActivity, "Package imported successfully!", Toast.LENGTH_SHORT).show()
                loadData()
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Import failed: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun addSampleCourses() {
        val db = AppDatabase.getInstance(this)
        lifecycleScope.launch {
            db.courseDao().insertAll(
                com.yourorg.smartclass.data.Course("c1", "Math Basics", "Numbers & Operations", System.currentTimeMillis()),
                com.yourorg.smartclass.data.Course("c2", "English Intro", "Grammar & Reading", System.currentTimeMillis())
            )
            loadData()
        }
    }
}
