package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.EntityType

/** Универсальный детектор логинов (никнеймы в кавычках, после @ и т.п.). */
class LoginDetector : EntityDetector {
    private val pattern = Regex("""(?i)логин\s*[:=]\s*["']?([A-Za-z0-9._\-]{3,32})""")

    override fun detect(text: String): List<DetectedEntity> =
        pattern.findAll(text).map { m ->
            DetectedEntity(
                type = EntityType.LOGIN,
                value = m.groupValues[1],
                context = m.value,
                confidence = 0.8f
            )
        }.toList()
}