package com.miguel.tibia_merchants_api.data.scraper

import com.miguel.tibia_merchants_api.data.scraper.imbuements.EmbuimentsTibia
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import kotlin.test.assertEquals

/** The MediaWiki parse API returns a div.mw-parser-output fragment (no #content). */
class EmbuimentsTibiaTest {

    @ParameterizedTest
    @ValueSource(strings = [
        """<h4><span class="mw-headline" id="Vampirism">Vampirism</span></h4>""",
        """<div class="mw-heading mw-heading4"><h4 id="Vampirism">Vampirism</h4></div>"""
    ])
    fun `parses imbuements from a parse-API fragment`(heading: String) {
        val html = """
            <div class="mw-parser-output">
              $heading
              <figure class="mw-default-size mw-halign-left"><img data-src="https://img/vamp.gif"></figure>
              <table class="wikitable sortable"><tbody>
                <tr><th>Imbuement Name</th><th>Effect</th><th>Items</th><th>For</th><th>Img</th></tr>
                <tr><td>Basic Vampirism</td><td>5%</td><td>25 Vampire Teeth</td><td>Weapons</td><td><img data-src="b.gif"></td></tr>
              </tbody></table>
            </div>
        """.trimIndent()

        val result = EmbuimentsTibia(Scrapper(), html).embuiments().embuiments!!

        assertEquals(1, result.size)
        assertEquals("Vampirism", result[0].name)
        assertEquals("https://img/vamp.gif", result[0].img)
        assertEquals("5%", result[0].attributes?.basic?.percent)
    }
}
