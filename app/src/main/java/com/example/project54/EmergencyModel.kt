package com.example.project54

enum class Severity {
    Critical,
    Urgent,
    Monitor
}

data class Emergency(
    val id: Int,
    val titleEn: String,
    val titleKn: String,
    val categoryEn: String,
    val categoryKn: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val severity: Severity,
    val accent: Long,
    val steps: List<EmergencyStep>,
    val dosEn: List<String>,
    val dosKn: List<String>,
    val dontsEn: List<String>,
    val dontsKn: List<String>
)

data class EmergencyStep(
    val stepNumber: Int,
    val instructionEn: String,
    val instructionKn: String,
    val tipEn: String = "",
    val tipKn: String = ""
)

data class Hospital(
    val name: String,
    val address: String,
    val specialty: String,
    val note: String
)

data class KitItem(
    val nameEn: String,
    val nameKn: String,
    val noteEn: String,
    val noteKn: String
)
