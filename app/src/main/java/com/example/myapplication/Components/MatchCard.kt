package com.example.myapplication.Components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.model.Match

@Composable
fun MatchCard(match: Match, navController: NavController) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {
                // ចុចដើម្បីទៅកាន់អេក្រង់លម្អិត
                navController.navigate("matchDetail/${match.matchId}")
            },
        elevation = 4.dp,
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // League and Weather
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = match.leagueName ?: "Unknown League",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF6200EE),
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "${match.weather ?: ""} ${match.temperature ?: ""}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Scores and Teams
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Home Team
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = match.homeName ?: "Home", fontWeight = FontWeight.Medium, maxLines = 1)
                    Row {
                        if ((match.homeRed ?: 0) > 0) CardTag(text = "${match.homeRed}", color = Color.Red)
                        if ((match.homeYellow ?: 0) > 0) CardTag(text = "${match.homeYellow}", color = Color(0xFFFFC107))
                    }
                }

                // Score
                Text(
                    text = "${match.homeScore ?: 0} - ${match.awayScore ?: 0}",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )

                // Away Team
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = match.awayName ?: "Away", fontWeight = FontWeight.Medium, maxLines = 1)
                    Row {
                        if ((match.awayYellow ?: 0) > 0) CardTag(text = "${match.awayYellow}", color = Color(0xFFFFC107))
                        if ((match.awayRed ?: 0) > 0) CardTag(text = "${match.awayRed}", color = Color.Red)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Corners
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(text = "Corners: ${match.homeCorner ?: 0} - ${match.awayCorner ?: 0}", fontSize = 12.sp, color = Color.DarkGray)
            }

            Divider(modifier = Modifier.padding(vertical = 8.dp))

            // Prediction/Status
            val statusText = if (match.status == -1) "បានបញ្ចប់" else "ការបន្តផ្ទាល់"
            val prediction = when {
                (match.homeScore ?: 0) > (match.awayScore ?: 0) -> "អ្នកឈ្នះ: ${match.homeName}"
                (match.homeScore ?: 0) < (match.awayScore ?: 0) -> "អ្នកឈ្នះ: ${match.awayName}"
                else -> "ការទស្សទាយ: Draw"
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = statusText, color = if (match.status == -1) Color.Gray else Color.Red, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                Text(text = prediction, fontWeight = FontWeight.Bold, color = Color(0xFF388E3C), fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun CardTag(text: String, color: Color) {
    Box(
        modifier = Modifier
            .padding(2.dp)
            .background(color, RoundedCornerShape(2.dp))
            .padding(horizontal = 4.dp)
    ) {
        Text(text = text, color = Color.White, fontSize = 10.sp)
    }
}