package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.EntityType

/** Детектор ФИО (кириллица/латиница, 2-3 слова с заглавной буквы). */
class NameDetector : EntityDetector {
    private val pattern = Regex(
        """(?:[А-ЯЁ][а-яё]+(?:-[А-ЯЁ][а-яё]+)?)\s+(?:[А-ЯЁ][а-яё]+\s+)?[А-ЯЁ][а-яё]+"""
    )

    private val stopWords = setOf(
        "Это", "Как", "Если", "Когда", "После", "Перед", "Между", "Через", "Над", "Под"
    )

    override fun detect(text: String): List<DetectedEntity> =
        pattern.findAll(text)
            .filter { it.value !in stopWords }
            .map { m ->
                DetectedEntity(
                    type = EntityType.NAME,
                    value = m.value,
                    context = m.value,
                    confidence = 0.75f
                )
            }.toList()
}