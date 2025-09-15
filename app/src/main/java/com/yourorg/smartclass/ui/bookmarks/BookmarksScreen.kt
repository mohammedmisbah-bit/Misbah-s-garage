package com.yourorg.smartclass.ui.bookmarks

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.yourorg.smartclass.ui.components.LabeledChips
import com.yourorg.smartclass.ui.theme.Surface03

data class Bookmark(val kind: String, val title: String, val subject: String)

private val data = listOf(
    Bookmark("Lesson", "Introduction to Calculus", "Advanced Mathematics"),
    Bookmark("Lesson", "Quadratic Equations", "Advanced Mathematics"),
    Bookmark("Course", "Python Programming Fundamentals", "Computer Science")
)

@Composable
fun BookmarksContent() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Bookmarks", style = MaterialTheme.typography.titleLarge)
        Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("5 Total Bookmarks")
            LabeledChips(listOf("All", "Lesson", "Course", "Note"), selected = "All", onSelected = {})
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(top = 12.dp)) {
            items(data) { b ->
                Card(colors = CardDefaults.cardColors(containerColor = Surface03), shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.fillMaxWidth().padding(16.dp)) {
                        Text(b.title, style = MaterialTheme.typography.titleLarge)
                        Text(b.subject, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                        Text(b.kind, modifier = Modifier.padding(top = 8.dp))
                    }
                }
            }
        }
    }
}


