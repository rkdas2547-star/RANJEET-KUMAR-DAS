package com.example.model

data class WeatherInfo(
    val cityName: String,
    val stateOrCountry: String,
    val latitude: Double,
    val longitude: Double,
    val temperatureCelsius: Double,
    val feelsLikeCelsius: Double,
    val humidityPercentage: Int,
    val windSpeedKmh: Double,
    val uvIndex: Double,
    val weatherCode: Int,
    val weatherDescriptionHi: String,
    val weatherDescriptionEn: String,
    val weatherIcon: String,
    val isDay: Boolean,
    val sunrise: String,
    val sunset: String,
    val maxTempCelsius: Double,
    val minTempCelsius: Double,
    val hourlyForecast: List<HourlyWeather>,
    val dailyForecast: List<DailyWeather>,
    val lastUpdated: String
)

data class HourlyWeather(
    val time: String,
    val tempCelsius: Double,
    val weatherCode: Int,
    val uvIndex: Double
)

data class DailyWeather(
    val date: String,
    val dayNameHi: String,
    val dayNameEn: String,
    val maxTemp: Double,
    val minTemp: Double,
    val weatherCode: Int,
    val weatherDescriptionHi: String,
    val weatherDescriptionEn: String
)

data class HeatStatus(
    val levelHi: String,
    val levelEn: String,
    val heatIndexDescHi: String,
    val heatIndexDescEn: String,
    val sunIntensityHi: String,
    val sunIntensityEn: String,
    val uvCautionHi: String,
    val uvCautionEn: String,
    val alertSeverity: Int // 0: normal/cool, 1: mild, 2: hot, 3: extreme heatwave
)

data class ColdStatus(
    val levelHi: String,
    val levelEn: String,
    val coldDescHi: String,
    val coldDescEn: String,
    val windChillDescHi: String,
    val windChillDescEn: String,
    val winterCautionHi: String,
    val winterCautionEn: String,
    val coldSeverity: Int // 0: not cold/warm, 1: mild pleasant, 2: cold, 3: severe cold
)
