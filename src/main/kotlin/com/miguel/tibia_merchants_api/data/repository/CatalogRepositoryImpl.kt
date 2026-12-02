package com.miguel.tibia_merchants_api.data.repository

import com.miguel.tibia_merchants_api.data.remote.wiki.WikiPageDataSource
import com.miguel.tibia_merchants_api.data.scraper.TibiaWikiScraper
import com.miguel.tibia_merchants_api.domain.model.Catalog
import com.miguel.tibia_merchants_api.domain.repository.CatalogRepository
import kotlinx.coroutines.CoroutineDispatcher
import org.apache.logging.log4j.LogManager
import org.springframework.stereotype.Repository

@Repository
class CatalogRepositoryImpl(
    private val wiki: WikiPageDataSource,
    private val tibia: TibiaWikiScraper,
    private val ioDispatcher: CoroutineDispatcher
) : CatalogRepository {
    private val logger = LogManager.getLogger(CatalogRepositoryImpl::class.java)

    override suspend fun catalog(): List<Catalog>? {
        val html = wiki.getPageHtml("Main_Page")
        return scrapeOrNull(ioDispatcher, logger, "catalog") { tibia.catalog().options(html = html) }
    }
}
