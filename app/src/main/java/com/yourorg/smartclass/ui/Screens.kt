package com.yourorg.smartclass.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.yourorg.smartclass.ui.home.HomeContent
import com.yourorg.smartclass.ui.live.LiveClassesContent
import com.yourorg.smartclass.ui.downloads.DownloadsContent
import com.yourorg.smartclass.ui.qna.QnaContent
import com.yourorg.smartclass.ui.tests.TestsContent
import com.yourorg.smartclass.ui.progress.ProgressContent
import com.yourorg.smartclass.ui.bookmarks.BookmarksContent

object Screens {
    @Composable fun HomeScreen() { HomeContent(modifier = Modifier.fillMaxSize().padding(8.dp)) }
    @Composable fun LiveScreen() { LiveClassesContent() }
    @Composable fun DownloadsScreen() { DownloadsContent() }
    @Composable fun QnAScreen() { QnaContent() }
    @Composable fun TestsScreen() { TestsContent() }
    @Composable fun ProgressScreen() { ProgressContent() }
    @Composable fun BookmarksScreen() { BookmarksContent() }
}

@Composable
private fun Simple(title: String) {
    Column(Modifier.fillMaxSize().padding(24.dp)) { Text(title) }
}


