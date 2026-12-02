package com.miguel.tibia_merchants_api.presentation.validation

import com.fasterxml.jackson.databind.ObjectMapper
import com.networknt.schema.JsonSchema
import com.networknt.schema.JsonSchemaFactory
import com.networknt.schema.SchemaValidatorsConfig
import com.networknt.schema.SpecVersion
import com.networknt.schema.ValidationMessage
import java.nio.charset.StandardCharsets

/**
 * Validates request bodies against a JSON schema on the classpath.
 * The schema is loaded and compiled once, on first use, and then reused (JsonSchema is thread-safe).
 */
class SchemaValidator(private val schemaPath: String) {
    private val objectMapper = ObjectMapper()

    private val schema: JsonSchema by lazy {
        val config = SchemaValidatorsConfig.builder().errorMessageKeyword("errorMessage").build()
        JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V7).getSchema(readSchema(), config)
    }

    fun validate(body: Any): Set<ValidationMessage> = schema.validate(objectMapper.valueToTree(body))

    private fun readSchema(): String =
        javaClass.getResourceAsStream(schemaPath)
            ?.bufferedReader(StandardCharsets.UTF_8)
            ?.use { it.readText() }
            ?: error("JSON schema not found on classpath: $schemaPath")
}
