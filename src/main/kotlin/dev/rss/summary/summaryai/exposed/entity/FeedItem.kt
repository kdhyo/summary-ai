package dev.rss.summary.summaryai.exposed.entity

import dev.rss.summary.summaryai.entity.BaseLongEntity
import dev.rss.summary.summaryai.entity.BaseLongEntityClass
import dev.rss.summary.summaryai.exposed.table.FeedItemTable
import org.jetbrains.exposed.dao.id.EntityID

class FeedItem(id: EntityID<Long>) : BaseLongEntity(id, FeedItemTable) {
    companion object : BaseLongEntityClass<FeedItem>(FeedItemTable)

    val feed by FeedItemTable.feed
    val guid by FeedItemTable.guid
    val link by FeedItemTable.link
    val title by FeedItemTable.title
    val summary by FeedItemTable.summary
    val content by FeedItemTable.content
    val author by FeedItemTable.author

    val published by FeedItemTable.published
    val isVectorized by FeedItemTable.isVectorized
}
