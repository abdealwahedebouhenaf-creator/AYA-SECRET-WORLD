package com.abdelouahed.ayassecretworld.model

data class Memory(
    val title: String,
    val description: String,
    val date: String
)

data class SecretNote(
    val message: String,
    val date: String
)

data class Favorite(
    val name: String,
    val description: String
)
