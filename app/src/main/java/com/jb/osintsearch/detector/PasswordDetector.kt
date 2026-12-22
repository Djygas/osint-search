package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.EntityType

/** Детектор паролей в тексте (password=..., pwd: ...). */
class PasswordDetector : EntityDetector {
    private val pattern = Regex(
        """(?i)(?:password|пароль|pwd|pass)\s*[:=]\s*["']?([^\s"',;]{4,64})"""
    )

    override fun detect(text: String): List<DetectedEntity> =
        pattern.findAll(text).map { m ->
            DetectedEntity(
                type = EntityType.PASSWORD,
                value = m.groupValues[1],
                context = m.value,
                confidence = 0.85f
            )
        }.toList()
}