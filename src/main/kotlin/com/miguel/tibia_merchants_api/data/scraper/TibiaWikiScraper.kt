package com.miguel.tibia_merchants_api.data.scraper

import com.miguel.tibia_merchants_api.data.scraper.blessings.Blessings
import com.miguel.tibia_merchants_api.data.scraper.catalog.CatalogGame
import com.miguel.tibia_merchants_api.data.scraper.items.Items
import com.miguel.tibia_merchants_api.data.scraper.vocations.Vocations
import com.miguel.tibia_merchants_api.data.scraper.npc.TibiaNPCs
import com.miguel.tibia_merchants_api.data.scraper.imbuements.EmbuimentsTibia
import com.miguel.tibia_merchants_api.data.scraper.items.bodyequipment.EquipmentList
import com.miguel.tibia_merchants_api.data.scraper.items.bodyequipment.ItemProfileBodyEquipment
import com.miguel.tibia_merchants_api.data.scraper.items.others.Other
import com.miguel.tibia_merchants_api.data.scraper.items.others.OtherItem
import com.miguel.tibia_merchants_api.data.scraper.items.toolsequipments.ToolsEquipments
import com.miguel.tibia_merchants_api.data.scraper.npc.NPCProfile
import com.miguel.tibia_merchants_api.data.scraper.items.household.HouseholdItems
import com.miguel.tibia_merchants_api.data.scraper.spells.TibiaSpells
import com.miguel.tibia_merchants_api.domain.model.Imbuements
import com.miguel.tibia_merchants_api.domain.model.Profile
import com.miguel.tibia_merchants_api.domain.model.npc.NPCInfo
import com.miguel.tibia_merchants_api.domain.model.spells.Spells
import com.miguel.tibia_merchants_api.domain.model.ItemEquipment
import com.miguel.tibia_merchants_api.data.scraper.weapons.Weapons
import org.springframework.stereotype.Component

/**
 * Facade over the Jsoup scrapers of tibia.fandom.com. Stateless, so a singleton bean is safe.
 * All its methods block (Jsoup), callers must run them on an IO dispatcher.
 */
@Component
class TibiaWikiScraper(private val scrapper: Scrapper) {
    private val baseurl = "https://tibia.fandom.com/wiki"

    fun weapons(html: String): Weapons {
        return Weapons(scrapper, html)
    }

    fun catalog(): CatalogGame {
        return CatalogGame(scrapper, baseurl)
    }

    fun vocations(): Vocations {
        return Vocations(scrapper, baseurl)
    }

    fun items(): Items {
        return Items(scrapper)
    }

    fun blessings(): Blessings {
        return Blessings(scrapper, baseurl)
    }

    @Suppress("IMPLICIT_CAST_TO_ANY")
    fun npcsDefault(nameNPC: String): Any? {
        //https://tibia.fandom.com/wiki/Nah'Bob
        val npc = when (nameNPC){
            "Rashid"-> TibiaNPCs(scrapper, url = "${baseurl}/${nameNPC}").rashid()
            "Yasir"-> TibiaNPCs(scrapper, url = "${baseurl}/${nameNPC}").yasir()
            "Haroun"-> TibiaNPCs(scrapper, url = "${baseurl}/${nameNPC}").horoun()
            "Nah'Bob"-> TibiaNPCs(scrapper, url = "${baseurl}/${nameNPC}").nashBob()
            "Asnarus"-> TibiaNPCs(scrapper, url = "${baseurl}/${nameNPC}").asnarus()
            "Alesar"-> TibiaNPCs(scrapper, url = "${baseurl}/${nameNPC}").alesar()
            "Yaman"-> TibiaNPCs(scrapper, url = "${baseurl}/${nameNPC}").yalam()
            "Esrik"-> TibiaNPCs(scrapper, url = "${baseurl}/${nameNPC}").esrik()
            "Alexander"-> TibiaNPCs(scrapper, url = "${baseurl}/${nameNPC}").alexander()
            "Tamoril"-> TibiaNPCs(scrapper, url = "${baseurl}/${nameNPC}").tamoril()
            "Grizzly Adams"-> TibiaNPCs(scrapper, url = "${baseurl}/${nameNPC}").grizzlyAdams()
            else -> null
        }
        return npc
    }

