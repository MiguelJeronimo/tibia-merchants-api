package com.miguel.tibia_merchants_api.data.scraper.imbuements

import com.miguel.tibia_merchants_api.data.scraper.Scrapper
import com.miguel.tibia_merchants_api.domain.model.Attributes
import com.miguel.tibia_merchants_api.domain.model.Basic
import com.miguel.tibia_merchants_api.domain.model.Critical
import com.miguel.tibia_merchants_api.domain.model.EmbuimentsAttributes
import com.miguel.tibia_merchants_api.domain.model.Imbuements
import com.miguel.tibia_merchants_api.domain.model.Intricate
import com.miguel.tibia_merchants_api.domain.model.PowerFull
import org.apache.logging.log4j.LogManager
import org.jsoup.select.Elements

class EmbuimentsTibia(scrapper: Scrapper, html:  String) {
    private val request = scrapper.htmlConverter(html)
    private val model = Imbuements()
    private val modelList = ArrayList<EmbuimentsAttributes>()

    fun embuiments(): Imbuements {
        // The MediaWiki parse API returns only the article fragment (div.mw-parser-output),
        // not the full page, so there is no #content element: fall back to the fragment root.
        val root = request.getElementById("content")
            ?: request.selectFirst("div.mw-parser-output")
            ?: request.body()
        walkTree(nodes = root.children(), list = modelList)
        val list = modelList.distinctBy { it.name }
        return model.apply { this.embuiments = list as ArrayList}
    }

    private fun walkTree(nodes: Elements, list: ArrayList<EmbuimentsAttributes>, map: HashMap<String, String> = HashMap()){
        for (node in nodes){
            when{
                node.tagName() == "h4"->{
                    // Old markup: <h4><span class="mw-headline">X</span></h4>; new markup: <h4 id="X">X</h4>
                    val name = (node.selectFirst(".mw-headline") ?: node).text()
                    if (name.isNotBlank() && name != "References"){
                        map["name"] = name
                    }
                }
                node.tagName() == "figure" && node.hasClass("mw-halign-left")->{
                    val img = node.selectFirst("img")
                    map["img"] = img?.attr("data-src")?.ifBlank { img.attr("src") }.orEmpty()
                }
                node.hasClass("wikitable") && node.hasClass("sortable")->{
                    val tbody = node.children()
                    val tr = tbody.select("tr").first()?.select("th")?.first()
                    if (tr?.text() == "Imbuement Name"){
                        tbody?.let {
                            tableEmbuiments(it, list = list, map)
                        }
                    }
                }
                else-> walkTree(node.children(),list, map)
            }
        }
    }

    private fun tableEmbuiments(tBody: Elements, list: ArrayList<EmbuimentsAttributes>, map: HashMap<String, String>){
        val attributes = Attributes()
        val trs = tBody.select("tr")
        trs.forEach {
            val tds = it.select("td")
            if (tds.size>0){
                if (tds.size == 6){
                    when{
                        tds[0].text().contains("Basic")->{
                            attributes.basic = Basic().apply {
                                name = tds[0].text()
                                critical = Critical(
                                    extraChange = tds[1].text(),
                                    criticalDamageIncreasedBy = tds[2].text()
                                )
                                itemsRequirements = tds[3].text()
                                availableFor = tds[4].text()
                                img = tds[5].select("img").attr("data-src")
                            }
                        }
                        tds[0].text().contains("Intricate")->{
                            attributes.intricate = Intricate().apply {
                                name = tds[0].text()
                                critical = Critical(
                                    extraChange = tds[1].text(),
                                    criticalDamageIncreasedBy = tds[2].text()
                                )
                                itemsRequirements = tds[3].text()
                                availableFor = tds[4].text()
                                img = tds[5].select("img").attr("data-src")
                            }
                        }
                        tds[0].text().contains("Powerful")->{
                            attributes.powerFull = PowerFull().apply {
                                name = tds[0].text()
                                critical = Critical(
                                    extraChange = tds[1].text(),
                                    criticalDamageIncreasedBy = tds[2].text()
                                )
                                itemsRequirements = tds[3].text()
                                availableFor = tds[4].text()
                                img = tds[5].select("img").attr("data-src")
                            }
                        }
                    }
                } else {
                    when{
                        tds[0].text().contains("Basic")->{
                            attributes.basic = Basic().apply {
                                name = tds[0].text()
                                percent = tds[1].text()
                                itemsRequirements = tds[2].text()
                                availableFor = tds[3].text()
                                img = tds[4].select("img").attr("data-src")
                            }
                        }
                        tds[0].text().contains("Intricate")->{
                            attributes.intricate = Intricate().apply {
                                name = tds[0].text()
                                percent = tds[1].text()
                                itemsRequirements = tds[2].text()
                                availableFor = tds[3].text()
                                img = tds[4].select("img").attr("data-src")
                            }
                        }
                        tds[0].text().contains("Powerful")->{
                            attributes.powerFull = PowerFull().apply {
                                name = tds[0].text()
                                percent = tds[1].text()
                                itemsRequirements = tds[2].text()
                                availableFor = tds[3].text()
                                img = tds[4].select("img").attr("data-src")
                            }
                        }
                    }
                }
            }
            val embuiments = EmbuimentsAttributes().apply {
                this.name = map["name"]
                this.img = map["img"]
                this.attributes = attributes
            }
            list.add(embuiments)
        }
    }
}