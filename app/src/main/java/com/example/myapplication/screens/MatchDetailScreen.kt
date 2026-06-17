package com.example.myapplication.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
fun MatchDetailScreen(navController: NavController, match: Match?) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ព័ត៌មានលម្អិតការប្រកួត") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                backgroundColor = Color(0xFF6200EE),
                contentColor = Color.White
            )
        }
    ) { padding ->
        if (match == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("រកមិនឃើញទិន្នន័យ")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header: League & Status
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = 4.dp,
                    shape = RoundedCornerShape(12.dp),
                    backgroundColor = Color(0xFFF5F5F5)
                ) {
                    Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = match.leagueName ?: "", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF6200EE))
                        Text(text = "រដូវកាល: ${match.season ?: "N/A"}", fontSize = 14.sp)
                        Text(
                            text = if (match.status == -1) "បានបញ្ចប់" else "កំពុងលេង",
                            color = if (match.status == -1) Color.Gray else Color.Red,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Score Section
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TeamInfo(name = match.homeName ?: "", score = match.homeScore ?: 0, red = match.homeRed ?: 0, yellow = match.homeYellow ?: 0)
                    Text(text = "VS", fontWeight = FontWeight.ExtraBold, fontSize = 24.sp)
                    TeamInfo(name = match.awayName ?: "", score = match.awayScore ?: 0, red = match.awayRed ?: 0, yellow = match.awayYellow ?: 0)
                }

                Spacer(modifier = Modifier.height(24.dp))
                Divider()
                Spacer(modifier = Modifier.height(16.dp))

                // Detailed Stats
                Text(text = "ស្ថិតិការប្រកួត", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                
                DetailRow("ពិន្ទុតង់ទី១", "${match.homeHalfScore ?: 0} - ${match.awayHalfScore ?: 0}")
                DetailRow("ជ្រុង (Corner)", "${match.homeCorner ?: 0} - ${match.awayCorner ?: 0}")
                DetailRow("អាកាសធាតុ", match.weather ?: "N/A")
                DetailRow("សីតុណ្ហភាព", match.temperature ?: "N/A")
                DetailRow("ទីតាំង", match.location ?: "មិនបញ្ជាក់")
                DetailRow("ម៉ោងប្រកួត", match.matchTime?.toString() ?: "N/A")
                DetailRow("Lineup", if (match.hasLineup == true) "មាន" else "មិនទាន់មាន")
                DetailRow("VAR", match.videoAssistantReferee ?: "គ្មាន")
                
                Spacer(modifier = Modifier.height(24.dp))
                
                // Prediction Box
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    backgroundColor = Color(0xFFE8F5E9),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = "ការវិភាគលទ្ធផល", fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32))
                        val result = when {
                            (match.homeScore ?: 0) > (match.awayScore ?: 0) -> "ជ័យជំនះបានទៅលើក្រុមម្ចាស់ផ្ទះ ${match.homeName}"
                            (match.homeScore ?: 0) < (match.awayScore ?: 0) -> "ជ័យជំនះបានទៅលើក្រុមភ្ញៀវ ${match.awayName}"
                            else -> "លទ្ធផលស្មើគ្នា"
                        }
                        Text(text = result)
                    }
                }
            }
        }
    }
}

@Composable
fun TeamInfo(name: String, score: Int, red: Int, yellow: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(120.dp)) {
        Text(text = name, fontWeight = FontWeight.Bold, maxLines = 2, fontSize = 14.sp)
        Text(text = score.toString(), fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)
        Row {
            if (red > 0) StatTag(text = "R: $red", color = Color.Red)
            if (yellow > 0) StatTag(text = "Y: $yellow", color = Color(0xFFFFC107))
        }
    }
}

@Composable
fun StatTag(text: String, color: Color) {
    Box(
        modifier = Modifier
            .padding(2.dp)
            .background(color, RoundedCornerShape(4.dp))
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Text(text = text, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = Color.Gray)
        Text(text = value, fontWeight = FontWeight.Medium)
    }
}
