package com.example.model

data class FruitInfo(
    val id: String,
    val nameHi: String,
    val nameEn: String,
    val hindiEmoji: String,
    val seasonalSuitability: FruitSeason,
    val healthBenefitsHi: String,
    val healthBenefitsEn: String,
    val waterPercentage: Int, // e.g., 92% for watermelon
    val vitamins: List<String>,
    val bestTimeToEatHi: String,
    val bestTimeToEatEn: String,
    val whyGoodTodayHi: String,
    val whyGoodTodayEn: String
)

enum class FruitSeason {
    SUMMER_HEAT,   // Best when high temp / heat
    WINTER_COLD,   // Best when cold / boosting immunity
    ALL_SEASON,    // Good anytime
    MONSOON        // Rainy season
}
