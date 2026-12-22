package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.EntityType

/** Детектор Telegram-логинов (@username, t.me/...). */
class TelegramDetector : EntityDetector {
    private val pattern = Regex("""(?:@|t\.me/)([A-Za-z][A-Za-z0-9_]{4,31})""")

    override fun detect(text: String): List<DetectedEntity> =
        pattern.findAll(text).map { m ->
            val login = m.groupValues[1]
            DetectedEntity(
                type = EntityType.TELEGRAM,
                value = "@$login",
                context = m.value,
                confidence = 0.9f
            )
        }.toList()
}