package dev.rss.summary.summaryai.exposed.entity

import dev.rss.summary.summaryai.entity.BaseLongEntity
import dev.rss.summary.summaryai.entity.BaseLongEntityClass
import dev.rss.summary.summaryai.exposed.table.FeedTable
import org.jetbrains.exposed.dao.id.EntityID

class Feed(id: EntityID<Long>) : BaseLongEntity(id, FeedTable) {
    companion object : BaseLongEntityClass<Feed>(FeedTable)

    val url by FeedTable.siteUrl
    val rssUrl by FeedTable.rssUrl
    val siteMapUrl by FeedTable.siteMapUrl
    val title by FeedTable.title
    val category by FeedTable.category
    val language by FeedTable.language
    val active by FeedTable.active
}
