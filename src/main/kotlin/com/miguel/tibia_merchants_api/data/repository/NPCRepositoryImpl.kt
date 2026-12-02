package com.miguel.tibia_merchants_api.data.repository

import com.miguel.tibia_merchants_api.data.remote.wiki.WikiPageDataSource
import com.miguel.tibia_merchants_api.data.scraper.TibiaWikiScraper
import com.miguel.tibia_merchants_api.domain.model.npc.NPCInfo
import com.miguel.tibia_merchants_api.domain.repository.NPCRepository
import kotlinx.coroutines.CoroutineDispatcher
import org.apache.logging.log4j.LogManager
import org.springframework.stereotype.Repository

@Repository
class NPCRepositoryImpl(
    private val wiki: WikiPageDataSource,
    private val tibia: TibiaWikiScraper,
    private val ioDispatcher: CoroutineDispatcher
) : NPCRepository {
    private val logger = LogManager.getLogger(NPCRepositoryImpl::class.java)

    override suspend fun npc(name: String): Any? =
        scrapeOrNull(ioDispatcher, logger, "npc $name") { tibia.npcsDefault(name) }

    override suspend fun npcInfo(name: String): NPCInfo? {
        val html = wiki.getPageHtml(name)
        return scrapeOrNull(ioDispatcher, logger, "npc info $name") { tibia.npc(name, html) }
    }
}