    fun npc(name: String, html: String): NPCInfo {
        val npc = NPCProfile(scrapper, html).information()
        return npc
    }

    fun bodyEquipments(name: String, html: String): ArrayList<ItemEquipment> {
        return EquipmentList(scrapper, html, name).item()
    }

    fun itemProfileItems(name: String, html: String): Profile {
        return ItemProfileBodyEquipment(scrapper, html, name).item()
    }

    fun household(name: String, html: String): Any? {
        val household = when(name.lowercase()){
            "books"-> HouseholdItems(scrapper, html).books()
            "carpets"-> HouseholdItems(scrapper, html).carpets()
            "containers"-> HouseholdItems(scrapper, html).containers()
            "contest prizes"-> HouseholdItems(scrapper, html).contestPrizes()
            "fansite items"-> HouseholdItems(scrapper, html).fanSiteItems()
            "decorations"-> HouseholdItems(scrapper, html).decorations()
            "documents and papers"-> HouseholdItems(scrapper, html).documentsAndPapers()
            "dolls and bears"-> HouseholdItems(scrapper, html).dollsAndBears()
            "furniture"-> HouseholdItems(scrapper, html).furniture()
            "kitchen tools"-> HouseholdItems(scrapper, html).kitchenTools()
            "musical instruments"-> HouseholdItems(scrapper, html).musicalInstruments()
            "trophies"-> HouseholdItems(scrapper, html).trophies()
            else-> null
        }
        return household
    }

    fun others(name: String): Any? {
        val ohters = when(name.lowercase()){
            "creature products"-> Other(scrapper, baseurl).creatureProducts()
            "food"-> Other(scrapper, baseurl).food()
            "liquids"-> Other(scrapper, baseurl).liquids()
            "plants and herbs"-> Other(scrapper, baseurl).plantsAndHerbs()
            else-> null
        }
        return ohters
    }

    fun toolsEquipments(name: String): Any? {
        val equipments = when(name.lowercase()){
            "amulets and necklaces"-> ToolsEquipments(scrapper, baseurl).amuletsAndNecklaces()
            "keys"-> ToolsEquipments(scrapper, baseurl).keys()
            "light sources"-> ToolsEquipments(scrapper, baseurl).ligthSources()
            "painting equipment"-> ToolsEquipments(scrapper, baseurl).plaintingEquipment()
            "rings"-> ToolsEquipments(scrapper, baseurl).rings()
            "tools"-> ToolsEquipments(scrapper, baseurl).tools()
            "taming items"-> ToolsEquipments(scrapper, baseurl).tamingItems()
            "diving equipment"-> ToolsEquipments(scrapper, baseurl).divingEquipment()
            else-> null
        }
        return equipments
    }

    fun otherItems(name: String): Any? {
        val equipments = when(name.lowercase()){
            "clothing accessories"-> OtherItem(scrapper, baseurl).clothingAccesories()
            "enchanted items"-> OtherItem(scrapper, baseurl).enchantedItems()
            "game tokens"-> OtherItem(scrapper, baseurl).gameTokens()
            "valuables"-> OtherItem(scrapper, baseurl).valuables()
            "magical items"-> OtherItem(scrapper, baseurl).magicalItems()
            "metals"-> OtherItem(scrapper, baseurl).metals()
            "party items"-> OtherItem(scrapper, baseurl).partyItems()
            "blessing charms"-> OtherItem(scrapper, baseurl).blessingsCharms()
            "quest items"-> OtherItem(scrapper, baseurl).questItems()
            "rubbish"-> OtherItem(scrapper, baseurl).rubbish()
            "runes"-> OtherItem(scrapper, baseurl).runes()
            else-> null
        }
        return equipments
    }

    fun spells(html: String): Spells {
        return TibiaSpells(html = html, scrapper = scrapper).spellList()
    }

    fun embuiments(html: String): Imbuements {
        return EmbuimentsTibia(html = html,  scrapper = scrapper).embuiments()
    }
}