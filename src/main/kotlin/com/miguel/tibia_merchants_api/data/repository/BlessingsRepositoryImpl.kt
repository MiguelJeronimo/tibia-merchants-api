package com.miguel.tibia_merchants_api.data.repository

import com.miguel.tibia_merchants_api.data.remote.wiki.WikiPageDataSource
import com.miguel.tibia_merchants_api.data.scraper.TibiaWikiScraper
import com.miguel.tibia_merchants_api.domain.model.Blessing
import com.miguel.tibia_merchants_api.domain.repository.BlessingsRepository
import kotlinx.coroutines.CoroutineDispatcher
import org.apache.logging.log4j.LogManager
import org.springframework.stereotype.Repository

@Repository
class BlessingsRepositoryImpl(
    private val wiki: WikiPageDataSource,
    private val tibia: TibiaWikiScraper,
    private val ioDispatcher: CoroutineDispatcher
) : BlessingsRepository {
    private val logger = LogManager.getLogger(BlessingsRepositoryImpl::class.java)

    override suspend fun blessings(): Blessing? {
        val html = wiki.getPageHtml("Blessings")
        return scrapeOrNull(ioDispatcher, logger, "blessings") { tibia.blessings().blessingsInformation(html) }
    }
}
