package com.example.kalavidarabalagaapplication.data

/**
 * Data class representing a Folk Artist Troupe
 */
data class Artist(
    val id: Int,
    val name: String,
    val troupeName: String,
    val artForm: String,
    val district: String,
    val contactNumber: String,
    val description: String,
    val instruments: List<String>,
    val serviceArea: String,
    val memberCount: Int,
    val experience: String,
    val hasOwnSoundSystem: Boolean,
    val videoLinks: List<String>,
    val rating: Float,
    val performanceCount: Int,
    val leadArtist: String,
    val priceRange: String,
    val languages: List<String>,
    val availableForTravel: Boolean
)
