package com.miguel.tibia_merchants_api.presentation.error

/** Request could not be fulfilled; exposed as a 400 with [message] (see GlobalExceptionHandler). */
class BadRequestException(override val message: String) : RuntimeException(message)

/** Controllers use it to keep the historical "null result => 400 + message" contract. */
fun <T : Any> T?.orBadRequest(message: String): T = this ?: throw BadRequestException(message)
