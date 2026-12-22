package com.jb.osintsearch.search

import com.jb.osintsearch.model.SearchResultItem
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

/** Поиск по базам утечек данных. */
class LeakedDatabaseSearch(private val connector: DatabaseConnector = DatabaseConnector()) {

    suspend fun search(query: String): List<SearchResultItem> = coroutineScope {
        ApiConfig.LEAKED_DBS.map { base ->
            async {
                val url = base + java.net.URLEncoder.encode(query, "UTF-8")
                val body = connector.apiGet(url)
                if (body.isNullOrBlank()) emptyList() else listOf(
                    SearchResultItem(
                        title = "Утечка данных: $query",
                        source = "LeakedDB",
                        url = url,
                        snippet = "Совпадение в базе утечек",
                        category = "Утечки",
                        score = 85
                    )
                )
            }
        }.flatMap { it.await() }
    }
}