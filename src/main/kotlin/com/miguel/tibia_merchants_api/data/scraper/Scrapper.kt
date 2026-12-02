package com.miguel.tibia_merchants_api.data.scraper

import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.springframework.stereotype.Component

/** Thin Jsoup wrapper. [Soup] performs a blocking HTTP call. */
@Component
class Scrapper {
    fun Soup(url: String): Document {
        return Jsoup.connect(url).get()
    }

    fun htmlConverter(code: String): Document {
        return Jsoup.parse(code)
    }
}