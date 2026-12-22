package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.EntityType

/** Агрегатор всех детекторов: прогоняет текст через каждый и объединяет результат. */
class AutoDetector {
    private val detectors: List<EntityDetector> = listOf(
        PhoneDetector(),
        EmailDetector(),
        TelegramDetector(),
        NameDetector(),
        PasswordDetector(),
        CarPlateDetector(),
        CadastrDetector(),
        CryptoDetector(),
        IPDetector(),
        InsnSnilsDetector(),
        LoginDetector()
    )

    fun detect(text: String): List<DetectedEntity> =
        detectors.asSequence()
            .flatMap { it.detect(text) }
            .distinctBy { it.type.name + "|" + it.value.lowercase() }
            .sortedByDescending { it.confidence }
            .toList()
}