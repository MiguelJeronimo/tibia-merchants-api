package com.miguel.tibia_merchants_api.data.scraper

import com.miguel.tibia_merchants_api.data.remote.wiki.WikiPageDataSource
import com.miguel.tibia_merchants_api.data.repository.ItemsRepositoryImpl
import com.miguel.tibia_merchants_api.data.scraper.weapons.WeaponCategory
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test
import java.util.Collections
import kotlin.test.assertEquals
import kotlin.test.assertNull

class WeaponCategoryTest {

    private class RecordingWiki : WikiPageDataSource {
        val requested: MutableList<String> = Collections.synchronizedList(mutableListOf())
        override suspend fun getPageHtml(title: String): String { requested += title; return "" }
    }

    @Test
    fun `category names resolve to their wiki page`() {
        assertEquals("Axe_Weapons", WeaponCategory.fromName("Axe Weapons")?.page)
        assertEquals("Distance_Weapons", WeaponCategory.fromName("bows")?.page)
        assertEquals("Bow_Ammunition", WeaponCategory.fromName("Bow Ammunition")?.page)
        assertEquals("Old_Wands_and_Rods", WeaponCategory.fromName("Old Wands (Deprecated)")?.page)
        assertNull(WeaponCategory.fromName("lightsabers"))
    }

    @Test
    fun `weapons aggregate downloads each needed page exactly once`() = runTest {
        val wiki = RecordingWiki()
        ItemsRepositoryImpl(wiki, TibiaWikiScraper(Scrapper()), Dispatchers.Unconfined).weapons()

        assertEquals(
            setOf("Distance_Weapons", "Bow_Ammunition", "Club_Weapons", "Sword_Weapons", "Axe_Weapons", "Wands"),
            wiki.requested.toSet()
        )
        assertEquals(wiki.requested.size, wiki.requested.toSet().size)
    }
}
