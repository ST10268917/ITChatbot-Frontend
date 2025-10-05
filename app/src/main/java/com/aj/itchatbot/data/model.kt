package com.aj.itchatbot.data

data class GenerateRequest(val prompt: String)
data class GenerateResponse(val text: String, val citations: List<Any>?)

data class HolidayRequest(val userInput: String)
data class HolidayResponse(val itinerary: String)