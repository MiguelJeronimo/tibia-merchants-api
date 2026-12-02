package com.miguel.tibia_merchants_api.data.remote.trade.dto

/** Batch input sent verbatim to Tibia Trade (keys are the batch indexes). */
data class TradeBatchDirectInput(
    val values: Map<String, Any> = emptyMap()
) {
    fun toJson(): String = tradeObjectMapper.writeValueAsString(values)
}
