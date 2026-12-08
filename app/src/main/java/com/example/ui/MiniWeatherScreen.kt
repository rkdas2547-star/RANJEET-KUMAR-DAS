package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.ActiveAiType
import com.example.ui.components.AppAiSheet
import com.example.ui.components.BilingualHeader
import com.example.ui.components.CitySelectionDialog
import com.example.ui.components.DateFestivalCard
import com.example.ui.components.DualAiBottomBar
import com.example.ui.components.ForecastCards
import com.example.ui.components.FruitsHealthCard
import com.example.ui.components.ProblemSolverAiSheet
import com.example.ui.components.SunHeatColdGauges

@Composable
fun MiniWeatherScreen(
    viewModel: WeatherViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val selectedCity by viewModel.selectedCity.collectAsState()
    val weatherState by viewModel.weatherUiState.collectAsState()
    val todayDateInfo by viewModel.todayDateInfo.collectAsState()
    val heatStatus by viewModel.heatStatus.collectAsState()
    val coldStatus by viewModel.coldStatus.collectAsState()
    val fruitAdvice by viewModel.fruitAdvice.collectAsState()
    val isHindiPrimary by viewModel.isHindiPrimary.collectAsState()
    val activeAi by viewModel.activeAi.collectAsState()
    val appAiMessages by viewModel.appAiChat.collectAsState()
    val problemSolverMessages by viewModel.problemSolverChat.collectAsState()
    val isAiLoading by viewModel.isAiLoading.collectAsState()

    var showCityDialog by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .testTag("mini_weather_scaffold"),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            BilingualHeader(
                currentCity = selectedCity,
                isHindiPrimary = isHindiPrimary,
                isLoading = weatherState is WeatherUiState.Loading,
                onSelectCityClick = { showCityDialog = true },
                onToggleLanguage = { viewModel.toggleLanguage() },
                onRefresh = { viewModel.refreshWeather() }
            )
        },
        bottomBar = {
            DualAiBottomBar(
                onOpenAppAi = { viewModel.openAi(ActiveAiType.APP_AI) },
                onOpenProblemSolver = { viewModel.openAi(ActiveAiType.PROBLEM_SOLVER) }
            )
        },
        containerColor = Color(0xFFF6F8FA)
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // 1. DATE, DAY & FESTIVAL CARD (हिंदी व इंग्लिश में)
                DateFestivalCard(
                    dateInfo = todayDateInfo,
                    isHindiPrimary = isHindiPrimary
                )

                // 2. WEATHER & GAUGES CONTENT
                when (val state = weatherState) {
                    is WeatherUiState.Loading -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                CircularProgressIndicator(color = Color(0xFF0288D1))
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = if (isHindiPrimary) "मौसम डेटा लोड हो रहा है..." else "Loading weather data...",
                                    fontSize = 13.sp,
                                    color = Color(0xFF64748B)
                                )
                            }
                        }
                    }

                    is WeatherUiState.Success -> {
                        val weather = state.weather

                        // SUN CELSIUS, HEAT & COLD GAUGES
                        SunHeatColdGauges(
                            weather = weather,
                            heatStatus = heatStatus,
                            coldStatus = coldStatus,
                            isHindiPrimary = isHindiPrimary
                        )

                        // HEALTH & FRUITS CARD
                        FruitsHealthCard(
                            fruitAdvice = fruitAdvice,
                            isHindiPrimary = isHindiPrimary
                        )

                        // FORECAST CARDS
                        ForecastCards(
                            hourly = weather.hourlyForecast,
                            daily = weather.dailyForecast,
                            isHindiPrimary = isHindiPrimary
                        )
                    }

                    is WeatherUiState.Error -> {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "डेटा लोड करने में समस्या: ${state.message}",
                                color = Color.Red,
                                fontSize = 13.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    // City Selection Dialog
    if (showCityDialog) {
        CitySelectionDialog(
            currentCity = selectedCity,
            onCitySelected = { city ->
                viewModel.selectCity(city)
            },
            onDismiss = { showCityDialog = false }
        )
    }

    // Left AI: App AI Sheet
    if (activeAi == ActiveAiType.APP_AI) {
        AppAiSheet(
            messages = appAiMessages,
            isLoading = isAiLoading,
            onSendMessage = { prompt -> viewModel.sendAppAiMessage(prompt) },
            onClearChat = { viewModel.clearAppAiHistory() },
            onDismiss = { viewModel.closeAi() }
        )
    }

    // Right AI: Problem Solver AI Sheet
    if (activeAi == ActiveAiType.PROBLEM_SOLVER) {
        ProblemSolverAiSheet(
            messages = problemSolverMessages,
            isLoading = isAiLoading,
            onSendMessage = { prompt -> viewModel.sendProblemSolverMessage(prompt) },
            onClearChat = { viewModel.clearProblemSolverHistory() },
            onDismiss = { viewModel.closeAi() }
        )
    }
}
