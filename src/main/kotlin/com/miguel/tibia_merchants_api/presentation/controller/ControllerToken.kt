package com.miguel.tibia_merchants_api.presentation.controller

import com.miguel.tibia_merchants_api.presentation.model.request.TokenModel
import com.miguel.tibia_merchants_api.presentation.validation.SchemaValidator
import com.miguel.tibia_merchants_api.security.SecurityConf
import com.miguel.tibia_merchants_api.utils.Constants
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
class ControllerToken {
    private val validator = SchemaValidator(Constants.JsonSchemaToken.route)

    @PostMapping("/token")
    fun generateToken(@RequestBody body: TokenModel): ResponseEntity<Map<String, Any?>> {
        val errors = validator.validate(body)
        if (errors.isNotEmpty()) {
            return ResponseEntity.badRequest().body(mapOf("Errors:" to errors.map { it.message }))
        }
        val token = SecurityConf(secret = body.secret!!).generateToken(username = body.username!!)
        return ResponseEntity.ok(mapOf("Token" to token))
    }
}
