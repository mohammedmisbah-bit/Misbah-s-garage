package com.yourorg.smartclass.ui.qna

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.yourorg.smartclass.ui.theme.Surface03

data class Question(val title: String, val desc: String, val tags: List<String>, val status: String)

private val questions = listOf(
    Question(
        "How do I solve complex differential equations?",
        "I'm struggling with second-order differential equations with constant coefficients.",
        listOf("calculus", "differential-equations", "mathematics"),
        "Resolved"
    )
)

@Composable
fun QnaContent() {
    val tab = remember { mutableIntStateOf(0) }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Q&A Forum", style = MaterialTheme.typography.titleLarge)
            Button(onClick = {}) { Text("Ask Question") }
        }
        TabRow(selectedTabIndex = tab.intValue, modifier = Modifier.padding(top = 12.dp)) {
            listOf("Recent", "Popular", "Unanswered", "Resolved").forEachIndexed { index, title ->
                Tab(selected = tab.intValue == index, onClick = { tab.intValue = index }, text = { Text(title) })
            }
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(top = 12.dp)) {
            items(questions) { q ->
                Card(colors = CardDefaults.cardColors(containerColor = Surface03), shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.fillMaxWidth().padding(16.dp)) {
                        Text(q.title, style = MaterialTheme.typography.titleLarge)
                        Text(q.desc, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                        Text(q.tags.joinToString("  "), modifier = Modifier.padding(top = 8.dp))
                        Text(q.status, modifier = Modifier.padding(top = 8.dp))
                    }
                }
            }
        }
    }
}


