package com.example.myapplication.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

data class NewsItem(
    val id: Int,
    val title: String,
    val description: String,
    val date: String,
    val source: String
)

class NewsViewModel : ViewModel() {
    val newsList = mutableStateListOf<NewsItem>()

    init {
        loadMockNews()
    }

    private fun loadMockNews() {
        newsList.clear()
        newsList.add(
            NewsItem(
                1,
                "ម្ចាស់ពាន Ballon d'Or ឆ្នាំនេះត្រូវបានរកឃើញហើយ",
                "Rodri គឺជាអ្នកឈ្នះពានរង្វាន់កីឡាករល្អបំផុតពិភពលោកប្រចាំឆ្នាំ ២០២៤ បន្ទាប់ពីជួយ Man City ឈ្នះ EPL...",
                "១ ម៉ោងមុន",
                "BBC Sport"
            )
        )
        newsList.add(
            NewsItem(
                2,
                "Real Madrid គ្រោងទិញខ្សែការពារថ្មីនៅខែមករា",
                "បន្ទាប់ពីមានកីឡាកររបួសច្រើន ក្លឹបអធិរាជសបានសម្លឹងឃើញកីឡាករ Trent Alexander-Arnold...",
                "៣ ម៉ោងមុន",
                "Fabrizio Romano"
            )
        )
        newsList.add(
            NewsItem(
                3,
                "លទ្ធផលយប់មិញ៖ Manchester United បន្តយកឈ្នះគូប្រកួត",
                "ក្រោមការដឹកនាំរបស់គ្រូបង្វឹកថ្មី បិសាចក្រហមបង្ហាញទម្រង់លេងយ៉ាងអស្ចារ្យដោយយកឈ្នះ ៣-០...",
                "៥ ម៉ោងមុន",
                "Sky Sports"
            )
        )
        newsList.add(
            NewsItem(
                4,
                "កម្ពុជាត្រៀមខ្លួនសម្រាប់ព្រឹត្តិការណ៍ AFF Championship",
                "ក្រុមជម្រើសជាតិកម្ពុជាកំពុងហ្វឹកហាត់យ៉ាងខ្លាំងក្លាដើម្បីត្រៀមប្រកួតក្នុងពូលជាមួយក្រុមខ្លាំងៗ...",
                "ម្សិលមិញ",
                "Sport News KH"
            )
        )
    }
}
