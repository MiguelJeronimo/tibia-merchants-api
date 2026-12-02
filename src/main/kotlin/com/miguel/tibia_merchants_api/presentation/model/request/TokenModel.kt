package com.miguel.tibia_merchants_api.presentation.model.request

data class TokenModel(
    val username: String?,
    val secret: String?,
    val password: String?,
)