package com.example.project54

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine

class MainViewModel : ViewModel() {
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _isEnglishSelected = MutableStateFlow(true)
    val isEnglishSelected: StateFlow<Boolean> = _isEnglishSelected.asStateFlow()

    val filteredEmergencies = combine(searchQuery, isEnglishSelected) { query, _ ->
        val cleanedQuery = query.trim()
        if (cleanedQuery.isEmpty()) {
            EmergencyData.emergencies
        } else {
            EmergencyData.emergencies.filter {
                it.titleEn.contains(cleanedQuery, ignoreCase = true) ||
                    it.titleKn.contains(cleanedQuery, ignoreCase = true) ||
                    it.categoryEn.contains(cleanedQuery, ignoreCase = true) ||
                    it.categoryKn.contains(cleanedQuery, ignoreCase = true) ||
                    it.descriptionEn.contains(cleanedQuery, ignoreCase = true)
            }
        }
    }

    fun onSearchQueryChange(newQuery: String) {
        _searchQuery.value = newQuery
    }

    fun toggleLanguage() {
        _isEnglishSelected.value = !_isEnglishSelected.value
    }
}
