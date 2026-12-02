package com.miguel.tibia_merchants_api.data.repository

import com.miguel.tibia_merchants_api.data.remote.wiki.WikiPageDataSource
import com.miguel.tibia_merchants_api.data.scraper.TibiaWikiScraper
import com.miguel.tibia_merchants_api.domain.model.ItemEquipment
import com.miguel.tibia_merchants_api.domain.model.ItemsCatalog
import com.miguel.tibia_merchants_api.domain.model.Profile
import com.miguel.tibia_merchants_api.domain.model.Weapons
import com.miguel.tibia_merchants_api.domain.repository.ItemsRepository
import kotlinx.coroutines.CoroutineDispatcher
import org.apache.logging.log4j.LogManager
import org.springframework.stereotype.Repository

@Repository
class ItemsRepositoryImpl(
    private val wiki: WikiPageDataSource,
    private val tibia: TibiaWikiScraper,
    private val ioDispatcher: CoroutineDispatcher
) : ItemsRepository {
    private val logger = LogManager.getLogger(ItemsRepositoryImpl::class.java)

    override suspend fun items(): ItemsCatalog? {
        val html = wiki.getPageHtml("items")
        return scrape("items") { tibia.items().items(html = html) }
    }

    override suspend fun item(name: String): Profile? {
        val html = wiki.getPageHtml(name)
        return scrape("item $name") { tibia.itemProfileItems(name, html = html) }
    }

    override suspend fun bodyEquipments(name: String): List<ItemEquipment>? {
        val html = wiki.getPageHtml(name)
        return scrape("body equipments $name") { tibia.bodyEquipments(name, html = html) }
    }

    override suspend fun weapons(name: String): Any? {
        val html = wiki.getPageHtml(name)
        return scrape("weapons $name") {
            val weapons = tibia.weapons(html = html)
            when (name.lowercase()) {
                "axe weapons" -> weapons.axesWeapons()
                "club weapons" -> weapons.clubWeapons()
                "sword weapons" -> weapons.swordsWeapons()
                "rods" -> weapons.rods()
                "wands" -> weapons.wands()
                "throwing weapons" -> weapons.throwingWeapons()
                "bows" -> weapons.bows()
                "bow ammunition" -> weapons.arrows()
                "crossbows" -> weapons.crowBows()
                "crossbow ammunition" -> weapons.bolts()
                "old wands", "old wands (deprecated)" -> weapons.oldWands()
                else -> null
            }
        }
    }

    override suspend fun weapons(): Weapons? =
        scrape("weapons") { tibia.weapons(html = "").weapons() }

    override suspend fun household(name: String): Any? {
        val html = wiki.getPageHtml(name)
        return scrape("household $name") { tibia.household(name, html = html) }
    }

    override suspend fun others(name: String): Any? =
        scrape("others $name") { tibia.others(name) }

    override suspend fun othersEquipments(name: String): Any? =
        scrape("tools and equipments $name") { tibia.toolsEquipments(name) }

    override suspend fun otherItems(name: String): Any? =
        scrape("other items $name") { tibia.otherItems(name) }

    private suspend fun <T> scrape(label: String, block: () -> T?): T? =
        scrapeOrNull(ioDispatcher, logger, label, block)
}
