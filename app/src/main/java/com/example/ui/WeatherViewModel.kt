package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.City
import com.example.data.CityRepository
import com.example.data.FestivalRepository
import com.example.data.GeminiService
import com.example.data.HealthFruitRepository
import com.example.data.TodayDateInfo
import com.example.data.WeatherFruitAdvice
import com.example.data.WeatherRepository
import com.example.model.ActiveAiType
import com.example.model.ChatMessage
import com.example.model.ChatSender
import com.example.model.ColdStatus
import com.example.model.HeatStatus
import com.example.model.WeatherInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface WeatherUiState {
    object Loading : WeatherUiState
    data class Success(val weather: WeatherInfo) : WeatherUiState
    data class Error(val message: String) : WeatherUiState
}

class WeatherViewModel : ViewModel() {

    private val _selectedCity = MutableStateFlow(CityRepository.defaultCities.first())
    val selectedCity: StateFlow<City> = _selectedCity.asStateFlow()

    private val _weatherUiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val weatherUiState: StateFlow<WeatherUiState> = _weatherUiState.asStateFlow()

    private val _todayDateInfo = MutableStateFlow(FestivalRepository.getTodayDetails())
    val todayDateInfo: StateFlow<TodayDateInfo> = _todayDateInfo.asStateFlow()

    private val _heatStatus = MutableStateFlow<HeatStatus?>(null)
    val heatStatus: StateFlow<HeatStatus?> = _heatStatus.asStateFlow()

    private val _coldStatus = MutableStateFlow<ColdStatus?>(null)
    val coldStatus: StateFlow<ColdStatus?> = _coldStatus.asStateFlow()

    private val _fruitAdvice = MutableStateFlow<WeatherFruitAdvice?>(null)
    val fruitAdvice: StateFlow<WeatherFruitAdvice?> = _fruitAdvice.asStateFlow()

    private val _isHindiPrimary = MutableStateFlow(true)
    val isHindiPrimary: StateFlow<Boolean> = _isHindiPrimary.asStateFlow()

    private val _activeAi = MutableStateFlow(ActiveAiType.NONE)
    val activeAi: StateFlow<ActiveAiType> = _activeAi.asStateFlow()

    private val _appAiChat = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(
                sender = ChatSender.APP_AI,
                text = "नमस्ते! मैं आपका 'ऐप एआई' (App AI) हूँ। 'मिनी वेदर' ऐप में अगर कोई भी खराबी आती है (जैसे मौसम अपडेट न होना, लोकेशन समस्या, बटन न चलना आदि), तो आप मुझसे पूछ सकते हैं कि इसे ठीक कैसे करें।"
            )
        )
    )
    val appAiChat: StateFlow<List<ChatMessage>> = _appAiChat.asStateFlow()

    private val _problemSolverChat = MutableStateFlow<List<ChatMessage>>(
        listOf(
            ChatMessage(
                sender = ChatSender.PROBLEM_SOLVER_AI,
                text = "नमस्ते! मैं आपका 'प्रॉब्लम सॉल्वर' (Problem Solver AI) हूँ। अपनी पढ़ाई के डाउट्स, किसी भी सवाल का हल, और पूरा सिलेबस/कोर्स समय पर खत्म करने का प्लान मुझसे पूछें!"
            )
        )
    )
    val problemSolverChat: StateFlow<List<ChatMessage>> = _problemSolverChat.asStateFlow()

    private val _isAiLoading = MutableStateFlow(false)
    val isAiLoading: StateFlow<Boolean> = _isAiLoading.asStateFlow()

    init {
        loadWeather(_selectedCity.value)
    }

    fun toggleLanguage() {
        _isHindiPrimary.value = !_isHindiPrimary.value
    }

    fun selectCity(city: City) {
        _selectedCity.value = city
        loadWeather(city)
    }

    fun refreshWeather() {
        loadWeather(_selectedCity.value)
    }

    fun openAi(type: ActiveAiType) {
        _activeAi.value = type
    }

    fun closeAi() {
        _activeAi.value = ActiveAiType.NONE
    }

    private fun loadWeather(city: City) {
        viewModelScope.launch {
            _weatherUiState.value = WeatherUiState.Loading
            val result = WeatherRepository.fetchWeather(city)
            result.onSuccess { weather ->
                _weatherUiState.value = WeatherUiState.Success(weather)

                // Calculate metrics
                val heat = WeatherRepository.calculateHeatStatus(
                    tempCelsius = weather.temperatureCelsius,
                    feelsLike = weather.feelsLikeCelsius,
                    uvIndex = weather.uvIndex
                )
                _heatStatus.value = heat

                val cold = WeatherRepository.calculateColdStatus(
                    tempCelsius = weather.temperatureCelsius,
                    minTemp = weather.minTempCelsius,
                    windSpeedKmh = weather.windSpeedKmh
                )
                _coldStatus.value = cold

                val fruits = HealthFruitRepository.getRecommendedFruits(weather.temperatureCelsius)
                _fruitAdvice.value = fruits

                _todayDateInfo.value = FestivalRepository.getTodayDetails()
            }.onFailure { err ->
                _weatherUiState.value = WeatherUiState.Error(err.message ?: "Failed to fetch weather")
            }
        }
    }

    fun sendAppAiMessage(prompt: String) {
        if (prompt.isBlank()) return
        val userMsg = ChatMessage(sender = ChatSender.USER, text = prompt)
        _appAiChat.value = _appAiChat.value + userMsg

        viewModelScope.launch {
            _isAiLoading.value = true
            val reply = GeminiService.askAppAi(prompt, _appAiChat.value)
            val aiMsg = ChatMessage(sender = ChatSender.APP_AI, text = reply)
            _appAiChat.value = _appAiChat.value + aiMsg
            _isAiLoading.value = false
        }
    }

    fun sendProblemSolverMessage(prompt: String) {
        if (prompt.isBlank()) return
        val userMsg = ChatMessage(sender = ChatSender.USER, text = prompt)
        _problemSolverChat.value = _problemSolverChat.value + userMsg

        viewModelScope.launch {
            _isAiLoading.value = true
            val reply = GeminiService.askProblemSolverAi(prompt, _problemSolverChat.value)
            val aiMsg = ChatMessage(sender = ChatSender.PROBLEM_SOLVER_AI, text = reply)
            _problemSolverChat.value = _problemSolverChat.value + aiMsg
            _isAiLoading.value = false
        }
    }

    fun clearAppAiHistory() {
        _appAiChat.value = listOf(
            ChatMessage(
                sender = ChatSender.APP_AI,
                text = "ऐप एआई चैट रीसेट कर दी गई है। कोई भी समस्या आए तो तुरंत पूछें!"
            )
        )
    }

    fun clearProblemSolverHistory() {
        _problemSolverChat.value = listOf(
            ChatMessage(
                sender = ChatSender.PROBLEM_SOLVER_AI,
                text = "प्रॉब्लम सॉल्वर चैट रीसेट कर दी गई है। अपनी पढ़ाई या कोर्स से जुड़ा नया सवाल पूछें!"
            )
        )
    }
}
