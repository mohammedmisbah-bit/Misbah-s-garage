package com.yourorg.smartclass.ui

import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import com.yourorg.smartclass.R
import java.io.File

class LessonPlayerActivity : AppCompatActivity() {

    private var mediaPlayer: MediaPlayer? = null
    private lateinit var type: String
    private lateinit var path: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lesson_player)

        type = intent.getStringExtra("TYPE") ?: ""
        path = intent.getStringExtra("PATH") ?: ""

        val info: TextView = findViewById(R.id.lessonInfo)
        val videoView: VideoView = findViewById(R.id.lessonVideo)

        when (type) {
            "audio" -> {
                info.text = "Playing audio..."
                mediaPlayer = MediaPlayer().apply {
                    setDataSource(path)
                    prepare()
                    start()
                }
            }
            "video" -> {
                info.text = "Playing video..."
                videoView.setVideoPath(path)
                videoView.start()
            }
            "slides" -> {
                info.text = "Opening PDF slides..."
                val file = File(path)
                val pdfUri = Uri.fromFile(file)
                val intent = Intent(Intent.ACTION_VIEW)
                intent.setDataAndType(pdfUri, "application/pdf")
                intent.flags = Intent.FLAG_ACTIVITY_NO_HISTORY
                startActivity(intent)
                finish()
            }
            else -> info.text = "Unsupported lesson type"
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
