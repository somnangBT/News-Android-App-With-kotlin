package com.example.myapplication.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NewsScreen() {
    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "ព័ត៌មានបាល់ទាត់ថ្មីៗ",
            modifier = Modifier.padding(16.dp),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6200EE)
        )

        // ឧទាហរណ៍បញ្ជីព័ត៌មាន (Mock Data)
        val newsList = listOf(
            NewsItem("ម្ចាស់ពាន Ballon d'Or ឆ្នាំនេះត្រូវបានរកឃើញហើយ", "ព័ត៌មានលម្អិតអំពីការប្រកាសពានរង្វាន់..."),
            NewsItem("ការប្រកួតយប់មិញ Arsenal បំបាក់ Chelsea យ៉ាងចាស់ដៃ", "លទ្ធផល ៤ ទល់នឹង ០ ធ្វើឱ្យអ្នកគាំទ្រ..."),
            NewsItem("ទីផ្សារដោះដូរកីឡាកររដូវរងាចាប់ផ្តើមក្តៅគគុក", "ក្លឹបធំៗកំពុងសម្លឹងរកមើលខ្សែប្រយុទ្ធថ្មី...")
        )

        LazyColumn {
            items(newsList) { news ->
                NewsCard(news)
            }
        }
    }
}

data class NewsItem(val title: String, val description: String)

@Composable
fun NewsCard(news: NewsItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = 4.dp
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Default.Newspaper,
                contentDescription = null,
                tint = Color.Gray,
                modifier = Modifier.size(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = news.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = news.description, fontSize = 14.sp, color = Color.Gray)
            }
        }
    }
}
