package com.example.examapplication.data.remote

import okhttp3.Interceptor
import okhttp3.Response

class SupabaseAuthInterceptor(
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            .addHeader("apikey", "sb_publishable_PaT3PV9OSyIrA7XKLbDXEQ_AQmLIbqR")
            .addHeader("Authorization", "Bearer sb_publishable_PaT3PV9OSyIrA7XKLbDXEQ_AQmLIbqR")
            .addHeader("Content-Type", "application/json")
            .build()
        return chain.proceed(request)
    }
}