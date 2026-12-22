package com.jb.osintsearch.search

import com.jb.osintsearch.model.SocialPlatform

/** Конфигурация внешних API и источников. */
object ApiConfig {
    // Ключи подставляйте свои; пустые строки отключают источник.
    const val HLR_API_KEY = ""            // API определения оператора/региона
    const val REVERSE_GEO_API_KEY = ""    // reverse-геокодинг
    const val FACE_API_KEY = ""           // поиск по лицу

    const val DEFAULT_HLR_URL = "https://api.basedata.ru/numberlookup/v1/lookup"
    const val DEFAULT_FACE_URL = "https://api.face-search.example.com/v1/search"

    val SOCIAL_PLATFORMS = listOf(
        SocialPlatform("VK", "https://vk.com", "search?c[q]="),
        SocialPlatform("OK", "https://ok.ru", "search?st.q="),
        SocialPlatform("GitHub", "https://github.com", "search?q="),
        SocialPlatform("Reddit", "https://www.reddit.com", "search?q="),
        SocialPlatform("Habr", "https://habr.com", "search?q="),
        SocialPlatform("Avito", "https://www.avito.ru", "search/?q=")
    )

    val LEAKED_DBS = listOf(
        "https://leak.database.example.com/api/search?q=",
        "https://haveibeenpwned.example.com/api/v2/breaches"
    )

    val PUBLIC_REGISTRIES = listOf(
        "https://rosreestr.example.gov.ru/cadastr/search?q=",
        "https://egrul.nalog.example.ru/search?q=",
        "https://fedresurs.example.ru/search?q="
    )
}