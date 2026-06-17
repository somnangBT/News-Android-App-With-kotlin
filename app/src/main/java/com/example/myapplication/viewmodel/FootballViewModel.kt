package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.*
import com.example.myapplication.model.Match
import com.example.myapplication.repository.FootballRepository
import android.util.Log

class FootballViewModel : ViewModel() {

    private val repository = FootballRepository()

    var matches = mutableStateListOf<Match>()
        private set

    var isLoading = mutableStateOf(false)
        private set

    var errorMessage = mutableStateOf<String?>(null)
        private set

    init {
        getMatches()
    }

    fun getMatches() {
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null
            try {
                val response = repository.getMatches()
                Log.d("FootballViewModel", "Response Code: ${response.code}")
                
                matches.clear()
                if (response.code == 0) { 
                    if (response.data != null && response.data.isNotEmpty()) {
                        matches.addAll(response.data)
                    } else {
                        Log.d("FootballViewModel", "API empty, adding detailed mock data")
                        addMockData()
                    }
                } else {
                    errorMessage.value = "API Error: ${response.message}"
                    addMockData()
                }
            } catch (e: Exception) {
                Log.e("FootballViewModel", "Error fetching matches", e)
                errorMessage.value = "Connection Error: ${e.localizedMessage}"
                addMockData()
            } finally {
                isLoading.value = false
            }
        }
    }

    private fun addMockData() {
        // កែសម្រួល៖ ដក " " ចេញពីលេខពិន្ទុ និងបន្ថែមទិន្នន័យតាម JSON
        matches.add(
            Match(
                matchId = "446789925",
                leagueName = "USA Women's Premier Soccer League",
                homeName = "Minnesota Thunder Academy (W)",
                awayName = "Manitou FC (W)",
                homeScore = 4, // ជាប្រភេទ Int (គ្មាន " ")
                awayScore = 0,
                status = -1,
                homeRed = 0,
                awayRed = 0,
                homeYellow = 0,
                awayYellow = 1,
                homeCorner = 6,
                awayCorner = 0,
                weather = "Few Cloudy",
                temperature = "20°C"
            )
        )
        
        matches.add(
            Match(
                matchId = "343849929",
                leagueName = "USA USL League Two",
                homeName = "AC Houston Sur",
                awayName = "GFI Woodlands",
                homeScore = 3,
                awayScore = 8,
                status = -1,
                homeRed = 0,
                awayRed = 1,
                homeYellow = 1,
                awayYellow = 1,
                homeCorner = 1,
                awayCorner = 6,
                weather = "Cloudy",
                temperature = "27°C"
            )
        )
    }
}