package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity

/** Базовый интерфейс детектора сущностей. */
interface EntityDetector {
    fun detect(text: String): List<DetectedEntity>
}