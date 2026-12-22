package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.EntityType

/** Детектор кадастрового номера участка (кадастровый номер: 77:01:0004001:123). */
class CadastrDetector : EntityDetector {
    private val pattern = Regex(
        """(?i)кадастров\w*\s*(?:номер|№)?\s*[:=]?\s*(\d{2}:\d{2}(?::\d{2,4}){1,2}:\d+)"""
    )

    override fun detect(text: String): List<DetectedEntity> =
        pattern.findAll(text).map { m ->
            DetectedEntity(
                type = EntityType.CADASTR,
                value = m.groupValues[1],
                context = m.value.trim(),
                confidence = 0.9f
            )
        }.toList()
}