package com.miguel.tibia_merchants_api.domain.exception

/**
 * Domain-level failures. They carry no HTTP semantics: the presentation layer
 * decides how each one is exposed (see GlobalExceptionHandler).
 */
open class ResourceNotFoundException(message: String, cause: Throwable? = null) : RuntimeException(message, cause)

class UserProfileNotFoundException(username: String, cause: Throwable? = null) :
    ResourceNotFoundException("Public profile not found for: $username", cause)

/** An upstream source (TibiaWiki, Tibia Trade) could not be reached or answered unexpectedly. */
class ExternalServiceException(message: String, cause: Throwable? = null) : RuntimeException(message, cause)
