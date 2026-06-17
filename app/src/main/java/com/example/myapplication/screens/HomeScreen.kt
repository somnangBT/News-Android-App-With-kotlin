package com.example.myapplication.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.myapplication.Components.MatchCard
import com.example.myapplication.viewmodel.FootballViewModel

@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: FootballViewModel = viewModel()
) {
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(title = { Text("Football Scores", color = Color.White) }, backgroundColor = Color(0xFF6200EE))
        }
    ) { padding ->

        Column(modifier = Modifier
            .padding(padding)
            .fillMaxSize()) {
            
            // ប៊ូតុង Refresh
            Row(
                modifier = Modifier .fillMaxWidth() .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "រកឃើញមានការប្រគួត: ${viewModel.matches.size}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                )
                Button(onClick = { viewModel.getMatches() }) {
                    Text("សាកល្បងម្តងទៀត",color = Color.White)


                }
            }

            if (viewModel.isLoading.value) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else if (viewModel.errorMessage.value != null) {
                Box(modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp), contentAlignment = Alignment.Center) {
                    Text(
                        text = viewModel.errorMessage.value ?: "",
                        color = Color.Red,
                        fontSize = 16.sp
                    )
                }
            } else if (viewModel.matches.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = "No live matches right now.")
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(viewModel.matches) { match ->
                        // Pass navController to MatchCard to handle navigation to detail screen
                        MatchCard(match = match, navController = navController)
                    }
                }
            }
        }
    }
}
