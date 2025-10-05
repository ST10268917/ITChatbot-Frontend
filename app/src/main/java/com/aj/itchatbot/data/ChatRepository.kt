package com.aj.itchatbot.data

class ChatRepository(
    private val api: ChatbotApi = NetworkModule.api
) {
    suspend fun ask(prompt: String): Result<String> = runCatching {
        val resp = api.generate(GenerateRequest(prompt))
        resp.text
    }

    suspend fun plan(userInput: String): Result<String> = runCatching {
        val resp = api.holiday(HolidayRequest(userInput))
        resp.itinerary
    }
}