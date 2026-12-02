package com.miguel.tibia_merchants_api.presentation.model

data class Errors(val statusCode: Int, val error: String)
data class Response(val statusCode: Int, val body: Any?)
data class ErrorAutorizer(val error: String, val message:String)