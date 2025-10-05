package com.aj.itchatbot.data

import retrofit2.http.Body
import retrofit2.http.POST

interface ChatbotApi {
    @POST("generate")
    suspend fun generate(@Body body: GenerateRequest): GenerateResponse

    @POST("holiday")
    suspend fun holiday(@Body body: HolidayRequest): HolidayResponse
}