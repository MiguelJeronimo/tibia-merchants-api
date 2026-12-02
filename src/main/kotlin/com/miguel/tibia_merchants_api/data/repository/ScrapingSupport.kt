package com.miguel.tibia_merchants_api.data.repository

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import org.apache.logging.log4j.Logger

/**
 * Runs a blocking Jsoup scrape on [dispatcher] and maps parsing failures to `null`
 * (the controllers translate `null` into a 400 with an endpoint-specific message).
 *
 * Cancellation is always propagated so a cancelled request never keeps scraping.
 */
internal suspend fun <T> scrapeOrNull(
    dispatcher: CoroutineDispatcher,
    logger: Logger,
    label: String,
    block: () -> T?
): T? = try {
    withContext(dispatcher) { block() }.also { logger.debug("{} scraped: {}", label, it) }
} catch (e: CancellationException) {
    throw e
} catch (e: Exception) {
    logger.error("Error scraping {}", label, e) // full stack trace, e.message is often null (NPE)
    null
}
