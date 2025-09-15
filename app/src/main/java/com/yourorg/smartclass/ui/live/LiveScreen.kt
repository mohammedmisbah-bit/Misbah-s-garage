package com.yourorg.smartclass.ui.live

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
import com.yourorg.smartclass.ui.components.GradientButton
import com.yourorg.smartclass.ui.theme.Surface03

data class LiveSession(val title: String, val teacher: String, val time: String, val status: String)

private val sessions = listOf(
    LiveSession("Advanced Mathematics - Calculus", "Dr. Sarah Johnson", "10:00 AM - 11:30 AM", "live"),
    LiveSession("Computer Science Fundamentals", "Prof. Michael Chen", "2:00 PM - 3:30 PM", "upcoming"),
    LiveSession("English Literature Discussion", "Ms. Emily Rodriguez", "Tomorrow 4:00 PM - 5:00 PM", "scheduled")
)

@Composable
fun LiveClassesContent() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Live Classroom", style = MaterialTheme.typography.titleLarge)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(top = 12.dp)) {
            items(sessions) { s ->
                Card(colors = CardDefaults.cardColors(containerColor = Surface03), shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.fillMaxWidth().padding(16.dp)) {
                        Text(s.title, style = MaterialTheme.typography.titleLarge)
                        Text(s.teacher, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                        Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(s.time)
                            GradientButton(text = when (s.status) { "live" -> "Join Now"; "upcoming" -> "Join Soon"; else -> "Scheduled" }, onClick = {})
                        }
                    }
                }
            }
        }
    }
}


