package com.jb.osintsearch.search

import com.jb.osintsearch.model.FaceResultItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.Request
import okhttp3.RequestBody
import java.util.concurrent.TimeUnit

/** Поиск по лицу через внешний API (face recognition). */
class FaceSearchEngine(
    private val client: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()
) {
    suspend fun searchByImageBytes(imageBytes: ByteArray): List<FaceResultItem> =
        withContext(Dispatchers.IO) {
            runCatching {
                val body = RequestBody.create("image/jpeg".toMediaTypeOrNull(), imageBytes)
                val request = Request.Builder()
                    .url(ApiConfig.DEFAULT_FACE_URL)
                    .post(body)
                    .header("Authorization", "Bearer ${ApiConfig.FACE_API_KEY}")
                    .build()
                client.newCall(request).execute().use { resp ->
                    if (!resp.isSuccessful) return@use emptyList()
                    val json = resp.body?.string() ?: return@use emptyList()
                    parseFaceResponse(json)
                }
            }.getOrDefault(emptyList())
        }

    private fun parseFaceResponse(json: String): List<FaceResultItem> {
        // Простой парсинг без внешних зависимостей: извлекаем name/similarity/url регуляркой.
        val nameRe = Regex(""""name"\s*:\s*"([^"]+)"""")
        val simRe = Regex(""""similarity"\s*:\s*([0-9.]+)""")
        val urlRe = Regex(""""url"\s*:\s*"([^"]+)"""")
        val names = nameRe.findAll(json).map { it.groupValues[1] }.toList()
        val sims = simRe.findAll(json).map { it.groupValues[1].toFloatOrNull() ?: 0f }.toList()
        val urls = urlRe.findAll(json).map { it.groupValues[1] }.toList()
        return names.mapIndexed { i, n ->
            FaceResultItem(
                name = n,
                similarity = sims.getOrElse(i) { 0f },
                source = "FaceSearch",
                url = urls.getOrElse(i) { "" }
            )
        }
    }
}