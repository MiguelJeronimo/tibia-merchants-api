package com.miguel.tibia_merchants_api.data.repository

import com.miguel.tibia_merchants_api.data.remote.wiki.WikiPageDataSource
import com.miguel.tibia_merchants_api.data.scraper.TibiaWikiScraper
import com.miguel.tibia_merchants_api.domain.model.Imbuements
import com.miguel.tibia_merchants_api.domain.repository.EmbuimentsRepository
import kotlinx.coroutines.CoroutineDispatcher
import org.apache.logging.log4j.LogManager
import org.springframework.stereotype.Repository

@Repository
class EmbuimentsRepositoryImpl(
    private val wiki: WikiPageDataSource,
    private val tibia: TibiaWikiScraper,
    private val ioDispatcher: CoroutineDispatcher
) : EmbuimentsRepository {
    private val logger = LogManager.getLogger(EmbuimentsRepositoryImpl::class.java)

    override suspend fun getEmbuiments(): Imbuements? {
        val html = wiki.getPageHtml("Imbuing")
        return scrapeOrNull(ioDispatcher, logger, "imbuements") { tibia.embuiments(html = html) }
    }
}
