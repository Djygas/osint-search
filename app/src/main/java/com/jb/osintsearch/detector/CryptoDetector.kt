package com.jb.osintsearch.detector

import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.EntityType

/** Детектор криптокошельков: BTC, ETH, LTC и др. */
class CryptoDetector : EntityDetector {
    private val patterns = listOf(
        Regex("""\b(?:bc1|[13])[a-zA-HJ-NP-Z0-9]{25,62}\b"""),          // Bitcoin
        Regex("""\b0x[a-fA-F0-9]{40}\b"""),                              // Ethereum
        Regex("""\bL[a-km-zA-HJ-NP-Z1-9]{25,34}\b"""),                  // Litecoin
        Regex("""\bT[A-Za-z0-9]{33}\b"""),                              // Tron
        Regex("""\b[13][a-km-zA-HJ-NP-Z1-9]{25,34}\b""")                // Legacy BTC
    )

    override fun detect(text: String): List<DetectedEntity> {
        val seen = mutableSetOf<String>()
        return patterns.asSequence()
            .flatMap { it.findAll(text) }
            .map { it.value }
            .filter { seen.add(it) }
            .map { v ->
                DetectedEntity(
                    type = EntityType.CRYPTO,
                    value = v,
                    context = v,
                    confidence = 0.92f
                )
            }.toList()
    }
}