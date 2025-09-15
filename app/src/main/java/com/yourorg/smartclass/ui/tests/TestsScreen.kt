package com.yourorg.smartclass.ui.tests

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
import com.yourorg.smartclass.ui.components.StatTile
import com.yourorg.smartclass.ui.theme.Surface03
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Alarm
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material.icons.outlined.PlayCircleOutline

data class TestCard(val title: String, val difficulty: String, val minutes: Int, val questions: Int, val attempts: Int, val best: Int)

private val tests = listOf(
    TestCard("Calculus Fundamentals Quiz", "Medium", 30, 20, 2, 85),
    TestCard("Python Programming Assessment", "Hard", 45, 25, 1, 92),
    TestCard("English Grammar Test", "Easy", 20, 15, 0, 0)
)

@Composable
fun TestsContent() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Mock Tests", style = MaterialTheme.typography.titleLarge)
        Row(Modifier.fillMaxWidth().padding(top = 12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatTile("Avail", "4", Icons.Outlined.PlayCircleOutline, modifier = Modifier.weight(1f))
            StatTile("Comp", "2", Icons.Outlined.Assessment, modifier = Modifier.weight(1f))
            StatTile("Time", "155m", Icons.Outlined.Alarm, modifier = Modifier.weight(1f))
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(top = 12.dp)) {
            items(tests) { t ->
                Card(colors = CardDefaults.cardColors(containerColor = Surface03), shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.fillMaxWidth().padding(16.dp)) {
                        Text(t.title, style = MaterialTheme.typography.titleLarge)
                        Text("${t.minutes} minutes • ${t.questions} questions • ${t.attempts} attempts", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                        Text("Best Score: ${t.best}%", modifier = Modifier.padding(top = 8.dp))
                    }
                }
            }
        }
    }
}


