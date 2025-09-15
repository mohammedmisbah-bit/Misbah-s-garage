package com.yourorg.smartclass.ui.progress

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.material.icons.outlined.AutoGraph
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.Schedule

@Composable
fun ProgressContent() {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Study Progress", style = MaterialTheme.typography.titleLarge)
        Row(Modifier.fillMaxWidth().padding(top = 12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatTile("Mins", "395", Icons.Outlined.Schedule, modifier = Modifier.weight(1f))
            StatTile("Lessons", "19", Icons.Outlined.Book, modifier = Modifier.weight(1f))
            StatTile("Streak", "7", Icons.Outlined.AutoGraph, modifier = Modifier.weight(1f))
        }
        Card(colors = CardDefaults.cardColors(containerColor = Surface03), shape = RoundedCornerShape(16.dp), modifier = Modifier.padding(top = 12.dp).fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Weekly Study Activity")
                Text("(chart placeholder)", modifier = Modifier.padding(top = 8.dp))
            }
        }
        Card(colors = CardDefaults.cardColors(containerColor = Surface03), shape = RoundedCornerShape(16.dp), modifier = Modifier.padding(top = 12.dp).fillMaxWidth()) {
            Column(Modifier.padding(16.dp)) {
                Text("Achievements")
                Text("First Steps, Study Streak", modifier = Modifier.padding(top = 8.dp))
            }
        }
    }
}


