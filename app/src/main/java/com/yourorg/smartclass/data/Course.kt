package com.yourorg.smartclass.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "courses")
data class Course(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val lastUpdated: Long
)

@Entity(tableName = "lessons")
data class Lesson(
    @PrimaryKey val id: String,
    val courseId: String,
    val title: String,
    val type: String,   // "audio", "slides", "video"
    val filePath: String,
    val durationSec: Int
)
