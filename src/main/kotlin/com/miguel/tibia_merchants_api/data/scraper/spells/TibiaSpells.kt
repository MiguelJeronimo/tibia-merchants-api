package com.miguel.tibia_merchants_api.data.scraper.spells

import com.miguel.tibia_merchants_api.data.scraper.Scrapper
import com.miguel.tibia_merchants_api.domain.model.spells.Effect
import com.miguel.tibia_merchants_api.domain.model.spells.Runes
import com.miguel.tibia_merchants_api.domain.model.spells.Spell
import com.miguel.tibia_merchants_api.domain.model.spells.Spells

class TibiaSpells(val scrapper: Scrapper, val html: String) {

    private val request = scrapper.htmlConverter(html)

    fun spellList(): Spells {
        return Spells().apply {
            spells = spells()
            runes = runeSpells()
        }
    }

    private fun spells(): ArrayList<Spell> {
        val table = request.select("table")[0]
        val tbody = table.select("tbody")
        val tr = tbody.select("tr")
        val spellList = ArrayList<Spell>()
        tr.forEach {
            val td = it.children()
            if (td[1].select("a").attr("title").isNotEmpty()){
                val spell = Spell().apply {
                    val pattern = "/wiki/"
                    val imge = td[7].select("a").attr("href")
                    val effects = Effect().apply {
                        description = td[7].text()
                        img = (if (imge.contains(pattern)) "" else imge).ifEmpty { null }
                    }
                    name = td[0].select("a").attr("title")
                    img = td[1].select("a").select("img").attr("data-src")
                        .ifEmpty { null }
                    formula = td[2].text()
                    premium = td[3].text()
                    level = td[4].text()
                    mana = td[5].text()
                    group = td[6].text()
                    effect = effects
                }
                spellList.add(spell)
            }
        }
        return spellList
    }

    private fun runeSpells(): ArrayList<Runes> {
        val table = request.select("table")[1]
        val tbody = table.select("tbody")
        val tr = tbody.select("tr")
        val runesArray = ArrayList<Runes>()
        tr.forEach {
            val td = it.children()
            if (td[1].select("a").attr("title").isNotEmpty()){
                val rune = Runes().apply {
                    val imge = td[9].select("a").select("img").attr("data-src")
                    val effects = Effect().apply {
                        description = td[9].text()
                        img = imge.ifEmpty { null }
                    }
                    name = td[0].select("a").attr("title")
                    img = td[1].select("a").select("img").attr("data-src")
                        .ifEmpty { null }
                    formula = td[2].text()
                    premium = td[3].text()
                    level = td[4].text()
                    soul_points = td[5].text()
                    Amount = td[6].text()
                    mana = td[7].text()
                    rune_group = td[8].text()
                    effect = effects
                }
                runesArray.add(rune)
            }
        }
        return runesArray
    }

}