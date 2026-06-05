package com.example.terminal.data

import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("aggs/ticker/AAPL/range/{timeframe}/2025-05-14/2026-05-14?adjusted=true&sort=desc&limit=50000&apiKey=hkfoprysJrj5ewO0D1ERVfJIFUtXAXah")

    suspend fun loadBars(
        @Path("timeframe") timeFrame: String
    ): Result
}