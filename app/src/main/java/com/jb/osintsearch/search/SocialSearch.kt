package com.jb.osintsearch.search

import com.jb.osintsearch.model.SearchResultItem
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

/** Поиск упоминаний в соцсетях. */
class SocialSearch(private val connector: DatabaseConnector = DatabaseConnector()) {

    suspend fun search(query: String): List<SearchResultItem> = coroutineScope {
        ApiConfig.SOCIAL_PLATFORMS.map { platform ->
            async {
                val url = platform.baseUrl + platform.searchPath +
                    java.net.URLEncoder.encode(query, "UTF-8")
                val body = connector.apiGet(url)
                if (body.isNullOrBlank()) emptyList() else listOf(
                    SearchResultItem(
                        title = "${platform.name}: $query",
                        source = platform.name,
                        url = url,
                        snippet = "Упоминания в ${platform.name}",
                        category = "Соцсети",
                        score = 55
                    )
                )
            }
        }.flatMap { it.await() }
    }
}