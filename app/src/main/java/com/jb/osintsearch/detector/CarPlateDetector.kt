package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.EntityType

/** Детектор госномера автомобиля (ГОСТ Р 41.1.2003). */
class CarPlateDetector : EntityDetector {
    private val pattern = Regex(
        """[АВЕКМНОРСТУХ]\s?\d{3}\s?[АВЕКМНОРСТУХ]{2}\s?(?:\d{2,3})?(?:(?:RUS|рус)\b)?"""
    )

    override fun detect(text: String): List<DetectedEntity> =
        pattern.findAll(text).map { m ->
            val value = m.value.uppercase().replace(Regex("\\s+"), " ").trim()
            DetectedEntity(
                type = EntityType.CAR,
                value = value,
                context = m.value,
                confidence = 0.88f
            )
        }.toList()
}