package com.jb.osintsearch.search

import com.jb.osintsearch.model.SearchResultItem
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

/** Параллельный поиск по сущности во всех источниках. */
class SearchEngine(private val connector: DatabaseConnector = DatabaseConnector()) {

    suspend fun searchByEntity(value: String, category: String): List<SearchResultItem> =
        coroutineScope {
            val jobs = listOf(
                async { searchSocial(value) },
                async { searchLeakedDbs(value) },
                async { searchPublicRegistries(value, category) }
            )
            jobs.flatMap { it.await() }
                .distinctBy { it.url + "|" + it.title }
                .sortedByDescending { it.score }
        }

    private suspend fun searchSocial(query: String): List<SearchResultItem> = coroutineScope {
        ApiConfig.SOCIAL_PLATFORMS.map { platform ->
            async {
                val url = platform.baseUrl + platform.searchPath + encode(query)
                val body = connector.apiGet(url)
                if (body.isNullOrBlank()) emptyList() else listOf(
                    SearchResultItem(
                        title = "$platform: $query",
                        source = platform.name,
                        url = url,
                        snippet = "Результаты поиска в ${platform.name}",
                        category = "Соцсети",
                        score = 60
                    )
                )
            }
        }.flatMap { it.await() }
    }

    private suspend fun searchLeakedDbs(query: String): List<SearchResultItem> = coroutineScope {
        ApiConfig.LEAKED_DBS.map { base ->
            async {
                val url = base + encode(query)
                val body = connector.apiGet(url)
                if (body.isNullOrBlank()) emptyList() else listOf(
                    SearchResultItem(
                        title = "Утечка: $query",
                        source = "LeakedDB",
                        url = url,
                        snippet = "Найдено в базе утечек",
                        category = "Утечки",
                        score = 80
                    )
                )
            }
        }.flatMap { it.await() }
    }

    private suspend fun searchPublicRegistries(query: String, category: String): List<SearchResultItem> =
        coroutineScope {
            ApiConfig.PUBLIC_REGISTRIES.map { base ->
                async {
                    val url = base + encode(query)
                    val body = connector.apiGet(url)
                    if (body.isNullOrBlank()) emptyList() else listOf(
                        SearchResultItem(
                            title = "Реестр: $query",
                            source = "PublicRegistry",
                            url = url,
                            snippet = "Публичный реестр ($category)",
                            category = "Реестры",
                            score = 70
                        )
                    )
                }
            }.flatMap { it.await() }
        }

    private fun encode(s: String): String =
        java.net.URLEncoder.encode(s, "UTF-8").replace("+", "%20")
}