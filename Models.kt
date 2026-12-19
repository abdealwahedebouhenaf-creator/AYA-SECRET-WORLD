package com.abdelouahed.ayassecretworld.model

import androidx.compose.ui.graphics.vector.ImageVector

enum class AlbumCategory(val arabicLabel: String) {
    ALL("الكل"),
    AYA("صور آية"),
    ABDELOUAHED("صور عبد الواحد"),
    TOGETHER("صورنا معاً"),
    CATS("القطط"),
    MEMORIES("الذكريات")
}

data class MemoryPhoto(
    val id: String,
    val title: String,
    val caption: String,
    val dateText: String,
    val category: AlbumCategory,
    val localUri: String? = null,
    val placeholderKey: String? = null,
    val drawableRes: Int? = null
)

data class RoseMemory(
    val id: String,
    val title: String,
    val dateLabel: String,
    val shortMessage: String
)

data class TimelineMilestone(
    val date: String,
    val title: String,
    val description: String,
    val isFuturePlaceholder: Boolean = false
)

data class StoryChapter(
    val partLabel: String,
    val title: String,
    val body: String
)

data class SurpriseMessage(
    val id: String,
    val tag: String,
    val title: String,
    val content: String,
    val isSecret: Boolean = false
)

data class TraitCardItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector
)
