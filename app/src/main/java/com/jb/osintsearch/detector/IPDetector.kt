package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.EntityType

/** Детектор IP-адресов и доменных имён. */
class IPDetector : EntityDetector {
    private val ipPattern = Regex(
        """\b((?:25[0-5]|2[0-4]\d|1\d\d|[1-9]?\d)\.){3}(?:25[0-5]|2[0-4]\d|1\d\d|[1-9]?\d)\b"""
    )
    private val domainPattern = Regex(
        """\b(?:https?://)?(?:[a-zA-Z0-9](?:[a-zA-Z0-9\-]{0,61}[a-zA-Z0-9])?\.)+[a-zA-Z]{2,}\b"""
    )

    override fun detect(text: String): List<DetectedEntity> {
        val result = mutableListOf<DetectedEntity>()
        ipPattern.findAll(text).forEach { m ->
            result += DetectedEntity(EntityType.IP, m.value, m.value, 0.95f)
        }
        domainPattern.findAll(text).forEach { m ->
            val v = m.value.removePrefix("http://").removePrefix("https://")
            result += DetectedEntity(EntityType.IP, v, m.value, 0.85f)
        }
        return result.distinctBy { it.value }
    }
}