package com.yourorg.smartclass.utils

import android.content.Context
import com.yourorg.smartclass.data.*
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import net.lingala.zip4j.ZipFile
import java.io.File

object ImportHelper {

    suspend fun importPackage(context: Context, zipPath: String) = withContext(Dispatchers.IO) {
        val db = AppDatabase.getInstance(context)
        val targetDir = File(context.filesDir, "imported")
        if (!targetDir.exists()) targetDir.mkdirs()

        // Unzip
        val zipFile = ZipFile(zipPath)
        zipFile.extractAll(targetDir.absolutePath)

        // Parse manifest
        val manifestFile = File(targetDir, "manifest.json")
        val manifestJson = manifestFile.readText()
        val manifest = Gson().fromJson(manifestJson, ManifestData::class.java)

        // Map lessons with resolved absolute media paths
        val resolvedLessons = manifest.lessons.map { lesson ->
            val mediaFile = File(targetDir, lesson.filePath)
            lesson.copy(filePath = mediaFile.absolutePath)
        }

        // Insert into DB
        db.courseDao().insertAll(manifest.course)
        db.lessonDao().insertAll(*resolvedLessons.toTypedArray())
    }
}

// Helper data model
data class ManifestData(
    val course: Course,
    val lessons: List<Lesson>
)
