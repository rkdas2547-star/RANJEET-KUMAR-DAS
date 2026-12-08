package com.example.model

data class ChatMessage(
    val id: String = java.util.UUID.randomUUID().toString(),
    val sender: ChatSender,
    val text: String,
    val timestamp: String = java.text.SimpleDateFormat("hh:mm a", java.util.Locale.getDefault()).format(java.util.Date()),
    val isError: Boolean = false,
    val suggestions: List<String> = emptyList()
)

enum class ChatSender {
    USER,
    APP_AI,
    PROBLEM_SOLVER_AI
}

enum class ActiveAiType {
    NONE,
    APP_AI,
    PROBLEM_SOLVER
}
