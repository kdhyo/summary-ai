package dev.rss.summary.summaryai.exposed.table

import dev.rss.summary.summaryai.entity.BaseLongIdTable

object FeedTable : BaseLongIdTable("feeds") {
    val url = varchar("url", 2000).uniqueIndex()
    val rssUrl = text("rssUrl").nullable().uniqueIndex()
    val siteMapUrl = text("siteMapUrl").nullable().uniqueIndex()

    val title = varchar("title", 1000).nullable()
    val category = varchar("category", 5000).nullable()
    val language = varchar("language", 100).nullable()
    val active = bool("active").default(false)
}
