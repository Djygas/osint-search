package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.EntityType

/** Детектор номеров телефонов (RU/международный формат). */
class PhoneDetector : EntityDetector {
    private val pattern = Regex(
        """(?<!\d)(?:\+?7|8)?[\s(-]?(\d{3})[\s)-]?(\d{3})[\s-]?(\d{2})[\s-]?(\d{2})(?!\d)"""
    )

    override fun detect(text: String): List<DetectedEntity> =
        pattern.findAll(text).map { m ->
            val digits = m.value.filter { it.isDigit() }
            val normalized = when {
                digits.length == 11 && digits.startsWith("8") -> "+7" + digits.drop(1)
                digits.length == 10 -> "+7$digits"
                else -> "+" + digits
            }
            DetectedEntity(
                type = EntityType.PHONE,
                value = normalized,
                context = m.value.trim(),
                confidence = 0.95f
            )
        }.toList()
}