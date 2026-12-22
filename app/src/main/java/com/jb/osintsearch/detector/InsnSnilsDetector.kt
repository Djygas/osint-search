package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.EntityType

/** Детектор ИНН (10/12 цифр) и СНИЛС (формат 123-456-789 00). */
class InsnSnilsDetector : EntityDetector {
    private val snilsPattern = Regex("""\b\d{3}-\d{3}-\d{3}[\s-]?\d{2}\b""")
    private val innPattern = Regex("""(?i)инн\s*[:=]?\s*(\d{10}|\d{12})\b""")

    override fun detect(text: String): List<DetectedEntity> {
        val result = mutableListOf<DetectedEntity>()
        snilsPattern.findAll(text).forEach { m ->
            result += DetectedEntity(EntityType.INSN_SNILS, m.value, m.value, 0.9f)
        }
        innPattern.findAll(text).forEach { m ->
            result += DetectedEntity(EntityType.INSN_SNILS, m.groupValues[1], m.value, 0.9f)
        }
        return result.distinctBy { it.value }
    }
}