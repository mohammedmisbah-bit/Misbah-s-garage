package com.yourorg.smartclass.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import com.yourorg.smartclass.ui.theme.BrandBlue
import com.yourorg.smartclass.ui.theme.BrandPurple
import com.yourorg.smartclass.ui.theme.Surface03
import com.yourorg.smartclass.ui.theme.Typography

@Composable
fun HomeHero(modifier: Modifier = Modifier) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Surface03),
        shape = RoundedCornerShape(24.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.horizontalGradient(listOf(BrandBlue.copy(alpha = 0.12f), BrandPurple.copy(alpha = 0.12f)))
                )
                .padding(24.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text("Learn Anywhere, Anytime", style = Typography.displayLarge)
            Spacer(Modifier.height(12.dp))
            Text("Offline-first course player designed for rural and low-connectivity environments.")
            Spacer(Modifier.height(16.dp))
            Button(onClick = {}, contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)) {
                Text("Import Course")
            }
        }
    }
}

@Composable
fun CourseCard(modifier: Modifier = Modifier) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Surface03),
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("English Language Fundamentals", style = Typography.titleLarge)
            Spacer(Modifier.height(8.dp))
            Text("Building strong English language foundation")
            Spacer(Modifier.height(12.dp))
            Button(onClick = {}) { Text("Continue Learning") }
        }
    }
}

@Composable
fun HomeContent(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.Start) {
        HomeHero()
        Spacer(Modifier.height(16.dp))
        Text("Your Courses")
        Spacer(Modifier.height(8.dp))
        CourseCard()
    }
}

