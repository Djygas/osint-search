package com.jb.osintsearch.model

/** Обнаруженная в тексте сущность. */
data class DetectedEntity(
    val type: EntityType,
    val value: String,
    val context: String = "",
    val confidence: Float = 0.8f
)

/** Результат одного поискового запроса. */
data class SearchResultItem(
    val title: String,
    val source: String,
    val url: String = "",
    val snippet: String = "",
    val category: String = "Общее",
    val score: Int = 0
)

/** Результат поиска по лицу. */
data class FaceResultItem(
    val name: String,
    val similarity: Float,
    val source: String,
    val url: String = "",
    val avatarUrl: String = ""
)

/** Полный отчёт по тексту. */
data class SearchReport(
    val input: String,
    val entities: List<DetectedEntity>,
    val results: List<SearchResultItem>,
    val faceResults: List<FaceResultItem> = emptyList(),
    val timestamp: Long = System.currentTimeMillis()
)

/** Платформа соцсети для поиска. */
data class SocialPlatform(
    val name: String,
    val baseUrl: String,
    val searchPath: String
)