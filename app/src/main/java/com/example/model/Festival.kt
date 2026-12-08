package com.example.model

data class Festival(
    val id: String,
    val nameHi: String,
    val nameEn: String,
    val dateDisplayHi: String,
    val dateDisplayEn: String,
    val month: Int, // 1 to 12
    val day: Int,   // 1 to 31
    val isToday: Boolean = false,
    val tithiHi: String,
    val tithiEn: String,
    val significanceHi: String,
    val significanceEn: String,
    val celebrationHi: String,
    val celebrationEn: String,
    val category: FestivalCategory = FestivalCategory.TRADITIONAL
)

enum class FestivalCategory {
    TRADITIONAL,
    NATIONAL,
    SEASONAL,
    INTERNATIONAL
}
