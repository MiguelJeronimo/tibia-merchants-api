package com.miguel.tibia_merchants_api.data.repository

import com.miguel.tibia_merchants_api.data.remote.wiki.WikiPageDataSource
import com.miguel.tibia_merchants_api.data.scraper.TibiaWikiScraper
import com.miguel.tibia_merchants_api.data.scraper.weapons.WeaponCategory
import com.miguel.tibia_merchants_api.domain.model.ItemEquipment
import com.miguel.tibia_merchants_api.domain.model.ItemsCatalog
import com.miguel.tibia_merchants_api.domain.model.Profile
import com.miguel.tibia_merchants_api.domain.model.Weapons
import com.miguel.tibia_merchants_api.domain.repository.ItemsRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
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
        val category = WeaponCategory.fromName(name) ?: return null
        val html = wiki.getPageHtml(category.page)
        return scrape("weapons \$name") { category.parse(tibia.weapons(html = html)) }
    }

    /**
     * Each weapon family lives on its own wiki page, so the aggregate needs several pages.
     * They are fetched concurrently and each one only once.
     */
    override suspend fun weapons(): Weapons? {
        val pages = coroutineScope {
            WeaponCategory.aggregatePages
                .map { page -> async { page to wiki.getPageHtml(page) } }
                .awaitAll()
                .toMap()
        }
        return scrape("weapons") {
            fun parser(category: WeaponCategory) = tibia.weapons(html = pages.getValue(category.page))
            Weapons(
                bows = parser(WeaponCategory.BOWS).bows(),
                crossBows = parser(WeaponCategory.CROSSBOWS).crowBows(),
                arrows = parser(WeaponCategory.BOW_AMMUNITION).arrows(),
                bolts = parser(WeaponCategory.CROSSBOW_AMMUNITION).bolts(),
                throwing = parser(WeaponCategory.THROWING).throwingWeapons(),
                clubs = parser(WeaponCategory.CLUB).clubWeapons(),
                swords = parser(WeaponCategory.SWORD).swordsWeapons(),
                axes = parser(WeaponCategory.AXE).axesWeapons(),
                wands = parser(WeaponCategory.WANDS).wands()
            )
        }
    }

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
