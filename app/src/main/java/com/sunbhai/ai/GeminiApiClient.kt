
package com.sunbhai.ai.data

import com.sunbhai.ai.BuildConfig
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject
import java.io.IOException
import java.util.concurrent.TimeUnit

object GeminiApiClient {

    private val client = OkHttpClient.Builder()
        .callTimeout(60, TimeUnit.SECONDS)
        .build()

    fun sendMessage(
        message: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        val apiKey = BuildConfig.GEMINI_API_KEY

        if (apiKey.isBlank()) {
            onError("Gemini API Key नहीं मिली।")
            return
        }

        val requestJson = JSONObject().apply {
            put("contents", org.json.JSONArray().put(
                JSONObject().put(
                    "parts",
                    org.json.JSONArray().put(
                        JSONObject().put("text", message)
                    )
                )
            ))
        }

        val body = requestJson.toString()
            .toRequestBody("application/json".toMediaType())

        val request = Request.Builder()
            .url("https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent")
            .addHeader("x-goog-api-key", apiKey)
            .post(body)
            .build()

        Thread {
            try {
                client.newCall(request).execute().use { response ->
                    val responseText = response.body?.string().orEmpty()

                    if (!response.isSuccessful) {
                        throw IOException("API Error ${response.code}: $responseText")
                    }

                    val json = JSONObject(responseText)
                    val answer = json
                        .getJSONArray("candidates")
                        .getJSONObject(0)
                        .getJSONObject("content")
                        .getJSONArray("parts")
                        .getJSONObject(0)
                        .getString("text")

                    android.os.Handler(android.os.Looper.getMainLooper()).post {
                        onSuccess(answer)
                    }
                }
            } catch (e: Exception) {
                android.os.Handler(android.os.Looper.getMainLooper()).post {
                    onError(e.message ?: "कुछ गलत हो गया।")
                }
            }
        }.start()
    }
}
