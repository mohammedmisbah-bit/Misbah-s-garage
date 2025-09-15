package com.yourorg.smartclass.ui.downloads

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.yourorg.smartclass.ui.components.GradientButton
import com.yourorg.smartclass.ui.components.LabeledChips
import com.yourorg.smartclass.ui.components.Section
import com.yourorg.smartclass.ui.theme.Surface03

data class DownloadItem(val title: String, val course: String, val duration: String, val size: String)

private val itemsData = listOf(
    DownloadItem("Introduction to Calculus", "Advanced Mathematics", "25 min", "180 MB")
)

@Composable
fun DownloadsContent() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Downloaded Lessons", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        Section("Filters", trailing = { LabeledChips(listOf("All", "Video", "Audio", "Pdf"), selected = "All", onSelected = {}) }) {}
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(top = 8.dp)) {
            items(itemsData) { item ->
                Card(colors = CardDefaults.cardColors(containerColor = Surface03), shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.fillMaxWidth().padding(16.dp)) {
                        Text(item.title, style = MaterialTheme.typography.titleLarge)
                        Text(item.course, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                        Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("${item.duration}   ${item.size}")
                            Row {
                                GradientButton(text = "Play", onClick = {})
                                IconButton(onClick = {}) { Icon(Icons.Outlined.Delete, contentDescription = "Delete") }
                            }
                        }
                    }
                }
            }
        }
    }
}


