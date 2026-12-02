package com.miguel.tibia_merchants_api.data.remote.wiki

/** Source of rendered TibiaWiki pages (HTML) consumed by the Jsoup scrapers. */
interface WikiPageDataSource {
    /**
     * @return the rendered HTML of [title], or an empty string when the page has no content.
     * @throws com.miguel.tibia_merchants_api.domain.exception.ExternalServiceException when the wiki cannot be reached.
     */
    suspend fun getPageHtml(title: String): String
}
