package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.EntityType

/** Детектор email-адресов. */
class EmailDetector : EntityDetector {
    private val pattern = Regex(
        """[A-Za-z0-9._%+\-]+@[A-Za-z0-9.\-]+\.[A-Za-z]{2,}"""
    )

    override fun detect(text: String): List<DetectedEntity> =
        pattern.findAll(text).map { m ->
            DetectedEntity(
                type = EntityType.EMAIL,
                value = m.value.lowercase(),
                context = m.value,
                confidence = 0.97f
            )
        }.toList()
}