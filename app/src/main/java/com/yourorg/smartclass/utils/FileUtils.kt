package com.yourorg.smartclass.utils

import java.io.File

object FileUtils {
    fun ensureDir(path: String): File {
        val dir = File(path)
        if (!dir.exists()) dir.mkdirs()
        return dir
    }
}
