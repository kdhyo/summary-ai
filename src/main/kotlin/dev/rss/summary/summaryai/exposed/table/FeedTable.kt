package dev.rss.summary.summaryai.exposed.table

import dev.rss.summary.summaryai.entity.BaseLongIdTable

object FeedTable : BaseLongIdTable("feed") {
    val siteUrl = varchar("site_url", 2000).uniqueIndex()
    val rssUrl = text("rss_url").uniqueIndex()
    val siteMapUrl = text("site_map_url").uniqueIndex()

    val title = varchar("title", 1000)
    val category = varchar("category", 5000)
    val language = varchar("language", 100)
    val active = bool("active").default(false)
}
