package com.example

import com.example.data.FestivalRepository
import com.example.data.HealthFruitRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
  @Test
  fun testDateAndDayCalculations() {
    val today = FestivalRepository.getTodayDetails()
    assertNotNull(today.dayNameHi)
    assertNotNull(today.dayNameEn)
    assertTrue(today.dateFormattedHi.isNotBlank())
    assertTrue(today.dateFormattedEn.isNotBlank())
    assertTrue(today.hinduMonthHi.isNotBlank())
  }

  @Test
  fun testHealthFruitRecommendationsForHeatAndCold() {
    // When temperature is hot (35°C)
    val hotAdvice = HealthFruitRepository.getRecommendedFruits(35.0)
    assertTrue(hotAdvice.fruits.any { it.nameEn.contains("Watermelon") })

    // When temperature is cold (10°C)
    val coldAdvice = HealthFruitRepository.getRecommendedFruits(10.0)
    assertTrue(coldAdvice.fruits.any { it.nameEn.contains("Orange") || it.nameEn.contains("Amla") })
  }
}
