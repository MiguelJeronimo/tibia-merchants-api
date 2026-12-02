package com.miguel.tibia_merchants_api.presentation.error

import com.miguel.tibia_merchants_api.domain.exception.ExternalServiceException
import com.miguel.tibia_merchants_api.domain.exception.ResourceNotFoundException
import com.miguel.tibia_merchants_api.domain.exception.UserProfileNotFoundException
import com.miguel.tibia_merchants_api.presentation.model.Errors
import org.apache.logging.log4j.LogManager
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.ErrorResponse
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

/**
 * Single place that maps exceptions to the API error contract ([Errors]).
 * Spring picks the most specific handler, so subclasses can get their own message.
 */
@RestControllerAdvice
class GlobalExceptionHandler {
    private val logger = LogManager.getLogger(GlobalExceptionHandler::class.java)

    @ExceptionHandler(BadRequestException::class)
    fun handleBadRequest(e: BadRequestException): ResponseEntity<Errors> {
        logger.warn("Bad request: {}", e.message)
        return error(HttpStatus.BAD_REQUEST, e.message)
    }

    @ExceptionHandler(UserProfileNotFoundException::class)
    fun handleUserProfileNotFound(e: UserProfileNotFoundException): ResponseEntity<Errors> {
        logger.warn(e.message)
        return error(HttpStatus.BAD_REQUEST, "User profile not found")
    }

    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleResourceNotFound(e: ResourceNotFoundException): ResponseEntity<Errors> {
        logger.warn(e.message)
        return error(HttpStatus.BAD_REQUEST, "Resource not found")
    }

    /** An upstream (TibiaWiki / Tibia Trade) is down or unreachable: our gateway problem, not the client's. */
    @ExceptionHandler(ExternalServiceException::class)
    fun handleExternalService(e: ExternalServiceException): ResponseEntity<Errors> {
        logger.error("External service failure: {}", e.message)
        return error(HttpStatus.BAD_GATEWAY, "External service unavailable, try again later")
    }

    /**
     * Framework errors (missing params, type mismatch, 404, 405...) already carry their own
     * status: rethrowing hands them back to Spring's default error handling, unchanged.
     */
    @ExceptionHandler(Exception::class)
    fun handleUnexpected(e: Exception): ResponseEntity<Errors> {
        if (e is ErrorResponse) throw e
        logger.error("Unexpected error", e)
        return error(HttpStatus.INTERNAL_SERVER_ERROR, "Fatal Error, contact to support")
    }

    private fun error(status: HttpStatus, message: String): ResponseEntity<Errors> =
        ResponseEntity.status(status).body(Errors(status.value(), message))
}
